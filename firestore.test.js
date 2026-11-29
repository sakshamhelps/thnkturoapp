const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_explorer_01";
const BOB_UID = "bob_explorer_02";
const FOUNDER_UID = "saksham_founder_01";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validProfilePayload(uid, overrides = {}) {
  const now = new Date(Date.now() - 2000);
  return {
    userId: uid,
    displayName: "Nova",
    avatarId: "astro",
    accentColorId: "cyan",
    learningGoal: "Build cool AI projects",
    knowledgeLevel: "Curious Beginner",
    interestArea: "Creative AI",
    learningStyle: "Interactive Puzzles",
    onboardingCompleted: true,
    xp: 120,
    level: 2,
    stardust: 50,
    hearts: 5,
    unlockedUpToUnitIndex: 0,
    streakCount: 1,
    longestStreak: 1,
    lastLearningDate: "2026-11-28",
    lastDailyRewardDate: "2026-11-28",
    streakHistory: ["2026-11-28"],
    completedActivities: ["u1_c1_a1"],
    completedChapters: [],
    completedUnits: [],
    puzzlesSolved: 2,
    miniGamesWon: 0,
    finalQuestCompleted: false,
    graduated: false,
    creatorEraUnlocked: false,
    soundEnabled: true,
    musicEnabled: true,
    reducedMotion: false,
    notificationsEnabled: true,
    languageCode: "en",
    unlockedAccessories: ["starter_visor"],
    equippedAccessory: "starter_visor",
    createdAt: now,
    updatedAt: now,
    ...overrides,
  };
}

function validLeaderboardPayload(uid, overrides = {}) {
  const now = new Date(Date.now() - 2000);
  return {
    userId: uid,
    displayName: "Aarav",
    avatarId: "astro",
    accentColorId: "cyan",
    xp: 120,
    level: 2,
    streakCount: 1,
    founder: false,
    createdAt: now,
    updatedAt: now,
    ...overrides,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write profiles, leaderboard, or subcollections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).set(validProfilePayload(ALICE_UID)));
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("quests").get());
  await assertFails(unauthDb.collection("leaderboard").get());
  await assertFails(unauthDb.collection("leaderboard").doc(ALICE_UID).set(validLeaderboardPayload(ALICE_UID)));
});

test("Owner can create and update valid profile including unit jump and hearts; cross-user access fails", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).set(validProfilePayload(ALICE_UID)));
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());

  // Cross-user read & write fail
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).update({ displayName: "Hacked", updatedAt: new Date(Date.now() - 500) }));

  // Valid XP, hearts, and unit-jump progression succeeds
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 220,
      hearts: 4,
      unlockedUpToUnitIndex: 3,
      puzzlesSolved: 4,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Invalid hearts or unit jump index fails
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      hearts: 9,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      unlockedUpToUnitIndex: 11,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Out-of-bounds unit jump index (> 11) fails
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      unlockedUpToUnitIndex: 12,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Excessive XP jump (> 5000 in one write) fails
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 99999,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Premature graduation without completing 12 units fails
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      graduated: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Ghost field & future timestamp fail
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 230,
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("Leaderboard allows signed-in real users, blocks fake founder spoofing, and allows verified founder", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, {
    email: "alice@example.com",
    email_verified: true,
  }).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID, {
    email: "bob@example.com",
    email_verified: true,
  }).firestore();
  const founderDb = testEnv.authenticatedContext(FOUNDER_UID, {
    email: "ytsaksham76@gmail.com",
    email_verified: true,
  }).firestore();

  // Regular user writes own entry with founder=false
  await assertSucceeds(
    aliceDb.collection("leaderboard").doc(ALICE_UID).set(validLeaderboardPayload(ALICE_UID))
  );

  // Regular user cannot spoof founder=true
  await assertFails(
    bobDb.collection("leaderboard").doc(BOB_UID).set(validLeaderboardPayload(BOB_UID, { founder: true }))
  );

  // Verified founder email can set founder=true
  await assertSucceeds(
    founderDb.collection("leaderboard").doc(FOUNDER_UID).set(
      validLeaderboardPayload(FOUNDER_UID, { displayName: "Saksham Mehra", founder: true })
    )
  );

  // Any signed-in user can list real leaderboard entries ordered by XP
  await assertSucceeds(
    aliceDb.collection("leaderboard").orderBy("xp", "desc").limit(50).get()
  );

  // Bob cannot overwrite Alice's leaderboard entry
  await assertFails(
    bobDb.collection("leaderboard").doc(ALICE_UID).update({
      xp: 900,
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("Quests and achievements enforce ownership, non-reversal of claimed status, and valid schemas", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quests").doc("daily_puzzles").set({
      userId: ALICE_UID,
      questId: "daily_puzzles",
      questType: "DAILY",
      progress: 3,
      target: 3,
      rewardXp: 75,
      rewardStardust: 25,
      claimed: false,
      periodKey: "2026-11-28",
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quests").doc("daily_puzzles").update({
      claimed: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Cannot unclaim a claimed quest
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("quests").doc("daily_puzzles").update({
      claimed: false,
      updatedAt: new Date(Date.now() - 300),
    })
  );

  // Cross-user list on subcollection fails
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("quests").get());
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("quests").get());

  // Achievements
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("achievements").doc("first_brainwave").set({
      userId: ALICE_UID,
      achievementId: "first_brainwave",
      unlockedDateKey: "2026-11-28",
      claimed: true,
      createdAt: now,
      updatedAt: now,
    })
  );
});

test("Certificates can only be created after graduating all 12 units and are immutable", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).set(validProfilePayload(ALICE_UID)));

  const certPayload = {
    userId: ALICE_UID,
    certificateNumber: "TT-2026-849201",
    studentName: "Nova",
    courseTitle: "Artificial Intelligence Learning Adventure",
    achievementTitle: "AI Explorer — Journey Completed",
    completionDateDisplay: "November 28, 2026",
    verificationCode: "VER-849201-TT",
    verified: true,
    createdAt: now,
    updatedAt: now,
  };

  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("certificates").doc("cert_main").set(certPayload)
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      completedUnits: [
        "unit_1", "unit_2", "unit_3", "unit_4", "unit_5", "unit_6",
        "unit_7", "unit_8", "unit_9", "unit_10", "unit_11", "unit_12"
      ],
      finalQuestCompleted: true,
      graduated: true,
      creatorEraUnlocked: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("certificates").doc("cert_main").set(certPayload)
  );

  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("certificates").doc("cert_main").update({
      studentName: "Tampered Name",
    })
  );
});

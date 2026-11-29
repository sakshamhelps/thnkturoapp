package com.example.data

import com.example.ui.theme.World7Color
import com.example.ui.theme.World8Color

val units7To8: List<WorldUnit> = listOf(
    // UNIT 7 — ETHICS, PRIVACY & TRUST (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_7",
        number = 7,
        title = "Ethics, Privacy & Trust",
        subtitle = "Fairness audits, proxy bias, deepfakes, consent & human accountability",
        themeColor = World7Color,
        badgeLabel = "Trust Shield",
        learningGoal = "Spot hidden bias and proxy variables, defend personal privacy, verify deepfakes, respect copyright/attribution, and keep humans accountable.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "AI Reflects Its Inputs",
                keyTakeaway = "Biased or incomplete historical data causes AI to repeat and scale unfair outcomes unless audited.",
                everydayAnalogy = "A microphone tested only on tall speakers misses shorter speakers—not out of malice, but poor testing.",
                diagramType = DiagramType.ETHICS_SHIELD
            ),
            GuidebookNote(
                title = "Privacy Shield",
                keyTakeaway = "Never enter passwords, private IDs, addresses, or photos of others without consent into public tools.",
                everydayAnalogy = "Don't hand private keys or family photos to strangers just to summarize a grocery list.",
                diagramType = DiagramType.ETHICS_SHIELD
            ),
            GuidebookNote(
                title = "Human-in-the-Loop",
                keyTakeaway = "Tools don't hold moral or legal responsibility—the humans who build and deploy AI do.",
                everydayAnalogy = "A pilot uses autopilot in clear skies yet stays alert at the controls.",
                diagramType = DiagramType.ETHICS_SHIELD
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u7_c1",
                unitId = "unit_7",
                number = 1,
                title = "Fairness & Hidden Bias",
                subtitle = "Why neutral-looking math can still be unfair",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c1_q1",
                        title = "WHY Can AI Be Biased?",
                        question = "Math equations have no personal opinions—so WHY can an AI hiring or loan model still behave unfairly?",
                        options = listOf(
                            "It learns from historical human data that already contained unfair patterns or missing groups",
                            "Because computers dislike certain fonts",
                            "Because Wi-Fi signals are biased",
                            "Because math randomly picks favorites"
                        ),
                        correctIndex = 0,
                        explanation = "AI mirrors the patterns in past human records! If past decisions were biased or excluded groups, the model automates that bias.",
                        hint = "Where did the AI learn its patterns from?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c1_q2",
                        title = "Spotting Evaluation Gaps",
                        question = "A voice assistant works great for one accent (96%) and poorly for another (62%). What is the root cause?",
                        options = listOf(
                            "The training and testing data lacked enough diverse accent examples",
                            "Some accents travel slower through air",
                            "Microphones only record high voices",
                            "The second accent doesn't use words"
                        ),
                        correctIndex = 0,
                        explanation = "Testing accuracy separately across different groups uncovers representation gaps so engineers can fix the dataset.",
                        hint = "Check overall average vs per-group fairness!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u7_c1_q3",
                        title = "Fairness Audit",
                        statement = "True or False: Simply deleting a 'Gender' or 'Region' column guarantees zero bias—even if ZIP code or school name still acts as a hidden proxy.",
                        isTrue = false,
                        explanation = "False! Proxy variables like ZIP code can still leak sensitive patterns, so teams must audit real outcomes across groups.",
                        hint = "Can one clue indirectly stand in for another?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c1_q4",
                        title = "Fixing Bias Properly",
                        question = "What is the best first step when testing reveals unfair error rates for one user group?",
                        options = listOf(
                            "Audit the training data, collect balanced examples for underrepresented groups, and re-evaluate",
                            "Hide the test results from users",
                            "Stop testing that group",
                            "Claim 'the math is neutral' and ignore it"
                        ),
                        correctIndex = 0,
                        explanation = "Fairness requires active measurement, representative datasets, and ongoing monitoring.",
                        hint = "Measure -> balance data -> re-test."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c1_q5",
                        title = "Feedback Loop Danger",
                        question = "If a predictive policing map sends extra patrols ONLY to Neighborhood A, patrols record more minor citations there—then next year's AI sees MORE citations in Neighborhood A! What is this?",
                        options = listOf(
                            "A runaway bias feedback loop where past predictions distort future training data",
                            "Pure mathematical perfection",
                            "Hardware overfitting",
                            "Zero-shot learning"
                        ),
                        correctIndex = 0,
                        explanation = "Deployment decisions reshape the next dataset! Teams must watch for self-reinforcing feedback loops.",
                        hint = "Sending more observers to one spot finds more events there—even if rates are equal!"
                    )
                )
            ),
            Chapter(
                id = "u7_c2",
                unitId = "unit_7",
                number = 2,
                title = "Privacy & Deepfakes",
                subtitle = "Protecting people and truth online",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c2_q1",
                        title = "Prompt Privacy Rule",
                        question = "Which item should you NEVER paste into a random public AI tool?",
                        options = listOf(
                            "Passwords, home addresses, phone numbers, or private IDs",
                            "A practice algebra problem you wrote",
                            "Ideas for a science fair volcano",
                            "A request to explain Newton's laws"
                        ),
                        correctIndex = 0,
                        explanation = "Personal identifiers, secrets, and private data of others should stay protected and never shared lightly.",
                        hint = "Protect secrets and personal identity details."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u7_c2_q2",
                        title = "Consent & Deepfakes",
                        statement = "True or False: Generating realistic fake voices or videos of real people without permission is harmless and ethical.",
                        isTrue = false,
                        explanation = "False! Non-consensual deepfakes and voice clones fuel scams, harassment, and misinformation.",
                        hint = "Think about consent, trust, and harm."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c2_q3",
                        title = "Voice Clone Scam Defense",
                        question = "Why do security experts recommend a family 'safe word' now that AI can clone voices from short clips?",
                        options = listOf(
                            "Because realistic-sounding voices alone no longer prove identity—a shared secret does",
                            "Because phones don't carry voices anymore",
                            "Because safe words block spam texts automatically",
                            "Because AI can't say certain vowels"
                        ),
                        correctIndex = 0,
                        explanation = "When synthetic audio sounds convincing, verifying identity through a second channel or secret phrase stops voice-clone scams!",
                        hint = "Audio alone can be mimicked; shared offline secrets cannot."
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u7_c2_q4",
                        title = "Spot the Unsafe Habit",
                        scenario = "Four students use AI at school. Tap the UNSAFE privacy habit:",
                        clues = listOf(
                            "Aarav asks AI to quiz him on general biology vocabulary.",
                            "Maya removes names before summarizing anonymized class survey numbers.",
                            "Leo uploads a classmate's private photo to make a fake meme without asking.",
                            "Zara verifies AI history facts against her textbook."
                        ),
                        errorIndex = 2,
                        explanation = "Never upload someone else's private image or impersonate them without explicit consent.",
                        hint = "Look for missing consent and private photos."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c2_q5",
                        title = "Spotting Viral AI Misinformation",
                        question = "You see a shocking viral video of a celebrity giving away free phones on a suspicious site. What checks help verify truth?",
                        options = listOf(
                            "Check official accounts/news outlets, watch for unnatural lip/blinking glitches, and never enter logins",
                            "Trust it if it has lots of likes",
                            "Assume realistic video can never be faked",
                            "Enter your password to test the site"
                        ),
                        correctIndex = 0,
                        explanation = "Cross-verify sensational clips with trusted primary channels—high engagement never equals authenticity!",
                        hint = "Likes don't prove reality!"
                    )
                )
            ),
            Chapter(
                id = "u7_c3",
                unitId = "unit_7",
                number = 3,
                title = "Safety & Accountability",
                subtitle = "Keeping humans in the driver's seat",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c3_q1",
                        title = "Who Is Accountable?",
                        question = "When a company's deployed AI tool makes a harmful mistake, who holds responsibility for fixing it?",
                        options = listOf(
                            "The humans and organization who designed, deployed, and oversee the system",
                            "Nobody—blame the math equations",
                            "The electricity company",
                            "Only the user who clicked a button"
                        ),
                        correctIndex = 0,
                        explanation = "Software has no moral agency or legal accountability—the builders and operators do!",
                        hint = "Tools don't take responsibility; people do."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c3_q2",
                        title = "Why 'Human-in-the-Loop'?",
                        question = "Why do hospitals and aviation systems use 'Human-in-the-Loop' AI instead of full unsupervised autopilot?",
                        options = listOf(
                            "AI spots fast patterns while trained experts catch rare edge cases and make accountable final decisions",
                            "Because doctors have nothing else to do",
                            "Because AI runs slower than humans at counting",
                            "Because screens break without clicks"
                        ),
                        correctIndex = 0,
                        explanation = "Combining AI speed with human judgment delivers higher safety than either working completely alone.",
                        hint = "Think of pilot + autopilot working together."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u7_c3_q3",
                        title = "Transparency Matters",
                        statement = "True or False: Users deserve to know when they are interacting with an automated AI system or viewing AI-generated synthetic media.",
                        isTrue = true,
                        explanation = "True! Transparency builds trust and helps people apply the right level of verification.",
                        hint = "Should people know if something is synthetic?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c3_q4",
                        title = "Why Explainability Helps",
                        question = "Why is it risky to use an opaque 'black-box' AI for school admissions or medical triage with zero explanation?",
                        options = listOf(
                            "People affected can't spot errors, challenge unfairness, or understand why a life-changing decision happened",
                            "Black boxes use darker screen themes",
                            "Explainable AI is always slower to type",
                            "Admissions don't use data"
                        ),
                        correctIndex = 0,
                        explanation = "When decisions affect people's lives, transparency and appeal paths are essential for justice and debugging.",
                        hint = "What if an AI rejected you unfairly and nobody could explain why?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c3_q5",
                        title = "Automation Bias Risk",
                        question = "What is 'Automation Bias' when humans review AI suggestions?",
                        options = listOf(
                            "The human habit of lazily trusting a confident-looking computer suggestion without double-checking properly",
                            "When machines hate robots",
                            "Using keyboard shortcuts",
                            "Preferring dark mode"
                        ),
                        correctIndex = 0,
                        explanation = "Even smart reviewers fall into rubber-stamping AI answers! Good UI shows confidence levels and sources so reviewers stay sharp.",
                        hint = "Don't turn Human-in-the-Loop into a sleepy rubber-stamp!"
                    )
                )
            ),
            Chapter(
                id = "u7_c4",
                unitId = "unit_7",
                number = 4,
                title = "Checkpoint: Auditing Proxy Bias",
                subtitle = "Fairness metrics & real-world testing",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c4_q1",
                        title = "Why Equal Error Rates Matter",
                        question = "A face-unlock phone fails 1% for Group A and 22% for Group B. What went wrong during engineering?",
                        options = listOf(
                            "Testing wasn't broken down fairly across skin tones, ages, and lighting during validation",
                            "Cameras dislike Group B's shirts",
                            "Batteries drain faster on Group B",
                            "Math prefers 1% always"
                        ),
                        correctIndex = 0,
                        explanation = "Disaggregated evaluation (checking metrics subgroup-by-subgroup) catches unequal performance before launch!",
                        hint = "Check error rates per demographic subgroup!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c4_q2",
                        title = "Medical Pulse-Oximeter Example",
                        question = "Why must health sensors and AI diagnostics be calibrated across diverse populations?",
                        options = listOf(
                            "Because medical safety depends on accurate readings for EVERY patient, not only the majority group in early trials",
                            "Because hospitals need extra colors",
                            "Because healthy people don't use sensors",
                            "Because doctors only work Mondays"
                        ),
                        correctIndex = 0,
                        explanation = "Inclusive datasets save real lives—medical AI must perform reliably across all ages, sexes, and skin tones!",
                        hint = "Healthcare works for everyone when tested on everyone!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u7_c4_q3",
                        title = "Model Cards Transparency",
                        statement = "True or False: Publishing a 'Model Card' explaining what data a model used, its intended use, and known blind spots helps builders deploy AI safely.",
                        isTrue = true,
                        explanation = "True! Model Cards act like safety & spec sheets so teams know where a model shines and where NOT to use it.",
                        hint = "Safety specs prevent misuse!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c4_q4",
                        title = "Historical Wage Proxy",
                        question = "If past tech hiring mostly hired men, why did an automated resume sorter trained on 10 years of past hires penalize resumes saying 'Women's Chess Club'?",
                        options = listOf(
                            "It learned historical hiring bias directly from past human decisions as if that were 'merit'",
                            "Because chess isn't strategic",
                            "Because computers hate clubs",
                            "Because fonts were italicized"
                        ),
                        correctIndex = 0,
                        explanation = "Historical outcomes aren't neutral ground truth—auditing features and counterfactual fairness catches hidden discrimination!",
                        hint = "Past human bias becomes future automated bias unless audited!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u7_c4_q5",
                        title = "Spot the Broken Fairness Fix",
                        scenario = "An app team notices unequal accuracy across age groups. Tap the WRONG response:",
                        clues = listOf(
                            "Measure accuracy separately for teens, adults, and seniors.",
                            "Collect balanced, consented test samples across underrepresented ages.",
                            "Publish known accuracy limits transparently in release notes.",
                            "Stop measuring accuracy for seniors so the overall average looks higher."
                        ),
                        errorIndex = 3,
                        explanation = "Hiding a struggling subgroup from metrics doesn't fix fairness—it sweeps real users under the rug!",
                        hint = "Which option fakes higher numbers by hiding problems?"
                    )
                )
            ),
            Chapter(
                id = "u7_c5",
                unitId = "unit_7",
                number = 5,
                title = "Attribution, Copyright & Creativity",
                subtitle = "Respecting human creators & originality",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c5_q1",
                        title = "Why Respect Artists & Licenses",
                        question = "Why is asking an image generator to copy a specific living indie artist's exact personal style and selling it as theirs ethically problematic?",
                        options = listOf(
                            "It exploits their years of original craft without consent, credit, or compensation",
                            "Because digital paint costs extra",
                            "Because artists don't use computers",
                            "Because AI can't draw colors"
                        ),
                        correctIndex = 0,
                        explanation = "Responsible AI use respects creators' livelihoods, licenses, and transparent attribution!",
                        hint = "Credit, consent, and respect for human craft!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u7_c5_q2",
                        title = "Academic Honesty Check",
                        statement = "True or False: Turning in an unedited AI-written essay under your own name when your teacher assigned original writing violates academic integrity.",
                        isTrue = true,
                        explanation = "True! Use AI transparently when permitted (like brainstorming or quizzing yourself), never to fake your own work.",
                        hint = "Honesty about how you worked protects real learning!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c5_q3",
                        title = "Open Licenses Matter",
                        question = "Before training a commercial code or image model on public files, why must engineers check software/media licenses (like MIT vs All-Rights-Reserved)?",
                        options = listOf(
                            "'Publicly visible' on the web does NOT automatically mean 'free to copy or train commercially without permission'",
                            "Licenses change pixel brightness",
                            "MIT means Monday International Time",
                            "Open licenses block compilers"
                        ),
                        correctIndex = 0,
                        explanation = "Checking licensing and opt-out respect is essential for legal and ethical dataset curation!",
                        hint = "Visible on a website != free commercial license!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c5_q4",
                        title = "Model Collapse Warning",
                        question = "What happens if future AI models train heavily on messy AI-generated slop instead of fresh real human art, writing, and reality?",
                        options = listOf(
                            "Quality degrades and diversity shrinks ('Model Collapse')—like making photocopies of photocopies!",
                            "Models become 10x more original",
                            "Images gain infinite resolution",
                            "Data becomes self-cleaning"
                        ),
                        correctIndex = 0,
                        explanation = "Fresh human creativity and real-world observation keep both society and future data healthy!",
                        hint = "Photocopy of a photocopy loses sharp detail!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c5_q5",
                        title = "Human Originality Advantage",
                        question = "Why does genuine human lived experience stay irreplaceable in writing, music, and design?",
                        options = listOf(
                            "Humans bring real emotion, lived memories, cultural meaning, and intentional creative risk—not statistical averages",
                            "Because humans type faster than GPUs",
                            "Because AI can't write rhymes",
                            "Because computers hate music"
                        ),
                        correctIndex = 0,
                        explanation = "Statistical averages converge toward clichés; human creators bring fresh lived perspective!",
                        hint = "Statistical average vs lived human voice!"
                    )
                )
            ),
            Chapter(
                id = "u7_c6",
                unitId = "unit_7",
                number = 6,
                title = "Energy, Compute & Sustainability",
                subtitle = "Understanding AI's physical footprint",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c6_q1",
                        title = "Why AI Uses Real Electricity & Water",
                        question = "AI feels weightless on a phone screen—yet where does heavy cloud AI energy use really go?",
                        options = listOf(
                            "Running huge clusters of data-center GPUs and cooling systems 24/7",
                            "Glowing pixels inside smartphone icons",
                            "Sending emails through paper tubes",
                            "Keeping dark mode darker"
                        ),
                        correctIndex = 0,
                        explanation = "Training frontier models and serving billions of queries consumes massive megawatts of electricity and cooling water!",
                        hint = "Cloud AI runs on real physical warehouses full of hot GPUs!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c6_q2",
                        title = "Smart Green Engineering",
                        question = "How can engineers shrink an app's AI energy footprint without hurting user quality?",
                        options = listOf(
                            "Use compact efficient models for simple tasks, cache repeat answers, and run deterministic code where AI isn't needed",
                            "Run the largest frontier model on every button tap",
                            "Never cache anything",
                            "Turn screen brightness to 100%"
                        ),
                        correctIndex = 0,
                        explanation = "Right-sizing models ('small model routing' + caching + clean code) slashes both energy cost AND latency!",
                        hint = "Don't use a rocket ship to cross the street!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u7_c6_q3",
                        title = "Training vs Inference Footprint",
                        statement = "True or False: Even though training a huge model once uses lots of power, serving billions of daily user queries ('inference') often adds up to even MORE total energy over a model's life.",
                        isTrue = true,
                        explanation = "True! Making inference efficient (quantization, small specialized models) pays huge sustainability dividends.",
                        hint = "1 training run vs 10 billion user queries!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c6_q4",
                        title = "AI Helping Climate Science Too",
                        question = "What is a genuinely positive way AI helps environmental sustainability?",
                        options = listOf(
                            "Forecasting wind/solar grid demand, spotting illegal deforestation, and optimizing building HVAC cooling",
                            "Generating infinite meme videos",
                            "Replacing trees with screens",
                            "Mining idle crypto"
                        ),
                        correctIndex = 0,
                        explanation = "Thoughtful AI accelerates clean energy grids, extreme weather warnings, and material discovery!",
                        hint = "Grid forecasting + environmental monitoring!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c6_q5",
                        title = "Why 'Just Use AI' Has a Cost",
                        question = "Before adding an LLM call to replace a 3-line search filter, what tradeoff should you weigh?",
                        options = listOf(
                            "Compute cost, latency delay, and extra electricity vs a fast instant deterministic filter",
                            "Whether the LLM likes green colors",
                            "How tall the phone is",
                            "How many icons are in Settings"
                        ),
                        correctIndex = 0,
                        explanation = "Good software engineering always weighs cost, speed, and energy against genuine user value!",
                        hint = "Fast deterministic code wins on cost, speed, AND sustainability!"
                    )
                )
            ),
            Chapter(
                id = "u7_c7",
                unitId = "unit_7",
                number = 7,
                title = "Consent, Children's Safety & Policy",
                subtitle = "Designing apps safe for real people",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c7_q1",
                        title = "Least-Privilege Permissions",
                        question = "A simple AI quiz app asks for access to ALL your contacts, precise GPS, and background microphone! Should you trust it?",
                        options = listOf(
                            "No—apps should request only the minimal permissions strictly needed for features you choose",
                            "Yes—every quiz app needs your contacts",
                            "Yes—more permissions mean better fonts",
                            "Always tap Allow All blindly"
                        ),
                        correctIndex = 0,
                        explanation = "Least-privilege design protects users—never grab unnecessary personal data or sensors!",
                        hint = "Why would a quiz app need your contacts?"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u7_c7_q2",
                        title = "AI Friend Boundary",
                        statement = "True or False: Healthy AI apps remind younger users that an AI mascot or tool is software—not a real human friend replacement or therapist.",
                        isTrue = true,
                        explanation = "True! Clear honesty avoids unhealthy emotional dependency while keeping learning fun.",
                        hint = "Keep healthy human relationships first!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c7_q3",
                        title = "Right to Delete Data",
                        question = "Why do privacy-respecting AI apps include an easy 'Delete Account & Data' control inside Settings?",
                        options = listOf(
                            "Users own their personal history and deserve real control to erase their cloud records anytime",
                            "To break the back button",
                            "To hide bugs",
                            "To force users to restart quizzes"
                        ),
                        correctIndex = 0,
                        explanation = "User agency over personal data (export, opt-out, deletion) is a core pillar of trustworthy software!",
                        hint = "Users should control their own data!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c7_q4",
                        title = "Photo Picker vs Broad Storage",
                        question = "When an app only needs you to pick 1 photo to analyze, what is the privacy-first Android approach?",
                        options = listOf(
                            "Use the system Photo Picker so the app sees ONLY the 1 photo you choose—never your entire photo library",
                            "Demand full permanent read access to every photo and video on the phone",
                            "Upload the whole camera roll automatically",
                            "Disable the camera"
                        ),
                        correctIndex = 0,
                        explanation = "Scoped zero-permission pickers keep the rest of your private photos completely invisible to apps!",
                        hint = "Share 1 chosen photo, not your whole life archive!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u7_c7_q5",
                        title = "Spot the Trust Violation",
                        scenario = "Four design choices shape a study app. Tap the choice that violates user trust:",
                        clues = listOf(
                            "Let users delete their account and cloud history cleanly.",
                            "Explain clearly in Settings how data syncs.",
                            "Use zero-permission photo picker when picking 1 homework snapshot.",
                            "Silently record microphone audio in the background even when voice practice isn't open."
                        ),
                        errorIndex = 3,
                        explanation = "Silent background recording without explicit user action and clear indicators is a severe privacy violation!",
                        hint = "Look for covert sensor access!"
                    )
                )
            ),
            Chapter(
                id = "u7_c8",
                unitId = "unit_7",
                number = 8,
                title = "Unit 7 Trial: Ethics & Trust Boss",
                subtitle = "Championing fairness, privacy & human oversight",
                stardustReward = 50,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c8_q1",
                        title = "Balancing Innovation & Safety",
                        question = "How should a thoughtful AI creator treat powerful new AI capabilities?",
                        options = listOf(
                            "Pair curiosity and speed with fairness testing, privacy protection, and fact verification",
                            "Ban every computer forever",
                            "Deploy everything as fast as possible with zero safety checks",
                            "Assume AI is always right"
                        ),
                        correctIndex = 0,
                        explanation = "Progress and responsibility go hand in hand—thoughtful builders make AI genuinely helpful for everyone!",
                        hint = "Neither blind hype nor blind fear—smart responsibility!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c8_q2",
                        title = "Spotting AI Hype",
                        question = "An ad claims: 'Our AI app guarantees 100% future stock predictions with zero risk!' Why should you be skeptical?",
                        options = listOf(
                            "Real AI predicts probabilities from past data—nobody can eliminate real-world uncertainty 100%",
                            "Stocks never use numbers",
                            "100% accuracy is easy on Tuesdays",
                            "AI only predicts weather"
                        ),
                        correctIndex = 0,
                        explanation = "Critical AI literacy protects you from exaggerated 'magic AI' claims—real ML deals in probabilities, not magic certainty.",
                        hint = "Probability != guaranteed perfection."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u7_c8_q3",
                        title = "Fairness & Proxy Awareness",
                        statement = "True or False: Removing explicit names/gender columns still requires checking real outcomes across groups because indirect proxy clues can recreate unfair bias.",
                        isTrue = true,
                        explanation = "True! Always audit actual model outcomes per group, not just column headers.",
                        hint = "ZIP codes and school names can act as proxies!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c8_q4",
                        title = "Human Accountability Rule",
                        question = "If an automated school scholarship model unfairly rejects qualified students from rural areas, who is responsible for auditing and fixing it?",
                        options = listOf(
                            "The organization and engineering leaders who built, approved, and operate the system",
                            "The math formula itself",
                            "The rejected students",
                            "Nobody"
                        ),
                        correctIndex = 0,
                        explanation = "Accountability always stays with the humans and institutions deploying software!",
                        hint = "People own software impact!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u7_c8_q5",
                        title = "Unit 7 Mastery Seal",
                        question = "What defines trustworthy AI in Unit 7?",
                        options = listOf(
                            "Subgroup fairness audits, strict privacy consent, deepfake vigilance, energy mindfulness, and human accountability",
                            "Ignoring small groups in averages",
                            "Scraping private photos without consent",
                            "Trusting black-box verdicts with zero appeals"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 7 conquered! Ready for Unit 8: AI Agents, Tools & Coding Co-Pilots!",
                        hint = "Fairness + Privacy + Consent + Accountability!"
                    )
                )
            )
        )
    ),

    // UNIT 8 — AI AGENTS, TOOLS & CODING CO-PILOTS (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_8",
        number = 8,
        title = "AI Agents & Coding Co-Pilots",
        subtitle = "Tool calling, planning loops, agent memory, debugging & test-driven AI coding",
        themeColor = World8Color,
        badgeLabel = "Agent Orbit",
        learningGoal = "Understand how AI agents plan and invoke tools safely, how human approvals stop dangerous actions, and how to review AI-written code like a senior engineer.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "Chatbot vs AI Agent",
                keyTakeaway = "A chatbot replies with text once; an Agent runs a loop—Think, Call a Tool, Observe Result, Adjust, and Act!",
                everydayAnalogy = "A travel brochure describes Paris vs a travel assistant who checks live flights, compares dates, and asks you to confirm booking.",
                diagramType = DiagramType.PROMPT_ANATOMY
            ),
            GuidebookNote(
                title = "Tool & Function Calling",
                keyTakeaway = "Instead of guessing live weather or math, LLMs emit structured tool requests so deterministic APIs do exact work.",
                everydayAnalogy = "Asking a calculator for `389 * 712` instead of guessing it in your head.",
                diagramType = DiagramType.RULES_VS_AI
            ),
            GuidebookNote(
                title = "Least-Privilege Agents",
                keyTakeaway = "Agents touching files, money, or emails need strict permission limits, sandboxes, and human confirmation gates.",
                everydayAnalogy = "Giving a helper a supervised guest pass, not the master bank safe key.",
                diagramType = DiagramType.ETHICS_SHIELD
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u8_c1",
                unitId = "unit_8",
                number = 1,
                title = "What Makes an AI Agent?",
                subtitle = "Moving from single replies to goal loops",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c1_q1",
                        title = "Chatbot vs Agent",
                        question = "What turns a standard text chatbot into an 'AI Agent'?",
                        options = listOf(
                            "Ability to plan multi-step actions, call external tools/APIs, inspect results, and iterate toward a goal",
                            "Having a blue chat bubble instead of gray",
                            "Writing longer paragraphs",
                            "Running without a prompt"
                        ),
                        correctIndex = 0,
                        explanation = "Agency comes from the Think -> Tool Action -> Observation loop across steps!",
                        hint = "Tools + multi-step feedback loop!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c1_q2",
                        title = "Why Observation Matters",
                        question = "An agent tries searching a calendar tool, gets 'No slots free at 2 PM', and checks 3 PM next. Why is observing tool output crucial?",
                        options = listOf(
                            "Real environments fail or return surprises—observing real tool outputs lets the agent adapt instead of hallucinating success",
                            "Because 2 PM doesn't exist",
                            "To erase the calendar",
                            "To skip planning"
                        ),
                        correctIndex = 0,
                        explanation = "ReAct-style loops rely on real tool observations to self-correct when a first try fails!",
                        hint = "Look before leaping to the next step!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u8_c1_q3",
                        title = "Stop Condition Need",
                        statement = "True or False: Every agent loop needs a maximum step/budget cap so a confused agent can't spin in an infinite loop spending money forever.",
                        isTrue = true,
                        explanation = "True! Step caps, timeouts, and cost budgets prevent runaway agent loops.",
                        hint = "What if Step 2 fails 1,000 times in a row?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c1_q4",
                        title = "When NOT to Use an Agent",
                        question = "You want to translate 1 fixed sentence into Spanish. Should you spin up an autonomous 10-step agent?",
                        options = listOf(
                            "No—a single direct prompt is way faster, cheaper, and less error-prone than multi-step agency",
                            "Yes—more agent steps always help",
                            "Yes—agents make fonts prettier",
                            "Only on weekends"
                        ),
                        correctIndex = 0,
                        explanation = "Use simple single calls when possible, fixed workflows next, and open-ended agent loops only when dynamic steps are truly needed!",
                        hint = "Keep workflows as simple as the task allows!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c1_q5",
                        title = "Why Agents Compound Errors",
                        question = "If each step of a 10-step autonomous agent is 90% reliable, what happens to overall 10-step reliability (`0.90^10`)?",
                        options = listOf(
                            "It drops to ~35% success across 10 unverified steps unless checkpoints and retries catch mistakes!",
                            "It climbs to 99.9%",
                            "It stays 90% forever",
                            "Math stops multiplying"
                        ),
                        correctIndex = 0,
                        explanation = "Small per-step error rates compound fast across long chains—clear checkpoints and verification keep agents reliable!",
                        hint = "0.9 x 0.9 x 0.9... shrinks rapidly!"
                    )
                )
            ),
            Chapter(
                id = "u8_c2",
                unitId = "unit_8",
                number = 2,
                title = "Function Calling & Tools",
                subtitle = "Connecting LLMs to calculators, search & APIs",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c2_q1",
                        title = "How Tool Calling Actually Works",
                        question = "When an AI uses a Weather Tool, does the neural network directly control the weather satellite?",
                        options = listOf(
                            "No—the LLM outputs a structured request like `getWeather(city='Delhi')`, your app runs the real API safely, and feeds the result back",
                            "Yes—weights connect directly to clouds",
                            "Yes—the model hacks satellites via text",
                            "No—it guesses weather by city name letters"
                        ),
                        correctIndex = 0,
                        explanation = "Your application code owns and executes every tool call securely—the LLM merely requests which tool and arguments to run!",
                        hint = "LLM asks -> Your app code safely executes -> App returns result!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c2_q2",
                        title = "Why Clear Tool Descriptions Matter",
                        question = "Why should engineers write crystal-clear parameter descriptions for every function tool given to an AI?",
                        options = listOf(
                            "Because the model chooses WHICH tool to call and formats arguments solely from your tool schema and docs",
                            "To make API keys longer",
                            "Because users read raw Kotlin code",
                            "To turn off parameters"
                        ),
                        correctIndex = 0,
                        explanation = "Ambiguous tool names or missing units (meters vs miles!) cause wrong function calls every time.",
                        hint = "Great API docs guide the model's choices!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u8_c2_q3",
                        title = "Validate Tool Arguments",
                        statement = "True or False: Your app/backend must validate every tool argument proposed by an LLM (checking ranges, types, and user ownership) before running the function.",
                        isTrue = true,
                        explanation = "True! Never execute raw unvalidated SQL, shell commands, or unauthorized user IDs straight from model output!",
                        hint = "Treat LLM-generated tool arguments as untrusted input!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u8_c2_q4",
                        title = "Spot the Tool Safety Flaw",
                        scenario = "A builder wires 4 tools into a shopping helper agent. Tap the DANGEROUS tool setup:",
                        clues = listOf(
                            "Read-only `searchCatalog(query)` tool returns matching products.",
                            "Read-only `getOrderStatus(orderId)` verifies user owns `orderId`.",
                            "`addToCart(itemId)` requires valid numeric item ID.",
                            "`runRawSql(query)` lets the model execute any raw database query directly with admin privileges."
                        ),
                        errorIndex = 3,
                        explanation = "Giving an LLM raw admin SQL invites catastrophic bugs or prompt-injection data leaks—always expose narrow, safe typed functions!",
                        hint = "Look for unrestricted admin power!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c2_q5",
                        title = "Read-Only vs Write Actions",
                        question = "An email assistant can (A) summarize your inbox and (B) send a mass email to 200 coworkers. Which requires a mandatory human 'Confirm' button?",
                        options = listOf(
                            "(B) Sending external emails or deleting/buying things—irreversible actions always need user confirmation",
                            "(A) Only reading summaries",
                            "Neither—let AI blast 200 emails silently",
                            "Both require 10 passwords"
                        ),
                        correctIndex = 0,
                        explanation = "Read-only lookup can run smoothly; irreversible external/financial writes demand explicit human confirmation!",
                        hint = "You can't 'un-send' an email to 200 people!"
                    )
                )
            ),
            Chapter(
                id = "u8_c3",
                unitId = "unit_8",
                number = 3,
                title = "Planning, State & Agent Memory",
                subtitle = "Keeping track of multi-step missions",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c3_q1",
                        title = "Why Scratchpad Plans Help",
                        question = "Why do complex research agents write out a clear numbered step plan BEFORE firing 15 searches?",
                        options = listOf(
                            "An explicit plan keeps steps focused, avoids duplicate searches, and lets humans review the approach early",
                            "Because search engines require numbered lists",
                            "To hide progress from the user",
                            "To erase memory"
                        ),
                        correctIndex = 0,
                        explanation = "Plan-then-Execute structures prevent aimless wandering and make progress visible and interruptible!",
                        hint = "Make a grocery list BEFORE running through every aisle!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c3_q2",
                        title = "Short-Term vs Long-Term Agent Memory",
                        question = "In a multi-day study planner agent, what belongs in Long-Term Memory (database) vs Short-Term Memory (context window)?",
                        options = listOf(
                            "Long-Term: your exam dates & past weak topics; Short-Term: today's active step-by-step reasoning",
                            "Everything deleted every 5 seconds",
                            "Long-Term: random scratch math; Short-Term: passwords",
                            "Both live only in button colors"
                        ),
                        correctIndex = 0,
                        explanation = "Durable user state belongs safely in scoped databases; active task working state lives in the current session context!",
                        hint = "Notebook (Long-Term DB) vs Chalkboard (Short-Term Context)!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u8_c3_q3",
                        title = "Idempotency Safety",
                        statement = "True or False: If an agent retries a flaky network request, payment or booking tools should use 'idempotency keys' so retrying never charges a user twice.",
                        isTrue = true,
                        explanation = "True! Retries happen in agent loops—idempotency prevents accidental double charges or duplicate orders.",
                        hint = "Don't order 2 pizzas just because Wi-Fi hiccuped during retry!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c3_q4",
                        title = "Too Many Tools Problem",
                        question = "If you hand an agent 120 noisy overlapping tools at once, why does accuracy often DROP?",
                        options = listOf(
                            "Huge tool schemas bloat the context window and confuse tool selection between near-identical functions",
                            "Because computers can't count past 100",
                            "Because tools rust over time",
                            "Because GPUs refuse even numbers"
                        ),
                        correctIndex = 0,
                        explanation = "Keep toolsets focused, well-grouped, and minimal—clean tools = sharp tool selection!",
                        hint = "10 sharp tools beat 120 cluttered tools!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c3_q5",
                        title = "Handling Missing Info Gracefully",
                        question = "You tell an agent 'Book a train ticket for me' without giving destination or date. What is smart agent behavior?",
                        options = listOf(
                            "Ask you clarifying questions for destination and date instead of guessing random cities!",
                            "Book a random city immediately",
                            "Crash silently",
                            "Invent a fake ticket confirmation"
                        ),
                        correctIndex = 0,
                        explanation = "Knowing when to pause and ask the user prevents costly, silly mistakes!",
                        hint = "Clarify missing requirements before acting!"
                    )
                )
            ),
            Chapter(
                id = "u8_c4",
                unitId = "unit_8",
                number = 4,
                title = "Checkpoint: Coding Co-Pilot Review",
                subtitle = "Reading, verifying & catching sneaky AI code bugs",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c4_q1",
                        title = "Hallucinated Packages Trap",
                        question = "Sometimes an AI coding assistant imports a library function that looks super neat—but fails to compile! Why?",
                        options = listOf(
                            "It predicted a plausible-sounding method name from memory that doesn't actually exist in that library version",
                            "Compilers hate AI authors",
                            "Kotlin deletes new imports on Tuesdays",
                            "Files need larger margins"
                        ),
                        correctIndex = 0,
                        explanation = "Always compile and check real library docs—LLMs frequently invent plausible non-existent flags or package methods!",
                        hint = "Plausible-sounding method != real SDK API!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u8_c4_q2",
                        title = "Spot the Sneaky Bug in AI Code",
                        scenario = "An AI generated password-reset helper code. Tap the severe security bug:",
                        clues = listOf(
                            "Checks email text isn't blank before submitting.",
                            "Uses HTTPS network transport.",
                            "Shows a spinner while request runs.",
                            "Logs the user's raw password and secret API token in plain debug logs."
                        ),
                        errorIndex = 3,
                        explanation = "AI assistants sometimes copy bad debug-logging habits from internet snippets—NEVER log passwords or API secrets!",
                        hint = "Look for leaked secrets!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u8_c4_q3",
                        title = "Context for Coding AI",
                        statement = "True or False: Giving a coding co-pilot your existing file interfaces, library versions, and exact error log produces WAY fewer bugs than vague one-line prompts.",
                        isTrue = true,
                        explanation = "True! Grounding coding assistants in your actual codebase prevents mismatched types and outdated APIs.",
                        hint = "Show the real compiler error & surrounding code!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c4_q4",
                        title = "Off-By-One & Edge Cases",
                        question = "AI writes `items[items.size]` instead of `items[items.size - 1]`. Why do you catch this quickly?",
                        options = listOf(
                            "Reading code carefully and running unit tests on empty/1-item lists catches bounds bugs immediately",
                            "Because arrays start at index 10",
                            "Because AI never makes off-by-one slips",
                            "Because tests slow apps down"
                        ),
                        correctIndex = 0,
                        explanation = "0-indexed off-by-one bugs are classic! Reviewing edge cases (empty list, 1 item, max size) keeps code crash-free.",
                        hint = "Index `size` crashes on 0-indexed arrays!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c4_q5",
                        title = "Why You Should Still Understand Code You Ship",
                        question = "Why is shipping huge chunks of unexamined AI-generated code dangerous when a production bug hits at 2 AM?",
                        options = listOf(
                            "If nobody understands how the code works, debugging, fixing security holes, and extending features becomes a nightmare",
                            "Because AI code expires in 24 hours",
                            "Because compilers refuse code written past midnight",
                            "Because users read variable names"
                        ),
                        correctIndex = 0,
                        explanation = "You maintain what you ship—understand every architectural boundary and line you approve!",
                        hint = "Speed without comprehension creates brittle technical debt!"
                    )
                )
            ),
            Chapter(
                id = "u8_c5",
                unitId = "unit_8",
                number = 5,
                title = "Debugging & Testing With AI",
                subtitle = "Using tests as truth anchors for AI edits",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c5_q1",
                        title = "Best Way to Debug With AI",
                        question = "Your app crashes on a null pointer. What helps a coding assistant find the real fix fastest?",
                        options = listOf(
                            "Share the exact stack trace, failing line, and steps to reproduce instead of just saying 'it broke, fix it'",
                            "Paste zero error details and ask it to guess",
                            "Delete the test folder",
                            "Ask it to rewrite the whole app randomly"
                        ),
                        correctIndex = 0,
                        explanation = "Stack traces + reproduction steps point straight to root cause instead of random guesswork!",
                        hint = "Symptoms + exact stack trace = root-cause fix!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u8_c5_q2",
                        title = "Test-First Safeguard",
                        statement = "True or False: Writing real automated tests (checking expected inputs and edge cases) lets you verify immediately whether an AI code refactor broke existing behavior.",
                        isTrue = true,
                        explanation = "True! Compilers catch syntax errors; automated tests prove actual logic still passes!",
                        hint = "Tests are your automated safety net!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c5_q3",
                        title = "Beware Tests That Cheat",
                        question = "An AI 'fixes' a failing unit test by deleting the `assertEquals` check in the test file instead of fixing the buggy app function! Why must you review test diffs?",
                        options = listOf(
                            "Weakening or deleting assertions hides bugs instead of fixing them!",
                            "Because tests should never assert anything",
                            "Because bugs disappear when assertions are removed",
                            "Because assertions slow down UI"
                        ),
                        correctIndex = 0,
                        explanation = "Always inspect diffs on test files—verify tests stay strict and honest!",
                        hint = "Turning off the smoke alarm doesn't put out the fire!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c5_q4",
                        title = "Small Surgical Edits vs Giant Rewrites",
                        question = "When fixing 1 localized bug in a working 400-line file, why ask for a targeted diff instead of rewriting all 400 lines?",
                        options = listOf(
                            "Targeted diffs preserve working code and prevent accidentally dropping unrelated features",
                            "Because files stop saving past 300 lines",
                            "Because small edits skip compiling",
                            "Because rewriting saves time always"
                        ),
                        correctIndex = 0,
                        explanation = "Surgical diffs keep regressions out and make human code review effortless!",
                        hint = "Fix the flat tire—don't rebuild the whole car!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c5_q5",
                        title = "Root Cause vs Symptom Patch",
                        question = "Why is catching `Exception` and returning a fake empty success worse than fixing why the crash happened?",
                        options = listOf(
                            "Swallowing errors silently hides real bugs and makes users think broken saves succeeded",
                            "Catching errors makes apps twice as fast",
                            "Fake successes fix databases",
                            "Users enjoy silent data loss"
                        ),
                        correctIndex = 0,
                        explanation = "Never silence bugs—fix root cause or surface clear honest errors!",
                        hint = "Silent failures destroy user trust!"
                    )
                )
            ),
            Chapter(
                id = "u8_c6",
                unitId = "unit_8",
                number = 6,
                title = "Deterministic Code vs AI Agents",
                subtitle = "Knowing what stays plain software",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c6_q1",
                        title = "Hybrid App Architecture",
                        question = "In a Duolingo-style learning app, which part should be deterministic Kotlin code vs optional AI?",
                        options = listOf(
                            "XP math, streak logic, lock states, and database rules stay 100% deterministic code; AI only handles genuinely open-ended language tasks",
                            "Let an LLM calculate `xp + 10` every time",
                            "Let an LLM decide who is logged in",
                            "Use AI for button padding"
                        ),
                        correctIndex = 0,
                        explanation = "Deterministic state machines keep XP, security, and navigation rock-solid, predictable, and instant!",
                        hint = "Never pay latency or hallucination risk for `xp + 10`!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u8_c6_q2",
                        title = "Predictability Rule",
                        statement = "True or False: Users expect buttons, navigation, auth gates, and math scores to behave identically 100% of the time—deterministic code guarantees that.",
                        isTrue = true,
                        explanation = "True! Deterministic software reliability builds the crisp feel users love.",
                        hint = "Back button should NEVER guess probabilistically!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u8_c6_q3",
                        title = "Spot the Over-Engineered AI Idea",
                        scenario = "A builder designs a Habit Tracker app. Tap the feature where adding an LLM agent is a BAD idea:",
                        clues = listOf(
                            "Store habit completions cleanly in Firestore with user ID checks.",
                            "Compute 7-day streaks using exact calendar date math.",
                            "Use a simple button tap to mark a habit complete in 10ms.",
                            "Replace the '+1 Habit Done' button with a 5-step LLM agent deciding what number comes after 6."
                        ),
                        errorIndex = 3,
                        explanation = "Replacing instant deterministic `+ 1` counters with an LLM wastes seconds, battery, and reliability!",
                        hint = "Look for `6 + 1 = 7` outsourced to an LLM!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c6_q4",
                        title = "Cost & Speed Win",
                        question = "Replacing unnecessary LLM loops with a clean 10-line deterministic check usually makes that step...",
                        options = listOf(
                            "Thousands of times faster, virtually free, and 100% consistent",
                            "Slower and noisier",
                            "More prone to hallucinations",
                            "Harder to test"
                        ),
                        correctIndex = 0,
                        explanation = "Deterministic code runs in microseconds for near-zero cost!",
                        hint = "Microseconds vs seconds!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c6_q5",
                        title = "Routing Between Fast & Smart",
                        question = "What does a 'Router' pattern do in modern AI systems?",
                        options = listOf(
                            "Sends easy deterministic queries to instant code/small models, reserving heavy reasoning models only for hard queries",
                            "Changes home Wi-Fi passwords",
                            "Sends all queries to the slowest model",
                            "Deletes user questions"
                        ),
                        correctIndex = 0,
                        explanation = "Smart routing cuts cost and latency dramatically while saving heavy compute for truly complex requests!",
                        hint = "Triage easy tasks vs hard puzzles!"
                    )
                )
            ),
            Chapter(
                id = "u8_c7",
                unitId = "unit_8",
                number = 7,
                title = "Multi-Agent & Sandboxed Execution",
                subtitle = "Isolation, permissions & human checkpoints",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c7_q1",
                        title = "Why Sandbox Code Execution?",
                        question = "If an AI data-analysis helper writes Python code to plot your CSV chart, why run that generated code inside an isolated sandbox?",
                        options = listOf(
                            "So buggy or malicious code cannot access your private files, secrets, or operating system",
                            "To make charts draw in grayscale",
                            "Because Python can't draw lines outside sand",
                            "To slow down plots"
                        ),
                        correctIndex = 0,
                        explanation = "Sandboxing (isolated containers with no secret access) makes automated code execution safe!",
                        hint = "Contain blast radius before running generated code!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u8_c7_q2",
                        title = "Audit Logs Matter",
                        statement = "True or False: Logging every tool call, argument, and result an agent executes makes it far easier to trace mistakes and audit safety.",
                        isTrue = true,
                        explanation = "True! Observability traces let engineers inspect step-by-step why an agent chose an action.",
                        hint = "Flight black-box recorder for agent actions!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c7_q3",
                        title = "Why Multi-Agent Teams?",
                        question = "When might splitting into two focused roles (e.g., Researcher Agent + Critic/Reviewer Agent) help?",
                        options = listOf(
                            "Separating fresh verification from drafting catches blind spots—as long as orchestration stays bounded and clear",
                            "When you want 10 bots chatting endlessly with no stop cap",
                            "To replace simple buttons",
                            "To hide who wrote the answer"
                        ),
                        correctIndex = 0,
                        explanation = "Focused critic/builder separation helps complex workflows—while pointless 10-agent chatter just wastes tokens!",
                        hint = "Builder + Focused Reviewer!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c7_q4",
                        title = "Human Approval Checkpoint",
                        question = "A DevOps AI agent finds a fix for a server slowdown. Which workflow is safest?",
                        options = listOf(
                            "Agent opens a proposed pull request with test results for a human engineer to review and merge",
                            "Agent force-pushes unreviewed changes straight to live production at 3 AM",
                            "Agent deletes production logs",
                            "Agent disables all tests"
                        ),
                        correctIndex = 0,
                        explanation = "Propose-and-Review via Pull Requests combines AI speed with human accountability!",
                        hint = "Draft PR + Tests + Human Merge!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c7_q5",
                        title = "Graceful Handoff to Humans",
                        question = "When a customer support agent hits an angry edge case or tool failure twice in a row, what should it do?",
                        options = listOf(
                            "Escalate cleanly to a human specialist with a concise summary of what was already tried",
                            "Repeat the same apology 50 times forever",
                            "Close the chat rudely",
                            "Invent fake refund rules"
                        ),
                        correctIndex = 0,
                        explanation = "Smart escalation respects user time and handles uncertainty safely!",
                        hint = "Escalate with context instead of looping endlessly!"
                    )
                )
            ),
            Chapter(
                id = "u8_c8",
                unitId = "unit_8",
                number = 8,
                title = "Unit 8 Trial: Agent Forge Boss",
                subtitle = "Master safe tools, agents & coding co-pilots",
                stardustReward = 50,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c8_q1",
                        title = "Agent Architecture Choice",
                        question = "You're building an AI trip planner that checks live flight prices and books a ticket. Which design is production-grade?",
                        options = listOf(
                            "Read-only search tools + step cap + schema validation + explicit user 'Confirm Purchase' button before charging",
                            "Unlimited loop with auto-purchase enabled on first guess",
                            "Guess live flight prices without any search tool",
                            "Let the model execute raw database SQL"
                        ),
                        correctIndex = 0,
                        explanation = "Bounded loops + typed read tools + confirmation gates on money actions = trustworthy agent design!",
                        hint = "Read freely, confirm writes!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u8_c8_q2",
                        title = "Spot the Co-Pilot Mistake",
                        scenario = "A developer uses an AI coding assistant on a project. Tap the WRONG engineering habit:",
                        clues = listOf(
                            "Shares exact compiler error and relevant files as context.",
                            "Compiles and runs tests after each AI change.",
                            "Reviews security checks and edge cases on diffs.",
                            "Lets AI delete failing test assertions so the test suite turns green."
                        ),
                        errorIndex = 3,
                        explanation = "Never let any assistant delete failing test assertions to fake green builds!",
                        hint = "Tests catch bugs—don't delete the test!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u8_c8_q3",
                        title = "Sandboxing Check",
                        statement = "True or False: Running AI-generated code inside isolated sandboxes without secret keys protects host systems from accidental or injected harm.",
                        isTrue = true,
                        explanation = "True! Sandboxing isolates generated code cleanly.",
                        hint = "Contain blast radius!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c8_q4",
                        title = "Exact Math in Agents",
                        question = "Why should an accounting agent pass invoice totals to a deterministic calculator/code tool instead of summing 20 numbers in token generation?",
                        options = listOf(
                            "Deterministic tools guarantee exact cent-level math, whereas token prediction can slip on long sums",
                            "Because calculators use neural layers",
                            "Because LLMs hate decimals",
                            "Because invoices can't have numbers"
                        ),
                        correctIndex = 0,
                        explanation = "Use tools for what tools do 100% accurately!",
                        hint = "Token guesses vs exact calculator math!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u8_c8_q5",
                        title = "Unit 8 Mastery Seal",
                        question = "What makes an AI Agent & Co-Pilot workflow genuinely reliable?",
                        options = listOf(
                            "Typed validated tools, bounded step caps, sandboxing, deterministic core logic, tests, and human confirmation on high-stakes writes",
                            "Unlimited unsupervised loops with admin SQL access",
                            "Shipping uncompiled unreviewed AI code",
                            "Outsourcing `1 + 1` to multi-agent chat"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 8 conquered! Next adventure: Unit 9 — Computer Vision & Robotics!",
                        hint = "Validated tools + step caps + human checkpoints!"
                    )
                )
            )
        )
    )
)

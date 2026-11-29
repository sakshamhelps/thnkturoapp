package com.example.data

import com.example.ui.theme.World9Color
import com.example.ui.theme.World10Color

val units9To10: List<WorldUnit> = listOf(
    // UNIT 9 — COMPUTER VISION & ROBOTICS (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_9",
        number = 9,
        title = "Computer Vision & Robotics",
        subtitle = "Pixels, object detection, segmentation, sensor fusion & physical AI",
        themeColor = World9Color,
        badgeLabel = "Vision Core",
        learningGoal = "Understand how cameras become numeric grids, classification vs detection vs segmentation, video tracking, sensor fusion, sim-to-real transfer, and autonomous safety.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "From Pixels to Meaning",
                keyTakeaway = "Cameras record grids of RGB brightness integers; Vision AI detects edges, textures, and objects from those grids.",
                everydayAnalogy = "Zooming out on a mosaic tile floor until colored tiles reveal a picture.",
                diagramType = DiagramType.NEURAL_LAYERS
            ),
            GuidebookNote(
                title = "Classify vs Detect vs Segment",
                keyTakeaway = "Classification names the whole photo; Detection draws bounding boxes; Segmentation outlines exact object pixels.",
                everydayAnalogy = "Saying 'dog photo' vs circling each dog vs tracing each dog's exact silhouette.",
                diagramType = DiagramType.DATA_PIPELINE
            ),
            GuidebookNote(
                title = "Sensor Fusion in Robotics",
                keyTakeaway = "Robots blend cameras, Lidar/depth, radar, and wheel encoders so one sensor covers another's blind spot.",
                everydayAnalogy = "Using both your eyes AND your ears when crossing a busy street in fog.",
                diagramType = DiagramType.ETHICS_SHIELD
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u9_c1",
                unitId = "unit_9",
                number = 1,
                title = "How Cameras Become Numbers",
                subtitle = "Pixels, resolution & color channels",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c1_q1",
                        title = "What Vision AI Actually Reads",
                        question = "When a camera captures a cute puppy photo, what raw input does a Computer Vision model actually receive?",
                        options = listOf(
                            "A huge grid of Red, Green, and Blue pixel brightness numbers",
                            "A paragraph describing fur texture",
                            "A tiny physical puppy inside RAM",
                            "Sound waves"
                        ),
                        correctIndex = 0,
                        explanation = "Digital images are 3D numeric arrays (height x width x RGB channels) ranging 0–255 per channel!",
                        hint = "Think RGB pixel matrices!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c1_q2",
                        title = "Why Lighting Confuses Early Vision",
                        question = "Why can shining a bright flashlight directly across half of a photo change raw pixel numbers drastically?",
                        options = listOf(
                            "Every RGB brightness value spikes even though the underlying physical object didn't change!",
                            "Flashlights delete pixels",
                            "Objects change species in bright light",
                            "Cameras switch to text mode"
                        ),
                        correctIndex = 0,
                        explanation = "Raw RGB numbers shift wildly with shadows and glare—so models need diverse lighting data and normalization!",
                        hint = "Same object, totally different 0–255 brightness numbers!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u9_c1_q3",
                        title = "Resolution Tradeoff",
                        statement = "True or False: Doubling image width AND height (4x as many pixels) gives sharper tiny details, while requiring much more GPU memory and compute.",
                        isTrue = true,
                        explanation = "True! 2x width x 2x height = 4x pixels—so vision apps pick just enough resolution for the task!",
                        hint = "2x2 = 4x pixel area!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c1_q4",
                        title = "What Does OCR Do?",
                        question = "When your phone lets you copy text straight out of a photo of a street sign, which vision technology turns pixels into characters?",
                        options = listOf(
                            "OCR (Optical Character Recognition)—detecting text boxes and classifying letter shapes",
                            "Audio spectrogram decoding",
                            "Weather prediction",
                            "Sorting numbers alphabetically"
                        ),
                        correctIndex = 0,
                        explanation = "OCR finds text regions in pixels and converts visual strokes into editable digital strings!",
                        hint = "Optical Character Recognition!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c1_q5",
                        title = "Color Channel Trap",
                        question = "If you convert medical X-rays or barcodes to grayscale instead of RGB, why is that often smarter?",
                        options = listOf(
                            "Color adds zero helpful info there, while cutting input size by 3x speeds up training and avoids color noise",
                            "Because grayscale is always blurry",
                            "Because barcodes only work in neon pink",
                            "Because RGB crashes grayscale screens"
                        ),
                        correctIndex = 0,
                        explanation = "1-channel grayscale simplifies inputs whenever shape/contrast carries all the real signal!",
                        hint = "3 channels -> 1 channel when color isn't needed!"
                    )
                )
            ),
            Chapter(
                id = "u9_c2",
                unitId = "unit_9",
                number = 2,
                title = "Classify vs Detect vs Segment",
                subtitle = "Three levels of visual understanding",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c2_q1",
                        title = "Which Vision Task Fits Best?",
                        question = "A self-driving car needs to know the EXACT location and size of 4 pedestrians and 2 cyclists on screen. Which task is needed?",
                        options = listOf(
                            "Object Detection—drawing bounding boxes and labels around every item in the frame",
                            "Whole-image classification ('This is a street')",
                            "Random clustering",
                            "Text translation"
                        ),
                        correctIndex = 0,
                        explanation = "Classification gives 1 global tag; Object Detection localizes multiple objects with bounding boxes!",
                        hint = "You need WHERE each person is, not just 'Street'!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c2_q2",
                        title = "When Pixel Segmentation Wins",
                        question = "Portrait Mode blurs everything behind your hair without blurring your ears. Why isn't a rectangular bounding box good enough?",
                        options = listOf(
                            "A rectangle includes background corners around curved shoulders and hair—Semantic/Instance Segmentation traces exact pixel outlines",
                            "Rectangles can't draw vertical lines",
                            "Hair is invisible to cameras",
                            "Portrait mode blurs faces intentionally"
                        ),
                        correctIndex = 0,
                        explanation = "Pixel-level segmentation masks trace exact silhouettes so background blur hugs curves cleanly!",
                        hint = "Rectangular box vs exact silhouette mask!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u9_c2_q3",
                        title = "Intersection over Union (IoU)",
                        statement = "True or False: Object detectors grade how accurate a predicted bounding box is by measuring overlap ('IoU') against the human ground-truth box.",
                        isTrue = true,
                        explanation = "True! Intersection over Union measures how tightly a box hugs the real object.",
                        hint = "Overlap area / combined area!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c2_q4",
                        title = "Removing Duplicate Boxes (NMS)",
                        question = "If a detector draws 5 slightly shifted boxes around the exact same dog, what post-step cleans them into 1 crisp box?",
                        options = listOf(
                            "Non-Maximum Suppression (NMS)—keeping the highest-confidence box and suppressing overlapping duplicates",
                            "Deleting the dog from the photo",
                            "Averaging all colors to gray",
                            "Doubling image resolution"
                        ),
                        correctIndex = 0,
                        explanation = "NMS turns cluttered overlapping detections into clean single boxes per object!",
                        hint = "Pick the best box, suppress overlapping clones!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u9_c2_q5",
                        title = "Pick the Wrong Vision Pairing",
                        scenario = "Four app teams pick Computer Vision tasks. Tap the mismatched choice:",
                        clues = listOf(
                            "Plant ID app naming 1 centered flower -> Image Classification.",
                            "Warehouse counting boxes on a shelf -> Object Detection.",
                            "Virtual background cutout for video calls -> Pixel Segmentation.",
                            "Measuring exact surgical tumor boundary pixels -> Single yes/no image classification tag with zero location."
                        ),
                        errorIndex = 3,
                        explanation = "Measuring exact tumor boundaries requires pixel-accurate Segmentation, never a location-less tag!",
                        hint = "Exact boundaries require pixel masks!"
                    )
                )
            ),
            Chapter(
                id = "u9_c3",
                unitId = "unit_9",
                number = 3,
                title = "Video, Pose & Motion Tracking",
                subtitle = "Seeing change across frames in time",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c3_q1",
                        title = "Why Single Frames Miss Action",
                        question = "Looking at 1 frozen frame of a hand near a door handle, why can't you tell if someone is OPENING or CLOSING the door?",
                        options = listOf(
                            "Direction of motion only exists across multiple consecutive video frames over time",
                            "Door handles have no pixels",
                            "Single frames have no color",
                            "Cameras blur handles always"
                        ),
                        correctIndex = 0,
                        explanation = "Temporal models and Optical Flow compare frames t and t+1 to understand velocity and action direction!",
                        hint = "A still snapshot freezes motion direction!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c3_q2",
                        title = "How Fitness AI Tracks Form",
                        question = "Workout form apps draw stick-figure dots on your shoulders, elbows, and knees. What vision capability is this?",
                        options = listOf(
                            "Human Pose Estimation—predicting 2D/3D skeleton keypoint coordinates",
                            "Text tokenization",
                            "Audio pitch shifting",
                            "Spam classification"
                        ),
                        correctIndex = 0,
                        explanation = "Pose estimation tracks joint keypoints cleanly so geometry rules can check squat depth or posture!",
                        hint = "Skeleton joint keypoints!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u9_c3_q3",
                        title = "Object Tracking IDs",
                        statement = "True or False: Video object tracking links detections across frames ('Person #3' stays 'Person #3') even if someone briefly walks behind a signpost.",
                        isTrue = true,
                        explanation = "True! Multi-object tracking uses motion prediction and appearance clues to preserve identities across brief occlusions.",
                        hint = "Detection finds per frame; Tracking links identity over time!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c3_q4",
                        title = "Real-Time Frame Budget",
                        question = "At 30 frames per second, how much total time does a live AR camera model have to process each frame before stuttering?",
                        options = listOf(
                            "About 33 milliseconds max—so speed and lightweight models are essential",
                            "About 5 full seconds per frame",
                            "About 1 minute",
                            "Time doesn't matter for live video"
                        ),
                        correctIndex = 0,
                        explanation = "1000ms / 30 = 33.3ms! Real-time vision demands super-efficient architectures and hardware acceleration.",
                        hint = "1 second / 30 frames = ?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c3_q5",
                        title = "Privacy in Public Cameras",
                        question = "When deploying smart traffic-counting cameras at intersections, what privacy-by-design step protects citizens?",
                        options = listOf(
                            "Count vehicles/pedestrians locally on-device and discard raw faces/license plates immediately without cloud storage",
                            "Upload continuous 4K face recordings forever",
                            "Broadcast live home addresses",
                            "Skip security rules"
                        ),
                        correctIndex = 0,
                        explanation = "Processing counts on-edge and discarding raw identifiable frames delivers helpful analytics with strong privacy!",
                        hint = "Keep anonymous counts, discard raw identity video!"
                    )
                )
            ),
            Chapter(
                id = "u9_c4",
                unitId = "unit_9",
                number = 4,
                title = "Checkpoint: Depth, Lidar & Sensor Fusion",
                subtitle = "How robots perceive 3D space safely",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c4_q1",
                        title = "2D Camera Blind Spot",
                        question = "Why can a single regular camera get tricked by a giant painted mural of a tunnel on a flat wall?",
                        options = listOf(
                            "A single 2D photo lacks direct depth/distance measurement—making flat paintings look 3D!",
                            "Walls block Wi-Fi",
                            "Cameras can't see gray paint",
                            "Tunnels have zero edges"
                        ),
                        correctIndex = 0,
                        explanation = "Depth sensors (Lidar, stereo cameras, radar) measure real physical distance so robots never drive into painted walls!",
                        hint = "2D pixels vs real 3D distance!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c4_q2",
                        title = "Why Combine Sensors ('Fusion')?",
                        question = "Cameras read street sign colors great but struggle in blinding sun or pitch dark; Radar measures speed cleanly in fog yet can't read text. What solves both?",
                        options = listOf(
                            "Sensor Fusion—combining camera, radar, and Lidar signals so strengths complement weaknesses",
                            "Turning off all cameras forever",
                            "Using radar to read font sizes",
                            "Driving twice as fast in fog"
                        ),
                        correctIndex = 0,
                        explanation = "Multi-sensor fusion builds reliable 3D awareness across rain, glare, fog, and night!",
                        hint = "Redundant complementary sensors = safety!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u9_c4_q3",
                        title = "SLAM Intuition",
                        statement = "True or False: Delivery robots use SLAM (Simultaneous Localization and Mapping) to build a map of an unfamiliar hallway WHILE tracking where they are inside it.",
                        isTrue = true,
                        explanation = "True! SLAM lets mobile robots navigate indoors where GPS doesn't reach reliably.",
                        hint = "Mapping + locating yourself at the same time!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c4_q4",
                        title = "Point Clouds Explained",
                        question = "What does a Lidar laser scanner output to describe a room in 3D?",
                        options = listOf(
                            "A 3D 'point cloud' of millions of `(x, y, z)` distance measurements bounced off surfaces",
                            "A list of English adjectives",
                            "An MP3 audio file",
                            "A 2D spreadsheet of names"
                        ),
                        correctIndex = 0,
                        explanation = "Measuring laser round-trip time builds ultra-precise 3D spatial geometry!",
                        hint = "Millions of 3D distance dots = point cloud!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u9_c4_q5",
                        title = "Spot the Sensor Myth",
                        scenario = "Four facts explain robot perception. Tap the FALSE statement:",
                        clues = listOf(
                            "Stereo cameras estimate depth just like two human eyes comparing slightly shifted views.",
                            "Radar handles rain and fog well while measuring object speed via Doppler shift.",
                            "Sensor fusion combines multiple imperfect sensors for safer reliability.",
                            "A cheap single 2D webcam alone measures exact millimeter distance to every fog cloud automatically."
                        ),
                        errorIndex = 3,
                        explanation = "Single 2D cameras lack direct depth measurement and struggle in dense fog!",
                        hint = "Look for magic depth from 1 flat webcam in fog!"
                    )
                )
            ),
            Chapter(
                id = "u9_c5",
                unitId = "unit_9",
                number = 5,
                title = "Physical Robotics & Control Loops",
                subtitle = "Sense -> Think -> Act at millisecond speeds",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c5_q1",
                        title = "Sense -> Plan -> Act Loop",
                        question = "What happens in a physical robot's core control loop every few milliseconds?",
                        options = listOf(
                            "Read sensors -> Estimate state/plan motion -> Send safe motor commands -> Repeat immediately",
                            "Plan once at the factory -> Close eyes -> Run motors blindly",
                            "Ask a chatbot every millisecond over slow internet",
                            "Wait 10 seconds before braking"
                        ),
                        correctIndex = 0,
                        explanation = "Closed-loop feedback continuously adjusts motors from real sensor readings—just like balancing a broomstick on your finger!",
                        hint = "Try balancing a broom with your eyes closed vs open!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c5_q2",
                        title = "Why Force & Touch Sensors Matter",
                        question = "When a warehouse robot arm picks up a ripe tomato or glass jar, why isn't vision alone enough?",
                        options = listOf(
                            "Tactile/force feedback keeps grip gentle enough not to crush delicate objects while holding firmly",
                            "Tomatoes are invisible to cameras",
                            "Force sensors paint tomatoes red",
                            "Glass jars have zero weight"
                        ),
                        correctIndex = 0,
                        explanation = "Tactile sensing prevents crushing fragile items or dropping slippery ones!",
                        hint = "Eyes see shape; touch feels pressure & slip!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u9_c5_q3",
                        title = "Hardware Safety Stops",
                        statement = "True or False: Industrial and home robots pair AI planners with strict deterministic hardware limits (like max speed, torque caps, and physical emergency stop buttons).",
                        isTrue = true,
                        explanation = "True! Deterministic safety layers guarantee physical harm can't occur even if an AI vision module makes a weird mistake.",
                        hint = "Never let AI override physical safety limits!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c5_q4",
                        title = "Why Manipulation Is So Hard",
                        question = "Why can robots weld car doors at exact spots in factories yet struggle to unpack a random messy kitchen dishwasher?",
                        options = listOf(
                            "Factories control exact part positions; messy homes vary infinitely in shape, clutter, wetness, and lighting",
                            "Dishwashers block electricity",
                            "Plates don't follow physics",
                            "Homes lack Wi-Fi"
                        ),
                        correctIndex = 0,
                        explanation = "Unstructured physical environments demand generalizing across endless shapes, friction, and clutter!",
                        hint = "Controlled factory jig vs unpredictable messy kitchen!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c5_q5",
                        title = "Imitation Learning in Robots",
                        question = "How do modern 'Vision-Language-Action' robots learn tricky tasks like folding shirts faster?",
                        options = listOf(
                            "Practicing from thousands of human teleoperation demonstrations paired with camera views and motor trajectories",
                            "Reading a Wikipedia article on shirts",
                            "Spinning motors randomly forever",
                            "Downloading PDF manuals"
                        ),
                        correctIndex = 0,
                        explanation = "Learning from diverse human demonstrations (imitation learning) teaches smooth hand-eye coordination directly!",
                        hint = "Show the robot how human hands do it!"
                    )
                )
            ),
            Chapter(
                id = "u9_c6",
                unitId = "unit_9",
                number = 6,
                title = "Sim-to-Real Transfer",
                subtitle = "Training safely in 3D physics worlds first",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c6_q1",
                        title = "Why Train Robots in Simulation?",
                        question = "Why do robotics labs practice millions of walking or grasping trials inside 3D physics simulators BEFORE trying on real metal robots?",
                        options = listOf(
                            "Simulators run faster than real time and let robots fall 100,000 times safely without breaking expensive hardware",
                            "Real robots cannot learn outdoors",
                            "Simulators use zero electricity",
                            "Gravity doesn't exist in real life"
                        ),
                        correctIndex = 0,
                        explanation = "Crashing 50,000 times in simulation costs pennies; crashing a $50,000 robot arm once is painful!",
                        hint = "Safe, super-fast virtual crashes!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c6_q2",
                        title = "What Is the 'Sim-to-Real Gap'?",
                        question = "A robot walks flawlessly in a clean 3D video-game simulator—then trips immediately on a real carpet! WHY?",
                        options = listOf(
                            "Real friction, lighting, camera noise, motor backlash, and soft carpets differ subtly from neat simulator equations",
                            "Because real carpets have hidden passwords",
                            "Because simulators run on Saturdays only",
                            "Because robots hate soft rugs"
                        ),
                        correctIndex = 0,
                        explanation = "Differences between virtual physics/rendering and messy physical reality create the Sim-to-Real gap!",
                        hint = "Perfect virtual physics vs messy real carpet!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u9_c6_q3",
                        title = "Domain Randomization Trick",
                        statement = "True or False: Randomly varying lighting, textures, object weights, and floor friction inside the simulator helps robot policies transfer cleanly to real rooms.",
                        isTrue = true,
                        explanation = "True! 'Domain randomization' makes the real world feel like just another slightly weird variation the robot already practiced!",
                        hint = "Practice on 1,000 random simulated floors so real floor feels easy!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c6_q4",
                        title = "Digital Twins in Industry",
                        question = "Before changing a real warehouse conveyor layout, why build a 'Digital Twin' simulation synced with live sensors?",
                        options = listOf(
                            "To spot traffic bottlenecks and test AI routing safely before touching expensive physical machines",
                            "To clone workers digitally",
                            "To make warehouse roofs transparent",
                            "To delete sensor logs"
                        ),
                        correctIndex = 0,
                        explanation = "Digital Twins let engineers stress-test changes safely in software before modifying real factories!",
                        hint = "Test warehouse upgrades virtually before moving steel!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c6_q5",
                        title = "Real-World Fine-Tuning",
                        question = "After pretraining a robot in simulation, why do engineers still run careful supervised real-world tests?",
                        options = listOf(
                            "To calibrate away subtle Sim-to-Real differences and verify safety around real physical quirks",
                            "To erase simulation weights completely",
                            "Because simulators can't render colors",
                            "To turn off sensors"
                        ),
                        correctIndex = 0,
                        explanation = "Sim pretraining + careful real-world validation delivers the safest, fastest robotics pipeline!",
                        hint = "Sim gets you 90% there; real tests prove safety!"
                    )
                )
            ),
            Chapter(
                id = "u9_c7",
                unitId = "unit_9",
                number = 7,
                title = "Autonomous Systems & Edge Cases",
                subtitle = "Handling the weird 1% of the real world",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c7_q1",
                        title = "The Long Tail of Weird Cases",
                        question = "Why is going from 95% self-driving capability to 99.999% taking years longer than engineers once guessed?",
                        options = listOf(
                            "The 'long tail' of rare weird events—like a person in a T-Rex costume pushing a stroller across flooded cones at dusk",
                            "Because steering wheels wear out",
                            "Because maps only cover highways",
                            "Because cars can't turn left"
                        ),
                        correctIndex = 0,
                        explanation = "Real roads produce infinite rare combinations never seen before—handling the long tail safely is the central robotics challenge!",
                        hint = "Normal sunny lanes are easy; bizarre rare edge cases are hard!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u9_c7_q2",
                        title = "Fail-Safe Fallback",
                        statement = "True or False: When an autonomous drone's vision gets blinded by heavy rain or sudden failure, it should execute a safe minimal fallback (like controlled hover/land) instead of guessing wildly.",
                        isTrue = true,
                        explanation = "True! Graceful fail-safe modes prevent dangerous out-of-control motion when confidence drops!",
                        hint = "Fail safe, never fail recklessly!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c7_q3",
                        title = "Shadow Mode Testing",
                        question = "Before letting a new driving perception update steer real cars, what does running it in 'Shadow Mode' mean?",
                        options = listOf(
                            "Running the new AI silently in the background alongside real drivers/systems to compare predictions safely without touching controls",
                            "Only driving at night in shadows",
                            "Turning off dashboard screens",
                            "Deleting steering brakes"
                        ),
                        correctIndex = 0,
                        explanation = "Shadow testing collects real-world evaluation miles with zero physical risk!",
                        hint = "Observe silently first before giving control!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u9_c7_q4",
                        title = "Spot the Unsafe Robotics Shortcut",
                        scenario = "A delivery drone startup prepares for city testing. Tap the UNSAFE shortcut:",
                        clues = listOf(
                            "Run redundant GPS + vision + altitude barometer sensors.",
                            "Enforce deterministic no-fly geo-fences near airports.",
                            "Add automatic safe-landing fallback if battery drops low.",
                            "Skip rain/wind edge-case testing because the drone flew fine on 1 calm sunny afternoon."
                        ),
                        errorIndex = 3,
                        explanation = "Never judge physical safety from 1 calm sunny test—test weather, wind gusts, and sensor faults systematically!",
                        hint = "Real skies aren't always sunny and calm!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c7_q5",
                        title = "Why Operational Design Domain (ODD) Exists",
                        question = "What does defining an autonomous system's 'Operational Design Domain' mean?",
                        options = listOf(
                            "Explicitly stating exact conditions where it is certified safe (e.g., mapped city streets under 40 km/h in clear weather) and pausing outside them",
                            "Designing its app store logo",
                            "Letting it run anywhere on Earth on Day 1",
                            "Ignoring speed limits"
                        ),
                        correctIndex = 0,
                        explanation = "Bounded deployment domains keep autonomous machines safely inside tested environments!",
                        hint = "Know exact safe limits and stay inside them!"
                    )
                )
            ),
            Chapter(
                id = "u9_c8",
                unitId = "unit_9",
                number = 8,
                title = "Unit 9 Trial: Vision Core Boss",
                subtitle = "Master pixels, 3D sensing & physical AI",
                stardustReward = 50,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c8_q1",
                        title = "Picking the Right Vision Tool",
                        question = "A recycling conveyor belt needs to locate and grab 8 overlapping plastic bottles moving past at 30 FPS. Which vision method fits?",
                        options = listOf(
                            "Fast real-time Instance Segmentation / Object Detection synced with belt speed and gripper force sensors",
                            "Whole-photo classification saying 'Bottles exist'",
                            "Slow 10-second offline diffusion generator",
                            "Text-only chatbot"
                        ),
                        correctIndex = 0,
                        explanation = "Real-time detection/segmentation + tactile gripper feedback solves moving pick-and-place cleanly!",
                        hint = "Need exact locations + fast FPS + touch sensing!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u9_c8_q2",
                        title = "Sim-to-Real Mastery",
                        statement = "True or False: Domain randomization during 3D simulation helps robot policies survive messy lighting and friction changes in the real world.",
                        isTrue = true,
                        explanation = "True! Practiced variation bridges the Sim-to-Real gap.",
                        hint = "Practice variety in sim -> robustness in real life!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u9_c8_q3",
                        title = "Spot the Vision Architecture Flaw",
                        scenario = "An autonomous warehouse cart team reviews their design. Tap the flaw:",
                        clues = listOf(
                            "Fuse wheel encoders, depth Lidar, and camera detection.",
                            "Keep hardwired emergency bumper stop switches independent of AI.",
                            "Run perception locally on-board with strict millisecond latency.",
                            "Rely purely on a single 2D webcam streamed over slow public Wi-Fi to stop before hitting workers."
                        ),
                        errorIndex = 3,
                        explanation = "Safety-critical obstacle braking must run locally with redundant depth + deterministic safety stops—never over laggy Wi-Fi!",
                        hint = "Lagging Wi-Fi + 1 flat camera for braking = disaster!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c8_q4",
                        title = "Temporal Video Clues",
                        question = "Why can video models detect whether a car ahead is backing up vs pulling forward when 1 still frame looks ambiguous?",
                        options = listOf(
                            "Comparing successive frames reveals direction of motion and changing scale over time",
                            "Videos compress colors better",
                            "Still frames don't show brake lights",
                            "Video removes RGB values"
                        ),
                        correctIndex = 0,
                        explanation = "Motion across frames resolves ambiguities invisible in frozen snapshots!",
                        hint = "Time + motion reveals direction!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u9_c8_q5",
                        title = "Unit 9 Mastery Seal",
                        question = "Which summary captures Unit 9: Computer Vision & Robotics?",
                        options = listOf(
                            "Vision AI turns pixel grids into classification, detection, segmentation, and motion—paired with multi-sensor fusion, sim-to-real training, and hard physical safety stops",
                            "Single 2D cameras perceive exact 3D depth in fog automatically",
                            "Simulators match real friction 100% with zero real testing",
                            "Robots never need tactile or safety stop limits"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 9 conquered! Next adventure: Unit 10 — Speech, Audio & Edge AI!",
                        hint = "Pixels -> Tasks -> Sensor Fusion -> Safe Control!"
                    )
                )
            )
        )
    ),

    // UNIT 10 — SPEECH, AUDIO & EDGE AI (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_10",
        number = 10,
        title = "Speech, Audio & Edge AI",
        subtitle = "Spectrograms, ASR, natural TTS, quantization & running AI right on your phone",
        themeColor = World10Color,
        badgeLabel = "Edge Wave",
        learningGoal = "Understand how audio waves turn into spectrograms, how Speech-to-Text and Text-to-Speech work, and how quantization brings fast, private AI directly onto phones.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "Hearing With Spectrograms",
                keyTakeaway = "Audio AI converts sound pressure waves into visual frequency-over-time pictures ('spectrograms') so neural nets can 'see' speech.",
                everydayAnalogy = "Turning a song into sheet music showing high notes, low notes, and rhythm across time.",
                diagramType = DiagramType.DATA_PIPELINE
            ),
            GuidebookNote(
                title = "Cloud AI vs Edge AI",
                keyTakeaway = "Cloud models offer maximum brainpower; On-Device ('Edge') AI delivers instant offline speed, zero server cost, and private local data.",
                everydayAnalogy = "Calling a giant central library vs carrying a fast pocket field guide right in your backpack.",
                diagramType = DiagramType.RULES_VS_AI
            ),
            GuidebookNote(
                title = "Quantization Shrinking Magic",
                keyTakeaway = "Rounding 32-bit model weights down to compact 8-bit or 4-bit integers shrinks size 4x–8x so phones run models smoothly!",
                everydayAnalogy = "Writing `$19.99` as `$20`—vastly quicker to carry in your head while staying nearly as accurate!",
                diagramType = DiagramType.NEURAL_LAYERS
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u10_c1",
                unitId = "unit_10",
                number = 1,
                title = "Sound Waves to Spectrograms",
                subtitle = "How machines turn vibrations into features",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c1_q1",
                        title = "What Is a Spectrogram?",
                        question = "Why do speech and music AIs convert raw microphone waveforms into 'Spectrograms'?",
                        options = listOf(
                            "A spectrogram maps which frequencies (low bass vs high consonants) appear at each moment—making sound readable like a clean image!",
                            "To mute background noise permanently",
                            "To turn speech into JPEG photos of speakers",
                            "To speed up microphone cables"
                        ),
                        correctIndex = 0,
                        explanation = "Breaking air vibrations into frequency bands over time reveals crisp vowel/consonant fingerprints!",
                        hint = "Time x Frequency heat map of sound!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c1_q2",
                        title = "Why Sampling Rate Matters",
                        question = "Microphones measure air pressure thousands of times per second (e.g., 16,000 Hz). What happens if you sample WAY too slowly (e.g., 200 Hz)?",
                        options = listOf(
                            "High-pitched speech consonants like 's', 'f', and 't' vanish completely, turning speech into muffled mumbling!",
                            "Audio sounds clearer and sharper",
                            "Voices get louder",
                            "File text turns uppercase"
                        ),
                        correctIndex = 0,
                        explanation = "Nyquist theorem requires sampling at least 2x the highest frequency needed—16 kHz captures crisp human speech!",
                        hint = "Too few snapshots per second misses fast high-frequency vibrations!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u10_c1_q3",
                        title = "Acoustic Noise Challenge",
                        statement = "True or False: Background cafe chatter, wind on the mic, and room echo change spectrogram patterns dramatically even when the spoken words are identical.",
                        isTrue = true,
                        explanation = "True! Adding realistic room noise and reverb during training makes audio models vastly tougher in real life!",
                        hint = "Quiet studio mic vs windy street corner!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c1_q4",
                        title = "Wake-Word Spotter Architecture",
                        question = "Why doesn't your smart speaker upload EVERYTHING you say 24/7 just to listen for 'Hey Assistant'?",
                        options = listOf(
                            "A tiny ultra-low-power on-device wake-word model listens locally for just that trigger phrase before waking bigger AI",
                            "Because speakers turn off mics permanently",
                            "Because Wi-Fi only carries music",
                            "Because microphones only work 5 minutes a day"
                        ),
                        correctIndex = 0,
                        explanation = "Tiny dedicated on-chip keyword detectors protect privacy and save huge power and bandwidth!",
                        hint = "Tiny local ear listens for the trigger first!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c1_q5",
                        title = "Seeing Sound = Vision Tricks Work",
                        question = "Because a spectrogram looks like a 2D Time x Frequency grid, which neural trick surprisingly works great on audio too?",
                        options = listOf(
                            "Sliding CNN filters or Transformer patches—originally famous in Computer Vision!",
                            "Deleting every third pixel",
                            "Sorting frequencies alphabetically",
                            "Turning volume to zero"
                        ),
                        correctIndex = 0,
                        explanation = "Time-frequency spectrograms let vision and attention architectures process sound effortlessly!",
                        hint = "2D Time x Frequency grid behaves much like an image!"
                    )
                )
            ),
            Chapter(
                id = "u10_c2",
                unitId = "unit_10",
                number = 2,
                title = "Speech Recognition (ASR)",
                subtitle = "Turning messy spoken audio into accurate text",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c2_q1",
                        title = "Why Homophones Need Language Context",
                        question = "'I scream' and 'ice cream' sound nearly identical out loud! How does modern Speech Recognition tell them apart?",
                        options = listOf(
                            "It blends acoustic sound matching with language context probabilities across surrounding words",
                            "It asks you to spell every word aloud",
                            "It picks whichever word is shorter",
                            "It flips a coin"
                        ),
                        correctIndex = 0,
                        explanation = "'I want some ___' strongly predicts 'ice cream' while 'When I see a spider ___' favors 'I scream'!",
                        hint = "Sound clues + surrounding sentence meaning!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c2_q2",
                        title = "How Transcription Accuracy Is Measured",
                        question = "Speech-to-Text engineers track 'WER' (Word Error Rate). If WER drops from 18% to 4%, did the model get BETTER or WORSE?",
                        options = listOf(
                            "WAY BETTER—Word Error Rate counts mistakes (wrong/missing/extra words), so lower is cleaner!",
                            "Worse—higher WER is better",
                            "Identical",
                            "WER measures speaker volume"
                        ),
                        correctIndex = 0,
                        explanation = "Lower Word Error Rate = fewer transcription mistakes!",
                        hint = "Error rate going DOWN = fewer typos!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u10_c2_q3",
                        title = "Accent & Dialect Diversity",
                        statement = "True or False: Testing Automatic Speech Recognition (ASR) across regional accents, kids' voices, and elderly voices is essential so captions work fairly for everyone.",
                        isTrue = true,
                        explanation = "True! Acoustic pitch and cadence vary widely—diverse voice training prevents frustrating failures for underrepresented speakers.",
                        hint = "One accent shouldn't get 98% while another gets 60%!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c2_q4",
                        title = "Streaming vs Batch Captions",
                        question = "Why do live video-call captions sometimes change a word half a second AFTER it first appears on screen?",
                        options = listOf(
                            "Streaming ASR makes a fast initial guess, then refines the word once the next 2 spoken words arrive with clarifying context",
                            "Because fonts load slowly",
                            "Because servers undo sentences randomly",
                            "Because mics record backward"
                        ),
                        correctIndex = 0,
                        explanation = "Real-time streaming balances instant responsiveness with quick context-aware corrections!",
                        hint = "Hearing the next word clarifies what the previous word meant!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c2_q5",
                        title = "Speaker Diarization",
                        question = "In a meeting transcript labeling 'Speaker A: ... Speaker B: ...', what AI step separates who spoke when?",
                        options = listOf(
                            "Speaker Diarization—grouping voice segments by unique vocal fingerprints over time",
                            "Audio compression",
                            "Token quantization",
                            "Image segmentation"
                        ),
                        correctIndex = 0,
                        explanation = "Diarization clusters distinct vocal signatures so transcripts track multi-person conversations cleanly!",
                        hint = "Who spoke when!"
                    )
                )
            ),
            Chapter(
                id = "u10_c3",
                unitId = "unit_10",
                number = 3,
                title = "Text-to-Speech & Natural Prosody",
                subtitle = "Making mascot & assistant voices expressive",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c3_q1",
                        title = "Why Early Robot Voices Sounded Stiff",
                        question = "Why did 1990s Text-to-Speech sound robotic while modern neural TTS sounds warm and natural?",
                        options = listOf(
                            "Modern TTS predicts natural pitch melody, pauses, breath rhythm, and emotion ('prosody') across whole sentences",
                            "Old speakers lacked magnets",
                            "Modern TTS hires live actors for every sentence",
                            "Old computers couldn't pronounce vowels"
                        ),
                        correctIndex = 0,
                        explanation = "Neural acoustic models + vocoders learn natural intonation, stress, and pacing directly from human speech!",
                        hint = "Prosody = melody, rhythm, stress, and warmth!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c3_q2",
                        title = "Why Punctuation Shapes Voice",
                        question = "How does putting `?` vs `!` vs `...` at the end of a prompt change how Turo's voice sounds?",
                        options = listOf(
                            "Punctuation cues tell TTS to raise pitch for questions, add lively emphasis, or pause thoughtfully",
                            "It changes speaker volume to 0%",
                            "TTS ignores all punctuation",
                            "It turns audio into mono"
                        ),
                        correctIndex = 0,
                        explanation = "Punctuation acts like musical notation for TTS prosody!",
                        hint = "Try reading 'Really?' vs 'Really!' out loud!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u10_c3_q3",
                        title = "Accessibility Superpower",
                        statement = "True or False: Fast, clear on-device Text-to-Speech makes learning apps vastly more accessible for blind, low-vision, and dyslexic learners.",
                        isTrue = true,
                        explanation = "True! Spoken narration paired with visual captions opens learning joyfully to diverse learners.",
                        hint = "Read-aloud + adjustable speed helps everyone!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c3_q4",
                        title = "Text Normalization Step",
                        question = "Before turning `'Dr. Patel drove 5 km at 7:30'` into spoken audio, what must TTS do first?",
                        options = listOf(
                            "Expand abbreviations and symbols into speakable words ('Doctor Patel drove five kilometers at seven thirty')",
                            "Delete all numbers",
                            "Spell out every letter D-r-dot",
                            "Skip punctuation"
                        ),
                        correctIndex = 0,
                        explanation = "Text normalization translates dates, currency, and abbreviations into natural spoken phrasing!",
                        hint = "`$4.50` -> 'four dollars and fifty cents'!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c3_q5",
                        title = "Consent in Voice Cloning",
                        question = "Modern TTS can imitate a person's voice from 10 seconds of audio. What ethical rule is non-negotiable?",
                        options = listOf(
                            "Never clone or publish someone's voice without explicit verified consent—and disclose synthetic voices clearly",
                            "Clone anyone's public YouTube voice for prank calls",
                            "Hide that an assistant voice is synthetic if asked",
                            "Impersonate family members in urgent money messages"
                        ),
                        correctIndex = 0,
                        explanation = "Voice identity belongs to the person—consent and disclosure protect trust and stop scams!",
                        hint = "Consent + transparency!"
                    )
                )
            ),
            Chapter(
                id = "u10_c4",
                unitId = "unit_10",
                number = 4,
                title = "Checkpoint: Cloud AI vs Edge AI",
                subtitle = "Deciding where models should run",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c4_q1",
                        title = "Top Reason for Edge (On-Device) AI",
                        question = "You want your camera app to blur backgrounds live at 60 FPS even on an airplane with NO Wi-Fi. Where MUST that model run?",
                        options = listOf(
                            "On-device (Edge AI) using the phone's NPU/GPU—zero network lag and works completely offline!",
                            "On a distant cloud server over 4G",
                            "Inside a desktop website",
                            "Over Bluetooth email"
                        ),
                        correctIndex = 0,
                        explanation = "On-device execution removes internet round-trip latency, works offline, and keeps raw video off servers!",
                        hint = "Zero Wi-Fi + 60 FPS live = MUST run locally on phone!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c4_q2",
                        title = "When Cloud AI Wins",
                        question = "When is a powerful Cloud LLM better than a tiny on-device phone model?",
                        options = listOf(
                            "Deep complex synthesis across huge 100-page documents or broad world knowledge needing massive model capacity",
                            "Detecting a quick local wake-word",
                            "Running offline in a tunnel",
                            "Checking whether a camera frame is dark"
                        ),
                        correctIndex = 0,
                        explanation = "Cloud servers pack massive memory & compute for heavy reasoning; Edge handles instant, private, frequent tasks!",
                        hint = "Huge brainpower -> Cloud; Instant local & offline -> Edge!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u10_c4_q3",
                        title = "Hybrid Smart Routing",
                        statement = "True or False: Many great apps use Hybrid AI—running fast private filters/TTS on the phone and calling Cloud AI only when heavy synthesis is requested.",
                        isTrue = true,
                        explanation = "True! Hybrid architecture captures the speed, privacy, and savings of Edge plus the depth of Cloud!",
                        hint = "Best of both worlds!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c4_q4",
                        title = "Phone NPU Purpose",
                        question = "Why do modern smartphones include a dedicated 'NPU' (Neural Processing Unit) chip alongside CPU and GPU?",
                        options = listOf(
                            "To run neural matrix math ultra-efficiently with tiny battery drain during always-on camera, voice, and AI tasks",
                            "To boost screen brightness",
                            "To make phone speakers louder",
                            "To store contacts"
                        ),
                        correctIndex = 0,
                        explanation = "NPUs execute quantized integer neural operations per watt far more efficiently than general CPUs!",
                        hint = "Specialized silicon for mobile AI battery life!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u10_c4_q5",
                        title = "Spot the Edge AI Misconception",
                        scenario = "Four engineers compare Edge vs Cloud AI. Tap the WRONG claim:",
                        clues = listOf(
                            "On-device models protect privacy because raw sensor data never leaves the phone.",
                            "On-device models work even in airplane mode or poor rural signal.",
                            "Running inference on users' phones saves developers huge per-query cloud server bills.",
                            "Edge models can easily hold 1 trillion parameters inside 4 GB of phone RAM without compression."
                        ),
                        errorIndex = 3,
                        explanation = "Phones have tight RAM, thermal, and battery budgets—1 trillion raw weights won't fit without dramatic shrinking!",
                        hint = "Check phone RAM vs 1 trillion parameters!"
                    )
                )
            ),
            Chapter(
                id = "u10_c5",
                unitId = "unit_10",
                number = 5,
                title = "Quantization, Pruning & Distillation",
                subtitle = "Shrinking giant models to fit in your pocket",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c5_q1",
                        title = "How Quantization Shrinks Models",
                        question = "Normally each neural weight uses 32-bit high-precision decimals. What does '8-bit or 4-bit Quantization' do?",
                        options = listOf(
                            "Rounds weights to compact small integers, cutting memory 4x–8x and speeding up mobile chips while keeping accuracy surprisingly intact",
                            "Deletes 90% of the vocabulary",
                            "Turns English into Morse code",
                            "Doubles model RAM usage"
                        ),
                        correctIndex = 0,
                        explanation = "Neural nets are remarkably noise-tolerant—quantizing 32-bit floats to 4/8-bit ints unlocks fast mobile AI!",
                        hint = "Compact numbers = 4x–8x smaller & faster!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c5_q2",
                        title = "Knowledge Distillation",
                        question = "How does 'Teacher-Student Distillation' train a tiny fast phone model to perform way better than expected?",
                        options = listOf(
                            "A giant smart Teacher model generates rich soft guidance and reasoning examples for a compact Student model to imitate",
                            "By heating the phone processor",
                            "By deleting the training dataset",
                            "By running the giant model inside the phone anyway"
                        ),
                        correctIndex = 0,
                        explanation = "Distillation transfers big-model intuition into sleek small architectures built for phones!",
                        hint = "Giant Teacher coaches nimble Student!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u10_c5_q3",
                        title = "Pruning Extra Connections",
                        statement = "True or False: Model 'pruning' removes near-zero weights that barely contribute anything, making networks leaner.",
                        isTrue = true,
                        explanation = "True! Many weights end up tiny after training—trimming dead branches speeds up inference cleanly.",
                        hint = "Trim near-zero branches!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c5_q4",
                        title = "Check Quality After Quantizing!",
                        question = "After squishing a model down to 4-bit quantization, what MUST engineers run before shipping to users?",
                        options = listOf(
                            "Re-run their full accuracy & edge-case eval suite—aggressive compression can occasionally hurt tricky math or rare languages!",
                            "Skip testing because size got smaller",
                            "Assume zero quality ever changes",
                            "Increase font size"
                        ),
                        correctIndex = 0,
                        explanation = "Always benchmark compressed models on real evals—especially on tough reasoning and minority languages!",
                        hint = "Compression is a tradeoff—measure it!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c5_q5",
                        title = "APK Size Discipline",
                        question = "If you bundle an offline AI model inside an Android app download, why keep it compact (or download on-demand)?",
                        options = listOf(
                            "Users on limited mobile data and storage abandon bloated 2 GB app downloads immediately!",
                            "Because Play Store forbids icons over 5 MB",
                            "Because smaller APKs run louder speakers",
                            "Because Wi-Fi deletes large files"
                        ),
                        correctIndex = 0,
                        explanation = "Keeping installs lean respects users' storage, data plans, and fast updates!",
                        hint = "Nobody wants a 2 GB download for a pocket utility!"
                    )
                )
            ),
            Chapter(
                id = "u10_c6",
                unitId = "unit_10",
                number = 6,
                title = "Latency, Caching & Battery Tradeoffs",
                subtitle = "Making AI feel snappy instead of sluggish",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c6_q1",
                        title = "Why Streaming Tokens Feels 5x Faster",
                        question = "If an LLM takes 6 seconds to write a whole paragraph, why do chat apps stream words one-by-one as they generate?",
                        options = listOf(
                            "Users start reading the first sentence within 0.4s ('Time to First Token'), making the app feel responsive immediately",
                            "Because internet cables can only fit 1 word at a time",
                            "To burn extra battery",
                            "To hide typos"
                        ),
                        correctIndex = 0,
                        explanation = "Time-to-First-Token shapes perceived speed massively—never freeze a blank screen for 6 seconds!",
                        hint = "Reading while the rest arrives beats staring at a frozen spinner!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c6_q2",
                        title = "Smart Response Caching",
                        question = "If 10,000 students ask the exact same beginner question ('Explain Overfitting in 2 sentences'), what avoids paying compute 10,000 times?",
                        options = listOf(
                            "Caching verified answers (or pre-bundling static lessons cleanly) for instant 1ms retrieval!",
                            "Running a fresh 70B model call every tap",
                            "Charging each student extra",
                            "Slowing down animations"
                        ),
                        correctIndex = 0,
                        explanation = "Caching and pre-generated verified curriculum give instant speed, zero network cost, and 100% consistent quality!",
                        hint = "ThinkTuro lessons load in 0ms because clean structured content beats wasteful API calls!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u10_c6_q3",
                        title = "Thermal Throttling Reality",
                        statement = "True or False: Running heavy continuous on-device AI models nonstop can heat up a phone and drain battery quickly unless workloads are scheduled smartly.",
                        isTrue = true,
                        explanation = "True! Respect thermals and battery—run heavy background indexing only when plugged in or idle!",
                        hint = "Hot phone = throttled CPU + unhappy user!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c6_q4",
                        title = "Prompt Caching",
                        question = "Why do APIs offer 'Prompt/Prefix Caching' when every request starts with the same huge 5,000-token guidebook?",
                        options = listOf(
                            "Reusing the already-computed Attention state for that fixed prefix skips recalculating it from scratch every turn!",
                            "It erases the guidebook",
                            "It encrypts user passwords",
                            "It deletes old chats"
                        ),
                        correctIndex = 0,
                        explanation = "Prefix caching slashes latency and token cost for repeated system instructions and shared documents!",
                        hint = "Compute the fixed prefix ONCE, reuse it many times!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c6_q5",
                        title = "Timeout & Retry Polish",
                        question = "If a user rides an elevator and loses signal mid-request, what network handling prevents infinite hangs?",
                        options = listOf(
                            "Strict request timeouts, clean offline detection, and a clear manual Retry button",
                            "Wait 2 hours silently on a loading spinner",
                            "Crash the app immediately",
                            "Delete user progress"
                        ),
                        correctIndex = 0,
                        explanation = "Bounded timeouts + friendly offline feedback keep mobile apps rock-solid everywhere!",
                        hint = "Mobile networks drop—design for it!"
                    )
                )
            ),
            Chapter(
                id = "u10_c7",
                unitId = "unit_10",
                number = 7,
                title = "Voice UX & Multilingual Inclusion",
                subtitle = "Designing natural audio interfaces for everyone",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c7_q1",
                        title = "Barge-In / Interruptibility",
                        question = "When Turo speaks a long hint aloud and you already got the answer, what UX detail makes voice feel natural instead of annoying?",
                        options = listOf(
                            "Letting you tap 'Slow/Replay/Stop' OR move straight to the next question immediately canceling old audio!",
                            "Locking all buttons until audio finishes",
                            "Playing two voices overlapping at once",
                            "Maxing out speaker volume automatically"
                        ),
                        correctIndex = 0,
                        explanation = "Clean audio lifecycle (cancel on navigate, normal/slow speed controls, mute toggle) makes voice delightful!",
                        hint = "Always let the user stay in control of sound!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u10_c7_q2",
                        title = "Code-Switching Challenge",
                        statement = "True or False: Many bilingual speakers mix two languages in one sentence (like Hinglish or Spanglish), which older single-language speech models often butcher.",
                        isTrue = true,
                        explanation = "True! Multilingual code-switching support makes voice AI truly inclusive worldwide.",
                        hint = "'Kal meeting 3 PM ko fix kar do' mixes Hindi & English!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c7_q3",
                        title = "Why Show Text Alongside Voice",
                        question = "Why should voice-enabled learning apps ALWAYS show readable text on screen alongside spoken TTS?",
                        options = listOf(
                            "People on noisy buses, muted phones, or with hearing differences can still follow seamlessly!",
                            "Because text makes speakers louder",
                            "Because TTS can't speak nouns",
                            "To hide captions"
                        ),
                        correctIndex = 0,
                        explanation = "Visual text + spoken audio together works in noisy trains, libraries, AND accessible classrooms!",
                        hint = "Silent library? Read text. Hands busy? Listen!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c7_q4",
                        title = "Offline Privacy Benefit",
                        question = "Why do privacy-sensitive health journals or voice note apps highlight '100% On-Device Transcription'?",
                        options = listOf(
                            "Your personal spoken thoughts are processed right inside your phone hardware and never uploaded to third-party servers",
                            "Because offline mics record louder",
                            "Because servers dislike audio files",
                            "To drain battery faster"
                        ),
                        correctIndex = 0,
                        explanation = "Local Edge speech processing turns privacy into a real architectural guarantee, not just a policy promise!",
                        hint = "Audio stays inside your pocket!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u10_c7_q5",
                        title = "Spot the Broken Audio UX",
                        scenario = "Four devs add voice features to an app. Tap the UX mistake:",
                        clues = listOf(
                            "Provide a quick Settings mute toggle for sound & voice.",
                            "Offer both Normal and Slow playback speeds for learners.",
                            "Stop speaking immediately when the user leaves the lesson screen.",
                            "Keep TTS talking loudly over the Home screen even after the user exited the quiz."
                        ),
                        errorIndex = 3,
                        explanation = "Always stop TTS playback cleanly on screen exit or pause—ghost audio lingering after closing ruins UX!",
                        hint = "Look for runaway audio after exiting!"
                    )
                )
            ),
            Chapter(
                id = "u10_c8",
                unitId = "unit_10",
                number = 8,
                title = "Unit 10 Trial: Edge Wave Boss",
                subtitle = "Master speech, audio & mobile Edge AI",
                stardustReward = 50,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c8_q1",
                        title = "Choosing On-Device Compression",
                        question = "Your offline translation model is 1.2 GB in 32-bit floats—way too big for budget phones. Which combo shrinks it cleanly?",
                        options = listOf(
                            "Distill to a compact student architecture + apply 8-bit/4-bit quantization + re-test accuracy across all target languages",
                            "Delete half the alphabet",
                            "Upload users' phones to the cloud",
                            "Rename the file `.tiny`"
                        ),
                        correctIndex = 0,
                        explanation = "Distillation + Quantization + Eval Verification shrinks size dramatically while preserving quality!",
                        hint = "Distill + Quantize + Evaluate!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c8_q2",
                        title = "How Speech Apps Read Sound",
                        question = "What turns raw microphone air-pressure vibrations into a clean Time x Frequency pattern map for neural audio models?",
                        options = listOf(
                            "A Spectrogram",
                            "An RGB bounding box",
                            "JSON parsing",
                            "Non-Maximum Suppression"
                        ),
                        correctIndex = 0,
                        explanation = "Spectrograms reveal pitch, formants, and rhythm clearly across time!",
                        hint = "Visual map of sound frequencies over time!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u10_c8_q3",
                        title = "Hybrid Edge + Cloud Check",
                        statement = "True or False: Keeping fast wake-words, local TTS, and privacy-sensitive filters on-device while routing rare giant reasoning tasks to Cloud balances speed, privacy, and power.",
                        isTrue = true,
                        explanation = "True! Smart hybrid design puts each workload where it shines most.",
                        hint = "Edge for instant & private; Cloud for heavy synthesis!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c8_q4",
                        title = "Why Language Context Helps ASR",
                        question = "Why can modern ASR spell 'Write the right rite' differently depending on the sentence?",
                        options = listOf(
                            "It pairs acoustic spectrogram clues with surrounding sentence context probabilities",
                            "Because microphones spell words internally",
                            "Because English has no homophones",
                            "Because TTS whispers hints"
                        ),
                        correctIndex = 0,
                        explanation = "Acoustic + language modeling resolves identical-sounding words accurately!",
                        hint = "Acoustics + Sentence context!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u10_c8_q5",
                        title = "Unit 10 Mastery Seal",
                        question = "Which takeaway sums up Unit 10: Speech, Audio & Edge AI?",
                        options = listOf(
                            "Audio becomes spectrograms for ASR & expressive TTS, while Edge AI uses NPUs, quantization, caching, and respectful UX for fast, private mobile intelligence",
                            "Phones can run 1T raw float32 models effortlessly with zero battery drain",
                            "Voice assistants never need text captions or mute controls",
                            "Cloud servers are always faster than local NPU wake-words"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 10 conquered! Next stop: Unit 11 — AI Security & Robustness!",
                        hint = "Spectrograms + Edge Quantization + Accessible Audio UX!"
                    )
                )
            )
        )
    )
)

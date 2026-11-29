package com.example.data

import com.example.ui.theme.World1Color
import com.example.ui.theme.World2Color

val units1To2: List<WorldUnit> = listOf(
    // UNIT 1 — THE AI AWAKENING (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_1",
        number = 1,
        title = "The AI Awakening",
        subtitle = "What AI really is, how it started, and why fixed rules fall short",
        themeColor = World1Color,
        badgeLabel = "Awakening Beacon",
        learningGoal = "Understand what makes software 'AI', why fixed scripts fail on messy inputs, how search differs from learning, and what Narrow AI cannot do.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "Patterns Over Magic",
                keyTakeaway = "AI learns patterns from examples rather than following rigid step-by-step scripts for every situation.",
                everydayAnalogy = "A puppy learns 'sit' by noticing which action earns a treat—not by reading a rulebook.",
                diagramType = DiagramType.RULES_VS_AI
            ),
            GuidebookNote(
                title = "Fixed Rules vs Learning Systems",
                keyTakeaway = "Fixed software obeys exact IF-THEN rules written by humans; AI discovers patterns from data.",
                everydayAnalogy = "Fixed code is a strict recipe; AI is tasting 100 soups until you learn how spices balance.",
                diagramType = DiagramType.RULES_VS_AI
            ),
            GuidebookNote(
                title = "Narrow AI & Limits",
                keyTakeaway = "Most real-world AI is 'narrow AI'—great at one task like maps or translation, without human consciousness.",
                everydayAnalogy = "A chess engine beats grandmasters yet wouldn't know what to do if someone knocked the board off the table.",
                diagramType = DiagramType.ETHICS_SHIELD
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u1_c1",
                unitId = "unit_1",
                number = 1,
                title = "What Is AI, Really?",
                subtitle = "Patterns vs magic in smart machines",
                stardustReward = 20,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c1_q1",
                        title = "Why Is It Called AI?",
                        question = "Which description best explains what makes modern Artificial Intelligence 'smart'?",
                        options = listOf(
                            "Software that learns patterns from examples to make predictions or decisions",
                            "A machine that secretly feels human emotions and dreams",
                            "Any computer program that uses electricity and a screen",
                            "A basic calculator that multiplies numbers fast"
                        ),
                        correctIndex = 0,
                        explanation = "Modern AI finds useful patterns in examples (photos, text, sounds) to predict or decide—without human feelings.",
                        hint = "Think about learning from examples instead of fixed math."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c1_q2",
                        title = "Why Not Hand-Code Every Photo?",
                        question = "Why can't programmers just write fixed IF-THEN rules to recognize every cat photo on Earth?",
                        options = listOf(
                            "Cats appear in infinite poses, lighting, angles, and breeds that fixed rules can't list",
                            "Computers refuse to open image files unless AI is installed",
                            "Cats move too fast for cameras to take pictures",
                            "IF-THEN rules only work for numbers, never words"
                        ),
                        correctIndex = 0,
                        explanation = "Real-world photos vary endlessly in lighting, fur, and angle—so AI learns visual patterns from thousands of cat photos instead.",
                        hint = "Imagine trying to write a rule for every possible angle of a cat's ear!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u1_c1_q3",
                        title = "Myth Check",
                        statement = "True or False: Every machine with a sensor or timer—like an automatic grocery door—uses Artificial Intelligence.",
                        isTrue = false,
                        explanation = "False! Motion-sensor doors and timers follow simple fixed triggers without learning or adapting from data.",
                        hint = "Does an automatic door learn who you are, or just trigger on motion?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c1_q4",
                        title = "Spot the Real AI",
                        question = "Which everyday feature actually relies on AI pattern learning?",
                        options = listOf(
                            "An alarm clock ringing at 7:00 AM every day",
                            "A spam filter blocking brand-new scam emails it has never seen before",
                            "A toaster popping up after 90 seconds",
                            "A thermometer showing room temperature"
                        ),
                        correctIndex = 1,
                        explanation = "Scammers constantly change wording, so a spam filter must learn language patterns to catch unseen scams.",
                        hint = "Look for the system that adapts to brand-new, messy inputs."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c1_q5",
                        title = "Prediction vs Memory",
                        question = "Why is an AI model different from a giant search table of saved answers?",
                        options = listOf(
                            "It generalizes learned patterns to handle brand-new inputs it has never seen before",
                            "It refuses to store any numbers in memory",
                            "It only works without internet or electricity",
                            "It deletes old inputs after 1 second"
                        ),
                        correctIndex = 0,
                        explanation = "A lookup table only knows exact old entries; AI generalizes patterns so it can recognize a new puppy photo it never saw before.",
                        hint = "What happens when you show a photo nobody uploaded earlier?"
                    )
                )
            ),
            Chapter(
                id = "u1_c2",
                unitId = "unit_1",
                number = 2,
                title = "Fixed Rules vs Learning",
                subtitle = "Why rigid code breaks on messy inputs",
                stardustReward = 20,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c2_q1",
                        title = "Why Thermostats Aren't AI",
                        question = "Why does a standard home thermostat NOT count as Artificial Intelligence?",
                        options = listOf(
                            "It strictly obeys one fixed rule (turn on below 20°C) without learning your habits",
                            "It doesn't connect to social media",
                            "It is mounted on a wall instead of a phone",
                            "It only controls air instead of text"
                        ),
                        correctIndex = 0,
                        explanation = "A classic thermostat never improves from experience—it simply executes a programmer's fixed threshold rule.",
                        hint = "Compare obeying a static rule vs learning from past behavior."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c2_q2",
                        title = "How Learning Differs",
                        question = "In traditional programming, humans supply rules + data to get answers. What do humans supply in Machine Learning?",
                        options = listOf(
                            "Examples + answers, so the system discovers the rules itself",
                            "Only a blank screen and random guesses",
                            "Hardware cables without any data",
                            "Exact step-by-step rules for every edge case"
                        ),
                        correctIndex = 0,
                        explanation = "Machine Learning flips traditional coding: feed examples and desired answers, and the algorithm learns the mapping rules.",
                        hint = "In ML, the computer figures out the pattern rules from examples."
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u1_c2_q3",
                        title = "Spot the Wrong Statement",
                        scenario = "Four students describe Fixed Code vs AI. Tap the statement that is INCORRECT:",
                        clues = listOf(
                            "A basic calculator always gives exact answers using fixed math rules.",
                            "Voice assistants adapt to different accents using learned speech patterns.",
                            "A 60-second traffic timer learns from traffic jams automatically without sensors or data.",
                            "AI systems need examples to discover complex patterns."
                        ),
                        errorIndex = 2,
                        explanation = "A simple 60-second timer repeats the exact same countdown forever—it cannot learn unless upgraded with sensors and data.",
                        hint = "Which system claims a fixed timer can learn without data?"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u1_c2_q4",
                        title = "Rule-Book Check",
                        statement = "True or False: For exact, unchanging tasks like adding numbers or opening a bank vault with a PIN, fixed rules are actually better and safer than AI.",
                        isTrue = true,
                        explanation = "True! You want 2 + 2 = 4 and PIN checks to be 100% deterministic every single time, not probabilistic guesses.",
                        hint = "Would you want an AI 'guessing' your math homework or PIN check?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c2_q5",
                        title = "Why Handwriting Needs Learning",
                        question = "Why do check-scanning ATMs use AI instead of rigid pixel templates to read handwritten numbers?",
                        options = listOf(
                            "Everyone writes '7' and '2' slightly differently in slant, thickness, and loop size",
                            "Because pens emit radio waves",
                            "Because rigid code cannot read ink color",
                            "Because ATMs only accept voice inputs"
                        ),
                        correctIndex = 0,
                        explanation = "Handwriting is endlessly messy—pattern-learning models handle natural variations far better than brittle pixel matching.",
                        hint = "Does your handwritten '4' match your friend's exact pixels?"
                    )
                )
            ),
            Chapter(
                id = "u1_c3",
                unitId = "unit_1",
                number = 3,
                title = "AI Hidden in Daily Life",
                subtitle = "Maps, cameras, and narrow AI",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c3_q1",
                        title = "Why Maps Know Traffic Ahead",
                        question = "Why can a navigation app warn you about a traffic jam 10 minutes before you reach it?",
                        options = listOf(
                            "It spots slowdown patterns from live road speeds and historical traffic data",
                            "It reads drivers' minds through the steering wheel",
                            "It randomly guesses red lines on the map",
                            "It waits until your car stops moving"
                        ),
                        correctIndex = 0,
                        explanation = "Navigation AI combines live GPS speed patterns from phones ahead with historical time-of-day trends.",
                        hint = "Think about live speed signals + historical patterns."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c3_q2",
                        title = "Why It's Called 'Narrow AI'",
                        question = "Why do scientists call today's translation, chess, and music AIs 'Narrow AI'?",
                        options = listOf(
                            "Each model is great at one specific task, and cannot transfer that skill to unrelated jobs",
                            "They only run on narrow smartphone screens",
                            "They only work for one person at a time",
                            "They use very small datasets"
                        ),
                        correctIndex = 0,
                        explanation = "A world-champion chess AI cannot drive a car or translate Spanish—today's AI is specialized, not general.",
                        hint = "Can a playlist recommender fly an airplane?"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u1_c3_q3",
                        title = "Spot the Misconception",
                        scenario = "Tap the claim about daily AI that is scientifically FALSE:",
                        clues = listOf(
                            "Portrait mode uses AI vision to separate a person from the background.",
                            "Live captions use speech-recognition AI to turn audio into text.",
                            "Because an app uses AI for music playlists, that same model automatically knows how to fly a plane.",
                            "Email apps use pattern models to flag likely phishing messages."
                        ),
                        errorIndex = 2,
                        explanation = "Narrow AI skills don't magically generalize across completely different domains like music and aviation.",
                        hint = "Look for the claim that ignores Narrow AI limits."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c3_q4",
                        title = "How Photo Search Works",
                        question = "Why can your phone photo gallery find 'beach' pictures even if you never typed the word 'beach' on them?",
                        options = listOf(
                            "Vision AI recognized visual features like sand, waves, and sky patterns",
                            "Your phone secretly emailed a human to tag every photo",
                            "Cameras write the word 'beach' inside every sand grain",
                            "The gallery sorts photos alphabetically by file size"
                        ),
                        correctIndex = 0,
                        explanation = "Image classification models learn visual features associated with concepts like beaches, dogs, or sunsets.",
                        hint = "Think of visual pattern recognition on pixels."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u1_c3_q5",
                        title = "Recommendation Signals",
                        statement = "True or False: Video apps suggest next clips by learning patterns across what viewers watch, skip, and replay.",
                        isTrue = true,
                        explanation = "True! Watch time, skips, and similar viewer habits act as real-time pattern signals for recommendation models.",
                        hint = "How does a feed learn what keeps your attention?"
                    )
                )
            ),
            Chapter(
                id = "u1_c4",
                unitId = "unit_1",
                number = 4,
                title = "Checkpoint: AI Limits",
                subtitle = "What machines still cannot do",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c4_q1",
                        title = "Why AI Fails Weird Jokes",
                        question = "Why can an AI ace medical exams yet get confused by a simple common-sense trick or sticker on a stop sign?",
                        options = listOf(
                            "AI relies on statistical patterns from training data rather than true physical common sense",
                            "Stickers block Wi-Fi signals inside stop signs",
                            "AI gets tired after answering too many questions",
                            "Medical exams are easier than reading signs"
                        ),
                        correctIndex = 0,
                        explanation = "Without lived human experience, brittle statistical models can be fooled by unexpected visual or word tricks.",
                        hint = "AI matches patterns; it doesn't live in the physical world."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u1_c4_q2",
                        title = "Consciousness Check",
                        statement = "True or False: When an AI chatbot writes 'I feel sad for you!', it is genuinely experiencing human sadness inside its circuits.",
                        isTrue = false,
                        explanation = "False! It generates empathetic-sounding words because humans wrote similar supportive replies in its training data.",
                        hint = "Predicting comforting words is different from feeling emotions."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c4_q3",
                        title = "Human vs Machine Strength",
                        question = "Which task is better suited for human judgment than pure automated AI?",
                        options = listOf(
                            "Deciding fair moral trade-offs in a sensitive community dispute",
                            "Scanning 10 million server logs for an error code in 2 seconds",
                            "Sorting 50,000 barcode numbers",
                            "Transcribing clear audio clips"
                        ),
                        correctIndex = 0,
                        explanation = "AI excels at speed and pattern scale, while humans bring empathy, ethics, and real-world accountability.",
                        hint = "Pick the task requiring empathy and moral responsibility."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c4_q4",
                        title = "Narrow vs General AI",
                        question = "What would hypothetical 'Artificial General Intelligence' (AGI) have that today's apps lack?",
                        options = listOf(
                            "Human-level flexibility to reason, learn, and adapt across completely unfamiliar real-world domains",
                            "A faster screen refresh rate",
                            "Bigger battery capacity",
                            "More colorful icons"
                        ),
                        correctIndex = 0,
                        explanation = "AGI refers to general human-level adaptability across any task—today's tools remain Narrow AI.",
                        hint = "General = works flexibly across almost any human cognitive task."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c4_q5",
                        title = "Why Moravec's Paradox Happens",
                        question = "Why is high-level chess easier for AI than folding fresh laundry like a toddler?",
                        options = listOf(
                            "Board games have clean logical rules, whereas cloth physics and touch feedback are ultra-complex",
                            "Because computers dislike shirts",
                            "Because laundry requires Wi-Fi",
                            "Because chess has more pieces than atoms"
                        ),
                        correctIndex = 0,
                        explanation = "Moravec's Paradox shows abstract math is often easy for computers while everyday physical dexterity takes millions of years of evolution!",
                        hint = "Clean board rules vs deformable physical cloth!"
                    )
                )
            ),
            Chapter(
                id = "u1_c5",
                unitId = "unit_1",
                number = 5,
                title = "From Turing to Today",
                subtitle = "How AI evolved over 70+ years",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c5_q1",
                        title = "Why Did Early AI Freeze?",
                        question = "In the 1970s and 1980s, AI experienced 'AI Winters' where progress stalled. WHY?",
                        options = listOf(
                            "Computers were too slow, datasets were tiny, and hand-coded rule systems couldn't handle messy reality",
                            "The weather turned too cold for server rooms",
                            "Everyone banned calculators",
                            "Electricity ran out worldwide"
                        ),
                        correctIndex = 0,
                        explanation = "Early AI overpromised before hardware speed and big datasets existed—leading to funding freezes called 'AI Winters'.",
                        hint = "Big dreams met slow 1970s hardware and brittle rules."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c5_q2",
                        title = "Why AI Exploded After 2012",
                        question = "Which 3 ingredients sparked the modern Deep Learning boom?",
                        options = listOf(
                            "Massive digital datasets, fast parallel GPUs, and deeper neural algorithms",
                            "CD-ROM drives, floppy disks, and dial-up modems",
                            "Paper punch cards and chalkboards",
                            "Dark screen themes and bigger keyboards"
                        ),
                        correctIndex = 0,
                        explanation = "The internet created huge datasets, gaming GPUs delivered parallel math speed, and neural architectures put them to work!",
                        hint = "Data + Compute + Algorithms!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u1_c5_q3",
                        title = "Expert Systems Check",
                        statement = "True or False: 1980s 'Expert Systems' relied on programmers interviewing human experts and writing thousands of manual IF-THEN rules.",
                        isTrue = true,
                        explanation = "True! Expert systems worked in narrow checklists, but maintaining thousands of conflicting manual rules proved super brittle.",
                        hint = "Before learning from data, engineers tried writing giant rule books."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c5_q4",
                        title = "What Was the Turing Test?",
                        question = "Alan Turing proposed a famous 1950 test asking whether a machine could...",
                        options = listOf(
                            "Hold a text conversation indistinguishable from a human conversational partner",
                            "Lift a 100-kilogram barbell",
                            "Solve multiplication faster than a human",
                            "Draw a perfect circle in Paint"
                        ),
                        correctIndex = 0,
                        explanation = "The Imitation Game tested conversational behavior—though modern researchers know sounding human still doesn't prove true understanding!",
                        hint = "Think of blind text chat with a judge."
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u1_c5_q5",
                        title = "Spot the History Myth",
                        scenario = "Four facts about AI history appear below. Tap the FALSE statement:",
                        clues = listOf(
                            "The term 'Artificial Intelligence' was coined at a 1956 Dartmouth workshop.",
                            "IBM's Deep Blue beat chess champion Garry Kasparov using ultra-fast move search.",
                            "Deep Learning networks took off when GPUs could train on millions of labeled images.",
                            "Artificial Intelligence was invented for the very first time in 2023."
                        ),
                        errorIndex = 3,
                        explanation = "AI research dates back to the 1950s! Modern tools build on 70+ years of steady breakthroughs.",
                        hint = "Did AI suddenly start in 2023, or decades earlier?"
                    )
                )
            ),
            Chapter(
                id = "u1_c6",
                unitId = "unit_1",
                number = 6,
                title = "Search, Trees & Heuristics",
                subtitle = "How game AI thinks ahead",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c6_q1",
                        title = "Why Maps Use Heuristics",
                        question = "Instead of checking EVERY tiny side street on Earth to route your drive, why does GPS search use a 'heuristic' shortcut?",
                        options = listOf(
                            "It prioritizes roads heading generally toward your destination to find the best path vastly faster",
                            "It picks left turns randomly",
                            "It deletes all highways from the map",
                            "It asks passengers which road looks prettiest"
                        ),
                        correctIndex = 0,
                        explanation = "Algorithms like A* use smart distance estimates (heuristics) so route planning finishes in milliseconds instead of minutes!",
                        hint = "Think of choosing paths aimed toward the goal first."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c6_q2",
                        title = "Why Chess Isn't Just Memorized",
                        question = "Why can't a chess AI simply save every possible chess game ever from move 1 to checkmate?",
                        options = listOf(
                            "There are more possible chess board sequences than atoms in the observable universe",
                            "Chess only has 12 total possible moves",
                            "Boards change size mid-game",
                            "Computers forget rules after 10 moves"
                        ),
                        correctIndex = 0,
                        explanation = "Chess branches exponentially (~10^120 games!), so AI uses smart search pruning plus learned position evaluation.",
                        hint = "Move 1 x Move 2 x Move 3... explodes astronomically!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u1_c6_q3",
                        title = "Search vs ML Check",
                        statement = "True or False: Classic pathfinding (like A* on a game map) is part of AI problem-solving even when it doesn't train on millions of photos.",
                        isTrue = true,
                        explanation = "True! AI includes planning, search, logic, and robotics alongside Machine Learning.",
                        hint = "Machine Learning is one big branch of AI—not the only branch."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c6_q4",
                        title = "What Does Pruning Do?",
                        question = "In a game tree search, why does an AI 'prune' terrible moves early?",
                        options = listOf(
                            "Why waste time exploring 10 moves ahead from a blunder that loses your queen right now?",
                            "To shrink the chessboard screen size",
                            "To hide legal moves from the opponent",
                            "To reset the timer"
                        ),
                        correctIndex = 0,
                        explanation = "Alpha-beta pruning skips branches guaranteed to be worse than options already found—saving huge compute!",
                        hint = "Skip dead-end bad branches so you can look deeper down good ones."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c6_q5",
                        title = "AlphaGo Breakthrough",
                        question = "Why was beating human champions at the board game Go (2016) considered way harder than Chess?",
                        options = listOf(
                            "Go's 19x19 board has vastly more legal moves per turn, requiring learned visual board intuition",
                            "Go uses invisible dice",
                            "Chess doesn't use strategy",
                            "Go games last 3 seconds"
                        ),
                        correctIndex = 0,
                        explanation = "DeepMind combined Monte Carlo Tree Search with neural networks trained via self-play to master Go's huge branching factor.",
                        hint = "Compare ~35 chess moves per turn vs ~250 Go moves per turn!"
                    )
                )
            ),
            Chapter(
                id = "u1_c7",
                unitId = "unit_1",
                number = 7,
                title = "Spotting AI Hype vs Reality",
                subtitle = "Thinking critically about 'AI-powered' claims",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c7_q1",
                        title = "Marketing Buzzword Check",
                        question = "An electric kettle advertises 'AI Smart Boil'—it simply turns off when a sensor hits 100°C. What is really inside?",
                        options = listOf(
                            "A simple temperature threshold rule wearing an 'AI' marketing sticker",
                            "A deep transformer neural network boiling water",
                            "A live chatbot inside the handle",
                            "An image classifier scanning tea bags"
                        ),
                        correctIndex = 0,
                        explanation = "Many gadgets slap 'AI' on plain threshold sensors ('AI washing'). Always ask: what data did it learn from?",
                        hint = "Turning off at 100°C is just `if (temp >= 100) stop()`."
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u1_c7_q2",
                        title = "Spot the Hype Red Flag",
                        scenario = "A startup pitches a new app. Tap the claim that signals pure unrealistic AI hype:",
                        clues = listOf(
                            "Uses vision AI to suggest plant care tips from leaf photos.",
                            "Tested accuracy across indoor and outdoor lighting.",
                            "Includes a warning that blurry photos may misidentify plants.",
                            "Guarantees 100.00% perfection on every plant species on Earth forever with zero mistakes."
                        ),
                        errorIndex = 3,
                        explanation = "Real-world probabilistic AI NEVER guarantees 100.00% perfection across unseen edge cases.",
                        hint = "Watch out for absolute '100% zero mistakes forever' claims!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u1_c7_q3",
                        title = "Human Work Behind AI",
                        statement = "True or False: Even powerful AI apps still depend heavily on humans for data curation, testing, safety design, and updates.",
                        isTrue = true,
                        explanation = "True! Behind every reliable AI feature is thoughtful engineering, clean data, and ongoing human review.",
                        hint = "Does AI build and maintain itself automatically?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c7_q4",
                        title = "Why Probabilities Matter",
                        question = "When a weather or medical AI says '85% confident', what does that mean?",
                        options = listOf(
                            "Patterns strongly lean one way, yet 15% uncertainty remains—human judgment still matters",
                            "85% of the screen pixels are blue",
                            "The model stopped running at 85% progress",
                            "It guarantees nothing can go wrong"
                        ),
                        correctIndex = 0,
                        explanation = "AI outputs likelihood scores, not absolute certainty. Respecting uncertainty prevents blind over-trust!",
                        hint = "85% confidence means 15 out of 100 similar cases could differ."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c7_q5",
                        title = "Good Question to Ask Any AI Tool",
                        question = "Whenever someone shows you a cool AI tool, what is the smartest first question to ask?",
                        options = listOf(
                            "What examples was it trained on, and where does it still make mistakes?",
                            "What color is its server case?",
                            "How many buzzwords are on its homepage?",
                            "Can it replace every human tomorrow?"
                        ),
                        correctIndex = 0,
                        explanation = "Asking about training data and failure modes instantly reveals how trustworthy and useful an AI tool really is.",
                        hint = "Look at data + failure modes!"
                    )
                )
            ),
            Chapter(
                id = "u1_c8",
                unitId = "unit_1",
                number = 8,
                title = "Unit 1 Trial: Awakening Boss",
                subtitle = "Prove your mastery of AI fundamentals",
                stardustReward = 45,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c8_q1",
                        title = "Rule vs Learning Showdown",
                        question = "Your school wants two features: (A) calculate exact final letter grades from scores, and (B) detect whether an essay is written in Spanish or French. Which pairing is smartest?",
                        options = listOf(
                            "Fixed rules for (A) exact grade math, and pattern-learning AI for (B) messy language detection",
                            "AI guessing for (A) and fixed dictionary for (B)",
                            "Fixed rules for both, even for unseen slang",
                            "AI guessing for everything"
                        ),
                        correctIndex = 0,
                        explanation = "Deterministic math belongs in exact rules; messy natural language identification shines with AI!",
                        hint = "Use exact rules where math is fixed, AI where inputs vary wildly."
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u1_c8_q2",
                        title = "Catch the False AI Belief",
                        scenario = "Review these 4 notes before finishing Unit 1. Tap the WRONG note:",
                        clues = listOf(
                            "AI learns patterns from examples instead of obeying giant manual IF-THEN scripts.",
                            "Today's chess, vision, and voice tools are Narrow AI specialized for specific domains.",
                            "Moravec's Paradox notes physical dexterity is often harder for robots than abstract board games.",
                            "When a chatbot uses caring words, it has genuine personal feelings inside its weights."
                        ),
                        errorIndex = 3,
                        explanation = "Fluent language reflects learned human writing patterns—never genuine machine consciousness or feelings.",
                        hint = "Spot the classic human-emotion misconception!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u1_c8_q3",
                        title = "History & Compute Check",
                        statement = "True or False: The modern AI explosion happened largely because big digital datasets, fast GPUs, and deeper neural algorithms came together.",
                        isTrue = true,
                        explanation = "True! Those three pillars unlocked what 1970s hardware couldn't achieve.",
                        hint = "Data + Compute + Algorithms!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c8_q4",
                        title = "Why Uncertainty Stays",
                        question = "Why can an AI weather predictor or spam filter still make occasional errors after months of training?",
                        options = listOf(
                            "The real world constantly produces brand-new edge cases and noisy signals that fall in gray areas",
                            "Because computers forget math on Fridays",
                            "Because servers delete training logs randomly",
                            "Because narrow AI refuses to predict on clouds"
                        ),
                        correctIndex = 0,
                        explanation = "Real-world patterns are probabilistic, and edge cases never stop evolving!",
                        hint = "Think of probabilities + brand-new real-world surprises."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u1_c8_q5",
                        title = "Unit 1 Mastery Seal",
                        question = "What is the golden takeaway of Unit 1: The AI Awakening?",
                        options = listOf(
                            "AI is specialized software that learns statistical patterns from examples—with real strengths, clear limits, and zero consciousness",
                            "AI is magic thinking living inside chips",
                            "Any electric gadget with a timer is AI",
                            "Fixed code should be deleted forever"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 1 conquered! Next stop: Unit 2 — The World of Data!",
                        hint = "Look for the accurate, grounded definition."
                    )
                )
            )
        )
    ),

    // UNIT 2 — THE WORLD OF DATA (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_2",
        number = 2,
        title = "The World of Data",
        subtitle = "Cleaning, features, imbalance, drift, and privacy in real datasets",
        themeColor = World2Color,
        badgeLabel = "Data Prism",
        learningGoal = "Master structured vs unstructured data, cleaning outliers, features & labels, imbalance, drift, and privacy anonymization.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "Structured vs Unstructured",
                keyTakeaway = "Structured data fits neatly into tables; unstructured data includes photos, voice, and raw text.",
                everydayAnalogy = "A labeled spice rack vs a bustling farmers' market.",
                diagramType = DiagramType.DATA_PIPELINE
            ),
            GuidebookNote(
                title = "Quality Beats Quantity",
                keyTakeaway = "Broken, biased, or mislabeled data teaches AI the wrong patterns ('Garbage In, Garbage Out').",
                everydayAnalogy = "Studying from a textbook with misprinted answers makes you fail the real exam.",
                diagramType = DiagramType.DATA_PIPELINE
            ),
            GuidebookNote(
                title = "Features & Labels",
                keyTakeaway = "Features are the input clues (weight, color); labels are the answers we want predicted ('Apple').",
                everydayAnalogy = "Footprints are features; 'who did it' is the label.",
                diagramType = DiagramType.TRAIN_TEST_SPLIT
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u2_c1",
                unitId = "unit_2",
                number = 1,
                title = "What Counts as Data?",
                subtitle = "Structured tables vs unstructured media",
                stardustReward = 20,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c1_q1",
                        title = "Why Unstructured Data Is Harder",
                        question = "Why is a photo or voice clip called 'unstructured data' compared to a spreadsheet?",
                        options = listOf(
                            "It doesn't sit neatly in labeled rows and columns without processing first",
                            "It takes up zero storage space",
                            "AI cannot ever learn from photos or audio",
                            "It has no patterns inside it"
                        ),
                        correctIndex = 0,
                        explanation = "Photos are grids of raw pixels and audio is sound waves—AI must extract patterns rather than reading neat table columns.",
                        hint = "Think of a neat spreadsheet vs raw pixels or sound."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c1_q2",
                        title = "Spot Structured Data",
                        question = "Which example is Structured Data?",
                        options = listOf(
                            "A table of daily city temperatures, dates, and rainfall amounts",
                            "A handwritten diary entry",
                            "A 30-second street video",
                            "A song recorded in a studio"
                        ),
                        correctIndex = 0,
                        explanation = "Rows and columns with fixed fields (Date, Temp, Rainfall) are classic structured data.",
                        hint = "Which one fits cleanly into Excel or a database table?"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u2_c1_q3",
                        title = "Data Diversity Check",
                        statement = "True or False: Only numbers in spreadsheets count as data—images, emojis, and audio are NOT data.",
                        isTrue = false,
                        explanation = "False! Computers represent images, audio, and text digitally as numbers too, making them rich unstructured data.",
                        hint = "Every pixel and sound wave becomes numbers inside a computer."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c1_q4",
                        title = "Why AI Needs Data",
                        question = "Why can't a Machine Learning model start smart with zero training data?",
                        options = listOf(
                            "Because without examples, there are no patterns for the model to learn from",
                            "Because data powers the screen brightness",
                            "Because computers forget math without photos",
                            "Because models delete themselves if empty"
                        ),
                        correctIndex = 0,
                        explanation = "Learning algorithms adjust from examples—no data means no experience to calibrate predictions.",
                        hint = "Like trying to learn a new language with zero books or speakers."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c1_q5",
                        title = "How Computers See Colors",
                        question = "Under the hood, how is a digital color photograph actually stored so an AI can read it?",
                        options = listOf(
                            "As grids of Red, Green, Blue brightness numbers (pixels)",
                            "As tiny drops of paint inside the phone",
                            "As English sentences describing every tree",
                            "As magnetic radio songs"
                        ),
                        correctIndex = 0,
                        explanation = "Every pixel becomes RGB numbers (0–255), letting neural math operate directly on images!",
                        hint = "Think RGB pixel grid!"
                    )
                )
            ),
            Chapter(
                id = "u2_c2",
                unitId = "unit_2",
                number = 2,
                title = "Garbage In, Confused Out",
                subtitle = "Why dirty data ruins smart models",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c2_q1",
                        title = "Why Messy Data Breaks AI",
                        question = "Why does 'Garbage In, Garbage Out' happen when training an AI?",
                        options = listOf(
                            "AI faithfully learns whatever errors, typos, or wrong labels exist in its training examples",
                            "AI gets annoyed and turns off when files are messy",
                            "Dirty data slows down internet cables physically",
                            "AI automatically guesses the opposite of bad data"
                        ),
                        correctIndex = 0,
                        explanation = "AI has no built-in truth detector during training—if wrong labels say a cat is a toaster, it learns that mistake!",
                        hint = "Imagine studying from flashcards where half the answers are misprinted."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c2_q2",
                        title = "Fixing Sensor Outliers",
                        question = "A weather dataset logs '-999°C' whenever a sensor glitches. Why MUST engineers clean that before training?",
                        options = listOf(
                            "Otherwise the AI treats -999°C as real weather and ruins temperature forecasts",
                            "Because -999 freezes the phone screen",
                            "Because negative numbers aren't allowed in math",
                            "It makes the file color turn red"
                        ),
                        correctIndex = 0,
                        explanation = "Extreme glitch values skew averages and distort learned patterns unless cleaned or flagged.",
                        hint = "What happens to a class average if one test is typed as -999?"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u2_c2_q3",
                        title = "Spot the Data Trap",
                        scenario = "An engineer is preparing data for a fruit-sorting AI. Tap the step that will BREAK accuracy:",
                        clues = listOf(
                            "Remove duplicate corrupted photos before training.",
                            "Verify every apple photo is actually labeled 'Apple'.",
                            "Leave 40% mislabeled 'Banana' tags on oranges because 'more data is always better'.",
                            "Test lighting variety so shadows don't confuse the model."
                        ),
                        errorIndex = 2,
                        explanation = "Huge amounts of mislabeled data actively teach the AI wrong associations—quality beats raw quantity!",
                        hint = "Does 'more data' help if 40% of the labels are wrong?"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u2_c2_q4",
                        title = "Quantity Myth",
                        statement = "True or False: 10,000 messy, mislabeled examples always beat 1,000 clean, accurate examples.",
                        isTrue = false,
                        explanation = "False! Clean, representative data teaches reliable patterns, whereas noisy wrong labels poison learning.",
                        hint = "Would you rather study 1,000 accurate notes or 10,000 wrong ones?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c2_q5",
                        title = "Duplicate Rows Hazard",
                        question = "If you accidentally copy the exact same 500 customer records 10 times into your dataset, why is that harmful?",
                        options = listOf(
                            "The model over-focuses on those repeated people and leaks copies between train and test splits",
                            "It doubles the phone's speaker volume",
                            "It makes graphs draw upside down",
                            "Duplicates automatically delete themselves"
                        ),
                        correctIndex = 0,
                        explanation = "Deduplicating data prevents overweighting repeated examples and prevents fake high test scores from identical copies!",
                        hint = "What if one copy lands in Train and its clone lands in Test?"
                    )
                )
            ),
            Chapter(
                id = "u2_c3",
                unitId = "unit_2",
                number = 3,
                title = "Features & Labels",
                subtitle = "Clues going in, answers coming out",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c3_q1",
                        title = "Features vs Labels",
                        question = "You train an AI to predict house prices using square footage, bedrooms, and neighborhood. Which is the LABEL?",
                        options = listOf(
                            "The house price you want to predict",
                            "The number of bedrooms",
                            "Square footage",
                            "The neighborhood name"
                        ),
                        correctIndex = 0,
                        explanation = "Bedrooms, size, and location are input clues (features). The target answer we want predicted—house price—is the label!",
                        hint = "Features = clues going in; Label = target answer."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c3_q2",
                        title = "Why Feature Choice Matters",
                        question = "Why is 'Student ID number' a terrible feature for predicting exam scores?",
                        options = listOf(
                            "ID numbers are arbitrary tags that carry zero real clue about study or knowledge",
                            "Numbers are too small for AI to read",
                            "AI can only use 1 feature at a time",
                            "ID numbers belong only to teachers"
                        ),
                        correctIndex = 0,
                        explanation = "If you feed irrelevant ID numbers, an AI might memorize random coincidences instead of meaningful patterns!",
                        hint = "Does your roll number actually cause your test score?"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u2_c3_q3",
                        title = "Clue Check",
                        statement = "True or False: In a medical X-ray classifier predicting 'Healthy' vs 'Fracture', the X-ray image pixels are the features.",
                        isTrue = true,
                        explanation = "True! The X-ray pixels are the input features, and 'Healthy' / 'Fracture' is the target label.",
                        hint = "What goes IN to the model vs what answer comes OUT?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c3_q4",
                        title = "Why Missing Features Hurt",
                        question = "Why might an umbrella-sales predictor fail if it only sees 'Day of Week' and never sees 'Rain Forecast'?",
                        options = listOf(
                            "It's missing the strongest causal clue—rain drives umbrella sales, not Tuesdays",
                            "Because Tuesdays never have rain",
                            "Because AI only works on weekends",
                            "Because weather data is unstructured"
                        ),
                        correctIndex = 0,
                        explanation = "Models can only learn from features you give them—missing key clues limits accuracy no matter how clever the math is.",
                        hint = "What actually makes people buy umbrellas?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c3_q5",
                        title = "Feature Scaling Reason",
                        question = "If 'Age' goes from 1 to 100 and 'Annual Income' goes from 10,000 to 500,000, why do engineers scale both to similar ranges?",
                        options = listOf(
                            "So huge raw numbers like 500,000 don't drown out smaller important numbers like Age",
                            "To hide user income from graphs",
                            "To turn decimal numbers into text",
                            "To double the dataset size"
                        ),
                        correctIndex = 0,
                        explanation = "Normalizing features puts clues on a fair numeric scale so models balance them smoothly during training!",
                        hint = "Compare comparing meters vs millimeters side-by-side without converting units."
                    )
                )
            ),
            Chapter(
                id = "u2_c4",
                unitId = "unit_2",
                number = 4,
                title = "Checkpoint: Missing & Messy Data",
                subtitle = "Handling gaps, units, and typos safely",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c4_q1",
                        title = "Missing Values Choice",
                        question = "Half the rows in a height column are blank ('N/A'). Why is replacing blanks with '0 cm' dangerous?",
                        options = listOf(
                            "It tricks the model into thinking half the people are 0 cm tall instead of 'unknown'",
                            "Zero isn't a number in Kotlin",
                            "It makes the file shrink to 0 bytes",
                            "It changes everyone's name to N/A"
                        ),
                        correctIndex = 0,
                        explanation = "Replacing missing values with fake zeros distorts real distributions—use median imputation or explicit 'missing' flags!",
                        hint = "Is 'unknown' height the same as 0 cm tall?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c4_q2",
                        title = "Mixed Units Bug",
                        question = "Half your rocket dataset lists distance in kilometers and half lists miles without converting. What happens?",
                        options = listOf(
                            "The model gets wildly confused because '100' means two totally different distances",
                            "AI automatically converts miles by reading headlines",
                            "Nothing—AI ignores numbers",
                            "Miles are always larger than kilometers in math"
                        ),
                        correctIndex = 0,
                        explanation = "Consistent units across every row are essential before any model touches a table!",
                        hint = "Think of mixing °C and °F in the same Temperature column."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u2_c4_q3",
                        title = "Data Leakage Clue",
                        statement = "True or False: Including 'Final Hospital Discharge Notes' as an input feature when trying to predict disease risk at initial check-in is a data leakage bug.",
                        isTrue = true,
                        explanation = "True! You wouldn't have discharge notes yet at check-in—future clues leak target answers falsely!",
                        hint = "Only feed clues available BEFORE the moment of prediction!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u2_c4_q4",
                        title = "Spot the Pipeline Mistake",
                        scenario = "Four steps clean a delivery-time dataset. Tap the step that introduces an error:",
                        clues = listOf(
                            "Convert all delivery durations into minutes consistently.",
                            "Remove obvious glitch rows like -40 minute trips.",
                            "Standardize city spellings ('NYC', 'New York City' -> 'New York').",
                            "Keep 'Actual Arrival Time' as an input feature to predict estimated arrival time."
                        ),
                        errorIndex = 3,
                        explanation = "Actual arrival time isn't known before the trip finishes—feeding the answer as an input is classic target leakage!",
                        hint = "Which column wouldn't exist when the order is placed?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c4_q5",
                        title = "Why 80% of Work Is Data Prep",
                        question = "Why do AI engineers often spend far more time cleaning and checking data than picking fancy models?",
                        options = listOf(
                            "Even the best model fails on noisy, inconsistent data, while clean data makes simple models shine",
                            "Because cleaning data requires typing faster",
                            "Because models are allergic to spreadsheets",
                            "Because GPUs refuse to clean files"
                        ),
                        correctIndex = 0,
                        explanation = "Data-centric AI proves improving label quality and coverage delivers bigger real-world gains than endlessly tweaking layers.",
                        hint = "Clean ingredients matter more than a fancy oven!"
                    )
                )
            ),
            Chapter(
                id = "u2_c5",
                unitId = "unit_2",
                number = 5,
                title = "Outliers & Rare Events",
                subtitle = "Spotting errors vs genuine surprises",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c5_q1",
                        title = "Error vs Real Outlier",
                        question = "In a marathon runner dataset, you see one age of '240' and one runner time of '2h 01m' (elite athlete). How should you treat them?",
                        options = listOf(
                            "Fix or drop the impossible '240' typo, while keeping the genuine fast '2h 01m' athlete",
                            "Delete both immediately",
                            "Keep '240' so AI thinks humans live 240 years",
                            "Average them into 120"
                        ),
                        correctIndex = 0,
                        explanation = "Distinguish impossible measurement errors from valid rare extremes—never blindly erase true edge cases!",
                        hint = "One is physically impossible; one is an elite real record."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c5_q2",
                        title = "Why Rare Events Matter Most",
                        question = "Why are rare anomalies (like 0.1% defective airplane bolts) the hardest and most vital data to collect?",
                        options = listOf(
                            "A model rarely sees examples of defects, yet missing one failure is the costliest mistake",
                            "Because defective bolts weigh less",
                            "Because normal bolts look blurry",
                            "Because cameras delete rare photos"
                        ),
                        correctIndex = 0,
                        explanation = "Safety-critical AI focuses intensely on gathering enough rare failure cases so models actually recognize them.",
                        hint = "Rare != unimportant!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u2_c5_q3",
                        title = "Balanced Sampling Check",
                        statement = "True or False: Collecting targeted extra examples of rare error cases helps a model learn them far better than ignoring imbalance.",
                        isTrue = true,
                        explanation = "True! Active data collection and smart class weighting stop models from ignoring rare classes.",
                        hint = "Give rare classes enough study examples!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c5_q4",
                        title = "What Is Data Augmentation?",
                        question = "Why do vision teams slightly rotate, crop, or brighten existing training photos ('data augmentation')?",
                        options = listOf(
                            "To safely multiply useful variety so the model handles slightly tilted or dim real-world camera shots",
                            "To blur out every face",
                            "To fake test scores",
                            "To double battery life"
                        ),
                        correctIndex = 0,
                        explanation = "Label-preserving tweaks (mild tilt, crop, brightness) teach models invariance to natural camera differences.",
                        hint = "A slightly tilted cat photo is still a cat!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u2_c5_q5",
                        title = "Bad Augmentation Trap",
                        scenario = "A digit-reading AI (0 to 9) tries data augmentation. Which flip will RUIN its labels?",
                        clues = listOf(
                            "Shift the digit 2 pixels left or right.",
                            "Slightly adjust ink brightness.",
                            "Rotate '4' slightly by 5 degrees.",
                            "Flip '6' upside down 180 degrees while keeping the label '6'."
                        ),
                        errorIndex = 3,
                        explanation = "Flipping a '6' upside down turns it into a '9'! Augmentation must NEVER alter what the true label is.",
                        hint = "What does an upside-down 6 look like?"
                    )
                )
            ),
            Chapter(
                id = "u2_c6",
                unitId = "unit_2",
                number = 6,
                title = "Class Imbalance & Coverage",
                subtitle = "Why 99% accuracy can hide total failure",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c6_q1",
                        title = "Why Class Imbalance Fails",
                        question = "In a fraud dataset where 999 transactions are safe and 1 is fraud, why does an AI that ALWAYS predicts 'Safe' score 99.9% accuracy yet fail terribly?",
                        options = listOf(
                            "It catches ZERO fraud while looking great on raw accuracy percentage",
                            "Because 99.9% means the computer is broken",
                            "Because fraud only happens on weekends",
                            "Because AI hates odd numbers"
                        ),
                        correctIndex = 0,
                        explanation = "Imbalanced datasets trick naive accuracy scores! You must measure whether the AI actually catches the rare important cases.",
                        hint = "If 999 of 1,000 emails are normal, saying 'Normal' blindly gets 99.9%—and misses every scam!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u2_c6_q2",
                        title = "The Missing Owl Mystery",
                        scenario = "A park app wants AI to identify ALL local birds. Spot the critical flaw in their plan:",
                        clues = listOf(
                            "Collect 500 clear photos of sparrows and pigeons.",
                            "Double-check every sparrow and pigeon label.",
                            "Include zero photos of owls, hawks, or ducks.",
                            "Expect the AI to recognize owls accurately in the park."
                        ),
                        errorIndex = 3,
                        explanation = "An AI cannot recognize a bird category it never saw during training—missing classes create instant blind spots!",
                        hint = "Look for what's completely absent from the dataset."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u2_c6_q3",
                        title = "Per-Group Metrics",
                        statement = "True or False: Checking accuracy separately for EVERY class and user group prevents hidden blind spots inside a high overall score.",
                        isTrue = true,
                        explanation = "True! Breaking metrics down by class/group reveals where a model silently fails.",
                        hint = "One headline average can hide 0% on a minority group!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c6_q4",
                        title = "Why Synthetic Oversampling Needs Care",
                        question = "If you copy 10 fraud cases 100 times BEFORE splitting Train vs Test, what goes wrong?",
                        options = listOf(
                            "Identical copies leak into both Train and Test, making test scores look falsely heroic",
                            "It erases all safe transactions",
                            "It slows down keyboard typing",
                            "It converts fraud into safe rows"
                        ),
                        correctIndex = 0,
                        explanation = "Always split Train, Validation, and Test FIRST before resampling or oversampling the training split only!",
                        hint = "Split FIRST, resample training ONLY!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c6_q5",
                        title = "Open-Set Reality",
                        question = "What happens if a 3-class detector trained ONLY on Apples, Bananas, and Oranges is shown a Basketball?",
                        options = listOf(
                            "It's forced to pick one of the 3 known fruits—likely calling the basketball an 'Orange' with high confidence!",
                            "It automatically invents a new 'Basketball' category by itself",
                            "It turns into a sports referee",
                            "It prints 'Error 404 Fruit Not Found' naturally without extra engineering"
                        ),
                        correctIndex = 0,
                        explanation = "Closed-set classifiers only pick among known labels—good engineers add confidence thresholds and 'Unknown/Other' categories!",
                        hint = "Round + orange color -> forced guess!"
                    )
                )
            ),
            Chapter(
                id = "u2_c7",
                unitId = "unit_2",
                number = 7,
                title = "Data Drift & Privacy Anonymization",
                subtitle = "Keeping datasets fresh and respectful",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c7_q1",
                        title = "Why Sunlight-Only Training Fails",
                        question = "Why does a self-driving sign detector trained ONLY on sunny noon photos struggle during evening rain?",
                        options = listOf(
                            "Real-world lighting and weather shifted away from its training examples",
                            "Rain erases metal stop signs",
                            "Cameras lose power at night",
                            "AI prefers warm weather"
                        ),
                        correctIndex = 0,
                        explanation = "When test conditions differ from training conditions (domain shift), accuracy drops unless diverse conditions are included.",
                        hint = "Think about practicing only in sunshine and taking the real test in a storm."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c7_q2",
                        title = "What Is Concept Drift?",
                        question = "Why did a 2019 travel-demand AI suddenly fail completely in spring 2020?",
                        options = listOf(
                            "Human behavior shifted dramatically ('data/concept drift'), making old 2019 patterns outdated",
                            "Airplanes forgot how to fly",
                            "Maps lost all city names",
                            "2020 had fewer days in April"
                        ),
                        correctIndex = 0,
                        explanation = "Real-world habits shift over time (pandemics, trends, slang)—models require ongoing monitoring and fresh retraining.",
                        hint = "Past data stops matching a changed present!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u2_c7_q3",
                        title = "Data Minimization Rule",
                        statement = "True or False: Collecting only the data features strictly needed for your task—and stripping personal names/emails—protects user privacy better.",
                        isTrue = true,
                        explanation = "True! Data minimization and anonymization reduce risk if a dataset is ever inspected or breached.",
                        hint = "Don't store private IDs you don't even need!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c7_q4",
                        title = "Why Removing Names Isn't Always Enough",
                        question = "Even if you delete 'Full Name' from a public medical dataset, why could someone still figure out who a patient is?",
                        options = listOf(
                            "Combining exact Birthdate + ZIP code + rare hospital visit date can uniquely re-identify someone",
                            "Because computers print invisible names",
                            "Because medical files glow in the dark",
                            "Because ZIP codes include phone passwords"
                        ),
                        correctIndex = 0,
                        explanation = "Quasi-identifiers combined together can re-identify individuals—true anonymization requires careful aggregation or generalizing dates/regions!",
                        hint = "How many people born on your exact day live in your exact postal code?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c7_q5",
                        title = "Consent & Provenance",
                        question = "What does 'dataset provenance' track?",
                        options = listOf(
                            "Where data came from, who consented/licensed it, how it was cleaned, and what limitations it has",
                            "How fast the hard drive spins",
                            "What font was used in Excel",
                            "How many emojis appear in column 1"
                        ),
                        correctIndex = 0,
                        explanation = "Tracking provenance (Datasheets for Datasets) helps teams prove legal consent, spot bias, and debug failures later.",
                        hint = "Like nutrition labels + origin story for datasets!"
                    )
                )
            ),
            Chapter(
                id = "u2_c8",
                unitId = "unit_2",
                number = 8,
                title = "Unit 2 Trial: The Data Vault",
                subtitle = "Master real-world data engineering",
                stardustReward = 45,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c8_q1",
                        title = "Diagnosing Sudden Drop",
                        question = "An online store's recommendation AI worked great all year, then crashed in accuracy after a major app redesign changed button names. Why?",
                        options = listOf(
                            "Input data schema/pipeline drifted when button logs changed, breaking what the model expects",
                            "The model got bored of shopping",
                            "Users stopped liking discounts",
                            "Buttons don't send data"
                        ),
                        correctIndex = 0,
                        explanation = "Upstream logging or schema changes silently break downstream ML unless teams monitor incoming data distributions!",
                        hint = "Watch what changed in the input pipeline!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u2_c8_q2",
                        title = "Spot the Unsafe Dataset Plan",
                        scenario = "A health-fitness team builds a workout dataset. Tap the step that violates good data practice:",
                        clues = listOf(
                            "Standardize heart-rate sensors to beats-per-minute.",
                            "Split users strictly into Train vs Test so the same person isn't in both.",
                            "Audit accuracy across ages and fitness levels.",
                            "Scrape private medical records without consent because 'more rows help'."
                        ),
                        errorIndex = 3,
                        explanation = "Private personal data requires explicit consent and privacy safeguards—never scrape private records!",
                        hint = "Look for consent and privacy violations."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u2_c8_q3",
                        title = "Representative Data Check",
                        statement = "True or False: Representative data means your training samples cover the real variety of people, lighting, and edge cases the AI will meet in the real world.",
                        isTrue = true,
                        explanation = "True! Representative, clean data is the #1 foundation of reliable AI.",
                        hint = "Does training data need to reflect real-world variety?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c8_q4",
                        title = "Why Feature Quality Beats Random Columns",
                        question = "Adding 50 unrelated random ID and timestamp columns to a tiny dataset usually makes a model...",
                        options = listOf(
                            "Worse on new data, because it memorizes accidental noise in those 50 useless columns",
                            "Twice as accurate on everything",
                            "Run faster on paper",
                            "Immune to outliers"
                        ),
                        correctIndex = 0,
                        explanation = "Irrelevant columns invite spurious correlations—curate meaningful signals cleanly!",
                        hint = "More noisy columns = more chances to memorize coincidences."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u2_c8_q5",
                        title = "Unit 2 Mastery Seal",
                        question = "Which principle sums up Unit 2: The World of Data?",
                        options = listOf(
                            "Clean, representative, consented, leakage-free data powers trustworthy models far more than raw volume alone",
                            "More mislabeled rows always fix a bad model",
                            "Unstructured media can never become numbers",
                            "Once cleaned, data never drifts"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 2 conquered! Onward to Unit 3: Machine Learning!",
                        hint = "Quality + coverage + privacy + freshness!"
                    )
                )
            )
        )
    )
)

package com.example.data

import com.example.ui.theme.World3Color
import com.example.ui.theme.World4Color

val units3To4: List<WorldUnit> = listOf(
    // UNIT 3 — MACHINE LEARNING (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_3",
        number = 3,
        title = "Machine Learning",
        subtitle = "Training loops, train/val/test splits, overfitting, trees & evaluation metrics",
        themeColor = World3Color,
        badgeLabel = "Learning Core",
        learningGoal = "Master error-driven training, train/val/test discipline, overfitting vs underfitting, supervised/unsupervised/RL, decision trees, and precision vs recall.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "The ML Learning Loop",
                keyTakeaway = "ML models improve by predicting, measuring error, and nudging internal settings to shrink future error.",
                everydayAnalogy = "Shooting free throws: see if you missed left or short, adjust aim, and shoot again.",
                diagramType = DiagramType.TRAIN_TEST_SPLIT
            ),
            GuidebookNote(
                title = "Don't Peek at the Exam",
                keyTakeaway = "Testing on unseen data proves whether a model learned general patterns or memorized answers (overfitting).",
                everydayAnalogy = "Memorizing 10 practice spellings fails on a brand-new spelling word.",
                diagramType = DiagramType.TRAIN_TEST_SPLIT
            ),
            GuidebookNote(
                title = "Precision vs Recall",
                keyTakeaway = "Precision checks 'When I raise an alarm, am I right?'; Recall checks 'Did I catch all real emergencies?'",
                everydayAnalogy = "Smoke alarm: false beeps hurt precision; missing a real fire hurts recall.",
                diagramType = DiagramType.TRAIN_TEST_SPLIT
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u3_c1",
                unitId = "unit_3",
                number = 1,
                title = "Learning from Error",
                subtitle = "Why mistakes actually train the model",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c1_q1",
                        title = "Why Measure Error?",
                        question = "Why does a Machine Learning model calculate how wrong its prediction was during training?",
                        options = listOf(
                            "So it knows which direction and how much to adjust its internal settings next",
                            "To delete the dataset and quit",
                            "To punish the user with pop-ups",
                            "To freeze the numbers permanently"
                        ),
                        correctIndex = 0,
                        explanation = "Measuring error (loss) gives the model a compass—telling it how to nudge parameters to get closer next round.",
                        hint = "Think of adjusting your aim after seeing where an arrow landed."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c1_q2",
                        title = "What Happens Round by Round?",
                        question = "When a model starts training, its first guesses are almost random. Why do they get better over thousands of steps?",
                        options = listOf(
                            "Each step nudges parameters slightly in the direction that shrinks prediction error",
                            "The computer warms up physically and thinks faster",
                            "The answers get easier over time",
                            "Random luck eventually freezes at 100%"
                        ),
                        correctIndex = 0,
                        explanation = "Iterative optimization (like gradient descent) steadily reduces error step after step across the training set.",
                        hint = "Small adjustments repeated thousands of times add up!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u3_c1_q3",
                        title = "Training Reality",
                        statement = "True or False: Once a model finishes training once, it never needs updating even if the real world changes completely.",
                        isTrue = false,
                        explanation = "False! New slang, new scams, and changing trends mean real-world models need fresh data and retraining.",
                        hint = "Would a 2010 spam filter catch 2026 scams without updates?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c1_q4",
                        title = "Right Training Order",
                        question = "Which sequence shows the true Machine Learning training loop?",
                        options = listOf(
                            "Take example -> Predict -> Measure error -> Adjust settings",
                            "Delete labels -> Guess randomly -> Ship to users",
                            "Test on secret exam -> Train on exam -> Guess",
                            "Pick random number -> Never change it"
                        ),
                        correctIndex = 0,
                        explanation = "Every supervised ML training round follows: input -> predict -> loss/error -> parameter update.",
                        hint = "Predict first, compare to truth, then adjust!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c1_q5",
                        title = "Why 'Loss' Should Shrink",
                        question = "On a training chart, you want the 'loss curve' going DOWN over time. Why?",
                        options = listOf(
                            "Loss measures mistake size—lower loss means predictions are getting closer to actual answers",
                            "Lower loss means the battery is draining",
                            "Higher loss means better accuracy",
                            "Loss measures how many files were lost"
                        ),
                        correctIndex = 0,
                        explanation = "In ML, 'loss' is the mathematical error penalty—shrinking loss shows learning is succeeding.",
                        hint = "Error penalty going down = better predictions!"
                    )
                )
            ),
            Chapter(
                id = "u3_c2",
                unitId = "unit_3",
                number = 2,
                title = "Train, Validation & Test Split",
                subtitle = "Why memorizing isn't learning",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c2_q1",
                        title = "Why Keep a Test Set Hidden?",
                        question = "Why do AI engineers lock away 20% of their data as an unseen 'Test Set' instead of training on 100% of it?",
                        options = listOf(
                            "To check if the model truly learned general patterns rather than memorizing training examples",
                            "Because computers get tired if they read 100% of files",
                            "To save 20% electricity",
                            "Because 20% of data is always corrupted"
                        ),
                        correctIndex = 0,
                        explanation = "Testing on data the model already saw is like giving a student the exact exam answers beforehand—it measures memory, not skill!",
                        hint = "How does a teacher test if you understood math vs memorized the worksheet?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c2_q2",
                        title = "Why Overfitting Happens",
                        question = "A plant AI scores 99% on training photos, but only 52% on new garden photos. WHY did that happen?",
                        options = listOf(
                            "Overfitting: it memorized background noise and quirks instead of real leaf shapes",
                            "Underfitting: it didn't train long enough",
                            "New garden photos have invisible pixels",
                            "99% training score proves the test set is wrong"
                        ),
                        correctIndex = 0,
                        explanation = "Overfitting happens when a model memorizes tiny quirks in training examples that don't generalize to new real-world inputs.",
                        hint = "Huge gap between Training score and Unseen Test score = ?"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u3_c2_q3",
                        title = "Spot the Cheating Mistake",
                        scenario = "A student boasts their AI got 100% accuracy! Spot the mistake in how they tested it:",
                        clues = listOf(
                            "They collected 1,000 clean dog and cat photos.",
                            "They trained the model on all 1,000 photos for 50 rounds.",
                            "They tested the model on the EXACT same 1,000 photos.",
                            "They noticed no difference between training and test accuracy."
                        ),
                        errorIndex = 2,
                        explanation = "Testing on the exact training photos is data leakage—it proves memorization, not real-world generalization!",
                        hint = "Never grade a model on questions it already practiced!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u3_c2_q4",
                        title = "Generalization Check",
                        statement = "True or False: A slightly lower training score (like 92%) with a matching 91% unseen test score is better than 100% train / 55% test.",
                        isTrue = true,
                        explanation = "True! Consistent high performance on unseen test data proves real generalization.",
                        hint = "Which model actually works on new users' photos?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c2_q5",
                        title = "Why Have a 3rd 'Validation' Split?",
                        question = "Why do pros keep a middle 'Validation Set' separate from the final locked 'Test Set'?",
                        options = listOf(
                            "To tune settings and compare models safely without accidentally memorizing the final Test exam",
                            "To double the electricity speed",
                            "Because computers prefer odd numbers like 3",
                            "To delete 20% of good rows"
                        ),
                        correctIndex = 0,
                        explanation = "Train teaches weights, Validation picks your best model settings, and Test gives one honest final grade!",
                        hint = "Homework (Train) -> Practice Quiz (Validation) -> Sealed Final Exam (Test)!"
                    )
                )
            ),
            Chapter(
                id = "u3_c3",
                unitId = "unit_3",
                number = 3,
                title = "Supervised vs Unsupervised",
                subtitle = "Labeled answers vs hidden clusters",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c3_q1",
                        title = "Why Use Unsupervised Learning?",
                        question = "When is Unsupervised Learning the right choice instead of Supervised Learning?",
                        options = listOf(
                            "When you have lots of data WITHOUT preset answer labels and want AI to discover natural groups",
                            "When every example already comes with an exact target price or name",
                            "When you want to skip collecting data",
                            "When you want fixed IF-THEN rules"
                        ),
                        correctIndex = 0,
                        explanation = "Unsupervised clustering shines when nobody labeled the dataset yet—the AI groups similar items by shared traits.",
                        hint = "No labels? Let AI discover clusters on its own!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c3_q2",
                        title = "Spot Supervised Learning",
                        question = "Which problem is Supervised Learning?",
                        options = listOf(
                            "Predicting house prices using past houses labeled with their actual sale prices",
                            "Exploring mystery shopper habits with zero predefined categories",
                            "Grouping similar stars in raw telescope data with no names",
                            "Compressing a photo without labels"
                        ),
                        correctIndex = 0,
                        explanation = "Because past sale prices act as ground-truth labels, predicting prices is supervised learning.",
                        hint = "Look for the task with known target answers ('labels')."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u3_c3_q3",
                        title = "Cluster Meaning",
                        statement = "True or False: Unsupervised clustering automatically knows human names for each group it finds.",
                        isTrue = false,
                        explanation = "False! Clustering groups similar items into 'Group A' and 'Group B', and humans inspect and name what each cluster represents.",
                        hint = "Sorting LEGOs by color doesn't automatically print labels on the bins!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c3_q4",
                        title = "Why Labeling Costs Time",
                        question = "Why is Supervised Learning often expensive to set up for huge datasets?",
                        options = listOf(
                            "Humans often have to carefully label thousands or millions of examples first",
                            "Labels cost extra money per pixel on screens",
                            "Computers refuse to read labeled files",
                            "Supervised models require 100 screens"
                        ),
                        correctIndex = 0,
                        explanation = "Medical scans, street signs, and audio transcripts require careful human labeling before supervised training can begin.",
                        hint = "Where do all those ground-truth answer tags come from?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c3_q5",
                        title = "What About Reinforcement Learning?",
                        question = "A robot arm tries grabbing blocks, earns +1 reward when a stack stays up and -1 when it falls. Which ML style is this?",
                        options = listOf(
                            "Reinforcement Learning—learning actions through trial, environment feedback, and rewards",
                            "Static spreadsheet sorting",
                            "Spellcheck rule coding",
                            "Database backup"
                        ),
                        correctIndex = 0,
                        explanation = "Reinforcement Learning trains agents through actions and reward signals over time—used in robotics and game mastery!",
                        hint = "Actions + Reward/Penalty feedback loop!"
                    )
                )
            ),
            Chapter(
                id = "u3_c4",
                unitId = "unit_3",
                number = 4,
                title = "Checkpoint: Underfitting vs Overfitting",
                subtitle = "Finding the sweet spot of generalization",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c4_q1",
                        title = "Spot Underfitting",
                        question = "A model scores only 54% on Training AND 53% on Test—missing even basic patterns. What is this called?",
                        options = listOf(
                            "Underfitting—the model is too simple or hasn't trained enough to capture the pattern",
                            "Overfitting—it memorized too much",
                            "Perfect generalization",
                            "Test leakage"
                        ),
                        correctIndex = 0,
                        explanation = "Low Train + Low Test = Underfitting! Like trying to fit a curved mountain road with one rigid straight line.",
                        hint = "Doing poorly on BOTH practice and exam!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c4_q2",
                        title = "How to Fix Underfitting",
                        question = "If your model is clearly underfitting, which step helps most?",
                        options = listOf(
                            "Add richer relevant features or use a slightly more expressive model",
                            "Delete half your features",
                            "Stop training after 1 step",
                            "Add random noise labels"
                        ),
                        correctIndex = 0,
                        explanation = "Underfitting needs MORE expressive capacity or better clue features so the model can actually represent the pattern!",
                        hint = "Model too simple? Give it better clues or a bit more capacity."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u3_c4_q3",
                        title = "Early Stopping Trick",
                        statement = "True or False: Watching when Validation Error stops improving and starts climbing back up lets engineers stop training right before overfitting sets in.",
                        isTrue = true,
                        explanation = "True! 'Early stopping' saves the sweet-spot checkpoint where generalization is strongest.",
                        hint = "Stop studying once you start memorizing typos instead of rules!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c4_q4",
                        title = "Why Regularization Works",
                        question = "What does 'regularization' do during training?",
                        options = listOf(
                            "Gently penalizes overly complex, wiggly rules so the model prefers simpler, general patterns",
                            "Deletes the test set automatically",
                            "Sets all weights to 100",
                            "Requires regular restarts"
                        ),
                        correctIndex = 0,
                        explanation = "Regularization keeps weights modest and smooth, discouraging the model from chasing tiny random noise spikes.",
                        hint = "Prefer smooth general curves over jagged memorization!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u3_c4_q5",
                        title = "Diagnose the Sweet Spot",
                        scenario = "Four models ran on the same task. Tap the one suffering BAD OVERFITTING:",
                        clues = listOf(
                            "Model A: 60% Train, 59% Test (underfitting).",
                            "Model B: 91% Train, 89% Test (healthy fit!).",
                            "Model C: 87% Train, 86% Test (solid fit).",
                            "Model D: 99.8% Train, 54% Test."
                        ),
                        errorIndex = 3,
                        explanation = "99.8% Train vs 54% Test is a massive generalization cliff—Model D memorized training noise!",
                        hint = "Find the giant gap between Train and Test."
                    )
                )
            ),
            Chapter(
                id = "u3_c5",
                unitId = "unit_3",
                number = 5,
                title = "Classification vs Regression",
                subtitle = "Predicting categories vs predicting numbers",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c5_q1",
                        title = "Category vs Continuous Number",
                        question = "Which task is REGRESSION instead of Classification?",
                        options = listOf(
                            "Predicting tomorrow's exact rainfall in millimeters (e.g., 14.2 mm)",
                            "Sorting emails into 'Spam' vs 'Primary'",
                            "Detecting 'Cat', 'Dog', or 'Rabbit' in a photo",
                            "Tagging reviews as 'Positive' or 'Negative'"
                        ),
                        correctIndex = 0,
                        explanation = "Classification picks a discrete category; Regression predicts a continuous numeric value on a scale!",
                        hint = "Categories = Classification; Continuous quantities = Regression!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c5_q2",
                        title = "Multi-Class Example",
                        question = "A recycling camera sorts bottles into Plastic, Glass, Aluminum, or Paper. What type of task is this?",
                        options = listOf(
                            "Multi-class Classification",
                            "Linear Regression",
                            "Unsupervised Clustering with zero labels",
                            "Audio synthesis"
                        ),
                        correctIndex = 0,
                        explanation = "Choosing 1 among 4 labeled discrete buckets is classic multi-class classification!",
                        hint = "4 distinct labeled buckets!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u3_c5_q3",
                        title = "Probability Outputs",
                        statement = "True or False: Most classifiers actually output probabilities (like 88% Dog, 12% Wolf) rather than just a blind blind-folded yes/no.",
                        isTrue = true,
                        explanation = "True! Seeing 51% vs 99% confidence lets apps decide when to act automatically vs ask a human!",
                        hint = "88% vs 51% tells you how unsure the model is."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c5_q4",
                        title = "Regression Mistake Check",
                        question = "Why shouldn't you use strict '% exact-match' to grade a House Price Regression model?",
                        options = listOf(
                            "Predicting $299,800 vs actual $300,000 is super accurate—exact $1 match ignores how close the number is!",
                            "Houses don't have prices",
                            "Regression always guesses 0",
                            "Dollars can't be divided"
                        ),
                        correctIndex = 0,
                        explanation = "Regression uses error distance metrics (like average dollar mistake MAE/RMSE), not exact-equality matching!",
                        hint = "Being off by $200 on a $300,000 house is awesome, not a 0% fail!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c5_q5",
                        title = "Why Thresholds Matter",
                        question = "A cancer-screening classifier outputs 'risk = 0.35'. Lowering the alert threshold from 0.50 to 0.25 will...",
                        options = listOf(
                            "Flag more potential cases for doctor review (fewer missed patients, slightly more false alarms)",
                            "Delete 25% of training photos",
                            "Make the model run slower",
                            "Turn regression into clustering"
                        ),
                        correctIndex = 0,
                        explanation = "Adjusting probability thresholds tunes sensitivity to match real-world stakes!",
                        hint = "Lower alert bar -> catches more cases!"
                    )
                )
            ),
            Chapter(
                id = "u3_c6",
                unitId = "unit_3",
                number = 6,
                title = "Decision Trees & Ensembles",
                subtitle = "Wisdom of forests over a single tree",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c6_q1",
                        title = "How a Decision Tree Thinks",
                        question = "How does a Decision Tree classify an input?",
                        options = listOf(
                            "By asking a branching flowchart of learned Yes/No threshold questions on features",
                            "By drawing trees on screen",
                            "By multiplying 1 billion random words",
                            "By copying Wikipedia"
                        ),
                        correctIndex = 0,
                        explanation = "A Decision Tree learns the smartest split questions ('Is temp > 25°C? -> Is humidity > 80%?') directly from data!",
                        hint = "Think of automated 20-Questions!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c6_q2",
                        title = "Why Random Forests Beat One Tree",
                        question = "Why do tabular ML teams often combine 200 diverse Decision Trees ('Random Forest' / Ensemble) instead of trusting 1 giant tree?",
                        options = listOf(
                            "Averaging many slightly different trees cancels out individual quirks and boosts unseen test accuracy",
                            "Because 200 trees print greener graphics",
                            "Because one tree cannot read numbers",
                            "Because forests delete outliers physically"
                        ),
                        correctIndex = 0,
                        explanation = "One deep tree overfits easily; combining a 'wisdom-of-the-crowd' ensemble smooths errors dramatically!",
                        hint = "One guesser vs a diverse committee voting together!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u3_c6_q3",
                        title = "Interpretability Perk",
                        statement = "True or False: Small decision trees are often easier for humans to inspect and explain than massive 100-layer neural networks.",
                        isTrue = true,
                        explanation = "True! You can trace the exact branch rules ('Income > X and Debt < Y') that led to a decision.",
                        hint = "Can you read a simple flowchart rule easily?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c6_q4",
                        title = "Trees vs Deep Neural Nets",
                        question = "For neat spreadsheet tables (like housing prices or credit risk), why do Gradient Boosted Trees still rival huge neural nets?",
                        options = listOf(
                            "Boosted trees handle mixed table columns, missing gaps, and sharp thresholds cleanly with far less compute",
                            "Neural nets can't read spreadsheets at all",
                            "Trees don't need labels",
                            "Boosted trees run without data"
                        ),
                        correctIndex = 0,
                        explanation = "Pro builders match models to data: Boosted Trees shine on structured tables; Deep Nets shine on images, audio, and text!",
                        hint = "Structured tables -> Tree ensembles often win!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c6_q5",
                        title = "What Does 'Boosting' Mean?",
                        question = "In Gradient Boosted Trees, how does each new small tree improve the team?",
                        options = listOf(
                            "Each new tree focuses specifically on fixing the mistakes made by the earlier trees combined",
                            "Each tree copies the first tree identically",
                            "It boosts screen brightness",
                            "It doubles file compression"
                        ),
                        correctIndex = 0,
                        explanation = "Sequential boosting learns from remaining residuals—turning weak trees into an ultra-strong predictor!",
                        hint = "Teamwork where the next teammate covers the gaps left by previous teammates!"
                    )
                )
            ),
            Chapter(
                id = "u3_c7",
                unitId = "unit_3",
                number = 7,
                title = "Precision, Recall & Confusion Matrices",
                subtitle = "Measuring the right kind of mistake",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c7_q1",
                        title = "False Positive vs False Negative",
                        question = "A fire alarm rings loudly when you merely burnt toast. Which mistake is that?",
                        options = listOf(
                            "False Positive—a false alarm when there was no real fire",
                            "False Negative—missing a real fire",
                            "True Positive—accurate alert",
                            "Overfitting test data"
                        ),
                        correctIndex = 0,
                        explanation = "False Positive = cried wolf (false alarm). False Negative = missed the real event!",
                        hint = "Alarm triggered '+' when reality was '-'!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c7_q2",
                        title = "When Recall Is King",
                        question = "In airport luggage weapon screening, which error is far more dangerous?",
                        options = listOf(
                            "False Negative (missing a real weapon)—so high RECALL is top priority",
                            "False Positive (opening a bag for a harmless hairdryer)",
                            "Having too many colors on screen",
                            "Sorting suitcases alphabetically"
                        ),
                        correctIndex = 0,
                        explanation = "When missing a real positive is catastrophic (disease, weapons, hazards), maximizing Recall comes first!",
                        hint = "Better an extra bag check than missing a real threat!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c7_q3",
                        title = "When Precision Matters Most",
                        question = "Your email spam filter aggressively deletes important job offer emails into junk! Which metric is suffering?",
                        options = listOf(
                            "Precision—too many things flagged as 'Spam' were actually real important emails",
                            "Screen resolution",
                            "Training speed",
                            "Cluster count"
                        ),
                        correctIndex = 0,
                        explanation = "High Precision means: when the filter marks something as Spam, it is genuinely Spam (very few false alarms).",
                        hint = "Out of all items flagged positive, how many truly were positive?"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u3_c7_q4",
                        title = "Precision-Recall Tradeoff",
                        statement = "True or False: Pushing Recall toward 100% by raising alarms on everything usually lowers Precision by creating more false alarms.",
                        isTrue = true,
                        explanation = "True! Balancing Precision and Recall (often tracked with F1 score) is one of ML's core engineering tradeoffs.",
                        hint = "Beeping at every shadow catches all burglars AND lots of squirrels!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u3_c7_q5",
                        title = "Spot the Broken Evaluation",
                        scenario = "A wildfire camera team celebrates 99.5% accuracy. Spot the flaw:",
                        clues = listOf(
                            "995 of 1,000 test frames had clear sky with no fire.",
                            "5 test frames showed actual early wildfire smoke.",
                            "The model predicted 'No Fire' on ALL 1,000 frames.",
                            "The team concluded Recall for fires is 100%."
                        ),
                        errorIndex = 3,
                        explanation = "Predicting 'No Fire' on all 5 real fires gives 0% Recall on wildfires—total failure hidden behind 99.5% overall accuracy!",
                        hint = "How many of the 5 real fires did it catch?"
                    )
                )
            ),
            Chapter(
                id = "u3_c8",
                unitId = "unit_3",
                number = 8,
                title = "Unit 3 Trial: Model Rescue Boss",
                subtitle = "Diagnosing and fixing broken ML pipelines",
                stardustReward = 45,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c8_q1",
                        title = "Why the Rover Failed",
                        question = "A rover's landing AI trained on 950 flat-ground photos and only 10 boulder photos. Why does it now mistake boulders for safe pads?",
                        options = listOf(
                            "Severe dataset imbalance—it rarely saw boulders, so it defaults to predicting 'Safe Pad'",
                            "The rover wheels are too heavy",
                            "Boulders reflect too much sunlight for math",
                            "It overfit on boulders"
                        ),
                        correctIndex = 0,
                        explanation = "With 95:1 imbalance, guessing 'Safe Pad' gives easy training accuracy while failing fatally on rare hazards!",
                        hint = "Count how many boulder examples the model actually got to practice on."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c8_q2",
                        title = "Shortcut Learning Trap",
                        question = "An AI trained to spot wolves vs huskies got 95% accuracy—until winter ended and it failed completely! Turns out wolves were photographed in snow and huskies on grass. Why did it fail?",
                        options = listOf(
                            "It learned a shortcut ('snow = wolf') instead of looking at the actual animal",
                            "Wolves change color in summer",
                            "Cameras lose focus without snow",
                            "Huskies aren't mammals"
                        ),
                        correctIndex = 0,
                        explanation = "ML models take the easiest statistical shortcut in the data! If background correlates with the label, it cheats using background.",
                        hint = "The model looked at the ground instead of the dog/wolf!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u3_c8_q3",
                        title = "Pick the Bad Fix",
                        scenario = "Your ML model is overfitting badly (98% train, 58% test). Which action will make overfitting WORSE?",
                        clues = listOf(
                            "Collect more diverse training examples.",
                            "Stop training earlier before it memorizes noise.",
                            "Remove irrelevant ID columns so it stops memorizing coincidences.",
                            "Train on the test set too so the test score looks like 99%."
                        ),
                        errorIndex = 3,
                        explanation = "Training on the test set destroys your ability to measure real-world performance—it hides overfitting instead of fixing it!",
                        hint = "Which option is pure exam cheating?"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u3_c8_q4",
                        title = "Model Rescue Mastery",
                        statement = "True or False: Checking what features a model relies on and testing on fresh unseen data prevents 'shortcut' failures.",
                        isTrue = true,
                        explanation = "True! Careful testing catches shortcut learning before a model ever reaches real users.",
                        hint = "Always verify the model works when backgrounds change!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u3_c8_q5",
                        title = "Unit 3 Mastery Seal",
                        question = "Which mindset makes a skilled Machine Learning builder?",
                        options = listOf(
                            "Protect Train/Val/Test splits, pick metrics matching real stakes, and watch closely for shortcuts or overfitting",
                            "Always train and test on the same file for 100%",
                            "Pick raw accuracy even on 999:1 imbalanced emergencies",
                            "Assume high training accuracy guarantees real-world success"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 3 conquered! Ready to dive inside neural networks in Unit 4!",
                        hint = "Clean splits + real-world metrics + vigilance against shortcuts!"
                    )
                )
            )
        )
    ),

    // UNIT 4 — INSIDE THE NEURAL NETWORK (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_4",
        number = 4,
        title = "Inside the Neural Network",
        subtitle = "Neurons, weights, activations, backprop, CNNs & Attention",
        themeColor = World4Color,
        badgeLabel = "Synapse Core",
        learningGoal = "Understand artificial neurons, weights & biases, activations, loss & gradient descent, backpropagation, CNN vision, and Transformer attention.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "Inspired by, Not Equal to",
                keyTakeaway = "Artificial neurons combine weighted input numbers—they are math units, not living brain cells.",
                everydayAnalogy = "Deciding whether to bring an umbrella: dark clouds get weight +5, light wind gets +1.",
                diagramType = DiagramType.NEURAL_LAYERS
            ),
            GuidebookNote(
                title = "Weights Are Volume Knobs",
                keyTakeaway = "Training a neural network literally means tuning connection weights up or down to shrink error.",
                everydayAnalogy = "Mixing a song on a soundboard until the vocals and beat balance cleanly.",
                diagramType = DiagramType.NEURAL_LAYERS
            ),
            GuidebookNote(
                title = "Deep Layer Hierarchy & Attention",
                keyTakeaway = "Vision CNNs stack edges -> shapes -> objects; Transformers use Attention to link related words across distance.",
                everydayAnalogy = "Reading a mystery novel and noticing how a clue in Chapter 1 connects to Chapter 10.",
                diagramType = DiagramType.NEURAL_LAYERS
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u4_c1",
                unitId = "unit_4",
                number = 1,
                title = "The Artificial Neuron",
                subtitle = "Math relays, not living brains",
                stardustReward = 25,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c1_q1",
                        title = "What Does One Neuron Do?",
                        question = "At its core, what does a single artificial neuron actually compute?",
                        options = listOf(
                            "Multiplies inputs by weights, adds them up with a bias, and passes a signal forward",
                            "Stores memories inside biological DNA",
                            "Searches Google for every question",
                            "Generates random colors on screen"
                        ),
                        correctIndex = 0,
                        explanation = "Every artificial neuron is a compact math function: weighted sum of inputs + bias + activation threshold!",
                        hint = "Inputs x Importance (Weights) + Bias -> Signal."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u4_c1_q2",
                        title = "Brain Myth Check",
                        statement = "True or False: Neural networks literally think with biological brain chemistry and human consciousness.",
                        isTrue = false,
                        explanation = "False! 'Neural' is a loose mathematical metaphor inspired by connected brain cells—inside, it's all matrix math.",
                        hint = "Inspiration doesn't mean identical biology."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c1_q3",
                        title = "Why One Neuron Isn't Enough",
                        question = "Why do real AI apps connect millions of neurons together instead of using just 1 neuron?",
                        options = listOf(
                            "One neuron can only draw a simple straight boundary, while networks of neurons model complex curves and shapes",
                            "One neuron gets lonely and stops working",
                            "More neurons simply make the app icon larger",
                            "Single neurons can't multiply numbers"
                        ),
                        correctIndex = 0,
                        explanation = "Combining many neurons lets the network build complex non-linear patterns like faces, speech, and language!",
                        hint = "Can one straight line separate a complex photo of a cat from a dog?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c1_q4",
                        title = "Activation Decision",
                        question = "Why do neurons use an 'activation' step after adding up weighted inputs?",
                        options = listOf(
                            "To decide how strongly to fire a signal forward, enabling complex non-linear patterns",
                            "To turn the phone screen off",
                            "To delete negative numbers from the battery",
                            "To convert text into audio"
                        ),
                        correctIndex = 0,
                        explanation = "Without non-linear activations, stacking 100 layers collapses into one giant straight line! Activations unlock real power.",
                        hint = "It acts like a dimmer/gate deciding whether a clue matters enough to pass on."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c1_q5",
                        title = "What Does 'Bias' Do?",
                        question = "Inside a neuron's formula `sum(weight * input) + bias`, why include a tunable 'bias' number?",
                        options = listOf(
                            "It shifts how easy or hard it is for that neuron to fire even when inputs are small",
                            "It adds unfair social prejudice intentionally",
                            "It locks weights to zero",
                            "It slows down training"
                        ),
                        correctIndex = 0,
                        explanation = "A math 'bias' is simply a baseline offset (like an intercept on a graph) tuning a neuron's firing threshold!",
                        hint = "Think of `y = mx + b`—that `+ b` shifts the threshold!"
                    )
                )
            ),
            Chapter(
                id = "u4_c2",
                unitId = "unit_4",
                number = 2,
                title = "Weights & Backpropagation",
                subtitle = "How networks tune millions of knobs",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c2_q1",
                        title = "What Are 'Weights'?",
                        question = "Why are connection numbers inside a neural network called 'weights'?",
                        options = listOf(
                            "They measure how much influence or importance each input clue carries",
                            "They measure how heavy the server hardware is in kilograms",
                            "They count how many users downloaded the app",
                            "They lock the network so it never changes"
                        ),
                        correctIndex = 0,
                        explanation = "Just like giving exam finals a bigger 'weight' than pop quizzes, network weights amplify important clues and quiet noisy ones.",
                        hint = "Think of volume knobs or grade weights."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c2_q2",
                        title = "Why Negative Weights Exist",
                        question = "In a 'Is it a Sunny Beach?' neuron, why might 'Heavy Rain = Yes' get a NEGATIVE weight?",
                        options = listOf(
                            "Because heavy rain pushes the model AWAY from predicting 'Sunny Beach'",
                            "Because rain breaks negative math",
                            "Because negative weights turn off the network",
                            "Because rain isn't an input"
                        ),
                        correctIndex = 0,
                        explanation = "Negative weights represent evidence AGAINST an outcome, balancing positive clues.",
                        hint = "Does rain make a sunny beach MORE or LESS likely?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c2_q3",
                        title = "What Is Backpropagation?",
                        question = "During training, why does 'backpropagation' send error signals BACKWARD from output to earlier layers?",
                        options = listOf(
                            "So every connection weight learns how much it contributed to the mistake and adjusts accordingly",
                            "To erase the training dataset after each guess",
                            "To reverse the text into mirror writing",
                            "To slow down the CPU"
                        ),
                        correctIndex = 0,
                        explanation = "Backpropagation assigns credit or blame backward through the layers so every weight nudges in the right direction!",
                        hint = "If a relay team drops the baton at the finish, feedback goes back to see who needs to adjust."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u4_c2_q4",
                        title = "Training Definition",
                        statement = "True or False: When people say an AI 'learned' a skill, it mainly means its millions of connection weights were tuned through training.",
                        isTrue = true,
                        explanation = "True! Knowledge in a neural network lives inside the tuned pattern of its connection weights.",
                        hint = "What actually changes inside a neural net between Hour 0 and Hour 10 of training?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c2_q5",
                        title = "Gradient Descent Analogy",
                        question = "Imagine standing blindfolded on a foggy mountain trying to reach the lowest valley ('minimum error'). What does Gradient Descent do?",
                        options = listOf(
                            "Feels the downhill slope under your feet and steps downward repeatedly",
                            "Jumps blindly off a cliff",
                            "Climbs higher up the mountain",
                            "Stands frozen in place forever"
                        ),
                        correctIndex = 0,
                        explanation = "Gradients tell the optimizer which direction points downhill on the error landscape!",
                        hint = "Downhill = lower prediction error!"
                    )
                )
            ),
            Chapter(
                id = "u4_c3",
                unitId = "unit_4",
                number = 3,
                title = "Deep Learning Layers",
                subtitle = "Why 'deep' unlocks complex vision & speech",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c3_q1",
                        title = "Why Is It Called 'Deep' Learning?",
                        question = "What makes 'Deep Learning' different from a basic shallow neural network?",
                        options = listOf(
                            "It stacks many hidden layers so features build from simple edges up to complex concepts",
                            "It only runs underwater or underground",
                            "It thinks deep philosophical thoughts about life",
                            "It uses deeper shades of blue on screen"
                        ),
                        correctIndex = 0,
                        explanation = "'Deep' simply refers to the depth of stacked hidden layers between input and output!",
                        hint = "Think of architectural depth: Input -> many Hidden layers -> Output."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c3_q2",
                        title = "Layer-by-Layer Vision",
                        question = "In a deep image network spotting a bicycle, what do the VERY FIRST hidden layers usually detect?",
                        options = listOf(
                            "Simple low-level edges, corners, and light/dark contrasts",
                            "The bicycle's brand name and price",
                            "Full bicycles immediately on pixel #1",
                            "Weather forecasts"
                        ),
                        correctIndex = 0,
                        explanation = "Early layers find edges; middle layers combine edges into circles/spokes; deep layers combine parts into 'Bicycle'!",
                        hint = "Start with the simplest building blocks of a drawing."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c3_q3",
                        title = "Why Deep Learning Needs GPUs",
                        question = "Why do deep neural networks require powerful GPUs and lots of training time?",
                        options = listOf(
                            "Tuning millions or billions of weights across huge datasets takes massive parallel math",
                            "GPUs help the computer read handwritten ink",
                            "Because CPUs cannot do addition",
                            "Because deep nets only run on gaming monitors"
                        ),
                        correctIndex = 0,
                        explanation = "GPUs perform thousands of matrix multiplications simultaneously—perfect for updating millions of neural weights.",
                        hint = "Think of doing millions of weighted multiplications all at once."
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u4_c3_q4",
                        title = "Spot the Layer Error",
                        scenario = "Tap the FALSE statement about Deep Learning:",
                        clues = listOf(
                            "Early layers detect simple patterns like lines and textures.",
                            "Deeper layers combine simpler patterns into whole concepts.",
                            "Hidden layers sit between the input layer and the output layer.",
                            "Because it's called Deep Learning, the AI understands human consciousness and emotions."
                        ),
                        errorIndex = 3,
                        explanation = "'Deep' means many mathematical layers—not deep emotional awareness!",
                        hint = "Beware the word 'deep' being confused with human feelings."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u4_c3_q5",
                        title = "Parameters Scale",
                        statement = "True or False: Each tunable weight and bias inside a neural network is called a 'parameter'.",
                        isTrue = true,
                        explanation = "True! When you hear '7 billion parameters', that's 7 billion learned numbers storing the model's skills.",
                        hint = "Weights + Biases = Parameters!"
                    )
                )
            ),
            Chapter(
                id = "u4_c4",
                unitId = "unit_4",
                number = 4,
                title = "Checkpoint: Learning Rate & Training Dynamics",
                subtitle = "Why step size makes or breaks training",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c4_q1",
                        title = "Learning Rate Too High",
                        question = "When tuning weights downhill, what happens if your 'learning rate' step size is WAY too huge?",
                        options = listOf(
                            "You overshoot right past the lowest valley and bounce wildly—error explodes instead of shrinking!",
                            "The model immediately reaches 100%",
                            "The monitor turns off",
                            "It turns supervised learning into unsupervised"
                        ),
                        correctIndex = 0,
                        explanation = "Tiny steps converge too slowly; giant steps leap right over the minimum! Picking a balanced learning rate is vital.",
                        hint = "Imagine trying to step into a tiny ditch using 50-meter leaps!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c4_q2",
                        title = "What Is One 'Epoch'?",
                        question = "When engineers say 'we trained the network for 20 epochs', what is 1 epoch?",
                        options = listOf(
                            "One complete pass through every single example in the training dataset",
                            "One single pixel inside a photo",
                            "One hundred years of computing",
                            "One test question"
                        ),
                        correctIndex = 0,
                        explanation = "1 epoch = 1 full study sweep through the training deck; multiple epochs refine patterns steadily.",
                        hint = "Think of reading through your whole flashcard deck once."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u4_c4_q3",
                        title = "Batch Updates Check",
                        statement = "True or False: Networks usually train in small 'mini-batches' (like 32 examples at a time) instead of loading 10 million rows all at once into RAM.",
                        isTrue = true,
                        explanation = "True! Mini-batches balance GPU memory efficiency with smooth, fast gradient updates.",
                        hint = "32 or 64 cards at a time fits neatly in GPU memory!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c4_q4",
                        title = "What Does Dropout Do?",
                        question = "Why does 'Dropout' randomly silence a small fraction of neurons during each training step?",
                        options = listOf(
                            "So no small clique of neurons memorizes shortcuts—the whole network learns sturdier backup patterns",
                            "To break the model permanently",
                            "To save electricity during finals",
                            "To delete test answers"
                        ),
                        correctIndex = 0,
                        explanation = "Like benching random players in basketball practice, Dropout forces every neuron to build resilient, redundant skills!",
                        hint = "Prevent co-dependent memorization!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c4_q5",
                        title = "Transfer Learning Superpower",
                        question = "Instead of training an image model from scratch for 3 weeks, why do teams start from a pre-trained open model and fine-tune it?",
                        options = listOf(
                            "Early layers already know edges, curves, and textures—so fine-tuning adapts fast using way less data",
                            "Because pre-trained models have zero weights",
                            "Because training from scratch is illegal",
                            "Because fine-tuning deletes all layers"
                        ),
                        correctIndex = 0,
                        explanation = "Transfer Learning reuses rich visual/language knowledge so small teams build accurate custom models in hours!",
                        hint = "Don't reinvent edge detection every single time!"
                    )
                )
            ),
            Chapter(
                id = "u4_c5",
                unitId = "unit_4",
                number = 5,
                title = "CNNs & Visual Filters",
                subtitle = "How neural nets scan images efficiently",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c5_q1",
                        title = "Why Sliding Filters (CNNs)?",
                        question = "Why do Convolutional Neural Networks (CNNs) slide tiny shared filter patches across an image instead of wiring every pixel independently?",
                        options = listOf(
                            "A learned 'cat-ear' or 'edge' filter works whether the cat sits on the left, middle, or right of the frame",
                            "To delete borders of photos",
                            "Because pixels only exist in corners",
                            "To turn color photos black-and-white only"
                        ),
                        correctIndex = 0,
                        explanation = "Weight-sharing filters give CNNs translation invariance AND massively shrink parameter count compared to flat wiring!",
                        hint = "Same small magnifying glass sliding across the whole picture!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c5_q2",
                        title = "What Does Pooling Do?",
                        question = "Between CNN layers, what is the purpose of 'downsampling / pooling' feature maps?",
                        options = listOf(
                            "Shrinks spatial grid size to summarize key features while reducing computation and noise",
                            "Puts water cooling on servers",
                            "Stretches images to 10x width",
                            "Deletes color channels"
                        ),
                        correctIndex = 0,
                        explanation = "Pooling keeps the strongest local pattern signals while condensing grids so deeper layers see wider context.",
                        hint = "Zooming out slightly to see bigger parts!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u4_c5_q3",
                        title = "Filter Sharing Check",
                        statement = "True or False: In a CNN, one edge-detector filter scans across every location of the image using the same learned weights.",
                        isTrue = true,
                        explanation = "True! Sharing weights across space is what makes convolutional layers both fast and smart.",
                        hint = "An edge on the left follows the same pixel physics as an edge on the right."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c5_q4",
                        title = "Why Shallow Nets Failed Vision",
                        question = "Why couldn't 1980s flat single-layer networks recognize a 1080p street photo reliably?",
                        options = listOf(
                            "Millions of raw pixels overwhelmed flat connections with zero spatial hierarchy or shift tolerance",
                            "1980s streets had no cars",
                            "Cameras didn't record color",
                            "Flat nets couldn't add two numbers"
                        ),
                        correctIndex = 0,
                        explanation = "CNNs unlocked modern vision by respecting 2D local pixel neighborhoods and building hierarchical parts!",
                        hint = "Nearby pixels form edges; flat tables lose 2D neighborhood structure."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c5_q5",
                        title = "Feature Map Intuition",
                        question = "After a vertical-edge filter slides across a photo of a fence, where does the resulting feature map light up brightest?",
                        options = listOf(
                            "Along every vertical fence post where brightness shifts sharply left-to-right",
                            "Only on the solid blue sky",
                            "Nowhere—filters erase lines",
                            "Only at the exact center pixel"
                        ),
                        correctIndex = 0,
                        explanation = "Each learned filter acts like a specialized detector lighting up wherever its pattern appears!",
                        hint = "Vertical-edge detector + vertical fence posts = strong signal!"
                    )
                )
            ),
            Chapter(
                id = "u4_c6",
                unitId = "unit_4",
                number = 6,
                title = "Sequences & Self-Attention",
                subtitle = "How Transformers link words across long text",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c6_q1",
                        title = "Why Order Matters in Text",
                        question = "'The dog chased the cat' vs 'The cat chased the dog' use the exact same words! Why must language networks track order and relationships?",
                        options = listOf(
                            "Word order and grammatical roles completely flip who did what to whom",
                            "Because 'cat' is longer than 'dog'",
                            "Because computers read right-to-left only",
                            "Because punctuation uses more bytes"
                        ),
                        correctIndex = 0,
                        explanation = "Positional encodings plus Attention let modern language models understand roles, grammar, and meaning across word order.",
                        hint = "Same words, opposite story!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c6_q2",
                        title = "What Does Self-Attention Do?",
                        question = "In 'The trophy didn't fit in the suitcase because IT was too big', how does Transformer Self-Attention resolve 'IT'?",
                        options = listOf(
                            "It calculates high relevance links connecting 'IT' strongly back to 'trophy' using context words like 'big'",
                            "It skips pronouns completely",
                            "It translates 'IT' into binary emojis",
                            "It always picks the closest noun blindly"
                        ),
                        correctIndex = 0,
                        explanation = "Self-Attention lets every token attend directly to all other relevant tokens in context—resolving subtle references!",
                        hint = "Trophy vs suitcase: 'big' points 'it' to trophy; 'small' would point to suitcase!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u4_c6_q3",
                        title = "Parallel Speed Breakthrough",
                        statement = "True or False: Unlike older step-by-step RNNs that read one word at a time, Transformers process all words in a prompt in parallel using Attention.",
                        isTrue = true,
                        explanation = "True! Parallel Attention let AI labs train on internet-scale text orders of magnitude faster—birthing modern LLMs!",
                        hint = "Parallel GPU matrix math + Attention = Transformer revolution!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c6_q4",
                        title = "Why Positional Encoding Exists",
                        question = "If Self-Attention looks at all words in parallel simultaneously, how does a Transformer still know which word came 1st vs 10th?",
                        options = listOf(
                            "Each token receives a 'positional encoding' stamp marking its exact spot in sequence",
                            "It sorts words alphabetically",
                            "It deletes every odd word",
                            "It asks the user for line numbers"
                        ),
                        correctIndex = 0,
                        explanation = "Without positional tags, parallel attention would treat a sentence like a jumbled bag of words!",
                        hint = "Seat numbers for tokens!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c6_q5",
                        title = "Multi-Head Attention",
                        question = "Why do Transformers use multiple 'Attention Heads' inside each layer?",
                        options = listOf(
                            "So different heads can track grammar, pronouns, facts, and tone simultaneously",
                            "So the mascot grows extra heads",
                            "To multiply output length by 8",
                            "To block foreign languages"
                        ),
                        correctIndex = 0,
                        explanation = "Multi-head attention acts like several spotlights reading the sentence from complementary angles at once.",
                        hint = "One spotlight tracks subject-verb; another tracks pronouns!"
                    )
                )
            ),
            Chapter(
                id = "u4_c7",
                unitId = "unit_4",
                number = 7,
                title = "Activation Functions & Scale",
                subtitle = "Why tiny math curves enable giant networks",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c7_q1",
                        title = "Why ReLU Became Famous",
                        question = "ReLU is a super simple rule: `if x > 0 keep x, else 0`. Why did this tiny hinge transform deep learning?",
                        options = listOf(
                            "It kept error gradients flowing cleanly through dozens of stacked layers without vanishing away",
                            "It replaced all datasets automatically",
                            "It rounded everything to 100",
                            "It hid negative numbers from users"
                        ),
                        correctIndex = 0,
                        explanation = "Older curves squashed signals nearly flat in deep stacks ('vanishing gradients'); ReLU let deep networks train cleanly and fast!",
                        hint = "Keep error signals alive through deep stacks!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c7_q2",
                        title = "Scaling Laws Discovery",
                        question = "What did AI researchers discover about scaling model parameters, clean training tokens, and compute together?",
                        options = listOf(
                            "Smooth, predictable improvements emerge—and brand-new reasoning skills appear when all three scale in balance",
                            "Only model size matters even with 10 words of data",
                            "Bigger models always underfit",
                            "Compute makes datasets disappear"
                        ),
                        correctIndex = 0,
                        explanation = "Chinchilla scaling laws showed parameters and training data must grow together—giant models undertrained on tiny text underperform!",
                        hint = "Model size + Data volume + Compute must scale in harmony!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u4_c7_q3",
                        title = "Softmax Probability Check",
                        statement = "True or False: The final 'Softmax' layer in a classifier converts raw neuron scores into neat probabilities that add up to 100%.",
                        isTrue = true,
                        explanation = "True! Softmax turns messy raw logits into clean confidence percentages across all candidate answers.",
                        hint = "0.80 Cat + 0.15 Dog + 0.05 Fox = 1.00!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c7_q4",
                        title = "Why Skip Connections Help",
                        question = "In super-deep 100-layer ResNets, why add 'skip connections' jumping over layers?",
                        options = listOf(
                            "They create express highways so gradients and base features pass smoothly without fading in deep stacks",
                            "They skip grading the test set",
                            "They delete hidden layers permanently",
                            "They make the app skip loading screens"
                        ),
                        correctIndex = 0,
                        explanation = "Residual skip connections (`output = F(x) + x`) let models grow to hundreds of layers reliably!",
                        hint = "Express lanes through heavy layer traffic!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u4_c7_q5",
                        title = "Spot the Scaling Mistake",
                        scenario = "A team plans to train a massive neural network. Tap the flawed assumption:",
                        clues = listOf(
                            "Use ReLU/GELU activations and skip connections for clean gradient flow.",
                            "Balance model parameter count with enough high-quality training data.",
                            "Monitor validation loss carefully across epochs.",
                            "Leave out non-linear activations altogether so 50 stacked layers stay purely linear."
                        ),
                        errorIndex = 3,
                        explanation = "50 linear layers mathematically collapse into a single straight-line matrix—non-linear activations are mandatory!",
                        hint = "Linear x Linear = still Linear!"
                    )
                )
            ),
            Chapter(
                id = "u4_c8",
                unitId = "unit_4",
                number = 8,
                title = "Unit 4 Trial: Synapse Core",
                subtitle = "Master neural signals, weights & deep architectures",
                stardustReward = 45,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c8_q1",
                        title = "Dead Weight Check",
                        question = "If a feature input gets multiplied by a weight of 0.0, what happens to that clue?",
                        options = listOf(
                            "It gets completely ignored—its contribution to the neuron becomes zero",
                            "It doubles in strength",
                            "It crashes the whole network",
                            "It turns into a negative prediction"
                        ),
                        correctIndex = 0,
                        explanation = "Any input multiplied by 0 equals 0—zero weight means the network learned that clue isn't useful here.",
                        hint = "Anything x 0 = ?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c8_q2",
                        title = "Why Too Many Layers Can Struggle",
                        question = "Why might a huge deep network perform WORSE than a smaller model when you only have 50 training photos?",
                        options = listOf(
                            "Millions of weights easily memorize those 50 photos instead of learning general rules (overfitting)",
                            "Smaller models always run slower",
                            "50 photos won't fit in RAM",
                            "Deep networks only accept 1,000+ pixel widths"
                        ),
                        correctIndex = 0,
                        explanation = "Big deep models are hungry for data—with tiny datasets, huge parameter counts overfit rapidly!",
                        hint = "Too much memory capacity + too few examples = memorization!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u4_c8_q3",
                        title = "Hidden Layer Purpose",
                        statement = "True or False: 'Hidden layers' are called hidden simply because they sit between inputs and outputs—not because they are illegal or secret.",
                        isTrue = true,
                        explanation = "True! We see the raw input and final output directly, while intermediate feature layers operate inside.",
                        hint = "Input -> [Hidden] -> Output."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c8_q4",
                        title = "Matching Architecture to Job",
                        question = "You need an AI to connect pronoun meanings across a 2,000-word essay. Which mechanism was built specifically for long-range word relationships?",
                        options = listOf(
                            "Transformer Self-Attention with Positional Encodings",
                            "A single linear thermostat rule",
                            "A 3x3 edge-only filter without sequences",
                            "Zero-weight dropout"
                        ),
                        correctIndex = 0,
                        explanation = "Self-Attention directly relates distant words in parallel, powering modern language models!",
                        hint = "Look for Attention + Sequence positions."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u4_c8_q5",
                        title = "Unit 4 Mastery",
                        question = "Which summary best captures Unit 4: Inside the Neural Network?",
                        options = listOf(
                            "Stacked layers of math neurons tune weights via backprop and gradient descent—using CNNs for images and Attention for sequences",
                            "Living brain cells inside silicon chips feel emotions",
                            "Weights stay random forever after creation",
                            "Only 1 linear layer is ever needed for any task"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 4 conquered! Next stop: Unit 5 — The Generative Universe!",
                        hint = "Layers + backprop + CNNs + Attention!"
                    )
                )
            )
        )
    )
)

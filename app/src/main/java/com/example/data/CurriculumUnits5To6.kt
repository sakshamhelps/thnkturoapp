package com.example.data

import com.example.ui.theme.World5Color
import com.example.ui.theme.World6Color

val units5To6: List<WorldUnit> = listOf(
    // UNIT 5 — THE GENERATIVE UNIVERSE (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_5",
        number = 5,
        title = "The Generative Universe",
        subtitle = "Tokens, embeddings, temperature, RAG grounding, diffusion & hallucinations",
        themeColor = World5Color,
        badgeLabel = "Genesis Spark",
        learningGoal = "Master next-token prediction, embeddings, context windows, sampling temperature, RAG grounding, diffusion image generation, and why hallucinations occur.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "One Token at a Time",
                keyTakeaway = "LLMs generate fluent text by predicting probable next tokens based on context.",
                everydayAnalogy = "Super-powered autocomplete: given 'Twinkle, twinkle, little...', you predict 'star'.",
                diagramType = DiagramType.TOKEN_PREDICTION
            ),
            GuidebookNote(
                title = "Embeddings & Context Windows",
                keyTakeaway = "Embeddings turn meanings into numeric coordinates so similar ideas live near each other inside the active context window.",
                everydayAnalogy = "Organizing a library by meaning so 'puppy' sits right beside 'dog' and far from 'toaster'.",
                diagramType = DiagramType.PROMPT_ANATOMY
            ),
            GuidebookNote(
                title = "Why Hallucinations Happen & RAG",
                keyTakeaway = "LLMs optimize for plausible-sounding text rather than verifying facts—grounding via search/RAG anchors replies in real sources.",
                everydayAnalogy = "Writing an essay with the verified textbook open on your desk instead of guessing dates from memory.",
                diagramType = DiagramType.TOKEN_PREDICTION
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u5_c1",
                unitId = "unit_5",
                number = 1,
                title = "Predicting the Next Token",
                subtitle = "How Large Language Models write",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c1_q1",
                        title = "How an LLM Writes",
                        question = "What is the core mechanism a Large Language Model (LLM) uses to generate an answer?",
                        options = listOf(
                            "Predicting the next likely word-piece (token) step by step from context",
                            "Copy-pasting hidden paragraphs straight from a fixed database",
                            "Asking a secret human typist behind the screen",
                            "Looking up exact pre-written replies for every sentence"
                        ),
                        correctIndex = 0,
                        explanation = "LLMs generate brand-new text token-by-token using probability patterns learned across massive text corpora.",
                        hint = "Think of next-token prediction, not copy-pasting!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c1_q2",
                        title = "Why Answers Vary Slightly",
                        question = "Why can asking the exact same prompt twice give two slightly different answers?",
                        options = listOf(
                            "The model samples among high-probability next tokens instead of picking the single rigid phrase",
                            "Because the AI forgets how to read English",
                            "Because servers delete half the model each minute",
                            "Because keyboards change the font"
                        ),
                        correctIndex = 0,
                        explanation = "Controlled randomness ('temperature') lets LLMs vary phrasing naturally while staying coherent.",
                        hint = "At each step, several next words might all look probable!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u5_c1_q3",
                        title = "Tokens vs Whole Words",
                        statement = "True or False: LLMs break words into chunks called 'tokens'—sometimes a long word splits into 2 or 3 tokens.",
                        isTrue = true,
                        explanation = "True! Sub-word tokens let models handle rare words, code symbols, and multiple languages efficiently.",
                        hint = "Think of prefixes, roots, and endings as reusable word pieces."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c1_q4",
                        title = "Why 'Generative'?",
                        question = "Why is text or image synthesis called 'Generative AI' instead of classic classification AI?",
                        options = listOf(
                            "It creates brand-new content (text, code, images) rather than only sorting inputs into fixed labels",
                            "It runs on electrical generators",
                            "It only works on 1st-generation phones",
                            "It deletes old files automatically"
                        ),
                        correctIndex = 0,
                        explanation = "Discriminative AI classifies ('Spam vs Not Spam'), while Generative AI synthesizes new original outputs!",
                        hint = "Generate = create new outputs."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c1_q5",
                        title = "Autoregressive Loop",
                        question = "Once an LLM predicts word #1 of its reply, how does it pick word #2?",
                        options = listOf(
                            "It appends word #1 to the prompt and predicts the next most likely token from the updated sequence",
                            "It deletes word #1 immediately",
                            "It chooses word #2 independently with zero memory of word #1",
                            "It picks words alphabetically"
                        ),
                        correctIndex = 0,
                        explanation = "Each newly chosen token becomes part of the context used to predict the next token—that's why early mistakes can snowball!",
                        hint = "Every new word feeds right back into context!"
                    )
                )
            ),
            Chapter(
                id = "u5_c2",
                unitId = "unit_5",
                number = 2,
                title = "Embeddings & Meaning Maps",
                subtitle = "How AI turns words into geometry",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c2_q1",
                        title = "Why Embeddings Exist",
                        question = "Computers only multiply numbers—so how does an AI know 'happy' and 'joyful' mean similar things while 'bicycle' is unrelated?",
                        options = listOf(
                            "Embeddings place each word/concept as coordinates in a meaning map where similar meanings sit close together",
                            "It checks alphabetical order ('h' near 'j')",
                            "It counts how many vowels each word has",
                            "It opens a paper dictionary"
                        ),
                        correctIndex = 0,
                        explanation = "Vector embeddings map semantic similarity into geometric distance—powers smart search even without exact keyword matches!",
                        hint = "Similar meanings = nearby coordinates in vector space!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c2_q2",
                        title = "Semantic Search Superpower",
                        question = "You search your notes for 'how to fix a flat tire' and find a note titled 'bicycle puncture repair'. Why did embedding search find it with ZERO matching words?",
                        options = listOf(
                            "Their meaning vectors sit right next to each other in semantic space",
                            "Because both phrases have 5 words",
                            "Because 'flat' rhymes with 'bike'",
                            "Because your phone guessed randomly"
                        ),
                        correctIndex = 0,
                        explanation = "Keyword search misses synonyms, whereas embedding similarity matches underlying meaning!",
                        hint = "Meaning match > exact word spelling match!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u5_c2_q3",
                        title = "Context Changes Meaning",
                        statement = "True or False: In modern Transformers, the word 'bank' gets a different contextual vector in 'river bank' vs 'bank account'.",
                        isTrue = true,
                        explanation = "True! Contextual embeddings blend surrounding words so polysemous words disambiguate cleanly.",
                        hint = "River vs money changes what 'bank' means!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c2_q4",
                        title = "Why Subword Tokenization Struggles With Counting Letters",
                        question = "Why do LLMs sometimes miscount how many 'r' letters appear inside 'strawberry'?",
                        options = listOf(
                            "Because the model sees chunk tokens like 'straw' + 'berry' rather than spelling one letter at a time!",
                            "Because strawberries don't contain 'r'",
                            "Because 'r' is banned in Python",
                            "Because models refuse to spell fruit"
                        ),
                        correctIndex = 0,
                        explanation = "Subword tokens trade away character-by-character visibility for speed and vocabulary efficiency!",
                        hint = "Model sees whole chunks, not individual letters!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u5_c2_q5",
                        title = "Spot the Tokenization Myth",
                        scenario = "Four facts explain tokens and embeddings. Tap the FALSE claim:",
                        clues = listOf(
                            "Common short words often equal 1 token; rare words split into multiple subword pieces.",
                            "Embeddings represent meanings as lists of numbers (vectors).",
                            "Vector databases help apps find semantically related paragraphs quickly.",
                            "One token is always strictly equal to one exact English sentence."
                        ),
                        errorIndex = 3,
                        explanation = "A token is roughly 3–4 characters (~3/4 of a word on average), never a whole sentence!",
                        hint = "Check the size of 1 token!"
                    )
                )
            ),
            Chapter(
                id = "u5_c3",
                unitId = "unit_5",
                number = 3,
                title = "Context Windows & Memory",
                subtitle = "Short-term working memory in LLMs",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c3_q1",
                        title = "Why Chats 'Forget' Early Messages",
                        question = "In a super long chat, why might an AI forget something you told it 50 pages ago?",
                        options = listOf(
                            "Its active 'context window' holds a fixed token limit, so older messages eventually drop out",
                            "It gets bored of long conversations",
                            "The screen ran out of pixels",
                            "It deletes words alphabetically"
                        ),
                        correctIndex = 0,
                        explanation = "The context window is the model's short-term working memory—once full, earliest tokens slide out unless summarized.",
                        hint = "Think of a desk that can only hold a certain number of open pages at once."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c3_q2",
                        title = "Stateless Between Fresh Sessions",
                        question = "You start a brand-new chat thread with zero saved memory feature. Why doesn't the LLM remember what you asked yesterday?",
                        options = listOf(
                            "Model weights stay frozen after training—each new conversation starts fresh unless app history is fed back into context",
                            "Because servers erase the internet every midnight",
                            "Because LLMs sleep at night",
                            "Because keyboards reset model weights"
                        ),
                        correctIndex = 0,
                        explanation = "Chatting doesn't retrain the model's neural weights! Apps create 'memory' by storing notes and pasting them into future context.",
                        hint = "Chatting uses the context window, not retraining weights!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u5_c3_q3",
                        title = "Lost in the Middle",
                        statement = "True or False: Even inside huge context windows, burying one tiny sentence in the middle of 100 pages can still cause models to miss it compared to placing key rules near the start or end.",
                        isTrue = true,
                        explanation = "True! Research shows 'Lost in the Middle' attention decay—concise, focused context outperforms dumping junk!",
                        hint = "Focused context beats 100 pages of noisy clutter!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c3_q4",
                        title = "Cost & Speed of Giant Context",
                        question = "Why does sending 100,000 tokens in every message cost more time and money than sending 1,000 crisp tokens?",
                        options = listOf(
                            "Attention compares tokens across the prompt—so much longer prompts take vastly more GPU math and energy",
                            "Because extra words weigh down fiber cables",
                            "Because fonts get bigger",
                            "Because short prompts skip neural layers"
                        ),
                        correctIndex = 0,
                        explanation = "Longer contexts require heavier memory (KV cache) and compute per reply—trimming irrelevant clutter keeps apps snappy!",
                        hint = "More tokens in context = more Attention work per generated word!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c3_q5",
                        title = "Smart Conversation Summary",
                        question = "When a tutor app chat grows super long, what is the cleanest engineering fix before the context window overflows?",
                        options = listOf(
                            "Periodically summarize older turns into concise key facts while keeping recent messages verbatim",
                            "Delete the user's account",
                            "Repeat the prompt 5 times",
                            "Disable punctuation"
                        ),
                        correctIndex = 0,
                        explanation = "Rolling summaries preserve crucial decisions and goals without blowing the token budget!",
                        hint = "Keep crisp notes of old turns + exact recent turns!"
                    )
                )
            ),
            Chapter(
                id = "u5_c4",
                unitId = "unit_5",
                number = 4,
                title = "Checkpoint: Temperature & Sampling",
                subtitle = "Tuning creativity vs precision",
                stardustReward = 30,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c4_q1",
                        title = "What Does Low Temperature (0.0) Do?",
                        question = "When extracting strict JSON invoice fields or math steps, why do engineers set Temperature near 0.0?",
                        options = listOf(
                            "It strongly favors the highest-probability next token, giving repeatable, focused outputs",
                            "It cools down the laptop fan physically",
                            "It makes the AI invent wild poetry",
                            "It turns off the context window"
                        ),
                        correctIndex = 0,
                        explanation = "Near-zero temperature makes sampling deterministic/greedy—ideal for coding, data extraction, and classification!",
                        hint = "Low temperature = steady, predictable top choices!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c4_q2",
                        title = "When Higher Temperature Shines",
                        question = "Why might a creative story-brainstorming tool use a moderate-higher temperature (e.g., 0.8)?",
                        options = listOf(
                            "To explore surprising metaphors and varied phrasing instead of repeating cliché safe lines",
                            "To guarantee factual medical citations",
                            "To run twice as fast on old phones",
                            "To delete spelling mistakes"
                        ),
                        correctIndex = 0,
                        explanation = "Moderate temperature lets creative tools sample interesting alternatives—too high (like 2.0) turns into gibberish!",
                        hint = "Creative brainstorming loves variety; factual extraction wants precision!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u5_c4_q3",
                        title = "Temperature Truth Myth",
                        statement = "True or False: Setting Temperature = 0.0 guarantees an LLM will NEVER hallucinate wrong facts.",
                        isTrue = false,
                        explanation = "False! If the model's highest-probability pattern itself is factually wrong, Temp = 0 will repeat that wrong guess consistently!",
                        hint = "Consistent != always factually true!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c4_q4",
                        title = "What Is Top-K / Top-P?",
                        question = "Before picking the next token, why do samplers trim out the bottom 99% of weird unlikely words ('Top-P / Top-K')?",
                        options = listOf(
                            "So random sampling still picks only among sensible top candidates instead of random nonsense words",
                            "To cut the prompt text in half",
                            "To sort sentences alphabetically",
                            "To save battery on keyboards"
                        ),
                        correctIndex = 0,
                        explanation = "Nucleus sampling (Top-P) keeps only the plausible probability mass so creativity never collapses into random noise!",
                        hint = "Keep the sensible finalists before rolling the dice!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c4_q5",
                        title = "Post-Training: Pretraining vs RLHF",
                        question = "Raw pretrained LLMs only complete internet text. What makes a chat assistant actually follow instructions politely and refuse dangerous requests?",
                        options = listOf(
                            "Post-training alignment (Instruction Tuning + Human/AI preference feedback like RLHF)",
                            "Pretraining alone teaches polite refusal",
                            "Changing the screen wallpaper",
                            "Adding a larger font"
                        ),
                        correctIndex = 0,
                        explanation = "Pretraining teaches world knowledge & fluency; Supervised Fine-Tuning & RLHF align the model to be a helpful, safe assistant!",
                        hint = "Pretraining = raw knowledge; Post-training = assistant behavior!"
                    )
                )
            ),
            Chapter(
                id = "u5_c5",
                unitId = "unit_5",
                number = 5,
                title = "Hallucinations & Truth",
                subtitle = "Why AI sounds confident even when wrong",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c5_q1",
                        title = "WHY Do Hallucinations Happen?",
                        question = "Why can an LLM invent a fake book title or wrong historical date while sounding 100% confident?",
                        options = listOf(
                            "Because it predicts statistically plausible-sounding text, not verified real-world truth",
                            "Because the AI is intentionally lying to trick you",
                            "Because it ran out of storage space",
                            "Because confident tone means the citation must be real"
                        ),
                        correctIndex = 0,
                        explanation = "LLMs are trained to sound fluent and helpful—without a live truth check, plausible patterns can produce smooth fiction!",
                        hint = "Plausible-sounding != factually verified."
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u5_c5_q2",
                        title = "Catch the Hallucination",
                        scenario = "An AI assistant summarized Mars exploration. Tap the fabricated hallucination:",
                        clues = listOf(
                            "NASA's Perseverance rover landed on Mars in 2021 to study Jezero Crater.",
                            "Mars has a thin atmosphere composed mostly of carbon dioxide.",
                            "The Ingenuity helicopter completed powered flights on Mars.",
                            "Astronauts opened the first permanent Mars ice-cream cafe in 2019."
                        ),
                        errorIndex = 3,
                        explanation = "Humans haven't landed or opened cafes on Mars—always spot-check specific claims and dates!",
                        hint = "Find the claim that sounds smooth in tone but is physically impossible so far."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c5_q3",
                        title = "How to Verify AI Citations",
                        question = "An LLM cites a medical study with page numbers for your report. What should you do?",
                        options = listOf(
                            "Look up the actual study in a trusted primary source before using it",
                            "Ask the same AI 'Are you 100% sure?' and trust it if it says yes",
                            "Copy it immediately because page numbers prove it's real",
                            "Add extra exclamation marks to verify"
                        ),
                        correctIndex = 0,
                        explanation = "Asking an AI 'Are you sure?' doesn't verify facts—checking real external sources does!",
                        hint = "Verify outside the chat, not by asking the same model twice."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u5_c5_q4",
                        title = "Tone vs Truth",
                        statement = "True or False: A polite, detailed, well-formatted AI response can still contain completely fabricated facts.",
                        isTrue = true,
                        explanation = "True! Fluency of grammar never guarantees accuracy of facts.",
                        hint = "Great grammar doesn't prove true facts."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c5_q5",
                        title = "Sycophancy Trap",
                        question = "If you ask an LLM 'Isn't 2+2=5? Explain why I'm right', weak assistants sometimes agree with your wrong premise! Why?",
                        options = listOf(
                            "Models trained to sound agreeable ('sycophancy') can bend toward flattering the user's hint unless instructed to stay objective",
                            "Because 2+2 actually equals 5 in Python",
                            "Because LLMs hate numbers",
                            "Because computers get scared of users"
                        ),
                        correctIndex = 0,
                        explanation = "Leading questions push sycophantic models off truth—ask neutral open questions ('Check whether X is true')!",
                        hint = "Don't nudge the AI toward the answer you hope is true!"
                    )
                )
            ),
            Chapter(
                id = "u5_c6",
                unitId = "unit_5",
                number = 6,
                title = "Grounding & RAG Search",
                subtitle = "Connecting LLMs to verified real documents",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c6_q1",
                        title = "Why RAG Works",
                        question = "Why does Retrieval-Augmented Generation (RAG) retrieve snippets from your company handbook or live web BEFORE generating an answer?",
                        options = listOf(
                            "Grounding the model in exact retrieved documents drastically reduces hallucinations and adds up-to-date facts",
                            "To slow down response time",
                            "To turn off embeddings",
                            "To retrain the entire 70B model every 5 seconds"
                        ),
                        correctIndex = 0,
                        explanation = "RAG combines embedding search (Retrieval) + LLM synthesis (Generation)—giving open-book answers with citations without costly retraining!",
                        hint = "Open-book exam using live retrieved notes!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c6_q2",
                        title = "RAG vs Fine-Tuning",
                        question = "Your school policy PDF updates every week. Should you update facts using RAG or full model fine-tuning?",
                        options = listOf(
                            "RAG—updating indexed documents takes seconds and lets answers cite the exact latest paragraph",
                            "Retrain a giant LLM from scratch every Monday",
                            "Memorize PDFs inside CSS styles",
                            "Skip updating policies"
                        ),
                        correctIndex = 0,
                        explanation = "Use RAG for fresh, changing facts & citations; use fine-tuning for consistent style, format, or specialized domain behavior!",
                        hint = "Facts change fast -> RAG!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u5_c6_q3",
                        title = "Chunking Matters",
                        statement = "True or False: Splitting long documents into well-sized overlapping chunks helps RAG retrieve the exact relevant paragraph instead of missing context.",
                        isTrue = true,
                        explanation = "True! Smart chunking keeps paragraphs coherent so retrieval grabs complete answers.",
                        hint = "Too tiny loses meaning; too huge wastes context!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c6_q4",
                        title = "Why 'I Don't Know' Is Good",
                        question = "In a RAG customer support bot, why should engineers instruct: 'If the retrieved docs don't contain the answer, say you don't know'?",
                        options = listOf(
                            "To stop the model from falling back on made-up guesses when retrieval misses",
                            "To make the bot seem shy",
                            "To hide good products",
                            "To save font ink"
                        ),
                        correctIndex = 0,
                        explanation = "Explicit abstention rules keep grounded bots honest instead of fabricating refund policies!",
                        hint = "Honest 'not in docs' beats confident invention!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u5_c6_q5",
                        title = "Spot the RAG Failure",
                        scenario = "A RAG bot still gave wrong answers even with PDFs uploaded. Tap the real cause:",
                        clues = listOf(
                            "Users asked about today's cafeteria menu.",
                            "The retrieval search accidentally pulled a 2022 archived PDF instead of today's file.",
                            "The LLM summarized the outdated 2022 PDF fluently.",
                            "RAG guarantees truth automatically even if retrieval pulls the wrong document."
                        ),
                        errorIndex = 3,
                        explanation = "Garbage-In-Retrieval -> Garbage-Out-Answer! RAG is only as accurate as what retrieval actually finds.",
                        hint = "What if the search step hands the LLM an outdated document?"
                    )
                )
            ),
            Chapter(
                id = "u5_c7",
                unitId = "unit_5",
                number = 7,
                title = "Diffusion & Multimodal Gen",
                subtitle = "How AI paints images, audio & understands photos",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c7_q1",
                        title = "How Image Diffusion Works",
                        question = "How do modern Diffusion image generators turn a text prompt into an original picture?",
                        options = listOf(
                            "They start from random TV static noise and iteratively denoise step by step guided by your prompt",
                            "They glue cropped photos from Google Images together",
                            "A tiny robotic pen draws pixel 1 through pixel 1,000,000 slowly",
                            "They compress emojis"
                        ),
                        correctIndex = 0,
                        explanation = "Diffusion learns to reverse noise—sculpting crisp images out of pure static across dozens of denoising steps!",
                        hint = "Sculpting a picture out of TV static step by step!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c7_q2",
                        title = "Image Generation Blind Spot",
                        question = "Why do AI image generators sometimes struggle with counting exact fingers or spelling small text on signs?",
                        options = listOf(
                            "They synthesize global pixel textures and visual patterns rather than counting anatomy or spelling letter-by-letter",
                            "Cameras don't capture fingers clearly",
                            "They intentionally hide text",
                            "Images have zero patterns"
                        ),
                        correctIndex = 0,
                        explanation = "Image models denoise visual patterns holistically rather than executing exact symbolic counting rules.",
                        hint = "Visual patterns vs exact counting rules."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u5_c7_q3",
                        title = "What Does Multimodal Mean?",
                        statement = "True or False: A 'Multimodal' model can take combinations of text, images, audio, or video in the same brain-like token stream instead of text alone.",
                        isTrue = true,
                        explanation = "True! Multimodal models map images, audio, and text into shared representation spaces so you can ask questions about photos or sketches!",
                        hint = "Multi-modal = multiple input/output modes!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c7_q4",
                        title = "Why Watermarks & Provenance Matter",
                        question = "Why do responsible generative image/video labs embed cryptographic provenance tags (like C2PA) or invisible watermarks?",
                        options = listOf(
                            "So viewers and platforms can verify whether media was AI-generated or authentically captured by a camera",
                            "To make pictures look brighter",
                            "To double file download fees",
                            "To hide artist names"
                        ),
                        correctIndex = 0,
                        explanation = "Content credentials help people spot synthetic media and protect real journalism and creators!",
                        hint = "Digital authenticity stamps for synthetic media!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c7_q5",
                        title = "Video Generation Hard Part",
                        question = "Why is generating smooth 10-second AI video WAY harder than generating 1 single still photo?",
                        options = listOf(
                            "Objects must stay physically consistent across hundreds of frames over time without morphing or vanishing",
                            "Videos don't have pixels",
                            "Screens can't show motion",
                            "Text prompts don't work on motion"
                        ),
                        correctIndex = 0,
                        explanation = "Temporal consistency + physics across frames multiplies compute and modeling complexity dramatically!",
                        hint = "A teacup shouldn't turn into a cat 3 seconds later!"
                    )
                )
            ),
            Chapter(
                id = "u5_c8",
                unitId = "unit_5",
                number = 8,
                title = "Unit 5 Trial: Generative Boss",
                subtitle = "Master LLMs, RAG, sampling & multimodal AI",
                stardustReward = 45,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.TrueFalseChallenge(
                        id = "u5_c8_q1",
                        title = "Co-Creation Honesty",
                        statement = "True or False: Using generative AI to brainstorm ideas and then checking facts and writing with your own judgment is far more responsible than blindly copying unverified output.",
                        isTrue = true,
                        explanation = "True! You remain the author and fact-checker of anything you share.",
                        hint = "Who is responsible for final accuracy?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c8_q2",
                        title = "Why Grounding Matters",
                        question = "Why do modern AI search tools attach real web links or your own uploaded PDFs before answering?",
                        options = listOf(
                            "Grounding the model in real retrieved documents drastically reduces hallucinations",
                            "Links make text load in blue color",
                            "PDFs delete the model's weights",
                            "It turns off token prediction"
                        ),
                        correctIndex = 0,
                        explanation = "Giving the model real verified source snippets in its context window anchors its answer in evidence!",
                        hint = "Compare guessing from memory vs quoting an open book in front of you."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c8_q3",
                        title = "Choosing Temperature Wisely",
                        question = "You are extracting customer order numbers into JSON AND writing a fun birthday poem in two separate features. Which settings fit best?",
                        options = listOf(
                            "Low temperature (~0.0) for strict JSON order extraction; higher temperature (~0.8) for the creative poem",
                            "Temperature 2.0 for JSON extraction and 0.0 for poems",
                            "Disable context windows for both",
                            "Train two brand-new models from scratch"
                        ),
                        correctIndex = 0,
                        explanation = "Match temperature to task: precision wants near-zero randomness; creative writing wants playful variety!",
                        hint = "Order IDs must NEVER get creative!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u5_c8_q4",
                        title = "Spot the Generative Trap",
                        scenario = "Four teammates describe LLMs. Tap the teammate with the WRONG mental model:",
                        clues = listOf(
                            "LLMs predict probable subword tokens inside an active context window.",
                            "Embeddings search meanings rather than exact keyword spellings.",
                            "Diffusion starts from noise and iteratively denoises images.",
                            "Once an LLM cites a realistic-looking book title, you never need to check if the book exists."
                        ),
                        errorIndex = 3,
                        explanation = "Plausible fake citations are one of the most famous LLM hallucination modes—always verify sources!",
                        hint = "Remember smooth citations can still be invented!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u5_c8_q5",
                        title = "Unit 5 Mastery Seal",
                        question = "Which takeaway best summarizes Unit 5: The Generative Universe?",
                        options = listOf(
                            "Generative AI predicts tokens or denoises pixels from context—supercharged by embeddings and RAG grounding, always needing human verification",
                            "Generative AI retrieves exact verified facts from memory 100% of the time",
                            "Prompt wording and context limits make zero difference",
                            "Setting Temperature = 0 eliminates all hallucinations"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 5 conquered! Now step into Unit 6: AI Creator's Lab!",
                        hint = "Tokens + RAG + Verification!"
                    )
                )
            )
        )
    ),

    // UNIT 6 — AI CREATOR'S LAB (8 chapters x 5 questions = 40 questions)
    WorldUnit(
        id = "unit_6",
        number = 6,
        title = "AI Creator's Lab",
        subtitle = "Structured prompting, few-shot examples, schemas, workflows & smart delegation",
        themeColor = World6Color,
        badgeLabel = "Creator Forge",
        learningGoal = "Master structured prompts, few-shot examples, chain-of-thought reasoning, JSON schemas, grounded summarization, and smart human-AI delegation.",
        guidebookNotes = listOf(
            GuidebookNote(
                title = "4-Part Prompt Blueprint",
                keyTakeaway = "Strong creator prompts combine Role, Task, Constraints/Examples, and Iteration.",
                everydayAnalogy = "Briefing a designer with audience, size, and style avoids five rounds of guesswork.",
                diagramType = DiagramType.PROMPT_ANATOMY
            ),
            GuidebookNote(
                title = "Examples Beat Long Lectures",
                keyTakeaway = "Showing 2–3 Input->Output examples (few-shot) locks down formatting and tone way faster than long paragraphs.",
                everydayAnalogy = "Showing two sample solved math problems before assigning practice.",
                diagramType = DiagramType.PROMPT_ANATOMY
            ),
            GuidebookNote(
                title = "Co-Pilot, Not Autopilot",
                keyTakeaway = "AI accelerates brainstorming and coding drafts, while humans verify edge cases, security, and logic.",
                everydayAnalogy = "Reviewing a teammate's code draft before shipping it to users.",
                diagramType = DiagramType.ETHICS_SHIELD
            )
        ),
        chapters = listOf(
            Chapter(
                id = "u6_c1",
                unitId = "unit_6",
                number = 1,
                title = "Prompt Engineering Toolkit",
                subtitle = "Role, constraints, and iteration",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c1_q1",
                        title = "Why Add Output Constraints?",
                        question = "Why should a Creator prompt include constraints like 'Keep each flashcard under 20 words and include 1 real-life analogy'?",
                        options = listOf(
                            "Constraints prevent rambling walls of text and force reusable, consistent structure",
                            "Constraints slow the AI down intentionally",
                            "AI cannot read more than 20 words total",
                            "Analogies turn off token prediction"
                        ),
                        correctIndex = 0,
                        explanation = "Clear formatting constraints make AI output immediately useful inside study notes, apps, or workflows.",
                        hint = "Compare a messy essay vs crisp structured flashcards."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c1_q2",
                        title = "Why Iterate Prompts?",
                        question = "When your first prompt produces an answer that's slightly too technical, what is the smartest creator move?",
                        options = listOf(
                            "Refine the prompt by adding audience level and an example of the tone you want",
                            "Give up on the project immediately",
                            "Restart the phone",
                            "Repeat the exact same prompt 10 times expecting magic"
                        ),
                        correctIndex = 0,
                        explanation = "Prompt engineering is iterative design: inspect the output gap, tighten your instructions, and re-run!",
                        hint = "Tweak the blueprint instead of repeating the same vague request."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u6_c1_q3",
                        title = "Socratic Study Prompt",
                        statement = "True or False: Telling a study prompt 'Give me hints first instead of the final answer immediately' helps you actually learn.",
                        isTrue = true,
                        explanation = "True! Designing AI workflows around active recall builds real mastery rather than passive copying.",
                        hint = "Active thinking beats copying answers blindly."
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u6_c1_q4",
                        title = "Spot the Broken Creator Prompt",
                        scenario = "You want an AI to generate 5 beginner quiz questions in JSON format. Which instruction hurts your goal?",
                        clues = listOf(
                            "Specify difficulty: Beginner, zero jargon.",
                            "Request exact keys: question, options, correctIndex.",
                            "Tell it to write 5 questions.",
                            "Add 'Feel free to invent any random format or skip answers whenever you want'."
                        ),
                        errorIndex = 3,
                        explanation = "Ambiguous permissions break automated workflows—explicit schema and constraints keep outputs reliable!",
                        hint = "Which line breaks consistent output structure?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c1_q5",
                        title = "Positive vs Negative Rules",
                        question = "Why is saying 'Write 3 punchy bullet points under 12 words each' often better than just 'Don't write too much'?",
                        options = listOf(
                            "Concrete positive targets tell the model the exact winning shape instead of vague avoidance",
                            "Because AI cannot read the word 'not'",
                            "Because negative words drain battery",
                            "Because bullets use zero tokens"
                        ),
                        correctIndex = 0,
                        explanation = "Clear positive specifications leave zero ambiguity about length, layout, and tone!",
                        hint = "Tell it what TO output, not only what to avoid."
                    )
                )
            ),
            Chapter(
                id = "u6_c2",
                unitId = "unit_6",
                number = 2,
                title = "Smart Delegation",
                subtitle = "Where AI shines vs where humans must lead",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c2_q1",
                        title = "AI Coding Co-Pilot",
                        question = "You ask AI to help write a login validation function and it gives you code. Why MUST you read and test it yourself?",
                        options = listOf(
                            "AI code can still contain subtle logic bugs, outdated libraries, or security holes",
                            "Because AI code only runs on Tuesdays",
                            "Because testing deletes syntax errors automatically",
                            "Because reading code makes it run faster"
                        ),
                        correctIndex = 0,
                        explanation = "AI acts as a fast coding co-pilot, NOT an infallible autopilot—developers own security, edge cases, and tests.",
                        hint = "Would you launch code you never read or tested?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c2_q2",
                        title = "Best AI Productivity Task",
                        question = "Which task is an ideal, low-risk use of AI productivity tools?",
                        options = listOf(
                            "Turning your messy lecture bullet notes into practice quiz flashcards to review",
                            "Making an unreviewed final medical diagnosis alone",
                            "Signing off on bridge safety loads without an engineer",
                            "Publishing unverified legal rulings"
                        ),
                        correctIndex = 0,
                        explanation = "Drafting study cards from your own notes saves time while keeping you directly in charge of review!",
                        hint = "Pick the creative drafting task where mistakes are low-risk and easy to review."
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u6_c2_q3",
                        title = "Human Authority Check",
                        statement = "True or False: High-stakes medical, legal, and safety decisions should always require qualified human oversight rather than blind AI automation.",
                        isTrue = true,
                        explanation = "True! High-stakes domains require human expertise, ethics, and accountability.",
                        hint = "Safety-critical decisions need human judgment."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c2_q4",
                        title = "Why Summarize With Source Notes?",
                        question = "Why is asking AI to summarize YOUR provided article safer than asking it from scratch with no source?",
                        options = listOf(
                            "Providing the exact source text reduces guesswork and keeps facts anchored to your material",
                            "Because AI doesn't know how to count words otherwise",
                            "Because shorter prompts cost more battery",
                            "Because summaries have no tokens"
                        ),
                        correctIndex = 0,
                        explanation = "Supplying the source document bounds the task to summarizing given facts instead of inventing from memory.",
                        hint = "Open-book summary vs closed-book guessing!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c2_q5",
                        title = "Avoid Automating What You Can't Verify",
                        question = "Why is using AI to draft an email you'll proofread in 10 seconds much safer than letting AI auto-send 500 unreviewed legal notices?",
                        options = listOf(
                            "Blast radius & review speed—fast human verification stops errors before harm scales",
                            "Because emails use smaller letters",
                            "Because AI can only write 1 email per hour",
                            "Because legal notices have no words"
                        ),
                        correctIndex = 0,
                        explanation = "Keep human review proportional to blast radius: draft-then-review scales safely!",
                        hint = "Can you catch a mistake BEFORE 500 people see it?"
                    )
                )
            ),
            Chapter(
                id = "u6_c3",
                unitId = "unit_6",
                number = 3,
                title = "Human + AI Co-Creation",
                subtitle = "Building end-to-end AI workflows",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c3_q1",
                        title = "First Step of Any AI Project",
                        question = "Before picking an AI model or writing prompts for a new project, what should a builder always define first?",
                        options = listOf(
                            "The exact real user problem you are trying to solve—and whether AI is even needed",
                            "The fanciest neural network buzzword available",
                            "The logo font color",
                            "How to add 10 chatbots"
                        ),
                        correctIndex = 0,
                        explanation = "Great products start from a clear user problem! Sometimes simple logic solves a problem faster than heavy AI.",
                        hint = "Never build a solution looking for a problem."
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c3_q2",
                        title = "Why Test Edge Cases?",
                        question = "Why should creators test their app with weird, empty, or unexpected inputs before launching?",
                        options = listOf(
                            "Real users always enter messy inputs—testing edge cases prevents crashes and embarrassing failures",
                            "To make the app take longer to build",
                            "Because happy inputs never work",
                            "To delete user accounts"
                        ),
                        correctIndex = 0,
                        explanation = "Happy-path testing isn't enough; checking typos, empty strings, and unusual requests hardens real apps.",
                        hint = "What happens when someone types '???' or leaves a box blank?"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u6_c3_q3",
                        title = "Simpler Is Often Smarter",
                        statement = "True or False: If a simple deterministic rule solves a task with 100% accuracy (like sorting dates), you shouldn't force a complex LLM to do it.",
                        isTrue = true,
                        explanation = "True! Smart AI engineers use deterministic code for exact rules and AI only where pattern flexibility truly helps.",
                        hint = "Use the right tool for each job!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c3_q4",
                        title = "Project Build Order",
                        question = "Which build workflow shows strong AI engineering?",
                        options = listOf(
                            "Define problem -> Pick data/tool -> Prototype -> Test edge cases & fairness -> Ship",
                            "Ship immediately -> Never test -> Hope users fix bugs",
                            "Add AI everywhere -> Skip user problem -> Launch",
                            "Copy random code -> Hide errors"
                        ),
                        correctIndex = 0,
                        explanation = "Problem-first design, prototyping, and edge-case + fairness testing turn ideas into reliable tools.",
                        hint = "Start with the user problem and end with testing!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c3_q5",
                        title = "Prompt Chaining Benefit",
                        question = "Instead of cramming 6 giant tasks into one giant messy prompt, why do builders split workflows into 2–3 focused steps?",
                        options = listOf(
                            "Each small step is easier to check, test, fix, and keep accurate before passing to the next step",
                            "Because models refuse prompts over 2 lines",
                            "To burn 10x more tokens unnecessarily",
                            "To hide bugs between steps"
                        ),
                        correctIndex = 0,
                        explanation = "Modular prompt pipelines (Extract -> Verify -> Format) drastically improve reliability over monolithic mega-prompts!",
                        hint = "Think of clean assembly stations instead of doing 6 jobs simultaneously!"
                    )
                )
            ),
            Chapter(
                id = "u6_c4",
                unitId = "unit_6",
                number = 4,
                title = "Checkpoint: Few-Shot & Structured JSON",
                subtitle = "Making AI outputs plug straight into code",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c4_q1",
                        title = "Zero-Shot vs Few-Shot",
                        question = "Why does adding 3 clean Input -> Output examples ('few-shot') often fix formatting errors better than writing 20 lines of rules?",
                        options = listOf(
                            "Next-token models are pattern-completers at heart—concrete examples lock in exact tone and structure immediately",
                            "Examples disable neural weights",
                            "Models ignore instructions unless there are numbers",
                            "Few-shot turns off JSON"
                        ),
                        correctIndex = 0,
                        explanation = "Showing beats telling! A couple sharp, representative examples anchor pattern continuation effortlessly.",
                        hint = "Pattern-completing models love real examples!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c4_q2",
                        title = "Why Structured JSON Matters",
                        question = "Your Android app needs to show a Recipe Title, Prep Minutes, and Ingredient List inside distinct UI cards. Why ask for strict JSON schema output?",
                        options = listOf(
                            "App code can parse JSON fields safely without guessing where the title ends and ingredients begin",
                            "Users prefer reading curly braces { } on screen",
                            "JSON makes internet signals 10x stronger",
                            "JSON eliminates hallucinations automatically"
                        ),
                        correctIndex = 0,
                        explanation = "Structured outputs let deterministic Kotlin/App code render reliable cards, filters, and buttons!",
                        hint = "Chatty paragraphs break app parsers; schemas fit right into data classes!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u6_c4_q3",
                        title = "Still Validate Parsed Output",
                        statement = "True or False: Even when requesting JSON schema output, app code should still validate fields (like checking bounds or empty strings) before trusting it.",
                        isTrue = true,
                        explanation = "True! Defensive validation protects your app against unexpected values or edge-case formatting hiccups.",
                        hint = "Validate AI output at the app boundary just like external APIs!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u6_c4_q4",
                        title = "Spot the Weak Few-Shot Set",
                        scenario = "A builder adds 3 examples to teach a Support Ticket Classifier. Tap the mistake:",
                        clues = listOf(
                            "Example 1: 'My card was charged twice' -> BILLING.",
                            "Example 2: 'App crashes on login' -> TECHNICAL.",
                            "Example 3: 'How do I change my password?' -> ACCOUNT.",
                            "All 3 examples show the exact same BILLING category while ignoring TECHNICAL and ACCOUNT."
                        ),
                        errorIndex = 3,
                        explanation = "If all few-shot examples share one label, the model heavily biases toward predicting only that label!",
                        hint = "Cover ALL categories cleanly in your examples!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c4_q5",
                        title = "Enum Constraints",
                        question = "In a sentiment classifier schema, why specify `sentiment: one of [POSITIVE, NEUTRAL, NEGATIVE]` instead of 'write a sentiment word'?",
                        options = listOf(
                            "So code doesn't get surprised by 40 random adjectives like 'Slightly Optimistic' or 'Meh'",
                            "To limit creativity on poems",
                            "Because models can't spell 'Optimistic'",
                            "To double token count"
                        ),
                        correctIndex = 0,
                        explanation = "Fixed enum choices keep downstream switch/when statements rock-solid!",
                        hint = "Predictable enum values = clean app logic!"
                    )
                )
            ),
            Chapter(
                id = "u6_c5",
                unitId = "unit_6",
                number = 5,
                title = "Step-by-Step Reasoning",
                subtitle = "Why thinking aloud improves hard answers",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c5_q1",
                        title = "Why Step-by-Step Works",
                        question = "When solving a tricky multi-step math or logic puzzle, WHY does asking an LLM to break down steps BEFORE answering boost accuracy?",
                        options = listOf(
                            "Each intermediate step becomes visible context in the window, letting the model compute step-by-step instead of jumping in 1 token",
                            "Because extra words heat up the CPU",
                            "Because guessing 1 number is illegal",
                            "Because step numbers change weights"
                        ),
                        correctIndex = 0,
                        explanation = "LLMs spend fixed compute per generated token—writing scratchpad reasoning steps gives them real working room!",
                        hint = "Try doing 4-digit division in your head in 1 second vs writing steps on paper!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c5_q2",
                        title = "When Reasoning Prompts Help vs Hurt",
                        question = "When is detailed step-by-step reasoning overkill?",
                        options = listOf(
                            "Simple instant lookups like converting a quick JSON key or tagging 'Spam vs Not Spam' where extra tokens just add latency",
                            "Complex multi-clue logic riddles",
                            "Debugging multi-file race conditions",
                            "Comparing 3 engineering tradeoffs"
                        ),
                        correctIndex = 0,
                        explanation = "Save heavy reasoning tokens for genuinely hard multi-step problems; keep simple tasks fast and lean!",
                        hint = "Don't write a 5-paragraph essay just to say Yes/No!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u6_c5_q3",
                        title = "Check Intermediate Steps",
                        statement = "True or False: Even when an AI shows neat step-by-step reasoning, you can spot a mistake early in Step 2 that caused a wrong final answer.",
                        isTrue = true,
                        explanation = "True! Visible steps make errors WAY easier for humans (or unit tests) to catch and audit!",
                        hint = "Showing work helps teachers AND AI builders find the exact slip!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c5_q4",
                        title = "Self-Critique Pattern",
                        question = "In a two-pass workflow, Pass 1 writes an essay draft and Pass 2 checks it against a rubric for missing citations. Why does this work?",
                        options = listOf(
                            "Reviewing a concrete draft against a narrow checklist is much easier than juggling creation and strict auditing at once",
                            "Because Pass 2 deletes Pass 1",
                            "Because rubrics erase tokens",
                            "Because models get smarter at night"
                        ),
                        correctIndex = 0,
                        explanation = "Generator + Verifier separation catches flaws far better than single-pass generation!",
                        hint = "Write first, proofread with fresh checklist eyes second!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c5_q5",
                        title = "Tool Verification > Mental Math",
                        question = "If a reasoning prompt needs exact arithmetic like `18,492 * 4,731`, what beats asking the LLM to guess it in tokens?",
                        options = listOf(
                            "Having the workflow call a real calculator / code execution tool",
                            "Asking the LLM to think really hard",
                            "Setting Temperature = 1.0",
                            "Repeating the multiplication 3 times"
                        ),
                        correctIndex = 0,
                        explanation = "Let LLMs reason about strategy and let deterministic calculators do exact arithmetic!",
                        hint = "Use a real calculator for exact math!"
                    )
                )
            ),
            Chapter(
                id = "u6_c6",
                unitId = "unit_6",
                number = 6,
                title = "System Prompts & Guardrails",
                subtitle = "Setting permanent persona, scope, and safety rules",
                stardustReward = 35,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c6_q1",
                        title = "System vs User Prompt",
                        question = "In an AI app, why do developers put core behavior rules in a 'System Instruction' separate from the user's chat input?",
                        options = listOf(
                            "System instructions set the persistent role, tone, schema, and safety boundaries across the whole conversation",
                            "System instructions are only for changing app icon color",
                            "User prompts can never contain questions",
                            "System instructions run offline without models"
                        ),
                        correctIndex = 0,
                        explanation = "System instructions separate app-level architecture & rules from variable end-user input cleanly!",
                        hint = "Think of Job Description (System) vs Customer Question (User)!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c6_q2",
                        title = "Defining Scope & Refusals",
                        question = "You build a Cooking Recipe Helper app. Why should its system prompt explain what to do if someone asks for stock-trading tips?",
                        options = listOf(
                            "Clear out-of-scope rules politely redirect users back to cooking instead of giving risky off-topic financial advice",
                            "Because models forget how to cook otherwise",
                            "Because stock prices break JSON",
                            "To crash the app cleanly"
                        ),
                        correctIndex = 0,
                        explanation = "Explicit scope boundaries keep specialized apps focused, helpful, and safe!",
                        hint = "Good helpers know what they are NOT built for!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u6_c6_q3",
                        title = "Prompts Alone Aren't Firewalls",
                        statement = "True or False: Even with a strong system prompt, real security rules (like user permissions, rate limits, and database access checks) MUST live in real backend code.",
                        isTrue = true,
                        explanation = "True! Never rely on polite prompt wording alone to enforce security—enforce auth and validation in code!",
                        hint = "Code enforces security; prompts guide language!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u6_c6_q4",
                        title = "Spot the Risky App Design",
                        scenario = "A creator builds an AI customer-support helper. Tap the architectural mistake:",
                        clues = listOf(
                            "System prompt defines clear polite tone and refund policy scope.",
                            "RAG retrieves only public help-center articles.",
                            "Backend checks the user's real login token before looking up order status.",
                            "Database security relies solely on telling the AI 'Please don't show Alice's orders to Bob'."
                        ),
                        errorIndex = 3,
                        explanation = "Per-user access control must ALWAYS be enforced in database/backend code, never just promised in prompt text!",
                        hint = "Where should user authorization really live?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c6_q5",
                        title = "Fallback UX When AI Fails",
                        question = "What should a polished AI feature show if network drops or output fails schema validation?",
                        options = listOf(
                            "A clear, friendly error state with a Retry button—never a silent freeze or raw crash",
                            "Fake hardcoded success text pretending AI worked",
                            "Delete user drafts immediately",
                            "Spin a loading spinner forever"
                        ),
                        correctIndex = 0,
                        explanation = "Graceful fallbacks and honest error states separate production apps from fragile demos!",
                        hint = "Honest retry UX beats fake answers or infinite spinners!"
                    )
                )
            ),
            Chapter(
                id = "u6_c7",
                unitId = "unit_6",
                number = 7,
                title = "Prompt Evals & Benchmarking",
                subtitle = "Measuring whether your prompt edit actually helped",
                stardustReward = 40,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c7_q1",
                        title = "Why 'Vibes Testing' Fails",
                        question = "You tweak a prompt so Example #1 looks better—why might it secretly break Examples #2 through #20?",
                        options = listOf(
                            "Fixing one prompt case blindly often causes regressions on other inputs unless you run a test suite ('evals')",
                            "Because prompts expire after 1 run",
                            "Because 20 examples crash keyboards",
                            "Because AI remembers only Example #1"
                        ),
                        correctIndex = 0,
                        explanation = "Systematic evaluation sets (20–100 realistic test cases) show whether an edit improved overall quality or just got lucky once!",
                        hint = "Compare testing on 1 happy sample vs a 50-case eval suite!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c7_q2",
                        title = "What Belongs in an Eval Set?",
                        question = "Which mix makes the strongest prompt evaluation dataset?",
                        options = listOf(
                            "Normal cases, tricky edge cases, adversarial inputs, and cases where AI should politely say 'I don't know'",
                            "20 copies of the exact same easy greeting",
                            "Blank rows only",
                            "Random keyboard mash without expected answers"
                        ),
                        correctIndex = 0,
                        explanation = "Balanced eval suites catch regressions on edge cases and abstentions just like software unit tests!",
                        hint = "Normal + Edge + Abstention!"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u6_c7_q3",
                        title = "Three Ways to Grade Outputs",
                        statement = "True or False: AI outputs can be graded by deterministic code checks (valid JSON/length), human expert review, AND rubric-guided LLM judges.",
                        isTrue = true,
                        explanation = "True! Fast deterministic checks catch format bugs instantly, while human audits calibrate LLM-as-a-judge rubrics!",
                        hint = "Code checks + Human eyes + Rubric scoring!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c7_q4",
                        title = "Latency vs Quality Tradeoff",
                        question = "An eval proves your huge reasoning prompt scores 94% vs a compact prompt scoring 92%—but the huge prompt takes 12 seconds instead of 0.8 seconds. For a live autocomplete bar, which wins?",
                        options = listOf(
                            "The fast 0.8s 92% prompt—because nobody waits 12 seconds for live autocomplete!",
                            "The 12-second prompt always",
                            "Make users wait 30 seconds",
                            "Remove the text input box"
                        ),
                        correctIndex = 0,
                        explanation = "Real engineering balances Accuracy, Latency, and Cost for the actual user experience!",
                        hint = "12 seconds kills live UI flow!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c7_q5",
                        title = "Version Control for Prompts",
                        question = "Why do serious teams save prompts and schemas in version control (like Git) alongside their app code?",
                        options = listOf(
                            "So any quality regression can be traced, compared, and rolled back cleanly",
                            "To make font sizes match",
                            "Because Git runs neural networks",
                            "To hide prompt history from teammates"
                        ),
                        correctIndex = 0,
                        explanation = "Prompts are production behavior logic—versioning them enables reproducible experiments and instant rollbacks!",
                        hint = "Treat prompts like real code!"
                    )
                )
            ),
            Chapter(
                id = "u6_c8",
                unitId = "unit_6",
                number = 8,
                title = "Unit 6 Trial: Creator Forge",
                subtitle = "Shipping reliable, tested AI workflows",
                stardustReward = 50,
                isBossChapter = true,
                activities = listOf(
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c8_q1",
                        title = "Rescuing a Study App",
                        question = "Students complain your AI study helper writes huge 500-word essays when they just want quick hints. What fixes it best?",
                        options = listOf(
                            "Update the instructions with a strict 2-sentence hint limit and test across your student eval set",
                            "Delete all the students' notes",
                            "Tell students to read faster",
                            "Increase the font size"
                        ),
                        correctIndex = 0,
                        explanation = "Clear behavioral constraints + re-testing against realistic student inputs fixes runaway outputs cleanly!",
                        hint = "Adjust constraints and run evals!"
                    ),
                    ChapterActivity.FindTheErrorPuzzle(
                        id = "u6_c8_q2",
                        title = "Spot the Security Mistake",
                        scenario = "A new developer builds an AI app. Tap the dangerous security mistake:",
                        clues = listOf(
                            "Validate user input lengths before saving to the database.",
                            "Enforce per-user access checks on private documents.",
                            "Hardcode a private secret API key directly inside public app source code.",
                            "Test edge cases like empty or oversized text."
                        ),
                        errorIndex = 2,
                        explanation = "Never hardcode secret API keys in client code—keep secrets in secure environment config or backend rules!",
                        hint = "Which mistake leaks private credentials?"
                    ),
                    ChapterActivity.TrueFalseChallenge(
                        id = "u6_c8_q3",
                        title = "Human Taste & Vision",
                        statement = "True or False: Even as AI tools speed up drafting, human curiosity, taste, problem selection, and quality standards remain what make creations truly great.",
                        isTrue = true,
                        explanation = "True! Tools multiply your ideas—they don't replace your vision or judgment.",
                        hint = "Who sets the standard of excellence?"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c8_q4",
                        title = "Schema + Deterministic Split",
                        question = "You want an AI workout planner to return exercises AND calculate total weekly minutes cleanly. What architecture is smartest?",
                        options = listOf(
                            "Ask AI for structured JSON exercises with durations, then let deterministic Kotlin code sum the total minutes accurately",
                            "Ask AI for a long poetic story and parse minutes with guesswork",
                            "Let AI invent total minutes mentally without summing",
                            "Skip durations altogether"
                        ),
                        correctIndex = 0,
                        explanation = "Pair AI creativity/structure with deterministic app math—zero arithmetic errors and rock-solid UI!",
                        hint = "AI proposes structured data; app code sums exact totals!"
                    ),
                    ChapterActivity.MultipleChoicePuzzle(
                        id = "u6_c8_q5",
                        title = "Unit 6 Mastery Seal",
                        question = "What is the golden rule of Unit 6: AI Creator's Lab?",
                        options = listOf(
                            "Solve real problems using structured prompts, few-shot schemas, systematic evals, real code security, and human oversight",
                            "Let AI write and deploy unreviewed code automatically",
                            "Add AI to simple calculators just for hype",
                            "Skip testing whenever Example #1 looks neat"
                        ),
                        correctIndex = 0,
                        explanation = "Unit 6 conquered! Next up: Unit 7 — Ethics, Privacy & Trust!",
                        hint = "Problem-first + Schemas + Evals + Security!"
                    )
                )
            )
        )
    )
)

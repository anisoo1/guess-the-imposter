package com.example.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class GameRepository(private val gameDao: GameDao) {
    val allCategories: Flow<List<CategoryEntity>> = gameDao.getAllCategories()

    fun getWordPairsForCategory(categoryId: Int): Flow<List<WordPairEntity>> {
        return gameDao.getWordPairsForCategory(categoryId)
    }

    suspend fun getWordPairsForCategoryList(categoryId: Int): List<WordPairEntity> {
        return gameDao.getWordPairsForCategoryList(categoryId)
    }

    suspend fun insertCategory(category: CategoryEntity): Long {
        return gameDao.insertCategory(category)
    }

    suspend fun deleteCategory(category: CategoryEntity) {
        gameDao.deleteCategory(category)
    }

    suspend fun insertWordPair(wordPair: WordPairEntity) {
        gameDao.insertWordPair(wordPair)
    }

    suspend fun deleteWordPair(wordPair: WordPairEntity) {
        gameDao.deleteWordPair(wordPair)
    }

    suspend fun populateDefaultsIfNeeded() = withContext(Dispatchers.IO) {
        val existingCategories = gameDao.getAllCategoriesList()

        val defaultCategories = listOf(
            // 1. Sports
            DefaultCategory(
                nameEn = "Sports", nameAr = "رياضة", nameFr = "Sports", emoji = "⚽",
                oldNames = listOf("Sports"),
                items = listOf(
                    WordPairData("Basketball", "كرة السلة", "Basket-ball", "Involves scoring points", "يتضمن تسجيل نقاط", "Implique de marquer des points"),
                    WordPairData("Football (Soccer)", "كرة القدم", "Football", "Played on a large surface", "يُلعب على مساحة كبيرة", "Joué sur une grande surface"),
                    WordPairData("Tennis", "التنس", "Tennis", "Played in matches or sets", "يُلعب في مباريات أو جولات", "Joué en matchs ou en sets"),
                    WordPairData("Swimming", "السباحة", "Natation", "Requires specific clothing", "يتطلب ملابس خاصة", "Nécessite une tenue spécifique"),
                    WordPairData("Volleyball", "كرة الطائرة", "Volley-ball", "Involves jumping", "يتضمن القفز", "Implique de sauter"),
                    WordPairData("Baseball", "كرة القاعدة", "Baseball", "Played in innings", "يُلعب في جولات", "Joué en manches"),
                    WordPairData("Rugby", "رغبي", "Rugby", "High physical contact", "تلامس جسدي عالي", "Contact physique intense"),
                    WordPairData("Golf", "جولف", "Golf", "Takes a long time to finish", "يستغرق وقتاً طويلاً للانتهاء", "Prend beaucoup de temps à finir"),
                    WordPairData("Boxing", "ملاكمة", "Boxe", "Uses specific hand gear", "يستخدم معدات يدوية خاصة", "Utilise un équipement spécifique pour les mains"),
                    WordPairData("Wrestling", "مصارعة", "Lutte", "Focuses on balance and grip", "يعتمد على التوازن والقبضة", "Se concentre sur l'équilibre et la prise"),
                    WordPairData("Cycling", "ركوب الدراجات", "Cyclisme", "Relies on leg strength", "يعتمد على قوة الساقين", "Repose sur la force des jambes"),
                    WordPairData("Gymnastics", "جمباز", "Gymnastique", "Requires extreme flexibility", "يتطلب مرونة شديدة", "Nécessite une flexibilité extrême"),
                    WordPairData("Athletics", "ألعاب القوى", "Athlétisme", "Consists of multiple events", "يتكون من عدة فعاليات", "Composé de plusieurs épreuves"),
                    WordPairData("Badminton", "تنس الريشة", "Badminton", "The object hit is not a ball", "الشيء المضروب ليس كرة", "L'objet frappé n'est pas une balle"),
                    WordPairData("Table Tennis", "تنس الطاولة", "Tennis de table", "Played indoors usually", "يُلعب في الداخل عادة", "Joué généralement en intérieur"),
                    WordPairData("Skiing", "تزلج", "Ski", "Depends on the season", "يعتمد على الموسم", "Dépend de la saison"),
                    WordPairData("Surfing", "ركوب الأمواج", "Surf", "Requires balance on water", "يتطلب التوازن على الماء", "Nécessite un équilibre sur l'eau"),
                    WordPairData("Karate", "كاراتيه", "Karaté", "Involves distinct vocal sounds", "يتضمن أصواتاً مميزة", "Implique des sons vocaux distincts"),
                    WordPairData("Judo", "جودو", "Judo", "Focuses on throwing", "يركز على الرمي", "Se concentre sur le lancer"),
                    WordPairData("Taekwondo", "تايكوندو", "Taekwondo", "Known for kicking techniques", "معروف بتقنيات الركل", "Connu pour les techniques de coup de pied")
                )
            ),
            // 2. Technology
            DefaultCategory(
                nameEn = "Technology", nameAr = "تكنولوجيا", nameFr = "Technologie", emoji = "💻",
                oldNames = listOf("Technology"),
                items = listOf(
                    WordPairData("iPhone", "آيفون", "iPhone", "Very expensive product", "منتج غالي الثمن", "Produit très cher"),
                    WordPairData("Samsung", "سامسونج", "Samsung", "Major global competitor", "منافس عالمي كبير", "Grand concurrent mondial"),
                    WordPairData("PC", "كمبيوتر", "PC", "Requires a power source", "يحتاج إلى مصدر طاقة", "Nécessite une source d'énergie"),
                    WordPairData("Phone", "هاتف", "Téléphone", "Needs to be charged regularly", "يحتاج للشحن بانتظام", "Doit être rechargé régulièrement"),
                    WordPairData("Camera", "كاميرا", "Appareil photo", "Used to capture moments", "يُستخدم لتوثيق اللحظات", "Utilisé pour capturer des moments"),
                    WordPairData("YouTube", "يوتيوب", "YouTube", "Has a search bar", "يحتوي على شريط بحث", "Possède une barre de recherche"),
                    WordPairData("WhatsApp", "واتساب", "WhatsApp", "Needs a network connection", "يحتاج إلى اتصال بالشبكة", "Nécessite une connexion réseau"),
                    WordPairData("Laptop", "حاسوب محمول", "Ordinateur portable", "Closes like a book", "يُغلق مثل الكتاب", "Se ferme comme un livre"),
                    WordPairData("Tablet", "جهاز لوحي", "Tablette", "Mostly screen", "معظمه شاشة", "Principalement un écran"),
                    WordPairData("Smartwatch", "ساعة ذكية", "Montre connectée", "Worn on the body", "يُرتدى على الجسم", "Porté sur le corps"),
                    WordPairData("Television", "تلفاز", "Télévision", "Usually stays in one room", "يبقى عادة في غرفة واحدة", "Reste généralement dans une seule pièce"),
                    WordPairData("Headphones", "سماعات", "Casque audio", "Provides isolation", "يوفر العزلة", "Offre de l'isolement"),
                    WordPairData("Instagram", "إنستغرام", "Instagram", "Highly visual platform", "منصة بصرية جداً", "Plateforme très visuelle"),
                    WordPairData("TikTok", "تيك توك", "TikTok", "Has an infinite scroll", "يحتوي على تمرير لا نهائي", "A un défilement infini"),
                    WordPairData("Facebook", "فيسبوك", "Facebook", "Connects different generations", "يربط أجيالاً مختلفة", "Connecte différentes générations"),
                    WordPairData("Netflix", "نتفليكس", "Netflix", "Requires a subscription", "يتطلب اشتراكاً", "Nécessite un abonnement"),
                    WordPairData("Spotify", "سبوتيفاي", "Spotify", "Used while doing other things", "يُستخدم أثناء القيام بأشياء أخرى", "Utilisé en faisant d'autres choses"),
                    WordPairData("Snapchat", "سناب شات", "Snapchat", "Things disappear quickly", "الأشياء تختفي بسرعة", "Les choses disparaissent rapidement"),
                    WordPairData("Discord", "ديسكورد", "Discord", "Popular with specific communities", "يحظى بشعبية في مجتمعات معينة", "Populaire auprès de communautés spécifiques"),
                    WordPairData("X (Twitter)", "إكس (تويتر)", "X (Twitter)", "Relies on short text", "يعتمد على النصوص القصيرة", "Repose sur des textes courts")
                )
            ),
            // 3. Food
            DefaultCategory(
                nameEn = "Food", nameAr = "طعام", nameFr = "Nourriture", emoji = "🍕",
                oldNames = listOf("Food"),
                items = listOf(
                    WordPairData("Pizza", "بيتزا", "Pizza", "Often shared with others", "غالباً ما يُشارك مع الآخرين", "Souvent partagé avec d'autres"),
                    WordPairData("Burger", "برغر", "Burger", "Contains multiple layers", "يحتوي على عدة طبقات", "Contient plusieurs couches"),
                    WordPairData("Apple", "تفاحة", "Pomme", "Has seeds inside", "يحتوي على بذور في الداخل", "Contient des pépins à l'intérieur"),
                    WordPairData("Pasta", "معكرونة", "Pâtes", "Needs boiling water to prepare", "يحتاج لماء مغلي للتحضير", "Nécessite de l'eau bouillante pour la préparation"),
                    WordPairData("Sushi", "سوشي", "Sushi", "Often eaten in one bite", "يؤكل غالباً في قضمة واحدة", "Souvent mangé en une seule bouchée"),
                    WordPairData("Steak", "شريحة لحم", "Steak", "Cooked to varying degrees", "يُطهى بدرجات متفاوتة", "Cuit à différents degrés"),
                    WordPairData("Salad", "سلطة", "Salade", "Usually lacks heat", "عادة لا يحتاج لحرارة", "Manque généralement de chaleur"),
                    WordPairData("Soup", "حساء", "Soupe", "Requires a specific utensil", "يتطلب أداة خاصة", "Nécessite un ustensile spécifique"),
                    WordPairData("Cheese", "جبن", "Fromage", "Goes through an aging process", "يمر بعملية تعتيق", "Passe par un processus de vieillissement"),
                    WordPairData("Bread", "خبز", "Pain", "Considered a global staple", "يُعتبر غذاءً أساسياً عالمياً", "Considéré comme un aliment de base mondial"),
                    WordPairData("Chocolate", "شوكولاتة", "Chocolat", "Melts easily", "يذوب بسهولة", "Fond facilement"),
                    WordPairData("Ice Cream", "مثلجات", "Crème glacée", "Sensitive to room temperature", "حساس لدرجة حرارة الغرفة", "Sensible à la température ambiante"),
                    WordPairData("Chicken", "دجاج", "Poulet", "Very common protein", "بروتين شائع جداً", "Protéine très commune"),
                    WordPairData("Rice", "أرز", "Riz", "Expands when cooked", "يتمدد عند الطبخ", "Se dilate à la cuisson"),
                    WordPairData("Egg", "بيضة", "Œuf", "Has a fragile exterior", "له غلاف خارجي هش", "A un extérieur fragile"),
                    WordPairData("Sandwich", "شطيرة", "Sandwich", "Highly customizable", "قابل للتعديل بشكل كبير", "Hautement personnalisable"),
                    WordPairData("Cake", "كعكة", "Gâteau", "Associated with celebrations", "مرتبط بالاحتفالات", "Associé aux célébrations"),
                    WordPairData("Honey", "عسل", "Miel", "Never expires", "لا تنتهي صلاحيته أبدًا", "Ne périme jamais"),
                    WordPairData("Potato", "بطاطس", "Pomme de terre", "Grows underground", "ينمو تحت الأرض", "Pousse sous terre"),
                    WordPairData("Tomato", "طماطم", "Tomate", "Often mistaken for a vegetable", "يُخطأ غالباً في اعتباره خضاراً", "Souvent confondu avec un légume")
                )
            ),
            // 4. Places
            DefaultCategory(
                nameEn = "Places", nameAr = "أماكن", nameFr = "Lieux", emoji = "📍",
                oldNames = listOf("Locations", "Places"),
                items = listOf(
                    WordPairData("Hospital", "مستشفى", "Hôpital", "Open 24 hours a day", "مفتوح 24 ساعة في اليوم", "Ouvert 24 heures sur 24"),
                    WordPairData("School", "مدرسة", "École", "Has a strict daily schedule", "له جدول يومي صارم", "A un emploi du temps quotidien strict"),
                    WordPairData("Airport", "مطار", "Aéroport", "Requires a lot of waiting", "يتطلب الكثير من الانتظار", "Nécessite beaucoup d'attente"),
                    WordPairData("Beach", "شاطئ", "Plage", "Depends entirely on the weather", "يعتمد كلياً على الطقس", "Dépend entièrement de la météo"),
                    WordPairData("Restaurant", "مطعم", "Restaurant", "People sit for a while", "يجلس الناس لفترة", "Les gens s'asseyent un moment"),
                    WordPairData("Library", "مكتبة", "Bibliothèque", "Requires lowering your voice", "يتطلب خفض الصوت", "Nécessite de baisser la voix"),
                    WordPairData("Museum", "متحف", "Musée", "Touching things is forbidden", "يمنع لمس الأشياء", "Il est interdit de toucher"),
                    WordPairData("Park", "حديقة عامة", "Parc", "Free to enter", "الدخول مجاني", "Entrée gratuite"),
                    WordPairData("Bank", "بنك", "Banque", "Highly secured", "مؤمن بشكل كبير", "Hautement sécurisé"),
                    WordPairData("Supermarket", "متجر كبير", "Supermarché", "Contains many aisles", "يحتوي على ممرات كثيرة", "Contient de nombreuses allées"),
                    WordPairData("Gym", "صالة ألعاب رياضية", "Salle de sport", "People sweat here", "يتعرق الناس هنا", "Les gens transpirent ici"),
                    WordPairData("Hotel", "فندق", "Hôtel", "Temporary stay", "إقامة مؤقتة", "Séjour temporaire"),
                    WordPairData("Pharmacy", "صيدلية", "Pharmacie", "Associated with health", "مرتبط بالصحة", "Associé à la santé"),
                    WordPairData("Police Station", "مركز شرطة", "Commissariat de police", "Operates 24 hours a day", "يعمل على مدار الساعة", "Fonctionne 24 heures sur 24"),
                    WordPairData("Bakery", "مخبز", "Boulangerie", "Smells distinct early morning", "رائحته مميزة في الصباح الباكر", "Odeur distincte tôt le matin"),
                    WordPairData("Coffee Shop", "مقهى", "Café", "People bring laptops here", "يجلب الناس حواسيبهم هنا", "Les gens y apportent leurs ordinateurs"),
                    WordPairData("Train Station", "محطة قطار", "Gare", "Follows a strict timetable", "يتبع جدولاً زمنياً صارماً", "Suit des horaires stricts"),
                    WordPairData("Stadium", "ملعب", "Stade", "Very loud environment", "بيئة صاخبة جداً", "Environnement très bruyant"),
                    WordPairData("Mosque", "مسجد", "Mosquée", "Requires removing shoes", "يتطلب خلع الأحذية", "Nécessite de retirer ses chaussures"),
                    WordPairData("University", "جامعة", "Université", "Takes years to finish", "يستغرق سنوات للانتهاء", "Prend des années à terminer")
                )
            ),
            // 5. Daily Used Stuff
            DefaultCategory(
                nameEn = "Daily Used Stuff", nameAr = "أشياء يومية", nameFr = "Objets du quotidien", emoji = "🎒",
                oldNames = listOf("Daily Life", "Daily Used Stuff"),
                items = listOf(
                    WordPairData("Keys", "مفاتيح", "Clés", "Easily lost or misplaced", "يضيع بسهولة", "Facilement perdu"),
                    WordPairData("Toothbrush", "فرشاة أسنان", "Brosse à dents", "Replaced every few months", "يُستبدل كل بضعة أشهر", "Remplacé tous les quelques mois"),
                    WordPairData("Microwave", "ميكروويف", "Micro-ondes", "Emits heat", "يصدر حرارة", "Émet de la chaleur"),
                    WordPairData("Soap", "صابون", "Savon", "Shrinks over time", "يتقلص حجمه بمرور الوقت", "Rétrécit avec le temps"),
                    WordPairData("Towel", "منشفة", "Serviette", "Absorbs moisture", "يمتص الرطوبة", "Absorbe l'humidité"),
                    WordPairData("Comb", "مشط", "Peigne", "Used on the head", "يُستخدم على الرأس", "Utilisé sur la tête"),
                    WordPairData("Mirror", "مرآة", "Miroir", "Made of fragile material", "مصنوع من مادة هشة", "Fait de matériau fragile"),
                    WordPairData("Wallet", "محفظة", "Portefeuille", "Kept inside pockets", "يُحفظ داخل الجيوب", "Gardé dans les poches"),
                    WordPairData("Watch", "ساعة يد", "Montre", "Contains numbers or symbols", "يحتوي على أرقام أو رموز", "Contient des chiffres ou des symboles"),
                    WordPairData("Glasses", "نظارات", "Lunettes", "Sits on the face", "يوضع على الوجه", "Repose sur le visage"),
                    WordPairData("Pen", "قلم", "Stylo", "Leaves a permanent mark", "يترك أثراً دائماً", "Laisse une marque permanente"),
                    WordPairData("Notebook", "دفتر", "Carnet", "Fills up over time", "يمتلئ بمرور الوقت", "Se remplit avec le temps"),
                    WordPairData("Bottle", "قارورة", "Bouteille", "Has a cap", "يحتوي على غطاء", "A un bouchon"),
                    WordPairData("Fork", "شوكة", "Fourchette", "Has pointed ends", "له أطراف مدببة", "A des extrémités pointues"),
                    WordPairData("Spoon", "ملعقة", "Cuillère", "Used for liquids", "يُستخدم للسوائل", "Utilisé pour les liquides"),
                    WordPairData("Blanket", "بطانية", "Couverture", "Provides warmth", "يوفر الدفء", "Offre de la chaleur"),
                    WordPairData("Pillow", "وسادة", "Oreiller", "Supports the head", "يدعم الرأس", "Soutient la tête"),
                    WordPairData("Scissors", "مقص", "Ciseaux", "Operates with two fingers", "يعمل بإصبعين", "Fonctionne avec deux doigts"),
                    WordPairData("Backpack", "حقيبة ظهر", "Sac à dos", "Carries multiple items", "يحمل أشياء متعددة", "Transporte plusieurs objets"),
                    WordPairData("Shoes", "أحذية", "Chaussures", "Comes in pairs", "يأتي في أزواج", "Vient par paires")
                )
            ),
            // 6. Movies & Entertainment
            DefaultCategory(
                nameEn = "Movies & Entertainment", nameAr = "سينما وترفيه", nameFr = "Cinéma et divertissement", emoji = "🎬",
                oldNames = listOf("Movies", "Movies & Entertainment"),
                items = listOf(
                    WordPairData("Cinema", "سينما", "Cinéma", "A dark environment", "بيئة مظلمة", "Un environnement sombre"),
                    WordPairData("Actor", "ممثل", "Acteur", "Highly recognizable face", "وجه معروف جداً", "Visage très reconnaissable"),
                    WordPairData("Cartoon", "رسوم متحركة", "Dessin animé", "Highly colorful", "ملون جداً", "Très coloré"),
                    WordPairData("Director", "مخرج", "Réalisateur", "Makes the final decisions", "يتخذ القرارات النهائية", "Prend les décisions finales"),
                    WordPairData("Script", "نص سينمائي", "Scénario", "Everything is written here", "كل شيء مكتوب هنا", "Tout est écrit ici"),
                    WordPairData("Popcorn", "فوشار", "Pop-corn", "Makes noise when eaten", "يصدر صوتاً عند الأكل", "Fait du bruit en mangeant"),
                    WordPairData("Ticket", "تذكرة", "Billet", "Proof of purchase", "إثبات شراء", "Preuve d'achat"),
                    WordPairData("Comedy", "كوميديا", "Comédie", "Aims to cause laughter", "يهدف لإثارة الضحك", "Vise à faire rire"),
                    WordPairData("Horror", "رعب", "Horreur", "Relies on surprise", "يعتمد على المفاجأة", "Repose sur la surprise"),
                    WordPairData("Action", "حركة", "Action", "Contains fast sequences", "يحتوي على مشاهد سريعة", "Contient des séquences rapides"),
                    WordPairData("Drama", "دراما", "Drame", "Focuses on intense emotions", "يركز على مشاعر قوية", "Se concentre sur des émotions intenses"),
                    WordPairData("Sci-Fi", "خيال علمي", "Science-fiction", "Often set in the future", "يقع غالباً في المستقبل", "Se déroule souvent dans le futur"),
                    WordPairData("Documentary", "وثائقي", "Documentaire", "Based entirely on facts", "يعتمد كلياً على الحقائق", "Basé entièrement sur des faits"),
                    WordPairData("Concert", "حفلة موسيقية", "Concert", "A live performance", "عرض حي", "Une performance en direct"),
                    WordPairData("Video Game", "لعبة فيديو", "Jeu vidéo", "Requires player input", "يتطلب تفاعل اللاعب", "Nécessite l'intervention du joueur"),
                    WordPairData("Board Game", "لعبة لوحية", "Jeu de société", "Comes in a physical box", "يأتي في علبة مادية", "Vient dans une boîte physique"),
                    WordPairData("Puzzle", "لغز", "Puzzle", "Takes time to assemble", "يستغرق وقتاً للتجميع", "Prend du temps à assembler"),
                    WordPairData("Magic Show", "عرض سحر", "Spectacle de magie", "Relies on illusion", "يعتمد على الوهم", "Repose sur l'illusion"),
                    WordPairData("Play (Theater)", "مسرحية", "Pièce de théâtre", "Performed in acts", "يُعرض في فصول", "Joué en actes"),
                    WordPairData("Awards Show", "حفل جوائز", "Cérémonie de remise des prix", "Involves speeches", "يتضمن خطابات", "Implique des discours")
                )
            ),
            // 7. Animals
            DefaultCategory(
                nameEn = "Animals", nameAr = "حيوانات", nameFr = "Animaux", emoji = "🐱",
                oldNames = listOf("Animals"),
                items = listOf(
                    WordPairData("Cat", "قطة", "Chat", "Sleeps for most of the day", "ينام لمعظم اليوم", "Dort la majeure partie de la journée"),
                    WordPairData("Lion", "أسد", "Lion", "Considered dangerous", "يُعتبر خطيراً", "Considéré comme dangereux"),
                    WordPairData("Eagle", "نسر", "Aigle", "Has excellent vision", "يمتلك رؤية ممتازة", "A une excellente vision"),
                    WordPairData("Dog", "كلب", "Chien", "Highly loyal", "مخلص جداً", "Très fidèle"),
                    WordPairData("Horse", "حصان", "Cheval", "Historically used for transport", "استُخدم تاريخياً للنقل", "Historiquement utilisé pour le transport"),
                    WordPairData("Elephant", "فيل", "Éléphant", "Has a unique appendage", "يمتلك عضواً فريداً", "Possède un appendice unique"),
                    WordPairData("Tiger", "نمر", "Tigre", "Has a patterned coat", "يمتلك فرواً مخططاً", "A un pelage à motifs"),
                    WordPairData("Bear", "دب", "Ours", "Known for a long winter sleep", "معروف بنومه الشتوي الطويل", "Connu pour son long sommeil hivernal"),
                    WordPairData("Wolf", "ذئب", "Loup", "Travels in groups", "يسافر في مجموعات", "Voyage en groupe"),
                    WordPairData("Fox", "ثعلب", "Renard", "Known for being clever", "معروف بذكائه", "Connu pour être rusé"),
                    WordPairData("Deer", "غزال", "Cerf", "Has unique head features", "يمتلك ميزات فريدة في رأسه", "A des caractéristiques uniques sur la tête"),
                    WordPairData("Monkey", "قرد", "Singe", "Excellent climber", "متسلق ممتاز", "Excellent grimpeur"),
                    WordPairData("Kangaroo", "كنغر", "Kangourou", "Moves by jumping", "يتحرك بالقفز", "Se déplace en sautant"),
                    WordPairData("Giraffe", "زرافة", "Girafe", "Reaches very high places", "يصل لأماكن عالية جداً", "Atteint des endroits très hauts"),
                    WordPairData("Zebra", "حمار وحشي", "Zèbre", "Looks like a barcode", "يشبه الرمز الشريطي", "Ressemble à un code-barres"),
                    WordPairData("Rabbit", "أرنب", "Lapin", "Has long ears", "يمتلك آذاناً طويلة", "A de longues oreilles"),
                    WordPairData("Snake", "ثعبان", "Serpent", "Lacks limbs", "يفتقر للأطراف", "Dépourvu de membres"),
                    WordPairData("Crocodile", "تمساح", "Crocodile", "Ambushes its prey", "يكمن لفريسته", "Tend des embuscades à ses proies"),
                    WordPairData("Frog", "ضفدع", "Grenouille", "Starts life in water", "يبدأ حياته في الماء", "Commence sa vie dans l'eau"),
                    WordPairData("Dolphin", "دلفين", "Dauphin", "Highly intelligent", "ذكي جداً", "Très intelligent")
                )
            )
        )

        for (defaultCat in defaultCategories) {
            var matchedCat = existingCategories.find { existing ->
                existing.nameEn.equals(defaultCat.nameEn, ignoreCase = true) ||
                        existing.nameAr == defaultCat.nameAr ||
                        defaultCat.oldNames.any { oldName -> existing.nameEn.equals(oldName, ignoreCase = true) }
            }

            val categoryId: Int = if (matchedCat != null) {
                if (matchedCat.nameEn != defaultCat.nameEn || matchedCat.nameAr != defaultCat.nameAr || matchedCat.nameFr != defaultCat.nameFr || matchedCat.emoji != defaultCat.emoji) {
                    val updated = matchedCat.copy(
                        nameEn = defaultCat.nameEn,
                        nameAr = defaultCat.nameAr,
                        nameFr = defaultCat.nameFr,
                        emoji = defaultCat.emoji
                    )
                    gameDao.updateCategory(updated)
                }
                matchedCat.id
            } else {
                gameDao.insertCategory(
                    CategoryEntity(
                        nameEn = defaultCat.nameEn,
                        nameAr = defaultCat.nameAr,
                        nameFr = defaultCat.nameFr,
                        emoji = defaultCat.emoji
                    )
                ).toInt()
            }

            val existingPairs = gameDao.getWordPairsForCategoryList(categoryId)
            val existingWordKeys = existingPairs.flatMap { pair ->
                listOf(
                    pair.wordEn.trim().lowercase(),
                    pair.wordAr.trim().lowercase(),
                    pair.wordFr.trim().lowercase()
                )
            }.filter { it.isNotEmpty() }.toSet()

            for (item in defaultCat.items) {
                val keyEn = item.wordEn.trim().lowercase()
                val keyAr = item.wordAr.trim().lowercase()
                val keyFr = item.wordFr.trim().lowercase()

                val alreadyExists = existingWordKeys.contains(keyEn) ||
                        existingWordKeys.contains(keyAr) ||
                        (keyFr.isNotEmpty() && existingWordKeys.contains(keyFr))

                if (!alreadyExists) {
                    gameDao.insertWordPair(
                        WordPairEntity(
                            categoryId = categoryId,
                            wordEn = item.wordEn,
                            wordAr = item.wordAr,
                            wordFr = item.wordFr,
                            hintEn = item.hintEn,
                            hintAr = item.hintAr,
                            hintFr = item.hintFr
                        )
                    )
                }
            }
        }
    }
}

private data class DefaultCategory(
    val nameEn: String,
    val nameAr: String,
    val nameFr: String,
    val emoji: String,
    val oldNames: List<String>,
    val items: List<WordPairData>
)

private data class WordPairData(
    val wordEn: String,
    val wordAr: String,
    val wordFr: String,
    val hintEn: String,
    val hintAr: String,
    val hintFr: String
)

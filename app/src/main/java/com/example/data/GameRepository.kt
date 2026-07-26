package com.example.data

import kotlinx.coroutines.flow.Flow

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

    suspend fun populateDefaultsIfNeeded() {
        if (gameDao.getCategoryCount() == 0) {
            // Animals
            val animalsId = gameDao.insertCategory(CategoryEntity(nameEn = "Animals", nameAr = "حيوانات", nameFr = "Animaux", emoji = "🐱"))
            gameDao.insertWordPair(WordPairEntity(categoryId = animalsId.toInt(), wordEn = "Lion", wordAr = "أسد", wordFr = "Lion", hintEn = "Predator", hintAr = "مفترس", hintFr = "Prédateur"))
            gameDao.insertWordPair(WordPairEntity(categoryId = animalsId.toInt(), wordEn = "Elephant", wordAr = "فيل", wordFr = "Éléphant", hintEn = "Large trunk", hintAr = "خرطوم كبير", hintFr = "Grande trompe"))
            gameDao.insertWordPair(WordPairEntity(categoryId = animalsId.toInt(), wordEn = "Cat", wordAr = "قطة", wordFr = "Chat", hintEn = "Domestic pet", hintAr = "أليف منزلي", hintFr = "Animal de compagnie domestique"))
            gameDao.insertWordPair(WordPairEntity(categoryId = animalsId.toInt(), wordEn = "Eagle", wordAr = "نسر", wordFr = "Aigle", hintEn = "Flying hunter", hintAr = "صياد طائر", hintFr = "Chasseur volant"))
            gameDao.insertWordPair(WordPairEntity(categoryId = animalsId.toInt(), wordEn = "Dolphin", wordAr = "دولفين", wordFr = "Dauphin", hintEn = "Smart marine mammal", hintAr = "ثديي بحري ذكي", hintFr = "Mammifère marin intelligent"))
            gameDao.insertWordPair(WordPairEntity(categoryId = animalsId.toInt(), wordEn = "Monkey", wordAr = "قرد", wordFr = "Singe", hintEn = "Tree climber", hintAr = "متسلق الأشجار", hintFr = "Grimpeur d'arbres"))

            // Food
            val foodId = gameDao.insertCategory(CategoryEntity(nameEn = "Food", nameAr = "طعام", nameFr = "Nourriture", emoji = "🍕"))
            gameDao.insertWordPair(WordPairEntity(categoryId = foodId.toInt(), wordEn = "Pizza", wordAr = "بيتزا", wordFr = "Pizza", hintEn = "Fast Food", hintAr = "وجبة سريعة", hintFr = "Restauration rapide"))
            gameDao.insertWordPair(WordPairEntity(categoryId = foodId.toInt(), wordEn = "Burger", wordAr = "برجر", wordFr = "Burger", hintEn = "Fast Food", hintAr = "وجبة سريعة", hintFr = "Restauration rapide"))
            gameDao.insertWordPair(WordPairEntity(categoryId = foodId.toInt(), wordEn = "Sushi", wordAr = "سوشي", wordFr = "Sushi", hintEn = "Seafood with rice", hintAr = "مأكولات بحرية مع الأرز", hintFr = "Fruits de mer avec du riz"))
            gameDao.insertWordPair(WordPairEntity(categoryId = foodId.toInt(), wordEn = "Shawarma", wordAr = "شاورما", wordFr = "Shawarma", hintEn = "Middle Eastern wrap", hintAr = "لفافة من الشرق الأوسط", hintFr = "Sandwich du Moyen-Orient"))
            gameDao.insertWordPair(WordPairEntity(categoryId = foodId.toInt(), wordEn = "Apple", wordAr = "تفاحة", wordFr = "Pomme", hintEn = "Crunchy fruit", hintAr = "فاكهة مقرمشة", hintFr = "Fruit croquant"))
            gameDao.insertWordPair(WordPairEntity(categoryId = foodId.toInt(), wordEn = "Chocolate", wordAr = "شوكولاتة", wordFr = "Chocolat", hintEn = "Sweet treat", hintAr = "حلوى لذيذة", hintFr = "Douceur sucrée"))

            // Locations
            val locId = gameDao.insertCategory(CategoryEntity(nameEn = "Locations", nameAr = "أماكن", nameFr = "Lieux", emoji = "📍"))
            gameDao.insertWordPair(WordPairEntity(categoryId = locId.toInt(), wordEn = "Paris", wordAr = "باريس", wordFr = "Paris", hintEn = "European capital", hintAr = "عاصمة أوروبية", hintFr = "Capitale européenne"))
            gameDao.insertWordPair(WordPairEntity(categoryId = locId.toInt(), wordEn = "Hospital", wordAr = "مستشفى", wordFr = "Hôpital", hintEn = "Medical facility", hintAr = "منشأة طبية", hintFr = "Établissement médical"))
            gameDao.insertWordPair(WordPairEntity(categoryId = locId.toInt(), wordEn = "School", wordAr = "مدرسة", wordFr = "École", hintEn = "Place of learning", hintAr = "مكان للتعلم", hintFr = "Lieu d'apprentissage"))
            gameDao.insertWordPair(WordPairEntity(categoryId = locId.toInt(), wordEn = "Beach", wordAr = "شاطئ", wordFr = "Plage", hintEn = "Sandy coast", hintAr = "ساحل رملي", hintFr = "Côte de sable"))
            gameDao.insertWordPair(WordPairEntity(categoryId = locId.toInt(), wordEn = "Library", wordAr = "مكتبة", wordFr = "Bibliothèque", hintEn = "Quiet books place", hintAr = "مكان هادئ للكتب", hintFr = "Lieu calme pour les livres"))
            gameDao.insertWordPair(WordPairEntity(categoryId = locId.toInt(), wordEn = "Airport", wordAr = "مطار", wordFr = "Aéroport", hintEn = "Travel hub", hintAr = "مركز سفر", hintFr = "Plaque tournante du voyage"))

            // Movies
            val moviesId = gameDao.insertCategory(CategoryEntity(nameEn = "Movies", nameAr = "سينما", nameFr = "Films", emoji = "🎬"))
            gameDao.insertWordPair(WordPairEntity(categoryId = moviesId.toInt(), wordEn = "Titanic", wordAr = "تيتانيك", wordFr = "Titanic", hintEn = "Ship drama", hintAr = "دراما سفينة", hintFr = "Drame d'un navire"))
            gameDao.insertWordPair(WordPairEntity(categoryId = moviesId.toInt(), wordEn = "Spider-Man", wordAr = "سبايدرمان", wordFr = "Spider-Man", hintEn = "Superhero", hintAr = "بطل خارق", hintFr = "Super-héros"))
            gameDao.insertWordPair(WordPairEntity(categoryId = moviesId.toInt(), wordEn = "Lion King", wordAr = "الأسد الملك", wordFr = "Le Roi Lion", hintEn = "Animated animal drama", hintAr = "دراما حيوانات كرتونية", hintFr = "Drame animalier animé"))
            gameDao.insertWordPair(WordPairEntity(categoryId = moviesId.toInt(), wordEn = "Avatar", wordAr = "أفاتار", wordFr = "Avatar", hintEn = "Blue aliens", hintAr = "فضائيون زرق", hintFr = "Extraterrestres bleus"))
            gameDao.insertWordPair(WordPairEntity(categoryId = moviesId.toInt(), wordEn = "Harry Potter", wordAr = "هاري بوتر", wordFr = "Harry Potter", hintEn = "Magic school", hintAr = "مدرسة سحرية", hintFr = "École de magie"))

            // Technology
            val techId = gameDao.insertCategory(CategoryEntity(nameEn = "Technology", nameAr = "تكنولوجيا", nameFr = "Technologie", emoji = "💻"))
            gameDao.insertWordPair(WordPairEntity(categoryId = techId.toInt(), wordEn = "Smartphone", wordAr = "هاتف ذكي", wordFr = "Smartphone", hintEn = "Handheld device", hintAr = "جهاز محمول باليد", hintFr = "Appareil portatif"))
            gameDao.insertWordPair(WordPairEntity(categoryId = techId.toInt(), wordEn = "Internet", wordAr = "إنترنت", wordFr = "Internet", hintEn = "Global network", hintAr = "شبكة عالمية", hintFr = "Réseau mondial"))
            gameDao.insertWordPair(WordPairEntity(categoryId = techId.toInt(), wordEn = "Robot", wordAr = "روبوت", wordFr = "Robot", hintEn = "Artificial machine", hintAr = "آلة اصطناعية", hintFr = "Machine artificielle"))
            gameDao.insertWordPair(WordPairEntity(categoryId = techId.toInt(), wordEn = "Computer", wordAr = "كمبيوتر", wordFr = "Ordinateur", hintEn = "Desktop machine", hintAr = "جهاز مكتبي", hintFr = "Ordinateur de bureau"))
            gameDao.insertWordPair(WordPairEntity(categoryId = techId.toInt(), wordEn = "Drone", wordAr = "طائرة مسيرة", wordFr = "Drone", hintEn = "Flying camera", hintAr = "كاميرا طائرة", hintFr = "Caméra volante"))

            // Sports (رياضة)
            val sportsId = gameDao.insertCategory(CategoryEntity(nameEn = "Sports", nameAr = "رياضة", nameFr = "Sports", emoji = "⚽"))
            gameDao.insertWordPair(WordPairEntity(categoryId = sportsId.toInt(), wordEn = "Football", wordAr = "كرة القدم", wordFr = "Football", hintEn = "Played with a round ball", hintAr = "تلعب بكرة دائرية", hintFr = "Joué avec un ballon rond"))
            gameDao.insertWordPair(WordPairEntity(categoryId = sportsId.toInt(), wordEn = "Basketball", wordAr = "كرة السلة", wordFr = "Basketball", hintEn = "Dribbling and high hoops", hintAr = "المراوغة والأطواق العالية", hintFr = "Dribbles et paniers hauts"))
            gameDao.insertWordPair(WordPairEntity(categoryId = sportsId.toInt(), wordEn = "Tennis", wordAr = "كرة المضرب", wordFr = "Tennis", hintEn = "Yellow ball and rackets", hintAr = "كرة صفراء ومضارب", hintFr = "Balle jaune et raquettes"))
            gameDao.insertWordPair(WordPairEntity(categoryId = sportsId.toInt(), wordEn = "Swimming", wordAr = "السباحة", wordFr = "Natation", hintEn = "Moving through water", hintAr = "الحركة عبر الماء", hintFr = "Se déplacer dans l'eau"))
            gameDao.insertWordPair(WordPairEntity(categoryId = sportsId.toInt(), wordEn = "Boxing", wordAr = "الملاكمة", wordFr = "Boxe", hintEn = "Fighting with padded gloves", hintAr = "القتال بقفازات مبطنة", hintFr = "Combat avec des gants rembourrés"))

            // Daily Life (يومية)
            val dailyId = gameDao.insertCategory(CategoryEntity(nameEn = "Daily Life", nameAr = "يومية", nameFr = "Vie Quotidienne", emoji = "☕"))
            gameDao.insertWordPair(WordPairEntity(categoryId = dailyId.toInt(), wordEn = "Coffee", wordAr = "قهوة", wordFr = "Café", hintEn = "Morning energy drink", hintAr = "مشروب طاقة صباحي", hintFr = "Boisson énergisante du matin"))
            gameDao.insertWordPair(WordPairEntity(categoryId = dailyId.toInt(), wordEn = "Bed", wordAr = "سرير", wordFr = "Lit", hintEn = "Furniture for sleeping", hintAr = "أثاث للنوم", hintFr = "Meuble pour dormir"))
            gameDao.insertWordPair(WordPairEntity(categoryId = dailyId.toInt(), wordEn = "Keys", wordAr = "مفاتيح", wordFr = "Clés", hintEn = "Used to open doors", hintAr = "تستخدم لفتح الأبواب", hintFr = "Utilisé pour ouvrir les portes"))
            gameDao.insertWordPair(WordPairEntity(categoryId = dailyId.toInt(), wordEn = "Toothbrush", wordAr = "فرشاة أسنان", wordFr = "Brosse à dents", hintEn = "Cleans your smile", hintAr = "تنظف ابتسامتك", hintFr = "Nettoie votre sourire"))
            gameDao.insertWordPair(WordPairEntity(categoryId = dailyId.toInt(), wordEn = "Mirror", wordAr = "مرآة", wordFr = "Miroir", hintEn = "Reflects your face", hintAr = "تعكس وجهك", hintFr = "Reflète votre visage"))
            gameDao.insertWordPair(WordPairEntity(categoryId = dailyId.toInt(), wordEn = "Shower", wordAr = "استحمام", wordFr = "Douche", hintEn = "Daily washing under water", hintAr = "الغسيل اليومي تحت الماء", hintFr = "Lavage quotidien sous l'eau"))
        }
    }
}

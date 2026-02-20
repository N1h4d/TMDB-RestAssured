TMDB - RESTASSURED
Bu repository RestAssured ilə yazılmış TMDB Testng layihəsidir.

Başlanğıc Addımları

Repository-ni IntelliJ IDEA üzərindən klonlamaq üçün aşağıdakı addımları izləyin:
 1. IntelliJ IDEA-nı açın
 2. New Project → From Version Control seçin 
 3. Repository URL-ni daxil edin:

https://github.com/<sənin-username>/ST-RESTASSURED.git

 4. Clone düyməsini basın
 
Lazım Olan Kitabxanalar
Layihə Maven ilə idarə olunur. Aşağıdakı dependency-lər pom.xml faylında əlavə olunub:
-RestAssured
-TestNG
-Jackson / Gson (JSON parsing üçün, varsa)
-Hamcrest (Assertions üçün)
Yalnız Maven -> Reload Project etmək yetərlidir.

Yenilikləri Almaq
Yeni dərslər əlavə edildikdə aşağıdakı üsullardan birini istifadə edə bilərsiniz:
IntelliJ IDEA üzərindən: Update Project və ya Git → Pull
Terminal vasitəsilə:
git pull
Qeyd: Repository-ni fork etmisinizsə, dəyişiklikləri upstream repository-dən pull və ya fetch etməlisiniz.
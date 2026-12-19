//Senaryo: Kargo Gönderi Sistemi
//Yerel bir kargo firması üç tür gönderi taşıyor: standart, ekspres ve soğuk zincir (ilaç, gıda).
//Her türün ücreti ve teslim süresi farklı hesaplanıyor, ama hepsinin takip numarası,
//göndereni, alıcısı ve ağırlığı var. Firma ileride yeni türler ekleyecek ve bu sırada mevcut
//hesaplama kodunun değişmesini istemiyor. Bu ödevde arayüz,
//kullanmayacaksınız;
//try-catch ve koleksiyon
//static yalnızca
//public static void main satırında bulunacak
//(kendi
//static alanınızı ya da metodunuzu yazmayın). Gönderileri bir dizide (
//Gonderi[] )
//tutacaksınız.
//1. Soyut
//Gonderi sınıfı
//abstract bir sınıf olacak; doğrudan
//new Gonderi(...) yazılamamalı.
//Page 1 of 8
//Alanlar (hepsi
//private ):
//takipNo (
//String ,
//agirlikKg (
//final ),
//gonderen ,
//alici (
//String ),
//double ). Dört alanın her biri için bir getter yazın (
//getTakipNo() ,
//getGonderen() ,
//getAlici() ,
//getAgirlikKg() ); setter yazmayın.
//Yapıcı dört alanı alacak ve doğrulayacak. Takip numarası
//başlamalı ve tam 8 karakter olmalı (ör.
//null olmamalı,
//"KG" ile
//KG104582 ; ipucu:
//takipNo.startsWith("KG")
//ve
//takipNo.length() == 8 ). Gönderen ve alıcı
//null , boş ya da yalnızca boşluk
//olamaz (
//isBlank() ). Ağırlık 0'dan büyük ve en fazla 50 kg olmalı (50 dahil). Geçersiz
//değerde
//IllegalArgumentException fırlatın.
//İki soyut metot:
//public abstract double ucretHesapla(); ve
//int teslimGunu();
//public abstract
//protected double agirlikUcreti(double kgBasinaUcret) metodu ağırlık × kg
//başına ücreti döndürsün. Alt sınıflar ağırlık alanına değil, bu metoda erişecek.
//Aşırı yükleme (overloading):
//public double ucretHesapla(double
//indirimYuzdesi) metodu parametresiz
//ucretHesapla() 'nın sonucuna indirim
//uygulasın: indirimli ücret =
//ucretHesapla() × (1 − indirimYuzdesi / 100). İndirim 0 ile
//50 arasında olmalı (ikisi de dahil); değilse
//IllegalArgumentException fırlatın.
//Object 'ten gelen
//toString() metodunu ezin: takip no, gönderen, alıcı ve ağırlığı tek
//satırda döndürsün.
//public final void etiketYazdir() metodu takip numarasını, alıcıyı, ücreti ve
//teslim gününü çerçeveli bir etiket gibi yazsın. Bu metot
//onu ezemez.
//2. Alt sınıflar
//Her alt sınıf yapıcısının ilk satırında
//final olduğu için alt sınıflar
//super(...) ile üst sınıfın yapıcısını çağıracak, iki
//soyut metodu
//@Override ile ezecek ve
//toString() 'i
//bilgisini ekleyerek ezecek.
//super.toString() sonucuna kendi
//Page 2 of 8
//Sınıf
//Ek alan ve kuralı
//Ücret (TL)
//Teslim
//günü
//StandartGonderi
//EkspresGonderi
//SogukZincirGonderi
//Ek alan yok
//ayniGun (
//boolean );
//isAyniGun() getter'ı
//minSicaklik (
//int , −25 ile 8
//arası, ikisi de dahil; değilse
//IllegalArgumentException )
//40 + ağırlık × 8
//70 + ağırlık × 12;
//aynı gün ise +50
//60 + ağırlık × 10;
//minSicaklik
//0'dan küçükse +80,
//değilse +40
//Örnek: 2 kg'lık aynı gün ekspres gönderi 70 + 2 × 12 + 50 = 144 TL tutar.
//3.
//Main sınıfı
//1. Programın ilk satırı şu biçimde bir başlık yazdırsın:
//3
//Aynı gün
//ise 0,
//değilse 1
//2
//BPR217 Ödev 2 | Ad Soyad |
//Öğrenci No .
//2. Bir
//Gonderi[] dizisi oluşturun ve içine her türden en az 2 olmak üzere en az 6 gönderi
//koyun. En az bir ekspres gönderi aynı gün olsun.
//3. Tek bir döngüyle her gönderinin etiketini yazdırın. Bu döngüde
//instanceof
//kullanmayın; hangi metodun çalışacağına nesnenin kendisi karar vermeli.
//4. Toplam ciroyu, en pahalı gönderinin takip numarasını ve ortalama teslim gününü
//hesaplayıp yazdırın. Ortalama
//double olmalı (
//int bölmesine dikkat). Dizinin boyutu
//için 6 gibi sabit bir sayı değil
//gonderiler.length kullanın.
//5. Ayrı bir döngüde
//instanceof ve tür dönüşümü (downcast) ile kaç ekspres gönderinin
//aynı gün teslim edileceğini sayın.
//6. Herhangi bir gönderi için
//ucretHesapla(15) ile %15 indirimli ücreti yazdırın.
//7.
//new Gonderi("KG000001", "Ali Kaya", "Ayşe Demir", 2.0) gibi gerçek
//değerlerle yazılmış bir satırı yorum satırı olarak bırakın. Raporda bu satırı açtığınızda
//aldığınız derleme hatasını gösterin, sonra satırı yeniden yorum satırı yapın.
//4. Son adım: yeni bir tür eklemek
//Yukarıdakiler bitip commit'lendikten sonra, ayrı bir commit'te
//UluslararasiGonderi
//sınıfını ekleyin:
//Ek alanlar:
//ulke (
//String , boş olamaz) ve
//gumrukBedeli (
//olabilir). Geçersiz değerde
//double , negatif olamaz; 0
//IllegalArgumentException fırlatın.
//Ücret: 150 + ağırlık × 25 + gümrük bedeli. Teslim günü: 7.
//Page 3 of 8
//2. maddedeki diziye 2 uluslararası gönderi ekleyin.
//Main bölümünün 3., 4. ve 5.
//maddelerindeki döngülere ve hesaplamalara dokunmayın. Program yeni türü de
//doğru hesaplamalı.
//Commit mesajı:
//Uluslararası gönderi türü eklendi .
//Kod kuralları: Anlamlı adlar kullanın (
//g1 , x,
//tmp gibi adlar puan kaybettirir). Her sınıf
//kendi
//.java dosyasında olmalı. Alt sınıflarda üst sınıfın alanlarının kopyasını
//tanımlamayın; ortak olan her şey
//Gonderi 'de kalsın.
public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 2 | eray göğebakan | 250053431");

        Gonderi[] gonderiler = {
            new StandartGonderi("KG104581", "Ali Kaya", "Ayşe Demir", 2.0),
            new StandartGonderi("KG104582", "Mehmet Can", "Zeynep Aydın", 5.5),
            new EkspresGonderi("KG204581", "Elif Yılmaz", "Mert Kaya", 2.0, true),
            new EkspresGonderi("KG204582", "Deniz Eren", "Ece Su", 3.0, false),
            new SogukZincirGonderi("KG304581", "Nova Gıda", "Ankara Hastanesi", 8.0, -5),
            new SogukZincirGonderi("KG304582", "Mavi İlaç", "İzmir Klinik", 4.0, 6),
            new UluslararasiGonderi("KG404581", "Turk Kargo", "John Smith", 10.0, "Almanya", 75.0),
            new UluslararasiGonderi("KG404582", "Ege Export", "Maria Rossi", 6.0, "İtalya", 45.0)
        };

        for (Gonderi gonderi : gonderiler) {
            gonderi.etiketYazdir();
        }

        double toplamCiro = 0;
        Gonderi enPahaliGonderi = gonderiler[0];
        int toplamTeslimGunu = 0;

        for (Gonderi gonderi : gonderiler) {
            double ucret = gonderi.ucretHesapla();
            toplamCiro += ucret;
            toplamTeslimGunu += gonderi.teslimGunu();
            if (ucret > enPahaliGonderi.ucretHesapla()) {
                enPahaliGonderi = gonderi;
            }
        }

        double ortalamaTeslimGunu = (double) toplamTeslimGunu / gonderiler.length;
        System.out.println("Toplam ciro: " + toplamCiro + " TL");
        System.out.println("En pahalı gönderinin takip numarası: " + enPahaliGonderi.getTakipNo());
        System.out.println("Ortalama teslim günü: " + ortalamaTeslimGunu);

        int ayniGunEkspresSayisi = 0;
        for (Gonderi gonderi : gonderiler) {
            if (gonderi instanceof EkspresGonderi) {
                EkspresGonderi ekspresGonderi = (EkspresGonderi) gonderi;
                if (ekspresGonderi.isAyniGun()) {
                    ayniGunEkspresSayisi++;
                }
            }
        }
        System.out.println("Aynı gün teslim edilecek ekspres gönderi sayısı: "
                + ayniGunEkspresSayisi);

        Gonderi indirimliGonderi = gonderiler[0];
        System.out.println("%15 indirimli ücret (" + indirimliGonderi.getTakipNo() + "): "
                + indirimliGonderi.ucretHesapla(15) + " TL");

        // new Gonderi("KG000001", "Ali Kaya", "Ayşe Demir", 2.0);
    }
}
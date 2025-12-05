package app;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class WartegFx extends Application {
    private VBox content;
    private ScrollPane scroll;
    private String currentRegion = "Jakarta";
    private List<MenuItem> menuItems = new ArrayList<>();
    private List<OrderItem> currentOrder = new ArrayList<>();

    static class MenuItem {
        String name;
        double price;
        String category;

        MenuItem(String name, double price, String category) {
            this.name = name;
            this.price = price;
            this.category = category;
        }
    }

    static class OrderItem {
        MenuItem menuItem;
        int quantity;

        OrderItem(MenuItem menuItem, int quantity) {
            this.menuItem = menuItem;
            this.quantity = quantity;
        }

        double getSubtotal() {
            return menuItem.price * quantity;
        }
    }

    @Override
    public void start(Stage primaryStage) {

        primaryStage.setTitle("Restaurant Nusantara");
        initializeMenuItems();

        // DEBUG: cek apakah resource ditemukan
        System.out.println("CHECK logo   = " + getClass().getResource("/images/logo.png"));
        System.out.println("CHECK soto   = " + getClass().getResource("/images/soto_betawi.jpeg"));
        System.out.println("CHECK kerak  = " + getClass().getResource("/images/kerak_telor.jpg"));

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F7F7F7;");

        // HEADER
        VBox header = new VBox(6);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(18, 18, 8, 18));

        ImageView logoView = loadImageView("/images/logo.png", 120, 60);

        Label title = new Label("Nikmati kuliner asli Indonesia");
        title.setFont(Font.font("Segoe UI", 18));

        Label subtitle = new Label("di berbagai daerah!");
        subtitle.setFont(Font.font("Segoe UI", 13));
        subtitle.setStyle("-fx-text-fill: #555;");

        header.getChildren().addAll(logoView, title, subtitle);
        root.setTop(header);

        // CONTENT
        content = new VBox(14);
        content.setPadding(new Insets(12));

        // Inisialisasi scroll DULU sebelum showRegionContent
        scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: transparent;");

        // Baru tampilkan Jakarta sebagai default
        showRegionContent("Jakarta");

        root.setCenter(scroll);

        // FOOTER
        VBox footer = new VBox(4);
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(10));
        footer.setStyle("-fx-background-color: #EFEFEF;");

        footer.getChildren().addAll(
                new Label("Kontak pusat: +62 811-234-567"),
                new Label("tanyaKuliner@kuliner.com"),
                new Label("© 2025 Restaurant Nusantara")
        );

        root.setBottom(footer);

        Scene scene = new Scene(root, 420, 720);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initializeMenuItems() {
        // Menu Jakarta
        menuItems.add(new MenuItem("Soto Betawi", 35000, "Jakarta"));
        menuItems.add(new MenuItem("Kerak Telor", 25000, "Jakarta"));

        // Menu Semarang
        menuItems.add(new MenuItem("Lumpia Semarang", 30000, "Semarang"));
        menuItems.add(new MenuItem("Wingko Babat", 15000, "Semarang"));

        // Menu Madura
        menuItems.add(new MenuItem("Sate Madura", 40000, "Madura"));
        menuItems.add(new MenuItem("Soto Madura", 30000, "Madura"));

        // Menu Riau
        menuItems.add(new MenuItem("Gulai Ikan Patin", 50000, "Riau"));
        menuItems.add(new MenuItem("Lempuk Durian", 35000, "Riau"));

        // Menu Surabaya
        menuItems.add(new MenuItem("Rawon", 25000, "Surabaya"));
        menuItems.add(new MenuItem("Rujak CIngur", 12000, "Surabaya"));

        // Menu Denpasar
        menuItems.add(new MenuItem("Ayam Betutu", 50000, "Denpasar"));
        menuItems.add(new MenuItem("Sate Lilit", 50000, "Denpasar"));

        // Menu Aceh
        menuItems.add(new MenuItem("Mie Aceh", 25000, "Aceh"));
        menuItems.add(new MenuItem("Ayam tangkap", 50000, "Aceh"));

        // Menu Palembang
        menuItems.add(new MenuItem("Pempek", 20000, "Palembang"));
        menuItems.add(new MenuItem("Tekwan", 15000, "Palembang"));

        // Menu Malang
        menuItems.add(new MenuItem("Bakso Malang", 20000, "Malang"));
        menuItems.add(new MenuItem("Orem orem", 20000, "Malang"));

        //Menu Yogyakarta
        menuItems.add(new MenuItem("Gudeg", 30000, "Yogyakarta"));
        menuItems.add(new MenuItem("Bakpia Pathok", 30000, "Yogyakarta"));

        // Menu Minuman
        menuItems.add(new MenuItem("Es Teh Manis", 5000, "Minuman"));
        menuItems.add(new MenuItem("Es Jeruk", 8000, "Minuman"));
        menuItems.add(new MenuItem("Jus Alpukat", 15000, "Minuman"));
    }


    // Method untuk menampilkan konten berdasarkan region
    private void showRegionContent(String region) {
        currentRegion = region;
        content.getChildren().clear();

        Label kotaLabel = new Label(region);
        kotaLabel.setFont(Font.font("Segoe UI", 18));
        kotaLabel.setStyle("-fx-font-weight: bold;");
        content.getChildren().add(kotaLabel);

        // Tambahkan food cards berdasarkan region
        switch (region) {
            case "Jakarta":
                content.getChildren().add(createFoodCard(
                        "/images/soto_betawi.jpeg",
                        "Soto Betawi",
                        "Kuliner khas Jakarta",
                        "+62 812-123-456",
                        "Jl. Sudirman No. 123, Jakarta Pusat",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/kerak_telor.jpg",
                        "Kerak Telor",
                        "Makanan tradisional Betawi",
                        "+62 811-205-999",
                        "Jl. Thamrin No. 45, Jakarta Pusat",
                        "⭐ 5.0"
                ));
                break;

            case "Semarang":
                content.getChildren().add(createFoodCard(
                        "/images/lumpiasmg.jpg",
                        "Lumpia Semarang",
                        "Kuliner khas Semarang",
                        "+62 813-456-789",
                        "Jl. Pemuda No. 88, Semarang",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/wingkobabatjpgsmg.jpg",
                        "Wingko Babat",
                        "Kue tradisional Semarang",
                        "+62 814-567-890",
                        "Jl. Pandanaran No. 22, Semarang",
                        "⭐ 5.0"
                ));
                break;

            case "Madura":
                content.getChildren().add(createFoodCard(
                        "/images/sateMadura.jpg",
                        "Sate Madura",
                        "Kuliner khas Madura",
                        "+62 815-678-901",
                        "Jl. Trunojoyo No. 56, Bangkalan",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/sotomadura.jpg",
                        "Soto Madura",
                        "Soto khas Madura",
                        "+62 816-789-012",
                        "Jl. Raya Pamekasan No. 78, Madura",
                        "⭐ 5.0"
                ));
                break;

            case "Riau":
                content.getChildren().add(createFoodCard(
                        "/images/gulaiikanpatinriau.jpg",
                        "Gulai Ikan Patin",
                        "Kuliner khas Riau",
                        "+62 817-890-123",
                        "Jl. Jendral Sudirman No. 99, Pekanbaru",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/lempukdurianriau.jpg",
                        "Lempuk Durian",
                        "Makanan manis khas Riau",
                        "+62 818-901-234",
                        "Jl. Riau No. 12, Pekanbaru",
                        "⭐ 5.0"
                ));
                break;

            case "Surabaya":
                content.getChildren().add(createFoodCard(
                        "/images/Rawonsrby.jpg",
                        "Rawon",
                        "Sup daging berwarna hitam dari kluwek dengan aroma kuat dan gurih",
                        "+62 817-890-123",
                        "Lotus Regency, Jl. Ketintang Baru Sel. I No.15, Ketintang, Kec. Gayungan, Surabaya, Jawa Timur 60235",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/RujakCingursrby.jpg",
                        "Rujak Cingur",
                        "Rujak dengan irisan moncong sapi, sayuran, dan bumbu petis",
                        "+62 896 8739 1222",
                        "Jl. Genteng Durasim No.29 001, RT.001/RW.05, Genteng, Kec. Genteng",
                        "⭐ 5.0"
                ));
                break;

            case "Denpasar":
                content.getChildren().add(createFoodCard(
                        "/images/AyamBetutuBl.jpg",
                        "Ayam Betutu",
                        "Ayam berbumbu base genep, dimasak lama hingga sangat empuk dan pedas-aromatik",
                        "+62 817-890-123",
                        "Jl. Merdeka No.88 No.5, Sumerta Kelod, Kec. Denpasar Tim., Kota Denpasar",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/Satelilitbl.jpg",
                        "Sate Lilit",
                        "Sate dari daging cincang berbumbu kelapa, dililitkan pada serai atau bambu",
                        "+62 818-901-234",
                        "Nuansa Anyelir II, Sumerta, Kec. Denpasar Tim., Kota Denpasar, Bali 80239",
                        "⭐ 5.0"
                ));
                break;

            case "Aceh":
                content.getChildren().add(createFoodCard(
                        "/images/MieAceh.jpg",
                        "Mie Aceh",
                        "Mie kuning tebal berbumbu kari kuat, biasanya dengan daging atau seafood",
                        "+62 817-890-123",
                        "Jl. T. Panglima Polem No.81 82Peunayong, Peunayong, Kusalam, Kota Banda",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/AyamTangkapach.jpg",
                        "Ayam Tangkap",
                        "Ayam goreng potong kecil dengan daun kari, pandan, dan rempah yang digoreng renyah",
                        "+62 818-901-234",
                        "Jl. Ring Road No.96, Blang Cut, Kec. Lueng Bata, Kota Banda Aceh, Aceh 23127",
                        "⭐ 5.0"
                ));
                        break;

            case "Palembang":
                content.getChildren().add(createFoodCard(
                        "/images/PempekPlmbg.jpg",
                        "Pempek",
                        "Olahan ikan dan tepung yang digoreng atau direbus, disajikan dengan kuah cuko",
                        "+62 817-890-123",
                        "Jl. Dr. Mr. Mohd Hasan No.56, Sukadamai, Kec. Lueng Bata, Kota Banda Aceh, Aceh 23127",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/TekwanPlmbg.jpg",
                        "Tekwann",
                        "Sup bakso ikan kecil dengan jamur, bengkoang, dan kuah bening gurih",
                        "+62 818-901-234",
                        "Jl. TM Pahlawan No.13, Ateuk Pahlawan, Kec. Baiturrahman, Kota Banda Aceh, Aceh 23127",
                        "⭐ 5.0"
                ));
                        break;

            case "Malang":
                content.getChildren().add(createFoodCard(
                        "/images/BaksoMalang.jpg",
                        "Bakso Malang",
                        "Bakso daging dengan tahu, siomay, pangsit, dan kuah ringan",
                        "+62 817-890-123",
                        "Jl. Raya Gempol - Malang No.5, Rampal Celaket, Kec. Klojen, Kota Malang, Jawa Timur 65111",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/Orem Orem Malang.jpg",
                        "Orem Orem",
                        "Potongan tempe dan ayam dalam kuah santan yang gurih dan ringan",
                        "+62 818-901-234",
                        "Jl. Terusan Dieng No.4-6, Pisang Candi, Kec. Sukun, Kota Malang, Jawa Timur 65146",
                        "⭐ 5.0"
                ));
                        break;

            case "Yogyakarta":
                content.getChildren().add(createFoodCard(
                        "/images/GudegJogja.jpg",
                        "Gudeg",
                        "Nangka muda dimasak manis dengan santan dan gula, disajikan dengan ayam dan krecek",
                        "+62 817-890-123",
                        "Notoprajan, Ngampilan, Kota Yogyakarta, Daerah Istimewa Yogyakarta 55142",
                        "⭐ 5.0"
                ));
                content.getChildren().add(createFoodCard(
                        "/images/BakpiaJogja.jpg",
                        "Bakpia Pathok",
                        "Kue isi kacang hijau atau varian lain dengan kulit tipis panggang",
                        "+62 818-901-234",
                        "Ngampilan, Kota Yogyakarta, Daerah Istimewa Yogyakarta 55261",
                        "⭐ 5.0"
                ));
                        break;

            default:
                Label infoLabel = new Label("Konten untuk " + region + " akan segera hadir!");
                infoLabel.setFont(Font.font("Segoe UI", 14));
                infoLabel.setStyle("-fx-text-fill: #666;");
                content.getChildren().add(infoLabel);
                break;

        }

        // DAERAH LAIN,
        Label otherCitiesTitle = new Label("Daerah lain");
        otherCitiesTitle.setFont(Font.font("Segoe UI", 16));
        otherCitiesTitle.setPadding(new Insets(10, 0, 0, 0));

        //Membuat Button clickalbe
        VBox cities = new VBox(11);
        cities.getChildren().addAll(
                makeClickableCity("Jakarta"),
                makeClickableCity("Semarang"),
                makeClickableCity("Madura"),
                makeClickableCity("Riau"),
                makeClickableCity("Surabaya"),
                makeClickableCity("Denpasar"),
                makeClickableCity("Aceh"),
                makeClickableCity("Palembang"),
                makeClickableCity("Malang"),
                makeClickableCity("Yogyakarta")
        );

        content.getChildren().addAll(otherCitiesTitle, cities);

        // Scroll ke atas setelah ganti region
        scroll.setVvalue(0);
    }

    // Method untuk membuat kota yang bisa diklik (Button Kota)
    private Button makeClickableCity(String name) {
        Button btn = new Button(name);
        btn.setFont(Font.font("Segoe UI", 14));
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #333; " +
                "-fx-cursor: hand; -fx-border-width: 0; -fx-padding: 5 0 5 0; " +
                "-fx-alignment: center-left;");
        btn.setMaxWidth(Double.MAX_VALUE);

        // Hover effect
        btn.setOnMouseEntered(e ->
                btn.setStyle("-fx-background-color: #E8F5E9; -fx-text-fill: #4CAF50; " +
                        "-fx-cursor: hand; -fx-border-width: 0; -fx-padding: 5 0 5 0; " +
                        "-fx-alignment: center-left; -fx-font-weight: bold;")
        );
        btn.setOnMouseExited(e ->
                btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #333; " +
                        "-fx-cursor: hand; -fx-border-width: 0; -fx-padding: 5 0 5 0; " +
                        "-fx-alignment: center-left;")
        );

        // Click handler
        btn.setOnAction(e -> showRegionContent(name));

        return btn;
    }

    //Food Card
    private HBox createFoodCard(String imagePath, String name, String desc, String phone, String address, String rating) {
        HBox card = new HBox(12);
        card.setPadding(new Insets(15));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 15; "
                + "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0, 0.1), 10, 0, 0, 3);" + "fx-cursor: hand");

        // Hover effect
        card.setOnMouseEntered(e ->
                card.setStyle("-fx-background-color: white; -fx-background-radius: 15; " +
                        "-fx-effect: dropshadow(two-pass-box, rgba(255,107,53,0.3), 15, 0, 0, 5); " +
                        "-fx-cursor: hand; -fx-scale-x: 1.02; -fx-scale-y: 1.02;")
        );
        card.setOnMouseExited(e ->
                card.setStyle("-fx-background-color: white; -fx-background-radius: 15; " +
                        "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 3); " +
                        "-fx-cursor: hand;")
        );

        // Image dengan styling modern
        VBox imageContainer = new VBox();
        imageContainer.setAlignment(Pos.CENTER);
        imageContainer.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 12;");
        imageContainer.setPadding(new Insets(5));

        ImageView img = loadImageView(imagePath, 100, 100);
        img.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 2);");
        imageContainer.getChildren().add(img);

        // Info section
        VBox info = new VBox(8);
        HBox.setHgrow(info, Priority.ALWAYS);

        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        nameLabel.setStyle("-fx-text-fill: #2C3E50;");

        Label ratingLabel = new Label(rating);
        ratingLabel.setFont(Font.font("Segoe UI", 11));
        ratingLabel.setStyle("-fx-text-fill: #F39C12; -fx-font-weight: bold;");

        Label descLabel = new Label(desc);
        descLabel.setFont(Font.font("Segoe UI", 12));
        descLabel.setStyle("-fx-text-fill: #7F8C8D;");
        descLabel.setWrapText(true);

        Label phoneLabel = new Label("📞 " + phone);
        phoneLabel.setFont(Font.font("Segoe UI", 11));
        phoneLabel.setStyle("-fx-text-fill: #34495E;");

        info.getChildren().addAll(nameLabel, ratingLabel, descLabel, phoneLabel);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        info.getChildren().add(spacer);

        // Action buttons
        HBox btns = new HBox(8);
        btns.setAlignment(Pos.CENTER_RIGHT);

        Button mapsBtn = new Button("📍 Maps");
        mapsBtn.setStyle("-fx-background-color: #27AE60; -fx-text-fill: white; " +
                "-fx-cursor: hand; -fx-background-radius: 8; -fx-padding: 8 16; " +
                "-fx-font-weight: bold; -fx-font-size: 12;");
        mapsBtn.setOnAction(e -> showMapsPage(name, address, phone));

        Button orderBtn = new Button("🛒 Order");
        orderBtn.setStyle("-fx-background-color: #FF6B35; -fx-text-fill: white; " +
                "-fx-cursor: hand; -fx-background-radius: 8; -fx-padding: 8 16; " +
                "-fx-font-weight: bold; -fx-font-size: 12;");
        orderBtn.setOnAction(e -> showOrderPage(name, address, phone));

        // Button hover effects
        addButtonHoverEffect(mapsBtn, "#27AE60", "#229954");
        addButtonHoverEffect(orderBtn, "#FF6B35", "#E85A2A");

        btns.getChildren().addAll(mapsBtn, orderBtn);
        info.getChildren().add(btns);

        card.getChildren().addAll(imageContainer, info);
        return card;
    }

    private void addButtonHoverEffect(Button btn, String normalColor, String hoverColor) {
        btn.setOnMouseEntered(e ->
                btn.setStyle(btn.getStyle().replace(normalColor, hoverColor) +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);")
        );
        btn.setOnMouseExited(e ->
                btn.setStyle(btn.getStyle().replace(hoverColor, normalColor).replace(
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);", ""))
        );
    }

    private Button makeClickableCity(String name, String emoji) {
        HBox container = new HBox(10);
        container.setAlignment(Pos.CENTER_LEFT);
        container.setPadding(new Insets(12));
        container.setStyle("-fx-background-color: #F8F9FA; -fx-background-radius: 10; " +
                "-fx-cursor: hand; -fx-border-color: transparent; -fx-border-width: 2; " +
                "-fx-border-radius: 10;");

        Label emojiLabel = new Label(emoji);
        emojiLabel.setFont(Font.font(20));

        Label cityLabel = new Label(name);
        cityLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        cityLabel.setStyle("-fx-text-fill: #2C3E50;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label arrow = new Label("→");
        arrow.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        arrow.setStyle("-fx-text-fill: #95A5A6;");

        container.getChildren().addAll(emojiLabel, cityLabel, spacer, arrow);

        Button btn = new Button();
        btn.setGraphic(container);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setStyle("-fx-background-color: transparent; -fx-border-width: 0; -fx-padding: 0;");

        btn.setOnMouseEntered(e ->
                container.setStyle("-fx-background-color: #E8F5E9; -fx-background-radius: 10; " +
                        "-fx-cursor: hand; -fx-border-color: #4CAF50; -fx-border-width: 2; " +
                        "-fx-border-radius: 10;")
        );
        btn.setOnMouseExited(e ->
                container.setStyle("-fx-background-color: #F8F9FA; -fx-background-radius: 10; " +
                        "-fx-cursor: hand; -fx-border-color: transparent; -fx-border-width: 2; " +
                        "-fx-border-radius: 10;")
        );

        btn.setOnAction(e -> showRegionContent(name));
        return btn;
    }

    private Label makeNonClickableCity(String text) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Segoe UI", FontWeight.LIGHT, 13));
        lbl.setStyle("-fx-text-fill: #95A5A6; -fx-padding: 8; -fx-font-style: italic;");
        return lbl;
    }

    private void showMapsPage(String restoName, String address, String phone) {
        content.getChildren().clear();

        Button backBtn = createBackButton("#27AE60");
        backBtn.setOnAction(e -> showRegionContent(currentRegion));

        Label pageTitle = new Label("📍 Lokasi Restaurant");
        pageTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        pageTitle.setStyle("-fx-text-fill: #2C3E50;");

        VBox infoBox = new VBox(12);
        infoBox.setPadding(new Insets(20));
        infoBox.setStyle("-fx-background-color: white; -fx-background-radius: 15; " +
                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 3);");

        Label restoNameLabel = new Label(restoName);
        restoNameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        restoNameLabel.setStyle("-fx-text-fill: #2C3E50;");

        Label addressLabel = new Label("📍 " + address);
        addressLabel.setFont(Font.font("Segoe UI", 14));
        addressLabel.setStyle("-fx-text-fill: #555;");
        addressLabel.setWrapText(true);

        Label phoneLabel = new Label("📞 " + phone);
        phoneLabel.setFont(Font.font("Segoe UI", 14));
        phoneLabel.setStyle("-fx-text-fill: #555;");

        infoBox.getChildren().addAll(restoNameLabel, addressLabel, phoneLabel);

        // Placeholder Map
        VBox mapPlaceholder = new VBox();
        mapPlaceholder.setPrefHeight(250);
        mapPlaceholder.setAlignment(Pos.CENTER);
        mapPlaceholder.setStyle("-fx-background-color: #E0E0E0; -fx-background-radius: 10; " +
                "-fx-border-color: #BDBDBD; -fx-border-width: 2; -fx-border-radius: 10;");

        Label mapLabel = new Label("🗺 Peta Lokasi\n(Google Maps)");
        mapLabel.setFont(Font.font("Segoe UI", 16));
        mapLabel.setStyle("-fx-text-fill: #666; -fx-text-alignment: center;");
        mapLabel.setAlignment(Pos.CENTER);

        mapPlaceholder.getChildren().add(mapLabel);

        HBox buttonBox = new HBox(10);

        // Tombol navigasi
        Button copyButton = new Button("Copy Alamat");
        copyButton.setPrefWidth(190);
        styleActionButton(copyButton, "#3498DB", "#2980B9");
        copyButton.setOnAction(e -> {
            javafx.scene.input.Clipboard clipboard = javafx.scene.input.Clipboard.getSystemClipboard();
            javafx.scene.input.ClipboardContent clipContent = new javafx.scene.input.ClipboardContent();
            clipContent.putString(address);
            clipboard.setContent(clipContent);
            showSuccessAlert("Alamat berhasil disalin!");
        });


        Button openMapsBtn = new Button("Buka di Google Maps");
        openMapsBtn.setPrefWidth(190);
        styleActionButton(openMapsBtn, "#27AE60", "#229954");
        openMapsBtn.setOnAction(e -> {
            try {
                String encodedAddress = java.net.URLEncoder.encode(address,
                        java.nio.charset.StandardCharsets.UTF_8);
                String mapsUrl = "https://www.google.com/maps/search/?api=1&query=" + encodedAddress;
                java.awt.Desktop.getDesktop().browse(new java.net.URI(mapsUrl));
            } catch (Exception ex) {
                showErrorAlert("Tidak dapat membuka Maps");
            }
        });

        buttonBox.getChildren().addAll(copyButton, openMapsBtn);
        content.getChildren().addAll(backBtn, pageTitle, infoBox, mapPlaceholder, openMapsBtn, copyButton);
        scroll.setVvalue(0);
    }

    // Halaman Order
    private void showOrderPage(String restoName, String address, String phone) {
        currentOrder.clear();
        content.getChildren().clear();


        // Tombol kembali
        Button backBtn = createBackButton("FF6B35");
        backBtn.setOnAction(e -> showRegionContent(currentRegion));

        Label pageTitle = new Label("Form Pemesanan");
        pageTitle.setFont(Font.font("Segoe UI", 20));
        pageTitle.setStyle("-fx-font-weight: bold;");

        // Info restaurant
        VBox restoInfo = new VBox(8);
        restoInfo.setPadding(new Insets(12));
        restoInfo.setStyle("-fx-background-color: #FFF3E0; -fx-background-radius: 8; " +
                "-fx-border-color: #FF9800; -fx-border-width: 2; -fx-border-radius: 8;");

        Label restoNameLabel = new Label(restoName);
        restoNameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        restoNameLabel.setStyle("-fx-text-fill: #E65100;");

        Label addressLabel = new Label("📍 " + address);
        addressLabel.setFont(Font.font("Segoe UI", 12));
        addressLabel.setWrapText(true);
        addressLabel.setStyle("-fx-text-fill: #F57C00;");

        Label phoneLabel = new Label("📞 " + phone);
        phoneLabel.setFont(Font.font("Segoe UI", 12));
        phoneLabel.setStyle("-fx-text-fill: #F57C00;");

        restoInfo.getChildren().addAll(restoNameLabel, addressLabel, phoneLabel);

        // Form Data Pemesan
        VBox formBox = createStyledBox("👤 Data Pemesan");

        TextField nameField = createStyledTextField("Masukkan nama lengkap Anda");
        TextField phoneField = createStyledTextField("Contoh: 081234567890");
        TextArea addressArea = createStyledTextArea("Masukkan alamat lengkap pengiriman");

        formBox.getChildren().addAll(
                createFieldLabel("Nama Pemesan:"), nameField,
                createFieldLabel("Nomor Telepon:"), phoneField,
                createFieldLabel("Alamat Pengiriman:"), addressArea
        );

        // Menu Selection
        VBox menuBox = createStyledBox("🍽 Pilih Menu");
        VBox menuListBox = new VBox(10);

        for (MenuItem item : menuItems) { //memeriksa setiap menu dalam database lokal
            if (item.category.equals(currentRegion) || item.category.equals("Minuman")) { //Ambil semua item yang kategorinya sama dengan kota/region yang dipilih
                menuListBox.getChildren().add(createEnhancedMenuItemSelector(item)); //Jika item memenuhi syarat → ditambahkan ke UI
            }
        }

        ScrollPane menuScroll = new ScrollPane(menuListBox);
        menuScroll.setFitToWidth(true);
        menuScroll.setPrefHeight(220);
        menuScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        menuBox.getChildren().add(menuScroll);

        // Catatan
        VBox notesBox = createStyledBox("📝 Catatan Tambahan (Opsional)");
        TextArea notesArea = createStyledTextArea("Ex. Tambahin pedesnya yaa.");
        notesBox.getChildren().add(notesArea);

        // Submit Button
        Button submitBtn = new Button("✅ Buat Pesanan & Lihat Struk");
        submitBtn.setPrefWidth(Double.MAX_VALUE);
        styleActionButton(submitBtn, "#FF6B35", "#E85A2A");
        submitBtn.setStyle(submitBtn.getStyle() + "-fx-font-size: 15px; -fx-padding: 15;");

        submitBtn.setOnAction(e -> {
            //phone tanpa huruf
            String hp = phoneField.getText().trim();

            if (!hp.matches("\\d+")) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Nomor telepon tidak valid");
                alert.setContentText("Harap isi nomor telepon dengan angka saja.");
                alert.showAndWait();
                return; // hentikan proses pembuatan pesanan / struk
            }

            if (nameField.getText().trim().isEmpty() || phoneField.getText().trim().isEmpty() ||
                    addressArea.getText().trim().isEmpty() || currentOrder.isEmpty()) {
                showWarningAlert("Pastikan semua data terisi dan minimal 1 menu dipilih!");
            } else {
                showReceiptPage(nameField.getText(), phoneField.getText(),
                        addressArea.getText(), notesArea.getText(),
                        restoName, address, phone);
            }
        });

        content.getChildren().addAll(backBtn, pageTitle, restoInfo, formBox,
                menuBox, notesBox, submitBtn);
        scroll.setVvalue(0);
    }

    private HBox createEnhancedMenuItemSelector(MenuItem item) {
        HBox box = new HBox(12);
        box.setPadding(new Insets(12));
        box.setAlignment(Pos.CENTER_LEFT);
        box.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                "-fx-border-color: #E0E0E0; -fx-border-width: 2; -fx-border-radius: 10; " +
                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.05), 5, 0, 0, 2);");

        VBox infoBox = new VBox(6);
        HBox.setHgrow(infoBox, Priority.ALWAYS);

        Label nameLabel = new Label(item.name);
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        nameLabel.setStyle("-fx-text-fill: #2C3E50;");

        Label priceLabel = new Label(String.format("Rp %,d", (int)item.price));
        priceLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        priceLabel.setStyle("-fx-text-fill: #FF6B35;");

        infoBox.getChildren().addAll(nameLabel, priceLabel);

        Spinner<Integer> qtySpinner = new Spinner<>(0, 20, 0);
        qtySpinner.setPrefWidth(90);
        qtySpinner.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        qtySpinner.setEditable(true);

        qtySpinner.valueProperty().addListener((obs, oldVal, newVal) -> {
            OrderItem existing = null;
            for (OrderItem oi : currentOrder) {
                if (oi.menuItem == item) {
                    existing = oi;
                    break;
                }
            }

            if (newVal > 0) {
                if (existing != null) {
                    existing.quantity = newVal;
                } else {
                    currentOrder.add(new OrderItem(item, newVal));
                }
                box.setStyle("-fx-background-color: #E8F5E9; -fx-background-radius: 10; " +
                        "-fx-border-color: #4CAF50; -fx-border-width: 2; -fx-border-radius: 10; " +
                        "-fx-effect: dropshadow(two-pass-box, rgba(76,175,80,0.3), 8, 0, 0, 2);");
            } else {
                if (existing != null) {
                    currentOrder.remove(existing);
                }
                box.setStyle("-fx-background-color: white; -fx-background-radius: 10; " +
                        "-fx-border-color: #E0E0E0; -fx-border-width: 2; -fx-border-radius: 10; " +
                        "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.05), 5, 0, 0, 2);");
            }
        });

        box.getChildren().addAll(infoBox, qtySpinner);
        return box;
    }

    private void showReceiptPage(String customerName, String customerPhone,
                                 String customerAddress, String notes,
                                 String restoName, String restoAddress, String restoPhone) {
        content.getChildren().clear();

        Button backBtn = createBackButton("#4CAF50");
        backBtn.setText("← Kembali ke Beranda");
        backBtn.setOnAction(e -> showRegionContent(currentRegion));

        // STRUK CONTAINER
        VBox receiptBox = new VBox(18);
        receiptBox.setPadding(new Insets(25));
        receiptBox.setStyle("-fx-background-color: white; -fx-background-radius: 15; " +
                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.2), 15, 0, 0, 5); " +
                "-fx-border-color: #FF6B35; -fx-border-width: 3; -fx-border-radius: 15;");

        // HEADER STRUK
        VBox headerBox = new VBox(10);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.setStyle("-fx-border-color: #E0E0E0; -fx-border-width: 0 0 3 0; " +
                "-fx-padding: 0 0 15 0;");

        Label receiptIcon = new Label("🧾");
        receiptIcon.setFont(Font.font(40));

        Label receiptTitle = new Label("STRUK PEMESANAN");
        receiptTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        receiptTitle.setStyle("-fx-text-fill: #FF6B35;");

        Label restoNameStruk = new Label(restoName);
        restoNameStruk.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        restoNameStruk.setStyle("-fx-text-fill: #2C3E50;");

        Label restoAddressStruk = new Label(restoAddress);
        restoAddressStruk.setFont(Font.font("Segoe UI", 11));
        restoAddressStruk.setWrapText(true);
        restoAddressStruk.setAlignment(Pos.CENTER);
        restoAddressStruk.setStyle("-fx-text-fill: #7F8C8D;");

        Label restoPhoneStruk = new Label("Telp: " + restoPhone);
        restoPhoneStruk.setFont(Font.font("Segoe UI", 11));
        restoPhoneStruk.setStyle("-fx-text-fill: #7F8C8D;");

        String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        Label dateLabel = new Label("📅 " + dateTime);
        dateLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 11));
        dateLabel.setStyle("-fx-text-fill: #95A5A6;");

        headerBox.getChildren().addAll(receiptIcon, receiptTitle, restoNameStruk,
                restoAddressStruk, restoPhoneStruk, dateLabel);

        // DATA PEMESAN
        VBox customerBox = new VBox(8);
        customerBox.setPadding(new Insets(15, 0, 15, 0));
        customerBox.setStyle("-fx-border-color: #E0E0E0; -fx-border-width: 0 0 2 0;");

        Label customerTitle = new Label("👤 DATA PEMESAN");
        customerTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        customerTitle.setStyle("-fx-text-fill: #2C3E50;");

        Label nameInfo = new Label("Nama: " + customerName);
        nameInfo.setFont(Font.font("Segoe UI", 12));
        nameInfo.setStyle("-fx-text-fill: #34495E;");

        Label phoneInfo = new Label("Telepon: " + customerPhone);
        phoneInfo.setFont(Font.font("Segoe UI", 12));
        phoneInfo.setStyle("-fx-text-fill: #34495E;");

        Label addressInfo = new Label("Alamat: " + customerAddress);
        addressInfo.setFont(Font.font("Segoe UI", 12));
        addressInfo.setWrapText(true);
        addressInfo.setStyle("-fx-text-fill: #34495E;");

        customerBox.getChildren().addAll(customerTitle, nameInfo, phoneInfo, addressInfo);

        // DAFTAR PESANAN
        VBox orderBox = new VBox(10);
        orderBox.setPadding(new Insets(15, 0, 15, 0));
        orderBox.setStyle("-fx-border-color: #E0E0E0; -fx-border-width: 0 0 2 0;");

        Label orderTitle = new Label("🍽 RINCIAN PESANAN");
        orderTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        orderTitle.setStyle("-fx-text-fill: #2C3E50;");
        orderBox.getChildren().add(orderTitle);

        // Header tabel
        HBox tableHeader = new HBox(8);
        tableHeader.setStyle("-fx-background-color: #F8F9FA; -fx-padding: 8; -fx-background-radius: 5;");

        Label headerItem = new Label("Item");
        headerItem.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        headerItem.setPrefWidth(140);

        Label headerQty = new Label("Qty");
        headerQty.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        headerQty.setPrefWidth(35);
        headerQty.setAlignment(Pos.CENTER);

        Label headerPrice = new Label("Harga");
        headerPrice.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        headerPrice.setPrefWidth(75);
        headerPrice.setAlignment(Pos.CENTER_RIGHT);

        Label headerTotal = new Label("Total");
        headerTotal.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        headerTotal.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(headerTotal, Priority.ALWAYS);

        tableHeader.getChildren().addAll(headerItem, headerQty, headerPrice, headerTotal);
        orderBox.getChildren().add(tableHeader);

        double subtotal = 0;
        for (OrderItem oi : currentOrder) { //Untuk setiap item dalam keranjang, buat 1 baris tampilan
            HBox itemRow = new HBox(8); //Membuat wadah baris
            itemRow.setPadding(new Insets(5, 0, 5, 0));

            Label itemName = new Label(oi.menuItem.name);
            itemName.setFont(Font.font("Segoe UI", 12));
            itemName.setPrefWidth(140);
            itemName.setStyle("-fx-text-fill: #2C3E50;");

            Label itemQty = new Label(String.valueOf(oi.quantity));
            itemQty.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
            itemQty.setPrefWidth(35);
            itemQty.setAlignment(Pos.CENTER);
            itemQty.setStyle("-fx-text-fill: #3498DB;");

            Label itemPrice = new Label(String.format("Rp %,d", (int)oi.menuItem.price));
            itemPrice.setFont(Font.font("Segoe UI", 11));
            itemPrice.setPrefWidth(75);
            itemPrice.setAlignment(Pos.CENTER_RIGHT);
            itemPrice.setStyle("-fx-text-fill: #7F8C8D;");

            Label itemSubtotal = new Label(String.format("Rp %,d", (int)oi.getSubtotal()));
            itemSubtotal.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
            itemSubtotal.setAlignment(Pos.CENTER_RIGHT);
            itemSubtotal.setStyle("-fx-text-fill: #27AE60;");
            HBox.setHgrow(itemSubtotal, Priority.ALWAYS);

            itemRow.getChildren().addAll(itemName, itemQty, itemPrice, itemSubtotal);
            orderBox.getChildren().add(itemRow);

            subtotal += oi.getSubtotal();
        }

        // TOTAL & BIAYA
        VBox totalBox = new VBox(8);
        totalBox.setPadding(new Insets(15, 0, 15, 0));
        totalBox.setStyle("-fx-border-color: #E0E0E0; -fx-border-width: 0 0 3 0;");

        double ongkir = 10000; //biaya ongkir
        double pajak = subtotal * 0.10; //pajak 10%
        double total = subtotal + ongkir + pajak;  //total harga pesanan

        totalBox.getChildren().addAll(
                createTotalRow("Subtotal:", subtotal, false),
                createTotalRow("Ongkos Kirim:", ongkir, false),
                createTotalRow("Pajak (10%):", pajak, false)
        );

        // Total dengan highlight
        HBox totalRow = new HBox(10);
        totalRow.setPadding(new Insets(10, 0, 0, 0));
        totalRow.setStyle("-fx-background-color: #FFF3E0; -fx-padding: 12; -fx-background-radius: 8;");

        Label totalLabel = new Label("💰 TOTAL PEMBAYARAN:");
        totalLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        totalLabel.setStyle("-fx-text-fill: #E65100;");
        HBox.setHgrow(totalLabel, Priority.ALWAYS);

        Label totalAmount = new Label(String.format("Rp %,d", (int)total));
        totalAmount.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        totalAmount.setStyle("-fx-text-fill: #FF6B35;");
        totalAmount.setAlignment(Pos.CENTER_RIGHT);

        totalRow.getChildren().addAll(totalLabel, totalAmount);
        totalBox.getChildren().add(totalRow);

        // CATATAN
        if (!notes.trim().isEmpty()) {
            VBox notesBox = new VBox(8);
            notesBox.setPadding(new Insets(15, 12, 15, 12));
            notesBox.setStyle("-fx-background-color: #FFFDE7; -fx-background-radius: 8; " +
                    "-fx-border-color: #FBC02D; -fx-border-width: 1; -fx-border-radius: 8;");

            Label notesTitle = new Label("📝 CATATAN:");
            notesTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
            notesTitle.setStyle("-fx-text-fill: #F57F17;");

            Label notesContent = new Label(notes);
            notesContent.setFont(Font.font("Segoe UI", 11));
            notesContent.setWrapText(true);
            notesContent.setStyle("-fx-text-fill: #F9A825; -fx-font-style: italic;");

            notesBox.getChildren().addAll(notesTitle, notesContent);
            receiptBox.getChildren().add(notesBox);
        }

        // FOOTER STRUK
        VBox footerBox = new VBox(10);
        footerBox.setAlignment(Pos.CENTER);
        footerBox.setPadding(new Insets(15, 0, 0, 0));

        Label thankYou = new Label("✨ Terima Kasih Atas Pesanan Anda! ✨");
        thankYou.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        thankYou.setStyle("-fx-text-fill: #27AE60;");

        Label info = new Label("Pesanan akan segera diproses dan dikirim");
        info.setFont(Font.font("Segoe UI", 11));
        info.setStyle("-fx-text-fill: #95A5A6;");

        String orderNumber = "ORD-" + System.currentTimeMillis() % 100000;
        Label orderNo = new Label("No. Pesanan: " + orderNumber);
        orderNo.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));
        orderNo.setStyle("-fx-text-fill: #3498DB;");

        footerBox.getChildren().addAll(thankYou, info, orderNo);

        receiptBox.getChildren().addAll(headerBox, customerBox, orderBox, totalBox, footerBox);

        // TOMBOL AKSI
        HBox actionButtons = new HBox(12);
        actionButtons.setAlignment(Pos.CENTER);
        actionButtons.setPadding(new Insets(18, 0, 0, 0));

        Button printBtn = new Button("🖨 Cetak Struk");
        printBtn.setPrefWidth(190);
        styleActionButton(printBtn, "#3498DB", "#2980B9");
        printBtn.setOnAction(e -> showSuccessAlert("Struk siap dicetak!\n\nNo. Order: " + orderNumber));

        Button newOrderBtn = new Button("🍽 Pesan Lagi");
        newOrderBtn.setPrefWidth(190);
        styleActionButton(newOrderBtn, "#FF6B35", "#E85A2A");
        newOrderBtn.setOnAction(e -> showRegionContent(currentRegion));

        actionButtons.getChildren().addAll(printBtn, newOrderBtn);

        content.getChildren().addAll(backBtn, receiptBox, actionButtons);
        scroll.setVvalue(0);
    }

    // ===== HELPER METHODS =====

    private Button createBackButton(String color) {
        Button btn = new Button("← Kembali");
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: " + color + "; " +
                "-fx-cursor: hand; -fx-border-width: 0; -fx-padding: 8;");
        btn.setOnMouseEntered(e ->
                btn.setStyle("-fx-background-color: rgba(0,0,0,0.05); -fx-text-fill: " + color + "; " +
                        "-fx-cursor: hand; -fx-border-width: 0; -fx-padding: 8; " +
                        "-fx-background-radius: 8; -fx-font-weight: bold; -fx-font-size: 14;")
        );
        btn.setOnMouseExited(e ->
                btn.setStyle("-fx-background-color: transparent; -fx-text-fill: " + color + "; " +
                        "-fx-cursor: hand; -fx-border-width: 0; -fx-padding: 8; -fx-font-size: 14;")
        );
        return btn;
    }

    private VBox createStyledBox(String title) {
        VBox box = new VBox(12);
        box.setPadding(new Insets(18));
        box.setStyle("-fx-background-color: white; -fx-background-radius: 12; " +
                "-fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.08), 8, 0, 0, 2);");

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        titleLabel.setStyle("-fx-text-fill: #2C3E50;");
        box.getChildren().add(titleLabel);

        return box;
    }

    private Label createFieldLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 13));
        label.setStyle("-fx-text-fill: #34495E;");
        return label;
    }

    private TextField createStyledTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setStyle("-fx-padding: 12; -fx-font-size: 13; -fx-background-radius: 8; " +
                "-fx-border-color: #BDC3C7; -fx-border-width: 2; -fx-border-radius: 8;");
        field.setOnMouseEntered(e ->
                field.setStyle("-fx-padding: 12; -fx-font-size: 13; -fx-background-radius: 8; " +
                        "-fx-border-color: #3498DB; -fx-border-width: 2; -fx-border-radius: 8;")
        );
        field.setOnMouseExited(e ->
                field.setStyle("-fx-padding: 12; -fx-font-size: 13; -fx-background-radius: 8; " +
                        "-fx-border-color: #BDC3C7; -fx-border-width: 2; -fx-border-radius: 8;")
        );
        return field;
    }

    private TextArea createStyledTextArea(String prompt) {
        TextArea area = new TextArea();
        area.setPromptText(prompt);
        area.setPrefRowCount(3);
        area.setWrapText(true);
        area.setStyle("-fx-padding: 12; -fx-font-size: 13; -fx-background-radius: 8; " +
                "-fx-border-color: #BDC3C7; -fx-border-width: 2; -fx-border-radius: 8;");
        return area;
    }

    private void styleActionButton(Button btn, String normalColor, String hoverColor) {
        btn.setStyle("-fx-background-color: " + normalColor + "; -fx-text-fill: white; " +
                "-fx-cursor: hand; -fx-background-radius: 10; -fx-padding: 12 20; " +
                "-fx-font-weight: bold; -fx-font-size: 13;");
        btn.setOnMouseEntered(e ->
                btn.setStyle("-fx-background-color: " + hoverColor + "; -fx-text-fill: white; " +
                        "-fx-cursor: hand; -fx-background-radius: 10; -fx-padding: 12 20; " +
                        "-fx-font-weight: bold; -fx-font-size: 13; " +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);")
        );
        btn.setOnMouseExited(e ->
                btn.setStyle("-fx-background-color: " + normalColor + "; -fx-text-fill: white; " +
                        "-fx-cursor: hand; -fx-background-radius: 10; -fx-padding: 12 20; " +
                        "-fx-font-weight: bold; -fx-font-size: 13;")
        );
    }

    private HBox createTotalRow(String label, double amount, boolean isBold) {
        HBox row = new HBox(10);

        Label labelText = new Label(label);
        labelText.setFont(Font.font("Segoe UI", isBold ? FontWeight.BOLD : FontWeight.NORMAL, 13));
        labelText.setStyle("-fx-text-fill: #34495E;");
        HBox.setHgrow(labelText, Priority.ALWAYS);

        Label amountText = new Label(String.format("Rp %,d", (int)amount));
        amountText.setFont(Font.font("Segoe UI", isBold ? FontWeight.BOLD : FontWeight.NORMAL, 13));
        amountText.setAlignment(Pos.CENTER_RIGHT);
        amountText.setStyle("-fx-text-fill: " + (isBold ? "#FF6B35" : "#7F8C8D") + ";");

        row.getChildren().addAll(labelText, amountText);
        return row;
    }

    private void showSuccessAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Berhasil");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showWarningAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Perhatian");
        alert.setHeaderText("Data Tidak Lengkap");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Terjadi Kesalahan");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private ImageView loadImageView(String path, int width, int height) {
        try {
            URL resource = getClass().getResource(path);
            if (resource != null) {
                Image img = new Image(resource.toString(), width, height, true, true);
                ImageView iv = new ImageView(img);
                iv.setFitWidth(width);
                iv.setFitHeight(height);
                iv.setPreserveRatio(true);
                return iv;
            }
        } catch (Exception e) {
            System.err.println("Tidak dapat memuat gambar: " + path);
        }

        // Fallback: placeholder dengan gradient
        VBox placeholder = new VBox();
        placeholder.setPrefSize(width, height);
        placeholder.setAlignment(Pos.CENTER);
        placeholder.setStyle("-fx-background-color: linear-gradient(to bottom right, #E0E0E0, #BDBDBD); " +
                "-fx-background-radius: 8;");

        Label iconLabel = new Label("🍽");
        iconLabel.setFont(Font.font(32));
        placeholder.getChildren().add(iconLabel);

        ImageView iv = new ImageView();
        iv.setFitWidth(width);
        iv.setFitHeight(height);
        return iv;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
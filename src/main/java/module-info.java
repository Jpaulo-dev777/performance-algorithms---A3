module com.example.a3_simulacaobancaria_com_interface {

    // --- 1. Módulos Requeridos (Dependências) ---
    requires javafx.controls;
    requires javafx.fxml;
    requires org.apache.pdfbox;

    // Requer o módulo java.desktop para funcionalidades de PDFBox
    requires java.desktop;


    // --- 2. Permissões de Acesso (Reflexão) ---
    // Abre o pacote principal para o JavaFX FXML para que ele possa instanciar
    // controladores e injetar campos (@FXML).
    opens com.example.a3_simulacaobancaria_com_interface to javafx.fxml;

    // O JavaFX Graphics é frequentemente necessário para a classe Application
    //opens com.example.a3_simulacaobancaria_com_interface to javafx.graphics;

    // Se a sua classe principal JavaFX estiver em com.example...,
    // exporte-a para que o módulo runtime do JavaFX possa Encontre-la.
    exports com.example.a3_simulacaobancaria_com_interface;
}
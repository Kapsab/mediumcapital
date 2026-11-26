package mediumcapitalapp;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class MediumCapitalApp extends Application {

    public static String customerMain = "customerMain";
    public static String customerMainFX = "customerMain.fxml";
    public static String bankingMain = "bankingMain";
    public static String bankingMainFX = "bankingMain.fxml";
    public static String bankingCustomer = "bankingCustomer";
    public static String bankingCustomerFX = "bankingCustomer.fxml";
    public static String bankingPlacement = "bankingPlacement";
    public static String bankingPlacementFX = "bankingPlacement.fxml";
    public static String bankingExpensing = "bankingExpensing";
    public static String bankingExpensingFX = "bankingExpensing.fxml";
    public static String bankAccount = "bankAccounts";
    public static String bankAccountFX = "bankAccounts.fxml";
    public static String indexPage = "indexPage";
    public static String indexPageFX = "indexPage.fxml";
    public static String loginForm = "loginForm";
    public static String loginFormFX = "loginForm.fxml";
    public static String assetsForm = "assetsForm";
    public static String assetsFormFX = "assetsForm.fxml";
    public static String assetsMain = "assetsMain";
    public static String assetsMainFX = "assetsMain.fxml";
    public static String loansForm = "loansForm";
    public static String loansFormFX = "loansForm.fxml";
    public static String liabilityForm = "liabilityForm";
    public static String liabilityFormFX = "liabilityForm.fxml";
    public static String proposalForm = "proposalForm";
    public static String proposalFormFX = "proposalForm.fxml";
    public static String proposalStatus = "proposalStatus";
    public static String proposalStatusFX = "proposalStatus.fxml";
    public static String statementForm = "StatementForm";
    public static String statementFormFX = "StatementForm.fxml";
    public static String placementProposalForm = "placementProposalForm";
    public static String placementProposalFormFX = "placementProposalForm.fxml";
    public static String placementStatementForm = "placementStatementForm";
    public static String placementStatementFormFX = "placementStatementForm.fxml";
    public static String placementMain = "placementMain";
    public static String placementMainFX = "placementMain.fxml";
    public static String financeMain = "financeMain";
    public static String financeMainFX = "financeMain.fxml";
    public static String liabilitiesPlacement = "liabilitiesPlacements";
    public static String liabilitiesPlacementFX = "liabilitiesPlacements.fxml";
    public static String bankingTransfer = "bankingTransfer";
    public static String bankingTransferFX = "bankingTransfer.fxml";

    @Override
    public void start(Stage primaryStage) throws Exception {

        ScreensController mainContainer = new ScreensController();

        mainContainer.loadScreen(MediumCapitalApp.customerMain, MediumCapitalApp.customerMainFX);
        mainContainer.loadScreen(MediumCapitalApp.proposalForm, MediumCapitalApp.proposalFormFX);
        mainContainer.loadScreen(MediumCapitalApp.proposalStatus, MediumCapitalApp.proposalStatusFX);
        mainContainer.loadScreen(MediumCapitalApp.indexPage, MediumCapitalApp.indexPageFX);
        mainContainer.loadScreen(MediumCapitalApp.bankingCustomer, MediumCapitalApp.bankingCustomerFX);
        mainContainer.loadScreen(MediumCapitalApp.bankingPlacement, MediumCapitalApp.bankingPlacementFX);
        mainContainer.loadScreen(MediumCapitalApp.bankingMain, MediumCapitalApp.bankingMainFX);
        mainContainer.loadScreen(MediumCapitalApp.statementForm, MediumCapitalApp.statementFormFX);
        mainContainer.loadScreen(MediumCapitalApp.placementMain, MediumCapitalApp.placementMainFX);
        mainContainer.loadScreen(MediumCapitalApp.placementProposalForm, MediumCapitalApp.placementProposalFormFX);
        mainContainer.loadScreen(MediumCapitalApp.placementStatementForm, MediumCapitalApp.placementStatementFormFX);
        mainContainer.loadScreen(MediumCapitalApp.loginForm, MediumCapitalApp.loginFormFX);
        mainContainer.loadScreen(MediumCapitalApp.bankingExpensing, MediumCapitalApp.bankingExpensingFX);
        mainContainer.loadScreen(MediumCapitalApp.financeMain, MediumCapitalApp.financeMainFX);
        mainContainer.loadScreen(MediumCapitalApp.assetsForm, MediumCapitalApp.assetsFormFX);
        mainContainer.loadScreen(MediumCapitalApp.liabilityForm, MediumCapitalApp.liabilityFormFX);
        mainContainer.loadScreen(MediumCapitalApp.loansForm, MediumCapitalApp.loansFormFX);
        mainContainer.loadScreen(MediumCapitalApp.bankAccount, MediumCapitalApp.bankAccountFX);
        mainContainer.loadScreen(MediumCapitalApp.assetsMain, MediumCapitalApp.assetsMainFX);
        mainContainer.loadScreen(MediumCapitalApp.liabilitiesPlacement, MediumCapitalApp.liabilitiesPlacementFX);
        mainContainer.loadScreen(MediumCapitalApp.bankingTransfer, MediumCapitalApp.bankingTransferFX);
        //mainContainer.loadScreen(MediumCapitalApp, MediumCapitalApp);

        mainContainer.setScreen(MediumCapitalApp.indexPage);

        Group root = new Group();
        root.getChildren().addAll(mainContainer);
        Scene scene = new Scene(root);
        root.setAutoSizeChildren(true);
        root.isResizable();
        
        primaryStage.setTitle("Medium Capital Application");
        primaryStage.getIcons().add(new Image("Icons/mclogo.png"));
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}

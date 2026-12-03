import cli.InventoryCLI;
import config.ApplicationConfig;

public class Main {
    public static void main(String[] args) {
        ApplicationConfig config = new ApplicationConfig();

        InventoryCLI inventoryCLI = new InventoryCLI(config.getCategoryService(), config.getInventoryService(), config.getProductService(), config.getSupplierService());

        inventoryCLI.start();
    }
}
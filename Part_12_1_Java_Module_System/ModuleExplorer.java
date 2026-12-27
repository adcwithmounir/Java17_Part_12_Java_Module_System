public class ModuleExplorer {
    static void show(Class<?> type) {
        Module home = type.getModule();
        System.out.println(type.getSimpleName() + " -> " + home.getName());
    }

    public static void main(String[] args) {
        show(String.class);
        show(java.util.List.class);
        show(java.sql.Connection.class);
        show(java.util.logging.Logger.class);
        show(ModuleExplorer.class);
    }
}

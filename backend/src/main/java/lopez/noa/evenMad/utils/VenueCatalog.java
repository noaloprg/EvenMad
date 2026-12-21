package lopez.noa.evenMad.utils;

public enum VenueCatalog {
    METROPOLITANO("Riyadh Air Metropolitano", "Metropolitano"),
    BERNABEU("Estadio Santiago Bernabeú", "Bernabéu");


    private String fullName;
    private String alias;

    VenueCatalog(String fullName, String alias) {
        this.fullName = fullName;
        this.alias = alias;
    }

    public String getAlias() {
        return alias;
    }
    public String getFullName() {
        return fullName;
    }
}

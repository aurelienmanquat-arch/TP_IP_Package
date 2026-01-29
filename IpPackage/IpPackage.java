package IpPackage;

public class IpPackage {

    private int octet1;
    private int octet2;
    private int octet3;
    private int octet4;

    // Constructeur privé
    private IpPackage(int o1, int o2, int o3, int o4) {
        this.octet1 = o1;
        this.octet2 = o2;
        this.octet3 = o3;
        this.octet4 = o4;
    }

    // Méthode de classe
    public static IpPackage getInstance(int o1, int o2, int o3, int o4) {
        try {
            if (o1 < 0 || o1 > 255 ||
                o2 < 0 || o2 > 255 ||
                o3 < 0 || o3 > 255 ||
                o4 < 0 || o4 > 255) {
                throw new Exception();
            }
        } catch (Exception e) {
            System.out.println("Valeur impossible \n");
            //return null;
        }

        return new IpPackage(o1, o2, o3, o4);
    }

    // Accesseurs
    public int getOctet1() {
        return octet1;
    }

    public int getOctet2() {
        return octet2;
    }

    public int getOctet3() {
        return octet3;
    }

    public int getOctet4() {
        return octet4;
    }

    // Classe de l'adresse
    public char getClasse() {
        if (octet1 >= 1 && octet1 <= 126) {
            return 'A';
        } else if (octet1 >= 128 && octet1 <= 191) {
            return 'B';
        } else if (octet1 >= 192 && octet1 <= 223) {
            return 'C';
        } else {
            return '?';
        }
    }

    // Adresse réseau
    public IpPackage adresseReseau() {
        char classe = getClasse();

        if (classe == 'A') {
            return new IpPackage(octet1, 0, 0, 0);
        } else if (classe == 'B') {
            return new IpPackage(octet1, octet2, 0, 0);
        } else if (classe == 'C') {
            return new IpPackage(octet1, octet2, octet3, 0);
        } else {
            return null;
        }
    }

    // Même réseau ?
    public boolean estMemeReseau(IpPackage ip) {
        return this.adresseReseau().ToString()
                .equals(ip.adresseReseau().ToString());
    }

    // Affichage
    public String ToString() {
        return octet1 + "." + octet2 + "." + octet3 + "." + octet4;
    }
}

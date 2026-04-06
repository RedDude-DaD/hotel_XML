package CONTROLLER;

import static CONTROLLER.FileModify.creacioLog;
import static CONTROLLER.fileXML.*;
import MODEL.*;
import VIEW.*;
import java.util.*;

/**
 * @author radum
 */
public class Hotel {

// log ruta 
    public static String rutaIFitxerLogActual;

// crear Scanner
    public static Scanner sc = new Scanner(System.in);
    public static boolean exitProgram = true;
// crear array lists d'objectes
    public static ArrayList<Client> clients = new ArrayList();
    public static ArrayList<Habitacio> habitacions = new ArrayList();
    public static ArrayList<Servei> serveis = new ArrayList();
    public static ArrayList<Estada> estades = new ArrayList();
    public static ArrayList<Usuari> usuaris = new ArrayList();
    public static String userName;
    public static String userPassword;
    public static String userRole;
    public static boolean exitMenu = false;

    public static frmLogin loginScreen = new frmLogin();
    public static frmAdminMenu adminMenu = new frmAdminMenu();
    public static frmAdminAddUser adminAddUser = new frmAdminAddUser();
    public static frmAdminListUser adminListUser = new frmAdminListUser();
    public static frmAdminModUser adminModUser = new frmAdminModUser();
    public static frmRecMenu recMenu = new frmRecMenu();
    public static frmRecCliMenu recCliMenu = new frmRecCliMenu();
    public static frmRecCliAdd recCliAdd = new frmRecCliAdd();
    public static frmRecCliList recCliList = new frmRecCliList();
    public static frmRecCliMod recCliMod = new frmRecCliMod();
    public static frmRecRoomMenu recRoomMenu = new frmRecRoomMenu();
    public static frmRecRoomAdd recRoomAdd = new frmRecRoomAdd();
    public static frmRecRoomList recRoomList = new frmRecRoomList();
    public static frmRecRoomMod recRoomMod = new frmRecRoomMod();
    public static frmRecSrvMenu recSrvMenu = new frmRecSrvMenu();
    public static frmRecSrvAdd recSrvAdd = new frmRecSrvAdd();
    public static frmRecSrvList recSrvList = new frmRecSrvList();
    public static frmRecSrvMod recSrvMod = new frmRecSrvMod();
    public static frmRecResMenu recResMenu = new frmRecResMenu();
    public static frmRecResAdd recResAdd = new frmRecResAdd();
    public static frmRecResAddRest recResAddRest = new frmRecResAddRest();
    public static frmRecResList recResList = new frmRecResList();
    public static frmRecResUse recResUse = new frmRecResUse();
    public static frmRecResUseSrv recResUseSrv = new frmRecResUseSrv();
    public static frmRecResCheckout recResCheckout = new frmRecResCheckout();
    public static frmCliMenu cliMenu = new frmCliMenu();
    public static frmCliCurrent cliCurrent = new frmCliCurrent();
    public static frmCliHistory cliHistory = new frmCliHistory();

    public static void main(String[] args) {
        // crear log
        creacioLog();
        // crear serveis 
        createServeisX();
        // crear client
        createClientsX();
        // crear habitacio
        createRoomsX();
        // crear estades 
        createEstadesX();
        // comencament del programa.
        loginScreen.setVisible(true);
    }
}

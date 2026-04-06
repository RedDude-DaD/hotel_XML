package CONTROLLER;

/**
 *
 * @author radum
 */
import static CONTROLLER.FileModify.addLogLine;
import static CONTROLLER.Hotel.*;
import MODEL.*;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

public class fileXML {

    public static boolean loginUserX(String name, String pass) {
        boolean loginCorrent = false;
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/usuaris.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("user");
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                String N = eElement.getElementsByTagName("name").item(0).getTextContent();
                String P = eElement.getElementsByTagName("pass").item(0).getTextContent();
                if (N.equals(name) && P.equals(pass)) {
                    loginCorrent = true;
                    addLogLine("usuaris.xml", "user " + name + " logs in");
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (loginCorrent == false) {
            addLogLine("usuaris.xml", "user " + name + " fail to log in");
        }
        return loginCorrent;
    }

    public static String findUserRoleX(String name, String pass) {
        String role = "";
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/usuaris.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("user");
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                String N = eElement.getElementsByTagName("name").item(0).getTextContent();
                String P = eElement.getElementsByTagName("pass").item(0).getTextContent();
                if (N.equals(name) && P.equals(pass)) {
                    role = eElement.getElementsByTagName("role").item(0).getTextContent();
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("usuaris.xml", "returned role for " + name);
        return role;
    }

    public static void createUsersX() {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/usuaris.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("user");
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                String N = eElement.getElementsByTagName("name").item(0).getTextContent();
                String P = eElement.getElementsByTagName("pass").item(0).getTextContent();
                String R = eElement.getElementsByTagName("role").item(0).getTextContent();
                usuaris.add(new Usuari(N, P, R));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void addUserX(String nameP, String passP, String roleP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/usuaris.xml");
            Document doc = dBuilder.parse(inputFile);

            Element user = doc.createElement("user");
            Element name = doc.createElement("name");
            Element pass = doc.createElement("pass");
            Element role = doc.createElement("role");

            Element root = doc.getDocumentElement();

            root.appendChild(user);
            user.appendChild(name);
            user.appendChild(pass);
            user.appendChild(role);

            name.appendChild(doc.createTextNode(nameP));
            pass.appendChild(doc.createTextNode(passP));
            role.appendChild(doc.createTextNode(roleP));

            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/usuaris.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("usuaris.xml", "created user " + nameP);
    }

    public static boolean doesUserExistX(String nom) {
        boolean exist = false;
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/usuaris.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("user");
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                String Name = eElement.getElementsByTagName("name").item(0).getTextContent();
                if (Name.equals(nom)) {
                    exist = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("usuaris.xml", "checked if user " + nom + " exists");
        return exist;
    }

    public static void createClientsX() {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/clients.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("client");
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                String Nif = eElement.getAttribute("nif");
                String Name = eElement.getElementsByTagName("name").item(0).getTextContent();
                String Birth = eElement.getElementsByTagName("birth").item(0).getTextContent();
                String Status = eElement.getElementsByTagName("status").item(0).getTextContent();
                LocalDate date = LocalDate.parse(Birth);
                boolean estada = false;
                if (Status.equals("false")) {
                    estada = false;
                } else {
                    estada = true;
                }
                clients.add(new Client(Name, Nif, date, estada));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("clients.xml", "created clients");
    }

    public static boolean doesClientExistX(String nif) {
        boolean trobat = false;
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/clients.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("client");
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                String Nif = eElement.getAttribute("nif");
                if (Nif.equals(nif)) {
                    trobat = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("client.xml", "checked if client " + nif + " exists");
        return trobat;
    }

    public static void addClientX(String nom, String NIF, LocalDate date, boolean estada) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/clients.xml");
            Document doc = dBuilder.parse(inputFile);

            Element client = doc.createElement("client");
            Element name = doc.createElement("name");
            Element birth = doc.createElement("birth");
            Element status = doc.createElement("status");
            Attr nif = doc.createAttribute("nif");

            Element root = doc.getDocumentElement();

            root.appendChild(client);
            client.appendChild(name);
            client.appendChild(birth);
            client.appendChild(status);
            client.setAttributeNode(nif);

            nif.setValue(NIF);
            name.appendChild(doc.createTextNode(nom));
            birth.appendChild(doc.createTextNode(date + ""));
            status.appendChild(doc.createTextNode(estada + ""));

            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/clients.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("clients.xml", "added client " + nom);
    }

    public static void createServeisX() {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/serveis.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList list = doc.getElementsByTagName("servei");
            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                String nom = e.getElementsByTagName("nom").item(0).getTextContent();
                String preu = e.getElementsByTagName("preu").item(0).getTextContent();
                double preuD = Double.parseDouble(preu);
                serveis.add(new Servei(nom, preuD));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("serveis.xml", "created serveis");
    }

    public static boolean doesServiceExistX(String name) {
        boolean exist = false;
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/serveis.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("servei");
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                String NAME = eElement.getElementsByTagName("nom").item(0).getTextContent();
                if (NAME.equalsIgnoreCase(name)) {
                    exist = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("serveis.xml", "checked if service " + name + " exists");
        return exist;

    }

    public static void addServeiX(String nomP, double preuP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/serveis.xml");
            Document doc = dBuilder.parse(inputFile);

            Element servei = doc.createElement("servei");
            Element nom = doc.createElement("nom");
            Element preu = doc.createElement("preu");

            Element root = doc.getDocumentElement();

            root.appendChild(servei);
            servei.appendChild(nom);
            servei.appendChild(preu);

            nom.appendChild(doc.createTextNode(nomP));
            preu.appendChild(doc.createTextNode(preuP + ""));

            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/serveis.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("serveis.xml", "added service " + nomP);
    }

    public static void createRoomsX() {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/habitacions.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("habitacio");
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);

                String Planta = eElement.getElementsByTagName("planta").item(0).getTextContent();
                String Num = eElement.getElementsByTagName("num").item(0).getTextContent();
                String Preu = eElement.getElementsByTagName("preu").item(0).getTextContent();
                String Status = eElement.getElementsByTagName("status").item(0).getTextContent();

                int roomFloor = Integer.parseInt(Planta);
                int roomNum = Integer.parseInt(Num);
                double roomPrice = Double.parseDouble(Preu);
                String roomOcupiedString = Status;
                boolean roomOcupied = false;
                if (roomOcupiedString.equals("true")) {
                    roomOcupied = true;
                }

                habitacions.add(new Habitacio(roomFloor, roomNum, roomPrice, roomOcupied));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("habitacions.xml", "created rooms");
    }

    public static boolean doesRoomExistX(int floorP, int numP) {
        boolean exist = false;
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/habitacions.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("habitacio");
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                String FLOOR = eElement.getElementsByTagName("planta").item(0).getTextContent();
                String NUM = eElement.getElementsByTagName("num").item(0).getTextContent();
                int floor = Integer.parseInt(FLOOR);
                int num = Integer.parseInt(NUM);
                if (floor == floorP && num == numP) {
                    exist = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("habitacions.xml", "checked if room exist" + floorP + " " + numP);
        return exist;
    }

    public static void addRoomX(int floorP, int numP, double preuP, boolean statusP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/habitacions.xml");
            Document doc = dBuilder.parse(inputFile);

            Element habitacio = doc.createElement("habitacio");
            Element planta = doc.createElement("planta");
            Element num = doc.createElement("num");
            Element preu = doc.createElement("preu");
            Element status = doc.createElement("status");

            Element root = doc.getDocumentElement();

            root.appendChild(habitacio);
            habitacio.appendChild(planta);
            habitacio.appendChild(num);
            habitacio.appendChild(preu);
            habitacio.appendChild(status);

            planta.appendChild(doc.createTextNode(floorP + ""));
            num.appendChild(doc.createTextNode(numP + ""));
            preu.appendChild(doc.createTextNode(preuP + ""));
            status.appendChild(doc.createTextNode(statusP + ""));

            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/habitacions.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("habitacions.xml", "added room " + floorP + " " + numP);
    }

    public static void createEstadesX() {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/estades.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("estada");
            for (int i = 0; i < nList.getLength(); i++) {
                Element e = (Element) nList.item(i);

                int idEstada = Integer.parseInt(e.getAttribute("id"));
                String EstadaClient = e.getElementsByTagName("client").item(0).getTextContent();
                int EstadaPlanta = Integer.parseInt(e.getElementsByTagName("roomF").item(0).getTextContent());
                int EstadaNumero = Integer.parseInt(e.getElementsByTagName("roomNum").item(0).getTextContent());

                NodeList ListE = e.getElementsByTagName("Entrada");
                Element eListE = (Element) ListE.item(0);
                LocalDate EstadaDataEntrada = LocalDate.parse(eListE.getElementsByTagName("data").item(0).getTextContent());
                LocalTime EstadaHoraEntrada = LocalTime.parse(eListE.getElementsByTagName("temps").item(0).getTextContent());

                NodeList ListS = e.getElementsByTagName("Sortida");
                Element eListS = (Element) ListS.item(0);
                LocalDate EstadaDataSortida;
                LocalTime EstadaHoraSortida;

                if (eListS.getElementsByTagName("data").item(0).getTextContent().equals("")) {
                    EstadaDataSortida = null;
                } else {
                    EstadaDataSortida = LocalDate.parse(eListS.getElementsByTagName("data").item(0).getTextContent());
                }

                if (eListS.getElementsByTagName("temps").item(0).getTextContent().equals("")) {
                    EstadaHoraSortida = null;
                } else {
                    EstadaHoraSortida = LocalTime.parse(eListS.getElementsByTagName("temps").item(0).getTextContent());
                }

                double EstadaImportServeis = Double.parseDouble(e.getElementsByTagName("import").item(0).getTextContent());
                double EstadaImportFinal = Double.parseDouble(e.getElementsByTagName("final").item(0).getTextContent());
                int EstadaEstat = Integer.parseInt(e.getElementsByTagName("estat").item(0).getTextContent());
                String EstadaPais = e.getElementsByTagName("pais").item(0).getTextContent();

                estades.add(new Estada(idEstada, EstadaClient, EstadaPlanta, EstadaNumero, EstadaDataEntrada, EstadaHoraEntrada, EstadaDataSortida, EstadaHoraSortida, EstadaImportServeis, EstadaImportFinal, EstadaEstat, EstadaPais));

                // what i have done is grab the element serveis which is the available ones 
                // then i grab the node list of the servei, for the number of services inside
                // then from the eS element which is serveis the father i grab each kid with item(iterator),
                // serveis de estada 
                NodeList n = e.getElementsByTagName("serveis");
                for (int j = 0; j < n.getLength(); j++) {
                    Element eS = (Element) n.item(j);
                    NodeList nS = eS.getElementsByTagName("servei");
                    for (int x = 0; x < nS.getLength(); x++) {
                        estades.getLast().addServeiEstada(eS.getElementsByTagName("servei").item(x).getTextContent());
                    }
                }
                // serveis utilitzats de estada
                NodeList nU = e.getElementsByTagName("serveisU");
                for (int j = 0; j < nU.getLength(); j++) {
                    Element eS = (Element) nU.item(j);
                    NodeList nS = eS.getElementsByTagName("servei");
                    for (int x = 0; x < nS.getLength(); x++) {
                        estades.getLast().addServeisUtilitzats(eS.getElementsByTagName("servei").item(x).getTextContent());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("estades.xml", "created reservations");
    }

    public static void addEstada(String idP, String ClientP, String FloorP, String NumP, String serveisP, String dataEP, String horaEP, String dataSP, String horaSP, String importPP, String finalPP, String serveisPU, String estatP, String paisP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/estades.xml");
            Document doc = dBuilder.parse(inputFile);

            Element estada = doc.createElement("estada");
            Element client = doc.createElement("client");
            Element roomF = doc.createElement("roomF");
            Element roomNum = doc.createElement("roomNum");
            Element serveis = doc.createElement("serveis");
            Element Entrada = doc.createElement("Entrada");
            Element dataE = doc.createElement("data");
            Element horaE = doc.createElement("temps");
            Element Sortida = doc.createElement("Sortida");
            Element dataS = doc.createElement("data");
            Element horaS = doc.createElement("temps");
            Element importP = doc.createElement("import");
            Element finalP = doc.createElement("final");
            Element serveisU = doc.createElement("serveisU");
            Element estat = doc.createElement("estat");
            Element pais = doc.createElement("pais");

            Element root = doc.getDocumentElement();

            root.appendChild(estada);
            estada.appendChild(client);
            estada.appendChild(roomF);
            estada.appendChild(roomNum);
            estada.appendChild(serveis);
            estada.appendChild(Entrada);
            Entrada.appendChild(dataE);
            Entrada.appendChild(horaE);
            estada.appendChild(Sortida);
            Sortida.appendChild(dataS);
            Sortida.appendChild(horaS);
            estada.appendChild(importP);
            estada.appendChild(finalP);
            estada.appendChild(serveisU);
            estada.appendChild(estat);
            estada.appendChild(pais);

            estada.setAttribute("id", idP);
            client.appendChild(doc.createTextNode(ClientP));
            roomF.appendChild(doc.createTextNode(FloorP));
            roomNum.appendChild(doc.createTextNode(NumP));

            if (!serveisP.equals(null)) {
                String[] serveisS = serveisP.split("[,]");
                for (int i = 0; i < serveisS.length; i++) {
                    Element servei = doc.createElement("servei");
                    serveis.appendChild(servei);
                    servei.appendChild(doc.createTextNode(serveisS[i]));
                }
            }

            dataE.appendChild(doc.createTextNode(dataEP));
            horaE.appendChild(doc.createTextNode(horaEP));
            // is null
            if (dataSP.equals("")) {
                dataS.appendChild(doc.createTextNode(""));
            } else {
                dataS.appendChild(doc.createTextNode(dataSP));
            }
            if (horaSP.equals("")) {
                horaS.appendChild(doc.createTextNode(""));
            } else {
                horaS.appendChild(doc.createTextNode(horaSP));
            }

            importP.appendChild(doc.createTextNode(importPP));
            finalP.appendChild(doc.createTextNode(finalPP));

            if (!serveisPU.equals("")) {
                String[] serveisSU = serveisPU.split("[,]");
                for (int i = 0; i < serveisSU.length; i++) {
                    Element servei = doc.createElement("servei");
                    serveisU.appendChild(servei);
                    servei.appendChild(doc.createTextNode(serveisSU[i]));
                }
            }

            estat.appendChild(doc.createTextNode(estatP));
            pais.appendChild(doc.createTextNode(paisP));

            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/estades.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("estades.xml", "added estada " + idP);
    }

    public static int getInstances(String file, String name) {
        int instances = 0;
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File(file);
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName(name);
            for (int i = 0; i < nList.getLength(); i++) {
                instances++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine(file, "get instances");
        return instances;
    }

    public static String returnFieldX(String file, String Tag, int line, String what) {
        String value = "";
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File(file);
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName(Tag);
            for (int i = 0; i < nList.getLength(); i++) {
                if (i == line) {
                    Element eElement = (Element) nList.item(i);
                    value = eElement.getElementsByTagName(what).item(0).getTextContent();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine(file, "returned line " + line + " " + what);
        return value;
    }

    public static String returnFieldAttrX(String file, String Tag, int line, String what) {
        String value = "";
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File(file);
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName(Tag);
            for (int i = 0; i < nList.getLength(); i++) {
                if (i == line) {
                    Element eElement = (Element) nList.item(i);
                    value = eElement.getAttribute(what);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine(file, "returned attribute " + what + " line " + line);
        return value;
    }

    public static String returnFieldByNameX(String file, String tag, String field, String nameP, String what) {
        String value = "";
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File(file);
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName(tag);
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                if (eElement.getElementsByTagName(field).item(0).getTextContent().equals(nameP)) {
                    value = eElement.getElementsByTagName(what).item(0).getTextContent();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine(file, "returned field by name " + nameP);
        return value;
    }

    public static String returnFieldByAttrX(String file, String Tag, String attr, String atr, String what) {
        String value = "";
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File(file);
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName(Tag);
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                if (eElement.getAttribute(attr).equals(atr)) {
                    value = eElement.getElementsByTagName(what).item(0).getTextContent();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine(file, "returned field by attribute " + atr);
        return value;
    }

    public static String returnAttrByAttrX(String file, String Tag, String attr, String atr, String what) {
        String value = "";
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File(file);
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName(Tag);
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                if (eElement.getAttribute(attr).equals(atr)) {
                    value = eElement.getAttribute(what);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine(file, "return attribute by attribute " + atr);
        return value;
    }

    public static String returnAttrByField(String file, String Tag, String field, String cliName, String what) {
        String value = "";
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File(file);
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName(Tag);
            for (int i = 0; i < nList.getLength(); i++) {
                Element eElement = (Element) nList.item(i);
                if (eElement.getElementsByTagName(field).item(0).getTextContent().equalsIgnoreCase(cliName)) {
                    value = eElement.getAttribute(what);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine(file, "return atr by field " + cliName);
        return value;
    }

    public static String returnRoomFieldById(String floorP, String numP, String what) {
        String value = "";
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/habitacions.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList nList = doc.getElementsByTagName("habitacio");
            for (int i = 0; i < nList.getLength(); i++) {
                Element e = (Element) nList.item(i);
                if (e.getElementsByTagName("planta").item(0).getTextContent().equals(floorP)
                        && e.getElementsByTagName("num").item(0).getTextContent().equals(numP)) {
                    value = e.getElementsByTagName(what).item(0).getTextContent();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("habitacions.xml", "return field by id " + floorP + " " + numP);
        return value;
    }

    public static void ModifyUser(String who, String nameP, String passP, String roleP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/usuaris.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("user");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getElementsByTagName("name").item(0).getTextContent().equals(who)) {
                    e.getElementsByTagName("name").item(0).setTextContent(nameP);
                    e.getElementsByTagName("pass").item(0).setTextContent(passP);
                    e.getElementsByTagName("role").item(0).setTextContent(roleP);
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/usuaris.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("usuaris.xml", "modified user " + who);
    }

    public static void updateStatusClient(String who) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/clients.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("client");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getAttribute("nif").equals(who)) {
                    e.getElementsByTagName("status").item(0).setTextContent("false");
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/clients.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("clients.xml", "changed user " + who + " status to false");
    }

    public static void ModifyClient(String who, String nameP, String nifP, String birthP, String statusP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/clients.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("client");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getAttribute("nif").equals(who)) {
                    e.removeAttribute("nif");
                    e.setAttribute("nif", nifP);
                    e.getElementsByTagName("name").item(0).setTextContent(nameP);
                    e.getElementsByTagName("birth").item(0).setTextContent(birthP);
                    e.getElementsByTagName("status").item(0).setTextContent(statusP);
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/clients.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("clients.xml", "modified client " + who);
    }

    public static void ModifyService(String who, String nomP, String preuP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/serveis.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("servei");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getElementsByTagName("nom").item(0).getTextContent().equals(who)) {
                    e.getElementsByTagName("nom").item(0).setTextContent(nomP);
                    e.getElementsByTagName("preu").item(0).setTextContent(preuP);
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/serveis.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("serveis.xml", "modified service " + who);
    }

    public static void updateStatusRoom(String floorP, String numP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/habitacions.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("habitacio");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getElementsByTagName("planta").item(0).getTextContent().equals(floorP)
                        && e.getElementsByTagName("num").item(0).getTextContent().equals(numP)) {
                    e.getElementsByTagName("status").item(0).setTextContent("false");
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/habitacions.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("habitacions.xml", "changed room " + floorP + " " + numP + " to false");
    }

    public static void ModifyRoom(String FP, String NP, String floorP, String NumP, String Preu, String status) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/habitacions.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("habitacio");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getElementsByTagName("planta").item(0).getTextContent().equals(FP)
                        && e.getElementsByTagName("num").item(0).getTextContent().equals(NP)) {
                    e.getElementsByTagName("planta").item(0).setTextContent(floorP);
                    e.getElementsByTagName("num").item(0).setTextContent(NumP);
                    e.getElementsByTagName("preu").item(0).setTextContent(Preu);
                    e.getElementsByTagName("status").item(0).setTextContent(status);
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/habitacions.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("habitacions.xml", "modified room " + FP + " " + NP);
    }

    public static void addUsedService(String id, String serviceP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/estades.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList list = doc.getElementsByTagName("estada");
            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getAttribute("id").equals(id)) {
                    Element servicesU = (Element) e.getElementsByTagName("serveisU").item(0);
                    Element service = doc.createElement("service");
                    servicesU.appendChild(service);
                    service.appendChild(doc.createTextNode(serviceP));
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/estades.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("estades.xml", "added used service " + serviceP + " to " + id);
    }

    public static void updateImport(String id, double priceP) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/estades.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList list = doc.getElementsByTagName("estada");
            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getAttribute("id").equals(id)) {
                    e.getElementsByTagName("import").item(0).setTextContent(priceP + "");
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/estades.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("estades.xml", "updated import to " + priceP + " to "+ id);
    }

    public static void updateStatusRes(String id) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/estades.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList list = doc.getElementsByTagName("estada");
            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getAttribute("id").equals(id)) {
                    e.getElementsByTagName("estat").item(0).setTextContent("1");
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/estades.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("estades.xml", "changed status of " + id + " to 1");
    }

    public static boolean returnStatusX(String id) {
        boolean Status = false;
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/estades.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList list = doc.getElementsByTagName("estada");
            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getAttribute("id").equals(id)) {
                    if (e.getElementsByTagName("estat").item(0).getTextContent().equals("1")) {
                        Status = true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("estades.xml", "checked if status of " +id + " is 1");
        return Status;
    }

    public static void checkoutX(String id, String dataS, String horaS, String importEnd, String importIva) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/estades.xml");
            Document doc = dBuilder.parse(inputFile);
            NodeList list = doc.getElementsByTagName("estada");
            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                if (e.getAttribute("id").equals(id)) {
                    Element eS = (Element) e.getElementsByTagName("Sortida").item(0);
                    eS.getElementsByTagName("data").item(0).setTextContent(dataS);
                    eS.getElementsByTagName("temps").item(0).setTextContent(horaS);
                    e.getElementsByTagName("import").item(0).setTextContent(importEnd);
                    e.getElementsByTagName("final").item(0).setTextContent(importIva);
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/estades.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("estades.xml", "checkout of " + id);
    }

    public static void deleteUser(String who) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/usuaris.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("user");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                Element name = (Element) e.getElementsByTagName("name").item(0);
                String pName = name.getTextContent();
                if (pName.equals(who)) {
                    e.getParentNode().removeChild(e);
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/usuaris.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("usuaris.xml", "deleted user " + who);
    }

    public static void deleteClient(String who) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/clients.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("client");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                String pName = e.getAttribute("nif");
                if (pName.equals(who)) {
                    e.getParentNode().removeChild(e);
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/clients.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("clients.xml", "deleted client " + who);
    }

    public static void deleteService(String who) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/serveis.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("servei");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                String pName = e.getElementsByTagName("nom").item(0).getTextContent();
                if (pName.equals(who)) {
                    e.getParentNode().removeChild(e);
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/serveis.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("serveis.xml", "deleted service " + who);
    }

    public static void deleteRoom(String floor, String num) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            File inputFile = new File("src/PERSISTENCIA/habitacions.xml");
            Document doc = dBuilder.parse(inputFile);

            NodeList list = doc.getElementsByTagName("habitacio");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);
                String pFloor = e.getElementsByTagName("planta").item(0).getTextContent();
                String pNum = e.getElementsByTagName("num").item(0).getTextContent();
                if (pFloor.equals(floor) && pNum.equals(num)) {
                    e.getParentNode().removeChild(e);
                }
            }
            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/PERSISTENCIA/habitacions.xml"));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
        addLogLine("habitacions.xml", "deleted room " + floor + " " + num);
    }

}

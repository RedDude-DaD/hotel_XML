package xml.pkg1;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import java.io.File;
import org.w3c.dom.Attr;

/**
 *
 * @author radum
 */
public class xmlFile {

    public static void readXml() {
        try {
            //Input the XML file
            File inputXmlFile = new File("src/file/test.xml");

            //creating DocumentBuilder
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = dbFactory.newDocumentBuilder();
            Document xmldoc = docBuilder.parse(inputXmlFile);

            //Getting the root element
            System.out.println("Root element : " + xmldoc.getDocumentElement().getNodeName());
            NodeList nList = xmldoc.getElementsByTagName("department");

            //Iterating through all the child elements of the root
            for (int temp = 0; temp < nList.getLength(); temp++) {
                Node nNode = nList.item(temp);
                System.out.println("\nCurrent Element : " + nNode.getNodeName());

                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    System.out.println("Department Code : " + eElement.getAttribute("deptcode"));
                    System.out.println("Name of the department : " + eElement.getElementsByTagName("name").item(0).getTextContent());
                    System.out.println("Staff Count of the department : " + eElement.getElementsByTagName("staffCount").item(0).getTextContent());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void querryCar() {
        try {

            //Creating a DocumentBuilder Object
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            //Reading the XML file
            File inputFile = new File("src/file/cars.xml");

            //Parsing the XML Document
            Document doc = dBuilder.parse(inputFile);

            //checking "Bentley 2" car
            int flag = 0;
            NodeList nList = doc.getElementsByTagName("carname");
            for (int i = 0; i < nList.getLength(); i++) {
                if (nList.item(i).getTextContent().equals("Bentley 2")) {
                    System.out.println("Bentley 2 car is " + "found");
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                System.out.println("Bentley 2 car is " + "not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void querryCarAttribute() {
        try {
            //Creating a DocumentBuilder Object
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            //Reading the XML file
            File inputFile = new File("src/file/cars.xml");

            //Parsing the XML Document
            Document doc = dBuilder.parse(inputFile);

            //counting Bentley cars
            int count = 0;
            NodeList nList = doc.getElementsByTagName("carname");
            for (int i = 0; i < nList.getLength(); i++) {
                Element ele = (Element) nList.item(i);
                if (ele.getAttribute("company").equals("Bentley")) {
                    count++;
                }
            }
            System.out.println("No of Bentley cars: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void test() {
        try {

            //Creating a DocumentBuilder Object
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            //Reading the XML file
            File inputFile = new File("src/file/cars.xml");

            //Parsing the XML Document
            Document doc = dBuilder.parse(inputFile);

            System.out.println(doc.getDocumentElement().getNodeName());

            Node node = doc.getElementsByTagName("test").item(0);

            System.out.println(node.getNodeName());

            Element eElement = (Element) node;

            System.out.println(eElement.getElementsByTagName("hello").item(0).getTextContent());

            NodeList nList = doc.getElementsByTagName("carname");

            System.out.println(nList.item(0).getTextContent());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void createXml() {
        String[][] usersArr = {
            {"1234567X", "Madalin", "19", "admin"},
            {"1234567A", "Xevi", "32", "client"},
            {"1234567B", "Marc", "26", "client"},
            {"1234567C", "Josep", "41", "admin"}
        };
        try {

            //Creating a DocumentBuilder Object
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();

            //Create a new Document
            Document doc = dBuilder.newDocument();

            //Creating the root element
            Element rootElement = doc.createElement("users");
            doc.appendChild(rootElement);

            //Appending elements to the root element
            for (int i = 0; i < usersArr.length; i++) {
                Element user = doc.createElement("user");
                Element name = doc.createElement("name");
                Element age = doc.createElement("age");
                Element role = doc.createElement("role");
                Attr nif = doc.createAttribute("nif");

                rootElement.appendChild(user);
                user.appendChild(name);
                user.appendChild(age);
                user.appendChild(role);
                user.setAttributeNode(nif);

                rootElement.setAttribute("type", "app");

                for (int j = 0; j < usersArr[0].length; j++) {
                    switch (j) {
                        case 0:
                            nif.setValue(usersArr[i][j]);
                            break;
                        case 1:
                            name.appendChild(doc.createTextNode(usersArr[i][j]));
                            break;
                        case 2:
                            age.appendChild(doc.createTextNode(usersArr[i][j]));
                            break;
                        case 3:
                            role.appendChild(doc.createTextNode(usersArr[i][j]));
                            break;
                    }
                }
            }

            NodeList nList = doc.getElementsByTagName("user");
            for (int i = 0; i < nList.getLength(); i++) {
                Element ele = (Element) nList.item(i);
                if (ele.getAttribute("nif").equals("1234567X")) {
                    ele.getLastChild().setTextContent("master");
                }
                if (ele.getChildNodes().item(0).getTextContent().equalsIgnoreCase("xevi")) {
                    ele.getChildNodes().item(1).setTextContent("20");
                }
                if (ele.getChildNodes().item(0).getTextContent().equalsIgnoreCase("josep")) {
                    ele.removeAttribute("nif");
                    ele.setAttribute("nif", "1111111X");
                }
            }

            //writing the content into XML file
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("src/file/users.xml"));
            transformer.transform(source, result);

            //Output to console for testing
            StreamResult consoleResult = new StreamResult(System.out);
            transformer.transform(source, consoleResult);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}

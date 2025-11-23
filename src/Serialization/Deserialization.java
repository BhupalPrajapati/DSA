package Serialization;

import java.io.*;


// Defn -> it is the process of convert the bytestream into java object
public class Deserialization implements Serializable {
    public int id;
    public transient String name;
    public String address;

    public static void main(String[] args) {
        Deserialization obj = new Deserialization();
        obj.id = 1;
        obj.name = "Bhupal";
        obj.address = "ABC";

        // holds an derialized byte steam
        Deserialization deserialization;

        try {

            // 1st serialization
            FileOutputStream fileout = new FileOutputStream("ABC.text");

            // serialize the object
            ObjectOutputStream out = new ObjectOutputStream(fileout);
            out.writeObject(obj);

            // need to close output stream
            out.close();

            // need to close file
            fileout.close();

            System.out.println("Object Serialized");

            // 2nd Derialization
            FileInputStream fileInputStream = new FileInputStream("ABC.text");
            ObjectInputStream in = new ObjectInputStream(fileInputStream);
            deserialization = (Deserialization) in.readObject();
            in.close();
            fileInputStream.close();

            //printing derialized data
            System.out.println("Deserialized data......");
            System.out.println(deserialization.id);
            System.out.println(deserialization.name);
            System.out.println(deserialization.address);


        } catch (IOException e) {
            e.printStackTrace();

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }
}

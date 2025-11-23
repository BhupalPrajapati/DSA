package Serialization;

// Defn
// Serialization is a process convert the java object into bytestream, so we can transfer out field over network from one device to another device.
// How we can implement

// 1) We need to implement Serializable interface.
// 2) The writeObject() of the ObjectOutputStream() class is used to serliazing an object.


import java.io.*;

public class Serialization implements Serializable {
    // Suppose a student class has 3 properties, and see the object are serialized
    public transient int id;
    public String name;
    public String address;

    public static void main(String[] args) {
        Serialization obj = new Serialization();
        obj.id = 1;
        obj.name = "Ram";
        obj.address = "ABC";

        try {
            FileOutputStream fileout = new FileOutputStream("serialization.text");

            // serialize the object
            ObjectOutputStream out = new ObjectOutputStream(fileout);
            out.writeObject(obj);

            // need to close output stream
            out.close();

            // need to close file
            fileout.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}

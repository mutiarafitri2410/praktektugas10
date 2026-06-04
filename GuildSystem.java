import java.io.*;
import java.util.ArrayList;

public class GuildSystem {

    public static void main(String[] args) {

        String fileName = "guild_data.dat";

        // =========================
        // PROSES SAVE
        // =========================
        ArrayList<Member> members = new ArrayList<>();

        members.add(new Member("M001", "Rara"));
        members.add(new Member("M002", "shifa"));
        members.add(new Member("M003", "Arman"));

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(fileName))) {

            oos.writeObject(members);
            System.out.println("Data berhasil disimpan ke " + fileName);

        } catch (IOException e) {
            e.printStackTrace();
        }

        // =========================
        // PROSES LOAD
        // =========================
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(fileName))) {

            Object obj = ois.readObject();

            // Menambahkan anotasi untuk menghilangkan warning Type safety
            @SuppressWarnings("unchecked")
            ArrayList<Member> loadedMembers = (ArrayList<Member>) obj;

            System.out.println("\nData Member Hasil Load:");
            for (Member m : loadedMembers) {
                System.out.println("ID   : " + m.getId());
                System.out.println("Nama : " + m.getNama());
                System.out.println("----------------");
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
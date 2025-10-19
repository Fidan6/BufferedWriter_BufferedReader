import java.io.*;

public class Task3_BufferedIO {
    public static void main(String[] args) {
        String fileName = "metn.txt";

        try {


            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));

            writer.write("Bir zamanlar dəniz kənarında bir kənd var idi.");
            writer.newLine();
            writer.write("Kəndin uşaqları hər gün qumda oynayardı.");
            writer.newLine();
            writer.write("Bir gün güclü külək qalxdı və dəniz dalğalandı.");
            writer.newLine();
            writer.write("Balıqçılar qayığı limana çəkməyə çalışırdı.");
            writer.newLine();
            writer.write("Amma günün sonunda hər şey sakitləşdi və günəş batdı.");
            writer.newLine();

            writer.close();
            System.out.println("Məlumat fayla uğurla yazıldı!\n");
        } catch (IOException e) {
            System.out.println("Yazma zamanı xəta baş verdi: " + e.getMessage());
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            int lineNumber = 1;

            System.out.println("Fayldan oxunan məzmun:\n");
            while ((line = reader.readLine()) != null) { // Faylın sonuna qədər oxu
                System.out.println(lineNumber + ": " + line);
                lineNumber++;
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Oxuma zamanı xəta baş verdi: " + e.getMessage());
        }
    }    }
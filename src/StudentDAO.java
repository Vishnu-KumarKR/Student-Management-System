// package src; // Removed to fix IDE path mismatch

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StudentDAO {
    private final MongoCollection<Document> collection;

    public StudentDAO() {
        MongoDatabase db = DBConnection.getDatabase();
        this.collection = db.getCollection("students");
    }

    // CREATE
    public void addStudent(Student student) {
        Document doc = new Document("name", student.getName())
                .append("email", student.getEmail())
                .append("course", student.getCourse())
                .append("gpa", student.getGpa());

        collection.insertOne(doc);
        System.out.println(">> Student added successfully! ID: " + doc.getObjectId("_id"));
    }

    // READ (All)
    public void displayAllStudents() {
        System.out.println("\n--- All Students ---");
        for (Document doc : collection.find()) {
            printStudent(doc);
        }
        System.out.println("--------------------\n");
    }

    // SEARCH (By Partial Name)
    public void searchByName(String nameQuery) {
        System.out.println("\n>> Searching for name containing: '" + nameQuery + "'");
        // Case insensitive regex search
        Pattern pattern = Pattern.compile(nameQuery, Pattern.CASE_INSENSITIVE);

        long count = 0;
        for (Document doc : collection.find(Filters.regex("name", pattern))) {
            printStudent(doc);
            count++;
        }
        if (count == 0)
            System.out.println("No matches found.");
    }

    // FILTER (By Course)
    public void filterByCourse(String course) {
        System.out.println("\n>> Filtering by Course: " + course);
        long count = 0;
        for (Document doc : collection.find(Filters.eq("course", course))) {
            printStudent(doc);
            count++;
        }
        if (count == 0)
            System.out.println("No students found in this course.");
    }

    // DELETE (By Email - assuming unique for simplicity)
    public void deleteByEmail(String email) {
        Document doc = collection.findOneAndDelete(Filters.eq("email", email));
        if (doc != null) {
            System.out.println(">> Student deleted: " + doc.getString("name"));
        } else {
            System.out.println(">> Error: Student with email '" + email + "' not found.");
        }
    }

    // Helper to print
    private void printStudent(Document doc) {
        Student s = new Student(
                doc.getObjectId("_id"),
                doc.getString("name"),
                doc.getString("email"),
                doc.getString("course"),
                doc.getDouble("gpa"));
        System.out.println(s);
    }
}

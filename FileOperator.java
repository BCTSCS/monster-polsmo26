import java.io.*;
import java.net.*;
import java.util.*;

public class FileOperator {
    private File myFile;
    private Scanner fileReader;
    private boolean isOnline;


    public FileOperator(String filename) throws IOException {
        setFile(filename);
        this.isOnline = false;
    }

    public FileOperator(String url, boolean isOnline) throws IOException {
        this.isOnline = isOnline;
        if (isOnline) {
            setUrl(url);
        } else {
            setFile(url);
        }
    }

    public void setFile(String filename) throws IOException {
        myFile = new File(filename);
        fileReader = new Scanner(myFile);
        this.isOnline = false;
    }

    public void setUrl(String urlString) throws IOException {
        URL url = new URL(urlString);
        InputStream inputStream = url.openStream();
        fileReader = new Scanner(inputStream);
        this.isOnline = true;
    }
    
    public String readLine() {
        if (fileReader.hasNextLine()) {
            return fileReader.nextLine();
        } else {
            return "exit";
        }
    }
    
    public void close() {
        if (fileReader != null) {
            fileReader.close();
        }
    }
}
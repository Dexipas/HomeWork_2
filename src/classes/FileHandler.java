package classes;

import exceptions.FileException;
import java.io.IOException;
import java.nio.file.*;

public class FileHandler {


    String source = "C:\\Users\\Dexipas\\IdeaProjects\\HomeWork_2\\src\\files\\file.txt";

    public FileHandler(){

    }

    public FileHandler(String source){
        this.source = source;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String read(){
        String result = null;
        try{
            result =  Files.readString(Paths.get(source));
        } catch (NoSuchFileException e){
            throw new FileException("Ошибка при чтении: Файл не найден",e);
        } catch (AccessDeniedException e){
            throw new FileException("Ошибка при чтении: Нету доступа к файлу",e);
        }  catch (IOException e){
            throw new FileException("Сбой при операции ввода/вывода",e);
        }
        return result;
    }


    public void write(String text){
        try{
            Files.write(Paths.get(source),text.getBytes(), StandardOpenOption.APPEND);
        } catch (NoSuchFileException e){
            throw new FileException("Ошибка при записи: Файл не найден",e);
        } catch (AccessDeniedException e){
            throw new FileException("Ошибка при записи: Нету доступа к файлу",e);
        }  catch (IOException e){
            throw new FileException("Сбой при операции ввода/вывода",e);
        }

    }

}

//catch (FileAlreadyExistsException e){
//            throw new FileException("Ошибка при попытке создать файл, который уже существует.",e);
//        }

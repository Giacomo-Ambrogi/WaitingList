package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GestioneFile {
    private String percorsoFile;
    private Gson gson;

    public GestioneFile(String percorsoFile) {
        this.percorsoFile = percorsoFile;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public void leggiConBufferedReader() {
        System.out.println("\n=== Lettura file con BufferedReader ===");
        try (BufferedReader reader = new BufferedReader(new FileReader(percorsoFile))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
            } catch (FileNotFoundException e) {
                System.err.println("Errore: File non trovato - " + percorsoFile);
            } catch (IOException e) {
                System.err.println("Errore durante la lettura del file: " + e.getMessage());
            }
        }

        public List<Abbonato> leggiConGson() {
            List<Abbonato> abbonati = new ArrayList<>();

            try (FileReader reader = new FileReader(percorsoFile)) {
                Type tipoLista = new TypeToken<ArrayList<Abbonato>>(){}.getType();
                abbonati = gson.fromJson(reader, tipoLista);

                System.out.println("\n=== Lettura file con Gson ===");
                System.out.println("Abbonati caricati: " + abbonati.size());
                for (Abbonato abbonato : abbonati) {
                    System.out.println(abbonato);
                }

            } catch (FileNotFoundException e) {
                System.err.println("Errore: File non trovato - " + percorsoFile);
            } catch (IOException e) {
                System.err.println("Errore durante la lettura del file: " + e.getMessage());
            }

            return abbonati;
        }

        public void scriviFile(List<Abbonato> abbonati) {
            try (FileWriter writer = new FileWriter(percorsoFile)) {
                gson.toJson(abbonati, writer);
                System.out.println("\n✓ File JSON aggiornato con successo!");
            } catch (IOException e) {
                System.err.println("Errore durante la scrittura del file: " + e.getMessage());
            }
        }
    }
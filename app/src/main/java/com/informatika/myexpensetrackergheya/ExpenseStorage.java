package com.informatika.myexpensetrackergheya;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;

public class ExpenseStorage {
    private Context context;
    private Gson gson;
    private String fileName = "expenses.json";

    public ExpenseStorage(Context context) {
        this.context = context;
        this.gson = new Gson();
    }

    public void saveExpenses(List<Expense> expenses) {
        String json = gson.toJson(expenses);
        try {
            FileOutputStream fos = context.openFileOutput(fileName, Context.MODE_PRIVATE);
            fos.write(json.getBytes());
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Expense> loadExpenses() {
        try {
            FileInputStream fis = context.openFileInput(fileName);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            StringBuilder jsonBuilder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonBuilder.append(line);
            }
            reader.close();
            fis.close();
            String json = jsonBuilder.toString();
            Type type = new TypeToken<List<Expense>>() {}.getType();
            return gson.fromJson(json, type);
        } catch (IOException e) {
            return null;  // Return null jika file tidak ada atau error
        }
    }
}
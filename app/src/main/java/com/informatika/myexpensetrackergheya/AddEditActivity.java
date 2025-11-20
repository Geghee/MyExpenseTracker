package com.informatika.myexpensetrackergheya;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.DatePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class AddEditActivity extends AppCompatActivity {
    private EditText nameEdit, amountEdit;
    private Spinner categorySpinner;
    private DatePicker datePicker;
    private Button saveButton;
    private ExpenseStorage storage;
    private List<Expense> expenses;
    private Expense editingExpense;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        storage = new ExpenseStorage(this);
        expenses = storage.loadExpenses();

        nameEdit = findViewById(R.id.nameEdit);
        amountEdit = findViewById(R.id.amountEdit);
        categorySpinner = findViewById(R.id.categorySpinner);
        datePicker = findViewById(R.id.datePicker);
        saveButton = findViewById(R.id.saveButton);

        String expenseId = getIntent().getStringExtra("expense_id");
        if (expenseId != null && expenses != null) {
            for (Expense e : expenses) {
                if (e.getId().equals(expenseId)) {
                    editingExpense = e;
                    nameEdit.setText(e.getName());
                    amountEdit.setText(String.valueOf(e.getAmount()));

                    String[] categories = getResources().getStringArray(R.array.categories);
                    int index = -1;
                    for (int i = 0; i < categories.length; i++) {
                        if (categories[i].equals(e.getCategory())) {
                            index = i;
                            break;
                        }
                    }
                    if (index != -1) {
                        categorySpinner.setSelection(index);
                    }
                    break;
                }
            }
        }

        saveButton.setOnClickListener(v -> {
            String name = nameEdit.getText().toString().trim();
            String amountStr = amountEdit.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Nama transaksi wajib diisi", Toast.LENGTH_SHORT).show();
                return;
            }
            if (amountStr.isEmpty()) {
                Toast.makeText(this, "Nominal wajib diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            long amount;
            try {
                amount = Long.parseLong(amountStr);
                if (amount <= 0) {
                    Toast.makeText(this, "Nominal harus lebih dari 0", Toast.LENGTH_SHORT).show();
                    return;
                }
            } catch (NumberFormatException e) {
                try {
                    double doubleAmount = Double.parseDouble(amountStr);
                    amount = (long) doubleAmount;
                } catch (NumberFormatException e2) {
                    Toast.makeText(this, "Nominal harus berupa angka", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            String category = categorySpinner.getSelectedItem().toString();
            int day = datePicker.getDayOfMonth();
            int month = datePicker.getMonth() + 1;
            int year = datePicker.getYear();
            String date = day + "/" + month + "/" + year;

            if (editingExpense != null) {
                editingExpense.setName(name);
                editingExpense.setAmount(amount);
                editingExpense.setCategory(category);
                editingExpense.setDate(date);
            } else {
                expenses.add(new Expense(name, (double) amount, category, date));
            }

            storage.saveExpenses(expenses);
            finish();
        });
    }
}
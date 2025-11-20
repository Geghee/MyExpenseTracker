package com.informatika.myexpensetrackergheya;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import android.widget.TextView;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import android.app.AlertDialog;

public class MainActivity extends AppCompatActivity implements OnExpenseActionListener {
    private RecyclerView recyclerView;
    private ExpenseAdapter adapter;
    private List<Expense> expenses;
    private ExpenseStorage storage;
    private TextView totalText;
    private TextView filterTypeText;
    private NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    private OnExpenseActionListener listener;
    private String currentFilter = "All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        storage = new ExpenseStorage(this);
        expenses = storage.loadExpenses() != null ? storage.loadExpenses() : new ArrayList<>();
        List<Expense> loadedExpenses = storage.loadExpenses();
        expenses = loadedExpenses != null ? loadedExpenses : new ArrayList<>();

        totalText = findViewById(R.id.totalExpenseText);
        filterTypeText = findViewById(R.id.filterTypeText);

        recyclerView = findViewById(R.id.transactionsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ExpenseAdapter(this, expenses, this);
        recyclerView.setAdapter(adapter);

        FloatingActionButton addButton = findViewById(R.id.addButton);
        addButton.setOnClickListener(v -> {
            startActivity(new Intent(this, AddEditActivity.class));
        });

        filterTypeText.setOnClickListener(v -> showFilterDialog());

        applyFilterAndRefreshList();
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Expense> loaded = storage.loadExpenses();
        expenses = loaded != null ? loaded : new ArrayList<>();
        applyFilterAndRefreshList();
    }

    private void applyFilterAndRefreshList() {
        List<Expense> sourceList = this.expenses;
        List<Expense> filteredList = new ArrayList<>();


        if (currentFilter.equals("All")) {
            filteredList.addAll(expenses);
            filterTypeText.setText("Total: Semua Waktu");
        } else if (currentFilter.equals("Week")) {
            filteredList.addAll(ExpenseDateUtil.filterByWeek(expenses));
            filterTypeText.setText("Total: Minggu Ini");
        } else if (currentFilter.equals("Month")) {
            filteredList.addAll(ExpenseDateUtil.filterByMonth(expenses));
            filterTypeText.setText("Total: Bulan Ini");
        }

        adapter.updateList(filteredList);
        updateTotal(filteredList);
    }

    private void showFilterDialog() {
        final String[] filters = {"Semua Waktu", "Minggu Ini", "Bulan Ini"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Pilih Filter Waktu");
        builder.setItems(filters, (dialog, which) -> {
            if (which == 0) currentFilter = "All";
            else if (which == 1) currentFilter = "Week";
            else if (which == 2) currentFilter = "Month";

            applyFilterAndRefreshList();
        });
        builder.show();
    }

    // TAMBAHKAN KEMBALI METHOD INI DI MAINACTIVITY.JAVA
    private void updateTotal(List<Expense> listToSum) {
        double total = 0;
        for (Expense e : listToSum) total += e.getAmount();
        totalText.setText("Total Pengeluaran: " + currencyFormat.format(total));
    }

    @Override
    public void onDataChanged() {
        // Logika ini menggantikan updateTotalAndSave()
        storage.saveExpenses(expenses);
        applyFilterAndRefreshList();
    }

    @Override
    public void onDeleteRequested(Expense expenseToDelete) {
        // 1. Hapus objek dari list lokal
        expenses.remove(expenseToDelete);

        // 2. Simpan list yang sudah diperbarui ke storage (persisten)
        storage.saveExpenses(expenses);

        // 3. Perbarui tampilan total dan refresh list RecyclerView
        // Note: Karena list sudah diupdate di storage, kita panggil refresh
        applyFilterAndRefreshList();
        // Alternatif: adapter.updateList(expenses); updateTotal(expenses);
    }
}
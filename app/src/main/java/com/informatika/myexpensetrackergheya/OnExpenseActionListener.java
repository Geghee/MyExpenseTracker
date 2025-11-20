package com.informatika.myexpensetrackergheya;

public interface OnExpenseActionListener {
    // Dipanggil saat data (add/edit) berhasil diubah
    void onDataChanged();

    // Dipanggil saat tombol HAPUS diklik
    void onDeleteRequested(Expense expense);
}

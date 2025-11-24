<?php

echo "Masukkan nama barang: ";
$nama = trim(fgets(STDIN));

echo "Masukkan harga barang: ";
$harga = floatval(trim(fgets(STDIN)));

echo "Masukkan jumlah beli: ";
$jumlah = intval(trim(fgets(STDIN)));

$total = $harga * $jumlah;

// Diskon 6%
if ($total > 100000) {
    $diskon = $total * 0.06;
} else {
    $diskon = 0;
}

$total_bayar = $total - $diskon;

echo "\n===== STRUK PEMBELIAN =====\n";
echo "Nama Barang     : $nama\n";
echo "Harga Satuan    : $harga\n";
echo "Jumlah Beli     : $jumlah\n";
echo "Total Harga     : $total\n";
echo "Diskon (6%)     : $diskon\n";
echo "Total Bayar     : $total_bayar\n";
echo "===========================\n";


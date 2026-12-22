package com.unpri.charactermanager;

import java.util.ArrayList;
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class ModelCheck {

    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();

        // 1. Rata-rata level saat daftar kosong harus 0
        if (manager.getAverageLevel() != 0.0) {
            throw new AssertionError("Gagal cek 1: rata-rata level saat kosong harus 0.0");
        }

        // 2. Tambah karakter valid berhasil
        Character arjuna = new Character("Arjuna", CharacterType.WARRIOR, 10);
        if (!manager.addCharacter(arjuna) || manager.getTotalCharacters() != 1) {
            throw new AssertionError("Gagal cek 2: karakter valid gagal ditambahkan");
        }

        // 3. Tambah nama duplikat ditolak (mengembalikan false)
        if (manager.addCharacter(new Character("Arjuna", CharacterType.ARCHER, 5))) {
            throw new AssertionError("Gagal cek 3: karakter duplikat seharusnya ditolak");
        }

        // 4. isNameTaken memeriksa tanpa membedakan huruf besar/kecil
        if (!manager.isNameTaken("arjuna")) {
            throw new AssertionError("Gagal cek 4: isNameTaken harus mendeteksi 'arjuna'");
        }

        // 5. Perhitungan rata-rata level akurat
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 20));
        if (manager.getAverageLevel() != 15.0) {
            throw new AssertionError("Gagal cek 5: rata-rata level seharusnya 15.0");
        }

        // 6. Validasi batas level (1-99) dan aturan khusus MAGE (maksimal 60)
        try {
            new Character("Athena", CharacterType.ARCHER, 0);
            throw new AssertionError("Gagal cek 6a: level 0 seharusnya melempar IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // Lolos
        }

        try {
            new Character("Gandalf", CharacterType.MAGE, 65);
            throw new AssertionError("Gagal cek 6b: MAGE level > 60 seharusnya melempar IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // Lolos
        }

        // 7. getAllCharacters() mengembalikan salinan list (enkapsulasi terjaga)
        ArrayList<Character> copy = manager.getAllCharacters();
        copy.clear();
        if (manager.getTotalCharacters() != 2) {
            throw new AssertionError("Gagal cek 7: perubahan pada hasil getAllCharacters() tidak boleh mengubah data asli");
        }

        System.out.println("Semua 7 pemeriksaan ModelCheck BERHASIL!");
    }
}
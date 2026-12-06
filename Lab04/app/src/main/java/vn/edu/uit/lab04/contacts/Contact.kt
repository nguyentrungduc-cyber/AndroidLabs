package vn.edu.uit.lab04.contacts

class Contact(
    var id: Int,
    var name: String,
    var phoneNumber: String
) {
    // Dùng khi thêm mới: id để SQLite tự sinh
    constructor(name: String, phoneNumber: String) : this(0, name, phoneNumber)
}

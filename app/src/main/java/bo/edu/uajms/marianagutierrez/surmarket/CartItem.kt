package bo.edu.uajms.marianagutierrez.surmarket

data class CartItem(
    val nombre: String,
    val precio: Double,
    var cantidad: Int,
    val imagenResId: Int
)

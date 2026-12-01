package bo.edu.uajms.marianagutierrez.surmarket

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class AdapterCart(
    private val context: Context,
    private val listaProductos: MutableList<CartItem>,
    private val onCartUpdated: () -> Unit
) : RecyclerView.Adapter<AdapterCart.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.TXV_ItemCart_Nombre)
        val tvPrecioUnitario: TextView = itemView.findViewById(R.id.TXV_ItemCart_PrecioUnitario)
        val tvSubtotal: TextView = itemView.findViewById(R.id.TXV_ItemCart_Subtotal)
        val tvCantidad: TextView = itemView.findViewById(R.id.TXV_ItemCart_Cantidad)
        val btnMas: TextView = itemView.findViewById(R.id.BTN_ItemCart_Mas)
        val btnMenos: TextView = itemView.findViewById(R.id.BTN_ItemCart_Menos)
        val btnEliminar: ImageView = itemView.findViewById(R.id.BTN_ItemCart_Eliminar)
        val imgProducto: ImageView = itemView.findViewById(R.id.IMG_ItemCart_Producto)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = listaProductos[position]

        holder.tvNombre.text = item.nombre
        holder.tvPrecioUnitario.text = String.format(Locale.US, "Precio: %.2f Bs.", item.precio)
        holder.tvCantidad.text = item.cantidad.toString()
        holder.imgProducto.setImageResource(item.imagenResId)

        val subtotalItem = item.precio * item.cantidad
        holder.tvSubtotal.text = String.format(Locale.US, "%.2f Bs.", subtotalItem)

        holder.btnMas.setOnClickListener {
            Toast.makeText(context, "MAS", Toast.LENGTH_SHORT).show()
            item.cantidad++
            notifyItemChanged(holder.adapterPosition)
            onCartUpdated()
        }

        holder.btnMenos.setOnClickListener {
            Toast.makeText(context, "MENOS", Toast.LENGTH_SHORT).show()
            if (item.cantidad > 1) {
                item.cantidad--
                notifyItemChanged(holder.adapterPosition)
                onCartUpdated()
            }
        }

        holder.btnEliminar.setOnClickListener {
            Toast.makeText(context, "SE VACIÓ EL CARRITO", Toast.LENGTH_SHORT).show()
            listaProductos.clear()
            notifyDataSetChanged()
            onCartUpdated()
        }
    }

    override fun getItemCount(): Int = listaProductos.size
}
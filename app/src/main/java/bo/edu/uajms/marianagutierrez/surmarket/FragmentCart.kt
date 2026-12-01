package bo.edu.uajms.marianagutierrez.surmarket

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class FragmentCart : Fragment() {

    private lateinit var recyclerCarrito: RecyclerView
    private lateinit var adapterCart: AdapterCart
    private lateinit var listaProductos: MutableList<CartItem>
    private lateinit var tvSubtotal: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnFinalizar: Button
    private lateinit var btnVaciar: LinearLayout

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_cart, container, false)

        recyclerCarrito = view.findViewById(R.id.RCV_FRGCart_Items)
        tvSubtotal = view.findViewById(R.id.TXV_FRGCart_Subtotal)
        tvTotal = view.findViewById(R.id.TXV_FRGCart_Total)
        btnFinalizar = view.findViewById(R.id.BTN_FRGCart_Finalizar)
        btnVaciar = view.findViewById(R.id.BTN_FRGCart_Vaciar)

        listaProductos = mutableListOf(
            CartItem("Té Verde Mate", 4.99, 1, R.mipmap.ic_launcher),
            CartItem("Fideo", 2.50, 2, R.mipmap.ic_launcher),
            CartItem("Dulce de Leche", 3.75, 1, R.mipmap.ic_launcher),
            CartItem("Ace Patito", 1.25, 1, R.mipmap.ic_launcher)
        )

        recyclerCarrito.layoutManager = LinearLayoutManager(requireContext())
        adapterCart = AdapterCart(requireContext(), listaProductos) {
            actualizarTotales()
        }
        recyclerCarrito.adapter = adapterCart

        actualizarTotales()

        btnFinalizar.setOnClickListener {
            Toast.makeText(requireContext(), "GRACIAS POR SU COMPRA", Toast.LENGTH_SHORT).show()
        }

        btnVaciar.setOnClickListener {
            Toast.makeText(requireContext(), "SE VACIÓ EL CARRITO", Toast.LENGTH_SHORT).show()
            listaProductos.clear()
            adapterCart.notifyDataSetChanged()
            actualizarTotales()
        }

        return view
    }

    private fun actualizarTotales() {
        val total = listaProductos.sumOf { it.precio * it.cantidad }
        tvSubtotal.text = String.format(Locale.US, "%.2f Bs.", total)
        tvTotal.text = String.format(Locale.US, "%.2f Bs.", total)
    }
}

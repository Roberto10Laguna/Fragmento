import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;


public class DetalleFragment extends Fragment {

    public static DetalleFragment newInstance(int foto, String info) {
        DetalleFragment f = new DetalleFragment();
        Bundle datos = new Bundle();
        datos.putInt("p1", foto);
        datos.putString("p2", info);
        f.setArguments(datos);
        return f;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_detalle, container, false);

        ImageView iv = v.findViewById(R.id.imgAnimal);
        TextView tv = v.findViewById(R.id.txtDescripcion);

        if (getArguments() != null) {
            iv.setImageResource(getArguments().getInt("p1"));
            tv.setText(getArguments().getString("p2"));
        }
        return v;
    }
}

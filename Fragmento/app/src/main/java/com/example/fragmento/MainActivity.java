import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    ListView lista;
    String[] nombres = {"Gato", "Perro"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lista = findViewById(R.id.miLista);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nombres);
        lista.setAdapter(adapter);

        lista.setOnItemClickListener((adapterView, view, i, l) -> {
            DetalleFragment fragmento;

            if (i == 0) {

                fragmento = DetalleFragment.newInstance(R.drawable.gato, "Este es un gato doméstico.");
            } else {

                fragmento = DetalleFragment.newInstance(R.drawable.perro, "Este es un perro fiel.");
            }


            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.contenedor_fragment, fragmento)
                    .commit();
        });
    }
}

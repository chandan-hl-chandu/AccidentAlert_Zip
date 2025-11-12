package com.example.accident;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import retrofit2.*;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.List;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {
    private GoogleMap mMap;
    private ApiService api;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://10.0.2.2:8080/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        api = retrofit.create(ApiService.class);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;
        api.getAccidents().enqueue(new Callback<List<Accident>>() {
            @Override
            public void onResponse(Call<List<Accident>> call, Response<List<Accident>> response) {
                List<Accident> list = response.body();
                if (list != null) {
                    for (Accident a : list) {
                        LatLng loc = new LatLng(a.getLatitude(), a.getLongitude());
                        mMap.addMarker(new MarkerOptions().position(loc).title("Accident"));
                    }
                }
            }
            @Override
            public void onFailure(Call<List<Accident>> call, Throwable t) {}
        });
    }
}

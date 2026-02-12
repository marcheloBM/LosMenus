package com.example.duoc.losmenus;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.app.ListActivity;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

public class MainActivity extends ListActivity {

    TextView seleccion;
    String[]items = {"item1","item2","item3","item4","item5","item6","item7","item8","item9","item10"};

    public static final int PRIMERO = Menu.FIRST;
    public static final int SEGUNDO = Menu.FIRST + 1;
    public static final int TERCERO = Menu.FIRST + 2;
    public static final int CUARTO = Menu.FIRST + 3;
    public static final int QUINTO = Menu.FIRST + 4;
    public static final int SEXTO = Menu.FIRST + 5;
    public static final int SEPTIMO = Menu.FIRST + 6;
    public static final int OCTAVO = Menu.FIRST + 7;
    public static final int NOVENO = Menu.FIRST + 8;
    public static final int DECIMO = Menu.FIRST + 9;

    @Override
    protected void onCreate(Bundle ciclo) {
        super.onCreate(ciclo);
        setContentView(R.layout.activity_main);

        setListAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, items));
        seleccion=(TextView)findViewById(R.id.seleccion);
        registerForContextMenu(getListView());
    }

    public void onListItemClick(ListView parent,View v,int posicion,long id){
        seleccion.setText(items[posicion]);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu,View v,ContextMenu.ContextMenuInfo menuInfo){
        poblarMenu(menu);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        poblarMenu(menu);
        return (super.onCreateOptionsMenu(menu));
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item){
        return (aplicarCambios(item))||super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item){
        return (aplicarCambios(item))||super.onContextItemSelected(item);
    }

    public void poblarMenu(Menu menu){
        menu.add(Menu.NONE, PRIMERO, Menu.NONE,"1 Pixel");
        menu.add(Menu.NONE, SEGUNDO, Menu.NONE,"2 Pixel");
        menu.add(Menu.NONE, TERCERO, Menu.NONE,"3 Pixel");
        menu.add(Menu.NONE, CUARTO, Menu.NONE,"16 Pixel");
        menu.add(Menu.NONE, QUINTO, Menu.NONE,"24 Pixel");
        menu.add(Menu.NONE, SEXTO, Menu.NONE,"32 Pixel");
        menu.add(Menu.NONE, SEPTIMO, Menu.NONE,"64 Pixel");
        menu.add(Menu.NONE, OCTAVO, Menu.NONE,"128 Pixel");
        menu.add(Menu.NONE, NOVENO, Menu.NONE,"256 Pixel");
        menu.add(Menu.NONE, DECIMO, Menu.NONE,"512 Pixel");

    }

    public boolean aplicarCambios(MenuItem item){
        switch (item.getItemId()){
            case PRIMERO:
                getListView().setDividerHeight(1);
                return (true);
            case SEGUNDO:
                getListView().setDividerHeight(2);
                return (true);
            case TERCERO:
                getListView().setDividerHeight(3);
                return (true);
            case CUARTO:
                getListView().setDividerHeight(16);
                return (true);
            case QUINTO:
                getListView().setDividerHeight(24);
                return (true);
            case SEXTO:
                getListView().setDividerHeight(32);
                return (true);
            case SEPTIMO:
                getListView().setDividerHeight(64);
                return (true);
            case OCTAVO:
                getListView().setDividerHeight(128);
                return (true);
            case NOVENO:
                getListView().setDividerHeight(256);
                return (true);
            case DECIMO:
                getListView().setDividerHeight(512);
                return (true);
        }
        return (false);
    }


}

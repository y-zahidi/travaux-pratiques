package com.example.tp09
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
class GroupeAdapter(context:Context,private val groupes:List<Groupe>):BaseAdapter(){
 private val inflater=LayoutInflater.from(context)
 private data class Holder(val code:TextView,val effectif:TextView)
 override fun getCount()=groupes.size
 override fun getItem(position:Int)=groupes[position]
 override fun getItemId(position:Int)=position.toLong()
 override fun getView(position:Int,convertView:View?,parent:ViewGroup):View{
  val view:View;val holder:Holder
  if(convertView==null){view=inflater.inflate(R.layout.item_groupe,parent,false);holder=Holder(view.findViewById(R.id.txtCode),view.findViewById(R.id.txtEffectif));view.tag=holder}
  else{view=convertView;holder=view.tag as Holder}
  val groupe=getItem(position);holder.code.text=groupe.code;holder.effectif.text=view.resources.getQuantityString(R.plurals.effectif_groupe,groupe.effectif,groupe.effectif);return view
 }
}

import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';

type Customer = { id:number; name:string; email:string };
type Product = { id:number; name:string; price:number; quantity:number };
type Bill = { id:number; billingDate:string; customerName:string; total:number; productItems:{productName:string;price:number;quantity:number}[] };

@Component({
 selector:'app-root', standalone:true, imports:[CommonModule,FormsModule],
 template:`
 <main class="shell">
  <header><div><span class="eyebrow">ESPACE DE GESTION</span><h1>Facturation</h1><p>Clients, catalogue et suivi des factures</p></div><span class="status">● API Gateway · :8080</span></header>
  <section class="stats">
   <article><small>Clients</small><strong>{{customers.length}}</strong></article>
   <article><small>Produits</small><strong>{{products.length}}</strong></article>
   <article><small>Factures</small><strong>{{bills.length}}</strong></article>
   <article><small>Chiffre facturé</small><strong>{{totalBilled | number:'1.2-2'}} DH</strong></article>
  </section>
  <section class="grid">
   <article class="panel"><h2>Nouveau client</h2>
    <form (ngSubmit)="addCustomer()"><input name="customerName" [(ngModel)]="customerName" placeholder="Nom complet" required><input name="customerEmail" [(ngModel)]="customerEmail" type="email" placeholder="Adresse e-mail" required><button>Ajouter le client</button></form>
    <h3>Clients enregistrés</h3><p class="muted" *ngFor="let c of customers">{{c.name}} <span>{{c.email}}</span></p>
   </article>
   <article class="panel"><h2>Nouveau produit</h2>
    <form (ngSubmit)="addProduct()"><input name="productName" [(ngModel)]="productName" placeholder="Nom du produit" required><input name="productPrice" [(ngModel)]="productPrice" type="number" min="0" step=".01" placeholder="Prix (DH)" required><input name="productQty" [(ngModel)]="productQty" type="number" min="0" placeholder="Quantité" required><button>Ajouter le produit</button></form>
    <h3>Catalogue</h3><p class="muted" *ngFor="let p of products">{{p.name}} <span>{{p.price | number:'1.2-2'}} DH · Stock {{p.quantity}}</span></p>
   </article>
  </section>
  <section class="panel invoice"><h2>Créer une facture</h2>
   <form (ngSubmit)="createBill()"><select name="customer" [(ngModel)]="selectedCustomer" required><option [ngValue]="null">Choisir un client</option><option *ngFor="let c of customers" [ngValue]="c.id">{{c.name}}</option></select>
    <div class="line" *ngFor="let line of billLines;let i=index"><select [name]="'product'+i" [(ngModel)]="line.productId"><option [ngValue]="null">Choisir un produit</option><option *ngFor="let p of products" [ngValue]="p.id">{{p.name}} — {{p.price}} DH</option></select><input [name]="'qty'+i" type="number" min="1" [(ngModel)]="line.quantity"><button type="button" class="secondary" (click)="removeLine(i)">×</button></div>
    <button type="button" class="secondary" (click)="addLine()">+ Ajouter une ligne</button><button [disabled]="!customers.length || !products.length">Enregistrer la facture</button>
   </form>
  </section>
  <section class="panel"><h2>Dernières factures</h2><div class="bill" *ngFor="let b of bills"><div><b>Facture #{{b.id}}</b><small>{{b.billingDate}} · {{b.customerName}}</small></div><strong>{{b.total | number:'1.2-2'}} DH</strong></div><p class="muted" *ngIf="!bills.length">Aucune facture pour le moment.</p></section>
  <p class="message" *ngIf="message">{{message}}</p>
 </main>`,
})
export class AppComponent implements OnInit {
 private http=inject(HttpClient);
 customers:Customer[]=[]; products:Product[]=[]; bills:Bill[]=[];
 customerName='';customerEmail='';productName='';productPrice=0;productQty=0;
 selectedCustomer:number|null=null;billLines:{productId:number|null;quantity:number}[]=[{productId:null,quantity:1}];
 message=''; totalBilled=0;
 ngOnInit(){this.refresh();}
 refresh(){this.http.get<Customer[]>('/customers').subscribe({next:x=>this.customers=x,error:()=>this.message='API clients indisponible'});this.http.get<Product[]>('/products').subscribe({next:x=>this.products=x,error:()=>this.message='API produits indisponible'});this.http.get<Bill[]>('/bills').subscribe({next:x=>{this.bills=x;this.totalBilled=x.reduce((s,b)=>s+b.total,0)},error:()=>this.message='API factures indisponible'});}
 addCustomer(){this.http.post('/customers',{name:this.customerName,email:this.customerEmail}).subscribe({next:()=>{this.customerName='';this.customerEmail='';this.message='Client ajouté.';this.refresh()},error:()=>this.message='Échec de création du client.'});}
 addProduct(){this.http.post('/products',{name:this.productName,price:this.productPrice,quantity:this.productQty}).subscribe({next:()=>{this.productName='';this.productPrice=0;this.productQty=0;this.message='Produit ajouté.';this.refresh()},error:()=>this.message='Échec de création du produit.'});}
 addLine(){this.billLines.push({productId:null,quantity:1});}
 removeLine(i:number){if(this.billLines.length>1)this.billLines.splice(i,1);}
 createBill(){this.http.post('/bills',{customerId:this.selectedCustomer,productItems:this.billLines}).subscribe({next:()=>{this.message='Facture créée avec succès.';this.billLines=[{productId:null,quantity:1}];this.refresh()},error:()=>this.message='Échec de création. Vérifiez le client et les produits.'});}
}

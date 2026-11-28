package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.appcompat.app.AlertController;
import com.apple.android.music.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f29414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f29415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f29416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExpandedMenuView f29417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j.a f29418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f29419f;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29420a = -1;

        public a() {
            b();
        }

        public final void b() {
            f fVar = d.this.f29416c;
            h hVar = fVar.f29449v;
            if (hVar != null) {
                fVar.i();
                ArrayList<h> arrayList = fVar.f29438j;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayList.get(i10) == hVar) {
                        this.f29420a = i10;
                        return;
                    }
                }
            }
            this.f29420a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final h getItem(int i10) {
            d dVar = d.this;
            f fVar = dVar.f29416c;
            fVar.i();
            ArrayList<h> arrayList = fVar.f29438j;
            dVar.getClass();
            int i11 = this.f29420a;
            if (i11 >= 0 && i10 >= i11) {
                i10++;
            }
            return arrayList.get(i10);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            d dVar = d.this;
            f fVar = dVar.f29416c;
            fVar.i();
            int size = fVar.f29438j.size();
            dVar.getClass();
            return this.f29420a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = d.this.f29415b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((k.a) view).c(getItem(i10));
            return view;
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
            b();
            super.notifyDataSetChanged();
        }
    }

    public d(Context context) {
        this.f29414a = context;
        this.f29415b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(f fVar, boolean z10) {
        j.a aVar = this.f29418e;
        if (aVar != null) {
            aVar.c(fVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void d(j.a aVar) {
        throw null;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean e(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f29417d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean g(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        g gVar = new g();
        gVar.f29451a = mVar;
        Context context = mVar.f29429a;
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(context);
        d dVar = new d(aVar.getContext());
        gVar.f29453c = dVar;
        dVar.f29418e = gVar;
        mVar.b(dVar, context);
        d dVar2 = gVar.f29453c;
        if (dVar2.f29419f == null) {
            dVar2.f29419f = dVar2.new a();
        }
        a aVar2 = dVar2.f29419f;
        AlertController.b bVar = aVar.f29340a;
        bVar.f29323m = aVar2;
        bVar.f29324n = gVar;
        View view = mVar.f29442o;
        if (view != null) {
            bVar.f29316e = view;
        } else {
            bVar.f29314c = mVar.f29441n;
            aVar.setTitle(mVar.f29440m);
        }
        bVar.f29322k = gVar;
        androidx.appcompat.app.d dVarCreate = aVar.create();
        gVar.f29452b = dVarCreate;
        dVarCreate.setOnDismissListener(gVar);
        WindowManager.LayoutParams attributes = gVar.f29452b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        gVar.f29452b.show();
        j.a aVar3 = this.f29418e;
        if (aVar3 == null) {
            return true;
        }
        aVar3.d(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable h() {
        if (this.f29417d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f29417d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean i(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void j(boolean z10) {
        a aVar = this.f29419f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean k() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(Context context, f fVar) {
        if (this.f29414a != null) {
            this.f29414a = context;
            if (this.f29415b == null) {
                this.f29415b = LayoutInflater.from(context);
            }
        }
        this.f29416c = fVar;
        a aVar = this.f29419f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f29416c.q(this.f29419f.getItem(i10), this, 0);
    }
}

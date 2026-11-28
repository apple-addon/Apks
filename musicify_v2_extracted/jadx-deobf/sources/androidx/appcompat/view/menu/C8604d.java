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
import androidx.appcompat.app.DialogInterfaceC8598d;
import com.apple.android.music.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8604d implements InterfaceC8610j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Context f29837a;

    /* JADX INFO: renamed from: b */
    public LayoutInflater f29838b;

    /* JADX INFO: renamed from: c */
    public C8606f f29839c;

    /* JADX INFO: renamed from: d */
    public ExpandedMenuView f29840d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8610j.a f29841e;

    /* JADX INFO: renamed from: f */
    public a f29842f;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a */
        public int f29843a = -1;

        public a() {
            m11229b();
        }

        /* JADX INFO: renamed from: b */
        public final void m11229b() {
            C8606f c8606f = C8604d.this.f29839c;
            C8608h c8608h = c8606f.f29873v;
            if (c8608h != null) {
                c8606f.m11241i();
                ArrayList<C8608h> arrayList = c8606f.f29861j;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayList.get(i10) == c8608h) {
                        this.f29843a = i10;
                        return;
                    }
                }
            }
            this.f29843a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final C8608h getItem(int i10) {
            C8604d c8604d = C8604d.this;
            C8606f c8606f = c8604d.f29839c;
            c8606f.m11241i();
            ArrayList<C8608h> arrayList = c8606f.f29861j;
            c8604d.getClass();
            int i11 = this.f29843a;
            if (i11 >= 0 && i10 >= i11) {
                i10++;
            }
            return arrayList.get(i10);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            C8604d c8604d = C8604d.this;
            C8606f c8606f = c8604d.f29839c;
            c8606f.m11241i();
            int size = c8606f.f29861j.size();
            c8604d.getClass();
            return this.f29843a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = C8604d.this.f29838b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((InterfaceC8611k.a) view).mo11198c(getItem(i10));
            return view;
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
            m11229b();
            super.notifyDataSetChanged();
        }
    }

    public C8604d(Context context) {
        this.f29837a = context;
        this.f29838b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: c */
    public final void mo11209c(C8606f c8606f, boolean z10) {
        InterfaceC8610j.a aVar = this.f29841e;
        if (aVar != null) {
            aVar.mo11260c(c8606f, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: d */
    public final void mo11210d(InterfaceC8610j.a aVar) {
        throw null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: e */
    public final boolean mo11205e(C8608h c8608h) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: f */
    public final void mo11211f(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f29840d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: g */
    public final boolean mo11212g(SubMenuC8613m subMenuC8613m) {
        if (!subMenuC8613m.hasVisibleItems()) {
            return false;
        }
        DialogInterfaceOnKeyListenerC8607g dialogInterfaceOnKeyListenerC8607g = new DialogInterfaceOnKeyListenerC8607g();
        dialogInterfaceOnKeyListenerC8607g.f29876a = subMenuC8613m;
        Context context = subMenuC8613m.f29852a;
        DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(context);
        C8604d c8604d = new C8604d(aVar.getContext());
        dialogInterfaceOnKeyListenerC8607g.f29878c = c8604d;
        c8604d.f29841e = dialogInterfaceOnKeyListenerC8607g;
        subMenuC8613m.m11234b(c8604d, context);
        C8604d c8604d2 = dialogInterfaceOnKeyListenerC8607g.f29878c;
        if (c8604d2.f29842f == null) {
            c8604d2.f29842f = c8604d2.new a();
        }
        a aVar2 = c8604d2.f29842f;
        AlertController.C8592b c8592b = aVar.f29760a;
        c8592b.f29743m = aVar2;
        c8592b.f29744n = dialogInterfaceOnKeyListenerC8607g;
        View view = subMenuC8613m.f29866o;
        if (view != null) {
            c8592b.f29735e = view;
        } else {
            c8592b.f29733c = subMenuC8613m.f29865n;
            aVar.setTitle(subMenuC8613m.f29864m);
        }
        c8592b.f29741k = dialogInterfaceOnKeyListenerC8607g;
        DialogInterfaceC8598d dialogInterfaceC8598dCreate = aVar.create();
        dialogInterfaceOnKeyListenerC8607g.f29877b = dialogInterfaceC8598dCreate;
        dialogInterfaceC8598dCreate.setOnDismissListener(dialogInterfaceOnKeyListenerC8607g);
        WindowManager.LayoutParams attributes = dialogInterfaceOnKeyListenerC8607g.f29877b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        dialogInterfaceOnKeyListenerC8607g.f29877b.show();
        InterfaceC8610j.a aVar3 = this.f29841e;
        if (aVar3 == null) {
            return true;
        }
        aVar3.mo11261d(subMenuC8613m);
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    public final int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: h */
    public final Parcelable mo11213h() {
        if (this.f29840d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f29840d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: i */
    public final boolean mo11206i(C8608h c8608h) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: j */
    public final void mo11214j(boolean z10) {
        a aVar = this.f29842f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: k */
    public final boolean mo11215k() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8610j
    /* JADX INFO: renamed from: l */
    public final void mo11228l(Context context, C8606f c8606f) {
        if (this.f29837a != null) {
            this.f29837a = context;
            if (this.f29838b == null) {
                this.f29838b = LayoutInflater.from(context);
            }
        }
        this.f29839c = c8606f;
        a aVar = this.f29842f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f29839c.m11249q(this.f29842f.getItem(i10), this, 0);
    }
}

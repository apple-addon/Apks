package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8605e extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public final C8606f f29845a;

    /* JADX INFO: renamed from: b */
    public int f29846b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f29847c;

    /* JADX INFO: renamed from: d */
    public final boolean f29848d;

    /* JADX INFO: renamed from: e */
    public final LayoutInflater f29849e;

    /* JADX INFO: renamed from: f */
    public final int f29850f;

    public C8605e(C8606f c8606f, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f29848d = z10;
        this.f29849e = layoutInflater;
        this.f29845a = c8606f;
        this.f29850f = i10;
        m11231b();
    }

    /* JADX INFO: renamed from: b */
    public final void m11231b() {
        C8606f c8606f = this.f29845a;
        C8608h c8608h = c8606f.f29873v;
        if (c8608h != null) {
            c8606f.m11241i();
            ArrayList<C8608h> arrayList = c8606f.f29861j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10) == c8608h) {
                    this.f29846b = i10;
                    return;
                }
            }
        }
        this.f29846b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C8608h getItem(int i10) {
        ArrayList<C8608h> arrayListM11244l;
        C8606f c8606f = this.f29845a;
        if (this.f29848d) {
            c8606f.m11241i();
            arrayListM11244l = c8606f.f29861j;
        } else {
            arrayListM11244l = c8606f.m11244l();
        }
        int i11 = this.f29846b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListM11244l.get(i10);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList<C8608h> arrayListM11244l;
        C8606f c8606f = this.f29845a;
        if (this.f29848d) {
            c8606f.m11241i();
            arrayListM11244l = c8606f.f29861j;
        } else {
            arrayListM11244l = c8606f.m11244l();
        }
        return this.f29846b < 0 ? arrayListM11244l.size() : arrayListM11244l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        boolean z10 = false;
        if (view == null) {
            view = this.f29849e.inflate(this.f29850f, viewGroup, false);
        }
        int i11 = getItem(i10).f29883b;
        int i12 = i10 - 1;
        int i13 = i12 >= 0 ? getItem(i12).f29883b : i11;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f29845a.mo11245m() && i11 != i13) {
            z10 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z10);
        InterfaceC8611k.a aVar = (InterfaceC8611k.a) view;
        if (this.f29847c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo11198c(getItem(i10));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m11231b();
        super.notifyDataSetChanged();
    }
}

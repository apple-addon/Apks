package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f29422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29423b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f29426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29427f;

    public e(f fVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f29425d = z10;
        this.f29426e = layoutInflater;
        this.f29422a = fVar;
        this.f29427f = i10;
        b();
    }

    public final void b() {
        f fVar = this.f29422a;
        h hVar = fVar.f29449v;
        if (hVar != null) {
            fVar.i();
            ArrayList<h> arrayList = fVar.f29438j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10) == hVar) {
                    this.f29423b = i10;
                    return;
                }
            }
        }
        this.f29423b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final h getItem(int i10) {
        ArrayList<h> arrayListL;
        f fVar = this.f29422a;
        if (this.f29425d) {
            fVar.i();
            arrayListL = fVar.f29438j;
        } else {
            arrayListL = fVar.l();
        }
        int i11 = this.f29423b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListL.get(i10);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList<h> arrayListL;
        f fVar = this.f29422a;
        if (this.f29425d) {
            fVar.i();
            arrayListL = fVar.f29438j;
        } else {
            arrayListL = fVar.l();
        }
        return this.f29423b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        boolean z10 = false;
        if (view == null) {
            view = this.f29426e.inflate(this.f29427f, viewGroup, false);
        }
        int i11 = getItem(i10).f29458b;
        int i12 = i10 - 1;
        int i13 = i12 >= 0 ? getItem(i12).f29458b : i11;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f29422a.m() && i11 != i13) {
            z10 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z10);
        k.a aVar = (k.a) view;
        if (this.f29424c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i10));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        b();
        super.notifyDataSetChanged();
    }
}

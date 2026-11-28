package p365rf;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p001if.c;
import p365rf.i;

/* JADX INFO: renamed from: rf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6254b<T extends i<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f74958a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f74959b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.a f74960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f74962e;

    public final boolean a(i<T> iVar) {
        int id2 = iVar.getId();
        HashSet hashSet = this.f74959b;
        if (hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        i<T> iVar2 = (i) this.f74958a.get(Integer.valueOf(c()));
        if (iVar2 != null) {
            e(iVar2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id2));
        if (!iVar.isChecked()) {
            iVar.setChecked(true);
        }
        return zAdd;
    }

    public final ArrayList b(c cVar) {
        HashSet hashSet = new HashSet(this.f74959b);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < cVar.getChildCount(); i10++) {
            View childAt = cVar.getChildAt(i10);
            if ((childAt instanceof i) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public final int c() {
        if (!this.f74961d) {
            return -1;
        }
        HashSet hashSet = this.f74959b;
        if (hashSet.isEmpty()) {
            return -1;
        }
        return ((Integer) hashSet.iterator().next()).intValue();
    }

    public final void d() {
        c.a aVar = this.f74960c;
        if (aVar != null) {
            new HashSet(this.f74959b);
            c cVar = c.this;
            c.e eVar = cVar.f59844g;
            if (eVar != null) {
                cVar.f59845h.b(cVar);
                c cVar2 = c.this;
                if (cVar2.f59845h.f74961d) {
                    cVar2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    public final boolean e(i<T> iVar, boolean z10) {
        int id2 = iVar.getId();
        HashSet hashSet = this.f74959b;
        if (!hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (z10 && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id2))) {
            iVar.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id2));
        if (iVar.isChecked()) {
            iVar.setChecked(false);
        }
        return zRemove;
    }
}

package p855rf;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p695if.C19174c;
import p855rf.InterfaceC22969i;

/* JADX INFO: renamed from: rf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22962b<T extends InterfaceC22969i<T>> {

    /* JADX INFO: renamed from: a */
    public final HashMap f76680a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashSet f76681b = new HashSet();

    /* JADX INFO: renamed from: c */
    public C19174c.a f76682c;

    /* JADX INFO: renamed from: d */
    public boolean f76683d;

    /* JADX INFO: renamed from: e */
    public boolean f76684e;

    /* JADX INFO: renamed from: a */
    public final boolean m29281a(InterfaceC22969i<T> interfaceC22969i) {
        int id2 = interfaceC22969i.getId();
        HashSet hashSet = this.f76681b;
        if (hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        InterfaceC22969i<T> interfaceC22969i2 = (InterfaceC22969i) this.f76680a.get(Integer.valueOf(m29283c()));
        if (interfaceC22969i2 != null) {
            m29285e(interfaceC22969i2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id2));
        if (!interfaceC22969i.isChecked()) {
            interfaceC22969i.setChecked(true);
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m29282b(C19174c c19174c) {
        HashSet hashSet = new HashSet(this.f76681b);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c19174c.getChildCount(); i10++) {
            View childAt = c19174c.getChildAt(i10);
            if ((childAt instanceof InterfaceC22969i) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final int m29283c() {
        if (!this.f76683d) {
            return -1;
        }
        HashSet hashSet = this.f76681b;
        if (hashSet.isEmpty()) {
            return -1;
        }
        return ((Integer) hashSet.iterator().next()).intValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m29284d() {
        C19174c.a aVar = this.f76682c;
        if (aVar != null) {
            new HashSet(this.f76681b);
            C19174c c19174c = C19174c.this;
            C19174c.e eVar = c19174c.f61412g;
            if (eVar != null) {
                c19174c.f61413h.m29282b(c19174c);
                C19174c c19174c2 = C19174c.this;
                if (c19174c2.f61413h.f76683d) {
                    c19174c2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m29285e(InterfaceC22969i<T> interfaceC22969i, boolean z10) {
        int id2 = interfaceC22969i.getId();
        HashSet hashSet = this.f76681b;
        if (!hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (z10 && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id2))) {
            interfaceC22969i.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id2));
        if (interfaceC22969i.isChecked()) {
            interfaceC22969i.setChecked(false);
        }
        return zRemove;
    }
}

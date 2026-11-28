package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17236r extends AbstractC17201m {

    /* JADX INFO: renamed from: c */
    public final ArrayList f55313c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f55314d;

    /* JADX INFO: renamed from: e */
    public final C17204m2 f55315e;

    public C17236r(C17236r c17236r) {
        super(c17236r.f55258a);
        ArrayList arrayList = new ArrayList(c17236r.f55313c.size());
        this.f55313c = arrayList;
        arrayList.addAll(c17236r.f55313c);
        ArrayList arrayList2 = new ArrayList(c17236r.f55314d.size());
        this.f55314d = arrayList2;
        arrayList2.addAll(c17236r.f55314d);
        this.f55315e = c17236r.f55315e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo21220a(C17204m2 c17204m2, List<InterfaceC17229q> list) {
        C17278x c17278x;
        C17204m2 c17204m2M21602d = this.f55315e.m21602d();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f55313c;
            int size = arrayList.size();
            c17278x = InterfaceC17229q.f55292v;
            if (i10 >= size) {
                break;
            }
            if (i10 < list.size()) {
                c17204m2M21602d.m21603e((String) arrayList.get(i10), c17204m2.f55261b.m20744a(c17204m2, list.get(i10)));
            } else {
                c17204m2M21602d.m21603e((String) arrayList.get(i10), c17278x);
            }
            i10++;
        }
        for (InterfaceC17229q interfaceC17229q : this.f55314d) {
            C16944C c16944c = c17204m2M21602d.f55261b;
            InterfaceC17229q interfaceC17229qM20744a = c16944c.m20744a(c17204m2M21602d, interfaceC17229q);
            if (interfaceC17229qM20744a instanceof C17250t) {
                interfaceC17229qM20744a = c16944c.m20744a(c17204m2M21602d, interfaceC17229q);
            }
            if (interfaceC17229qM20744a instanceof C17187k) {
                return ((C17187k) interfaceC17229qM20744a).f55236a;
            }
        }
        return c17278x;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m, com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: c */
    public final InterfaceC17229q mo21454c() {
        return new C17236r(this);
    }

    public C17236r(String str, ArrayList arrayList, List list, C17204m2 c17204m2) {
        super(str);
        this.f55313c = new ArrayList();
        this.f55315e = c17204m2;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f55313c.add(((InterfaceC17229q) it.next()).mo21456e());
            }
        }
        this.f55314d = new ArrayList(list);
    }
}

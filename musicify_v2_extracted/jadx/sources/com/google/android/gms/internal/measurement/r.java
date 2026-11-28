package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f53868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f53869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4646m2 f53870e;

    public r(r rVar) {
        super(rVar.f53814a);
        ArrayList arrayList = new ArrayList(rVar.f53868c.size());
        this.f53868c = arrayList;
        arrayList.addAll(rVar.f53868c);
        ArrayList arrayList2 = new ArrayList(rVar.f53869d.size());
        this.f53869d = arrayList2;
        arrayList2.addAll(rVar.f53869d);
        this.f53870e = rVar.f53870e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final InterfaceC4671q a(C4646m2 c4646m2, List<InterfaceC4671q> list) {
        C4719x c4719x;
        C4646m2 c4646m2D = this.f53870e.d();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f53868c;
            int size = arrayList.size();
            c4719x = InterfaceC4671q.f53848v;
            if (i10 >= size) {
                break;
            }
            if (i10 < list.size()) {
                c4646m2D.e((String) arrayList.get(i10), c4646m2.f53817b.a(c4646m2, list.get(i10)));
            } else {
                c4646m2D.e((String) arrayList.get(i10), c4719x);
            }
            i10++;
        }
        for (InterfaceC4671q interfaceC4671q : this.f53869d) {
            C c10 = c4646m2D.f53817b;
            InterfaceC4671q interfaceC4671qA = c10.a(c4646m2D, interfaceC4671q);
            if (interfaceC4671qA instanceof C4691t) {
                interfaceC4671qA = c10.a(c4646m2D, interfaceC4671q);
            }
            if (interfaceC4671qA instanceof C4629k) {
                return ((C4629k) interfaceC4671qA).f53792a;
            }
        }
        return c4719x;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m, com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q c() {
        return new r(this);
    }

    public r(String str, ArrayList arrayList, List list, C4646m2 c4646m2) {
        super(str);
        this.f53868c = new ArrayList();
        this.f53870e = c4646m2;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f53868c.add(((InterfaceC4671q) it.next()).e());
            }
        }
        this.f53869d = new ArrayList(list);
    }
}

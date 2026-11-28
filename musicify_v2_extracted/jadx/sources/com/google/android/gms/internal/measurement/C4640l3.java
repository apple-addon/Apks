package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4640l3 extends AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4580d f53807c;

    public C4640l3(C4580d c4580d) {
        super("internal.eventLogger");
        this.f53807c = c4580d;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final InterfaceC4671q a(C4646m2 c4646m2, List<InterfaceC4671q> list) {
        C4735z1.e(3, this.f53814a, list);
        String strE = c4646m2.f53817b.a(c4646m2, list.get(0)).e();
        long jA = (long) C4735z1.a(c4646m2.f53817b.a(c4646m2, list.get(1)).d().doubleValue());
        InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, list.get(2));
        HashMap mapD = interfaceC4671qA instanceof C4664p ? C4735z1.d((C4664p) interfaceC4671qA) : new HashMap();
        C4580d c4580d = this.f53807c;
        c4580d.getClass();
        HashMap map = new HashMap();
        for (String str : mapD.keySet()) {
            HashMap map2 = c4580d.f53707a.f53719c;
            map.put(str, C4587e.a(str, map2.containsKey(str) ? map2.get(str) : null, mapD.get(str)));
        }
        c4580d.f53709c.add(new C4587e(strE, jA, map));
        return InterfaceC4671q.f53848v;
    }
}

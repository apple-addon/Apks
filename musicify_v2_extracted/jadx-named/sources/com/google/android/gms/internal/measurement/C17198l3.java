package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17198l3 extends AbstractC17201m {

    /* JADX INFO: renamed from: c */
    public final C17135d f55251c;

    public C17198l3(C17135d c17135d) {
        super("internal.eventLogger");
        this.f55251c = c17135d;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo21220a(C17204m2 c17204m2, List<InterfaceC17229q> list) {
        C17294z1.m21759e(3, this.f55258a, list);
        String strMo21456e = c17204m2.f55261b.m20744a(c17204m2, list.get(0)).mo21456e();
        long jM21755a = (long) C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, list.get(1)).mo21455d().doubleValue());
        InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, list.get(2));
        HashMap mapM21758d = interfaceC17229qM20744a instanceof C17222p ? C17294z1.m21758d((C17222p) interfaceC17229qM20744a) : new HashMap();
        C17135d c17135d = this.f55251c;
        c17135d.getClass();
        HashMap map = new HashMap();
        for (String str : mapM21758d.keySet()) {
            HashMap map2 = c17135d.f55151a.f55163c;
            map.put(str, C17143e.m21409a(str, map2.containsKey(str) ? map2.get(str) : null, mapM21758d.get(str)));
        }
        c17135d.f55153c.add(new C17143e(strMo21456e, jM21755a, map));
        return InterfaceC17229q.f55292v;
    }
}

package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17119b {

    /* JADX INFO: renamed from: a */
    public final TreeMap<Integer, C17236r> f55130a = new TreeMap<>();

    /* JADX INFO: renamed from: b */
    public final TreeMap<Integer, C17236r> f55131b = new TreeMap<>();

    /* JADX INFO: renamed from: a */
    public final void m21396a(C17204m2 c17204m2, C17135d c17135d) {
        C17227p4 c17227p4 = new C17227p4(c17135d);
        TreeMap<Integer, C17236r> treeMap = this.f55130a;
        for (Integer num : treeMap.keySet()) {
            C17143e c17143e = (C17143e) c17135d.f55152b.clone();
            InterfaceC17229q interfaceC17229qMo21220a = treeMap.get(num).mo21220a(c17204m2, Collections.singletonList(c17227p4));
            int iM21763i = interfaceC17229qMo21220a instanceof C17180j ? C17294z1.m21763i(((C17180j) interfaceC17229qMo21220a).f55227a.doubleValue()) : -1;
            if (iM21763i == 2 || iM21763i == -1) {
                c17135d.f55152b = c17143e;
            }
        }
        TreeMap<Integer, C17236r> treeMap2 = this.f55131b;
        Iterator<Integer> it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC17229q interfaceC17229qMo21220a2 = treeMap2.get(it.next()).mo21220a(c17204m2, Collections.singletonList(c17227p4));
            if (interfaceC17229qMo21220a2 instanceof C17180j) {
                C17294z1.m21763i(((C17180j) interfaceC17229qMo21220a2).f55227a.doubleValue());
            }
        }
    }
}

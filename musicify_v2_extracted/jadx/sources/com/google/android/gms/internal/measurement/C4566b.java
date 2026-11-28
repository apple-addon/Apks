package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4566b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap<Integer, r> f53686a = new TreeMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TreeMap<Integer, r> f53687b = new TreeMap<>();

    public final void a(C4646m2 c4646m2, C4580d c4580d) {
        C4669p4 c4669p4 = new C4669p4(c4580d);
        TreeMap<Integer, r> treeMap = this.f53686a;
        for (Integer num : treeMap.keySet()) {
            C4587e c4587e = (C4587e) c4580d.f53708b.clone();
            InterfaceC4671q interfaceC4671qA = treeMap.get(num).a(c4646m2, Collections.singletonList(c4669p4));
            int i10 = interfaceC4671qA instanceof C4622j ? C4735z1.i(((C4622j) interfaceC4671qA).f53783a.doubleValue()) : -1;
            if (i10 == 2 || i10 == -1) {
                c4580d.f53708b = c4587e;
            }
        }
        TreeMap<Integer, r> treeMap2 = this.f53687b;
        Iterator<Integer> it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC4671q interfaceC4671qA2 = treeMap2.get(it.next()).a(c4646m2, Collections.singletonList(c4669p4));
            if (interfaceC4671qA2 instanceof C4622j) {
                C4735z1.i(((C4622j) interfaceC4671qA2).f53783a.doubleValue());
            }
        }
    }
}

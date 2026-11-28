package com.google.android.gms.internal.measurement;

import F.C1093a;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N2 implements InterfaceC4715w2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1093a f53559b = new C1093a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Map<String, ?> f53560a;

    public static synchronized void a() {
        Iterator it = ((C1093a.e) f53559b.values()).iterator();
        if (it.hasNext()) {
            ((N2) it.next()).getClass();
            throw null;
        }
        f53559b.clear();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4715w2
    public final Object n(String str) {
        Map<String, ?> map = this.f53560a;
        map.getClass();
        return map.get(str);
    }
}

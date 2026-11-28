package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17024N2 implements InterfaceC17274w2 {

    /* JADX INFO: renamed from: b */
    public static final C1199a f55002b = new C1199a();

    /* JADX INFO: renamed from: a */
    public volatile Map<String, ?> f55003a;

    /* JADX INFO: renamed from: a */
    public static synchronized void m21011a() {
        Iterator it = ((C1199a.e) f55002b.values()).iterator();
        if (it.hasNext()) {
            ((C17024N2) it.next()).getClass();
            throw null;
        }
        f55002b.clear();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17274w2
    /* JADX INFO: renamed from: n */
    public final Object mo21012n(String str) {
        Map<String, ?> map = this.f55003a;
        map.getClass();
        return map.get(str);
    }
}

package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import p000A.C0001b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17158f6 extends AbstractC17201m {

    /* JADX INFO: renamed from: c */
    public final C17004K3 f55189c;

    /* JADX INFO: renamed from: d */
    public final HashMap f55190d;

    public C17158f6(C17004K3 c17004k3) {
        super("require");
        this.f55190d = new HashMap();
        this.f55189c = c17004k3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo21220a(C17204m2 c17204m2, List<InterfaceC17229q> list) {
        InterfaceC17229q interfaceC17229q;
        C17294z1.m21759e(1, "require", list);
        String strMo21456e = c17204m2.f55261b.m20744a(c17204m2, list.get(0)).mo21456e();
        HashMap map = this.f55190d;
        if (map.containsKey(strMo21456e)) {
            return (InterfaceC17229q) map.get(strMo21456e);
        }
        HashMap map2 = this.f55189c.f54914a;
        if (map2.containsKey(strMo21456e)) {
            try {
                interfaceC17229q = (InterfaceC17229q) ((Callable) map2.get(strMo21456e)).call();
            } catch (Exception unused) {
                throw new IllegalStateException(C0001b.m5e("Failed to create API implementation: ", strMo21456e));
            }
        } else {
            interfaceC17229q = InterfaceC17229q.f55292v;
        }
        if (interfaceC17229q instanceof AbstractC17201m) {
            map.put(strMo21456e, (AbstractC17201m) interfaceC17229q);
        }
        return interfaceC17229q;
    }
}

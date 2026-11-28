package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;
import p371Re.C5169L0;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17214n5 extends AbstractC17201m {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5169L0 f55272c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17214n5(C5169L0 c5169l0) {
        super("getValue");
        this.f55272c = c5169l0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC17201m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo21220a(C17204m2 c17204m2, List<InterfaceC17229q> list) {
        C17294z1.m21759e(2, "getValue", list);
        InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, list.get(0));
        InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, list.get(1));
        String strMo21456e = interfaceC17229qM20744a.mo21456e();
        C5169L0 c5169l0 = this.f55272c;
        Map map = (Map) c5169l0.f17695b.f17484d.get(c5169l0.f17694a);
        String str = (map == null || !map.containsKey(strMo21456e)) ? null : (String) map.get(strMo21456e);
        return str != null ? new C17243s(str) : interfaceC17229qM20744a2;
    }
}

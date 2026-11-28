package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f6 extends AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K3 f53745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f53746d;

    public f6(K3 k10) {
        super("require");
        this.f53746d = new HashMap();
        this.f53745c = k10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final InterfaceC4671q a(C4646m2 c4646m2, List<InterfaceC4671q> list) {
        InterfaceC4671q interfaceC4671q;
        C4735z1.e(1, "require", list);
        String strE = c4646m2.f53817b.a(c4646m2, list.get(0)).e();
        HashMap map = this.f53746d;
        if (map.containsKey(strE)) {
            return (InterfaceC4671q) map.get(strE);
        }
        HashMap map2 = this.f53745c.f53473a;
        if (map2.containsKey(strE)) {
            try {
                interfaceC4671q = (InterfaceC4671q) ((Callable) map2.get(strE)).call();
            } catch (Exception unused) {
                throw new IllegalStateException(A.b.e("Failed to create API implementation: ", strE));
            }
        } else {
            interfaceC4671q = InterfaceC4671q.f53848v;
        }
        if (interfaceC4671q instanceof AbstractC4643m) {
            map.put(strE, (AbstractC4643m) interfaceC4671q);
        }
        return interfaceC4671q;
    }
}

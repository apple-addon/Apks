package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17227p4 extends C17222p {

    /* JADX INFO: renamed from: b */
    public final C17135d f55285b;

    public C17227p4(C17135d c17135d) {
        this.f55285b = c17135d;
    }

    @Override // com.google.android.gms.internal.measurement.C17222p, com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: r */
    public final InterfaceC17229q mo21461r(String str, C17204m2 c17204m2, ArrayList arrayList) {
        C17135d c17135d = this.f55285b;
        switch (str) {
            case "getEventName":
                C17294z1.m21759e(0, "getEventName", arrayList);
                return new C17243s(c17135d.f55152b.f55161a);
            case "getTimestamp":
                C17294z1.m21759e(0, "getTimestamp", arrayList);
                return new C17180j(Double.valueOf(c17135d.f55152b.f55162b));
            case "getParamValue":
                C17294z1.m21759e(1, "getParamValue", arrayList);
                String strMo21456e = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21456e();
                HashMap map = c17135d.f55152b.f55163c;
                return C17100Y2.m21386b(map.containsKey(strMo21456e) ? map.get(strMo21456e) : null);
            case "getParams":
                C17294z1.m21759e(0, "getParams", arrayList);
                HashMap map2 = c17135d.f55152b.f55163c;
                C17222p c17222p = new C17222p();
                for (String str2 : map2.keySet()) {
                    c17222p.mo21462s(str2, C17100Y2.m21386b(map2.get(str2)));
                }
                return c17222p;
            case "setParamValue":
                C17294z1.m21759e(2, "setParamValue", arrayList);
                String strMo21456e2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21456e();
                InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                C17143e c17143e = c17135d.f55152b;
                Object objM21757c = C17294z1.m21757c(interfaceC17229qM20744a);
                HashMap map3 = c17143e.f55163c;
                if (objM21757c == null) {
                    map3.remove(strMo21456e2);
                    return interfaceC17229qM20744a;
                }
                map3.put(strMo21456e2, C17143e.m21409a(strMo21456e2, map3.get(strMo21456e2), objM21757c));
                return interfaceC17229qM20744a;
            case "setEventName":
                C17294z1.m21759e(1, "setEventName", arrayList);
                InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (InterfaceC17229q.f55292v.equals(interfaceC17229qM20744a2) || InterfaceC17229q.f55293w.equals(interfaceC17229qM20744a2)) {
                    throw new IllegalArgumentException("Illegal event name");
                }
                c17135d.f55152b.f55161a = interfaceC17229qM20744a2.mo21456e();
                return new C17243s(interfaceC17229qM20744a2.mo21456e());
            default:
                return super.mo21461r(str, c17204m2, arrayList);
        }
    }
}

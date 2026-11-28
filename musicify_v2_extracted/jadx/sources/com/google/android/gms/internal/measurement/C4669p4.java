package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4669p4 extends C4664p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4580d f53841b;

    public C4669p4(C4580d c4580d) {
        this.f53841b = c4580d;
    }

    @Override // com.google.android.gms.internal.measurement.C4664p, com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q r(String str, C4646m2 c4646m2, ArrayList arrayList) {
        C4580d c4580d = this.f53841b;
        switch (str) {
            case "getEventName":
                C4735z1.e(0, "getEventName", arrayList);
                return new C4684s(c4580d.f53708b.f53717a);
            case "getTimestamp":
                C4735z1.e(0, "getTimestamp", arrayList);
                return new C4622j(Double.valueOf(c4580d.f53708b.f53718b));
            case "getParamValue":
                C4735z1.e(1, "getParamValue", arrayList);
                String strE = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).e();
                HashMap map = c4580d.f53708b.f53719c;
                return Y2.b(map.containsKey(strE) ? map.get(strE) : null);
            case "getParams":
                C4735z1.e(0, "getParams", arrayList);
                HashMap map2 = c4580d.f53708b.f53719c;
                C4664p c4664p = new C4664p();
                for (String str2 : map2.keySet()) {
                    c4664p.s(str2, Y2.b(map2.get(str2)));
                }
                return c4664p;
            case "setParamValue":
                C4735z1.e(2, "setParamValue", arrayList);
                String strE2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).e();
                InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                C4587e c4587e = c4580d.f53708b;
                Object objC = C4735z1.c(interfaceC4671qA);
                HashMap map3 = c4587e.f53719c;
                if (objC == null) {
                    map3.remove(strE2);
                    return interfaceC4671qA;
                }
                map3.put(strE2, C4587e.a(strE2, map3.get(strE2), objC));
                return interfaceC4671qA;
            case "setEventName":
                C4735z1.e(1, "setEventName", arrayList);
                InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                if (InterfaceC4671q.f53848v.equals(interfaceC4671qA2) || InterfaceC4671q.w.equals(interfaceC4671qA2)) {
                    throw new IllegalArgumentException("Illegal event name");
                }
                c4580d.f53708b.f53717a = interfaceC4671qA2.e();
                return new C4684s(interfaceC4671qA2.e());
            default:
                return super.r(str, c4646m2, arrayList);
        }
    }
}

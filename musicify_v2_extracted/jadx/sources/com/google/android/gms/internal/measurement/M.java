package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M extends AbstractC4726y {
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final InterfaceC4671q a(String str, C4646m2 c4646m2, ArrayList arrayList) {
        switch (O.f53572a[C4735z1.b(str).ordinal()]) {
            case 1:
                C4735z1.f(T.ADD, 2, arrayList);
                InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                if ((interfaceC4671qA instanceof InterfaceC4636l) || (interfaceC4671qA instanceof C4684s) || (interfaceC4671qA2 instanceof InterfaceC4636l) || (interfaceC4671qA2 instanceof C4684s)) {
                    return new C4684s(A.c.d(interfaceC4671qA.e(), interfaceC4671qA2.e()));
                }
                return new C4622j(Double.valueOf(interfaceC4671qA2.d().doubleValue() + interfaceC4671qA.d().doubleValue()));
            case 2:
                C4735z1.f(T.DIVIDE, 2, arrayList);
                return new C4622j(Double.valueOf(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue() / c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue()));
            case 3:
                C4735z1.f(T.MODULUS, 2, arrayList);
                return new C4622j(Double.valueOf(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue() % c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue()));
            case 4:
                C4735z1.f(T.MULTIPLY, 2, arrayList);
                return new C4622j(Double.valueOf(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue() * c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue()));
            case 5:
                C4735z1.f(T.NEGATE, 1, arrayList);
                return new C4622j(Double.valueOf(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue() * (-1.0d)));
            case 6:
            case 7:
                C4735z1.e(2, str, arrayList);
                InterfaceC4671q interfaceC4671qA3 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                c4646m2.b((InterfaceC4671q) arrayList.get(1));
                return interfaceC4671qA3;
            case 8:
            case 9:
                C4735z1.e(1, str, arrayList);
                return c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
            case 10:
                C4735z1.f(T.SUBTRACT, 2, arrayList);
                InterfaceC4671q interfaceC4671qA4 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                return new C4622j(Double.valueOf(interfaceC4671qA4.d().doubleValue() + (c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue() * (-1.0d))));
            default:
                b(str);
                throw null;
        }
    }
}

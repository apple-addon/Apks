package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4712w extends AbstractC4726y {
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final InterfaceC4671q a(String str, C4646m2 c4646m2, ArrayList arrayList) {
        switch (C4733z.f53932a[C4735z1.b(str).ordinal()]) {
            case 1:
                C4735z1.f(T.BITWISE_AND, 2, arrayList);
                return new C4622j(Double.valueOf(C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue()) & C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue())));
            case 2:
                C4735z1.f(T.BITWISE_LEFT_SHIFT, 2, arrayList);
                return new C4622j(Double.valueOf(C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue()) << ((int) (((long) C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue())) & 31))));
            case 3:
                C4735z1.f(T.BITWISE_NOT, 1, arrayList);
                return new C4622j(Double.valueOf(~C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue())));
            case 4:
                C4735z1.f(T.BITWISE_OR, 2, arrayList);
                return new C4622j(Double.valueOf(C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue()) | C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue())));
            case 5:
                C4735z1.f(T.BITWISE_RIGHT_SHIFT, 2, arrayList);
                return new C4622j(Double.valueOf(C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue()) >> ((int) (((long) C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue())) & 31))));
            case 6:
                C4735z1.f(T.BITWISE_UNSIGNED_RIGHT_SHIFT, 2, arrayList);
                return new C4622j(Double.valueOf((((long) C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue())) & 4294967295L) >>> ((int) (((long) C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue())) & 31))));
            case 7:
                C4735z1.f(T.BITWISE_XOR, 2, arrayList);
                return new C4622j(Double.valueOf(C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue()) ^ C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue())));
            default:
                b(str);
                throw null;
        }
    }
}

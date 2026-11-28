package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends AbstractC4726y {
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final InterfaceC4671q a(String str, C4646m2 c4646m2, ArrayList arrayList) {
        int i10 = J.f53459a[C4735z1.b(str).ordinal()];
        if (i10 == 1) {
            C4735z1.f(T.AND, 2, arrayList);
            InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
            if (!interfaceC4671qA.f().booleanValue()) {
                return interfaceC4671qA;
            }
            return c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
        }
        if (i10 == 2) {
            C4735z1.f(T.NOT, 1, arrayList);
            return new C4608h(Boolean.valueOf(!c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).f().booleanValue()));
        }
        if (i10 != 3) {
            b(str);
            throw null;
        }
        C4735z1.f(T.OR, 2, arrayList);
        InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
        if (interfaceC4671qA2.f().booleanValue()) {
            return interfaceC4671qA2;
        }
        return c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
    }
}

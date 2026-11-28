package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends AbstractC4726y {
    public static boolean c(InterfaceC4671q interfaceC4671q, InterfaceC4671q interfaceC4671q2) {
        InterfaceC4671q c4622j;
        InterfaceC4671q c4622j2;
        while (!interfaceC4671q.getClass().equals(interfaceC4671q2.getClass())) {
            if (((interfaceC4671q instanceof C4719x) || (interfaceC4671q instanceof C4657o)) && ((interfaceC4671q2 instanceof C4719x) || (interfaceC4671q2 instanceof C4657o))) {
                return true;
            }
            boolean z10 = interfaceC4671q instanceof C4622j;
            if (z10 && (interfaceC4671q2 instanceof C4684s)) {
                c4622j2 = new C4622j(interfaceC4671q2.d());
            } else {
                boolean z11 = interfaceC4671q instanceof C4684s;
                if (z11 && (interfaceC4671q2 instanceof C4622j)) {
                    c4622j = new C4622j(interfaceC4671q.d());
                } else if (interfaceC4671q instanceof C4608h) {
                    c4622j = new C4622j(interfaceC4671q.d());
                } else if (interfaceC4671q2 instanceof C4608h) {
                    c4622j2 = new C4622j(interfaceC4671q2.d());
                } else if ((z11 || z10) && (interfaceC4671q2 instanceof InterfaceC4636l)) {
                    c4622j2 = new C4684s(interfaceC4671q2.e());
                } else {
                    if (!(interfaceC4671q instanceof InterfaceC4636l) || (!(interfaceC4671q2 instanceof C4684s) && !(interfaceC4671q2 instanceof C4622j))) {
                        return false;
                    }
                    c4622j = new C4684s(interfaceC4671q.e());
                }
                interfaceC4671q = c4622j;
            }
            interfaceC4671q2 = c4622j2;
        }
        if ((interfaceC4671q instanceof C4719x) || (interfaceC4671q instanceof C4657o)) {
            return true;
        }
        if (interfaceC4671q instanceof C4622j) {
            return (Double.isNaN(interfaceC4671q.d().doubleValue()) || Double.isNaN(interfaceC4671q2.d().doubleValue()) || interfaceC4671q.d().doubleValue() != interfaceC4671q2.d().doubleValue()) ? false : true;
        }
        if (interfaceC4671q instanceof C4684s) {
            return interfaceC4671q.e().equals(interfaceC4671q2.e());
        }
        if (interfaceC4671q instanceof C4608h) {
            return interfaceC4671q.f().equals(interfaceC4671q2.f());
        }
        return interfaceC4671q == interfaceC4671q2;
    }

    public static boolean d(InterfaceC4671q interfaceC4671q, InterfaceC4671q interfaceC4671q2) {
        if (interfaceC4671q instanceof InterfaceC4636l) {
            interfaceC4671q = new C4684s(interfaceC4671q.e());
        }
        if (interfaceC4671q2 instanceof InterfaceC4636l) {
            interfaceC4671q2 = new C4684s(interfaceC4671q2.e());
        }
        if ((interfaceC4671q instanceof C4684s) && (interfaceC4671q2 instanceof C4684s)) {
            return ((C4684s) interfaceC4671q).f53873a.compareTo(((C4684s) interfaceC4671q2).f53873a) < 0;
        }
        double dDoubleValue = interfaceC4671q.d().doubleValue();
        double dDoubleValue2 = interfaceC4671q2.d().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == -0.0d) || ((dDoubleValue == -0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static boolean e(InterfaceC4671q interfaceC4671q, InterfaceC4671q interfaceC4671q2) {
        if (interfaceC4671q instanceof InterfaceC4636l) {
            interfaceC4671q = new C4684s(interfaceC4671q.e());
        }
        if (interfaceC4671q2 instanceof InterfaceC4636l) {
            interfaceC4671q2 = new C4684s(interfaceC4671q2.e());
        }
        return (((interfaceC4671q instanceof C4684s) && (interfaceC4671q2 instanceof C4684s)) || !(Double.isNaN(interfaceC4671q.d().doubleValue()) || Double.isNaN(interfaceC4671q2.d().doubleValue()))) && !d(interfaceC4671q2, interfaceC4671q);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0064  */
    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final InterfaceC4671q a(String str, C4646m2 c4646m2, ArrayList arrayList) {
        boolean zC;
        boolean zH;
        C4735z1.e(2, C4735z1.b(str).name(), arrayList);
        InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
        InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
        switch (E.f53425a[C4735z1.b(str).ordinal()]) {
            case 1:
                zC = c(interfaceC4671qA, interfaceC4671qA2);
                return zC ? InterfaceC4671q.f53845C : InterfaceC4671q.f53846D;
            case 2:
                zC = d(interfaceC4671qA2, interfaceC4671qA);
                if (zC) {
                }
            case 3:
                zC = e(interfaceC4671qA2, interfaceC4671qA);
                if (zC) {
                }
            case 4:
                zC = C4735z1.h(interfaceC4671qA, interfaceC4671qA2);
                if (zC) {
                }
            case 5:
                zH = C4735z1.h(interfaceC4671qA, interfaceC4671qA2);
                zC = !zH;
                if (zC) {
                }
            case 6:
                zC = d(interfaceC4671qA, interfaceC4671qA2);
                if (zC) {
                }
            case 7:
                zC = e(interfaceC4671qA, interfaceC4671qA2);
                if (zC) {
                }
            case 8:
                zH = c(interfaceC4671qA, interfaceC4671qA2);
                zC = !zH;
                if (zC) {
                }
            default:
                b(str);
                throw null;
        }
    }
}

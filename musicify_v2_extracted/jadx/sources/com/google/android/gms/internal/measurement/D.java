package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends AbstractC4726y {
    public static r c(C4646m2 c4646m2, ArrayList arrayList) {
        C4735z1.k(T.FN, 2, arrayList);
        InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
        InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
        if (!(interfaceC4671qA2 instanceof C4601g)) {
            throw new IllegalArgumentException(A.b.e("FN requires an ArrayValue of parameter names found ", interfaceC4671qA2.getClass().getCanonicalName()));
        }
        ArrayList arrayListI = ((C4601g) interfaceC4671qA2).I();
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            arrayList2 = arrayList.subList(2, arrayList.size());
        }
        return new r(interfaceC4671qA.e(), arrayListI, arrayList2, c4646m2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:98:0x00ab A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final InterfaceC4671q a(String str, C4646m2 c4646m2, ArrayList arrayList) {
        InterfaceC4671q interfaceC4671qA;
        switch (F.f53432a[C4735z1.b(str).ordinal()]) {
            case 1:
                C4735z1.f(T.APPLY, 3, arrayList);
                InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                String strE = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).e();
                InterfaceC4671q interfaceC4671qA3 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2));
                if (!(interfaceC4671qA3 instanceof C4601g)) {
                    throw new IllegalArgumentException(A.b.e("Function arguments for Apply are not a list found ", interfaceC4671qA3.getClass().getCanonicalName()));
                }
                if (strE.isEmpty()) {
                    throw new IllegalArgumentException("Function name for apply is undefined");
                }
                return interfaceC4671qA2.r(strE, c4646m2, ((C4601g) interfaceC4671qA3).I());
            case 2:
                return c4646m2.d().a(new C4601g(arrayList));
            case 3:
                C4735z1.f(T.BREAK, 0, arrayList);
                return InterfaceC4671q.f53843A;
            case 4:
            case 5:
                if (!arrayList.isEmpty()) {
                    InterfaceC4671q interfaceC4671qA4 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                    if (interfaceC4671qA4 instanceof C4601g) {
                        return c4646m2.a((C4601g) interfaceC4671qA4);
                    }
                }
                return InterfaceC4671q.f53848v;
            case 6:
                C4735z1.f(T.BREAK, 0, arrayList);
                return InterfaceC4671q.f53849z;
            case 7:
                C4735z1.k(T.DEFINE_FUNCTION, 2, arrayList);
                r rVarC = c(c4646m2, arrayList);
                String str2 = rVarC.f53814a;
                if (str2 == null) {
                    c4646m2.g("", rVarC);
                    return rVarC;
                }
                c4646m2.g(str2, rVarC);
                return rVarC;
            case 8:
                return c(c4646m2, arrayList);
            case 9:
                C4735z1.k(T.IF, 2, arrayList);
                InterfaceC4671q interfaceC4671qA5 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                InterfaceC4671q interfaceC4671qA6 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                InterfaceC4671q interfaceC4671qA7 = arrayList.size() > 2 ? c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2)) : null;
                InterfaceC4671q interfaceC4671q = InterfaceC4671q.f53848v;
                InterfaceC4671q interfaceC4671qA8 = interfaceC4671qA5.f().booleanValue() ? c4646m2.a((C4601g) interfaceC4671qA6) : interfaceC4671qA7 != null ? c4646m2.a((C4601g) interfaceC4671qA7) : interfaceC4671q;
                return interfaceC4671qA8 instanceof C4629k ? interfaceC4671qA8 : interfaceC4671q;
            case 10:
                return new C4601g(arrayList);
            case 11:
                if (arrayList.isEmpty()) {
                    return InterfaceC4671q.f53844B;
                }
                C4735z1.f(T.RETURN, 1, arrayList);
                return new C4629k("return", c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)));
            case 12:
                C4735z1.f(T.SWITCH, 3, arrayList);
                InterfaceC4671q interfaceC4671qA9 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                InterfaceC4671q interfaceC4671qA10 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                InterfaceC4671q interfaceC4671qA11 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2));
                if (!(interfaceC4671qA10 instanceof C4601g)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(interfaceC4671qA11 instanceof C4601g)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                C4601g c4601g = (C4601g) interfaceC4671qA10;
                C4601g c4601g2 = (C4601g) interfaceC4671qA11;
                boolean z10 = false;
                for (int i10 = 0; i10 < c4601g.A(); i10++) {
                    if (z10) {
                        interfaceC4671qA = c4646m2.f53817b.a(c4646m2, c4601g2.u(i10));
                        if (interfaceC4671qA instanceof C4629k) {
                            if (!((C4629k) interfaceC4671qA).f53793b.equals("break")) {
                                return interfaceC4671qA;
                            }
                            return InterfaceC4671q.f53848v;
                        }
                        z10 = true;
                    } else if (interfaceC4671qA9.equals(c4646m2.f53817b.a(c4646m2, c4601g.u(i10)))) {
                        interfaceC4671qA = c4646m2.f53817b.a(c4646m2, c4601g2.u(i10));
                        if (interfaceC4671qA instanceof C4629k) {
                            if (!((C4629k) interfaceC4671qA).f53793b.equals("break")) {
                                return interfaceC4671qA;
                            }
                            return InterfaceC4671q.f53848v;
                        }
                        z10 = true;
                    } else {
                        continue;
                    }
                }
                if (c4601g.A() + 1 == c4601g2.A()) {
                    InterfaceC4671q interfaceC4671qA12 = c4646m2.f53817b.a(c4646m2, c4601g2.u(c4601g.A()));
                    if (interfaceC4671qA12 instanceof C4629k) {
                        String str3 = ((C4629k) interfaceC4671qA12).f53793b;
                        if (str3.equals("return") || str3.equals("continue")) {
                            return interfaceC4671qA12;
                        }
                    }
                }
                return InterfaceC4671q.f53848v;
            case 13:
                C4735z1.f(T.TERNARY, 3, arrayList);
                if (c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).f().booleanValue()) {
                    return c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                }
                return c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2));
            default:
                b(str);
                throw null;
        }
    }
}

package com.google.android.gms.internal.measurement;

import Rc.C1882b;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends AbstractC4726y {
    public static InterfaceC4671q c(L l, Iterator<InterfaceC4671q> it, InterfaceC4671q interfaceC4671q) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC4671q interfaceC4671qA = l.a(it.next()).a((C4601g) interfaceC4671q);
                if (interfaceC4671qA instanceof C4629k) {
                    C4629k c4629k = (C4629k) interfaceC4671qA;
                    if ("break".equals(c4629k.f53793b)) {
                        return InterfaceC4671q.f53848v;
                    }
                    if ("return".equals(c4629k.f53793b)) {
                        return c4629k;
                    }
                }
            }
        }
        return InterfaceC4671q.f53848v;
    }

    public static InterfaceC4671q d(L l, InterfaceC4671q interfaceC4671q, InterfaceC4671q interfaceC4671q2) {
        if (interfaceC4671q instanceof Iterable) {
            return c(l, ((Iterable) interfaceC4671q).iterator(), interfaceC4671q2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    /* JADX WARN: Code duplicated, block: B:112:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x007e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0089  */
    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final InterfaceC4671q a(String str, C4646m2 c4646m2, ArrayList arrayList) {
        InterfaceC4671q interfaceC4671qA;
        C4629k c4629k;
        switch (K.f53467a[C4735z1.b(str).ordinal()]) {
            case 1:
                C4735z1.f(T.FOR_IN, 3, arrayList);
                if (!(arrayList.get(0) instanceof C4684s)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String strE = ((InterfaceC4671q) arrayList.get(0)).e();
                InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                InterfaceC4671q interfaceC4671qA3 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2));
                Iterator<InterfaceC4671q> itG = interfaceC4671qA2.g();
                if (itG != null) {
                    while (itG.hasNext()) {
                        c4646m2.e(strE, itG.next());
                        InterfaceC4671q interfaceC4671qA4 = c4646m2.a((C4601g) interfaceC4671qA3);
                        if (interfaceC4671qA4 instanceof C4629k) {
                            C4629k c4629k2 = (C4629k) interfaceC4671qA4;
                            if ("break".equals(c4629k2.f53793b)) {
                                return InterfaceC4671q.f53848v;
                            }
                            if ("return".equals(c4629k2.f53793b)) {
                                return c4629k2;
                            }
                        }
                    }
                }
                return InterfaceC4671q.f53848v;
            case 2:
                C4735z1.f(T.FOR_IN_CONST, 3, arrayList);
                if (!(arrayList.get(0) instanceof C4684s)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return c(new Eg.a(((InterfaceC4671q) arrayList.get(0)).e(), c4646m2), c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).g(), c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2)));
            case 3:
                C4735z1.f(T.FOR_IN_LET, 3, arrayList);
                if (!(arrayList.get(0) instanceof C4684s)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String strE2 = ((InterfaceC4671q) arrayList.get(0)).e();
                InterfaceC4671q interfaceC4671qA5 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                InterfaceC4671q interfaceC4671qA6 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2));
                Iterator<InterfaceC4671q> itG2 = interfaceC4671qA5.g();
                if (itG2 != null) {
                    while (itG2.hasNext()) {
                        InterfaceC4671q next = itG2.next();
                        C4646m2 c4646m2D = c4646m2.d();
                        c4646m2D.e(strE2, next);
                        InterfaceC4671q interfaceC4671qA7 = c4646m2D.a((C4601g) interfaceC4671qA6);
                        if (interfaceC4671qA7 instanceof C4629k) {
                            C4629k c4629k3 = (C4629k) interfaceC4671qA7;
                            if ("break".equals(c4629k3.f53793b)) {
                                return InterfaceC4671q.f53848v;
                            }
                            if ("return".equals(c4629k3.f53793b)) {
                                return c4629k3;
                            }
                        }
                    }
                }
                return InterfaceC4671q.f53848v;
            case 4:
                C4735z1.f(T.FOR_LET, 4, arrayList);
                InterfaceC4671q interfaceC4671qA8 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                if (!(interfaceC4671qA8 instanceof C4601g)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C4601g c4601g = (C4601g) interfaceC4671qA8;
                InterfaceC4671q interfaceC4671q = (InterfaceC4671q) arrayList.get(1);
                InterfaceC4671q interfaceC4671q2 = (InterfaceC4671q) arrayList.get(2);
                InterfaceC4671q interfaceC4671qA9 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(3));
                C4646m2 c4646m2D2 = c4646m2.d();
                for (int i10 = 0; i10 < c4601g.A(); i10++) {
                    String strE3 = c4601g.u(i10).e();
                    c4646m2D2.g(strE3, c4646m2.c(strE3));
                }
                while (c4646m2.f53817b.a(c4646m2, interfaceC4671q).f().booleanValue()) {
                    InterfaceC4671q interfaceC4671qA10 = c4646m2.a((C4601g) interfaceC4671qA9);
                    if (interfaceC4671qA10 instanceof C4629k) {
                        C4629k c4629k4 = (C4629k) interfaceC4671qA10;
                        if ("break".equals(c4629k4.f53793b)) {
                            return InterfaceC4671q.f53848v;
                        }
                        if ("return".equals(c4629k4.f53793b)) {
                            return c4629k4;
                        }
                    }
                    C4646m2 c4646m2D3 = c4646m2.d();
                    for (int i11 = 0; i11 < c4601g.A(); i11++) {
                        String strE4 = c4601g.u(i11).e();
                        c4646m2D3.g(strE4, c4646m2D2.c(strE4));
                    }
                    c4646m2D3.b(interfaceC4671q2);
                    c4646m2D2 = c4646m2D3;
                }
                return InterfaceC4671q.f53848v;
            case 5:
                C4735z1.f(T.FOR_OF, 3, arrayList);
                if (!(arrayList.get(0) instanceof C4684s)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return d(new C1882b(c4646m2, ((InterfaceC4671q) arrayList.get(0)).e()), c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)), c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2)));
            case 6:
                C4735z1.f(T.FOR_OF_CONST, 3, arrayList);
                if (!(arrayList.get(0) instanceof C4684s)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return d(new Eg.a(((InterfaceC4671q) arrayList.get(0)).e(), c4646m2), c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)), c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2)));
            case 7:
                C4735z1.f(T.FOR_OF_LET, 3, arrayList);
                if (!(arrayList.get(0) instanceof C4684s)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return d(new Od.n(c4646m2, ((InterfaceC4671q) arrayList.get(0)).e()), c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)), c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2)));
            case 8:
                C4735z1.f(T.WHILE, 4, arrayList);
                InterfaceC4671q interfaceC4671q3 = (InterfaceC4671q) arrayList.get(0);
                InterfaceC4671q interfaceC4671q4 = (InterfaceC4671q) arrayList.get(1);
                InterfaceC4671q interfaceC4671q5 = (InterfaceC4671q) arrayList.get(2);
                InterfaceC4671q interfaceC4671qA11 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(3));
                if (c4646m2.f53817b.a(c4646m2, interfaceC4671q5).f().booleanValue()) {
                    InterfaceC4671q interfaceC4671qA12 = c4646m2.a((C4601g) interfaceC4671qA11);
                    if (interfaceC4671qA12 instanceof C4629k) {
                        C4629k c4629k5 = (C4629k) interfaceC4671qA12;
                        if (!"break".equals(c4629k5.f53793b)) {
                            if ("return".equals(c4629k5.f53793b)) {
                                return c4629k5;
                            }
                            while (c4646m2.f53817b.a(c4646m2, interfaceC4671q3).f().booleanValue()) {
                                interfaceC4671qA = c4646m2.a((C4601g) interfaceC4671qA11);
                                if (interfaceC4671qA instanceof C4629k) {
                                    c4629k = (C4629k) interfaceC4671qA;
                                    if (!"break".equals(c4629k.f53793b)) {
                                        if ("return".equals(c4629k.f53793b)) {
                                            return c4629k;
                                        }
                                    }
                                }
                                c4646m2.b(interfaceC4671q4);
                            }
                        }
                    } else {
                        while (c4646m2.f53817b.a(c4646m2, interfaceC4671q3).f().booleanValue()) {
                            interfaceC4671qA = c4646m2.a((C4601g) interfaceC4671qA11);
                            if (interfaceC4671qA instanceof C4629k) {
                                c4629k = (C4629k) interfaceC4671qA;
                                if (!"break".equals(c4629k.f53793b)) {
                                    if ("return".equals(c4629k.f53793b)) {
                                        return c4629k;
                                    }
                                }
                            }
                            c4646m2.b(interfaceC4671q4);
                        }
                    }
                } else {
                    while (c4646m2.f53817b.a(c4646m2, interfaceC4671q3).f().booleanValue()) {
                        interfaceC4671qA = c4646m2.a((C4601g) interfaceC4671qA11);
                        if (interfaceC4671qA instanceof C4629k) {
                            c4629k = (C4629k) interfaceC4671qA;
                            if (!"break".equals(c4629k.f53793b)) {
                                if ("return".equals(c4629k.f53793b)) {
                                    return c4629k;
                                }
                            }
                        }
                        c4646m2.b(interfaceC4671q4);
                    }
                }
                return InterfaceC4671q.f53848v;
            default:
                b(str);
                throw null;
        }
    }
}

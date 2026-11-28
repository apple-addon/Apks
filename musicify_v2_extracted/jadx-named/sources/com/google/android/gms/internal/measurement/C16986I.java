package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import p104Eg.C1096a;
import p307Od.C4483n;
import p369Rc.C5087b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16986I extends AbstractC17285y {
    /* JADX INFO: renamed from: c */
    public static InterfaceC17229q m20838c(InterfaceC17007L interfaceC17007L, Iterator<InterfaceC17229q> it, InterfaceC17229q interfaceC17229q) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC17229q interfaceC17229qM21599a = interfaceC17007L.mo1802a(it.next()).m21599a((C17159g) interfaceC17229q);
                if (interfaceC17229qM21599a instanceof C17187k) {
                    C17187k c17187k = (C17187k) interfaceC17229qM21599a;
                    if ("break".equals(c17187k.f55237b)) {
                        return InterfaceC17229q.f55292v;
                    }
                    if ("return".equals(c17187k.f55237b)) {
                        return c17187k;
                    }
                }
            }
        }
        return InterfaceC17229q.f55292v;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC17229q m20839d(InterfaceC17007L interfaceC17007L, InterfaceC17229q interfaceC17229q, InterfaceC17229q interfaceC17229q2) {
        if (interfaceC17229q instanceof Iterable) {
            return m20838c(interfaceC17007L, ((Iterable) interfaceC17229q).iterator(), interfaceC17229q2);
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
    @Override // com.google.android.gms.internal.measurement.AbstractC17285y
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo20737a(String str, C17204m2 c17204m2, ArrayList arrayList) {
        InterfaceC17229q interfaceC17229qM21599a;
        C17187k c17187k;
        switch (C17000K.f54908a[C17294z1.m21756b(str).ordinal()]) {
            case 1:
                C17294z1.m21760f(EnumC17062T.FOR_IN, 3, arrayList);
                if (!(arrayList.get(0) instanceof C17243s)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String strMo21456e = ((InterfaceC17229q) arrayList.get(0)).mo21456e();
                InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2));
                Iterator<InterfaceC17229q> itMo21458g = interfaceC17229qM20744a.mo21458g();
                if (itMo21458g != null) {
                    while (itMo21458g.hasNext()) {
                        c17204m2.m21603e(strMo21456e, itMo21458g.next());
                        InterfaceC17229q interfaceC17229qM21599a2 = c17204m2.m21599a((C17159g) interfaceC17229qM20744a2);
                        if (interfaceC17229qM21599a2 instanceof C17187k) {
                            C17187k c17187k2 = (C17187k) interfaceC17229qM21599a2;
                            if ("break".equals(c17187k2.f55237b)) {
                                return InterfaceC17229q.f55292v;
                            }
                            if ("return".equals(c17187k2.f55237b)) {
                                return c17187k2;
                            }
                        }
                    }
                }
                return InterfaceC17229q.f55292v;
            case 2:
                C17294z1.m21760f(EnumC17062T.FOR_IN_CONST, 3, arrayList);
                if (!(arrayList.get(0) instanceof C17243s)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return m20838c(new C1096a(((InterfaceC17229q) arrayList.get(0)).mo21456e(), c17204m2), c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21458g(), c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2)));
            case 3:
                C17294z1.m21760f(EnumC17062T.FOR_IN_LET, 3, arrayList);
                if (!(arrayList.get(0) instanceof C17243s)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String strMo21456e2 = ((InterfaceC17229q) arrayList.get(0)).mo21456e();
                InterfaceC17229q interfaceC17229qM20744a3 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                InterfaceC17229q interfaceC17229qM20744a4 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2));
                Iterator<InterfaceC17229q> itMo21458g2 = interfaceC17229qM20744a3.mo21458g();
                if (itMo21458g2 != null) {
                    while (itMo21458g2.hasNext()) {
                        InterfaceC17229q next = itMo21458g2.next();
                        C17204m2 c17204m2M21602d = c17204m2.m21602d();
                        c17204m2M21602d.m21603e(strMo21456e2, next);
                        InterfaceC17229q interfaceC17229qM21599a3 = c17204m2M21602d.m21599a((C17159g) interfaceC17229qM20744a4);
                        if (interfaceC17229qM21599a3 instanceof C17187k) {
                            C17187k c17187k3 = (C17187k) interfaceC17229qM21599a3;
                            if ("break".equals(c17187k3.f55237b)) {
                                return InterfaceC17229q.f55292v;
                            }
                            if ("return".equals(c17187k3.f55237b)) {
                                return c17187k3;
                            }
                        }
                    }
                }
                return InterfaceC17229q.f55292v;
            case 4:
                C17294z1.m21760f(EnumC17062T.FOR_LET, 4, arrayList);
                InterfaceC17229q interfaceC17229qM20744a5 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (!(interfaceC17229qM20744a5 instanceof C17159g)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C17159g c17159g = (C17159g) interfaceC17229qM20744a5;
                InterfaceC17229q interfaceC17229q = (InterfaceC17229q) arrayList.get(1);
                InterfaceC17229q interfaceC17229q2 = (InterfaceC17229q) arrayList.get(2);
                InterfaceC17229q interfaceC17229qM20744a6 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(3));
                C17204m2 c17204m2M21602d2 = c17204m2.m21602d();
                for (int i10 = 0; i10 < c17159g.m21447A(); i10++) {
                    String strMo21456e3 = c17159g.m21463u(i10).mo21456e();
                    c17204m2M21602d2.m21605g(strMo21456e3, c17204m2.m21601c(strMo21456e3));
                }
                while (c17204m2.f55261b.m20744a(c17204m2, interfaceC17229q).mo21457f().booleanValue()) {
                    InterfaceC17229q interfaceC17229qM21599a4 = c17204m2.m21599a((C17159g) interfaceC17229qM20744a6);
                    if (interfaceC17229qM21599a4 instanceof C17187k) {
                        C17187k c17187k4 = (C17187k) interfaceC17229qM21599a4;
                        if ("break".equals(c17187k4.f55237b)) {
                            return InterfaceC17229q.f55292v;
                        }
                        if ("return".equals(c17187k4.f55237b)) {
                            return c17187k4;
                        }
                    }
                    C17204m2 c17204m2M21602d3 = c17204m2.m21602d();
                    for (int i11 = 0; i11 < c17159g.m21447A(); i11++) {
                        String strMo21456e4 = c17159g.m21463u(i11).mo21456e();
                        c17204m2M21602d3.m21605g(strMo21456e4, c17204m2M21602d2.m21601c(strMo21456e4));
                    }
                    c17204m2M21602d3.m21600b(interfaceC17229q2);
                    c17204m2M21602d2 = c17204m2M21602d3;
                }
                return InterfaceC17229q.f55292v;
            case 5:
                C17294z1.m21760f(EnumC17062T.FOR_OF, 3, arrayList);
                if (!(arrayList.get(0) instanceof C17243s)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return m20839d(new C5087b(c17204m2, ((InterfaceC17229q) arrayList.get(0)).mo21456e()), c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)), c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2)));
            case 6:
                C17294z1.m21760f(EnumC17062T.FOR_OF_CONST, 3, arrayList);
                if (!(arrayList.get(0) instanceof C17243s)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return m20839d(new C1096a(((InterfaceC17229q) arrayList.get(0)).mo21456e(), c17204m2), c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)), c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2)));
            case 7:
                C17294z1.m21760f(EnumC17062T.FOR_OF_LET, 3, arrayList);
                if (!(arrayList.get(0) instanceof C17243s)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return m20839d(new C4483n(c17204m2, ((InterfaceC17229q) arrayList.get(0)).mo21456e()), c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)), c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2)));
            case 8:
                C17294z1.m21760f(EnumC17062T.WHILE, 4, arrayList);
                InterfaceC17229q interfaceC17229q3 = (InterfaceC17229q) arrayList.get(0);
                InterfaceC17229q interfaceC17229q4 = (InterfaceC17229q) arrayList.get(1);
                InterfaceC17229q interfaceC17229q5 = (InterfaceC17229q) arrayList.get(2);
                InterfaceC17229q interfaceC17229qM20744a7 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(3));
                if (c17204m2.f55261b.m20744a(c17204m2, interfaceC17229q5).mo21457f().booleanValue()) {
                    InterfaceC17229q interfaceC17229qM21599a5 = c17204m2.m21599a((C17159g) interfaceC17229qM20744a7);
                    if (interfaceC17229qM21599a5 instanceof C17187k) {
                        C17187k c17187k5 = (C17187k) interfaceC17229qM21599a5;
                        if (!"break".equals(c17187k5.f55237b)) {
                            if ("return".equals(c17187k5.f55237b)) {
                                return c17187k5;
                            }
                            while (c17204m2.f55261b.m20744a(c17204m2, interfaceC17229q3).mo21457f().booleanValue()) {
                                interfaceC17229qM21599a = c17204m2.m21599a((C17159g) interfaceC17229qM20744a7);
                                if (interfaceC17229qM21599a instanceof C17187k) {
                                    c17187k = (C17187k) interfaceC17229qM21599a;
                                    if (!"break".equals(c17187k.f55237b)) {
                                        if ("return".equals(c17187k.f55237b)) {
                                            return c17187k;
                                        }
                                    }
                                }
                                c17204m2.m21600b(interfaceC17229q4);
                            }
                        }
                    } else {
                        while (c17204m2.f55261b.m20744a(c17204m2, interfaceC17229q3).mo21457f().booleanValue()) {
                            interfaceC17229qM21599a = c17204m2.m21599a((C17159g) interfaceC17229qM20744a7);
                            if (interfaceC17229qM21599a instanceof C17187k) {
                                c17187k = (C17187k) interfaceC17229qM21599a;
                                if (!"break".equals(c17187k.f55237b)) {
                                    if ("return".equals(c17187k.f55237b)) {
                                        return c17187k;
                                    }
                                }
                            }
                            c17204m2.m21600b(interfaceC17229q4);
                        }
                    }
                } else {
                    while (c17204m2.f55261b.m20744a(c17204m2, interfaceC17229q3).mo21457f().booleanValue()) {
                        interfaceC17229qM21599a = c17204m2.m21599a((C17159g) interfaceC17229qM20744a7);
                        if (interfaceC17229qM21599a instanceof C17187k) {
                            c17187k = (C17187k) interfaceC17229qM21599a;
                            if (!"break".equals(c17187k.f55237b)) {
                                if ("return".equals(c17187k.f55237b)) {
                                    return c17187k;
                                }
                            }
                        }
                        c17204m2.m21600b(interfaceC17229q4);
                    }
                }
                return InterfaceC17229q.f55292v;
            default:
                m21749b(str);
                throw null;
        }
    }
}

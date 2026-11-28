package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import p000A.C0001b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16951D extends AbstractC17285y {
    /* JADX INFO: renamed from: c */
    public static C17236r m20760c(C17204m2 c17204m2, ArrayList arrayList) {
        C17294z1.m21765k(EnumC17062T.FN, 2, arrayList);
        InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
        InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
        if (!(interfaceC17229qM20744a2 instanceof C17159g)) {
            throw new IllegalArgumentException(C0001b.m5e("FN requires an ArrayValue of parameter names found ", interfaceC17229qM20744a2.getClass().getCanonicalName()));
        }
        ArrayList arrayListM21453I = ((C17159g) interfaceC17229qM20744a2).m21453I();
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            arrayList2 = arrayList.subList(2, arrayList.size());
        }
        return new C17236r(interfaceC17229qM20744a.mo21456e(), arrayListM21453I, arrayList2, c17204m2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:98:0x00ab A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.AbstractC17285y
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo20737a(String str, C17204m2 c17204m2, ArrayList arrayList) {
        InterfaceC17229q interfaceC17229qM20744a;
        switch (C16965F.f54873a[C17294z1.m21756b(str).ordinal()]) {
            case 1:
                C17294z1.m21760f(EnumC17062T.APPLY, 3, arrayList);
                InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                String strMo21456e = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21456e();
                InterfaceC17229q interfaceC17229qM20744a3 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2));
                if (!(interfaceC17229qM20744a3 instanceof C17159g)) {
                    throw new IllegalArgumentException(C0001b.m5e("Function arguments for Apply are not a list found ", interfaceC17229qM20744a3.getClass().getCanonicalName()));
                }
                if (strMo21456e.isEmpty()) {
                    throw new IllegalArgumentException("Function name for apply is undefined");
                }
                return interfaceC17229qM20744a2.mo21461r(strMo21456e, c17204m2, ((C17159g) interfaceC17229qM20744a3).m21453I());
            case 2:
                return c17204m2.m21602d().m21599a(new C17159g(arrayList));
            case 3:
                C17294z1.m21760f(EnumC17062T.BREAK, 0, arrayList);
                return InterfaceC17229q.f55287A;
            case 4:
            case 5:
                if (!arrayList.isEmpty()) {
                    InterfaceC17229q interfaceC17229qM20744a4 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                    if (interfaceC17229qM20744a4 instanceof C17159g) {
                        return c17204m2.m21599a((C17159g) interfaceC17229qM20744a4);
                    }
                }
                return InterfaceC17229q.f55292v;
            case 6:
                C17294z1.m21760f(EnumC17062T.BREAK, 0, arrayList);
                return InterfaceC17229q.f55294z;
            case 7:
                C17294z1.m21765k(EnumC17062T.DEFINE_FUNCTION, 2, arrayList);
                C17236r c17236rM20760c = m20760c(c17204m2, arrayList);
                String str2 = c17236rM20760c.f55258a;
                if (str2 == null) {
                    c17204m2.m21605g("", c17236rM20760c);
                    return c17236rM20760c;
                }
                c17204m2.m21605g(str2, c17236rM20760c);
                return c17236rM20760c;
            case 8:
                return m20760c(c17204m2, arrayList);
            case 9:
                C17294z1.m21765k(EnumC17062T.IF, 2, arrayList);
                InterfaceC17229q interfaceC17229qM20744a5 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                InterfaceC17229q interfaceC17229qM20744a6 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                InterfaceC17229q interfaceC17229qM20744a7 = arrayList.size() > 2 ? c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2)) : null;
                InterfaceC17229q interfaceC17229q = InterfaceC17229q.f55292v;
                InterfaceC17229q interfaceC17229qM21599a = interfaceC17229qM20744a5.mo21457f().booleanValue() ? c17204m2.m21599a((C17159g) interfaceC17229qM20744a6) : interfaceC17229qM20744a7 != null ? c17204m2.m21599a((C17159g) interfaceC17229qM20744a7) : interfaceC17229q;
                return interfaceC17229qM21599a instanceof C17187k ? interfaceC17229qM21599a : interfaceC17229q;
            case 10:
                return new C17159g(arrayList);
            case 11:
                if (arrayList.isEmpty()) {
                    return InterfaceC17229q.f55288B;
                }
                C17294z1.m21760f(EnumC17062T.RETURN, 1, arrayList);
                return new C17187k("return", c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)));
            case 12:
                C17294z1.m21760f(EnumC17062T.SWITCH, 3, arrayList);
                InterfaceC17229q interfaceC17229qM20744a8 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                InterfaceC17229q interfaceC17229qM20744a9 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                InterfaceC17229q interfaceC17229qM20744a10 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2));
                if (!(interfaceC17229qM20744a9 instanceof C17159g)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(interfaceC17229qM20744a10 instanceof C17159g)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                C17159g c17159g = (C17159g) interfaceC17229qM20744a9;
                C17159g c17159g2 = (C17159g) interfaceC17229qM20744a10;
                boolean z10 = false;
                for (int i10 = 0; i10 < c17159g.m21447A(); i10++) {
                    if (z10) {
                        interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, c17159g2.m21463u(i10));
                        if (interfaceC17229qM20744a instanceof C17187k) {
                            if (!((C17187k) interfaceC17229qM20744a).f55237b.equals("break")) {
                                return interfaceC17229qM20744a;
                            }
                            return InterfaceC17229q.f55292v;
                        }
                        z10 = true;
                    } else if (interfaceC17229qM20744a8.equals(c17204m2.f55261b.m20744a(c17204m2, c17159g.m21463u(i10)))) {
                        interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, c17159g2.m21463u(i10));
                        if (interfaceC17229qM20744a instanceof C17187k) {
                            if (!((C17187k) interfaceC17229qM20744a).f55237b.equals("break")) {
                                return interfaceC17229qM20744a;
                            }
                            return InterfaceC17229q.f55292v;
                        }
                        z10 = true;
                    } else {
                        continue;
                    }
                }
                if (c17159g.m21447A() + 1 == c17159g2.m21447A()) {
                    InterfaceC17229q interfaceC17229qM20744a11 = c17204m2.f55261b.m20744a(c17204m2, c17159g2.m21463u(c17159g.m21447A()));
                    if (interfaceC17229qM20744a11 instanceof C17187k) {
                        String str3 = ((C17187k) interfaceC17229qM20744a11).f55237b;
                        if (str3.equals("return") || str3.equals("continue")) {
                            return interfaceC17229qM20744a11;
                        }
                    }
                }
                return InterfaceC17229q.f55292v;
            case 13:
                C17294z1.m21760f(EnumC17062T.TERNARY, 3, arrayList);
                if (c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21457f().booleanValue()) {
                    return c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                }
                return c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2));
            default:
                m21749b(str);
                throw null;
        }
    }
}

package com.google.android.gms.internal.measurement;

import J4.C1480w1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q extends AbstractC4726y {
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final InterfaceC4671q a(String str, C4646m2 c4646m2, ArrayList arrayList) {
        String str2;
        int i10 = 0;
        switch (P.f53578a[C4735z1.b(str).ordinal()]) {
            case 1:
                C4735z1.f(T.ASSIGN, 2, arrayList);
                InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                if (!(interfaceC4671qA instanceof C4684s)) {
                    throw new IllegalArgumentException(A.b.e("Expected string for assign var. got ", interfaceC4671qA.getClass().getCanonicalName()));
                }
                C4684s c4684s = (C4684s) interfaceC4671qA;
                boolean zF = c4646m2.f(c4684s.f53873a);
                String str3 = c4684s.f53873a;
                if (!zF) {
                    throw new IllegalArgumentException(A.b.e("Attempting to assign undefined value ", str3));
                }
                InterfaceC4671q interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                c4646m2.g(str3, interfaceC4671qA2);
                return interfaceC4671qA2;
            case 2:
                C4735z1.k(T.CONST, 2, arrayList);
                if (arrayList.size() % 2 != 0) {
                    throw new IllegalArgumentException(F9.c.a(arrayList.size(), "CONST requires an even number of arguments, found "));
                }
                while (i10 < arrayList.size() - 1) {
                    InterfaceC4671q interfaceC4671qA3 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(i10));
                    if (!(interfaceC4671qA3 instanceof C4684s)) {
                        throw new IllegalArgumentException(A.b.e("Expected string for const name. got ", interfaceC4671qA3.getClass().getCanonicalName()));
                    }
                    String str4 = ((C4684s) interfaceC4671qA3).f53873a;
                    c4646m2.e(str4, c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(i10 + 1)));
                    c4646m2.f53819d.put(str4, Boolean.TRUE);
                    i10 += 2;
                }
                return InterfaceC4671q.f53848v;
            case 3:
                if (arrayList.isEmpty()) {
                    return new C4601g();
                }
                C4601g c4601g = new C4601g();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC4671q interfaceC4671qA4 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) it.next());
                    if (interfaceC4671qA4 instanceof C4629k) {
                        throw new IllegalStateException("Failed to evaluate array element");
                    }
                    c4601g.E(i10, interfaceC4671qA4);
                    i10++;
                }
                return c4601g;
            case 4:
                if (arrayList.isEmpty()) {
                    return new C4664p();
                }
                if (arrayList.size() % 2 != 0) {
                    throw new IllegalArgumentException(F9.c.a(arrayList.size(), "CREATE_OBJECT requires an even number of arguments, found "));
                }
                C4664p c4664p = new C4664p();
                while (i10 < arrayList.size() - 1) {
                    InterfaceC4671q interfaceC4671qA5 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(i10));
                    InterfaceC4671q interfaceC4671qA6 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(i10 + 1));
                    if ((interfaceC4671qA5 instanceof C4629k) || (interfaceC4671qA6 instanceof C4629k)) {
                        throw new IllegalStateException("Failed to evaluate map entry");
                    }
                    c4664p.s(interfaceC4671qA5.e(), interfaceC4671qA6);
                    i10 += 2;
                }
                return c4664p;
            case 5:
                C4735z1.k(T.EXPRESSION_LIST, 1, arrayList);
                InterfaceC4671q interfaceC4671qA7 = InterfaceC4671q.f53848v;
                while (i10 < arrayList.size()) {
                    interfaceC4671qA7 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(i10));
                    if (interfaceC4671qA7 instanceof C4629k) {
                        throw new IllegalStateException("ControlValue cannot be in an expression list");
                    }
                    i10++;
                }
                return interfaceC4671qA7;
            case 6:
                C4735z1.f(T.GET, 1, arrayList);
                InterfaceC4671q interfaceC4671qA8 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                if (interfaceC4671qA8 instanceof C4684s) {
                    return c4646m2.c(((C4684s) interfaceC4671qA8).f53873a);
                }
                throw new IllegalArgumentException(A.b.e("Expected string for get var. got ", interfaceC4671qA8.getClass().getCanonicalName()));
            case 7:
            case 8:
                C4735z1.f(T.GET_PROPERTY, 2, arrayList);
                InterfaceC4671q interfaceC4671qA9 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                InterfaceC4671q interfaceC4671qA10 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                if ((interfaceC4671qA9 instanceof C4601g) && C4735z1.l(interfaceC4671qA10)) {
                    return ((C4601g) interfaceC4671qA9).u(interfaceC4671qA10.d().intValue());
                }
                if (interfaceC4671qA9 instanceof InterfaceC4636l) {
                    return ((InterfaceC4636l) interfaceC4671qA9).n(interfaceC4671qA10.e());
                }
                if (interfaceC4671qA9 instanceof C4684s) {
                    if ("length".equals(interfaceC4671qA10.e())) {
                        return new C4622j(Double.valueOf(((C4684s) interfaceC4671qA9).f53873a.length()));
                    }
                    if (C4735z1.l(interfaceC4671qA10)) {
                        C4684s c4684s2 = (C4684s) interfaceC4671qA9;
                        if (interfaceC4671qA10.d().doubleValue() < c4684s2.f53873a.length()) {
                            return new C4684s(String.valueOf(c4684s2.f53873a.charAt(interfaceC4671qA10.d().intValue())));
                        }
                    }
                }
                return InterfaceC4671q.f53848v;
            case 9:
                C4735z1.f(T.NULL, 0, arrayList);
                return InterfaceC4671q.w;
            case 10:
                C4735z1.f(T.SET_PROPERTY, 3, arrayList);
                InterfaceC4671q interfaceC4671qA11 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                InterfaceC4671q interfaceC4671qA12 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                InterfaceC4671q interfaceC4671qA13 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(2));
                if (interfaceC4671qA11 == InterfaceC4671q.f53848v || interfaceC4671qA11 == InterfaceC4671q.w) {
                    throw new IllegalStateException(C1480w1.d("Can't set property ", interfaceC4671qA12.e(), " of ", interfaceC4671qA11.e()));
                }
                if ((interfaceC4671qA11 instanceof C4601g) && (interfaceC4671qA12 instanceof C4622j)) {
                    ((C4601g) interfaceC4671qA11).E(((C4622j) interfaceC4671qA12).f53783a.intValue(), interfaceC4671qA13);
                    return interfaceC4671qA13;
                }
                if (interfaceC4671qA11 instanceof InterfaceC4636l) {
                    ((InterfaceC4636l) interfaceC4671qA11).s(interfaceC4671qA12.e(), interfaceC4671qA13);
                }
                return interfaceC4671qA13;
            case 11:
                C4735z1.f(T.TYPEOF, 1, arrayList);
                InterfaceC4671q interfaceC4671qA14 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                if (interfaceC4671qA14 instanceof C4719x) {
                    str2 = "undefined";
                } else if (interfaceC4671qA14 instanceof C4608h) {
                    str2 = "boolean";
                } else if (interfaceC4671qA14 instanceof C4622j) {
                    str2 = "number";
                } else if (interfaceC4671qA14 instanceof C4684s) {
                    str2 = "string";
                } else if (interfaceC4671qA14 instanceof r) {
                    str2 = "function";
                } else {
                    if ((interfaceC4671qA14 instanceof C4691t) || (interfaceC4671qA14 instanceof C4629k)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", interfaceC4671qA14));
                    }
                    str2 = "object";
                }
                return new C4684s(str2);
            case 12:
                C4735z1.f(T.UNDEFINED, 0, arrayList);
                return InterfaceC4671q.f53848v;
            case 13:
                C4735z1.k(T.VAR, 1, arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    InterfaceC4671q interfaceC4671qA15 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) it2.next());
                    if (!(interfaceC4671qA15 instanceof C4684s)) {
                        throw new IllegalArgumentException(A.b.e("Expected string for var name. got ", interfaceC4671qA15.getClass().getCanonicalName()));
                    }
                    c4646m2.e(((C4684s) interfaceC4671qA15).f53873a, InterfaceC4671q.f53848v);
                }
                return InterfaceC4671q.f53848v;
            default:
                b(str);
                throw null;
        }
    }
}

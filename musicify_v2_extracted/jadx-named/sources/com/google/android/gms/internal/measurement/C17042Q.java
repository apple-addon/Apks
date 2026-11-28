package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import p000A.C0001b;
import p118F9.C1357c;
import p196J4.C2802w1;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17042Q extends AbstractC17285y {
    @Override // com.google.android.gms.internal.measurement.AbstractC17285y
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo20737a(String str, C17204m2 c17204m2, ArrayList arrayList) {
        String str2;
        int i10 = 0;
        switch (C17035P.f55021a[C17294z1.m21756b(str).ordinal()]) {
            case 1:
                C17294z1.m21760f(EnumC17062T.ASSIGN, 2, arrayList);
                InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (!(interfaceC17229qM20744a instanceof C17243s)) {
                    throw new IllegalArgumentException(C0001b.m5e("Expected string for assign var. got ", interfaceC17229qM20744a.getClass().getCanonicalName()));
                }
                C17243s c17243s = (C17243s) interfaceC17229qM20744a;
                boolean zM21604f = c17204m2.m21604f(c17243s.f55318a);
                String str3 = c17243s.f55318a;
                if (!zM21604f) {
                    throw new IllegalArgumentException(C0001b.m5e("Attempting to assign undefined value ", str3));
                }
                InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                c17204m2.m21605g(str3, interfaceC17229qM20744a2);
                return interfaceC17229qM20744a2;
            case 2:
                C17294z1.m21765k(EnumC17062T.CONST, 2, arrayList);
                if (arrayList.size() % 2 != 0) {
                    throw new IllegalArgumentException(C1357c.m2282a(arrayList.size(), "CONST requires an even number of arguments, found "));
                }
                while (i10 < arrayList.size() - 1) {
                    InterfaceC17229q interfaceC17229qM20744a3 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(i10));
                    if (!(interfaceC17229qM20744a3 instanceof C17243s)) {
                        throw new IllegalArgumentException(C0001b.m5e("Expected string for const name. got ", interfaceC17229qM20744a3.getClass().getCanonicalName()));
                    }
                    String str4 = ((C17243s) interfaceC17229qM20744a3).f55318a;
                    c17204m2.m21603e(str4, c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(i10 + 1)));
                    c17204m2.f55263d.put(str4, Boolean.TRUE);
                    i10 += 2;
                }
                return InterfaceC17229q.f55292v;
            case 3:
                if (arrayList.isEmpty()) {
                    return new C17159g();
                }
                C17159g c17159g = new C17159g();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC17229q interfaceC17229qM20744a4 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) it.next());
                    if (interfaceC17229qM20744a4 instanceof C17187k) {
                        throw new IllegalStateException("Failed to evaluate array element");
                    }
                    c17159g.m21450E(i10, interfaceC17229qM20744a4);
                    i10++;
                }
                return c17159g;
            case 4:
                if (arrayList.isEmpty()) {
                    return new C17222p();
                }
                if (arrayList.size() % 2 != 0) {
                    throw new IllegalArgumentException(C1357c.m2282a(arrayList.size(), "CREATE_OBJECT requires an even number of arguments, found "));
                }
                C17222p c17222p = new C17222p();
                while (i10 < arrayList.size() - 1) {
                    InterfaceC17229q interfaceC17229qM20744a5 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(i10));
                    InterfaceC17229q interfaceC17229qM20744a6 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(i10 + 1));
                    if ((interfaceC17229qM20744a5 instanceof C17187k) || (interfaceC17229qM20744a6 instanceof C17187k)) {
                        throw new IllegalStateException("Failed to evaluate map entry");
                    }
                    c17222p.mo21462s(interfaceC17229qM20744a5.mo21456e(), interfaceC17229qM20744a6);
                    i10 += 2;
                }
                return c17222p;
            case 5:
                C17294z1.m21765k(EnumC17062T.EXPRESSION_LIST, 1, arrayList);
                InterfaceC17229q interfaceC17229qM20744a7 = InterfaceC17229q.f55292v;
                while (i10 < arrayList.size()) {
                    interfaceC17229qM20744a7 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(i10));
                    if (interfaceC17229qM20744a7 instanceof C17187k) {
                        throw new IllegalStateException("ControlValue cannot be in an expression list");
                    }
                    i10++;
                }
                return interfaceC17229qM20744a7;
            case 6:
                C17294z1.m21760f(EnumC17062T.GET, 1, arrayList);
                InterfaceC17229q interfaceC17229qM20744a8 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (interfaceC17229qM20744a8 instanceof C17243s) {
                    return c17204m2.m21601c(((C17243s) interfaceC17229qM20744a8).f55318a);
                }
                throw new IllegalArgumentException(C0001b.m5e("Expected string for get var. got ", interfaceC17229qM20744a8.getClass().getCanonicalName()));
            case 7:
            case 8:
                C17294z1.m21760f(EnumC17062T.GET_PROPERTY, 2, arrayList);
                InterfaceC17229q interfaceC17229qM20744a9 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                InterfaceC17229q interfaceC17229qM20744a10 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                if ((interfaceC17229qM20744a9 instanceof C17159g) && C17294z1.m21766l(interfaceC17229qM20744a10)) {
                    return ((C17159g) interfaceC17229qM20744a9).m21463u(interfaceC17229qM20744a10.mo21455d().intValue());
                }
                if (interfaceC17229qM20744a9 instanceof InterfaceC17194l) {
                    return ((InterfaceC17194l) interfaceC17229qM20744a9).mo21459n(interfaceC17229qM20744a10.mo21456e());
                }
                if (interfaceC17229qM20744a9 instanceof C17243s) {
                    if ("length".equals(interfaceC17229qM20744a10.mo21456e())) {
                        return new C17180j(Double.valueOf(((C17243s) interfaceC17229qM20744a9).f55318a.length()));
                    }
                    if (C17294z1.m21766l(interfaceC17229qM20744a10)) {
                        C17243s c17243s2 = (C17243s) interfaceC17229qM20744a9;
                        if (interfaceC17229qM20744a10.mo21455d().doubleValue() < c17243s2.f55318a.length()) {
                            return new C17243s(String.valueOf(c17243s2.f55318a.charAt(interfaceC17229qM20744a10.mo21455d().intValue())));
                        }
                    }
                }
                return InterfaceC17229q.f55292v;
            case 9:
                C17294z1.m21760f(EnumC17062T.NULL, 0, arrayList);
                return InterfaceC17229q.f55293w;
            case 10:
                C17294z1.m21760f(EnumC17062T.SET_PROPERTY, 3, arrayList);
                InterfaceC17229q interfaceC17229qM20744a11 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                InterfaceC17229q interfaceC17229qM20744a12 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                InterfaceC17229q interfaceC17229qM20744a13 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(2));
                if (interfaceC17229qM20744a11 == InterfaceC17229q.f55292v || interfaceC17229qM20744a11 == InterfaceC17229q.f55293w) {
                    throw new IllegalStateException(C2802w1.m4655d("Can't set property ", interfaceC17229qM20744a12.mo21456e(), " of ", interfaceC17229qM20744a11.mo21456e()));
                }
                if ((interfaceC17229qM20744a11 instanceof C17159g) && (interfaceC17229qM20744a12 instanceof C17180j)) {
                    ((C17159g) interfaceC17229qM20744a11).m21450E(((C17180j) interfaceC17229qM20744a12).f55227a.intValue(), interfaceC17229qM20744a13);
                    return interfaceC17229qM20744a13;
                }
                if (interfaceC17229qM20744a11 instanceof InterfaceC17194l) {
                    ((InterfaceC17194l) interfaceC17229qM20744a11).mo21462s(interfaceC17229qM20744a12.mo21456e(), interfaceC17229qM20744a13);
                }
                return interfaceC17229qM20744a13;
            case 11:
                C17294z1.m21760f(EnumC17062T.TYPEOF, 1, arrayList);
                InterfaceC17229q interfaceC17229qM20744a14 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (interfaceC17229qM20744a14 instanceof C17278x) {
                    str2 = "undefined";
                } else if (interfaceC17229qM20744a14 instanceof C17166h) {
                    str2 = "boolean";
                } else if (interfaceC17229qM20744a14 instanceof C17180j) {
                    str2 = "number";
                } else if (interfaceC17229qM20744a14 instanceof C17243s) {
                    str2 = "string";
                } else if (interfaceC17229qM20744a14 instanceof C17236r) {
                    str2 = "function";
                } else {
                    if ((interfaceC17229qM20744a14 instanceof C17250t) || (interfaceC17229qM20744a14 instanceof C17187k)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", interfaceC17229qM20744a14));
                    }
                    str2 = "object";
                }
                return new C17243s(str2);
            case 12:
                C17294z1.m21760f(EnumC17062T.UNDEFINED, 0, arrayList);
                return InterfaceC17229q.f55292v;
            case 13:
                C17294z1.m21765k(EnumC17062T.VAR, 1, arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    InterfaceC17229q interfaceC17229qM20744a15 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) it2.next());
                    if (!(interfaceC17229qM20744a15 instanceof C17243s)) {
                        throw new IllegalArgumentException(C0001b.m5e("Expected string for var name. got ", interfaceC17229qM20744a15.getClass().getCanonicalName()));
                    }
                    c17204m2.m21603e(((C17243s) interfaceC17229qM20744a15).f55318a, InterfaceC17229q.f55292v);
                }
                return InterfaceC17229q.f55292v;
            default:
                m21749b(str);
                throw null;
        }
    }
}

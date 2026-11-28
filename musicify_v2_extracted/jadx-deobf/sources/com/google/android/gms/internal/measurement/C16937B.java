package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16937B extends AbstractC17285y {
    /* JADX INFO: renamed from: c */
    public static boolean m20734c(InterfaceC17229q interfaceC17229q, InterfaceC17229q interfaceC17229q2) {
        InterfaceC17229q c17180j;
        InterfaceC17229q c17180j2;
        while (!interfaceC17229q.getClass().equals(interfaceC17229q2.getClass())) {
            if (((interfaceC17229q instanceof C17278x) || (interfaceC17229q instanceof C17215o)) && ((interfaceC17229q2 instanceof C17278x) || (interfaceC17229q2 instanceof C17215o))) {
                return true;
            }
            boolean z10 = interfaceC17229q instanceof C17180j;
            if (z10 && (interfaceC17229q2 instanceof C17243s)) {
                c17180j2 = new C17180j(interfaceC17229q2.mo21455d());
            } else {
                boolean z11 = interfaceC17229q instanceof C17243s;
                if (z11 && (interfaceC17229q2 instanceof C17180j)) {
                    c17180j = new C17180j(interfaceC17229q.mo21455d());
                } else if (interfaceC17229q instanceof C17166h) {
                    c17180j = new C17180j(interfaceC17229q.mo21455d());
                } else if (interfaceC17229q2 instanceof C17166h) {
                    c17180j2 = new C17180j(interfaceC17229q2.mo21455d());
                } else if ((z11 || z10) && (interfaceC17229q2 instanceof InterfaceC17194l)) {
                    c17180j2 = new C17243s(interfaceC17229q2.mo21456e());
                } else {
                    if (!(interfaceC17229q instanceof InterfaceC17194l) || (!(interfaceC17229q2 instanceof C17243s) && !(interfaceC17229q2 instanceof C17180j))) {
                        return false;
                    }
                    c17180j = new C17243s(interfaceC17229q.mo21456e());
                }
                interfaceC17229q = c17180j;
            }
            interfaceC17229q2 = c17180j2;
        }
        if ((interfaceC17229q instanceof C17278x) || (interfaceC17229q instanceof C17215o)) {
            return true;
        }
        if (interfaceC17229q instanceof C17180j) {
            return (Double.isNaN(interfaceC17229q.mo21455d().doubleValue()) || Double.isNaN(interfaceC17229q2.mo21455d().doubleValue()) || interfaceC17229q.mo21455d().doubleValue() != interfaceC17229q2.mo21455d().doubleValue()) ? false : true;
        }
        if (interfaceC17229q instanceof C17243s) {
            return interfaceC17229q.mo21456e().equals(interfaceC17229q2.mo21456e());
        }
        if (interfaceC17229q instanceof C17166h) {
            return interfaceC17229q.mo21457f().equals(interfaceC17229q2.mo21457f());
        }
        return interfaceC17229q == interfaceC17229q2;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m20735d(InterfaceC17229q interfaceC17229q, InterfaceC17229q interfaceC17229q2) {
        if (interfaceC17229q instanceof InterfaceC17194l) {
            interfaceC17229q = new C17243s(interfaceC17229q.mo21456e());
        }
        if (interfaceC17229q2 instanceof InterfaceC17194l) {
            interfaceC17229q2 = new C17243s(interfaceC17229q2.mo21456e());
        }
        if ((interfaceC17229q instanceof C17243s) && (interfaceC17229q2 instanceof C17243s)) {
            return ((C17243s) interfaceC17229q).f55318a.compareTo(((C17243s) interfaceC17229q2).f55318a) < 0;
        }
        double dDoubleValue = interfaceC17229q.mo21455d().doubleValue();
        double dDoubleValue2 = interfaceC17229q2.mo21455d().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == -0.0d) || ((dDoubleValue == -0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m20736e(InterfaceC17229q interfaceC17229q, InterfaceC17229q interfaceC17229q2) {
        if (interfaceC17229q instanceof InterfaceC17194l) {
            interfaceC17229q = new C17243s(interfaceC17229q.mo21456e());
        }
        if (interfaceC17229q2 instanceof InterfaceC17194l) {
            interfaceC17229q2 = new C17243s(interfaceC17229q2.mo21456e());
        }
        return (((interfaceC17229q instanceof C17243s) && (interfaceC17229q2 instanceof C17243s)) || !(Double.isNaN(interfaceC17229q.mo21455d().doubleValue()) || Double.isNaN(interfaceC17229q2.mo21455d().doubleValue()))) && !m20735d(interfaceC17229q2, interfaceC17229q);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0064  */
    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    @Override // com.google.android.gms.internal.measurement.AbstractC17285y
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo20737a(String str, C17204m2 c17204m2, ArrayList arrayList) {
        boolean zM20734c;
        boolean zM21762h;
        C17294z1.m21759e(2, C17294z1.m21756b(str).name(), arrayList);
        InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
        InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
        switch (C16958E.f54866a[C17294z1.m21756b(str).ordinal()]) {
            case 1:
                zM20734c = m20734c(interfaceC17229qM20744a, interfaceC17229qM20744a2);
                return zM20734c ? InterfaceC17229q.f55289C : InterfaceC17229q.f55290D;
            case 2:
                zM20734c = m20735d(interfaceC17229qM20744a2, interfaceC17229qM20744a);
                if (zM20734c) {
                }
            case 3:
                zM20734c = m20736e(interfaceC17229qM20744a2, interfaceC17229qM20744a);
                if (zM20734c) {
                }
            case 4:
                zM20734c = C17294z1.m21762h(interfaceC17229qM20744a, interfaceC17229qM20744a2);
                if (zM20734c) {
                }
            case 5:
                zM21762h = C17294z1.m21762h(interfaceC17229qM20744a, interfaceC17229qM20744a2);
                zM20734c = !zM21762h;
                if (zM20734c) {
                }
            case 6:
                zM20734c = m20735d(interfaceC17229qM20744a, interfaceC17229qM20744a2);
                if (zM20734c) {
                }
            case 7:
                zM20734c = m20736e(interfaceC17229qM20744a, interfaceC17229qM20744a2);
                if (zM20734c) {
                }
            case 8:
                zM21762h = m20734c(interfaceC17229qM20744a, interfaceC17229qM20744a2);
                zM20734c = !zM21762h;
                if (zM20734c) {
                }
            default:
                m21749b(str);
                throw null;
        }
    }
}

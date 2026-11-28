package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import p000A.C0002c;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17014M extends AbstractC17285y {
    @Override // com.google.android.gms.internal.measurement.AbstractC17285y
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo20737a(String str, C17204m2 c17204m2, ArrayList arrayList) {
        switch (C17028O.f55015a[C17294z1.m21756b(str).ordinal()]) {
            case 1:
                C17294z1.m21760f(EnumC17062T.ADD, 2, arrayList);
                InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                if ((interfaceC17229qM20744a instanceof InterfaceC17194l) || (interfaceC17229qM20744a instanceof C17243s) || (interfaceC17229qM20744a2 instanceof InterfaceC17194l) || (interfaceC17229qM20744a2 instanceof C17243s)) {
                    return new C17243s(C0002c.m10d(interfaceC17229qM20744a.mo21456e(), interfaceC17229qM20744a2.mo21456e()));
                }
                return new C17180j(Double.valueOf(interfaceC17229qM20744a2.mo21455d().doubleValue() + interfaceC17229qM20744a.mo21455d().doubleValue()));
            case 2:
                C17294z1.m21760f(EnumC17062T.DIVIDE, 2, arrayList);
                return new C17180j(Double.valueOf(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue() / c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue()));
            case 3:
                C17294z1.m21760f(EnumC17062T.MODULUS, 2, arrayList);
                return new C17180j(Double.valueOf(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue() % c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue()));
            case 4:
                C17294z1.m21760f(EnumC17062T.MULTIPLY, 2, arrayList);
                return new C17180j(Double.valueOf(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue() * c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue()));
            case 5:
                C17294z1.m21760f(EnumC17062T.NEGATE, 1, arrayList);
                return new C17180j(Double.valueOf(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue() * (-1.0d)));
            case 6:
            case 7:
                C17294z1.m21759e(2, str, arrayList);
                InterfaceC17229q interfaceC17229qM20744a3 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                c17204m2.m21600b((InterfaceC17229q) arrayList.get(1));
                return interfaceC17229qM20744a3;
            case 8:
            case 9:
                C17294z1.m21759e(1, str, arrayList);
                return c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
            case 10:
                C17294z1.m21760f(EnumC17062T.SUBTRACT, 2, arrayList);
                InterfaceC17229q interfaceC17229qM20744a4 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                return new C17180j(Double.valueOf(interfaceC17229qM20744a4.mo21455d().doubleValue() + (c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue() * (-1.0d))));
            default:
                m21749b(str);
                throw null;
        }
    }
}

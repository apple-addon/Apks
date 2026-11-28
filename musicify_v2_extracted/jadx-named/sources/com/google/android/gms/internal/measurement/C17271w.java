package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17271w extends AbstractC17285y {
    @Override // com.google.android.gms.internal.measurement.AbstractC17285y
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo20737a(String str, C17204m2 c17204m2, ArrayList arrayList) {
        switch (C17292z.f55377a[C17294z1.m21756b(str).ordinal()]) {
            case 1:
                C17294z1.m21760f(EnumC17062T.BITWISE_AND, 2, arrayList);
                return new C17180j(Double.valueOf(C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue()) & C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue())));
            case 2:
                C17294z1.m21760f(EnumC17062T.BITWISE_LEFT_SHIFT, 2, arrayList);
                return new C17180j(Double.valueOf(C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue()) << ((int) (((long) C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue())) & 31))));
            case 3:
                C17294z1.m21760f(EnumC17062T.BITWISE_NOT, 1, arrayList);
                return new C17180j(Double.valueOf(~C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue())));
            case 4:
                C17294z1.m21760f(EnumC17062T.BITWISE_OR, 2, arrayList);
                return new C17180j(Double.valueOf(C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue()) | C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue())));
            case 5:
                C17294z1.m21760f(EnumC17062T.BITWISE_RIGHT_SHIFT, 2, arrayList);
                return new C17180j(Double.valueOf(C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue()) >> ((int) (((long) C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue())) & 31))));
            case 6:
                C17294z1.m21760f(EnumC17062T.BITWISE_UNSIGNED_RIGHT_SHIFT, 2, arrayList);
                return new C17180j(Double.valueOf((((long) C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue())) & 4294967295L) >>> ((int) (((long) C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue())) & 31))));
            case 7:
                C17294z1.m21760f(EnumC17062T.BITWISE_XOR, 2, arrayList);
                return new C17180j(Double.valueOf(C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue()) ^ C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue())));
            default:
                m21749b(str);
                throw null;
        }
    }
}

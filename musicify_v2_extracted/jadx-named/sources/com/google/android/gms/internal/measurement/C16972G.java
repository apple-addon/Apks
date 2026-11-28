package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16972G extends AbstractC17285y {
    @Override // com.google.android.gms.internal.measurement.AbstractC17285y
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo20737a(String str, C17204m2 c17204m2, ArrayList arrayList) {
        int i10 = C16993J.f54900a[C17294z1.m21756b(str).ordinal()];
        if (i10 == 1) {
            C17294z1.m21760f(EnumC17062T.AND, 2, arrayList);
            InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
            if (!interfaceC17229qM20744a.mo21457f().booleanValue()) {
                return interfaceC17229qM20744a;
            }
            return c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
        }
        if (i10 == 2) {
            C17294z1.m21760f(EnumC17062T.NOT, 1, arrayList);
            return new C17166h(Boolean.valueOf(!c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21457f().booleanValue()));
        }
        if (i10 != 3) {
            m21749b(str);
            throw null;
        }
        C17294z1.m21760f(EnumC17062T.OR, 2, arrayList);
        InterfaceC17229q interfaceC17229qM20744a2 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
        if (interfaceC17229qM20744a2.mo21457f().booleanValue()) {
            return interfaceC17229qM20744a2;
        }
        return c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
    }
}

package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import p000A.C0001b;
import p118F9.C1364j;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17021N extends AbstractC17285y {
    @Override // com.google.android.gms.internal.measurement.AbstractC17285y
    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q mo20737a(String str, C17204m2 c17204m2, ArrayList arrayList) {
        if (str == null || str.isEmpty() || !c17204m2.m21604f(str)) {
            throw new IllegalArgumentException(C0001b.m5e("Command not found: ", str));
        }
        InterfaceC17229q interfaceC17229qM21601c = c17204m2.m21601c(str);
        if (interfaceC17229qM21601c instanceof AbstractC17201m) {
            return ((AbstractC17201m) interfaceC17229qM21601c).mo21220a(c17204m2, arrayList);
        }
        throw new IllegalArgumentException(C1364j.m2297c("Function ", str, " is not defined"));
    }
}

package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends AbstractC4726y {
    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final InterfaceC4671q a(String str, C4646m2 c4646m2, ArrayList arrayList) {
        if (str == null || str.isEmpty() || !c4646m2.f(str)) {
            throw new IllegalArgumentException(A.b.e("Command not found: ", str));
        }
        InterfaceC4671q interfaceC4671qC = c4646m2.c(str);
        if (interfaceC4671qC instanceof AbstractC4643m) {
            return ((AbstractC4643m) interfaceC4671qC).a(c4646m2, arrayList);
        }
        throw new IllegalArgumentException(F9.j.c("Function ", str, " is not defined"));
    }
}

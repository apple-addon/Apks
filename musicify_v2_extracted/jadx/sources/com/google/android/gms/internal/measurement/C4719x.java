package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4719x implements InterfaceC4671q {
    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q c() {
        return InterfaceC4671q.f53848v;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Double d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final String e() {
        return "undefined";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof C4719x;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Boolean f() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Iterator<InterfaceC4671q> g() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q r(String str, C4646m2 c4646m2, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }
}

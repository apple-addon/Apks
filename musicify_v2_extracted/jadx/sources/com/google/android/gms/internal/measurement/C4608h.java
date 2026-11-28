package com.google.android.gms.internal.measurement;

import I3.C1283d;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4608h implements InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f53764a;

    public C4608h(Boolean bool) {
        if (bool == null) {
            this.f53764a = false;
        } else {
            this.f53764a = bool.booleanValue();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q c() {
        return new C4608h(Boolean.valueOf(this.f53764a));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Double d() {
        return Double.valueOf(this.f53764a ? 1.0d : 0.0d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final String e() {
        return Boolean.toString(this.f53764a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4608h) && this.f53764a == ((C4608h) obj).f53764a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Boolean f() {
        return Boolean.valueOf(this.f53764a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Iterator<InterfaceC4671q> g() {
        return null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f53764a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q r(String str, C4646m2 c4646m2, ArrayList arrayList) {
        boolean zEquals = "toString".equals(str);
        boolean z10 = this.f53764a;
        if (zEquals) {
            return new C4684s(Boolean.toString(z10));
        }
        throw new IllegalArgumentException(C1283d.d(Boolean.toString(z10), ".", str, " is not a function."));
    }

    public final String toString() {
        return String.valueOf(this.f53764a);
    }
}

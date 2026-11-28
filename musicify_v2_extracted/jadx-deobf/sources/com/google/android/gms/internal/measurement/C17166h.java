package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import p174I3.C2212d;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17166h implements InterfaceC17229q {

    /* JADX INFO: renamed from: a */
    public final boolean f55208a;

    public C17166h(Boolean bool) {
        if (bool == null) {
            this.f55208a = false;
        } else {
            this.f55208a = bool.booleanValue();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: c */
    public final InterfaceC17229q mo21454c() {
        return new C17166h(Boolean.valueOf(this.f55208a));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: d */
    public final Double mo21455d() {
        return Double.valueOf(this.f55208a ? 1.0d : 0.0d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: e */
    public final String mo21456e() {
        return Boolean.toString(this.f55208a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C17166h) && this.f55208a == ((C17166h) obj).f55208a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: f */
    public final Boolean mo21457f() {
        return Boolean.valueOf(this.f55208a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: g */
    public final Iterator<InterfaceC17229q> mo21458g() {
        return null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f55208a).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: r */
    public final InterfaceC17229q mo21461r(String str, C17204m2 c17204m2, ArrayList arrayList) {
        boolean zEquals = "toString".equals(str);
        boolean z10 = this.f55208a;
        if (zEquals) {
            return new C17243s(Boolean.toString(z10));
        }
        throw new IllegalArgumentException(C2212d.m3577d(Boolean.toString(z10), ".", str, " is not a function."));
    }

    public final String toString() {
        return String.valueOf(this.f55208a);
    }
}

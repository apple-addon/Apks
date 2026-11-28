package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17187k implements InterfaceC17229q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17229q f55236a;

    /* JADX INFO: renamed from: b */
    public final String f55237b;

    public C17187k() {
        this.f55236a = InterfaceC17229q.f55292v;
        this.f55237b = "return";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: c */
    public final InterfaceC17229q mo21454c() {
        return new C17187k(this.f55237b, this.f55236a.mo21454c());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: d */
    public final Double mo21455d() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: e */
    public final String mo21456e() {
        throw new IllegalStateException("Control is not a String");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C17187k)) {
            return false;
        }
        C17187k c17187k = (C17187k) obj;
        return this.f55237b.equals(c17187k.f55237b) && this.f55236a.equals(c17187k.f55236a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: f */
    public final Boolean mo21457f() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: g */
    public final Iterator<InterfaceC17229q> mo21458g() {
        return null;
    }

    public final int hashCode() {
        return this.f55236a.hashCode() + (this.f55237b.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: r */
    public final InterfaceC17229q mo21461r(String str, C17204m2 c17204m2, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public C17187k(String str) {
        this.f55236a = InterfaceC17229q.f55292v;
        this.f55237b = str;
    }

    public C17187k(String str, InterfaceC17229q interfaceC17229q) {
        this.f55236a = interfaceC17229q;
        this.f55237b = str;
    }
}

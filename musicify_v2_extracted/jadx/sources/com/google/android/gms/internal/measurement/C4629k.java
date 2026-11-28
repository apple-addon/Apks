package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4629k implements InterfaceC4671q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4671q f53792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53793b;

    public C4629k() {
        this.f53792a = InterfaceC4671q.f53848v;
        this.f53793b = "return";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q c() {
        return new C4629k(this.f53793b, this.f53792a.c());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Double d() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final String e() {
        throw new IllegalStateException("Control is not a String");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4629k)) {
            return false;
        }
        C4629k c4629k = (C4629k) obj;
        return this.f53793b.equals(c4629k.f53793b) && this.f53792a.equals(c4629k.f53792a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Boolean f() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Iterator<InterfaceC4671q> g() {
        return null;
    }

    public final int hashCode() {
        return this.f53792a.hashCode() + (this.f53793b.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q r(String str, C4646m2 c4646m2, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public C4629k(String str) {
        this.f53792a = InterfaceC4671q.f53848v;
        this.f53793b = str;
    }

    public C4629k(String str, InterfaceC4671q interfaceC4671q) {
        this.f53792a = interfaceC4671q;
        this.f53793b = str;
    }
}

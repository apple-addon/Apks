package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends D {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final J f53966e = new J(0, new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f53967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53968d;

    public J(int i10, Object[] objArr) {
        this.f53967c = objArr;
        this.f53968d = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.D, com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.f53967c;
        int i10 = this.f53968d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int e() {
        return this.f53968d;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        r.a(i10, this.f53968d);
        Object obj = this.f53967c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final boolean q() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final Object[] r() {
        return this.f53967c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53968d;
    }
}

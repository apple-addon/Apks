package com.google.android.gms.internal.cast;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16808m1 extends AbstractC16745f1 {

    /* JADX INFO: renamed from: e */
    public static final C16808m1 f54644e = new C16808m1(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f54645c;

    /* JADX INFO: renamed from: d */
    public final transient int f54646d;

    public C16808m1(int i10, Object[] objArr) {
        this.f54645c = objArr;
        this.f54646d = i10;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: d */
    public final Object[] mo20498d() {
        return this.f54645c;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: e */
    public final int mo20499e() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: f */
    public final int mo20500f() {
        return this.f54646d;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16745f1, com.google.android.gms.internal.cast.AbstractC16718c1
    /* JADX INFO: renamed from: g */
    public final int mo20501g(Object[] objArr) {
        Object[] objArr2 = this.f54645c;
        int i10 = this.f54646d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C16667W0.m20463b(i10, this.f54646d);
        Object obj = this.f54645c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f54646d;
    }
}

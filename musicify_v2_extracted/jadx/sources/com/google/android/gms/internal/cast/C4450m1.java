package com.google.android.gms.internal.cast;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4450m1 extends AbstractC4394f1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4450m1 f53205e = new C4450m1(0, new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f53206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53207d;

    public C4450m1(int i10, Object[] objArr) {
        this.f53206c = objArr;
        this.f53207d = i10;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final Object[] d() {
        return this.f53206c;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int e() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int f() {
        return this.f53207d;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4394f1, com.google.android.gms.internal.cast.AbstractC4370c1
    public final int g(Object[] objArr) {
        Object[] objArr2 = this.f53206c;
        int i10 = this.f53207d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        W0.b(i10, this.f53207d);
        Object obj = this.f53206c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53207d;
    }
}

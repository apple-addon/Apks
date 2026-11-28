package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17335J extends AbstractC17311D {

    /* JADX INFO: renamed from: e */
    public static final C17335J f55411e = new C17335J(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f55412c;

    /* JADX INFO: renamed from: d */
    public final transient int f55413d;

    public C17335J(int i10, Object[] objArr) {
        this.f55412c = objArr;
        this.f55413d = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17311D, com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: d */
    public final int mo21803d(Object[] objArr) {
        Object[] objArr2 = this.f55412c;
        int i10 = this.f55413d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: e */
    public final int mo21776e() {
        return this.f55413d;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: f */
    public final int mo21777f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C17487r.m22146a(i10, this.f55413d);
        Object obj = this.f55412c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: q */
    public final boolean mo21778q() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: r */
    public final Object[] mo21779r() {
        return this.f55412c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55413d;
    }
}

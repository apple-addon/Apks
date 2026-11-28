package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17351N extends AbstractC17311D {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f55422c;

    /* JADX INFO: renamed from: d */
    public final transient int f55423d;

    /* JADX INFO: renamed from: e */
    public final transient int f55424e;

    public C17351N(Object[] objArr, int i10, int i11) {
        this.f55422c = objArr;
        this.f55423d = i10;
        this.f55424e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C17487r.m22146a(i10, this.f55424e);
        Object obj = this.f55422c[i10 + i10 + this.f55423d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17520z
    /* JADX INFO: renamed from: q */
    public final boolean mo21778q() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f55424e;
    }
}

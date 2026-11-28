package com.google.android.gms.internal.cast;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4482q1 extends AbstractC4394f1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f53250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f53252e;

    public C4482q1(Object[] objArr, int i10, int i11) {
        this.f53250c = objArr;
        this.f53251d = i10;
        this.f53252e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        W0.b(i10, this.f53252e);
        Object obj = this.f53250c[i10 + i10 + this.f53251d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f53252e;
    }
}

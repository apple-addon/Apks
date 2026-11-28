package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4482q1 extends com.google.android.gms.internal.cast.AbstractC4394f1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient java.lang.Object[] f53250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f53252e;

    public C4482q1(java.lang.Object[] r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f53250c = r1
            r0.f53251d = r2
            r0.f53252e = r3
            return
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f53252e
            com.google.android.gms.internal.cast.W0.b(r2, r0)
            int r2 = r2 + r2
            int r0 = r1.f53251d
            int r2 = r2 + r0
            java.lang.Object[] r1 = r1.f53250c
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53252e
            return r0
    }
}

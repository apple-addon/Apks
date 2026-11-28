package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4458n1 extends com.google.android.gms.internal.cast.AbstractC4394f1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.cast.C4466o1 f53213c;

    public C4458n1(com.google.android.gms.internal.cast.C4466o1 r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f53213c = r1
            r0.<init>()
            return
    }

    @Override // java.util.List
    public final /* synthetic */ java.lang.Object get(int r2) {
            r1 = this;
            com.google.android.gms.internal.cast.o1 r1 = r1.f53213c
            int r0 = r1.f53226f
            com.google.android.gms.internal.cast.W0.b(r2, r0)
            int r2 = r2 + r2
            java.lang.Object[] r1 = r1.f53225e
            r0 = r1[r2]
            java.util.Objects.requireNonNull(r0)
            int r2 = r2 + 1
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            java.util.AbstractMap$SimpleImmutableEntry r2 = new java.util.AbstractMap$SimpleImmutableEntry
            r2.<init>(r0, r1)
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            com.google.android.gms.internal.cast.o1 r0 = r0.f53213c
            int r0 = r0.f53226f
            return r0
    }
}

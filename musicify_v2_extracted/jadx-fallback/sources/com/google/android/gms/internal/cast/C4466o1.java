package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4466o1 extends com.google.android.gms.internal.cast.AbstractC4418i1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient com.google.android.gms.internal.cast.AbstractC4410h1 f53224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient java.lang.Object[] f53225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f53226f;

    public C4466o1(com.google.android.gms.internal.cast.AbstractC4410h1 r1, java.lang.Object[] r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f53224d = r1
            r0.f53225e = r2
            r0.f53226f = r3
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 == 0) goto L1f
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r0 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            if (r3 == 0) goto L1f
            com.google.android.gms.internal.cast.h1 r2 = r2.f53224d
            java.lang.Object r2 = r2.get(r0)
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L1f
            r2 = 1
            return r2
        L1f:
            return r1
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int g(java.lang.Object[] r2) {
            r1 = this;
            com.google.android.gms.internal.cast.f1 r0 = r1.f53162b
            if (r0 != 0) goto La
            com.google.android.gms.internal.cast.f1 r0 = r1.s()
            r1.f53162b = r0
        La:
            int r1 = r0.g(r2)
            return r1
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
            r1 = this;
            com.google.android.gms.internal.cast.f1 r0 = r1.f53162b
            if (r0 != 0) goto La
            com.google.android.gms.internal.cast.f1 r0 = r1.s()
            r1.f53162b = r0
        La:
            r1 = 0
            com.google.android.gms.internal.cast.d1 r1 = r0.r(r1)
            return r1
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1
    public final com.google.android.gms.internal.cast.AbstractC4513u1 n() {
            r1 = this;
            com.google.android.gms.internal.cast.f1 r0 = r1.f53162b
            if (r0 != 0) goto La
            com.google.android.gms.internal.cast.f1 r0 = r1.s()
            r1.f53162b = r0
        La:
            r1 = 0
            com.google.android.gms.internal.cast.d1 r1 = r0.r(r1)
            return r1
    }

    public final com.google.android.gms.internal.cast.AbstractC4394f1 s() {
            r1 = this;
            com.google.android.gms.internal.cast.n1 r0 = new com.google.android.gms.internal.cast.n1
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            int r0 = r0.f53226f
            return r0
    }
}

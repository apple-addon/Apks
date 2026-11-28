package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4497s1 extends com.google.android.gms.internal.cast.AbstractC4418i1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.Object[] f53278j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.C4497s1 f53279k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object[] f53280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f53281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient java.lang.Object[] f53282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f53283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f53284h;

    static {
            r0 = 0
            java.lang.Object[] r5 = new java.lang.Object[r0]
            com.google.android.gms.internal.cast.C4497s1.f53278j = r5
            com.google.android.gms.internal.cast.s1 r1 = new com.google.android.gms.internal.cast.s1
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = r5
            r1.<init>(r2, r3, r4, r5, r6)
            com.google.android.gms.internal.cast.C4497s1.f53279k = r1
            return
    }

    public C4497s1(int r1, int r2, int r3, java.lang.Object[] r4, java.lang.Object[] r5) {
            r0 = this;
            r0.<init>()
            r0.f53280d = r4
            r0.f53281e = r1
            r0.f53282f = r5
            r0.f53283g = r2
            r0.f53284h = r3
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L24
            java.lang.Object[] r1 = r4.f53282f
            int r2 = r1.length
            if (r2 != 0) goto L9
            goto L24
        L9:
            int r2 = r5.hashCode()
            int r2 = com.google.android.gms.internal.cast.D2.a(r2)
        L11:
            int r3 = r4.f53283g
            r2 = r2 & r3
            r3 = r1[r2]
            if (r3 != 0) goto L19
            return r0
        L19:
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L21
            r4 = 1
            return r4
        L21:
            int r2 = r2 + 1
            goto L11
        L24:
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final java.lang.Object[] d() {
            r0 = this;
            java.lang.Object[] r0 = r0.f53280d
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int e() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int f() {
            r0 = this;
            int r0 = r0.f53284h
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int g(java.lang.Object[] r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.f53280d
            r1 = 0
            int r2 = r2.f53284h
            java.lang.System.arraycopy(r0, r1, r3, r1, r2)
            return r2
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4418i1, java.util.Collection, java.util.Set
    public final int hashCode() {
            r0 = this;
            int r0 = r0.f53281e
            return r0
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
            java.lang.Object[] r0 = r1.f53280d
            int r1 = r1.f53284h
            com.google.android.gms.internal.cast.m1 r1 = com.google.android.gms.internal.cast.AbstractC4394f1.q(r1, r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            int r0 = r0.f53284h
            return r0
    }
}

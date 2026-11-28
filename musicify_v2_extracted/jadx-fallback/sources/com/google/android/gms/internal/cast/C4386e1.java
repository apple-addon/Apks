package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4386e1 extends com.google.android.gms.internal.cast.AbstractC4394f1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f53117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.cast.AbstractC4394f1 f53119e;

    public C4386e1(com.google.android.gms.internal.cast.AbstractC4394f1 r1, int r2, int r3) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f53119e = r1
            r0.<init>()
            r0.f53117c = r2
            r0.f53118d = r3
            return
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final java.lang.Object[] d() {
            r0 = this;
            com.google.android.gms.internal.cast.f1 r0 = r0.f53119e
            java.lang.Object[] r0 = r0.d()
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int e() {
            r1 = this;
            com.google.android.gms.internal.cast.f1 r0 = r1.f53119e
            int r0 = r0.e()
            int r1 = r1.f53117c
            int r0 = r0 + r1
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final int f() {
            r2 = this;
            com.google.android.gms.internal.cast.f1 r0 = r2.f53119e
            int r0 = r0.e()
            int r1 = r2.f53117c
            int r0 = r0 + r1
            int r2 = r2.f53118d
            int r0 = r0 + r2
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f53118d
            com.google.android.gms.internal.cast.W0.b(r2, r0)
            int r0 = r1.f53117c
            int r2 = r2 + r0
            com.google.android.gms.internal.cast.f1 r1 = r1.f53119e
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4394f1
    public final com.google.android.gms.internal.cast.AbstractC4394f1 n(int r2, int r3) {
            r1 = this;
            int r0 = r1.f53118d
            com.google.android.gms.internal.cast.W0.d(r2, r3, r0)
            int r0 = r1.f53117c
            int r2 = r2 + r0
            int r3 = r3 + r0
            com.google.android.gms.internal.cast.f1 r1 = r1.f53119e
            com.google.android.gms.internal.cast.f1 r1 = r1.n(r2, r3)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53118d
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4394f1, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
            r0 = this;
            com.google.android.gms.internal.cast.f1 r0 = r0.n(r1, r2)
            return r0
    }
}

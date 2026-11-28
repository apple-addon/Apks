package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4450m1 extends com.google.android.gms.internal.cast.AbstractC4394f1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.C4450m1 f53205e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient java.lang.Object[] f53206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53207d;

    static {
            com.google.android.gms.internal.cast.m1 r0 = new com.google.android.gms.internal.cast.m1
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.<init>(r1, r2)
            com.google.android.gms.internal.cast.C4450m1.f53205e = r0
            return
    }

    public C4450m1(int r1, java.lang.Object[] r2) {
            r0 = this;
            r0.<init>()
            r0.f53206c = r2
            r0.f53207d = r1
            return
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4370c1
    public final java.lang.Object[] d() {
            r0 = this;
            java.lang.Object[] r0 = r0.f53206c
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
            int r0 = r0.f53207d
            return r0
    }

    @Override // com.google.android.gms.internal.cast.AbstractC4394f1, com.google.android.gms.internal.cast.AbstractC4370c1
    public final int g(java.lang.Object[] r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.f53206c
            r1 = 0
            int r2 = r2.f53207d
            java.lang.System.arraycopy(r0, r1, r3, r1, r2)
            return r2
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f53207d
            com.google.android.gms.internal.cast.W0.b(r2, r0)
            java.lang.Object[] r1 = r1.f53206c
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53207d
            return r0
    }
}

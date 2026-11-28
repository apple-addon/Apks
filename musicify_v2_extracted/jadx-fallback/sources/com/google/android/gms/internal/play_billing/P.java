package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends com.google.android.gms.internal.play_billing.H {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.Object[] f54001j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.P f54002k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object[] f54003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f54004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient java.lang.Object[] f54005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f54006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f54007h;

    static {
            r0 = 0
            java.lang.Object[] r5 = new java.lang.Object[r0]
            com.google.android.gms.internal.play_billing.P.f54001j = r5
            com.google.android.gms.internal.play_billing.P r1 = new com.google.android.gms.internal.play_billing.P
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = r5
            r1.<init>(r2, r3, r4, r5, r6)
            com.google.android.gms.internal.play_billing.P.f54002k = r1
            return
    }

    public P(int r1, int r2, int r3, java.lang.Object[] r4, java.lang.Object[] r5) {
            r0 = this;
            r0.<init>()
            r0.f54003d = r4
            r0.f54004e = r1
            r0.f54005f = r5
            r0.f54006g = r2
            r0.f54007h = r3
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L23
            java.lang.Object[] r1 = r4.f54005f
            int r2 = r1.length
            if (r2 == 0) goto L23
            int r2 = r5.hashCode()
            int r2 = D1.c.y(r2)
        L10:
            int r3 = r4.f54006g
            r2 = r2 & r3
            r3 = r1[r2]
            if (r3 != 0) goto L18
            return r0
        L18:
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L20
            r4 = 1
            return r4
        L20:
            int r2 = r2 + 1
            goto L10
        L23:
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(java.lang.Object[] r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.f54003d
            r1 = 0
            int r2 = r2.f54007h
            java.lang.System.arraycopy(r0, r1, r3, r1, r2)
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int e() {
            r0 = this;
            int r0 = r0.f54007h
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.H, java.util.Collection, java.util.Set
    public final int hashCode() {
            r0 = this;
            int r0 = r0.f54004e
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ java.util.Iterator iterator() {
            r1 = this;
            com.google.android.gms.internal.play_billing.D r1 = r1.g()
            r0 = 0
            com.google.android.gms.internal.play_billing.A r1 = r1.A(r0)
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final com.google.android.gms.internal.play_billing.S n() {
            r1 = this;
            com.google.android.gms.internal.play_billing.D r1 = r1.g()
            r0 = 0
            com.google.android.gms.internal.play_billing.A r1 = r1.A(r0)
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final java.lang.Object[] r() {
            r0 = this;
            java.lang.Object[] r0 = r0.f54003d
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            int r0 = r0.f54007h
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.H
    public final com.google.android.gms.internal.play_billing.D u() {
            r1 = this;
            java.lang.Object[] r0 = r1.f54003d
            int r1 = r1.f54007h
            com.google.android.gms.internal.play_billing.J r1 = com.google.android.gms.internal.play_billing.D.u(r1, r0)
            return r1
    }
}

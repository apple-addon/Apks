package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends com.google.android.gms.internal.play_billing.D {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.J f53966e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient java.lang.Object[] f53967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53968d;

    static {
            com.google.android.gms.internal.play_billing.J r0 = new com.google.android.gms.internal.play_billing.J
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.<init>(r1, r2)
            com.google.android.gms.internal.play_billing.J.f53966e = r0
            return
    }

    public J(int r1, java.lang.Object[] r2) {
            r0 = this;
            r0.<init>()
            r0.f53967c = r2
            r0.f53968d = r1
            return
    }

    @Override // com.google.android.gms.internal.play_billing.D, com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(java.lang.Object[] r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.f53967c
            r1 = 0
            int r2 = r2.f53968d
            java.lang.System.arraycopy(r0, r1, r3, r1, r2)
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int e() {
            r0 = this;
            int r0 = r0.f53968d
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f53968d
            com.google.android.gms.internal.play_billing.r.a(r2, r0)
            java.lang.Object[] r1 = r1.f53967c
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final boolean q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final java.lang.Object[] r() {
            r0 = this;
            java.lang.Object[] r0 = r0.f53967c
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53968d
            return r0
    }
}

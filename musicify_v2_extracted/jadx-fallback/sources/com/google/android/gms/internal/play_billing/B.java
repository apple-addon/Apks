package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends com.google.android.gms.internal.play_billing.D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f53939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f53940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.play_billing.D f53941e;

    public B(com.google.android.gms.internal.play_billing.D r1, int r2, int r3) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f53941e = r1
            r0.<init>()
            r0.f53939c = r2
            r0.f53940d = r3
            return
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int e() {
            r2 = this;
            com.google.android.gms.internal.play_billing.D r0 = r2.f53941e
            int r0 = r0.f()
            int r1 = r2.f53939c
            int r0 = r0 + r1
            int r2 = r2.f53940d
            int r0 = r0 + r2
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int f() {
            r1 = this;
            com.google.android.gms.internal.play_billing.D r0 = r1.f53941e
            int r0 = r0.f()
            int r1 = r1.f53939c
            int r0 = r0 + r1
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f53940d
            com.google.android.gms.internal.play_billing.r.a(r2, r0)
            int r0 = r1.f53939c
            int r2 = r2 + r0
            com.google.android.gms.internal.play_billing.D r1 = r1.f53941e
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final boolean q() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final java.lang.Object[] r() {
            r0 = this;
            com.google.android.gms.internal.play_billing.D r0 = r0.f53941e
            java.lang.Object[] r0 = r0.r()
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.D
    public final com.google.android.gms.internal.play_billing.D s(int r2, int r3) {
            r1 = this;
            int r0 = r1.f53940d
            com.google.android.gms.internal.play_billing.r.c(r2, r3, r0)
            int r0 = r1.f53939c
            int r2 = r2 + r0
            int r3 = r3 + r0
            com.google.android.gms.internal.play_billing.D r1 = r1.f53941e
            com.google.android.gms.internal.play_billing.D r1 = r1.s(r2, r3)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f53940d
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.D, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
            r0 = this;
            com.google.android.gms.internal.play_billing.D r0 = r0.s(r1, r2)
            return r0
    }
}

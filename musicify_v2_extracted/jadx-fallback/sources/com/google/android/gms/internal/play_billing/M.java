package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M extends com.google.android.gms.internal.play_billing.H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient com.google.android.gms.internal.play_billing.O f53974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient com.google.android.gms.internal.play_billing.N f53975e;

    public M(com.google.android.gms.internal.play_billing.O r1, com.google.android.gms.internal.play_billing.N r2) {
            r0 = this;
            r0.<init>()
            r0.f53974d = r1
            r0.f53975e = r2
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.O r0 = r0.f53974d
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(java.lang.Object[] r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.N r0 = r0.f53975e
            int r0 = r0.d(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z
    public final com.google.android.gms.internal.play_billing.D g() {
            r0 = this;
            com.google.android.gms.internal.play_billing.N r0 = r0.f53975e
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ java.util.Iterator iterator() {
            r1 = this;
            com.google.android.gms.internal.play_billing.N r1 = r1.f53975e
            r0 = 0
            com.google.android.gms.internal.play_billing.A r1 = r1.A(r0)
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final com.google.android.gms.internal.play_billing.S n() {
            r1 = this;
            com.google.android.gms.internal.play_billing.N r1 = r1.f53975e
            r0 = 0
            com.google.android.gms.internal.play_billing.A r1 = r1.A(r0)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            com.google.android.gms.internal.play_billing.O r0 = r0.f53974d
            int r0 = r0.f53989f
            return r0
    }
}

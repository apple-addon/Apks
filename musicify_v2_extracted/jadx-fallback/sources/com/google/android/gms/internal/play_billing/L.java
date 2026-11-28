package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends com.google.android.gms.internal.play_billing.H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient com.google.android.gms.internal.play_billing.G f53970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient java.lang.Object[] f53971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f53972f;

    public L(com.google.android.gms.internal.play_billing.G r1, java.lang.Object[] r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f53970d = r1
            r0.f53971e = r2
            r0.f53972f = r3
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
            com.google.android.gms.internal.play_billing.G r2 = r2.f53970d
            java.lang.Object r2 = r2.get(r0)
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L1f
            r2 = 1
            return r2
        L1f:
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(java.lang.Object[] r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.D r0 = r0.g()
            int r0 = r0.d(r1)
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            int r0 = r0.f53972f
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.H
    public final com.google.android.gms.internal.play_billing.D u() {
            r1 = this;
            com.google.android.gms.internal.play_billing.K r0 = new com.google.android.gms.internal.play_billing.K
            r0.<init>(r1)
            return r0
    }
}

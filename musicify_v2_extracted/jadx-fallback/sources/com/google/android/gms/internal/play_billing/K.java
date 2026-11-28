package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends com.google.android.gms.internal.play_billing.D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.play_billing.L f53969c;

    public K(com.google.android.gms.internal.play_billing.L r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f53969c = r1
            r0.<init>()
            return
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object get(int r2) {
            r1 = this;
            com.google.android.gms.internal.play_billing.L r1 = r1.f53969c
            int r0 = r1.f53972f
            com.google.android.gms.internal.play_billing.r.a(r2, r0)
            int r2 = r2 + r2
            java.lang.Object[] r1 = r1.f53971e
            r0 = r1[r2]
            java.util.Objects.requireNonNull(r0)
            int r2 = r2 + 1
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            java.util.AbstractMap$SimpleImmutableEntry r2 = new java.util.AbstractMap$SimpleImmutableEntry
            r2.<init>(r0, r1)
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final boolean q() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            com.google.android.gms.internal.play_billing.L r0 = r0.f53969c
            int r0 = r0.f53972f
            return r0
    }
}

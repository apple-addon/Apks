package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q extends com.google.android.gms.internal.play_billing.H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object f54014d;

    public Q(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f54014d = r1
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f54014d
            boolean r0 = r0.equals(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final int d(java.lang.Object[] r2) {
            r1 = this;
            r0 = 0
            java.lang.Object r1 = r1.f54014d
            r2[r0] = r1
            r1 = 1
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z
    public final com.google.android.gms.internal.play_billing.D g() {
            r3 = this;
            r0 = 1
            java.lang.Object r3 = r3.f54014d
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r1 = 0
        L8:
            if (r1 >= r0) goto L1e
            com.google.android.gms.internal.play_billing.A r2 = com.google.android.gms.internal.play_billing.D.f53943b
            r2 = r3[r1]
            if (r2 == 0) goto L12
            int r1 = r1 + r0
            goto L8
        L12:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r0 = "at index "
            java.lang.String r0 = F9.c.a(r1, r0)
            r3.<init>(r0)
            throw r3
        L1e:
            com.google.android.gms.internal.play_billing.J r3 = com.google.android.gms.internal.play_billing.D.u(r0, r3)
            return r3
    }

    @Override // com.google.android.gms.internal.play_billing.H, java.util.Collection, java.util.Set
    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.f54014d
            int r0 = r0.hashCode()
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.H, com.google.android.gms.internal.play_billing.AbstractC4839z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ java.util.Iterator iterator() {
            r1 = this;
            com.google.android.gms.internal.play_billing.I r0 = new com.google.android.gms.internal.play_billing.I
            java.lang.Object r1 = r1.f54014d
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public final com.google.android.gms.internal.play_billing.S n() {
            r1 = this;
            com.google.android.gms.internal.play_billing.I r0 = new com.google.android.gms.internal.play_billing.I
            java.lang.Object r1 = r1.f54014d
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r2 = this;
            java.lang.Object r2 = r2.f54014d
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "["
            java.lang.String r1 = "]"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}

package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y1 extends java.util.AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.play_billing.Z1 f54060a;

    public /* synthetic */ Y1(com.google.android.gms.internal.play_billing.Z1 r1) {
            r0 = this;
            r0.f54060a = r1
            r0.<init>()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ /* synthetic */ boolean add(java.lang.Object r2) {
            r1 = this;
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto L19
            java.lang.Object r0 = r2.getKey()
            com.google.android.gms.internal.play_billing.g1 r0 = (com.google.android.gms.internal.play_billing.InterfaceC4766g1) r0
            java.lang.Object r2 = r2.getValue()
            com.google.android.gms.internal.play_billing.Z1 r1 = r1.f54060a
            r1.c(r0, r2)
            r1 = 1
            return r1
        L19:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r0 = this;
            com.google.android.gms.internal.play_billing.Z1 r0 = r0.f54060a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r0 = r3.getKey()
            com.google.android.gms.internal.play_billing.Z1 r2 = r2.f54060a
            java.lang.Object r2 = r2.get(r0)
            java.lang.Object r3 = r3.getValue()
            r0 = 1
            if (r2 == r3) goto L1e
            r1 = 0
            if (r2 == 0) goto L1d
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L1d
            return r0
        L1d:
            return r1
        L1e:
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
            r1 = this;
            com.google.android.gms.internal.play_billing.X1 r0 = new com.google.android.gms.internal.play_billing.X1
            com.google.android.gms.internal.play_billing.Z1 r1 = r1.f54060a
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L13
            com.google.android.gms.internal.play_billing.Z1 r1 = r1.f54060a
            java.lang.Object r2 = r2.getKey()
            r1.remove(r2)
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            com.google.android.gms.internal.play_billing.Z1 r0 = r0.f54060a
            int r0 = r0.size()
            return r0
    }
}

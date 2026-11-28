package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4634k4 extends java.util.AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C4606g4 f53804a;

    public C4634k4(com.google.android.gms.internal.measurement.C4606g4 r1) {
            r0 = this;
            r0.f53804a = r1
            r0.<init>()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* synthetic */ boolean add(java.lang.Object r2) {
            r1 = this;
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto L19
            java.lang.Object r0 = r2.getKey()
            java.lang.Comparable r0 = (java.lang.Comparable) r0
            java.lang.Object r2 = r2.getValue()
            com.google.android.gms.internal.measurement.g4 r1 = r1.f53804a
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
            com.google.android.gms.internal.measurement.g4 r0 = r0.f53804a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getKey()
            com.google.android.gms.internal.measurement.g4 r1 = r1.f53804a
            java.lang.Object r1 = r1.get(r0)
            java.lang.Object r2 = r2.getValue()
            if (r1 == r2) goto L1d
            if (r1 == 0) goto L1b
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L1b
            goto L1d
        L1b:
            r1 = 0
            return r1
        L1d:
            r1 = 1
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator iterator() {
            r1 = this;
            com.google.android.gms.internal.measurement.l4 r0 = new com.google.android.gms.internal.measurement.l4
            com.google.android.gms.internal.measurement.g4 r1 = r1.f53804a
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L13
            com.google.android.gms.internal.measurement.g4 r1 = r1.f53804a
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
            com.google.android.gms.internal.measurement.g4 r0 = r0.f53804a
            int r0 = r0.size()
            return r0
    }
}

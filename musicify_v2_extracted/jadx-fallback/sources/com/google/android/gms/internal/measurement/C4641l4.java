package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4641l4 implements java.util.Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Iterator f53810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.C4606g4 f53811d;

    public C4641l4(com.google.android.gms.internal.measurement.C4606g4 r1) {
            r0 = this;
            r0.<init>()
            r0.f53811d = r1
            r1 = -1
            r0.f53808a = r1
            return
    }

    public final java.util.Iterator a() {
            r1 = this;
            java.util.Iterator r0 = r1.f53810c
            if (r0 != 0) goto L12
            com.google.android.gms.internal.measurement.g4 r0 = r1.f53811d
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r0.f53758c
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            r1.f53810c = r0
        L12:
            java.util.Iterator r1 = r1.f53810c
            return r1
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r4 = this;
            int r0 = r4.f53808a
            r1 = 1
            int r0 = r0 + r1
            com.google.android.gms.internal.measurement.g4 r2 = r4.f53811d
            int r3 = r2.f53757b
            if (r0 < r3) goto L1f
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r2.f53758c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1d
            java.util.Iterator r4 = r4.a()
            boolean r4 = r4.hasNext()
            if (r4 == 0) goto L1d
            goto L1f
        L1d:
            r4 = 0
            return r4
        L1f:
            return r1
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
            r3 = this;
            r0 = 1
            r3.f53809b = r0
            int r1 = r3.f53808a
            int r1 = r1 + r0
            r3.f53808a = r1
            com.google.android.gms.internal.measurement.g4 r0 = r3.f53811d
            int r2 = r0.f53757b
            if (r1 >= r2) goto L15
            java.lang.Object[] r3 = r0.f53756a
            r3 = r3[r1]
            com.google.android.gms.internal.measurement.j4 r3 = (com.google.android.gms.internal.measurement.C4627j4) r3
            return r3
        L15:
            java.util.Iterator r3 = r3.a()
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            return r3
    }

    @Override // java.util.Iterator
    public final void remove() {
            r3 = this;
            boolean r0 = r3.f53809b
            if (r0 == 0) goto L24
            r0 = 0
            r3.f53809b = r0
            int r0 = com.google.android.gms.internal.measurement.C4606g4.f53755g
            com.google.android.gms.internal.measurement.g4 r0 = r3.f53811d
            r0.j()
            int r1 = r3.f53808a
            int r2 = r0.f53757b
            if (r1 >= r2) goto L1c
            int r2 = r1 + (-1)
            r3.f53808a = r2
            r0.d(r1)
            return
        L1c:
            java.util.Iterator r3 = r3.a()
            r3.remove()
            return
        L24:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "remove() was called before next()"
            r3.<init>(r0)
            throw r3
    }
}

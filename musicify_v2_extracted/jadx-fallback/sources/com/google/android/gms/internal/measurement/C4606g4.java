package com.google.android.gms.internal.measurement;

import java.lang.Comparable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4606g4<K extends java.lang.Comparable<K>, V> extends java.util.AbstractMap<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f53755g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object[] f53756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Map<K, V> f53758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f53759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile com.google.android.gms.internal.measurement.C4634k4 f53760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.Map<K, V> f53761f;

    public C4606g4() {
            r1 = this;
            r1.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.f53758c = r0
            r1.f53761f = r0
            return
    }

    public final int a(K r5) {
            r4 = this;
            int r0 = r4.f53757b
            int r1 = r0 + (-1)
            if (r1 < 0) goto L1b
            java.lang.Object[] r2 = r4.f53756a
            r2 = r2[r1]
            com.google.android.gms.internal.measurement.j4 r2 = (com.google.android.gms.internal.measurement.C4627j4) r2
            java.lang.Comparable r2 = r2.f53789a
            int r2 = r5.compareTo(r2)
            if (r2 <= 0) goto L18
            int r0 = r0 + 1
        L16:
            int r4 = -r0
            return r4
        L18:
            if (r2 != 0) goto L1b
            return r1
        L1b:
            r0 = 0
        L1c:
            if (r0 > r1) goto L39
            int r2 = r0 + r1
            int r2 = r2 / 2
            java.lang.Object[] r3 = r4.f53756a
            r3 = r3[r2]
            com.google.android.gms.internal.measurement.j4 r3 = (com.google.android.gms.internal.measurement.C4627j4) r3
            java.lang.Comparable r3 = r3.f53789a
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L33
            int r1 = r2 + (-1)
            goto L1c
        L33:
            if (r3 <= 0) goto L38
            int r0 = r2 + 1
            goto L1c
        L38:
            return r2
        L39:
            int r0 = r0 + 1
            goto L16
    }

    public final com.google.android.gms.internal.measurement.C4627j4 b(int r2) {
            r1 = this;
            int r0 = r1.f53757b
            if (r2 >= r0) goto Lb
            java.lang.Object[] r1 = r1.f53756a
            r1 = r1[r2]
            com.google.android.gms.internal.measurement.j4 r1 = (com.google.android.gms.internal.measurement.C4627j4) r1
            return r1
        Lb:
            java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException
            r1.<init>(r2)
            throw r1
    }

    public final V c(K r5, V r6) {
            r4 = this;
            r4.j()
            int r0 = r4.a(r5)
            if (r0 < 0) goto L14
            java.lang.Object[] r4 = r4.f53756a
            r4 = r4[r0]
            com.google.android.gms.internal.measurement.j4 r4 = (com.google.android.gms.internal.measurement.C4627j4) r4
            java.lang.Object r4 = r4.setValue(r6)
            return r4
        L14:
            r4.j()
            java.lang.Object[] r1 = r4.f53756a
            r2 = 16
            if (r1 != 0) goto L21
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r4.f53756a = r1
        L21:
            int r0 = r0 + 1
            int r0 = -r0
            if (r0 < r2) goto L2f
            java.util.SortedMap r4 = r4.i()
            java.lang.Object r4 = r4.put(r5, r6)
            return r4
        L2f:
            int r1 = r4.f53757b
            if (r1 != r2) goto L4a
            java.lang.Object[] r2 = r4.f53756a
            r3 = 15
            r2 = r2[r3]
            com.google.android.gms.internal.measurement.j4 r2 = (com.google.android.gms.internal.measurement.C4627j4) r2
            int r1 = r1 + (-1)
            r4.f53757b = r1
            java.util.SortedMap r1 = r4.i()
            java.lang.Comparable r3 = r2.f53789a
            java.lang.Object r2 = r2.f53790b
            r1.put(r3, r2)
        L4a:
            java.lang.Object[] r1 = r4.f53756a
            int r2 = r0 + 1
            int r3 = r1.length
            int r3 = r3 - r0
            int r3 = r3 + (-1)
            java.lang.System.arraycopy(r1, r0, r1, r2, r3)
            java.lang.Object[] r1 = r4.f53756a
            com.google.android.gms.internal.measurement.j4 r2 = new com.google.android.gms.internal.measurement.j4
            r2.<init>(r4, r5, r6)
            r1[r0] = r2
            int r5 = r4.f53757b
            int r5 = r5 + 1
            r4.f53757b = r5
            r4 = 0
            return r4
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r1 = this;
            r1.j()
            int r0 = r1.f53757b
            if (r0 == 0) goto Ld
            r0 = 0
            r1.f53756a = r0
            r0 = 0
            r1.f53757b = r0
        Ld:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f53758c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1a
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f53758c
            r1.clear()
        L1a:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object r2) {
            r1 = this;
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.a(r2)
            if (r0 >= 0) goto L13
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f53758c
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final V d(int r7) {
            r6 = this;
            r6.j()
            java.lang.Object[] r0 = r6.f53756a
            r1 = r0[r7]
            com.google.android.gms.internal.measurement.j4 r1 = (com.google.android.gms.internal.measurement.C4627j4) r1
            java.lang.Object r1 = r1.f53790b
            int r2 = r7 + 1
            int r3 = r6.f53757b
            int r3 = r3 - r7
            int r3 = r3 + (-1)
            java.lang.System.arraycopy(r0, r2, r0, r7, r3)
            int r7 = r6.f53757b
            int r7 = r7 + (-1)
            r6.f53757b = r7
            java.util.Map<K extends java.lang.Comparable<K>, V> r7 = r6.f53758c
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L53
            java.util.SortedMap r7 = r6.i()
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
            java.lang.Object[] r0 = r6.f53756a
            int r2 = r6.f53757b
            com.google.android.gms.internal.measurement.j4 r3 = new com.google.android.gms.internal.measurement.j4
            java.lang.Object r4 = r7.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            java.lang.Object r4 = r4.getValue()
            r3.<init>(r6, r5, r4)
            r0[r2] = r3
            int r0 = r6.f53757b
            int r0 = r0 + 1
            r6.f53757b = r0
            r7.remove()
        L53:
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r1 = this;
            com.google.android.gms.internal.measurement.k4 r0 = r1.f53760e
            if (r0 != 0) goto Lb
            com.google.android.gms.internal.measurement.k4 r0 = new com.google.android.gms.internal.measurement.k4
            r0.<init>(r1)
            r1.f53760e = r0
        Lb:
            com.google.android.gms.internal.measurement.k4 r1 = r1.f53760e
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L3
            goto L4d
        L3:
            boolean r0 = r7 instanceof com.google.android.gms.internal.measurement.C4606g4
            if (r0 != 0) goto Lc
            boolean r6 = super.equals(r7)
            return r6
        Lc:
            com.google.android.gms.internal.measurement.g4 r7 = (com.google.android.gms.internal.measurement.C4606g4) r7
            int r0 = r6.size()
            int r1 = r7.size()
            r2 = 0
            if (r0 == r1) goto L1a
            goto L3e
        L1a:
            int r1 = r6.f53757b
            int r3 = r7.f53757b
            if (r1 == r3) goto L2d
            java.util.Set r6 = r6.entrySet()
            java.util.Set r7 = r7.entrySet()
            boolean r6 = r6.equals(r7)
            return r6
        L2d:
            r3 = r2
        L2e:
            if (r3 >= r1) goto L42
            com.google.android.gms.internal.measurement.j4 r4 = r6.b(r3)
            com.google.android.gms.internal.measurement.j4 r5 = r7.b(r3)
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3f
        L3e:
            return r2
        L3f:
            int r3 = r3 + 1
            goto L2e
        L42:
            if (r1 == r0) goto L4d
            java.util.Map<K extends java.lang.Comparable<K>, V> r6 = r6.f53758c
            java.util.Map<K extends java.lang.Comparable<K>, V> r7 = r7.f53758c
            boolean r6 = r6.equals(r7)
            return r6
        L4d:
            r6 = 1
            return r6
    }

    public final java.util.Set f() {
            r1 = this;
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f53758c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld
            java.util.Set r1 = java.util.Collections.EMPTY_SET
            java.util.Set r1 = (java.util.Set) r1
            return r1
        Ld:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f53758c
            java.util.Set r1 = r1.entrySet()
            java.util.Set r1 = (java.util.Set) r1
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(java.lang.Object r2) {
            r1 = this;
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.a(r2)
            if (r0 < 0) goto L11
            java.lang.Object[] r1 = r1.f53756a
            r1 = r1[r0]
            com.google.android.gms.internal.measurement.j4 r1 = (com.google.android.gms.internal.measurement.C4627j4) r1
            java.lang.Object r1 = r1.f53790b
            return r1
        L11:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f53758c
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    public void h() {
            r1 = this;
            boolean r0 = r1.f53759d
            if (r0 != 0) goto L2d
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f53758c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            goto L15
        Lf:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f53758c
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
        L15:
            r1.f53758c = r0
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f53761f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L22
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            goto L28
        L22:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f53761f
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
        L28:
            r1.f53761f = r0
            r0 = 1
            r1.f53759d = r0
        L2d:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
            r4 = this;
            int r0 = r4.f53757b
            r1 = 0
            r2 = r1
        L4:
            if (r1 >= r0) goto L12
            java.lang.Object[] r3 = r4.f53756a
            r3 = r3[r1]
            int r3 = r3.hashCode()
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L4
        L12:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r4.f53758c
            int r0 = r0.size()
            if (r0 <= 0) goto L22
            java.util.Map<K extends java.lang.Comparable<K>, V> r4 = r4.f53758c
            int r4 = r4.hashCode()
            int r4 = r4 + r2
            return r4
        L22:
            return r2
    }

    public final java.util.SortedMap<K, V> i() {
            r1 = this;
            r1.j()
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f53758c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f53758c
            boolean r0 = r0 instanceof java.util.TreeMap
            if (r0 != 0) goto L1e
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f53758c = r0
            java.util.NavigableMap r0 = r0.descendingMap()
            r1.f53761f = r0
        L1e:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f53758c
            java.util.SortedMap r1 = (java.util.SortedMap) r1
            return r1
    }

    public final void j() {
            r0 = this;
            boolean r0 = r0.f53759d
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            java.lang.Object r0 = r0.c(r1, r2)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(java.lang.Object r2) {
            r1 = this;
            r1.j()
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.a(r2)
            if (r0 < 0) goto L10
            java.lang.Object r1 = r1.d(r0)
            return r1
        L10:
            java.util.Map<K extends java.lang.Comparable<K>, V> r0 = r1.f53758c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a
            r1 = 0
            return r1
        L1a:
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f53758c
            java.lang.Object r1 = r1.remove(r2)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
            r1 = this;
            int r0 = r1.f53757b
            java.util.Map<K extends java.lang.Comparable<K>, V> r1 = r1.f53758c
            int r1 = r1.size()
            int r1 = r1 + r0
            return r1
    }
}

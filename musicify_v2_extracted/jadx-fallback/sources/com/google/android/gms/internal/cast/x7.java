package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class x7 extends java.util.AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object[] f53368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Map f53370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f53371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile com.google.android.gms.internal.cast.w7 f53372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.Map f53373f;

    public x7() {
            r1 = this;
            r1.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.f53370c = r0
            r1.f53373f = r0
            return
    }

    public void a() {
            r1 = this;
            boolean r0 = r1.f53371d
            if (r0 != 0) goto L2d
            java.util.Map r0 = r1.f53370c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            goto L15
        Lf:
            java.util.Map r0 = r1.f53370c
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
        L15:
            r1.f53370c = r0
            java.util.Map r0 = r1.f53373f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L22
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            goto L28
        L22:
            java.util.Map r0 = r1.f53373f
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
        L28:
            r1.f53373f = r0
            r0 = 1
            r1.f53371d = r0
        L2d:
            return
    }

    public final com.google.android.gms.internal.cast.u7 b(int r2) {
            r1 = this;
            int r0 = r1.f53369b
            if (r2 >= r0) goto Lb
            java.lang.Object[] r1 = r1.f53368a
            r1 = r1[r2]
            com.google.android.gms.internal.cast.u7 r1 = (com.google.android.gms.internal.cast.u7) r1
            return r1
        Lb:
            java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException
            r1.<init>(r2)
            throw r1
    }

    public final java.util.Set c() {
            r1 = this;
            java.util.Map r0 = r1.f53370c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld
            java.util.Set r1 = java.util.Collections.EMPTY_SET
        La:
            java.util.Set r1 = (java.util.Set) r1
            return r1
        Ld:
            java.util.Map r1 = r1.f53370c
            java.util.Set r1 = r1.entrySet()
            goto La
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r1 = this;
            r1.i()
            int r0 = r1.f53369b
            if (r0 == 0) goto Ld
            r0 = 0
            r1.f53368a = r0
            r0 = 0
            r1.f53369b = r0
        Ld:
            java.util.Map r0 = r1.f53370c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1a
            java.util.Map r1 = r1.f53370c
            r1.clear()
        L1a:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(java.lang.Object r2) {
            r1 = this;
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.h(r2)
            if (r0 >= 0) goto L13
            java.util.Map r1 = r1.f53370c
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

    public final java.lang.Object d(java.lang.Comparable r5, java.lang.Object r6) {
            r4 = this;
            r4.i()
            int r0 = r4.h(r5)
            if (r0 < 0) goto L14
            java.lang.Object[] r4 = r4.f53368a
            r4 = r4[r0]
            com.google.android.gms.internal.cast.u7 r4 = (com.google.android.gms.internal.cast.u7) r4
            java.lang.Object r4 = r4.setValue(r6)
            return r4
        L14:
            r4.i()
            java.lang.Object[] r1 = r4.f53368a
            r2 = 16
            if (r1 != 0) goto L21
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r4.f53368a = r1
        L21:
            int r0 = r0 + 1
            int r0 = -r0
            if (r0 < r2) goto L2f
            java.util.SortedMap r4 = r4.j()
            java.lang.Object r4 = r4.put(r5, r6)
            return r4
        L2f:
            int r1 = r4.f53369b
            if (r1 != r2) goto L48
            java.lang.Object[] r1 = r4.f53368a
            r2 = 15
            r1 = r1[r2]
            com.google.android.gms.internal.cast.u7 r1 = (com.google.android.gms.internal.cast.u7) r1
            r4.f53369b = r2
            java.util.SortedMap r2 = r4.j()
            java.lang.Comparable r3 = r1.f53328a
            java.lang.Object r1 = r1.f53329b
            r2.put(r3, r1)
        L48:
            java.lang.Object[] r1 = r4.f53368a
            int r2 = r0 + 1
            int r3 = r1.length
            int r3 = 15 - r0
            java.lang.System.arraycopy(r1, r0, r1, r2, r3)
            java.lang.Object[] r1 = r4.f53368a
            com.google.android.gms.internal.cast.u7 r2 = new com.google.android.gms.internal.cast.u7
            r2.<init>(r4, r5, r6)
            r1[r0] = r2
            int r5 = r4.f53369b
            int r5 = r5 + 1
            r4.f53369b = r5
            r4 = 0
            return r4
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set entrySet() {
            r1 = this;
            com.google.android.gms.internal.cast.w7 r0 = r1.f53372e
            if (r0 != 0) goto Lb
            com.google.android.gms.internal.cast.w7 r0 = new com.google.android.gms.internal.cast.w7
            r0.<init>(r1)
            r1.f53372e = r0
        Lb:
            com.google.android.gms.internal.cast.w7 r1 = r1.f53372e
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L3
            goto L3f
        L3:
            boolean r0 = r7 instanceof com.google.android.gms.internal.cast.x7
            if (r0 != 0) goto Lc
            boolean r6 = super.equals(r7)
            return r6
        Lc:
            com.google.android.gms.internal.cast.x7 r7 = (com.google.android.gms.internal.cast.x7) r7
            int r0 = r6.size()
            int r1 = r7.size()
            r2 = 0
            if (r0 != r1) goto L4e
            int r1 = r6.f53369b
            int r3 = r7.f53369b
            if (r1 != r3) goto L41
            r3 = r2
        L20:
            if (r3 >= r1) goto L34
            com.google.android.gms.internal.cast.u7 r4 = r6.b(r3)
            com.google.android.gms.internal.cast.u7 r5 = r7.b(r3)
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L31
            goto L4e
        L31:
            int r3 = r3 + 1
            goto L20
        L34:
            if (r1 == r0) goto L3f
            java.util.Map r6 = r6.f53370c
            java.util.Map r7 = r7.f53370c
            boolean r6 = r6.equals(r7)
            return r6
        L3f:
            r6 = 1
            return r6
        L41:
            java.util.Set r6 = r6.entrySet()
            java.util.Set r7 = r7.entrySet()
            boolean r6 = r6.equals(r7)
            return r6
        L4e:
            return r2
    }

    public final java.lang.Object f(int r7) {
            r6 = this;
            r6.i()
            java.lang.Object[] r0 = r6.f53368a
            r1 = r0[r7]
            com.google.android.gms.internal.cast.u7 r1 = (com.google.android.gms.internal.cast.u7) r1
            java.lang.Object r1 = r1.f53329b
            int r2 = r6.f53369b
            int r2 = r2 - r7
            int r2 = r2 + (-1)
            int r3 = r7 + 1
            java.lang.System.arraycopy(r0, r3, r0, r7, r2)
            int r7 = r6.f53369b
            int r7 = r7 + (-1)
            r6.f53369b = r7
            java.util.Map r7 = r6.f53370c
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L53
            java.util.SortedMap r7 = r6.j()
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
            java.lang.Object[] r0 = r6.f53368a
            int r2 = r6.f53369b
            com.google.android.gms.internal.cast.u7 r3 = new com.google.android.gms.internal.cast.u7
            java.lang.Object r4 = r7.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            java.lang.Object r4 = r4.getValue()
            r3.<init>(r6, r5, r4)
            r0[r2] = r3
            int r0 = r6.f53369b
            int r0 = r0 + 1
            r6.f53369b = r0
            r7.remove()
        L53:
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object get(java.lang.Object r2) {
            r1 = this;
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.h(r2)
            if (r0 < 0) goto L11
            java.lang.Object[] r1 = r1.f53368a
            r1 = r1[r0]
            com.google.android.gms.internal.cast.u7 r1 = (com.google.android.gms.internal.cast.u7) r1
            java.lang.Object r1 = r1.f53329b
            return r1
        L11:
            java.util.Map r1 = r1.f53370c
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    public final int h(java.lang.Comparable r5) {
            r4 = this;
            int r0 = r4.f53369b
            int r1 = r0 + (-1)
            r2 = 0
            if (r1 < 0) goto L1d
            java.lang.Object[] r3 = r4.f53368a
            r3 = r3[r1]
            com.google.android.gms.internal.cast.u7 r3 = (com.google.android.gms.internal.cast.u7) r3
            java.lang.Comparable r3 = r3.f53328a
            int r3 = r5.compareTo(r3)
            if (r3 <= 0) goto L19
            int r0 = r0 + 1
            int r4 = -r0
            return r4
        L19:
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            return r1
        L1d:
            if (r2 > r1) goto L3a
            int r0 = r2 + r1
            int r0 = r0 / 2
            java.lang.Object[] r3 = r4.f53368a
            r3 = r3[r0]
            com.google.android.gms.internal.cast.u7 r3 = (com.google.android.gms.internal.cast.u7) r3
            java.lang.Comparable r3 = r3.f53328a
            int r3 = r5.compareTo(r3)
            if (r3 >= 0) goto L34
            int r1 = r0 + (-1)
            goto L1d
        L34:
            if (r3 <= 0) goto L39
            int r2 = r0 + 1
            goto L1d
        L39:
            return r0
        L3a:
            int r2 = r2 + 1
            int r4 = -r2
            return r4
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
            r4 = this;
            int r0 = r4.f53369b
            r1 = 0
            r2 = r1
        L4:
            if (r1 >= r0) goto L12
            java.lang.Object[] r3 = r4.f53368a
            r3 = r3[r1]
            int r3 = r3.hashCode()
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L4
        L12:
            java.util.Map r0 = r4.f53370c
            int r0 = r0.size()
            if (r0 <= 0) goto L22
            java.util.Map r4 = r4.f53370c
            int r4 = r4.hashCode()
            int r4 = r4 + r2
            return r4
        L22:
            return r2
    }

    public final void i() {
            r0 = this;
            boolean r0 = r0.f53371d
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final java.util.SortedMap j() {
            r1 = this;
            r1.i()
            java.util.Map r0 = r1.f53370c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
            java.util.Map r0 = r1.f53370c
            boolean r0 = r0 instanceof java.util.TreeMap
            if (r0 != 0) goto L1e
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f53370c = r0
            java.util.NavigableMap r0 = r0.descendingMap()
            r1.f53373f = r0
        L1e:
            java.util.Map r1 = r1.f53370c
            java.util.SortedMap r1 = (java.util.SortedMap) r1
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            java.lang.Object r0 = r0.d(r1, r2)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object remove(java.lang.Object r2) {
            r1 = this;
            r1.i()
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            int r0 = r1.h(r2)
            if (r0 < 0) goto L10
            java.lang.Object r1 = r1.f(r0)
            return r1
        L10:
            java.util.Map r0 = r1.f53370c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a
            r1 = 0
            return r1
        L1a:
            java.util.Map r1 = r1.f53370c
            java.lang.Object r1 = r1.remove(r2)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
            r1 = this;
            int r0 = r1.f53369b
            java.util.Map r1 = r1.f53370c
            int r1 = r1.size()
            int r1 = r1 + r0
            return r1
    }
}

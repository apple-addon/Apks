package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v7 implements java.util.Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Iterator f53352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.cast.x7 f53353d;

    public /* synthetic */ v7(com.google.android.gms.internal.cast.x7 r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f53353d = r1
            r1 = -1
            r0.f53350a = r1
            return
    }

    public final java.util.Iterator a() {
            r1 = this;
            java.util.Iterator r0 = r1.f53352c
            if (r0 != 0) goto L12
            com.google.android.gms.internal.cast.x7 r0 = r1.f53353d
            java.util.Map r0 = r0.f53370c
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            r1.f53352c = r0
        L12:
            java.util.Iterator r1 = r1.f53352c
            return r1
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r4 = this;
            int r0 = r4.f53350a
            r1 = 1
            int r0 = r0 + r1
            com.google.android.gms.internal.cast.x7 r2 = r4.f53353d
            int r3 = r2.f53369b
            if (r0 < r3) goto L1f
            java.util.Map r0 = r2.f53370c
            boolean r0 = r0.isEmpty()
            r2 = 0
            if (r0 != 0) goto L1e
            java.util.Iterator r4 = r4.a()
            boolean r4 = r4.hasNext()
            if (r4 == 0) goto L1e
            return r1
        L1e:
            return r2
        L1f:
            return r1
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
            r3 = this;
            r0 = 1
            r3.f53351b = r0
            int r1 = r3.f53350a
            int r1 = r1 + r0
            r3.f53350a = r1
            com.google.android.gms.internal.cast.x7 r0 = r3.f53353d
            int r2 = r0.f53369b
            if (r1 >= r2) goto L15
            java.lang.Object[] r3 = r0.f53368a
            r3 = r3[r1]
            com.google.android.gms.internal.cast.u7 r3 = (com.google.android.gms.internal.cast.u7) r3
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
            boolean r0 = r3.f53351b
            if (r0 == 0) goto L22
            r0 = 0
            r3.f53351b = r0
            com.google.android.gms.internal.cast.x7 r0 = r3.f53353d
            r0.i()
            int r1 = r3.f53350a
            int r2 = r0.f53369b
            if (r1 >= r2) goto L1a
            int r2 = r1 + (-1)
            r3.f53350a = r2
            r0.f(r1)
            return
        L1a:
            java.util.Iterator r3 = r3.a()
            r3.remove()
            return
        L22:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "remove() was called before next()"
            r3.<init>(r0)
            throw r3
    }
}

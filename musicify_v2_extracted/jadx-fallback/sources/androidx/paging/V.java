package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> extends java.util.AbstractList<T> implements androidx.paging.r.a<java.lang.Object>, T4.g0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f32631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32637g;

    public V() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f32631a = r0
            r0 = 1
            r1.f32635e = r0
            return
    }

    public V(androidx.paging.V<T> r3) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f32631a = r0
            r1 = 1
            r2.f32635e = r1
            java.util.ArrayList r1 = r3.f32631a
            r0.addAll(r1)
            int r0 = r3.f32632b
            r2.f32632b = r0
            int r0 = r3.f32633c
            r2.f32633c = r0
            int r0 = r3.f32634d
            r2.f32634d = r0
            boolean r0 = r3.f32635e
            r2.f32635e = r0
            int r0 = r3.f32636f
            r2.f32636f = r0
            int r3 = r3.f32637g
            r2.f32637g = r3
            return
    }

    @Override // T4.g0
    public final int d() {
            r0 = this;
            int r0 = r0.f32636f
            return r0
    }

    @Override // androidx.paging.r.a
    public final java.lang.Object e() {
            r1 = this;
            boolean r0 = r1.f32635e
            if (r0 == 0) goto Lb
            int r0 = r1.f32633c
            if (r0 <= 0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            java.util.ArrayList r1 = r1.f32631a
            java.lang.Object r1 = p042bi.v.l0(r1)
            androidx.paging.b0$b$b r1 = (androidx.paging.b0.b.C0388b) r1
            Key r1 = r1.f32699c
            return r1
    }

    @Override // T4.g0
    public final int f() {
            r0 = this;
            int r0 = r0.f32632b
            return r0
    }

    @Override // androidx.paging.r.a
    public final java.lang.Object g() {
            r2 = this;
            boolean r0 = r2.f32635e
            if (r0 == 0) goto Le
            int r0 = r2.f32632b
            int r1 = r2.f32634d
            int r0 = r0 + r1
            if (r0 <= 0) goto Lc
            goto Le
        Lc:
            r2 = 0
            return r2
        Le:
            java.util.ArrayList r2 = r2.f32631a
            java.lang.Object r2 = p042bi.v.b0(r2)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            Key r2 = r2.f32698b
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int r4) {
            r3 = this;
            int r0 = r3.f32632b
            int r0 = r4 - r0
            if (r4 < 0) goto L1a
            int r1 = r3.getSize()
            if (r4 >= r1) goto L1a
            if (r0 < 0) goto L18
            int r4 = r3.f32636f
            if (r0 < r4) goto L13
            goto L18
        L13:
            java.lang.Object r3 = r3.getItem(r0)
            return r3
        L18:
            r3 = 0
            return r3
        L1a:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index: "
            java.lang.String r2 = ", Size: "
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.getSize()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // T4.g0
    public final T getItem(int r4) {
            r3 = this;
            java.util.ArrayList r3 = r3.f32631a
            int r0 = r3.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1c
            java.lang.Object r2 = r3.get(r1)
            androidx.paging.b0$b$b r2 = (androidx.paging.b0.b.C0388b) r2
            java.util.List<Value> r2 = r2.f32697a
            int r2 = r2.size()
            if (r2 <= r4) goto L18
            goto L1c
        L18:
            int r4 = r4 - r2
            int r1 = r1 + 1
            goto L7
        L1c:
            java.lang.Object r3 = r3.get(r1)
            androidx.paging.b0$b$b r3 = (androidx.paging.b0.b.C0388b) r3
            java.util.List<Value> r3 = r3.f32697a
            java.lang.Object r3 = r3.get(r4)
            return r3
    }

    @Override // T4.g0
    public final int getSize() {
            r2 = this;
            int r0 = r2.f32632b
            int r1 = r2.f32636f
            int r0 = r0 + r1
            int r2 = r2.f32633c
            int r0 = r0 + r2
            return r0
    }

    @Override // T4.g0
    public final int n() {
            r0 = this;
            int r0 = r0.f32633c
            return r0
    }

    public final void q(int r2, androidx.paging.b0.b.C0388b r3, int r4, int r5, androidx.paging.C2934g r6, boolean r7) {
            r1 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.f32632b = r2
            java.util.ArrayList r2 = r1.f32631a
            r2.clear()
            r2.add(r3)
            r1.f32633c = r4
            r1.f32634d = r5
            java.util.List<Value> r2 = r3.f32697a
            int r3 = r2.size()
            r1.f32636f = r3
            r1.f32635e = r7
            int r2 = r2.size()
            int r2 = r2 / 2
            r1.f32637g = r2
            int r1 = r1.getSize()
            r2 = 0
            r6.A(r2, r1)
            androidx.paging.V<T> r1 = r6.f32608d
            int r3 = r1.f32632b
            if (r3 > 0) goto L37
            int r1 = r1.f32633c
            if (r1 <= 0) goto L38
        L37:
            r2 = 1
        L38:
            r6.f32735V = r2
            return
    }

    public final boolean r(int r4, int r5) {
            r3 = this;
            java.util.ArrayList r0 = r3.f32631a
            java.lang.Object r5 = r0.get(r5)
            androidx.paging.b0$b$b r5 = (androidx.paging.b0.b.C0388b) r5
            int r1 = r3.f32636f
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 <= r2) goto L23
            int r0 = r0.size()
            r1 = 2
            if (r0 <= r1) goto L23
            int r3 = r3.f32636f
            java.util.List<Value> r5 = r5.f32697a
            int r5 = r5.size()
            int r3 = r3 - r5
            if (r3 < r4) goto L23
            r3 = 1
            return r3
        L23:
            r3 = 0
            return r3
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
            r0 = this;
            int r0 = r0.getSize()
            return r0
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "leading "
            r0.<init>(r1)
            int r1 = r8.f32632b
            r0.append(r1)
            java.lang.String r1 = ", dataCount "
            r0.append(r1)
            int r1 = r8.f32636f
            r0.append(r1)
            java.lang.String r1 = ", trailing "
            r0.append(r1)
            int r1 = r8.f32633c
            r0.append(r1)
            r1 = 32
            r0.append(r1)
            java.util.ArrayList r2 = r8.f32631a
            r5 = 0
            r6 = 0
            java.lang.String r3 = " "
            r4 = 0
            r7 = 62
            java.lang.String r8 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            return r8
    }
}

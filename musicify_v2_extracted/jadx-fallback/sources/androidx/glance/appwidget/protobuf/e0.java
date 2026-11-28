package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0<E> extends androidx.glance.appwidget.protobuf.AbstractC2880c<E> implements java.util.RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.e0<java.lang.Object> f31273d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E[] f31274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31275c;

    static {
            androidx.glance.appwidget.protobuf.e0 r0 = new androidx.glance.appwidget.protobuf.e0
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.<init>(r2, r1, r1)
            androidx.glance.appwidget.protobuf.e0.f31273d = r0
            return
    }

    public e0(E[] r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>(r3)
            r0.f31274b = r1
            r0.f31275c = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r6, E r7) {
            r5 = this;
            r5.d()
            if (r6 < 0) goto L3d
            int r0 = r5.f31275c
            if (r6 > r0) goto L3d
            E[] r1 = r5.f31274b
            int r2 = r1.length
            r3 = 1
            if (r0 >= r2) goto L16
            int r2 = r6 + 1
            int r0 = r0 - r6
            java.lang.System.arraycopy(r1, r6, r1, r2, r0)
            goto L2e
        L16:
            r2 = 3
            r4 = 2
            int r0 = J3.F.a(r0, r2, r4, r3)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            E[] r1 = r5.f31274b
            int r2 = r6 + 1
            int r4 = r5.f31275c
            int r4 = r4 - r6
            java.lang.System.arraycopy(r1, r6, r0, r2, r4)
            r5.f31274b = r0
        L2e:
            E[] r0 = r5.f31274b
            r0[r6] = r7
            int r6 = r5.f31275c
            int r6 = r6 + r3
            r5.f31275c = r6
            int r6 = r5.modCount
            int r6 = r6 + r3
            r5.modCount = r6
            return
        L3d:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Index:"
            java.lang.String r1 = ", Size:"
            java.lang.StringBuilder r6 = J3.C1334e.c(r6, r0, r1)
            int r5 = r5.f31275c
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r7.<init>(r5)
            throw r7
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E r5) {
            r4 = this;
            r4.d()
            int r0 = r4.f31275c
            E[] r1 = r4.f31274b
            int r2 = r1.length
            r3 = 1
            if (r0 != r2) goto L16
            int r0 = r0 * 3
            int r0 = r0 / 2
            int r0 = r0 + r3
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            r4.f31274b = r0
        L16:
            E[] r0 = r4.f31274b
            int r1 = r4.f31275c
            int r2 = r1 + 1
            r4.f31275c = r2
            r0[r1] = r5
            int r5 = r4.modCount
            int r5 = r5 + r3
            r4.modCount = r5
            return r3
    }

    public final void e(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f31275c
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index:"
            java.lang.String r2 = ", Size:"
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r3 = r3.f31275c
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int r1) {
            r0 = this;
            r0.e(r1)
            E[] r0 = r0.f31274b
            r0 = r0[r1]
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.C2902z.e
    public final androidx.glance.appwidget.protobuf.C2902z.e k(int r3) {
            r2 = this;
            int r0 = r2.f31275c
            if (r3 < r0) goto L13
            E[] r0 = r2.f31274b
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r3)
            androidx.glance.appwidget.protobuf.e0 r0 = new androidx.glance.appwidget.protobuf.e0
            int r2 = r2.f31275c
            r1 = 1
            r0.<init>(r3, r2, r1)
            return r0
        L13:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2880c, java.util.AbstractList, java.util.List
    public final E remove(int r5) {
            r4 = this;
            r4.d()
            r4.e(r5)
            E[] r0 = r4.f31274b
            r1 = r0[r5]
            int r2 = r4.f31275c
            int r3 = r2 + (-1)
            if (r5 >= r3) goto L18
            int r3 = r5 + 1
            int r2 = r2 - r5
            int r2 = r2 + (-1)
            java.lang.System.arraycopy(r0, r3, r0, r5, r2)
        L18:
            int r5 = r4.f31275c
            int r5 = r5 + (-1)
            r4.f31275c = r5
            int r5 = r4.modCount
            int r5 = r5 + 1
            r4.modCount = r5
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int r3, E r4) {
            r2 = this;
            r2.d()
            r2.e(r3)
            E[] r0 = r2.f31274b
            r1 = r0[r3]
            r0[r3] = r4
            int r3 = r2.modCount
            int r3 = r3 + 1
            r2.modCount = r3
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f31275c
            return r0
    }
}

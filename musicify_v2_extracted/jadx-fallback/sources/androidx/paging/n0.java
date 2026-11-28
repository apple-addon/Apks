package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.paging.n0<java.lang.Object> f32825e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f32826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<T> f32827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<java.lang.Integer> f32829d;

    static {
            androidx.paging.n0 r0 = new androidx.paging.n0
            bi.x r1 = p042bi.x.f36258a
            r2 = 0
            r0.<init>(r2, r1)
            androidx.paging.n0.f32825e = r0
            return
    }

    public n0(int r3, java.util.List<? extends T> r4) {
            r2 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r4, r0)
            int[] r0 = new int[]{r3}
            r1 = 0
            r2.<init>(r0, r4, r3, r1)
            return
    }

    public n0(int[] r2, java.util.List<? extends T> r3, int r4, java.util.List<java.lang.Integer> r5) {
            r1 = this;
            java.lang.String r0 = "originalPageOffsets"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f32826a = r2
            r1.f32827b = r3
            r1.f32828c = r4
            r1.f32829d = r5
            int r1 = r2.length
            if (r1 != 0) goto L1a
            r1 = 1
            goto L1b
        L1a:
            r1 = 0
        L1b:
            if (r1 != 0) goto L5b
            if (r5 == 0) goto L5a
            int r1 = r5.size()
            int r2 = r3.size()
            if (r1 != r2) goto L2a
            goto L5a
        L2a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "If originalIndices (size = "
            r1.<init>(r2)
            kotlin.jvm.internal.l.d(r5)
            int r2 = r5.size()
            r1.append(r2)
            java.lang.String r2 = ") is provided, it must be same length as data (size = "
            r1.append(r2)
            int r2 = r3.size()
            r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L5a:
            return
        L5b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "originalPageOffsets cannot be empty when constructing TransformablePage"
            r1.<init>(r2)
            throw r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3b
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<androidx.paging.n0> r3 = androidx.paging.n0.class
            if (r3 == r2) goto L10
            goto L3b
        L10:
            androidx.paging.n0 r5 = (androidx.paging.n0) r5
            int[] r2 = r4.f32826a
            int[] r3 = r5.f32826a
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 != 0) goto L1d
            return r1
        L1d:
            java.util.List<T> r2 = r4.f32827b
            java.util.List<T> r3 = r5.f32827b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L28
            return r1
        L28:
            int r2 = r4.f32828c
            int r3 = r5.f32828c
            if (r2 == r3) goto L2f
            return r1
        L2f:
            java.util.List<java.lang.Integer> r4 = r4.f32829d
            java.util.List<java.lang.Integer> r5 = r5.f32829d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L3a
            return r1
        L3a:
            return r0
        L3b:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            int[] r0 = r3.f32826a
            int r0 = java.util.Arrays.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            java.util.List<T> r2 = r3.f32827b
            int r0 = F9.i.d(r0, r1, r2)
            int r2 = r3.f32828c
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.util.List<java.lang.Integer> r3 = r3.f32829d
            if (r3 == 0) goto L1c
            int r3 = r3.hashCode()
            goto L1d
        L1c:
            r3 = 0
        L1d:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransformablePage(originalPageOffsets="
            r0.<init>(r1)
            int[] r1 = r2.f32826a
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", data="
            r0.append(r1)
            java.util.List<T> r1 = r2.f32827b
            r0.append(r1)
            java.lang.String r1 = ", hintOriginalPageOffset="
            r0.append(r1)
            int r1 = r2.f32828c
            r0.append(r1)
            java.lang.String r1 = ", hintOriginalIndices="
            r0.append(r1)
            java.util.List<java.lang.Integer> r2 = r2.f32829d
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

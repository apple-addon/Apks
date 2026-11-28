package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5262f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object[] f62987a = null;

    static {
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            kotlin.jvm.internal.C5262f.f62987a = r0
            return
    }

    @p020ai.InterfaceC2824d
    public static final java.lang.Object[] a(java.util.Collection<?> r4) {
            java.lang.String r0 = "collection"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.size()
            java.lang.Object[] r1 = kotlin.jvm.internal.C5262f.f62987a
            if (r0 != 0) goto Le
            return r1
        Le:
            java.util.Iterator r4 = r4.iterator()
            boolean r2 = r4.hasNext()
            if (r2 != 0) goto L19
            return r1
        L19:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
        L1c:
            int r2 = r1 + 1
            java.lang.Object r3 = r4.next()
            r0[r1] = r3
            int r1 = r0.length
            java.lang.String r3 = "copyOf(...)"
            if (r2 < r1) goto L4d
            boolean r1 = r4.hasNext()
            if (r1 != 0) goto L30
            return r0
        L30:
            int r1 = r2 * 3
            int r1 = r1 + 1
            int r1 = r1 >>> 1
            if (r1 > r2) goto L44
            r1 = 2147483645(0x7ffffffd, float:NaN)
            if (r2 >= r1) goto L3e
            goto L44
        L3e:
            java.lang.OutOfMemoryError r4 = new java.lang.OutOfMemoryError
            r4.<init>()
            throw r4
        L44:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            kotlin.jvm.internal.l.f(r0, r3)
        L4b:
            r1 = r2
            goto L1c
        L4d:
            boolean r1 = r4.hasNext()
            if (r1 != 0) goto L4b
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r0, r2)
            kotlin.jvm.internal.l.f(r4, r3)
            return r4
    }

    @p020ai.InterfaceC2824d
    public static final java.lang.Object[] b(java.util.Collection<?> r5, java.lang.Object[] r6) {
            java.lang.String r0 = "collection"
            kotlin.jvm.internal.l.g(r5, r0)
            r6.getClass()
            int r0 = r5.size()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L16
            int r5 = r6.length
            if (r5 <= 0) goto L25
            r6[r2] = r1
            return r6
        L16:
            java.util.Iterator r5 = r5.iterator()
            boolean r3 = r5.hasNext()
            if (r3 != 0) goto L26
            int r5 = r6.length
            if (r5 <= 0) goto L25
            r6[r2] = r1
        L25:
            return r6
        L26:
            int r3 = r6.length
            if (r0 > r3) goto L2b
            r0 = r6
            goto L3e
        L2b:
            java.lang.Class r3 = r6.getClass()
            java.lang.Class r3 = r3.getComponentType()
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r3, r0)
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r0, r3)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
        L3e:
            int r3 = r2 + 1
            java.lang.Object r4 = r5.next()
            r0[r2] = r4
            int r2 = r0.length
            java.lang.String r4 = "copyOf(...)"
            if (r3 < r2) goto L6f
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L52
            return r0
        L52:
            int r2 = r3 * 3
            int r2 = r2 + 1
            int r2 = r2 >>> 1
            if (r2 > r3) goto L66
            r2 = 2147483645(0x7ffffffd, float:NaN)
            if (r3 >= r2) goto L60
            goto L66
        L60:
            java.lang.OutOfMemoryError r5 = new java.lang.OutOfMemoryError
            r5.<init>()
            throw r5
        L66:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            kotlin.jvm.internal.l.f(r0, r4)
        L6d:
            r2 = r3
            goto L3e
        L6f:
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L6d
            if (r0 != r6) goto L7a
            r6[r3] = r1
            return r6
        L7a:
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r0, r3)
            kotlin.jvm.internal.l.f(r5, r4)
            return r5
    }
}

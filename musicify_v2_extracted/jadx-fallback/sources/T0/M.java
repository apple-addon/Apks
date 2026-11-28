package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M implements java.util.Comparator<T0.J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T0.M f20699a = null;

    static {
            T0.M r0 = new T0.M
            r0.<init>()
            T0.M.f20699a = r0
            return
    }

    @Override // java.util.Comparator
    public final int compare(T0.J r8, T0.J r9) {
            r7 = this;
            T0.J r8 = (T0.J) r8
            T0.J r9 = (T0.J) r9
            boolean r7 = T0.L.d(r8)
            r0 = 0
            r1 = 1
            if (r7 == 0) goto Lac
            boolean r7 = T0.L.d(r9)
            if (r7 != 0) goto L14
            goto Lac
        L14:
            o1.E r7 = p291o1.C5571k.g(r8)
            o1.E r8 = p291o1.C5571k.g(r9)
            boolean r9 = kotlin.jvm.internal.l.c(r7, r8)
            if (r9 == 0) goto L24
            goto Lbb
        L24:
            r9 = 16
            o1.E[] r2 = new p291o1.E[r9]
            r3 = r0
        L29:
            if (r7 == 0) goto L4f
            int r4 = r3 + 1
            int r5 = r2.length
            if (r5 >= r4) goto L3d
            int r5 = r2.length
            int r6 = r5 * 2
            int r4 = java.lang.Math.max(r4, r6)
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.System.arraycopy(r2, r0, r4, r0, r5)
            r2 = r4
        L3d:
            if (r3 == 0) goto L46
            r4 = 0
            int r4 = r4 + r1
            int r5 = r3 + 0
            java.lang.System.arraycopy(r2, r0, r2, r4, r5)
        L46:
            r2[r0] = r7
            int r3 = r3 + 1
            o1.E r7 = r7.H()
            goto L29
        L4f:
            o1.E[] r7 = new p291o1.E[r9]
            r9 = r0
        L52:
            if (r8 == 0) goto L78
            int r4 = r9 + 1
            int r5 = r7.length
            if (r5 >= r4) goto L66
            int r5 = r7.length
            int r6 = r5 * 2
            int r4 = java.lang.Math.max(r4, r6)
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.System.arraycopy(r7, r0, r4, r0, r5)
            r7 = r4
        L66:
            if (r9 == 0) goto L6f
            r4 = 0
            int r4 = r4 + r1
            int r5 = r9 + 0
            java.lang.System.arraycopy(r7, r0, r7, r4, r5)
        L6f:
            r7[r0] = r8
            int r9 = r9 + 1
            o1.E r8 = r8.H()
            goto L52
        L78:
            int r3 = r3 - r1
            int r9 = r9 - r1
            int r8 = java.lang.Math.min(r3, r9)
            if (r8 < 0) goto La4
        L80:
            r9 = r2[r0]
            r1 = r7[r0]
            boolean r9 = kotlin.jvm.internal.l.c(r9, r1)
            if (r9 != 0) goto L9f
            r8 = r2[r0]
            o1.E r8 = (p291o1.E) r8
            int r8 = r8.I()
            r7 = r7[r0]
            o1.E r7 = (p291o1.E) r7
            int r7 = r7.I()
            int r7 = kotlin.jvm.internal.l.h(r8, r7)
            return r7
        L9f:
            if (r0 == r8) goto La4
            int r0 = r0 + 1
            goto L80
        La4:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Could not find a common ancestor between the two FocusModifiers."
            r7.<init>(r8)
            throw r7
        Lac:
            boolean r7 = T0.L.d(r8)
            if (r7 == 0) goto Lb4
            r7 = -1
            return r7
        Lb4:
            boolean r7 = T0.L.d(r9)
            if (r7 == 0) goto Lbb
            return r1
        Lbb:
            return r0
    }
}

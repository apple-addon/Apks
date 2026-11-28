package Z2;

/* JADX INFO: renamed from: Z2.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2788x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Map<java.lang.Integer, java.util.Map<Z2.l1, java.lang.Integer>> f27926c;

    public C2788x0() {
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 7
            r3.<init>(r0, r0, r1, r2)
            return
    }

    public C2788x0(int r1, int r2, java.util.Map<java.lang.Integer, ? extends java.util.Map<Z2.l1, java.lang.Integer>> r3) {
            r0 = this;
            r0.<init>()
            r0.f27924a = r1
            r0.f27925b = r2
            r0.f27926c = r3
            return
    }

    public /* synthetic */ C2788x0(int r3, int r4, java.util.Map r5, int r6) {
            r2 = this;
            r0 = r6 & 1
            r1 = -1
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r6 & 2
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r6 = r6 & 4
            if (r6 == 0) goto L11
            bi.y r5 = p042bi.y.f36259a
        L11:
            r2.<init>(r3, r4, r5)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Z2.C2788x0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z2.x0 r5 = (Z2.C2788x0) r5
            int r1 = r5.f27924a
            int r3 = r4.f27924a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f27925b
            int r3 = r5.f27925b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            java.util.Map<java.lang.Integer, java.util.Map<Z2.l1, java.lang.Integer>> r4 = r4.f27926c
            java.util.Map<java.lang.Integer, java.util.Map<Z2.l1, java.lang.Integer>> r5 = r5.f27926c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f27924a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f27925b
            int r0 = I.W.a(r2, r0, r1)
            java.util.Map<java.lang.Integer, java.util.Map<Z2.l1, java.lang.Integer>> r3 = r3.f27926c
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InsertedViewInfo(mainViewId="
            r0.<init>(r1)
            int r1 = r2.f27924a
            r0.append(r1)
            java.lang.String r1 = ", complexViewId="
            r0.append(r1)
            int r1 = r2.f27925b
            r0.append(r1)
            java.lang.String r1 = ", children="
            r0.append(r1)
            java.util.Map<java.lang.Integer, java.util.Map<Z2.l1, java.lang.Integer>> r2 = r2.f27926c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

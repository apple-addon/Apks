package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.T.a f18683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p252m1.Z f18684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p252m1.y0 f18685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p252m1.Z f18686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p252m1.y0 f18687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.C1100h f18688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public F.C1100h f18689g;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18690a = null;

        static {
                S.T$a[] r0 = S.T.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                S.T$a r1 = S.T.a.Visible     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                S.T$a r1 = S.T.a.Clip     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                S.T$a r1 = S.T.a.ExpandIndicator     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                S.T$a r1 = S.T.a.ExpandOrCollapseIndicator     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                S.W.a.f18690a = r0
                return
        }
    }

    public W(S.T.a r1) {
            r0 = this;
            r0.<init>()
            r0.f18683a = r1
            return
    }

    public final F.C1100h a(int r4, int r5, boolean r6) {
            r3 = this;
            int[] r0 = S.W.a.f18690a
            S.T$a r1 = r3.f18683a
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L2e
            r2 = 2
            if (r0 == r2) goto L2e
            r2 = 3
            if (r0 == r2) goto L29
            r2 = 4
            if (r0 != r2) goto L23
            if (r6 == 0) goto L1b
            F.h r3 = r3.f18688f
            return r3
        L1b:
            int r4 = r4 + r1
            if (r4 < 0) goto L2e
            if (r5 < 0) goto L2e
            F.h r3 = r3.f18689g
            return r3
        L23:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L29:
            if (r6 == 0) goto L2e
            F.h r3 = r3.f18688f
            return r3
        L2e:
            r3 = 0
            return r3
    }

    public final void b(p252m1.InterfaceC5472u r5, p252m1.InterfaceC5472u r6, long r7) {
            r4 = this;
            S.w0 r0 = S.EnumC2098w0.Horizontal
            long r7 = S.J0.b(r7, r0)
            r0 = 0
            if (r5 == 0) goto L2e
            int r1 = O1.a.g(r7)
            int r2 = S.S.f18666a
            int r1 = r5.v(r1)
            int r2 = r5.o(r1)
            long r1 = F.C1100h.a(r1, r2)
            F.h r3 = new F.h
            r3.<init>(r1)
            r4.f18688f = r3
            boolean r1 = r5 instanceof p252m1.Z
            if (r1 == 0) goto L29
            m1.Z r5 = (p252m1.Z) r5
            goto L2a
        L29:
            r5 = r0
        L2a:
            r4.f18684b = r5
            r4.f18685c = r0
        L2e:
            if (r6 == 0) goto L55
            int r5 = O1.a.g(r7)
            int r7 = S.S.f18666a
            int r5 = r6.v(r5)
            int r7 = r6.o(r5)
            long r7 = F.C1100h.a(r5, r7)
            F.h r5 = new F.h
            r5.<init>(r7)
            r4.f18689g = r5
            boolean r5 = r6 instanceof p252m1.Z
            if (r5 == 0) goto L50
            m1.Z r6 = (p252m1.Z) r6
            goto L51
        L50:
            r6 = r0
        L51:
            r4.f18686d = r6
            r4.f18687e = r0
        L55:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof S.W
            if (r1 != 0) goto L9
            goto L11
        L9:
            S.W r3 = (S.W) r3
            S.T$a r3 = r3.f18683a
            S.T$a r2 = r2.f18683a
            if (r2 == r3) goto L13
        L11:
            r2 = 0
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            S.T$a r2 = r2.f18683a
            int r2 = r2.hashCode()
            r0 = 31
            int r2 = r2 * r0
            r1 = 0
            int r2 = I.W.a(r1, r2, r0)
            int r0 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FlowLayoutOverflowState(type="
            r0.<init>(r1)
            S.T$a r2 = r2.f18683a
            r0.append(r2)
            java.lang.String r2 = ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

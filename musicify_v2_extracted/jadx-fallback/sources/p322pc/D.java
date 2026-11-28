package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f68350b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68351a = null;

        static {
                pc.F[] r0 = p322pc.F.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                pc.F r1 = p322pc.F.Row     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                pc.F r1 = p322pc.F.RowNoText     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                pc.F r1 = p322pc.F.RowSmaller     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                pc.F r1 = p322pc.F.RowSmallerNoText     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                pc.F r1 = p322pc.F.RowSmallest     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                pc.F r1 = p322pc.F.ScrollingGrid     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                pc.F r1 = p322pc.F.ScrollingGridSmaller     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                pc.F r1 = p322pc.F.ScrollingList     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                pc.D.a.f68351a = r0
                return
        }
    }

    public D(java.lang.String r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f68349a = r1
            r0.f68350b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r8 = r8 & 3
            r9 = 2
            if (r8 != r9) goto L1a
            boolean r8 = r4.j()
            if (r8 != 0) goto L15
            goto L1a
        L15:
            r4.I()
            goto L1d0
        L1a:
            java.lang.String r8 = r7.f68349a
            if (r8 != 0) goto L1d0
            pc.F$a r8 = p322pc.F.Companion
            r8.getClass()
            r8 = 1750971603(0x685db4d3, float:4.1879144E24)
            r4.P(r8)
            z0.E1 r8 = X2.j.f25516a
            java.lang.Object r8 = r4.y(r8)
            O1.h r8 = (O1.h) r8
            long r8 = r8.f14399a
            float r0 = O1.h.c(r8)
            float r1 = p322pc.F.t()
            int r0 = O1.f.a(r0, r1)
            if (r0 < 0) goto L65
            float r0 = O1.h.b(r8)
            float r1 = p322pc.F.e()
            int r0 = O1.f.a(r0, r1)
            if (r0 < 0) goto L65
            float r8 = O1.h.b(r8)
            float r9 = p322pc.F.p()
            int r8 = O1.f.a(r8, r9)
            if (r8 < 0) goto L61
            pc.F r8 = p322pc.F.Row
            goto Lf4
        L61:
            pc.F r8 = p322pc.F.RowNoText
            goto Lf4
        L65:
            float r0 = O1.h.c(r8)
            float r1 = p322pc.F.u()
            int r0 = O1.f.a(r0, r1)
            if (r0 < 0) goto L95
            float r0 = O1.h.b(r8)
            float r1 = p322pc.F.g()
            int r0 = O1.f.a(r0, r1)
            if (r0 < 0) goto L95
            float r8 = O1.h.b(r8)
            float r9 = p322pc.F.n()
            int r8 = O1.f.a(r8, r9)
            if (r8 < 0) goto L92
            pc.F r8 = p322pc.F.RowSmaller
            goto Lf4
        L92:
            pc.F r8 = p322pc.F.RowSmallerNoText
            goto Lf4
        L95:
            float r0 = O1.h.c(r8)
            float r1 = p322pc.F.r()
            int r0 = O1.f.a(r0, r1)
            if (r0 < 0) goto Lb4
            float r0 = O1.h.b(r8)
            float r1 = p322pc.F.a()
            int r0 = O1.f.a(r0, r1)
            if (r0 < 0) goto Lb4
            pc.F r8 = p322pc.F.ScrollingGrid
            goto Lf4
        Lb4:
            float r0 = O1.h.c(r8)
            float r1 = p322pc.F.s()
            int r0 = O1.f.a(r0, r1)
            if (r0 < 0) goto Ld3
            float r0 = O1.h.b(r8)
            float r1 = p322pc.F.q()
            int r0 = O1.f.a(r0, r1)
            if (r0 < 0) goto Ld3
            pc.F r8 = p322pc.F.ScrollingGridSmaller
            goto Lf4
        Ld3:
            float r0 = O1.h.c(r8)
            float r1 = p322pc.F.v()
            int r0 = O1.f.a(r0, r1)
            if (r0 < 0) goto Lf2
            float r8 = O1.h.b(r8)
            float r9 = p322pc.F.o()
            int r8 = O1.f.a(r8, r9)
            if (r8 < 0) goto Lf2
            pc.F r8 = p322pc.F.RowSmallest
            goto Lf4
        Lf2:
            pc.F r8 = p322pc.F.ScrollingList
        Lf4:
            r4.J()
            java.util.ArrayList r0 = r7.f68350b
            r7 = 6
            if (r0 == 0) goto L101
            int r9 = r0.size()
            goto L102
        L101:
            r9 = r7
        L102:
            int r7 = java.lang.Math.min(r9, r7)
            r9 = 1
            if (r7 >= r9) goto L10a
            r7 = r9
        L10a:
            int[] r9 = pc.D.a.f68351a
            int r8 = r8.ordinal()
            r8 = r9[r8]
            switch(r8) {
                case 1: goto L1ba;
                case 2: goto L1a3;
                case 3: goto L18c;
                case 4: goto L175;
                case 5: goto L15e;
                case 6: goto L149;
                case 7: goto L133;
                case 8: goto L124;
                default: goto L115;
            }
        L115:
            r7 = 143869829(0x8934785, float:8.864055E-34)
            r4.P(r7)
            r4.J()
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L124:
            r7 = 143912223(0x893ed1f, float:8.902988E-34)
            r4.P(r7)
            r7 = 0
            p322pc.E.c(r0, r4, r7)
            r4.J()
            goto L1d0
        L133:
            r7 = 143907265(0x893d9c1, float:8.898434E-34)
            r4.P(r7)
            float r1 = p302oc.b.f67308D
            r2 = 1
            r3 = 0
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 8
            p322pc.E.b(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L1d0
        L149:
            r7 = 143902204(0x893c5fc, float:8.893787E-34)
            r4.P(r7)
            float r1 = p302oc.b.f67307C
            r2 = 1
            r3 = 0
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 8
            p322pc.E.b(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L1d0
        L15e:
            r8 = 143894636(0x893a86c, float:8.8868365E-34)
            r4.P(r8)
            float r1 = p302oc.b.f67355z
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            r2 = 0
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 0
            p322pc.E.b(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L1d0
        L175:
            r8 = 143889263(0x893936f, float:8.881902E-34)
            r4.P(r8)
            float r1 = p302oc.b.f67308D
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            r2 = 0
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 0
            p322pc.E.b(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L1d0
        L18c:
            r8 = 143883758(0x8937dee, float:8.876847E-34)
            r4.P(r8)
            float r1 = p302oc.b.f67308D
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            r2 = 1
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 0
            p322pc.E.b(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L1d0
        L1a3:
            r8 = 143878570(0x89369aa, float:8.872082E-34)
            r4.P(r8)
            float r1 = p302oc.b.f67307C
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            r2 = 0
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 0
            p322pc.E.b(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
            goto L1d0
        L1ba:
            r8 = 143873449(0x89355a9, float:8.867379E-34)
            r4.P(r8)
            float r1 = p302oc.b.f67307C
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            r2 = 1
            r5 = 432(0x1b0, float:6.05E-43)
            r6 = 0
            p322pc.E.b(r0, r1, r2, r3, r4, r5, r6)
            r4.J()
        L1d0:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}

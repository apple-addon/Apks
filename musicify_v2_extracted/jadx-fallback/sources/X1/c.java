package X1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final X1.c f25409b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String[] f25410c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f25411a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends X1.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final double f25412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final double f25413e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final double f25414f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final double f25415g;

        public a(java.lang.String r6) {
                r5 = this;
                r5.<init>()
                r5.f25411a = r6
                r0 = 40
                int r0 = r6.indexOf(r0)
                r1 = 44
                int r2 = r6.indexOf(r1, r0)
                int r0 = r0 + 1
                java.lang.String r0 = r6.substring(r0, r2)
                java.lang.String r0 = r0.trim()
                double r3 = java.lang.Double.parseDouble(r0)
                r5.f25412d = r3
                int r2 = r2 + 1
                int r0 = r6.indexOf(r1, r2)
                java.lang.String r2 = r6.substring(r2, r0)
                java.lang.String r2 = r2.trim()
                double r2 = java.lang.Double.parseDouble(r2)
                r5.f25413e = r2
                int r0 = r0 + 1
                int r1 = r6.indexOf(r1, r0)
                java.lang.String r0 = r6.substring(r0, r1)
                java.lang.String r0 = r0.trim()
                double r2 = java.lang.Double.parseDouble(r0)
                r5.f25414f = r2
                int r1 = r1 + 1
                r0 = 41
                int r0 = r6.indexOf(r0, r1)
                java.lang.String r6 = r6.substring(r1, r0)
                java.lang.String r6 = r6.trim()
                double r0 = java.lang.Double.parseDouble(r6)
                r5.f25415g = r0
                return
        }

        @Override // X1.c
        public final double a(double r9) {
                r8 = this;
                r0 = 0
                int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r2 > 0) goto L7
                return r0
            L7:
                r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r2 < 0) goto Le
                return r0
            Le:
                r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                r2 = r0
                r4 = r2
            L12:
                r6 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
                int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r6 <= 0) goto L28
                double r6 = r8.d(r4)
                double r2 = r2 * r0
                int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                if (r6 >= 0) goto L26
                double r4 = r4 + r2
                goto L12
            L26:
                double r4 = r4 - r2
                goto L12
            L28:
                double r0 = r4 - r2
                double r6 = r8.d(r0)
                double r4 = r4 + r2
                double r2 = r8.d(r4)
                double r0 = r8.e(r0)
                double r4 = r8.e(r4)
                double r4 = r4 - r0
                double r9 = r9 - r6
                double r9 = r9 * r4
                double r2 = r2 - r6
                double r9 = r9 / r2
                double r9 = r9 + r0
                return r9
        }

        @Override // X1.c
        public final double b(double r9) {
                r8 = this;
                r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                r2 = r0
                r4 = r2
            L4:
                r6 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
                int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r6 <= 0) goto L1a
                double r6 = r8.d(r4)
                double r2 = r2 * r0
                int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                if (r6 >= 0) goto L18
                double r4 = r4 + r2
                goto L4
            L18:
                double r4 = r4 - r2
                goto L4
            L1a:
                double r9 = r4 - r2
                double r0 = r8.d(r9)
                double r4 = r4 + r2
                double r2 = r8.d(r4)
                double r9 = r8.e(r9)
                double r4 = r8.e(r4)
                double r4 = r4 - r9
                double r2 = r2 - r0
                double r4 = r4 / r2
                return r4
        }

        public final double d(double r7) {
                r6 = this;
                r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                double r0 = r0 - r7
                r2 = 4613937818241073152(0x4008000000000000, double:3.0)
                double r2 = r2 * r0
                double r0 = r0 * r2
                double r0 = r0 * r7
                double r2 = r2 * r7
                double r2 = r2 * r7
                double r4 = r7 * r7
                double r4 = r4 * r7
                double r7 = r6.f25412d
                double r7 = r7 * r0
                double r0 = r6.f25414f
                double r0 = r0 * r2
                double r0 = r0 + r7
                double r0 = r0 + r4
                return r0
        }

        public final double e(double r7) {
                r6 = this;
                r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                double r0 = r0 - r7
                r2 = 4613937818241073152(0x4008000000000000, double:3.0)
                double r2 = r2 * r0
                double r0 = r0 * r2
                double r0 = r0 * r7
                double r2 = r2 * r7
                double r2 = r2 * r7
                double r4 = r7 * r7
                double r4 = r4 * r7
                double r7 = r6.f25413e
                double r7 = r7 * r0
                double r0 = r6.f25415g
                double r0 = r0 * r2
                double r0 = r0 + r7
                double r0 = r0 + r4
                return r0
        }
    }

    static {
            X1.c r0 = new X1.c
            r0.<init>()
            X1.c.f25409b = r0
            java.lang.String r0 = "decelerate"
            java.lang.String r1 = "linear"
            java.lang.String r2 = "standard"
            java.lang.String r3 = "accelerate"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            X1.c.f25410c = r0
            return
    }

    public c() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "identity"
            r1.f25411a = r0
            return
    }

    public static X1.c c(java.lang.String r21) {
            r0 = r21
            r1 = 3
            r2 = -1
            r3 = 0
            r4 = 2
            r5 = 1
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            java.lang.String r6 = "cubic"
            boolean r6 = r0.startsWith(r6)
            if (r6 == 0) goto L19
            X1.c$a r1 = new X1.c$a
            r1.<init>(r0)
            return r1
        L19:
            java.lang.String r6 = "spline"
            boolean r6 = r0.startsWith(r6)
            r7 = 44
            r8 = 40
            if (r6 == 0) goto Lfa
            X1.l r6 = new X1.l
            r6.<init>()
            r6.f25411a = r0
            int r9 = r0.length()
            int r9 = r9 / r4
            double[] r9 = new double[r9]
            int r8 = r0.indexOf(r8)
            int r8 = r8 + r5
            int r10 = r0.indexOf(r7, r8)
            r11 = r3
        L3d:
            if (r10 == r2) goto L57
            java.lang.String r8 = r0.substring(r8, r10)
            java.lang.String r8 = r8.trim()
            int r12 = r11 + 1
            double r13 = java.lang.Double.parseDouble(r8)
            r9[r11] = r13
            int r8 = r10 + 1
            int r10 = r0.indexOf(r7, r8)
            r11 = r12
            goto L3d
        L57:
            r2 = 41
            int r2 = r0.indexOf(r2, r8)
            java.lang.String r0 = r0.substring(r8, r2)
            java.lang.String r0 = r0.trim()
            int r2 = r11 + 1
            double r7 = java.lang.Double.parseDouble(r0)
            r9[r11] = r7
            double[] r0 = java.util.Arrays.copyOf(r9, r2)
            int r2 = r0.length
            int r2 = r2 * r1
            int r2 = r2 - r4
            int r1 = r0.length
            int r1 = r1 - r5
            double r7 = (double) r1
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = r9 / r7
            int[] r11 = new int[r4]
            r11[r5] = r5
            r11[r3] = r2
            java.lang.Class r12 = java.lang.Double.TYPE
            java.lang.Object r11 = java.lang.reflect.Array.newInstance(r12, r11)
            double[][] r11 = (double[][]) r11
            double[] r2 = new double[r2]
            r12 = r3
        L8c:
            int r13 = r0.length
            if (r12 >= r13) goto Lc2
            r13 = r0[r12]
            int r15 = r12 + r1
            r16 = r11[r15]
            r16[r3] = r13
            r16 = r3
            r17 = r4
            double r3 = (double) r12
            double r3 = r3 * r7
            r2[r15] = r3
            if (r12 <= 0) goto Lbc
            int r15 = r1 * 2
            int r15 = r15 + r12
            r18 = r11[r15]
            double r19 = r13 + r9
            r18[r16] = r19
            double r18 = r3 + r9
            r2[r15] = r18
            int r15 = r12 + (-1)
            r18 = r11[r15]
            double r13 = r13 - r9
            double r13 = r13 - r7
            r18[r16] = r13
            r13 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r3 = r3 + r13
            double r3 = r3 - r7
            r2[r15] = r3
        Lbc:
            int r12 = r12 + r5
            r3 = r16
            r4 = r17
            goto L8c
        Lc2:
            X1.g r0 = new X1.g
            r0.<init>(r2, r11)
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = " 0 "
            r2.<init>(r3)
            r3 = 0
            double r3 = r0.b(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = " 1 "
            r2.<init>(r3)
            double r3 = r0.b(r9)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.println(r2)
            r6.f25463d = r0
            return r6
        Lfa:
            r16 = r3
            r17 = r4
            java.lang.String r3 = "Schlick"
            boolean r3 = r0.startsWith(r3)
            if (r3 == 0) goto L138
            X1.i r1 = new X1.i
            r1.<init>()
            r1.f25411a = r0
            int r2 = r0.indexOf(r8)
            int r3 = r0.indexOf(r7, r2)
            int r2 = r2 + r5
            java.lang.String r2 = r0.substring(r2, r3)
            java.lang.String r2 = r2.trim()
            double r8 = java.lang.Double.parseDouble(r2)
            r1.f25447d = r8
            int r3 = r3 + r5
            int r2 = r0.indexOf(r7, r3)
            java.lang.String r0 = r0.substring(r3, r2)
            java.lang.String r0 = r0.trim()
            double r2 = java.lang.Double.parseDouble(r0)
            r1.f25448e = r2
            return r1
        L138:
            int r3 = r0.hashCode()
            switch(r3) {
                case -1354466595: goto L177;
                case -1263948740: goto L16c;
                case -1197605014: goto L160;
                case -1102672091: goto L157;
                case -749065269: goto L14c;
                case 1312628413: goto L141;
                default: goto L13f;
            }
        L13f:
            r1 = r2
            goto L182
        L141:
            java.lang.String r1 = "standard"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L14a
            goto L13f
        L14a:
            r1 = 5
            goto L182
        L14c:
            java.lang.String r1 = "overshoot"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L155
            goto L13f
        L155:
            r1 = 4
            goto L182
        L157:
            java.lang.String r3 = "linear"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L182
            goto L13f
        L160:
            java.lang.String r1 = "anticipate"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L169
            goto L13f
        L169:
            r1 = r17
            goto L182
        L16c:
            java.lang.String r1 = "decelerate"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L175
            goto L13f
        L175:
            r1 = r5
            goto L182
        L177:
            java.lang.String r1 = "accelerate"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L180
            goto L13f
        L180:
            r1 = r16
        L182:
            switch(r1) {
                case 0: goto L1c9;
                case 1: goto L1c1;
                case 2: goto L1b9;
                case 3: goto L1b1;
                case 4: goto L1a9;
                case 5: goto L1a1;
                default: goto L185;
            }
        L185:
            java.io.PrintStream r0 = java.lang.System.err
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or "
            r1.<init>(r2)
            java.lang.String[] r2 = X1.c.f25410c
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
            X1.c r0 = X1.c.f25409b
            return r0
        L1a1:
            X1.c$a r0 = new X1.c$a
            java.lang.String r1 = "cubic(0.4, 0.0, 0.2, 1)"
            r0.<init>(r1)
            return r0
        L1a9:
            X1.c$a r0 = new X1.c$a
            java.lang.String r1 = "cubic(0.34, 1.56, 0.64, 1)"
            r0.<init>(r1)
            return r0
        L1b1:
            X1.c$a r0 = new X1.c$a
            java.lang.String r1 = "cubic(1, 1, 0, 0)"
            r0.<init>(r1)
            return r0
        L1b9:
            X1.c$a r0 = new X1.c$a
            java.lang.String r1 = "cubic(0.36, 0, 0.66, -0.56)"
            r0.<init>(r1)
            return r0
        L1c1:
            X1.c$a r0 = new X1.c$a
            java.lang.String r1 = "cubic(0.0, 0.0, 0.2, 0.95)"
            r0.<init>(r1)
            return r0
        L1c9:
            X1.c$a r0 = new X1.c$a
            java.lang.String r1 = "cubic(0.4, 0.05, 0.8, 0.7)"
            r0.<init>(r1)
            return r0
    }

    public double a(double r1) {
            r0 = this;
            return r1
    }

    public double b(double r1) {
            r0 = this;
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f25411a
            return r0
    }
}

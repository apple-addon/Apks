package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m1.U0.a f64917a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ m1.U0.a f64918a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p252m1.V0 f64919b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final p252m1.V0 f64920c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final p252m1.V0 f64921d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final p252m1.V0 f64922e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final p252m1.V0 f64923f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final p252m1.V0 f64924g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final p252m1.V0 f64925h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final p252m1.V0 f64926i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final p252m1.V0 f64927j = null;

        static {
                r2 = 6
                r3 = 4
                r4 = 2
                r5 = 0
                r6 = 3
                r7 = 1
                m1.U0$a r8 = new m1.U0$a
                r8.<init>()
                m1.U0.a.f64918a = r8
                m1.V0 r8 = new m1.V0
                java.lang.String r9 = "caption bar"
                r8.<init>(r9)
                m1.U0.a.f64919b = r8
                m1.V0 r9 = new m1.V0
                java.lang.String r10 = "display cutout"
                r9.<init>(r10)
                m1.U0.a.f64920c = r9
                m1.V0 r10 = new m1.V0
                java.lang.String r11 = "ime"
                r10.<init>(r11)
                m1.U0.a.f64921d = r10
                m1.V0 r11 = new m1.V0
                java.lang.String r12 = "mandatory system gestures"
                r11.<init>(r12)
                m1.U0.a.f64922e = r11
                m1.V0 r12 = new m1.V0
                java.lang.String r13 = "navigation bars"
                r12.<init>(r13)
                m1.U0.a.f64923f = r12
                m1.V0 r13 = new m1.V0
                java.lang.String r14 = "status bars"
                r13.<init>(r14)
                m1.U0.a.f64924g = r13
                m1.U0[] r14 = new p252m1.U0[r6]
                r14[r5] = r13
                r14[r7] = r12
                r14[r4] = r8
                java.util.ArrayList r15 = new java.util.ArrayList
                r15.<init>(r6)
                r1 = r5
                r16 = 5
            L53:
                if (r1 >= r6) goto L64
                r17 = r14[r1]
                r18 = r4
                m1.A0 r4 = r17.b()
                r15.add(r4)
                int r1 = r1 + r7
                r4 = r18
                goto L53
            L64:
                r18 = r4
                m1.A0[] r1 = new p252m1.A0[r5]
                java.lang.Object[] r1 = r15.toArray(r1)
                m1.A0[] r1 = (p252m1.A0[]) r1
                int r4 = r1.length
                java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
                m1.A0[] r1 = (p252m1.A0[]) r1
                m1.s r4 = new m1.s
                r4.<init>(r1)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r6)
                r4 = r5
            L80:
                if (r4 >= r6) goto L8d
                r15 = r14[r4]
                m1.A0 r15 = r15.c()
                r1.add(r15)
                int r4 = r4 + r7
                goto L80
            L8d:
                m1.A0[] r4 = new p252m1.A0[r5]
                java.lang.Object[] r1 = r1.toArray(r4)
                m1.A0[] r1 = (p252m1.A0[]) r1
                int r4 = r1.length
                java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
                m1.A0[] r1 = (p252m1.A0[]) r1
                m1.s r4 = new m1.s
                r4.<init>(r1)
                m1.V0 r1 = new m1.V0
                java.lang.String r4 = "system gestures"
                r1.<init>(r4)
                m1.U0.a.f64925h = r1
                m1.V0 r4 = new m1.V0
                java.lang.String r14 = "tappable element"
                r4.<init>(r14)
                m1.U0.a.f64926i = r4
                m1.V0 r14 = new m1.V0
                java.lang.String r15 = "waterfall"
                r14.<init>(r15)
                m1.U0.a.f64927j = r14
                m1.U0[] r15 = new p252m1.U0[r2]
                r15[r5] = r13
                r15[r7] = r12
                r15[r18] = r8
                r15[r6] = r9
                r15[r3] = r10
                r15[r16] = r4
                r17 = r6
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>(r2)
                r19 = r7
                r7 = r5
            Ld4:
                if (r7 >= r2) goto Le2
                r20 = r15[r7]
                m1.A0 r0 = r20.b()
                r6.add(r0)
                int r7 = r7 + 1
                goto Ld4
            Le2:
                m1.A0[] r0 = new p252m1.A0[r5]
                java.lang.Object[] r0 = r6.toArray(r0)
                m1.A0[] r0 = (p252m1.A0[]) r0
                int r6 = r0.length
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r6)
                m1.A0[] r0 = (p252m1.A0[]) r0
                m1.s r6 = new m1.s
                r6.<init>(r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r2)
                r6 = r5
            Lfc:
                if (r6 >= r2) goto L10a
                r7 = r15[r6]
                m1.A0 r7 = r7.c()
                r0.add(r7)
                int r6 = r6 + 1
                goto Lfc
            L10a:
                m1.A0[] r6 = new p252m1.A0[r5]
                java.lang.Object[] r0 = r0.toArray(r6)
                m1.A0[] r0 = (p252m1.A0[]) r0
                int r6 = r0.length
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r6)
                m1.A0[] r0 = (p252m1.A0[]) r0
                m1.s r6 = new m1.s
                r6.<init>(r0)
                m1.U0[] r0 = new p252m1.U0[r3]
                r0[r5] = r11
                r0[r19] = r1
                r0[r18] = r4
                r0[r17] = r14
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>(r3)
                r7 = r5
            L12e:
                if (r7 >= r3) goto L13c
                r15 = r0[r7]
                m1.A0 r15 = r15.b()
                r6.add(r15)
                int r7 = r7 + 1
                goto L12e
            L13c:
                m1.A0[] r7 = new p252m1.A0[r5]
                java.lang.Object[] r6 = r6.toArray(r7)
                m1.A0[] r6 = (p252m1.A0[]) r6
                int r7 = r6.length
                java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r7)
                m1.A0[] r6 = (p252m1.A0[]) r6
                m1.s r7 = new m1.s
                r7.<init>(r6)
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>(r3)
                r7 = r5
            L156:
                if (r7 >= r3) goto L164
                r15 = r0[r7]
                m1.A0 r15 = r15.c()
                r6.add(r15)
                int r7 = r7 + 1
                goto L156
            L164:
                m1.A0[] r0 = new p252m1.A0[r5]
                java.lang.Object[] r0 = r6.toArray(r0)
                m1.A0[] r0 = (p252m1.A0[]) r0
                int r6 = r0.length
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r6)
                m1.A0[] r0 = (p252m1.A0[]) r0
                m1.s r6 = new m1.s
                r6.<init>(r0)
                r0 = 9
                m1.U0[] r6 = new p252m1.U0[r0]
                r6[r5] = r13
                r6[r19] = r12
                r6[r18] = r8
                r6[r17] = r10
                r6[r3] = r1
                r6[r16] = r11
                r6[r2] = r4
                r0 = 7
                r6[r0] = r9
                r0 = 8
                r6[r0] = r14
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 9
                r0.<init>(r1)
                r2 = r5
            L199:
                if (r2 >= r1) goto L1a9
                r1 = r6[r2]
                m1.A0 r1 = r1.b()
                r0.add(r1)
                int r2 = r2 + 1
                r1 = 9
                goto L199
            L1a9:
                m1.A0[] r1 = new p252m1.A0[r5]
                java.lang.Object[] r0 = r0.toArray(r1)
                m1.A0[] r0 = (p252m1.A0[]) r0
                int r1 = r0.length
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
                m1.A0[] r0 = (p252m1.A0[]) r0
                m1.s r1 = new m1.s
                r1.<init>(r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                r1 = 9
                r0.<init>(r1)
                r2 = r5
            L1c5:
                if (r2 >= r1) goto L1d3
                r3 = r6[r2]
                m1.A0 r3 = r3.c()
                r0.add(r3)
                int r2 = r2 + 1
                goto L1c5
            L1d3:
                m1.A0[] r1 = new p252m1.A0[r5]
                java.lang.Object[] r0 = r0.toArray(r1)
                m1.A0[] r0 = (p252m1.A0[]) r0
                int r1 = r0.length
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
                m1.A0[] r0 = (p252m1.A0[]) r0
                m1.s r1 = new m1.s
                r1.<init>(r0)
                return
        }
    }

    static {
            m1.U0$a r0 = m1.U0.a.f64918a
            p252m1.U0.f64917a = r0
            return
    }

    p252m1.A0 b();

    p252m1.A0 c();
}

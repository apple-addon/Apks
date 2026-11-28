package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W0.c f24685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W0.c f24686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W0.c f24687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f24688d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends W0.g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final W0.o f24689e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final W0.o f24690f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float[] f24691g;

        public a(W0.o r9, W0.o r10) {
                r8 = this;
                r0 = 3
                r1 = 0
                r8.<init>(r10, r9, r10, r1)
                r8.f24689e = r9
                r8.f24690f = r10
                W0.q r1 = r10.f24705d
                W0.q r2 = r9.f24705d
                boolean r1 = W0.d.c(r2, r1)
                float[] r9 = r9.f24710i
                float[] r3 = r10.f24711j
                if (r1 == 0) goto L1c
                float[] r9 = W0.d.f(r3, r9)
                goto L5c
            L1c:
                float[] r1 = r2.a()
                W0.q r4 = r10.f24705d
                float[] r5 = r4.a()
                W0.q r6 = W0.j.f24694b
                boolean r2 = W0.d.c(r2, r6)
                W0.a$a r7 = W0.a.f24652b
                float[] r7 = r7.f24653a
                if (r2 != 0) goto L3f
                float[] r2 = new float[r0]
                r2 = {x0060: FILL_ARRAY_DATA , data: [1064752793, 1065353216, 1062420357} // fill-array
                float[] r1 = W0.d.b(r7, r1, r2)
                float[] r9 = W0.d.f(r1, r9)
            L3f:
                boolean r1 = W0.d.c(r4, r6)
                if (r1 != 0) goto L58
                float[] r0 = new float[r0]
                r0 = {x006a: FILL_ARRAY_DATA , data: [1064752793, 1065353216, 1062420357} // fill-array
                float[] r0 = W0.d.b(r7, r5, r0)
                float[] r10 = r10.f24710i
                float[] r10 = W0.d.f(r0, r10)
                float[] r3 = W0.d.e(r10)
            L58:
                float[] r9 = W0.d.f(r3, r9)
            L5c:
                r8.f24691g = r9
                return
        }

        @Override // W0.g
        public final long a(long r7) {
                r6 = this;
                float r0 = V0.C2558y.h(r7)
                float r1 = V0.C2558y.g(r7)
                float r2 = V0.C2558y.e(r7)
                float r7 = V0.C2558y.d(r7)
                W0.o r8 = r6.f24689e
                double r3 = (double) r0
                J4.L0 r8 = r8.f24716p
                double r3 = r8.h(r3)
                float r0 = (float) r3
                double r3 = (double) r1
                double r3 = r8.h(r3)
                float r1 = (float) r3
                double r2 = (double) r2
                double r2 = r8.h(r2)
                float r8 = (float) r2
                float[] r2 = r6.f24691g
                r3 = 0
                r3 = r2[r3]
                float r3 = r3 * r0
                r4 = 3
                r4 = r2[r4]
                float r4 = r4 * r1
                float r4 = r4 + r3
                r3 = 6
                r3 = r2[r3]
                float r3 = r3 * r8
                float r3 = r3 + r4
                r4 = 1
                r4 = r2[r4]
                float r4 = r4 * r0
                r5 = 4
                r5 = r2[r5]
                float r5 = r5 * r1
                float r5 = r5 + r4
                r4 = 7
                r4 = r2[r4]
                float r4 = r4 * r8
                float r4 = r4 + r5
                r5 = 2
                r5 = r2[r5]
                float r5 = r5 * r0
                r0 = 5
                r0 = r2[r0]
                float r0 = r0 * r1
                float r0 = r0 + r5
                r1 = 8
                r1 = r2[r1]
                float r1 = r1 * r8
                float r1 = r1 + r0
                W0.o r6 = r6.f24690f
                J4.K0 r8 = r6.f24713m
                double r2 = (double) r3
                double r2 = r8.h(r2)
                float r8 = (float) r2
                double r2 = (double) r4
                J4.K0 r0 = r6.f24713m
                double r2 = r0.h(r2)
                float r2 = (float) r2
                double r3 = (double) r1
                double r0 = r0.h(r3)
                float r0 = (float) r0
                long r6 = F3.m.b(r8, r2, r0, r7, r6)
                return r6
        }
    }

    public g(W0.c r11, W0.c r12, int r13) {
            r10 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            r3 = 3
            long r4 = r11.f24660b
            long r6 = W0.b.f24654a
            boolean r4 = W0.b.a(r4, r6)
            if (r4 == 0) goto L13
            W0.c r4 = W0.d.a(r11)
            goto L14
        L13:
            r4 = r11
        L14:
            long r8 = r12.f24660b
            boolean r5 = W0.b.a(r8, r6)
            if (r5 == 0) goto L21
            W0.c r5 = W0.d.a(r12)
            goto L22
        L21:
            r5 = r12
        L22:
            if (r13 != r3) goto L69
            long r8 = r11.f24660b
            boolean r13 = W0.b.a(r8, r6)
            long r8 = r12.f24660b
            boolean r6 = W0.b.a(r8, r6)
            if (r13 == 0) goto L35
            if (r6 == 0) goto L35
            goto L69
        L35:
            if (r13 != 0) goto L39
            if (r6 == 0) goto L69
        L39:
            if (r13 == 0) goto L3c
            goto L3d
        L3c:
            r11 = r12
        L3d:
            W0.o r11 = (W0.o) r11
            float[] r7 = W0.j.f24697e
            W0.q r11 = r11.f24705d
            if (r13 == 0) goto L4a
            float[] r13 = r11.a()
            goto L4b
        L4a:
            r13 = r7
        L4b:
            if (r6 == 0) goto L51
            float[] r7 = r11.a()
        L51:
            r11 = r13[r2]
            r6 = r7[r2]
            float r11 = r11 / r6
            r6 = r13[r1]
            r8 = r7[r1]
            float r6 = r6 / r8
            r13 = r13[r0]
            r7 = r7[r0]
            float r13 = r13 / r7
            float[] r3 = new float[r3]
            r3[r2] = r11
            r3[r1] = r6
            r3[r0] = r13
            goto L6a
        L69:
            r3 = 0
        L6a:
            r10.<init>(r12, r4, r5, r3)
            return
    }

    public g(W0.c r1, W0.c r2, W0.c r3, float[] r4) {
            r0 = this;
            r0.<init>()
            r0.f24685a = r1
            r0.f24686b = r2
            r0.f24687c = r3
            r0.f24688d = r4
            return
    }

    public long a(long r10) {
            r9 = this;
            float r0 = V0.C2558y.h(r10)
            float r1 = V0.C2558y.g(r10)
            float r2 = V0.C2558y.e(r10)
            float r7 = V0.C2558y.d(r10)
            W0.c r10 = r9.f24686b
            long r3 = r10.e(r0, r1, r2)
            r11 = 32
            long r5 = r3 >> r11
            int r11 = (int) r5
            float r11 = java.lang.Float.intBitsToFloat(r11)
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r10 = r10.g(r0, r1, r2)
            float[] r0 = r9.f24688d
            if (r0 == 0) goto L3e
            r1 = 0
            r1 = r0[r1]
            float r11 = r11 * r1
            r1 = 1
            r1 = r0[r1]
            float r3 = r3 * r1
            r1 = 2
            r0 = r0[r1]
            float r10 = r10 * r0
        L3e:
            r6 = r10
            r4 = r11
            r5 = r3
            W0.c r3 = r9.f24687c
            W0.c r8 = r9.f24685a
            long r9 = r3.h(r4, r5, r6, r7, r8)
            return r9
    }
}

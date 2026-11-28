package V4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V4.a.C0243a f23454f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f23455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f23456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f23457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V4.b.c[] f23458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f23459e;

    /* JADX INFO: renamed from: V4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0243a implements java.util.Comparator<V4.a.b> {
        @Override // java.util.Comparator
        public final int compare(V4.a.b r1, V4.a.b r2) {
                r0 = this;
                V4.a$b r1 = (V4.a.b) r1
                V4.a$b r2 = (V4.a.b) r2
                int r0 = r2.b()
                int r1 = r1.b()
                int r0 = r0 - r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f23463d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f23464e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23465f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f23466g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f23467h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f23468i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ V4.a f23469j;

        public b(V4.a r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f23469j = r1
                r0.f23460a = r2
                r0.f23461b = r3
                r0.a()
                return
        }

        public final void a() {
                r13 = this;
                V4.a r0 = r13.f23469j
                int[] r1 = r0.f23455a
                int[] r0 = r0.f23456b
                int r2 = r13.f23460a
                r3 = 2147483647(0x7fffffff, float:NaN)
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = 0
                r6 = r4
                r7 = r6
                r8 = r7
                r9 = r5
                r4 = r3
                r5 = r4
            L14:
                int r10 = r13.f23461b
                if (r2 > r10) goto L3c
                r10 = r1[r2]
                r11 = r0[r10]
                int r9 = r9 + r11
                int r11 = r10 >> 10
                r11 = r11 & 31
                int r12 = r10 >> 5
                r12 = r12 & 31
                r10 = r10 & 31
                if (r11 <= r6) goto L2a
                r6 = r11
            L2a:
                if (r11 >= r3) goto L2d
                r3 = r11
            L2d:
                if (r12 <= r7) goto L30
                r7 = r12
            L30:
                if (r12 >= r4) goto L33
                r4 = r12
            L33:
                if (r10 <= r8) goto L36
                r8 = r10
            L36:
                if (r10 >= r5) goto L39
                r5 = r10
            L39:
                int r2 = r2 + 1
                goto L14
            L3c:
                r13.f23463d = r3
                r13.f23464e = r6
                r13.f23465f = r4
                r13.f23466g = r7
                r13.f23467h = r5
                r13.f23468i = r8
                r13.f23462c = r9
                return
        }

        public final int b() {
                r3 = this;
                int r0 = r3.f23464e
                int r1 = r3.f23463d
                int r0 = r0 - r1
                int r0 = r0 + 1
                int r1 = r3.f23466g
                int r2 = r3.f23465f
                int r1 = r1 - r2
                int r1 = r1 + 1
                int r1 = r1 * r0
                int r0 = r3.f23468i
                int r3 = r3.f23467h
                int r0 = r0 - r3
                int r0 = r0 + 1
                int r0 = r0 * r1
                return r0
        }
    }

    static {
            V4.a$a r0 = new V4.a$a
            r0.<init>()
            V4.a.f23454f = r0
            return
    }

    public a(int[] r19, int r20, V4.b.c[] r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = 5
            r4 = 1
            r0.<init>()
            r5 = 3
            float[] r5 = new float[r5]
            r0.f23459e = r5
            r5 = r21
            r0.f23458d = r5
            r5 = 32768(0x8000, float:4.5918E-41)
            int[] r6 = new int[r5]
            r0.f23456b = r6
            r7 = 0
            r8 = r7
        L1d:
            int r9 = r1.length
            r10 = 8
            if (r8 >= r9) goto L4b
            r9 = r1[r8]
            int r11 = android.graphics.Color.red(r9)
            int r11 = b(r11, r10, r3)
            int r12 = android.graphics.Color.green(r9)
            int r12 = b(r12, r10, r3)
            int r9 = android.graphics.Color.blue(r9)
            int r9 = b(r9, r10, r3)
            int r10 = r11 << 10
            int r11 = r12 << 5
            r10 = r10 | r11
            r9 = r9 | r10
            r1[r8] = r9
            r10 = r6[r9]
            int r10 = r10 + r4
            r6[r9] = r10
            int r8 = r8 + r4
            goto L1d
        L4b:
            r1 = r7
            r8 = r1
        L4d:
            if (r1 >= r5) goto L9f
            r9 = r6[r1]
            if (r9 <= 0) goto L98
            int r9 = r1 >> 10
            r9 = r9 & 31
            int r11 = r1 >> 5
            r11 = r11 & 31
            r12 = r1 & 31
            int r9 = b(r9, r3, r10)
            int r11 = b(r11, r3, r10)
            int r12 = b(r12, r3, r10)
            int r9 = android.graphics.Color.rgb(r9, r11, r12)
            java.lang.ThreadLocal<double[]> r11 = p272n2.a.f65668a
            int r11 = android.graphics.Color.red(r9)
            int r12 = android.graphics.Color.green(r9)
            int r9 = android.graphics.Color.blue(r9)
            float[] r13 = r0.f23459e
            p272n2.a.a(r11, r12, r9, r13)
            V4.b$c[] r9 = r0.f23458d
            if (r9 == 0) goto L98
            int r11 = r9.length
            if (r11 <= 0) goto L98
            int r11 = r9.length
            r12 = r7
        L89:
            if (r12 >= r11) goto L98
            r14 = r9[r12]
            boolean r14 = r14.a(r13)
            if (r14 != 0) goto L96
            r6[r1] = r7
            goto L98
        L96:
            int r12 = r12 + r4
            goto L89
        L98:
            r9 = r6[r1]
            if (r9 <= 0) goto L9d
            int r8 = r8 + r4
        L9d:
            int r1 = r1 + r4
            goto L4d
        L9f:
            int[] r1 = new int[r8]
            r0.f23455a = r1
            r9 = r7
            r11 = r9
        La5:
            if (r9 >= r5) goto Lb2
            r12 = r6[r9]
            if (r12 <= 0) goto Lb0
            int r12 = r11 + 1
            r1[r11] = r9
            r11 = r12
        Lb0:
            int r9 = r9 + r4
            goto La5
        Lb2:
            if (r8 > r2) goto Le8
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f23457c = r2
        Lbb:
            if (r7 >= r8) goto Le7
            r2 = r1[r7]
            java.util.ArrayList r5 = r0.f23457c
            V4.b$d r9 = new V4.b$d
            int r11 = r2 >> 10
            r11 = r11 & 31
            int r12 = r2 >> 5
            r12 = r12 & 31
            r13 = r2 & 31
            int r11 = b(r11, r3, r10)
            int r12 = b(r12, r3, r10)
            int r13 = b(r13, r3, r10)
            int r11 = android.graphics.Color.rgb(r11, r12, r13)
            r2 = r6[r2]
            r9.<init>(r11, r2)
            r5.add(r9)
            int r7 = r7 + r4
            goto Lbb
        Le7:
            return
        Le8:
            java.util.PriorityQueue r1 = new java.util.PriorityQueue
            V4.a$a r5 = V4.a.f23454f
            r1.<init>(r2, r5)
            V4.a$b r5 = new V4.a$b
            int[] r6 = r0.f23455a
            int r6 = r6.length
            int r6 = r6 - r4
            r5.<init>(r0, r7, r6)
            r1.offer(r5)
        Lfb:
            int r5 = r1.size()
            if (r5 >= r2) goto L188
            java.lang.Object r5 = r1.poll()
            V4.a$b r5 = (V4.a.b) r5
            if (r5 == 0) goto L188
            int r6 = r5.f23461b
            int r8 = r6 + 1
            int r9 = r5.f23460a
            int r8 = r8 - r9
            if (r8 <= r4) goto L188
            int r8 = r6 + 1
            int r8 = r8 - r9
            if (r8 <= r4) goto L180
            int r8 = r5.f23464e
            int r11 = r5.f23463d
            int r8 = r8 - r11
            int r11 = r5.f23466g
            int r12 = r5.f23465f
            int r11 = r11 - r12
            int r12 = r5.f23468i
            int r13 = r5.f23467h
            int r12 = r12 - r13
            if (r8 < r11) goto L12c
            if (r8 < r12) goto L12c
            r8 = -3
            goto L133
        L12c:
            if (r11 < r8) goto L132
            if (r11 < r12) goto L132
            r8 = -2
            goto L133
        L132:
            r8 = -1
        L133:
            V4.a r11 = r5.f23469j
            int[] r12 = r11.f23455a
            a(r8, r12, r9, r6)
            int r6 = r5.f23461b
            int r6 = r6 + r4
            java.util.Arrays.sort(r12, r9, r6)
            int r6 = r5.f23461b
            a(r8, r12, r9, r6)
            int r6 = r5.f23462c
            int r6 = r6 / 2
            r13 = r7
            r8 = r9
        L14b:
            int r14 = r5.f23461b
            if (r8 > r14) goto L166
            r15 = r12[r8]
            r16 = r4
            int[] r4 = r11.f23456b
            r4 = r4[r15]
            int r13 = r13 + r4
            if (r13 < r6) goto L161
            int r14 = r14 + (-1)
            int r9 = java.lang.Math.min(r14, r8)
            goto L168
        L161:
            int r8 = r8 + 1
            r4 = r16
            goto L14b
        L166:
            r16 = r4
        L168:
            V4.a$b r4 = new V4.a$b
            int r6 = r9 + 1
            int r8 = r5.f23461b
            r4.<init>(r11, r6, r8)
            r5.f23461b = r9
            r5.a()
            r1.offer(r4)
            r1.offer(r5)
            r4 = r16
            goto Lfb
        L180:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Can not split a box with only 1 color"
            r0.<init>(r1)
            throw r0
        L188:
            r16 = r4
            java.util.ArrayList r2 = new java.util.ArrayList
            int r4 = r1.size()
            r2.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L197:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L216
            java.lang.Object r4 = r1.next()
            V4.a$b r4 = (V4.a.b) r4
            V4.a r5 = r4.f23469j
            int[] r6 = r5.f23455a
            int r8 = r4.f23460a
            r9 = r7
            r11 = r9
            r12 = r11
            r13 = r12
        L1ad:
            int r14 = r4.f23461b
            if (r8 > r14) goto L1cf
            r14 = r6[r8]
            int[] r15 = r5.f23456b
            r15 = r15[r14]
            int r11 = r11 + r15
            int r17 = r14 >> 10
            r17 = r17 & 31
            int r17 = r17 * r15
            int r9 = r17 + r9
            int r17 = r14 >> 5
            r17 = r17 & 31
            int r17 = r17 * r15
            int r12 = r17 + r12
            r14 = r14 & 31
            int r15 = r15 * r14
            int r13 = r13 + r15
            int r8 = r8 + 1
            goto L1ad
        L1cf:
            float r4 = (float) r9
            float r5 = (float) r11
            float r4 = r4 / r5
            int r4 = java.lang.Math.round(r4)
            float r6 = (float) r12
            float r6 = r6 / r5
            int r6 = java.lang.Math.round(r6)
            float r8 = (float) r13
            float r8 = r8 / r5
            int r5 = java.lang.Math.round(r8)
            V4.b$d r8 = new V4.b$d
            int r4 = b(r4, r3, r10)
            int r6 = b(r6, r3, r10)
            int r5 = b(r5, r3, r10)
            int r4 = android.graphics.Color.rgb(r4, r6, r5)
            r8.<init>(r4, r11)
            float[] r4 = r8.b()
            V4.b$c[] r5 = r0.f23458d
            if (r5 == 0) goto L212
            int r6 = r5.length
            if (r6 <= 0) goto L212
            int r6 = r5.length
            r9 = r7
        L204:
            if (r9 >= r6) goto L212
            r11 = r5[r9]
            boolean r11 = r11.a(r4)
            if (r11 != 0) goto L20f
            goto L197
        L20f:
            int r9 = r9 + 1
            goto L204
        L212:
            r2.add(r8)
            goto L197
        L216:
            r0.f23457c = r2
            return
    }

    public static void a(int r2, int[] r3, int r4, int r5) {
            r0 = -2
            if (r2 == r0) goto L20
            r0 = -1
            if (r2 == r0) goto L7
            goto L39
        L7:
            if (r4 > r5) goto L39
            r2 = r3[r4]
            r0 = r2 & 31
            int r0 = r0 << 10
            int r1 = r2 >> 5
            r1 = r1 & 31
            int r1 = r1 << 5
            r0 = r0 | r1
            int r2 = r2 >> 10
            r2 = r2 & 31
            r2 = r2 | r0
            r3[r4] = r2
            int r4 = r4 + 1
            goto L7
        L20:
            if (r4 > r5) goto L39
            r2 = r3[r4]
            int r0 = r2 >> 5
            r0 = r0 & 31
            int r0 = r0 << 10
            int r1 = r2 >> 10
            r1 = r1 & 31
            int r1 = r1 << 5
            r0 = r0 | r1
            r2 = r2 & 31
            r2 = r2 | r0
            r3[r4] = r2
            int r4 = r4 + 1
            goto L20
        L39:
            return
    }

    public static int b(int r0, int r1, int r2) {
            if (r2 <= r1) goto L6
            int r1 = r2 - r1
            int r0 = r0 << r1
            goto L8
        L6:
            int r1 = r1 - r2
            int r0 = r0 >> r1
        L8:
            r1 = 1
            int r2 = r1 << r2
            int r2 = r2 - r1
            r0 = r0 & r2
            return r0
    }
}

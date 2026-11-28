package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.recyclerview.widget.m.a f33459a = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Comparator<androidx.recyclerview.widget.m.c> {
        @Override // java.util.Comparator
        public final int compare(androidx.recyclerview.widget.m.c r1, androidx.recyclerview.widget.m.c r2) {
                r0 = this;
                androidx.recyclerview.widget.m$c r1 = (androidx.recyclerview.widget.m.c) r1
                androidx.recyclerview.widget.m$c r2 = (androidx.recyclerview.widget.m.c) r2
                int r0 = r1.f33460a
                int r1 = r2.f33460a
                int r0 = r0 - r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract boolean a(int r1, int r2);

        public abstract boolean b(int r1, int r2);

        public java.lang.Object c(int r1, int r2) {
                r0 = this;
                r0 = 0
                return r0
        }

        public abstract int d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f33461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f33462c;

        public c(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f33460a = r1
                r0.f33461b = r2
                r0.f33462c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f33463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f33464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f33465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.recyclerview.widget.m.b f33466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f33467e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f33468f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f33469g;

        public d(androidx.recyclerview.widget.m.b r10, java.util.ArrayList r11, int[] r12, int[] r13) {
                r9 = this;
                r9.<init>()
                r9.f33463a = r11
                r9.f33464b = r12
                r9.f33465c = r13
                r0 = 0
                java.util.Arrays.fill(r12, r0)
                java.util.Arrays.fill(r13, r0)
                r9.f33466d = r10
                int r12 = r10.e()
                r9.f33467e = r12
                int r10 = r10.d()
                r9.f33468f = r10
                r13 = 1
                r9.f33469g = r13
                boolean r1 = r11.isEmpty()
                if (r1 == 0) goto L29
                r1 = 0
                goto L2f
            L29:
                java.lang.Object r1 = r11.get(r0)
                androidx.recyclerview.widget.m$c r1 = (androidx.recyclerview.widget.m.c) r1
            L2f:
                if (r1 == 0) goto L39
                int r2 = r1.f33460a
                if (r2 != 0) goto L39
                int r1 = r1.f33461b
                if (r1 == 0) goto L41
            L39:
                androidx.recyclerview.widget.m$c r1 = new androidx.recyclerview.widget.m$c
                r1.<init>(r0, r0, r0)
                r11.add(r0, r1)
            L41:
                androidx.recyclerview.widget.m$c r1 = new androidx.recyclerview.widget.m$c
                r1.<init>(r12, r10, r0)
                r11.add(r1)
                java.util.Iterator r10 = r11.iterator()
            L4d:
                boolean r12 = r10.hasNext()
                int[] r1 = r9.f33465c
                int[] r2 = r9.f33464b
                androidx.recyclerview.widget.m$b r3 = r9.f33466d
                if (r12 == 0) goto L80
                java.lang.Object r12 = r10.next()
                androidx.recyclerview.widget.m$c r12 = (androidx.recyclerview.widget.m.c) r12
                r4 = r0
            L60:
                int r5 = r12.f33462c
                if (r4 >= r5) goto L4d
                int r5 = r12.f33460a
                int r5 = r5 + r4
                int r6 = r12.f33461b
                int r6 = r6 + r4
                boolean r7 = r3.a(r5, r6)
                if (r7 == 0) goto L72
                r7 = r13
                goto L73
            L72:
                r7 = 2
            L73:
                int r8 = r6 << 4
                r8 = r8 | r7
                r2[r5] = r8
                int r5 = r5 << 4
                r5 = r5 | r7
                r1[r6] = r5
                int r4 = r4 + 1
                goto L60
            L80:
                boolean r9 = r9.f33469g
                if (r9 == 0) goto Lde
                java.util.Iterator r9 = r11.iterator()
                r10 = r0
            L89:
                boolean r12 = r9.hasNext()
                if (r12 == 0) goto Lde
                java.lang.Object r12 = r9.next()
                androidx.recyclerview.widget.m$c r12 = (androidx.recyclerview.widget.m.c) r12
            L95:
                int r13 = r12.f33460a
                if (r10 >= r13) goto Lda
                r13 = r2[r10]
                if (r13 != 0) goto Ld7
                int r13 = r11.size()
                r4 = r0
                r5 = r4
            La3:
                if (r4 >= r13) goto Ld7
                java.lang.Object r6 = r11.get(r4)
                androidx.recyclerview.widget.m$c r6 = (androidx.recyclerview.widget.m.c) r6
            Lab:
                int r7 = r6.f33461b
                if (r5 >= r7) goto Ld1
                r7 = r1[r5]
                if (r7 != 0) goto Lce
                boolean r7 = r3.b(r10, r5)
                if (r7 == 0) goto Lce
                boolean r13 = r3.a(r10, r5)
                if (r13 == 0) goto Lc2
                r13 = 8
                goto Lc3
            Lc2:
                r13 = 4
            Lc3:
                int r4 = r5 << 4
                r4 = r4 | r13
                r2[r10] = r4
                int r4 = r10 << 4
                r13 = r13 | r4
                r1[r5] = r13
                goto Ld7
            Lce:
                int r5 = r5 + 1
                goto Lab
            Ld1:
                int r5 = r6.f33462c
                int r5 = r5 + r7
                int r4 = r4 + 1
                goto La3
            Ld7:
                int r10 = r10 + 1
                goto L95
            Lda:
                int r10 = r12.f33462c
                int r10 = r10 + r13
                goto L89
            Lde:
                return
        }

        public static androidx.recyclerview.widget.m.f c(java.util.ArrayDeque r2, int r3, boolean r4) {
                java.util.Iterator r2 = r2.iterator()
            L4:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = r2.next()
                androidx.recyclerview.widget.m$f r0 = (androidx.recyclerview.widget.m.f) r0
                int r1 = r0.f33470a
                if (r1 != r3) goto L4
                boolean r1 = r0.f33472c
                if (r1 != r4) goto L4
                r2.remove()
                goto L1d
            L1c:
                r0 = 0
            L1d:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L39
                java.lang.Object r3 = r2.next()
                androidx.recyclerview.widget.m$f r3 = (androidx.recyclerview.widget.m.f) r3
                if (r4 == 0) goto L32
                int r1 = r3.f33471b
                int r1 = r1 + (-1)
                r3.f33471b = r1
                goto L1d
            L32:
                int r1 = r3.f33471b
                int r1 = r1 + 1
                r3.f33471b = r1
                goto L1d
            L39:
                return r0
        }

        public final int a(int r4) {
                r3 = this;
                int r0 = r3.f33467e
                if (r4 < 0) goto L13
                if (r4 >= r0) goto L13
                int[] r3 = r3.f33464b
                r3 = r3[r4]
                r4 = r3 & 15
                if (r4 != 0) goto L10
                r3 = -1
                return r3
            L10:
                int r3 = r3 >> 4
                return r3
            L13:
                java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
                java.lang.String r1 = "Index out of bounds - passed position = "
                java.lang.String r2 = ", old list size = "
                java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
                r3.<init>(r4)
                throw r3
        }

        public final void b(p073d5.b r19) {
                r18 = this;
                r0 = r18
                r1 = r19
                boolean r2 = r1 instanceof p073d5.a
                if (r2 == 0) goto Lb
                d5.a r1 = (p073d5.a) r1
                goto L11
            Lb:
                d5.a r2 = new d5.a
                r2.<init>(r1)
                r1 = r2
            L11:
                java.util.ArrayDeque r2 = new java.util.ArrayDeque
                r2.<init>()
                java.util.ArrayList r3 = r0.f33463a
                int r4 = r3.size()
                r5 = 1
                int r4 = r4 - r5
                int r6 = r0.f33467e
                int r7 = r0.f33468f
                r8 = r7
                r7 = r6
            L24:
                if (r4 < 0) goto Lf8
                java.lang.Object r9 = r3.get(r4)
                androidx.recyclerview.widget.m$c r9 = (androidx.recyclerview.widget.m.c) r9
                int r10 = r9.f33460a
                int r11 = r9.f33462c
                int r10 = r10 + r11
                int r12 = r9.f33461b
                int r13 = r12 + r11
            L35:
                int[] r14 = r0.f33464b
                androidx.recyclerview.widget.m$b r15 = r0.f33466d
                r19 = r5
                r5 = 0
                if (r7 <= r10) goto L85
                int r7 = r7 + (-1)
                r14 = r14[r7]
                r16 = r14 & 12
                if (r16 == 0) goto L78
                r16 = r3
                int r3 = r14 >> 4
                androidx.recyclerview.widget.m$f r5 = c(r2, r3, r5)
                if (r5 == 0) goto L6a
                int r5 = r5.f33471b
                int r5 = r6 - r5
                int r5 = r5 + (-1)
                r1.e(r7, r5)
                r14 = r14 & 4
                if (r14 == 0) goto L67
                java.lang.Object r3 = r15.c(r7, r3)
                r14 = r19
                r1.d(r5, r14, r3)
                goto L81
            L67:
                r14 = r19
                goto L81
            L6a:
                r14 = r19
                androidx.recyclerview.widget.m$f r3 = new androidx.recyclerview.widget.m$f
                int r5 = r6 - r7
                int r5 = r5 - r14
                r3.<init>(r7, r5, r14)
                r2.add(r3)
                goto L81
            L78:
                r14 = r19
                r16 = r3
                r1.b(r7, r14)
                int r6 = r6 + (-1)
            L81:
                r3 = r16
                r5 = 1
                goto L35
            L85:
                r16 = r3
            L87:
                if (r8 <= r13) goto Lcd
                int r8 = r8 + (-1)
                int[] r3 = r0.f33465c
                r3 = r3[r8]
                r10 = r3 & 12
                if (r10 == 0) goto Lc0
                int r10 = r3 >> 4
                r5 = 1
                androidx.recyclerview.widget.m$f r0 = c(r2, r10, r5)
                if (r0 != 0) goto Laa
                androidx.recyclerview.widget.m$f r0 = new androidx.recyclerview.widget.m$f
                int r3 = r6 - r7
                r10 = 0
                r0.<init>(r8, r3, r10)
                r2.add(r0)
                r17 = r10
                goto Lc8
            Laa:
                r17 = 0
                int r0 = r0.f33471b
                int r0 = r6 - r0
                int r0 = r0 - r5
                r1.e(r0, r7)
                r0 = r3 & 4
                if (r0 == 0) goto Lc8
                java.lang.Object r0 = r15.c(r10, r8)
                r1.d(r7, r5, r0)
                goto Lc8
            Lc0:
                r17 = r5
                r5 = 1
                r1.a(r7, r5)
                int r6 = r6 + 1
            Lc8:
                r0 = r18
                r5 = r17
                goto L87
            Lcd:
                r17 = r5
                int r7 = r9.f33460a
                r0 = r7
                r3 = r12
            Ld3:
                if (r5 >= r11) goto Led
                r8 = r14[r0]
                r8 = r8 & 15
                r9 = 2
                if (r8 != r9) goto Le5
                java.lang.Object r8 = r15.c(r0, r3)
                r9 = 1
                r1.d(r0, r9, r8)
                goto Le6
            Le5:
                r9 = 1
            Le6:
                int r0 = r0 + 1
                int r3 = r3 + 1
                int r5 = r5 + 1
                goto Ld3
            Led:
                r9 = 1
                int r4 = r4 + (-1)
                r0 = r18
                r5 = r9
                r8 = r12
                r3 = r16
                goto L24
            Lf8:
                r1.c()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<T> {
        public e() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract boolean a(T r1, T r2);

        public abstract boolean b(T r1, T r2);

        public java.lang.Object c(T r1, T r2) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f33472c;

        public f(int r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f33470a = r1
                r0.f33471b = r2
                r0.f33472c = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33476d;

        public g() {
                r0 = this;
                r0.<init>()
                return
        }

        public final int a() {
                r1 = this;
                int r0 = r1.f33476d
                int r1 = r1.f33475c
                int r0 = r0 - r1
                return r0
        }

        public final int b() {
                r1 = this;
                int r0 = r1.f33474b
                int r1 = r1.f33473a
                int r0 = r0 - r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33480d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33481e;

        public final int a() {
                r2 = this;
                int r0 = r2.f33479c
                int r1 = r2.f33477a
                int r0 = r0 - r1
                int r1 = r2.f33480d
                int r2 = r2.f33478b
                int r1 = r1 - r2
                int r2 = java.lang.Math.min(r0, r1)
                return r2
        }
    }

    static {
            androidx.recyclerview.widget.m$a r0 = new androidx.recyclerview.widget.m$a
            r0.<init>()
            androidx.recyclerview.widget.m.f33459a = r0
            return
    }

    public static androidx.recyclerview.widget.m.d a(androidx.recyclerview.widget.m.b r22) {
            r0 = r22
            int r1 = r0.e()
            int r2 = r0.d()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            androidx.recyclerview.widget.m$g r5 = new androidx.recyclerview.widget.m$g
            r5.<init>()
            r6 = 0
            r5.f33473a = r6
            r5.f33474b = r1
            r5.f33475c = r6
            r5.f33476d = r2
            r4.add(r5)
            int r1 = r1 + r2
            r2 = 1
            int r1 = r1 + r2
            int r1 = r1 / 2
            int r1 = r1 * 2
            int r1 = r1 + r2
            int[] r5 = new int[r1]
            int r7 = r1 / 2
            int[] r1 = new int[r1]
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L38:
            boolean r9 = r4.isEmpty()
            if (r9 != 0) goto L270
            int r9 = r4.size()
            int r9 = r9 - r2
            java.lang.Object r9 = r4.remove(r9)
            androidx.recyclerview.widget.m$g r9 = (androidx.recyclerview.widget.m.g) r9
            int r10 = r9.b()
            if (r10 < r2) goto L1da
            int r10 = r9.a()
            if (r10 >= r2) goto L57
            goto L1da
        L57:
            int r10 = r9.b()
            int r12 = r9.a()
            int r12 = r12 + r10
            int r12 = r12 + r2
            int r12 = r12 / 2
            int r10 = r9.f33473a
            int r13 = r2 + r7
            r5[r13] = r10
            int r10 = r9.f33474b
            r1[r13] = r10
            r10 = r6
        L6e:
            if (r10 >= r12) goto L1da
            int r13 = r9.b()
            int r14 = r9.a()
            int r13 = r13 - r14
            int r13 = java.lang.Math.abs(r13)
            int r13 = r13 % 2
            if (r13 != r2) goto L83
            r13 = r2
            goto L84
        L83:
            r13 = r6
        L84:
            int r14 = r9.b()
            int r15 = r9.a()
            int r14 = r14 - r15
            int r15 = -r10
            r11 = r15
        L8f:
            if (r11 > r10) goto L127
            if (r11 == r15) goto Lae
            if (r11 == r10) goto La4
            int r16 = r11 + 1
            int r16 = r16 + r7
            r2 = r5[r16]
            int r16 = r11 + (-1)
            int r16 = r16 + r7
            r6 = r5[r16]
            if (r2 <= r6) goto La4
            goto Lae
        La4:
            int r2 = r11 + (-1)
            int r2 = r2 + r7
            r2 = r5[r2]
            int r6 = r2 + 1
        Lab:
            r16 = r7
            goto Lb5
        Lae:
            int r2 = r11 + 1
            int r2 = r2 + r7
            r2 = r5[r2]
            r6 = r2
            goto Lab
        Lb5:
            int r7 = r9.f33475c
            r18 = r7
            int r7 = r9.f33473a
            int r7 = r6 - r7
            int r7 = r7 + r18
            int r7 = r7 - r11
            if (r10 == 0) goto Lce
            if (r6 == r2) goto Lc5
            goto Lce
        Lc5:
            int r18 = r7 + (-1)
            r21 = r18
            r18 = r6
            r6 = r21
            goto Ld1
        Lce:
            r18 = r6
            r6 = r7
        Ld1:
            r19 = r11
            r11 = r7
            r7 = r18
            r18 = r19
            r19 = r12
        Lda:
            int r12 = r9.f33474b
            if (r7 >= r12) goto Led
            int r12 = r9.f33476d
            if (r11 >= r12) goto Led
            boolean r12 = r0.b(r7, r11)
            if (r12 == 0) goto Led
            int r7 = r7 + 1
            int r11 = r11 + 1
            goto Lda
        Led:
            int r12 = r18 + r16
            r5[r12] = r7
            if (r13 == 0) goto L118
            int r12 = r14 - r18
            r20 = r13
            int r13 = r15 + 1
            if (r12 < r13) goto L116
            int r13 = r10 + (-1)
            if (r12 > r13) goto L116
            int r12 = r12 + r16
            r12 = r1[r12]
            if (r12 > r7) goto L116
            androidx.recyclerview.widget.m$h r12 = new androidx.recyclerview.widget.m$h
            r12.<init>()
            r12.f33477a = r2
            r12.f33478b = r6
            r12.f33479c = r7
            r12.f33480d = r11
            r2 = 0
            r12.f33481e = r2
            goto L12d
        L116:
            r2 = 0
            goto L11b
        L118:
            r20 = r13
            goto L116
        L11b:
            int r11 = r18 + 2
            r6 = r2
            r7 = r16
            r12 = r19
            r13 = r20
            r2 = 1
            goto L8f
        L127:
            r2 = r6
            r16 = r7
            r19 = r12
            r12 = 0
        L12d:
            if (r12 == 0) goto L132
            r11 = r12
            goto L1dd
        L132:
            int r6 = r9.b()
            int r7 = r9.a()
            int r6 = r6 - r7
            int r6 = r6 % 2
            if (r6 != 0) goto L141
            r6 = 1
            goto L142
        L141:
            r6 = r2
        L142:
            int r7 = r9.b()
            int r11 = r9.a()
            int r7 = r7 - r11
            r11 = r15
        L14c:
            if (r11 > r10) goto L1cb
            if (r11 == r15) goto L16a
            if (r11 == r10) goto L161
            int r12 = r11 + 1
            int r12 = r12 + r16
            r12 = r1[r12]
            int r13 = r11 + (-1)
            int r13 = r13 + r16
            r13 = r1[r13]
            if (r12 >= r13) goto L161
            goto L16a
        L161:
            int r12 = r11 + (-1)
            int r12 = r12 + r16
            r12 = r1[r12]
            int r13 = r12 + (-1)
            goto L171
        L16a:
            int r12 = r11 + 1
            int r12 = r12 + r16
            r12 = r1[r12]
            r13 = r12
        L171:
            int r14 = r9.f33476d
            int r2 = r9.f33474b
            int r2 = r2 - r13
            int r2 = r2 - r11
            int r14 = r14 - r2
            if (r10 == 0) goto L180
            if (r13 == r12) goto L17d
            goto L180
        L17d:
            int r2 = r14 + 1
            goto L181
        L180:
            r2 = r14
        L181:
            r18 = r6
        L183:
            int r6 = r9.f33473a
            if (r13 <= r6) goto L19e
            int r6 = r9.f33475c
            if (r14 <= r6) goto L19e
            int r6 = r13 + (-1)
            r20 = r7
            int r7 = r14 + (-1)
            boolean r6 = r0.b(r6, r7)
            if (r6 == 0) goto L1a0
            int r13 = r13 + (-1)
            int r14 = r14 + (-1)
            r7 = r20
            goto L183
        L19e:
            r20 = r7
        L1a0:
            int r7 = r11 + r16
            r1[r7] = r13
            if (r18 == 0) goto L1c3
            int r7 = r20 - r11
            if (r7 < r15) goto L1c3
            if (r7 > r10) goto L1c3
            int r7 = r7 + r16
            r6 = r5[r7]
            if (r6 < r13) goto L1c3
            androidx.recyclerview.widget.m$h r6 = new androidx.recyclerview.widget.m$h
            r6.<init>()
            r6.f33477a = r13
            r6.f33478b = r14
            r6.f33479c = r12
            r6.f33480d = r2
            r2 = 1
            r6.f33481e = r2
            goto L1cc
        L1c3:
            int r11 = r11 + 2
            r6 = r18
            r7 = r20
            r2 = 0
            goto L14c
        L1cb:
            r6 = 0
        L1cc:
            if (r6 == 0) goto L1d0
            r11 = r6
            goto L1dd
        L1d0:
            int r10 = r10 + 1
            r7 = r16
            r12 = r19
            r2 = 1
            r6 = 0
            goto L6e
        L1da:
            r16 = r7
            r11 = 0
        L1dd:
            if (r11 == 0) goto L264
            int r2 = r11.a()
            if (r2 <= 0) goto L221
            int r2 = r11.f33480d
            int r6 = r11.f33478b
            int r2 = r2 - r6
            int r7 = r11.f33479c
            int r10 = r11.f33477a
            int r7 = r7 - r10
            if (r2 == r7) goto L219
            boolean r12 = r11.f33481e
            if (r12 == 0) goto L1ff
            androidx.recyclerview.widget.m$c r2 = new androidx.recyclerview.widget.m$c
            int r7 = r11.a()
            r2.<init>(r10, r6, r7)
            goto L21e
        L1ff:
            if (r2 <= r7) goto L20d
            androidx.recyclerview.widget.m$c r2 = new androidx.recyclerview.widget.m$c
            int r6 = r6 + 1
            int r7 = r11.a()
            r2.<init>(r10, r6, r7)
            goto L21e
        L20d:
            androidx.recyclerview.widget.m$c r2 = new androidx.recyclerview.widget.m$c
            int r10 = r10 + 1
            int r7 = r11.a()
            r2.<init>(r10, r6, r7)
            goto L21e
        L219:
            androidx.recyclerview.widget.m$c r2 = new androidx.recyclerview.widget.m$c
            r2.<init>(r10, r6, r7)
        L21e:
            r3.add(r2)
        L221:
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto L22f
            androidx.recyclerview.widget.m$g r2 = new androidx.recyclerview.widget.m$g
            r2.<init>()
            r17 = 1
            goto L23d
        L22f:
            int r2 = r8.size()
            r17 = 1
            int r2 = r2 + (-1)
            java.lang.Object r2 = r8.remove(r2)
            androidx.recyclerview.widget.m$g r2 = (androidx.recyclerview.widget.m.g) r2
        L23d:
            int r6 = r9.f33473a
            r2.f33473a = r6
            int r6 = r9.f33475c
            r2.f33475c = r6
            int r6 = r11.f33477a
            r2.f33474b = r6
            int r6 = r11.f33478b
            r2.f33476d = r6
            r4.add(r2)
            int r2 = r9.f33474b
            r9.f33474b = r2
            int r2 = r9.f33476d
            r9.f33476d = r2
            int r2 = r11.f33479c
            r9.f33473a = r2
            int r2 = r11.f33480d
            r9.f33475c = r2
            r4.add(r9)
            goto L269
        L264:
            r17 = 1
            r8.add(r9)
        L269:
            r7 = r16
            r2 = r17
            r6 = 0
            goto L38
        L270:
            androidx.recyclerview.widget.m$a r2 = androidx.recyclerview.widget.m.f33459a
            java.util.Collections.sort(r3, r2)
            androidx.recyclerview.widget.m$d r2 = new androidx.recyclerview.widget.m$d
            r2.<init>(r0, r3, r5, r1)
            return r2
    }
}

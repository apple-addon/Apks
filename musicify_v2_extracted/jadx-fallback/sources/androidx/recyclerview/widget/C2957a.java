package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2957a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p448w2.c f33372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.C2957a.C0398a> f33373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.C2957a.C0398a> f33374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.recyclerview.widget.C f33375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.recyclerview.widget.w f33376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33377f;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0398a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Object f33380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33381d;

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                goto L4f
            L4:
                boolean r1 = r4 instanceof androidx.recyclerview.widget.C2957a.C0398a
                if (r1 != 0) goto L9
                goto L4d
            L9:
                androidx.recyclerview.widget.a$a r4 = (androidx.recyclerview.widget.C2957a.C0398a) r4
                int r1 = r3.f33378a
                int r2 = r4.f33378a
                if (r1 == r2) goto L12
                goto L4d
            L12:
                r2 = 8
                if (r1 != r2) goto L2e
                int r1 = r3.f33381d
                int r2 = r3.f33379b
                int r1 = r1 - r2
                int r1 = java.lang.Math.abs(r1)
                if (r1 != r0) goto L2e
                int r1 = r3.f33381d
                int r2 = r4.f33379b
                if (r1 != r2) goto L2e
                int r1 = r3.f33379b
                int r2 = r4.f33381d
                if (r1 != r2) goto L2e
                goto L4f
            L2e:
                int r1 = r3.f33381d
                int r2 = r4.f33381d
                if (r1 == r2) goto L35
                goto L4d
            L35:
                int r1 = r3.f33379b
                int r2 = r4.f33379b
                if (r1 == r2) goto L3c
                goto L4d
            L3c:
                java.lang.Object r3 = r3.f33380c
                if (r3 == 0) goto L49
                java.lang.Object r4 = r4.f33380c
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L4f
                goto L4d
            L49:
                java.lang.Object r3 = r4.f33380c
                if (r3 == 0) goto L4f
            L4d:
                r3 = 0
                return r3
            L4f:
                return r0
        }

        public final int hashCode() {
                r2 = this;
                int r0 = r2.f33378a
                int r0 = r0 * 31
                int r1 = r2.f33379b
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r2 = r2.f33381d
                int r0 = r0 + r2
                return r0
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                int r1 = java.lang.System.identityHashCode(r3)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = "["
                r0.append(r1)
                int r1 = r3.f33378a
                r2 = 1
                if (r1 == r2) goto L30
                r2 = 2
                if (r1 == r2) goto L2d
                r2 = 4
                if (r1 == r2) goto L2a
                r2 = 8
                if (r1 == r2) goto L27
                java.lang.String r1 = "??"
                goto L32
            L27:
                java.lang.String r1 = "mv"
                goto L32
            L2a:
                java.lang.String r1 = "up"
                goto L32
            L2d:
                java.lang.String r1 = "rm"
                goto L32
            L30:
                java.lang.String r1 = "add"
            L32:
                r0.append(r1)
                java.lang.String r1 = ",s:"
                r0.append(r1)
                int r1 = r3.f33379b
                r0.append(r1)
                java.lang.String r1 = "c:"
                r0.append(r1)
                int r1 = r3.f33381d
                r0.append(r1)
                java.lang.String r1 = ",p:"
                r0.append(r1)
                java.lang.Object r3 = r3.f33380c
                r0.append(r3)
                java.lang.String r3 = "]"
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    public C2957a(androidx.recyclerview.widget.C r3) {
            r2 = this;
            r2.<init>()
            w2.c r0 = new w2.c
            r1 = 30
            r0.<init>(r1)
            r2.f33372a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f33373b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f33374c = r0
            r0 = 0
            r2.f33377f = r0
            r2.f33375d = r3
            androidx.recyclerview.widget.w r3 = new androidx.recyclerview.widget.w
            r3.<init>(r2)
            r2.f33376e = r3
            return
    }

    public final boolean a(int r9) {
            r8 = this;
            java.util.ArrayList<androidx.recyclerview.widget.a$a> r0 = r8.f33374c
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L3a
            java.lang.Object r4 = r0.get(r3)
            androidx.recyclerview.widget.a$a r4 = (androidx.recyclerview.widget.C2957a.C0398a) r4
            int r5 = r4.f33378a
            r6 = 8
            r7 = 1
            if (r5 != r6) goto L22
            int r4 = r4.f33381d
            int r5 = r3 + 1
            int r4 = r8.f(r4, r5)
            if (r4 != r9) goto L37
            goto L33
        L22:
            if (r5 != r7) goto L37
            int r5 = r4.f33379b
            int r4 = r4.f33381d
            int r4 = r4 + r5
        L29:
            if (r5 >= r4) goto L37
            int r6 = r3 + 1
            int r6 = r8.f(r5, r6)
            if (r6 != r9) goto L34
        L33:
            return r7
        L34:
            int r5 = r5 + 1
            goto L29
        L37:
            int r3 = r3 + 1
            goto L8
        L3a:
            return r2
    }

    public final void b() {
            r6 = this;
            java.util.ArrayList<androidx.recyclerview.widget.a$a> r0 = r6.f33374c
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            androidx.recyclerview.widget.a$a r4 = (androidx.recyclerview.widget.C2957a.C0398a) r4
            androidx.recyclerview.widget.C r5 = r6.f33375d
            r5.a(r4)
            int r3 = r3 + 1
            goto L8
        L18:
            r6.k(r0)
            r6.f33377f = r2
            return
    }

    public final void c() {
            r9 = this;
            r9.b()
            java.util.ArrayList<androidx.recyclerview.widget.a$a> r0 = r9.f33373b
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        Lb:
            if (r3 >= r1) goto L60
            java.lang.Object r4 = r0.get(r3)
            androidx.recyclerview.widget.a$a r4 = (androidx.recyclerview.widget.C2957a.C0398a) r4
            int r5 = r4.f33378a
            r6 = 1
            androidx.recyclerview.widget.C r7 = r9.f33375d
            if (r5 == r6) goto L53
            r8 = 2
            if (r5 == r8) goto L3d
            r6 = 4
            if (r5 == r6) goto L30
            r6 = 8
            if (r5 == r6) goto L25
            goto L5d
        L25:
            r7.a(r4)
            int r5 = r4.f33379b
            int r4 = r4.f33381d
            r7.e(r5, r4)
            goto L5d
        L30:
            r7.a(r4)
            int r5 = r4.f33379b
            int r6 = r4.f33381d
            java.lang.Object r4 = r4.f33380c
            r7.c(r5, r6, r4)
            goto L5d
        L3d:
            r7.a(r4)
            int r5 = r4.f33379b
            int r4 = r4.f33381d
            androidx.recyclerview.widget.RecyclerView r7 = r7.f33046a
            r7.W(r5, r4, r6)
            r7.f33148N0 = r6
            androidx.recyclerview.widget.RecyclerView$z r5 = r7.f33143K0
            int r6 = r5.f33305c
            int r6 = r6 + r4
            r5.f33305c = r6
            goto L5d
        L53:
            r7.a(r4)
            int r5 = r4.f33379b
            int r4 = r4.f33381d
            r7.d(r5, r4)
        L5d:
            int r3 = r3 + 1
            goto Lb
        L60:
            r9.k(r0)
            r9.f33377f = r2
            return
    }

    public final void d(androidx.recyclerview.widget.C2957a.C0398a r13) {
            r12 = this;
            int r0 = r13.f33378a
            r1 = 1
            if (r0 == r1) goto L89
            r2 = 8
            if (r0 == r2) goto L89
            int r2 = r13.f33379b
            int r0 = r12.l(r2, r0)
            int r2 = r13.f33379b
            int r3 = r13.f33378a
            r4 = 2
            r5 = 4
            if (r3 == r4) goto L2f
            if (r3 != r5) goto L1b
            r3 = r1
            goto L30
        L1b:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "op should be remove or update."
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r12.<init>(r13)
            throw r12
        L2f:
            r3 = 0
        L30:
            r6 = r1
            r7 = r6
        L32:
            int r8 = r13.f33381d
            r9 = 0
            if (r6 >= r8) goto L6d
            int r8 = r13.f33379b
            int r10 = r3 * r6
            int r10 = r10 + r8
            int r8 = r13.f33378a
            int r8 = r12.l(r10, r8)
            int r10 = r13.f33378a
            if (r10 == r4) goto L4e
            if (r10 == r5) goto L49
            goto L53
        L49:
            int r11 = r0 + 1
            if (r8 != r11) goto L53
            goto L50
        L4e:
            if (r8 != r0) goto L53
        L50:
            int r7 = r7 + 1
            goto L6a
        L53:
            java.lang.Object r11 = r13.f33380c
            androidx.recyclerview.widget.a$a r0 = r12.h(r10, r0, r7, r11)
            r12.e(r0, r2)
            r0.f33380c = r9
            w2.c r9 = r12.f33372a
            r9.b(r0)
            int r0 = r13.f33378a
            if (r0 != r5) goto L68
            int r2 = r2 + r7
        L68:
            r7 = r1
            r0 = r8
        L6a:
            int r6 = r6 + 1
            goto L32
        L6d:
            java.lang.Object r1 = r13.f33380c
            r13.f33380c = r9
            w2.c r3 = r12.f33372a
            r3.b(r13)
            if (r7 <= 0) goto L88
            int r13 = r13.f33378a
            androidx.recyclerview.widget.a$a r13 = r12.h(r13, r0, r7, r1)
            r12.e(r13, r2)
            r13.f33380c = r9
            w2.c r12 = r12.f33372a
            r12.b(r13)
        L88:
            return
        L89:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "should not dispatch add or move for pre layout"
            r12.<init>(r13)
            throw r12
    }

    public final void e(androidx.recyclerview.widget.C2957a.C0398a r3, int r4) {
            r2 = this;
            androidx.recyclerview.widget.C r2 = r2.f33375d
            r2.a(r3)
            int r0 = r3.f33378a
            r1 = 2
            if (r0 == r1) goto L1d
            r1 = 4
            if (r0 != r1) goto L15
            int r0 = r3.f33381d
            java.lang.Object r3 = r3.f33380c
            r2.c(r4, r0, r3)
            return
        L15:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "only remove and update ops can be dispatched in first pass"
            r2.<init>(r3)
            throw r2
        L1d:
            int r3 = r3.f33381d
            androidx.recyclerview.widget.RecyclerView r2 = r2.f33046a
            r0 = 1
            r2.W(r4, r3, r0)
            r2.f33148N0 = r0
            androidx.recyclerview.widget.RecyclerView$z r2 = r2.f33143K0
            int r4 = r2.f33305c
            int r4 = r4 + r3
            r2.f33305c = r4
            return
    }

    public final int f(int r6, int r7) {
            r5 = this;
            java.util.ArrayList<androidx.recyclerview.widget.a$a> r5 = r5.f33374c
            int r0 = r5.size()
        L6:
            if (r7 >= r0) goto L3f
            java.lang.Object r1 = r5.get(r7)
            androidx.recyclerview.widget.a$a r1 = (androidx.recyclerview.widget.C2957a.C0398a) r1
            int r2 = r1.f33378a
            r3 = 8
            if (r2 != r3) goto L26
            int r2 = r1.f33379b
            if (r2 != r6) goto L1b
            int r6 = r1.f33381d
            goto L3c
        L1b:
            if (r2 >= r6) goto L1f
            int r6 = r6 + (-1)
        L1f:
            int r1 = r1.f33381d
            if (r1 > r6) goto L3c
            int r6 = r6 + 1
            goto L3c
        L26:
            int r3 = r1.f33379b
            if (r3 > r6) goto L3c
            r4 = 2
            if (r2 != r4) goto L36
            int r1 = r1.f33381d
            int r3 = r3 + r1
            if (r6 >= r3) goto L34
            r5 = -1
            return r5
        L34:
            int r6 = r6 - r1
            goto L3c
        L36:
            r3 = 1
            if (r2 != r3) goto L3c
            int r1 = r1.f33381d
            int r6 = r6 + r1
        L3c:
            int r7 = r7 + 1
            goto L6
        L3f:
            return r6
    }

    public final boolean g() {
            r0 = this;
            java.util.ArrayList<androidx.recyclerview.widget.a$a> r0 = r0.f33373b
            int r0 = r0.size()
            if (r0 <= 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public final androidx.recyclerview.widget.C2957a.C0398a h(int r1, int r2, int r3, java.lang.Object r4) {
            r0 = this;
            w2.c r0 = r0.f33372a
            java.lang.Object r0 = r0.a()
            androidx.recyclerview.widget.a$a r0 = (androidx.recyclerview.widget.C2957a.C0398a) r0
            if (r0 != 0) goto L18
            androidx.recyclerview.widget.a$a r0 = new androidx.recyclerview.widget.a$a
            r0.<init>()
            r0.f33378a = r1
            r0.f33379b = r2
            r0.f33381d = r3
            r0.f33380c = r4
            return r0
        L18:
            r0.f33378a = r1
            r0.f33379b = r2
            r0.f33381d = r3
            r0.f33380c = r4
            return r0
    }

    public final void i(androidx.recyclerview.widget.C2957a.C0398a r4) {
            r3 = this;
            java.util.ArrayList<androidx.recyclerview.widget.a$a> r0 = r3.f33374c
            r0.add(r4)
            int r0 = r4.f33378a
            r1 = 1
            androidx.recyclerview.widget.C r3 = r3.f33375d
            if (r0 == r1) goto L49
            r2 = 2
            if (r0 == r2) goto L3c
            r1 = 4
            if (r0 == r1) goto L32
            r1 = 8
            if (r0 != r1) goto L1e
            int r0 = r4.f33379b
            int r4 = r4.f33381d
            r3.e(r0, r4)
            return
        L1e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown update op type for "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        L32:
            int r0 = r4.f33379b
            int r1 = r4.f33381d
            java.lang.Object r4 = r4.f33380c
            r3.c(r0, r1, r4)
            return
        L3c:
            int r0 = r4.f33379b
            int r4 = r4.f33381d
            androidx.recyclerview.widget.RecyclerView r3 = r3.f33046a
            r2 = 0
            r3.W(r0, r4, r2)
            r3.f33148N0 = r1
            return
        L49:
            int r0 = r4.f33379b
            int r4 = r4.f33381d
            r3.d(r0, r4)
            return
    }

    public final void j() {
            r17 = this;
            r0 = r17
            java.util.ArrayList<androidx.recyclerview.widget.a$a> r1 = r0.f33373b
            androidx.recyclerview.widget.w r2 = r0.f33376e
            r2.getClass()
        L9:
            int r3 = r1.size()
            r4 = 1
            int r3 = r3 - r4
            r6 = 0
        L10:
            r7 = -1
            r8 = 8
            if (r3 < 0) goto L26
            java.lang.Object r9 = r1.get(r3)
            androidx.recyclerview.widget.a$a r9 = (androidx.recyclerview.widget.C2957a.C0398a) r9
            int r9 = r9.f33378a
            if (r9 != r8) goto L22
            if (r6 == 0) goto L23
            goto L27
        L22:
            r6 = r4
        L23:
            int r3 = r3 + (-1)
            goto L10
        L26:
            r3 = r7
        L27:
            r6 = 0
            r9 = 4
            r10 = 2
            if (r3 == r7) goto L1c0
            int r8 = r3 + 1
            java.lang.Object r11 = r1.get(r3)
            androidx.recyclerview.widget.a$a r11 = (androidx.recyclerview.widget.C2957a.C0398a) r11
            java.lang.Object r12 = r1.get(r8)
            androidx.recyclerview.widget.a$a r12 = (androidx.recyclerview.widget.C2957a.C0398a) r12
            int r13 = r12.f33378a
            if (r13 == r4) goto L196
            androidx.recyclerview.widget.a r7 = r2.f33602a
            if (r13 == r10) goto La4
            if (r13 == r9) goto L45
            goto L9
        L45:
            int r5 = r11.f33381d
            int r10 = r12.f33379b
            if (r5 >= r10) goto L50
            int r10 = r10 + (-1)
            r12.f33379b = r10
            goto L62
        L50:
            int r13 = r12.f33381d
            int r10 = r10 + r13
            if (r5 >= r10) goto L62
            int r13 = r13 + (-1)
            r12.f33381d = r13
            int r5 = r11.f33379b
            java.lang.Object r10 = r12.f33380c
            androidx.recyclerview.widget.a$a r4 = r7.h(r9, r5, r4, r10)
            goto L63
        L62:
            r4 = r6
        L63:
            int r5 = r11.f33379b
            int r10 = r12.f33379b
            if (r5 > r10) goto L6e
            int r10 = r10 + 1
            r12.f33379b = r10
            goto L82
        L6e:
            int r13 = r12.f33381d
            int r10 = r10 + r13
            if (r5 >= r10) goto L82
            int r10 = r10 - r5
            int r5 = r5 + 1
            java.lang.Object r13 = r12.f33380c
            androidx.recyclerview.widget.a$a r5 = r7.h(r9, r5, r10, r13)
            int r9 = r12.f33381d
            int r9 = r9 - r10
            r12.f33381d = r9
            goto L83
        L82:
            r5 = r6
        L83:
            r1.set(r8, r11)
            int r8 = r12.f33381d
            if (r8 <= 0) goto L8e
            r1.set(r3, r12)
            goto L98
        L8e:
            r1.remove(r3)
            r12.f33380c = r6
            w2.c r6 = r7.f33372a
            r6.b(r12)
        L98:
            if (r4 == 0) goto L9d
            r1.add(r3, r4)
        L9d:
            if (r5 == 0) goto L9
            r1.add(r3, r5)
            goto L9
        La4:
            int r9 = r11.f33379b
            int r13 = r11.f33381d
            if (r9 >= r13) goto Lb9
            int r14 = r12.f33379b
            if (r14 != r9) goto Lb7
            int r14 = r12.f33381d
            int r9 = r13 - r9
            if (r14 != r9) goto Lb7
            r5 = r4
        Lb5:
            r9 = 0
            goto Lc9
        Lb7:
            r5 = 0
            goto Lb5
        Lb9:
            int r14 = r12.f33379b
            int r15 = r13 + 1
            if (r14 != r15) goto Lc7
            int r14 = r12.f33381d
            int r9 = r9 - r13
            if (r14 != r9) goto Lc7
            r5 = r4
            r9 = r5
            goto Lc9
        Lc7:
            r9 = r4
            r5 = 0
        Lc9:
            int r14 = r12.f33379b
            if (r13 >= r14) goto Ld2
            int r14 = r14 + (-1)
            r12.f33379b = r14
            goto Lef
        Ld2:
            int r15 = r12.f33381d
            int r14 = r14 + r15
            if (r13 >= r14) goto Lef
            int r15 = r15 + (-1)
            r12.f33381d = r15
            r11.f33378a = r10
            r11.f33381d = r4
            int r3 = r12.f33381d
            if (r3 != 0) goto L9
            r1.remove(r8)
            r12.f33380c = r6
            w2.c r3 = r7.f33372a
            r3.b(r12)
            goto L9
        Lef:
            int r4 = r11.f33379b
            int r13 = r12.f33379b
            if (r4 > r13) goto Lfa
            int r13 = r13 + 1
            r12.f33379b = r13
            goto L10e
        Lfa:
            int r14 = r12.f33381d
            int r13 = r13 + r14
            if (r4 >= r13) goto L10e
            int r13 = r13 - r4
            int r4 = r4 + 1
            androidx.recyclerview.widget.a$a r4 = r7.h(r10, r4, r13, r6)
            int r10 = r11.f33379b
            int r13 = r12.f33379b
            int r10 = r10 - r13
            r12.f33381d = r10
            goto L10f
        L10e:
            r4 = r6
        L10f:
            if (r5 == 0) goto L120
            r1.set(r3, r12)
            r1.remove(r8)
            r11.f33380c = r6
            w2.c r3 = r7.f33372a
            r3.b(r11)
            goto L9
        L120:
            if (r9 == 0) goto L151
            if (r4 == 0) goto L13a
            int r5 = r11.f33379b
            int r6 = r4.f33379b
            if (r5 <= r6) goto L12f
            int r6 = r4.f33381d
            int r5 = r5 - r6
            r11.f33379b = r5
        L12f:
            int r5 = r11.f33381d
            int r6 = r4.f33379b
            if (r5 <= r6) goto L13a
            int r6 = r4.f33381d
            int r5 = r5 - r6
            r11.f33381d = r5
        L13a:
            int r5 = r11.f33379b
            int r6 = r12.f33379b
            if (r5 <= r6) goto L145
            int r6 = r12.f33381d
            int r5 = r5 - r6
            r11.f33379b = r5
        L145:
            int r5 = r11.f33381d
            int r6 = r12.f33379b
            if (r5 <= r6) goto L17f
            int r6 = r12.f33381d
            int r5 = r5 - r6
            r11.f33381d = r5
            goto L17f
        L151:
            if (r4 == 0) goto L169
            int r5 = r11.f33379b
            int r6 = r4.f33379b
            if (r5 < r6) goto L15e
            int r6 = r4.f33381d
            int r5 = r5 - r6
            r11.f33379b = r5
        L15e:
            int r5 = r11.f33381d
            int r6 = r4.f33379b
            if (r5 < r6) goto L169
            int r6 = r4.f33381d
            int r5 = r5 - r6
            r11.f33381d = r5
        L169:
            int r5 = r11.f33379b
            int r6 = r12.f33379b
            if (r5 < r6) goto L174
            int r6 = r12.f33381d
            int r5 = r5 - r6
            r11.f33379b = r5
        L174:
            int r5 = r11.f33381d
            int r6 = r12.f33379b
            if (r5 < r6) goto L17f
            int r6 = r12.f33381d
            int r5 = r5 - r6
            r11.f33381d = r5
        L17f:
            r1.set(r3, r12)
            int r5 = r11.f33379b
            int r6 = r11.f33381d
            if (r5 == r6) goto L18c
            r1.set(r8, r11)
            goto L18f
        L18c:
            r1.remove(r8)
        L18f:
            if (r4 == 0) goto L9
            r1.add(r3, r4)
            goto L9
        L196:
            int r4 = r11.f33381d
            int r6 = r12.f33379b
            if (r4 >= r6) goto L19e
            r5 = r7
            goto L19f
        L19e:
            r5 = 0
        L19f:
            int r7 = r11.f33379b
            if (r7 >= r6) goto L1a5
            int r5 = r5 + 1
        L1a5:
            if (r6 > r7) goto L1ac
            int r6 = r12.f33381d
            int r7 = r7 + r6
            r11.f33379b = r7
        L1ac:
            int r6 = r12.f33379b
            if (r6 > r4) goto L1b5
            int r7 = r12.f33381d
            int r4 = r4 + r7
            r11.f33381d = r4
        L1b5:
            int r6 = r6 + r5
            r12.f33379b = r6
            r1.set(r3, r12)
            r1.set(r8, r11)
            goto L9
        L1c0:
            int r2 = r1.size()
            r3 = 0
        L1c5:
            if (r3 >= r2) goto L295
            java.lang.Object r11 = r1.get(r3)
            androidx.recyclerview.widget.a$a r11 = (androidx.recyclerview.widget.C2957a.C0398a) r11
            int r12 = r11.f33378a
            if (r12 == r4) goto L28d
            androidx.recyclerview.widget.C r13 = r0.f33375d
            if (r12 == r10) goto L234
            if (r12 == r9) goto L1e0
            if (r12 == r8) goto L1db
            goto L290
        L1db:
            r0.i(r11)
            goto L290
        L1e0:
            int r12 = r11.f33379b
            int r14 = r11.f33381d
            int r14 = r14 + r12
            r15 = r12
            r5 = 0
        L1e7:
            if (r12 >= r14) goto L217
            androidx.recyclerview.widget.RecyclerView$D r16 = r13.b(r12)
            if (r16 != 0) goto L205
            boolean r16 = r0.a(r12)
            if (r16 == 0) goto L1f6
            goto L205
        L1f6:
            if (r7 != r4) goto L203
            java.lang.Object r7 = r11.f33380c
            androidx.recyclerview.widget.a$a r5 = r0.h(r9, r15, r5, r7)
            r0.i(r5)
            r15 = r12
            r5 = 0
        L203:
            r7 = 0
            goto L213
        L205:
            if (r7 != 0) goto L212
            java.lang.Object r7 = r11.f33380c
            androidx.recyclerview.widget.a$a r5 = r0.h(r9, r15, r5, r7)
            r0.d(r5)
            r15 = r12
            r5 = 0
        L212:
            r7 = r4
        L213:
            int r5 = r5 + r4
            int r12 = r12 + 1
            goto L1e7
        L217:
            int r12 = r11.f33381d
            if (r5 == r12) goto L228
            java.lang.Object r12 = r11.f33380c
            r11.f33380c = r6
            w2.c r13 = r0.f33372a
            r13.b(r11)
            androidx.recyclerview.widget.a$a r11 = r0.h(r9, r15, r5, r12)
        L228:
            if (r7 != 0) goto L22f
            r0.d(r11)
            goto L290
        L22f:
            r0.i(r11)
            goto L290
        L234:
            int r5 = r11.f33379b
            int r7 = r11.f33381d
            int r7 = r7 + r5
            r12 = r5
            r14 = 0
            r15 = -1
        L23c:
            if (r12 >= r7) goto L274
            androidx.recyclerview.widget.RecyclerView$D r16 = r13.b(r12)
            if (r16 != 0) goto L25a
            boolean r16 = r0.a(r12)
            if (r16 == 0) goto L24b
            goto L25a
        L24b:
            if (r15 != r4) goto L256
            androidx.recyclerview.widget.a$a r15 = r0.h(r10, r5, r14, r6)
            r0.i(r15)
            r15 = r4
            goto L257
        L256:
            r15 = 0
        L257:
            r16 = 0
            goto L268
        L25a:
            if (r15 != 0) goto L265
            androidx.recyclerview.widget.a$a r15 = r0.h(r10, r5, r14, r6)
            r0.d(r15)
            r15 = r4
            goto L266
        L265:
            r15 = 0
        L266:
            r16 = r4
        L268:
            if (r15 == 0) goto L26e
            int r12 = r12 - r14
            int r7 = r7 - r14
            r14 = r4
            goto L270
        L26e:
            int r14 = r14 + 1
        L270:
            int r12 = r12 + r4
            r15 = r16
            goto L23c
        L274:
            int r7 = r11.f33381d
            if (r14 == r7) goto L283
            r11.f33380c = r6
            w2.c r7 = r0.f33372a
            r7.b(r11)
            androidx.recyclerview.widget.a$a r11 = r0.h(r10, r5, r14, r6)
        L283:
            if (r15 != 0) goto L289
            r0.d(r11)
            goto L290
        L289:
            r0.i(r11)
            goto L290
        L28d:
            r0.i(r11)
        L290:
            int r3 = r3 + 1
            r7 = -1
            goto L1c5
        L295:
            r1.clear()
            return
    }

    public final void k(java.util.ArrayList r5) {
            r4 = this;
            int r0 = r5.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L18
            java.lang.Object r2 = r5.get(r1)
            androidx.recyclerview.widget.a$a r2 = (androidx.recyclerview.widget.C2957a.C0398a) r2
            r3 = 0
            r2.f33380c = r3
            w2.c r3 = r4.f33372a
            r3.b(r2)
            int r1 = r1 + 1
            goto L5
        L18:
            r5.clear()
            return
    }

    public final int l(int r10, int r11) {
            r9 = this;
            java.util.ArrayList<androidx.recyclerview.widget.a$a> r0 = r9.f33374c
            int r1 = r0.size()
            r2 = 1
            int r1 = r1 - r2
        L8:
            r3 = 8
            if (r1 < 0) goto L80
            java.lang.Object r4 = r0.get(r1)
            androidx.recyclerview.widget.a$a r4 = (androidx.recyclerview.widget.C2957a.C0398a) r4
            int r5 = r4.f33378a
            r6 = 2
            if (r5 != r3) goto L60
            int r3 = r4.f33379b
            int r5 = r4.f33381d
            if (r3 >= r5) goto L20
            r7 = r3
            r8 = r5
            goto L22
        L20:
            r8 = r3
            r7 = r5
        L22:
            if (r10 < r7) goto L48
            if (r10 > r8) goto L48
            if (r7 != r3) goto L38
            if (r11 != r2) goto L2f
            int r5 = r5 + 1
            r4.f33381d = r5
            goto L35
        L2f:
            if (r11 != r6) goto L35
            int r5 = r5 + (-1)
            r4.f33381d = r5
        L35:
            int r10 = r10 + 1
            goto L7d
        L38:
            if (r11 != r2) goto L3f
            int r3 = r3 + 1
            r4.f33379b = r3
            goto L45
        L3f:
            if (r11 != r6) goto L45
            int r3 = r3 + (-1)
            r4.f33379b = r3
        L45:
            int r10 = r10 + (-1)
            goto L7d
        L48:
            if (r10 >= r3) goto L7d
            if (r11 != r2) goto L55
            int r3 = r3 + 1
            r4.f33379b = r3
            int r5 = r5 + 1
            r4.f33381d = r5
            goto L7d
        L55:
            if (r11 != r6) goto L7d
            int r3 = r3 + (-1)
            r4.f33379b = r3
            int r5 = r5 + (-1)
            r4.f33381d = r5
            goto L7d
        L60:
            int r3 = r4.f33379b
            if (r3 > r10) goto L70
            if (r5 != r2) goto L6a
            int r3 = r4.f33381d
            int r10 = r10 - r3
            goto L7d
        L6a:
            if (r5 != r6) goto L7d
            int r3 = r4.f33381d
            int r10 = r10 + r3
            goto L7d
        L70:
            if (r11 != r2) goto L77
            int r3 = r3 + 1
            r4.f33379b = r3
            goto L7d
        L77:
            if (r11 != r6) goto L7d
            int r3 = r3 + (-1)
            r4.f33379b = r3
        L7d:
            int r1 = r1 + (-1)
            goto L8
        L80:
            int r11 = r0.size()
            int r11 = r11 - r2
        L85:
            if (r11 < 0) goto Lb6
            java.lang.Object r1 = r0.get(r11)
            androidx.recyclerview.widget.a$a r1 = (androidx.recyclerview.widget.C2957a.C0398a) r1
            int r2 = r1.f33378a
            r4 = 0
            if (r2 != r3) goto La5
            int r2 = r1.f33381d
            int r5 = r1.f33379b
            if (r2 == r5) goto L9a
            if (r2 >= 0) goto Lb3
        L9a:
            r0.remove(r11)
            r1.f33380c = r4
            w2.c r2 = r9.f33372a
            r2.b(r1)
            goto Lb3
        La5:
            int r2 = r1.f33381d
            if (r2 > 0) goto Lb3
            r0.remove(r11)
            r1.f33380c = r4
            w2.c r2 = r9.f33372a
            r2.b(r1)
        Lb3:
            int r11 = r11 + (-1)
            goto L85
        Lb6:
            return r10
    }
}

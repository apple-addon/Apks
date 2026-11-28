package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T4.b0 f32581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f32582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f32583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Pj.c f32589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Pj.c f32590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.LinkedHashMap f32591k;
    public final androidx.paging.B l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Zj.c f32592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.paging.N<Key, Value> f32593b;

        public a(T4.b0 r2) {
                r1 = this;
                r1.<init>()
                Zj.c r0 = Zj.d.a()
                r1.f32592a = r0
                androidx.paging.N r0 = new androidx.paging.N
                r0.<init>(r2)
                r1.f32593b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32594a = null;

        static {
                T4.D[] r0 = T4.D.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T4.D r1 = T4.D.REFRESH     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.paging.N.b.f32594a = r0
                return
        }
    }

    public N(T4.b0 r4) {
            r3 = this;
            r3.<init>()
            r3.f32581a = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.f32582b = r4
            r3.f32583c = r4
            r4 = -1
            r0 = 0
            r1 = 6
            Pj.c r2 = Pj.k.a(r4, r1, r0)
            r3.f32589i = r2
            Pj.c r4 = Pj.k.a(r4, r1, r0)
            r3.f32590j = r4
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r3.f32591k = r4
            androidx.paging.B r4 = new androidx.paging.B
            r4.<init>()
            T4.D r0 = T4.D.REFRESH
            androidx.paging.x$b r1 = androidx.paging.AbstractC2950x.b.f32875b
            r4.b(r0, r1)
            r3.l = r4
            return
    }

    public final androidx.paging.d0<Key, Value> a(androidx.paging.o0.a r10) {
            r9 = this;
            java.util.ArrayList r0 = r9.f32583c
            java.util.List r1 = p042bi.v.M0(r0)
            T4.b0 r2 = r9.f32581a
            if (r10 == 0) goto L40
            int r3 = r9.d()
            int r4 = r9.f32584d
            int r4 = -r4
            int r5 = p042bi.o.s(r0)
            int r6 = r9.f32584d
            int r5 = r5 - r6
            r6 = r4
        L19:
            int r7 = r2.f20932a
            int r8 = r10.f32835e
            if (r6 >= r8) goto L35
            if (r6 <= r5) goto L22
            goto L31
        L22:
            int r7 = r9.f32584d
            int r7 = r7 + r6
            java.lang.Object r7 = r0.get(r7)
            androidx.paging.b0$b$b r7 = (androidx.paging.b0.b.C0388b) r7
            java.util.List<Value> r7 = r7.f32697a
            int r7 = r7.size()
        L31:
            int r3 = r3 + r7
            int r6 = r6 + 1
            goto L19
        L35:
            int r10 = r10.f32836f
            int r3 = r3 + r10
            if (r8 >= r4) goto L3b
            int r3 = r3 - r7
        L3b:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            goto L41
        L40:
            r10 = 0
        L41:
            int r9 = r9.d()
            androidx.paging.d0 r0 = new androidx.paging.d0
            r0.<init>(r1, r10, r2, r9)
            return r0
    }

    public final void b(androidx.paging.C.a<Value> r9) {
            r8 = this;
            int r0 = r9.b()
            java.util.ArrayList r1 = r8.f32583c
            int r2 = r1.size()
            if (r0 > r2) goto L98
            java.util.LinkedHashMap r0 = r8.f32591k
            T4.D r2 = r9.f32453a
            r0.remove(r2)
            androidx.paging.x$c r0 = androidx.paging.AbstractC2950x.c.f32877c
            androidx.paging.B r3 = r8.l
            r3.b(r2, r0)
            int[] r0 = androidx.paging.N.b.f32594a
            int r3 = r2.ordinal()
            r0 = r0[r3]
            java.util.ArrayList r3 = r8.f32582b
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 0
            r6 = 2
            int r7 = r9.f32456d
            if (r0 == r6) goto L6c
            r6 = 3
            if (r0 != r6) goto L58
            int r9 = r9.b()
            r0 = r5
        L34:
            if (r0 >= r9) goto L42
            int r2 = r1.size()
            int r2 = r2 + (-1)
            r3.remove(r2)
            int r0 = r0 + 1
            goto L34
        L42:
            if (r7 != r4) goto L45
            goto L46
        L45:
            r5 = r7
        L46:
            r8.f32586f = r5
            int r9 = r8.f32588h
            int r9 = r9 + 1
            r8.f32588h = r9
            Pj.c r8 = r8.f32590j
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.e(r9)
            return
        L58:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "cannot drop "
            r9.<init>(r0)
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L6c:
            int r0 = r9.b()
            r1 = r5
        L71:
            if (r1 >= r0) goto L79
            r3.remove(r5)
            int r1 = r1 + 1
            goto L71
        L79:
            int r0 = r8.f32584d
            int r9 = r9.b()
            int r0 = r0 - r9
            r8.f32584d = r0
            if (r7 != r4) goto L85
            goto L86
        L85:
            r5 = r7
        L86:
            r8.f32585e = r5
            int r9 = r8.f32587g
            int r9 = r9 + 1
            r8.f32587g = r9
            Pj.c r8 = r8.f32589i
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.e(r9)
            return
        L98:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "invalid drop count. have "
            r8.<init>(r0)
            int r0 = r1.size()
            r8.append(r0)
            java.lang.String r0 = " but wanted to drop "
            r8.append(r0)
            int r9 = r9.b()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
    }

    public final androidx.paging.C.a<Value> c(T4.D r11, androidx.paging.o0 r12) {
            r10 = this;
            java.lang.String r0 = "loadType"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "hint"
            kotlin.jvm.internal.l.g(r12, r0)
            T4.b0 r0 = r10.f32581a
            int r1 = r0.f20936e
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r2) goto L15
            goto La8
        L15:
            java.util.ArrayList r2 = r10.f32583c
            int r3 = r2.size()
            r4 = 2
            if (r3 > r4) goto L20
            goto La8
        L20:
            java.util.Iterator r3 = r2.iterator()
            r5 = 0
            r6 = r5
        L26:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L3a
            java.lang.Object r7 = r3.next()
            androidx.paging.b0$b$b r7 = (androidx.paging.b0.b.C0388b) r7
            java.util.List<Value> r7 = r7.f32697a
            int r7 = r7.size()
            int r6 = r6 + r7
            goto L26
        L3a:
            if (r6 > r1) goto L3e
            goto La8
        L3e:
            T4.D r3 = T4.D.REFRESH
            if (r11 == r3) goto Lf5
            r3 = r5
            r6 = r3
        L44:
            int r7 = r2.size()
            if (r3 >= r7) goto La6
            java.util.Iterator r7 = r2.iterator()
            r8 = r5
        L4f:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L63
            java.lang.Object r9 = r7.next()
            androidx.paging.b0$b$b r9 = (androidx.paging.b0.b.C0388b) r9
            java.util.List<Value> r9 = r9.f32697a
            int r9 = r9.size()
            int r8 = r8 + r9
            goto L4f
        L63:
            int r8 = r8 - r6
            if (r8 <= r1) goto La6
            int[] r7 = androidx.paging.N.b.f32594a
            int r8 = r11.ordinal()
            r8 = r7[r8]
            if (r8 != r4) goto L7d
            java.lang.Object r8 = r2.get(r3)
            androidx.paging.b0$b$b r8 = (androidx.paging.b0.b.C0388b) r8
            java.util.List<Value> r8 = r8.f32697a
            int r8 = r8.size()
            goto L8e
        L7d:
            int r8 = p042bi.o.s(r2)
            int r8 = r8 - r3
            java.lang.Object r8 = r2.get(r8)
            androidx.paging.b0$b$b r8 = (androidx.paging.b0.b.C0388b) r8
            java.util.List<Value> r8 = r8.f32697a
            int r8 = r8.size()
        L8e:
            int r9 = r11.ordinal()
            r7 = r7[r9]
            if (r7 != r4) goto L9b
            int r7 = r12.f32831a
        L98:
            int r7 = r7 - r6
            int r7 = r7 - r8
            goto L9e
        L9b:
            int r7 = r12.f32832b
            goto L98
        L9e:
            int r9 = r0.f20933b
            if (r7 < r9) goto La6
            int r6 = r6 + r8
            int r3 = r3 + 1
            goto L44
        La6:
            if (r3 != 0) goto Laa
        La8:
            r10 = 0
            return r10
        Laa:
            androidx.paging.C$a r12 = new androidx.paging.C$a
            int[] r1 = androidx.paging.N.b.f32594a
            int r7 = r11.ordinal()
            r7 = r1[r7]
            if (r7 != r4) goto Lba
            int r7 = r10.f32584d
            int r7 = -r7
            goto Lc4
        Lba:
            int r7 = p042bi.o.s(r2)
            int r8 = r10.f32584d
            int r7 = r7 - r8
            int r8 = r3 + (-1)
            int r7 = r7 - r8
        Lc4:
            int r8 = r11.ordinal()
            r1 = r1[r8]
            if (r1 != r4) goto Ld2
            int r3 = r3 + (-1)
            int r1 = r10.f32584d
            int r3 = r3 - r1
            goto Lda
        Ld2:
            int r1 = p042bi.o.s(r2)
            int r2 = r10.f32584d
            int r3 = r1 - r2
        Lda:
            boolean r1 = r0.f20934c
            if (r1 != 0) goto Ldf
            goto Lf1
        Ldf:
            T4.D r1 = T4.D.PREPEND
            if (r11 != r1) goto Lea
            int r10 = r10.d()
            int r5 = r10 + r6
            goto Lf1
        Lea:
            boolean r0 = r0.f20934c
            if (r0 == 0) goto Lf0
            int r5 = r10.f32586f
        Lf0:
            int r5 = r5 + r6
        Lf1:
            r12.<init>(r11, r7, r3, r5)
            return r12
        Lf5:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = "Drop LoadType must be PREPEND or APPEND, but got "
            r10.<init>(r12)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
    }

    public final int d() {
            r1 = this;
            T4.b0 r0 = r1.f32581a
            boolean r0 = r0.f20934c
            if (r0 == 0) goto L9
            int r1 = r1.f32585e
            return r1
        L9:
            r1 = 0
            return r1
    }

    public final boolean e(int r11, T4.D r12, androidx.paging.b0.b.C0388b<Key, Value> r13) {
            r10 = this;
            java.lang.String r0 = "loadType"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "page"
            kotlin.jvm.internal.l.g(r13, r0)
            int[] r0 = androidx.paging.N.b.f32594a
            int r12 = r12.ordinal()
            r12 = r0[r12]
            java.util.ArrayList r0 = r10.f32582b
            java.util.ArrayList r1 = r10.f32583c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1
            int r5 = r13.f32700d
            int r6 = r13.f32701e
            if (r12 == r4) goto L9a
            java.util.LinkedHashMap r7 = r10.f32591k
            r8 = 2
            java.util.List<Value> r9 = r13.f32697a
            if (r12 == r8) goto L63
            r5 = 3
            if (r12 == r5) goto L2b
            return r4
        L2b:
            boolean r12 = r1.isEmpty()
            if (r12 != 0) goto L5b
            int r12 = r10.f32588h
            if (r11 == r12) goto L36
            goto L6d
        L36:
            r0.add(r13)
            if (r6 != r2) goto L4f
            T4.b0 r11 = r10.f32581a
            boolean r11 = r11.f20934c
            if (r11 == 0) goto L44
            int r11 = r10.f32586f
            goto L45
        L44:
            r11 = r3
        L45:
            int r12 = r9.size()
            int r11 = r11 - r12
            if (r11 >= 0) goto L4e
            r6 = r3
            goto L4f
        L4e:
            r6 = r11
        L4f:
            if (r6 != r2) goto L52
            goto L53
        L52:
            r3 = r6
        L53:
            r10.f32586f = r3
            T4.D r10 = T4.D.APPEND
            r7.remove(r10)
            return r4
        L5b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "should've received an init before append"
            r10.<init>(r11)
            throw r10
        L63:
            boolean r12 = r1.isEmpty()
            if (r12 != 0) goto L92
            int r12 = r10.f32587g
            if (r11 == r12) goto L6e
        L6d:
            return r3
        L6e:
            r0.add(r3, r13)
            int r11 = r10.f32584d
            int r11 = r11 + r4
            r10.f32584d = r11
            if (r5 != r2) goto L86
            int r11 = r10.d()
            int r12 = r9.size()
            int r11 = r11 - r12
            if (r11 >= 0) goto L85
            r5 = r3
            goto L86
        L85:
            r5 = r11
        L86:
            if (r5 != r2) goto L89
            goto L8a
        L89:
            r3 = r5
        L8a:
            r10.f32585e = r3
            T4.D r10 = T4.D.PREPEND
            r7.remove(r10)
            return r4
        L92:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "should've received an init before prepend"
            r10.<init>(r11)
            throw r10
        L9a:
            boolean r12 = r1.isEmpty()
            if (r12 == 0) goto Lbb
            if (r11 != 0) goto Lb3
            r0.add(r13)
            r10.f32584d = r3
            if (r6 != r2) goto Laa
            r6 = r3
        Laa:
            r10.f32586f = r6
            if (r5 != r2) goto Laf
            goto Lb0
        Laf:
            r3 = r5
        Lb0:
            r10.f32585e = r3
            return r4
        Lb3:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "init loadId must be the initial value, 0"
            r10.<init>(r11)
            throw r10
        Lbb:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "cannot receive multiple init calls"
            r10.<init>(r11)
            throw r10
    }

    public final androidx.paging.C.b f(T4.D r18, androidx.paging.b0.b.C0388b r19) {
            r17 = this;
            r0 = r17
            r1 = r19
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "loadType"
            r3 = r18
            kotlin.jvm.internal.l.g(r3, r2)
            int[] r2 = androidx.paging.N.b.f32594a
            int r4 = r3.ordinal()
            r4 = r2[r4]
            r5 = 0
            r6 = 3
            r7 = 2
            r8 = 1
            if (r4 == r8) goto L38
            if (r4 == r7) goto L33
            if (r4 != r6) goto L2d
            java.util.ArrayList r4 = r0.f32583c
            int r4 = r4.size()
            int r9 = r0.f32584d
            int r4 = r4 - r9
            int r4 = r4 - r8
            goto L39
        L2d:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L33:
            int r4 = r0.f32584d
            int r4 = 0 - r4
            goto L39
        L38:
            r4 = r5
        L39:
            androidx.paging.n0 r9 = new androidx.paging.n0
            java.util.List<Value> r1 = r1.f32697a
            r9.<init>(r4, r1)
            java.util.List r12 = Bd.c.l(r9)
            int r1 = r3.ordinal()
            r1 = r2[r1]
            androidx.paging.B r2 = r0.l
            T4.b0 r3 = r0.f32581a
            if (r1 == r8) goto L85
            r16 = 0
            if (r1 == r7) goto L72
            if (r1 != r6) goto L6c
            androidx.paging.C$b<java.lang.Object> r1 = androidx.paging.C.b.f32458g
            boolean r1 = r3.f20934c
            if (r1 == 0) goto L5e
            int r5 = r0.f32586f
        L5e:
            r14 = r5
            androidx.paging.y r15 = r2.d()
            androidx.paging.C$b r10 = new androidx.paging.C$b
            T4.D r11 = T4.D.APPEND
            r13 = -1
            r10.<init>(r11, r12, r13, r14, r15, r16)
            return r10
        L6c:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L72:
            androidx.paging.C$b<java.lang.Object> r1 = androidx.paging.C.b.f32458g
            int r13 = r0.d()
            androidx.paging.y r15 = r2.d()
            androidx.paging.C$b r10 = new androidx.paging.C$b
            T4.D r11 = T4.D.PREPEND
            r14 = -1
            r10.<init>(r11, r12, r13, r14, r15, r16)
            return r10
        L85:
            androidx.paging.C$b<java.lang.Object> r1 = androidx.paging.C.b.f32458g
            int r13 = r0.d()
            boolean r1 = r3.f20934c
            if (r1 == 0) goto L91
            int r5 = r0.f32586f
        L91:
            r14 = r5
            androidx.paging.y r15 = r2.d()
            androidx.paging.C$b r10 = new androidx.paging.C$b
            T4.D r11 = T4.D.REFRESH
            r16 = 0
            r10.<init>(r11, r12, r13, r14, r15, r16)
            return r10
    }
}

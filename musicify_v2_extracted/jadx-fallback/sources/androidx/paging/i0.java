package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i0<R, T extends R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T4.y0 f32763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T4.m0 f32764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f32765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.paging.B f32768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.paging.C2951y f32769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f32772j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f32773k;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32774a = null;

        static {
                T4.y0[] r0 = T4.y0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T4.y0 r1 = T4.y0.FULLY_COMPLETE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T4.y0 r1 = T4.y0.SOURCE_COMPLETE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.paging.i0.a.f32774a = r0
                return
        }
    }

    public i0(T4.y0 r1, T4.m0 r2) {
            r0 = this;
            r0.<init>()
            r0.f32763a = r1
            r0.f32764b = r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f32765c = r1
            androidx.paging.B r1 = new androidx.paging.B
            r1.<init>()
            r0.f32768f = r1
            return
    }

    public static androidx.paging.n0 d(androidx.paging.n0 r5) {
            androidx.paging.n0 r0 = new androidx.paging.n0
            java.util.List<T> r1 = r5.f32827b
            java.lang.Object r2 = p042bi.v.b0(r1)
            java.lang.Object r3 = p042bi.v.l0(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.util.List r2 = p042bi.o.t(r2)
            java.util.List<java.lang.Integer> r3 = r5.f32829d
            if (r3 == 0) goto L23
            java.lang.Object r4 = p042bi.v.b0(r3)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            goto L24
        L23:
            r4 = 0
        L24:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            if (r3 == 0) goto L35
            java.lang.Object r1 = p042bi.v.l0(r3)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            goto L39
        L35:
            int r1 = p042bi.o.s(r1)
        L39:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r4, r1}
            java.util.List r1 = p042bi.o.t(r1)
            int r3 = r5.f32828c
            int[] r5 = r5.f32826a
            r0.<init>(r5, r2, r3, r1)
            return r0
    }

    public final java.lang.Object a(androidx.paging.C r12, p150gi.c r13) {
            r11 = this;
            boolean r0 = r13 instanceof T4.k0
            if (r0 == 0) goto L13
            r0 = r13
            T4.k0 r0 = (T4.k0) r0
            int r1 = r0.f21004d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21004d = r1
            goto L18
        L13:
            T4.k0 r0 = new T4.k0
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f21002b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f21004d
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L45
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            androidx.paging.i0 r11 = r0.f21001a
            p020ai.r.b(r13)
            goto L134
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L38:
            androidx.paging.i0 r11 = r0.f21001a
            p020ai.r.b(r13)
            goto L120
        L3f:
            androidx.paging.i0 r11 = r0.f21001a
            p020ai.r.b(r13)
            goto L5a
        L45:
            p020ai.r.b(r13)
            boolean r13 = r12 instanceof androidx.paging.C.b
            if (r13 == 0) goto L5e
            androidx.paging.C$b r12 = (androidx.paging.C.b) r12
            r0.f21001a = r11
            r0.f21004d = r5
            java.lang.Object r13 = r11.b(r12, r0)
            if (r13 != r1) goto L5a
            goto L133
        L5a:
            androidx.paging.C r13 = (androidx.paging.C) r13
            goto L136
        L5e:
            boolean r13 = r12 instanceof androidx.paging.C.a
            androidx.paging.B r2 = r11.f32768f
            if (r13 == 0) goto La9
            r13 = r12
            androidx.paging.C$a r13 = (androidx.paging.C.a) r13
            java.lang.String r12 = "event"
            kotlin.jvm.internal.l.g(r13, r12)
            androidx.paging.x$c r12 = androidx.paging.AbstractC2950x.c.f32877c
            T4.D r0 = r13.f32453a
            r2.b(r0, r12)
            T4.D r12 = T4.D.PREPEND
            r1 = 0
            int r2 = r13.f32456d
            if (r0 != r12) goto L7f
            r11.f32770h = r2
            r11.f32773k = r1
            goto L87
        L7f:
            T4.D r3 = T4.D.APPEND
            if (r0 != r3) goto L87
            r11.f32771i = r2
            r11.f32772j = r1
        L87:
            java.util.ArrayList r2 = r11.f32765c
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L96
            if (r0 != r12) goto L94
            r11.f32767e = r1
            goto L96
        L94:
            r11.f32766d = r1
        L96:
            ui.f r12 = new ui.f
            int r0 = r13.f32454b
            int r1 = r13.f32455c
            r12.<init>(r0, r1, r5)
            androidx.paging.j0 r0 = new androidx.paging.j0
            r0.<init>(r12)
            p042bi.s.K(r2, r0)
            goto L136
        La9:
            boolean r13 = r12 instanceof androidx.paging.C.c
            if (r13 == 0) goto L123
            androidx.paging.C$c r12 = (androidx.paging.C.c) r12
            r0.f21001a = r11
            r0.f21004d = r4
            androidx.paging.y r13 = r11.f32769g
            androidx.paging.y r3 = r2.d()
            androidx.paging.y r4 = r12.f32465a
            boolean r3 = r3.equals(r4)
            androidx.paging.y r10 = r12.f32466b
            if (r3 == 0) goto Lcb
            boolean r3 = kotlin.jvm.internal.l.c(r13, r10)
            if (r3 == 0) goto Lcb
        Lc9:
            r13 = r12
            goto L11d
        Lcb:
            androidx.paging.y r9 = r12.f32465a
            r2.c(r9)
            r11.f32769g = r10
            bi.x r6 = p042bi.x.f36258a
            r2 = 0
            if (r10 == 0) goto Lfa
            androidx.paging.x r3 = r10.f32880b
            boolean r4 = r3.f32874a
            if (r4 == 0) goto Lfa
            if (r13 == 0) goto Le2
            androidx.paging.x r4 = r13.f32880b
            goto Le3
        Le2:
            r4 = r2
        Le3:
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 != 0) goto Lfa
            androidx.paging.C$b<java.lang.Object> r12 = androidx.paging.C.b.f32458g
            int r7 = r11.f32770h
            androidx.paging.C$b r4 = new androidx.paging.C$b
            T4.D r5 = T4.D.PREPEND
            r8 = -1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.Object r12 = r11.b(r4, r0)
            goto Lc9
        Lfa:
            if (r10 == 0) goto Lc9
            androidx.paging.x r3 = r10.f32881c
            boolean r4 = r3.f32874a
            if (r4 == 0) goto Lc9
            if (r13 == 0) goto L106
            androidx.paging.x r2 = r13.f32881c
        L106:
            boolean r13 = kotlin.jvm.internal.l.c(r2, r3)
            if (r13 != 0) goto Lc9
            androidx.paging.C$b<java.lang.Object> r12 = androidx.paging.C.b.f32458g
            int r8 = r11.f32771i
            androidx.paging.C$b r4 = new androidx.paging.C$b
            T4.D r5 = T4.D.APPEND
            r7 = -1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.Object r12 = r11.b(r4, r0)
            goto Lc9
        L11d:
            if (r13 != r1) goto L120
            goto L133
        L120:
            androidx.paging.C r13 = (androidx.paging.C) r13
            goto L136
        L123:
            boolean r13 = r12 instanceof androidx.paging.C.d
            if (r13 == 0) goto L15f
            androidx.paging.C$d r12 = (androidx.paging.C.d) r12
            r0.f21001a = r11
            r0.f21004d = r3
            java.lang.Object r13 = r11.c(r12, r0)
            if (r13 != r1) goto L134
        L133:
            return r1
        L134:
            androidx.paging.C r13 = (androidx.paging.C) r13
        L136:
            boolean r12 = r11.f32766d
            java.util.ArrayList r0 = r11.f32765c
            if (r12 == 0) goto L14b
            boolean r12 = r0.isEmpty()
            if (r12 == 0) goto L143
            goto L14b
        L143:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "deferred endTerm, page stash should be empty"
            r11.<init>(r12)
            throw r11
        L14b:
            boolean r11 = r11.f32767e
            if (r11 == 0) goto L15e
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L156
            goto L15e
        L156:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "deferred startTerm, page stash should be empty"
            r11.<init>(r12)
            throw r11
        L15e:
            return r13
        L15f:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
    }

    public final java.lang.Object b(androidx.paging.C.b r25, p150gi.c r26) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            boolean r3 = r2 instanceof androidx.paging.k0
            if (r3 == 0) goto L19
            r3 = r2
            androidx.paging.k0 r3 = (androidx.paging.k0) r3
            int r4 = r3.f32784Q
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f32784Q = r4
            goto L1e
        L19:
            androidx.paging.k0 r3 = new androidx.paging.k0
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.f32782L
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f32784Q
            java.lang.String r7 = "<this>"
            switch(r5) {
                case 0: goto L1a5;
                case 1: goto L197;
                case 2: goto L166;
                case 3: goto L132;
                case 4: goto L103;
                case 5: goto Le2;
                case 6: goto Lb3;
                case 7: goto L88;
                case 8: goto L66;
                case 9: goto L49;
                case 10: goto L31;
                default: goto L29;
            }
        L29:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L31:
            java.lang.Object r0 = r3.f32790f
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r3.f32789e
            androidx.paging.n0 r1 = (androidx.paging.n0) r1
            java.util.ArrayList r4 = r3.f32788d
            java.util.ArrayList r5 = r3.f32787c
            androidx.paging.C$b r6 = r3.f32786b
            androidx.paging.i0 r3 = r3.f32785a
            p020ai.r.b(r2)
            r11 = r0
            r13 = r1
            r12 = r2
            goto L73f
        L49:
            int r0 = r3.f32781H
            int r1 = r3.f32796y
            int r5 = r3.f32795x
            boolean r7 = r3.l
            java.lang.Object r10 = r3.f32790f
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            java.lang.Object r11 = r3.f32789e
            androidx.paging.n0 r11 = (androidx.paging.n0) r11
            java.util.ArrayList r12 = r3.f32788d
            java.util.ArrayList r13 = r3.f32787c
            androidx.paging.C$b r14 = r3.f32786b
            androidx.paging.i0 r15 = r3.f32785a
            p020ai.r.b(r2)
            goto L6d6
        L66:
            int r0 = r3.f32795x
            boolean r1 = r3.l
            java.lang.Object r5 = r3.f32791g
            androidx.paging.n0 r5 = (androidx.paging.n0) r5
            java.lang.Object r7 = r3.f32790f
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Object r10 = r3.f32789e
            androidx.paging.n0 r10 = (androidx.paging.n0) r10
            java.util.ArrayList r11 = r3.f32788d
            java.util.ArrayList r12 = r3.f32787c
            androidx.paging.C$b r13 = r3.f32786b
            androidx.paging.i0 r14 = r3.f32785a
            p020ai.r.b(r2)
        L81:
            r6 = r2
            r8 = r5
            r2 = r7
            r7 = r10
            r5 = r12
            goto L665
        L88:
            int r0 = r3.f32795x
            boolean r1 = r3.l
            java.util.ArrayList r5 = r3.f32794k
            java.lang.Object r7 = r3.f32793j
            androidx.paging.n0 r7 = (androidx.paging.n0) r7
            java.lang.Object r10 = r3.f32792h
            androidx.paging.n0 r10 = (androidx.paging.n0) r10
            java.lang.Object r11 = r3.f32791g
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r12 = r3.f32790f
            java.lang.Integer r12 = (java.lang.Integer) r12
            java.lang.Object r13 = r3.f32789e
            androidx.paging.n0 r13 = (androidx.paging.n0) r13
            java.util.ArrayList r14 = r3.f32788d
            java.util.ArrayList r15 = r3.f32787c
            androidx.paging.C$b r8 = r3.f32786b
            androidx.paging.i0 r9 = r3.f32785a
            p020ai.r.b(r2)
        Lad:
            r6 = r8
            r8 = r11
            r11 = r14
            r14 = r9
            goto L602
        Lb3:
            int r0 = r3.f32795x
            boolean r1 = r3.l
            java.lang.Object r5 = r3.f32793j
            androidx.paging.n0 r5 = (androidx.paging.n0) r5
            java.lang.Object r7 = r3.f32792h
            androidx.paging.n0 r7 = (androidx.paging.n0) r7
            java.lang.Object r8 = r3.f32791g
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r3.f32790f
            java.lang.Integer r9 = (java.lang.Integer) r9
            java.lang.Object r10 = r3.f32789e
            androidx.paging.n0 r10 = (androidx.paging.n0) r10
            java.util.ArrayList r11 = r3.f32788d
            java.util.ArrayList r12 = r3.f32787c
            androidx.paging.C$b r13 = r3.f32786b
            androidx.paging.i0 r14 = r3.f32785a
            p020ai.r.b(r2)
            r6 = r2
            r2 = r8
            r15 = r14
            r8 = r7
            r14 = r13
            r13 = r11
            r11 = r9
        Ldd:
            r7 = r5
            r5 = r12
            r12 = r10
            goto L572
        Le2:
            int r0 = r3.f32795x
            boolean r1 = r3.l
            java.lang.Object r5 = r3.f32792h
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.Object r7 = r3.f32791g
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Object r8 = r3.f32790f
            androidx.paging.n0 r8 = (androidx.paging.n0) r8
            java.lang.Object r9 = r3.f32789e
            java.lang.Integer r9 = (java.lang.Integer) r9
            java.util.ArrayList r10 = r3.f32788d
            java.util.ArrayList r11 = r3.f32787c
            androidx.paging.C$b r12 = r3.f32786b
            androidx.paging.i0 r13 = r3.f32785a
            p020ai.r.b(r2)
            goto L4ee
        L103:
            int r0 = r3.f32795x
            boolean r1 = r3.l
            java.lang.Object r5 = r3.f32793j
            androidx.paging.n0 r5 = (androidx.paging.n0) r5
            java.lang.Object r7 = r3.f32792h
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Object r8 = r3.f32791g
            androidx.paging.n0 r8 = (androidx.paging.n0) r8
            java.lang.Object r9 = r3.f32790f
            java.lang.Integer r9 = (java.lang.Integer) r9
            java.lang.Object r10 = r3.f32789e
            androidx.paging.n0 r10 = (androidx.paging.n0) r10
            java.util.ArrayList r11 = r3.f32788d
            java.util.ArrayList r12 = r3.f32787c
            androidx.paging.C$b r13 = r3.f32786b
            androidx.paging.i0 r14 = r3.f32785a
            p020ai.r.b(r2)
            r6 = r2
            r2 = r7
            r7 = r5
            r5 = r12
        L12a:
            r15 = r14
            r14 = r13
            r12 = r9
            r13 = r11
            r11 = r8
            r8 = r10
            goto L495
        L132:
            int r0 = r3.f32781H
            int r1 = r3.f32796y
            int r5 = r3.f32795x
            boolean r7 = r3.l
            java.lang.Object r8 = r3.f32793j
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            java.lang.Object r9 = r3.f32792h
            java.lang.Integer r9 = (java.lang.Integer) r9
            java.lang.Object r10 = r3.f32791g
            androidx.paging.n0 r10 = (androidx.paging.n0) r10
            java.lang.Object r11 = r3.f32790f
            java.lang.Integer r11 = (java.lang.Integer) r11
            java.lang.Object r12 = r3.f32789e
            androidx.paging.n0 r12 = (androidx.paging.n0) r12
            java.util.ArrayList r13 = r3.f32788d
            java.util.ArrayList r14 = r3.f32787c
            androidx.paging.C$b r15 = r3.f32786b
            androidx.paging.i0 r6 = r3.f32785a
            p020ai.r.b(r2)
            r18 = r6
            r6 = r5
            r5 = r14
            r14 = r18
            r18 = r9
            r9 = r11
            r11 = r13
            r13 = r15
            goto L431
        L166:
            int r0 = r3.f32795x
            boolean r1 = r3.l
            java.util.ArrayList r5 = r3.f32794k
            java.lang.Object r6 = r3.f32793j
            androidx.paging.n0 r6 = (androidx.paging.n0) r6
            java.lang.Object r7 = r3.f32792h
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.Object r8 = r3.f32791g
            androidx.paging.n0 r8 = (androidx.paging.n0) r8
            java.lang.Object r9 = r3.f32790f
            java.lang.Integer r9 = (java.lang.Integer) r9
            java.lang.Object r10 = r3.f32789e
            androidx.paging.n0 r10 = (androidx.paging.n0) r10
            java.util.ArrayList r11 = r3.f32788d
            java.util.ArrayList r12 = r3.f32787c
            androidx.paging.C$b r13 = r3.f32786b
            androidx.paging.i0 r14 = r3.f32785a
            p020ai.r.b(r2)
            r15 = r10
            r18 = r11
            r19 = r12
            r11 = r8
            r12 = r9
            r8 = r6
            r6 = r2
            r2 = r7
            goto L3be
        L197:
            androidx.paging.C$b r0 = r3.f32786b
            androidx.paging.i0 r1 = r3.f32785a
            p020ai.r.b(r2)
            r3 = r1
            r1 = r0
            r0 = r3
            r11 = 1
        L1a2:
            r3 = 0
            goto L2bc
        L1a5:
            p020ai.r.b(r2)
            kotlin.jvm.internal.l.g(r1, r7)
            T4.y0 r2 = r0.f32763a
            T4.D r5 = T4.D.APPEND
            r6 = 2
            androidx.paging.y r8 = r1.f32464f
            androidx.paging.y r9 = r1.f32463e
            T4.D r10 = r1.f32459a
            if (r10 != r5) goto L1bb
            boolean r5 = r0.f32767e
            goto L1e7
        L1bb:
            int[] r5 = androidx.paging.i0.a.f32774a
            int r11 = r2.ordinal()
            r5 = r5[r11]
            r11 = 1
            if (r5 == r11) goto L1d3
            if (r5 != r6) goto L1cd
            androidx.paging.x r5 = r9.f32880b
            boolean r5 = r5.f32874a
            goto L1e7
        L1cd:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1d3:
            androidx.paging.x r5 = r9.f32880b
            boolean r5 = r5.f32874a
            if (r5 == 0) goto L1e6
            if (r8 == 0) goto L1e4
            androidx.paging.x r5 = r8.f32880b
            if (r5 == 0) goto L1e4
            boolean r5 = r5.f32874a
            if (r5 != 0) goto L1e4
            goto L1e6
        L1e4:
            r5 = 1
            goto L1e7
        L1e6:
            r5 = 0
        L1e7:
            T4.D r11 = T4.D.PREPEND
            if (r10 != r11) goto L1ee
            boolean r2 = r0.f32766d
            goto L21a
        L1ee:
            int[] r11 = androidx.paging.i0.a.f32774a
            int r2 = r2.ordinal()
            r2 = r11[r2]
            r11 = 1
            if (r2 == r11) goto L206
            if (r2 != r6) goto L200
            androidx.paging.x r2 = r9.f32881c
            boolean r2 = r2.f32874a
            goto L21a
        L200:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L206:
            androidx.paging.x r2 = r9.f32881c
            boolean r2 = r2.f32874a
            if (r2 == 0) goto L219
            if (r8 == 0) goto L217
            androidx.paging.x r2 = r8.f32881c
            if (r2 == 0) goto L217
            boolean r2 = r2.f32874a
            if (r2 != 0) goto L217
            goto L219
        L217:
            r2 = 1
            goto L21a
        L219:
            r2 = 0
        L21a:
            java.util.List<androidx.paging.n0<T>> r11 = r1.f32460b
            r12 = r11
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            boolean r13 = r12 instanceof java.util.Collection
            if (r13 == 0) goto L22e
            r13 = r12
            java.util.Collection r13 = (java.util.Collection) r13
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto L22e
        L22c:
            r12 = 1
            goto L247
        L22e:
            java.util.Iterator r12 = r12.iterator()
        L232:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L22c
            java.lang.Object r13 = r12.next()
            androidx.paging.n0 r13 = (androidx.paging.n0) r13
            java.util.List<T> r13 = r13.f32827b
            boolean r13 = r13.isEmpty()
            if (r13 != 0) goto L232
            r12 = 0
        L247:
            boolean r13 = r0.f32773k
            if (r13 == 0) goto L25a
            T4.D r13 = T4.D.PREPEND
            if (r10 != r13) goto L25a
            if (r12 == 0) goto L252
            goto L25a
        L252:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Additional prepend event after prepend state is done"
            r0.<init>(r1)
            throw r0
        L25a:
            boolean r13 = r0.f32772j
            if (r13 == 0) goto L26d
            T4.D r13 = T4.D.APPEND
            if (r10 != r13) goto L26d
            if (r12 == 0) goto L265
            goto L26d
        L265:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Additional append event after append state is done"
            r0.<init>(r1)
            throw r0
        L26d:
            androidx.paging.B r13 = r0.f32768f
            r13.c(r9)
            r0.f32769g = r8
            T4.D r8 = T4.D.APPEND
            if (r10 == r8) goto L27c
            int r8 = r1.f32461c
            r0.f32770h = r8
        L27c:
            T4.D r8 = T4.D.PREPEND
            if (r10 == r8) goto L284
            int r8 = r1.f32462d
            r0.f32771i = r8
        L284:
            T4.m0 r8 = r0.f32764b
            java.util.ArrayList r9 = r0.f32765c
            if (r12 == 0) goto L30d
            if (r5 != 0) goto L290
            if (r2 != 0) goto L290
            goto L30c
        L290:
            boolean r10 = r0.f32773k
            if (r10 == 0) goto L29a
            boolean r10 = r0.f32772j
            if (r10 == 0) goto L29a
            goto L30c
        L29a:
            boolean r10 = r9.isEmpty()
            if (r10 == 0) goto L30d
            if (r5 == 0) goto L2f9
            if (r2 == 0) goto L2f9
            boolean r6 = r0.f32773k
            if (r6 != 0) goto L2f9
            boolean r6 = r0.f32772j
            if (r6 != 0) goto L2f9
            r3.f32785a = r0
            r3.f32786b = r1
            r11 = 1
            r3.f32784Q = r11
            r2 = 0
            java.lang.Object r2 = r8.invoke(r2, r2, r3)
            if (r2 != r4) goto L1a2
            goto L739
        L2bc:
            r0.f32766d = r3
            r0.f32767e = r3
            r0.f32773k = r11
            r0.f32772j = r11
            if (r2 != 0) goto L2ca
            kotlin.jvm.internal.l.g(r1, r7)
            return r1
        L2ca:
            T4.D r13 = r1.f32459a
            int[] r0 = new int[]{r3}
            androidx.paging.n0 r4 = new androidx.paging.n0
            java.util.List r2 = Bd.c.l(r2)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            java.util.List r5 = Bd.c.l(r5)
            r4.<init>(r0, r2, r3, r5)
            java.util.List r14 = Bd.c.l(r4)
            androidx.paging.C$b r12 = new androidx.paging.C$b
            androidx.paging.y r0 = r1.f32463e
            androidx.paging.y r2 = r1.f32464f
            int r15 = r1.f32461c
            int r1 = r1.f32462d
            r17 = r0
            r16 = r1
            r18 = r2
            r12.<init>(r13, r14, r15, r16, r17, r18)
            return r12
        L2f9:
            if (r2 == 0) goto L303
            boolean r2 = r0.f32772j
            if (r2 != 0) goto L303
            r11 = 1
            r0.f32766d = r11
            goto L304
        L303:
            r11 = 1
        L304:
            if (r5 == 0) goto L30c
            boolean r2 = r0.f32773k
            if (r2 != 0) goto L30c
            r0.f32767e = r11
        L30c:
            return r1
        L30d:
            java.util.ArrayList r7 = new java.util.ArrayList
            int r10 = r11.size()
            r7.<init>(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            int r13 = r11.size()
            r10.<init>(r13)
            if (r12 != 0) goto L36a
            r13 = 0
        L322:
            int r14 = p042bi.o.s(r11)
            if (r13 >= r14) goto L339
            java.lang.Object r14 = r11.get(r13)
            androidx.paging.n0 r14 = (androidx.paging.n0) r14
            java.util.List<T> r14 = r14.f32827b
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L339
            int r13 = r13 + 1
            goto L322
        L339:
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r13)
            java.lang.Object r13 = r11.get(r13)
            androidx.paging.n0 r13 = (androidx.paging.n0) r13
            int r15 = p042bi.o.s(r11)
        L348:
            if (r15 <= 0) goto L35e
            java.lang.Object r18 = r11.get(r15)
            r6 = r18
            androidx.paging.n0 r6 = (androidx.paging.n0) r6
            java.util.List<T> r6 = r6.f32827b
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L35e
            int r15 = r15 + (-1)
            r6 = 2
            goto L348
        L35e:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r15)
            java.lang.Object r11 = r11.get(r15)
            androidx.paging.n0 r11 = (androidx.paging.n0) r11
            goto L36e
        L36a:
            r6 = 0
            r11 = 0
            r13 = 0
            r14 = 0
        L36e:
            if (r5 == 0) goto L3df
            boolean r5 = r0.f32773k
            if (r5 != 0) goto L3df
            r5 = 1
            r0.f32773k = r5
            if (r12 == 0) goto L380
            java.lang.Object r5 = p042bi.v.b0(r9)
            androidx.paging.n0 r5 = (androidx.paging.n0) r5
            goto L384
        L380:
            kotlin.jvm.internal.l.d(r13)
            r5 = r13
        L384:
            java.util.List<T> r9 = r5.f32827b
            java.lang.Object r9 = p042bi.v.b0(r9)
            r3.f32785a = r0
            r3.f32786b = r1
            r3.f32787c = r7
            r3.f32788d = r10
            r3.f32789e = r13
            r3.f32790f = r14
            r3.f32791g = r11
            r3.f32792h = r6
            r3.f32793j = r5
            r3.f32794k = r7
            r3.l = r2
            r3.f32795x = r12
            r15 = 2
            r3.f32784Q = r15
            r15 = 0
            java.lang.Object r8 = r8.invoke(r15, r9, r3)
            if (r8 != r4) goto L3ae
            goto L739
        L3ae:
            r15 = r14
            r14 = r0
            r0 = r12
            r12 = r15
            r19 = r7
            r18 = r10
            r15 = r13
            r13 = r1
            r1 = r2
            r2 = r6
            r6 = r8
            r8 = r5
            r5 = r19
        L3be:
            int r9 = r8.f32828c
            java.util.List<java.lang.Integer> r7 = r8.f32829d
            if (r7 == 0) goto L3d0
            java.lang.Object r7 = p042bi.v.b0(r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r10 = r7
            goto L3d1
        L3d0:
            r10 = 0
        L3d1:
            r7 = 0
            Bi.e.b(r5, r6, r7, r8, r9, r10)
            r6 = r12
            r12 = r0
            r0 = r6
            r6 = r2
            r10 = r18
            r7 = r19
            r2 = r1
            goto L3e4
        L3df:
            r15 = r14
            r14 = r0
            r0 = r15
            r15 = r13
            r13 = r1
        L3e4:
            if (r12 != 0) goto L6f7
            kotlin.jvm.internal.l.d(r0)
            int r1 = r0.intValue()
            r9 = r0
            r0 = r1
            r5 = r7
            r8 = r11
            r1 = 0
            r7 = r6
            r11 = r10
            r10 = r15
        L3f5:
            if (r1 >= r0) goto L43f
            java.util.List<androidx.paging.n0<T>> r6 = r13.f32460b
            java.lang.Object r6 = r6.get(r1)
            androidx.paging.n0 r6 = (androidx.paging.n0) r6
            T4.m0 r15 = r14.f32764b
            r3.f32785a = r14
            r3.f32786b = r13
            r3.f32787c = r5
            r3.f32788d = r11
            r3.f32789e = r10
            r3.f32790f = r9
            r3.f32791g = r8
            r3.f32792h = r7
            r3.f32793j = r5
            r18 = r7
            r7 = 0
            r3.f32794k = r7
            r3.l = r2
            r3.f32795x = r12
            r3.f32796y = r1
            r3.f32781H = r0
            r7 = 3
            r3.f32784Q = r7
            java.lang.Object r6 = Bi.e.h(r6, r15, r3)
            if (r6 != r4) goto L42b
            goto L739
        L42b:
            r7 = r2
            r2 = r6
            r6 = r12
            r12 = r10
            r10 = r8
            r8 = r5
        L431:
            r8.add(r2)
            r17 = 1
            int r1 = r1 + 1
            r2 = r7
            r8 = r10
            r10 = r12
            r7 = r18
            r12 = r6
            goto L3f5
        L43f:
            r18 = r7
            T4.D r0 = r13.f32459a
            T4.D r1 = T4.D.APPEND
            if (r0 != r1) goto L4b2
            java.util.ArrayList r0 = r14.f32765c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4b2
            java.util.ArrayList r0 = r14.f32765c
            java.lang.Object r0 = p042bi.v.l0(r0)
            androidx.paging.n0 r0 = (androidx.paging.n0) r0
            java.util.List<T> r1 = r0.f32827b
            java.lang.Object r1 = p042bi.v.l0(r1)
            kotlin.jvm.internal.l.d(r10)
            java.util.List<T> r6 = r10.f32827b
            java.lang.Object r6 = p042bi.v.b0(r6)
            r3.f32785a = r14
            r3.f32786b = r13
            r3.f32787c = r5
            r3.f32788d = r11
            r3.f32789e = r10
            r3.f32790f = r9
            r3.f32791g = r8
            r7 = r18
            r3.f32792h = r7
            r3.f32793j = r0
            r15 = 0
            r3.f32794k = r15
            r3.l = r2
            r3.f32795x = r12
            r15 = 4
            r3.f32784Q = r15
            T4.m0 r15 = r14.f32764b
            java.lang.Object r1 = r15.invoke(r1, r6, r3)
            if (r1 != r4) goto L48e
            goto L739
        L48e:
            r6 = r1
            r1 = r2
            r2 = r7
            r7 = r0
            r0 = r12
            goto L12a
        L495:
            int r9 = r8.f32828c
            java.util.List<java.lang.Integer> r10 = r8.f32829d
            if (r10 == 0) goto L4a6
            java.lang.Object r10 = p042bi.v.b0(r10)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            goto L4a7
        L4a6:
            r10 = 0
        L4a7:
            Bi.e.b(r5, r6, r7, r8, r9, r10)
            r7 = r2
            r2 = r8
            r8 = r11
            r9 = r12
            r10 = r13
            r12 = r14
            r13 = r15
            goto L4ba
        L4b2:
            r7 = r18
            r1 = r2
            r2 = r10
            r10 = r11
            r0 = r12
            r12 = r13
            r13 = r14
        L4ba:
            kotlin.jvm.internal.l.d(r2)
            r13.getClass()
            androidx.paging.n0 r6 = d(r2)
            r10.add(r6)
            r3.f32785a = r13
            r3.f32786b = r12
            r3.f32787c = r5
            r3.f32788d = r10
            r3.f32789e = r9
            r3.f32790f = r8
            r3.f32791g = r7
            r3.f32792h = r5
            r15 = 0
            r3.f32793j = r15
            r3.f32794k = r15
            r3.l = r1
            r3.f32795x = r0
            r6 = 5
            r3.f32784Q = r6
            T4.m0 r6 = r13.f32764b
            java.lang.Object r2 = Bi.e.h(r2, r6, r3)
            if (r2 != r4) goto L4ed
            goto L739
        L4ed:
            r11 = r5
        L4ee:
            r5.add(r2)
            java.util.List<androidx.paging.n0<T>> r2 = r12.f32460b
            int r5 = r9.intValue()
            kotlin.jvm.internal.l.d(r7)
            int r6 = r7.intValue()
            r17 = 1
            int r6 = r6 + 1
            java.util.List r2 = r2.subList(r5, r6)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L6ef
            java.lang.Object r5 = r2.next()
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r8
            r8 = r2
        L51c:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L618
            java.lang.Object r2 = r8.next()
            androidx.paging.n0 r2 = (androidx.paging.n0) r2
            androidx.paging.n0 r5 = (androidx.paging.n0) r5
            java.util.List<T> r6 = r2.f32827b
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L5b9
            T4.m0 r6 = r14.f32764b
            java.util.List<T> r9 = r5.f32827b
            java.lang.Object r9 = p042bi.v.l0(r9)
            java.util.List<T> r15 = r2.f32827b
            java.lang.Object r15 = p042bi.v.b0(r15)
            r3.f32785a = r14
            r3.f32786b = r13
            r3.f32787c = r12
            r3.f32788d = r11
            r3.f32789e = r10
            r3.f32790f = r7
            r3.f32791g = r8
            r3.f32792h = r2
            r3.f32793j = r5
            r24 = r2
            r2 = 0
            r3.f32794k = r2
            r3.l = r1
            r3.f32795x = r0
            r2 = 6
            r3.f32784Q = r2
            java.lang.Object r2 = r6.invoke(r9, r15, r3)
            if (r2 != r4) goto L568
            goto L739
        L568:
            r6 = r2
            r2 = r8
            r15 = r14
            r8 = r24
            r14 = r13
            r13 = r11
            r11 = r7
            goto Ldd
        L572:
            T4.D r9 = r14.f32459a
            T4.D r10 = T4.D.PREPEND
            if (r9 != r10) goto L57d
            r24 = r0
            int r0 = r7.f32828c
            goto L581
        L57d:
            r24 = r0
            int r0 = r8.f32828c
        L581:
            if (r9 != r10) goto L59b
            java.util.List<java.lang.Integer> r9 = r7.f32829d
            if (r9 == 0) goto L594
            java.lang.Object r9 = p042bi.v.l0(r9)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
        L591:
            r10 = r9
            r9 = r0
            goto L5ac
        L594:
            java.util.List<T> r9 = r7.f32827b
            int r9 = p042bi.o.s(r9)
            goto L591
        L59b:
            java.util.List<java.lang.Integer> r9 = r8.f32829d
            if (r9 == 0) goto L5aa
            java.lang.Object r9 = p042bi.v.b0(r9)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            goto L591
        L5aa:
            r9 = r0
            r10 = 0
        L5ac:
            Bi.e.b(r5, r6, r7, r8, r9, r10)
            r0 = r24
            r10 = r8
            r8 = r14
            r9 = r15
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r2
            goto L5c6
        L5b9:
            r24 = r2
            r9 = r7
            r7 = r5
            r5 = r12
            r12 = r9
            r9 = r14
            r14 = r11
            r11 = r8
            r8 = r13
            r13 = r10
            r10 = r24
        L5c6:
            java.util.List<T> r2 = r10.f32827b
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L5da
            r9.getClass()
            androidx.paging.n0 r2 = d(r10)
            r14.add(r2)
        L5da:
            T4.m0 r2 = r9.f32764b
            r3.f32785a = r9
            r3.f32786b = r8
            r3.f32787c = r5
            r3.f32788d = r14
            r3.f32789e = r13
            r3.f32790f = r12
            r3.f32791g = r11
            r3.f32792h = r10
            r3.f32793j = r7
            r3.f32794k = r5
            r3.l = r1
            r3.f32795x = r0
            r6 = 7
            r3.f32784Q = r6
            java.lang.Object r2 = Bi.e.h(r10, r2, r3)
            if (r2 != r4) goto L5ff
            goto L739
        L5ff:
            r15 = r5
            goto Lad
        L602:
            r5.add(r2)
            java.util.List<T> r2 = r10.f32827b
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L611
            r5 = r10
            goto L612
        L611:
            r5 = r7
        L612:
            r7 = r12
            r10 = r13
            r12 = r15
            r13 = r6
            goto L51c
        L618:
            T4.D r2 = r13.f32459a
            T4.D r5 = T4.D.PREPEND
            if (r2 != r5) goto L684
            java.util.ArrayList r2 = r14.f32765c
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L684
            java.util.ArrayList r2 = r14.f32765c
            java.lang.Object r2 = p042bi.v.b0(r2)
            r5 = r2
            androidx.paging.n0 r5 = (androidx.paging.n0) r5
            kotlin.jvm.internal.l.d(r10)
            java.util.List<T> r2 = r10.f32827b
            java.lang.Object r2 = p042bi.v.l0(r2)
            java.util.List<T> r6 = r5.f32827b
            java.lang.Object r6 = p042bi.v.b0(r6)
            r3.f32785a = r14
            r3.f32786b = r13
            r3.f32787c = r12
            r3.f32788d = r11
            r3.f32789e = r10
            r3.f32790f = r7
            r3.f32791g = r5
            r15 = 0
            r3.f32792h = r15
            r3.f32793j = r15
            r3.f32794k = r15
            r3.l = r1
            r3.f32795x = r0
            r8 = 8
            r3.f32784Q = r8
            T4.m0 r8 = r14.f32764b
            java.lang.Object r2 = r8.invoke(r2, r6, r3)
            if (r2 != r4) goto L81
            goto L739
        L665:
            int r9 = r7.f32828c
            java.util.List<java.lang.Integer> r10 = r7.f32829d
            if (r10 == 0) goto L676
            java.lang.Object r10 = p042bi.v.l0(r10)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            goto L67c
        L676:
            java.util.List<T> r10 = r7.f32827b
            int r10 = p042bi.o.s(r10)
        L67c:
            Bi.e.b(r5, r6, r7, r8, r9, r10)
            r10 = r7
            r7 = r2
            r12 = r0
            r2 = r1
            goto L687
        L684:
            r5 = r12
            r2 = r1
            r12 = r0
        L687:
            int r0 = r7.intValue()
            r17 = 1
            int r0 = r0 + 1
            java.util.List<androidx.paging.n0<T>> r1 = r13.f32460b
            int r1 = p042bi.o.s(r1)
            if (r0 > r1) goto L6e7
            r7 = r1
            r1 = r0
            r0 = r7
            r7 = r10
            r10 = r5
            r5 = r12
            r12 = r11
            r11 = r7
            r7 = r2
            r15 = r14
            r14 = r13
        L6a2:
            java.util.List<androidx.paging.n0<T>> r2 = r14.f32460b
            java.lang.Object r2 = r2.get(r1)
            androidx.paging.n0 r2 = (androidx.paging.n0) r2
            T4.m0 r6 = r15.f32764b
            r3.f32785a = r15
            r3.f32786b = r14
            r3.f32787c = r10
            r3.f32788d = r12
            r3.f32789e = r11
            r3.f32790f = r10
            r8 = 0
            r3.f32791g = r8
            r3.f32792h = r8
            r3.f32793j = r8
            r3.f32794k = r8
            r3.l = r7
            r3.f32795x = r5
            r3.f32796y = r1
            r3.f32781H = r0
            r8 = 9
            r3.f32784Q = r8
            java.lang.Object r2 = Bi.e.h(r2, r6, r3)
            if (r2 != r4) goto L6d5
            goto L739
        L6d5:
            r13 = r10
        L6d6:
            r10.add(r2)
            if (r1 == r0) goto L6df
            int r1 = r1 + 1
            r10 = r13
            goto L6a2
        L6df:
            r1 = r3
            r2 = r7
            r10 = r12
            r0 = r13
            r6 = r14
            r3 = r15
            r12 = r5
            goto L6fa
        L6e7:
            r0 = r11
            r11 = r10
            r10 = r0
            r1 = r3
            r0 = r5
        L6ec:
            r6 = r13
            r3 = r14
            goto L6fa
        L6ef:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Empty collection can't be reduced."
            r0.<init>(r1)
            throw r0
        L6f7:
            r1 = r3
            r0 = r7
            goto L6ec
        L6fa:
            if (r2 == 0) goto L762
            boolean r2 = r3.f32772j
            if (r2 != 0) goto L762
            r5 = 1
            r3.f32772j = r5
            if (r12 == 0) goto L70e
            java.util.ArrayList r2 = r3.f32765c
            java.lang.Object r2 = p042bi.v.l0(r2)
            androidx.paging.n0 r2 = (androidx.paging.n0) r2
            goto L712
        L70e:
            kotlin.jvm.internal.l.d(r11)
            r2 = r11
        L712:
            java.util.List<T> r5 = r2.f32827b
            java.lang.Object r5 = p042bi.v.l0(r5)
            r1.f32785a = r3
            r1.f32786b = r6
            r1.f32787c = r0
            r1.f32788d = r10
            r1.f32789e = r2
            r1.f32790f = r0
            r15 = 0
            r1.f32791g = r15
            r1.f32792h = r15
            r1.f32793j = r15
            r1.f32794k = r15
            r7 = 10
            r1.f32784Q = r7
            T4.m0 r7 = r3.f32764b
            java.lang.Object r1 = r7.invoke(r5, r15, r1)
            if (r1 != r4) goto L73a
        L739:
            return r4
        L73a:
            r5 = r0
            r11 = r5
            r12 = r1
            r13 = r2
            r4 = r10
        L73f:
            int r15 = r13.f32828c
            java.util.List<java.lang.Integer> r0 = r13.f32829d
            if (r0 == 0) goto L752
            java.lang.Object r0 = p042bi.v.l0(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L74f:
            r16 = r0
            goto L759
        L752:
            java.util.List<T> r0 = r13.f32827b
            int r0 = p042bi.o.s(r0)
            goto L74f
        L759:
            r14 = 0
            Bi.e.b(r11, r12, r13, r14, r15, r16)
            r10 = r4
            r19 = r5
        L760:
            r0 = 0
            goto L765
        L762:
            r19 = r0
            goto L760
        L765:
            r3.f32766d = r0
            r3.f32767e = r0
            T4.D r1 = r6.f32459a
            T4.D r2 = T4.D.APPEND
            java.util.ArrayList r3 = r3.f32765c
            if (r1 != r2) goto L775
            r3.addAll(r10)
            goto L778
        L775:
            r3.addAll(r0, r10)
        L778:
            androidx.paging.C$b r17 = new androidx.paging.C$b
            androidx.paging.y r0 = r6.f32463e
            androidx.paging.y r1 = r6.f32464f
            T4.D r2 = r6.f32459a
            int r3 = r6.f32461c
            int r4 = r6.f32462d
            r22 = r0
            r23 = r1
            r18 = r2
            r20 = r3
            r21 = r4
            r17.<init>(r18, r19, r20, r21, r22, r23)
            return r17
    }

    public final java.lang.Object c(androidx.paging.C.d r11, p150gi.c r12) {
            r10 = this;
            boolean r0 = r12 instanceof androidx.paging.l0
            if (r0 == 0) goto L13
            r0 = r12
            androidx.paging.l0 r0 = (androidx.paging.l0) r0
            int r1 = r0.f32812j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32812j = r1
            goto L18
        L13:
            androidx.paging.l0 r0 = new androidx.paging.l0
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f32810g
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f32812j
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            int r10 = r0.f32809f
            int r11 = r0.f32808e
            java.lang.Object r2 = r0.f32807d
            java.util.List r4 = r0.f32806c
            java.util.List r4 = (java.util.List) r4
            androidx.paging.C$d r5 = r0.f32805b
            androidx.paging.i0 r6 = r0.f32804a
            p020ai.r.b(r12)
            r9 = r6
            r6 = r10
            r10 = r9
            goto L81
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L40:
            p020ai.r.b(r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.List<T> r2 = r11.f32467a
            int r2 = r2.size()
            if (r2 < 0) goto L96
            r4 = 0
        L51:
            java.util.List<T> r5 = r11.f32467a
            int r6 = r4 + (-1)
            java.lang.Object r5 = p042bi.v.e0(r6, r5)
            java.util.List<T> r6 = r11.f32467a
            java.lang.Object r6 = p042bi.v.e0(r4, r6)
            T4.m0 r7 = r10.f32764b
            r0.f32804a = r10
            r0.f32805b = r11
            r8 = r12
            java.util.List r8 = (java.util.List) r8
            r0.f32806c = r8
            r0.f32807d = r6
            r0.f32808e = r4
            r0.f32809f = r2
            r0.f32812j = r3
            java.lang.Object r5 = r7.invoke(r5, r6, r0)
            if (r5 != r1) goto L79
            return r1
        L79:
            r9 = r5
            r5 = r11
            r11 = r4
            r4 = r12
            r12 = r9
            r9 = r6
            r6 = r2
            r2 = r9
        L81:
            if (r12 == 0) goto L86
            r4.add(r12)
        L86:
            if (r2 == 0) goto L8b
            r4.add(r2)
        L8b:
            if (r11 == r6) goto L94
            int r11 = r11 + 1
            r12 = r4
            r2 = r6
            r4 = r11
            r11 = r5
            goto L51
        L94:
            r12 = r4
            r11 = r5
        L96:
            androidx.paging.C$d r10 = new androidx.paging.C$d
            r11.getClass()
            r10.<init>(r12)
            return r10
    }
}

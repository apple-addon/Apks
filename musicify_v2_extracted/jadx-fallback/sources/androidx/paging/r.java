package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.G f32844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.paging.T.d f32845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.paging.b0<K, V> f32846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.C f32847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nj.C f32848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.paging.C2934g f32849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.paging.r.a<K> f32850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f32851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.paging.C2945s f32852i;

    /* JADX INFO: compiled from: MusicApp */
    public interface a<K> {
        K e();

        K g();
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32853a = null;

        static {
                T4.D[] r0 = T4.D.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T4.D r1 = T4.D.PREPEND     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T4.D r1 = T4.D.APPEND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.paging.r.b.f32853a = r0
                return
        }
    }

    public r(Nj.G r2, androidx.paging.T.d r3, androidx.paging.b0 r4, Nj.C r5, Nj.C r6, androidx.paging.C2934g r7, androidx.paging.r.a r8) {
            r1 = this;
            java.lang.String r0 = "pagedListScope"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "notifyDispatcher"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "fetchDispatcher"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "keyProvider"
            kotlin.jvm.internal.l.g(r8, r0)
            r1.<init>()
            r1.f32844a = r2
            r1.f32845b = r3
            r1.f32846c = r4
            r1.f32847d = r5
            r1.f32848e = r6
            r1.f32849f = r7
            r1.f32850g = r8
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r3 = 0
            r2.<init>(r3)
            r1.f32851h = r2
            androidx.paging.s r2 = new androidx.paging.s
            r2.<init>(r1)
            r1.f32852i = r2
            return
    }

    public final void a(T4.D r18, androidx.paging.b0.b.C0388b<K, V> r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.util.concurrent.atomic.AtomicBoolean r3 = r0.f32851h
            boolean r3 = r3.get()
            if (r3 == 0) goto Lf
            return
        Lf:
            androidx.paging.g r3 = r0.f32849f
            java.lang.String r4 = "type"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "page"
            kotlin.jvm.internal.l.g(r2, r4)
            androidx.paging.V<T> r4 = r3.f32608d
            int r5 = r4.f32632b
            int r6 = r4.f32637g
            int r6 = r6 + r5
            int r7 = r4.f32636f
            r8 = 2
            int r7 = r7 / r8
            int r7 = r7 + r5
            r5 = 1
            r9 = 0
            if (r6 <= r7) goto L2d
            r6 = r5
            goto L2e
        L2d:
            r6 = r9
        L2e:
            java.util.ArrayList r7 = r4.f32631a
            java.util.List<Value> r10 = r2.f32697a
            boolean r11 = r3.f32736W
            int r12 = r3.f32611g
            androidx.paging.T$d r13 = r3.f32609e
            if (r11 == 0) goto L55
            r13.getClass()
            int r14 = r10.size()
            int r15 = r4.f32636f
            int r15 = r15 + r14
            r14 = 2147483647(0x7fffffff, float:NaN)
            if (r15 <= r14) goto L55
            int r14 = r7.size()
            if (r14 <= r5) goto L55
            int r14 = r4.f32636f
            if (r14 < r12) goto L55
            r14 = r5
            goto L56
        L55:
            r14 = r9
        L56:
            T4.D r15 = T4.D.APPEND
            if (r1 != r15) goto Laa
            if (r14 == 0) goto L64
            if (r6 != 0) goto L64
            r3.f32730L = r9
            r16 = r5
            goto L100
        L64:
            int r14 = r10.size()
            if (r14 != 0) goto L6d
            r16 = r5
            goto L93
        L6d:
            r7.add(r2)
            int r2 = r4.f32636f
            int r2 = r2 + r14
            r4.f32636f = r2
            int r2 = r4.f32633c
            int r2 = java.lang.Math.min(r2, r14)
            int r15 = r14 - r2
            if (r2 == 0) goto L84
            int r8 = r4.f32633c
            int r8 = r8 - r2
            r4.f32633c = r8
        L84:
            int r8 = r4.f32632b
            r16 = r5
            int r5 = r4.f32636f
            int r8 = r8 + r5
            int r8 = r8 - r14
            r3.y(r8, r2)
            int r8 = r8 + r2
            r3.A(r8, r15)
        L93:
            int r2 = r3.f32730L
            int r5 = r10.size()
            int r2 = r2 - r5
            r3.f32730L = r2
            if (r2 <= 0) goto L100
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L100
        La7:
            r2 = r16
            goto L101
        Laa:
            r16 = r5
            T4.D r5 = T4.D.PREPEND
            if (r1 != r5) goto L1e6
            if (r14 == 0) goto Lb7
            if (r6 == 0) goto Lb7
            r3.f32729H = r9
            goto L100
        Lb7:
            int r5 = r10.size()
            if (r5 != 0) goto Lbe
            goto Leb
        Lbe:
            r7.add(r9, r2)
            int r2 = r4.f32636f
            int r2 = r2 + r5
            r4.f32636f = r2
            int r2 = r4.f32632b
            int r2 = java.lang.Math.min(r2, r5)
            int r5 = r5 - r2
            if (r2 == 0) goto Ld4
            int r8 = r4.f32632b
            int r8 = r8 - r2
            r4.f32632b = r8
        Ld4:
            int r8 = r4.f32634d
            int r8 = r8 - r5
            r4.f32634d = r8
            int r8 = r4.f32632b
            r3.y(r8, r2)
            r3.A(r9, r5)
            int r2 = r3.f32733T
            int r2 = r2 + r5
            r3.f32733T = r2
            int r2 = r3.f32734U
            int r2 = r2 + r5
            r3.f32734U = r2
        Leb:
            int r2 = r3.f32729H
            int r5 = r10.size()
            int r2 = r2 - r5
            r3.f32729H = r2
            if (r2 <= 0) goto L100
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L100
            goto La7
        L100:
            r2 = r9
        L101:
            androidx.paging.x$c r5 = androidx.paging.AbstractC2950x.c.f32877c
            if (r11 == 0) goto L1b4
            androidx.paging.r<K, V> r8 = r3.f32737X
            if (r6 == 0) goto L15b
            androidx.paging.s r6 = r8.f32852i
            androidx.paging.x r6 = r6.f32623b
            boolean r6 = r6 instanceof androidx.paging.AbstractC2950x.b
            if (r6 != 0) goto L1b4
            boolean r6 = r3.f32735V
            r13.getClass()
            r11 = r9
        L117:
            boolean r13 = r4.r(r12, r9)
            if (r13 == 0) goto L130
            java.lang.Object r13 = r7.remove(r9)
            androidx.paging.b0$b$b r13 = (androidx.paging.b0.b.C0388b) r13
            java.util.List<Value> r13 = r13.f32697a
            int r13 = r13.size()
            int r11 = r11 + r13
            int r14 = r4.f32636f
            int r14 = r14 - r13
            r4.f32636f = r14
            goto L117
        L130:
            int r7 = r4.f32637g
            int r7 = r7 - r11
            if (r7 >= 0) goto L136
            goto L137
        L136:
            r9 = r7
        L137:
            r4.f32637g = r9
            if (r11 <= 0) goto L151
            if (r6 == 0) goto L147
            int r6 = r4.f32632b
            int r7 = r6 + r11
            r4.f32632b = r7
            r3.y(r6, r11)
            goto L151
        L147:
            int r6 = r4.f32634d
            int r6 = r6 + r11
            r4.f32634d = r6
            int r4 = r4.f32632b
            r3.F(r4, r11)
        L151:
            if (r11 <= 0) goto L1b4
            androidx.paging.s r4 = r8.f32852i
            T4.D r6 = T4.D.PREPEND
            r4.b(r6, r5)
            goto L1b4
        L15b:
            androidx.paging.s r6 = r8.f32852i
            androidx.paging.x r6 = r6.f32624c
            boolean r6 = r6 instanceof androidx.paging.AbstractC2950x.b
            if (r6 != 0) goto L1b4
            boolean r6 = r3.f32735V
            r13.getClass()
        L168:
            int r11 = r7.size()
            int r11 = r11 + (-1)
            boolean r11 = r4.r(r12, r11)
            if (r11 == 0) goto L18d
            int r11 = r7.size()
            int r11 = r11 + (-1)
            java.lang.Object r11 = r7.remove(r11)
            androidx.paging.b0$b$b r11 = (androidx.paging.b0.b.C0388b) r11
            java.util.List<Value> r11 = r11.f32697a
            int r11 = r11.size()
            int r9 = r9 + r11
            int r13 = r4.f32636f
            int r13 = r13 - r11
            r4.f32636f = r13
            goto L168
        L18d:
            int r7 = r4.f32637g
            int r11 = r4.f32636f
            int r12 = r11 + (-1)
            if (r7 <= r12) goto L196
            r7 = r12
        L196:
            r4.f32637g = r7
            if (r9 <= 0) goto L1ab
            int r7 = r4.f32632b
            int r7 = r7 + r11
            if (r6 == 0) goto L1a8
            int r6 = r4.f32633c
            int r6 = r6 + r9
            r4.f32633c = r6
            r3.y(r7, r9)
            goto L1ab
        L1a8:
            r3.F(r7, r9)
        L1ab:
            if (r9 <= 0) goto L1b4
            androidx.paging.s r4 = r8.f32852i
            T4.D r6 = T4.D.APPEND
            r4.b(r6, r5)
        L1b4:
            r3.H(r1, r10)
            if (r2 == 0) goto L1d8
            int[] r2 = androidx.paging.r.b.f32853a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = r16
            if (r1 == r2) goto L1d4
            r2 = 2
            if (r1 != r2) goto L1cc
            r0.b()
            return
        L1cc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Can only fetch more during append/prepend"
            r0.<init>(r1)
            throw r0
        L1d4:
            r0.c()
            return
        L1d8:
            androidx.paging.s r0 = r0.f32852i
            boolean r2 = r10.isEmpty()
            if (r2 == 0) goto L1e2
            androidx.paging.x$c r5 = androidx.paging.AbstractC2950x.c.f32876b
        L1e2:
            r0.b(r1, r5)
            return
        L1e6:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "unexpected result type "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
    }

    public final void b() {
            r5 = this;
            androidx.paging.r$a<K> r0 = r5.f32850g
            java.lang.Object r0 = r0.e()
            if (r0 != 0) goto L15
            T4.D r0 = T4.D.APPEND
            androidx.paging.b0$b$b r1 = androidx.paging.b0.b.C0388b.f32696f
            java.lang.String r2 = "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>"
            kotlin.jvm.internal.l.e(r1, r2)
            r5.a(r0, r1)
            return
        L15:
            androidx.paging.s r1 = r5.f32852i
            T4.D r2 = T4.D.APPEND
            androidx.paging.x$b r3 = androidx.paging.AbstractC2950x.b.f32875b
            r1.b(r2, r3)
            androidx.paging.b0$a$a r1 = new androidx.paging.b0$a$a
            androidx.paging.T$d r3 = r5.f32845b
            int r4 = r3.f32614a
            boolean r3 = r3.f32616c
            r1.<init>(r4, r0, r3)
            androidx.paging.t r0 = new androidx.paging.t
            r3 = 0
            r0.<init>(r5, r1, r2, r3)
            Nj.C r1 = r5.f32848e
            r2 = 2
            Nj.G r5 = r5.f32844a
            Nj.C1699g.c(r5, r1, r3, r0, r2)
            return
    }

    public final void c() {
            r5 = this;
            androidx.paging.r$a<K> r0 = r5.f32850g
            java.lang.Object r0 = r0.g()
            if (r0 != 0) goto L15
            T4.D r0 = T4.D.PREPEND
            androidx.paging.b0$b$b r1 = androidx.paging.b0.b.C0388b.f32696f
            java.lang.String r2 = "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>"
            kotlin.jvm.internal.l.e(r1, r2)
            r5.a(r0, r1)
            return
        L15:
            androidx.paging.s r1 = r5.f32852i
            T4.D r2 = T4.D.PREPEND
            androidx.paging.x$b r3 = androidx.paging.AbstractC2950x.b.f32875b
            r1.b(r2, r3)
            androidx.paging.b0$a$b r1 = new androidx.paging.b0$a$b
            androidx.paging.T$d r3 = r5.f32845b
            int r4 = r3.f32614a
            boolean r3 = r3.f32616c
            r1.<init>(r4, r0, r3)
            androidx.paging.t r0 = new androidx.paging.t
            r3 = 0
            r0.<init>(r5, r1, r2, r3)
            Nj.C r1 = r5.f32848e
            r2 = 2
            Nj.G r5 = r5.f32844a
            Nj.C1699g.c(r5, r1, r3, r0, r2)
            return
    }
}

package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2939l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p042bi.C3148l<androidx.paging.n0<T>> f32799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.paging.B f32800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.paging.C2951y f32801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32802f;

    /* JADX INFO: renamed from: androidx.paging.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32803a = null;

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
                T4.D r1 = T4.D.REFRESH     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.paging.C2939l.a.f32803a = r0
                return
        }
    }

    public C2939l() {
            r1 = this;
            r1.<init>()
            bi.l r0 = new bi.l
            r0.<init>()
            r1.f32799c = r0
            androidx.paging.B r0 = new androidx.paging.B
            r0.<init>()
            r1.f32800d = r0
            return
    }

    public final void a(androidx.paging.C<T> r8) {
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 1
            r7.f32802f = r0
            boolean r1 = r8 instanceof androidx.paging.C.b
            r2 = 2
            r3 = 0
            bi.l<androidx.paging.n0<T>> r4 = r7.f32799c
            androidx.paging.B r5 = r7.f32800d
            if (r1 == 0) goto L6c
            androidx.paging.C$b r8 = (androidx.paging.C.b) r8
            androidx.paging.y r1 = r8.f32463e
            r5.c(r1)
            androidx.paging.y r1 = r8.f32464f
            r7.f32801e = r1
            int[] r1 = androidx.paging.C2939l.a.f32803a
            T4.D r5 = r8.f32459a
            int r5 = r5.ordinal()
            r1 = r1[r5]
            int r5 = r8.f32461c
            java.util.List<androidx.paging.n0<T>> r6 = r8.f32460b
            if (r1 == r0) goto L4b
            int r8 = r8.f32462d
            if (r1 == r2) goto L43
            r0 = 3
            if (r1 == r0) goto L36
            goto Ld2
        L36:
            r4.clear()
            r7.f32798b = r8
            r7.f32797a = r5
            java.util.Collection r6 = (java.util.Collection) r6
            r4.addAll(r6)
            return
        L43:
            r7.f32798b = r8
            java.util.Collection r6 = (java.util.Collection) r6
            r4.addAll(r6)
            return
        L4b:
            r7.f32797a = r5
            int r7 = r6.size()
            int r7 = r7 - r0
            r8 = -1
            int r0 = P0.o.k(r7, r3, r8)
            ui.e r1 = new ui.e
            r1.<init>(r7, r0, r8)
        L5c:
            boolean r7 = r1.f76981c
            if (r7 == 0) goto Ld2
            int r7 = r1.a()
            java.lang.Object r7 = r6.get(r7)
            r4.addFirst(r7)
            goto L5c
        L6c:
            boolean r1 = r8 instanceof androidx.paging.C.a
            if (r1 == 0) goto Lab
            androidx.paging.C$a r8 = (androidx.paging.C.a) r8
            androidx.paging.x$c r1 = androidx.paging.AbstractC2950x.c.f32877c
            T4.D r6 = r8.f32453a
            r5.b(r6, r1)
            int[] r1 = androidx.paging.C2939l.a.f32803a
            int r5 = r6.ordinal()
            r1 = r1[r5]
            int r5 = r8.f32456d
            if (r1 == r0) goto L9d
            if (r1 != r2) goto L95
            r7.f32798b = r5
            int r7 = r8.b()
        L8d:
            if (r3 >= r7) goto Ld2
            r4.removeLast()
            int r3 = r3 + 1
            goto L8d
        L95:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Page drop type must be prepend or append"
            r7.<init>(r8)
            throw r7
        L9d:
            r7.f32797a = r5
            int r7 = r8.b()
        La3:
            if (r3 >= r7) goto Ld2
            r4.removeFirst()
            int r3 = r3 + 1
            goto La3
        Lab:
            boolean r0 = r8 instanceof androidx.paging.C.c
            if (r0 == 0) goto Lbb
            androidx.paging.C$c r8 = (androidx.paging.C.c) r8
            androidx.paging.y r0 = r8.f32465a
            r5.c(r0)
            androidx.paging.y r8 = r8.f32466b
            r7.f32801e = r8
            return
        Lbb:
            boolean r0 = r8 instanceof androidx.paging.C.d
            if (r0 == 0) goto Ld2
            androidx.paging.C$d r8 = (androidx.paging.C.d) r8
            r4.clear()
            r7.f32798b = r3
            r7.f32797a = r3
            androidx.paging.n0 r7 = new androidx.paging.n0
            java.util.List<T> r8 = r8.f32467a
            r7.<init>(r3, r8)
            r4.addLast(r7)
        Ld2:
            return
    }

    public final java.util.List<androidx.paging.C<T>> b() {
            r9 = this;
            boolean r0 = r9.f32802f
            if (r0 != 0) goto L7
            bi.x r9 = p042bi.x.f36258a
            return r9
        L7:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            androidx.paging.B r1 = r9.f32800d
            androidx.paging.y r7 = r1.d()
            bi.l<androidx.paging.n0<T>> r1 = r9.f32799c
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L31
            androidx.paging.C$b<java.lang.Object> r2 = androidx.paging.C.b.f32458g
            java.util.List r4 = p042bi.v.M0(r1)
            int r5 = r9.f32797a
            int r6 = r9.f32798b
            androidx.paging.y r8 = r9.f32801e
            androidx.paging.C$b r2 = new androidx.paging.C$b
            T4.D r3 = T4.D.REFRESH
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.add(r2)
            return r0
        L31:
            androidx.paging.C$c r1 = new androidx.paging.C$c
            androidx.paging.y r9 = r9.f32801e
            r1.<init>(r7, r9)
            r0.add(r1)
            return r0
    }
}

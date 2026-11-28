package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<T> extends p522zh.c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T[] f7734b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Ih.i.c<T> {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Th.a<? super T> f7735d;

        public a(Th.a<? super T> r1, T[] r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f7735d = r1
                return
        }

        @Override // Ih.i.c
        public final void a() {
                r5 = this;
                T[] r0 = r5.f7737a
                int r1 = r0.length
                Th.a<? super T> r2 = r5.f7735d
                int r3 = r5.f7738b
            L7:
                if (r3 == r1) goto L29
                boolean r4 = r5.f7739c
                if (r4 == 0) goto Le
                goto L2d
            Le:
                r4 = r0[r3]
                if (r4 != 0) goto L23
                java.lang.NullPointerException r5 = new java.lang.NullPointerException
                java.lang.String r0 = "The element at index "
                java.lang.String r1 = " is null"
                java.lang.String r0 = J3.C1358q.d(r3, r0, r1)
                r5.<init>(r0)
                r2.onError(r5)
                return
            L23:
                r2.f(r4)
                int r3 = r3 + 1
                goto L7
            L29:
                boolean r5 = r5.f7739c
                if (r5 == 0) goto L2e
            L2d:
                return
            L2e:
                r2.b()
                return
        }

        @Override // Ih.i.c
        public final void b(long r11) {
                r10 = this;
                T[] r0 = r10.f7737a
                int r1 = r0.length
                int r2 = r10.f7738b
                Th.a<? super T> r3 = r10.f7735d
                r4 = 0
            L9:
                r6 = r4
            La:
                int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r8 == 0) goto L36
                if (r2 == r1) goto L36
                boolean r8 = r10.f7739c
                if (r8 == 0) goto L15
                goto L53
            L15:
                r8 = r0[r2]
                if (r8 != 0) goto L2a
                java.lang.NullPointerException r10 = new java.lang.NullPointerException
                java.lang.String r11 = "The element at index "
                java.lang.String r12 = " is null"
                java.lang.String r11 = J3.C1358q.d(r2, r11, r12)
                r10.<init>(r11)
                r3.onError(r10)
                return
            L2a:
                boolean r8 = r3.f(r8)
                if (r8 == 0) goto L33
                r8 = 1
                long r6 = r6 + r8
            L33:
                int r2 = r2 + 1
                goto La
            L36:
                if (r2 != r1) goto L40
                boolean r10 = r10.f7739c
                if (r10 != 0) goto L53
                r3.b()
                return
            L40:
                long r11 = r10.get()
                int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r8 != 0) goto La
                r10.f7738b = r2
                long r11 = -r6
                long r11 = r10.addAndGet(r11)
                int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
                if (r6 != 0) goto L9
            L53:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends Ih.i.c<T> {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p522zh.f f7736d;

        public b(p522zh.f r1, java.lang.Object[] r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f7736d = r1
                return
        }

        @Override // Ih.i.c
        public final void a() {
                r5 = this;
                T[] r0 = r5.f7737a
                int r1 = r0.length
                zh.f r2 = r5.f7736d
                int r3 = r5.f7738b
            L7:
                if (r3 == r1) goto L29
                boolean r4 = r5.f7739c
                if (r4 == 0) goto Le
                goto L2d
            Le:
                r4 = r0[r3]
                if (r4 != 0) goto L23
                java.lang.NullPointerException r5 = new java.lang.NullPointerException
                java.lang.String r0 = "The element at index "
                java.lang.String r1 = " is null"
                java.lang.String r0 = J3.C1358q.d(r3, r0, r1)
                r5.<init>(r0)
                r2.onError(r5)
                return
            L23:
                r2.c(r4)
                int r3 = r3 + 1
                goto L7
            L29:
                boolean r5 = r5.f7739c
                if (r5 == 0) goto L2e
            L2d:
                return
            L2e:
                r2.b()
                return
        }

        @Override // Ih.i.c
        public final void b(long r11) {
                r10 = this;
                T[] r0 = r10.f7737a
                int r1 = r0.length
                int r2 = r10.f7738b
                zh.f r3 = r10.f7736d
                r4 = 0
            L9:
                r6 = r4
            La:
                int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r8 == 0) goto L33
                if (r2 == r1) goto L33
                boolean r8 = r10.f7739c
                if (r8 == 0) goto L15
                goto L50
            L15:
                r8 = r0[r2]
                if (r8 != 0) goto L2a
                java.lang.NullPointerException r10 = new java.lang.NullPointerException
                java.lang.String r11 = "The element at index "
                java.lang.String r12 = " is null"
                java.lang.String r11 = J3.C1358q.d(r2, r11, r12)
                r10.<init>(r11)
                r3.onError(r10)
                return
            L2a:
                r3.c(r8)
                r8 = 1
                long r6 = r6 + r8
                int r2 = r2 + 1
                goto La
            L33:
                if (r2 != r1) goto L3d
                boolean r10 = r10.f7739c
                if (r10 != 0) goto L50
                r3.b()
                return
            L3d:
                long r11 = r10.get()
                int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r8 != 0) goto La
                r10.f7738b = r2
                long r11 = -r6
                long r11 = r10.addAndGet(r11)
                int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
                if (r6 != 0) goto L9
            L50:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<T> extends Qh.b<T> {
        private static final long serialVersionUID = -2252972430506210021L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T[] f7737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f7739c;

        public c(T[] r1) {
                r0 = this;
                r0.<init>()
                r0.f7737a = r1
                return
        }

        public abstract void a();

        public abstract void b(long r1);

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                r0 = 1
                r1.f7739c = r0
                return
        }

        @Override // Th.g
        public final void clear() {
                r1 = this;
                T[] r0 = r1.f7737a
                int r0 = r0.length
                r1.f7738b = r0
                return
        }

        @Override // Th.c
        public final int g(int r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Th.g
        public final boolean isEmpty() {
                r1 = this;
                int r0 = r1.f7738b
                T[] r1 = r1.f7737a
                int r1 = r1.length
                if (r0 != r1) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // Th.g
        public final T poll() {
                r3 = this;
                int r0 = r3.f7738b
                T[] r1 = r3.f7737a
                int r2 = r1.length
                if (r0 != r2) goto L9
                r3 = 0
                return r3
            L9:
                int r2 = r0 + 1
                r3.f7738b = r2
                r3 = r1[r0]
                java.lang.String r0 = "array element is null"
                java.util.Objects.requireNonNull(r3, r0)
                return r3
        }

        @Override // zk.c
        public final void s(long r5) {
                r4 = this;
                boolean r0 = Qh.g.g(r5)
                if (r0 == 0) goto L20
                long r0 = com.apple.android.music.library3.librarypin.q.d(r4, r5)
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L20
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 != 0) goto L1d
                r4.a()
                return
            L1d:
                r4.b(r5)
            L20:
                return
        }
    }

    public i(T[] r1) {
            r0 = this;
            r0.<init>()
            r0.f7734b = r1
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r3) {
            r2 = this;
            boolean r0 = r3 instanceof Th.a
            T[] r2 = r2.f7734b
            if (r0 == 0) goto L12
            Ih.i$a r0 = new Ih.i$a
            r1 = r3
            Th.a r1 = (Th.a) r1
            r0.<init>(r1, r2)
            r3.d(r0)
            return
        L12:
            Ih.i$b r0 = new Ih.i$b
            r0.<init>(r3, r2)
            r3.d(r0)
            return
    }
}

package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<T> extends p522zh.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f11105a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Hh.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T[] f11107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f11110e;

        public a(p522zh.k<? super T> r1, T[] r2) {
                r0 = this;
                r0.<init>()
                r0.f11106a = r1
                r0.f11107b = r2
                return
        }

        @Override // Th.g
        public final void clear() {
                r1 = this;
                T[] r0 = r1.f11107b
                int r0 = r0.length
                r1.f11108c = r0
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                r0 = 1
                r1.f11110e = r0
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f11110e
                return r0
        }

        @Override // Th.c
        public final int g(int r1) {
                r0 = this;
                r1 = 1
                r0.f11109d = r1
                return r1
        }

        @Override // Th.g
        public final boolean isEmpty() {
                r1 = this;
                int r0 = r1.f11108c
                T[] r1 = r1.f11107b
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
                int r0 = r3.f11108c
                T[] r1 = r3.f11107b
                int r2 = r1.length
                if (r0 == r2) goto L13
                int r2 = r0 + 1
                r3.f11108c = r2
                r3 = r1[r0]
                java.lang.String r0 = "The array element is null"
                java.util.Objects.requireNonNull(r3, r0)
                return r3
            L13:
                r3 = 0
                return r3
        }
    }

    public l(T[] r1) {
            r0 = this;
            r0.<init>()
            r0.f11105a = r1
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r5) {
            r4 = this;
            Kh.l$a r0 = new Kh.l$a
            T[] r4 = r4.f11105a
            r0.<init>(r5, r4)
            r5.a(r0)
            boolean r5 = r0.f11109d
            if (r5 == 0) goto Lf
            goto L3f
        Lf:
            int r5 = r4.length
            r1 = 0
        L11:
            if (r1 >= r5) goto L36
            boolean r2 = r0.f11110e
            if (r2 != 0) goto L36
            r2 = r4[r1]
            if (r2 != 0) goto L2e
            zh.k<? super T> r4 = r0.f11106a
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "The element at index "
            java.lang.String r2 = " is null"
            java.lang.String r0 = J3.C1358q.d(r1, r0, r2)
            r5.<init>(r0)
            r4.onError(r5)
            return
        L2e:
            zh.k<? super T> r3 = r0.f11106a
            r3.c(r2)
            int r1 = r1 + 1
            goto L11
        L36:
            boolean r4 = r0.f11110e
            if (r4 != 0) goto L3f
            zh.k<? super T> r4 = r0.f11106a
            r4.b()
        L3f:
            return
    }
}

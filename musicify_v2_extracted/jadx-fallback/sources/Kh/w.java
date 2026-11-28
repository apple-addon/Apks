package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11175b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f11177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f11178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f11179d;

        public a(p522zh.k<? super T> r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f11176a = r1
                r0.f11179d = r2
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r5) {
                r4 = this;
                Ah.b r0 = r4.f11178c
                boolean r0 = Eh.b.p(r0, r5)
                if (r0 == 0) goto L26
                r4.f11178c = r5
                long r0 = r4.f11179d
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                zh.k<? super T> r1 = r4.f11176a
                if (r0 != 0) goto L23
                r0 = 1
                r4.f11177b = r0
                r5.dispose()
                Eh.c r4 = Eh.c.INSTANCE
                r1.a(r4)
                r1.b()
                return
            L23:
                r1.a(r4)
            L26:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11177b
                if (r0 != 0) goto L11
                r0 = 1
                r1.f11177b = r0
                Ah.b r0 = r1.f11178c
                r0.dispose()
                zh.k<? super T> r1 = r1.f11176a
                r1.b()
            L11:
                return
        }

        @Override // p522zh.k
        public final void c(T r7) {
                r6 = this;
                boolean r0 = r6.f11177b
                if (r0 != 0) goto L23
                long r0 = r6.f11179d
                r2 = 1
                long r2 = r0 - r2
                r6.f11179d = r2
                r4 = 0
                int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r0 <= 0) goto L23
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 != 0) goto L18
                r0 = 1
                goto L19
            L18:
                r0 = 0
            L19:
                zh.k<? super T> r1 = r6.f11176a
                r1.c(r7)
                if (r0 == 0) goto L23
                r6.b()
            L23:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Ah.b r0 = r0.f11178c
                r0.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f11178c
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f11177b
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                r0 = 1
                r1.f11177b = r0
                Ah.b r0 = r1.f11178c
                r0.dispose()
                zh.k<? super T> r1 = r1.f11176a
                r1.onError(r2)
                return
        }
    }

    public w(p522zh.i r3) {
            r2 = this;
            r2.<init>(r3)
            r0 = 1
            r2.f11175b = r0
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> r4) {
            r3 = this;
            Kh.w$a r0 = new Kh.w$a
            long r1 = r3.f11175b
            r0.<init>(r4, r1)
            zh.j<T> r3 = r3.f11025a
            r3.d(r0)
            return
    }
}

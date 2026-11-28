package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.i f11146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Boolean f11147b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f11148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Boolean f11149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f11150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public T f11151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f11152e;

        public a(p522zh.o r1, java.lang.Boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f11148a = r1
                r0.f11149b = r2
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f11150c
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f11150c = r2
                zh.o<? super T> r2 = r1.f11148a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r2 = this;
                boolean r0 = r2.f11152e
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r2.f11152e = r0
                T r0 = r2.f11151d
                r1 = 0
                r2.f11151d = r1
                if (r0 != 0) goto L11
                java.lang.Boolean r0 = r2.f11149b
            L11:
                zh.o<? super T> r2 = r2.f11148a
                if (r0 == 0) goto L19
                r2.onSuccess(r0)
                return
            L19:
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                r0.<init>()
                r2.onError(r0)
                return
        }

        @Override // p522zh.k
        public final void c(T r2) {
                r1 = this;
                boolean r0 = r1.f11152e
                if (r0 == 0) goto L5
                return
            L5:
                T r0 = r1.f11151d
                if (r0 == 0) goto L1e
                r2 = 1
                r1.f11152e = r2
                Ah.b r2 = r1.f11150c
                r2.dispose()
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Sequence contains more than one element!"
                r2.<init>(r0)
                zh.o<? super T> r1 = r1.f11148a
                r1.onError(r2)
                return
            L1e:
                r1.f11151d = r2
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Ah.b r0 = r0.f11150c
                r0.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                Ah.b r0 = r0.f11150c
                boolean r0 = r0.e()
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f11152e
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                r0 = 1
                r1.f11152e = r0
                zh.o<? super T> r1 = r1.f11148a
                r1.onError(r2)
                return
        }
    }

    public t(p522zh.i r1, java.lang.Boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f11146a = r1
            r0.f11147b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r3) {
            r2 = this;
            Kh.t$a r0 = new Kh.t$a
            java.lang.Boolean r1 = r2.f11147b
            r0.<init>(r3, r1)
            zh.i r2 = r2.f11146a
            r2.d(r0)
            return
    }
}

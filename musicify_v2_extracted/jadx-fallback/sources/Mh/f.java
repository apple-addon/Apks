package Mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T> extends p522zh.m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.m f12540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G6.i f12541b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super T> f12542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final G6.i f12543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12544c;

        public a(p522zh.o r1, G6.i r2) {
                r0 = this;
                r0.<init>()
                r0.f12542a = r1
                r0.f12543b = r2
                return
        }

        @Override // p522zh.o
        public final void a(Ah.b r4) {
                r3 = this;
                zh.o<? super T> r0 = r3.f12542a
                G6.i r1 = r3.f12543b     // Catch: java.lang.Throwable -> Lb
                r1.accept(r4)     // Catch: java.lang.Throwable -> Lb
                r0.a(r4)
                return
            Lb:
                r1 = move-exception
                Bh.b.j(r1)
                r2 = 1
                r3.f12544c = r2
                r4.dispose()
                Eh.c r3 = Eh.c.INSTANCE
                r0.a(r3)
                r0.onError(r1)
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f12544c
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                zh.o<? super T> r1 = r1.f12542a
                r1.onError(r2)
                return
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T r2) {
                r1 = this;
                boolean r0 = r1.f12544c
                if (r0 == 0) goto L5
                return
            L5:
                zh.o<? super T> r1 = r1.f12542a
                r1.onSuccess(r2)
                return
        }
    }

    public f(p522zh.m r1, G6.i r2) {
            r0 = this;
            r0.<init>()
            r0.f12540a = r1
            r0.f12541b = r2
            return
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> r3) {
            r2 = this;
            Mh.f$a r0 = new Mh.f$a
            G6.i r1 = r2.f12541b
            r0.<init>(r3, r1)
            zh.m r2 = r2.f12540a
            r2.b(r0)
            return
    }
}

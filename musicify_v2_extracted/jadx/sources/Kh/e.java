package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fh.a.e f11056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.e<? super Throwable> f11057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fh.a.d f11058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fh.a.d f11059e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fh.a.e f11061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Dh.e<? super Throwable> f11062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fh.a.d f11063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Fh.a.d f11064e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Ah.b f11065f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f11066g;

        public a(p522zh.k kVar, Fh.a.e eVar, Dh.e eVar2, Fh.a.d dVar, Fh.a.d dVar2) {
            this.f11060a = kVar;
            this.f11061b = eVar;
            this.f11062c = eVar2;
            this.f11063d = dVar;
            this.f11064e = dVar2;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11065f, bVar)) {
                this.f11065f = bVar;
                this.f11060a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11066g) {
                return;
            }
            try {
                this.f11063d.getClass();
                this.f11066g = true;
                this.f11060a.b();
                try {
                    this.f11064e.getClass();
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    Vh.a.a(th2);
                }
            } catch (Throwable th3) {
                Bh.b.j(th3);
                onError(th3);
            }
        }

        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f11066g) {
                return;
            }
            try {
                this.f11061b.getClass();
                this.f11060a.c(t9);
            } catch (Throwable th2) {
                Bh.b.j(th2);
                this.f11065f.dispose();
                onError(th2);
            }
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11065f.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11065f.e();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            if (this.f11066g) {
                Vh.a.a(th2);
                return;
            }
            this.f11066g = true;
            try {
                this.f11062c.accept(th2);
            } catch (Throwable th3) {
                Bh.b.j(th3);
                th2 = new Bh.a(th2, th3);
            }
            this.f11060a.onError(th2);
            try {
                this.f11064e.getClass();
            } catch (Throwable th4) {
                Bh.b.j(th4);
                Vh.a.a(th4);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(p522zh.i iVar, Dh.e eVar) {
        super(iVar);
        Fh.a.e eVar2 = Fh.a.f4431d;
        Fh.a.d dVar = Fh.a.f4430c;
        this.f11056b = eVar2;
        this.f11057c = eVar;
        this.f11058d = dVar;
        this.f11059e = dVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        this.f11025a.d(new a(kVar, this.f11056b, this.f11057c, this.f11058d, this.f11059e));
    }
}

package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p522zh.l f11115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11116c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Hh.b<T> implements p522zh.k<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final zh.l.b f11118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Th.g<T> f11120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ah.b f11121e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Throwable f11122f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f11123g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f11124h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f11125j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f11126k;

        public a(p522zh.k kVar, zh.l.b bVar, int i10) {
            this.f11117a = kVar;
            this.f11118b = bVar;
            this.f11119c = i10;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11121e, bVar)) {
                this.f11121e = bVar;
                if (bVar instanceof Th.b) {
                    Th.b bVar2 = (Th.b) bVar;
                    int iG = bVar2.g(7);
                    if (iG == 1) {
                        this.f11125j = iG;
                        this.f11120d = bVar2;
                        this.f11123g = true;
                        this.f11117a.a(this);
                        if (getAndIncrement() == 0) {
                            this.f11118b.b(this);
                            return;
                        }
                        return;
                    }
                    if (iG == 2) {
                        this.f11125j = iG;
                        this.f11120d = bVar2;
                        this.f11117a.a(this);
                        return;
                    }
                }
                this.f11120d = new Th.i(this.f11119c);
                this.f11117a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11123g) {
                return;
            }
            this.f11123g = true;
            if (getAndIncrement() == 0) {
                this.f11118b.b(this);
            }
        }

        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f11123g) {
                return;
            }
            if (this.f11125j != 2) {
                this.f11120d.offer(t9);
            }
            if (getAndIncrement() == 0) {
                this.f11118b.b(this);
            }
        }

        @Override // Th.g
        public final void clear() {
            this.f11120d.clear();
        }

        public final boolean d(boolean z10, boolean z11, p522zh.k<? super T> kVar) {
            if (this.f11124h) {
                this.f11120d.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th2 = this.f11122f;
            if (th2 != null) {
                this.f11124h = true;
                this.f11120d.clear();
                kVar.onError(th2);
                this.f11118b.dispose();
                return true;
            }
            if (!z11) {
                return false;
            }
            this.f11124h = true;
            kVar.b();
            this.f11118b.dispose();
            return true;
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f11124h) {
                return;
            }
            this.f11124h = true;
            this.f11121e.dispose();
            this.f11118b.dispose();
            if (this.f11126k || getAndIncrement() != 0) {
                return;
            }
            this.f11120d.clear();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11124h;
        }

        @Override // Th.c
        public final int g(int i10) {
            this.f11126k = true;
            return 2;
        }

        @Override // Th.g
        public final boolean isEmpty() {
            return this.f11120d.isEmpty();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            if (this.f11123g) {
                Vh.a.a(th2);
                return;
            }
            this.f11122f = th2;
            this.f11123g = true;
            if (getAndIncrement() == 0) {
                this.f11118b.b(this);
            }
        }

        @Override // Th.g
        public final T poll() throws Throwable {
            return this.f11120d.poll();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f11126k) {
                int iAddAndGet = 1;
                while (!this.f11124h) {
                    boolean z10 = this.f11123g;
                    Throwable th2 = this.f11122f;
                    if (z10 && th2 != null) {
                        this.f11124h = true;
                        this.f11117a.onError(this.f11122f);
                        this.f11118b.dispose();
                        return;
                    }
                    this.f11117a.c(null);
                    if (z10) {
                        this.f11124h = true;
                        Throwable th3 = this.f11122f;
                        if (th3 != null) {
                            this.f11117a.onError(th3);
                        } else {
                            this.f11117a.b();
                        }
                        this.f11118b.dispose();
                        return;
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                return;
            }
            Th.g<T> gVar = this.f11120d;
            p522zh.k<? super T> kVar = this.f11117a;
            int iAddAndGet2 = 1;
            while (!d(this.f11123g, gVar.isEmpty(), kVar)) {
                while (true) {
                    boolean z11 = this.f11123g;
                    try {
                        T tPoll = gVar.poll();
                        boolean z12 = tPoll == null;
                        if (d(z11, z12, kVar)) {
                            return;
                        }
                        if (z12) {
                            break;
                        } else {
                            kVar.c(tPoll);
                        }
                    } catch (Throwable th4) {
                        Bh.b.j(th4);
                        this.f11124h = true;
                        this.f11121e.dispose();
                        gVar.clear();
                        kVar.onError(th4);
                        this.f11118b.dispose();
                        return;
                    }
                }
                iAddAndGet2 = addAndGet(-iAddAndGet2);
                if (iAddAndGet2 == 0) {
                    return;
                }
            }
        }
    }

    public p(p522zh.i iVar, p522zh.l lVar, int i10) {
        super(iVar);
        this.f11115b = lVar;
        this.f11116c = i10;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        p522zh.l lVar = this.f11115b;
        boolean z10 = lVar instanceof Oh.p;
        p522zh.j<T> jVar = this.f11025a;
        if (z10) {
            jVar.d(kVar);
        } else {
            jVar.d(new a(kVar, lVar.b(), this.f11116c));
        }
    }
}

package Kh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<T, R> extends Kh.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends p522zh.j<? extends R>> f11158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11159c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends AtomicReference<Ah.b> implements p522zh.k<R> {
        private static final long serialVersionUID = 3837284832786408377L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T, R> f11160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile Th.g<R> f11163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f11164e;

        public a(b<T, R> bVar, long j10, int i10) {
            this.f11160a = bVar;
            this.f11161b = j10;
            this.f11162c = i10;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.o(this, bVar)) {
                if (bVar instanceof Th.b) {
                    Th.b bVar2 = (Th.b) bVar;
                    int iG = bVar2.g(7);
                    if (iG == 1) {
                        this.f11163d = bVar2;
                        this.f11164e = true;
                        this.f11160a.d();
                        return;
                    } else if (iG == 2) {
                        this.f11163d = bVar2;
                        return;
                    }
                }
                this.f11163d = new Th.i(this.f11162c);
            }
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11161b == this.f11160a.f11174j) {
                this.f11164e = true;
                this.f11160a.d();
            }
        }

        @Override // p522zh.k
        public final void c(R r10) {
            Th.g<R> gVar = this.f11163d;
            if (this.f11161b != this.f11160a.f11174j || gVar == null) {
                return;
            }
            if (r10 != null) {
                gVar.offer(r10);
            }
            this.f11160a.d();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            b<T, R> bVar = this.f11160a;
            bVar.getClass();
            if (this.f11161b != bVar.f11174j || !bVar.f11169d.b(th2)) {
                Vh.a.a(th2);
                return;
            }
            bVar.f11172g.dispose();
            bVar.f11170e = true;
            this.f11164e = true;
            bVar.d();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> extends AtomicInteger implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a<Object, Object> f11165k;
        private static final long serialVersionUID = -3491074160481096299L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super R> f11166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends p522zh.j<? extends R>> f11167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11168c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f11170e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f11171f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Ah.b f11172g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile long f11174j;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AtomicReference<a<T, R>> f11173h = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rh.c f11169d = new Rh.c();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            f11165k = aVar;
            Eh.b.a(aVar);
        }

        public b(p522zh.k kVar, Dh.g gVar, int i10) {
            this.f11166a = kVar;
            this.f11167b = gVar;
            this.f11168c = i10;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11172g, bVar)) {
                this.f11172g = bVar;
                this.f11166a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11170e) {
                return;
            }
            this.f11170e = true;
            d();
        }

        @Override // p522zh.k
        public final void c(T t9) {
            long j10 = this.f11174j + 1;
            this.f11174j = j10;
            a<T, R> aVar = this.f11173h.get();
            if (aVar != null) {
                Eh.b.a(aVar);
            }
            try {
                p522zh.j<? extends R> jVarMo3apply = this.f11167b.mo3apply(t9);
                Objects.requireNonNull(jVarMo3apply, "The ObservableSource returned is null");
                p522zh.j<? extends R> jVar = jVarMo3apply;
                a<T, R> aVar2 = new a<>(this, j10, this.f11168c);
                while (true) {
                    a<T, R> aVar3 = this.f11173h.get();
                    if (aVar3 == f11165k) {
                        return;
                    }
                    AtomicReference<a<T, R>> atomicReference = this.f11173h;
                    do {
                        if (atomicReference.compareAndSet(aVar3, aVar2)) {
                            jVar.d(aVar2);
                            return;
                        }
                    } while (atomicReference.get() == aVar3);
                }
            } catch (Throwable th2) {
                Bh.b.j(th2);
                this.f11172g.dispose();
                onError(th2);
            }
        }

        /* JADX WARN: Code duplicated, block: B:78:0x00ba A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x000e A[SYNTHETIC] */
        public final void d() {
            Th.g<R> gVar;
            A.e eVarPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            p522zh.k<? super R> kVar = this.f11166a;
            AtomicReference<a<T, R>> atomicReference = this.f11173h;
            int iAddAndGet = 1;
            while (!this.f11171f) {
                if (this.f11170e) {
                    boolean z10 = atomicReference.get() == null;
                    if (this.f11169d.get() != null) {
                        this.f11169d.e(kVar);
                        return;
                    } else if (z10) {
                        kVar.b();
                        return;
                    }
                }
                a<T, R> aVar = atomicReference.get();
                if (aVar != null && (gVar = aVar.f11163d) != null) {
                    boolean z11 = false;
                    while (!this.f11171f) {
                        if (aVar == atomicReference.get()) {
                            if (this.f11169d.get() != null) {
                                this.f11169d.e(kVar);
                                return;
                            }
                            boolean z12 = aVar.f11164e;
                            try {
                                eVarPoll = gVar.poll();
                            } catch (Throwable th2) {
                                Bh.b.j(th2);
                                this.f11169d.c(th2);
                                while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                                }
                                a<T, R> andSet = this.f11173h.getAndSet((a<T, R>) f11165k);
                                if (andSet != null) {
                                    Eh.b.a(andSet);
                                }
                                this.f11172g.dispose();
                                this.f11170e = true;
                                z11 = true;
                                eVarPoll = null;
                            }
                            boolean z13 = eVarPoll == null;
                            if (z12 && z13) {
                                while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                                }
                            } else if (!z13) {
                                kVar.c(eVarPoll);
                            }
                            if (z11) {
                                continue;
                            }
                        }
                        z11 = true;
                        if (z11) {
                            continue;
                        }
                    }
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f11171f) {
                return;
            }
            this.f11171f = true;
            this.f11172g.dispose();
            a<T, R> andSet = this.f11173h.getAndSet((a<T, R>) f11165k);
            if (andSet != null) {
                Eh.b.a(andSet);
            }
            this.f11169d.d();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11171f;
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            if (this.f11170e || !this.f11169d.b(th2)) {
                Vh.a.a(th2);
                return;
            }
            a<T, R> andSet = this.f11173h.getAndSet((a<T, R>) f11165k);
            if (andSet != null) {
                Eh.b.a(andSet);
            }
            this.f11170e = true;
            d();
        }
    }

    public v(p522zh.i iVar, Dh.g gVar, int i10) {
        super(iVar);
        this.f11158b = gVar;
        this.f11159c = i10;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super R> kVar) {
        p522zh.j<T> jVar = this.f11025a;
        Dh.g<? super T, ? extends p522zh.j<? extends R>> gVar = this.f11158b;
        if (s.a(jVar, kVar, gVar)) {
            return;
        }
        jVar.d(new b(kVar, gVar, this.f11159c));
    }
}

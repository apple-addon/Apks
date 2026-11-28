package Ih;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T, R> extends b<T, R> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super T, ? extends zk.a<? extends R>> f7670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rh.e f7673f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends AtomicInteger implements p522zh.f<T>, zk.c {
        private static final long serialVersionUID = -4255299542215038287L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends zk.a<? extends R>> f7675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f7677d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Rh.e f7678e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Rh.c f7679f = new Rh.c();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AtomicLong f7680g = new AtomicLong();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Th.i<Ph.c<R>> f7681h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public zk.c f7682j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile boolean f7683k;
        public volatile boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public volatile Ph.c<R> f7684x;

        public a(p522zh.f fVar, Dh.g gVar, int i10, int i11, Rh.e eVar) {
            this.f7674a = fVar;
            this.f7675b = gVar;
            this.f7676c = i10;
            this.f7677d = i11;
            this.f7678e = eVar;
            this.f7681h = new Th.i<>(Math.min(i11, i10));
        }

        public final void a() {
            Ph.c<R> cVar = this.f7684x;
            this.f7684x = null;
            if (cVar != null) {
                Qh.g.a(cVar);
            }
            while (true) {
                Ph.c<R> cVarPoll = this.f7681h.poll();
                if (cVarPoll == null) {
                    return;
                } else {
                    Qh.g.a(cVarPoll);
                }
            }
        }

        @Override // zk.b
        public final void b() {
            this.l = true;
            e();
        }

        @Override // zk.b
        public final void c(T t9) {
            try {
                zk.a<? extends R> aVarMo3apply = this.f7675b.mo3apply(t9);
                Objects.requireNonNull(aVarMo3apply, "The mapper returned a null Publisher");
                zk.a<? extends R> aVar = aVarMo3apply;
                Ph.c<R> cVar = new Ph.c<>(this, this.f7677d);
                if (this.f7683k) {
                    return;
                }
                this.f7681h.offer(cVar);
                aVar.a(cVar);
                if (this.f7683k) {
                    Qh.g.a(cVar);
                    if (getAndIncrement() == 0) {
                        do {
                            a();
                        } while (decrementAndGet() != 0);
                    }
                }
            } catch (Throwable th2) {
                Bh.b.j(th2);
                this.f7682j.cancel();
                onError(th2);
            }
        }

        @Override // zk.c
        public final void cancel() {
            if (this.f7683k) {
                return;
            }
            this.f7683k = true;
            this.f7682j.cancel();
            this.f7679f.d();
            if (getAndIncrement() == 0) {
                do {
                    a();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // zk.b
        public final void d(zk.c cVar) {
            if (Qh.g.n(this.f7682j, cVar)) {
                this.f7682j = cVar;
                this.f7674a.d(this);
                int i10 = this.f7676c;
                cVar.s(i10 == Integer.MAX_VALUE ? Long.MAX_VALUE : i10);
            }
        }

        public final void e() {
            Ph.c<R> cVarPoll;
            long j10;
            long j11;
            boolean z10;
            Th.g<R> gVar;
            if (getAndIncrement() != 0) {
                return;
            }
            Ph.c<R> cVar = this.f7684x;
            p522zh.f fVar = this.f7674a;
            Rh.e eVar = this.f7678e;
            int iAddAndGet = 1;
            while (true) {
                long j12 = this.f7680g.get();
                if (cVar != null) {
                    cVarPoll = cVar;
                } else {
                    if (eVar != Rh.e.END && this.f7679f.get() != null) {
                        a();
                        this.f7679f.f(this.f7674a);
                        return;
                    }
                    boolean z11 = this.l;
                    cVarPoll = this.f7681h.poll();
                    if (z11 && cVarPoll == null) {
                        this.f7679f.f(this.f7674a);
                        return;
                    } else if (cVarPoll != null) {
                        this.f7684x = cVarPoll;
                    }
                }
                if (cVarPoll == null || (gVar = cVarPoll.f15472d) == null) {
                    j10 = 0;
                    j11 = 0;
                    z10 = false;
                } else {
                    j11 = 0;
                    while (true) {
                        if (j11 == j12) {
                            j10 = 0;
                        } else {
                            if (this.f7683k) {
                                a();
                                return;
                            }
                            if (eVar == Rh.e.IMMEDIATE && this.f7679f.get() != null) {
                                this.f7684x = null;
                                Qh.g.a(cVarPoll);
                                a();
                                this.f7679f.f(this.f7674a);
                                return;
                            }
                            boolean z12 = cVarPoll.f15473e;
                            j10 = 0;
                            try {
                                R rPoll = gVar.poll();
                                boolean z13 = rPoll == null;
                                if (z12 && z13) {
                                    this.f7684x = null;
                                    this.f7682j.s(1L);
                                    cVarPoll = null;
                                    z10 = true;
                                    break;
                                }
                                if (!z13) {
                                    fVar.c(rPoll);
                                    j11++;
                                    cVarPoll.s(1L);
                                }
                            } catch (Throwable th2) {
                                Bh.b.j(th2);
                                this.f7684x = null;
                                Qh.g.a(cVarPoll);
                                a();
                                fVar.onError(th2);
                                return;
                            }
                        }
                        z10 = false;
                        break;
                    }
                    if (j11 == j12) {
                        if (this.f7683k) {
                            a();
                            return;
                        }
                        if (eVar == Rh.e.IMMEDIATE && this.f7679f.get() != null) {
                            this.f7684x = null;
                            cVarPoll.getClass();
                            Qh.g.a(cVarPoll);
                            a();
                            this.f7679f.f(this.f7674a);
                            return;
                        }
                        boolean z14 = cVarPoll.f15473e;
                        boolean zIsEmpty = gVar.isEmpty();
                        if (z14 && zIsEmpty) {
                            this.f7684x = null;
                            this.f7682j.s(1L);
                            cVarPoll = null;
                            z10 = true;
                        }
                    }
                }
                if (j11 != j10 && j12 != Long.MAX_VALUE) {
                    this.f7680g.addAndGet(-j11);
                }
                if (!z10 && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                    return;
                } else {
                    cVar = cVarPoll;
                }
            }
        }

        @Override // zk.b
        public final void onError(Throwable th2) {
            if (this.f7679f.c(th2)) {
                this.l = true;
                e();
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            if (Qh.g.g(j10)) {
                com.apple.android.music.library3.librarypin.q.d(this.f7680g, j10);
                e();
            }
        }
    }

    public d(p522zh.c cVar, Dh.g gVar, Rh.e eVar) {
        super(cVar);
        this.f7670c = gVar;
        this.f7671d = 8;
        this.f7672e = 1;
        this.f7673f = eVar;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        this.f7640b.g(new a(fVar, this.f7670c, this.f7671d, this.f7672e, this.f7673f));
    }
}

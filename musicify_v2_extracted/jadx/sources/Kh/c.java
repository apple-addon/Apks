package Kh;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f11029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11030d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<Ah.b> implements Runnable, Ah.b {
        private static final long serialVersionUID = 6812032969491025141L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f11031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b<T> f11033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f11034d = new AtomicBoolean();

        public a(T t9, long j10, b<T> bVar) {
            this.f11031a = t9;
            this.f11032b = j10;
            this.f11033c = bVar;
        }

        @Override // Ah.b
        public final void dispose() {
            Eh.b.a(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return get() == Eh.b.DISPOSED;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f11034d.compareAndSet(false, true)) {
                b<T> bVar = this.f11033c;
                long j10 = this.f11032b;
                T t9 = this.f11031a;
                if (j10 == bVar.f11041g) {
                    bVar.f11035a.c(t9);
                    Eh.b.a(this);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Sh.c f11035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f11037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final zh.l.b f11038d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ah.b f11039e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public a<T> f11040f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile long f11041g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f11042h;

        public b(Sh.c cVar, long j10, TimeUnit timeUnit, zh.l.b bVar) {
            this.f11035a = cVar;
            this.f11036b = j10;
            this.f11037c = timeUnit;
            this.f11038d = bVar;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11039e, bVar)) {
                this.f11039e = bVar;
                this.f11035a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11042h) {
                return;
            }
            this.f11042h = true;
            a<T> aVar = this.f11040f;
            if (aVar != null) {
                Eh.b.a(aVar);
            }
            if (aVar != null) {
                aVar.run();
            }
            this.f11035a.b();
            this.f11038d.dispose();
        }

        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f11042h) {
                return;
            }
            long j10 = this.f11041g + 1;
            this.f11041g = j10;
            a<T> aVar = this.f11040f;
            if (aVar != null) {
                Eh.b.a(aVar);
            }
            a<T> aVar2 = new a<>(t9, j10, this);
            this.f11040f = aVar2;
            Eh.b.n(aVar2, this.f11038d.c(aVar2, this.f11036b, this.f11037c));
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11039e.dispose();
            this.f11038d.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11038d.e();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            if (this.f11042h) {
                Vh.a.a(th2);
                return;
            }
            a<T> aVar = this.f11040f;
            if (aVar != null) {
                Eh.b.a(aVar);
            }
            this.f11042h = true;
            this.f11035a.onError(th2);
            this.f11038d.dispose();
        }
    }

    public c(p522zh.i iVar, long j10, TimeUnit timeUnit, Oh.b bVar) {
        super(iVar);
        this.f11028b = j10;
        this.f11029c = timeUnit;
        this.f11030d = bVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        this.f11025a.d(new b(new Sh.c(kVar), this.f11028b, this.f11029c, this.f11030d.b()));
    }
}

package Kh;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f11134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11135d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends b<T> {
        private static final long serialVersionUID = -7139995637533111443L;

        @Override // Kh.r.b
        public final void d() {
            this.f11136a.b();
        }

        @Override // java.lang.Runnable
        public final void run() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f11136a.c(andSet);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> extends AtomicReference<T> implements p522zh.k<T>, Ah.b, Runnable {
        private static final long serialVersionUID = -3517602651313910099L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Sh.c f11136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f11138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Oh.b f11139d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReference<Ah.b> f11140e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Ah.b f11141f;

        public b(Sh.c cVar, long j10, TimeUnit timeUnit, Oh.b bVar) {
            this.f11136a = cVar;
            this.f11137b = j10;
            this.f11138c = timeUnit;
            this.f11139d = bVar;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11141f, bVar)) {
                this.f11141f = bVar;
                this.f11136a.a(this);
                TimeUnit timeUnit = this.f11138c;
                Oh.b bVar2 = this.f11139d;
                long j10 = this.f11137b;
                Eh.b.n(this.f11140e, bVar2.e(this, j10, j10, timeUnit));
            }
        }

        @Override // p522zh.k
        public final void b() {
            Eh.b.a(this.f11140e);
            d();
        }

        @Override // p522zh.k
        public final void c(T t9) {
            getAndSet(t9);
        }

        public abstract void d();

        @Override // Ah.b
        public final void dispose() {
            Eh.b.a(this.f11140e);
            this.f11141f.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11141f.e();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            Eh.b.a(this.f11140e);
            this.f11136a.onError(th2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(p522zh.i iVar, Oh.b bVar) {
        super(iVar);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f11133b = 250L;
        this.f11134c = timeUnit;
        this.f11135d = bVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        this.f11025a.d(new a(new Sh.c(kVar), this.f11133b, this.f11134c, this.f11135d));
    }
}

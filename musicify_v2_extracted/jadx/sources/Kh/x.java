package Kh;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f11181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11182d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<Ah.b> implements p522zh.k<T>, Ah.b, Runnable {
        private static final long serialVersionUID = 786994795061867455L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Sh.c f11183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f11185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final zh.l.b f11186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ah.b f11187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f11188f;

        public a(Sh.c cVar, long j10, TimeUnit timeUnit, zh.l.b bVar) {
            this.f11183a = cVar;
            this.f11184b = j10;
            this.f11185c = timeUnit;
            this.f11186d = bVar;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11187e, bVar)) {
                this.f11187e = bVar;
                this.f11183a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() {
            this.f11183a.b();
            this.f11186d.dispose();
        }

        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f11188f) {
                return;
            }
            this.f11188f = true;
            this.f11183a.c(t9);
            Ah.b bVar = get();
            if (bVar != null) {
                bVar.dispose();
            }
            Eh.b.n(this, this.f11186d.c(this, this.f11184b, this.f11185c));
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11187e.dispose();
            this.f11186d.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11186d.e();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            this.f11183a.onError(th2);
            this.f11186d.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f11188f = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(p522zh.i iVar, Oh.b bVar) {
        super(iVar);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f11180b = 5L;
        this.f11181c = timeUnit;
        this.f11182d = bVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        this.f11025a.d(new a(new Sh.c(kVar), this.f11180b, this.f11181c, this.f11182d.b()));
    }
}

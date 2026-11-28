package Kh;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f11044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11045d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f11048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final zh.l.b f11049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ah.b f11050e;

        /* JADX INFO: renamed from: Kh.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class RunnableC0097a implements Runnable {
            public RunnableC0097a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                try {
                    aVar.f11046a.b();
                } finally {
                    aVar.f11049d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f11052a;

            public b(Throwable th2) {
                this.f11052a = th2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                try {
                    aVar.f11046a.onError(this.f11052a);
                } finally {
                    aVar.f11049d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public final class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final T f11054a;

            public c(T t9) {
                this.f11054a = t9;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.f11046a.c(this.f11054a);
            }
        }

        public a(p522zh.k kVar, long j10, TimeUnit timeUnit, zh.l.b bVar) {
            this.f11046a = kVar;
            this.f11047b = j10;
            this.f11048c = timeUnit;
            this.f11049d = bVar;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11050e, bVar)) {
                this.f11050e = bVar;
                this.f11046a.a(this);
            }
        }

        @Override // p522zh.k
        public final void b() {
            this.f11049d.c(new RunnableC0097a(), this.f11047b, this.f11048c);
        }

        @Override // p522zh.k
        public final void c(T t9) {
            this.f11049d.c(new c(t9), this.f11047b, this.f11048c);
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11050e.dispose();
            this.f11049d.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11049d.e();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            this.f11049d.c(new b(th2), 0L, this.f11048c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n nVar, Oh.b bVar) {
        super(nVar);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f11043b = 10L;
        this.f11044c = timeUnit;
        this.f11045d = bVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        Sh.c cVar = new Sh.c(kVar);
        zh.l.b bVarB = this.f11045d.b();
        this.f11025a.d(new a(cVar, this.f11043b, this.f11044c, bVarB));
    }
}

package Ih;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends p522zh.c<Long> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Oh.b f7746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeUnit f7749e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AtomicLong implements zk.c, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f7751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReference<Ah.b> f7752c = new AtomicReference<>();

        public a(p522zh.f fVar) {
            this.f7750a = fVar;
        }

        @Override // zk.c
        public final void cancel() {
            Eh.b.a(this.f7752c);
        }

        @Override // java.lang.Runnable
        public final void run() {
            AtomicReference<Ah.b> atomicReference = this.f7752c;
            if (atomicReference.get() != Eh.b.DISPOSED) {
                long j10 = get();
                p522zh.f fVar = this.f7750a;
                if (j10 == 0) {
                    fVar.onError(new Bh.c(F9.k.b(this.f7751b, " due to lack of requests", new StringBuilder("Could not emit value "))));
                    Eh.b.a(atomicReference);
                } else {
                    long j11 = this.f7751b;
                    this.f7751b = j11 + 1;
                    fVar.c(Long.valueOf(j11));
                    com.apple.android.music.library3.librarypin.q.m(this, 1L);
                }
            }
        }

        @Override // zk.c
        public final void s(long j10) {
            if (Qh.g.g(j10)) {
                com.apple.android.music.library3.librarypin.q.d(this, j10);
            }
        }
    }

    public k(long j10, long j11, Oh.b bVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f7747c = j10;
        this.f7748d = j11;
        this.f7749e = timeUnit;
        this.f7746b = bVar;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        a aVar = new a(fVar);
        fVar.d(aVar);
        Oh.b bVar = this.f7746b;
        Eh.b.o(aVar.f7752c, bVar.e(aVar, this.f7747c, this.f7748d, this.f7749e));
    }
}

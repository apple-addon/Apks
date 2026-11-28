package Kh;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f11190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oh.b f11191d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicLong implements p522zh.k<T>, Ah.b, b {
        private static final long serialVersionUID = 3764492702657003550L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f11194c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final zh.l.b f11195d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Eh.e f11196e = new Eh.e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicReference<Ah.b> f11197f = new AtomicReference<>();

        public a(p522zh.k<? super T> kVar, long j10, TimeUnit timeUnit, zh.l.b bVar) {
            this.f11192a = kVar;
            this.f11193b = j10;
            this.f11194c = timeUnit;
            this.f11195d = bVar;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            Eh.b.o(this.f11197f, bVar);
        }

        @Override // p522zh.k
        public final void b() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                Eh.e eVar = this.f11196e;
                eVar.getClass();
                Eh.b.a(eVar);
                this.f11192a.b();
                this.f11195d.dispose();
            }
        }

        @Override // p522zh.k
        public final void c(T t9) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    Eh.e eVar = this.f11196e;
                    eVar.get().dispose();
                    this.f11192a.c(t9);
                    Ah.b bVarC = this.f11195d.c(new c(j11, this), this.f11193b, this.f11194c);
                    eVar.getClass();
                    Eh.b.n(eVar, bVarC);
                }
            }
        }

        @Override // Kh.y.b
        public final void d(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                Eh.b.a(this.f11197f);
                Rh.f.a aVar = Rh.f.f18301a;
                this.f11192a.onError(new TimeoutException("The source did not signal an event for " + this.f11193b + " " + this.f11194c.toString().toLowerCase() + " and has been terminated."));
                this.f11195d.dispose();
            }
        }

        @Override // Ah.b
        public final void dispose() {
            Eh.b.a(this.f11197f);
            this.f11195d.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return Eh.b.g(this.f11197f.get());
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                Vh.a.a(th2);
                return;
            }
            Eh.e eVar = this.f11196e;
            eVar.getClass();
            Eh.b.a(eVar);
            this.f11192a.onError(th2);
            this.f11195d.dispose();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void d(long j10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f11198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11199b;

        public c(long j10, b bVar) {
            this.f11199b = j10;
            this.f11198a = bVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [Kh.y$b, java.lang.Object] */
        @Override // java.lang.Runnable
        public final void run() {
            this.f11198a.d(this.f11199b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(p522zh.i iVar, long j10, Oh.b bVar) {
        super(iVar);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f11189b = j10;
        this.f11190c = timeUnit;
        this.f11191d = bVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        a aVar = new a(kVar, this.f11189b, this.f11190c, this.f11191d.b());
        kVar.a(aVar);
        Ah.b bVarC = aVar.f11195d.c(new c(0L, aVar), aVar.f11193b, aVar.f11194c);
        Eh.e eVar = aVar.f11196e;
        eVar.getClass();
        Eh.b.n(eVar, bVarC);
        this.f11025a.d(aVar);
    }
}

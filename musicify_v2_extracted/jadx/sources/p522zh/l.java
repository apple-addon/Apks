package p522zh;

import Eh.c;
import Eh.e;
import Oh.h;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f87520a = Boolean.getBoolean("rx3.scheduler.use-nanotime");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f87521b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Ah.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f87522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f87523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Thread f87524c;

        public a(Runnable runnable, b bVar) {
            this.f87522a = runnable;
            this.f87523b = bVar;
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f87524c == Thread.currentThread()) {
                b bVar = this.f87523b;
                if (bVar instanceof h) {
                    h hVar = (h) bVar;
                    if (hVar.f15128b) {
                        return;
                    }
                    hVar.f15128b = true;
                    hVar.f15127a.shutdown();
                    return;
                }
            }
            this.f87523b.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f87523b.e();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f87524c = Thread.currentThread();
            try {
                this.f87522a.run();
                dispose();
                this.f87524c = null;
            } catch (Throwable th2) {
                try {
                    Vh.a.a(th2);
                    throw th2;
                } catch (Throwable th3) {
                    dispose();
                    this.f87524c = null;
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b implements Ah.b {

        /* JADX INFO: compiled from: MusicApp */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Runnable f87525a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final e f87526b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f87527c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f87528d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public long f87529e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public long f87530f;

            public a(long j10, Runnable runnable, long j11, e eVar, long j12) {
                this.f87525a = runnable;
                this.f87526b = eVar;
                this.f87527c = j12;
                this.f87529e = j11;
                this.f87530f = j10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long j10;
                this.f87525a.run();
                e eVar = this.f87526b;
                if (eVar.e()) {
                    return;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                b bVar = b.this;
                bVar.getClass();
                long jA = b.a(timeUnit);
                long j11 = l.f87521b;
                long j12 = jA + j11;
                long j13 = this.f87529e;
                long j14 = this.f87527c;
                if (j12 < j13 || jA >= j13 + j14 + j11) {
                    j10 = jA + j14;
                    long j15 = this.f87528d + 1;
                    this.f87528d = j15;
                    this.f87530f = j10 - (j14 * j15);
                } else {
                    long j16 = this.f87530f;
                    long j17 = this.f87528d + 1;
                    this.f87528d = j17;
                    j10 = (j17 * j14) + j16;
                }
                this.f87529e = jA;
                Eh.b.n(eVar, bVar.c(this, j10 - jA, timeUnit));
            }
        }

        public static long a(TimeUnit timeUnit) {
            return !l.f87520a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
        }

        public Ah.b b(Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract Ah.b c(Runnable runnable, long j10, TimeUnit timeUnit);

        public final Ah.b d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            e eVar = new e();
            e eVar2 = new e(eVar);
            long nanos = timeUnit.toNanos(j11);
            long jA = a(TimeUnit.NANOSECONDS);
            Ah.b bVarC = c(new a(timeUnit.toNanos(j10) + jA, runnable, jA, eVar2, nanos), j10, timeUnit);
            if (bVarC == c.INSTANCE) {
                return bVarC;
            }
            Eh.b.n(eVar, bVarC);
            return eVar2;
        }
    }

    static {
        long nanos;
        long jLongValue = Long.getLong("rx3.scheduler.drift-tolerance", 15L).longValue();
        String property = System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes");
        if ("seconds".equalsIgnoreCase(property)) {
            nanos = TimeUnit.SECONDS.toNanos(jLongValue);
        } else {
            nanos = "milliseconds".equalsIgnoreCase(property) ? TimeUnit.MILLISECONDS.toNanos(jLongValue) : TimeUnit.MINUTES.toNanos(jLongValue);
        }
        f87521b = nanos;
    }

    public abstract b b();

    public Ah.b c(Runnable runnable) {
        return d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public Ah.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        b bVarB = b();
        a aVar = new a(runnable, bVarB);
        bVarB.c(aVar, 0L, timeUnit2);
        return aVar;
    }
}

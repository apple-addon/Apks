package p1000zh;

import java.util.concurrent.TimeUnit;
import p017Ah.InterfaceC0136b;
import p105Eh.C1104e;
import p105Eh.EnumC1101b;
import p105Eh.EnumC1102c;
import p311Oh.C4511h;
import p455Vh.C7220a;

/* JADX INFO: renamed from: zh.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25926l {

    /* JADX INFO: renamed from: a */
    public static final boolean f89471a = Boolean.getBoolean("rx3.scheduler.use-nanotime");

    /* JADX INFO: renamed from: b */
    public static final long f89472b;

    /* JADX INFO: renamed from: zh.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0136b, Runnable {

        /* JADX INFO: renamed from: a */
        public final Runnable f89473a;

        /* JADX INFO: renamed from: b */
        public final b f89474b;

        /* JADX INFO: renamed from: c */
        public Thread f89475c;

        public a(Runnable runnable, b bVar) {
            this.f89473a = runnable;
            this.f89474b = bVar;
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            if (this.f89475c == Thread.currentThread()) {
                b bVar = this.f89474b;
                if (bVar instanceof C4511h) {
                    C4511h c4511h = (C4511h) bVar;
                    if (c4511h.f15317b) {
                        return;
                    }
                    c4511h.f15317b = true;
                    c4511h.f15316a.shutdown();
                    return;
                }
            }
            this.f89474b.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f89474b.mo318e();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f89475c = Thread.currentThread();
            try {
                this.f89473a.run();
                dispose();
                this.f89475c = null;
            } catch (Throwable th2) {
                try {
                    C7220a.m9702a(th2);
                    throw th2;
                } catch (Throwable th3) {
                    dispose();
                    this.f89475c = null;
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: zh.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b implements InterfaceC0136b {

        /* JADX INFO: renamed from: zh.l$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final Runnable f89476a;

            /* JADX INFO: renamed from: b */
            public final C1104e f89477b;

            /* JADX INFO: renamed from: c */
            public final long f89478c;

            /* JADX INFO: renamed from: d */
            public long f89479d;

            /* JADX INFO: renamed from: e */
            public long f89480e;

            /* JADX INFO: renamed from: f */
            public long f89481f;

            public a(long j10, Runnable runnable, long j11, C1104e c1104e, long j12) {
                this.f89476a = runnable;
                this.f89477b = c1104e;
                this.f89478c = j12;
                this.f89480e = j11;
                this.f89481f = j10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long j10;
                this.f89476a.run();
                C1104e c1104e = this.f89477b;
                if (c1104e.mo318e()) {
                    return;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                b bVar = b.this;
                bVar.getClass();
                long jM32284a = b.m32284a(timeUnit);
                long j11 = AbstractC25926l.f89472b;
                long j12 = jM32284a + j11;
                long j13 = this.f89480e;
                long j14 = this.f89478c;
                if (j12 < j13 || jM32284a >= j13 + j14 + j11) {
                    j10 = jM32284a + j14;
                    long j15 = this.f89479d + 1;
                    this.f89479d = j15;
                    this.f89481f = j10 - (j14 * j15);
                } else {
                    long j16 = this.f89481f;
                    long j17 = this.f89479d + 1;
                    this.f89479d = j17;
                    j10 = (j17 * j14) + j16;
                }
                this.f89480e = jM32284a;
                EnumC1101b.m1811n(c1104e, bVar.mo6838c(this, j10 - jM32284a, timeUnit));
            }
        }

        /* JADX INFO: renamed from: a */
        public static long m32284a(TimeUnit timeUnit) {
            return !AbstractC25926l.f89471a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
        }

        /* JADX INFO: renamed from: b */
        public InterfaceC0136b mo6837b(Runnable runnable) {
            return mo6838c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        /* JADX INFO: renamed from: c */
        public abstract InterfaceC0136b mo6838c(Runnable runnable, long j10, TimeUnit timeUnit);

        /* JADX INFO: renamed from: d */
        public final InterfaceC0136b m32285d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            C1104e c1104e = new C1104e();
            C1104e c1104e2 = new C1104e(c1104e);
            long nanos = timeUnit.toNanos(j11);
            long jM32284a = m32284a(TimeUnit.NANOSECONDS);
            InterfaceC0136b interfaceC0136bMo6838c = mo6838c(new a(timeUnit.toNanos(j10) + jM32284a, runnable, jM32284a, c1104e2, nanos), j10, timeUnit);
            if (interfaceC0136bMo6838c == EnumC1102c.INSTANCE) {
                return interfaceC0136bMo6838c;
            }
            EnumC1101b.m1811n(c1104e, interfaceC0136bMo6838c);
            return c1104e2;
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
        f89472b = nanos;
    }

    /* JADX INFO: renamed from: b */
    public abstract b mo6834b();

    /* JADX INFO: renamed from: c */
    public InterfaceC0136b mo6840c(Runnable runnable) {
        return mo6835d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC0136b mo6835d(Runnable runnable, long j10, TimeUnit timeUnit) {
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        b bVarMo6834b = mo6834b();
        a aVar = new a(runnable, bVarMo6834b);
        bVarMo6834b.mo6838c(aVar, 0L, timeUnit2);
        return aVar;
    }
}

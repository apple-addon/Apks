package Oh;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends p522zh.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f15144c = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f15145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f15146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f15147c;

        public a(Runnable runnable, c cVar, long j10) {
            this.f15145a = runnable;
            this.f15146b = cVar;
            this.f15147c = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f15146b.f15155d) {
                return;
            }
            c cVar = this.f15146b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            cVar.getClass();
            long jA = zh.l.b.a(timeUnit);
            long j10 = this.f15147c;
            if (j10 > jA) {
                try {
                    Thread.sleep(j10 - jA);
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    Vh.a.a(e10);
                    return;
                }
            }
            if (this.f15146b.f15155d) {
                return;
            }
            this.f15145a.run();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f15148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f15149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f15151d;

        public b(Runnable runnable, Long l, int i10) {
            this.f15148a = runnable;
            this.f15149b = l.longValue();
            this.f15150c = i10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            int iCompare = Long.compare(this.f15149b, bVar2.f15149b);
            return iCompare == 0 ? Integer.compare(this.f15150c, bVar2.f15150c) : iCompare;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends zh.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PriorityBlockingQueue<b> f15152a = new PriorityBlockingQueue<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f15153b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicInteger f15154c = new AtomicInteger();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f15155d;

        /* JADX INFO: compiled from: MusicApp */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f15156a;

            public a(b bVar) {
                this.f15156a = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f15156a.f15151d = true;
                c.this.f15152a.remove(this.f15156a);
            }
        }

        @Override // zh.l.b
        public final Ah.b b(Runnable runnable) {
            return f(runnable, zh.l.b.a(TimeUnit.MILLISECONDS));
        }

        @Override // zh.l.b
        public final Ah.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            long millis = timeUnit.toMillis(j10) + zh.l.b.a(TimeUnit.MILLISECONDS);
            return f(new a(runnable, this, millis), millis);
        }

        @Override // Ah.b
        public final void dispose() {
            this.f15155d = true;
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f15155d;
        }

        public final Ah.b f(Runnable runnable, long j10) {
            if (this.f15155d) {
                return Eh.c.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j10), this.f15154c.incrementAndGet());
            this.f15152a.add(bVar);
            if (this.f15153b.getAndIncrement() != 0) {
                return new Ah.e(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f15155d) {
                b bVarPoll = this.f15152a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f15153b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return Eh.c.INSTANCE;
                    }
                } else if (!bVarPoll.f15151d) {
                    bVarPoll.f15148a.run();
                }
            }
            this.f15152a.clear();
            return Eh.c.INSTANCE;
        }
    }

    static {
        new p();
    }

    @Override // p522zh.l
    public final zh.l.b b() {
        return new c();
    }

    @Override // p522zh.l
    public final Ah.b c(Runnable runnable) {
        runnable.run();
        return Eh.c.INSTANCE;
    }

    @Override // p522zh.l
    public final Ah.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            TimeUnit.NANOSECONDS.sleep(0L);
            runnable.run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            Vh.a.a(e10);
        }
        return Eh.c.INSTANCE;
    }
}

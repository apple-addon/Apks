package p311Oh;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p017Ah.C0139e;
import p017Ah.InterfaceC0136b;
import p1000zh.AbstractC25926l;
import p105Eh.EnumC1102c;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Oh.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4519p extends AbstractC25926l {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f15333c = 0;

    /* JADX INFO: renamed from: Oh.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Runnable f15334a;

        /* JADX INFO: renamed from: b */
        public final c f15335b;

        /* JADX INFO: renamed from: c */
        public final long f15336c;

        public a(Runnable runnable, c cVar, long j10) {
            this.f15334a = runnable;
            this.f15335b = cVar;
            this.f15336c = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f15335b.f15344d) {
                return;
            }
            c cVar = this.f15335b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            cVar.getClass();
            long jM32284a = AbstractC25926l.b.m32284a(timeUnit);
            long j10 = this.f15336c;
            if (j10 > jM32284a) {
                try {
                    Thread.sleep(j10 - jM32284a);
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    C7220a.m9702a(e10);
                    return;
                }
            }
            if (this.f15335b.f15344d) {
                return;
            }
            this.f15334a.run();
        }
    }

    /* JADX INFO: renamed from: Oh.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a */
        public final Runnable f15337a;

        /* JADX INFO: renamed from: b */
        public final long f15338b;

        /* JADX INFO: renamed from: c */
        public final int f15339c;

        /* JADX INFO: renamed from: d */
        public volatile boolean f15340d;

        public b(Runnable runnable, Long l, int i10) {
            this.f15337a = runnable;
            this.f15338b = l.longValue();
            this.f15339c = i10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            int iCompare = Long.compare(this.f15338b, bVar2.f15338b);
            return iCompare == 0 ? Integer.compare(this.f15339c, bVar2.f15339c) : iCompare;
        }
    }

    /* JADX INFO: renamed from: Oh.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC25926l.b {

        /* JADX INFO: renamed from: a */
        public final PriorityBlockingQueue<b> f15341a = new PriorityBlockingQueue<>();

        /* JADX INFO: renamed from: b */
        public final AtomicInteger f15342b = new AtomicInteger();

        /* JADX INFO: renamed from: c */
        public final AtomicInteger f15343c = new AtomicInteger();

        /* JADX INFO: renamed from: d */
        public volatile boolean f15344d;

        /* JADX INFO: renamed from: Oh.p$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final b f15345a;

            public a(b bVar) {
                this.f15345a = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f15345a.f15340d = true;
                c.this.f15341a.remove(this.f15345a);
            }
        }

        @Override // p1000zh.AbstractC25926l.b
        /* JADX INFO: renamed from: b */
        public final InterfaceC0136b mo6837b(Runnable runnable) {
            return m6843f(runnable, AbstractC25926l.b.m32284a(TimeUnit.MILLISECONDS));
        }

        @Override // p1000zh.AbstractC25926l.b
        /* JADX INFO: renamed from: c */
        public final InterfaceC0136b mo6838c(Runnable runnable, long j10, TimeUnit timeUnit) {
            long millis = timeUnit.toMillis(j10) + AbstractC25926l.b.m32284a(TimeUnit.MILLISECONDS);
            return m6843f(new a(runnable, this, millis), millis);
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f15344d = true;
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f15344d;
        }

        /* JADX INFO: renamed from: f */
        public final InterfaceC0136b m6843f(Runnable runnable, long j10) {
            if (this.f15344d) {
                return EnumC1102c.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j10), this.f15343c.incrementAndGet());
            this.f15341a.add(bVar);
            if (this.f15342b.getAndIncrement() != 0) {
                return new C0139e(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f15344d) {
                b bVarPoll = this.f15341a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f15342b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EnumC1102c.INSTANCE;
                    }
                } else if (!bVarPoll.f15340d) {
                    bVarPoll.f15337a.run();
                }
            }
            this.f15341a.clear();
            return EnumC1102c.INSTANCE;
        }
    }

    static {
        new C4519p();
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: b */
    public final AbstractC25926l.b mo6834b() {
        return new c();
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: c */
    public final InterfaceC0136b mo6840c(Runnable runnable) {
        runnable.run();
        return EnumC1102c.INSTANCE;
    }

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: d */
    public final InterfaceC0136b mo6835d(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            TimeUnit.NANOSECONDS.sleep(0L);
            runnable.run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            C7220a.m9702a(e10);
        }
        return EnumC1102c.INSTANCE;
    }
}

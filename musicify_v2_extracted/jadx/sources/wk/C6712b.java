package wk;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: renamed from: wk.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6712b extends J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ReentrantLock f82402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Condition f82403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f82404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f82405k;
    public static C6712b l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f82406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C6712b f82407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f82408g;

    /* JADX INFO: renamed from: wk.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final void a(C6712b c6712b, long j10, boolean z10) {
            C6712b c6712b2;
            ReentrantLock reentrantLock = C6712b.f82402h;
            if (C6712b.l == null) {
                C6712b.l = new C6712b();
                C0874b c0874b = new C0874b("Okio Watchdog");
                c0874b.setDaemon(true);
                c0874b.start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                c6712b.f82408g = Math.min(j10, c6712b.c() - jNanoTime) + jNanoTime;
            } else if (j10 != 0) {
                c6712b.f82408g = j10 + jNanoTime;
            } else {
                if (!z10) {
                    throw new AssertionError();
                }
                c6712b.f82408g = c6712b.c();
            }
            long j11 = c6712b.f82408g - jNanoTime;
            C6712b c6712b3 = C6712b.l;
            kotlin.jvm.internal.l.d(c6712b3);
            while (true) {
                c6712b2 = c6712b3.f82407f;
                if (c6712b2 == null || j11 < c6712b2.f82408g - jNanoTime) {
                    break;
                }
                kotlin.jvm.internal.l.d(c6712b2);
                c6712b3 = c6712b2;
            }
            c6712b.f82407f = c6712b2;
            c6712b3.f82407f = c6712b;
            if (c6712b3 == C6712b.l) {
                C6712b.f82403i.signal();
            }
        }

        public static C6712b b() throws InterruptedException {
            C6712b c6712b = C6712b.l;
            kotlin.jvm.internal.l.d(c6712b);
            C6712b c6712b2 = c6712b.f82407f;
            if (c6712b2 == null) {
                long jNanoTime = System.nanoTime();
                C6712b.f82403i.await(C6712b.f82404j, TimeUnit.MILLISECONDS);
                C6712b c6712b3 = C6712b.l;
                kotlin.jvm.internal.l.d(c6712b3);
                if (c6712b3.f82407f != null || System.nanoTime() - jNanoTime < C6712b.f82405k) {
                    return null;
                }
                return C6712b.l;
            }
            long jNanoTime2 = c6712b2.f82408g - System.nanoTime();
            if (jNanoTime2 > 0) {
                C6712b.f82403i.await(jNanoTime2, TimeUnit.NANOSECONDS);
                return null;
            }
            C6712b c6712b4 = C6712b.l;
            kotlin.jvm.internal.l.d(c6712b4);
            c6712b4.f82407f = c6712b2.f82407f;
            c6712b2.f82407f = null;
            c6712b2.f82406e = 2;
            return c6712b2;
        }
    }

    /* JADX INFO: renamed from: wk.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0874b extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLock = C6712b.f82402h;
                    ReentrantLock reentrantLock2 = C6712b.f82402h;
                    reentrantLock2.lock();
                    try {
                        C6712b c6712bB = a.b();
                        if (c6712bB == C6712b.l) {
                            C6712b.l = null;
                            reentrantLock2.unlock();
                            return;
                        } else {
                            Unit unit = Unit.f62964a;
                            reentrantLock2.unlock();
                            if (c6712bB != null) {
                                c6712bB.j();
                            }
                        }
                    } catch (Throwable th2) {
                        reentrantLock2.unlock();
                        throw th2;
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
            }
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f82402h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.l.f(conditionNewCondition, "newCondition(...)");
        f82403i = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f82404j = millis;
        f82405k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void h() {
        long j10 = this.f82396c;
        boolean z10 = this.f82394a;
        if (j10 != 0 || z10) {
            ReentrantLock reentrantLock = f82402h;
            reentrantLock.lock();
            try {
                if (this.f82406e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f82406e = 1;
                a.a(this, j10, z10);
                Unit unit = Unit.f62964a;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    public final boolean i() {
        ReentrantLock reentrantLock = f82402h;
        reentrantLock.lock();
        try {
            int i10 = this.f82406e;
            this.f82406e = 0;
            if (i10 != 1) {
                boolean z10 = i10 == 2;
                reentrantLock.unlock();
                return z10;
            }
            C6712b c6712b = l;
            while (c6712b != null) {
                C6712b c6712b2 = c6712b.f82407f;
                if (c6712b2 == this) {
                    c6712b.f82407f = this.f82407f;
                    this.f82407f = null;
                    reentrantLock.unlock();
                    return false;
                }
                c6712b = c6712b2;
            }
            throw new IllegalStateException("node was not found in the queue");
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public void j() {
    }
}

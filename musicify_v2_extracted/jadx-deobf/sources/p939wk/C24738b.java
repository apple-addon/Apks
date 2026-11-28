package p939wk;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: wk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C24738b extends C24735J {

    /* JADX INFO: renamed from: h */
    public static final ReentrantLock f84246h;

    /* JADX INFO: renamed from: i */
    public static final Condition f84247i;

    /* JADX INFO: renamed from: j */
    public static final long f84248j;

    /* JADX INFO: renamed from: k */
    public static final long f84249k;

    /* JADX INFO: renamed from: l */
    public static C24738b f84250l;

    /* JADX INFO: renamed from: e */
    public int f84251e;

    /* JADX INFO: renamed from: f */
    public C24738b f84252f;

    /* JADX INFO: renamed from: g */
    public long f84253g;

    /* JADX INFO: renamed from: wk.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static final void m30780a(C24738b c24738b, long j10, boolean z10) {
            C24738b c24738b2;
            ReentrantLock reentrantLock = C24738b.f84246h;
            if (C24738b.f84250l == null) {
                C24738b.f84250l = new C24738b();
                b bVar = new b("Okio Watchdog");
                bVar.setDaemon(true);
                bVar.start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                c24738b.f84253g = Math.min(j10, c24738b.mo30773c() - jNanoTime) + jNanoTime;
            } else if (j10 != 0) {
                c24738b.f84253g = j10 + jNanoTime;
            } else {
                if (!z10) {
                    throw new AssertionError();
                }
                c24738b.f84253g = c24738b.mo30773c();
            }
            long j11 = c24738b.f84253g - jNanoTime;
            C24738b c24738b3 = C24738b.f84250l;
            C19981l.m26522d(c24738b3);
            while (true) {
                c24738b2 = c24738b3.f84252f;
                if (c24738b2 == null || j11 < c24738b2.f84253g - jNanoTime) {
                    break;
                }
                C19981l.m26522d(c24738b2);
                c24738b3 = c24738b2;
            }
            c24738b.f84252f = c24738b2;
            c24738b3.f84252f = c24738b;
            if (c24738b3 == C24738b.f84250l) {
                C24738b.f84247i.signal();
            }
        }

        /* JADX INFO: renamed from: b */
        public static C24738b m30781b() throws InterruptedException {
            C24738b c24738b = C24738b.f84250l;
            C19981l.m26522d(c24738b);
            C24738b c24738b2 = c24738b.f84252f;
            if (c24738b2 == null) {
                long jNanoTime = System.nanoTime();
                C24738b.f84247i.await(C24738b.f84248j, TimeUnit.MILLISECONDS);
                C24738b c24738b3 = C24738b.f84250l;
                C19981l.m26522d(c24738b3);
                if (c24738b3.f84252f != null || System.nanoTime() - jNanoTime < C24738b.f84249k) {
                    return null;
                }
                return C24738b.f84250l;
            }
            long jNanoTime2 = c24738b2.f84253g - System.nanoTime();
            if (jNanoTime2 > 0) {
                C24738b.f84247i.await(jNanoTime2, TimeUnit.NANOSECONDS);
                return null;
            }
            C24738b c24738b4 = C24738b.f84250l;
            C19981l.m26522d(c24738b4);
            c24738b4.f84252f = c24738b2.f84252f;
            c24738b2.f84252f = null;
            c24738b2.f84251e = 2;
            return c24738b2;
        }
    }

    /* JADX INFO: renamed from: wk.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLock = C24738b.f84246h;
                    ReentrantLock reentrantLock2 = C24738b.f84246h;
                    reentrantLock2.lock();
                    try {
                        C24738b c24738bM30781b = a.m30781b();
                        if (c24738bM30781b == C24738b.f84250l) {
                            C24738b.f84250l = null;
                            reentrantLock2.unlock();
                            return;
                        } else {
                            Unit unit = Unit.f64582a;
                            reentrantLock2.unlock();
                            if (c24738bM30781b != null) {
                                c24738bM30781b.mo27484j();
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
        f84246h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        C19981l.m26524f(conditionNewCondition, "newCondition(...)");
        f84247i = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f84248j = millis;
        f84249k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: renamed from: h */
    public final void m30778h() {
        long j10 = this.f84240c;
        boolean z10 = this.f84238a;
        if (j10 != 0 || z10) {
            ReentrantLock reentrantLock = f84246h;
            reentrantLock.lock();
            try {
                if (this.f84251e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f84251e = 1;
                a.m30780a(this, j10, z10);
                Unit unit = Unit.f64582a;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m30779i() {
        ReentrantLock reentrantLock = f84246h;
        reentrantLock.lock();
        try {
            int i10 = this.f84251e;
            this.f84251e = 0;
            if (i10 != 1) {
                boolean z10 = i10 == 2;
                reentrantLock.unlock();
                return z10;
            }
            C24738b c24738b = f84250l;
            while (c24738b != null) {
                C24738b c24738b2 = c24738b.f84252f;
                if (c24738b2 == this) {
                    c24738b.f84252f = this.f84252f;
                    this.f84252f = null;
                    reentrantLock.unlock();
                    return false;
                }
                c24738b = c24738b2;
            }
            throw new IllegalStateException("node was not found in the queue");
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo27484j() {
    }
}

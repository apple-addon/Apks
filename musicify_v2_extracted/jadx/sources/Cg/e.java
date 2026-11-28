package Cg;

import Ed.h;
import Ed.j;
import Hd.x;
import Re.C3;
import Ve.l;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p443vg.C;
import p443vg.T;
import p501yg.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayBlockingQueue f2164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThreadPoolExecutor f2165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h<F> f2166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3 f2167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2169k;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C f2170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l<C> f2171b;

        public a(C c10, l lVar) {
            this.f2170a = c10;
            this.f2171b = lVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C c10 = this.f2170a;
            l<C> lVar = this.f2171b;
            e eVar = e.this;
            eVar.b(c10, lVar);
            ((AtomicInteger) eVar.f2167i.f17211b).set(0);
            double dMin = Math.min(3600000.0d, Math.pow(eVar.f2160b, eVar.a()) * (60000.0d / eVar.f2159a));
            String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d));
            Log.isLoggable("FirebaseCrashlytics", 3);
            try {
                Thread.sleep((long) dMin);
            } catch (InterruptedException unused) {
            }
        }
    }

    public e(h<F> hVar, Dg.d dVar, C3 c10) {
        double d10 = dVar.f2870d;
        long j10 = ((long) dVar.f2872f) * 1000;
        this.f2159a = d10;
        this.f2160b = dVar.f2871e;
        this.f2161c = j10;
        this.f2166h = hVar;
        this.f2167i = c10;
        this.f2162d = SystemClock.elapsedRealtime();
        int i10 = (int) d10;
        this.f2163e = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.f2164f = arrayBlockingQueue;
        this.f2165g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f2168j = 0;
        this.f2169k = 0L;
    }

    public final int a() {
        if (this.f2169k == 0) {
            this.f2169k = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f2169k) / this.f2161c);
        int iMin = this.f2164f.size() == this.f2163e ? Math.min(100, this.f2168j + iCurrentTimeMillis) : Math.max(0, this.f2168j - iCurrentTimeMillis);
        if (this.f2168j != iMin) {
            this.f2168j = iMin;
            this.f2169k = System.currentTimeMillis();
        }
        return iMin;
    }

    public final void b(final C c10, final l<C> lVar) {
        c10.getClass();
        Log.isLoggable("FirebaseCrashlytics", 3);
        final boolean z10 = SystemClock.elapsedRealtime() - this.f2162d < AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        ((x) this.f2166h).a(new Ed.a(null, c10.a(), Ed.e.HIGHEST, null), new j() { // from class: Cg.c
            @Override // Ed.j
            public final void b(Exception exc) throws Throwable {
                int i10 = 0;
                e eVar = this.f2152a;
                eVar.getClass();
                l lVar2 = lVar;
                if (exc != null) {
                    lVar2.c(exc);
                    return;
                }
                if (z10) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    new Thread(new d(eVar, i10, countDownLatch)).start();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    ExecutorService executorService = T.f77793a;
                    try {
                        long nanos = timeUnit.toNanos(2L);
                        long jNanoTime = System.nanoTime() + nanos;
                        while (true) {
                            try {
                                try {
                                    countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                                    break;
                                } catch (InterruptedException unused) {
                                    nanos = jNanoTime - System.nanoTime();
                                    i10 = 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i10 = 1;
                                if (i10 != 0) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                        if (i10 != 0) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                lVar2.d(c10);
            }
        });
    }
}

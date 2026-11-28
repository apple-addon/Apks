package p060Cg;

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
import p082Dg.C0860d;
import p101Ed.C1059a;
import p101Ed.EnumC1063e;
import p101Ed.InterfaceC1066h;
import p101Ed.InterfaceC1068j;
import p163Hd.C1961x;
import p371Re.C5127C3;
import p452Ve.C7202l;
import p978yg.AbstractC25403F;
import vg.AbstractC23765C;
import vg.C23781T;

/* JADX INFO: renamed from: Cg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0642e {

    /* JADX INFO: renamed from: a */
    public final double f2156a;

    /* JADX INFO: renamed from: b */
    public final double f2157b;

    /* JADX INFO: renamed from: c */
    public final long f2158c;

    /* JADX INFO: renamed from: d */
    public final long f2159d;

    /* JADX INFO: renamed from: e */
    public final int f2160e;

    /* JADX INFO: renamed from: f */
    public final ArrayBlockingQueue f2161f;

    /* JADX INFO: renamed from: g */
    public final ThreadPoolExecutor f2162g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC1066h<AbstractC25403F> f2163h;

    /* JADX INFO: renamed from: i */
    public final C5127C3 f2164i;

    /* JADX INFO: renamed from: j */
    public int f2165j;

    /* JADX INFO: renamed from: k */
    public long f2166k;

    /* JADX INFO: renamed from: Cg.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final AbstractC23765C f2167a;

        /* JADX INFO: renamed from: b */
        public final C7202l<AbstractC23765C> f2168b;

        public a(AbstractC23765C abstractC23765C, C7202l c7202l) {
            this.f2167a = abstractC23765C;
            this.f2168b = c7202l;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC23765C abstractC23765C = this.f2167a;
            C7202l<AbstractC23765C> c7202l = this.f2168b;
            C0642e c0642e = C0642e.this;
            c0642e.m1212b(abstractC23765C, c7202l);
            ((AtomicInteger) c0642e.f2164i.f17430b).set(0);
            double dMin = Math.min(3600000.0d, Math.pow(c0642e.f2157b, c0642e.m1211a()) * (60000.0d / c0642e.f2156a));
            String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d));
            Log.isLoggable("FirebaseCrashlytics", 3);
            try {
                Thread.sleep((long) dMin);
            } catch (InterruptedException unused) {
            }
        }
    }

    public C0642e(InterfaceC1066h<AbstractC25403F> interfaceC1066h, C0860d c0860d, C5127C3 c5127c3) {
        double d10 = c0860d.f2872d;
        long j10 = ((long) c0860d.f2874f) * 1000;
        this.f2156a = d10;
        this.f2157b = c0860d.f2873e;
        this.f2158c = j10;
        this.f2163h = interfaceC1066h;
        this.f2164i = c5127c3;
        this.f2159d = SystemClock.elapsedRealtime();
        int i10 = (int) d10;
        this.f2160e = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.f2161f = arrayBlockingQueue;
        this.f2162g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f2165j = 0;
        this.f2166k = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final int m1211a() {
        if (this.f2166k == 0) {
            this.f2166k = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f2166k) / this.f2158c);
        int iMin = this.f2161f.size() == this.f2160e ? Math.min(100, this.f2165j + iCurrentTimeMillis) : Math.max(0, this.f2165j - iCurrentTimeMillis);
        if (this.f2165j != iMin) {
            this.f2165j = iMin;
            this.f2166k = System.currentTimeMillis();
        }
        return iMin;
    }

    /* JADX INFO: renamed from: b */
    public final void m1212b(final AbstractC23765C abstractC23765C, final C7202l<AbstractC23765C> c7202l) {
        abstractC23765C.getClass();
        Log.isLoggable("FirebaseCrashlytics", 3);
        final boolean z10 = SystemClock.elapsedRealtime() - this.f2159d < AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        ((C1961x) this.f2163h).m3268a(new C1059a(null, abstractC23765C.mo30123a(), EnumC1063e.HIGHEST, null), new InterfaceC1068j() { // from class: Cg.c
            @Override // p101Ed.InterfaceC1068j
            /* JADX INFO: renamed from: b */
            public final void mo1210b(Exception exc) throws Throwable {
                int i10 = 0;
                C0642e c0642e = this.f2149a;
                c0642e.getClass();
                C7202l c7202l2 = c7202l;
                if (exc != null) {
                    c7202l2.m9687c(exc);
                    return;
                }
                if (z10) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    new Thread(new RunnableC0641d(c0642e, i10, countDownLatch)).start();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    ExecutorService executorService = C23781T.f79555a;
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
                c7202l2.m9688d(abstractC23765C);
            }
        });
    }
}

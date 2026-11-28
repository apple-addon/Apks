package mk;

import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;
import p739kk.C19958b;
import p739kk.ThreadFactoryC19957a;

/* JADX INFO: renamed from: mk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20711d {

    /* JADX INFO: renamed from: h */
    public static final C20711d f67291h;

    /* JADX INFO: renamed from: i */
    public static final Logger f67292i;

    /* JADX INFO: renamed from: a */
    public final a f67293a;

    /* JADX INFO: renamed from: c */
    public boolean f67295c;

    /* JADX INFO: renamed from: d */
    public long f67296d;

    /* JADX INFO: renamed from: b */
    public int f67294b = 10000;

    /* JADX INFO: renamed from: e */
    public final ArrayList f67297e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f67298f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final RunnableC20712e f67299g = new RunnableC20712e(this);

    /* JADX INFO: renamed from: mk.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ThreadPoolExecutor f67300a;

        public a(ThreadFactoryC19957a threadFactoryC19957a) {
            this.f67300a = new ThreadPoolExecutor(0, Log.LOG_LEVEL_OFF, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactoryC19957a);
        }

        /* JADX INFO: renamed from: a */
        public final void m27278a(RunnableC20712e runnable) {
            C19981l.m26525g(runnable, "runnable");
            this.f67300a.execute(runnable);
        }
    }

    static {
        String name = C19958b.f64581g + " TaskRunner";
        C19981l.m26525g(name, "name");
        f67291h = new C20711d(new a(new ThreadFactoryC19957a(name, true)));
        Logger logger = Logger.getLogger(C20711d.class.getName());
        C19981l.m26524f(logger, "getLogger(TaskRunner::class.java.name)");
        f67292i = logger;
    }

    public C20711d(a aVar) {
        this.f67293a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static final void m27273a(C20711d c20711d, AbstractC20708a abstractC20708a) {
        c20711d.getClass();
        byte[] bArr = C19958b.f64575a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(abstractC20708a.f67280a);
        try {
            long jMo26930a = abstractC20708a.mo26930a();
            synchronized (c20711d) {
                c20711d.m27274b(abstractC20708a, jMo26930a);
                Unit unit = Unit.f64582a;
            }
        } finally {
            synchronized (c20711d) {
                c20711d.m27274b(abstractC20708a, -1L);
                Unit unit2 = Unit.f64582a;
                threadCurrentThread.setName(name);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27274b(AbstractC20708a abstractC20708a, long j10) {
        byte[] bArr = C19958b.f64575a;
        C20710c c20710c = abstractC20708a.f67282c;
        C19981l.m26522d(c20710c);
        if (c20710c.f67288d != abstractC20708a) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z10 = c20710c.f67290f;
        c20710c.f67290f = false;
        c20710c.f67288d = null;
        this.f67297e.remove(c20710c);
        if (j10 != -1 && !z10 && !c20710c.f67287c) {
            c20710c.m27271e(abstractC20708a, j10, true);
        }
        if (c20710c.f67289e.isEmpty()) {
            return;
        }
        this.f67298f.add(c20710c);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC20708a m27275c() {
        long j10;
        AbstractC20708a abstractC20708a;
        boolean z10;
        byte[] bArr = C19958b.f64575a;
        while (true) {
            ArrayList arrayList = this.f67298f;
            if (arrayList.isEmpty()) {
                return null;
            }
            a aVar = this.f67293a;
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            AbstractC20708a abstractC20708a2 = null;
            while (true) {
                if (!it.hasNext()) {
                    j10 = jNanoTime;
                    abstractC20708a = null;
                    z10 = false;
                    break;
                }
                AbstractC20708a abstractC20708a3 = (AbstractC20708a) ((C20710c) it.next()).f67289e.get(0);
                j10 = jNanoTime;
                abstractC20708a = null;
                long jMax = Math.max(0L, abstractC20708a3.f67283d - j10);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (abstractC20708a2 != null) {
                        z10 = true;
                        break;
                    }
                    abstractC20708a2 = abstractC20708a3;
                }
                jNanoTime = j10;
            }
            ArrayList arrayList2 = this.f67297e;
            if (abstractC20708a2 != null) {
                byte[] bArr2 = C19958b.f64575a;
                abstractC20708a2.f67283d = -1L;
                C20710c c20710c = abstractC20708a2.f67282c;
                C19981l.m26522d(c20710c);
                c20710c.f67289e.remove(abstractC20708a2);
                arrayList.remove(c20710c);
                c20710c.f67288d = abstractC20708a2;
                arrayList2.add(c20710c);
                if (z10 || (!this.f67295c && !arrayList.isEmpty())) {
                    aVar.m27278a(this.f67299g);
                }
                return abstractC20708a2;
            }
            if (this.f67295c) {
                if (jMin >= this.f67296d - j10) {
                    return abstractC20708a;
                }
                notify();
                return abstractC20708a;
            }
            this.f67295c = true;
            this.f67296d = j10 + jMin;
            try {
                try {
                    long j11 = jMin / 1000000;
                    long j12 = jMin - (1000000 * j11);
                    if (j11 > 0 || jMin > 0) {
                        wait(j11, (int) j12);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((C20710c) arrayList2.get(size)).m27269b();
                    }
                    for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                        C20710c c20710c2 = (C20710c) arrayList.get(size2);
                        c20710c2.m27269b();
                        if (c20710c2.f67289e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
                this.f67295c = false;
            } catch (Throwable th2) {
                this.f67295c = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m27276d(C20710c taskQueue) {
        C19981l.m26525g(taskQueue, "taskQueue");
        byte[] bArr = C19958b.f64575a;
        if (taskQueue.f67288d == null) {
            boolean zIsEmpty = taskQueue.f67289e.isEmpty();
            ArrayList arrayList = this.f67298f;
            if (zIsEmpty) {
                arrayList.remove(taskQueue);
            } else {
                C19981l.m26525g(arrayList, "<this>");
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            }
        }
        boolean z10 = this.f67295c;
        a aVar = this.f67293a;
        if (z10) {
            notify();
        } else {
            aVar.m27278a(this.f67299g);
        }
    }

    /* JADX INFO: renamed from: e */
    public final C20710c m27277e() {
        int i10;
        synchronized (this) {
            i10 = this.f67294b;
            this.f67294b = i10 + 1;
        }
        return new C20710c(this, C1357c.m2282a(i10, "Q"));
    }
}

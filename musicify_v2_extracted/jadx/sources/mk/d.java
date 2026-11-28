package mk;

import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f65635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Logger f65636i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f65637a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f65640d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65638b = 10000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f65641e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f65642f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f65643g = new e(this);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadPoolExecutor f65644a;

        public a(kk.a aVar) {
            this.f65644a = new ThreadPoolExecutor(0, Log.LOG_LEVEL_OFF, 60L, TimeUnit.SECONDS, new SynchronousQueue(), aVar);
        }

        public final void a(e runnable) {
            l.g(runnable, "runnable");
            this.f65644a.execute(runnable);
        }
    }

    static {
        String name = kk.b.f62963g + " TaskRunner";
        l.g(name, "name");
        f65635h = new d(new a(new kk.a(name, true)));
        Logger logger = Logger.getLogger(d.class.getName());
        l.f(logger, "getLogger(TaskRunner::class.java.name)");
        f65636i = logger;
    }

    public d(a aVar) {
        this.f65637a = aVar;
    }

    public static final void a(d dVar, mk.a aVar) {
        dVar.getClass();
        byte[] bArr = kk.b.f62957a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.f65624a);
        try {
            long jA = aVar.a();
            synchronized (dVar) {
                dVar.b(aVar, jA);
                Unit unit = Unit.f62964a;
            }
        } finally {
            synchronized (dVar) {
                dVar.b(aVar, -1L);
                Unit unit2 = Unit.f62964a;
                threadCurrentThread.setName(name);
            }
        }
    }

    public final void b(mk.a aVar, long j10) {
        byte[] bArr = kk.b.f62957a;
        c cVar = aVar.f65626c;
        l.d(cVar);
        if (cVar.f65632d != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z10 = cVar.f65634f;
        cVar.f65634f = false;
        cVar.f65632d = null;
        this.f65641e.remove(cVar);
        if (j10 != -1 && !z10 && !cVar.f65631c) {
            cVar.e(aVar, j10, true);
        }
        if (cVar.f65633e.isEmpty()) {
            return;
        }
        this.f65642f.add(cVar);
    }

    public final mk.a c() {
        long j10;
        mk.a aVar;
        boolean z10;
        byte[] bArr = kk.b.f62957a;
        while (true) {
            ArrayList arrayList = this.f65642f;
            if (arrayList.isEmpty()) {
                return null;
            }
            a aVar2 = this.f65637a;
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            mk.a aVar3 = null;
            while (true) {
                if (!it.hasNext()) {
                    j10 = jNanoTime;
                    aVar = null;
                    z10 = false;
                    break;
                }
                mk.a aVar4 = (mk.a) ((c) it.next()).f65633e.get(0);
                j10 = jNanoTime;
                aVar = null;
                long jMax = Math.max(0L, aVar4.f65627d - j10);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar3 != null) {
                        z10 = true;
                        break;
                    }
                    aVar3 = aVar4;
                }
                jNanoTime = j10;
            }
            ArrayList arrayList2 = this.f65641e;
            if (aVar3 != null) {
                byte[] bArr2 = kk.b.f62957a;
                aVar3.f65627d = -1L;
                c cVar = aVar3.f65626c;
                l.d(cVar);
                cVar.f65633e.remove(aVar3);
                arrayList.remove(cVar);
                cVar.f65632d = aVar3;
                arrayList2.add(cVar);
                if (z10 || (!this.f65639c && !arrayList.isEmpty())) {
                    aVar2.a(this.f65643g);
                }
                return aVar3;
            }
            if (this.f65639c) {
                if (jMin >= this.f65640d - j10) {
                    return aVar;
                }
                notify();
                return aVar;
            }
            this.f65639c = true;
            this.f65640d = j10 + jMin;
            try {
                try {
                    long j11 = jMin / 1000000;
                    long j12 = jMin - (1000000 * j11);
                    if (j11 > 0 || jMin > 0) {
                        wait(j11, (int) j12);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((c) arrayList2.get(size)).b();
                    }
                    for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                        c cVar2 = (c) arrayList.get(size2);
                        cVar2.b();
                        if (cVar2.f65633e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
                this.f65639c = false;
            } catch (Throwable th2) {
                this.f65639c = false;
                throw th2;
            }
        }
    }

    public final void d(c taskQueue) {
        l.g(taskQueue, "taskQueue");
        byte[] bArr = kk.b.f62957a;
        if (taskQueue.f65632d == null) {
            boolean zIsEmpty = taskQueue.f65633e.isEmpty();
            ArrayList arrayList = this.f65642f;
            if (zIsEmpty) {
                arrayList.remove(taskQueue);
            } else {
                l.g(arrayList, "<this>");
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            }
        }
        boolean z10 = this.f65639c;
        a aVar = this.f65637a;
        if (z10) {
            notify();
        } else {
            aVar.a(this.f65643g);
        }
    }

    public final c e() {
        int i10;
        synchronized (this) {
            i10 = this.f65638b;
            this.f65638b = i10 + 1;
        }
        return new c(this, F9.c.a(i10, "Q"));
    }
}

package Xj;

import I3.C1283d;
import J3.B;
import J3.C1358q;
import J3.r;
import Nj.K;
import Uj.t;
import Uj.y;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Executor, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f26460h = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f26461j = AtomicLongFieldUpdater.newUpdater(a.class, "controlState$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f26462k = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated$volatile");
    public static final y l = new y("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26465c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f26467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f26468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t<b> f26469g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: Xj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0284a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26470a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f26470a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends Thread {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f26471j = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f26472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F<g> f26473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f26474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f26475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f26476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f26477f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f26478g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        public b() {
            throw null;
        }

        public b(int i10) {
            setDaemon(true);
            setContextClassLoader(a.this.getClass().getClassLoader());
            this.f26472a = new k();
            this.f26473b = new F<>();
            this.f26474c = c.DORMANT;
            this.nextParkedWorker = a.l;
            int iNanoTime = (int) System.nanoTime();
            this.f26477f = iNanoTime == 0 ? 42 : iNanoTime;
            f(i10);
        }

        public final g a(boolean z10) {
            g gVarE;
            g gVarE2;
            a aVar;
            long j10;
            c cVar = this.f26474c;
            c cVar2 = c.CPU_ACQUIRED;
            g gVar = null;
            k kVar = this.f26472a;
            a aVar2 = a.this;
            if (cVar != cVar2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = a.f26461j;
                do {
                    aVar = a.this;
                    j10 = atomicLongFieldUpdater.get(aVar);
                    if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                        kVar.getClass();
                        loop1: while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.f26495b;
                            g gVar2 = (g) atomicReferenceFieldUpdater.get(kVar);
                            if (gVar2 == null || !gVar2.f26486b) {
                                int i10 = k.f26497d.get(kVar);
                                int i11 = k.f26496c.get(kVar);
                                while (i10 != i11 && k.f26498e.get(kVar) != 0) {
                                    i11--;
                                    g gVarC = kVar.c(i11, true);
                                    if (gVarC != null) {
                                        gVar = gVarC;
                                        break;
                                    }
                                }
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(kVar, gVar2, null)) {
                                    gVar = gVar2;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(kVar) == gVar2);
                        }
                        if (gVar != null) {
                            return gVar;
                        }
                        g gVarD = aVar2.f26468f.d();
                        return gVarD == null ? i(1) : gVarD;
                    }
                } while (!a.f26461j.compareAndSet(aVar, j10, j10 - 4398046511104L));
                this.f26474c = c.CPU_ACQUIRED;
            }
            if (z10) {
                boolean z11 = d(aVar2.f26463a * 2) == 0;
                if (z11 && (gVarE2 = e()) != null) {
                    return gVarE2;
                }
                kVar.getClass();
                g gVarB = (g) k.f26495b.getAndSet(kVar, null);
                if (gVarB == null) {
                    gVarB = kVar.b();
                }
                if (gVarB != null) {
                    return gVarB;
                }
                if (!z11 && (gVarE = e()) != null) {
                    return gVarE;
                }
            } else {
                g gVarE3 = e();
                if (gVarE3 != null) {
                    return gVarE3;
                }
            }
            return i(3);
        }

        public final int b() {
            return this.indexInArray;
        }

        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i10) {
            int i11 = this.f26477f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f26477f = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i15 & i14 : (Integer.MAX_VALUE & i14) % i10;
        }

        public final g e() {
            int iD = d(2);
            a aVar = a.this;
            if (iD == 0) {
                g gVarD = aVar.f26467e.d();
                return gVarD != null ? gVarD : aVar.f26468f.d();
            }
            g gVarD2 = aVar.f26468f.d();
            return gVarD2 != null ? gVarD2 : aVar.f26467e.d();
        }

        public final void f(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.this.f26466d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void g(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(c cVar) {
            c cVar2 = this.f26474c;
            boolean z10 = cVar2 == c.CPU_ACQUIRED;
            if (z10) {
                a.f26461j.addAndGet(a.this, 4398046511104L);
            }
            if (cVar2 != cVar) {
                this.f26474c = cVar;
            }
            return z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v1, types: [T, Xj.g, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v14, types: [Xj.g] */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5, types: [Xj.g] */
        public final g i(int i10) {
            int i11;
            long j10;
            T tC;
            long j11;
            long j12;
            T t9;
            AtomicLongFieldUpdater atomicLongFieldUpdater = a.f26461j;
            a aVar = a.this;
            int i12 = (int) (atomicLongFieldUpdater.get(aVar) & 2097151);
            Object obj = null;
            if (i12 < 2) {
                return null;
            }
            int iD = d(i12);
            int i13 = 0;
            long jMin = Long.MAX_VALUE;
            while (i13 < i12) {
                int i14 = iD + 1;
                if (i14 > i12) {
                    i14 = 1;
                }
                b bVarB = aVar.f26469g.b(i14);
                if (bVarB == null || bVarB == this) {
                    i11 = i14;
                } else {
                    k kVar = bVarB.f26472a;
                    if (i10 != 3) {
                        kVar.getClass();
                        int i15 = k.f26497d.get(kVar);
                        int i16 = k.f26496c.get(kVar);
                        boolean z10 = i10 == 1;
                        while (true) {
                            if (i15 != i16) {
                                j10 = 0;
                                if (!z10 || k.f26498e.get(kVar) != 0) {
                                    int i17 = i15 + 1;
                                    tC = kVar.c(i15, z10);
                                    if (tC != 0) {
                                        break;
                                    }
                                    i15 = i17;
                                }
                            } else {
                                j10 = 0;
                            }
                            tC = obj;
                            break;
                        }
                    } else {
                        tC = kVar.b();
                        j10 = 0;
                    }
                    F<g> f10 = this.f26473b;
                    Object obj2 = obj;
                    if (tC == 0) {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.f26495b;
                            ?? r14 = (g) atomicReferenceFieldUpdater.get(kVar);
                            if (r14 == 0) {
                                j11 = -1;
                            } else {
                                j11 = -1;
                                if (((r14.f26486b ? 1 : 2) & i10) != 0) {
                                    i.f26493f.getClass();
                                    i11 = i14;
                                    long jNanoTime = System.nanoTime() - r14.f26485a;
                                    long j13 = i.f26489b;
                                    if (jNanoTime < j13) {
                                        j12 = j13 - jNanoTime;
                                        t9 = 0;
                                        break;
                                    }
                                    do {
                                        t9 = 0;
                                        if (atomicReferenceFieldUpdater.compareAndSet(kVar, r14, null)) {
                                            f10.f62969a = r14;
                                            j12 = -1;
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater.get(kVar) == r14);
                                    i14 = i11;
                                    obj2 = null;
                                }
                            }
                            j12 = -2;
                            i11 = i14;
                            t9 = obj2;
                            break;
                        }
                    } else {
                        f10.f62969a = tC;
                        i11 = i14;
                        j12 = -1;
                        j11 = -1;
                        t9 = obj;
                    }
                    if (j12 == j11) {
                        g gVar = f10.f62969a;
                        f10.f62969a = t9;
                        return gVar;
                    }
                    if (j12 > j10) {
                        jMin = Math.min(jMin, j12);
                    }
                }
                i13++;
                iD = i11;
                obj = null;
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f26476e = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            AtomicLongFieldUpdater atomicLongFieldUpdater;
            long j10;
            int i10;
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    a aVar = a.this;
                    aVar.getClass();
                    if (a.f26462k.get(aVar) != 1) {
                        c cVar = this.f26474c;
                        c cVar2 = c.TERMINATED;
                        if (cVar == cVar2) {
                            break loop0;
                        }
                        g gVarA = a(this.f26478g);
                        if (gVarA == null) {
                            this.f26478g = false;
                            if (this.f26476e == 0) {
                                Object obj = this.nextParkedWorker;
                                y yVar = a.l;
                                long j11 = 2097151;
                                if (obj != yVar) {
                                    f26471j.set(this, -1);
                                    while (this.nextParkedWorker != a.l) {
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f26471j;
                                        if (atomicIntegerFieldUpdater.get(this) != -1) {
                                            break;
                                        }
                                        a aVar2 = a.this;
                                        aVar2.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = a.f26462k;
                                        if (atomicIntegerFieldUpdater2.get(aVar2) == 1) {
                                            break;
                                        }
                                        c cVar3 = this.f26474c;
                                        c cVar4 = c.TERMINATED;
                                        if (cVar3 == cVar4) {
                                            break;
                                        }
                                        h(c.PARKING);
                                        Thread.interrupted();
                                        if (this.f26475d == 0) {
                                            this.f26475d = System.nanoTime() + a.this.f26465c;
                                        }
                                        LockSupport.parkNanos(a.this.f26465c);
                                        if (System.nanoTime() - this.f26475d >= 0) {
                                            this.f26475d = 0L;
                                            a aVar3 = a.this;
                                            synchronized (aVar3.f26469g) {
                                                try {
                                                    if (!(atomicIntegerFieldUpdater2.get(aVar3) == 1)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = a.f26461j;
                                                        if (((int) (atomicLongFieldUpdater2.get(aVar3) & j11)) > aVar3.f26463a) {
                                                            if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                int i11 = this.indexInArray;
                                                                f(0);
                                                                aVar3.h(this, i11, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(aVar3) & j11);
                                                                if (andDecrement != i11) {
                                                                    b bVarB = aVar3.f26469g.b(andDecrement);
                                                                    l.d(bVarB);
                                                                    b bVar = bVarB;
                                                                    aVar3.f26469g.c(i11, bVar);
                                                                    bVar.f(i11);
                                                                    aVar3.h(bVar, andDecrement, i11);
                                                                }
                                                                aVar3.f26469g.c(andDecrement, null);
                                                                Unit unit = Unit.f62964a;
                                                                this.f26474c = cVar4;
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                        }
                                        j11 = j11;
                                    }
                                } else {
                                    a aVar4 = a.this;
                                    aVar4.getClass();
                                    if (this.nextParkedWorker == yVar) {
                                        do {
                                            atomicLongFieldUpdater = a.f26460h;
                                            j10 = atomicLongFieldUpdater.get(aVar4);
                                            i10 = this.indexInArray;
                                            this.nextParkedWorker = aVar4.f26469g.b((int) (j10 & 2097151));
                                        } while (!atomicLongFieldUpdater.compareAndSet(aVar4, j10, ((2097152 + j10) & (-2097152)) | ((long) i10)));
                                    }
                                }
                            } else {
                                if (z10) {
                                    h(c.PARKING);
                                    Thread.interrupted();
                                    LockSupport.parkNanos(this.f26476e);
                                    this.f26476e = 0L;
                                    break;
                                }
                                z10 = true;
                            }
                        } else {
                            this.f26476e = 0L;
                            this.f26475d = 0L;
                            if (this.f26474c == c.PARKING) {
                                this.f26474c = c.BLOCKING;
                            }
                            boolean z11 = gVarA.f26486b;
                            a aVar5 = a.this;
                            if (!z11) {
                                aVar5.getClass();
                                try {
                                    gVarA.run();
                                    break;
                                } catch (Throwable th3) {
                                    Thread threadCurrentThread = Thread.currentThread();
                                    threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th3);
                                    break;
                                }
                            }
                            if (h(c.BLOCKING) && !aVar5.j() && !aVar5.i(a.f26461j.get(aVar5))) {
                                aVar5.j();
                            }
                            aVar5.getClass();
                            try {
                                gVarA.run();
                            } catch (Throwable th4) {
                                Thread threadCurrentThread2 = Thread.currentThread();
                                threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th4);
                            }
                            a.f26461j.addAndGet(aVar5, -2097152L);
                            if (this.f26474c == cVar2) {
                                break;
                            }
                            this.f26474c = c.DORMANT;
                            break;
                        }
                    } else {
                        break loop0;
                    }
                }
            }
            h(c.TERMINATED);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c BLOCKING;
        public static final c CPU_ACQUIRED;
        public static final c DORMANT;
        public static final c PARKING;
        public static final c TERMINATED;

        static {
            c cVar = new c("CPU_ACQUIRED", 0);
            CPU_ACQUIRED = cVar;
            c cVar2 = new c("BLOCKING", 1);
            BLOCKING = cVar2;
            c cVar3 = new c("PARKING", 2);
            PARKING = cVar3;
            c cVar4 = new c("DORMANT", 3);
            DORMANT = cVar4;
            c cVar5 = new c("TERMINATED", 4);
            TERMINATED = cVar5;
            c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
            $VALUES = cVarArr;
            $ENTRIES = C4609h0.e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    public a(int i10, long j10, String str, int i11) {
        this.f26463a = i10;
        this.f26464b = i11;
        this.f26465c = j10;
        this.f26466d = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(C1358q.d(i10, "Core pool size ", " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(r.d(i11, i10, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(C1358q.d(i11, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.f26467e = new d();
        this.f26468f = new d();
        this.f26469g = new t<>((i10 + 1) * 2);
        this.controlState$volatile = ((long) i10) << 42;
    }

    public static /* synthetic */ void c(a aVar, Runnable runnable, int i10) {
        aVar.b(runnable, false, (i10 & 4) == 0);
    }

    public final int a() {
        synchronized (this.f26469g) {
            try {
                if (f26462k.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f26461j;
                long j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 & 2097151);
                int i11 = i10 - ((int) ((j10 & 4398044413952L) >> 21));
                if (i11 < 0) {
                    i11 = 0;
                }
                if (i11 >= this.f26463a) {
                    return 0;
                }
                if (i10 >= this.f26464b) {
                    return 0;
                }
                int i12 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i12 <= 0 || this.f26469g.b(i12) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                b bVar = new b(i12);
                this.f26469g.c(i12, bVar);
                if (i12 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i13 = i11 + 1;
                bVar.start();
                return i13;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(Runnable runnable, boolean z10, boolean z11) {
        g hVar;
        c cVar;
        i.f26493f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof g) {
            hVar = (g) runnable;
            hVar.f26485a = jNanoTime;
            hVar.f26486b = z10;
        } else {
            hVar = new h(runnable, jNanoTime, z10);
        }
        boolean z12 = hVar.f26486b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f26461j;
        long jAddAndGet = z12 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
        if (bVar == null || !l.c(a.this, this)) {
            bVar = null;
        }
        if (bVar != null && (cVar = bVar.f26474c) != c.TERMINATED && (hVar.f26486b || cVar != c.BLOCKING)) {
            bVar.f26478g = true;
            k kVar = bVar.f26472a;
            if (z11) {
                hVar = kVar.a(hVar);
            } else {
                kVar.getClass();
                g gVar = (g) k.f26495b.getAndSet(kVar, hVar);
                hVar = gVar == null ? null : kVar.a(gVar);
            }
        }
        if (hVar != null) {
            if (!(hVar.f26486b ? this.f26468f.a(hVar) : this.f26467e.a(hVar))) {
                throw new RejectedExecutionException(B.a(new StringBuilder(), this.f26466d, " was terminated"));
            }
        }
        if (z12) {
            if (j() || i(jAddAndGet)) {
                return;
            }
            j();
            return;
        }
        if (j() || i(atomicLongFieldUpdater.get(this))) {
            return;
        }
        j();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i10;
        g gVarD;
        if (f26462k.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
            if (bVar == null || !l.c(a.this, this)) {
                bVar = null;
            }
            synchronized (this.f26469g) {
                i10 = (int) (f26461j.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    b bVarB = this.f26469g.b(i11);
                    l.d(bVarB);
                    b bVar2 = bVarB;
                    if (bVar2 != bVar) {
                        while (bVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(bVar2);
                            bVar2.join(10000L);
                        }
                        k kVar = bVar2.f26472a;
                        d dVar = this.f26468f;
                        kVar.getClass();
                        g gVar = (g) k.f26495b.getAndSet(kVar, null);
                        if (gVar != null) {
                            dVar.a(gVar);
                        }
                        while (true) {
                            g gVarB = kVar.b();
                            if (gVarB == null) {
                                break;
                            } else {
                                dVar.a(gVarB);
                            }
                        }
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f26468f.b();
            this.f26467e.b();
            while (true) {
                if (bVar != null) {
                    gVarD = bVar.a(true);
                    if (gVarD == null) {
                        gVarD = this.f26467e.d();
                        if (gVarD == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    gVarD = this.f26467e.d();
                    if (gVarD == null && (gVarD = this.f26468f.d()) == null) {
                        break;
                    }
                }
                try {
                    gVarD.run();
                } catch (Throwable th2) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                }
            }
            if (bVar != null) {
                bVar.h(c.TERMINATED);
            }
            f26460h.set(this, 0L);
            f26461j.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(this, runnable, 6);
    }

    public final void h(b bVar, int i10, int i11) {
        while (true) {
            long j10 = f26460h.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                if (i11 == 0) {
                    Object objC = bVar.c();
                    while (true) {
                        if (objC == l) {
                            i12 = -1;
                            break;
                        }
                        if (objC == null) {
                            i12 = 0;
                            break;
                        }
                        b bVar2 = (b) objC;
                        int iB = bVar2.b();
                        if (iB != 0) {
                            i12 = iB;
                            break;
                        }
                        objC = bVar2.c();
                    }
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0) {
                a aVar = this;
                if (f26460h.compareAndSet(aVar, j10, ((long) i12) | j11)) {
                    return;
                } else {
                    this = aVar;
                }
            }
        }
    }

    public final boolean i(long j10) {
        int i10 = ((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = this.f26463a;
        if (i10 < i11) {
            int iA = a();
            if (iA == 1 && i11 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        a aVar;
        y yVar;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f26460h;
            long j10 = atomicLongFieldUpdater.get(this);
            b bVarB = this.f26469g.b((int) (2097151 & j10));
            if (bVarB == null) {
                bVarB = null;
                aVar = this;
            } else {
                long j11 = (2097152 + j10) & (-2097152);
                Object objC = bVarB.c();
                while (true) {
                    yVar = l;
                    if (objC == yVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    b bVar = (b) objC;
                    iB = bVar.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = bVar.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (iB >= 0) {
                    a aVar2 = this;
                    boolean zCompareAndSet = atomicLongFieldUpdater.compareAndSet(aVar2, j10, j11 | ((long) iB));
                    aVar = aVar2;
                    if (zCompareAndSet) {
                        bVarB.g(yVar);
                    }
                    this = aVar;
                } else {
                    continue;
                }
            }
            if (bVarB == null) {
                return false;
            }
            if (b.f26471j.compareAndSet(bVarB, -1, 0)) {
                LockSupport.unpark(bVarB);
                return true;
            }
            this = aVar;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        t<b> tVar = this.f26469g;
        int iA = tVar.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            b bVarB = tVar.b(i15);
            if (bVarB != null) {
                k kVar = bVarB.f26472a;
                kVar.getClass();
                int i16 = k.f26495b.get(kVar) != null ? (k.f26496c.get(kVar) - k.f26497d.get(kVar)) + 1 : k.f26496c.get(kVar) - k.f26497d.get(kVar);
                int i17 = C0284a.f26470a[bVarB.f26474c.ordinal()];
                if (i17 == 1) {
                    i12++;
                } else if (i17 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i16);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i17 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i16);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i17 == 4) {
                    i13++;
                    if (i16 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i16);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i17 != 5) {
                        throw new n();
                    }
                    i14++;
                }
            }
        }
        long j10 = f26461j.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f26466d);
        sb5.append('@');
        sb5.append(K.e(this));
        sb5.append("[Pool Size {core = ");
        int i18 = this.f26463a;
        sb5.append(i18);
        sb5.append(", max = ");
        C1283d.f(sb5, this.f26464b, "}, Worker States {CPU = ", i10, ", blocking = ");
        C1283d.f(sb5, i11, ", parked = ", i12, ", dormant = ");
        C1283d.f(sb5, i13, ", terminated = ", i14, "}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f26467e.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f26468f.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j10));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j10) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i18 - ((int) ((j10 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}

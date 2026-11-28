package p496Xj;

import ai.C8537n;
import com.google.android.gms.internal.measurement.C17167h0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p174I3.C2212d;
import p195J3.C2446B;
import p195J3.C2519q;
import p195J3.C2521r;
import p292Nj.C4060K;
import p436Uj.C6893t;
import p436Uj.C6898y;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: Xj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC7856a implements Executor, Closeable {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicLongFieldUpdater f26813h = AtomicLongFieldUpdater.newUpdater(ExecutorC7856a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicLongFieldUpdater f26814j = AtomicLongFieldUpdater.newUpdater(ExecutorC7856a.class, "controlState$volatile");

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f26815k = AtomicIntegerFieldUpdater.newUpdater(ExecutorC7856a.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: l */
    public static final C6898y f26816l = new C6898y("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a */
    public final int f26817a;

    /* JADX INFO: renamed from: b */
    public final int f26818b;

    /* JADX INFO: renamed from: c */
    public final long f26819c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d */
    public final String f26820d;

    /* JADX INFO: renamed from: e */
    public final C7859d f26821e;

    /* JADX INFO: renamed from: f */
    public final C7859d f26822f;

    /* JADX INFO: renamed from: g */
    public final C6893t<b> f26823g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: Xj.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26824a;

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
            f26824a = iArr;
        }
    }

    /* JADX INFO: renamed from: Xj.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends Thread {

        /* JADX INFO: renamed from: j */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f26825j = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a */
        public final C7866k f26826a;

        /* JADX INFO: renamed from: b */
        public final C19964F<AbstractRunnableC7862g> f26827b;

        /* JADX INFO: renamed from: c */
        public c f26828c;

        /* JADX INFO: renamed from: d */
        public long f26829d;

        /* JADX INFO: renamed from: e */
        public long f26830e;

        /* JADX INFO: renamed from: f */
        public int f26831f;

        /* JADX INFO: renamed from: g */
        public boolean f26832g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        public b() {
            throw null;
        }

        public b(int i10) {
            setDaemon(true);
            setContextClassLoader(ExecutorC7856a.this.getClass().getClassLoader());
            this.f26826a = new C7866k();
            this.f26827b = new C19964F<>();
            this.f26828c = c.DORMANT;
            this.nextParkedWorker = ExecutorC7856a.f26816l;
            int iNanoTime = (int) System.nanoTime();
            this.f26831f = iNanoTime == 0 ? 42 : iNanoTime;
            m10308f(i10);
        }

        /* JADX INFO: renamed from: a */
        public final AbstractRunnableC7862g m10303a(boolean z10) {
            AbstractRunnableC7862g abstractRunnableC7862gM10307e;
            AbstractRunnableC7862g abstractRunnableC7862gM10307e2;
            ExecutorC7856a executorC7856a;
            long j10;
            c cVar = this.f26828c;
            c cVar2 = c.CPU_ACQUIRED;
            AbstractRunnableC7862g abstractRunnableC7862g = null;
            C7866k c7866k = this.f26826a;
            ExecutorC7856a executorC7856a2 = ExecutorC7856a.this;
            if (cVar != cVar2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC7856a.f26814j;
                do {
                    executorC7856a = ExecutorC7856a.this;
                    j10 = atomicLongFieldUpdater.get(executorC7856a);
                    if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                        c7866k.getClass();
                        loop1: while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7866k.f26849b;
                            AbstractRunnableC7862g abstractRunnableC7862g2 = (AbstractRunnableC7862g) atomicReferenceFieldUpdater.get(c7866k);
                            if (abstractRunnableC7862g2 == null || !abstractRunnableC7862g2.f26840b) {
                                int i10 = C7866k.f26851d.get(c7866k);
                                int i11 = C7866k.f26850c.get(c7866k);
                                while (i10 != i11 && C7866k.f26852e.get(c7866k) != 0) {
                                    i11--;
                                    AbstractRunnableC7862g abstractRunnableC7862gM10314c = c7866k.m10314c(i11, true);
                                    if (abstractRunnableC7862gM10314c != null) {
                                        abstractRunnableC7862g = abstractRunnableC7862gM10314c;
                                        break;
                                    }
                                }
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(c7866k, abstractRunnableC7862g2, null)) {
                                    abstractRunnableC7862g = abstractRunnableC7862g2;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(c7866k) == abstractRunnableC7862g2);
                        }
                        if (abstractRunnableC7862g != null) {
                            return abstractRunnableC7862g;
                        }
                        AbstractRunnableC7862g abstractRunnableC7862gM9263d = executorC7856a2.f26822f.m9263d();
                        return abstractRunnableC7862gM9263d == null ? m10311i(1) : abstractRunnableC7862gM9263d;
                    }
                } while (!ExecutorC7856a.f26814j.compareAndSet(executorC7856a, j10, j10 - 4398046511104L));
                this.f26828c = c.CPU_ACQUIRED;
            }
            if (z10) {
                boolean z11 = m10306d(executorC7856a2.f26817a * 2) == 0;
                if (z11 && (abstractRunnableC7862gM10307e2 = m10307e()) != null) {
                    return abstractRunnableC7862gM10307e2;
                }
                c7866k.getClass();
                AbstractRunnableC7862g abstractRunnableC7862gM10313b = (AbstractRunnableC7862g) C7866k.f26849b.getAndSet(c7866k, null);
                if (abstractRunnableC7862gM10313b == null) {
                    abstractRunnableC7862gM10313b = c7866k.m10313b();
                }
                if (abstractRunnableC7862gM10313b != null) {
                    return abstractRunnableC7862gM10313b;
                }
                if (!z11 && (abstractRunnableC7862gM10307e = m10307e()) != null) {
                    return abstractRunnableC7862gM10307e;
                }
            } else {
                AbstractRunnableC7862g abstractRunnableC7862gM10307e3 = m10307e();
                if (abstractRunnableC7862gM10307e3 != null) {
                    return abstractRunnableC7862gM10307e3;
                }
            }
            return m10311i(3);
        }

        /* JADX INFO: renamed from: b */
        public final int m10304b() {
            return this.indexInArray;
        }

        /* JADX INFO: renamed from: c */
        public final Object m10305c() {
            return this.nextParkedWorker;
        }

        /* JADX INFO: renamed from: d */
        public final int m10306d(int i10) {
            int i11 = this.f26831f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f26831f = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i15 & i14 : (Integer.MAX_VALUE & i14) % i10;
        }

        /* JADX INFO: renamed from: e */
        public final AbstractRunnableC7862g m10307e() {
            int iM10306d = m10306d(2);
            ExecutorC7856a executorC7856a = ExecutorC7856a.this;
            if (iM10306d == 0) {
                AbstractRunnableC7862g abstractRunnableC7862gM9263d = executorC7856a.f26821e.m9263d();
                return abstractRunnableC7862gM9263d != null ? abstractRunnableC7862gM9263d : executorC7856a.f26822f.m9263d();
            }
            AbstractRunnableC7862g abstractRunnableC7862gM9263d2 = executorC7856a.f26822f.m9263d();
            return abstractRunnableC7862gM9263d2 != null ? abstractRunnableC7862gM9263d2 : executorC7856a.f26821e.m9263d();
        }

        /* JADX INFO: renamed from: f */
        public final void m10308f(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ExecutorC7856a.this.f26820d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        /* JADX INFO: renamed from: g */
        public final void m10309g(Object obj) {
            this.nextParkedWorker = obj;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m10310h(c cVar) {
            c cVar2 = this.f26828c;
            boolean z10 = cVar2 == c.CPU_ACQUIRED;
            if (z10) {
                ExecutorC7856a.f26814j.addAndGet(ExecutorC7856a.this, 4398046511104L);
            }
            if (cVar2 != cVar) {
                this.f26828c = cVar;
            }
            return z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v1, types: [T, Xj.g, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v14, types: [Xj.g] */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5, types: [Xj.g] */
        /* JADX INFO: renamed from: i */
        public final AbstractRunnableC7862g m10311i(int i10) {
            int i11;
            long j10;
            T tM10314c;
            long j11;
            long j12;
            T t9;
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC7856a.f26814j;
            ExecutorC7856a executorC7856a = ExecutorC7856a.this;
            int i12 = (int) (atomicLongFieldUpdater.get(executorC7856a) & 2097151);
            Object obj = null;
            if (i12 < 2) {
                return null;
            }
            int iM10306d = m10306d(i12);
            int i13 = 0;
            long jMin = Long.MAX_VALUE;
            while (i13 < i12) {
                int i14 = iM10306d + 1;
                if (i14 > i12) {
                    i14 = 1;
                }
                b bVarM9269b = executorC7856a.f26823g.m9269b(i14);
                if (bVarM9269b == null || bVarM9269b == this) {
                    i11 = i14;
                } else {
                    C7866k c7866k = bVarM9269b.f26826a;
                    if (i10 != 3) {
                        c7866k.getClass();
                        int i15 = C7866k.f26851d.get(c7866k);
                        int i16 = C7866k.f26850c.get(c7866k);
                        boolean z10 = i10 == 1;
                        while (true) {
                            if (i15 != i16) {
                                j10 = 0;
                                if (!z10 || C7866k.f26852e.get(c7866k) != 0) {
                                    int i17 = i15 + 1;
                                    tM10314c = c7866k.m10314c(i15, z10);
                                    if (tM10314c != 0) {
                                        break;
                                    }
                                    i15 = i17;
                                }
                            } else {
                                j10 = 0;
                            }
                            tM10314c = obj;
                            break;
                        }
                    } else {
                        tM10314c = c7866k.m10313b();
                        j10 = 0;
                    }
                    C19964F<AbstractRunnableC7862g> c19964f = this.f26827b;
                    Object obj2 = obj;
                    if (tM10314c == 0) {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7866k.f26849b;
                            ?? r14 = (AbstractRunnableC7862g) atomicReferenceFieldUpdater.get(c7866k);
                            if (r14 == 0) {
                                j11 = -1;
                            } else {
                                j11 = -1;
                                if (((r14.f26840b ? 1 : 2) & i10) != 0) {
                                    C7864i.f26847f.getClass();
                                    i11 = i14;
                                    long jNanoTime = System.nanoTime() - r14.f26839a;
                                    long j13 = C7864i.f26843b;
                                    if (jNanoTime < j13) {
                                        j12 = j13 - jNanoTime;
                                        t9 = 0;
                                        break;
                                    }
                                    do {
                                        t9 = 0;
                                        if (atomicReferenceFieldUpdater.compareAndSet(c7866k, r14, null)) {
                                            c19964f.f64587a = r14;
                                            j12 = -1;
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater.get(c7866k) == r14);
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
                        c19964f.f64587a = tM10314c;
                        i11 = i14;
                        j12 = -1;
                        j11 = -1;
                        t9 = obj;
                    }
                    if (j12 == j11) {
                        AbstractRunnableC7862g abstractRunnableC7862g = c19964f.f64587a;
                        c19964f.f64587a = t9;
                        return abstractRunnableC7862g;
                    }
                    if (j12 > j10) {
                        jMin = Math.min(jMin, j12);
                    }
                }
                i13++;
                iM10306d = i11;
                obj = null;
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f26830e = jMin;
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
                    ExecutorC7856a executorC7856a = ExecutorC7856a.this;
                    executorC7856a.getClass();
                    if (ExecutorC7856a.f26815k.get(executorC7856a) != 1) {
                        c cVar = this.f26828c;
                        c cVar2 = c.TERMINATED;
                        if (cVar == cVar2) {
                            break loop0;
                        }
                        AbstractRunnableC7862g abstractRunnableC7862gM10303a = m10303a(this.f26832g);
                        if (abstractRunnableC7862gM10303a == null) {
                            this.f26832g = false;
                            if (this.f26830e == 0) {
                                Object obj = this.nextParkedWorker;
                                C6898y c6898y = ExecutorC7856a.f26816l;
                                long j11 = 2097151;
                                if (obj != c6898y) {
                                    f26825j.set(this, -1);
                                    while (this.nextParkedWorker != ExecutorC7856a.f26816l) {
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f26825j;
                                        if (atomicIntegerFieldUpdater.get(this) != -1) {
                                            break;
                                        }
                                        ExecutorC7856a executorC7856a2 = ExecutorC7856a.this;
                                        executorC7856a2.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = ExecutorC7856a.f26815k;
                                        if (atomicIntegerFieldUpdater2.get(executorC7856a2) == 1) {
                                            break;
                                        }
                                        c cVar3 = this.f26828c;
                                        c cVar4 = c.TERMINATED;
                                        if (cVar3 == cVar4) {
                                            break;
                                        }
                                        m10310h(c.PARKING);
                                        Thread.interrupted();
                                        if (this.f26829d == 0) {
                                            this.f26829d = System.nanoTime() + ExecutorC7856a.this.f26819c;
                                        }
                                        LockSupport.parkNanos(ExecutorC7856a.this.f26819c);
                                        if (System.nanoTime() - this.f26829d >= 0) {
                                            this.f26829d = 0L;
                                            ExecutorC7856a executorC7856a3 = ExecutorC7856a.this;
                                            synchronized (executorC7856a3.f26823g) {
                                                try {
                                                    if (!(atomicIntegerFieldUpdater2.get(executorC7856a3) == 1)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC7856a.f26814j;
                                                        if (((int) (atomicLongFieldUpdater2.get(executorC7856a3) & j11)) > executorC7856a3.f26817a) {
                                                            if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                int i11 = this.indexInArray;
                                                                m10308f(0);
                                                                executorC7856a3.m10300h(this, i11, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(executorC7856a3) & j11);
                                                                if (andDecrement != i11) {
                                                                    b bVarM9269b = executorC7856a3.f26823g.m9269b(andDecrement);
                                                                    C19981l.m26522d(bVarM9269b);
                                                                    b bVar = bVarM9269b;
                                                                    executorC7856a3.f26823g.m9270c(i11, bVar);
                                                                    bVar.m10308f(i11);
                                                                    executorC7856a3.m10300h(bVar, andDecrement, i11);
                                                                }
                                                                executorC7856a3.f26823g.m9270c(andDecrement, null);
                                                                Unit unit = Unit.f64582a;
                                                                this.f26828c = cVar4;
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
                                    ExecutorC7856a executorC7856a4 = ExecutorC7856a.this;
                                    executorC7856a4.getClass();
                                    if (this.nextParkedWorker == c6898y) {
                                        do {
                                            atomicLongFieldUpdater = ExecutorC7856a.f26813h;
                                            j10 = atomicLongFieldUpdater.get(executorC7856a4);
                                            i10 = this.indexInArray;
                                            this.nextParkedWorker = executorC7856a4.f26823g.m9269b((int) (j10 & 2097151));
                                        } while (!atomicLongFieldUpdater.compareAndSet(executorC7856a4, j10, ((2097152 + j10) & (-2097152)) | ((long) i10)));
                                    }
                                }
                            } else {
                                if (z10) {
                                    m10310h(c.PARKING);
                                    Thread.interrupted();
                                    LockSupport.parkNanos(this.f26830e);
                                    this.f26830e = 0L;
                                    break;
                                }
                                z10 = true;
                            }
                        } else {
                            this.f26830e = 0L;
                            this.f26829d = 0L;
                            if (this.f26828c == c.PARKING) {
                                this.f26828c = c.BLOCKING;
                            }
                            boolean z11 = abstractRunnableC7862gM10303a.f26840b;
                            ExecutorC7856a executorC7856a5 = ExecutorC7856a.this;
                            if (!z11) {
                                executorC7856a5.getClass();
                                try {
                                    abstractRunnableC7862gM10303a.run();
                                    break;
                                } catch (Throwable th3) {
                                    Thread threadCurrentThread = Thread.currentThread();
                                    threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th3);
                                    break;
                                }
                            }
                            if (m10310h(c.BLOCKING) && !executorC7856a5.m10302j() && !executorC7856a5.m10301i(ExecutorC7856a.f26814j.get(executorC7856a5))) {
                                executorC7856a5.m10302j();
                            }
                            executorC7856a5.getClass();
                            try {
                                abstractRunnableC7862gM10303a.run();
                            } catch (Throwable th4) {
                                Thread threadCurrentThread2 = Thread.currentThread();
                                threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th4);
                            }
                            ExecutorC7856a.f26814j.addAndGet(executorC7856a5, -2097152L);
                            if (this.f26828c == cVar2) {
                                break;
                            }
                            this.f26828c = c.DORMANT;
                            break;
                        }
                    } else {
                        break loop0;
                    }
                }
            }
            m10310h(c.TERMINATED);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Xj.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(cVarArr);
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

    public ExecutorC7856a(int i10, long j10, String str, int i11) {
        this.f26817a = i10;
        this.f26818b = i11;
        this.f26819c = j10;
        this.f26820d = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Core pool size ", " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(C2521r.m4025d(i11, i10, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(C2519q.m4021d(i11, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.f26821e = new C7859d();
        this.f26822f = new C7859d();
        this.f26823g = new C6893t<>((i10 + 1) * 2);
        this.controlState$volatile = ((long) i10) << 42;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m10297c(ExecutorC7856a executorC7856a, Runnable runnable, int i10) {
        executorC7856a.m10299b(runnable, false, (i10 & 4) == 0);
    }

    /* JADX INFO: renamed from: a */
    public final int m10298a() {
        synchronized (this.f26823g) {
            try {
                if (f26815k.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f26814j;
                long j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 & 2097151);
                int i11 = i10 - ((int) ((j10 & 4398044413952L) >> 21));
                if (i11 < 0) {
                    i11 = 0;
                }
                if (i11 >= this.f26817a) {
                    return 0;
                }
                if (i10 >= this.f26818b) {
                    return 0;
                }
                int i12 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i12 <= 0 || this.f26823g.m9269b(i12) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                b bVar = new b(i12);
                this.f26823g.m9270c(i12, bVar);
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

    /* JADX INFO: renamed from: b */
    public final void m10299b(Runnable runnable, boolean z10, boolean z11) {
        AbstractRunnableC7862g c7863h;
        c cVar;
        C7864i.f26847f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC7862g) {
            c7863h = (AbstractRunnableC7862g) runnable;
            c7863h.f26839a = jNanoTime;
            c7863h.f26840b = z10;
        } else {
            c7863h = new C7863h(runnable, jNanoTime, z10);
        }
        boolean z12 = c7863h.f26840b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f26814j;
        long jAddAndGet = z12 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
        if (bVar == null || !C19981l.m26521c(ExecutorC7856a.this, this)) {
            bVar = null;
        }
        if (bVar != null && (cVar = bVar.f26828c) != c.TERMINATED && (c7863h.f26840b || cVar != c.BLOCKING)) {
            bVar.f26832g = true;
            C7866k c7866k = bVar.f26826a;
            if (z11) {
                c7863h = c7866k.m10312a(c7863h);
            } else {
                c7866k.getClass();
                AbstractRunnableC7862g abstractRunnableC7862g = (AbstractRunnableC7862g) C7866k.f26849b.getAndSet(c7866k, c7863h);
                c7863h = abstractRunnableC7862g == null ? null : c7866k.m10312a(abstractRunnableC7862g);
            }
        }
        if (c7863h != null) {
            if (!(c7863h.f26840b ? this.f26822f.m9260a(c7863h) : this.f26821e.m9260a(c7863h))) {
                throw new RejectedExecutionException(C2446B.m3847a(new StringBuilder(), this.f26820d, " was terminated"));
            }
        }
        if (z12) {
            if (m10302j() || m10301i(jAddAndGet)) {
                return;
            }
            m10302j();
            return;
        }
        if (m10302j() || m10301i(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m10302j();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i10;
        AbstractRunnableC7862g abstractRunnableC7862gM9263d;
        if (f26815k.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
            if (bVar == null || !C19981l.m26521c(ExecutorC7856a.this, this)) {
                bVar = null;
            }
            synchronized (this.f26823g) {
                i10 = (int) (f26814j.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    b bVarM9269b = this.f26823g.m9269b(i11);
                    C19981l.m26522d(bVarM9269b);
                    b bVar2 = bVarM9269b;
                    if (bVar2 != bVar) {
                        while (bVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(bVar2);
                            bVar2.join(10000L);
                        }
                        C7866k c7866k = bVar2.f26826a;
                        C7859d c7859d = this.f26822f;
                        c7866k.getClass();
                        AbstractRunnableC7862g abstractRunnableC7862g = (AbstractRunnableC7862g) C7866k.f26849b.getAndSet(c7866k, null);
                        if (abstractRunnableC7862g != null) {
                            c7859d.m9260a(abstractRunnableC7862g);
                        }
                        while (true) {
                            AbstractRunnableC7862g abstractRunnableC7862gM10313b = c7866k.m10313b();
                            if (abstractRunnableC7862gM10313b == null) {
                                break;
                            } else {
                                c7859d.m9260a(abstractRunnableC7862gM10313b);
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
            this.f26822f.m9261b();
            this.f26821e.m9261b();
            while (true) {
                if (bVar != null) {
                    abstractRunnableC7862gM9263d = bVar.m10303a(true);
                    if (abstractRunnableC7862gM9263d == null) {
                        abstractRunnableC7862gM9263d = this.f26821e.m9263d();
                        if (abstractRunnableC7862gM9263d == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    abstractRunnableC7862gM9263d = this.f26821e.m9263d();
                    if (abstractRunnableC7862gM9263d == null && (abstractRunnableC7862gM9263d = this.f26822f.m9263d()) == null) {
                        break;
                    }
                }
                try {
                    abstractRunnableC7862gM9263d.run();
                } catch (Throwable th2) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                }
            }
            if (bVar != null) {
                bVar.m10310h(c.TERMINATED);
            }
            f26813h.set(this, 0L);
            f26814j.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m10297c(this, runnable, 6);
    }

    /* JADX INFO: renamed from: h */
    public final void m10300h(b bVar, int i10, int i11) {
        while (true) {
            long j10 = f26813h.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                if (i11 == 0) {
                    Object objM10305c = bVar.m10305c();
                    while (true) {
                        if (objM10305c == f26816l) {
                            i12 = -1;
                            break;
                        }
                        if (objM10305c == null) {
                            i12 = 0;
                            break;
                        }
                        b bVar2 = (b) objM10305c;
                        int iM10304b = bVar2.m10304b();
                        if (iM10304b != 0) {
                            i12 = iM10304b;
                            break;
                        }
                        objM10305c = bVar2.m10305c();
                    }
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0) {
                ExecutorC7856a executorC7856a = this;
                if (f26813h.compareAndSet(executorC7856a, j10, ((long) i12) | j11)) {
                    return;
                } else {
                    this = executorC7856a;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m10301i(long j10) {
        int i10 = ((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = this.f26817a;
        if (i10 < i11) {
            int iM10298a = m10298a();
            if (iM10298a == 1 && i11 > 1) {
                m10298a();
            }
            if (iM10298a > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10302j() {
        ExecutorC7856a executorC7856a;
        C6898y c6898y;
        int iM10304b;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f26813h;
            long j10 = atomicLongFieldUpdater.get(this);
            b bVarM9269b = this.f26823g.m9269b((int) (2097151 & j10));
            if (bVarM9269b == null) {
                bVarM9269b = null;
                executorC7856a = this;
            } else {
                long j11 = (2097152 + j10) & (-2097152);
                Object objM10305c = bVarM9269b.m10305c();
                while (true) {
                    c6898y = f26816l;
                    if (objM10305c == c6898y) {
                        iM10304b = -1;
                        break;
                    }
                    if (objM10305c == null) {
                        iM10304b = 0;
                        break;
                    }
                    b bVar = (b) objM10305c;
                    iM10304b = bVar.m10304b();
                    if (iM10304b != 0) {
                        break;
                    }
                    objM10305c = bVar.m10305c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (iM10304b >= 0) {
                    ExecutorC7856a executorC7856a2 = this;
                    boolean zCompareAndSet = atomicLongFieldUpdater.compareAndSet(executorC7856a2, j10, j11 | ((long) iM10304b));
                    executorC7856a = executorC7856a2;
                    if (zCompareAndSet) {
                        bVarM9269b.m10309g(c6898y);
                    }
                    this = executorC7856a;
                } else {
                    continue;
                }
            }
            if (bVarM9269b == null) {
                return false;
            }
            if (b.f26825j.compareAndSet(bVarM9269b, -1, 0)) {
                LockSupport.unpark(bVarM9269b);
                return true;
            }
            this = executorC7856a;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C6893t<b> c6893t = this.f26823g;
        int iM9268a = c6893t.m9268a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iM9268a; i15++) {
            b bVarM9269b = c6893t.m9269b(i15);
            if (bVarM9269b != null) {
                C7866k c7866k = bVarM9269b.f26826a;
                c7866k.getClass();
                int i16 = C7866k.f26849b.get(c7866k) != null ? (C7866k.f26850c.get(c7866k) - C7866k.f26851d.get(c7866k)) + 1 : C7866k.f26850c.get(c7866k) - C7866k.f26851d.get(c7866k);
                int i17 = a.f26824a[bVarM9269b.f26828c.ordinal()];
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
                        throw new C8537n();
                    }
                    i14++;
                }
            }
        }
        long j10 = f26814j.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f26820d);
        sb5.append('@');
        sb5.append(C4060K.m6153e(this));
        sb5.append("[Pool Size {core = ");
        int i18 = this.f26817a;
        sb5.append(i18);
        sb5.append(", max = ");
        C2212d.m3579f(sb5, this.f26818b, "}, Worker States {CPU = ", i10, ", blocking = ");
        C2212d.m3579f(sb5, i11, ", parked = ", i12, ", dormant = ");
        C2212d.m3579f(sb5, i13, ", terminated = ", i14, "}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f26821e.m9262c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f26822f.m9262c());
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

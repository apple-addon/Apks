package p835qg;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;
import ne.C20856m;

/* JADX INFO: renamed from: qg.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC22826o implements Executor {

    /* JADX INFO: renamed from: f */
    public static final Logger f76076f = Logger.getLogger(ExecutorC22826o.class.getName());

    /* JADX INFO: renamed from: a */
    public final Executor f76077a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f76078b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public c f76079c = c.IDLE;

    /* JADX INFO: renamed from: d */
    public long f76080d = 0;

    /* JADX INFO: renamed from: e */
    public final b f76081e = new b();

    /* JADX INFO: renamed from: qg.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f76082a;

        public a(Runnable runnable) {
            this.f76082a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f76082a.run();
        }

        public final String toString() {
            return this.f76082a.toString();
        }
    }

    /* JADX INFO: renamed from: qg.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public Runnable f76083a;

        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0036 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
        
            r9.f76083a.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0055, code lost:
        
            p835qg.ExecutorC22826o.f76076f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r9.f76083a, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0070, code lost:
        
            r9.f76083a = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m29131a() {
            Runnable runnable;
            boolean z10 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (ExecutorC22826o.this.f76078b) {
                        if (z10) {
                            runnable = (Runnable) ExecutorC22826o.this.f76078b.poll();
                            this.f76083a = runnable;
                            if (runnable == null) {
                                ExecutorC22826o.this.f76079c = c.IDLE;
                            }
                        } else {
                            ExecutorC22826o executorC22826o = ExecutorC22826o.this;
                            c cVar = executorC22826o.f76079c;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                executorC22826o.f76080d++;
                                executorC22826o.f76079c = cVar2;
                                z10 = true;
                                runnable = (Runnable) ExecutorC22826o.this.f76078b.poll();
                                this.f76083a = runnable;
                                if (runnable == null) {
                                    ExecutorC22826o.this.f76079c = c.IDLE;
                                }
                            }
                        }
                    }
                    if (zInterrupted) {
                        break;
                    } else {
                        return;
                    }
                    this.f76083a = null;
                } catch (Throwable th2) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            Thread.currentThread().interrupt();
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                m29131a();
            } catch (Error e10) {
                synchronized (ExecutorC22826o.this.f76078b) {
                    ExecutorC22826o.this.f76079c = c.IDLE;
                    throw e10;
                }
            }
        }

        public final String toString() {
            Runnable runnable = this.f76083a;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + ExecutorC22826o.this.f76079c + "}";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: qg.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ c[] $VALUES;
        public static final c IDLE;
        public static final c QUEUED;
        public static final c QUEUING;
        public static final c RUNNING;

        static {
            c cVar = new c("IDLE", 0);
            IDLE = cVar;
            c cVar2 = new c("QUEUING", 1);
            QUEUING = cVar2;
            c cVar3 = new c("QUEUED", 2);
            QUEUED = cVar3;
            c cVar4 = new c("RUNNING", 3);
            RUNNING = cVar4;
            $VALUES = new c[]{cVar, cVar2, cVar3, cVar4};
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

    public ExecutorC22826o(Executor executor) {
        C20856m.m27427h(executor);
        this.f76077a = executor;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x005f  */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c cVar;
        boolean z10;
        C20856m.m27427h(runnable);
        synchronized (this.f76078b) {
            c cVar2 = this.f76079c;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f76080d;
                a aVar = new a(runnable);
                this.f76078b.add(aVar);
                c cVar3 = c.QUEUING;
                this.f76079c = cVar3;
                try {
                    this.f76077a.execute(this.f76081e);
                    if (this.f76079c != cVar3) {
                        return;
                    }
                    synchronized (this.f76078b) {
                        try {
                            if (this.f76080d == j10 && this.f76079c == cVar3) {
                                this.f76079c = cVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f76078b) {
                        try {
                            c cVar4 = this.f76079c;
                            if (cVar4 != c.IDLE && cVar4 != c.QUEUING) {
                                z10 = false;
                            } else if (this.f76078b.removeLastOccurrence(aVar)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!(e10 instanceof RejectedExecutionException) || z10) {
                                throw e10;
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            this.f76078b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f76077a + "}";
    }
}

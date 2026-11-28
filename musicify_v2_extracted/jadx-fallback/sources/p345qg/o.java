package p345qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.logging.Logger f74362f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.Executor f74363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayDeque f74364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public qg.o.c f74365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f74366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final qg.o.b f74367e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Runnable f74368a;

        public a(java.lang.Runnable r1) {
                r0 = this;
                r0.<init>()
                r0.f74368a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                java.lang.Runnable r0 = r0.f74368a
                r0.run()
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.Runnable r0 = r0.f74368a
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Runnable f74369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p345qg.o f74370b;

        public b(p345qg.o r1) {
                r0 = this;
                r0.<init>()
                r0.f74370b = r1
                return
        }

        public final void a() {
                r9 = this;
                r0 = 0
                r1 = r0
            L2:
                qg.o r2 = r9.f74370b     // Catch: java.lang.Throwable -> L50
                java.util.ArrayDeque r2 = r2.f74364b     // Catch: java.lang.Throwable -> L50
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L50
                if (r0 != 0) goto L28
                qg.o r0 = r9.f74370b     // Catch: java.lang.Throwable -> L1c
                qg.o$c r3 = r0.f74365c     // Catch: java.lang.Throwable -> L1c
                qg.o$c r4 = qg.o.c.RUNNING     // Catch: java.lang.Throwable -> L1c
                if (r3 != r4) goto L1e
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                if (r1 == 0) goto L40
            L14:
                java.lang.Thread r9 = java.lang.Thread.currentThread()
                r9.interrupt()
                goto L40
            L1c:
                r9 = move-exception
                goto L73
            L1e:
                long r5 = r0.f74366d     // Catch: java.lang.Throwable -> L1c
                r7 = 1
                long r5 = r5 + r7
                r0.f74366d = r5     // Catch: java.lang.Throwable -> L1c
                r0.f74365c = r4     // Catch: java.lang.Throwable -> L1c
                r0 = 1
            L28:
                qg.o r3 = r9.f74370b     // Catch: java.lang.Throwable -> L1c
                java.util.ArrayDeque r3 = r3.f74364b     // Catch: java.lang.Throwable -> L1c
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L1c
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L1c
                r9.f74369a = r3     // Catch: java.lang.Throwable -> L1c
                if (r3 != 0) goto L41
                qg.o r9 = r9.f74370b     // Catch: java.lang.Throwable -> L1c
                qg.o$c r0 = qg.o.c.IDLE     // Catch: java.lang.Throwable -> L1c
                r9.f74365c = r0     // Catch: java.lang.Throwable -> L1c
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                if (r1 == 0) goto L40
                goto L14
            L40:
                return
            L41:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L50
                r1 = r1 | r2
                r2 = 0
                java.lang.Runnable r3 = r9.f74369a     // Catch: java.lang.Throwable -> L52 java.lang.RuntimeException -> L54
                r3.run()     // Catch: java.lang.Throwable -> L52 java.lang.RuntimeException -> L54
            L4d:
                r9.f74369a = r2     // Catch: java.lang.Throwable -> L50
                goto L2
            L50:
                r9 = move-exception
                goto L75
            L52:
                r0 = move-exception
                goto L70
            L54:
                r3 = move-exception
                java.util.logging.Logger r4 = p345qg.o.f74362f     // Catch: java.lang.Throwable -> L52
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L52
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52
                r6.<init>()     // Catch: java.lang.Throwable -> L52
                java.lang.String r7 = "Exception while executing runnable "
                r6.append(r7)     // Catch: java.lang.Throwable -> L52
                java.lang.Runnable r7 = r9.f74369a     // Catch: java.lang.Throwable -> L52
                r6.append(r7)     // Catch: java.lang.Throwable -> L52
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L52
                r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L52
                goto L4d
            L70:
                r9.f74369a = r2     // Catch: java.lang.Throwable -> L50
                throw r0     // Catch: java.lang.Throwable -> L50
            L73:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                throw r9     // Catch: java.lang.Throwable -> L50
            L75:
                if (r1 == 0) goto L7e
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L7e:
                throw r9
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                r3.a()     // Catch: java.lang.Error -> L4
                return
            L4:
                r0 = move-exception
                qg.o r1 = r3.f74370b
                java.util.ArrayDeque r1 = r1.f74364b
                monitor-enter(r1)
                qg.o r3 = r3.f74370b     // Catch: java.lang.Throwable -> L12
                qg.o$c r2 = qg.o.c.IDLE     // Catch: java.lang.Throwable -> L12
                r3.f74365c = r2     // Catch: java.lang.Throwable -> L12
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
                throw r0
            L12:
                r3 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
                throw r3
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.Runnable r0 = r3.f74369a
                java.lang.String r1 = "}"
                if (r0 == 0) goto L18
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r2 = "SequentialExecutorWorker{running="
                r3.<init>(r2)
                r3.append(r0)
                r3.append(r1)
                java.lang.String r3 = r3.toString()
                return r3
            L18:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "SequentialExecutorWorker{state="
                r0.<init>(r2)
                qg.o r3 = r3.f74370b
                qg.o$c r3 = r3.f74365c
                r0.append(r3)
                r0.append(r1)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<qg.o.c> {
        private static final /* synthetic */ qg.o.c[] $VALUES = null;
        public static final qg.o.c IDLE = null;
        public static final qg.o.c QUEUED = null;
        public static final qg.o.c QUEUING = null;
        public static final qg.o.c RUNNING = null;

        static {
                qg.o$c r0 = new qg.o$c
                java.lang.String r1 = "IDLE"
                r2 = 0
                r0.<init>(r1, r2)
                qg.o.c.IDLE = r0
                qg.o$c r1 = new qg.o$c
                java.lang.String r2 = "QUEUING"
                r3 = 1
                r1.<init>(r2, r3)
                qg.o.c.QUEUING = r1
                qg.o$c r2 = new qg.o$c
                java.lang.String r3 = "QUEUED"
                r4 = 2
                r2.<init>(r3, r4)
                qg.o.c.QUEUED = r2
                qg.o$c r3 = new qg.o$c
                java.lang.String r4 = "RUNNING"
                r5 = 3
                r3.<init>(r4, r5)
                qg.o.c.RUNNING = r3
                qg.o$c[] r0 = new qg.o.c[]{r0, r1, r2, r3}
                qg.o.c.$VALUES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static qg.o.c valueOf(java.lang.String r1) {
                java.lang.Class<qg.o$c> r0 = qg.o.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                qg.o$c r1 = (qg.o.c) r1
                return r1
        }

        public static qg.o.c[] values() {
                qg.o$c[] r0 = qg.o.c.$VALUES
                java.lang.Object r0 = r0.clone()
                qg.o$c[] r0 = (qg.o.c[]) r0
                return r0
        }
    }

    static {
            java.lang.Class<qg.o> r0 = p345qg.o.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            p345qg.o.f74362f = r0
            return
    }

    public o(java.util.concurrent.Executor r3) {
            r2 = this;
            r2.<init>()
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r2.f74364b = r0
            qg.o$c r0 = qg.o.c.IDLE
            r2.f74365c = r0
            r0 = 0
            r2.f74366d = r0
            qg.o$b r0 = new qg.o$b
            r0.<init>(r2)
            r2.f74367e = r0
            p283ne.C5538m.h(r3)
            r2.f74363a = r3
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r8) {
            r7 = this;
            p283ne.C5538m.h(r8)
            java.util.ArrayDeque r0 = r7.f74364b
            monitor-enter(r0)
            qg.o$c r1 = r7.f74365c     // Catch: java.lang.Throwable -> L6b
            qg.o$c r2 = qg.o.c.RUNNING     // Catch: java.lang.Throwable -> L6b
            if (r1 == r2) goto L6d
            qg.o$c r2 = qg.o.c.QUEUED     // Catch: java.lang.Throwable -> L6b
            if (r1 != r2) goto L11
            goto L6d
        L11:
            long r3 = r7.f74366d     // Catch: java.lang.Throwable -> L6b
            qg.o$a r1 = new qg.o$a     // Catch: java.lang.Throwable -> L6b
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L6b
            java.util.ArrayDeque r8 = r7.f74364b     // Catch: java.lang.Throwable -> L6b
            r8.add(r1)     // Catch: java.lang.Throwable -> L6b
            qg.o$c r8 = qg.o.c.QUEUING     // Catch: java.lang.Throwable -> L6b
            r7.f74365c = r8     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            java.util.concurrent.Executor r0 = r7.f74363a     // Catch: java.lang.Throwable -> L44
            qg.o$b r5 = r7.f74367e     // Catch: java.lang.Throwable -> L44
            r0.execute(r5)     // Catch: java.lang.Throwable -> L44
            qg.o$c r0 = r7.f74365c
            if (r0 == r8) goto L2e
            goto L67
        L2e:
            java.util.ArrayDeque r0 = r7.f74364b
            monitor-enter(r0)
            long r5 = r7.f74366d     // Catch: java.lang.Throwable -> L3e
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L40
            qg.o$c r1 = r7.f74365c     // Catch: java.lang.Throwable -> L3e
            if (r1 != r8) goto L40
            r7.f74365c = r2     // Catch: java.lang.Throwable -> L3e
            goto L40
        L3e:
            r7 = move-exception
            goto L42
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            return
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            throw r7
        L44:
            r8 = move-exception
            java.util.ArrayDeque r2 = r7.f74364b
            monitor-enter(r2)
            qg.o$c r0 = r7.f74365c     // Catch: java.lang.Throwable -> L53
            qg.o$c r3 = qg.o.c.IDLE     // Catch: java.lang.Throwable -> L53
            if (r0 == r3) goto L55
            qg.o$c r3 = qg.o.c.QUEUING     // Catch: java.lang.Throwable -> L53
            if (r0 != r3) goto L5f
            goto L55
        L53:
            r7 = move-exception
            goto L69
        L55:
            java.util.ArrayDeque r7 = r7.f74364b     // Catch: java.lang.Throwable -> L53
            boolean r7 = r7.removeLastOccurrence(r1)     // Catch: java.lang.Throwable -> L53
            if (r7 == 0) goto L5f
            r7 = 1
            goto L60
        L5f:
            r7 = 0
        L60:
            boolean r0 = r8 instanceof java.util.concurrent.RejectedExecutionException     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L68
            if (r7 != 0) goto L68
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L53
        L67:
            return
        L68:
            throw r8     // Catch: java.lang.Throwable -> L53
        L69:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L53
            throw r7
        L6b:
            r7 = move-exception
            goto L74
        L6d:
            java.util.ArrayDeque r7 = r7.f74364b     // Catch: java.lang.Throwable -> L6b
            r7.add(r8)     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            return
        L74:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            throw r7
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SequentialExecutor@"
            r0.<init>(r1)
            int r1 = java.lang.System.identityHashCode(r2)
            r0.append(r1)
            java.lang.String r1 = "{"
            r0.append(r1)
            java.util.concurrent.Executor r2 = r2.f74363a
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}

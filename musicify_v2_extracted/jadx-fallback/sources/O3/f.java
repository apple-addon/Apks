package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements O3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.ArrayDeque<O3.f.b> f14444g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.Object f14445h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.media.MediaCodec f14446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.HandlerThread f14447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O3.f.a f14448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> f14449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3.C0996n f14450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14451f;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O3.f f14452a;

        public a(O3.f r1, android.os.Looper r2) {
                r0 = this;
                r0.f14452a = r1
                r0.<init>(r2)
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r11) {
                r10 = this;
                O3.f r10 = r10.f14452a
                r10.getClass()
                int r0 = r11.what
                r1 = 1
                r2 = 0
                if (r0 == r1) goto L95
                r1 = 2
                if (r0 == r1) goto L57
                r1 = 3
                if (r0 == r1) goto L50
                r1 = 4
                if (r0 == r1) goto L31
                java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r0 = r10.f14449d
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                int r10 = r11.what
                java.lang.String r10 = java.lang.String.valueOf(r10)
                r1.<init>(r10)
            L21:
                boolean r10 = r0.compareAndSet(r2, r1)
                if (r10 == 0) goto L29
                goto Lbe
            L29:
                java.lang.Object r10 = r0.get()
                if (r10 == 0) goto L21
                goto Lbe
            L31:
                java.lang.Object r11 = r11.obj
                android.os.Bundle r11 = (android.os.Bundle) r11
                android.media.MediaCodec r0 = r10.f14446a     // Catch: java.lang.RuntimeException -> L3c
                r0.setParameters(r11)     // Catch: java.lang.RuntimeException -> L3c
                goto Lbe
            L3c:
                r0 = move-exception
                r11 = r0
                java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r0 = r10.f14449d
            L40:
                boolean r10 = r0.compareAndSet(r2, r11)
                if (r10 == 0) goto L48
                goto Lbe
            L48:
                java.lang.Object r10 = r0.get()
                if (r10 == 0) goto L40
                goto Lbe
            L50:
                C3.n r10 = r10.f14450e
                r10.d()
                goto Lbe
            L57:
                java.lang.Object r11 = r11.obj
                r1 = r11
                O3.f$b r1 = (O3.f.b) r1
                int r4 = r1.f14453a
                android.media.MediaCodec$CryptoInfo r6 = r1.f14455c
                long r7 = r1.f14456d
                int r9 = r1.f14457e
                int r11 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.RuntimeException -> L71
                r0 = 31
                r5 = 0
                if (r11 < r0) goto L74
                android.media.MediaCodec r3 = r10.f14446a     // Catch: java.lang.RuntimeException -> L71
                r3.queueSecureInputBuffer(r4, r5, r6, r7, r9)     // Catch: java.lang.RuntimeException -> L71
                goto L93
            L71:
                r0 = move-exception
                r11 = r0
                goto L81
            L74:
                java.lang.Object r11 = O3.f.f14445h     // Catch: java.lang.RuntimeException -> L71
                monitor-enter(r11)     // Catch: java.lang.RuntimeException -> L71
                android.media.MediaCodec r3 = r10.f14446a     // Catch: java.lang.Throwable -> L7e
                r3.queueSecureInputBuffer(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L7e
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L7e
                goto L93
            L7e:
                r0 = move-exception
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L7e
                throw r0     // Catch: java.lang.RuntimeException -> L71
            L81:
                r0.getMessage()
                java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r3 = r10.f14449d
            L86:
                boolean r10 = r3.compareAndSet(r2, r0)
                if (r10 == 0) goto L8d
                goto L93
            L8d:
                java.lang.Object r10 = r3.get()
                if (r10 == 0) goto L86
            L93:
                r2 = r1
                goto Lbe
            L95:
                java.lang.Object r11 = r11.obj
                O3.f$b r11 = (O3.f.b) r11
                int r4 = r11.f14453a
                int r6 = r11.f14454b
                long r7 = r11.f14456d
                int r9 = r11.f14457e
                android.media.MediaCodec r0 = r10.f14446a     // Catch: java.lang.RuntimeException -> Lad
                r0.getName()     // Catch: java.lang.RuntimeException -> Lad
                android.media.MediaCodec r3 = r10.f14446a     // Catch: java.lang.RuntimeException -> Lad
                r5 = 0
                r3.queueInputBuffer(r4, r5, r6, r7, r9)     // Catch: java.lang.RuntimeException -> Lad
                goto Lbd
            Lad:
                r0 = move-exception
                java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r10 = r10.f14449d
            Lb0:
                boolean r1 = r10.compareAndSet(r2, r0)
                if (r1 == 0) goto Lb7
                goto Lbd
            Lb7:
                java.lang.Object r1 = r10.get()
                if (r1 == 0) goto Lb0
            Lbd:
                r2 = r11
            Lbe:
                if (r2 == 0) goto Lcc
                java.util.ArrayDeque<O3.f$b> r10 = O3.f.f14444g
                monitor-enter(r10)
                r10.add(r2)     // Catch: java.lang.Throwable -> Lc8
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lc8
                goto Lcc
            Lc8:
                r0 = move-exception
                r11 = r0
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lc8
                throw r11
            Lcc:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.media.MediaCodec.CryptoInfo f14455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f14456d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14457e;

        public b() {
                r1 = this;
                r1.<init>()
                android.media.MediaCodec$CryptoInfo r0 = new android.media.MediaCodec$CryptoInfo
                r0.<init>()
                r1.f14455c = r0
                return
        }
    }

    static {
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            O3.f.f14444g = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            O3.f.f14445h = r0
            return
    }

    public f(android.media.MediaCodec r2, android.os.HandlerThread r3) {
            r1 = this;
            C3.n r0 = new C3.n
            r0.<init>()
            r1.<init>()
            r1.f14446a = r2
            r1.f14447b = r3
            r1.f14450e = r0
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r2.<init>()
            r1.f14449d = r2
            return
    }

    public static O3.f.b e() {
            java.util.ArrayDeque<O3.f$b> r0 = O3.f.f14444g
            monitor-enter(r0)
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L12
            O3.f$b r1 = new O3.f$b     // Catch: java.lang.Throwable -> L10
            r1.<init>()     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r1
        L10:
            r1 = move-exception
            goto L1a
        L12:
            java.lang.Object r1 = r0.removeFirst()     // Catch: java.lang.Throwable -> L10
            O3.f$b r1 = (O3.f.b) r1     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r1
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
    }

    @Override // O3.p
    public final void a(int r4, H3.c r5, long r6, int r8) {
            r3 = this;
            r3.d()
            O3.f$b r0 = e()
            r0.f14453a = r4
            r4 = 0
            r0.f14454b = r4
            r0.f14456d = r6
            r0.f14457e = r8
            int r6 = r5.f6059f
            android.media.MediaCodec$CryptoInfo r7 = r0.f14455c
            r7.numSubSamples = r6
            int[] r6 = r5.f6057d
            int[] r8 = r7.numBytesOfClearData
            if (r6 != 0) goto L1d
            goto L2e
        L1d:
            if (r8 == 0) goto L29
            int r1 = r8.length
            int r2 = r6.length
            if (r1 >= r2) goto L24
            goto L29
        L24:
            int r1 = r6.length
            java.lang.System.arraycopy(r6, r4, r8, r4, r1)
            goto L2e
        L29:
            int r8 = r6.length
            int[] r8 = java.util.Arrays.copyOf(r6, r8)
        L2e:
            r7.numBytesOfClearData = r8
            int[] r6 = r5.f6058e
            int[] r8 = r7.numBytesOfEncryptedData
            if (r6 != 0) goto L37
            goto L48
        L37:
            if (r8 == 0) goto L43
            int r1 = r8.length
            int r2 = r6.length
            if (r1 >= r2) goto L3e
            goto L43
        L3e:
            int r1 = r6.length
            java.lang.System.arraycopy(r6, r4, r8, r4, r1)
            goto L48
        L43:
            int r8 = r6.length
            int[] r8 = java.util.Arrays.copyOf(r6, r8)
        L48:
            r7.numBytesOfEncryptedData = r8
            byte[] r6 = r5.f6055b
            byte[] r8 = r7.key
            if (r6 != 0) goto L51
            goto L62
        L51:
            if (r8 == 0) goto L5d
            int r1 = r8.length
            int r2 = r6.length
            if (r1 >= r2) goto L58
            goto L5d
        L58:
            int r1 = r6.length
            java.lang.System.arraycopy(r6, r4, r8, r4, r1)
            goto L62
        L5d:
            int r8 = r6.length
            byte[] r8 = java.util.Arrays.copyOf(r6, r8)
        L62:
            r8.getClass()
            r7.key = r8
            byte[] r6 = r5.f6054a
            byte[] r8 = r7.iv
            if (r6 != 0) goto L6e
            goto L7f
        L6e:
            if (r8 == 0) goto L7a
            int r1 = r8.length
            int r2 = r6.length
            if (r1 >= r2) goto L75
            goto L7a
        L75:
            int r1 = r6.length
            java.lang.System.arraycopy(r6, r4, r8, r4, r1)
            goto L7f
        L7a:
            int r4 = r6.length
            byte[] r8 = java.util.Arrays.copyOf(r6, r4)
        L7f:
            r8.getClass()
            r7.iv = r8
            int r4 = r5.f6056c
            r7.mode = r4
            android.media.MediaCodec$CryptoInfo$Pattern r4 = new android.media.MediaCodec$CryptoInfo$Pattern
            int r6 = r5.f6060g
            int r5 = r5.f6061h
            r4.<init>(r6, r5)
            r7.setPattern(r4)
            O3.f$a r3 = r3.f14448c
            int r4 = C3.d0.f1720a
            r4 = 2
            android.os.Message r3 = r3.obtainMessage(r4, r0)
            r3.sendToTarget()
            return
    }

    @Override // O3.p
    public final void b(android.os.Bundle r2) {
            r1 = this;
            r1.d()
            O3.f$a r1 = r1.f14448c
            int r0 = C3.d0.f1720a
            r0 = 4
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // O3.p
    public final void c(int r2, int r3, long r4, int r6) {
            r1 = this;
            r1.d()
            O3.f$b r0 = e()
            r0.f14453a = r2
            r0.f14454b = r3
            r0.f14456d = r4
            r0.f14457e = r6
            O3.f$a r1 = r1.f14448c
            int r2 = C3.d0.f1720a
            r2 = 1
            android.os.Message r1 = r1.obtainMessage(r2, r0)
            r1.sendToTarget()
            return
    }

    @Override // O3.p
    public final void d() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r1 = r1.f14449d
            r0 = 0
            java.lang.Object r1 = r1.getAndSet(r0)
            java.lang.RuntimeException r1 = (java.lang.RuntimeException) r1
            if (r1 != 0) goto Lc
            return
        Lc:
            throw r1
    }

    @Override // O3.p
    public final void flush() {
            r2 = this;
            boolean r0 = r2.f14451f
            if (r0 == 0) goto L36
            O3.f$a r0 = r2.f14448c     // Catch: java.lang.InterruptedException -> L28
            r0.getClass()     // Catch: java.lang.InterruptedException -> L28
            r1 = 0
            r0.removeCallbacksAndMessages(r1)     // Catch: java.lang.InterruptedException -> L28
            C3.n r0 = r2.f14450e     // Catch: java.lang.InterruptedException -> L28
            monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L28
            r1 = 0
            r0.f1790b = r1     // Catch: java.lang.Throwable -> L25
            monitor-exit(r0)     // Catch: java.lang.InterruptedException -> L28
            O3.f$a r2 = r2.f14448c     // Catch: java.lang.InterruptedException -> L28
            r2.getClass()     // Catch: java.lang.InterruptedException -> L28
            r1 = 3
            android.os.Message r2 = r2.obtainMessage(r1)     // Catch: java.lang.InterruptedException -> L28
            r2.sendToTarget()     // Catch: java.lang.InterruptedException -> L28
            r0.a()     // Catch: java.lang.InterruptedException -> L28
            return
        L25:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L25
            throw r2     // Catch: java.lang.InterruptedException -> L28
        L28:
            r2 = move-exception
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r2)
            throw r0
        L36:
            return
    }

    @Override // O3.p
    public final void shutdown() {
            r1 = this;
            boolean r0 = r1.f14451f
            if (r0 == 0) goto Lc
            r1.flush()
            android.os.HandlerThread r0 = r1.f14447b
            r0.quit()
        Lc:
            r0 = 0
            r1.f14451f = r0
            return
    }

    @Override // O3.p
    public final void start() {
            r2 = this;
            boolean r0 = r2.f14451f
            if (r0 != 0) goto L17
            android.os.HandlerThread r0 = r2.f14447b
            r0.start()
            O3.f$a r1 = new O3.f$a
            android.os.Looper r0 = r0.getLooper()
            r1.<init>(r2, r0)
            r2.f14448c = r1
            r0 = 1
            r2.f14451f = r0
        L17:
            return
    }
}

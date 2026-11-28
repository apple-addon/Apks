package p408tj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c implements p408tj.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f76298d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final tj.c.a f76299e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p408tj.k f76300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tj.c.d.a f76301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f76302c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p408tj.c {
        @Override // p408tj.c
        public final tj.c.m g(java.lang.Object r1, java.lang.String r2) {
                r0 = this;
                tj.c$m r0 = new tj.c$m
                r1 = 1
                r2 = 0
                r0.<init>(r2, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> extends p408tj.c.C0831c<K, V> implements p408tj.a<K, V> {
        public static /* synthetic */ void a(int r8) {
                r0 = 3
                if (r8 == r0) goto L6
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto L8
            L6:
                java.lang.String r1 = "@NotNull method %s.%s must not return null"
            L8:
                r2 = 2
                if (r8 == r0) goto Ld
                r3 = r0
                goto Le
            Ld:
                r3 = r2
            Le:
                java.lang.Object[] r3 = new java.lang.Object[r3]
                java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction"
                r5 = 1
                r6 = 0
                if (r8 == r5) goto L27
                if (r8 == r2) goto L22
                if (r8 == r0) goto L1f
                java.lang.String r7 = "storageManager"
                r3[r6] = r7
                goto L2b
            L1f:
                r3[r6] = r4
                goto L2b
            L22:
                java.lang.String r7 = "computation"
                r3[r6] = r7
                goto L2b
            L27:
                java.lang.String r7 = "map"
                r3[r6] = r7
            L2b:
                java.lang.String r6 = "computeIfAbsent"
                if (r8 == r0) goto L32
                r3[r5] = r4
                goto L34
            L32:
                r3[r5] = r6
            L34:
                if (r8 == r2) goto L3d
                if (r8 == r0) goto L3f
                java.lang.String r4 = "<init>"
                r3[r2] = r4
                goto L3f
            L3d:
                r3[r2] = r6
            L3f:
                java.lang.String r1 = java.lang.String.format(r1, r3)
                if (r8 == r0) goto L4b
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                r8.<init>(r1)
                goto L50
            L4b:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                r8.<init>(r1)
            L50:
                throw r8
        }
    }

    /* JADX INFO: renamed from: tj.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0831c<K, V> extends tj.c.j<tj.c.e<K, V>, V> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final tj.c.d.a f76303a = null;

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements tj.c.d {
        }

        static {
                tj.c$d$a r0 = new tj.c$d$a
                r0.<init>()
                tj.c.d.f76303a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p087dj.c f76304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p308oi.a<? extends V> f76305b;

        public e(p087dj.c r1, p308oi.a r2) {
                r0 = this;
                r0.<init>()
                r0.f76304a = r1
                r0.f76305b = r2
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L1b
            L3:
                if (r3 == 0) goto L1d
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<tj.c$e> r1 = tj.c.e.class
                if (r1 == r0) goto Le
                goto L1d
            Le:
                tj.c$e r3 = (tj.c.e) r3
                dj.c r2 = r2.f76304a
                dj.c r3 = r3.f76304a
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L1b
                goto L1d
            L1b:
                r2 = 1
                return r2
            L1d:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r0 = this;
                dj.c r0 = r0.f76304a
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f<T> implements p408tj.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p408tj.c f76306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p308oi.a<? extends T> f76307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile java.lang.Object f76308c;

        public f(p408tj.c r2, p308oi.a<? extends T> r3) {
                r1 = this;
                if (r2 == 0) goto Le
                r1.<init>()
                tj.c$l r0 = tj.c.l.NOT_COMPUTED
                r1.f76308c = r0
                r1.f76306a = r2
                r1.f76307b = r3
                return
            Le:
                r1 = 0
                a(r1)
                r1 = 0
                throw r1
        }

        public static /* synthetic */ void a(int r8) {
                r0 = 3
                r1 = 2
                if (r8 == r1) goto L9
                if (r8 == r0) goto L9
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto Lb
            L9:
                java.lang.String r2 = "@NotNull method %s.%s must not return null"
            Lb:
                if (r8 == r1) goto L11
                if (r8 == r0) goto L11
                r3 = r0
                goto L12
            L11:
                r3 = r1
            L12:
                java.lang.Object[] r3 = new java.lang.Object[r3]
                java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue"
                r5 = 0
                r6 = 1
                if (r8 == r6) goto L26
                if (r8 == r1) goto L23
                if (r8 == r0) goto L23
                java.lang.String r7 = "storageManager"
                r3[r5] = r7
                goto L2a
            L23:
                r3[r5] = r4
                goto L2a
            L26:
                java.lang.String r7 = "computable"
                r3[r5] = r7
            L2a:
                if (r8 == r1) goto L36
                if (r8 == r0) goto L31
                r3[r6] = r4
                goto L3a
            L31:
                java.lang.String r4 = "renderDebugInformation"
                r3[r6] = r4
                goto L3a
            L36:
                java.lang.String r4 = "recursionDetected"
                r3[r6] = r4
            L3a:
                if (r8 == r1) goto L42
                if (r8 == r0) goto L42
                java.lang.String r4 = "<init>"
                r3[r1] = r4
            L42:
                java.lang.String r2 = java.lang.String.format(r2, r3)
                if (r8 == r1) goto L50
                if (r8 == r0) goto L50
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                r8.<init>(r2)
                goto L55
            L50:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                r8.<init>(r2)
            L55:
                throw r8
        }

        public void b(T r1) {
                r0 = this;
                return
        }

        public tj.c.m<T> c(boolean r2) {
                r1 = this;
                tj.c r1 = r1.f76306a
                java.lang.String r2 = "in a lazy value"
                r0 = 0
                tj.c$m r1 = r1.g(r0, r2)
                if (r1 == 0) goto Lc
                return r1
            Lc:
                r1 = 2
                a(r1)
                throw r0
        }

        @Override // p308oi.a
        public T invoke() {
                r4 = this;
                java.lang.Object r0 = r4.f76308c
                boolean r1 = r0 instanceof tj.c.l
                if (r1 != 0) goto La
                Dj.f.a(r0)
                return r0
            La:
                tj.c r0 = r4.f76306a
                tj.k r0 = r0.f76300a
                r0.lock()
                java.lang.Object r0 = r4.f76308c     // Catch: java.lang.Throwable -> L22
                boolean r1 = r0 instanceof tj.c.l     // Catch: java.lang.Throwable -> L22
                if (r1 != 0) goto L24
                Dj.f.a(r0)     // Catch: java.lang.Throwable -> L22
            L1a:
                tj.c r4 = r4.f76306a
                tj.k r4 = r4.f76300a
                r4.unlock()
                return r0
            L22:
                r0 = move-exception
                goto L79
            L24:
                tj.c$l r1 = tj.c.l.COMPUTING     // Catch: java.lang.Throwable -> L22
                if (r0 != r1) goto L38
                tj.c$l r2 = tj.c.l.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L22
                r4.f76308c = r2     // Catch: java.lang.Throwable -> L22
                r2 = 1
                tj.c$m r2 = r4.c(r2)     // Catch: java.lang.Throwable -> L22
                boolean r3 = r2.f76314b     // Catch: java.lang.Throwable -> L22
                if (r3 != 0) goto L38
                T r0 = r2.f76313a     // Catch: java.lang.Throwable -> L22
                goto L1a
            L38:
                tj.c$l r2 = tj.c.l.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L22
                if (r0 != r2) goto L48
                r0 = 0
                tj.c$m r0 = r4.c(r0)     // Catch: java.lang.Throwable -> L22
                boolean r2 = r0.f76314b     // Catch: java.lang.Throwable -> L22
                if (r2 != 0) goto L48
                T r0 = r0.f76313a     // Catch: java.lang.Throwable -> L22
                goto L1a
            L48:
                r4.f76308c = r1     // Catch: java.lang.Throwable -> L22
                oi.a<? extends T> r0 = r4.f76307b     // Catch: java.lang.Throwable -> L56
                java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L56
                r4.b(r0)     // Catch: java.lang.Throwable -> L56
                r4.f76308c = r0     // Catch: java.lang.Throwable -> L56
                goto L1a
            L56:
                r0 = move-exception
                boolean r1 = N5.b0.h(r0)     // Catch: java.lang.Throwable -> L22
                if (r1 != 0) goto L72
                java.lang.Object r1 = r4.f76308c     // Catch: java.lang.Throwable -> L22
                tj.c$l r2 = tj.c.l.COMPUTING     // Catch: java.lang.Throwable -> L22
                if (r1 != r2) goto L6a
                Dj.f$b r1 = new Dj.f$b     // Catch: java.lang.Throwable -> L22
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L22
                r4.f76308c = r1     // Catch: java.lang.Throwable -> L22
            L6a:
                tj.c r1 = r4.f76306a     // Catch: java.lang.Throwable -> L22
                tj.c$d$a r1 = r1.f76301b     // Catch: java.lang.Throwable -> L22
                r1.getClass()     // Catch: java.lang.Throwable -> L22
                throw r0     // Catch: java.lang.Throwable -> L22
            L72:
                tj.c$l r1 = tj.c.l.NOT_COMPUTED     // Catch: java.lang.Throwable -> L22
                r4.f76308c = r1     // Catch: java.lang.Throwable -> L22
                java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0     // Catch: java.lang.Throwable -> L22
                throw r0     // Catch: java.lang.Throwable -> L22
            L79:
                tj.c r4 = r4.f76306a
                tj.k r4 = r4.f76300a
                r4.unlock()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g<T> extends tj.c.f<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile Rc.C1882b f76309d;

        @Override // tj.c.f
        public final void b(T r3) {
                r2 = this;
                Rc.b r0 = new Rc.b
                r0.<init>(r3)
                r2.f76309d = r0
                r0 = 0
                r1 = r2
                tj.e r1 = (p408tj.e) r1     // Catch: java.lang.Throwable -> L1a
                if (r3 == 0) goto L15
                Vi.y r1 = r1.f76315e     // Catch: java.lang.Throwable -> L1a
                r1.invoke(r3)     // Catch: java.lang.Throwable -> L1a
                r2.f76309d = r0
                return
            L15:
                r3 = 2
                p408tj.e.a(r3)     // Catch: java.lang.Throwable -> L1a
                throw r0     // Catch: java.lang.Throwable -> L1a
            L1a:
                r3 = move-exception
                r2.f76309d = r0
                throw r3
        }

        @Override // tj.c.f, p308oi.a
        public T invoke() {
                r3 = this;
                Rc.b r0 = r3.f76309d
                if (r0 == 0) goto L23
                java.lang.Object r1 = r0.f17102b
                java.lang.Thread r1 = (java.lang.Thread) r1
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                if (r1 != r2) goto L23
                java.lang.Object r3 = r0.f17102b
                java.lang.Thread r3 = (java.lang.Thread) r3
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                if (r3 != r1) goto L1b
                java.lang.Object r3 = r0.f17101a
                return r3
            L1b:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "No value in this thread (hasValue should be checked before)"
                r3.<init>(r0)
                throw r3
            L23:
                java.lang.Object r3 = super.invoke()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h<T> extends tj.c.f<T> implements p408tj.i<T> {
        public h(p408tj.c r1, p308oi.a<? extends T> r2) {
                r0 = this;
                if (r1 == 0) goto L6
                r0.<init>(r1, r2)
                return
            L6:
                r0 = 0
                a(r0)
                r0 = 0
                throw r0
        }

        public static /* synthetic */ void a(int r7) {
                r0 = 2
                if (r7 == r0) goto L6
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto L8
            L6:
                java.lang.String r1 = "@NotNull method %s.%s must not return null"
            L8:
                if (r7 == r0) goto Lc
                r2 = 3
                goto Ld
            Lc:
                r2 = r0
            Ld:
                java.lang.Object[] r2 = new java.lang.Object[r2]
                java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue"
                r4 = 0
                r5 = 1
                if (r7 == r5) goto L1f
                if (r7 == r0) goto L1c
                java.lang.String r6 = "storageManager"
                r2[r4] = r6
                goto L23
            L1c:
                r2[r4] = r3
                goto L23
            L1f:
                java.lang.String r6 = "computable"
                r2[r4] = r6
            L23:
                if (r7 == r0) goto L28
                r2[r5] = r3
                goto L2c
            L28:
                java.lang.String r3 = "invoke"
                r2[r5] = r3
            L2c:
                if (r7 == r0) goto L32
                java.lang.String r3 = "<init>"
                r2[r0] = r3
            L32:
                java.lang.String r1 = java.lang.String.format(r1, r2)
                if (r7 == r0) goto L3e
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                r7.<init>(r1)
                goto L43
            L3e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                r7.<init>(r1)
            L43:
                throw r7
        }

        @Override // tj.c.f, p308oi.a
        public final T invoke() {
                r0 = this;
                java.lang.Object r0 = super.invoke()
                if (r0 == 0) goto L7
                return r0
            L7:
                r0 = 2
                a(r0)
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class i<T> extends tj.c.g<T> implements p408tj.i<T> {
        public static /* synthetic */ void a(int r7) {
                r0 = 2
                if (r7 == r0) goto L6
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto L8
            L6:
                java.lang.String r1 = "@NotNull method %s.%s must not return null"
            L8:
                if (r7 == r0) goto Lc
                r2 = 3
                goto Ld
            Lc:
                r2 = r0
            Ld:
                java.lang.Object[] r2 = new java.lang.Object[r2]
                java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute"
                r4 = 0
                r5 = 1
                if (r7 == r5) goto L1f
                if (r7 == r0) goto L1c
                java.lang.String r6 = "storageManager"
                r2[r4] = r6
                goto L23
            L1c:
                r2[r4] = r3
                goto L23
            L1f:
                java.lang.String r6 = "computable"
                r2[r4] = r6
            L23:
                if (r7 == r0) goto L28
                r2[r5] = r3
                goto L2c
            L28:
                java.lang.String r3 = "invoke"
                r2[r5] = r3
            L2c:
                if (r7 == r0) goto L32
                java.lang.String r3 = "<init>"
                r2[r0] = r3
            L32:
                java.lang.String r1 = java.lang.String.format(r1, r2)
                if (r7 == r0) goto L3e
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                r7.<init>(r1)
                goto L43
            L3e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                r7.<init>(r1)
            L43:
                throw r7
        }

        @Override // tj.c.g, tj.c.f, p308oi.a
        public final T invoke() {
                r0 = this;
                java.lang.Object r0 = super.invoke()
                if (r0 == 0) goto L7
                return r0
            L7:
                r0 = 2
                a(r0)
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j<K, V> implements p408tj.h<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p408tj.c f76310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.ConcurrentHashMap f76311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.l<? super K, ? extends V> f76312c;

        public j(p408tj.c r1, java.util.concurrent.ConcurrentHashMap r2, p308oi.l r3) {
                r0 = this;
                if (r1 == 0) goto Lc
                r0.<init>()
                r0.f76310a = r1
                r0.f76311b = r2
                r0.f76312c = r3
                return
            Lc:
                r0 = 0
                a(r0)
                r0 = 0
                throw r0
        }

        public static /* synthetic */ void a(int r9) {
                r0 = 4
                r1 = 3
                if (r9 == r1) goto L9
                if (r9 == r0) goto L9
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto Lb
            L9:
                java.lang.String r2 = "@NotNull method %s.%s must not return null"
            Lb:
                r3 = 2
                if (r9 == r1) goto L12
                if (r9 == r0) goto L12
                r4 = r1
                goto L13
            L12:
                r4 = r3
            L13:
                java.lang.Object[] r4 = new java.lang.Object[r4]
                java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction"
                r6 = 0
                r7 = 1
                if (r9 == r7) goto L2e
                if (r9 == r3) goto L29
                if (r9 == r1) goto L26
                if (r9 == r0) goto L26
                java.lang.String r8 = "storageManager"
                r4[r6] = r8
                goto L32
            L26:
                r4[r6] = r5
                goto L32
            L29:
                java.lang.String r8 = "compute"
                r4[r6] = r8
                goto L32
            L2e:
                java.lang.String r8 = "map"
                r4[r6] = r8
            L32:
                if (r9 == r1) goto L3e
                if (r9 == r0) goto L39
                r4[r7] = r5
                goto L42
            L39:
                java.lang.String r5 = "raceCondition"
                r4[r7] = r5
                goto L42
            L3e:
                java.lang.String r5 = "recursionDetected"
                r4[r7] = r5
            L42:
                if (r9 == r1) goto L4a
                if (r9 == r0) goto L4a
                java.lang.String r5 = "<init>"
                r4[r3] = r5
            L4a:
                java.lang.String r2 = java.lang.String.format(r2, r4)
                if (r9 == r1) goto L58
                if (r9 == r0) goto L58
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                r9.<init>(r2)
                goto L5d
            L58:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>(r2)
            L5d:
                throw r9
        }

        public final java.lang.AssertionError b(K r4, java.lang.Object r5) {
                r3 = this;
                java.lang.AssertionError r0 = new java.lang.AssertionError
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Inconsistent key detected. "
                r1.<init>(r2)
                tj.c$l r2 = tj.c.l.COMPUTING
                r1.append(r2)
                java.lang.String r2 = " is expected, was: "
                r1.append(r2)
                r1.append(r5)
                java.lang.String r5 = ", most probably race condition detected on input "
                r1.append(r5)
                r1.append(r4)
                java.lang.String r4 = " under "
                r1.append(r4)
                tj.c r3 = r3.f76310a
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3)
                p408tj.c.h(r0)
                return r0
        }

        public final java.lang.AssertionError c(K r4, java.lang.Object r5) {
                r3 = this;
                java.lang.AssertionError r0 = new java.lang.AssertionError
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Race condition detected on input "
                r1.<init>(r2)
                r1.append(r4)
                java.lang.String r4 = ". Old value is "
                r1.append(r4)
                r1.append(r5)
                java.lang.String r4 = " under "
                r1.append(r4)
                tj.c r3 = r3.f76310a
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3)
                p408tj.c.h(r0)
                return r0
        }

        public final java.lang.AssertionError d(K r4, java.lang.Throwable r5) {
                r3 = this;
                java.lang.AssertionError r0 = new java.lang.AssertionError
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Unable to remove "
                r1.<init>(r2)
                r1.append(r4)
                java.lang.String r4 = " under "
                r1.append(r4)
                tj.c r3 = r3.f76310a
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3, r5)
                p408tj.c.h(r0)
                return r0
        }

        @Override // p308oi.l
        public V invoke(K r12) {
                r11 = this;
                java.util.concurrent.ConcurrentHashMap r0 = r11.f76311b
                java.lang.Object r1 = r0.get(r12)
                Dj.f$a r2 = Dj.f.f2990a
                r3 = 0
                if (r1 == 0) goto L16
                tj.c$l r4 = tj.c.l.COMPUTING
                if (r1 == r4) goto L16
                Dj.f.a(r1)
                if (r1 != r2) goto L15
                return r3
            L15:
                return r1
            L16:
                tj.c r1 = r11.f76310a
                tj.k r4 = r1.f76300a
                tj.k r5 = r1.f76300a
                r4.lock()
                java.lang.Object r4 = r0.get(r12)     // Catch: java.lang.Throwable -> L40
                tj.c$l r6 = tj.c.l.COMPUTING     // Catch: java.lang.Throwable -> L40
                r7 = 3
                java.lang.String r8 = ""
                if (r4 != r6) goto L43
                tj.c$l r4 = tj.c.l.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L40
                tj.c$m r9 = r1.g(r12, r8)     // Catch: java.lang.Throwable -> L40
                if (r9 == 0) goto L3c
                boolean r10 = r9.f76314b     // Catch: java.lang.Throwable -> L40
                if (r10 != 0) goto L43
                T r11 = r9.f76313a     // Catch: java.lang.Throwable -> L40
                r5.unlock()
                return r11
            L3c:
                a(r7)     // Catch: java.lang.Throwable -> L40
                throw r3     // Catch: java.lang.Throwable -> L40
            L40:
                r11 = move-exception
                goto Lc8
            L43:
                tj.c$l r9 = tj.c.l.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L40
                if (r4 != r9) goto L5b
                tj.c$m r8 = r1.g(r12, r8)     // Catch: java.lang.Throwable -> L40
                if (r8 == 0) goto L57
                boolean r7 = r8.f76314b     // Catch: java.lang.Throwable -> L40
                if (r7 != 0) goto L5b
                T r11 = r8.f76313a     // Catch: java.lang.Throwable -> L40
                r5.unlock()
                return r11
            L57:
                a(r7)     // Catch: java.lang.Throwable -> L40
                throw r3     // Catch: java.lang.Throwable -> L40
            L5b:
                if (r4 == 0) goto L68
                Dj.f.a(r4)     // Catch: java.lang.Throwable -> L40
                if (r4 != r2) goto L63
                goto L64
            L63:
                r3 = r4
            L64:
                r5.unlock()
                return r3
            L68:
                r0.put(r12, r6)     // Catch: java.lang.Throwable -> L84
                oi.l<? super K, ? extends V> r4 = r11.f76312c     // Catch: java.lang.Throwable -> L84
                java.lang.Object r4 = r4.invoke(r12)     // Catch: java.lang.Throwable -> L84
                if (r4 != 0) goto L74
                goto L75
            L74:
                r2 = r4
            L75:
                java.lang.Object r2 = r0.put(r12, r2)     // Catch: java.lang.Throwable -> L84
                if (r2 != r6) goto L7f
                r5.unlock()
                return r4
            L7f:
                java.lang.AssertionError r3 = r11.c(r12, r2)     // Catch: java.lang.Throwable -> L84
                throw r3     // Catch: java.lang.Throwable -> L84
            L84:
                r2 = move-exception
                boolean r4 = N5.b0.h(r2)     // Catch: java.lang.Throwable -> L40
                if (r4 == 0) goto La1
                java.lang.Object r0 = r0.remove(r12)     // Catch: java.lang.Throwable -> L9b
                tj.c$l r1 = tj.c.l.COMPUTING     // Catch: java.lang.Throwable -> L40
                if (r0 == r1) goto L98
                java.lang.AssertionError r11 = r11.b(r12, r0)     // Catch: java.lang.Throwable -> L40
                throw r11     // Catch: java.lang.Throwable -> L40
            L98:
                java.lang.RuntimeException r2 = (java.lang.RuntimeException) r2     // Catch: java.lang.Throwable -> L40
                throw r2     // Catch: java.lang.Throwable -> L40
            L9b:
                r0 = move-exception
                java.lang.AssertionError r11 = r11.d(r12, r0)     // Catch: java.lang.Throwable -> L40
                throw r11     // Catch: java.lang.Throwable -> L40
            La1:
                tj.c$d$a r1 = r1.f76301b
                if (r2 == r3) goto Lbb
                Dj.f$b r3 = new Dj.f$b     // Catch: java.lang.Throwable -> L40
                r3.<init>(r2)     // Catch: java.lang.Throwable -> L40
                java.lang.Object r0 = r0.put(r12, r3)     // Catch: java.lang.Throwable -> L40
                tj.c$l r3 = tj.c.l.COMPUTING     // Catch: java.lang.Throwable -> L40
                if (r0 == r3) goto Lb7
                java.lang.AssertionError r11 = r11.c(r12, r0)     // Catch: java.lang.Throwable -> L40
                throw r11     // Catch: java.lang.Throwable -> L40
            Lb7:
                r1.getClass()     // Catch: java.lang.Throwable -> L40
                throw r2     // Catch: java.lang.Throwable -> L40
            Lbb:
                r0.remove(r12)     // Catch: java.lang.Throwable -> Lc2
                r1.getClass()     // Catch: java.lang.Throwable -> L40
                throw r2     // Catch: java.lang.Throwable -> L40
            Lc2:
                r0 = move-exception
                java.lang.AssertionError r11 = r11.d(r12, r0)     // Catch: java.lang.Throwable -> L40
                throw r11     // Catch: java.lang.Throwable -> L40
            Lc8:
                r5.unlock()
                throw r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k<K, V> extends tj.c.j<K, V> implements p408tj.g<K, V> {
        @Override // tj.c.j, p308oi.l
        public final V invoke(K r2) {
                r1 = this;
                java.lang.Object r1 = super.invoke(r2)
                if (r1 == 0) goto L7
                return r1
            L7:
                r1 = 2
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r2 = 0
                java.lang.String r0 = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull"
                r1[r2] = r0
                java.lang.String r2 = "invoke"
                r0 = 1
                r1[r0] = r2
                java.lang.String r2 = "@NotNull method %s.%s must not return null"
                java.lang.String r1 = java.lang.String.format(r2, r1)
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                r2.<init>(r1)
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum l extends java.lang.Enum<tj.c.l> {
        private static final /* synthetic */ tj.c.l[] $VALUES = null;
        public static final tj.c.l COMPUTING = null;
        public static final tj.c.l NOT_COMPUTED = null;
        public static final tj.c.l RECURSION_WAS_DETECTED = null;

        static {
                tj.c$l r0 = new tj.c$l
                java.lang.String r1 = "NOT_COMPUTED"
                r2 = 0
                r0.<init>(r1, r2)
                tj.c.l.NOT_COMPUTED = r0
                tj.c$l r1 = new tj.c$l
                java.lang.String r2 = "COMPUTING"
                r3 = 1
                r1.<init>(r2, r3)
                tj.c.l.COMPUTING = r1
                tj.c$l r2 = new tj.c$l
                java.lang.String r3 = "RECURSION_WAS_DETECTED"
                r4 = 2
                r2.<init>(r3, r4)
                tj.c.l.RECURSION_WAS_DETECTED = r2
                tj.c$l[] r0 = new tj.c.l[]{r0, r1, r2}
                tj.c.l.$VALUES = r0
                return
        }

        public l() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static tj.c.l valueOf(java.lang.String r1) {
                java.lang.Class<tj.c$l> r0 = tj.c.l.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                tj.c$l r1 = (tj.c.l) r1
                return r1
        }

        public static tj.c.l[] values() {
                tj.c$l[] r0 = tj.c.l.$VALUES
                java.lang.Object r0 = r0.clone()
                tj.c$l[] r0 = (tj.c.l[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f76313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f76314b;

        public m(T r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f76313a = r1
                r0.f76314b = r2
                return
        }

        public final java.lang.String toString() {
                r1 = this;
                boolean r0 = r1.f76314b
                if (r0 == 0) goto L7
                java.lang.String r1 = "FALL_THROUGH"
                return r1
            L7:
                T r1 = r1.f76313a
                java.lang.String r1 = java.lang.String.valueOf(r1)
                return r1
        }
    }

    static {
            java.lang.Class<tj.c> r0 = p408tj.c.class
            java.lang.String r0 = r0.getCanonicalName()
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "."
            r2 = 6
            r3 = 0
            int r1 = Gj.A.S(r0, r1, r3, r2)
            r2 = -1
            if (r1 != r2) goto L19
            java.lang.String r0 = ""
            goto L22
        L19:
            java.lang.String r0 = r0.substring(r3, r1)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.l.f(r0, r1)
        L22:
            p408tj.c.f76298d = r0
            tj.c$a r0 = new tj.c$a
            tj.b r1 = p408tj.b.f76297a
            java.lang.String r2 = "NO_LOCKS"
            r0.<init>(r2, r1)
            p408tj.c.f76299e = r0
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public c(java.lang.String r3) {
            r2 = this;
            Id.j r0 = new Id.j
            r1 = 0
            r0.<init>(r1)
            r2.<init>(r3, r0)
            return
    }

    public c(java.lang.String r2, p408tj.k r3) {
            r1 = this;
            tj.c$d$a r0 = tj.c.d.f76303a
            r1.<init>()
            r1.f76300a = r3
            r1.f76301b = r0
            r1.f76302c = r2
            return
    }

    public static void h(java.lang.AssertionError r5) {
            java.lang.StackTraceElement[] r0 = r5.getStackTrace()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L1a
            r3 = r0[r2]
            java.lang.String r3 = r3.getClassName()
            java.lang.String r4 = p408tj.c.f76298d
            boolean r3 = r3.startsWith(r4)
            if (r3 != 0) goto L17
            goto L1b
        L17:
            int r2 = r2 + 1
            goto L6
        L1a:
            r2 = -1
        L1b:
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.List r0 = r0.subList(r2, r1)
            int r1 = r0.size()
            java.lang.StackTraceElement[] r1 = new java.lang.StackTraceElement[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            java.lang.StackTraceElement[] r0 = (java.lang.StackTraceElement[]) r0
            r5.setStackTrace(r0)
            return
    }

    @Override // p408tj.l
    public final p408tj.e a(Bi.q r2, Vi.C2627y r3) {
            r1 = this;
            tj.e r0 = new tj.e
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p408tj.l
    public final tj.c.f b(p308oi.a r2) {
            r1 = this;
            tj.c$f r0 = new tj.c$f
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p408tj.l
    public final tj.c.h c(p308oi.a r2) {
            r1 = this;
            tj.c$h r0 = new tj.c$h
            r0.<init>(r1, r2)
            return r0
    }

    public final tj.c.b d() {
            r5 = this;
            tj.c$b r0 = new tj.c$b
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r2 = 3
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 2
            r1.<init>(r2, r3, r4)
            tj.f r2 = new tj.f
            r2.<init>()
            r0.<init>(r5, r1, r2)
            return r0
    }

    public final tj.c.k e(p308oi.l r5) {
            r4 = this;
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r1 = 3
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 2
            r0.<init>(r1, r2, r3)
            tj.c$k r1 = new tj.c$k
            r1.<init>(r4, r0, r5)
            return r1
    }

    public final tj.c.j f(p308oi.l r5) {
            r4 = this;
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r1 = 3
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 2
            r0.<init>(r1, r2, r3)
            tj.c$j r1 = new tj.c$j
            r1.<init>(r4, r0, r5)
            return r1
    }

    public tj.c.m g(java.lang.Object r4, java.lang.String r5) {
            r3 = this;
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Recursion detected "
            r1.<init>(r2)
            r1.append(r5)
            if (r4 != 0) goto L11
            java.lang.String r4 = ""
            goto L17
        L11:
            java.lang.String r5 = "on input: "
            java.lang.String r4 = G4.A.b(r4, r5)
        L17:
            r1.append(r4)
            java.lang.String r4 = " under "
            r1.append(r4)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            h(r0)
            throw r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "@"
            r0.append(r1)
            int r1 = r2.hashCode()
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " ("
            r0.append(r1)
            java.lang.String r2 = r2.f76302c
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}

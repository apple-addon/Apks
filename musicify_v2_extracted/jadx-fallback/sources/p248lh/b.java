package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile p248lh.b f64481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p248lh.c f64482p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final java.util.HashMap f64483q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f64484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f64485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap f64486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final lh.b.a f64487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p248lh.e f64488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p248lh.a f64489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Re.RunnableC1913f1 f64490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p248lh.k f64491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f64492i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f64493j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f64494k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f64495m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f64496n;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.lang.ThreadLocal<lh.b.c> {
        @Override // java.lang.ThreadLocal
        public final lh.b.c initialValue() {
                r0 = this;
                lh.b$c r0 = new lh.b$c
                r0.<init>()
                return r0
        }
    }

    /* JADX INFO: renamed from: lh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0761b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64497a = null;

        static {
                lh.m[] r0 = p248lh.m.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                p248lh.b.C0761b.f64497a = r0
                lh.m r1 = p248lh.m.PostThread     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = p248lh.b.C0761b.f64497a     // Catch: java.lang.NoSuchFieldError -> L1d
                lh.m r1 = p248lh.m.MainThread     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = p248lh.b.C0761b.f64497a     // Catch: java.lang.NoSuchFieldError -> L28
                lh.m r1 = p248lh.m.BackgroundThread     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = p248lh.b.C0761b.f64497a     // Catch: java.lang.NoSuchFieldError -> L33
                lh.m r1 = p248lh.m.Async     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f64498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f64499b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f64500c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Object f64501d;

        public c() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f64498a = r0
                return
        }
    }

    static {
            lh.c r0 = new lh.c
            r0.<init>()
            java.util.concurrent.ExecutorService r1 = p248lh.c.f64502b
            r0.f64503a = r1
            p248lh.b.f64482p = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p248lh.b.f64483q = r0
            return
    }

    public b() {
            r2 = this;
            r2.<init>()
            lh.b$a r0 = new lh.b$a
            r0.<init>()
            r2.f64487d = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f64484a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f64485b = r0
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r2.f64486c = r0
            lh.e r0 = new lh.e
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r2, r1)
            r2.f64488e = r0
            lh.a r0 = new lh.a
            r0.<init>(r2)
            r2.f64489f = r0
            Re.f1 r0 = new Re.f1
            r0.<init>(r2)
            r2.f64490g = r0
            lh.k r0 = new lh.k
            lh.c r1 = p248lh.b.f64482p
            r1.getClass()
            r0.<init>()
            r2.f64491h = r0
            r0 = 1
            r2.f64493j = r0
            r2.f64494k = r0
            r2.l = r0
            r2.f64495m = r0
            r2.f64496n = r0
            java.util.concurrent.ExecutorService r0 = r1.f64503a
            r2.f64492i = r0
            return
    }

    public static void a(java.util.ArrayList r4, java.lang.Class[] r5) {
            int r0 = r5.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L19
            r2 = r5[r1]
            boolean r3 = r4.contains(r2)
            if (r3 != 0) goto L16
            r4.add(r2)
            java.lang.Class[] r2 = r2.getInterfaces()
            a(r4, r2)
        L16:
            int r1 = r1 + 1
            goto L2
        L19:
            return
    }

    public static p248lh.b b() {
            lh.b r0 = p248lh.b.f64481o
            if (r0 != 0) goto L19
            java.lang.Class<lh.b> r0 = p248lh.b.class
            monitor-enter(r0)
            lh.b r1 = p248lh.b.f64481o     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            lh.b r1 = new lh.b     // Catch: java.lang.Throwable -> L13
            r1.<init>()     // Catch: java.lang.Throwable -> L13
            p248lh.b.f64481o = r1     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r1 = move-exception
            goto L17
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            goto L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
        L19:
            lh.b r0 = p248lh.b.f64481o
            return r0
    }

    public final void c(p248lh.g r6) {
            r5 = this;
            java.lang.Object r0 = r6.f64510a
            lh.l r1 = r6.f64511b
            r2 = 0
            r6.f64510a = r2
            r6.f64511b = r2
            r6.f64512c = r2
            java.util.ArrayList r2 = p248lh.g.f64509d
            monitor-enter(r2)
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L22
            r4 = 10000(0x2710, float:1.4013E-41)
            if (r3 >= r4) goto L19
            r2.add(r6)     // Catch: java.lang.Throwable -> L22
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            boolean r6 = r1.f64526d
            if (r6 == 0) goto L21
            r5.d(r1, r0)
        L21:
            return
        L22:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            throw r5
    }

    public final void d(p248lh.l r4, java.lang.Object r5) {
            r3 = this;
            lh.j r0 = r4.f64524b     // Catch: java.lang.reflect.InvocationTargetException -> Le java.lang.IllegalAccessException -> L10
            java.lang.reflect.Method r0 = r0.f64517a     // Catch: java.lang.reflect.InvocationTargetException -> Le java.lang.IllegalAccessException -> L10
            java.lang.Object r1 = r4.f64523a     // Catch: java.lang.reflect.InvocationTargetException -> Le java.lang.IllegalAccessException -> L10
            java.lang.Object[] r2 = new java.lang.Object[]{r5}     // Catch: java.lang.reflect.InvocationTargetException -> Le java.lang.IllegalAccessException -> L10
            r0.invoke(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> Le java.lang.IllegalAccessException -> L10
            return
        Le:
            r0 = move-exception
            goto L19
        L10:
            r3 = move-exception
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Unexpected exception"
            r4.<init>(r5, r3)
            throw r4
        L19:
            java.lang.Throwable r0 = r0.getCause()
            boolean r1 = r5 instanceof p248lh.i
            boolean r2 = r3.f64493j
            if (r1 == 0) goto L3b
            if (r2 == 0) goto L5b
            java.lang.Object r3 = r4.f64523a
            java.lang.Class r3 = r3.getClass()
            r3.toString()
            lh.i r5 = (p248lh.i) r5
            java.lang.Object r3 = r5.f64515a
            java.util.Objects.toString(r3)
            java.lang.Object r3 = r5.f64516b
            java.util.Objects.toString(r3)
            goto L5b
        L3b:
            if (r2 == 0) goto L4d
            java.lang.Class r1 = r5.getClass()
            r1.toString()
            java.lang.Object r1 = r4.f64523a
            java.lang.Class r1 = r1.getClass()
            r1.toString()
        L4d:
            boolean r1 = r3.l
            if (r1 == 0) goto L5b
            lh.i r1 = new lh.i
            java.lang.Object r4 = r4.f64523a
            r1.<init>(r0, r5, r4)
            r3.f(r1)
        L5b:
            return
    }

    public final synchronized boolean e(java.lang.Object r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.HashMap r0 = r1.f64485b     // Catch: java.lang.Throwable -> L9
            boolean r2 = r0.containsKey(r2)     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return r2
        L9:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    public final void f(java.lang.Object r6) {
            r5 = this;
            lh.b$a r0 = r5.f64487d
            java.lang.Object r0 = r0.get()
            lh.b$c r0 = (lh.b.c) r0
            java.util.ArrayList r1 = r0.f64498a
            r1.add(r6)
            boolean r6 = r0.f64499b
            if (r6 != 0) goto L3e
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            android.os.Looper r2 = android.os.Looper.myLooper()
            r3 = 1
            r4 = 0
            if (r6 != r2) goto L1f
            r6 = r3
            goto L20
        L1f:
            r6 = r4
        L20:
            r0.f64500c = r6
            r0.f64499b = r3
        L24:
            boolean r6 = r1.isEmpty()     // Catch: java.lang.Throwable -> L32
            if (r6 != 0) goto L34
            java.lang.Object r6 = r1.remove(r4)     // Catch: java.lang.Throwable -> L32
            r5.g(r6, r0)     // Catch: java.lang.Throwable -> L32
            goto L24
        L32:
            r5 = move-exception
            goto L39
        L34:
            r0.f64499b = r4
            r0.f64500c = r4
            return
        L39:
            r0.f64499b = r4
            r0.f64500c = r4
            throw r5
        L3e:
            return
    }

    public final void g(java.lang.Object r7, lh.b.c r8) throws java.lang.Error {
            r6 = this;
            java.lang.Class r0 = r7.getClass()
            boolean r1 = r6.f64496n
            if (r1 == 0) goto L4a
            java.util.HashMap r1 = p248lh.b.f64483q
            monitor-enter(r1)
            java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L2a
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L2a
            if (r2 != 0) goto L31
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2a
            r2.<init>()     // Catch: java.lang.Throwable -> L2a
            r3 = r0
        L19:
            if (r3 == 0) goto L2c
            r2.add(r3)     // Catch: java.lang.Throwable -> L2a
            java.lang.Class[] r4 = r3.getInterfaces()     // Catch: java.lang.Throwable -> L2a
            a(r2, r4)     // Catch: java.lang.Throwable -> L2a
            java.lang.Class r3 = r3.getSuperclass()     // Catch: java.lang.Throwable -> L2a
            goto L19
        L2a:
            r6 = move-exception
            goto L48
        L2c:
            java.util.HashMap r3 = p248lh.b.f64483q     // Catch: java.lang.Throwable -> L2a
            r3.put(r0, r2)     // Catch: java.lang.Throwable -> L2a
        L31:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            int r1 = r2.size()
            r3 = 0
            r4 = r3
        L38:
            if (r3 >= r1) goto L4e
            java.lang.Object r5 = r2.get(r3)
            java.lang.Class r5 = (java.lang.Class) r5
            boolean r5 = r6.h(r7, r8, r5)
            r4 = r4 | r5
            int r3 = r3 + 1
            goto L38
        L48:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2a
            throw r6
        L4a:
            boolean r4 = r6.h(r7, r8, r0)
        L4e:
            if (r4 != 0) goto L6b
            boolean r8 = r6.f64494k
            if (r8 == 0) goto L57
            r0.toString()
        L57:
            boolean r8 = r6.f64495m
            if (r8 == 0) goto L6b
            java.lang.Class<lh.f> r8 = p248lh.f.class
            if (r0 == r8) goto L6b
            java.lang.Class<lh.i> r8 = p248lh.i.class
            if (r0 == r8) goto L6b
            lh.f r8 = new lh.f
            r8.<init>(r7)
            r6.f(r8)
        L6b:
            return
    }

    public final boolean h(java.lang.Object r3, lh.b.c r4, java.lang.Class<?> r5) {
            r2 = this;
            monitor-enter(r2)
            java.util.HashMap r0 = r2.f64484a     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r5 = r0.get(r5)     // Catch: java.lang.Throwable -> L2e
            java.util.concurrent.CopyOnWriteArrayList r5 = (java.util.concurrent.CopyOnWriteArrayList) r5     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            if (r5 == 0) goto L2c
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L2c
            java.util.Iterator r5 = r5.iterator()
        L16:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r5.next()
            lh.l r0 = (p248lh.l) r0
            r4.f64501d = r3
            boolean r1 = r4.f64500c
            r2.i(r0, r3, r1)
            goto L16
        L2a:
            r2 = 1
            return r2
        L2c:
            r2 = 0
            return r2
        L2e:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            throw r3
    }

    public final void i(p248lh.l r4, java.lang.Object r5, boolean r6) {
            r3 = this;
            int[] r0 = p248lh.b.C0761b.f64497a
            lh.j r1 = r4.f64524b
            lh.m r1 = r1.f64518b
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto La7
            r2 = 2
            if (r0 == r2) goto L73
            r2 = 3
            if (r0 == r2) goto L4a
            r6 = 4
            if (r0 != r6) goto L32
            Re.f1 r3 = r3.f64490g
            r3.getClass()
            lh.g r4 = p248lh.g.a(r4, r5)
            java.lang.Object r5 = r3.f17826b
            lh.h r5 = (p248lh.h) r5
            r5.a(r4)
            java.lang.Object r4 = r3.f17827c
            lh.b r4 = (p248lh.b) r4
            java.util.concurrent.ExecutorService r4 = r4.f64492i
            r4.execute(r3)
            return
        L32:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Unknown thread mode: "
            r5.<init>(r6)
            lh.j r4 = r4.f64524b
            lh.m r4 = r4.f64518b
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4)
            throw r3
        L4a:
            if (r6 == 0) goto L6f
            lh.a r6 = r3.f64489f
            r6.getClass()
            lh.g r3 = p248lh.g.a(r4, r5)
            monitor-enter(r6)
            lh.h r4 = r6.f64478a     // Catch: java.lang.Throwable -> L69
            r4.a(r3)     // Catch: java.lang.Throwable -> L69
            boolean r3 = r6.f64480c     // Catch: java.lang.Throwable -> L69
            if (r3 != 0) goto L6b
            r6.f64480c = r1     // Catch: java.lang.Throwable -> L69
            lh.b r3 = r6.f64479b     // Catch: java.lang.Throwable -> L69
            java.util.concurrent.ExecutorService r3 = r3.f64492i     // Catch: java.lang.Throwable -> L69
            r3.execute(r6)     // Catch: java.lang.Throwable -> L69
            goto L6b
        L69:
            r3 = move-exception
            goto L6d
        L6b:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L69
            return
        L6d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L69
            throw r3
        L6f:
            r3.d(r4, r5)
            return
        L73:
            if (r6 == 0) goto L79
            r3.d(r4, r5)
            return
        L79:
            lh.e r6 = r3.f64488e
            r6.getClass()
            lh.g r3 = p248lh.g.a(r4, r5)
            monitor-enter(r6)
            lh.h r4 = r6.f64504a     // Catch: java.lang.Throwable -> La1
            r4.a(r3)     // Catch: java.lang.Throwable -> La1
            boolean r3 = r6.f64507d     // Catch: java.lang.Throwable -> La1
            if (r3 != 0) goto La3
            r6.f64507d = r1     // Catch: java.lang.Throwable -> La1
            android.os.Message r3 = r6.obtainMessage()     // Catch: java.lang.Throwable -> La1
            boolean r3 = r6.sendMessage(r3)     // Catch: java.lang.Throwable -> La1
            if (r3 == 0) goto L99
            goto La3
        L99:
            lh.d r3 = new lh.d     // Catch: java.lang.Throwable -> La1
            java.lang.String r4 = "Could not send handler message"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> La1
            throw r3     // Catch: java.lang.Throwable -> La1
        La1:
            r3 = move-exception
            goto La5
        La3:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La1
            return
        La5:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La1
            throw r3
        La7:
            r3.d(r4, r5)
            return
    }

    public final synchronized void j(int r3, java.lang.Object r4, boolean r5) {
            r2 = this;
            monitor-enter(r2)
            lh.k r0 = r2.f64491h     // Catch: java.lang.Throwable -> L1f
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L1f
            java.util.List r0 = r0.a(r1)     // Catch: java.lang.Throwable -> L1f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L1f
        Lf:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L1f
            lh.j r1 = (p248lh.j) r1     // Catch: java.lang.Throwable -> L1f
            r2.k(r4, r1, r5, r3)     // Catch: java.lang.Throwable -> L1f
            goto Lf
        L1f:
            r3 = move-exception
            goto L23
        L21:
            monitor-exit(r2)
            return
        L23:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r3
    }

    public final void k(java.lang.Object r7, p248lh.j r8, boolean r9, int r10) {
            r6 = this;
            java.lang.Class<?> r0 = r8.f64519c
            java.util.HashMap r1 = r6.f64484a
            java.lang.Object r1 = r1.get(r0)
            java.util.concurrent.CopyOnWriteArrayList r1 = (java.util.concurrent.CopyOnWriteArrayList) r1
            lh.l r2 = new lh.l
            r2.<init>(r7, r8, r10)
            if (r1 != 0) goto L1c
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            java.util.HashMap r8 = r6.f64484a
            r8.put(r0, r1)
            goto L22
        L1c:
            boolean r8 = r1.contains(r2)
            if (r8 != 0) goto L77
        L22:
            int r8 = r1.size()
            r10 = 0
            r3 = r10
        L28:
            if (r3 > r8) goto L3f
            if (r3 == r8) goto L3c
            int r4 = r2.f64525c
            java.lang.Object r5 = r1.get(r3)
            lh.l r5 = (p248lh.l) r5
            int r5 = r5.f64525c
            if (r4 <= r5) goto L39
            goto L3c
        L39:
            int r3 = r3 + 1
            goto L28
        L3c:
            r1.add(r3, r2)
        L3f:
            java.util.HashMap r8 = r6.f64485b
            java.lang.Object r8 = r8.get(r7)
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L53
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.HashMap r1 = r6.f64485b
            r1.put(r7, r8)
        L53:
            r8.add(r0)
            if (r9 == 0) goto L76
            java.util.concurrent.ConcurrentHashMap r7 = r6.f64486c
            monitor-enter(r7)
            java.util.concurrent.ConcurrentHashMap r8 = r6.f64486c     // Catch: java.lang.Throwable -> L73
            java.lang.Object r8 = r8.get(r0)     // Catch: java.lang.Throwable -> L73
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L73
            if (r8 == 0) goto L76
            android.os.Looper r7 = android.os.Looper.getMainLooper()
            android.os.Looper r9 = android.os.Looper.myLooper()
            if (r7 != r9) goto L6f
            r10 = 1
        L6f:
            r6.i(r2, r8, r10)
            return
        L73:
            r6 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L73
            throw r6
        L76:
            return
        L77:
            lh.d r6 = new lh.d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Subscriber "
            r8.<init>(r9)
            java.lang.Class r7 = r7.getClass()
            r8.append(r7)
            java.lang.String r7 = " already registered to event "
            r8.append(r7)
            r8.append(r0)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7)
            throw r6
    }

    public final synchronized void l(java.lang.Object r8) {
            r7 = this;
            monitor-enter(r7)
            java.util.HashMap r0 = r7.f64485b     // Catch: java.lang.Throwable -> L43
            java.lang.Object r0 = r0.get(r8)     // Catch: java.lang.Throwable -> L43
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L4b
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L43
        Lf:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L45
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L43
            java.lang.Class r1 = (java.lang.Class) r1     // Catch: java.lang.Throwable -> L43
            java.util.HashMap r2 = r7.f64484a     // Catch: java.lang.Throwable -> L43
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> L43
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto Lf
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L43
            r3 = 0
            r4 = r3
        L2b:
            if (r4 >= r2) goto Lf
            java.lang.Object r5 = r1.get(r4)     // Catch: java.lang.Throwable -> L43
            lh.l r5 = (p248lh.l) r5     // Catch: java.lang.Throwable -> L43
            java.lang.Object r6 = r5.f64523a     // Catch: java.lang.Throwable -> L43
            if (r6 != r8) goto L40
            r5.f64526d = r3     // Catch: java.lang.Throwable -> L43
            r1.remove(r4)     // Catch: java.lang.Throwable -> L43
            int r4 = r4 + (-1)
            int r2 = r2 + (-1)
        L40:
            int r4 = r4 + 1
            goto L2b
        L43:
            r8 = move-exception
            goto L54
        L45:
            java.util.HashMap r0 = r7.f64485b     // Catch: java.lang.Throwable -> L43
            r0.remove(r8)     // Catch: java.lang.Throwable -> L43
            goto L52
        L4b:
            java.lang.Class r8 = r8.getClass()     // Catch: java.lang.Throwable -> L43
            r8.toString()     // Catch: java.lang.Throwable -> L43
        L52:
            monitor-exit(r7)
            return
        L54:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L43
            throw r8
    }
}

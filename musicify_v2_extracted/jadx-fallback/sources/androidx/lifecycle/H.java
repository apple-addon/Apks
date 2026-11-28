package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class H<T> {
    static final java.lang.Object NOT_SET = null;
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile java.lang.Object mData;
    final java.lang.Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private p370s.b<androidx.lifecycle.K<? super T>, androidx.lifecycle.H<T>.d> mObservers;
    volatile java.lang.Object mPendingData;
    private final java.lang.Runnable mPostValueRunnable;
    private int mVersion;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.H f31443a;

        public a(androidx.lifecycle.H r1) {
                r0 = this;
                r0.<init>()
                r0.f31443a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                androidx.lifecycle.H r0 = r4.f31443a
                java.lang.Object r0 = r0.mDataLock
                monitor-enter(r0)
                androidx.lifecycle.H r1 = r4.f31443a     // Catch: java.lang.Throwable -> L16
                java.lang.Object r1 = r1.mPendingData     // Catch: java.lang.Throwable -> L16
                androidx.lifecycle.H r2 = r4.f31443a     // Catch: java.lang.Throwable -> L16
                java.lang.Object r3 = androidx.lifecycle.H.NOT_SET     // Catch: java.lang.Throwable -> L16
                r2.mPendingData = r3     // Catch: java.lang.Throwable -> L16
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
                androidx.lifecycle.H r4 = r4.f31443a
                r4.setValue(r1)
                return
            L16:
                r4 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends androidx.lifecycle.H<T>.d {
        @Override // androidx.lifecycle.H.d
        public final boolean d() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends androidx.lifecycle.H<T>.d implements androidx.lifecycle.A {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.lifecycle.C f31444e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.H f31445f;

        public c(androidx.lifecycle.H r1, androidx.lifecycle.C r2, androidx.lifecycle.K<? super T> r3) {
                r0 = this;
                r0.f31445f = r1
                r0.<init>(r1, r3)
                r0.f31444e = r2
                return
        }

        @Override // androidx.lifecycle.H.d
        public final void b() {
                r1 = this;
                androidx.lifecycle.C r0 = r1.f31444e
                androidx.lifecycle.u r0 = r0.getLifecycle()
                r0.d(r1)
                return
        }

        @Override // androidx.lifecycle.H.d
        public final boolean c(androidx.lifecycle.C r1) {
                r0 = this;
                androidx.lifecycle.C r0 = r0.f31444e
                if (r0 != r1) goto L6
                r0 = 1
                return r0
            L6:
                r0 = 0
                return r0
        }

        @Override // androidx.lifecycle.H.d
        public final boolean d() {
                r1 = this;
                androidx.lifecycle.C r1 = r1.f31444e
                androidx.lifecycle.u r1 = r1.getLifecycle()
                androidx.lifecycle.u$b r1 = r1.b()
                androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.STARTED
                boolean r1 = r1.a(r0)
                return r1
        }

        @Override // androidx.lifecycle.A
        public final void i(androidx.lifecycle.C r3, androidx.lifecycle.AbstractC2922u.a r4) {
                r2 = this;
                androidx.lifecycle.C r3 = r2.f31444e
                androidx.lifecycle.u r4 = r3.getLifecycle()
                androidx.lifecycle.u$b r4 = r4.b()
                androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
                if (r4 != r0) goto L16
                androidx.lifecycle.H r3 = r2.f31445f
                androidx.lifecycle.K<? super T> r2 = r2.f31446a
                r3.removeObserver(r2)
                return
            L16:
                r0 = 0
            L17:
                if (r0 == r4) goto L2c
                boolean r0 = r2.d()
                r2.a(r0)
                androidx.lifecycle.u r0 = r3.getLifecycle()
                androidx.lifecycle.u$b r0 = r0.b()
                r1 = r0
                r0 = r4
                r4 = r1
                goto L17
            L2c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.K<? super T> f31446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f31447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.H f31449d;

        public d(androidx.lifecycle.H r1, androidx.lifecycle.K<? super T> r2) {
                r0 = this;
                r0.<init>()
                r0.f31449d = r1
                r1 = -1
                r0.f31448c = r1
                r0.f31446a = r2
                return
        }

        public final void a(boolean r2) {
                r1 = this;
                boolean r0 = r1.f31447b
                if (r2 != r0) goto L5
                goto L18
            L5:
                r1.f31447b = r2
                if (r2 == 0) goto Lb
                r2 = 1
                goto Lc
            Lb:
                r2 = -1
            Lc:
                androidx.lifecycle.H r0 = r1.f31449d
                r0.changeActiveCounter(r2)
                boolean r2 = r1.f31447b
                if (r2 == 0) goto L18
                r0.dispatchingValue(r1)
            L18:
                return
        }

        public void b() {
                r0 = this;
                return
        }

        public boolean c(androidx.lifecycle.C r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        public abstract boolean d();
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.lifecycle.H.NOT_SET = r0
            return
    }

    public H() {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.mDataLock = r0
            s.b r0 = new s.b
            r0.<init>()
            r2.mObservers = r0
            r0 = 0
            r2.mActiveCount = r0
            java.lang.Object r0 = androidx.lifecycle.H.NOT_SET
            r2.mPendingData = r0
            androidx.lifecycle.H$a r1 = new androidx.lifecycle.H$a
            r1.<init>(r2)
            r2.mPostValueRunnable = r1
            r2.mData = r0
            r0 = -1
            r2.mVersion = r0
            return
    }

    public H(T r3) {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.mDataLock = r0
            s.b r0 = new s.b
            r0.<init>()
            r2.mObservers = r0
            r0 = 0
            r2.mActiveCount = r0
            java.lang.Object r1 = androidx.lifecycle.H.NOT_SET
            r2.mPendingData = r1
            androidx.lifecycle.H$a r1 = new androidx.lifecycle.H$a
            r1.<init>(r2)
            r2.mPostValueRunnable = r1
            r2.mData = r3
            r2.mVersion = r0
            return
    }

    public static void assertMainThread(java.lang.String r3) {
            r.c r0 = p349r.c.h1()
            r.d r0 = r0.f74652b
            boolean r0 = r0.h1()
            if (r0 == 0) goto Ld
            return
        Ld:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot invoke "
            java.lang.String r2 = " on a background thread"
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    private void considerNotify(androidx.lifecycle.H<T>.d r3) {
            r2 = this;
            boolean r0 = r3.f31447b
            if (r0 != 0) goto L5
            goto L16
        L5:
            boolean r0 = r3.d()
            if (r0 != 0) goto L10
            r2 = 0
            r3.a(r2)
            return
        L10:
            int r0 = r3.f31448c
            int r1 = r2.mVersion
            if (r0 < r1) goto L17
        L16:
            return
        L17:
            r3.f31448c = r1
            androidx.lifecycle.K<? super T> r3 = r3.f31446a
            java.lang.Object r2 = r2.mData
            r3.onChanged(r2)
            return
    }

    public void changeActiveCounter(int r5) {
            r4 = this;
            int r0 = r4.mActiveCount
            int r5 = r5 + r0
            r4.mActiveCount = r5
            boolean r5 = r4.mChangingActiveState
            if (r5 == 0) goto La
            return
        La:
            r5 = 1
            r4.mChangingActiveState = r5
        Ld:
            r1 = 0
            int r2 = r4.mActiveCount     // Catch: java.lang.Throwable -> L26
            if (r0 == r2) goto L2f
            if (r0 != 0) goto L18
            if (r2 <= 0) goto L18
            r3 = r5
            goto L19
        L18:
            r3 = r1
        L19:
            if (r0 <= 0) goto L1f
            if (r2 != 0) goto L1f
            r0 = r5
            goto L20
        L1f:
            r0 = r1
        L20:
            if (r3 == 0) goto L28
            r4.onActive()     // Catch: java.lang.Throwable -> L26
            goto L2d
        L26:
            r5 = move-exception
            goto L32
        L28:
            if (r0 == 0) goto L2d
            r4.onInactive()     // Catch: java.lang.Throwable -> L26
        L2d:
            r0 = r2
            goto Ld
        L2f:
            r4.mChangingActiveState = r1
            return
        L32:
            r4.mChangingActiveState = r1
            throw r5
    }

    public void dispatchingValue(androidx.lifecycle.H<T>.d r5) {
            r4 = this;
            boolean r0 = r4.mDispatchingValue
            r1 = 1
            if (r0 == 0) goto L8
            r4.mDispatchInvalidated = r1
            return
        L8:
            r4.mDispatchingValue = r1
        La:
            r0 = 0
            r4.mDispatchInvalidated = r0
            if (r5 == 0) goto L14
            r4.considerNotify(r5)
            r5 = 0
            goto L3e
        L14:
            s.b<androidx.lifecycle.K<? super T>, androidx.lifecycle.H<T>$d> r1 = r4.mObservers
            r1.getClass()
            s.b$d r2 = new s.b$d
            r2.<init>(r1)
            java.util.WeakHashMap<s.b$f<K, V>, java.lang.Boolean> r1 = r1.f75155c
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.put(r2, r3)
        L25:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.H$d r1 = (androidx.lifecycle.H.d) r1
            r4.considerNotify(r1)
            boolean r1 = r4.mDispatchInvalidated
            if (r1 == 0) goto L25
        L3e:
            boolean r1 = r4.mDispatchInvalidated
            if (r1 != 0) goto La
            r4.mDispatchingValue = r0
            return
    }

    public T getValue() {
            r1 = this;
            java.lang.Object r1 = r1.mData
            java.lang.Object r0 = androidx.lifecycle.H.NOT_SET
            if (r1 == r0) goto L7
            return r1
        L7:
            r1 = 0
            return r1
    }

    public int getVersion() {
            r0 = this;
            int r0 = r0.mVersion
            return r0
    }

    public boolean hasActiveObservers() {
            r0 = this;
            int r0 = r0.mActiveCount
            if (r0 <= 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public boolean hasObservers() {
            r0 = this;
            s.b<androidx.lifecycle.K<? super T>, androidx.lifecycle.H<T>$d> r0 = r0.mObservers
            int r0 = r0.f75156d
            if (r0 <= 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public boolean isInitialized() {
            r1 = this;
            java.lang.Object r1 = r1.mData
            java.lang.Object r0 = androidx.lifecycle.H.NOT_SET
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public void observe(androidx.lifecycle.C r3, androidx.lifecycle.K<? super T> r4) {
            r2 = this;
            java.lang.String r0 = "observe"
            assertMainThread(r0)
            androidx.lifecycle.u r0 = r3.getLifecycle()
            androidx.lifecycle.u$b r0 = r0.b()
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r0 != r1) goto L12
            goto L32
        L12:
            androidx.lifecycle.H$c r0 = new androidx.lifecycle.H$c
            r0.<init>(r2, r3, r4)
            s.b<androidx.lifecycle.K<? super T>, androidx.lifecycle.H<T>$d> r2 = r2.mObservers
            java.lang.Object r2 = r2.e(r4, r0)
            androidx.lifecycle.H$d r2 = (androidx.lifecycle.H.d) r2
            if (r2 == 0) goto L30
            boolean r4 = r2.c(r3)
            if (r4 == 0) goto L28
            goto L30
        L28:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Cannot add the same observer with different lifecycles"
            r2.<init>(r3)
            throw r2
        L30:
            if (r2 == 0) goto L33
        L32:
            return
        L33:
            androidx.lifecycle.u r2 = r3.getLifecycle()
            r2.a(r0)
            return
    }

    public void observeForever(androidx.lifecycle.K<? super T> r2) {
            r1 = this;
            java.lang.String r0 = "observeForever"
            assertMainThread(r0)
            androidx.lifecycle.H$b r0 = new androidx.lifecycle.H$b
            r0.<init>(r1, r2)
            s.b<androidx.lifecycle.K<? super T>, androidx.lifecycle.H<T>$d> r1 = r1.mObservers
            java.lang.Object r1 = r1.e(r2, r0)
            androidx.lifecycle.H$d r1 = (androidx.lifecycle.H.d) r1
            boolean r2 = r1 instanceof androidx.lifecycle.H.c
            if (r2 != 0) goto L1e
            if (r1 == 0) goto L19
            return
        L19:
            r1 = 1
            r0.a(r1)
            return
        L1e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot add the same observer with different lifecycles"
            r1.<init>(r2)
            throw r1
    }

    public void onActive() {
            r0 = this;
            return
    }

    public void onInactive() {
            r0 = this;
            return
    }

    public void postValue(T r4) {
            r3 = this;
            java.lang.Object r0 = r3.mDataLock
            monitor-enter(r0)
            java.lang.Object r1 = r3.mPendingData     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r2 = androidx.lifecycle.H.NOT_SET     // Catch: java.lang.Throwable -> L1c
            if (r1 != r2) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r3.mPendingData = r4     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L12
            return
        L12:
            r.c r4 = p349r.c.h1()
            java.lang.Runnable r3 = r3.mPostValueRunnable
            r4.i1(r3)
            return
        L1c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r3
    }

    public void removeObserver(androidx.lifecycle.K<? super T> r2) {
            r1 = this;
            java.lang.String r0 = "removeObserver"
            assertMainThread(r0)
            s.b<androidx.lifecycle.K<? super T>, androidx.lifecycle.H<T>$d> r1 = r1.mObservers
            java.lang.Object r1 = r1.f(r2)
            androidx.lifecycle.H$d r1 = (androidx.lifecycle.H.d) r1
            if (r1 != 0) goto L10
            return
        L10:
            r1.b()
            r2 = 0
            r1.a(r2)
            return
    }

    public void removeObservers(androidx.lifecycle.C r4) {
            r3 = this;
            java.lang.String r0 = "removeObservers"
            assertMainThread(r0)
            s.b<androidx.lifecycle.K<? super T>, androidx.lifecycle.H<T>$d> r0 = r3.mObservers
            java.util.Iterator r0 = r0.iterator()
        Lb:
            r1 = r0
            s.b$e r1 = (s.b.e) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L30
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            androidx.lifecycle.H$d r2 = (androidx.lifecycle.H.d) r2
            boolean r2 = r2.c(r4)
            if (r2 == 0) goto Lb
            java.lang.Object r1 = r1.getKey()
            androidx.lifecycle.K r1 = (androidx.lifecycle.K) r1
            r3.removeObserver(r1)
            goto Lb
        L30:
            return
    }

    public void setValue(T r2) {
            r1 = this;
            java.lang.String r0 = "setValue"
            assertMainThread(r0)
            int r0 = r1.mVersion
            int r0 = r0 + 1
            r1.mVersion = r0
            r1.mData = r2
            r2 = 0
            r1.dispatchingValue(r2)
            return
    }
}

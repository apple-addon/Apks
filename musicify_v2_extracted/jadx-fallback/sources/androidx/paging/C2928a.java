package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public class C2928a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p073d5.b f32674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.recyclerview.widget.C2959c<T> f32675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<androidx.paging.C2928a.b<T>> f32676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.paging.T<T> f32677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.paging.T<T> f32678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.paging.C2930c f32680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.paging.C2929b f32681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList f32682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.paging.C2931d f32683j;

    /* JADX INFO: renamed from: androidx.paging.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0386a<T> implements androidx.paging.C2928a.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.Y.a f32684a;

        public C0386a(T4.Y.a r1) {
                r0 = this;
                r0.<init>()
                r0.f32684a = r1
                return
        }

        @Override // androidx.paging.C2928a.b
        public final void a(androidx.paging.T<T> r1, androidx.paging.T<T> r2) {
                r0 = this;
                T4.Y$a r0 = r0.f32684a
                r0.invoke(r1, r2)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.paging.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @p020ai.InterfaceC2824d
    public interface b<T> {
        void a(androidx.paging.T<T> r1, androidx.paging.T<T> r2);
    }

    @p020ai.InterfaceC2824d
    public C2928a(T4.Y r3, androidx.recyclerview.widget.m.e r4) {
            r2 = this;
            java.lang.String r0 = "diffCallback"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r2.f32676c = r0
            androidx.paging.c r0 = new androidx.paging.c
            r0.<init>(r2)
            r2.f32680g = r0
            androidx.paging.b r1 = new androidx.paging.b
            r1.<init>(r0)
            r2.f32681h = r1
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r2.f32682i = r0
            androidx.paging.d r0 = new androidx.paging.d
            r0.<init>(r2)
            r2.f32683j = r0
            androidx.recyclerview.widget.b r0 = new androidx.recyclerview.widget.b
            r0.<init>(r3)
            r2.f32674a = r0
            java.lang.Object r3 = androidx.recyclerview.widget.C2959c.a.f33386a
            monitor-enter(r3)
            java.util.concurrent.ExecutorService r0 = androidx.recyclerview.widget.C2959c.a.f33387b     // Catch: java.lang.Throwable -> L41
            if (r0 != 0) goto L43
            r0 = 2
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newFixedThreadPool(r0)     // Catch: java.lang.Throwable -> L41
            androidx.recyclerview.widget.C2959c.a.f33387b = r0     // Catch: java.lang.Throwable -> L41
            goto L43
        L41:
            r2 = move-exception
            goto L4f
        L43:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L41
            java.util.concurrent.ExecutorService r3 = androidx.recyclerview.widget.C2959c.a.f33387b
            androidx.recyclerview.widget.c r0 = new androidx.recyclerview.widget.c
            r1 = 0
            r0.<init>(r1, r3, r4)
            r2.f32675b = r0
            return
        L4f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L41
            throw r2
    }

    @p020ai.InterfaceC2824d
    public C2928a(p296o6.d r3, androidx.recyclerview.widget.C2959c r4) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r2.f32676c = r0
            androidx.paging.c r0 = new androidx.paging.c
            r0.<init>(r2)
            r2.f32680g = r0
            androidx.paging.b r1 = new androidx.paging.b
            r1.<init>(r0)
            r2.f32681h = r1
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r2.f32682i = r0
            androidx.paging.d r0 = new androidx.paging.d
            r0.<init>(r2)
            r2.f32683j = r0
            r2.f32674a = r3
            r2.f32675b = r4
            return
    }

    public final androidx.paging.T<T> a() {
            r1 = this;
            androidx.paging.T<T> r0 = r1.f32678e
            if (r0 != 0) goto L7
            androidx.paging.T<T> r1 = r1.f32677d
            return r1
        L7:
            return r0
    }

    public final p073d5.b b() {
            r0 = this;
            d5.b r0 = r0.f32674a
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "updateCallback"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final void c(androidx.paging.T r2, androidx.paging.T r3) {
            r1 = this;
            java.util.concurrent.CopyOnWriteArrayList<androidx.paging.a$b<T>> r1 = r1.f32676c
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            androidx.paging.a$b r0 = (androidx.paging.C2928a.b) r0
            r0.a(r2, r3)
            goto L6
        L16:
            return
    }

    public final void d(androidx.paging.T<T> r9) {
            r8 = this;
            int r0 = r8.f32679f
            int r5 = r0 + 1
            r8.f32679f = r5
            androidx.paging.T<T> r0 = r8.f32677d
            if (r9 != r0) goto Lb
            return
        Lb:
            r1 = 0
            java.lang.String r2 = "listener"
            androidx.paging.b r3 = r8.f32681h
            androidx.paging.d r4 = r8.f32683j
            if (r0 == 0) goto L46
            boolean r6 = r9 instanceof androidx.paging.C2944q
            if (r6 == 0) goto L46
            r0.B(r4)
            kotlin.jvm.internal.l.g(r3, r2)
            java.util.ArrayList r9 = r0.f32613j
            T4.X r0 = new T4.X
            r0.<init>(r3)
            p042bi.s.K(r9, r0)
            T4.D r9 = T4.D.REFRESH
            androidx.paging.x$b r0 = androidx.paging.AbstractC2950x.b.f32875b
            androidx.paging.c r8 = r8.f32680g
            r8.b(r9, r0)
            T4.D r9 = T4.D.PREPEND
            androidx.paging.x$c r0 = new androidx.paging.x$c
            r0.<init>(r1)
            r8.b(r9, r0)
            T4.D r9 = T4.D.APPEND
            androidx.paging.x$c r0 = new androidx.paging.x$c
            r0.<init>(r1)
            r8.b(r9, r0)
            return
        L46:
            androidx.paging.T r6 = r8.a()
            r7 = 0
            if (r9 != 0) goto L81
            androidx.paging.T r9 = r8.a()
            if (r9 == 0) goto L5a
            androidx.paging.V<T> r9 = r9.f32608d
            int r9 = r9.getSize()
            goto L5b
        L5a:
            r9 = r1
        L5b:
            if (r0 == 0) goto L70
            r0.B(r4)
            kotlin.jvm.internal.l.g(r3, r2)
            java.util.ArrayList r0 = r0.f32613j
            T4.X r2 = new T4.X
            r2.<init>(r3)
            p042bi.s.K(r0, r2)
            r8.f32677d = r7
            goto L76
        L70:
            androidx.paging.T<T> r0 = r8.f32678e
            if (r0 == 0) goto L76
            r8.f32678e = r7
        L76:
            d5.b r0 = r8.b()
            r0.b(r1, r9)
            r8.c(r6, r7)
            return
        L81:
            androidx.paging.T r0 = r8.a()
            if (r0 != 0) goto Lb2
            r8.f32677d = r9
            kotlin.jvm.internal.l.g(r3, r2)
            java.util.ArrayList r0 = r9.f32613j
            T4.V r2 = T4.V.f20910a
            p042bi.s.K(r0, r2)
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r3)
            r0.add(r2)
            r9.e(r3)
            r9.d(r4)
            d5.b r0 = r8.b()
            androidx.paging.V<T> r2 = r9.f32608d
            int r2 = r2.getSize()
            r0.a(r1, r2)
            r8.c(r7, r9)
            return
        Lb2:
            androidx.paging.T<T> r0 = r8.f32677d
            if (r0 == 0) goto Ld7
            r0.B(r4)
            kotlin.jvm.internal.l.g(r3, r2)
            java.util.ArrayList r1 = r0.f32613j
            T4.X r2 = new T4.X
            r2.<init>(r3)
            p042bi.s.K(r1, r2)
            boolean r1 = r0.r()
            if (r1 == 0) goto Lcd
            goto Ld3
        Lcd:
            androidx.paging.m0 r1 = new androidx.paging.m0
            r1.<init>(r0)
            r0 = r1
        Ld3:
            r8.f32678e = r0
            r8.f32677d = r7
        Ld7:
            androidx.paging.T<T> r2 = r8.f32678e
            if (r2 == 0) goto L104
            androidx.paging.T<T> r0 = r8.f32677d
            if (r0 != 0) goto L104
            boolean r0 = r9.r()
            if (r0 == 0) goto Le7
            r3 = r9
            goto Led
        Le7:
            androidx.paging.m0 r0 = new androidx.paging.m0
            r0.<init>(r9)
            r3 = r0
        Led:
            androidx.paging.h0 r7 = new androidx.paging.h0
            r7.<init>()
            r9.d(r7)
            androidx.recyclerview.widget.c<T> r0 = r8.f32675b
            java.util.concurrent.Executor r0 = r0.f33384b
            T4.a r1 = new T4.a
            r4 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.execute(r1)
            return
        L104:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "must be in snapshot state to diff"
            r8.<init>(r9)
            throw r8
    }
}

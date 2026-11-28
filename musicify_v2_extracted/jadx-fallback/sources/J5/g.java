package J5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements H5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile J5.g f9162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.locks.ReentrantLock f9163d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.window.layout.adapter.sidecar.SidecarCompat f9164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<J5.g.b> f9165b;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J5.g f9166a;

        public a(J5.g r1) {
                r0 = this;
                r0.<init>()
                r0.f9166a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.app.Activity f9167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final G5.j f9168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public G5.n f9169c;

        public b(android.app.Activity r1, p007a5.i r2, G5.j r3) {
                r0 = this;
                r0.<init>()
                r0.f9167a = r1
                r0.f9168b = r3
                return
        }
    }

    static {
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            J5.g.f9163d = r0
            return
    }

    public g(androidx.window.layout.adapter.sidecar.SidecarCompat r2) {
            r1 = this;
            r1.<init>()
            r1.f9164a = r2
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.f9165b = r0
            if (r2 == 0) goto L16
            J5.g$a r0 = new J5.g$a
            r0.<init>(r1)
            r2.d(r0)
        L16:
            return
    }

    @Override // H5.a
    public final void a(android.content.Context r7, p007a5.i r8, G5.j r9) {
            r6 = this;
            boolean r0 = r7 instanceof android.app.Activity
            r1 = 0
            if (r0 == 0) goto L8
            android.app.Activity r7 = (android.app.Activity) r7
            goto L9
        L8:
            r7 = r1
        L9:
            bi.x r0 = p042bi.x.f36258a
            if (r7 == 0) goto Lad
            java.util.concurrent.locks.ReentrantLock r2 = J5.g.f9163d
            r2.lock()
            androidx.window.layout.adapter.sidecar.SidecarCompat r3 = r6.f9164a     // Catch: java.lang.Throwable -> L22
            if (r3 != 0) goto L25
            G5.n r6 = new G5.n     // Catch: java.lang.Throwable -> L22
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L22
            r9.accept(r6)     // Catch: java.lang.Throwable -> L22
            r2.unlock()
            return
        L22:
            r6 = move-exception
            goto La9
        L25:
            java.util.concurrent.CopyOnWriteArrayList<J5.g$b> r6 = r6.f9165b
            r0 = 0
            if (r6 == 0) goto L31
            boolean r4 = r6.isEmpty()     // Catch: java.lang.Throwable -> L22
            if (r4 == 0) goto L31
            goto L4a
        L31:
            java.util.Iterator r4 = r6.iterator()     // Catch: java.lang.Throwable -> L22
        L35:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L22
            if (r5 == 0) goto L4a
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L22
            J5.g$b r5 = (J5.g.b) r5     // Catch: java.lang.Throwable -> L22
            android.app.Activity r5 = r5.f9167a     // Catch: java.lang.Throwable -> L22
            boolean r5 = r5.equals(r7)     // Catch: java.lang.Throwable -> L22
            if (r5 == 0) goto L35
            r0 = 1
        L4a:
            J5.g$b r4 = new J5.g$b     // Catch: java.lang.Throwable -> L22
            r4.<init>(r7, r8, r9)     // Catch: java.lang.Throwable -> L22
            r6.add(r4)     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L79
            android.view.Window r6 = r7.getWindow()     // Catch: java.lang.Throwable -> L22
            if (r6 == 0) goto L62
            android.view.WindowManager$LayoutParams r6 = r6.getAttributes()     // Catch: java.lang.Throwable -> L22
            if (r6 == 0) goto L62
            android.os.IBinder r1 = r6.token     // Catch: java.lang.Throwable -> L22
        L62:
            if (r1 == 0) goto L68
            r3.c(r1, r7)     // Catch: java.lang.Throwable -> L22
            goto La3
        L68:
            androidx.window.layout.adapter.sidecar.SidecarCompat$c r6 = new androidx.window.layout.adapter.sidecar.SidecarCompat$c     // Catch: java.lang.Throwable -> L22
            r6.<init>(r3, r7)     // Catch: java.lang.Throwable -> L22
            android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> L22
            android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> L22
            r7.addOnAttachStateChangeListener(r6)     // Catch: java.lang.Throwable -> L22
            goto La3
        L79:
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L22
        L7d:
            boolean r8 = r6.hasNext()     // Catch: java.lang.Throwable -> L22
            if (r8 == 0) goto L93
            java.lang.Object r8 = r6.next()     // Catch: java.lang.Throwable -> L22
            r9 = r8
            J5.g$b r9 = (J5.g.b) r9     // Catch: java.lang.Throwable -> L22
            android.app.Activity r9 = r9.f9167a     // Catch: java.lang.Throwable -> L22
            boolean r9 = r7.equals(r9)     // Catch: java.lang.Throwable -> L22
            if (r9 == 0) goto L7d
            goto L94
        L93:
            r8 = r1
        L94:
            J5.g$b r8 = (J5.g.b) r8     // Catch: java.lang.Throwable -> L22
            if (r8 == 0) goto L9a
            G5.n r1 = r8.f9169c     // Catch: java.lang.Throwable -> L22
        L9a:
            if (r1 == 0) goto La3
            r4.f9169c = r1     // Catch: java.lang.Throwable -> L22
            G5.j r6 = r4.f9168b     // Catch: java.lang.Throwable -> L22
            r6.accept(r1)     // Catch: java.lang.Throwable -> L22
        La3:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L22
            r2.unlock()
            return
        La9:
            r2.unlock()
            throw r6
        Lad:
            G5.n r6 = new G5.n
            r6.<init>(r0)
            r9.accept(r6)
            return
    }

    @Override // H5.a
    public final void b(G5.j r6) {
            r5 = this;
            java.util.concurrent.locks.ReentrantLock r0 = J5.g.f9163d
            monitor-enter(r0)
            androidx.window.layout.adapter.sidecar.SidecarCompat r1 = r5.f9164a     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L9
            monitor-exit(r0)
            return
        L9:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2d
            r1.<init>()     // Catch: java.lang.Throwable -> L2d
            java.util.concurrent.CopyOnWriteArrayList<J5.g$b> r2 = r5.f9165b     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2d
            java.lang.String r3 = "iterator(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L2d
        L19:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L2d
            J5.g$b r3 = (J5.g.b) r3     // Catch: java.lang.Throwable -> L2d
            G5.j r4 = r3.f9168b     // Catch: java.lang.Throwable -> L2d
            if (r4 != r6) goto L19
            r1.add(r3)     // Catch: java.lang.Throwable -> L2d
            goto L19
        L2d:
            r5 = move-exception
            goto L76
        L2f:
            java.util.concurrent.CopyOnWriteArrayList<J5.g$b> r6 = r5.f9165b     // Catch: java.lang.Throwable -> L2d
            r6.removeAll(r1)     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r6 = r1.iterator()     // Catch: java.lang.Throwable -> L2d
        L38:
            boolean r1 = r6.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L72
            java.lang.Object r1 = r6.next()     // Catch: java.lang.Throwable -> L2d
            J5.g$b r1 = (J5.g.b) r1     // Catch: java.lang.Throwable -> L2d
            android.app.Activity r1 = r1.f9167a     // Catch: java.lang.Throwable -> L2d
            java.util.concurrent.CopyOnWriteArrayList<J5.g$b> r2 = r5.f9165b     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L51
            boolean r3 = r2.isEmpty()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L51
            goto L6a
        L51:
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2d
        L55:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L6a
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L2d
            J5.g$b r3 = (J5.g.b) r3     // Catch: java.lang.Throwable -> L2d
            android.app.Activity r3 = r3.f9167a     // Catch: java.lang.Throwable -> L2d
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L55
            goto L38
        L6a:
            androidx.window.layout.adapter.sidecar.SidecarCompat r2 = r5.f9164a     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L38
            r2.b(r1)     // Catch: java.lang.Throwable -> L2d
            goto L38
        L72:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)
            return
        L76:
            monitor-exit(r0)
            throw r5
    }
}

package R3;

/* JADX INFO: renamed from: R3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1857g<T> extends R3.AbstractC1851a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap<T, R3.AbstractC1857g.b<T>> f16746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.os.Handler f16747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F3.C f16748j;

    /* JADX INFO: renamed from: R3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements R3.z, androidx.media3.exoplayer.drm.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f16749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public R3.z.a f16750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.media3.exoplayer.drm.j.a f16751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ R3.AbstractC1857g f16752d;

        public a(R3.AbstractC1857g r5, T r6) {
                r4 = this;
                r4.<init>()
                r4.f16752d = r5
                R3.z$a r0 = new R3.z$a
                R3.z$a r1 = r5.f16703c
                java.util.concurrent.CopyOnWriteArrayList<R3.z$a$a> r1 = r1.f16844c
                r2 = 0
                r3 = 0
                r0.<init>(r1, r2, r3)
                r4.f16750b = r0
                androidx.media3.exoplayer.drm.j$a r0 = new androidx.media3.exoplayer.drm.j$a
                androidx.media3.exoplayer.drm.j$a r5 = r5.f16704d
                java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r5 = r5.f31943c
                r0.<init>(r5, r2, r3)
                r4.f16751c = r0
                r4.f16749a = r6
                return
        }

        public final boolean D(int r4, R3.InterfaceC1871v.b r5) {
                r3 = this;
                T r0 = r3.f16749a
                R3.g r1 = r3.f16752d
                if (r5 == 0) goto Le
                R3.v$b r5 = r1.u(r0, r5)
                if (r5 != 0) goto Lf
                r3 = 0
                return r3
            Le:
                r5 = 0
            Lf:
                int r4 = r1.w(r0, r4)
                R3.z$a r0 = r3.f16750b
                int r2 = r0.f16842a
                if (r2 != r4) goto L21
                R3.v$b r0 = r0.f16843b
                boolean r0 = java.util.Objects.equals(r0, r5)
                if (r0 != 0) goto L2c
            L21:
                R3.z$a r0 = new R3.z$a
                R3.z$a r2 = r1.f16703c
                java.util.concurrent.CopyOnWriteArrayList<R3.z$a$a> r2 = r2.f16844c
                r0.<init>(r2, r4, r5)
                r3.f16750b = r0
            L2c:
                androidx.media3.exoplayer.drm.j$a r0 = r3.f16751c
                int r2 = r0.f31941a
                if (r2 != r4) goto L3a
                R3.v$b r0 = r0.f31942b
                boolean r0 = java.util.Objects.equals(r0, r5)
                if (r0 != 0) goto L45
            L3a:
                androidx.media3.exoplayer.drm.j$a r0 = new androidx.media3.exoplayer.drm.j$a
                androidx.media3.exoplayer.drm.j$a r1 = r1.f16704d
                java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r1 = r1.f31943c
                r0.<init>(r1, r4, r5)
                r3.f16751c = r0
            L45:
                r3 = 1
                return r3
        }

        public final R3.C1869t E(R3.C1869t r13, R3.InterfaceC1871v.b r14) {
                r12 = this;
                R3.g r14 = r12.f16752d
                T r12 = r12.f16749a
                long r0 = r13.f16823f
                long r8 = r14.v(r12, r0)
                long r2 = r13.f16824g
                long r10 = r14.v(r12, r2)
                int r12 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r12 != 0) goto L19
                int r12 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
                if (r12 != 0) goto L19
                return r13
            L19:
                R3.t r2 = new R3.t
                int r4 = r13.f16819b
                z3.r r5 = r13.f16820c
                int r3 = r13.f16818a
                int r6 = r13.f16821d
                java.lang.Object r7 = r13.f16822e
                r2.<init>(r3, r4, r5, r6, r7, r8, r10)
                return r2
        }

        @Override // R3.z
        public final void i(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto L17
                R3.z$a r1 = r0.f16750b
                R3.t r0 = r0.E(r4, r2)
                r1.getClass()
                Od.l r2 = new Od.l
                r2.<init>(r1, r3, r0)
                r1.a(r2)
            L17:
                return
        }

        @Override // R3.z
        public final void j(int r1, R3.InterfaceC1871v.b r2, R3.C1869t r3) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto L19
                R3.z$a r1 = r0.f16750b
                R3.t r0 = r0.E(r3, r2)
                R3.v$b r2 = r1.f16843b
                r2.getClass()
                R3.y r3 = new R3.y
                r3.<init>(r1, r2, r0)
                r1.a(r3)
            L19:
                return
        }

        @Override // R3.z
        public final void l(int r1, R3.InterfaceC1871v.b r2, R3.C1869t r3) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto L18
                R3.z$a r1 = r0.f16750b
                R3.t r0 = r0.E(r3, r2)
                r1.getClass()
                J4.X0 r2 = new J4.X0
                r3 = 1
                r2.<init>(r1, r3, r0)
                r1.a(r2)
            L18:
                return
        }

        @Override // R3.z
        public final void m(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto L18
                R3.z$a r1 = r0.f16750b
                R3.t r0 = r0.E(r4, r2)
                r1.getClass()
                Od.k r2 = new Od.k
                r4 = 1
                r2.<init>(r1, r3, r0, r4)
                r1.a(r2)
            L18:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmKeysLoaded(int r1, R3.InterfaceC1871v.b r2, androidx.media3.exoplayer.drm.v r3) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto Lb
                androidx.media3.exoplayer.drm.j$a r0 = r0.f16751c
                r0.a(r3)
            Lb:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmKeysRestored(int r1, R3.InterfaceC1871v.b r2) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto Lb
                androidx.media3.exoplayer.drm.j$a r0 = r0.f16751c
                r0.b()
            Lb:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionAcquired(int r1, R3.InterfaceC1871v.b r2, int r3) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto Lb
                androidx.media3.exoplayer.drm.j$a r0 = r0.f16751c
                r0.c(r3)
            Lb:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionManagerError(int r1, R3.InterfaceC1871v.b r2, java.lang.Exception r3) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto Lb
                androidx.media3.exoplayer.drm.j$a r0 = r0.f16751c
                r0.d(r3)
            Lb:
                return
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionReleased(int r1, R3.InterfaceC1871v.b r2) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto Lb
                androidx.media3.exoplayer.drm.j$a r0 = r0.f16751c
                r0.e()
            Lb:
                return
        }

        @Override // R3.z
        public final void u(int r7, R3.InterfaceC1871v.b r8, R3.C1867q r9, R3.C1869t r10, java.io.IOException r11, boolean r12) {
                r6 = this;
                boolean r7 = r6.D(r7, r8)
                if (r7 == 0) goto L1a
                R3.z$a r1 = r6.f16750b
                R3.t r3 = r6.E(r10, r8)
                r1.getClass()
                R3.x r0 = new R3.x
                r2 = r9
                r4 = r11
                r5 = r12
                r0.<init>(r1, r2, r3, r4, r5)
                r1.a(r0)
            L1a:
                return
        }

        @Override // R3.z
        public final void y(int r1, R3.InterfaceC1871v.b r2, R3.C1867q r3, R3.C1869t r4, int r5) {
                r0 = this;
                boolean r1 = r0.D(r1, r2)
                if (r1 == 0) goto L17
                R3.z$a r1 = r0.f16750b
                R3.t r0 = r0.E(r4, r2)
                r1.getClass()
                R3.w r2 = new R3.w
                r2.<init>(r1, r3, r0, r5)
                r1.a(r2)
            L17:
                return
        }
    }

    /* JADX INFO: renamed from: R3.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R3.InterfaceC1871v f16753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final R3.C1856f f16754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final R3.AbstractC1857g<T>.a f16755c;

        public b(R3.InterfaceC1871v r1, R3.C1856f r2, R3.AbstractC1857g.a r3) {
                r0 = this;
                r0.<init>()
                r0.f16753a = r1
                r0.f16754b = r2
                r0.f16755c = r3
                return
        }
    }

    public AbstractC1857g() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f16746h = r0
            return
    }

    @Override // R3.InterfaceC1871v
    public void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r1 = this;
            java.util.HashMap<T, R3.g$b<T>> r1 = r1.f16746h
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r1.next()
            R3.g$b r0 = (R3.AbstractC1857g.b) r0
            R3.v r0 = r0.f16753a
            r0.maybeThrowSourceInfoRefreshError()
            goto La
        L1c:
            return
    }

    @Override // R3.AbstractC1851a
    public final void p() {
            r2 = this;
            java.util.HashMap<T, R3.g$b<T>> r2 = r2.f16746h
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r2.next()
            R3.g$b r0 = (R3.AbstractC1857g.b) r0
            R3.v r1 = r0.f16753a
            R3.f r0 = r0.f16754b
            r1.m(r0)
            goto La
        L1e:
            return
    }

    @Override // R3.AbstractC1851a
    public final void q() {
            r2 = this;
            java.util.HashMap<T, R3.g$b<T>> r2 = r2.f16746h
            java.util.Collection r2 = r2.values()
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r2.next()
            R3.g$b r0 = (R3.AbstractC1857g.b) r0
            R3.v r1 = r0.f16753a
            R3.f r0 = r0.f16754b
            r1.a(r0)
            goto La
        L1e:
            return
    }

    @Override // R3.AbstractC1851a
    public void t() {
            r4 = this;
            java.util.HashMap<T, R3.g$b<T>> r4 = r4.f16746h
            java.util.Collection r0 = r4.values()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r0.next()
            R3.g$b r1 = (R3.AbstractC1857g.b) r1
            R3.v r2 = r1.f16753a
            R3.f r3 = r1.f16754b
            r2.d(r3)
            R3.g<T>$a r2 = r1.f16755c
            R3.v r1 = r1.f16753a
            r1.n(r2)
            r1.f(r2)
            goto La
        L28:
            r4.clear()
            return
    }

    public abstract R3.InterfaceC1871v.b u(T r1, R3.InterfaceC1871v.b r2);

    public long v(java.lang.Object r1, long r2) {
            r0 = this;
            return r2
    }

    public int w(T r1, int r2) {
            r0 = this;
            return r2
    }

    public abstract void x(java.lang.Object r1, R3.AbstractC1851a r2, p509z3.M r3);

    public final void y(T r5, R3.InterfaceC1871v r6) {
            r4 = this;
            java.util.HashMap<T, R3.g$b<T>> r0 = r4.f16746h
            boolean r1 = r0.containsKey(r5)
            r1 = r1 ^ 1
            F3.m.n(r1)
            R3.f r1 = new R3.f
            r1.<init>(r4, r5)
            R3.g$a r2 = new R3.g$a
            r2.<init>(r4, r5)
            R3.g$b r3 = new R3.g$b
            r3.<init>(r6, r1, r2)
            r0.put(r5, r3)
            android.os.Handler r5 = r4.f16747i
            r5.getClass()
            r6.o(r5, r2)
            android.os.Handler r5 = r4.f16747i
            r5.getClass()
            r6.e(r5, r2)
            F3.C r5 = r4.f16748j
            J3.R0 r0 = r4.f16707g
            r0.getClass()
            r6.c(r1, r5, r0)
            java.util.HashSet<R3.v$c> r4 = r4.f16702b
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L42
            r6.m(r1)
        L42:
            return
    }
}

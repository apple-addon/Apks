package R3;

/* JADX INFO: renamed from: R3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1851a implements R3.InterfaceC1871v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<R3.InterfaceC1871v.c> f16701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashSet<R3.InterfaceC1871v.c> f16702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R3.z.a f16703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.j.a f16704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.os.Looper f16705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p509z3.M f16706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J3.R0 f16707g;

    public AbstractC1851a() {
            r4 = this;
            r4.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 1
            r0.<init>(r1)
            r4.f16701a = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>(r1)
            r4.f16702b = r0
            R3.z$a r0 = new R3.z$a
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3)
            r4.f16703c = r0
            androidx.media3.exoplayer.drm.j$a r0 = new androidx.media3.exoplayer.drm.j$a
            r0.<init>()
            r4.f16704d = r0
            return
    }

    @Override // R3.InterfaceC1871v
    public final void a(R3.InterfaceC1871v.c r3) {
            r2 = this;
            android.os.Looper r0 = r2.f16705e
            r0.getClass()
            java.util.HashSet<R3.v$c> r0 = r2.f16702b
            boolean r1 = r0.isEmpty()
            r0.add(r3)
            if (r1 == 0) goto L13
            r2.q()
        L13:
            return
    }

    @Override // R3.InterfaceC1871v
    public final void c(R3.InterfaceC1871v.c r3, F3.C r4, J3.R0 r5) {
            r2 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = r2.f16705e
            if (r1 == 0) goto Ld
            if (r1 != r0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            goto Le
        Ld:
            r1 = 1
        Le:
            F3.m.n(r1)
            r2.f16707g = r5
            z3.M r5 = r2.f16706f
            java.util.ArrayList<R3.v$c> r1 = r2.f16701a
            r1.add(r3)
            android.os.Looper r1 = r2.f16705e
            if (r1 != 0) goto L29
            r2.f16705e = r0
            java.util.HashSet<R3.v$c> r5 = r2.f16702b
            r5.add(r3)
            r2.r(r4)
            return
        L29:
            if (r5 == 0) goto L31
            r2.a(r3)
            r3.a(r2, r5)
        L31:
            return
    }

    @Override // R3.InterfaceC1871v
    public final void d(R3.InterfaceC1871v.c r2) {
            r1 = this;
            java.util.ArrayList<R3.v$c> r0 = r1.f16701a
            r0.remove(r2)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1b
            r2 = 0
            r1.f16705e = r2
            r1.f16706f = r2
            r1.f16707g = r2
            java.util.HashSet<R3.v$c> r2 = r1.f16702b
            r2.clear()
            r1.t()
            return
        L1b:
            r1.m(r2)
            return
    }

    @Override // R3.InterfaceC1871v
    public final void e(android.os.Handler r2, androidx.media3.exoplayer.drm.j r3) {
            r1 = this;
            r2.getClass()
            androidx.media3.exoplayer.drm.j$a r1 = r1.f16704d
            r1.getClass()
            androidx.media3.exoplayer.drm.j$a$a r0 = new androidx.media3.exoplayer.drm.j$a$a
            r0.<init>()
            r0.f31944a = r2
            r0.f31945b = r3
            java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r1 = r1.f31943c
            r1.add(r0)
            return
    }

    @Override // R3.InterfaceC1871v
    public final void f(androidx.media3.exoplayer.drm.j r4) {
            r3 = this;
            androidx.media3.exoplayer.drm.j$a r3 = r3.f16704d
            java.util.concurrent.CopyOnWriteArrayList<androidx.media3.exoplayer.drm.j$a$a> r3 = r3.f31943c
            java.util.Iterator r0 = r3.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            androidx.media3.exoplayer.drm.j$a$a r1 = (androidx.media3.exoplayer.drm.j.a.C0376a) r1
            androidx.media3.exoplayer.drm.j r2 = r1.f31945b
            if (r2 != r4) goto L8
            r3.remove(r1)
            goto L8
        L1c:
            return
    }

    @Override // R3.InterfaceC1871v
    public final void m(R3.InterfaceC1871v.c r3) {
            r2 = this;
            java.util.HashSet<R3.v$c> r0 = r2.f16702b
            boolean r1 = r0.isEmpty()
            r0.remove(r3)
            if (r1 != 0) goto L14
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L14
            r2.p()
        L14:
            return
    }

    @Override // R3.InterfaceC1871v
    public final void n(R3.z r4) {
            r3 = this;
            R3.z$a r3 = r3.f16703c
            java.util.concurrent.CopyOnWriteArrayList<R3.z$a$a> r3 = r3.f16844c
            java.util.Iterator r0 = r3.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            R3.z$a$a r1 = (R3.z.a.C0185a) r1
            java.lang.Object r2 = r1.f16846b
            if (r2 != r4) goto L8
            r3.remove(r1)
            goto L8
        L1c:
            return
    }

    @Override // R3.InterfaceC1871v
    public final void o(android.os.Handler r2, R3.z r3) {
            r1 = this;
            r2.getClass()
            R3.z$a r1 = r1.f16703c
            r1.getClass()
            R3.z$a$a r0 = new R3.z$a$a
            r0.<init>()
            r0.f16845a = r2
            r0.f16846b = r3
            java.util.concurrent.CopyOnWriteArrayList<R3.z$a$a> r1 = r1.f16844c
            r1.add(r0)
            return
    }

    public void p() {
            r0 = this;
            return
    }

    public void q() {
            r0 = this;
            return
    }

    public abstract void r(F3.C r1);

    public final void s(p509z3.M r3) {
            r2 = this;
            r2.f16706f = r3
            java.util.ArrayList<R3.v$c> r0 = r2.f16701a
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L18
            java.lang.Object r1 = r0.next()
            R3.v$c r1 = (R3.InterfaceC1871v.c) r1
            r1.a(r2, r3)
            goto L8
        L18:
            return
    }

    public abstract void t();
}

package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m implements A3.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A3.l.a f209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A3.l.a f210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public A3.l.a f211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public A3.l.a f212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.nio.ByteBuffer f213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.nio.ByteBuffer f214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f215h;

    public m() {
            r1 = this;
            r1.<init>()
            java.nio.ByteBuffer r0 = A3.l.f201a
            r1.f213f = r0
            r1.f214g = r0
            A3.l$a r0 = A3.l.a.f202e
            r1.f211d = r0
            r1.f212e = r0
            r1.f209b = r0
            r1.f210c = r0
            return
    }

    @Override // A3.l
    public final A3.l.a a(A3.l.a r1) throws A3.l.c {
            r0 = this;
            r0.f211d = r1
            A3.l$a r1 = r0.d(r1)
            r0.f212e = r1
            boolean r1 = r0.isActive()
            if (r1 == 0) goto L11
            A3.l$a r0 = r0.f212e
            return r0
        L11:
            A3.l$a r0 = A3.l.a.f202e
            return r0
    }

    @Override // A3.l
    public final void c(A3.l.b r1) {
            r0 = this;
            java.nio.ByteBuffer r1 = A3.l.f201a
            r0.f214g = r1
            r1 = 0
            r0.f215h = r1
            A3.l$a r1 = r0.f211d
            r0.f209b = r1
            A3.l$a r1 = r0.f212e
            r0.f210c = r1
            r0.e()
            return
    }

    public abstract A3.l.a d(A3.l.a r1) throws A3.l.c;

    public void e() {
            r0 = this;
            return
    }

    public void f() {
            r0 = this;
            return
    }

    @Override // A3.l
    @java.lang.Deprecated
    public final void flush() {
            r1 = this;
            A3.l$b r0 = A3.l.b.f207b
            r1.c(r0)
            return
    }

    public void g() {
            r0 = this;
            return
    }

    @Override // A3.l
    public java.nio.ByteBuffer getOutput() {
            r2 = this;
            java.nio.ByteBuffer r0 = r2.f214g
            java.nio.ByteBuffer r1 = A3.l.f201a
            r2.f214g = r1
            return r0
    }

    public final java.nio.ByteBuffer h(int r2) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.f213f
            int r0 = r0.capacity()
            if (r0 >= r2) goto L17
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocateDirect(r2)
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r2 = r2.order(r0)
            r1.f213f = r2
            goto L1c
        L17:
            java.nio.ByteBuffer r2 = r1.f213f
            r2.clear()
        L1c:
            java.nio.ByteBuffer r2 = r1.f213f
            r1.f214g = r2
            return r2
    }

    @Override // A3.l
    public boolean isActive() {
            r1 = this;
            A3.l$a r1 = r1.f212e
            A3.l$a r0 = A3.l.a.f202e
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // A3.l
    public boolean isEnded() {
            r1 = this;
            boolean r0 = r1.f215h
            if (r0 == 0) goto Lc
            java.nio.ByteBuffer r1 = r1.f214g
            java.nio.ByteBuffer r0 = A3.l.f201a
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // A3.l
    public final void queueEndOfStream() {
            r1 = this;
            r0 = 1
            r1.f215h = r0
            r1.f()
            return
    }

    @Override // A3.l
    public final void reset() {
            r2 = this;
            java.nio.ByteBuffer r0 = A3.l.f201a
            r2.f214g = r0
            r1 = 0
            r2.f215h = r1
            r2.f213f = r0
            A3.l$a r0 = A3.l.a.f202e
            r2.f211d = r0
            r2.f212e = r0
            r2.f209b = r0
            r2.f210c = r0
            r2.g()
            return
    }
}

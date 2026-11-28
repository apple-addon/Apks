package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> implements Pg.b<T>, Pg.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J3.C1367y f68599c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p326pg.s f68600d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pg.a.InterfaceC0161a<T> f68601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Pg.b<T> f68602b;

    static {
            J3.y r0 = new J3.y
            r0.<init>()
            p326pg.t.f68599c = r0
            pg.s r0 = new pg.s
            r0.<init>()
            p326pg.t.f68600d = r0
            return
    }

    public t(J3.C1367y r1, Pg.b r2) {
            r0 = this;
            r0.<init>()
            r0.f68601a = r1
            r0.f68602b = r2
            return
    }

    public final void a(Pg.a.InterfaceC0161a<T> r4) {
            r3 = this;
            Pg.b<T> r0 = r3.f68602b
            pg.s r1 = p326pg.t.f68600d
            if (r0 == r1) goto La
            r4.d(r0)
            return
        La:
            monitor-enter(r3)
            Pg.b<T> r0 = r3.f68602b     // Catch: java.lang.Throwable -> L22
            if (r0 == r1) goto L11
            r1 = r0
            goto L1b
        L11:
            Pg.a$a<T> r1 = r3.f68601a     // Catch: java.lang.Throwable -> L22
            Od.h r2 = new Od.h     // Catch: java.lang.Throwable -> L22
            r2.<init>(r1, r4)     // Catch: java.lang.Throwable -> L22
            r3.f68601a = r2     // Catch: java.lang.Throwable -> L22
            r1 = 0
        L1b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L21
            r4.d(r0)
        L21:
            return
        L22:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            throw r4
    }

    @Override // Pg.b
    public final T get() {
            r0 = this;
            Pg.b<T> r0 = r0.f68602b
            java.lang.Object r0 = r0.get()
            return r0
    }
}

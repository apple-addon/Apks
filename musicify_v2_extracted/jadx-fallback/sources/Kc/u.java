package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u<Z> implements Kc.v<Z>, fd.a.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final fd.a.c f10933e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fd.d.a f10934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Kc.v<Z> f10935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10937d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements fd.a.b<Kc.u<?>> {
        @Override // fd.a.b
        public final Kc.u<?> a() {
                r0 = this;
                Kc.u r0 = new Kc.u
                r0.<init>()
                return r0
        }
    }

    static {
            Kc.u$a r0 = new Kc.u$a
            r0.<init>()
            r1 = 20
            fd.a$c r0 = p124fd.a.a(r1, r0)
            Kc.u.f10933e = r0
            return
    }

    public u() {
            r1 = this;
            r1.<init>()
            fd.d$a r0 = new fd.d$a
            r0.<init>()
            r1.f10934a = r0
            return
    }

    public final synchronized void a() {
            r2 = this;
            monitor-enter(r2)
            fd.d$a r0 = r2.f10934a     // Catch: java.lang.Throwable -> L15
            r0.a()     // Catch: java.lang.Throwable -> L15
            boolean r0 = r2.f10936c     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L19
            r0 = 0
            r2.f10936c = r0     // Catch: java.lang.Throwable -> L15
            boolean r0 = r2.f10937d     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L17
            r2.b()     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r0 = move-exception
            goto L21
        L17:
            monitor-exit(r2)
            return
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L15
            java.lang.String r1 = "Already unlocked"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L15
            throw r0     // Catch: java.lang.Throwable -> L15
        L21:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r0
    }

    @Override // Kc.v
    public final synchronized void b() {
            r1 = this;
            monitor-enter(r1)
            fd.d$a r0 = r1.f10934a     // Catch: java.lang.Throwable -> L1b
            r0.a()     // Catch: java.lang.Throwable -> L1b
            r0 = 1
            r1.f10937d = r0     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r1.f10936c     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L1d
            Kc.v<Z> r0 = r1.f10935b     // Catch: java.lang.Throwable -> L1b
            r0.b()     // Catch: java.lang.Throwable -> L1b
            r0 = 0
            r1.f10935b = r0     // Catch: java.lang.Throwable -> L1b
            fd.a$c r0 = Kc.u.f10933e     // Catch: java.lang.Throwable -> L1b
            r0.b(r1)     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r0 = move-exception
            goto L1f
        L1d:
            monitor-exit(r1)
            return
        L1f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1b
            throw r0
    }

    @Override // Kc.v
    public final java.lang.Class<Z> c() {
            r0 = this;
            Kc.v<Z> r0 = r0.f10935b
            java.lang.Class r0 = r0.c()
            return r0
    }

    @Override // fd.a.d
    public final fd.d.a e() {
            r0 = this;
            fd.d$a r0 = r0.f10934a
            return r0
    }

    @Override // Kc.v
    public final Z get() {
            r0 = this;
            Kc.v<Z> r0 = r0.f10935b
            java.lang.Object r0 = r0.get()
            return r0
    }

    @Override // Kc.v
    public final int getSize() {
            r0 = this;
            Kc.v<Z> r0 = r0.f10935b
            int r0 = r0.getSize()
            return r0
    }
}

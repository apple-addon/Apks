package p195j3;

/* JADX INFO: renamed from: j3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5088h implements p506z0.InterfaceC6983k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p195j3.G f60066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f60068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f60069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Qa.b f60070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C6965e f60071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Object f60072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f60073h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f60074j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Nj.C1709l f60075k;

    public C5088h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C5088h(p195j3.G r4) {
            r3 = this;
            Qa.b r0 = new Qa.b
            r1 = 6
            r0.<init>(r1)
            r3.<init>()
            r3.f60066a = r4
            r4 = 5
            r3.f60067b = r4
            r1 = 20
            r3.f60068c = r1
            r1 = 5000(0x1388, double:2.4703E-320)
            r3.f60069d = r1
            r3.f60070e = r0
            z0.e r0 = new z0.e
            Sb.w1 r1 = new Sb.w1
            r2 = 10
            r1.<init>(r3, r2)
            r0.<init>(r1)
            r3.f60071f = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.f60072g = r0
            r3.f60073h = r4
            return
    }

    public final void d() {
            r2 = this;
            java.lang.Object r0 = r2.f60072g
            monitor-enter(r0)
            Nj.l r2 = r2.f60075k     // Catch: java.lang.Throwable -> Ld
            if (r2 == 0) goto Lb
            r1 = 0
            r2.q(r1)     // Catch: java.lang.Throwable -> Ld
        Lb:
            monitor-exit(r0)
            return
        Ld:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p506z0.InterfaceC6983k0
    public final <R> java.lang.Object o(p308oi.l<? super java.lang.Long, ? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            r0 = this;
            z0.e r0 = r0.f60071f
            java.lang.Object r0 = r0.o(r1, r2)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}

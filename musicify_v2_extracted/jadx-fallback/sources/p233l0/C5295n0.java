package p233l0;

/* JADX INFO: renamed from: l0.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5295n0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p233l0.C5284i.c f63339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f63340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63341c;

    public /* synthetic */ C5295n0(int r1, int r2, p233l0.C5284i.c r3) {
            r0 = this;
            r0.<init>()
            r0.f63339a = r3
            r0.f63340b = r1
            r0.f63341c = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            k0.a r7 = (p213k0.a) r7
            l0.E0 r0 = r7.f61730b
            int r0 = r0.length()
            r1 = 0
            long r0 = Nj.C1727u0.d(r1, r0)
            l0.i$c r2 = r6.f63339a
            long r0 = r2.c(r0)
            int r3 = p507z1.W.g(r0)
            int r4 = p507z1.W.f(r0)
            int r5 = r6.f63340b
            if (r5 >= r3) goto L20
            goto L21
        L20:
            r3 = r5
        L21:
            if (r3 <= r4) goto L24
            goto L25
        L24:
            r4 = r3
        L25:
            int r3 = p507z1.W.g(r0)
            int r0 = p507z1.W.f(r0)
            int r6 = r6.f63341c
            if (r6 >= r3) goto L32
            goto L33
        L32:
            r3 = r6
        L33:
            if (r3 <= r0) goto L36
            goto L37
        L36:
            r0 = r3
        L37:
            long r0 = Nj.C1727u0.d(r4, r0)
            long r0 = r2.b(r0)
            r7.f(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}

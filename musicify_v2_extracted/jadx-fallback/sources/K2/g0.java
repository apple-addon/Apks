package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.G f9995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K2.H f9996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pj.c f9997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E1.S f9998d;

    public g0(Nj.G r3, K2.F r4, K2.G r5, K2.H r6) {
            r2 = this;
            java.lang.String r0 = "onUndeliveredElement"
            kotlin.jvm.internal.l.g(r5, r0)
            r2.<init>()
            r2.f9995a = r3
            r2.f9996b = r6
            r6 = 6
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            Pj.c r6 = Pj.k.a(r0, r6, r1)
            r2.f9997c = r6
            E1.S r6 = new E1.S
            r6.<init>()
            r2.f9998d = r6
            ei.e r3 = r3.getCoroutineContext()
            Nj.r0$a r6 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r3 = r3.get(r6)
            Nj.r0 r3 = (Nj.InterfaceC1721r0) r3
            if (r3 == 0) goto L34
            K2.e0 r6 = new K2.e0
            r6.<init>(r4, r2, r5)
            r3.G(r6)
        L34:
            return
    }
}

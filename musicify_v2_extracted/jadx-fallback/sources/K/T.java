package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, O0.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.D3 f9546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f9548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f9549d;

    public T(p446w0.D3 r1, boolean r2, p308oi.a r3, p308oi.a r4) {
            r0 = this;
            r0.<init>()
            r0.f9546a = r1
            r0.f9547b = r2
            r0.f9548c = r3
            r0.f9549d = r4
            return
    }

    @Override // p308oi.q
    public final O0.i invoke(O0.i r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r7 = this;
            O0.i r8 = (O0.i) r8
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            r8 = -1525724089(0xffffffffa50f4c47, float:-1.2429117E-16)
            r9.P(r8)
            java.lang.Object r8 = r9.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r10) goto L1b
            Q.l r8 = H4.b.b(r9)
        L1b:
            r1 = r8
            Q.k r1 = (Q.k) r1
            O0.i$a r8 = O0.i.a.f14365a
            w0.D3 r10 = r7.f9546a
            O0.i r8 = K.E0.a(r8, r1, r10)
            K.Y r0 = new K.Y
            boolean r4 = r7.f9547b
            oi.a r5 = r7.f9548c
            r2 = 0
            r3 = 0
            oi.a r6 = r7.f9549d
            r0.<init>(r1, r2, r3, r4, r5, r6)
            O0.i r7 = r8.d1(r0)
            r9.J()
            return r7
    }
}

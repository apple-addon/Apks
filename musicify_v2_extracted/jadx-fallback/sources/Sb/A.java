package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f19325b;

    public A(p308oi.a r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f19324a = r2
            r0.f19325b = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r7 = r7 & 3
            r8 = 2
            if (r7 != r8) goto L19
            boolean r7 = r4.j()
            if (r7 != 0) goto L15
            goto L19
        L15:
            r4.I()
            goto L46
        L19:
            r7 = 2020509589(0x786e8795, float:1.9351822E34)
            r4.P(r7)
            oi.a<kotlin.Unit> r7 = r6.f19325b
            boolean r8 = r4.O(r7)
            java.lang.Object r0 = r4.A()
            if (r8 != 0) goto L2f
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r8) goto L38
        L2f:
            Sb.z r0 = new Sb.z
            r8 = 0
            r0.<init>(r8, r7)
            r4.t(r0)
        L38:
            r3 = r0
            oi.a r3 = (p308oi.a) r3
            r4.J()
            r1 = 0
            r5 = 0
            boolean r0 = r6.f19324a
            Sb.E.b(r0, r1, r3, r4, r5)
        L46:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}

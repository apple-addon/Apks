package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.Object> f68470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Object, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f68471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O1.f f68472c;

    public b0(java.util.List r1, p308oi.q r2, O1.f r3) {
            r0 = this;
            r0.<init>()
            r0.f68470a = r1
            r0.f68471b = r2
            r0.f68472c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r4 = this;
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r6 = r6 & 3
            r0 = 2
            if (r6 != r0) goto L18
            boolean r6 = r5.j()
            if (r6 != 0) goto L14
            goto L18
        L14:
            r5.I()
            goto L50
        L18:
            X2.s$a r6 = X2.s.a.f25535a
            r0 = -1935982165(0xffffffff8c9b41ab, float:-2.3921054E-31)
            r5.P(r0)
            java.util.List<java.lang.Object> r0 = r4.f68470a
            boolean r1 = r5.C(r0)
            oi.q<java.lang.Object, z0.n, java.lang.Integer, kotlin.Unit> r2 = r4.f68471b
            boolean r3 = r5.O(r2)
            r1 = r1 | r3
            O1.f r4 = r4.f68472c
            boolean r3 = r5.O(r4)
            r1 = r1 | r3
            java.lang.Object r3 = r5.A()
            if (r1 != 0) goto L3e
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r1) goto L46
        L3e:
            pc.Y r3 = new pc.Y
            r3.<init>(r0, r2, r4)
            r5.t(r3)
        L46:
            oi.l r3 = (p308oi.l) r3
            r5.J()
            r4 = 0
            r0 = 6
            p027b3.t.a(r6, r4, r3, r5, r0)
        L50:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}

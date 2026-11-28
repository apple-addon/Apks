package p322pc;

/* JADX INFO: renamed from: pc.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5701e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f68486b;

    public C5701e(java.lang.String r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f68485a = r1
            r0.f68486b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L4c
        L19:
            X2.a r0 = new X2.a
            r9 = 2131232356(0x7f080664, float:1.8080819E38)
            r0.<init>(r9)
            X2.s$a r9 = X2.s.a.f25535a
            float r10 = r8.f68486b
            r1 = 1058642330(0x3f19999a, float:0.6)
            float r10 = r10 * r1
            X2.s r2 = p135g3.B.e(r9, r10)
            z0.E1 r9 = X2.j.f25520e
            java.lang.Object r9 = r5.y(r9)
            f3.a r9 = (p114f3.a) r9
            m3.a r9 = r9.f57861r
            X2.f r4 = new X2.f
            X2.F r10 = new X2.F
            r10.<init>(r9)
            r4.<init>(r10)
            java.lang.String r1 = r8.f68485a
            r6 = 32768(0x8000, float:4.5918E-41)
            r7 = 8
            r3 = 0
            X2.D.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L4c:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

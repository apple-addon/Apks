package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f80368a;

    public H(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f80368a = r1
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
            goto L4b
        L19:
            O0.i$a r2 = O0.i.a.f14365a
            r9 = -1429444823(0xffffffffaacc6729, float:-3.630926E-13)
            r5.P(r9)
            r9 = 2131231945(0x7f0804c9, float:1.8079985E38)
            r10 = 54
            b1.d r0 = p411u1.f.b(r9, r5, r10)
            r5.J()
            boolean r8 = r8.f80368a
            if (r8 == 0) goto L35
            long r8 = V0.C2558y.f23304b
        L33:
            r3 = r8
            goto L3f
        L35:
            long r8 = p036bc.h.f35738J
            r10 = 1058642330(0x3f19999a, float:0.6)
            long r8 = V0.C2558y.b(r8, r10)
            goto L33
        L3f:
            r8 = 2132019199(0x7f1407ff, float:1.9676726E38)
            java.lang.String r1 = O1.q.s(r5, r8)
            r6 = 0
            r7 = 0
            p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
        L4b:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}

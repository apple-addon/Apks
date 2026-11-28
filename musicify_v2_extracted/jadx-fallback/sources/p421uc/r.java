package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p254m3.a f76675c;

    public r(int r1, java.lang.String r2, p254m3.a r3) {
            r0 = this;
            r0.<init>()
            r0.f76673a = r1
            r0.f76674b = r2
            r0.f76675c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r8 = r8 & 3
            r9 = 2
            if (r8 != r9) goto L19
            boolean r8 = r4.j()
            if (r8 != 0) goto L15
            goto L19
        L15:
            r4.I()
            goto L3a
        L19:
            X2.s$a r8 = X2.s.a.f25535a
            X2.s r0 = p135g3.B.h(r8)
            uc.q r8 = new uc.q
            m3.a r9 = r7.f76675c
            java.lang.String r1 = r7.f76674b
            int r7 = r7.f76673a
            r8.<init>(r7, r1, r9)
            r7 = -232265883(0xfffffffff227e765, float:-3.325679E30)
            r9 = 1
            H0.h r3 = H0.i.c(r7, r9, r8, r4)
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 2
            r1 = 0
            r2 = 1
            p135g3.y.a(r0, r1, r2, r3, r4, r5, r6)
        L3a:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}

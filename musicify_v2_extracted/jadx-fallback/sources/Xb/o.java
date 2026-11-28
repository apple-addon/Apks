package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f26283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p507z1.Q, java.lang.String> f26285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f26286e;

    public o(java.lang.String r1, p507z1.X r2, int r3, p308oi.l r4, H0.h r5) {
            r0 = this;
            r0.<init>()
            r0.f26282a = r1
            r0.f26283b = r2
            r0.f26284c = r3
            r0.f26285d = r4
            r0.f26286e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2095v r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r9 = this;
            S.v r10 = (S.InterfaceC2095v) r10
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            java.lang.String r0 = "$this$BoxWithConstraints"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = r12 & 6
            r1 = 2
            if (r0 != 0) goto L1e
            boolean r0 = r11.O(r10)
            if (r0 == 0) goto L1c
            r0 = 4
            goto L1d
        L1c:
            r0 = r1
        L1d:
            r12 = r12 | r0
        L1e:
            r12 = r12 & 19
            r0 = 18
            if (r12 != r0) goto L2f
            boolean r12 = r11.j()
            if (r12 != 0) goto L2b
            goto L2f
        L2b:
            r11.I()
            goto L9a
        L2f:
            z1.T r2 = p507z1.U.a(r11)
            long r3 = r10.c()
            r12 = 759608427(0x2d46b46b, float:1.1295058E-11)
            r11.P(r12)
            java.lang.String r12 = r9.f26282a
            boolean r12 = r11.O(r12)
            z1.X r0 = r9.f26283b
            boolean r0 = r11.O(r0)
            r12 = r12 | r0
            boolean r0 = r11.f(r3)
            r12 = r12 | r0
            int r0 = r9.f26284c
            boolean r0 = r11.e(r0)
            r12 = r12 | r0
            boolean r0 = r11.e(r1)
            r12 = r12 | r0
            oi.l<z1.Q, java.lang.String> r0 = r9.f26285d
            boolean r1 = r11.O(r0)
            r12 = r12 | r1
            boolean r1 = r11.O(r2)
            r12 = r12 | r1
            java.lang.Object r1 = r11.A()
            if (r12 != 0) goto L71
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r12) goto L8b
        L71:
            long r6 = r10.c()
            int r5 = r9.f26284c
            r8 = 968(0x3c8, float:1.356E-42)
            java.lang.String r3 = r9.f26282a
            z1.X r4 = r9.f26283b
            z1.Q r10 = p507z1.T.a(r2, r3, r4, r5, r6, r8)
            java.lang.Object r10 = r0.invoke(r10)
            r1 = r10
            java.lang.String r1 = (java.lang.String) r1
            r11.t(r1)
        L8b:
            java.lang.String r1 = (java.lang.String) r1
            r11.J()
            r10 = 0
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            H0.h r9 = r9.f26286e
            r9.invoke(r1, r11, r10)
        L9a:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}

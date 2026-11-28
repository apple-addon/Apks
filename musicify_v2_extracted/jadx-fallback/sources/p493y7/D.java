package p493y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements p308oi.r<H.InterfaceC1175m, java.lang.Boolean, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sb.C2332z5 f84900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f84901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D7.t f84902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f84903d;

    public D(Sb.C2332z5 r1, boolean r2, D7.t r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f84900a = r1
            r0.f84901b = r2
            r0.f84902c = r3
            r0.f84903d = r4
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(H.InterfaceC1175m r9, java.lang.Boolean r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r8 = this;
            H.m r9 = (H.InterfaceC1175m) r9
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            r5 = r11
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r12 = (java.lang.Number) r12
            r12.intValue()
            java.lang.String r11 = "$this$AnimatedContent"
            kotlin.jvm.internal.l.g(r9, r11)
            boolean r9 = r8.f84901b
            Sb.z5 r11 = r8.f84900a
            r12 = 0
            if (r10 == 0) goto L30
            r8 = -2075219013(0xffffffff844eabbb, float:-2.4294038E-36)
            r5.P(r8)
            bc.s r8 = r11.f20615e
            long r8 = r8.a(r9)
            Sb.M0.a(r8, r5, r12)
            r5.J()
            goto La2
        L30:
            r10 = -2075097741(0xffffffff84508573, float:-2.451156E-36)
            r5.P(r10)
            D7.t r10 = r8.f84902c
            boolean r0 = r10 instanceof D7.t.b
            if (r0 == 0) goto L44
            D7.t$b r10 = (D7.t.b) r10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
        L42:
            r1 = r10
            goto L53
        L44:
            boolean r12 = r10 instanceof D7.t.c
            if (r12 == 0) goto L4d
            D7.t$c r10 = (D7.t.c) r10
            java.lang.Integer r10 = r10.f2745a
            goto L42
        L4d:
            boolean r10 = r10 instanceof D7.t.a
            if (r10 == 0) goto La5
            r10 = 0
            goto L42
        L53:
            boolean r8 = r8.f84903d
            if (r8 == 0) goto L5f
            bc.s r10 = r11.f20611a
            long r9 = r10.a(r9)
        L5d:
            r2 = r9
            goto L66
        L5f:
            bc.s r10 = r11.f20615e
            long r9 = r10.a(r9)
            goto L5d
        L66:
            if (r8 == 0) goto L81
            r8 = -2074469712(0xffffffff845a1ab0, float:-2.5638031E-36)
            r5.P(r8)
            z0.E1 r8 = Rb.n.f17010e
            java.lang.Object r8 = r5.y(r8)
            bc.g r8 = (p036bc.g) r8
            g8.a r8 = r8.f35710n
            z1.X r8 = r8.d(r5)
            r5.J()
        L7f:
            r4 = r8
            goto L99
        L81:
            r8 = -2074362607(0xffffffff845bbd11, float:-2.5830141E-36)
            r5.P(r8)
            z0.E1 r8 = Rb.n.f17010e
            java.lang.Object r8 = r5.y(r8)
            bc.g r8 = (p036bc.g) r8
            g8.a r8 = r8.f35713q
            z1.X r8 = r8.d(r5)
            r5.J()
            goto L7f
        L99:
            r0 = 0
            r6 = 0
            r7 = 1
            Vb.J0.b(r0, r1, r2, r4, r5, r6, r7)
            r5.J()
        La2:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La5:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
    }
}

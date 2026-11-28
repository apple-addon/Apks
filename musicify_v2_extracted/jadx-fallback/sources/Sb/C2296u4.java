package Sb;

/* JADX INFO: renamed from: Sb.u4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2296u4 implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sb.C2241m4 f20501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.G f20502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.C1768p<Sb.C4> f20503c;

    public C2296u4(Sb.C2241m4 r1, Nj.G r2, O.C1768p<Sb.C4> r3) {
            r0 = this;
            r0.<init>()
            r0.f20501a = r1
            r0.f20502b = r2
            r0.f20503c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(H.U r10, p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
            r9 = this;
            H.U r10 = (H.U) r10
            r6 = r11
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r12 = (java.lang.Number) r12
            r12.intValue()
            java.lang.String r11 = "$this$AnimatedVisibility"
            kotlin.jvm.internal.l.g(r10, r11)
            O0.i$a r10 = O0.i.a.f14365a
            Sb.m4 r11 = r9.f20501a
            long r0 = r11.f20318c
            V0.a0$a r12 = V0.a0.f23213a
            O0.i r10 = K.C1565w.b(r10, r0, r12)
            float r12 = r11.f20319d
            O0.i r1 = S.C2062f1.s(r10, r12)
            r10 = 1707623945(0x65c84609, float:1.1822065E23)
            r6.P(r10)
            Nj.G r10 = r9.f20502b
            boolean r12 = r6.C(r10)
            O.p<Sb.C4> r9 = r9.f20503c
            boolean r0 = r6.O(r9)
            r12 = r12 | r0
            boolean r0 = r6.O(r11)
            r12 = r12 | r0
            java.lang.Object r0 = r6.A()
            if (r12 != 0) goto L43
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r12) goto L4c
        L43:
            Sb.r4 r0 = new Sb.r4
            r12 = 0
            r0.<init>(r10, r11, r9, r12)
            r6.t(r0)
        L4c:
            oi.a r0 = (p308oi.a) r0
            r6.J()
            Sb.t4 r9 = new Sb.t4
            r10 = 0
            r9.<init>(r11, r10)
            r10 = 887515317(0x34e668b5, float:4.2917023E-7)
            r11 = 1
            H0.h r5 = H0.i.c(r10, r11, r9, r6)
            r7 = 1572864(0x180000, float:2.204052E-39)
            r8 = 60
            r2 = 0
            r3 = 0
            r4 = 0
            p446w0.N1.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}

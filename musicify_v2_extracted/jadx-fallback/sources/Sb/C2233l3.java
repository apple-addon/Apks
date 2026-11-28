package Sb;

/* JADX INFO: renamed from: Sb.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2233l3 implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20307b;

    public C2233l3(int r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f20306a = r1
            r0.f20307b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2050b1 r28, p506z0.InterfaceC6988n r29, java.lang.Integer r30) {
            r27 = this;
            r0 = r27
            r1 = r28
            S.b1 r1 = (S.InterfaceC2050b1) r1
            r7 = r29
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            r2 = r30
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$OutlinedButton"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L28
            boolean r1 = r7.j()
            if (r1 != 0) goto L24
            goto L28
        L24:
            r7.I()
            goto L86
        L28:
            r1 = -1491224793(0xffffffffa71db727, float:-2.1887414E-15)
            r7.P(r1)
            r1 = -1
            int r2 = r0.f20306a
            if (r2 == r1) goto L4f
            O0.i$a r8 = O0.i.a.f14365a
            float r11 = Sb.C2247n3.f20336c
            r9 = 0
            r13 = 11
            r10 = 0
            r12 = 0
            O0.i r4 = S.O0.j(r8, r9, r10, r11, r12, r13)
            r1 = 6
            b1.d r2 = p411u1.f.b(r2, r7, r1)
            r8 = 432(0x1b0, float:6.05E-43)
            r9 = 8
            r3 = 0
            r5 = 0
            p446w0.R1.c(r2, r3, r4, r5, r7, r8, r9)
        L4f:
            r7.J()
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r7.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35710n
            z1.X r22 = r1.d(r7)
            r25 = 0
            r26 = 131070(0x1fffe, float:1.83668E-40)
            java.lang.String r2 = r0.f20307b
            r3 = 0
            r4 = 0
            r23 = r7
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L86:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

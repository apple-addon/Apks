package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M1 implements p308oi.q<p507z1.X, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19635a;

    public M1(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f19635a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p507z1.X r26, p506z0.InterfaceC6988n r27, java.lang.Integer r28) {
            r25 = this;
            r0 = r26
            z1.X r0 = (p507z1.X) r0
            r1 = r27
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r28
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "style"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = r2 & 6
            if (r3 != 0) goto L23
            boolean r3 = r1.O(r0)
            if (r3 == 0) goto L21
            r3 = 4
            goto L22
        L21:
            r3 = 2
        L22:
            r2 = r2 | r3
        L23:
            r3 = r2 & 19
            r4 = 18
            if (r3 != r4) goto L34
            boolean r3 = r1.j()
            if (r3 != 0) goto L30
            goto L34
        L30:
            r1.I()
            goto L6b
        L34:
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.l
            int r2 = r2 << 21
            r5 = 29360128(0x1c00000, float:7.052966E-38)
            r23 = r2 & r5
            r18 = 0
            r24 = 131066(0x1fffa, float:1.83663E-40)
            r2 = r25
            java.lang.String r2 = r2.f19635a
            r21 = r1
            r1 = 0
            r20 = r0
            r0 = r2
            r2 = r3
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L6b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

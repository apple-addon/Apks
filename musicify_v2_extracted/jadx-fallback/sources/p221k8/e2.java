package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62351a;

    public e2(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f62351a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2050b1 r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
            r26 = this;
            r0 = r27
            S.b1 r0 = (S.InterfaceC2050b1) r0
            r6 = r28
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r1 = r29
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r2 = "$this$Button"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = r1 & 6
            if (r2 != 0) goto L23
            boolean r2 = r6.O(r0)
            if (r2 == 0) goto L21
            r2 = 4
            goto L22
        L21:
            r2 = 2
        L22:
            r1 = r1 | r2
        L23:
            r1 = r1 & 19
            r2 = 18
            if (r1 != r2) goto L34
            boolean r1 = r6.j()
            if (r1 != 0) goto L30
            goto L34
        L30:
            r6.I()
            goto L95
        L34:
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = r0.a(r1, r3, r2)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r1 = r6.y(r0)
            bc.a r1 = (p036bc.a) r1
            long r3 = r1.f35667z
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r6.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.f35717u
            z1.X r21 = r1.d(r6)
            r1 = r26
            java.lang.String r1 = r1.f62351a
            r24 = 0
            r25 = 131064(0x1fff8, float:1.8366E-40)
            r22 = r6
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r6 = r22
            r1 = 2131231663(0x7f0803af, float:1.8079413E38)
            r2 = 54
            b1.d r1 = p411u1.f.b(r1, r6, r2)
            java.lang.Object r0 = r6.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r4 = r0.f35667z
            r7 = 48
            r8 = 4
            r2 = 0
            r3 = 0
            p446w0.R1.c(r1, r2, r3, r4, r6, r7, r8)
        L95:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

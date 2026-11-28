package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f78676b;

    public /* synthetic */ V0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f78675a = r2
            r0.f78676b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r27, java.lang.Object r28) {
            r26 = this;
            r0 = r26
            int r1 = r0.f78675a
            switch(r1) {
                case 0: goto L55;
                default: goto L7;
            }
        L7:
            r8 = r27
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r1 = r28
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            r4 = 1
            if (r2 == r3) goto L1b
            r2 = r4
            goto L1c
        L1b:
            r2 = 0
        L1c:
            r1 = r1 & r4
            boolean r1 = r8.s(r1, r2)
            if (r1 == 0) goto L4f
            java.lang.Object r0 = r0.f78676b
            w0.N4 r0 = (p446w0.N4) r0
            boolean r1 = r8.O(r0)
            java.lang.Object r2 = r8.A()
            if (r1 != 0) goto L35
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L3f
        L35:
            Ck.V r2 = new Ck.V
            r1 = 10
            r2.<init>(r0, r1)
            r8.t(r2)
        L3f:
            oi.a r2 = (p308oi.a) r2
            H0.h r7 = p446w0.C6512v0.f79863a
            r9 = 1572864(0x180000, float:2.204052E-39)
            r10 = 62
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            p446w0.N1.b(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L52
        L4f:
            r8.I()
        L52:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L55:
            r1 = r27
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r28
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = r2 & 3
            r4 = 2
            r5 = 1
            if (r3 == r4) goto L69
            r3 = r5
            goto L6a
        L69:
            r3 = 0
        L6a:
            r2 = r2 & r5
            boolean r2 = r1.s(r2, r3)
            if (r2 == 0) goto L9d
            r24 = 0
            r25 = 262142(0x3fffe, float:3.67339E-40)
            java.lang.Object r0 = r0.f78676b
            java.lang.String r0 = (java.lang.String) r0
            r2 = 0
            r3 = 0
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
            r21 = 0
            r23 = 0
            r22 = r1
            r1 = r0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            goto La2
        L9d:
            r22 = r1
            r22.I()
        La2:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

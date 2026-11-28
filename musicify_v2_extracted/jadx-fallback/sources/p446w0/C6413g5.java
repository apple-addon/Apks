package p446w0;

/* JADX INFO: renamed from: w0.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6413g5 implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f79171a;

    public C6413g5(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f79171a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2050b1 r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
            r26 = this;
            r0 = r27
            S.b1 r0 = (S.InterfaceC2050b1) r0
            r0 = r28
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r1 = r29
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 17
            r3 = 16
            r4 = 1
            if (r2 == r3) goto L19
            r2 = r4
            goto L1a
        L19:
            r2 = 0
        L1a:
            r1 = r1 & r4
            boolean r1 = r0.s(r1, r2)
            if (r1 == 0) goto L4c
            r1 = r26
            java.lang.String r1 = r1.f79171a
            r24 = 0
            r25 = 262142(0x3fffe, float:3.67339E-40)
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
            r22 = r0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            goto L51
        L4c:
            r22 = r0
            r22.I()
        L51:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

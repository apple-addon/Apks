package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f26251b;

    public j(java.lang.String r1, p507z1.X r2) {
            r0 = this;
            r0.<init>()
            r0.f26250a = r1
            r0.f26251b = r2
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r27, java.lang.Integer r28) {
            r26 = this;
            r0 = r26
            r21 = r27
            z0.n r21 = (p506z0.InterfaceC6988n) r21
            r1 = r28
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1e
            boolean r1 = r21.j()
            if (r1 != 0) goto L1a
            goto L1e
        L1a:
            r21.I()
            goto L5d
        L1e:
            r23 = 0
            r24 = 131070(0x1fffe, float:1.83668E-40)
            java.lang.String r1 = r0.f26250a
            r2 = r1
            r1 = 0
            r4 = r2
            r2 = 0
            r6 = r4
            r4 = 0
            r7 = r6
            r6 = 0
            r8 = r7
            r7 = 0
            r9 = r8
            r8 = 0
            r11 = r9
            r9 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r15 = r13
            r13 = 0
            r16 = r15
            r15 = 0
            r17 = r16
            r16 = 0
            r18 = r17
            r17 = 0
            r19 = r18
            r18 = 0
            r20 = r19
            r19 = 0
            z1.X r0 = r0.f26251b
            r22 = 0
            r25 = r20
            r20 = r0
            r0 = r25
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L5d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

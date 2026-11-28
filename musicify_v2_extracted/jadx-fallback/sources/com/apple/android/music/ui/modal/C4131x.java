package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4131x implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51050b;

    public /* synthetic */ C4131x(java.lang.String r1, int r2) {
            r0 = this;
            r0.f51049a = r2
            r0.f51050b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r28, java.lang.Object r29) {
            r27 = this;
            r0 = r27
            int r1 = r0.f51049a
            switch(r1) {
                case 0: goto L5d;
                default: goto L7;
            }
        L7:
            r1 = r28
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto L23
            boolean r2 = r1.j()
            if (r2 != 0) goto L1f
            goto L23
        L1f:
            r1.I()
            goto L5a
        L23:
            java.lang.String r2 = r0.f51050b
            if (r2 != 0) goto L28
            goto L5a
        L28:
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r1.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35705h
            z1.X r22 = r0.d(r1)
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110590(0x1affe, float:1.5497E-40)
            r3 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 2
            r20 = 0
            r21 = 0
            r24 = 0
            r23 = r1
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L5a:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L5d:
            r1 = r28
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto L79
            boolean r2 = r1.j()
            if (r2 != 0) goto L75
            goto L79
        L75:
            r1.I()
            goto Lb1
        L79:
            java.lang.String r0 = r0.f51050b
            if (r0 != 0) goto L7e
            goto Lb1
        L7e:
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r1.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35705h
            z1.X r21 = r2.d(r1)
            r24 = 24960(0x6180, float:3.4976E-41)
            r25 = 110590(0x1affe, float:1.5497E-40)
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
            r16 = 2
            r17 = 0
            r18 = 2
            r19 = 0
            r20 = 0
            r23 = 0
            r22 = r1
            r1 = r0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f50983a;

    public n1(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f50983a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
            r25 = this;
            r21 = r26
            z0.n r21 = (p506z0.InterfaceC6988n) r21
            r0 = r27
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & 3
            r1 = 2
            if (r0 != r1) goto L1c
            boolean r0 = r21.j()
            if (r0 != 0) goto L18
            goto L1c
        L18:
            r21.I()
            goto L43
        L1c:
            r23 = 0
            r24 = 262142(0x3fffe, float:3.67339E-40)
            r0 = r25
            java.lang.String r0 = r0.f50983a
            r1 = 0
            r2 = 0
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
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
        L43:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

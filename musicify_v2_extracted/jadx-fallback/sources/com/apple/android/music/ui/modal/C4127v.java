package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4127v implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f51027a;

    public C4127v(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f51027a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2050b1 r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
            r26 = this;
            r0 = r27
            S.b1 r0 = (S.InterfaceC2050b1) r0
            r22 = r28
            z0.n r22 = (p506z0.InterfaceC6988n) r22
            r1 = r29
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r2 = "$this$TextButton"
            kotlin.jvm.internal.l.g(r0, r2)
            r0 = r1 & 17
            r1 = 16
            if (r0 != r1) goto L21
            boolean r0 = r22.j()
            if (r0 != 0) goto L24
        L21:
            r0 = r26
            goto L28
        L24:
            r22.I()
            goto L5f
        L28:
            android.content.Context r0 = r0.f51027a
            r1 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            K1.h r13 = new K1.h
            r0 = 3
            r13.<init>(r0)
            r24 = 0
            r25 = 261118(0x3fbfe, float:3.65904E-40)
            r2 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
        L5f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}

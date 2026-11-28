package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4101h0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50914c;

    public /* synthetic */ C4101h0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f50912a = r2
            r0.f50913b = r1
            r0.f50914c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.f50912a
            switch(r0) {
                case 0: goto L36;
                default: goto L5;
            }
        L5:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r0 = r6 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L16
            r0 = r3
            goto L17
        L16:
            r0 = r2
        L17:
            r6 = r6 & r3
            boolean r6 = r5.s(r6, r0)
            if (r6 == 0) goto L30
            java.lang.Object r6 = r4.f50914c
            q0.B0 r6 = (p331q0.B0) r6
            q0.N0 r6 = r6.f68930a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r4 = r4.f50913b
            H0.h r4 = (H0.h) r4
            r4.invoke(r6, r5, r0)
            goto L33
        L30:
            r5.I()
        L33:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L36:
            xh.Q r5 = (p482xh.Q) r5
            com.apple.android.music.ui.modal.u0 r6 = (com.apple.android.music.ui.modal.EnumC4126u0) r6
            java.lang.String r0 = "$this$rememberBottomSheetState"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            java.lang.Object r5 = r4.f50913b
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L55
            goto L6a
        L55:
            java.lang.Object r4 = r4.f50914c
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L6c
            com.apple.android.music.ui.modal.u0 r4 = com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED
            if (r6 != r4) goto L6a
            goto L6c
        L6a:
            r4 = 0
            goto L6d
        L6c:
            r4 = 1
        L6d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
    }
}

package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f50108b;

    public /* synthetic */ f(int r1, p308oi.a r2) {
            r0 = this;
            r0.f50107a = r1
            r0.f50108b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
            r11 = this;
            int r0 = r11.f50107a
            switch(r0) {
                case 0: goto L3c;
                default: goto L5;
            }
        L5:
            r8 = r12
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r13 = (java.lang.Number) r13
            int r12 = r13.intValue()
            r12 = r12 & 3
            r13 = 2
            if (r12 != r13) goto L1e
            boolean r12 = r8.j()
            if (r12 != 0) goto L1a
            goto L1e
        L1a:
            r8.I()
            goto L39
        L1e:
            com.apple.android.music.ui.modal.m1 r12 = new com.apple.android.music.ui.modal.m1
            r12.<init>()
            r13 = -958318425(0xffffffffc6e138a7, float:-28828.326)
            r0 = 1
            H0.h r7 = H0.i.c(r13, r0, r12, r8)
            r9 = 805306368(0x30000000, float:4.656613E-10)
            r10 = 510(0x1fe, float:7.15E-43)
            oi.a r1 = r11.f50108b
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            p446w0.L.c(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L39:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L3c:
            r6 = r12
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r13 = (java.lang.Number) r13
            int r12 = r13.intValue()
            r12 = r12 & 3
            r13 = 2
            if (r12 != r13) goto L55
            boolean r12 = r6.j()
            if (r12 != 0) goto L51
            goto L55
        L51:
            r6.I()
            goto L68
        L55:
            r12 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r0 = O1.q.s(r6, r12)
            r7 = 0
            r8 = 28
            oi.a r1 = r11.f50108b
            r2 = 0
            r3 = 0
            r5 = 0
            p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
        L68:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}

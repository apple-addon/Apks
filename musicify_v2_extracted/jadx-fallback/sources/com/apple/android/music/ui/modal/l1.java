package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50958c;

    public /* synthetic */ l1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f50956a = r2
            r0.f50957b = r1
            r0.f50958c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            int r0 = r10.f50956a
            switch(r0) {
                case 0: goto L38;
                default: goto L5;
            }
        L5:
            r6 = r11
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            r12 = r11 & 3
            r0 = 2
            r1 = 1
            if (r12 == r0) goto L16
            r12 = r1
            goto L17
        L16:
            r12 = 0
        L17:
            r11 = r11 & r1
            boolean r11 = r6.s(r11, r12)
            if (r11 == 0) goto L32
            r3 = 0
            r4 = 0
            java.lang.Object r11 = r10.f50957b
            r1 = r11
            b1.d r1 = (p025b1.d) r1
            java.lang.Object r10 = r10.f50958c
            r2 = r10
            java.lang.String r2 = (java.lang.String) r2
            r7 = 0
            r8 = 12
            p446w0.R1.c(r1, r2, r3, r4, r6, r7, r8)
            goto L35
        L32:
            r6.I()
        L35:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L38:
            r7 = r11
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            r11 = r11 & 3
            r12 = 2
            if (r11 != r12) goto L51
            boolean r11 = r7.j()
            if (r11 != 0) goto L4d
            goto L51
        L4d:
            r7.I()
            goto L99
        L51:
            r11 = -269046971(0xffffffffeff6ab45, float:-1.5268073E29)
            r7.P(r11)
            java.lang.Object r11 = r10.f50957b
            oi.l r11 = (p308oi.l) r11
            boolean r12 = r7.O(r11)
            java.lang.Object r10 = r10.f50958c
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            boolean r0 = r7.O(r10)
            r12 = r12 | r0
            java.lang.Object r0 = r7.A()
            if (r12 != 0) goto L72
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r12) goto L7b
        L72:
            K.x r0 = new K.x
            r12 = 2
            r0.<init>(r11, r12, r10)
            r7.t(r0)
        L7b:
            oi.a r0 = (p308oi.a) r0
            r7.J()
            com.apple.android.music.ui.modal.k1 r10 = new com.apple.android.music.ui.modal.k1
            r10.<init>()
            r11 = 1812886249(0x6c0e72e9, float:6.8884046E26)
            r12 = 1
            H0.h r6 = H0.i.c(r11, r12, r10, r7)
            r8 = 805306368(0x30000000, float:4.656613E-10)
            r9 = 510(0x1fe, float:7.15E-43)
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            p446w0.L.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L99:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}

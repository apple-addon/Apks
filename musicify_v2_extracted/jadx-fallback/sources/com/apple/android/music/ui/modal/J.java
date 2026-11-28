package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J {
    public static final void a(O0.i.a r8, p506z0.InterfaceC6988n r9, int r10) {
            r0 = 215493861(0xcd82ce5, float:3.330709E-31)
            z0.q r5 = r9.i(r0)
            r9 = r10 | 6
            r9 = r9 & 3
            r0 = 2
            if (r9 != r0) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L3b
        L19:
            O0.i$a r8 = O0.i.a.f14365a
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r9 = S.C2062f1.e(r8, r9)
            float r0 = com.apple.android.music.ui.modal.H.f50687h
            r1 = 0
            r2 = 1
            O0.i r1 = S.O0.h(r9, r1, r0, r2)
            float r2 = com.apple.android.music.ui.modal.H.f50689j
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r9 = r5.y(r9)
            bc.a r9 = (p036bc.a) r9
            long r3 = r9.f35649f
            r6 = 48
            r7 = 0
            p446w0.C1.a(r1, r2, r3, r5, r6, r7)
        L3b:
            z0.S0 r9 = r5.a0()
            if (r9 == 0) goto L48
            com.apple.android.music.ui.modal.I r0 = new com.apple.android.music.ui.modal.I
            r0.<init>(r8, r10)
            r9.f85921d = r0
        L48:
            return
    }
}

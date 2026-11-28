package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4122s0 {

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f51017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f51018c;

        public a(java.lang.String r1, java.lang.String r2, p308oi.a<kotlin.Unit> r3) {
                r0 = this;
                r0.<init>()
                r0.f51016a = r1
                r0.f51017b = r2
                r0.f51018c = r3
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L19
                boolean r10 = r6.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r6.I()
                goto L41
            L19:
                z0.E1 r10 = Rb.n.f17011f
                java.lang.Object r10 = r6.y(r10)
                bc.f r10 = (p036bc.f) r10
                a0.g r1 = r10.f35676a
                com.apple.android.music.ui.modal.r0 r10 = new com.apple.android.music.ui.modal.r0
                java.lang.String r11 = r9.f51016a
                java.lang.String r0 = r9.f51017b
                oi.a<kotlin.Unit> r9 = r9.f51018c
                r10.<init>(r11, r0, r9)
                r9 = 124471090(0x76b4732, float:1.7700357E-34)
                r11 = 1
                H0.h r5 = H0.i.c(r9, r11, r10, r6)
                r7 = 196608(0x30000, float:2.75506E-40)
                r8 = 29
                r0 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                p446w0.T.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            L41:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public static final void a(java.lang.String r8, java.lang.String r9, p308oi.a<kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = 2108637114(0x7daf3fba, float:2.9118223E37)
            z0.q r5 = r11.i(r0)
            boolean r11 = r5.O(r8)
            if (r11 == 0) goto L14
            r11 = 4
            goto L15
        L14:
            r11 = 2
        L15:
            r11 = r11 | r12
            boolean r0 = r5.O(r9)
            if (r0 == 0) goto L1f
            r0 = 32
            goto L21
        L1f:
            r0 = 16
        L21:
            r11 = r11 | r0
            boolean r0 = r5.C(r10)
            if (r0 == 0) goto L2b
            r0 = 256(0x100, float:3.59E-43)
            goto L2d
        L2b:
            r0 = 128(0x80, float:1.8E-43)
        L2d:
            r11 = r11 | r0
            r0 = r11 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L40
            boolean r0 = r5.j()
            if (r0 != 0) goto L3b
            goto L40
        L3b:
            r5.I()
            r1 = r10
            goto L60
        L40:
            S1.H r3 = new S1.H
            r0 = 5
            r1 = 0
            r3.<init>(r0, r1, r1)
            com.apple.android.music.ui.modal.s0$a r0 = new com.apple.android.music.ui.modal.s0$a
            r0.<init>(r8, r9, r10)
            r1 = -1884467392(0xffffffff8fad4f40, float:-1.7089643E-29)
            r2 = 1
            H0.h r4 = H0.i.c(r1, r2, r0, r5)
            int r11 = r11 >> 6
            r11 = r11 & 14
            r6 = r11 | 3456(0xd80, float:4.843E-42)
            r7 = 2
            r2 = 0
            r1 = r10
            p446w0.C6442l.d(r1, r2, r3, r4, r5, r6, r7)
        L60:
            z0.S0 r10 = r5.a0()
            if (r10 == 0) goto L6d
            com.apple.android.music.ui.modal.q0 r11 = new com.apple.android.music.ui.modal.q0
            r11.<init>(r8, r9, r1, r12)
            r10.f85921d = r11
        L6d:
            return
    }
}

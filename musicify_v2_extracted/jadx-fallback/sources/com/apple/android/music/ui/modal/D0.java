package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50665a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f50665a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2050b1 r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
                r26 = this;
                r0 = r27
                S.b1 r0 = (S.InterfaceC2050b1) r0
                r1 = r28
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                r2 = r29
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.String r3 = "$this$Button"
                kotlin.jvm.internal.l.g(r0, r3)
                r0 = r2 & 17
                r2 = 16
                if (r0 != r2) goto L26
                boolean r0 = r1.j()
                if (r0 != 0) goto L22
                goto L26
            L22:
                r1.I()
                goto L5b
            L26:
                z0.E1 r0 = p446w0.o6.f79570a
                java.lang.Object r0 = r1.y(r0)
                w0.n6 r0 = (p446w0.n6) r0
                z1.X r0 = r0.f79456h
                r24 = 0
                r25 = 131070(0x1fffe, float:1.83668E-40)
                r2 = r26
                java.lang.String r2 = r2.f50665a
                r22 = r1
                r1 = r2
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
                r23 = 0
                r21 = r0
                p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            L5b:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(java.lang.String r24, p308oi.a<kotlin.Unit> r25, p506z0.InterfaceC6988n r26, int r27) {
            r0 = r24
            r1 = r25
            r14 = r27
            java.lang.String r2 = "label"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "onClick"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = -388421377(0xffffffffe8d928ff, float:-8.204078E24)
            r3 = r26
            z0.q r11 = r3.i(r2)
            r2 = r14 & 6
            if (r2 != 0) goto L28
            boolean r2 = r11.O(r0)
            if (r2 == 0) goto L25
            r2 = 4
            goto L26
        L25:
            r2 = 2
        L26:
            r2 = r2 | r14
            goto L29
        L28:
            r2 = r14
        L29:
            r3 = r14 & 48
            if (r3 != 0) goto L39
            boolean r3 = r11.C(r1)
            if (r3 == 0) goto L36
            r3 = 32
            goto L38
        L36:
            r3 = 16
        L38:
            r2 = r2 | r3
        L39:
            r3 = r2 & 19
            r4 = 18
            if (r3 != r4) goto L4a
            boolean r3 = r11.j()
            if (r3 != 0) goto L46
            goto L4a
        L46:
            r11.I()
            goto Lba
        L4a:
            O0.i$a r3 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r3, r4)
            float r4 = com.apple.android.music.ui.modal.M.f50731a
            float r5 = com.apple.android.music.ui.modal.M.f50732b
            O0.i r3 = S.O0.i(r3, r4, r5, r4, r4)
            float r4 = com.apple.android.music.ui.modal.M.f50733c
            O0.i r3 = S.C2062f1.f(r3, r4)
            w0.B r15 = new w0.B
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r5 = r11.y(r4)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35623J
            java.lang.Object r7 = r11.y(r4)
            bc.a r7 = (p036bc.a) r7
            long r7 = r7.l
            java.lang.Object r9 = r11.y(r4)
            bc.a r9 = (p036bc.a) r9
            long r9 = r9.w
            java.lang.Object r4 = r11.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r12 = r4.f35614A
            r16 = r5
            r18 = r7
            r20 = r9
            r22 = r12
            r15.<init>(r16, r18, r20, r22)
            z0.E1 r4 = Rb.n.f17011f
            java.lang.Object r4 = r11.y(r4)
            bc.f r4 = (p036bc.f) r4
            a0.g r4 = r4.f35685j
            com.apple.android.music.ui.modal.D0$a r5 = new com.apple.android.music.ui.modal.D0$a
            r5.<init>(r0)
            r6 = -1339780337(0xffffffffb024930f, float:-5.9871835E-10)
            r7 = 1
            H0.h r10 = H0.i.c(r6, r7, r5, r11)
            int r2 = r2 >> 3
            r2 = r2 & 14
            r5 = 805306368(0x30000000, float:4.656613E-10)
            r12 = r2 | r5
            r8 = 0
            r9 = 0
            r2 = r3
            r3 = 0
            r6 = 0
            r7 = 0
            r13 = 484(0x1e4, float:6.78E-43)
            r5 = r15
            p446w0.L.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        Lba:
            z0.S0 r2 = r11.a0()
            if (r2 == 0) goto Lc8
            com.apple.android.music.ui.modal.C0 r3 = new com.apple.android.music.ui.modal.C0
            r4 = 0
            r3.<init>(r14, r4, r0, r1)
            r2.f85921d = r3
        Lc8:
            return
    }
}

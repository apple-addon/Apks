package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f50648b;

        public a(java.lang.String r1, p308oi.a<kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f50647a = r1
                r0.f50648b = r2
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
                goto L3f
            L19:
                z0.E1 r10 = Rb.n.f17011f
                java.lang.Object r10 = r6.y(r10)
                bc.f r10 = (p036bc.f) r10
                a0.g r1 = r10.f35676a
                com.apple.android.music.ui.modal.z0 r10 = new com.apple.android.music.ui.modal.z0
                java.lang.String r11 = r9.f50647a
                oi.a<kotlin.Unit> r9 = r9.f50648b
                r10.<init>(r11, r9)
                r9 = -1081577461(0xffffffffbf88700b, float:-1.0659193)
                r11 = 1
                H0.h r5 = H0.i.c(r9, r11, r10, r6)
                r7 = 196608(0x30000, float:2.75506E-40)
                r8 = 29
                r0 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                p446w0.T.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            L3f:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public static final void a(java.lang.String r8, p308oi.a<kotlin.Unit> r9, p506z0.InterfaceC6988n r10, int r11) {
            java.lang.String r0 = "onDismissRequest"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = 1716683907(0x66528483, float:2.4853534E23)
            z0.q r5 = r10.i(r0)
            boolean r10 = r5.O(r8)
            if (r10 == 0) goto L14
            r10 = 4
            goto L15
        L14:
            r10 = 2
        L15:
            r10 = r10 | r11
            boolean r0 = r5.C(r9)
            if (r0 == 0) goto L1f
            r0 = 32
            goto L21
        L1f:
            r0 = 16
        L21:
            r10 = r10 | r0
            r0 = r10 & 19
            r1 = 18
            if (r0 != r1) goto L34
            boolean r0 = r5.j()
            if (r0 != 0) goto L2f
            goto L34
        L2f:
            r5.I()
            r1 = r9
            goto L54
        L34:
            S1.H r3 = new S1.H
            r0 = 5
            r1 = 0
            r3.<init>(r0, r1, r1)
            com.apple.android.music.ui.modal.A0$a r0 = new com.apple.android.music.ui.modal.A0$a
            r0.<init>(r8, r9)
            r1 = -329510211(0xffffffffec5c12bd, float:-1.0642087E27)
            r2 = 1
            H0.h r4 = H0.i.c(r1, r2, r0, r5)
            int r10 = r10 >> 3
            r10 = r10 & 14
            r6 = r10 | 3456(0xd80, float:4.843E-42)
            r7 = 2
            r2 = 0
            r1 = r9
            p446w0.C6442l.d(r1, r2, r3, r4, r5, r6, r7)
        L54:
            z0.S0 r9 = r5.a0()
            if (r9 == 0) goto L62
            Sb.a2 r10 = new Sb.a2
            r0 = 1
            r10.<init>(r11, r0, r8, r1)
            r9.f85921d = r10
        L62:
            return
    }
}

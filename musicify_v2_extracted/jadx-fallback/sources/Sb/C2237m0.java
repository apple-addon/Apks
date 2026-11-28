package Sb;

/* JADX INFO: renamed from: Sb.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2237m0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20313b;

    public /* synthetic */ C2237m0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20312a = r2
            r0.f20313b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            int r0 = r10.f20312a
            switch(r0) {
                case 0: goto L1d;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            Nj.G r12 = (Nj.G) r12
            java.lang.Object r10 = r10.f20313b
            com.apple.android.music.player.fragment.PlayerMainFragment r10 = (com.apple.android.music.player.fragment.PlayerMainFragment) r10
            android.os.Handler r11 = r10.f46643Y
            if (r11 == 0) goto L1a
            J4.u2 r0 = new J4.u2
            r1 = 2
            r0.<init>(r10, r1, r12)
            r11.post(r0)
        L1a:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1d:
            i1.x r11 = (p173i1.x) r11
            U0.c r12 = (U0.c) r12
            java.lang.String r0 = "change"
            kotlin.jvm.internal.l.g(r11, r0)
            r11.a()
            long r11 = r12.f21743a
            java.lang.Object r10 = r10.f20313b
            Sb.S0 r10 = (Sb.S0) r10
            z0.z0 r0 = r10.f19781h
            float r1 = r0.a()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r2
            int r11 = (int) r11
            float r11 = java.lang.Float.intBitsToFloat(r11)
            float r11 = r11 + r1
            z0.z0 r12 = r10.f19781h
            r12.o(r11)
            U.l r11 = r10.b()
            if (r11 != 0) goto L4e
            goto L129
        L4e:
            int r12 = r11.a()
            float r12 = (float) r12
            float r1 = r10.c()
            float r1 = r1 + r12
            int r12 = r11.getSize()
            float r12 = (float) r12
            float r12 = r12 + r1
            float r2 = r12 - r1
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r2 = r2 + r1
            U.L r3 = r10.f19774a
            U.w r4 = r3.j()
            java.util.List r4 = r4.h()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L74:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L9e
            java.lang.Object r5 = r4.next()
            r6 = r5
            U.l r6 = (U.InterfaceC2412l) r6
            int r7 = r6.a()
            int r8 = r6.a()
            int r9 = r6.getSize()
            int r9 = r9 + r8
            int r8 = (int) r2
            if (r7 > r8) goto L74
            if (r8 > r9) goto L74
            int r7 = r11.getIndex()
            int r6 = r6.getIndex()
            if (r7 == r6) goto L74
            goto L9f
        L9e:
            r5 = 0
        L9f:
            U.l r5 = (U.InterfaceC2412l) r5
            if (r5 == 0) goto Le9
            int r12 = r11.getIndex()
            int r0 = r3.h()
            if (r12 == r0) goto Lb7
            int r12 = r5.getIndex()
            int r0 = r3.h()
            if (r12 != r0) goto Lc2
        Lb7:
            int r12 = r3.h()
            int r0 = r3.i()
            r3.k(r12, r0)
        Lc2:
            int r11 = r11.getIndex()
            int r11 = r11 + (-5)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            int r12 = r5.getIndex()
            int r12 = r12 + (-5)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            oi.p<java.lang.Integer, java.lang.Integer, kotlin.Unit> r0 = r10.f19776c
            r0.invoke(r11, r12)
            int r11 = r5.getIndex()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            z0.C0 r10 = r10.f19779f
            r10.setValue(r11)
            goto L129
        Le9:
            float r11 = r0.a()
            r2 = 0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 <= 0) goto L101
            U.w r11 = r3.j()
            int r11 = r11.i()
            float r11 = (float) r11
            float r12 = r12 - r11
            int r11 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r11 >= 0) goto L11b
            goto L11a
        L101:
            float r11 = r0.a()
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 >= 0) goto L11a
            U.w r11 = r3.j()
            int r11 = r11.m()
            float r11 = (float) r11
            float r1 = r1 - r11
            int r11 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r11 <= 0) goto L118
            goto L11a
        L118:
            r12 = r1
            goto L11b
        L11a:
            r12 = r2
        L11b:
            int r11 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r11 != 0) goto L120
            goto L129
        L120:
            Pj.c r10 = r10.f19780g
            java.lang.Float r11 = java.lang.Float.valueOf(r12)
            r10.e(r11)
        L129:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}

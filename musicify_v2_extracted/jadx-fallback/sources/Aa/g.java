package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f389a;

    public /* synthetic */ g(int r1) {
            r0 = this;
            r0.f389a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r5 = r5.f389a
            switch(r5) {
                case 0: goto L9c;
                case 1: goto L7d;
                case 2: goto L45;
                case 3: goto L3b;
                case 4: goto L23;
                case 5: goto L1c;
                case 6: goto L17;
                case 7: goto Le;
                default: goto L5;
            }
        L5:
            w1.L r6 = (p447w1.L) r6
            r5 = 0
            p447w1.H.n(r6, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Le:
            w1.L r6 = (p447w1.L) r6
            r5 = 0
            p447w1.H.n(r6, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L17:
            kotlin.Unit r5 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.a(r6)
            return r5
        L1c:
            com.apple.mediaservices.amskit.mediaapi.MediaTokenService$OptionsBuilder r6 = (com.apple.mediaservices.amskit.mediaapi.MediaTokenService.OptionsBuilder) r6
            kotlin.Unit r5 = com.apple.mediaservices.amskit.mediaapi.MediaTokenService.Options.Companion.a(r6)
            return r5
        L23:
            V0.M r6 = (V0.M) r6
            java.lang.String r5 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r6, r5)
            r5 = 1
            r6.v0(r5)
            V0.a0$a r5 = V0.a0.f23213a
            r6.B1(r5)
            r5 = 1067450368(0x3fa00000, float:1.25)
            r6.f1(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L3b:
            O4.G r6 = (O4.G) r6
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            O4.H r5 = r6.f14634c
            return r5
        L45:
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            boolean r5 = r6 instanceof M0.o
            if (r5 == 0) goto L75
            M0.o r6 = (M0.o) r6
            java.lang.Object r5 = r6.getValue()
            if (r5 == 0) goto L65
            java.lang.Object r5 = r6.getValue()
            kotlin.jvm.internal.l.d(r5)
            L0.u r0 = E1.L.f3070d
            java.lang.Object r0 = r0.f11357b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r5 = r0.invoke(r5)
            goto L66
        L65:
            r5 = 0
        L66:
            z0.t1 r6 = r6.b()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver?>"
            kotlin.jvm.internal.l.e(r6, r0)
            z0.C0 r0 = new z0.C0
            r0.<init>(r5, r6)
            return r0
        L75:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Failed requirement."
            r5.<init>(r6)
            throw r5
        L7d:
            U0.f r6 = (U0.f) r6
            I.p r5 = new I.p
            long r0 = r6.f21757a
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r6.f21757a
            long r1 = r1 & r3
            int r6 = (int) r1
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r5.<init>(r0, r6)
            return r5
        L9c:
            V.x r6 = (V.InterfaceC2532x) r6
            V.c r5 = com.apple.android.music.room2.PathRoomFragment.u1(r6)
            return r5
    }
}

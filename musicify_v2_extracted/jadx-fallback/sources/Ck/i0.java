package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2356b;

    public /* synthetic */ i0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2355a = r2
            r0.f2356b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 4
            r1 = 2
            r2 = 1
            java.lang.Object r3 = r10.f2356b
            int r10 = r10.f2355a
            switch(r10) {
                case 0: goto L115;
                case 1: goto L106;
                case 2: goto La8;
                case 3: goto L59;
                case 4: goto L39;
                default: goto La;
            }
        La:
            U.E r11 = (U.E) r11
            java.lang.String r10 = "$this$LazyColumnBottomSheet"
            kotlin.jvm.internal.l.g(r11, r10)
            java.util.List r3 = (java.util.List) r3
            r10 = r3
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L36
            int r10 = r3.size()
            U5.e r1 = new U5.e
            r4 = 7
            r1.<init>(r3, r4)
            com.apple.android.music.ui.modal.E r4 = new com.apple.android.music.ui.modal.E
            r4.<init>(r3)
            H0.h r3 = new H0.h
            r5 = -1764177604(0xffffffff96d8c93c, float:-3.502368E-25)
            r3.<init>(r5, r4, r2)
            U.E.d(r11, r10, r1, r3, r0)
        L36:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L39:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r11.booleanValue()
            int r11 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            if (r10 == 0) goto L46
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r10 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.LOWHIGH
            goto L48
        L46:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r10 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.DISABLED
        L48:
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r3 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r3
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r11 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            r11.settFlavorModeSelected(r10)
            z0.C0 r11 = r3.f49388b
            r11.setValue(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L59:
            e.t r11 = (p089e.t) r11
            int r10 = com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.f43428e
            java.lang.String r10 = "$this$addCallback"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.ui.modal.V r4 = new com.apple.android.music.ui.modal.V
            com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r3 = (com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment) r3
            r10 = 2132018483(0x7f140533, float:1.9675274E38)
            java.lang.String r6 = r3.getString(r10)
            com.apple.android.music.ui.modal.V$b r10 = new com.apple.android.music.ui.modal.V$b
            r11 = 2132019392(0x7f1408c0, float:1.9677118E38)
            java.lang.String r11 = r3.getString(r11)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r11, r0)
            r2 = 6
            r5 = 0
            r10.<init>(r11, r5, r2)
            com.apple.android.music.ui.modal.V$b r11 = new com.apple.android.music.ui.modal.V$b
            r2 = 2132019393(0x7f1408c1, float:1.967712E38)
            java.lang.String r2 = r3.getString(r2)
            kotlin.jvm.internal.l.f(r2, r0)
            N5.P r0 = new N5.P
            r0.<init>(r3, r1)
            r11.<init>(r2, r0, r1)
            com.apple.android.music.ui.modal.V$b[] r10 = new com.apple.android.music.ui.modal.V.b[]{r10, r11}
            java.util.List r7 = p042bi.o.t(r10)
            r8 = 0
            r9 = 57
            r4.<init>(r5, r6, r7, r8, r9)
            r3.showAlertDialog(r4)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        La8:
            o5.c r11 = (p295o5.c) r11
            java.lang.String r10 = "it"
            kotlin.jvm.internal.l.g(r11, r10)
            androidx.room.B r3 = (androidx.room.B) r3
            r3.getClass()
            int r10 = r3.f33614g
            if (r2 > r10) goto L103
            r4 = r2
        Lb9:
            int[] r5 = r3.f33613f
            r5 = r5[r4]
            if (r5 == r2) goto Lfc
            if (r5 == r1) goto Lf4
            r6 = 3
            if (r5 == r6) goto Lec
            java.lang.String r6 = "Required value was null."
            if (r5 == r0) goto Ldc
            r7 = 5
            if (r5 == r7) goto Lcc
            goto Lff
        Lcc:
            byte[][] r5 = r3.f33612e
            r5 = r5[r4]
            if (r5 == 0) goto Ld6
            r11.A(r4, r5)
            goto Lff
        Ld6:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>(r6)
            throw r10
        Ldc:
            java.lang.String[] r5 = r3.f33611d
            r5 = r5[r4]
            if (r5 == 0) goto Le6
            r11.J(r4, r5)
            goto Lff
        Le6:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>(r6)
            throw r10
        Lec:
            double[] r5 = r3.f33610c
            r5 = r5[r4]
            r11.f(r4, r5)
            goto Lff
        Lf4:
            long[] r5 = r3.f33609b
            r5 = r5[r4]
            r11.y(r4, r5)
            goto Lff
        Lfc:
            r11.B(r4)
        Lff:
            if (r4 == r10) goto L103
            int r4 = r4 + r2
            goto Lb9
        L103:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L106:
            w1.L r11 = (p447w1.L) r11
            java.lang.String r10 = "$this$semantics"
            kotlin.jvm.internal.l.g(r11, r10)
            java.lang.String r3 = (java.lang.String) r3
            p447w1.H.h(r3, r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L115:
            V0.M r11 = (V0.M) r11
            java.lang.String r10 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r11, r10)
            Ck.r0 r3 = (Ck.r0) r3
            long r0 = r3.e()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r10 = (int) r0
            float r10 = java.lang.Float.intBitsToFloat(r10)
            r11.F(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}

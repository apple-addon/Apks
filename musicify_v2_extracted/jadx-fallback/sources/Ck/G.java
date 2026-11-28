package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class G implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2211b;

    public /* synthetic */ G(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2210a = r2
            r0.f2211b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r10.f2211b
            int r10 = r10.f2210a
            switch(r10) {
                case 0: goto Lf5;
                case 1: goto Lec;
                case 2: goto Lc6;
                case 3: goto Lb6;
                case 4: goto L87;
                case 5: goto L67;
                case 6: goto L60;
                case 7: goto L59;
                case 8: goto L3f;
                case 9: goto L23;
                case 10: goto L1c;
                default: goto La;
            }
        La:
            x0.v r3 = (p466x0.C6752v) r3
            x0.V r10 = r3.e()
            z0.M r0 = r3.f82716h
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r10, r0)
            return r1
        L1c:
            com.apple.android.music.replayinapp.ReplayRoomFragment r3 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r3
            androidx.lifecycle.e0$c r10 = com.apple.android.music.replayinapp.ReplayRoomFragment.B1(r3)
            return r10
        L23:
            p0.r r3 = (p311p0.r) r3
            long r3 = r3.a()
            r5 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r3 = r3 & r5
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r10 == 0) goto L39
            goto L3a
        L39:
            r1 = r2
        L3a:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r1)
            return r10
        L3f:
            l0.t r3 = (p233l0.C5305t) r3
            b0.U0 r10 = r3.f63370U
            T0.A r0 = r3.f63376a0
            boolean r1 = r10.b()
            if (r1 != 0) goto L4f
            T0.A.a(r0)
            goto L56
        L4f:
            p1.a1 r10 = r10.f34392c
            if (r10 == 0) goto L56
            r10.a()
        L56:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        L59:
            com.apple.mediaservices.amskit.network.HTTPResponse r3 = (com.apple.mediaservices.amskit.network.HTTPResponse) r3
            java.net.URL r10 = com.apple.mediaservices.amskit.network.HTTPResponse.k(r3)
            return r10
        L60:
            com.apple.mediaservices.amsfacade.internal.AccountManager r3 = (com.apple.mediaservices.amsfacade.internal.AccountManager) r3
            com.apple.mediaservices.amskit.accounts.AccountProvider r10 = com.apple.mediaservices.amsfacade.internal.AccountManager.a(r3)
            return r10
        L67:
            int r10 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r3 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r3
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r10 = r3.v1()
            Sa.w r0 = Sa.EnumC2148w.IDMS_ENV
            ja.B r1 = p202ja.B.f60375a
            ja.E0 r1 = p202ja.B.b()
            O2.e$a<java.lang.String> r2 = p202ja.B.f60394u
            java.lang.String r3 = p202ja.B.f60395v
            java.lang.Object r1 = r1.d(r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            r10.showSelectionDialog(r0, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L87:
            int r10 = com.apple.android.music.room.MultiRoomFragment.f48582f
            com.apple.android.music.room.MultiRoomFragment r3 = (com.apple.android.music.room.MultiRoomFragment) r3
            com.apple.android.music.viewmodel.FloatingElementsViewModel r10 = r3.getFloatingElementsViewModel()
            r10.setTopGradientVisible(r2)
            com.apple.android.music.room.MultiRoomVM r10 = r3.r1()
            androidx.lifecycle.H r10 = r10.getGroupingsLiveData()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            if (r10 == 0) goto Laf
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getData()
            if (r10 == 0) goto Laf
            java.lang.Object r10 = p042bi.n.S(r10)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            goto Lb0
        Laf:
            r10 = 0
        Lb0:
            r3.s1(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lb6:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "readFollowState(): unknown followState '"
            r10.<init>(r0)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "'"
            java.lang.String r10 = J3.B.a(r10, r3, r0)
            return r10
        Lc6:
            Wb.A r3 = (Wb.A) r3
            z0.z0 r10 = r3.f24848e
            float r10 = r10.a()
            z0.A0 r1 = r3.f24845b
            int r1 = r1.p()
            float r4 = r3.e()
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto Ldd
            goto Le7
        Ldd:
            float r0 = r3.e()
            float r10 = r10 / r0
            int r10 = (int) r10
            int r2 = p425ui.j.h(r10, r2, r1)
        Le7:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r2)
            return r10
        Lec:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r10 = r3.getValue()
            java.lang.String r10 = (java.lang.String) r10
            return r10
        Lf5:
            Ck.K r3 = (Ck.K) r3
            Ck.l r10 = r3.d()
            if (r10 == 0) goto L151
            long r4 = r10.d()
            r0 = 32
            long r6 = r4 >> r0
            int r2 = (int) r6
            float r2 = (float) r2
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            int r4 = (int) r4
            float r4 = (float) r4
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r8 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r2
            long r8 = r8 << r0
            long r4 = r4 & r6
            long r4 = r4 | r8
            O.D0 r2 = r3.f()
            float r2 = Ck.A0.b(r4, r2)
            long r4 = r10.a()
            O.D0 r10 = r3.f()
            java.lang.String r3 = "orientation"
            kotlin.jvm.internal.l.g(r10, r3)
            int[] r3 = Ck.A0.a.f2199a
            int r10 = r10.ordinal()
            r10 = r3[r10]
            if (r10 == r1) goto L148
            r1 = 2
            if (r10 != r1) goto L142
            long r0 = r4 >> r0
        L140:
            int r10 = (int) r0
            goto L14b
        L142:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
        L148:
            long r0 = r4 & r6
            goto L140
        L14b:
            float r10 = (float) r10
            float r2 = r2 + r10
            r10 = 1065353216(0x3f800000, float:1.0)
            float r0 = r2 - r10
        L151:
            java.lang.Float r10 = java.lang.Float.valueOf(r0)
            return r10
    }
}

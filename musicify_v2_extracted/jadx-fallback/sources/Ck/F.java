package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2209b;

    public /* synthetic */ F(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2208a = r2
            r0.f2209b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            java.lang.Object r0 = r9.f2209b
            int r9 = r9.f2208a
            switch(r9) {
                case 0: goto Lb0;
                case 1: goto L9f;
                case 2: goto L8e;
                case 3: goto L64;
                case 4: goto L5d;
                case 5: goto L51;
                case 6: goto L36;
                case 7: goto L19;
                case 8: goto Le;
                default: goto L7;
            }
        L7:
            x0.v r0 = (p466x0.C6752v) r0
            x0.V r9 = r0.e()
            return r9
        Le:
            U.L r0 = (U.L) r0
            int r9 = r0.h()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            return r9
        L19:
            p0.r r0 = (p311p0.r) r0
            long r0 = r0.a()
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r9 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r9 == 0) goto L30
            r9 = 1
            goto L31
        L30:
            r9 = 0
        L31:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        L36:
            l0.t r0 = (p233l0.C5305t) r0
            b0.U0 r9 = r0.f63370U
            Ba.a0 r9 = r9.w
            E1.q r0 = r0.f63375Z
            int r0 = r0.f3152e
            r9.getClass()
            java.lang.Object r9 = r9.f1076b
            b0.U0 r9 = (p024b0.U0) r9
            b0.Q0 r9 = r9.f34406r
            r9.b(r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L51:
            com.apple.android.music.concerts.ConcertHubRoomViewModel$a r9 = new com.apple.android.music.concerts.ConcertHubRoomViewModel$a
            com.apple.android.music.concerts.ConcertHubRoomFragment r0 = (com.apple.android.music.concerts.ConcertHubRoomFragment) r0
            java.lang.String r1 = r0.f42802a
            java.lang.Object r0 = r0.f42803b
            r9.<init>(r1, r0)
            return r9
        L5d:
            com.apple.mediaservices.amskit.network.HTTPResponse r0 = (com.apple.mediaservices.amskit.network.HTTPResponse) r0
            com.apple.mediaservices.amskit.bindings.Expected r9 = com.apple.mediaservices.amskit.network.HTTPResponse.b(r0)
            return r9
        L64:
            int r9 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r0 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r0
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r9 = r0.v1()
            Sa.w r1 = Sa.EnumC2148w.PRESTO_APP_ID
            r2 = 2132019227(0x7f14081b, float:1.9676783E38)
            java.lang.String r0 = r0.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            ja.B r2 = p202ja.B.f60375a
            ja.E0 r2 = p202ja.B.b()
            O2.e$a<java.lang.String> r3 = p202ja.B.f60392s
            java.lang.Object r0 = r2.d(r3, r0)
            java.lang.String r0 = (java.lang.String) r0
            r9.showSelectionDialog(r1, r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L8e:
            Wb.A r0 = (Wb.A) r0
            z0.z0 r9 = r0.f24848e
            float r9 = r9.a()
            float r9 = java.lang.Math.abs(r9)
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            return r9
        L9f:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r9 = r0.getValue()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            return r9
        Lb0:
            Ck.K r0 = (Ck.K) r0
            Ck.l r9 = r0.d()
            if (r9 == 0) goto Lf1
            Ck.n<T> r1 = r0.f2218a
            Ck.m r1 = r1.n0()
            int r1 = r1.k()
            float r1 = (float) r1
            long r2 = r9.d()
            r9 = 32
            long r4 = r2 >> r9
            int r4 = (int) r4
            float r4 = (float) r4
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r5
            int r2 = (int) r2
            float r2 = (float) r2
            int r3 = java.lang.Float.floatToRawIntBits(r4)
            long r3 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r7 = (long) r2
            long r2 = r3 << r9
            long r4 = r7 & r5
            long r2 = r2 | r4
            O.D0 r9 = r0.f()
            float r9 = Ck.A0.b(r2, r9)
            float r1 = r1 - r9
            r9 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r9
            goto Lf2
        Lf1:
            r1 = 0
        Lf2:
            java.lang.Float r9 = java.lang.Float.valueOf(r1)
            return r9
    }
}

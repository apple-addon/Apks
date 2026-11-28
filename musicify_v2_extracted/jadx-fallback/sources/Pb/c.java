package Pb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15365a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f15365a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ c(com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r1) {
            r0 = this;
            r1 = 3
            r0.f15365a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.String r0 = "it"
            int r2 = r2.f15365a
            switch(r2) {
                case 0: goto Lc0;
                case 1: goto Lb6;
                case 2: goto La3;
                case 3: goto L91;
                case 4: goto L8a;
                case 5: goto L74;
                case 6: goto L52;
                case 7: goto L4d;
                case 8: goto L3b;
                default: goto L7;
            }
        L7:
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L1d
            O1.r r2 = new O1.r
            r0 = 8589934592(0x200000000, double:4.243991582E-314)
            r2.<init>(r0)
            goto L3a
        L1d:
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L33
            O1.r r2 = new O1.r
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            r2.<init>(r0)
            goto L3a
        L33:
            O1.r r2 = new O1.r
            r0 = 0
            r2.<init>(r0)
        L3a:
            return r2
        L3b:
            S0.f r3 = (S0.f) r3
            java.lang.String r2 = "$this$drawWithCache"
            kotlin.jvm.internal.l.g(r3, r2)
            b0.x1 r2 = new b0.x1
            r0 = 4
            r2.<init>(r0)
            lh.f r2 = r3.d(r2)
            return r2
        L4d:
            w1.L r3 = (p447w1.L) r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L52:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r2 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = "="
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            return r2
        L74:
            Y5.b$b$b r3 = (Y5.b.AbstractC0289b.C0290b) r3
            kotlin.jvm.internal.l.g(r3, r0)
            i6.e r2 = r3.f26729b
            i6.g r3 = r2.f59581b
            java.lang.Object r3 = r3.f59591b
            java.util.Objects.toString(r3)
            java.lang.Throwable r2 = r2.f59582c
            java.util.Objects.toString(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L8a:
            com.apple.mediaservices.amskit.bindings.Session r3 = (com.apple.mediaservices.amskit.bindings.Session) r3
            com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl r2 = com.apple.mediaservices.amskit.AMSKit.n(r3)
            return r2
        L91:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            int r3 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r3 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            r3.setBitStreamSwitching(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        La3:
            V.x r3 = (V.InterfaceC2532x) r3
            java.lang.String r2 = "$this$item"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = 12
            long r2 = Gj.C1149a.b(r2)
            V.c r0 = new V.c
            r0.<init>(r2)
            return r0
        Lb6:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            int r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            java.util.Objects.toString(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Lc0:
            ai.v r3 = (p020ai.v) r3
            byte r2 = r3.f29122a
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 16
            Gj.C1149a.h(r3)
            java.lang.String r2 = java.lang.Integer.toString(r2, r3)
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r3 = 2
            r0 = 48
            java.lang.String r2 = Gj.A.T(r2, r3, r0)
            return r2
    }
}

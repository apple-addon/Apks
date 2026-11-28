package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42408a;

    public /* synthetic */ N0(int r1) {
            r0 = this;
            r0.f42408a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ N0(com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r1) {
            r0 = this;
            r1 = 1
            r0.f42408a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            int r4 = r4.f42408a
            switch(r4) {
                case 0: goto Lb7;
                case 1: goto La5;
                case 2: goto L9e;
                case 3: goto L97;
                case 4: goto L85;
                case 5: goto L7d;
                case 6: goto L68;
                case 7: goto L5e;
                default: goto L6;
            }
        L6:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            if (r4 == 0) goto L19
            U0.c r4 = new U0.c
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r4.<init>(r0)
            goto L5d
        L19:
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r5, r4)
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r4 = r5.get(r0)
            r0 = 0
            if (r4 == 0) goto L2a
            java.lang.Float r4 = (java.lang.Float) r4
            goto L2b
        L2a:
            r4 = r0
        L2b:
            kotlin.jvm.internal.l.d(r4)
            float r4 = r4.floatValue()
            r1 = 1
            java.lang.Object r5 = r5.get(r1)
            if (r5 == 0) goto L3c
            r0 = r5
            java.lang.Float r0 = (java.lang.Float) r0
        L3c:
            kotlin.jvm.internal.l.d(r0)
            float r5 = r0.floatValue()
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            U0.c r0 = new U0.c
            r0.<init>(r4)
            r4 = r0
        L5d:
            return r4
        L5e:
            java.util.List r5 = (java.util.List) r5
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer r4 = com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.INSTANCE
            return r4
        L68:
            o1.L0 r5 = (p291o1.L0) r5
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode"
            kotlin.jvm.internal.l.e(r5, r4)
            x0.j0 r5 = (p466x0.C6741j0) r5
            r5.f82620M = r0
            o1.E r4 = p291o1.C5571k.g(r5)
            r4.Q()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L7d:
            w1.L r5 = (p447w1.L) r5
            p447w1.H.f(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L85:
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r4 = "context"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "media_preferences"
            M2.b r4 = N2.j.a(r5, r4)
            java.util.List r4 = Bd.c.l(r4)
            return r4
        L97:
            gk.z r5 = (gk.z) r5
            kotlin.Unit r4 = com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt.e(r5)
            return r4
        L9e:
            com.apple.mediaservices.amskit.bindings.Session r5 = (com.apple.mediaservices.amskit.bindings.Session) r5
            com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider r4 = com.apple.mediaservices.amskit.AMSKit.h(r5)
            return r4
        La5:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            int r5 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            r5.setUseDefaultBandwidthMeter(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lb7:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            int r4 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            java.util.Objects.toString(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}

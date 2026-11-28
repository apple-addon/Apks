package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3274d0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f39106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39107d;

    public /* synthetic */ C3274d0(int r1, java.io.Serializable r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f39104a = r1
            r0.f39105b = r3
            r0.f39106c = r2
            r0.f39107d = r4
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r0 = 2
            java.io.Serializable r1 = r5.f39106c
            java.lang.Object r2 = r5.f39105b
            java.lang.Object r3 = r5.f39107d
            int r5 = r5.f39104a
            switch(r5) {
                case 0: goto L9e;
                default: goto Lc;
            }
        Lc:
            java.io.Serializable r6 = (java.io.Serializable) r6
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            boolean r5 = r6 instanceof java.lang.String
            if (r5 == 0) goto L1a
            java.lang.String r6 = (java.lang.String) r6
            goto L1b
        L1a:
            r6 = 0
        L1b:
            if (r6 != 0) goto L21
            kotlin.Unit r5 = kotlin.Unit.f62964a
            goto L9d
        L21:
            java.lang.String[] r3 = (java.lang.String[]) r3
            int r5 = p042bi.n.Y(r3, r6)
            int r3 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            r2.getClass()
            int[] r3 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.e.f49416b
            Sa.w r1 = (Sa.EnumC2148w) r1
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 == r3) goto L89
            if (r1 == r0) goto L70
            r5 = 3
            if (r1 == r5) goto L64
            r5 = 4
            if (r1 == r5) goto L58
            r5 = 5
            if (r1 != r5) goto L52
            ja.B r5 = p202ja.B.f60375a
            ja.E0 r5 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60380f
            r5.h(r0, r6)
            goto L94
        L52:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L58:
            ja.B r5 = p202ja.B.f60375a
            ja.E0 r5 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60394u
            r5.h(r0, r6)
            goto L94
        L64:
            ja.B r5 = p202ja.B.f60375a
            ja.E0 r5 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60392s
            r5.h(r0, r6)
            goto L94
        L70:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection[] r6 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.values()
            if (r5 < 0) goto L94
            int r5 = r5 + r3
            int r0 = r6.length
            if (r5 >= r0) goto L94
            r5 = r6[r5]
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r6 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            r6.settFlavorModeSelected(r5)
            z0.C0 r6 = r2.f49388b
            r6.setValue(r5)
            goto L94
        L89:
            ja.B r5 = p202ja.B.f60375a
            ja.E0 r5 = p202ja.B.b()
            O2.e$a<java.lang.String> r0 = p202ja.B.f60378d
            r5.h(r0, r6)
        L94:
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r5 = r2.v1()
            r5.dismissSelectionDialog()
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L9d:
            return r5
        L9e:
            m1.A r6 = (p252m1.A) r6
            java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r5 = "coordinates"
            kotlin.jvm.internal.l.g(r6, r5)
            long r5 = r6.a()
            r4 = 32
            long r5 = r5 >> r4
            int r5 = (int) r5
            O1.c r2 = (O1.c) r2
            float r5 = r2.q1(r5)
            r6 = 0
            float r6 = (float) r6
            int r6 = O1.f.a(r5, r6)
            if (r6 <= 0) goto Lc8
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r3 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r3
            float r6 = r3.f38844c
            float r5 = r5 - r6
            float r6 = (float) r0
            float r5 = r5 / r6
            kotlin.jvm.internal.C r1 = (kotlin.jvm.internal.C) r1
            r1.f62966a = r5
        Lc8:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}

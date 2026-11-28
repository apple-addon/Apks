package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class N implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23818a;

    public /* synthetic */ N(int r1) {
            r0 = this;
            r0.f23818a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ N(com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r1) {
            r0 = this;
            r1 = 1
            r0.f23818a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r1 = r1.f23818a
            switch(r1) {
                case 0: goto L46;
                case 1: goto L2f;
                case 2: goto L28;
                case 3: goto L21;
                case 4: goto L17;
                default: goto L5;
            }
        L5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "\""
            r1.<init>(r0)
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            return r1
        L17:
            dk.a r2 = (p088dk.a) r2
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L21:
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = (com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor) r2
            com.apple.mediaservices.amskit.accounts.MediaAccount r1 = com.apple.mediaservices.amskit.webcontainers.JSAccountOption.c(r2)
            return r1
        L28:
            com.apple.mediaservices.amskit.bindings.AuthenticateResult r2 = (com.apple.mediaservices.amskit.bindings.AuthenticateResult) r2
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r1 = com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.a(r2)
            return r1
        L2f:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            int r2 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r2 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            r2.setPAFWriteToFile(r1)
            if (r1 != 0) goto L43
            com.apple.android.music.playback.reporting.PlayActivityHelper.deletePAFLog()
        L43:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L46:
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            r1 = -70
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }
}

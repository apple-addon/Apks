package J3;

/* JADX INFO: renamed from: J3.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1362t implements C3.C1004w.a, Z3.C2803k.a.InterfaceC0312a, Dh.h, com.apple.android.music.settings.fragment.p.a {
    public static int c(int r0, int r1, int r2) {
            int r0 = com.google.android.gms.internal.cast.AbstractC4526v6.b(r0)
            int r0 = r0 + r1
            int r0 = r0 + r2
            return r0
    }

    public static java.lang.String d(com.apple.android.music.settings2.model.SettingsViewModel r0, int r1, java.lang.String r2) {
            android.app.Application r0 = r0.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r0 = r0.getString(r1)
            kotlin.jvm.internal.l.f(r0, r2)
            return r0
    }

    @Override // Z3.C2803k.a.InterfaceC0312a
    public java.lang.reflect.Constructor a() {
            r1 = this;
            java.lang.String r1 = "androidx.media3.decoder.midi.MidiExtractor"
            java.lang.Class r1 = java.lang.Class.forName(r1)
            java.lang.Class<Z3.n> r0 = Z3.InterfaceC2806n.class
            java.lang.Class r1 = r1.asSubclass(r0)
            r0 = 0
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.reflect.Constructor r1 = r1.getConstructor(r0)
            return r1
    }

    @Override // com.apple.android.music.settings.fragment.p.a
    public void b(android.view.View r2, boolean r3) {
            r1 = this;
            if (r3 == 0) goto L13
            android.content.Context r1 = r2.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 2131361932(0x7f0a008c, float:1.834363E38)
            r3 = 0
            r0 = 6
            M9.p.d(r1, r2, r3, r0)
        L13:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // Dh.h
    public boolean test(java.lang.Object r1) {
            r0 = this;
            com.apple.android.music.common.O r1 = (com.apple.android.music.common.O) r1
            gc.d r0 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r0.getClass()
            boolean r0 = p144gc.d.f(r1)
            if (r0 == 0) goto L32
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = r0.getUseCellularData(r1)
            if (r0 != 0) goto L30
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            boolean r0 = p144gc.d.g()
            if (r0 == 0) goto L32
        L30:
            r0 = 1
            return r0
        L32:
            r0 = 0
            return r0
    }
}

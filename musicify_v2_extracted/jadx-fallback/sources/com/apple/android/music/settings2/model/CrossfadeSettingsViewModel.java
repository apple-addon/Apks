package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "newState", "", "setCrossFadeState", "(I)V", "seconds", "setCrossFadeDuration", "", "durationLabel", "(I)Ljava/lang/String;", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "()Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "getMediaPlaybackPreferences", "()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "mediaPlaybackPreferences", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CrossfadeSettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private final Qj.j0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a> _state;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49704b;

        public a(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f49703a = r1
                r0.f49704b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r5 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a) r5
                int r1 = r5.f49703a
                int r3 = r4.f49703a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r4 = r4.f49704b
                int r5 = r5.f49704b
                if (r4 == r5) goto L1a
                return r2
            L1a:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                int r0 = r1.f49703a
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 * 31
                int r1 = r1.f49704b
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CrossfadeUiState(crossFadeState="
                r0.<init>(r1)
                int r1 = r2.f49703a
                r0.append(r1)
                java.lang.String r1 = ", durationSeconds="
                r0.append(r1)
                int r2 = r2.f49704b
                java.lang.String r1 = ")"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.Integer, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Integer r1) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r0 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel) r0
                com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.access$setCrossFadeDuration(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public CrossfadeSettingsViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            com.apple.android.music.AppleMusicApplication r3 = (com.apple.android.music.AppleMusicApplication) r3
            ja.E0 r3 = r3.e()
            r2.settingsManager = r3
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r3 = new com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r2.getMediaPlaybackPreferences()
            int r0 = r0.getCrossFadeState()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = r2.getMediaPlaybackPreferences()
            int r1 = r1.getCrossFadeDuration()
            r3.<init>(r0, r1)
            Qj.y0 r3 = Qj.z0.a(r3)
            r2._state = r3
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r3)
            r2.state = r0
            java.lang.Object r2 = r3.getValue()
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r2 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a) r2
            int r2 = r2.f49703a
            r0 = 1
            if (r2 != r0) goto L47
            java.lang.Object r2 = r3.getValue()
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r2 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a) r2
            int r2 = r2.f49704b
            com.apple.android.music.player.L0.Q(r2)
        L47:
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$2(r0)
            return r0
    }

    public static final /* synthetic */ void access$setCrossFadeDuration(com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r0, int r1) {
            r0.setCrossFadeDuration(r1)
            return
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$0(r0)
            return r0
    }

    private final java.lang.String durationLabel(int r3) {
            r2 = this;
            android.app.Application r2 = r2.getApplication()
            android.content.Context r2 = r2.getApplicationContext()
            android.content.res.Resources r2 = r2.getResources()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131886119(0x7f120027, float:1.9406808E38)
            java.lang.String r2 = r2.getQuantityString(r1, r3, r0)
            java.lang.String r3 = "getQuantityString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    private final com.apple.android.music.playback.preferences.MediaPlaybackPreferences getMediaPlaybackPreferences() {
            r1 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            java.lang.String r0 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    private static final kotlin.Unit getPreferenceItems$lambda$0(com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r1) {
            r0 = 0
            r1.setCrossFadeState(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit getPreferenceItems$lambda$1(com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r1) {
            r0 = 1
            r1.setCrossFadeState(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit getPreferenceItems$lambda$2(com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r1) {
            r0 = 2
            r1.setCrossFadeState(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private final void setCrossFadeDuration(int r4) {
            r3 = this;
            r0 = 12
            r1 = 1
            int r4 = p425ui.j.h(r4, r1, r0)
            Qj.j0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a> r0 = r3._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r0 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a) r0
            int r0 = r0.f49704b
            if (r4 != r0) goto L14
            goto L37
        L14:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r3.getMediaPlaybackPreferences()
            r0.setCrossFadeDuration(r4)
            com.apple.android.music.player.L0.Q(r4)
            Qj.j0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a> r3 = r3._state
        L20:
            java.lang.Object r0 = r3.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r1 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a) r1
            int r2 = r1.f49703a
            r1.getClass()
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a
            r1.<init>(r2, r4)
            boolean r0 = r3.compareAndSet(r0, r1)
            if (r0 == 0) goto L20
        L37:
            return
    }

    private final void setCrossFadeState(int r5) {
            r4 = this;
            Qj.j0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a> r0 = r4._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r0 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a) r0
            int r0 = r0.f49703a
            if (r5 != r0) goto Ld
            goto L57
        Ld:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = r4.getMediaPlaybackPreferences()
            r0.setCrossFadeState(r5)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            java.lang.String r0 = "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE_ARG"
            android.os.Bundle r0 = F9.f.b(r5, r0)
            J4.r4 r1 = new J4.r4
            java.lang.String r2 = "com.apple.android.music.playback.action.ACTION_CROSSFADE_STATE"
            r1.<init>(r2, r0)
            J4.x r2 = p182ia.a.f59746f
            if (r2 == 0) goto L2e
            Zf.q r0 = r2.q0(r1, r0)
            kotlin.jvm.internal.l.d(r0)
        L2e:
            Qj.j0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a> r0 = r4._state
        L30:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r2 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a) r2
            int r3 = r2.f49704b
            r2.getClass()
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r2 = new com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a
            r2.<init>(r5, r3)
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto L30
            r0 = 1
            if (r5 != r0) goto L57
            Qj.j0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a> r4 = r4._state
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r4 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a) r4
            int r4 = r4.f49704b
            com.apple.android.music.player.L0.Q(r4)
        L57:
            return
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems() {
            r31 = this;
            r2 = r31
            r7 = 2
            r8 = 0
            r9 = 1
            Qj.j0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a> r0 = r2._state
            java.lang.Object r0 = r0.getValue()
            r10 = r0
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a r10 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a) r10
            android.app.Application r0 = r2.getApplication()
            android.content.Context r11 = r0.getApplicationContext()
            int r0 = r10.f49703a
            if (r0 != r9) goto L1c
            r14 = r9
            goto L1d
        L1c:
            r14 = r8
        L1d:
            r0 = 2132019537(0x7f140951, float:1.9677412E38)
            java.lang.String r0 = r11.getString(r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r3 = 2132019536(0x7f140950, float:1.967741E38)
            java.lang.String r18 = r11.getString(r3)
            int r3 = r10.f49703a
            if (r3 != 0) goto L37
            r17 = r9
            goto L39
        L37:
            r17 = r8
        L39:
            com.apple.android.music.settings2.model.b$b$g r15 = new com.apple.android.music.settings2.model.b$b$g
            E5.a r4 = new E5.a
            r4.<init>(r2, r9)
            r19 = 0
            r20 = 0
            r22 = 24
            r16 = r0
            r21 = r4
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r0 = r15
            r4 = 2132019539(0x7f140953, float:1.9677416E38)
            java.lang.String r13 = r11.getString(r4)
            kotlin.jvm.internal.l.f(r13, r1)
            int r4 = r10.f49704b
            if (r14 == 0) goto L62
            java.lang.String r5 = r2.durationLabel(r4)
        L60:
            r15 = r5
            goto L6d
        L62:
            r5 = 2132019538(0x7f140952, float:1.9677414E38)
            java.lang.String r5 = r11.getString(r5)
            kotlin.jvm.internal.l.d(r5)
            goto L60
        L6d:
            r17 = r14 ^ 1
            com.apple.android.music.settings2.model.b$b$g r12 = new com.apple.android.music.settings2.model.b$b$g
            Sa.o r5 = new Sa.o
            r5.<init>(r2, r8)
            r19 = 8
            r16 = 0
            r18 = r5
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            com.apple.android.music.settings2.model.b$b[] r5 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r7]
            r5[r8] = r0
            r5[r9] = r12
            java.util.ArrayList r12 = p042bi.o.v(r5)
            if (r14 == 0) goto Le5
            com.apple.android.music.settings2.model.b$b$h r15 = new com.apple.android.music.settings2.model.b$b$h
            ui.f r13 = new ui.f
            r0 = 12
            r13.<init>(r9, r0, r9)
            android.content.res.Resources r5 = r11.getResources()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r14 = 2131886096(0x7f120010, float:1.9406761E38)
            java.lang.String r18 = r5.getQuantityString(r14, r9, r6)
            android.content.res.Resources r5 = r11.getResources()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r19 = r5.getQuantityString(r14, r0, r6)
            r0 = 2132019497(0x7f140929, float:1.967733E38)
            java.lang.String r20 = r11.getString(r0)
            java.lang.String r21 = r2.durationLabel(r4)
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$b r0 = new com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$b
            java.lang.String r5 = "setCrossFadeDuration(I)V"
            r6 = 0
            r4 = r1
            r1 = 1
            r14 = r3
            java.lang.Class<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel> r3 = com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.class
            r16 = r4
            java.lang.String r4 = "setCrossFadeDuration"
            r9 = r14
            r14 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            int r1 = r10.f49704b
            r22 = r0
            r16 = r1
            r17 = r13
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r12.add(r15)
            goto Le7
        Le5:
            r14 = r1
            r9 = r3
        Le7:
            com.apple.android.music.settings2.model.b$b$g r23 = new com.apple.android.music.settings2.model.b$b$g
            r0 = 2132019540(0x7f140954, float:1.9677418E38)
            java.lang.String r0 = r11.getString(r0)
            kotlin.jvm.internal.l.f(r0, r14)
            if (r9 != r7) goto Lf8
            r25 = 1
            goto Lfa
        Lf8:
            r25 = r8
        Lfa:
            Sa.p r1 = new Sa.p
            r1.<init>(r2, r8)
            r27 = 0
            r28 = 0
            r26 = 0
            r30 = 28
            r24 = r0
            r29 = r1
            r23.<init>(r24, r25, r26, r27, r28, r29, r30)
            r0 = r23
            r12.add(r0)
            com.apple.android.music.settings2.model.b$a r0 = new com.apple.android.music.settings2.model.b$a
            r1 = 59
            r2 = 0
            r0.<init>(r2, r12, r2, r1)
            java.util.List r0 = Bd.c.l(r0)
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final Qj.x0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.a> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a> r0 = r0.state
            return r0
    }
}

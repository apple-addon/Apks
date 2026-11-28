package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "enabled", "", "setCellularDataEnabled", "(Z)V", "allowed", "setStreamingAllowed", "setDownloadAllowed", "Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;", "currentState", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CellularDataSettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private final Qj.j0<com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b> _state;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b> state;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.CellularDataSettingsViewModel$1", f = "CellularDataSettingsViewModel.kt", l = {71}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.j0 f49697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f49698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.CellularDataSettingsViewModel f49699c;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.CellularDataSettingsViewModel$1$1", f = "CellularDataSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C0588a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b>, java.lang.Object> {
            public C0588a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a$a r0 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a$a
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a$a r0 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel.a.C0588a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r5)
                    com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r4 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b
                    ja.u0 r5 = p202ja.C5143u0.f60961a
                    r5.getClass()
                    ja.E0 r5 = p202ja.C5143u0.j()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    O2.e$a<java.lang.Boolean> r1 = p202ja.C5143u0.f60973n
                    java.lang.Object r5 = r5.d(r1, r0)
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    ja.E0 r1 = p202ja.C5143u0.j()
                    O2.e$a<java.lang.Boolean> r2 = p202ja.C5143u0.l
                    java.lang.Object r1 = r1.d(r2, r0)
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    ja.J r2 = p202ja.J.f60481a
                    r2.getClass()
                    ja.E0 r2 = p202ja.J.g()
                    O2.e$a<java.lang.Boolean> r3 = p202ja.J.f60484d
                    java.lang.Object r0 = r2.d(r3, r0)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    r4.<init>(r5, r1, r0)
                    return r4
            }
        }

        public a(com.apple.android.music.settings2.model.CellularDataSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.CellularDataSettingsViewModel.a> r2) {
                r0 = this;
                r0.f49699c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel r0 = r0.f49699c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a r0 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f49698b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                Qj.j0 r7 = r7.f49697a
                p020ai.r.b(r8)
                goto L39
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L17:
                p020ai.r.b(r8)
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel r8 = r7.f49699c
                Qj.j0 r8 = com.apple.android.music.settings2.model.CellularDataSettingsViewModel.access$get_state$p(r8)
                Xj.c r1 = Nj.Y.f13596a
                Xj.b r1 = Xj.b.f26480b
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a$a r3 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a$a
                r4 = 2
                r5 = 0
                r3.<init>(r4, r5)
                r7.f49697a = r8
                r7.f49698b = r2
                java.lang.Object r7 = Nj.C1699g.f(r1, r3, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                r6 = r8
                r8 = r7
                r7 = r6
            L39:
                r7.setValue(r8)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49702c;

        public b(boolean r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f49700a = r1
                r0.f49701b = r2
                r0.f49702c = r3
                return
        }

        public static com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b a(com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b r1, boolean r2, boolean r3, int r4) {
                r0 = r4 & 2
                if (r0 == 0) goto L6
                boolean r2 = r1.f49701b
            L6:
                r4 = r4 & 4
                if (r4 == 0) goto Lc
                boolean r3 = r1.f49702c
            Lc:
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r4 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b
                boolean r1 = r1.f49700a
                r4.<init>(r1, r2, r3)
                return r4
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r5 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b) r5
                boolean r1 = r5.f49700a
                boolean r3 = r4.f49700a
                if (r3 == r1) goto L13
                return r2
            L13:
                boolean r1 = r4.f49701b
                boolean r3 = r5.f49701b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                boolean r4 = r4.f49702c
                boolean r5 = r5.f49702c
                if (r4 == r5) goto L21
                return r2
            L21:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                boolean r0 = r3.f49700a
                int r0 = java.lang.Boolean.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f49701b
                int r0 = F9.j.b(r0, r1, r2)
                boolean r3 = r3.f49702c
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CellularDataUiState(isCellularDataEnabled="
                r0.<init>(r1)
                boolean r1 = r2.f49700a
                r0.append(r1)
                java.lang.String r1 = ", isStreamingAllowed="
                r0.append(r1)
                boolean r1 = r2.f49701b
                r0.append(r1)
                java.lang.String r1 = ", isDownloadAllowed="
                r0.append(r1)
                boolean r2 = r2.f49702c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.Boolean, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Boolean r1) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel r0 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel) r0
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel.access$setCellularDataEnabled(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.Boolean, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Boolean r1) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel r0 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel) r0
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel.access$setStreamingAllowed(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.Boolean, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Boolean r1) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel r0 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel) r0
                com.apple.android.music.settings2.model.CellularDataSettingsViewModel.access$setDownloadAllowed(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public CellularDataSettingsViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            com.apple.android.music.AppleMusicApplication r3 = (com.apple.android.music.AppleMusicApplication) r3
            ja.E0 r3 = r3.e()
            r2.settingsManager = r3
            r3 = 0
            Qj.y0 r0 = Qj.z0.a(r3)
            r2._state = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.state = r0
            u3.a r0 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a
            r1.<init>(r2, r3)
            r2 = 3
            Nj.C1699g.c(r0, r3, r3, r1, r2)
            return
    }

    public static final /* synthetic */ Qj.j0 access$get_state$p(com.apple.android.music.settings2.model.CellularDataSettingsViewModel r0) {
            Qj.j0<com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b> r0 = r0._state
            return r0
    }

    public static final /* synthetic */ void access$setCellularDataEnabled(com.apple.android.music.settings2.model.CellularDataSettingsViewModel r0, boolean r1) {
            r0.setCellularDataEnabled(r1)
            return
    }

    public static final /* synthetic */ void access$setDownloadAllowed(com.apple.android.music.settings2.model.CellularDataSettingsViewModel r0, boolean r1) {
            r0.setDownloadAllowed(r1)
            return
    }

    public static final /* synthetic */ void access$setStreamingAllowed(com.apple.android.music.settings2.model.CellularDataSettingsViewModel r0, boolean r1) {
            r0.setStreamingAllowed(r1)
            return
    }

    private final void setCellularDataEnabled(boolean r5) {
            r4 = this;
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r1 = p202ja.C5143u0.j()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r5)
            O2.e$a<java.lang.Boolean> r3 = p202ja.C5143u0.f60973n
            r1.h(r3, r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            p202ja.C5143u0.f60982x = r1
            r0.getClass()
            ja.E0 r0 = p202ja.C5143u0.j()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5143u0.l
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r5)
            r0.h(r1, r2)
            ja.J r0 = p202ja.J.f60481a
            r0.getClass()
            ja.E0 r0 = p202ja.J.g()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            O2.e$a<java.lang.Boolean> r2 = p202ja.J.f60484d
            r0.h(r2, r1)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r0.setCellularDataEnabled(r5)
            Qj.j0<com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b> r4 = r4._state
        L43:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b) r1
            if (r1 == 0) goto L52
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r1 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b
            r1.<init>(r5, r5, r5)
            goto L53
        L52:
            r1 = 0
        L53:
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L43
            return
    }

    private final void setDownloadAllowed(boolean r5) {
            r4 = this;
            ja.J r0 = p202ja.J.f60481a
            r0.getClass()
            ja.E0 r0 = p202ja.J.g()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            O2.e$a<java.lang.Boolean> r2 = p202ja.J.f60484d
            r0.h(r2, r1)
            Qj.j0<com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b> r4 = r4._state
        L14:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b) r1
            if (r1 == 0) goto L24
            r2 = 3
            r3 = 0
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r1 = com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b.a(r1, r3, r5, r2)
            goto L25
        L24:
            r1 = 0
        L25:
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L14
            return
    }

    private final void setStreamingAllowed(boolean r5) {
            r4 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            p202ja.C5143u0.f60982x = r0
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r0 = p202ja.C5143u0.j()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5143u0.l
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r5)
            r0.h(r1, r2)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r0.setCellularDataEnabled(r5)
            Qj.j0<com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b> r4 = r4._state
        L21:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b) r1
            if (r1 == 0) goto L31
            r2 = 5
            r3 = 0
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r1 = com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b.a(r1, r5, r3, r2)
            goto L32
        L31:
            r1 = 0
        L32:
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L21
            return
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems(com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b r22) {
            r21 = this;
            r0 = r22
            java.lang.String r1 = "currentState"
            kotlin.jvm.internal.l.g(r0, r1)
            android.app.Application r1 = r21.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            com.apple.android.music.settings2.model.b$a r2 = new com.apple.android.music.settings2.model.b$a
            r3 = 2132019168(0x7f1407e0, float:1.9676663E38)
            java.lang.String r6 = r1.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r6, r3)
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$c r7 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$c
            java.lang.String r12 = "setCellularDataEnabled(Z)V"
            r13 = 0
            r8 = 1
            java.lang.Class<com.apple.android.music.settings2.model.CellularDataSettingsViewModel> r10 = com.apple.android.music.settings2.model.CellularDataSettingsViewModel.class
            java.lang.String r11 = "setCellularDataEnabled"
            r9 = r21
            r7.<init>(r8, r9, r10, r11, r12, r13)
            com.apple.android.music.settings2.model.b$b$e r4 = new com.apple.android.music.settings2.model.b$b$e
            r9 = r7
            r7 = 0
            r8 = 0
            boolean r14 = r0.f49700a
            r10 = 12
            r5 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r6 = 2132019488(0x7f140920, float:1.9677312E38)
            java.lang.String r12 = r1.getString(r6)
            kotlin.jvm.internal.l.f(r12, r3)
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$d r14 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$d
            java.lang.String r19 = "setStreamingAllowed(Z)V"
            r20 = 0
            r15 = 1
            java.lang.Class<com.apple.android.music.settings2.model.CellularDataSettingsViewModel> r17 = com.apple.android.music.settings2.model.CellularDataSettingsViewModel.class
            java.lang.String r18 = "setStreamingAllowed"
            r16 = r21
            r14.<init>(r15, r16, r17, r18, r19, r20)
            com.apple.android.music.settings2.model.b$b$e r10 = new com.apple.android.music.settings2.model.b$b$e
            boolean r11 = r0.f49701b
            r13 = 0
            r16 = 4
            r15 = r14
            r14 = r5
            r10.<init>(r11, r12, r13, r14, r15, r16)
            r6 = r10
            r7 = 2132018314(0x7f14048a, float:1.9674931E38)
            java.lang.String r12 = r1.getString(r7)
            kotlin.jvm.internal.l.f(r12, r3)
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$e r14 = new com.apple.android.music.settings2.model.CellularDataSettingsViewModel$e
            java.lang.String r19 = "setDownloadAllowed(Z)V"
            r20 = 0
            r15 = 1
            java.lang.Class<com.apple.android.music.settings2.model.CellularDataSettingsViewModel> r17 = com.apple.android.music.settings2.model.CellularDataSettingsViewModel.class
            java.lang.String r18 = "setDownloadAllowed"
            r16 = r21
            r14.<init>(r15, r16, r17, r18, r19, r20)
            com.apple.android.music.settings2.model.b$b$e r10 = new com.apple.android.music.settings2.model.b$b$e
            boolean r11 = r0.f49702c
            r13 = 0
            r16 = 4
            r15 = r14
            r14 = r5
            r10.<init>(r11, r12, r13, r14, r15, r16)
            com.apple.android.music.settings2.model.b$b$e[] r0 = new com.apple.android.music.settings2.model.b.AbstractC0601b.e[]{r4, r6, r10}
            java.util.List r0 = p042bi.o.t(r0)
            r1 = 59
            r3 = 0
            r2.<init>(r3, r0, r3, r1)
            java.util.List r0 = Bd.c.l(r2)
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final Qj.x0<com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b> r0 = r0.state
            return r0
    }
}

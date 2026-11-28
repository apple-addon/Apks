package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/settings2/model/MotionSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "()Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MotionSettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private final Qj.j0<O2.e> _preferencesStateFlow;
    private final Qj.x0<O2.e> preferencesStateFlow;
    private final p202ja.E0 settingsManager;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.MotionSettingsViewModel$1", f = "MotionSettingsViewModel.kt", l = {25}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.MotionSettingsViewModel f49786b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.MotionSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0591a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.MotionSettingsViewModel f49787a;

            public C0591a(com.apple.android.music.settings2.model.MotionSettingsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49787a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    O2.e r1 = (O2.e) r1
                    com.apple.android.music.settings2.model.MotionSettingsViewModel r0 = r0.f49787a
                    Qj.j0 r0 = com.apple.android.music.settings2.model.MotionSettingsViewModel.access$get_preferencesStateFlow$p(r0)
                    java.lang.Object r0 = r0.emit(r1, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto L11
                    return r0
                L11:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(com.apple.android.music.settings2.model.MotionSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.MotionSettingsViewModel.a> r2) {
                r0 = this;
                r0.f49786b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.MotionSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.MotionSettingsViewModel$a
                com.apple.android.music.settings2.model.MotionSettingsViewModel r0 = r0.f49786b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.MotionSettingsViewModel$a r0 = (com.apple.android.music.settings2.model.MotionSettingsViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49785a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L32
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.settings2.model.MotionSettingsViewModel r5 = r4.f49786b
                ja.E0 r1 = r5.getSettingsManager()
                K2.i<O2.e> r1 = r1.f60418a
                Qj.g r1 = r1.getData()
                com.apple.android.music.settings2.model.MotionSettingsViewModel$a$a r3 = new com.apple.android.music.settings2.model.MotionSettingsViewModel$a$a
                r3.<init>(r5)
                r4.f49785a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L32
                return r0
            L32:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public MotionSettingsViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            com.apple.android.music.AppleMusicApplication r3 = (com.apple.android.music.AppleMusicApplication) r3
            ja.E0 r3 = r3.e()
            r2.settingsManager = r3
            r3 = 0
            Qj.y0 r0 = Qj.z0.a(r3)
            r2._preferencesStateFlow = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.preferencesStateFlow = r0
            u3.a r0 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.settings2.model.MotionSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.MotionSettingsViewModel$a
            r1.<init>(r2, r3)
            r2 = 3
            Nj.C1699g.c(r0, r3, r3, r1, r2)
            return
    }

    public static final /* synthetic */ Qj.j0 access$get_preferencesStateFlow$p(com.apple.android.music.settings2.model.MotionSettingsViewModel r0) {
            Qj.j0<O2.e> r0 = r0._preferencesStateFlow
            return r0
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems() {
            r11 = this;
            com.apple.android.music.settings2.model.b$a r0 = new com.apple.android.music.settings2.model.b$a
            android.app.Application r1 = r11.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            r2 = 2132018276(0x7f140464, float:1.9674854E38)
            java.lang.String r5 = r1.getString(r2)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            android.app.Application r2 = r11.getApplication()
            android.content.Context r2 = r2.getApplicationContext()
            r3 = 2132018277(0x7f140465, float:1.9674856E38)
            java.lang.String r6 = r2.getString(r3)
            Sa.N r4 = new Sa.N
            ja.u0 r2 = p202ja.C5143u0.f60961a
            r2.getClass()
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5143u0.f60966f
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4.<init>(r2, r3)
            com.apple.android.music.settings2.model.b$b$i r3 = new com.apple.android.music.settings2.model.b$b$i
            r8 = 24
            r7 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            android.app.Application r2 = r11.getApplication()
            android.content.Context r2 = r2.getApplicationContext()
            r4 = 2132019311(0x7f14086f, float:1.9676953E38)
            java.lang.String r7 = r2.getString(r4)
            kotlin.jvm.internal.l.f(r7, r1)
            android.app.Application r11 = r11.getApplication()
            android.content.Context r11 = r11.getApplicationContext()
            r1 = 2132019312(0x7f140870, float:1.9676955E38)
            java.lang.String r8 = r11.getString(r1)
            Sa.N r6 = new Sa.N
            O2.e$a<java.lang.Boolean> r11 = p202ja.C5143u0.f60967g
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r6.<init>(r11, r1)
            com.apple.android.music.settings2.model.b$b$i r5 = new com.apple.android.music.settings2.model.b$b$i
            r10 = 24
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            com.apple.android.music.settings2.model.b$b$i[] r11 = new com.apple.android.music.settings2.model.b.AbstractC0601b.i[]{r3, r5}
            java.util.List r11 = p042bi.o.t(r11)
            r1 = 59
            r2 = 0
            r0.<init>(r2, r11, r2, r1)
            java.util.List r11 = Bd.c.l(r0)
            return r11
    }

    public final Qj.x0<O2.e> getPreferencesStateFlow() {
            r0 = this;
            Qj.x0<O2.e> r0 = r0.preferencesStateFlow
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }
}

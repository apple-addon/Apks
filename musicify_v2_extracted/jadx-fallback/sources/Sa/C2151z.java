package Sa;

/* JADX INFO: renamed from: Sa.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2151z implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19323a;

    public /* synthetic */ C2151z(int r1) {
            r0 = this;
            r0.f19323a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C2151z(com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r1) {
            r0 = this;
            r1 = 2
            r0.f19323a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            r0 = 3
            r1 = 8
            r2 = 0
            r3 = 9
            r4 = 1
            r5 = 7
            int r13 = r13.f19323a
            switch(r13) {
                case 0: goto L118;
                case 1: goto L10e;
                case 2: goto Lfc;
                case 3: goto Lf5;
                case 4: goto Lee;
                case 5: goto L79;
                default: goto Ld;
            }
        Ld:
            gk.g r14 = (gk.g) r14
            java.lang.String r13 = "$this$Json"
            kotlin.jvm.internal.l.g(r14, r13)
            java.lang.String r13 = "type"
            r14.f58917h = r13
            r14.f58912c = r4
            ik.e r13 = new ik.e
            r13.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.common.views.N0 r6 = new com.apple.android.music.common.views.N0
            r6.<init>(r5)
            java.lang.String r7 = "kClass"
            kotlin.jvm.internal.l.g(r1, r7)
            java.lang.String r7 = "provider"
            kotlin.jvm.internal.l.g(r6, r7)
            ik.a$b r7 = new ik.a$b
            r7.<init>(r6)
            ik.e.c(r13, r1, r7)
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r1 = com.apple.android.music.mediaapi.models.MediaEntity.class
            vi.d r1 = r0.b(r1)
            ik.b r6 = new ik.b
            r6.<init>(r1)
            S.k r1 = new S.k
            r1.<init>(r5)
            r6.b(r1)
            r6.a(r13)
            java.lang.Class<com.apple.android.music.mediaapi.models.anthem.Operation> r1 = com.apple.android.music.mediaapi.models.anthem.Operation.class
            vi.d r0 = r0.b(r1)
            ik.b r1 = new ik.b
            r1.<init>(r0)
            Q9.k r0 = new Q9.k
            r0.<init>(r3)
            r1.b(r0)
            r1.a(r13)
            ik.c r13 = r13.a()
            r14.f58920k = r13
            r14.f58916g = r4
            r14.f58913d = r4
            r14.f58919j = r2
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L79:
            android.content.Context r14 = (android.content.Context) r14
            java.lang.String r13 = "context"
            kotlin.jvm.internal.l.g(r14, r13)
            N5.Q r7 = new N5.Q
            r7.<init>(r14, r1)
            java.util.LinkedHashSet r13 = N2.j.f12677a
            java.lang.String r6 = "keysToMigrate"
            kotlin.jvm.internal.l.g(r13, r6)
            r8 = r6
            M2.b r6 = new M2.b
            N2.i r9 = new N2.i
            r10 = 0
            r9.<init>(r13, r10)
            r13 = r10
            N2.h r10 = new N2.h
            r10.<init>(r0, r13)
            r13 = r8
            java.util.LinkedHashSet r8 = M2.c.f11975a
            kotlin.jvm.internal.l.g(r8, r13)
            r11 = 0
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            java.lang.String r13 = "preferences"
            M2.b r13 = N2.j.a(r14, r13)
            java.lang.String r7 = "foothill"
            M2.b r7 = N2.j.a(r14, r7)
            java.lang.String r8 = "storeservices"
            M2.b r14 = N2.j.a(r14, r8)
            ja.c r8 = p202ja.C5107c.f60731a
            r8.getClass()
            ja.u0 r8 = p202ja.C5143u0.f60961a
            r8.getClass()
            ja.r r8 = p202ja.r.f60901a
            r8.getClass()
            K2.e[] r3 = new K2.InterfaceC1577e[r3]
            r3[r2] = r6
            r3[r4] = r13
            r13 = 2
            r3[r13] = r7
            r3[r0] = r14
            ja.c$c r13 = p202ja.C5107c.f60740e0
            r14 = 4
            r3[r14] = r13
            ja.i0$g r13 = p202ja.C5120i0.f60854v
            r14 = 5
            r3[r14] = r13
            ja.c$d r13 = p202ja.C5107c.f60746h0
            r14 = 6
            r3[r14] = r13
            ja.u0$h r13 = p202ja.C5143u0.f60960E
            r3[r5] = r13
            ja.r$c r13 = p202ja.r.f60918s
            r3[r1] = r13
            java.util.List r13 = p042bi.o.t(r3)
            return r13
        Lee:
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r14 = (com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type) r14
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r13 = com.apple.mediaservices.amsuikit.pageview.PageView.a(r14)
            return r13
        Lf5:
            com.apple.mediaservices.amskit.bindings.Session r14 = (com.apple.mediaservices.amskit.bindings.Session) r14
            com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl r13 = com.apple.mediaservices.amskit.AMSKit.a(r14)
            return r13
        Lfc:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r13 = r14.booleanValue()
            int r14 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r14 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            r14.setAlwaysPlayHLS(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L10e:
            java.lang.Throwable r14 = (java.lang.Throwable) r14
            int r13 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            java.util.Objects.toString(r14)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L118:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r13 = r14.booleanValue()
            kotlin.Unit r13 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.h(r13)
            return r13
    }
}

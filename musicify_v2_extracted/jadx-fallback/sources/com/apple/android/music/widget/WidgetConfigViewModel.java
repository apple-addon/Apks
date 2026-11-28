package com.apple.android.music.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\b'\u0018\u0000 *2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH¤@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR+\u0010#\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@DX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR/\u0010)\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e8G@DX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSelections", "saveAndFinish", "()V", "", "appWidgetId", "I", "getAppWidgetId", "()I", "", "<set-?>", "useDeviceTheme$delegate", "Lz0/t0;", "getUseDeviceTheme", "()Z", "setUseDeviceTheme", "(Z)V", "useDeviceTheme", "vibrantBackgroundAllowed$delegate", "getVibrantBackgroundAllowed", "setVibrantBackgroundAllowed", "vibrantBackgroundAllowed", "previewReady$delegate", "getPreviewReady", "setPreviewReady", "previewReady", "previewTitleRes$delegate", "getPreviewTitleRes", "()Ljava/lang/Integer;", "setPreviewTitleRes", "(Ljava/lang/Integer;)V", "previewTitleRes", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class WidgetConfigViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 0;
    public static final com.apple.android.music.widget.WidgetConfigViewModel.b Companion = null;
    private static final long PREVIEW_TIMEOUT_MS = 3000;
    private static final java.lang.String TAG = "WidgetConfigViewModel";
    private final int appWidgetId;
    private final p506z0.InterfaceC7000t0 previewReady$delegate;
    private final p506z0.InterfaceC7000t0 previewTitleRes$delegate;
    private final p506z0.InterfaceC7000t0 useDeviceTheme$delegate;
    private final p506z0.InterfaceC7000t0 vibrantBackgroundAllowed$delegate;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetConfigViewModel$2", f = "WidgetConfigViewModel.kt", l = {67, 71, 81}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.widget.WidgetConfigViewModel f51579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f51581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.WidgetConfigViewModel f51582d;

        /* JADX INFO: renamed from: com.apple.android.music.widget.WidgetConfigViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.widget.WidgetConfigViewModel$2$timeoutJob$1", f = "WidgetConfigViewModel.kt", l = {76}, m = "invokeSuspend")
        public static final class C0621a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51583a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.widget.WidgetConfigViewModel f51584b;

            public C0621a(com.apple.android.music.widget.WidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.WidgetConfigViewModel.a.C0621a> r2) {
                    r0 = this;
                    r0.f51584b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.widget.WidgetConfigViewModel$a$a r1 = new com.apple.android.music.widget.WidgetConfigViewModel$a$a
                    com.apple.android.music.widget.WidgetConfigViewModel r0 = r0.f51584b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.widget.WidgetConfigViewModel$a$a r0 = (com.apple.android.music.widget.WidgetConfigViewModel.a.C0621a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f51583a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r6)
                    goto L23
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L15:
                    p020ai.r.b(r6)
                    r5.f51583a = r2
                    r3 = 3000(0xbb8, double:1.482E-320)
                    java.lang.Object r6 = Nj.S.b(r3, r5)
                    if (r6 != r0) goto L23
                    return r0
                L23:
                    com.apple.android.music.widget.WidgetConfigViewModel r5 = r5.f51584b
                    r5.setPreviewReady(r2)
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        public a(com.apple.android.music.widget.WidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.WidgetConfigViewModel.a> r2) {
                r0 = this;
                r0.f51582d = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.widget.WidgetConfigViewModel$a r0 = new com.apple.android.music.widget.WidgetConfigViewModel$a
                com.apple.android.music.widget.WidgetConfigViewModel r1 = r1.f51582d
                r0.<init>(r1, r3)
                r0.f51581c = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.widget.WidgetConfigViewModel$a r0 = (com.apple.android.music.widget.WidgetConfigViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f51580b
                com.apple.android.music.widget.WidgetConfigViewModel r2 = r10.f51582d
                r3 = 3
                r4 = 0
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L3a
                if (r1 == r6) goto L30
                if (r1 == r5) goto L26
                if (r1 != r3) goto L1e
                java.lang.Object r10 = r10.f51581c
                Nj.r0 r10 = (Nj.InterfaceC1721r0) r10
                p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L1b
                goto L9b
            L1b:
                r11 = move-exception
                goto La8
            L1e:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L26:
                com.apple.android.music.widget.WidgetConfigViewModel r1 = r10.f51579a
                java.lang.Object r5 = r10.f51581c
                Nj.G r5 = (Nj.G) r5
                p020ai.r.b(r11)
                goto L7b
            L30:
                com.apple.android.music.widget.WidgetConfigViewModel r1 = r10.f51579a
                java.lang.Object r7 = r10.f51581c
                Nj.G r7 = (Nj.G) r7
                p020ai.r.b(r11)
                goto L5f
            L3a:
                p020ai.r.b(r11)
                java.lang.Object r11 = r10.f51581c
                Nj.G r11 = (Nj.G) r11
                O2.e$a<java.lang.String> r1 = p202ja.h1.f60826a
                r10.f51581c = r11
                r10.f51579a = r2
                r10.f51580b = r6
                ja.E0 r1 = p202ja.h1.c()
                java.lang.Boolean r7 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r8 = p202ja.h1.f60827b
                Qj.g r1 = r1.c(r8, r7)
                java.lang.Object r1 = com.apple.android.music.library3.Q0.v(r1, r10)
                if (r1 != r0) goto L5c
                goto L99
            L5c:
                r7 = r11
                r11 = r1
                r1 = r2
            L5f:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                r1.setUseDeviceTheme(r11)
                Qj.b0 r11 = p202ja.h1.a()
                r10.f51581c = r7
                r10.f51579a = r2
                r10.f51580b = r5
                java.lang.Object r11 = com.apple.android.music.library3.Q0.v(r11, r10)
                if (r11 != r0) goto L79
                goto L99
            L79:
                r1 = r2
                r5 = r7
            L7b:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                r1.setVibrantBackgroundAllowed(r11)
                com.apple.android.music.widget.WidgetConfigViewModel$a$a r11 = new com.apple.android.music.widget.WidgetConfigViewModel$a$a
                r11.<init>(r2, r4)
                Nj.J0 r11 = Nj.C1699g.c(r5, r4, r4, r11, r3)
                r10.f51581c = r11     // Catch: java.lang.Throwable -> La4
                r10.f51579a = r4     // Catch: java.lang.Throwable -> La4
                r10.f51580b = r3     // Catch: java.lang.Throwable -> La4
                java.lang.Object r10 = r2.loadPreview(r10)     // Catch: java.lang.Throwable -> La4
                if (r10 != r0) goto L9a
            L99:
                return r0
            L9a:
                r10 = r11
            L9b:
                r10.a(r4)
                r2.setPreviewReady(r6)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            La4:
                r10 = move-exception
                r9 = r11
                r11 = r10
                r10 = r9
            La8:
                r10.a(r4)
                r2.setPreviewReady(r6)
                throw r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetConfigViewModel$saveAndFinish$1", f = "WidgetConfigViewModel.kt", l = {114}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.WidgetConfigViewModel f51586b;

        public c(com.apple.android.music.widget.WidgetConfigViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.WidgetConfigViewModel.c> r2) {
                r0 = this;
                r0.f51586b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.widget.WidgetConfigViewModel$c r1 = new com.apple.android.music.widget.WidgetConfigViewModel$c
                com.apple.android.music.widget.WidgetConfigViewModel r0 = r0.f51586b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.widget.WidgetConfigViewModel$c r0 = (com.apple.android.music.widget.WidgetConfigViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f51585a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f51585a = r2
                com.apple.android.music.widget.WidgetConfigViewModel r4 = r3.f51586b
                java.lang.Object r3 = r4.saveSelections(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.WidgetConfigViewModel f51587a;

        public d(com.apple.android.music.widget.WidgetConfigViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f51587a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.widget.WidgetConfigViewModel.access$getTAG$cp()
                com.apple.android.music.widget.WidgetConfigViewModel r0 = r0.f51587a
                r1 = 1
                r0.setPreviewReady(r1)
                return
        }
    }

    static {
            com.apple.android.music.widget.WidgetConfigViewModel$b r0 = new com.apple.android.music.widget.WidgetConfigViewModel$b
            r0.<init>()
            com.apple.android.music.widget.WidgetConfigViewModel.Companion = r0
            return
    }

    public WidgetConfigViewModel(android.app.Application r4, androidx.lifecycle.SavedStateHandle r5) {
            r3 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r5, r0)
            r3.<init>(r4)
            java.lang.String r4 = "appWidgetId"
            java.lang.Object r4 = r5.a(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L1c
            int r4 = r4.intValue()
            goto L1d
        L1c:
            r4 = 0
        L1d:
            r3.appWidgetId = r4
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r5)
            r3.useDeviceTheme$delegate = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.C0 r0 = C4.f.h(r0)
            r3.vibrantBackgroundAllowed$delegate = r0
            z0.C0 r5 = C4.f.h(r5)
            r3.previewReady$delegate = r5
            r5 = 0
            if (r4 == 0) goto L4a
            u3.a r4 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.widget.WidgetConfigViewModel$d r0 = new com.apple.android.music.widget.WidgetConfigViewModel$d
            r0.<init>(r3)
            com.apple.android.music.widget.WidgetConfigViewModel$a r1 = new com.apple.android.music.widget.WidgetConfigViewModel$a
            r1.<init>(r3, r5)
            r2 = 2
            Nj.C1699g.c(r4, r0, r5, r1, r2)
        L4a:
            z0.C0 r4 = C4.f.h(r5)
            r3.previewTitleRes$delegate = r4
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.widget.WidgetConfigViewModel.TAG
            return r0
    }

    public static java.lang.Object saveSelections$suspendImpl(com.apple.android.music.widget.WidgetConfigViewModel r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            boolean r3 = r2.getVibrantBackgroundAllowed()
            p202ja.h1.d(r3)
            mc.O r3 = p263mc.O.f65263a
            boolean r2 = r2.getUseDeviceTheme()
            r3.getClass()
            Qj.y0 r3 = p263mc.O.f65275n
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r3.getClass()
            r1 = 0
            r3.j(r1, r0)
            ja.E0 r3 = p202ja.h1.c()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            O2.e$a<java.lang.Boolean> r0 = p202ja.h1.f60827b
            r3.h(r0, r2)
            p263mc.O.l()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final int getAppWidgetId() {
            r0 = this;
            int r0 = r0.appWidgetId
            return r0
    }

    public final boolean getPreviewReady() {
            r0 = this;
            z0.t0 r0 = r0.previewReady$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final java.lang.Integer getPreviewTitleRes() {
            r0 = this;
            z0.t0 r0 = r0.previewTitleRes$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            return r0
    }

    public final boolean getUseDeviceTheme() {
            r0 = this;
            z0.t0 r0 = r0.useDeviceTheme$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean getVibrantBackgroundAllowed() {
            r0 = this;
            z0.t0 r0 = r0.vibrantBackgroundAllowed$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public abstract java.lang.Object loadPreview(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);

    public final void saveAndFinish() {
            r4 = this;
            mc.O r0 = p263mc.O.f65263a
            com.apple.android.music.widget.WidgetConfigViewModel$c r1 = new com.apple.android.music.widget.WidgetConfigViewModel$c
            r2 = 0
            r1.<init>(r4, r2)
            r0.getClass()
            Nj.J0 r4 = p263mc.O.f65265c
            if (r4 == 0) goto L12
            r4.a(r2)
        L12:
            Uj.d r4 = p263mc.O.f65266d
            Nj.D$a r0 = Nj.D.a.f13561a
            mc.P r3 = new mc.P
            r3.<init>(r0)
            r0 = 2
            Nj.J0 r4 = Nj.C1699g.c(r4, r3, r2, r1, r0)
            p263mc.O.f65265c = r4
            return
    }

    public java.lang.Object saveSelections(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            java.lang.Object r0 = saveSelections$suspendImpl(r0, r1)
            return r0
    }

    public final void setPreviewReady(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.previewReady$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setPreviewTitleRes(java.lang.Integer r1) {
            r0 = this;
            z0.t0 r0 = r0.previewTitleRes$delegate
            r0.setValue(r1)
            return
    }

    public final void setUseDeviceTheme(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.useDeviceTheme$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void setVibrantBackgroundAllowed(boolean r1) {
            r0 = this;
            z0.t0 r0 = r0.vibrantBackgroundAllowed$delegate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }
}

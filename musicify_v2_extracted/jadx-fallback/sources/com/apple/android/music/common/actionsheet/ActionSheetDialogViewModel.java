package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u001d\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001f\u0010\u000fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/model/BaseContentItem;", "item", "", "isItemAllowedInML", "(Lcom/apple/android/music/model/BaseContentItem;)Z", "Lcom/apple/android/music/common/activity/BaseActivity;", "activity", "", "showMaxPinItemsReachedDialog", "(Lcom/apple/android/music/common/activity/BaseActivity;)V", "showAutomaticallyDownloadLibraryPinsConfirmDialog", "Landroid/content/Context;", "context", "Ljava/util/Locale;", "desiredLocale", "Landroid/content/res/Resources;", "getLocalizedResources", "(Landroid/content/Context;Ljava/util/Locale;)Landroid/content/res/Resources;", "", "defaultPinAction", "pinOperation", "LF9/o$b;", "callback", "setPinLibraryItemStatus", "(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;)V", "showDownloadLibraryPinDialog", "Lcom/apple/android/music/common/actionsheet/t;", "dataSource", "Lcom/apple/android/music/common/actionsheet/t;", "getDataSource", "()Lcom/apple/android/music/common/actionsheet/t;", "setDataSource", "(Lcom/apple/android/music/common/actionsheet/t;)V", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionSheetDialogViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.a Companion = null;
    private static final int SHOW_DOWNLOAD_PINNED_ITEMS_DIALOG_AT_SECOND_ITEM = 2;
    private static final java.lang.String TAG = "ActionSheetDialogViewModel";
    private com.apple.android.music.common.actionsheet.C3428t dataSource;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$setPinLibraryItemStatus$2", f = "ActionSheetDialogViewModel.kt", l = {87, 103}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.medialibrary.library.MediaLibrary f40759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f40760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f40761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f40762d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel f40763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f40764f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.BaseContentItem f40765g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f40766h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ F9.o.b f40767j;

        public c(int r1, com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r2, com.apple.android.music.common.activity.BaseActivity r3, com.apple.android.music.model.BaseContentItem r4, int r5, F9.o.b r6, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.c> r7) {
                r0 = this;
                r0.f40762d = r1
                r0.f40763e = r2
                r0.f40764f = r3
                r0.f40765g = r4
                r0.f40766h = r5
                r0.f40767j = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$c r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$c
                int r5 = r8.f40766h
                F9.o$b r6 = r8.f40767j
                int r1 = r8.f40762d
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r2 = r8.f40763e
                com.apple.android.music.common.activity.BaseActivity r3 = r8.f40764f
                com.apple.android.music.model.BaseContentItem r4 = r8.f40765g
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$c r0 = (com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f40761c
                java.lang.String r2 = "toSuspendable(...)"
                int r3 = r12.f40762d
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L26
                if (r1 == r5) goto L1d
                if (r1 != r4) goto L15
                p020ai.r.b(r13)
                goto Lf6
            L15:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1d:
                long r5 = r12.f40760b
                com.apple.android.medialibrary.library.MediaLibrary r1 = r12.f40759a
                p020ai.r.b(r13)
                goto Lb6
            L26:
                p020ai.r.b(r13)
                com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
                if (r1 != 0) goto L35
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.access$getTAG$cp()
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L35:
                long r6 = java.lang.System.currentTimeMillis()
                if (r3 != r5) goto Lcc
                r13 = r1
                com.apple.android.medialibrary.library.a r13 = (com.apple.android.medialibrary.library.a) r13
                boolean r8 = r13.r()
                if (r8 == 0) goto L8f
                int r8 = F6.h.f3928g
                com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r8 = r13.f37778g
                java.lang.String r9 = "library"
                kotlin.jvm.internal.l.g(r8, r9)
                java.lang.String r9 = "idGenerator"
                E5.b r10 = r13.f37776e
                kotlin.jvm.internal.l.g(r10, r9)
                F6.h r9 = new F6.h
                java.lang.Object r10 = r10.f3194a
                java.util.concurrent.atomic.AtomicInteger r10 = (java.util.concurrent.atomic.AtomicInteger) r10
                int r10 = r10.getAndIncrement()
                r9.<init>(r8, r13, r10)
                java.util.concurrent.ExecutorService r8 = F6.n.f3939e
                Oh.o r10 = Wh.a.f25060a
                Oh.d r10 = new Oh.d
                r10.<init>(r8)
                Mh.o r8 = r9.l(r10)
                G6.i r10 = new G6.i
                E6.a r13 = r13.f37775d
                r10.<init>(r9, r13)
                Mh.f r11 = new Mh.f
                r11.<init>(r8, r10)
                G6.h r8 = new G6.h
                r8.<init>(r9, r13)
                Mh.d r10 = new Mh.d
                r10.<init>(r11, r8)
                G6.j r8 = new G6.j
                r8.<init>(r9, r13)
                Mh.g r13 = new Mh.g
                r13.<init>(r10, r8)
                goto La8
            L8f:
                A6.b r8 = new A6.b
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                java.lang.String r10 = "pinLimitReached error, state = "
                r9.<init>(r10)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r13 = r13.f37779h
                r9.append(r13)
                java.lang.String r13 = r9.toString()
                r8.<init>(r13)
                Mh.h r13 = p522zh.m.e(r8)
            La8:
                r12.f40759a = r1
                r12.f40760b = r6
                r12.f40761c = r5
                java.lang.Object r13 = com.apple.android.music.utils.P0.a(r13, r12)
                if (r13 != r0) goto Lb5
                goto Lf5
            Lb5:
                r5 = r6
            Lb6:
                kotlin.jvm.internal.l.f(r13, r2)
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 == 0) goto Lcb
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r13 = r12.f40763e
                com.apple.android.music.common.activity.BaseActivity r12 = r12.f40764f
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.access$showMaxPinItemsReachedDialog(r13, r12)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            Lcb:
                r6 = r5
            Lcc:
                com.apple.android.music.model.BaseContentItem r13 = r12.f40765g
                M6.d r5 = M6.d.a(r13)
                if (r5 == 0) goto Ldc
                int r8 = r12.f40766h
                r5.f(r8)
                r5.g(r3)
            Ldc:
                java.util.List r3 = Bd.c.l(r5)
                java.util.List r13 = Bd.c.l(r13)
                zh.m r13 = r1.s(r3, r13)
                r1 = 0
                r12.f40759a = r1
                r12.f40760b = r6
                r12.f40761c = r4
                java.lang.Object r13 = com.apple.android.music.utils.P0.a(r13, r12)
                if (r13 != r0) goto Lf6
            Lf5:
                return r0
            Lf6:
                kotlin.jvm.internal.l.f(r13, r2)
                com.apple.android.medialibrary.results.c r13 = (com.apple.android.medialibrary.results.c) r13
                com.apple.android.medialibrary.results.SVMediaError r13 = r13.f37816a
                com.apple.android.medialibrary.results.SVMediaError$a r0 = r13.code()
                com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
                if (r0 != r1) goto L148
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.access$getTAG$cp()
                java.lang.System.currentTimeMillis()
                F9.o$b r12 = r12.f40767j
                if (r12 == 0) goto L13c
                com.apple.android.music.common.actionsheet.i r12 = (com.apple.android.music.common.actionsheet.C3417i) r12
                com.apple.android.music.common.actionsheet.e r12 = r12.f40964a
                com.apple.android.music.model.CollectionItemView r13 = r12.f40944W
                r13.isDownloaded()
                com.apple.android.music.model.CollectionItemView r13 = r12.f40944W
                r13.getTitle()
                ja.Y r13 = p202ja.Y.f60604a
                r13.getClass()
                ja.E0 r13 = p202ja.Y.j()
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r1 = p202ja.Y.f60605b
                java.lang.Object r13 = r13.d(r1, r0)
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                r13.getClass()
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r13 = r12.f40948a0
                com.apple.android.music.common.activity.BaseActivity r12 = r12.K()
                r13.showDownloadLibraryPinDialog(r12)
            L13c:
                P9.e r12 = new P9.e
                com.apple.android.music.viewmodel.g r13 = com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY
                r0 = 0
                r12.<init>(r13, r0)
                P9.f.a(r12)
                goto L165
            L148:
                java.lang.String r12 = com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.access$getTAG$cp()
                com.apple.android.medialibrary.results.SVMediaError$a r13 = r13.code()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SetItemPinMLAction: error "
                r0.<init>(r1)
                r0.append(r13)
                java.lang.String r13 = r0.toString()
                int r12 = android.util.Log.e(r12, r13)
                Nj.K.c(r12)
            L165:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$showDownloadLibraryPinDialog$2", f = "ActionSheetDialogViewModel.kt", l = {147, 152}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel f40769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f40770c;

        public e(com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r1, com.apple.android.music.common.activity.BaseActivity r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.e> r3) {
                r0 = this;
                r0.f40769b = r1
                r0.f40770c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$e r2 = new com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$e
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r0 = r1.f40769b
                com.apple.android.music.common.activity.BaseActivity r1 = r1.f40770c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$e r0 = (com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f40768a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1c
                if (r1 == r2) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r5)
                goto L58
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                p020ai.r.b(r5)
                goto L35
            L1c:
                p020ai.r.b(r5)
                ja.Y r5 = p202ja.Y.f60604a
                r4.f40768a = r2
                r5.getClass()
                ja.E0 r5 = p202ja.Y.j()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r2 = p202ja.Y.f60605b
                java.lang.Object r5 = r5.e(r2, r1, r4)
                if (r5 != r0) goto L35
                goto L57
            L35:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L40
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L40:
                com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
                if (r5 == 0) goto L4e
                r1 = 0
                com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
                zh.m r5 = r5.l0(r1)
                goto L4f
            L4e:
                r5 = 0
            L4f:
                r4.f40768a = r3
                java.lang.Object r5 = com.apple.android.music.utils.P0.a(r5, r4)
                if (r5 != r0) goto L58
            L57:
                return r0
            L58:
                com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
                int r5 = r5.getItemCount()
                if (r5 != r3) goto L67
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r5 = r4.f40769b
                com.apple.android.music.common.activity.BaseActivity r4 = r4.f40770c
                com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.access$showAutomaticallyDownloadLibraryPinsConfirmDialog(r5, r4)
            L67:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$a r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$a
            r0.<init>()
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.Companion = r0
            return
    }

    public ActionSheetDialogViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.common.activity.BaseActivity r0, com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r1, android.view.View r2) {
            showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$7(r0, r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.TAG
            return r0
    }

    public static final /* synthetic */ void access$showAutomaticallyDownloadLibraryPinsConfirmDialog(com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r0, com.apple.android.music.common.activity.BaseActivity r1) {
            r0.showAutomaticallyDownloadLibraryPinsConfirmDialog(r1)
            return
    }

    public static final /* synthetic */ void access$showMaxPinItemsReachedDialog(com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r0, com.apple.android.music.common.activity.BaseActivity r1) {
            r0.showMaxPinItemsReachedDialog(r1)
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r0, com.apple.android.music.common.activity.BaseActivity r1, com.apple.android.music.common.activity.BaseActivity r2, android.view.View r3) {
            showMaxPinItemsReachedDialog$lambda$3$lambda$2(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.common.activity.BaseActivity r0, com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r1, android.view.View r2) {
            showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$5(r0, r1, r2)
            return
    }

    private final android.content.res.Resources getLocalizedResources(android.content.Context r2, java.util.Locale r3) {
            r1 = this;
            android.content.res.Resources r1 = r2.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            java.lang.String r0 = "getConfiguration(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            android.content.res.Configuration r0 = new android.content.res.Configuration
            r0.<init>(r1)
            r0.setLocale(r3)
            android.content.Context r1 = r2.createConfigurationContext(r0)
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r2 = "getResources(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    private final boolean isItemAllowedInML(com.apple.android.music.model.BaseContentItem r1) {
            r0 = this;
            if (r1 == 0) goto L1f
            boolean r0 = A.b.g()
            if (r0 == 0) goto L1f
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L1f
            int r0 = r1.getContentType()
            boolean r0 = F9.o.r(r0)
            if (r0 == 0) goto L1f
            r0 = 1
            return r0
        L1f:
            r0 = 0
            return r0
    }

    public static /* synthetic */ void setPinLibraryItemStatus$default(com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r6, com.apple.android.music.common.activity.BaseActivity r7, com.apple.android.music.model.BaseContentItem r8, int r9, int r10, F9.o.b r11, int r12, java.lang.Object r13) {
            r12 = r12 & 16
            if (r12 == 0) goto L5
            r11 = 0
        L5:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.setPinLibraryItemStatus(r1, r2, r3, r4, r5)
            return
    }

    private final void showAutomaticallyDownloadLibraryPinsConfirmDialog(com.apple.android.music.common.activity.BaseActivity r9) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$e r1 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            r2 = 0
            if (r9 == 0) goto L13
            r3 = 2132018688(0x7f140600, float:1.967569E38)
            java.lang.String r3 = r9.getString(r3)
            goto L14
        L13:
            r3 = r2
        L14:
            if (r9 == 0) goto L1e
            r4 = 2132018687(0x7f1405ff, float:1.9675688E38)
            java.lang.String r4 = r9.getString(r4)
            goto L1f
        L1e:
            r4 = r2
        L1f:
            com.apple.android.music.commerce.fragments.b$d r5 = new com.apple.android.music.commerce.fragments.b$d
            if (r9 == 0) goto L2b
            r6 = 2132019095(0x7f140797, float:1.9676515E38)
            java.lang.String r6 = r9.getString(r6)
            goto L2c
        L2b:
            r6 = r2
        L2c:
            com.apple.android.music.common.actionsheet.y r7 = new com.apple.android.music.common.actionsheet.y
            r7.<init>(r8, r9)
            r5.<init>(r6, r7)
            r0.add(r5)
            com.apple.android.music.commerce.fragments.b$d r5 = new com.apple.android.music.commerce.fragments.b$d
            if (r9 == 0) goto L42
            r2 = 2132017802(0x7f14028a, float:1.9673893E38)
            java.lang.String r2 = r9.getString(r2)
        L42:
            com.apple.android.music.common.actionsheet.z r6 = new com.apple.android.music.common.actionsheet.z
            r7 = 0
            r6.<init>(r9, r8, r7)
            r5.<init>(r2, r6)
            r0.add(r5)
            if (r9 == 0) goto L65
            com.apple.android.music.commerce.fragments.b$c r8 = new com.apple.android.music.commerce.fragments.b$c
            r8.<init>()
            r8.f40223a = r3
            r8.f40224b = r4
            r8.f40225c = r0
            r0 = 1
            r8.f40226d = r0
            if (r1 == 0) goto L62
            r8.f40228f = r1
        L62:
            r9.l0(r8)
        L65:
            return
    }

    private static final void showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$5(com.apple.android.music.common.activity.BaseActivity r12, com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r13, android.view.View r14) {
            com.apple.android.music.AppleMusicApplication r14 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r14 = com.apple.android.music.AppleMusicApplication.a.a()
            L6.a r14 = L6.a.d(r14)
            r0 = 0
            r14.c(r0)
            ja.Y r14 = p202ja.Y.f60604a
            r14.getClass()
            ja.E0 r14 = p202ja.Y.j()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r1 = p202ja.Y.f60605b
            r14.h(r1, r0)
            if (r12 == 0) goto L84
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r14 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r0 = r14.getActionName()
            java.lang.String r1 = "actionType"
            r11.put(r1, r0)
            java.lang.String r0 = "targetId"
            java.lang.String r1 = "NotNow"
            r11.put(r0, r1)
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "US"
            kotlin.jvm.internal.l.f(r0, r1)
            android.content.res.Resources r13 = r13.getLocalizedResources(r12, r0)
            r0 = 2132018688(0x7f140600, float:1.967569E38)
            java.lang.String r0 = r13.getString(r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r2 = " "
            java.lang.String r3 = ""
            java.lang.String r5 = Gj.w.B(r0, r2, r3)
            r0 = 2132018687(0x7f1405ff, float:1.9675688E38)
            java.lang.String r6 = r13.getString(r0)
            kotlin.jvm.internal.l.f(r6, r1)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.DOWNLOAD_PINS
            java.lang.String r3 = r13.getId()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.OK_CANCEL
            java.lang.String r4 = r13.getDialogType()
            java.lang.String r13 = "Turn On"
            java.lang.String r0 = "Not Now"
            java.lang.String[] r7 = new java.lang.String[]{r13, r0}
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r9 = r13.getTargetName()
            java.lang.String r10 = r14.getActionName()
            java.lang.String r8 = "NotNow"
            r2 = r12
            com.apple.android.music.metrics.b.y(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L84:
            return
    }

    private static final void showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$7(com.apple.android.music.common.activity.BaseActivity r12, com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r13, android.view.View r14) {
            com.apple.android.music.AppleMusicApplication r14 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r14 = com.apple.android.music.AppleMusicApplication.a.a()
            L6.a r14 = L6.a.d(r14)
            r0 = 1
            r14.c(r0)
            ja.Y r14 = p202ja.Y.f60604a
            r14.getClass()
            ja.E0 r14 = p202ja.Y.j()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r1 = p202ja.Y.f60605b
            r14.h(r1, r0)
            if (r12 == 0) goto L84
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r14 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r0 = r14.getActionName()
            java.lang.String r1 = "actionType"
            r11.put(r1, r0)
            java.lang.String r0 = "targetId"
            java.lang.String r1 = "TurnOn"
            r11.put(r0, r1)
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "US"
            kotlin.jvm.internal.l.f(r0, r1)
            android.content.res.Resources r13 = r13.getLocalizedResources(r12, r0)
            r0 = 2132018688(0x7f140600, float:1.967569E38)
            java.lang.String r0 = r13.getString(r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r2 = " "
            java.lang.String r3 = ""
            java.lang.String r5 = Gj.w.B(r0, r2, r3)
            r0 = 2132018687(0x7f1405ff, float:1.9675688E38)
            java.lang.String r6 = r13.getString(r0)
            kotlin.jvm.internal.l.f(r6, r1)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.DOWNLOAD_PINS
            java.lang.String r3 = r13.getId()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.OK_CANCEL
            java.lang.String r4 = r13.getDialogType()
            java.lang.String r13 = "Turn On"
            java.lang.String r0 = "Not Now"
            java.lang.String[] r7 = new java.lang.String[]{r13, r0}
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r9 = r13.getTargetName()
            java.lang.String r10 = r14.getActionName()
            java.lang.String r8 = "TurnOn"
            r2 = r12
            com.apple.android.music.metrics.b.y(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L84:
            return
    }

    private final void showMaxPinItemsReachedDialog(com.apple.android.music.common.activity.BaseActivity r5) {
            r4 = this;
            if (r5 == 0) goto L34
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r2 = r5.getString(r2)
            com.apple.android.music.common.actionsheet.x r3 = new com.apple.android.music.common.actionsheet.x
            r3.<init>(r4, r5, r5)
            r1.<init>(r2, r3)
            com.apple.android.music.commerce.fragments.b$c r4 = I6.P.d(r0, r1)
            r1 = 2132018702(0x7f14060e, float:1.9675718E38)
            java.lang.String r1 = r5.getString(r1)
            r4.f40223a = r1
            r1 = 2132018701(0x7f14060d, float:1.9675716E38)
            java.lang.String r1 = r5.getString(r1)
            r4.f40224b = r1
            r4.f40225c = r0
            r5.l0(r4)
        L34:
            return
    }

    private static final void showMaxPinItemsReachedDialog$lambda$3$lambda$2(com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r10, com.apple.android.music.common.activity.BaseActivity r11, com.apple.android.music.common.activity.BaseActivity r12, android.view.View r13) {
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r0 = r13.getActionName()
            java.lang.String r1 = "actionType"
            r9.put(r1, r0)
            java.lang.String r0 = "targetId"
            java.lang.String r1 = "OK"
            r9.put(r0, r1)
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r2 = "US"
            kotlin.jvm.internal.l.f(r0, r2)
            android.content.res.Resources r10 = r10.getLocalizedResources(r11, r0)
            r11 = 2132018702(0x7f14060e, float:1.9675718E38)
            java.lang.String r11 = r10.getString(r11)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r11, r0)
            java.lang.String r2 = " "
            java.lang.String r3 = ""
            java.lang.String r3 = Gj.w.B(r11, r2, r3)
            r11 = 2132018701(0x7f14060d, float:1.9675716E38)
            java.lang.String r4 = r10.getString(r11)
            kotlin.jvm.internal.l.f(r4, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogId r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogId.PINNED_CONTENT
            java.lang.String r10 = r10.getId()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickDialogType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickDialogType.OK
            java.lang.String r2 = r11.getDialogType()
            java.lang.String[] r5 = new java.lang.String[]{r1}
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r7 = r11.getTargetName()
            java.lang.String r8 = r13.getActionName()
            java.lang.String r6 = "OK"
            r1 = r10
            r0 = r12
            com.apple.android.music.metrics.b.y(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public final com.apple.android.music.common.actionsheet.C3428t getDataSource() {
            r0 = this;
            com.apple.android.music.common.actionsheet.t r0 = r0.dataSource
            return r0
    }

    public final void setDataSource(com.apple.android.music.common.actionsheet.C3428t r1) {
            r0 = this;
            r0.dataSource = r1
            return
    }

    public final void setPinLibraryItemStatus(com.apple.android.music.common.activity.BaseActivity r11, com.apple.android.music.model.BaseContentItem r12, int r13, int r14, F9.o.b r15) {
            r10 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L35
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L35
            if (r12 != 0) goto L12
            goto L35
        L12:
            boolean r0 = r10.isItemAllowedInML(r12)
            if (r0 != 0) goto L19
            goto L35
        L19:
            u3.a r8 = androidx.lifecycle.c0.a(r10)
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$b r9 = new com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$b
            r9.<init>(r0)
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$c r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$c
            r7 = 0
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r1 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = 2
            r2 = 0
            Nj.C1699g.c(r8, r9, r2, r0, r1)
        L35:
            return
    }

    public final void showDownloadLibraryPinDialog(com.apple.android.music.common.activity.BaseActivity r5) {
            r4 = this;
            if (r5 != 0) goto L3
            goto Ld
        L3:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            boolean r0 = Nj.H.g(r0)
            if (r0 != 0) goto Le
        Ld:
            return
        Le:
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.Y.f60610g
            r0.h(r2, r1)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$d r2 = new com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$d
            r2.<init>(r1)
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$e r1 = new com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$e
            r3 = 0
            r1.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r2, r3, r1, r4)
            return
    }
}

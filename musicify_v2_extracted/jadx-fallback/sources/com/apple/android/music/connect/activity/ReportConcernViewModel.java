package com.apple.android.music.connect.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\nJ9\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010!\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R/\u0010>\u001a\u0004\u0018\u00010\u000f2\b\u00108\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u0012R\u001d\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0?8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020.0?8F¢\u0006\u0006\u001a\u0004\bC\u0010A¨\u0006G"}, d2 = {"Lcom/apple/android/music/connect/activity/ReportConcernViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Ll8/c;", "params", "", "postConcernMediaApi", "(Ll8/c;)V", "Lgk/z;", "buildConcernForm", "(Lgk/z;Ll8/c;)V", "postConcernMZStoreElements", "", "id", "notifyConcernSelected", "(Ljava/lang/String;)V", "Ll8/a;", "concernItemType", "requestConcernsFromBag", "(Ll8/a;)V", "postConcern", "kind", "reason", "comments", "songId", "artistId", "postConcernForSongCredits", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/apple/android/music/model/QueryContext;", "queryContext", "postConcernForQueryContext", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;)V", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "_responseLiveData", "Landroidx/lifecycle/MutableLiveData;", "Ll8/b;", "liveConcernBagResponse", "LQj/j0;", "selectedConcernState", "LQj/j0;", "LQj/x0;", "selectedConcernFlow", "LQj/x0;", "getSelectedConcernFlow", "()LQj/x0;", "<set-?>", "concernComments$delegate", "Lz0/t0;", "getConcernComments", "()Ljava/lang/String;", "setConcernComments", "concernComments", "Landroidx/lifecycle/H;", "getResponseLiveData", "()Landroidx/lifecycle/H;", "responseLiveData", "getConcernBagResponseLiveResult", "concernBagResponseLiveResult", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReportConcernViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final java.lang.String BUNDLE_KEY_CONCERN_TYPE = "concern_type";
    public static final java.lang.String BUNDLE_KEY_ID = "connect_post_id";
    public static final java.lang.String BUNDLE_KEY_POST_COMMENT_ID = "connect_post_comment_id";
    public static final java.lang.String BUNDLE_KEY_POST_TARGET_AUC_TYPE = "connect_post_target_auc_type";
    public static final java.lang.String BUNDLE_KEY_POST_TARGET_ID = "connect_post_target_id";
    public static final java.lang.String BUNDLE_KEY_POST_TARGET_TYPE = "connect_post_target_type";
    public static final com.apple.android.music.connect.activity.ReportConcernViewModel.a Companion = null;
    public static final java.lang.String RAC_REQUEST_PARAM_REVISION_ID = "revisionID";
    public static final java.lang.String RAC_REQUEST_PARAM_SESSION_ID = "sessionID";
    public static final java.lang.String REQUEST_PARAM_CREDITS_ARTIST_ID = "artistId";
    public static final java.lang.String REQUEST_PARAM_CREDITS_SONG_ID = "songId";
    private static final java.lang.String REQUEST_PARAM_DEVICE_ID = "deviceId";
    private static final java.lang.String REQUEST_PARAM_ITEM_ID = "concernItemId";
    private static final java.lang.String REQUEST_PARAM_LANG_TAG = "languageTag";
    public static final java.lang.String REQUEST_PARAM_LINE_ID = "lyricsLineId";
    private static final java.lang.String REQUEST_PARAM_LYRICS_TRANSLATION_LOCALE = "lyricsTranslationLocale";
    public static final java.lang.String REQUEST_PARAM_LYRICS_VER = "lyricsVersion";
    private static final java.lang.String REQUEST_PARAM_VA_MODEL_VER = "vocalAttenuationModelVersion";
    private static final java.lang.String TAG = "ReportConcernViewModel";
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.repository.MediaApiResponse>> _responseLiveData;
    private final p506z0.InterfaceC7000t0 concernComments$delegate;
    private final androidx.lifecycle.MutableLiveData<p240l8.b> liveConcernBagResponse;
    private final p020ai.k mediaApi$delegate;
    private final Qj.x0<java.lang.String> selectedConcernFlow;
    private final Qj.j0<java.lang.String> selectedConcernState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42909a = null;

        static {
                l8.a[] r0 = p240l8.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                l8.a r1 = p240l8.a.CONCERN_TYPE_SHARED_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                l8.a r1 = p240l8.a.CONCERN_TYPE_PROFILE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                l8.a r1 = p240l8.a.CONCERN_TYPE_LYRICS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                l8.a r1 = p240l8.a.CONCERN_TYPE_CREDITS     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                l8.a r1 = p240l8.a.CONCERN_TYPE_CREDIT_ARTIST     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                l8.a r1 = p240l8.a.CONCERN_TYPE_QUERY_CONTEXT     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                l8.a r1 = p240l8.a.CONCERN_TYPE_PLAYLIST_EDIT     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.android.music.connect.activity.ReportConcernViewModel.b.f42909a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernForQueryContext$1", f = "ReportConcernViewModel.kt", l = {431}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.activity.ReportConcernViewModel f42911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42912c;

        public c(com.apple.android.music.connect.activity.ReportConcernViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.connect.activity.ReportConcernViewModel.c> r3) {
                r0 = this;
                r0.f42911b = r1
                r0.f42912c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.connect.activity.ReportConcernViewModel$c r2 = new com.apple.android.music.connect.activity.ReportConcernViewModel$c
                com.apple.android.music.connect.activity.ReportConcernViewModel r0 = r1.f42911b
                java.lang.String r1 = r1.f42912c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.connect.activity.ReportConcernViewModel$c r0 = (com.apple.android.music.connect.activity.ReportConcernViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f42910a
                com.apple.android.music.connect.activity.ReportConcernViewModel r2 = r4.f42911b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L29
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                w9.a r5 = com.apple.android.music.connect.activity.ReportConcernViewModel.access$getMediaApi(r2)
                r4.f42910a = r3
                java.lang.String r1 = r4.f42912c
                java.lang.Object r5 = r5.N(r1, r4)
                if (r5 != r0) goto L29
                return r0
            L29:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.connect.activity.ReportConcernViewModel.access$get_responseLiveData$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                if (r5 == 0) goto L43
                java.lang.Integer r1 = r5.getHttpStatusCode()
                if (r1 != 0) goto L3a
                goto L43
            L3a:
                int r1 = r1.intValue()
                r2 = 202(0xca, float:2.83E-43)
                if (r1 != r2) goto L43
                goto L54
            L43:
                if (r5 == 0) goto L57
                java.lang.Integer r1 = r5.getHttpStatusCode()
                if (r1 != 0) goto L4c
                goto L57
            L4c:
                int r1 = r1.intValue()
                r2 = 200(0xc8, float:2.8E-43)
                if (r1 != r2) goto L57
            L54:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                goto L59
            L57:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            L59:
                r2 = 0
                r0.<init>(r1, r5, r2)
                com.apple.android.music.utils.ExtensionsKt.x(r4, r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernForSongCredits$1", f = "ReportConcernViewModel.kt", l = {406}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.activity.ReportConcernViewModel f42914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42915c;

        public d(com.apple.android.music.connect.activity.ReportConcernViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.connect.activity.ReportConcernViewModel.d> r3) {
                r0 = this;
                r0.f42914b = r1
                r0.f42915c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.connect.activity.ReportConcernViewModel$d r2 = new com.apple.android.music.connect.activity.ReportConcernViewModel$d
                com.apple.android.music.connect.activity.ReportConcernViewModel r0 = r1.f42914b
                java.lang.String r1 = r1.f42915c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.connect.activity.ReportConcernViewModel$d r0 = (com.apple.android.music.connect.activity.ReportConcernViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f42913a
                com.apple.android.music.connect.activity.ReportConcernViewModel r2 = r4.f42914b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L29
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                w9.a r5 = com.apple.android.music.connect.activity.ReportConcernViewModel.access$getMediaApi(r2)
                r4.f42913a = r3
                java.lang.String r1 = r4.f42915c
                java.lang.Object r5 = r5.N(r1, r4)
                if (r5 != r0) goto L29
                return r0
            L29:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.connect.activity.ReportConcernViewModel.access$get_responseLiveData$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                if (r5 == 0) goto L43
                java.lang.Integer r1 = r5.getHttpStatusCode()
                if (r1 != 0) goto L3a
                goto L43
            L3a:
                int r1 = r1.intValue()
                r2 = 202(0xca, float:2.83E-43)
                if (r1 != r2) goto L43
                goto L54
            L43:
                if (r5 == 0) goto L57
                java.lang.Integer r1 = r5.getHttpStatusCode()
                if (r1 != 0) goto L4c
                goto L57
            L4c:
                int r1 = r1.intValue()
                r2 = 200(0xc8, float:2.8E-43)
                if (r1 != r2) goto L57
            L54:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                goto L59
            L57:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            L59:
                r2 = 0
                r0.<init>(r1, r5, r2)
                com.apple.android.music.utils.ExtensionsKt.x(r4, r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.activity.ReportConcernViewModel f42916a;

        public e(com.apple.android.music.connect.activity.ReportConcernViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f42916a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.connect.activity.ReportConcernViewModel.access$getTAG$cp()
                com.apple.android.music.connect.activity.ReportConcernViewModel r2 = r2.f42916a
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.connect.activity.ReportConcernViewModel.access$get_responseLiveData$p(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r1 = 0
                r3.<init>(r0, r1, r4)
                com.apple.android.music.utils.ExtensionsKt.x(r2, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernMZStoreElements$1", f = "ReportConcernViewModel.kt", l = {371}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p240l8.c f42919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.activity.ReportConcernViewModel f42920d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42921e;

        public f(java.lang.String r1, p240l8.c r2, com.apple.android.music.connect.activity.ReportConcernViewModel r3, java.lang.String r4, kotlin.coroutines.Continuation<? super com.apple.android.music.connect.activity.ReportConcernViewModel.f> r5) {
                r0 = this;
                r0.f42918b = r1
                r0.f42919c = r2
                r0.f42920d = r3
                r0.f42921e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.connect.activity.ReportConcernViewModel$f r0 = new com.apple.android.music.connect.activity.ReportConcernViewModel$f
                com.apple.android.music.connect.activity.ReportConcernViewModel r3 = r6.f42920d
                java.lang.String r4 = r6.f42921e
                java.lang.String r1 = r6.f42918b
                l8.c r2 = r6.f42919c
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.connect.activity.ReportConcernViewModel$f r0 = (com.apple.android.music.connect.activity.ReportConcernViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f42917a
                com.apple.android.music.connect.activity.ReportConcernViewModel r2 = r13.f42920d
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r14)
                goto L5e
            L10:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L18:
                p020ai.r.b(r14)
                D1.v.e()
                l8.c r14 = r13.f42919c
                java.lang.String r1 = r14.f63441b
                java.lang.String r5 = ""
                if (r1 != 0) goto L28
                r7 = r5
                goto L29
            L28:
                r7 = r1
            L29:
                l8.a r14 = r14.f63440a
                java.lang.String r8 = r14.a()
                Qj.x0 r14 = r2.getSelectedConcernFlow()
                java.lang.Object r14 = r14.getValue()
                r9 = r14
                java.lang.String r9 = (java.lang.String) r9
                java.lang.String r14 = r2.getConcernComments()
                if (r14 == 0) goto L4a
                java.lang.CharSequence r14 = Gj.A.k0(r14)
                java.lang.String r14 = r14.toString()
                r10 = r14
                goto L4b
            L4a:
                r10 = r4
            L4b:
                java.lang.String r14 = r13.f42921e
                if (r14 != 0) goto L51
                r11 = r5
                goto L52
            L51:
                r11 = r14
            L52:
                r13.f42917a = r3
                java.lang.String r6 = r13.f42918b
                r12 = r13
                java.lang.Object r14 = Mb.b.a(r6, r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto L5e
                return r0
            L5e:
                com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse r14 = (com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse) r14
                androidx.lifecycle.MutableLiveData r13 = com.apple.android.music.connect.activity.ReportConcernViewModel.access$get_responseLiveData$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r14 = r14.isSuccess()
                if (r14 == 0) goto L6f
                com.apple.android.music.common.U0 r14 = com.apple.android.music.common.U0.SUCCESS
                goto L71
            L6f:
                com.apple.android.music.common.U0 r14 = com.apple.android.music.common.U0.FAIL
            L71:
                r0.<init>(r14, r4, r4)
                com.apple.android.music.utils.ExtensionsKt.x(r13, r0)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.connect.activity.ReportConcernViewModel$postConcernMediaApi$1", f = "ReportConcernViewModel.kt", l = {296}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.connect.activity.ReportConcernViewModel f42923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ gk.y f42924c;

        public g(com.apple.android.music.connect.activity.ReportConcernViewModel r1, gk.y r2, kotlin.coroutines.Continuation<? super com.apple.android.music.connect.activity.ReportConcernViewModel.g> r3) {
                r0 = this;
                r0.f42923b = r1
                r0.f42924c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.connect.activity.ReportConcernViewModel$g r2 = new com.apple.android.music.connect.activity.ReportConcernViewModel$g
                com.apple.android.music.connect.activity.ReportConcernViewModel r0 = r1.f42923b
                gk.y r1 = r1.f42924c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.connect.activity.ReportConcernViewModel$g r0 = (com.apple.android.music.connect.activity.ReportConcernViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f42922a
                com.apple.android.music.connect.activity.ReportConcernViewModel r2 = r4.f42923b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L2d
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                w9.a r5 = com.apple.android.music.connect.activity.ReportConcernViewModel.access$getMediaApi(r2)
                gk.y r1 = r4.f42924c
                java.lang.String r1 = r1.toString()
                r4.f42922a = r3
                java.lang.Object r5 = r5.N(r1, r4)
                if (r5 != r0) goto L2d
                return r0
            L2d:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.connect.activity.ReportConcernViewModel.access$get_responseLiveData$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                if (r5 == 0) goto L47
                java.lang.Integer r1 = r5.getHttpStatusCode()
                if (r1 != 0) goto L3e
                goto L47
            L3e:
                int r1 = r1.intValue()
                r2 = 202(0xca, float:2.83E-43)
                if (r1 != r2) goto L47
                goto L58
            L47:
                if (r5 == 0) goto L5b
                java.lang.Integer r1 = r5.getHttpStatusCode()
                if (r1 != 0) goto L50
                goto L5b
            L50:
                int r1 = r1.intValue()
                r2 = 200(0xc8, float:2.8E-43)
                if (r1 != r2) goto L5b
            L58:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                goto L5d
            L5b:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            L5d:
                r2 = 0
                r0.<init>(r1, r5, r2)
                com.apple.android.music.utils.ExtensionsKt.x(r4, r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            com.apple.android.music.connect.activity.ReportConcernViewModel$a r0 = new com.apple.android.music.connect.activity.ReportConcernViewModel$a
            r0.<init>()
            com.apple.android.music.connect.activity.ReportConcernViewModel.Companion = r0
            return
    }

    public ReportConcernViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            N5.U r2 = new N5.U
            r0 = 4
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mediaApi$delegate = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._responseLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.liveConcernBagResponse = r2
            r2 = 0
            Qj.y0 r0 = Qj.z0.a(r2)
            r1.selectedConcernState = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r1.selectedConcernFlow = r0
            z0.C0 r2 = C4.f.h(r2)
            r1.concernComments$delegate = r2
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.connect.activity.ReportConcernViewModel r0, java.lang.Throwable r1, Nj.G r2) {
            kotlin.Unit r0 = requestConcernsFromBag$lambda$5$lambda$4(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi(com.apple.android.music.connect.activity.ReportConcernViewModel r0) {
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.connect.activity.ReportConcernViewModel.TAG
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_responseLiveData$p(com.apple.android.music.connect.activity.ReportConcernViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r0 = r0._responseLiveData
            return r0
    }

    public static /* synthetic */ p455w9.InterfaceC6589a b() {
            w9.a r0 = mediaApi_delegate$lambda$0()
            return r0
    }

    private final void buildConcernForm(gk.z r2, p240l8.c r3) {
            r1 = this;
            l8.a r1 = r3.f63440a
            int[] r0 = com.apple.android.music.connect.activity.ReportConcernViewModel.b.f42909a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 3
            if (r1 == r0) goto L3a
            r0 = 7
            if (r1 != r0) goto L1f
            java.lang.String r1 = "sessionID"
            java.lang.String r0 = r3.f63451m
            E1.M.q(r2, r1, r0)
            java.lang.String r1 = "revisionID"
            java.lang.String r3 = r3.f63452n
            E1.M.q(r2, r1, r3)
            return
        L1f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Concern type ("
            r2.<init>(r0)
            l8.a r3 = r3.f63440a
            r2.append(r3)
            java.lang.String r3 = ") not yet supported for MediaApi Concerns endpoint (POST /v1/catalog/us/concerns)"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L3a:
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r1.d()
            java.lang.String r1 = r1.storeFrontLanguageOrDefault()
            java.lang.String r0 = "languageTag"
            E1.M.q(r2, r0, r1)
            java.lang.String r1 = "lyricsVersion"
            java.lang.String r0 = r3.f63445f
            E1.M.q(r2, r1, r0)
            java.lang.String r1 = "lyricsLineId"
            java.lang.String r0 = r3.f63446g
            E1.M.q(r2, r1, r0)
            com.apple.mediaservices.amsfacade.MetricsClientId r1 = com.apple.mediaservices.amsfacade.MetricsClientId.INSTANCE
            java.lang.String r1 = r1.getCachedId()
            if (r1 != 0) goto L6e
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
        L6e:
            java.lang.String r0 = "deviceId"
            E1.M.q(r2, r0, r1)
            java.lang.String r1 = "lyricsTranslationLocale"
            java.lang.String r3 = r3.f63447h
            E1.M.q(r2, r1, r3)
            com.apple.android.music.storeapi.api.ModelDiscoveryApi r1 = Qd.b.g()
            com.apple.android.music.storeapi.api.ModelDiscoveryApi$a r1 = r1.b()
            if (r1 != 0) goto L85
            return
        L85:
            r1 = 0
            throw r1
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.android.music.connect.activity.a r0, com.apple.android.music.storeapi.model.BagConfig r1) {
            kotlin.Unit r0 = requestConcernsFromBag$lambda$5$lambda$3(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit d(java.lang.String r0, com.apple.android.music.connect.activity.ReportConcernViewModel r1, int r2, kotlin.jvm.internal.F r3, com.apple.android.music.storeapi.model.BagConfig r4) {
            kotlin.Unit r0 = requestConcernsFromBag$lambda$1(r0, r1, r2, r3, r4)
            return r0
    }

    private final p455w9.InterfaceC6589a getMediaApi() {
            r0 = this;
            ai.k r0 = r0.mediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private static final p455w9.InterfaceC6589a mediaApi_delegate$lambda$0() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            return r0
    }

    private final void postConcernMZStoreElements(p240l8.c r10) {
            r9 = this;
            androidx.lifecycle.H r0 = r9.getConcernBagResponseLiveResult()
            java.lang.Object r0 = r0.getValue()
            l8.b r0 = (p240l8.b) r0
            if (r0 == 0) goto L5c
            java.lang.String r2 = r0.f63436a
            if (r2 == 0) goto L5c
            l8.a r0 = r10.f63440a
            int[] r1 = com.apple.android.music.connect.activity.ReportConcernViewModel.b.f42909a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r7 = 2
            if (r0 == r1) goto L3c
            if (r0 != r7) goto L21
            goto L3c
        L21:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Concern type unrecognized: "
            r0.<init>(r1)
            l8.a r10 = r10.f63440a
            r0.append(r10)
            java.lang.String r10 = "    postConcernMediaApi() should have been used instead?"
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r9.<init>(r10)
            throw r9
        L3c:
            com.apple.android.music.connect.activity.ReportConcernViewModel$e r0 = new com.apple.android.music.connect.activity.ReportConcernViewModel$e
            r0.<init>(r9)
            u3.a r8 = androidx.lifecycle.c0.a(r9)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = r1.plus(r0)
            com.apple.android.music.connect.activity.ReportConcernViewModel$f r1 = new com.apple.android.music.connect.activity.ReportConcernViewModel$f
            r6 = 0
            java.lang.String r5 = r10.f63441b
            r4 = r9
            r3 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r9 = 0
            Nj.C1699g.c(r8, r0, r9, r1, r7)
            return
        L5c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "ReportConcernUrl not found in the bag. Check requestConcernsFromBag() for errors."
            r9.<init>(r10)
            throw r9
    }

    private final void postConcernMediaApi(p240l8.c r4) {
            r3 = this;
            gk.z r0 = new gk.z
            r0.<init>()
            gk.e r1 = new gk.e
            r1.<init>()
            postConcernMediaApi$lambda$12$lambda$9(r3, r4, r1)
            gk.d r1 = r1.b()
            java.lang.String r2 = "contents"
            r0.b(r1, r2)
            gk.z r1 = new gk.z
            r1.<init>()
            postConcernMediaApi$lambda$12$lambda$10(r4, r3, r1)
            gk.y r1 = r1.a()
            java.lang.String r2 = "concern"
            r0.b(r1, r2)
            gk.z r1 = new gk.z
            r1.<init>()
            postConcernMediaApi$lambda$12$lambda$11(r3, r4, r1)
            gk.y r4 = r1.a()
            java.lang.String r1 = "form"
            r0.b(r4, r1)
            gk.y r4 = r0.a()
            r4.toString()
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.connect.activity.ReportConcernViewModel$g r1 = new com.apple.android.music.connect.activity.ReportConcernViewModel$g
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private static final kotlin.Unit postConcernMediaApi$lambda$12$lambda$10(p240l8.c r1, com.apple.android.music.connect.activity.ReportConcernViewModel r2, gk.z r3) {
            java.lang.String r0 = "$this$putJsonObject"
            kotlin.jvm.internal.l.g(r3, r0)
            l8.a r1 = r1.f63440a
            java.lang.String r1 = r1.a()
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.String r0 = "kind"
            E1.M.q(r3, r0, r1)
            Qj.x0<java.lang.String> r1 = r2.selectedConcernFlow
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "reason"
            E1.M.q(r3, r0, r1)
            java.lang.String r1 = r2.getConcernComments()
            if (r1 != 0) goto L30
            java.lang.String r1 = ""
        L30:
            java.lang.String r2 = "comments"
            E1.M.q(r3, r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit postConcernMediaApi$lambda$12$lambda$11(com.apple.android.music.connect.activity.ReportConcernViewModel r1, p240l8.c r2, gk.z r3) {
            java.lang.String r0 = "$this$putJsonObject"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.buildConcernForm(r3, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit postConcernMediaApi$lambda$12$lambda$9(com.apple.android.music.connect.activity.ReportConcernViewModel r1, p240l8.c r2, gk.e r3) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r3, r0)
            gk.z r0 = new gk.z
            r0.<init>()
            postConcernMediaApi$lambda$12$lambda$9$lambda$8(r1, r2, r0)
            gk.y r1 = r0.a()
            r3.a(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit postConcernMediaApi$lambda$12$lambda$9$lambda$8(com.apple.android.music.connect.activity.ReportConcernViewModel r1, p240l8.c r2, gk.z r3) {
            java.lang.String r0 = "$this$addJsonObject"
            kotlin.jvm.internal.l.g(r3, r0)
            android.app.Application r1 = r1.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            int r0 = r2.f63444e
            java.lang.String r1 = com.apple.android.music.utils.L0.b(r1, r0)
            java.lang.String r0 = "type"
            E1.M.q(r3, r0, r1)
            java.lang.String r1 = "id"
            java.lang.String r2 = r2.f63441b
            E1.M.q(r3, r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit requestConcernsFromBag$lambda$1(java.lang.String r7, com.apple.android.music.connect.activity.ReportConcernViewModel r8, int r9, kotlin.jvm.internal.F r10, com.apple.android.music.storeapi.model.BagConfig r11) {
            java.lang.String r0 = "bagConfig"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = r11.getReportConcernUrl()
            java.util.List r7 = r11.getReportConcernCategories(r7)
            r11 = r7
            java.util.Collection r11 = (java.util.Collection) r11
            r1 = 0
            if (r11 == 0) goto L61
            boolean r2 = r11.isEmpty()
            if (r2 == 0) goto L1a
            goto L61
        L1a:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r11 = r11.size()
            r3 = 0
        L24:
            if (r3 >= r11) goto L52
            java.lang.Object r4 = r7.get(r3)
            java.util.Map r4 = (java.util.Map) r4
            java.lang.String r5 = "id"
            java.lang.Object r5 = r4.get(r5)
            if (r5 == 0) goto L39
            java.lang.String r5 = r5.toString()
            goto L3a
        L39:
            r5 = r1
        L3a:
            java.lang.String r6 = "label"
            java.lang.Object r4 = r4.get(r6)
            if (r4 == 0) goto L47
            java.lang.String r4 = r4.toString()
            goto L48
        L47:
            r4 = r1
        L48:
            if (r5 == 0) goto L4f
            if (r4 == 0) goto L4f
            r2.put(r5, r4)
        L4f:
            int r3 = r3 + 1
            goto L24
        L52:
            androidx.lifecycle.MutableLiveData<l8.b> r7 = r8.liveConcernBagResponse
            l8.b r8 = new l8.b
            T r10 = r10.f62969a
            java.lang.Integer r10 = (java.lang.Integer) r10
            r8.<init>(r0, r9, r10, r2)
            com.apple.android.music.utils.ExtensionsKt.x(r7, r8)
            goto L6d
        L61:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r7 = r8._responseLiveData
            com.apple.android.music.common.T0 r8 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r9 = com.apple.android.music.common.U0.NONE
            r8.<init>(r9, r1, r1)
            com.apple.android.music.utils.ExtensionsKt.x(r7, r8)
        L6d:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    private static final kotlin.Unit requestConcernsFromBag$lambda$5$lambda$3(p308oi.l r1, com.apple.android.music.storeapi.model.BagConfig r2) {
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit requestConcernsFromBag$lambda$5$lambda$4(com.apple.android.music.connect.activity.ReportConcernViewModel r2, java.lang.Throwable r3, Nj.G r4) {
            java.lang.String r0 = "ex"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "lifecycleScope"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r2 = r2._responseLiveData
            com.apple.android.music.common.T0 r4 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.NONE
            r1 = 0
            r4.<init>(r0, r1, r3)
            com.apple.android.music.utils.ExtensionsKt.x(r2, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final androidx.lifecycle.H<p240l8.b> getConcernBagResponseLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<l8.b> r0 = r0.liveConcernBagResponse
            return r0
    }

    public final java.lang.String getConcernComments() {
            r0 = this;
            z0.t0 r0 = r0.concernComments$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.repository.MediaApiResponse>> getResponseLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r0 = r0._responseLiveData
            return r0
    }

    public final Qj.x0<java.lang.String> getSelectedConcernFlow() {
            r0 = this;
            Qj.x0<java.lang.String> r0 = r0.selectedConcernFlow
            return r0
    }

    public final void notifyConcernSelected(java.lang.String r1) {
            r0 = this;
            Qj.j0<java.lang.String> r0 = r0.selectedConcernState
            r0.setValue(r1)
            return
    }

    public final void postConcern(p240l8.c r10) {
            r9 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.g(r10, r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r0 = r9._responseLiveData
            com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
            r3 = 0
            r1.<init>(r2, r3, r3)
            com.apple.android.music.utils.ExtensionsKt.x(r0, r1)
            int[] r0 = com.apple.android.music.connect.activity.ReportConcernViewModel.b.f42909a
            l8.a r1 = r10.f63440a
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 3
            if (r0 == r1) goto L31
            r1 = 4
            java.lang.String r2 = ""
            if (r0 == r1) goto L64
            r1 = 5
            if (r0 == r1) goto L64
            r1 = 6
            if (r0 == r1) goto L33
            r1 = 7
            if (r0 == r1) goto L31
            r9.postConcernMZStoreElements(r10)
            return
        L31:
            r3 = r9
            goto L85
        L33:
            com.apple.android.music.model.QueryContext r10 = r10.l
            if (r10 == 0) goto L50
            Qj.x0<java.lang.String> r0 = r9.selectedConcernFlow
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L42
            r0 = r2
        L42:
            java.lang.String r1 = r9.getConcernComments()
            if (r1 != 0) goto L49
            goto L4a
        L49:
            r2 = r1
        L4a:
            java.lang.String r1 = "query-context"
            r9.postConcernForQueryContext(r1, r0, r2, r10)
            return
        L50:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.Class<com.apple.android.music.connect.fragments.ReportConcernFragment> r10 = com.apple.android.music.connect.fragments.ReportConcernFragment.class
            java.lang.String r10 = r10.getSimpleName()
            java.lang.String r0 = "Mandatory (intent_key_report_a_concern_item) argument missing from arguments passed into "
            java.lang.String r1 = "!"
            java.lang.String r10 = F9.j.c(r0, r10, r1)
            r9.<init>(r10)
            throw r9
        L64:
            Qj.x0<java.lang.String> r0 = r9.selectedConcernFlow
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L70
            r5 = r2
            goto L71
        L70:
            r5 = r0
        L71:
            java.lang.String r0 = r9.getConcernComments()
            if (r0 != 0) goto L79
            r6 = r2
            goto L7a
        L79:
            r6 = r0
        L7a:
            java.lang.String r7 = r10.f63449j
            java.lang.String r8 = r10.f63450k
            java.lang.String r4 = "credits"
            r3 = r9
            r3.postConcernForSongCredits(r4, r5, r6, r7, r8)
            return
        L85:
            r3.postConcernMediaApi(r10)
            return
    }

    public final void postConcernForQueryContext(java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.model.QueryContext r6) {
            r2 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "comments"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "queryContext"
            kotlin.jvm.internal.l.g(r6, r0)
            gk.r r0 = com.apple.android.music.utils.B0.f51059a
            com.apple.android.music.mediaapi.models.QueryContextRequestBody r1 = new com.apple.android.music.mediaapi.models.QueryContextRequestBody
            r1.<init>(r3, r4, r5, r6)
            r0.getClass()
            com.apple.android.music.mediaapi.models.QueryContextRequestBody$Companion r3 = com.apple.android.music.mediaapi.models.QueryContextRequestBody.Companion
            bk.c r3 = r3.serializer()
            java.lang.String r3 = r0.d(r3, r1)
            u3.a r4 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.connect.activity.ReportConcernViewModel$c r5 = new com.apple.android.music.connect.activity.ReportConcernViewModel$c
            r6 = 0
            r5.<init>(r2, r3, r6)
            r2 = 3
            Nj.C1699g.c(r4, r6, r6, r5, r2)
            return
    }

    public final void postConcernForSongCredits(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
            r7 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "comments"
            kotlin.jvm.internal.l.g(r10, r0)
            gk.r r0 = com.apple.android.music.utils.B0.f51059a
            com.apple.android.music.mediaapi.models.ReportAConcernRequestBody r1 = new com.apple.android.music.mediaapi.models.ReportAConcernRequestBody
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r0.getClass()
            com.apple.android.music.mediaapi.models.ReportAConcernRequestBody$Companion r8 = com.apple.android.music.mediaapi.models.ReportAConcernRequestBody.Companion
            bk.c r8 = r8.serializer()
            java.lang.String r8 = r0.d(r8, r1)
            u3.a r9 = androidx.lifecycle.c0.a(r7)
            com.apple.android.music.connect.activity.ReportConcernViewModel$d r10 = new com.apple.android.music.connect.activity.ReportConcernViewModel$d
            r11 = 0
            r10.<init>(r7, r8, r11)
            r7 = 3
            Nj.C1699g.c(r9, r11, r11, r10, r7)
            return
    }

    public final void requestConcernsFromBag(p240l8.a r11) {
            r10 = this;
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            if (r11 != 0) goto L9
            r1 = -1
            goto L11
        L9:
            int[] r1 = com.apple.android.music.connect.activity.ReportConcernViewModel.b.f42909a
            int r2 = r11.ordinal()
            r1 = r1[r2]
        L11:
            r2 = 2132019374(0x7f1408ae, float:1.9677081E38)
            r3 = 2132019371(0x7f1408ab, float:1.9677075E38)
            switch(r1) {
                case 1: goto L54;
                case 2: goto L51;
                case 3: goto L4b;
                case 4: goto L48;
                case 5: goto L45;
                case 6: goto L3c;
                case 7: goto L33;
                default: goto L1a;
            }
        L1a:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "concernItemType not recognized: "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = "!"
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r10.<init>(r11)
            throw r10
        L33:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r2)
            r0.f62969a = r11
            java.lang.String r11 = "reasonsForIntelligentPlaylistEdit"
            goto L56
        L3c:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r2)
            r0.f62969a = r11
            java.lang.String r11 = "reasonsForQueryContext"
            goto L56
        L45:
            java.lang.String r11 = "reasonForCreditsOnArtistCTA"
            goto L56
        L48:
            java.lang.String r11 = "reasonForCreditsOnSongCTA"
            goto L56
        L4b:
            r3 = 2132019372(0x7f1408ac, float:1.9677077E38)
            java.lang.String r11 = "reasonsForLyrics"
            goto L56
        L51:
            java.lang.String r11 = "reasonsForSocialProfile"
            goto L56
        L54:
            java.lang.String r11 = "reasonsForSharedPlaylist"
        L56:
            com.apple.android.music.connect.activity.a r1 = new com.apple.android.music.connect.activity.a
            r1.<init>(r11, r10, r3, r0)
            com.apple.android.music.storeapi.model.BagConfig r11 = H.C1151a.b()
            if (r11 == 0) goto L65
            r1.invoke(r11)
            return
        L65:
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r2 = r11.d()
            u3.a r3 = androidx.lifecycle.c0.a(r10)
            Fj.n r4 = new Fj.n
            r11 = 5
            r4.<init>(r1, r11)
            com.apple.android.music.connect.activity.b r5 = new com.apple.android.music.connect.activity.b
            r11 = 0
            r5.<init>(r10, r11)
            r9 = 0
            r6 = 0
            r8 = 8
            com.apple.android.music.storeapi.stores.ConfigurationStore.awaitBagConfigWithTimeout$default(r2, r3, r4, r5, r6, r8, r9)
            return
    }

    public final void setConcernComments(java.lang.String r1) {
            r0 = this;
            z0.t0 r0 = r0.concernComments$delegate
            r0.setValue(r1)
            return
    }
}

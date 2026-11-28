package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\bJ\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\bR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020$0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u0010.\u001a\u0010\u0012\f\u0012\n -*\u0004\u0018\u00010,0,0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010&R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020,0'8\u0006¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+¨\u00061"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "publish", "()V", "", "", "ids", "", "Lcom/apple/android/music/model/CollectionItemView;", "data", "", "Ldb/d;", "mapItems", "(Ljava/util/Collection;Ljava/util/Map;)Ljava/util/List;", "loadFollowRequests", "loadMore", "id", "approve", "(Ljava/lang/String;)V", "decline", "approveAll", "onActionFailureShown", "LXa/c;", "helper", "LXa/c;", "nextPageUrl", "Ljava/lang/String;", "", "requests", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/social/viewmodel/b;", "_uiState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "uiState", "Landroidx/lifecycle/H;", "getUiState", "()Landroidx/lifecycle/H;", "", "kotlin.jvm.PlatformType", "_actionFailed", "actionFailed", "getActionFailed", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileFollowViewModel extends com.apple.android.music.social.viewmodel.SocialPageViewModel {
    public static final int $stable = 8;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _actionFailed;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.b> _uiState;
    private final androidx.lifecycle.H<java.lang.Boolean> actionFailed;
    private final Xa.c helper;
    private java.lang.String nextPageUrl;
    private final java.util.List<p079db.d> requests;
    private final androidx.lifecycle.H<com.apple.android.music.social.viewmodel.b> uiState;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$approve$1", f = "SocialProfileFollowViewModel.kt", l = {90}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel f50395d;

        public a(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f50394c = r2
                r0.f50395d = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$a
                java.lang.String r1 = r2.f50394c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r2 = r2.f50395d
                r0.<init>(r2, r1, r4)
                r0.f50393b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$a r0 = (com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f50392a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r0 = r4.f50393b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L7c
                goto L39
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f50393b
                Nj.G r5 = (Nj.G) r5
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L7b
                w9.a r1 = r1.getMediaApi()     // Catch: java.lang.Exception -> L7b
                java.lang.String r3 = r4.f50394c     // Catch: java.lang.Exception -> L7b
                java.util.List r3 = Bd.c.l(r3)     // Catch: java.lang.Exception -> L7b
                r4.f50393b = r5     // Catch: java.lang.Exception -> L7b
                r4.f50392a = r2     // Catch: java.lang.Exception -> L7b
                java.lang.Object r1 = r1.m(r3, r4)     // Catch: java.lang.Exception -> L7b
                if (r1 != r0) goto L37
                return r0
            L37:
                r0 = r5
                r5 = r1
            L39:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5     // Catch: java.lang.Exception -> L7c
                boolean r1 = O2.j.i(r5)     // Catch: java.lang.Exception -> L7c
                if (r1 != 0) goto L5a
                java.lang.String r1 = r4.f50394c     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.profiles.J r2 = new com.apple.android.music.profiles.J     // Catch: java.lang.Exception -> L7c
                r3 = 2
                r2.<init>(r1, r3, r5)     // Catch: java.lang.Exception -> L7c
                C3.C0984b.i(r0, r2)     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r4.f50395d     // Catch: java.lang.Exception -> L7c
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$get_actionFailed$p(r5)     // Catch: java.lang.Exception -> L7c
                java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L7c
                r5.postValue(r1)     // Catch: java.lang.Exception -> L7c
                kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L7c
                return r4
            L5a:
                Xa.q r5 = Xa.q.f26161a     // Catch: java.lang.Exception -> L7c
                r5.getClass()     // Catch: java.lang.Exception -> L7c
                Xa.q.f26167g = r2     // Catch: java.lang.Exception -> L7c
                p202ja.T0.n(r2)     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r4.f50395d     // Catch: java.lang.Exception -> L7c
                java.util.List r5 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$getRequests$p(r5)     // Catch: java.lang.Exception -> L7c
                java.lang.String r1 = r4.f50394c     // Catch: java.lang.Exception -> L7c
                db.h r2 = new db.h     // Catch: java.lang.Exception -> L7c
                r3 = 0
                r2.<init>(r1, r3)     // Catch: java.lang.Exception -> L7c
                p042bi.s.K(r5, r2)     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r4.f50395d     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$publish(r5)     // Catch: java.lang.Exception -> L7c
                goto L93
            L7b:
                r0 = r5
            L7c:
                java.lang.String r5 = r4.f50394c
                F7.c r1 = new F7.c
                r2 = 9
                r1.<init>(r5, r2)
                C3.C0984b.i(r0, r1)
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r4 = r4.f50395d
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$get_actionFailed$p(r4)
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                r4.postValue(r5)
            L93:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$approveAll$1", f = "SocialProfileFollowViewModel.kt", l = {132}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f50398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel f50399d;

        public b(java.util.ArrayList r1, com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f50398c = r1
                r0.f50399d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$b r0 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$b
                java.util.ArrayList r1 = r2.f50398c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r2 = r2.f50399d
                r0.<init>(r1, r2, r4)
                r0.f50397b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$b r0 = (com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f50396a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r0 = r4.f50397b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L6f
                goto L35
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f50397b
                Nj.G r5 = (Nj.G) r5
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L6e
                w9.a r1 = r1.getMediaApi()     // Catch: java.lang.Exception -> L6e
                java.util.ArrayList r3 = r4.f50398c     // Catch: java.lang.Exception -> L6e
                r4.f50397b = r5     // Catch: java.lang.Exception -> L6e
                r4.f50396a = r2     // Catch: java.lang.Exception -> L6e
                java.lang.Object r1 = r1.m(r3, r4)     // Catch: java.lang.Exception -> L6e
                if (r1 != r0) goto L33
                return r0
            L33:
                r0 = r5
                r5 = r1
            L35:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5     // Catch: java.lang.Exception -> L6f
                boolean r1 = O2.j.i(r5)     // Catch: java.lang.Exception -> L6f
                if (r1 != 0) goto L55
                I.A0 r1 = new I.A0     // Catch: java.lang.Exception -> L6f
                r2 = 14
                r1.<init>(r5, r2)     // Catch: java.lang.Exception -> L6f
                C3.C0984b.i(r0, r1)     // Catch: java.lang.Exception -> L6f
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r4.f50399d     // Catch: java.lang.Exception -> L6f
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$get_actionFailed$p(r5)     // Catch: java.lang.Exception -> L6f
                java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L6f
                r5.postValue(r1)     // Catch: java.lang.Exception -> L6f
                kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L6f
                return r4
            L55:
                Xa.q r5 = Xa.q.f26161a     // Catch: java.lang.Exception -> L6f
                r5.getClass()     // Catch: java.lang.Exception -> L6f
                Xa.q.f26167g = r2     // Catch: java.lang.Exception -> L6f
                p202ja.T0.n(r2)     // Catch: java.lang.Exception -> L6f
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r4.f50399d     // Catch: java.lang.Exception -> L6f
                java.util.List r5 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$getRequests$p(r5)     // Catch: java.lang.Exception -> L6f
                r5.clear()     // Catch: java.lang.Exception -> L6f
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r4.f50399d     // Catch: java.lang.Exception -> L6f
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$publish(r5)     // Catch: java.lang.Exception -> L6f
                goto L83
            L6e:
                r0 = r5
            L6f:
                N0.i r5 = new N0.i
                r1 = 4
                r5.<init>(r1)
                C3.C0984b.i(r0, r5)
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r4 = r4.f50399d
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$get_actionFailed$p(r4)
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                r4.postValue(r5)
            L83:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$decline$1", f = "SocialProfileFollowViewModel.kt", l = {110}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel f50403d;

        public c(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f50402c = r2
                r0.f50403d = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$c r0 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$c
                java.lang.String r1 = r2.f50402c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r2 = r2.f50403d
                r0.<init>(r2, r1, r4)
                r0.f50401b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$c r0 = (com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f50400a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r0 = r4.f50401b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L7c
                goto L39
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f50401b
                Nj.G r5 = (Nj.G) r5
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L7b
                w9.a r1 = r1.getMediaApi()     // Catch: java.lang.Exception -> L7b
                java.lang.String r3 = r4.f50402c     // Catch: java.lang.Exception -> L7b
                java.util.List r3 = Bd.c.l(r3)     // Catch: java.lang.Exception -> L7b
                r4.f50401b = r5     // Catch: java.lang.Exception -> L7b
                r4.f50400a = r2     // Catch: java.lang.Exception -> L7b
                java.lang.Object r1 = r1.X(r3, r4)     // Catch: java.lang.Exception -> L7b
                if (r1 != r0) goto L37
                return r0
            L37:
                r0 = r5
                r5 = r1
            L39:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5     // Catch: java.lang.Exception -> L7c
                boolean r1 = O2.j.i(r5)     // Catch: java.lang.Exception -> L7c
                if (r1 != 0) goto L5a
                java.lang.String r1 = r4.f50402c     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.collection.mediaapi.fragment.U0 r2 = new com.apple.android.music.collection.mediaapi.fragment.U0     // Catch: java.lang.Exception -> L7c
                r3 = 3
                r2.<init>(r1, r3, r5)     // Catch: java.lang.Exception -> L7c
                C3.C0984b.i(r0, r2)     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r4.f50403d     // Catch: java.lang.Exception -> L7c
                androidx.lifecycle.MutableLiveData r5 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$get_actionFailed$p(r5)     // Catch: java.lang.Exception -> L7c
                java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L7c
                r5.postValue(r1)     // Catch: java.lang.Exception -> L7c
                kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L7c
                return r4
            L5a:
                Xa.q r5 = Xa.q.f26161a     // Catch: java.lang.Exception -> L7c
                r5.getClass()     // Catch: java.lang.Exception -> L7c
                Xa.q.f26167g = r2     // Catch: java.lang.Exception -> L7c
                p202ja.T0.n(r2)     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r4.f50403d     // Catch: java.lang.Exception -> L7c
                java.util.List r5 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$getRequests$p(r5)     // Catch: java.lang.Exception -> L7c
                java.lang.String r1 = r4.f50402c     // Catch: java.lang.Exception -> L7c
                U5.B r2 = new U5.B     // Catch: java.lang.Exception -> L7c
                r3 = 1
                r2.<init>(r1, r3)     // Catch: java.lang.Exception -> L7c
                p042bi.s.K(r5, r2)     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r4.f50403d     // Catch: java.lang.Exception -> L7c
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$publish(r5)     // Catch: java.lang.Exception -> L7c
                goto L92
            L7b:
                r0 = r5
            L7c:
                java.lang.String r5 = r4.f50402c
                com.apple.android.music.library2.q r1 = new com.apple.android.music.library2.q
                r2 = 2
                r1.<init>(r5, r2)
                C3.C0984b.i(r0, r1)
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r4 = r4.f50403d
                androidx.lifecycle.MutableLiveData r4 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$get_actionFailed$p(r4)
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                r4.postValue(r5)
            L92:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$loadFollowRequests$1", f = "SocialProfileFollowViewModel.kt", l = {58}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel f50406c;

        public d(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.d> r2) {
                r0 = this;
                r0.f50406c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$d r0 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$d
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r1 = r1.f50406c
                r0.<init>(r1, r3)
                r0.f50405b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$d r0 = (com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f50404a
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r2 = r7.f50406c
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 != r4) goto L17
                java.lang.Object r7 = r7.f50405b
                Nj.G r7 = (Nj.G) r7
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> L14
                goto L48
            L14:
                r8 = move-exception
                goto L8d
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.f50405b
                Nj.G r8 = (Nj.G) r8
                Xa.c r1 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$getHelper$p(r2)     // Catch: java.lang.Exception -> L8b
                r1.getClass()     // Catch: java.lang.Exception -> L8b
                android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L8b
                kb.x r1 = new kb.x     // Catch: java.lang.Exception -> L8b
                r1.<init>(r3)     // Catch: java.lang.Exception -> L8b
                Mh.a r5 = new Mh.a     // Catch: java.lang.Exception -> L8b
                r5.<init>(r1)     // Catch: java.lang.Exception -> L8b
                r7.f50405b = r8     // Catch: java.lang.Exception -> L8b
                r7.f50404a = r4     // Catch: java.lang.Exception -> L8b
                java.lang.Object r7 = B3.h.g(r5, r7)     // Catch: java.lang.Exception -> L8b
                if (r7 != r0) goto L45
                return r0
            L45:
                r6 = r8
                r8 = r7
                r7 = r6
            L48:
                java.lang.String r0 = "await(...)"
                kotlin.jvm.internal.l.f(r8, r0)     // Catch: java.lang.Exception -> L14
                com.apple.android.music.model.SocialProfileFollowRequestsResponse r8 = (com.apple.android.music.model.SocialProfileFollowRequestsResponse) r8     // Catch: java.lang.Exception -> L14
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r7, r0)     // Catch: java.lang.Exception -> L14
                java.lang.String r0 = r8.nextPageUrl     // Catch: java.lang.Exception -> L14
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$setNextPageUrl$p(r2, r0)     // Catch: java.lang.Exception -> L14
                java.util.List r0 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$getRequests$p(r2)     // Catch: java.lang.Exception -> L14
                r0.clear()     // Catch: java.lang.Exception -> L14
                java.util.List r0 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$getRequests$p(r2)     // Catch: java.lang.Exception -> L14
                java.util.Collection r1 = r8.getItemIds()     // Catch: java.lang.Exception -> L14
                java.util.Map r8 = r8.getStorePlatformData()     // Catch: java.lang.Exception -> L14
                java.util.List r8 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$mapItems(r2, r1, r8)     // Catch: java.lang.Exception -> L14
                java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Exception -> L14
                r0.addAll(r8)     // Catch: java.lang.Exception -> L14
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$publish(r2)     // Catch: java.lang.Exception -> L14
                androidx.lifecycle.MutableLiveData r8 = r2.getPageResponse()     // Catch: java.lang.Exception -> L14
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0     // Catch: java.lang.Exception -> L14
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.Exception -> L14
                r0.<init>(r1, r3, r3)     // Catch: java.lang.Exception -> L14
                r8.postValue(r0)     // Catch: java.lang.Exception -> L14
                goto Lb1
            L87:
                r6 = r8
                r8 = r7
                r7 = r6
                goto L8d
            L8b:
                r7 = move-exception
                goto L87
            L8d:
                Sa.G r0 = new Sa.G
                r1 = 8
                r0.<init>(r1)
                C3.C0984b.i(r7, r0)
                androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$get_uiState$p(r2)
                com.apple.android.music.social.viewmodel.b$b r0 = new com.apple.android.music.social.viewmodel.b$b
                r0.<init>(r8)
                r7.postValue(r0)
                androidx.lifecycle.MutableLiveData r7 = r2.getPageResponse()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r3, r8)
                r7.postValue(r0)
            Lb1:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$loadMore$1", f = "SocialProfileFollowViewModel.kt", l = {77}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel f50409c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50410d;

        public e(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.e> r3) {
                r0 = this;
                r0.f50409c = r1
                r0.f50410d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$e r0 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$e
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r1 = r2.f50409c
                java.lang.String r2 = r2.f50410d
                r0.<init>(r1, r2, r4)
                r0.f50408b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$e r0 = (com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f50407a
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r2 = r6.f50409c
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                java.lang.Object r6 = r6.f50408b
                Nj.G r6 = (Nj.G) r6
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L70
                goto L4a
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f50408b
                Nj.G r7 = (Nj.G) r7
                Xa.c r1 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$getHelper$p(r2)     // Catch: java.lang.Exception -> L6f
                java.lang.String r4 = r6.f50410d     // Catch: java.lang.Exception -> L6f
                r1.getClass()     // Catch: java.lang.Exception -> L6f
                boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L6f
                if (r1 == 0) goto L32
                r4 = 0
            L32:
                kb.x r1 = new kb.x     // Catch: java.lang.Exception -> L6f
                r1.<init>(r4)     // Catch: java.lang.Exception -> L6f
                Mh.a r4 = new Mh.a     // Catch: java.lang.Exception -> L6f
                r4.<init>(r1)     // Catch: java.lang.Exception -> L6f
                r6.f50408b = r7     // Catch: java.lang.Exception -> L6f
                r6.f50407a = r3     // Catch: java.lang.Exception -> L6f
                java.lang.Object r6 = B3.h.g(r4, r6)     // Catch: java.lang.Exception -> L6f
                if (r6 != r0) goto L47
                return r0
            L47:
                r5 = r7
                r7 = r6
                r6 = r5
            L4a:
                java.lang.String r0 = "await(...)"
                kotlin.jvm.internal.l.f(r7, r0)     // Catch: java.lang.Exception -> L70
                com.apple.android.music.model.SocialProfileFollowRequestsResponse r7 = (com.apple.android.music.model.SocialProfileFollowRequestsResponse) r7     // Catch: java.lang.Exception -> L70
                java.lang.String r0 = r7.nextPageUrl     // Catch: java.lang.Exception -> L70
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$setNextPageUrl$p(r2, r0)     // Catch: java.lang.Exception -> L70
                java.util.List r0 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$getRequests$p(r2)     // Catch: java.lang.Exception -> L70
                java.util.Collection r1 = r7.getItemIds()     // Catch: java.lang.Exception -> L70
                java.util.Map r7 = r7.getStorePlatformData()     // Catch: java.lang.Exception -> L70
                java.util.List r7 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$mapItems(r2, r1, r7)     // Catch: java.lang.Exception -> L70
                java.util.Collection r7 = (java.util.Collection) r7     // Catch: java.lang.Exception -> L70
                r0.addAll(r7)     // Catch: java.lang.Exception -> L70
                com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.access$publish(r2)     // Catch: java.lang.Exception -> L70
                goto L79
            L6f:
                r6 = r7
            L70:
                F7.i r7 = new F7.i
                r0 = 5
                r7.<init>(r0)
                C3.C0984b.i(r6, r7)
            L79:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public SocialProfileFollowViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r2) {
            r1 = this;
            java.lang.String r0 = "metricsPageRenderEvent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            Xa.c r2 = new Xa.c
            r2.<init>()
            r1.helper = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.requests = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            com.apple.android.music.social.viewmodel.b$c r0 = com.apple.android.music.social.viewmodel.b.c.f50512a
            r2.<init>(r0)
            r1._uiState = r2
            r1.uiState = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r0)
            r1._actionFailed = r2
            r1.actionFailed = r2
            return
    }

    public static final /* synthetic */ Xa.c access$getHelper$p(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r0) {
            Xa.c r0 = r0.helper
            return r0
    }

    public static final /* synthetic */ java.util.List access$getRequests$p(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r0) {
            java.util.List<db.d> r0 = r0.requests
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_actionFailed$p(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r0) {
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0._actionFailed
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_uiState$p(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.b> r0 = r0._uiState
            return r0
    }

    public static final /* synthetic */ java.util.List access$mapItems(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r0, java.util.Collection r1, java.util.Map r2) {
            java.util.List r0 = r0.mapItems(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$publish(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r0) {
            r0.publish()
            return
    }

    public static final /* synthetic */ void access$setNextPageUrl$p(com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r0, java.lang.String r1) {
            r0.nextPageUrl = r1
            return
    }

    private final java.util.List<p079db.d> mapItems(java.util.Collection<java.lang.String> r6, java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> r7) {
            r5 = this;
            if (r6 == 0) goto L4d
            if (r7 != 0) goto L5
            goto L4d
        L5:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r6 = r6.iterator()
        L10:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r6.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r7.get(r0)
            boolean r2 = r1 instanceof com.apple.android.music.model.SocialProfile
            r3 = 0
            if (r2 == 0) goto L28
            com.apple.android.music.model.SocialProfile r1 = (com.apple.android.music.model.SocialProfile) r1
            goto L29
        L28:
            r1 = r3
        L29:
            if (r1 == 0) goto L46
            db.d r3 = new db.d
            java.lang.String r2 = r1.socialProfileId
            if (r2 != 0) goto L32
            goto L33
        L32:
            r0 = r2
        L33:
            java.lang.String r2 = r1.getName()
            if (r2 != 0) goto L3b
            java.lang.String r2 = ""
        L3b:
            java.lang.String r4 = r1.getHandle()
            java.lang.String r1 = r1.getImageUrl()
            r3.<init>(r0, r2, r4, r1)
        L46:
            if (r3 == 0) goto L10
            r5.add(r3)
            goto L10
        L4c:
            return r5
        L4d:
            bi.x r5 = p042bi.x.f36258a
            return r5
    }

    private final void publish() {
            r2 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.b> r0 = r2._uiState
            java.util.List<db.d> r1 = r2.requests
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Ld
            com.apple.android.music.social.viewmodel.b$a r2 = com.apple.android.music.social.viewmodel.b.a.f50510a
            goto L1b
        Ld:
            com.apple.android.music.social.viewmodel.b$d r1 = new com.apple.android.music.social.viewmodel.b$d
            java.util.List<db.d> r2 = r2.requests
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = p042bi.v.M0(r2)
            r1.<init>(r2)
            r2 = r1
        L1b:
            r0.postValue(r2)
            return
    }

    public final void approve(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$a r1 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$a
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void approveAll() {
            r4 = this;
            java.util.List<db.d> r0 = r4.requests
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L25
            java.lang.Object r2 = r0.next()
            db.d r2 = (p079db.d) r2
            java.lang.String r2 = r2.f56706a
            r1.add(r2)
            goto L13
        L25:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L2c
            return
        L2c:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$b r2 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$b
            r3 = 0
            r2.<init>(r1, r4, r3)
            r4 = 3
            Nj.C1699g.c(r0, r3, r3, r2, r4)
            return
    }

    public final void decline(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$c r1 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$c
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getActionFailed() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Boolean> r0 = r0.actionFailed
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.social.viewmodel.b> getUiState() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.social.viewmodel.b> r0 = r0.uiState
            return r0
    }

    public final void loadFollowRequests() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.b> r0 = r4._uiState
            com.apple.android.music.social.viewmodel.b$c r1 = com.apple.android.music.social.viewmodel.b.c.f50512a
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData r0 = r4.getPageResponse()
            com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
            r3 = 0
            r1.<init>(r2, r3, r3)
            r0.postValue(r1)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$d r1 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$d
            r1.<init>(r4, r3)
            r4 = 3
            Nj.C1699g.c(r0, r3, r3, r1, r4)
            return
    }

    public final void loadMore() {
            r4 = this;
            java.lang.String r0 = r4.nextPageUrl
            if (r0 != 0) goto L5
            return
        L5:
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$e r2 = new com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$e
            r3 = 0
            r2.<init>(r4, r0, r3)
            r4 = 3
            Nj.C1699g.c(r1, r3, r3, r2, r4)
            return
    }

    public final void onActionFailureShown() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1._actionFailed
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            return
    }
}

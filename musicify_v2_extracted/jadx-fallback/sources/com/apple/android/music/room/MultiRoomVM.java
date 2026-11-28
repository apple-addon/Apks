package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/apple/android/music/room/MultiRoomVM;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "url", "Lkotlin/Pair;", "", "parseUrl", "(Ljava/lang/String;)Lkotlin/Pair;", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "resultOverride", "", "loadData", "(Landroidx/lifecycle/H;)V", "Landroidx/lifecycle/MutableLiveData;", "_groupingsLiveData", "Landroidx/lifecycle/MutableLiveData;", "roomUrl", "Ljava/lang/String;", "getRoomUrl", "()Ljava/lang/String;", "setRoomUrl", "(Ljava/lang/String;)V", "getGroupingsLiveData", "()Landroidx/lifecycle/H;", "groupingsLiveData", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiRoomVM extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.room.MultiRoomVM.a Companion = null;
    private static final java.lang.String TAG = "MultiRoomVM";
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> _groupingsLiveData;
    private java.lang.String roomUrl;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room.MultiRoomVM$loadData$1", f = "MultiRoomVM.kt", l = {61, 64, 68}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f48596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p455w9.InterfaceC6589a f48597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.util.HashMap<java.lang.String, java.lang.String> f48599e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> f48600f;

        public b(boolean r1, p455w9.InterfaceC6589a r2, java.lang.String r3, java.util.HashMap<java.lang.String, java.lang.String> r4, androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> r5, kotlin.coroutines.Continuation<? super com.apple.android.music.room.MultiRoomVM.b> r6) {
                r0 = this;
                r0.f48596b = r1
                r0.f48597c = r2
                r0.f48598d = r3
                r0.f48599e = r4
                r0.f48600f = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.room.MultiRoomVM$b r0 = new com.apple.android.music.room.MultiRoomVM$b
                java.util.HashMap<java.lang.String, java.lang.String> r4 = r7.f48599e
                androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> r5 = r7.f48600f
                boolean r1 = r7.f48596b
                w9.a r2 = r7.f48597c
                java.lang.String r3 = r7.f48598d
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.room.MultiRoomVM$b r0 = (com.apple.android.music.room.MultiRoomVM.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f48595a
                java.util.HashMap<java.lang.String, java.lang.String> r2 = r7.f48599e
                r3 = 3
                r4 = 2
                r5 = 1
                w9.a r6 = r7.f48597c
                if (r1 == 0) goto L27
                if (r1 == r5) goto L23
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L17
                p020ai.r.b(r8)
                goto L68
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                p020ai.r.b(r8)
                goto L5b
            L23:
                p020ai.r.b(r8)
                goto L39
            L27:
                p020ai.r.b(r8)
                boolean r8 = r7.f48596b
                java.lang.String r1 = r7.f48598d
                if (r8 == 0) goto L5f
                r7.f48595a = r5
                java.lang.Object r8 = r6.Q(r1, r2, r7)
                if (r8 != r0) goto L39
                goto L67
            L39:
                com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiMultiplexResponse) r8
                r1 = 0
                if (r8 == 0) goto L4f
                com.apple.android.music.mediaapi.models.internals.MultiplexResult r8 = r8.getResults()
                if (r8 == 0) goto L4f
                com.apple.android.music.mediaapi.models.internals.Target r8 = r8.getTarget()
                if (r8 == 0) goto L4f
                java.lang.String r8 = r8.getHref()
                goto L50
            L4f:
                r8 = r1
            L50:
                if (r8 == 0) goto L6b
                r7.f48595a = r4
                java.lang.Object r8 = r6.T(r7, r8, r2)
                if (r8 != r0) goto L5b
                goto L67
            L5b:
                r1 = r8
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                goto L6b
            L5f:
                r7.f48595a = r3
                java.lang.Object r8 = r6.y(r1, r2, r7)
                if (r8 != r0) goto L68
            L67:
                return r0
            L68:
                r1 = r8
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            L6b:
                com.apple.android.music.utils.i r8 = com.apple.android.music.utils.C4153i.f51285a
                r8.getClass()
                androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> r7 = r7.f48600f
                com.apple.android.music.utils.C4153i.B(r7, r1)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    static {
            com.apple.android.music.room.MultiRoomVM$a r0 = new com.apple.android.music.room.MultiRoomVM$a
            r0.<init>()
            com.apple.android.music.room.MultiRoomVM.Companion = r0
            return
    }

    public MultiRoomVM(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1._groupingsLiveData = r2
            return
    }

    public static /* synthetic */ void loadData$default(com.apple.android.music.room.MultiRoomVM r0, androidx.lifecycle.H r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.loadData(r1)
            return
    }

    private final kotlin.Pair<java.lang.String, java.lang.Boolean> parseUrl(java.lang.String r5) {
            r4 = this;
            android.net.Uri r4 = android.net.Uri.parse(r5)
            java.lang.String r5 = r4.getEncodedPath()
            r0 = 1
            java.lang.String r1 = ""
            r2 = 0
            if (r5 == 0) goto L21
            java.lang.String r3 = "/WebObjects/MZStore.woa/wa/viewFeature"
            boolean r3 = Gj.A.F(r5, r3, r2)
            if (r3 != r0) goto L21
            java.lang.String r5 = "id"
            java.lang.String r4 = r4.getQueryParameter(r5)
            if (r4 != 0) goto L1f
            goto L55
        L1f:
            r1 = r4
            goto L55
        L21:
            if (r5 == 0) goto L37
            java.lang.String r3 = "/WebObjects/MZStore.woa/wa/viewMultiRoom"
            boolean r3 = Gj.A.F(r5, r3, r2)
            if (r3 != r0) goto L37
            java.lang.String r5 = "fcId"
            java.lang.String r4 = r4.getQueryParameter(r5)
            if (r4 != 0) goto L34
            goto L35
        L34:
            r1 = r4
        L35:
            r0 = r2
            goto L55
        L37:
            if (r5 == 0) goto L35
            java.lang.String r4 = "(?:/[a-zA-Z][a-zA-Z]/)?multi-room/([0-9]+)"
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)
            java.util.regex.Matcher r4 = r4.matcher(r5)
            boolean r5 = r4.find()
            if (r5 == 0) goto L35
            java.lang.String r5 = r4.group(r0)
            if (r5 != 0) goto L50
            goto L51
        L50:
            r1 = r5
        L51:
            r4.group(r0)
            goto L35
        L55:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            r4.<init>(r1, r5)
            return r4
    }

    public final androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> getGroupingsLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r0._groupingsLiveData
            return r0
    }

    public final java.lang.String getRoomUrl() {
            r0 = this;
            java.lang.String r0 = r0.roomUrl
            return r0
    }

    public final void loadData(androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> r9) {
            r8 = this;
            if (r9 != 0) goto L6
            androidx.lifecycle.H r9 = r8.getGroupingsLiveData()
        L6:
            r5 = r9
            java.lang.String r9 = r8.roomUrl
            r7 = 0
            if (r9 != 0) goto L15
            com.apple.android.music.utils.i r8 = com.apple.android.music.utils.C4153i.f51285a
            r8.getClass()
            com.apple.android.music.utils.C4153i.B(r5, r7)
            return
        L15:
            kotlin.Pair r9 = r8.parseUrl(r9)
            java.lang.Object r0 = r9.component1()
            r3 = r0
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r9 = r9.component2()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r1 = r9.booleanValue()
            int r9 = r3.length()
            if (r9 != 0) goto L39
            com.apple.android.music.utils.i r8 = com.apple.android.music.utils.C4153i.f51285a
            r8.getClass()
            com.apple.android.music.utils.C4153i.B(r5, r7)
            return
        L39:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r9 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r2 = r9.getMediaApi()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r9 = "platform"
            java.lang.String r0 = "android"
            r4.put(r9, r0)
            java.lang.String r9 = "extend"
            java.lang.String r0 = "uber,lockupStyle"
            r4.put(r9, r0)
            u3.a r8 = androidx.lifecycle.c0.a(r8)
            com.apple.android.music.room.MultiRoomVM$b r0 = new com.apple.android.music.room.MultiRoomVM$b
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9 = 3
            Nj.C1699g.c(r8, r7, r7, r0, r9)
            return
    }

    public final void setRoomUrl(java.lang.String r1) {
            r0 = this;
            r0.roomUrl = r1
            return
    }
}

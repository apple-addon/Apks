package com.apple.android.music.room.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 $2\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\u000bR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R.\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR/\u0010#\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\t0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "pageTitle", "getPageTitle", "setPageTitle", "", "pathQueryParams", "Ljava/util/Map;", "getPathQueryParams", "()Ljava/util/Map;", "setPathQueryParams", "(Ljava/util/Map;)V", "Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult$delegate", "Lai/k;", "getMSeeAllResult", "()Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class IdRoomViewModel extends com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<com.apple.android.music.mediaapi.models.MediaEntity[]> {
    public static final int $stable = 8;
    public static final com.apple.android.music.room.viewmodel.IdRoomViewModel.a Companion = null;
    private static final java.lang.String TAG = "IdRoomViewModel";

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f48645id;
    private final p020ai.k mSeeAllResult$delegate;
    private java.lang.String pageTitle;
    private java.util.Map<java.lang.String, java.lang.String> pathQueryParams;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.viewmodel.IdRoomViewModel f48646a;

        public b(com.apple.android.music.room.viewmodel.IdRoomViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f48646a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.room.viewmodel.IdRoomViewModel.access$getTAG$cp()
                com.apple.android.music.room.viewmodel.IdRoomViewModel r2 = r2.f48646a
                r2.getId()
                boolean r3 = r4 instanceof java.net.SocketTimeoutException
                r0 = 0
                if (r3 != 0) goto L4d
                java.lang.Throwable r3 = r4.getCause()
                boolean r3 = r3 instanceof java.net.SocketTimeoutException
                if (r3 == 0) goto L16
                goto L4d
            L16:
                boolean r3 = r4 instanceof android.accounts.NetworkErrorException
                if (r3 != 0) goto L3e
                java.lang.Throwable r3 = r4.getCause()
                boolean r3 = r3 instanceof android.accounts.NetworkErrorException
                if (r3 != 0) goto L3e
                boolean r3 = r4 instanceof java.net.ConnectException
                if (r3 != 0) goto L3e
                java.lang.Throwable r3 = r4.getCause()
                boolean r3 = r3 instanceof java.net.ConnectException
                if (r3 == 0) goto L2f
                goto L3e
            L2f:
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.room.viewmodel.IdRoomViewModel.access$getMSeeAllResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r3.<init>(r1, r0, r4)
                r2.postValue(r3)
                return
            L3e:
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.room.viewmodel.IdRoomViewModel.access$getMSeeAllResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL
                r3.<init>(r1, r0, r4)
                r2.postValue(r3)
                return
            L4d:
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.room.viewmodel.IdRoomViewModel.access$getMSeeAllResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED
                r3.<init>(r1, r0, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room.viewmodel.IdRoomViewModel$load$2", f = "IdRoomViewModel.kt", l = {102}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.F f48647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public kotlin.jvm.internal.F f48648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.viewmodel.IdRoomViewModel f48650d;

        public c(com.apple.android.music.room.viewmodel.IdRoomViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.room.viewmodel.IdRoomViewModel.c> r2) {
                r0 = this;
                r0.f48650d = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.room.viewmodel.IdRoomViewModel$c r1 = new com.apple.android.music.room.viewmodel.IdRoomViewModel$c
                com.apple.android.music.room.viewmodel.IdRoomViewModel r0 = r0.f48650d
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.room.viewmodel.IdRoomViewModel$c r0 = (com.apple.android.music.room.viewmodel.IdRoomViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f48649c
                com.apple.android.music.room.viewmodel.IdRoomViewModel r2 = r6.f48650d
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                kotlin.jvm.internal.F r0 = r6.f48648b
                kotlin.jvm.internal.F r6 = r6.f48647a
                p020ai.r.b(r7)
                goto L4d
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                kotlin.jvm.internal.F r7 = J3.C1367y.a(r7)
                java.lang.String r1 = r2.getId()
                if (r1 == 0) goto L50
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r4 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
                r4.<init>()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r5 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.ROOM_ID
                r4.withGroup(r5, r1)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4 = r4.build()
                java.util.Map r5 = r2.getPathQueryParams()
                r6.f48647a = r7
                r6.f48648b = r7
                r6.f48649c = r3
                java.lang.Object r6 = r1.getGroupResponse(r4, r5, r6)
                if (r6 != r0) goto L4a
                return r0
            L4a:
                r0 = r7
                r7 = r6
                r6 = r0
            L4d:
                r0.f62969a = r7
                r7 = r6
            L50:
                kotlin.jvm.internal.B r6 = new kotlin.jvm.internal.B
                r6.<init>()
                java.util.Map r0 = r2.getPathQueryParams()
                java.lang.String r1 = "omit[resource]"
                boolean r0 = r0.containsKey(r1)
                r1 = 0
                if (r0 != 0) goto Lc6
                T r0 = r7.f62969a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
                if (r0 == 0) goto L87
                com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
                if (r0 == 0) goto L87
                java.lang.Object r0 = p042bi.n.S(r0)
                com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
                if (r0 == 0) goto L87
                com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
                if (r0 == 0) goto L87
                com.apple.android.music.mediaapi.models.internals.Title r0 = r0.getTitle()
                if (r0 == 0) goto L87
                java.lang.String r0 = r0.getStringForDisplay()
                goto L88
            L87:
                r0 = r1
            L88:
                r2.setPageTitle(r0)
                T r0 = r7.f62969a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
                if (r0 == 0) goto Le2
                com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
                if (r0 == 0) goto Le2
                java.lang.Object r0 = p042bi.n.S(r0)
                com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
                if (r0 == 0) goto Le2
                java.util.Map r0 = r0.getRelationships()
                if (r0 == 0) goto Le2
                java.lang.String r4 = "contents"
                java.lang.Object r0 = r0.get(r4)
                com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
                if (r0 == 0) goto Le2
                com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
                if (r0 == 0) goto Le2
                r6.f62965a = r3
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.room.viewmodel.IdRoomViewModel.access$getMSeeAllResult(r2)
                com.apple.android.music.common.T0 r4 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r5 = com.apple.android.music.common.U0.SUCCESS
                r4.<init>(r5, r0, r1)
                r3.postValue(r4)
                goto Le2
            Lc6:
                T r0 = r7.f62969a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
                if (r0 == 0) goto Le2
                com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
                if (r0 == 0) goto Le2
                r6.f62965a = r3
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.room.viewmodel.IdRoomViewModel.access$getMSeeAllResult(r2)
                com.apple.android.music.common.T0 r4 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r5 = com.apple.android.music.common.U0.SUCCESS
                r4.<init>(r5, r0, r1)
                r3.postValue(r4)
            Le2:
                boolean r6 = r6.f62965a
                if (r6 != 0) goto L119
                java.lang.Exception r6 = new java.lang.Exception
                T r7 = r7.f62969a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
                if (r7 == 0) goto Lf3
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
                goto Lf4
            Lf3:
                r7 = r1
            Lf4:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r3 = "Unable to find array of entities in the response: "
                r0.<init>(r3)
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                r6.<init>(r7)
                com.apple.android.music.room.viewmodel.IdRoomViewModel.access$getTAG$cp()
                r6.getMessage()
                androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.room.viewmodel.IdRoomViewModel.access$getMSeeAllResult(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r2, r1, r6)
                r7.postValue(r0)
            L119:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.android.music.room.viewmodel.IdRoomViewModel$a r0 = new com.apple.android.music.room.viewmodel.IdRoomViewModel$a
            r0.<init>()
            com.apple.android.music.room.viewmodel.IdRoomViewModel.Companion = r0
            return
    }

    public IdRoomViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.util.Map r2 = C9.G.l()
            r1.pathQueryParams = r2
            O.H r2 = new O.H
            r0 = 8
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mSeeAllResult$delegate = r2
            return
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMSeeAllResult(com.apple.android.music.room.viewmodel.IdRoomViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMSeeAllResult()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.room.viewmodel.IdRoomViewModel.TAG
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData b() {
            androidx.lifecycle.MutableLiveData r0 = mSeeAllResult_delegate$lambda$0()
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity[]>> getMSeeAllResult() {
            r0 = this;
            ai.k r0 = r0.mSeeAllResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mSeeAllResult_delegate$lambda$0() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f48645id
            return r0
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity[]>> getLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMSeeAllResult()
            return r0
    }

    public final java.lang.String getPageTitle() {
            r0 = this;
            java.lang.String r0 = r0.pageTitle
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> getPathQueryParams() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.pathQueryParams
            return r0
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity[]>> load() {
            r5 = this;
            java.lang.String r0 = r5.f48645id
            if (r0 == 0) goto L24
            com.apple.android.music.room.viewmodel.IdRoomViewModel$b r0 = new com.apple.android.music.room.viewmodel.IdRoomViewModel$b
            r0.<init>(r5)
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.room.viewmodel.IdRoomViewModel$c r2 = new com.apple.android.music.room.viewmodel.IdRoomViewModel$c
            r3 = 0
            r2.<init>(r5, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            androidx.lifecycle.MutableLiveData r5 = r5.getMSeeAllResult()
            return r5
        L24:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "id MUST be set to a non-null value first before attempting to load the result!"
            r5.<init>(r0)
            throw r5
    }

    public final void setId(java.lang.String r1) {
            r0 = this;
            r0.f48645id = r1
            return
    }

    public final void setPageTitle(java.lang.String r1) {
            r0 = this;
            r0.pageTitle = r1
            return
    }

    public final void setPathQueryParams(java.util.Map<java.lang.String, java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.pathQueryParams = r2
            return
    }
}

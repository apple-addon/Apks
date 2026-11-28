package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u0092\u00012\u00020\u0001:\u0002\u0093\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0010J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0010J\u0015\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0010J\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u0012J\u0017\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b$\u0010&J\u0017\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0014¢\u0006\u0004\b+\u0010\u0010J-\u00103\u001a\u0002022\u0006\u0010-\u001a\u00020,2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b3\u00104J)\u00106\u001a\u0002022\u0006\u0010-\u001a\u00020,2\b\u00105\u001a\u0004\u0018\u00010\u00152\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000200¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\bH\u0082@¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0010J'\u0010E\u001a\u00020\b\"\u0004\b\u0000\u0010B*\b\u0012\u0004\u0012\u00028\u00000C2\u0006\u0010D\u001a\u00028\u0000H\u0002¢\u0006\u0004\bE\u0010FJ'\u0010G\u001a\u00020\b\"\u0004\b\u0000\u0010B*\b\u0012\u0004\u0012\u00028\u00000C2\u0006\u0010D\u001a\u00028\u0000H\u0002¢\u0006\u0004\bG\u0010FR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010N\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010*R\"\u0010S\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bS\u0010\u0012\"\u0004\bU\u0010\u000eR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R(\u0010]\u001a\b\u0012\u0004\u0012\u0002000C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR(\u0010d\u001a\b\u0012\u0004\u0012\u00020c0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010^\u001a\u0004\be\u0010`\"\u0004\bf\u0010bR(\u0010h\u001a\b\u0012\u0004\u0012\u00020g0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010^\u001a\u0004\bi\u0010`\"\u0004\bj\u0010bR(\u0010l\u001a\b\u0012\u0004\u0012\u00020k0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010^\u001a\u0004\bm\u0010`\"\u0004\bn\u0010bR(\u0010o\u001a\b\u0012\u0004\u0012\u0002000C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010^\u001a\u0004\bp\u0010`\"\u0004\bq\u0010bR(\u0010r\u001a\b\u0012\u0004\u0012\u00020.0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010^\u001a\u0004\bs\u0010`\"\u0004\bt\u0010bR(\u0010v\u001a\b\u0012\u0004\u0012\u00020u0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010^\u001a\u0004\bw\u0010`\"\u0004\bx\u0010bR.\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0H0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010^\u001a\u0004\bz\u0010`\"\u0004\b{\u0010bR%\u0010|\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0005\b\u0080\u0001\u0010\nR\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R<\u0010\u0088\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\u0087\u00010\u0086\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0088\u0001\u0010J\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R,\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020'0C8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010^\u001a\u0005\b\u0090\u0001\u0010`\"\u0005\b\u0091\u0001\u0010b¨\u0006\u0094\u0001"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arguments", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "includePending", "queryPlaylistCollaborators", "(Z)V", "getCollaboratorsListReadOnly", "()V", "isHost", "()Z", "endCollaboration", "leaveCollaboration", "", "socialProfileId", "removeCollaborator", "(Ljava/lang/String;)V", "showQRCode", "socialProfileid", "approve", "actOnCollabRequest", "(Ljava/lang/String;Z)V", "showShareLink", "newVal", "LNj/r0;", "changeInvitationType", "(Z)LNj/r0;", "resetCollabLinkAndShowShareLink", "isSelfProfile", "id", "(Ljava/lang/String;)Z", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "it", "actOnProfileButtonClick", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "onCleared", "Landroid/content/Context;", "context", "", "modelId", "", "position", "Lcom/apple/android/music/commerce/fragments/b$c;", "getRemoveCollabDialogBuilder", "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/apple/android/music/commerce/fragments/b$c;", "collaboratorId", "getLeaveCollabDialogBuilder", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/commerce/fragments/b$c;", "event", "postCollabEvent", "(I)V", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "collaborator", "onCollaboratorSelected", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V", "resetCollabInviteURL", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startListeningCloudServiceEvents", "T", "Landroidx/lifecycle/H;", "value", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "set", "", "collabList", "Ljava/util/List;", "LAh/b;", "entityChangeDisposable", "LAh/b;", "collaboratorItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getCollaboratorItem", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setCollaboratorItem", "isCollaboratorDetailPage", "Z", "setCollaboratorDetailPage", "Lcom/apple/android/music/model/Playlist;", "playlistCollectionItemView", "Lcom/apple/android/music/model/Playlist;", "getPlaylistCollectionItemView", "()Lcom/apple/android/music/model/Playlist;", "setPlaylistCollectionItemView", "(Lcom/apple/android/music/model/Playlist;)V", "collabActionsLiveData", "Landroidx/lifecycle/H;", "getCollabActionsLiveData", "()Landroidx/lifecycle/H;", "setCollabActionsLiveData", "(Landroidx/lifecycle/H;)V", "Lr9/d;", "endCollabLiveData", "getEndCollabLiveData", "setEndCollabLiveData", "Lr9/g;", "leaveCollabLiveData", "getLeaveCollabLiveData", "setLeaveCollabLiveData", "Lr9/h;", "removeCollabLiveData", "getRemoveCollabLiveData", "setRemoveCollabLiveData", "swipeProceedUIRefreshLiveData", "getSwipeProceedUIRefreshLiveData", "setSwipeProceedUIRefreshLiveData", "swipeCancelUIRefreshLiveData", "getSwipeCancelUIRefreshLiveData", "setSwipeCancelUIRefreshLiveData", "Lr9/c;", "manageCollabLiveData", "getManageCollabLiveData", "setManageCollabLiveData", "collaboratorsListLiveData", "getCollaboratorsListLiveData", "setCollaboratorsListLiveData", "resultBundle", "Landroid/os/Bundle;", "getResultBundle", "()Landroid/os/Bundle;", "setResultBundle", "collaborationInviteExpiryInMilliSec", "Ljava/lang/Long;", "Lq9/l;", "collaborationImpl", "Lq9/l;", "", "Lkotlin/Pair;", "actOnRequestList", "getActOnRequestList", "()Ljava/util/List;", "setActOnRequestList", "(Ljava/util/List;)V", "currentUserProfileId", "Ljava/lang/String;", "collaboratorSelectedLiveData", "getCollaboratorSelectedLiveData", "setCollaboratorSelectedLiveData", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManageCollabViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final int COLLAB_ERROR_MAX_COLLABORATOR = 12;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.a Companion = null;
    public static final int REFRESH_DATA = 8;
    public static final int REFRESH_UI = 7;
    public static final int SHOW_END_COLLAB_DIALOG = 6;
    public static final int SHOW_LEAVE_COLLAB_DIALOG = 4;
    public static final int SHOW_LOADER = 1;
    public static final int SHOW_OFFLINE_DIALOG = 11;
    public static final int SHOW_QRCODE = 9;
    public static final int SHOW_REMOVE_COLLAB_DIALOG = 5;
    public static final int SHOW_SHARELINK = 10;
    private static final java.lang.String TAG = "ManageCollabViewModel";
    private java.util.List<kotlin.Pair<java.lang.String, java.lang.Boolean>> actOnRequestList;
    private androidx.lifecycle.H<java.lang.Integer> collabActionsLiveData;
    private java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> collabList;
    private final p339q9.l collaborationImpl;
    private java.lang.Long collaborationInviteExpiryInMilliSec;
    private com.apple.android.music.mediaapi.models.MediaEntity collaboratorItem;
    private androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> collaboratorSelectedLiveData;
    private androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> collaboratorsListLiveData;
    private java.lang.String currentUserProfileId;
    private androidx.lifecycle.H<p359r9.d> endCollabLiveData;
    private Ah.b entityChangeDisposable;
    private boolean isCollaboratorDetailPage;
    private androidx.lifecycle.H<p359r9.g> leaveCollabLiveData;
    private androidx.lifecycle.H<p359r9.c> manageCollabLiveData;
    public com.apple.android.music.model.Playlist playlistCollectionItemView;
    private androidx.lifecycle.H<p359r9.h> removeCollabLiveData;
    private android.os.Bundle resultBundle;
    private androidx.lifecycle.H<java.lang.Long> swipeCancelUIRefreshLiveData;
    private androidx.lifecycle.H<java.lang.Integer> swipeProceedUIRefreshLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$actOnCollabRequest$1", f = "ManageCollabViewModel.kt", l = {196}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.Pair<java.lang.String, java.lang.Boolean>[] f39409c;

        public b(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, kotlin.Pair<java.lang.String, java.lang.Boolean>[] r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.b> r3) {
                r0 = this;
                r0.f39408b = r1
                r0.f39409c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$b r2 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$b
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r1.f39408b
                kotlin.Pair<java.lang.String, java.lang.Boolean>[] r1 = r1.f39409c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$b r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39407a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r6.f39408b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r7)
                goto L31
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                q9.l r7 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getCollaborationImpl$p(r2)
                com.apple.android.music.model.Playlist r1 = r2.getPlaylistCollectionItemView()
                long r4 = r1.getPersistentId()
                r6.f39407a = r3
                kotlin.Pair<java.lang.String, java.lang.Boolean>[] r1 = r6.f39409c
                java.lang.Object r7 = r7.a(r4, r1, r6)
                if (r7 != r0) goto L31
                return r0
            L31:
                r9.a r7 = (p359r9.a) r7
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                java.util.Objects.toString(r7)
                com.apple.android.music.mediaapi.models.Error r6 = r7.f74872a
                r0 = 8
                if (r6 != 0) goto L5c
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                androidx.lifecycle.H r6 = r2.getCollabActionsLiveData()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r0)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$set(r2, r6, r7)
                androidx.lifecycle.H r6 = r2.getCollabActionsLiveData()
                java.lang.Integer r7 = new java.lang.Integer
                r0 = 7
                r7.<init>(r0)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$set(r2, r6, r7)
                goto L8a
            L5c:
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.Error r6 = r7.f74872a
                java.util.Objects.toString(r6)
                java.lang.String r6 = r6.getCode()
                java.lang.String r7 = "COLLABORATION_MAX_ACTIVE_COLLABORATORS"
                boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
                if (r6 == 0) goto L7e
                androidx.lifecycle.H r6 = r2.getCollabActionsLiveData()
                java.lang.Integer r7 = new java.lang.Integer
                r1 = 12
                r7.<init>(r1)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$set(r2, r6, r7)
            L7e:
                androidx.lifecycle.H r6 = r2.getCollabActionsLiveData()
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r0)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$set(r2, r6, r7)
            L8a:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$actOnProfileButtonClick$2", f = "ManageCollabViewModel.kt", l = {282, 285, 288}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f39411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39412c;

        public d(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.d> r3) {
                r0 = this;
                r0.f39411b = r1
                r0.f39412c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$d r2 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$d
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.f39411b
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1 = r1.f39412c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$d r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39410a
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L26
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                p020ai.r.b(r8)
                goto Le2
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                p020ai.r.b(r8)
                goto Lb6
            L22:
                p020ai.r.b(r8)
                goto L63
            L26:
                p020ai.r.b(r8)
                com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.f39411b
                com.apple.android.music.mediaapi.models.SocialProfile r8 = (com.apple.android.music.mediaapi.models.SocialProfile) r8
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r8.getAttributes()
                if (r1 == 0) goto L38
                java.lang.String r1 = r1.getFollowState()
                goto L39
            L38:
                r1 = r5
            L39:
                com.apple.android.music.model.SocialProfileStatus r6 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
                java.lang.String r6 = r6.toString()
                boolean r6 = kotlin.jvm.internal.l.c(r1, r6)
                if (r6 == 0) goto L67
                l7.a r1 = new l7.a
                r1.<init>()
                r7.f39410a = r4
                Xa.c r1 = new Xa.c
                r1.<init>()
                java.lang.String r8 = r8.getId()
                java.lang.String r1 = "followProfile"
                Mh.a r8 = Xa.c.f(r8, r1)
                java.lang.Object r8 = com.apple.android.music.utils.P0.a(r8, r7)
                if (r8 != r0) goto L63
                goto Le1
            L63:
                com.apple.android.music.model.SocialProfileFollowResponse r8 = (com.apple.android.music.model.SocialProfileFollowResponse) r8
                goto Le9
            L67:
                com.apple.android.music.model.SocialProfileStatus r4 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
                java.lang.String r4 = r4.toString()
                boolean r4 = kotlin.jvm.internal.l.c(r1, r4)
                if (r4 == 0) goto Lb9
                l7.a r1 = new l7.a
                r1.<init>()
                r7.f39410a = r3
                Xa.c r1 = new Xa.c
                r1.<init>()
                java.lang.String r8 = r8.getId()
                Xa.c$a r1 = Xa.c.a.cancel
                org.json.JSONObject r2 = new org.json.JSONObject
                r2.<init>()
                Xa.c$a r3 = Xa.c.a.approveAll     // Catch: org.json.JSONException -> L9c
                if (r1 == r3) goto L93
                java.lang.String r3 = "id"
                r2.put(r3, r8)     // Catch: org.json.JSONException -> L9c
            L93:
                java.lang.String r8 = "actionType"
                java.lang.String r1 = r1.name()     // Catch: org.json.JSONException -> L9c
                r2.put(r8, r1)     // Catch: org.json.JSONException -> L9c
            L9c:
                java.lang.String r8 = r2.toString()
                java.lang.String r1 = "jsonBody"
                kotlin.jvm.internal.l.g(r8, r1)
                kb.D r1 = new kb.D
                r1.<init>(r8)
                Mh.a r8 = new Mh.a
                r8.<init>(r1)
                java.lang.Object r8 = com.apple.android.music.utils.P0.a(r8, r7)
                if (r8 != r0) goto Lb6
                goto Le1
            Lb6:
                com.apple.android.music.model.SocialProfileFollowResponse r8 = (com.apple.android.music.model.SocialProfileFollowResponse) r8
                goto Le9
            Lb9:
                com.apple.android.music.model.SocialProfileStatus r3 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING
                java.lang.String r3 = r3.toString()
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 == 0) goto Le5
                l7.a r1 = new l7.a
                r1.<init>()
                r7.f39410a = r2
                Xa.c r1 = new Xa.c
                r1.<init>()
                java.lang.String r8 = r8.getId()
                java.lang.String r1 = "unfollowProfile"
                Mh.a r8 = Xa.c.f(r8, r1)
                java.lang.Object r8 = com.apple.android.music.utils.P0.a(r8, r7)
                if (r8 != r0) goto Le2
            Le1:
                return r0
            Le2:
                com.apple.android.music.model.SocialProfileFollowResponse r8 = (com.apple.android.music.model.SocialProfileFollowResponse) r8
                goto Le9
            Le5:
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                r8 = r5
            Le9:
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                if (r8 == 0) goto Lf0
                com.apple.android.music.model.SocialProfileStatus r5 = r8.followState
            Lf0:
                java.util.Objects.toString(r5)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r7 = r7.f39412c
                androidx.lifecycle.H r8 = r7.getCollabActionsLiveData()
                java.lang.Integer r0 = new java.lang.Integer
                r1 = 8
                r0.<init>(r1)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r7, r8, r0)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$changeInvitationType$changeInvitationTypeJob$1", f = "ManageCollabViewModel.kt", l = {219}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f39415c;

        public e(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.e> r3) {
                r0 = this;
                r0.f39414b = r1
                r0.f39415c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$e r2 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$e
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r1.f39414b
                boolean r1 = r1.f39415c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$e r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39413a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r7.f39414b
                boolean r3 = r7.f39415c
                r4 = 1
                if (r1 == 0) goto L19
                if (r1 != r4) goto L11
                p020ai.r.b(r8)
                goto L3d
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L19:
                p020ai.r.b(r8)
                androidx.lifecycle.H r8 = r2.getCollabActionsLiveData()
                java.lang.Integer r1 = new java.lang.Integer
                r1.<init>(r4)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r2, r8, r1)
                q9.l r8 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getCollaborationImpl$p(r2)
                com.apple.android.music.model.Playlist r1 = r2.getPlaylistCollectionItemView()
                long r5 = r1.getPersistentId()
                r7.f39413a = r4
                java.lang.Object r8 = r8.c(r5, r3, r7)
                if (r8 != r0) goto L3d
                return r0
            L3d:
                r9.e r8 = (p359r9.e) r8
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                java.util.Objects.toString(r8)
                com.apple.android.music.mediaapi.models.Error r7 = r8.f74880a
                if (r7 != 0) goto L63
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                com.apple.android.music.model.Playlist r7 = r2.getPlaylistCollectionItemView()
                if (r3 == 0) goto L59
                q9.m r8 = p339q9.m.AnyoneWithLink
                int r8 = r8.a()
                goto L5f
            L59:
                q9.m r8 = p339q9.m.InviteOnly
                int r8 = r8.a()
            L5f:
                r7.setCollaborationInviteType(r8)
                goto L74
            L63:
                java.lang.String r7 = r7.getCode()
                java.lang.String r8 = "COLLABORATION_MAX_ACTIVE_COLLABORATORS"
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                if (r7 == 0) goto L74
                r7 = 12
                r2.postCollabEvent(r7)
            L74:
                if (r3 != 0) goto L83
                androidx.lifecycle.H r7 = r2.getCollabActionsLiveData()
                java.lang.Integer r8 = new java.lang.Integer
                r0 = 7
                r8.<init>(r0)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r2, r7, r8)
            L83:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$endCollaboration$1", f = "ManageCollabViewModel.kt", l = {160}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39417b;

        public f(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.f> r2) {
                r0 = this;
                r0.f39417b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$f r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$f
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.f39417b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$f r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39416a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r6.f39417b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r7)
                goto L2f
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                q9.l r7 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getCollaborationImpl$p(r2)
                com.apple.android.music.model.Playlist r1 = r2.getPlaylistCollectionItemView()
                long r4 = r1.getPersistentId()
                r6.f39416a = r3
                java.lang.Object r7 = r7.e(r4, r6)
                if (r7 != r0) goto L2f
                return r0
            L2f:
                r9.d r7 = (p359r9.d) r7
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                com.apple.android.music.model.Playlist r6 = r2.getPlaylistCollectionItemView()
                r6.getPersistentId()
                java.util.Objects.toString(r7)
                androidx.lifecycle.H r6 = r2.getEndCollabLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r2, r6, r7)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$getCollaboratorsListReadOnly$1", f = "ManageCollabViewModel.kt", l = {143}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39419b;

        public g(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.g> r2) {
                r0 = this;
                r0.f39419b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$g r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$g
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.f39419b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$g r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39418a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r5.f39419b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r6)
                goto L36
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                w9.a r6 = E.a.h()
                com.apple.android.music.model.Playlist r1 = r2.getPlaylistCollectionItemView()
                java.lang.String r1 = r1.getId()
                java.lang.String r4 = "getId(...)"
                kotlin.jvm.internal.l.f(r1, r4)
                r5.f39418a = r3
                w9.Q r6 = (p455w9.Q) r6
                java.lang.Object r6 = r6.z0(r1, r3, r5)
                if (r6 != r0) goto L36
                return r0
            L36:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                java.util.List r5 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getCollabList$p(r2)
                java.util.Objects.toString(r5)
                if (r6 == 0) goto L6e
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r6.getData()
                if (r5 == 0) goto L6e
                r6 = 0
                java.lang.Object r5 = p042bi.n.W(r6, r5)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                if (r5 == 0) goto L6e
                java.util.Map r5 = r5.getViews()
                if (r5 == 0) goto L6e
                java.lang.String r6 = "collaborators"
                java.lang.Object r5 = r5.get(r6)
                com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
                if (r5 == 0) goto L6e
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
                if (r5 == 0) goto L6e
                java.util.ArrayList r5 = p042bi.n.p0(r5)
                goto L6f
            L6e:
                r5 = 0
            L6f:
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$setCollabList$p(r2, r5)
                java.util.List r5 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getCollabList$p(r2)
                if (r5 == 0) goto L7f
                androidx.lifecycle.H r6 = r2.getCollaboratorsListLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r2, r6, r5)
            L7f:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$leaveCollaboration$1", f = "ManageCollabViewModel.kt", l = {170}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39421b;

        public h(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.h> r2) {
                r0 = this;
                r0.f39421b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$h r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$h
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.f39421b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$h r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39420a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r6.f39421b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r7)
                goto L2f
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                q9.l r7 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getCollaborationImpl$p(r2)
                com.apple.android.music.model.Playlist r1 = r2.getPlaylistCollectionItemView()
                long r4 = r1.getPersistentId()
                r6.f39420a = r3
                java.lang.Object r7 = r7.h(r4, r6)
                if (r7 != r0) goto L2f
                return r0
            L2f:
                r9.g r7 = (p359r9.g) r7
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                com.apple.android.music.model.Playlist r6 = r2.getPlaylistCollectionItemView()
                r6.getPersistentId()
                java.util.Objects.toString(r7)
                androidx.lifecycle.H r6 = r2.getLeaveCollabLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r2, r6, r7)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$queryPlaylistCollaborators$2", f = "ManageCollabViewModel.kt", l = {119}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public M6.d f39422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f39425d;

        public j(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.j> r3) {
                r0 = this;
                r0.f39424c = r1
                r0.f39425d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$j r2 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$j
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r1.f39424c
                boolean r1 = r1.f39425d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$j r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                r0 = 1
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r12.f39423b
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r3 = r12.f39424c
                if (r2 == 0) goto L19
                if (r2 != r0) goto L11
                M6.d r12 = r12.f39422a
                p020ai.r.b(r13)
                goto L4d
            L11:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L19:
                p020ai.r.b(r13)
                com.apple.android.medialibrary.library.MediaLibrary r13 = com.apple.android.medialibrary.library.a.d0()
                if (r13 != 0) goto L28
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L28:
                com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r4 = M6.d.b.ID_TYPE_PID
                com.apple.android.music.model.Playlist r5 = r3.getPlaylistCollectionItemView()
                long r5 = r5.getPersistentId()
                M6.d r7 = new M6.d
                r7.<init>(r2, r4, r5)
                boolean r2 = r12.f39425d
                com.apple.android.medialibrary.library.a r13 = (com.apple.android.medialibrary.library.a) r13
                zh.m r13 = r13.m0(r7, r2)
                r12.f39422a = r7
                r12.f39423b = r0
                java.lang.Object r13 = com.apple.android.music.utils.P0.a(r13, r12)
                if (r13 != r1) goto L4c
                return r1
            L4c:
                r12 = r7
            L4d:
                java.lang.String r1 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r13, r1)
                com.apple.android.medialibrary.results.l r13 = (com.apple.android.medialibrary.results.l) r13
                r1 = 0
                r2 = 0
                r4 = 6
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = C9.G.p(r13, r1, r2, r4)
                r13.release()
                r12.d()
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                if (r4 == 0) goto L72
                com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r4.getData()
                if (r12 == 0) goto L72
                int r12 = r12.length
                java.lang.Integer r13 = new java.lang.Integer
                r13.<init>(r12)
            L72:
                java.util.Objects.toString(r4)
                androidx.lifecycle.H r12 = r3.getManageCollabLiveData()
                r9.c r13 = new r9.c
                r13.<init>()
                if (r4 == 0) goto Lc3
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r4.getData()
                if (r5 == 0) goto Lc3
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                int r7 = r5.length
                r8 = r1
            L8d:
                if (r8 >= r7) goto Lbe
                r9 = r5[r8]
                com.apple.android.music.mediaapi.models.internals.Meta r10 = r9.getMeta()
                if (r10 == 0) goto L9c
                java.lang.String r10 = r10.getRole()
                goto L9d
            L9c:
                r10 = r2
            L9d:
                java.lang.String r11 = "Collaborator"
                boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
                if (r10 != 0) goto Lb9
                com.apple.android.music.mediaapi.models.internals.Meta r10 = r9.getMeta()
                if (r10 == 0) goto Lb0
                java.lang.String r10 = r10.getRole()
                goto Lb1
            Lb0:
                r10 = r2
            Lb1:
                java.lang.String r11 = "Host"
                boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
                if (r10 == 0) goto Lbc
            Lb9:
                r6.add(r9)
            Lbc:
                int r8 = r8 + r0
                goto L8d
            Lbe:
                java.util.ArrayList r5 = p042bi.v.O0(r6)
                goto Lc4
            Lc3:
                r5 = r2
            Lc4:
                r13.f74876a = r5
                if (r4 == 0) goto Lf5
                com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
                if (r4 == 0) goto Lf5
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                int r6 = r4.length
            Ld4:
                if (r1 >= r6) goto Lf1
                r7 = r4[r1]
                com.apple.android.music.mediaapi.models.internals.Meta r8 = r7.getMeta()
                if (r8 == 0) goto Le3
                java.lang.String r8 = r8.getRole()
                goto Le4
            Le3:
                r8 = r2
            Le4:
                java.lang.String r9 = "Pending"
                boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
                if (r8 == 0) goto Lef
                r5.add(r7)
            Lef:
                int r1 = r1 + r0
                goto Ld4
            Lf1:
                java.util.ArrayList r2 = p042bi.v.O0(r5)
            Lf5:
                r13.f74877b = r2
                kotlin.Unit r0 = kotlin.Unit.f62964a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r3, r12, r13)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$removeCollaborator$1", f = "ManageCollabViewModel.kt", l = {180}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39428c;

        public k(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.k> r3) {
                r0 = this;
                r0.f39427b = r1
                r0.f39428c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$k r2 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$k
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r1.f39427b
                java.lang.String r1 = r1.f39428c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$k r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39426a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r6.f39427b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r7)
                goto L31
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                q9.l r7 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getCollaborationImpl$p(r2)
                com.apple.android.music.model.Playlist r1 = r2.getPlaylistCollectionItemView()
                long r4 = r1.getPersistentId()
                r6.f39426a = r3
                java.lang.String r1 = r6.f39428c
                java.lang.Object r7 = r7.i(r4, r6, r1)
                if (r7 != r0) goto L31
                return r0
            L31:
                r9.h r7 = (p359r9.h) r7
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                com.apple.android.music.model.Playlist r6 = r2.getPlaylistCollectionItemView()
                r6.getPersistentId()
                java.util.Objects.toString(r7)
                androidx.lifecycle.H r6 = r2.getRemoveCollabLiveData()
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r2, r6, r7)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel", f = "ManageCollabViewModel.kt", l = {245}, m = "resetCollabInviteURL")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39432d;

        public l(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.l> r2) {
                r0 = this;
                r0.f39431c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39430b = r2
                int r2 = r1.f39432d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39432d = r2
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r1.f39431c
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$resetCollabInviteURL(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$resetCollabLinkAndShowShareLink$1", f = "ManageCollabViewModel.kt", l = {258}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39434b;

        public m(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.m> r2) {
                r0 = this;
                r0.f39434b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$m r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$m
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.f39434b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$m r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39433a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r4.f39434b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L23
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                r4.f39433a = r3
                java.lang.Object r4 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$resetCollabInviteURL(r2, r4)
                if (r4 != r0) goto L23
                return r0
            L23:
                androidx.lifecycle.H r4 = r2.getCollabActionsLiveData()
                java.lang.Integer r5 = new java.lang.Integer
                r0 = 7
                r5.<init>(r0)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$set(r2, r4, r5)
                androidx.lifecycle.H r4 = r2.getCollabActionsLiveData()
                java.lang.Integer r5 = new java.lang.Integer
                r0 = 10
                r5.<init>(r0)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$set(r2, r4, r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$showQRCode$1", f = "ManageCollabViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39435a;

        public n(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.n> r2) {
                r0 = this;
                r0.f39435a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$n r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$n
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0 = r0.f39435a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$n r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.n) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2 = r2.f39435a
                androidx.lifecycle.H r3 = r2.getCollabActionsLiveData()
                java.lang.Integer r0 = new java.lang.Integer
                r1 = 9
                r0.<init>(r1)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r2, r3, r0)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel f39436a;

        public o(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f39436a = r1
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r5) {
                r4 = this;
                v6.c r5 = (p434v6.c) r5
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$getTAG$cp()
                r0 = 0
                if (r5 == 0) goto Lb
                v6.d r1 = r5.f77404c
                goto Lc
            Lb:
                r1 = r0
            Lc:
                java.util.Objects.toString(r1)
                if (r5 == 0) goto L14
                v6.d r1 = r5.f77404c
                goto L15
            L14:
                r1 = r0
            L15:
                v6.d r2 = p434v6.d.UPDATED_PLAYLIST
                if (r1 == r2) goto L21
                if (r5 == 0) goto L1d
                v6.d r0 = r5.f77404c
            L1d:
                v6.d r1 = p434v6.d.MUTATED_PLAYLIST
                if (r0 != r1) goto L43
            L21:
                long r0 = r5.f77402a
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r4 = r4.f39436a
                com.apple.android.music.model.Playlist r2 = r4.getPlaylistCollectionItemView()
                long r2 = r2.getPersistentId()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L43
                r0 = 4
                int r5 = r5.f77403b
                if (r5 != r0) goto L43
                androidx.lifecycle.H r5 = r4.getCollabActionsLiveData()
                r0 = 8
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.access$post(r4, r5, r0)
            L43:
                return
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.Companion = r0
            return
    }

    public ManageCollabViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.collabActionsLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.endCollabLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.leaveCollabLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.removeCollabLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.swipeProceedUIRefreshLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.swipeCancelUIRefreshLiveData = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.manageCollabLiveData = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.collaboratorsListLiveData = r3
            r0 = 0
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            r2.collaborationInviteExpiryInMilliSec = r3
            q9.l r3 = new q9.l
            r3.<init>()
            r2.collaborationImpl = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.actOnRequestList = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.collaboratorSelectedLiveData = r3
            return
    }

    public static /* synthetic */ void a(java.lang.Long r0, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, android.view.View r2) {
            getLeaveCollabDialogBuilder$lambda$8(r0, r1, r2)
            return
    }

    public static final /* synthetic */ java.util.List access$getCollabList$p(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0) {
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.collabList
            return r0
    }

    public static final /* synthetic */ p339q9.l access$getCollaborationImpl$p(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0) {
            q9.l r0 = r0.collaborationImpl
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.TAG
            return r0
    }

    public static final /* synthetic */ void access$post(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0, androidx.lifecycle.H r1, java.lang.Object r2) {
            r0.post(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.Object access$resetCollabInviteURL(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.resetCollabInviteURL(r1)
            return r0
    }

    public static final /* synthetic */ void access$set(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0, androidx.lifecycle.H r1, java.lang.Object r2) {
            r0.set(r1, r2)
            return
    }

    public static final /* synthetic */ void access$setCollabList$p(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0, java.util.List r1) {
            r0.collabList = r1
            return
    }

    public static /* synthetic */ void b(java.lang.Long r0, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, android.view.View r2) {
            getRemoveCollabDialogBuilder$lambda$4(r0, r1, r2)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.mediaapi.models.MediaEntity r0, java.lang.Integer r1, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2, android.view.View r3) {
            getRemoveCollabDialogBuilder$lambda$6(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void d(java.lang.String r0, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, android.view.View r2) {
            getLeaveCollabDialogBuilder$lambda$9(r0, r1, r2)
            return
    }

    private static final void getLeaveCollabDialogBuilder$lambda$8(java.lang.Long r2, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r3, android.view.View r4) {
            if (r2 == 0) goto Lf
            long r0 = r2.longValue()
            androidx.lifecycle.H<java.lang.Long> r2 = r3.swipeCancelUIRefreshLiveData
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            r3.post(r2, r4)
        Lf:
            return
    }

    private static final void getLeaveCollabDialogBuilder$lambda$9(java.lang.String r0, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, android.view.View r2) {
            r1.leaveCollaboration()
            return
    }

    public static /* synthetic */ com.apple.android.music.commerce.fragments.C3368b.c getRemoveCollabDialogBuilder$default(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r1, android.content.Context r2, java.lang.Long r3, java.lang.Integer r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            r0 = 0
            if (r6 == 0) goto L6
            r3 = r0
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = r0
        Lb:
            com.apple.android.music.commerce.fragments.b$c r1 = r1.getRemoveCollabDialogBuilder(r2, r3, r4)
            return r1
    }

    private static final void getRemoveCollabDialogBuilder$lambda$4(java.lang.Long r2, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r3, android.view.View r4) {
            if (r2 == 0) goto Lf
            long r0 = r2.longValue()
            androidx.lifecycle.H<java.lang.Long> r2 = r3.swipeCancelUIRefreshLiveData
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            r3.post(r2, r4)
        Lf:
            return
    }

    private static final void getRemoveCollabDialogBuilder$lambda$6(com.apple.android.music.mediaapi.models.MediaEntity r0, java.lang.Integer r1, com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r2, android.view.View r3) {
            if (r0 == 0) goto L5
            r0.getId()
        L5:
            if (r1 == 0) goto L14
            int r1 = r1.intValue()
            androidx.lifecycle.H<java.lang.Integer> r3 = r2.swipeProceedUIRefreshLiveData
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.post(r3, r1)
        L14:
            if (r0 == 0) goto L1b
            java.lang.String r0 = r0.getId()
            goto L1c
        L1b:
            r0 = 0
        L1c:
            kotlin.jvm.internal.l.d(r0)
            r2.removeCollaborator(r0)
            return
    }

    private final <T> void post(androidx.lifecycle.H<T> r1, T r2) {
            r0 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.post>"
            kotlin.jvm.internal.l.e(r1, r0)
            androidx.lifecycle.MutableLiveData r1 = (androidx.lifecycle.MutableLiveData) r1
            r1.postValue(r2)
            return
    }

    public static /* synthetic */ void queryPlaylistCollaborators$default(com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r0, boolean r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            r0.queryPlaylistCollaborators(r1)
            return
    }

    private final java.lang.Object resetCollabInviteURL(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.l
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$l r0 = (com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.l) r0
            int r1 = r0.f39432d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39432d = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$l r0 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$l
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f39430b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39432d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r6 = r0.f39429a
            p020ai.r.b(r7)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r7)
            q9.l r7 = r6.collaborationImpl
            com.apple.android.music.model.Playlist r2 = r6.getPlaylistCollectionItemView()
            long r4 = r2.getPersistentId()
            r0.f39429a = r6
            r0.f39432d = r3
            java.lang.Object r7 = r7.j(r4, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            r9.i r7 = (p359r9.i) r7
            java.util.Objects.toString(r7)
            com.apple.android.music.mediaapi.models.Error r0 = r7.f74886a
            if (r0 != 0) goto L71
            com.apple.android.music.model.Playlist r0 = r6.getPlaylistCollectionItemView()
            java.lang.String r1 = r7.f74887b
            r0.setCollaborationInviteUrl(r1)
            java.lang.Long r7 = r7.f74888c
            if (r7 == 0) goto L6a
            long r0 = r7.longValue()
            com.apple.android.music.model.Playlist r7 = r6.getPlaylistCollectionItemView()
            r7.setCollaborationInviteExpiry(r0)
        L6a:
            com.apple.android.music.model.Playlist r6 = r6.getPlaylistCollectionItemView()
            r6.getCollaborationInviteUrl()
        L71:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private final <T> void set(androidx.lifecycle.H<T> r1, T r2) {
            r0 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel.set>"
            kotlin.jvm.internal.l.e(r1, r0)
            androidx.lifecycle.MutableLiveData r1 = (androidx.lifecycle.MutableLiveData) r1
            r1.setValue(r2)
            return
    }

    private final void startListeningCloudServiceEvents() {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L2d
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.l r1 = p502yh.a.a()
            Xh.b r0 = r0.f37789s
            Kh.p r0 = r0.i(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$o r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$o
            r1.<init>(r3)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.i r0 = r0.j(r1, r2)
            r3.entityChangeDisposable = r0
        L2d:
            return
    }

    public final void actOnCollabRequest(java.lang.String r3, boolean r4) {
            r2 = this;
            java.lang.String r0 = "socialProfileid"
            kotlin.jvm.internal.l.g(r3, r0)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0.<init>(r3, r4)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r0}
            androidx.lifecycle.H<java.lang.Integer> r4 = r2.collabActionsLiveData
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.post(r4, r0)
            u3.a r4 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$b r0 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$b
            r1 = 0
            r0.<init>(r2, r3, r1)
            r2 = 3
            Nj.C1699g.c(r4, r1, r1, r0, r2)
            return
    }

    public final void actOnProfileButtonClick(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            if (r5 == 0) goto L1b
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.SocialProfile
            if (r0 == 0) goto L1b
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$c r2 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$c
            r2.<init>(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$d r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$d
            r3 = 0
            r1.<init>(r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r2, r3, r1, r4)
        L1b:
            return
    }

    public final Nj.InterfaceC1721r0 changeInvitationType(boolean r4) {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$e r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$e
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.J0 r3 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            return r3
    }

    public final void endCollaboration() {
            r3 = this;
            com.apple.android.music.model.Playlist r0 = r3.getPlaylistCollectionItemView()
            r0.getPersistentId()
            androidx.lifecycle.H<java.lang.Integer> r0 = r3.collabActionsLiveData
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.post(r0, r1)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$f r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$f
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final java.util.List<kotlin.Pair<java.lang.String, java.lang.Boolean>> getActOnRequestList() {
            r0 = this;
            java.util.List<kotlin.Pair<java.lang.String, java.lang.Boolean>> r0 = r0.actOnRequestList
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Integer> getCollabActionsLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Integer> r0 = r0.collabActionsLiveData
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getCollaboratorItem() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.collaboratorItem
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> getCollaboratorSelectedLiveData() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.collaboratorSelectedLiveData
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getCollaboratorsListLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.collaboratorsListLiveData
            return r0
    }

    public final void getCollaboratorsListReadOnly() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$g r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$g
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final androidx.lifecycle.H<p359r9.d> getEndCollabLiveData() {
            r0 = this;
            androidx.lifecycle.H<r9.d> r0 = r0.endCollabLiveData
            return r0
    }

    public final com.apple.android.music.commerce.fragments.C3368b.c getLeaveCollabDialogBuilder(android.content.Context r6, java.lang.String r7, java.lang.Long r8) {
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r2 = r6.getString(r2)
            Oa.b r3 = new Oa.b
            r4 = 1
            r3.<init>(r8, r4, r5)
            r1.<init>(r2, r3)
            r0.add(r1)
            com.apple.android.music.commerce.fragments.b$d r8 = new com.apple.android.music.commerce.fragments.b$d
            r1 = 2132017992(0x7f140348, float:1.9674278E38)
            java.lang.String r1 = r6.getString(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.k r2 = new com.apple.android.music.collection.mediaapi.viewmodel.k
            r3 = 0
            r2.<init>(r7, r3, r5)
            r8.<init>(r1, r2)
            com.apple.android.music.commerce.fragments.b$c r5 = I6.P.d(r0, r8)
            r7 = 2132018640(0x7f1405d0, float:1.9675592E38)
            java.lang.String r7 = r6.getString(r7)
            r5.f40223a = r7
            r7 = 2132018639(0x7f1405cf, float:1.967559E38)
            java.lang.String r6 = r6.getString(r7)
            r5.f40224b = r6
            r5.f40225c = r0
            return r5
    }

    public final androidx.lifecycle.H<p359r9.g> getLeaveCollabLiveData() {
            r0 = this;
            androidx.lifecycle.H<r9.g> r0 = r0.leaveCollabLiveData
            return r0
    }

    public final androidx.lifecycle.H<p359r9.c> getManageCollabLiveData() {
            r0 = this;
            androidx.lifecycle.H<r9.c> r0 = r0.manageCollabLiveData
            return r0
    }

    public final com.apple.android.music.model.Playlist getPlaylistCollectionItemView() {
            r0 = this;
            com.apple.android.music.model.Playlist r0 = r0.playlistCollectionItemView
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "playlistCollectionItemView"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final com.apple.android.music.commerce.fragments.C3368b.c getRemoveCollabDialogBuilder(android.content.Context r5, java.lang.Long r6, java.lang.Integer r7) {
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r2 = r5.getString(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.l r3 = new com.apple.android.music.collection.mediaapi.viewmodel.l
            r3.<init>(r6, r4)
            r1.<init>(r2, r3)
            r0.add(r1)
            if (r7 != 0) goto L24
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r4.collaboratorItem
            goto L3e
        L24:
            androidx.lifecycle.H<r9.c> r6 = r4.manageCollabLiveData
            java.lang.Object r6 = r6.getValue()
            r9.c r6 = (p359r9.c) r6
            if (r6 == 0) goto L3d
            java.util.ArrayList r6 = r6.f74876a
            if (r6 == 0) goto L3d
            int r1 = r7.intValue()
            java.lang.Object r6 = p042bi.v.e0(r1, r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            goto L3e
        L3d:
            r6 = 0
        L3e:
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017993(0x7f140349, float:1.967428E38)
            java.lang.String r2 = r5.getString(r2)
            com.apple.android.music.collection.mediaapi.viewmodel.m r3 = new com.apple.android.music.collection.mediaapi.viewmodel.m
            r3.<init>(r6, r7, r4)
            r1.<init>(r2, r3)
            com.apple.android.music.commerce.fragments.b$c r4 = I6.P.d(r0, r1)
            r6 = 2132019315(0x7f140873, float:1.9676961E38)
            java.lang.String r6 = r5.getString(r6)
            r4.f40223a = r6
            r6 = 2132019314(0x7f140872, float:1.967696E38)
            java.lang.String r5 = r5.getString(r6)
            r4.f40224b = r5
            r4.f40225c = r0
            return r4
    }

    public final androidx.lifecycle.H<p359r9.h> getRemoveCollabLiveData() {
            r0 = this;
            androidx.lifecycle.H<r9.h> r0 = r0.removeCollabLiveData
            return r0
    }

    public final android.os.Bundle getResultBundle() {
            r0 = this;
            android.os.Bundle r0 = r0.resultBundle
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Long> getSwipeCancelUIRefreshLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Long> r0 = r0.swipeCancelUIRefreshLiveData
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Integer> getSwipeProceedUIRefreshLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Integer> r0 = r0.swipeProceedUIRefreshLiveData
            return r0
    }

    public final boolean isCollaboratorDetailPage() {
            r0 = this;
            boolean r0 = r0.isCollaboratorDetailPage
            return r0
    }

    public final boolean isHost() {
            r1 = this;
            com.apple.android.music.model.Playlist r0 = r1.getPlaylistCollectionItemView()
            boolean r0 = r0.isOwner()
            if (r0 == 0) goto L16
            com.apple.android.music.model.Playlist r1 = r1.getPlaylistCollectionItemView()
            boolean r1 = r1.isCollaborative()
            if (r1 == 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final boolean isSelfProfile() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.collaboratorItem
            if (r0 == 0) goto L16
            java.lang.String r1 = r1.currentUserProfileId
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getId()
            goto Le
        Ld:
            r0 = 0
        Le:
            kotlin.jvm.internal.l.d(r0)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            return r1
        L16:
            r1 = 1
            return r1
    }

    public final boolean isSelfProfile(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = r0.currentUserProfileId
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            return r0
    }

    public final void leaveCollaboration() {
            r3 = this;
            com.apple.android.music.model.Playlist r0 = r3.getPlaylistCollectionItemView()
            r0.getPersistentId()
            androidx.lifecycle.H<java.lang.Integer> r0 = r3.collabActionsLiveData
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.post(r0, r1)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$h r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$h
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r0 = this;
            super.onCleared()
            Ah.b r0 = r0.entityChangeDisposable
            if (r0 == 0) goto La
            r0.dispose()
        La:
            return
    }

    public final void onCollaboratorSelected(com.apple.android.music.mediaapi.models.SocialProfile r2) {
            r1 = this;
            java.lang.String r0 = "collaborator"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r1.collaboratorSelectedLiveData
            r1.post(r0, r2)
            return
    }

    public final void parseArguments(android.os.Bundle r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto La
            java.lang.String r1 = "mediaentity_item_collaborator"
            java.io.Serializable r1 = r3.getSerializable(r1)
            goto Lb
        La:
            r1 = r0
        Lb:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            r2.collaboratorItem = r1
            if (r1 == 0) goto L13
            r1 = 1
            goto L14
        L13:
            r1 = 0
        L14:
            r2.isCollaboratorDetailPage = r1
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.storeapi.model.UserProfile r1 = Xa.c.c()
            if (r1 == 0) goto L26
            java.lang.String r1 = r1.getSocialProfileId()
            goto L27
        L26:
            r1 = r0
        L27:
            r2.currentUserProfileId = r1
            if (r3 == 0) goto L32
            java.lang.String r1 = "collection_item_view"
            java.io.Serializable r3 = r3.getSerializable(r1)
            goto L33
        L32:
            r3 = r0
        L33:
            boolean r1 = r3 instanceof com.apple.android.music.model.Playlist
            if (r1 == 0) goto L3a
            r0 = r3
            com.apple.android.music.model.Playlist r0 = (com.apple.android.music.model.Playlist) r0
        L3a:
            if (r0 == 0) goto L58
            r2.setPlaylistCollectionItemView(r0)
            com.apple.android.music.model.Playlist r3 = r2.getPlaylistCollectionItemView()
            long r0 = r3.getCollaborationInviteExpiry()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            r2.collaborationInviteExpiryInMilliSec = r3
            com.apple.android.music.model.Playlist r3 = r2.getPlaylistCollectionItemView()
            r3.getCollaborationInviteUrl()
            r2.startListeningCloudServiceEvents()
            return
        L58:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "No pl passed in!"
            r2.<init>(r3)
            throw r2
    }

    public final void postCollabEvent(int r2) {
            r1 = this;
            androidx.lifecycle.H<java.lang.Integer> r0 = r1.collabActionsLiveData
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.post(r0, r2)
            return
    }

    public final void queryPlaylistCollaborators(boolean r5) {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$i r2 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$i
            r2.<init>(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$j r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$j
            r3 = 0
            r1.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r2, r3, r1, r4)
            return
    }

    public final void removeCollaborator(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "socialProfileId"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.model.Playlist r0 = r3.getPlaylistCollectionItemView()
            r0.getPersistentId()
            androidx.lifecycle.H<java.lang.Integer> r0 = r3.collabActionsLiveData
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.post(r0, r1)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$k r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$k
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void resetCollabLinkAndShowShareLink() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$m r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$m
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void setActOnRequestList(java.util.List<kotlin.Pair<java.lang.String, java.lang.Boolean>> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.actOnRequestList = r2
            return
    }

    public final void setCollabActionsLiveData(androidx.lifecycle.H<java.lang.Integer> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.collabActionsLiveData = r2
            return
    }

    public final void setCollaboratorDetailPage(boolean r1) {
            r0 = this;
            r0.isCollaboratorDetailPage = r1
            return
    }

    public final void setCollaboratorItem(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.collaboratorItem = r1
            return
    }

    public final void setCollaboratorSelectedLiveData(androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.collaboratorSelectedLiveData = r2
            return
    }

    public final void setCollaboratorsListLiveData(androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.collaboratorsListLiveData = r2
            return
    }

    public final void setEndCollabLiveData(androidx.lifecycle.H<p359r9.d> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.endCollabLiveData = r2
            return
    }

    public final void setLeaveCollabLiveData(androidx.lifecycle.H<p359r9.g> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.leaveCollabLiveData = r2
            return
    }

    public final void setManageCollabLiveData(androidx.lifecycle.H<p359r9.c> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.manageCollabLiveData = r2
            return
    }

    public final void setPlaylistCollectionItemView(com.apple.android.music.model.Playlist r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.playlistCollectionItemView = r2
            return
    }

    public final void setRemoveCollabLiveData(androidx.lifecycle.H<p359r9.h> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.removeCollabLiveData = r2
            return
    }

    public final void setResultBundle(android.os.Bundle r1) {
            r0 = this;
            r0.resultBundle = r1
            return
    }

    public final void setSwipeCancelUIRefreshLiveData(androidx.lifecycle.H<java.lang.Long> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.swipeCancelUIRefreshLiveData = r2
            return
    }

    public final void setSwipeProceedUIRefreshLiveData(androidx.lifecycle.H<java.lang.Integer> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.swipeProceedUIRefreshLiveData = r2
            return
    }

    public final void showQRCode() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$n r1 = new com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$n
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void showShareLink() {
            r2 = this;
            androidx.lifecycle.H<java.lang.Integer> r0 = r2.collabActionsLiveData
            r1 = 10
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.post(r0, r1)
            return
    }
}

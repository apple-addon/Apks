package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 f2\u00020\u0001:\u0001gB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00112\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b)\u0010\u0013J\u000f\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010\u001fJ\u000f\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010\u001fJ'\u0010/\u001a\u00020\u0011\"\u0004\b\u0000\u0010,*\b\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010.\u001a\u00028\u0000H\u0002¢\u0006\u0004\b/\u00100R\u001e\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R>\u0010?\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0=j\b\u0012\u0004\u0012\u00020\f`>0<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\u000e\"\u0004\bH\u0010IR$\u0010J\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010P\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010K\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010OR$\u0010S\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010K\u001a\u0004\bT\u0010M\"\u0004\bU\u0010OR\"\u0010V\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u00105\u001a\u0004\bW\u00107\"\u0004\bX\u00109R\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00140-8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\b0]8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001f\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0-8\u0006¢\u0006\f\n\u0004\bb\u0010Z\u001a\u0004\bc\u0010\\R#\u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00160-8\u0006¢\u0006\f\n\u0004\bd\u0010Z\u001a\u0004\be\u0010\\¨\u0006h"}, d2 = {"Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroid/os/Bundle;", "arguments", "", "parseArguments", "(Landroid/os/Bundle;)Z", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getAllReactions", "()Ljava/util/List;", "", "emoji", "", "updateReaction", "(Ljava/lang/String;)V", "", "num", "", "getMostRecentReactions", "(ILjava/lang/String;)Ljava/util/List;", "Landroidx/fragment/app/G;", "fm", "Lcom/apple/android/music/common/views/EmojiKeyboard;", "showEmojiKeyboard", "(Landroidx/fragment/app/G;)Lcom/apple/android/music/common/views/EmojiKeyboard;", "resetCurrentData", "()V", "", "reactions", "populateReactionToCollaborators", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "reactionString", "reactionEntity", "addToReactionMap", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "newEmoji", "updateReactionLocally", "clearCurrentReaction", "queryReactionsForTrack", "T", "Landroidx/lifecycle/H;", "value", "post", "(Landroidx/lifecycle/H;Ljava/lang/Object;)V", "mediaEntityReactionsList", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "trackPlaylistItemPid", "J", "getTrackPlaylistItemPid", "()J", "setTrackPlaylistItemPid", "(J)V", "currentUserProfileId", "Ljava/lang/String;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "reactionToListMap", "Ljava/util/Map;", "getReactionToListMap", "()Ljava/util/Map;", "setReactionToListMap", "(Ljava/util/Map;)V", "reactionList", "Ljava/util/List;", "getReactionList", "setReactionList", "(Ljava/util/List;)V", "latestReaction", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getLatestReaction", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setLatestReaction", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "currentUsersReaction", "getCurrentUsersReaction", "setCurrentUsersReaction", "track", "getTrack", "setTrack", "playlistPersistentId", "getPlaylistPersistentId", "setPlaylistPersistentId", "collabPageLiveData", "Landroidx/lifecycle/H;", "getCollabPageLiveData", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "showEmojiBarLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getShowEmojiBarLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "currentUsersReactionLiveData", "getCurrentUsersReactionLiveData", "mostRecentReactionsListLiveData", "getMostRecentReactionsListLiveData", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactionsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.actionsheet.ReactionsViewModel.a Companion = null;
    public static final int NUM_REACTIONS_TO_ANIMATE = 3;
    public static final int REFRESH_DATA = 8;
    private static final java.lang.String TAG = "ReactionsViewModel";
    private final androidx.lifecycle.H<java.lang.Integer> collabPageLiveData;
    private java.lang.String currentUserProfileId;
    private com.apple.android.music.mediaapi.models.MediaEntity currentUsersReaction;
    private final androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> currentUsersReactionLiveData;
    private com.apple.android.music.mediaapi.models.MediaEntity latestReaction;
    private com.apple.android.music.mediaapi.models.MediaEntity[] mediaEntityReactionsList;
    private final androidx.lifecycle.H<java.util.List<java.lang.String>> mostRecentReactionsListLiveData;
    private long playlistPersistentId;
    private java.util.List<java.lang.String> reactionList;
    private java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> reactionToListMap;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> showEmojiBarLiveData;
    private com.apple.android.music.mediaapi.models.MediaEntity track;
    private long trackPlaylistItemPid;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.common.actionsheet.ReactionsViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$queryReactionsForTrack$2", f = "ReactionsViewModel.kt", l = {287, 294}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary f40844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M6.d f40845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.ReactionsViewModel f40846d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$queryReactionsForTrack$2$1", f = "ReactionsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.actionsheet.ReactionsViewModel f40847a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse f40848b;

            public a(com.apple.android.music.common.actionsheet.ReactionsViewModel r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.ReactionsViewModel.c.a> r3) {
                    r0 = this;
                    r0.f40847a = r1
                    r0.f40848b = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.common.actionsheet.ReactionsViewModel$c$a r2 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$c$a
                    com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r1.f40847a
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.f40848b
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.actionsheet.ReactionsViewModel$c$a r0 = (com.apple.android.music.common.actionsheet.ReactionsViewModel.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r1.f40848b
                    if (r2 == 0) goto Le
                    com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getData()
                    goto Lf
                Le:
                    r2 = 0
                Lf:
                    com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r1.f40847a
                    com.apple.android.music.common.actionsheet.ReactionsViewModel.access$populateReactionToCollaborators(r1, r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public c(com.apple.android.medialibrary.library.MediaLibrary r1, M6.d r2, com.apple.android.music.common.actionsheet.ReactionsViewModel r3, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.ReactionsViewModel.c> r4) {
                r0 = this;
                r0.f40844b = r1
                r0.f40845c = r2
                r0.f40846d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.actionsheet.ReactionsViewModel$c r3 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$c
                M6.d r0 = r2.f40845c
                com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r2.f40846d
                com.apple.android.medialibrary.library.MediaLibrary r2 = r2.f40844b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.actionsheet.ReactionsViewModel$c r0 = (com.apple.android.music.common.actionsheet.ReactionsViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f40843a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L66
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                p020ai.r.b(r7)
                goto L30
            L1c:
                p020ai.r.b(r7)
                com.apple.android.medialibrary.library.MediaLibrary r7 = r6.f40844b
                M6.d r1 = r6.f40845c
                zh.m r7 = r7.x(r1)
                r6.f40843a = r3
                java.lang.Object r7 = com.apple.android.music.utils.P0.a(r7, r6)
                if (r7 != r0) goto L30
                goto L65
            L30:
                java.lang.String r1 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r7, r1)
                com.apple.android.medialibrary.results.l r7 = (com.apple.android.medialibrary.results.l) r7
                r1 = 0
                r3 = 6
                r4 = 0
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = C9.G.p(r7, r1, r4, r3)     // Catch: java.lang.Throwable -> L69
                r7.release()
                com.apple.android.music.common.actionsheet.ReactionsViewModel.access$getTAG$cp()
                if (r1 == 0) goto L52
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r1.getData()
                if (r7 == 0) goto L52
                int r7 = r7.length
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r7)
            L52:
                Xj.c r7 = Nj.Y.f13596a
                Oj.e r7 = Uj.q.f22955a
                com.apple.android.music.common.actionsheet.ReactionsViewModel$c$a r3 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$c$a
                com.apple.android.music.common.actionsheet.ReactionsViewModel r5 = r6.f40846d
                r3.<init>(r5, r1, r4)
                r6.f40843a = r2
                java.lang.Object r6 = Nj.C1699g.f(r7, r3, r6)
                if (r6 != r0) goto L66
            L65:
                return r0
            L66:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L69:
                r6 = move-exception
                r7.release()
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.ReactionsViewModel f40849a;

        public d(com.apple.android.music.common.actionsheet.ReactionsViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f40849a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.common.actionsheet.ReactionsViewModel.access$getTAG$cp()
                com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r0.f40849a
                com.apple.android.music.common.actionsheet.ReactionsViewModel.access$queryReactionsForTrack(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$updateReaction$2", f = "ReactionsViewModel.kt", l = {201}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.ReactionsViewModel f40851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f40852c;

        public e(com.apple.android.music.common.actionsheet.ReactionsViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.ReactionsViewModel.e> r3) {
                r0 = this;
                r0.f40851b = r1
                r0.f40852c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.actionsheet.ReactionsViewModel$e r2 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$e
                com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r1.f40851b
                java.lang.String r1 = r1.f40852c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.actionsheet.ReactionsViewModel$e r0 = (com.apple.android.music.common.actionsheet.ReactionsViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                r17 = this;
                r0 = r17
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f40850a
                com.apple.android.music.common.actionsheet.ReactionsViewModel r3 = r0.f40851b
                r4 = 1
                if (r2 == 0) goto L1c
                if (r2 != r4) goto L14
                p020ai.r.b(r18)
                r0 = r18
                goto Lef
            L14:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1c:
                p020ai.r.b(r18)
                com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
                if (r2 != 0) goto L2b
                com.apple.android.music.common.actionsheet.ReactionsViewModel.access$getTAG$cp()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L2b:
                com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r6 = M6.d.b.ID_TYPE_PID
                long r7 = r3.getPlaylistPersistentId()
                M6.d r11 = new M6.d
                r11.<init>(r5, r6, r7)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r3.getTrack()
                r7 = 0
                if (r5 == 0) goto L44
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
                goto L45
            L44:
                r5 = r7
            L45:
                boolean r8 = r5 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
                if (r8 == 0) goto L4c
                r7 = r5
                com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r7
            L4c:
                if (r7 == 0) goto L59
                java.lang.Long r5 = r7.getPlaylistItemPersistentId()
                if (r5 == 0) goto L59
                long r7 = r5.longValue()
                goto L5d
            L59:
                long r7 = r3.getTrackPlaylistItemPid()
            L5d:
                com.apple.android.medialibrary.library.MediaLibrary$e r5 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainerItem
                M6.d r12 = new M6.d
                r12.<init>(r5, r6, r7)
                java.lang.String r13 = com.apple.android.music.common.actionsheet.ReactionsViewModel.access$getCurrentUserProfileId$p(r3)
                java.lang.String r5 = r0.f40852c
                if (r5 != 0) goto L6e
                java.lang.String r5 = ""
            L6e:
                r14 = r5
                r15 = r2
                com.apple.android.medialibrary.library.a r15 = (com.apple.android.medialibrary.library.a) r15
                boolean r2 = r15.isReady()
                if (r2 == 0) goto Lcd
                int r2 = I6.z.f7368k
                com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r10 = r15.f37778g
                java.lang.String r2 = "library"
                kotlin.jvm.internal.l.g(r10, r2)
                java.lang.String r2 = "profileId"
                kotlin.jvm.internal.l.g(r13, r2)
                java.lang.String r2 = "operationManager"
                E6.a r5 = r15.f37775d
                kotlin.jvm.internal.l.g(r5, r2)
                java.lang.String r2 = "idGenerator"
                E5.b r6 = r15.f37776e
                kotlin.jvm.internal.l.g(r6, r2)
                I6.z r9 = new I6.z
                java.lang.Object r2 = r6.f3194a
                java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
                int r16 = r2.getAndIncrement()
                r9.<init>(r10, r11, r12, r13, r14, r15, r16)
                java.util.concurrent.ExecutorService r2 = I6.V.f7270e
                Oh.o r6 = Wh.a.f25060a
                Oh.d r6 = new Oh.d
                r6.<init>(r2)
                Mh.o r2 = r9.l(r6)
                G6.i r6 = new G6.i
                r6.<init>(r9, r5)
                Mh.f r7 = new Mh.f
                r7.<init>(r2, r6)
                G6.h r2 = new G6.h
                r2.<init>(r9, r5)
                Mh.d r6 = new Mh.d
                r6.<init>(r7, r2)
                G6.j r2 = new G6.j
                r2.<init>(r9, r5)
                Mh.g r5 = new Mh.g
                r5.<init>(r6, r2)
                goto Le6
            Lcd:
                A6.b r2 = new A6.b
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "ReactionToPlaylistItem error, state = "
                r5.<init>(r6)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = r15.f37779h
                r5.append(r6)
                java.lang.String r5 = r5.toString()
                r2.<init>(r5)
                Mh.h r5 = p522zh.m.e(r2)
            Le6:
                r0.f40850a = r4
                java.lang.Object r0 = com.apple.android.music.utils.P0.a(r5, r0)
                if (r0 != r1) goto Lef
                return r1
            Lef:
                java.lang.String r1 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                com.apple.android.medialibrary.results.SVMediaError r0 = (com.apple.android.medialibrary.results.SVMediaError) r0
                com.apple.android.music.common.actionsheet.ReactionsViewModel.access$getTAG$cp()
                r0.toString()
                com.apple.android.medialibrary.results.SVMediaError$a r0 = r0.code()
                com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
                if (r0 != r1) goto L107
                com.apple.android.music.common.actionsheet.ReactionsViewModel.access$queryReactionsForTrack(r3)
            L107:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.apple.android.music.common.actionsheet.ReactionsViewModel$a r0 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$a
            r0.<init>()
            com.apple.android.music.common.actionsheet.ReactionsViewModel.Companion = r0
            return
    }

    public ReactionsViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            r0 = -1
            r2.trackPlaylistItemPid = r0
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.reactionToListMap = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.reactionList = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.collabPageLiveData = r3
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r3.<init>()
            r2.showEmojiBarLiveData = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.currentUsersReactionLiveData = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.mostRecentReactionsListLiveData = r3
            return
    }

    public static final /* synthetic */ java.lang.String access$getCurrentUserProfileId$p(com.apple.android.music.common.actionsheet.ReactionsViewModel r0) {
            java.lang.String r0 = r0.currentUserProfileId
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.common.actionsheet.ReactionsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ void access$populateReactionToCollaborators(com.apple.android.music.common.actionsheet.ReactionsViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity[] r1) {
            r0.populateReactionToCollaborators(r1)
            return
    }

    public static final /* synthetic */ void access$queryReactionsForTrack(com.apple.android.music.common.actionsheet.ReactionsViewModel r0) {
            r0.queryReactionsForTrack()
            return
    }

    private final void addToReactionMap(java.lang.String r6, com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r5 = this;
            if (r6 == 0) goto L64
            java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r5.reactionToListMap
            boolean r0 = r0.containsKey(r6)
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Reaction"
            if (r0 == 0) goto L20
            java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r5.reactionToListMap
            java.lang.Object r6 = r0.get(r6)
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            if (r6 == 0) goto L3a
            kotlin.jvm.internal.l.e(r7, r1)
            r0 = r7
            com.apple.android.music.mediaapi.models.Reaction r0 = (com.apple.android.music.mediaapi.models.Reaction) r0
            r6.add(r0)
            goto L3a
        L20:
            java.util.List<java.lang.String> r0 = r5.reactionList
            r0.add(r6)
            java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r5.reactionToListMap
            kotlin.jvm.internal.l.e(r7, r1)
            r2 = r7
            com.apple.android.music.mediaapi.models.Reaction r2 = (com.apple.android.music.mediaapi.models.Reaction) r2
            r3 = 1
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = new com.apple.android.music.mediaapi.models.MediaEntity[r3]
            r4 = 0
            r3[r4] = r2
            java.util.ArrayList r2 = p042bi.o.p(r3)
            r0.put(r6, r2)
        L3a:
            kotlin.jvm.internal.l.e(r7, r1)
            r6 = r7
            com.apple.android.music.mediaapi.models.Reaction r6 = (com.apple.android.music.mediaapi.models.Reaction) r6
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r6.getLibraryAttributes()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes"
            kotlin.jvm.internal.l.e(r6, r0)
            com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes r6 = (com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes) r6
            java.lang.String r6 = r6.getPersonCloudIdentifier()
            if (r6 == 0) goto L64
            java.lang.String r0 = r5.currentUserProfileId
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L64
            r5.currentUsersReaction = r7
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r7.getAttributes()
            if (r5 == 0) goto L64
            r5.getReaction()
        L64:
            return
    }

    private final void clearCurrentReaction() {
            r3 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.currentUsersReaction
            r1 = 0
            if (r0 == 0) goto L10
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getReaction()
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L26
            java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r3.reactionToListMap
            java.lang.Object r0 = r2.get(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L26
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r3.currentUsersReaction
            java.util.Collection r0 = kotlin.jvm.internal.J.a(r0)
            r0.remove(r2)
        L26:
            r3.currentUsersReaction = r1
            return
    }

    public static /* synthetic */ java.util.List getMostRecentReactions$default(com.apple.android.music.common.actionsheet.ReactionsViewModel r0, int r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            java.util.List r0 = r0.getMostRecentReactions(r1, r2)
            return r0
    }

    private final void populateReactionToCollaborators(com.apple.android.music.mediaapi.models.MediaEntity[] r7) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.reactionList = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r6.reactionToListMap = r0
            r0 = 0
            r1 = 0
            if (r7 == 0) goto L2a
            int r2 = r7.length
            r3 = r0
        L14:
            if (r3 >= r2) goto L2a
            r4 = r7[r3]
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r4.getAttributes()
            if (r5 == 0) goto L23
            java.lang.String r5 = r5.getReaction()
            goto L24
        L23:
            r5 = r1
        L24:
            r6.addToReactionMap(r5, r4)
            int r3 = r3 + 1
            goto L14
        L2a:
            if (r7 == 0) goto L33
            java.lang.Object r0 = p042bi.n.W(r0, r7)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L34
        L33:
            r0 = r1
        L34:
            r6.latestReaction = r0
            androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r6.currentUsersReactionLiveData
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r6.currentUsersReaction
            r6.post(r0, r2)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r6.track
            if (r0 == 0) goto L5a
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.getMeta()
            if (r0 == 0) goto L5a
            java.util.Map r0 = r0.getAssociations()
            if (r0 == 0) goto L5a
            java.lang.String r2 = "reactions"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Association r0 = (com.apple.android.music.mediaapi.models.internals.Association) r0
            if (r0 == 0) goto L5a
            r0.setEntities(r7)
        L5a:
            r6.mediaEntityReactionsList = r7
            androidx.lifecycle.H<java.util.List<java.lang.String>> r7 = r6.mostRecentReactionsListLiveData
            r0 = 3
            r2 = 2
            java.util.List r0 = getMostRecentReactions$default(r6, r0, r1, r2, r1)
            r6.post(r7, r0)
            androidx.lifecycle.H<java.lang.Integer> r7 = r6.collabPageLiveData
            r0 = 8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.post(r7, r0)
            return
    }

    private final <T> void post(androidx.lifecycle.H<T> r1, T r2) {
            r0 = this;
            boolean r0 = r1 instanceof androidx.lifecycle.MutableLiveData
            if (r0 == 0) goto L7
            androidx.lifecycle.MutableLiveData r1 = (androidx.lifecycle.MutableLiveData) r1
            goto L8
        L7:
            r1 = 0
        L8:
            if (r1 == 0) goto Ld
            r1.postValue(r2)
        Ld:
            return
    }

    private final void queryReactionsForTrack() {
            r6 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L7
            return
        L7:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainerItem
            M6.d$b r2 = M6.d.b.ID_TYPE_PID
            long r3 = r6.trackPlaylistItemPid
            M6.d r5 = new M6.d
            r5.<init>(r1, r2, r3)
            u3.a r1 = androidx.lifecycle.c0.a(r6)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            Nj.D$a r3 = Nj.D.a.f13561a
            com.apple.android.music.common.actionsheet.ReactionsViewModel$b r4 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$b
            r4.<init>(r3)
            ei.e r2 = r2.plus(r4)
            com.apple.android.music.common.actionsheet.ReactionsViewModel$c r3 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$c
            r4 = 0
            r3.<init>(r0, r5, r6, r4)
            r6 = 2
            Nj.C1699g.c(r1, r2, r4, r3, r6)
            return
    }

    private final void resetCurrentData() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.reactionList = r0
            r0 = 0
            r3.latestReaction = r0
            r3.mediaEntityReactionsList = r0
            r1 = -1
            r3.trackPlaylistItemPid = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r3.reactionToListMap = r1
            r3.currentUsersReaction = r0
            r3.track = r0
            r0 = 0
            r3.playlistPersistentId = r0
            return
    }

    private final void updateReactionLocally(java.lang.String r196) {
            r195 = this;
            r0 = r195
            r1 = r196
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.currentUsersReaction
            r3 = 0
            if (r2 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L14
            java.lang.String r2 = r2.getReaction()
            goto L15
        L14:
            r2 = r3
        L15:
            if (r2 == 0) goto L46
            java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> r4 = r0.reactionToListMap
            java.lang.Object r4 = r4.get(r2)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L46
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r0.currentUsersReaction
            boolean r5 = p042bi.v.T(r4, r5)
            r6 = 1
            if (r5 != r6) goto L46
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r0.currentUsersReaction
            java.util.Collection r6 = kotlin.jvm.internal.J.a(r4)
            r6.remove(r5)
            r4.size()
            int r4 = r4.size()
            if (r4 != 0) goto L46
            java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> r4 = r0.reactionToListMap
            r4.remove(r2)
            java.util.List<java.lang.String> r4 = r0.reactionList
            r4.remove(r2)
        L46:
            if (r1 != 0) goto L53
            r0.clearCurrentReaction()
            androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r0.currentUsersReactionLiveData
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.currentUsersReaction
            r0.post(r1, r2)
            return
        L53:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.currentUsersReaction
            if (r2 != 0) goto L8b
            com.apple.android.music.model.Reaction r2 = new com.apple.android.music.model.Reaction
            r2.<init>()
            r2.setReaction(r1)
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.storeapi.model.UserProfile r4 = Xa.c.c()
            if (r4 == 0) goto L6f
            java.lang.String r4 = r4.getName()
            goto L70
        L6f:
            r4 = r3
        L70:
            r2.setPersonName(r4)
            com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.storeapi.model.UserProfile r4 = Xa.c.c()
            if (r4 == 0) goto L81
            java.lang.String r4 = r4.getSocialProfileId()
            goto L82
        L81:
            r4 = r3
        L82:
            r2.setPersonCloudIdentifier(r4)
            com.apple.android.music.mediaapi.models.Reaction r4 = new com.apple.android.music.mediaapi.models.Reaction
            r4.<init>(r2)
            r2 = r4
        L8b:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.currentUsersReaction
            if (r4 == 0) goto L98
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L98
            r4.getName()
        L98:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.currentUsersReaction
            if (r4 == 0) goto L391
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r4.getAttributes()
            if (r5 == 0) goto La6
            java.lang.String r3 = r5.getName()
        La6:
            r5 = r3
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = new com.apple.android.music.mediaapi.models.internals.Attributes
            r189 = -1
            r190 = -131073(0xfffffffffffdffff, float:NaN)
            r191 = 16777215(0xffffff, float:2.3509886E-38)
            r192 = 0
            r3 = r2
            r2 = 0
            r6 = r3
            r3 = 0
            r7 = r4
            r4 = 0
            r8 = r6
            r6 = 0
            r9 = r7
            r7 = 0
            r10 = r8
            r8 = 0
            r11 = r9
            r9 = 0
            r12 = r10
            r10 = 0
            r13 = r11
            r11 = 0
            r14 = r12
            r12 = 0
            r15 = r13
            r13 = 0
            r16 = r14
            r14 = 0
            r17 = r15
            r15 = 0
            r18 = r16
            r16 = 0
            r19 = r17
            r17 = 0
            r20 = r18
            r18 = 0
            r21 = r19
            r19 = 0
            r22 = r20
            r20 = 0
            r23 = r21
            r21 = 0
            r24 = r22
            r22 = 0
            r25 = r23
            r23 = 0
            r26 = r24
            r24 = 0
            r27 = r25
            r25 = 0
            r28 = r26
            r26 = 0
            r29 = r27
            r27 = 0
            r30 = r28
            r28 = 0
            r31 = r29
            r29 = 0
            r32 = r30
            r30 = 0
            r33 = r31
            r31 = 0
            r34 = r32
            r32 = 0
            r35 = r33
            r33 = 0
            r36 = r34
            r34 = 0
            r37 = r35
            r35 = 0
            r38 = r36
            r36 = 0
            r39 = r37
            r37 = 0
            r40 = r38
            r38 = 0
            r41 = r39
            r39 = 0
            r42 = r40
            r40 = 0
            r43 = r41
            r41 = 0
            r44 = r42
            r42 = 0
            r45 = r43
            r43 = 0
            r46 = r44
            r44 = 0
            r47 = r45
            r45 = 0
            r48 = r46
            r46 = 0
            r49 = r47
            r47 = 0
            r50 = r48
            r48 = 0
            r51 = r49
            r49 = 0
            r52 = r50
            r50 = 0
            r53 = r51
            r51 = 0
            r54 = r52
            r52 = 0
            r55 = r53
            r53 = 0
            r56 = r54
            r54 = 0
            r57 = r55
            r55 = 0
            r58 = r56
            r56 = 0
            r59 = r57
            r57 = 0
            r60 = r58
            r58 = 0
            r61 = r59
            r59 = 0
            r62 = r60
            r60 = 0
            r63 = r61
            r61 = 0
            r64 = r62
            r62 = 0
            r65 = r63
            r63 = 0
            r66 = r64
            r64 = 0
            r67 = r65
            r65 = 0
            r68 = r66
            r66 = 0
            r69 = r67
            r67 = 0
            r70 = r68
            r68 = 0
            r71 = r69
            r69 = 0
            r72 = r70
            r70 = 0
            r73 = r71
            r71 = 0
            r74 = r72
            r72 = 0
            r75 = r73
            r73 = 0
            r76 = r74
            r74 = 0
            r77 = r75
            r75 = 0
            r78 = r76
            r76 = 0
            r79 = r77
            r77 = 0
            r80 = r78
            r78 = 0
            r81 = r79
            r79 = 0
            r82 = r80
            r80 = 0
            r83 = r81
            r81 = 0
            r84 = r82
            r82 = 0
            r85 = r83
            r83 = 0
            r86 = r84
            r84 = 0
            r87 = r85
            r85 = 0
            r88 = r86
            r86 = 0
            r89 = r87
            r87 = 0
            r90 = r88
            r88 = 0
            r91 = r89
            r89 = 0
            r92 = r90
            r90 = 0
            r93 = r91
            r91 = 0
            r94 = r92
            r92 = 0
            r95 = r93
            r93 = 0
            r96 = r94
            r94 = 0
            r97 = r95
            r95 = 0
            r98 = r96
            r96 = 0
            r99 = r97
            r97 = 0
            r100 = r98
            r98 = 0
            r101 = r99
            r99 = 0
            r102 = r100
            r100 = 0
            r103 = r101
            r101 = 0
            r104 = r102
            r102 = 0
            r105 = r103
            r103 = 0
            r106 = r104
            r104 = 0
            r107 = r105
            r105 = 0
            r108 = r106
            r106 = 0
            r109 = r107
            r107 = 0
            r110 = r108
            r108 = 0
            r111 = r109
            r109 = 0
            r112 = r110
            r110 = 0
            r113 = r111
            r111 = 0
            r114 = r112
            r112 = 0
            r115 = r113
            r113 = 0
            r116 = r114
            r114 = 0
            r117 = r115
            r115 = 0
            r118 = r116
            r116 = 0
            r119 = r117
            r117 = 0
            r120 = r118
            r118 = 0
            r121 = r119
            r119 = 0
            r122 = r120
            r120 = 0
            r123 = r121
            r121 = 0
            r124 = r122
            r122 = 0
            r125 = r123
            r123 = 0
            r126 = r124
            r124 = 0
            r127 = r125
            r125 = 0
            r128 = r126
            r126 = 0
            r129 = r127
            r127 = 0
            r130 = r128
            r128 = 0
            r131 = r129
            r129 = 0
            r132 = r130
            r130 = 0
            r133 = r131
            r131 = 0
            r134 = r132
            r132 = 0
            r135 = r133
            r133 = 0
            r136 = r134
            r134 = 0
            r137 = r135
            r135 = 0
            r138 = r136
            r136 = 0
            r139 = r137
            r137 = 0
            r140 = r138
            r138 = 0
            r141 = r139
            r139 = 0
            r142 = r140
            r140 = 0
            r143 = r141
            r141 = 0
            r144 = r142
            r142 = 0
            r145 = r143
            r143 = 0
            r146 = r144
            r144 = 0
            r147 = r145
            r145 = 0
            r148 = r146
            r146 = 0
            r149 = r148
            r148 = 0
            r150 = r149
            r149 = 0
            r151 = r150
            r150 = 0
            r152 = r151
            r151 = 0
            r153 = r152
            r152 = 0
            r154 = r153
            r153 = 0
            r155 = r154
            r154 = 0
            r156 = r155
            r155 = 0
            r157 = r156
            r156 = 0
            r158 = r157
            r157 = 0
            r159 = r158
            r158 = 0
            r160 = r159
            r159 = 0
            r161 = r160
            r160 = 0
            r162 = r161
            r161 = 0
            r163 = r162
            r162 = 0
            r164 = r163
            r163 = 0
            r165 = r164
            r164 = 0
            r166 = r165
            r165 = 0
            r167 = r166
            r166 = 0
            r168 = r167
            r167 = 0
            r169 = r168
            r168 = 0
            r170 = r169
            r169 = 0
            r171 = r170
            r170 = 0
            r172 = r171
            r171 = 0
            r173 = r172
            r172 = 0
            r174 = r173
            r173 = 0
            r175 = r174
            r174 = 0
            r176 = r175
            r175 = 0
            r177 = r176
            r176 = 0
            r178 = r177
            r177 = 0
            r179 = r178
            r178 = 0
            r180 = r179
            r179 = 0
            r181 = r180
            r180 = 0
            r182 = r181
            r181 = 0
            r183 = r182
            r182 = 0
            r184 = r183
            r183 = 0
            r185 = r184
            r184 = 0
            r186 = r185
            r185 = 0
            r187 = r186
            r186 = -9
            r188 = r187
            r187 = -1
            r193 = r188
            r188 = -1
            r0 = r147
            r194 = r193
            r147 = r196
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191, r192)
            r2 = r1
            r1 = r147
            r0.setAttributes(r2)
        L38e:
            r0 = r195
            goto L394
        L391:
            r194 = r2
            goto L38e
        L394:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.currentUsersReaction
            r0.latestReaction = r2
            r3 = r194
            r0.addToReactionMap(r1, r3)
            androidx.lifecycle.H<java.util.List<java.lang.String>> r2 = r0.mostRecentReactionsListLiveData
            r3 = 3
            java.util.List r1 = r0.getMostRecentReactions(r3, r1)
            r0.post(r2, r1)
            return
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getAllReactions() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r1.mediaEntityReactionsList
            if (r0 == 0) goto L9
            java.util.List r1 = p242la.C5335f0.d(r0)
            return r1
        L9:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.track
            if (r1 == 0) goto L2e
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r1.getMeta()
            if (r1 == 0) goto L2e
            java.util.Map r1 = r1.getAssociations()
            if (r1 == 0) goto L2e
            java.lang.String r0 = "reactions"
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Association r1 = (com.apple.android.music.mediaapi.models.internals.Association) r1
            if (r1 == 0) goto L2e
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L2e
            java.util.List r1 = p242la.C5335f0.d(r1)
            return r1
        L2e:
            r1 = 0
            return r1
    }

    public final androidx.lifecycle.H<java.lang.Integer> getCollabPageLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Integer> r0 = r0.collabPageLiveData
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getCurrentUsersReaction() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.currentUsersReaction
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> getCurrentUsersReactionLiveData() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.currentUsersReactionLiveData
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getLatestReaction() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.latestReaction
            return r0
    }

    public final java.util.List<java.lang.String> getMostRecentReactions(int r3, java.lang.String r4) {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r4 == 0) goto La
            r0.add(r4)
        La:
            java.util.List r2 = r2.getAllReactions()
            if (r2 == 0) goto L48
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = p042bi.v.G0(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L48
            java.lang.Object r3 = r2.next()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            r1 = 0
            if (r4 == 0) goto L34
            java.lang.String r4 = r4.getReaction()
            goto L35
        L34:
            r4 = r1
        L35:
            if (r4 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L41
            java.lang.String r1 = r3.getReaction()
        L41:
            kotlin.jvm.internal.l.d(r1)
            r0.add(r1)
            goto L1c
        L48:
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<java.lang.String>> getMostRecentReactionsListLiveData() {
            r0 = this;
            androidx.lifecycle.H<java.util.List<java.lang.String>> r0 = r0.mostRecentReactionsListLiveData
            return r0
    }

    public final long getPlaylistPersistentId() {
            r2 = this;
            long r0 = r2.playlistPersistentId
            return r0
    }

    public final java.util.List<java.lang.String> getReactionList() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.reactionList
            return r0
    }

    public final java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> getReactionToListMap() {
            r0 = this;
            java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.reactionToListMap
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> getShowEmojiBarLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = r0.showEmojiBarLiveData
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getTrack() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.track
            return r0
    }

    public final long getTrackPlaylistItemPid() {
            r2 = this;
            long r0 = r2.trackPlaylistItemPid
            return r0
    }

    public final boolean parseArguments(android.os.Bundle r6) {
            r5 = this;
            r5.resetCurrentData()
            r0 = 0
            if (r6 == 0) goto Le
            java.lang.String r2 = "medialibrary_pid"
            long r2 = r6.getLong(r2)
            goto Lf
        Le:
            r2 = r0
        Lf:
            r5.playlistPersistentId = r2
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto L17
            return r1
        L17:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.storeapi.model.UserProfile r0 = Xa.c.c()
            r2 = 0
            if (r0 == 0) goto L28
            java.lang.String r0 = r0.getSocialProfileId()
            goto L29
        L28:
            r0 = r2
        L29:
            r5.currentUserProfileId = r0
            if (r0 != 0) goto L31
            C3.C0993k.e()
            return r1
        L31:
            if (r6 == 0) goto L3a
            java.lang.String r0 = "mediaentity_item"
            java.io.Serializable r0 = r6.getSerializable(r0)
            goto L3b
        L3a:
            r0 = r2
        L3b:
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.MediaEntity
            if (r1 == 0) goto L42
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L43
        L42:
            r0 = r2
        L43:
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r0)
            if (r0 != 0) goto L5b
            if (r6 == 0) goto L54
            java.lang.String r1 = "medialibrary_playlist_item_pid"
            long r3 = r6.getLong(r1)
            goto L56
        L54:
            r3 = -1
        L56:
            r5.trackPlaylistItemPid = r3
            r5.queryReactionsForTrack()
        L5b:
            java.util.Objects.toString(r0)
            if (r0 == 0) goto Lb2
            boolean r6 = r0 instanceof com.apple.android.music.mediaapi.models.Song
            if (r6 != 0) goto L6d
            boolean r6 = r0 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r6 == 0) goto L69
            goto L6d
        L69:
            r0.getContentType()
            goto Lb2
        L6d:
            r5.track = r0
            com.apple.android.music.mediaapi.models.internals.Meta r6 = r0.getMeta()
            java.lang.String r1 = "reactions"
            if (r6 == 0) goto L84
            java.util.Map r6 = r6.getAssociations()
            if (r6 == 0) goto L84
            java.lang.Object r6 = r6.get(r1)
            com.apple.android.music.mediaapi.models.internals.Association r6 = (com.apple.android.music.mediaapi.models.internals.Association) r6
            goto L85
        L84:
            r6 = r2
        L85:
            if (r6 != 0) goto L91
            long r0 = r0.playlistItemPersistentId()
            r5.trackPlaylistItemPid = r0
            r5.queryReactionsForTrack()
            goto Lb2
        L91:
            long r3 = r0.playlistItemPersistentId()
            r5.trackPlaylistItemPid = r3
            com.apple.android.music.mediaapi.models.internals.Meta r6 = r0.getMeta()
            if (r6 == 0) goto Laf
            java.util.Map r6 = r6.getAssociations()
            if (r6 == 0) goto Laf
            java.lang.Object r6 = r6.get(r1)
            com.apple.android.music.mediaapi.models.internals.Association r6 = (com.apple.android.music.mediaapi.models.internals.Association) r6
            if (r6 == 0) goto Laf
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r6.getEntities()
        Laf:
            r5.populateReactionToCollaborators(r2)
        Lb2:
            r5 = 1
            return r5
    }

    public final void setCurrentUsersReaction(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.currentUsersReaction = r1
            return
    }

    public final void setLatestReaction(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.latestReaction = r1
            return
    }

    public final void setPlaylistPersistentId(long r1) {
            r0 = this;
            r0.playlistPersistentId = r1
            return
    }

    public final void setReactionList(java.util.List<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.reactionList = r2
            return
    }

    public final void setReactionToListMap(java.util.Map<java.lang.String, java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.reactionToListMap = r2
            return
    }

    public final void setTrack(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.track = r1
            return
    }

    public final void setTrackPlaylistItemPid(long r1) {
            r0 = this;
            r0.trackPlaylistItemPid = r1
            return
    }

    public final com.apple.android.music.common.views.EmojiKeyboard showEmojiKeyboard(androidx.fragment.app.G r2) {
            r1 = this;
            java.lang.String r1 = "fm"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.android.music.common.views.EmojiKeyboard r1 = new com.apple.android.music.common.views.EmojiKeyboard
            r1.<init>()
            java.lang.String r0 = "emojiKeyboard"
            r1.show(r2, r0)
            return r1
    }

    public final void updateReaction(java.lang.String r5) {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L2d
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L2d
            java.lang.String r0 = r4.currentUserProfileId
            if (r0 != 0) goto L17
            C3.C0993k.e()
            return
        L17:
            r4.updateReactionLocally(r5)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.common.actionsheet.ReactionsViewModel$d r1 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$d
            r1.<init>(r4)
            com.apple.android.music.common.actionsheet.ReactionsViewModel$e r2 = new com.apple.android.music.common.actionsheet.ReactionsViewModel$e
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
        L2d:
            return
    }
}

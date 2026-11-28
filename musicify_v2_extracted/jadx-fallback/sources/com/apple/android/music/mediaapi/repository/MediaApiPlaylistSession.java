package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0014\n\u0002\u0010#\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b*\u0010\u001fJ\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010-J\u0011\u0010\u0003\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b\u0003\u00100J\u000f\u00101\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00102J!\u00106\u001a\u0002052\u0006\u0010#\u001a\u00020\"2\b\u00104\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020+H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020+H\u0016¢\u0006\u0004\b;\u0010-J\u001f\u0010>\u001a\u0002052\u0006\u0010<\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u001aH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u0002052\u0006\u0010@\u001a\u00020\u001aH\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010D\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0013H\u0016¢\u0006\u0004\bG\u00102J\u000f\u0010H\u001a\u00020\u001aH\u0016¢\u0006\u0004\bH\u0010\u001fJ\u0015\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00060IH\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\b\u0014\u0010OJ!\u0010\u0016\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\b\u0016\u0010OJ'\u0010Q\u001a\u00020\u00132\f\u0010P\u001a\b\u0012\u0004\u0012\u00020L0I2\b\u0010N\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bQ\u0010RJ!\u0010Q\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bQ\u0010UJ'\u0010V\u001a\u00020\u00132\f\u0010P\u001a\b\u0012\u0004\u0012\u00020L0I2\b\u0010T\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bV\u0010RJ!\u0010V\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bV\u0010UJ\u001f\u0010X\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bZ\u0010YJ\u0015\u0010\\\u001a\u00020+2\u0006\u0010[\u001a\u00020$¢\u0006\u0004\b\\\u0010]J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\b\u0014\u0010bJ\u0015\u0010d\u001a\b\u0012\u0004\u0012\u00020D0cH\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010fH\u0017¢\u0006\u0004\bg\u0010hJ\u0019\u0010i\u001a\u0004\u0018\u00010L2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\bi\u0010jJ'\u0010Q\u001a\u00020\u00132\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010k2\u0006\u0010m\u001a\u00020\rH\u0002¢\u0006\u0004\bQ\u0010nJ'\u0010V\u001a\u00020\u00132\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010k2\u0006\u0010m\u001a\u00020\rH\u0002¢\u0006\u0004\bV\u0010nJ\u0017\u0010o\u001a\u00020\u00132\u0006\u0010[\u001a\u00020$H\u0002¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00132\u0006\u0010[\u001a\u00020$H\u0002¢\u0006\u0004\bq\u0010pJ\u000f\u0010r\u001a\u00020\u0013H\u0002¢\u0006\u0004\br\u00102R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010x\u001a\u0004\by\u0010zR\u0018\u0010{\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001c\u0010~\u001a\n }*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020$0\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "LJ6/f;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "sessionType", "LNj/G;", "scope", "", "playlistPid", "Lcom/apple/android/medialibrary/results/l;", "svQueryResults", "parentPid", "<init>", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "mediaEntitySource", "Landroid/os/Bundle;", "mediaEntityBundle", "mediaEntitySourceBundle", "", "addEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;)V", "removeEntity", "Lcom/apple/android/medialibrary/results/c;", "savePlaylist", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "index", "getMediaEntityAtIndex", "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "sessionID", "()I", "playlistPersistentID", "()J", "LJ6/f$a;", "propertyType", "", "getPlaylistProperty", "(LJ6/f$a;)Ljava/lang/String;", "LJ6/e;", "sessionRegistry", "()LJ6/e;", "numOfItems", "", "wasChanged", "()Z", "isSaved", "LJ6/f$b;", "()LJ6/f$b;", "saveActiveSession", "()V", "discardActiveSession", "propertyValue", "Lcom/apple/android/medialibrary/results/SVMediaError;", "setPlaylistProperty", "(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;", "visible", "makePlaylistVisible", "(Z)V", "isPlaylistVisible", "itemIdx", "destinyIdx", "moveItemToIdx", "(II)Lcom/apple/android/medialibrary/results/SVMediaError;", "idx", "removeItemAtIdx", "(I)Lcom/apple/android/medialibrary/results/SVMediaError;", "Landroidx/lifecycle/H;", "Lcom/apple/android/medialibrary/playlist/events/f;", "sessionLiveData", "()Landroidx/lifecycle/H;", "release", "getItemsSizeFromCurrentSession", "", "getPlaylistItemsIdsToSave", "()Ljava/util/List;", "Lcom/apple/android/music/model/CollectionItemView;", "collectionItemView", "sourceCollectionItemView", "(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V", "collectionItemViewList", "addEntities", "(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V", "entitySvQueryResults", "sourceCollection", "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V", "removeEntities", "containerMediaEntity", "addCollectionEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/medialibrary/results/l;)V", "removeCollectionEntity", "id", "isCollectionFullySelected", "(Ljava/lang/String;)Z", "LM6/d;", "itemInfo", "Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;", "lookupItem", "(LM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V", "Lzh/i;", "sessionObservable", "()Lzh/i;", "Lzh/m;", "save", "()Lzh/m;", "getItemAtIndex", "(I)Lcom/apple/android/music/model/CollectionItemView;", "", "mediaEntityArray", "sourceItem", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "addCollectionFullySelected", "(Ljava/lang/String;)V", "removeCollectionFullySelected", "throwDeprecatedException", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "getSessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "setSessionType", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;)V", "Lcom/apple/android/medialibrary/results/l;", "getSvQueryResults", "()Lcom/apple/android/medialibrary/results/l;", "svPlaylistSession", "LJ6/f;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "", "collectionsFullySelected", "Ljava/util/Set;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiPlaylistSession implements J6.f {
    private final java.lang.String TAG;
    private final java.util.Set<java.lang.String> collectionsFullySelected;
    private com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType sessionType;
    private J6.f svPlaylistSession;
    private final com.apple.android.medialibrary.results.l svQueryResults;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType[] r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.NEW     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.EXISTING     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession$savePlaylist$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession", f = "MediaApiPlaylistSession.kt", l = {73}, m = "savePlaylist")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession this$0;

        public AnonymousClass1(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession r2 = r1.this$0
                java.lang.Object r1 = r2.savePlaylist(r1)
                return r1
        }
    }

    public MediaApiPlaylistSession(com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType r10, Nj.G r11, long r12, com.apple.android.medialibrary.results.l r14, long r15) {
            r9 = this;
            java.lang.String r0 = "sessionType"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r11, r0)
            r9.<init>()
            r9.sessionType = r10
            r9.svQueryResults = r14
            java.lang.String r10 = "MediaApiPlaylistSession"
            r9.TAG = r10
            java.util.LinkedHashSet r10 = new java.util.LinkedHashSet
            r10.<init>()
            r9.collectionsFullySelected = r10
            com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()
            if (r10 == 0) goto L11b
            com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType r11 = r9.sessionType
            int[] r0 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession.WhenMappings.$EnumSwitchMapping$0
            int r11 = r11.ordinal()
            r11 = r0[r11]
            r0 = 1
            java.lang.String r1 = "idGenerator"
            java.lang.String r2 = "operationManager"
            java.lang.String r4 = "library"
            if (r11 == r0) goto L82
            r0 = 2
            if (r11 != r0) goto L7c
            r5 = r10
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            boolean r10 = r5.isReady()
            r11 = 0
            if (r10 == 0) goto L78
            java.util.HashMap<java.lang.Integer, J6.f> r10 = r5.f37780i
            int r0 = r10.size()
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r6 = r5.f37778g     // Catch: A6.b -> L73
            E6.a r7 = r5.f37775d     // Catch: A6.b -> L73
            E5.b r8 = r5.f37776e     // Catch: A6.b -> L73
            kotlin.jvm.internal.l.g(r6, r4)     // Catch: A6.b -> L73
            java.lang.String r4 = "collectionQueryResults"
            kotlin.jvm.internal.l.g(r14, r4)     // Catch: A6.b -> L73
            kotlin.jvm.internal.l.g(r7, r2)     // Catch: A6.b -> L73
            kotlin.jvm.internal.l.g(r8, r1)     // Catch: A6.b -> L73
            J6.q r1 = new J6.q     // Catch: A6.b -> L73
            r3 = r14
            r4 = r0
            r2 = r6
            r6 = r7
            r7 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch: A6.b -> L73
            java.lang.Integer r11 = java.lang.Integer.valueOf(r4)     // Catch: A6.b -> L6f
            r10.put(r11, r1)     // Catch: A6.b -> L6f
            r11 = r1
            goto L78
        L6f:
            r0 = move-exception
            r10 = r0
            r11 = r1
            goto L75
        L73:
            r0 = move-exception
            r10 = r0
        L75:
            r10.getMessage()
        L78:
            r9.svPlaylistSession = r11
            goto L11b
        L7c:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L82:
            com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10
            boolean r11 = r10.isReady()
            if (r11 == 0) goto L105
            java.util.HashMap<java.lang.Integer, J6.f> r11 = r10.f37780i
            int r0 = r11.size()
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r10.f37778g
            kotlin.jvm.internal.l.g(r3, r4)
            E6.a r4 = r10.f37775d
            kotlin.jvm.internal.l.g(r4, r2)
            E5.b r2 = r10.f37776e
            kotlin.jvm.internal.l.g(r2, r1)
            J6.q r1 = new J6.q
            r1.<init>()
            J6.e r5 = new J6.e
            r5.<init>()
            r1.f9225f = r5
            java.util.concurrent.ExecutorService r5 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r6 = "newSingleThreadExecutor(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            r1.f9228i = r5
            java.util.concurrent.ExecutorService r5 = java.util.concurrent.Executors.newSingleThreadExecutor()
            kotlin.jvm.internal.l.f(r5, r6)
            r1.f9229j = r5
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            r5.<init>()
            r1.f9230k = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r1.l = r5
            J6.d r5 = new J6.d
            r6 = 0
            r5.<init>(r6)
            r1.f9231m = r5
            r1.f9220a = r0
            r1.f9222c = r10
            r1.f9223d = r4
            r1.f9224e = r2
            J6.e r10 = new J6.e
            r10.<init>()
            r1.f9225f = r10
            Xh.b r10 = new Xh.b
            r10.<init>()
            r1.f9227h = r10
            r4 = r15
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r10 = com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistCreateSession.create(r3, r4, r6)
            r1.f9226g = r10
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r10 = r10.get()
            r10.init()
            J6.q.f9219o = r6
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            r11.put(r10, r1)
            r9.svPlaylistSession = r1
            return
        L105:
            A6.b r9 = new A6.b
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "createPlaylistSession error, state = "
            r11.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r10 = r10.f37779h
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r9.<init>(r10)
            throw r9
        L11b:
            return
    }

    public /* synthetic */ MediaApiPlaylistSession(com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType r3, Nj.G r4, long r5, com.apple.android.medialibrary.results.l r7, long r8, int r10, kotlin.jvm.internal.C5263g r11) {
            r2 = this;
            r11 = r10 & 4
            r0 = 0
            if (r11 == 0) goto L7
            r5 = r0
        L7:
            r11 = r10 & 8
            if (r11 == 0) goto Lc
            r7 = 0
        Lc:
            r10 = r10 & 16
            if (r10 == 0) goto L11
            r8 = r0
        L11:
            r2.<init>(r3, r4, r5, r7, r8)
            return
    }

    private final void addCollectionFullySelected(java.lang.String r1) {
            r0 = this;
            java.util.Set<java.lang.String> r0 = r0.collectionsFullySelected
            r0.add(r1)
            return
    }

    private final void addEntities(com.apple.android.music.mediaapi.models.MediaEntity[] r6, com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            if (r6 == 0) goto L1a
            int r2 = r6.length
            r3 = 0
        La:
            if (r3 >= r2) goto L1a
            r4 = r6[r3]
            com.apple.android.music.model.CollectionItemView r4 = r4.toCollectionItemView(r1)
            if (r4 == 0) goto L17
            r0.add(r4)
        L17:
            int r3 = r3 + 1
            goto La
        L1a:
            r6 = 1
            com.apple.android.music.model.CollectionItemView r6 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r7, r1, r6, r1)
            r5.addEntities(r0, r6)
            return
    }

    public static /* synthetic */ void addEntity$default(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.MediaEntity r3, android.os.Bundle r4, android.os.Bundle r5, int r6, java.lang.Object r7) {
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            r1.addEntity(r2, r3, r4, r5)
            return
    }

    private final void removeCollectionFullySelected(java.lang.String r1) {
            r0 = this;
            java.util.Set<java.lang.String> r0 = r0.collectionsFullySelected
            r0.remove(r1)
            return
    }

    private final void removeEntities(com.apple.android.music.mediaapi.models.MediaEntity[] r6, com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            if (r6 == 0) goto L1a
            int r2 = r6.length
            r3 = 0
        La:
            if (r3 >= r2) goto L1a
            r4 = r6[r3]
            com.apple.android.music.model.CollectionItemView r4 = r4.toCollectionItemView(r1)
            if (r4 == 0) goto L17
            r0.add(r4)
        L17:
            int r3 = r3 + 1
            goto La
        L1a:
            r6 = 1
            com.apple.android.music.model.CollectionItemView r6 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r7, r1, r6, r1)
            r5.removeEntities(r0, r6)
            return
    }

    public static /* synthetic */ void removeEntity$default(com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.MediaEntity r3, android.os.Bundle r4, android.os.Bundle r5, int r6, java.lang.Object r7) {
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            r1.removeEntity(r2, r3, r4, r5)
            return
    }

    private final void throwDeprecatedException() {
            r1 = this;
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Deprecated"
            r1.<init>(r0)
            throw r1
    }

    public final void addCollectionEntity(com.apple.android.music.mediaapi.models.MediaEntity r3, com.apple.android.medialibrary.results.l r4) {
            r2 = this;
            java.lang.String r0 = "containerMediaEntity"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r3.getId()
            kotlin.jvm.internal.l.d(r0)
            r2.addCollectionFullySelected(r0)
            r0 = 0
            if (r4 == 0) goto L24
            int r1 = r4.getItemCount()
            if (r1 <= 0) goto L24
            J6.f r2 = r2.svPlaylistSession
            if (r2 == 0) goto L23
            com.apple.android.music.model.CollectionItemView r3 = r3.toCollectionItemView(r0)
            r2.addEntities(r4, r3)
        L23:
            return
        L24:
            java.util.Map r4 = r3.getRelationships()
            if (r4 == 0) goto L33
            java.lang.String r1 = "tracks"
            java.lang.Object r4 = r4.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            goto L34
        L33:
            r4 = r0
        L34:
            if (r4 == 0) goto L3e
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r4.getEntities()
            if (r1 == 0) goto L3e
            int r1 = r1.length
            goto L3f
        L3e:
            r1 = 0
        L3f:
            if (r1 <= 0) goto L4a
            if (r4 == 0) goto L47
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r4.getEntities()
        L47:
            r2.addEntities(r0, r3)
        L4a:
            return
    }

    @Override // J6.f
    public void addEntities(com.apple.android.medialibrary.results.l r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "entitySvQueryResults"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto Lc
            r1.addEntities(r2, r3)
        Lc:
            return
    }

    @Override // J6.f
    public void addEntities(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "collectionItemViewList"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto Lc
            r1.addEntities(r2, r3)
        Lc:
            return
    }

    @Override // J6.f
    public void addEntity(M6.d r2, com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr r3) {
            r1 = this;
            java.lang.String r0 = "itemInfo"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "lookupItem"
            kotlin.jvm.internal.l.g(r3, r0)
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto L11
            r1.addEntity(r2, r3)
        L11:
            return
    }

    public final void addEntity(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.MediaEntity r3, android.os.Bundle r4, android.os.Bundle r5) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.model.CollectionItemView r2 = r2.toCollectionItemView(r4)
            if (r2 == 0) goto L1a
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto L1a
            if (r3 == 0) goto L16
            com.apple.android.music.model.CollectionItemView r3 = r3.toCollectionItemView(r5)
            goto L17
        L16:
            r3 = 0
        L17:
            r1.addEntity(r2, r3)
        L1a:
            return
    }

    @Override // J6.f
    public void addEntity(com.apple.android.music.model.CollectionItemView r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "collectionItemView"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto Lc
            r1.addEntity(r2, r3)
        Lc:
            return
    }

    @Override // J6.f
    public void discardActiveSession() {
            r1 = this;
            java.util.Set<java.lang.String> r0 = r1.collectionsFullySelected
            r0.clear()
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto Lc
            r1.discardActiveSession()
        Lc:
            return
    }

    @Override // J6.f
    @p020ai.InterfaceC2824d
    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Deprecated Use getMediaEntityAtIndex"
            r0.<init>(r1)
            throw r0
    }

    @Override // J6.f
    public int getItemsSizeFromCurrentSession() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            int r0 = r0.getItemsSizeFromCurrentSession()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getMediaEntityAtIndex(int r1) {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            goto La
        L9:
            r0 = 0
        La:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = C9.C1012e.i(r0)
            return r0
    }

    @Override // J6.f
    public java.util.List<java.lang.Long> getPlaylistItemsIdsToSave() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto Lc
            java.util.List r0 = r0.getPlaylistItemsIdsToSave()
            if (r0 != 0) goto Lb
            goto Lc
        Lb:
            return r0
        Lc:
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // J6.f
    public java.lang.String getPlaylistProperty(J6.f.a r2) {
            r1 = this;
            java.lang.String r0 = "propertyType"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto L11
            java.lang.String r1 = r1.getPlaylistProperty(r2)
            if (r1 != 0) goto L10
            goto L11
        L10:
            return r1
        L11:
            java.lang.String r1 = ""
            return r1
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType getSessionType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType r0 = r0.sessionType
            return r0
    }

    public final com.apple.android.medialibrary.results.l getSvQueryResults() {
            r0 = this;
            com.apple.android.medialibrary.results.l r0 = r0.svQueryResults
            return r0
    }

    public final boolean isCollectionFullySelected(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<java.lang.String> r1 = r1.collectionsFullySelected
            boolean r1 = r1.contains(r2)
            return r1
    }

    @Override // J6.f
    public boolean isPlaylistVisible() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            boolean r0 = r0.isPlaylistVisible()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // J6.f
    public boolean isSaved() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            boolean r0 = r0.isSaved()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // J6.f
    public void makePlaylistVisible(boolean r1) {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L7
            r0.makePlaylistVisible(r1)
        L7:
            return
    }

    @Override // J6.f
    public com.apple.android.medialibrary.results.SVMediaError moveItemToIdx(int r1, int r2) {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto Lc
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.moveItemToIdx(r1, r2)
            if (r0 != 0) goto Lb
            goto Lc
        Lb:
            return r0
        Lc:
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            return r0
    }

    @Override // J6.f
    public int numOfItems() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            int r0 = r0.numOfItems()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // J6.f
    public long playlistPersistentID() {
            r2 = this;
            J6.f r2 = r2.svPlaylistSession
            if (r2 == 0) goto L9
            long r0 = r2.playlistPersistentID()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // J6.f
    public void release() {
            r1 = this;
            java.util.Set<java.lang.String> r0 = r1.collectionsFullySelected
            r0.clear()
            J6.f r0 = r1.svPlaylistSession
            if (r0 == 0) goto Lc
            r0.release()
        Lc:
            r0 = 0
            r1.svPlaylistSession = r0
            return
    }

    public final void removeCollectionEntity(com.apple.android.music.mediaapi.models.MediaEntity r3, com.apple.android.medialibrary.results.l r4) {
            r2 = this;
            java.lang.String r0 = "containerMediaEntity"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r3.getId()
            kotlin.jvm.internal.l.d(r0)
            r2.removeCollectionFullySelected(r0)
            r0 = 0
            if (r4 == 0) goto L24
            int r1 = r4.getItemCount()
            if (r1 <= 0) goto L24
            J6.f r2 = r2.svPlaylistSession
            if (r2 == 0) goto L23
            com.apple.android.music.model.CollectionItemView r3 = r3.toCollectionItemView(r0)
            r2.removeEntities(r4, r3)
        L23:
            return
        L24:
            java.util.Map r4 = r3.getRelationships()
            if (r4 == 0) goto L33
            java.lang.String r1 = "tracks"
            java.lang.Object r4 = r4.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            goto L34
        L33:
            r4 = r0
        L34:
            if (r4 == 0) goto L3e
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r4.getEntities()
            if (r1 == 0) goto L3e
            int r1 = r1.length
            goto L3f
        L3e:
            r1 = 0
        L3f:
            if (r1 <= 0) goto L4a
            if (r4 == 0) goto L47
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r4.getEntities()
        L47:
            r2.removeEntities(r0, r3)
        L4a:
            return
    }

    @Override // J6.f
    public void removeEntities(com.apple.android.medialibrary.results.l r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "entitySvQueryResults"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto Lc
            r1.removeEntities(r2, r3)
        Lc:
            return
    }

    @Override // J6.f
    public void removeEntities(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "collectionItemViewList"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto Lc
            r1.removeEntities(r2, r3)
        Lc:
            return
    }

    public final void removeEntity(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.MediaEntity r3, android.os.Bundle r4, android.os.Bundle r5) {
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.model.CollectionItemView r2 = r2.toCollectionItemView(r4)
            if (r2 == 0) goto L1a
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto L1a
            if (r3 == 0) goto L16
            com.apple.android.music.model.CollectionItemView r3 = r3.toCollectionItemView(r5)
            goto L17
        L16:
            r3 = 0
        L17:
            r1.removeEntity(r2, r3)
        L1a:
            return
    }

    @Override // J6.f
    public void removeEntity(com.apple.android.music.model.CollectionItemView r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            java.lang.String r0 = "collectionItemView"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto Lc
            r1.removeEntity(r2, r3)
        Lc:
            return
    }

    @Override // J6.f
    public com.apple.android.medialibrary.results.SVMediaError removeItemAtIdx(int r1) {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto Lc
            com.apple.android.medialibrary.results.SVMediaError r0 = r0.removeItemAtIdx(r1)
            if (r0 != 0) goto Lb
            goto Lc
        Lb:
            return r0
        Lc:
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            return r0
    }

    @Override // J6.f
    @p020ai.InterfaceC2824d
    public p522zh.m<com.apple.android.medialibrary.results.c> save() {
            r1 = this;
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Deprecated Use savePlaylist"
            r1.<init>(r0)
            throw r1
    }

    @Override // J6.f
    public void saveActiveSession() {
            r1 = this;
            java.util.Set<java.lang.String> r0 = r1.collectionsFullySelected
            r0.clear()
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto Lc
            r1.saveActiveSession()
        Lc:
            return
    }

    public final java.lang.Object savePlaylist(kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession$savePlaylist$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession$savePlaylist$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession$savePlaylist$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.internal.F r5 = (kotlin.jvm.internal.F) r5
            java.lang.Object r0 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession r0 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession) r0
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L2f
            goto L5c
        L2f:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r0
            r0 = r4
            goto L65
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.jvm.internal.F r6 = J3.C1367y.a(r6)
            J6.f r2 = r5.svPlaylistSession
            if (r2 == 0) goto L7c
            zh.m r2 = r2.save()
            if (r2 == 0) goto L7c
            r0.L$0 = r5     // Catch: java.lang.Exception -> L64
            r0.L$1 = r6     // Catch: java.lang.Exception -> L64
            r0.label = r3     // Catch: java.lang.Exception -> L64
            java.lang.Object r0 = p515z9.j.b(r2, r0)     // Catch: java.lang.Exception -> L64
            if (r0 != r1) goto L58
            return r1
        L58:
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L5c:
            com.apple.android.medialibrary.results.c r6 = (com.apple.android.medialibrary.results.c) r6     // Catch: java.lang.Exception -> L2f
            r5.f62969a = r6     // Catch: java.lang.Exception -> L2f
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L2f
            r6 = r5
            goto L7c
        L64:
            r0 = move-exception
        L65:
            java.lang.String r5 = r5.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " Throwing exception while saving playlist "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            int r5 = android.util.Log.d(r5, r0)
            Nj.K.c(r5)
        L7c:
            T r5 = r6.f62969a
            return r5
    }

    @Override // J6.f
    public int sessionID() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            int r0 = r0.sessionID()
            return r0
        L9:
            r0 = -1
            return r0
    }

    @Override // J6.f
    public androidx.lifecycle.H<com.apple.android.medialibrary.playlist.events.f> sessionLiveData() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            androidx.lifecycle.H r0 = r0.sessionLiveData()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public p522zh.i<com.apple.android.medialibrary.playlist.events.f> sessionObservable() {
            r1 = this;
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Deprecated Use Session Live Data"
            r1.<init>(r0)
            throw r1
    }

    @Override // J6.f
    public J6.e sessionRegistry() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            J6.e r0 = r0.sessionRegistry()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // J6.f
    public J6.f.b sessionType() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            J6.f$b r0 = r0.sessionType()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // J6.f
    public com.apple.android.medialibrary.results.SVMediaError setPlaylistProperty(J6.f.a r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "propertyType"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.f r1 = r1.svPlaylistSession
            if (r1 == 0) goto L11
            com.apple.android.medialibrary.results.SVMediaError r1 = r1.setPlaylistProperty(r2, r3)
            if (r1 != 0) goto L10
            goto L11
        L10:
            return r1
        L11:
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r1.<init>(r2)
            return r1
    }

    public final void setSessionType(com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.sessionType = r2
            return
    }

    @Override // J6.f
    public boolean wasChanged() {
            r0 = this;
            J6.f r0 = r0.svPlaylistSession
            if (r0 == 0) goto L9
            boolean r0 = r0.wasChanged()
            return r0
        L9:
            r0 = 0
            return r0
    }
}

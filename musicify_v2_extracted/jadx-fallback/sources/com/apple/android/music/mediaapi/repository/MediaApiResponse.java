package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\\\b\u0007\u0018\u0000 ©\u00012\u00020\u0001:\u0004ª\u0001©\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BÇ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u0002\u0010!J\r\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0019¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\u0019¢\u0006\u0004\b%\u0010#J<\u0010,\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\"\u0010+\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(H\u0086@¢\u0006\u0004\b,\u0010-J@\u0010.\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&2&\b\u0002\u0010+\u001a \b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010(H\u0086@¢\u0006\u0004\b.\u0010-J\u0018\u0010/\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&H\u0086@¢\u0006\u0004\b/\u00100J<\u0010/\u001a\u0002012\u0006\u0010'\u001a\u00020&2\"\u0010+\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(H\u0086@¢\u0006\u0004\b/\u0010-J\u001b\u00104\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020*¢\u0006\u0004\b=\u0010\u0003J\u0018\u0010>\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\b>\u00100J\u0019\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010?\u001a\u00020\rH\u0002¢\u0006\u0004\bA\u0010BJ\u001a\u0010C\u001a\u0004\u0018\u00010@2\u0006\u0010?\u001a\u00020\rH\u0082@¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020*2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020\u00192\b\u0010I\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010S\u001a\u00020*2\u0006\u0010L\u001a\u00020\u00002\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020OH\u0001¢\u0006\u0004\bQ\u0010RR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010Y\u001a\u0004\b^\u0010[\"\u0004\b_\u0010]R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010`\u0012\u0004\be\u0010\u0003\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR0\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010f\u0012\u0004\bk\u0010\u0003\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR*\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010l\u0012\u0004\bq\u0010\u0003\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR<\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010r\u0012\u0004\bw\u0010\u0003\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR0\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010x\u0012\u0004\b}\u0010\u0003\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R'\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b\u0017\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R&\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0018\u0010T\u001a\u0005\b\u0083\u0001\u0010V\"\u0005\b\u0084\u0001\u0010XR)\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001a\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R1\u0010\u008a\u0001\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u0012\u0005\b\u008f\u0001\u0010\u0003\u001a\u0005\b\u008c\u0001\u0010<\"\u0006\b\u008d\u0001\u0010\u008e\u0001R&\u0010\u0090\u0001\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001068\u0002X\u0083\u0004¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u0012\u0005\b\u0092\u0001\u0010\u0003R2\u0010\u0093\u0001\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u0012\u0005\b\u0099\u0001\u0010\u0003\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R-\u0010\u009a\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u009a\u0001\u0010l\u0012\u0005\b\u009d\u0001\u0010\u0003\u001a\u0005\b\u009b\u0001\u0010n\"\u0005\b\u009c\u0001\u0010pR)\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001c\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R0\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\u001e\u0010£\u0001\u0012\u0005\b¨\u0001\u0010\u0003\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001¨\u0006«\u0001"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<init>", "()V", "", "seen0", "queryCmdStatus", "", "sources", "mergeStrategy", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "data", "", "next", "", "", "idsToIndex", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "", "expiration", "httpStatusCode", "", "fromCache", "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "results", "Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;", "attributes", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/util/Set;Ljava/util/Set;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;Lfk/k0;)V", "isCommandCompleted", "()Z", "isExpired", "hasAdditionalPages", "LNj/G;", "scope", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "completionCallback", "loadNextPageAsync", "(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNextPage", "loadAll", "(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/r0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "page", "queryResultToMediaEntitiesByPageOffset", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroidx/lifecycle/MutableLiveData;", "LA9/a;", "getMediaApiResponseEventLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/medialibrary/results/l;", "getLibraryQueryResult", "()Lcom/apple/android/medialibrary/results/l;", "release", "loadNextPageInternal", "mediaEntity", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "libraryTracksRelationshipPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "catalogTracksRelationshipPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LA9/b;", "paginationState", "sendPaginationStateEvent", "(LA9/b;)V", "mediaPage", "hasMorePages", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Integer;", "getQueryCmdStatus", "()Ljava/lang/Integer;", "setQueryCmdStatus", "(Ljava/lang/Integer;)V", "Ljava/util/Set;", "getSources", "()Ljava/util/Set;", "setSources", "(Ljava/util/Set;)V", "getMergeStrategy", "setMergeStrategy", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setData", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getData$annotations", "Ljava/lang/String;", "getNext", "()Ljava/lang/String;", "setNext", "(Ljava/lang/String;)V", "getNext$annotations", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "getIdsToIndex$annotations", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "getErrors$annotations", "Ljava/lang/Long;", "getExpiration", "()Ljava/lang/Long;", "setExpiration", "(Ljava/lang/Long;)V", "getHttpStatusCode", "setHttpStatusCode", "Ljava/lang/Boolean;", "getFromCache", "()Ljava/lang/Boolean;", "setFromCache", "(Ljava/lang/Boolean;)V", "svQueryResults", "Lcom/apple/android/medialibrary/results/l;", "getSvQueryResults", "setSvQueryResults", "(Lcom/apple/android/medialibrary/results/l;)V", "getSvQueryResults$annotations", "mediaApiResponseEventLiveData", "Landroidx/lifecycle/MutableLiveData;", "getMediaApiResponseEventLiveData$annotations", "mediaPageNoRelationship", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "getMediaPageNoRelationship", "()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "setMediaPageNoRelationship", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V", "getMediaPageNoRelationship$annotations", "relationshipName", "getRelationshipName", "setRelationshipName", "getRelationshipName$annotations", "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;)V", "Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;", "getAttributes", "()Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;", "setAttributes", "(Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;)V", "getAttributes$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MediaApiResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.repository.MediaApiResponse.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.internals.RoomAttributes attributes;
    private com.apple.android.music.mediaapi.models.MediaEntity[] data;
    private com.apple.android.music.mediaapi.models.Error[] errors;
    private java.lang.Long expiration;
    private java.lang.Boolean fromCache;
    private java.lang.Integer httpStatusCode;
    private java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> idsToIndex;
    private final androidx.lifecycle.MutableLiveData<A9.a> mediaApiResponseEventLiveData;
    private com.apple.android.music.mediaapi.repository.MediaApiPage mediaPageNoRelationship;
    private java.util.Set<java.lang.Integer> mergeStrategy;
    private com.apple.android.music.mediaapi.models.internals.Meta meta;
    private java.lang.String next;
    private java.lang.Integer queryCmdStatus;
    private java.lang.String relationshipName;
    private com.apple.android.music.mediaapi.models.internals.ShareAssetResults results;
    private java.util.Set<java.lang.Integer> sources;
    private com.apple.android.medialibrary.results.l svQueryResults;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.repository.MediaApiResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer r0 = com.apple.android.music.mediaapi.repository.MediaApiResponse$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$catalogTracksRelationshipPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", f = "MediaApiResponse.kt", l = {413}, m = "catalogTracksRelationshipPage")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse this$0;

        public AnonymousClass1(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass1> r2) {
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
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiResponse.access$catalogTracksRelationshipPage(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", f = "MediaApiResponse.kt", l = {226, 232}, m = "loadAll")
    public static final class C38091 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse this$0;

        public C38091(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse.C38091> r2) {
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
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.loadAll(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2", f = "MediaApiResponse.kt", l = {229}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.internal.B $allPagesLoaded;
        final /* synthetic */ Pj.h<java.lang.Integer> $channel;
        final /* synthetic */ kotlin.jvm.internal.D $loadRequestNumber;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(kotlin.jvm.internal.D r1, Pj.h<java.lang.Integer> r2, kotlin.jvm.internal.B r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass2> r4) {
                r0 = this;
                r0.$loadRequestNumber = r1
                r0.$channel = r2
                r0.$allPagesLoaded = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2 r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2
                kotlin.jvm.internal.D r1 = r3.$loadRequestNumber
                Pj.h<java.lang.Integer> r2 = r3.$channel
                kotlin.jvm.internal.B r3 = r3.$allPagesLoaded
                r0.<init>(r1, r2, r3, r5)
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r3 = r4.booleanValue()
                r0.Z$0 = r3
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke(r1, r2)
                return r0
        }

        public final java.lang.Object invoke(boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2 r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                boolean r0 = r5.Z$0
                p020ai.r.b(r6)
                goto L36
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L17:
                p020ai.r.b(r6)
                boolean r6 = r5.Z$0
                kotlin.jvm.internal.D r1 = r5.$loadRequestNumber
                int r3 = r1.f62967a
                int r3 = r3 + r2
                r1.f62967a = r3
                Pj.h<java.lang.Integer> r1 = r5.$channel
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r3)
                r5.Z$0 = r6
                r5.label = r2
                java.lang.Object r1 = r1.I(r4, r5)
                if (r1 != r0) goto L35
                return r0
            L35:
                r0 = r6
            L36:
                kotlin.jvm.internal.B r5 = r5.$allPagesLoaded
                r5.f62965a = r0
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4", f = "MediaApiResponse.kt", l = {253, 260, 265}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $completionCallback;
        final /* synthetic */ Nj.G $scope;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1", f = "MediaApiResponse.kt", l = {256}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlin.jvm.internal.B $allPagesLoaded;
            final /* synthetic */ Pj.h<java.lang.Integer> $channel;
            final /* synthetic */ kotlin.jvm.internal.D $loadRequestNumber;
            /* synthetic */ boolean Z$0;
            int label;

            public AnonymousClass1(kotlin.jvm.internal.D r1, Pj.h<java.lang.Integer> r2, kotlin.jvm.internal.B r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass4.AnonymousClass1> r4) {
                    r0 = this;
                    r0.$loadRequestNumber = r1
                    r0.$channel = r2
                    r0.$allPagesLoaded = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1
                    kotlin.jvm.internal.D r1 = r3.$loadRequestNumber
                    Pj.h<java.lang.Integer> r2 = r3.$channel
                    kotlin.jvm.internal.B r3 = r3.$allPagesLoaded
                    r0.<init>(r1, r2, r3, r5)
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    boolean r3 = r4.booleanValue()
                    r0.Z$0 = r3
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r0 = r0.invoke(r1, r2)
                    return r0
            }

            public final java.lang.Object invoke(boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass4.AnonymousClass1) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.label
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    boolean r0 = r5.Z$0
                    p020ai.r.b(r6)
                    goto L36
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L17:
                    p020ai.r.b(r6)
                    boolean r6 = r5.Z$0
                    kotlin.jvm.internal.D r1 = r5.$loadRequestNumber
                    int r3 = r1.f62967a
                    int r3 = r3 + r2
                    r1.f62967a = r3
                    Pj.h<java.lang.Integer> r1 = r5.$channel
                    java.lang.Integer r4 = new java.lang.Integer
                    r4.<init>(r3)
                    r5.Z$0 = r6
                    r5.label = r2
                    java.lang.Object r1 = r1.I(r4, r5)
                    if (r1 != r0) goto L35
                    return r0
                L35:
                    r0 = r6
                L36:
                    kotlin.jvm.internal.B r5 = r5.$allPagesLoaded
                    r5.f62965a = r0
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        public AnonymousClass4(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, Nj.G r2, p308oi.p<? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass4> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$scope = r2
                r0.$completionCallback = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4 r3 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r2.this$0
                Nj.G r1 = r2.$scope
                oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r2.$completionCallback
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4 r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass4) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L3e
                if (r1 == r4) goto L2d
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                p020ai.r.b(r13)
                goto Lf7
            L15:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1d:
                java.lang.Object r1 = r12.L$2
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r1 = r12.L$1
                kotlin.jvm.internal.B r1 = (kotlin.jvm.internal.B) r1
                java.lang.Object r6 = r12.L$0
                kotlin.jvm.internal.D r6 = (kotlin.jvm.internal.D) r6
                p020ai.r.b(r13)
                goto L8b
            L2d:
                java.lang.Object r1 = r12.L$2
                Pj.h r1 = (Pj.h) r1
                java.lang.Object r6 = r12.L$1
                kotlin.jvm.internal.B r6 = (kotlin.jvm.internal.B) r6
                java.lang.Object r7 = r12.L$0
                kotlin.jvm.internal.D r7 = (kotlin.jvm.internal.D) r7
                p020ai.r.b(r13)
                r13 = r7
                goto L75
            L3e:
                p020ai.r.b(r13)
                kotlin.jvm.internal.D r13 = new kotlin.jvm.internal.D
                r13.<init>()
                kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
                r1.<init>()
            L4b:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = r12.this$0
                boolean r6 = r6.hasAdditionalPages()
                r7 = 0
                if (r6 == 0) goto Le0
                r6 = 7
                Pj.c r6 = Pj.k.a(r5, r6, r7)
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = r12.this$0
                Nj.G r9 = r12.$scope
                com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1 r10 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1
                r10.<init>(r13, r6, r1, r7)
                r12.L$0 = r13
                r12.L$1 = r1
                r12.L$2 = r6
                r12.label = r4
                java.lang.Object r7 = r8.loadNextPageAsync(r9, r10, r12)
                if (r7 != r0) goto L72
                goto Lf6
            L72:
                r11 = r6
                r6 = r1
                r1 = r11
            L75:
                r12.L$0 = r13
                r12.L$1 = r6
                java.lang.String r7 = "MediaApiResponse"
                r12.L$2 = r7
                r12.label = r3
                java.lang.Object r1 = r1.F(r12)
                if (r1 != r0) goto L87
                goto Lf6
            L87:
                r11 = r6
                r6 = r13
                r13 = r1
                r1 = r11
            L8b:
                java.util.Objects.toString(r13)
                com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = r12.this$0
                com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r13.getData()
                if (r13 == 0) goto Lb1
                r13 = r13[r5]
                if (r13 == 0) goto Lb1
                java.util.Map r13 = r13.getRelationships()
                if (r13 == 0) goto Lb1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = r12.this$0
                java.lang.String r7 = r7.getRelationshipName()
                java.lang.Object r13 = r13.get(r7)
                com.apple.android.music.mediaapi.models.internals.Relationship r13 = (com.apple.android.music.mediaapi.models.internals.Relationship) r13
                if (r13 == 0) goto Lb1
                r13.getNext()
            Lb1:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = r12.this$0
                com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r13.getData()
                if (r13 == 0) goto Ldd
                r13 = r13[r5]
                if (r13 == 0) goto Ldd
                java.util.Map r13 = r13.getRelationships()
                if (r13 == 0) goto Ldd
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = r12.this$0
                java.lang.String r7 = r7.getRelationshipName()
                java.lang.Object r13 = r13.get(r7)
                com.apple.android.music.mediaapi.models.internals.Relationship r13 = (com.apple.android.music.mediaapi.models.internals.Relationship) r13
                if (r13 == 0) goto Ldd
                com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r13.getEntities()
                if (r13 == 0) goto Ldd
                int r13 = r13.length
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r13)
            Ldd:
                r13 = r6
                goto L4b
            Le0:
                oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r13 = r12.$completionCallback
                boolean r1 = r1.f62965a
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r12.L$0 = r7
                r12.L$1 = r7
                r12.L$2 = r7
                r12.label = r2
                java.lang.Object r12 = r13.invoke(r1, r12)
                if (r12 != r0) goto Lf7
            Lf6:
                return r0
            Lf7:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", f = "MediaApiResponse.kt", l = {207, 208}, m = "loadNextPage")
    public static final class C38101 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse this$0;

        public C38101(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse.C38101> r2) {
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
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.loadNextPage(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2", f = "MediaApiResponse.kt", l = {197}, m = "invokeSuspend")
    public static final class C38112 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $completionCallback;
        final /* synthetic */ Nj.G $scope;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse this$0;

        public C38112(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, Nj.G r2, p308oi.p<? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse.C38112> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$scope = r2
                r0.$completionCallback = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2 r3 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r2.this$0
                Nj.G r1 = r2.$scope
                oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r2.$completionCallback
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2 r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse.C38112) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L27
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = r4.this$0
                Nj.G r1 = r4.$scope
                oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r4.$completionCallback
                r4.label = r2
                java.lang.Object r4 = r5.loadNextPage(r1, r3, r4)
                if (r4 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", f = "MediaApiResponse.kt", l = {289, 290, 310, 319, 325}, m = "loadNextPageInternal")
    public static final class C38121 extends p150gi.c {
        int I$0;
        int I$1;
        long J$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        java.lang.Object L$7;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse this$0;

        public C38121(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse.C38121> r2) {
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
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiResponse.access$loadNextPageInternal(r2, r0, r1)
                return r1
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaApiResponse$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaApiResponse.Companion = r0
            fk.N r0 = new fk.N
            fk.J r2 = fk.J.f58272a
            r0.<init>(r2)
            fk.N r3 = new fk.N
            r3.<init>(r2)
            fk.i0 r4 = new fk.i0
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r6 = com.apple.android.music.mediaapi.models.MediaEntity.class
            vi.d r6 = r5.b(r6)
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r7 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r7 = r7.serializer()
            r4.<init>(r6, r7)
            fk.L r6 = new fk.L
            fk.o0 r7 = fk.o0.f58340a
            fk.N r8 = new fk.N
            r8.<init>(r2)
            r6.<init>(r7, r8)
            fk.i0 r2 = new fk.i0
            java.lang.Class<com.apple.android.music.mediaapi.models.Error> r7 = com.apple.android.music.mediaapi.models.Error.class
            vi.d r5 = r5.b(r7)
            com.apple.android.music.mediaapi.models.Error$$serializer r7 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
            r2.<init>(r5, r7)
            r5 = 13
            bk.c[] r5 = new p044bk.c[r5]
            r7 = 0
            r5[r7] = r1
            r7 = 1
            r5[r7] = r0
            r0 = 2
            r5[r0] = r3
            r0 = 3
            r5[r0] = r1
            r0 = 4
            r5[r0] = r4
            r0 = 5
            r5[r0] = r1
            r0 = 6
            r5[r0] = r6
            r0 = 7
            r5[r0] = r2
            r0 = 8
            r5[r0] = r1
            r0 = 9
            r5[r0] = r1
            r0 = 10
            r5[r0] = r1
            r0 = 11
            r5[r0] = r1
            r0 = 12
            r5[r0] = r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse.$childSerializers = r5
            return
    }

    public MediaApiResponse() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "tracks"
            r1.relationshipName = r0
            return
    }

    public /* synthetic */ MediaApiResponse(int r3, java.lang.Integer r4, java.util.Set r5, java.util.Set r6, com.apple.android.music.mediaapi.models.internals.Meta r7, com.apple.android.music.mediaapi.models.MediaEntity[] r8, java.lang.String r9, java.util.Map r10, com.apple.android.music.mediaapi.models.Error[] r11, java.lang.Long r12, java.lang.Integer r13, java.lang.Boolean r14, com.apple.android.music.mediaapi.models.internals.ShareAssetResults r15, com.apple.android.music.mediaapi.models.internals.RoomAttributes r16, fk.k0 r17) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.queryCmdStatus = r1
            goto Ld
        Lb:
            r2.queryCmdStatus = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.sources = r1
            goto L16
        L14:
            r2.sources = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.mergeStrategy = r1
            goto L1f
        L1d:
            r2.mergeStrategy = r6
        L1f:
            r4 = r3 & 8
            if (r4 != 0) goto L26
            r2.meta = r1
            goto L28
        L26:
            r2.meta = r7
        L28:
            r4 = r3 & 16
            if (r4 != 0) goto L2f
            r2.data = r1
            goto L31
        L2f:
            r2.data = r8
        L31:
            r4 = r3 & 32
            if (r4 != 0) goto L38
            r2.next = r1
            goto L3a
        L38:
            r2.next = r9
        L3a:
            r4 = r3 & 64
            if (r4 != 0) goto L41
            r2.idsToIndex = r1
            goto L43
        L41:
            r2.idsToIndex = r10
        L43:
            r4 = r3 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L4a
            r2.errors = r1
            goto L4c
        L4a:
            r2.errors = r11
        L4c:
            r4 = r3 & 256(0x100, float:3.59E-43)
            if (r4 != 0) goto L53
            r2.expiration = r1
            goto L55
        L53:
            r2.expiration = r12
        L55:
            r4 = r3 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L5c
            r2.httpStatusCode = r1
            goto L5e
        L5c:
            r2.httpStatusCode = r13
        L5e:
            r4 = r3 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L65
            r2.fromCache = r1
            goto L67
        L65:
            r2.fromCache = r14
        L67:
            r2.svQueryResults = r1
            r2.mediaApiResponseEventLiveData = r1
            r2.mediaPageNoRelationship = r1
            java.lang.String r4 = "tracks"
            r2.relationshipName = r4
            r4 = r3 & 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L78
            r2.results = r1
            goto L7a
        L78:
            r2.results = r15
        L7a:
            r3 = r3 & 4096(0x1000, float:5.74E-42)
            if (r3 != 0) goto L81
            r2.attributes = r1
            return
        L81:
            r3 = r16
            r2.attributes = r3
            return
    }

    public static final /* synthetic */ java.lang.Object access$catalogTracksRelationshipPage(com.apple.android.music.mediaapi.repository.MediaApiResponse r0, com.apple.android.music.mediaapi.models.MediaEntity r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.catalogTracksRelationshipPage(r1, r2)
            return r0
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.MediaApiResponse.$childSerializers
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship access$libraryTracksRelationshipPage(com.apple.android.music.mediaapi.repository.MediaApiResponse r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = r0.libraryTracksRelationshipPage(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$loadNextPageInternal(com.apple.android.music.mediaapi.repository.MediaApiResponse r0, Nj.G r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.loadNextPageInternal(r1, r2)
            return r0
    }

    private final java.lang.Object catalogTracksRelationshipPage(com.apple.android.music.mediaapi.models.MediaEntity r20, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.Relationship> r21) {
            r19 = this;
            r0 = r19
            r1 = r21
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass1
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse$catalogTracksRelationshipPage$1 r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.apple.android.music.mediaapi.repository.MediaApiResponse$catalogTracksRelationshipPage$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$catalogTracksRelationshipPage$1
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L34
            if (r4 != r6) goto L2c
            p020ai.r.b(r1)
            goto L8d
        L2c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L34:
            p020ai.r.b(r1)
            java.util.Map r1 = r20.getRelationships()
            if (r1 == 0) goto L46
            java.lang.String r4 = r0.relationshipName
            java.lang.Object r1 = r1.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            goto L47
        L46:
            r1 = r5
        L47:
            if (r1 == 0) goto Lb9
            java.util.Set<java.lang.Integer> r0 = r0.sources
            if (r0 == 0) goto Lb9
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r6)
            boolean r0 = r0.contains(r4)
            if (r0 != r6) goto Lb9
            java.lang.String r0 = r1.getNext()
            if (r0 == 0) goto Lb9
            w9.a r1 = E.a.i()
            java.lang.String r4 = "extendedAssetUrls"
            java.lang.String r7 = "offers"
            java.lang.String[] r4 = new java.lang.String[]{r4, r7}
            java.util.List r4 = p042bi.o.t(r4)
            r7 = r4
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r10 = 0
            r11 = 0
            java.lang.String r8 = ","
            r9 = 0
            r12 = 62
            java.lang.String r4 = p042bi.v.j0(r7, r8, r9, r10, r11, r12)
            java.lang.String r7 = "extend"
            java.util.Map r4 = F9.d.a(r7, r4)
            r2.label = r6
            w9.Q r1 = (p455w9.Q) r1
            java.lang.Object r1 = r1.T(r2, r0, r4)
            if (r1 != r3) goto L8d
            return r3
        L8d:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = new com.apple.android.music.mediaapi.models.internals.Relationship
            if (r1 == 0) goto L97
            java.lang.String r0 = r1.next
            r8 = r0
            goto L98
        L97:
            r8 = r5
        L98:
            if (r1 == 0) goto L9e
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r1.data
            r12 = r0
            goto L9f
        L9e:
            r12 = r5
        L9f:
            if (r1 == 0) goto La4
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r1.data
            goto La5
        La4:
            r0 = r5
        La5:
            java.util.LinkedHashMap r13 = C9.G.h(r0, r5)
            r15 = 0
            r16 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r14 = 0
            r17 = 925(0x39d, float:1.296E-42)
            r18 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r6
        Lb9:
            return r5
    }

    public static /* synthetic */ void getAttributes$annotations() {
            return
    }

    @gk.v(names = {"data", "topTracks", "suggested"})
    public static /* synthetic */ void getData$annotations() {
            return
    }

    public static /* synthetic */ void getErrors$annotations() {
            return
    }

    public static /* synthetic */ void getIdsToIndex$annotations() {
            return
    }

    private static /* synthetic */ void getMediaApiResponseEventLiveData$annotations() {
            return
    }

    public static /* synthetic */ void getMediaPageNoRelationship$annotations() {
            return
    }

    public static /* synthetic */ void getMeta$annotations() {
            return
    }

    public static /* synthetic */ void getNext$annotations() {
            return
    }

    public static /* synthetic */ void getRelationshipName$annotations() {
            return
    }

    public static /* synthetic */ void getSvQueryResults$annotations() {
            return
    }

    private final boolean hasMorePages(com.apple.android.music.mediaapi.repository.MediaApiPage r3) {
            r2 = this;
            com.apple.android.medialibrary.results.l r0 = r2.svQueryResults
            r1 = 0
            if (r0 == 0) goto L24
            if (r3 == 0) goto Lc
            int r0 = r3.getOffset()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r3 == 0) goto L14
            int r3 = r3.getLimit()
            goto L16
        L14:
            r3 = 100
        L16:
            com.apple.android.medialibrary.results.l r2 = r2.svQueryResults
            if (r2 == 0) goto L1f
            int r2 = r2.getItemCount()
            goto L20
        L1f:
            r2 = r1
        L20:
            int r0 = r0 + r3
            if (r2 <= r0) goto L24
            r1 = 1
        L24:
            return r1
    }

    private final com.apple.android.music.mediaapi.models.internals.Relationship libraryTracksRelationshipPage(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.util.Map r5 = r5.getRelationships()
            r0 = 0
            if (r5 == 0) goto L10
            java.lang.String r1 = r4.relationshipName
            java.lang.Object r5 = r5.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            goto L11
        L10:
            r5 = r0
        L11:
            if (r5 == 0) goto L62
            java.util.Set<java.lang.Integer> r1 = r4.sources
            if (r1 == 0) goto L62
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r1 = r1.contains(r2)
            r2 = 1
            if (r1 != r2) goto L62
            com.apple.android.music.mediaapi.repository.MediaApiPage r5 = r5.getPage()
            com.apple.android.medialibrary.results.l r1 = r4.svQueryResults
            if (r1 == 0) goto L62
            if (r5 == 0) goto L62
            com.apple.android.music.mediaapi.repository.MediaApiPage r1 = new com.apple.android.music.mediaapi.repository.MediaApiPage
            int r2 = r5.getOffset()
            int r3 = r5.getLimit()
            int r3 = r3 + r2
            int r5 = r5.getLimit()
            r1.<init>(r3, r5)
            com.apple.android.medialibrary.results.l r5 = r4.svQueryResults
            kotlin.jvm.internal.l.d(r5)
            r2 = 0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.o(r5, r2, r1)
            if (r5 == 0) goto L62
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.data
            if (r5 == 0) goto L62
            r5 = r5[r2]
            if (r5 == 0) goto L62
            java.util.Map r5 = r5.getRelationships()
            if (r5 == 0) goto L62
            java.lang.String r4 = r4.relationshipName
            java.lang.Object r4 = r5.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            return r4
        L62:
            return r0
    }

    public static /* synthetic */ java.lang.Object loadNextPage$default(com.apple.android.music.mediaapi.repository.MediaApiResponse r0, Nj.G r1, p308oi.p r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            java.lang.Object r0 = r0.loadNextPage(r1, r2, r3)
            return r0
    }

    private final java.lang.Object loadNextPageInternal(Nj.G r38, kotlin.coroutines.Continuation<? super java.lang.Boolean> r39) {
            r37 = this;
            r0 = r37
            r1 = r39
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse.C38121
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$1 r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse.C38121) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$1
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 2
            r6 = 0
            r7 = 5
            r8 = 4
            r9 = 3
            r10 = 1
            if (r4 == 0) goto L11d
            if (r4 == r10) goto Lf1
            if (r4 == r5) goto Lc6
            if (r4 == r9) goto L9b
            if (r4 == r8) goto L6b
            if (r4 != r7) goto L63
            int r0 = r2.I$1
            int r4 = r2.I$0
            long r12 = r2.J$0
            java.lang.Object r14 = r2.L$7
            com.apple.android.music.mediaapi.models.internals.Relationship r14 = (com.apple.android.music.mediaapi.models.internals.Relationship) r14
            java.lang.Object r15 = r2.L$6
            com.apple.android.music.mediaapi.models.internals.Relationship r15 = (com.apple.android.music.mediaapi.models.internals.Relationship) r15
            java.lang.Object r11 = r2.L$5
            com.apple.android.music.mediaapi.models.internals.Relationship r11 = (com.apple.android.music.mediaapi.models.internals.Relationship) r11
            java.lang.Object r7 = r2.L$4
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            java.lang.Object r8 = r2.L$3
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r8
            java.lang.Object r9 = r2.L$2
            kotlin.jvm.internal.B r9 = (kotlin.jvm.internal.B) r9
            java.lang.Object r10 = r2.L$1
            Nj.G r10 = (Nj.G) r10
            java.lang.Object r5 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            p020ai.r.b(r1)
            r6 = r14
            r14 = r3
            r3 = r6
            r6 = 5
            goto L337
        L63:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L6b:
            int r0 = r2.I$1
            int r4 = r2.I$0
            long r7 = r2.J$0
            java.lang.Object r5 = r2.L$7
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            java.lang.Object r9 = r2.L$6
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            java.lang.Object r10 = r2.L$5
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10
            java.lang.Object r11 = r2.L$4
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            java.lang.Object r12 = r2.L$3
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r12
            java.lang.Object r13 = r2.L$2
            kotlin.jvm.internal.B r13 = (kotlin.jvm.internal.B) r13
            java.lang.Object r14 = r2.L$1
            Nj.G r14 = (Nj.G) r14
            java.lang.Object r15 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r15 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r15
            p020ai.r.b(r1)
            r33 = r14
            r14 = r3
            r3 = r33
            goto L2f3
        L9b:
            int r0 = r2.I$1
            int r4 = r2.I$0
            long r7 = r2.J$0
            java.lang.Object r5 = r2.L$6
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            java.lang.Object r9 = r2.L$5
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            java.lang.Object r10 = r2.L$4
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            java.lang.Object r11 = r2.L$3
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r11
            java.lang.Object r12 = r2.L$2
            kotlin.jvm.internal.B r12 = (kotlin.jvm.internal.B) r12
            java.lang.Object r13 = r2.L$1
            Nj.G r13 = (Nj.G) r13
            java.lang.Object r14 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            p020ai.r.b(r1)
            r15 = r14
            r14 = r3
            r3 = r15
            r15 = 3
            goto L231
        Lc6:
            int r0 = r2.I$1
            int r4 = r2.I$0
            long r7 = r2.J$0
            java.lang.Object r5 = r2.L$6
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            java.lang.Object r9 = r2.L$5
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            java.lang.Object r10 = r2.L$4
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            java.lang.Object r11 = r2.L$3
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r11
            java.lang.Object r12 = r2.L$2
            kotlin.jvm.internal.B r12 = (kotlin.jvm.internal.B) r12
            java.lang.Object r13 = r2.L$1
            Nj.G r13 = (Nj.G) r13
            java.lang.Object r14 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            p020ai.r.b(r1)
            r15 = r14
            r14 = r3
            r3 = r15
            r15 = 2
            goto L1cc
        Lf1:
            int r0 = r2.I$1
            int r4 = r2.I$0
            long r7 = r2.J$0
            java.lang.Object r5 = r2.L$6
            Nj.N r5 = (Nj.N) r5
            java.lang.Object r9 = r2.L$5
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            java.lang.Object r10 = r2.L$4
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            java.lang.Object r11 = r2.L$3
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r11
            java.lang.Object r12 = r2.L$2
            kotlin.jvm.internal.B r12 = (kotlin.jvm.internal.B) r12
            java.lang.Object r13 = r2.L$1
            Nj.G r13 = (Nj.G) r13
            java.lang.Object r14 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r14
            p020ai.r.b(r1)
            r33 = r14
            r14 = r3
            r3 = r33
            goto L1a6
        L11d:
            p020ai.r.b(r1)
            kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
            r1.<init>()
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r7 = r0.relationshipName
            java.lang.String r8 = "NA"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L4ae
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r0.data
            if (r7 == 0) goto L53b
            int r8 = r7.length
            r12 = r1
            r9 = r4
            r11 = r7
            r4 = 0
            r1 = r38
        L13e:
            if (r4 >= r8) goto L4a9
            r5 = r11[r4]
            java.util.Map r7 = r5.getRelationships()
            if (r7 == 0) goto L151
            java.lang.String r13 = r0.relationshipName
            java.lang.Object r7 = r7.get(r13)
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            goto L152
        L151:
            r7 = r6
        L152:
            if (r7 == 0) goto L4a0
            Xj.c r13 = Nj.Y.f13596a
            Xj.b r13 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1 r14 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1
            r14.<init>(r0, r5, r6)
            r15 = 2
            Nj.O r14 = Nj.C1699g.a(r1, r13, r6, r14, r15)
            r17 = r3
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1
            r3.<init>(r0, r5, r6)
            Nj.O r3 = Nj.C1699g.a(r1, r13, r6, r3, r15)
            r2.L$0 = r0
            r2.L$1 = r1
            r2.L$2 = r12
            r2.L$3 = r11
            r2.L$4 = r5
            r2.L$5 = r7
            r2.L$6 = r3
            r2.L$7 = r6
            r2.J$0 = r9
            r2.I$0 = r4
            r2.I$1 = r8
            r13 = 1
            r2.label = r13
            java.lang.Object r13 = r14.O(r2)
            fi.a r14 = p129fi.a.COROUTINE_SUSPENDED
            r14 = r17
            if (r13 != r14) goto L192
            goto L330
        L192:
            r33 = r13
            r13 = r1
            r1 = r33
            r33 = r3
            r3 = r0
            r0 = r8
            r34 = r5
            r5 = r33
            r35 = r9
            r10 = r34
            r9 = r7
            r7 = r35
        L1a6:
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            r2.L$0 = r3
            r2.L$1 = r13
            r2.L$2 = r12
            r2.L$3 = r11
            r2.L$4 = r10
            r2.L$5 = r9
            r2.L$6 = r1
            r2.J$0 = r7
            r2.I$0 = r4
            r2.I$1 = r0
            r15 = 2
            r2.label = r15
            java.lang.Object r5 = r5.l(r2)
            if (r5 != r14) goto L1c7
            goto L330
        L1c7:
            r33 = r5
            r5 = r1
            r1 = r33
        L1cc:
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r5 != 0) goto L26f
            if (r1 == 0) goto L1d7
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r1.getEntities()
            goto L1d8
        L1d7:
            r5 = r6
        L1d8:
            java.util.ArrayList r5 = C9.G.v(r5)
            if (r1 == 0) goto L1ea
            com.apple.android.music.mediaapi.models.MediaEntity[] r15 = r1.getEntities()
            if (r15 == 0) goto L1ea
            int r15 = r15.length
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r15)
        L1ea:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r15 = 25
            java.util.ArrayList r5 = p042bi.v.S(r5, r15)
            java.util.Iterator r5 = r5.iterator()
        L1f9:
            boolean r15 = r5.hasNext()
            if (r15 == 0) goto L20d
            java.lang.Object r15 = r5.next()
            java.util.List r15 = (java.util.List) r15
            Nj.O r15 = C9.C1012e.d(r13, r15)
            r6.add(r15)
            goto L1f9
        L20d:
            r2.L$0 = r3
            r2.L$1 = r13
            r2.L$2 = r12
            r2.L$3 = r11
            r2.L$4 = r10
            r2.L$5 = r9
            r2.L$6 = r1
            r2.J$0 = r7
            r2.I$0 = r4
            r2.I$1 = r0
            r15 = 3
            r2.label = r15
            java.lang.Object r5 = C9.E.b(r6, r2)
            if (r5 != r14) goto L22c
            goto L330
        L22c:
            r33 = r5
            r5 = r1
            r1 = r33
        L231:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            com.apple.android.music.mediaapi.models.internals.Relationship r18 = new com.apple.android.music.mediaapi.models.internals.Relationship
            if (r1 == 0) goto L23c
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r1.data
            r24 = r6
            goto L23e
        L23c:
            r24 = 0
        L23e:
            if (r1 == 0) goto L245
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1 = r1.idsToIndex
            r25 = r1
            goto L247
        L245:
            r25 = 0
        L247:
            r27 = 0
            r28 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r26 = 0
            r29 = 927(0x39f, float:1.299E-42)
            r30 = 0
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r1 = r5
            r5 = r3
            r3 = r18
        L262:
            r33 = r11
            r11 = r9
            r9 = r12
            r34 = r7
            r7 = r10
            r8 = r33
            r10 = r13
            r12 = r34
            goto L276
        L26f:
            r15 = 3
            r33 = r5
            r5 = r3
            r3 = r33
            goto L262
        L276:
            java.util.Set<java.lang.Integer> r6 = r5.sources
            boolean r6 = C9.E.c(r6)
            if (r6 == 0) goto L30f
            java.lang.String r6 = r5.relationshipName
            if (r1 != 0) goto L2a4
            com.apple.android.music.mediaapi.models.internals.Relationship r18 = new com.apple.android.music.mediaapi.models.internals.Relationship
            r27 = 0
            r28 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r29 = 1023(0x3ff, float:1.434E-42)
            r30 = 0
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r15 = r18
        L2a1:
            r18 = r14
            goto L2a6
        L2a4:
            r15 = r1
            goto L2a1
        L2a6:
            kotlin.Pair r14 = new kotlin.Pair
            r14.<init>(r6, r15)
            java.util.Map r6 = p042bi.G.o(r14)
            java.lang.String r14 = r5.relationshipName
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r14, r3)
            java.util.Map r14 = p042bi.G.o(r15)
            r2.L$0 = r5
            r2.L$1 = r10
            r2.L$2 = r9
            r2.L$3 = r8
            r2.L$4 = r7
            r2.L$5 = r11
            r2.L$6 = r3
            r2.L$7 = r1
            r2.J$0 = r12
            r2.I$0 = r4
            r2.I$1 = r0
            r15 = 4
            r2.label = r15
            bi.z r15 = p042bi.z.f36260a
            r19 = r0
            r0 = 0
            java.lang.Object r6 = C9.E.t(r6, r14, r15, r0, r2)
            r14 = r18
            if (r6 != r14) goto L2e1
            goto L330
        L2e1:
            r15 = r5
            r0 = r19
            r5 = r1
            r1 = r6
            r33 = r9
            r9 = r3
            r3 = r10
            r10 = r11
            r11 = r7
            r34 = r12
            r12 = r8
            r13 = r33
            r7 = r34
        L2f3:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L308
            java.lang.String r6 = r15.relationshipName
            java.lang.Object r1 = r1.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            r33 = r7
            r8 = r0
            r0 = r1
            r1 = r12
            r7 = r13
        L305:
            r12 = r33
            goto L349
        L308:
            r1 = r12
            r33 = r7
            r8 = r0
            r7 = r13
            r0 = 0
            goto L305
        L30f:
            r19 = r0
            r2.L$0 = r5
            r2.L$1 = r10
            r2.L$2 = r9
            r2.L$3 = r8
            r2.L$4 = r7
            r2.L$5 = r11
            r2.L$6 = r3
            r2.L$7 = r1
            r2.J$0 = r12
            r2.I$0 = r4
            r2.I$1 = r0
            r6 = 5
            r2.label = r6
            java.io.Serializable r15 = C9.E.p(r1, r3, r2)
            if (r15 != r14) goto L331
        L330:
            return r14
        L331:
            r33 = r3
            r3 = r1
            r1 = r15
            r15 = r33
        L337:
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            r33 = r8
            r8 = r0
            r0 = r1
            r1 = r33
            r33 = r5
            r5 = r3
            r3 = r10
            r10 = r11
            r11 = r7
            r7 = r9
            r9 = r15
            r15 = r33
        L349:
            boolean r6 = r7.f62965a
            if (r6 != 0) goto L354
            if (r0 == 0) goto L351
            r6 = 1
            goto L352
        L351:
            r6 = 0
        L352:
            r7.f62965a = r6
        L354:
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r10.getEntities()
            if (r6 == 0) goto L35f
            java.util.ArrayList r6 = p042bi.n.p0(r6)
            goto L360
        L35f:
            r6 = 0
        L360:
            java.util.Map r10 = r10.getIdsToIndex()
            if (r10 == 0) goto L36b
            java.util.LinkedHashMap r10 = p042bi.H.B(r10)
            goto L36c
        L36b:
            r10 = 0
        L36c:
            if (r6 == 0) goto L373
            int r18 = r6.size()
            goto L375
        L373:
            r18 = 0
        L375:
            if (r6 == 0) goto L392
            if (r0 == 0) goto L37f
            com.apple.android.music.mediaapi.models.MediaEntity[] r19 = r0.getEntities()
            if (r19 != 0) goto L385
        L37f:
            r37 = r0
            r38 = r1
            r0 = 0
            goto L38c
        L385:
            r37 = r0
            r38 = r1
            r1 = r19
            goto L38e
        L38c:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r0]
        L38e:
            p042bi.s.E(r6, r1)
            goto L396
        L392:
            r37 = r0
            r38 = r1
        L396:
            if (r37 == 0) goto L39d
            java.util.Map r0 = r37.getIdsToIndex()
            goto L39e
        L39d:
            r0 = 0
        L39e:
            if (r0 == 0) goto L440
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3a8
            goto L440
        L3a8:
            if (r37 == 0) goto L3af
            java.util.Map r0 = r37.getIdsToIndex()
            goto L3b0
        L3af:
            r0 = 0
        L3b0:
            kotlin.jvm.internal.l.d(r0)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L3bb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L440
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r19 = r1.getKey()
            r37 = r0
            r0 = r19
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r1.getValue()
            java.util.Set r1 = (java.util.Set) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L3dd:
            boolean r19 = r1.hasNext()
            if (r19 == 0) goto L43c
            java.lang.Object r19 = r1.next()
            java.lang.Number r19 = (java.lang.Number) r19
            int r19 = r19.intValue()
            if (r10 == 0) goto L3fc
            java.lang.Object r20 = r10.get(r0)
            java.util.Set r20 = (java.util.Set) r20
            r33 = r20
            r20 = r1
            r1 = r33
            goto L3ff
        L3fc:
            r20 = r1
            r1 = 0
        L3ff:
            r21 = r1
            java.util.Collection r21 = (java.util.Collection) r21
            if (r21 == 0) goto L40b
            boolean r21 = r21.isEmpty()
            if (r21 == 0) goto L410
        L40b:
            r31 = r2
            r32 = r3
            goto L41f
        L410:
            r31 = r2
            int r2 = r19 + r18
            r32 = r3
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            r1.add(r3)
            goto L435
        L41f:
            if (r10 == 0) goto L435
            int r1 = r19 + r18
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r2}
            java.util.LinkedHashSet r1 = p042bi.L.q(r1)
            r10.put(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L435:
            r1 = r20
            r2 = r31
            r3 = r32
            goto L3dd
        L43c:
            r0 = r37
            goto L3bb
        L440:
            r31 = r2
            r32 = r3
            r3 = 0
            if (r6 == 0) goto L452
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = new com.apple.android.music.mediaapi.models.MediaEntity[r3]
            java.lang.Object[] r0 = r6.toArray(r0)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
            r24 = r0
            goto L454
        L452:
            r24 = 0
        L454:
            if (r5 == 0) goto L45d
            java.lang.String r0 = r5.getNext()
            r20 = r0
            goto L45f
        L45d:
            r20 = 0
        L45f:
            com.apple.android.music.mediaapi.repository.MediaApiPage r26 = r9.getPage()
            com.apple.android.music.mediaapi.models.internals.Relationship r18 = new com.apple.android.music.mediaapi.models.internals.Relationship
            r27 = 0
            r28 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r29 = 797(0x31d, float:1.117E-42)
            r30 = 0
            r25 = r10
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r0 = r18
            java.util.Map r1 = r11.getRelationships()
            if (r1 == 0) goto L487
            java.util.LinkedHashMap r1 = p042bi.H.B(r1)
            goto L488
        L487:
            r1 = 0
        L488:
            if (r1 == 0) goto L491
            java.lang.String r2 = r15.relationshipName
            r1.put(r2, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L491:
            r11.setRelationships(r1)
            r11 = r38
            r9 = r12
            r0 = r15
            r2 = r31
            r1 = r32
            r12 = r7
        L49d:
            r16 = 1
            goto L4a3
        L4a0:
            r14 = r3
            r3 = 0
            goto L49d
        L4a3:
            int r4 = r4 + 1
            r3 = r14
            r6 = 0
            goto L13e
        L4a9:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r1 = r12
            goto L53b
        L4ae:
            r3 = 0
            com.apple.android.music.mediaapi.repository.MediaApiPage r2 = new com.apple.android.music.mediaapi.repository.MediaApiPage
            com.apple.android.music.mediaapi.repository.MediaApiPage r4 = r0.mediaPageNoRelationship
            if (r4 == 0) goto L4ba
            int r11 = r4.getOffset()
            goto L4bb
        L4ba:
            r11 = r3
        L4bb:
            com.apple.android.music.mediaapi.repository.MediaApiPage r3 = r0.mediaPageNoRelationship
            r4 = 100
            if (r3 == 0) goto L4c6
            int r3 = r3.getLimit()
            goto L4c7
        L4c6:
            r3 = r4
        L4c7:
            int r11 = r11 + r3
            com.apple.android.music.mediaapi.repository.MediaApiPage r3 = r0.mediaPageNoRelationship
            if (r3 == 0) goto L4d0
            int r4 = r3.getLimit()
        L4d0:
            r2.<init>(r11, r4)
            r0.mediaPageNoRelationship = r2
            com.apple.android.medialibrary.results.l r3 = r0.svQueryResults
            if (r3 == 0) goto L4f5
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = C9.G.q(r3, r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r0.data
            if (r3 == 0) goto L4e8
            java.lang.Object[] r2 = p242la.C5335f0.F(r3, r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r2
            goto L4e9
        L4e8:
            r2 = 0
        L4e9:
            r0.data = r2
            r3 = 0
            java.util.LinkedHashMap r2 = C9.G.h(r2, r3)
            r0.idsToIndex = r2
            kotlin.Unit r2 = kotlin.Unit.f62964a
            goto L500
        L4f5:
            java.lang.String r2 = "MediaApiResponse"
            java.lang.String r3 = " queryResults are null "
            int r2 = android.util.Log.e(r2, r3)
            Nj.K.c(r2)
        L500:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.data
            if (r0 == 0) goto L536
            java.lang.Object r0 = p042bi.n.Q(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r0 == 0) goto L536
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L536
            java.util.Set r0 = r0.entrySet()
            if (r0 == 0) goto L536
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Object r0 = p042bi.v.a0(r0)
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L536
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L536
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L536
            int r0 = r0.length
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r0)
        L536:
            r13 = 1
            r1.f62965a = r13
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L53b:
            boolean r0 = r1.f62965a
            java.lang.System.currentTimeMillis()
            boolean r0 = r1.f62965a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    private final void sendPaginationStateEvent(A9.b r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r2.data
            if (r0 == 0) goto L1d
            r1 = 0
            r0 = r0[r1]
            if (r0 == 0) goto L1d
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L1d
            java.lang.String r1 = "tracks"
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L1d
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
        L1d:
            androidx.lifecycle.MutableLiveData<A9.a> r2 = r2.mediaApiResponseEventLiveData
            if (r2 == 0) goto L29
            A9.a r0 = new A9.a
            r0.<init>(r3)
            r2.postValue(r0)
        L29:
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.repository.MediaApiResponse r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.repository.MediaApiResponse.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.Integer r1 = r4.queryCmdStatus
            if (r1 == 0) goto L15
        Ld:
            fk.J r1 = fk.J.f58272a
            java.lang.Integer r2 = r4.queryCmdStatus
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.util.Set<java.lang.Integer> r1 = r4.sources
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r2 = r0[r1]
            java.util.Set<java.lang.Integer> r3 = r4.sources
            r5.Z(r6, r1, r2, r3)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            java.util.Set<java.lang.Integer> r1 = r4.mergeStrategy
            if (r1 == 0) goto L3b
        L33:
            r1 = 2
            r2 = r0[r1]
            java.util.Set<java.lang.Integer> r3 = r4.mergeStrategy
            r5.Z(r6, r1, r2, r3)
        L3b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L42
            goto L46
        L42:
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r4.meta
            if (r1 == 0) goto L4e
        L46:
            com.apple.android.music.mediaapi.models.internals.Meta$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r4.meta
            r3 = 3
            r5.Z(r6, r3, r1, r2)
        L4e:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L55
            goto L59
        L55:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r4.data
            if (r1 == 0) goto L61
        L59:
            r1 = 4
            r2 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r4.data
            r5.Z(r6, r1, r2, r3)
        L61:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L68
            goto L6c
        L68:
            java.lang.String r1 = r4.next
            if (r1 == 0) goto L74
        L6c:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.next
            r3 = 5
            r5.Z(r6, r3, r1, r2)
        L74:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L7b
            goto L7f
        L7b:
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1 = r4.idsToIndex
            if (r1 == 0) goto L87
        L7f:
            r1 = 6
            r2 = r0[r1]
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r3 = r4.idsToIndex
            r5.Z(r6, r1, r2, r3)
        L87:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L8e
            goto L92
        L8e:
            com.apple.android.music.mediaapi.models.Error[] r1 = r4.errors
            if (r1 == 0) goto L9a
        L92:
            r1 = 7
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.Error[] r2 = r4.errors
            r5.Z(r6, r1, r0, r2)
        L9a:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto La1
            goto La5
        La1:
            java.lang.Long r0 = r4.expiration
            if (r0 == 0) goto Lae
        La5:
            fk.S r0 = fk.S.f58280a
            java.lang.Long r1 = r4.expiration
            r2 = 8
            r5.Z(r6, r2, r0, r1)
        Lae:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto Lb5
            goto Lb9
        Lb5:
            java.lang.Integer r0 = r4.httpStatusCode
            if (r0 == 0) goto Lc2
        Lb9:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r4.httpStatusCode
            r2 = 9
            r5.Z(r6, r2, r0, r1)
        Lc2:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto Lc9
            goto Lcd
        Lc9:
            java.lang.Boolean r0 = r4.fromCache
            if (r0 == 0) goto Ld6
        Lcd:
            fk.h r0 = fk.C4965h.f58317a
            java.lang.Boolean r1 = r4.fromCache
            r2 = 10
            r5.Z(r6, r2, r0, r1)
        Ld6:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto Ldd
            goto Le1
        Ldd:
            com.apple.android.music.mediaapi.models.internals.ShareAssetResults r0 = r4.results
            if (r0 == 0) goto Lea
        Le1:
            com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer r0 = com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.ShareAssetResults r1 = r4.results
            r2 = 11
            r5.Z(r6, r2, r0, r1)
        Lea:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto Lf1
            goto Lf5
        Lf1:
            com.apple.android.music.mediaapi.models.internals.RoomAttributes r0 = r4.attributes
            if (r0 == 0) goto Lfe
        Lf5:
            com.apple.android.music.mediaapi.models.internals.RoomAttributes$$serializer r0 = com.apple.android.music.mediaapi.models.internals.RoomAttributes$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.RoomAttributes r4 = r4.attributes
            r1 = 12
            r5.Z(r6, r1, r0, r4)
        Lfe:
            return
    }

    public final com.apple.android.music.mediaapi.models.internals.RoomAttributes getAttributes() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.RoomAttributes r0 = r0.attributes
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity[] getData() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.data
            return r0
    }

    public final com.apple.android.music.mediaapi.models.Error[] getErrors() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Error[] r0 = r0.errors
            return r0
    }

    public final java.lang.Long getExpiration() {
            r0 = this;
            java.lang.Long r0 = r0.expiration
            return r0
    }

    public final java.lang.Boolean getFromCache() {
            r0 = this;
            java.lang.Boolean r0 = r0.fromCache
            return r0
    }

    public final java.lang.Integer getHttpStatusCode() {
            r0 = this;
            java.lang.Integer r0 = r0.httpStatusCode
            return r0
    }

    public final java.util.Map<java.lang.String, java.util.Set<java.lang.Integer>> getIdsToIndex() {
            r0 = this;
            java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r0 = r0.idsToIndex
            return r0
    }

    public final com.apple.android.medialibrary.results.l getLibraryQueryResult() {
            r0 = this;
            com.apple.android.medialibrary.results.l r0 = r0.svQueryResults
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<A9.a> getMediaApiResponseEventLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<A9.a> r0 = r0.mediaApiResponseEventLiveData
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiPage getMediaPageNoRelationship() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiPage r0 = r0.mediaPageNoRelationship
            return r0
    }

    public final java.util.Set<java.lang.Integer> getMergeStrategy() {
            r0 = this;
            java.util.Set<java.lang.Integer> r0 = r0.mergeStrategy
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Meta getMeta() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.meta
            return r0
    }

    public final java.lang.String getNext() {
            r0 = this;
            java.lang.String r0 = r0.next
            return r0
    }

    public final java.lang.Integer getQueryCmdStatus() {
            r0 = this;
            java.lang.Integer r0 = r0.queryCmdStatus
            return r0
    }

    public final java.lang.String getRelationshipName() {
            r0 = this;
            java.lang.String r0 = r0.relationshipName
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.ShareAssetResults getResults() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.ShareAssetResults r0 = r0.results
            return r0
    }

    public final java.util.Set<java.lang.Integer> getSources() {
            r0 = this;
            java.util.Set<java.lang.Integer> r0 = r0.sources
            return r0
    }

    public final com.apple.android.medialibrary.results.l getSvQueryResults() {
            r0 = this;
            com.apple.android.medialibrary.results.l r0 = r0.svQueryResults
            return r0
    }

    public final boolean hasAdditionalPages() {
            r9 = this;
            java.lang.System.currentTimeMillis()
            java.lang.String r0 = r9.relationshipName
            java.lang.String r1 = "NA"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L88
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r9.data
            r1 = 0
            if (r0 == 0) goto L8e
            int r2 = r0.length
            r3 = r1
            r4 = r3
        L15:
            if (r3 >= r2) goto L86
            r5 = r0[r3]
            java.util.Map r5 = r5.getRelationships()
            r6 = 0
            if (r5 == 0) goto L29
            java.lang.String r7 = r9.relationshipName
            java.lang.Object r5 = r5.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            goto L2a
        L29:
            r5 = r6
        L2a:
            if (r5 == 0) goto L31
            com.apple.android.music.mediaapi.repository.MediaApiPage r7 = r5.getPage()
            goto L32
        L31:
            r7 = r6
        L32:
            if (r7 != 0) goto L3f
            if (r5 == 0) goto L3f
            com.apple.android.music.mediaapi.repository.MediaApiPage r7 = new com.apple.android.music.mediaapi.repository.MediaApiPage
            r8 = 3
            r7.<init>(r1, r1, r8, r6)
            r5.setPage(r7)
        L3f:
            if (r5 == 0) goto L83
            java.util.Set<java.lang.Integer> r6 = r9.sources
            r7 = 1
            if (r6 == 0) goto L52
            r8 = 2
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r6 = r6.contains(r8)
            if (r6 != r7) goto L52
            goto L56
        L52:
            com.apple.android.medialibrary.results.l r6 = r9.svQueryResults
            if (r6 == 0) goto L64
        L56:
            com.apple.android.music.mediaapi.repository.MediaApiPage r6 = r5.getPage()
            if (r6 == 0) goto L64
            com.apple.android.music.mediaapi.repository.MediaApiPage r4 = r5.getPage()
            boolean r4 = r9.hasMorePages(r4)
        L64:
            java.util.Set<java.lang.Integer> r6 = r9.sources
            if (r6 == 0) goto L83
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            boolean r6 = r6.contains(r8)
            if (r6 != r7) goto L83
            java.lang.String r6 = r5.getNext()
            if (r6 == 0) goto L83
            int r6 = r6.length()
            if (r6 != 0) goto L7f
            goto L83
        L7f:
            r5.getNext()
            r4 = r7
        L83:
            int r3 = r3 + 1
            goto L15
        L86:
            r1 = r4
            goto L8e
        L88:
            com.apple.android.music.mediaapi.repository.MediaApiPage r0 = r9.mediaPageNoRelationship
            boolean r1 = r9.hasMorePages(r0)
        L8e:
            java.lang.System.currentTimeMillis()
            return r1
    }

    public final boolean isCommandCompleted() {
            r1 = this;
            java.lang.Integer r0 = r1.queryCmdStatus
            if (r0 != 0) goto L5
            goto Lb
        L5:
            int r0 = r0.intValue()
            if (r0 == 0) goto L1a
        Lb:
            java.lang.Integer r1 = r1.queryCmdStatus
            if (r1 != 0) goto L10
            goto L18
        L10:
            int r1 = r1.intValue()
            r0 = -1
            if (r1 != r0) goto L18
            goto L1a
        L18:
            r1 = 0
            return r1
        L1a:
            r1 = 1
            return r1
    }

    public final boolean isExpired() {
            r4 = this;
            java.lang.Long r4 = r4.expiration
            if (r4 == 0) goto L9
            long r0 = r4.longValue()
            goto Le
        L9:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        Le:
            long r2 = C9.G.e()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L18
            r4 = 1
            return r4
        L18:
            r4 = 0
            return r4
    }

    public final java.lang.Object loadAll(Nj.G r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse.C38091
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse.C38091) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L68
            if (r2 == r5) goto L4f
            if (r2 != r3) goto L47
            java.lang.Object r10 = r0.L$4
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r0.L$3
            kotlin.jvm.internal.B r10 = (kotlin.jvm.internal.B) r10
            java.lang.Object r11 = r0.L$2
            kotlin.jvm.internal.D r11 = (kotlin.jvm.internal.D) r11
            java.lang.Object r2 = r0.L$1
            Nj.G r2 = (Nj.G) r2
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            p020ai.r.b(r12)
            r9 = r6
            r6 = r10
            r10 = r9
            r9 = r0
            r0 = r11
            r11 = r2
            r2 = r9
            goto Lbc
        L47:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L4f:
            java.lang.Object r10 = r0.L$4
            Pj.h r10 = (Pj.h) r10
            java.lang.Object r11 = r0.L$3
            kotlin.jvm.internal.B r11 = (kotlin.jvm.internal.B) r11
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.D r2 = (kotlin.jvm.internal.D) r2
            java.lang.Object r6 = r0.L$1
            Nj.G r6 = (Nj.G) r6
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            p020ai.r.b(r12)
            r12 = r2
            goto La0
        L68:
            p020ai.r.b(r12)
            kotlin.jvm.internal.D r12 = new kotlin.jvm.internal.D
            r12.<init>()
            kotlin.jvm.internal.B r2 = new kotlin.jvm.internal.B
            r2.<init>()
            r2.f62965a = r5
        L77:
            boolean r6 = r10.hasAdditionalPages()
            if (r6 == 0) goto L103
            r6 = 0
            r7 = 7
            Pj.c r7 = Pj.k.a(r4, r7, r6)
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2 r8 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2
            r8.<init>(r12, r7, r2, r6)
            r0.L$0 = r10
            r0.L$1 = r11
            r0.L$2 = r12
            r0.L$3 = r2
            r0.L$4 = r7
            r0.label = r5
            java.lang.Object r6 = r10.loadNextPageAsync(r11, r8, r0)
            if (r6 != r1) goto L9b
            goto Lb4
        L9b:
            r6 = r7
            r7 = r10
            r10 = r6
            r6 = r11
            r11 = r2
        La0:
            r0.L$0 = r7
            r0.L$1 = r6
            r0.L$2 = r12
            r0.L$3 = r11
            java.lang.String r2 = "MediaApiResponse"
            r0.L$4 = r2
            r0.label = r3
            java.lang.Object r10 = r10.F(r0)
            if (r10 != r1) goto Lb5
        Lb4:
            return r1
        Lb5:
            r2 = r6
            r6 = r11
            r11 = r2
            r2 = r0
            r0 = r12
            r12 = r10
            r10 = r7
        Lbc:
            java.util.Objects.toString(r12)
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r10.data
            if (r12 == 0) goto Lda
            r12 = r12[r4]
            if (r12 == 0) goto Lda
            java.util.Map r12 = r12.getRelationships()
            if (r12 == 0) goto Lda
            java.lang.String r7 = r10.relationshipName
            java.lang.Object r12 = r12.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            if (r12 == 0) goto Lda
            r12.getNext()
        Lda:
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r10.data
            if (r12 == 0) goto Lfe
            r12 = r12[r4]
            if (r12 == 0) goto Lfe
            java.util.Map r12 = r12.getRelationships()
            if (r12 == 0) goto Lfe
            java.lang.String r7 = r10.relationshipName
            java.lang.Object r12 = r12.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            if (r12 == 0) goto Lfe
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r12.getEntities()
            if (r12 == 0) goto Lfe
            int r12 = r12.length
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r12)
        Lfe:
            r12 = r0
            r0 = r2
            r2 = r6
            goto L77
        L103:
            boolean r10 = r2.f62965a
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
    }

    public final java.lang.Object loadAll(Nj.G r3, p308oi.p<? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0> r5) {
            r2 = this;
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4 r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            r2 = 2
            Nj.J0 r2 = Nj.C1699g.c(r3, r5, r1, r0, r2)
            return r2
    }

    public final java.lang.Object loadNextPage(Nj.G r7, p308oi.p<? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
            r6 = this;
            boolean r0 = r9 instanceof com.apple.android.music.mediaapi.repository.MediaApiResponse.C38101
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPage$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse.C38101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPage$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPage$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            boolean r6 = r0.Z$0
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            p020ai.r.b(r9)
            goto L79
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$1
            r8 = r6
            oi.p r8 = (p308oi.p) r8
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            p020ai.r.b(r9)
            goto L5a
        L45:
            p020ai.r.b(r9)
            A9.b r9 = A9.b.ON_PAGE_LOADING
            r6.sendPaginationStateEvent(r9)
            r0.L$0 = r6
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r9 = r6.loadNextPageInternal(r7, r0)
            if (r9 != r1) goto L5a
            goto L75
        L5a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
            if (r8 == 0) goto L7c
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r7)
            r0.L$0 = r6
            r2 = 0
            r0.L$1 = r2
            r0.Z$0 = r7
            r0.label = r3
            java.lang.Object r8 = r8.invoke(r9, r0)
            if (r8 != r1) goto L76
        L75:
            return r1
        L76:
            r5 = r7
            r7 = r6
            r6 = r5
        L79:
            r5 = r7
            r7 = r6
            r6 = r5
        L7c:
            if (r7 == 0) goto L84
            A9.b r8 = A9.b.ON_PAGE_LOADED
            r6.sendPaginationStateEvent(r8)
            goto L89
        L84:
            A9.b r8 = A9.b.ON_PAGE_LOADING_ERROR
            r6.sendPaginationStateEvent(r8)
        L89:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r7)
            return r6
    }

    public final java.lang.Object loadNextPageAsync(Nj.G r3, p308oi.p<? super java.lang.Boolean, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            Xj.c r5 = Nj.Y.f13596a
            Xj.b r5 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2 r0 = new com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            r2 = 2
            Nj.C1699g.c(r3, r5, r1, r0, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity[] queryResultToMediaEntitiesByPageOffset(com.apple.android.music.mediaapi.repository.MediaApiPage r2) {
            r1 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.medialibrary.results.l r1 = r1.svQueryResults
            if (r1 != 0) goto Ld
            r1 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r1]
            return r1
        Ld:
            kotlin.jvm.internal.l.d(r1)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = C9.G.q(r1, r2)
            return r1
    }

    public final void release() {
            r6 = this;
            com.apple.android.medialibrary.results.l r0 = r6.svQueryResults
            if (r0 == 0) goto L7
            r0.release()
        L7:
            r0 = 0
            r6.svQueryResults = r0
            r6.idsToIndex = r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r6.data
            if (r1 == 0) goto L29
            int r2 = r1.length
            r3 = 0
        L12:
            if (r3 >= r2) goto L29
            r4 = r1[r3]
            java.util.Map r5 = r4.getRelationships()
            if (r5 == 0) goto L23
            java.util.LinkedHashMap r5 = p042bi.H.B(r5)
            r5.clear()
        L23:
            r4.setRelationships(r0)
            int r3 = r3 + 1
            goto L12
        L29:
            r6.data = r0
            return
    }

    public final void setAttributes(com.apple.android.music.mediaapi.models.internals.RoomAttributes r1) {
            r0 = this;
            r0.attributes = r1
            return
    }

    public final void setData(com.apple.android.music.mediaapi.models.MediaEntity[] r1) {
            r0 = this;
            r0.data = r1
            return
    }

    public final void setErrors(com.apple.android.music.mediaapi.models.Error[] r1) {
            r0 = this;
            r0.errors = r1
            return
    }

    public final void setExpiration(java.lang.Long r1) {
            r0 = this;
            r0.expiration = r1
            return
    }

    public final void setFromCache(java.lang.Boolean r1) {
            r0 = this;
            r0.fromCache = r1
            return
    }

    public final void setHttpStatusCode(java.lang.Integer r1) {
            r0 = this;
            r0.httpStatusCode = r1
            return
    }

    public final void setIdsToIndex(java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r1) {
            r0 = this;
            r0.idsToIndex = r1
            return
    }

    public final void setMediaPageNoRelationship(com.apple.android.music.mediaapi.repository.MediaApiPage r1) {
            r0 = this;
            r0.mediaPageNoRelationship = r1
            return
    }

    public final void setMergeStrategy(java.util.Set<java.lang.Integer> r1) {
            r0 = this;
            r0.mergeStrategy = r1
            return
    }

    public final void setMeta(com.apple.android.music.mediaapi.models.internals.Meta r1) {
            r0 = this;
            r0.meta = r1
            return
    }

    public final void setNext(java.lang.String r1) {
            r0 = this;
            r0.next = r1
            return
    }

    public final void setQueryCmdStatus(java.lang.Integer r1) {
            r0 = this;
            r0.queryCmdStatus = r1
            return
    }

    public final void setRelationshipName(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.relationshipName = r2
            return
    }

    public final void setResults(com.apple.android.music.mediaapi.models.internals.ShareAssetResults r1) {
            r0 = this;
            r0.results = r1
            return
    }

    public final void setSources(java.util.Set<java.lang.Integer> r1) {
            r0 = this;
            r0.sources = r1
            return
    }

    public final void setSvQueryResults(com.apple.android.medialibrary.results.l r1) {
            r0 = this;
            r0.svQueryResults = r1
            return
    }
}

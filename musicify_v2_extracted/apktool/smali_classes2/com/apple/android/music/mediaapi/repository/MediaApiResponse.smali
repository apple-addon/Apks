.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;,
        Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\\\u0008\u0007\u0018\u0000 \u00a9\u00012\u00020\u0001:\u0004\u00aa\u0001\u00a9\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u00c7\u0001\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000c\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0008\u0010 \u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0004\u0008\u0002\u0010!J\r\u0010\"\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\"\u0010#J\r\u0010$\u001a\u00020\u0019\u00a2\u0006\u0004\u0008$\u0010#J\r\u0010%\u001a\u00020\u0019\u00a2\u0006\u0004\u0008%\u0010#J<\u0010,\u001a\u00020*2\u0006\u0010\'\u001a\u00020&2\"\u0010+\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(H\u0086@\u00a2\u0006\u0004\u0008,\u0010-J@\u0010.\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020&2&\u0008\u0002\u0010+\u001a \u0008\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010(H\u0086@\u00a2\u0006\u0004\u0008.\u0010-J\u0018\u0010/\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020&H\u0086@\u00a2\u0006\u0004\u0008/\u00100J<\u0010/\u001a\u0002012\u0006\u0010\'\u001a\u00020&2\"\u0010+\u001a\u001e\u0008\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(H\u0086@\u00a2\u0006\u0004\u0008/\u0010-J\u001b\u00104\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u00103\u001a\u000202\u00a2\u0006\u0004\u00084\u00105J\u0015\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010;\u001a\u0004\u0018\u00010:\u00a2\u0006\u0004\u0008;\u0010<J\r\u0010=\u001a\u00020*\u00a2\u0006\u0004\u0008=\u0010\u0003J\u0018\u0010>\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020&H\u0082@\u00a2\u0006\u0004\u0008>\u00100J\u0019\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010?\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008A\u0010BJ\u001a\u0010C\u001a\u0004\u0018\u00010@2\u0006\u0010?\u001a\u00020\rH\u0082@\u00a2\u0006\u0004\u0008C\u0010DJ\u0017\u0010G\u001a\u00020*2\u0006\u0010F\u001a\u00020EH\u0002\u00a2\u0006\u0004\u0008G\u0010HJ\u0019\u0010J\u001a\u00020\u00192\u0008\u0010I\u001a\u0004\u0018\u000102H\u0002\u00a2\u0006\u0004\u0008J\u0010KJ\'\u0010S\u001a\u00020*2\u0006\u0010L\u001a\u00020\u00002\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020OH\u0001\u00a2\u0006\u0004\u0008Q\u0010RR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010XR*\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010Y\u001a\u0004\u0008Z\u0010[\"\u0004\u0008\\\u0010]R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010Y\u001a\u0004\u0008^\u0010[\"\u0004\u0008_\u0010]R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000b\u0010`\u0012\u0004\u0008e\u0010\u0003\u001a\u0004\u0008a\u0010b\"\u0004\u0008c\u0010dR0\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000e\u0010f\u0012\u0004\u0008k\u0010\u0003\u001a\u0004\u0008g\u0010h\"\u0004\u0008i\u0010jR*\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0010\u0010l\u0012\u0004\u0008q\u0010\u0003\u001a\u0004\u0008m\u0010n\"\u0004\u0008o\u0010pR<\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0013\u0010r\u0012\u0004\u0008w\u0010\u0003\u001a\u0004\u0008s\u0010t\"\u0004\u0008u\u0010vR0\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000c8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0015\u0010x\u0012\u0004\u0008}\u0010\u0003\u001a\u0004\u0008y\u0010z\"\u0004\u0008{\u0010|R\'\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0004\u0008\u0017\u0010~\u001a\u0005\u0008\u007f\u0010\u0080\u0001\"\u0006\u0008\u0081\u0001\u0010\u0082\u0001R&\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\u0008\u0018\u0010T\u001a\u0005\u0008\u0083\u0001\u0010V\"\u0005\u0008\u0084\u0001\u0010XR)\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008\u001a\u0010\u0085\u0001\u001a\u0006\u0008\u0086\u0001\u0010\u0087\u0001\"\u0006\u0008\u0088\u0001\u0010\u0089\u0001R1\u0010\u008a\u0001\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001e\n\u0006\u0008\u008a\u0001\u0010\u008b\u0001\u0012\u0005\u0008\u008f\u0001\u0010\u0003\u001a\u0005\u0008\u008c\u0001\u0010<\"\u0006\u0008\u008d\u0001\u0010\u008e\u0001R&\u0010\u0090\u0001\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001068\u0002X\u0083\u0004\u00a2\u0006\u000f\n\u0006\u0008\u0090\u0001\u0010\u0091\u0001\u0012\u0005\u0008\u0092\u0001\u0010\u0003R2\u0010\u0093\u0001\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001f\n\u0006\u0008\u0093\u0001\u0010\u0094\u0001\u0012\u0005\u0008\u0099\u0001\u0010\u0003\u001a\u0006\u0008\u0095\u0001\u0010\u0096\u0001\"\u0006\u0008\u0097\u0001\u0010\u0098\u0001R-\u0010\u009a\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001c\n\u0005\u0008\u009a\u0001\u0010l\u0012\u0005\u0008\u009d\u0001\u0010\u0003\u001a\u0005\u0008\u009b\u0001\u0010n\"\u0005\u0008\u009c\u0001\u0010pR)\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008\u001c\u0010\u009e\u0001\u001a\u0006\u0008\u009f\u0001\u0010\u00a0\u0001\"\u0006\u0008\u00a1\u0001\u0010\u00a2\u0001R0\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u001e\n\u0005\u0008\u001e\u0010\u00a3\u0001\u0012\u0005\u0008\u00a8\u0001\u0010\u0003\u001a\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001\"\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001\u00a8\u0006\u00ab\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "queryCmdStatus",
        "",
        "sources",
        "mergeStrategy",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "meta",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "data",
        "",
        "next",
        "",
        "",
        "idsToIndex",
        "Lcom/apple/android/music/mediaapi/models/Error;",
        "errors",
        "",
        "expiration",
        "httpStatusCode",
        "",
        "fromCache",
        "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;",
        "results",
        "Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;",
        "attributes",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/Integer;Ljava/util/Set;Ljava/util/Set;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;Lfk/k0;)V",
        "isCommandCompleted",
        "()Z",
        "isExpired",
        "hasAdditionalPages",
        "LNj/G;",
        "scope",
        "Lkotlin/Function2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "completionCallback",
        "loadNextPageAsync",
        "(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "loadNextPage",
        "loadAll",
        "(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LNj/r0;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "page",
        "queryResultToMediaEntitiesByPageOffset",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Landroidx/lifecycle/MutableLiveData;",
        "LA9/a;",
        "getMediaApiResponseEventLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/medialibrary/results/l;",
        "getLibraryQueryResult",
        "()Lcom/apple/android/medialibrary/results/l;",
        "release",
        "loadNextPageInternal",
        "mediaEntity",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "libraryTracksRelationshipPage",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "catalogTracksRelationshipPage",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LA9/b;",
        "paginationState",
        "sendPaginationStateEvent",
        "(LA9/b;)V",
        "mediaPage",
        "hasMorePages",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Z",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/Integer;",
        "getQueryCmdStatus",
        "()Ljava/lang/Integer;",
        "setQueryCmdStatus",
        "(Ljava/lang/Integer;)V",
        "Ljava/util/Set;",
        "getSources",
        "()Ljava/util/Set;",
        "setSources",
        "(Ljava/util/Set;)V",
        "getMergeStrategy",
        "setMergeStrategy",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "getMeta",
        "()Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "setMeta",
        "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V",
        "getMeta$annotations",
        "[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getData",
        "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setData",
        "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "getData$annotations",
        "Ljava/lang/String;",
        "getNext",
        "()Ljava/lang/String;",
        "setNext",
        "(Ljava/lang/String;)V",
        "getNext$annotations",
        "Ljava/util/Map;",
        "getIdsToIndex",
        "()Ljava/util/Map;",
        "setIdsToIndex",
        "(Ljava/util/Map;)V",
        "getIdsToIndex$annotations",
        "[Lcom/apple/android/music/mediaapi/models/Error;",
        "getErrors",
        "()[Lcom/apple/android/music/mediaapi/models/Error;",
        "setErrors",
        "([Lcom/apple/android/music/mediaapi/models/Error;)V",
        "getErrors$annotations",
        "Ljava/lang/Long;",
        "getExpiration",
        "()Ljava/lang/Long;",
        "setExpiration",
        "(Ljava/lang/Long;)V",
        "getHttpStatusCode",
        "setHttpStatusCode",
        "Ljava/lang/Boolean;",
        "getFromCache",
        "()Ljava/lang/Boolean;",
        "setFromCache",
        "(Ljava/lang/Boolean;)V",
        "svQueryResults",
        "Lcom/apple/android/medialibrary/results/l;",
        "getSvQueryResults",
        "setSvQueryResults",
        "(Lcom/apple/android/medialibrary/results/l;)V",
        "getSvQueryResults$annotations",
        "mediaApiResponseEventLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "getMediaApiResponseEventLiveData$annotations",
        "mediaPageNoRelationship",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "getMediaPageNoRelationship",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "setMediaPageNoRelationship",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V",
        "getMediaPageNoRelationship$annotations",
        "relationshipName",
        "getRelationshipName",
        "setRelationshipName",
        "getRelationshipName$annotations",
        "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;",
        "getResults",
        "()Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;",
        "setResults",
        "(Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;",
        "getAttributes",
        "()Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;",
        "setAttributes",
        "(Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;)V",
        "getAttributes$annotations",
        "Companion",
        "$serializer",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final $childSerializers:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;


# instance fields
.field private attributes:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

.field private data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private errors:[Lcom/apple/android/music/mediaapi/models/Error;

.field private expiration:Ljava/lang/Long;

.field private fromCache:Ljava/lang/Boolean;

.field private httpStatusCode:Ljava/lang/Integer;

.field private idsToIndex:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private final mediaApiResponseEventLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "LA9/a;",
            ">;"
        }
    .end annotation
.end field

.field private mediaPageNoRelationship:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

.field private mergeStrategy:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

.field private next:Ljava/lang/String;

.field private queryCmdStatus:Ljava/lang/Integer;

.field private relationshipName:Ljava/lang/String;

.field private results:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;

.field private sources:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private svQueryResults:Lcom/apple/android/medialibrary/results/l;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/N;

    .line 10
    .line 11
    sget-object v2, Lfk/J;->a:Lfk/J;

    .line 12
    .line 13
    invoke-direct {v0, v2}, Lfk/N;-><init>(Lbk/c;)V

    .line 14
    .line 15
    .line 16
    new-instance v3, Lfk/N;

    .line 17
    .line 18
    invoke-direct {v3, v2}, Lfk/N;-><init>(Lbk/c;)V

    .line 19
    .line 20
    .line 21
    new-instance v4, Lfk/i0;

    .line 22
    .line 23
    sget-object v5, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 24
    .line 25
    const-class v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    invoke-virtual {v5, v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    sget-object v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 32
    .line 33
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    invoke-direct {v4, v6, v7}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 38
    .line 39
    .line 40
    new-instance v6, Lfk/L;

    .line 41
    .line 42
    sget-object v7, Lfk/o0;->a:Lfk/o0;

    .line 43
    .line 44
    new-instance v8, Lfk/N;

    .line 45
    .line 46
    invoke-direct {v8, v2}, Lfk/N;-><init>(Lbk/c;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {v6, v7, v8}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 50
    .line 51
    .line 52
    new-instance v2, Lfk/i0;

    .line 53
    .line 54
    const-class v7, Lcom/apple/android/music/mediaapi/models/Error;

    .line 55
    .line 56
    invoke-virtual {v5, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    sget-object v7, Lcom/apple/android/music/mediaapi/models/Error$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/Error$$serializer;

    .line 61
    .line 62
    invoke-direct {v2, v5, v7}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 63
    .line 64
    .line 65
    const/16 v5, 0xd

    .line 66
    .line 67
    new-array v5, v5, [Lbk/c;

    .line 68
    .line 69
    const/4 v7, 0x0

    .line 70
    aput-object v1, v5, v7

    .line 71
    .line 72
    const/4 v7, 0x1

    .line 73
    aput-object v0, v5, v7

    .line 74
    .line 75
    const/4 v0, 0x2

    .line 76
    aput-object v3, v5, v0

    .line 77
    .line 78
    const/4 v0, 0x3

    .line 79
    aput-object v1, v5, v0

    .line 80
    .line 81
    const/4 v0, 0x4

    .line 82
    aput-object v4, v5, v0

    .line 83
    .line 84
    const/4 v0, 0x5

    .line 85
    aput-object v1, v5, v0

    .line 86
    .line 87
    const/4 v0, 0x6

    .line 88
    aput-object v6, v5, v0

    .line 89
    .line 90
    const/4 v0, 0x7

    .line 91
    aput-object v2, v5, v0

    .line 92
    .line 93
    const/16 v0, 0x8

    .line 94
    .line 95
    aput-object v1, v5, v0

    .line 96
    .line 97
    const/16 v0, 0x9

    .line 98
    .line 99
    aput-object v1, v5, v0

    .line 100
    .line 101
    const/16 v0, 0xa

    .line 102
    .line 103
    aput-object v1, v5, v0

    .line 104
    .line 105
    const/16 v0, 0xb

    .line 106
    .line 107
    aput-object v1, v5, v0

    .line 108
    .line 109
    const/16 v0, 0xc

    .line 110
    .line 111
    aput-object v1, v5, v0

    .line 112
    .line 113
    sput-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->$childSerializers:[Lbk/c;

    .line 114
    .line 115
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "tracks"

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Integer;Ljava/util/Set;Ljava/util/Set;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;Lfk/k0;)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->queryCmdStatus:Ljava/lang/Integer;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->queryCmdStatus:Ljava/lang/Integer;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mergeStrategy:Ljava/util/Set;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mergeStrategy:Ljava/util/Set;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->next:Ljava/lang/String;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->next:Ljava/lang/String;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->idsToIndex:Ljava/util/Map;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->idsToIndex:Ljava/util/Map;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->expiration:Ljava/lang/Long;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->expiration:Ljava/lang/Long;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->httpStatusCode:Ljava/lang/Integer;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->httpStatusCode:Ljava/lang/Integer;

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->fromCache:Ljava/lang/Boolean;

    goto :goto_a

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->fromCache:Ljava/lang/Boolean;

    :goto_a
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaApiResponseEventLiveData:Landroidx/lifecycle/MutableLiveData;

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaPageNoRelationship:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 4
    const-string p2, "tracks"

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;

    goto :goto_b

    :cond_b
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;

    :goto_b
    and-int/lit16 p1, p1, 0x1000

    if-nez p1, :cond_c

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->attributes:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    return-void

    :cond_c
    move-object/from16 p1, p14

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->attributes:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    return-void
.end method

.method public static final synthetic access$catalogTracksRelationshipPage(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->catalogTracksRelationshipPage(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$libraryTracksRelationshipPage(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->libraryTracksRelationshipPage(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$loadNextPageInternal(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->loadNextPageInternal(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final catalogTracksRelationshipPage(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$catalogTracksRelationshipPage$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$catalogTracksRelationshipPage$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$catalogTracksRelationshipPage$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$catalogTracksRelationshipPage$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$catalogTracksRelationshipPage$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$catalogTracksRelationshipPage$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$catalogTracksRelationshipPage$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$catalogTracksRelationshipPage$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x1

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    if-ne v4, v6, :cond_1

    .line 40
    .line 41
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0

    .line 53
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    iget-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    move-object v1, v5

    .line 72
    :goto_1
    if-eqz v1, :cond_8

    .line 73
    .line 74
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    .line 75
    .line 76
    if-eqz v0, :cond_8

    .line 77
    .line 78
    new-instance v4, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-direct {v4, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-ne v0, v6, :cond_8

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-eqz v0, :cond_8

    .line 94
    .line 95
    invoke-static {}, LE/a;->i()Lw9/a;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    const-string v4, "extendedAssetUrls"

    .line 100
    .line 101
    const-string v7, "offers"

    .line 102
    .line 103
    filled-new-array {v4, v7}, [Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-static {v4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    move-object v7, v4

    .line 112
    check-cast v7, Ljava/lang/Iterable;

    .line 113
    .line 114
    const/4 v10, 0x0

    .line 115
    const/4 v11, 0x0

    .line 116
    const-string v8, ","

    .line 117
    .line 118
    const/4 v9, 0x0

    .line 119
    const/16 v12, 0x3e

    .line 120
    .line 121
    invoke-static/range {v7 .. v12}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    const-string v7, "extend"

    .line 126
    .line 127
    invoke-static {v7, v4}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    iput v6, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$catalogTracksRelationshipPage$1;->label:I

    .line 132
    .line 133
    check-cast v1, Lw9/Q;

    .line 134
    .line 135
    invoke-virtual {v1, v2, v0, v4}, Lw9/Q;->T(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    if-ne v1, v3, :cond_4

    .line 140
    .line 141
    return-object v3

    .line 142
    :cond_4
    :goto_2
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 143
    .line 144
    new-instance v6, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 145
    .line 146
    if-eqz v1, :cond_5

    .line 147
    .line 148
    iget-object v0, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->next:Ljava/lang/String;

    .line 149
    .line 150
    move-object v8, v0

    .line 151
    goto :goto_3

    .line 152
    :cond_5
    move-object v8, v5

    .line 153
    :goto_3
    if-eqz v1, :cond_6

    .line 154
    .line 155
    iget-object v0, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 156
    .line 157
    move-object v12, v0

    .line 158
    goto :goto_4

    .line 159
    :cond_6
    move-object v12, v5

    .line 160
    :goto_4
    if-eqz v1, :cond_7

    .line 161
    .line 162
    iget-object v0, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_7
    move-object v0, v5

    .line 166
    :goto_5
    invoke-static {v0, v5}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 167
    .line 168
    .line 169
    move-result-object v13

    .line 170
    const/4 v15, 0x0

    .line 171
    const/16 v16, 0x0

    .line 172
    .line 173
    const/4 v7, 0x0

    .line 174
    const/4 v9, 0x0

    .line 175
    const/4 v10, 0x0

    .line 176
    const/4 v11, 0x0

    .line 177
    const/4 v14, 0x0

    .line 178
    const/16 v17, 0x39d

    .line 179
    .line 180
    const/16 v18, 0x0

    .line 181
    .line 182
    invoke-direct/range {v6 .. v18}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 183
    .line 184
    .line 185
    return-object v6

    .line 186
    :cond_8
    return-object v5
.end method

.method public static synthetic getAttributes$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getData$annotations()V
    .locals 0
    .annotation runtime Lgk/v;
        names = {
            "data",
            "topTracks",
            "suggested"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic getErrors$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getIdsToIndex$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getMediaApiResponseEventLiveData$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMediaPageNoRelationship$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMeta$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getNext$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getRelationshipName$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSvQueryResults$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final hasMorePages(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getOffset()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getLimit()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/16 p1, 0x64

    .line 22
    .line 23
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move p0, v1

    .line 33
    :goto_2
    add-int/2addr v0, p1

    .line 34
    if-le p0, v0, :cond_3

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    :cond_3
    return v1
.end method

.method private final libraryTracksRelationshipPage(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 9
    .line 10
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p1, v0

    .line 18
    :goto_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x1

    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getPage()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getOffset()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getLimit()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    add-int/2addr v3, v2

    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getLimit()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-direct {v1, v3, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 65
    .line 66
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    invoke-static {p1, v2, v1}, LC9/G;->o(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_1

    .line 75
    .line 76
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 77
    .line 78
    if-eqz p1, :cond_1

    .line 79
    .line 80
    aget-object p1, p1, v2

    .line 81
    .line 82
    if-eqz p1, :cond_1

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_1

    .line 89
    .line 90
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 91
    .line 92
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_1
    return-object v0
.end method

.method public static synthetic loadNextPage$default(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LNj/G;Loi/p;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->loadNextPage(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final loadNextPageInternal(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 37
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x2

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x5

    .line 38
    const/4 v8, 0x4

    .line 39
    const/4 v9, 0x3

    .line 40
    const/4 v10, 0x1

    .line 41
    if-eqz v4, :cond_6

    .line 42
    .line 43
    if-eq v4, v10, :cond_5

    .line 44
    .line 45
    if-eq v4, v5, :cond_4

    .line 46
    .line 47
    if-eq v4, v9, :cond_3

    .line 48
    .line 49
    if-eq v4, v8, :cond_2

    .line 50
    .line 51
    if-ne v4, v7, :cond_1

    .line 52
    .line 53
    iget v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 54
    .line 55
    iget v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 56
    .line 57
    iget-wide v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 58
    .line 59
    iget-object v14, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$7:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v14, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 62
    .line 63
    iget-object v15, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 66
    .line 67
    iget-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v11, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 70
    .line 71
    iget-object v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 74
    .line 75
    iget-object v8, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v8, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v9, Lkotlin/jvm/internal/B;

    .line 82
    .line 83
    iget-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v10, LNj/G;

    .line 86
    .line 87
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 90
    .line 91
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    move-object v6, v14

    .line 95
    move-object v14, v3

    .line 96
    move-object v3, v6

    .line 97
    const/4 v6, 0x5

    .line 98
    goto/16 :goto_11

    .line 99
    .line 100
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 101
    .line 102
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 103
    .line 104
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v0

    .line 108
    :cond_2
    iget v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 109
    .line 110
    iget v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 111
    .line 112
    iget-wide v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 113
    .line 114
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$7:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 117
    .line 118
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 121
    .line 122
    iget-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 125
    .line 126
    iget-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v11, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 129
    .line 130
    iget-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v12, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 133
    .line 134
    iget-object v13, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v13, Lkotlin/jvm/internal/B;

    .line 137
    .line 138
    iget-object v14, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v14, LNj/G;

    .line 141
    .line 142
    iget-object v15, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v15, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 145
    .line 146
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    move-object/from16 v33, v14

    .line 150
    .line 151
    move-object v14, v3

    .line 152
    move-object/from16 v3, v33

    .line 153
    .line 154
    goto/16 :goto_e

    .line 155
    .line 156
    :cond_3
    iget v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 157
    .line 158
    iget v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 159
    .line 160
    iget-wide v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 161
    .line 162
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 165
    .line 166
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 169
    .line 170
    iget-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 173
    .line 174
    iget-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 177
    .line 178
    iget-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v12, Lkotlin/jvm/internal/B;

    .line 181
    .line 182
    iget-object v13, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v13, LNj/G;

    .line 185
    .line 186
    iget-object v14, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast v14, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 189
    .line 190
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    move-object v15, v14

    .line 194
    move-object v14, v3

    .line 195
    move-object v3, v15

    .line 196
    const/4 v15, 0x3

    .line 197
    goto/16 :goto_7

    .line 198
    .line 199
    :cond_4
    iget v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 200
    .line 201
    iget v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 202
    .line 203
    iget-wide v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 204
    .line 205
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 208
    .line 209
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 212
    .line 213
    iget-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 216
    .line 217
    iget-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 218
    .line 219
    check-cast v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 220
    .line 221
    iget-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v12, Lkotlin/jvm/internal/B;

    .line 224
    .line 225
    iget-object v13, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast v13, LNj/G;

    .line 228
    .line 229
    iget-object v14, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 230
    .line 231
    check-cast v14, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 232
    .line 233
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    move-object v15, v14

    .line 237
    move-object v14, v3

    .line 238
    move-object v3, v15

    .line 239
    const/4 v15, 0x2

    .line 240
    goto/16 :goto_4

    .line 241
    .line 242
    :cond_5
    iget v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 243
    .line 244
    iget v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 245
    .line 246
    iget-wide v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 247
    .line 248
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v5, LNj/N;

    .line 251
    .line 252
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 255
    .line 256
    iget-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 259
    .line 260
    iget-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 263
    .line 264
    iget-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v12, Lkotlin/jvm/internal/B;

    .line 267
    .line 268
    iget-object v13, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 269
    .line 270
    check-cast v13, LNj/G;

    .line 271
    .line 272
    iget-object v14, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v14, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 275
    .line 276
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    move-object/from16 v33, v14

    .line 280
    .line 281
    move-object v14, v3

    .line 282
    move-object/from16 v3, v33

    .line 283
    .line 284
    goto/16 :goto_3

    .line 285
    .line 286
    :cond_6
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    new-instance v1, Lkotlin/jvm/internal/B;

    .line 290
    .line 291
    invoke-direct {v1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 292
    .line 293
    .line 294
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 295
    .line 296
    .line 297
    move-result-wide v4

    .line 298
    iget-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 299
    .line 300
    const-string v8, "NA"

    .line 301
    .line 302
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v7

    .line 306
    if-nez v7, :cond_2d

    .line 307
    .line 308
    iget-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 309
    .line 310
    if-eqz v7, :cond_34

    .line 311
    .line 312
    array-length v8, v7

    .line 313
    move-object v12, v1

    .line 314
    move-wide v9, v4

    .line 315
    move-object v11, v7

    .line 316
    const/4 v4, 0x0

    .line 317
    move-object/from16 v1, p1

    .line 318
    .line 319
    :goto_1
    if-ge v4, v8, :cond_2c

    .line 320
    .line 321
    aget-object v5, v11, v4

    .line 322
    .line 323
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 324
    .line 325
    .line 326
    move-result-object v7

    .line 327
    if-eqz v7, :cond_7

    .line 328
    .line 329
    iget-object v13, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 330
    .line 331
    invoke-interface {v7, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v7

    .line 335
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 336
    .line 337
    goto :goto_2

    .line 338
    :cond_7
    move-object v7, v6

    .line 339
    :goto_2
    if-eqz v7, :cond_2b

    .line 340
    .line 341
    sget-object v13, LNj/Y;->a:LXj/c;

    .line 342
    .line 343
    sget-object v13, LXj/b;->b:LXj/b;

    .line 344
    .line 345
    new-instance v14, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1;

    .line 346
    .line 347
    invoke-direct {v14, v0, v5, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$2$libraryTracksDeferred$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 348
    .line 349
    .line 350
    const/4 v15, 0x2

    .line 351
    invoke-static {v1, v13, v6, v14, v15}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 352
    .line 353
    .line 354
    move-result-object v14

    .line 355
    move-object/from16 v17, v3

    .line 356
    .line 357
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1;

    .line 358
    .line 359
    invoke-direct {v3, v0, v5, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$2$catalogTracksDeferred$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 360
    .line 361
    .line 362
    invoke-static {v1, v13, v6, v3, v15}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    iput-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 367
    .line 368
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 369
    .line 370
    iput-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 371
    .line 372
    iput-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 373
    .line 374
    iput-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 375
    .line 376
    iput-object v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 377
    .line 378
    iput-object v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 379
    .line 380
    iput-object v6, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$7:Ljava/lang/Object;

    .line 381
    .line 382
    iput-wide v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 383
    .line 384
    iput v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 385
    .line 386
    iput v8, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 387
    .line 388
    const/4 v13, 0x1

    .line 389
    iput v13, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->label:I

    .line 390
    .line 391
    invoke-virtual {v14, v2}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v13

    .line 395
    sget-object v14, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 396
    .line 397
    move-object/from16 v14, v17

    .line 398
    .line 399
    if-ne v13, v14, :cond_8

    .line 400
    .line 401
    goto/16 :goto_10

    .line 402
    .line 403
    :cond_8
    move-object/from16 v33, v13

    .line 404
    .line 405
    move-object v13, v1

    .line 406
    move-object/from16 v1, v33

    .line 407
    .line 408
    move-object/from16 v33, v3

    .line 409
    .line 410
    move-object v3, v0

    .line 411
    move v0, v8

    .line 412
    move-object/from16 v34, v5

    .line 413
    .line 414
    move-object/from16 v5, v33

    .line 415
    .line 416
    move-wide/from16 v35, v9

    .line 417
    .line 418
    move-object/from16 v10, v34

    .line 419
    .line 420
    move-object v9, v7

    .line 421
    move-wide/from16 v7, v35

    .line 422
    .line 423
    :goto_3
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 424
    .line 425
    iput-object v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 426
    .line 427
    iput-object v13, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 428
    .line 429
    iput-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 430
    .line 431
    iput-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 432
    .line 433
    iput-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 434
    .line 435
    iput-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 436
    .line 437
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 438
    .line 439
    iput-wide v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 440
    .line 441
    iput v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 442
    .line 443
    iput v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 444
    .line 445
    const/4 v15, 0x2

    .line 446
    iput v15, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->label:I

    .line 447
    .line 448
    invoke-interface {v5, v2}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v5

    .line 452
    if-ne v5, v14, :cond_9

    .line 453
    .line 454
    goto/16 :goto_10

    .line 455
    .line 456
    :cond_9
    move-object/from16 v33, v5

    .line 457
    .line 458
    move-object v5, v1

    .line 459
    move-object/from16 v1, v33

    .line 460
    .line 461
    :goto_4
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 462
    .line 463
    if-nez v5, :cond_10

    .line 464
    .line 465
    if-eqz v1, :cond_a

    .line 466
    .line 467
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    goto :goto_5

    .line 472
    :cond_a
    move-object v5, v6

    .line 473
    :goto_5
    invoke-static {v5}, LC9/G;->v([Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 474
    .line 475
    .line 476
    move-result-object v5

    .line 477
    if-eqz v1, :cond_b

    .line 478
    .line 479
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 480
    .line 481
    .line 482
    move-result-object v15

    .line 483
    if-eqz v15, :cond_b

    .line 484
    .line 485
    array-length v15, v15

    .line 486
    new-instance v6, Ljava/lang/Integer;

    .line 487
    .line 488
    invoke-direct {v6, v15}, Ljava/lang/Integer;-><init>(I)V

    .line 489
    .line 490
    .line 491
    :cond_b
    new-instance v6, Ljava/util/ArrayList;

    .line 492
    .line 493
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 494
    .line 495
    .line 496
    const/16 v15, 0x19

    .line 497
    .line 498
    invoke-static {v5, v15}, Lbi/v;->S(Ljava/lang/Iterable;I)Ljava/util/ArrayList;

    .line 499
    .line 500
    .line 501
    move-result-object v5

    .line 502
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 503
    .line 504
    .line 505
    move-result-object v5

    .line 506
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 507
    .line 508
    .line 509
    move-result v15

    .line 510
    if-eqz v15, :cond_c

    .line 511
    .line 512
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v15

    .line 516
    check-cast v15, Ljava/util/List;

    .line 517
    .line 518
    invoke-static {v13, v15}, LC9/e;->d(LNj/G;Ljava/util/List;)LNj/O;

    .line 519
    .line 520
    .line 521
    move-result-object v15

    .line 522
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    goto :goto_6

    .line 526
    :cond_c
    iput-object v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 527
    .line 528
    iput-object v13, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 529
    .line 530
    iput-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 531
    .line 532
    iput-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 533
    .line 534
    iput-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 535
    .line 536
    iput-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 537
    .line 538
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 539
    .line 540
    iput-wide v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 541
    .line 542
    iput v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 543
    .line 544
    iput v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 545
    .line 546
    const/4 v15, 0x3

    .line 547
    iput v15, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->label:I

    .line 548
    .line 549
    invoke-static {v6, v2}, LC9/E;->b(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v5

    .line 553
    if-ne v5, v14, :cond_d

    .line 554
    .line 555
    goto/16 :goto_10

    .line 556
    .line 557
    :cond_d
    move-object/from16 v33, v5

    .line 558
    .line 559
    move-object v5, v1

    .line 560
    move-object/from16 v1, v33

    .line 561
    .line 562
    :goto_7
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 563
    .line 564
    new-instance v18, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 565
    .line 566
    if-eqz v1, :cond_e

    .line 567
    .line 568
    iget-object v6, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 569
    .line 570
    move-object/from16 v24, v6

    .line 571
    .line 572
    goto :goto_8

    .line 573
    :cond_e
    const/16 v24, 0x0

    .line 574
    .line 575
    :goto_8
    if-eqz v1, :cond_f

    .line 576
    .line 577
    iget-object v1, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->idsToIndex:Ljava/util/Map;

    .line 578
    .line 579
    move-object/from16 v25, v1

    .line 580
    .line 581
    goto :goto_9

    .line 582
    :cond_f
    const/16 v25, 0x0

    .line 583
    .line 584
    :goto_9
    const/16 v27, 0x0

    .line 585
    .line 586
    const/16 v28, 0x0

    .line 587
    .line 588
    const/16 v19, 0x0

    .line 589
    .line 590
    const/16 v20, 0x0

    .line 591
    .line 592
    const/16 v21, 0x0

    .line 593
    .line 594
    const/16 v22, 0x0

    .line 595
    .line 596
    const/16 v23, 0x0

    .line 597
    .line 598
    const/16 v26, 0x0

    .line 599
    .line 600
    const/16 v29, 0x39f

    .line 601
    .line 602
    const/16 v30, 0x0

    .line 603
    .line 604
    invoke-direct/range {v18 .. v30}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 605
    .line 606
    .line 607
    move-object v1, v5

    .line 608
    move-object v5, v3

    .line 609
    move-object/from16 v3, v18

    .line 610
    .line 611
    :goto_a
    move-object/from16 v33, v11

    .line 612
    .line 613
    move-object v11, v9

    .line 614
    move-object v9, v12

    .line 615
    move-wide/from16 v34, v7

    .line 616
    .line 617
    move-object v7, v10

    .line 618
    move-object/from16 v8, v33

    .line 619
    .line 620
    move-object v10, v13

    .line 621
    move-wide/from16 v12, v34

    .line 622
    .line 623
    goto :goto_b

    .line 624
    :cond_10
    const/4 v15, 0x3

    .line 625
    move-object/from16 v33, v5

    .line 626
    .line 627
    move-object v5, v3

    .line 628
    move-object/from16 v3, v33

    .line 629
    .line 630
    goto :goto_a

    .line 631
    :goto_b
    iget-object v6, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    .line 632
    .line 633
    invoke-static {v6}, LC9/E;->c(Ljava/util/Set;)Z

    .line 634
    .line 635
    .line 636
    move-result v6

    .line 637
    if-eqz v6, :cond_14

    .line 638
    .line 639
    iget-object v6, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 640
    .line 641
    if-nez v1, :cond_11

    .line 642
    .line 643
    new-instance v18, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 644
    .line 645
    const/16 v27, 0x0

    .line 646
    .line 647
    const/16 v28, 0x0

    .line 648
    .line 649
    const/16 v19, 0x0

    .line 650
    .line 651
    const/16 v20, 0x0

    .line 652
    .line 653
    const/16 v21, 0x0

    .line 654
    .line 655
    const/16 v22, 0x0

    .line 656
    .line 657
    const/16 v23, 0x0

    .line 658
    .line 659
    const/16 v24, 0x0

    .line 660
    .line 661
    const/16 v25, 0x0

    .line 662
    .line 663
    const/16 v26, 0x0

    .line 664
    .line 665
    const/16 v29, 0x3ff

    .line 666
    .line 667
    const/16 v30, 0x0

    .line 668
    .line 669
    invoke-direct/range {v18 .. v30}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 670
    .line 671
    .line 672
    move-object/from16 v15, v18

    .line 673
    .line 674
    :goto_c
    move-object/from16 v18, v14

    .line 675
    .line 676
    goto :goto_d

    .line 677
    :cond_11
    move-object v15, v1

    .line 678
    goto :goto_c

    .line 679
    :goto_d
    new-instance v14, Lkotlin/Pair;

    .line 680
    .line 681
    invoke-direct {v14, v6, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 682
    .line 683
    .line 684
    invoke-static {v14}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 685
    .line 686
    .line 687
    move-result-object v6

    .line 688
    iget-object v14, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 689
    .line 690
    new-instance v15, Lkotlin/Pair;

    .line 691
    .line 692
    invoke-direct {v15, v14, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 693
    .line 694
    .line 695
    invoke-static {v15}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 696
    .line 697
    .line 698
    move-result-object v14

    .line 699
    iput-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 700
    .line 701
    iput-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 702
    .line 703
    iput-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 704
    .line 705
    iput-object v8, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 706
    .line 707
    iput-object v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 708
    .line 709
    iput-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 710
    .line 711
    iput-object v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 712
    .line 713
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$7:Ljava/lang/Object;

    .line 714
    .line 715
    iput-wide v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 716
    .line 717
    iput v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 718
    .line 719
    iput v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 720
    .line 721
    const/4 v15, 0x4

    .line 722
    iput v15, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->label:I

    .line 723
    .line 724
    sget-object v15, Lbi/z;->a:Lbi/z;

    .line 725
    .line 726
    move/from16 v19, v0

    .line 727
    .line 728
    const/4 v0, 0x0

    .line 729
    invoke-static {v6, v14, v15, v0, v2}, LC9/E;->t(Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;LC9/k;Lgi/c;)Ljava/lang/Object;

    .line 730
    .line 731
    .line 732
    move-result-object v6

    .line 733
    move-object/from16 v14, v18

    .line 734
    .line 735
    if-ne v6, v14, :cond_12

    .line 736
    .line 737
    goto :goto_10

    .line 738
    :cond_12
    move-object v15, v5

    .line 739
    move/from16 v0, v19

    .line 740
    .line 741
    move-object v5, v1

    .line 742
    move-object v1, v6

    .line 743
    move-object/from16 v33, v9

    .line 744
    .line 745
    move-object v9, v3

    .line 746
    move-object v3, v10

    .line 747
    move-object v10, v11

    .line 748
    move-object v11, v7

    .line 749
    move-wide/from16 v34, v12

    .line 750
    .line 751
    move-object v12, v8

    .line 752
    move-object/from16 v13, v33

    .line 753
    .line 754
    move-wide/from16 v7, v34

    .line 755
    .line 756
    :goto_e
    check-cast v1, Ljava/util/Map;

    .line 757
    .line 758
    if-eqz v1, :cond_13

    .line 759
    .line 760
    iget-object v6, v15, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 761
    .line 762
    invoke-interface {v1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    move-result-object v1

    .line 766
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 767
    .line 768
    move-wide/from16 v33, v7

    .line 769
    .line 770
    move v8, v0

    .line 771
    move-object v0, v1

    .line 772
    move-object v1, v12

    .line 773
    move-object v7, v13

    .line 774
    :goto_f
    move-wide/from16 v12, v33

    .line 775
    .line 776
    goto :goto_12

    .line 777
    :cond_13
    move-object v1, v12

    .line 778
    move-wide/from16 v33, v7

    .line 779
    .line 780
    move v8, v0

    .line 781
    move-object v7, v13

    .line 782
    const/4 v0, 0x0

    .line 783
    goto :goto_f

    .line 784
    :cond_14
    move/from16 v19, v0

    .line 785
    .line 786
    iput-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$0:Ljava/lang/Object;

    .line 787
    .line 788
    iput-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$1:Ljava/lang/Object;

    .line 789
    .line 790
    iput-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$2:Ljava/lang/Object;

    .line 791
    .line 792
    iput-object v8, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$3:Ljava/lang/Object;

    .line 793
    .line 794
    iput-object v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$4:Ljava/lang/Object;

    .line 795
    .line 796
    iput-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$5:Ljava/lang/Object;

    .line 797
    .line 798
    iput-object v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$6:Ljava/lang/Object;

    .line 799
    .line 800
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->L$7:Ljava/lang/Object;

    .line 801
    .line 802
    iput-wide v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->J$0:J

    .line 803
    .line 804
    iput v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$0:I

    .line 805
    .line 806
    iput v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->I$1:I

    .line 807
    .line 808
    const/4 v6, 0x5

    .line 809
    iput v6, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageInternal$1;->label:I

    .line 810
    .line 811
    invoke-static {v1, v3, v2}, LC9/E;->p(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lgi/c;)Ljava/io/Serializable;

    .line 812
    .line 813
    .line 814
    move-result-object v15

    .line 815
    if-ne v15, v14, :cond_15

    .line 816
    .line 817
    :goto_10
    return-object v14

    .line 818
    :cond_15
    move-object/from16 v33, v3

    .line 819
    .line 820
    move-object v3, v1

    .line 821
    move-object v1, v15

    .line 822
    move-object/from16 v15, v33

    .line 823
    .line 824
    :goto_11
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 825
    .line 826
    move-object/from16 v33, v8

    .line 827
    .line 828
    move v8, v0

    .line 829
    move-object v0, v1

    .line 830
    move-object/from16 v1, v33

    .line 831
    .line 832
    move-object/from16 v33, v5

    .line 833
    .line 834
    move-object v5, v3

    .line 835
    move-object v3, v10

    .line 836
    move-object v10, v11

    .line 837
    move-object v11, v7

    .line 838
    move-object v7, v9

    .line 839
    move-object v9, v15

    .line 840
    move-object/from16 v15, v33

    .line 841
    .line 842
    :goto_12
    iget-boolean v6, v7, Lkotlin/jvm/internal/B;->a:Z

    .line 843
    .line 844
    if-nez v6, :cond_17

    .line 845
    .line 846
    if-eqz v0, :cond_16

    .line 847
    .line 848
    const/4 v6, 0x1

    .line 849
    goto :goto_13

    .line 850
    :cond_16
    const/4 v6, 0x0

    .line 851
    :goto_13
    iput-boolean v6, v7, Lkotlin/jvm/internal/B;->a:Z

    .line 852
    .line 853
    :cond_17
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 854
    .line 855
    .line 856
    move-result-object v6

    .line 857
    if-eqz v6, :cond_18

    .line 858
    .line 859
    invoke-static {v6}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 860
    .line 861
    .line 862
    move-result-object v6

    .line 863
    goto :goto_14

    .line 864
    :cond_18
    const/4 v6, 0x0

    .line 865
    :goto_14
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 866
    .line 867
    .line 868
    move-result-object v10

    .line 869
    if-eqz v10, :cond_19

    .line 870
    .line 871
    invoke-static {v10}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 872
    .line 873
    .line 874
    move-result-object v10

    .line 875
    goto :goto_15

    .line 876
    :cond_19
    const/4 v10, 0x0

    .line 877
    :goto_15
    if-eqz v6, :cond_1a

    .line 878
    .line 879
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 880
    .line 881
    .line 882
    move-result v18

    .line 883
    goto :goto_16

    .line 884
    :cond_1a
    const/16 v18, 0x0

    .line 885
    .line 886
    :goto_16
    if-eqz v6, :cond_1d

    .line 887
    .line 888
    if-eqz v0, :cond_1b

    .line 889
    .line 890
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 891
    .line 892
    .line 893
    move-result-object v19

    .line 894
    if-nez v19, :cond_1c

    .line 895
    .line 896
    :cond_1b
    move-object/from16 p0, v0

    .line 897
    .line 898
    move-object/from16 p1, v1

    .line 899
    .line 900
    const/4 v0, 0x0

    .line 901
    goto :goto_17

    .line 902
    :cond_1c
    move-object/from16 p0, v0

    .line 903
    .line 904
    move-object/from16 p1, v1

    .line 905
    .line 906
    move-object/from16 v1, v19

    .line 907
    .line 908
    goto :goto_18

    .line 909
    :goto_17
    new-array v1, v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 910
    .line 911
    :goto_18
    invoke-static {v6, v1}, Lbi/s;->E(Ljava/util/Collection;[Ljava/lang/Object;)V

    .line 912
    .line 913
    .line 914
    goto :goto_19

    .line 915
    :cond_1d
    move-object/from16 p0, v0

    .line 916
    .line 917
    move-object/from16 p1, v1

    .line 918
    .line 919
    :goto_19
    if-eqz p0, :cond_1e

    .line 920
    .line 921
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 922
    .line 923
    .line 924
    move-result-object v0

    .line 925
    goto :goto_1a

    .line 926
    :cond_1e
    const/4 v0, 0x0

    .line 927
    :goto_1a
    if-eqz v0, :cond_26

    .line 928
    .line 929
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 930
    .line 931
    .line 932
    move-result v0

    .line 933
    if-eqz v0, :cond_1f

    .line 934
    .line 935
    goto/16 :goto_21

    .line 936
    .line 937
    :cond_1f
    if-eqz p0, :cond_20

    .line 938
    .line 939
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 940
    .line 941
    .line 942
    move-result-object v0

    .line 943
    goto :goto_1b

    .line 944
    :cond_20
    const/4 v0, 0x0

    .line 945
    :goto_1b
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 946
    .line 947
    .line 948
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 949
    .line 950
    .line 951
    move-result-object v0

    .line 952
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 953
    .line 954
    .line 955
    move-result-object v0

    .line 956
    :goto_1c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 957
    .line 958
    .line 959
    move-result v1

    .line 960
    if-eqz v1, :cond_26

    .line 961
    .line 962
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 963
    .line 964
    .line 965
    move-result-object v1

    .line 966
    check-cast v1, Ljava/util/Map$Entry;

    .line 967
    .line 968
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 969
    .line 970
    .line 971
    move-result-object v19

    .line 972
    move-object/from16 p0, v0

    .line 973
    .line 974
    move-object/from16 v0, v19

    .line 975
    .line 976
    check-cast v0, Ljava/lang/String;

    .line 977
    .line 978
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 979
    .line 980
    .line 981
    move-result-object v1

    .line 982
    check-cast v1, Ljava/util/Set;

    .line 983
    .line 984
    check-cast v1, Ljava/lang/Iterable;

    .line 985
    .line 986
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 987
    .line 988
    .line 989
    move-result-object v1

    .line 990
    :goto_1d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 991
    .line 992
    .line 993
    move-result v19

    .line 994
    if-eqz v19, :cond_25

    .line 995
    .line 996
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 997
    .line 998
    .line 999
    move-result-object v19

    .line 1000
    check-cast v19, Ljava/lang/Number;

    .line 1001
    .line 1002
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Number;->intValue()I

    .line 1003
    .line 1004
    .line 1005
    move-result v19

    .line 1006
    if-eqz v10, :cond_21

    .line 1007
    .line 1008
    invoke-interface {v10, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v20

    .line 1012
    check-cast v20, Ljava/util/Set;

    .line 1013
    .line 1014
    move-object/from16 v33, v20

    .line 1015
    .line 1016
    move-object/from16 v20, v1

    .line 1017
    .line 1018
    move-object/from16 v1, v33

    .line 1019
    .line 1020
    goto :goto_1e

    .line 1021
    :cond_21
    move-object/from16 v20, v1

    .line 1022
    .line 1023
    const/4 v1, 0x0

    .line 1024
    :goto_1e
    move-object/from16 v21, v1

    .line 1025
    .line 1026
    check-cast v21, Ljava/util/Collection;

    .line 1027
    .line 1028
    if-eqz v21, :cond_22

    .line 1029
    .line 1030
    invoke-interface/range {v21 .. v21}, Ljava/util/Collection;->isEmpty()Z

    .line 1031
    .line 1032
    .line 1033
    move-result v21

    .line 1034
    if-eqz v21, :cond_23

    .line 1035
    .line 1036
    :cond_22
    move-object/from16 v31, v2

    .line 1037
    .line 1038
    move-object/from16 v32, v3

    .line 1039
    .line 1040
    goto :goto_1f

    .line 1041
    :cond_23
    move-object/from16 v31, v2

    .line 1042
    .line 1043
    add-int v2, v19, v18

    .line 1044
    .line 1045
    move-object/from16 v32, v3

    .line 1046
    .line 1047
    new-instance v3, Ljava/lang/Integer;

    .line 1048
    .line 1049
    invoke-direct {v3, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 1050
    .line 1051
    .line 1052
    invoke-interface {v1, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 1053
    .line 1054
    .line 1055
    goto :goto_20

    .line 1056
    :goto_1f
    if-eqz v10, :cond_24

    .line 1057
    .line 1058
    add-int v1, v19, v18

    .line 1059
    .line 1060
    new-instance v2, Ljava/lang/Integer;

    .line 1061
    .line 1062
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 1063
    .line 1064
    .line 1065
    filled-new-array {v2}, [Ljava/lang/Integer;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v1

    .line 1069
    invoke-static {v1}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v1

    .line 1073
    invoke-interface {v10, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1074
    .line 1075
    .line 1076
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1077
    .line 1078
    :cond_24
    :goto_20
    move-object/from16 v1, v20

    .line 1079
    .line 1080
    move-object/from16 v2, v31

    .line 1081
    .line 1082
    move-object/from16 v3, v32

    .line 1083
    .line 1084
    goto :goto_1d

    .line 1085
    :cond_25
    move-object/from16 v0, p0

    .line 1086
    .line 1087
    goto/16 :goto_1c

    .line 1088
    .line 1089
    :cond_26
    :goto_21
    move-object/from16 v31, v2

    .line 1090
    .line 1091
    move-object/from16 v32, v3

    .line 1092
    .line 1093
    const/4 v3, 0x0

    .line 1094
    if-eqz v6, :cond_27

    .line 1095
    .line 1096
    new-array v0, v3, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1097
    .line 1098
    invoke-interface {v6, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v0

    .line 1102
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1103
    .line 1104
    move-object/from16 v24, v0

    .line 1105
    .line 1106
    goto :goto_22

    .line 1107
    :cond_27
    const/16 v24, 0x0

    .line 1108
    .line 1109
    :goto_22
    if-eqz v5, :cond_28

    .line 1110
    .line 1111
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 1112
    .line 1113
    .line 1114
    move-result-object v0

    .line 1115
    move-object/from16 v20, v0

    .line 1116
    .line 1117
    goto :goto_23

    .line 1118
    :cond_28
    const/16 v20, 0x0

    .line 1119
    .line 1120
    :goto_23
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getPage()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v26

    .line 1124
    new-instance v18, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1125
    .line 1126
    const/16 v27, 0x0

    .line 1127
    .line 1128
    const/16 v28, 0x0

    .line 1129
    .line 1130
    const/16 v19, 0x0

    .line 1131
    .line 1132
    const/16 v21, 0x0

    .line 1133
    .line 1134
    const/16 v22, 0x0

    .line 1135
    .line 1136
    const/16 v23, 0x0

    .line 1137
    .line 1138
    const/16 v29, 0x31d

    .line 1139
    .line 1140
    const/16 v30, 0x0

    .line 1141
    .line 1142
    move-object/from16 v25, v10

    .line 1143
    .line 1144
    invoke-direct/range {v18 .. v30}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 1145
    .line 1146
    .line 1147
    move-object/from16 v0, v18

    .line 1148
    .line 1149
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v1

    .line 1153
    if-eqz v1, :cond_29

    .line 1154
    .line 1155
    invoke-static {v1}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v1

    .line 1159
    goto :goto_24

    .line 1160
    :cond_29
    const/4 v1, 0x0

    .line 1161
    :goto_24
    if-eqz v1, :cond_2a

    .line 1162
    .line 1163
    iget-object v2, v15, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 1164
    .line 1165
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1166
    .line 1167
    .line 1168
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1169
    .line 1170
    :cond_2a
    invoke-virtual {v11, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setRelationships(Ljava/util/Map;)V

    .line 1171
    .line 1172
    .line 1173
    move-object/from16 v11, p1

    .line 1174
    .line 1175
    move-wide v9, v12

    .line 1176
    move-object v0, v15

    .line 1177
    move-object/from16 v2, v31

    .line 1178
    .line 1179
    move-object/from16 v1, v32

    .line 1180
    .line 1181
    move-object v12, v7

    .line 1182
    :goto_25
    const/16 v16, 0x1

    .line 1183
    .line 1184
    goto :goto_26

    .line 1185
    :cond_2b
    move-object v14, v3

    .line 1186
    const/4 v3, 0x0

    .line 1187
    goto :goto_25

    .line 1188
    :goto_26
    add-int/lit8 v4, v4, 0x1

    .line 1189
    .line 1190
    move-object v3, v14

    .line 1191
    const/4 v6, 0x0

    .line 1192
    goto/16 :goto_1

    .line 1193
    .line 1194
    :cond_2c
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1195
    .line 1196
    move-object v1, v12

    .line 1197
    goto/16 :goto_2b

    .line 1198
    .line 1199
    :cond_2d
    const/4 v3, 0x0

    .line 1200
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 1201
    .line 1202
    iget-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaPageNoRelationship:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 1203
    .line 1204
    if-eqz v4, :cond_2e

    .line 1205
    .line 1206
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getOffset()I

    .line 1207
    .line 1208
    .line 1209
    move-result v11

    .line 1210
    goto :goto_27

    .line 1211
    :cond_2e
    move v11, v3

    .line 1212
    :goto_27
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaPageNoRelationship:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 1213
    .line 1214
    const/16 v4, 0x64

    .line 1215
    .line 1216
    if-eqz v3, :cond_2f

    .line 1217
    .line 1218
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getLimit()I

    .line 1219
    .line 1220
    .line 1221
    move-result v3

    .line 1222
    goto :goto_28

    .line 1223
    :cond_2f
    move v3, v4

    .line 1224
    :goto_28
    add-int/2addr v11, v3

    .line 1225
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaPageNoRelationship:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 1226
    .line 1227
    if-eqz v3, :cond_30

    .line 1228
    .line 1229
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->getLimit()I

    .line 1230
    .line 1231
    .line 1232
    move-result v4

    .line 1233
    :cond_30
    invoke-direct {v2, v11, v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

    .line 1234
    .line 1235
    .line 1236
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaPageNoRelationship:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 1237
    .line 1238
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 1239
    .line 1240
    if-eqz v3, :cond_32

    .line 1241
    .line 1242
    invoke-static {v3, v2}, LC9/G;->q(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v2

    .line 1246
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1247
    .line 1248
    if-eqz v3, :cond_31

    .line 1249
    .line 1250
    invoke-static {v3, v2}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v2

    .line 1254
    check-cast v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1255
    .line 1256
    goto :goto_29

    .line 1257
    :cond_31
    const/4 v2, 0x0

    .line 1258
    :goto_29
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1259
    .line 1260
    const/4 v3, 0x0

    .line 1261
    invoke-static {v2, v3}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v2

    .line 1265
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->idsToIndex:Ljava/util/Map;

    .line 1266
    .line 1267
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1268
    .line 1269
    goto :goto_2a

    .line 1270
    :cond_32
    const-string v2, "MediaApiResponse"

    .line 1271
    .line 1272
    const-string v3, " queryResults are null "

    .line 1273
    .line 1274
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1275
    .line 1276
    .line 1277
    move-result v2

    .line 1278
    invoke-static {v2}, LNj/K;->c(I)V

    .line 1279
    .line 1280
    .line 1281
    :goto_2a
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1282
    .line 1283
    if-eqz v0, :cond_33

    .line 1284
    .line 1285
    invoke-static {v0}, Lbi/n;->Q([Ljava/lang/Object;)Ljava/lang/Object;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v0

    .line 1289
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1290
    .line 1291
    if-eqz v0, :cond_33

    .line 1292
    .line 1293
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v0

    .line 1297
    if-eqz v0, :cond_33

    .line 1298
    .line 1299
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v0

    .line 1303
    if-eqz v0, :cond_33

    .line 1304
    .line 1305
    check-cast v0, Ljava/lang/Iterable;

    .line 1306
    .line 1307
    invoke-static {v0}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 1308
    .line 1309
    .line 1310
    move-result-object v0

    .line 1311
    check-cast v0, Ljava/util/Map$Entry;

    .line 1312
    .line 1313
    if-eqz v0, :cond_33

    .line 1314
    .line 1315
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v0

    .line 1319
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1320
    .line 1321
    if-eqz v0, :cond_33

    .line 1322
    .line 1323
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v0

    .line 1327
    if-eqz v0, :cond_33

    .line 1328
    .line 1329
    array-length v0, v0

    .line 1330
    new-instance v2, Ljava/lang/Integer;

    .line 1331
    .line 1332
    invoke-direct {v2, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 1333
    .line 1334
    .line 1335
    :cond_33
    const/4 v13, 0x1

    .line 1336
    iput-boolean v13, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 1337
    .line 1338
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1339
    .line 1340
    :cond_34
    :goto_2b
    iget-boolean v0, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 1341
    .line 1342
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1343
    .line 1344
    .line 1345
    iget-boolean v0, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 1346
    .line 1347
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v0

    .line 1351
    return-object v0
.end method

.method private final sendPaginationStateEvent(LA9/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    aget-object v0, v0, v1

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const-string v1, "tracks"

    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaApiResponseEventLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    new-instance v0, LA9/a;

    .line 35
    .line 36
    invoke-direct {v0, p1}, LA9/a;-><init>(LA9/b;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->queryCmdStatus:Ljava/lang/Integer;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/J;->a:Lfk/J;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->queryCmdStatus:Ljava/lang/Integer;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    const/4 v1, 0x1

    .line 34
    aget-object v2, v0, v1

    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    .line 37
    .line 38
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mergeStrategy:Ljava/util/Set;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    const/4 v1, 0x2

    .line 53
    aget-object v2, v0, v1

    .line 54
    .line 55
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mergeStrategy:Ljava/util/Set;

    .line 56
    .line 57
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 68
    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    :goto_3
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 74
    .line 75
    const/4 v3, 0x3

    .line 76
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_8

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 87
    .line 88
    if-eqz v1, :cond_9

    .line 89
    .line 90
    :goto_4
    const/4 v1, 0x4

    .line 91
    aget-object v2, v0, v1

    .line 92
    .line 93
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_a

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->next:Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v1, :cond_b

    .line 108
    .line 109
    :goto_5
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 110
    .line 111
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->next:Ljava/lang/String;

    .line 112
    .line 113
    const/4 v3, 0x5

    .line 114
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_c

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->idsToIndex:Ljava/util/Map;

    .line 125
    .line 126
    if-eqz v1, :cond_d

    .line 127
    .line 128
    :goto_6
    const/4 v1, 0x6

    .line 129
    aget-object v2, v0, v1

    .line 130
    .line 131
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->idsToIndex:Ljava/util/Map;

    .line 132
    .line 133
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_e

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 144
    .line 145
    if-eqz v1, :cond_f

    .line 146
    .line 147
    :goto_7
    const/4 v1, 0x7

    .line 148
    aget-object v0, v0, v1

    .line 149
    .line 150
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 151
    .line 152
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_10

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->expiration:Ljava/lang/Long;

    .line 163
    .line 164
    if-eqz v0, :cond_11

    .line 165
    .line 166
    :goto_8
    sget-object v0, Lfk/S;->a:Lfk/S;

    .line 167
    .line 168
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->expiration:Ljava/lang/Long;

    .line 169
    .line 170
    const/16 v2, 0x8

    .line 171
    .line 172
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_12

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 183
    .line 184
    if-eqz v0, :cond_13

    .line 185
    .line 186
    :goto_9
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 187
    .line 188
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 189
    .line 190
    const/16 v2, 0x9

    .line 191
    .line 192
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_14

    .line 200
    .line 201
    goto :goto_a

    .line 202
    :cond_14
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->fromCache:Ljava/lang/Boolean;

    .line 203
    .line 204
    if-eqz v0, :cond_15

    .line 205
    .line 206
    :goto_a
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 207
    .line 208
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->fromCache:Ljava/lang/Boolean;

    .line 209
    .line 210
    const/16 v2, 0xa

    .line 211
    .line 212
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :cond_15
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_16

    .line 220
    .line 221
    goto :goto_b

    .line 222
    :cond_16
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;

    .line 223
    .line 224
    if-eqz v0, :cond_17

    .line 225
    .line 226
    :goto_b
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$$serializer;

    .line 227
    .line 228
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;

    .line 229
    .line 230
    const/16 v2, 0xb

    .line 231
    .line 232
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_17
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_18

    .line 240
    .line 241
    goto :goto_c

    .line 242
    :cond_18
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->attributes:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    .line 243
    .line 244
    if-eqz v0, :cond_19

    .line 245
    .line 246
    :goto_c
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes$$serializer;

    .line 247
    .line 248
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->attributes:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    .line 249
    .line 250
    const/16 v1, 0xc

    .line 251
    .line 252
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    :cond_19
    return-void
.end method


# virtual methods
.method public final getAttributes()Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->attributes:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrors()[Lcom/apple/android/music/mediaapi/models/Error;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExpiration()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->expiration:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFromCache()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->fromCache:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHttpStatusCode()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIdsToIndex()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryQueryResult()Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaApiResponseEventLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "LA9/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaApiResponseEventLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMediaPageNoRelationship()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaPageNoRelationship:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMergeStrategy()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mergeStrategy:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNext()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->next:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getQueryCmdStatus()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->queryCmdStatus:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRelationshipName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResults()Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSources()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSvQueryResults()Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasAdditionalPages()Z
    .locals 9

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 5
    .line 6
    const-string v1, "NA"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_8

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_9

    .line 18
    .line 19
    array-length v2, v0

    .line 20
    move v3, v1

    .line 21
    move v4, v3

    .line 22
    :goto_0
    if-ge v3, v2, :cond_7

    .line 23
    .line 24
    aget-object v5, v0, v3

    .line 25
    .line 26
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    const/4 v6, 0x0

    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    iget-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 34
    .line 35
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    move-object v5, v6

    .line 43
    :goto_1
    if-eqz v5, :cond_1

    .line 44
    .line 45
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getPage()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    goto :goto_2

    .line 50
    :cond_1
    move-object v7, v6

    .line 51
    :goto_2
    if-nez v7, :cond_2

    .line 52
    .line 53
    if-eqz v5, :cond_2

    .line 54
    .line 55
    new-instance v7, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 56
    .line 57
    const/4 v8, 0x3

    .line 58
    invoke-direct {v7, v1, v1, v8, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(IIILkotlin/jvm/internal/g;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v5, v7}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setPage(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    if-eqz v5, :cond_6

    .line 65
    .line 66
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    .line 67
    .line 68
    const/4 v7, 0x1

    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    const/4 v8, 0x2

    .line 72
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    invoke-interface {v6, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-ne v6, v7, :cond_3

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 84
    .line 85
    if-eqz v6, :cond_4

    .line 86
    .line 87
    :goto_3
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getPage()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    if-eqz v6, :cond_4

    .line 92
    .line 93
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getPage()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-direct {p0, v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->hasMorePages(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    :cond_4
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    .line 102
    .line 103
    if-eqz v6, :cond_6

    .line 104
    .line 105
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    invoke-interface {v6, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    if-ne v6, v7, :cond_6

    .line 114
    .line 115
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    if-eqz v6, :cond_6

    .line 120
    .line 121
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-nez v6, :cond_5

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_5
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move v4, v7

    .line 132
    :cond_6
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_7
    move v1, v4

    .line 136
    goto :goto_5

    .line 137
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaPageNoRelationship:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 138
    .line 139
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->hasMorePages(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    :cond_9
    :goto_5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 144
    .line 145
    .line 146
    return v1
.end method

.method public final isCommandCompleted()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->queryCmdStatus:Ljava/lang/Integer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->queryCmdStatus:Ljava/lang/Integer;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    const/4 v0, -0x1

    .line 22
    if-ne p0, v0, :cond_2

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :cond_3
    :goto_2
    const/4 p0, 0x1

    .line 28
    return p0
.end method

.method public final isExpired()Z
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->expiration:Ljava/lang/Long;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-wide v0, 0x7fffffffffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-static {}, LC9/G;->e()J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    cmp-long p0, v0, v2

    .line 20
    .line 21
    if-gez p0, :cond_1

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final loadAll(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;

    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;

    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->result:Ljava/lang/Object;

    .line 1
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->label:I

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$4:Ljava/lang/Object;

    check-cast p0, Ljava/lang/String;

    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$3:Ljava/lang/Object;

    check-cast p0, Lkotlin/jvm/internal/B;

    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$2:Ljava/lang/Object;

    check-cast p1, Lkotlin/jvm/internal/D;

    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$1:Ljava/lang/Object;

    check-cast v2, LNj/G;

    iget-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$0:Ljava/lang/Object;

    check-cast v6, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    move-object v9, v6

    move-object v6, p0

    move-object p0, v9

    move-object v9, v0

    move-object v0, p1

    move-object p1, v2

    move-object v2, v9

    goto/16 :goto_4

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$4:Ljava/lang/Object;

    check-cast p0, LPj/h;

    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$3:Ljava/lang/Object;

    check-cast p1, Lkotlin/jvm/internal/B;

    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$2:Ljava/lang/Object;

    check-cast v2, Lkotlin/jvm/internal/D;

    iget-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$1:Ljava/lang/Object;

    check-cast v6, LNj/G;

    iget-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$0:Ljava/lang/Object;

    check-cast v7, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    move-object p2, v2

    goto :goto_2

    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    new-instance p2, Lkotlin/jvm/internal/D;

    invoke-direct {p2}, Lkotlin/jvm/internal/D;-><init>()V

    .line 4
    new-instance v2, Lkotlin/jvm/internal/B;

    invoke-direct {v2}, Lkotlin/jvm/internal/B;-><init>()V

    iput-boolean v5, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 5
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->hasAdditionalPages()Z

    move-result v6

    if-eqz v6, :cond_8

    const/4 v6, 0x0

    const/4 v7, 0x7

    .line 6
    invoke-static {v4, v7, v6}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object v7

    .line 7
    new-instance v8, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$2;

    invoke-direct {v8, p2, v7, v2, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$2;-><init>(Lkotlin/jvm/internal/D;LPj/h;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V

    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$2:Ljava/lang/Object;

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$3:Ljava/lang/Object;

    iput-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$4:Ljava/lang/Object;

    iput v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->label:I

    invoke-virtual {p0, p1, v8, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->loadNextPageAsync(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v1, :cond_4

    goto :goto_3

    :cond_4
    move-object v6, v7

    move-object v7, p0

    move-object p0, v6

    move-object v6, p1

    move-object p1, v2

    .line 8
    :goto_2
    iput-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$0:Ljava/lang/Object;

    iput-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$2:Ljava/lang/Object;

    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$3:Ljava/lang/Object;

    const-string v2, "MediaApiResponse"

    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->L$4:Ljava/lang/Object;

    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$1;->label:I

    invoke-interface {p0, v0}, LPj/v;->F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_5

    :goto_3
    return-object v1

    :cond_5
    move-object v2, v6

    move-object v6, p1

    move-object p1, v2

    move-object v2, v0

    move-object v0, p2

    move-object p2, p0

    move-object p0, v7

    :goto_4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz p2, :cond_6

    aget-object p2, p2, v4

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p2

    if-eqz p2, :cond_6

    iget-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    invoke-interface {p2, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 10
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz p2, :cond_7

    aget-object p2, p2, v4

    if-eqz p2, :cond_7

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p2

    if-eqz p2, :cond_7

    iget-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    invoke-interface {p2, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p2, :cond_7

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p2

    if-eqz p2, :cond_7

    array-length p2, p2

    .line 11
    new-instance v7, Ljava/lang/Integer;

    invoke-direct {v7, p2}, Ljava/lang/Integer;-><init>(I)V

    :cond_7
    move-object p2, v0

    move-object v0, v2

    move-object v2, v6

    goto/16 :goto_1

    .line 12
    :cond_8
    iget-boolean p0, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 13
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public final loadAll(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Loi/p<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LNj/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 14
    sget-object p3, LNj/Y;->a:LXj/c;

    .line 15
    sget-object p3, LXj/b;->b:LXj/b;

    .line 16
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)V

    const/4 p0, 0x2

    invoke-static {p1, p3, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    move-result-object p0

    return-object p0
.end method

.method public final loadNextPage(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Loi/p<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-boolean p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->Z$0:Z

    .line 40
    .line 41
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 44
    .line 45
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->L$1:Ljava/lang/Object;

    .line 58
    .line 59
    move-object p2, p0

    .line 60
    check-cast p2, Loi/p;

    .line 61
    .line 62
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 65
    .line 66
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    sget-object p3, LA9/b;->ON_PAGE_LOADING:LA9/b;

    .line 74
    .line 75
    invoke-direct {p0, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sendPaginationStateEvent(LA9/b;)V

    .line 76
    .line 77
    .line 78
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->L$0:Ljava/lang/Object;

    .line 79
    .line 80
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->L$1:Ljava/lang/Object;

    .line 81
    .line 82
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->label:I

    .line 83
    .line 84
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->loadNextPageInternal(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    if-ne p3, v1, :cond_4

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    :goto_1
    check-cast p3, Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p2, :cond_6

    .line 98
    .line 99
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->L$0:Ljava/lang/Object;

    .line 104
    .line 105
    const/4 v2, 0x0

    .line 106
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->L$1:Ljava/lang/Object;

    .line 107
    .line 108
    iput-boolean p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->Z$0:Z

    .line 109
    .line 110
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPage$1;->label:I

    .line 111
    .line 112
    invoke-interface {p2, p3, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    if-ne p2, v1, :cond_5

    .line 117
    .line 118
    :goto_2
    return-object v1

    .line 119
    :cond_5
    move v5, p1

    .line 120
    move-object p1, p0

    .line 121
    move p0, v5

    .line 122
    :goto_3
    move-object v5, p1

    .line 123
    move p1, p0

    .line 124
    move-object p0, v5

    .line 125
    :cond_6
    if-eqz p1, :cond_7

    .line 126
    .line 127
    sget-object p2, LA9/b;->ON_PAGE_LOADED:LA9/b;

    .line 128
    .line 129
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sendPaginationStateEvent(LA9/b;)V

    .line 130
    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_7
    sget-object p2, LA9/b;->ON_PAGE_LOADING_ERROR:LA9/b;

    .line 134
    .line 135
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sendPaginationStateEvent(LA9/b;)V

    .line 136
    .line 137
    .line 138
    :goto_4
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0
.end method

.method public final loadNextPageAsync(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Loi/p<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p3, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object p3, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageAsync$2;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadNextPageAsync$2;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x2

    .line 12
    invoke-static {p1, p3, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method public final queryResultToMediaEntitiesByPageOffset(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 1

    .line 1
    const-string v0, "page"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 7
    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    new-array p0, p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0, p1}, LC9/G;->q(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final release()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->idsToIndex:Ljava/util/Map;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    array-length v2, v1

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    if-ge v3, v2, :cond_2

    .line 20
    .line 21
    aget-object v4, v1, v3

    .line 22
    .line 23
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    if-eqz v5, :cond_1

    .line 28
    .line 29
    invoke-static {v5}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->clear()V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-virtual {v4, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setRelationships(Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    return-void
.end method

.method public final setAttributes(Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->attributes:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    .line 2
    .line 3
    return-void
.end method

.method public final setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->data:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setErrors([Lcom/apple/android/music/mediaapi/models/Error;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-void
.end method

.method public final setExpiration(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->expiration:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public final setFromCache(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->fromCache:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public final setHttpStatusCode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->httpStatusCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setIdsToIndex(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public final setMediaPageNoRelationship(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mediaPageNoRelationship:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 2
    .line 3
    return-void
.end method

.method public final setMergeStrategy(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->mergeStrategy:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.method public final setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-void
.end method

.method public final setNext(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->next:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setQueryCmdStatus(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->queryCmdStatus:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setRelationshipName(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->relationshipName:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setResults(Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;

    .line 2
    .line 3
    return-void
.end method

.method public final setSources(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->sources:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.method public final setSvQueryResults(Lcom/apple/android/medialibrary/results/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    return-void
.end method

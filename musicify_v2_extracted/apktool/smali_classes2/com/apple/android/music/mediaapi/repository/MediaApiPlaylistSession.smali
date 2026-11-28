.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ6/f;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0011\n\u0002\u0008\u0014\n\u0002\u0010#\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J7\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010\'H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008*\u0010\u001fJ\u000f\u0010,\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008.\u0010-J\u0011\u0010\u0003\u001a\u0004\u0018\u00010/H\u0016\u00a2\u0006\u0004\u0008\u0003\u00100J\u000f\u00101\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u00081\u00102J\u000f\u00103\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u00083\u00102J!\u00106\u001a\u0002052\u0006\u0010#\u001a\u00020\"2\u0008\u00104\u001a\u0004\u0018\u00010$H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0017\u00109\u001a\u00020\u00132\u0006\u00108\u001a\u00020+H\u0016\u00a2\u0006\u0004\u00089\u0010:J\u000f\u0010;\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008;\u0010-J\u001f\u0010>\u001a\u0002052\u0006\u0010<\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010A\u001a\u0002052\u0006\u0010@\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\u0019\u0010E\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010D\u0018\u00010CH\u0016\u00a2\u0006\u0004\u0008E\u0010FJ\u000f\u0010G\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008G\u00102J\u000f\u0010H\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008H\u0010\u001fJ\u0015\u0010J\u001a\u0008\u0012\u0004\u0012\u00020\u00060IH\u0016\u00a2\u0006\u0004\u0008J\u0010KJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0008\u0010N\u001a\u0004\u0018\u00010LH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010OJ!\u0010\u0016\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0008\u0010N\u001a\u0004\u0018\u00010LH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010OJ\'\u0010Q\u001a\u00020\u00132\u000c\u0010P\u001a\u0008\u0012\u0004\u0012\u00020L0I2\u0008\u0010N\u001a\u0004\u0018\u00010LH\u0016\u00a2\u0006\u0004\u0008Q\u0010RJ!\u0010Q\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\u00082\u0008\u0010T\u001a\u0004\u0018\u00010LH\u0016\u00a2\u0006\u0004\u0008Q\u0010UJ\'\u0010V\u001a\u00020\u00132\u000c\u0010P\u001a\u0008\u0012\u0004\u0012\u00020L0I2\u0008\u0010T\u001a\u0004\u0018\u00010LH\u0016\u00a2\u0006\u0004\u0008V\u0010RJ!\u0010V\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\u00082\u0008\u0010T\u001a\u0004\u0018\u00010LH\u0016\u00a2\u0006\u0004\u0008V\u0010UJ\u001f\u0010X\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\r2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008X\u0010YJ\u001f\u0010Z\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\r2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008Z\u0010YJ\u0015\u0010\\\u001a\u00020+2\u0006\u0010[\u001a\u00020$\u00a2\u0006\u0004\u0008\\\u0010]J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010bJ\u0015\u0010d\u001a\u0008\u0012\u0004\u0012\u00020D0cH\u0016\u00a2\u0006\u0004\u0008d\u0010eJ\u0017\u0010g\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010fH\u0017\u00a2\u0006\u0004\u0008g\u0010hJ\u0019\u0010i\u001a\u0004\u0018\u00010L2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017\u00a2\u0006\u0004\u0008i\u0010jJ\'\u0010Q\u001a\u00020\u00132\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010k2\u0006\u0010m\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008Q\u0010nJ\'\u0010V\u001a\u00020\u00132\u000e\u0010l\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010k2\u0006\u0010m\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008V\u0010nJ\u0017\u0010o\u001a\u00020\u00132\u0006\u0010[\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008o\u0010pJ\u0017\u0010q\u001a\u00020\u00132\u0006\u0010[\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008q\u0010pJ\u000f\u0010r\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008r\u00102R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010s\u001a\u0004\u0008t\u0010u\"\u0004\u0008v\u0010wR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010x\u001a\u0004\u0008y\u0010zR\u0018\u0010{\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008{\u0010|R\u001c\u0010~\u001a\n }*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008~\u0010\u007fR\u001e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020$0\u0080\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0081\u0001\u0010\u0082\u0001\u00a8\u0006\u0083\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;",
        "LJ6/f;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;",
        "sessionType",
        "LNj/G;",
        "scope",
        "",
        "playlistPid",
        "Lcom/apple/android/medialibrary/results/l;",
        "svQueryResults",
        "parentPid",
        "<init>",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "mediaEntitySource",
        "Landroid/os/Bundle;",
        "mediaEntityBundle",
        "mediaEntitySourceBundle",
        "",
        "addEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;)V",
        "removeEntity",
        "Lcom/apple/android/medialibrary/results/c;",
        "savePlaylist",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "index",
        "getMediaEntityAtIndex",
        "(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "sessionID",
        "()I",
        "playlistPersistentID",
        "()J",
        "LJ6/f$a;",
        "propertyType",
        "",
        "getPlaylistProperty",
        "(LJ6/f$a;)Ljava/lang/String;",
        "LJ6/e;",
        "sessionRegistry",
        "()LJ6/e;",
        "numOfItems",
        "",
        "wasChanged",
        "()Z",
        "isSaved",
        "LJ6/f$b;",
        "()LJ6/f$b;",
        "saveActiveSession",
        "()V",
        "discardActiveSession",
        "propertyValue",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        "setPlaylistProperty",
        "(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;",
        "visible",
        "makePlaylistVisible",
        "(Z)V",
        "isPlaylistVisible",
        "itemIdx",
        "destinyIdx",
        "moveItemToIdx",
        "(II)Lcom/apple/android/medialibrary/results/SVMediaError;",
        "idx",
        "removeItemAtIdx",
        "(I)Lcom/apple/android/medialibrary/results/SVMediaError;",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/medialibrary/playlist/events/f;",
        "sessionLiveData",
        "()Landroidx/lifecycle/H;",
        "release",
        "getItemsSizeFromCurrentSession",
        "",
        "getPlaylistItemsIdsToSave",
        "()Ljava/util/List;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "collectionItemView",
        "sourceCollectionItemView",
        "(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V",
        "collectionItemViewList",
        "addEntities",
        "(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V",
        "entitySvQueryResults",
        "sourceCollection",
        "(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V",
        "removeEntities",
        "containerMediaEntity",
        "addCollectionEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/medialibrary/results/l;)V",
        "removeCollectionEntity",
        "id",
        "isCollectionFullySelected",
        "(Ljava/lang/String;)Z",
        "LM6/d;",
        "itemInfo",
        "Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;",
        "lookupItem",
        "(LM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V",
        "Lzh/i;",
        "sessionObservable",
        "()Lzh/i;",
        "Lzh/m;",
        "save",
        "()Lzh/m;",
        "getItemAtIndex",
        "(I)Lcom/apple/android/music/model/CollectionItemView;",
        "",
        "mediaEntityArray",
        "sourceItem",
        "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "addCollectionFullySelected",
        "(Ljava/lang/String;)V",
        "removeCollectionFullySelected",
        "throwDeprecatedException",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;",
        "getSessionType",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;",
        "setSessionType",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;)V",
        "Lcom/apple/android/medialibrary/results/l;",
        "getSvQueryResults",
        "()Lcom/apple/android/medialibrary/results/l;",
        "svPlaylistSession",
        "LJ6/f;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "",
        "collectionsFullySelected",
        "Ljava/util/Set;",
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


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final collectionsFullySelected:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private sessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;

.field private svPlaylistSession:LJ6/f;

.field private final svQueryResults:Lcom/apple/android/medialibrary/results/l;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)V
    .locals 9

    const-string v0, "sessionType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->sessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;

    .line 2
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 3
    const-string p1, "MediaApiPlaylistSession"

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->TAG:Ljava/lang/String;

    .line 4
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->collectionsFullySelected:Ljava/util/Set;

    .line 5
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object p1

    if-eqz p1, :cond_4

    .line 6
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->sessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;

    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x1

    const-string v1, "idGenerator"

    const-string v2, "operationManager"

    const-string v4, "library"

    if-eq p2, v0, :cond_2

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    .line 7
    move-object v5, p1

    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 8
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    move-result p1

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    .line 9
    iget-object p1, v5, Lcom/apple/android/medialibrary/library/a;->i:Ljava/util/HashMap;

    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    move-result v0

    .line 10
    :try_start_0
    iget-object v6, v5, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 11
    iget-object v7, v5, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    iget-object v8, v5, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "collectionQueryResults"

    invoke-static {p5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    new-instance v1, LJ6/q;

    move-object v3, p5

    move v4, v0

    move-object v2, v6

    move-object v6, v7

    move-object v7, v8

    invoke-direct/range {v1 .. v7}, LJ6/q;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/results/l;ILcom/apple/android/medialibrary/library/a;LE6/a;LE5/b;)V
    :try_end_0
    .catch LA6/b; {:try_start_0 .. :try_end_0} :catch_1

    .line 13
    :try_start_1
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {p1, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch LA6/b; {:try_start_1 .. :try_end_1} :catch_0

    move-object p2, v1

    goto :goto_1

    :catch_0
    move-exception v0

    move-object p1, v0

    move-object p2, v1

    goto :goto_0

    :catch_1
    move-exception v0

    move-object p1, v0

    .line 14
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 15
    :cond_0
    :goto_1
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    goto/16 :goto_2

    .line 16
    :cond_1
    new-instance p0, Lai/n;

    .line 17
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 18
    throw p0

    .line 19
    :cond_2
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    move-result p2

    if-eqz p2, :cond_3

    .line 21
    iget-object p2, p1, Lcom/apple/android/medialibrary/library/a;->i:Ljava/util/HashMap;

    invoke-virtual {p2}, Ljava/util/HashMap;->size()I

    move-result v0

    .line 22
    iget-object v3, p1, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 23
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, p1, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p1, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    new-instance v1, LJ6/q;

    .line 25
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 26
    new-instance v5, LJ6/e;

    invoke-direct {v5}, LJ6/e;-><init>()V

    .line 27
    iput-object v5, v1, LJ6/q;->f:LJ6/e;

    .line 28
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v5

    const-string v6, "newSingleThreadExecutor(...)"

    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v5, v1, LJ6/q;->i:Ljava/util/concurrent/ExecutorService;

    .line 29
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v5

    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v5, v1, LJ6/q;->j:Ljava/util/concurrent/ExecutorService;

    .line 30
    new-instance v5, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {v5}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    iput-object v5, v1, LJ6/q;->k:Landroidx/lifecycle/MutableLiveData;

    .line 31
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iput-object v5, v1, LJ6/q;->l:Ljava/util/ArrayList;

    .line 32
    new-instance v5, LJ6/d;

    const/4 v6, 0x0

    invoke-direct {v5, v6}, LJ6/d;-><init>(I)V

    iput-object v5, v1, LJ6/q;->m:LJ6/d;

    .line 33
    iput v0, v1, LJ6/q;->a:I

    .line 34
    iput-object p1, v1, LJ6/q;->c:Lcom/apple/android/medialibrary/library/a;

    .line 35
    iput-object v4, v1, LJ6/q;->d:LE6/a;

    .line 36
    iput-object v2, v1, LJ6/q;->e:LE5/b;

    .line 37
    new-instance p1, LJ6/e;

    invoke-direct {p1}, LJ6/e;-><init>()V

    .line 38
    iput-object p1, v1, LJ6/q;->f:LJ6/e;

    .line 39
    new-instance p1, LXh/b;

    invoke-direct {p1}, LXh/b;-><init>()V

    .line 40
    iput-object p1, v1, LJ6/q;->h:LXh/b;

    move-wide v4, p6

    .line 41
    invoke-static {v3, v4, v5, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistCreateSession;->create(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;JZ)Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    move-result-object p1

    iput-object p1, v1, LJ6/q;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    move-result-object p1

    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->init()V

    .line 43
    sput-boolean v6, LJ6/q;->o:Z

    .line 44
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p2, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    return-void

    .line 46
    :cond_3
    new-instance p0, LA6/b;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "createPlaylistSession error, state = "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    :goto_2
    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;JILkotlin/jvm/internal/g;)V
    .locals 2

    and-int/lit8 p9, p8, 0x4

    const-wide/16 v0, 0x0

    if-eqz p9, :cond_0

    move-wide p3, v0

    :cond_0
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_1

    const/4 p5, 0x0

    :cond_1
    and-int/lit8 p8, p8, 0x10

    if-eqz p8, :cond_2

    move-wide p6, v0

    .line 47
    :cond_2
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)V

    return-void
.end method

.method private final addCollectionFullySelected(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->collectionsFullySelected:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final addEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 5

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    .line 4
    array-length v2, p1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, p1, v3

    .line 5
    invoke-virtual {v4, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    .line 6
    invoke-static {p2, v1, p1, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->addEntities(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V

    return-void
.end method

.method public static synthetic addEntity$default(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;ILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 5
    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move-object p4, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->addEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final removeCollectionFullySelected(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->collectionsFullySelected:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final removeEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 5

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    .line 4
    array-length v2, p1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, p1, v3

    .line 5
    invoke-virtual {v4, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    .line 6
    invoke-static {p2, v1, p1, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->removeEntities(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V

    return-void
.end method

.method public static synthetic removeEntity$default(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;ILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 5
    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move-object p4, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->removeEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final throwDeprecatedException()V
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string v0, "Deprecated"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method


# virtual methods
.method public final addCollectionEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/medialibrary/results/l;)V
    .locals 2

    .line 1
    const-string v0, "containerMediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->addCollectionFullySelected(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-lez v1, :cond_1

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p0, p2, p1}, LJ6/f;->addEntities(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void

    .line 37
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    if-eqz p2, :cond_2

    .line 42
    .line 43
    const-string v1, "tracks"

    .line 44
    .line 45
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    move-object p2, v0

    .line 53
    :goto_0
    if-eqz p2, :cond_3

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    array-length v1, v1

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    const/4 v1, 0x0

    .line 64
    :goto_1
    if-lez v1, :cond_5

    .line 65
    .line 66
    if-eqz p2, :cond_4

    .line 67
    .line 68
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :cond_4
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->addEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 73
    .line 74
    .line 75
    :cond_5
    return-void
.end method

.method public addEntities(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    const-string v0, "entitySvQueryResults"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2}, LJ6/f;->addEntities(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V

    :cond_0
    return-void
.end method

.method public addEntities(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ")V"
        }
    .end annotation

    const-string v0, "collectionItemViewList"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2}, LJ6/f;->addEntities(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V

    :cond_0
    return-void
.end method

.method public addEntity(LM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V
    .locals 1

    const-string v0, "itemInfo"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lookupItem"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2}, LJ6/f;->addEntity(LM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V

    :cond_0
    return-void
.end method

.method public final addEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "mediaEntity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1, p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    if-eqz p0, :cond_1

    if-eqz p2, :cond_0

    invoke-virtual {p2, p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-interface {p0, p1, p2}, LJ6/f;->addEntity(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    :cond_1
    return-void
.end method

.method public addEntity(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    const-string v0, "collectionItemView"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2}, LJ6/f;->addEntity(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    :cond_0
    return-void
.end method

.method public discardActiveSession()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->collectionsFullySelected:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, LJ6/f;->discardActiveSession()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string p1, "Deprecated Use getMediaEntityAtIndex"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public getItemsSizeFromCurrentSession()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->getItemsSizeFromCurrentSession()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final getMediaEntityAtIndex(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, LJ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    invoke-static {p0}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public getPlaylistItemsIdsToSave()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->getPlaylistItemsIdsToSave()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0

    .line 13
    :cond_1
    :goto_0
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 14
    .line 15
    return-object p0
.end method

.method public getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "propertyType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 7
    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    invoke-interface {p0, p1}, LJ6/f;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-object p0

    .line 18
    :cond_1
    :goto_0
    const-string p0, ""

    .line 19
    .line 20
    return-object p0
.end method

.method public final getSessionType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->sessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSvQueryResults()Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svQueryResults:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isCollectionFullySelected(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->collectionsFullySelected:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public isPlaylistVisible()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->isPlaylistVisible()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public isSaved()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->isSaved()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public makePlaylistVisible(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, LJ6/f;->makePlaylistVisible(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public moveItemToIdx(II)Lcom/apple/android/medialibrary/results/SVMediaError;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, LJ6/f;->moveItemToIdx(II)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0

    .line 13
    :cond_1
    :goto_0
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 14
    .line 15
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 16
    .line 17
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public numOfItems()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->numOfItems()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public playlistPersistentID()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->playlistPersistentID()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0

    .line 10
    :cond_0
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    return-wide v0
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->collectionsFullySelected:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, LJ6/f;->release()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 15
    .line 16
    return-void
.end method

.method public final removeCollectionEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/medialibrary/results/l;)V
    .locals 2

    .line 1
    const-string v0, "containerMediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->removeCollectionFullySelected(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-lez v1, :cond_1

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p0, p2, p1}, LJ6/f;->removeEntities(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void

    .line 37
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    if-eqz p2, :cond_2

    .line 42
    .line 43
    const-string v1, "tracks"

    .line 44
    .line 45
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    move-object p2, v0

    .line 53
    :goto_0
    if-eqz p2, :cond_3

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    array-length v1, v1

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    const/4 v1, 0x0

    .line 64
    :goto_1
    if-lez v1, :cond_5

    .line 65
    .line 66
    if-eqz p2, :cond_4

    .line 67
    .line 68
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :cond_4
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->removeEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 73
    .line 74
    .line 75
    :cond_5
    return-void
.end method

.method public removeEntities(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    const-string v0, "entitySvQueryResults"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2}, LJ6/f;->removeEntities(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V

    :cond_0
    return-void
.end method

.method public removeEntities(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ")V"
        }
    .end annotation

    const-string v0, "collectionItemViewList"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2}, LJ6/f;->removeEntities(Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V

    :cond_0
    return-void
.end method

.method public final removeEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "mediaEntity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1, p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    if-eqz p0, :cond_1

    if-eqz p2, :cond_0

    invoke-virtual {p2, p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-interface {p0, p1, p2}, LJ6/f;->removeEntity(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    :cond_1
    return-void
.end method

.method public removeEntity(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    const-string v0, "collectionItemView"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2}, LJ6/f;->removeEntity(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    :cond_0
    return-void
.end method

.method public removeItemAtIdx(I)Lcom/apple/android/medialibrary/results/SVMediaError;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-interface {p0, p1}, LJ6/f;->removeItemAtIdx(I)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0

    .line 13
    :cond_1
    :goto_0
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 14
    .line 15
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 16
    .line 17
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public save()Lzh/m;
    .locals 1
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string v0, "Deprecated Use savePlaylist"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public saveActiveSession()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->collectionsFullySelected:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, LJ6/f;->saveActiveSession()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final savePlaylist(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lkotlin/jvm/internal/F;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catch_0
    move-exception p1

    .line 49
    move-object v4, p1

    .line 50
    move-object p1, p0

    .line 51
    move-object p0, v0

    .line 52
    move-object v0, v4

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    invoke-static {p1}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 67
    .line 68
    if-eqz v2, :cond_4

    .line 69
    .line 70
    invoke-interface {v2}, LJ6/f;->save()Lzh/m;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    if-eqz v2, :cond_4

    .line 75
    .line 76
    :try_start_1
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;->L$0:Ljava/lang/Object;

    .line 77
    .line 78
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;->L$1:Ljava/lang/Object;

    .line 79
    .line 80
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession$savePlaylist$1;->label:I

    .line 81
    .line 82
    invoke-static {v2, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 86
    if-ne v0, v1, :cond_3

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_3
    move-object v4, v0

    .line 90
    move-object v0, p0

    .line 91
    move-object p0, p1

    .line 92
    move-object p1, v4

    .line 93
    :goto_1
    :try_start_2
    check-cast p1, Lcom/apple/android/medialibrary/results/c;

    .line 94
    .line 95
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 96
    .line 97
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 98
    .line 99
    move-object p1, p0

    .line 100
    goto :goto_3

    .line 101
    :catch_1
    move-exception v0

    .line 102
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->TAG:Ljava/lang/String;

    .line 103
    .line 104
    new-instance v1, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v2, " Throwing exception while saving playlist "

    .line 107
    .line 108
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {p0, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    invoke-static {p0}, LNj/K;->c(I)V

    .line 123
    .line 124
    .line 125
    :cond_4
    :goto_3
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 126
    .line 127
    return-object p0
.end method

.method public sessionID()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->sessionID()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, -0x1

    .line 11
    return p0
.end method

.method public sessionLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/medialibrary/playlist/events/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->sessionLiveData()Landroidx/lifecycle/H;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public sessionObservable()Lzh/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/i<",
            "Lcom/apple/android/medialibrary/playlist/events/f;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string v0, "Deprecated Use Session Live Data"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public sessionRegistry()LJ6/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->sessionRegistry()LJ6/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public sessionType()LJ6/f$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->sessionType()LJ6/f$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;
    .locals 1

    .line 1
    const-string v0, "propertyType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 7
    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    invoke-interface {p0, p1, p2}, LJ6/f;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-object p0

    .line 18
    :cond_1
    :goto_0
    new-instance p0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 19
    .line 20
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidEntity:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 21
    .line 22
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method

.method public final setSessionType(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->sessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;

    .line 7
    .line 8
    return-void
.end method

.method public wasChanged()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;->svPlaylistSession:LJ6/f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, LJ6/f;->wasChanged()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

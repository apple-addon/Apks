.class public final Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\"\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u0008\u001a\u00020\u00002\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\u001b\u0010\u0016\u001a\u00020\u00002\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00002\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0013\u00a2\u0006\u0004\u0008\u0019\u0010\u0017J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001e\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008#\u0010$J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%\u00a2\u0006\u0004\u0008&\u0010\'J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010(\u001a\u00020%\u00a2\u0006\u0004\u0008(\u0010\'J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020%\u00a2\u0006\u0004\u0008*\u0010\'J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020%\u00a2\u0006\u0004\u0008,\u0010\'J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020%\u00a2\u0006\u0004\u0008.\u0010\'J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020%\u00a2\u0006\u0004\u00080\u0010\'J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u00020%\u00a2\u0006\u0004\u00082\u0010\'J\r\u00104\u001a\u000203\u00a2\u0006\u0004\u00084\u00105R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u00106R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u00107R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u00107R\u001c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u00108R\u001c\u00109\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u00108R\"\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010@R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010@R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010@R\u0016\u0010+\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010@R\u0016\u0010-\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010@R\u0016\u00101\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010@R\u0016\u0010/\u001a\u00020%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010@R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010AR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u00107\u00a8\u0006B"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;",
        "groupType",
        "",
        "groupingId",
        "withGroup",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "forEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "path",
        "withPath",
        "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "url",
        "withUrl",
        "",
        "",
        "sources",
        "withSources",
        "(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "strategy",
        "withMergeStrategy",
        "LN6/g;",
        "queryParams",
        "withMediaLibraryQueryParams",
        "(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "",
        "withUrlQueryParams",
        "(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "range",
        "withPageRange",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "",
        "ignoreCache",
        "(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "forceRefresh",
        "seeAll",
        "withSeeAll",
        "emitExpired",
        "shouldEmitExpiredResponse",
        "queryResults",
        "withQueryResults",
        "queryOnlyEntityMetadata",
        "withQueryOnlyEntityMetadata",
        "offlineMode",
        "withOfflineMode",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "build",
        "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Ljava/lang/String;",
        "Ljava/util/Set;",
        "mergeStrategy",
        "urlQueryParams",
        "Ljava/util/Map;",
        "libraryQueryParams",
        "LN6/g;",
        "page",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "Z",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;",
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
.field private emitExpired:Z

.field private forceRefresh:Z

.field private groupType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

.field private groupingId:Ljava/lang/String;

.field private ignoreCache:Z

.field private libraryQueryParams:LN6/g;

.field private mediaEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private mergeStrategy:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private offlineMode:Z

.field private page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

.field private path:Ljava/lang/String;

.field private queryOnlyEntityMetadata:Z

.field private queryResults:Z

.field private seeAll:Z

.field private sources:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private url:Ljava/lang/String;

.field private urlQueryParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->path:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->sources:Ljava/util/Set;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->mergeStrategy:Ljava/util/Set;

    .line 29
    .line 30
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 31
    .line 32
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->urlQueryParams:Ljava/util/Map;

    .line 33
    .line 34
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 35
    .line 36
    const/16 v2, 0x64

    .line 37
    .line 38
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->mediaEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->path:Ljava/lang/String;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->url:Ljava/lang/String;

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget-object v4, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->sources:Ljava/util/Set;

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget-object v5, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->mergeStrategy:Ljava/util/Set;

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->urlQueryParams:Ljava/util/Map;

    .line 22
    .line 23
    move-object v8, v7

    .line 24
    iget-object v7, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->libraryQueryParams:LN6/g;

    .line 25
    .line 26
    move-object v9, v8

    .line 27
    iget-object v8, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 28
    .line 29
    move-object v10, v9

    .line 30
    iget-boolean v9, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forceRefresh:Z

    .line 31
    .line 32
    move-object v11, v10

    .line 33
    iget-boolean v10, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->ignoreCache:Z

    .line 34
    .line 35
    move-object v12, v11

    .line 36
    iget-boolean v11, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->seeAll:Z

    .line 37
    .line 38
    move-object v13, v12

    .line 39
    iget-boolean v12, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->emitExpired:Z

    .line 40
    .line 41
    move-object v14, v13

    .line 42
    iget-boolean v13, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->queryResults:Z

    .line 43
    .line 44
    iget-boolean v15, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->offlineMode:Z

    .line 45
    .line 46
    invoke-static {v15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v15

    .line 50
    move-object/from16 v16, v14

    .line 51
    .line 52
    move-object v14, v15

    .line 53
    iget-object v15, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->groupType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 54
    .line 55
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->groupingId:Ljava/lang/String;

    .line 56
    .line 57
    const/high16 v18, 0x10000

    .line 58
    .line 59
    const/16 v19, 0x0

    .line 60
    .line 61
    const/16 v17, 0x0

    .line 62
    .line 63
    move-object/from16 v20, v16

    .line 64
    .line 65
    move-object/from16 v16, v0

    .line 66
    .line 67
    move-object/from16 v0, v20

    .line 68
    .line 69
    invoke-direct/range {v0 .. v19}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;LN6/g;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;ZZZZZLjava/lang/Boolean;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;ZILkotlin/jvm/internal/g;)V

    .line 70
    .line 71
    .line 72
    return-object v0
.end method

.method public final forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->mediaEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->path:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->url:Ljava/lang/String;

    .line 17
    .line 18
    return-object p0
.end method

.method public final forceRefresh(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forceRefresh:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final ignoreCache(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->ignoreCache:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final shouldEmitExpiredResponse(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->emitExpired:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final withGroup(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->groupType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->groupingId:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public final withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 1

    .line 1
    const-string v0, "queryParams"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->libraryQueryParams:LN6/g;

    .line 7
    .line 8
    return-object p0
.end method

.method public final withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;"
        }
    .end annotation

    .line 1
    const-string v0, "strategy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->mergeStrategy:Ljava/util/Set;

    .line 7
    .line 8
    return-object p0
.end method

.method public final withOfflineMode(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->offlineMode:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final withPageRange(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 1

    .line 1
    const-string v0, "range"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 7
    .line 8
    return-object p0
.end method

.method public final withPath(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 1

    .line 1
    const-string v0, "path"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->path:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->url:Ljava/lang/String;

    .line 10
    .line 11
    return-object p0
.end method

.method public final withQueryOnlyEntityMetadata(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->queryOnlyEntityMetadata:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->queryResults:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final withSeeAll(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->seeAll:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public final withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;"
        }
    .end annotation

    .line 1
    const-string v0, "sources"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {p1, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->mergeStrategy:Ljava/util/Set;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    invoke-static {v0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->mergeStrategy:Ljava/util/Set;

    .line 46
    .line 47
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->sources:Ljava/util/Set;

    .line 48
    .line 49
    return-object p0
.end method

.method public final withUrl(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->url:Ljava/lang/String;

    .line 7
    .line 8
    const-string p1, ""

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->path:Ljava/lang/String;

    .line 11
    .line 12
    return-object p0
.end method

.method public final withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;"
        }
    .end annotation

    .line 1
    const-string v0, "queryParams"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->urlQueryParams:Ljava/util/Map;

    .line 7
    .line 8
    return-object p0
.end method

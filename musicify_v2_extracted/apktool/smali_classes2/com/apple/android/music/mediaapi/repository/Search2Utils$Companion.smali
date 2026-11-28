.class public final Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/Search2Utils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J4\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0082@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ4\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0082@\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J1\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00160\u00110\u00142\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J?\u0010\u001d\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001c0\u00112\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00160\u00110\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ$\u0010!\u001a\u0004\u0018\u00010\u001f2\u0008\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0004\u0008!\u0010\"J*\u0010$\u001a\u0004\u0018\u00010\u00042\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0004\u0008$\u0010%R\u001c\u0010(\u001a\n \'*\u0004\u0018\u00010&0&8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "libraryResponse",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "searchResultsResponse",
        "",
        "",
        "mergeStrategy",
        "mergeSearchResponses",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "searchSection",
        "parseSearchSection",
        "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entities",
        "",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
        "LM6/d;",
        "createEntityTypeBuckets",
        "(Ljava/util/List;)Ljava/util/Map;",
        "entityTypeToItemInfo",
        "LNj/G;",
        "scope",
        "LNj/N;",
        "createDeferredQueriesPerType",
        "(Ljava/util/Map;LNj/G;)Ljava/util/List;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
        "searchResults",
        "mergeStoreResultsWithLibrary",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "mediaEntityList",
        "queryEntitiesInLibrary",
        "(Ljava/util/List;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$mergeSearchResponses(Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->mergeSearchResponses(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$parseSearchSection(Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final createDeferredQueriesPerType(Ljava/util/Map;LNj/G;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "+",
            "Ljava/util/List<",
            "+",
            "LM6/d;",
            ">;>;",
            "LNj/G;",
            ")",
            "Ljava/util/List<",
            "LNj/N<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/util/Map$Entry;

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/util/List;

    .line 31
    .line 32
    invoke-static {p2, v0}, LC9/e;->d(LNj/G;Ljava/util/List;)LNj/O;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-object p0
.end method

.method private final createEntityTypeBuckets(Ljava/util/List;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "Ljava/util/List<",
            "LM6/d;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Iterable;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    invoke-static {v0}, LC9/G;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LM6/d;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 35
    .line 36
    if-eq v1, v2, :cond_0

    .line 37
    .line 38
    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_1

    .line 43
    .line 44
    new-instance v2, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-interface {p0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Ljava/util/List;

    .line 57
    .line 58
    if-eqz v1, :cond_0

    .line 59
    .line 60
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    return-object p0
.end method

.method private final mergeSearchResponses(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;-><init>(Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    packed-switch v2, :pswitch_data_0

    .line 33
    .line 34
    .line 35
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 38
    .line 39
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :pswitch_0
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 46
    .line 47
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 50
    .line 51
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_9

    .line 55
    .line 56
    :pswitch_1
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 59
    .line 60
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p1, Ljava/util/Set;

    .line 63
    .line 64
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 67
    .line 68
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 71
    .line 72
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 75
    .line 76
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_7

    .line 80
    .line 81
    :pswitch_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 84
    .line 85
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p1, Ljava/util/Set;

    .line 88
    .line 89
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 92
    .line 93
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 96
    .line 97
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 100
    .line 101
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto/16 :goto_6

    .line 105
    .line 106
    :pswitch_3
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 109
    .line 110
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p1, Ljava/util/Set;

    .line 113
    .line 114
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 117
    .line 118
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 121
    .line 122
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 125
    .line 126
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    goto/16 :goto_5

    .line 130
    .line 131
    :pswitch_4
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 134
    .line 135
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 136
    .line 137
    check-cast p1, Ljava/util/Set;

    .line 138
    .line 139
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 142
    .line 143
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 146
    .line 147
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 150
    .line 151
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    goto/16 :goto_4

    .line 155
    .line 156
    :pswitch_5
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 159
    .line 160
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast p1, Ljava/util/Set;

    .line 163
    .line 164
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 167
    .line 168
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 171
    .line 172
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 175
    .line 176
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    goto/16 :goto_3

    .line 180
    .line 181
    :pswitch_6
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 182
    .line 183
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 184
    .line 185
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast p1, Ljava/util/Set;

    .line 188
    .line 189
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 192
    .line 193
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 196
    .line 197
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 198
    .line 199
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 200
    .line 201
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    goto/16 :goto_2

    .line 205
    .line 206
    :pswitch_7
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 207
    .line 208
    move-object p2, p0

    .line 209
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 210
    .line 211
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 212
    .line 213
    move-object p3, p0

    .line 214
    check-cast p3, Ljava/util/Set;

    .line 215
    .line 216
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 219
    .line 220
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 223
    .line 224
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 227
    .line 228
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    move-object v4, p3

    .line 232
    move-object p3, p0

    .line 233
    move-object p0, v2

    .line 234
    move-object v2, p4

    .line 235
    move-object p4, v4

    .line 236
    goto :goto_1

    .line 237
    :pswitch_8
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    if-nez p1, :cond_1

    .line 241
    .line 242
    return-object p2

    .line 243
    :cond_1
    if-nez p2, :cond_2

    .line 244
    .line 245
    return-object v3

    .line 246
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 247
    .line 248
    .line 249
    move-result-object p4

    .line 250
    if-nez p4, :cond_3

    .line 251
    .line 252
    invoke-static {p1}, LC9/G;->n(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 253
    .line 254
    .line 255
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 259
    .line 260
    .line 261
    move-result-object p4

    .line 262
    if-eqz p4, :cond_3

    .line 263
    .line 264
    invoke-interface {p4}, Ljava/util/Map;->size()I

    .line 265
    .line 266
    .line 267
    move-result p4

    .line 268
    new-instance v2, Ljava/lang/Integer;

    .line 269
    .line 270
    invoke-direct {v2, p4}, Ljava/lang/Integer;-><init>(I)V

    .line 271
    .line 272
    .line 273
    :cond_3
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 277
    .line 278
    .line 279
    move-result-object p4

    .line 280
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 281
    .line 282
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 283
    .line 284
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 285
    .line 286
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 287
    .line 288
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 289
    .line 290
    const/4 v2, 0x1

    .line 291
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 292
    .line 293
    invoke-direct {p0, p4, p1, p3, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p4

    .line 297
    if-ne p4, v1, :cond_4

    .line 298
    .line 299
    goto/16 :goto_8

    .line 300
    .line 301
    :cond_4
    move-object v2, p4

    .line 302
    move-object p4, p3

    .line 303
    move-object p3, p2

    .line 304
    :goto_1
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 305
    .line 306
    invoke-virtual {p2, v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setMusic_video(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 307
    .line 308
    .line 309
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 313
    .line 314
    .line 315
    move-result-object p2

    .line 316
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 317
    .line 318
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 319
    .line 320
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object p4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 325
    .line 326
    const/4 v2, 0x2

    .line 327
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 328
    .line 329
    invoke-direct {p0, p2, p1, p4, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object p2

    .line 333
    if-ne p2, v1, :cond_5

    .line 334
    .line 335
    goto/16 :goto_8

    .line 336
    .line 337
    :cond_5
    move-object v2, p0

    .line 338
    move-object p0, p3

    .line 339
    move-object p3, p1

    .line 340
    move-object p1, p4

    .line 341
    move-object p4, p2

    .line 342
    move-object p2, p0

    .line 343
    :goto_2
    check-cast p4, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 344
    .line 345
    invoke-virtual {p0, p4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setTop(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 346
    .line 347
    .line 348
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTv_movies()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 352
    .line 353
    .line 354
    move-result-object p0

    .line 355
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 356
    .line 357
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 358
    .line 359
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 360
    .line 361
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 362
    .line 363
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 364
    .line 365
    const/4 p4, 0x3

    .line 366
    iput p4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 367
    .line 368
    invoke-direct {v2, p0, p3, p1, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object p4

    .line 372
    if-ne p4, v1, :cond_6

    .line 373
    .line 374
    goto/16 :goto_8

    .line 375
    .line 376
    :cond_6
    move-object p0, p2

    .line 377
    :goto_3
    check-cast p4, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 378
    .line 379
    invoke-virtual {p0, p4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setTv_movies(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 380
    .line 381
    .line 382
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getEpisode()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 386
    .line 387
    .line 388
    move-result-object p0

    .line 389
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 390
    .line 391
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 392
    .line 393
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 398
    .line 399
    const/4 p4, 0x4

    .line 400
    iput p4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 401
    .line 402
    invoke-direct {v2, p0, p3, p1, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object p4

    .line 406
    if-ne p4, v1, :cond_7

    .line 407
    .line 408
    goto/16 :goto_8

    .line 409
    .line 410
    :cond_7
    move-object p0, p2

    .line 411
    :goto_4
    check-cast p4, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 412
    .line 413
    invoke-virtual {p0, p4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setEpisode(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 414
    .line 415
    .line 416
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getSong()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 420
    .line 421
    .line 422
    move-result-object p0

    .line 423
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 424
    .line 425
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 426
    .line 427
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 428
    .line 429
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 430
    .line 431
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 432
    .line 433
    const/4 p4, 0x5

    .line 434
    iput p4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 435
    .line 436
    invoke-direct {v2, p0, p3, p1, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object p4

    .line 440
    if-ne p4, v1, :cond_8

    .line 441
    .line 442
    goto :goto_8

    .line 443
    :cond_8
    move-object p0, p2

    .line 444
    :goto_5
    check-cast p4, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 445
    .line 446
    invoke-virtual {p0, p4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setSong(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 447
    .line 448
    .line 449
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 453
    .line 454
    .line 455
    move-result-object p0

    .line 456
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 457
    .line 458
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 459
    .line 460
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 461
    .line 462
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 463
    .line 464
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 465
    .line 466
    const/4 p4, 0x6

    .line 467
    iput p4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 468
    .line 469
    invoke-direct {v2, p0, p3, p1, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object p4

    .line 473
    if-ne p4, v1, :cond_9

    .line 474
    .line 475
    goto :goto_8

    .line 476
    :cond_9
    move-object p0, p2

    .line 477
    :goto_6
    check-cast p4, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 478
    .line 479
    invoke-virtual {p0, p4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setPlaylist(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 480
    .line 481
    .line 482
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 486
    .line 487
    .line 488
    move-result-object p0

    .line 489
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 490
    .line 491
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 492
    .line 493
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 494
    .line 495
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 496
    .line 497
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 498
    .line 499
    const/4 p4, 0x7

    .line 500
    iput p4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 501
    .line 502
    invoke-direct {v2, p0, p3, p1, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object p4

    .line 506
    if-ne p4, v1, :cond_a

    .line 507
    .line 508
    goto :goto_8

    .line 509
    :cond_a
    move-object p0, p2

    .line 510
    :goto_7
    check-cast p4, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 511
    .line 512
    invoke-virtual {p0, p4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setAlbum(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 513
    .line 514
    .line 515
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getArtist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 519
    .line 520
    .line 521
    move-result-object p0

    .line 522
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$0:Ljava/lang/Object;

    .line 523
    .line 524
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$1:Ljava/lang/Object;

    .line 525
    .line 526
    iput-object v3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$2:Ljava/lang/Object;

    .line 527
    .line 528
    iput-object v3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$3:Ljava/lang/Object;

    .line 529
    .line 530
    iput-object v3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->L$4:Ljava/lang/Object;

    .line 531
    .line 532
    const/16 p4, 0x8

    .line 533
    .line 534
    iput p4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeSearchResponses$1;->label:I

    .line 535
    .line 536
    invoke-direct {v2, p0, p3, p1, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object p4

    .line 540
    if-ne p4, v1, :cond_b

    .line 541
    .line 542
    :goto_8
    return-object v1

    .line 543
    :cond_b
    move-object p0, p2

    .line 544
    move-object p1, p0

    .line 545
    :goto_9
    check-cast p4, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 546
    .line 547
    invoke-virtual {p0, p4}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setArtist(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 548
    .line 549
    .line 550
    return-object p1

    .line 551
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final parseSearchSection(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;-><init>(Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v3, :cond_1

    .line 36
    .line 37
    iget p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->I$0:I

    .line 38
    .line 39
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$4:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p2, Ljava/util/Iterator;

    .line 42
    .line 43
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$3:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p3, Ljava/util/List;

    .line 46
    .line 47
    iget-object v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$2:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, Ljava/util/Set;

    .line 50
    .line 51
    iget-object v4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$1:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 54
    .line 55
    iget-object v5, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$0:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 58
    .line 59
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_6

    .line 63
    .line 64
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getGroupId()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    :cond_3
    invoke-static {p1}, LC9/G;->m(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getIdsToIndex()Ljava/util/Map;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-eqz p0, :cond_4

    .line 96
    .line 97
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    new-instance v1, Ljava/lang/Integer;

    .line 102
    .line 103
    invoke-direct {v1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 104
    .line 105
    .line 106
    :cond_4
    if-eqz p1, :cond_5

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-eqz p0, :cond_5

    .line 113
    .line 114
    check-cast p0, Ljava/util/Collection;

    .line 115
    .line 116
    invoke-static {p0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    goto :goto_1

    .line 121
    :cond_5
    move-object p0, v2

    .line 122
    :goto_1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    if-eqz p2, :cond_6

    .line 126
    .line 127
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    if-eqz v1, :cond_6

    .line 132
    .line 133
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    new-instance v4, Ljava/lang/Integer;

    .line 138
    .line 139
    invoke-direct {v4, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 140
    .line 141
    .line 142
    :cond_6
    if-eqz p1, :cond_f

    .line 143
    .line 144
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getIdsToIndex()Ljava/util/Map;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    if-eqz v1, :cond_f

    .line 149
    .line 150
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    move-object v8, p3

    .line 159
    move-object p3, p0

    .line 160
    move-object p0, p2

    .line 161
    move-object p2, v1

    .line 162
    move-object v1, v0

    .line 163
    move-object v0, v8

    .line 164
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    if-eqz v4, :cond_e

    .line 169
    .line 170
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    check-cast v4, Ljava/util/Map$Entry;

    .line 175
    .line 176
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    check-cast v5, Ljava/lang/String;

    .line 181
    .line 182
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    check-cast v6, Ljava/lang/Number;

    .line 187
    .line 188
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    if-eqz p0, :cond_7

    .line 196
    .line 197
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getIdsToIndex()Ljava/util/Map;

    .line 198
    .line 199
    .line 200
    move-result-object v7

    .line 201
    if-eqz v7, :cond_7

    .line 202
    .line 203
    invoke-interface {v7, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    check-cast v7, Ljava/util/Set;

    .line 208
    .line 209
    if-eqz v7, :cond_7

    .line 210
    .line 211
    check-cast v7, Ljava/lang/Iterable;

    .line 212
    .line 213
    invoke-static {v7}, Lbi/v;->a0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    check-cast v7, Ljava/lang/Integer;

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_7
    move-object v7, v2

    .line 221
    :goto_3
    if-eqz v7, :cond_d

    .line 222
    .line 223
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    if-eqz v5, :cond_8

    .line 228
    .line 229
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 230
    .line 231
    .line 232
    move-result v7

    .line 233
    aget-object v5, v5, v7

    .line 234
    .line 235
    goto :goto_4

    .line 236
    :cond_8
    move-object v5, v2

    .line 237
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 238
    .line 239
    .line 240
    move-result-object v7

    .line 241
    if-eqz v7, :cond_9

    .line 242
    .line 243
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v4

    .line 247
    check-cast v4, Ljava/lang/Number;

    .line 248
    .line 249
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 258
    .line 259
    goto :goto_5

    .line 260
    :cond_9
    move-object v4, v2

    .line 261
    :goto_5
    iput-object p1, v1, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$0:Ljava/lang/Object;

    .line 262
    .line 263
    iput-object p0, v1, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$1:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v0, v1, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$2:Ljava/lang/Object;

    .line 266
    .line 267
    iput-object p3, v1, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$3:Ljava/lang/Object;

    .line 268
    .line 269
    iput-object p2, v1, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->L$4:Ljava/lang/Object;

    .line 270
    .line 271
    iput v6, v1, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->I$0:I

    .line 272
    .line 273
    iput v3, v1, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$parseSearchSection$1;->label:I

    .line 274
    .line 275
    sget-object v7, Lbi/z;->a:Lbi/z;

    .line 276
    .line 277
    invoke-static {v4, v5, v0, v7, v1}, LC9/E;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/io/Serializable;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    if-ne v4, p4, :cond_a

    .line 282
    .line 283
    return-object p4

    .line 284
    :cond_a
    move-object v5, v4

    .line 285
    move-object v4, p0

    .line 286
    move-object p0, v5

    .line 287
    move-object v5, v1

    .line 288
    move-object v1, v0

    .line 289
    move-object v0, v5

    .line 290
    move-object v5, p1

    .line 291
    move p1, v6

    .line 292
    :goto_6
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 293
    .line 294
    if-eqz p0, :cond_c

    .line 295
    .line 296
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    if-eqz v6, :cond_b

    .line 304
    .line 305
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 306
    .line 307
    .line 308
    :cond_b
    if-eqz p3, :cond_c

    .line 309
    .line 310
    invoke-interface {p3, p1, p0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 315
    .line 316
    :cond_c
    move-object p0, v1

    .line 317
    move-object v1, v0

    .line 318
    move-object v0, p0

    .line 319
    move-object p0, v4

    .line 320
    move-object p1, v5

    .line 321
    goto/16 :goto_2

    .line 322
    .line 323
    :cond_d
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    new-instance v6, Ljava/lang/StringBuilder;

    .line 328
    .line 329
    const-string v7, "parseSearchSection() could not find id: "

    .line 330
    .line 331
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v5

    .line 341
    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 342
    .line 343
    .line 344
    move-result v4

    .line 345
    invoke-static {v4}, LNj/K;->c(I)V

    .line 346
    .line 347
    .line 348
    goto/16 :goto_2

    .line 349
    .line 350
    :cond_e
    move-object p0, p3

    .line 351
    :cond_f
    if-eqz p0, :cond_10

    .line 352
    .line 353
    move-object p2, p0

    .line 354
    check-cast p2, Ljava/util/Collection;

    .line 355
    .line 356
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 357
    .line 358
    .line 359
    move-result p2

    .line 360
    xor-int/2addr p2, v3

    .line 361
    if-ne p2, v3, :cond_10

    .line 362
    .line 363
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 364
    .line 365
    .line 366
    :cond_10
    return-object p1
.end method


# virtual methods
.method public final mergeStoreResultsWithLibrary(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;-><init>(Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 43
    .line 44
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_e

    .line 48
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
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->L$1:Ljava/lang/Object;

    .line 58
    .line 59
    move-object p1, p0

    .line 60
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 61
    .line 62
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 65
    .line 66
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_b

    .line 70
    .line 71
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    if-eqz p3, :cond_23

    .line 82
    .line 83
    check-cast p3, Lcom/apple/android/medialibrary/library/a;

    .line 84
    .line 85
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    if-nez p3, :cond_4

    .line 90
    .line 91
    goto/16 :goto_f

    .line 92
    .line 93
    :cond_4
    new-instance p3, Ljava/util/LinkedHashSet;

    .line 94
    .line 95
    invoke-direct {p3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 96
    .line 97
    .line 98
    if-eqz p1, :cond_7

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    if-eqz v2, :cond_7

    .line 105
    .line 106
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-eqz v2, :cond_7

    .line 111
    .line 112
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    if-eqz v2, :cond_7

    .line 117
    .line 118
    check-cast v2, Ljava/util/Collection;

    .line 119
    .line 120
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    xor-int/2addr v2, v5

    .line 125
    if-ne v2, v5, :cond_7

    .line 126
    .line 127
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    if-eqz v2, :cond_5

    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    if-eqz v2, :cond_5

    .line 138
    .line 139
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    goto :goto_1

    .line 144
    :cond_5
    move-object v2, v4

    .line 145
    :goto_1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    if-eqz v2, :cond_6

    .line 149
    .line 150
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    new-instance v7, Ljava/lang/Integer;

    .line 155
    .line 156
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 157
    .line 158
    .line 159
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    check-cast v2, Ljava/util/Collection;

    .line 163
    .line 164
    invoke-interface {p3, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 165
    .line 166
    .line 167
    :cond_7
    if-eqz p1, :cond_a

    .line 168
    .line 169
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    if-eqz v2, :cond_a

    .line 174
    .line 175
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getSong()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    if-eqz v2, :cond_a

    .line 180
    .line 181
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    if-eqz v2, :cond_a

    .line 186
    .line 187
    check-cast v2, Ljava/util/Collection;

    .line 188
    .line 189
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    xor-int/2addr v2, v5

    .line 194
    if-ne v2, v5, :cond_a

    .line 195
    .line 196
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    if-eqz v2, :cond_8

    .line 201
    .line 202
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getSong()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    if-eqz v2, :cond_8

    .line 207
    .line 208
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    goto :goto_2

    .line 213
    :cond_8
    move-object v2, v4

    .line 214
    :goto_2
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    if-eqz v2, :cond_9

    .line 218
    .line 219
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    new-instance v7, Ljava/lang/Integer;

    .line 224
    .line 225
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 226
    .line 227
    .line 228
    :cond_9
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    check-cast v2, Ljava/util/Collection;

    .line 232
    .line 233
    invoke-interface {p3, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 234
    .line 235
    .line 236
    :cond_a
    if-eqz p1, :cond_d

    .line 237
    .line 238
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    if-eqz v2, :cond_d

    .line 243
    .line 244
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTv_movies()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    if-eqz v2, :cond_d

    .line 249
    .line 250
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    if-eqz v2, :cond_d

    .line 255
    .line 256
    check-cast v2, Ljava/util/Collection;

    .line 257
    .line 258
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 259
    .line 260
    .line 261
    move-result v2

    .line 262
    xor-int/2addr v2, v5

    .line 263
    if-ne v2, v5, :cond_d

    .line 264
    .line 265
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    if-eqz v2, :cond_b

    .line 270
    .line 271
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTv_movies()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    if-eqz v2, :cond_b

    .line 276
    .line 277
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    goto :goto_3

    .line 282
    :cond_b
    move-object v2, v4

    .line 283
    :goto_3
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    if-eqz v2, :cond_c

    .line 287
    .line 288
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 289
    .line 290
    .line 291
    move-result v6

    .line 292
    new-instance v7, Ljava/lang/Integer;

    .line 293
    .line 294
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 295
    .line 296
    .line 297
    :cond_c
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    check-cast v2, Ljava/util/Collection;

    .line 301
    .line 302
    invoke-interface {p3, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 303
    .line 304
    .line 305
    :cond_d
    if-eqz p1, :cond_10

    .line 306
    .line 307
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    if-eqz v2, :cond_10

    .line 312
    .line 313
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    if-eqz v2, :cond_10

    .line 318
    .line 319
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    if-eqz v2, :cond_10

    .line 324
    .line 325
    check-cast v2, Ljava/util/Collection;

    .line 326
    .line 327
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 328
    .line 329
    .line 330
    move-result v2

    .line 331
    xor-int/2addr v2, v5

    .line 332
    if-ne v2, v5, :cond_10

    .line 333
    .line 334
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    if-eqz v2, :cond_e

    .line 339
    .line 340
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    if-eqz v2, :cond_e

    .line 345
    .line 346
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    goto :goto_4

    .line 351
    :cond_e
    move-object v2, v4

    .line 352
    :goto_4
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    if-eqz v2, :cond_f

    .line 356
    .line 357
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 358
    .line 359
    .line 360
    move-result v6

    .line 361
    new-instance v7, Ljava/lang/Integer;

    .line 362
    .line 363
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 364
    .line 365
    .line 366
    :cond_f
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    check-cast v2, Ljava/util/Collection;

    .line 370
    .line 371
    invoke-interface {p3, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 372
    .line 373
    .line 374
    :cond_10
    if-eqz p1, :cond_13

    .line 375
    .line 376
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    if-eqz v2, :cond_13

    .line 381
    .line 382
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getEpisode()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    if-eqz v2, :cond_13

    .line 387
    .line 388
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    if-eqz v2, :cond_13

    .line 393
    .line 394
    check-cast v2, Ljava/util/Collection;

    .line 395
    .line 396
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    xor-int/2addr v2, v5

    .line 401
    if-ne v2, v5, :cond_13

    .line 402
    .line 403
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    if-eqz v2, :cond_11

    .line 408
    .line 409
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getEpisode()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 410
    .line 411
    .line 412
    move-result-object v2

    .line 413
    if-eqz v2, :cond_11

    .line 414
    .line 415
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    goto :goto_5

    .line 420
    :cond_11
    move-object v2, v4

    .line 421
    :goto_5
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    if-eqz v2, :cond_12

    .line 425
    .line 426
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 427
    .line 428
    .line 429
    move-result v6

    .line 430
    new-instance v7, Ljava/lang/Integer;

    .line 431
    .line 432
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 433
    .line 434
    .line 435
    :cond_12
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    check-cast v2, Ljava/util/Collection;

    .line 439
    .line 440
    invoke-interface {p3, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 441
    .line 442
    .line 443
    :cond_13
    if-eqz p1, :cond_15

    .line 444
    .line 445
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    if-eqz v2, :cond_15

    .line 450
    .line 451
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 452
    .line 453
    .line 454
    move-result-object v2

    .line 455
    if-eqz v2, :cond_15

    .line 456
    .line 457
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 458
    .line 459
    .line 460
    move-result-object v2

    .line 461
    if-eqz v2, :cond_15

    .line 462
    .line 463
    check-cast v2, Ljava/util/Collection;

    .line 464
    .line 465
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 466
    .line 467
    .line 468
    move-result v2

    .line 469
    xor-int/2addr v2, v5

    .line 470
    if-ne v2, v5, :cond_15

    .line 471
    .line 472
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    if-eqz v2, :cond_14

    .line 477
    .line 478
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 479
    .line 480
    .line 481
    move-result-object v2

    .line 482
    if-eqz v2, :cond_14

    .line 483
    .line 484
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 485
    .line 486
    .line 487
    move-result-object v2

    .line 488
    goto :goto_6

    .line 489
    :cond_14
    move-object v2, v4

    .line 490
    :goto_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    check-cast v2, Ljava/util/Collection;

    .line 494
    .line 495
    invoke-interface {p3, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 496
    .line 497
    .line 498
    :cond_15
    if-eqz p1, :cond_16

    .line 499
    .line 500
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 501
    .line 502
    .line 503
    move-result-object v2

    .line 504
    if-eqz v2, :cond_16

    .line 505
    .line 506
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 507
    .line 508
    .line 509
    move-result-object v2

    .line 510
    if-eqz v2, :cond_16

    .line 511
    .line 512
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    goto :goto_7

    .line 517
    :cond_16
    move-object v2, v4

    .line 518
    :goto_7
    check-cast v2, Ljava/util/Collection;

    .line 519
    .line 520
    if-eqz v2, :cond_1a

    .line 521
    .line 522
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    if-eqz v2, :cond_17

    .line 527
    .line 528
    goto :goto_9

    .line 529
    :cond_17
    if-eqz p1, :cond_18

    .line 530
    .line 531
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    if-eqz v2, :cond_18

    .line 536
    .line 537
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 538
    .line 539
    .line 540
    move-result-object v2

    .line 541
    if-eqz v2, :cond_18

    .line 542
    .line 543
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 544
    .line 545
    .line 546
    move-result-object v2

    .line 547
    goto :goto_8

    .line 548
    :cond_18
    move-object v2, v4

    .line 549
    :goto_8
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    if-eqz v2, :cond_19

    .line 553
    .line 554
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 555
    .line 556
    .line 557
    move-result v6

    .line 558
    new-instance v7, Ljava/lang/Integer;

    .line 559
    .line 560
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 561
    .line 562
    .line 563
    :cond_19
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 564
    .line 565
    .line 566
    check-cast v2, Ljava/util/Collection;

    .line 567
    .line 568
    invoke-interface {p3, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 569
    .line 570
    .line 571
    :cond_1a
    :goto_9
    if-eqz p1, :cond_1c

    .line 572
    .line 573
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 574
    .line 575
    .line 576
    move-result-object v2

    .line 577
    if-eqz v2, :cond_1c

    .line 578
    .line 579
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getArtist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 580
    .line 581
    .line 582
    move-result-object v2

    .line 583
    if-eqz v2, :cond_1c

    .line 584
    .line 585
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 586
    .line 587
    .line 588
    move-result-object v2

    .line 589
    if-eqz v2, :cond_1c

    .line 590
    .line 591
    check-cast v2, Ljava/util/Collection;

    .line 592
    .line 593
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 594
    .line 595
    .line 596
    move-result v2

    .line 597
    xor-int/2addr v2, v5

    .line 598
    if-ne v2, v5, :cond_1c

    .line 599
    .line 600
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 601
    .line 602
    .line 603
    move-result-object v2

    .line 604
    if-eqz v2, :cond_1b

    .line 605
    .line 606
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getArtist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    if-eqz v2, :cond_1b

    .line 611
    .line 612
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 613
    .line 614
    .line 615
    move-result-object v2

    .line 616
    goto :goto_a

    .line 617
    :cond_1b
    move-object v2, v4

    .line 618
    :goto_a
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 619
    .line 620
    .line 621
    check-cast v2, Ljava/util/Collection;

    .line 622
    .line 623
    invoke-interface {p3, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 624
    .line 625
    .line 626
    :cond_1c
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    invoke-interface {p3}, Ljava/util/Set;->size()I

    .line 630
    .line 631
    .line 632
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 633
    .line 634
    .line 635
    move-result v2

    .line 636
    if-nez v2, :cond_22

    .line 637
    .line 638
    invoke-static {p3}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 639
    .line 640
    .line 641
    move-result-object p3

    .line 642
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->L$0:Ljava/lang/Object;

    .line 643
    .line 644
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->L$1:Ljava/lang/Object;

    .line 645
    .line 646
    iput v5, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->label:I

    .line 647
    .line 648
    invoke-virtual {p0, p3, p2, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->queryEntitiesInLibrary(Ljava/util/List;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object p3

    .line 652
    if-ne p3, v1, :cond_1d

    .line 653
    .line 654
    goto :goto_d

    .line 655
    :cond_1d
    :goto_b
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 656
    .line 657
    if-eqz p3, :cond_1e

    .line 658
    .line 659
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 660
    .line 661
    .line 662
    move-result-object p2

    .line 663
    if-eqz p2, :cond_1e

    .line 664
    .line 665
    array-length p2, p2

    .line 666
    new-instance v2, Ljava/lang/Integer;

    .line 667
    .line 668
    invoke-direct {v2, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 669
    .line 670
    .line 671
    :cond_1e
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    if-eqz p1, :cond_1f

    .line 675
    .line 676
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 677
    .line 678
    .line 679
    move-result-object p2

    .line 680
    goto :goto_c

    .line 681
    :cond_1f
    move-object p2, v4

    .line 682
    :goto_c
    new-instance v2, Ljava/lang/Integer;

    .line 683
    .line 684
    invoke-direct {v2, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 685
    .line 686
    .line 687
    new-instance v5, Ljava/lang/Integer;

    .line 688
    .line 689
    invoke-direct {v5, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 690
    .line 691
    .line 692
    filled-new-array {v2, v5}, [Ljava/lang/Integer;

    .line 693
    .line 694
    .line 695
    move-result-object v2

    .line 696
    invoke-static {v2}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->L$0:Ljava/lang/Object;

    .line 701
    .line 702
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->L$1:Ljava/lang/Object;

    .line 703
    .line 704
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$mergeStoreResultsWithLibrary$1;->label:I

    .line 705
    .line 706
    invoke-direct {p0, p3, p2, v2, v0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->mergeSearchResponses(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object p3

    .line 710
    if-ne p3, v1, :cond_20

    .line 711
    .line 712
    :goto_d
    return-object v1

    .line 713
    :cond_20
    move-object p0, p1

    .line 714
    :goto_e
    check-cast p3, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 715
    .line 716
    if-eqz p3, :cond_21

    .line 717
    .line 718
    if-eqz p0, :cond_21

    .line 719
    .line 720
    invoke-virtual {p0, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setResults(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V

    .line 721
    .line 722
    .line 723
    :cond_21
    return-object p0

    .line 724
    :cond_22
    return-object p1

    .line 725
    :cond_23
    :goto_f
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    return-object p1
.end method

.method public final queryEntitiesInLibrary(Ljava/util/List;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$queryEntitiesInLibrary$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$queryEntitiesInLibrary$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$queryEntitiesInLibrary$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$queryEntitiesInLibrary$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$queryEntitiesInLibrary$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$queryEntitiesInLibrary$1;-><init>(Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$queryEntitiesInLibrary$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$queryEntitiesInLibrary$1;->label:I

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    const/4 v2, 0x0

    .line 62
    if-eqz p3, :cond_3

    .line 63
    .line 64
    return-object v2

    .line 65
    :cond_3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    if-eqz p3, :cond_5

    .line 70
    .line 71
    move-object v4, p3

    .line 72
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 73
    .line 74
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-ne v4, v3, :cond_5

    .line 79
    .line 80
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->createEntityTypeBuckets(Ljava/util/List;)Ljava/util/Map;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->createDeferredQueriesPerType(Ljava/util/Map;LNj/G;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion$queryEntitiesInLibrary$1;->label:I

    .line 89
    .line 90
    invoke-static {p0, v0}, LC9/E;->b(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    if-ne p3, v1, :cond_4

    .line 95
    .line 96
    return-object v1

    .line 97
    :cond_4
    :goto_1
    move-object v2, p3

    .line 98
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 99
    .line 100
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    if-eqz v2, :cond_7

    .line 104
    .line 105
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    if-eqz p0, :cond_7

    .line 110
    .line 111
    array-length p0, p0

    .line 112
    new-instance p1, Ljava/lang/Integer;

    .line 113
    .line 114
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 115
    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_5
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    if-eqz p3, :cond_6

    .line 122
    .line 123
    check-cast p3, Lcom/apple/android/medialibrary/library/a;

    .line 124
    .line 125
    iget-object p0, p3, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_6
    move-object p0, v2

    .line 129
    :goto_2
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    :cond_7
    :goto_3
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->access$getTAG$cp()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    if-eqz v2, :cond_8

    .line 136
    .line 137
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    if-eqz p0, :cond_8

    .line 142
    .line 143
    array-length p0, p0

    .line 144
    new-instance p1, Ljava/lang/Integer;

    .line 145
    .line 146
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 147
    .line 148
    .line 149
    :cond_8
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    return-object v2
.end method

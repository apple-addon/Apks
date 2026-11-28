.class final Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsCatalogue(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1"
    f = "MediaApiPlaylistSearchSessionImpl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $searchEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field final synthetic $searchTerm:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;",
            "Ljava/lang/String;",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->$searchTerm:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->$searchEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->$searchTerm:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->$searchEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->$searchTerm:Ljava/lang/String;

    .line 19
    .line 20
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->$searchEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    invoke-static {v0, p1, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$searchICUSearch(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/LinkedHashSet;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->$searchEntities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    array-length v0, v0

    .line 44
    new-instance v1, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->$searchTerm:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {v0, v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$prepareAndSendSearchPlaylistItemsCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;Ljava/util/List;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 65
    .line 66
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 67
    .line 68
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;-><init>()V

    .line 69
    .line 70
    .line 71
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->CATALOGUE:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchSessionType(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    new-instance v2, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v3, " Error in Search Playlist in Catalogue "

    .line 83
    .line 84
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-static {v0, v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$reportError(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 98
    .line 99
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 106
    .line 107
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 108
    .line 109
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p0
.end method

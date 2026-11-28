.class public final Lp7/d$a$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp7/d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Ljava/lang/Boolean;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistPositionalPagingDataSource$loadRange$1$1"
    f = "PlaylistPositionalPagingDataSource.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Z

.field public final synthetic b:Lp7/d;

.field public final synthetic c:Landroidx/paging/e0$d;

.field public final synthetic d:Landroidx/paging/e0$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/e0$c<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/e0$c;Landroidx/paging/e0$d;Lkotlin/coroutines/Continuation;Lp7/d;)V
    .locals 0

    .line 1
    iput-object p4, p0, Lp7/d$a$a;->b:Lp7/d;

    .line 2
    .line 3
    iput-object p2, p0, Lp7/d$a$a;->c:Landroidx/paging/e0$d;

    .line 4
    .line 5
    iput-object p1, p0, Lp7/d$a$a;->d:Landroidx/paging/e0$c;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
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
    new-instance v0, Lp7/d$a$a;

    .line 2
    .line 3
    iget-object v1, p0, Lp7/d$a$a;->c:Landroidx/paging/e0$d;

    .line 4
    .line 5
    iget-object v2, p0, Lp7/d$a$a;->d:Landroidx/paging/e0$c;

    .line 6
    .line 7
    iget-object p0, p0, Lp7/d$a$a;->b:Lp7/d;

    .line 8
    .line 9
    invoke-direct {v0, v2, v1, p2, p0}, Lp7/d$a$a;-><init>(Landroidx/paging/e0$c;Landroidx/paging/e0$d;Lkotlin/coroutines/Continuation;Lp7/d;)V

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    iput-boolean p0, v0, Lp7/d$a$a;->a:Z

    .line 19
    .line 20
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lp7/d$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lp7/d$a$a;

    .line 13
    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lp7/d$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lp7/d$a$a;->a:Z

    .line 7
    .line 8
    iget-object v0, p0, Lp7/d$a$a;->b:Lp7/d;

    .line 9
    .line 10
    iget-object v1, v0, Lp7/d;->c:Lu3/a;

    .line 11
    .line 12
    invoke-static {v1}, LNj/H;->g(LNj/G;)Z

    .line 13
    .line 14
    .line 15
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 16
    .line 17
    if-eqz p1, :cond_6

    .line 18
    .line 19
    iget-object p1, v0, Lp7/d;->f:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    const-string v3, "playlistResponse"

    .line 23
    .line 24
    if-eqz p1, :cond_5

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-static {v4, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move-object p1, v2

    .line 41
    :goto_0
    instance-of v4, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 42
    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object p1, v2

    .line 49
    :goto_1
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    const-string v4, "tracks"

    .line 58
    .line 59
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move-object p1, v2

    .line 67
    :goto_2
    if-eqz p1, :cond_3

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    goto :goto_3

    .line 74
    :cond_3
    move-object v4, v2

    .line 75
    :goto_3
    if-eqz p1, :cond_6

    .line 76
    .line 77
    if-eqz v4, :cond_6

    .line 78
    .line 79
    array-length v5, v4

    .line 80
    iget-object v6, p0, Lp7/d$a$a;->c:Landroidx/paging/e0$d;

    .line 81
    .line 82
    iget v6, v6, Landroidx/paging/e0$d;->a:I

    .line 83
    .line 84
    if-le v5, v6, :cond_6

    .line 85
    .line 86
    iget-object v1, v0, Lp7/d;->f:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 87
    .line 88
    if-eqz v1, :cond_4

    .line 89
    .line 90
    iget-object v0, v0, Lp7/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-static {v4, v2}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setIdsToIndex(Ljava/util/Map;)V

    .line 100
    .line 101
    .line 102
    array-length p1, v4

    .line 103
    invoke-static {v6, p1}, Lui/j;->n(II)Lui/f;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-static {v4, p1}, Lbi/n;->g0([Ljava/lang/Object;Lui/f;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    goto :goto_4

    .line 112
    :cond_4
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw v2

    .line 116
    :cond_5
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw v2

    .line 120
    :cond_6
    :goto_4
    iget-object p0, p0, Lp7/d$a$a;->d:Landroidx/paging/e0$c;

    .line 121
    .line 122
    invoke-virtual {p0, v1}, Landroidx/paging/e0$c;->a(Ljava/util/List;)V

    .line 123
    .line 124
    .line 125
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0
.end method

.class public final Lp7/b$a$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp7/b$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistCachedPagingDataSource$loadRange$1$1"
    f = "PlaylistCachedPagingDataSource.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Z

.field public final synthetic b:Lp7/b;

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
.method public constructor <init>(Landroidx/paging/e0$c;Landroidx/paging/e0$d;Lkotlin/coroutines/Continuation;Lp7/b;)V
    .locals 0

    .line 1
    iput-object p4, p0, Lp7/b$a$a;->b:Lp7/b;

    .line 2
    .line 3
    iput-object p2, p0, Lp7/b$a$a;->c:Landroidx/paging/e0$d;

    .line 4
    .line 5
    iput-object p1, p0, Lp7/b$a$a;->d:Landroidx/paging/e0$c;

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
    new-instance v0, Lp7/b$a$a;

    .line 2
    .line 3
    iget-object v1, p0, Lp7/b$a$a;->c:Landroidx/paging/e0$d;

    .line 4
    .line 5
    iget-object v2, p0, Lp7/b$a$a;->d:Landroidx/paging/e0$c;

    .line 6
    .line 7
    iget-object p0, p0, Lp7/b$a$a;->b:Lp7/b;

    .line 8
    .line 9
    invoke-direct {v0, v2, v1, p2, p0}, Lp7/b$a$a;-><init>(Landroidx/paging/e0$c;Landroidx/paging/e0$d;Lkotlin/coroutines/Continuation;Lp7/b;)V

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
    iput-boolean p0, v0, Lp7/b$a$a;->a:Z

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
    invoke-virtual {p0, p1, p2}, Lp7/b$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lp7/b$a$a;

    .line 13
    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lp7/b$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lp7/b$a$a;->a:Z

    .line 7
    .line 8
    iget-object v0, p0, Lp7/b$a$a;->b:Lp7/b;

    .line 9
    .line 10
    iget-object v1, v0, Lp7/b;->c:Lu3/a;

    .line 11
    .line 12
    invoke-static {v1}, LNj/H;->g(LNj/G;)Z

    .line 13
    .line 14
    .line 15
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 16
    .line 17
    if-eqz p1, :cond_3

    .line 18
    .line 19
    iget-object p1, v0, Lp7/b;->e:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x0

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-static {v2, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object p1, v0

    .line 37
    :goto_0
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move-object p1, v0

    .line 45
    :goto_1
    if-eqz p1, :cond_2

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    const-string v2, "tracks"

    .line 54
    .line 55
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 60
    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    :cond_2
    if-eqz v0, :cond_3

    .line 68
    .line 69
    array-length p1, v0

    .line 70
    iget-object v2, p0, Lp7/b$a$a;->c:Landroidx/paging/e0$d;

    .line 71
    .line 72
    iget v2, v2, Landroidx/paging/e0$d;->a:I

    .line 73
    .line 74
    if-le p1, v2, :cond_3

    .line 75
    .line 76
    array-length p1, v0

    .line 77
    invoke-static {v2, p1}, Lui/j;->n(II)Lui/f;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {v0, p1}, Lbi/n;->g0([Ljava/lang/Object;Lui/f;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    :cond_3
    iget-object p0, p0, Lp7/b$a$a;->d:Landroidx/paging/e0$c;

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Landroidx/paging/e0$c;->a(Ljava/util/List;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0
.end method

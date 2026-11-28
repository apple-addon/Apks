.class public final Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->refresh()V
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
    c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$refresh$1"
    f = "DownloadedMusicViewModel.kt"
    l = {
        0xc3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;->b:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;->b:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;->b:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_4

    .line 19
    :catch_0
    move-exception p0

    .line 20
    goto :goto_3

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :try_start_1
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 33
    .line 34
    sget-object p1, LXj/b;->b:LXj/b;

    .line 35
    .line 36
    new-instance v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j$a;

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-direct {v1, v2, v5}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j$a;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    iput v3, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;->a:I

    .line 43
    .line 44
    invoke-static {p1, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-ne p1, v0, :cond_2

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;

    .line 52
    .line 53
    iget-object p0, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;->b:Ljava/util/Map;

    .line 54
    .line 55
    invoke-static {v2, p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$setItemsByKey$p(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/Map;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;->a:Ljava/util/List;

    .line 59
    .line 60
    invoke-static {v2, p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$onSectionsLoaded(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$resolveArtwork(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    .line 65
    .line 66
    :goto_1
    invoke-static {v2, v4}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$setLoading$p(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Z)V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :catch_1
    :try_start_2
    invoke-static {}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 74
    .line 75
    invoke-static {v2, p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$onSectionsLoaded(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0

    .line 82
    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 83
    :goto_4
    invoke-static {v2, v4}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$setLoading$p(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Z)V

    .line 84
    .line 85
    .line 86
    throw p0
.end method

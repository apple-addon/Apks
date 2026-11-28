.class public final Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->queryReactionsForTrack()V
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
    c = "com.apple.android.music.common.actionsheet.ReactionsViewModel$queryReactionsForTrack$2"
    f = "ReactionsViewModel.kt"
    l = {
        0x11f,
        0x126
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public final synthetic c:LM6/d;

.field public final synthetic d:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/library/MediaLibrary;LM6/d;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary;",
            "LM6/d;",
            "Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->c:LM6/d;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->d:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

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
    new-instance p1, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->c:LM6/d;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->d:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;LM6/d;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->c:LM6/d;

    .line 35
    .line 36
    invoke-interface {p1, v1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->x(LM6/d;)Lzh/m;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput v3, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->a:I

    .line 41
    .line 42
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-ne p1, v0, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_0
    const-string v1, "toSuspendable(...)"

    .line 50
    .line 51
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    const/4 v3, 0x6

    .line 58
    const/4 v4, 0x0

    .line 59
    :try_start_0
    invoke-static {p1, v1, v4, v3}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 60
    .line 61
    .line 62
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    if-eqz v1, :cond_4

    .line 70
    .line 71
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    array-length p1, p1

    .line 78
    new-instance v3, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-direct {v3, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 81
    .line 82
    .line 83
    :cond_4
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 84
    .line 85
    sget-object p1, LUj/q;->a:LOj/e;

    .line 86
    .line 87
    new-instance v3, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c$a;

    .line 88
    .line 89
    iget-object v5, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->d:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 90
    .line 91
    invoke-direct {v3, v5, v1, v4}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c$a;-><init>(Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)V

    .line 92
    .line 93
    .line 94
    iput v2, p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel$c;->a:I

    .line 95
    .line 96
    invoke-static {p1, v3, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-ne p0, v0, :cond_5

    .line 101
    .line 102
    :goto_1
    return-object v0

    .line 103
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p0

    .line 106
    :catchall_0
    move-exception p0

    .line 107
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 108
    .line 109
    .line 110
    throw p0
.end method

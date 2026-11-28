.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1$1"
    f = "PlaylistViewModel.kt"
    l = {
        0x25d,
        0x264
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public synthetic c:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->d:Z

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->d:Z

    .line 10
    .line 11
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->b:Ljava/lang/Object;

    .line 15
    .line 16
    iput-object p2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->c:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->a:I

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
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 25
    .line 26
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, LQj/h;

    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->c:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 38
    .line 39
    iget-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->d:Z

    .line 40
    .line 41
    if-eqz v4, :cond_4

    .line 42
    .line 43
    if-eqz v1, :cond_5

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-ne v2, v3, :cond_5

    .line 50
    .line 51
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->b:Ljava/lang/Object;

    .line 52
    .line 53
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->a:I

    .line 54
    .line 55
    invoke-interface {p1, v1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-ne p0, v0, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move-object p0, v1

    .line 63
    :goto_1
    move-object v1, p0

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->b:Ljava/lang/Object;

    .line 66
    .line 67
    iput v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;->a:I

    .line 68
    .line 69
    invoke-interface {p1, v1, p0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-ne p0, v0, :cond_3

    .line 74
    .line 75
    :goto_2
    return-object v0

    .line 76
    :cond_5
    :goto_3
    const/4 p0, 0x0

    .line 77
    if-eqz v1, :cond_6

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-ne p1, v3, :cond_6

    .line 84
    .line 85
    move p0, v3

    .line 86
    :cond_6
    xor-int/2addr p0, v3

    .line 87
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0
.end method

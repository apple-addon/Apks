.class public final Lcom/apple/android/music/player/R0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.player.PlayerHelper$playNext$1"
    f = "PlayerHelper.kt"
    l = {
        0x2bc
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:I

.field public final synthetic e:LF9/a;

.field public final synthetic f:Lcom/apple/android/music/player/a1;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ILF9/a;Lcom/apple/android/music/player/a1;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/R0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/R0;->c:Landroid/content/Context;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/android/music/player/R0;->d:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/R0;->e:LF9/a;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/player/R0;->f:Lcom/apple/android/music/player/a1;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/player/R0;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/player/R0;->c:Landroid/content/Context;

    .line 4
    .line 5
    iget v3, p0, Lcom/apple/android/music/player/R0;->d:I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/R0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/player/R0;->e:LF9/a;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/player/R0;->f:Lcom/apple/android/music/player/a1;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player/R0;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ILF9/a;Lcom/apple/android/music/player/a1;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/R0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/R0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/R0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/R0;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/player/R0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/player/R0;->c:Landroid/content/Context;

    .line 28
    .line 29
    iput v2, p0, Lcom/apple/android/music/player/R0;->a:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static {p1, v1, v3, v2, p0}, Lcom/apple/android/music/utils/i;->b(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZZLgi/c;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-ne p1, v0, :cond_2

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_4

    .line 46
    .line 47
    sget-object p1, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/player/R0;->c:Landroid/content/Context;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/apple/android/music/player/R0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 52
    .line 53
    iget v6, p0, Lcom/apple/android/music/player/R0;->d:I

    .line 54
    .line 55
    iget-object v7, p0, Lcom/apple/android/music/player/R0;->e:LF9/a;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    const/4 v3, -0x1

    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v5, 0x0

    .line 64
    const/4 v8, 0x0

    .line 65
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/player/L0;->l(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZZILF9/a;Ljava/lang/String;)Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 72
    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    new-instance v1, Landroid/os/Bundle;

    .line 76
    .line 77
    const/4 v2, 0x2

    .line 78
    invoke-direct {v1, v2}, Landroid/os/Bundle;-><init>(I)V

    .line 79
    .line 80
    .line 81
    const-string v2, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 82
    .line 83
    invoke-virtual {v1, v2, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 84
    .line 85
    .line 86
    const-string p1, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 87
    .line 88
    const/4 v2, 0x3

    .line 89
    invoke-virtual {v1, p1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 90
    .line 91
    .line 92
    new-instance p1, LJ4/r4;

    .line 93
    .line 94
    const-string v2, "com.apple.android.music.playback.command.ADD_QUEUE_ITEMS"

    .line 95
    .line 96
    invoke-direct {p1, v2, v1}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, p1, v1}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 100
    .line 101
    .line 102
    iget-object p0, p0, Lcom/apple/android/music/player/R0;->f:Lcom/apple/android/music/player/a1;

    .line 103
    .line 104
    if-eqz p0, :cond_3

    .line 105
    .line 106
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 107
    .line 108
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/a1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/player/R0;->f:Lcom/apple/android/music/player/a1;

    .line 115
    .line 116
    if-eqz p0, :cond_5

    .line 117
    .line 118
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/a1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0
.end method

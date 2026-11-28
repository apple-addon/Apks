.class final Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1"
    f = "CastControllerDialogFragment.kt"
    l = {
        0x7c,
        0x92
    }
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
.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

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
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->label:I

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
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->L$1:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 29
    .line 30
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->L$0:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v4, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 33
    .line 34
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_7

    .line 48
    .line 49
    iget-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 50
    .line 51
    sget-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->Companion:Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;

    .line 52
    .line 53
    invoke-virtual {v1, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iput-object v4, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    iput-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->L$1:Ljava/lang/Object;

    .line 60
    .line 61
    iput v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->label:I

    .line 62
    .line 63
    invoke-virtual {v1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->getCastContext(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-ne p1, v0, :cond_3

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    :goto_0
    invoke-virtual {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->getMediaBrowser()LJ4/x;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$getMediaBrowserListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)Lz3/F$c;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {p1, v5}, LJ4/B;->m(Lz3/F$c;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$getMediaBrowserListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)Lz3/F$c;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {p1, v5}, LJ4/B;->Y(Lz3/F$c;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, LJ4/B;->getPlayWhenReady()Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    invoke-static {v4, v5}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$updatePlayPauseButton(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Z)V

    .line 95
    .line 96
    .line 97
    invoke-static {v4, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$updateMediaInfo(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;LJ4/x;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$updateSkipForwardButton(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->getCurrentCastSession()Lce/e;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_6

    .line 108
    .line 109
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$getCastVolumeListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-virtual {p1, v5}, Lce/e;->m(Lbe/e$c;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$getCastVolumeListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    const-string v6, "Must be called from the main thread."

    .line 121
    .line 122
    invoke-static {v6}, Lne/m;->d(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    if-eqz v5, :cond_5

    .line 126
    .line 127
    iget-object v6, p1, Lce/e;->d:Ljava/util/HashSet;

    .line 128
    .line 129
    invoke-virtual {v6, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    :cond_5
    invoke-static {v4, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$setCastSession$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Lce/e;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$updateCastInfo(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V

    .line 136
    .line 137
    .line 138
    :cond_6
    invoke-virtual {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->getSessionStateFlow()LQj/g;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-static {p1, v3}, Lcom/apple/android/music/library3/Q0;->p(LQj/g;I)LQj/D;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;

    .line 147
    .line 148
    const/4 v3, 0x0

    .line 149
    invoke-direct {v1, v4, v3}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1$1$3;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Lkotlin/coroutines/Continuation;)V

    .line 150
    .line 151
    .line 152
    iput-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->L$0:Ljava/lang/Object;

    .line 153
    .line 154
    iput-object v3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->L$1:Ljava/lang/Object;

    .line 155
    .line 156
    iput v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5$1;->label:I

    .line 157
    .line 158
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/library3/Q0;->k(LQj/g;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    if-ne p0, v0, :cond_7

    .line 163
    .line 164
    :goto_1
    return-object v0

    .line 165
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0
.end method

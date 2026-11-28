.class public final Lcom/apple/android/music/player/S0;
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
    c = "com.apple.android.music.player.PlayerHelper$playNext$4"
    f = "PlayerHelper.kt"
    l = {
        0x2e9
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic d:Lcom/apple/android/music/common/activity/BaseActivity;

.field public final synthetic e:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic f:LF9/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/S0;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/S0;->d:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/S0;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/S0;->f:LF9/a;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/player/S0;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/S0;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/S0;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/player/S0;->d:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/player/S0;->f:LF9/a;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/S0;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/player/S0;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/S0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/S0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/S0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/S0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/player/S0;->d:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/player/S0;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/player/S0;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, LNj/G;

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/player/S0;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, LNj/G;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/player/S0;->b:Ljava/lang/Object;

    .line 38
    .line 39
    iput v4, p0, Lcom/apple/android/music/player/S0;->a:I

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-static {v3, v2, v1, v4, p0}, Lcom/apple/android/music/utils/i;->b(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZZLgi/c;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-ne v1, v0, :cond_2

    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_2
    move-object v0, p1

    .line 50
    move-object p1, v1

    .line 51
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    const-string v1, "<this>"

    .line 58
    .line 59
    if-nez p1, :cond_3

    .line 60
    .line 61
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/player/S0;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 68
    .line 69
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_5

    .line 74
    .line 75
    new-instance p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 76
    .line 77
    invoke-direct {p1, v3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v2}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {p1, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget-object p0, p0, Lcom/apple/android/music/player/S0;->f:LF9/a;

    .line 89
    .line 90
    if-eqz p0, :cond_4

    .line 91
    .line 92
    iget-boolean v2, p0, LF9/a;->a:Z

    .line 93
    .line 94
    invoke-virtual {p1, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterOfflineContent(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 95
    .line 96
    .line 97
    iget v2, p0, LF9/a;->b:I

    .line 98
    .line 99
    invoke-virtual {p1, v2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterByContentType(I)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 100
    .line 101
    .line 102
    iget-wide v2, p0, LF9/a;->d:J

    .line 103
    .line 104
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterById(J)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 105
    .line 106
    .line 107
    :cond_4
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 108
    .line 109
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    goto :goto_2

    .line 124
    :cond_5
    new-instance p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 125
    .line 126
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;-><init>()V

    .line 127
    .line 128
    .line 129
    instance-of p1, v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 130
    .line 131
    if-eqz p1, :cond_6

    .line 132
    .line 133
    check-cast v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_6
    const/4 v3, 0x0

    .line 137
    :goto_1
    invoke-virtual {p0, v3}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->item(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-static {v2}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    sget-object p1, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lcom/apple/android/music/player/L0;->p()Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    :goto_2
    if-nez p0, :cond_7

    .line 167
    .line 168
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object p0

    .line 174
    :cond_7
    sget-object p1, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 175
    .line 176
    const/4 v0, 0x3

    .line 177
    invoke-static {p1, p0, v0}, Lcom/apple/android/music/player/L0;->a(Lcom/apple/android/music/player/L0;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 178
    .line 179
    .line 180
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0
.end method

.class public final Lcom/apple/android/music/player/T$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/T;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.player.MediaPlaybackManager$lookupCurrentItemInLibrary$1$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/Q;

.field public final synthetic b:LM6/d$b;

.field public final synthetic c:Ljava/lang/Long;

.field public final synthetic d:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/Q;LM6/d$b;Ljava/lang/Long;Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/Q;",
            "LM6/d$b;",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/T$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/T$a;->a:Lcom/apple/android/music/player/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/T$a;->b:LM6/d$b;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/T$a;->c:Ljava/lang/Long;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/T$a;->d:Lcom/apple/android/music/model/CollectionItemView;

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
    new-instance v0, Lcom/apple/android/music/player/T$a;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/T$a;->c:Ljava/lang/Long;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/player/T$a;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/T$a;->a:Lcom/apple/android/music/player/Q;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/T$a;->b:LM6/d$b;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/T$a;-><init>(Lcom/apple/android/music/player/Q;LM6/d$b;Ljava/lang/Long;Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/T$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/T$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/T$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/T$a;->b:LM6/d$b;

    .line 7
    .line 8
    invoke-virtual {p1}, LM6/d$b;->e()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object v0, p0, Lcom/apple/android/music/player/T$a;->c:Ljava/lang/Long;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iget-object v2, p0, Lcom/apple/android/music/player/T$a;->a:Lcom/apple/android/music/player/Q;

    .line 19
    .line 20
    iget-object v3, v2, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    iget-object v5, v3, Lz3/w;->d:Lz3/y;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v5, v4

    .line 29
    :goto_0
    if-eqz v5, :cond_1

    .line 30
    .line 31
    iget-object v4, v5, Lz3/y;->J:Landroid/os/Bundle;

    .line 32
    .line 33
    :cond_1
    if-eqz v3, :cond_7

    .line 34
    .line 35
    if-eqz v5, :cond_7

    .line 36
    .line 37
    if-nez v4, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    invoke-static {p1}, LM6/d$b;->a(I)LM6/d$b;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    sget-object v7, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 45
    .line 46
    if-ne v6, v7, :cond_3

    .line 47
    .line 48
    const-string v6, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 49
    .line 50
    invoke-virtual {v4, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 51
    .line 52
    .line 53
    move-result-wide v6

    .line 54
    cmp-long v6, v6, v0

    .line 55
    .line 56
    if-eqz v6, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    const-string v6, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 60
    .line 61
    invoke-virtual {v4, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    if-eqz v6, :cond_7

    .line 66
    .line 67
    invoke-static {p1}, LM6/d$b;->a(I)LM6/d$b;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    sget-object v7, LM6/d$b;->ID_TYPE_SUBSCRIPTION_STORE_ID:LM6/d$b;

    .line 72
    .line 73
    if-ne p1, v7, :cond_4

    .line 74
    .line 75
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 76
    .line 77
    .line 78
    move-result-wide v6

    .line 79
    cmp-long p1, v6, v0

    .line 80
    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_4
    new-instance p1, Landroid/os/Bundle;

    .line 85
    .line 86
    invoke-direct {p1, v4}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 87
    .line 88
    .line 89
    const-string v0, "com.apple.android.music.playback.metadata.IN_LIBRARY"

    .line 90
    .line 91
    const/4 v1, 0x2

    .line 92
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 93
    .line 94
    .line 95
    const-string v4, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 96
    .line 97
    const/4 v6, 0x1

    .line 98
    invoke-virtual {p1, v4, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    iget-object p0, p0, Lcom/apple/android/music/player/T$a;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 102
    .line 103
    if-eqz p0, :cond_6

    .line 104
    .line 105
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    if-eqz v7, :cond_5

    .line 110
    .line 111
    move v1, v6

    .line 112
    :cond_5
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    invoke-virtual {p1, v4, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 120
    .line 121
    .line 122
    :cond_6
    invoke-virtual {v3}, Lz3/w;->a()Lz3/w$b;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {v5}, Lz3/y;->a()Lz3/y$a;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    iput-object p1, v0, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 131
    .line 132
    new-instance p1, Lz3/y;

    .line 133
    .line 134
    invoke-direct {p1, v0}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 135
    .line 136
    .line 137
    iput-object p1, p0, Lz3/w$b;->k:Lz3/y;

    .line 138
    .line 139
    invoke-virtual {p0}, Lz3/w$b;->a()Lz3/w;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    const/4 p1, 0x0

    .line 144
    invoke-virtual {v2, p0, p1}, Lcom/apple/android/music/player/Q;->P(Lz3/w;I)V

    .line 145
    .line 146
    .line 147
    :cond_7
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object p0
.end method

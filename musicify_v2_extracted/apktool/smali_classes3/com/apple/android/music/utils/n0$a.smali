.class public final Lcom/apple/android/music/utils/n0$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/utils/n0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.utils.LyricsCoroutinesKt$awaitPlaybackQueuedAndSkipTo$job$1$1"
    f = "LyricsCoroutines.kt"
    l = {
        0x11f,
        0x12b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LJ4/x;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LJ4/x;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/x;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/utils/n0$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/n0$a;->b:LJ4/x;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/utils/n0$a;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/utils/n0$a;->d:Ljava/lang/String;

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
    new-instance p1, Lcom/apple/android/music/utils/n0$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/utils/n0$a;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/utils/n0$a;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/utils/n0$a;->b:LJ4/x;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/utils/n0$a;-><init>(LJ4/x;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/utils/n0$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/utils/n0$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/n0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/utils/n0$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/utils/n0$a;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/utils/n0$a;->b:LJ4/x;

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    iget-object v5, p0, Lcom/apple/android/music/utils/n0$a;->d:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    if-eq v1, v7, :cond_1

    .line 17
    .line 18
    if-ne v1, v4, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto/16 :goto_4

    .line 24
    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput v7, p0, Lcom/apple/android/music/utils/n0$a;->a:I

    .line 41
    .line 42
    new-instance p1, LRb/k;

    .line 43
    .line 44
    const/4 v1, 0x4

    .line 45
    invoke-direct {p1, v1}, LRb/k;-><init>(I)V

    .line 46
    .line 47
    .line 48
    const-string v1, "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"

    .line 49
    .line 50
    invoke-static {v1, p1, p0}, Lcom/apple/android/music/common/views/G;->f(Ljava/lang/String;Loi/a;Lgi/c;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_3

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_3
    :goto_0
    invoke-virtual {v3}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-wide/16 v8, 0x0

    .line 62
    .line 63
    iget-object v1, v3, LJ4/B;->a:Lz3/M$d;

    .line 64
    .line 65
    invoke-virtual {p1, v7, v1, v8, v9}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object p1, p1, Lz3/M$d;->c:Lz3/w;

    .line 70
    .line 71
    const-string v1, "getMediaItemAt(...)"

    .line 72
    .line 73
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p1, Lz3/w;->d:Lz3/y;

    .line 77
    .line 78
    iget-object v8, v1, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 79
    .line 80
    if-eqz v8, :cond_4

    .line 81
    .line 82
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    goto :goto_1

    .line 87
    :cond_4
    move-object v8, v6

    .line 88
    :goto_1
    iget-object v1, v1, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 89
    .line 90
    if-eqz v1, :cond_5

    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    goto :goto_2

    .line 97
    :cond_5
    move-object v1, v6

    .line 98
    :goto_2
    invoke-virtual {v2, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    if-eqz v8, :cond_6

    .line 103
    .line 104
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_8

    .line 109
    .line 110
    if-nez v5, :cond_6

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_6
    iput v4, p0, Lcom/apple/android/music/utils/n0$a;->a:I

    .line 114
    .line 115
    new-instance p1, LNj/l;

    .line 116
    .line 117
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-direct {p1, v7, p0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, LNj/l;->s()V

    .line 125
    .line 126
    .line 127
    new-instance p0, Lcom/apple/android/music/common/views/k;

    .line 128
    .line 129
    invoke-direct {p0, v3, p1}, Lcom/apple/android/music/common/views/k;-><init>(LJ4/x;LNj/l;)V

    .line 130
    .line 131
    .line 132
    new-instance v1, Lcom/apple/android/music/common/views/j;

    .line 133
    .line 134
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/common/views/j;-><init>(Lcom/apple/android/music/common/views/k;LNj/l;)V

    .line 135
    .line 136
    .line 137
    new-instance v4, Lcom/apple/android/music/common/views/i;

    .line 138
    .line 139
    invoke-direct {v4, p0, v1}, Lcom/apple/android/music/common/views/i;-><init>(Lcom/apple/android/music/common/views/k;Lcom/apple/android/music/common/views/j;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v4}, LNj/l;->u(Loi/l;)V

    .line 143
    .line 144
    .line 145
    invoke-static {p0}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v1}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1}, LNj/l;->r()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-ne p1, v0, :cond_7

    .line 156
    .line 157
    :goto_3
    return-object v0

    .line 158
    :cond_7
    :goto_4
    check-cast p1, Lz3/w;

    .line 159
    .line 160
    :cond_8
    :goto_5
    if-eqz p1, :cond_9

    .line 161
    .line 162
    iget-object p0, p1, Lz3/w;->d:Lz3/y;

    .line 163
    .line 164
    if-eqz p0, :cond_9

    .line 165
    .line 166
    iget-object p0, p0, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 167
    .line 168
    goto :goto_6

    .line 169
    :cond_9
    move-object p0, v6

    .line 170
    :goto_6
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    if-eqz p1, :cond_a

    .line 174
    .line 175
    iget-object p0, p1, Lz3/w;->d:Lz3/y;

    .line 176
    .line 177
    if-eqz p0, :cond_a

    .line 178
    .line 179
    iget-object p0, p0, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 180
    .line 181
    if-eqz p0, :cond_a

    .line 182
    .line 183
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    goto :goto_7

    .line 188
    :cond_a
    move-object p0, v6

    .line 189
    :goto_7
    invoke-virtual {v2, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result p0

    .line 193
    if-eqz p0, :cond_d

    .line 194
    .line 195
    iget-object p0, p1, Lz3/w;->d:Lz3/y;

    .line 196
    .line 197
    iget-object p0, p0, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 198
    .line 199
    if-eqz p0, :cond_b

    .line 200
    .line 201
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    :cond_b
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    if-nez p0, :cond_c

    .line 210
    .line 211
    if-nez v5, :cond_d

    .line 212
    .line 213
    :cond_c
    invoke-virtual {v3}, LJ4/B;->y()V

    .line 214
    .line 215
    .line 216
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    return-object p0

    .line 219
    :cond_d
    const-string p0, "LyricsCoroutines"

    .line 220
    .line 221
    const-string p1, "awaitPlaybackQueuedAndSkipTo(): received queue item title and artist DON\'T match desired song title and artist. Unable to skip and play desired song!"

    .line 222
    .line 223
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 224
    .line 225
    .line 226
    move-result p0

    .line 227
    new-instance p1, Ljava/lang/Integer;

    .line 228
    .line 229
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 230
    .line 231
    .line 232
    return-object p1
.end method

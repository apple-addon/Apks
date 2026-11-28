.class public final Lsa/l$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lwc/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsa/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsa/l$a$a;
    }
.end annotation


# instance fields
.field public final synthetic a:Lsa/l;


# direct methods
.method public constructor <init>(Lsa/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsa/l$a;->a:Lsa/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object p0, p0, Lsa/l$a;->a:Lsa/l;

    .line 4
    .line 5
    iget-object v2, p0, Lsa/l;->i:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lsa/l;->g:Lsa/f;

    .line 14
    .line 15
    if-eqz p0, :cond_8

    .line 16
    .line 17
    iget-object v2, p0, Lsa/f;->k:LNj/J0;

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const-string v3, "Cancel Joni attempt because the Connection pipe was closed."

    .line 22
    .line 23
    invoke-static {v2, v3}, LNj/u0;->f(LNj/r0;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iput-object v1, p0, Lsa/f;->k:LNj/J0;

    .line 27
    .line 28
    iget-object p0, p0, Lsa/f;->b:Lpa/e$a;

    .line 29
    .line 30
    iget-object p0, p0, Lpa/e$a;->a:Lpa/e;

    .line 31
    .line 32
    iget-object p0, p0, Lpa/e;->b:LY9/f;

    .line 33
    .line 34
    iget-boolean v2, p0, LY9/f;->j:Z

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    goto/16 :goto_5

    .line 40
    .line 41
    :cond_1
    iput-boolean v3, p0, LY9/f;->j:Z

    .line 42
    .line 43
    new-instance v2, LY9/f$c;

    .line 44
    .line 45
    sget-object v3, LY9/f$c$a;->RemoteEndDisconnected:LY9/f$c$a;

    .line 46
    .line 47
    invoke-direct {v2, v3}, LY9/f$c;-><init>(LY9/f$c$a;)V

    .line 48
    .line 49
    .line 50
    new-instance v3, LY9/b;

    .line 51
    .line 52
    invoke-direct {v3, p0, v0, v2}, LY9/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v3}, LY9/f;->a(Loi/l;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, LY9/f;->h:LZ9/a;

    .line 59
    .line 60
    instance-of v3, v2, Laa/a;

    .line 61
    .line 62
    if-eqz v3, :cond_2

    .line 63
    .line 64
    check-cast v2, Laa/a;

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    move-object v2, v1

    .line 68
    :goto_0
    if-eqz v2, :cond_3

    .line 69
    .line 70
    iget-object v3, v2, Laa/a;->c:Ljava/util/ArrayList;

    .line 71
    .line 72
    monitor-enter v3

    .line 73
    :try_start_0
    iget-object v2, v2, Laa/a;->c:Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-static {v2}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    monitor-exit v3

    .line 80
    check-cast v2, Ljava/lang/Iterable;

    .line 81
    .line 82
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_3

    .line 91
    .line 92
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    check-cast v3, LZ9/a$a;

    .line 97
    .line 98
    invoke-interface {v3}, LZ9/a$a;->a()V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :catchall_0
    move-exception p0

    .line 103
    monitor-exit v3

    .line 104
    throw p0

    .line 105
    :cond_3
    iget-object v2, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 106
    .line 107
    invoke-interface {v2, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    if-eqz v2, :cond_4

    .line 112
    .line 113
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    goto :goto_2

    .line 118
    :cond_4
    move-object v3, v1

    .line 119
    :goto_2
    instance-of v4, v3, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 120
    .line 121
    if-eqz v4, :cond_5

    .line 122
    .line 123
    check-cast v3, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_5
    move-object v3, v1

    .line 127
    :goto_3
    if-eqz v3, :cond_6

    .line 128
    .line 129
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getRadioStationId()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    goto :goto_4

    .line 134
    :cond_6
    move-object v3, v1

    .line 135
    :goto_4
    if-eqz v2, :cond_7

    .line 136
    .line 137
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    if-eqz v4, :cond_7

    .line 142
    .line 143
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 144
    .line 145
    .line 146
    :cond_7
    if-eqz v2, :cond_8

    .line 147
    .line 148
    if-eqz v3, :cond_8

    .line 149
    .line 150
    const-string v2, "ra."

    .line 151
    .line 152
    invoke-static {v3, v2, v0}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_8

    .line 157
    .line 158
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 159
    .line 160
    sget-object v0, LXj/b;->b:LXj/b;

    .line 161
    .line 162
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    new-instance v2, LY9/f$d;

    .line 167
    .line 168
    invoke-direct {v2, p0, v3, v1}, LY9/f$d;-><init>(LY9/f;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 169
    .line 170
    .line 171
    const/4 p0, 0x3

    .line 172
    invoke-static {v0, v1, v1, v2, p0}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 173
    .line 174
    .line 175
    :cond_8
    :goto_5
    return-void
.end method

.method public final b(Lwc/b$b;Lwc/b$b;)V
    .locals 6

    .line 1
    const-string v0, "oldState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newState"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lsa/l$a;->a:Lsa/l;

    .line 12
    .line 13
    iget-object v0, p0, Lsa/l;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    sget-object p1, Lsa/l$a$a;->a:[I

    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    aget p1, p1, v0

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    const/4 v1, 0x3

    .line 31
    const/4 v2, 0x0

    .line 32
    if-eq p1, v0, :cond_4

    .line 33
    .line 34
    const/4 v0, 0x2

    .line 35
    if-eq p1, v0, :cond_0

    .line 36
    .line 37
    goto/16 :goto_0

    .line 38
    .line 39
    :cond_0
    iget-object p1, p0, Lsa/l;->g:Lsa/f;

    .line 40
    .line 41
    if-eqz p1, :cond_6

    .line 42
    .line 43
    new-instance v0, Ljava/lang/RuntimeException;

    .line 44
    .line 45
    const-string v3, "TODO: way to pull out of groupActivity?"

    .line 46
    .line 47
    invoke-direct {v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v3, p1, Lsa/f;->a:Lsa/l;

    .line 51
    .line 52
    iget-object v4, v3, Lsa/l;->d:Lwc/b;

    .line 53
    .line 54
    const-string v5, "groupActivities"

    .line 55
    .line 56
    if-eqz v4, :cond_3

    .line 57
    .line 58
    invoke-interface {v4}, Lwc/b;->state()Lwc/b$b;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    iget-object v3, v3, Lsa/l;->d:Lwc/b;

    .line 69
    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    invoke-interface {v3}, Lwc/b;->state()Lwc/b$b;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    sget-object v4, Lwc/b$b;->ERROR:Lwc/b$b;

    .line 77
    .line 78
    iget-object v5, p1, Lsa/f;->b:Lpa/e$a;

    .line 79
    .line 80
    if-ne v3, v4, :cond_1

    .line 81
    .line 82
    iget v3, p1, Lsa/f;->h:I

    .line 83
    .line 84
    if-lez v3, :cond_1

    .line 85
    .line 86
    add-int/lit8 v3, v3, -0x1

    .line 87
    .line 88
    iput v3, p1, Lsa/f;->h:I

    .line 89
    .line 90
    sget-object v3, Lsa/f$a;->ReConnecting:Lsa/f$a;

    .line 91
    .line 92
    iget-object v4, p1, Lsa/f;->d:Lsa/f$a;

    .line 93
    .line 94
    iput-object v3, p1, Lsa/f;->d:Lsa/f$a;

    .line 95
    .line 96
    invoke-virtual {v5, v4, v3}, Lpa/e$a;->a(Lsa/f$a;Lsa/f$a;)V

    .line 97
    .line 98
    .line 99
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 100
    .line 101
    sget-object v3, LXj/b;->b:LXj/b;

    .line 102
    .line 103
    invoke-static {v3}, LNj/H;->a(Lei/e;)LUj/d;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    new-instance v4, Lsa/i;

    .line 108
    .line 109
    invoke-direct {v4, p1, v2}, Lsa/i;-><init>(Lsa/f;Lkotlin/coroutines/Continuation;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v3, v2, v2, v4, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 113
    .line 114
    .line 115
    :cond_1
    iget-object p1, v5, Lpa/e$a;->a:Lpa/e;

    .line 116
    .line 117
    iget-object v1, p1, Lpa/e;->d:Ljava/lang/String;

    .line 118
    .line 119
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    iget-object p1, p1, Lpa/e;->b:LY9/f;

    .line 123
    .line 124
    invoke-virtual {p1, v0}, LY9/f;->b(Ljava/lang/Exception;)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_2
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw v2

    .line 132
    :cond_3
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw v2

    .line 136
    :cond_4
    iget-object p1, p0, Lsa/l;->g:Lsa/f;

    .line 137
    .line 138
    if-eqz p1, :cond_6

    .line 139
    .line 140
    iget-object v0, p1, Lsa/f;->k:LNj/J0;

    .line 141
    .line 142
    if-eqz v0, :cond_5

    .line 143
    .line 144
    const-string v3, "Cancel previous handshake job because a new one is about to start"

    .line 145
    .line 146
    invoke-static {v0, v3}, LNj/u0;->f(LNj/r0;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    :cond_5
    iput-object v2, p1, Lsa/f;->k:LNj/J0;

    .line 150
    .line 151
    iget-object v0, p1, Lsa/f;->j:Lpa/a;

    .line 152
    .line 153
    if-eqz v0, :cond_6

    .line 154
    .line 155
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 156
    .line 157
    sget-object v3, LXj/b;->b:LXj/b;

    .line 158
    .line 159
    invoke-static {v3}, LNj/H;->a(Lei/e;)LUj/d;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    new-instance v4, Lsa/h;

    .line 164
    .line 165
    invoke-direct {v4, p1, v0, v2}, Lsa/h;-><init>(Lsa/f;Lpa/a;Lkotlin/coroutines/Continuation;)V

    .line 166
    .line 167
    .line 168
    invoke-static {v3, v2, v2, v4, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    iput-object v0, p1, Lsa/f;->k:LNj/J0;

    .line 173
    .line 174
    :cond_6
    :goto_0
    iget-object p0, p0, Lsa/l;->i:Ljava/util/ArrayList;

    .line 175
    .line 176
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 177
    .line 178
    .line 179
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    new-instance p1, Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    :cond_7
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_8

    .line 196
    .line 197
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    check-cast v1, Lsa/l$b;

    .line 202
    .line 203
    iget-object v2, v1, Lsa/l$b;->a:LBa/q;

    .line 204
    .line 205
    invoke-virtual {v2, p2}, LBa/q;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    check-cast v2, Ljava/lang/Boolean;

    .line 210
    .line 211
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-eqz v2, :cond_7

    .line 216
    .line 217
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    iget-object v2, v1, Lsa/l$b;->b:LV/t;

    .line 221
    .line 222
    invoke-virtual {v2}, LV/t;->invoke()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    goto :goto_1

    .line 229
    :cond_8
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 230
    .line 231
    .line 232
    return-void
.end method

.method public final c([B)V
    .locals 14

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object p0, p0, Lsa/l$a;->a:Lsa/l;

    .line 5
    .line 6
    iget-object v3, p0, Lsa/l;->b:Ljava/lang/String;

    .line 7
    .line 8
    iget-object v3, p0, Lsa/l;->e:Lsa/d;

    .line 9
    .line 10
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v3, v3, Lsa/d;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v3, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-static {p1}, Lbi/n;->i0([B)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/util/Collection;

    .line 22
    .line 23
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lsa/l;->e:Lsa/d;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    new-instance v3, Lsa/c;

    .line 32
    .line 33
    invoke-direct {v3, p1}, Lsa/c;-><init>(Lsa/d;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    :goto_0
    invoke-virtual {v3}, Lsa/c;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1e

    .line 41
    .line 42
    invoke-virtual {v3}, Lsa/c;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, [B

    .line 47
    .line 48
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v4, p1}, Lcom/google/protobuf/a$a;->mergeFrom([B)Lcom/google/protobuf/a$a;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 57
    .line 58
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 59
    .line 60
    .line 61
    move-result-object p1
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_1

    .line 62
    iget-object v4, p0, Lsa/l;->b:Ljava/lang/String;

    .line 63
    .line 64
    new-instance v5, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v6, "Received msg: "

    .line 67
    .line 68
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-static {v4, v5}, LGj/a;->r(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getReplyIdentifier()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    const-string v5, "getReplyIdentifier(...)"

    .line 86
    .line 87
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :try_start_1
    invoke-static {v4}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 91
    .line 92
    .line 93
    move-result-object v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 94
    goto :goto_1

    .line 95
    :catch_0
    const/4 v4, 0x0

    .line 96
    :goto_1
    if-nez v4, :cond_1b

    .line 97
    .line 98
    iget-object v4, p0, Lsa/l;->g:Lsa/f;

    .line 99
    .line 100
    if-eqz v4, :cond_0

    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasDeviceInfoMessage()Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    iget-object v6, v4, Lsa/f;->b:Lpa/e$a;

    .line 107
    .line 108
    iget-object v7, v6, Lpa/e$a;->a:Lpa/e;

    .line 109
    .line 110
    if-eqz v5, :cond_1

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getDeviceInfoMessage()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    const-string v8, "getDeviceInfoMessage(...)"

    .line 117
    .line 118
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    iget-object v8, v7, Lpa/e;->b:LY9/f;

    .line 122
    .line 123
    invoke-virtual {v5}, Lcom/google/protobuf/a;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasSetStateMessage()Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    iget-object v8, v4, Lsa/f;->e:Lra/a;

    .line 131
    .line 132
    if-eqz v5, :cond_16

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueue()Z

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    const-string v9, "getPlaybackQueue(...)"

    .line 143
    .line 144
    if-eqz v5, :cond_4

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getQueueIdentifier()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlaybackQueueRequest()Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    if-eqz v5, :cond_2

    .line 173
    .line 174
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    iget-object v5, v7, Lpa/e;->b:LY9/f;

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    iget-object v7, v6, Lpa/e$a;->a:Lpa/e;

    .line 200
    .line 201
    iget-object v7, v7, Lpa/e;->e:Lsa/f;

    .line 202
    .line 203
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    iget-object v7, v7, Lsa/f;->e:Lra/a;

    .line 207
    .line 208
    invoke-static {v7, v5}, LF2/a;->k(Lra/a;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 209
    .line 210
    .line 211
    iget-object v7, v6, Lpa/e$a;->a:Lpa/e;

    .line 212
    .line 213
    iget-object v7, v7, Lpa/e;->f:Lpa/d;

    .line 214
    .line 215
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 219
    .line 220
    .line 221
    move-result v10

    .line 222
    move v11, v2

    .line 223
    :goto_2
    if-ge v11, v10, :cond_3

    .line 224
    .line 225
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 226
    .line 227
    .line 228
    move-result-object v12

    .line 229
    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v12

    .line 233
    check-cast v12, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 234
    .line 235
    monitor-enter v7

    .line 236
    :try_start_2
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v7, v12}, Lpa/d;->a(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 240
    .line 241
    .line 242
    sget-object v12, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 243
    .line 244
    monitor-exit v7

    .line 245
    add-int/2addr v11, v1

    .line 246
    goto :goto_2

    .line 247
    :catchall_0
    move-exception p0

    .line 248
    monitor-exit v7

    .line 249
    throw p0

    .line 250
    :cond_3
    iget-object v7, v6, Lpa/e$a;->a:Lpa/e;

    .line 251
    .line 252
    iget-object v7, v7, Lpa/e;->b:LY9/f;

    .line 253
    .line 254
    invoke-virtual {v7, v5}, LY9/f;->e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 255
    .line 256
    .line 257
    :cond_4
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackState()Z

    .line 262
    .line 263
    .line 264
    move-result v5

    .line 265
    const-string v7, "getSupportedCommands(...)"

    .line 266
    .line 267
    if-eqz v5, :cond_a

    .line 268
    .line 269
    iget-object v5, v8, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 270
    .line 271
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 272
    .line 273
    .line 274
    move-result-object v10

    .line 275
    const-string v11, "getSetStateMessage(...)"

    .line 276
    .line 277
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackState()Z

    .line 281
    .line 282
    .line 283
    move-result v11

    .line 284
    const-string v12, "<set-?>"

    .line 285
    .line 286
    if-eqz v11, :cond_5

    .line 287
    .line 288
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackState()Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 289
    .line 290
    .line 291
    move-result-object v11

    .line 292
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    iput-object v11, v8, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 296
    .line 297
    :cond_5
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasNowPlayingInfo()Z

    .line 298
    .line 299
    .line 300
    move-result v11

    .line 301
    if-eqz v11, :cond_7

    .line 302
    .line 303
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getNowPlayingInfo()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 304
    .line 305
    .line 306
    move-result-object v11

    .line 307
    const-string v13, "getNowPlayingInfo(...)"

    .line 308
    .line 309
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v11}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRepeatMode()Z

    .line 313
    .line 314
    .line 315
    move-result v13

    .line 316
    if-eqz v13, :cond_6

    .line 317
    .line 318
    invoke-virtual {v11}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 319
    .line 320
    .line 321
    move-result-object v13

    .line 322
    invoke-static {v13, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    iput-object v13, v8, Lra/a;->c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 326
    .line 327
    :cond_6
    invoke-virtual {v11}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasShuffleMode()Z

    .line 328
    .line 329
    .line 330
    move-result v13

    .line 331
    if-eqz v13, :cond_7

    .line 332
    .line 333
    invoke-virtual {v11}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 334
    .line 335
    .line 336
    move-result-object v11

    .line 337
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    iput-object v11, v8, Lra/a;->d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 341
    .line 342
    :cond_7
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasPlaybackQueue()Z

    .line 343
    .line 344
    .line 345
    move-result v11

    .line 346
    if-eqz v11, :cond_8

    .line 347
    .line 348
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getPlaybackQueue()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 349
    .line 350
    .line 351
    move-result-object v11

    .line 352
    invoke-static {v11, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    invoke-static {v8, v11}, LF2/a;->k(Lra/a;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 356
    .line 357
    .line 358
    :cond_8
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasSupportedCommands()Z

    .line 359
    .line 360
    .line 361
    move-result v9

    .line 362
    if-eqz v9, :cond_9

    .line 363
    .line 364
    invoke-virtual {v10}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 365
    .line 366
    .line 367
    move-result-object v9

    .line 368
    invoke-static {v9, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    invoke-static {v8, v9}, LF2/a;->l(Lra/a;Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;)V

    .line 372
    .line 373
    .line 374
    :cond_9
    invoke-virtual {v8}, Lra/a;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    iget-object v9, v8, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 378
    .line 379
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 380
    .line 381
    .line 382
    const-string v10, "oldState"

    .line 383
    .line 384
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    const-string v10, "newState"

    .line 388
    .line 389
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    iget-object v10, v6, Lpa/e$a;->a:Lpa/e;

    .line 393
    .line 394
    iget-object v10, v10, Lpa/e;->b:LY9/f;

    .line 395
    .line 396
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 397
    .line 398
    .line 399
    const-string v11, "oldState"

    .line 400
    .line 401
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    const-string v11, "newState"

    .line 405
    .line 406
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    invoke-virtual {v9}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    new-instance v11, LY9/c;

    .line 416
    .line 417
    invoke-direct {v11, v10, v5, v9, v2}, LY9/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v10, v11}, LY9/f;->a(Loi/l;)V

    .line 421
    .line 422
    .line 423
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 424
    .line 425
    .line 426
    move-result-object v5

    .line 427
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getNowPlayingInfo()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 428
    .line 429
    .line 430
    move-result-object v5

    .line 431
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasShuffleMode()Z

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    if-nez v5, :cond_b

    .line 436
    .line 437
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 438
    .line 439
    .line 440
    move-result-object v5

    .line 441
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getNowPlayingInfo()Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;

    .line 442
    .line 443
    .line 444
    move-result-object v5

    .line 445
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/NowPlayingInfoProtobuf;->hasRepeatMode()Z

    .line 446
    .line 447
    .line 448
    move-result v5

    .line 449
    if-eqz v5, :cond_c

    .line 450
    .line 451
    :cond_b
    iget-object v5, v8, Lra/a;->d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 452
    .line 453
    iget-object v9, v8, Lra/a;->c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 454
    .line 455
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 456
    .line 457
    .line 458
    const-string v10, "shuffleMode"

    .line 459
    .line 460
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    const-string v10, "repeatMode"

    .line 464
    .line 465
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    iget-object v10, v6, Lpa/e$a;->a:Lpa/e;

    .line 469
    .line 470
    iget-object v10, v10, Lpa/e;->b:LY9/f;

    .line 471
    .line 472
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 473
    .line 474
    .line 475
    const-string v11, "shuffleMode"

    .line 476
    .line 477
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    const-string v11, "repeatMode"

    .line 481
    .line 482
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v9}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    iget-object v10, v10, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 492
    .line 493
    invoke-static {v5}, Lba/a;->e(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)I

    .line 494
    .line 495
    .line 496
    move-result v5

    .line 497
    invoke-interface {v10, v5, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setShuffleMode(IZ)V

    .line 498
    .line 499
    .line 500
    invoke-static {v9}, Lba/a;->d(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)I

    .line 501
    .line 502
    .line 503
    move-result v5

    .line 504
    invoke-interface {v10, v5}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setRepeatMode(I)V

    .line 505
    .line 506
    .line 507
    :cond_c
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->hasSupportedCommands()Z

    .line 512
    .line 513
    .line 514
    move-result v5

    .line 515
    if-eqz v5, :cond_16

    .line 516
    .line 517
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 518
    .line 519
    .line 520
    move-result-object v5

    .line 521
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 522
    .line 523
    .line 524
    move-result-object v5

    .line 525
    iput-object v5, v4, Lsa/f;->f:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 526
    .line 527
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getSetStateMessage()Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;

    .line 528
    .line 529
    .line 530
    move-result-object v5

    .line 531
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/SetStateMessageProtobuf;->getSupportedCommands()Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 532
    .line 533
    .line 534
    move-result-object v5

    .line 535
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    invoke-static {v8, v5}, LF2/a;->l(Lra/a;Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;)V

    .line 539
    .line 540
    .line 541
    iget-object v5, v4, Lsa/f;->f:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 542
    .line 543
    const-string v7, "supportedCommands"

    .line 544
    .line 545
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 549
    .line 550
    .line 551
    const-string v7, "newSupportedCommands"

    .line 552
    .line 553
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    iget-object v7, v6, Lpa/e$a;->a:Lpa/e;

    .line 557
    .line 558
    iget-object v7, v7, Lpa/e;->b:LY9/f;

    .line 559
    .line 560
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 561
    .line 562
    .line 563
    const-string v9, "newSupportedCommands"

    .line 564
    .line 565
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    iget-object v9, v7, LY9/f;->f:Lpa/e;

    .line 569
    .line 570
    if-eqz v9, :cond_d

    .line 571
    .line 572
    iget-object v9, v9, Lpa/e;->e:Lsa/f;

    .line 573
    .line 574
    iget-object v9, v9, Lsa/f;->e:Lra/a;

    .line 575
    .line 576
    if-eqz v9, :cond_d

    .line 577
    .line 578
    iget-object v9, v9, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 579
    .line 580
    if-eqz v9, :cond_d

    .line 581
    .line 582
    invoke-static {v9}, Lba/a;->f(Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;)I

    .line 583
    .line 584
    .line 585
    move-result v9

    .line 586
    goto :goto_4

    .line 587
    :cond_d
    move v9, v0

    .line 588
    :goto_4
    new-instance v10, LY9/d;

    .line 589
    .line 590
    invoke-direct {v10, v7, v9}, LY9/d;-><init>(LY9/f;I)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v7, v10}, LY9/f;->a(Loi/l;)V

    .line 594
    .line 595
    .line 596
    sget-object v9, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_ChangeRepeatMode:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 597
    .line 598
    invoke-static {v5, v9}, LGj/f;->e(Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 599
    .line 600
    .line 601
    move-result-object v9

    .line 602
    iget-object v10, v7, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 603
    .line 604
    if-eqz v9, :cond_f

    .line 605
    .line 606
    invoke-virtual {v9}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getRepeatMode()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 607
    .line 608
    .line 609
    move-result-object v9

    .line 610
    if-eqz v9, :cond_f

    .line 611
    .line 612
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetRepeatMode()Z

    .line 613
    .line 614
    .line 615
    move-result v11

    .line 616
    if-eqz v11, :cond_e

    .line 617
    .line 618
    invoke-static {v9}, Lba/a;->d(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)I

    .line 619
    .line 620
    .line 621
    invoke-static {v9}, Lba/a;->d(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)I

    .line 622
    .line 623
    .line 624
    move-result v9

    .line 625
    invoke-interface {v10, v9}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setRepeatMode(I)V

    .line 626
    .line 627
    .line 628
    goto :goto_5

    .line 629
    :cond_e
    invoke-static {v9}, Lba/a;->d(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)I

    .line 630
    .line 631
    .line 632
    iput-boolean v1, v7, LY9/f;->k:Z

    .line 633
    .line 634
    :cond_f
    :goto_5
    sget-object v9, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_ChangeShuffleMode:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 635
    .line 636
    invoke-static {v5, v9}, LGj/f;->e(Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 637
    .line 638
    .line 639
    move-result-object v9

    .line 640
    if-eqz v9, :cond_11

    .line 641
    .line 642
    invoke-virtual {v9}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getShuffleMode()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 643
    .line 644
    .line 645
    move-result-object v9

    .line 646
    if-eqz v9, :cond_11

    .line 647
    .line 648
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetShuffleMode()Z

    .line 649
    .line 650
    .line 651
    move-result v11

    .line 652
    if-eqz v11, :cond_10

    .line 653
    .line 654
    invoke-static {v9}, Lba/a;->e(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)I

    .line 655
    .line 656
    .line 657
    invoke-static {v9}, Lba/a;->e(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)I

    .line 658
    .line 659
    .line 660
    move-result v9

    .line 661
    invoke-interface {v10, v9, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setShuffleMode(IZ)V

    .line 662
    .line 663
    .line 664
    goto :goto_6

    .line 665
    :cond_10
    invoke-static {v9}, Lba/a;->e(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)I

    .line 666
    .line 667
    .line 668
    iput-boolean v1, v7, LY9/f;->k:Z

    .line 669
    .line 670
    :cond_11
    :goto_6
    sget-object v9, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_ChangeQueueEndAction:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 671
    .line 672
    invoke-static {v5, v9}, LGj/f;->e(Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 673
    .line 674
    .line 675
    move-result-object v5

    .line 676
    if-eqz v5, :cond_12

    .line 677
    .line 678
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getCurrentQueueEndAction()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 679
    .line 680
    .line 681
    move-result-object v5

    .line 682
    if-nez v5, :cond_13

    .line 683
    .line 684
    :cond_12
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->Reset:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 685
    .line 686
    :cond_13
    sget-object v9, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->AutoPlay:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 687
    .line 688
    if-ne v5, v9, :cond_14

    .line 689
    .line 690
    move v5, v1

    .line 691
    goto :goto_7

    .line 692
    :cond_14
    move v5, v2

    .line 693
    :goto_7
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetContinuousPlaybackMode()Z

    .line 694
    .line 695
    .line 696
    move-result v9

    .line 697
    if-eqz v9, :cond_15

    .line 698
    .line 699
    invoke-interface {v10, v5}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setContinuousPlaybackState(Z)V

    .line 700
    .line 701
    .line 702
    goto :goto_8

    .line 703
    :cond_15
    iput-boolean v1, v7, LY9/f;->k:Z

    .line 704
    .line 705
    :cond_16
    :goto_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasUpdateContentItemMessage()Z

    .line 706
    .line 707
    .line 708
    move-result v5

    .line 709
    if-eqz v5, :cond_19

    .line 710
    .line 711
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 712
    .line 713
    .line 714
    move-result-object v5

    .line 715
    const-string v7, "getUpdateContentItemMessage(...)"

    .line 716
    .line 717
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 718
    .line 719
    .line 720
    const-string v9, "<this>"

    .line 721
    .line 722
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getContentItemsCount()I

    .line 726
    .line 727
    .line 728
    move-result v9

    .line 729
    if-lez v9, :cond_17

    .line 730
    .line 731
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getContentItemsList()Ljava/util/List;

    .line 732
    .line 733
    .line 734
    move-result-object v5

    .line 735
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 736
    .line 737
    .line 738
    move-result-object v5

    .line 739
    check-cast v5, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 740
    .line 741
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasMetadata()Z

    .line 742
    .line 743
    .line 744
    move-result v9

    .line 745
    if-eqz v9, :cond_17

    .line 746
    .line 747
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 748
    .line 749
    .line 750
    move-result-object v5

    .line 751
    const-string v9, "getMetadata(...)"

    .line 752
    .line 753
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 754
    .line 755
    .line 756
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->hasPlaybackRate()Z

    .line 757
    .line 758
    .line 759
    move-result v9

    .line 760
    if-eqz v9, :cond_17

    .line 761
    .line 762
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackRate()F

    .line 763
    .line 764
    .line 765
    move-result v5

    .line 766
    float-to-double v9, v5

    .line 767
    iput-wide v9, v8, Lra/a;->b:D

    .line 768
    .line 769
    :cond_17
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getUpdateContentItemMessage()Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;

    .line 770
    .line 771
    .line 772
    move-result-object v5

    .line 773
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    iget-object v7, v6, Lpa/e$a;->a:Lpa/e;

    .line 777
    .line 778
    iget-object v7, v7, Lpa/e;->f:Lpa/d;

    .line 779
    .line 780
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 781
    .line 782
    .line 783
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getContentItemsCount()I

    .line 784
    .line 785
    .line 786
    move-result v9

    .line 787
    move v10, v2

    .line 788
    :goto_9
    if-ge v10, v9, :cond_18

    .line 789
    .line 790
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getContentItemsList()Ljava/util/List;

    .line 791
    .line 792
    .line 793
    move-result-object v11

    .line 794
    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 795
    .line 796
    .line 797
    move-result-object v11

    .line 798
    check-cast v11, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 799
    .line 800
    monitor-enter v7

    .line 801
    :try_start_3
    invoke-static {v11}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 802
    .line 803
    .line 804
    invoke-virtual {v7, v11}, Lpa/d;->a(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V

    .line 805
    .line 806
    .line 807
    sget-object v11, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 808
    .line 809
    monitor-exit v7

    .line 810
    add-int/2addr v10, v1

    .line 811
    goto :goto_9

    .line 812
    :catchall_1
    move-exception p0

    .line 813
    monitor-exit v7

    .line 814
    throw p0

    .line 815
    :cond_18
    iget-object v6, v6, Lpa/e$a;->a:Lpa/e;

    .line 816
    .line 817
    iget-object v6, v6, Lpa/e;->b:LY9/f;

    .line 818
    .line 819
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 820
    .line 821
    .line 822
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/UpdateContentItemMessageProtobuf;->getContentItemsCount()I

    .line 823
    .line 824
    .line 825
    new-instance v7, LP/e;

    .line 826
    .line 827
    invoke-direct {v7, v6, v0, v5}, LP/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 828
    .line 829
    .line 830
    invoke-virtual {v6, v7}, LY9/f;->a(Loi/l;)V

    .line 831
    .line 832
    .line 833
    :cond_19
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->hasPlayerClientParticipantsUpdateMessage()Z

    .line 834
    .line 835
    .line 836
    move-result v5

    .line 837
    if-eqz v5, :cond_1a

    .line 838
    .line 839
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->getPlayerClientParticipantsUpdateMessage()Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 840
    .line 841
    .line 842
    move-result-object p1

    .line 843
    iput-object p1, v4, Lsa/f;->l:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 844
    .line 845
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getParticipantsCount()I

    .line 846
    .line 847
    .line 848
    :cond_1a
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 849
    .line 850
    .line 851
    goto/16 :goto_0

    .line 852
    .line 853
    :cond_1b
    new-instance v5, Ljava/util/ArrayList;

    .line 854
    .line 855
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 856
    .line 857
    .line 858
    monitor-enter p0

    .line 859
    :try_start_4
    iget-object v6, p0, Lsa/l;->f:Ljava/util/Map;

    .line 860
    .line 861
    const-string v7, "waitingReply"

    .line 862
    .line 863
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 867
    .line 868
    .line 869
    move-result-object v6

    .line 870
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 871
    .line 872
    .line 873
    move-result-object v6

    .line 874
    :cond_1c
    :goto_a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 875
    .line 876
    .line 877
    move-result v7

    .line 878
    if-eqz v7, :cond_1d

    .line 879
    .line 880
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object v7

    .line 884
    check-cast v7, Ljava/util/Map$Entry;

    .line 885
    .line 886
    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v8

    .line 890
    check-cast v8, Ljava/util/UUID;

    .line 891
    .line 892
    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 893
    .line 894
    .line 895
    move-result-object v7

    .line 896
    check-cast v7, Loi/l;

    .line 897
    .line 898
    invoke-virtual {v4, v8}, Ljava/util/UUID;->compareTo(Ljava/util/UUID;)I

    .line 899
    .line 900
    .line 901
    move-result v9

    .line 902
    if-nez v9, :cond_1c

    .line 903
    .line 904
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 905
    .line 906
    .line 907
    new-instance v8, Lkotlin/Pair;

    .line 908
    .line 909
    invoke-direct {v8, p1, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 910
    .line 911
    .line 912
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 913
    .line 914
    .line 915
    invoke-interface {v6}, Ljava/util/Iterator;->remove()V

    .line 916
    .line 917
    .line 918
    goto :goto_a

    .line 919
    :catchall_2
    move-exception p1

    .line 920
    goto :goto_c

    .line 921
    :cond_1d
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 922
    .line 923
    monitor-exit p0

    .line 924
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 925
    .line 926
    .line 927
    move-result-object p1

    .line 928
    :goto_b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 929
    .line 930
    .line 931
    move-result v4

    .line 932
    if-eqz v4, :cond_0

    .line 933
    .line 934
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 935
    .line 936
    .line 937
    move-result-object v4

    .line 938
    check-cast v4, Lkotlin/Pair;

    .line 939
    .line 940
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v5

    .line 944
    check-cast v5, Loi/l;

    .line 945
    .line 946
    invoke-virtual {v4}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 947
    .line 948
    .line 949
    move-result-object v4

    .line 950
    invoke-interface {v5, v4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 951
    .line 952
    .line 953
    goto :goto_b

    .line 954
    :goto_c
    monitor-exit p0

    .line 955
    throw p1

    .line 956
    :catch_1
    move-exception v0

    .line 957
    iget-object p0, p0, Lsa/l;->b:Ljava/lang/String;

    .line 958
    .line 959
    invoke-static {p1}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 960
    .line 961
    .line 962
    move-result-object p1

    .line 963
    const-string v1, "toString(...)"

    .line 964
    .line 965
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 966
    .line 967
    .line 968
    invoke-static {p0, p1}, LGj/a;->r(Ljava/lang/String;Ljava/lang/String;)V

    .line 969
    .line 970
    .line 971
    throw v0

    .line 972
    :cond_1e
    return-void
.end method

.method public final d([Lwc/a;)V
    .locals 4

    .line 1
    const-string v0, "participants"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lsa/l$a;->a:Lsa/l;

    .line 7
    .line 8
    iget-object v1, p0, Lsa/l;->b:Ljava/lang/String;

    .line 9
    .line 10
    array-length v1, p1

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_0

    .line 13
    .line 14
    aget-object v3, p1, v2

    .line 15
    .line 16
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p0, p0, Lsa/l;->g:Lsa/f;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    iput-object p1, p0, Lsa/f;->g:[Lwc/a;

    .line 27
    .line 28
    iget-object p0, p0, Lsa/f;->b:Lpa/e$a;

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lpa/e$a;->a:Lpa/e;

    .line 37
    .line 38
    iget-object p0, p0, Lpa/e;->b:LY9/f;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 47
    .line 48
    sget-object v0, LXj/b;->b:LXj/b;

    .line 49
    .line 50
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, LY9/f$e;

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-direct {v1, p1, p0, v2}, LY9/f$e;-><init>([Lwc/a;LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 58
    .line 59
    .line 60
    const/4 p0, 0x3

    .line 61
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void
.end method

.class public final Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;
.super Landroidx/work/Worker;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/work/Worker;",
        "LDh/e<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;",
        "Landroidx/work/Worker;",
        "LDh/e;",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "workerParameters",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "medialibrary_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:LHh/i;

.field public final b:Ljava/util/concurrent/CountDownLatch;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "workerParameters"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    invoke-direct {p1, p2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;->b:Ljava/util/concurrent/CountDownLatch;

    .line 21
    .line 22
    return-void
.end method

.method public static g()V
    .locals 11

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v2, Ljava/util/concurrent/Semaphore;

    .line 11
    .line 12
    invoke-direct {v2, v1}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 13
    .line 14
    .line 15
    new-instance v3, Lkotlin/jvm/internal/F;

    .line 16
    .line 17
    invoke-direct {v3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v4, LN6/i$a;

    .line 21
    .line 22
    invoke-direct {v4}, LN6/i$a;-><init>()V

    .line 23
    .line 24
    .line 25
    sget-object v5, LN6/i$b;->APPLE_MUSIC_PLAYLISTS:LN6/i$b;

    .line 26
    .line 27
    invoke-virtual {v4, v5}, LN6/i$a;->b(LN6/i$b;)V

    .line 28
    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    iput-boolean v5, v4, LN6/i$a;->p:Z

    .line 32
    .line 33
    new-instance v5, LH6/b;

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-direct {v5, v3, v6, v2}, LH6/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    new-instance v6, LG8/t;

    .line 40
    .line 41
    const/4 v7, 0x1

    .line 42
    invoke-direct {v6, v2, v7}, LG8/t;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4}, LN6/i$a;->a()LN6/g;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 50
    .line 51
    invoke-virtual {v0, v4}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sget-object v4, LWh/a;->c:LOh/f;

    .line 56
    .line 57
    invoke-virtual {v0, v4}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, v5, v6}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/util/concurrent/Semaphore;->acquire()V

    .line 65
    .line 66
    .line 67
    iget-object v0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Lcom/apple/android/medialibrary/results/l;

    .line 70
    .line 71
    :goto_0
    if-nez v0, :cond_1

    .line 72
    .line 73
    goto/16 :goto_4

    .line 74
    .line 75
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-lez v2, :cond_9

    .line 80
    .line 81
    new-instance v2, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 84
    .line 85
    .line 86
    new-instance v3, Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-ltz v4, :cond_5

    .line 96
    .line 97
    :goto_1
    invoke-virtual {v0, v1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    check-cast v5, Lcom/apple/android/music/model/Playlist;

    .line 102
    .line 103
    if-eqz v5, :cond_4

    .line 104
    .line 105
    invoke-virtual {v5}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 106
    .line 107
    .line 108
    move-result-wide v6

    .line 109
    const-wide/16 v8, 0x0

    .line 110
    .line 111
    cmp-long v6, v6, v8

    .line 112
    .line 113
    if-eqz v6, :cond_4

    .line 114
    .line 115
    invoke-virtual {v5}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSubscribed()Z

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    if-nez v6, :cond_2

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_2
    invoke-virtual {v5}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    sget-object v6, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 126
    .line 127
    sget-object v7, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 128
    .line 129
    invoke-virtual {v5}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 130
    .line 131
    .line 132
    move-result-wide v8

    .line 133
    new-instance v10, LM6/d;

    .line 134
    .line 135
    invoke-direct {v10, v6, v7, v8, v9}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v5}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    if-eqz v5, :cond_3

    .line 143
    .line 144
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_3
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    :cond_4
    :goto_2
    if-eq v1, v4, :cond_5

    .line 152
    .line 153
    add-int/lit8 v1, v1, 0x1

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_5
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->SubscribedPlaylistTTL:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 157
    .line 158
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    if-eqz v1, :cond_7

    .line 163
    .line 164
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 165
    .line 166
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    if-nez v4, :cond_6

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_6
    invoke-virtual {v1, v2, v0}, Lcom/apple/android/medialibrary/library/a;->w0(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$g;)Lzh/m;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    new-instance v1, LH6/c;

    .line 178
    .line 179
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 180
    .line 181
    .line 182
    new-instance v2, LH6/d;

    .line 183
    .line 184
    const/4 v4, 0x0

    .line 185
    invoke-direct {v2, v4}, LH6/d;-><init>(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 189
    .line 190
    .line 191
    :cond_7
    :goto_3
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->SubscribedPlaylistManual:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 192
    .line 193
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    if-eqz v1, :cond_9

    .line 198
    .line 199
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 200
    .line 201
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-nez v2, :cond_8

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_8
    invoke-virtual {v1, v3, v0}, Lcom/apple/android/medialibrary/library/a;->w0(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$g;)Lzh/m;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    new-instance v1, LH6/c;

    .line 213
    .line 214
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 215
    .line 216
    .line 217
    new-instance v2, LH6/d;

    .line 218
    .line 219
    const/4 v3, 0x0

    .line 220
    invoke-direct {v2, v3}, LH6/d;-><init>(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 224
    .line 225
    .line 226
    :cond_9
    :goto_4
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;->g()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;->a:LHh/i;

    .line 19
    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 27
    .line 28
    if-ne p1, v0, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;->a:LHh/i;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-static {p1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object p0, p0, Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;->b:Ljava/util/concurrent/CountDownLatch;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

.method public final doWork()Landroidx/work/c$a;
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance p0, Landroidx/work/c$a$a;

    .line 8
    .line 9
    invoke-direct {p0}, Landroidx/work/c$a$a;-><init>()V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 14
    .line 15
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 16
    .line 17
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 21
    .line 22
    if-ne v1, v2, :cond_1

    .line 23
    .line 24
    new-instance p0, Landroidx/work/c$a$a;

    .line 25
    .line 26
    invoke-direct {p0}, Landroidx/work/c$a$a;-><init>()V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_1
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 31
    .line 32
    if-ne v1, v2, :cond_2

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;->g()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    sget-object v1, LWh/a;->c:LOh/f;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lzh/i;->l(LOh/f;)LKh/u;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v1, LFh/a;->e:LFh/a$j;

    .line 47
    .line 48
    invoke-virtual {v0, p0, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/apple/android/medialibrary/operations/work/UpdateSubscriptionPlaylistsWorker;->a:LHh/i;

    .line 53
    .line 54
    :goto_0
    new-instance p0, Landroidx/work/c$a$c;

    .line 55
    .line 56
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 57
    .line 58
    .line 59
    return-object p0
.end method

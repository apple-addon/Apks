.class public final LE8/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE8/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzh/k<",
        "LO7/d;",
        ">;"
    }
.end annotation


# instance fields
.field public H:LAh/b;

.field public L:I

.field public M:LHh/i;

.field public final a:Lcom/apple/android/music/download/controller/DownloadService;

.field public final b:Ls8/g;

.field public final c:LF8/b;

.field public final d:Ls8/a;

.field public final e:Lu8/c;

.field public final f:LG8/x;

.field public final g:Lv8/b;

.field public final h:LOh/d;

.field public final j:LOh/d;

.field public final k:LXh/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LXh/b<",
            "Lw8/c;",
            ">;"
        }
    .end annotation
.end field

.field public final l:LXh/b;

.field public final x:Ljava/util/LinkedHashMap;

.field public final y:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/download/controller/DownloadService;Ls8/g;LG8/b;Lcom/apple/android/music/library3/librarypin/j;LF8/b;Ls8/a;Lu8/c;)V
    .locals 1

    .line 1
    const-string p4, "errorHandler"

    .line 2
    .line 3
    invoke-static {p6, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LE8/e;->a:Lcom/apple/android/music/download/controller/DownloadService;

    .line 10
    .line 11
    iput-object p2, p0, LE8/e;->b:Ls8/g;

    .line 12
    .line 13
    iput-object p5, p0, LE8/e;->c:LF8/b;

    .line 14
    .line 15
    iput-object p6, p0, LE8/e;->d:Ls8/a;

    .line 16
    .line 17
    iput-object p7, p0, LE8/e;->e:Lu8/c;

    .line 18
    .line 19
    new-instance p2, LG8/x;

    .line 20
    .line 21
    iget-object p3, p3, LG8/b;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p3, Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {p2, p1, p3}, LG8/x;-><init>(Lcom/apple/android/music/download/controller/DownloadService;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, LE8/e;->f:LG8/x;

    .line 29
    .line 30
    new-instance p1, Lv8/b;

    .line 31
    .line 32
    invoke-direct {p1}, Lv8/b;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LE8/e;->g:Lv8/b;

    .line 36
    .line 37
    const/4 p3, 0x5

    .line 38
    invoke-static {p3}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    sget-object p4, LWh/a;->a:LOh/o;

    .line 43
    .line 44
    new-instance p4, LOh/d;

    .line 45
    .line 46
    invoke-direct {p4, p3}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 47
    .line 48
    .line 49
    iput-object p4, p0, LE8/e;->h:LOh/d;

    .line 50
    .line 51
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    new-instance p4, LOh/d;

    .line 56
    .line 57
    invoke-direct {p4, p3}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 58
    .line 59
    .line 60
    iput-object p4, p0, LE8/e;->j:LOh/d;

    .line 61
    .line 62
    new-instance p3, LXh/b;

    .line 63
    .line 64
    invoke-direct {p3}, LXh/b;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p3, p0, LE8/e;->k:LXh/b;

    .line 68
    .line 69
    new-instance p5, LXh/b;

    .line 70
    .line 71
    invoke-direct {p5}, LXh/b;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object p5, p0, LE8/e;->l:LXh/b;

    .line 75
    .line 76
    new-instance p5, Ljava/util/LinkedHashMap;

    .line 77
    .line 78
    invoke-direct {p5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object p5, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 82
    .line 83
    new-instance p5, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 84
    .line 85
    const/4 p7, 0x0

    .line 86
    invoke-direct {p5, p7}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 87
    .line 88
    .line 89
    iput-object p5, p0, LE8/e;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 90
    .line 91
    iget-object p5, p2, LG8/x;->a:LXh/b;

    .line 92
    .line 93
    invoke-virtual {p5, p4}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 94
    .line 95
    .line 96
    move-result-object p5

    .line 97
    new-instance p7, LE8/c;

    .line 98
    .line 99
    invoke-direct {p7, p0}, LE8/c;-><init>(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    new-instance v0, Llh/f;

    .line 103
    .line 104
    invoke-direct {v0, p0}, Llh/f;-><init>(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p5, p7, v0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 108
    .line 109
    .line 110
    iget-object p5, p1, Lv8/b;->e:LXh/b;

    .line 111
    .line 112
    invoke-virtual {p5, p4}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 113
    .line 114
    .line 115
    move-result-object p4

    .line 116
    new-instance p5, LE8/d;

    .line 117
    .line 118
    invoke-direct {p5, p0}, LE8/d;-><init>(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    new-instance p7, LAk/s;

    .line 122
    .line 123
    invoke-direct {p7, p0}, LAk/s;-><init>(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p4, p5, p7}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 127
    .line 128
    .line 129
    iget-object p0, p1, Lv8/b;->f:LOh/d;

    .line 130
    .line 131
    invoke-virtual {p3, p0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-virtual {p0, p1}, Lzh/i;->d(Lzh/k;)V

    .line 136
    .line 137
    .line 138
    iput-object p6, p2, LG8/x;->d:Ls8/a;

    .line 139
    .line 140
    iput-object p6, p1, Lv8/b;->j:Ls8/a;

    .line 141
    .line 142
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    const-string v0, "disposable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LE8/e;->H:LAh/b;

    .line 7
    .line 8
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, LE8/e;->H:LAh/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LE8/e;->H:LAh/b;

    .line 10
    .line 11
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, LO7/d;

    .line 2
    .line 3
    const-string v0, "event"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v0, p1, LO7/d;->a:I

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 p1, 0x4

    .line 15
    if-eq v0, p1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p1, p0, LE8/e;->H:LAh/b;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 23
    .line 24
    .line 25
    :cond_1
    iput-object v2, p0, LE8/e;->H:LAh/b;

    .line 26
    .line 27
    return-void

    .line 28
    :cond_2
    iget v0, p1, LO7/d;->b:I

    .line 29
    .line 30
    if-lez v0, :cond_3

    .line 31
    .line 32
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    iget-object p1, p1, LO7/d;->c:Ljava/util/List;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, LO7/g;->d(Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    iget-object p1, p0, LE8/e;->H:LAh/b;

    .line 43
    .line 44
    if-eqz p1, :cond_4

    .line 45
    .line 46
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 47
    .line 48
    .line 49
    :cond_4
    iput-object v2, p0, LE8/e;->H:LAh/b;

    .line 50
    .line 51
    return-void
.end method

.method public final d()V
    .locals 11

    .line 1
    iget-object v0, p0, LE8/e;->g:Lv8/b;

    .line 2
    .line 3
    iget-object v0, v0, Lv8/b;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LE8/e;->g:Lv8/b;

    .line 9
    .line 10
    invoke-virtual {v0}, Lv8/b;->f()I

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 16
    .line 17
    .line 18
    :goto_0
    iget-object v0, p0, LE8/e;->g:Lv8/b;

    .line 19
    .line 20
    iget-object v0, v0, Lv8/b;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_9

    .line 27
    .line 28
    iget-object v0, p0, LE8/e;->g:Lv8/b;

    .line 29
    .line 30
    invoke-virtual {v0}, Lv8/b;->f()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x5

    .line 35
    if-ge v0, v1, :cond_9

    .line 36
    .line 37
    iget-object v0, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-ge v0, v1, :cond_9

    .line 44
    .line 45
    iget-object v1, p0, LE8/e;->f:LG8/x;

    .line 46
    .line 47
    monitor-enter v1

    .line 48
    :try_start_0
    iget-object v0, v1, LG8/x;->c:Landroid/database/Cursor;

    .line 49
    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    invoke-interface {v0}, Landroid/database/Cursor;->getPosition()I

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    move-object p0, v0

    .line 58
    goto/16 :goto_6

    .line 59
    .line 60
    :cond_0
    :goto_1
    iget-object v0, v1, LG8/x;->c:Landroid/database/Cursor;

    .line 61
    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 65
    .line 66
    .line 67
    :cond_1
    iget-object v0, v1, LG8/x;->c:Landroid/database/Cursor;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_2

    .line 76
    .line 77
    const/4 v0, 0x0

    .line 78
    :goto_2
    move-object v6, v0

    .line 79
    goto :goto_3

    .line 80
    :cond_2
    iget-object v0, v1, LG8/x;->c:Landroid/database/Cursor;

    .line 81
    .line 82
    invoke-static {v0}, LG/b;->g(Landroid/database/Cursor;)LH8/b;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :goto_3
    monitor-exit v1

    .line 90
    if-eqz v6, :cond_3

    .line 91
    .line 92
    invoke-virtual {v6}, Lcom/apple/android/music/model/BasePlaybackItem;->getAssetUrl()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    :cond_3
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    if-eqz v6, :cond_9

    .line 99
    .line 100
    sget-object v0, LG8/A;->PAUSED:LG8/A;

    .line 101
    .line 102
    invoke-virtual {v0}, LG8/A;->a()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iget v1, v6, LH8/b;->j:I

    .line 107
    .line 108
    if-ne v1, v0, :cond_4

    .line 109
    .line 110
    goto/16 :goto_7

    .line 111
    .line 112
    :cond_4
    iget-object v0, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 113
    .line 114
    iget-wide v1, v6, LH8/b;->a:J

    .line 115
    .line 116
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_5

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_5
    iget-object v0, p0, LE8/e;->g:Lv8/b;

    .line 128
    .line 129
    invoke-virtual {v0, v6}, Lv8/b;->h(LH8/b;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_6

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_6
    iget-object v0, p0, LE8/e;->b:Ls8/g;

    .line 137
    .line 138
    new-instance v1, Lt8/b;

    .line 139
    .line 140
    invoke-direct {v1, v6}, Lt8/b;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 141
    .line 142
    .line 143
    iget-object v2, v0, Ls8/g;->a:LC8/d;

    .line 144
    .line 145
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    .line 147
    .line 148
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 149
    .line 150
    .line 151
    move-result-wide v3

    .line 152
    monitor-enter v2

    .line 153
    :try_start_1
    iget-object v0, v2, LC8/d;->a:Ljava/util/HashMap;

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, LC8/d$b;

    .line 160
    .line 161
    if-eqz v0, :cond_7

    .line 162
    .line 163
    iput-wide v3, v0, LC8/d$b;->g:J

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_7
    iget-wide v7, v2, LC8/d;->c:J

    .line 167
    .line 168
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    cmp-long v0, v7, v9

    .line 174
    .line 175
    if-eqz v0, :cond_8

    .line 176
    .line 177
    new-instance v0, LC8/d$b;

    .line 178
    .line 179
    invoke-direct {v0}, LC8/d$b;-><init>()V

    .line 180
    .line 181
    .line 182
    iget-object v5, v2, LC8/d;->a:Ljava/util/HashMap;

    .line 183
    .line 184
    invoke-virtual {v5, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    iget-wide v7, v2, LC8/d;->c:J

    .line 188
    .line 189
    iput-wide v7, v0, LC8/d$b;->e:J

    .line 190
    .line 191
    iput-wide v7, v0, LC8/d$b;->f:J

    .line 192
    .line 193
    sget-object v1, LC8/d$c;->USER_INITIATED:LC8/d$c;

    .line 194
    .line 195
    iput-object v1, v0, LC8/d$b;->a:LC8/d$c;

    .line 196
    .line 197
    iput-wide v3, v0, LC8/d$b;->g:J

    .line 198
    .line 199
    goto :goto_4

    .line 200
    :catchall_1
    move-exception v0

    .line 201
    move-object p0, v0

    .line 202
    goto :goto_5

    .line 203
    :cond_8
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 204
    .line 205
    monitor-exit v2

    .line 206
    iget-object v0, p0, LE8/e;->g:Lv8/b;

    .line 207
    .line 208
    invoke-virtual {v0}, Lv8/b;->f()I

    .line 209
    .line 210
    .line 211
    iget-object v4, p0, LE8/e;->c:LF8/b;

    .line 212
    .line 213
    iget-object v5, p0, LE8/e;->a:Lcom/apple/android/music/download/controller/DownloadService;

    .line 214
    .line 215
    iget-object v7, p0, LE8/e;->d:Ls8/a;

    .line 216
    .line 217
    iget-object v8, p0, LE8/e;->e:Lu8/c;

    .line 218
    .line 219
    const-string v0, "errorHandler"

    .line 220
    .line 221
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-static {v6}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    new-instance v3, LF8/c;

    .line 229
    .line 230
    invoke-direct/range {v3 .. v8}, LF8/c;-><init>(LF8/b;Lcom/apple/android/music/download/controller/DownloadService;LH8/b;Ls8/a;Lu8/c;)V

    .line 231
    .line 232
    .line 233
    new-instance v1, LMh/a;

    .line 234
    .line 235
    invoke-direct {v1, v3}, LMh/a;-><init>(Lzh/p;)V

    .line 236
    .line 237
    .line 238
    new-instance v2, LC2/c;

    .line 239
    .line 240
    const/4 v3, 0x1

    .line 241
    invoke-direct {v2, v7, v3}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 242
    .line 243
    .line 244
    invoke-static {v0, v1, v2}, Lzh/m;->m(Lzh/m;Lzh/m;LDh/c;)Lzh/m;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    iget-object v1, p0, LE8/e;->h:LOh/d;

    .line 249
    .line 250
    invoke-virtual {v0, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    iget-object v1, p0, LE8/e;->j:LOh/d;

    .line 255
    .line 256
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    new-instance v1, LE8/b;

    .line 261
    .line 262
    invoke-direct {v1, v6}, LE8/b;-><init>(LH8/b;)V

    .line 263
    .line 264
    .line 265
    new-instance v2, LMh/d;

    .line 266
    .line 267
    invoke-direct {v2, v0, v1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 268
    .line 269
    .line 270
    new-instance v0, LE8/g;

    .line 271
    .line 272
    invoke-direct {v0, p0}, LE8/g;-><init>(Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    new-instance v1, LE8/h;

    .line 276
    .line 277
    invoke-direct {v1, p0, v6}, LE8/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v2, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    iget-wide v1, v6, LH8/b;->a:J

    .line 285
    .line 286
    monitor-enter p0

    .line 287
    :try_start_2
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    iget-object v2, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 292
    .line 293
    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 294
    .line 295
    .line 296
    monitor-exit p0

    .line 297
    iget-object v0, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 298
    .line 299
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 300
    .line 301
    .line 302
    goto/16 :goto_0

    .line 303
    .line 304
    :catchall_2
    move-exception v0

    .line 305
    monitor-exit p0

    .line 306
    throw v0

    .line 307
    :goto_5
    monitor-exit v2

    .line 308
    throw p0

    .line 309
    :goto_6
    monitor-exit v1

    .line 310
    throw p0

    .line 311
    :cond_9
    :goto_7
    return-void
.end method

.method public final e()V
    .locals 4

    .line 1
    iget-object v0, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/util/Map$Entry;

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, LAh/b;

    .line 43
    .line 44
    invoke-interface {v2}, LAh/b;->dispose()V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    iget-object p0, p0, LE8/e;->x:Ljava/util/LinkedHashMap;

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->clear()V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    monitor-exit v0

    .line 58
    return-void

    .line 59
    :goto_1
    monitor-exit v0

    .line 60
    throw p0
.end method

.method public final f(LC8/c;)V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p1, LC8/c;->a:LC8/c$a;

    .line 3
    .line 4
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    new-instance v1, LE8/a;

    .line 8
    .line 9
    invoke-direct {v1, p0, v0}, LE8/a;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    sget-object v2, LE8/e$a;->b:[I

    .line 13
    .line 14
    iget-object v3, p1, LC8/c;->a:LC8/c$a;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    aget v2, v2, v3

    .line 21
    .line 22
    iget-object v3, p0, LE8/e;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 23
    .line 24
    iget-object v4, p0, LE8/e;->f:LG8/x;

    .line 25
    .line 26
    const-string v5, ""

    .line 27
    .line 28
    iget-object v6, p0, LE8/e;->b:Ls8/g;

    .line 29
    .line 30
    iget-object v7, p1, LC8/c;->b:LH8/b;

    .line 31
    .line 32
    const/4 v8, 0x1

    .line 33
    const/4 v9, 0x0

    .line 34
    const-wide/16 v10, 0x0

    .line 35
    .line 36
    packed-switch v2, :pswitch_data_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_0
    invoke-virtual {v1, p1}, LE8/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v8}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v6, Ls8/g;->c:LIh/e$b;

    .line 47
    .line 48
    iget-object p0, p0, LIh/e$b;->b:LEh/e;

    .line 49
    .line 50
    invoke-virtual {p0}, LEh/e;->e()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_0

    .line 55
    .line 56
    iget-object p0, v6, Ls8/g;->c:LIh/e$b;

    .line 57
    .line 58
    new-instance p1, Lw2/b;

    .line 59
    .line 60
    sget-object v0, Lt8/d;->SERVICE_PAUSED:Lt8/d;

    .line 61
    .line 62
    invoke-direct {p1, v9, v0}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p0, p1}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    :goto_0
    return-void

    .line 69
    :pswitch_1
    if-eqz v7, :cond_1

    .line 70
    .line 71
    iget-wide v10, v7, LH8/b;->a:J

    .line 72
    .line 73
    :cond_1
    if-eqz v7, :cond_3

    .line 74
    .line 75
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-nez p0, :cond_2

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    move-object v5, p0

    .line 83
    :cond_3
    :goto_1
    invoke-virtual {v1, p1}, LE8/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    new-instance p0, Lt8/b;

    .line 87
    .line 88
    invoke-direct {p0, v5, v10, v11}, Lt8/b;-><init>(Ljava/lang/String;J)V

    .line 89
    .line 90
    .line 91
    iget-object p1, v6, Ls8/g;->a:LC8/d;

    .line 92
    .line 93
    invoke-virtual {p1, p0}, LC8/d;->a(Lt8/b;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :pswitch_2
    invoke-virtual {v1, p1}, LE8/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4, p1}, LG8/x;->i(LC8/c;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :pswitch_3
    invoke-virtual {v1, p1}, LE8/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :pswitch_4
    if-eqz v7, :cond_4

    .line 112
    .line 113
    iget-wide v10, v7, LH8/b;->a:J

    .line 114
    .line 115
    :cond_4
    if-eqz v7, :cond_6

    .line 116
    .line 117
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-nez p0, :cond_5

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_5
    move-object v5, p0

    .line 125
    :cond_6
    :goto_2
    new-instance p0, Lt8/b;

    .line 126
    .line 127
    invoke-direct {p0, v5, v10, v11}, Lt8/b;-><init>(Ljava/lang/String;J)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v6, p0}, Ls8/g;->c(Lt8/b;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, p1}, LE8/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :pswitch_5
    if-eqz v7, :cond_7

    .line 138
    .line 139
    iget-wide v10, v7, LH8/b;->a:J

    .line 140
    .line 141
    :cond_7
    if-eqz v7, :cond_9

    .line 142
    .line 143
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    if-nez v0, :cond_8

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_8
    move-object v5, v0

    .line 151
    :cond_9
    :goto_3
    instance-of v0, p1, LC8/a;

    .line 152
    .line 153
    if-eqz v0, :cond_a

    .line 154
    .line 155
    move-object v0, p1

    .line 156
    check-cast v0, LC8/a;

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_a
    move-object v0, v9

    .line 160
    :goto_4
    if-eqz v0, :cond_b

    .line 161
    .line 162
    iget-object v0, v0, LC8/a;->c:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_b
    move-object v0, v9

    .line 166
    :goto_5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4, p1}, LG8/x;->i(LC8/c;)V

    .line 170
    .line 171
    .line 172
    new-instance v0, Lt8/b;

    .line 173
    .line 174
    invoke-direct {v0, v5, v10, v11}, Lt8/b;-><init>(Ljava/lang/String;J)V

    .line 175
    .line 176
    .line 177
    iget-object v2, v6, Ls8/g;->c:LIh/e$b;

    .line 178
    .line 179
    iget-object v2, v2, LIh/e$b;->b:LEh/e;

    .line 180
    .line 181
    invoke-virtual {v2}, LEh/e;->e()Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-nez v2, :cond_11

    .line 186
    .line 187
    sget-object v2, Lt8/d;->COMPLETE:Lt8/d;

    .line 188
    .line 189
    invoke-virtual {v6, v0, v2}, Ls8/g;->f(Lt8/b;Lt8/d;)V

    .line 190
    .line 191
    .line 192
    monitor-enter v6

    .line 193
    :try_start_0
    iget v2, v6, Ls8/g;->m:I

    .line 194
    .line 195
    sub-int/2addr v2, v8

    .line 196
    iput v2, v6, Ls8/g;->m:I

    .line 197
    .line 198
    iget-object v2, v6, Ls8/g;->c:LIh/e$b;

    .line 199
    .line 200
    new-instance v3, Lw2/b;

    .line 201
    .line 202
    sget-object v4, Lt8/d;->SERVICE_DOWNLOAD_NUMBER_UPDATE:Lt8/d;

    .line 203
    .line 204
    invoke-direct {v3, v9, v4}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    invoke-interface {v2, v3}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 208
    .line 209
    .line 210
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 211
    iget-object v2, v6, Ls8/g;->c:LIh/e$b;

    .line 212
    .line 213
    new-instance v3, Lw2/b;

    .line 214
    .line 215
    invoke-direct {v3, v9, v4}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-interface {v2, v3}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    iget-object v2, v6, Ls8/g;->j:LF/a;

    .line 222
    .line 223
    invoke-virtual {v0}, Lt8/b;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-virtual {v2, v3}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    iget-object v2, v6, Ls8/g;->a:LC8/d;

    .line 231
    .line 232
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 236
    .line 237
    .line 238
    move-result-wide v3

    .line 239
    monitor-enter v2

    .line 240
    :try_start_1
    iget-object v5, v2, LC8/d;->a:Ljava/util/HashMap;

    .line 241
    .line 242
    invoke-virtual {v5, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    check-cast v5, LC8/d$b;

    .line 247
    .line 248
    if-eqz v5, :cond_c

    .line 249
    .line 250
    iput-wide v3, v5, LC8/d$b;->j:J

    .line 251
    .line 252
    :cond_c
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 253
    .line 254
    monitor-exit v2

    .line 255
    iget-object v2, v6, Ls8/g;->e:LIh/e$b;

    .line 256
    .line 257
    new-instance v3, Lw2/b;

    .line 258
    .line 259
    iget-object v4, v6, Ls8/g;->a:LC8/d;

    .line 260
    .line 261
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    monitor-enter v4

    .line 265
    :try_start_2
    new-instance v5, Ljava/util/HashMap;

    .line 266
    .line 267
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 268
    .line 269
    .line 270
    iget-object v6, v4, LC8/d;->a:Ljava/util/HashMap;

    .line 271
    .line 272
    invoke-virtual {v6, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v6

    .line 276
    check-cast v6, LC8/d$b;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 277
    .line 278
    if-nez v6, :cond_d

    .line 279
    .line 280
    monitor-exit v4

    .line 281
    goto/16 :goto_9

    .line 282
    .line 283
    :cond_d
    :try_start_3
    iget-object v7, v4, LC8/d;->a:Ljava/util/HashMap;

    .line 284
    .line 285
    invoke-virtual {v7, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 286
    .line 287
    .line 288
    :try_start_4
    invoke-static {v6, v5}, LC8/d;->c(LC8/d$b;Ljava/util/HashMap;)V

    .line 289
    .line 290
    .line 291
    invoke-static {v6, v5}, LC8/d;->b(LC8/d$b;Ljava/util/HashMap;)V

    .line 292
    .line 293
    .line 294
    iget-object v7, v6, LC8/d$b;->d:Ljava/lang/String;

    .line 295
    .line 296
    if-eqz v7, :cond_e

    .line 297
    .line 298
    const-string v8, "asset-quality"

    .line 299
    .line 300
    invoke-virtual {v5, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    goto :goto_6

    .line 304
    :catchall_0
    move-exception p0

    .line 305
    goto :goto_a

    .line 306
    :catch_0
    move-exception v6

    .line 307
    goto :goto_7

    .line 308
    :cond_e
    :goto_6
    iget-wide v7, v6, LC8/d$b;->c:J

    .line 309
    .line 310
    const-wide/16 v9, -0x1

    .line 311
    .line 312
    cmp-long v9, v7, v9

    .line 313
    .line 314
    if-eqz v9, :cond_f

    .line 315
    .line 316
    const-string v9, "asset-size"

    .line 317
    .line 318
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 319
    .line 320
    .line 321
    move-result-object v7

    .line 322
    invoke-virtual {v5, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    :cond_f
    iget-wide v7, v6, LC8/d$b;->e:J

    .line 326
    .line 327
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    cmp-long v9, v7, v9

    .line 333
    .line 334
    if-eqz v9, :cond_10

    .line 335
    .line 336
    const-string v9, "enqueue-ms"

    .line 337
    .line 338
    iget-wide v10, v6, LC8/d$b;->f:J

    .line 339
    .line 340
    sub-long/2addr v10, v7

    .line 341
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 342
    .line 343
    .line 344
    move-result-object v7

    .line 345
    invoke-virtual {v5, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    const-string v7, "prepare-started-ms"

    .line 349
    .line 350
    iget-wide v8, v6, LC8/d$b;->g:J

    .line 351
    .line 352
    iget-wide v10, v6, LC8/d$b;->e:J

    .line 353
    .line 354
    sub-long/2addr v8, v10

    .line 355
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 356
    .line 357
    .line 358
    move-result-object v8

    .line 359
    invoke-virtual {v5, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    const-string v7, "prepare-completed-ms"

    .line 363
    .line 364
    iget-wide v8, v6, LC8/d$b;->h:J

    .line 365
    .line 366
    iget-wide v10, v6, LC8/d$b;->e:J

    .line 367
    .line 368
    sub-long/2addr v8, v10

    .line 369
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 370
    .line 371
    .line 372
    move-result-object v8

    .line 373
    invoke-virtual {v5, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    const-string v7, "download-started-ms"

    .line 377
    .line 378
    iget-wide v8, v6, LC8/d$b;->i:J

    .line 379
    .line 380
    iget-wide v10, v6, LC8/d$b;->e:J

    .line 381
    .line 382
    sub-long/2addr v8, v10

    .line 383
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 384
    .line 385
    .line 386
    move-result-object v8

    .line 387
    invoke-virtual {v5, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    const-string v7, "download-complete-ms"

    .line 391
    .line 392
    iget-wide v8, v6, LC8/d$b;->j:J

    .line 393
    .line 394
    iget-wide v10, v6, LC8/d$b;->e:J

    .line 395
    .line 396
    sub-long/2addr v8, v10

    .line 397
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 398
    .line 399
    .line 400
    move-result-object v6

    .line 401
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    :cond_10
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 405
    .line 406
    .line 407
    goto :goto_8

    .line 408
    :goto_7
    :try_start_5
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    :goto_8
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 412
    .line 413
    .line 414
    monitor-exit v4

    .line 415
    :goto_9
    invoke-direct {v3, v0, v5}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 416
    .line 417
    .line 418
    invoke-interface {v2, v3}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 419
    .line 420
    .line 421
    goto :goto_b

    .line 422
    :goto_a
    monitor-exit v4

    .line 423
    throw p0

    .line 424
    :catchall_1
    move-exception p0

    .line 425
    monitor-exit v2

    .line 426
    throw p0

    .line 427
    :catchall_2
    move-exception p0

    .line 428
    :try_start_6
    monitor-exit v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 429
    throw p0

    .line 430
    :cond_11
    :goto_b
    invoke-virtual {v1, p1}, LE8/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    invoke-virtual {p0}, LE8/e;->d()V

    .line 434
    .line 435
    .line 436
    return-void

    .line 437
    :pswitch_6
    move-object p0, p1

    .line 438
    check-cast p0, LC8/g;

    .line 439
    .line 440
    iget-object v0, p0, LC8/c;->b:LH8/b;

    .line 441
    .line 442
    if-eqz v0, :cond_12

    .line 443
    .line 444
    iget-wide v10, v0, LH8/b;->a:J

    .line 445
    .line 446
    :cond_12
    invoke-virtual {v4, p1}, LG8/x;->i(LC8/c;)V

    .line 447
    .line 448
    .line 449
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    iget-wide v2, p0, LC8/g;->e:D

    .line 454
    .line 455
    double-to-float p0, v2

    .line 456
    if-nez v0, :cond_13

    .line 457
    .line 458
    goto :goto_c

    .line 459
    :cond_13
    iget-object v2, v6, Ls8/g;->j:LF/a;

    .line 460
    .line 461
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 462
    .line 463
    .line 464
    move-result-object p0

    .line 465
    invoke-virtual {v2, v0, p0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    :goto_c
    invoke-virtual {v1, p1}, LE8/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    return-void

    .line 472
    :pswitch_7
    if-eqz v7, :cond_14

    .line 473
    .line 474
    iget-wide v10, v7, LH8/b;->a:J

    .line 475
    .line 476
    :cond_14
    if-eqz v7, :cond_16

    .line 477
    .line 478
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object p0

    .line 482
    if-nez p0, :cond_15

    .line 483
    .line 484
    goto :goto_d

    .line 485
    :cond_15
    move-object v5, p0

    .line 486
    :cond_16
    :goto_d
    invoke-virtual {v4, p1}, LG8/x;->i(LC8/c;)V

    .line 487
    .line 488
    .line 489
    new-instance p0, Lt8/b;

    .line 490
    .line 491
    invoke-direct {p0, v5, v10, v11}, Lt8/b;-><init>(Ljava/lang/String;J)V

    .line 492
    .line 493
    .line 494
    iget-object v0, v6, Ls8/g;->c:LIh/e$b;

    .line 495
    .line 496
    iget-object v0, v0, LIh/e$b;->b:LEh/e;

    .line 497
    .line 498
    invoke-virtual {v0}, LEh/e;->e()Z

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    if-nez v0, :cond_18

    .line 503
    .line 504
    iget-object v0, v6, Ls8/g;->k:Lt8/d;

    .line 505
    .line 506
    sget-object v2, Lt8/d;->SERVICE_CONNECTED:Lt8/d;

    .line 507
    .line 508
    if-ne v0, v2, :cond_17

    .line 509
    .line 510
    sget-object v0, Lt8/d;->SERVICE_DOWNLOADING:Lt8/d;

    .line 511
    .line 512
    iput-object v0, v6, Ls8/g;->k:Lt8/d;

    .line 513
    .line 514
    iget-object v0, v6, Ls8/g;->c:LIh/e$b;

    .line 515
    .line 516
    new-instance v2, Lw2/b;

    .line 517
    .line 518
    sget-object v3, Lt8/d;->SERVICE_DOWNLOAD_START:Lt8/d;

    .line 519
    .line 520
    invoke-direct {v2, v9, v3}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 521
    .line 522
    .line 523
    invoke-interface {v0, v2}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    :cond_17
    sget-object v0, Lt8/d;->START:Lt8/d;

    .line 527
    .line 528
    invoke-virtual {v6, p0, v0}, Ls8/g;->f(Lt8/b;Lt8/d;)V

    .line 529
    .line 530
    .line 531
    iget-object v0, v6, Ls8/g;->a:LC8/d;

    .line 532
    .line 533
    invoke-virtual {v0, p0}, LC8/d;->a(Lt8/b;)V

    .line 534
    .line 535
    .line 536
    :cond_18
    invoke-virtual {v1, p1}, LE8/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    return-void

    .line 540
    :pswitch_8
    move-object p0, p1

    .line 541
    check-cast p0, LC8/f;

    .line 542
    .line 543
    iget-object v2, p0, LC8/c;->b:LH8/b;

    .line 544
    .line 545
    if-eqz v2, :cond_19

    .line 546
    .line 547
    iget-wide v10, v2, LH8/b;->a:J

    .line 548
    .line 549
    :cond_19
    if-eqz v2, :cond_1b

    .line 550
    .line 551
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v2

    .line 555
    if-nez v2, :cond_1a

    .line 556
    .line 557
    goto :goto_e

    .line 558
    :cond_1a
    move-object v5, v2

    .line 559
    :cond_1b
    :goto_e
    iget-object p0, p0, LC8/f;->c:Ljava/util/ArrayList;

    .line 560
    .line 561
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 562
    .line 563
    .line 564
    invoke-virtual {v4, p1}, LG8/x;->i(LC8/c;)V

    .line 565
    .line 566
    .line 567
    new-instance p0, Lt8/b;

    .line 568
    .line 569
    invoke-direct {p0, v5, v10, v11}, Lt8/b;-><init>(Ljava/lang/String;J)V

    .line 570
    .line 571
    .line 572
    iget-object v2, v6, Ls8/g;->c:LIh/e$b;

    .line 573
    .line 574
    iget-object v2, v2, LIh/e$b;->b:LEh/e;

    .line 575
    .line 576
    invoke-virtual {v2}, LEh/e;->e()Z

    .line 577
    .line 578
    .line 579
    move-result v2

    .line 580
    if-nez v2, :cond_28

    .line 581
    .line 582
    iget-object v2, v6, Ls8/g;->c:LIh/e$b;

    .line 583
    .line 584
    new-instance v3, Lw2/b;

    .line 585
    .line 586
    sget-object v4, Lt8/d;->REQUEST_RECEIVED:Lt8/d;

    .line 587
    .line 588
    invoke-direct {v3, p0, v4}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 589
    .line 590
    .line 591
    invoke-interface {v2, v3}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 592
    .line 593
    .line 594
    iget-object v2, v6, Ls8/g;->a:LC8/d;

    .line 595
    .line 596
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 597
    .line 598
    .line 599
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 600
    .line 601
    .line 602
    move-result-wide v3

    .line 603
    monitor-enter v2

    .line 604
    :try_start_7
    move-object v5, p1

    .line 605
    check-cast v5, LC8/f;

    .line 606
    .line 607
    iget-object v6, v5, LC8/f;->c:Ljava/util/ArrayList;

    .line 608
    .line 609
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 610
    .line 611
    .line 612
    move-result v6

    .line 613
    if-nez v6, :cond_27

    .line 614
    .line 615
    iget-object v5, v5, LC8/f;->c:Ljava/util/ArrayList;

    .line 616
    .line 617
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    instance-of v5, v0, Lz8/d;

    .line 622
    .line 623
    if-eqz v5, :cond_1c

    .line 624
    .line 625
    check-cast v0, Lz8/d;

    .line 626
    .line 627
    goto :goto_f

    .line 628
    :catchall_3
    move-exception p0

    .line 629
    goto/16 :goto_14

    .line 630
    .line 631
    :cond_1c
    move-object v0, v9

    .line 632
    :goto_f
    if-eqz v0, :cond_1d

    .line 633
    .line 634
    iget-object v0, v0, Lz8/d;->y:Lz8/a;

    .line 635
    .line 636
    goto :goto_10

    .line 637
    :cond_1d
    move-object v0, v9

    .line 638
    :goto_10
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 639
    .line 640
    .line 641
    iget-object v5, v2, LC8/d;->a:Ljava/util/HashMap;

    .line 642
    .line 643
    invoke-virtual {v5, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object p0

    .line 647
    check-cast p0, LC8/d$b;

    .line 648
    .line 649
    if-eqz p0, :cond_1e

    .line 650
    .line 651
    iput-wide v3, p0, LC8/d$b;->h:J

    .line 652
    .line 653
    :cond_1e
    if-eqz p0, :cond_1f

    .line 654
    .line 655
    iget-wide v3, v0, Lz8/a;->h:J

    .line 656
    .line 657
    iput-wide v3, p0, LC8/d$b;->c:J

    .line 658
    .line 659
    :cond_1f
    if-eqz p0, :cond_20

    .line 660
    .line 661
    iget-object v0, v0, Lz8/a;->k:Ljava/lang/String;

    .line 662
    .line 663
    iput-object v0, p0, LC8/d$b;->d:Ljava/lang/String;

    .line 664
    .line 665
    :cond_20
    iget-object v0, p1, LC8/c;->b:LH8/b;

    .line 666
    .line 667
    if-eqz v0, :cond_21

    .line 668
    .line 669
    invoke-virtual {v0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 670
    .line 671
    .line 672
    move-result v0

    .line 673
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 674
    .line 675
    .line 676
    move-result-object v9

    .line 677
    :cond_21
    if-nez v9, :cond_22

    .line 678
    .line 679
    goto :goto_11

    .line 680
    :cond_22
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 681
    .line 682
    .line 683
    move-result v0

    .line 684
    if-ne v0, v8, :cond_23

    .line 685
    .line 686
    if-eqz p0, :cond_27

    .line 687
    .line 688
    sget-object v0, LC8/d$a;->PURCHASED:LC8/d$a;

    .line 689
    .line 690
    iput-object v0, p0, LC8/d$b;->b:LC8/d$a;

    .line 691
    .line 692
    goto :goto_13

    .line 693
    :cond_23
    :goto_11
    if-nez v9, :cond_24

    .line 694
    .line 695
    goto :goto_12

    .line 696
    :cond_24
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 697
    .line 698
    .line 699
    move-result v0

    .line 700
    const/4 v3, 0x2

    .line 701
    if-ne v0, v3, :cond_25

    .line 702
    .line 703
    if-eqz p0, :cond_27

    .line 704
    .line 705
    sget-object v0, LC8/d$a;->UPLOADED:LC8/d$a;

    .line 706
    .line 707
    iput-object v0, p0, LC8/d$b;->b:LC8/d$a;

    .line 708
    .line 709
    goto :goto_13

    .line 710
    :cond_25
    :goto_12
    if-nez v9, :cond_26

    .line 711
    .line 712
    goto :goto_13

    .line 713
    :cond_26
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 714
    .line 715
    .line 716
    move-result v0

    .line 717
    const/4 v3, 0x3

    .line 718
    if-ne v0, v3, :cond_27

    .line 719
    .line 720
    if-eqz p0, :cond_27

    .line 721
    .line 722
    sget-object v0, LC8/d$a;->CATALOG:LC8/d$a;

    .line 723
    .line 724
    iput-object v0, p0, LC8/d$b;->b:LC8/d$a;

    .line 725
    .line 726
    :cond_27
    :goto_13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 727
    .line 728
    monitor-exit v2

    .line 729
    goto :goto_15

    .line 730
    :goto_14
    monitor-exit v2

    .line 731
    throw p0

    .line 732
    :cond_28
    :goto_15
    invoke-virtual {v1, p1}, LE8/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    return-void

    .line 736
    nop

    .line 737
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, LE8/e;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lw8/g;

    .line 13
    .line 14
    sget-object v2, Lw8/c$a;->START:Lw8/c$a;

    .line 15
    .line 16
    invoke-direct {v1, v2}, Lw8/c;-><init>(Lw8/c$a;)V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, LE8/e;->k:LXh/b;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v1, p0, LE8/e;->f:LG8/x;

    .line 25
    .line 26
    invoke-virtual {v1}, LG8/x;->b()Ljava/util/ArrayList;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object p0, p0, LE8/e;->b:Ls8/g;

    .line 31
    .line 32
    iget-object v3, p0, Ls8/g;->c:LIh/e$b;

    .line 33
    .line 34
    iget-object v3, v3, LIh/e$b;->b:LEh/e;

    .line 35
    .line 36
    invoke-virtual {v3}, LEh/e;->e()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_1

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 57
    .line 58
    new-instance v4, Lt8/b;

    .line 59
    .line 60
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 65
    .line 66
    .line 67
    move-result-wide v6

    .line 68
    invoke-direct {v4, v5, v6, v7}, Lt8/b;-><init>(Ljava/lang/String;J)V

    .line 69
    .line 70
    .line 71
    sget-object v3, Lt8/d;->IDLE:Lt8/d;

    .line 72
    .line 73
    invoke-virtual {p0, v4, v3}, Ls8/g;->f(Lt8/b;Lt8/d;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    iget-object p0, p0, Ls8/g;->a:LC8/d;

    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 83
    .line 84
    .line 85
    move-result-wide v2

    .line 86
    monitor-enter p0

    .line 87
    :try_start_0
    iput-wide v2, p0, LC8/d;->c:J

    .line 88
    .line 89
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    monitor-exit p0

    .line 92
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    new-instance p0, LG8/u;

    .line 96
    .line 97
    invoke-direct {p0, v1, p1}, LG8/u;-><init>(LG8/x;Z)V

    .line 98
    .line 99
    .line 100
    new-instance v2, LMh/j;

    .line 101
    .line 102
    invoke-direct {v2, p0}, LMh/j;-><init>(Ljava/util/concurrent/Callable;)V

    .line 103
    .line 104
    .line 105
    iget-object p0, v1, LG8/x;->b:Ljava/util/concurrent/ExecutorService;

    .line 106
    .line 107
    sget-object v1, LWh/a;->a:LOh/o;

    .line 108
    .line 109
    new-instance v1, LOh/d;

    .line 110
    .line 111
    invoke-direct {v1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    sget-object v1, LG8/y;->a:LG8/y;

    .line 119
    .line 120
    sget-object v2, LG8/z;->a:LG8/z;

    .line 121
    .line 122
    invoke-virtual {p0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :catchall_0
    move-exception p1

    .line 130
    monitor-exit p0

    .line 131
    throw p1
.end method

.method public final h()V
    .locals 2

    .line 1
    iget-object v0, p0, LE8/e;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lw8/h;

    .line 10
    .line 11
    sget-object v1, Lw8/c$a;->STOP:Lw8/c$a;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lw8/c;-><init>(Lw8/c$a;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LE8/e;->k:LXh/b;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, LXh/b;->c(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LE8/e;->H:LAh/b;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, LE8/e;->H:LAh/b;

    .line 15
    .line 16
    return-void
.end method

.class public final Ls8/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls8/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls8/g$c;,
        Ls8/g$a;,
        Ls8/g$d;,
        Ls8/g$b;
    }
.end annotation


# static fields
.field public static final synthetic n:I


# instance fields
.field public final a:LC8/d;

.field public final b:LIh/t;

.field public c:LIh/e$b;

.field public final d:LIh/t;

.field public e:LIh/e$b;

.field public final f:LIh/t;

.field public g:LAh/a;

.field public h:LF/a;

.field public final i:LXh/b;

.field public j:LF/a;

.field public k:Lt8/d;

.field public l:LE8/e;

.field public volatile m:I


# direct methods
.method public constructor <init>()V
    .locals 12

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ls8/g;->m:I

    .line 6
    .line 7
    new-instance v0, LJ4/R2;

    .line 8
    .line 9
    invoke-direct {v0, p0}, LJ4/R2;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, LJ3/z;

    .line 13
    .line 14
    const/4 v2, 0x4

    .line 15
    invoke-direct {v1, v2}, LJ3/z;-><init>(I)V

    .line 16
    .line 17
    .line 18
    new-instance v2, LG3/f;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v3, LC8/d;

    .line 24
    .line 25
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v4, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v4, v3, LC8/d;->a:Ljava/util/HashMap;

    .line 34
    .line 35
    new-instance v4, Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v4, v3, LC8/d;->b:Ljava/util/HashMap;

    .line 41
    .line 42
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    iput-wide v4, v3, LC8/d;->c:J

    .line 48
    .line 49
    iput-object v3, p0, Ls8/g;->a:LC8/d;

    .line 50
    .line 51
    new-instance v3, LF/a;

    .line 52
    .line 53
    invoke-direct {v3}, LF/a;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v3, p0, Ls8/g;->h:LF/a;

    .line 57
    .line 58
    new-instance v3, LF/a;

    .line 59
    .line 60
    invoke-direct {v3}, LF/a;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v3, p0, Ls8/g;->j:LF/a;

    .line 64
    .line 65
    new-instance v3, LAh/a;

    .line 66
    .line 67
    invoke-direct {v3}, LAh/a;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object v3, p0, Ls8/g;->g:LAh/a;

    .line 71
    .line 72
    new-instance v3, LXh/b;

    .line 73
    .line 74
    invoke-direct {v3}, LXh/b;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object v3, p0, Ls8/g;->i:LXh/b;

    .line 78
    .line 79
    new-instance v3, LA6/c;

    .line 80
    .line 81
    invoke-direct {v3, p0}, LA6/c;-><init>(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    sget-object v4, Lzh/a;->BUFFER:Lzh/a;

    .line 85
    .line 86
    invoke-static {v3, v4}, Lzh/c;->c(Lzh/e;Lzh/a;)LIh/e;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v3, v5}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v3}, Lzh/c;->f()LIh/r;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    new-instance v5, LIh/t;

    .line 103
    .line 104
    invoke-direct {v5, v3}, LIh/t;-><init>(LIh/r;)V

    .line 105
    .line 106
    .line 107
    iput-object v5, p0, Ls8/g;->b:LIh/t;

    .line 108
    .line 109
    new-instance v3, LJ4/k0;

    .line 110
    .line 111
    const/4 v5, 0x4

    .line 112
    invoke-direct {v3, p0, v5}, LJ4/k0;-><init>(Ljava/lang/Object;I)V

    .line 113
    .line 114
    .line 115
    invoke-static {v3, v4}, Lzh/c;->c(Lzh/e;Lzh/a;)LIh/e;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v3, v4}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v3}, Lzh/c;->f()LIh/r;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    new-instance v4, LIh/t;

    .line 132
    .line 133
    invoke-direct {v4, v3}, LIh/t;-><init>(LIh/r;)V

    .line 134
    .line 135
    .line 136
    iput-object v4, p0, Ls8/g;->d:LIh/t;

    .line 137
    .line 138
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 139
    .line 140
    sget-object v9, LWh/a;->b:LOh/b;

    .line 141
    .line 142
    const-string v4, "unit is null"

    .line 143
    .line 144
    invoke-static {v3, v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    const-string v3, "scheduler is null"

    .line 148
    .line 149
    invoke-static {v9, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    new-instance v4, LIh/k;

    .line 153
    .line 154
    const-wide/16 v5, 0x0

    .line 155
    .line 156
    const-wide/16 v7, 0x1

    .line 157
    .line 158
    move-wide v10, v5

    .line 159
    invoke-static {v10, v11, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 160
    .line 161
    .line 162
    move-result-wide v5

    .line 163
    invoke-static {v10, v11, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 164
    .line 165
    .line 166
    move-result-wide v7

    .line 167
    invoke-direct/range {v4 .. v9}, LIh/k;-><init>(JJLOh/b;)V

    .line 168
    .line 169
    .line 170
    new-instance v3, LIh/o;

    .line 171
    .line 172
    invoke-direct {v3, v4}, LIh/o;-><init>(LIh/k;)V

    .line 173
    .line 174
    .line 175
    sget-object v4, LWh/a;->c:LOh/f;

    .line 176
    .line 177
    invoke-virtual {v3, v4}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    new-instance v4, LIh/m;

    .line 182
    .line 183
    invoke-direct {v4, v3, v0}, LIh/m;-><init>(Lzh/c;LDh/g;)V

    .line 184
    .line 185
    .line 186
    new-instance v0, LIh/m;

    .line 187
    .line 188
    invoke-direct {v0, v4, v1}, LIh/m;-><init>(Lzh/c;LDh/g;)V

    .line 189
    .line 190
    .line 191
    new-instance v1, LIh/g;

    .line 192
    .line 193
    invoke-direct {v1, v0, v2}, LIh/g;-><init>(Lzh/c;LDh/h;)V

    .line 194
    .line 195
    .line 196
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {v1, v0}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {v0}, Lzh/c;->f()LIh/r;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    new-instance v1, LIh/t;

    .line 209
    .line 210
    invoke-direct {v1, v0}, LIh/t;-><init>(LIh/r;)V

    .line 211
    .line 212
    .line 213
    iput-object v1, p0, Ls8/g;->f:LIh/t;

    .line 214
    .line 215
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Ls8/g;->c:LIh/e$b;

    .line 2
    .line 3
    iget-object v0, v0, LIh/e$b;->b:LEh/e;

    .line 4
    .line 5
    invoke-virtual {v0}, LEh/e;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lt8/d;->SERVICE_CANCEL_ALL:Lt8/d;

    .line 12
    .line 13
    iput-object v0, p0, Ls8/g;->k:Lt8/d;

    .line 14
    .line 15
    iget-object v1, p0, Ls8/g;->c:LIh/e$b;

    .line 16
    .line 17
    new-instance v2, Lw2/b;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, v3, v0}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v1, v2}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Ls8/g;->a:LC8/d;

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_0
    iget-object v0, p0, LC8/d;->a:Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LC8/d;->b:Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 37
    .line 38
    .line 39
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    iput-wide v0, p0, LC8/d;->c:J

    .line 45
    .line 46
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    monitor-exit p0

    .line 52
    throw v0

    .line 53
    :cond_0
    return-void
.end method

.method public final b()I
    .locals 2

    .line 1
    iget v0, p0, Ls8/g;->m:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "Downloader Service Count is < 0 "

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget v1, p0, Ls8/g;->m:I

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, " checking the queue if there are items left "

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Ldc/c;->b(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Ls8/g;->l:LE8/e;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, v0, LE8/e;->f:LG8/x;

    .line 34
    .line 35
    invoke-virtual {v0}, LG8/x;->b()Ljava/util/ArrayList;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, Ls8/g;->m:I

    .line 44
    .line 45
    iget v0, p0, Ls8/g;->m:I

    .line 46
    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    invoke-virtual {p0}, Ls8/g;->d()V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget p0, p0, Ls8/g;->m:I

    .line 53
    .line 54
    return p0
.end method

.method public final c(Lt8/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/g;->c:LIh/e$b;

    .line 2
    .line 3
    iget-object v0, v0, LIh/e$b;->b:LEh/e;

    .line 4
    .line 5
    invoke-virtual {v0}, LEh/e;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lt8/d;->CANCEL:Lt8/d;

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Ls8/g;->f(Lt8/b;Lt8/d;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Ls8/g;->j:LF/a;

    .line 17
    .line 18
    invoke-virtual {p1}, Lt8/b;->getId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Ls8/g;->a:LC8/d;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    monitor-enter p0

    .line 31
    :try_start_0
    iget-object v0, p0, LC8/d;->a:Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, LC8/d$b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    monitor-exit p0

    .line 43
    throw p1

    .line 44
    :cond_0
    return-void
.end method

.method public final d()V
    .locals 4

    .line 1
    iget-object v0, p0, Ls8/g;->c:LIh/e$b;

    .line 2
    .line 3
    iget-object v0, v0, LIh/e$b;->b:LEh/e;

    .line 4
    .line 5
    invoke-virtual {v0}, LEh/e;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lt8/d;->SERVICE_COMPLETE_ALL:Lt8/d;

    .line 12
    .line 13
    iput-object v0, p0, Ls8/g;->k:Lt8/d;

    .line 14
    .line 15
    iget-object v1, p0, Ls8/g;->c:LIh/e$b;

    .line 16
    .line 17
    new-instance v2, Lw2/b;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, v3, v0}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v1, v2}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Ls8/g;->a:LC8/d;

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_0
    iget-object v0, p0, LC8/d;->a:Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LC8/d;->b:Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 37
    .line 38
    .line 39
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    iput-wide v0, p0, LC8/d;->c:J

    .line 45
    .line 46
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception v0

    .line 51
    monitor-exit p0

    .line 52
    throw v0

    .line 53
    :cond_0
    return-void
.end method

.method public final e(Lt8/b;Lt8/b;)V
    .locals 6

    .line 1
    iget-object v0, p0, Ls8/g;->c:LIh/e$b;

    .line 2
    .line 3
    iget-object v0, v0, LIh/e$b;->b:LEh/e;

    .line 4
    .line 5
    invoke-virtual {v0}, LEh/e;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lt8/d;->IDLE:Lt8/d;

    .line 12
    .line 13
    invoke-virtual {p0, p2, v0}, Ls8/g;->f(Lt8/b;Lt8/d;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Ls8/g;->a:LC8/d;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    monitor-enter p0

    .line 26
    :try_start_0
    iget-object v2, p0, LC8/d;->b:Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-virtual {v2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/Long;

    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    new-instance v4, LC8/d$b;

    .line 41
    .line 42
    invoke-direct {v4}, LC8/d$b;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object v5, p0, LC8/d;->a:Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-virtual {v5, p2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    iput-wide v2, v4, LC8/d$b;->e:J

    .line 51
    .line 52
    iput-wide v0, v4, LC8/d$b;->f:J

    .line 53
    .line 54
    sget-object v0, LC8/d$c;->USER_INITIATED:LC8/d$c;

    .line 55
    .line 56
    iput-object v0, v4, LC8/d$b;->a:LC8/d$c;

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Lt8/b;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-eqz p2, :cond_1

    .line 63
    .line 64
    iget-object p2, p0, LC8/d;->b:Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    monitor-exit p0

    .line 75
    return-void

    .line 76
    :cond_2
    monitor-exit p0

    .line 77
    return-void

    .line 78
    :goto_1
    monitor-exit p0

    .line 79
    throw p1
.end method

.method public final f(Lt8/b;Lt8/d;)V
    .locals 1

    .line 1
    iget-object p0, p0, Ls8/g;->c:LIh/e$b;

    .line 2
    .line 3
    new-instance v0, Lw2/b;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, v0}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final g(Lt8/c;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ls8/g;->h:LF/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    new-instance v0, LAh/a;

    .line 10
    .line 11
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Ls8/g;->b:LIh/t;

    .line 15
    .line 16
    new-instance v2, Ls8/g$c;

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-direct {v2, v3}, LSh/b;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object p1, v2, Ls8/g$c;->c:Lt8/c;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lzh/c;->a(Lzh/f;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v2}, LAh/a;->c(LAh/b;)Z

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Ls8/g;->d:LIh/t;

    .line 31
    .line 32
    new-instance v2, Ls8/g$a;

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    invoke-direct {v2, v3}, LSh/b;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, v2, Ls8/g$a;->c:Lt8/c;

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Lzh/c;->a(Lzh/f;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v2}, LAh/a;->c(LAh/b;)Z

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Ls8/g;->i:LXh/b;

    .line 47
    .line 48
    new-instance v2, Ls8/g$d;

    .line 49
    .line 50
    invoke-direct {v2}, LSh/a;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p1, v2, Ls8/g$d;->b:Lt8/c;

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Lzh/i;->d(Lzh/k;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v2}, LAh/a;->c(LAh/b;)Z

    .line 59
    .line 60
    .line 61
    invoke-interface {p1}, Lt8/c;->shouldReceiveDownloadProgress()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_0

    .line 66
    .line 67
    invoke-interface {p1}, Lt8/c;->getIdForDownloadProgress()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Ls8/g;->f:LIh/t;

    .line 71
    .line 72
    new-instance v2, Ls8/g$b;

    .line 73
    .line 74
    const/4 v3, 0x1

    .line 75
    invoke-direct {v2, v3}, LSh/b;-><init>(I)V

    .line 76
    .line 77
    .line 78
    iput-object p1, v2, Ls8/g$b;->c:Lt8/c;

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Lzh/c;->a(Lzh/f;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v2}, LAh/a;->c(LAh/b;)Z

    .line 84
    .line 85
    .line 86
    :cond_0
    iget-object v1, p0, Ls8/g;->h:LF/a;

    .line 87
    .line 88
    invoke-virtual {v1, p1, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    iget-object p0, p0, Ls8/g;->g:LAh/a;

    .line 92
    .line 93
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    return-void
.end method

.method public final h(I)V
    .locals 2

    .line 1
    iput p1, p0, Ls8/g;->m:I

    .line 2
    .line 3
    iget-object p0, p0, Ls8/g;->c:LIh/e$b;

    .line 4
    .line 5
    new-instance p1, Lw2/b;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    sget-object v1, Lt8/d;->SERVICE_DOWNLOAD_NUMBER_UPDATE:Lt8/d;

    .line 9
    .line 10
    invoke-direct {p1, v0, v1}, Lw2/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, p1}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

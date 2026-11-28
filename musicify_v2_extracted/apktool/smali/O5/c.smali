.class public final LO5/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LN5/r;
.implements LQ5/g;
.implements LN5/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO5/c$a;
    }
.end annotation


# instance fields
.field public final H:LO5/d;

.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/HashMap;

.field public final c:LO5/b;

.field public d:Z

.field public final e:Ljava/lang/Object;

.field public final f:LN5/w;

.field public final g:LN5/p;

.field public final h:LN5/X;

.field public final j:Landroidx/work/a;

.field public final k:Ljava/util/HashMap;

.field public l:Ljava/lang/Boolean;

.field public final x:LQ5/i;

.field public final y:LV5/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "GreedyScheduler"

    .line 2
    .line 3
    invoke-static {v0}, LM5/r;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/a;LS5/p;LN5/p;LN5/X;LV5/b;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LO5/c;->b:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LO5/c;->e:Ljava/lang/Object;

    .line 17
    .line 18
    new-instance v0, LE6/a;

    .line 19
    .line 20
    invoke-direct {v0}, LE6/a;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v1, LN5/w;

    .line 24
    .line 25
    invoke-direct {v1, v0}, LN5/w;-><init>(LE6/a;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, LO5/c;->f:LN5/w;

    .line 29
    .line 30
    new-instance v0, Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, LO5/c;->k:Ljava/util/HashMap;

    .line 36
    .line 37
    iput-object p1, p0, LO5/c;->a:Landroid/content/Context;

    .line 38
    .line 39
    iget-object p1, p2, Landroidx/work/a;->g:LJ4/n;

    .line 40
    .line 41
    new-instance v0, LO5/b;

    .line 42
    .line 43
    iget-object v1, p2, Landroidx/work/a;->d:LC4/f;

    .line 44
    .line 45
    invoke-direct {v0, p0, p1, v1}, LO5/b;-><init>(LO5/c;LJ4/n;LC4/f;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, LO5/c;->c:LO5/b;

    .line 49
    .line 50
    new-instance v0, LO5/d;

    .line 51
    .line 52
    invoke-direct {v0, p1, p5}, LO5/d;-><init>(LJ4/n;LN5/X;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, LO5/c;->H:LO5/d;

    .line 56
    .line 57
    iput-object p6, p0, LO5/c;->y:LV5/b;

    .line 58
    .line 59
    new-instance p1, LQ5/i;

    .line 60
    .line 61
    invoke-direct {p1, p3}, LQ5/i;-><init>(LS5/p;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, LO5/c;->x:LQ5/i;

    .line 65
    .line 66
    iput-object p2, p0, LO5/c;->j:Landroidx/work/a;

    .line 67
    .line 68
    iput-object p4, p0, LO5/c;->g:LN5/p;

    .line 69
    .line 70
    iput-object p5, p0, LO5/c;->h:LN5/X;

    .line 71
    .line 72
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, LO5/c;->l:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LO5/c;->a:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v1, p0, LO5/c;->j:Landroidx/work/a;

    .line 8
    .line 9
    invoke-static {v0, v1}, Landroidx/work/impl/utils/l;->a(Landroid/content/Context;Landroidx/work/a;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LO5/c;->l:Ljava/lang/Boolean;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, LO5/c;->l:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iget-boolean v0, p0, LO5/c;->d:Z

    .line 36
    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, LO5/c;->g:LN5/p;

    .line 40
    .line 41
    invoke-virtual {v0, p0}, LN5/p;->a(LN5/b;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    iput-boolean v0, p0, LO5/c;->d:Z

    .line 46
    .line 47
    :cond_2
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, LO5/c;->c:LO5/b;

    .line 55
    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    iget-object v1, v0, LO5/b;->d:Ljava/util/HashMap;

    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Ljava/lang/Runnable;

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-object v0, v0, LO5/b;->b:LJ4/n;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, LJ4/n;->a(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    iget-object v0, p0, LO5/c;->f:LN5/w;

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    const-string v1, "workSpecId"

    .line 79
    .line 80
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object v1, v0, LN5/w;->b:Ljava/lang/Object;

    .line 84
    .line 85
    monitor-enter v1

    .line 86
    :try_start_0
    iget-object v0, v0, LN5/w;->a:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, LE6/a;

    .line 89
    .line 90
    invoke-virtual {v0, p1}, LE6/a;->b(Ljava/lang/String;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    monitor-exit v1

    .line 95
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_4

    .line 104
    .line 105
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, LN5/v;

    .line 110
    .line 111
    iget-object v1, p0, LO5/c;->H:LO5/d;

    .line 112
    .line 113
    invoke-virtual {v1, v0}, LO5/d;->a(LN5/v;)V

    .line 114
    .line 115
    .line 116
    const/16 v1, -0x200

    .line 117
    .line 118
    iget-object v2, p0, LO5/c;->h:LN5/X;

    .line 119
    .line 120
    invoke-virtual {v2, v0, v1}, LN5/X;->b(LN5/v;I)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_4
    return-void

    .line 125
    :catchall_0
    move-exception p0

    .line 126
    monitor-exit v1

    .line 127
    throw p0
.end method

.method public final varargs b([LU5/z;)V
    .locals 13

    .line 1
    iget-object v0, p0, LO5/c;->l:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LO5/c;->a:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v1, p0, LO5/c;->j:Landroidx/work/a;

    .line 8
    .line 9
    invoke-static {v0, v1}, Landroidx/work/impl/utils/l;->a(Landroid/content/Context;Landroidx/work/a;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LO5/c;->l:Ljava/lang/Boolean;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, LO5/c;->l:Ljava/lang/Boolean;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iget-boolean v0, p0, LO5/c;->d:Z

    .line 36
    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, LO5/c;->g:LN5/p;

    .line 40
    .line 41
    invoke-virtual {v0, p0}, LN5/p;->a(LN5/b;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    iput-boolean v0, p0, LO5/c;->d:Z

    .line 46
    .line 47
    :cond_2
    new-instance v0, Ljava/util/HashSet;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 50
    .line 51
    .line 52
    new-instance v1, Ljava/util/HashSet;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 55
    .line 56
    .line 57
    array-length v2, p1

    .line 58
    const/4 v3, 0x0

    .line 59
    move v4, v3

    .line 60
    :goto_0
    if-ge v4, v2, :cond_b

    .line 61
    .line 62
    aget-object v5, p1, v4

    .line 63
    .line 64
    invoke-static {v5}, LGj/f;->j(LU5/z;)LU5/r;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    iget-object v7, p0, LO5/c;->f:LN5/w;

    .line 69
    .line 70
    invoke-virtual {v7, v6}, LN5/w;->a(LU5/r;)Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-eqz v6, :cond_3

    .line 75
    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :cond_3
    iget-object v6, p0, LO5/c;->e:Ljava/lang/Object;

    .line 79
    .line 80
    monitor-enter v6

    .line 81
    :try_start_0
    invoke-static {v5}, LGj/f;->j(LU5/z;)LU5/r;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    iget-object v8, p0, LO5/c;->k:Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    check-cast v8, LO5/c$a;

    .line 92
    .line 93
    if-nez v8, :cond_4

    .line 94
    .line 95
    new-instance v8, LO5/c$a;

    .line 96
    .line 97
    iget v9, v5, LU5/z;->k:I

    .line 98
    .line 99
    iget-object v10, p0, LO5/c;->j:Landroidx/work/a;

    .line 100
    .line 101
    iget-object v10, v10, Landroidx/work/a;->d:LC4/f;

    .line 102
    .line 103
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 107
    .line 108
    .line 109
    move-result-wide v10

    .line 110
    invoke-direct {v8, v9, v10, v11}, LO5/c$a;-><init>(IJ)V

    .line 111
    .line 112
    .line 113
    iget-object v9, p0, LO5/c;->k:Ljava/util/HashMap;

    .line 114
    .line 115
    invoke-virtual {v9, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :catchall_0
    move-exception p0

    .line 120
    goto/16 :goto_3

    .line 121
    .line 122
    :cond_4
    :goto_1
    iget-wide v9, v8, LO5/c$a;->b:J

    .line 123
    .line 124
    iget v7, v5, LU5/z;->k:I

    .line 125
    .line 126
    iget v8, v8, LO5/c$a;->a:I

    .line 127
    .line 128
    sub-int/2addr v7, v8

    .line 129
    add-int/lit8 v7, v7, -0x5

    .line 130
    .line 131
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    int-to-long v7, v7

    .line 136
    const-wide/16 v11, 0x7530

    .line 137
    .line 138
    mul-long/2addr v7, v11

    .line 139
    add-long/2addr v7, v9

    .line 140
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 141
    invoke-virtual {v5}, LU5/z;->a()J

    .line 142
    .line 143
    .line 144
    move-result-wide v9

    .line 145
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 146
    .line 147
    .line 148
    move-result-wide v6

    .line 149
    iget-object v8, p0, LO5/c;->j:Landroidx/work/a;

    .line 150
    .line 151
    iget-object v8, v8, Landroidx/work/a;->d:LC4/f;

    .line 152
    .line 153
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 157
    .line 158
    .line 159
    move-result-wide v8

    .line 160
    iget-object v10, v5, LU5/z;->b:LM5/C$b;

    .line 161
    .line 162
    sget-object v11, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 163
    .line 164
    if-ne v10, v11, :cond_a

    .line 165
    .line 166
    cmp-long v8, v8, v6

    .line 167
    .line 168
    if-gez v8, :cond_6

    .line 169
    .line 170
    iget-object v8, p0, LO5/c;->c:LO5/b;

    .line 171
    .line 172
    if-eqz v8, :cond_a

    .line 173
    .line 174
    iget-object v9, v8, LO5/b;->d:Ljava/util/HashMap;

    .line 175
    .line 176
    iget-object v10, v5, LU5/z;->a:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v9, v10}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    check-cast v10, Ljava/lang/Runnable;

    .line 183
    .line 184
    iget-object v11, v8, LO5/b;->b:LJ4/n;

    .line 185
    .line 186
    if-eqz v10, :cond_5

    .line 187
    .line 188
    invoke-virtual {v11, v10}, LJ4/n;->a(Ljava/lang/Runnable;)V

    .line 189
    .line 190
    .line 191
    :cond_5
    new-instance v10, LO5/a;

    .line 192
    .line 193
    const/4 v12, 0x0

    .line 194
    invoke-direct {v10, v8, v12, v5}, LO5/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    iget-object v5, v5, LU5/z;->a:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v9, v5, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    iget-object v5, v8, LO5/b;->c:LC4/f;

    .line 203
    .line 204
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 208
    .line 209
    .line 210
    move-result-wide v8

    .line 211
    sub-long/2addr v6, v8

    .line 212
    invoke-virtual {v11, v10, v6, v7}, LJ4/n;->b(Ljava/lang/Runnable;J)V

    .line 213
    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_6
    sget-object v6, LM5/e;->j:LM5/e;

    .line 217
    .line 218
    iget-object v7, v5, LU5/z;->j:LM5/e;

    .line 219
    .line 220
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    if-nez v6, :cond_9

    .line 225
    .line 226
    iget-object v6, v5, LU5/z;->j:LM5/e;

    .line 227
    .line 228
    iget-boolean v7, v6, LM5/e;->d:Z

    .line 229
    .line 230
    if-eqz v7, :cond_7

    .line 231
    .line 232
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 233
    .line 234
    .line 235
    move-result-object v6

    .line 236
    invoke-virtual {v5}, LU5/z;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 240
    .line 241
    .line 242
    goto :goto_2

    .line 243
    :cond_7
    invoke-virtual {v6}, LM5/e;->a()Z

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    if-eqz v6, :cond_8

    .line 248
    .line 249
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-virtual {v5}, LU5/z;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 257
    .line 258
    .line 259
    goto :goto_2

    .line 260
    :cond_8
    invoke-virtual {v0, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    iget-object v5, v5, LU5/z;->a:Ljava/lang/String;

    .line 264
    .line 265
    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    goto :goto_2

    .line 269
    :cond_9
    iget-object v6, p0, LO5/c;->f:LN5/w;

    .line 270
    .line 271
    invoke-static {v5}, LGj/f;->j(LU5/z;)LU5/r;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    invoke-virtual {v6, v7}, LN5/w;->a(LU5/r;)Z

    .line 276
    .line 277
    .line 278
    move-result v6

    .line 279
    if-nez v6, :cond_a

    .line 280
    .line 281
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    iget-object v6, p0, LO5/c;->f:LN5/w;

    .line 289
    .line 290
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 291
    .line 292
    .line 293
    invoke-static {v5}, LGj/f;->j(LU5/z;)LU5/r;

    .line 294
    .line 295
    .line 296
    move-result-object v5

    .line 297
    invoke-virtual {v6, v5}, LN5/w;->d(LU5/r;)LN5/v;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    iget-object v6, p0, LO5/c;->H:LO5/d;

    .line 302
    .line 303
    invoke-virtual {v6, v5}, LO5/d;->b(LN5/v;)V

    .line 304
    .line 305
    .line 306
    iget-object v6, p0, LO5/c;->h:LN5/X;

    .line 307
    .line 308
    const/4 v7, 0x0

    .line 309
    invoke-virtual {v6, v5, v7}, LN5/X;->a(LN5/v;Landroidx/work/WorkerParameters$a;)V

    .line 310
    .line 311
    .line 312
    :cond_a
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 313
    .line 314
    goto/16 :goto_0

    .line 315
    .line 316
    :goto_3
    :try_start_1
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 317
    throw p0

    .line 318
    :cond_b
    iget-object p1, p0, LO5/c;->e:Ljava/lang/Object;

    .line 319
    .line 320
    monitor-enter p1

    .line 321
    :try_start_2
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 322
    .line 323
    .line 324
    move-result v2

    .line 325
    if-nez v2, :cond_d

    .line 326
    .line 327
    const-string v2, ","

    .line 328
    .line 329
    invoke-static {v2, v1}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    :cond_c
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    if-eqz v1, :cond_d

    .line 348
    .line 349
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    check-cast v1, LU5/z;

    .line 354
    .line 355
    invoke-static {v1}, LGj/f;->j(LU5/z;)LU5/r;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    iget-object v3, p0, LO5/c;->b:Ljava/util/HashMap;

    .line 360
    .line 361
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    if-nez v3, :cond_c

    .line 366
    .line 367
    iget-object v3, p0, LO5/c;->x:LQ5/i;

    .line 368
    .line 369
    iget-object v4, p0, LO5/c;->y:LV5/b;

    .line 370
    .line 371
    invoke-interface {v4}, LV5/b;->a()LNj/C;

    .line 372
    .line 373
    .line 374
    move-result-object v4

    .line 375
    invoke-static {v3, v1, v4, p0}, LQ5/k;->a(LQ5/i;LU5/z;LNj/C;LQ5/g;)LNj/J0;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    iget-object v3, p0, LO5/c;->b:Ljava/util/HashMap;

    .line 380
    .line 381
    invoke-virtual {v3, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    goto :goto_4

    .line 385
    :catchall_1
    move-exception p0

    .line 386
    goto :goto_5

    .line 387
    :cond_d
    monitor-exit p1

    .line 388
    return-void

    .line 389
    :goto_5
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 390
    throw p0
.end method

.method public final c(LU5/z;LQ5/b;)V
    .locals 3

    .line 1
    invoke-static {p1}, LGj/f;->j(LU5/z;)LU5/r;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p2, LQ5/b$a;

    .line 6
    .line 7
    iget-object v1, p0, LO5/c;->h:LN5/X;

    .line 8
    .line 9
    iget-object v2, p0, LO5/c;->H:LO5/d;

    .line 10
    .line 11
    iget-object p0, p0, LO5/c;->f:LN5/w;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LN5/w;->a(LU5/r;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1}, LU5/r;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, LN5/w;->d(LU5/r;)LN5/v;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v2, p0}, LO5/d;->b(LN5/v;)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-virtual {v1, p0, p1}, LN5/X;->a(LN5/v;Landroidx/work/WorkerParameters$a;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1}, LU5/r;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, LN5/w;->c(LU5/r;)LN5/v;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_1

    .line 58
    .line 59
    invoke-virtual {v2, p0}, LO5/d;->a(LN5/v;)V

    .line 60
    .line 61
    .line 62
    check-cast p2, LQ5/b$b;

    .line 63
    .line 64
    iget p1, p2, LQ5/b$b;->a:I

    .line 65
    .line 66
    invoke-virtual {v1, p0, p1}, LN5/X;->b(LN5/v;I)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method public final d(LU5/r;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LO5/c;->f:LN5/w;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LN5/w;->c(LU5/r;)LN5/v;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LO5/c;->H:LO5/d;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, LO5/d;->a(LN5/v;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, LO5/c;->e:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter v0

    .line 17
    :try_start_0
    iget-object v1, p0, LO5/c;->b:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, LNj/r0;

    .line 24
    .line 25
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-interface {v1, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    if-nez p2, :cond_2

    .line 43
    .line 44
    iget-object p2, p0, LO5/c;->e:Ljava/lang/Object;

    .line 45
    .line 46
    monitor-enter p2

    .line 47
    :try_start_1
    iget-object p0, p0, LO5/c;->k:Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    monitor-exit p2

    .line 53
    return-void

    .line 54
    :catchall_0
    move-exception p0

    .line 55
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    throw p0

    .line 57
    :cond_2
    return-void

    .line 58
    :catchall_1
    move-exception p0

    .line 59
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 60
    throw p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

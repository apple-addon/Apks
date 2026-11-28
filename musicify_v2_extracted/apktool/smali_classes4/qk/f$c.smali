.class public final Lqk/f$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lqk/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lqk/q;

.field public final synthetic b:Lqk/f;


# direct methods
.method public constructor <init>(Lqk/f;Lqk/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqk/q;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqk/f$c;->b:Lqk/f;

    .line 5
    .line 6
    iput-object p2, p0, Lqk/f$c;->a:Lqk/q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(ZILwk/C;I)V
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move/from16 v5, p4

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const-string v4, "source"

    .line 9
    .line 10
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v4, p0, Lqk/f$c;->b:Lqk/f;

    .line 14
    .line 15
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    and-int/lit8 v6, v3, 0x1

    .line 21
    .line 22
    if-nez v6, :cond_0

    .line 23
    .line 24
    move v6, v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v6, 0x0

    .line 27
    :goto_0
    const-wide/16 v7, 0x0

    .line 28
    .line 29
    if-eqz v6, :cond_1

    .line 30
    .line 31
    iget-object v2, p0, Lqk/f$c;->b:Lqk/f;

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    new-instance v4, Lwk/f;

    .line 37
    .line 38
    invoke-direct {v4}, Lwk/f;-><init>()V

    .line 39
    .line 40
    .line 41
    int-to-long v9, v5

    .line 42
    invoke-virtual {v1, v9, v10}, Lwk/C;->p(J)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v4, v9, v10}, Lwk/C;->m0(Lwk/f;J)J

    .line 46
    .line 47
    .line 48
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    iget-object v1, v2, Lqk/f;->c:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const/16 v1, 0x5b

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, "] onData"

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    new-instance v0, Lqk/k;

    .line 76
    .line 77
    move/from16 v6, p1

    .line 78
    .line 79
    invoke-direct/range {v0 .. v6}, Lqk/k;-><init>(Ljava/lang/String;Lqk/f;ILwk/f;IZ)V

    .line 80
    .line 81
    .line 82
    iget-object v1, v2, Lqk/f;->j:Lmk/c;

    .line 83
    .line 84
    invoke-virtual {v1, v0, v7, v8}, Lmk/c;->c(Lmk/a;J)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_1
    iget-object v6, p0, Lqk/f$c;->b:Lqk/f;

    .line 89
    .line 90
    invoke-virtual {v6, v3}, Lqk/f;->c(I)Lqk/r;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    if-nez v6, :cond_2

    .line 95
    .line 96
    iget-object v2, p0, Lqk/f$c;->b:Lqk/f;

    .line 97
    .line 98
    sget-object v4, Lqk/b;->PROTOCOL_ERROR:Lqk/b;

    .line 99
    .line 100
    invoke-virtual {v2, v3, v4}, Lqk/f;->l(ILqk/b;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, Lqk/f$c;->b:Lqk/f;

    .line 104
    .line 105
    int-to-long v2, v5

    .line 106
    invoke-virtual {v0, v2, v3}, Lqk/f;->j(J)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v2, v3}, Lwk/C;->r(J)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_2
    sget-object v0, Lkk/b;->a:[B

    .line 114
    .line 115
    iget-object v0, v6, Lqk/r;->i:Lqk/r$b;

    .line 116
    .line 117
    int-to-long v9, v5

    .line 118
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    move-wide v11, v9

    .line 122
    :goto_1
    cmp-long v3, v11, v7

    .line 123
    .line 124
    if-lez v3, :cond_a

    .line 125
    .line 126
    iget-object v3, v0, Lqk/r$b;->f:Lqk/r;

    .line 127
    .line 128
    monitor-enter v3

    .line 129
    :try_start_0
    iget-boolean v5, v0, Lqk/r$b;->b:Z

    .line 130
    .line 131
    iget-object v13, v0, Lqk/r$b;->d:Lwk/f;

    .line 132
    .line 133
    iget-wide v13, v13, Lwk/f;->b:J

    .line 134
    .line 135
    add-long/2addr v13, v11

    .line 136
    move p0, v5

    .line 137
    iget-wide v4, v0, Lqk/r$b;->a:J

    .line 138
    .line 139
    cmp-long v4, v13, v4

    .line 140
    .line 141
    if-lez v4, :cond_3

    .line 142
    .line 143
    move v4, v2

    .line 144
    goto :goto_2

    .line 145
    :cond_3
    const/4 v4, 0x0

    .line 146
    :goto_2
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 147
    .line 148
    monitor-exit v3

    .line 149
    if-eqz v4, :cond_4

    .line 150
    .line 151
    invoke-virtual {v1, v11, v12}, Lwk/C;->r(J)V

    .line 152
    .line 153
    .line 154
    iget-object v0, v0, Lqk/r$b;->f:Lqk/r;

    .line 155
    .line 156
    sget-object v1, Lqk/b;->FLOW_CONTROL_ERROR:Lqk/b;

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Lqk/r;->e(Lqk/b;)V

    .line 159
    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_4
    if-eqz p0, :cond_5

    .line 163
    .line 164
    invoke-virtual {v1, v11, v12}, Lwk/C;->r(J)V

    .line 165
    .line 166
    .line 167
    goto :goto_6

    .line 168
    :cond_5
    iget-object v3, v0, Lqk/r$b;->c:Lwk/f;

    .line 169
    .line 170
    invoke-virtual {v1, v3, v11, v12}, Lwk/C;->m0(Lwk/f;J)J

    .line 171
    .line 172
    .line 173
    move-result-wide v3

    .line 174
    const-wide/16 v13, -0x1

    .line 175
    .line 176
    cmp-long v5, v3, v13

    .line 177
    .line 178
    if-eqz v5, :cond_9

    .line 179
    .line 180
    sub-long/2addr v11, v3

    .line 181
    iget-object v3, v0, Lqk/r$b;->f:Lqk/r;

    .line 182
    .line 183
    monitor-enter v3

    .line 184
    :try_start_1
    iget-boolean v4, v0, Lqk/r$b;->e:Z

    .line 185
    .line 186
    if-eqz v4, :cond_6

    .line 187
    .line 188
    iget-object v4, v0, Lqk/r$b;->c:Lwk/f;

    .line 189
    .line 190
    invoke-virtual {v4}, Lwk/f;->a()V

    .line 191
    .line 192
    .line 193
    goto :goto_4

    .line 194
    :catchall_0
    move-exception v0

    .line 195
    goto :goto_5

    .line 196
    :cond_6
    iget-object v4, v0, Lqk/r$b;->d:Lwk/f;

    .line 197
    .line 198
    iget-wide v13, v4, Lwk/f;->b:J

    .line 199
    .line 200
    cmp-long v5, v13, v7

    .line 201
    .line 202
    if-nez v5, :cond_7

    .line 203
    .line 204
    move v5, v2

    .line 205
    goto :goto_3

    .line 206
    :cond_7
    const/4 v5, 0x0

    .line 207
    :goto_3
    iget-object v13, v0, Lqk/r$b;->c:Lwk/f;

    .line 208
    .line 209
    invoke-virtual {v4, v13}, Lwk/f;->f0(Lwk/I;)V

    .line 210
    .line 211
    .line 212
    if-eqz v5, :cond_8

    .line 213
    .line 214
    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 215
    .line 216
    .line 217
    :cond_8
    :goto_4
    monitor-exit v3

    .line 218
    goto :goto_1

    .line 219
    :goto_5
    monitor-exit v3

    .line 220
    throw v0

    .line 221
    :cond_9
    new-instance v0, Ljava/io/EOFException;

    .line 222
    .line 223
    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    .line 224
    .line 225
    .line 226
    throw v0

    .line 227
    :catchall_1
    move-exception v0

    .line 228
    monitor-exit v3

    .line 229
    throw v0

    .line 230
    :cond_a
    sget-object v1, Lkk/b;->a:[B

    .line 231
    .line 232
    iget-object v0, v0, Lqk/r$b;->f:Lqk/r;

    .line 233
    .line 234
    iget-object v0, v0, Lqk/r;->b:Lqk/f;

    .line 235
    .line 236
    invoke-virtual {v0, v9, v10}, Lqk/f;->j(J)V

    .line 237
    .line 238
    .line 239
    :goto_6
    if-eqz p1, :cond_b

    .line 240
    .line 241
    sget-object v0, Lkk/b;->b:Ljk/t;

    .line 242
    .line 243
    invoke-virtual {v6, v0, v2}, Lqk/r;->i(Ljk/t;Z)V

    .line 244
    .line 245
    .line 246
    :cond_b
    return-void
.end method

.method public final b(ILjava/util/List;Z)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lqk/f$c;->b:Lqk/f;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    and-int/lit8 v1, p1, 0x1

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    const/16 v3, 0x5b

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v6, p0, Lqk/f$c;->b:Lqk/f;

    .line 22
    .line 23
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    new-instance p0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object v0, v6, Lqk/f;->c:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v0, "] onHeaders"

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    new-instance v4, Lqk/l;

    .line 52
    .line 53
    move v7, p1

    .line 54
    move-object v8, p2

    .line 55
    move v9, p3

    .line 56
    invoke-direct/range {v4 .. v9}, Lqk/l;-><init>(Ljava/lang/String;Lqk/f;ILjava/util/List;Z)V

    .line 57
    .line 58
    .line 59
    iget-object p0, v6, Lqk/f;->j:Lmk/c;

    .line 60
    .line 61
    invoke-virtual {p0, v4, v1, v2}, Lmk/c;->c(Lmk/a;J)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    move v6, p1

    .line 66
    move-object v8, p2

    .line 67
    move v9, p3

    .line 68
    iget-object v7, p0, Lqk/f$c;->b:Lqk/f;

    .line 69
    .line 70
    monitor-enter v7

    .line 71
    :try_start_0
    invoke-virtual {v7, v6}, Lqk/f;->c(I)Lqk/r;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-nez p0, :cond_5

    .line 76
    .line 77
    iget-boolean p0, v7, Lqk/f;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    if-eqz p0, :cond_2

    .line 80
    .line 81
    monitor-exit v7

    .line 82
    return-void

    .line 83
    :cond_2
    :try_start_1
    iget p0, v7, Lqk/f;->d:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    .line 85
    if-gt v6, p0, :cond_3

    .line 86
    .line 87
    monitor-exit v7

    .line 88
    return-void

    .line 89
    :cond_3
    :try_start_2
    rem-int/lit8 p1, v6, 0x2

    .line 90
    .line 91
    iget p0, v7, Lqk/f;->e:I

    .line 92
    .line 93
    rem-int/lit8 p0, p0, 0x2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 94
    .line 95
    if-ne p1, p0, :cond_4

    .line 96
    .line 97
    monitor-exit v7

    .line 98
    return-void

    .line 99
    :cond_4
    :try_start_3
    invoke-static {v8}, Lkk/b;->v(Ljava/util/List;)Ljk/t;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    new-instance v5, Lqk/r;

    .line 104
    .line 105
    const/4 v8, 0x0

    .line 106
    invoke-direct/range {v5 .. v10}, Lqk/r;-><init>(ILqk/f;ZZLjk/t;)V

    .line 107
    .line 108
    .line 109
    iput v6, v7, Lqk/f;->d:I

    .line 110
    .line 111
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    iget-object p1, v7, Lqk/f;->b:Ljava/util/LinkedHashMap;

    .line 116
    .line 117
    invoke-interface {p1, p0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    iget-object p0, v7, Lqk/f;->g:Lmk/d;

    .line 121
    .line 122
    invoke-virtual {p0}, Lmk/d;->e()Lmk/c;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    new-instance p1, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    iget-object p2, v7, Lqk/f;->c:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string p2, "] onStream"

    .line 143
    .line 144
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    new-instance p2, Lqk/h;

    .line 152
    .line 153
    invoke-direct {p2, p1, v7, v5}, Lqk/h;-><init>(Ljava/lang/String;Lqk/f;Lqk/r;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, p2, v1, v2}, Lmk/c;->c(Lmk/a;J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 157
    .line 158
    .line 159
    monitor-exit v7

    .line 160
    return-void

    .line 161
    :catchall_0
    move-exception v0

    .line 162
    move-object p0, v0

    .line 163
    goto :goto_1

    .line 164
    :cond_5
    :try_start_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 165
    .line 166
    monitor-exit v7

    .line 167
    invoke-static {v8}, Lkk/b;->v(Ljava/util/List;)Ljk/t;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p0, p1, v9}, Lqk/r;->i(Ljk/t;Z)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :goto_1
    monitor-exit v7

    .line 176
    throw p0
.end method

.method public final c(ILjava/util/List;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lqk/f$c;->b:Lqk/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Lqk/f;->a0:Ljava/util/LinkedHashSet;

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object p2, Lqk/b;->PROTOCOL_ERROR:Lqk/b;

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Lqk/f;->l(ILqk/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_1
    iget-object v0, p0, Lqk/f;->a0:Ljava/util/LinkedHashSet;

    .line 29
    .line 30
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    monitor-exit p0

    .line 38
    iget-object v0, p0, Lqk/f;->j:Lmk/c;

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lqk/f;->c:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const/16 v2, 0x5b

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, "] onRequest"

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    new-instance v2, Lqk/m;

    .line 68
    .line 69
    invoke-direct {v2, v1, p0, p1, p2}, Lqk/m;-><init>(Ljava/lang/String;Lqk/f;ILjava/util/List;)V

    .line 70
    .line 71
    .line 72
    const-wide/16 p0, 0x0

    .line 73
    .line 74
    invoke-virtual {v0, v2, p0, p1}, Lmk/c;->c(Lmk/a;J)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :goto_0
    monitor-exit p0

    .line 79
    throw p1
.end method

.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lqk/f$c;->b:Lqk/f;

    .line 2
    .line 3
    iget-object v1, p0, Lqk/f$c;->a:Lqk/q;

    .line 4
    .line 5
    sget-object v2, Lqk/b;->INTERNAL_ERROR:Lqk/b;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    :try_start_0
    invoke-virtual {v1, v3, p0}, Lqk/q;->a(ZLqk/f$c;)Z

    .line 10
    .line 11
    .line 12
    move-result v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :try_start_1
    invoke-virtual {v1, v3, p0}, Lqk/q;->a(ZLqk/f$c;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    sget-object p0, Lqk/b;->NO_ERROR:Lqk/b;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    .line 24
    :try_start_2
    sget-object v2, Lqk/b;->CANCEL:Lqk/b;
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 25
    .line 26
    invoke-virtual {v0, p0, v2, v4}, Lqk/f;->a(Lqk/b;Lqk/b;Ljava/io/IOException;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    invoke-static {v1}, Lkk/b;->d(Ljava/io/Closeable;)V

    .line 30
    .line 31
    .line 32
    goto :goto_4

    .line 33
    :catchall_0
    move-exception v3

    .line 34
    goto :goto_5

    .line 35
    :catch_0
    move-exception v3

    .line 36
    move-object v4, v3

    .line 37
    goto :goto_3

    .line 38
    :catchall_1
    move-exception v3

    .line 39
    :goto_1
    move-object p0, v2

    .line 40
    goto :goto_5

    .line 41
    :catch_1
    move-exception p0

    .line 42
    move-object v4, p0

    .line 43
    move-object p0, v2

    .line 44
    goto :goto_3

    .line 45
    :cond_1
    :try_start_3
    new-instance p0, Ljava/io/IOException;

    .line 46
    .line 47
    const-string v3, "Required SETTINGS preface not received"

    .line 48
    .line 49
    invoke-direct {p0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 53
    :goto_2
    move-object v3, p0

    .line 54
    goto :goto_1

    .line 55
    :catchall_2
    move-exception p0

    .line 56
    goto :goto_2

    .line 57
    :goto_3
    :try_start_4
    sget-object p0, Lqk/b;->PROTOCOL_ERROR:Lqk/b;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 58
    .line 59
    invoke-virtual {v0, p0, p0, v4}, Lqk/f;->a(Lqk/b;Lqk/b;Ljava/io/IOException;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :goto_5
    invoke-virtual {v0, p0, v2, v4}, Lqk/f;->a(Lqk/b;Lqk/b;Ljava/io/IOException;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v1}, Lkk/b;->d(Ljava/io/Closeable;)V

    .line 70
    .line 71
    .line 72
    throw v3
.end method

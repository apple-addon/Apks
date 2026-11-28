.class public final Lqk/r$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lwk/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lqk/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:J

.field public b:Z

.field public final c:Lwk/f;

.field public final d:Lwk/f;

.field public e:Z

.field public final synthetic f:Lqk/r;


# direct methods
.method public constructor <init>(Lqk/r;JZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqk/r$b;->f:Lqk/r;

    .line 5
    .line 6
    iput-wide p2, p0, Lqk/r$b;->a:J

    .line 7
    .line 8
    iput-boolean p4, p0, Lqk/r$b;->b:Z

    .line 9
    .line 10
    new-instance p1, Lwk/f;

    .line 11
    .line 12
    invoke-direct {p1}, Lwk/f;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lqk/r$b;->c:Lwk/f;

    .line 16
    .line 17
    new-instance p1, Lwk/f;

    .line 18
    .line 19
    invoke-direct {p1}, Lwk/f;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lqk/r$b;->d:Lwk/f;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lqk/r$b;->f:Lqk/r;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lqk/r$b;->e:Z

    .line 6
    .line 7
    iget-object v1, p0, Lqk/r$b;->d:Lwk/f;

    .line 8
    .line 9
    iget-wide v2, v1, Lwk/f;->b:J

    .line 10
    .line 11
    invoke-virtual {v1}, Lwk/f;->a()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 15
    .line 16
    .line 17
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    monitor-exit v0

    .line 20
    const-wide/16 v0, 0x0

    .line 21
    .line 22
    cmp-long v0, v2, v0

    .line 23
    .line 24
    if-lez v0, :cond_0

    .line 25
    .line 26
    sget-object v0, Lkk/b;->a:[B

    .line 27
    .line 28
    iget-object v0, p0, Lqk/r$b;->f:Lqk/r;

    .line 29
    .line 30
    iget-object v0, v0, Lqk/r;->b:Lqk/f;

    .line 31
    .line 32
    invoke-virtual {v0, v2, v3}, Lqk/f;->j(J)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object p0, p0, Lqk/r$b;->f:Lqk/r;

    .line 36
    .line 37
    invoke-virtual {p0}, Lqk/r;->a()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    monitor-exit v0

    .line 43
    throw p0
.end method

.method public final m0(Lwk/f;J)J
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-wide/from16 v2, p2

    .line 4
    .line 5
    const-string v4, "sink"

    .line 6
    .line 7
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v4, 0x0

    .line 11
    .line 12
    cmp-long v6, v2, v4

    .line 13
    .line 14
    if-ltz v6, :cond_9

    .line 15
    .line 16
    :goto_0
    iget-object v6, p0, Lqk/r$b;->f:Lqk/r;

    .line 17
    .line 18
    monitor-enter v6

    .line 19
    :try_start_0
    iget-object v7, v6, Lqk/r;->k:Lqk/r$c;

    .line 20
    .line 21
    invoke-virtual {v7}, Lwk/b;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 22
    .line 23
    .line 24
    :try_start_1
    monitor-enter v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    :try_start_2
    iget-object v7, v6, Lqk/r;->m:Lqk/b;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 26
    .line 27
    :try_start_3
    monitor-exit v6

    .line 28
    if-eqz v7, :cond_0

    .line 29
    .line 30
    iget-boolean v7, p0, Lqk/r$b;->b:Z

    .line 31
    .line 32
    if-nez v7, :cond_0

    .line 33
    .line 34
    iget-object v7, v6, Lqk/r;->n:Ljava/io/IOException;

    .line 35
    .line 36
    if-nez v7, :cond_1

    .line 37
    .line 38
    new-instance v7, Lqk/w;

    .line 39
    .line 40
    monitor-enter v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 41
    :try_start_4
    iget-object v8, v6, Lqk/r;->m:Lqk/b;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 42
    .line 43
    :try_start_5
    monitor-exit v6

    .line 44
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v7, v8}, Lqk/w;-><init>(Lqk/b;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    goto/16 :goto_3

    .line 53
    .line 54
    :catchall_1
    move-exception v0

    .line 55
    :try_start_6
    monitor-exit v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 56
    :try_start_7
    throw v0

    .line 57
    :cond_0
    const/4 v7, 0x0

    .line 58
    :cond_1
    :goto_1
    iget-boolean v8, p0, Lqk/r$b;->e:Z

    .line 59
    .line 60
    if-nez v8, :cond_8

    .line 61
    .line 62
    iget-object v8, p0, Lqk/r$b;->d:Lwk/f;

    .line 63
    .line 64
    iget-wide v9, v8, Lwk/f;->b:J

    .line 65
    .line 66
    cmp-long v11, v9, v4

    .line 67
    .line 68
    const-wide/16 v12, -0x1

    .line 69
    .line 70
    const/4 v14, 0x0

    .line 71
    if-lez v11, :cond_2

    .line 72
    .line 73
    invoke-static {v2, v3, v9, v10}, Ljava/lang/Math;->min(JJ)J

    .line 74
    .line 75
    .line 76
    move-result-wide v9

    .line 77
    invoke-virtual {v8, v1, v9, v10}, Lwk/f;->m0(Lwk/f;J)J

    .line 78
    .line 79
    .line 80
    move-result-wide v8

    .line 81
    iget-wide v10, v6, Lqk/r;->c:J

    .line 82
    .line 83
    add-long/2addr v10, v8

    .line 84
    iput-wide v10, v6, Lqk/r;->c:J

    .line 85
    .line 86
    iget-wide v4, v6, Lqk/r;->d:J

    .line 87
    .line 88
    sub-long/2addr v10, v4

    .line 89
    if-nez v7, :cond_4

    .line 90
    .line 91
    iget-object v4, v6, Lqk/r;->b:Lqk/f;

    .line 92
    .line 93
    iget-object v4, v4, Lqk/f;->M:Lqk/v;

    .line 94
    .line 95
    invoke-virtual {v4}, Lqk/v;->a()I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    div-int/lit8 v4, v4, 0x2

    .line 100
    .line 101
    int-to-long v4, v4

    .line 102
    cmp-long v4, v10, v4

    .line 103
    .line 104
    if-ltz v4, :cond_4

    .line 105
    .line 106
    iget-object v4, v6, Lqk/r;->b:Lqk/f;

    .line 107
    .line 108
    iget v5, v6, Lqk/r;->a:I

    .line 109
    .line 110
    invoke-virtual {v4, v5, v10, v11}, Lqk/f;->m(IJ)V

    .line 111
    .line 112
    .line 113
    iget-wide v4, v6, Lqk/r;->c:J

    .line 114
    .line 115
    iput-wide v4, v6, Lqk/r;->d:J

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_2
    iget-boolean v4, p0, Lqk/r$b;->b:Z

    .line 119
    .line 120
    if-nez v4, :cond_3

    .line 121
    .line 122
    if-nez v7, :cond_3

    .line 123
    .line 124
    invoke-virtual {v6}, Lqk/r;->k()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 125
    .line 126
    .line 127
    const/4 v14, 0x1

    .line 128
    :cond_3
    move-wide v8, v12

    .line 129
    :cond_4
    :goto_2
    :try_start_8
    iget-object v4, v6, Lqk/r;->k:Lqk/r$c;

    .line 130
    .line 131
    invoke-virtual {v4}, Lqk/r$c;->k()V

    .line 132
    .line 133
    .line 134
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 135
    .line 136
    monitor-exit v6

    .line 137
    if-eqz v14, :cond_5

    .line 138
    .line 139
    const-wide/16 v4, 0x0

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_5
    cmp-long v0, v8, v12

    .line 143
    .line 144
    if-eqz v0, :cond_6

    .line 145
    .line 146
    return-wide v8

    .line 147
    :cond_6
    if-nez v7, :cond_7

    .line 148
    .line 149
    return-wide v12

    .line 150
    :cond_7
    throw v7

    .line 151
    :catchall_2
    move-exception v0

    .line 152
    goto :goto_4

    .line 153
    :cond_8
    :try_start_9
    new-instance v0, Ljava/io/IOException;

    .line 154
    .line 155
    const-string v1, "stream closed"

    .line 156
    .line 157
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 161
    :catchall_3
    move-exception v0

    .line 162
    :try_start_a
    monitor-exit v6
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 163
    :try_start_b
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 164
    :goto_3
    :try_start_c
    iget-object v1, v6, Lqk/r;->k:Lqk/r$c;

    .line 165
    .line 166
    invoke-virtual {v1}, Lqk/r$c;->k()V

    .line 167
    .line 168
    .line 169
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 170
    :goto_4
    monitor-exit v6

    .line 171
    throw v0

    .line 172
    :cond_9
    const-string v0, "byteCount < 0: "

    .line 173
    .line 174
    invoke-static {v2, v3, v0}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 179
    .line 180
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw v1
.end method

.method public final q()Lwk/J;
    .locals 0

    .line 1
    iget-object p0, p0, Lqk/r$b;->f:Lqk/r;

    .line 2
    .line 3
    iget-object p0, p0, Lqk/r;->k:Lqk/r$c;

    .line 4
    .line 5
    return-object p0
.end method

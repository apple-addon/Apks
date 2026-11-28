.class public final LRe/F2;
.super LRe/j0;
.source "MusicApp"


# instance fields
.field public volatile c:LRe/D2;

.field public volatile d:LRe/D2;

.field public e:LRe/D2;

.field public final f:Ljava/util/concurrent/ConcurrentHashMap;

.field public g:Lcom/google/android/gms/internal/measurement/A0;

.field public volatile h:Z

.field public volatile j:LRe/D2;

.field public k:LRe/D2;

.field public l:Z

.field public final x:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LRe/j0;-><init>(LRe/R0;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LRe/F2;->x:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LRe/F2;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final m()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final p(Z)LRe/D2;
    .locals 0

    .line 1
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/O;->g()V

    .line 5
    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, LRe/F2;->e:LRe/D2;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p1, p0, LRe/F2;->e:LRe/D2;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_1
    iget-object p0, p0, LRe/F2;->k:LRe/D2;

    .line 18
    .line 19
    return-object p0
.end method

.method public final q(LRe/D2;LRe/D2;JZLandroid/os/Bundle;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-wide/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v5, p6

    .line 10
    .line 11
    invoke-virtual {v0}, LRe/O;->g()V

    .line 12
    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x1

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    iget-wide v8, v1, LRe/D2;->c:J

    .line 19
    .line 20
    iget-wide v10, v2, LRe/D2;->c:J

    .line 21
    .line 22
    cmp-long v8, v10, v8

    .line 23
    .line 24
    if-nez v8, :cond_1

    .line 25
    .line 26
    iget-object v8, v2, LRe/D2;->b:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v9, v1, LRe/D2;->b:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v8, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    if-eqz v8, :cond_1

    .line 35
    .line 36
    iget-object v8, v2, LRe/D2;->a:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v9, v1, LRe/D2;->a:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v8, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    if-nez v8, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move v8, v6

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    :goto_0
    move v8, v7

    .line 50
    :goto_1
    if-eqz p5, :cond_2

    .line 51
    .line 52
    iget-object v9, v0, LRe/F2;->e:LRe/D2;

    .line 53
    .line 54
    if-eqz v9, :cond_2

    .line 55
    .line 56
    move v6, v7

    .line 57
    :cond_2
    iget-boolean v9, v1, LRe/D2;->e:Z

    .line 58
    .line 59
    iget-object v10, v0, LRe/u1;->a:LRe/R0;

    .line 60
    .line 61
    if-eqz v8, :cond_c

    .line 62
    .line 63
    new-instance v8, Landroid/os/Bundle;

    .line 64
    .line 65
    if-eqz v5, :cond_3

    .line 66
    .line 67
    invoke-direct {v8, v5}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 68
    .line 69
    .line 70
    :goto_2
    move-object v14, v8

    .line 71
    goto :goto_3

    .line 72
    :cond_3
    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :goto_3
    invoke-static {v1, v14, v7}, LRe/o4;->z(LRe/D2;Landroid/os/Bundle;Z)V

    .line 77
    .line 78
    .line 79
    if-eqz v2, :cond_6

    .line 80
    .line 81
    iget-object v5, v2, LRe/D2;->a:Ljava/lang/String;

    .line 82
    .line 83
    if-eqz v5, :cond_4

    .line 84
    .line 85
    const-string v8, "_pn"

    .line 86
    .line 87
    invoke-virtual {v14, v8, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    iget-object v5, v2, LRe/D2;->b:Ljava/lang/String;

    .line 91
    .line 92
    if-eqz v5, :cond_5

    .line 93
    .line 94
    const-string v8, "_pc"

    .line 95
    .line 96
    invoke-virtual {v14, v8, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_5
    const-string v5, "_pi"

    .line 100
    .line 101
    iget-wide v11, v2, LRe/D2;->c:J

    .line 102
    .line 103
    invoke-virtual {v14, v5, v11, v12}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 104
    .line 105
    .line 106
    :cond_6
    if-eqz v6, :cond_7

    .line 107
    .line 108
    invoke-virtual {v0}, LRe/O;->l()LRe/B3;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    iget-object v2, v2, LRe/B3;->f:LRe/H3;

    .line 113
    .line 114
    const-wide/16 p5, 0x0

    .line 115
    .line 116
    iget-wide v11, v2, LRe/H3;->b:J

    .line 117
    .line 118
    sub-long v11, v3, v11

    .line 119
    .line 120
    iput-wide v3, v2, LRe/H3;->b:J

    .line 121
    .line 122
    cmp-long v2, v11, p5

    .line 123
    .line 124
    if-lez v2, :cond_8

    .line 125
    .line 126
    invoke-virtual {v0}, LRe/u1;->e()LRe/o4;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v2, v14, v11, v12}, LRe/o4;->C(Landroid/os/Bundle;J)V

    .line 131
    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_7
    const-wide/16 p5, 0x0

    .line 135
    .line 136
    :cond_8
    :goto_4
    iget-object v2, v10, LRe/R0;->g:LRe/j;

    .line 137
    .line 138
    invoke-virtual {v2}, LRe/j;->t()Z

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-nez v2, :cond_9

    .line 143
    .line 144
    const-string v2, "_mst"

    .line 145
    .line 146
    const-wide/16 v11, 0x1

    .line 147
    .line 148
    invoke-virtual {v14, v2, v11, v12}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 149
    .line 150
    .line 151
    :cond_9
    if-eqz v9, :cond_a

    .line 152
    .line 153
    const-string v2, "app"

    .line 154
    .line 155
    :goto_5
    move-object v15, v2

    .line 156
    goto :goto_6

    .line 157
    :cond_a
    const-string v2, "auto"

    .line 158
    .line 159
    goto :goto_5

    .line 160
    :goto_6
    iget-object v2, v10, LRe/R0;->H:Lse/a;

    .line 161
    .line 162
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 166
    .line 167
    .line 168
    move-result-wide v11

    .line 169
    if-eqz v9, :cond_b

    .line 170
    .line 171
    iget-wide v7, v1, LRe/D2;->f:J

    .line 172
    .line 173
    cmp-long v5, v7, p5

    .line 174
    .line 175
    if-eqz v5, :cond_b

    .line 176
    .line 177
    move-wide v12, v7

    .line 178
    goto :goto_7

    .line 179
    :cond_b
    move-wide v12, v11

    .line 180
    :goto_7
    invoke-virtual {v0}, LRe/O;->h()LRe/I1;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    const-string v16, "_vs"

    .line 185
    .line 186
    invoke-virtual/range {v11 .. v16}, LRe/I1;->p(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    :cond_c
    if-eqz v6, :cond_d

    .line 190
    .line 191
    iget-object v5, v0, LRe/F2;->e:LRe/D2;

    .line 192
    .line 193
    const/4 v2, 0x1

    .line 194
    invoke-virtual {v0, v5, v2, v3, v4}, LRe/F2;->r(LRe/D2;ZJ)V

    .line 195
    .line 196
    .line 197
    :cond_d
    iput-object v1, v0, LRe/F2;->e:LRe/D2;

    .line 198
    .line 199
    if-eqz v9, :cond_e

    .line 200
    .line 201
    iput-object v1, v0, LRe/F2;->k:LRe/D2;

    .line 202
    .line 203
    :cond_e
    invoke-static {v10}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    new-instance v2, LRe/e3;

    .line 208
    .line 209
    invoke-direct {v2, v0, v1}, LRe/e3;-><init>(LRe/K2;LRe/D2;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, v2}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 213
    .line 214
    .line 215
    return-void
.end method

.method public final r(LRe/D2;ZJ)V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/R0;->Q:LRe/w;

    .line 4
    .line 5
    invoke-static {v1}, LRe/R0;->d(LRe/O;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    invoke-virtual {v1, v2, v3}, LRe/w;->m(J)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-boolean v1, p1, LRe/D2;->d:Z

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v1, v0

    .line 30
    :goto_0
    invoke-virtual {p0}, LRe/O;->l()LRe/B3;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    iget-object p0, p0, LRe/B3;->f:LRe/H3;

    .line 35
    .line 36
    invoke-virtual {p0, p3, p4, v1, p2}, LRe/H3;->a(JZZ)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    iput-boolean v0, p1, LRe/D2;->d:Z

    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final s(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 2
    .line 3
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 4
    .line 5
    invoke-virtual {v0}, LRe/j;->t()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    if-nez p2, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const-string v0, "com.google.app_measurement.screen_service"

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-nez p2, :cond_2

    .line 22
    .line 23
    :goto_0
    return-void

    .line 24
    :cond_2
    new-instance v0, LRe/D2;

    .line 25
    .line 26
    const-string v1, "name"

    .line 27
    .line 28
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v2, "referrer_name"

    .line 33
    .line 34
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const-string v3, "id"

    .line 39
    .line 40
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v3

    .line 44
    invoke-direct {v0, v1, v2, v3, v4}, LRe/D2;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, LRe/F2;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 48
    .line 49
    iget p1, p1, Lcom/google/android/gms/internal/measurement/A0;->a:I

    .line 50
    .line 51
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p0, p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final t(Ljava/lang/String;LRe/D2;Z)V
    .locals 12

    .line 1
    iget-object v2, p0, LRe/F2;->c:LRe/D2;

    .line 2
    .line 3
    if-nez v2, :cond_0

    .line 4
    .line 5
    iget-object v2, p0, LRe/F2;->d:LRe/D2;

    .line 6
    .line 7
    :goto_0
    move-object v3, v2

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-object v2, p0, LRe/F2;->c:LRe/D2;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :goto_1
    iget-object v2, p2, LRe/D2;->b:Ljava/lang/String;

    .line 13
    .line 14
    if-nez v2, :cond_2

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual/range {p0 .. p1}, LRe/F2;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    :goto_2
    move-object v6, v2

    .line 23
    goto :goto_3

    .line 24
    :cond_1
    const/4 v2, 0x0

    .line 25
    goto :goto_2

    .line 26
    :goto_3
    new-instance v4, LRe/D2;

    .line 27
    .line 28
    iget-object v5, p2, LRe/D2;->a:Ljava/lang/String;

    .line 29
    .line 30
    iget-wide v7, p2, LRe/D2;->c:J

    .line 31
    .line 32
    iget-boolean v9, p2, LRe/D2;->e:Z

    .line 33
    .line 34
    iget-wide v10, p2, LRe/D2;->f:J

    .line 35
    .line 36
    invoke-direct/range {v4 .. v11}, LRe/D2;-><init>(Ljava/lang/String;Ljava/lang/String;JZJ)V

    .line 37
    .line 38
    .line 39
    move-object v2, v4

    .line 40
    goto :goto_4

    .line 41
    :cond_2
    move-object v2, p2

    .line 42
    :goto_4
    iget-object v0, p0, LRe/F2;->c:LRe/D2;

    .line 43
    .line 44
    iput-object v0, p0, LRe/F2;->d:LRe/D2;

    .line 45
    .line 46
    iput-object v2, p0, LRe/F2;->c:LRe/D2;

    .line 47
    .line 48
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 49
    .line 50
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 56
    .line 57
    .line 58
    move-result-wide v4

    .line 59
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    new-instance v0, LRe/H2;

    .line 64
    .line 65
    move-object v1, p0

    .line 66
    move v6, p3

    .line 67
    invoke-direct/range {v0 .. v6}, LRe/H2;-><init>(LRe/F2;LRe/D2;LRe/D2;JZ)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v7, v0}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final u(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p0, "Activity"

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string v0, "\\."

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    array-length v0, p1

    .line 13
    if-lez v0, :cond_1

    .line 14
    .line 15
    array-length v0, p1

    .line 16
    add-int/lit8 v0, v0, -0x1

    .line 17
    .line 18
    aget-object p1, p1, v0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const-string p1, ""

    .line 22
    .line 23
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 28
    .line 29
    iget-object v1, p0, LRe/R0;->g:LRe/j;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const/16 v1, 0x1f4

    .line 35
    .line 36
    if-le v0, v1, :cond_2

    .line 37
    .line 38
    iget-object p0, p0, LRe/R0;->g:LRe/j;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x0

    .line 44
    invoke-virtual {p1, p0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_2
    return-object p1
.end method

.method public final v(Lcom/google/android/gms/internal/measurement/A0;)LRe/D2;
    .locals 5

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/F2;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    iget v1, p1, Lcom/google/android/gms/internal/measurement/A0;->a:I

    .line 7
    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LRe/D2;

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/A0;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, LRe/F2;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, LRe/D2;

    .line 27
    .line 28
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, LRe/o4;->r0()J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-direct {v1, v4, v0, v2, v3}, LRe/D2;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, LRe/F2;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 41
    .line 42
    iget p1, p1, Lcom/google/android/gms/internal/measurement/A0;->a:I

    .line 43
    .line 44
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {v0, p1, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-object v0, v1

    .line 52
    :cond_0
    iget-object p1, p0, LRe/F2;->j:LRe/D2;

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    iget-object p0, p0, LRe/F2;->j:LRe/D2;

    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_1
    return-object v0
.end method

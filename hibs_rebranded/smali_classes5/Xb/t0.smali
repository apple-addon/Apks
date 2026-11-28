.class public LXb/t0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static j:I


# instance fields
.field public a:I

.field public b:I

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:LXb/q0;

.field public g:Z

.field public h:Z

.field public i:I


# direct methods
.method public constructor <init>(LXb/q0;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "?????"

    .line 5
    .line 6
    iput-object v0, p0, LXb/t0;->d:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, LXb/t0;->f:LXb/q0;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LXb/t0;->c:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    const-string p1, "??"

    .line 19
    .line 20
    invoke-virtual {p3, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    iput-object p3, p0, LXb/t0;->d:Ljava/lang/String;

    .line 27
    .line 28
    :cond_0
    iget-object p1, p0, LXb/t0;->d:Ljava/lang/String;

    .line 29
    .line 30
    iput-object p1, p0, LXb/t0;->e:Ljava/lang/String;

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    iput p1, p0, LXb/t0;->a:I

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LXb/t0;->c:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const-string p1, "??"

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, LXb/t0;->d:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    :cond_0
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method public b(LXb/y;LXb/y;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/t0;->f:LXb/q0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/q0;->l()LXb/s0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :try_start_0
    iput-boolean v1, p2, LXb/y;->q:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto/16 :goto_3

    .line 16
    .line 17
    :cond_0
    :goto_0
    invoke-virtual {p0, p1, p2}, LXb/t0;->c(LXb/y;LXb/y;)V

    .line 18
    .line 19
    .line 20
    if-eqz p1, :cond_7

    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    iget-boolean v1, p2, LXb/y;->q:Z

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_1
    iget-object v1, p0, LXb/t0;->d:Ljava/lang/String;

    .line 31
    .line 32
    const-string v2, "A:"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_4

    .line 39
    .line 40
    iget-byte v1, p1, LXb/y;->c:B

    .line 41
    .line 42
    const/16 v2, -0x5e

    .line 43
    .line 44
    if-eq v1, v2, :cond_4

    .line 45
    .line 46
    const/4 v2, 0x4

    .line 47
    if-eq v1, v2, :cond_4

    .line 48
    .line 49
    const/16 v2, 0x25

    .line 50
    .line 51
    if-eq v1, v2, :cond_2

    .line 52
    .line 53
    const/16 v2, 0x32

    .line 54
    .line 55
    if-eq v1, v2, :cond_2

    .line 56
    .line 57
    const/16 v2, 0x71

    .line 58
    .line 59
    if-eq v1, v2, :cond_4

    .line 60
    .line 61
    packed-switch v1, :pswitch_data_0

    .line 62
    .line 63
    .line 64
    new-instance p2, LXb/i0;

    .line 65
    .line 66
    new-instance v1, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    const-string v2, "Invalid operation for "

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    iget-object v2, p0, LXb/t0;->d:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v2, " service"

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-direct {p2, p1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p2

    .line 97
    :cond_2
    move-object v1, p1

    .line 98
    check-cast v1, LXb/Y;

    .line 99
    .line 100
    iget-byte v1, v1, LXb/Y;->Ta:B

    .line 101
    .line 102
    and-int/lit16 v1, v1, 0xff

    .line 103
    .line 104
    if-eqz v1, :cond_4

    .line 105
    .line 106
    const/16 v2, 0x10

    .line 107
    .line 108
    if-eq v1, v2, :cond_4

    .line 109
    .line 110
    const/16 v2, 0x23

    .line 111
    .line 112
    if-eq v1, v2, :cond_4

    .line 113
    .line 114
    const/16 v2, 0x26

    .line 115
    .line 116
    if-eq v1, v2, :cond_4

    .line 117
    .line 118
    const/16 v2, 0x68

    .line 119
    .line 120
    if-eq v1, v2, :cond_4

    .line 121
    .line 122
    const/16 v2, 0xd7

    .line 123
    .line 124
    if-eq v1, v2, :cond_4

    .line 125
    .line 126
    const/16 v2, 0x53

    .line 127
    .line 128
    if-eq v1, v2, :cond_4

    .line 129
    .line 130
    const/16 v2, 0x54

    .line 131
    .line 132
    if-ne v1, v2, :cond_3

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_3
    new-instance p1, LXb/i0;

    .line 136
    .line 137
    new-instance p2, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    const-string v1, "Invalid operation for "

    .line 143
    .line 144
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    iget-object v1, p0, LXb/t0;->d:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string v1, " service"

    .line 153
    .line 154
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    invoke-direct {p1, p2}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw p1

    .line 165
    :cond_4
    :goto_1
    :pswitch_0
    iget v1, p0, LXb/t0;->b:I

    .line 166
    .line 167
    iput v1, p1, LXb/y;->j:I

    .line 168
    .line 169
    iget-boolean v1, p0, LXb/t0;->g:Z

    .line 170
    .line 171
    if-eqz v1, :cond_5

    .line 172
    .line 173
    iget-object v1, p0, LXb/t0;->d:Ljava/lang/String;

    .line 174
    .line 175
    const-string v2, "IPC"

    .line 176
    .line 177
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-nez v1, :cond_5

    .line 182
    .line 183
    iget-object v1, p1, LXb/y;->w:Ljava/lang/String;

    .line 184
    .line 185
    if-eqz v1, :cond_5

    .line 186
    .line 187
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-lez v1, :cond_5

    .line 192
    .line 193
    const/16 v1, 0x1000

    .line 194
    .line 195
    iput v1, p1, LXb/y;->i:I

    .line 196
    .line 197
    new-instance v1, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 200
    .line 201
    .line 202
    const/16 v2, 0x5c

    .line 203
    .line 204
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    iget-object v3, p0, LXb/t0;->f:LXb/q0;

    .line 208
    .line 209
    invoke-virtual {v3}, LXb/q0;->l()LXb/s0;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    iget-object v3, v3, LXb/s0;->H:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    iget-object v2, p0, LXb/t0;->c:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    iget-object v2, p1, LXb/y;->w:Ljava/lang/String;

    .line 227
    .line 228
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    iput-object v1, p1, LXb/y;->w:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 236
    .line 237
    :cond_5
    :try_start_1
    iget-object v1, p0, LXb/t0;->f:LXb/q0;

    .line 238
    .line 239
    invoke-virtual {v1, p1, p2}, LXb/q0;->j(LXb/y;LXb/y;)V
    :try_end_1
    .catch LXb/i0; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 240
    .line 241
    .line 242
    :try_start_2
    monitor-exit v0

    .line 243
    return-void

    .line 244
    :catch_0
    move-exception p1

    .line 245
    invoke-virtual {p1}, LXb/i0;->c()I

    .line 246
    .line 247
    .line 248
    move-result p2

    .line 249
    const v1, -0x3fffff37    # -2.000048f

    .line 250
    .line 251
    .line 252
    if-ne p2, v1, :cond_6

    .line 253
    .line 254
    const/4 p2, 0x1

    .line 255
    invoke-virtual {p0, p2}, LXb/t0;->d(Z)V

    .line 256
    .line 257
    .line 258
    :cond_6
    throw p1

    .line 259
    :cond_7
    :goto_2
    monitor-exit v0

    .line 260
    return-void

    .line 261
    :goto_3
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 262
    throw p1

    .line 263
    :pswitch_data_0
    .packed-switch 0x2d
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public c(LXb/y;LXb/y;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/t0;->f:LXb/q0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/q0;->l()LXb/s0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    :goto_0
    :try_start_0
    iget v1, p0, LXb/t0;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eq v1, v2, :cond_1

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :try_start_1
    iget-object v1, p0, LXb/t0;->f:LXb/q0;

    .line 20
    .line 21
    iget-object v1, v1, LXb/q0;->h:LXb/s0;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto/16 :goto_4

    .line 29
    .line 30
    :catch_0
    move-exception p1

    .line 31
    :try_start_2
    new-instance p2, LXb/i0;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-direct {p2, v1, p1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    throw p2

    .line 41
    :cond_1
    :goto_1
    monitor-exit v0

    .line 42
    return-void

    .line 43
    :cond_2
    const/4 v1, 0x1

    .line 44
    iput v1, p0, LXb/t0;->a:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    .line 46
    :try_start_3
    iget-object v3, p0, LXb/t0;->f:LXb/q0;

    .line 47
    .line 48
    iget-object v3, v3, LXb/q0;->h:LXb/s0;

    .line 49
    .line 50
    invoke-virtual {v3}, LXb/s0;->o()V

    .line 51
    .line 52
    .line 53
    new-instance v3, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v4, "\\\\"

    .line 59
    .line 60
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget-object v4, p0, LXb/t0;->f:LXb/q0;

    .line 64
    .line 65
    iget-object v4, v4, LXb/q0;->h:LXb/s0;

    .line 66
    .line 67
    iget-object v4, v4, LXb/s0;->H:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const/16 v4, 0x5c

    .line 73
    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    iget-object v4, p0, LXb/t0;->c:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget-object v4, p0, LXb/t0;->e:Ljava/lang/String;

    .line 87
    .line 88
    iput-object v4, p0, LXb/t0;->d:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v4, p0, LXb/t0;->f:LXb/q0;

    .line 91
    .line 92
    iget-object v4, v4, LXb/q0;->h:LXb/s0;

    .line 93
    .line 94
    sget-object v4, LXb/s0;->L:LYb/f;

    .line 95
    .line 96
    sget v4, LYb/f;->b:I

    .line 97
    .line 98
    const/4 v5, 0x4

    .line 99
    if-lt v4, v5, :cond_3

    .line 100
    .line 101
    sget-object v4, LXb/s0;->L:LYb/f;

    .line 102
    .line 103
    new-instance v5, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v6, "treeConnect: unc="

    .line 109
    .line 110
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v6, ",service="

    .line 117
    .line 118
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget-object v6, p0, LXb/t0;->d:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :catch_1
    move-exception p1

    .line 135
    goto :goto_3

    .line 136
    :cond_3
    :goto_2
    new-instance v4, LXb/b0;

    .line 137
    .line 138
    invoke-direct {v4, p2}, LXb/b0;-><init>(LXb/y;)V

    .line 139
    .line 140
    .line 141
    new-instance p2, LXb/a0;

    .line 142
    .line 143
    iget-object v5, p0, LXb/t0;->f:LXb/q0;

    .line 144
    .line 145
    iget-object v6, p0, LXb/t0;->d:Ljava/lang/String;

    .line 146
    .line 147
    invoke-direct {p2, v5, v3, v6, p1}, LXb/a0;-><init>(LXb/q0;Ljava/lang/String;Ljava/lang/String;LXb/y;)V

    .line 148
    .line 149
    .line 150
    iget-object p1, p0, LXb/t0;->f:LXb/q0;

    .line 151
    .line 152
    invoke-virtual {p1, p2, v4}, LXb/q0;->j(LXb/y;LXb/y;)V

    .line 153
    .line 154
    .line 155
    iget p1, v4, LXb/y;->j:I

    .line 156
    .line 157
    iput p1, p0, LXb/t0;->b:I

    .line 158
    .line 159
    iget-object p1, v4, LXb/b0;->C2:Ljava/lang/String;

    .line 160
    .line 161
    iput-object p1, p0, LXb/t0;->d:Ljava/lang/String;

    .line 162
    .line 163
    iget-boolean p1, v4, LXb/b0;->y2:Z

    .line 164
    .line 165
    iput-boolean p1, p0, LXb/t0;->g:Z

    .line 166
    .line 167
    sget p1, LXb/t0;->j:I

    .line 168
    .line 169
    add-int/lit8 p2, p1, 0x1

    .line 170
    .line 171
    sput p2, LXb/t0;->j:I

    .line 172
    .line 173
    iput p1, p0, LXb/t0;->i:I

    .line 174
    .line 175
    iput v2, p0, LXb/t0;->a:I
    :try_end_3
    .catch LXb/i0; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 176
    .line 177
    :try_start_4
    monitor-exit v0

    .line 178
    return-void

    .line 179
    :goto_3
    invoke-virtual {p0, v1}, LXb/t0;->d(Z)V

    .line 180
    .line 181
    .line 182
    const/4 p2, 0x0

    .line 183
    iput p2, p0, LXb/t0;->a:I

    .line 184
    .line 185
    throw p1

    .line 186
    :goto_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 187
    throw p1
.end method

.method public d(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, LXb/t0;->f:LXb/q0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/q0;->l()LXb/s0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget v1, p0, LXb/t0;->a:I

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    const/4 v1, 0x3

    .line 18
    iput v1, p0, LXb/t0;->a:I

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    iget p1, p0, LXb/t0;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    :try_start_1
    new-instance p1, LXb/c0;

    .line 27
    .line 28
    invoke-direct {p1}, LXb/c0;-><init>()V

    .line 29
    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-virtual {p0, p1, v1}, LXb/t0;->b(LXb/y;LXb/y;)V
    :try_end_1
    .catch LXb/i0; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    :try_start_2
    iget-object v1, p0, LXb/t0;->f:LXb/q0;

    .line 38
    .line 39
    iget-object v1, v1, LXb/q0;->h:LXb/s0;

    .line 40
    .line 41
    sget-object v1, LXb/s0;->L:LYb/f;

    .line 42
    .line 43
    sget v1, LYb/f;->b:I

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    if-le v1, v2, :cond_1

    .line 47
    .line 48
    sget-object v1, LXb/s0;->L:LYb/f;

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 54
    iput-boolean p1, p0, LXb/t0;->g:Z

    .line 55
    .line 56
    iput-boolean p1, p0, LXb/t0;->h:Z

    .line 57
    .line 58
    iput p1, p0, LXb/t0;->a:I

    .line 59
    .line 60
    iget-object p1, p0, LXb/t0;->f:LXb/q0;

    .line 61
    .line 62
    iget-object p1, p1, LXb/q0;->h:LXb/s0;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 65
    .line 66
    .line 67
    monitor-exit v0

    .line 68
    return-void

    .line 69
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 70
    throw p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LXb/t0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LXb/t0;

    .line 6
    .line 7
    iget-object v0, p1, LXb/t0;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object p1, p1, LXb/t0;->d:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, LXb/t0;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SmbTree[share="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LXb/t0;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ",service="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, LXb/t0;->d:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ",tid="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget v1, p0, LXb/t0;->b:I

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ",inDfs="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-boolean v1, p0, LXb/t0;->g:Z

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ",inDomainDfs="

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-boolean v1, p0, LXb/t0;->h:Z

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, ",connectionState="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget v1, p0, LXb/t0;->a:I

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, "]"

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
    move-result-object v0

    .line 75
    return-object v0
.end method

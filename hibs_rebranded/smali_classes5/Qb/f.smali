.class public abstract LQb/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQb/c;


# static fields
.field public static o:I = 0x1


# instance fields
.field public j:LQb/b;

.field public k:I

.field public l:I

.field public m:I

.field public n:LQb/i;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x10b8

    .line 5
    .line 6
    iput v0, p0, LQb/f;->k:I

    .line 7
    .line 8
    iput v0, p0, LQb/f;->l:I

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, LQb/f;->m:I

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, LQb/f;->n:LQb/i;

    .line 15
    .line 16
    return-void
.end method

.method public static e(Ljava/lang/String;LXb/v;)LQb/f;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;,
            Ljava/net/MalformedURLException;,
            LQb/e;
        }
    .end annotation

    .line 1
    const-string v0, "ncacn_np:"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, LQb/h;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, LQb/h;-><init>(Ljava/lang/String;LXb/v;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance p1, LQb/e;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "DCERPC transport not supported: "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-direct {p1, p0}, LQb/e;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1
.end method

.method public static h(Ljava/lang/String;)LQb/b;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LQb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    move-object v5, v1

    .line 8
    move-object v6, v5

    .line 9
    move-object v7, v6

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    :cond_0
    aget-char v8, v0, v2

    .line 13
    .line 14
    const/4 v9, 0x1

    .line 15
    if-eqz v3, :cond_8

    .line 16
    .line 17
    const/4 v10, 0x5

    .line 18
    const/4 v11, 0x2

    .line 19
    if-eq v3, v9, :cond_5

    .line 20
    .line 21
    if-eq v3, v11, :cond_7

    .line 22
    .line 23
    if-eq v3, v10, :cond_1

    .line 24
    .line 25
    array-length v2, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v10, 0x3d

    .line 28
    .line 29
    if-ne v8, v10, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    :goto_0
    add-int/lit8 v4, v2, 0x1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const/16 v10, 0x2c

    .line 43
    .line 44
    if-eq v8, v10, :cond_3

    .line 45
    .line 46
    const/16 v10, 0x5d

    .line 47
    .line 48
    if-ne v8, v10, :cond_9

    .line 49
    .line 50
    :cond_3
    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    if-nez v7, :cond_4

    .line 59
    .line 60
    const-string v7, "endpoint"

    .line 61
    .line 62
    :cond_4
    invoke-virtual {v6, v7, v8}, LQb/b;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v7, v1

    .line 66
    goto :goto_1

    .line 67
    :cond_5
    const/16 v12, 0x5c

    .line 68
    .line 69
    if-ne v8, v12, :cond_6

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_6
    const/4 v3, 0x2

    .line 73
    :cond_7
    const/16 v11, 0x5b

    .line 74
    .line 75
    if-ne v8, v11, :cond_9

    .line 76
    .line 77
    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 86
    .line 87
    .line 88
    new-instance v6, LQb/b;

    .line 89
    .line 90
    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-direct {v6, v5, v3}, LQb/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    add-int/lit8 v3, v2, 0x1

    .line 98
    .line 99
    move v4, v3

    .line 100
    const/4 v3, 0x5

    .line 101
    goto :goto_1

    .line 102
    :cond_8
    const/16 v10, 0x3a

    .line 103
    .line 104
    if-ne v8, v10, :cond_9

    .line 105
    .line 106
    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    add-int/lit8 v3, v2, 0x1

    .line 111
    .line 112
    move v4, v3

    .line 113
    const/4 v3, 0x1

    .line 114
    :cond_9
    :goto_1
    add-int/2addr v2, v9

    .line 115
    array-length v8, v0

    .line 116
    if-lt v2, v8, :cond_0

    .line 117
    .line 118
    if-eqz v6, :cond_a

    .line 119
    .line 120
    iget-object v0, v6, LQb/b;->c:Ljava/lang/String;

    .line 121
    .line 122
    if-eqz v0, :cond_a

    .line 123
    .line 124
    return-object v6

    .line 125
    :cond_a
    new-instance v0, LQb/e;

    .line 126
    .line 127
    new-instance v1, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v2, "Invalid binding URL: "

    .line 133
    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-direct {v0, p0}, LQb/e;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw v0
.end method


# virtual methods
.method public a()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LQb/e;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput v0, p0, LQb/f;->m:I

    .line 4
    .line 5
    new-instance v0, LQb/a;

    .line 6
    .line 7
    iget-object v1, p0, LQb/f;->j:LQb/b;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, LQb/a;-><init>(LQb/b;LQb/f;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LQb/f;->i(LQb/g;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    :try_start_1
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    const/4 v1, 0x0

    .line 21
    iput v1, p0, LQb/f;->m:I

    .line 22
    .line 23
    throw v0

    .line 24
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw v0
.end method

.method public abstract b()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract c([BZ)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract d([BIIZ)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public f()Ljava/security/Principal;
    .locals 1

    .line 1
    instance-of v0, p0, LQb/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LQb/h;

    .line 7
    .line 8
    iget-object v0, v0, LQb/h;->p:LXb/o0;

    .line 9
    .line 10
    invoke-virtual {v0}, LXb/j0;->G()Ljava/security/Principal;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p0, LQb/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, LQb/h;

    .line 7
    .line 8
    iget-object v0, v0, LQb/h;->p:LXb/o0;

    .line 9
    .line 10
    invoke-virtual {v0}, LXb/j0;->J()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method

.method public i(LQb/g;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LQb/e;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LQb/f;->m:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LQb/f;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-static {}, LXb/d;->a()[B

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
    new-instance v1, LSb/a;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, v0, v2}, LSb/a;-><init>([BI)V

    .line 16
    .line 17
    .line 18
    const/4 v3, 0x3

    .line 19
    iput v3, p1, LQb/g;->k:I

    .line 20
    .line 21
    sget v4, LQb/f;->o:I

    .line 22
    .line 23
    add-int/lit8 v5, v4, 0x1

    .line 24
    .line 25
    sput v5, LQb/f;->o:I

    .line 26
    .line 27
    iput v4, p1, LQb/g;->m:I

    .line 28
    .line 29
    invoke-virtual {p1, v1}, LQb/g;->b(LSb/a;)V

    .line 30
    .line 31
    .line 32
    iget-object v4, p0, LQb/f;->n:LQb/i;

    .line 33
    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1, v2}, LSb/a;->x(I)V

    .line 37
    .line 38
    .line 39
    iget-object v4, p0, LQb/f;->n:LQb/i;

    .line 40
    .line 41
    invoke-interface {v4, v1}, LQb/i;->a(LSb/a;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :cond_1
    :goto_0
    invoke-virtual {v1}, LSb/a;->t()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    const/16 v5, 0x18

    .line 53
    .line 54
    sub-int/2addr v4, v5

    .line 55
    const/4 v6, 0x1

    .line 56
    const/4 v7, 0x0

    .line 57
    :goto_1
    const/4 v8, 0x2

    .line 58
    if-ge v7, v4, :cond_5

    .line 59
    .line 60
    sub-int v9, v4, v7

    .line 61
    .line 62
    add-int/lit8 v10, v9, 0x18

    .line 63
    .line 64
    iget v11, p0, LQb/f;->k:I

    .line 65
    .line 66
    if-le v10, v11, :cond_2

    .line 67
    .line 68
    iget v8, p1, LQb/g;->k:I

    .line 69
    .line 70
    and-int/lit8 v8, v8, -0x3

    .line 71
    .line 72
    iput v8, p1, LQb/g;->k:I

    .line 73
    .line 74
    add-int/lit8 v9, v11, -0x18

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    iget v6, p1, LQb/g;->k:I

    .line 78
    .line 79
    or-int/2addr v6, v8

    .line 80
    iput v6, p1, LQb/g;->k:I

    .line 81
    .line 82
    iput v9, p1, LQb/g;->n:I

    .line 83
    .line 84
    const/4 v6, 0x0

    .line 85
    :goto_2
    add-int/lit8 v8, v9, 0x18

    .line 86
    .line 87
    iput v8, p1, LQb/g;->l:I

    .line 88
    .line 89
    if-lez v7, :cond_3

    .line 90
    .line 91
    iget v8, p1, LQb/g;->k:I

    .line 92
    .line 93
    and-int/lit8 v8, v8, -0x2

    .line 94
    .line 95
    iput v8, p1, LQb/g;->k:I

    .line 96
    .line 97
    :cond_3
    iget v8, p1, LQb/g;->k:I

    .line 98
    .line 99
    and-int/2addr v8, v3

    .line 100
    if-eq v8, v3, :cond_4

    .line 101
    .line 102
    iput v7, v1, LSb/a;->d:I

    .line 103
    .line 104
    invoke-virtual {v1}, LSb/a;->w()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v1}, LQb/g;->e(LSb/a;)V

    .line 108
    .line 109
    .line 110
    iget v8, p1, LQb/g;->n:I

    .line 111
    .line 112
    invoke-virtual {v1, v8}, LSb/a;->k(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v2}, LSb/a;->m(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1}, LQb/g;->g()I

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    invoke-virtual {v1, v8}, LSb/a;->m(I)V

    .line 123
    .line 124
    .line 125
    :cond_4
    iget v8, p1, LQb/g;->l:I

    .line 126
    .line 127
    invoke-virtual {p0, v0, v7, v8, v6}, LQb/f;->d([BIIZ)V

    .line 128
    .line 129
    .line 130
    add-int/2addr v7, v9

    .line 131
    goto :goto_1

    .line 132
    :cond_5
    invoke-virtual {p0, v0, v6}, LQb/f;->c([BZ)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1}, LSb/a;->w()V

    .line 136
    .line 137
    .line 138
    const/16 v3, 0x8

    .line 139
    .line 140
    invoke-virtual {v1, v3}, LSb/a;->x(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1}, LSb/a;->f()I

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    invoke-virtual {v1, v4}, LSb/a;->y(I)V

    .line 148
    .line 149
    .line 150
    iget-object v4, p0, LQb/f;->n:LQb/i;

    .line 151
    .line 152
    if-eqz v4, :cond_6

    .line 153
    .line 154
    invoke-interface {v4, v1}, LQb/i;->b(LSb/a;)V

    .line 155
    .line 156
    .line 157
    :cond_6
    invoke-virtual {v1, v2}, LSb/a;->x(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v1}, LQb/g;->c(LSb/a;)V

    .line 161
    .line 162
    .line 163
    iget v1, p1, LQb/g;->j:I

    .line 164
    .line 165
    if-ne v1, v8, :cond_7

    .line 166
    .line 167
    invoke-virtual {p1, v8}, LQb/g;->i(I)Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-nez v1, :cond_7

    .line 172
    .line 173
    iget v1, p1, LQb/g;->l:I

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_7
    const/16 v1, 0x18

    .line 177
    .line 178
    :goto_3
    const/4 v4, 0x0

    .line 179
    move-object v7, v4

    .line 180
    :goto_4
    invoke-virtual {p1, v8}, LQb/g;->i(I)Z

    .line 181
    .line 182
    .line 183
    move-result v9

    .line 184
    if-nez v9, :cond_b

    .line 185
    .line 186
    if-nez v4, :cond_8

    .line 187
    .line 188
    iget v4, p0, LQb/f;->l:I

    .line 189
    .line 190
    new-array v4, v4, [B

    .line 191
    .line 192
    new-instance v7, LSb/a;

    .line 193
    .line 194
    invoke-direct {v7, v4, v2}, LSb/a;-><init>([BI)V

    .line 195
    .line 196
    .line 197
    :cond_8
    invoke-virtual {p0, v4, v6}, LQb/f;->c([BZ)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v7}, LSb/a;->w()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v7, v3}, LSb/a;->x(I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v7}, LSb/a;->f()I

    .line 207
    .line 208
    .line 209
    move-result v9

    .line 210
    invoke-virtual {v7, v9}, LSb/a;->y(I)V

    .line 211
    .line 212
    .line 213
    iget-object v9, p0, LQb/f;->n:LQb/i;

    .line 214
    .line 215
    if-eqz v9, :cond_9

    .line 216
    .line 217
    invoke-interface {v9, v7}, LQb/i;->b(LSb/a;)V

    .line 218
    .line 219
    .line 220
    :cond_9
    invoke-virtual {v7}, LSb/a;->w()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p1, v7}, LQb/g;->c(LSb/a;)V

    .line 224
    .line 225
    .line 226
    iget v9, p1, LQb/g;->l:I

    .line 227
    .line 228
    sub-int/2addr v9, v5

    .line 229
    add-int v10, v1, v9

    .line 230
    .line 231
    array-length v11, v0

    .line 232
    if-le v10, v11, :cond_a

    .line 233
    .line 234
    new-array v11, v10, [B

    .line 235
    .line 236
    invoke-static {v0, v2, v11, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 237
    .line 238
    .line 239
    move-object v0, v11

    .line 240
    :cond_a
    invoke-static {v4, v5, v0, v1, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 241
    .line 242
    .line 243
    move v1, v10

    .line 244
    goto :goto_4

    .line 245
    :cond_b
    new-instance v1, LSb/a;

    .line 246
    .line 247
    invoke-direct {v1, v0, v2}, LSb/a;-><init>([BI)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p1, v1}, LQb/g;->a(LSb/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 251
    .line 252
    .line 253
    invoke-static {v0}, LXb/d;->c([B)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1}, LQb/g;->h()LQb/e;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    if-nez p1, :cond_c

    .line 261
    .line 262
    return-void

    .line 263
    :cond_c
    throw p1

    .line 264
    :goto_5
    invoke-static {v0}, LXb/d;->c([B)V

    .line 265
    .line 266
    .line 267
    throw p1
.end method

.method public j(LQb/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQb/f;->n:LQb/i;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LQb/f;->j:LQb/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LQb/b;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

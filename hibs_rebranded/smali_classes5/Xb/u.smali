.class public LXb/u;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LXb/v;

.field public b:I

.field public c:Ljava/lang/String;

.field public d:Z

.field public e:[B

.field public f:[B

.field public g:Ljava/lang/String;

.field public h:I

.field public i:LYb/f;


# direct methods
.method public constructor <init>(LXb/v;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LXb/u;->d:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, LXb/u;->e:[B

    .line 9
    .line 10
    iput-object v0, p0, LXb/u;->f:[B

    .line 11
    .line 12
    iput-object v0, p0, LXb/u;->g:Ljava/lang/String;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput v0, p0, LXb/u;->h:I

    .line 16
    .line 17
    iput-object p1, p0, LXb/u;->a:LXb/v;

    .line 18
    .line 19
    iget p1, p0, LXb/u;->b:I

    .line 20
    .line 21
    const v0, 0x20080004

    .line 22
    .line 23
    .line 24
    or-int/2addr v0, p1

    .line 25
    iput v0, p0, LXb/u;->b:I

    .line 26
    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    const p2, 0x60088014

    .line 30
    .line 31
    .line 32
    or-int/2addr p1, p2

    .line 33
    iput p1, p0, LXb/u;->b:I

    .line 34
    .line 35
    :cond_0
    invoke-static {}, LWb/c;->o()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, LXb/u;->c:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, LXb/u;->i:LYb/f;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/u;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b([BI)Ljava/lang/String;
    .locals 5

    .line 1
    const/16 v0, 0x3a

    .line 2
    .line 3
    :goto_0
    invoke-static {p1, v0}, LYb/c;->h([BI)S

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v2, v0, 0x2

    .line 8
    .line 9
    invoke-static {p1, v2}, LYb/c;->h([BI)S

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    add-int/lit8 v0, v0, 0x4

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    add-int v3, v0, v2

    .line 18
    .line 19
    array-length v4, p1

    .line 20
    if-le v3, v4, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    if-ne v1, p2, :cond_1

    .line 24
    .line 25
    :try_start_0
    new-instance p2, Ljava/lang/String;

    .line 26
    .line 27
    const-string v1, "UTF-16LE"

    .line 28
    .line 29
    invoke-direct {p2, p1, v0, v2, v1}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    return-object p2

    .line 33
    :cond_1
    move v0, v3

    .line 34
    goto :goto_0

    .line 35
    :catch_0
    :cond_2
    :goto_1
    const/4 p1, 0x0

    .line 36
    return-object p1
.end method

.method public c()[B
    .locals 1

    .line 1
    iget-object v0, p0, LXb/u;->e:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public d()[B
    .locals 1

    .line 1
    iget-object v0, p0, LXb/u;->f:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public e([BII)[B
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget p2, p0, LXb/u;->h:I

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    const/4 v0, 0x6

    .line 5
    const/4 v1, 0x4

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq p2, v2, :cond_4

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    if-ne p2, v3, :cond_3

    .line 11
    .line 12
    :try_start_0
    new-instance v5, LWb/d;

    .line 13
    .line 14
    invoke-direct {v5, p1}, LWb/d;-><init>([B)V

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, LXb/u;->i:LYb/f;

    .line 18
    .line 19
    sget v3, LYb/f;->b:I

    .line 20
    .line 21
    if-lt v3, v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2, v5}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, LXb/u;->i:LYb/f;

    .line 27
    .line 28
    sget v3, LYb/f;->b:I

    .line 29
    .line 30
    if-lt v3, v0, :cond_0

    .line 31
    .line 32
    array-length v3, p1

    .line 33
    invoke-static {p2, p1, p3, v3}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    :goto_0
    invoke-virtual {v5}, LWb/d;->m()[B

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, LXb/u;->e:[B

    .line 44
    .line 45
    iget p1, p0, LXb/u;->b:I

    .line 46
    .line 47
    invoke-virtual {v5}, LWb/b;->b()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    and-int/2addr p1, p2

    .line 52
    iput p1, p0, LXb/u;->b:I

    .line 53
    .line 54
    new-instance p1, LWb/e;

    .line 55
    .line 56
    iget-object p2, p0, LXb/u;->a:LXb/v;

    .line 57
    .line 58
    invoke-virtual {p2}, LXb/v;->j()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    iget-object p2, p0, LXb/u;->a:LXb/v;

    .line 63
    .line 64
    invoke-virtual {p2}, LXb/v;->d()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    iget-object p2, p0, LXb/u;->a:LXb/v;

    .line 69
    .line 70
    invoke-virtual {p2}, LXb/v;->p()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    iget-object v9, p0, LXb/u;->c:Ljava/lang/String;

    .line 75
    .line 76
    iget v10, p0, LXb/u;->b:I

    .line 77
    .line 78
    move-object v4, p1

    .line 79
    invoke-direct/range {v4 .. v10}, LWb/e;-><init>(LWb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, LWb/e;->i()[B

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    iget-object v3, p0, LXb/u;->i:LYb/f;

    .line 87
    .line 88
    sget v4, LYb/f;->b:I

    .line 89
    .line 90
    if-lt v4, v1, :cond_1

    .line 91
    .line 92
    invoke-virtual {v3, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, LXb/u;->i:LYb/f;

    .line 96
    .line 97
    sget v3, LYb/f;->b:I

    .line 98
    .line 99
    if-lt v3, v0, :cond_1

    .line 100
    .line 101
    array-length v0, p2

    .line 102
    invoke-static {v1, p2, p3, v0}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 103
    .line 104
    .line 105
    :cond_1
    iget p3, p0, LXb/u;->b:I

    .line 106
    .line 107
    and-int/lit8 p3, p3, 0x10

    .line 108
    .line 109
    if-eqz p3, :cond_2

    .line 110
    .line 111
    invoke-virtual {p1}, LWb/e;->w()[B

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iput-object p1, p0, LXb/u;->f:[B

    .line 116
    .line 117
    :cond_2
    iput-boolean v2, p0, LXb/u;->d:Z

    .line 118
    .line 119
    iget p1, p0, LXb/u;->h:I

    .line 120
    .line 121
    add-int/2addr p1, v2

    .line 122
    iput p1, p0, LXb/u;->h:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :goto_1
    new-instance p2, LXb/i0;

    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    invoke-direct {p2, p3, p1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    throw p2

    .line 135
    :cond_3
    new-instance p1, LXb/i0;

    .line 136
    .line 137
    const-string p2, "Invalid state"

    .line 138
    .line 139
    invoke-direct {p1, p2}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw p1

    .line 143
    :cond_4
    new-instance p1, LWb/c;

    .line 144
    .line 145
    iget p2, p0, LXb/u;->b:I

    .line 146
    .line 147
    iget-object v3, p0, LXb/u;->a:LXb/v;

    .line 148
    .line 149
    invoke-virtual {v3}, LXb/v;->d()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    iget-object v4, p0, LXb/u;->c:Ljava/lang/String;

    .line 154
    .line 155
    invoke-direct {p1, p2, v3, v4}, LWb/c;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, LWb/c;->i()[B

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    iget-object v3, p0, LXb/u;->i:LYb/f;

    .line 163
    .line 164
    sget v4, LYb/f;->b:I

    .line 165
    .line 166
    if-lt v4, v1, :cond_5

    .line 167
    .line 168
    invoke-virtual {v3, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, LXb/u;->i:LYb/f;

    .line 172
    .line 173
    sget v1, LYb/f;->b:I

    .line 174
    .line 175
    if-lt v1, v0, :cond_5

    .line 176
    .line 177
    array-length v0, p2

    .line 178
    invoke-static {p1, p2, p3, v0}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 179
    .line 180
    .line 181
    :cond_5
    iget p1, p0, LXb/u;->h:I

    .line 182
    .line 183
    add-int/2addr p1, v2

    .line 184
    iput p1, p0, LXb/u;->h:I

    .line 185
    .line 186
    :goto_2
    return-object p2
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LXb/u;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "NtlmContext[auth="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LXb/u;->a:LXb/v;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ",ntlmsspFlags=0x"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, LXb/u;->b:I

    .line 22
    .line 23
    const/16 v2, 0x8

    .line 24
    .line 25
    invoke-static {v1, v2}, LYb/e;->d(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, ",workstation="

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, LXb/u;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, ",isEstablished="

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    iget-boolean v1, p0, LXb/u;->d:Z

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, ",state="

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget v1, p0, LXb/u;->h:I

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v1, ",serverChallenge="

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iget-object v1, p0, LXb/u;->e:[B

    .line 72
    .line 73
    const/4 v2, 0x0

    .line 74
    const-string v3, "null"

    .line 75
    .line 76
    if-nez v1, :cond_0

    .line 77
    .line 78
    new-instance v1, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    goto :goto_0

    .line 94
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, LXb/u;->e:[B

    .line 103
    .line 104
    array-length v4, v0

    .line 105
    mul-int/lit8 v4, v4, 0x2

    .line 106
    .line 107
    invoke-static {v0, v2, v4}, LYb/e;->f([BII)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v0, ",signingKey="

    .line 127
    .line 128
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iget-object v1, p0, LXb/u;->f:[B

    .line 136
    .line 137
    if-nez v1, :cond_1

    .line 138
    .line 139
    new-instance v1, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    goto :goto_1

    .line 155
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 156
    .line 157
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, LXb/u;->f:[B

    .line 164
    .line 165
    array-length v3, v0

    .line 166
    mul-int/lit8 v3, v3, 0x2

    .line 167
    .line 168
    invoke-static {v0, v2, v3}, LYb/e;->f([BII)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    const-string v0, "]"

    .line 188
    .line 189
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    return-object v0
.end method

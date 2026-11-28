.class public LXb/m0;
.super Ljava/io/OutputStream;
.source "SourceFile"


# instance fields
.field public a:LXb/j0;

.field public b:Z

.field public c:Z

.field public d:I

.field public e:I

.field public f:I

.field public g:J

.field public h:[B

.field public i:LXb/e0;

.field public j:LXb/f0;

.field public k:LXb/d0;

.field public l:LXb/g0;


# direct methods
.method public constructor <init>(LXb/j0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LXb/m0;-><init>(LXb/j0;Z)V

    return-void
.end method

.method public constructor <init>(LXb/j0;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 3
    if-eqz p2, :cond_0

    const/16 v0, 0x16

    goto :goto_0

    :cond_0
    const/16 v0, 0x52

    .line 4
    :goto_0
    invoke-direct {p0, p1, p2, v0}, LXb/m0;-><init>(LXb/j0;ZI)V

    return-void
.end method

.method public constructor <init>(LXb/j0;ZI)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    const/4 v0, 0x1

    .line 10
    new-array v0, v0, [B

    iput-object v0, p0, LXb/m0;->h:[B

    .line 11
    iput-object p1, p0, LXb/m0;->a:LXb/j0;

    .line 12
    iput-boolean p2, p0, LXb/m0;->b:Z

    .line 13
    iput p3, p0, LXb/m0;->d:I

    ushr-int/lit8 v0, p3, 0x10

    const v1, 0xffff

    and-int/2addr v0, v1

    .line 14
    iput v0, p0, LXb/m0;->e:I

    if-eqz p2, :cond_0

    .line 15
    :try_start_0
    invoke-virtual {p1}, LXb/j0;->Y()J

    move-result-wide v0

    iput-wide v0, p0, LXb/m0;->g:J
    :try_end_0
    .catch LXb/A; {:try_start_0 .. :try_end_0} :catch_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_1

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    const-wide/16 v0, 0x0

    .line 16
    iput-wide v0, p0, LXb/m0;->g:J

    goto :goto_1

    .line 17
    :goto_0
    throw p1

    .line 18
    :cond_0
    :goto_1
    instance-of p2, p1, LXb/o0;

    if-eqz p2, :cond_1

    iget-object p2, p1, LXb/j0;->o:Ljava/lang/String;

    const-string v0, "\\pipe\\"

    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_1

    .line 19
    iget-object p2, p1, LXb/j0;->o:Ljava/lang/String;

    const/4 v0, 0x5

    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, LXb/j0;->o:Ljava/lang/String;

    .line 20
    new-instance p2, LXb/M0;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "\\pipe"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, LXb/j0;->o:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, LXb/M0;-><init>(Ljava/lang/String;)V

    new-instance v0, LXb/N0;

    invoke-direct {v0}, LXb/N0;-><init>()V

    invoke-virtual {p1, p2, v0}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 21
    :cond_1
    iget p2, p0, LXb/m0;->e:I

    or-int/lit8 p2, p2, 0x2

    const/16 v0, 0x80

    const/4 v1, 0x0

    invoke-virtual {p1, p3, p2, v0, v1}, LXb/j0;->j0(IIII)V

    .line 22
    iget p2, p0, LXb/m0;->d:I

    and-int/lit8 p2, p2, -0x51

    iput p2, p0, LXb/m0;->d:I

    .line 23
    iget-object p1, p1, LXb/j0;->n:LXb/t0;

    iget-object p1, p1, LXb/t0;->f:LXb/q0;

    iget-object p1, p1, LXb/q0;->h:LXb/s0;

    iget p2, p1, LXb/s0;->y:I

    add-int/lit8 p2, p2, -0x46

    iput p2, p0, LXb/m0;->f:I

    const/16 p2, 0x10

    .line 24
    invoke-virtual {p1, p2}, LXb/s0;->w(I)Z

    move-result p1

    iput-boolean p1, p0, LXb/m0;->c:Z

    if-eqz p1, :cond_2

    .line 25
    new-instance p1, LXb/e0;

    invoke-direct {p1}, LXb/e0;-><init>()V

    iput-object p1, p0, LXb/m0;->i:LXb/e0;

    .line 26
    new-instance p1, LXb/f0;

    invoke-direct {p1}, LXb/f0;-><init>()V

    iput-object p1, p0, LXb/m0;->j:LXb/f0;

    goto :goto_2

    .line 27
    :cond_2
    new-instance p1, LXb/d0;

    invoke-direct {p1}, LXb/d0;-><init>()V

    iput-object p1, p0, LXb/m0;->k:LXb/d0;

    .line 28
    new-instance p1, LXb/g0;

    invoke-direct {p1}, LXb/g0;-><init>()V

    iput-object p1, p0, LXb/m0;->l:LXb/g0;

    :goto_2
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, p1, v0}, LXb/m0;-><init>(Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 8
    new-instance v0, LXb/j0;

    const-string v1, ""

    const/4 v2, 0x0

    invoke-direct {v0, p1, v1, v2, p2}, LXb/j0;-><init>(Ljava/lang/String;Ljava/lang/String;LXb/v;I)V

    const/4 p1, 0x0

    invoke-direct {p0, v0, p1}, LXb/m0;-><init>(LXb/j0;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 7
    new-instance v0, LXb/j0;

    invoke-direct {v0, p1}, LXb/j0;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0, p2}, LXb/m0;-><init>(LXb/j0;Z)V

    return-void
.end method


# virtual methods
.method public c()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/m0;->a:LXb/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/j0;->V()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LXb/m0;->a:LXb/j0;

    .line 10
    .line 11
    iget v1, p0, LXb/m0;->d:I

    .line 12
    .line 13
    iget v2, p0, LXb/m0;->e:I

    .line 14
    .line 15
    or-int/lit8 v2, v2, 0x2

    .line 16
    .line 17
    const/16 v3, 0x80

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-virtual {v0, v1, v2, v3, v4}, LXb/j0;->j0(IIII)V

    .line 21
    .line 22
    .line 23
    iget-boolean v0, p0, LXb/m0;->b:Z

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, LXb/m0;->a:LXb/j0;

    .line 28
    .line 29
    invoke-virtual {v0}, LXb/j0;->Y()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    iput-wide v0, p0, LXb/m0;->g:J

    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/m0;->a:LXb/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/j0;->d()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LXb/m0;->h:[B

    .line 8
    .line 9
    return-void
.end method

.method public e([BIII)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-gtz p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, LXb/m0;->h:[B

    .line 5
    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    invoke-virtual {p0}, LXb/m0;->c()V

    .line 9
    .line 10
    .line 11
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 12
    .line 13
    sget v0, LYb/f;->b:I

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    if-lt v0, v1, :cond_1

    .line 17
    .line 18
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "write: fid="

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, LXb/m0;->a:LXb/j0;

    .line 31
    .line 32
    iget v2, v2, LXb/j0;->p:I

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, ",off="

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, ",len="

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    iget v0, p0, LXb/m0;->f:I

    .line 61
    .line 62
    if-le p3, v0, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    move v0, p3

    .line 66
    :goto_0
    iget-boolean v1, p0, LXb/m0;->c:Z

    .line 67
    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    iget-object v2, p0, LXb/m0;->i:LXb/e0;

    .line 71
    .line 72
    iget-object v1, p0, LXb/m0;->a:LXb/j0;

    .line 73
    .line 74
    iget v3, v1, LXb/j0;->p:I

    .line 75
    .line 76
    iget-wide v4, p0, LXb/m0;->g:J

    .line 77
    .line 78
    sub-int v6, p3, v0

    .line 79
    .line 80
    move-object v7, p1

    .line 81
    move v8, p2

    .line 82
    move v9, v0

    .line 83
    invoke-virtual/range {v2 .. v9}, LXb/e0;->G(IJI[BII)V

    .line 84
    .line 85
    .line 86
    and-int/lit8 v1, p4, 0x1

    .line 87
    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    iget-object v2, p0, LXb/m0;->i:LXb/e0;

    .line 91
    .line 92
    iget-object v1, p0, LXb/m0;->a:LXb/j0;

    .line 93
    .line 94
    iget v3, v1, LXb/j0;->p:I

    .line 95
    .line 96
    iget-wide v4, p0, LXb/m0;->g:J

    .line 97
    .line 98
    move v6, p3

    .line 99
    move-object v7, p1

    .line 100
    move v8, p2

    .line 101
    move v9, v0

    .line 102
    invoke-virtual/range {v2 .. v9}, LXb/e0;->G(IJI[BII)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, LXb/m0;->i:LXb/e0;

    .line 106
    .line 107
    const/16 v1, 0x8

    .line 108
    .line 109
    iput v1, v0, LXb/e0;->b4:I

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_3
    iget-object v0, p0, LXb/m0;->i:LXb/e0;

    .line 113
    .line 114
    const/4 v1, 0x0

    .line 115
    iput v1, v0, LXb/e0;->b4:I

    .line 116
    .line 117
    :goto_1
    iget-object v0, p0, LXb/m0;->a:LXb/j0;

    .line 118
    .line 119
    iget-object v1, p0, LXb/m0;->i:LXb/e0;

    .line 120
    .line 121
    iget-object v2, p0, LXb/m0;->j:LXb/f0;

    .line 122
    .line 123
    invoke-virtual {v0, v1, v2}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 124
    .line 125
    .line 126
    iget-wide v0, p0, LXb/m0;->g:J

    .line 127
    .line 128
    iget-object v2, p0, LXb/m0;->j:LXb/f0;

    .line 129
    .line 130
    iget-wide v2, v2, LXb/f0;->x2:J

    .line 131
    .line 132
    add-long/2addr v0, v2

    .line 133
    iput-wide v0, p0, LXb/m0;->g:J

    .line 134
    .line 135
    int-to-long v0, p3

    .line 136
    sub-long/2addr v0, v2

    .line 137
    long-to-int p3, v0

    .line 138
    int-to-long v0, p2

    .line 139
    add-long/2addr v0, v2

    .line 140
    long-to-int p2, v0

    .line 141
    goto :goto_2

    .line 142
    :cond_4
    iget-object v2, p0, LXb/m0;->k:LXb/d0;

    .line 143
    .line 144
    iget-object v1, p0, LXb/m0;->a:LXb/j0;

    .line 145
    .line 146
    iget v3, v1, LXb/j0;->p:I

    .line 147
    .line 148
    iget-wide v4, p0, LXb/m0;->g:J

    .line 149
    .line 150
    sub-int v6, p3, v0

    .line 151
    .line 152
    move-object v7, p1

    .line 153
    move v8, p2

    .line 154
    move v9, v0

    .line 155
    invoke-virtual/range {v2 .. v9}, LXb/d0;->D(IJI[BII)V

    .line 156
    .line 157
    .line 158
    iget-wide v0, p0, LXb/m0;->g:J

    .line 159
    .line 160
    iget-object v2, p0, LXb/m0;->l:LXb/g0;

    .line 161
    .line 162
    iget-wide v3, v2, LXb/g0;->V1:J

    .line 163
    .line 164
    add-long/2addr v0, v3

    .line 165
    iput-wide v0, p0, LXb/m0;->g:J

    .line 166
    .line 167
    int-to-long v0, p3

    .line 168
    sub-long/2addr v0, v3

    .line 169
    long-to-int p3, v0

    .line 170
    int-to-long v0, p2

    .line 171
    add-long/2addr v0, v3

    .line 172
    long-to-int p2, v0

    .line 173
    iget-object v0, p0, LXb/m0;->a:LXb/j0;

    .line 174
    .line 175
    iget-object v1, p0, LXb/m0;->k:LXb/d0;

    .line 176
    .line 177
    invoke-virtual {v0, v1, v2}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 178
    .line 179
    .line 180
    :goto_2
    if-gtz p3, :cond_1

    .line 181
    .line 182
    return-void

    .line 183
    :cond_5
    new-instance p1, Ljava/io/IOException;

    .line 184
    .line 185
    const-string p2, "Bad file descriptor"

    .line 186
    .line 187
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw p1
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, LXb/m0;->a:LXb/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/j0;->V()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public write(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/m0;->h:[B

    int-to-byte p1, p1

    const/4 v1, 0x0

    aput-byte p1, v0, v1

    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, v0, v1, p1}, LXb/m0;->write([BII)V

    return-void
.end method

.method public write([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LXb/m0;->write([BII)V

    return-void
.end method

.method public write([BII)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    iget-object v0, p0, LXb/m0;->a:LXb/j0;

    invoke-virtual {v0}, LXb/j0;->V()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LXb/m0;->a:LXb/j0;

    instance-of v1, v0, LXb/o0;

    if-eqz v1, :cond_0

    .line 5
    new-instance v1, LXb/M0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "\\pipe"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, LXb/m0;->a:LXb/j0;

    iget-object v3, v3, LXb/j0;->o:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, LXb/M0;-><init>(Ljava/lang/String;)V

    new-instance v2, LXb/N0;

    invoke-direct {v2}, LXb/N0;-><init>()V

    invoke-virtual {v0, v1, v2}, LXb/j0;->s0(LXb/y;LXb/y;)V

    :cond_0
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, p2, p3, v0}, LXb/m0;->e([BIII)V

    return-void
.end method

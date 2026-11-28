.class public LHb/c;
.super LHb/b;
.source "SourceFile"


# instance fields
.field public I:Ljava/lang/String;

.field public J:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ldb/d;)V
    .locals 3

    .line 1
    invoke-static {p1}, LHb/c;->n(Ldb/d;)I

    move-result v0

    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v1

    invoke-interface {v1}, Ldb/i;->j0()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1}, Ldb/d;->g()Ldb/r;

    move-result-object v2

    invoke-interface {v2}, Ldb/r;->a()Ldb/s;

    move-result-object v2

    invoke-interface {v2}, Ldb/b;->f()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, p1, v0, v1, v2}, LHb/c;-><init>(Ldb/d;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/d;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LHb/b;-><init>()V

    .line 3
    invoke-static {p1}, LHb/c;->n(Ldb/d;)I

    move-result p1

    or-int/2addr p1, p2

    invoke-virtual {p0, p1}, LHb/b;->h(I)V

    .line 4
    invoke-virtual {p0, p3}, LHb/c;->r(Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0, p4}, LHb/c;->s(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    invoke-direct {p0}, LHb/b;-><init>()V

    .line 7
    invoke-virtual {p0, p1}, LHb/c;->q([B)V

    return-void
.end method

.method public static n(Ldb/d;)I
    .locals 1

    .line 1
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ldb/i;->m0()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x2

    .line 14
    :goto_0
    const v0, 0x2000200

    .line 15
    .line 16
    .line 17
    or-int/2addr p0, v0

    .line 18
    return p0
.end method


# virtual methods
.method public i()[B
    .locals 9

    .line 1
    :try_start_0
    invoke-virtual {p0}, LHb/b;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x2000000

    .line 6
    .line 7
    and-int v2, v0, v1

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    const/16 v4, 0x8

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v4, 0x0

    .line 16
    :goto_0
    const/16 v5, 0x20

    .line 17
    .line 18
    add-int/2addr v5, v4

    .line 19
    new-array v4, v3, [B

    .line 20
    .line 21
    invoke-virtual {p0}, LHb/c;->o()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    if-eqz v6, :cond_1

    .line 28
    .line 29
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    or-int/lit16 v0, v0, 0x1000

    .line 36
    .line 37
    invoke-virtual {v6}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {}, LHb/b;->c()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v2, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    array-length v2, v4

    .line 50
    add-int/2addr v5, v2

    .line 51
    goto :goto_1

    .line 52
    :catch_0
    move-exception v0

    .line 53
    goto :goto_3

    .line 54
    :cond_1
    and-int/lit16 v0, v0, -0x1001

    .line 55
    .line 56
    :goto_1
    new-array v2, v3, [B

    .line 57
    .line 58
    invoke-virtual {p0}, LHb/c;->p()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    and-int v7, v0, v1

    .line 63
    .line 64
    if-nez v7, :cond_2

    .line 65
    .line 66
    if-eqz v6, :cond_2

    .line 67
    .line 68
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    if-eqz v7, :cond_2

    .line 73
    .line 74
    or-int/lit16 v0, v0, 0x2000

    .line 75
    .line 76
    invoke-virtual {v6}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-static {}, LHb/b;->c()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-virtual {v2, v6}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    array-length v6, v2

    .line 89
    add-int/2addr v5, v6

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    and-int/lit16 v0, v0, -0x2001

    .line 92
    .line 93
    :goto_2
    new-array v5, v5, [B

    .line 94
    .line 95
    sget-object v6, LHb/b;->B:[B

    .line 96
    .line 97
    array-length v7, v6

    .line 98
    invoke-static {v6, v3, v5, v3, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 99
    .line 100
    .line 101
    array-length v6, v6

    .line 102
    const/4 v7, 0x1

    .line 103
    invoke-static {v5, v6, v7}, LHb/b;->l([BII)V

    .line 104
    .line 105
    .line 106
    add-int/lit8 v7, v6, 0x4

    .line 107
    .line 108
    invoke-static {v5, v7, v0}, LHb/b;->l([BII)V

    .line 109
    .line 110
    .line 111
    add-int/lit8 v7, v6, 0x8

    .line 112
    .line 113
    invoke-static {v5, v7, v4}, LHb/b;->j([BI[B)I

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    add-int/lit8 v8, v6, 0x10

    .line 118
    .line 119
    invoke-static {v5, v8, v2}, LHb/b;->j([BI[B)I

    .line 120
    .line 121
    .line 122
    move-result v8

    .line 123
    add-int/lit8 v6, v6, 0x18

    .line 124
    .line 125
    and-int/2addr v0, v1

    .line 126
    if-eqz v0, :cond_3

    .line 127
    .line 128
    sget-object v0, LHb/b;->C:[B

    .line 129
    .line 130
    array-length v1, v0

    .line 131
    invoke-static {v0, v3, v5, v6, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 132
    .line 133
    .line 134
    array-length v0, v0

    .line 135
    add-int/2addr v6, v0

    .line 136
    :cond_3
    invoke-static {v5, v6, v7, v4}, LHb/b;->k([BII[B)I

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    add-int/2addr v6, v0

    .line 141
    invoke-static {v5, v6, v8, v2}, LHb/b;->k([BII[B)I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 142
    .line 143
    .line 144
    return-object v5

    .line 145
    :goto_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw v1
.end method

.method public o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LHb/c;->I:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LHb/c;->J:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final q([B)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0x8

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    aget-byte v1, p1, v0

    .line 7
    .line 8
    sget-object v2, LHb/b;->B:[B

    .line 9
    .line 10
    aget-byte v2, v2, v0

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 18
    .line 19
    const-string v0, "Not an NTLMSSP message."

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1, v1}, LHb/b;->e([BI)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x1

    .line 30
    if-ne v0, v1, :cond_4

    .line 31
    .line 32
    const/16 v0, 0xc

    .line 33
    .line 34
    invoke-static {p1, v0}, LHb/b;->e([BI)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p0, v0}, LHb/b;->h(I)V

    .line 39
    .line 40
    .line 41
    and-int/lit16 v1, v0, 0x1000

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    const/16 v1, 0x10

    .line 46
    .line 47
    invoke-static {p1, v1}, LHb/b;->d([BI)[B

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v2, Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {}, LHb/b;->c()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-direct {v2, v1, v3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v2}, LHb/c;->r(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    and-int/lit16 v0, v0, 0x2000

    .line 64
    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    const/16 v0, 0x18

    .line 68
    .line 69
    invoke-static {p1, v0}, LHb/b;->d([BI)[B

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance v0, Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {}, LHb/b;->c()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-direct {v0, p1, v1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v0}, LHb/c;->s(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    return-void

    .line 86
    :cond_4
    new-instance p1, Ljava/io/IOException;

    .line 87
    .line 88
    const-string v0, "Not a Type 1 message."

    .line 89
    .line 90
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p1
.end method

.method public r(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/c;->I:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public s(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/c;->J:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, LHb/c;->o()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LHb/c;->p()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "Type1Message[suppliedDomain="

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v3, "null"

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    move-object v0, v3

    .line 24
    :cond_0
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, ",suppliedWorkstation="

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    move-object v1, v3

    .line 35
    :cond_1
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, ",flags=0x"

    .line 39
    .line 40
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, LHb/b;->b()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/16 v1, 0x8

    .line 48
    .line 49
    invoke-static {v0, v1}, LNb/e;->c(II)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v0, "]"

    .line 57
    .line 58
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    return-object v0
.end method

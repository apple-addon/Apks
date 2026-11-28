.class public LXb/L;
.super LXb/y;
.source "SourceFile"


# instance fields
.field public V1:I

.field public b2:LXb/s0$a;


# direct methods
.method public constructor <init>(LXb/s0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LXb/y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXb/L;->b2:LXb/s0$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d([BI)I
    .locals 6

    .line 1
    iget-object v0, p0, LXb/L;->b2:LXb/s0$a;

    .line 2
    .line 3
    iget v1, v0, LXb/s0$a;->f:I

    .line 4
    .line 5
    const/high16 v2, -0x80000000

    .line 6
    .line 7
    and-int/2addr v1, v2

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_8

    .line 10
    .line 11
    iget v1, v0, LXb/s0$a;->q:I

    .line 12
    .line 13
    new-array v3, v1, [B

    .line 14
    .line 15
    iput-object v3, v0, LXb/s0$a;->r:[B

    .line 16
    .line 17
    invoke-static {p1, p2, v3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LXb/L;->b2:LXb/s0$a;

    .line 21
    .line 22
    iget v1, v0, LXb/s0$a;->q:I

    .line 23
    .line 24
    add-int v3, p2, v1

    .line 25
    .line 26
    iget v4, p0, LXb/y;->o:I

    .line 27
    .line 28
    if-le v4, v1, :cond_7

    .line 29
    .line 30
    :try_start_0
    iget v0, p0, LXb/y;->i:I
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    const v1, 0x8000

    .line 33
    .line 34
    .line 35
    and-int/2addr v0, v1

    .line 36
    const-string v4, "zero termination not found"

    .line 37
    .line 38
    const/16 v5, 0x100

    .line 39
    .line 40
    if-ne v0, v1, :cond_3

    .line 41
    .line 42
    :goto_0
    add-int v0, v3, v2

    .line 43
    .line 44
    :try_start_1
    aget-byte v1, p1, v0

    .line 45
    .line 46
    if-nez v1, :cond_1

    .line 47
    .line 48
    add-int/lit8 v0, v0, 0x1

    .line 49
    .line 50
    aget-byte v0, p1, v0

    .line 51
    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_0
    iget-object v0, p0, LXb/L;->b2:LXb/s0$a;

    .line 56
    .line 57
    new-instance v1, Ljava/lang/String;

    .line 58
    .line 59
    const-string v4, "UTF-16LE"

    .line 60
    .line 61
    invoke-direct {v1, p1, v3, v2, v4}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iput-object v1, v0, LXb/s0$a;->g:Ljava/lang/String;

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :catch_0
    move-exception p1

    .line 68
    goto :goto_3

    .line 69
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x2

    .line 70
    .line 71
    if-gt v2, v5, :cond_2

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 75
    .line 76
    invoke-direct {p1, v4}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p1

    .line 80
    :cond_3
    :goto_2
    add-int v0, v3, v2

    .line 81
    .line 82
    aget-byte v0, p1, v0

    .line 83
    .line 84
    if-eqz v0, :cond_5

    .line 85
    .line 86
    add-int/lit8 v2, v2, 0x1

    .line 87
    .line 88
    if-gt v2, v5, :cond_4

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    new-instance p1, Ljava/lang/RuntimeException;

    .line 92
    .line 93
    invoke-direct {p1, v4}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p1

    .line 97
    :cond_5
    iget-object v0, p0, LXb/L;->b2:LXb/s0$a;

    .line 98
    .line 99
    new-instance v1, Ljava/lang/String;

    .line 100
    .line 101
    sget-object v4, LXb/h0;->c6:Ljava/lang/String;

    .line 102
    .line 103
    invoke-direct {v1, p1, v3, v2, v4}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iput-object v1, v0, LXb/s0$a;->g:Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_1 .. :try_end_1} :catch_0

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :goto_3
    sget v0, LYb/f;->b:I

    .line 110
    .line 111
    const/4 v1, 0x1

    .line 112
    if-le v0, v1, :cond_6

    .line 113
    .line 114
    sget-object v0, LXb/y;->z:LYb/f;

    .line 115
    .line 116
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 117
    .line 118
    .line 119
    :cond_6
    :goto_4
    add-int/2addr v3, v2

    .line 120
    goto :goto_5

    .line 121
    :cond_7
    new-instance p1, Ljava/lang/String;

    .line 122
    .line 123
    invoke-direct {p1}, Ljava/lang/String;-><init>()V

    .line 124
    .line 125
    .line 126
    iput-object p1, v0, LXb/s0$a;->g:Ljava/lang/String;

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_8
    const/16 v1, 0x10

    .line 130
    .line 131
    new-array v3, v1, [B

    .line 132
    .line 133
    iput-object v3, v0, LXb/s0$a;->s:[B

    .line 134
    .line 135
    invoke-static {p1, p2, v3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 136
    .line 137
    .line 138
    iget-object p1, p0, LXb/L;->b2:LXb/s0$a;

    .line 139
    .line 140
    new-instance v0, Ljava/lang/String;

    .line 141
    .line 142
    invoke-direct {v0}, Ljava/lang/String;-><init>()V

    .line 143
    .line 144
    .line 145
    iput-object v0, p1, LXb/s0$a;->g:Ljava/lang/String;

    .line 146
    .line 147
    move v3, p2

    .line 148
    :goto_5
    sub-int/2addr v3, p2

    .line 149
    return v3
.end method

.method public k([BI)I
    .locals 7

    .line 1
    invoke-static {p1, p2}, LXb/y;->g([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, LXb/L;->V1:I

    .line 6
    .line 7
    add-int/lit8 v1, p2, 0x2

    .line 8
    .line 9
    const/16 v2, 0xa

    .line 10
    .line 11
    if-le v0, v2, :cond_0

    .line 12
    .line 13
    sub-int/2addr v1, p2

    .line 14
    return v1

    .line 15
    :cond_0
    iget-object v0, p0, LXb/L;->b2:LXb/s0$a;

    .line 16
    .line 17
    add-int/lit8 v2, p2, 0x3

    .line 18
    .line 19
    aget-byte v1, p1, v1

    .line 20
    .line 21
    and-int/lit16 v3, v1, 0xff

    .line 22
    .line 23
    iput v3, v0, LXb/s0$a;->h:I

    .line 24
    .line 25
    and-int/lit8 v3, v1, 0x1

    .line 26
    .line 27
    iput v3, v0, LXb/s0$a;->i:I

    .line 28
    .line 29
    and-int/lit8 v3, v1, 0x2

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x1

    .line 33
    const/4 v6, 0x2

    .line 34
    if-ne v3, v6, :cond_1

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x0

    .line 39
    :goto_0
    iput-boolean v3, v0, LXb/s0$a;->j:Z

    .line 40
    .line 41
    and-int/lit8 v3, v1, 0x4

    .line 42
    .line 43
    const/4 v6, 0x4

    .line 44
    if-ne v3, v6, :cond_2

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/4 v3, 0x0

    .line 49
    :goto_1
    iput-boolean v3, v0, LXb/s0$a;->k:Z

    .line 50
    .line 51
    const/16 v3, 0x8

    .line 52
    .line 53
    and-int/2addr v1, v3

    .line 54
    if-ne v1, v3, :cond_3

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    :cond_3
    iput-boolean v4, v0, LXb/s0$a;->l:Z

    .line 58
    .line 59
    invoke-static {p1, v2}, LXb/y;->g([BI)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    iput v1, v0, LXb/s0$a;->c:I

    .line 64
    .line 65
    add-int/lit8 v0, p2, 0x5

    .line 66
    .line 67
    iget-object v1, p0, LXb/L;->b2:LXb/s0$a;

    .line 68
    .line 69
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput v0, v1, LXb/s0$a;->m:I

    .line 74
    .line 75
    add-int/lit8 v0, p2, 0x7

    .line 76
    .line 77
    iget-object v1, p0, LXb/L;->b2:LXb/s0$a;

    .line 78
    .line 79
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput v0, v1, LXb/s0$a;->d:I

    .line 84
    .line 85
    add-int/lit8 v0, p2, 0xb

    .line 86
    .line 87
    iget-object v1, p0, LXb/L;->b2:LXb/s0$a;

    .line 88
    .line 89
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iput v0, v1, LXb/s0$a;->n:I

    .line 94
    .line 95
    add-int/lit8 v0, p2, 0xf

    .line 96
    .line 97
    iget-object v1, p0, LXb/L;->b2:LXb/s0$a;

    .line 98
    .line 99
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iput v0, v1, LXb/s0$a;->e:I

    .line 104
    .line 105
    add-int/lit8 v0, p2, 0x13

    .line 106
    .line 107
    iget-object v1, p0, LXb/L;->b2:LXb/s0$a;

    .line 108
    .line 109
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iput v0, v1, LXb/s0$a;->f:I

    .line 114
    .line 115
    add-int/lit8 v0, p2, 0x17

    .line 116
    .line 117
    iget-object v1, p0, LXb/L;->b2:LXb/s0$a;

    .line 118
    .line 119
    invoke-static {p1, v0}, LXb/y;->p([BI)J

    .line 120
    .line 121
    .line 122
    move-result-wide v2

    .line 123
    iput-wide v2, v1, LXb/s0$a;->o:J

    .line 124
    .line 125
    add-int/lit8 v0, p2, 0x1f

    .line 126
    .line 127
    iget-object v1, p0, LXb/L;->b2:LXb/s0$a;

    .line 128
    .line 129
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    iput v0, v1, LXb/s0$a;->p:I

    .line 134
    .line 135
    add-int/lit8 v0, p2, 0x21

    .line 136
    .line 137
    iget-object v1, p0, LXb/L;->b2:LXb/s0$a;

    .line 138
    .line 139
    add-int/lit8 v2, p2, 0x22

    .line 140
    .line 141
    aget-byte p1, p1, v0

    .line 142
    .line 143
    and-int/lit16 p1, p1, 0xff

    .line 144
    .line 145
    iput p1, v1, LXb/s0$a;->q:I

    .line 146
    .line 147
    sub-int/2addr v2, p2

    .line 148
    return v2
.end method

.method public t([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "SmbComNegotiateResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, LXb/y;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",wordCount="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, LXb/y;->n:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",dialectIndex="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, LXb/L;->V1:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",securityMode=0x"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 46
    .line 47
    iget v2, v2, LXb/s0$a;->h:I

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, ",security="

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 63
    .line 64
    iget v2, v2, LXb/s0$a;->i:I

    .line 65
    .line 66
    if-nez v2, :cond_0

    .line 67
    .line 68
    const-string v2, "share"

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    const-string v2, "user"

    .line 72
    .line 73
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v2, ",encryptedPasswords="

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 82
    .line 83
    iget-boolean v2, v2, LXb/s0$a;->j:Z

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v2, ",maxMpxCount="

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 94
    .line 95
    iget v2, v2, LXb/s0$a;->c:I

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v2, ",maxNumberVcs="

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 106
    .line 107
    iget v2, v2, LXb/s0$a;->m:I

    .line 108
    .line 109
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v2, ",maxBufferSize="

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 118
    .line 119
    iget v2, v2, LXb/s0$a;->d:I

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v2, ",maxRawSize="

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 130
    .line 131
    iget v2, v2, LXb/s0$a;->n:I

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v2, ",sessionKey=0x"

    .line 137
    .line 138
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 142
    .line 143
    iget v2, v2, LXb/s0$a;->e:I

    .line 144
    .line 145
    const/16 v3, 0x8

    .line 146
    .line 147
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    const-string v2, ",capabilities=0x"

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 160
    .line 161
    iget v2, v2, LXb/s0$a;->f:I

    .line 162
    .line 163
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v2, ",serverTime="

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    new-instance v2, Ljava/util/Date;

    .line 176
    .line 177
    iget-object v3, p0, LXb/L;->b2:LXb/s0$a;

    .line 178
    .line 179
    iget-wide v3, v3, LXb/s0$a;->o:J

    .line 180
    .line 181
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    const-string v2, ",serverTimeZone="

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 193
    .line 194
    iget v2, v2, LXb/s0$a;->p:I

    .line 195
    .line 196
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string v2, ",encryptionKeyLength="

    .line 200
    .line 201
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 205
    .line 206
    iget v2, v2, LXb/s0$a;->q:I

    .line 207
    .line 208
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    const-string v2, ",byteCount="

    .line 212
    .line 213
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    iget v2, p0, LXb/y;->o:I

    .line 217
    .line 218
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    const-string v2, ",oemDomainName="

    .line 222
    .line 223
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    iget-object v2, p0, LXb/L;->b2:LXb/s0$a;

    .line 227
    .line 228
    iget-object v2, v2, LXb/s0$a;->g:Ljava/lang/String;

    .line 229
    .line 230
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const-string v2, "]"

    .line 234
    .line 235
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    return-object v0
.end method

.method public y([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

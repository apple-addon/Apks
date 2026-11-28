.class public abstract LXb/c;
.super LXb/y;
.source "SourceFile"


# static fields
.field public static final h2:I = 0x1

.field public static final p2:I = 0x2

.field public static final q2:I = 0x3


# instance fields
.field public V1:B

.field public b2:I

.field public g2:LXb/y;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LXb/y;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput-byte v0, p0, LXb/c;->V1:B

    const/4 v0, 0x0

    .line 3
    iput v0, p0, LXb/c;->b2:I

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LXb/c;->g2:LXb/y;

    return-void
.end method

.method public constructor <init>(LXb/y;)V
    .locals 1

    .line 5
    invoke-direct {p0}, LXb/y;-><init>()V

    const/4 v0, -0x1

    .line 6
    iput-byte v0, p0, LXb/c;->V1:B

    const/4 v0, 0x0

    .line 7
    iput v0, p0, LXb/c;->b2:I

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, LXb/c;->g2:LXb/y;

    if-eqz p1, :cond_0

    .line 9
    iput-object p1, p0, LXb/c;->g2:LXb/y;

    .line 10
    iget-byte p1, p1, LXb/y;->c:B

    iput-byte p1, p0, LXb/c;->V1:B

    :cond_0
    return-void
.end method


# virtual methods
.method public D(B)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public E([BI)I
    .locals 6

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    aget-byte v1, p1, p2

    .line 4
    .line 5
    iput v1, p0, LXb/y;->n:I

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    const/4 v3, 0x2

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    aget-byte v1, p1, v0

    .line 12
    .line 13
    iput-byte v1, p0, LXb/c;->V1:B

    .line 14
    .line 15
    add-int/lit8 v1, p2, 0x3

    .line 16
    .line 17
    invoke-static {p1, v1}, LXb/y;->g([BI)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iput v1, p0, LXb/c;->b2:I

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    iput-byte v2, p0, LXb/c;->V1:B

    .line 26
    .line 27
    :cond_0
    iget v1, p0, LXb/y;->n:I

    .line 28
    .line 29
    if-le v1, v3, :cond_1

    .line 30
    .line 31
    add-int/lit8 v1, p2, 0x5

    .line 32
    .line 33
    invoke-virtual {p0, p1, v1}, LXb/y;->k([BI)I

    .line 34
    .line 35
    .line 36
    iget-byte v1, p0, LXb/y;->c:B

    .line 37
    .line 38
    const/16 v4, -0x5e

    .line 39
    .line 40
    if-ne v1, v4, :cond_1

    .line 41
    .line 42
    move-object v1, p0

    .line 43
    check-cast v1, LXb/J;

    .line 44
    .line 45
    iget-boolean v1, v1, LXb/J;->h6:Z

    .line 46
    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    iget v1, p0, LXb/y;->n:I

    .line 50
    .line 51
    add-int/lit8 v1, v1, 0x8

    .line 52
    .line 53
    iput v1, p0, LXb/y;->n:I

    .line 54
    .line 55
    :cond_1
    iget v1, p0, LXb/y;->n:I

    .line 56
    .line 57
    mul-int/lit8 v1, v1, 0x2

    .line 58
    .line 59
    add-int/2addr v0, v1

    .line 60
    :cond_2
    invoke-static {p1, v0}, LXb/y;->g([BI)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    iput v1, p0, LXb/y;->o:I

    .line 65
    .line 66
    add-int/2addr v0, v3

    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    invoke-virtual {p0, p1, v0}, LXb/y;->d([BI)I

    .line 70
    .line 71
    .line 72
    iget v1, p0, LXb/y;->o:I

    .line 73
    .line 74
    add-int/2addr v0, v1

    .line 75
    :cond_3
    iget v1, p0, LXb/y;->h:I

    .line 76
    .line 77
    if-nez v1, :cond_9

    .line 78
    .line 79
    iget-byte v4, p0, LXb/c;->V1:B

    .line 80
    .line 81
    if-ne v4, v2, :cond_4

    .line 82
    .line 83
    goto/16 :goto_1

    .line 84
    .line 85
    :cond_4
    iget-object v0, p0, LXb/c;->g2:LXb/y;

    .line 86
    .line 87
    if-eqz v0, :cond_8

    .line 88
    .line 89
    iget v2, p0, LXb/y;->e:I

    .line 90
    .line 91
    iget v5, p0, LXb/c;->b2:I

    .line 92
    .line 93
    add-int/2addr v5, v2

    .line 94
    iput v2, v0, LXb/y;->e:I

    .line 95
    .line 96
    iput-byte v4, v0, LXb/y;->c:B

    .line 97
    .line 98
    iput v1, v0, LXb/y;->h:I

    .line 99
    .line 100
    iget-byte v1, p0, LXb/y;->d:B

    .line 101
    .line 102
    iput-byte v1, v0, LXb/y;->d:B

    .line 103
    .line 104
    iget v1, p0, LXb/y;->i:I

    .line 105
    .line 106
    iput v1, v0, LXb/y;->i:I

    .line 107
    .line 108
    iget v1, p0, LXb/y;->j:I

    .line 109
    .line 110
    iput v1, v0, LXb/y;->j:I

    .line 111
    .line 112
    iget v1, p0, LXb/y;->k:I

    .line 113
    .line 114
    iput v1, v0, LXb/y;->k:I

    .line 115
    .line 116
    iget v1, p0, LXb/y;->l:I

    .line 117
    .line 118
    iput v1, v0, LXb/y;->l:I

    .line 119
    .line 120
    iget v1, p0, LXb/y;->m:I

    .line 121
    .line 122
    iput v1, v0, LXb/y;->m:I

    .line 123
    .line 124
    iget-boolean v1, p0, LXb/y;->p:Z

    .line 125
    .line 126
    iput-boolean v1, v0, LXb/y;->p:Z

    .line 127
    .line 128
    instance-of v1, v0, LXb/c;

    .line 129
    .line 130
    if-eqz v1, :cond_5

    .line 131
    .line 132
    check-cast v0, LXb/c;

    .line 133
    .line 134
    invoke-virtual {v0, p1, v5}, LXb/c;->E([BI)I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    add-int/2addr v5, p1

    .line 139
    move v0, v5

    .line 140
    goto :goto_0

    .line 141
    :cond_5
    add-int/lit8 v1, v5, 0x1

    .line 142
    .line 143
    iget v2, v0, LXb/y;->n:I

    .line 144
    .line 145
    and-int/lit16 v4, v2, 0xff

    .line 146
    .line 147
    int-to-byte v4, v4

    .line 148
    aput-byte v4, p1, v5

    .line 149
    .line 150
    if-eqz v2, :cond_6

    .line 151
    .line 152
    if-le v2, v3, :cond_6

    .line 153
    .line 154
    invoke-virtual {v0, p1, v1}, LXb/y;->k([BI)I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    add-int/2addr v1, v0

    .line 159
    :cond_6
    iget-object v0, p0, LXb/c;->g2:LXb/y;

    .line 160
    .line 161
    invoke-static {p1, v1}, LXb/y;->g([BI)I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    iput v2, v0, LXb/y;->o:I

    .line 166
    .line 167
    add-int/2addr v1, v3

    .line 168
    iget-object v0, p0, LXb/c;->g2:LXb/y;

    .line 169
    .line 170
    iget v2, v0, LXb/y;->o:I

    .line 171
    .line 172
    if-eqz v2, :cond_7

    .line 173
    .line 174
    invoke-virtual {v0, p1, v1}, LXb/y;->d([BI)I

    .line 175
    .line 176
    .line 177
    iget-object p1, p0, LXb/c;->g2:LXb/y;

    .line 178
    .line 179
    iget p1, p1, LXb/y;->o:I

    .line 180
    .line 181
    add-int/2addr v1, p1

    .line 182
    :cond_7
    move v0, v1

    .line 183
    :goto_0
    iget-object p1, p0, LXb/c;->g2:LXb/y;

    .line 184
    .line 185
    const/4 v1, 0x1

    .line 186
    iput-boolean v1, p1, LXb/y;->q:Z

    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_8
    iput-byte v2, p0, LXb/c;->V1:B

    .line 190
    .line 191
    new-instance p1, Ljava/lang/RuntimeException;

    .line 192
    .line 193
    const-string p2, "no andx command supplied with response"

    .line 194
    .line 195
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p1

    .line 199
    :cond_9
    :goto_1
    iput-byte v2, p0, LXb/c;->V1:B

    .line 200
    .line 201
    const/4 p1, 0x0

    .line 202
    iput-object p1, p0, LXb/c;->g2:LXb/y;

    .line 203
    .line 204
    :goto_2
    sub-int/2addr v0, p2

    .line 205
    return v0
.end method

.method public F([BI)I
    .locals 5

    .line 1
    add-int/lit8 v0, p2, 0x3

    .line 2
    .line 3
    add-int/lit8 v1, p2, 0x5

    .line 4
    .line 5
    invoke-virtual {p0, p1, v1}, LXb/y;->y([BI)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/lit8 v2, v1, 0x4

    .line 10
    .line 11
    add-int/lit8 v1, v1, 0x5

    .line 12
    .line 13
    add-int/2addr v1, p2

    .line 14
    div-int/lit8 v2, v2, 0x2

    .line 15
    .line 16
    iput v2, p0, LXb/y;->n:I

    .line 17
    .line 18
    and-int/lit16 v2, v2, 0xff

    .line 19
    .line 20
    int-to-byte v2, v2

    .line 21
    aput-byte v2, p1, p2

    .line 22
    .line 23
    add-int/lit8 v2, v1, 0x2

    .line 24
    .line 25
    invoke-virtual {p0, p1, v2}, LXb/y;->t([BI)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iput v2, p0, LXb/y;->o:I

    .line 30
    .line 31
    add-int/lit8 v3, v1, 0x1

    .line 32
    .line 33
    and-int/lit16 v4, v2, 0xff

    .line 34
    .line 35
    int-to-byte v4, v4

    .line 36
    aput-byte v4, p1, v1

    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x2

    .line 39
    .line 40
    shr-int/lit8 v4, v2, 0x8

    .line 41
    .line 42
    and-int/lit16 v4, v4, 0xff

    .line 43
    .line 44
    int-to-byte v4, v4

    .line 45
    aput-byte v4, p1, v3

    .line 46
    .line 47
    add-int/2addr v1, v2

    .line 48
    iget-object v2, p0, LXb/c;->g2:LXb/y;

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    sget-boolean v4, LXb/h0;->b6:Z

    .line 54
    .line 55
    if-eqz v4, :cond_2

    .line 56
    .line 57
    iget v4, p0, LXb/y;->g:I

    .line 58
    .line 59
    iget-byte v2, v2, LXb/y;->c:B

    .line 60
    .line 61
    invoke-virtual {p0, v2}, LXb/c;->D(B)I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-lt v4, v2, :cond_0

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_0
    iget-object v2, p0, LXb/c;->g2:LXb/y;

    .line 69
    .line 70
    iget v4, p0, LXb/y;->g:I

    .line 71
    .line 72
    add-int/lit8 v4, v4, 0x1

    .line 73
    .line 74
    iput v4, v2, LXb/y;->g:I

    .line 75
    .line 76
    add-int/lit8 v2, p2, 0x1

    .line 77
    .line 78
    iget-byte v4, p0, LXb/c;->V1:B

    .line 79
    .line 80
    aput-byte v4, p1, v2

    .line 81
    .line 82
    add-int/lit8 v2, p2, 0x2

    .line 83
    .line 84
    aput-byte v3, p1, v2

    .line 85
    .line 86
    iget v2, p0, LXb/y;->e:I

    .line 87
    .line 88
    sub-int v2, v1, v2

    .line 89
    .line 90
    iput v2, p0, LXb/c;->b2:I

    .line 91
    .line 92
    int-to-long v2, v2

    .line 93
    invoke-static {v2, v3, p1, v0}, LXb/y;->v(J[BI)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, LXb/c;->g2:LXb/y;

    .line 97
    .line 98
    iget-boolean v2, p0, LXb/y;->p:Z

    .line 99
    .line 100
    iput-boolean v2, v0, LXb/y;->p:Z

    .line 101
    .line 102
    instance-of v2, v0, LXb/c;

    .line 103
    .line 104
    if-eqz v2, :cond_1

    .line 105
    .line 106
    iget v2, p0, LXb/y;->l:I

    .line 107
    .line 108
    iput v2, v0, LXb/y;->l:I

    .line 109
    .line 110
    check-cast v0, LXb/c;

    .line 111
    .line 112
    invoke-virtual {v0, p1, v1}, LXb/c;->F([BI)I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    add-int/2addr v1, p1

    .line 117
    goto :goto_0

    .line 118
    :cond_1
    invoke-virtual {v0, p1, v1}, LXb/y;->y([BI)I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    iput v2, v0, LXb/y;->n:I

    .line 123
    .line 124
    iget-object v0, p0, LXb/c;->g2:LXb/y;

    .line 125
    .line 126
    iget v2, v0, LXb/y;->n:I

    .line 127
    .line 128
    add-int/lit8 v3, v2, 0x1

    .line 129
    .line 130
    add-int/2addr v3, v1

    .line 131
    div-int/lit8 v2, v2, 0x2

    .line 132
    .line 133
    iput v2, v0, LXb/y;->n:I

    .line 134
    .line 135
    and-int/lit16 v2, v2, 0xff

    .line 136
    .line 137
    int-to-byte v2, v2

    .line 138
    aput-byte v2, p1, v1

    .line 139
    .line 140
    add-int/lit8 v1, v3, 0x2

    .line 141
    .line 142
    invoke-virtual {v0, p1, v1}, LXb/y;->t([BI)I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    iput v1, v0, LXb/y;->o:I

    .line 147
    .line 148
    add-int/lit8 v0, v3, 0x1

    .line 149
    .line 150
    iget-object v1, p0, LXb/c;->g2:LXb/y;

    .line 151
    .line 152
    iget v1, v1, LXb/y;->o:I

    .line 153
    .line 154
    and-int/lit16 v2, v1, 0xff

    .line 155
    .line 156
    int-to-byte v2, v2

    .line 157
    aput-byte v2, p1, v3

    .line 158
    .line 159
    add-int/lit8 v3, v3, 0x2

    .line 160
    .line 161
    shr-int/lit8 v2, v1, 0x8

    .line 162
    .line 163
    and-int/lit16 v2, v2, 0xff

    .line 164
    .line 165
    int-to-byte v2, v2

    .line 166
    aput-byte v2, p1, v0

    .line 167
    .line 168
    add-int/2addr v1, v3

    .line 169
    :goto_0
    sub-int/2addr v1, p2

    .line 170
    return v1

    .line 171
    :cond_2
    :goto_1
    const/4 v2, -0x1

    .line 172
    iput-byte v2, p0, LXb/c;->V1:B

    .line 173
    .line 174
    const/4 v4, 0x0

    .line 175
    iput-object v4, p0, LXb/c;->g2:LXb/y;

    .line 176
    .line 177
    add-int/lit8 v4, p2, 0x1

    .line 178
    .line 179
    aput-byte v2, p1, v4

    .line 180
    .line 181
    add-int/lit8 v2, p2, 0x2

    .line 182
    .line 183
    aput-byte v3, p1, v2

    .line 184
    .line 185
    const/16 v2, -0x22

    .line 186
    .line 187
    aput-byte v2, p1, v0

    .line 188
    .line 189
    add-int/lit8 v0, p2, 0x4

    .line 190
    .line 191
    aput-byte v2, p1, v0

    .line 192
    .line 193
    sub-int/2addr v1, p2

    .line 194
    return v1
.end method

.method public a([BI)I
    .locals 1

    .line 1
    iput p2, p0, LXb/y;->e:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LXb/y;->e([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    invoke-virtual {p0, p1, v0}, LXb/c;->E([BI)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    add-int/2addr v0, p1

    .line 13
    sub-int/2addr v0, p2

    .line 14
    iput v0, p0, LXb/y;->f:I

    .line 15
    .line 16
    return v0
.end method

.method public b([BI)I
    .locals 7

    .line 1
    iput p2, p0, LXb/y;->e:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LXb/y;->u([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/2addr v0, p2

    .line 8
    invoke-virtual {p0, p1, v0}, LXb/c;->F([BI)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    add-int/2addr v0, v1

    .line 13
    sub-int v4, v0, p2

    .line 14
    .line 15
    iput v4, p0, LXb/y;->f:I

    .line 16
    .line 17
    iget-object v1, p0, LXb/y;->x:LXb/z;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget v3, p0, LXb/y;->e:I

    .line 22
    .line 23
    iget-object v6, p0, LXb/y;->y:LXb/y;

    .line 24
    .line 25
    move-object v2, p1

    .line 26
    move-object v5, p0

    .line 27
    invoke-virtual/range {v1 .. v6}, LXb/z;->b([BIILXb/y;LXb/y;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget p1, p0, LXb/y;->f:I

    .line 31
    .line 32
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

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
    invoke-super {p0}, LXb/y;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, ",andxCommand=0x"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-byte v2, p0, LXb/c;->V1:B

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",andxOffset="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, LXb/c;->b2:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

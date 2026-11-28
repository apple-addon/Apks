.class public Lo5/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:I

.field public c:Z

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public m:I

.field public n:I

.field public o:I


# direct methods
.method public constructor <init>([B)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x6

    .line 5
    aget-byte v0, p1, v0

    .line 6
    .line 7
    const/4 v1, 0x7

    .line 8
    aget-byte v1, p1, v1

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lo5/a;->a:I

    .line 15
    .line 16
    const/16 v0, 0x8

    .line 17
    .line 18
    aget-byte v0, p1, v0

    .line 19
    .line 20
    const/16 v1, 0x9

    .line 21
    .line 22
    aget-byte v1, p1, v1

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput v0, p0, Lo5/a;->b:I

    .line 29
    .line 30
    const/16 v0, 0xa

    .line 31
    .line 32
    aget-byte v0, p1, v0

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    if-ne v0, v1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v1, 0x0

    .line 39
    :goto_0
    iput-boolean v1, p0, Lo5/a;->c:Z

    .line 40
    .line 41
    const/16 v0, 0xb

    .line 42
    .line 43
    aget-byte v0, p1, v0

    .line 44
    .line 45
    iput v0, p0, Lo5/a;->d:I

    .line 46
    .line 47
    const/4 v1, 0x2

    .line 48
    if-ne v0, v1, :cond_1

    .line 49
    .line 50
    const/16 v0, 0xc

    .line 51
    .line 52
    aget-byte v0, p1, v0

    .line 53
    .line 54
    const/16 v2, 0xd

    .line 55
    .line 56
    aget-byte v2, p1, v2

    .line 57
    .line 58
    invoke-static {v0, v2}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    iput v0, p0, Lo5/a;->e:I

    .line 63
    .line 64
    const/16 v0, 0xe

    .line 65
    .line 66
    aget-byte v0, p1, v0

    .line 67
    .line 68
    const/16 v2, 0xf

    .line 69
    .line 70
    aget-byte v2, p1, v2

    .line 71
    .line 72
    invoke-static {v0, v2}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iput v0, p0, Lo5/a;->f:I

    .line 77
    .line 78
    :cond_1
    const/16 v0, 0x10

    .line 79
    .line 80
    aget-byte v0, p1, v0

    .line 81
    .line 82
    iput v0, p0, Lo5/a;->g:I

    .line 83
    .line 84
    if-ne v0, v1, :cond_2

    .line 85
    .line 86
    const/16 v0, 0x11

    .line 87
    .line 88
    aget-byte v0, p1, v0

    .line 89
    .line 90
    const/16 v2, 0x12

    .line 91
    .line 92
    aget-byte v2, p1, v2

    .line 93
    .line 94
    invoke-static {v0, v2}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    iput v0, p0, Lo5/a;->h:I

    .line 99
    .line 100
    const/16 v0, 0x13

    .line 101
    .line 102
    aget-byte v0, p1, v0

    .line 103
    .line 104
    const/16 v2, 0x14

    .line 105
    .line 106
    aget-byte v2, p1, v2

    .line 107
    .line 108
    invoke-static {v0, v2}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    iput v0, p0, Lo5/a;->i:I

    .line 113
    .line 114
    :cond_2
    const/16 v0, 0x15

    .line 115
    .line 116
    aget-byte v0, p1, v0

    .line 117
    .line 118
    iput v0, p0, Lo5/a;->j:I

    .line 119
    .line 120
    if-ne v0, v1, :cond_3

    .line 121
    .line 122
    const/16 v0, 0x16

    .line 123
    .line 124
    aget-byte v0, p1, v0

    .line 125
    .line 126
    const/16 v2, 0x17

    .line 127
    .line 128
    aget-byte v2, p1, v2

    .line 129
    .line 130
    invoke-static {v0, v2}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    iput v0, p0, Lo5/a;->k:I

    .line 135
    .line 136
    const/16 v0, 0x18

    .line 137
    .line 138
    aget-byte v0, p1, v0

    .line 139
    .line 140
    const/16 v2, 0x19

    .line 141
    .line 142
    aget-byte v2, p1, v2

    .line 143
    .line 144
    invoke-static {v0, v2}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    iput v0, p0, Lo5/a;->l:I

    .line 149
    .line 150
    :cond_3
    const/16 v0, 0x1a

    .line 151
    .line 152
    aget-byte v0, p1, v0

    .line 153
    .line 154
    iput v0, p0, Lo5/a;->m:I

    .line 155
    .line 156
    if-lt v0, v1, :cond_4

    .line 157
    .line 158
    const/16 v0, 0x1b

    .line 159
    .line 160
    aget-byte v0, p1, v0

    .line 161
    .line 162
    const/16 v1, 0x1c

    .line 163
    .line 164
    aget-byte v1, p1, v1

    .line 165
    .line 166
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    iput v0, p0, Lo5/a;->n:I

    .line 171
    .line 172
    const/16 v0, 0x1d

    .line 173
    .line 174
    aget-byte v0, p1, v0

    .line 175
    .line 176
    const/16 v1, 0x1e

    .line 177
    .line 178
    aget-byte p1, p1, v1

    .line 179
    .line 180
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/util/ByteUtil;->bytesToIntLittle(BB)I

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    iput p1, p0, Lo5/a;->o:I

    .line 185
    .line 186
    :cond_4
    return-void
.end method


# virtual methods
.method public A(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->b:I

    .line 2
    .line 3
    return-void
.end method

.method public B(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->a:I

    .line 2
    .line 3
    return-void
.end method

.method public C(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->i:I

    .line 2
    .line 3
    return-void
.end method

.method public D(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->g:I

    .line 2
    .line 3
    return-void
.end method

.method public E(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->h:I

    .line 2
    .line 3
    return-void
.end method

.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->o:I

    .line 2
    .line 3
    return v0
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public i()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->n:I

    .line 2
    .line 3
    return v0
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public k()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public l()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public m()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public n()I
    .locals 1

    .line 1
    iget v0, p0, Lo5/a;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public o()Z
    .locals 2

    .line 1
    iget v0, p0, Lo5/a;->m:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public p()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo5/a;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public q(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->l:I

    .line 2
    .line 3
    return-void
.end method

.method public r(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->j:I

    .line 2
    .line 3
    return-void
.end method

.method public s(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->k:I

    .line 2
    .line 3
    return-void
.end method

.method public t(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->f:I

    .line 2
    .line 3
    return-void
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
    const-string v1, "SongInfoSupports{screenWidth="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lo5/a;->a:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", screenHeight="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lo5/a;->b:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", posType="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-boolean v1, p0, Lo5/a;->c:Z

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", artistType="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget v1, p0, Lo5/a;->d:I

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ", artistWidth="

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget v1, p0, Lo5/a;->e:I

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, ", artistHeight="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget v1, p0, Lo5/a;->f:I

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, ", titleType="

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget v1, p0, Lo5/a;->g:I

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v1, ", titleWidth="

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    iget v1, p0, Lo5/a;->h:I

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v1, ", titleHeight="

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget v1, p0, Lo5/a;->i:I

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v1, ", albumType="

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget v1, p0, Lo5/a;->j:I

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v1, ", albumWidth="

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    iget v1, p0, Lo5/a;->k:I

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v1, ", albumHeight="

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget v1, p0, Lo5/a;->l:I

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v1, ", coverType="

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    iget v1, p0, Lo5/a;->m:I

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v1, ", coverWidth="

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    iget v1, p0, Lo5/a;->n:I

    .line 142
    .line 143
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v1, ", coverHeight="

    .line 147
    .line 148
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    iget v1, p0, Lo5/a;->o:I

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const/16 v1, 0x7d

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    return-object v0
.end method

.method public u(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public v(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->e:I

    .line 2
    .line 3
    return-void
.end method

.method public w(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->o:I

    .line 2
    .line 3
    return-void
.end method

.method public x(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->m:I

    .line 2
    .line 3
    return-void
.end method

.method public y(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo5/a;->n:I

    .line 2
    .line 3
    return-void
.end method

.method public z(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo5/a;->c:Z

    .line 2
    .line 3
    return-void
.end method

.class public Lb8/a;
.super Ld8/b;
.source "SourceFile"

# interfaces
.implements Ld8/c;
.implements Ld8/a;


# instance fields
.field public a:B

.field public b:B

.field public c:Lb8/d;

.field public d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lb8/e;",
            ">;"
        }
    .end annotation
.end field

.field public e:[B

.field public f:S

.field public g:S

.field public h:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ld8/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    iput-byte v0, p0, Lb8/a;->a:B

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-byte v0, p0, Lb8/a;->b:B

    .line 9
    .line 10
    const/16 v1, 0x10

    .line 11
    .line 12
    const/4 v2, 0x4

    .line 13
    new-array v2, v2, [B

    .line 14
    .line 15
    fill-array-data v2, :array_0

    .line 16
    .line 17
    .line 18
    iput-object v2, p0, Lb8/a;->e:[B

    .line 19
    .line 20
    iput-short v1, p0, Lb8/a;->f:S

    .line 21
    .line 22
    iput-short v0, p0, Lb8/a;->g:S

    .line 23
    .line 24
    iput v0, p0, Lb8/a;->h:I

    .line 25
    .line 26
    return-void

    .line 27
    :array_0
    .array-data 1
        0x10t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lb8/a;->k()Lb8/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lb8/a;->l()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lb8/a;->h()B

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p1, v0}, Ld8/g;->h(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lb8/a;->i()B

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-virtual {p1, v0}, Ld8/g;->h(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lb8/a;->k()Lb8/d;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lb8/d;->getValue()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    long-to-int v1, v0

    .line 36
    int-to-byte v0, v1

    .line 37
    invoke-virtual {p1, v0}, Ld8/g;->h(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lb8/a;->l()Ljava/util/Set;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->toLong(Ljava/util/Collection;)J

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    long-to-int v1, v0

    .line 49
    int-to-byte v0, v1

    .line 50
    invoke-virtual {p1, v0}, Ld8/g;->h(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lb8/a;->j()[B

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lb8/a;->g()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 65
    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lb8/a;->f()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 80
    .line 81
    new-instance v0, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v1, "Invalid PFC flag(s): "

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lb8/a;->l()Ljava/util/Set;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p1

    .line 106
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 107
    .line 108
    new-instance v0, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v1, "Invalid PDU type: "

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lb8/a;->k()Lb8/d;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p1
.end method

.method public d(Ld8/d;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p1}, Ld8/d;->e()B

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    invoke-virtual {p0, v2}, Lb8/a;->p(B)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ld8/d;->e()B

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual {p0, v2}, Lb8/a;->q(B)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x5

    .line 18
    invoke-virtual {p0}, Lb8/a;->h()B

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-ne v2, v3, :cond_3

    .line 23
    .line 24
    invoke-virtual {p0}, Lb8/a;->i()B

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    invoke-virtual {p1}, Ld8/d;->e()B

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    int-to-long v2, v2

    .line 35
    const-class v4, Lb8/d;

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-static {v2, v3, v4, v5}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->valueOf(JLjava/lang/Class;Lcom/hierynomus/protocol/commons/EnumWithValue;)Lcom/hierynomus/protocol/commons/EnumWithValue;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lb8/d;

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, v2}, Lb8/a;->s(Lb8/d;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Ld8/d;->e()B

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    int-to-long v2, v2

    .line 54
    const-class v4, Lb8/e;

    .line 55
    .line 56
    invoke-static {v2, v3, v4}, Lcom/hierynomus/protocol/commons/EnumWithValue$EnumUtils;->toEnumSet(JLjava/lang/Class;)Ljava/util/EnumSet;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {p0, v2}, Lb8/a;->t(Ljava/util/Set;)V

    .line 61
    .line 62
    .line 63
    const/4 v2, 0x4

    .line 64
    new-array v2, v2, [B

    .line 65
    .line 66
    invoke-virtual {p1, v2}, Ld8/d;->i([B)V

    .line 67
    .line 68
    .line 69
    aget-byte v3, v2, v1

    .line 70
    .line 71
    const/16 v4, 0x10

    .line 72
    .line 73
    if-ne v3, v4, :cond_1

    .line 74
    .line 75
    aget-byte v3, v2, v0

    .line 76
    .line 77
    if-nez v3, :cond_0

    .line 78
    .line 79
    invoke-virtual {p0, v2}, Lb8/a;->r([B)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Ld8/d;->m()S

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-virtual {p0, v0}, Lb8/a;->o(S)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Ld8/d;->m()S

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    invoke-virtual {p0, v0}, Lb8/a;->m(S)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Ld8/d;->k()I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-virtual {p0, p1}, Lb8/a;->n(I)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 105
    .line 106
    aget-byte v2, v2, v0

    .line 107
    .line 108
    invoke-static {v2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    new-array v0, v0, [Ljava/lang/Object;

    .line 113
    .line 114
    aput-object v2, v0, v1

    .line 115
    .line 116
    const-string v1, "Floating-Point representation mismatch: %d"

    .line 117
    .line 118
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p1

    .line 126
    :cond_1
    new-instance p1, Ljava/io/IOException;

    .line 127
    .line 128
    aget-byte v2, v2, v1

    .line 129
    .line 130
    invoke-static {v2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    new-array v0, v0, [Ljava/lang/Object;

    .line 135
    .line 136
    aput-object v2, v0, v1

    .line 137
    .line 138
    const-string v1, "Integer and Character representation mismatch: %d"

    .line 139
    .line 140
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw p1

    .line 148
    :cond_2
    new-instance p1, Ljava/io/IOException;

    .line 149
    .line 150
    const-string v3, "PDU type invalid: %d"

    .line 151
    .line 152
    new-array v0, v0, [Ljava/lang/Object;

    .line 153
    .line 154
    aput-object v2, v0, v1

    .line 155
    .line 156
    invoke-static {v3, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw p1

    .line 164
    :cond_3
    new-instance p1, Ljava/io/IOException;

    .line 165
    .line 166
    invoke-virtual {p0}, Lb8/a;->h()B

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    invoke-static {v2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-virtual {p0}, Lb8/a;->i()B

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    invoke-static {v3}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    const/4 v4, 0x2

    .line 183
    new-array v4, v4, [Ljava/lang/Object;

    .line 184
    .line 185
    aput-object v2, v4, v1

    .line 186
    .line 187
    aput-object v3, v4, v0

    .line 188
    .line 189
    const-string v0, "Version mismatch: %d.%d != 5.0"

    .line 190
    .line 191
    invoke-static {v0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p1
.end method

.method public e()I
    .locals 1

    .line 1
    iget-short v0, p0, Lb8/a;->g:S

    .line 2
    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Lb8/a;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .line 1
    iget-short v0, p0, Lb8/a;->f:S

    .line 2
    .line 3
    return v0
.end method

.method public h()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lb8/a;->a:B

    .line 2
    .line 3
    return v0
.end method

.method public i()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lb8/a;->b:B

    .line 2
    .line 3
    return v0
.end method

.method public j()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/a;->e:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Lb8/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lb8/a;->c:Lb8/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lb8/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb8/a;->d:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public m(S)V
    .locals 0

    .line 1
    iput-short p1, p0, Lb8/a;->g:S

    .line 2
    .line 3
    return-void
.end method

.method public n(I)V
    .locals 0

    .line 1
    iput p1, p0, Lb8/a;->h:I

    .line 2
    .line 3
    return-void
.end method

.method public o(S)V
    .locals 0

    .line 1
    iput-short p1, p0, Lb8/a;->f:S

    .line 2
    .line 3
    return-void
.end method

.method public p(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lb8/a;->a:B

    .line 2
    .line 3
    return-void
.end method

.method public q(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lb8/a;->b:B

    .line 2
    .line 3
    return-void
.end method

.method public r([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb8/a;->e:[B

    .line 2
    .line 3
    return-void
.end method

.method public s(Lb8/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb8/a;->c:Lb8/d;

    .line 2
    .line 3
    return-void
.end method

.method public t(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lb8/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb8/a;->d:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.class public LLb/f;
.super LLb/h;
.source "SourceFile"


# static fields
.field public static final l:Lorg/slf4j/Logger;

.field public static final m:I = 0x64


# instance fields
.field public j:Lub/c;

.field public k:Lub/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/f;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/f;->l:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/m0;Ldb/F;Ljava/lang/String;Ldb/w;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-direct/range {p0 .. p5}, LLb/h;-><init>(LLb/m0;Ldb/F;Ljava/lang/String;Ldb/w;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final D()LLb/k;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, LLb/h;->j()Ldb/F;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/F;->X1()Ldb/G;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ldb/G;->k()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-interface {v0}, Ldb/G;->getURL()Ljava/net/URL;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const/16 v3, 0x2f

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(I)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    add-int/lit8 v2, v2, -0x1

    .line 34
    .line 35
    if-ne v3, v2, :cond_3

    .line 36
    .line 37
    const/16 v0, 0x5c

    .line 38
    .line 39
    invoke-virtual {v4, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    add-int/lit8 v2, v2, -0x1

    .line 48
    .line 49
    if-ne v0, v2, :cond_2

    .line 50
    .line 51
    invoke-virtual/range {p0 .. p0}, LLb/h;->p()LLb/m0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v2, Lub/b;

    .line 56
    .line 57
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-direct {v2, v3}, Lub/b;-><init>(Ldb/i;)V

    .line 62
    .line 63
    .line 64
    iput-object v2, v1, LLb/f;->k:Lub/b;

    .line 65
    .line 66
    :try_start_0
    new-instance v9, Lub/a;

    .line 67
    .line 68
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual/range {p0 .. p0}, LLb/h;->s()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-virtual/range {p0 .. p0}, LLb/h;->m()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-interface {v2}, Ldb/i;->V()I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-interface {v2}, Ldb/i;->u0()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    add-int/lit8 v8, v2, -0x64

    .line 97
    .line 98
    move-object v2, v9

    .line 99
    invoke-direct/range {v2 .. v8}, Lub/a;-><init>(Ldb/i;Ljava/lang/String;Ljava/lang/String;III)V

    .line 100
    .line 101
    .line 102
    iget-object v2, v1, LLb/f;->k:Lub/b;

    .line 103
    .line 104
    const/4 v3, 0x0

    .line 105
    new-array v4, v3, [LLb/B;

    .line 106
    .line 107
    invoke-virtual {v0, v9, v2, v4}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 108
    .line 109
    .line 110
    new-instance v2, Lub/c;

    .line 111
    .line 112
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 113
    .line 114
    .line 115
    move-result-object v11

    .line 116
    iget-object v4, v1, LLb/f;->k:Lub/b;

    .line 117
    .line 118
    invoke-virtual {v4}, Lub/b;->t1()I

    .line 119
    .line 120
    .line 121
    move-result v12

    .line 122
    iget-object v4, v1, LLb/f;->k:Lub/b;

    .line 123
    .line 124
    invoke-virtual {v4}, Lub/b;->s1()I

    .line 125
    .line 126
    .line 127
    move-result v13

    .line 128
    iget-object v4, v1, LLb/f;->k:Lub/b;

    .line 129
    .line 130
    invoke-virtual {v4}, Lub/b;->r1()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v14

    .line 134
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-interface {v4}, Ldb/i;->V()I

    .line 139
    .line 140
    .line 141
    move-result v15

    .line 142
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-interface {v0}, Ldb/i;->u0()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    add-int/lit8 v16, v0, -0x64

    .line 151
    .line 152
    move-object v10, v2

    .line 153
    invoke-direct/range {v10 .. v16}, Lub/c;-><init>(Ldb/i;IILjava/lang/String;II)V

    .line 154
    .line 155
    .line 156
    iput-object v2, v1, LLb/f;->j:Lub/c;
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 157
    .line 158
    iget-object v0, v1, LLb/f;->k:Lub/b;

    .line 159
    .line 160
    const/4 v2, 0x2

    .line 161
    invoke-virtual {v0, v2}, Lsb/b;->n1(B)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, v3}, LLb/h;->c(Z)LLb/k;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    if-nez v0, :cond_0

    .line 169
    .line 170
    invoke-virtual/range {p0 .. p0}, LLb/h;->e()V

    .line 171
    .line 172
    .line 173
    :cond_0
    return-object v0

    .line 174
    :catch_0
    move-exception v0

    .line 175
    iget-object v2, v1, LLb/f;->k:Lub/b;

    .line 176
    .line 177
    if-eqz v2, :cond_1

    .line 178
    .line 179
    invoke-virtual {v2}, Lpb/c;->n0()Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-eqz v2, :cond_1

    .line 184
    .line 185
    invoke-virtual {v0}, LLb/O;->c()I

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    const v3, -0x3ffffff1    # -2.0000036f

    .line 190
    .line 191
    .line 192
    if-ne v2, v3, :cond_1

    .line 193
    .line 194
    invoke-virtual/range {p0 .. p0}, LLb/h;->e()V

    .line 195
    .line 196
    .line 197
    const/4 v0, 0x0

    .line 198
    return-object v0

    .line 199
    :cond_1
    throw v0

    .line 200
    :cond_2
    new-instance v0, LLb/O;

    .line 201
    .line 202
    new-instance v2, Ljava/lang/StringBuilder;

    .line 203
    .line 204
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    const-string v3, " UNC must end with \'\\\'"

    .line 211
    .line 212
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-direct {v0, v2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    throw v0

    .line 223
    :cond_3
    new-instance v2, LLb/O;

    .line 224
    .line 225
    new-instance v3, Ljava/lang/StringBuilder;

    .line 226
    .line 227
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-interface {v0}, Ldb/G;->getURL()Ljava/net/URL;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    const-string v0, " directory must end with \'/\'"

    .line 238
    .line 239
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-direct {v2, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw v2
.end method

.method public f()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0}, LLb/h;->p()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LLb/f;->k:Lub/b;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Lqb/h;

    .line 10
    .line 11
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, LLb/f;->k:Lub/b;

    .line 16
    .line 17
    invoke-virtual {v3}, Lub/b;->t1()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-direct {v1, v2, v3}, Lqb/h;-><init>(Ldb/i;I)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Lqb/c;

    .line 25
    .line 26
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-direct {v2, v3}, Lqb/c;-><init>(Ldb/i;)V

    .line 31
    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    new-array v3, v3, [LLb/B;

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2, v3}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catch_0
    move-exception v0

    .line 41
    sget-object v1, LLb/f;->l:Lorg/slf4j/Logger;

    .line 42
    .line 43
    const-string v2, "SmbComFindClose2 failed"

    .line 44
    .line 45
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    :goto_0
    return-void
.end method

.method public g()Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/f;->j:Lub/c;

    .line 2
    .line 3
    iget-object v1, p0, LLb/f;->k:Lub/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Lub/b;->s1()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, LLb/f;->k:Lub/b;

    .line 10
    .line 11
    invoke-virtual {v2}, Lub/b;->r1()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0, v1, v2}, Lub/c;->g1(ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LLb/f;->k:Lub/b;

    .line 19
    .line 20
    invoke-virtual {v0}, Lsb/b;->reset()V

    .line 21
    .line 22
    .line 23
    const v0, -0x7ffffffa

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :try_start_0
    invoke-virtual {p0}, LLb/h;->p()LLb/m0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v3, p0, LLb/f;->j:Lub/c;

    .line 32
    .line 33
    iget-object v4, p0, LLb/f;->k:Lub/b;

    .line 34
    .line 35
    new-array v5, v1, [LLb/B;

    .line 36
    .line 37
    invoke-virtual {v2, v3, v4, v5}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 38
    .line 39
    .line 40
    iget-object v2, p0, LLb/f;->k:Lub/b;

    .line 41
    .line 42
    invoke-virtual {v2}, Lsb/b;->b1()I

    .line 43
    .line 44
    .line 45
    move-result v2
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    if-eq v2, v0, :cond_0

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    :cond_0
    return v1

    .line 50
    :catch_0
    move-exception v2

    .line 51
    invoke-virtual {v2}, LLb/O;->c()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-ne v3, v0, :cond_1

    .line 56
    .line 57
    sget-object v0, LLb/f;->l:Lorg/slf4j/Logger;

    .line 58
    .line 59
    const-string v3, "No more entries"

    .line 60
    .line 61
    invoke-interface {v0, v3, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    return v1

    .line 65
    :cond_1
    throw v2
.end method

.method public k()[LLb/k;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/f;->k:Lub/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lsb/b;->a1()[LLb/k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/f;->k:Lub/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lub/b;->u1()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

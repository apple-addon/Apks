.class public Lwb/f;
.super Lvb/d;
.source "SourceFile"

# interfaces
.implements Llb/j;


# static fields
.field public static final R4:Lorg/slf4j/Logger;


# instance fields
.field public C2:J

.field public I2:J

.field public final I4:Ljava/lang/String;

.field public V2:J

.field public V3:I

.field public b4:[B

.field public h3:J

.field public h4:[Lwb/b;

.field public p2:B

.field public q2:B

.field public q3:J

.field public x2:I

.field public y2:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lwb/f;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lwb/f;->R4:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    const/16 p1, 0x10

    .line 5
    .line 6
    new-array p1, p1, [B

    .line 7
    .line 8
    iput-object p1, p0, Lwb/f;->b4:[B

    .line 9
    .line 10
    iput-object p2, p0, Lwb/f;->I4:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public static b1([B)Lwb/b;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method


# virtual methods
.method public M0([BI)I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x59

    .line 6
    .line 7
    if-ne v0, v1, :cond_5

    .line 8
    .line 9
    add-int/lit8 v0, p2, 0x2

    .line 10
    .line 11
    aget-byte v0, p1, v0

    .line 12
    .line 13
    iput-byte v0, p0, Lwb/f;->p2:B

    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x3

    .line 16
    .line 17
    aget-byte v0, p1, v0

    .line 18
    .line 19
    iput-byte v0, p0, Lwb/f;->q2:B

    .line 20
    .line 21
    add-int/lit8 v0, p2, 0x4

    .line 22
    .line 23
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iput v0, p0, Lwb/f;->x2:I

    .line 28
    .line 29
    add-int/lit8 v0, p2, 0x8

    .line 30
    .line 31
    invoke-static {p1, v0}, LFb/a;->d([BI)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    iput-wide v0, p0, Lwb/f;->y2:J

    .line 36
    .line 37
    add-int/lit8 v0, p2, 0x10

    .line 38
    .line 39
    invoke-static {p1, v0}, LFb/a;->d([BI)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    iput-wide v0, p0, Lwb/f;->C2:J

    .line 44
    .line 45
    add-int/lit8 v0, p2, 0x18

    .line 46
    .line 47
    invoke-static {p1, v0}, LFb/a;->d([BI)J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    iput-wide v0, p0, Lwb/f;->I2:J

    .line 52
    .line 53
    add-int/lit8 v0, p2, 0x20

    .line 54
    .line 55
    invoke-static {p1, v0}, LFb/a;->d([BI)J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    iput-wide v0, p0, Lwb/f;->V2:J

    .line 60
    .line 61
    add-int/lit8 v0, p2, 0x28

    .line 62
    .line 63
    invoke-static {p1, v0}, LFb/a;->c([BI)J

    .line 64
    .line 65
    .line 66
    move-result-wide v0

    .line 67
    iput-wide v0, p0, Lwb/f;->h3:J

    .line 68
    .line 69
    add-int/lit8 v0, p2, 0x30

    .line 70
    .line 71
    invoke-static {p1, v0}, LFb/a;->c([BI)J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    iput-wide v0, p0, Lwb/f;->q3:J

    .line 76
    .line 77
    add-int/lit8 v0, p2, 0x38

    .line 78
    .line 79
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput v0, p0, Lwb/f;->V3:I

    .line 84
    .line 85
    add-int/lit8 v0, p2, 0x40

    .line 86
    .line 87
    iget-object v1, p0, Lwb/f;->b4:[B

    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    const/16 v3, 0x10

    .line 91
    .line 92
    invoke-static {p1, v0, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 93
    .line 94
    .line 95
    add-int/lit8 v0, p2, 0x50

    .line 96
    .line 97
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    add-int/lit8 v1, p2, 0x54

    .line 102
    .line 103
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    add-int/lit8 v3, p2, 0x58

    .line 108
    .line 109
    if-lez v0, :cond_3

    .line 110
    .line 111
    if-lez v1, :cond_3

    .line 112
    .line 113
    new-instance v1, Ljava/util/LinkedList;

    .line 114
    .line 115
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    add-int/2addr v4, v0

    .line 123
    :cond_0
    invoke-static {p1, v4}, LFb/a;->b([BI)I

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    add-int/lit8 v5, v4, 0x4

    .line 128
    .line 129
    invoke-static {p1, v5}, LFb/a;->a([BI)I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    add-int/lit8 v6, v4, 0x6

    .line 134
    .line 135
    invoke-static {p1, v6}, LFb/a;->a([BI)I

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    add-int/lit8 v7, v4, 0xa

    .line 140
    .line 141
    invoke-static {p1, v7}, LFb/a;->a([BI)I

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    add-int/lit8 v8, v4, 0xc

    .line 146
    .line 147
    invoke-static {p1, v8}, LFb/a;->b([BI)I

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    add-int/lit8 v9, v4, 0x10

    .line 152
    .line 153
    new-array v10, v6, [B

    .line 154
    .line 155
    add-int/2addr v5, v4

    .line 156
    invoke-static {p1, v5, v10, v2, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 157
    .line 158
    .line 159
    add-int/2addr v5, v6

    .line 160
    invoke-static {v9, v5}, Ljava/lang/Math;->max(II)I

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    invoke-static {v10}, Lwb/f;->b1([B)Lwb/b;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    if-eqz v6, :cond_1

    .line 169
    .line 170
    add-int v9, v4, v7

    .line 171
    .line 172
    invoke-interface {v6, p1, v9, v8}, Ldb/k;->g([BII)I

    .line 173
    .line 174
    .line 175
    invoke-interface {v1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    :cond_1
    add-int/2addr v7, v4

    .line 179
    add-int/2addr v7, v8

    .line 180
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    if-lez v0, :cond_2

    .line 185
    .line 186
    add-int/2addr v4, v0

    .line 187
    :cond_2
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-gtz v0, :cond_0

    .line 192
    .line 193
    new-array p1, v2, [Lwb/b;

    .line 194
    .line 195
    invoke-interface {v1, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    check-cast p1, [Lwb/b;

    .line 200
    .line 201
    iput-object p1, p0, Lwb/f;->h4:[Lwb/b;

    .line 202
    .line 203
    :cond_3
    sget-object p1, Lwb/f;->R4:Lorg/slf4j/Logger;

    .line 204
    .line 205
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_4

    .line 210
    .line 211
    new-instance v0, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 214
    .line 215
    .line 216
    const-string v1, "Opened "

    .line 217
    .line 218
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    iget-object v1, p0, Lwb/f;->I4:Ljava/lang/String;

    .line 222
    .line 223
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    const-string v1, ": "

    .line 227
    .line 228
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    iget-object v1, p0, Lwb/f;->b4:[B

    .line 232
    .line 233
    invoke-static {v1}, LNb/e;->e([B)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :cond_4
    sub-int/2addr v3, p2

    .line 248
    return v3

    .line 249
    :cond_5
    new-instance p1, Llb/h;

    .line 250
    .line 251
    const-string p2, "Structure size is not 89"

    .line 252
    .line 253
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    throw p1
.end method

.method public V(Llb/c;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lvb/d;->n0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    instance-of v0, p1, Lvb/a;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Lvb/a;

    .line 13
    .line 14
    iget-object v1, p0, Lwb/f;->b4:[B

    .line 15
    .line 16
    invoke-interface {v0, v1}, Lvb/a;->t([B)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-super {p0, p1}, Lvb/d;->V(Llb/c;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final c1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/f;->h3:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final d1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/f;->V2:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e1()I
    .locals 1

    .line 1
    iget v0, p0, Lwb/f;->x2:I

    .line 2
    .line 3
    return v0
.end method

.method public final f()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lwb/f;->g1()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public f1()[Lwb/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lwb/f;->h4:[Lwb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/f;->y2:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getAttributes()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lwb/f;->i1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final getSize()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lwb/f;->h1()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final h1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/f;->q3:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final i()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/f;->I2:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final i1()I
    .locals 1

    .line 1
    iget v0, p0, Lwb/f;->V3:I

    .line 2
    .line 3
    return v0
.end method

.method public final j1()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lwb/f;->b4:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public final k1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lwb/f;->I4:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l1()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lwb/f;->q2:B

    .line 2
    .line 3
    return v0
.end method

.method public final m1()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lwb/f;->p2:B

    .line 2
    .line 3
    return v0
.end method

.method public final v()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lwb/f;->C2:J

    .line 2
    .line 3
    return-wide v0
.end method

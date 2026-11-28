.class public final Lcom/google/protobuf/p$h;
.super Lcom/google/protobuf/I$e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/p$h$b;,
        Lcom/google/protobuf/p$h$d;,
        Lcom/google/protobuf/p$h$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$e<",
        "Lcom/google/protobuf/p$h;",
        ">;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J

.field public static final x:Lcom/google/protobuf/p$h;

.field public static final y:Lcom/google/protobuf/p$h$a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field public b:I

.field public c:I

.field public d:Z

.field public e:I

.field public f:Z

.field public g:Z

.field public h:Z

.field public j:Z

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$s;",
            ">;"
        }
    .end annotation
.end field

.field public l:B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/p$h;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/protobuf/p$h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/p$h$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/google/protobuf/c;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/google/protobuf/p$h;->y:Lcom/google/protobuf/p$h$a;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/google/protobuf/p$h;->d:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/google/protobuf/p$h;->f:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/google/protobuf/p$h;->g:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/google/protobuf/p$h;->h:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/google/protobuf/p$h;->j:Z

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    iput-byte v1, p0, Lcom/google/protobuf/p$h;->l:B

    .line 17
    .line 18
    iput v0, p0, Lcom/google/protobuf/p$h;->c:I

    .line 19
    .line 20
    iput v0, p0, Lcom/google/protobuf/p$h;->e:I

    .line 21
    .line 22
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$h;->b:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$h;->b:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final d()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$h;->b:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$h;->b:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_3

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lcom/google/protobuf/p$h;

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    invoke-super {p0, p1}, Lcom/google/protobuf/a;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_1
    check-cast p1, Lcom/google/protobuf/p$h;

    .line 16
    .line 17
    iget v1, p0, Lcom/google/protobuf/p$h;->b:I

    .line 18
    .line 19
    and-int/lit8 v2, v1, 0x1

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    move v2, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_2
    move v2, v3

    .line 27
    :goto_0
    iget v4, p1, Lcom/google/protobuf/p$h;->b:I

    .line 28
    .line 29
    and-int/2addr v4, v0

    .line 30
    if-eqz v4, :cond_3

    .line 31
    .line 32
    move v4, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_3
    move v4, v3

    .line 35
    :goto_1
    if-eq v2, v4, :cond_4

    .line 36
    .line 37
    goto/16 :goto_2

    .line 38
    .line 39
    :cond_4
    and-int/2addr v1, v0

    .line 40
    if-eqz v1, :cond_5

    .line 41
    .line 42
    iget v1, p0, Lcom/google/protobuf/p$h;->c:I

    .line 43
    .line 44
    iget v2, p1, Lcom/google/protobuf/p$h;->c:I

    .line 45
    .line 46
    if-eq v1, v2, :cond_5

    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_5
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->e()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->e()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eq v1, v2, :cond_6

    .line 59
    .line 60
    goto/16 :goto_2

    .line 61
    .line 62
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->e()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_7

    .line 67
    .line 68
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->d:Z

    .line 69
    .line 70
    iget-boolean v2, p1, Lcom/google/protobuf/p$h;->d:Z

    .line 71
    .line 72
    if-eq v1, v2, :cond_7

    .line 73
    .line 74
    goto/16 :goto_2

    .line 75
    .line 76
    :cond_7
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->c()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->c()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eq v1, v2, :cond_8

    .line 85
    .line 86
    goto/16 :goto_2

    .line 87
    .line 88
    :cond_8
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->c()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_9

    .line 93
    .line 94
    iget v1, p0, Lcom/google/protobuf/p$h;->e:I

    .line 95
    .line 96
    iget v2, p1, Lcom/google/protobuf/p$h;->e:I

    .line 97
    .line 98
    if-eq v1, v2, :cond_9

    .line 99
    .line 100
    goto/16 :goto_2

    .line 101
    .line 102
    :cond_9
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->d()Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->d()Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eq v1, v2, :cond_a

    .line 111
    .line 112
    goto/16 :goto_2

    .line 113
    .line 114
    :cond_a
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->d()Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_b

    .line 119
    .line 120
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->f:Z

    .line 121
    .line 122
    iget-boolean v2, p1, Lcom/google/protobuf/p$h;->f:Z

    .line 123
    .line 124
    if-eq v1, v2, :cond_b

    .line 125
    .line 126
    goto/16 :goto_2

    .line 127
    .line 128
    :cond_b
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->f()Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->f()Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-eq v1, v2, :cond_c

    .line 137
    .line 138
    goto/16 :goto_2

    .line 139
    .line 140
    :cond_c
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->f()Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-eqz v1, :cond_d

    .line 145
    .line 146
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->g:Z

    .line 147
    .line 148
    iget-boolean v2, p1, Lcom/google/protobuf/p$h;->g:Z

    .line 149
    .line 150
    if-eq v1, v2, :cond_d

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_d
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->b()Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->b()Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eq v1, v2, :cond_e

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_e
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->b()Z

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    if-eqz v1, :cond_f

    .line 169
    .line 170
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->h:Z

    .line 171
    .line 172
    iget-boolean v2, p1, Lcom/google/protobuf/p$h;->h:Z

    .line 173
    .line 174
    if-eq v1, v2, :cond_f

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_f
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->g()Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    invoke-virtual {p1}, Lcom/google/protobuf/p$h;->g()Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-eq v1, v2, :cond_10

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_10
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->g()Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-eqz v1, :cond_11

    .line 193
    .line 194
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->j:Z

    .line 195
    .line 196
    iget-boolean v2, p1, Lcom/google/protobuf/p$h;->j:Z

    .line 197
    .line 198
    if-eq v1, v2, :cond_11

    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_11
    iget-object v1, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 202
    .line 203
    iget-object v2, p1, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 204
    .line 205
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    if-nez v1, :cond_12

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_12
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 213
    .line 214
    iget-object v2, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 215
    .line 216
    invoke-virtual {v1, v2}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    if-nez v1, :cond_13

    .line 221
    .line 222
    goto :goto_2

    .line 223
    :cond_13
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 224
    .line 225
    invoke-virtual {p0}, Lcom/google/protobuf/D;->g()Ljava/util/Map;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    iget-object p1, p1, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 230
    .line 231
    invoke-virtual {p1}, Lcom/google/protobuf/D;->g()Ljava/util/Map;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-interface {p0, p1}, Ljava/util/Map;->equals(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result p0

    .line 239
    if-nez p0, :cond_14

    .line 240
    .line 241
    :goto_2
    return v3

    .line 242
    :cond_14
    :goto_3
    return v0
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$h;->b:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final g()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$h;->b:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x40

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    return-object p0
.end method

.method public final getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/google/protobuf/p$h;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/protobuf/p$h;->y:Lcom/google/protobuf/p$h$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSerializedSize()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Lcom/google/protobuf/p$h;->b:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    and-int/2addr v0, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget v0, p0, Lcom/google/protobuf/p$h;->c:I

    .line 15
    .line 16
    invoke-static {v1, v0}, Lcom/google/protobuf/k;->f(II)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move v0, v2

    .line 22
    :goto_0
    iget v1, p0, Lcom/google/protobuf/p$h;->b:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-static {v3}, Lcom/google/protobuf/k;->b(I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    add-int/2addr v0, v1

    .line 33
    :cond_2
    iget v1, p0, Lcom/google/protobuf/p$h;->b:I

    .line 34
    .line 35
    and-int/lit8 v1, v1, 0x20

    .line 36
    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    add-int/2addr v0, v1

    .line 45
    :cond_3
    iget v1, p0, Lcom/google/protobuf/p$h;->b:I

    .line 46
    .line 47
    and-int/lit8 v1, v1, 0x8

    .line 48
    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    const/4 v1, 0x5

    .line 52
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    add-int/2addr v0, v1

    .line 57
    :cond_4
    iget v1, p0, Lcom/google/protobuf/p$h;->b:I

    .line 58
    .line 59
    and-int/lit8 v1, v1, 0x4

    .line 60
    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    const/4 v1, 0x6

    .line 64
    iget v3, p0, Lcom/google/protobuf/p$h;->e:I

    .line 65
    .line 66
    invoke-static {v1, v3}, Lcom/google/protobuf/k;->f(II)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    add-int/2addr v0, v1

    .line 71
    :cond_5
    iget v1, p0, Lcom/google/protobuf/p$h;->b:I

    .line 72
    .line 73
    and-int/lit8 v1, v1, 0x40

    .line 74
    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    const/16 v1, 0xa

    .line 78
    .line 79
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-int/2addr v0, v1

    .line 84
    :cond_6
    iget v1, p0, Lcom/google/protobuf/p$h;->b:I

    .line 85
    .line 86
    and-int/lit8 v1, v1, 0x10

    .line 87
    .line 88
    if-eqz v1, :cond_7

    .line 89
    .line 90
    const/16 v1, 0xf

    .line 91
    .line 92
    invoke-static {v1}, Lcom/google/protobuf/k;->b(I)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    add-int/2addr v0, v1

    .line 97
    :cond_7
    :goto_1
    iget-object v1, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 98
    .line 99
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-ge v2, v1, :cond_8

    .line 104
    .line 105
    iget-object v1, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 106
    .line 107
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Lcom/google/protobuf/g0;

    .line 112
    .line 113
    const/16 v3, 0x3e7

    .line 114
    .line 115
    invoke-static {v3, v1}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    add-int/2addr v0, v1

    .line 120
    add-int/lit8 v2, v2, 0x1

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_8
    iget-object v1, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 124
    .line 125
    invoke-virtual {v1}, Lcom/google/protobuf/D;->k()I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    add-int/2addr v1, v0

    .line 130
    iget-object v0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    add-int/2addr v0, v1

    .line 137
    iput v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 138
    .line 139
    return v0
.end method

.method public final getUnknownFields()Lcom/google/protobuf/M0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Lcom/google/protobuf/p$h$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/google/protobuf/p$h$b;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/protobuf/p$h$b;-><init>()V

    .line 8
    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Lcom/google/protobuf/p$h$b;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/google/protobuf/p$h$b;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lcom/google/protobuf/p$h$b;->m(Lcom/google/protobuf/p$h;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    sget-object v0, Lcom/google/protobuf/p;->C:Lcom/google/protobuf/q$b;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    add-int/lit16 v0, v0, 0x30b

    .line 13
    .line 14
    iget v1, p0, Lcom/google/protobuf/p$h;->b:I

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    and-int/2addr v1, v2

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    move v1, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v1, 0x0

    .line 23
    :goto_0
    const/16 v3, 0x35

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    const/16 v1, 0x25

    .line 28
    .line 29
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget v1, p0, Lcom/google/protobuf/p$h;->c:I

    .line 34
    .line 35
    add-int/2addr v0, v1

    .line 36
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->e()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    const/16 v1, 0x25

    .line 43
    .line 44
    const/4 v2, 0x2

    .line 45
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->d:Z

    .line 50
    .line 51
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    add-int/2addr v0, v1

    .line 56
    :cond_3
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->c()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_4

    .line 61
    .line 62
    const/16 v1, 0x25

    .line 63
    .line 64
    const/4 v2, 0x6

    .line 65
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iget v1, p0, Lcom/google/protobuf/p$h;->e:I

    .line 70
    .line 71
    add-int/2addr v0, v1

    .line 72
    :cond_4
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->d()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_5

    .line 77
    .line 78
    const/16 v1, 0x25

    .line 79
    .line 80
    const/4 v2, 0x5

    .line 81
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->f:Z

    .line 86
    .line 87
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    add-int/2addr v0, v1

    .line 92
    :cond_5
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->f()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_6

    .line 97
    .line 98
    const/16 v1, 0x25

    .line 99
    .line 100
    const/16 v2, 0xf

    .line 101
    .line 102
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->g:Z

    .line 107
    .line 108
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    add-int/2addr v0, v1

    .line 113
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->b()Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_7

    .line 118
    .line 119
    const/16 v1, 0x25

    .line 120
    .line 121
    const/4 v2, 0x3

    .line 122
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->h:Z

    .line 127
    .line 128
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    add-int/2addr v0, v1

    .line 133
    :cond_7
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->g()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_8

    .line 138
    .line 139
    const/16 v1, 0x25

    .line 140
    .line 141
    const/16 v2, 0xa

    .line 142
    .line 143
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    iget-boolean v1, p0, Lcom/google/protobuf/p$h;->j:Z

    .line 148
    .line 149
    invoke-static {v1}, Lcom/google/protobuf/K;->b(Z)I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    add-int/2addr v0, v1

    .line 154
    :cond_8
    iget-object v1, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 155
    .line 156
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-lez v1, :cond_9

    .line 161
    .line 162
    const/16 v1, 0x25

    .line 163
    .line 164
    const/16 v2, 0x3e7

    .line 165
    .line 166
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    iget-object v1, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 171
    .line 172
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    add-int/2addr v0, v1

    .line 177
    :cond_9
    iget-object v1, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 178
    .line 179
    invoke-virtual {v1}, Lcom/google/protobuf/D;->g()Ljava/util/Map;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-static {v0, v1}, Lcom/google/protobuf/a;->hashFields(ILjava/util/Map;)I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    mul-int/lit8 v0, v0, 0x1d

    .line 188
    .line 189
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 190
    .line 191
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    add-int/2addr v1, v0

    .line 196
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 197
    .line 198
    return v1
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->D:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$h;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$h$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 4

    .line 1
    iget-byte v0, p0, Lcom/google/protobuf/p$h;->l:B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    move v0, v2

    .line 12
    :goto_0
    iget-object v3, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-ge v0, v3, :cond_3

    .line 19
    .line 20
    iget-object v3, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/google/protobuf/p$s;

    .line 27
    .line 28
    invoke-virtual {v3}, Lcom/google/protobuf/p$s;->isInitialized()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_2

    .line 33
    .line 34
    iput-byte v2, p0, Lcom/google/protobuf/p$h;->l:B

    .line 35
    .line 36
    return v2

    .line 37
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    iget-object v0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/google/protobuf/D;->m()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_4

    .line 47
    .line 48
    iput-byte v2, p0, Lcom/google/protobuf/p$h;->l:B

    .line 49
    .line 50
    return v2

    .line 51
    :cond_4
    iput-byte v1, p0, Lcom/google/protobuf/p$h;->l:B

    .line 52
    .line 53
    return v1
.end method

.method public final newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->h()Lcom/google/protobuf/p$h$b;

    move-result-object p0

    return-object p0
.end method

.method public final newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    new-instance p0, Lcom/google/protobuf/p$h$b;

    .line 4
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Lcom/google/protobuf/p$h$b;->c:I

    .line 6
    iput p1, p0, Lcom/google/protobuf/p$h$b;->e:I

    .line 7
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/google/protobuf/p$h$b;->k:Ljava/util/List;

    return-object p0
.end method

.method public final newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$h;->x:Lcom/google/protobuf/p$h;

    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->h()Lcom/google/protobuf/p$h$b;

    move-result-object p0

    return-object p0
.end method

.method public final newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/google/protobuf/p$h;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/p$h;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->h()Lcom/google/protobuf/p$h$b;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$h;->h()Lcom/google/protobuf/p$h$b;

    move-result-object p0

    return-object p0
.end method

.method public final writeTo(Lcom/google/protobuf/k;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/D;->p()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/util/Map$Entry;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v2

    .line 22
    :goto_0
    iget v3, p0, Lcom/google/protobuf/p$h;->b:I

    .line 23
    .line 24
    const/4 v4, 0x1

    .line 25
    and-int/2addr v3, v4

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    iget v3, p0, Lcom/google/protobuf/p$h;->c:I

    .line 29
    .line 30
    invoke-virtual {p1, v4, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget v3, p0, Lcom/google/protobuf/p$h;->b:I

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    and-int/2addr v3, v4

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    iget-boolean v3, p0, Lcom/google/protobuf/p$h;->d:Z

    .line 40
    .line 41
    invoke-virtual {p1, v4, v3}, Lcom/google/protobuf/k;->x(IZ)V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget v3, p0, Lcom/google/protobuf/p$h;->b:I

    .line 45
    .line 46
    and-int/lit8 v3, v3, 0x20

    .line 47
    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    const/4 v3, 0x3

    .line 51
    iget-boolean v4, p0, Lcom/google/protobuf/p$h;->h:Z

    .line 52
    .line 53
    invoke-virtual {p1, v3, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 54
    .line 55
    .line 56
    :cond_3
    iget v3, p0, Lcom/google/protobuf/p$h;->b:I

    .line 57
    .line 58
    and-int/lit8 v3, v3, 0x8

    .line 59
    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    const/4 v3, 0x5

    .line 63
    iget-boolean v4, p0, Lcom/google/protobuf/p$h;->f:Z

    .line 64
    .line 65
    invoke-virtual {p1, v3, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 66
    .line 67
    .line 68
    :cond_4
    iget v3, p0, Lcom/google/protobuf/p$h;->b:I

    .line 69
    .line 70
    and-int/lit8 v3, v3, 0x4

    .line 71
    .line 72
    if-eqz v3, :cond_5

    .line 73
    .line 74
    iget v3, p0, Lcom/google/protobuf/p$h;->e:I

    .line 75
    .line 76
    const/4 v4, 0x6

    .line 77
    invoke-virtual {p1, v4, v3}, Lcom/google/protobuf/k;->H(II)V

    .line 78
    .line 79
    .line 80
    :cond_5
    iget v3, p0, Lcom/google/protobuf/p$h;->b:I

    .line 81
    .line 82
    and-int/lit8 v3, v3, 0x40

    .line 83
    .line 84
    if-eqz v3, :cond_6

    .line 85
    .line 86
    const/16 v3, 0xa

    .line 87
    .line 88
    iget-boolean v4, p0, Lcom/google/protobuf/p$h;->j:Z

    .line 89
    .line 90
    invoke-virtual {p1, v3, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 91
    .line 92
    .line 93
    :cond_6
    iget v3, p0, Lcom/google/protobuf/p$h;->b:I

    .line 94
    .line 95
    and-int/lit8 v3, v3, 0x10

    .line 96
    .line 97
    if-eqz v3, :cond_7

    .line 98
    .line 99
    const/16 v3, 0xf

    .line 100
    .line 101
    iget-boolean v4, p0, Lcom/google/protobuf/p$h;->g:Z

    .line 102
    .line 103
    invoke-virtual {p1, v3, v4}, Lcom/google/protobuf/k;->x(IZ)V

    .line 104
    .line 105
    .line 106
    :cond_7
    const/4 v3, 0x0

    .line 107
    :goto_1
    iget-object v4, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 108
    .line 109
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-ge v3, v4, :cond_8

    .line 114
    .line 115
    iget-object v4, p0, Lcom/google/protobuf/p$h;->k:Ljava/util/List;

    .line 116
    .line 117
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    check-cast v4, Lcom/google/protobuf/g0;

    .line 122
    .line 123
    const/16 v5, 0x3e7

    .line 124
    .line 125
    invoke-virtual {p1, v5, v4}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 126
    .line 127
    .line 128
    add-int/lit8 v3, v3, 0x1

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_8
    :goto_2
    if-eqz v1, :cond_a

    .line 132
    .line 133
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    check-cast v3, Lcom/google/protobuf/q$g;

    .line 138
    .line 139
    iget-object v3, v3, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 140
    .line 141
    iget v3, v3, Lcom/google/protobuf/p$g;->c:I

    .line 142
    .line 143
    const/high16 v4, 0x20000000

    .line 144
    .line 145
    if-ge v3, v4, :cond_a

    .line 146
    .line 147
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Lcom/google/protobuf/q$g;

    .line 152
    .line 153
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-static {v3, v1, p1}, Lcom/google/protobuf/D;->w(Lcom/google/protobuf/D$c;Ljava/lang/Object;Lcom/google/protobuf/k;)V

    .line 158
    .line 159
    .line 160
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-eqz v1, :cond_9

    .line 165
    .line 166
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    check-cast v1, Ljava/util/Map$Entry;

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_9
    move-object v1, v2

    .line 174
    goto :goto_2

    .line 175
    :cond_a
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 176
    .line 177
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

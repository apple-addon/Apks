.class public final Lcom/google/protobuf/p$i;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/p$i$b;
    }
.end annotation


# static fields
.field public static final L:Lcom/google/protobuf/p$i;

.field public static final M:Lcom/google/protobuf/p$i$a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final serialVersionUID:J


# instance fields
.field public H:B

.field public a:I

.field public volatile b:Ljava/io/Serializable;

.field public volatile c:Ljava/io/Serializable;

.field public d:Lcom/google/protobuf/Q;

.field public e:Lcom/google/protobuf/K$g;

.field public f:Lcom/google/protobuf/K$g;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$a;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$b;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$p;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$g;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/google/protobuf/p$j;

.field public x:Lcom/google/protobuf/p$r;

.field public volatile y:Ljava/io/Serializable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/p$i;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/protobuf/p$i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/protobuf/p$i;->L:Lcom/google/protobuf/p$i;

    .line 7
    .line 8
    new-instance v0, Lcom/google/protobuf/p$i$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/google/protobuf/c;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/google/protobuf/p$i;->M:Lcom/google/protobuf/p$i$a;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/protobuf/p$i;->b:Ljava/io/Serializable;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/protobuf/p$i;->c:Ljava/io/Serializable;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/protobuf/p$i;->y:Ljava/io/Serializable;

    .line 11
    .line 12
    const/4 v1, -0x1

    .line 13
    iput-byte v1, p0, Lcom/google/protobuf/p$i;->H:B

    .line 14
    .line 15
    iput-object v0, p0, Lcom/google/protobuf/p$i;->b:Ljava/io/Serializable;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/google/protobuf/p$i;->c:Ljava/io/Serializable;

    .line 18
    .line 19
    sget-object v1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 20
    .line 21
    iput-object v1, p0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 22
    .line 23
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iput-object v1, p0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 28
    .line 29
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 34
    .line 35
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 36
    .line 37
    iput-object v1, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 38
    .line 39
    iput-object v1, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 40
    .line 41
    iput-object v1, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 42
    .line 43
    iput-object v1, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/google/protobuf/p$i;->y:Ljava/io/Serializable;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/p$j;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/p$i;->l:Lcom/google/protobuf/p$j;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/google/protobuf/p$j;->a0:Lcom/google/protobuf/p$j;

    .line 6
    .line 7
    :cond_0
    return-object p0
.end method

.method public final b()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$i;->c:Ljava/io/Serializable;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/google/protobuf/p$i;->c:Ljava/io/Serializable;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public final c()Lcom/google/protobuf/p$r;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/p$i;->x:Lcom/google/protobuf/p$r;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lcom/google/protobuf/p$r;->c:Lcom/google/protobuf/p$r;

    .line 6
    .line 7
    :cond_0
    return-object p0
.end method

.method public final d()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$i;->y:Ljava/io/Serializable;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/google/protobuf/p$i;->y:Ljava/io/Serializable;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$i;->a:I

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
    instance-of v1, p1, Lcom/google/protobuf/p$i;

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
    check-cast p1, Lcom/google/protobuf/p$i;

    .line 16
    .line 17
    iget v1, p0, Lcom/google/protobuf/p$i;->a:I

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
    iget v4, p1, Lcom/google/protobuf/p$i;->a:I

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->getName()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->getName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    goto/16 :goto_2

    .line 57
    .line 58
    :cond_5
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->e()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->e()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eq v1, v2, :cond_6

    .line 67
    .line 68
    goto/16 :goto_2

    .line 69
    .line 70
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->e()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_7

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->b()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->b()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-nez v1, :cond_7

    .line 89
    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :cond_7
    iget-object v1, p0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 93
    .line 94
    iget-object v2, p1, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 95
    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-nez v1, :cond_8

    .line 101
    .line 102
    goto/16 :goto_2

    .line 103
    .line 104
    :cond_8
    iget-object v1, p0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 105
    .line 106
    iget-object v2, p1, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 107
    .line 108
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-nez v1, :cond_9

    .line 113
    .line 114
    goto/16 :goto_2

    .line 115
    .line 116
    :cond_9
    iget-object v1, p0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 117
    .line 118
    iget-object v2, p1, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 119
    .line 120
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-nez v1, :cond_a

    .line 125
    .line 126
    goto/16 :goto_2

    .line 127
    .line 128
    :cond_a
    iget-object v1, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 129
    .line 130
    iget-object v2, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 131
    .line 132
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_b

    .line 137
    .line 138
    goto/16 :goto_2

    .line 139
    .line 140
    :cond_b
    iget-object v1, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 141
    .line 142
    iget-object v2, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 143
    .line 144
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-nez v1, :cond_c

    .line 149
    .line 150
    goto/16 :goto_2

    .line 151
    .line 152
    :cond_c
    iget-object v1, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 153
    .line 154
    iget-object v2, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 155
    .line 156
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-nez v1, :cond_d

    .line 161
    .line 162
    goto/16 :goto_2

    .line 163
    .line 164
    :cond_d
    iget-object v1, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 165
    .line 166
    iget-object v2, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 167
    .line 168
    invoke-interface {v1, v2}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-nez v1, :cond_e

    .line 173
    .line 174
    goto/16 :goto_2

    .line 175
    .line 176
    :cond_e
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->hasOptions()Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->hasOptions()Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-eq v1, v2, :cond_f

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_f
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->hasOptions()Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-eqz v1, :cond_10

    .line 192
    .line 193
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->a()Lcom/google/protobuf/p$j;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->a()Lcom/google/protobuf/p$j;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    invoke-virtual {v1, v2}, Lcom/google/protobuf/p$j;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    if-nez v1, :cond_10

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_10
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->f()Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->f()Z

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    if-eq v1, v2, :cond_11

    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_11
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->f()Z

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    if-eqz v1, :cond_12

    .line 224
    .line 225
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->c()Lcom/google/protobuf/p$r;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->c()Lcom/google/protobuf/p$r;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {v1, v2}, Lcom/google/protobuf/p$r;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    if-nez v1, :cond_12

    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_12
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->g()Z

    .line 241
    .line 242
    .line 243
    move-result v1

    .line 244
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->g()Z

    .line 245
    .line 246
    .line 247
    move-result v2

    .line 248
    if-eq v1, v2, :cond_13

    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_13
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->g()Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-eqz v1, :cond_14

    .line 256
    .line 257
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->d()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->d()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    if-nez v1, :cond_14

    .line 270
    .line 271
    goto :goto_2

    .line 272
    :cond_14
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 273
    .line 274
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 275
    .line 276
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->equals(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result p0

    .line 280
    if-nez p0, :cond_15

    .line 281
    .line 282
    :goto_2
    return v3

    .line 283
    :cond_15
    :goto_3
    return v0
.end method

.method public final f()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$i;->a:I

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

.method public final g()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$i;->a:I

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

.method public final getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$i;->L:Lcom/google/protobuf/p$i;

    return-object p0
.end method

.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$i;->L:Lcom/google/protobuf/p$i;

    return-object p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$i;->b:Ljava/io/Serializable;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iput-object v1, p0, Lcom/google/protobuf/p$i;->b:Ljava/io/Serializable;

    .line 28
    .line 29
    :cond_1
    return-object v1
.end method

.method public final getParserForType()Lcom/google/protobuf/s0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/s0<",
            "Lcom/google/protobuf/p$i;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/protobuf/p$i;->M:Lcom/google/protobuf/p$i$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSerializedSize()I
    .locals 6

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
    iget v0, p0, Lcom/google/protobuf/p$i;->a:I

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
    iget-object v0, p0, Lcom/google/protobuf/p$i;->b:Ljava/io/Serializable;

    .line 15
    .line 16
    invoke-static {v1, v0}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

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
    iget v1, p0, Lcom/google/protobuf/p$i;->a:I

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    and-int/2addr v1, v3

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, Lcom/google/protobuf/p$i;->c:Ljava/io/Serializable;

    .line 29
    .line 30
    invoke-static {v3, v1}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/2addr v0, v1

    .line 35
    :cond_2
    move v1, v2

    .line 36
    move v3, v1

    .line 37
    :goto_1
    iget-object v4, p0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 38
    .line 39
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-ge v1, v4, :cond_3

    .line 44
    .line 45
    iget-object v4, p0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 46
    .line 47
    invoke-interface {v4, v1}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-static {v4}, Lcom/google/protobuf/I;->computeStringSizeNoTag(Ljava/lang/Object;)I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    add-int/2addr v3, v4

    .line 56
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    add-int/2addr v0, v3

    .line 60
    iget-object v1, p0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 61
    .line 62
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    add-int/2addr v1, v0

    .line 67
    move v0, v2

    .line 68
    :goto_2
    iget-object v3, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    const/4 v4, 0x4

    .line 75
    if-ge v0, v3, :cond_4

    .line 76
    .line 77
    iget-object v3, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    check-cast v3, Lcom/google/protobuf/g0;

    .line 84
    .line 85
    invoke-static {v4, v3}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    add-int/2addr v1, v3

    .line 90
    add-int/lit8 v0, v0, 0x1

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    move v0, v2

    .line 94
    :goto_3
    iget-object v3, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 95
    .line 96
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-ge v0, v3, :cond_5

    .line 101
    .line 102
    iget-object v3, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 103
    .line 104
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    check-cast v3, Lcom/google/protobuf/g0;

    .line 109
    .line 110
    const/4 v5, 0x5

    .line 111
    invoke-static {v5, v3}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    add-int/2addr v1, v3

    .line 116
    add-int/lit8 v0, v0, 0x1

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_5
    move v0, v2

    .line 120
    :goto_4
    iget-object v3, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 121
    .line 122
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-ge v0, v3, :cond_6

    .line 127
    .line 128
    iget-object v3, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 129
    .line 130
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    check-cast v3, Lcom/google/protobuf/g0;

    .line 135
    .line 136
    const/4 v5, 0x6

    .line 137
    invoke-static {v5, v3}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    add-int/2addr v1, v3

    .line 142
    add-int/lit8 v0, v0, 0x1

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_6
    move v0, v2

    .line 146
    :goto_5
    iget-object v3, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 147
    .line 148
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    if-ge v0, v3, :cond_7

    .line 153
    .line 154
    iget-object v3, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 155
    .line 156
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    check-cast v3, Lcom/google/protobuf/g0;

    .line 161
    .line 162
    const/4 v5, 0x7

    .line 163
    invoke-static {v5, v3}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    add-int/2addr v1, v3

    .line 168
    add-int/lit8 v0, v0, 0x1

    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_7
    iget v0, p0, Lcom/google/protobuf/p$i;->a:I

    .line 172
    .line 173
    and-int/2addr v0, v4

    .line 174
    const/16 v3, 0x8

    .line 175
    .line 176
    if-eqz v0, :cond_8

    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->a()Lcom/google/protobuf/p$j;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {v3, v0}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    add-int/2addr v1, v0

    .line 187
    :cond_8
    iget v0, p0, Lcom/google/protobuf/p$i;->a:I

    .line 188
    .line 189
    and-int/2addr v0, v3

    .line 190
    if-eqz v0, :cond_9

    .line 191
    .line 192
    const/16 v0, 0x9

    .line 193
    .line 194
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->c()Lcom/google/protobuf/p$r;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-static {v0, v3}, Lcom/google/protobuf/k;->o(ILcom/google/protobuf/g0;)I

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    add-int/2addr v1, v0

    .line 203
    :cond_9
    move v0, v2

    .line 204
    move v3, v0

    .line 205
    :goto_6
    iget-object v4, p0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 206
    .line 207
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    if-ge v0, v4, :cond_a

    .line 212
    .line 213
    iget-object v4, p0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 214
    .line 215
    check-cast v4, Lcom/google/protobuf/J;

    .line 216
    .line 217
    invoke-virtual {v4, v0}, Lcom/google/protobuf/J;->g(I)I

    .line 218
    .line 219
    .line 220
    move-result v4

    .line 221
    invoke-static {v4}, Lcom/google/protobuf/k;->l(I)I

    .line 222
    .line 223
    .line 224
    move-result v4

    .line 225
    add-int/2addr v3, v4

    .line 226
    add-int/lit8 v0, v0, 0x1

    .line 227
    .line 228
    goto :goto_6

    .line 229
    :cond_a
    add-int/2addr v1, v3

    .line 230
    iget-object v0, p0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 231
    .line 232
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    add-int/2addr v0, v1

    .line 237
    move v1, v2

    .line 238
    :goto_7
    iget-object v3, p0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 239
    .line 240
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 241
    .line 242
    .line 243
    move-result v3

    .line 244
    if-ge v2, v3, :cond_b

    .line 245
    .line 246
    iget-object v3, p0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 247
    .line 248
    check-cast v3, Lcom/google/protobuf/J;

    .line 249
    .line 250
    invoke-virtual {v3, v2}, Lcom/google/protobuf/J;->g(I)I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    invoke-static {v3}, Lcom/google/protobuf/k;->l(I)I

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    add-int/2addr v1, v3

    .line 259
    add-int/lit8 v2, v2, 0x1

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_b
    add-int/2addr v0, v1

    .line 263
    iget-object v1, p0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 264
    .line 265
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    add-int/2addr v1, v0

    .line 270
    iget v0, p0, Lcom/google/protobuf/p$i;->a:I

    .line 271
    .line 272
    and-int/lit8 v0, v0, 0x10

    .line 273
    .line 274
    if-eqz v0, :cond_c

    .line 275
    .line 276
    const/16 v0, 0xc

    .line 277
    .line 278
    iget-object v2, p0, Lcom/google/protobuf/p$i;->y:Ljava/io/Serializable;

    .line 279
    .line 280
    invoke-static {v0, v2}, Lcom/google/protobuf/I;->computeStringSize(ILjava/lang/Object;)I

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    add-int/2addr v1, v0

    .line 285
    :cond_c
    iget-object v0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 286
    .line 287
    invoke-virtual {v0}, Lcom/google/protobuf/M0;->getSerializedSize()I

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    add-int/2addr v0, v1

    .line 292
    iput v0, p0, Lcom/google/protobuf/a;->memoizedSize:I

    .line 293
    .line 294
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

.method public final h()Lcom/google/protobuf/p$i$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/p$i;->L:Lcom/google/protobuf/p$i;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    new-instance p0, Lcom/google/protobuf/p$i$b;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/google/protobuf/p$i$b;-><init>()V

    .line 8
    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Lcom/google/protobuf/p$i$b;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/google/protobuf/p$i$b;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lcom/google/protobuf/p$i$b;->m(Lcom/google/protobuf/p$i;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final hasOptions()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$i;->a:I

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
    sget-object v0, Lcom/google/protobuf/p;->a:Lcom/google/protobuf/q$b;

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
    iget v1, p0, Lcom/google/protobuf/p$i;->a:I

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
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    add-int/2addr v0, v1

    .line 42
    :cond_2
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->e()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    const/16 v1, 0x25

    .line 49
    .line 50
    const/4 v2, 0x2

    .line 51
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->b()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    add-int/2addr v0, v1

    .line 64
    :cond_3
    iget-object v1, p0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 65
    .line 66
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-lez v1, :cond_4

    .line 71
    .line 72
    const/16 v1, 0x25

    .line 73
    .line 74
    const/4 v2, 0x3

    .line 75
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iget-object v1, p0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    add-int/2addr v0, v1

    .line 86
    :cond_4
    iget-object v1, p0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 87
    .line 88
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-lez v1, :cond_5

    .line 93
    .line 94
    const/16 v1, 0x25

    .line 95
    .line 96
    const/16 v2, 0xa

    .line 97
    .line 98
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    iget-object v1, p0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 103
    .line 104
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    add-int/2addr v0, v1

    .line 109
    :cond_5
    iget-object v1, p0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 110
    .line 111
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-lez v1, :cond_6

    .line 116
    .line 117
    const/16 v1, 0x25

    .line 118
    .line 119
    const/16 v2, 0xb

    .line 120
    .line 121
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    iget-object v1, p0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 126
    .line 127
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    add-int/2addr v0, v1

    .line 132
    :cond_6
    iget-object v1, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 133
    .line 134
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-lez v1, :cond_7

    .line 139
    .line 140
    const/16 v1, 0x25

    .line 141
    .line 142
    const/4 v2, 0x4

    .line 143
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    iget-object v1, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 148
    .line 149
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    add-int/2addr v0, v1

    .line 154
    :cond_7
    iget-object v1, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 155
    .line 156
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-lez v1, :cond_8

    .line 161
    .line 162
    const/16 v1, 0x25

    .line 163
    .line 164
    const/4 v2, 0x5

    .line 165
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    iget-object v1, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 170
    .line 171
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    add-int/2addr v0, v1

    .line 176
    :cond_8
    iget-object v1, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 177
    .line 178
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-lez v1, :cond_9

    .line 183
    .line 184
    const/16 v1, 0x25

    .line 185
    .line 186
    const/4 v2, 0x6

    .line 187
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    iget-object v1, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 192
    .line 193
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    add-int/2addr v0, v1

    .line 198
    :cond_9
    iget-object v1, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 199
    .line 200
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-lez v1, :cond_a

    .line 205
    .line 206
    const/16 v1, 0x25

    .line 207
    .line 208
    const/4 v2, 0x7

    .line 209
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    iget-object v1, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 214
    .line 215
    invoke-interface {v1}, Ljava/util/List;->hashCode()I

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    add-int/2addr v0, v1

    .line 220
    :cond_a
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->hasOptions()Z

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    if-eqz v1, :cond_b

    .line 225
    .line 226
    const/16 v1, 0x25

    .line 227
    .line 228
    const/16 v2, 0x8

    .line 229
    .line 230
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->a()Lcom/google/protobuf/p$j;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-virtual {v1}, Lcom/google/protobuf/p$j;->hashCode()I

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    add-int/2addr v0, v1

    .line 243
    :cond_b
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->f()Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    if-eqz v1, :cond_c

    .line 248
    .line 249
    const/16 v1, 0x25

    .line 250
    .line 251
    const/16 v2, 0x9

    .line 252
    .line 253
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->c()Lcom/google/protobuf/p$r;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-virtual {v1}, Lcom/google/protobuf/p$r;->hashCode()I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    add-int/2addr v0, v1

    .line 266
    :cond_c
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->g()Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    if-eqz v1, :cond_d

    .line 271
    .line 272
    const/16 v1, 0x25

    .line 273
    .line 274
    const/16 v2, 0xc

    .line 275
    .line 276
    invoke-static {v0, v1, v2, v3}, LH4/b;->a(IIII)I

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->d()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    add-int/2addr v0, v1

    .line 289
    :cond_d
    mul-int/lit8 v0, v0, 0x1d

    .line 290
    .line 291
    iget-object v1, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 292
    .line 293
    invoke-virtual {v1}, Lcom/google/protobuf/M0;->hashCode()I

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    add-int/2addr v1, v0

    .line 298
    iput v1, p0, Lcom/google/protobuf/b;->memoizedHashCode:I

    .line 299
    .line 300
    return v1
.end method

.method public final internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->b:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/google/protobuf/p$i;

    .line 4
    .line 5
    const-class v1, Lcom/google/protobuf/p$i$b;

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
    iget-byte v0, p0, Lcom/google/protobuf/p$i;->H:B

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
    iget-object v3, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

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
    iget-object v3, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/google/protobuf/p$a;

    .line 27
    .line 28
    invoke-virtual {v3}, Lcom/google/protobuf/p$a;->isInitialized()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_2

    .line 33
    .line 34
    iput-byte v2, p0, Lcom/google/protobuf/p$i;->H:B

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
    move v0, v2

    .line 41
    :goto_1
    iget-object v3, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-ge v0, v3, :cond_5

    .line 48
    .line 49
    iget-object v3, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Lcom/google/protobuf/p$b;

    .line 56
    .line 57
    invoke-virtual {v3}, Lcom/google/protobuf/p$b;->isInitialized()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v3, :cond_4

    .line 62
    .line 63
    iput-byte v2, p0, Lcom/google/protobuf/p$i;->H:B

    .line 64
    .line 65
    return v2

    .line 66
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_5
    move v0, v2

    .line 70
    :goto_2
    iget-object v3, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-ge v0, v3, :cond_7

    .line 77
    .line 78
    iget-object v3, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 79
    .line 80
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    check-cast v3, Lcom/google/protobuf/p$p;

    .line 85
    .line 86
    invoke-virtual {v3}, Lcom/google/protobuf/p$p;->isInitialized()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-nez v3, :cond_6

    .line 91
    .line 92
    iput-byte v2, p0, Lcom/google/protobuf/p$i;->H:B

    .line 93
    .line 94
    return v2

    .line 95
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_7
    move v0, v2

    .line 99
    :goto_3
    iget-object v3, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 100
    .line 101
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-ge v0, v3, :cond_9

    .line 106
    .line 107
    iget-object v3, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 108
    .line 109
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    check-cast v3, Lcom/google/protobuf/p$g;

    .line 114
    .line 115
    invoke-virtual {v3}, Lcom/google/protobuf/p$g;->isInitialized()Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-nez v3, :cond_8

    .line 120
    .line 121
    iput-byte v2, p0, Lcom/google/protobuf/p$i;->H:B

    .line 122
    .line 123
    return v2

    .line 124
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_9
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->hasOptions()Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_a

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->a()Lcom/google/protobuf/p$j;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0}, Lcom/google/protobuf/p$j;->isInitialized()Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_a

    .line 142
    .line 143
    iput-byte v2, p0, Lcom/google/protobuf/p$i;->H:B

    .line 144
    .line 145
    return v2

    .line 146
    :cond_a
    iput-byte v1, p0, Lcom/google/protobuf/p$i;->H:B

    .line 147
    .line 148
    return v1
.end method

.method public final newBuilderForType()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p$i;->L:Lcom/google/protobuf/p$i;

    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->h()Lcom/google/protobuf/p$i$b;

    move-result-object p0

    return-object p0
.end method

.method public final newBuilderForType(Lcom/google/protobuf/I$c;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 3
    new-instance p0, Lcom/google/protobuf/p$i$b;

    .line 4
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 5
    const-string p1, ""

    iput-object p1, p0, Lcom/google/protobuf/p$i$b;->b:Ljava/io/Serializable;

    .line 6
    iput-object p1, p0, Lcom/google/protobuf/p$i$b;->c:Ljava/io/Serializable;

    .line 7
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 8
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    move-result-object v0

    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 9
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    move-result-object v0

    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 10
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 11
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 12
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 13
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 14
    iput-object p1, p0, Lcom/google/protobuf/p$i$b;->U:Ljava/io/Serializable;

    .line 15
    sget-boolean p1, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    if-eqz p1, :cond_0

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->i()Lcom/google/protobuf/z0;

    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->g()Lcom/google/protobuf/z0;

    .line 18
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->k()Lcom/google/protobuf/z0;

    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->h()Lcom/google/protobuf/z0;

    .line 20
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->j()Lcom/google/protobuf/C0;

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->l()Lcom/google/protobuf/C0;

    :cond_0
    return-object p0
.end method

.method public final newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    sget-object p0, Lcom/google/protobuf/p$i;->L:Lcom/google/protobuf/p$i;

    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->h()Lcom/google/protobuf/p$i$b;

    move-result-object p0

    return-object p0
.end method

.method public final newInstance(Lcom/google/protobuf/I$g;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, Lcom/google/protobuf/p$i;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/p$i;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final bridge synthetic toBuilder()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->h()Lcom/google/protobuf/p$i$b;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->h()Lcom/google/protobuf/p$i$b;

    move-result-object p0

    return-object p0
.end method

.method public final writeTo(Lcom/google/protobuf/k;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/google/protobuf/p$i;->a:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/p$i;->b:Ljava/io/Serializable;

    .line 8
    .line 9
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lcom/google/protobuf/p$i;->a:I

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/google/protobuf/p$i;->c:Ljava/io/Serializable;

    .line 19
    .line 20
    invoke-static {p1, v1, v0}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    move v1, v0

    .line 25
    :goto_0
    iget-object v2, p0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 26
    .line 27
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-ge v1, v2, :cond_2

    .line 32
    .line 33
    iget-object v2, p0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 34
    .line 35
    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->C(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const/4 v3, 0x3

    .line 40
    invoke-static {p1, v3, v2}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move v1, v0

    .line 47
    :goto_1
    iget-object v2, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 48
    .line 49
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const/4 v3, 0x4

    .line 54
    if-ge v1, v2, :cond_3

    .line 55
    .line 56
    iget-object v2, p0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Lcom/google/protobuf/g0;

    .line 63
    .line 64
    invoke-virtual {p1, v3, v2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move v1, v0

    .line 71
    :goto_2
    iget-object v2, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 72
    .line 73
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-ge v1, v2, :cond_4

    .line 78
    .line 79
    iget-object v2, p0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lcom/google/protobuf/g0;

    .line 86
    .line 87
    const/4 v4, 0x5

    .line 88
    invoke-virtual {p1, v4, v2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 89
    .line 90
    .line 91
    add-int/lit8 v1, v1, 0x1

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move v1, v0

    .line 95
    :goto_3
    iget-object v2, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 96
    .line 97
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-ge v1, v2, :cond_5

    .line 102
    .line 103
    iget-object v2, p0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 104
    .line 105
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    check-cast v2, Lcom/google/protobuf/g0;

    .line 110
    .line 111
    const/4 v4, 0x6

    .line 112
    invoke-virtual {p1, v4, v2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 113
    .line 114
    .line 115
    add-int/lit8 v1, v1, 0x1

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_5
    move v1, v0

    .line 119
    :goto_4
    iget-object v2, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 120
    .line 121
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-ge v1, v2, :cond_6

    .line 126
    .line 127
    iget-object v2, p0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Lcom/google/protobuf/g0;

    .line 134
    .line 135
    const/4 v4, 0x7

    .line 136
    invoke-virtual {p1, v4, v2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 137
    .line 138
    .line 139
    add-int/lit8 v1, v1, 0x1

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_6
    iget v1, p0, Lcom/google/protobuf/p$i;->a:I

    .line 143
    .line 144
    and-int/2addr v1, v3

    .line 145
    const/16 v2, 0x8

    .line 146
    .line 147
    if-eqz v1, :cond_7

    .line 148
    .line 149
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->a()Lcom/google/protobuf/p$j;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {p1, v2, v1}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 154
    .line 155
    .line 156
    :cond_7
    iget v1, p0, Lcom/google/protobuf/p$i;->a:I

    .line 157
    .line 158
    and-int/2addr v1, v2

    .line 159
    if-eqz v1, :cond_8

    .line 160
    .line 161
    const/16 v1, 0x9

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->c()Lcom/google/protobuf/p$r;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {p1, v1, v2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 168
    .line 169
    .line 170
    :cond_8
    move v1, v0

    .line 171
    :goto_5
    iget-object v2, p0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 172
    .line 173
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    if-ge v1, v2, :cond_9

    .line 178
    .line 179
    iget-object v2, p0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 180
    .line 181
    check-cast v2, Lcom/google/protobuf/J;

    .line 182
    .line 183
    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->g(I)I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    const/16 v3, 0xa

    .line 188
    .line 189
    invoke-virtual {p1, v3, v2}, Lcom/google/protobuf/k;->H(II)V

    .line 190
    .line 191
    .line 192
    add-int/lit8 v1, v1, 0x1

    .line 193
    .line 194
    goto :goto_5

    .line 195
    :cond_9
    :goto_6
    iget-object v1, p0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 196
    .line 197
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    if-ge v0, v1, :cond_a

    .line 202
    .line 203
    iget-object v1, p0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 204
    .line 205
    check-cast v1, Lcom/google/protobuf/J;

    .line 206
    .line 207
    invoke-virtual {v1, v0}, Lcom/google/protobuf/J;->g(I)I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    const/16 v2, 0xb

    .line 212
    .line 213
    invoke-virtual {p1, v2, v1}, Lcom/google/protobuf/k;->H(II)V

    .line 214
    .line 215
    .line 216
    add-int/lit8 v0, v0, 0x1

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_a
    iget v0, p0, Lcom/google/protobuf/p$i;->a:I

    .line 220
    .line 221
    and-int/lit8 v0, v0, 0x10

    .line 222
    .line 223
    if-eqz v0, :cond_b

    .line 224
    .line 225
    const/16 v0, 0xc

    .line 226
    .line 227
    iget-object v1, p0, Lcom/google/protobuf/p$i;->y:Ljava/io/Serializable;

    .line 228
    .line 229
    invoke-static {p1, v0, v1}, Lcom/google/protobuf/I;->writeString(Lcom/google/protobuf/k;ILjava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    :cond_b
    iget-object p0, p0, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 233
    .line 234
    invoke-virtual {p0, p1}, Lcom/google/protobuf/M0;->writeTo(Lcom/google/protobuf/k;)V

    .line 235
    .line 236
    .line 237
    return-void
.end method

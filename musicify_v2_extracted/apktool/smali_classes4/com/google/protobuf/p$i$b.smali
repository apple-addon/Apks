.class public final Lcom/google/protobuf/p$i$b;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/google/protobuf/p$i$b;",
        ">;",
        "Lcom/google/protobuf/j0;"
    }
.end annotation


# instance fields
.field public H:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$g;",
            "Lcom/google/protobuf/p$g$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public L:Lcom/google/protobuf/p$j;

.field public M:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$j;",
            "Lcom/google/protobuf/p$j$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public Q:Lcom/google/protobuf/p$r;

.field public T:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$r;",
            "Lcom/google/protobuf/p$r$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public U:Ljava/io/Serializable;

.field public a:I

.field public b:Ljava/io/Serializable;

.field public c:Ljava/io/Serializable;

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

.field public h:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$a;",
            "Lcom/google/protobuf/p$a$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$b;",
            ">;"
        }
    .end annotation
.end field

.field public k:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$b;",
            "Lcom/google/protobuf/p$b$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$p;",
            ">;"
        }
    .end annotation
.end field

.field public x:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$p;",
            "Lcom/google/protobuf/p$p$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/protobuf/p$g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->b:Ljava/io/Serializable;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->c:Ljava/io/Serializable;

    .line 9
    .line 10
    sget-object v1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 11
    .line 12
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 13
    .line 14
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 19
    .line 20
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 25
    .line 26
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 27
    .line 28
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 29
    .line 30
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 31
    .line 32
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 33
    .line 34
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 35
    .line 36
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->U:Ljava/io/Serializable;

    .line 37
    .line 38
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->i()Lcom/google/protobuf/z0;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->g()Lcom/google/protobuf/z0;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->k()Lcom/google/protobuf/z0;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->h()Lcom/google/protobuf/z0;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->j()Lcom/google/protobuf/C0;

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->l()Lcom/google/protobuf/C0;

    .line 58
    .line 59
    .line 60
    :cond_0
    return-void
.end method


# virtual methods
.method public final a()Lcom/google/protobuf/p$i;
    .locals 4

    .line 1
    new-instance v0, Lcom/google/protobuf/p$i;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 4
    .line 5
    .line 6
    const-string v1, ""

    .line 7
    .line 8
    iput-object v1, v0, Lcom/google/protobuf/p$i;->b:Ljava/io/Serializable;

    .line 9
    .line 10
    iput-object v1, v0, Lcom/google/protobuf/p$i;->c:Ljava/io/Serializable;

    .line 11
    .line 12
    iput-object v1, v0, Lcom/google/protobuf/p$i;->y:Ljava/io/Serializable;

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    iput-byte v1, v0, Lcom/google/protobuf/p$i;->H:B

    .line 16
    .line 17
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 18
    .line 19
    and-int/lit8 v1, v1, 0x4

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 24
    .line 25
    invoke-interface {v1}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 30
    .line 31
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 32
    .line 33
    and-int/lit8 v1, v1, -0x5

    .line 34
    .line 35
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 36
    .line 37
    :cond_0
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 38
    .line 39
    iput-object v1, v0, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 40
    .line 41
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 42
    .line 43
    and-int/lit8 v2, v1, 0x8

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 49
    .line 50
    check-cast v2, Lcom/google/protobuf/d;

    .line 51
    .line 52
    iput-boolean v3, v2, Lcom/google/protobuf/d;->a:Z

    .line 53
    .line 54
    and-int/lit8 v1, v1, -0x9

    .line 55
    .line 56
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 57
    .line 58
    :cond_1
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 59
    .line 60
    iput-object v1, v0, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 61
    .line 62
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 63
    .line 64
    and-int/lit8 v2, v1, 0x10

    .line 65
    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 69
    .line 70
    check-cast v2, Lcom/google/protobuf/d;

    .line 71
    .line 72
    iput-boolean v3, v2, Lcom/google/protobuf/d;->a:Z

    .line 73
    .line 74
    and-int/lit8 v1, v1, -0x11

    .line 75
    .line 76
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 77
    .line 78
    :cond_2
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 79
    .line 80
    iput-object v1, v0, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 81
    .line 82
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 83
    .line 84
    if-nez v1, :cond_4

    .line 85
    .line 86
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 87
    .line 88
    and-int/lit8 v1, v1, 0x20

    .line 89
    .line 90
    if-eqz v1, :cond_3

    .line 91
    .line 92
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 93
    .line 94
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 99
    .line 100
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 101
    .line 102
    and-int/lit8 v1, v1, -0x21

    .line 103
    .line 104
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 105
    .line 106
    :cond_3
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 107
    .line 108
    iput-object v1, v0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_4
    invoke-virtual {v1}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    iput-object v1, v0, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 116
    .line 117
    :goto_0
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 118
    .line 119
    if-nez v1, :cond_6

    .line 120
    .line 121
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 122
    .line 123
    and-int/lit8 v1, v1, 0x40

    .line 124
    .line 125
    if-eqz v1, :cond_5

    .line 126
    .line 127
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 128
    .line 129
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 134
    .line 135
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 136
    .line 137
    and-int/lit8 v1, v1, -0x41

    .line 138
    .line 139
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 140
    .line 141
    :cond_5
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 142
    .line 143
    iput-object v1, v0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_6
    invoke-virtual {v1}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    iput-object v1, v0, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 151
    .line 152
    :goto_1
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 153
    .line 154
    if-nez v1, :cond_8

    .line 155
    .line 156
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 157
    .line 158
    and-int/lit16 v1, v1, 0x80

    .line 159
    .line 160
    if-eqz v1, :cond_7

    .line 161
    .line 162
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 163
    .line 164
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 169
    .line 170
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 171
    .line 172
    and-int/lit16 v1, v1, -0x81

    .line 173
    .line 174
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 175
    .line 176
    :cond_7
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 177
    .line 178
    iput-object v1, v0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_8
    invoke-virtual {v1}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    iput-object v1, v0, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 186
    .line 187
    :goto_2
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 188
    .line 189
    if-nez v1, :cond_a

    .line 190
    .line 191
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 192
    .line 193
    and-int/lit16 v1, v1, 0x100

    .line 194
    .line 195
    if-eqz v1, :cond_9

    .line 196
    .line 197
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 198
    .line 199
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 204
    .line 205
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 206
    .line 207
    and-int/lit16 v1, v1, -0x101

    .line 208
    .line 209
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 210
    .line 211
    :cond_9
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 212
    .line 213
    iput-object v1, v0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_a
    invoke-virtual {v1}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    iput-object v1, v0, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 221
    .line 222
    :goto_3
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 223
    .line 224
    if-eqz v1, :cond_12

    .line 225
    .line 226
    and-int/lit8 v2, v1, 0x1

    .line 227
    .line 228
    if-eqz v2, :cond_b

    .line 229
    .line 230
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->b:Ljava/io/Serializable;

    .line 231
    .line 232
    iput-object v2, v0, Lcom/google/protobuf/p$i;->b:Ljava/io/Serializable;

    .line 233
    .line 234
    const/4 v3, 0x1

    .line 235
    :cond_b
    and-int/lit8 v2, v1, 0x2

    .line 236
    .line 237
    if-eqz v2, :cond_c

    .line 238
    .line 239
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->c:Ljava/io/Serializable;

    .line 240
    .line 241
    iput-object v2, v0, Lcom/google/protobuf/p$i;->c:Ljava/io/Serializable;

    .line 242
    .line 243
    or-int/lit8 v3, v3, 0x2

    .line 244
    .line 245
    :cond_c
    and-int/lit16 v2, v1, 0x200

    .line 246
    .line 247
    if-eqz v2, :cond_e

    .line 248
    .line 249
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->M:Lcom/google/protobuf/C0;

    .line 250
    .line 251
    if-nez v2, :cond_d

    .line 252
    .line 253
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->L:Lcom/google/protobuf/p$j;

    .line 254
    .line 255
    goto :goto_4

    .line 256
    :cond_d
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    check-cast v2, Lcom/google/protobuf/p$j;

    .line 261
    .line 262
    :goto_4
    iput-object v2, v0, Lcom/google/protobuf/p$i;->l:Lcom/google/protobuf/p$j;

    .line 263
    .line 264
    or-int/lit8 v3, v3, 0x4

    .line 265
    .line 266
    :cond_e
    and-int/lit16 v2, v1, 0x400

    .line 267
    .line 268
    if-eqz v2, :cond_10

    .line 269
    .line 270
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->T:Lcom/google/protobuf/C0;

    .line 271
    .line 272
    if-nez v2, :cond_f

    .line 273
    .line 274
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->Q:Lcom/google/protobuf/p$r;

    .line 275
    .line 276
    goto :goto_5

    .line 277
    :cond_f
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    check-cast v2, Lcom/google/protobuf/p$r;

    .line 282
    .line 283
    :goto_5
    iput-object v2, v0, Lcom/google/protobuf/p$i;->x:Lcom/google/protobuf/p$r;

    .line 284
    .line 285
    or-int/lit8 v3, v3, 0x8

    .line 286
    .line 287
    :cond_10
    and-int/lit16 v1, v1, 0x800

    .line 288
    .line 289
    if-eqz v1, :cond_11

    .line 290
    .line 291
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->U:Ljava/io/Serializable;

    .line 292
    .line 293
    iput-object v1, v0, Lcom/google/protobuf/p$i;->y:Ljava/io/Serializable;

    .line 294
    .line 295
    or-int/lit8 v3, v3, 0x10

    .line 296
    .line 297
    :cond_11
    iget v1, v0, Lcom/google/protobuf/p$i;->a:I

    .line 298
    .line 299
    or-int/2addr v1, v3

    .line 300
    iput v1, v0, Lcom/google/protobuf/p$i;->a:I

    .line 301
    .line 302
    :cond_12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    .line 303
    .line 304
    .line 305
    return-object v0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final b()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 6
    .line 7
    const-string v1, ""

    .line 8
    .line 9
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->b:Ljava/io/Serializable;

    .line 10
    .line 11
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->c:Ljava/io/Serializable;

    .line 12
    .line 13
    sget-object v2, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 14
    .line 15
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 16
    .line 17
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 18
    .line 19
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 24
    .line 25
    invoke-static {}, Lcom/google/protobuf/I;->emptyIntList()Lcom/google/protobuf/K$g;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 44
    .line 45
    .line 46
    :goto_0
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 47
    .line 48
    and-int/lit8 v0, v0, -0x21

    .line 49
    .line 50
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 51
    .line 52
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 53
    .line 54
    if-nez v0, :cond_1

    .line 55
    .line 56
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 57
    .line 58
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 64
    .line 65
    .line 66
    :goto_1
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 67
    .line 68
    and-int/lit8 v0, v0, -0x41

    .line 69
    .line 70
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 71
    .line 72
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 73
    .line 74
    if-nez v0, :cond_2

    .line 75
    .line 76
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 77
    .line 78
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_2
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 84
    .line 85
    .line 86
    :goto_2
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 87
    .line 88
    and-int/lit16 v0, v0, -0x81

    .line 89
    .line 90
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 91
    .line 92
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 93
    .line 94
    if-nez v0, :cond_3

    .line 95
    .line 96
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 97
    .line 98
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_3
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 104
    .line 105
    .line 106
    :goto_3
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 107
    .line 108
    and-int/lit16 v0, v0, -0x101

    .line 109
    .line 110
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 111
    .line 112
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->L:Lcom/google/protobuf/p$j;

    .line 113
    .line 114
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->M:Lcom/google/protobuf/C0;

    .line 115
    .line 116
    if-eqz v0, :cond_4

    .line 117
    .line 118
    iput-object v2, v0, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 119
    .line 120
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->M:Lcom/google/protobuf/C0;

    .line 121
    .line 122
    :cond_4
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->Q:Lcom/google/protobuf/p$r;

    .line 123
    .line 124
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->T:Lcom/google/protobuf/C0;

    .line 125
    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    iput-object v2, v0, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 129
    .line 130
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->T:Lcom/google/protobuf/C0;

    .line 131
    .line 132
    :cond_5
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->U:Ljava/io/Serializable;

    .line 133
    .line 134
    return-void
.end method

.method public final build()Lcom/google/protobuf/d0;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->a()Lcom/google/protobuf/p$i;

    move-result-object p0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 3
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public final build()Lcom/google/protobuf/g0;
    .locals 1

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->a()Lcom/google/protobuf/p$i;

    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/p$i;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 6
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->a()Lcom/google/protobuf/p$i;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->a()Lcom/google/protobuf/p$i;

    move-result-object p0

    return-object p0
.end method

.method public final c()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x20

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x20

    .line 19
    .line 20
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->b()V

    return-object p0
.end method

.method public final bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->b()V

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 6
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final e()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/I;->mutableCopy(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 14
    .line 15
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 16
    .line 17
    or-int/lit8 v0, v0, 0x8

    .line 18
    .line 19
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/I;->mutableCopy(Lcom/google/protobuf/K$g;)Lcom/google/protobuf/K$g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 14
    .line 15
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 16
    .line 17
    or-int/lit8 v0, v0, 0x10

    .line 18
    .line 19
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final g()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$b;",
            "Lcom/google/protobuf/p$b$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 10
    .line 11
    and-int/lit8 v2, v2, 0x40

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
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

.method public final getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/google/protobuf/p;->a:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$g;",
            "Lcom/google/protobuf/p$g$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 10
    .line 11
    and-int/lit16 v2, v2, 0x100

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method public final i()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$a;",
            "Lcom/google/protobuf/p$a$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 10
    .line 11
    and-int/lit8 v2, v2, 0x20

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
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
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v2, v2, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    :goto_1
    if-ge v1, v2, :cond_3

    .line 21
    .line 22
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/google/protobuf/p$a;

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    invoke-virtual {v2, v1, v0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lcom/google/protobuf/p$a;

    .line 40
    .line 41
    :goto_2
    invoke-virtual {v2}, Lcom/google/protobuf/p$a;->isInitialized()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    goto/16 :goto_d

    .line 48
    .line 49
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    move v1, v0

    .line 53
    :goto_3
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 54
    .line 55
    if-nez v2, :cond_4

    .line 56
    .line 57
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    goto :goto_4

    .line 64
    :cond_4
    iget-object v2, v2, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    :goto_4
    if-ge v1, v2, :cond_7

    .line 71
    .line 72
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 73
    .line 74
    if-nez v2, :cond_5

    .line 75
    .line 76
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 77
    .line 78
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Lcom/google/protobuf/p$b;

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_5
    invoke-virtual {v2, v1, v0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Lcom/google/protobuf/p$b;

    .line 90
    .line 91
    :goto_5
    invoke-virtual {v2}, Lcom/google/protobuf/p$b;->isInitialized()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-nez v2, :cond_6

    .line 96
    .line 97
    goto/16 :goto_d

    .line 98
    .line 99
    :cond_6
    add-int/lit8 v1, v1, 0x1

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_7
    move v1, v0

    .line 103
    :goto_6
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 104
    .line 105
    if-nez v2, :cond_8

    .line 106
    .line 107
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 108
    .line 109
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    goto :goto_7

    .line 114
    :cond_8
    iget-object v2, v2, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 115
    .line 116
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    :goto_7
    if-ge v1, v2, :cond_b

    .line 121
    .line 122
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 123
    .line 124
    if-nez v2, :cond_9

    .line 125
    .line 126
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 127
    .line 128
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    check-cast v2, Lcom/google/protobuf/p$p;

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_9
    invoke-virtual {v2, v1, v0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    check-cast v2, Lcom/google/protobuf/p$p;

    .line 140
    .line 141
    :goto_8
    invoke-virtual {v2}, Lcom/google/protobuf/p$p;->isInitialized()Z

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    if-nez v2, :cond_a

    .line 146
    .line 147
    goto :goto_d

    .line 148
    :cond_a
    add-int/lit8 v1, v1, 0x1

    .line 149
    .line 150
    goto :goto_6

    .line 151
    :cond_b
    move v1, v0

    .line 152
    :goto_9
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 153
    .line 154
    if-nez v2, :cond_c

    .line 155
    .line 156
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 157
    .line 158
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    goto :goto_a

    .line 163
    :cond_c
    iget-object v2, v2, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 164
    .line 165
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    :goto_a
    if-ge v1, v2, :cond_f

    .line 170
    .line 171
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 172
    .line 173
    if-nez v2, :cond_d

    .line 174
    .line 175
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 176
    .line 177
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Lcom/google/protobuf/p$g;

    .line 182
    .line 183
    goto :goto_b

    .line 184
    :cond_d
    invoke-virtual {v2, v1, v0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    check-cast v2, Lcom/google/protobuf/p$g;

    .line 189
    .line 190
    :goto_b
    invoke-virtual {v2}, Lcom/google/protobuf/p$g;->isInitialized()Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    if-nez v2, :cond_e

    .line 195
    .line 196
    goto :goto_d

    .line 197
    :cond_e
    add-int/lit8 v1, v1, 0x1

    .line 198
    .line 199
    goto :goto_9

    .line 200
    :cond_f
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 201
    .line 202
    and-int/lit16 v1, v1, 0x200

    .line 203
    .line 204
    if-eqz v1, :cond_12

    .line 205
    .line 206
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->M:Lcom/google/protobuf/C0;

    .line 207
    .line 208
    if-nez v1, :cond_10

    .line 209
    .line 210
    iget-object p0, p0, Lcom/google/protobuf/p$i$b;->L:Lcom/google/protobuf/p$j;

    .line 211
    .line 212
    if-nez p0, :cond_11

    .line 213
    .line 214
    sget-object p0, Lcom/google/protobuf/p$j;->a0:Lcom/google/protobuf/p$j;

    .line 215
    .line 216
    goto :goto_c

    .line 217
    :cond_10
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    check-cast p0, Lcom/google/protobuf/p$j;

    .line 222
    .line 223
    :cond_11
    :goto_c
    invoke-virtual {p0}, Lcom/google/protobuf/p$j;->isInitialized()Z

    .line 224
    .line 225
    .line 226
    move-result p0

    .line 227
    if-nez p0, :cond_12

    .line 228
    .line 229
    :goto_d
    return v0

    .line 230
    :cond_12
    const/4 p0, 0x1

    .line 231
    return p0
.end method

.method public final j()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$j;",
            "Lcom/google/protobuf/p$j$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->M:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    new-instance v1, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->L:Lcom/google/protobuf/p$j;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lcom/google/protobuf/p$j;->a0:Lcom/google/protobuf/p$j;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/google/protobuf/p$j;

    .line 21
    .line 22
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-direct {v1, v0, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->M:Lcom/google/protobuf/C0;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->L:Lcom/google/protobuf/p$j;

    .line 37
    .line 38
    :cond_2
    iget-object p0, p0, Lcom/google/protobuf/p$i$b;->M:Lcom/google/protobuf/C0;

    .line 39
    .line 40
    return-object p0
.end method

.method public final k()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/google/protobuf/p$p;",
            "Lcom/google/protobuf/p$p$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 10
    .line 11
    and-int/lit16 v2, v2, 0x80

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method public final l()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/google/protobuf/p$r;",
            "Lcom/google/protobuf/p$r$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->T:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    new-instance v1, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->Q:Lcom/google/protobuf/p$r;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lcom/google/protobuf/p$r;->c:Lcom/google/protobuf/p$r;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/google/protobuf/p$r;

    .line 21
    .line 22
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-direct {v1, v0, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->T:Lcom/google/protobuf/C0;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->Q:Lcom/google/protobuf/p$r;

    .line 37
    .line 38
    :cond_2
    iget-object p0, p0, Lcom/google/protobuf/p$i$b;->T:Lcom/google/protobuf/C0;

    .line 39
    .line 40
    return-object p0
.end method

.method public final m(Lcom/google/protobuf/p$i;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/google/protobuf/p$i;->L:Lcom/google/protobuf/p$i;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, Lcom/google/protobuf/p$i;->a:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, Lcom/google/protobuf/p$i;->b:Ljava/io/Serializable;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->b:Ljava/io/Serializable;

    .line 15
    .line 16
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->e()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p1, Lcom/google/protobuf/p$i;->c:Ljava/io/Serializable;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->c:Ljava/io/Serializable;

    .line 34
    .line 35
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 36
    .line 37
    or-int/lit8 v0, v0, 0x2

    .line 38
    .line 39
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object v0, p1, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_5

    .line 51
    .line 52
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    iget-object v0, p1, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 61
    .line 62
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 63
    .line 64
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 65
    .line 66
    and-int/lit8 v0, v0, -0x5

    .line 67
    .line 68
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 72
    .line 73
    and-int/lit8 v0, v0, 0x4

    .line 74
    .line 75
    if-nez v0, :cond_4

    .line 76
    .line 77
    new-instance v0, Lcom/google/protobuf/P;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 80
    .line 81
    invoke-direct {v0, v1}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 82
    .line 83
    .line 84
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 85
    .line 86
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 87
    .line 88
    or-int/lit8 v0, v0, 0x4

    .line 89
    .line 90
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 91
    .line 92
    :cond_4
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 93
    .line 94
    iget-object v1, p1, Lcom/google/protobuf/p$i;->d:Lcom/google/protobuf/Q;

    .line 95
    .line 96
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 97
    .line 98
    .line 99
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 100
    .line 101
    .line 102
    :cond_5
    iget-object v0, p1, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 103
    .line 104
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-nez v0, :cond_7

    .line 109
    .line 110
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 111
    .line 112
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_6

    .line 117
    .line 118
    iget-object v0, p1, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 119
    .line 120
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 121
    .line 122
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 123
    .line 124
    and-int/lit8 v0, v0, -0x9

    .line 125
    .line 126
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_6
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->e()V

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 133
    .line 134
    iget-object v1, p1, Lcom/google/protobuf/p$i;->e:Lcom/google/protobuf/K$g;

    .line 135
    .line 136
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 137
    .line 138
    .line 139
    :goto_1
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 140
    .line 141
    .line 142
    :cond_7
    iget-object v0, p1, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 143
    .line 144
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-nez v0, :cond_9

    .line 149
    .line 150
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 151
    .line 152
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_8

    .line 157
    .line 158
    iget-object v0, p1, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 159
    .line 160
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 161
    .line 162
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 163
    .line 164
    and-int/lit8 v0, v0, -0x11

    .line 165
    .line 166
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_8
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->f()V

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 173
    .line 174
    iget-object v1, p1, Lcom/google/protobuf/p$i;->f:Lcom/google/protobuf/K$g;

    .line 175
    .line 176
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 177
    .line 178
    .line 179
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 180
    .line 181
    .line 182
    :cond_9
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 183
    .line 184
    const/4 v1, 0x0

    .line 185
    if-nez v0, :cond_b

    .line 186
    .line 187
    iget-object v0, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 188
    .line 189
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_e

    .line 194
    .line 195
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 196
    .line 197
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_a

    .line 202
    .line 203
    iget-object v0, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 204
    .line 205
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 206
    .line 207
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 208
    .line 209
    and-int/lit8 v0, v0, -0x21

    .line 210
    .line 211
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_a
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->c()V

    .line 215
    .line 216
    .line 217
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 218
    .line 219
    iget-object v2, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 220
    .line 221
    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 222
    .line 223
    .line 224
    :goto_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 225
    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_b
    iget-object v0, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 229
    .line 230
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-nez v0, :cond_e

    .line 235
    .line 236
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 237
    .line 238
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 239
    .line 240
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-eqz v0, :cond_d

    .line 245
    .line 246
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 247
    .line 248
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 249
    .line 250
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 251
    .line 252
    iget-object v0, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 253
    .line 254
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 255
    .line 256
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 257
    .line 258
    and-int/lit8 v0, v0, -0x21

    .line 259
    .line 260
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 261
    .line 262
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 263
    .line 264
    if-eqz v0, :cond_c

    .line 265
    .line 266
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->i()Lcom/google/protobuf/z0;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    goto :goto_4

    .line 271
    :cond_c
    move-object v0, v1

    .line 272
    :goto_4
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 273
    .line 274
    goto :goto_5

    .line 275
    :cond_d
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 276
    .line 277
    iget-object v2, p1, Lcom/google/protobuf/p$i;->g:Ljava/util/List;

    .line 278
    .line 279
    invoke-virtual {v0, v2}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 280
    .line 281
    .line 282
    :cond_e
    :goto_5
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 283
    .line 284
    if-nez v0, :cond_11

    .line 285
    .line 286
    iget-object v0, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 287
    .line 288
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-nez v0, :cond_14

    .line 293
    .line 294
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 295
    .line 296
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-eqz v0, :cond_f

    .line 301
    .line 302
    iget-object v0, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 303
    .line 304
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 305
    .line 306
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 307
    .line 308
    and-int/lit8 v0, v0, -0x41

    .line 309
    .line 310
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 311
    .line 312
    goto :goto_6

    .line 313
    :cond_f
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 314
    .line 315
    and-int/lit8 v0, v0, 0x40

    .line 316
    .line 317
    if-nez v0, :cond_10

    .line 318
    .line 319
    new-instance v0, Ljava/util/ArrayList;

    .line 320
    .line 321
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 322
    .line 323
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 324
    .line 325
    .line 326
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 327
    .line 328
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 329
    .line 330
    or-int/lit8 v0, v0, 0x40

    .line 331
    .line 332
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 333
    .line 334
    :cond_10
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 335
    .line 336
    iget-object v2, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 337
    .line 338
    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 339
    .line 340
    .line 341
    :goto_6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 342
    .line 343
    .line 344
    goto :goto_8

    .line 345
    :cond_11
    iget-object v0, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 346
    .line 347
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    if-nez v0, :cond_14

    .line 352
    .line 353
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 354
    .line 355
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 356
    .line 357
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    if-eqz v0, :cond_13

    .line 362
    .line 363
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 364
    .line 365
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 366
    .line 367
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 368
    .line 369
    iget-object v0, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 370
    .line 371
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 372
    .line 373
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 374
    .line 375
    and-int/lit8 v0, v0, -0x41

    .line 376
    .line 377
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 378
    .line 379
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 380
    .line 381
    if-eqz v0, :cond_12

    .line 382
    .line 383
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->g()Lcom/google/protobuf/z0;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    goto :goto_7

    .line 388
    :cond_12
    move-object v0, v1

    .line 389
    :goto_7
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 390
    .line 391
    goto :goto_8

    .line 392
    :cond_13
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 393
    .line 394
    iget-object v2, p1, Lcom/google/protobuf/p$i;->h:Ljava/util/List;

    .line 395
    .line 396
    invoke-virtual {v0, v2}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 397
    .line 398
    .line 399
    :cond_14
    :goto_8
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 400
    .line 401
    if-nez v0, :cond_17

    .line 402
    .line 403
    iget-object v0, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 404
    .line 405
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    if-nez v0, :cond_1a

    .line 410
    .line 411
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 412
    .line 413
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-eqz v0, :cond_15

    .line 418
    .line 419
    iget-object v0, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 420
    .line 421
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 422
    .line 423
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 424
    .line 425
    and-int/lit16 v0, v0, -0x81

    .line 426
    .line 427
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 428
    .line 429
    goto :goto_9

    .line 430
    :cond_15
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 431
    .line 432
    and-int/lit16 v0, v0, 0x80

    .line 433
    .line 434
    if-nez v0, :cond_16

    .line 435
    .line 436
    new-instance v0, Ljava/util/ArrayList;

    .line 437
    .line 438
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 439
    .line 440
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 441
    .line 442
    .line 443
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 444
    .line 445
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 446
    .line 447
    or-int/lit16 v0, v0, 0x80

    .line 448
    .line 449
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 450
    .line 451
    :cond_16
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 452
    .line 453
    iget-object v2, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 454
    .line 455
    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 456
    .line 457
    .line 458
    :goto_9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 459
    .line 460
    .line 461
    goto :goto_b

    .line 462
    :cond_17
    iget-object v0, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 463
    .line 464
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 465
    .line 466
    .line 467
    move-result v0

    .line 468
    if-nez v0, :cond_1a

    .line 469
    .line 470
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 471
    .line 472
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 473
    .line 474
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    if-eqz v0, :cond_19

    .line 479
    .line 480
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 481
    .line 482
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 483
    .line 484
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 485
    .line 486
    iget-object v0, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 487
    .line 488
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 489
    .line 490
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 491
    .line 492
    and-int/lit16 v0, v0, -0x81

    .line 493
    .line 494
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 495
    .line 496
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 497
    .line 498
    if-eqz v0, :cond_18

    .line 499
    .line 500
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->k()Lcom/google/protobuf/z0;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    goto :goto_a

    .line 505
    :cond_18
    move-object v0, v1

    .line 506
    :goto_a
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 507
    .line 508
    goto :goto_b

    .line 509
    :cond_19
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 510
    .line 511
    iget-object v2, p1, Lcom/google/protobuf/p$i;->j:Ljava/util/List;

    .line 512
    .line 513
    invoke-virtual {v0, v2}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 514
    .line 515
    .line 516
    :cond_1a
    :goto_b
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 517
    .line 518
    if-nez v0, :cond_1d

    .line 519
    .line 520
    iget-object v0, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 521
    .line 522
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 523
    .line 524
    .line 525
    move-result v0

    .line 526
    if-nez v0, :cond_20

    .line 527
    .line 528
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 529
    .line 530
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 531
    .line 532
    .line 533
    move-result v0

    .line 534
    if-eqz v0, :cond_1b

    .line 535
    .line 536
    iget-object v0, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 537
    .line 538
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 539
    .line 540
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 541
    .line 542
    and-int/lit16 v0, v0, -0x101

    .line 543
    .line 544
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 545
    .line 546
    goto :goto_c

    .line 547
    :cond_1b
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 548
    .line 549
    and-int/lit16 v0, v0, 0x100

    .line 550
    .line 551
    if-nez v0, :cond_1c

    .line 552
    .line 553
    new-instance v0, Ljava/util/ArrayList;

    .line 554
    .line 555
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 556
    .line 557
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 558
    .line 559
    .line 560
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 561
    .line 562
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 563
    .line 564
    or-int/lit16 v0, v0, 0x100

    .line 565
    .line 566
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 567
    .line 568
    :cond_1c
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 569
    .line 570
    iget-object v1, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 571
    .line 572
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 573
    .line 574
    .line 575
    :goto_c
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 576
    .line 577
    .line 578
    goto :goto_d

    .line 579
    :cond_1d
    iget-object v0, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 580
    .line 581
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 582
    .line 583
    .line 584
    move-result v0

    .line 585
    if-nez v0, :cond_20

    .line 586
    .line 587
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 588
    .line 589
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 590
    .line 591
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 592
    .line 593
    .line 594
    move-result v0

    .line 595
    if-eqz v0, :cond_1f

    .line 596
    .line 597
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 598
    .line 599
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 600
    .line 601
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 602
    .line 603
    iget-object v0, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 604
    .line 605
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 606
    .line 607
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 608
    .line 609
    and-int/lit16 v0, v0, -0x101

    .line 610
    .line 611
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 612
    .line 613
    sget-boolean v0, Lcom/google/protobuf/I;->alwaysUseFieldBuilders:Z

    .line 614
    .line 615
    if-eqz v0, :cond_1e

    .line 616
    .line 617
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->h()Lcom/google/protobuf/z0;

    .line 618
    .line 619
    .line 620
    move-result-object v1

    .line 621
    :cond_1e
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 622
    .line 623
    goto :goto_d

    .line 624
    :cond_1f
    iget-object v0, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 625
    .line 626
    iget-object v1, p1, Lcom/google/protobuf/p$i;->k:Ljava/util/List;

    .line 627
    .line 628
    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 629
    .line 630
    .line 631
    :cond_20
    :goto_d
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->hasOptions()Z

    .line 632
    .line 633
    .line 634
    move-result v0

    .line 635
    if-eqz v0, :cond_23

    .line 636
    .line 637
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->a()Lcom/google/protobuf/p$j;

    .line 638
    .line 639
    .line 640
    move-result-object v0

    .line 641
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->M:Lcom/google/protobuf/C0;

    .line 642
    .line 643
    if-nez v1, :cond_22

    .line 644
    .line 645
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 646
    .line 647
    and-int/lit16 v2, v1, 0x200

    .line 648
    .line 649
    if-eqz v2, :cond_21

    .line 650
    .line 651
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->L:Lcom/google/protobuf/p$j;

    .line 652
    .line 653
    if-eqz v2, :cond_21

    .line 654
    .line 655
    sget-object v3, Lcom/google/protobuf/p$j;->a0:Lcom/google/protobuf/p$j;

    .line 656
    .line 657
    if-eq v2, v3, :cond_21

    .line 658
    .line 659
    or-int/lit16 v1, v1, 0x200

    .line 660
    .line 661
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 662
    .line 663
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 664
    .line 665
    .line 666
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->j()Lcom/google/protobuf/C0;

    .line 667
    .line 668
    .line 669
    move-result-object v1

    .line 670
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 671
    .line 672
    .line 673
    move-result-object v1

    .line 674
    check-cast v1, Lcom/google/protobuf/p$j$b;

    .line 675
    .line 676
    invoke-virtual {v1, v0}, Lcom/google/protobuf/p$j$b;->m(Lcom/google/protobuf/p$j;)V

    .line 677
    .line 678
    .line 679
    goto :goto_e

    .line 680
    :cond_21
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->L:Lcom/google/protobuf/p$j;

    .line 681
    .line 682
    goto :goto_e

    .line 683
    :cond_22
    invoke-virtual {v1, v0}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 684
    .line 685
    .line 686
    :goto_e
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 687
    .line 688
    or-int/lit16 v0, v0, 0x200

    .line 689
    .line 690
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 691
    .line 692
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 693
    .line 694
    .line 695
    :cond_23
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->f()Z

    .line 696
    .line 697
    .line 698
    move-result v0

    .line 699
    if-eqz v0, :cond_26

    .line 700
    .line 701
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->c()Lcom/google/protobuf/p$r;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    iget-object v1, p0, Lcom/google/protobuf/p$i$b;->T:Lcom/google/protobuf/C0;

    .line 706
    .line 707
    if-nez v1, :cond_25

    .line 708
    .line 709
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 710
    .line 711
    and-int/lit16 v2, v1, 0x400

    .line 712
    .line 713
    if-eqz v2, :cond_24

    .line 714
    .line 715
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->Q:Lcom/google/protobuf/p$r;

    .line 716
    .line 717
    if-eqz v2, :cond_24

    .line 718
    .line 719
    sget-object v3, Lcom/google/protobuf/p$r;->c:Lcom/google/protobuf/p$r;

    .line 720
    .line 721
    if-eq v2, v3, :cond_24

    .line 722
    .line 723
    or-int/lit16 v1, v1, 0x400

    .line 724
    .line 725
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 726
    .line 727
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 728
    .line 729
    .line 730
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->l()Lcom/google/protobuf/C0;

    .line 731
    .line 732
    .line 733
    move-result-object v1

    .line 734
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 735
    .line 736
    .line 737
    move-result-object v1

    .line 738
    check-cast v1, Lcom/google/protobuf/p$r$b;

    .line 739
    .line 740
    invoke-virtual {v1, v0}, Lcom/google/protobuf/p$r$b;->c(Lcom/google/protobuf/p$r;)V

    .line 741
    .line 742
    .line 743
    goto :goto_f

    .line 744
    :cond_24
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->Q:Lcom/google/protobuf/p$r;

    .line 745
    .line 746
    goto :goto_f

    .line 747
    :cond_25
    invoke-virtual {v1, v0}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 748
    .line 749
    .line 750
    :goto_f
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 751
    .line 752
    or-int/lit16 v0, v0, 0x400

    .line 753
    .line 754
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 755
    .line 756
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 757
    .line 758
    .line 759
    :cond_26
    invoke-virtual {p1}, Lcom/google/protobuf/p$i;->g()Z

    .line 760
    .line 761
    .line 762
    move-result v0

    .line 763
    if-eqz v0, :cond_27

    .line 764
    .line 765
    iget-object v0, p1, Lcom/google/protobuf/p$i;->y:Ljava/io/Serializable;

    .line 766
    .line 767
    iput-object v0, p0, Lcom/google/protobuf/p$i$b;->U:Ljava/io/Serializable;

    .line 768
    .line 769
    iget v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 770
    .line 771
    or-int/lit16 v0, v0, 0x800

    .line 772
    .line 773
    iput v0, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 774
    .line 775
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 776
    .line 777
    .line 778
    :cond_27
    iget-object p1, p1, Lcom/google/protobuf/I;->unknownFields:Lcom/google/protobuf/M0;

    .line 779
    .line 780
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    .line 781
    .line 782
    .line 783
    move-result-object p1

    .line 784
    check-cast p1, Lcom/google/protobuf/p$i$b;

    .line 785
    .line 786
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 787
    .line 788
    .line 789
    return-void
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 1

    .line 5
    instance-of v0, p1, Lcom/google/protobuf/p$i;

    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lcom/google/protobuf/p$i;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$i$b;->m(Lcom/google/protobuf/p$i;)V

    return-object p0

    .line 7
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$i$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$i$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 1

    .line 8
    instance-of v0, p1, Lcom/google/protobuf/p$i;

    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Lcom/google/protobuf/p$i;

    invoke-virtual {p0, p1}, Lcom/google/protobuf/p$i$b;->m(Lcom/google/protobuf/p$i;)V

    return-object p0

    .line 10
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$i$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/google/protobuf/p$i$b;->n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final n(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :cond_0
    :goto_0
    if-nez v0, :cond_b

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    sparse-switch v1, :sswitch_data_0

    .line 13
    .line 14
    .line 15
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    :sswitch_0
    move v0, v2

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :sswitch_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->U:Ljava/io/Serializable;

    .line 34
    .line 35
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 36
    .line 37
    or-int/lit16 v1, v1, 0x800

    .line 38
    .line 39
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :sswitch_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->f()V

    .line 51
    .line 52
    .line 53
    :goto_1
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-lez v2, :cond_1

    .line 58
    .line 59
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    check-cast v2, Lcom/google/protobuf/J;

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Lcom/google/protobuf/J;->e(I)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :sswitch_3
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->f()V

    .line 80
    .line 81
    .line 82
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->f:Lcom/google/protobuf/K$g;

    .line 83
    .line 84
    check-cast v2, Lcom/google/protobuf/J;

    .line 85
    .line 86
    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->e(I)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :sswitch_4
    invoke-virtual {p1}, Lcom/google/protobuf/i;->x()I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->k(I)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->e()V

    .line 99
    .line 100
    .line 101
    :goto_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->e()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-lez v2, :cond_2

    .line 106
    .line 107
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    check-cast v2, Lcom/google/protobuf/J;

    .line 114
    .line 115
    invoke-virtual {v2, v3}, Lcom/google/protobuf/J;->e(I)V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_2
    invoke-virtual {p1, v1}, Lcom/google/protobuf/i;->j(I)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :sswitch_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->e()V

    .line 128
    .line 129
    .line 130
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->e:Lcom/google/protobuf/K$g;

    .line 131
    .line 132
    check-cast v2, Lcom/google/protobuf/J;

    .line 133
    .line 134
    invoke-virtual {v2, v1}, Lcom/google/protobuf/J;->e(I)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_0

    .line 138
    .line 139
    :sswitch_6
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->l()Lcom/google/protobuf/C0;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 148
    .line 149
    .line 150
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 151
    .line 152
    or-int/lit16 v1, v1, 0x400

    .line 153
    .line 154
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 155
    .line 156
    goto/16 :goto_0

    .line 157
    .line 158
    :sswitch_7
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->j()Lcom/google/protobuf/C0;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 167
    .line 168
    .line 169
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 170
    .line 171
    or-int/lit16 v1, v1, 0x200

    .line 172
    .line 173
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 174
    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :sswitch_8
    sget-object v1, Lcom/google/protobuf/p$g;->L:Lcom/google/protobuf/p$g$a;

    .line 178
    .line 179
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    check-cast v1, Lcom/google/protobuf/p$g;

    .line 184
    .line 185
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->H:Lcom/google/protobuf/z0;

    .line 186
    .line 187
    if-nez v2, :cond_4

    .line 188
    .line 189
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 190
    .line 191
    and-int/lit16 v2, v2, 0x100

    .line 192
    .line 193
    if-nez v2, :cond_3

    .line 194
    .line 195
    new-instance v2, Ljava/util/ArrayList;

    .line 196
    .line 197
    iget-object v3, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 198
    .line 199
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 200
    .line 201
    .line 202
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 203
    .line 204
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 205
    .line 206
    or-int/lit16 v2, v2, 0x100

    .line 207
    .line 208
    iput v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 209
    .line 210
    :cond_3
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->y:Ljava/util/List;

    .line 211
    .line 212
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    goto/16 :goto_0

    .line 216
    .line 217
    :cond_4
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 218
    .line 219
    .line 220
    goto/16 :goto_0

    .line 221
    .line 222
    :sswitch_9
    sget-object v1, Lcom/google/protobuf/p$p;->g:Lcom/google/protobuf/p$p$a;

    .line 223
    .line 224
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    check-cast v1, Lcom/google/protobuf/p$p;

    .line 229
    .line 230
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->x:Lcom/google/protobuf/z0;

    .line 231
    .line 232
    if-nez v2, :cond_6

    .line 233
    .line 234
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 235
    .line 236
    and-int/lit16 v2, v2, 0x80

    .line 237
    .line 238
    if-nez v2, :cond_5

    .line 239
    .line 240
    new-instance v2, Ljava/util/ArrayList;

    .line 241
    .line 242
    iget-object v3, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 243
    .line 244
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 245
    .line 246
    .line 247
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 248
    .line 249
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 250
    .line 251
    or-int/lit16 v2, v2, 0x80

    .line 252
    .line 253
    iput v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 254
    .line 255
    :cond_5
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->l:Ljava/util/List;

    .line 256
    .line 257
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    goto/16 :goto_0

    .line 261
    .line 262
    :cond_6
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 263
    .line 264
    .line 265
    goto/16 :goto_0

    .line 266
    .line 267
    :sswitch_a
    sget-object v1, Lcom/google/protobuf/p$b;->j:Lcom/google/protobuf/p$b$a;

    .line 268
    .line 269
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    check-cast v1, Lcom/google/protobuf/p$b;

    .line 274
    .line 275
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->k:Lcom/google/protobuf/z0;

    .line 276
    .line 277
    if-nez v2, :cond_8

    .line 278
    .line 279
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 280
    .line 281
    and-int/lit8 v2, v2, 0x40

    .line 282
    .line 283
    if-nez v2, :cond_7

    .line 284
    .line 285
    new-instance v2, Ljava/util/ArrayList;

    .line 286
    .line 287
    iget-object v3, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 288
    .line 289
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 290
    .line 291
    .line 292
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 293
    .line 294
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 295
    .line 296
    or-int/lit8 v2, v2, 0x40

    .line 297
    .line 298
    iput v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 299
    .line 300
    :cond_7
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->j:Ljava/util/List;

    .line 301
    .line 302
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    goto/16 :goto_0

    .line 306
    .line 307
    :cond_8
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 308
    .line 309
    .line 310
    goto/16 :goto_0

    .line 311
    .line 312
    :sswitch_b
    sget-object v1, Lcom/google/protobuf/p$a;->H:Lcom/google/protobuf/p$a$a;

    .line 313
    .line 314
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    check-cast v1, Lcom/google/protobuf/p$a;

    .line 319
    .line 320
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->h:Lcom/google/protobuf/z0;

    .line 321
    .line 322
    if-nez v2, :cond_9

    .line 323
    .line 324
    invoke-virtual {p0}, Lcom/google/protobuf/p$i$b;->c()V

    .line 325
    .line 326
    .line 327
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->g:Ljava/util/List;

    .line 328
    .line 329
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    goto/16 :goto_0

    .line 333
    .line 334
    :cond_9
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    .line 335
    .line 336
    .line 337
    goto/16 :goto_0

    .line 338
    .line 339
    :sswitch_c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 344
    .line 345
    and-int/lit8 v2, v2, 0x4

    .line 346
    .line 347
    if-nez v2, :cond_a

    .line 348
    .line 349
    new-instance v2, Lcom/google/protobuf/P;

    .line 350
    .line 351
    iget-object v3, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 352
    .line 353
    invoke-direct {v2, v3}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 354
    .line 355
    .line 356
    iput-object v2, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 357
    .line 358
    iget v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 359
    .line 360
    or-int/lit8 v2, v2, 0x4

    .line 361
    .line 362
    iput v2, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 363
    .line 364
    :cond_a
    iget-object v2, p0, Lcom/google/protobuf/p$i$b;->d:Lcom/google/protobuf/Q;

    .line 365
    .line 366
    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 367
    .line 368
    .line 369
    goto/16 :goto_0

    .line 370
    .line 371
    :sswitch_d
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->c:Ljava/io/Serializable;

    .line 376
    .line 377
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 378
    .line 379
    or-int/lit8 v1, v1, 0x2

    .line 380
    .line 381
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 382
    .line 383
    goto/16 :goto_0

    .line 384
    .line 385
    :sswitch_e
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    iput-object v1, p0, Lcom/google/protobuf/p$i$b;->b:Ljava/io/Serializable;

    .line 390
    .line 391
    iget v1, p0, Lcom/google/protobuf/p$i$b;->a:I

    .line 392
    .line 393
    or-int/2addr v1, v2

    .line 394
    iput v1, p0, Lcom/google/protobuf/p$i$b;->a:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 395
    .line 396
    goto/16 :goto_0

    .line 397
    .line 398
    :goto_3
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    .line 399
    .line 400
    .line 401
    move-result-object p1

    .line 402
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 403
    :goto_4
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 404
    .line 405
    .line 406
    throw p1

    .line 407
    :cond_b
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 408
    .line 409
    .line 410
    return-void

    .line 411
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0xa -> :sswitch_e
        0x12 -> :sswitch_d
        0x1a -> :sswitch_c
        0x22 -> :sswitch_b
        0x2a -> :sswitch_a
        0x32 -> :sswitch_9
        0x3a -> :sswitch_8
        0x42 -> :sswitch_7
        0x4a -> :sswitch_6
        0x50 -> :sswitch_5
        0x52 -> :sswitch_4
        0x58 -> :sswitch_3
        0x5a -> :sswitch_2
        0x62 -> :sswitch_1
    .end sparse-switch
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/google/protobuf/p$i$b;

    return-object p0
.end method

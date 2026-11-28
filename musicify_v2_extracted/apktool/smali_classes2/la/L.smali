.class public final Lla/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic H:Lla/d;

.field public final synthetic a:Z

.field public final synthetic b:LN8/d;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic j:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic k:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic l:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic x:Ljava/lang/String;

.field public final synthetic y:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLN8/d;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Ljava/util/Map;Lla/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LN8/d;",
            "I",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            "I",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Lla/d;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lla/L;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lla/L;->b:LN8/d;

    .line 7
    .line 8
    iput p3, p0, Lla/L;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lla/L;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lla/L;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 13
    .line 14
    iput p6, p0, Lla/L;->f:I

    .line 15
    .line 16
    iput-object p7, p0, Lla/L;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lla/L;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    iput-object p9, p0, Lla/L;->j:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    iput-object p10, p0, Lla/L;->k:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 23
    .line 24
    iput-object p11, p0, Lla/L;->l:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 25
    .line 26
    iput-object p12, p0, Lla/L;->x:Ljava/lang/String;

    .line 27
    .line 28
    iput-object p13, p0, Lla/L;->y:Ljava/util/Map;

    .line 29
    .line 30
    iput-object p14, p0, Lla/L;->H:Lla/d;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v6, p2

    .line 8
    .line 9
    check-cast v6, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$item"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_1
    :goto_0
    const v1, -0x3044b84

    .line 43
    .line 44
    .line 45
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    iget-boolean v1, v0, Lla/L;->a:Z

    .line 49
    .line 50
    iget v8, v0, Lla/L;->c:I

    .line 51
    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    const-string v1, "featured/FEATURED_CONTENT#"

    .line 55
    .line 56
    invoke-static {v8, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    iget-object v2, v0, Lla/L;->b:LN8/d;

    .line 61
    .line 62
    iget v4, v0, Lla/L;->c:I

    .line 63
    .line 64
    iget-object v5, v0, Lla/L;->d:Ljava/lang/String;

    .line 65
    .line 66
    const/4 v7, 0x0

    .line 67
    invoke-static/range {v2 .. v7}, Lla/I;->f(LN8/d;Ljava/lang/String;ILjava/lang/String;Lz0/n;I)V

    .line 68
    .line 69
    .line 70
    :cond_2
    invoke-interface {v6}, Lz0/n;->J()V

    .line 71
    .line 72
    .line 73
    const v1, -0x304283c

    .line 74
    .line 75
    .line 76
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 77
    .line 78
    .line 79
    iget-object v1, v0, Lla/L;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 80
    .line 81
    invoke-static {v1}, Lla/I;->i(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    iget v9, v0, Lla/L;->f:I

    .line 86
    .line 87
    if-eqz v2, :cond_3

    .line 88
    .line 89
    invoke-static {v9}, Lla/I;->n(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    iget-object v2, v0, Lla/L;->b:LN8/d;

    .line 94
    .line 95
    iget v4, v0, Lla/L;->f:I

    .line 96
    .line 97
    iget-object v5, v0, Lla/L;->g:Ljava/lang/String;

    .line 98
    .line 99
    const/4 v7, 0x0

    .line 100
    invoke-static/range {v2 .. v7}, Lla/I;->f(LN8/d;Ljava/lang/String;ILjava/lang/String;Lz0/n;I)V

    .line 101
    .line 102
    .line 103
    :cond_3
    invoke-interface {v6}, Lz0/n;->J()V

    .line 104
    .line 105
    .line 106
    const v2, -0x3040448

    .line 107
    .line 108
    .line 109
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 110
    .line 111
    .line 112
    iget-object v2, v0, Lla/L;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 113
    .line 114
    invoke-interface {v6, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    iget-object v3, v0, Lla/L;->j:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 119
    .line 120
    invoke-interface {v6, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    or-int/2addr v2, v3

    .line 125
    invoke-interface {v6, v8}, Lz0/n;->e(I)Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    or-int/2addr v2, v3

    .line 130
    invoke-interface {v6, v9}, Lz0/n;->e(I)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    or-int/2addr v2, v3

    .line 135
    iget-object v3, v0, Lla/L;->k:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 136
    .line 137
    invoke-interface {v6, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    or-int/2addr v2, v4

    .line 142
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    or-int/2addr v1, v2

    .line 147
    iget-object v2, v0, Lla/L;->l:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 148
    .line 149
    invoke-interface {v6, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    or-int/2addr v1, v2

    .line 154
    iget-object v2, v0, Lla/L;->x:Ljava/lang/String;

    .line 155
    .line 156
    invoke-interface {v6, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    or-int/2addr v1, v2

    .line 161
    iget-object v2, v0, Lla/L;->y:Ljava/util/Map;

    .line 162
    .line 163
    invoke-interface {v6, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    or-int/2addr v1, v4

    .line 168
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    const/4 v5, 0x0

    .line 173
    if-nez v1, :cond_4

    .line 174
    .line 175
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 176
    .line 177
    if-ne v4, v1, :cond_6

    .line 178
    .line 179
    :cond_4
    iget-object v12, v0, Lla/L;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 180
    .line 181
    iget-object v15, v0, Lla/L;->x:Ljava/lang/String;

    .line 182
    .line 183
    invoke-static {v12, v15, v5, v5}, Lla/I;->l(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;II)Z

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    iget-object v11, v0, Lla/L;->H:Lla/d;

    .line 188
    .line 189
    iget-object v14, v0, Lla/L;->g:Ljava/lang/String;

    .line 190
    .line 191
    if-eqz v1, :cond_5

    .line 192
    .line 193
    new-instance v10, Lla/J;

    .line 194
    .line 195
    iget-object v13, v0, Lla/L;->l:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 196
    .line 197
    move-object/from16 v16, v2

    .line 198
    .line 199
    invoke-direct/range {v10 .. v16}, Lla/J;-><init>(Lla/d;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 200
    .line 201
    .line 202
    :goto_1
    move-object/from16 v24, v10

    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_5
    const/4 v10, 0x0

    .line 206
    goto :goto_1

    .line 207
    :goto_2
    new-instance v15, Lla/k2;

    .line 208
    .line 209
    new-instance v1, La9/q;

    .line 210
    .line 211
    iget-object v2, v0, Lla/L;->d:Ljava/lang/String;

    .line 212
    .line 213
    invoke-direct {v1, v11, v2, v8}, La9/q;-><init>(Lla/d;Ljava/lang/String;I)V

    .line 214
    .line 215
    .line 216
    new-instance v2, Lcb/b1;

    .line 217
    .line 218
    invoke-direct {v2, v11, v8, v3}, Lcb/b1;-><init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 219
    .line 220
    .line 221
    new-instance v3, LU5/G;

    .line 222
    .line 223
    const/16 v4, 0xa

    .line 224
    .line 225
    invoke-direct {v3, v11, v4}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 226
    .line 227
    .line 228
    new-instance v4, LF7/m;

    .line 229
    .line 230
    const/16 v7, 0xc

    .line 231
    .line 232
    invoke-direct {v4, v11, v7}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 233
    .line 234
    .line 235
    new-instance v7, LZ2/c;

    .line 236
    .line 237
    const/4 v8, 0x2

    .line 238
    invoke-direct {v7, v9, v8, v11, v14}, LZ2/c;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    new-instance v8, Lla/K;

    .line 242
    .line 243
    invoke-direct {v8, v11, v9, v12}, Lla/K;-><init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 244
    .line 245
    .line 246
    invoke-static {v9}, Lla/I;->n(I)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v25

    .line 250
    iget-object v9, v0, Lla/L;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 251
    .line 252
    iget-object v0, v0, Lla/L;->j:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 253
    .line 254
    move-object/from16 v17, v0

    .line 255
    .line 256
    move-object/from16 v18, v1

    .line 257
    .line 258
    move-object/from16 v19, v2

    .line 259
    .line 260
    move-object/from16 v20, v3

    .line 261
    .line 262
    move-object/from16 v21, v4

    .line 263
    .line 264
    move-object/from16 v22, v7

    .line 265
    .line 266
    move-object/from16 v23, v8

    .line 267
    .line 268
    move-object/from16 v16, v9

    .line 269
    .line 270
    invoke-direct/range {v15 .. v25}, Lla/k2;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;La9/q;Lcb/b1;LU5/G;LF7/m;LZ2/c;Lla/K;Lla/J;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    invoke-interface {v6, v15}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    move-object v4, v15

    .line 277
    :cond_6
    check-cast v4, Lla/k2;

    .line 278
    .line 279
    invoke-interface {v6}, Lz0/n;->J()V

    .line 280
    .line 281
    .line 282
    invoke-static {v4, v6, v5}, Lla/f2;->e(Lla/k2;Lz0/n;I)V

    .line 283
    .line 284
    .line 285
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 286
    .line 287
    return-object v0
.end method

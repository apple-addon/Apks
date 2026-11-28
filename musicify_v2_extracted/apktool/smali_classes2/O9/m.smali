.class public final LO9/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

.field public final synthetic d:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:I

.field public final synthetic h:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLjava/util/List;Lcom/apple/android/music/mediaapi/models/EditorialElement;Lkotlin/jvm/internal/F;Loi/a;Loi/q;ILoi/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/EditorialElement;",
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;I",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LO9/m;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, LO9/m;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LO9/m;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 9
    .line 10
    iput-object p4, p0, LO9/m;->d:Lkotlin/jvm/internal/F;

    .line 11
    .line 12
    iput-object p5, p0, LO9/m;->e:Loi/a;

    .line 13
    .line 14
    iput-object p6, p0, LO9/m;->f:Loi/q;

    .line 15
    .line 16
    iput p7, p0, LO9/m;->g:I

    .line 17
    .line 18
    iput-object p8, p0, LO9/m;->h:Loi/q;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x3

    .line 16
    and-int/2addr v1, v2

    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v1, v3, :cond_0

    .line 19
    .line 20
    invoke-interface {v15}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    :cond_0
    move v1, v3

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-interface {v15}, Lz0/n;->I()V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_b

    .line 32
    .line 33
    :goto_0
    iget-object v3, v0, LO9/m;->b:Ljava/util/List;

    .line 34
    .line 35
    iget-boolean v4, v0, LO9/m;->a:Z

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v6, 0x1

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    invoke-static {v3}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    const/16 v7, 0x9

    .line 54
    .line 55
    if-ne v4, v7, :cond_2

    .line 56
    .line 57
    move v4, v6

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move v4, v5

    .line 60
    :goto_1
    iget-object v7, v0, LO9/m;->c:Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 61
    .line 62
    move v8, v1

    .line 63
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    .line 73
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    if-eqz v10, :cond_3

    .line 78
    .line 79
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v10

    .line 87
    goto :goto_2

    .line 88
    :cond_3
    const/4 v10, 0x0

    .line 89
    :goto_2
    const/16 v11, 0x147

    .line 90
    .line 91
    if-nez v10, :cond_4

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_4
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result v12

    .line 98
    const/16 v13, 0x13c

    .line 99
    .line 100
    if-ne v12, v13, :cond_5

    .line 101
    .line 102
    sget-object v9, LW8/c;->a:LW8/c;

    .line 103
    .line 104
    goto :goto_6

    .line 105
    :cond_5
    :goto_3
    if-nez v10, :cond_6

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_6
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    if-ne v10, v11, :cond_7

    .line 113
    .line 114
    sget-object v9, LW8/c;->a:LW8/c;

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_7
    :goto_4
    invoke-static {v7, v9}, Loa/g;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    if-nez v10, :cond_a

    .line 122
    .line 123
    invoke-static {v7, v9}, Loa/g;->f(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    if-eqz v10, :cond_8

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_8
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    sget-object v10, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 135
    .line 136
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v10

    .line 140
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v9

    .line 144
    if-eqz v9, :cond_9

    .line 145
    .line 146
    sget-object v9, LW8/c;->c:LW8/c;

    .line 147
    .line 148
    goto :goto_6

    .line 149
    :cond_9
    sget-object v9, LW8/c;->b:LW8/c;

    .line 150
    .line 151
    goto :goto_6

    .line 152
    :cond_a
    :goto_5
    sget-object v9, LW8/c;->a:LW8/c;

    .line 153
    .line 154
    :goto_6
    invoke-static {v3}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v10

    .line 158
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 159
    .line 160
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v12

    .line 164
    if-eqz v12, :cond_b

    .line 165
    .line 166
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    move-result v12

    .line 170
    if-ne v12, v11, :cond_b

    .line 171
    .line 172
    const/4 v2, 0x4

    .line 173
    goto :goto_7

    .line 174
    :cond_b
    invoke-static {v7, v10}, Loa/g;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 175
    .line 176
    .line 177
    move-result v12

    .line 178
    if-eqz v12, :cond_c

    .line 179
    .line 180
    goto :goto_7

    .line 181
    :cond_c
    invoke-static {v7, v10}, Loa/g;->f(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 182
    .line 183
    .line 184
    move-result v10

    .line 185
    if-eqz v10, :cond_d

    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_d
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    const-string v10, "expanded"

    .line 193
    .line 194
    invoke-static {v2, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    if-eqz v2, :cond_e

    .line 199
    .line 200
    move v2, v8

    .line 201
    goto :goto_7

    .line 202
    :cond_e
    move v2, v6

    .line 203
    :goto_7
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    if-eqz v8, :cond_f

    .line 208
    .line 209
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 210
    .line 211
    .line 212
    move-result v8

    .line 213
    if-ne v8, v11, :cond_f

    .line 214
    .line 215
    goto :goto_8

    .line 216
    :cond_f
    if-eqz v4, :cond_10

    .line 217
    .line 218
    :goto_8
    move v4, v6

    .line 219
    goto :goto_9

    .line 220
    :cond_10
    move v4, v6

    .line 221
    move v6, v5

    .line 222
    :goto_9
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    if-eqz v7, :cond_11

    .line 227
    .line 228
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 229
    .line 230
    .line 231
    move-result v7

    .line 232
    if-ne v7, v11, :cond_11

    .line 233
    .line 234
    move v8, v4

    .line 235
    goto :goto_a

    .line 236
    :cond_11
    move v8, v5

    .line 237
    :goto_a
    iget-object v4, v0, LO9/m;->d:Lkotlin/jvm/internal/F;

    .line 238
    .line 239
    iget-object v5, v4, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 240
    .line 241
    check-cast v5, Ljava/lang/String;

    .line 242
    .line 243
    new-instance v12, LO9/k;

    .line 244
    .line 245
    iget-object v7, v0, LO9/m;->f:Loi/q;

    .line 246
    .line 247
    iget v10, v0, LO9/m;->g:I

    .line 248
    .line 249
    invoke-direct {v12, v7, v10, v4}, LO9/k;-><init>(Loi/q;ILkotlin/jvm/internal/F;)V

    .line 250
    .line 251
    .line 252
    new-instance v13, LO9/l;

    .line 253
    .line 254
    iget-object v7, v0, LO9/m;->h:Loi/q;

    .line 255
    .line 256
    invoke-direct {v13, v7, v4}, LO9/l;-><init>(Loi/q;Lkotlin/jvm/internal/F;)V

    .line 257
    .line 258
    .line 259
    const/16 v17, 0x0

    .line 260
    .line 261
    const/16 v18, 0x90d

    .line 262
    .line 263
    const/4 v4, 0x0

    .line 264
    move-object v7, v4

    .line 265
    move-object v4, v9

    .line 266
    move-object v9, v5

    .line 267
    move v5, v2

    .line 268
    const/4 v2, 0x0

    .line 269
    move-object v10, v7

    .line 270
    const/4 v7, 0x0

    .line 271
    move-object v11, v10

    .line 272
    const/4 v10, 0x0

    .line 273
    move-object v14, v11

    .line 274
    iget-object v11, v0, LO9/m;->e:Loi/a;

    .line 275
    .line 276
    iget-boolean v0, v0, LO9/m;->a:Z

    .line 277
    .line 278
    const/16 v16, 0x0

    .line 279
    .line 280
    move-object/from16 v19, v14

    .line 281
    .line 282
    move v14, v0

    .line 283
    move-object/from16 v0, v19

    .line 284
    .line 285
    invoke-static/range {v0 .. v18}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 286
    .line 287
    .line 288
    :goto_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 289
    .line 290
    return-object v0
.end method

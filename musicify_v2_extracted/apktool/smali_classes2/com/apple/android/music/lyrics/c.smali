.class public final Lcom/apple/android/music/lyrics/c;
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
.field public final synthetic a:Lcom/apple/android/music/lyrics/StaticLyricsFragment;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/lyrics/StaticLyricsFragment;Ljava/lang/String;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/lyrics/c;->a:Lcom/apple/android/music/lyrics/StaticLyricsFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/lyrics/c;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/lyrics/c;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/lyrics/c;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object v0, LBa/C;->a:LBa/C;

    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/lyrics/c;->c:Lz0/t0;

    .line 30
    .line 31
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lkotlin/Pair;

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move-object p1, p2

    .line 48
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/lyrics/c;->d:Lz0/t0;

    .line 49
    .line 50
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    const v2, -0x7bba5e2

    .line 60
    .line 61
    .line 62
    invoke-interface {v5, v2}, Lz0/n;->P(I)V

    .line 63
    .line 64
    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    move-object v2, p2

    .line 73
    :goto_2
    if-eqz v2, :cond_9

    .line 74
    .line 75
    iget-object v2, p0, Lcom/apple/android/music/lyrics/c;->a:Lcom/apple/android/music/lyrics/StaticLyricsFragment;

    .line 76
    .line 77
    invoke-static {v2, v5}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iget-object p0, p0, Lcom/apple/android/music/lyrics/c;->b:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {p1, p0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->setTranslation(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    sget-object p1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 92
    .line 93
    invoke-interface {v5, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Landroid/content/res/Resources;

    .line 98
    .line 99
    const v3, 0x43b677c8

    .line 100
    .line 101
    .line 102
    invoke-interface {v5, v3}, Lz0/n;->P(I)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v5, p0}, Lz0/n;->c(Z)Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    invoke-interface {v5, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    or-int/2addr v3, v4

    .line 114
    invoke-interface {v5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    or-int/2addr v3, v4

    .line 119
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    if-nez v3, :cond_4

    .line 124
    .line 125
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 126
    .line 127
    if-ne v4, v3, :cond_8

    .line 128
    .line 129
    :cond_4
    new-instance v3, LSa/d;

    .line 130
    .line 131
    const/4 v4, 0x3

    .line 132
    invoke-direct {v3, v4}, LSa/d;-><init>(I)V

    .line 133
    .line 134
    .line 135
    invoke-static {v3}, Lai/l;->b(Loi/a;)Lai/t;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    const-string v4, "getString(...)"

    .line 140
    .line 141
    if-eqz p0, :cond_6

    .line 142
    .line 143
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 144
    .line 145
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-eqz p0, :cond_5

    .line 150
    .line 151
    invoke-virtual {v3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    check-cast p0, Ljava/util/List;

    .line 156
    .line 157
    new-instance v6, LBa/C$d;

    .line 158
    .line 159
    const v1, 0x7f140650

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    new-instance v11, Lcb/g0;

    .line 170
    .line 171
    const/4 v1, 0x1

    .line 172
    invoke-direct {v11, v2, v1}, Lcb/g0;-><init>(Lz0/t0;I)V

    .line 173
    .line 174
    .line 175
    const v8, 0x7f0805ef

    .line 176
    .line 177
    .line 178
    const/16 v12, 0xc

    .line 179
    .line 180
    const/4 v9, 0x0

    .line 181
    const/4 v10, 0x0

    .line 182
    invoke-direct/range {v6 .. v12}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 183
    .line 184
    .line 185
    invoke-interface {p0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_5
    invoke-virtual {v3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    check-cast p0, Ljava/util/List;

    .line 194
    .line 195
    new-instance v6, LBa/C$d;

    .line 196
    .line 197
    const v1, 0x7f140656

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v7

    .line 204
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    new-instance v11, LBa/z;

    .line 208
    .line 209
    const/4 v1, 0x1

    .line 210
    invoke-direct {v11, v2, v1}, LBa/z;-><init>(Lz0/t0;I)V

    .line 211
    .line 212
    .line 213
    const v8, 0x7f0805ee

    .line 214
    .line 215
    .line 216
    const/16 v12, 0xc

    .line 217
    .line 218
    const/4 v9, 0x0

    .line 219
    const/4 v10, 0x0

    .line 220
    invoke-direct/range {v6 .. v12}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 221
    .line 222
    .line 223
    invoke-interface {p0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    :cond_6
    :goto_3
    invoke-virtual {v3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    check-cast p0, Ljava/util/List;

    .line 231
    .line 232
    new-instance v6, LBa/C$d;

    .line 233
    .line 234
    const v1, 0x7f1409ab

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v7

    .line 241
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    new-instance v11, Lb0/u0;

    .line 245
    .line 246
    const/4 p1, 0x2

    .line 247
    invoke-direct {v11, v2, p1}, Lb0/u0;-><init>(Lz0/t0;I)V

    .line 248
    .line 249
    .line 250
    const v8, 0x7f0805e7

    .line 251
    .line 252
    .line 253
    const/16 v12, 0xc

    .line 254
    .line 255
    const/4 v9, 0x0

    .line 256
    const/4 v10, 0x0

    .line 257
    invoke-direct/range {v6 .. v12}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 258
    .line 259
    .line 260
    invoke-interface {p0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    invoke-virtual {v3}, Lai/t;->isInitialized()Z

    .line 264
    .line 265
    .line 266
    move-result p0

    .line 267
    if-eqz p0, :cond_7

    .line 268
    .line 269
    invoke-virtual {v3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    move-object p2, p0

    .line 274
    check-cast p2, Ljava/util/List;

    .line 275
    .line 276
    :cond_7
    invoke-interface {v5, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    move-object v4, p2

    .line 280
    :cond_8
    move-object p2, v4

    .line 281
    check-cast p2, Ljava/util/List;

    .line 282
    .line 283
    invoke-interface {v5}, Lz0/n;->J()V

    .line 284
    .line 285
    .line 286
    :cond_9
    move-object v1, p2

    .line 287
    invoke-interface {v5}, Lz0/n;->J()V

    .line 288
    .line 289
    .line 290
    const/16 v6, 0x6000

    .line 291
    .line 292
    const/16 v7, 0xe

    .line 293
    .line 294
    const/4 v2, 0x0

    .line 295
    const/4 v3, 0x0

    .line 296
    const/4 v4, 0x0

    .line 297
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 298
    .line 299
    .line 300
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 301
    .line 302
    return-object p0
.end method

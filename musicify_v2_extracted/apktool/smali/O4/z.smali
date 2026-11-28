.class public final synthetic LO4/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LO4/z;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO4/z;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LO4/z;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LO4/z;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lz1/t;

    .line 11
    .line 12
    iget-object p0, v2, Lz1/t;->e:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object v2, v1

    .line 27
    check-cast v2, Lz1/v;

    .line 28
    .line 29
    iget-object v2, v2, Lz1/v;->a:LH1/d;

    .line 30
    .line 31
    invoke-virtual {v2}, LH1/d;->c()F

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-static {p0}, Lbi/o;->s(Ljava/util/List;)I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-gt v0, v3, :cond_2

    .line 40
    .line 41
    move v4, v0

    .line 42
    :goto_0
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    move-object v6, v5

    .line 47
    check-cast v6, Lz1/v;

    .line 48
    .line 49
    iget-object v6, v6, Lz1/v;->a:LH1/d;

    .line 50
    .line 51
    invoke-virtual {v6}, LH1/d;->c()F

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    invoke-static {v2, v6}, Ljava/lang/Float;->compare(FF)I

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-gez v7, :cond_1

    .line 60
    .line 61
    move-object v1, v5

    .line 62
    move v2, v6

    .line 63
    :cond_1
    if-eq v4, v3, :cond_2

    .line 64
    .line 65
    add-int/2addr v4, v0

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    :goto_1
    check-cast v1, Lz1/v;

    .line 68
    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    iget-object p0, v1, Lz1/v;->a:LH1/d;

    .line 72
    .line 73
    invoke-virtual {p0}, LH1/d;->c()F

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    const/4 p0, 0x0

    .line 79
    :goto_2
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :pswitch_0
    sget p0, Lw7/i0;->a:I

    .line 85
    .line 86
    check-cast v2, Loi/a;

    .line 87
    .line 88
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :pswitch_1
    sget-object p0, Lw0/C3;->a:Lz0/T;

    .line 95
    .line 96
    check-cast v2, Lw0/x1;

    .line 97
    .line 98
    invoke-static {v2, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    check-cast p0, Lw0/A3;

    .line 103
    .line 104
    sget-object p0, Lw0/B3;->a:Lv0/b;

    .line 105
    .line 106
    return-object p0

    .line 107
    :pswitch_2
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Error;

    .line 108
    .line 109
    if-eqz v2, :cond_4

    .line 110
    .line 111
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    goto :goto_3

    .line 116
    :cond_4
    move-object p0, v1

    .line 117
    :goto_3
    if-eqz v2, :cond_5

    .line 118
    .line 119
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    goto :goto_4

    .line 124
    :cond_5
    move-object v0, v1

    .line 125
    :goto_4
    if-eqz v2, :cond_6

    .line 126
    .line 127
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Error;->getDetail()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    :cond_6
    new-instance v2, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    const-string v3, "createProfile(): rejected status="

    .line 134
    .line 135
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string p0, " code="

    .line 142
    .line 143
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string p0, " detail="

    .line 150
    .line 151
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    return-object p0

    .line 162
    :pswitch_3
    check-cast v2, Lxh/Q;

    .line 163
    .line 164
    invoke-virtual {v2}, Lxh/Q;->b()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    check-cast p0, Lcom/apple/android/music/ui/modal/u0;

    .line 169
    .line 170
    return-object p0

    .line 171
    :pswitch_4
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 172
    .line 173
    check-cast v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 174
    .line 175
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->consumeAutoPlay()V

    .line 180
    .line 181
    .line 182
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object p0

    .line 185
    :pswitch_5
    check-cast v2, LO1/k;

    .line 186
    .line 187
    invoke-virtual {v2}, LO1/k;->c()J

    .line 188
    .line 189
    .line 190
    move-result-wide v0

    .line 191
    new-instance p0, LO1/j;

    .line 192
    .line 193
    invoke-direct {p0, v0, v1}, LO1/j;-><init>(J)V

    .line 194
    .line 195
    .line 196
    return-object p0

    .line 197
    :pswitch_6
    check-cast v2, LI/c;

    .line 198
    .line 199
    invoke-virtual {v2}, LI/c;->d()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    check-cast p0, Ljava/lang/Number;

    .line 204
    .line 205
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    return-object p0

    .line 214
    :pswitch_7
    check-cast v2, Loi/l;

    .line 215
    .line 216
    if-eqz v2, :cond_7

    .line 217
    .line 218
    sget-object p0, LSb/P1;->Start:LSb/P1;

    .line 219
    .line 220
    invoke-interface {v2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 224
    .line 225
    return-object p0

    .line 226
    :pswitch_8
    check-cast v2, LO4/E;

    .line 227
    .line 228
    iget-object p0, v2, LO4/E;->a:Ljava/lang/String;

    .line 229
    .line 230
    if-eqz p0, :cond_9

    .line 231
    .line 232
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    const-string v2, "parse(...)"

    .line 237
    .line 238
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0}, Landroid/net/Uri;->getFragment()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    if-nez v0, :cond_8

    .line 246
    .line 247
    goto :goto_5

    .line 248
    :cond_8
    new-instance v0, Ljava/util/ArrayList;

    .line 249
    .line 250
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 251
    .line 252
    .line 253
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p0}, Landroid/net/Uri;->getFragment()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    new-instance v1, Ljava/lang/StringBuilder;

    .line 265
    .line 266
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 267
    .line 268
    .line 269
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    invoke-static {p0, v0, v1}, LO4/E;->a(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/StringBuilder;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    new-instance v1, Lkotlin/Pair;

    .line 280
    .line 281
    invoke-direct {v1, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    :cond_9
    :goto_5
    return-object v1

    .line 285
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

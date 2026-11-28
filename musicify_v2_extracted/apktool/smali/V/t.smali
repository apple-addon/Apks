.class public final synthetic LV/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LV/t;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LV/t;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LV/t;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    iget v0, p0, LV/t;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LV/t;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MusicSummaries;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MusicSummaries;->unwrapEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object p0, p0, LV/t;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Loi/l;

    .line 17
    .line 18
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    iget-object v0, p0, LV/t;->b:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lsa/l;

    .line 27
    .line 28
    iget-object v0, v0, Lsa/l;->d:Lwc/b;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    iget-object p0, p0, LV/t;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Lpa/a;

    .line 35
    .line 36
    iget-object v1, p0, Lpa/a;->a:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v2, p0, Lpa/a;->d:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v3, p0, Lpa/a;->b:Ljava/lang/String;

    .line 41
    .line 42
    iget-object p0, p0, Lpa/a;->c:Ljava/lang/String;

    .line 43
    .line 44
    invoke-interface {v0, v1, v3, p0, v2}, Lwc/b;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_0
    const-string p0, "groupActivities"

    .line 51
    .line 52
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const/4 p0, 0x0

    .line 56
    throw p0

    .line 57
    :pswitch_1
    iget-object v0, p0, LV/t;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Lla/d;

    .line 60
    .line 61
    iget-object v0, v0, Lla/d;->e:LGj/l;

    .line 62
    .line 63
    iget-object p0, p0, LV/t;->c:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 66
    .line 67
    invoke-virtual {v0, p0}, LGj/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_2
    iget-object v0, p0, LV/t;->b:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, Ll0/m1;

    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    iget-object v1, v0, Ll0/m1;->a:Lk0/e;

    .line 81
    .line 82
    invoke-virtual {v1}, Lk0/e;->b()Lk0/b;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iget-object v0, v0, Ll0/m1;->e:Lz0/C0;

    .line 87
    .line 88
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Ll0/G0;

    .line 93
    .line 94
    new-instance v2, Ll0/D0;

    .line 95
    .line 96
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 97
    .line 98
    .line 99
    const/16 v3, 0x1e

    .line 100
    .line 101
    new-array v3, v3, [I

    .line 102
    .line 103
    iput-object v3, v2, Ll0/D0;->a:[I

    .line 104
    .line 105
    new-instance v3, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    const/4 v4, 0x0

    .line 111
    move v5, v4

    .line 112
    move v6, v5

    .line 113
    :goto_0
    iget-object v7, v1, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 114
    .line 115
    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    if-ge v4, v7, :cond_2

    .line 120
    .line 121
    invoke-static {v1, v4}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    iget-object v8, p0, LV/t;->c:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v8, Ll0/o;

    .line 128
    .line 129
    invoke-interface {v8, v6, v7}, Ll0/o;->a(II)I

    .line 130
    .line 131
    .line 132
    move-result v8

    .line 133
    invoke-static {v7}, Ljava/lang/Character;->charCount(I)I

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    if-eq v8, v7, :cond_1

    .line 138
    .line 139
    invoke-static {v8}, Ljava/lang/Character;->charCount(I)I

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    .line 148
    .line 149
    .line 150
    move-result v10

    .line 151
    add-int/2addr v10, v9

    .line 152
    invoke-virtual {v2, v7, v10, v5}, Ll0/D0;->c(III)V

    .line 153
    .line 154
    .line 155
    const/4 v5, 0x1

    .line 156
    :cond_1
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    add-int/2addr v4, v9

    .line 160
    add-int/lit8 v6, v6, 0x1

    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_2
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    const-string v3, "toString(...)"

    .line 168
    .line 169
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    if-eqz v5, :cond_3

    .line 173
    .line 174
    move-object v7, p0

    .line 175
    goto :goto_1

    .line 176
    :cond_3
    move-object v7, v1

    .line 177
    :goto_1
    const/4 p0, 0x0

    .line 178
    if-ne v7, v1, :cond_4

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_4
    iget-wide v3, v1, Lk0/b;->d:J

    .line 182
    .line 183
    invoke-static {v3, v4, v2, v0}, Ll0/m1$a;->a(JLl0/D0;Ll0/G0;)J

    .line 184
    .line 185
    .line 186
    move-result-wide v8

    .line 187
    iget-object v1, v1, Lk0/b;->e:Lz1/W;

    .line 188
    .line 189
    if-eqz v1, :cond_5

    .line 190
    .line 191
    iget-wide v3, v1, Lz1/W;->a:J

    .line 192
    .line 193
    invoke-static {v3, v4, v2, v0}, Ll0/m1$a;->a(JLl0/D0;Ll0/G0;)J

    .line 194
    .line 195
    .line 196
    move-result-wide v0

    .line 197
    new-instance p0, Lz1/W;

    .line 198
    .line 199
    invoke-direct {p0, v0, v1}, Lz1/W;-><init>(J)V

    .line 200
    .line 201
    .line 202
    :cond_5
    move-object v10, p0

    .line 203
    new-instance v6, Lk0/b;

    .line 204
    .line 205
    const/4 v11, 0x0

    .line 206
    const/16 v14, 0x38

    .line 207
    .line 208
    const/4 v12, 0x0

    .line 209
    const/4 v13, 0x0

    .line 210
    invoke-direct/range {v6 .. v14}, Lk0/b;-><init>(Ljava/lang/CharSequence;JLz1/W;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;I)V

    .line 211
    .line 212
    .line 213
    new-instance p0, Ll0/m1$b;

    .line 214
    .line 215
    invoke-direct {p0, v6, v2}, Ll0/m1$b;-><init>(Lk0/b;Ll0/D0;)V

    .line 216
    .line 217
    .line 218
    :goto_2
    return-object p0

    .line 219
    :pswitch_3
    sget-object v0, Lbi/z;->a:Lbi/z;

    .line 220
    .line 221
    iget-object v1, p0, LV/t;->c:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v1, Lz0/t0;

    .line 224
    .line 225
    invoke-interface {v1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 229
    .line 230
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DELETE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 231
    .line 232
    const/4 v10, 0x0

    .line 233
    const/4 v11, 0x0

    .line 234
    iget-object p0, p0, LV/t;->b:Ljava/lang/Object;

    .line 235
    .line 236
    move-object v2, p0

    .line 237
    check-cast v2, LN8/q;

    .line 238
    .line 239
    const-string v5, "Clear"

    .line 240
    .line 241
    const/4 v6, 0x0

    .line 242
    const/4 v7, 0x0

    .line 243
    const/4 v8, 0x0

    .line 244
    const/4 v9, 0x0

    .line 245
    const/16 v12, 0x3e0

    .line 246
    .line 247
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 248
    .line 249
    .line 250
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 251
    .line 252
    return-object p0

    .line 253
    :pswitch_4
    iget-object v0, p0, LV/t;->b:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast v0, Lz0/M;

    .line 256
    .line 257
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    check-cast v0, LV/m;

    .line 262
    .line 263
    new-instance v1, LW/z0;

    .line 264
    .line 265
    iget-object p0, p0, LV/t;->c:Ljava/lang/Object;

    .line 266
    .line 267
    check-cast p0, LV/Z;

    .line 268
    .line 269
    iget-object v2, p0, LV/Z;->d:LV/N;

    .line 270
    .line 271
    iget-object v2, v2, LV/N;->e:LW/a0;

    .line 272
    .line 273
    invoke-virtual {v2}, LW/a0;->getValue()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    check-cast v2, Lui/f;

    .line 278
    .line 279
    invoke-direct {v1, v2, v0}, LW/z0;-><init>(Lui/f;LW/r;)V

    .line 280
    .line 281
    .line 282
    new-instance v2, LV/r;

    .line 283
    .line 284
    invoke-direct {v2, p0, v0, v1}, LV/r;-><init>(LV/Z;LV/m;LW/z0;)V

    .line 285
    .line 286
    .line 287
    return-object v2

    .line 288
    nop

    .line 289
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

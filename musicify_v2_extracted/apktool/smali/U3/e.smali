.class public final synthetic LU3/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LTf/j;


# instance fields
.field public final synthetic a:LU3/n;

.field public final synthetic b:LU3/n$d;


# direct methods
.method public synthetic constructor <init>(LU3/n;LU3/n$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU3/e;->a:LU3/n;

    .line 5
    .line 6
    iput-object p2, p0, LU3/e;->b:LU3/n$d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Z
    .locals 10

    .line 1
    const-string v0, "audio/ac4"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "audio/eac3-joc"

    .line 6
    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, -0x1

    .line 9
    check-cast p1, Lz3/r;

    .line 10
    .line 11
    iget-object v6, p0, LU3/e;->a:LU3/n;

    .line 12
    .line 13
    iget-object p0, p0, LU3/e;->b:LU3/n$d;

    .line 14
    .line 15
    iget-boolean p0, p0, LU3/n$d;->A0:Z

    .line 16
    .line 17
    if-eqz p0, :cond_e

    .line 18
    .line 19
    iget-object p0, v6, LU3/n;->j:Ljava/lang/Boolean;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_e

    .line 28
    .line 29
    :cond_0
    iget p0, p1, Lz3/r;->G:I

    .line 30
    .line 31
    if-eq p0, v5, :cond_e

    .line 32
    .line 33
    if-le p0, v4, :cond_e

    .line 34
    .line 35
    const/16 p0, 0x20

    .line 36
    .line 37
    iget-object v7, p1, Lz3/r;->o:Ljava/lang/String;

    .line 38
    .line 39
    if-nez v7, :cond_1

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    sparse-switch v8, :sswitch_data_0

    .line 47
    .line 48
    .line 49
    :goto_0
    move v8, v5

    .line 50
    goto :goto_1

    .line 51
    :sswitch_0
    const-string v8, "audio/eac3"

    .line 52
    .line 53
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    if-nez v8, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    const/4 v8, 0x3

    .line 61
    goto :goto_1

    .line 62
    :sswitch_1
    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-nez v8, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    move v8, v4

    .line 70
    goto :goto_1

    .line 71
    :sswitch_2
    const-string v8, "audio/ac3"

    .line 72
    .line 73
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-nez v8, :cond_4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    move v8, v1

    .line 81
    goto :goto_1

    .line 82
    :sswitch_3
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    if-nez v8, :cond_5

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_5
    move v8, v2

    .line 90
    :goto_1
    packed-switch v8, :pswitch_data_0

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :pswitch_0
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 95
    .line 96
    if-lt v8, p0, :cond_e

    .line 97
    .line 98
    iget-object v8, v6, LU3/n;->h:LW3/j;

    .line 99
    .line 100
    if-eqz v8, :cond_e

    .line 101
    .line 102
    iget-boolean v8, v8, LW3/j;->b:Z

    .line 103
    .line 104
    if-eqz v8, :cond_e

    .line 105
    .line 106
    :goto_2
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 107
    .line 108
    if-lt v8, p0, :cond_d

    .line 109
    .line 110
    iget-object p0, v6, LU3/n;->h:LW3/j;

    .line 111
    .line 112
    if-eqz p0, :cond_d

    .line 113
    .line 114
    iget-boolean v8, p0, LW3/j;->b:Z

    .line 115
    .line 116
    if-eqz v8, :cond_d

    .line 117
    .line 118
    iget-object p0, p0, LW3/j;->a:Landroid/media/Spatializer;

    .line 119
    .line 120
    if-eqz p0, :cond_d

    .line 121
    .line 122
    invoke-static {p0}, LW3/e;->a(Landroid/media/Spatializer;)Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    if-eqz p0, :cond_d

    .line 127
    .line 128
    iget-object p0, v6, LU3/n;->h:LW3/j;

    .line 129
    .line 130
    iget-object p0, p0, LW3/j;->a:Landroid/media/Spatializer;

    .line 131
    .line 132
    if-eqz p0, :cond_d

    .line 133
    .line 134
    invoke-static {p0}, LW3/f;->a(Landroid/media/Spatializer;)Z

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    if-eqz p0, :cond_d

    .line 139
    .line 140
    iget-object p0, v6, LU3/n;->h:LW3/j;

    .line 141
    .line 142
    iget-object v6, v6, LU3/n;->i:Lz3/f;

    .line 143
    .line 144
    iget-object v8, p0, LW3/j;->a:Landroid/media/Spatializer;

    .line 145
    .line 146
    if-eqz v8, :cond_a

    .line 147
    .line 148
    iget-boolean v9, p0, LW3/j;->b:Z

    .line 149
    .line 150
    if-eqz v9, :cond_a

    .line 151
    .line 152
    invoke-static {v8}, LW3/e;->a(Landroid/media/Spatializer;)Z

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-eqz v8, :cond_a

    .line 157
    .line 158
    iget-object v8, p0, LW3/j;->a:Landroid/media/Spatializer;

    .line 159
    .line 160
    if-eqz v8, :cond_a

    .line 161
    .line 162
    invoke-static {v8}, LW3/f;->a(Landroid/media/Spatializer;)Z

    .line 163
    .line 164
    .line 165
    move-result v8

    .line 166
    if-eqz v8, :cond_a

    .line 167
    .line 168
    invoke-static {v7, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    iget v8, p1, Lz3/r;->G:I

    .line 173
    .line 174
    if-eqz v3, :cond_6

    .line 175
    .line 176
    const/16 v0, 0x10

    .line 177
    .line 178
    if-ne v8, v0, :cond_9

    .line 179
    .line 180
    const/16 v8, 0xc

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_6
    const-string v3, "audio/iamf"

    .line 184
    .line 185
    invoke-static {v7, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-eqz v3, :cond_7

    .line 190
    .line 191
    if-ne v8, v5, :cond_9

    .line 192
    .line 193
    const/4 v8, 0x6

    .line 194
    goto :goto_3

    .line 195
    :cond_7
    invoke-static {v7, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_9

    .line 200
    .line 201
    const/16 v0, 0x12

    .line 202
    .line 203
    if-eq v8, v0, :cond_8

    .line 204
    .line 205
    const/16 v0, 0x15

    .line 206
    .line 207
    if-ne v8, v0, :cond_9

    .line 208
    .line 209
    :cond_8
    const/16 v8, 0x18

    .line 210
    .line 211
    :cond_9
    :goto_3
    invoke-static {v8}, LC3/d0;->r(I)I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-nez v0, :cond_b

    .line 216
    .line 217
    new-instance p0, Ljava/lang/StringBuilder;

    .line 218
    .line 219
    const-string v0, "canBeSpatialized() channelMask: CHANNEL_INVALID format: "

    .line 220
    .line 221
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    :cond_a
    move p0, v2

    .line 235
    goto :goto_4

    .line 236
    :cond_b
    new-instance v3, Landroid/media/AudioFormat$Builder;

    .line 237
    .line 238
    invoke-direct {v3}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v3, v4}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    invoke-virtual {v3, v0}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    iget v3, p1, Lz3/r;->H:I

    .line 250
    .line 251
    if-eq v3, v5, :cond_c

    .line 252
    .line 253
    invoke-virtual {v0, v3}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 254
    .line 255
    .line 256
    :cond_c
    iget-object p0, p0, LW3/j;->a:Landroid/media/Spatializer;

    .line 257
    .line 258
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 259
    .line 260
    .line 261
    invoke-static {p0}, LW3/h;->a(Ljava/lang/Object;)Landroid/media/Spatializer;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    invoke-virtual {v6}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {v0}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-static {p0, v3, v0}, LW3/i;->a(Landroid/media/Spatializer;Landroid/media/AudioAttributes;Landroid/media/AudioFormat;)Z

    .line 274
    .line 275
    .line 276
    move-result p0

    .line 277
    new-instance v0, Ljava/lang/StringBuilder;

    .line 278
    .line 279
    const-string v3, "canBeSpatialized() "

    .line 280
    .line 281
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    const-string v3, " format: "

    .line 288
    .line 289
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    invoke-static {p1}, LC3/x;->b(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    :goto_4
    if-eqz p0, :cond_d

    .line 303
    .line 304
    goto :goto_5

    .line 305
    :cond_d
    return v2

    .line 306
    :cond_e
    :goto_5
    return v1

    .line 307
    :sswitch_data_0
    .sparse-switch
        -0x7e929daa -> :sswitch_3
        0xb269698 -> :sswitch_2
        0xb269699 -> :sswitch_1
        0x59ae0c65 -> :sswitch_0
    .end sparse-switch

    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

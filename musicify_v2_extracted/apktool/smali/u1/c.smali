.class public final Lu1/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILz0/n;I)LZ0/c;
    .locals 9

    .line 1
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 10
    .line 11
    invoke-interface {p1, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroid/content/res/Resources;

    .line 16
    .line 17
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->e:Lz0/E1;

    .line 18
    .line 19
    invoke-interface {p1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lu1/d;

    .line 24
    .line 25
    monitor-enter v2

    .line 26
    :try_start_0
    iget-object v3, v2, Lu1/d;->a:LF/B;

    .line 27
    .line 28
    invoke-virtual {v3, p0}, LF/k;->b(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Landroid/util/TypedValue;

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    if-nez v3, :cond_0

    .line 36
    .line 37
    new-instance v3, Landroid/util/TypedValue;

    .line 38
    .line 39
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p0, v3, v4}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 43
    .line 44
    .line 45
    iget-object v5, v2, Lu1/d;->a:LF/B;

    .line 46
    .line 47
    invoke-virtual {v5, p0}, LF/B;->d(I)I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    iget-object v7, v5, LF/k;->c:[Ljava/lang/Object;

    .line 52
    .line 53
    aget-object v8, v7, v6

    .line 54
    .line 55
    iget-object v5, v5, LF/k;->b:[I

    .line 56
    .line 57
    aput p0, v5, v6

    .line 58
    .line 59
    aput-object v3, v7, v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception p0

    .line 63
    goto/16 :goto_4

    .line 64
    .line 65
    :cond_0
    :goto_0
    monitor-exit v2

    .line 66
    iget-object v2, v3, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    if-eqz v2, :cond_6

    .line 70
    .line 71
    const-string v6, ".xml"

    .line 72
    .line 73
    invoke-static {v2, v6}, LGj/A;->H(Ljava/lang/CharSequence;Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-ne v6, v4, :cond_6

    .line 78
    .line 79
    const p2, -0x699b7fa2

    .line 80
    .line 81
    .line 82
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    iget v0, v3, Landroid/util/TypedValue;->changingConfigurations:I

    .line 90
    .line 91
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->d:Lz0/E1;

    .line 92
    .line 93
    invoke-interface {p1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Lu1/b;

    .line 98
    .line 99
    new-instance v3, Lu1/b$b;

    .line 100
    .line 101
    invoke-direct {v3, p2, p0}, Lu1/b$b;-><init>(Landroid/content/res/Resources$Theme;I)V

    .line 102
    .line 103
    .line 104
    iget-object v6, v2, Lu1/b;->a:Ljava/util/HashMap;

    .line 105
    .line 106
    invoke-virtual {v6, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    check-cast v6, Ljava/lang/ref/WeakReference;

    .line 111
    .line 112
    if-eqz v6, :cond_1

    .line 113
    .line 114
    invoke-virtual {v6}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    check-cast v5, Lu1/b$a;

    .line 119
    .line 120
    :cond_1
    if-nez v5, :cond_5

    .line 121
    .line 122
    invoke-virtual {v1, p0}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    :goto_1
    const/4 v6, 0x2

    .line 131
    if-eq v5, v6, :cond_2

    .line 132
    .line 133
    if-eq v5, v4, :cond_2

    .line 134
    .line 135
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    goto :goto_1

    .line 140
    :cond_2
    if-ne v5, v6, :cond_4

    .line 141
    .line 142
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    const-string v5, "vector"

    .line 147
    .line 148
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    if-eqz v4, :cond_3

    .line 153
    .line 154
    invoke-static {p2, v1, p0, v0}, Lu1/f;->a(Landroid/content/res/Resources$Theme;Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Lu1/b$a;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    iget-object p0, v2, Lu1/b;->a:Ljava/util/HashMap;

    .line 159
    .line 160
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 161
    .line 162
    invoke-direct {p2, v5}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 170
    .line 171
    const-string p1, "Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP"

    .line 172
    .line 173
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p0

    .line 177
    :cond_4
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 178
    .line 179
    const-string p1, "No start tag found"

    .line 180
    .line 181
    invoke-direct {p0, p1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw p0

    .line 185
    :cond_5
    :goto_2
    iget-object p0, v5, Lu1/b$a;->a:Lb1/d;

    .line 186
    .line 187
    invoke-static {p0, p1}, Lb1/o;->b(Lb1/d;Lz0/n;)Lb1/n;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-interface {p1}, Lz0/n;->J()V

    .line 192
    .line 193
    .line 194
    return-object p0

    .line 195
    :cond_6
    const v3, -0x69992078

    .line 196
    .line 197
    .line 198
    invoke-interface {p1, v3}, Lz0/n;->P(I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-interface {p1, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    and-int/lit8 v6, p2, 0xe

    .line 210
    .line 211
    xor-int/lit8 v6, v6, 0x6

    .line 212
    .line 213
    const/4 v7, 0x4

    .line 214
    if-le v6, v7, :cond_7

    .line 215
    .line 216
    invoke-interface {p1, p0}, Lz0/n;->e(I)Z

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    if-nez v6, :cond_9

    .line 221
    .line 222
    :cond_7
    and-int/lit8 p2, p2, 0x6

    .line 223
    .line 224
    if-ne p2, v7, :cond_8

    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_8
    const/4 v4, 0x0

    .line 228
    :cond_9
    :goto_3
    or-int p2, v3, v4

    .line 229
    .line 230
    invoke-interface {p1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    or-int/2addr p2, v0

    .line 235
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    if-nez p2, :cond_a

    .line 240
    .line 241
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 242
    .line 243
    if-ne v0, p2, :cond_b

    .line 244
    .line 245
    :cond_a
    :try_start_1
    invoke-virtual {v1, p0, v5}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    const-string p2, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable"

    .line 250
    .line 251
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    check-cast p0, Landroid/graphics/drawable/BitmapDrawable;

    .line 255
    .line 256
    invoke-virtual {p0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    new-instance v0, LV0/g;

    .line 261
    .line 262
    invoke-direct {v0, p0}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 263
    .line 264
    .line 265
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    :cond_b
    check-cast v0, LV0/O;

    .line 269
    .line 270
    new-instance p0, LZ0/a;

    .line 271
    .line 272
    invoke-direct {p0, v0}, LZ0/a;-><init>(LV0/O;)V

    .line 273
    .line 274
    .line 275
    invoke-interface {p1}, Lz0/n;->J()V

    .line 276
    .line 277
    .line 278
    return-object p0

    .line 279
    :catch_0
    move-exception p0

    .line 280
    new-instance p1, Lu1/e;

    .line 281
    .line 282
    new-instance p2, Ljava/lang/StringBuilder;

    .line 283
    .line 284
    const-string v0, "Error attempting to load resource: "

    .line 285
    .line 286
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object p2

    .line 296
    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 297
    .line 298
    .line 299
    throw p1

    .line 300
    :goto_4
    monitor-exit v2

    .line 301
    throw p0
.end method

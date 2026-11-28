.class public abstract Lׅ/k42;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/oo0;

.field public static А:Landroid/graphics/Paint;

.field public static final В:Lׅ/b02;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "TypefaceCompat static init"

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/b02;->А(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v1, 0x1f

    .line 9
    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    new-instance v0, Lׅ/q42;

    .line 13
    .line 14
    invoke-direct {v0}, Lׅ/b02;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lׅ/k42;->В:Lׅ/b02;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v1, 0x1d

    .line 21
    .line 22
    if-lt v0, v1, :cond_1

    .line 23
    .line 24
    new-instance v0, Lׅ/p42;

    .line 25
    .line 26
    invoke-direct {v0}, Lׅ/b02;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lׅ/k42;->В:Lׅ/b02;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/16 v1, 0x1c

    .line 33
    .line 34
    if-lt v0, v1, :cond_2

    .line 35
    .line 36
    new-instance v0, Lׅ/o42;

    .line 37
    .line 38
    invoke-direct {v0}, Lׅ/n42;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/k42;->В:Lׅ/b02;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/16 v1, 0x1a

    .line 45
    .line 46
    if-lt v0, v1, :cond_3

    .line 47
    .line 48
    new-instance v0, Lׅ/n42;

    .line 49
    .line 50
    invoke-direct {v0}, Lׅ/n42;-><init>()V

    .line 51
    .line 52
    .line 53
    sput-object v0, Lׅ/k42;->В:Lׅ/b02;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    const/16 v1, 0x18

    .line 57
    .line 58
    if-lt v0, v1, :cond_5

    .line 59
    .line 60
    sget-object v0, Lׅ/m42;->y:Ljava/lang/reflect/Method;

    .line 61
    .line 62
    if-nez v0, :cond_4

    .line 63
    .line 64
    const-string v1, "TypefaceCompatApi24Impl"

    .line 65
    .line 66
    const-string v2, "Unable to collect necessary private methods.Fallback to legacy implementation."

    .line 67
    .line 68
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    :cond_4
    if-eqz v0, :cond_5

    .line 72
    .line 73
    new-instance v0, Lׅ/m42;

    .line 74
    .line 75
    invoke-direct {v0}, Lׅ/b02;-><init>()V

    .line 76
    .line 77
    .line 78
    sput-object v0, Lׅ/k42;->В:Lׅ/b02;

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_5
    new-instance v0, Lׅ/l42;

    .line 82
    .line 83
    invoke-direct {v0}, Lׅ/b02;-><init>()V

    .line 84
    .line 85
    .line 86
    sput-object v0, Lׅ/k42;->В:Lׅ/b02;

    .line 87
    .line 88
    :goto_0
    new-instance v0, Lׅ/oo0;

    .line 89
    .line 90
    const/16 v1, 0x10

    .line 91
    .line 92
    invoke-direct {v0, v1}, Lׅ/oo0;-><init>(I)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lׅ/k42;->B:Lׅ/oo0;

    .line 96
    .line 97
    const/4 v0, 0x0

    .line 98
    sput-object v0, Lׅ/k42;->А:Landroid/graphics/Paint;

    .line 99
    .line 100
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public static A(Landroid/graphics/Typeface;)Landroid/graphics/fonts/Font;
    .locals 10

    .line 1
    sget-object v0, Lׅ/k42;->А:Landroid/graphics/Paint;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Paint;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lׅ/k42;->А:Landroid/graphics/Paint;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lׅ/k42;->А:Landroid/graphics/Paint;

    .line 13
    .line 14
    const/high16 v1, 0x41200000    # 10.0f

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lׅ/k42;->А:Landroid/graphics/Paint;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 22
    .line 23
    .line 24
    const/4 v8, 0x0

    .line 25
    sget-object v9, Lׅ/k42;->А:Landroid/graphics/Paint;

    .line 26
    .line 27
    const-string v1, " "

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v3, 0x1

    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x1

    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    invoke-static/range {v1 .. v9}, Landroid/graphics/text/TextRunShaper;->shapeTextRun(Ljava/lang/CharSequence;IIIIFFZLandroid/graphics/Paint;)Landroid/graphics/text/PositionedGlyphs;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Landroid/graphics/text/PositionedGlyphs;->glyphCount()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    const/4 p0, 0x0

    .line 46
    return-object p0

    .line 47
    :cond_1
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p0, v0}, Landroid/graphics/text/PositionedGlyphs;->getFont(I)Landroid/graphics/fonts/Font;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public static B(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x2d

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static А(Ljava/lang/String;)Landroid/graphics/Typeface;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    invoke-static {p0, v1}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v2, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 17
    .line 18
    invoke-static {v2, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Landroid/graphics/Typeface;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_1
    :goto_0
    return-object v0
.end method

.method public static В(Landroid/content/Context;Lׅ/x60;Landroid/content/res/Resources;ILjava/lang/String;IILׅ/cy0;Z)Landroid/graphics/Typeface;
    .locals 14

    .line 1
    move/from16 v4, p6

    .line 2
    .line 3
    move-object/from16 v1, p7

    .line 4
    .line 5
    instance-of v2, p1, Lׅ/a70;

    .line 6
    .line 7
    const/4 v6, -0x3

    .line 8
    if-eqz v2, :cond_16

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Lׅ/a70;

    .line 12
    .line 13
    const-string v2, "TypefaceCompat"

    .line 14
    .line 15
    iget-object v3, v0, Lׅ/a70;->A:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v8, 0x1

    .line 23
    const/4 v9, 0x0

    .line 24
    if-nez v5, :cond_0

    .line 25
    .line 26
    invoke-static {v3}, Lׅ/k42;->А(Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    goto/16 :goto_6

    .line 33
    .line 34
    :cond_0
    iget-object v3, v0, Lׅ/a70;->В:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-ne v5, v8, :cond_1

    .line 41
    .line 42
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lׅ/p60;

    .line 47
    .line 48
    iget-object v2, v2, Lׅ/p60;->х:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v2}, Lׅ/k42;->А(Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    goto/16 :goto_6

    .line 55
    .line 56
    :cond_1
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 57
    .line 58
    const/16 v10, 0x1f

    .line 59
    .line 60
    if-ge v5, v10, :cond_2

    .line 61
    .line 62
    :goto_0
    move-object v3, v7

    .line 63
    goto/16 :goto_6

    .line 64
    .line 65
    :cond_2
    const/4 v5, 0x0

    .line 66
    :goto_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    if-ge v5, v10, :cond_4

    .line 71
    .line 72
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v10

    .line 76
    check-cast v10, Lׅ/p60;

    .line 77
    .line 78
    iget-object v10, v10, Lׅ/p60;->х:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {v10}, Lׅ/k42;->А(Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 81
    .line 82
    .line 83
    move-result-object v10

    .line 84
    if-nez v10, :cond_3

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    move-object v10, v7

    .line 91
    const/4 v5, 0x0

    .line 92
    :goto_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    if-ge v5, v11, :cond_9

    .line 97
    .line 98
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v11

    .line 102
    check-cast v11, Lׅ/p60;

    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 105
    .line 106
    .line 107
    move-result v12

    .line 108
    sub-int/2addr v12, v8

    .line 109
    if-ne v5, v12, :cond_5

    .line 110
    .line 111
    iget-object v12, v11, Lׅ/p60;->Х:Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 114
    .line 115
    .line 116
    move-result v12

    .line 117
    if-eqz v12, :cond_5

    .line 118
    .line 119
    iget-object v2, v11, Lׅ/p60;->х:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v10, v2}, Landroid/graphics/Typeface$CustomFallbackBuilder;->setSystemFallback(Ljava/lang/String;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 122
    .line 123
    .line 124
    goto :goto_5

    .line 125
    :cond_5
    iget-object v12, v11, Lׅ/p60;->х:Ljava/lang/String;

    .line 126
    .line 127
    iget-object v13, v11, Lׅ/p60;->Х:Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {v12}, Lׅ/k42;->А(Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 130
    .line 131
    .line 132
    move-result-object v12

    .line 133
    invoke-static {v12}, Lׅ/k42;->A(Landroid/graphics/Typeface;)Landroid/graphics/fonts/Font;

    .line 134
    .line 135
    .line 136
    move-result-object v12

    .line 137
    if-nez v12, :cond_6

    .line 138
    .line 139
    new-instance v3, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    const-string v5, "Unable identify the primary font for "

    .line 142
    .line 143
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    iget-object v5, v11, Lׅ/p60;->х:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string v5, ". Falling back to provider font."

    .line 152
    .line 153
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-static {v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 161
    .line 162
    .line 163
    goto :goto_0

    .line 164
    :cond_6
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    if-eqz v11, :cond_7

    .line 169
    .line 170
    :try_start_0
    new-instance v11, Landroid/graphics/fonts/FontFamily$Builder;

    .line 171
    .line 172
    new-instance v11, Landroid/graphics/fonts/Font$Builder;

    .line 173
    .line 174
    invoke-static {v12}, Lׅ/kp;->В(Landroid/graphics/fonts/Font;)Landroid/graphics/fonts/Font$Builder;

    .line 175
    .line 176
    .line 177
    move-result-object v11

    .line 178
    invoke-virtual {v11, v13}, Landroid/graphics/fonts/Font$Builder;->setFontVariationSettings(Ljava/lang/String;)Landroid/graphics/fonts/Font$Builder;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    invoke-virtual {v11}, Landroid/graphics/fonts/Font$Builder;->build()Landroid/graphics/fonts/Font;

    .line 183
    .line 184
    .line 185
    move-result-object v11

    .line 186
    new-instance v12, Landroid/graphics/fonts/FontFamily$Builder;

    .line 187
    .line 188
    invoke-direct {v12, v11}, Landroid/graphics/fonts/FontFamily$Builder;-><init>(Landroid/graphics/fonts/Font;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v12}, Landroid/graphics/fonts/FontFamily$Builder;->build()Landroid/graphics/fonts/FontFamily;

    .line 192
    .line 193
    .line 194
    move-result-object v11
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 195
    goto :goto_3

    .line 196
    :catch_0
    const-string v3, "Failed to clone Font instance. Fall back to provider font."

    .line 197
    .line 198
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    goto/16 :goto_0

    .line 202
    .line 203
    :cond_7
    new-instance v11, Landroid/graphics/fonts/FontFamily$Builder;

    .line 204
    .line 205
    invoke-direct {v11, v12}, Landroid/graphics/fonts/FontFamily$Builder;-><init>(Landroid/graphics/fonts/Font;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v11}, Landroid/graphics/fonts/FontFamily$Builder;->build()Landroid/graphics/fonts/FontFamily;

    .line 209
    .line 210
    .line 211
    move-result-object v11

    .line 212
    :goto_3
    if-nez v10, :cond_8

    .line 213
    .line 214
    new-instance v10, Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 215
    .line 216
    invoke-direct {v10, v11}, Landroid/graphics/Typeface$CustomFallbackBuilder;-><init>(Landroid/graphics/fonts/FontFamily;)V

    .line 217
    .line 218
    .line 219
    goto :goto_4

    .line 220
    :cond_8
    invoke-virtual {v10, v11}, Landroid/graphics/Typeface$CustomFallbackBuilder;->addCustomFallback(Landroid/graphics/fonts/FontFamily;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 221
    .line 222
    .line 223
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 224
    .line 225
    goto/16 :goto_2

    .line 226
    .line 227
    :cond_9
    :goto_5
    invoke-virtual {v10}, Landroid/graphics/Typeface$CustomFallbackBuilder;->build()Landroid/graphics/Typeface;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    :goto_6
    if-eqz v3, :cond_b

    .line 232
    .line 233
    if-eqz v1, :cond_a

    .line 234
    .line 235
    invoke-virtual {v1, v3}, Lׅ/cy0;->Х(Landroid/graphics/Typeface;)V

    .line 236
    .line 237
    .line 238
    :cond_a
    sget-object p0, Lׅ/k42;->B:Lׅ/oo0;

    .line 239
    .line 240
    invoke-static/range {p2 .. p6}, Lׅ/k42;->B(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {p0, v0, v3}, Lׅ/oo0;->у(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    return-object v3

    .line 248
    :cond_b
    if-eqz p8, :cond_d

    .line 249
    .line 250
    iget v2, v0, Lׅ/a70;->А:I

    .line 251
    .line 252
    if-nez v2, :cond_c

    .line 253
    .line 254
    :goto_7
    const/4 v2, 0x1

    .line 255
    goto :goto_8

    .line 256
    :cond_c
    const/4 v2, 0x0

    .line 257
    goto :goto_8

    .line 258
    :cond_d
    if-nez v1, :cond_c

    .line 259
    .line 260
    goto :goto_7

    .line 261
    :goto_8
    const/4 v3, -0x1

    .line 262
    if-eqz p8, :cond_e

    .line 263
    .line 264
    iget v5, v0, Lׅ/a70;->B:I

    .line 265
    .line 266
    move v10, v5

    .line 267
    goto :goto_9

    .line 268
    :cond_e
    const/4 v10, -0x1

    .line 269
    :goto_9
    new-instance v5, Landroid/os/Handler;

    .line 270
    .line 271
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 272
    .line 273
    .line 274
    move-result-object v11

    .line 275
    invoke-direct {v5, v11}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 276
    .line 277
    .line 278
    new-instance v11, Lׅ/ip1;

    .line 279
    .line 280
    const/16 v12, 0xb

    .line 281
    .line 282
    invoke-direct {v11, v12}, Lׅ/ip1;-><init>(I)V

    .line 283
    .line 284
    .line 285
    iput-object v1, v11, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 286
    .line 287
    iget-object v0, v0, Lׅ/a70;->В:Ljava/util/ArrayList;

    .line 288
    .line 289
    new-instance v12, Lׅ/i7;

    .line 290
    .line 291
    new-instance v1, Lׅ/q9;

    .line 292
    .line 293
    const/4 v13, 0x2

    .line 294
    invoke-direct {v1, v5, v13}, Lׅ/q9;-><init>(Landroid/os/Handler;I)V

    .line 295
    .line 296
    .line 297
    const/16 v5, 0xc

    .line 298
    .line 299
    invoke-direct {v12, v11, v5, v1}, Lׅ/i7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    const/4 v5, 0x6

    .line 303
    if-eqz v2, :cond_12

    .line 304
    .line 305
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    if-gt v2, v8, :cond_11

    .line 310
    .line 311
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    check-cast v0, Lׅ/p60;

    .line 316
    .line 317
    sget-object v2, Lׅ/v60;->В:Lׅ/oo0;

    .line 318
    .line 319
    new-array v2, v8, [Ljava/lang/Object;

    .line 320
    .line 321
    aput-object v0, v2, v9

    .line 322
    .line 323
    new-instance v13, Ljava/util/ArrayList;

    .line 324
    .line 325
    invoke-direct {v13, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 326
    .line 327
    .line 328
    aget-object v2, v2, v9

    .line 329
    .line 330
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    invoke-static {v13}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    invoke-static {v4, v2}, Lׅ/v60;->В(ILjava/util/List;)Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    sget-object v13, Lׅ/v60;->В:Lׅ/oo0;

    .line 342
    .line 343
    invoke-virtual {v13, v2}, Lׅ/oo0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v13

    .line 347
    check-cast v13, Landroid/graphics/Typeface;

    .line 348
    .line 349
    if-eqz v13, :cond_f

    .line 350
    .line 351
    new-instance p0, Lׅ/kk2;

    .line 352
    .line 353
    invoke-direct {p0, v11, v5, v13}, Lׅ/kk2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v1, p0}, Lׅ/q9;->execute(Ljava/lang/Runnable;)V

    .line 357
    .line 358
    .line 359
    move-object v7, v13

    .line 360
    goto/16 :goto_d

    .line 361
    .line 362
    :cond_f
    if-ne v10, v3, :cond_10

    .line 363
    .line 364
    new-array v1, v8, [Ljava/lang/Object;

    .line 365
    .line 366
    aput-object v0, v1, v9

    .line 367
    .line 368
    new-instance v0, Ljava/util/ArrayList;

    .line 369
    .line 370
    invoke-direct {v0, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 371
    .line 372
    .line 373
    aget-object v1, v1, v9

    .line 374
    .line 375
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    invoke-static {v2, p0, v0, v4}, Lׅ/v60;->B(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)Lׅ/u60;

    .line 383
    .line 384
    .line 385
    move-result-object p0

    .line 386
    invoke-virtual {v12, p0}, Lׅ/i7;->b(Lׅ/u60;)V

    .line 387
    .line 388
    .line 389
    iget-object v7, p0, Lׅ/u60;->В:Landroid/graphics/Typeface;

    .line 390
    .line 391
    goto/16 :goto_d

    .line 392
    .line 393
    :cond_10
    move-object v3, v0

    .line 394
    new-instance v0, Lׅ/s60;

    .line 395
    .line 396
    const/4 v5, 0x0

    .line 397
    move-object v1, v2

    .line 398
    move-object v2, p0

    .line 399
    invoke-direct/range {v0 .. v5}, Lׅ/s60;-><init>(Ljava/lang/String;Landroid/content/Context;Ljava/lang/Object;II)V

    .line 400
    .line 401
    .line 402
    :try_start_1
    sget-object p0, Lׅ/v60;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 403
    .line 404
    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 405
    .line 406
    .line 407
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_4

    .line 408
    int-to-long v0, v10

    .line 409
    :try_start_2
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 410
    .line 411
    invoke-interface {p0, v0, v1, v2}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object p0
    :try_end_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_2 .. :try_end_2} :catch_3

    .line 415
    :try_start_3
    check-cast p0, Lׅ/u60;

    .line 416
    .line 417
    invoke-virtual {v12, p0}, Lׅ/i7;->b(Lׅ/u60;)V

    .line 418
    .line 419
    .line 420
    iget-object v7, p0, Lׅ/u60;->В:Landroid/graphics/Typeface;

    .line 421
    .line 422
    goto/16 :goto_d

    .line 423
    .line 424
    :catch_1
    move-exception v0

    .line 425
    move-object p0, v0

    .line 426
    goto :goto_a

    .line 427
    :catch_2
    move-exception v0

    .line 428
    move-object p0, v0

    .line 429
    goto :goto_b

    .line 430
    :catch_3
    new-instance p0, Ljava/lang/InterruptedException;

    .line 431
    .line 432
    const-string v0, "timeout"

    .line 433
    .line 434
    invoke-direct {p0, v0}, Ljava/lang/InterruptedException;-><init>(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    throw p0

    .line 438
    :goto_a
    throw p0

    .line 439
    :goto_b
    new-instance v0, Ljava/lang/RuntimeException;

    .line 440
    .line 441
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 442
    .line 443
    .line 444
    throw v0
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_4

    .line 445
    :catch_4
    iget-object p0, v12, Lׅ/i7;->X:Ljava/lang/Object;

    .line 446
    .line 447
    check-cast p0, Lׅ/q9;

    .line 448
    .line 449
    iget-object v0, v12, Lׅ/i7;->A:Ljava/lang/Object;

    .line 450
    .line 451
    check-cast v0, Lׅ/ip1;

    .line 452
    .line 453
    new-instance v1, Lׅ/dj;

    .line 454
    .line 455
    invoke-direct {v1, v6, v9, v0}, Lׅ/dj;-><init>(IILjava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {p0, v1}, Lׅ/q9;->execute(Ljava/lang/Runnable;)V

    .line 459
    .line 460
    .line 461
    goto/16 :goto_d

    .line 462
    .line 463
    :cond_11
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 464
    .line 465
    const-string v0, "Fallbacks with blocking fetches are not supported for performance reasons"

    .line 466
    .line 467
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    throw p0

    .line 471
    :cond_12
    invoke-static {v4, v0}, Lׅ/v60;->В(ILjava/util/List;)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v2

    .line 475
    sget-object v3, Lׅ/v60;->В:Lׅ/oo0;

    .line 476
    .line 477
    invoke-virtual {v3, v2}, Lׅ/oo0;->Х(Ljava/lang/Object;)Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v3

    .line 481
    check-cast v3, Landroid/graphics/Typeface;

    .line 482
    .line 483
    if-eqz v3, :cond_13

    .line 484
    .line 485
    new-instance p0, Lׅ/kk2;

    .line 486
    .line 487
    invoke-direct {p0, v11, v5, v3}, Lׅ/kk2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v1, p0}, Lׅ/q9;->execute(Ljava/lang/Runnable;)V

    .line 491
    .line 492
    .line 493
    move-object v7, v3

    .line 494
    goto :goto_d

    .line 495
    :cond_13
    new-instance v1, Lׅ/t60;

    .line 496
    .line 497
    invoke-direct {v1, v9, v12}, Lׅ/t60;-><init>(ILjava/lang/Object;)V

    .line 498
    .line 499
    .line 500
    sget-object v3, Lׅ/v60;->А:Ljava/lang/Object;

    .line 501
    .line 502
    monitor-enter v3

    .line 503
    :try_start_4
    sget-object v5, Lׅ/v60;->A:Lׅ/lv1;

    .line 504
    .line 505
    invoke-virtual {v5, v2}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v6

    .line 509
    check-cast v6, Ljava/util/ArrayList;

    .line 510
    .line 511
    if-eqz v6, :cond_14

    .line 512
    .line 513
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    monitor-exit v3

    .line 517
    goto :goto_d

    .line 518
    :catchall_0
    move-exception v0

    .line 519
    move-object p0, v0

    .line 520
    goto :goto_e

    .line 521
    :cond_14
    new-instance v6, Ljava/util/ArrayList;

    .line 522
    .line 523
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    invoke-virtual {v5, v2, v6}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 533
    move-object v3, v0

    .line 534
    new-instance v0, Lׅ/s60;

    .line 535
    .line 536
    const/4 v5, 0x1

    .line 537
    move-object v1, v2

    .line 538
    move-object v2, p0

    .line 539
    invoke-direct/range {v0 .. v5}, Lׅ/s60;-><init>(Ljava/lang/String;Landroid/content/Context;Ljava/lang/Object;II)V

    .line 540
    .line 541
    .line 542
    sget-object p0, Lׅ/v60;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 543
    .line 544
    new-instance v2, Lׅ/t60;

    .line 545
    .line 546
    invoke-direct {v2, v8, v1}, Lׅ/t60;-><init>(ILjava/lang/Object;)V

    .line 547
    .line 548
    .line 549
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 550
    .line 551
    .line 552
    move-result-object v1

    .line 553
    if-nez v1, :cond_15

    .line 554
    .line 555
    new-instance v1, Landroid/os/Handler;

    .line 556
    .line 557
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 558
    .line 559
    .line 560
    move-result-object v3

    .line 561
    invoke-direct {v1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 562
    .line 563
    .line 564
    goto :goto_c

    .line 565
    :cond_15
    new-instance v1, Landroid/os/Handler;

    .line 566
    .line 567
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 568
    .line 569
    .line 570
    :goto_c
    new-instance v3, Lׅ/pd1;

    .line 571
    .line 572
    invoke-direct {v3}, Lׅ/pd1;-><init>()V

    .line 573
    .line 574
    .line 575
    iput-object v0, v3, Lׅ/pd1;->A:Ljava/lang/Object;

    .line 576
    .line 577
    iput-object v2, v3, Lׅ/pd1;->X:Ljava/lang/Object;

    .line 578
    .line 579
    iput-object v1, v3, Lׅ/pd1;->x:Ljava/lang/Object;

    .line 580
    .line 581
    invoke-virtual {p0, v3}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 582
    .line 583
    .line 584
    :goto_d
    move-object/from16 v5, p2

    .line 585
    .line 586
    goto :goto_f

    .line 587
    :goto_e
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 588
    throw p0

    .line 589
    :cond_16
    sget-object v3, Lׅ/k42;->В:Lׅ/b02;

    .line 590
    .line 591
    move-object v0, p1

    .line 592
    check-cast v0, Lׅ/y60;

    .line 593
    .line 594
    move-object/from16 v5, p2

    .line 595
    .line 596
    invoke-virtual {v3, p0, v0, v5, v4}, Lׅ/b02;->A(Landroid/content/Context;Lׅ/y60;Landroid/content/res/Resources;I)Landroid/graphics/Typeface;

    .line 597
    .line 598
    .line 599
    move-result-object v7

    .line 600
    if-eqz v1, :cond_18

    .line 601
    .line 602
    if-eqz v7, :cond_17

    .line 603
    .line 604
    invoke-virtual {v1, v7}, Lׅ/cy0;->Х(Landroid/graphics/Typeface;)V

    .line 605
    .line 606
    .line 607
    goto :goto_f

    .line 608
    :cond_17
    invoke-virtual {v1, v6}, Lׅ/cy0;->х(I)V

    .line 609
    .line 610
    .line 611
    :cond_18
    :goto_f
    if-eqz v7, :cond_19

    .line 612
    .line 613
    sget-object p0, Lׅ/k42;->B:Lׅ/oo0;

    .line 614
    .line 615
    invoke-static/range {p2 .. p6}, Lׅ/k42;->B(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    invoke-virtual {p0, v0, v7}, Lׅ/oo0;->у(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 620
    .line 621
    .line 622
    :cond_19
    return-object v7
.end method

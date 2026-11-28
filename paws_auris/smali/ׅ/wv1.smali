.class public final Lׅ/wv1;
.super Lׅ/y02;
.source "_"


# static fields
.field public static P:Ljava/lang/reflect/Method;

.field public static final Р:Z


# instance fields
.field public A:Landroid/content/res/Resources$Theme;

.field public B:J

.field public final H:Ljava/util/ArrayList;

.field public final K:Lׅ/og0;

.field public X:Ljava/util/Locale;

.field public x:I

.field public y:Lcom/auris/audioplayer/plugin/SkinInfo;

.field public А:Landroid/content/res/Resources;

.field public final К:Lcom/auris/audioplayer/Application;

.field public Н:I

.field public final Х:Ljava/util/Locale;

.field public у:Ljava/lang/String;

.field public х:Ljava/util/Locale;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    sput-boolean v0, Lׅ/wv1;->Р:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Lcom/auris/audioplayer/Application;Lcom/auris/audioplayer/Application;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lׅ/y02;-><init>(Lcom/auris/audioplayer/Application;)V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/wv1;->у:Ljava/lang/String;

    .line 7
    .line 8
    new-instance v0, Lׅ/og0;

    .line 9
    .line 10
    invoke-direct {v0}, Lׅ/og0;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/wv1;->K:Lׅ/og0;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lׅ/wv1;->H:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lׅ/wv1;->А:Landroid/content/res/Resources;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 44
    .line 45
    :goto_0
    iput-object v1, p0, Lׅ/wv1;->Х:Ljava/util/Locale;

    .line 46
    .line 47
    iget-object v1, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 48
    .line 49
    iput-object v1, p0, Lׅ/wv1;->X:Ljava/util/Locale;

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lׅ/wv1;->A:Landroid/content/res/Resources$Theme;

    .line 60
    .line 61
    iput-object p2, p0, Lׅ/wv1;->К:Lcom/auris/audioplayer/Application;

    .line 62
    .line 63
    iget p1, v0, Landroid/content/res/Configuration;->uiMode:I

    .line 64
    .line 65
    and-int/lit8 p1, p1, 0x30

    .line 66
    .line 67
    iput p1, p0, Lׅ/wv1;->Н:I

    .line 68
    .line 69
    return-void
.end method

.method public static K(ILjava/util/ArrayList;)Lcom/auris/audioplayer/plugin/SkinInfo;
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :cond_0
    if-ge v1, v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    check-cast v2, Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 15
    .line 16
    iget v3, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 17
    .line 18
    if-ne v3, p0, :cond_0

    .line 19
    .line 20
    return-object v2

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public static P(Lcom/auris/audioplayer/plugin/SkinInfo;)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lׅ/pv1;->B:Lׅ/pv1;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lׅ/pv1;->x(Lcom/auris/audioplayer/plugin/SkinInfo;)Lׅ/o30;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p0, Lׅ/o30;->y:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    :try_start_1
    invoke-virtual {p0}, Lׅ/x30;->А()Z

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lׅ/x30;->А:Lׅ/k30;

    .line 14
    .line 15
    iget v1, v1, Lׅ/k30;->В:I

    .line 16
    .line 17
    iput v1, p0, Lׅ/o30;->x:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    :try_start_2
    monitor-exit v0

    .line 20
    sget-object v0, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 21
    .line 22
    new-instance v1, Lׅ/n30;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-direct {v1, p0, v2}, Lׅ/n30;-><init>(Lׅ/o30;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    monitor-exit v0

    .line 34
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 35
    :catchall_1
    move-exception p0

    .line 36
    const-string v0, "SkinnableThemeManager"

    .line 37
    .line 38
    const-string v1, "purgeSkinPrefs"

    .line 39
    .line 40
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static X(Landroid/content/res/Resources$Theme;ZLjava/util/function/IntUnaryOperator;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/c40;->c:Lׅ/av1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x2

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const v0, 0x7f0104d8

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const v0, 0x7f0105ee

    .line 31
    .line 32
    .line 33
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const v0, 0x7f0104d7

    .line 48
    .line 49
    .line 50
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    const v0, 0x7f01079b

    .line 65
    .line 66
    .line 67
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 78
    .line 79
    .line 80
    :cond_3
    :goto_0
    sget-object v0, Lׅ/c40;->L:Lׅ/xu1;

    .line 81
    .line 82
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 83
    .line 84
    const/4 v3, 0x1

    .line 85
    if-eqz v0, :cond_4

    .line 86
    .line 87
    const v0, 0x7f010665

    .line 88
    .line 89
    .line 90
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 101
    .line 102
    .line 103
    :cond_4
    sget-object v0, Lׅ/c40;->g0:Lׅ/av1;

    .line 104
    .line 105
    iget v0, v0, Lׅ/qg0;->А:I

    .line 106
    .line 107
    if-nez v0, :cond_5

    .line 108
    .line 109
    const v0, 0x7f010799

    .line 110
    .line 111
    .line 112
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_5

    .line 121
    .line 122
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 123
    .line 124
    .line 125
    :cond_5
    sget-object v0, Lׅ/c40;->t:Lׅ/av1;

    .line 126
    .line 127
    iget v0, v0, Lׅ/qg0;->А:I

    .line 128
    .line 129
    if-eq v0, v3, :cond_7

    .line 130
    .line 131
    if-eq v0, v2, :cond_6

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    const v0, 0x7f010698

    .line 135
    .line 136
    .line 137
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_8

    .line 146
    .line 147
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_7
    const v0, 0x7f010666

    .line 152
    .line 153
    .line 154
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_8

    .line 163
    .line 164
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 165
    .line 166
    .line 167
    :cond_8
    :goto_1
    sget-object v0, Lׅ/c40;->J:Lׅ/av1;

    .line 168
    .line 169
    iget v0, v0, Lׅ/qg0;->А:I

    .line 170
    .line 171
    if-eqz v0, :cond_c

    .line 172
    .line 173
    if-eq v0, v2, :cond_b

    .line 174
    .line 175
    if-eq v0, v1, :cond_a

    .line 176
    .line 177
    const/4 v1, 0x4

    .line 178
    if-eq v0, v1, :cond_9

    .line 179
    .line 180
    const v0, 0x7f010798

    .line 181
    .line 182
    .line 183
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_d

    .line 192
    .line 193
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_9
    const v0, 0x7f010693

    .line 198
    .line 199
    .line 200
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_d

    .line 209
    .line 210
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_a
    const v0, 0x7f0105bc

    .line 215
    .line 216
    .line 217
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-eqz v0, :cond_d

    .line 226
    .line 227
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 228
    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_b
    const v0, 0x7f0105bb

    .line 232
    .line 233
    .line 234
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_d

    .line 243
    .line 244
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 245
    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_c
    const v0, 0x7f0105ba

    .line 249
    .line 250
    .line 251
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_d

    .line 260
    .line 261
    invoke-virtual {p0, v0, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 262
    .line 263
    .line 264
    :cond_d
    :goto_2
    sget-object v0, Lׅ/c40;->N:Lׅ/xu1;

    .line 265
    .line 266
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 267
    .line 268
    if-eqz v0, :cond_e

    .line 269
    .line 270
    const v0, 0x7f0105bd

    .line 271
    .line 272
    .line 273
    invoke-interface {p2, v0}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    invoke-static {p0, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_e

    .line 282
    .line 283
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 284
    .line 285
    .line 286
    :cond_e
    sget-object p1, Lׅ/c40;->d:Lׅ/av1;

    .line 287
    .line 288
    iget p1, p1, Lׅ/qg0;->А:I

    .line 289
    .line 290
    if-eq p1, v2, :cond_f

    .line 291
    .line 292
    goto :goto_3

    .line 293
    :cond_f
    const p1, 0x7f010746

    .line 294
    .line 295
    .line 296
    invoke-interface {p2, p1}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 297
    .line 298
    .line 299
    move-result p1

    .line 300
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    if-eqz p1, :cond_10

    .line 305
    .line 306
    invoke-virtual {p0, p1, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 307
    .line 308
    .line 309
    :cond_10
    :goto_3
    sget-object p1, Lׅ/c40;->d0:Lׅ/av1;

    .line 310
    .line 311
    iget p1, p1, Lׅ/qg0;->А:I

    .line 312
    .line 313
    if-nez p1, :cond_11

    .line 314
    .line 315
    const p1, 0x7f010546

    .line 316
    .line 317
    .line 318
    invoke-interface {p2, p1}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 323
    .line 324
    .line 325
    move-result p1

    .line 326
    if-eqz p1, :cond_11

    .line 327
    .line 328
    invoke-virtual {p0, p1, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 329
    .line 330
    .line 331
    :cond_11
    sget-object p1, Lׅ/c40;->e0:Lׅ/xu1;

    .line 332
    .line 333
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 334
    .line 335
    if-eqz p1, :cond_12

    .line 336
    .line 337
    const p1, 0x7f01079a

    .line 338
    .line 339
    .line 340
    invoke-interface {p2, p1}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 341
    .line 342
    .line 343
    move-result p1

    .line 344
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 345
    .line 346
    .line 347
    move-result p1

    .line 348
    if-eqz p1, :cond_12

    .line 349
    .line 350
    invoke-virtual {p0, p1, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 351
    .line 352
    .line 353
    :cond_12
    sget-object p1, Lׅ/c40;->M:Lׅ/xu1;

    .line 354
    .line 355
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 356
    .line 357
    if-eqz p1, :cond_13

    .line 358
    .line 359
    sget-object p1, Lׅ/c40;->O0:Lׅ/xu1;

    .line 360
    .line 361
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 362
    .line 363
    if-eqz p1, :cond_13

    .line 364
    .line 365
    const p1, 0x7f010c80

    .line 366
    .line 367
    .line 368
    invoke-interface {p2, p1}, Ljava/util/function/IntUnaryOperator;->applyAsInt(I)I

    .line 369
    .line 370
    .line 371
    move-result p1

    .line 372
    invoke-static {p0, p1}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 373
    .line 374
    .line 375
    move-result p1

    .line 376
    if-eqz p1, :cond_13

    .line 377
    .line 378
    invoke-virtual {p0, p1, v3}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 379
    .line 380
    .line 381
    :cond_13
    return-void
.end method

.method public static p(Ljava/util/List;Lׅ/p30;)V
    .locals 2

    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_2

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/auris/audioplayer/plugin/SkinOption;

    .line 22
    .line 23
    instance-of v1, v0, Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    check-cast v0, Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 28
    .line 29
    iget-object v0, v0, Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-static {v0, p1}, Lׅ/wv1;->p(Ljava/util/List;Lׅ/p30;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, v0, Lcom/auris/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lׅ/p30;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return-void
.end method

.method public static Х(Lcom/auris/audioplayer/Application;IIZ)V
    .locals 9

    .line 1
    const-string v0, "alt_layout"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p2, v1}, Lcom/auris/audioplayer/plugin/SkinInfo;->Х(ILjava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    sget-object v1, Lׅ/pv1;->B:Lׅ/pv1;

    .line 9
    .line 10
    invoke-virtual {v1, p2}, Lׅ/zt;->А(Ljava/lang/String;)Lׅ/o30;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    new-instance v1, Lׅ/p30;

    .line 15
    .line 16
    invoke-direct {v1, p2}, Lׅ/p30;-><init>(Lׅ/x30;)V

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x318

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    const-string v4, "more_buttons"

    .line 23
    .line 24
    if-ge p1, v2, :cond_1

    .line 25
    .line 26
    const/4 v2, -0x1

    .line 27
    if-ne p1, v2, :cond_0

    .line 28
    .line 29
    if-eqz p3, :cond_0

    .line 30
    .line 31
    sget-boolean p3, Lׅ/s41;->Н:Z

    .line 32
    .line 33
    if-nez p3, :cond_0

    .line 34
    .line 35
    sget-boolean p3, Lׅ/s41;->o:Z

    .line 36
    .line 37
    if-nez p3, :cond_0

    .line 38
    .line 39
    sget-boolean p3, Lׅ/s41;->C:Z

    .line 40
    .line 41
    if-nez p3, :cond_0

    .line 42
    .line 43
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    const-wide v7, 0x3fe570a3d70a3d70L    # 0.6699999999999999

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    cmpl-double p3, v5, v7

    .line 53
    .line 54
    if-lez p3, :cond_1

    .line 55
    .line 56
    :cond_0
    invoke-virtual {v1, v4, v3}, Lׅ/p30;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 57
    .line 58
    .line 59
    :cond_1
    const/16 p3, 0x32f

    .line 60
    .line 61
    const-string v2, "seekbar"

    .line 62
    .line 63
    const/4 v5, 0x0

    .line 64
    if-ge p1, p3, :cond_2

    .line 65
    .line 66
    const-string p3, "static_seekbar"

    .line 67
    .line 68
    invoke-virtual {p2, p3, v5}, Lׅ/x30;->getBoolean(Ljava/lang/String;Z)Z

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    if-eqz p3, :cond_2

    .line 73
    .line 74
    sget p3, Lׅ/la1;->ActivityTheme_Whitepro_StaticSeekbar:I

    .line 75
    .line 76
    invoke-virtual {v1, v2, p3}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 77
    .line 78
    .line 79
    :cond_2
    const/16 p3, 0x330

    .line 80
    .line 81
    if-ge p1, p3, :cond_3

    .line 82
    .line 83
    invoke-virtual {p2, v2, v5}, Lׅ/x30;->getInt(Ljava/lang/String;I)I

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    sget v6, Lׅ/la1;->ActivityTheme_Whitepro_PlainSeekbar:I

    .line 88
    .line 89
    if-ne p3, v6, :cond_3

    .line 90
    .line 91
    const p3, 0x7f010542

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v2, p3}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 95
    .line 96
    .line 97
    :cond_3
    const/16 p3, 0x34a

    .line 98
    .line 99
    const v2, 0x7f0e05d1

    .line 100
    .line 101
    .line 102
    const/16 v6, 0x1d

    .line 103
    .line 104
    const-string v7, "font_variant"

    .line 105
    .line 106
    if-ge p1, p3, :cond_4

    .line 107
    .line 108
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 109
    .line 110
    if-lt p3, v6, :cond_4

    .line 111
    .line 112
    invoke-virtual {v1, v7, v2}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 113
    .line 114
    .line 115
    :cond_4
    const-string p3, ""

    .line 116
    .line 117
    const-string v8, "SkinnableThemeManager"

    .line 118
    .line 119
    if-gtz p1, :cond_6

    .line 120
    .line 121
    invoke-virtual {v1, v4, v3}, Lׅ/p30;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v7, v2}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 125
    .line 126
    .line 127
    sget-boolean v2, Lׅ/s41;->C:Z

    .line 128
    .line 129
    if-eqz v2, :cond_6

    .line 130
    .line 131
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    iget v3, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 140
    .line 141
    int-to-float v3, v3

    .line 142
    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 143
    .line 144
    int-to-float v2, v2

    .line 145
    div-float/2addr v3, v2

    .line 146
    const v2, 0x40133333    # 2.3f

    .line 147
    .line 148
    .line 149
    cmpl-float v2, v3, v2

    .line 150
    .line 151
    if-ltz v2, :cond_5

    .line 152
    .line 153
    const v2, 0x7f010a7d

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v0, v2}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :catchall_0
    move-exception v2

    .line 161
    invoke-static {v8, p3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 162
    .line 163
    .line 164
    :cond_5
    const v2, 0x7f010649

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1, v0, v2}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 168
    .line 169
    .line 170
    :cond_6
    :goto_0
    const/16 v0, 0x358

    .line 171
    .line 172
    if-ge p1, v0, :cond_8

    .line 173
    .line 174
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 175
    .line 176
    if-lt v0, v6, :cond_8

    .line 177
    .line 178
    if-ge v0, v6, :cond_7

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_7
    const-string v0, "navbar_offset"

    .line 182
    .line 183
    invoke-virtual {v1, v0, v5}, Lׅ/p30;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 184
    .line 185
    .line 186
    :cond_8
    :goto_1
    const/16 v0, 0x3bc

    .line 187
    .line 188
    if-ge p1, v0, :cond_9

    .line 189
    .line 190
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 191
    .line 192
    const/16 v2, 0x1f

    .line 193
    .line 194
    if-lt v0, v2, :cond_9

    .line 195
    .line 196
    sget-boolean v0, Lׅ/s41;->В:Z

    .line 197
    .line 198
    if-eqz v0, :cond_9

    .line 199
    .line 200
    :try_start_1
    const-string v0, "window"

    .line 201
    .line 202
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    check-cast v0, Landroid/view/WindowManager;

    .line 207
    .line 208
    invoke-interface {v0}, Landroid/view/WindowManager;->getMaximumWindowMetrics()Landroid/view/WindowMetrics;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {v0}, Landroid/view/WindowMetrics;->getWindowInsets()Landroid/view/WindowInsets;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-static {}, Landroid/view/WindowInsets$Type;->navigationBars()I

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    invoke-virtual {v0, v2}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 233
    .line 234
    iget v0, v0, Landroid/graphics/Insets;->bottom:I

    .line 235
    .line 236
    int-to-float v0, v0

    .line 237
    div-float/2addr v0, p0

    .line 238
    const/high16 p0, 0x42200000    # 40.0f

    .line 239
    .line 240
    cmpg-float p0, v0, p0

    .line 241
    .line 242
    if-gez p0, :cond_9

    .line 243
    .line 244
    const-string p0, "android_navbar_bg"

    .line 245
    .line 246
    const v0, 0x7f0e0039

    .line 247
    .line 248
    .line 249
    invoke-virtual {v1, p0, v0}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 250
    .line 251
    .line 252
    goto :goto_2

    .line 253
    :catchall_1
    move-exception p0

    .line 254
    invoke-static {v8, p3, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 255
    .line 256
    .line 257
    :cond_9
    :goto_2
    const/16 p0, 0x3c3

    .line 258
    .line 259
    if-ge p1, p0, :cond_a

    .line 260
    .line 261
    invoke-virtual {p2, v7, v5}, Lׅ/x30;->getInt(Ljava/lang/String;I)I

    .line 262
    .line 263
    .line 264
    move-result p0

    .line 265
    if-nez p0, :cond_a

    .line 266
    .line 267
    const p0, 0x7f0e0042

    .line 268
    .line 269
    .line 270
    invoke-virtual {v1, v7, p0}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 271
    .line 272
    .line 273
    :cond_a
    invoke-virtual {v1}, Lׅ/p30;->apply()V

    .line 274
    .line 275
    .line 276
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Throwable;Landroid/app/Activity;)V
    .locals 16

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    sget-object v0, Lׅ/c40;->Н:Lׅ/wi0;

    .line 6
    .line 7
    iget-object v3, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v3}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/4 v4, 0x0

    .line 14
    const v5, 0x7f0808e9

    .line 15
    .line 16
    .line 17
    const/4 v6, 0x1

    .line 18
    const-string v7, ""

    .line 19
    .line 20
    move-object/from16 v8, p0

    .line 21
    .line 22
    iget-object v9, v8, Lׅ/y02;->В:Lcom/auris/audioplayer/Application;

    .line 23
    .line 24
    const-string v14, "SkinnableThemeManager"

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    :try_start_0
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 29
    .line 30
    new-array v3, v6, [Ljava/lang/Object;

    .line 31
    .line 32
    aput-object v0, v3, v4

    .line 33
    .line 34
    invoke-virtual {v9, v5, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v14, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    invoke-static {v9, v0, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    sget-object v0, Lׅ/c40;->Н:Lׅ/wi0;

    .line 50
    .line 51
    iget-object v3, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v14, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 54
    .line 55
    .line 56
    :try_start_1
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v9, v0, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_1
    nop

    .line 67
    :goto_0
    const-string v0, "handleLayoutFailure=>resetSkinOnFail"

    .line 68
    .line 69
    invoke-static {v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    const v0, 0x7f0d015d

    .line 73
    .line 74
    .line 75
    invoke-static {v9, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/4 v12, 0x0

    .line 80
    const/4 v13, 0x0

    .line 81
    const v10, 0x7f0d0059

    .line 82
    .line 83
    .line 84
    const/4 v11, 0x0

    .line 85
    move-object v9, v8

    .line 86
    move-object v8, v0

    .line 87
    invoke-interface/range {v8 .. v13}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object v0, Lׅ/c40;->Н:Lׅ/wi0;

    .line 91
    .line 92
    invoke-virtual {v0, v7}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sget v0, Lׅ/la1;->ActivityTheme_Black:I

    .line 96
    .line 97
    sget-object v1, Lׅ/c40;->H:Lׅ/ti0;

    .line 98
    .line 99
    invoke-virtual {v1, v0}, Lׅ/qg0;->у(I)V

    .line 100
    .line 101
    .line 102
    sget-object v0, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 103
    .line 104
    invoke-virtual {v0, v4, v4}, Lׅ/y40;->C(ZZ)Z

    .line 105
    .line 106
    .line 107
    sget v10, Lׅ/la1;->ActivityTheme_Black:I

    .line 108
    .line 109
    sget-object v0, Lׅ/c40;->Р:Lׅ/dv1;

    .line 110
    .line 111
    iget-object v11, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 112
    .line 113
    move-object v1, v14

    .line 114
    const/4 v14, 0x0

    .line 115
    const/4 v15, 0x1

    .line 116
    const/4 v9, 0x0

    .line 117
    const/4 v13, 0x1

    .line 118
    move-object/from16 v8, p0

    .line 119
    .line 120
    move-object v3, v1

    .line 121
    invoke-virtual/range {v8 .. v15}, Lׅ/wv1;->Н(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 122
    .line 123
    .line 124
    if-eqz v2, :cond_2

    .line 125
    .line 126
    :try_start_2
    invoke-virtual {v2}, Landroid/app/Activity;->recreate()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 127
    .line 128
    .line 129
    goto :goto_4

    .line 130
    :catchall_2
    move-exception v0

    .line 131
    invoke-static {v3, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 132
    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_0
    move-object v3, v14

    .line 136
    new-instance v0, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    const-string v8, "handleLayoutFailure=>new SkinFailedException act="

    .line 139
    .line 140
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-static {v3, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 151
    .line 152
    .line 153
    if-eqz v2, :cond_2

    .line 154
    .line 155
    :try_start_3
    invoke-virtual {v2}, Landroid/app/Activity;->finish()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :catchall_3
    move-exception v0

    .line 160
    invoke-static {v3, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 161
    .line 162
    .line 163
    :goto_1
    if-eqz v1, :cond_1

    .line 164
    .line 165
    :try_start_4
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    goto :goto_2

    .line 170
    :catchall_4
    move-exception v0

    .line 171
    goto :goto_3

    .line 172
    :cond_1
    const-string v0, "?"

    .line 173
    .line 174
    :goto_2
    new-array v1, v6, [Ljava/lang/Object;

    .line 175
    .line 176
    aput-object v0, v1, v4

    .line 177
    .line 178
    invoke-virtual {v9, v5, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-static {v2, v0, v6}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 187
    .line 188
    .line 189
    goto :goto_4

    .line 190
    :goto_3
    invoke-static {v3, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 191
    .line 192
    .line 193
    :cond_2
    :goto_4
    return-void
.end method

.method public final B(IF)F
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/wv1;->K:Lׅ/og0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/og0;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    check-cast p1, Ljava/lang/Float;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    return p2
.end method

.method public final H(Ljava/io/File;Landroid/content/res/Resources;Lׅ/vv1;)V
    .locals 10

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Loading skin="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "SkinnableThemeManager"

    .line 16
    .line 17
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    const-class v0, Landroid/content/res/AssetManager;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/content/res/AssetManager;

    .line 32
    .line 33
    iget-object v2, p0, Lׅ/y02;->В:Lcom/auris/audioplayer/Application;

    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    sget-object v3, Lׅ/wv1;->P:Ljava/lang/reflect/Method;

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x1

    .line 43
    if-nez v3, :cond_0

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    new-array v6, v5, [Ljava/lang/Class;

    .line 50
    .line 51
    const-class v7, Ljava/lang/String;

    .line 52
    .line 53
    aput-object v7, v6, v4

    .line 54
    .line 55
    const-string v7, "addAssetPath"

    .line 56
    .line 57
    invoke-virtual {v3, v7, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    sput-object v3, Lׅ/wv1;->P:Ljava/lang/reflect/Method;

    .line 62
    .line 63
    :cond_0
    iget-object v6, v2, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 64
    .line 65
    new-array v7, v5, [Ljava/lang/Object;

    .line 66
    .line 67
    aput-object v6, v7, v4

    .line 68
    .line 69
    invoke-virtual {v3, v0, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    check-cast v6, Ljava/lang/Integer;

    .line 74
    .line 75
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_3

    .line 80
    .line 81
    iget-object v2, v2, Landroid/content/pm/ApplicationInfo;->splitSourceDirs:[Ljava/lang/String;

    .line 82
    .line 83
    if-eqz v2, :cond_1

    .line 84
    .line 85
    array-length v6, v2

    .line 86
    const/4 v7, 0x0

    .line 87
    :goto_0
    if-ge v7, v6, :cond_1

    .line 88
    .line 89
    aget-object v8, v2, v7

    .line 90
    .line 91
    new-array v9, v5, [Ljava/lang/Object;

    .line 92
    .line 93
    aput-object v8, v9, v4

    .line 94
    .line 95
    invoke-virtual {v3, v0, v9}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    check-cast v8, Ljava/lang/Integer;

    .line 100
    .line 101
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    add-int/lit8 v7, v7, 0x1

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_1
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    new-array v5, v5, [Ljava/lang/Object;

    .line 112
    .line 113
    aput-object v2, v5, v4

    .line 114
    .line 115
    invoke-virtual {v3, v0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    check-cast v2, Ljava/lang/Integer;

    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_2

    .line 126
    .line 127
    new-instance v1, Landroid/content/res/Configuration;

    .line 128
    .line 129
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-direct {v1, v2}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 134
    .line 135
    .line 136
    new-instance v2, Landroid/util/DisplayMetrics;

    .line 137
    .line 138
    invoke-direct {v2}, Landroid/util/DisplayMetrics;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {v2, p2}, Landroid/util/DisplayMetrics;->setTo(Landroid/util/DisplayMetrics;)V

    .line 146
    .line 147
    .line 148
    new-instance p2, Landroid/content/res/Resources;

    .line 149
    .line 150
    invoke-direct {p2, v0, v2, v1}, Landroid/content/res/Resources;-><init>(Landroid/content/res/AssetManager;Landroid/util/DisplayMetrics;Landroid/content/res/Configuration;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    .line 154
    .line 155
    .line 156
    move-result-wide v0

    .line 157
    iput-wide v0, p3, Lׅ/vv1;->В:J

    .line 158
    .line 159
    iput-object p2, p3, Lׅ/vv1;->B:Landroid/content/res/Resources;

    .line 160
    .line 161
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    iput-object p1, p3, Lׅ/vv1;->А:Ljava/lang/String;

    .line 166
    .line 167
    return-void

    .line 168
    :cond_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    const-string p3, "failed to load skin "

    .line 171
    .line 172
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_3
    const-string p1, "failed to load built-in theme"

    .line 187
    .line 188
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 189
    .line 190
    .line 191
    return-void
.end method

.method public final O(ILjava/lang/String;)V
    .locals 8

    .line 1
    iget-object v1, p0, Lׅ/y02;->В:Lcom/auris/audioplayer/Application;

    .line 2
    .line 3
    const v2, 0x7f0d015d

    .line 4
    .line 5
    .line 6
    invoke-static {v1, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const v2, 0x7f0d0059

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    move-object v0, v1

    .line 17
    move-object v1, p0

    .line 18
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lׅ/c40;->Р:Lׅ/dv1;

    .line 22
    .line 23
    iget-object v3, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v7, 0x1

    .line 27
    const/4 v4, 0x1

    .line 28
    const/4 v5, 0x0

    .line 29
    move-object v0, p0

    .line 30
    move v2, p1

    .line 31
    move-object v1, p2

    .line 32
    invoke-virtual/range {v0 .. v7}, Lׅ/wv1;->Н(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final x(Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;Landroid/content/res/Resources$Theme;Lׅ/o30;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v0, p1

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v0, Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v5, 0x0

    .line 16
    if-lez v0, :cond_d

    .line 17
    .line 18
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    const/4 v0, 0x0

    .line 23
    :goto_0
    if-ge v0, v6, :cond_d

    .line 24
    .line 25
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    add-int/lit8 v8, v0, 0x1

    .line 30
    .line 31
    check-cast v7, Lcom/auris/audioplayer/plugin/SkinOption;

    .line 32
    .line 33
    instance-of v0, v7, Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    check-cast v7, Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 38
    .line 39
    invoke-virtual {v1, v7, v2, v3}, Lׅ/wv1;->x(Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;Landroid/content/res/Resources$Theme;Lׅ/o30;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    if-eqz v7, :cond_1

    .line 44
    .line 45
    iget-object v9, v7, Lcom/auris/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v0, v7, Lcom/auris/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    const/4 v10, 0x1

    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    iget-object v0, v7, Lcom/auris/audioplayer/plugin/SkinOption;->А:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v3, v0, v10}, Lׅ/x30;->getBoolean(Ljava/lang/String;Z)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_2

    .line 63
    .line 64
    :cond_1
    :goto_1
    move v0, v8

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    instance-of v0, v7, Lcom/auris/audioplayer/plugin/SkinSeekbarOption;

    .line 67
    .line 68
    const-string v11, "SkinnableThemeManager"

    .line 69
    .line 70
    if-eqz v0, :cond_8

    .line 71
    .line 72
    move-object v10, v7

    .line 73
    check-cast v10, Lcom/auris/audioplayer/plugin/SkinSeekbarOption;

    .line 74
    .line 75
    iget v12, v10, Lcom/auris/audioplayer/plugin/SkinSeekbarOption;->K:I

    .line 76
    .line 77
    if-eqz v12, :cond_1

    .line 78
    .line 79
    iget v0, v10, Lcom/auris/audioplayer/plugin/SkinSeekbarOption;->Н:F

    .line 80
    .line 81
    const/4 v13, 0x0

    .line 82
    iget-object v14, v1, Lׅ/wv1;->K:Lׅ/og0;

    .line 83
    .line 84
    const-string v15, "option="

    .line 85
    .line 86
    cmpl-float v13, v0, v13

    .line 87
    .line 88
    if-eqz v13, :cond_5

    .line 89
    .line 90
    int-to-float v12, v12

    .line 91
    div-float/2addr v12, v0

    .line 92
    const v13, 0x7f7fffff    # Float.MAX_VALUE

    .line 93
    .line 94
    .line 95
    :try_start_0
    invoke-virtual {v3, v9, v13}, Lׅ/x30;->getFloat(Ljava/lang/String;F)F

    .line 96
    .line 97
    .line 98
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :catchall_0
    move-exception v0

    .line 104
    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 105
    .line 106
    .line 107
    new-instance v13, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v13, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    invoke-static {v11, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 120
    .line 121
    .line 122
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 123
    .line 124
    .line 125
    :goto_2
    cmpl-float v7, v0, p1

    .line 126
    .line 127
    if-nez v7, :cond_4

    .line 128
    .line 129
    if-nez v5, :cond_3

    .line 130
    .line 131
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    new-instance v5, Lׅ/p30;

    .line 135
    .line 136
    invoke-direct {v5, v3}, Lׅ/p30;-><init>(Lׅ/x30;)V

    .line 137
    .line 138
    .line 139
    :cond_3
    invoke-virtual {v5, v9}, Lׅ/p30;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v5, v9, v12}, Lׅ/p30;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_4
    move v12, v0

    .line 147
    :goto_3
    iget v0, v10, Lcom/auris/audioplayer/plugin/SkinSeekbarOption;->К:I

    .line 148
    .line 149
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    invoke-virtual {v14, v0, v7}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_5
    const v13, 0x7fffffff

    .line 158
    .line 159
    .line 160
    :try_start_1
    invoke-virtual {v3, v9, v13}, Lׅ/x30;->getInt(Ljava/lang/String;I)I

    .line 161
    .line 162
    .line 163
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 164
    :goto_4
    const v7, 0x7fffffff

    .line 165
    .line 166
    .line 167
    goto :goto_5

    .line 168
    :catchall_1
    move-exception v0

    .line 169
    new-instance v13, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    invoke-direct {v13, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-static {v11, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 182
    .line 183
    .line 184
    const v0, 0x7fffffff

    .line 185
    .line 186
    .line 187
    goto :goto_4

    .line 188
    :goto_5
    if-ne v0, v7, :cond_7

    .line 189
    .line 190
    if-nez v5, :cond_6

    .line 191
    .line 192
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    new-instance v5, Lׅ/p30;

    .line 196
    .line 197
    invoke-direct {v5, v3}, Lׅ/p30;-><init>(Lׅ/x30;)V

    .line 198
    .line 199
    .line 200
    :cond_6
    invoke-virtual {v5, v9}, Lׅ/p30;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v5, v9, v12}, Lׅ/p30;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 204
    .line 205
    .line 206
    goto :goto_6

    .line 207
    :cond_7
    move v12, v0

    .line 208
    :goto_6
    iget v0, v10, Lcom/auris/audioplayer/plugin/SkinSeekbarOption;->К:I

    .line 209
    .line 210
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    invoke-virtual {v14, v0, v7}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    goto/16 :goto_1

    .line 218
    .line 219
    :cond_8
    instance-of v0, v7, Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 220
    .line 221
    if-eqz v0, :cond_a

    .line 222
    .line 223
    check-cast v7, Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 224
    .line 225
    iget v0, v7, Lcom/auris/audioplayer/plugin/SkinSelectableSkinOptions;->О:I

    .line 226
    .line 227
    invoke-virtual {v3, v9, v0}, Lׅ/x30;->getInt(Ljava/lang/String;I)I

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_1

    .line 232
    .line 233
    invoke-static {v2, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    if-eqz v7, :cond_9

    .line 238
    .line 239
    move v0, v7

    .line 240
    :cond_9
    invoke-virtual {v2, v0, v10}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 241
    .line 242
    .line 243
    goto/16 :goto_1

    .line 244
    .line 245
    :cond_a
    iget-boolean v0, v7, Lcom/auris/audioplayer/plugin/SkinOption;->X:Z

    .line 246
    .line 247
    invoke-virtual {v3, v9, v0}, Lׅ/x30;->getBoolean(Ljava/lang/String;Z)Z

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    if-eqz v0, :cond_1

    .line 252
    .line 253
    iget v0, v7, Lcom/auris/audioplayer/plugin/SkinOption;->Х:I

    .line 254
    .line 255
    if-eqz v0, :cond_c

    .line 256
    .line 257
    invoke-static {v2, v0}, Lcom/auris/utils/AUtils;->F(Landroid/content/res/Resources$Theme;I)I

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-eqz v0, :cond_b

    .line 262
    .line 263
    invoke-virtual {v2, v0, v10}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 264
    .line 265
    .line 266
    goto/16 :goto_1

    .line 267
    .line 268
    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 269
    .line 270
    const-string v9, "applySkinOptionsImpl bad style for option="

    .line 271
    .line 272
    invoke-direct {v0, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-static {v11, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 283
    .line 284
    .line 285
    goto/16 :goto_1

    .line 286
    .line 287
    :cond_c
    iget v0, v7, Lcom/auris/audioplayer/plugin/SkinOption;->х:I

    .line 288
    .line 289
    if-eqz v0, :cond_1

    .line 290
    .line 291
    invoke-virtual {v2, v0, v10}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 292
    .line 293
    .line 294
    goto/16 :goto_1

    .line 295
    .line 296
    :cond_d
    if-eqz v5, :cond_e

    .line 297
    .line 298
    invoke-virtual {v5}, Lׅ/p30;->apply()V

    .line 299
    .line 300
    .line 301
    :cond_e
    return-void
.end method

.method public final y(Lcom/auris/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Landroid/content/res/Resources;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    if-nez p3, :cond_2

    .line 4
    .line 5
    :cond_0
    sget p2, Lׅ/la1;->ActivityTheme_White:I

    .line 6
    .line 7
    if-eq p4, p2, :cond_2

    .line 8
    .line 9
    sget p2, Lׅ/la1;->ActivityTheme_Black:I

    .line 10
    .line 11
    if-ne p4, p2, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move p4, p2

    .line 15
    :cond_2
    :goto_0
    iget-object p2, p0, Lׅ/wv1;->y:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 16
    .line 17
    if-nez p9, :cond_3

    .line 18
    .line 19
    if-eqz p2, :cond_3

    .line 20
    .line 21
    iget p9, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 22
    .line 23
    if-ne p4, p9, :cond_3

    .line 24
    .line 25
    iget-object p2, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {p3, p2}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-nez p2, :cond_5

    .line 32
    .line 33
    :cond_3
    if-nez p7, :cond_4

    .line 34
    .line 35
    move-object p7, p8

    .line 36
    :cond_4
    :try_start_0
    invoke-virtual {p0, p7, p1}, Lׅ/wv1;->К(Landroid/content/res/Resources;Lcom/auris/audioplayer/plugin/SkinInfo;)Landroid/content/res/Resources$Theme;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    iput-object p2, p0, Lׅ/wv1;->A:Landroid/content/res/Resources$Theme;

    .line 41
    .line 42
    iput-wide p5, p0, Lׅ/wv1;->B:J

    .line 43
    .line 44
    iput-object p1, p0, Lׅ/wv1;->y:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 45
    .line 46
    iput-object p7, p0, Lׅ/wv1;->А:Landroid/content/res/Resources;

    .line 47
    .line 48
    sget-object p1, Lׅ/c40;->Н:Lׅ/wi0;

    .line 49
    .line 50
    invoke-virtual {p1, p3}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lׅ/c40;->H:Lׅ/ti0;

    .line 54
    .line 55
    invoke-virtual {p1, p4}, Lׅ/qg0;->у(I)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lׅ/wv1;->К:Lcom/auris/audioplayer/Application;

    .line 59
    .line 60
    if-eqz p1, :cond_5

    .line 61
    .line 62
    invoke-virtual {p1, p0, p3, p4, p2}, Lcom/auris/audioplayer/Application;->c(Lׅ/wv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    goto :goto_1

    .line 68
    :cond_5
    return-void

    .line 69
    :goto_1
    const-string p2, "SkinnableThemeManager"

    .line 70
    .line 71
    const-string p3, ""

    .line 72
    .line 73
    invoke-static {p2, p3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final К(Landroid/content/res/Resources;Lcom/auris/audioplayer/plugin/SkinInfo;)Landroid/content/res/Resources$Theme;
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget v0, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/wv1;->K:Lׅ/og0;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/og0;->clear()V

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->o:Z

    .line 17
    .line 18
    new-instance v2, Lׅ/tv1;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v0, v2}, Lׅ/wv1;->X(Landroid/content/res/Resources$Theme;ZLjava/util/function/IntUnaryOperator;)V

    .line 24
    .line 25
    .line 26
    iget v0, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->h:I

    .line 27
    .line 28
    if-ne v0, v1, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    const/4 v2, -0x1

    .line 32
    if-ne v0, v2, :cond_2

    .line 33
    .line 34
    sget-object v0, Lׅ/rx1;->А:Landroid/util/TypedValue;

    .line 35
    .line 36
    const v2, 0x7f01030f

    .line 37
    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-virtual {p1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    iput v3, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->h:I

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    iput v1, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->h:I

    .line 50
    .line 51
    :cond_2
    :goto_0
    iget v0, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->h:I

    .line 52
    .line 53
    if-nez v0, :cond_3

    .line 54
    .line 55
    const v0, 0x7f0e0004

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_1
    iget-boolean v0, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->i:Z

    .line 62
    .line 63
    const-string v2, "SkinnableThemeManager"

    .line 64
    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    const-string v0, "applyLegacyStyles applyLegacyMinMax. Please rebuild/adjust skin with new tools to avoid this"

    .line 68
    .line 69
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    const v0, 0x7f0e0003

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 76
    .line 77
    .line 78
    :cond_4
    iget v0, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->P:I

    .line 79
    .line 80
    const/16 v3, 0x3eb

    .line 81
    .line 82
    if-ge v0, v3, :cond_5

    .line 83
    .line 84
    const-string v0, "applyLegacyStyles ActivityTheme_Legacy_subAA. This will apply extra padding to TopSubAAButtons based on  TopVisButtonLayout, TopSleepTimerButtonLayout, TopRepeatButtonLayout, TopShuffleButtonLayout.  Please upgrade skin targetBuild to >= 1003 and adjust skin to avoid this"

    .line 85
    .line 86
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    const v0, 0x7f0e0045

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v0, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 93
    .line 94
    .line 95
    :cond_5
    sget-object v0, Lׅ/pv1;->B:Lׅ/pv1;

    .line 96
    .line 97
    invoke-virtual {v0, p2}, Lׅ/pv1;->x(Lcom/auris/audioplayer/plugin/SkinInfo;)Lׅ/o30;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p0, p2, p1, v0}, Lׅ/wv1;->x(Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;Landroid/content/res/Resources$Theme;Lׅ/o30;)V

    .line 102
    .line 103
    .line 104
    iget-object v0, p2, Lcom/auris/audioplayer/plugin/SkinInfo;->j:Lׅ/kg0;

    .line 105
    .line 106
    if-eqz v0, :cond_6

    .line 107
    .line 108
    new-instance v0, Lׅ/uv1;

    .line 109
    .line 110
    invoke-direct {v0, p2}, Lׅ/uv1;-><init>(Lcom/auris/audioplayer/plugin/SkinInfo;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p1, v1, v0}, Lׅ/wv1;->X(Landroid/content/res/Resources$Theme;ZLjava/util/function/IntUnaryOperator;)V

    .line 114
    .line 115
    .line 116
    :cond_6
    return-object p1
.end method

.method public final Н(Ljava/lang/String;ILjava/lang/String;ZZZZ)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v11, p3

    .line 6
    .line 7
    const-string v2, "SkinnableThemeManager"

    .line 8
    .line 9
    const-string v3, "FAIL requestedThemePath="

    .line 10
    .line 11
    const-string v5, "Invalid skin file="

    .line 12
    .line 13
    const-string v6, "initThemeAndLang FAIL no otherSkinInfo style=0x"

    .line 14
    .line 15
    const-string v7, "initThemeAndLang BAD light/darkMode specified for skin="

    .line 16
    .line 17
    const-string v0, "initThemeAndLang unverified grace expired -> deselect pak="

    .line 18
    .line 19
    const-string v8, "initThemeAndLang failed to find skin resId=0x"

    .line 20
    .line 21
    new-instance v9, Lׅ/vv1;

    .line 22
    .line 23
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v10, v1, Lׅ/y02;->В:Lcom/auris/audioplayer/Application;

    .line 27
    .line 28
    invoke-virtual {v10}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v12

    .line 32
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object v12

    .line 36
    :try_start_0
    invoke-static {v4}, Lcom/auris/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v14

    .line 40
    new-instance v15, Lׅ/vb1;

    .line 41
    .line 42
    const/4 v13, 0x6

    .line 43
    invoke-direct {v15, v10, v13}, Lׅ/vb1;-><init>(Landroid/content/Context;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v10}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 47
    .line 48
    .line 49
    move-result-object v13
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_f
    .catchall {:try_start_0 .. :try_end_0} :catchall_10

    .line 50
    :try_start_1
    new-instance v1, Ljava/util/ArrayList;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_e
    .catchall {:try_start_1 .. :try_end_1} :catchall_f

    .line 51
    .line 52
    move-object/from16 v21, v12

    .line 53
    .line 54
    const/16 v12, 0xa

    .line 55
    .line 56
    :try_start_2
    invoke-direct {v1, v12}, Ljava/util/ArrayList;-><init>(I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_d
    .catchall {:try_start_2 .. :try_end_2} :catchall_e

    .line 57
    .line 58
    .line 59
    const v19, 0x7f160022

    .line 60
    .line 61
    .line 62
    if-eqz v14, :cond_0

    .line 63
    .line 64
    const/16 v12, 0x80

    .line 65
    .line 66
    :try_start_3
    invoke-virtual {v13, v4, v12}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 67
    .line 68
    .line 69
    move-result-object v12

    .line 70
    move/from16 v22, v14

    .line 71
    .line 72
    const/4 v14, 0x4

    .line 73
    invoke-virtual {v15, v13, v12, v1, v14}, Lׅ/vb1;->х(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;I)I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    .line 75
    .line 76
    move-object/from16 v16, v13

    .line 77
    .line 78
    :goto_0
    move-object v13, v5

    .line 79
    move/from16 v5, p2

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    const/4 v2, 0x0

    .line 84
    move-object/from16 v1, p0

    .line 85
    .line 86
    :goto_1
    move/from16 v5, p2

    .line 87
    .line 88
    goto/16 :goto_20

    .line 89
    .line 90
    :catch_0
    move-exception v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    move-object v8, v4

    .line 94
    move-object/from16 v5, v21

    .line 95
    .line 96
    const/4 v13, 0x0

    .line 97
    :goto_2
    move/from16 v4, p2

    .line 98
    .line 99
    goto/16 :goto_1e

    .line 100
    .line 101
    :cond_0
    move/from16 v22, v14

    .line 102
    .line 103
    :try_start_4
    invoke-virtual {v10}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 104
    .line 105
    .line 106
    move-result-object v17

    .line 107
    const/16 v20, 0x4

    .line 108
    .line 109
    move-object/from16 v18, v1

    .line 110
    .line 111
    move-object/from16 v16, v13

    .line 112
    .line 113
    invoke-virtual/range {v15 .. v20}, Lׅ/vb1;->A(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;II)V

    .line 114
    .line 115
    .line 116
    move-object/from16 v12, v17

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :goto_3
    invoke-static {v5, v1}, Lׅ/wv1;->K(ILjava/util/ArrayList;)Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 120
    .line 121
    .line 122
    move-result-object v14
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_d
    .catchall {:try_start_4 .. :try_end_4} :catchall_e

    .line 123
    if-nez v14, :cond_5

    .line 124
    .line 125
    :try_start_5
    new-instance v12, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v12, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v5}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v8, " pak="

    .line 138
    .line 139
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v8, " in skin xml"

    .line 146
    .line 147
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    invoke-static {v2, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 155
    .line 156
    .line 157
    if-eqz p6, :cond_2

    .line 158
    .line 159
    :try_start_6
    sget v4, Lׅ/la1;->ActivityTheme_Black:I
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 160
    .line 161
    :try_start_7
    invoke-virtual {v10}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 162
    .line 163
    .line 164
    move-result-object v17

    .line 165
    const/16 v20, 0x4

    .line 166
    .line 167
    move-object/from16 v18, v1

    .line 168
    .line 169
    invoke-virtual/range {v15 .. v20}, Lׅ/vb1;->A(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;II)V

    .line 170
    .line 171
    .line 172
    invoke-static {v4, v1}, Lׅ/wv1;->K(ILjava/util/ArrayList;)Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 173
    .line 174
    .line 175
    move-result-object v14

    .line 176
    if-eqz v14, :cond_1

    .line 177
    .line 178
    move v12, v4

    .line 179
    const/4 v8, 0x0

    .line 180
    move-object/from16 v18, v1

    .line 181
    .line 182
    move-object/from16 v5, v21

    .line 183
    .line 184
    move-object/from16 v4, p0

    .line 185
    .line 186
    goto/16 :goto_8

    .line 187
    .line 188
    :cond_1
    new-instance v0, Lcom/auris/audioplayer/common/SkinnableThemeManager$NoBuiltinSkinFound;

    .line 189
    .line 190
    invoke-direct {v0}, Lcom/auris/audioplayer/common/SkinnableThemeManager$NoBuiltinSkinFound;-><init>()V

    .line 191
    .line 192
    .line 193
    throw v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 194
    :catchall_1
    move-exception v0

    .line 195
    move-object/from16 v1, p0

    .line 196
    .line 197
    move v5, v4

    .line 198
    move-object v2, v14

    .line 199
    :goto_4
    const/4 v4, 0x0

    .line 200
    goto/16 :goto_20

    .line 201
    .line 202
    :catch_1
    move-exception v0

    .line 203
    const/4 v8, 0x0

    .line 204
    move-object/from16 v1, p0

    .line 205
    .line 206
    :goto_5
    move-object v13, v14

    .line 207
    move-object/from16 v5, v21

    .line 208
    .line 209
    goto/16 :goto_1e

    .line 210
    .line 211
    :catchall_2
    move-exception v0

    .line 212
    const/4 v4, 0x0

    .line 213
    move-object/from16 v1, p0

    .line 214
    .line 215
    :goto_6
    move-object v2, v14

    .line 216
    goto/16 :goto_20

    .line 217
    .line 218
    :catch_2
    move-exception v0

    .line 219
    const/4 v8, 0x0

    .line 220
    move-object/from16 v1, p0

    .line 221
    .line 222
    move v4, v5

    .line 223
    goto :goto_5

    .line 224
    :cond_2
    if-eqz v14, :cond_4

    .line 225
    .line 226
    iget-object v3, v9, Lׅ/vv1;->А:Ljava/lang/String;

    .line 227
    .line 228
    iget-wide v6, v9, Lׅ/vv1;->В:J

    .line 229
    .line 230
    iget-object v8, v9, Lׅ/vv1;->B:Landroid/content/res/Resources;

    .line 231
    .line 232
    move-object/from16 v1, p0

    .line 233
    .line 234
    move/from16 v10, p4

    .line 235
    .line 236
    move-object v2, v14

    .line 237
    move-object/from16 v9, v21

    .line 238
    .line 239
    invoke-virtual/range {v1 .. v10}, Lׅ/wv1;->y(Lcom/auris/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Landroid/content/res/Resources;Z)V

    .line 240
    .line 241
    .line 242
    move-object v4, v1

    .line 243
    invoke-virtual {v4, v11}, Lׅ/wv1;->О(Ljava/lang/String;)Z

    .line 244
    .line 245
    .line 246
    if-eqz p7, :cond_3

    .line 247
    .line 248
    invoke-virtual {v4}, Lׅ/wv1;->х()V

    .line 249
    .line 250
    .line 251
    return-void

    .line 252
    :cond_3
    move-object v1, v4

    .line 253
    goto/16 :goto_1f

    .line 254
    .line 255
    :cond_4
    move-object/from16 v1, p0

    .line 256
    .line 257
    goto/16 :goto_1f

    .line 258
    .line 259
    :catchall_3
    move-exception v0

    .line 260
    move-object/from16 v4, p0

    .line 261
    .line 262
    move-object/from16 v5, v21

    .line 263
    .line 264
    move-object v1, v4

    .line 265
    move-object v2, v14

    .line 266
    move-object/from16 v4, p1

    .line 267
    .line 268
    goto/16 :goto_1

    .line 269
    .line 270
    :catch_3
    move-exception v0

    .line 271
    move-object/from16 v4, p0

    .line 272
    .line 273
    move-object/from16 v5, v21

    .line 274
    .line 275
    move-object/from16 v8, p1

    .line 276
    .line 277
    :goto_7
    move-object v1, v4

    .line 278
    move-object v13, v14

    .line 279
    goto/16 :goto_2

    .line 280
    .line 281
    :cond_5
    move-object/from16 v8, p1

    .line 282
    .line 283
    move-object/from16 v17, v12

    .line 284
    .line 285
    move/from16 v12, p2

    .line 286
    .line 287
    move-object/from16 v4, p0

    .line 288
    .line 289
    move-object/from16 v5, v21

    .line 290
    .line 291
    move-object/from16 v18, v1

    .line 292
    .line 293
    :goto_8
    if-eqz v22, :cond_a

    .line 294
    .line 295
    :try_start_8
    invoke-virtual {v14}, Lcom/auris/audioplayer/plugin/SkinInfo;->X()Z

    .line 296
    .line 297
    .line 298
    move-result v20

    .line 299
    if-eqz v20, :cond_a

    .line 300
    .line 301
    invoke-virtual {v14}, Lcom/auris/audioplayer/plugin/SkinInfo;->X()Z

    .line 302
    .line 303
    .line 304
    move-result v20

    .line 305
    if-eqz v20, :cond_6

    .line 306
    .line 307
    iget-boolean v1, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->О:Z
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_9
    .catchall {:try_start_8 .. :try_end_8} :catchall_a

    .line 308
    .line 309
    if-nez v1, :cond_6

    .line 310
    .line 311
    :try_start_9
    invoke-static {v14}, Lׅ/wv1;->P(Lcom/auris/audioplayer/plugin/SkinInfo;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 312
    .line 313
    .line 314
    goto :goto_a

    .line 315
    :catchall_4
    move-exception v0

    .line 316
    move-object v1, v4

    .line 317
    move-object/from16 v21, v5

    .line 318
    .line 319
    move-object v4, v8

    .line 320
    move v5, v12

    .line 321
    goto :goto_6

    .line 322
    :catch_4
    move-exception v0

    .line 323
    move-object v1, v4

    .line 324
    move v4, v12

    .line 325
    :goto_9
    move-object v13, v14

    .line 326
    goto/16 :goto_1e

    .line 327
    .line 328
    :cond_6
    :goto_a
    :try_start_a
    iget-object v1, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->p:Ljava/lang/String;

    .line 329
    .line 330
    if-eqz v1, :cond_7

    .line 331
    .line 332
    :goto_b
    move/from16 p2, v12

    .line 333
    .line 334
    goto :goto_c

    .line 335
    :cond_7
    const-string v1, "unresolved-signer"
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_9
    .catchall {:try_start_a .. :try_end_a} :catchall_a

    .line 336
    .line 337
    goto :goto_b

    .line 338
    :goto_c
    :try_start_b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 339
    .line 340
    .line 341
    move-result-wide v11

    .line 342
    invoke-static {v11, v12, v8, v1}, Lׅ/qa0;->Х(JLjava/lang/String;Ljava/lang/String;)J

    .line 343
    .line 344
    .line 345
    move-result-wide v23

    .line 346
    sub-long v11, v11, v23

    .line 347
    .line 348
    const-wide/32 v23, 0xa4cb800

    .line 349
    .line 350
    .line 351
    cmp-long v1, v11, v23

    .line 352
    .line 353
    if-ltz v1, :cond_9

    .line 354
    .line 355
    new-instance v1, Ljava/lang/StringBuilder;

    .line 356
    .line 357
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    const-string v0, " ageHrs="

    .line 364
    .line 365
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    const-wide/32 v21, 0x36ee80

    .line 369
    .line 370
    .line 371
    div-long v11, v11, v21

    .line 372
    .line 373
    invoke-virtual {v1, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    const-string v0, " signerKey="

    .line 377
    .line 378
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    iget-object v0, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->p:Ljava/lang/String;

    .line 382
    .line 383
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_8
    .catchall {:try_start_b .. :try_end_b} :catchall_9

    .line 391
    .line 392
    .line 393
    const v0, 0x7f080907

    .line 394
    .line 395
    .line 396
    const/4 v1, 0x1

    .line 397
    :try_start_c
    invoke-static {v10, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 402
    .line 403
    .line 404
    goto :goto_d

    .line 405
    :catchall_5
    move-exception v0

    .line 406
    :try_start_d
    const-string v1, ""

    .line 407
    .line 408
    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_8
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    .line 409
    .line 410
    .line 411
    :goto_d
    :try_start_e
    sget v1, Lׅ/la1;->ActivityTheme_Black:I
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_7
    .catchall {:try_start_e .. :try_end_e} :catchall_8

    .line 412
    .line 413
    :try_start_f
    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->clear()V

    .line 414
    .line 415
    .line 416
    invoke-virtual {v10}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 417
    .line 418
    .line 419
    move-result-object v17

    .line 420
    const/16 v20, 0x4

    .line 421
    .line 422
    invoke-virtual/range {v15 .. v20}, Lׅ/vb1;->A(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;Ljava/util/ArrayList;II)V

    .line 423
    .line 424
    .line 425
    move-object/from16 v10, v18

    .line 426
    .line 427
    invoke-static {v1, v10}, Lׅ/wv1;->K(ILjava/util/ArrayList;)Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 428
    .line 429
    .line 430
    move-result-object v8
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_6
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 431
    if-eqz v8, :cond_8

    .line 432
    .line 433
    const/4 v14, 0x0

    .line 434
    move-object v14, v8

    .line 435
    const/4 v8, 0x0

    .line 436
    const/16 v22, 0x0

    .line 437
    .line 438
    :goto_e
    move-object/from16 v0, v17

    .line 439
    .line 440
    goto/16 :goto_15

    .line 441
    .line 442
    :cond_8
    :try_start_10
    new-instance v0, Lcom/auris/audioplayer/common/SkinnableThemeManager$NoBuiltinSkinFound;

    .line 443
    .line 444
    invoke-direct {v0}, Lcom/auris/audioplayer/common/SkinnableThemeManager$NoBuiltinSkinFound;-><init>()V

    .line 445
    .line 446
    .line 447
    throw v0
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_5
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    .line 448
    :catchall_6
    move-exception v0

    .line 449
    move-object/from16 v11, p3

    .line 450
    .line 451
    move-object/from16 v21, v5

    .line 452
    .line 453
    move-object v2, v8

    .line 454
    :goto_f
    move v5, v1

    .line 455
    move-object v1, v4

    .line 456
    goto/16 :goto_4

    .line 457
    .line 458
    :catch_5
    move-exception v0

    .line 459
    move-object v11, v4

    .line 460
    move v4, v1

    .line 461
    move-object v1, v11

    .line 462
    move-object/from16 v11, p3

    .line 463
    .line 464
    move-object v13, v8

    .line 465
    :goto_10
    const/4 v8, 0x0

    .line 466
    goto/16 :goto_1e

    .line 467
    .line 468
    :catchall_7
    move-exception v0

    .line 469
    move-object/from16 v11, p3

    .line 470
    .line 471
    move-object/from16 v21, v5

    .line 472
    .line 473
    move-object v2, v14

    .line 474
    goto :goto_f

    .line 475
    :catch_6
    move-exception v0

    .line 476
    move-object v8, v4

    .line 477
    move v4, v1

    .line 478
    move-object v1, v8

    .line 479
    move-object/from16 v11, p3

    .line 480
    .line 481
    move-object v13, v14

    .line 482
    goto :goto_10

    .line 483
    :catchall_8
    move-exception v0

    .line 484
    move-object/from16 v11, p3

    .line 485
    .line 486
    move-object v1, v4

    .line 487
    move-object/from16 v21, v5

    .line 488
    .line 489
    move-object v2, v14

    .line 490
    const/4 v4, 0x0

    .line 491
    goto/16 :goto_1

    .line 492
    .line 493
    :catch_7
    move-exception v0

    .line 494
    move-object/from16 v11, p3

    .line 495
    .line 496
    move-object v1, v4

    .line 497
    move-object v13, v14

    .line 498
    const/4 v8, 0x0

    .line 499
    goto/16 :goto_2

    .line 500
    .line 501
    :catchall_9
    move-exception v0

    .line 502
    :goto_11
    move-object/from16 v11, p3

    .line 503
    .line 504
    move-object v1, v4

    .line 505
    move-object/from16 v21, v5

    .line 506
    .line 507
    move-object v4, v8

    .line 508
    move-object v2, v14

    .line 509
    goto/16 :goto_1

    .line 510
    .line 511
    :catch_8
    move-exception v0

    .line 512
    :goto_12
    move-object/from16 v11, p3

    .line 513
    .line 514
    goto/16 :goto_7

    .line 515
    .line 516
    :cond_9
    :goto_13
    move-object/from16 v10, v18

    .line 517
    .line 518
    goto :goto_14

    .line 519
    :catchall_a
    move-exception v0

    .line 520
    move/from16 p2, v12

    .line 521
    .line 522
    goto :goto_11

    .line 523
    :catch_9
    move-exception v0

    .line 524
    move/from16 p2, v12

    .line 525
    .line 526
    goto :goto_12

    .line 527
    :cond_a
    move/from16 p2, v12

    .line 528
    .line 529
    goto :goto_13

    .line 530
    :goto_14
    move/from16 v1, p2

    .line 531
    .line 532
    goto :goto_e

    .line 533
    :goto_15
    :try_start_11
    iget v11, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->e:I
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_c
    .catchall {:try_start_11 .. :try_end_11} :catchall_d

    .line 534
    .line 535
    if-eqz v11, :cond_c

    .line 536
    .line 537
    :try_start_12
    invoke-static {v11, v10}, Lׅ/wv1;->K(ILjava/util/ArrayList;)Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 538
    .line 539
    .line 540
    move-result-object v10

    .line 541
    iput-object v10, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->f:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 542
    .line 543
    if-eqz v10, :cond_b

    .line 544
    .line 545
    iget-boolean v6, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->g:Z

    .line 546
    .line 547
    const/4 v11, 0x1

    .line 548
    xor-int/2addr v6, v11

    .line 549
    iput-boolean v6, v10, Lcom/auris/audioplayer/plugin/SkinInfo;->g:Z

    .line 550
    .line 551
    iput-object v14, v10, Lcom/auris/audioplayer/plugin/SkinInfo;->f:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 552
    .line 553
    iget v6, v10, Lcom/auris/audioplayer/plugin/SkinInfo;->e:I

    .line 554
    .line 555
    iget v11, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 556
    .line 557
    if-eq v6, v11, :cond_c

    .line 558
    .line 559
    new-instance v6, Ljava/lang/StringBuilder;

    .line 560
    .line 561
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 565
    .line 566
    .line 567
    const-string v7, " not matching skinInfo="

    .line 568
    .line 569
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    iget-object v7, v14, Lcom/auris/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 573
    .line 574
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v6

    .line 581
    invoke-static {v2, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 582
    .line 583
    .line 584
    goto :goto_17

    .line 585
    :catchall_b
    move-exception v0

    .line 586
    move-object/from16 v11, p3

    .line 587
    .line 588
    move-object/from16 v21, v5

    .line 589
    .line 590
    move-object v2, v14

    .line 591
    move v5, v1

    .line 592
    move-object v1, v4

    .line 593
    :goto_16
    move-object v4, v8

    .line 594
    goto/16 :goto_20

    .line 595
    .line 596
    :catch_a
    move-exception v0

    .line 597
    move-object v11, v4

    .line 598
    move v4, v1

    .line 599
    move-object v1, v11

    .line 600
    move-object/from16 v11, p3

    .line 601
    .line 602
    goto/16 :goto_9

    .line 603
    .line 604
    :cond_b
    new-instance v7, Ljava/lang/StringBuilder;

    .line 605
    .line 606
    invoke-direct {v7, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 607
    .line 608
    .line 609
    iget v6, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->e:I

    .line 610
    .line 611
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 612
    .line 613
    .line 614
    move-result-object v6

    .line 615
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 616
    .line 617
    .line 618
    const-string v6, " for skinInfo="

    .line 619
    .line 620
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 621
    .line 622
    .line 623
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 624
    .line 625
    .line 626
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v6

    .line 630
    invoke-static {v2, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 631
    .line 632
    .line 633
    :cond_c
    :goto_17
    if-eqz p5, :cond_f

    .line 634
    .line 635
    sget-object v6, Lׅ/c40;->V:Lׅ/xu1;

    .line 636
    .line 637
    iget-boolean v6, v6, Lׅ/ih;->А:Z

    .line 638
    .line 639
    if-eqz v6, :cond_f

    .line 640
    .line 641
    invoke-virtual {v5}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 642
    .line 643
    .line 644
    move-result-object v6

    .line 645
    iget v6, v6, Landroid/content/res/Configuration;->uiMode:I

    .line 646
    .line 647
    and-int/lit8 v6, v6, 0x30

    .line 648
    .line 649
    const/16 v7, 0x10

    .line 650
    .line 651
    if-ne v6, v7, :cond_d

    .line 652
    .line 653
    iget-boolean v7, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->g:Z

    .line 654
    .line 655
    if-eqz v7, :cond_e

    .line 656
    .line 657
    :cond_d
    const/16 v7, 0x20

    .line 658
    .line 659
    if-ne v6, v7, :cond_f

    .line 660
    .line 661
    iget-boolean v6, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->g:Z

    .line 662
    .line 663
    if-eqz v6, :cond_f

    .line 664
    .line 665
    :cond_e
    iget-object v6, v14, Lcom/auris/audioplayer/plugin/SkinInfo;->f:Lcom/auris/audioplayer/plugin/SkinInfo;
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_a
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    .line 666
    .line 667
    if-eqz v6, :cond_f

    .line 668
    .line 669
    move-object v14, v6

    .line 670
    :cond_f
    :try_start_13
    sget-boolean v6, Lׅ/wv1;->Р:Z
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_b
    .catchall {:try_start_13 .. :try_end_13} :catchall_c

    .line 671
    .line 672
    if-eqz v6, :cond_10

    .line 673
    .line 674
    :try_start_14
    invoke-virtual {v4, v5}, Lׅ/wv1;->у(Landroid/content/res/Resources;)V

    .line 675
    .line 676
    .line 677
    :cond_10
    if-eqz v22, :cond_13

    .line 678
    .line 679
    new-instance v7, Ljava/io/File;

    .line 680
    .line 681
    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    .line 682
    .line 683
    invoke-direct {v7, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 684
    .line 685
    .line 686
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 687
    .line 688
    .line 689
    move-result v0

    .line 690
    if-eqz v0, :cond_12

    .line 691
    .line 692
    invoke-virtual {v7}, Ljava/io/File;->isFile()Z

    .line 693
    .line 694
    .line 695
    move-result v0

    .line 696
    if-eqz v0, :cond_12

    .line 697
    .line 698
    invoke-virtual {v7}, Ljava/io/File;->canRead()Z

    .line 699
    .line 700
    .line 701
    move-result v0

    .line 702
    if-eqz v0, :cond_12

    .line 703
    .line 704
    if-eqz v6, :cond_11

    .line 705
    .line 706
    invoke-virtual {v4, v7, v5, v9}, Lׅ/wv1;->Р(Ljava/io/File;Landroid/content/res/Resources;Lׅ/vv1;)V

    .line 707
    .line 708
    .line 709
    goto :goto_18

    .line 710
    :cond_11
    invoke-virtual {v4, v7, v5, v9}, Lׅ/wv1;->H(Ljava/io/File;Landroid/content/res/Resources;Lׅ/vv1;)V

    .line 711
    .line 712
    .line 713
    goto :goto_18

    .line 714
    :cond_12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 715
    .line 716
    invoke-direct {v0, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 720
    .line 721
    .line 722
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 723
    .line 724
    .line 725
    move-result-object v0

    .line 726
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_a
    .catchall {:try_start_14 .. :try_end_14} :catchall_b

    .line 727
    .line 728
    .line 729
    :cond_13
    :goto_18
    iget-object v3, v9, Lׅ/vv1;->А:Ljava/lang/String;

    .line 730
    .line 731
    iget-wide v6, v9, Lׅ/vv1;->В:J

    .line 732
    .line 733
    move-object v4, v8

    .line 734
    iget-object v8, v9, Lׅ/vv1;->B:Landroid/content/res/Resources;

    .line 735
    .line 736
    move/from16 v10, p4

    .line 737
    .line 738
    move-object v9, v5

    .line 739
    move-object v2, v14

    .line 740
    move v5, v1

    .line 741
    move-object/from16 v1, p0

    .line 742
    .line 743
    invoke-virtual/range {v1 .. v10}, Lׅ/wv1;->y(Lcom/auris/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Landroid/content/res/Resources;Z)V

    .line 744
    .line 745
    .line 746
    move-object/from16 v11, p3

    .line 747
    .line 748
    invoke-virtual {v1, v11}, Lׅ/wv1;->О(Ljava/lang/String;)Z

    .line 749
    .line 750
    .line 751
    if-eqz p7, :cond_14

    .line 752
    .line 753
    :goto_19
    invoke-virtual {v1}, Lׅ/wv1;->х()V

    .line 754
    .line 755
    .line 756
    goto/16 :goto_1f

    .line 757
    .line 758
    :catchall_c
    move-exception v0

    .line 759
    move-object/from16 v11, p3

    .line 760
    .line 761
    move v6, v1

    .line 762
    move-object v1, v4

    .line 763
    move-object v4, v8

    .line 764
    move-object v13, v14

    .line 765
    move-object/from16 v21, v5

    .line 766
    .line 767
    move v5, v6

    .line 768
    move-object v2, v13

    .line 769
    goto/16 :goto_20

    .line 770
    .line 771
    :catch_b
    move-exception v0

    .line 772
    move-object/from16 v11, p3

    .line 773
    .line 774
    move v6, v1

    .line 775
    move-object v1, v4

    .line 776
    move-object v4, v8

    .line 777
    move-object v13, v14

    .line 778
    move v4, v6

    .line 779
    goto :goto_1e

    .line 780
    :catchall_d
    move-exception v0

    .line 781
    move-object/from16 v11, p3

    .line 782
    .line 783
    move v6, v1

    .line 784
    move-object v1, v4

    .line 785
    move-object v4, v8

    .line 786
    move-object/from16 v21, v5

    .line 787
    .line 788
    move v5, v6

    .line 789
    goto/16 :goto_6

    .line 790
    .line 791
    :catch_c
    move-exception v0

    .line 792
    move-object/from16 v11, p3

    .line 793
    .line 794
    move v6, v1

    .line 795
    move-object v1, v4

    .line 796
    move-object v4, v8

    .line 797
    move v4, v6

    .line 798
    goto/16 :goto_9

    .line 799
    .line 800
    :catchall_e
    move-exception v0

    .line 801
    move-object/from16 v1, p0

    .line 802
    .line 803
    move-object/from16 v5, v21

    .line 804
    .line 805
    move-object/from16 v4, p1

    .line 806
    .line 807
    :goto_1a
    const/4 v2, 0x0

    .line 808
    goto/16 :goto_1

    .line 809
    .line 810
    :catch_d
    move-exception v0

    .line 811
    move-object/from16 v1, p0

    .line 812
    .line 813
    move-object/from16 v5, v21

    .line 814
    .line 815
    :goto_1b
    move-object/from16 v8, p1

    .line 816
    .line 817
    move/from16 v4, p2

    .line 818
    .line 819
    const/4 v13, 0x0

    .line 820
    goto :goto_1e

    .line 821
    :catchall_f
    move-exception v0

    .line 822
    move-object/from16 v1, p0

    .line 823
    .line 824
    :goto_1c
    move-object v5, v12

    .line 825
    move-object/from16 v4, p1

    .line 826
    .line 827
    move-object/from16 v21, v5

    .line 828
    .line 829
    goto :goto_1a

    .line 830
    :catch_e
    move-exception v0

    .line 831
    move-object/from16 v1, p0

    .line 832
    .line 833
    :goto_1d
    move-object v5, v12

    .line 834
    goto :goto_1b

    .line 835
    :catchall_10
    move-exception v0

    .line 836
    goto :goto_1c

    .line 837
    :catch_f
    move-exception v0

    .line 838
    goto :goto_1d

    .line 839
    :goto_1e
    :try_start_15
    new-instance v6, Ljava/lang/StringBuilder;

    .line 840
    .line 841
    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 842
    .line 843
    .line 844
    iget-object v3, v9, Lׅ/vv1;->А:Ljava/lang/String;

    .line 845
    .line 846
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 847
    .line 848
    .line 849
    const-string v3, " requestedThemePak="

    .line 850
    .line 851
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 852
    .line 853
    .line 854
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 855
    .line 856
    .line 857
    const-string v3, " requestedThemeId=0x"

    .line 858
    .line 859
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 860
    .line 861
    .line 862
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    move-result-object v3

    .line 866
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 867
    .line 868
    .line 869
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 870
    .line 871
    .line 872
    move-result-object v3

    .line 873
    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 874
    .line 875
    .line 876
    const/4 v3, 0x0

    .line 877
    iput-object v3, v9, Lׅ/vv1;->А:Ljava/lang/String;
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_12

    .line 878
    .line 879
    move v6, v4

    .line 880
    const/4 v4, 0x0

    .line 881
    move-object/from16 v21, v5

    .line 882
    .line 883
    :try_start_16
    sget v5, Lׅ/la1;->ActivityTheme_White:I
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_11

    .line 884
    .line 885
    if-eqz v13, :cond_14

    .line 886
    .line 887
    iget-wide v6, v9, Lׅ/vv1;->В:J

    .line 888
    .line 889
    iget-object v8, v9, Lׅ/vv1;->B:Landroid/content/res/Resources;

    .line 890
    .line 891
    move/from16 v10, p4

    .line 892
    .line 893
    move-object v2, v13

    .line 894
    move-object/from16 v9, v21

    .line 895
    .line 896
    invoke-virtual/range {v1 .. v10}, Lׅ/wv1;->y(Lcom/auris/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Landroid/content/res/Resources;Z)V

    .line 897
    .line 898
    .line 899
    invoke-virtual {v1, v11}, Lׅ/wv1;->О(Ljava/lang/String;)Z

    .line 900
    .line 901
    .line 902
    if-eqz p7, :cond_14

    .line 903
    .line 904
    goto/16 :goto_19

    .line 905
    .line 906
    :cond_14
    :goto_1f
    return-void

    .line 907
    :catchall_11
    move-exception v0

    .line 908
    move-object v2, v13

    .line 909
    move-object/from16 v5, v21

    .line 910
    .line 911
    move v5, v6

    .line 912
    goto :goto_20

    .line 913
    :catchall_12
    move-exception v0

    .line 914
    move v6, v4

    .line 915
    move-object v2, v13

    .line 916
    move-object/from16 v21, v5

    .line 917
    .line 918
    move v5, v6

    .line 919
    goto/16 :goto_16

    .line 920
    .line 921
    :goto_20
    if-eqz v2, :cond_15

    .line 922
    .line 923
    iget-object v3, v9, Lׅ/vv1;->А:Ljava/lang/String;

    .line 924
    .line 925
    iget-wide v6, v9, Lׅ/vv1;->В:J

    .line 926
    .line 927
    iget-object v8, v9, Lׅ/vv1;->B:Landroid/content/res/Resources;

    .line 928
    .line 929
    move/from16 v10, p4

    .line 930
    .line 931
    move-object/from16 v9, v21

    .line 932
    .line 933
    invoke-virtual/range {v1 .. v10}, Lׅ/wv1;->y(Lcom/auris/audioplayer/plugin/SkinInfo;Ljava/lang/String;Ljava/lang/String;IJLandroid/content/res/Resources;Landroid/content/res/Resources;Z)V

    .line 934
    .line 935
    .line 936
    invoke-virtual {v1, v11}, Lׅ/wv1;->О(Ljava/lang/String;)Z

    .line 937
    .line 938
    .line 939
    if-eqz p7, :cond_15

    .line 940
    .line 941
    invoke-virtual {v1}, Lׅ/wv1;->х()V

    .line 942
    .line 943
    .line 944
    :cond_15
    throw v0
.end method

.method public final О(Ljava/lang/String;)Z
    .locals 9

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    move-object p1, v0

    .line 6
    :cond_0
    iget-object v1, p0, Lׅ/wv1;->у:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1, v1}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/wv1;->у:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    :cond_1
    const/4 v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 v1, 0x0

    .line 32
    :goto_0
    iput-object p1, p0, Lׅ/wv1;->у:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v3, p0, Lׅ/y02;->В:Lcom/auris/audioplayer/Application;

    .line 35
    .line 36
    invoke-virtual {v3}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-nez v4, :cond_3

    .line 45
    .line 46
    new-instance p1, Ljava/lang/Exception;

    .line 47
    .line 48
    invoke-direct {p1}, Ljava/lang/Exception;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v0, "SkinnableThemeManager"

    .line 52
    .line 53
    const-string v1, "setLang getBaseResources is null"

    .line 54
    .line 55
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 56
    .line 57
    .line 58
    return v2

    .line 59
    :cond_3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    const/16 v5, 0x21

    .line 64
    .line 65
    if-nez v0, :cond_7

    .line 66
    .line 67
    iget-object v0, p0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 68
    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_6

    .line 80
    .line 81
    :cond_4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    const/4 v6, 0x3

    .line 86
    if-le v0, v6, :cond_5

    .line 87
    .line 88
    const/4 v0, 0x2

    .line 89
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    const/16 v8, 0x5f

    .line 94
    .line 95
    if-ne v7, v8, :cond_5

    .line 96
    .line 97
    new-instance v7, Ljava/util/Locale;

    .line 98
    .line 99
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p1, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-direct {v7, v0, p1}, Ljava/util/Locale;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iput-object v7, p0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    new-instance v0, Ljava/util/Locale;

    .line 114
    .line 115
    invoke-direct {v0, p1}, Ljava/util/Locale;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 119
    .line 120
    :cond_6
    :goto_1
    iget-object p1, p0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_7
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 124
    .line 125
    const/4 v0, 0x0

    .line 126
    if-ge p1, v5, :cond_8

    .line 127
    .line 128
    iget-object p1, p0, Lׅ/wv1;->X:Ljava/util/Locale;

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_8
    move-object p1, v0

    .line 132
    :goto_2
    iput-object v0, p0, Lׅ/wv1;->х:Ljava/util/Locale;

    .line 133
    .line 134
    :goto_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 135
    .line 136
    if-ge v0, v5, :cond_a

    .line 137
    .line 138
    if-nez p1, :cond_9

    .line 139
    .line 140
    iget-object p1, p0, Lׅ/wv1;->Х:Ljava/util/Locale;

    .line 141
    .line 142
    :cond_9
    invoke-static {p1}, Ljava/util/Locale;->setDefault(Ljava/util/Locale;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    iget-object v2, p0, Lׅ/wv1;->А:Landroid/content/res/Resources;

    .line 150
    .line 151
    invoke-virtual {v0, p1}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-virtual {v4, v0, v3}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 159
    .line 160
    .line 161
    if-eq v4, v2, :cond_b

    .line 162
    .line 163
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v0, p1}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2, v0, v3}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 175
    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_a
    invoke-static {v3, p1}, Lׅ/l1;->х(Lcom/auris/audioplayer/Application;Ljava/util/Locale;)V

    .line 179
    .line 180
    .line 181
    :cond_b
    :goto_4
    invoke-static {}, Lׅ/j90;->В()Ljava/util/Formatter;

    .line 182
    .line 183
    .line 184
    return v1
.end method

.method public final Р(Ljava/io/File;Landroid/content/res/Resources;Lׅ/vv1;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Loading skin="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "SkinnableThemeManager"

    .line 16
    .line 17
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    const/high16 v0, 0x10000000

    .line 21
    .line 22
    invoke-static {p1, v0}, Landroid/os/ParcelFileDescriptor;->open(Ljava/io/File;I)Landroid/os/ParcelFileDescriptor;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :try_start_0
    invoke-static {v0}, Landroid/content/res/loader/ResourcesProvider;->loadFromApk(Landroid/os/ParcelFileDescriptor;)Landroid/content/res/loader/ResourcesProvider;

    .line 27
    .line 28
    .line 29
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V

    .line 33
    .line 34
    .line 35
    :cond_0
    new-instance v0, Landroid/content/res/loader/ResourcesLoader;

    .line 36
    .line 37
    invoke-direct {v0}, Landroid/content/res/loader/ResourcesLoader;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/content/res/loader/ResourcesLoader;->addProvider(Landroid/content/res/loader/ResourcesProvider;)V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    new-array v1, v1, [Landroid/content/res/loader/ResourcesLoader;

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    aput-object v0, v1, v2

    .line 48
    .line 49
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->addLoaders([Landroid/content/res/loader/ResourcesLoader;)V

    .line 50
    .line 51
    .line 52
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 53
    .line 54
    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lׅ/wv1;->H:Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    iput-wide v0, p3, Lׅ/vv1;->В:J

    .line 67
    .line 68
    iput-object p2, p3, Lׅ/vv1;->B:Landroid/content/res/Resources;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p3, Lׅ/vv1;->А:Ljava/lang/String;

    .line 75
    .line 76
    return-void

    .line 77
    :catchall_0
    move-exception p1

    .line 78
    if-eqz v0, :cond_1

    .line 79
    .line 80
    :try_start_1
    invoke-virtual {v0}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catchall_1
    move-exception p2

    .line 85
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    :goto_0
    throw p1
.end method

.method public final р(ILjava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/c40;->Н:Lׅ/wi0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, p2}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lׅ/c40;->H:Lׅ/ti0;

    .line 12
    .line 13
    iget v0, v0, Lׅ/qg0;->А:I

    .line 14
    .line 15
    if-ne v0, p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2}, Lׅ/wv1;->O(ILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final у(Landroid/content/res/Resources;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/wv1;->H:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    check-cast v4, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Landroid/content/res/loader/ResourcesLoader;

    .line 24
    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    new-array v5, v5, [Landroid/content/res/loader/ResourcesLoader;

    .line 29
    .line 30
    aput-object v4, v5, v2

    .line 31
    .line 32
    invoke-virtual {p1, v5}, Landroid/content/res/Resources;->removeLoaders([Landroid/content/res/loader/ResourcesLoader;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final х()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/wv1;->x:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lׅ/wv1;->x:I

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/y02;->В:Lcom/auris/audioplayer/Application;

    .line 8
    .line 9
    const v1, 0x7f0d015b

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    const v3, 0x7f0d03c5

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v3, v1, v1, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

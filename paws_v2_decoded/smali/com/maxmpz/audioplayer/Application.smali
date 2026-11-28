.class public Lcom/maxmpz/audioplayer/Application;
.super Lcom/maxmpz/app/base/BaseApplication;
.source "_"

# interfaces
.implements Lׅ/p8;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "SdCardPath"
    }
.end annotation


# static fields
.field public static final F:[Ljava/lang/String;


# instance fields
.field public final D:Lׅ/bx;

.field public E:Z

.field public final u:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

.field public v:Lׅ/w8;

.field public w:Lׅ/ar;

.field public z:Lׅ/z5;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "com.maxmpz.PowerampSkins"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/maxmpz/audioplayer/Application;->F:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "audioplayer.Application"

    .line 10
    .line 11
    const-string v1, "Poweramp edition: uni"

    .line 12
    .line 13
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    sget-object v0, Lׅ/es2;->x:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v0, "com.maxmpz.milk.data"

    .line 22
    .line 23
    sput-object v0, Lׅ/es2;->x:Ljava/lang/String;

    .line 24
    .line 25
    new-instance v1, Landroid/net/Uri$Builder;

    .line 26
    .line 27
    invoke-direct {v1}, Landroid/net/Uri$Builder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "content"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1, v0}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, Lׅ/es2;->X:Landroid/net/Uri;

    .line 45
    .line 46
    :goto_0
    const-string v0, "__DbAPI"

    .line 47
    .line 48
    sput-object v0, Lcom/maxmpz/milk/data/MilkRestProvider;->A:Ljava/lang/String;

    .line 49
    .line 50
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/app/base/BaseApplication;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;-><init>(Lcom/maxmpz/audioplayer/Application;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/Application;->u:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 10
    .line 11
    new-instance v0, Lׅ/bx;

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    const-class v2, Ljava/lang/String;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-direct {v0, v3, v1, v2}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final C(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, Lׅ/ww0;->р(Landroid/content/Context;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "milk_presets/"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lׅ/ww0;->X(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final P()[Lׅ/j3;
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [Lׅ/j3;

    .line 3
    .line 4
    sget-object v1, Lׅ/p20;->Н:Lׅ/p20;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lׅ/a20;->Н:Lׅ/a20;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    sget-object v1, Lׅ/z10;->Н:Lׅ/z10;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    aput-object v1, v0, v2

    .line 23
    .line 24
    return-object v0
.end method

.method public final a(Lׅ/sv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/app/base/BaseApplication;->a(Lׅ/sv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 5
    .line 6
    monitor-enter p1

    .line 7
    :try_start_0
    iget-object p2, p0, Lcom/maxmpz/audioplayer/Application;->z:Lׅ/z5;

    .line 8
    .line 9
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz p2, :cond_2

    .line 11
    .line 12
    const p1, 0x7f01046f

    .line 13
    .line 14
    .line 15
    const p3, 0x7f010470

    .line 16
    .line 17
    .line 18
    filled-new-array {p1, p3}, [I

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p4, p1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-virtual {p1, p3, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 28
    .line 29
    .line 30
    move-result p4

    .line 31
    const/4 v0, 0x1

    .line 32
    invoke-virtual {p1, v0, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 37
    .line 38
    .line 39
    iget-boolean p1, p2, Lׅ/i;->Р:Z

    .line 40
    .line 41
    if-nez p1, :cond_0

    .line 42
    .line 43
    if-eqz p4, :cond_0

    .line 44
    .line 45
    iget v0, p2, Lׅ/i;->о:I

    .line 46
    .line 47
    if-ne v0, p4, :cond_1

    .line 48
    .line 49
    :cond_0
    if-eqz p1, :cond_2

    .line 50
    .line 51
    if-eqz p3, :cond_2

    .line 52
    .line 53
    iget p1, p2, Lׅ/i;->o:I

    .line 54
    .line 55
    if-eq p1, p3, :cond_2

    .line 56
    .line 57
    :cond_1
    iput p4, p2, Lׅ/i;->о:I

    .line 58
    .line 59
    iput p3, p2, Lׅ/i;->o:I

    .line 60
    .line 61
    invoke-virtual {p2, p4, p3}, Lׅ/i;->Н(II)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void

    .line 65
    :catchall_0
    move-exception p2

    .line 66
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    throw p2
.end method

.method public final b(II)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    sget-object v2, Lׅ/p20;->I0:Lׅ/ci0;

    .line 6
    .line 7
    iget v3, v2, Lׅ/zf0;->А:I

    .line 8
    .line 9
    const v4, 0xfffbf

    .line 10
    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    invoke-static {v4}, Lׅ/p20;->e(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    sget-object v3, Lׅ/q20;->Р:Lׅ/ci0;

    .line 18
    .line 19
    iget v5, v3, Lׅ/zf0;->А:I

    .line 20
    .line 21
    if-nez v5, :cond_1

    .line 22
    .line 23
    sget v5, Lׅ/d91;->ActivityTheme_Black:I

    .line 24
    .line 25
    invoke-virtual {v3, v5}, Lׅ/zf0;->у(I)V

    .line 26
    .line 27
    .line 28
    :cond_1
    const/16 v5, 0x209

    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    if-gt v1, v5, :cond_2

    .line 32
    .line 33
    sget-boolean v5, Lׅ/p31;->o:Z

    .line 34
    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    sget-object v5, Lׅ/p20;->n0:Lׅ/mt1;

    .line 38
    .line 39
    invoke-virtual {v5, v6}, Lׅ/hh;->у(Z)V

    .line 40
    .line 41
    .line 42
    :cond_2
    const/16 v5, 0x215

    .line 43
    .line 44
    if-gt v1, v5, :cond_3

    .line 45
    .line 46
    sget-object v5, Lׅ/p20;->C0:Lׅ/pt1;

    .line 47
    .line 48
    invoke-virtual {v5, v6}, Lׅ/zf0;->у(I)V

    .line 49
    .line 50
    .line 51
    :cond_3
    const/16 v5, 0x227

    .line 52
    .line 53
    if-ge v1, v5, :cond_4

    .line 54
    .line 55
    sget-object v5, Lׅ/a20;->b:Lׅ/mt1;

    .line 56
    .line 57
    invoke-virtual {v5, v6}, Lׅ/hh;->у(Z)V

    .line 58
    .line 59
    .line 60
    :cond_4
    const/16 v5, 0x2bd

    .line 61
    .line 62
    const/16 v7, 0x19

    .line 63
    .line 64
    const/16 v8, 0x17

    .line 65
    .line 66
    const/16 v9, 0x1a

    .line 67
    .line 68
    if-ge v1, v5, :cond_8

    .line 69
    .line 70
    sget-object v5, Lׅ/p20;->V0:Lׅ/pt1;

    .line 71
    .line 72
    iget v10, v5, Lׅ/zf0;->А:I

    .line 73
    .line 74
    if-nez v10, :cond_5

    .line 75
    .line 76
    const/4 v10, 0x6

    .line 77
    invoke-virtual {v5, v10}, Lׅ/zf0;->у(I)V

    .line 78
    .line 79
    .line 80
    :cond_5
    sget-object v5, Lׅ/p20;->j0:Lׅ/mt1;

    .line 81
    .line 82
    invoke-virtual {v5, v6}, Lׅ/hh;->у(Z)V

    .line 83
    .line 84
    .line 85
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 86
    .line 87
    if-lt v5, v8, :cond_6

    .line 88
    .line 89
    sget-boolean v10, Lׅ/p31;->В:Z

    .line 90
    .line 91
    if-eqz v10, :cond_6

    .line 92
    .line 93
    if-le v5, v7, :cond_7

    .line 94
    .line 95
    :cond_6
    if-ge v5, v9, :cond_8

    .line 96
    .line 97
    const-string v5, "htc"

    .line 98
    .line 99
    sget-object v10, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v5, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-eqz v5, :cond_8

    .line 106
    .line 107
    :cond_7
    sget-object v5, Lׅ/p20;->c1:Lׅ/mt1;

    .line 108
    .line 109
    invoke-virtual {v5, v6}, Lׅ/hh;->у(Z)V

    .line 110
    .line 111
    .line 112
    :cond_8
    const/16 v5, 0x2bf

    .line 113
    .line 114
    const/4 v10, 0x0

    .line 115
    if-ge v1, v5, :cond_9

    .line 116
    .line 117
    sget-object v5, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 118
    .line 119
    const-string v11, "Flyme"

    .line 120
    .line 121
    invoke-virtual {v5, v11}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-eqz v5, :cond_9

    .line 126
    .line 127
    sget-object v5, Lׅ/p20;->G0:Lׅ/pt1;

    .line 128
    .line 129
    invoke-virtual {v5, v10}, Lׅ/zf0;->у(I)V

    .line 130
    .line 131
    .line 132
    :cond_9
    const/16 v5, 0x316

    .line 133
    .line 134
    const/16 v11, 0x64

    .line 135
    .line 136
    const/4 v12, 0x5

    .line 137
    if-ge v1, v5, :cond_a

    .line 138
    .line 139
    invoke-static {v4}, Lׅ/p20;->e(I)V

    .line 140
    .line 141
    .line 142
    sget-object v5, Lׅ/q20;->q:Lׅ/pt1;

    .line 143
    .line 144
    invoke-virtual {v5, v12}, Lׅ/zf0;->у(I)V

    .line 145
    .line 146
    .line 147
    sget-object v5, Lׅ/q20;->r:Lׅ/pt1;

    .line 148
    .line 149
    invoke-virtual {v5, v11}, Lׅ/zf0;->у(I)V

    .line 150
    .line 151
    .line 152
    sget-object v5, Lׅ/q20;->s:Lׅ/pt1;

    .line 153
    .line 154
    invoke-virtual {v5, v12}, Lׅ/zf0;->у(I)V

    .line 155
    .line 156
    .line 157
    const/16 v5, 0x96

    .line 158
    .line 159
    sget-object v13, Lׅ/q20;->t:Lׅ/pt1;

    .line 160
    .line 161
    invoke-virtual {v13, v5}, Lׅ/zf0;->у(I)V

    .line 162
    .line 163
    .line 164
    invoke-static {v1}, Lׅ/a20;->e(I)V

    .line 165
    .line 166
    .line 167
    :cond_a
    const/16 v5, 0x317

    .line 168
    .line 169
    if-ge v1, v5, :cond_b

    .line 170
    .line 171
    invoke-static {v10}, Lׅ/qz0;->Р(Z)Z

    .line 172
    .line 173
    .line 174
    sget-object v5, Lׅ/p20;->G0:Lׅ/pt1;

    .line 175
    .line 176
    invoke-virtual {v5, v10}, Lׅ/zf0;->у(I)V

    .line 177
    .line 178
    .line 179
    :cond_b
    const/16 v5, 0x318

    .line 180
    .line 181
    const/4 v13, 0x4

    .line 182
    const/4 v14, 0x3

    .line 183
    if-ge v1, v5, :cond_e

    .line 184
    .line 185
    sget-boolean v5, Lׅ/p31;->Х:Z

    .line 186
    .line 187
    if-nez v5, :cond_c

    .line 188
    .line 189
    sget-boolean v5, Lׅ/p31;->В:Z

    .line 190
    .line 191
    if-nez v5, :cond_c

    .line 192
    .line 193
    sget-boolean v5, Lׅ/p31;->х:Z

    .line 194
    .line 195
    if-nez v5, :cond_c

    .line 196
    .line 197
    sget-boolean v5, Lׅ/p31;->А:Z

    .line 198
    .line 199
    if-eqz v5, :cond_d

    .line 200
    .line 201
    :cond_c
    sget-object v5, Lׅ/p20;->o0:Lׅ/mt1;

    .line 202
    .line 203
    invoke-virtual {v5, v10}, Lׅ/hh;->у(Z)V

    .line 204
    .line 205
    .line 206
    :cond_d
    sget-object v5, Lׅ/q20;->р:Lׅ/pt1;

    .line 207
    .line 208
    invoke-virtual {v5, v10}, Lׅ/zf0;->у(I)V

    .line 209
    .line 210
    .line 211
    sget-object v5, Lׅ/a20;->m0:Lׅ/ci0;

    .line 212
    .line 213
    invoke-virtual {v5, v6}, Lׅ/zf0;->у(I)V

    .line 214
    .line 215
    .line 216
    sget-object v5, Lׅ/a20;->r0:Lׅ/ci0;

    .line 217
    .line 218
    invoke-virtual {v5, v12}, Lׅ/zf0;->у(I)V

    .line 219
    .line 220
    .line 221
    sget-object v5, Lׅ/a20;->s0:Lׅ/ci0;

    .line 222
    .line 223
    invoke-virtual {v5, v14}, Lׅ/zf0;->у(I)V

    .line 224
    .line 225
    .line 226
    sget-object v5, Lׅ/a20;->z0:Lׅ/ci0;

    .line 227
    .line 228
    invoke-virtual {v5, v13}, Lׅ/zf0;->у(I)V

    .line 229
    .line 230
    .line 231
    sget-object v5, Lׅ/a20;->D0:Lׅ/ci0;

    .line 232
    .line 233
    invoke-virtual {v5, v13}, Lׅ/zf0;->у(I)V

    .line 234
    .line 235
    .line 236
    sget-object v5, Lׅ/a20;->H0:Lׅ/ci0;

    .line 237
    .line 238
    invoke-virtual {v5, v13}, Lׅ/zf0;->у(I)V

    .line 239
    .line 240
    .line 241
    sget-object v5, Lׅ/a20;->o0:Lׅ/ci0;

    .line 242
    .line 243
    invoke-virtual {v5, v12}, Lׅ/zf0;->у(I)V

    .line 244
    .line 245
    .line 246
    sget-object v5, Lׅ/a20;->q0:Lׅ/ci0;

    .line 247
    .line 248
    invoke-virtual {v5, v14}, Lׅ/zf0;->у(I)V

    .line 249
    .line 250
    .line 251
    sget-object v5, Lׅ/a20;->n0:Lׅ/ci0;

    .line 252
    .line 253
    invoke-virtual {v5, v14}, Lׅ/zf0;->у(I)V

    .line 254
    .line 255
    .line 256
    sget-object v5, Lׅ/a20;->p0:Lׅ/ci0;

    .line 257
    .line 258
    invoke-virtual {v5, v14}, Lׅ/zf0;->у(I)V

    .line 259
    .line 260
    .line 261
    invoke-static {v4}, Lׅ/p20;->e(I)V

    .line 262
    .line 263
    .line 264
    :cond_e
    const/16 v4, 0x31b

    .line 265
    .line 266
    const/4 v5, 0x0

    .line 267
    if-ge v1, v4, :cond_f

    .line 268
    .line 269
    sget v4, Lׅ/d91;->ActivityTheme_Black:I

    .line 270
    .line 271
    invoke-virtual {v3, v4}, Lׅ/zf0;->у(I)V

    .line 272
    .line 273
    .line 274
    sget-object v3, Lׅ/q20;->H:Lׅ/fi0;

    .line 275
    .line 276
    invoke-virtual {v3, v5}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    sget-object v3, Lׅ/p20;->o0:Lׅ/mt1;

    .line 280
    .line 281
    invoke-virtual {v3, v10}, Lׅ/hh;->у(Z)V

    .line 282
    .line 283
    .line 284
    sget-object v3, Lׅ/a20;->n0:Lׅ/ci0;

    .line 285
    .line 286
    iget v4, v3, Lׅ/zf0;->А:I

    .line 287
    .line 288
    sget-object v15, Lׅ/a20;->O0:Lׅ/ci0;

    .line 289
    .line 290
    invoke-virtual {v15, v4}, Lׅ/zf0;->у(I)V

    .line 291
    .line 292
    .line 293
    iget v4, v3, Lׅ/zf0;->А:I

    .line 294
    .line 295
    sget-object v15, Lׅ/a20;->P0:Lׅ/ci0;

    .line 296
    .line 297
    invoke-virtual {v15, v4}, Lׅ/zf0;->у(I)V

    .line 298
    .line 299
    .line 300
    iget v4, v3, Lׅ/zf0;->А:I

    .line 301
    .line 302
    sget-object v15, Lׅ/a20;->Q0:Lׅ/ci0;

    .line 303
    .line 304
    invoke-virtual {v15, v4}, Lׅ/zf0;->у(I)V

    .line 305
    .line 306
    .line 307
    iget v4, v3, Lׅ/zf0;->А:I

    .line 308
    .line 309
    sget-object v15, Lׅ/a20;->R0:Lׅ/ci0;

    .line 310
    .line 311
    invoke-virtual {v15, v4}, Lׅ/zf0;->у(I)V

    .line 312
    .line 313
    .line 314
    iget v4, v3, Lׅ/zf0;->А:I

    .line 315
    .line 316
    sget-object v15, Lׅ/a20;->S0:Lׅ/ci0;

    .line 317
    .line 318
    invoke-virtual {v15, v4}, Lׅ/zf0;->у(I)V

    .line 319
    .line 320
    .line 321
    sget-object v4, Lׅ/a20;->v0:Lׅ/ci0;

    .line 322
    .line 323
    invoke-virtual {v4, v12}, Lׅ/zf0;->у(I)V

    .line 324
    .line 325
    .line 326
    iget v4, v3, Lׅ/zf0;->А:I

    .line 327
    .line 328
    sget-object v15, Lׅ/a20;->w0:Lׅ/ci0;

    .line 329
    .line 330
    invoke-virtual {v15, v4}, Lׅ/zf0;->у(I)V

    .line 331
    .line 332
    .line 333
    sget-object v4, Lׅ/a20;->r0:Lׅ/ci0;

    .line 334
    .line 335
    iget v15, v4, Lׅ/zf0;->А:I

    .line 336
    .line 337
    sget-object v13, Lׅ/a20;->x0:Lׅ/ci0;

    .line 338
    .line 339
    invoke-virtual {v13, v15}, Lׅ/zf0;->у(I)V

    .line 340
    .line 341
    .line 342
    sget-object v13, Lׅ/a20;->s0:Lׅ/ci0;

    .line 343
    .line 344
    iget v15, v13, Lׅ/zf0;->А:I

    .line 345
    .line 346
    sget-object v14, Lׅ/a20;->y0:Lׅ/ci0;

    .line 347
    .line 348
    invoke-virtual {v14, v15}, Lׅ/zf0;->у(I)V

    .line 349
    .line 350
    .line 351
    iget v14, v3, Lׅ/zf0;->А:I

    .line 352
    .line 353
    sget-object v15, Lׅ/a20;->A0:Lׅ/ci0;

    .line 354
    .line 355
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 356
    .line 357
    .line 358
    iget v14, v4, Lׅ/zf0;->А:I

    .line 359
    .line 360
    sget-object v15, Lׅ/a20;->B0:Lׅ/ci0;

    .line 361
    .line 362
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 363
    .line 364
    .line 365
    iget v14, v13, Lׅ/zf0;->А:I

    .line 366
    .line 367
    sget-object v15, Lׅ/a20;->C0:Lׅ/ci0;

    .line 368
    .line 369
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 370
    .line 371
    .line 372
    iget v14, v3, Lׅ/zf0;->А:I

    .line 373
    .line 374
    sget-object v15, Lׅ/a20;->E0:Lׅ/ci0;

    .line 375
    .line 376
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 377
    .line 378
    .line 379
    iget v14, v4, Lׅ/zf0;->А:I

    .line 380
    .line 381
    sget-object v15, Lׅ/a20;->F0:Lׅ/ci0;

    .line 382
    .line 383
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 384
    .line 385
    .line 386
    iget v14, v13, Lׅ/zf0;->А:I

    .line 387
    .line 388
    sget-object v15, Lׅ/a20;->G0:Lׅ/ci0;

    .line 389
    .line 390
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 391
    .line 392
    .line 393
    iget v14, v3, Lׅ/zf0;->А:I

    .line 394
    .line 395
    sget-object v15, Lׅ/a20;->I0:Lׅ/ci0;

    .line 396
    .line 397
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 398
    .line 399
    .line 400
    iget v14, v4, Lׅ/zf0;->А:I

    .line 401
    .line 402
    sget-object v15, Lׅ/a20;->J0:Lׅ/ci0;

    .line 403
    .line 404
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 405
    .line 406
    .line 407
    iget v14, v13, Lׅ/zf0;->А:I

    .line 408
    .line 409
    sget-object v15, Lׅ/a20;->K0:Lׅ/ci0;

    .line 410
    .line 411
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 412
    .line 413
    .line 414
    sget-object v14, Lׅ/a20;->L0:Lׅ/ci0;

    .line 415
    .line 416
    invoke-virtual {v14, v12}, Lׅ/zf0;->у(I)V

    .line 417
    .line 418
    .line 419
    iget v14, v3, Lׅ/zf0;->А:I

    .line 420
    .line 421
    sget-object v15, Lׅ/a20;->M0:Lׅ/ci0;

    .line 422
    .line 423
    invoke-virtual {v15, v14}, Lׅ/zf0;->у(I)V

    .line 424
    .line 425
    .line 426
    iget v4, v4, Lׅ/zf0;->А:I

    .line 427
    .line 428
    sget-object v14, Lׅ/a20;->t0:Lׅ/ci0;

    .line 429
    .line 430
    invoke-virtual {v14, v4}, Lׅ/zf0;->у(I)V

    .line 431
    .line 432
    .line 433
    iget v4, v13, Lׅ/zf0;->А:I

    .line 434
    .line 435
    sget-object v13, Lׅ/a20;->u0:Lׅ/ci0;

    .line 436
    .line 437
    invoke-virtual {v13, v4}, Lׅ/zf0;->у(I)V

    .line 438
    .line 439
    .line 440
    iget v3, v3, Lׅ/zf0;->А:I

    .line 441
    .line 442
    sget-object v4, Lׅ/a20;->N0:Lׅ/ci0;

    .line 443
    .line 444
    invoke-virtual {v4, v3}, Lׅ/zf0;->у(I)V

    .line 445
    .line 446
    .line 447
    :cond_f
    const/16 v3, 0x31c

    .line 448
    .line 449
    if-ge v1, v3, :cond_10

    .line 450
    .line 451
    sget-object v3, Lׅ/a20;->n0:Lׅ/ci0;

    .line 452
    .line 453
    iget v3, v3, Lׅ/zf0;->А:I

    .line 454
    .line 455
    sget-object v4, Lׅ/a20;->T0:Lׅ/ci0;

    .line 456
    .line 457
    invoke-virtual {v4, v3}, Lׅ/zf0;->у(I)V

    .line 458
    .line 459
    .line 460
    invoke-static {v1}, Lׅ/a20;->e(I)V

    .line 461
    .line 462
    .line 463
    :cond_10
    const/16 v3, 0x31d

    .line 464
    .line 465
    const/4 v4, 0x2

    .line 466
    if-ge v1, v3, :cond_11

    .line 467
    .line 468
    iget v3, v2, Lׅ/zf0;->А:I

    .line 469
    .line 470
    or-int/2addr v3, v4

    .line 471
    invoke-static {v3}, Lׅ/p20;->e(I)V

    .line 472
    .line 473
    .line 474
    :cond_11
    const/16 v3, 0x31e

    .line 475
    .line 476
    const/16 v13, 0x400

    .line 477
    .line 478
    if-ge v1, v3, :cond_12

    .line 479
    .line 480
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 485
    .line 486
    .line 487
    move-result-object v3

    .line 488
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 489
    .line 490
    if-lt v14, v9, :cond_12

    .line 491
    .line 492
    iget v3, v3, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 493
    .line 494
    if-lt v3, v13, :cond_12

    .line 495
    .line 496
    sget-object v3, Lׅ/p20;->J:Lׅ/mt1;

    .line 497
    .line 498
    invoke-virtual {v3, v6}, Lׅ/hh;->у(Z)V

    .line 499
    .line 500
    .line 501
    :cond_12
    const/16 v3, 0x32a

    .line 502
    .line 503
    if-ge v1, v3, :cond_13

    .line 504
    .line 505
    sget-object v3, Lׅ/p20;->J0:Lׅ/ci0;

    .line 506
    .line 507
    const/4 v14, -0x1

    .line 508
    invoke-virtual {v3, v14}, Lׅ/zf0;->у(I)V

    .line 509
    .line 510
    .line 511
    sget-object v3, Lׅ/p20;->b0:Lׅ/mt1;

    .line 512
    .line 513
    invoke-virtual {v3, v6}, Lׅ/hh;->у(Z)V

    .line 514
    .line 515
    .line 516
    :cond_13
    const/16 v3, 0x32f

    .line 517
    .line 518
    if-ge v1, v3, :cond_17

    .line 519
    .line 520
    sget-boolean v3, Lׅ/r9;->А:Z

    .line 521
    .line 522
    sget-object v14, Lׅ/p20;->m:Lׅ/mt1;

    .line 523
    .line 524
    invoke-virtual {v14, v3}, Lׅ/hh;->у(Z)V

    .line 525
    .line 526
    .line 527
    sget-boolean v3, Lׅ/r9;->A:Z

    .line 528
    .line 529
    sget-object v14, Lׅ/p20;->n:Lׅ/mt1;

    .line 530
    .line 531
    invoke-virtual {v14, v3}, Lׅ/hh;->у(Z)V

    .line 532
    .line 533
    .line 534
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 535
    .line 536
    if-gt v3, v8, :cond_14

    .line 537
    .line 538
    sget v3, Lׅ/p31;->о:I

    .line 539
    .line 540
    const/16 v8, 0x100

    .line 541
    .line 542
    if-lt v3, v8, :cond_15

    .line 543
    .line 544
    :cond_14
    sget v3, Lׅ/p31;->о:I

    .line 545
    .line 546
    const/16 v8, 0x80

    .line 547
    .line 548
    if-ge v3, v8, :cond_16

    .line 549
    .line 550
    :cond_15
    sget-object v3, Lׅ/p20;->I:Lׅ/mt1;

    .line 551
    .line 552
    invoke-virtual {v3, v10}, Lׅ/hh;->у(Z)V

    .line 553
    .line 554
    .line 555
    goto :goto_0

    .line 556
    :cond_16
    const/16 v8, 0xc0

    .line 557
    .line 558
    if-lt v3, v8, :cond_17

    .line 559
    .line 560
    sget-object v3, Lׅ/p20;->I:Lׅ/mt1;

    .line 561
    .line 562
    invoke-virtual {v3, v6}, Lׅ/hh;->у(Z)V

    .line 563
    .line 564
    .line 565
    :cond_17
    :goto_0
    const/16 v3, 0x330

    .line 566
    .line 567
    if-ge v1, v3, :cond_18

    .line 568
    .line 569
    sget-object v3, Lׅ/p20;->i0:Lׅ/mt1;

    .line 570
    .line 571
    invoke-virtual {v3, v6}, Lׅ/hh;->у(Z)V

    .line 572
    .line 573
    .line 574
    sget-object v3, Lׅ/p20;->Z:Lׅ/mt1;

    .line 575
    .line 576
    invoke-virtual {v3, v6}, Lׅ/hh;->у(Z)V

    .line 577
    .line 578
    .line 579
    :cond_18
    const/16 v3, 0x331

    .line 580
    .line 581
    if-ge v1, v3, :cond_19

    .line 582
    .line 583
    sget-boolean v8, Lׅ/r9;->А:Z

    .line 584
    .line 585
    sget-object v14, Lׅ/p20;->m:Lׅ/mt1;

    .line 586
    .line 587
    invoke-virtual {v14, v8}, Lׅ/hh;->у(Z)V

    .line 588
    .line 589
    .line 590
    :cond_19
    const/16 v8, 0x1c

    .line 591
    .line 592
    if-ge v1, v3, :cond_1a

    .line 593
    .line 594
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 595
    .line 596
    if-lt v3, v8, :cond_1a

    .line 597
    .line 598
    invoke-static {v10}, Lׅ/qz0;->Р(Z)Z

    .line 599
    .line 600
    .line 601
    :cond_1a
    if-gez v1, :cond_1b

    .line 602
    .line 603
    sget-object v3, Lׅ/p20;->W0:Lׅ/mt1;

    .line 604
    .line 605
    invoke-virtual {v3, v6}, Lׅ/hh;->у(Z)V

    .line 606
    .line 607
    .line 608
    :cond_1b
    const/16 v3, 0x332

    .line 609
    .line 610
    if-ge v1, v3, :cond_1c

    .line 611
    .line 612
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 613
    .line 614
    if-lt v3, v8, :cond_1c

    .line 615
    .line 616
    sget-boolean v3, Lׅ/p31;->А:Z

    .line 617
    .line 618
    if-eqz v3, :cond_1c

    .line 619
    .line 620
    invoke-static {v10}, Lׅ/qz0;->Р(Z)Z

    .line 621
    .line 622
    .line 623
    :cond_1c
    const/16 v3, 0x336

    .line 624
    .line 625
    const-string v14, "com.maxmpz.audioplayer/output.cc"

    .line 626
    .line 627
    const-string v15, "com.maxmpz.audioplayer/output.athd"

    .line 628
    .line 629
    if-ge v1, v3, :cond_1d

    .line 630
    .line 631
    invoke-static {v14, v10}, Lׅ/qz0;->P(Ljava/lang/String;Z)Z

    .line 632
    .line 633
    .line 634
    sget-object v3, Lׅ/z10;->о:Lׅ/st1;

    .line 635
    .line 636
    invoke-virtual {v3, v14}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 637
    .line 638
    .line 639
    invoke-static {v15, v5, v4, v10}, Lׅ/qz0;->р(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 640
    .line 641
    .line 642
    :cond_1d
    const/16 v3, 0x339

    .line 643
    .line 644
    if-ge v1, v3, :cond_1e

    .line 645
    .line 646
    sget-object v3, Lׅ/a20;->d1:Lׅ/di0;

    .line 647
    .line 648
    iget-wide v12, v3, Lׅ/gn0;->B:J

    .line 649
    .line 650
    const-wide v16, 0x5f36c9334L

    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    cmp-long v18, v12, v16

    .line 656
    .line 657
    if-lez v18, :cond_1e

    .line 658
    .line 659
    const-wide/16 v16, 0x3e8

    .line 660
    .line 661
    div-long v12, v12, v16

    .line 662
    .line 663
    invoke-virtual {v3, v12, v13}, Lׅ/gn0;->у(J)V

    .line 664
    .line 665
    .line 666
    :cond_1e
    const/16 v3, 0x33c

    .line 667
    .line 668
    if-ge v1, v3, :cond_1f

    .line 669
    .line 670
    sget-boolean v12, Lׅ/p31;->О:Z

    .line 671
    .line 672
    if-eqz v12, :cond_1f

    .line 673
    .line 674
    sget-object v12, Lׅ/p20;->k0:Lׅ/mt1;

    .line 675
    .line 676
    invoke-virtual {v12, v10}, Lׅ/hh;->у(Z)V

    .line 677
    .line 678
    .line 679
    :cond_1f
    if-ge v1, v3, :cond_21

    .line 680
    .line 681
    sget-boolean v3, Lׅ/p31;->Н:Z

    .line 682
    .line 683
    if-eqz v3, :cond_20

    .line 684
    .line 685
    const-string v3, "x5"

    .line 686
    .line 687
    sget-object v12, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 688
    .line 689
    invoke-virtual {v3, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 690
    .line 691
    .line 692
    move-result v3

    .line 693
    if-eqz v3, :cond_20

    .line 694
    .line 695
    invoke-static {v10}, Lׅ/qz0;->Р(Z)Z

    .line 696
    .line 697
    .line 698
    sget-object v3, Lׅ/p20;->r0:Lׅ/mt1;

    .line 699
    .line 700
    invoke-virtual {v3, v10}, Lׅ/hh;->у(Z)V

    .line 701
    .line 702
    .line 703
    goto :goto_1

    .line 704
    :cond_20
    sget-boolean v3, Lׅ/p31;->p:Z

    .line 705
    .line 706
    if-eqz v3, :cond_21

    .line 707
    .line 708
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 709
    .line 710
    if-ne v3, v9, :cond_21

    .line 711
    .line 712
    invoke-static {v15, v5, v4, v10}, Lׅ/qz0;->р(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 713
    .line 714
    .line 715
    :cond_21
    :goto_1
    const/16 v3, 0x33d

    .line 716
    .line 717
    if-ge v1, v3, :cond_22

    .line 718
    .line 719
    sget-object v3, Lׅ/p20;->o1:Lׅ/mt1;

    .line 720
    .line 721
    iget-boolean v12, v3, Lׅ/hh;->А:Z

    .line 722
    .line 723
    if-eqz v12, :cond_22

    .line 724
    .line 725
    invoke-virtual {v3, v10}, Lׅ/hh;->у(Z)V

    .line 726
    .line 727
    .line 728
    :cond_22
    const/16 v3, 0x33e

    .line 729
    .line 730
    if-ge v1, v3, :cond_24

    .line 731
    .line 732
    sget-boolean v3, Lׅ/p31;->у:Z

    .line 733
    .line 734
    if-eqz v3, :cond_23

    .line 735
    .line 736
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 737
    .line 738
    if-ne v3, v9, :cond_23

    .line 739
    .line 740
    const-string v3, "LM-G710"

    .line 741
    .line 742
    sget-object v12, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 743
    .line 744
    invoke-virtual {v3, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 745
    .line 746
    .line 747
    move-result v3

    .line 748
    if-eqz v3, :cond_23

    .line 749
    .line 750
    invoke-static {v10}, Lׅ/qz0;->Р(Z)Z

    .line 751
    .line 752
    .line 753
    :cond_23
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 754
    .line 755
    if-lt v3, v8, :cond_24

    .line 756
    .line 757
    const-string v3, "headset"

    .line 758
    .line 759
    invoke-static {v15, v3, v5}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    .line 760
    .line 761
    .line 762
    move-result-object v3

    .line 763
    iget-object v12, v3, Lׅ/x10;->с:Lׅ/ci0;

    .line 764
    .line 765
    iget v12, v12, Lׅ/zf0;->А:I

    .line 766
    .line 767
    const v13, 0x2ee00

    .line 768
    .line 769
    .line 770
    if-le v12, v13, :cond_24

    .line 771
    .line 772
    invoke-virtual {v3, v13}, Lׅ/x10;->f(I)V

    .line 773
    .line 774
    .line 775
    :cond_24
    const/16 v3, 0x33f

    .line 776
    .line 777
    if-ge v1, v3, :cond_25

    .line 778
    .line 779
    sget-object v12, Lׅ/a20;->a1:Lׅ/ci0;

    .line 780
    .line 781
    invoke-virtual {v12, v6}, Lׅ/zf0;->у(I)V

    .line 782
    .line 783
    .line 784
    :cond_25
    const-string v12, "mt"

    .line 785
    .line 786
    if-ge v1, v3, :cond_26

    .line 787
    .line 788
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 789
    .line 790
    if-lt v3, v8, :cond_26

    .line 791
    .line 792
    sget-object v3, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 793
    .line 794
    invoke-virtual {v3, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 795
    .line 796
    .line 797
    move-result v3

    .line 798
    if-eqz v3, :cond_26

    .line 799
    .line 800
    invoke-static {v10}, Lׅ/qz0;->Р(Z)Z

    .line 801
    .line 802
    .line 803
    :cond_26
    const/16 v3, 0x341

    .line 804
    .line 805
    if-ge v1, v3, :cond_27

    .line 806
    .line 807
    const-string v3, "chromecast"

    .line 808
    .line 809
    invoke-static {v14, v3, v5}, Lׅ/z10;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lׅ/x10;

    .line 810
    .line 811
    .line 812
    move-result-object v3

    .line 813
    iget-object v3, v3, Lׅ/x10;->a:Lׅ/ci0;

    .line 814
    .line 815
    iget v5, v3, Lׅ/zf0;->А:I

    .line 816
    .line 817
    if-eq v5, v6, :cond_27

    .line 818
    .line 819
    const/16 v5, 0x14

    .line 820
    .line 821
    invoke-virtual {v3, v5}, Lׅ/zf0;->у(I)V

    .line 822
    .line 823
    .line 824
    :cond_27
    const/16 v3, 0x347

    .line 825
    .line 826
    if-ge v1, v3, :cond_28

    .line 827
    .line 828
    sget-boolean v3, Lׅ/p31;->Н:Z

    .line 829
    .line 830
    if-eqz v3, :cond_28

    .line 831
    .line 832
    sget-object v3, Lׅ/p20;->A0:Lׅ/mt1;

    .line 833
    .line 834
    invoke-virtual {v3, v10}, Lׅ/hh;->у(Z)V

    .line 835
    .line 836
    .line 837
    :cond_28
    const/16 v3, 0x349

    .line 838
    .line 839
    const-string v5, "com.maxmpz.audioplayer/output.at"

    .line 840
    .line 841
    if-ge v1, v3, :cond_29

    .line 842
    .line 843
    sget-object v3, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 844
    .line 845
    const-string v13, "FiiO M11"

    .line 846
    .line 847
    invoke-virtual {v3, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 848
    .line 849
    .line 850
    move-result v3

    .line 851
    if-eqz v3, :cond_29

    .line 852
    .line 853
    invoke-static {v5, v10}, Lׅ/qz0;->P(Ljava/lang/String;Z)Z

    .line 854
    .line 855
    .line 856
    const-string v3, "com.maxmpz.audioplayer/output.osl"

    .line 857
    .line 858
    invoke-static {v3, v10}, Lׅ/qz0;->P(Ljava/lang/String;Z)Z

    .line 859
    .line 860
    .line 861
    :cond_29
    const/16 v3, 0x34a

    .line 862
    .line 863
    if-ge v1, v3, :cond_2a

    .line 864
    .line 865
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 866
    .line 867
    if-lt v3, v9, :cond_2a

    .line 868
    .line 869
    const-string v3, "ibasso"

    .line 870
    .line 871
    sget-object v13, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 872
    .line 873
    invoke-virtual {v3, v13}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 874
    .line 875
    .line 876
    move-result v3

    .line 877
    if-eqz v3, :cond_2a

    .line 878
    .line 879
    sget-object v3, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 880
    .line 881
    const-string v13, "rk"

    .line 882
    .line 883
    invoke-virtual {v3, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 884
    .line 885
    .line 886
    move-result v3

    .line 887
    if-eqz v3, :cond_2a

    .line 888
    .line 889
    invoke-static {v10}, Lׅ/qz0;->Р(Z)Z

    .line 890
    .line 891
    .line 892
    :cond_2a
    const/16 v3, 0x34b

    .line 893
    .line 894
    if-ge v1, v3, :cond_2c

    .line 895
    .line 896
    sget-boolean v3, Lׅ/p31;->А:Z

    .line 897
    .line 898
    if-nez v3, :cond_2b

    .line 899
    .line 900
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 901
    .line 902
    const/16 v13, 0x18

    .line 903
    .line 904
    if-lt v3, v13, :cond_2c

    .line 905
    .line 906
    if-gt v3, v7, :cond_2c

    .line 907
    .line 908
    const-string v3, "bq"

    .line 909
    .line 910
    sget-object v7, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 911
    .line 912
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 913
    .line 914
    .line 915
    move-result v3

    .line 916
    if-eqz v3, :cond_2c

    .line 917
    .line 918
    :cond_2b
    sget-object v3, Lׅ/p20;->K1:Lׅ/mt1;

    .line 919
    .line 920
    invoke-virtual {v3, v6}, Lׅ/hh;->у(Z)V

    .line 921
    .line 922
    .line 923
    :cond_2c
    const/16 v3, 0x1d

    .line 924
    .line 925
    if-lez v1, :cond_2d

    .line 926
    .line 927
    const/16 v7, 0x34e

    .line 928
    .line 929
    if-ge v1, v7, :cond_2d

    .line 930
    .line 931
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 932
    .line 933
    if-ne v7, v3, :cond_2d

    .line 934
    .line 935
    sget-boolean v7, Lׅ/p31;->p:Z

    .line 936
    .line 937
    if-eqz v7, :cond_2d

    .line 938
    .line 939
    invoke-static {v10}, Lׅ/qz0;->Р(Z)Z

    .line 940
    .line 941
    .line 942
    :cond_2d
    const/16 v7, 0x34f

    .line 943
    .line 944
    if-lez v1, :cond_2e

    .line 945
    .line 946
    if-ge v1, v7, :cond_2e

    .line 947
    .line 948
    sget-object v13, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    .line 949
    .line 950
    invoke-virtual {v13, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 951
    .line 952
    .line 953
    move-result v12

    .line 954
    if-eqz v12, :cond_2e

    .line 955
    .line 956
    invoke-static {v10}, Lׅ/qz0;->Р(Z)Z

    .line 957
    .line 958
    .line 959
    :cond_2e
    const/16 v12, 0x358

    .line 960
    .line 961
    if-ge v1, v12, :cond_2f

    .line 962
    .line 963
    iget v2, v2, Lׅ/zf0;->А:I

    .line 964
    .line 965
    const/high16 v13, 0x40000

    .line 966
    .line 967
    or-int/2addr v2, v13

    .line 968
    invoke-static {v2}, Lׅ/p20;->e(I)V

    .line 969
    .line 970
    .line 971
    :cond_2f
    if-ge v1, v12, :cond_30

    .line 972
    .line 973
    sget-boolean v2, Lׅ/p31;->у:Z

    .line 974
    .line 975
    if-eqz v2, :cond_30

    .line 976
    .line 977
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 978
    .line 979
    if-lt v2, v9, :cond_30

    .line 980
    .line 981
    sget-object v2, Lׅ/p20;->K1:Lׅ/mt1;

    .line 982
    .line 983
    invoke-virtual {v2, v6}, Lׅ/hh;->у(Z)V

    .line 984
    .line 985
    .line 986
    :cond_30
    if-le v1, v7, :cond_31

    .line 987
    .line 988
    const/16 v2, 0x365

    .line 989
    .line 990
    if-ge v1, v2, :cond_31

    .line 991
    .line 992
    invoke-static {v5, v10}, Lׅ/qz0;->P(Ljava/lang/String;Z)Z

    .line 993
    .line 994
    .line 995
    :cond_31
    const/16 v2, 0x363

    .line 996
    .line 997
    if-ge v1, v2, :cond_34

    .line 998
    .line 999
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1000
    .line 1001
    if-ne v2, v8, :cond_33

    .line 1002
    .line 1003
    sget-boolean v2, Lׅ/p31;->В:Z

    .line 1004
    .line 1005
    if-nez v2, :cond_32

    .line 1006
    .line 1007
    const-string v2, "motorola"

    .line 1008
    .line 1009
    sget-object v5, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 1010
    .line 1011
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1012
    .line 1013
    .line 1014
    move-result v2

    .line 1015
    if-eqz v2, :cond_33

    .line 1016
    .line 1017
    :cond_32
    const/4 v2, 0x1

    .line 1018
    goto :goto_2

    .line 1019
    :cond_33
    const/4 v2, 0x0

    .line 1020
    :goto_2
    sget-object v5, Lׅ/p20;->z:Lׅ/mt1;

    .line 1021
    .line 1022
    invoke-virtual {v5, v2}, Lׅ/hh;->у(Z)V

    .line 1023
    .line 1024
    .line 1025
    :cond_34
    const/16 v2, 0x369

    .line 1026
    .line 1027
    if-ge v1, v2, :cond_35

    .line 1028
    .line 1029
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1030
    .line 1031
    if-lt v2, v9, :cond_35

    .line 1032
    .line 1033
    sget-object v2, Lׅ/p20;->c1:Lׅ/mt1;

    .line 1034
    .line 1035
    invoke-virtual {v2, v10}, Lׅ/hh;->у(Z)V

    .line 1036
    .line 1037
    .line 1038
    :cond_35
    const/16 v2, 0x36e

    .line 1039
    .line 1040
    const/16 v5, 0xa

    .line 1041
    .line 1042
    const/16 v7, 0x23

    .line 1043
    .line 1044
    if-ge v1, v2, :cond_38

    .line 1045
    .line 1046
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1047
    .line 1048
    if-ge v2, v7, :cond_38

    .line 1049
    .line 1050
    if-lt v2, v8, :cond_36

    .line 1051
    .line 1052
    sget-boolean v12, Lׅ/p31;->В:Z

    .line 1053
    .line 1054
    if-eqz v12, :cond_36

    .line 1055
    .line 1056
    sget-boolean v12, Lׅ/p31;->p:Z

    .line 1057
    .line 1058
    if-nez v12, :cond_37

    .line 1059
    .line 1060
    :cond_36
    if-lt v2, v8, :cond_38

    .line 1061
    .line 1062
    sget v2, Lׅ/p31;->P:I

    .line 1063
    .line 1064
    if-ne v2, v5, :cond_38

    .line 1065
    .line 1066
    :cond_37
    invoke-static {v15, v10}, Lׅ/qz0;->P(Ljava/lang/String;Z)Z

    .line 1067
    .line 1068
    .line 1069
    :cond_38
    if-gez v1, :cond_3a

    .line 1070
    .line 1071
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1072
    .line 1073
    if-lt v2, v3, :cond_39

    .line 1074
    .line 1075
    const/4 v2, 0x2

    .line 1076
    goto :goto_3

    .line 1077
    :cond_39
    const/4 v2, 0x0

    .line 1078
    :goto_3
    sget-object v8, Lׅ/p20;->M0:Lׅ/pt1;

    .line 1079
    .line 1080
    invoke-virtual {v8, v2}, Lׅ/zf0;->у(I)V

    .line 1081
    .line 1082
    .line 1083
    :cond_3a
    const/16 v2, 0x39a

    .line 1084
    .line 1085
    if-ge v1, v2, :cond_3d

    .line 1086
    .line 1087
    sget-object v2, Lׅ/p20;->f:Lׅ/pt1;

    .line 1088
    .line 1089
    iget v8, v2, Lׅ/zf0;->А:I

    .line 1090
    .line 1091
    const/16 v12, 0x32

    .line 1092
    .line 1093
    if-eq v8, v12, :cond_3c

    .line 1094
    .line 1095
    if-eq v8, v11, :cond_3b

    .line 1096
    .line 1097
    goto :goto_4

    .line 1098
    :cond_3b
    const/16 v8, 0x65

    .line 1099
    .line 1100
    invoke-virtual {v2, v8}, Lׅ/zf0;->у(I)V

    .line 1101
    .line 1102
    .line 1103
    goto :goto_4

    .line 1104
    :cond_3c
    const/16 v8, 0x33

    .line 1105
    .line 1106
    invoke-virtual {v2, v8}, Lׅ/zf0;->у(I)V

    .line 1107
    .line 1108
    .line 1109
    :cond_3d
    :goto_4
    const/16 v2, 0x320

    .line 1110
    .line 1111
    if-le v1, v2, :cond_41

    .line 1112
    .line 1113
    const/16 v2, 0x390

    .line 1114
    .line 1115
    if-ge v1, v2, :cond_41

    .line 1116
    .line 1117
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1118
    .line 1119
    .line 1120
    move-result-object v2

    .line 1121
    instance-of v8, v2, Landroid/content/ContextWrapper;

    .line 1122
    .line 1123
    if-eqz v8, :cond_3e

    .line 1124
    .line 1125
    move-object v8, v2

    .line 1126
    check-cast v8, Landroid/content/ContextWrapper;

    .line 1127
    .line 1128
    invoke-virtual {v8}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v8

    .line 1132
    goto :goto_5

    .line 1133
    :cond_3e
    move-object v8, v2

    .line 1134
    :goto_5
    sget-object v11, Lׅ/a42;->X:Ljava/lang/String;

    .line 1135
    .line 1136
    if-nez v11, :cond_3f

    .line 1137
    .line 1138
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v2

    .line 1142
    const-string v11, "_preferences"

    .line 1143
    .line 1144
    invoke-static {v2, v11}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v2

    .line 1148
    sput-object v2, Lׅ/a42;->X:Ljava/lang/String;

    .line 1149
    .line 1150
    :cond_3f
    sget-object v2, Lׅ/a42;->X:Ljava/lang/String;

    .line 1151
    .line 1152
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 1153
    .line 1154
    .line 1155
    invoke-virtual {v8, v2, v10}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v2

    .line 1159
    invoke-static {v10}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

    .line 1160
    .line 1161
    .line 1162
    move-result-object v8

    .line 1163
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1164
    .line 1165
    .line 1166
    move-result v11

    .line 1167
    const/4 v12, 0x0

    .line 1168
    :goto_6
    if-ge v12, v11, :cond_41

    .line 1169
    .line 1170
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v13

    .line 1174
    add-int/lit8 v12, v12, 0x1

    .line 1175
    .line 1176
    check-cast v13, Ljava/lang/String;

    .line 1177
    .line 1178
    sget-object v14, Lׅ/z10;->Н:Lׅ/z10;

    .line 1179
    .line 1180
    new-instance v14, Ljava/lang/StringBuilder;

    .line 1181
    .line 1182
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 1183
    .line 1184
    .line 1185
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1186
    .line 1187
    .line 1188
    const-string v5, "buf_preset"

    .line 1189
    .line 1190
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1191
    .line 1192
    .line 1193
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1194
    .line 1195
    .line 1196
    move-result-object v14

    .line 1197
    invoke-interface {v2, v14}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 1198
    .line 1199
    .line 1200
    move-result v14

    .line 1201
    if-eqz v14, :cond_40

    .line 1202
    .line 1203
    invoke-static {v13}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v14

    .line 1207
    iget v3, v14, Lׅ/m30;->А:I

    .line 1208
    .line 1209
    if-nez v3, :cond_40

    .line 1210
    .line 1211
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1212
    .line 1213
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1214
    .line 1215
    .line 1216
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1217
    .line 1218
    .line 1219
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1220
    .line 1221
    .line 1222
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v3

    .line 1226
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1227
    .line 1228
    .line 1229
    move-result v3

    .line 1230
    iget-object v5, v14, Lׅ/x10;->H:Lׅ/ci0;

    .line 1231
    .line 1232
    invoke-virtual {v5, v3}, Lׅ/zf0;->у(I)V

    .line 1233
    .line 1234
    .line 1235
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1236
    .line 1237
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1238
    .line 1239
    .line 1240
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1241
    .line 1242
    .line 1243
    const-string v5, "buf_ms"

    .line 1244
    .line 1245
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1246
    .line 1247
    .line 1248
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v3

    .line 1252
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1253
    .line 1254
    .line 1255
    move-result v3

    .line 1256
    iget-object v5, v14, Lׅ/x10;->Р:Lׅ/ci0;

    .line 1257
    .line 1258
    invoke-virtual {v5, v3}, Lׅ/zf0;->у(I)V

    .line 1259
    .line 1260
    .line 1261
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1262
    .line 1263
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1264
    .line 1265
    .line 1266
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1267
    .line 1268
    .line 1269
    const-string v5, "dsp_bufs"

    .line 1270
    .line 1271
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1272
    .line 1273
    .line 1274
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v3

    .line 1278
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1279
    .line 1280
    .line 1281
    move-result v3

    .line 1282
    iget-object v5, v14, Lׅ/x10;->P:Lׅ/ci0;

    .line 1283
    .line 1284
    invoke-virtual {v5, v3}, Lׅ/zf0;->у(I)V

    .line 1285
    .line 1286
    .line 1287
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1288
    .line 1289
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1290
    .line 1291
    .line 1292
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1293
    .line 1294
    .line 1295
    const-string v5, "post_fade_blocks"

    .line 1296
    .line 1297
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1298
    .line 1299
    .line 1300
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v3

    .line 1304
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1305
    .line 1306
    .line 1307
    move-result v3

    .line 1308
    iget-object v5, v14, Lׅ/x10;->р:Lׅ/ci0;

    .line 1309
    .line 1310
    invoke-virtual {v5, v3}, Lׅ/zf0;->у(I)V

    .line 1311
    .line 1312
    .line 1313
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1314
    .line 1315
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1316
    .line 1317
    .line 1318
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1319
    .line 1320
    .line 1321
    const-string v5, "vis_latency_ms"

    .line 1322
    .line 1323
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1324
    .line 1325
    .line 1326
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v3

    .line 1330
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1331
    .line 1332
    .line 1333
    move-result v3

    .line 1334
    iget-object v5, v14, Lׅ/x10;->p:Lׅ/ci0;

    .line 1335
    .line 1336
    invoke-virtual {v5, v3}, Lׅ/zf0;->у(I)V

    .line 1337
    .line 1338
    .line 1339
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1340
    .line 1341
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1342
    .line 1343
    .line 1344
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1345
    .line 1346
    .line 1347
    const-string v5, "no_dvc"

    .line 1348
    .line 1349
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1350
    .line 1351
    .line 1352
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v3

    .line 1356
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1357
    .line 1358
    .line 1359
    move-result v3

    .line 1360
    iget-object v5, v14, Lׅ/x10;->О:Lׅ/zh0;

    .line 1361
    .line 1362
    invoke-virtual {v5, v3}, Lׅ/hh;->у(Z)V

    .line 1363
    .line 1364
    .line 1365
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1366
    .line 1367
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1368
    .line 1369
    .line 1370
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1371
    .line 1372
    .line 1373
    const-string v5, "no_headroom"

    .line 1374
    .line 1375
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1376
    .line 1377
    .line 1378
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v3

    .line 1382
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1383
    .line 1384
    .line 1385
    move-result v3

    .line 1386
    invoke-virtual {v14, v3}, Lׅ/x10;->e(Z)V

    .line 1387
    .line 1388
    .line 1389
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1390
    .line 1391
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1392
    .line 1393
    .line 1394
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1395
    .line 1396
    .line 1397
    const-string v5, "no_equ"

    .line 1398
    .line 1399
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1400
    .line 1401
    .line 1402
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1403
    .line 1404
    .line 1405
    move-result-object v3

    .line 1406
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1407
    .line 1408
    .line 1409
    move-result v3

    .line 1410
    iget-object v5, v14, Lׅ/x10;->о:Lׅ/zh0;

    .line 1411
    .line 1412
    invoke-virtual {v5, v3}, Lׅ/hh;->у(Z)V

    .line 1413
    .line 1414
    .line 1415
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1416
    .line 1417
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1418
    .line 1419
    .line 1420
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1421
    .line 1422
    .line 1423
    const-string v5, "no_duck"

    .line 1424
    .line 1425
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1426
    .line 1427
    .line 1428
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1429
    .line 1430
    .line 1431
    move-result-object v3

    .line 1432
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1433
    .line 1434
    .line 1435
    move-result v3

    .line 1436
    iget-object v5, v14, Lׅ/x10;->o:Lׅ/zh0;

    .line 1437
    .line 1438
    invoke-virtual {v5, v3}, Lׅ/hh;->у(Z)V

    .line 1439
    .line 1440
    .line 1441
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1442
    .line 1443
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1444
    .line 1445
    .line 1446
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1447
    .line 1448
    .line 1449
    const-string v5, "float"

    .line 1450
    .line 1451
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1452
    .line 1453
    .line 1454
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1455
    .line 1456
    .line 1457
    move-result-object v3

    .line 1458
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1459
    .line 1460
    .line 1461
    move-result v3

    .line 1462
    iget-object v5, v14, Lׅ/x10;->C:Lׅ/zh0;

    .line 1463
    .line 1464
    invoke-virtual {v5, v3}, Lׅ/hh;->у(Z)V

    .line 1465
    .line 1466
    .line 1467
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1468
    .line 1469
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1470
    .line 1471
    .line 1472
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1473
    .line 1474
    .line 1475
    const-string v5, "no_af"

    .line 1476
    .line 1477
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1478
    .line 1479
    .line 1480
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v3

    .line 1484
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 1485
    .line 1486
    .line 1487
    move-result v3

    .line 1488
    iget-object v5, v14, Lׅ/x10;->c:Lׅ/zh0;

    .line 1489
    .line 1490
    invoke-virtual {v5, v3}, Lׅ/hh;->у(Z)V

    .line 1491
    .line 1492
    .line 1493
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1494
    .line 1495
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1496
    .line 1497
    .line 1498
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1499
    .line 1500
    .line 1501
    const-string v5, "sample_rate"

    .line 1502
    .line 1503
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1504
    .line 1505
    .line 1506
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1507
    .line 1508
    .line 1509
    move-result-object v3

    .line 1510
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1511
    .line 1512
    .line 1513
    move-result v3

    .line 1514
    invoke-virtual {v14, v3}, Lׅ/x10;->f(I)V

    .line 1515
    .line 1516
    .line 1517
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1518
    .line 1519
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1520
    .line 1521
    .line 1522
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1523
    .line 1524
    .line 1525
    const-string v5, "sample_fmt"

    .line 1526
    .line 1527
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1528
    .line 1529
    .line 1530
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1531
    .line 1532
    .line 1533
    move-result-object v3

    .line 1534
    invoke-interface {v2, v3, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 1535
    .line 1536
    .line 1537
    move-result v3

    .line 1538
    iget-object v5, v14, Lׅ/x10;->a:Lׅ/ci0;

    .line 1539
    .line 1540
    invoke-virtual {v5, v3}, Lׅ/zf0;->у(I)V

    .line 1541
    .line 1542
    .line 1543
    iput v6, v14, Lׅ/m30;->А:I

    .line 1544
    .line 1545
    :cond_40
    const/16 v3, 0x1d

    .line 1546
    .line 1547
    const/16 v5, 0xa

    .line 1548
    .line 1549
    goto/16 :goto_6

    .line 1550
    .line 1551
    :cond_41
    sget-object v2, Lׅ/p20;->H1:Lׅ/fn0;

    .line 1552
    .line 1553
    iget-wide v11, v2, Lׅ/gn0;->B:J

    .line 1554
    .line 1555
    const-wide/16 v13, 0x0

    .line 1556
    .line 1557
    cmp-long v3, v11, v13

    .line 1558
    .line 1559
    if-nez v3, :cond_42

    .line 1560
    .line 1561
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1562
    .line 1563
    .line 1564
    move-result-wide v11

    .line 1565
    invoke-virtual {v2, v11, v12}, Lׅ/gn0;->у(J)V

    .line 1566
    .line 1567
    .line 1568
    :cond_42
    if-lez v1, :cond_43

    .line 1569
    .line 1570
    sget-object v2, Lׅ/a20;->g1:Lׅ/mt1;

    .line 1571
    .line 1572
    invoke-virtual {v2, v10}, Lׅ/hh;->у(Z)V

    .line 1573
    .line 1574
    .line 1575
    :cond_43
    const/16 v2, 0x3a0

    .line 1576
    .line 1577
    if-ge v1, v2, :cond_44

    .line 1578
    .line 1579
    sget-object v2, Lׅ/p20;->c0:Lׅ/mt1;

    .line 1580
    .line 1581
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 1582
    .line 1583
    if-eqz v2, :cond_44

    .line 1584
    .line 1585
    sget-object v2, Lׅ/p20;->a2:Lׅ/pt1;

    .line 1586
    .line 1587
    invoke-virtual {v2, v4}, Lׅ/zf0;->у(I)V

    .line 1588
    .line 1589
    .line 1590
    :cond_44
    const/16 v2, 0x20

    .line 1591
    .line 1592
    const/16 v3, 0x1f

    .line 1593
    .line 1594
    if-lez v1, :cond_48

    .line 1595
    .line 1596
    sget-object v5, Lׅ/p20;->X0:Lׅ/st1;

    .line 1597
    .line 1598
    iget-object v8, v5, Lׅ/zx1;->А:Ljava/lang/String;

    .line 1599
    .line 1600
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1601
    .line 1602
    .line 1603
    move-result v11

    .line 1604
    if-eqz v11, :cond_45

    .line 1605
    .line 1606
    goto :goto_7

    .line 1607
    :cond_45
    invoke-virtual {v8, v2, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 1608
    .line 1609
    .line 1610
    move-result-object v8

    .line 1611
    :goto_7
    invoke-virtual {v5, v8}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 1612
    .line 1613
    .line 1614
    sget-object v5, Lׅ/p20;->Y0:Lׅ/st1;

    .line 1615
    .line 1616
    iget-object v8, v5, Lׅ/zx1;->А:Ljava/lang/String;

    .line 1617
    .line 1618
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1619
    .line 1620
    .line 1621
    move-result v11

    .line 1622
    if-eqz v11, :cond_46

    .line 1623
    .line 1624
    goto :goto_8

    .line 1625
    :cond_46
    invoke-virtual {v8, v2, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 1626
    .line 1627
    .line 1628
    move-result-object v8

    .line 1629
    :goto_8
    invoke-virtual {v5, v8}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 1630
    .line 1631
    .line 1632
    sget-object v5, Lׅ/p20;->Z0:Lׅ/st1;

    .line 1633
    .line 1634
    iget-object v8, v5, Lׅ/zx1;->А:Ljava/lang/String;

    .line 1635
    .line 1636
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1637
    .line 1638
    .line 1639
    move-result v11

    .line 1640
    if-eqz v11, :cond_47

    .line 1641
    .line 1642
    goto :goto_9

    .line 1643
    :cond_47
    invoke-virtual {v8, v2, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 1644
    .line 1645
    .line 1646
    move-result-object v8

    .line 1647
    :goto_9
    invoke-virtual {v5, v8}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 1648
    .line 1649
    .line 1650
    :cond_48
    const/16 v5, 0x3a8

    .line 1651
    .line 1652
    if-ge v1, v5, :cond_49

    .line 1653
    .line 1654
    sget-object v5, Lׅ/p20;->q1:Lׅ/mt1;

    .line 1655
    .line 1656
    invoke-virtual {v5, v10}, Lׅ/hh;->у(Z)V

    .line 1657
    .line 1658
    .line 1659
    :cond_49
    const/16 v5, 0x3ad

    .line 1660
    .line 1661
    if-ge v1, v5, :cond_4a

    .line 1662
    .line 1663
    sget-boolean v5, Lׅ/r9;->х:Z

    .line 1664
    .line 1665
    if-eqz v5, :cond_4a

    .line 1666
    .line 1667
    sget-object v5, Lׅ/p20;->f:Lׅ/pt1;

    .line 1668
    .line 1669
    iget v5, v5, Lׅ/zf0;->А:I

    .line 1670
    .line 1671
    if-lez v5, :cond_4a

    .line 1672
    .line 1673
    sget-object v5, Lׅ/q20;->о:Lׅ/mt1;

    .line 1674
    .line 1675
    invoke-virtual {v5, v6}, Lׅ/hh;->у(Z)V

    .line 1676
    .line 1677
    .line 1678
    :cond_4a
    const/16 v5, 0x3b4

    .line 1679
    .line 1680
    if-ge v1, v5, :cond_4c

    .line 1681
    .line 1682
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1683
    .line 1684
    if-eq v5, v3, :cond_4b

    .line 1685
    .line 1686
    if-ne v5, v2, :cond_4c

    .line 1687
    .line 1688
    :cond_4b
    sget-object v2, Lׅ/p20;->f:Lׅ/pt1;

    .line 1689
    .line 1690
    invoke-virtual {v2, v10}, Lׅ/zf0;->у(I)V

    .line 1691
    .line 1692
    .line 1693
    :cond_4c
    const/16 v2, 0x3b7

    .line 1694
    .line 1695
    if-ge v1, v2, :cond_4d

    .line 1696
    .line 1697
    const/16 v2, 0x7530

    .line 1698
    .line 1699
    sget-object v5, Lׅ/p20;->a:Lׅ/pt1;

    .line 1700
    .line 1701
    invoke-virtual {v5, v2}, Lׅ/zf0;->у(I)V

    .line 1702
    .line 1703
    .line 1704
    :cond_4d
    const/16 v2, 0x3cf

    .line 1705
    .line 1706
    if-ge v1, v2, :cond_4f

    .line 1707
    .line 1708
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1709
    .line 1710
    if-ge v2, v3, :cond_4e

    .line 1711
    .line 1712
    sget-object v2, Lׅ/p20;->o1:Lׅ/mt1;

    .line 1713
    .line 1714
    iget-boolean v2, v2, Lׅ/hh;->А:Z

    .line 1715
    .line 1716
    if-eqz v2, :cond_4f

    .line 1717
    .line 1718
    :cond_4e
    sget-object v2, Lׅ/p20;->f:Lׅ/pt1;

    .line 1719
    .line 1720
    invoke-virtual {v2, v10}, Lׅ/zf0;->у(I)V

    .line 1721
    .line 1722
    .line 1723
    :cond_4f
    const/16 v2, 0x3bb

    .line 1724
    .line 1725
    if-ge v1, v2, :cond_50

    .line 1726
    .line 1727
    sget-object v2, Lׅ/q20;->H:Lׅ/fi0;

    .line 1728
    .line 1729
    iget-object v2, v2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 1730
    .line 1731
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1732
    .line 1733
    .line 1734
    move-result v2

    .line 1735
    if-nez v2, :cond_50

    .line 1736
    .line 1737
    sget-object v2, Lׅ/q20;->k0:Lׅ/mt1;

    .line 1738
    .line 1739
    invoke-virtual {v2, v10}, Lׅ/hh;->у(Z)V

    .line 1740
    .line 1741
    .line 1742
    :cond_50
    const/16 v2, 0x3bd

    .line 1743
    .line 1744
    if-ge v1, v2, :cond_52

    .line 1745
    .line 1746
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1747
    .line 1748
    if-lt v5, v3, :cond_51

    .line 1749
    .line 1750
    sget-boolean v3, Lׅ/p31;->В:Z

    .line 1751
    .line 1752
    if-nez v3, :cond_51

    .line 1753
    .line 1754
    sget-boolean v3, Lׅ/p31;->K:Z

    .line 1755
    .line 1756
    if-nez v3, :cond_51

    .line 1757
    .line 1758
    sget-boolean v3, Lׅ/p31;->К:Z

    .line 1759
    .line 1760
    if-nez v3, :cond_51

    .line 1761
    .line 1762
    sget-boolean v3, Lׅ/p31;->x:Z

    .line 1763
    .line 1764
    if-nez v3, :cond_51

    .line 1765
    .line 1766
    sget-boolean v3, Lׅ/p31;->А:Z

    .line 1767
    .line 1768
    if-nez v3, :cond_51

    .line 1769
    .line 1770
    const/4 v3, 0x1

    .line 1771
    goto :goto_a

    .line 1772
    :cond_51
    const/4 v3, 0x0

    .line 1773
    :goto_a
    xor-int/2addr v3, v6

    .line 1774
    sget-object v5, Lׅ/q20;->n0:Lׅ/mt1;

    .line 1775
    .line 1776
    invoke-virtual {v5, v3}, Lׅ/hh;->у(Z)V

    .line 1777
    .line 1778
    .line 1779
    :cond_52
    if-ge v1, v2, :cond_53

    .line 1780
    .line 1781
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1782
    .line 1783
    const/16 v3, 0x15

    .line 1784
    .line 1785
    if-ne v2, v3, :cond_53

    .line 1786
    .line 1787
    sget-object v2, Lׅ/q20;->k0:Lׅ/mt1;

    .line 1788
    .line 1789
    invoke-virtual {v2, v10}, Lׅ/hh;->у(Z)V

    .line 1790
    .line 1791
    .line 1792
    :cond_53
    invoke-static {v6}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

    .line 1793
    .line 1794
    .line 1795
    move-result-object v2

    .line 1796
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1797
    .line 1798
    .line 1799
    move-result v3

    .line 1800
    const/4 v5, 0x0

    .line 1801
    :goto_b
    if-ge v5, v3, :cond_54

    .line 1802
    .line 1803
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1804
    .line 1805
    .line 1806
    move-result-object v8

    .line 1807
    add-int/lit8 v5, v5, 0x1

    .line 1808
    .line 1809
    check-cast v8, Ljava/lang/String;

    .line 1810
    .line 1811
    invoke-static {v8}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 1812
    .line 1813
    .line 1814
    move-result-object v8

    .line 1815
    invoke-static {v8}, Lׅ/qz0;->A(Lׅ/x10;)V

    .line 1816
    .line 1817
    .line 1818
    goto :goto_b

    .line 1819
    :cond_54
    sget-object v2, Lׅ/p20;->M1:Lׅ/st1;

    .line 1820
    .line 1821
    iget-object v3, v2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 1822
    .line 1823
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1824
    .line 1825
    .line 1826
    move-result v3

    .line 1827
    if-eqz v3, :cond_55

    .line 1828
    .line 1829
    const-string v3, "_default_"

    .line 1830
    .line 1831
    invoke-virtual {v2, v3}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 1832
    .line 1833
    .line 1834
    :cond_55
    const/16 v2, 0x3c1

    .line 1835
    .line 1836
    if-ge v1, v2, :cond_56

    .line 1837
    .line 1838
    sget-object v2, Lׅ/p20;->U1:Lׅ/gh;

    .line 1839
    .line 1840
    invoke-virtual {v2, v10}, Lׅ/hh;->у(Z)V

    .line 1841
    .line 1842
    .line 1843
    :cond_56
    const/16 v2, 0x3c8

    .line 1844
    .line 1845
    const/16 v3, 0x1e

    .line 1846
    .line 1847
    if-ge v1, v2, :cond_57

    .line 1848
    .line 1849
    sget-boolean v5, Lׅ/p31;->х:Z

    .line 1850
    .line 1851
    if-eqz v5, :cond_57

    .line 1852
    .line 1853
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1854
    .line 1855
    if-lt v5, v9, :cond_57

    .line 1856
    .line 1857
    if-ge v5, v3, :cond_57

    .line 1858
    .line 1859
    sget-object v5, Lׅ/p20;->H0:Lׅ/pt1;

    .line 1860
    .line 1861
    const/4 v8, 0x3

    .line 1862
    invoke-virtual {v5, v8}, Lׅ/zf0;->у(I)V

    .line 1863
    .line 1864
    .line 1865
    :cond_57
    const/16 v5, 0x3c7

    .line 1866
    .line 1867
    const/16 v8, 0x21

    .line 1868
    .line 1869
    if-ge v1, v5, :cond_58

    .line 1870
    .line 1871
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1872
    .line 1873
    if-ge v5, v3, :cond_59

    .line 1874
    .line 1875
    :cond_58
    if-ge v1, v2, :cond_5a

    .line 1876
    .line 1877
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1878
    .line 1879
    if-ne v2, v3, :cond_5a

    .line 1880
    .line 1881
    :cond_59
    sget-object v2, Lׅ/p20;->i1:Lׅ/mt1;

    .line 1882
    .line 1883
    invoke-virtual {v2, v10}, Lׅ/hh;->у(Z)V

    .line 1884
    .line 1885
    .line 1886
    sget-object v2, Lׅ/p20;->M:Lׅ/mt1;

    .line 1887
    .line 1888
    invoke-virtual {v2, v10}, Lׅ/hh;->у(Z)V

    .line 1889
    .line 1890
    .line 1891
    sget-object v2, Lׅ/p20;->H0:Lׅ/pt1;

    .line 1892
    .line 1893
    invoke-virtual {v2, v10}, Lׅ/zf0;->у(I)V

    .line 1894
    .line 1895
    .line 1896
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1897
    .line 1898
    if-lt v2, v8, :cond_5a

    .line 1899
    .line 1900
    sget-object v2, Lׅ/p20;->N:Lׅ/mt1;

    .line 1901
    .line 1902
    invoke-virtual {v2, v6}, Lׅ/hh;->у(Z)V

    .line 1903
    .line 1904
    .line 1905
    :cond_5a
    const/16 v2, 0x3dc

    .line 1906
    .line 1907
    if-ge v1, v2, :cond_5b

    .line 1908
    .line 1909
    invoke-static {}, Lׅ/i2;->Н()Z

    .line 1910
    .line 1911
    .line 1912
    :cond_5b
    const/16 v2, 0x3de

    .line 1913
    .line 1914
    if-ge v1, v2, :cond_5c

    .line 1915
    .line 1916
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1917
    .line 1918
    if-lt v2, v7, :cond_5c

    .line 1919
    .line 1920
    sget-object v2, Lׅ/p20;->u2:Lׅ/mt1;

    .line 1921
    .line 1922
    invoke-virtual {v2, v6}, Lׅ/hh;->у(Z)V

    .line 1923
    .line 1924
    .line 1925
    :cond_5c
    const/16 v2, 0x3e6

    .line 1926
    .line 1927
    if-ge v1, v2, :cond_5d

    .line 1928
    .line 1929
    invoke-static {}, Lׅ/i2;->H()Z

    .line 1930
    .line 1931
    .line 1932
    :cond_5d
    if-lez v1, :cond_5f

    .line 1933
    .line 1934
    const/16 v2, 0x3e8

    .line 1935
    .line 1936
    if-ge v1, v2, :cond_5f

    .line 1937
    .line 1938
    invoke-static {v10}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

    .line 1939
    .line 1940
    .line 1941
    move-result-object v2

    .line 1942
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1943
    .line 1944
    .line 1945
    move-result v3

    .line 1946
    const/4 v5, 0x0

    .line 1947
    :cond_5e
    :goto_c
    if-ge v5, v3, :cond_5f

    .line 1948
    .line 1949
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1950
    .line 1951
    .line 1952
    move-result-object v7

    .line 1953
    add-int/lit8 v5, v5, 0x1

    .line 1954
    .line 1955
    check-cast v7, Ljava/lang/String;

    .line 1956
    .line 1957
    invoke-static {v7, v6}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 1958
    .line 1959
    .line 1960
    move-result v9

    .line 1961
    const/4 v11, 0x4

    .line 1962
    if-ne v9, v11, :cond_5e

    .line 1963
    .line 1964
    invoke-static {v7}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 1965
    .line 1966
    .line 1967
    move-result-object v7

    .line 1968
    iget-object v9, v7, Lׅ/x10;->О:Lׅ/zh0;

    .line 1969
    .line 1970
    invoke-virtual {v9, v6}, Lׅ/hh;->у(Z)V

    .line 1971
    .line 1972
    .line 1973
    invoke-virtual {v7, v6}, Lׅ/x10;->e(Z)V

    .line 1974
    .line 1975
    .line 1976
    goto :goto_c

    .line 1977
    :cond_5f
    const/16 v2, 0x3eb

    .line 1978
    .line 1979
    if-ge v1, v2, :cond_61

    .line 1980
    .line 1981
    sget-object v2, Lׅ/q20;->F0:Lׅ/bi0;

    .line 1982
    .line 1983
    sget-object v3, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 1984
    .line 1985
    aget-object v5, v3, v6

    .line 1986
    .line 1987
    iget-object v5, v2, Lׅ/bi0;->А:[I

    .line 1988
    .line 1989
    if-eqz v5, :cond_60

    .line 1990
    .line 1991
    array-length v5, v5

    .line 1992
    const/4 v7, 0x5

    .line 1993
    if-eq v5, v7, :cond_61

    .line 1994
    .line 1995
    :cond_60
    const-string v5, "DefaultPrefs"

    .line 1996
    .line 1997
    const-string v7, "BAD aa_button_port"

    .line 1998
    .line 1999
    invoke-static {v5, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 2000
    .line 2001
    .line 2002
    sget-object v5, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 2003
    .line 2004
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2005
    .line 2006
    .line 2007
    invoke-static {}, Lׅ/q20;->f()[I

    .line 2008
    .line 2009
    .line 2010
    move-result-object v5

    .line 2011
    aget-object v3, v3, v6

    .line 2012
    .line 2013
    invoke-virtual {v2, v5}, Lׅ/bi0;->К([I)V

    .line 2014
    .line 2015
    .line 2016
    :cond_61
    sget-object v2, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    .line 2017
    .line 2018
    const/16 v3, 0x400

    .line 2019
    .line 2020
    if-ge v1, v3, :cond_67

    .line 2021
    .line 2022
    sget-object v3, Lׅ/q20;->r0:Lׅ/xx1;

    .line 2023
    .line 2024
    sget-object v5, Lׅ/q20;->Н:[Lkotlin/reflect/KProperty;

    .line 2025
    .line 2026
    aget-object v5, v5, v10

    .line 2027
    .line 2028
    iget-object v3, v3, Lׅ/xx1;->B:[Ljava/lang/String;

    .line 2029
    .line 2030
    if-eqz v3, :cond_65

    .line 2031
    .line 2032
    array-length v5, v3

    .line 2033
    if-nez v5, :cond_62

    .line 2034
    .line 2035
    goto :goto_e

    .line 2036
    :cond_62
    new-instance v5, Lׅ/bx;

    .line 2037
    .line 2038
    array-length v7, v3

    .line 2039
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2040
    .line 2041
    .line 2042
    move-result-object v9

    .line 2043
    invoke-virtual {v9}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 2044
    .line 2045
    .line 2046
    move-result-object v9

    .line 2047
    invoke-direct {v5, v6, v7, v9}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 2048
    .line 2049
    .line 2050
    iput v7, v5, Lׅ/bx;->A:I

    .line 2051
    .line 2052
    iget-object v9, v5, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 2053
    .line 2054
    invoke-static {v3, v10, v9, v10, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2055
    .line 2056
    .line 2057
    array-length v7, v3

    .line 2058
    div-int/2addr v7, v4

    .line 2059
    sub-int/2addr v7, v6

    .line 2060
    const/4 v4, 0x0

    .line 2061
    :goto_d
    if-ltz v7, :cond_64

    .line 2062
    .line 2063
    mul-int/lit8 v9, v7, 0x2

    .line 2064
    .line 2065
    aget-object v11, v3, v9

    .line 2066
    .line 2067
    if-eqz v11, :cond_63

    .line 2068
    .line 2069
    const-string v12, "settings/audio_output"

    .line 2070
    .line 2071
    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 2072
    .line 2073
    .line 2074
    move-result v12

    .line 2075
    if-eqz v12, :cond_63

    .line 2076
    .line 2077
    const-string v12, "settings/audio_outputs2"

    .line 2078
    .line 2079
    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 2080
    .line 2081
    .line 2082
    move-result v12

    .line 2083
    if-nez v12, :cond_63

    .line 2084
    .line 2085
    const-string v12, "settings/audio_output_device_opts"

    .line 2086
    .line 2087
    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 2088
    .line 2089
    .line 2090
    move-result v11

    .line 2091
    if-nez v11, :cond_63

    .line 2092
    .line 2093
    add-int/lit8 v4, v9, 0x1

    .line 2094
    .line 2095
    invoke-virtual {v5, v9, v4}, Lׅ/bx;->Х(II)V

    .line 2096
    .line 2097
    .line 2098
    const/4 v4, 0x1

    .line 2099
    :cond_63
    add-int/lit8 v7, v7, -0x1

    .line 2100
    .line 2101
    goto :goto_d

    .line 2102
    :cond_64
    if-eqz v4, :cond_65

    .line 2103
    .line 2104
    iget-object v3, v5, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 2105
    .line 2106
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2107
    .line 2108
    .line 2109
    move-result-object v3

    .line 2110
    invoke-virtual {v3}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 2111
    .line 2112
    .line 2113
    move-result-object v3

    .line 2114
    iget v4, v5, Lׅ/bx;->A:I

    .line 2115
    .line 2116
    invoke-static {v3, v4}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 2117
    .line 2118
    .line 2119
    move-result-object v3

    .line 2120
    check-cast v3, [Ljava/lang/Object;

    .line 2121
    .line 2122
    iget-object v4, v5, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 2123
    .line 2124
    iget v5, v5, Lׅ/bx;->A:I

    .line 2125
    .line 2126
    invoke-static {v4, v10, v3, v10, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 2127
    .line 2128
    .line 2129
    check-cast v3, [Ljava/lang/String;

    .line 2130
    .line 2131
    invoke-static {v3}, Lׅ/q20;->g([Ljava/lang/String;)V

    .line 2132
    .line 2133
    .line 2134
    :cond_65
    :goto_e
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 2135
    .line 2136
    .line 2137
    move-result v3

    .line 2138
    if-eqz v3, :cond_67

    .line 2139
    .line 2140
    invoke-static {v10}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

    .line 2141
    .line 2142
    .line 2143
    move-result-object v3

    .line 2144
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 2145
    .line 2146
    .line 2147
    move-result v4

    .line 2148
    const/4 v5, 0x0

    .line 2149
    :goto_f
    if-ge v5, v4, :cond_67

    .line 2150
    .line 2151
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2152
    .line 2153
    .line 2154
    move-result-object v7

    .line 2155
    add-int/lit8 v5, v5, 0x1

    .line 2156
    .line 2157
    check-cast v7, Ljava/lang/String;

    .line 2158
    .line 2159
    invoke-static {v7, v6}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 2160
    .line 2161
    .line 2162
    move-result v9

    .line 2163
    if-eqz v9, :cond_66

    .line 2164
    .line 2165
    const/4 v11, 0x3

    .line 2166
    if-eq v9, v11, :cond_66

    .line 2167
    .line 2168
    goto :goto_f

    .line 2169
    :cond_66
    invoke-static {v7}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 2170
    .line 2171
    .line 2172
    move-result-object v7

    .line 2173
    iget-object v9, v7, Lׅ/x10;->О:Lׅ/zh0;

    .line 2174
    .line 2175
    invoke-virtual {v9, v6}, Lׅ/hh;->у(Z)V

    .line 2176
    .line 2177
    .line 2178
    iget-object v7, v7, Lׅ/x10;->C:Lׅ/zh0;

    .line 2179
    .line 2180
    invoke-virtual {v7, v10}, Lׅ/hh;->у(Z)V

    .line 2181
    .line 2182
    .line 2183
    goto :goto_f

    .line 2184
    :cond_67
    const/16 v3, 0x403

    .line 2185
    .line 2186
    if-ge v1, v3, :cond_6a

    .line 2187
    .line 2188
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 2189
    .line 2190
    .line 2191
    move-result v3

    .line 2192
    if-eqz v3, :cond_6a

    .line 2193
    .line 2194
    sget-object v3, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 2195
    .line 2196
    const-string v4, "HiBy"

    .line 2197
    .line 2198
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 2199
    .line 2200
    .line 2201
    move-result v3

    .line 2202
    if-eqz v3, :cond_69

    .line 2203
    .line 2204
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2205
    .line 2206
    if-lt v3, v8, :cond_69

    .line 2207
    .line 2208
    invoke-static {v10}, Lׅ/qz0;->Х(Z)Ljava/util/ArrayList;

    .line 2209
    .line 2210
    .line 2211
    move-result-object v3

    .line 2212
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 2213
    .line 2214
    .line 2215
    move-result v4

    .line 2216
    const/4 v5, 0x0

    .line 2217
    :cond_68
    :goto_10
    if-ge v5, v4, :cond_69

    .line 2218
    .line 2219
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2220
    .line 2221
    .line 2222
    move-result-object v7

    .line 2223
    add-int/lit8 v5, v5, 0x1

    .line 2224
    .line 2225
    check-cast v7, Ljava/lang/String;

    .line 2226
    .line 2227
    invoke-static {v7, v6}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 2228
    .line 2229
    .line 2230
    move-result v8

    .line 2231
    if-nez v8, :cond_68

    .line 2232
    .line 2233
    invoke-static {v7}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 2234
    .line 2235
    .line 2236
    move-result-object v7

    .line 2237
    iget-object v7, v7, Lׅ/x10;->e:Lׅ/ci0;

    .line 2238
    .line 2239
    invoke-virtual {v7, v10}, Lׅ/zf0;->у(I)V

    .line 2240
    .line 2241
    .line 2242
    goto :goto_10

    .line 2243
    :cond_69
    sget-object v3, Lׅ/p20;->A0:Lׅ/mt1;

    .line 2244
    .line 2245
    invoke-virtual {v3, v10}, Lׅ/hh;->у(Z)V

    .line 2246
    .line 2247
    .line 2248
    :cond_6a
    const/16 v3, 0x405

    .line 2249
    .line 2250
    if-ge v1, v3, :cond_6c

    .line 2251
    .line 2252
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 2253
    .line 2254
    .line 2255
    move-result v2

    .line 2256
    if-eqz v2, :cond_6c

    .line 2257
    .line 2258
    sget-boolean v2, Lׅ/p31;->Н:Z

    .line 2259
    .line 2260
    if-eqz v2, :cond_6b

    .line 2261
    .line 2262
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2263
    .line 2264
    const/16 v4, 0x1d

    .line 2265
    .line 2266
    if-lt v2, v4, :cond_6d

    .line 2267
    .line 2268
    goto :goto_11

    .line 2269
    :cond_6b
    const/16 v4, 0x1d

    .line 2270
    .line 2271
    :goto_11
    sget-object v2, Lׅ/p20;->C0:Lׅ/pt1;

    .line 2272
    .line 2273
    invoke-virtual {v2, v10}, Lׅ/zf0;->у(I)V

    .line 2274
    .line 2275
    .line 2276
    goto :goto_12

    .line 2277
    :cond_6c
    const/16 v4, 0x1d

    .line 2278
    .line 2279
    :cond_6d
    :goto_12
    if-ge v1, v3, :cond_6f

    .line 2280
    .line 2281
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2282
    .line 2283
    if-lt v2, v4, :cond_6f

    .line 2284
    .line 2285
    sget-boolean v2, Lׅ/p31;->K:Z

    .line 2286
    .line 2287
    if-nez v2, :cond_6e

    .line 2288
    .line 2289
    sget-boolean v2, Lׅ/p31;->К:Z

    .line 2290
    .line 2291
    if-nez v2, :cond_6e

    .line 2292
    .line 2293
    sget-boolean v2, Lׅ/p31;->y:Z

    .line 2294
    .line 2295
    if-nez v2, :cond_6e

    .line 2296
    .line 2297
    const-string v2, "Nothing"

    .line 2298
    .line 2299
    sget-object v3, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 2300
    .line 2301
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 2302
    .line 2303
    .line 2304
    move-result v2

    .line 2305
    if-eqz v2, :cond_6f

    .line 2306
    .line 2307
    :cond_6e
    sget-object v2, Lׅ/q20;->o0:Lׅ/mt1;

    .line 2308
    .line 2309
    invoke-virtual {v2, v6}, Lׅ/hh;->у(Z)V

    .line 2310
    .line 2311
    .line 2312
    :cond_6f
    const/16 v2, 0x401

    .line 2313
    .line 2314
    const-string v3, "OutputPrefs"

    .line 2315
    .line 2316
    if-le v1, v2, :cond_75

    .line 2317
    .line 2318
    const/16 v2, 0x407

    .line 2319
    .line 2320
    if-ge v1, v2, :cond_75

    .line 2321
    .line 2322
    const-string v26, "pcm_dsd_extra_warmup"

    .line 2323
    .line 2324
    const-string v27, "target_alt_sr_quirk"

    .line 2325
    .line 2326
    const-string v18, "pause_usb_release"

    .line 2327
    .line 2328
    const-string v19, "play_silence_in_background"

    .line 2329
    .line 2330
    const-string v20, "prefer_dsd_raw"

    .line 2331
    .line 2332
    const-string v21, "force_usb_full_speed"

    .line 2333
    .line 2334
    const-string v22, "volume_type"

    .line 2335
    .line 2336
    const-string v23, "dsd_remaster_allow_48k"

    .line 2337
    .line 2338
    const-string v24, "warmup"

    .line 2339
    .line 2340
    const-string v25, "sync_hw_volume"

    .line 2341
    .line 2342
    filled-new-array/range {v18 .. v27}, [Ljava/lang/String;

    .line 2343
    .line 2344
    .line 2345
    move-result-object v2

    .line 2346
    invoke-static {}, Lׅ/qz0;->X()Ljava/util/LinkedHashSet;

    .line 2347
    .line 2348
    .line 2349
    move-result-object v4

    .line 2350
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2351
    .line 2352
    .line 2353
    move-result-object v4

    .line 2354
    :cond_70
    :goto_13
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 2355
    .line 2356
    .line 2357
    move-result v5

    .line 2358
    if-eqz v5, :cond_75

    .line 2359
    .line 2360
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2361
    .line 2362
    .line 2363
    move-result-object v5

    .line 2364
    check-cast v5, Ljava/lang/String;

    .line 2365
    .line 2366
    invoke-static {v5}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 2367
    .line 2368
    .line 2369
    move-result-object v7

    .line 2370
    iget-object v8, v7, Lׅ/m30;->A:Lׅ/y10;

    .line 2371
    .line 2372
    iget v9, v8, Lׅ/y10;->B:I

    .line 2373
    .line 2374
    invoke-static {v5, v6}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 2375
    .line 2376
    .line 2377
    move-result-object v11

    .line 2378
    invoke-virtual {v7}, Lׅ/m30;->H()Ljava/util/LinkedHashMap;

    .line 2379
    .line 2380
    .line 2381
    move-result-object v12

    .line 2382
    const/4 v13, 0x0

    .line 2383
    :goto_14
    const/16 v14, 0xa

    .line 2384
    .line 2385
    if-ge v13, v14, :cond_72

    .line 2386
    .line 2387
    aget-object v14, v2, v13

    .line 2388
    .line 2389
    invoke-virtual {v12, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2390
    .line 2391
    .line 2392
    move-result-object v14

    .line 2393
    check-cast v14, Lׅ/ce;

    .line 2394
    .line 2395
    if-eqz v14, :cond_71

    .line 2396
    .line 2397
    invoke-virtual {v14}, Lׅ/ce;->y()V

    .line 2398
    .line 2399
    .line 2400
    :cond_71
    add-int/lit8 v13, v13, 0x1

    .line 2401
    .line 2402
    goto :goto_14

    .line 2403
    :cond_72
    iget-object v12, v7, Lׅ/x10;->D:Lׅ/ci0;

    .line 2404
    .line 2405
    iget v12, v12, Lׅ/zf0;->А:I

    .line 2406
    .line 2407
    if-lez v12, :cond_73

    .line 2408
    .line 2409
    const/4 v12, 0x1

    .line 2410
    goto :goto_15

    .line 2411
    :cond_73
    const/4 v12, 0x0

    .line 2412
    :goto_15
    iget-object v13, v7, Lׅ/x10;->z:Lׅ/zh0;

    .line 2413
    .line 2414
    invoke-virtual {v13, v12}, Lׅ/hh;->у(Z)V

    .line 2415
    .line 2416
    .line 2417
    const-string v12, "com.maxmpz.audioplayer/output.usbx"

    .line 2418
    .line 2419
    invoke-virtual {v12, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2420
    .line 2421
    .line 2422
    move-result v12

    .line 2423
    if-eqz v12, :cond_74

    .line 2424
    .line 2425
    iget-object v12, v7, Lׅ/x10;->s:Lׅ/zh0;

    .line 2426
    .line 2427
    invoke-virtual {v12, v6}, Lׅ/hh;->у(Z)V

    .line 2428
    .line 2429
    .line 2430
    :cond_74
    invoke-static {v5, v6}, Lׅ/qz0;->Н(Ljava/lang/String;Z)I

    .line 2431
    .line 2432
    .line 2433
    move-result v12

    .line 2434
    invoke-static {v7, v11, v12}, Lׅ/qz0;->B(Lׅ/x10;Ljava/lang/String;I)Z

    .line 2435
    .line 2436
    .line 2437
    iget v8, v8, Lׅ/y10;->B:I

    .line 2438
    .line 2439
    if-eq v8, v9, :cond_70

    .line 2440
    .line 2441
    invoke-virtual {v7, v10, v10}, Lׅ/m30;->С(ZZ)Z

    .line 2442
    .line 2443
    .line 2444
    move-result v7

    .line 2445
    if-nez v7, :cond_70

    .line 2446
    .line 2447
    const-string v7, "resetShiftedOutputDeviceOpts FAILED to save prefix="

    .line 2448
    .line 2449
    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 2450
    .line 2451
    .line 2452
    move-result-object v5

    .line 2453
    invoke-static {v3, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 2454
    .line 2455
    .line 2456
    goto :goto_13

    .line 2457
    :cond_75
    const/16 v2, 0x408

    .line 2458
    .line 2459
    if-ge v1, v2, :cond_79

    .line 2460
    .line 2461
    sget-boolean v4, Lׅ/p31;->у:Z

    .line 2462
    .line 2463
    if-eqz v4, :cond_78

    .line 2464
    .line 2465
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2466
    .line 2467
    const/16 v5, 0x1d

    .line 2468
    .line 2469
    if-lt v4, v5, :cond_78

    .line 2470
    .line 2471
    sget-boolean v4, Lׅ/p31;->у:Z

    .line 2472
    .line 2473
    if-eqz v4, :cond_76

    .line 2474
    .line 2475
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2476
    .line 2477
    if-lt v4, v5, :cond_76

    .line 2478
    .line 2479
    const/16 v4, 0xff0

    .line 2480
    .line 2481
    goto :goto_16

    .line 2482
    :cond_76
    const v4, 0x5500ff0

    .line 2483
    .line 2484
    .line 2485
    :goto_16
    invoke-static {}, Lׅ/qz0;->X()Ljava/util/LinkedHashSet;

    .line 2486
    .line 2487
    .line 2488
    move-result-object v5

    .line 2489
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2490
    .line 2491
    .line 2492
    move-result-object v5

    .line 2493
    :cond_77
    :goto_17
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 2494
    .line 2495
    .line 2496
    move-result v7

    .line 2497
    if-eqz v7, :cond_78

    .line 2498
    .line 2499
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2500
    .line 2501
    .line 2502
    move-result-object v7

    .line 2503
    check-cast v7, Ljava/lang/String;

    .line 2504
    .line 2505
    invoke-static {v7, v6}, Lׅ/qz0;->H(Ljava/lang/String;Z)Ljava/lang/String;

    .line 2506
    .line 2507
    .line 2508
    move-result-object v8

    .line 2509
    invoke-static {v8, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2510
    .line 2511
    .line 2512
    move-result v8

    .line 2513
    if-eqz v8, :cond_77

    .line 2514
    .line 2515
    invoke-static {v7}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 2516
    .line 2517
    .line 2518
    move-result-object v8

    .line 2519
    iget-object v9, v8, Lׅ/x10;->e:Lׅ/ci0;

    .line 2520
    .line 2521
    iget v11, v9, Lׅ/zf0;->А:I

    .line 2522
    .line 2523
    if-eq v11, v4, :cond_77

    .line 2524
    .line 2525
    invoke-virtual {v9, v4}, Lׅ/zf0;->у(I)V

    .line 2526
    .line 2527
    .line 2528
    invoke-virtual {v8, v10, v10}, Lׅ/m30;->С(ZZ)Z

    .line 2529
    .line 2530
    .line 2531
    move-result v8

    .line 2532
    if-nez v8, :cond_77

    .line 2533
    .line 2534
    const-string v8, "resetAthdAllowedSrs FAILED to save prefix="

    .line 2535
    .line 2536
    invoke-static {v8, v7, v3}, Lׅ/cz0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2537
    .line 2538
    .line 2539
    goto :goto_17

    .line 2540
    :cond_78
    invoke-static {}, Lׅ/qz0;->В()Z

    .line 2541
    .line 2542
    .line 2543
    :cond_79
    if-lez v1, :cond_7a

    .line 2544
    .line 2545
    if-ge v1, v2, :cond_7a

    .line 2546
    .line 2547
    invoke-static {}, Lׅ/qz0;->А()Z

    .line 2548
    .line 2549
    .line 2550
    :cond_7a
    const/16 v2, 0x40b

    .line 2551
    .line 2552
    if-ge v1, v2, :cond_7c

    .line 2553
    .line 2554
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2555
    .line 2556
    const/16 v3, 0x25

    .line 2557
    .line 2558
    if-lt v2, v3, :cond_7c

    .line 2559
    .line 2560
    sget-boolean v2, Lׅ/p31;->В:Z

    .line 2561
    .line 2562
    if-nez v2, :cond_7b

    .line 2563
    .line 2564
    sget-boolean v2, Lׅ/p31;->Х:Z

    .line 2565
    .line 2566
    if-eqz v2, :cond_7c

    .line 2567
    .line 2568
    :cond_7b
    sget-object v2, Lׅ/p20;->u2:Lׅ/mt1;

    .line 2569
    .line 2570
    invoke-virtual {v2, v6}, Lׅ/hh;->у(Z)V

    .line 2571
    .line 2572
    .line 2573
    :cond_7c
    if-lez v1, :cond_7d

    .line 2574
    .line 2575
    const/16 v2, 0x40d

    .line 2576
    .line 2577
    if-ge v1, v2, :cond_7d

    .line 2578
    .line 2579
    sget-object v2, Lׅ/q20;->a0:Lׅ/yf0;

    .line 2580
    .line 2581
    const/4 v8, 0x3

    .line 2582
    invoke-virtual {v2, v8}, Lׅ/zf0;->у(I)V

    .line 2583
    .line 2584
    .line 2585
    :cond_7d
    sget v2, Lׅ/d91;->ActivityTheme_Black:I

    .line 2586
    .line 2587
    invoke-static {v0, v1, v2, v6}, Lׅ/sv1;->Х(Lcom/maxmpz/audioplayer/Application;IIZ)V

    .line 2588
    .line 2589
    .line 2590
    sget v2, Lׅ/d91;->ActivityTheme_White:I

    .line 2591
    .line 2592
    invoke-static {v0, v1, v2, v6}, Lׅ/sv1;->Х(Lcom/maxmpz/audioplayer/Application;IIZ)V

    .line 2593
    .line 2594
    .line 2595
    sget-object v1, Lׅ/p20;->Н:Lׅ/p20;

    .line 2596
    .line 2597
    invoke-virtual {v1, v10}, Lׅ/m30;->c(Z)V

    .line 2598
    .line 2599
    .line 2600
    sget-object v1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 2601
    .line 2602
    invoke-virtual {v1, v10}, Lׅ/m30;->c(Z)V

    .line 2603
    .line 2604
    .line 2605
    sget-object v1, Lׅ/z10;->Н:Lׅ/z10;

    .line 2606
    .line 2607
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2608
    .line 2609
    .line 2610
    sget-object v1, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 2611
    .line 2612
    new-instance v2, Lׅ/n3;

    .line 2613
    .line 2614
    invoke-direct {v2, v6}, Lׅ/n3;-><init>(I)V

    .line 2615
    .line 2616
    .line 2617
    invoke-virtual {v1, v2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 2618
    .line 2619
    .line 2620
    sget-object v1, Lׅ/a20;->Н:Lׅ/a20;

    .line 2621
    .line 2622
    invoke-virtual {v1, v10}, Lׅ/m30;->c(Z)V

    .line 2623
    .line 2624
    .line 2625
    return-void
.end method

.method public final c(I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/i2;->с(Lcom/maxmpz/audioplayer/Application;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final getBooleanState(I)Z
    .locals 3

    .line 1
    const v0, 0x7f0d004c

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne p1, v0, :cond_1

    .line 7
    .line 8
    sget p1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    return v2

    .line 13
    :cond_0
    return v1

    .line 14
    :cond_1
    const v0, 0x7f0d035f

    .line 15
    .line 16
    .line 17
    if-ne p1, v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 23
    .line 24
    iget p1, p1, Lׅ/bx;->A:I

    .line 25
    .line 26
    if-lez p1, :cond_2

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    :cond_2
    monitor-exit v0

    .line 30
    return v1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw p1

    .line 34
    :cond_3
    invoke-super {p0, p1}, Lcom/maxmpz/app/base/BaseApplication;->getBooleanState(I)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    return p1
.end method

.method public final getIntState(I)I
    .locals 1

    .line 1
    const v0, 0x7f0d004c

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    sget p1, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/app/base/BaseApplication;->getIntState(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final getObjectState(I)Ljava/lang/Object;
    .locals 2

    .line 1
    const v0, 0x7f0d035f

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 10
    .line 11
    iget v1, p1, Lׅ/bx;->A:I

    .line 12
    .line 13
    if-lez v1, :cond_0

    .line 14
    .line 15
    iget-object p1, p1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, [Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, [Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 33
    .line 34
    :goto_0
    monitor-exit v0

    .line 35
    return-object p1

    .line 36
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    throw p1

    .line 38
    :cond_1
    invoke-super {p0, p1}, Lcom/maxmpz/app/base/BaseApplication;->getObjectState(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 2

    .line 1
    const v0, 0x7f0d035f

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 10
    .line 11
    iget v1, p1, Lׅ/bx;->A:I

    .line 12
    .line 13
    if-lez v1, :cond_1

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 18
    .line 19
    add-int/lit8 v1, v1, -0x1

    .line 20
    .line 21
    aget-object p1, p1, v1

    .line 22
    .line 23
    check-cast p1, Ljava/lang/String;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v1, "Array is empty."

    .line 31
    .line 32
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    :goto_0
    monitor-exit v0

    .line 38
    return-object p1

    .line 39
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw p1

    .line 41
    :cond_2
    invoke-super {p0, p1}, Lcom/maxmpz/app/base/BaseApplication;->getStringState(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public final getSystemService(Ljava/lang/String;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :sswitch_0
    const-string v0, "DataCmdExecutor"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x3

    .line 23
    goto :goto_0

    .line 24
    :sswitch_1
    const-string v0, "__AAProvider"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x2

    .line 34
    goto :goto_0

    .line 35
    :sswitch_2
    const-string v0, "__NativePluginManager"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :sswitch_3
    const-string v0, "AppScannerSupport"

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const/4 v1, 0x0

    .line 56
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    invoke-super {p0, p1}, Lcom/maxmpz/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :pswitch_0
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 65
    .line 66
    monitor-enter p1

    .line 67
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/Application;->w:Lׅ/ar;

    .line 68
    .line 69
    if-nez v0, :cond_4

    .line 70
    .line 71
    new-instance v0, Lׅ/ar;

    .line 72
    .line 73
    invoke-direct {v0, p0}, Lׅ/ar;-><init>(Lcom/maxmpz/audioplayer/Application;)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lcom/maxmpz/audioplayer/Application;->w:Lׅ/ar;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_1
    monitor-exit p1

    .line 82
    return-object v0

    .line 83
    :goto_2
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    throw v0

    .line 85
    :pswitch_1
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 86
    .line 87
    monitor-enter p1

    .line 88
    :try_start_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/Application;->z:Lׅ/z5;

    .line 89
    .line 90
    if-nez v0, :cond_5

    .line 91
    .line 92
    new-instance v0, Lׅ/z5;

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/maxmpz/app/base/BaseApplication;->getTheme()Landroid/content/res/Resources$Theme;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget-object v2, p0, Lcom/maxmpz/app/base/BaseApplication;->p:Lׅ/bf1;

    .line 99
    .line 100
    invoke-direct {v0, p0, v1, v2}, Lׅ/z5;-><init>(Lcom/maxmpz/audioplayer/Application;Landroid/content/res/Resources$Theme;Lׅ/bf1;)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p0, Lcom/maxmpz/audioplayer/Application;->z:Lׅ/z5;

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :catchall_1
    move-exception v0

    .line 107
    goto :goto_4

    .line 108
    :cond_5
    :goto_3
    monitor-exit p1

    .line 109
    return-object v0

    .line 110
    :goto_4
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 111
    throw v0

    .line 112
    :pswitch_2
    iget-object p1, p0, Lcom/maxmpz/audioplayer/Application;->u:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 113
    .line 114
    return-object p1

    .line 115
    :pswitch_3
    iget-object p1, p0, Lcom/maxmpz/audioplayer/Application;->v:Lׅ/w8;

    .line 116
    .line 117
    return-object p1

    .line 118
    nop

    .line 119
    :sswitch_data_0
    .sparse-switch
        -0x7b673fae -> :sswitch_3
        -0x79c349dd -> :sswitch_2
        -0x6f30f9ef -> :sswitch_1
        -0x2b8419fd -> :sswitch_0
    .end sparse-switch

    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final o(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/app/base/BaseApplication;->o(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :try_start_0
    sget-object v1, Lׅ/y61;->B:Landroid/net/Uri;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {p0, p1, v1, v2}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    return v0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    const-string v0, "audioplayer.Application"

    .line 14
    .line 15
    const-string v1, ""

    .line 16
    .line 17
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 11

    .line 1
    move-object/from16 v3, p5

    .line 2
    .line 3
    const v4, 0x7f0d003b

    .line 4
    .line 5
    .line 6
    const/4 v5, 0x0

    .line 7
    const/4 v6, 0x1

    .line 8
    if-ne p2, v4, :cond_3

    .line 9
    .line 10
    if-ne p3, v6, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    iget-object v2, p0, Lcom/maxmpz/audioplayer/Application;->v:Lׅ/w8;

    .line 16
    .line 17
    if-eqz v2, :cond_c

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget v0, v2, Lׅ/w8;->A:I

    .line 22
    .line 23
    add-int/2addr v0, v6

    .line 24
    iput v0, v2, Lׅ/w8;->A:I

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget v0, v2, Lׅ/w8;->A:I

    .line 28
    .line 29
    add-int/lit8 v0, v0, -0x1

    .line 30
    .line 31
    iput v0, v2, Lׅ/w8;->A:I

    .line 32
    .line 33
    if-gez v0, :cond_2

    .line 34
    .line 35
    iput v5, v2, Lׅ/w8;->A:I

    .line 36
    .line 37
    :cond_2
    iget v0, v2, Lׅ/w8;->A:I

    .line 38
    .line 39
    if-nez v0, :cond_c

    .line 40
    .line 41
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    iput-wide v3, v2, Lׅ/w8;->х:J

    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    const v4, 0x7f0d0040

    .line 49
    .line 50
    .line 51
    if-ne p2, v4, :cond_8

    .line 52
    .line 53
    instance-of v0, v3, Landroid/os/Bundle;

    .line 54
    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    move-object v0, v3

    .line 58
    check-cast v0, Landroid/os/Bundle;

    .line 59
    .line 60
    sget-boolean v2, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 61
    .line 62
    sget v2, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 63
    .line 64
    if-eq v2, v6, :cond_c

    .line 65
    .line 66
    new-instance v2, Landroid/content/Intent;

    .line 67
    .line 68
    const-string v3, "com.maxmpz.audioplayer.ACTION_SCAN_DIRS"

    .line 69
    .line 70
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p0}, Lׅ/gb0;->х(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v2, v0}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    const-string v2, "ScanDispatcherService"

    .line 91
    .line 92
    const-string v3, ""

    .line 93
    .line 94
    invoke-static {v2, v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_4
    instance-of v0, v3, Ljava/lang/String;

    .line 99
    .line 100
    if-eqz v0, :cond_5

    .line 101
    .line 102
    move-object v0, v3

    .line 103
    check-cast v0, Ljava/lang/String;

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_5
    const-string v0, "unknown"

    .line 107
    .line 108
    :goto_1
    if-nez p3, :cond_6

    .line 109
    .line 110
    const/4 v2, 0x1

    .line 111
    goto :goto_2

    .line 112
    :cond_6
    const/4 v2, 0x0

    .line 113
    :goto_2
    if-ne p4, v6, :cond_7

    .line 114
    .line 115
    const/4 v7, 0x1

    .line 116
    goto :goto_3

    .line 117
    :cond_7
    const/4 v7, 0x0

    .line 118
    :goto_3
    sget-boolean v3, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 119
    .line 120
    const/4 v3, 0x0

    .line 121
    const/4 v5, 0x0

    .line 122
    const/4 v6, 0x0

    .line 123
    const/4 v8, 0x0

    .line 124
    const/4 v9, 0x0

    .line 125
    const/4 v10, 0x1

    .line 126
    move-object v1, p0

    .line 127
    move v4, v2

    .line 128
    move-object v2, v0

    .line 129
    invoke-static/range {v1 .. v10}, Lׅ/gb0;->x(Landroid/content/Context;Ljava/lang/String;ZZZZZZZZ)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_8
    const v7, 0x7f0d0331

    .line 134
    .line 135
    .line 136
    if-ne p2, v7, :cond_a

    .line 137
    .line 138
    iget-object v7, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 139
    .line 140
    monitor-enter v7

    .line 141
    :try_start_1
    move-object v0, v3

    .line 142
    check-cast v0, Ljava/lang/String;

    .line 143
    .line 144
    iget-object v2, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 145
    .line 146
    invoke-virtual {v2, v0, v5}, Lׅ/bx;->A(Ljava/lang/Object;Z)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-nez v2, :cond_9

    .line 151
    .line 152
    iget-object v2, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 153
    .line 154
    invoke-virtual {v2, v0}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    goto :goto_4

    .line 158
    :catchall_1
    move-exception v0

    .line 159
    goto :goto_5

    .line 160
    :cond_9
    :goto_4
    monitor-exit v7

    .line 161
    return-void

    .line 162
    :goto_5
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 163
    throw v0

    .line 164
    :cond_a
    const v7, 0x7f0d0332

    .line 165
    .line 166
    .line 167
    if-ne p2, v7, :cond_b

    .line 168
    .line 169
    iget-object v7, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 170
    .line 171
    monitor-enter v7

    .line 172
    :try_start_2
    move-object v0, v3

    .line 173
    check-cast v0, Ljava/lang/String;

    .line 174
    .line 175
    iget-object v2, p0, Lcom/maxmpz/audioplayer/Application;->D:Lׅ/bx;

    .line 176
    .line 177
    invoke-virtual {v2, v0, v5}, Lׅ/bx;->X(Ljava/lang/Object;Z)Z

    .line 178
    .line 179
    .line 180
    monitor-exit v7

    .line 181
    return-void

    .line 182
    :catchall_2
    move-exception v0

    .line 183
    monitor-exit v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 184
    throw v0

    .line 185
    :cond_b
    const v5, 0x7f0d0186

    .line 186
    .line 187
    .line 188
    if-ne p2, v5, :cond_d

    .line 189
    .line 190
    sget-object v0, Lׅ/p20;->t0:Lׅ/mt1;

    .line 191
    .line 192
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 193
    .line 194
    if-eqz v0, :cond_c

    .line 195
    .line 196
    sget-object v0, Lׅ/p20;->u0:Lׅ/mt1;

    .line 197
    .line 198
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 199
    .line 200
    if-eqz v0, :cond_c

    .line 201
    .line 202
    instance-of v0, v3, Lcom/maxmpz/audioplayer/MainActivity;

    .line 203
    .line 204
    if-eqz v0, :cond_c

    .line 205
    .line 206
    const-string v7, ""

    .line 207
    .line 208
    const-string v8, "audioplayer.Application"

    .line 209
    .line 210
    const v0, 0x7f0d015f

    .line 211
    .line 212
    .line 213
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/Application;->getIntState(I)I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-ne v0, v6, :cond_c

    .line 218
    .line 219
    :try_start_3
    const-string v0, "RESUME resume_on_resume"

    .line 220
    .line 221
    invoke-static {v6, v8, v7, v0}, Lׅ/b41;->B(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    const v0, 0x7f0d0034

    .line 225
    .line 226
    .line 227
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    const-string v5, "resume_on_resume"

    .line 232
    .line 233
    const v2, 0x7f0d00cd

    .line 234
    .line 235
    .line 236
    const/4 v3, 0x0

    .line 237
    const/4 v4, 0x0

    .line 238
    move-object v1, p0

    .line 239
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :catchall_3
    move-exception v0

    .line 244
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 245
    .line 246
    .line 247
    :cond_c
    return-void

    .line 248
    :cond_d
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/app/base/BaseApplication;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    return-void
.end method

.method public final onCreate()V
    .locals 9

    .line 1
    invoke-super {p0}, Lcom/maxmpz/app/base/BaseApplication;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/sv1;

    .line 5
    .line 6
    invoke-direct {v0, p0, p0}, Lׅ/sv1;-><init>(Lcom/maxmpz/audioplayer/Application;Lcom/maxmpz/audioplayer/Application;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 10
    .line 11
    sget-object v1, Lׅ/q20;->H:Lׅ/fi0;

    .line 12
    .line 13
    iget-object v1, v1, Lׅ/zx1;->А:Ljava/lang/String;

    .line 14
    .line 15
    sget-object v2, Lׅ/q20;->Р:Lׅ/ci0;

    .line 16
    .line 17
    iget v2, v2, Lׅ/zf0;->А:I

    .line 18
    .line 19
    sget-object v3, Lׅ/q20;->P:Lׅ/st1;

    .line 20
    .line 21
    iget-object v3, v3, Lׅ/zx1;->А:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v6, 0x1

    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    const/4 v5, 0x1

    .line 27
    invoke-virtual/range {v0 .. v7}, Lׅ/sv1;->H(Ljava/lang/String;ILjava/lang/String;ZZZZ)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/maxmpz/audioplayer/plugin/milk/MilkPluginService;->у()V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lׅ/yn1;->С()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/16 v1, 0x18

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    sget-object v0, Lׅ/p20;->M1:Lׅ/st1;

    .line 42
    .line 43
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    invoke-static {v0}, Lׅ/sk;->В(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    sget v0, Lׅ/p31;->о:I

    .line 51
    .line 52
    const/16 v2, 0x100

    .line 53
    .line 54
    if-lt v0, v2, :cond_1

    .line 55
    .line 56
    const/16 v0, 0x18

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/16 v0, 0x8

    .line 60
    .line 61
    :goto_0
    const/high16 v2, 0x100000

    .line 62
    .line 63
    mul-int v0, v0, v2

    .line 64
    .line 65
    invoke-static {v0}, Lcom/maxmpz/audioplayer/scanner/TagReader;->Х(I)V

    .line 66
    .line 67
    .line 68
    :cond_2
    new-instance v0, Lׅ/w8;

    .line 69
    .line 70
    invoke-direct {v0, p0}, Lׅ/w8;-><init>(Lcom/maxmpz/audioplayer/Application;)V

    .line 71
    .line 72
    .line 73
    iput-object v0, p0, Lcom/maxmpz/audioplayer/Application;->v:Lׅ/w8;

    .line 74
    .line 75
    const-string v2, "BaseApplication"

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-object v4, p0, Lcom/maxmpz/app/base/BaseApplication;->p:Lׅ/bf1;

    .line 83
    .line 84
    iget-object v4, v4, Lׅ/bf1;->B:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v0, v4}, Landroid/content/ContentResolver;->acquireContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->getLocalContentProvider()Landroid/content/ContentProvider;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    check-cast v4, Lcom/maxmpz/audioplayer/rest/RestProvider;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 95
    .line 96
    :try_start_1
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->release()Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :catch_0
    move-exception v0

    .line 101
    goto :goto_1

    .line 102
    :catch_1
    move-exception v0

    .line 103
    move-object v4, v3

    .line 104
    :goto_1
    const-string v5, "Failed to acquire RestProvider"

    .line 105
    .line 106
    invoke-static {v2, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 107
    .line 108
    .line 109
    :goto_2
    if-nez v4, :cond_3

    .line 110
    .line 111
    new-instance v4, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 112
    .line 113
    invoke-direct {v4}, Lcom/maxmpz/audioplayer/rest/RestProvider;-><init>()V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->p:Lׅ/bf1;

    .line 117
    .line 118
    iget-object v0, v0, Lׅ/bf1;->B:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {p0, v4, v0}, Lcom/maxmpz/utils/AUtils;->k(Lcom/maxmpz/audioplayer/Application;Landroid/content/ContentProvider;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_3
    iput-object v4, p0, Lcom/maxmpz/app/base/BaseApplication;->С:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 124
    .line 125
    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-static {}, Lׅ/es2;->A()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v0, v5}, Landroid/content/ContentResolver;->acquireContentProviderClient(Ljava/lang/String;)Landroid/content/ContentProviderClient;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->getLocalContentProvider()Landroid/content/ContentProvider;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    check-cast v5, Lcom/maxmpz/milk/data/MilkRestProvider;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 142
    .line 143
    :try_start_3
    invoke-virtual {v0}, Landroid/content/ContentProviderClient;->release()Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 144
    .line 145
    .line 146
    goto :goto_4

    .line 147
    :catch_2
    move-exception v0

    .line 148
    goto :goto_3

    .line 149
    :catch_3
    move-exception v0

    .line 150
    move-object v5, v3

    .line 151
    :goto_3
    const-string v6, "Failed to acquire MilkProvider"

    .line 152
    .line 153
    invoke-static {v2, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 154
    .line 155
    .line 156
    if-nez v5, :cond_4

    .line 157
    .line 158
    new-instance v0, Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 159
    .line 160
    invoke-direct {v0}, Lcom/maxmpz/milk/data/MilkRestProvider;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-static {}, Lׅ/es2;->A()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-static {p0, v0, v2}, Lcom/maxmpz/utils/AUtils;->k(Lcom/maxmpz/audioplayer/Application;Landroid/content/ContentProvider;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    move-object v5, v0

    .line 171
    :cond_4
    :goto_4
    iput-object v5, p0, Lcom/maxmpz/app/base/BaseApplication;->c:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 172
    .line 173
    iget-object v0, v4, Lcom/maxmpz/audioplayer/rest/RestProvider;->X:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 174
    .line 175
    if-nez v0, :cond_8

    .line 176
    .line 177
    iput-object v5, v4, Lcom/maxmpz/audioplayer/rest/RestProvider;->X:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 178
    .line 179
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->С:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 180
    .line 181
    if-eqz v0, :cond_5

    .line 182
    .line 183
    iget-object v2, p0, Lcom/maxmpz/app/base/BaseApplication;->O:Lׅ/e10;

    .line 184
    .line 185
    if-eqz v2, :cond_5

    .line 186
    .line 187
    new-instance v4, Lׅ/yq;

    .line 188
    .line 189
    invoke-direct {v4, v0, v2}, Lׅ/yq;-><init>(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/e10;)V

    .line 190
    .line 191
    .line 192
    iput-object v4, p0, Lcom/maxmpz/app/base/BaseApplication;->C:Lׅ/yq;

    .line 193
    .line 194
    :cond_5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 195
    .line 196
    const/16 v2, 0x1a

    .line 197
    .line 198
    const/4 v4, 0x0

    .line 199
    const/4 v5, 0x1

    .line 200
    const-string v6, ""

    .line 201
    .line 202
    if-ge v0, v2, :cond_6

    .line 203
    .line 204
    :try_start_4
    const-class v0, Landroid/os/UserManager;

    .line 205
    .line 206
    const-string v2, "get"

    .line 207
    .line 208
    new-array v7, v5, [Ljava/lang/Class;

    .line 209
    .line 210
    const-class v8, Landroid/content/Context;

    .line 211
    .line 212
    aput-object v8, v7, v4

    .line 213
    .line 214
    invoke-virtual {v0, v2, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    new-array v2, v5, [Ljava/lang/Object;

    .line 219
    .line 220
    aput-object p0, v2, v4

    .line 221
    .line 222
    invoke-virtual {v0, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 223
    .line 224
    .line 225
    goto :goto_5

    .line 226
    :catchall_0
    move-exception v0

    .line 227
    const-string v2, "audioplayer.Application"

    .line 228
    .line 229
    invoke-static {v2, v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 230
    .line 231
    .line 232
    :cond_6
    :goto_5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 233
    .line 234
    const/16 v2, 0x17

    .line 235
    .line 236
    if-lt v0, v2, :cond_7

    .line 237
    .line 238
    if-gt v0, v1, :cond_7

    .line 239
    .line 240
    sget v7, Lׅ/v8;->А:I

    .line 241
    .line 242
    if-lt v0, v2, :cond_7

    .line 243
    .line 244
    if-gt v0, v1, :cond_7

    .line 245
    .line 246
    :try_start_5
    const-class v0, Landroid/media/AudioManager;

    .line 247
    .line 248
    const-string v1, "sAudioPortEventHandler"

    .line 249
    .line 250
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v0, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, v3}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    if-eqz v0, :cond_7

    .line 262
    .line 263
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    const-string v2, "mHandler"

    .line 268
    .line 269
    invoke-virtual {v1, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 270
    .line 271
    .line 272
    move-result-object v2

    .line 273
    const-string v7, "init"

    .line 274
    .line 275
    invoke-virtual {v1, v7, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-virtual {v1, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v2, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    instance-of v3, v1, Landroid/os/Handler;

    .line 293
    .line 294
    if-eqz v3, :cond_7

    .line 295
    .line 296
    check-cast v1, Landroid/os/Handler;

    .line 297
    .line 298
    new-instance v3, Lׅ/v8;

    .line 299
    .line 300
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    invoke-direct {v3, v7, v1, v5}, Lׅ/v8;-><init>(Landroid/os/Looper;Ljava/lang/Object;I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 308
    .line 309
    .line 310
    goto :goto_6

    .line 311
    :catchall_1
    move-exception v0

    .line 312
    const-string v1, "AudioPortEventHandlerPatcher"

    .line 313
    .line 314
    invoke-static {v1, v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 315
    .line 316
    .line 317
    :cond_7
    :goto_6
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 318
    .line 319
    new-instance v1, Lׅ/x8;

    .line 320
    .line 321
    invoke-direct {v1, p0, v4}, Lׅ/x8;-><init>(Lcom/maxmpz/audioplayer/Application;I)V

    .line 322
    .line 323
    .line 324
    const-wide/16 v2, 0x64

    .line 325
    .line 326
    invoke-virtual {v0, v1, v2, v3}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 327
    .line 328
    .line 329
    new-instance v1, Lׅ/x8;

    .line 330
    .line 331
    invoke-direct {v1, p0, v5}, Lׅ/x8;-><init>(Lcom/maxmpz/audioplayer/Application;I)V

    .line 332
    .line 333
    .line 334
    const-wide/16 v2, 0x226

    .line 335
    .line 336
    invoke-virtual {v0, v1, v2, v3}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 337
    .line 338
    .line 339
    new-instance v1, Lׅ/x8;

    .line 340
    .line 341
    const/4 v2, 0x2

    .line 342
    invoke-direct {v1, p0, v2}, Lׅ/x8;-><init>(Lcom/maxmpz/audioplayer/Application;I)V

    .line 343
    .line 344
    .line 345
    const-wide/16 v2, 0x2ee

    .line 346
    .line 347
    invoke-virtual {v0, v1, v2, v3}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 348
    .line 349
    .line 350
    return-void

    .line 351
    :cond_8
    new-instance v0, Ljava/lang/AssertionError;

    .line 352
    .line 353
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 354
    .line 355
    .line 356
    throw v0
.end method

.method public final onLowMemory()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/Application;->z:Lׅ/z5;

    .line 5
    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x3c

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lׅ/i;->Р(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/app/base/BaseApplication;->onLowMemory()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    throw v1
.end method

.method public final onTrimMemory(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/Application;->z:Lׅ/z5;

    .line 5
    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Lׅ/i;->Р(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/app/base/BaseApplication;->onTrimMemory(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw p1
.end method

.method public final x()[I
    .locals 1

    .line 1
    const/16 v0, 0x2c

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 4
        0x7f160026
        0x7f16000f
        0x7f160002
        0x7f160013
        0x7f16002f
        0x7f160035
        0x7f160036
        0x7f160034
        0x7f160031
        0x7f160033
        0x7f160030
        0x7f160032
        0x7f160003
        0x7f160012
        0x7f160023
        0x7f160007
        0x7f16000c
        0x7f160006
        0x7f16001f
        0x7f160020
        0x7f160005
        0x7f160009
        0x7f160008
        0x7f16000a
        0x7f160004
        0x7f16000d
        0x7f16000b
        0x7f160038
        0x7f160001
        0x7f160000
        0x7f160016
        0x7f160017
        0x7f16001b
        0x7f160019
        0x7f160018
        0x7f16001c
        0x7f16001a
        0x7f160015
        0x7f160011
        0x7f16001d
        0x7f16001e
        0x7f160014
        0x7f16002e
        0x7f16002d
    .end array-data
.end method

.method public final Р(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/Application;->E:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/app/base/BaseApplication;->р:I

    .line 6
    .line 7
    if-gtz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/audioplayer/Application;->v:Lׅ/w8;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    iput-wide v1, v0, Lׅ/w8;->Х:J

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/Application;->E:Z

    .line 21
    .line 22
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/app/base/BaseApplication;->Р(Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final С()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/bf1;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/bf1;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->p:Lׅ/bf1;

    .line 7
    .line 8
    return-void
.end method

.method public final о(Z)[Ljava/lang/String;
    .locals 7

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    new-array p1, v2, [Ljava/lang/String;

    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    const/16 v1, 0x1c

    .line 12
    .line 13
    const-string v3, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 14
    .line 15
    if-gt v0, v1, :cond_1

    .line 16
    .line 17
    filled-new-array {v3}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_1
    invoke-static {p0}, Lׅ/jp;->В(Landroid/content/Context;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const-string v4, "android.permission.POST_NOTIFICATIONS"

    .line 27
    .line 28
    const/16 v5, 0x1f

    .line 29
    .line 30
    const-string v6, "android.permission.BLUETOOTH_CONNECT"

    .line 31
    .line 32
    if-eqz v1, :cond_6

    .line 33
    .line 34
    invoke-static {p0}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_6

    .line 39
    .line 40
    const-string v1, "android.permission.MANAGE_EXTERNAL_STORAGE"

    .line 41
    .line 42
    if-lt v0, v5, :cond_4

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-static {p0}, Lׅ/ip0;->В(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    filled-new-array {v6, v4, v1}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :cond_3
    filled-new-array {v3, v6}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :cond_4
    :goto_0
    invoke-static {p0}, Lׅ/ip0;->В(Landroid/content/Context;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_5

    .line 68
    .line 69
    filled-new-array {v1}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :cond_5
    filled-new-array {v3}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :cond_6
    if-lt v0, v5, :cond_9

    .line 80
    .line 81
    if-eqz p1, :cond_7

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_7
    const/16 p1, 0x21

    .line 85
    .line 86
    if-lt v0, p1, :cond_8

    .line 87
    .line 88
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    .line 93
    .line 94
    if-lt v0, p1, :cond_8

    .line 95
    .line 96
    filled-new-array {v6, v4}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :cond_8
    filled-new-array {v6}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    return-object p1

    .line 106
    :cond_9
    :goto_1
    new-array p1, v2, [Ljava/lang/String;

    .line 107
    .line 108
    return-object p1
.end method

.method public final р()Lׅ/h41;
    .locals 1

    .line 1
    new-instance v0, Lׅ/h41;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lׅ/h41;-><init>(Lcom/maxmpz/audioplayer/Application;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final с()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/Application;->u:Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->y()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

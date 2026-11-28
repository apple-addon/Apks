.class public final Lׅ/x6;
.super Lׅ/j6;
.source "_"

# interfaces
.implements Lׅ/nt0;
.implements Landroid/view/LayoutInflater$Factory2;


# static fields
.field public static final J:Lׅ/lv1;

.field public static final L:[I

.field public static final M:Z


# instance fields
.field public C:Z

.field public D:Landroid/graphics/Rect;

.field public E:Landroid/graphics/Rect;

.field public F:Lׅ/o8;

.field public G:Landroid/window/OnBackInvokedDispatcher;

.field public H:Lׅ/r6;

.field public I:Landroid/window/OnBackInvokedCallback;

.field public K:Landroid/view/Window;

.field public O:Lׅ/k6;

.field public P:Lׅ/l6;

.field public a:Z

.field public b:Z

.field public c:Landroid/widget/TextView;

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:[Lׅ/w6;

.field public h:Lׅ/w6;

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:Landroid/content/res/Configuration;

.field public final n:I

.field public final o:Z

.field public p:Lׅ/a2;

.field public q:I

.field public r:I

.field public s:Z

.field public t:Lׅ/s6;

.field public u:Lׅ/s6;

.field public v:Z

.field public w:I

.field public final x:Lׅ/z6;

.field public final y:Landroid/content/Context;

.field public final z:Lׅ/k6;

.field public О:Landroid/widget/PopupWindow;

.field public Р:Ljava/lang/CharSequence;

.field public С:Landroid/view/ViewGroup;

.field public о:Lׅ/o82;

.field public р:Lׅ/lu;

.field public с:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/lv1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lׅ/lv1;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/x6;->J:Lׅ/lv1;

    .line 8
    .line 9
    const v0, 0x1010054

    .line 10
    .line 11
    .line 12
    filled-new-array {v0}, [I

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lׅ/x6;->L:[I

    .line 17
    .line 18
    const-string v0, "robolectric"

    .line 19
    .line 20
    sget-object v1, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    xor-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    sput-boolean v0, Lׅ/x6;->M:Z

    .line 29
    .line 30
    return-void
.end method

.method public constructor <init>(Lׅ/z6;Lׅ/z6;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-object v1, p0, Lׅ/x6;->о:Lׅ/o82;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    iput-boolean v1, p0, Lׅ/x6;->o:Z

    .line 17
    .line 18
    const/16 v1, -0x64

    .line 19
    .line 20
    iput v1, p0, Lׅ/x6;->n:I

    .line 21
    .line 22
    new-instance v2, Lׅ/k6;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-direct {v2, p0, v3}, Lׅ/k6;-><init>(Lׅ/x6;I)V

    .line 26
    .line 27
    .line 28
    iput-object v2, p0, Lׅ/x6;->z:Lׅ/k6;

    .line 29
    .line 30
    iput-object p2, p0, Lׅ/x6;->y:Landroid/content/Context;

    .line 31
    .line 32
    iput-object p1, p0, Lׅ/x6;->x:Lׅ/z6;

    .line 33
    .line 34
    :goto_0
    if-eqz p2, :cond_0

    .line 35
    .line 36
    instance-of p1, p2, Landroid/content/ContextWrapper;

    .line 37
    .line 38
    if-eqz p1, :cond_0

    .line 39
    .line 40
    check-cast p2, Landroid/content/ContextWrapper;

    .line 41
    .line 42
    invoke-virtual {p2}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget p1, p0, Lׅ/x6;->n:I

    .line 48
    .line 49
    if-ne p1, v1, :cond_1

    .line 50
    .line 51
    iget-object p1, p0, Lׅ/x6;->x:Lׅ/z6;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    sget-object p2, Lׅ/x6;->J:Lׅ/lv1;

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Ljava/lang/Integer;

    .line 68
    .line 69
    if-eqz p1, :cond_1

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    iput p1, p0, Lׅ/x6;->n:I

    .line 76
    .line 77
    iget-object p1, p0, Lׅ/x6;->x:Lׅ/z6;

    .line 78
    .line 79
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p2, p1}, Lׅ/lv1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    :cond_1
    if-eqz v0, :cond_2

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Lׅ/x6;->х(Landroid/view/Window;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    invoke-static {}, Lׅ/b7;->A()V

    .line 96
    .line 97
    .line 98
    return-void
.end method


# virtual methods
.method public final A(Z)Z
    .locals 12

    .line 1
    iget-boolean v0, p0, Lׅ/x6;->l:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/16 v0, -0x64

    .line 8
    .line 9
    iget v2, p0, Lׅ/x6;->n:I

    .line 10
    .line 11
    if-eq v2, v0, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    sget v2, Lׅ/j6;->B:I

    .line 15
    .line 16
    :goto_0
    const/16 v3, 0x17

    .line 17
    .line 18
    const/4 v4, 0x3

    .line 19
    const/4 v5, 0x2

    .line 20
    const/4 v6, 0x1

    .line 21
    iget-object v7, p0, Lׅ/x6;->y:Landroid/content/Context;

    .line 22
    .line 23
    const/4 v8, -0x1

    .line 24
    if-eq v2, v0, :cond_7

    .line 25
    .line 26
    if-eq v2, v8, :cond_6

    .line 27
    .line 28
    if-eqz v2, :cond_4

    .line 29
    .line 30
    if-eq v2, v6, :cond_6

    .line 31
    .line 32
    if-eq v2, v5, :cond_6

    .line 33
    .line 34
    if-ne v2, v4, :cond_3

    .line 35
    .line 36
    iget-object v0, p0, Lׅ/x6;->u:Lׅ/s6;

    .line 37
    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    new-instance v0, Lׅ/s6;

    .line 41
    .line 42
    invoke-direct {v0, p0, v7}, Lׅ/s6;-><init>(Lׅ/x6;Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lׅ/x6;->u:Lׅ/s6;

    .line 46
    .line 47
    :cond_2
    iget-object v0, p0, Lׅ/x6;->u:Lׅ/s6;

    .line 48
    .line 49
    invoke-virtual {v0}, Lׅ/s6;->А()I

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v0, "Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate."

    .line 57
    .line 58
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p1

    .line 62
    :cond_4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 63
    .line 64
    if-lt v0, v3, :cond_5

    .line 65
    .line 66
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v9, "uimode"

    .line 71
    .line 72
    invoke-virtual {v0, v9}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Landroid/app/UiModeManager;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/app/UiModeManager;->getNightMode()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_5

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_5
    invoke-virtual {p0, v7}, Lׅ/x6;->Н(Landroid/content/Context;)Lׅ/u6;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Lׅ/u6;->А()I

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    goto :goto_1

    .line 94
    :cond_6
    move v8, v2

    .line 95
    :cond_7
    :goto_1
    if-eq v8, v6, :cond_9

    .line 96
    .line 97
    if-eq v8, v5, :cond_8

    .line 98
    .line 99
    invoke-virtual {v7}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    .line 112
    .line 113
    and-int/lit8 v0, v0, 0x30

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_8
    const/16 v0, 0x20

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_9
    const/16 v0, 0x10

    .line 120
    .line 121
    :goto_2
    new-instance v5, Landroid/content/res/Configuration;

    .line 122
    .line 123
    invoke-direct {v5}, Landroid/content/res/Configuration;-><init>()V

    .line 124
    .line 125
    .line 126
    const/4 v8, 0x0

    .line 127
    iput v8, v5, Landroid/content/res/Configuration;->fontScale:F

    .line 128
    .line 129
    iget v8, v5, Landroid/content/res/Configuration;->uiMode:I

    .line 130
    .line 131
    and-int/lit8 v8, v8, -0x31

    .line 132
    .line 133
    or-int/2addr v0, v8

    .line 134
    iput v0, v5, Landroid/content/res/Configuration;->uiMode:I

    .line 135
    .line 136
    const/16 v0, 0x18

    .line 137
    .line 138
    iput-boolean v6, p0, Lׅ/x6;->s:Z

    .line 139
    .line 140
    iget v8, p0, Lׅ/x6;->r:I

    .line 141
    .line 142
    iget-object v9, p0, Lׅ/x6;->m:Landroid/content/res/Configuration;

    .line 143
    .line 144
    if-nez v9, :cond_a

    .line 145
    .line 146
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    invoke-virtual {v9}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    :cond_a
    iget v10, v9, Landroid/content/res/Configuration;->uiMode:I

    .line 155
    .line 156
    and-int/lit8 v10, v10, 0x30

    .line 157
    .line 158
    iget v5, v5, Landroid/content/res/Configuration;->uiMode:I

    .line 159
    .line 160
    and-int/lit8 v5, v5, 0x30

    .line 161
    .line 162
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 163
    .line 164
    if-lt v11, v0, :cond_b

    .line 165
    .line 166
    invoke-static {v9}, Lׅ/o6;->B(Landroid/content/res/Configuration;)Lׅ/an0;

    .line 167
    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_b
    iget-object v9, v9, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 171
    .line 172
    invoke-static {v9}, Lׅ/n6;->B(Ljava/util/Locale;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    invoke-static {v9}, Lׅ/an0;->B(Ljava/lang/String;)Lׅ/an0;

    .line 177
    .line 178
    .line 179
    :goto_3
    if-eq v10, v5, :cond_c

    .line 180
    .line 181
    const/16 v9, 0x200

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_c
    const/4 v9, 0x0

    .line 185
    :goto_4
    not-int v8, v8

    .line 186
    and-int/2addr v8, v9

    .line 187
    const/16 v10, 0x1c

    .line 188
    .line 189
    if-eqz v8, :cond_d

    .line 190
    .line 191
    if-eqz p1, :cond_d

    .line 192
    .line 193
    iget-boolean p1, p0, Lׅ/x6;->j:Z

    .line 194
    .line 195
    if-eqz p1, :cond_d

    .line 196
    .line 197
    sget-boolean p1, Lׅ/x6;->M:Z

    .line 198
    .line 199
    if-nez p1, :cond_d

    .line 200
    .line 201
    iget-boolean p1, p0, Lׅ/x6;->k:Z

    .line 202
    .line 203
    :cond_d
    if-eqz v9, :cond_1c

    .line 204
    .line 205
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    new-instance v1, Landroid/content/res/Configuration;

    .line 210
    .line 211
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 212
    .line 213
    .line 214
    move-result-object v8

    .line 215
    invoke-direct {v1, v8}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 219
    .line 220
    .line 221
    move-result-object v8

    .line 222
    iget v8, v8, Landroid/content/res/Configuration;->uiMode:I

    .line 223
    .line 224
    and-int/lit8 v8, v8, -0x31

    .line 225
    .line 226
    or-int/2addr v5, v8

    .line 227
    iput v5, v1, Landroid/content/res/Configuration;->uiMode:I

    .line 228
    .line 229
    const/4 v5, 0x0

    .line 230
    invoke-virtual {p1, v1, v5}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 231
    .line 232
    .line 233
    const/16 v1, 0x1a

    .line 234
    .line 235
    if-ge v11, v1, :cond_1a

    .line 236
    .line 237
    if-lt v11, v10, :cond_e

    .line 238
    .line 239
    goto/16 :goto_d

    .line 240
    .line 241
    :cond_e
    const-string v1, "mDrawableCache"

    .line 242
    .line 243
    const-class v8, Landroid/content/res/Resources;

    .line 244
    .line 245
    const-string v9, "ResourcesFlusher"

    .line 246
    .line 247
    if-lt v11, v0, :cond_14

    .line 248
    .line 249
    sget-boolean v0, Lׅ/u31;->e:Z

    .line 250
    .line 251
    if-nez v0, :cond_f

    .line 252
    .line 253
    :try_start_0
    const-string v0, "mResourcesImpl"

    .line 254
    .line 255
    invoke-virtual {v8, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    sput-object v0, Lׅ/u31;->d:Ljava/lang/reflect/Field;

    .line 260
    .line 261
    invoke-virtual {v0, v6}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 262
    .line 263
    .line 264
    goto :goto_5

    .line 265
    :catch_0
    move-exception v0

    .line 266
    const-string v8, "Could not retrieve Resources#mResourcesImpl field"

    .line 267
    .line 268
    invoke-static {v9, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 269
    .line 270
    .line 271
    :goto_5
    sput-boolean v6, Lׅ/u31;->e:Z

    .line 272
    .line 273
    :cond_f
    sget-object v0, Lׅ/u31;->d:Ljava/lang/reflect/Field;

    .line 274
    .line 275
    if-nez v0, :cond_10

    .line 276
    .line 277
    goto/16 :goto_d

    .line 278
    .line 279
    :cond_10
    :try_start_1
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object p1
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1

    .line 283
    goto :goto_6

    .line 284
    :catch_1
    move-exception p1

    .line 285
    const-string v0, "Could not retrieve value from Resources#mResourcesImpl"

    .line 286
    .line 287
    invoke-static {v9, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 288
    .line 289
    .line 290
    move-object p1, v5

    .line 291
    :goto_6
    if-nez p1, :cond_11

    .line 292
    .line 293
    goto/16 :goto_d

    .line 294
    .line 295
    :cond_11
    sget-boolean v0, Lׅ/u31;->С:Z

    .line 296
    .line 297
    if-nez v0, :cond_12

    .line 298
    .line 299
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    sput-object v0, Lׅ/u31;->C:Ljava/lang/reflect/Field;

    .line 308
    .line 309
    invoke-virtual {v0, v6}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_2
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_2} :catch_2

    .line 310
    .line 311
    .line 312
    goto :goto_7

    .line 313
    :catch_2
    move-exception v0

    .line 314
    const-string v1, "Could not retrieve ResourcesImpl#mDrawableCache field"

    .line 315
    .line 316
    invoke-static {v9, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 317
    .line 318
    .line 319
    :goto_7
    sput-boolean v6, Lׅ/u31;->С:Z

    .line 320
    .line 321
    :cond_12
    sget-object v0, Lׅ/u31;->C:Ljava/lang/reflect/Field;

    .line 322
    .line 323
    if-eqz v0, :cond_13

    .line 324
    .line 325
    :try_start_3
    invoke-virtual {v0, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v5
    :try_end_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_3 .. :try_end_3} :catch_3

    .line 329
    goto :goto_8

    .line 330
    :catch_3
    move-exception p1

    .line 331
    const-string v0, "Could not retrieve value from ResourcesImpl#mDrawableCache"

    .line 332
    .line 333
    invoke-static {v9, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 334
    .line 335
    .line 336
    :cond_13
    :goto_8
    if-eqz v5, :cond_1a

    .line 337
    .line 338
    invoke-static {v5}, Lׅ/u31;->K(Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    goto :goto_d

    .line 342
    :cond_14
    const-string v0, "Could not retrieve value from Resources#mDrawableCache"

    .line 343
    .line 344
    const-string v10, "Could not retrieve Resources#mDrawableCache field"

    .line 345
    .line 346
    if-lt v11, v3, :cond_18

    .line 347
    .line 348
    sget-boolean v11, Lׅ/u31;->С:Z

    .line 349
    .line 350
    if-nez v11, :cond_15

    .line 351
    .line 352
    :try_start_4
    invoke-virtual {v8, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    sput-object v1, Lׅ/u31;->C:Ljava/lang/reflect/Field;

    .line 357
    .line 358
    invoke-virtual {v1, v6}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_4
    .catch Ljava/lang/NoSuchFieldException; {:try_start_4 .. :try_end_4} :catch_4

    .line 359
    .line 360
    .line 361
    goto :goto_9

    .line 362
    :catch_4
    move-exception v1

    .line 363
    invoke-static {v9, v10, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 364
    .line 365
    .line 366
    :goto_9
    sput-boolean v6, Lׅ/u31;->С:Z

    .line 367
    .line 368
    :cond_15
    sget-object v1, Lׅ/u31;->C:Ljava/lang/reflect/Field;

    .line 369
    .line 370
    if-eqz v1, :cond_16

    .line 371
    .line 372
    :try_start_5
    invoke-virtual {v1, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v5
    :try_end_5
    .catch Ljava/lang/IllegalAccessException; {:try_start_5 .. :try_end_5} :catch_5

    .line 376
    goto :goto_a

    .line 377
    :catch_5
    move-exception p1

    .line 378
    invoke-static {v9, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 379
    .line 380
    .line 381
    :cond_16
    :goto_a
    if-nez v5, :cond_17

    .line 382
    .line 383
    goto :goto_d

    .line 384
    :cond_17
    invoke-static {v5}, Lׅ/u31;->K(Ljava/lang/Object;)V

    .line 385
    .line 386
    .line 387
    goto :goto_d

    .line 388
    :cond_18
    sget-boolean v11, Lׅ/u31;->С:Z

    .line 389
    .line 390
    if-nez v11, :cond_19

    .line 391
    .line 392
    :try_start_6
    invoke-virtual {v8, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    sput-object v1, Lׅ/u31;->C:Ljava/lang/reflect/Field;

    .line 397
    .line 398
    invoke-virtual {v1, v6}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_6
    .catch Ljava/lang/NoSuchFieldException; {:try_start_6 .. :try_end_6} :catch_6

    .line 399
    .line 400
    .line 401
    goto :goto_b

    .line 402
    :catch_6
    move-exception v1

    .line 403
    invoke-static {v9, v10, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 404
    .line 405
    .line 406
    :goto_b
    sput-boolean v6, Lׅ/u31;->С:Z

    .line 407
    .line 408
    :cond_19
    sget-object v1, Lׅ/u31;->C:Ljava/lang/reflect/Field;

    .line 409
    .line 410
    if-eqz v1, :cond_1a

    .line 411
    .line 412
    :try_start_7
    invoke-virtual {v1, p1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object p1

    .line 416
    check-cast p1, Ljava/util/Map;
    :try_end_7
    .catch Ljava/lang/IllegalAccessException; {:try_start_7 .. :try_end_7} :catch_7

    .line 417
    .line 418
    move-object v5, p1

    .line 419
    goto :goto_c

    .line 420
    :catch_7
    move-exception p1

    .line 421
    invoke-static {v9, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 422
    .line 423
    .line 424
    :goto_c
    if-eqz v5, :cond_1a

    .line 425
    .line 426
    invoke-interface {v5}, Ljava/util/Map;->clear()V

    .line 427
    .line 428
    .line 429
    :cond_1a
    :goto_d
    iget p1, p0, Lׅ/x6;->q:I

    .line 430
    .line 431
    if-eqz p1, :cond_1b

    .line 432
    .line 433
    invoke-virtual {v7, p1}, Landroid/content/Context;->setTheme(I)V

    .line 434
    .line 435
    .line 436
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 437
    .line 438
    if-lt p1, v3, :cond_1b

    .line 439
    .line 440
    invoke-virtual {v7}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 441
    .line 442
    .line 443
    move-result-object p1

    .line 444
    iget v0, p0, Lׅ/x6;->q:I

    .line 445
    .line 446
    invoke-virtual {p1, v0, v6}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 447
    .line 448
    .line 449
    :cond_1b
    const/4 v1, 0x1

    .line 450
    :cond_1c
    if-nez v2, :cond_1d

    .line 451
    .line 452
    invoke-virtual {p0, v7}, Lׅ/x6;->Н(Landroid/content/Context;)Lׅ/u6;

    .line 453
    .line 454
    .line 455
    move-result-object p1

    .line 456
    invoke-virtual {p1}, Lׅ/u6;->Х()V

    .line 457
    .line 458
    .line 459
    goto :goto_e

    .line 460
    :cond_1d
    iget-object p1, p0, Lׅ/x6;->t:Lׅ/s6;

    .line 461
    .line 462
    if-eqz p1, :cond_1e

    .line 463
    .line 464
    invoke-virtual {p1}, Lׅ/u6;->В()V

    .line 465
    .line 466
    .line 467
    :cond_1e
    :goto_e
    if-ne v2, v4, :cond_20

    .line 468
    .line 469
    iget-object p1, p0, Lׅ/x6;->u:Lׅ/s6;

    .line 470
    .line 471
    if-nez p1, :cond_1f

    .line 472
    .line 473
    new-instance p1, Lׅ/s6;

    .line 474
    .line 475
    invoke-direct {p1, p0, v7}, Lׅ/s6;-><init>(Lׅ/x6;Landroid/content/Context;)V

    .line 476
    .line 477
    .line 478
    iput-object p1, p0, Lׅ/x6;->u:Lׅ/s6;

    .line 479
    .line 480
    :cond_1f
    iget-object p1, p0, Lׅ/x6;->u:Lׅ/s6;

    .line 481
    .line 482
    invoke-virtual {p1}, Lׅ/u6;->Х()V

    .line 483
    .line 484
    .line 485
    goto :goto_f

    .line 486
    :cond_20
    iget-object p1, p0, Lׅ/x6;->u:Lׅ/s6;

    .line 487
    .line 488
    if-eqz p1, :cond_21

    .line 489
    .line 490
    invoke-virtual {p1}, Lׅ/u6;->В()V

    .line 491
    .line 492
    .line 493
    :cond_21
    :goto_f
    return v1
.end method

.method public final H(I)Lׅ/w6;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/x6;->g:[Lׅ/w6;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    array-length v2, v0

    .line 7
    if-gt v2, p1, :cond_2

    .line 8
    .line 9
    :cond_0
    add-int/lit8 v2, p1, 0x1

    .line 10
    .line 11
    new-array v2, v2, [Lׅ/w6;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    array-length v3, v0

    .line 16
    invoke-static {v0, v1, v2, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iput-object v2, p0, Lׅ/x6;->g:[Lׅ/w6;

    .line 20
    .line 21
    move-object v0, v2

    .line 22
    :cond_2
    aget-object v2, v0, p1

    .line 23
    .line 24
    if-nez v2, :cond_3

    .line 25
    .line 26
    new-instance v2, Lׅ/w6;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    iput p1, v2, Lׅ/w6;->В:I

    .line 32
    .line 33
    iput-boolean v1, v2, Lׅ/w6;->H:Z

    .line 34
    .line 35
    aput-object v2, v0, p1

    .line 36
    .line 37
    :cond_3
    return-object v2
.end method

.method public final K()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "We have not been given a Window"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final O(Lׅ/w6;Landroid/view/KeyEvent;)Z
    .locals 8

    .line 1
    iget-boolean v0, p0, Lׅ/x6;->l:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-boolean v0, p1, Lׅ/w6;->К:Z

    .line 8
    .line 9
    iget v2, p1, Lׅ/w6;->В:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    return v3

    .line 15
    :cond_1
    iget-object v0, p0, Lׅ/x6;->h:Lׅ/w6;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    if-eq v0, p1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, v0, v1}, Lׅ/x6;->x(Lׅ/w6;Z)V

    .line 22
    .line 23
    .line 24
    :cond_2
    iget-object v0, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    invoke-interface {v0, v2}, Landroid/view/Window$Callback;->onCreatePanelView(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    iput-object v4, p1, Lׅ/w6;->X:Landroid/view/View;

    .line 37
    .line 38
    :cond_3
    const/16 v4, 0x6c

    .line 39
    .line 40
    iget-object v5, p1, Lׅ/w6;->X:Landroid/view/View;

    .line 41
    .line 42
    if-nez v5, :cond_11

    .line 43
    .line 44
    iget-object v5, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    if-eqz v5, :cond_4

    .line 48
    .line 49
    iget-boolean v7, p1, Lׅ/w6;->Р:Z

    .line 50
    .line 51
    if-eqz v7, :cond_c

    .line 52
    .line 53
    :cond_4
    if-nez v5, :cond_8

    .line 54
    .line 55
    new-instance v4, Lׅ/ot0;

    .line 56
    .line 57
    iget-object v5, p0, Lׅ/x6;->y:Landroid/content/Context;

    .line 58
    .line 59
    invoke-direct {v4, v5}, Lׅ/ot0;-><init>(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
    iput-object p0, v4, Lׅ/ot0;->x:Lׅ/nt0;

    .line 63
    .line 64
    iget-object v5, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 65
    .line 66
    if-ne v4, v5, :cond_5

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_5
    if-eqz v5, :cond_6

    .line 70
    .line 71
    iget-object v7, p1, Lׅ/w6;->y:Lׅ/ll0;

    .line 72
    .line 73
    invoke-virtual {v5, v7}, Lׅ/ot0;->р(Lׅ/gu0;)V

    .line 74
    .line 75
    .line 76
    :cond_6
    iput-object v4, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 77
    .line 78
    iget-object v5, p1, Lׅ/w6;->y:Lׅ/ll0;

    .line 79
    .line 80
    if-eqz v5, :cond_7

    .line 81
    .line 82
    iget-object v7, v4, Lׅ/ot0;->B:Landroid/content/Context;

    .line 83
    .line 84
    invoke-virtual {v4, v5, v7}, Lׅ/ot0;->B(Lׅ/gu0;Landroid/content/Context;)V

    .line 85
    .line 86
    .line 87
    :cond_7
    :goto_0
    iget-object v4, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 88
    .line 89
    if-nez v4, :cond_8

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_8
    iget-object v4, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 93
    .line 94
    invoke-virtual {v4}, Lׅ/ot0;->o()V

    .line 95
    .line 96
    .line 97
    iget-object v4, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 98
    .line 99
    invoke-interface {v0, v2, v4}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-nez v2, :cond_b

    .line 104
    .line 105
    iget-object p2, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 106
    .line 107
    if-nez p2, :cond_9

    .line 108
    .line 109
    :goto_1
    return v1

    .line 110
    :cond_9
    if-eqz p2, :cond_a

    .line 111
    .line 112
    iget-object v0, p1, Lׅ/w6;->y:Lׅ/ll0;

    .line 113
    .line 114
    invoke-virtual {p2, v0}, Lׅ/ot0;->р(Lׅ/gu0;)V

    .line 115
    .line 116
    .line 117
    :cond_a
    iput-object v6, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 118
    .line 119
    return v1

    .line 120
    :cond_b
    iput-boolean v1, p1, Lׅ/w6;->Р:Z

    .line 121
    .line 122
    :cond_c
    iget-object v2, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 123
    .line 124
    invoke-virtual {v2}, Lׅ/ot0;->o()V

    .line 125
    .line 126
    .line 127
    iget-object v2, p1, Lׅ/w6;->P:Landroid/os/Bundle;

    .line 128
    .line 129
    if-eqz v2, :cond_d

    .line 130
    .line 131
    iget-object v4, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 132
    .line 133
    invoke-virtual {v4, v2}, Lׅ/ot0;->p(Landroid/os/Bundle;)V

    .line 134
    .line 135
    .line 136
    iput-object v6, p1, Lׅ/w6;->P:Landroid/os/Bundle;

    .line 137
    .line 138
    :cond_d
    iget-object v2, p1, Lׅ/w6;->X:Landroid/view/View;

    .line 139
    .line 140
    iget-object v4, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 141
    .line 142
    invoke-interface {v0, v1, v2, v4}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-nez v0, :cond_e

    .line 147
    .line 148
    iget-object p1, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 149
    .line 150
    invoke-virtual {p1}, Lׅ/ot0;->о()V

    .line 151
    .line 152
    .line 153
    return v1

    .line 154
    :cond_e
    if-eqz p2, :cond_f

    .line 155
    .line 156
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getDeviceId()I

    .line 157
    .line 158
    .line 159
    move-result p2

    .line 160
    goto :goto_2

    .line 161
    :cond_f
    const/4 p2, -0x1

    .line 162
    :goto_2
    invoke-static {p2}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-virtual {p2}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    if-eq p2, v3, :cond_10

    .line 171
    .line 172
    const/4 p2, 0x1

    .line 173
    goto :goto_3

    .line 174
    :cond_10
    const/4 p2, 0x0

    .line 175
    :goto_3
    iget-object v0, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 176
    .line 177
    invoke-virtual {v0, p2}, Lׅ/ot0;->setQwertyMode(Z)V

    .line 178
    .line 179
    .line 180
    iget-object p2, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 181
    .line 182
    invoke-virtual {p2}, Lׅ/ot0;->о()V

    .line 183
    .line 184
    .line 185
    :cond_11
    iput-boolean v3, p1, Lׅ/w6;->К:Z

    .line 186
    .line 187
    iput-boolean v1, p1, Lׅ/w6;->K:Z

    .line 188
    .line 189
    iput-object p1, p0, Lׅ/x6;->h:Lׅ/w6;

    .line 190
    .line 191
    return v3
.end method

.method public final P(Lׅ/ot0;)V
    .locals 2

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lׅ/x6;->H(I)Lׅ/w6;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lׅ/w6;->H:Z

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Lׅ/x6;->x(Lׅ/w6;Z)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, v0, p1}, Lׅ/x6;->p(Lׅ/w6;Landroid/view/KeyEvent;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final X(ILׅ/w6;Lׅ/ot0;)V
    .locals 3

    .line 1
    if-nez p3, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/x6;->g:[Lׅ/w6;

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    if-ge p1, v1, :cond_0

    .line 11
    .line 12
    aget-object p2, v0, p1

    .line 13
    .line 14
    :cond_0
    if-eqz p2, :cond_1

    .line 15
    .line 16
    iget-object p3, p2, Lׅ/w6;->x:Lׅ/ot0;

    .line 17
    .line 18
    :cond_1
    if-eqz p2, :cond_2

    .line 19
    .line 20
    iget-boolean p2, p2, Lׅ/w6;->Н:Z

    .line 21
    .line 22
    if-nez p2, :cond_2

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    iget-boolean p2, p0, Lׅ/x6;->l:Z

    .line 26
    .line 27
    if-nez p2, :cond_3

    .line 28
    .line 29
    iget-object p2, p0, Lׅ/x6;->H:Lׅ/r6;

    .line 30
    .line 31
    iget-object v0, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    const/4 v2, 0x0

    .line 42
    :try_start_0
    iput-boolean v1, p2, Lׅ/r6;->x:Z

    .line 43
    .line 44
    invoke-interface {v0, p1, p3}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    iput-boolean v2, p2, Lׅ/r6;->x:Z

    .line 48
    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    iput-boolean v2, p2, Lׅ/r6;->x:Z

    .line 52
    .line 53
    throw p1

    .line 54
    :cond_3
    :goto_0
    return-void
.end method

.method public final o()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/x6;->G:Landroid/window/OnBackInvokedDispatcher;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {p0, v1}, Lׅ/x6;->H(I)Lׅ/w6;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-boolean v0, v0, Lׅ/w6;->Н:Z

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    :goto_0
    const/4 v1, 0x1

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget-object v0, p0, Lׅ/x6;->р:Lׅ/lu;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    :goto_1
    if-eqz v1, :cond_3

    .line 30
    .line 31
    iget-object v0, p0, Lׅ/x6;->I:Landroid/window/OnBackInvokedCallback;

    .line 32
    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    iget-object v0, p0, Lׅ/x6;->G:Landroid/window/OnBackInvokedDispatcher;

    .line 36
    .line 37
    invoke-static {v0, p0}, Lׅ/q6;->B(Ljava/lang/Object;Lׅ/x6;)Landroid/window/OnBackInvokedCallback;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lׅ/x6;->I:Landroid/window/OnBackInvokedCallback;

    .line 42
    .line 43
    return-void

    .line 44
    :cond_3
    if-nez v1, :cond_4

    .line 45
    .line 46
    iget-object v0, p0, Lׅ/x6;->I:Landroid/window/OnBackInvokedCallback;

    .line 47
    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    iget-object v1, p0, Lׅ/x6;->G:Landroid/window/OnBackInvokedDispatcher;

    .line 51
    .line 52
    invoke-static {v1, v0}, Lׅ/q6;->А(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    iput-object v0, p0, Lׅ/x6;->I:Landroid/window/OnBackInvokedCallback;

    .line 57
    .line 58
    :cond_4
    return-void
.end method

.method public final onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 8

    .line 1
    iget-object p1, p0, Lׅ/x6;->F:Lׅ/o8;

    const/4 v1, 0x0

    if-nez p1, :cond_1

    .line 2
    sget-object p1, Lׅ/xa1;->y:[I

    iget-object v0, p0, Lׅ/x6;->y:Landroid/content/Context;

    invoke-virtual {v0, p1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/16 v2, 0x5a

    .line 3
    invoke-virtual {p1, v2}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 4
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    if-nez v2, :cond_0

    .line 5
    new-instance p1, Lׅ/o8;

    invoke-direct {p1}, Lׅ/o8;-><init>()V

    iput-object p1, p0, Lׅ/x6;->F:Lׅ/o8;

    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    invoke-virtual {p1, v2}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p1

    .line 8
    invoke-virtual {p1, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lׅ/o8;

    iput-object p1, p0, Lׅ/x6;->F:Lׅ/o8;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Failed to instantiate custom view inflater "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ". Falling back to default."

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "AppCompatDelegate"

    invoke-static {v2, v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 10
    new-instance p1, Lׅ/o8;

    invoke-direct {p1}, Lׅ/o8;-><init>()V

    iput-object p1, p0, Lׅ/x6;->F:Lׅ/o8;

    .line 11
    :cond_1
    :goto_0
    iget-object p1, p0, Lׅ/x6;->F:Lׅ/o8;

    .line 12
    sget v0, Lׅ/p62;->В:I

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    sget-object v0, Lׅ/xa1;->о:[I

    const/4 v5, 0x0

    invoke-virtual {p3, p4, v0, v5, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v0

    const/4 v2, 0x4

    .line 15
    invoke-virtual {v0, v2, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    if-eqz v3, :cond_2

    .line 16
    const-string v4, "AppCompatViewInflater"

    const-string v6, "app:theme is now deprecated. Please move to using android:theme instead."

    invoke-static {v4, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    :cond_2
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz v3, :cond_4

    .line 18
    instance-of v0, p3, Lׅ/wp;

    if-eqz v0, :cond_3

    move-object v0, p3

    check-cast v0, Lׅ/wp;

    .line 19
    iget v0, v0, Lׅ/wp;->В:I

    if-eq v0, v3, :cond_4

    .line 20
    :cond_3
    new-instance v0, Lׅ/wp;

    invoke-direct {v0, p3, v3}, Lׅ/wp;-><init>(Landroid/content/Context;I)V

    goto :goto_1

    :cond_4
    move-object v0, p3

    .line 21
    :goto_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v3

    const/4 v4, 0x3

    const/4 v6, 0x1

    const/4 v7, -0x1

    sparse-switch v3, :sswitch_data_0

    :goto_2
    const/4 v2, -0x1

    goto/16 :goto_3

    :sswitch_0
    const-string v2, "Button"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_2

    :cond_5
    const/16 v2, 0xd

    goto/16 :goto_3

    :sswitch_1
    const-string v2, "EditText"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_2

    :cond_6
    const/16 v2, 0xc

    goto/16 :goto_3

    :sswitch_2
    const-string v2, "CheckBox"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_2

    :cond_7
    const/16 v2, 0xb

    goto/16 :goto_3

    :sswitch_3
    const-string v2, "AutoCompleteTextView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    goto :goto_2

    :cond_8
    const/16 v2, 0xa

    goto/16 :goto_3

    :sswitch_4
    const-string v2, "ImageView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    goto :goto_2

    :cond_9
    const/16 v2, 0x9

    goto/16 :goto_3

    :sswitch_5
    const-string v2, "ToggleButton"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_a

    goto :goto_2

    :cond_a
    const/16 v2, 0x8

    goto :goto_3

    :sswitch_6
    const-string v2, "RadioButton"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b

    goto :goto_2

    :cond_b
    const/4 v2, 0x7

    goto :goto_3

    :sswitch_7
    const-string v2, "Spinner"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_c

    goto :goto_2

    :cond_c
    const/4 v2, 0x6

    goto :goto_3

    :sswitch_8
    const-string v2, "SeekBar"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    goto :goto_2

    :cond_d
    const/4 v2, 0x5

    goto :goto_3

    :sswitch_9
    const-string v3, "ImageButton"

    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_12

    goto :goto_2

    :sswitch_a
    const-string v2, "TextView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_e

    goto/16 :goto_2

    :cond_e
    const/4 v2, 0x3

    goto :goto_3

    :sswitch_b
    const-string v2, "MultiAutoCompleteTextView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_f

    goto/16 :goto_2

    :cond_f
    const/4 v2, 0x2

    goto :goto_3

    :sswitch_c
    const-string v2, "CheckedTextView"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    goto/16 :goto_2

    :cond_10
    const/4 v2, 0x1

    goto :goto_3

    :sswitch_d
    const-string v2, "RatingBar"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_11

    goto/16 :goto_2

    :cond_11
    const/4 v2, 0x0

    :cond_12
    :goto_3
    packed-switch v2, :pswitch_data_0

    move-object v2, v1

    goto :goto_4

    .line 22
    :pswitch_0
    invoke-virtual {p1, v0, p4}, Lׅ/o8;->B(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/f6;

    move-result-object v2

    goto :goto_4

    .line 23
    :pswitch_1
    new-instance v2, Lׅ/c7;

    .line 24
    invoke-direct {v2, v0, p4}, Lׅ/c7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_4

    .line 25
    :pswitch_2
    invoke-virtual {p1, v0, p4}, Lׅ/o8;->А(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/g6;

    move-result-object v2

    goto :goto_4

    .line 26
    :pswitch_3
    invoke-virtual {p1, v0, p4}, Lׅ/o8;->В(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/e6;

    move-result-object v2

    goto :goto_4

    .line 27
    :pswitch_4
    new-instance v2, Lׅ/f7;

    .line 28
    invoke-direct {v2, v0, p4, v5}, Lׅ/f7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    goto :goto_4

    .line 29
    :pswitch_5
    new-instance v2, Lׅ/m8;

    invoke-direct {v2, v0, p4}, Lׅ/m8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_4

    .line 30
    :pswitch_6
    invoke-virtual {p1, v0, p4}, Lׅ/o8;->A(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/j7;

    move-result-object v2

    goto :goto_4

    .line 31
    :pswitch_7
    new-instance v2, Landroidx/appcompat/widget/B;

    invoke-direct {v2, v0, p4}, Landroidx/appcompat/widget/B;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_4

    .line 32
    :pswitch_8
    new-instance v2, Lׅ/m7;

    invoke-direct {v2, v0, p4}, Lׅ/m7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_4

    .line 33
    :pswitch_9
    new-instance v2, Lׅ/d7;

    const v3, 0x7f010041

    .line 34
    invoke-direct {v2, v0, p4, v3}, Lׅ/d7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    goto :goto_4

    .line 35
    :pswitch_a
    invoke-virtual {p1, v0, p4}, Lׅ/o8;->х(Landroid/content/Context;Landroid/util/AttributeSet;)Lׅ/g8;

    move-result-object v2

    goto :goto_4

    .line 36
    :pswitch_b
    new-instance v2, Lׅ/g7;

    invoke-direct {v2, v0, p4}, Lׅ/g7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_4

    .line 37
    :pswitch_c
    new-instance v2, Lׅ/h6;

    invoke-direct {v2, v0, p4}, Lׅ/h6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    goto :goto_4

    .line 38
    :pswitch_d
    new-instance v2, Lׅ/k7;

    invoke-direct {v2, v0, p4}, Lׅ/k7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    :goto_4
    if-nez v2, :cond_17

    if-eq p3, v0, :cond_17

    .line 39
    iget-object p3, p1, Lׅ/o8;->В:[Ljava/lang/Object;

    const-string v2, "view"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_13

    .line 40
    const-string p2, "class"

    invoke-interface {p4, v1, p2}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 41
    :cond_13
    :try_start_1
    aput-object v0, p3, v5

    .line 42
    aput-object p4, p3, v6

    const/16 v2, 0x2e

    .line 43
    invoke-virtual {p2, v2}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    if-ne v7, v2, :cond_16

    const/4 v2, 0x0

    .line 44
    :goto_5
    sget-object v3, Lׅ/o8;->X:[Ljava/lang/String;

    if-ge v2, v4, :cond_15

    .line 45
    aget-object v3, v3, v2

    invoke-virtual {p1, v0, p2, v3}, Lׅ/o8;->Х(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v3, :cond_14

    .line 46
    aput-object v1, p3, v5

    .line 47
    aput-object v1, p3, v6

    move-object v1, v3

    goto :goto_7

    :cond_14
    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :catchall_1
    move-exception v0

    move-object p1, v0

    goto :goto_6

    .line 48
    :cond_15
    aput-object v1, p3, v5

    .line 49
    aput-object v1, p3, v6

    goto :goto_7

    .line 50
    :cond_16
    :try_start_2
    invoke-virtual {p1, v0, p2, v1}, Lׅ/o8;->Х(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 51
    aput-object v1, p3, v5

    .line 52
    aput-object v1, p3, v6

    move-object v1, p1

    goto :goto_7

    .line 53
    :goto_6
    aput-object v1, p3, v5

    .line 54
    aput-object v1, p3, v6

    .line 55
    throw p1

    .line 56
    :catch_0
    aput-object v1, p3, v5

    .line 57
    aput-object v1, p3, v6

    goto :goto_7

    :cond_17
    move-object v1, v2

    :goto_7
    if-eqz v1, :cond_1f

    .line 58
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    .line 59
    instance-of p2, p1, Landroid/content/ContextWrapper;

    if-eqz p2, :cond_1a

    invoke-virtual {v1}, Landroid/view/View;->hasOnClickListeners()Z

    move-result p2

    if-nez p2, :cond_18

    goto :goto_8

    .line 60
    :cond_18
    sget-object p2, Lׅ/o8;->А:[I

    invoke-virtual {p1, p4, p2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 61
    invoke-virtual {p1, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_19

    .line 62
    new-instance p3, Lׅ/n8;

    invoke-direct {p3, v1, p2}, Lׅ/n8;-><init>(Landroid/view/View;Ljava/lang/String;)V

    invoke-virtual {v1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    :cond_19
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 64
    :cond_1a
    :goto_8
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1c

    if-le p1, v6, :cond_1b

    goto :goto_9

    .line 65
    :cond_1b
    sget-object p1, Lׅ/o8;->A:[I

    invoke-virtual {v0, p4, p1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 66
    invoke-virtual {p1, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    const-class v4, Ljava/lang/Boolean;

    if-eqz p2, :cond_1c

    .line 67
    invoke-virtual {p1, v5, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    sget-object p3, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 68
    new-instance v2, Lׅ/g72;

    const v3, 0x7f0d07ef

    const/4 v7, 0x2

    .line 69
    invoke-direct/range {v2 .. v7}, Lׅ/g72;-><init>(ILjava/lang/Class;III)V

    .line 70
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {v2, v1, p2}, Lׅ/dz1;->A(Landroid/view/View;Ljava/lang/Object;)V

    .line 71
    :cond_1c
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 72
    sget-object p1, Lׅ/o8;->х:[I

    invoke-virtual {v0, p4, p1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 73
    invoke-virtual {p1, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_1d

    .line 74
    invoke-virtual {p1, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {v1, p2}, Lׅ/t72;->O(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 75
    :cond_1d
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 76
    sget-object p1, Lׅ/o8;->Х:[I

    invoke-virtual {v0, p4, p1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 77
    invoke-virtual {p1, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_1e

    .line 78
    invoke-virtual {p1, v5, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    .line 79
    sget-object p3, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 80
    new-instance v2, Lׅ/g72;

    const v3, 0x7f0d07f5

    const/4 v7, 0x0

    .line 81
    invoke-direct/range {v2 .. v7}, Lׅ/g72;-><init>(ILjava/lang/Class;III)V

    .line 82
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    invoke-virtual {v2, v1, p2}, Lׅ/dz1;->A(Landroid/view/View;Ljava/lang/Object;)V

    .line 83
    :cond_1e
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    :cond_1f
    :goto_9
    return-object v1

    :sswitch_data_0
    .sparse-switch
        -0x7404ceea -> :sswitch_d
        -0x56c015e7 -> :sswitch_c
        -0x503aa7ad -> :sswitch_b
        -0x37f7066e -> :sswitch_a
        -0x37e04bb3 -> :sswitch_9
        -0x274065a5 -> :sswitch_8
        -0x1440b607 -> :sswitch_7
        0x2e46a6ed -> :sswitch_6
        0x2fa453c6 -> :sswitch_5
        0x431b5280 -> :sswitch_4
        0x5445f9ba -> :sswitch_3
        0x5f7507c3 -> :sswitch_2
        0x63577677 -> :sswitch_1
        0x77471352 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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

.method public final onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    .line 84
    invoke-virtual {p0, v0, p1, p2, p3}, Lׅ/x6;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final p(Lׅ/w6;Landroid/view/KeyEvent;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-boolean v2, v1, Lׅ/w6;->Н:Z

    .line 6
    .line 7
    iget v3, v1, Lׅ/w6;->В:I

    .line 8
    .line 9
    if-nez v2, :cond_14

    .line 10
    .line 11
    iget-boolean v2, v0, Lׅ/x6;->l:Z

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto/16 :goto_4

    .line 16
    .line 17
    :cond_0
    iget-object v2, v0, Lׅ/x6;->y:Landroid/content/Context;

    .line 18
    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iget v4, v4, Landroid/content/res/Configuration;->screenLayout:I

    .line 30
    .line 31
    and-int/lit8 v4, v4, 0xf

    .line 32
    .line 33
    const/4 v5, 0x4

    .line 34
    if-ne v4, v5, :cond_1

    .line 35
    .line 36
    goto/16 :goto_4

    .line 37
    .line 38
    :cond_1
    iget-object v4, v0, Lׅ/x6;->K:Landroid/view/Window;

    .line 39
    .line 40
    invoke-virtual {v4}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const/4 v5, 0x1

    .line 45
    if-eqz v4, :cond_2

    .line 46
    .line 47
    iget-object v6, v1, Lׅ/w6;->x:Lׅ/ot0;

    .line 48
    .line 49
    invoke-interface {v4, v3, v6}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-nez v4, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0, v1, v5}, Lׅ/x6;->x(Lׅ/w6;Z)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    const-string v4, "window"

    .line 60
    .line 61
    invoke-virtual {v2, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, Landroid/view/WindowManager;

    .line 66
    .line 67
    if-nez v4, :cond_3

    .line 68
    .line 69
    goto/16 :goto_4

    .line 70
    .line 71
    :cond_3
    invoke-virtual/range {p0 .. p2}, Lׅ/x6;->O(Lׅ/w6;Landroid/view/KeyEvent;)Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    if-nez v6, :cond_4

    .line 76
    .line 77
    goto/16 :goto_4

    .line 78
    .line 79
    :cond_4
    iget-object v6, v1, Lׅ/w6;->х:Lׅ/v6;

    .line 80
    .line 81
    const/4 v7, 0x0

    .line 82
    const/4 v8, -0x2

    .line 83
    if-eqz v6, :cond_6

    .line 84
    .line 85
    iget-boolean v9, v1, Lׅ/w6;->H:Z

    .line 86
    .line 87
    if-eqz v9, :cond_5

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_5
    iget-object v2, v1, Lׅ/w6;->X:Landroid/view/View;

    .line 91
    .line 92
    if-eqz v2, :cond_d

    .line 93
    .line 94
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-eqz v2, :cond_d

    .line 99
    .line 100
    iget v2, v2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 101
    .line 102
    const/4 v6, -0x1

    .line 103
    if-ne v2, v6, :cond_d

    .line 104
    .line 105
    const/4 v10, -0x1

    .line 106
    goto/16 :goto_3

    .line 107
    .line 108
    :cond_6
    :goto_0
    if-nez v6, :cond_9

    .line 109
    .line 110
    invoke-virtual {v0}, Lׅ/x6;->Р()V

    .line 111
    .line 112
    .line 113
    new-instance v6, Landroid/util/TypedValue;

    .line 114
    .line 115
    invoke-direct {v6}, Landroid/util/TypedValue;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    invoke-virtual {v9}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    invoke-virtual {v2}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    invoke-virtual {v9, v10}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 131
    .line 132
    .line 133
    const v10, 0x7f010887

    .line 134
    .line 135
    .line 136
    invoke-virtual {v9, v10, v6, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 137
    .line 138
    .line 139
    iget v10, v6, Landroid/util/TypedValue;->resourceId:I

    .line 140
    .line 141
    if-eqz v10, :cond_7

    .line 142
    .line 143
    invoke-virtual {v9, v10, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 144
    .line 145
    .line 146
    :cond_7
    const v10, 0x7f010051

    .line 147
    .line 148
    .line 149
    invoke-virtual {v9, v10, v6, v5}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 150
    .line 151
    .line 152
    iget v6, v6, Landroid/util/TypedValue;->resourceId:I

    .line 153
    .line 154
    if-eqz v6, :cond_8

    .line 155
    .line 156
    invoke-virtual {v9, v6, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 157
    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_8
    const v6, 0x7f0e0863

    .line 161
    .line 162
    .line 163
    invoke-virtual {v9, v6, v5}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 164
    .line 165
    .line 166
    :goto_1
    new-instance v6, Lׅ/wp;

    .line 167
    .line 168
    invoke-direct {v6, v2, v7}, Lׅ/wp;-><init>(Landroid/content/Context;I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v6}, Lׅ/wp;->getTheme()Landroid/content/res/Resources$Theme;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-virtual {v2, v9}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 176
    .line 177
    .line 178
    iput-object v6, v1, Lׅ/w6;->у:Lׅ/wp;

    .line 179
    .line 180
    sget-object v2, Lׅ/xa1;->y:[I

    .line 181
    .line 182
    invoke-virtual {v6, v2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    const/16 v6, 0x30

    .line 187
    .line 188
    invoke-virtual {v2, v6, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    iput v6, v1, Lׅ/w6;->B:I

    .line 193
    .line 194
    invoke-virtual {v2, v5, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    iput v6, v1, Lׅ/w6;->A:I

    .line 199
    .line 200
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 201
    .line 202
    .line 203
    new-instance v2, Lׅ/v6;

    .line 204
    .line 205
    iget-object v6, v1, Lׅ/w6;->у:Lׅ/wp;

    .line 206
    .line 207
    invoke-direct {v2, v0, v6}, Lׅ/v6;-><init>(Lׅ/x6;Lׅ/wp;)V

    .line 208
    .line 209
    .line 210
    iput-object v2, v1, Lׅ/w6;->х:Lׅ/v6;

    .line 211
    .line 212
    const/16 v2, 0x51

    .line 213
    .line 214
    iput v2, v1, Lׅ/w6;->А:I

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_9
    iget-boolean v2, v1, Lׅ/w6;->H:Z

    .line 218
    .line 219
    if-eqz v2, :cond_a

    .line 220
    .line 221
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    .line 222
    .line 223
    .line 224
    move-result v2

    .line 225
    if-lez v2, :cond_a

    .line 226
    .line 227
    iget-object v2, v1, Lׅ/w6;->х:Lׅ/v6;

    .line 228
    .line 229
    invoke-virtual {v2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 230
    .line 231
    .line 232
    :cond_a
    :goto_2
    iget-object v2, v1, Lׅ/w6;->X:Landroid/view/View;

    .line 233
    .line 234
    if-eqz v2, :cond_e

    .line 235
    .line 236
    iput-object v2, v1, Lׅ/w6;->Х:Landroid/view/View;

    .line 237
    .line 238
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    if-nez v2, :cond_b

    .line 243
    .line 244
    new-instance v2, Landroid/view/ViewGroup$LayoutParams;

    .line 245
    .line 246
    invoke-direct {v2, v8, v8}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 247
    .line 248
    .line 249
    :cond_b
    iget v6, v1, Lׅ/w6;->B:I

    .line 250
    .line 251
    iget-object v9, v1, Lׅ/w6;->х:Lׅ/v6;

    .line 252
    .line 253
    invoke-virtual {v9, v6}, Lׅ/v6;->setBackgroundResource(I)V

    .line 254
    .line 255
    .line 256
    iget-object v6, v1, Lׅ/w6;->Х:Landroid/view/View;

    .line 257
    .line 258
    invoke-virtual {v6}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    instance-of v9, v6, Landroid/view/ViewGroup;

    .line 263
    .line 264
    if-eqz v9, :cond_c

    .line 265
    .line 266
    check-cast v6, Landroid/view/ViewGroup;

    .line 267
    .line 268
    iget-object v9, v1, Lׅ/w6;->Х:Landroid/view/View;

    .line 269
    .line 270
    invoke-virtual {v6, v9}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 271
    .line 272
    .line 273
    :cond_c
    iget-object v6, v1, Lׅ/w6;->х:Lׅ/v6;

    .line 274
    .line 275
    iget-object v9, v1, Lׅ/w6;->Х:Landroid/view/View;

    .line 276
    .line 277
    invoke-virtual {v6, v9, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 278
    .line 279
    .line 280
    iget-object v2, v1, Lׅ/w6;->Х:Landroid/view/View;

    .line 281
    .line 282
    invoke-virtual {v2}, Landroid/view/View;->hasFocus()Z

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    if-nez v2, :cond_d

    .line 287
    .line 288
    iget-object v2, v1, Lׅ/w6;->Х:Landroid/view/View;

    .line 289
    .line 290
    invoke-virtual {v2}, Landroid/view/View;->requestFocus()Z

    .line 291
    .line 292
    .line 293
    :cond_d
    const/4 v10, -0x2

    .line 294
    :goto_3
    iput-boolean v7, v1, Lׅ/w6;->K:Z

    .line 295
    .line 296
    new-instance v9, Landroid/view/WindowManager$LayoutParams;

    .line 297
    .line 298
    const/high16 v15, 0x820000

    .line 299
    .line 300
    const/16 v16, -0x3

    .line 301
    .line 302
    const/4 v11, -0x2

    .line 303
    const/4 v12, 0x0

    .line 304
    const/4 v13, 0x0

    .line 305
    const/16 v14, 0x3ea

    .line 306
    .line 307
    invoke-direct/range {v9 .. v16}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIIIII)V

    .line 308
    .line 309
    .line 310
    iget v2, v1, Lׅ/w6;->А:I

    .line 311
    .line 312
    iput v2, v9, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 313
    .line 314
    iget v2, v1, Lׅ/w6;->A:I

    .line 315
    .line 316
    iput v2, v9, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 317
    .line 318
    iget-object v2, v1, Lׅ/w6;->х:Lׅ/v6;

    .line 319
    .line 320
    invoke-interface {v4, v2, v9}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 321
    .line 322
    .line 323
    iput-boolean v5, v1, Lׅ/w6;->Н:Z

    .line 324
    .line 325
    if-nez v3, :cond_14

    .line 326
    .line 327
    invoke-virtual {v0}, Lׅ/x6;->o()V

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :cond_e
    iget-object v2, v1, Lׅ/w6;->x:Lׅ/ot0;

    .line 332
    .line 333
    if-nez v2, :cond_f

    .line 334
    .line 335
    iput-boolean v5, v1, Lׅ/w6;->H:Z

    .line 336
    .line 337
    return-void

    .line 338
    :cond_f
    iget-object v2, v0, Lׅ/x6;->P:Lׅ/l6;

    .line 339
    .line 340
    if-nez v2, :cond_10

    .line 341
    .line 342
    new-instance v2, Lׅ/l6;

    .line 343
    .line 344
    invoke-direct {v2, v0}, Lׅ/l6;-><init>(Lׅ/x6;)V

    .line 345
    .line 346
    .line 347
    iput-object v2, v0, Lׅ/x6;->P:Lׅ/l6;

    .line 348
    .line 349
    :cond_10
    iget-object v2, v0, Lׅ/x6;->P:Lׅ/l6;

    .line 350
    .line 351
    iget-object v3, v1, Lׅ/w6;->y:Lׅ/ll0;

    .line 352
    .line 353
    if-nez v3, :cond_11

    .line 354
    .line 355
    new-instance v3, Lׅ/ll0;

    .line 356
    .line 357
    iget-object v4, v1, Lׅ/w6;->у:Lׅ/wp;

    .line 358
    .line 359
    invoke-direct {v3, v4}, Lׅ/ll0;-><init>(Landroid/content/ContextWrapper;)V

    .line 360
    .line 361
    .line 362
    iput-object v3, v1, Lׅ/w6;->y:Lׅ/ll0;

    .line 363
    .line 364
    iput-object v2, v3, Lׅ/ll0;->x:Lׅ/fu0;

    .line 365
    .line 366
    iget-object v2, v1, Lׅ/w6;->x:Lׅ/ot0;

    .line 367
    .line 368
    iget-object v4, v2, Lׅ/ot0;->B:Landroid/content/Context;

    .line 369
    .line 370
    invoke-virtual {v2, v3, v4}, Lׅ/ot0;->B(Lׅ/gu0;Landroid/content/Context;)V

    .line 371
    .line 372
    .line 373
    :cond_11
    iget-object v2, v1, Lׅ/w6;->y:Lׅ/ll0;

    .line 374
    .line 375
    iget-object v1, v1, Lׅ/w6;->х:Lׅ/v6;

    .line 376
    .line 377
    iget-object v3, v2, Lׅ/ll0;->A:Landroid/view/LayoutInflater;

    .line 378
    .line 379
    const v4, 0x7f040010

    .line 380
    .line 381
    .line 382
    invoke-virtual {v3, v4, v1, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    if-nez v1, :cond_13

    .line 387
    .line 388
    iget-object v1, v2, Lׅ/ll0;->y:Lׅ/kl0;

    .line 389
    .line 390
    if-nez v1, :cond_12

    .line 391
    .line 392
    new-instance v1, Lׅ/kl0;

    .line 393
    .line 394
    invoke-direct {v1, v2}, Lׅ/kl0;-><init>(Lׅ/ll0;)V

    .line 395
    .line 396
    .line 397
    iput-object v1, v2, Lׅ/ll0;->y:Lׅ/kl0;

    .line 398
    .line 399
    :cond_12
    const/4 v1, 0x0

    .line 400
    throw v1

    .line 401
    :cond_13
    new-instance v1, Ljava/lang/ClassCastException;

    .line 402
    .line 403
    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    .line 404
    .line 405
    .line 406
    throw v1

    .line 407
    :cond_14
    :goto_4
    return-void
.end method

.method public final x(Lׅ/w6;Z)V
    .locals 3

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget v0, p1, Lׅ/w6;->В:I

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lׅ/x6;->y:Landroid/content/Context;

    .line 6
    .line 7
    const-string v1, "window"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/view/WindowManager;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-boolean v2, p1, Lׅ/w6;->Н:Z

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-object v2, p1, Lׅ/w6;->х:Lׅ/v6;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-interface {v0, v2}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    if-eqz p2, :cond_1

    .line 30
    .line 31
    iget p2, p1, Lׅ/w6;->В:I

    .line 32
    .line 33
    invoke-virtual {p0, p2, p1, v1}, Lׅ/x6;->X(ILׅ/w6;Lׅ/ot0;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 p2, 0x0

    .line 37
    iput-boolean p2, p1, Lׅ/w6;->К:Z

    .line 38
    .line 39
    iput-boolean p2, p1, Lׅ/w6;->K:Z

    .line 40
    .line 41
    iput-boolean p2, p1, Lׅ/w6;->Н:Z

    .line 42
    .line 43
    iput-object v1, p1, Lׅ/w6;->Х:Landroid/view/View;

    .line 44
    .line 45
    const/4 p2, 0x1

    .line 46
    iput-boolean p2, p1, Lׅ/w6;->H:Z

    .line 47
    .line 48
    iget-object p2, p0, Lׅ/x6;->h:Lׅ/w6;

    .line 49
    .line 50
    if-ne p2, p1, :cond_2

    .line 51
    .line 52
    iput-object v1, p0, Lׅ/x6;->h:Lׅ/w6;

    .line 53
    .line 54
    :cond_2
    iget p1, p1, Lׅ/w6;->В:I

    .line 55
    .line 56
    if-nez p1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0}, Lׅ/x6;->o()V

    .line 59
    .line 60
    .line 61
    :cond_3
    return-void
.end method

.method public final y(Landroid/view/KeyEvent;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/x6;->x:Lׅ/z6;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/pi0;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Lׅ/fw1;->o(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {v0, p1}, Lׅ/qq0;->H(Landroid/view/View;Landroid/view/KeyEvent;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    goto/16 :goto_4

    .line 29
    .line 30
    :cond_1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x0

    .line 35
    const/16 v3, 0x52

    .line 36
    .line 37
    if-ne v0, v3, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lׅ/x6;->H:Lׅ/r6;

    .line 40
    .line 41
    iget-object v4, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 42
    .line 43
    invoke-virtual {v4}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    :try_start_0
    iput-boolean v2, v0, Lׅ/r6;->X:Z

    .line 51
    .line 52
    invoke-interface {v4, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 53
    .line 54
    .line 55
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    iput-boolean v1, v0, Lׅ/r6;->X:Z

    .line 57
    .line 58
    if-eqz v4, :cond_2

    .line 59
    .line 60
    goto/16 :goto_4

    .line 61
    .line 62
    :catchall_0
    move-exception p1

    .line 63
    iput-boolean v1, v0, Lׅ/r6;->X:Z

    .line 64
    .line 65
    throw p1

    .line 66
    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    const/4 v5, 0x4

    .line 75
    if-nez v4, :cond_6

    .line 76
    .line 77
    if-eq v0, v5, :cond_4

    .line 78
    .line 79
    if-eq v0, v3, :cond_3

    .line 80
    .line 81
    goto/16 :goto_5

    .line 82
    .line 83
    :cond_3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_f

    .line 88
    .line 89
    invoke-virtual {p0, v1}, Lׅ/x6;->H(I)Lׅ/w6;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-boolean v1, v0, Lׅ/w6;->Н:Z

    .line 94
    .line 95
    if-nez v1, :cond_f

    .line 96
    .line 97
    invoke-virtual {p0, v0, p1}, Lׅ/x6;->O(Lׅ/w6;Landroid/view/KeyEvent;)Z

    .line 98
    .line 99
    .line 100
    return v2

    .line 101
    :cond_4
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getFlags()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    and-int/lit16 p1, p1, 0x80

    .line 106
    .line 107
    if-eqz p1, :cond_5

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_5
    const/4 v2, 0x0

    .line 111
    :goto_0
    iput-boolean v2, p0, Lׅ/x6;->i:Z

    .line 112
    .line 113
    return v1

    .line 114
    :cond_6
    if-eq v0, v5, :cond_e

    .line 115
    .line 116
    if-eq v0, v3, :cond_7

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_7
    iget-object v0, p0, Lׅ/x6;->р:Lׅ/lu;

    .line 120
    .line 121
    if-eqz v0, :cond_8

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_8
    invoke-virtual {p0, v1}, Lׅ/x6;->H(I)Lׅ/w6;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-boolean v3, v0, Lׅ/w6;->Н:Z

    .line 129
    .line 130
    if-nez v3, :cond_c

    .line 131
    .line 132
    iget-boolean v4, v0, Lׅ/w6;->K:Z

    .line 133
    .line 134
    if-eqz v4, :cond_9

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_9
    iget-boolean v3, v0, Lׅ/w6;->К:Z

    .line 138
    .line 139
    if-eqz v3, :cond_b

    .line 140
    .line 141
    iget-boolean v3, v0, Lׅ/w6;->Р:Z

    .line 142
    .line 143
    if-eqz v3, :cond_a

    .line 144
    .line 145
    iput-boolean v1, v0, Lׅ/w6;->К:Z

    .line 146
    .line 147
    invoke-virtual {p0, v0, p1}, Lׅ/x6;->O(Lׅ/w6;Landroid/view/KeyEvent;)Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    goto :goto_1

    .line 152
    :cond_a
    const/4 v3, 0x1

    .line 153
    :goto_1
    if-eqz v3, :cond_b

    .line 154
    .line 155
    invoke-virtual {p0, v0, p1}, Lׅ/x6;->p(Lׅ/w6;Landroid/view/KeyEvent;)V

    .line 156
    .line 157
    .line 158
    const/4 v3, 0x1

    .line 159
    goto :goto_3

    .line 160
    :cond_b
    const/4 v3, 0x0

    .line 161
    goto :goto_3

    .line 162
    :cond_c
    :goto_2
    invoke-virtual {p0, v0, v2}, Lׅ/x6;->x(Lׅ/w6;Z)V

    .line 163
    .line 164
    .line 165
    :goto_3
    if-eqz v3, :cond_f

    .line 166
    .line 167
    iget-object p1, p0, Lׅ/x6;->y:Landroid/content/Context;

    .line 168
    .line 169
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    const-string v0, "audio"

    .line 174
    .line 175
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    check-cast p1, Landroid/media/AudioManager;

    .line 180
    .line 181
    if-eqz p1, :cond_d

    .line 182
    .line 183
    invoke-virtual {p1, v1}, Landroid/media/AudioManager;->playSoundEffect(I)V

    .line 184
    .line 185
    .line 186
    return v2

    .line 187
    :cond_d
    const-string p1, "AppCompatDelegate"

    .line 188
    .line 189
    const-string v0, "Couldn\'t get audio manager"

    .line 190
    .line 191
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 192
    .line 193
    .line 194
    return v2

    .line 195
    :cond_e
    invoke-virtual {p0}, Lׅ/x6;->р()Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-eqz p1, :cond_10

    .line 200
    .line 201
    :cond_f
    :goto_4
    return v2

    .line 202
    :cond_10
    :goto_5
    return v1
.end method

.method public final А(I)Z
    .locals 5

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/16 v1, 0x6d

    .line 4
    .line 5
    const/16 v2, 0x6c

    .line 6
    .line 7
    const-string v3, "AppCompatDelegate"

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    const-string p1, "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature."

    .line 12
    .line 13
    invoke-static {v3, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    const/16 p1, 0x6c

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/16 v0, 0x9

    .line 20
    .line 21
    if-ne p1, v0, :cond_1

    .line 22
    .line 23
    const-string p1, "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature."

    .line 24
    .line 25
    invoke-static {v3, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    const/16 p1, 0x6d

    .line 29
    .line 30
    :cond_1
    :goto_0
    iget-boolean v0, p0, Lׅ/x6;->f:Z

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    if-ne p1, v2, :cond_2

    .line 36
    .line 37
    return v3

    .line 38
    :cond_2
    iget-boolean v0, p0, Lׅ/x6;->a:Z

    .line 39
    .line 40
    const/4 v4, 0x1

    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    if-ne p1, v4, :cond_3

    .line 44
    .line 45
    iput-boolean v3, p0, Lׅ/x6;->a:Z

    .line 46
    .line 47
    :cond_3
    if-eq p1, v4, :cond_9

    .line 48
    .line 49
    const/4 v0, 0x2

    .line 50
    if-eq p1, v0, :cond_8

    .line 51
    .line 52
    const/4 v0, 0x5

    .line 53
    if-eq p1, v0, :cond_7

    .line 54
    .line 55
    const/16 v0, 0xa

    .line 56
    .line 57
    if-eq p1, v0, :cond_6

    .line 58
    .line 59
    if-eq p1, v2, :cond_5

    .line 60
    .line 61
    if-eq p1, v1, :cond_4

    .line 62
    .line 63
    iget-object v0, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 64
    .line 65
    invoke-virtual {v0, p1}, Landroid/view/Window;->requestFeature(I)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    return p1

    .line 70
    :cond_4
    invoke-virtual {p0}, Lׅ/x6;->о()V

    .line 71
    .line 72
    .line 73
    iput-boolean v4, p0, Lׅ/x6;->b:Z

    .line 74
    .line 75
    return v4

    .line 76
    :cond_5
    invoke-virtual {p0}, Lׅ/x6;->о()V

    .line 77
    .line 78
    .line 79
    iput-boolean v4, p0, Lׅ/x6;->a:Z

    .line 80
    .line 81
    return v4

    .line 82
    :cond_6
    invoke-virtual {p0}, Lׅ/x6;->о()V

    .line 83
    .line 84
    .line 85
    iput-boolean v4, p0, Lׅ/x6;->d:Z

    .line 86
    .line 87
    return v4

    .line 88
    :cond_7
    invoke-virtual {p0}, Lׅ/x6;->о()V

    .line 89
    .line 90
    .line 91
    return v4

    .line 92
    :cond_8
    invoke-virtual {p0}, Lׅ/x6;->о()V

    .line 93
    .line 94
    .line 95
    return v4

    .line 96
    :cond_9
    invoke-virtual {p0}, Lׅ/x6;->о()V

    .line 97
    .line 98
    .line 99
    iput-boolean v4, p0, Lׅ/x6;->f:Z

    .line 100
    .line 101
    return v4
.end method

.method public final В()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/x6;->j:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, v1}, Lׅ/x6;->A(Z)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lׅ/x6;->K()V

    .line 9
    .line 10
    .line 11
    new-instance v1, Landroid/content/res/Configuration;

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/x6;->y:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v1, v2}, Landroid/content/res/Configuration;-><init>(Landroid/content/res/Configuration;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lׅ/x6;->m:Landroid/content/res/Configuration;

    .line 27
    .line 28
    iput-boolean v0, p0, Lׅ/x6;->k:Z

    .line 29
    .line 30
    return-void
.end method

.method public final К()V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lׅ/x6;->C:Z

    .line 2
    .line 3
    if-nez v0, :cond_1b

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/x6;->y:Landroid/content/Context;

    .line 6
    .line 7
    sget-object v1, Lׅ/xa1;->y:[I

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-eqz v4, :cond_1a

    .line 19
    .line 20
    const/4 v4, 0x3

    .line 21
    const/4 v5, 0x0

    .line 22
    invoke-virtual {v2, v4, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    const/4 v6, 0x1

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, v6}, Lׅ/x6;->А(I)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v2, v3, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    const/16 v3, 0x6c

    .line 40
    .line 41
    invoke-virtual {p0, v3}, Lׅ/x6;->А(I)Z

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    const/4 v3, 0x4

    .line 45
    invoke-virtual {v2, v3, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    const/16 v3, 0x6d

    .line 52
    .line 53
    invoke-virtual {p0, v3}, Lׅ/x6;->А(I)Z

    .line 54
    .line 55
    .line 56
    :cond_2
    const/4 v3, 0x5

    .line 57
    invoke-virtual {v2, v3, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    const/16 v4, 0xa

    .line 62
    .line 63
    if-eqz v3, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0, v4}, Lׅ/x6;->А(I)Z

    .line 66
    .line 67
    .line 68
    :cond_3
    invoke-virtual {v2, v5, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    iput-boolean v3, p0, Lׅ/x6;->e:Z

    .line 73
    .line 74
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lׅ/x6;->K()V

    .line 78
    .line 79
    .line 80
    iget-object v2, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 81
    .line 82
    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 83
    .line 84
    .line 85
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    iget-boolean v3, p0, Lׅ/x6;->f:Z

    .line 90
    .line 91
    const/4 v7, 0x0

    .line 92
    if-nez v3, :cond_8

    .line 93
    .line 94
    iget-boolean v3, p0, Lׅ/x6;->e:Z

    .line 95
    .line 96
    if-eqz v3, :cond_4

    .line 97
    .line 98
    const v3, 0x7f04000f

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v3, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    check-cast v2, Landroid/view/ViewGroup;

    .line 106
    .line 107
    iput-boolean v5, p0, Lׅ/x6;->b:Z

    .line 108
    .line 109
    iput-boolean v5, p0, Lׅ/x6;->a:Z

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    iget-boolean v2, p0, Lׅ/x6;->a:Z

    .line 113
    .line 114
    if-eqz v2, :cond_7

    .line 115
    .line 116
    new-instance v1, Landroid/util/TypedValue;

    .line 117
    .line 118
    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    const v3, 0x7f01088e

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2, v3, v1, v6}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 129
    .line 130
    .line 131
    iget v2, v1, Landroid/util/TypedValue;->resourceId:I

    .line 132
    .line 133
    if-eqz v2, :cond_5

    .line 134
    .line 135
    new-instance v2, Lׅ/wp;

    .line 136
    .line 137
    iget v1, v1, Landroid/util/TypedValue;->resourceId:I

    .line 138
    .line 139
    invoke-direct {v2, v0, v1}, Lׅ/wp;-><init>(Landroid/content/Context;I)V

    .line 140
    .line 141
    .line 142
    move-object v0, v2

    .line 143
    :cond_5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    const v1, 0x7f04001a

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v1, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Landroid/view/ViewGroup;

    .line 155
    .line 156
    const v1, 0x7f0d01f6

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    if-nez v0, :cond_6

    .line 164
    .line 165
    iget-object v0, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 166
    .line 167
    invoke-virtual {v0}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 168
    .line 169
    .line 170
    throw v7

    .line 171
    :cond_6
    new-instance v0, Ljava/lang/ClassCastException;

    .line 172
    .line 173
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 174
    .line 175
    .line 176
    throw v0

    .line 177
    :cond_7
    move-object v2, v7

    .line 178
    goto :goto_1

    .line 179
    :cond_8
    iget-boolean v3, p0, Lׅ/x6;->d:Z

    .line 180
    .line 181
    if-eqz v3, :cond_9

    .line 182
    .line 183
    const v3, 0x7f040019

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, v3, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    check-cast v2, Landroid/view/ViewGroup;

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_9
    const v3, 0x7f040018

    .line 194
    .line 195
    .line 196
    invoke-virtual {v2, v3, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    check-cast v2, Landroid/view/ViewGroup;

    .line 201
    .line 202
    :goto_1
    if-eqz v2, :cond_19

    .line 203
    .line 204
    new-instance v3, Lׅ/l6;

    .line 205
    .line 206
    invoke-direct {v3, p0}, Lׅ/l6;-><init>(Lׅ/x6;)V

    .line 207
    .line 208
    .line 209
    sget-object v8, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 210
    .line 211
    invoke-static {v2, v3}, Lׅ/k72;->K(Landroid/view/View;Lׅ/mz0;)V

    .line 212
    .line 213
    .line 214
    const v3, 0x7f0d001d

    .line 215
    .line 216
    .line 217
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    check-cast v3, Landroid/widget/TextView;

    .line 222
    .line 223
    iput-object v3, p0, Lׅ/x6;->c:Landroid/widget/TextView;

    .line 224
    .line 225
    sget-boolean v3, Lׅ/s82;->В:Z

    .line 226
    .line 227
    const-string v3, "Could not invoke makeOptionalFitsSystemWindows"

    .line 228
    .line 229
    const-string v8, "ViewUtils"

    .line 230
    .line 231
    :try_start_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    move-result-object v9

    .line 235
    const-string v10, "makeOptionalFitsSystemWindows"

    .line 236
    .line 237
    invoke-virtual {v9, v10, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 238
    .line 239
    .line 240
    move-result-object v9

    .line 241
    invoke-virtual {v9}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    .line 242
    .line 243
    .line 244
    move-result v10

    .line 245
    if-nez v10, :cond_a

    .line 246
    .line 247
    invoke-virtual {v9, v6}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 248
    .line 249
    .line 250
    goto :goto_2

    .line 251
    :catch_0
    move-exception v9

    .line 252
    goto :goto_3

    .line 253
    :catch_1
    move-exception v9

    .line 254
    goto :goto_4

    .line 255
    :cond_a
    :goto_2
    invoke-virtual {v9, v2, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 256
    .line 257
    .line 258
    goto :goto_5

    .line 259
    :goto_3
    invoke-static {v8, v3, v9}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 260
    .line 261
    .line 262
    goto :goto_5

    .line 263
    :goto_4
    invoke-static {v8, v3, v9}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 264
    .line 265
    .line 266
    goto :goto_5

    .line 267
    :catch_2
    const-string v3, "Could not find method makeOptionalFitsSystemWindows. Oh well..."

    .line 268
    .line 269
    invoke-static {v8, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 270
    .line 271
    .line 272
    :goto_5
    const v3, 0x7f0d0003

    .line 273
    .line 274
    .line 275
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    check-cast v3, Landroidx/appcompat/widget/ContentFrameLayout;

    .line 280
    .line 281
    iget-object v8, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 282
    .line 283
    const v9, 0x1020002

    .line 284
    .line 285
    .line 286
    invoke-virtual {v8, v9}, Landroid/view/Window;->findViewById(I)Landroid/view/View;

    .line 287
    .line 288
    .line 289
    move-result-object v8

    .line 290
    check-cast v8, Landroid/view/ViewGroup;

    .line 291
    .line 292
    if-eqz v8, :cond_c

    .line 293
    .line 294
    :goto_6
    invoke-virtual {v8}, Landroid/view/ViewGroup;->getChildCount()I

    .line 295
    .line 296
    .line 297
    move-result v10

    .line 298
    if-lez v10, :cond_b

    .line 299
    .line 300
    invoke-virtual {v8, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 301
    .line 302
    .line 303
    move-result-object v10

    .line 304
    invoke-virtual {v8, v5}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v3, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 308
    .line 309
    .line 310
    goto :goto_6

    .line 311
    :cond_b
    const/4 v10, -0x1

    .line 312
    invoke-virtual {v8, v10}, Landroid/view/View;->setId(I)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v3, v9}, Landroid/view/View;->setId(I)V

    .line 316
    .line 317
    .line 318
    instance-of v10, v8, Landroid/widget/FrameLayout;

    .line 319
    .line 320
    if-eqz v10, :cond_c

    .line 321
    .line 322
    check-cast v8, Landroid/widget/FrameLayout;

    .line 323
    .line 324
    invoke-virtual {v8, v7}, Landroid/widget/FrameLayout;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 325
    .line 326
    .line 327
    :cond_c
    iget-object v7, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 328
    .line 329
    invoke-virtual {v7, v2}, Landroid/view/Window;->setContentView(Landroid/view/View;)V

    .line 330
    .line 331
    .line 332
    new-instance v7, Lׅ/l6;

    .line 333
    .line 334
    invoke-direct {v7, p0}, Lׅ/l6;-><init>(Lׅ/x6;)V

    .line 335
    .line 336
    .line 337
    iput-object v7, v3, Landroidx/appcompat/widget/ContentFrameLayout;->P:Lׅ/l6;

    .line 338
    .line 339
    iput-object v2, p0, Lׅ/x6;->С:Landroid/view/ViewGroup;

    .line 340
    .line 341
    iget-object v2, p0, Lׅ/x6;->Р:Ljava/lang/CharSequence;

    .line 342
    .line 343
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    if-nez v3, :cond_d

    .line 348
    .line 349
    iget-object v3, p0, Lׅ/x6;->c:Landroid/widget/TextView;

    .line 350
    .line 351
    if-eqz v3, :cond_d

    .line 352
    .line 353
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 354
    .line 355
    .line 356
    :cond_d
    iget-object v2, p0, Lׅ/x6;->С:Landroid/view/ViewGroup;

    .line 357
    .line 358
    invoke-virtual {v2, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 359
    .line 360
    .line 361
    move-result-object v2

    .line 362
    check-cast v2, Landroidx/appcompat/widget/ContentFrameLayout;

    .line 363
    .line 364
    iget-object v3, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 365
    .line 366
    invoke-virtual {v3}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    invoke-virtual {v3}, Landroid/view/View;->getPaddingLeft()I

    .line 371
    .line 372
    .line 373
    move-result v7

    .line 374
    invoke-virtual {v3}, Landroid/view/View;->getPaddingTop()I

    .line 375
    .line 376
    .line 377
    move-result v8

    .line 378
    invoke-virtual {v3}, Landroid/view/View;->getPaddingRight()I

    .line 379
    .line 380
    .line 381
    move-result v9

    .line 382
    invoke-virtual {v3}, Landroid/view/View;->getPaddingBottom()I

    .line 383
    .line 384
    .line 385
    move-result v3

    .line 386
    iget-object v10, v2, Landroidx/appcompat/widget/ContentFrameLayout;->Р:Landroid/graphics/Rect;

    .line 387
    .line 388
    invoke-virtual {v10, v7, v8, v9, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v2}, Landroid/view/View;->isLaidOut()Z

    .line 392
    .line 393
    .line 394
    move-result v3

    .line 395
    if-eqz v3, :cond_e

    .line 396
    .line 397
    invoke-virtual {v2}, Landroid/view/View;->requestLayout()V

    .line 398
    .line 399
    .line 400
    :cond_e
    invoke-virtual {v0, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    iget-object v1, v2, Landroidx/appcompat/widget/ContentFrameLayout;->B:Landroid/util/TypedValue;

    .line 405
    .line 406
    if-nez v1, :cond_f

    .line 407
    .line 408
    new-instance v1, Landroid/util/TypedValue;

    .line 409
    .line 410
    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    .line 411
    .line 412
    .line 413
    iput-object v1, v2, Landroidx/appcompat/widget/ContentFrameLayout;->B:Landroid/util/TypedValue;

    .line 414
    .line 415
    :cond_f
    iget-object v1, v2, Landroidx/appcompat/widget/ContentFrameLayout;->B:Landroid/util/TypedValue;

    .line 416
    .line 417
    invoke-virtual {v0, v4, v1}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 418
    .line 419
    .line 420
    iget-object v1, v2, Landroidx/appcompat/widget/ContentFrameLayout;->A:Landroid/util/TypedValue;

    .line 421
    .line 422
    if-nez v1, :cond_10

    .line 423
    .line 424
    new-instance v1, Landroid/util/TypedValue;

    .line 425
    .line 426
    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    .line 427
    .line 428
    .line 429
    iput-object v1, v2, Landroidx/appcompat/widget/ContentFrameLayout;->A:Landroid/util/TypedValue;

    .line 430
    .line 431
    :cond_10
    iget-object v1, v2, Landroidx/appcompat/widget/ContentFrameLayout;->A:Landroid/util/TypedValue;

    .line 432
    .line 433
    const/16 v3, 0xb

    .line 434
    .line 435
    invoke-virtual {v0, v3, v1}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 436
    .line 437
    .line 438
    const/4 v1, 0x6

    .line 439
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 440
    .line 441
    .line 442
    move-result v3

    .line 443
    if-eqz v3, :cond_12

    .line 444
    .line 445
    iget-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->x:Landroid/util/TypedValue;

    .line 446
    .line 447
    if-nez v3, :cond_11

    .line 448
    .line 449
    new-instance v3, Landroid/util/TypedValue;

    .line 450
    .line 451
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 452
    .line 453
    .line 454
    iput-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->x:Landroid/util/TypedValue;

    .line 455
    .line 456
    :cond_11
    iget-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->x:Landroid/util/TypedValue;

    .line 457
    .line 458
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 459
    .line 460
    .line 461
    :cond_12
    const/16 v1, 0x8

    .line 462
    .line 463
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 464
    .line 465
    .line 466
    move-result v3

    .line 467
    if-eqz v3, :cond_14

    .line 468
    .line 469
    iget-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->y:Landroid/util/TypedValue;

    .line 470
    .line 471
    if-nez v3, :cond_13

    .line 472
    .line 473
    new-instance v3, Landroid/util/TypedValue;

    .line 474
    .line 475
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 476
    .line 477
    .line 478
    iput-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->y:Landroid/util/TypedValue;

    .line 479
    .line 480
    :cond_13
    iget-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->y:Landroid/util/TypedValue;

    .line 481
    .line 482
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 483
    .line 484
    .line 485
    :cond_14
    const/16 v1, 0x9

    .line 486
    .line 487
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 488
    .line 489
    .line 490
    move-result v3

    .line 491
    if-eqz v3, :cond_16

    .line 492
    .line 493
    iget-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->K:Landroid/util/TypedValue;

    .line 494
    .line 495
    if-nez v3, :cond_15

    .line 496
    .line 497
    new-instance v3, Landroid/util/TypedValue;

    .line 498
    .line 499
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 500
    .line 501
    .line 502
    iput-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->K:Landroid/util/TypedValue;

    .line 503
    .line 504
    :cond_15
    iget-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->K:Landroid/util/TypedValue;

    .line 505
    .line 506
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 507
    .line 508
    .line 509
    :cond_16
    const/4 v1, 0x7

    .line 510
    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 511
    .line 512
    .line 513
    move-result v3

    .line 514
    if-eqz v3, :cond_18

    .line 515
    .line 516
    iget-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->H:Landroid/util/TypedValue;

    .line 517
    .line 518
    if-nez v3, :cond_17

    .line 519
    .line 520
    new-instance v3, Landroid/util/TypedValue;

    .line 521
    .line 522
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 523
    .line 524
    .line 525
    iput-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->H:Landroid/util/TypedValue;

    .line 526
    .line 527
    :cond_17
    iget-object v3, v2, Landroidx/appcompat/widget/ContentFrameLayout;->H:Landroid/util/TypedValue;

    .line 528
    .line 529
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getValue(ILandroid/util/TypedValue;)Z

    .line 530
    .line 531
    .line 532
    :cond_18
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v2}, Landroid/view/View;->requestLayout()V

    .line 536
    .line 537
    .line 538
    iput-boolean v6, p0, Lׅ/x6;->C:Z

    .line 539
    .line 540
    invoke-virtual {p0, v5}, Lׅ/x6;->H(I)Lׅ/w6;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    iget-boolean v1, p0, Lׅ/x6;->l:Z

    .line 545
    .line 546
    if-nez v1, :cond_1b

    .line 547
    .line 548
    iget-object v0, v0, Lׅ/w6;->x:Lׅ/ot0;

    .line 549
    .line 550
    if-nez v0, :cond_1b

    .line 551
    .line 552
    iget v0, p0, Lׅ/x6;->w:I

    .line 553
    .line 554
    or-int/lit16 v0, v0, 0x1000

    .line 555
    .line 556
    iput v0, p0, Lׅ/x6;->w:I

    .line 557
    .line 558
    iget-boolean v0, p0, Lׅ/x6;->v:Z

    .line 559
    .line 560
    if-nez v0, :cond_1b

    .line 561
    .line 562
    iget-object v0, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 563
    .line 564
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    sget-object v1, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 569
    .line 570
    iget-object v1, p0, Lׅ/x6;->z:Lׅ/k6;

    .line 571
    .line 572
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 573
    .line 574
    .line 575
    iput-boolean v6, p0, Lׅ/x6;->v:Z

    .line 576
    .line 577
    goto :goto_7

    .line 578
    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 579
    .line 580
    new-instance v1, Ljava/lang/StringBuilder;

    .line 581
    .line 582
    const-string v2, "AppCompat does not support the current theme features: { windowActionBar: "

    .line 583
    .line 584
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 585
    .line 586
    .line 587
    iget-boolean v2, p0, Lׅ/x6;->a:Z

    .line 588
    .line 589
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    .line 592
    const-string v2, ", windowActionBarOverlay: "

    .line 593
    .line 594
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 595
    .line 596
    .line 597
    iget-boolean v2, p0, Lׅ/x6;->b:Z

    .line 598
    .line 599
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 600
    .line 601
    .line 602
    const-string v2, ", android:windowIsFloating: "

    .line 603
    .line 604
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 605
    .line 606
    .line 607
    iget-boolean v2, p0, Lׅ/x6;->e:Z

    .line 608
    .line 609
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 610
    .line 611
    .line 612
    const-string v2, ", windowActionModeOverlay: "

    .line 613
    .line 614
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 615
    .line 616
    .line 617
    iget-boolean v2, p0, Lׅ/x6;->d:Z

    .line 618
    .line 619
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 620
    .line 621
    .line 622
    const-string v2, ", windowNoTitle: "

    .line 623
    .line 624
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 625
    .line 626
    .line 627
    iget-boolean v2, p0, Lׅ/x6;->f:Z

    .line 628
    .line 629
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 630
    .line 631
    .line 632
    const-string v2, " }"

    .line 633
    .line 634
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 635
    .line 636
    .line 637
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v1

    .line 641
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 642
    .line 643
    .line 644
    throw v0

    .line 645
    :cond_1a
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 646
    .line 647
    .line 648
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 649
    .line 650
    const-string v1, "You need to use a Theme.AppCompat theme (or descendant) with this activity."

    .line 651
    .line 652
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    throw v0

    .line 656
    :cond_1b
    :goto_7
    return-void
.end method

.method public final Н(Landroid/content/Context;)Lׅ/u6;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/x6;->t:Lׅ/s6;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lׅ/s6;

    .line 6
    .line 7
    sget-object v1, Lׅ/l22;->y:Lׅ/l22;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance v1, Lׅ/l22;

    .line 16
    .line 17
    const-string v2, "location"

    .line 18
    .line 19
    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Landroid/location/LocationManager;

    .line 24
    .line 25
    invoke-direct {v1, p1, v2}, Lׅ/l22;-><init>(Landroid/content/Context;Landroid/location/LocationManager;)V

    .line 26
    .line 27
    .line 28
    sput-object v1, Lׅ/l22;->y:Lׅ/l22;

    .line 29
    .line 30
    :cond_0
    sget-object p1, Lׅ/l22;->y:Lׅ/l22;

    .line 31
    .line 32
    invoke-direct {v0, p0, p1}, Lׅ/s6;-><init>(Lׅ/x6;Lׅ/l22;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lׅ/x6;->t:Lׅ/s6;

    .line 36
    .line 37
    :cond_1
    iget-object p1, p0, Lׅ/x6;->t:Lׅ/s6;

    .line 38
    .line 39
    return-object p1
.end method

.method public final О(Lׅ/w6;ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->isSystem()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-boolean v0, p1, Lׅ/w6;->К:Z

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p1, p3}, Lׅ/x6;->O(Lׅ/w6;Landroid/view/KeyEvent;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    :cond_1
    iget-object p1, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p1, p2, p3, v0}, Lׅ/ot0;->performShortcut(ILandroid/view/KeyEvent;I)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    :cond_2
    return v1
.end method

.method public final Р()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/x6;->К()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lׅ/x6;->a:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/x6;->x:Lׅ/z6;

    .line 9
    .line 10
    invoke-static {v0}, Lׅ/fw1;->o(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v1, Lׅ/oa2;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v2, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v2, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v2, Lׅ/na2;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-direct {v2, v1, v3}, Lׅ/na2;-><init>(Lׅ/oa2;I)V

    .line 36
    .line 37
    .line 38
    new-instance v2, Lׅ/na2;

    .line 39
    .line 40
    const/4 v3, 0x1

    .line 41
    invoke-direct {v2, v1, v3}, Lׅ/na2;-><init>(Lׅ/oa2;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v1, v0}, Lׅ/oa2;->U(Landroid/view/View;)V

    .line 53
    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    throw v0

    .line 57
    :cond_1
    :goto_0
    return-void
.end method

.method public final Х(Lׅ/ot0;Landroid/view/MenuItem;)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    iget-boolean v2, p0, Lׅ/x6;->l:Z

    .line 11
    .line 12
    if-nez v2, :cond_3

    .line 13
    .line 14
    invoke-virtual {p1}, Lׅ/ot0;->К()Lׅ/ot0;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v2, p0, Lׅ/x6;->g:[Lׅ/w6;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    array-length v3, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v3, 0x0

    .line 25
    :goto_0
    const/4 v4, 0x0

    .line 26
    :goto_1
    if-ge v4, v3, :cond_2

    .line 27
    .line 28
    aget-object v5, v2, v4

    .line 29
    .line 30
    if-eqz v5, :cond_1

    .line 31
    .line 32
    iget-object v6, v5, Lׅ/w6;->x:Lׅ/ot0;

    .line 33
    .line 34
    if-ne v6, p1, :cond_1

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const/4 v5, 0x0

    .line 41
    :goto_2
    if-eqz v5, :cond_3

    .line 42
    .line 43
    iget p1, v5, Lׅ/w6;->В:I

    .line 44
    .line 45
    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1

    .line 50
    :cond_3
    return v1
.end method

.method public final о()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/x6;->C:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Landroid/util/AndroidRuntimeException;

    .line 7
    .line 8
    const-string v1, "Window feature must be requested before adding content"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final р()Z
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/x6;->i:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Lׅ/x6;->i:Z

    .line 5
    .line 6
    invoke-virtual {p0, v1}, Lׅ/x6;->H(I)Lׅ/w6;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    iget-boolean v3, v2, Lׅ/w6;->Н:Z

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v2, v4}, Lׅ/x6;->x(Lׅ/w6;Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return v4

    .line 21
    :cond_1
    iget-object v0, p0, Lׅ/x6;->р:Lׅ/lu;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {v0}, Lׅ/lu;->X()V

    .line 26
    .line 27
    .line 28
    return v4

    .line 29
    :cond_2
    invoke-virtual {p0}, Lׅ/x6;->Р()V

    .line 30
    .line 31
    .line 32
    return v1
.end method

.method public final у(I)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lׅ/x6;->H(I)Lׅ/w6;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    new-instance v0, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lׅ/ot0;->О(Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/os/BaseBundle;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-lez v1, :cond_0

    .line 24
    .line 25
    iput-object v0, p1, Lׅ/w6;->P:Landroid/os/Bundle;

    .line 26
    .line 27
    :cond_0
    iget-object v0, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 28
    .line 29
    invoke-virtual {v0}, Lׅ/ot0;->o()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p1, Lׅ/w6;->x:Lׅ/ot0;

    .line 33
    .line 34
    invoke-virtual {v0}, Lׅ/ot0;->clear()V

    .line 35
    .line 36
    .line 37
    :cond_1
    const/4 v0, 0x1

    .line 38
    iput-boolean v0, p1, Lׅ/w6;->Р:Z

    .line 39
    .line 40
    iput-boolean v0, p1, Lׅ/w6;->H:Z

    .line 41
    .line 42
    return-void
.end method

.method public final х(Landroid/view/Window;)V
    .locals 7

    .line 1
    const-string v0, "AppCompat has already installed itself into the Window"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 4
    .line 5
    if-nez v1, :cond_5

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    instance-of v2, v1, Lׅ/r6;

    .line 12
    .line 13
    if-nez v2, :cond_4

    .line 14
    .line 15
    new-instance v0, Lׅ/r6;

    .line 16
    .line 17
    invoke-direct {v0, p0, v1}, Lׅ/r6;-><init>(Lׅ/x6;Landroid/view/Window$Callback;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lׅ/x6;->H:Lׅ/r6;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/view/Window;->setCallback(Landroid/view/Window$Callback;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/x6;->y:Landroid/content/Context;

    .line 26
    .line 27
    sget-object v1, Lׅ/x6;->L:[I

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-virtual {v1, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    invoke-virtual {v1, v3, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    invoke-static {}, Lׅ/b7;->В()Lׅ/b7;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    monitor-enter v4

    .line 52
    :try_start_0
    iget-object v5, v4, Lׅ/b7;->В:Lׅ/ce1;

    .line 53
    .line 54
    const/4 v6, 0x1

    .line 55
    invoke-virtual {v5, v0, v3, v6}, Lׅ/ce1;->X(Landroid/content/Context;IZ)Landroid/graphics/drawable/Drawable;

    .line 56
    .line 57
    .line 58
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    monitor-exit v4

    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    throw p1

    .line 64
    :cond_0
    move-object v0, v2

    .line 65
    :goto_0
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Lׅ/x6;->K:Landroid/view/Window;

    .line 74
    .line 75
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 76
    .line 77
    const/16 v0, 0x21

    .line 78
    .line 79
    if-lt p1, v0, :cond_3

    .line 80
    .line 81
    iget-object p1, p0, Lׅ/x6;->G:Landroid/window/OnBackInvokedDispatcher;

    .line 82
    .line 83
    if-nez p1, :cond_3

    .line 84
    .line 85
    if-eqz p1, :cond_2

    .line 86
    .line 87
    iget-object v0, p0, Lׅ/x6;->I:Landroid/window/OnBackInvokedCallback;

    .line 88
    .line 89
    if-eqz v0, :cond_2

    .line 90
    .line 91
    invoke-static {p1, v0}, Lׅ/q6;->А(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iput-object v2, p0, Lׅ/x6;->I:Landroid/window/OnBackInvokedCallback;

    .line 95
    .line 96
    :cond_2
    iput-object v2, p0, Lׅ/x6;->G:Landroid/window/OnBackInvokedDispatcher;

    .line 97
    .line 98
    invoke-virtual {p0}, Lׅ/x6;->o()V

    .line 99
    .line 100
    .line 101
    :cond_3
    return-void

    .line 102
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 103
    .line 104
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p1

    .line 108
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 109
    .line 110
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p1
.end method

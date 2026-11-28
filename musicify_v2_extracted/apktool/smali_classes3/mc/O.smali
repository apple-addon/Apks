.class public final Lmc/O;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lmc/O$c;,
        Lmc/O$d;
    }
.end annotation


# static fields
.field public static final a:Lmc/O;

.field public static final b:Ljava/lang/String;

.field public static c:LNj/J0;

.field public static final d:LUj/d;

.field public static final e:I

.field public static final f:LUj/d;

.field public static g:LNj/J0;

.field public static h:LNj/J0;

.field public static final i:LUj/d;

.field public static final j:LQj/y0;

.field public static final k:LQj/l0;

.field public static final l:LQj/y0;

.field public static final m:LQj/l0;

.field public static final n:LQj/y0;

.field public static final o:LQj/l0;

.field public static final p:Landroid/os/Handler;

.field public static q:Lz3/w;

.field public static final r:Lmc/O$e;

.field public static final s:LUj/d;

.field public static final t:LUj/d;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v0, Lmc/O;

    .line 2
    .line 3
    invoke-direct {v0}, Lmc/O;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lmc/O;->a:Lmc/O;

    .line 7
    .line 8
    const-class v0, Lmc/O;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lmc/O;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 21
    .line 22
    sget-object v1, LUj/q;->a:LOj/e;

    .line 23
    .line 24
    invoke-virtual {v1}, LOj/e;->z0()LOj/e;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v0, v2}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lmc/O;->d:LUj/d;

    .line 37
    .line 38
    const/16 v0, 0x28

    .line 39
    .line 40
    sput v0, Lmc/O;->e:I

    .line 41
    .line 42
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 45
    .line 46
    .line 47
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 48
    .line 49
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v0, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 58
    .line 59
    new-instance v3, Lmc/O$h;

    .line 60
    .line 61
    invoke-direct {v3, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v0, v3}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sput-object v0, Lmc/O;->f:LUj/d;

    .line 73
    .line 74
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v1}, LOj/e;->z0()LOj/e;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-static {v3, v4}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-static {v3}, LNj/H;->a(Lei/e;)LUj/d;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    sput-object v3, Lmc/O;->i:LUj/d;

    .line 91
    .line 92
    const v3, -0xbbbbbc

    .line 93
    .line 94
    .line 95
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 100
    .line 101
    .line 102
    new-instance v4, Lmc/O$d;

    .line 103
    .line 104
    const/4 v14, 0x0

    .line 105
    const/4 v15, 0x0

    .line 106
    const-string v5, ""

    .line 107
    .line 108
    const-string v6, ""

    .line 109
    .line 110
    const-string v7, ""

    .line 111
    .line 112
    const-string v8, ""

    .line 113
    .line 114
    const/4 v9, 0x0

    .line 115
    const/4 v10, 0x0

    .line 116
    const/4 v11, 0x0

    .line 117
    const/4 v12, 0x0

    .line 118
    const/4 v13, 0x0

    .line 119
    const/16 v16, 0x7ff0

    .line 120
    .line 121
    invoke-direct/range {v4 .. v16}, Lmc/O$d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLmc/O$c;ZZII)V

    .line 122
    .line 123
    .line 124
    invoke-static {v4}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    sput-object v3, Lmc/O;->j:LQj/y0;

    .line 129
    .line 130
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    sput-object v3, Lmc/O;->k:LQj/l0;

    .line 135
    .line 136
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 137
    .line 138
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    sput-object v4, Lmc/O;->l:LQj/y0;

    .line 143
    .line 144
    invoke-static {v4}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    sput-object v4, Lmc/O;->m:LQj/l0;

    .line 149
    .line 150
    invoke-static {v3}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    sput-object v3, Lmc/O;->n:LQj/y0;

    .line 155
    .line 156
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    sput-object v3, Lmc/O;->o:LQj/l0;

    .line 161
    .line 162
    new-instance v3, Lmc/O$a;

    .line 163
    .line 164
    const/4 v4, 0x2

    .line 165
    const/4 v5, 0x0

    .line 166
    invoke-direct {v3, v4, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 167
    .line 168
    .line 169
    const/4 v4, 0x3

    .line 170
    invoke-static {v0, v5, v5, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 171
    .line 172
    .line 173
    new-instance v0, Lmc/O$e;

    .line 174
    .line 175
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 176
    .line 177
    .line 178
    sput-object v0, Lmc/O;->r:Lmc/O$e;

    .line 179
    .line 180
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    sget-object v3, LXj/b;->b:LXj/b;

    .line 185
    .line 186
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 187
    .line 188
    .line 189
    sget-object v3, LXj/j;->b:LXj/j;

    .line 190
    .line 191
    const-string v4, "WidgetHelper"

    .line 192
    .line 193
    const/4 v5, 0x1

    .line 194
    invoke-virtual {v3, v5, v4}, LXj/j;->v0(ILjava/lang/String;)LNj/C;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-static {v0, v3}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    new-instance v3, Lmc/O$i;

    .line 203
    .line 204
    invoke-direct {v3, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 205
    .line 206
    .line 207
    invoke-interface {v0, v3}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    sput-object v0, Lmc/O;->s:LUj/d;

    .line 216
    .line 217
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    new-instance v1, Lmc/O$j;

    .line 226
    .line 227
    invoke-direct {v1, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 228
    .line 229
    .line 230
    invoke-interface {v0, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    sput-object v0, Lmc/O;->t:LUj/d;

    .line 239
    .line 240
    new-instance v0, Landroid/os/Handler;

    .line 241
    .line 242
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 247
    .line 248
    .line 249
    sput-object v0, Lmc/O;->p:Landroid/os/Handler;

    .line 250
    .line 251
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 252
    .line 253
    const-string v2, "MANUFACTURER"

    .line 254
    .line 255
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 259
    .line 260
    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    const-string v2, "toLowerCase(...)"

    .line 265
    .line 266
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 270
    .line 271
    const/16 v3, 0x1f

    .line 272
    .line 273
    if-lt v2, v3, :cond_0

    .line 274
    .line 275
    const-string v2, "samsung"

    .line 276
    .line 277
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v2

    .line 281
    if-nez v2, :cond_1

    .line 282
    .line 283
    const-string v2, "google"

    .line 284
    .line 285
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v1

    .line 289
    if-eqz v1, :cond_0

    .line 290
    .line 291
    goto :goto_0

    .line 292
    :cond_0
    const/4 v5, 0x0

    .line 293
    :cond_1
    :goto_0
    invoke-static {v5}, Lja/h1;->d(Z)V

    .line 294
    .line 295
    .line 296
    new-instance v1, Lmc/O$b;

    .line 297
    .line 298
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 299
    .line 300
    .line 301
    invoke-static {v1}, Lia/a;->a(Lia/a$a;)V

    .line 302
    .line 303
    .line 304
    new-instance v1, Lmc/M;

    .line 305
    .line 306
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 310
    .line 311
    .line 312
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a(Lmc/O;LJ4/x;Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    :try_start_0
    new-instance p0, Landroid/os/Bundle;

    .line 5
    .line 6
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v0, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 10
    .line 11
    invoke-virtual {p0, v0, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 12
    .line 13
    .line 14
    const-string p2, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 15
    .line 16
    const/4 v0, 0x5

    .line 17
    invoke-virtual {p0, p2, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    const-string p2, "com.apple.android.music.playback.action.ARGUMENT_FORCE_PLAY_LOCALLY"

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, p2, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 24
    .line 25
    .line 26
    const-string p2, "com.apple.android.music.playback.action.ACTION_ARGUMENT_START_PLAYBACK_POSITION"

    .line 27
    .line 28
    invoke-virtual {p0, p2, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    new-instance p2, LJ4/r4;

    .line 32
    .line 33
    const-string v0, "com.apple.android.music.playback.action.PLAY_PROVIDER"

    .line 34
    .line 35
    invoke-direct {p2, v0, p0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2, p0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    :catch_0
    return-void
.end method

.method public static b(Ljava/lang/String;)Landroid/text/SpannableString;
    .locals 4

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v1, 0x7f060460

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    sget-object v1, Lja/L0;->q:Lai/t;

    .line 27
    .line 28
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, LQj/x0;

    .line 33
    .line 34
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-nez v2, :cond_1

    .line 45
    .line 46
    invoke-static {}, Lcom/apple/android/music/utils/i;->q()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_1
    new-instance v2, Landroid/text/SpannableString;

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-direct {v2, v1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    new-instance v1, Landroid/text/style/ForegroundColorSpan;

    .line 60
    .line 61
    invoke-direct {v1, v0}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-virtual {v2}, Landroid/text/SpannableString;->length()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    const/16 v3, 0x21

    .line 73
    .line 74
    invoke-virtual {v2, v1, p0, v0, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 75
    .line 76
    .line 77
    return-object v2

    .line 78
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 79
    return-object p0
.end method

.method public static c(Landroid/content/Context;FZ)Ljava/util/ArrayList;
    .locals 3

    .line 1
    new-instance v0, Ll6/b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p1, p1, p1}, Ll6/b;-><init>(FFFF)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    new-array v1, v1, [Ll6/c;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aput-object v0, v1, v2

    .line 11
    .line 12
    invoke-static {v1}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    new-instance p2, LT7/d;

    .line 19
    .line 20
    sget v1, Loc/b;->B:F

    .line 21
    .line 22
    invoke-static {v1, p0}, Lcom/apple/android/music/utils/f1;->b(FLandroid/content/Context;)F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const v2, 0x7f06002b

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v2}, Landroid/content/Context;->getColor(I)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    invoke-direct {p2, p1, v1, p0}, LT7/d;-><init>(FFI)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    :cond_0
    return-object v0
.end method

.method public static d(Landroid/content/Context;Ljava/lang/Class;)[I
    .locals 1

    .line 1
    const-string v0, "className"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/content/ComponentName;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public static e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Landroid/content/Intent;
    .locals 8

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz p0, :cond_9

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    const/4 v5, 0x0

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 20
    .line 21
    .line 22
    move-result-wide v6

    .line 23
    cmp-long v4, v6, v1

    .line 24
    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    const/4 v5, 0x1

    .line 28
    :cond_0
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 29
    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-string v4, "apple-musics://music.apple.com/library/playlist/"

    .line 37
    .line 38
    :goto_0
    invoke-static {v4, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 44
    .line 45
    const-string v6, "apple-musics://music.apple.com/library/album/"

    .line 46
    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {v6, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    goto :goto_2

    .line 58
    :cond_2
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 59
    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const-string v4, "apple-musics://music.apple.com/library/artist/"

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 70
    .line 71
    if-eqz v4, :cond_5

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    if-eqz p1, :cond_5

    .line 78
    .line 79
    if-eqz v4, :cond_4

    .line 80
    .line 81
    const-string v7, "?i="

    .line 82
    .line 83
    invoke-virtual {v7, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    goto :goto_1

    .line 88
    :cond_4
    const-string v4, ""

    .line 89
    .line 90
    :goto_1
    invoke-static {v6, p1, v4}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    goto :goto_2

    .line 95
    :cond_5
    move-object p1, v3

    .line 96
    :goto_2
    if-eqz v5, :cond_6

    .line 97
    .line 98
    if-eqz p1, :cond_6

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    if-eqz v4, :cond_a

    .line 106
    .line 107
    invoke-static {v4}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-nez v5, :cond_7

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_7
    move-object v4, v3

    .line 115
    :goto_3
    if-nez v4, :cond_8

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_8
    move-object p1, v4

    .line 119
    goto :goto_4

    .line 120
    :cond_9
    move-object p1, v3

    .line 121
    :cond_a
    :goto_4
    const/high16 v4, 0x34000000

    .line 122
    .line 123
    if-eqz p1, :cond_f

    .line 124
    .line 125
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const-string v5, "incomingRefApp"

    .line 134
    .line 135
    const-string v6, "com.apple.android.music.MusicWidgets"

    .line 136
    .line 137
    invoke-virtual {p1, v5, v6}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    const-string v5, "apple-musics"

    .line 142
    .line 143
    invoke-virtual {p1, v5}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    new-instance v5, Landroid/content/Intent;

    .line 155
    .line 156
    const-string v6, "android.intent.action.VIEW"

    .line 157
    .line 158
    invoke-direct {v5, v6, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {v5, p1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 169
    .line 170
    .line 171
    if-eqz p0, :cond_c

    .line 172
    .line 173
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-eqz p1, :cond_c

    .line 178
    .line 179
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 180
    .line 181
    .line 182
    move-result-wide v6

    .line 183
    cmp-long v0, v6, v1

    .line 184
    .line 185
    if-eqz v0, :cond_b

    .line 186
    .line 187
    move-object v3, p1

    .line 188
    :cond_b
    if-eqz v3, :cond_c

    .line 189
    .line 190
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 191
    .line 192
    .line 193
    move-result-wide v0

    .line 194
    const-string p1, "medialibrary_pid"

    .line 195
    .line 196
    invoke-virtual {v5, p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 197
    .line 198
    .line 199
    :cond_c
    if-eqz p0, :cond_d

    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    if-eqz p1, :cond_d

    .line 206
    .line 207
    const-string v0, "titleOfPage"

    .line 208
    .line 209
    invoke-virtual {v5, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 210
    .line 211
    .line 212
    :cond_d
    if-eqz p0, :cond_e

    .line 213
    .line 214
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    if-eqz p0, :cond_e

    .line 219
    .line 220
    const-string p1, "artwork_url"

    .line 221
    .line 222
    invoke-virtual {v5, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 223
    .line 224
    .line 225
    :cond_e
    return-object v5

    .line 226
    :cond_f
    new-instance p0, Landroid/content/Intent;

    .line 227
    .line 228
    const-class p1, Lcom/apple/android/music/common/MainActivity;

    .line 229
    .line 230
    invoke-direct {p0, v0, p1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-virtual {p0, p1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 241
    .line 242
    .line 243
    return-object p0
.end method

.method public static synthetic f(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Landroid/content/Intent;
    .locals 1

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {p1, v0}, Lmc/O;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static g(Landroid/content/Context;)Landroid/content/Intent;
    .locals 3

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const-string v1, "com.apple.android.music.intent.showfullplayer"

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    :cond_0
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const/high16 v1, 0x34000000

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    :cond_1
    if-nez v0, :cond_2

    .line 34
    .line 35
    new-instance v0, Landroid/content/Intent;

    .line 36
    .line 37
    const-class v1, Lcom/apple/android/music/common/MainActivity;

    .line 38
    .line 39
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-object v0
.end method

.method public static h(Lz3/w;)Lmc/O$c;
    .locals 7

    .line 1
    if-eqz p0, :cond_e

    .line 2
    .line 3
    iget-object v0, p0, Lz3/w;->d:Lz3/y;

    .line 4
    .line 5
    iget-object v0, v0, Lz3/y;->h:Ljava/lang/Long;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    :goto_0
    iget-object v2, p0, Lz3/w;->d:Lz3/y;

    .line 17
    .line 18
    iget-object v2, v2, Lz3/y;->J:Landroid/os/Bundle;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    const-string v4, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 24
    .line 25
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-object v2, v3

    .line 35
    :goto_1
    iget-object v4, p0, Lz3/w;->d:Lz3/y;

    .line 36
    .line 37
    iget-object v4, v4, Lz3/y;->J:Landroid/os/Bundle;

    .line 38
    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    const-string v5, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"

    .line 42
    .line 43
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    move-object v4, v3

    .line 53
    :goto_2
    sget-object v5, Lia/a;->f:LJ4/x;

    .line 54
    .line 55
    if-eqz v5, :cond_3

    .line 56
    .line 57
    invoke-virtual {v5}, LJ4/B;->g()Landroid/os/Bundle;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    if-eqz v5, :cond_3

    .line 62
    .line 63
    const-string v6, "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"

    .line 64
    .line 65
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    goto :goto_3

    .line 70
    :cond_3
    const/4 v5, 0x0

    .line 71
    :goto_3
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 72
    .line 73
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 74
    .line 75
    if-eqz p0, :cond_4

    .line 76
    .line 77
    const-string v3, "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"

    .line 78
    .line 79
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    :cond_4
    if-eqz v5, :cond_5

    .line 88
    .line 89
    const-wide/16 v5, 0x0

    .line 90
    .line 91
    cmp-long p0, v0, v5

    .line 92
    .line 93
    if-gez p0, :cond_5

    .line 94
    .line 95
    sget-object p0, Lmc/O$c;->LIVE:Lmc/O$c;

    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_5
    const p0, 0x493e0

    .line 99
    .line 100
    .line 101
    int-to-long v5, p0

    .line 102
    cmp-long p0, v0, v5

    .line 103
    .line 104
    if-lez p0, :cond_d

    .line 105
    .line 106
    if-nez v2, :cond_6

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_6
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result p0

    .line 113
    const/4 v0, 0x6

    .line 114
    if-eq p0, v0, :cond_c

    .line 115
    .line 116
    :goto_4
    if-nez v2, :cond_7

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_7
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    const/4 v0, 0x5

    .line 124
    if-eq p0, v0, :cond_c

    .line 125
    .line 126
    :goto_5
    const/4 p0, 0x3

    .line 127
    if-nez v2, :cond_8

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_8
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eq v0, p0, :cond_c

    .line 135
    .line 136
    :goto_6
    if-nez v2, :cond_9

    .line 137
    .line 138
    goto :goto_7

    .line 139
    :cond_9
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    const/4 v1, 0x4

    .line 144
    if-eq v0, v1, :cond_c

    .line 145
    .line 146
    :goto_7
    if-nez v4, :cond_a

    .line 147
    .line 148
    goto :goto_9

    .line 149
    :cond_a
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-ne v0, p0, :cond_d

    .line 154
    .line 155
    sget-object p0, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->Other:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 156
    .line 157
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    if-nez v3, :cond_b

    .line 162
    .line 163
    goto :goto_8

    .line 164
    :cond_b
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-eq v0, p0, :cond_d

    .line 169
    .line 170
    :cond_c
    :goto_8
    sget-object p0, Lmc/O$c;->SEEKABLE:Lmc/O$c;

    .line 171
    .line 172
    return-object p0

    .line 173
    :cond_d
    :goto_9
    sget-object p0, Lmc/O$c;->DEFAULT:Lmc/O$c;

    .line 174
    .line 175
    return-object p0

    .line 176
    :cond_e
    sget-object p0, Lmc/O$c;->DEFAULT:Lmc/O$c;

    .line 177
    .line 178
    return-object p0
.end method

.method public static i(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "tag"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "throwable"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string p1, "bitmap"

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-static {p0, p1, v0}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    invoke-static {p0}, Lja/h1;->d(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    return-void
.end method

.method public static j()V
    .locals 2

    .line 1
    new-instance v0, LI/V0;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, LI/V0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const-string v1, "handlePlayPause"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lmc/O;->q(Ljava/lang/String;Loi/l;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static k(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;IZI)V
    .locals 8

    .line 1
    and-int/lit8 v0, p4, 0x2

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move v6, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v6, p2

    .line 9
    :goto_0
    and-int/lit8 p2, p4, 0x4

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    move v4, v1

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move v4, p3

    .line 16
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string p0, "entity"

    .line 20
    .line 21
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getCloudId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {v5}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-nez p0, :cond_2

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    sget-object p0, LQb/a;->a:LQb/a;

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {}, LQb/a;->h()Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_3

    .line 60
    .line 61
    :goto_2
    return-void

    .line 62
    :cond_3
    new-instance v2, Lmc/Q;

    .line 63
    .line 64
    const/4 v7, 0x0

    .line 65
    move-object v3, p1

    .line 66
    invoke-direct/range {v2 .. v7}, Lmc/Q;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLandroid/content/Context;ILkotlin/coroutines/Continuation;)V

    .line 67
    .line 68
    .line 69
    const/4 p0, 0x3

    .line 70
    sget-object p1, Lmc/O;->s:LUj/d;

    .line 71
    .line 72
    const/4 p2, 0x0

    .line 73
    invoke-static {p1, p2, p2, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public static l()V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lmc/O;->h:LNj/J0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    new-instance v1, Lmc/O$f;

    .line 16
    .line 17
    invoke-direct {v1, v0, v2}, Lmc/O$f;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    sget-object v3, Lmc/O;->i:LUj/d;

    .line 22
    .line 23
    invoke-static {v3, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lmc/O;->h:LNj/J0;

    .line 28
    .line 29
    return-void
.end method

.method public static n(Lmc/O;Landroid/content/Context;FLjava/lang/String;FLgi/i;I)Ljava/lang/Object;
    .locals 7

    .line 1
    and-int/lit8 p6, p6, 0x8

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    int-to-float p4, p4

    .line 7
    :cond_0
    move v4, p4

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move v2, p2

    .line 12
    move-object v3, p3

    .line 13
    move-object v6, p5

    .line 14
    invoke-virtual/range {v0 .. v6}, Lmc/O;->m(Landroid/content/Context;FLjava/lang/String;FZLgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static p(Landroid/content/Context;)V
    .locals 7

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-class v3, Lvc/g;

    .line 7
    .line 8
    const-class v4, Lnc/d;

    .line 9
    .line 10
    const-class v1, Lqc/c;

    .line 11
    .line 12
    const-class v2, Luc/e;

    .line 13
    .line 14
    const-class v5, Lrc/d;

    .line 15
    .line 16
    const-class v6, Ltc/d;

    .line 17
    .line 18
    filled-new-array/range {v1 .. v6}, [Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lmc/O$g;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-direct {v1, v0, p0, v2}, Lmc/O$g;-><init>(Ljava/util/List;Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    sget-object v0, Lmc/O;->s:LUj/d;

    .line 34
    .line 35
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static q(Ljava/lang/String;Loi/l;)V
    .locals 2

    .line 1
    new-instance v0, Lmc/O$k;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lmc/O$k;-><init>(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 p0, 0x3

    .line 8
    sget-object p1, Lmc/O;->t:LUj/d;

    .line 9
    .line 10
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final m(Landroid/content/Context;FLjava/lang/String;FZLgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p6, Lmc/T;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, Lmc/T;

    .line 7
    .line 8
    iget v1, v0, Lmc/T;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lmc/T;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lmc/T;

    .line 21
    .line 22
    invoke-direct {v0, p0, p6}, Lmc/T;-><init>(Lmc/O;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lmc/T;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lmc/T;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lmc/T;->a:Lkotlin/jvm/internal/F;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, LO1/f;

    .line 54
    .line 55
    invoke-direct {p0, p2}, LO1/f;-><init>(F)V

    .line 56
    .line 57
    .line 58
    sget p2, Loc/b;->A:F

    .line 59
    .line 60
    new-instance v1, LO1/f;

    .line 61
    .line 62
    invoke-direct {v1, p2}, LO1/f;-><init>(F)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v1}, LO1/f;->compareTo(Ljava/lang/Object;)I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-gez p2, :cond_3

    .line 70
    .line 71
    move-object p0, v1

    .line 72
    :cond_3
    iget p0, p0, LO1/f;->a:F

    .line 73
    .line 74
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/f1;->b(FLandroid/content/Context;)F

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    invoke-static {p4, p1}, Lcom/apple/android/music/utils/f1;->b(FLandroid/content/Context;)F

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    new-instance p4, Lkotlin/jvm/internal/F;

    .line 83
    .line 84
    invoke-direct {p4}, Lkotlin/jvm/internal/F;-><init>()V

    .line 85
    .line 86
    .line 87
    new-instance v1, Li6/g$a;

    .line 88
    .line 89
    invoke-direct {v1, p1}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 90
    .line 91
    .line 92
    iput-object p3, v1, Li6/g$a;->c:Ljava/lang/Object;

    .line 93
    .line 94
    invoke-static {p1, p2, p5}, Lmc/O;->c(Landroid/content/Context;FZ)Ljava/util/ArrayList;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {p1}, Ln6/b;->a(Ljava/util/List;)Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iput-object p1, v1, Li6/g$a;->g:Ljava/util/List;

    .line 103
    .line 104
    float-to-int p0, p0

    .line 105
    invoke-virtual {v1, p0, p0}, Li6/g$a;->e(II)V

    .line 106
    .line 107
    .line 108
    new-instance p0, Lmc/U;

    .line 109
    .line 110
    invoke-direct {p0, p4}, Lmc/U;-><init>(Lkotlin/jvm/internal/F;)V

    .line 111
    .line 112
    .line 113
    iput-object p0, v1, Li6/g$a;->d:Lk6/a;

    .line 114
    .line 115
    invoke-virtual {v1}, Li6/g$a;->c()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1}, Li6/g$a;->a()Li6/g;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-static {}, Lcom/apple/android/music/common/coil/f;->a()LX5/g;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iput-object p4, v0, Lmc/T;->a:Lkotlin/jvm/internal/F;

    .line 127
    .line 128
    iput v2, v0, Lmc/T;->d:I

    .line 129
    .line 130
    invoke-interface {p1, p0, v0}, LX5/g;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-ne p0, p6, :cond_4

    .line 135
    .line 136
    return-object p6

    .line 137
    :cond_4
    move-object p1, p4

    .line 138
    :goto_1
    check-cast p0, Li6/h;

    .line 139
    .line 140
    instance-of p2, p0, Li6/e;

    .line 141
    .line 142
    if-eqz p2, :cond_5

    .line 143
    .line 144
    check-cast p0, Li6/e;

    .line 145
    .line 146
    iget-object p0, p0, Li6/e;->c:Ljava/lang/Throwable;

    .line 147
    .line 148
    :cond_5
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 149
    .line 150
    return-object p0
.end method

.method public final o(Landroid/content/Context;FIFZLgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p6, Lmc/V;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, Lmc/V;

    .line 7
    .line 8
    iget v1, v0, Lmc/V;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lmc/V;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lmc/V;

    .line 21
    .line 22
    invoke-direct {v0, p0, p6}, Lmc/V;-><init>(Lmc/O;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lmc/V;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lmc/V;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lmc/V;->a:Lkotlin/jvm/internal/F;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, LO1/f;

    .line 54
    .line 55
    invoke-direct {p0, p2}, LO1/f;-><init>(F)V

    .line 56
    .line 57
    .line 58
    sget p2, Loc/b;->A:F

    .line 59
    .line 60
    new-instance v1, LO1/f;

    .line 61
    .line 62
    invoke-direct {v1, p2}, LO1/f;-><init>(F)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v1}, LO1/f;->compareTo(Ljava/lang/Object;)I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-gez p2, :cond_3

    .line 70
    .line 71
    move-object p0, v1

    .line 72
    :cond_3
    iget p0, p0, LO1/f;->a:F

    .line 73
    .line 74
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/f1;->b(FLandroid/content/Context;)F

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    invoke-static {p4, p1}, Lcom/apple/android/music/utils/f1;->b(FLandroid/content/Context;)F

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    new-instance p4, Lkotlin/jvm/internal/F;

    .line 83
    .line 84
    invoke-direct {p4}, Lkotlin/jvm/internal/F;-><init>()V

    .line 85
    .line 86
    .line 87
    new-instance v1, Li6/g$a;

    .line 88
    .line 89
    invoke-direct {v1, p1}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 90
    .line 91
    .line 92
    new-instance v3, Ljava/lang/Integer;

    .line 93
    .line 94
    invoke-direct {v3, p3}, Ljava/lang/Integer;-><init>(I)V

    .line 95
    .line 96
    .line 97
    iput-object v3, v1, Li6/g$a;->c:Ljava/lang/Object;

    .line 98
    .line 99
    invoke-static {p1, p2, p5}, Lmc/O;->c(Landroid/content/Context;FZ)Ljava/util/ArrayList;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p1}, Ln6/b;->a(Ljava/util/List;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iput-object p1, v1, Li6/g$a;->g:Ljava/util/List;

    .line 108
    .line 109
    float-to-int p0, p0

    .line 110
    invoke-virtual {v1, p0, p0}, Li6/g$a;->e(II)V

    .line 111
    .line 112
    .line 113
    new-instance p0, Lmc/W;

    .line 114
    .line 115
    invoke-direct {p0, p4}, Lmc/W;-><init>(Lkotlin/jvm/internal/F;)V

    .line 116
    .line 117
    .line 118
    iput-object p0, v1, Li6/g$a;->d:Lk6/a;

    .line 119
    .line 120
    invoke-virtual {v1}, Li6/g$a;->c()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, Li6/g$a;->a()Li6/g;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {}, Lcom/apple/android/music/common/coil/f;->a()LX5/g;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iput-object p4, v0, Lmc/V;->a:Lkotlin/jvm/internal/F;

    .line 132
    .line 133
    iput v2, v0, Lmc/V;->d:I

    .line 134
    .line 135
    invoke-interface {p1, p0, v0}, LX5/g;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    if-ne p0, p6, :cond_4

    .line 140
    .line 141
    return-object p6

    .line 142
    :cond_4
    move-object p1, p4

    .line 143
    :goto_1
    check-cast p0, Li6/h;

    .line 144
    .line 145
    instance-of p2, p0, Li6/e;

    .line 146
    .line 147
    if-eqz p2, :cond_5

    .line 148
    .line 149
    check-cast p0, Li6/e;

    .line 150
    .line 151
    iget-object p0, p0, Li6/e;->c:Ljava/lang/Throwable;

    .line 152
    .line 153
    :cond_5
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 154
    .line 155
    return-object p0
.end method

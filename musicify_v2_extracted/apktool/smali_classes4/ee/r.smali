.class public final Lee/r;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final v:Lge/b;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lce/c;

.field public final c:Lcom/google/android/gms/internal/cast/Z;

.field public final d:Lce/j;

.field public final e:Lde/g;

.field public final f:Landroid/content/ComponentName;

.field public final g:Landroid/content/ComponentName;

.field public final h:Lee/b;

.field public final i:Lee/b;

.field public final j:Lee/k;

.field public final k:Lcom/google/android/gms/internal/cast/s0;

.field public final l:Lcom/apple/android/music/player/fragment/d;

.field public final m:Lee/q;

.field public n:Lde/h;

.field public o:Lcom/google/android/gms/cast/CastDevice;

.field public p:Landroid/support/v4/media/session/MediaSessionCompat;

.field public q:Z

.field public r:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

.field public s:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

.field public t:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

.field public u:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "MediaSessionManager"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lee/r;->v:Lge/b;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lce/c;Lcom/google/android/gms/internal/cast/Z;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lee/r;->a:Landroid/content/Context;

    .line 6
    .line 7
    iput-object p2, p0, Lee/r;->b:Lce/c;

    .line 8
    .line 9
    iput-object p3, p0, Lee/r;->c:Lcom/google/android/gms/internal/cast/Z;

    .line 10
    .line 11
    sget-object p3, Lce/b;->n:Lge/b;

    .line 12
    .line 13
    const-string p3, "Must be called from the main thread."

    .line 14
    .line 15
    invoke-static {p3}, Lne/m;->d(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sget-object p3, Lce/b;->p:Lce/b;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    invoke-virtual {p3}, Lce/b;->c()Lce/j;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object p3, v1

    .line 29
    :goto_0
    iput-object p3, p0, Lee/r;->d:Lce/j;

    .line 30
    .line 31
    iget-object p3, p2, Lce/c;->f:Lde/a;

    .line 32
    .line 33
    if-nez p3, :cond_1

    .line 34
    .line 35
    move-object v2, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget-object v2, p3, Lde/a;->d:Lde/g;

    .line 38
    .line 39
    :goto_1
    iput-object v2, p0, Lee/r;->e:Lde/g;

    .line 40
    .line 41
    new-instance v2, Lee/q;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Lee/q;-><init>(Lee/r;)V

    .line 44
    .line 45
    .line 46
    iput-object v2, p0, Lee/r;->m:Lee/q;

    .line 47
    .line 48
    if-nez p3, :cond_2

    .line 49
    .line 50
    move-object v2, v1

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    iget-object v2, p3, Lde/a;->b:Ljava/lang/String;

    .line 53
    .line 54
    :goto_2
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_3

    .line 59
    .line 60
    new-instance v3, Landroid/content/ComponentName;

    .line 61
    .line 62
    invoke-direct {v3, p1, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    move-object v3, v1

    .line 67
    :goto_3
    iput-object v3, p0, Lee/r;->f:Landroid/content/ComponentName;

    .line 68
    .line 69
    if-nez p3, :cond_4

    .line 70
    .line 71
    move-object p3, v1

    .line 72
    goto :goto_4

    .line 73
    :cond_4
    iget-object p3, p3, Lde/a;->a:Ljava/lang/String;

    .line 74
    .line 75
    :goto_4
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-nez v2, :cond_5

    .line 80
    .line 81
    new-instance v2, Landroid/content/ComponentName;

    .line 82
    .line 83
    invoke-direct {v2, p1, p3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_5
    move-object v2, v1

    .line 88
    :goto_5
    iput-object v2, p0, Lee/r;->g:Landroid/content/ComponentName;

    .line 89
    .line 90
    new-instance p3, Lee/b;

    .line 91
    .line 92
    invoke-direct {p3, p1}, Lee/b;-><init>(Landroid/content/Context;)V

    .line 93
    .line 94
    .line 95
    iput-object p3, p0, Lee/r;->h:Lee/b;

    .line 96
    .line 97
    new-instance v2, LE8/c;

    .line 98
    .line 99
    invoke-direct {v2, p0}, LE8/c;-><init>(Lee/r;)V

    .line 100
    .line 101
    .line 102
    iput-object v2, p3, Lee/b;->e:Lee/a;

    .line 103
    .line 104
    new-instance p3, Lee/b;

    .line 105
    .line 106
    invoke-direct {p3, p1}, Lee/b;-><init>(Landroid/content/Context;)V

    .line 107
    .line 108
    .line 109
    iput-object p3, p0, Lee/r;->i:Lee/b;

    .line 110
    .line 111
    new-instance v2, Llh/f;

    .line 112
    .line 113
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    iput-object p0, v2, Llh/f;->a:Ljava/lang/Object;

    .line 120
    .line 121
    iput-object v2, p3, Lee/b;->e:Lee/a;

    .line 122
    .line 123
    new-instance p3, Lcom/google/android/gms/internal/cast/s0;

    .line 124
    .line 125
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-direct {p3, v2}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 130
    .line 131
    .line 132
    iput-object p3, p0, Lee/r;->k:Lcom/google/android/gms/internal/cast/s0;

    .line 133
    .line 134
    sget-object p3, Lee/k;->w:Lge/b;

    .line 135
    .line 136
    iget-object p2, p2, Lce/c;->f:Lde/a;

    .line 137
    .line 138
    if-nez p2, :cond_6

    .line 139
    .line 140
    goto/16 :goto_d

    .line 141
    .line 142
    :cond_6
    iget-object p2, p2, Lde/a;->d:Lde/g;

    .line 143
    .line 144
    if-nez p2, :cond_7

    .line 145
    .line 146
    goto/16 :goto_d

    .line 147
    .line 148
    :cond_7
    iget-object p2, p2, Lde/g;->h0:Lde/L;

    .line 149
    .line 150
    if-nez p2, :cond_8

    .line 151
    .line 152
    goto/16 :goto_a

    .line 153
    .line 154
    :cond_8
    invoke-static {p2}, Lee/s;->a(Lde/L;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object p3

    .line 158
    :try_start_0
    invoke-interface {p2}, Lde/L;->h()[I

    .line 159
    .line 160
    .line 161
    move-result-object p2
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 162
    goto :goto_6

    .line 163
    :catch_0
    const-class p2, Lde/L;

    .line 164
    .line 165
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    const-string v2, "getCompactViewActionIndices"

    .line 170
    .line 171
    filled-new-array {v2, p2}, [Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    sget-object v2, Lee/s;->a:Lge/b;

    .line 176
    .line 177
    const-string v3, "Unable to call %s on %s."

    .line 178
    .line 179
    invoke-virtual {v2, v3, p2}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    move-object p2, v1

    .line 183
    :goto_6
    const/4 v2, 0x0

    .line 184
    if-nez p3, :cond_9

    .line 185
    .line 186
    move v3, v2

    .line 187
    goto :goto_7

    .line 188
    :cond_9
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    :goto_7
    sget-object v4, Lee/k;->w:Lge/b;

    .line 193
    .line 194
    const-class v5, Lde/f;

    .line 195
    .line 196
    if-eqz p3, :cond_11

    .line 197
    .line 198
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    if-eqz v6, :cond_a

    .line 203
    .line 204
    goto :goto_c

    .line 205
    :cond_a
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 206
    .line 207
    .line 208
    move-result p3

    .line 209
    const/4 v6, 0x5

    .line 210
    if-le p3, v6, :cond_b

    .line 211
    .line 212
    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    new-array p2, v2, [Ljava/lang/Object;

    .line 217
    .line 218
    const-string p3, " provides more than 5 actions."

    .line 219
    .line 220
    invoke-virtual {p1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-virtual {v4, p1, p2}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    goto :goto_d

    .line 228
    :cond_b
    if-eqz p2, :cond_10

    .line 229
    .line 230
    array-length p3, p2

    .line 231
    if-nez p3, :cond_c

    .line 232
    .line 233
    goto :goto_b

    .line 234
    :cond_c
    move v6, v2

    .line 235
    :goto_8
    if-ge v6, p3, :cond_f

    .line 236
    .line 237
    aget v7, p2, v6

    .line 238
    .line 239
    if-ltz v7, :cond_e

    .line 240
    .line 241
    if-lt v7, v3, :cond_d

    .line 242
    .line 243
    goto :goto_9

    .line 244
    :cond_d
    add-int/2addr v6, v0

    .line 245
    goto :goto_8

    .line 246
    :cond_e
    :goto_9
    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    new-array p2, v2, [Ljava/lang/Object;

    .line 251
    .line 252
    const-string p3, "provides a compact view action whose index is out of bounds."

    .line 253
    .line 254
    invoke-virtual {p1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    invoke-virtual {v4, p1, p2}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    goto :goto_d

    .line 262
    :cond_f
    :goto_a
    new-instance v1, Lee/k;

    .line 263
    .line 264
    invoke-direct {v1, p1}, Lee/k;-><init>(Landroid/content/Context;)V

    .line 265
    .line 266
    .line 267
    goto :goto_d

    .line 268
    :cond_10
    :goto_b
    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    new-array p2, v2, [Ljava/lang/Object;

    .line 273
    .line 274
    const-string p3, " doesn\'t provide any actions for compact view."

    .line 275
    .line 276
    invoke-virtual {p1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    invoke-virtual {v4, p1, p2}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    goto :goto_d

    .line 284
    :cond_11
    :goto_c
    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    new-array p2, v2, [Ljava/lang/Object;

    .line 289
    .line 290
    const-string p3, " doesn\'t provide any action."

    .line 291
    .line 292
    invoke-virtual {p1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object p1

    .line 296
    invoke-virtual {v4, p1, p2}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    :goto_d
    iput-object v1, p0, Lee/r;->j:Lee/k;

    .line 300
    .line 301
    new-instance p1, Lcom/apple/android/music/player/fragment/d;

    .line 302
    .line 303
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/player/fragment/d;-><init>(Ljava/lang/Object;I)V

    .line 304
    .line 305
    .line 306
    iput-object p1, p0, Lee/r;->l:Lcom/apple/android/music/player/fragment/d;

    .line 307
    .line 308
    return-void
.end method


# virtual methods
.method public final a(Lde/h;Lcom/google/android/gms/cast/CastDevice;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lee/r;->b:Lce/c;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    move-object v2, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v2, v1, Lce/c;->f:Lde/a;

    .line 9
    .line 10
    :goto_0
    iget-boolean v3, p0, Lee/r;->q:Z

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    if-nez v3, :cond_6

    .line 14
    .line 15
    if-eqz v1, :cond_6

    .line 16
    .line 17
    if-eqz v2, :cond_6

    .line 18
    .line 19
    iget-object v1, p0, Lee/r;->e:Lde/g;

    .line 20
    .line 21
    if-eqz v1, :cond_6

    .line 22
    .line 23
    if-eqz p1, :cond_6

    .line 24
    .line 25
    if-eqz p2, :cond_6

    .line 26
    .line 27
    iget-object v1, p0, Lee/r;->g:Landroid/content/ComponentName;

    .line 28
    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_1
    iput-object p1, p0, Lee/r;->n:Lde/h;

    .line 34
    .line 35
    iget-object v3, p0, Lee/r;->m:Lee/q;

    .line 36
    .line 37
    invoke-virtual {p1, v3}, Lde/h;->t(Lde/h$a;)V

    .line 38
    .line 39
    .line 40
    iput-object p2, p0, Lee/r;->o:Lcom/google/android/gms/cast/CastDevice;

    .line 41
    .line 42
    new-instance p1, Landroid/content/Intent;

    .line 43
    .line 44
    const-string p2, "android.intent.action.MEDIA_BUTTON"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    iget-object p2, p0, Lee/r;->a:Landroid/content/Context;

    .line 53
    .line 54
    const/high16 v3, 0x4000000

    .line 55
    .line 56
    invoke-static {p2, v4, p1, v3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-boolean v2, v2, Lde/a;->f:Z

    .line 61
    .line 62
    const/4 v3, 0x1

    .line 63
    if-eqz v2, :cond_5

    .line 64
    .line 65
    new-instance v2, Landroid/support/v4/media/session/MediaSessionCompat;

    .line 66
    .line 67
    invoke-direct {v2, p2, v1, p1}, Landroid/support/v4/media/session/MediaSessionCompat;-><init>(Landroid/content/Context;Landroid/content/ComponentName;Landroid/app/PendingIntent;)V

    .line 68
    .line 69
    .line 70
    iput-object v2, p0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 71
    .line 72
    invoke-virtual {p0, v4, v0}, Lee/r;->d(ILcom/google/android/gms/cast/MediaInfo;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lee/r;->o:Lcom/google/android/gms/cast/CastDevice;

    .line 76
    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    iget-object p1, p1, Lcom/google/android/gms/cast/CastDevice;->d:Ljava/lang/String;

    .line 80
    .line 81
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-nez p1, :cond_4

    .line 86
    .line 87
    new-instance p1, Landroid/os/Bundle;

    .line 88
    .line 89
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    iget-object v1, p0, Lee/r;->o:Lcom/google/android/gms/cast/CastDevice;

    .line 97
    .line 98
    iget-object v1, v1, Lcom/google/android/gms/cast/CastDevice;->d:Ljava/lang/String;

    .line 99
    .line 100
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const v4, 0x7f1402af

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, v4, v1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    sget-object v1, Landroid/support/v4/media/MediaMetadataCompat;->d:LF/a;

    .line 112
    .line 113
    const-string v4, "android.media.metadata.ALBUM_ARTIST"

    .line 114
    .line 115
    invoke-virtual {v1, v4}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-eqz v5, :cond_3

    .line 120
    .line 121
    invoke-virtual {v1, v4}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Ljava/lang/Integer;

    .line 126
    .line 127
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-ne v1, v3, :cond_2

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 135
    .line 136
    const-string p1, "The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String"

    .line 137
    .line 138
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw p0

    .line 142
    :cond_3
    :goto_1
    invoke-virtual {p1, v4, p2}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 143
    .line 144
    .line 145
    new-instance p2, Landroid/support/v4/media/MediaMetadataCompat;

    .line 146
    .line 147
    invoke-direct {p2, p1}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2, p2}, Landroid/support/v4/media/session/MediaSessionCompat;->d(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 151
    .line 152
    .line 153
    :cond_4
    new-instance p1, Lee/p;

    .line 154
    .line 155
    invoke-direct {p1, p0}, Lee/p;-><init>(Lee/r;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2, p1, v0}, Landroid/support/v4/media/session/MediaSessionCompat;->c(Landroid/support/v4/media/session/MediaSessionCompat$a;Landroid/os/Handler;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v2, v3}, Landroid/support/v4/media/session/MediaSessionCompat;->b(Z)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lee/r;->c:Lcom/google/android/gms/internal/cast/Z;

    .line 165
    .line 166
    invoke-virtual {p1, v2}, Lcom/google/android/gms/internal/cast/Z;->j1(Landroid/support/v4/media/session/MediaSessionCompat;)V

    .line 167
    .line 168
    .line 169
    :cond_5
    iput-boolean v3, p0, Lee/r;->q:Z

    .line 170
    .line 171
    invoke-virtual {p0}, Lee/r;->b()V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :cond_6
    :goto_2
    new-array p0, v4, [Ljava/lang/Object;

    .line 176
    .line 177
    const-string p1, "skip attaching media session"

    .line 178
    .line 179
    sget-object p2, Lee/r;->v:Lge/b;

    .line 180
    .line 181
    invoke-virtual {p2, p1, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    return-void
.end method

.method public final b()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lee/r;->n:Lde/h;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_7

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v1}, Lde/h;->z()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {v1}, Lde/h;->e()Lcom/google/android/gms/cast/MediaInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v1}, Lde/h;->m()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Lde/h;->d()Lbe/n;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    iget-object v4, v4, Lbe/n;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    move-object v3, v4

    .line 34
    :cond_1
    invoke-virtual {v0, v2, v3}, Lee/r;->d(ILcom/google/android/gms/cast/MediaInfo;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Lde/h;->j()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Lee/r;->h()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lee/r;->j()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    if-eqz v2, :cond_f

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    iget-object v3, v0, Lee/r;->j:Lee/k;

    .line 54
    .line 55
    if-eqz v3, :cond_e

    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    new-array v5, v4, [Ljava/lang/Object;

    .line 59
    .line 60
    sget-object v6, Lee/r;->v:Lge/b;

    .line 61
    .line 62
    const-string v7, "Update media notification."

    .line 63
    .line 64
    invoke-virtual {v6, v7, v5}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object v5, v0, Lee/r;->o:Lcom/google/android/gms/cast/CastDevice;

    .line 68
    .line 69
    iget-object v6, v0, Lee/r;->n:Lde/h;

    .line 70
    .line 71
    iget-object v7, v0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 72
    .line 73
    if-eqz v5, :cond_e

    .line 74
    .line 75
    if-eqz v6, :cond_e

    .line 76
    .line 77
    if-nez v7, :cond_3

    .line 78
    .line 79
    goto/16 :goto_6

    .line 80
    .line 81
    :cond_3
    invoke-virtual {v6}, Lde/h;->e()Lcom/google/android/gms/cast/MediaInfo;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    if-eqz v8, :cond_e

    .line 86
    .line 87
    iget-object v9, v8, Lcom/google/android/gms/cast/MediaInfo;->d:Lbe/k;

    .line 88
    .line 89
    if-eqz v9, :cond_e

    .line 90
    .line 91
    invoke-virtual {v6}, Lde/h;->g()Lbe/p;

    .line 92
    .line 93
    .line 94
    move-result-object v10

    .line 95
    const/4 v11, 0x2

    .line 96
    if-eqz v10, :cond_6

    .line 97
    .line 98
    iget v12, v10, Lbe/p;->M:I

    .line 99
    .line 100
    if-eq v12, v2, :cond_7

    .line 101
    .line 102
    if-eq v12, v11, :cond_7

    .line 103
    .line 104
    const/4 v13, 0x3

    .line 105
    if-eq v12, v13, :cond_7

    .line 106
    .line 107
    iget v12, v10, Lbe/p;->c:I

    .line 108
    .line 109
    iget-object v13, v10, Lbe/p;->Z:Landroid/util/SparseArray;

    .line 110
    .line 111
    invoke-virtual {v13, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v12

    .line 115
    check-cast v12, Ljava/lang/Integer;

    .line 116
    .line 117
    if-eqz v12, :cond_6

    .line 118
    .line 119
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 120
    .line 121
    .line 122
    move-result v13

    .line 123
    if-lez v13, :cond_4

    .line 124
    .line 125
    move v13, v2

    .line 126
    goto :goto_0

    .line 127
    :cond_4
    move v13, v4

    .line 128
    :goto_0
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result v12

    .line 132
    iget-object v10, v10, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 133
    .line 134
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 135
    .line 136
    .line 137
    move-result v10

    .line 138
    add-int/lit8 v10, v10, -0x1

    .line 139
    .line 140
    if-ge v12, v10, :cond_5

    .line 141
    .line 142
    move/from16 v20, v2

    .line 143
    .line 144
    :goto_1
    move/from16 v21, v13

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_5
    move/from16 v20, v4

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_6
    move/from16 v20, v4

    .line 151
    .line 152
    :goto_2
    move/from16 v21, v20

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_7
    move/from16 v20, v2

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :goto_3
    invoke-virtual {v6}, Lde/h;->h()I

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    if-ne v6, v11, :cond_8

    .line 163
    .line 164
    move v15, v2

    .line 165
    goto :goto_4

    .line 166
    :cond_8
    move v15, v4

    .line 167
    :goto_4
    new-instance v14, Lee/i;

    .line 168
    .line 169
    const-string v6, "com.google.android.gms.cast.metadata.TITLE"

    .line 170
    .line 171
    invoke-static {v2, v6}, Lbe/k;->b0(ILjava/lang/String;)V

    .line 172
    .line 173
    .line 174
    iget-object v10, v9, Lbe/k;->b:Landroid/os/Bundle;

    .line 175
    .line 176
    invoke-virtual {v10, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v17

    .line 180
    iget-object v6, v7, Landroid/support/v4/media/session/MediaSessionCompat;->a:Landroid/support/v4/media/session/MediaSessionCompat$f;

    .line 181
    .line 182
    iget-object v6, v6, Landroid/support/v4/media/session/MediaSessionCompat$c;->b:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 183
    .line 184
    iget v7, v8, Lcom/google/android/gms/cast/MediaInfo;->b:I

    .line 185
    .line 186
    iget-object v5, v5, Lcom/google/android/gms/cast/CastDevice;->d:Ljava/lang/String;

    .line 187
    .line 188
    move-object/from16 v18, v5

    .line 189
    .line 190
    move-object/from16 v19, v6

    .line 191
    .line 192
    move/from16 v16, v7

    .line 193
    .line 194
    invoke-direct/range {v14 .. v21}, Lee/i;-><init>(ZILjava/lang/String;Ljava/lang/String;Landroid/support/v4/media/session/MediaSessionCompat$Token;ZZ)V

    .line 195
    .line 196
    .line 197
    move-object/from16 v6, v17

    .line 198
    .line 199
    move-object/from16 v8, v18

    .line 200
    .line 201
    move/from16 v5, v20

    .line 202
    .line 203
    move/from16 v13, v21

    .line 204
    .line 205
    iget-object v10, v3, Lee/k;->m:Lee/i;

    .line 206
    .line 207
    if-eqz v10, :cond_9

    .line 208
    .line 209
    iget-boolean v11, v10, Lee/i;->b:Z

    .line 210
    .line 211
    if-ne v15, v11, :cond_9

    .line 212
    .line 213
    iget v11, v10, Lee/i;->c:I

    .line 214
    .line 215
    if-ne v7, v11, :cond_9

    .line 216
    .line 217
    iget-object v7, v10, Lee/i;->d:Ljava/lang/String;

    .line 218
    .line 219
    invoke-static {v6, v7}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    if-eqz v6, :cond_9

    .line 224
    .line 225
    iget-object v6, v10, Lee/i;->e:Ljava/lang/String;

    .line 226
    .line 227
    invoke-static {v8, v6}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    if-eqz v6, :cond_9

    .line 232
    .line 233
    iget-boolean v6, v10, Lee/i;->f:Z

    .line 234
    .line 235
    if-ne v5, v6, :cond_9

    .line 236
    .line 237
    iget-boolean v5, v10, Lee/i;->g:Z

    .line 238
    .line 239
    if-eq v13, v5, :cond_a

    .line 240
    .line 241
    :cond_9
    iput-object v14, v3, Lee/k;->m:Lee/i;

    .line 242
    .line 243
    invoke-virtual {v3}, Lee/k;->a()V

    .line 244
    .line 245
    .line 246
    :cond_a
    new-instance v5, Lee/j;

    .line 247
    .line 248
    iget-object v6, v3, Lee/k;->d:Lde/c;

    .line 249
    .line 250
    if-eqz v6, :cond_b

    .line 251
    .line 252
    iget-object v4, v3, Lee/k;->k:Lde/b;

    .line 253
    .line 254
    iget v4, v4, Lde/b;->a:I

    .line 255
    .line 256
    invoke-static {v9}, Lde/c;->a(Lbe/k;)Lme/a;

    .line 257
    .line 258
    .line 259
    move-result-object v4

    .line 260
    goto :goto_5

    .line 261
    :cond_b
    iget-object v6, v9, Lbe/k;->a:Ljava/util/ArrayList;

    .line 262
    .line 263
    if-eqz v6, :cond_c

    .line 264
    .line 265
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 266
    .line 267
    .line 268
    move-result v7

    .line 269
    if-nez v7, :cond_c

    .line 270
    .line 271
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v4

    .line 275
    check-cast v4, Lme/a;

    .line 276
    .line 277
    goto :goto_5

    .line 278
    :cond_c
    const/4 v4, 0x0

    .line 279
    :goto_5
    invoke-direct {v5, v4}, Lee/j;-><init>(Lme/a;)V

    .line 280
    .line 281
    .line 282
    iget-object v4, v3, Lee/k;->n:Lee/j;

    .line 283
    .line 284
    iget-object v6, v5, Lee/j;->a:Ljava/lang/Object;

    .line 285
    .line 286
    check-cast v6, Landroid/net/Uri;

    .line 287
    .line 288
    if-eqz v4, :cond_d

    .line 289
    .line 290
    iget-object v4, v4, Lee/j;->a:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast v4, Landroid/net/Uri;

    .line 293
    .line 294
    invoke-static {v6, v4}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v4

    .line 298
    if-nez v4, :cond_e

    .line 299
    .line 300
    :cond_d
    new-instance v4, Lee/h;

    .line 301
    .line 302
    invoke-direct {v4, v3, v5}, Lee/h;-><init>(Lee/k;Lee/j;)V

    .line 303
    .line 304
    .line 305
    iget-object v3, v3, Lee/k;->j:Lee/b;

    .line 306
    .line 307
    iput-object v4, v3, Lee/b;->e:Lee/a;

    .line 308
    .line 309
    invoke-virtual {v3, v6}, Lee/b;->a(Landroid/net/Uri;)V

    .line 310
    .line 311
    .line 312
    :cond_e
    :goto_6
    invoke-virtual {v1}, Lde/h;->m()Z

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    if-nez v1, :cond_f

    .line 317
    .line 318
    invoke-virtual {v0, v2}, Lee/r;->i(Z)V

    .line 319
    .line 320
    .line 321
    :cond_f
    :goto_7
    return-void
.end method

.method public final c(Landroid/graphics/Bitmap;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x2

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x1

    .line 14
    if-le v2, v3, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-gt v2, v3, :cond_2

    .line 21
    .line 22
    :cond_1
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 23
    .line 24
    invoke-static {v1, v1, p1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {p1, v2}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 30
    .line 31
    .line 32
    :cond_2
    iget-object p0, p0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 33
    .line 34
    if-nez p0, :cond_3

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    iget-object p0, p0, Landroid/support/v4/media/session/MediaSessionCompat;->b:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/support/v4/media/session/MediaControllerCompat;->b()Landroid/support/v4/media/MediaMetadataCompat;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    :goto_0
    if-nez p0, :cond_4

    .line 45
    .line 46
    new-instance p0, Landroid/support/v4/media/MediaMetadataCompat$b;

    .line 47
    .line 48
    invoke-direct {p0}, Landroid/support/v4/media/MediaMetadataCompat$b;-><init>()V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_4
    new-instance v2, Landroid/support/v4/media/MediaMetadataCompat$b;

    .line 53
    .line 54
    invoke-direct {v2, p0}, Landroid/support/v4/media/MediaMetadataCompat$b;-><init>(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 55
    .line 56
    .line 57
    move-object p0, v2

    .line 58
    :goto_1
    if-nez p2, :cond_5

    .line 59
    .line 60
    const-string p2, "android.media.metadata.DISPLAY_ICON"

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const-string p2, "android.media.metadata.ALBUM_ART"

    .line 64
    .line 65
    :goto_2
    sget-object v2, Landroid/support/v4/media/MediaMetadataCompat;->d:LF/a;

    .line 66
    .line 67
    invoke-virtual {v2, p2}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_7

    .line 72
    .line 73
    invoke-virtual {v2, p2}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Ljava/lang/Integer;

    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-ne v2, v1, :cond_6

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 87
    .line 88
    const-string p1, "The "

    .line 89
    .line 90
    const-string v0, " key cannot be used to put a Bitmap"

    .line 91
    .line 92
    invoke-static {p1, p2, v0}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw p0

    .line 100
    :cond_7
    :goto_3
    iget-object p0, p0, Landroid/support/v4/media/MediaMetadataCompat$b;->a:Landroid/os/Bundle;

    .line 101
    .line 102
    invoke-virtual {p0, p2, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 103
    .line 104
    .line 105
    new-instance p1, Landroid/support/v4/media/MediaMetadataCompat;

    .line 106
    .line 107
    invoke-direct {p1, p0}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, p1}, Landroid/support/v4/media/session/MediaSessionCompat;->d(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public final d(ILcom/google/android/gms/cast/MediaInfo;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    goto/16 :goto_12

    .line 12
    .line 13
    :cond_0
    new-instance v4, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v5, Landroid/support/v4/media/session/PlaybackStateCompat$d;

    .line 19
    .line 20
    invoke-direct {v5}, Landroid/support/v4/media/session/PlaybackStateCompat$d;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object v6, v0, Lee/r;->n:Lde/h;

    .line 24
    .line 25
    const/4 v7, 0x0

    .line 26
    if-eqz v6, :cond_e

    .line 27
    .line 28
    iget-object v10, v0, Lee/r;->j:Lee/k;

    .line 29
    .line 30
    if-nez v10, :cond_1

    .line 31
    .line 32
    goto/16 :goto_7

    .line 33
    .line 34
    :cond_1
    invoke-virtual {v6}, Lde/h;->z()I

    .line 35
    .line 36
    .line 37
    move-result v10

    .line 38
    if-eqz v10, :cond_2

    .line 39
    .line 40
    invoke-virtual {v6}, Lde/h;->l()Z

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    if-eqz v10, :cond_3

    .line 45
    .line 46
    :cond_2
    const-wide/16 v10, 0x0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    invoke-virtual {v6}, Lde/h;->b()J

    .line 50
    .line 51
    .line 52
    move-result-wide v10

    .line 53
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 54
    .line 55
    .line 56
    move-result-wide v12

    .line 57
    iput v1, v5, Landroid/support/v4/media/session/PlaybackStateCompat$d;->b:I

    .line 58
    .line 59
    iput-wide v10, v5, Landroid/support/v4/media/session/PlaybackStateCompat$d;->c:J

    .line 60
    .line 61
    iput-wide v12, v5, Landroid/support/v4/media/session/PlaybackStateCompat$d;->f:J

    .line 62
    .line 63
    const/high16 v6, 0x3f800000    # 1.0f

    .line 64
    .line 65
    iput v6, v5, Landroid/support/v4/media/session/PlaybackStateCompat$d;->d:F

    .line 66
    .line 67
    if-nez v1, :cond_4

    .line 68
    .line 69
    invoke-virtual {v5}, Landroid/support/v4/media/session/PlaybackStateCompat$d;->a()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    goto/16 :goto_8

    .line 74
    .line 75
    :cond_4
    iget-object v6, v0, Lee/r;->e:Lde/g;

    .line 76
    .line 77
    if-eqz v6, :cond_5

    .line 78
    .line 79
    iget-object v10, v6, Lde/g;->h0:Lde/L;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    move-object v10, v7

    .line 83
    :goto_1
    iget-object v11, v0, Lee/r;->n:Lde/h;

    .line 84
    .line 85
    if-eqz v11, :cond_6

    .line 86
    .line 87
    invoke-virtual {v11}, Lde/h;->l()Z

    .line 88
    .line 89
    .line 90
    move-result v11

    .line 91
    if-nez v11, :cond_6

    .line 92
    .line 93
    iget-object v11, v0, Lee/r;->n:Lde/h;

    .line 94
    .line 95
    invoke-virtual {v11}, Lde/h;->p()Z

    .line 96
    .line 97
    .line 98
    move-result v11

    .line 99
    if-eqz v11, :cond_7

    .line 100
    .line 101
    :cond_6
    const-wide/16 v11, 0x0

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_7
    const-wide/16 v11, 0x100

    .line 105
    .line 106
    :goto_2
    if-eqz v10, :cond_a

    .line 107
    .line 108
    invoke-static {v10}, Lee/s;->a(Lde/L;)Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    if-eqz v6, :cond_d

    .line 113
    .line 114
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v10

    .line 122
    if-eqz v10, :cond_d

    .line 123
    .line 124
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    check-cast v10, Lde/e;

    .line 129
    .line 130
    iget-object v13, v10, Lde/e;->a:Ljava/lang/String;

    .line 131
    .line 132
    const-string v14, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"

    .line 133
    .line 134
    invoke-static {v13, v14}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result v14

    .line 138
    if-nez v14, :cond_9

    .line 139
    .line 140
    const-string v14, "com.google.android.gms.cast.framework.action.SKIP_PREV"

    .line 141
    .line 142
    invoke-static {v13, v14}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 143
    .line 144
    .line 145
    move-result v14

    .line 146
    if-nez v14, :cond_9

    .line 147
    .line 148
    const-string v14, "com.google.android.gms.cast.framework.action.SKIP_NEXT"

    .line 149
    .line 150
    invoke-static {v13, v14}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 151
    .line 152
    .line 153
    move-result v14

    .line 154
    if-eqz v14, :cond_8

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_8
    invoke-virtual {v0, v5, v13, v10}, Lee/r;->f(Landroid/support/v4/media/session/PlaybackStateCompat$d;Ljava/lang/String;Lde/e;)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_9
    :goto_4
    invoke-virtual {v0, v13, v1, v4}, Lee/r;->e(Ljava/lang/String;ILandroid/os/Bundle;)J

    .line 162
    .line 163
    .line 164
    move-result-wide v13

    .line 165
    or-long v10, v11, v13

    .line 166
    .line 167
    move-wide v11, v10

    .line 168
    goto :goto_3

    .line 169
    :cond_a
    if-eqz v6, :cond_d

    .line 170
    .line 171
    iget-object v6, v6, Lde/g;->a:Ljava/util/ArrayList;

    .line 172
    .line 173
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 178
    .line 179
    .line 180
    move-result v10

    .line 181
    if-eqz v10, :cond_d

    .line 182
    .line 183
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    check-cast v10, Ljava/lang/String;

    .line 188
    .line 189
    const-string v13, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"

    .line 190
    .line 191
    invoke-static {v10, v13}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 192
    .line 193
    .line 194
    move-result v13

    .line 195
    if-nez v13, :cond_c

    .line 196
    .line 197
    const-string v13, "com.google.android.gms.cast.framework.action.SKIP_PREV"

    .line 198
    .line 199
    invoke-static {v10, v13}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 200
    .line 201
    .line 202
    move-result v13

    .line 203
    if-nez v13, :cond_c

    .line 204
    .line 205
    const-string v13, "com.google.android.gms.cast.framework.action.SKIP_NEXT"

    .line 206
    .line 207
    invoke-static {v10, v13}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 208
    .line 209
    .line 210
    move-result v13

    .line 211
    if-eqz v13, :cond_b

    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_b
    invoke-virtual {v0, v5, v10, v7}, Lee/r;->f(Landroid/support/v4/media/session/PlaybackStateCompat$d;Ljava/lang/String;Lde/e;)V

    .line 215
    .line 216
    .line 217
    goto :goto_5

    .line 218
    :cond_c
    :goto_6
    invoke-virtual {v0, v10, v1, v4}, Lee/r;->e(Ljava/lang/String;ILandroid/os/Bundle;)J

    .line 219
    .line 220
    .line 221
    move-result-wide v13

    .line 222
    or-long v10, v11, v13

    .line 223
    .line 224
    move-wide v11, v10

    .line 225
    goto :goto_5

    .line 226
    :cond_d
    iput-wide v11, v5, Landroid/support/v4/media/session/PlaybackStateCompat$d;->e:J

    .line 227
    .line 228
    invoke-virtual {v5}, Landroid/support/v4/media/session/PlaybackStateCompat$d;->a()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    goto :goto_8

    .line 233
    :cond_e
    :goto_7
    invoke-virtual {v5}, Landroid/support/v4/media/session/PlaybackStateCompat$d;->a()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 234
    .line 235
    .line 236
    move-result-object v5

    .line 237
    :goto_8
    iget-object v6, v3, Landroid/support/v4/media/session/MediaSessionCompat;->a:Landroid/support/v4/media/session/MediaSessionCompat$f;

    .line 238
    .line 239
    iput-object v5, v6, Landroid/support/v4/media/session/MediaSessionCompat$c;->f:Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 240
    .line 241
    iget-object v10, v6, Landroid/support/v4/media/session/MediaSessionCompat$c;->c:Ljava/lang/Object;

    .line 242
    .line 243
    monitor-enter v10

    .line 244
    :try_start_0
    iget-object v11, v6, Landroid/support/v4/media/session/MediaSessionCompat$c;->e:Landroid/os/RemoteCallbackList;

    .line 245
    .line 246
    invoke-virtual {v11}, Landroid/os/RemoteCallbackList;->beginBroadcast()I

    .line 247
    .line 248
    .line 249
    move-result v11

    .line 250
    const/4 v12, 0x1

    .line 251
    sub-int/2addr v11, v12

    .line 252
    :goto_9
    if-ltz v11, :cond_f

    .line 253
    .line 254
    iget-object v13, v6, Landroid/support/v4/media/session/MediaSessionCompat$c;->e:Landroid/os/RemoteCallbackList;

    .line 255
    .line 256
    invoke-virtual {v13, v11}, Landroid/os/RemoteCallbackList;->getBroadcastItem(I)Landroid/os/IInterface;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    check-cast v13, Landroid/support/v4/media/session/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 261
    .line 262
    :try_start_1
    invoke-interface {v13, v5}, Landroid/support/v4/media/session/a;->I3(Landroid/support/v4/media/session/PlaybackStateCompat;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 263
    .line 264
    .line 265
    goto :goto_a

    .line 266
    :catchall_0
    move-exception v0

    .line 267
    goto/16 :goto_13

    .line 268
    .line 269
    :catch_0
    :goto_a
    add-int/lit8 v11, v11, -0x1

    .line 270
    .line 271
    goto :goto_9

    .line 272
    :cond_f
    :try_start_2
    iget-object v11, v6, Landroid/support/v4/media/session/MediaSessionCompat$c;->e:Landroid/os/RemoteCallbackList;

    .line 273
    .line 274
    invoke-virtual {v11}, Landroid/os/RemoteCallbackList;->finishBroadcast()V

    .line 275
    .line 276
    .line 277
    monitor-exit v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 278
    iget-object v6, v6, Landroid/support/v4/media/session/MediaSessionCompat$c;->a:Landroid/media/session/MediaSession;

    .line 279
    .line 280
    iget-object v10, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->x:Landroid/media/session/PlaybackState;

    .line 281
    .line 282
    if-nez v10, :cond_12

    .line 283
    .line 284
    invoke-static {}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->d()Landroid/media/session/PlaybackState$Builder;

    .line 285
    .line 286
    .line 287
    move-result-object v13

    .line 288
    iget v10, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->d:F

    .line 289
    .line 290
    iget-wide v14, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->h:J

    .line 291
    .line 292
    move-wide/from16 v18, v14

    .line 293
    .line 294
    iget v14, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->a:I

    .line 295
    .line 296
    iget-wide v8, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->b:J

    .line 297
    .line 298
    move-wide v15, v8

    .line 299
    move/from16 v17, v10

    .line 300
    .line 301
    invoke-static/range {v13 .. v19}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->x(Landroid/media/session/PlaybackState$Builder;IJFJ)V

    .line 302
    .line 303
    .line 304
    iget-wide v8, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->c:J

    .line 305
    .line 306
    invoke-static {v13, v8, v9}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->u(Landroid/media/session/PlaybackState$Builder;J)V

    .line 307
    .line 308
    .line 309
    iget-wide v8, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->e:J

    .line 310
    .line 311
    invoke-static {v13, v8, v9}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->s(Landroid/media/session/PlaybackState$Builder;J)V

    .line 312
    .line 313
    .line 314
    iget-object v8, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->g:Ljava/lang/CharSequence;

    .line 315
    .line 316
    invoke-static {v13, v8}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->v(Landroid/media/session/PlaybackState$Builder;Ljava/lang/CharSequence;)V

    .line 317
    .line 318
    .line 319
    iget-object v8, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->j:Ljava/util/ArrayList;

    .line 320
    .line 321
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 322
    .line 323
    .line 324
    move-result-object v8

    .line 325
    :goto_b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 326
    .line 327
    .line 328
    move-result v9

    .line 329
    if-eqz v9, :cond_11

    .line 330
    .line 331
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    check-cast v9, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 336
    .line 337
    iget-object v10, v9, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;->e:Landroid/media/session/PlaybackState$CustomAction;

    .line 338
    .line 339
    if-nez v10, :cond_10

    .line 340
    .line 341
    iget v10, v9, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;->c:I

    .line 342
    .line 343
    iget-object v11, v9, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;->a:Ljava/lang/String;

    .line 344
    .line 345
    iget-object v14, v9, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;->b:Ljava/lang/CharSequence;

    .line 346
    .line 347
    invoke-static {v11, v14, v10}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->e(Ljava/lang/String;Ljava/lang/CharSequence;I)Landroid/media/session/PlaybackState$CustomAction$Builder;

    .line 348
    .line 349
    .line 350
    move-result-object v10

    .line 351
    iget-object v9, v9, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;->d:Landroid/os/Bundle;

    .line 352
    .line 353
    invoke-static {v10, v9}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->w(Landroid/media/session/PlaybackState$CustomAction$Builder;Landroid/os/Bundle;)V

    .line 354
    .line 355
    .line 356
    invoke-static {v10}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->b(Landroid/media/session/PlaybackState$CustomAction$Builder;)Landroid/media/session/PlaybackState$CustomAction;

    .line 357
    .line 358
    .line 359
    move-result-object v10

    .line 360
    :cond_10
    invoke-static {v13, v10}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->a(Landroid/media/session/PlaybackState$Builder;Landroid/media/session/PlaybackState$CustomAction;)V

    .line 361
    .line 362
    .line 363
    goto :goto_b

    .line 364
    :cond_11
    iget-wide v8, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->k:J

    .line 365
    .line 366
    invoke-static {v13, v8, v9}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->t(Landroid/media/session/PlaybackState$Builder;J)V

    .line 367
    .line 368
    .line 369
    iget-object v8, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->l:Landroid/os/Bundle;

    .line 370
    .line 371
    invoke-static {v13, v8}, Landroid/support/v4/media/session/PlaybackStateCompat$c;->b(Landroid/media/session/PlaybackState$Builder;Landroid/os/Bundle;)V

    .line 372
    .line 373
    .line 374
    invoke-static {v13}, Landroid/support/v4/media/session/PlaybackStateCompat$b;->c(Landroid/media/session/PlaybackState$Builder;)Landroid/media/session/PlaybackState;

    .line 375
    .line 376
    .line 377
    move-result-object v8

    .line 378
    iput-object v8, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->x:Landroid/media/session/PlaybackState;

    .line 379
    .line 380
    :cond_12
    iget-object v5, v5, Landroid/support/v4/media/session/PlaybackStateCompat;->x:Landroid/media/session/PlaybackState;

    .line 381
    .line 382
    invoke-virtual {v6, v5}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    .line 383
    .line 384
    .line 385
    iget-object v5, v0, Lee/r;->e:Lde/g;

    .line 386
    .line 387
    if-eqz v5, :cond_13

    .line 388
    .line 389
    iget-boolean v6, v5, Lde/g;->i0:Z

    .line 390
    .line 391
    if-eqz v6, :cond_13

    .line 392
    .line 393
    const-string v6, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 394
    .line 395
    invoke-virtual {v4, v6, v12}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 396
    .line 397
    .line 398
    :cond_13
    if-eqz v5, :cond_14

    .line 399
    .line 400
    iget-boolean v5, v5, Lde/g;->j0:Z

    .line 401
    .line 402
    if-eqz v5, :cond_14

    .line 403
    .line 404
    const-string v5, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 405
    .line 406
    invoke-virtual {v4, v5, v12}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 407
    .line 408
    .line 409
    :cond_14
    const-string v5, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 410
    .line 411
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 412
    .line 413
    .line 414
    move-result v5

    .line 415
    if-nez v5, :cond_15

    .line 416
    .line 417
    const-string v5, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 418
    .line 419
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 420
    .line 421
    .line 422
    move-result v5

    .line 423
    if-eqz v5, :cond_16

    .line 424
    .line 425
    :cond_15
    iget-object v5, v3, Landroid/support/v4/media/session/MediaSessionCompat;->a:Landroid/support/v4/media/session/MediaSessionCompat$f;

    .line 426
    .line 427
    iget-object v5, v5, Landroid/support/v4/media/session/MediaSessionCompat$c;->a:Landroid/media/session/MediaSession;

    .line 428
    .line 429
    invoke-virtual {v5, v4}, Landroid/media/session/MediaSession;->setExtras(Landroid/os/Bundle;)V

    .line 430
    .line 431
    .line 432
    :cond_16
    if-eqz v1, :cond_23

    .line 433
    .line 434
    iget-object v1, v0, Lee/r;->n:Lde/h;

    .line 435
    .line 436
    const/4 v4, 0x0

    .line 437
    if-eqz v1, :cond_18

    .line 438
    .line 439
    iget-object v1, v0, Lee/r;->f:Landroid/content/ComponentName;

    .line 440
    .line 441
    if-nez v1, :cond_17

    .line 442
    .line 443
    move-object v1, v7

    .line 444
    goto :goto_c

    .line 445
    :cond_17
    new-instance v5, Landroid/content/Intent;

    .line 446
    .line 447
    invoke-direct {v5}, Landroid/content/Intent;-><init>()V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v5, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 451
    .line 452
    .line 453
    iget-object v1, v0, Lee/r;->a:Landroid/content/Context;

    .line 454
    .line 455
    const/high16 v6, 0xc000000

    .line 456
    .line 457
    invoke-static {v1, v4, v5, v6}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    :goto_c
    if-eqz v1, :cond_18

    .line 462
    .line 463
    iget-object v3, v3, Landroid/support/v4/media/session/MediaSessionCompat;->a:Landroid/support/v4/media/session/MediaSessionCompat$f;

    .line 464
    .line 465
    iget-object v3, v3, Landroid/support/v4/media/session/MediaSessionCompat$c;->a:Landroid/media/session/MediaSession;

    .line 466
    .line 467
    invoke-virtual {v3, v1}, Landroid/media/session/MediaSession;->setSessionActivity(Landroid/app/PendingIntent;)V

    .line 468
    .line 469
    .line 470
    :cond_18
    iget-object v1, v0, Lee/r;->n:Lde/h;

    .line 471
    .line 472
    if-eqz v1, :cond_22

    .line 473
    .line 474
    iget-object v3, v0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 475
    .line 476
    if-eqz v3, :cond_22

    .line 477
    .line 478
    if-eqz v2, :cond_22

    .line 479
    .line 480
    iget-object v5, v2, Lcom/google/android/gms/cast/MediaInfo;->d:Lbe/k;

    .line 481
    .line 482
    if-eqz v5, :cond_22

    .line 483
    .line 484
    invoke-virtual {v1}, Lde/h;->l()Z

    .line 485
    .line 486
    .line 487
    move-result v1

    .line 488
    if-eqz v1, :cond_19

    .line 489
    .line 490
    const-wide/16 v8, 0x0

    .line 491
    .line 492
    goto :goto_d

    .line 493
    :cond_19
    iget-wide v8, v2, Lcom/google/android/gms/cast/MediaInfo;->e:J

    .line 494
    .line 495
    :goto_d
    const-string v1, "com.google.android.gms.cast.metadata.TITLE"

    .line 496
    .line 497
    invoke-static {v12, v1}, Lbe/k;->b0(ILjava/lang/String;)V

    .line 498
    .line 499
    .line 500
    iget-object v2, v5, Lbe/k;->b:Landroid/os/Bundle;

    .line 501
    .line 502
    invoke-virtual {v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    const-string v2, "com.google.android.gms.cast.metadata.SUBTITLE"

    .line 507
    .line 508
    invoke-static {v12, v2}, Lbe/k;->b0(ILjava/lang/String;)V

    .line 509
    .line 510
    .line 511
    iget-object v6, v5, Lbe/k;->b:Landroid/os/Bundle;

    .line 512
    .line 513
    invoke-virtual {v6, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    iget-object v6, v0, Lee/r;->p:Landroid/support/v4/media/session/MediaSessionCompat;

    .line 518
    .line 519
    if-nez v6, :cond_1a

    .line 520
    .line 521
    move-object v6, v7

    .line 522
    goto :goto_e

    .line 523
    :cond_1a
    iget-object v6, v6, Landroid/support/v4/media/session/MediaSessionCompat;->b:Landroid/support/v4/media/session/MediaControllerCompat;

    .line 524
    .line 525
    invoke-virtual {v6}, Landroid/support/v4/media/session/MediaControllerCompat;->b()Landroid/support/v4/media/MediaMetadataCompat;

    .line 526
    .line 527
    .line 528
    move-result-object v6

    .line 529
    :goto_e
    if-nez v6, :cond_1b

    .line 530
    .line 531
    new-instance v6, Landroid/support/v4/media/MediaMetadataCompat$b;

    .line 532
    .line 533
    invoke-direct {v6}, Landroid/support/v4/media/MediaMetadataCompat$b;-><init>()V

    .line 534
    .line 535
    .line 536
    goto :goto_f

    .line 537
    :cond_1b
    new-instance v10, Landroid/support/v4/media/MediaMetadataCompat$b;

    .line 538
    .line 539
    invoke-direct {v10, v6}, Landroid/support/v4/media/MediaMetadataCompat$b;-><init>(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 540
    .line 541
    .line 542
    move-object v6, v10

    .line 543
    :goto_f
    const-string v10, "android.media.metadata.DURATION"

    .line 544
    .line 545
    sget-object v11, Landroid/support/v4/media/MediaMetadataCompat;->d:LF/a;

    .line 546
    .line 547
    invoke-virtual {v11, v10}, LF/b0;->containsKey(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v12

    .line 551
    if-eqz v12, :cond_1d

    .line 552
    .line 553
    invoke-virtual {v11, v10}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v11

    .line 557
    check-cast v11, Ljava/lang/Integer;

    .line 558
    .line 559
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 560
    .line 561
    .line 562
    move-result v11

    .line 563
    if-nez v11, :cond_1c

    .line 564
    .line 565
    goto :goto_10

    .line 566
    :cond_1c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 567
    .line 568
    const-string v1, "The android.media.metadata.DURATION key cannot be used to put a long"

    .line 569
    .line 570
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 571
    .line 572
    .line 573
    throw v0

    .line 574
    :cond_1d
    :goto_10
    iget-object v11, v6, Landroid/support/v4/media/MediaMetadataCompat$b;->a:Landroid/os/Bundle;

    .line 575
    .line 576
    invoke-virtual {v11, v10, v8, v9}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 577
    .line 578
    .line 579
    if-eqz v1, :cond_1e

    .line 580
    .line 581
    const-string v8, "android.media.metadata.TITLE"

    .line 582
    .line 583
    invoke-virtual {v6, v8, v1}, Landroid/support/v4/media/MediaMetadataCompat$b;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    const-string v8, "android.media.metadata.DISPLAY_TITLE"

    .line 587
    .line 588
    invoke-virtual {v6, v8, v1}, Landroid/support/v4/media/MediaMetadataCompat$b;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 589
    .line 590
    .line 591
    :cond_1e
    if-eqz v2, :cond_1f

    .line 592
    .line 593
    const-string v1, "android.media.metadata.DISPLAY_SUBTITLE"

    .line 594
    .line 595
    invoke-virtual {v6, v1, v2}, Landroid/support/v4/media/MediaMetadataCompat$b;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    :cond_1f
    new-instance v1, Landroid/support/v4/media/MediaMetadataCompat;

    .line 599
    .line 600
    iget-object v2, v6, Landroid/support/v4/media/MediaMetadataCompat$b;->a:Landroid/os/Bundle;

    .line 601
    .line 602
    invoke-direct {v1, v2}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 603
    .line 604
    .line 605
    invoke-virtual {v3, v1}, Landroid/support/v4/media/session/MediaSessionCompat;->d(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 606
    .line 607
    .line 608
    invoke-virtual {v0, v5}, Lee/r;->g(Lbe/k;)Landroid/net/Uri;

    .line 609
    .line 610
    .line 611
    move-result-object v1

    .line 612
    if-eqz v1, :cond_20

    .line 613
    .line 614
    iget-object v2, v0, Lee/r;->h:Lee/b;

    .line 615
    .line 616
    invoke-virtual {v2, v1}, Lee/b;->a(Landroid/net/Uri;)V

    .line 617
    .line 618
    .line 619
    goto :goto_11

    .line 620
    :cond_20
    invoke-virtual {v0, v7, v4}, Lee/r;->c(Landroid/graphics/Bitmap;I)V

    .line 621
    .line 622
    .line 623
    :goto_11
    invoke-virtual {v0, v5}, Lee/r;->g(Lbe/k;)Landroid/net/Uri;

    .line 624
    .line 625
    .line 626
    move-result-object v1

    .line 627
    if-eqz v1, :cond_21

    .line 628
    .line 629
    iget-object v0, v0, Lee/r;->i:Lee/b;

    .line 630
    .line 631
    invoke-virtual {v0, v1}, Lee/b;->a(Landroid/net/Uri;)V

    .line 632
    .line 633
    .line 634
    return-void

    .line 635
    :cond_21
    const/4 v1, 0x3

    .line 636
    invoke-virtual {v0, v7, v1}, Lee/r;->c(Landroid/graphics/Bitmap;I)V

    .line 637
    .line 638
    .line 639
    :cond_22
    :goto_12
    return-void

    .line 640
    :cond_23
    new-instance v0, Landroid/os/Bundle;

    .line 641
    .line 642
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 643
    .line 644
    .line 645
    new-instance v1, Landroid/support/v4/media/MediaMetadataCompat;

    .line 646
    .line 647
    invoke-direct {v1, v0}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 648
    .line 649
    .line 650
    invoke-virtual {v3, v1}, Landroid/support/v4/media/session/MediaSessionCompat;->d(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 651
    .line 652
    .line 653
    return-void

    .line 654
    :goto_13
    :try_start_3
    monitor-exit v10
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 655
    throw v0
.end method

.method public final e(Ljava/lang/String;ILandroid/os/Bundle;)J
    .locals 9

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, -0x3855de4e

    .line 6
    .line 7
    .line 8
    const/4 v2, -0x1

    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x1

    .line 11
    if-eq v0, v1, :cond_2

    .line 12
    .line 13
    const v1, -0x3854c70e

    .line 14
    .line 15
    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const v1, 0xe0a3765

    .line 19
    .line 20
    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string v0, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_3

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const-string v0, "com.google.android.gms.cast.framework.action.SKIP_PREV"

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    move p1, v4

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    const-string v0, "com.google.android.gms.cast.framework.action.SKIP_NEXT"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    move p1, v3

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    :goto_0
    move p1, v2

    .line 55
    :goto_1
    if-eqz p1, :cond_e

    .line 56
    .line 57
    const-wide/16 v0, 0x0

    .line 58
    .line 59
    if-eq p1, v4, :cond_9

    .line 60
    .line 61
    if-eq p1, v3, :cond_4

    .line 62
    .line 63
    return-wide v0

    .line 64
    :cond_4
    iget-object p0, p0, Lee/r;->n:Lde/h;

    .line 65
    .line 66
    if-eqz p0, :cond_8

    .line 67
    .line 68
    invoke-virtual {p0}, Lde/h;->j()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_5

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_5
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    iget-wide p1, p0, Lbe/p;->h:J

    .line 83
    .line 84
    const-wide/16 v5, 0x40

    .line 85
    .line 86
    and-long/2addr p1, v5

    .line 87
    cmp-long p1, p1, v0

    .line 88
    .line 89
    if-eqz p1, :cond_6

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_6
    iget p1, p0, Lbe/p;->M:I

    .line 93
    .line 94
    if-nez p1, :cond_7

    .line 95
    .line 96
    iget p1, p0, Lbe/p;->c:I

    .line 97
    .line 98
    iget-object p2, p0, Lbe/p;->Z:Landroid/util/SparseArray;

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Ljava/lang/Integer;

    .line 105
    .line 106
    if-eqz p1, :cond_8

    .line 107
    .line 108
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    iget-object p0, p0, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    add-int/2addr p0, v2

    .line 119
    if-ge p1, p0, :cond_8

    .line 120
    .line 121
    :cond_7
    :goto_2
    const-wide/16 p0, 0x20

    .line 122
    .line 123
    return-wide p0

    .line 124
    :cond_8
    :goto_3
    const-string p0, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 125
    .line 126
    invoke-virtual {p3, p0, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 127
    .line 128
    .line 129
    return-wide v0

    .line 130
    :cond_9
    iget-object p0, p0, Lee/r;->n:Lde/h;

    .line 131
    .line 132
    if-eqz p0, :cond_d

    .line 133
    .line 134
    invoke-virtual {p0}, Lde/h;->j()Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-nez p1, :cond_a

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_a
    invoke-virtual {p0}, Lde/h;->g()Lbe/p;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-wide p1, p0, Lbe/p;->h:J

    .line 149
    .line 150
    const-wide/16 v2, 0x80

    .line 151
    .line 152
    and-long/2addr p1, v2

    .line 153
    cmp-long p1, p1, v0

    .line 154
    .line 155
    if-eqz p1, :cond_b

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_b
    iget p1, p0, Lbe/p;->M:I

    .line 159
    .line 160
    if-nez p1, :cond_c

    .line 161
    .line 162
    iget p1, p0, Lbe/p;->c:I

    .line 163
    .line 164
    iget-object p0, p0, Lbe/p;->Z:Landroid/util/SparseArray;

    .line 165
    .line 166
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    check-cast p0, Ljava/lang/Integer;

    .line 171
    .line 172
    if-eqz p0, :cond_d

    .line 173
    .line 174
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 175
    .line 176
    .line 177
    move-result p0

    .line 178
    if-lez p0, :cond_d

    .line 179
    .line 180
    :cond_c
    :goto_4
    const-wide/16 p0, 0x10

    .line 181
    .line 182
    return-wide p0

    .line 183
    :cond_d
    :goto_5
    const-string p0, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 184
    .line 185
    invoke-virtual {p3, p0, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 186
    .line 187
    .line 188
    return-wide v0

    .line 189
    :cond_e
    const/4 p0, 0x3

    .line 190
    if-ne p2, p0, :cond_f

    .line 191
    .line 192
    const-wide/16 p1, 0x202

    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_f
    const-wide/16 p0, 0x200

    .line 196
    .line 197
    move-wide v7, p0

    .line 198
    move p0, p2

    .line 199
    move-wide p1, v7

    .line 200
    :goto_6
    if-eq p0, v3, :cond_10

    .line 201
    .line 202
    return-wide p1

    .line 203
    :cond_10
    const-wide/16 p0, 0x204

    .line 204
    .line 205
    return-wide p0
.end method

.method public final f(Landroid/support/v4/media/session/PlaybackStateCompat$d;Ljava/lang/String;Lde/e;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x1

    .line 12
    const-string v5, "com.google.android.gms.cast.framework.action.REWIND"

    .line 13
    .line 14
    const/4 v6, 0x2

    .line 15
    const-string v7, "com.google.android.gms.cast.framework.action.STOP_CASTING"

    .line 16
    .line 17
    const-string v9, "com.google.android.gms.cast.framework.action.DISCONNECT"

    .line 18
    .line 19
    const-string v10, "com.google.android.gms.cast.framework.action.FORWARD"

    .line 20
    .line 21
    sparse-switch v3, :sswitch_data_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :sswitch_0
    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    goto :goto_1

    .line 33
    :sswitch_1
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    const/4 v3, 0x3

    .line 40
    goto :goto_1

    .line 41
    :sswitch_2
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    move v3, v6

    .line 48
    goto :goto_1

    .line 49
    :sswitch_3
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    move v3, v4

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    :goto_0
    const/4 v3, -0x1

    .line 58
    :goto_1
    iget-object v15, v0, Lee/r;->a:Landroid/content/Context;

    .line 59
    .line 60
    const-wide/16 v16, 0x2710

    .line 61
    .line 62
    iget-object v11, v0, Lee/r;->e:Lde/g;

    .line 63
    .line 64
    const-string v12, "You must specify an action to build a CustomAction"

    .line 65
    .line 66
    const-wide/16 v18, 0x7530

    .line 67
    .line 68
    const-string v13, "You must specify a name to build a CustomAction"

    .line 69
    .line 70
    const-string v14, "You must specify an icon resource id to build a CustomAction"

    .line 71
    .line 72
    const/4 v8, 0x0

    .line 73
    if-eqz v3, :cond_17

    .line 74
    .line 75
    if-eq v3, v4, :cond_e

    .line 76
    .line 77
    if-eq v3, v6, :cond_9

    .line 78
    .line 79
    const/4 v4, 0x3

    .line 80
    if-eq v3, v4, :cond_4

    .line 81
    .line 82
    if-eqz v2, :cond_20

    .line 83
    .line 84
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-nez v0, :cond_3

    .line 89
    .line 90
    iget-object v0, v2, Lde/e;->c:Ljava/lang/String;

    .line 91
    .line 92
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-nez v3, :cond_2

    .line 97
    .line 98
    iget v2, v2, Lde/e;->b:I

    .line 99
    .line 100
    if-eqz v2, :cond_1

    .line 101
    .line 102
    new-instance v3, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 103
    .line 104
    invoke-direct {v3, v1, v0, v2, v8}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;ILandroid/os/Bundle;)V

    .line 105
    .line 106
    .line 107
    move-object v8, v3

    .line 108
    goto/16 :goto_a

    .line 109
    .line 110
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 111
    .line 112
    invoke-direct {v0, v14}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw v0

    .line 116
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 117
    .line 118
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v0

    .line 122
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 123
    .line 124
    invoke-direct {v0, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw v0

    .line 128
    :cond_4
    iget-object v1, v0, Lee/r;->u:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 129
    .line 130
    if-nez v1, :cond_8

    .line 131
    .line 132
    if-eqz v11, :cond_8

    .line 133
    .line 134
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    iget v2, v11, Lde/g;->g0:I

    .line 139
    .line 140
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-nez v2, :cond_7

    .line 149
    .line 150
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-nez v2, :cond_6

    .line 155
    .line 156
    iget v2, v11, Lde/g;->Q:I

    .line 157
    .line 158
    if-eqz v2, :cond_5

    .line 159
    .line 160
    new-instance v3, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 161
    .line 162
    invoke-direct {v3, v9, v1, v2, v8}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;ILandroid/os/Bundle;)V

    .line 163
    .line 164
    .line 165
    iput-object v3, v0, Lee/r;->u:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 169
    .line 170
    invoke-direct {v0, v14}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw v0

    .line 174
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 175
    .line 176
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw v0

    .line 180
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 181
    .line 182
    invoke-direct {v0, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw v0

    .line 186
    :cond_8
    :goto_2
    iget-object v8, v0, Lee/r;->u:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 187
    .line 188
    goto/16 :goto_a

    .line 189
    .line 190
    :cond_9
    iget-object v1, v0, Lee/r;->t:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 191
    .line 192
    if-nez v1, :cond_d

    .line 193
    .line 194
    if-eqz v11, :cond_d

    .line 195
    .line 196
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    iget v2, v11, Lde/g;->g0:I

    .line 201
    .line 202
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    if-nez v2, :cond_c

    .line 211
    .line 212
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    if-nez v2, :cond_b

    .line 217
    .line 218
    iget v2, v11, Lde/g;->Q:I

    .line 219
    .line 220
    if-eqz v2, :cond_a

    .line 221
    .line 222
    new-instance v3, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 223
    .line 224
    invoke-direct {v3, v7, v1, v2, v8}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;ILandroid/os/Bundle;)V

    .line 225
    .line 226
    .line 227
    iput-object v3, v0, Lee/r;->t:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 228
    .line 229
    goto :goto_3

    .line 230
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 231
    .line 232
    invoke-direct {v0, v14}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw v0

    .line 236
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 237
    .line 238
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw v0

    .line 242
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 243
    .line 244
    invoke-direct {v0, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw v0

    .line 248
    :cond_d
    :goto_3
    iget-object v8, v0, Lee/r;->t:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 249
    .line 250
    goto/16 :goto_a

    .line 251
    .line 252
    :cond_e
    iget-object v1, v0, Lee/r;->s:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 253
    .line 254
    if-nez v1, :cond_16

    .line 255
    .line 256
    if-eqz v11, :cond_16

    .line 257
    .line 258
    sget-object v1, Lee/s;->a:Lge/b;

    .line 259
    .line 260
    iget-wide v1, v11, Lde/g;->c:J

    .line 261
    .line 262
    cmp-long v3, v1, v16

    .line 263
    .line 264
    if-nez v3, :cond_f

    .line 265
    .line 266
    iget v4, v11, Lde/g;->e0:I

    .line 267
    .line 268
    goto :goto_4

    .line 269
    :cond_f
    cmp-long v4, v1, v18

    .line 270
    .line 271
    if-eqz v4, :cond_10

    .line 272
    .line 273
    iget v4, v11, Lde/g;->d0:I

    .line 274
    .line 275
    goto :goto_4

    .line 276
    :cond_10
    iget v4, v11, Lde/g;->f0:I

    .line 277
    .line 278
    :goto_4
    if-nez v3, :cond_11

    .line 279
    .line 280
    iget v1, v11, Lde/g;->L:I

    .line 281
    .line 282
    goto :goto_5

    .line 283
    :cond_11
    cmp-long v1, v1, v18

    .line 284
    .line 285
    if-eqz v1, :cond_12

    .line 286
    .line 287
    iget v1, v11, Lde/g;->H:I

    .line 288
    .line 289
    goto :goto_5

    .line 290
    :cond_12
    iget v1, v11, Lde/g;->M:I

    .line 291
    .line 292
    :goto_5
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    if-nez v3, :cond_15

    .line 305
    .line 306
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 307
    .line 308
    .line 309
    move-result v3

    .line 310
    if-nez v3, :cond_14

    .line 311
    .line 312
    if-eqz v1, :cond_13

    .line 313
    .line 314
    new-instance v3, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 315
    .line 316
    invoke-direct {v3, v5, v2, v1, v8}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;ILandroid/os/Bundle;)V

    .line 317
    .line 318
    .line 319
    iput-object v3, v0, Lee/r;->s:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 320
    .line 321
    goto :goto_6

    .line 322
    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 323
    .line 324
    invoke-direct {v0, v14}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    throw v0

    .line 328
    :cond_14
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 329
    .line 330
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    throw v0

    .line 334
    :cond_15
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 335
    .line 336
    invoke-direct {v0, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    throw v0

    .line 340
    :cond_16
    :goto_6
    iget-object v8, v0, Lee/r;->s:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 341
    .line 342
    goto :goto_a

    .line 343
    :cond_17
    iget-object v1, v0, Lee/r;->r:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 344
    .line 345
    if-nez v1, :cond_1f

    .line 346
    .line 347
    if-eqz v11, :cond_1f

    .line 348
    .line 349
    sget-object v1, Lee/s;->a:Lge/b;

    .line 350
    .line 351
    iget-wide v1, v11, Lde/g;->c:J

    .line 352
    .line 353
    cmp-long v3, v1, v16

    .line 354
    .line 355
    if-nez v3, :cond_18

    .line 356
    .line 357
    iget v4, v11, Lde/g;->b0:I

    .line 358
    .line 359
    goto :goto_7

    .line 360
    :cond_18
    cmp-long v4, v1, v18

    .line 361
    .line 362
    if-eqz v4, :cond_19

    .line 363
    .line 364
    iget v4, v11, Lde/g;->a0:I

    .line 365
    .line 366
    goto :goto_7

    .line 367
    :cond_19
    iget v4, v11, Lde/g;->c0:I

    .line 368
    .line 369
    :goto_7
    if-nez v3, :cond_1a

    .line 370
    .line 371
    iget v1, v11, Lde/g;->x:I

    .line 372
    .line 373
    goto :goto_8

    .line 374
    :cond_1a
    cmp-long v1, v1, v18

    .line 375
    .line 376
    if-eqz v1, :cond_1b

    .line 377
    .line 378
    iget v1, v11, Lde/g;->l:I

    .line 379
    .line 380
    goto :goto_8

    .line 381
    :cond_1b
    iget v1, v11, Lde/g;->y:I

    .line 382
    .line 383
    :goto_8
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 392
    .line 393
    .line 394
    move-result v3

    .line 395
    if-nez v3, :cond_1e

    .line 396
    .line 397
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 398
    .line 399
    .line 400
    move-result v3

    .line 401
    if-nez v3, :cond_1d

    .line 402
    .line 403
    if-eqz v1, :cond_1c

    .line 404
    .line 405
    new-instance v3, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 406
    .line 407
    invoke-direct {v3, v10, v2, v1, v8}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;ILandroid/os/Bundle;)V

    .line 408
    .line 409
    .line 410
    iput-object v3, v0, Lee/r;->r:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 411
    .line 412
    goto :goto_9

    .line 413
    :cond_1c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 414
    .line 415
    invoke-direct {v0, v14}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    throw v0

    .line 419
    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 420
    .line 421
    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    throw v0

    .line 425
    :cond_1e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 426
    .line 427
    invoke-direct {v0, v12}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    throw v0

    .line 431
    :cond_1f
    :goto_9
    iget-object v8, v0, Lee/r;->r:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 432
    .line 433
    :cond_20
    :goto_a
    if-eqz v8, :cond_21

    .line 434
    .line 435
    move-object/from16 v0, p1

    .line 436
    .line 437
    iget-object v0, v0, Landroid/support/v4/media/session/PlaybackStateCompat$d;->a:Ljava/util/ArrayList;

    .line 438
    .line 439
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    :cond_21
    return-void

    .line 443
    :sswitch_data_0
    .sparse-switch
        -0x655132e4 -> :sswitch_3
        -0x27d32f79 -> :sswitch_2
        -0x76b6783 -> :sswitch_1
        0x51303e64 -> :sswitch_0
    .end sparse-switch
.end method

.method public final g(Lbe/k;)Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object p0, p0, Lee/r;->b:Lce/c;

    .line 2
    .line 3
    iget-object p0, p0, Lce/c;->f:Lde/a;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    move-object p0, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lde/a;->a0()Lde/c;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-static {p1}, Lde/c;->a(Lbe/k;)Lme/a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iget-object p0, p1, Lbe/k;->a:Ljava/util/ArrayList;

    .line 22
    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_2

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    iget-object p1, p1, Lbe/k;->a:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lme/a;

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object p0, v0

    .line 42
    :goto_1
    if-nez p0, :cond_3

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_3
    iget-object p0, p0, Lme/a;->b:Landroid/net/Uri;

    .line 46
    .line 47
    return-object p0
.end method

.method public final h()V
    .locals 3

    .line 1
    iget-object p0, p0, Lee/r;->j:Lee/k;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    new-array v0, v0, [Ljava/lang/Object;

    .line 7
    .line 8
    sget-object v1, Lee/r;->v:Lge/b;

    .line 9
    .line 10
    const-string v2, "Stopping media notification."

    .line 11
    .line 12
    invoke-virtual {v1, v2, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lee/k;->j:Lee/b;

    .line 16
    .line 17
    invoke-virtual {v0}, Lee/b;->b()V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput-object v1, v0, Lee/b;->e:Lee/a;

    .line 22
    .line 23
    iget-object p0, p0, Lee/k;->b:Landroid/app/NotificationManager;

    .line 24
    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const-string v0, "castMediaNotification"

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-virtual {p0, v0, v1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final i(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lee/r;->b:Lce/c;

    .line 2
    .line 3
    iget-boolean v0, v0, Lce/c;->g:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lee/r;->l:Lcom/apple/android/music/player/fragment/d;

    .line 9
    .line 10
    iget-object v1, p0, Lee/r;->k:Lcom/google/android/gms/internal/cast/s0;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    new-instance v2, Landroid/content/Intent;

    .line 18
    .line 19
    const-class v3, Lcom/google/android/gms/cast/framework/ReconnectionService;

    .line 20
    .line 21
    iget-object p0, p0, Lee/r;->a:Landroid/content/Context;

    .line 22
    .line 23
    invoke-direct {v2, p0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p0, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catch_0
    if-eqz p1, :cond_2

    .line 38
    .line 39
    const-wide/16 p0, 0x3e8

    .line 40
    .line 41
    invoke-virtual {v1, v0, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    return-void
.end method

.method public final j()V
    .locals 2

    .line 1
    iget-object v0, p0, Lee/r;->b:Lce/c;

    .line 2
    .line 3
    iget-boolean v0, v0, Lce/c;->g:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lee/r;->k:Lcom/google/android/gms/internal/cast/s0;

    .line 9
    .line 10
    iget-object v1, p0, Lee/r;->l:Lcom/apple/android/music/player/fragment/d;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Landroid/content/Intent;

    .line 16
    .line 17
    const-class v1, Lcom/google/android/gms/cast/framework/ReconnectionService;

    .line 18
    .line 19
    iget-object p0, p0, Lee/r;->a:Landroid/content/Context;

    .line 20
    .line 21
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z

    .line 32
    .line 33
    .line 34
    return-void
.end method

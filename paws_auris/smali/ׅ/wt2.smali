.class public final Lׅ/wt2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final o:Lׅ/sn0;


# instance fields
.field public final A:Lׅ/np1;

.field public final B:Lcom/google/android/gms/cast/framework/CastOptions;

.field public H:Lׅ/hd1;

.field public final K:Lׅ/ad2;

.field public O:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

.field public P:Lׅ/ft0;

.field public final X:Landroid/content/ComponentName;

.field public p:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

.field public final x:Lׅ/dn;

.field public final y:Lׅ/dn;

.field public final А:Lׅ/di2;

.field public final В:Landroid/content/Context;

.field public final К:Lׅ/fd;

.field public final Н:Lׅ/fk;

.field public О:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

.field public Р:Lcom/google/android/gms/cast/CastDevice;

.field public final Х:Landroid/content/ComponentName;

.field public о:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

.field public р:Z

.field public final у:Lׅ/gq2;

.field public final х:Lcom/google/android/gms/cast/framework/media/NotificationOptions;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/sn0;

    .line 2
    .line 3
    const-string v1, "MediaSessionManager"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/sn0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/wt2;->o:Lׅ/sn0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/cast/framework/CastOptions;Lׅ/di2;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/wt2;->В:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/wt2;->B:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/wt2;->А:Lׅ/di2;

    .line 9
    .line 10
    sget-object p3, Lׅ/vj;->К:Lׅ/sn0;

    .line 11
    .line 12
    invoke-static {}, Lׅ/uh;->у()V

    .line 13
    .line 14
    .line 15
    sget-object p3, Lׅ/vj;->Н:Lׅ/vj;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    if-eqz p3, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lׅ/uh;->у()V

    .line 21
    .line 22
    .line 23
    iget-object p3, p3, Lׅ/vj;->А:Lׅ/np1;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object p3, v0

    .line 27
    :goto_0
    iput-object p3, p0, Lׅ/wt2;->A:Lׅ/np1;

    .line 28
    .line 29
    iget-object p3, p2, Lcom/google/android/gms/cast/framework/CastOptions;->K:Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 30
    .line 31
    if-nez p3, :cond_1

    .line 32
    .line 33
    move-object v1, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iget-object v1, p3, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->x:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 36
    .line 37
    :goto_1
    iput-object v1, p0, Lׅ/wt2;->х:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 38
    .line 39
    new-instance v1, Lׅ/fk;

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    invoke-direct {v1, v2, p0}, Lׅ/fk;-><init>(ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, p0, Lׅ/wt2;->Н:Lׅ/fk;

    .line 46
    .line 47
    if-nez p3, :cond_2

    .line 48
    .line 49
    move-object v1, v0

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    iget-object v1, p3, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->A:Ljava/lang/String;

    .line 52
    .line 53
    :goto_2
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_3

    .line 58
    .line 59
    new-instance v2, Landroid/content/ComponentName;

    .line 60
    .line 61
    invoke-direct {v2, p1, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    move-object v2, v0

    .line 66
    :goto_3
    iput-object v2, p0, Lׅ/wt2;->Х:Landroid/content/ComponentName;

    .line 67
    .line 68
    if-nez p3, :cond_4

    .line 69
    .line 70
    move-object p3, v0

    .line 71
    goto :goto_4

    .line 72
    :cond_4
    iget-object p3, p3, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->B:Ljava/lang/String;

    .line 73
    .line 74
    :goto_4
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_5

    .line 79
    .line 80
    new-instance v1, Landroid/content/ComponentName;

    .line 81
    .line 82
    invoke-direct {v1, p1, p3}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_5
    move-object v1, v0

    .line 87
    :goto_5
    iput-object v1, p0, Lׅ/wt2;->X:Landroid/content/ComponentName;

    .line 88
    .line 89
    new-instance p3, Lׅ/dn;

    .line 90
    .line 91
    invoke-direct {p3, p1}, Lׅ/dn;-><init>(Landroid/content/Context;)V

    .line 92
    .line 93
    .line 94
    iput-object p3, p0, Lׅ/wt2;->x:Lׅ/dn;

    .line 95
    .line 96
    new-instance v1, Lׅ/qq2;

    .line 97
    .line 98
    const/4 v2, 0x0

    .line 99
    invoke-direct {v1, p0, v2}, Lׅ/qq2;-><init>(Lׅ/wt2;I)V

    .line 100
    .line 101
    .line 102
    iput-object v1, p3, Lׅ/dn;->y:Ljava/lang/Object;

    .line 103
    .line 104
    new-instance p3, Lׅ/dn;

    .line 105
    .line 106
    invoke-direct {p3, p1}, Lׅ/dn;-><init>(Landroid/content/Context;)V

    .line 107
    .line 108
    .line 109
    iput-object p3, p0, Lׅ/wt2;->y:Lׅ/dn;

    .line 110
    .line 111
    new-instance v1, Lׅ/qq2;

    .line 112
    .line 113
    const/4 v3, 0x1

    .line 114
    invoke-direct {v1, p0, v3}, Lׅ/qq2;-><init>(Lׅ/wt2;I)V

    .line 115
    .line 116
    .line 117
    iput-object v1, p3, Lׅ/dn;->y:Ljava/lang/Object;

    .line 118
    .line 119
    new-instance p3, Lׅ/fd;

    .line 120
    .line 121
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    const/4 v3, 0x5

    .line 126
    invoke-direct {p3, v1, v3}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 127
    .line 128
    .line 129
    iput-object p3, p0, Lׅ/wt2;->К:Lׅ/fd;

    .line 130
    .line 131
    sget-object p3, Lׅ/gq2;->о:Lׅ/sn0;

    .line 132
    .line 133
    iget-object p2, p2, Lcom/google/android/gms/cast/framework/CastOptions;->K:Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 134
    .line 135
    if-nez p2, :cond_6

    .line 136
    .line 137
    goto/16 :goto_c

    .line 138
    .line 139
    :cond_6
    iget-object p2, p2, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->x:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 140
    .line 141
    if-nez p2, :cond_7

    .line 142
    .line 143
    goto/16 :goto_c

    .line 144
    .line 145
    :cond_7
    iget-object p2, p2, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->n:Lׅ/jl2;

    .line 146
    .line 147
    if-nez p2, :cond_8

    .line 148
    .line 149
    goto :goto_9

    .line 150
    :cond_8
    invoke-static {p2}, Lׅ/su2;->В(Lׅ/jl2;)Ljava/util/ArrayList;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-static {p2}, Lׅ/su2;->B(Lׅ/jl2;)[I

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    if-nez v1, :cond_9

    .line 159
    .line 160
    const/4 v4, 0x0

    .line 161
    goto :goto_6

    .line 162
    :cond_9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    :goto_6
    const-class v5, Lׅ/cy0;

    .line 167
    .line 168
    if-eqz v1, :cond_11

    .line 169
    .line 170
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    if-eqz v6, :cond_a

    .line 175
    .line 176
    goto :goto_b

    .line 177
    :cond_a
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-le v1, v3, :cond_b

    .line 182
    .line 183
    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    new-array p2, v2, [Ljava/lang/Object;

    .line 188
    .line 189
    const-string v1, " provides more than 5 actions."

    .line 190
    .line 191
    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    iget-object v1, p3, Lׅ/sn0;->В:Ljava/lang/String;

    .line 196
    .line 197
    invoke-virtual {p3, p1, p2}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 202
    .line 203
    .line 204
    goto :goto_c

    .line 205
    :cond_b
    if-eqz p2, :cond_10

    .line 206
    .line 207
    array-length v1, p2

    .line 208
    if-nez v1, :cond_c

    .line 209
    .line 210
    goto :goto_a

    .line 211
    :cond_c
    const/4 v3, 0x0

    .line 212
    :goto_7
    if-ge v3, v1, :cond_f

    .line 213
    .line 214
    aget v6, p2, v3

    .line 215
    .line 216
    if-ltz v6, :cond_e

    .line 217
    .line 218
    if-lt v6, v4, :cond_d

    .line 219
    .line 220
    goto :goto_8

    .line 221
    :cond_d
    add-int/lit8 v3, v3, 0x1

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_e
    :goto_8
    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    new-array p2, v2, [Ljava/lang/Object;

    .line 229
    .line 230
    const-string v1, "provides a compact view action whose index is out of bounds."

    .line 231
    .line 232
    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    iget-object v1, p3, Lׅ/sn0;->В:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual {p3, p1, p2}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 243
    .line 244
    .line 245
    goto :goto_c

    .line 246
    :cond_f
    :goto_9
    new-instance v0, Lׅ/gq2;

    .line 247
    .line 248
    invoke-direct {v0, p1}, Lׅ/gq2;-><init>(Landroid/content/Context;)V

    .line 249
    .line 250
    .line 251
    goto :goto_c

    .line 252
    :cond_10
    :goto_a
    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    new-array p2, v2, [Ljava/lang/Object;

    .line 257
    .line 258
    const-string v1, " doesn\'t provide any actions for compact view."

    .line 259
    .line 260
    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    iget-object v1, p3, Lׅ/sn0;->В:Ljava/lang/String;

    .line 265
    .line 266
    invoke-virtual {p3, p1, p2}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 271
    .line 272
    .line 273
    goto :goto_c

    .line 274
    :cond_11
    :goto_b
    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    new-array p2, v2, [Ljava/lang/Object;

    .line 279
    .line 280
    const-string v1, " doesn\'t provide any action."

    .line 281
    .line 282
    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    iget-object v1, p3, Lׅ/sn0;->В:Ljava/lang/String;

    .line 287
    .line 288
    invoke-virtual {p3, p1, p2}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 293
    .line 294
    .line 295
    :goto_c
    iput-object v0, p0, Lׅ/wt2;->у:Lׅ/gq2;

    .line 296
    .line 297
    new-instance p1, Lׅ/ad2;

    .line 298
    .line 299
    const/16 p2, 0x8

    .line 300
    .line 301
    invoke-direct {p1, p2, p0}, Lׅ/ad2;-><init>(ILjava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    iput-object p1, p0, Lׅ/wt2;->K:Lׅ/ad2;

    .line 305
    .line 306
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;ILandroid/os/Bundle;)J
    .locals 7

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
    const/4 v2, 0x1

    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    if-eq v0, v1, :cond_8

    .line 12
    .line 13
    const v1, -0x3854c70e

    .line 14
    .line 15
    .line 16
    if-eq v0, v1, :cond_3

    .line 17
    .line 18
    const p3, 0xe0a3765

    .line 19
    .line 20
    .line 21
    if-eq v0, p3, :cond_0

    .line 22
    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :cond_0
    const-string p3, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"

    .line 26
    .line 27
    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_d

    .line 32
    .line 33
    const/4 p1, 0x3

    .line 34
    if-ne p2, p1, :cond_1

    .line 35
    .line 36
    const-wide/16 p2, 0x202

    .line 37
    .line 38
    move-wide v0, p2

    .line 39
    const/4 p2, 0x3

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const-wide/16 v0, 0x200

    .line 42
    .line 43
    :goto_0
    const/4 p1, 0x2

    .line 44
    if-eq p2, p1, :cond_2

    .line 45
    .line 46
    return-wide v0

    .line 47
    :cond_2
    const-wide/16 p1, 0x204

    .line 48
    .line 49
    return-wide p1

    .line 50
    :cond_3
    const-string p2, "com.google.android.gms.cast.framework.action.SKIP_PREV"

    .line 51
    .line 52
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_d

    .line 57
    .line 58
    iget-object p1, p0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 59
    .line 60
    if-eqz p1, :cond_7

    .line 61
    .line 62
    invoke-virtual {p1}, Lׅ/hd1;->x()Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-nez p2, :cond_4

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_4
    invoke-virtual {p1}, Lׅ/hd1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {p1}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const-wide/16 v0, 0x80

    .line 77
    .line 78
    iget-wide v5, p1, Lcom/google/android/gms/cast/MediaStatus;->Р:J

    .line 79
    .line 80
    and-long/2addr v0, v5

    .line 81
    cmp-long p2, v0, v3

    .line 82
    .line 83
    if-eqz p2, :cond_5

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    iget p2, p1, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 87
    .line 88
    if-nez p2, :cond_6

    .line 89
    .line 90
    iget p2, p1, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 91
    .line 92
    iget-object p1, p1, Lcom/google/android/gms/cast/MediaStatus;->f:Landroid/util/SparseArray;

    .line 93
    .line 94
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Ljava/lang/Integer;

    .line 99
    .line 100
    if-eqz p1, :cond_7

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-lez p1, :cond_7

    .line 107
    .line 108
    :cond_6
    :goto_1
    const-wide/16 p1, 0x10

    .line 109
    .line 110
    return-wide p1

    .line 111
    :cond_7
    :goto_2
    const-string p1, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 112
    .line 113
    invoke-virtual {p3, p1, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 114
    .line 115
    .line 116
    return-wide v3

    .line 117
    :cond_8
    const-string p2, "com.google.android.gms.cast.framework.action.SKIP_NEXT"

    .line 118
    .line 119
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_d

    .line 124
    .line 125
    iget-object p1, p0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 126
    .line 127
    if-eqz p1, :cond_c

    .line 128
    .line 129
    invoke-virtual {p1}, Lׅ/hd1;->x()Z

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    if-nez p2, :cond_9

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_9
    invoke-virtual {p1}, Lׅ/hd1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-static {p1}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    const-wide/16 v0, 0x40

    .line 144
    .line 145
    iget-wide v5, p1, Lcom/google/android/gms/cast/MediaStatus;->Р:J

    .line 146
    .line 147
    and-long/2addr v0, v5

    .line 148
    cmp-long p2, v0, v3

    .line 149
    .line 150
    if-eqz p2, :cond_a

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_a
    iget p2, p1, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 154
    .line 155
    if-nez p2, :cond_b

    .line 156
    .line 157
    iget p2, p1, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 158
    .line 159
    iget-object v0, p1, Lcom/google/android/gms/cast/MediaStatus;->f:Landroid/util/SparseArray;

    .line 160
    .line 161
    invoke-virtual {v0, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    check-cast p2, Ljava/lang/Integer;

    .line 166
    .line 167
    if-eqz p2, :cond_c

    .line 168
    .line 169
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    iget-object p1, p1, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    .line 174
    .line 175
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    add-int/lit8 p1, p1, -0x1

    .line 180
    .line 181
    if-ge p2, p1, :cond_c

    .line 182
    .line 183
    :cond_b
    :goto_3
    const-wide/16 p1, 0x20

    .line 184
    .line 185
    return-wide p1

    .line 186
    :cond_c
    :goto_4
    const-string p1, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 187
    .line 188
    invoke-virtual {p3, p1, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 189
    .line 190
    .line 191
    :cond_d
    :goto_5
    return-wide v3
.end method

.method public final B(Landroid/graphics/Bitmap;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x1

    .line 13
    if-le v1, v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-gt v1, v2, :cond_2

    .line 20
    .line 21
    :cond_1
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    invoke-static {v1, v1, p1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {p1, v1}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 30
    .line 31
    .line 32
    :cond_2
    invoke-virtual {p0}, Lׅ/wt2;->Х()Lׅ/yf0;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-nez p2, :cond_3

    .line 37
    .line 38
    const-string p2, "android.media.metadata.DISPLAY_ICON"

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    const-string p2, "android.media.metadata.ALBUM_ART"

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v1, p2, p1}, Lׅ/yf0;->H(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 44
    .line 45
    .line 46
    new-instance p1, Landroid/support/v4/media/MediaMetadataCompat;

    .line 47
    .line 48
    iget-object p2, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p2, Landroid/os/Bundle;

    .line 51
    .line 52
    invoke-direct {p1, p2}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p1}, Lׅ/ft0;->F(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final X(Landroid/support/v4/media/session/х;Ljava/lang/String;Lcom/google/android/gms/cast/framework/media/NotificationAction;)V
    .locals 11

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x2710

    .line 6
    .line 7
    const-wide/16 v3, 0x7530

    .line 8
    .line 9
    iget-object v5, p0, Lׅ/wt2;->В:Landroid/content/Context;

    .line 10
    .line 11
    iget-object v6, p0, Lׅ/wt2;->х:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 12
    .line 13
    const-string v7, "You must specify an action to build a CustomAction"

    .line 14
    .line 15
    const-string v8, "You must specify a name to build a CustomAction"

    .line 16
    .line 17
    const-string v9, "You must specify an icon resource id to build a CustomAction"

    .line 18
    .line 19
    sparse-switch v0, :sswitch_data_0

    .line 20
    .line 21
    .line 22
    goto/16 :goto_8

    .line 23
    .line 24
    :sswitch_0
    const-string v0, "com.google.android.gms.cast.framework.action.FORWARD"

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v10

    .line 30
    if-eqz v10, :cond_18

    .line 31
    .line 32
    iget-object p2, p0, Lׅ/wt2;->p:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 33
    .line 34
    if-nez p2, :cond_7

    .line 35
    .line 36
    if-eqz v6, :cond_7

    .line 37
    .line 38
    iget-wide p2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->X:J

    .line 39
    .line 40
    sget-object v10, Lׅ/su2;->В:Lׅ/sn0;

    .line 41
    .line 42
    cmp-long v10, p2, v1

    .line 43
    .line 44
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->g:I

    .line 45
    .line 46
    if-nez v10, :cond_0

    .line 47
    .line 48
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->h:I

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    cmp-long v2, p2, v3

    .line 52
    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->i:I

    .line 57
    .line 58
    :goto_0
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->p:I

    .line 59
    .line 60
    if-nez v10, :cond_2

    .line 61
    .line 62
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->О:I

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    cmp-long v10, p2, v3

    .line 66
    .line 67
    if-eqz v10, :cond_3

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->O:I

    .line 71
    .line 72
    :goto_1
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    if-nez p3, :cond_6

    .line 85
    .line 86
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result p3

    .line 90
    if-nez p3, :cond_5

    .line 91
    .line 92
    if-eqz v2, :cond_4

    .line 93
    .line 94
    new-instance p3, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 95
    .line 96
    invoke-direct {p3, v0, p2, v2}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 97
    .line 98
    .line 99
    iput-object p3, p0, Lׅ/wt2;->p:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 103
    .line 104
    invoke-direct {p1, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p1

    .line 108
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 109
    .line 110
    invoke-direct {p1, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p1

    .line 114
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 115
    .line 116
    invoke-direct {p1, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    :cond_7
    :goto_2
    iget-object p2, p0, Lׅ/wt2;->p:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 121
    .line 122
    goto/16 :goto_9

    .line 123
    .line 124
    :sswitch_1
    const-string v0, "com.google.android.gms.cast.framework.action.DISCONNECT"

    .line 125
    .line 126
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eqz v1, :cond_18

    .line 131
    .line 132
    iget-object p2, p0, Lׅ/wt2;->о:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 133
    .line 134
    if-nez p2, :cond_b

    .line 135
    .line 136
    if-eqz v6, :cond_b

    .line 137
    .line 138
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    iget p3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->m:I

    .line 143
    .line 144
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    iget p3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->С:I

    .line 149
    .line 150
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-nez v1, :cond_a

    .line 155
    .line 156
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-nez v1, :cond_9

    .line 161
    .line 162
    if-eqz p3, :cond_8

    .line 163
    .line 164
    new-instance v1, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 165
    .line 166
    invoke-direct {v1, v0, p2, p3}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 167
    .line 168
    .line 169
    iput-object v1, p0, Lׅ/wt2;->о:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 173
    .line 174
    invoke-direct {p1, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw p1

    .line 178
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 179
    .line 180
    invoke-direct {p1, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw p1

    .line 184
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 185
    .line 186
    invoke-direct {p1, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw p1

    .line 190
    :cond_b
    :goto_3
    iget-object p2, p0, Lׅ/wt2;->о:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 191
    .line 192
    goto/16 :goto_9

    .line 193
    .line 194
    :sswitch_2
    const-string v0, "com.google.android.gms.cast.framework.action.STOP_CASTING"

    .line 195
    .line 196
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eqz v1, :cond_18

    .line 201
    .line 202
    iget-object p2, p0, Lׅ/wt2;->O:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 203
    .line 204
    if-nez p2, :cond_f

    .line 205
    .line 206
    if-eqz v6, :cond_f

    .line 207
    .line 208
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    iget p3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->m:I

    .line 213
    .line 214
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    iget p3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->С:I

    .line 219
    .line 220
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 221
    .line 222
    .line 223
    move-result v1

    .line 224
    if-nez v1, :cond_e

    .line 225
    .line 226
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    if-nez v1, :cond_d

    .line 231
    .line 232
    if-eqz p3, :cond_c

    .line 233
    .line 234
    new-instance v1, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 235
    .line 236
    invoke-direct {v1, v0, p2, p3}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 237
    .line 238
    .line 239
    iput-object v1, p0, Lׅ/wt2;->O:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 240
    .line 241
    goto :goto_4

    .line 242
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 243
    .line 244
    invoke-direct {p1, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw p1

    .line 248
    :cond_d
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 249
    .line 250
    invoke-direct {p1, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw p1

    .line 254
    :cond_e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 255
    .line 256
    invoke-direct {p1, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw p1

    .line 260
    :cond_f
    :goto_4
    iget-object p2, p0, Lׅ/wt2;->O:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 261
    .line 262
    goto/16 :goto_9

    .line 263
    .line 264
    :sswitch_3
    const-string v0, "com.google.android.gms.cast.framework.action.REWIND"

    .line 265
    .line 266
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v10

    .line 270
    if-eqz v10, :cond_18

    .line 271
    .line 272
    iget-object p2, p0, Lׅ/wt2;->О:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 273
    .line 274
    if-nez p2, :cond_17

    .line 275
    .line 276
    if-eqz v6, :cond_17

    .line 277
    .line 278
    iget-wide p2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->X:J

    .line 279
    .line 280
    sget-object v10, Lׅ/su2;->В:Lׅ/sn0;

    .line 281
    .line 282
    cmp-long v10, p2, v1

    .line 283
    .line 284
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->j:I

    .line 285
    .line 286
    if-nez v10, :cond_10

    .line 287
    .line 288
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->k:I

    .line 289
    .line 290
    goto :goto_5

    .line 291
    :cond_10
    cmp-long v2, p2, v3

    .line 292
    .line 293
    if-eqz v2, :cond_11

    .line 294
    .line 295
    goto :goto_5

    .line 296
    :cond_11
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->l:I

    .line 297
    .line 298
    :goto_5
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->о:I

    .line 299
    .line 300
    if-nez v10, :cond_12

    .line 301
    .line 302
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->o:I

    .line 303
    .line 304
    goto :goto_6

    .line 305
    :cond_12
    cmp-long v10, p2, v3

    .line 306
    .line 307
    if-eqz v10, :cond_13

    .line 308
    .line 309
    goto :goto_6

    .line 310
    :cond_13
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->C:I

    .line 311
    .line 312
    :goto_6
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 313
    .line 314
    .line 315
    move-result-object p2

    .line 316
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p2

    .line 320
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 321
    .line 322
    .line 323
    move-result p3

    .line 324
    if-nez p3, :cond_16

    .line 325
    .line 326
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 327
    .line 328
    .line 329
    move-result p3

    .line 330
    if-nez p3, :cond_15

    .line 331
    .line 332
    if-eqz v2, :cond_14

    .line 333
    .line 334
    new-instance p3, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 335
    .line 336
    invoke-direct {p3, v0, p2, v2}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 337
    .line 338
    .line 339
    iput-object p3, p0, Lׅ/wt2;->О:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 340
    .line 341
    goto :goto_7

    .line 342
    :cond_14
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 343
    .line 344
    invoke-direct {p1, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    throw p1

    .line 348
    :cond_15
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 349
    .line 350
    invoke-direct {p1, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    throw p1

    .line 354
    :cond_16
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 355
    .line 356
    invoke-direct {p1, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    throw p1

    .line 360
    :cond_17
    :goto_7
    iget-object p2, p0, Lׅ/wt2;->О:Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 361
    .line 362
    goto :goto_9

    .line 363
    :cond_18
    :goto_8
    if-eqz p3, :cond_1c

    .line 364
    .line 365
    iget-object v0, p3, Lcom/google/android/gms/cast/framework/media/NotificationAction;->X:Ljava/lang/String;

    .line 366
    .line 367
    iget p3, p3, Lcom/google/android/gms/cast/framework/media/NotificationAction;->A:I

    .line 368
    .line 369
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 370
    .line 371
    .line 372
    move-result v1

    .line 373
    if-nez v1, :cond_1b

    .line 374
    .line 375
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    if-nez v1, :cond_1a

    .line 380
    .line 381
    if-eqz p3, :cond_19

    .line 382
    .line 383
    new-instance v1, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;

    .line 384
    .line 385
    invoke-direct {v1, p2, v0, p3}, Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 386
    .line 387
    .line 388
    move-object p2, v1

    .line 389
    goto :goto_9

    .line 390
    :cond_19
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 391
    .line 392
    invoke-direct {p1, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    throw p1

    .line 396
    :cond_1a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 397
    .line 398
    invoke-direct {p1, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    throw p1

    .line 402
    :cond_1b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 403
    .line 404
    invoke-direct {p1, v7}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 405
    .line 406
    .line 407
    throw p1

    .line 408
    :cond_1c
    const/4 p2, 0x0

    .line 409
    :goto_9
    if-eqz p2, :cond_1d

    .line 410
    .line 411
    iget-object p1, p1, Landroid/support/v4/media/session/х;->В:Ljava/util/ArrayList;

    .line 412
    .line 413
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    :cond_1d
    return-void

    .line 417
    :sswitch_data_0
    .sparse-switch
        -0x655132e4 -> :sswitch_3
        -0x27d32f79 -> :sswitch_2
        -0x76b6783 -> :sswitch_1
        0x51303e64 -> :sswitch_0
    .end sparse-switch
.end method

.method public final x(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/wt2;->B:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/google/android/gms/cast/framework/CastOptions;->H:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/wt2;->К:Lׅ/fd;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/wt2;->K:Lׅ/ad2;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    new-instance v2, Landroid/content/Intent;

    .line 18
    .line 19
    iget-object v3, p0, Lׅ/wt2;->В:Landroid/content/Context;

    .line 20
    .line 21
    const-class v4, Lcom/google/android/gms/cast/framework/ReconnectionService;

    .line 22
    .line 23
    invoke-direct {v2, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v2, v4}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 31
    .line 32
    .line 33
    :try_start_0
    invoke-virtual {v3, v2}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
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
    const-wide/16 v2, 0x3e8

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    return-void
.end method

.method public final y()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/wt2;->у:Lׅ/gq2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    sget-object v2, Lׅ/wt2;->o:Lׅ/sn0;

    .line 9
    .line 10
    const-string v3, "Stopping media notification."

    .line 11
    .line 12
    invoke-virtual {v2, v3, v1}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Lׅ/gq2;->y:Lׅ/dn;

    .line 16
    .line 17
    invoke-virtual {v1}, Lׅ/dn;->X()V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iput-object v2, v1, Lׅ/dn;->y:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v0, v0, Lׅ/gq2;->B:Landroid/app/NotificationManager;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const-string v1, "castMediaNotification"

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final А()V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_5

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v1}, Lׅ/hd1;->p()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {v1}, Lׅ/hd1;->A()Lcom/google/android/gms/cast/MediaInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v1}, Lׅ/hd1;->К()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Lׅ/hd1;->А()Lcom/google/android/gms/cast/MediaQueueItem;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    iget-object v4, v4, Lcom/google/android/gms/cast/MediaQueueItem;->B:Lcom/google/android/gms/cast/MediaInfo;

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    move-object v3, v4

    .line 34
    :cond_1
    invoke-virtual {v0, v2, v3}, Lׅ/wt2;->К(ILcom/google/android/gms/cast/MediaInfo;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Lׅ/hd1;->x()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Lׅ/wt2;->y()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/wt2;->у()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    if-eqz v2, :cond_e

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    iget-object v3, v0, Lׅ/wt2;->у:Lׅ/gq2;

    .line 54
    .line 55
    if-eqz v3, :cond_d

    .line 56
    .line 57
    const-string v4, "Update media notification."

    .line 58
    .line 59
    const/4 v5, 0x0

    .line 60
    new-array v6, v5, [Ljava/lang/Object;

    .line 61
    .line 62
    sget-object v7, Lׅ/wt2;->o:Lׅ/sn0;

    .line 63
    .line 64
    invoke-virtual {v7, v4, v6}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object v4, v0, Lׅ/wt2;->Р:Lcom/google/android/gms/cast/CastDevice;

    .line 68
    .line 69
    iget-object v6, v0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 70
    .line 71
    iget-object v7, v0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 72
    .line 73
    if-eqz v4, :cond_d

    .line 74
    .line 75
    if-eqz v6, :cond_d

    .line 76
    .line 77
    if-nez v7, :cond_3

    .line 78
    .line 79
    goto/16 :goto_4

    .line 80
    .line 81
    :cond_3
    invoke-virtual {v6}, Lׅ/hd1;->A()Lcom/google/android/gms/cast/MediaInfo;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    if-eqz v8, :cond_d

    .line 86
    .line 87
    iget-object v9, v8, Lcom/google/android/gms/cast/MediaInfo;->x:Lcom/google/android/gms/cast/MediaMetadata;

    .line 88
    .line 89
    if-eqz v9, :cond_d

    .line 90
    .line 91
    iget-object v10, v9, Lcom/google/android/gms/cast/MediaMetadata;->B:Ljava/util/List;

    .line 92
    .line 93
    invoke-virtual {v6}, Lׅ/hd1;->х()Lcom/google/android/gms/cast/MediaStatus;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    const/4 v12, 0x2

    .line 98
    if-eqz v11, :cond_6

    .line 99
    .line 100
    iget v13, v11, Lcom/google/android/gms/cast/MediaStatus;->C:I

    .line 101
    .line 102
    if-eq v13, v2, :cond_7

    .line 103
    .line 104
    if-eq v13, v12, :cond_7

    .line 105
    .line 106
    const/4 v14, 0x3

    .line 107
    if-eq v13, v14, :cond_7

    .line 108
    .line 109
    iget v13, v11, Lcom/google/android/gms/cast/MediaStatus;->X:I

    .line 110
    .line 111
    iget-object v14, v11, Lcom/google/android/gms/cast/MediaStatus;->f:Landroid/util/SparseArray;

    .line 112
    .line 113
    invoke-virtual {v14, v13}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v13

    .line 117
    check-cast v13, Ljava/lang/Integer;

    .line 118
    .line 119
    if-eqz v13, :cond_6

    .line 120
    .line 121
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result v14

    .line 125
    if-lez v14, :cond_4

    .line 126
    .line 127
    const/4 v14, 0x1

    .line 128
    goto :goto_0

    .line 129
    :cond_4
    const/4 v14, 0x0

    .line 130
    :goto_0
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result v13

    .line 134
    iget-object v11, v11, Lcom/google/android/gms/cast/MediaStatus;->С:Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 137
    .line 138
    .line 139
    move-result v11

    .line 140
    add-int/lit8 v11, v11, -0x1

    .line 141
    .line 142
    if-ge v13, v11, :cond_5

    .line 143
    .line 144
    move/from16 v22, v14

    .line 145
    .line 146
    const/16 v21, 0x1

    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_5
    move/from16 v22, v14

    .line 150
    .line 151
    const/16 v21, 0x0

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_6
    const/16 v21, 0x0

    .line 155
    .line 156
    const/16 v22, 0x0

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_7
    const/16 v21, 0x1

    .line 160
    .line 161
    const/16 v22, 0x1

    .line 162
    .line 163
    :goto_1
    invoke-virtual {v6}, Lׅ/hd1;->Х()I

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    if-ne v6, v12, :cond_8

    .line 168
    .line 169
    const/16 v16, 0x1

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_8
    const/16 v16, 0x0

    .line 173
    .line 174
    :goto_2
    new-instance v15, Lׅ/yp2;

    .line 175
    .line 176
    iget v6, v8, Lcom/google/android/gms/cast/MediaInfo;->A:I

    .line 177
    .line 178
    const-string v8, "com.google.android.gms.cast.metadata.TITLE"

    .line 179
    .line 180
    invoke-static {v2, v8}, Lcom/google/android/gms/cast/MediaMetadata;->К(ILjava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iget-object v9, v9, Lcom/google/android/gms/cast/MediaMetadata;->A:Landroid/os/Bundle;

    .line 184
    .line 185
    invoke-virtual {v9, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v18

    .line 189
    iget-object v4, v4, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 190
    .line 191
    iget-object v7, v7, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast v7, Lׅ/zs0;

    .line 194
    .line 195
    iget-object v7, v7, Lׅ/zs0;->А:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 196
    .line 197
    move-object/from16 v19, v4

    .line 198
    .line 199
    move/from16 v17, v6

    .line 200
    .line 201
    move-object/from16 v20, v7

    .line 202
    .line 203
    invoke-direct/range {v15 .. v22}, Lׅ/yp2;-><init>(ZILjava/lang/String;Ljava/lang/String;Landroid/support/v4/media/session/MediaSessionCompat$Token;ZZ)V

    .line 204
    .line 205
    .line 206
    move/from16 v6, v16

    .line 207
    .line 208
    move/from16 v7, v17

    .line 209
    .line 210
    move-object/from16 v8, v18

    .line 211
    .line 212
    move-object/from16 v9, v19

    .line 213
    .line 214
    move/from16 v4, v21

    .line 215
    .line 216
    move/from16 v14, v22

    .line 217
    .line 218
    iget-object v11, v3, Lׅ/gq2;->К:Lׅ/yp2;

    .line 219
    .line 220
    if-eqz v11, :cond_9

    .line 221
    .line 222
    iget-boolean v12, v11, Lׅ/yp2;->B:Z

    .line 223
    .line 224
    if-ne v6, v12, :cond_9

    .line 225
    .line 226
    iget v6, v11, Lׅ/yp2;->А:I

    .line 227
    .line 228
    if-ne v7, v6, :cond_9

    .line 229
    .line 230
    iget-object v6, v11, Lׅ/yp2;->A:Ljava/lang/String;

    .line 231
    .line 232
    invoke-static {v8, v6}, Lׅ/xj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    if-eqz v6, :cond_9

    .line 237
    .line 238
    iget-object v6, v11, Lׅ/yp2;->х:Ljava/lang/String;

    .line 239
    .line 240
    invoke-static {v9, v6}, Lׅ/xj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result v6

    .line 244
    if-eqz v6, :cond_9

    .line 245
    .line 246
    iget-boolean v6, v11, Lׅ/yp2;->Х:Z

    .line 247
    .line 248
    if-ne v4, v6, :cond_9

    .line 249
    .line 250
    iget-boolean v4, v11, Lׅ/yp2;->X:Z

    .line 251
    .line 252
    if-eq v14, v4, :cond_a

    .line 253
    .line 254
    :cond_9
    iput-object v15, v3, Lׅ/gq2;->К:Lׅ/yp2;

    .line 255
    .line 256
    invoke-virtual {v3}, Lׅ/gq2;->B()V

    .line 257
    .line 258
    .line 259
    :cond_a
    new-instance v4, Lׅ/vb1;

    .line 260
    .line 261
    if-eqz v10, :cond_b

    .line 262
    .line 263
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 264
    .line 265
    .line 266
    move-result v6

    .line 267
    if-nez v6, :cond_b

    .line 268
    .line 269
    invoke-interface {v10, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    check-cast v5, Lcom/google/android/gms/common/images/WebImage;

    .line 274
    .line 275
    goto :goto_3

    .line 276
    :cond_b
    const/4 v5, 0x0

    .line 277
    :goto_3
    invoke-direct {v4, v5}, Lׅ/vb1;-><init>(Lcom/google/android/gms/common/images/WebImage;)V

    .line 278
    .line 279
    .line 280
    iget-object v5, v4, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast v5, Landroid/net/Uri;

    .line 283
    .line 284
    iget-object v6, v3, Lׅ/gq2;->K:Lׅ/vb1;

    .line 285
    .line 286
    if-eqz v6, :cond_c

    .line 287
    .line 288
    iget-object v6, v6, Lׅ/vb1;->A:Ljava/lang/Object;

    .line 289
    .line 290
    check-cast v6, Landroid/net/Uri;

    .line 291
    .line 292
    invoke-static {v5, v6}, Lׅ/xj;->A(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v6

    .line 296
    if-nez v6, :cond_d

    .line 297
    .line 298
    :cond_c
    iget-object v6, v3, Lׅ/gq2;->y:Lׅ/dn;

    .line 299
    .line 300
    new-instance v7, Lׅ/vb1;

    .line 301
    .line 302
    const/16 v8, 0x1a

    .line 303
    .line 304
    const/4 v9, 0x0

    .line 305
    invoke-direct {v7, v3, v4, v8, v9}, Lׅ/vb1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 306
    .line 307
    .line 308
    iput-object v7, v6, Lׅ/dn;->y:Ljava/lang/Object;

    .line 309
    .line 310
    invoke-virtual {v6, v5}, Lׅ/dn;->Х(Landroid/net/Uri;)V

    .line 311
    .line 312
    .line 313
    :cond_d
    :goto_4
    invoke-virtual {v1}, Lׅ/hd1;->К()Z

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-nez v1, :cond_e

    .line 318
    .line 319
    invoke-virtual {v0, v2}, Lׅ/wt2;->x(Z)V

    .line 320
    .line 321
    .line 322
    :cond_e
    :goto_5
    return-void
.end method

.method public final В(Lׅ/hd1;Lcom/google/android/gms/cast/CastDevice;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lׅ/wt2;->B:Lcom/google/android/gms/cast/framework/CastOptions;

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
    iget-object v2, v1, Lcom/google/android/gms/cast/framework/CastOptions;->K:Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 9
    .line 10
    :goto_0
    iget-boolean v3, p0, Lׅ/wt2;->р:Z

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
    iget-object v1, p0, Lׅ/wt2;->х:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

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
    iget-object v1, p0, Lׅ/wt2;->X:Landroid/content/ComponentName;

    .line 28
    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_1
    iput-object p1, p0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 34
    .line 35
    iget-object v3, p0, Lׅ/wt2;->Н:Lׅ/fk;

    .line 36
    .line 37
    invoke-virtual {p1, v3}, Lׅ/hd1;->Р(Lׅ/fk;)V

    .line 38
    .line 39
    .line 40
    iput-object p2, p0, Lׅ/wt2;->Р:Lcom/google/android/gms/cast/CastDevice;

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
    sget p2, Lׅ/ul2;->В:I

    .line 53
    .line 54
    iget-object v3, p0, Lׅ/wt2;->В:Landroid/content/Context;

    .line 55
    .line 56
    invoke-static {v3, v4, p1, p2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-boolean p2, v2, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->K:Z

    .line 61
    .line 62
    const/4 v2, 0x1

    .line 63
    if-eqz p2, :cond_5

    .line 64
    .line 65
    new-instance p2, Lׅ/ft0;

    .line 66
    .line 67
    const-string v5, "CastMediaSession"

    .line 68
    .line 69
    invoke-direct {p2, v3, v5, v1, p1}, Lׅ/ft0;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/content/ComponentName;Landroid/app/PendingIntent;)V

    .line 70
    .line 71
    .line 72
    iput-object p2, p0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 73
    .line 74
    invoke-virtual {p0, v4, v0}, Lׅ/wt2;->К(ILcom/google/android/gms/cast/MediaInfo;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lׅ/wt2;->Р:Lcom/google/android/gms/cast/CastDevice;

    .line 78
    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    iget-object p1, p1, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_4

    .line 88
    .line 89
    new-instance p1, Landroid/os/Bundle;

    .line 90
    .line 91
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget-object v3, p0, Lׅ/wt2;->Р:Lcom/google/android/gms/cast/CastDevice;

    .line 99
    .line 100
    iget-object v3, v3, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 101
    .line 102
    new-array v5, v2, [Ljava/lang/Object;

    .line 103
    .line 104
    aput-object v3, v5, v4

    .line 105
    .line 106
    const v3, 0x7f0800fc

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v3, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    sget-object v3, Landroid/support/v4/media/MediaMetadataCompat;->X:Lׅ/k9;

    .line 114
    .line 115
    const-string v4, "android.media.metadata.ALBUM_ARTIST"

    .line 116
    .line 117
    invoke-virtual {v3, v4}, Lׅ/lv1;->containsKey(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    if-eqz v5, :cond_3

    .line 122
    .line 123
    invoke-virtual {v3, v4}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    check-cast v3, Ljava/lang/Integer;

    .line 128
    .line 129
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-ne v3, v2, :cond_2

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 137
    .line 138
    const-string p2, "The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String"

    .line 139
    .line 140
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p1

    .line 144
    :cond_3
    :goto_1
    invoke-virtual {p1, v4, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    new-instance v1, Landroid/support/v4/media/MediaMetadataCompat;

    .line 148
    .line 149
    invoke-direct {v1, p1}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p2, v1}, Lׅ/ft0;->F(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 153
    .line 154
    .line 155
    :cond_4
    new-instance p1, Lׅ/yr2;

    .line 156
    .line 157
    invoke-direct {p1, p0}, Lׅ/yr2;-><init>(Lׅ/wt2;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2, p1, v0}, Lׅ/ft0;->E(Lׅ/ys0;Landroid/os/Handler;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2, v2}, Lׅ/ft0;->z(Z)V

    .line 164
    .line 165
    .line 166
    iget-object p1, p0, Lׅ/wt2;->А:Lׅ/di2;

    .line 167
    .line 168
    invoke-virtual {p1, p2}, Lׅ/di2;->i0(Lׅ/ft0;)V

    .line 169
    .line 170
    .line 171
    :cond_5
    iput-boolean v2, p0, Lׅ/wt2;->р:Z

    .line 172
    .line 173
    invoke-virtual {p0}, Lׅ/wt2;->А()V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_6
    :goto_2
    new-array p1, v4, [Ljava/lang/Object;

    .line 178
    .line 179
    const-string p2, "skip attaching media session"

    .line 180
    .line 181
    sget-object v0, Lׅ/wt2;->o:Lׅ/sn0;

    .line 182
    .line 183
    invoke-virtual {v0, p2, p1}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    return-void
.end method

.method public final К(ILcom/google/android/gms/cast/MediaInfo;)V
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
    iget-object v3, v0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    goto/16 :goto_e

    .line 12
    .line 13
    :cond_0
    iget-object v4, v3, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v4, Lׅ/zs0;

    .line 16
    .line 17
    new-instance v5, Landroid/os/Bundle;

    .line 18
    .line 19
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v6, Landroid/support/v4/media/session/х;

    .line 23
    .line 24
    invoke-direct {v6}, Landroid/support/v4/media/session/х;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-object v7, v0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 28
    .line 29
    iget-object v8, v0, Lׅ/wt2;->х:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 30
    .line 31
    if-eqz v7, :cond_e

    .line 32
    .line 33
    iget-object v13, v0, Lׅ/wt2;->у:Lׅ/gq2;

    .line 34
    .line 35
    if-nez v13, :cond_1

    .line 36
    .line 37
    goto/16 :goto_9

    .line 38
    .line 39
    :cond_1
    invoke-virtual {v7}, Lׅ/hd1;->p()I

    .line 40
    .line 41
    .line 42
    move-result v13

    .line 43
    if-eqz v13, :cond_2

    .line 44
    .line 45
    invoke-virtual {v7}, Lׅ/hd1;->у()Z

    .line 46
    .line 47
    .line 48
    move-result v13

    .line 49
    if-eqz v13, :cond_3

    .line 50
    .line 51
    :cond_2
    const-wide/16 v13, 0x0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    invoke-virtual {v7}, Lׅ/hd1;->B()J

    .line 55
    .line 56
    .line 57
    move-result-wide v13

    .line 58
    :goto_0
    const/high16 v7, 0x3f800000    # 1.0f

    .line 59
    .line 60
    invoke-virtual {v6, v1, v13, v14, v7}, Landroid/support/v4/media/session/х;->А(IJF)V

    .line 61
    .line 62
    .line 63
    if-nez v1, :cond_4

    .line 64
    .line 65
    invoke-virtual {v6}, Landroid/support/v4/media/session/х;->B()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    goto/16 :goto_a

    .line 70
    .line 71
    :cond_4
    if-eqz v8, :cond_5

    .line 72
    .line 73
    iget-object v7, v8, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->n:Lׅ/jl2;

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_5
    const/4 v7, 0x0

    .line 77
    :goto_1
    iget-object v13, v0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 78
    .line 79
    if-eqz v13, :cond_6

    .line 80
    .line 81
    invoke-virtual {v13}, Lׅ/hd1;->у()Z

    .line 82
    .line 83
    .line 84
    move-result v13

    .line 85
    if-nez v13, :cond_6

    .line 86
    .line 87
    iget-object v13, v0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 88
    .line 89
    invoke-virtual {v13}, Lׅ/hd1;->H()Z

    .line 90
    .line 91
    .line 92
    move-result v13

    .line 93
    if-eqz v13, :cond_7

    .line 94
    .line 95
    :cond_6
    const-wide/16 v13, 0x0

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_7
    const-wide/16 v13, 0x100

    .line 99
    .line 100
    :goto_2
    const-string v15, "com.google.android.gms.cast.framework.action.SKIP_NEXT"

    .line 101
    .line 102
    const-string v11, "com.google.android.gms.cast.framework.action.SKIP_PREV"

    .line 103
    .line 104
    const-string v12, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"

    .line 105
    .line 106
    if-eqz v7, :cond_a

    .line 107
    .line 108
    invoke-static {v7}, Lׅ/su2;->В(Lׅ/jl2;)Ljava/util/ArrayList;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    if-eqz v7, :cond_d

    .line 113
    .line 114
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    const/4 v10, 0x0

    .line 119
    :goto_3
    if-ge v10, v9, :cond_d

    .line 120
    .line 121
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v16

    .line 125
    add-int/lit8 v10, v10, 0x1

    .line 126
    .line 127
    move-object/from16 v17, v7

    .line 128
    .line 129
    move-object/from16 v7, v16

    .line 130
    .line 131
    check-cast v7, Lcom/google/android/gms/cast/framework/media/NotificationAction;

    .line 132
    .line 133
    move/from16 v16, v9

    .line 134
    .line 135
    iget-object v9, v7, Lcom/google/android/gms/cast/framework/media/NotificationAction;->B:Ljava/lang/String;

    .line 136
    .line 137
    invoke-static {v9, v12}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 138
    .line 139
    .line 140
    move-result v18

    .line 141
    if-nez v18, :cond_9

    .line 142
    .line 143
    invoke-static {v9, v11}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 144
    .line 145
    .line 146
    move-result v18

    .line 147
    if-nez v18, :cond_9

    .line 148
    .line 149
    invoke-static {v9, v15}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 150
    .line 151
    .line 152
    move-result v18

    .line 153
    if-eqz v18, :cond_8

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_8
    invoke-virtual {v0, v6, v9, v7}, Lׅ/wt2;->X(Landroid/support/v4/media/session/х;Ljava/lang/String;Lcom/google/android/gms/cast/framework/media/NotificationAction;)V

    .line 157
    .line 158
    .line 159
    goto :goto_5

    .line 160
    :cond_9
    :goto_4
    invoke-virtual {v0, v9, v1, v5}, Lׅ/wt2;->A(Ljava/lang/String;ILandroid/os/Bundle;)J

    .line 161
    .line 162
    .line 163
    move-result-wide v18

    .line 164
    or-long v13, v13, v18

    .line 165
    .line 166
    :goto_5
    move/from16 v9, v16

    .line 167
    .line 168
    move-object/from16 v7, v17

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_a
    if-eqz v8, :cond_d

    .line 172
    .line 173
    iget-object v7, v8, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->B:Ljava/util/ArrayList;

    .line 174
    .line 175
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 176
    .line 177
    .line 178
    move-result v9

    .line 179
    const/4 v10, 0x0

    .line 180
    :goto_6
    if-ge v10, v9, :cond_d

    .line 181
    .line 182
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v16

    .line 186
    add-int/lit8 v10, v10, 0x1

    .line 187
    .line 188
    move-object/from16 v17, v7

    .line 189
    .line 190
    move-object/from16 v7, v16

    .line 191
    .line 192
    check-cast v7, Ljava/lang/String;

    .line 193
    .line 194
    invoke-static {v7, v12}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 195
    .line 196
    .line 197
    move-result v16

    .line 198
    if-nez v16, :cond_b

    .line 199
    .line 200
    invoke-static {v7, v11}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 201
    .line 202
    .line 203
    move-result v16

    .line 204
    if-nez v16, :cond_b

    .line 205
    .line 206
    invoke-static {v7, v15}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 207
    .line 208
    .line 209
    move-result v16

    .line 210
    if-eqz v16, :cond_c

    .line 211
    .line 212
    :cond_b
    move/from16 v16, v9

    .line 213
    .line 214
    goto :goto_7

    .line 215
    :cond_c
    move/from16 v16, v9

    .line 216
    .line 217
    const/4 v9, 0x0

    .line 218
    invoke-virtual {v0, v6, v7, v9}, Lׅ/wt2;->X(Landroid/support/v4/media/session/х;Ljava/lang/String;Lcom/google/android/gms/cast/framework/media/NotificationAction;)V

    .line 219
    .line 220
    .line 221
    goto :goto_8

    .line 222
    :goto_7
    invoke-virtual {v0, v7, v1, v5}, Lׅ/wt2;->A(Ljava/lang/String;ILandroid/os/Bundle;)J

    .line 223
    .line 224
    .line 225
    move-result-wide v18

    .line 226
    or-long v13, v13, v18

    .line 227
    .line 228
    :goto_8
    move/from16 v9, v16

    .line 229
    .line 230
    move-object/from16 v7, v17

    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_d
    iput-wide v13, v6, Landroid/support/v4/media/session/х;->х:J

    .line 234
    .line 235
    invoke-virtual {v6}, Landroid/support/v4/media/session/х;->B()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    goto :goto_a

    .line 240
    :cond_e
    :goto_9
    invoke-virtual {v6}, Landroid/support/v4/media/session/х;->B()Landroid/support/v4/media/session/PlaybackStateCompat;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    :goto_a
    invoke-virtual {v3, v6}, Lׅ/ft0;->G(Landroid/support/v4/media/session/PlaybackStateCompat;)V

    .line 245
    .line 246
    .line 247
    const-string v6, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 248
    .line 249
    const/4 v7, 0x1

    .line 250
    if-eqz v8, :cond_f

    .line 251
    .line 252
    iget-boolean v9, v8, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->q:Z

    .line 253
    .line 254
    if-eqz v9, :cond_f

    .line 255
    .line 256
    invoke-virtual {v5, v6, v7}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 257
    .line 258
    .line 259
    :cond_f
    const-string v9, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 260
    .line 261
    if-eqz v8, :cond_10

    .line 262
    .line 263
    iget-boolean v8, v8, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->r:Z

    .line 264
    .line 265
    if-eqz v8, :cond_10

    .line 266
    .line 267
    invoke-virtual {v5, v9, v7}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 268
    .line 269
    .line 270
    :cond_10
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 271
    .line 272
    .line 273
    move-result v6

    .line 274
    if-nez v6, :cond_11

    .line 275
    .line 276
    invoke-virtual {v5, v9}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 277
    .line 278
    .line 279
    move-result v6

    .line 280
    if-eqz v6, :cond_12

    .line 281
    .line 282
    :cond_11
    iget-object v6, v4, Lׅ/zs0;->В:Landroid/media/session/MediaSession;

    .line 283
    .line 284
    invoke-virtual {v6, v5}, Landroid/media/session/MediaSession;->setExtras(Landroid/os/Bundle;)V

    .line 285
    .line 286
    .line 287
    :cond_12
    if-eqz v1, :cond_1b

    .line 288
    .line 289
    iget-object v1, v0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 290
    .line 291
    if-eqz v1, :cond_14

    .line 292
    .line 293
    iget-object v1, v0, Lׅ/wt2;->Х:Landroid/content/ComponentName;

    .line 294
    .line 295
    if-nez v1, :cond_13

    .line 296
    .line 297
    const/4 v9, 0x0

    .line 298
    goto :goto_b

    .line 299
    :cond_13
    new-instance v3, Landroid/content/Intent;

    .line 300
    .line 301
    invoke-direct {v3}, Landroid/content/Intent;-><init>()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v3, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 305
    .line 306
    .line 307
    sget v1, Lׅ/ul2;->В:I

    .line 308
    .line 309
    const/high16 v5, 0x8000000

    .line 310
    .line 311
    or-int/2addr v1, v5

    .line 312
    iget-object v5, v0, Lׅ/wt2;->В:Landroid/content/Context;

    .line 313
    .line 314
    const/4 v6, 0x0

    .line 315
    invoke-static {v5, v6, v3, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 316
    .line 317
    .line 318
    move-result-object v9

    .line 319
    :goto_b
    if-eqz v9, :cond_14

    .line 320
    .line 321
    iget-object v1, v4, Lׅ/zs0;->В:Landroid/media/session/MediaSession;

    .line 322
    .line 323
    invoke-virtual {v1, v9}, Landroid/media/session/MediaSession;->setSessionActivity(Landroid/app/PendingIntent;)V

    .line 324
    .line 325
    .line 326
    :cond_14
    iget-object v1, v0, Lׅ/wt2;->H:Lׅ/hd1;

    .line 327
    .line 328
    if-eqz v1, :cond_1a

    .line 329
    .line 330
    iget-object v3, v0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 331
    .line 332
    if-eqz v3, :cond_1a

    .line 333
    .line 334
    if-eqz v2, :cond_1a

    .line 335
    .line 336
    iget-object v4, v2, Lcom/google/android/gms/cast/MediaInfo;->x:Lcom/google/android/gms/cast/MediaMetadata;

    .line 337
    .line 338
    if-eqz v4, :cond_1a

    .line 339
    .line 340
    iget-object v5, v4, Lcom/google/android/gms/cast/MediaMetadata;->A:Landroid/os/Bundle;

    .line 341
    .line 342
    invoke-virtual {v1}, Lׅ/hd1;->у()Z

    .line 343
    .line 344
    .line 345
    move-result v1

    .line 346
    if-eqz v1, :cond_15

    .line 347
    .line 348
    const-wide/16 v11, 0x0

    .line 349
    .line 350
    goto :goto_c

    .line 351
    :cond_15
    iget-wide v11, v2, Lcom/google/android/gms/cast/MediaInfo;->y:J

    .line 352
    .line 353
    :goto_c
    const-string v1, "com.google.android.gms.cast.metadata.TITLE"

    .line 354
    .line 355
    invoke-static {v7, v1}, Lcom/google/android/gms/cast/MediaMetadata;->К(ILjava/lang/String;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v5, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    const-string v2, "com.google.android.gms.cast.metadata.SUBTITLE"

    .line 363
    .line 364
    invoke-static {v7, v2}, Lcom/google/android/gms/cast/MediaMetadata;->К(ILjava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v5, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-virtual {v0}, Lׅ/wt2;->Х()Lׅ/yf0;

    .line 372
    .line 373
    .line 374
    move-result-object v5

    .line 375
    const-string v6, "android.media.metadata.DURATION"

    .line 376
    .line 377
    invoke-virtual {v5, v6, v11, v12}, Lׅ/yf0;->Р(Ljava/lang/String;J)V

    .line 378
    .line 379
    .line 380
    if-eqz v1, :cond_16

    .line 381
    .line 382
    const-string v6, "android.media.metadata.TITLE"

    .line 383
    .line 384
    invoke-virtual {v5, v6, v1}, Lׅ/yf0;->P(Ljava/lang/String;Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    const-string v6, "android.media.metadata.DISPLAY_TITLE"

    .line 388
    .line 389
    invoke-virtual {v5, v6, v1}, Lׅ/yf0;->P(Ljava/lang/String;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    :cond_16
    if-eqz v2, :cond_17

    .line 393
    .line 394
    const-string v1, "android.media.metadata.DISPLAY_SUBTITLE"

    .line 395
    .line 396
    invoke-virtual {v5, v1, v2}, Lׅ/yf0;->P(Ljava/lang/String;Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    :cond_17
    new-instance v1, Landroid/support/v4/media/MediaMetadataCompat;

    .line 400
    .line 401
    iget-object v2, v5, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v2, Landroid/os/Bundle;

    .line 404
    .line 405
    invoke-direct {v1, v2}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v3, v1}, Lׅ/ft0;->F(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v0, v4}, Lׅ/wt2;->х(Lcom/google/android/gms/cast/MediaMetadata;)Landroid/net/Uri;

    .line 412
    .line 413
    .line 414
    move-result-object v1

    .line 415
    if-eqz v1, :cond_18

    .line 416
    .line 417
    iget-object v2, v0, Lׅ/wt2;->x:Lׅ/dn;

    .line 418
    .line 419
    invoke-virtual {v2, v1}, Lׅ/dn;->Х(Landroid/net/Uri;)V

    .line 420
    .line 421
    .line 422
    const/4 v9, 0x0

    .line 423
    goto :goto_d

    .line 424
    :cond_18
    const/4 v6, 0x0

    .line 425
    const/4 v9, 0x0

    .line 426
    invoke-virtual {v0, v9, v6}, Lׅ/wt2;->B(Landroid/graphics/Bitmap;I)V

    .line 427
    .line 428
    .line 429
    :goto_d
    invoke-virtual {v0, v4}, Lׅ/wt2;->х(Lcom/google/android/gms/cast/MediaMetadata;)Landroid/net/Uri;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    if-eqz v1, :cond_19

    .line 434
    .line 435
    iget-object v2, v0, Lׅ/wt2;->y:Lׅ/dn;

    .line 436
    .line 437
    invoke-virtual {v2, v1}, Lׅ/dn;->Х(Landroid/net/Uri;)V

    .line 438
    .line 439
    .line 440
    return-void

    .line 441
    :cond_19
    const/4 v1, 0x3

    .line 442
    invoke-virtual {v0, v9, v1}, Lׅ/wt2;->B(Landroid/graphics/Bitmap;I)V

    .line 443
    .line 444
    .line 445
    :cond_1a
    :goto_e
    return-void

    .line 446
    :cond_1b
    new-instance v1, Landroid/os/Bundle;

    .line 447
    .line 448
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 449
    .line 450
    .line 451
    new-instance v2, Landroid/support/v4/media/MediaMetadataCompat;

    .line 452
    .line 453
    invoke-direct {v2, v1}, Landroid/support/v4/media/MediaMetadataCompat;-><init>(Landroid/os/Bundle;)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v3, v2}, Lׅ/ft0;->F(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 457
    .line 458
    .line 459
    return-void
.end method

.method public final Х()Lׅ/yf0;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/wt2;->P:Lׅ/ft0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, v0, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lׅ/yf0;

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Landroid/support/v4/media/session/B;

    .line 14
    .line 15
    iget-object v0, v0, Landroid/support/v4/media/session/B;->В:Landroid/media/session/MediaController;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/media/session/MediaController;->getMetadata()Landroid/media/MediaMetadata;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    sget-object v1, Landroid/support/v4/media/MediaMetadataCompat;->X:Lׅ/k9;

    .line 24
    .line 25
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaMetadata;->writeToParcel(Landroid/os/Parcel;I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 34
    .line 35
    .line 36
    sget-object v2, Landroid/support/v4/media/MediaMetadataCompat;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 37
    .line 38
    invoke-interface {v2, v1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Landroid/support/v4/media/MediaMetadataCompat;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 45
    .line 46
    .line 47
    iput-object v0, v2, Landroid/support/v4/media/MediaMetadataCompat;->A:Landroid/media/MediaMetadata;

    .line 48
    .line 49
    move-object v1, v2

    .line 50
    :cond_1
    :goto_0
    if-nez v1, :cond_2

    .line 51
    .line 52
    new-instance v0, Lׅ/yf0;

    .line 53
    .line 54
    const/16 v1, 0xc

    .line 55
    .line 56
    invoke-direct {v0, v1}, Lׅ/yf0;-><init>(I)V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_2
    new-instance v0, Lׅ/yf0;

    .line 61
    .line 62
    invoke-direct {v0, v1}, Lׅ/yf0;-><init>(Landroid/support/v4/media/MediaMetadataCompat;)V

    .line 63
    .line 64
    .line 65
    return-object v0
.end method

.method public final у()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/wt2;->B:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/google/android/gms/cast/framework/CastOptions;->H:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/wt2;->К:Lׅ/fd;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/wt2;->K:Lׅ/ad2;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Landroid/content/Intent;

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/wt2;->В:Landroid/content/Context;

    .line 18
    .line 19
    const-class v2, Lcom/google/android/gms/cast/framework/ReconnectionService;

    .line 20
    .line 21
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v0}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final х(Lcom/google/android/gms/cast/MediaMetadata;)Landroid/net/Uri;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/wt2;->B:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/cast/framework/CastOptions;->K:Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->у()V

    .line 9
    .line 10
    .line 11
    :goto_0
    iget-object v0, p1, Lcom/google/android/gms/cast/MediaMetadata;->B:Ljava/util/List;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object p1, p1, Lcom/google/android/gms/cast/MediaMetadata;->B:Ljava/util/List;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/google/android/gms/common/images/WebImage;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object p1, v1

    .line 33
    :goto_1
    if-nez p1, :cond_2

    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_2
    iget-object p1, p1, Lcom/google/android/gms/common/images/WebImage;->A:Landroid/net/Uri;

    .line 37
    .line 38
    return-object p1
.end method

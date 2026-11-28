.class public final Lׅ/tp2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final о:Lׅ/zm0;


# instance fields
.field public final A:Landroid/content/ComponentName;

.field public final B:Landroid/app/NotificationManager;

.field public H:Lׅ/xw0;

.field public K:Lׅ/ka1;

.field public O:Lׅ/xw0;

.field public P:Lׅ/xw0;

.field public X:[I

.field public p:Lׅ/xw0;

.field public final x:J

.field public final y:Lׅ/mm;

.field public final А:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

.field public final В:Landroid/content/Context;

.field public К:Lׅ/mp2;

.field public Н:Lׅ/xw0;

.field public О:Lׅ/xw0;

.field public Р:Lׅ/xw0;

.field public Х:Ljava/util/ArrayList;

.field public р:Lׅ/xw0;

.field public final у:Landroid/content/res/Resources;

.field public final х:Landroid/content/ComponentName;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "MediaNotificationProxy"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/tp2;->о:Lׅ/zm0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/tp2;->Х:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p1, p0, Lׅ/tp2;->В:Landroid/content/Context;

    .line 12
    .line 13
    const-string v0, "notification"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/app/NotificationManager;

    .line 20
    .line 21
    iput-object v0, p0, Lׅ/tp2;->B:Landroid/app/NotificationManager;

    .line 22
    .line 23
    sget-object v1, Lׅ/qj;->К:Lׅ/zm0;

    .line 24
    .line 25
    invoke-static {}, Lׅ/vp0;->x()V

    .line 26
    .line 27
    .line 28
    sget-object v1, Lׅ/qj;->Н:Lׅ/qj;

    .line 29
    .line 30
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lׅ/vp0;->x()V

    .line 34
    .line 35
    .line 36
    iget-object v1, v1, Lׅ/qj;->х:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 37
    .line 38
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, v1, Lcom/google/android/gms/cast/framework/CastOptions;->K:Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 42
    .line 43
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v2, v1, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->x:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 47
    .line 48
    invoke-static {v2}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object v2, p0, Lׅ/tp2;->А:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->В()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    iput-object v3, p0, Lׅ/tp2;->у:Landroid/content/res/Resources;

    .line 61
    .line 62
    new-instance v4, Landroid/content/ComponentName;

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    iget-object v1, v1, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->B:Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct {v4, v5, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iput-object v4, p0, Lׅ/tp2;->A:Landroid/content/ComponentName;

    .line 74
    .line 75
    iget-object v1, v2, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->x:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-nez v4, :cond_0

    .line 82
    .line 83
    new-instance v4, Landroid/content/ComponentName;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-direct {v4, v5, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iput-object v4, p0, Lׅ/tp2;->х:Landroid/content/ComponentName;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    const/4 v1, 0x0

    .line 96
    iput-object v1, p0, Lׅ/tp2;->х:Landroid/content/ComponentName;

    .line 97
    .line 98
    :goto_0
    iget-wide v4, v2, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->X:J

    .line 99
    .line 100
    iput-wide v4, p0, Lׅ/tp2;->x:J

    .line 101
    .line 102
    iget v1, v2, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->c:I

    .line 103
    .line 104
    invoke-virtual {v3, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    new-instance v2, Lcom/google/android/gms/cast/framework/media/ImageHints;

    .line 109
    .line 110
    const/4 v3, 0x1

    .line 111
    invoke-direct {v2, v3, v1, v1}, Lcom/google/android/gms/cast/framework/media/ImageHints;-><init>(III)V

    .line 112
    .line 113
    .line 114
    new-instance v1, Lׅ/mm;

    .line 115
    .line 116
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-direct {v1, v3, v2}, Lׅ/mm;-><init>(Landroid/content/Context;Lcom/google/android/gms/cast/framework/media/ImageHints;)V

    .line 121
    .line 122
    .line 123
    iput-object v1, p0, Lׅ/tp2;->y:Lׅ/mm;

    .line 124
    .line 125
    invoke-static {}, Lׅ/pl2;->c()Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_1

    .line 130
    .line 131
    if-eqz v0, :cond_1

    .line 132
    .line 133
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    const v1, 0x7f0803f3

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    new-instance v1, Landroid/app/NotificationChannel;

    .line 145
    .line 146
    const-string v2, "cast_media_notification"

    .line 147
    .line 148
    const/4 v3, 0x2

    .line 149
    invoke-direct {v1, v2, p1, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 150
    .line 151
    .line 152
    const/4 p1, 0x0

    .line 153
    invoke-virtual {v1, p1}, Landroid/app/NotificationChannel;->setShowBadge(Z)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 157
    .line 158
    .line 159
    :cond_1
    sget-object p1, Lׅ/eq2;->Y:Lׅ/eq2;

    .line 160
    .line 161
    invoke-static {p1}, Lׅ/bq2;->В(Lׅ/eq2;)V

    .line 162
    .line 163
    .line 164
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lׅ/tp2;->B:Landroid/app/NotificationManager;

    .line 4
    .line 5
    if-eqz v0, :cond_1b

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/tp2;->К:Lׅ/mp2;

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_e

    .line 12
    .line 13
    :cond_0
    iget-object v2, v1, Lׅ/tp2;->K:Lׅ/ka1;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v2, v2, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Landroid/graphics/Bitmap;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-le v5, v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-gt v5, v3, :cond_2

    .line 36
    .line 37
    :cond_1
    move-object v2, v4

    .line 38
    :cond_2
    new-instance v5, Lׅ/bx0;

    .line 39
    .line 40
    iget-object v6, v1, Lׅ/tp2;->В:Landroid/content/Context;

    .line 41
    .line 42
    const-string v7, "cast_media_notification"

    .line 43
    .line 44
    invoke-direct {v5, v6, v7}, Lׅ/bx0;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    if-nez v2, :cond_3

    .line 48
    .line 49
    move-object v7, v4

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 52
    .line 53
    const/16 v8, 0x1b

    .line 54
    .line 55
    if-lt v7, v8, :cond_4

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    iget-object v7, v5, Lׅ/bx0;->В:Landroid/content/Context;

    .line 59
    .line 60
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    const v8, 0x7f0b000f

    .line 65
    .line 66
    .line 67
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    const v9, 0x7f0b000e

    .line 72
    .line 73
    .line 74
    invoke-virtual {v7, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    if-gt v9, v8, :cond_5

    .line 83
    .line 84
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 85
    .line 86
    .line 87
    move-result v9

    .line 88
    if-gt v9, v7, :cond_5

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_5
    int-to-double v8, v8

    .line 92
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 93
    .line 94
    .line 95
    move-result v10

    .line 96
    invoke-static {v3, v10}, Ljava/lang/Math;->max(II)I

    .line 97
    .line 98
    .line 99
    move-result v10

    .line 100
    int-to-double v10, v10

    .line 101
    div-double/2addr v8, v10

    .line 102
    int-to-double v10, v7

    .line 103
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    invoke-static {v3, v7}, Ljava/lang/Math;->max(II)I

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    int-to-double v12, v7

    .line 112
    div-double/2addr v10, v12

    .line 113
    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->min(DD)D

    .line 114
    .line 115
    .line 116
    move-result-wide v7

    .line 117
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    int-to-double v9, v9

    .line 122
    mul-double v9, v9, v7

    .line 123
    .line 124
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 125
    .line 126
    .line 127
    move-result-wide v9

    .line 128
    double-to-int v9, v9

    .line 129
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    int-to-double v10, v10

    .line 134
    mul-double v10, v10, v7

    .line 135
    .line 136
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 137
    .line 138
    .line 139
    move-result-wide v7

    .line 140
    double-to-int v7, v7

    .line 141
    invoke-static {v2, v9, v7, v3}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    :goto_0
    sget-object v7, Landroidx/core/graphics/drawable/IconCompat;->К:Landroid/graphics/PorterDuff$Mode;

    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    new-instance v7, Landroidx/core/graphics/drawable/IconCompat;

    .line 151
    .line 152
    invoke-direct {v7, v3}, Landroidx/core/graphics/drawable/IconCompat;-><init>(I)V

    .line 153
    .line 154
    .line 155
    iput-object v2, v7, Landroidx/core/graphics/drawable/IconCompat;->B:Ljava/lang/Object;

    .line 156
    .line 157
    :goto_1
    iput-object v7, v5, Lׅ/bx0;->x:Landroidx/core/graphics/drawable/IconCompat;

    .line 158
    .line 159
    iget-object v2, v1, Lׅ/tp2;->А:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 160
    .line 161
    iget v7, v2, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->y:I

    .line 162
    .line 163
    iget-object v8, v5, Lׅ/bx0;->р:Landroid/app/Notification;

    .line 164
    .line 165
    iput v7, v8, Landroid/app/Notification;->icon:I

    .line 166
    .line 167
    iget-object v7, v1, Lׅ/tp2;->К:Lׅ/mp2;

    .line 168
    .line 169
    iget-object v7, v7, Lׅ/mp2;->A:Ljava/lang/String;

    .line 170
    .line 171
    invoke-static {v7}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    iput-object v7, v5, Lׅ/bx0;->х:Ljava/lang/CharSequence;

    .line 176
    .line 177
    iget v7, v2, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->с:I

    .line 178
    .line 179
    iget-object v9, v1, Lׅ/tp2;->К:Lׅ/mp2;

    .line 180
    .line 181
    iget-object v9, v9, Lׅ/mp2;->х:Ljava/lang/String;

    .line 182
    .line 183
    new-array v10, v3, [Ljava/lang/Object;

    .line 184
    .line 185
    const/4 v11, 0x0

    .line 186
    aput-object v9, v10, v11

    .line 187
    .line 188
    iget-object v9, v1, Lׅ/tp2;->у:Landroid/content/res/Resources;

    .line 189
    .line 190
    invoke-virtual {v9, v7, v10}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    invoke-static {v7}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    iput-object v7, v5, Lׅ/bx0;->Х:Ljava/lang/CharSequence;

    .line 199
    .line 200
    iget v7, v8, Landroid/app/Notification;->flags:I

    .line 201
    .line 202
    or-int/lit8 v7, v7, 0x2

    .line 203
    .line 204
    iput v7, v8, Landroid/app/Notification;->flags:I

    .line 205
    .line 206
    iput-boolean v11, v5, Lׅ/bx0;->у:Z

    .line 207
    .line 208
    iput v3, v5, Lׅ/bx0;->H:I

    .line 209
    .line 210
    iget-object v7, v1, Lׅ/tp2;->х:Landroid/content/ComponentName;

    .line 211
    .line 212
    if-nez v7, :cond_6

    .line 213
    .line 214
    move-object v7, v4

    .line 215
    goto/16 :goto_3

    .line 216
    .line 217
    :cond_6
    new-instance v8, Landroid/content/Intent;

    .line 218
    .line 219
    invoke-direct {v8}, Landroid/content/Intent;-><init>()V

    .line 220
    .line 221
    .line 222
    const-string v9, "targetActivity"

    .line 223
    .line 224
    invoke-virtual {v8, v9, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v7}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    invoke-virtual {v8, v9}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v8, v7}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 235
    .line 236
    .line 237
    new-instance v7, Ljava/util/ArrayList;

    .line 238
    .line 239
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v8}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 243
    .line 244
    .line 245
    move-result-object v9

    .line 246
    if-nez v9, :cond_7

    .line 247
    .line 248
    invoke-virtual {v6}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 249
    .line 250
    .line 251
    move-result-object v9

    .line 252
    invoke-virtual {v8, v9}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 253
    .line 254
    .line 255
    move-result-object v9

    .line 256
    :cond_7
    if-eqz v9, :cond_8

    .line 257
    .line 258
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 259
    .line 260
    .line 261
    move-result v10

    .line 262
    :try_start_0
    invoke-static {v6, v9}, Lׅ/yn1;->Р(Landroid/content/Context;Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 263
    .line 264
    .line 265
    move-result-object v9

    .line 266
    :goto_2
    if-eqz v9, :cond_8

    .line 267
    .line 268
    invoke-virtual {v7, v10, v9}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v9}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 272
    .line 273
    .line 274
    move-result-object v9

    .line 275
    invoke-static {v6, v9}, Lׅ/yn1;->Р(Landroid/content/Context;Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 276
    .line 277
    .line 278
    move-result-object v9
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 279
    goto :goto_2

    .line 280
    :catch_0
    move-exception v0

    .line 281
    const-string v2, "TaskStackBuilder"

    .line 282
    .line 283
    const-string v3, "Bad ComponentName while traversing activity parent metadata"

    .line 284
    .line 285
    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 286
    .line 287
    .line 288
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 289
    .line 290
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 291
    .line 292
    .line 293
    throw v2

    .line 294
    :cond_8
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    sget v8, Lׅ/hl2;->В:I

    .line 298
    .line 299
    const/high16 v9, 0x8000000

    .line 300
    .line 301
    or-int/2addr v8, v9

    .line 302
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 303
    .line 304
    .line 305
    move-result v9

    .line 306
    if-nez v9, :cond_1a

    .line 307
    .line 308
    new-array v9, v11, [Landroid/content/Intent;

    .line 309
    .line 310
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v7

    .line 314
    check-cast v7, [Landroid/content/Intent;

    .line 315
    .line 316
    new-instance v9, Landroid/content/Intent;

    .line 317
    .line 318
    aget-object v10, v7, v11

    .line 319
    .line 320
    invoke-direct {v9, v10}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 321
    .line 322
    .line 323
    const v10, 0x1000c000

    .line 324
    .line 325
    .line 326
    invoke-virtual {v9, v10}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 327
    .line 328
    .line 329
    move-result-object v9

    .line 330
    aput-object v9, v7, v11

    .line 331
    .line 332
    invoke-static {v6, v3, v7, v8, v4}, Landroid/app/PendingIntent;->getActivities(Landroid/content/Context;I[Landroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 333
    .line 334
    .line 335
    move-result-object v7

    .line 336
    :goto_3
    if-eqz v7, :cond_9

    .line 337
    .line 338
    iput-object v7, v5, Lׅ/bx0;->X:Landroid/app/PendingIntent;

    .line 339
    .line 340
    :cond_9
    iget-object v7, v2, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->n:Lׅ/wk2;

    .line 341
    .line 342
    sget-object v8, Lׅ/tp2;->о:Lׅ/zm0;

    .line 343
    .line 344
    if-eqz v7, :cond_12

    .line 345
    .line 346
    new-array v2, v11, [Ljava/lang/Object;

    .line 347
    .line 348
    const-string v9, "actionsProvider != null"

    .line 349
    .line 350
    invoke-virtual {v8, v9, v2}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    invoke-static {v7}, Lׅ/fu2;->B(Lׅ/wk2;)[I

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    if-nez v2, :cond_a

    .line 358
    .line 359
    move-object v2, v4

    .line 360
    goto :goto_4

    .line 361
    :cond_a
    invoke-virtual {v2}, [I->clone()Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    check-cast v2, [I

    .line 366
    .line 367
    :goto_4
    iput-object v2, v1, Lׅ/tp2;->X:[I

    .line 368
    .line 369
    invoke-static {v7}, Lׅ/fu2;->В(Lׅ/wk2;)Ljava/util/ArrayList;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    new-instance v7, Ljava/util/ArrayList;

    .line 374
    .line 375
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 376
    .line 377
    .line 378
    iput-object v7, v1, Lׅ/tp2;->Х:Ljava/util/ArrayList;

    .line 379
    .line 380
    if-nez v2, :cond_b

    .line 381
    .line 382
    goto/16 :goto_c

    .line 383
    .line 384
    :cond_b
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 385
    .line 386
    .line 387
    move-result v7

    .line 388
    const/4 v8, 0x0

    .line 389
    :cond_c
    :goto_5
    if-ge v8, v7, :cond_15

    .line 390
    .line 391
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v9

    .line 395
    add-int/lit8 v8, v8, 0x1

    .line 396
    .line 397
    check-cast v9, Lcom/google/android/gms/cast/framework/media/NotificationAction;

    .line 398
    .line 399
    iget-object v10, v9, Lcom/google/android/gms/cast/framework/media/NotificationAction;->B:Ljava/lang/String;

    .line 400
    .line 401
    const-string v12, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"

    .line 402
    .line 403
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v12

    .line 407
    if-nez v12, :cond_11

    .line 408
    .line 409
    const-string v12, "com.google.android.gms.cast.framework.action.SKIP_NEXT"

    .line 410
    .line 411
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    move-result v12

    .line 415
    if-nez v12, :cond_11

    .line 416
    .line 417
    const-string v12, "com.google.android.gms.cast.framework.action.SKIP_PREV"

    .line 418
    .line 419
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v12

    .line 423
    if-nez v12, :cond_11

    .line 424
    .line 425
    const-string v12, "com.google.android.gms.cast.framework.action.FORWARD"

    .line 426
    .line 427
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v12

    .line 431
    if-nez v12, :cond_11

    .line 432
    .line 433
    const-string v12, "com.google.android.gms.cast.framework.action.REWIND"

    .line 434
    .line 435
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v12

    .line 439
    if-nez v12, :cond_11

    .line 440
    .line 441
    const-string v12, "com.google.android.gms.cast.framework.action.STOP_CASTING"

    .line 442
    .line 443
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v12

    .line 447
    if-nez v12, :cond_11

    .line 448
    .line 449
    const-string v12, "com.google.android.gms.cast.framework.action.DISCONNECT"

    .line 450
    .line 451
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result v12

    .line 455
    if-eqz v12, :cond_d

    .line 456
    .line 457
    goto/16 :goto_9

    .line 458
    .line 459
    :cond_d
    new-instance v12, Landroid/content/Intent;

    .line 460
    .line 461
    invoke-direct {v12, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    iget-object v10, v1, Lׅ/tp2;->A:Landroid/content/ComponentName;

    .line 465
    .line 466
    invoke-virtual {v12, v10}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 467
    .line 468
    .line 469
    sget v10, Lׅ/hl2;->В:I

    .line 470
    .line 471
    invoke-static {v6, v11, v12, v10}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 472
    .line 473
    .line 474
    move-result-object v16

    .line 475
    iget v10, v9, Lcom/google/android/gms/cast/framework/media/NotificationAction;->A:I

    .line 476
    .line 477
    iget-object v9, v9, Lcom/google/android/gms/cast/framework/media/NotificationAction;->X:Ljava/lang/String;

    .line 478
    .line 479
    if-nez v10, :cond_e

    .line 480
    .line 481
    move-object v14, v4

    .line 482
    goto :goto_6

    .line 483
    :cond_e
    const-string v12, ""

    .line 484
    .line 485
    invoke-static {v10, v4, v12}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    .line 486
    .line 487
    .line 488
    move-result-object v10

    .line 489
    move-object v14, v10

    .line 490
    :goto_6
    new-instance v17, Landroid/os/Bundle;

    .line 491
    .line 492
    invoke-direct/range {v17 .. v17}, Landroid/os/Bundle;-><init>()V

    .line 493
    .line 494
    .line 495
    invoke-static {v9}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 496
    .line 497
    .line 498
    move-result-object v15

    .line 499
    new-instance v9, Ljava/util/ArrayList;

    .line 500
    .line 501
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 502
    .line 503
    .line 504
    new-instance v10, Ljava/util/ArrayList;

    .line 505
    .line 506
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 510
    .line 511
    .line 512
    move-result v12

    .line 513
    if-eqz v12, :cond_f

    .line 514
    .line 515
    move-object/from16 v19, v4

    .line 516
    .line 517
    goto :goto_7

    .line 518
    :cond_f
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 519
    .line 520
    .line 521
    move-result v12

    .line 522
    new-array v12, v12, [Lׅ/ub1;

    .line 523
    .line 524
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v9

    .line 528
    check-cast v9, [Lׅ/ub1;

    .line 529
    .line 530
    move-object/from16 v19, v9

    .line 531
    .line 532
    :goto_7
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 533
    .line 534
    .line 535
    move-result v9

    .line 536
    if-eqz v9, :cond_10

    .line 537
    .line 538
    move-object/from16 v18, v4

    .line 539
    .line 540
    goto :goto_8

    .line 541
    :cond_10
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 542
    .line 543
    .line 544
    move-result v9

    .line 545
    new-array v9, v9, [Lׅ/ub1;

    .line 546
    .line 547
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    move-result-object v9

    .line 551
    check-cast v9, [Lׅ/ub1;

    .line 552
    .line 553
    move-object/from16 v18, v9

    .line 554
    .line 555
    :goto_8
    new-instance v13, Lׅ/xw0;

    .line 556
    .line 557
    const/16 v20, 0x1

    .line 558
    .line 559
    move/from16 v21, v20

    .line 560
    .line 561
    invoke-direct/range {v13 .. v21}, Lׅ/xw0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lׅ/ub1;[Lׅ/ub1;ZZ)V

    .line 562
    .line 563
    .line 564
    goto :goto_a

    .line 565
    :cond_11
    :goto_9
    invoke-virtual {v1, v10}, Lׅ/tp2;->В(Ljava/lang/String;)Lׅ/xw0;

    .line 566
    .line 567
    .line 568
    move-result-object v13

    .line 569
    :goto_a
    if-eqz v13, :cond_c

    .line 570
    .line 571
    iget-object v9, v1, Lׅ/tp2;->Х:Ljava/util/ArrayList;

    .line 572
    .line 573
    invoke-virtual {v9, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    goto/16 :goto_5

    .line 577
    .line 578
    :cond_12
    new-array v6, v11, [Ljava/lang/Object;

    .line 579
    .line 580
    const-string v7, "actionsProvider == null"

    .line 581
    .line 582
    invoke-virtual {v8, v7, v6}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 583
    .line 584
    .line 585
    new-instance v6, Ljava/util/ArrayList;

    .line 586
    .line 587
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 588
    .line 589
    .line 590
    iput-object v6, v1, Lׅ/tp2;->Х:Ljava/util/ArrayList;

    .line 591
    .line 592
    iget-object v6, v2, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->B:Ljava/util/ArrayList;

    .line 593
    .line 594
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 595
    .line 596
    .line 597
    move-result v7

    .line 598
    const/4 v8, 0x0

    .line 599
    :cond_13
    :goto_b
    if-ge v8, v7, :cond_14

    .line 600
    .line 601
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    move-result-object v9

    .line 605
    add-int/lit8 v8, v8, 0x1

    .line 606
    .line 607
    check-cast v9, Ljava/lang/String;

    .line 608
    .line 609
    invoke-virtual {v1, v9}, Lׅ/tp2;->В(Ljava/lang/String;)Lׅ/xw0;

    .line 610
    .line 611
    .line 612
    move-result-object v9

    .line 613
    if-eqz v9, :cond_13

    .line 614
    .line 615
    iget-object v10, v1, Lׅ/tp2;->Х:Ljava/util/ArrayList;

    .line 616
    .line 617
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 618
    .line 619
    .line 620
    goto :goto_b

    .line 621
    :cond_14
    iget-object v2, v2, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->A:[I

    .line 622
    .line 623
    array-length v6, v2

    .line 624
    invoke-static {v2, v6}, Ljava/util/Arrays;->copyOf([II)[I

    .line 625
    .line 626
    .line 627
    move-result-object v2

    .line 628
    invoke-virtual {v2}, [I->clone()Ljava/lang/Object;

    .line 629
    .line 630
    .line 631
    move-result-object v2

    .line 632
    check-cast v2, [I

    .line 633
    .line 634
    iput-object v2, v1, Lׅ/tp2;->X:[I

    .line 635
    .line 636
    :cond_15
    :goto_c
    iget-object v2, v1, Lׅ/tp2;->Х:Ljava/util/ArrayList;

    .line 637
    .line 638
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 639
    .line 640
    .line 641
    move-result v6

    .line 642
    :cond_16
    :goto_d
    if-ge v11, v6, :cond_17

    .line 643
    .line 644
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v7

    .line 648
    add-int/lit8 v11, v11, 0x1

    .line 649
    .line 650
    check-cast v7, Lׅ/xw0;

    .line 651
    .line 652
    if-eqz v7, :cond_16

    .line 653
    .line 654
    iget-object v8, v5, Lׅ/bx0;->B:Ljava/util/ArrayList;

    .line 655
    .line 656
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 657
    .line 658
    .line 659
    goto :goto_d

    .line 660
    :cond_17
    new-instance v2, Lׅ/cx0;

    .line 661
    .line 662
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 663
    .line 664
    .line 665
    iput-object v4, v2, Lׅ/cx0;->B:[I

    .line 666
    .line 667
    iget-object v4, v1, Lׅ/tp2;->X:[I

    .line 668
    .line 669
    if-eqz v4, :cond_18

    .line 670
    .line 671
    iput-object v4, v2, Lׅ/cx0;->B:[I

    .line 672
    .line 673
    :cond_18
    iget-object v4, v1, Lׅ/tp2;->К:Lׅ/mp2;

    .line 674
    .line 675
    iget-object v4, v4, Lׅ/mp2;->В:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 676
    .line 677
    if-eqz v4, :cond_19

    .line 678
    .line 679
    iput-object v4, v2, Lׅ/cx0;->А:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 680
    .line 681
    :cond_19
    invoke-virtual {v5, v2}, Lׅ/bx0;->А(Lׅ/ps;)V

    .line 682
    .line 683
    .line 684
    invoke-virtual {v5}, Lׅ/bx0;->В()Landroid/app/Notification;

    .line 685
    .line 686
    .line 687
    move-result-object v2

    .line 688
    const-string v4, "castMediaNotification"

    .line 689
    .line 690
    invoke-virtual {v0, v4, v3, v2}, Landroid/app/NotificationManager;->notify(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 691
    .line 692
    .line 693
    return-void

    .line 694
    :cond_1a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 695
    .line 696
    const-string v2, "No intents added to TaskStackBuilder; cannot getPendingIntent"

    .line 697
    .line 698
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 699
    .line 700
    .line 701
    throw v0

    .line 702
    :cond_1b
    :goto_e
    return-void
.end method

.method public final В(Ljava/lang/String;)Lׅ/xw0;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x1

    .line 10
    const-string v8, ""

    .line 11
    .line 12
    const/high16 v9, 0x8000000

    .line 13
    .line 14
    const-string v10, "googlecast-extra_skip_step_ms"

    .line 15
    .line 16
    iget-wide v11, v0, Lׅ/tp2;->x:J

    .line 17
    .line 18
    const/4 v13, 0x0

    .line 19
    iget-object v14, v0, Lׅ/tp2;->у:Landroid/content/res/Resources;

    .line 20
    .line 21
    const/4 v15, 0x0

    .line 22
    const-wide/16 v16, 0x2710

    .line 23
    .line 24
    iget-object v4, v0, Lׅ/tp2;->В:Landroid/content/Context;

    .line 25
    .line 26
    iget-object v5, v0, Lׅ/tp2;->A:Landroid/content/ComponentName;

    .line 27
    .line 28
    const-wide/16 v18, 0x7530

    .line 29
    .line 30
    iget-object v6, v0, Lׅ/tp2;->А:Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 31
    .line 32
    sparse-switch v2, :sswitch_data_0

    .line 33
    .line 34
    .line 35
    goto/16 :goto_27

    .line 36
    .line 37
    :sswitch_0
    const-string v2, "com.google.android.gms.cast.framework.action.FORWARD"

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-eqz v7, :cond_2c

    .line 44
    .line 45
    iget-object v1, v0, Lׅ/tp2;->р:Lׅ/xw0;

    .line 46
    .line 47
    if-nez v1, :cond_7

    .line 48
    .line 49
    new-instance v1, Landroid/content/Intent;

    .line 50
    .line 51
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v10, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    sget v2, Lׅ/hl2;->В:I

    .line 61
    .line 62
    or-int/2addr v2, v9

    .line 63
    invoke-static {v4, v15, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 64
    .line 65
    .line 66
    move-result-object v23

    .line 67
    sget-object v1, Lׅ/fu2;->В:Lׅ/zm0;

    .line 68
    .line 69
    cmp-long v1, v11, v16

    .line 70
    .line 71
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->p:I

    .line 72
    .line 73
    if-nez v1, :cond_0

    .line 74
    .line 75
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->О:I

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    cmp-long v3, v11, v18

    .line 79
    .line 80
    if-eqz v3, :cond_1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->O:I

    .line 84
    .line 85
    :goto_0
    iget v3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->g:I

    .line 86
    .line 87
    if-nez v1, :cond_2

    .line 88
    .line 89
    iget v3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->h:I

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    cmp-long v1, v11, v18

    .line 93
    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    iget v3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->i:I

    .line 98
    .line 99
    :goto_1
    invoke-virtual {v14, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-nez v2, :cond_4

    .line 104
    .line 105
    move-object/from16 v21, v13

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_4
    invoke-static {v2, v13, v8}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    move-object/from16 v21, v2

    .line 113
    .line 114
    :goto_2
    new-instance v24, Landroid/os/Bundle;

    .line 115
    .line 116
    invoke-direct/range {v24 .. v24}, Landroid/os/Bundle;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-static {v1}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 120
    .line 121
    .line 122
    move-result-object v22

    .line 123
    new-instance v1, Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 126
    .line 127
    .line 128
    new-instance v2, Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    if-eqz v3, :cond_5

    .line 138
    .line 139
    move-object/from16 v26, v13

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    new-array v3, v3, [Lׅ/ub1;

    .line 147
    .line 148
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    check-cast v1, [Lׅ/ub1;

    .line 153
    .line 154
    move-object/from16 v26, v1

    .line 155
    .line 156
    :goto_3
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_6

    .line 161
    .line 162
    :goto_4
    move-object/from16 v25, v13

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_6
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    new-array v1, v1, [Lׅ/ub1;

    .line 170
    .line 171
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    move-object v13, v1

    .line 176
    check-cast v13, [Lׅ/ub1;

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :goto_5
    new-instance v20, Lׅ/xw0;

    .line 180
    .line 181
    const/16 v27, 0x1

    .line 182
    .line 183
    move/from16 v28, v27

    .line 184
    .line 185
    invoke-direct/range {v20 .. v28}, Lׅ/xw0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lׅ/ub1;[Lׅ/ub1;ZZ)V

    .line 186
    .line 187
    .line 188
    move-object/from16 v1, v20

    .line 189
    .line 190
    iput-object v1, v0, Lׅ/tp2;->р:Lׅ/xw0;

    .line 191
    .line 192
    :cond_7
    iget-object v1, v0, Lׅ/tp2;->р:Lׅ/xw0;

    .line 193
    .line 194
    return-object v1

    .line 195
    :sswitch_1
    const-string v2, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"

    .line 196
    .line 197
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    if-eqz v7, :cond_2c

    .line 202
    .line 203
    iget-object v1, v0, Lׅ/tp2;->К:Lׅ/mp2;

    .line 204
    .line 205
    iget v3, v1, Lׅ/mp2;->А:I

    .line 206
    .line 207
    iget-boolean v1, v1, Lׅ/mp2;->B:Z

    .line 208
    .line 209
    if-eqz v1, :cond_d

    .line 210
    .line 211
    iget-object v1, v0, Lׅ/tp2;->H:Lׅ/xw0;

    .line 212
    .line 213
    if-nez v1, :cond_c

    .line 214
    .line 215
    const/4 v1, 0x2

    .line 216
    if-ne v3, v1, :cond_8

    .line 217
    .line 218
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->K:I

    .line 219
    .line 220
    iget v3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->a:I

    .line 221
    .line 222
    goto :goto_6

    .line 223
    :cond_8
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->H:I

    .line 224
    .line 225
    iget v3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->b:I

    .line 226
    .line 227
    :goto_6
    new-instance v6, Landroid/content/Intent;

    .line 228
    .line 229
    invoke-direct {v6, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v6, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 233
    .line 234
    .line 235
    sget v2, Lׅ/hl2;->В:I

    .line 236
    .line 237
    invoke-static {v4, v15, v6, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 238
    .line 239
    .line 240
    move-result-object v19

    .line 241
    invoke-virtual {v14, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    if-nez v1, :cond_9

    .line 246
    .line 247
    move-object/from16 v17, v13

    .line 248
    .line 249
    goto :goto_7

    .line 250
    :cond_9
    invoke-static {v1, v13, v8}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    move-object/from16 v17, v1

    .line 255
    .line 256
    :goto_7
    new-instance v20, Landroid/os/Bundle;

    .line 257
    .line 258
    invoke-direct/range {v20 .. v20}, Landroid/os/Bundle;-><init>()V

    .line 259
    .line 260
    .line 261
    invoke-static {v2}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 262
    .line 263
    .line 264
    move-result-object v18

    .line 265
    new-instance v1, Ljava/util/ArrayList;

    .line 266
    .line 267
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 268
    .line 269
    .line 270
    new-instance v2, Ljava/util/ArrayList;

    .line 271
    .line 272
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    if-eqz v3, :cond_a

    .line 280
    .line 281
    move-object/from16 v22, v13

    .line 282
    .line 283
    goto :goto_8

    .line 284
    :cond_a
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 285
    .line 286
    .line 287
    move-result v3

    .line 288
    new-array v3, v3, [Lׅ/ub1;

    .line 289
    .line 290
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    check-cast v1, [Lׅ/ub1;

    .line 295
    .line 296
    move-object/from16 v22, v1

    .line 297
    .line 298
    :goto_8
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    if-eqz v1, :cond_b

    .line 303
    .line 304
    :goto_9
    move-object/from16 v21, v13

    .line 305
    .line 306
    goto :goto_a

    .line 307
    :cond_b
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    new-array v1, v1, [Lׅ/ub1;

    .line 312
    .line 313
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    move-object v13, v1

    .line 318
    check-cast v13, [Lׅ/ub1;

    .line 319
    .line 320
    goto :goto_9

    .line 321
    :goto_a
    new-instance v16, Lׅ/xw0;

    .line 322
    .line 323
    const/16 v23, 0x1

    .line 324
    .line 325
    move/from16 v24, v23

    .line 326
    .line 327
    invoke-direct/range {v16 .. v24}, Lׅ/xw0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lׅ/ub1;[Lׅ/ub1;ZZ)V

    .line 328
    .line 329
    .line 330
    move-object/from16 v1, v16

    .line 331
    .line 332
    iput-object v1, v0, Lׅ/tp2;->H:Lׅ/xw0;

    .line 333
    .line 334
    :cond_c
    iget-object v1, v0, Lׅ/tp2;->H:Lׅ/xw0;

    .line 335
    .line 336
    return-object v1

    .line 337
    :cond_d
    iget-object v1, v0, Lׅ/tp2;->Н:Lׅ/xw0;

    .line 338
    .line 339
    if-nez v1, :cond_11

    .line 340
    .line 341
    new-instance v1, Landroid/content/Intent;

    .line 342
    .line 343
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 347
    .line 348
    .line 349
    sget v2, Lׅ/hl2;->В:I

    .line 350
    .line 351
    invoke-static {v4, v15, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 352
    .line 353
    .line 354
    move-result-object v19

    .line 355
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->Р:I

    .line 356
    .line 357
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->d:I

    .line 358
    .line 359
    invoke-virtual {v14, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v2

    .line 363
    if-nez v1, :cond_e

    .line 364
    .line 365
    move-object/from16 v17, v13

    .line 366
    .line 367
    goto :goto_b

    .line 368
    :cond_e
    invoke-static {v1, v13, v8}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    move-object/from16 v17, v1

    .line 373
    .line 374
    :goto_b
    new-instance v20, Landroid/os/Bundle;

    .line 375
    .line 376
    invoke-direct/range {v20 .. v20}, Landroid/os/Bundle;-><init>()V

    .line 377
    .line 378
    .line 379
    invoke-static {v2}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 380
    .line 381
    .line 382
    move-result-object v18

    .line 383
    new-instance v1, Ljava/util/ArrayList;

    .line 384
    .line 385
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 386
    .line 387
    .line 388
    new-instance v2, Ljava/util/ArrayList;

    .line 389
    .line 390
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 394
    .line 395
    .line 396
    move-result v3

    .line 397
    if-eqz v3, :cond_f

    .line 398
    .line 399
    move-object/from16 v22, v13

    .line 400
    .line 401
    goto :goto_c

    .line 402
    :cond_f
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 403
    .line 404
    .line 405
    move-result v3

    .line 406
    new-array v3, v3, [Lׅ/ub1;

    .line 407
    .line 408
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    check-cast v1, [Lׅ/ub1;

    .line 413
    .line 414
    move-object/from16 v22, v1

    .line 415
    .line 416
    :goto_c
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    if-eqz v1, :cond_10

    .line 421
    .line 422
    :goto_d
    move-object/from16 v21, v13

    .line 423
    .line 424
    goto :goto_e

    .line 425
    :cond_10
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 426
    .line 427
    .line 428
    move-result v1

    .line 429
    new-array v1, v1, [Lׅ/ub1;

    .line 430
    .line 431
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    move-object v13, v1

    .line 436
    check-cast v13, [Lׅ/ub1;

    .line 437
    .line 438
    goto :goto_d

    .line 439
    :goto_e
    new-instance v16, Lׅ/xw0;

    .line 440
    .line 441
    const/16 v23, 0x1

    .line 442
    .line 443
    move/from16 v24, v23

    .line 444
    .line 445
    invoke-direct/range {v16 .. v24}, Lׅ/xw0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lׅ/ub1;[Lׅ/ub1;ZZ)V

    .line 446
    .line 447
    .line 448
    move-object/from16 v1, v16

    .line 449
    .line 450
    iput-object v1, v0, Lׅ/tp2;->Н:Lׅ/xw0;

    .line 451
    .line 452
    :cond_11
    iget-object v1, v0, Lׅ/tp2;->Н:Lׅ/xw0;

    .line 453
    .line 454
    return-object v1

    .line 455
    :sswitch_2
    const-string v2, "com.google.android.gms.cast.framework.action.DISCONNECT"

    .line 456
    .line 457
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    move-result v7

    .line 461
    if-eqz v7, :cond_2c

    .line 462
    .line 463
    iget-object v1, v0, Lׅ/tp2;->О:Lׅ/xw0;

    .line 464
    .line 465
    if-nez v1, :cond_15

    .line 466
    .line 467
    new-instance v1, Landroid/content/Intent;

    .line 468
    .line 469
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v1, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 473
    .line 474
    .line 475
    sget v2, Lׅ/hl2;->В:I

    .line 476
    .line 477
    invoke-static {v4, v15, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 478
    .line 479
    .line 480
    move-result-object v19

    .line 481
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->С:I

    .line 482
    .line 483
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->m:I

    .line 484
    .line 485
    new-array v3, v3, [Ljava/lang/Object;

    .line 486
    .line 487
    aput-object v8, v3, v15

    .line 488
    .line 489
    invoke-virtual {v14, v2, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    if-nez v1, :cond_12

    .line 494
    .line 495
    move-object/from16 v17, v13

    .line 496
    .line 497
    goto :goto_f

    .line 498
    :cond_12
    invoke-static {v1, v13, v8}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    .line 499
    .line 500
    .line 501
    move-result-object v1

    .line 502
    move-object/from16 v17, v1

    .line 503
    .line 504
    :goto_f
    new-instance v20, Landroid/os/Bundle;

    .line 505
    .line 506
    invoke-direct/range {v20 .. v20}, Landroid/os/Bundle;-><init>()V

    .line 507
    .line 508
    .line 509
    invoke-static {v2}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 510
    .line 511
    .line 512
    move-result-object v18

    .line 513
    new-instance v1, Ljava/util/ArrayList;

    .line 514
    .line 515
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 516
    .line 517
    .line 518
    new-instance v2, Ljava/util/ArrayList;

    .line 519
    .line 520
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 524
    .line 525
    .line 526
    move-result v3

    .line 527
    if-eqz v3, :cond_13

    .line 528
    .line 529
    move-object/from16 v22, v13

    .line 530
    .line 531
    goto :goto_10

    .line 532
    :cond_13
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 533
    .line 534
    .line 535
    move-result v3

    .line 536
    new-array v3, v3, [Lׅ/ub1;

    .line 537
    .line 538
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v1

    .line 542
    check-cast v1, [Lׅ/ub1;

    .line 543
    .line 544
    move-object/from16 v22, v1

    .line 545
    .line 546
    :goto_10
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 547
    .line 548
    .line 549
    move-result v1

    .line 550
    if-eqz v1, :cond_14

    .line 551
    .line 552
    :goto_11
    move-object/from16 v21, v13

    .line 553
    .line 554
    goto :goto_12

    .line 555
    :cond_14
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 556
    .line 557
    .line 558
    move-result v1

    .line 559
    new-array v1, v1, [Lׅ/ub1;

    .line 560
    .line 561
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v1

    .line 565
    move-object v13, v1

    .line 566
    check-cast v13, [Lׅ/ub1;

    .line 567
    .line 568
    goto :goto_11

    .line 569
    :goto_12
    new-instance v16, Lׅ/xw0;

    .line 570
    .line 571
    const/16 v23, 0x1

    .line 572
    .line 573
    move/from16 v24, v23

    .line 574
    .line 575
    invoke-direct/range {v16 .. v24}, Lׅ/xw0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lׅ/ub1;[Lׅ/ub1;ZZ)V

    .line 576
    .line 577
    .line 578
    move-object/from16 v1, v16

    .line 579
    .line 580
    iput-object v1, v0, Lׅ/tp2;->О:Lׅ/xw0;

    .line 581
    .line 582
    :cond_15
    iget-object v1, v0, Lׅ/tp2;->О:Lׅ/xw0;

    .line 583
    .line 584
    return-object v1

    .line 585
    :sswitch_3
    const-string v2, "com.google.android.gms.cast.framework.action.STOP_CASTING"

    .line 586
    .line 587
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 588
    .line 589
    .line 590
    move-result v7

    .line 591
    if-eqz v7, :cond_2c

    .line 592
    .line 593
    iget-object v1, v0, Lׅ/tp2;->O:Lׅ/xw0;

    .line 594
    .line 595
    if-nez v1, :cond_19

    .line 596
    .line 597
    new-instance v1, Landroid/content/Intent;

    .line 598
    .line 599
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v1, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 603
    .line 604
    .line 605
    sget v2, Lׅ/hl2;->В:I

    .line 606
    .line 607
    invoke-static {v4, v15, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 608
    .line 609
    .line 610
    move-result-object v19

    .line 611
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->С:I

    .line 612
    .line 613
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->m:I

    .line 614
    .line 615
    invoke-virtual {v14, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v2

    .line 619
    if-nez v1, :cond_16

    .line 620
    .line 621
    move-object/from16 v17, v13

    .line 622
    .line 623
    goto :goto_13

    .line 624
    :cond_16
    invoke-static {v1, v13, v8}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    .line 625
    .line 626
    .line 627
    move-result-object v1

    .line 628
    move-object/from16 v17, v1

    .line 629
    .line 630
    :goto_13
    new-instance v20, Landroid/os/Bundle;

    .line 631
    .line 632
    invoke-direct/range {v20 .. v20}, Landroid/os/Bundle;-><init>()V

    .line 633
    .line 634
    .line 635
    invoke-static {v2}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 636
    .line 637
    .line 638
    move-result-object v18

    .line 639
    new-instance v1, Ljava/util/ArrayList;

    .line 640
    .line 641
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 642
    .line 643
    .line 644
    new-instance v2, Ljava/util/ArrayList;

    .line 645
    .line 646
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 647
    .line 648
    .line 649
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 650
    .line 651
    .line 652
    move-result v3

    .line 653
    if-eqz v3, :cond_17

    .line 654
    .line 655
    move-object/from16 v22, v13

    .line 656
    .line 657
    goto :goto_14

    .line 658
    :cond_17
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 659
    .line 660
    .line 661
    move-result v3

    .line 662
    new-array v3, v3, [Lׅ/ub1;

    .line 663
    .line 664
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 665
    .line 666
    .line 667
    move-result-object v1

    .line 668
    check-cast v1, [Lׅ/ub1;

    .line 669
    .line 670
    move-object/from16 v22, v1

    .line 671
    .line 672
    :goto_14
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 673
    .line 674
    .line 675
    move-result v1

    .line 676
    if-eqz v1, :cond_18

    .line 677
    .line 678
    :goto_15
    move-object/from16 v21, v13

    .line 679
    .line 680
    goto :goto_16

    .line 681
    :cond_18
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 682
    .line 683
    .line 684
    move-result v1

    .line 685
    new-array v1, v1, [Lׅ/ub1;

    .line 686
    .line 687
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v1

    .line 691
    move-object v13, v1

    .line 692
    check-cast v13, [Lׅ/ub1;

    .line 693
    .line 694
    goto :goto_15

    .line 695
    :goto_16
    new-instance v16, Lׅ/xw0;

    .line 696
    .line 697
    const/16 v23, 0x1

    .line 698
    .line 699
    move/from16 v24, v23

    .line 700
    .line 701
    invoke-direct/range {v16 .. v24}, Lׅ/xw0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lׅ/ub1;[Lׅ/ub1;ZZ)V

    .line 702
    .line 703
    .line 704
    move-object/from16 v1, v16

    .line 705
    .line 706
    iput-object v1, v0, Lׅ/tp2;->O:Lׅ/xw0;

    .line 707
    .line 708
    :cond_19
    iget-object v1, v0, Lׅ/tp2;->O:Lׅ/xw0;

    .line 709
    .line 710
    return-object v1

    .line 711
    :sswitch_4
    const-string v2, "com.google.android.gms.cast.framework.action.SKIP_PREV"

    .line 712
    .line 713
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 714
    .line 715
    .line 716
    move-result v7

    .line 717
    if-eqz v7, :cond_2c

    .line 718
    .line 719
    iget-object v1, v0, Lׅ/tp2;->К:Lׅ/mp2;

    .line 720
    .line 721
    iget-boolean v1, v1, Lׅ/mp2;->X:Z

    .line 722
    .line 723
    iget-object v3, v0, Lׅ/tp2;->P:Lׅ/xw0;

    .line 724
    .line 725
    if-nez v3, :cond_1e

    .line 726
    .line 727
    if-eqz v1, :cond_1a

    .line 728
    .line 729
    new-instance v1, Landroid/content/Intent;

    .line 730
    .line 731
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 732
    .line 733
    .line 734
    invoke-virtual {v1, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 735
    .line 736
    .line 737
    sget v2, Lׅ/hl2;->В:I

    .line 738
    .line 739
    invoke-static {v4, v15, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 740
    .line 741
    .line 742
    move-result-object v1

    .line 743
    move-object/from16 v18, v1

    .line 744
    .line 745
    goto :goto_17

    .line 746
    :cond_1a
    move-object/from16 v18, v13

    .line 747
    .line 748
    :goto_17
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->р:I

    .line 749
    .line 750
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->f:I

    .line 751
    .line 752
    invoke-virtual {v14, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 753
    .line 754
    .line 755
    move-result-object v2

    .line 756
    if-nez v1, :cond_1b

    .line 757
    .line 758
    move-object/from16 v16, v13

    .line 759
    .line 760
    goto :goto_18

    .line 761
    :cond_1b
    invoke-static {v1, v13, v8}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    .line 762
    .line 763
    .line 764
    move-result-object v1

    .line 765
    move-object/from16 v16, v1

    .line 766
    .line 767
    :goto_18
    new-instance v19, Landroid/os/Bundle;

    .line 768
    .line 769
    invoke-direct/range {v19 .. v19}, Landroid/os/Bundle;-><init>()V

    .line 770
    .line 771
    .line 772
    invoke-static {v2}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 773
    .line 774
    .line 775
    move-result-object v17

    .line 776
    new-instance v1, Ljava/util/ArrayList;

    .line 777
    .line 778
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 779
    .line 780
    .line 781
    new-instance v2, Ljava/util/ArrayList;

    .line 782
    .line 783
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 784
    .line 785
    .line 786
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 787
    .line 788
    .line 789
    move-result v3

    .line 790
    if-eqz v3, :cond_1c

    .line 791
    .line 792
    move-object/from16 v21, v13

    .line 793
    .line 794
    goto :goto_19

    .line 795
    :cond_1c
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 796
    .line 797
    .line 798
    move-result v3

    .line 799
    new-array v3, v3, [Lׅ/ub1;

    .line 800
    .line 801
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 802
    .line 803
    .line 804
    move-result-object v1

    .line 805
    check-cast v1, [Lׅ/ub1;

    .line 806
    .line 807
    move-object/from16 v21, v1

    .line 808
    .line 809
    :goto_19
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 810
    .line 811
    .line 812
    move-result v1

    .line 813
    if-eqz v1, :cond_1d

    .line 814
    .line 815
    :goto_1a
    move-object/from16 v20, v13

    .line 816
    .line 817
    goto :goto_1b

    .line 818
    :cond_1d
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 819
    .line 820
    .line 821
    move-result v1

    .line 822
    new-array v1, v1, [Lׅ/ub1;

    .line 823
    .line 824
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v1

    .line 828
    move-object v13, v1

    .line 829
    check-cast v13, [Lׅ/ub1;

    .line 830
    .line 831
    goto :goto_1a

    .line 832
    :goto_1b
    new-instance v15, Lׅ/xw0;

    .line 833
    .line 834
    const/16 v22, 0x1

    .line 835
    .line 836
    move/from16 v23, v22

    .line 837
    .line 838
    invoke-direct/range {v15 .. v23}, Lׅ/xw0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lׅ/ub1;[Lׅ/ub1;ZZ)V

    .line 839
    .line 840
    .line 841
    iput-object v15, v0, Lׅ/tp2;->P:Lׅ/xw0;

    .line 842
    .line 843
    :cond_1e
    iget-object v1, v0, Lׅ/tp2;->P:Lׅ/xw0;

    .line 844
    .line 845
    return-object v1

    .line 846
    :sswitch_5
    const-string v2, "com.google.android.gms.cast.framework.action.SKIP_NEXT"

    .line 847
    .line 848
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 849
    .line 850
    .line 851
    move-result v7

    .line 852
    if-eqz v7, :cond_2c

    .line 853
    .line 854
    iget-object v1, v0, Lׅ/tp2;->К:Lׅ/mp2;

    .line 855
    .line 856
    iget-boolean v1, v1, Lׅ/mp2;->Х:Z

    .line 857
    .line 858
    iget-object v3, v0, Lׅ/tp2;->Р:Lׅ/xw0;

    .line 859
    .line 860
    if-nez v3, :cond_23

    .line 861
    .line 862
    if-eqz v1, :cond_1f

    .line 863
    .line 864
    new-instance v1, Landroid/content/Intent;

    .line 865
    .line 866
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 867
    .line 868
    .line 869
    invoke-virtual {v1, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 870
    .line 871
    .line 872
    sget v2, Lׅ/hl2;->В:I

    .line 873
    .line 874
    invoke-static {v4, v15, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 875
    .line 876
    .line 877
    move-result-object v1

    .line 878
    move-object/from16 v18, v1

    .line 879
    .line 880
    goto :goto_1c

    .line 881
    :cond_1f
    move-object/from16 v18, v13

    .line 882
    .line 883
    :goto_1c
    iget v1, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->P:I

    .line 884
    .line 885
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->e:I

    .line 886
    .line 887
    invoke-virtual {v14, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 888
    .line 889
    .line 890
    move-result-object v2

    .line 891
    if-nez v1, :cond_20

    .line 892
    .line 893
    move-object/from16 v16, v13

    .line 894
    .line 895
    goto :goto_1d

    .line 896
    :cond_20
    invoke-static {v1, v13, v8}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    .line 897
    .line 898
    .line 899
    move-result-object v1

    .line 900
    move-object/from16 v16, v1

    .line 901
    .line 902
    :goto_1d
    new-instance v19, Landroid/os/Bundle;

    .line 903
    .line 904
    invoke-direct/range {v19 .. v19}, Landroid/os/Bundle;-><init>()V

    .line 905
    .line 906
    .line 907
    invoke-static {v2}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 908
    .line 909
    .line 910
    move-result-object v17

    .line 911
    new-instance v1, Ljava/util/ArrayList;

    .line 912
    .line 913
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 914
    .line 915
    .line 916
    new-instance v2, Ljava/util/ArrayList;

    .line 917
    .line 918
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 919
    .line 920
    .line 921
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 922
    .line 923
    .line 924
    move-result v3

    .line 925
    if-eqz v3, :cond_21

    .line 926
    .line 927
    move-object/from16 v21, v13

    .line 928
    .line 929
    goto :goto_1e

    .line 930
    :cond_21
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 931
    .line 932
    .line 933
    move-result v3

    .line 934
    new-array v3, v3, [Lׅ/ub1;

    .line 935
    .line 936
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-result-object v1

    .line 940
    check-cast v1, [Lׅ/ub1;

    .line 941
    .line 942
    move-object/from16 v21, v1

    .line 943
    .line 944
    :goto_1e
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 945
    .line 946
    .line 947
    move-result v1

    .line 948
    if-eqz v1, :cond_22

    .line 949
    .line 950
    :goto_1f
    move-object/from16 v20, v13

    .line 951
    .line 952
    goto :goto_20

    .line 953
    :cond_22
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 954
    .line 955
    .line 956
    move-result v1

    .line 957
    new-array v1, v1, [Lׅ/ub1;

    .line 958
    .line 959
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 960
    .line 961
    .line 962
    move-result-object v1

    .line 963
    move-object v13, v1

    .line 964
    check-cast v13, [Lׅ/ub1;

    .line 965
    .line 966
    goto :goto_1f

    .line 967
    :goto_20
    new-instance v15, Lׅ/xw0;

    .line 968
    .line 969
    const/16 v22, 0x1

    .line 970
    .line 971
    move/from16 v23, v22

    .line 972
    .line 973
    invoke-direct/range {v15 .. v23}, Lׅ/xw0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lׅ/ub1;[Lׅ/ub1;ZZ)V

    .line 974
    .line 975
    .line 976
    iput-object v15, v0, Lׅ/tp2;->Р:Lׅ/xw0;

    .line 977
    .line 978
    :cond_23
    iget-object v1, v0, Lׅ/tp2;->Р:Lׅ/xw0;

    .line 979
    .line 980
    return-object v1

    .line 981
    :sswitch_6
    const-string v2, "com.google.android.gms.cast.framework.action.REWIND"

    .line 982
    .line 983
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 984
    .line 985
    .line 986
    move-result v7

    .line 987
    if-eqz v7, :cond_2c

    .line 988
    .line 989
    iget-object v1, v0, Lׅ/tp2;->p:Lׅ/xw0;

    .line 990
    .line 991
    if-nez v1, :cond_2b

    .line 992
    .line 993
    new-instance v1, Landroid/content/Intent;

    .line 994
    .line 995
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 996
    .line 997
    .line 998
    invoke-virtual {v1, v5}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 999
    .line 1000
    .line 1001
    invoke-virtual {v1, v10, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 1002
    .line 1003
    .line 1004
    sget v2, Lׅ/hl2;->В:I

    .line 1005
    .line 1006
    or-int/2addr v2, v9

    .line 1007
    invoke-static {v4, v15, v1, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v23

    .line 1011
    sget-object v1, Lׅ/fu2;->В:Lׅ/zm0;

    .line 1012
    .line 1013
    cmp-long v1, v11, v16

    .line 1014
    .line 1015
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->о:I

    .line 1016
    .line 1017
    if-nez v1, :cond_24

    .line 1018
    .line 1019
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->o:I

    .line 1020
    .line 1021
    goto :goto_21

    .line 1022
    :cond_24
    cmp-long v3, v11, v18

    .line 1023
    .line 1024
    if-eqz v3, :cond_25

    .line 1025
    .line 1026
    goto :goto_21

    .line 1027
    :cond_25
    iget v2, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->C:I

    .line 1028
    .line 1029
    :goto_21
    iget v3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->j:I

    .line 1030
    .line 1031
    if-nez v1, :cond_26

    .line 1032
    .line 1033
    iget v3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->k:I

    .line 1034
    .line 1035
    goto :goto_22

    .line 1036
    :cond_26
    cmp-long v1, v11, v18

    .line 1037
    .line 1038
    if-eqz v1, :cond_27

    .line 1039
    .line 1040
    goto :goto_22

    .line 1041
    :cond_27
    iget v3, v6, Lcom/google/android/gms/cast/framework/media/NotificationOptions;->l:I

    .line 1042
    .line 1043
    :goto_22
    invoke-virtual {v14, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v1

    .line 1047
    if-nez v2, :cond_28

    .line 1048
    .line 1049
    move-object/from16 v21, v13

    .line 1050
    .line 1051
    goto :goto_23

    .line 1052
    :cond_28
    invoke-static {v2, v13, v8}, Landroidx/core/graphics/drawable/IconCompat;->B(ILandroid/content/res/Resources;Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v2

    .line 1056
    move-object/from16 v21, v2

    .line 1057
    .line 1058
    :goto_23
    new-instance v24, Landroid/os/Bundle;

    .line 1059
    .line 1060
    invoke-direct/range {v24 .. v24}, Landroid/os/Bundle;-><init>()V

    .line 1061
    .line 1062
    .line 1063
    invoke-static {v1}, Lׅ/bx0;->B(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v22

    .line 1067
    new-instance v1, Ljava/util/ArrayList;

    .line 1068
    .line 1069
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1070
    .line 1071
    .line 1072
    new-instance v2, Ljava/util/ArrayList;

    .line 1073
    .line 1074
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 1075
    .line 1076
    .line 1077
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1078
    .line 1079
    .line 1080
    move-result v3

    .line 1081
    if-eqz v3, :cond_29

    .line 1082
    .line 1083
    move-object/from16 v26, v13

    .line 1084
    .line 1085
    goto :goto_24

    .line 1086
    :cond_29
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1087
    .line 1088
    .line 1089
    move-result v3

    .line 1090
    new-array v3, v3, [Lׅ/ub1;

    .line 1091
    .line 1092
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v1

    .line 1096
    check-cast v1, [Lׅ/ub1;

    .line 1097
    .line 1098
    move-object/from16 v26, v1

    .line 1099
    .line 1100
    :goto_24
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1101
    .line 1102
    .line 1103
    move-result v1

    .line 1104
    if-eqz v1, :cond_2a

    .line 1105
    .line 1106
    :goto_25
    move-object/from16 v25, v13

    .line 1107
    .line 1108
    goto :goto_26

    .line 1109
    :cond_2a
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1110
    .line 1111
    .line 1112
    move-result v1

    .line 1113
    new-array v1, v1, [Lׅ/ub1;

    .line 1114
    .line 1115
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v1

    .line 1119
    move-object v13, v1

    .line 1120
    check-cast v13, [Lׅ/ub1;

    .line 1121
    .line 1122
    goto :goto_25

    .line 1123
    :goto_26
    new-instance v20, Lׅ/xw0;

    .line 1124
    .line 1125
    const/16 v27, 0x1

    .line 1126
    .line 1127
    move/from16 v28, v27

    .line 1128
    .line 1129
    invoke-direct/range {v20 .. v28}, Lׅ/xw0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lׅ/ub1;[Lׅ/ub1;ZZ)V

    .line 1130
    .line 1131
    .line 1132
    move-object/from16 v1, v20

    .line 1133
    .line 1134
    iput-object v1, v0, Lׅ/tp2;->p:Lׅ/xw0;

    .line 1135
    .line 1136
    :cond_2b
    iget-object v1, v0, Lׅ/tp2;->p:Lׅ/xw0;

    .line 1137
    .line 1138
    return-object v1

    .line 1139
    :cond_2c
    :goto_27
    new-array v2, v3, [Ljava/lang/Object;

    .line 1140
    .line 1141
    aput-object v1, v2, v15

    .line 1142
    .line 1143
    sget-object v1, Lׅ/tp2;->о:Lׅ/zm0;

    .line 1144
    .line 1145
    iget-object v3, v1, Lׅ/zm0;->В:Ljava/lang/String;

    .line 1146
    .line 1147
    const-string v4, "Action: %s is not a pre-defined action."

    .line 1148
    .line 1149
    invoke-virtual {v1, v4, v2}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v1

    .line 1153
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1154
    .line 1155
    .line 1156
    return-object v13

    .line 1157
    :sswitch_data_0
    .sparse-switch
        -0x655132e4 -> :sswitch_6
        -0x3855de4e -> :sswitch_5
        -0x3854c70e -> :sswitch_4
        -0x27d32f79 -> :sswitch_3
        -0x76b6783 -> :sswitch_2
        0xe0a3765 -> :sswitch_1
        0x51303e64 -> :sswitch_0
    .end sparse-switch
.end method

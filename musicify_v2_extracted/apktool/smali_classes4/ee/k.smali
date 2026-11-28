.class public final Lee/k;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final w:Lge/b;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/app/NotificationManager;

.field public final c:Lde/g;

.field public final d:Lde/c;

.field public final e:Landroid/content/ComponentName;

.field public final f:Landroid/content/ComponentName;

.field public g:Ljava/util/ArrayList;

.field public h:[I

.field public final i:J

.field public final j:Lee/b;

.field public final k:Lde/b;

.field public final l:Landroid/content/res/Resources;

.field public m:Lee/i;

.field public n:Lee/j;

.field public o:Lk2/j;

.field public p:Lk2/j;

.field public q:Lk2/j;

.field public r:Lk2/j;

.field public s:Lk2/j;

.field public t:Lk2/j;

.field public u:Lk2/j;

.field public v:Lk2/j;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "MediaNotificationProxy"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lee/k;->w:Lge/b;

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
    iput-object v0, p0, Lee/k;->g:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p1, p0, Lee/k;->a:Landroid/content/Context;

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
    iput-object v0, p0, Lee/k;->b:Landroid/app/NotificationManager;

    .line 22
    .line 23
    sget-object v1, Lce/b;->n:Lge/b;

    .line 24
    .line 25
    const-string v1, "Must be called from the main thread."

    .line 26
    .line 27
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sget-object v2, Lce/b;->p:Lce/b;

    .line 31
    .line 32
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v1}, Lne/m;->d(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, v2, Lce/b;->e:Lce/c;

    .line 39
    .line 40
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, v1, Lce/c;->f:Lde/a;

    .line 44
    .line 45
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object v2, v1, Lde/a;->d:Lde/g;

    .line 49
    .line 50
    invoke-static {v2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iput-object v2, p0, Lee/k;->c:Lde/g;

    .line 54
    .line 55
    invoke-virtual {v1}, Lde/a;->a0()Lde/c;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    iput-object v3, p0, Lee/k;->d:Lde/c;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    iput-object v3, p0, Lee/k;->l:Landroid/content/res/Resources;

    .line 66
    .line 67
    new-instance v4, Landroid/content/ComponentName;

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    iget-object v1, v1, Lde/a;->a:Ljava/lang/String;

    .line 74
    .line 75
    invoke-direct {v4, v5, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iput-object v4, p0, Lee/k;->e:Landroid/content/ComponentName;

    .line 79
    .line 80
    iget-object v1, v2, Lde/g;->d:Ljava/lang/String;

    .line 81
    .line 82
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-nez v4, :cond_0

    .line 87
    .line 88
    new-instance v4, Landroid/content/ComponentName;

    .line 89
    .line 90
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-direct {v4, v5, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iput-object v4, p0, Lee/k;->f:Landroid/content/ComponentName;

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    const/4 v1, 0x0

    .line 101
    iput-object v1, p0, Lee/k;->f:Landroid/content/ComponentName;

    .line 102
    .line 103
    :goto_0
    iget-wide v4, v2, Lde/g;->c:J

    .line 104
    .line 105
    iput-wide v4, p0, Lee/k;->i:J

    .line 106
    .line 107
    iget v1, v2, Lde/g;->T:I

    .line 108
    .line 109
    invoke-virtual {v3, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    new-instance v2, Lde/b;

    .line 114
    .line 115
    const/4 v3, 0x1

    .line 116
    invoke-direct {v2, v3, v1, v1}, Lde/b;-><init>(III)V

    .line 117
    .line 118
    .line 119
    iput-object v2, p0, Lee/k;->k:Lde/b;

    .line 120
    .line 121
    new-instance v1, Lee/b;

    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-direct {v1, v3, v2}, Lee/b;-><init>(Landroid/content/Context;Lde/b;)V

    .line 128
    .line 129
    .line 130
    iput-object v1, p0, Lee/k;->j:Lee/b;

    .line 131
    .line 132
    if-eqz v0, :cond_1

    .line 133
    .line 134
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    const p1, 0x7f1406d5

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    new-instance p1, Landroid/app/NotificationChannel;

    .line 146
    .line 147
    const-string v1, "cast_media_notification"

    .line 148
    .line 149
    const/4 v2, 0x2

    .line 150
    invoke-direct {p1, v1, p0, v2}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 151
    .line 152
    .line 153
    const/4 p0, 0x0

    .line 154
    invoke-virtual {p1, p0}, Landroid/app/NotificationChannel;->setShowBadge(Z)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 158
    .line 159
    .line 160
    :cond_1
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzad:Lcom/google/android/gms/internal/cast/N2;

    .line 161
    .line 162
    invoke-static {p0}, Lcom/google/android/gms/internal/cast/t3;->a(Lcom/google/android/gms/internal/cast/N2;)V

    .line 163
    .line 164
    .line 165
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 11

    .line 1
    iget-object v0, p0, Lee/k;->b:Landroid/app/NotificationManager;

    .line 2
    .line 3
    if-eqz v0, :cond_15

    .line 4
    .line 5
    iget-object v1, p0, Lee/k;->m:Lee/i;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_a

    .line 10
    .line 11
    :cond_0
    iget-object v1, p0, Lee/k;->n:Lee/j;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v1, v1, Lee/j;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Landroid/graphics/Bitmap;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-le v4, v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-gt v4, v2, :cond_2

    .line 34
    .line 35
    :cond_1
    move-object v1, v3

    .line 36
    :cond_2
    new-instance v4, Lk2/m;

    .line 37
    .line 38
    const-string v5, "cast_media_notification"

    .line 39
    .line 40
    iget-object v6, p0, Lee/k;->a:Landroid/content/Context;

    .line 41
    .line 42
    invoke-direct {v4, v6, v5}, Lk2/m;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4, v1}, Lk2/m;->e(Landroid/graphics/Bitmap;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lee/k;->c:Lde/g;

    .line 49
    .line 50
    iget v5, v1, Lde/g;->e:I

    .line 51
    .line 52
    iget-object v7, v4, Lk2/m;->w:Landroid/app/Notification;

    .line 53
    .line 54
    iput v5, v7, Landroid/app/Notification;->icon:I

    .line 55
    .line 56
    iget-object v5, p0, Lee/k;->m:Lee/i;

    .line 57
    .line 58
    iget-object v5, v5, Lee/i;->d:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v5}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    iput-object v5, v4, Lk2/m;->e:Ljava/lang/CharSequence;

    .line 65
    .line 66
    iget-object v5, p0, Lee/k;->m:Lee/i;

    .line 67
    .line 68
    iget-object v5, v5, Lee/i;->e:Ljava/lang/String;

    .line 69
    .line 70
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    iget-object v7, p0, Lee/k;->l:Landroid/content/res/Resources;

    .line 75
    .line 76
    iget v8, v1, Lde/g;->U:I

    .line 77
    .line 78
    invoke-virtual {v7, v8, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-static {v5}, Lk2/m;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    iput-object v5, v4, Lk2/m;->f:Ljava/lang/CharSequence;

    .line 87
    .line 88
    const/4 v5, 0x2

    .line 89
    invoke-virtual {v4, v5, v2}, Lk2/m;->d(IZ)V

    .line 90
    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    iput-boolean v5, v4, Lk2/m;->k:Z

    .line 94
    .line 95
    iput v2, v4, Lk2/m;->s:I

    .line 96
    .line 97
    iget-object v7, p0, Lee/k;->f:Landroid/content/ComponentName;

    .line 98
    .line 99
    if-nez v7, :cond_3

    .line 100
    .line 101
    move-object v7, v3

    .line 102
    goto :goto_1

    .line 103
    :cond_3
    new-instance v8, Landroid/content/Intent;

    .line 104
    .line 105
    invoke-direct {v8}, Landroid/content/Intent;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v9, "targetActivity"

    .line 109
    .line 110
    invoke-virtual {v8, v9, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    invoke-virtual {v8, v9}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v8, v7}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 121
    .line 122
    .line 123
    new-instance v7, Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v8}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    if-nez v9, :cond_4

    .line 133
    .line 134
    invoke-virtual {v6}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    invoke-virtual {v8, v9}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 139
    .line 140
    .line 141
    move-result-object v9

    .line 142
    :cond_4
    if-eqz v9, :cond_5

    .line 143
    .line 144
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 145
    .line 146
    .line 147
    move-result v10

    .line 148
    :try_start_0
    invoke-static {v6, v9}, Lk2/i;->a(Landroid/content/Context;Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    :goto_0
    if-eqz v9, :cond_5

    .line 153
    .line 154
    invoke-virtual {v7, v10, v9}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v9}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    invoke-static {v6, v9}, Lk2/i;->a(Landroid/content/Context;Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 162
    .line 163
    .line 164
    move-result-object v9
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 165
    goto :goto_0

    .line 166
    :catch_0
    move-exception p0

    .line 167
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 168
    .line 169
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 170
    .line 171
    .line 172
    throw v0

    .line 173
    :cond_5
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 177
    .line 178
    .line 179
    move-result v8

    .line 180
    if-nez v8, :cond_14

    .line 181
    .line 182
    new-array v8, v5, [Landroid/content/Intent;

    .line 183
    .line 184
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    check-cast v7, [Landroid/content/Intent;

    .line 189
    .line 190
    new-instance v8, Landroid/content/Intent;

    .line 191
    .line 192
    aget-object v9, v7, v5

    .line 193
    .line 194
    invoke-direct {v8, v9}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 195
    .line 196
    .line 197
    const v9, 0x1000c000

    .line 198
    .line 199
    .line 200
    invoke-virtual {v8, v9}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 201
    .line 202
    .line 203
    move-result-object v8

    .line 204
    aput-object v8, v7, v5

    .line 205
    .line 206
    const/high16 v8, 0xc000000

    .line 207
    .line 208
    invoke-static {v6, v2, v7, v8, v3}, Landroid/app/PendingIntent;->getActivities(Landroid/content/Context;I[Landroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    :goto_1
    if-eqz v7, :cond_6

    .line 213
    .line 214
    iput-object v7, v4, Lk2/m;->g:Landroid/app/PendingIntent;

    .line 215
    .line 216
    :cond_6
    sget-object v7, Lee/k;->w:Lge/b;

    .line 217
    .line 218
    iget-object v8, v1, Lde/g;->h0:Lde/L;

    .line 219
    .line 220
    if-eqz v8, :cond_c

    .line 221
    .line 222
    new-array v1, v5, [Ljava/lang/Object;

    .line 223
    .line 224
    const-string v9, "actionsProvider != null"

    .line 225
    .line 226
    invoke-virtual {v7, v9, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    sget-object v1, Lee/s;->a:Lge/b;

    .line 230
    .line 231
    :try_start_1
    invoke-interface {v8}, Lde/L;->h()[I

    .line 232
    .line 233
    .line 234
    move-result-object v1
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 235
    goto :goto_2

    .line 236
    :catch_1
    const-class v1, Lde/L;

    .line 237
    .line 238
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    const-string v7, "getCompactViewActionIndices"

    .line 243
    .line 244
    filled-new-array {v7, v1}, [Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    sget-object v7, Lee/s;->a:Lge/b;

    .line 249
    .line 250
    const-string v9, "Unable to call %s on %s."

    .line 251
    .line 252
    invoke-virtual {v7, v9, v1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    move-object v1, v3

    .line 256
    :goto_2
    if-nez v1, :cond_7

    .line 257
    .line 258
    move-object v1, v3

    .line 259
    goto :goto_3

    .line 260
    :cond_7
    invoke-virtual {v1}, [I->clone()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    check-cast v1, [I

    .line 265
    .line 266
    :goto_3
    iput-object v1, p0, Lee/k;->h:[I

    .line 267
    .line 268
    invoke-static {v8}, Lee/s;->a(Lde/L;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    new-instance v7, Ljava/util/ArrayList;

    .line 273
    .line 274
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 275
    .line 276
    .line 277
    iput-object v7, p0, Lee/k;->g:Ljava/util/ArrayList;

    .line 278
    .line 279
    if-nez v1, :cond_8

    .line 280
    .line 281
    goto/16 :goto_8

    .line 282
    .line 283
    :cond_8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    :cond_9
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 288
    .line 289
    .line 290
    move-result v7

    .line 291
    if-eqz v7, :cond_f

    .line 292
    .line 293
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v7

    .line 297
    check-cast v7, Lde/e;

    .line 298
    .line 299
    iget-object v8, v7, Lde/e;->a:Ljava/lang/String;

    .line 300
    .line 301
    const-string v9, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"

    .line 302
    .line 303
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v9

    .line 307
    iget-object v10, v7, Lde/e;->a:Ljava/lang/String;

    .line 308
    .line 309
    if-nez v9, :cond_b

    .line 310
    .line 311
    const-string v9, "com.google.android.gms.cast.framework.action.SKIP_NEXT"

    .line 312
    .line 313
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v9

    .line 317
    if-nez v9, :cond_b

    .line 318
    .line 319
    const-string v9, "com.google.android.gms.cast.framework.action.SKIP_PREV"

    .line 320
    .line 321
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v9

    .line 325
    if-nez v9, :cond_b

    .line 326
    .line 327
    const-string v9, "com.google.android.gms.cast.framework.action.FORWARD"

    .line 328
    .line 329
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v9

    .line 333
    if-nez v9, :cond_b

    .line 334
    .line 335
    const-string v9, "com.google.android.gms.cast.framework.action.REWIND"

    .line 336
    .line 337
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v9

    .line 341
    if-nez v9, :cond_b

    .line 342
    .line 343
    const-string v9, "com.google.android.gms.cast.framework.action.STOP_CASTING"

    .line 344
    .line 345
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v9

    .line 349
    if-nez v9, :cond_b

    .line 350
    .line 351
    const-string v9, "com.google.android.gms.cast.framework.action.DISCONNECT"

    .line 352
    .line 353
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v8

    .line 357
    if-eqz v8, :cond_a

    .line 358
    .line 359
    goto :goto_5

    .line 360
    :cond_a
    new-instance v8, Landroid/content/Intent;

    .line 361
    .line 362
    invoke-direct {v8, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    iget-object v9, p0, Lee/k;->e:Landroid/content/ComponentName;

    .line 366
    .line 367
    invoke-virtual {v8, v9}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 368
    .line 369
    .line 370
    const/high16 v9, 0x4000000

    .line 371
    .line 372
    invoke-static {v6, v5, v8, v9}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 373
    .line 374
    .line 375
    move-result-object v8

    .line 376
    new-instance v9, Lk2/j$a;

    .line 377
    .line 378
    iget v10, v7, Lde/e;->b:I

    .line 379
    .line 380
    iget-object v7, v7, Lde/e;->c:Ljava/lang/String;

    .line 381
    .line 382
    invoke-direct {v9, v10, v8, v7}, Lk2/j$a;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v9}, Lk2/j$a;->a()Lk2/j;

    .line 386
    .line 387
    .line 388
    move-result-object v7

    .line 389
    goto :goto_6

    .line 390
    :cond_b
    :goto_5
    invoke-virtual {p0, v10}, Lee/k;->b(Ljava/lang/String;)Lk2/j;

    .line 391
    .line 392
    .line 393
    move-result-object v7

    .line 394
    :goto_6
    if-eqz v7, :cond_9

    .line 395
    .line 396
    iget-object v8, p0, Lee/k;->g:Ljava/util/ArrayList;

    .line 397
    .line 398
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    goto :goto_4

    .line 402
    :cond_c
    new-array v5, v5, [Ljava/lang/Object;

    .line 403
    .line 404
    const-string v6, "actionsProvider == null"

    .line 405
    .line 406
    invoke-virtual {v7, v6, v5}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 407
    .line 408
    .line 409
    new-instance v5, Ljava/util/ArrayList;

    .line 410
    .line 411
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 412
    .line 413
    .line 414
    iput-object v5, p0, Lee/k;->g:Ljava/util/ArrayList;

    .line 415
    .line 416
    iget-object v5, v1, Lde/g;->a:Ljava/util/ArrayList;

    .line 417
    .line 418
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    :cond_d
    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 423
    .line 424
    .line 425
    move-result v6

    .line 426
    if-eqz v6, :cond_e

    .line 427
    .line 428
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v6

    .line 432
    check-cast v6, Ljava/lang/String;

    .line 433
    .line 434
    invoke-virtual {p0, v6}, Lee/k;->b(Ljava/lang/String;)Lk2/j;

    .line 435
    .line 436
    .line 437
    move-result-object v6

    .line 438
    if-eqz v6, :cond_d

    .line 439
    .line 440
    iget-object v7, p0, Lee/k;->g:Ljava/util/ArrayList;

    .line 441
    .line 442
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    goto :goto_7

    .line 446
    :cond_e
    iget-object v1, v1, Lde/g;->b:[I

    .line 447
    .line 448
    array-length v5, v1

    .line 449
    invoke-static {v1, v5}, Ljava/util/Arrays;->copyOf([II)[I

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    invoke-virtual {v1}, [I->clone()Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    check-cast v1, [I

    .line 458
    .line 459
    iput-object v1, p0, Lee/k;->h:[I

    .line 460
    .line 461
    :cond_f
    :goto_8
    iget-object v1, p0, Lee/k;->g:Ljava/util/ArrayList;

    .line 462
    .line 463
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    :cond_10
    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 468
    .line 469
    .line 470
    move-result v5

    .line 471
    if-eqz v5, :cond_11

    .line 472
    .line 473
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    move-result-object v5

    .line 477
    check-cast v5, Lk2/j;

    .line 478
    .line 479
    if-eqz v5, :cond_10

    .line 480
    .line 481
    iget-object v6, v4, Lk2/m;->b:Ljava/util/ArrayList;

    .line 482
    .line 483
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    goto :goto_9

    .line 487
    :cond_11
    new-instance v1, Lx3/b;

    .line 488
    .line 489
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 490
    .line 491
    .line 492
    iput-object v3, v1, Lx3/b;->b:[I

    .line 493
    .line 494
    iget-object v3, p0, Lee/k;->h:[I

    .line 495
    .line 496
    if-eqz v3, :cond_12

    .line 497
    .line 498
    iput-object v3, v1, Lx3/b;->b:[I

    .line 499
    .line 500
    :cond_12
    iget-object p0, p0, Lee/k;->m:Lee/i;

    .line 501
    .line 502
    iget-object p0, p0, Lee/i;->a:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 503
    .line 504
    if-eqz p0, :cond_13

    .line 505
    .line 506
    iput-object p0, v1, Lx3/b;->c:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 507
    .line 508
    :cond_13
    invoke-virtual {v4, v1}, Lk2/m;->f(Lk2/o;)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v4}, Lk2/m;->a()Landroid/app/Notification;

    .line 512
    .line 513
    .line 514
    move-result-object p0

    .line 515
    const-string v1, "castMediaNotification"

    .line 516
    .line 517
    invoke-virtual {v0, v1, v2, p0}, Landroid/app/NotificationManager;->notify(Ljava/lang/String;ILandroid/app/Notification;)V

    .line 518
    .line 519
    .line 520
    return-void

    .line 521
    :cond_14
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 522
    .line 523
    const-string v0, "No intents added to TaskStackBuilder; cannot getPendingIntent"

    .line 524
    .line 525
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    throw p0

    .line 529
    :cond_15
    :goto_a
    return-void
.end method

.method public final b(Ljava/lang/String;)Lk2/j;
    .locals 21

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
    const-string v3, "com.google.android.gms.cast.framework.action.REWIND"

    .line 10
    .line 11
    const-string v4, "com.google.android.gms.cast.framework.action.SKIP_NEXT"

    .line 12
    .line 13
    const-string v6, "com.google.android.gms.cast.framework.action.SKIP_PREV"

    .line 14
    .line 15
    const-string v7, "com.google.android.gms.cast.framework.action.STOP_CASTING"

    .line 16
    .line 17
    const-string v8, "com.google.android.gms.cast.framework.action.DISCONNECT"

    .line 18
    .line 19
    const-string v9, "com.google.android.gms.cast.framework.action.FORWARD"

    .line 20
    .line 21
    const-string v10, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"

    .line 22
    .line 23
    sparse-switch v2, :sswitch_data_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :sswitch_0
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    const/4 v2, 0x3

    .line 34
    goto :goto_1

    .line 35
    :sswitch_1
    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    goto :goto_1

    .line 43
    :sswitch_2
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    const/4 v2, 0x6

    .line 50
    goto :goto_1

    .line 51
    :sswitch_3
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_0

    .line 56
    .line 57
    const/4 v2, 0x5

    .line 58
    goto :goto_1

    .line 59
    :sswitch_4
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_0

    .line 64
    .line 65
    const/4 v2, 0x2

    .line 66
    goto :goto_1

    .line 67
    :sswitch_5
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_0

    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    goto :goto_1

    .line 75
    :sswitch_6
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_0

    .line 80
    .line 81
    const/4 v2, 0x4

    .line 82
    goto :goto_1

    .line 83
    :cond_0
    :goto_0
    const/4 v2, -0x1

    .line 84
    :goto_1
    const-wide/16 v16, 0x2710

    .line 85
    .line 86
    const-string v13, "googlecast-extra_skip_step_ms"

    .line 87
    .line 88
    const-wide/16 v18, 0x7530

    .line 89
    .line 90
    iget-wide v14, v0, Lee/k;->i:J

    .line 91
    .line 92
    const/16 v20, 0x0

    .line 93
    .line 94
    iget-object v12, v0, Lee/k;->l:Landroid/content/res/Resources;

    .line 95
    .line 96
    iget-object v5, v0, Lee/k;->a:Landroid/content/Context;

    .line 97
    .line 98
    iget-object v11, v0, Lee/k;->e:Landroid/content/ComponentName;

    .line 99
    .line 100
    iget-object v1, v0, Lee/k;->c:Lde/g;

    .line 101
    .line 102
    packed-switch v2, :pswitch_data_0

    .line 103
    .line 104
    .line 105
    filled-new-array/range {p1 .. p1}, [Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    sget-object v1, Lee/k;->w:Lge/b;

    .line 110
    .line 111
    const-string v2, "Action: %s is not a pre-defined action."

    .line 112
    .line 113
    invoke-virtual {v1, v2, v0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    return-object v20

    .line 117
    :pswitch_0
    iget-object v2, v0, Lee/k;->u:Lk2/j;

    .line 118
    .line 119
    if-nez v2, :cond_1

    .line 120
    .line 121
    new-instance v2, Landroid/content/Intent;

    .line 122
    .line 123
    invoke-direct {v2, v8}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2, v11}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 127
    .line 128
    .line 129
    const/4 v3, 0x0

    .line 130
    const/high16 v4, 0x4000000

    .line 131
    .line 132
    invoke-static {v5, v3, v2, v4}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    new-instance v3, Lk2/j$a;

    .line 137
    .line 138
    iget v4, v1, Lde/g;->Q:I

    .line 139
    .line 140
    const-string v5, ""

    .line 141
    .line 142
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    iget v1, v1, Lde/g;->g0:I

    .line 147
    .line 148
    invoke-virtual {v12, v1, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-direct {v3, v4, v2, v1}, Lk2/j$a;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v3}, Lk2/j$a;->a()Lk2/j;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    iput-object v1, v0, Lee/k;->u:Lk2/j;

    .line 160
    .line 161
    :cond_1
    iget-object v0, v0, Lee/k;->u:Lk2/j;

    .line 162
    .line 163
    return-object v0

    .line 164
    :pswitch_1
    iget-object v2, v0, Lee/k;->v:Lk2/j;

    .line 165
    .line 166
    if-nez v2, :cond_2

    .line 167
    .line 168
    new-instance v2, Landroid/content/Intent;

    .line 169
    .line 170
    invoke-direct {v2, v7}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2, v11}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 174
    .line 175
    .line 176
    const/4 v3, 0x0

    .line 177
    const/high16 v4, 0x4000000

    .line 178
    .line 179
    invoke-static {v5, v3, v2, v4}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    new-instance v3, Lk2/j$a;

    .line 184
    .line 185
    iget v4, v1, Lde/g;->Q:I

    .line 186
    .line 187
    iget v1, v1, Lde/g;->g0:I

    .line 188
    .line 189
    invoke-virtual {v12, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-direct {v3, v4, v2, v1}, Lk2/j$a;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v3}, Lk2/j$a;->a()Lk2/j;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    iput-object v1, v0, Lee/k;->v:Lk2/j;

    .line 201
    .line 202
    :cond_2
    iget-object v0, v0, Lee/k;->v:Lk2/j;

    .line 203
    .line 204
    return-object v0

    .line 205
    :pswitch_2
    iget-object v2, v0, Lee/k;->t:Lk2/j;

    .line 206
    .line 207
    if-nez v2, :cond_7

    .line 208
    .line 209
    new-instance v2, Landroid/content/Intent;

    .line 210
    .line 211
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2, v11}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v2, v13, v14, v15}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 218
    .line 219
    .line 220
    const/4 v3, 0x0

    .line 221
    const/high16 v4, 0xc000000

    .line 222
    .line 223
    invoke-static {v5, v3, v2, v4}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    sget-object v3, Lee/s;->a:Lge/b;

    .line 228
    .line 229
    cmp-long v3, v14, v16

    .line 230
    .line 231
    iget v4, v1, Lde/g;->H:I

    .line 232
    .line 233
    if-nez v3, :cond_3

    .line 234
    .line 235
    iget v4, v1, Lde/g;->L:I

    .line 236
    .line 237
    goto :goto_2

    .line 238
    :cond_3
    cmp-long v5, v14, v18

    .line 239
    .line 240
    if-eqz v5, :cond_4

    .line 241
    .line 242
    goto :goto_2

    .line 243
    :cond_4
    iget v4, v1, Lde/g;->M:I

    .line 244
    .line 245
    :goto_2
    if-nez v3, :cond_5

    .line 246
    .line 247
    iget v1, v1, Lde/g;->e0:I

    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_5
    cmp-long v3, v14, v18

    .line 251
    .line 252
    if-eqz v3, :cond_6

    .line 253
    .line 254
    iget v1, v1, Lde/g;->d0:I

    .line 255
    .line 256
    goto :goto_3

    .line 257
    :cond_6
    iget v1, v1, Lde/g;->f0:I

    .line 258
    .line 259
    :goto_3
    new-instance v3, Lk2/j$a;

    .line 260
    .line 261
    invoke-virtual {v12, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-direct {v3, v4, v2, v1}, Lk2/j$a;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v3}, Lk2/j$a;->a()Lk2/j;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    iput-object v1, v0, Lee/k;->t:Lk2/j;

    .line 273
    .line 274
    :cond_7
    iget-object v0, v0, Lee/k;->t:Lk2/j;

    .line 275
    .line 276
    return-object v0

    .line 277
    :pswitch_3
    iget-object v2, v0, Lee/k;->s:Lk2/j;

    .line 278
    .line 279
    if-nez v2, :cond_c

    .line 280
    .line 281
    new-instance v2, Landroid/content/Intent;

    .line 282
    .line 283
    invoke-direct {v2, v9}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v2, v11}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v2, v13, v14, v15}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 290
    .line 291
    .line 292
    const/4 v3, 0x0

    .line 293
    const/high16 v4, 0xc000000

    .line 294
    .line 295
    invoke-static {v5, v3, v2, v4}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    sget-object v3, Lee/s;->a:Lge/b;

    .line 300
    .line 301
    cmp-long v3, v14, v16

    .line 302
    .line 303
    iget v4, v1, Lde/g;->l:I

    .line 304
    .line 305
    if-nez v3, :cond_8

    .line 306
    .line 307
    iget v4, v1, Lde/g;->x:I

    .line 308
    .line 309
    goto :goto_4

    .line 310
    :cond_8
    cmp-long v5, v14, v18

    .line 311
    .line 312
    if-eqz v5, :cond_9

    .line 313
    .line 314
    goto :goto_4

    .line 315
    :cond_9
    iget v4, v1, Lde/g;->y:I

    .line 316
    .line 317
    :goto_4
    if-nez v3, :cond_a

    .line 318
    .line 319
    iget v1, v1, Lde/g;->b0:I

    .line 320
    .line 321
    goto :goto_5

    .line 322
    :cond_a
    cmp-long v3, v14, v18

    .line 323
    .line 324
    if-eqz v3, :cond_b

    .line 325
    .line 326
    iget v1, v1, Lde/g;->a0:I

    .line 327
    .line 328
    goto :goto_5

    .line 329
    :cond_b
    iget v1, v1, Lde/g;->c0:I

    .line 330
    .line 331
    :goto_5
    new-instance v3, Lk2/j$a;

    .line 332
    .line 333
    invoke-virtual {v12, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    invoke-direct {v3, v4, v2, v1}, Lk2/j$a;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v3}, Lk2/j$a;->a()Lk2/j;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    iput-object v1, v0, Lee/k;->s:Lk2/j;

    .line 345
    .line 346
    :cond_c
    iget-object v0, v0, Lee/k;->s:Lk2/j;

    .line 347
    .line 348
    return-object v0

    .line 349
    :pswitch_4
    iget-object v2, v0, Lee/k;->m:Lee/i;

    .line 350
    .line 351
    iget-boolean v2, v2, Lee/i;->g:Z

    .line 352
    .line 353
    iget-object v3, v0, Lee/k;->r:Lk2/j;

    .line 354
    .line 355
    if-nez v3, :cond_e

    .line 356
    .line 357
    if-eqz v2, :cond_d

    .line 358
    .line 359
    new-instance v2, Landroid/content/Intent;

    .line 360
    .line 361
    invoke-direct {v2, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v2, v11}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 365
    .line 366
    .line 367
    const/4 v3, 0x0

    .line 368
    const/high16 v4, 0x4000000

    .line 369
    .line 370
    invoke-static {v5, v3, v2, v4}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 371
    .line 372
    .line 373
    move-result-object v20

    .line 374
    :cond_d
    move-object/from16 v2, v20

    .line 375
    .line 376
    new-instance v3, Lk2/j$a;

    .line 377
    .line 378
    iget v4, v1, Lde/g;->k:I

    .line 379
    .line 380
    iget v1, v1, Lde/g;->Z:I

    .line 381
    .line 382
    invoke-virtual {v12, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    invoke-direct {v3, v4, v2, v1}, Lk2/j$a;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v3}, Lk2/j$a;->a()Lk2/j;

    .line 390
    .line 391
    .line 392
    move-result-object v1

    .line 393
    iput-object v1, v0, Lee/k;->r:Lk2/j;

    .line 394
    .line 395
    :cond_e
    iget-object v0, v0, Lee/k;->r:Lk2/j;

    .line 396
    .line 397
    return-object v0

    .line 398
    :pswitch_5
    iget-object v2, v0, Lee/k;->m:Lee/i;

    .line 399
    .line 400
    iget-boolean v2, v2, Lee/i;->f:Z

    .line 401
    .line 402
    iget-object v3, v0, Lee/k;->q:Lk2/j;

    .line 403
    .line 404
    if-nez v3, :cond_10

    .line 405
    .line 406
    if-eqz v2, :cond_f

    .line 407
    .line 408
    new-instance v2, Landroid/content/Intent;

    .line 409
    .line 410
    invoke-direct {v2, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v2, v11}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 414
    .line 415
    .line 416
    const/4 v3, 0x0

    .line 417
    const/high16 v4, 0x4000000

    .line 418
    .line 419
    invoke-static {v5, v3, v2, v4}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 420
    .line 421
    .line 422
    move-result-object v20

    .line 423
    :cond_f
    move-object/from16 v2, v20

    .line 424
    .line 425
    new-instance v3, Lk2/j$a;

    .line 426
    .line 427
    iget v4, v1, Lde/g;->j:I

    .line 428
    .line 429
    iget v1, v1, Lde/g;->Y:I

    .line 430
    .line 431
    invoke-virtual {v12, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    invoke-direct {v3, v4, v2, v1}, Lk2/j$a;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v3}, Lk2/j$a;->a()Lk2/j;

    .line 439
    .line 440
    .line 441
    move-result-object v1

    .line 442
    iput-object v1, v0, Lee/k;->q:Lk2/j;

    .line 443
    .line 444
    :cond_10
    iget-object v0, v0, Lee/k;->q:Lk2/j;

    .line 445
    .line 446
    return-object v0

    .line 447
    :pswitch_6
    iget-object v2, v0, Lee/k;->m:Lee/i;

    .line 448
    .line 449
    iget v3, v2, Lee/i;->c:I

    .line 450
    .line 451
    iget-boolean v2, v2, Lee/i;->b:Z

    .line 452
    .line 453
    if-eqz v2, :cond_13

    .line 454
    .line 455
    iget-object v2, v0, Lee/k;->p:Lk2/j;

    .line 456
    .line 457
    if-nez v2, :cond_12

    .line 458
    .line 459
    const/4 v2, 0x2

    .line 460
    if-ne v3, v2, :cond_11

    .line 461
    .line 462
    iget v2, v1, Lde/g;->f:I

    .line 463
    .line 464
    iget v1, v1, Lde/g;->V:I

    .line 465
    .line 466
    goto :goto_6

    .line 467
    :cond_11
    iget v2, v1, Lde/g;->g:I

    .line 468
    .line 469
    iget v1, v1, Lde/g;->W:I

    .line 470
    .line 471
    :goto_6
    new-instance v3, Landroid/content/Intent;

    .line 472
    .line 473
    invoke-direct {v3, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v3, v11}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 477
    .line 478
    .line 479
    const/4 v4, 0x0

    .line 480
    const/high16 v6, 0x4000000

    .line 481
    .line 482
    invoke-static {v5, v4, v3, v6}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 483
    .line 484
    .line 485
    move-result-object v3

    .line 486
    new-instance v4, Lk2/j$a;

    .line 487
    .line 488
    invoke-virtual {v12, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    invoke-direct {v4, v2, v3, v1}, Lk2/j$a;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {v4}, Lk2/j$a;->a()Lk2/j;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    iput-object v1, v0, Lee/k;->p:Lk2/j;

    .line 500
    .line 501
    :cond_12
    iget-object v0, v0, Lee/k;->p:Lk2/j;

    .line 502
    .line 503
    return-object v0

    .line 504
    :cond_13
    iget-object v2, v0, Lee/k;->o:Lk2/j;

    .line 505
    .line 506
    if-nez v2, :cond_14

    .line 507
    .line 508
    new-instance v2, Landroid/content/Intent;

    .line 509
    .line 510
    invoke-direct {v2, v10}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v2, v11}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 514
    .line 515
    .line 516
    const/4 v3, 0x0

    .line 517
    const/high16 v4, 0x4000000

    .line 518
    .line 519
    invoke-static {v5, v3, v2, v4}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 520
    .line 521
    .line 522
    move-result-object v2

    .line 523
    new-instance v3, Lk2/j$a;

    .line 524
    .line 525
    iget v4, v1, Lde/g;->h:I

    .line 526
    .line 527
    iget v1, v1, Lde/g;->X:I

    .line 528
    .line 529
    invoke-virtual {v12, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    invoke-direct {v3, v4, v2, v1}, Lk2/j$a;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v3}, Lk2/j$a;->a()Lk2/j;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    iput-object v1, v0, Lee/k;->o:Lk2/j;

    .line 541
    .line 542
    :cond_14
    iget-object v0, v0, Lee/k;->o:Lk2/j;

    .line 543
    .line 544
    return-object v0

    .line 545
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

    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

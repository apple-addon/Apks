.class public final Lׅ/aa0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final synthetic g:I


# instance fields
.field public A:Lׅ/ns0;

.field public final B:Ljava/util/HashMap;

.field public C:Lׅ/ns0;

.field public final H:Lׅ/fd1;

.field public final K:Ljava/util/ArrayList;

.field public final O:Lׅ/ps0;

.field public final P:Z

.field public final X:Landroid/content/Context;

.field public a:Lׅ/zr0;

.field public b:I

.field public c:Lׅ/cs0;

.field public d:Lׅ/ft0;

.field public e:Lׅ/ft0;

.field public final f:Lׅ/w90;

.field public o:Lׅ/ns0;

.field public p:Lׅ/pr0;

.field public final x:Ljava/util/ArrayList;

.field public final y:Ljava/util/ArrayList;

.field public final А:Lׅ/bd1;

.field public final В:Lׅ/x90;

.field public final К:Ljava/util/HashMap;

.field public final Н:Ljava/util/ArrayList;

.field public final О:Lׅ/z41;

.field public final Р:Lׅ/w90;

.field public С:Lׅ/ns0;

.field public Х:Lׅ/ls0;

.field public о:Lׅ/ss0;

.field public final р:Z

.field public с:Lׅ/zr0;

.field public final у:Ljava/util/HashMap;

.field public х:Lׅ/ds0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "AxMediaRouter"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/x90;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/x90;-><init>(Lׅ/aa0;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/aa0;->В:Lׅ/x90;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/aa0;->B:Ljava/util/HashMap;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lׅ/aa0;->x:Ljava/util/ArrayList;

    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lׅ/aa0;->y:Ljava/util/ArrayList;

    .line 31
    .line 32
    new-instance v0, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lׅ/aa0;->у:Ljava/util/HashMap;

    .line 38
    .line 39
    new-instance v0, Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lׅ/aa0;->К:Ljava/util/HashMap;

    .line 45
    .line 46
    new-instance v0, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, Lׅ/aa0;->K:Ljava/util/ArrayList;

    .line 52
    .line 53
    new-instance v0, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, Lׅ/aa0;->Н:Ljava/util/ArrayList;

    .line 59
    .line 60
    new-instance v0, Lׅ/fd1;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    iput v1, v0, Lׅ/fd1;->А:I

    .line 67
    .line 68
    const/4 v2, 0x3

    .line 69
    iput v2, v0, Lׅ/fd1;->A:I

    .line 70
    .line 71
    iput-object v0, p0, Lׅ/aa0;->H:Lׅ/fd1;

    .line 72
    .line 73
    new-instance v0, Lׅ/w90;

    .line 74
    .line 75
    invoke-direct {v0, p0}, Lׅ/w90;-><init>(Lׅ/aa0;)V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, Lׅ/aa0;->Р:Lׅ/w90;

    .line 79
    .line 80
    new-instance v0, Lׅ/w90;

    .line 81
    .line 82
    invoke-direct {v0, p0}, Lׅ/w90;-><init>(Lׅ/aa0;)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, Lׅ/aa0;->f:Lׅ/w90;

    .line 86
    .line 87
    iput-object p1, p0, Lׅ/aa0;->X:Landroid/content/Context;

    .line 88
    .line 89
    const-string v0, "activity"

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Landroid/app/ActivityManager;

    .line 96
    .line 97
    invoke-virtual {v0}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput-boolean v0, p0, Lׅ/aa0;->P:Z

    .line 102
    .line 103
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 104
    .line 105
    const/4 v2, 0x1

    .line 106
    const/16 v3, 0x1e

    .line 107
    .line 108
    if-lt v0, v3, :cond_0

    .line 109
    .line 110
    sget v4, Lׅ/lt0;->B:I

    .line 111
    .line 112
    new-instance v4, Landroid/content/Intent;

    .line 113
    .line 114
    const-class v5, Lׅ/lt0;

    .line 115
    .line 116
    invoke-direct {v4, p1, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-virtual {v4, v5}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-virtual {v5, v4, v1}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    if-lez v4, :cond_0

    .line 139
    .line 140
    const/4 v4, 0x1

    .line 141
    goto :goto_0

    .line 142
    :cond_0
    const/4 v4, 0x0

    .line 143
    :goto_0
    iput-boolean v4, p0, Lׅ/aa0;->р:Z

    .line 144
    .line 145
    sget v5, Lׅ/bz1;->В:I

    .line 146
    .line 147
    new-instance v5, Landroid/content/Intent;

    .line 148
    .line 149
    const-class v6, Lׅ/bz1;

    .line 150
    .line 151
    invoke-direct {v5, p1, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    invoke-virtual {v5, v6}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    invoke-virtual {v6, v5, v1}, Landroid/content/pm/PackageManager;->queryBroadcastReceivers(Landroid/content/Intent;I)Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 170
    .line 171
    .line 172
    const/4 v1, 0x0

    .line 173
    if-lt v0, v3, :cond_1

    .line 174
    .line 175
    if-eqz v4, :cond_1

    .line 176
    .line 177
    new-instance v3, Lׅ/pr0;

    .line 178
    .line 179
    new-instance v4, Lׅ/w90;

    .line 180
    .line 181
    invoke-direct {v4, p0}, Lׅ/w90;-><init>(Lׅ/aa0;)V

    .line 182
    .line 183
    .line 184
    invoke-direct {v3, p1, v4}, Lׅ/pr0;-><init>(Landroid/content/Context;Lׅ/w90;)V

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_1
    move-object v3, v1

    .line 189
    :goto_1
    iput-object v3, p0, Lׅ/aa0;->p:Lׅ/pr0;

    .line 190
    .line 191
    const/16 v3, 0x18

    .line 192
    .line 193
    if-lt v0, v3, :cond_2

    .line 194
    .line 195
    new-instance v0, Lׅ/v41;

    .line 196
    .line 197
    invoke-direct {v0, p1, p0}, Lׅ/z41;-><init>(Landroid/content/Context;Lׅ/aa0;)V

    .line 198
    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_2
    new-instance v0, Lׅ/z41;

    .line 202
    .line 203
    invoke-direct {v0, p1, p0}, Lׅ/z41;-><init>(Landroid/content/Context;Lׅ/aa0;)V

    .line 204
    .line 205
    .line 206
    :goto_2
    iput-object v0, p0, Lׅ/aa0;->О:Lׅ/z41;

    .line 207
    .line 208
    new-instance v3, Lׅ/ps0;

    .line 209
    .line 210
    new-instance v4, Lׅ/u70;

    .line 211
    .line 212
    invoke-direct {v4, v2, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    invoke-direct {v3, v4}, Lׅ/ps0;-><init>(Lׅ/u70;)V

    .line 216
    .line 217
    .line 218
    iput-object v3, p0, Lׅ/aa0;->O:Lׅ/ps0;

    .line 219
    .line 220
    invoke-virtual {p0, v0, v2}, Lׅ/aa0;->В(Lׅ/fs0;Z)V

    .line 221
    .line 222
    .line 223
    iget-object v0, p0, Lׅ/aa0;->p:Lׅ/pr0;

    .line 224
    .line 225
    if-eqz v0, :cond_3

    .line 226
    .line 227
    invoke-virtual {p0, v0, v2}, Lׅ/aa0;->В(Lׅ/fs0;Z)V

    .line 228
    .line 229
    .line 230
    :cond_3
    new-instance v0, Lׅ/bd1;

    .line 231
    .line 232
    invoke-direct {v0, p1, p0}, Lׅ/bd1;-><init>(Landroid/content/Context;Lׅ/aa0;)V

    .line 233
    .line 234
    .line 235
    iput-object v0, p0, Lׅ/aa0;->А:Lׅ/bd1;

    .line 236
    .line 237
    iget-boolean p1, v0, Lׅ/bd1;->X:Z

    .line 238
    .line 239
    if-nez p1, :cond_4

    .line 240
    .line 241
    iput-boolean v2, v0, Lׅ/bd1;->X:Z

    .line 242
    .line 243
    new-instance p1, Landroid/content/IntentFilter;

    .line 244
    .line 245
    invoke-direct {p1}, Landroid/content/IntentFilter;-><init>()V

    .line 246
    .line 247
    .line 248
    const-string v2, "android.intent.action.PACKAGE_ADDED"

    .line 249
    .line 250
    invoke-virtual {p1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    const-string v2, "android.intent.action.PACKAGE_REMOVED"

    .line 254
    .line 255
    invoke-virtual {p1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    const-string v2, "android.intent.action.PACKAGE_CHANGED"

    .line 259
    .line 260
    invoke-virtual {p1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    const-string v2, "android.intent.action.PACKAGE_REPLACED"

    .line 264
    .line 265
    invoke-virtual {p1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    const-string v2, "android.intent.action.PACKAGE_RESTARTED"

    .line 269
    .line 270
    invoke-virtual {p1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    const-string v2, "package"

    .line 274
    .line 275
    invoke-virtual {p1, v2}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    iget-object v2, v0, Lׅ/bd1;->В:Landroid/content/Context;

    .line 279
    .line 280
    iget-object v3, v0, Lׅ/bd1;->x:Lׅ/t6;

    .line 281
    .line 282
    iget-object v4, v0, Lׅ/bd1;->А:Landroid/os/Handler;

    .line 283
    .line 284
    invoke-virtual {v2, v3, p1, v1, v4}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    .line 285
    .line 286
    .line 287
    iget-object p1, v0, Lׅ/bd1;->y:Lׅ/q0;

    .line 288
    .line 289
    invoke-virtual {v4, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 290
    .line 291
    .line 292
    :cond_4
    return-void
.end method


# virtual methods
.method public final A(Lׅ/fs0;)Lׅ/ms0;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/aa0;->K:Ljava/util/ArrayList;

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
    :cond_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lׅ/ms0;

    .line 17
    .line 18
    iget-object v4, v3, Lׅ/ms0;->В:Lׅ/fs0;

    .line 19
    .line 20
    if-ne v4, p1, :cond_0

    .line 21
    .line 22
    return-object v3

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method public final B(Lׅ/ms0;Ljava/lang/String;)Ljava/lang/String;
    .locals 10

    .line 1
    iget-object v0, p1, Lׅ/ms0;->A:Lׅ/yf0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Landroid/content/ComponentName;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/ComponentName;->flattenToShortString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-boolean p1, p1, Lׅ/ms0;->А:Z

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    move-object v1, p2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-string v1, ":"

    .line 18
    .line 19
    invoke-static {v0, v1, p2}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :goto_0
    iget-object v2, p0, Lׅ/aa0;->К:Ljava/util/HashMap;

    .line 24
    .line 25
    if-nez p1, :cond_7

    .line 26
    .line 27
    iget-object p1, p0, Lׅ/aa0;->y:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    :goto_1
    const/4 v6, -0x1

    .line 36
    if-ge v5, v3, :cond_2

    .line 37
    .line 38
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    check-cast v7, Lׅ/ns0;

    .line 43
    .line 44
    iget-object v7, v7, Lׅ/ns0;->А:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-eqz v7, :cond_1

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    const/4 v5, -0x1

    .line 57
    :goto_2
    if-gez v5, :cond_3

    .line 58
    .line 59
    goto :goto_6

    .line 60
    :cond_3
    new-instance v3, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    const-string v5, "Either "

    .line 63
    .line 64
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v5, " isn\'t unique in "

    .line 71
    .line 72
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v5, " or we\'re trying to assign a unique ID for an already added route"

    .line 79
    .line 80
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const-string v5, "AxMediaRouter"

    .line 88
    .line 89
    invoke-static {v5, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    const/4 v3, 0x2

    .line 93
    :goto_3
    sget-object v5, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 94
    .line 95
    new-instance v5, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v7, "_"

    .line 104
    .line 105
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    const/4 v8, 0x0

    .line 120
    :goto_4
    if-ge v8, v7, :cond_5

    .line 121
    .line 122
    invoke-virtual {p1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    check-cast v9, Lׅ/ns0;

    .line 127
    .line 128
    iget-object v9, v9, Lׅ/ns0;->А:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    if-eqz v9, :cond_4

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_4
    add-int/lit8 v8, v8, 0x1

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_5
    const/4 v8, -0x1

    .line 141
    :goto_5
    if-gez v8, :cond_6

    .line 142
    .line 143
    new-instance p1, Lׅ/r31;

    .line 144
    .line 145
    invoke-direct {p1, v0, p2}, Lׅ/r31;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v2, p1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    return-object v5

    .line 152
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_7
    :goto_6
    new-instance p1, Lׅ/r31;

    .line 156
    .line 157
    invoke-direct {p1, v0, p2}, Lׅ/r31;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    return-object v1
.end method

.method public final H(Lׅ/ns0;Lׅ/yr0;)I
    .locals 2

    .line 1
    invoke-virtual {p1, p2}, Lׅ/ns0;->y(Lׅ/yr0;)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_2

    .line 6
    .line 7
    and-int/lit8 v0, p2, 0x1

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/aa0;->В:Lׅ/x90;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x103

    .line 14
    .line 15
    invoke-virtual {v1, v0, p1}, Lׅ/x90;->B(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    and-int/lit8 v0, p2, 0x2

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    const/16 v0, 0x104

    .line 23
    .line 24
    invoke-virtual {v1, v0, p1}, Lׅ/x90;->B(ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    and-int/lit8 v0, p2, 0x4

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const/16 v0, 0x105

    .line 32
    .line 33
    invoke-virtual {v1, v0, p1}, Lׅ/x90;->B(ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return p2
.end method

.method public final K()V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 2
    .line 3
    if-eqz v0, :cond_7

    .line 4
    .line 5
    iget v1, v0, Lׅ/ns0;->P:I

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/aa0;->H:Lׅ/fd1;

    .line 8
    .line 9
    iput v1, v2, Lׅ/fd1;->В:I

    .line 10
    .line 11
    iget v1, v0, Lׅ/ns0;->р:I

    .line 12
    .line 13
    iput v1, v2, Lׅ/fd1;->B:I

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/ns0;->B()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, v2, Lׅ/fd1;->А:I

    .line 20
    .line 21
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 22
    .line 23
    iget v0, v0, Lׅ/ns0;->Н:I

    .line 24
    .line 25
    iput v0, v2, Lׅ/fd1;->A:I

    .line 26
    .line 27
    invoke-virtual {p0}, Lׅ/aa0;->X()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v1, p0, Lׅ/aa0;->p:Lׅ/pr0;

    .line 40
    .line 41
    if-ne v0, v1, :cond_0

    .line 42
    .line 43
    iget-object v0, p0, Lׅ/aa0;->х:Lׅ/ds0;

    .line 44
    .line 45
    invoke-static {v0}, Lׅ/pr0;->y(Lׅ/ds0;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, v2, Lׅ/fd1;->х:Ljava/lang/String;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 v0, 0x0

    .line 53
    iput-object v0, v2, Lׅ/fd1;->х:Ljava/lang/String;

    .line 54
    .line 55
    :goto_0
    iget-object v0, p0, Lׅ/aa0;->Н:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    iget-object v4, p0, Lׅ/aa0;->d:Lׅ/ft0;

    .line 68
    .line 69
    if-eqz v4, :cond_8

    .line 70
    .line 71
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 72
    .line 73
    iget-object v1, p0, Lׅ/aa0;->o:Lׅ/ns0;

    .line 74
    .line 75
    if-eqz v1, :cond_5

    .line 76
    .line 77
    if-eq v0, v1, :cond_4

    .line 78
    .line 79
    iget-object v1, p0, Lׅ/aa0;->C:Lׅ/ns0;

    .line 80
    .line 81
    if-ne v0, v1, :cond_1

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_1
    iget v0, v2, Lׅ/fd1;->А:I

    .line 85
    .line 86
    const/4 v1, 0x1

    .line 87
    if-ne v0, v1, :cond_2

    .line 88
    .line 89
    const/4 v0, 0x2

    .line 90
    const/4 v5, 0x2

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    const/4 v0, 0x0

    .line 93
    const/4 v5, 0x0

    .line 94
    :goto_1
    iget v6, v2, Lׅ/fd1;->B:I

    .line 95
    .line 96
    iget v7, v2, Lׅ/fd1;->В:I

    .line 97
    .line 98
    iget-object v8, v2, Lׅ/fd1;->х:Ljava/lang/String;

    .line 99
    .line 100
    iget-object v0, v4, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v0, Lׅ/ft0;

    .line 103
    .line 104
    if-eqz v0, :cond_8

    .line 105
    .line 106
    iget-object v1, v4, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v1, Lׅ/h00;

    .line 109
    .line 110
    if-eqz v1, :cond_3

    .line 111
    .line 112
    if-nez v5, :cond_3

    .line 113
    .line 114
    if-nez v6, :cond_3

    .line 115
    .line 116
    iput v7, v1, Lׅ/h00;->А:I

    .line 117
    .line 118
    invoke-virtual {v1}, Lׅ/h00;->В()Landroid/media/VolumeProvider;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-static {v0, v7}, Lׅ/l92;->В(Landroid/media/VolumeProvider;I)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_3
    new-instance v3, Lׅ/h00;

    .line 127
    .line 128
    invoke-direct/range {v3 .. v8}, Lׅ/h00;-><init>(Lׅ/ft0;IIILjava/lang/String;)V

    .line 129
    .line 130
    .line 131
    iput-object v3, v4, Lׅ/ft0;->X:Ljava/lang/Object;

    .line 132
    .line 133
    iget-object v0, v0, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Lׅ/zs0;

    .line 136
    .line 137
    iget-object v0, v0, Lׅ/zs0;->В:Landroid/media/session/MediaSession;

    .line 138
    .line 139
    invoke-virtual {v3}, Lׅ/h00;->В()Landroid/media/VolumeProvider;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setPlaybackToRemote(Landroid/media/VolumeProvider;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :cond_4
    :goto_2
    invoke-virtual {v4}, Lׅ/ft0;->K()V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 152
    .line 153
    const-string v1, "There is no default route.  The media router has not yet been fully initialized."

    .line 154
    .line 155
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw v0

    .line 159
    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    new-instance v0, Ljava/lang/ClassCastException;

    .line 167
    .line 168
    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    .line 169
    .line 170
    .line 171
    throw v0

    .line 172
    :cond_7
    iget-object v0, p0, Lׅ/aa0;->d:Lׅ/ft0;

    .line 173
    .line 174
    if-eqz v0, :cond_8

    .line 175
    .line 176
    invoke-virtual {v0}, Lׅ/ft0;->K()V

    .line 177
    .line 178
    .line 179
    :cond_8
    return-void
.end method

.method public final X()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/aa0;->р:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/aa0;->о:Lׅ/ss0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, v0, Lׅ/ss0;->В:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public final x()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ns0;->o:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 14
    .line 15
    iget-object v0, v0, Lׅ/ns0;->o:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Ljava/util/HashSet;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lׅ/ns0;

    .line 41
    .line 42
    iget-object v3, v3, Lׅ/ns0;->А:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    iget-object v2, p0, Lׅ/aa0;->B:Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_3

    .line 63
    .line 64
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    check-cast v4, Ljava/util/Map$Entry;

    .line 69
    .line 70
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v1, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_2

    .line 79
    .line 80
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    check-cast v4, Lׅ/ds0;

    .line 85
    .line 86
    const/4 v5, 0x0

    .line 87
    invoke-virtual {v4, v5}, Lׅ/ds0;->x(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4}, Lׅ/ds0;->A()V

    .line 91
    .line 92
    .line 93
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_5

    .line 106
    .line 107
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Lׅ/ns0;

    .line 112
    .line 113
    iget-object v3, v1, Lׅ/ns0;->А:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v3

    .line 119
    if-nez v3, :cond_4

    .line 120
    .line 121
    invoke-virtual {v1}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    iget-object v4, v1, Lׅ/ns0;->B:Ljava/lang/String;

    .line 126
    .line 127
    iget-object v5, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 128
    .line 129
    iget-object v5, v5, Lׅ/ns0;->B:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v3, v4, v5}, Lׅ/fs0;->А(Ljava/lang/String;Ljava/lang/String;)Lׅ/ds0;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    if-eqz v3, :cond_4

    .line 136
    .line 137
    invoke-virtual {v3}, Lׅ/ds0;->х()V

    .line 138
    .line 139
    .line 140
    iget-object v1, v1, Lׅ/ns0;->А:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_5
    :goto_3
    return-void
.end method

.method public final y(Lׅ/ns0;IZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/aa0;->y:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "AxMediaRouter"

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance p2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string p3, "Ignoring attempt to select removed route: "

    .line 14
    .line 15
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-boolean v0, p1, Lׅ/ns0;->X:Z

    .line 30
    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    new-instance p2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string p3, "Ignoring attempt to select disabled route: "

    .line 36
    .line 37
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 52
    .line 53
    if-ne v0, p1, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    const/4 v2, 0x0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    instance-of v3, v0, Lׅ/ks0;

    .line 60
    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    move-object v2, v0

    .line 64
    check-cast v2, Lׅ/ks0;

    .line 65
    .line 66
    :cond_3
    if-eqz v2, :cond_6

    .line 67
    .line 68
    iget-object v0, v2, Lׅ/ns0;->o:Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    const/4 v3, 0x1

    .line 79
    if-ne v0, v3, :cond_6

    .line 80
    .line 81
    iget-object v0, v2, Lׅ/ks0;->С:Lׅ/k9;

    .line 82
    .line 83
    iget-object v2, p1, Lׅ/ns0;->А:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v0, v2}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lׅ/bs0;

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    iget v0, v0, Lׅ/bs0;->B:I

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_4
    const/4 v0, 0x4

    .line 97
    :goto_0
    const/4 v2, 0x3

    .line 98
    if-eq v0, v2, :cond_5

    .line 99
    .line 100
    const/4 v2, 0x2

    .line 101
    if-ne v0, v2, :cond_6

    .line 102
    .line 103
    :cond_5
    :goto_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    const-string p3, "Ignoring attempt to select selected route: "

    .line 106
    .line 107
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 122
    .line 123
    const/16 v1, 0x1e

    .line 124
    .line 125
    if-lt v0, v1, :cond_7

    .line 126
    .line 127
    invoke-virtual {p1}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iget-object v1, p0, Lׅ/aa0;->p:Lׅ/pr0;

    .line 132
    .line 133
    if-ne v0, v1, :cond_7

    .line 134
    .line 135
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 136
    .line 137
    if-eq v0, p1, :cond_7

    .line 138
    .line 139
    iget-object p1, p1, Lׅ/ns0;->B:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v1, p1}, Lׅ/pr0;->K(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_7
    invoke-virtual {p0, p1, p2, p3}, Lׅ/aa0;->у(Lׅ/ns0;IZ)V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public final А()Lׅ/ns0;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/aa0;->y:Ljava/util/ArrayList;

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
    :cond_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lׅ/ns0;

    .line 17
    .line 18
    iget-object v4, p0, Lׅ/aa0;->o:Lׅ/ns0;

    .line 19
    .line 20
    if-eq v3, v4, :cond_0

    .line 21
    .line 22
    invoke-virtual {v3}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    iget-object v5, p0, Lׅ/aa0;->О:Lׅ/z41;

    .line 27
    .line 28
    if-ne v4, v5, :cond_0

    .line 29
    .line 30
    const-string v4, "android.media.intent.category.LIVE_AUDIO"

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Lׅ/ns0;->Н(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    const-string v4, "android.media.intent.category.LIVE_VIDEO"

    .line 39
    .line 40
    invoke-virtual {v3, v4}, Lׅ/ns0;->Н(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_0

    .line 45
    .line 46
    invoke-virtual {v3}, Lׅ/ns0;->Х()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    return-object v3

    .line 53
    :cond_1
    iget-object v0, p0, Lׅ/aa0;->o:Lׅ/ns0;

    .line 54
    .line 55
    return-object v0
.end method

.method public final В(Lׅ/fs0;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lׅ/aa0;->A(Lׅ/fs0;)Lׅ/ms0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lׅ/ms0;

    .line 8
    .line 9
    invoke-direct {v0, p1, p2}, Lׅ/ms0;-><init>(Lׅ/fs0;Z)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lׅ/aa0;->K:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, Lׅ/aa0;->В:Lׅ/x90;

    .line 18
    .line 19
    const/16 v1, 0x201

    .line 20
    .line 21
    invoke-virtual {p2, v1, v0}, Lׅ/x90;->B(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p1, Lׅ/fs0;->X:Lׅ/gs0;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p2}, Lׅ/aa0;->Н(Lׅ/ms0;Lׅ/gs0;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lׅ/os0;->B()V

    .line 30
    .line 31
    .line 32
    iget-object p2, p0, Lׅ/aa0;->Р:Lׅ/w90;

    .line 33
    .line 34
    iput-object p2, p1, Lׅ/fs0;->A:Lׅ/w90;

    .line 35
    .line 36
    iget-object p2, p0, Lׅ/aa0;->с:Lׅ/zr0;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lׅ/fs0;->X(Lׅ/zr0;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public final К()V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lׅ/fu;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, Lׅ/aa0;->O:Lׅ/ps0;

    .line 9
    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    iput-wide v3, v2, Lׅ/ps0;->А:J

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    iput-boolean v5, v2, Lׅ/ps0;->х:Z

    .line 16
    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v6

    .line 21
    iput-wide v6, v2, Lׅ/ps0;->A:J

    .line 22
    .line 23
    iget-object v6, v2, Lׅ/ps0;->В:Landroid/os/Handler;

    .line 24
    .line 25
    iget-object v2, v2, Lׅ/ps0;->B:Lׅ/u70;

    .line 26
    .line 27
    invoke-virtual {v6, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, v0, Lׅ/aa0;->x:Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    :goto_0
    add-int/lit8 v6, v6, -0x1

    .line 39
    .line 40
    iget-boolean v9, v0, Lׅ/aa0;->P:Z

    .line 41
    .line 42
    if-ltz v6, :cond_e

    .line 43
    .line 44
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    check-cast v10, Ljava/lang/ref/WeakReference;

    .line 49
    .line 50
    invoke-virtual {v10}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v10

    .line 54
    check-cast v10, Lׅ/os0;

    .line 55
    .line 56
    if-nez v10, :cond_1

    .line 57
    .line 58
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    :cond_0
    move-object/from16 v19, v1

    .line 62
    .line 63
    move-object/from16 v20, v2

    .line 64
    .line 65
    move-wide/from16 v17, v3

    .line 66
    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :cond_1
    iget-object v10, v10, Lׅ/os0;->B:Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v11

    .line 75
    add-int/2addr v7, v11

    .line 76
    const/4 v12, 0x0

    .line 77
    :goto_1
    if-ge v12, v11, :cond_0

    .line 78
    .line 79
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v13

    .line 83
    check-cast v13, Lׅ/js0;

    .line 84
    .line 85
    iget-object v14, v13, Lׅ/js0;->А:Lׅ/hs0;

    .line 86
    .line 87
    if-eqz v14, :cond_d

    .line 88
    .line 89
    invoke-virtual {v14}, Lׅ/hs0;->А()Ljava/util/ArrayList;

    .line 90
    .line 91
    .line 92
    move-result-object v14

    .line 93
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v15

    .line 97
    if-nez v15, :cond_5

    .line 98
    .line 99
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 100
    .line 101
    .line 102
    move-result v15

    .line 103
    const/16 v16, 0x0

    .line 104
    .line 105
    move-wide/from16 v17, v3

    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    :goto_2
    if-ge v3, v15, :cond_6

    .line 109
    .line 110
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    add-int/lit8 v3, v3, 0x1

    .line 115
    .line 116
    check-cast v4, Ljava/lang/String;

    .line 117
    .line 118
    if-eqz v4, :cond_4

    .line 119
    .line 120
    iget-object v5, v1, Lׅ/fu;->B:Ljava/util/ArrayList;

    .line 121
    .line 122
    if-nez v5, :cond_2

    .line 123
    .line 124
    new-instance v5, Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 127
    .line 128
    .line 129
    iput-object v5, v1, Lׅ/fu;->B:Ljava/util/ArrayList;

    .line 130
    .line 131
    :cond_2
    iget-object v5, v1, Lׅ/fu;->B:Ljava/util/ArrayList;

    .line 132
    .line 133
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-nez v5, :cond_3

    .line 138
    .line 139
    iget-object v5, v1, Lׅ/fu;->B:Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    :cond_3
    const/4 v5, 0x0

    .line 145
    goto :goto_2

    .line 146
    :cond_4
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 147
    .line 148
    const-string v2, "category must not be null"

    .line 149
    .line 150
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    throw v1

    .line 154
    :cond_5
    move-wide/from16 v17, v3

    .line 155
    .line 156
    :cond_6
    iget v3, v13, Lׅ/js0;->A:I

    .line 157
    .line 158
    const/4 v4, 0x1

    .line 159
    and-int/2addr v3, v4

    .line 160
    if-eqz v3, :cond_7

    .line 161
    .line 162
    const/4 v3, 0x1

    .line 163
    goto :goto_3

    .line 164
    :cond_7
    const/4 v3, 0x0

    .line 165
    :goto_3
    iget-wide v14, v13, Lׅ/js0;->х:J

    .line 166
    .line 167
    iget-object v5, v0, Lׅ/aa0;->O:Lׅ/ps0;

    .line 168
    .line 169
    if-nez v3, :cond_8

    .line 170
    .line 171
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    move-object/from16 v19, v1

    .line 175
    .line 176
    move-object/from16 v20, v2

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_8
    move-object/from16 v19, v1

    .line 180
    .line 181
    move-object/from16 v20, v2

    .line 182
    .line 183
    iget-wide v1, v5, Lׅ/ps0;->A:J

    .line 184
    .line 185
    sub-long v21, v1, v14

    .line 186
    .line 187
    const-wide/16 v23, 0x7530

    .line 188
    .line 189
    cmp-long v25, v21, v23

    .line 190
    .line 191
    if-ltz v25, :cond_9

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_9
    move-wide/from16 v21, v1

    .line 195
    .line 196
    iget-wide v1, v5, Lׅ/ps0;->А:J

    .line 197
    .line 198
    add-long v14, v14, v23

    .line 199
    .line 200
    sub-long v14, v14, v21

    .line 201
    .line 202
    invoke-static {v1, v2, v14, v15}, Ljava/lang/Math;->max(JJ)J

    .line 203
    .line 204
    .line 205
    move-result-wide v1

    .line 206
    iput-wide v1, v5, Lׅ/ps0;->А:J

    .line 207
    .line 208
    iput-boolean v4, v5, Lׅ/ps0;->х:Z

    .line 209
    .line 210
    :goto_4
    if-eqz v3, :cond_a

    .line 211
    .line 212
    const/4 v8, 0x1

    .line 213
    :cond_a
    iget v1, v13, Lׅ/js0;->A:I

    .line 214
    .line 215
    and-int/lit8 v2, v1, 0x4

    .line 216
    .line 217
    if-eqz v2, :cond_b

    .line 218
    .line 219
    if-nez v9, :cond_b

    .line 220
    .line 221
    const/4 v8, 0x1

    .line 222
    :cond_b
    and-int/lit8 v1, v1, 0x8

    .line 223
    .line 224
    if-eqz v1, :cond_c

    .line 225
    .line 226
    const/4 v8, 0x1

    .line 227
    :cond_c
    add-int/lit8 v12, v12, 0x1

    .line 228
    .line 229
    move-wide/from16 v3, v17

    .line 230
    .line 231
    move-object/from16 v1, v19

    .line 232
    .line 233
    move-object/from16 v2, v20

    .line 234
    .line 235
    const/4 v5, 0x0

    .line 236
    goto/16 :goto_1

    .line 237
    .line 238
    :cond_d
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 239
    .line 240
    const-string v2, "selector must not be null"

    .line 241
    .line 242
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw v1

    .line 246
    :goto_5
    move-wide/from16 v3, v17

    .line 247
    .line 248
    move-object/from16 v1, v19

    .line 249
    .line 250
    move-object/from16 v2, v20

    .line 251
    .line 252
    const/4 v5, 0x0

    .line 253
    goto/16 :goto_0

    .line 254
    .line 255
    :cond_e
    move-object/from16 v19, v1

    .line 256
    .line 257
    move-wide/from16 v17, v3

    .line 258
    .line 259
    iget-object v1, v0, Lׅ/aa0;->O:Lׅ/ps0;

    .line 260
    .line 261
    iget-boolean v2, v1, Lׅ/ps0;->х:Z

    .line 262
    .line 263
    if-eqz v2, :cond_f

    .line 264
    .line 265
    iget-wide v2, v1, Lׅ/ps0;->А:J

    .line 266
    .line 267
    cmp-long v4, v2, v17

    .line 268
    .line 269
    if-lez v4, :cond_f

    .line 270
    .line 271
    iget-object v4, v1, Lׅ/ps0;->В:Landroid/os/Handler;

    .line 272
    .line 273
    iget-object v5, v1, Lׅ/ps0;->B:Lׅ/u70;

    .line 274
    .line 275
    invoke-virtual {v4, v5, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 276
    .line 277
    .line 278
    :cond_f
    iget-boolean v1, v1, Lׅ/ps0;->х:Z

    .line 279
    .line 280
    iput v7, v0, Lׅ/aa0;->b:I

    .line 281
    .line 282
    if-eqz v8, :cond_10

    .line 283
    .line 284
    invoke-virtual/range {v19 .. v19}, Lׅ/fu;->A()Lׅ/hs0;

    .line 285
    .line 286
    .line 287
    move-result-object v2

    .line 288
    goto :goto_6

    .line 289
    :cond_10
    sget-object v2, Lׅ/hs0;->А:Lׅ/hs0;

    .line 290
    .line 291
    :goto_6
    invoke-virtual/range {v19 .. v19}, Lׅ/fu;->A()Lׅ/hs0;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    invoke-virtual {v0}, Lׅ/aa0;->X()Z

    .line 296
    .line 297
    .line 298
    move-result v4

    .line 299
    const/4 v5, 0x0

    .line 300
    if-nez v4, :cond_11

    .line 301
    .line 302
    goto :goto_8

    .line 303
    :cond_11
    iget-object v4, v0, Lׅ/aa0;->a:Lׅ/zr0;

    .line 304
    .line 305
    if-eqz v4, :cond_12

    .line 306
    .line 307
    invoke-virtual {v4}, Lׅ/zr0;->В()V

    .line 308
    .line 309
    .line 310
    iget-object v4, v4, Lׅ/zr0;->B:Lׅ/hs0;

    .line 311
    .line 312
    invoke-virtual {v4, v3}, Lׅ/hs0;->equals(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v4

    .line 316
    if-eqz v4, :cond_12

    .line 317
    .line 318
    iget-object v4, v0, Lׅ/aa0;->a:Lׅ/zr0;

    .line 319
    .line 320
    invoke-virtual {v4}, Lׅ/zr0;->B()Z

    .line 321
    .line 322
    .line 323
    move-result v4

    .line 324
    if-ne v4, v1, :cond_12

    .line 325
    .line 326
    goto :goto_8

    .line 327
    :cond_12
    invoke-virtual {v3}, Lׅ/hs0;->В()V

    .line 328
    .line 329
    .line 330
    iget-object v4, v3, Lׅ/hs0;->B:Ljava/util/List;

    .line 331
    .line 332
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 333
    .line 334
    .line 335
    move-result v4

    .line 336
    if-eqz v4, :cond_14

    .line 337
    .line 338
    if-nez v1, :cond_14

    .line 339
    .line 340
    iget-object v3, v0, Lׅ/aa0;->a:Lׅ/zr0;

    .line 341
    .line 342
    if-nez v3, :cond_13

    .line 343
    .line 344
    goto :goto_8

    .line 345
    :cond_13
    iput-object v5, v0, Lׅ/aa0;->a:Lׅ/zr0;

    .line 346
    .line 347
    goto :goto_7

    .line 348
    :cond_14
    new-instance v4, Lׅ/zr0;

    .line 349
    .line 350
    invoke-direct {v4, v3, v1}, Lׅ/zr0;-><init>(Lׅ/hs0;Z)V

    .line 351
    .line 352
    .line 353
    iput-object v4, v0, Lׅ/aa0;->a:Lׅ/zr0;

    .line 354
    .line 355
    :goto_7
    iget-object v3, v0, Lׅ/aa0;->p:Lׅ/pr0;

    .line 356
    .line 357
    iget-object v4, v0, Lׅ/aa0;->a:Lׅ/zr0;

    .line 358
    .line 359
    invoke-virtual {v3, v4}, Lׅ/fs0;->X(Lׅ/zr0;)V

    .line 360
    .line 361
    .line 362
    :goto_8
    iget-object v3, v0, Lׅ/aa0;->с:Lׅ/zr0;

    .line 363
    .line 364
    if-eqz v3, :cond_15

    .line 365
    .line 366
    invoke-virtual {v3}, Lׅ/zr0;->В()V

    .line 367
    .line 368
    .line 369
    iget-object v3, v3, Lׅ/zr0;->B:Lׅ/hs0;

    .line 370
    .line 371
    invoke-virtual {v3, v2}, Lׅ/hs0;->equals(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    if-eqz v3, :cond_15

    .line 376
    .line 377
    iget-object v3, v0, Lׅ/aa0;->с:Lׅ/zr0;

    .line 378
    .line 379
    invoke-virtual {v3}, Lׅ/zr0;->B()Z

    .line 380
    .line 381
    .line 382
    move-result v3

    .line 383
    if-ne v3, v1, :cond_15

    .line 384
    .line 385
    goto :goto_b

    .line 386
    :cond_15
    invoke-virtual {v2}, Lׅ/hs0;->В()V

    .line 387
    .line 388
    .line 389
    iget-object v3, v2, Lׅ/hs0;->B:Ljava/util/List;

    .line 390
    .line 391
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 392
    .line 393
    .line 394
    move-result v3

    .line 395
    if-eqz v3, :cond_17

    .line 396
    .line 397
    if-nez v1, :cond_17

    .line 398
    .line 399
    iget-object v2, v0, Lׅ/aa0;->с:Lׅ/zr0;

    .line 400
    .line 401
    if-nez v2, :cond_16

    .line 402
    .line 403
    goto :goto_b

    .line 404
    :cond_16
    iput-object v5, v0, Lׅ/aa0;->с:Lׅ/zr0;

    .line 405
    .line 406
    goto :goto_9

    .line 407
    :cond_17
    new-instance v3, Lׅ/zr0;

    .line 408
    .line 409
    invoke-direct {v3, v2, v1}, Lׅ/zr0;-><init>(Lׅ/hs0;Z)V

    .line 410
    .line 411
    .line 412
    iput-object v3, v0, Lׅ/aa0;->с:Lׅ/zr0;

    .line 413
    .line 414
    :goto_9
    if-eqz v8, :cond_18

    .line 415
    .line 416
    if-nez v1, :cond_18

    .line 417
    .line 418
    if-eqz v9, :cond_18

    .line 419
    .line 420
    const-string v1, "AxMediaRouter"

    .line 421
    .line 422
    const-string v2, "Forcing passive route discovery on a low-RAM device, system performance may be affected.  Please consider using CALLBACK_FLAG_REQUEST_DISCOVERY instead of CALLBACK_FLAG_FORCE_DISCOVERY."

    .line 423
    .line 424
    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 425
    .line 426
    .line 427
    :cond_18
    iget-object v1, v0, Lׅ/aa0;->K:Ljava/util/ArrayList;

    .line 428
    .line 429
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 430
    .line 431
    .line 432
    move-result v2

    .line 433
    const/4 v5, 0x0

    .line 434
    :goto_a
    if-ge v5, v2, :cond_1a

    .line 435
    .line 436
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v3

    .line 440
    add-int/lit8 v5, v5, 0x1

    .line 441
    .line 442
    check-cast v3, Lׅ/ms0;

    .line 443
    .line 444
    iget-object v3, v3, Lׅ/ms0;->В:Lׅ/fs0;

    .line 445
    .line 446
    iget-object v4, v0, Lׅ/aa0;->p:Lׅ/pr0;

    .line 447
    .line 448
    if-ne v3, v4, :cond_19

    .line 449
    .line 450
    goto :goto_a

    .line 451
    :cond_19
    iget-object v4, v0, Lׅ/aa0;->с:Lׅ/zr0;

    .line 452
    .line 453
    invoke-virtual {v3, v4}, Lׅ/fs0;->X(Lׅ/zr0;)V

    .line 454
    .line 455
    .line 456
    goto :goto_a

    .line 457
    :cond_1a
    :goto_b
    return-void
.end method

.method public final Н(Lׅ/ms0;Lׅ/gs0;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v1, Lׅ/ms0;->х:Lׅ/gs0;

    .line 8
    .line 9
    iget-object v4, v1, Lׅ/ms0;->B:Ljava/util/ArrayList;

    .line 10
    .line 11
    if-eq v3, v2, :cond_14

    .line 12
    .line 13
    iput-object v2, v1, Lׅ/ms0;->х:Lׅ/gs0;

    .line 14
    .line 15
    iget-object v3, v0, Lׅ/aa0;->y:Ljava/util/ArrayList;

    .line 16
    .line 17
    const-string v5, "AxMediaRouter"

    .line 18
    .line 19
    iget-object v6, v0, Lׅ/aa0;->В:Lׅ/x90;

    .line 20
    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    iget-object v9, v2, Lׅ/gs0;->B:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v10

    .line 29
    const/4 v11, 0x0

    .line 30
    :goto_0
    if-ge v11, v10, :cond_3

    .line 31
    .line 32
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v12

    .line 36
    check-cast v12, Lׅ/yr0;

    .line 37
    .line 38
    if-eqz v12, :cond_1

    .line 39
    .line 40
    invoke-virtual {v12}, Lׅ/yr0;->х()Z

    .line 41
    .line 42
    .line 43
    move-result v12

    .line 44
    if-nez v12, :cond_0

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    add-int/lit8 v11, v11, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    :goto_1
    iget-object v10, v0, Lׅ/aa0;->О:Lׅ/z41;

    .line 51
    .line 52
    iget-object v10, v10, Lׅ/fs0;->X:Lׅ/gs0;

    .line 53
    .line 54
    if-ne v2, v10, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/4 v12, 0x0

    .line 58
    const/16 v16, 0x1

    .line 59
    .line 60
    goto/16 :goto_c

    .line 61
    .line 62
    :cond_3
    :goto_2
    new-instance v2, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    new-instance v10, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    const/4 v11, 0x0

    .line 77
    const/4 v12, 0x0

    .line 78
    :goto_3
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v13

    .line 82
    if-eqz v13, :cond_d

    .line 83
    .line 84
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v13

    .line 88
    check-cast v13, Lׅ/yr0;

    .line 89
    .line 90
    if-eqz v13, :cond_4

    .line 91
    .line 92
    invoke-virtual {v13}, Lׅ/yr0;->х()Z

    .line 93
    .line 94
    .line 95
    move-result v15

    .line 96
    if-nez v15, :cond_5

    .line 97
    .line 98
    :cond_4
    move-object/from16 v17, v9

    .line 99
    .line 100
    move/from16 v18, v12

    .line 101
    .line 102
    const/4 v12, 0x0

    .line 103
    const/16 v16, 0x1

    .line 104
    .line 105
    goto/16 :goto_9

    .line 106
    .line 107
    :cond_5
    invoke-virtual {v13}, Lׅ/yr0;->A()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v15

    .line 111
    const/16 v16, 0x1

    .line 112
    .line 113
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    const/4 v14, 0x0

    .line 118
    :goto_4
    if-ge v14, v8, :cond_7

    .line 119
    .line 120
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v17

    .line 124
    move-object/from16 v7, v17

    .line 125
    .line 126
    check-cast v7, Lׅ/ns0;

    .line 127
    .line 128
    iget-object v7, v7, Lׅ/ns0;->B:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    if-eqz v7, :cond_6

    .line 135
    .line 136
    goto :goto_5

    .line 137
    :cond_6
    add-int/lit8 v14, v14, 0x1

    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_7
    const/4 v14, -0x1

    .line 141
    :goto_5
    if-gez v14, :cond_9

    .line 142
    .line 143
    invoke-virtual {v0, v1, v15}, Lׅ/aa0;->B(Lׅ/ms0;Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    new-instance v8, Lׅ/ns0;

    .line 148
    .line 149
    iget-object v14, v13, Lׅ/yr0;->В:Landroid/os/Bundle;

    .line 150
    .line 151
    move-object/from16 v17, v9

    .line 152
    .line 153
    const-string v9, "isSystemRoute"

    .line 154
    .line 155
    move/from16 v18, v12

    .line 156
    .line 157
    const/4 v12, 0x0

    .line 158
    invoke-virtual {v14, v9, v12}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 159
    .line 160
    .line 161
    move-result v9

    .line 162
    invoke-direct {v8, v1, v15, v7, v9}, Lׅ/ns0;-><init>(Lׅ/ms0;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 163
    .line 164
    .line 165
    add-int/lit8 v7, v11, 0x1

    .line 166
    .line 167
    invoke-virtual {v4, v11, v8}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    invoke-virtual {v13}, Lׅ/yr0;->А()Ljava/util/ArrayList;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    if-nez v9, :cond_8

    .line 182
    .line 183
    new-instance v9, Lׅ/r31;

    .line 184
    .line 185
    invoke-direct {v9, v8, v13}, Lׅ/r31;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    goto :goto_6

    .line 192
    :cond_8
    invoke-virtual {v8, v13}, Lׅ/ns0;->y(Lׅ/yr0;)I

    .line 193
    .line 194
    .line 195
    const/16 v9, 0x101

    .line 196
    .line 197
    invoke-virtual {v6, v9, v8}, Lׅ/x90;->B(ILjava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    :goto_6
    move v11, v7

    .line 201
    goto :goto_8

    .line 202
    :cond_9
    move-object/from16 v17, v9

    .line 203
    .line 204
    move/from16 v18, v12

    .line 205
    .line 206
    const/4 v12, 0x0

    .line 207
    if-ge v14, v11, :cond_a

    .line 208
    .line 209
    new-instance v7, Ljava/lang/StringBuilder;

    .line 210
    .line 211
    const-string v8, "Ignoring route descriptor with duplicate id: "

    .line 212
    .line 213
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    invoke-static {v5, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 224
    .line 225
    .line 226
    goto :goto_8

    .line 227
    :cond_a
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    check-cast v7, Lׅ/ns0;

    .line 232
    .line 233
    add-int/lit8 v8, v11, 0x1

    .line 234
    .line 235
    invoke-static {v4, v14, v11}, Ljava/util/Collections;->swap(Ljava/util/List;II)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v13}, Lׅ/yr0;->А()Ljava/util/ArrayList;

    .line 239
    .line 240
    .line 241
    move-result-object v9

    .line 242
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 243
    .line 244
    .line 245
    move-result v9

    .line 246
    if-nez v9, :cond_b

    .line 247
    .line 248
    new-instance v9, Lׅ/r31;

    .line 249
    .line 250
    invoke-direct {v9, v7, v13}, Lׅ/r31;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    goto :goto_7

    .line 257
    :cond_b
    invoke-virtual {v0, v7, v13}, Lׅ/aa0;->H(Lׅ/ns0;Lׅ/yr0;)I

    .line 258
    .line 259
    .line 260
    move-result v9

    .line 261
    if-eqz v9, :cond_c

    .line 262
    .line 263
    iget-object v9, v0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 264
    .line 265
    if-ne v7, v9, :cond_c

    .line 266
    .line 267
    move v11, v8

    .line 268
    const/16 v18, 0x1

    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_c
    :goto_7
    move v11, v8

    .line 272
    :goto_8
    move-object/from16 v9, v17

    .line 273
    .line 274
    move/from16 v12, v18

    .line 275
    .line 276
    goto/16 :goto_3

    .line 277
    .line 278
    :goto_9
    new-instance v7, Ljava/lang/StringBuilder;

    .line 279
    .line 280
    const-string v8, "Ignoring invalid route descriptor: "

    .line 281
    .line 282
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v7

    .line 292
    invoke-static {v5, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 293
    .line 294
    .line 295
    goto :goto_8

    .line 296
    :cond_d
    move/from16 v18, v12

    .line 297
    .line 298
    const/4 v12, 0x0

    .line 299
    const/16 v16, 0x1

    .line 300
    .line 301
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    const/4 v7, 0x0

    .line 306
    :goto_a
    if-ge v7, v5, :cond_e

    .line 307
    .line 308
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v8

    .line 312
    add-int/lit8 v7, v7, 0x1

    .line 313
    .line 314
    check-cast v8, Lׅ/r31;

    .line 315
    .line 316
    iget-object v9, v8, Lׅ/r31;->В:Ljava/lang/Object;

    .line 317
    .line 318
    check-cast v9, Lׅ/ns0;

    .line 319
    .line 320
    iget-object v8, v8, Lׅ/r31;->B:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v8, Lׅ/yr0;

    .line 323
    .line 324
    invoke-virtual {v9, v8}, Lׅ/ns0;->y(Lׅ/yr0;)I

    .line 325
    .line 326
    .line 327
    const/16 v8, 0x101

    .line 328
    .line 329
    invoke-virtual {v6, v8, v9}, Lׅ/x90;->B(ILjava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    goto :goto_a

    .line 333
    :cond_e
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    move/from16 v7, v18

    .line 338
    .line 339
    :cond_f
    :goto_b
    if-ge v12, v2, :cond_10

    .line 340
    .line 341
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v5

    .line 345
    add-int/lit8 v12, v12, 0x1

    .line 346
    .line 347
    check-cast v5, Lׅ/r31;

    .line 348
    .line 349
    iget-object v8, v5, Lׅ/r31;->В:Ljava/lang/Object;

    .line 350
    .line 351
    check-cast v8, Lׅ/ns0;

    .line 352
    .line 353
    iget-object v5, v5, Lׅ/r31;->B:Ljava/lang/Object;

    .line 354
    .line 355
    check-cast v5, Lׅ/yr0;

    .line 356
    .line 357
    invoke-virtual {v0, v8, v5}, Lׅ/aa0;->H(Lׅ/ns0;Lׅ/yr0;)I

    .line 358
    .line 359
    .line 360
    move-result v5

    .line 361
    if-eqz v5, :cond_f

    .line 362
    .line 363
    iget-object v5, v0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 364
    .line 365
    if-ne v8, v5, :cond_f

    .line 366
    .line 367
    const/4 v7, 0x1

    .line 368
    goto :goto_b

    .line 369
    :cond_10
    move v12, v7

    .line 370
    move v7, v11

    .line 371
    goto :goto_e

    .line 372
    :goto_c
    if-eqz v2, :cond_11

    .line 373
    .line 374
    new-instance v7, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    const-string v8, "Ignoring invalid provider descriptor: "

    .line 377
    .line 378
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    goto :goto_d

    .line 389
    :cond_11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 390
    .line 391
    const-string v7, "Ignoring null provider descriptor from "

    .line 392
    .line 393
    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    iget-object v7, v1, Lׅ/ms0;->A:Lׅ/yf0;

    .line 397
    .line 398
    iget-object v7, v7, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 399
    .line 400
    check-cast v7, Landroid/content/ComponentName;

    .line 401
    .line 402
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    :goto_d
    invoke-static {v5, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 410
    .line 411
    .line 412
    const/4 v7, 0x0

    .line 413
    :goto_e
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 414
    .line 415
    .line 416
    move-result v2

    .line 417
    add-int/lit8 v2, v2, -0x1

    .line 418
    .line 419
    :goto_f
    if-lt v2, v7, :cond_12

    .line 420
    .line 421
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v5

    .line 425
    check-cast v5, Lׅ/ns0;

    .line 426
    .line 427
    const/4 v8, 0x0

    .line 428
    invoke-virtual {v5, v8}, Lׅ/ns0;->y(Lׅ/yr0;)I

    .line 429
    .line 430
    .line 431
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    add-int/lit8 v2, v2, -0x1

    .line 435
    .line 436
    goto :goto_f

    .line 437
    :cond_12
    invoke-virtual {v0, v12}, Lׅ/aa0;->Р(Z)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 441
    .line 442
    .line 443
    move-result v2

    .line 444
    add-int/lit8 v2, v2, -0x1

    .line 445
    .line 446
    :goto_10
    if-lt v2, v7, :cond_13

    .line 447
    .line 448
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object v3

    .line 452
    check-cast v3, Lׅ/ns0;

    .line 453
    .line 454
    const/16 v5, 0x102

    .line 455
    .line 456
    invoke-virtual {v6, v5, v3}, Lׅ/x90;->B(ILjava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    add-int/lit8 v2, v2, -0x1

    .line 460
    .line 461
    goto :goto_10

    .line 462
    :cond_13
    const/16 v2, 0x203

    .line 463
    .line 464
    invoke-virtual {v6, v2, v1}, Lׅ/x90;->B(ILjava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    :cond_14
    return-void
.end method

.method public final Р(Z)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/aa0;->o:Lׅ/ns0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "AxMediaRouter"

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/ns0;->Х()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v3, "Clearing the default route because it is no longer selectable: "

    .line 17
    .line 18
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v3, p0, Lׅ/aa0;->o:Lׅ/ns0;

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lׅ/aa0;->o:Lׅ/ns0;

    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lׅ/aa0;->o:Lׅ/ns0;

    .line 36
    .line 37
    iget-object v3, p0, Lׅ/aa0;->О:Lׅ/z41;

    .line 38
    .line 39
    iget-object v4, p0, Lׅ/aa0;->y:Ljava/util/ArrayList;

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v6, 0x0

    .line 49
    :cond_1
    if-ge v6, v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    add-int/lit8 v6, v6, 0x1

    .line 56
    .line 57
    check-cast v7, Lׅ/ns0;

    .line 58
    .line 59
    invoke-virtual {v7}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    if-ne v8, v3, :cond_1

    .line 64
    .line 65
    iget-object v8, v7, Lׅ/ns0;->B:Ljava/lang/String;

    .line 66
    .line 67
    const-string v9, "DEFAULT_ROUTE"

    .line 68
    .line 69
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_1

    .line 74
    .line 75
    invoke-virtual {v7}, Lׅ/ns0;->Х()Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_1

    .line 80
    .line 81
    iput-object v7, p0, Lׅ/aa0;->o:Lׅ/ns0;

    .line 82
    .line 83
    new-instance v0, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    const-string v6, "Found default route: "

    .line 86
    .line 87
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object v6, p0, Lׅ/aa0;->o:Lׅ/ns0;

    .line 91
    .line 92
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    :cond_2
    iget-object v0, p0, Lׅ/aa0;->C:Lׅ/ns0;

    .line 103
    .line 104
    if-eqz v0, :cond_3

    .line 105
    .line 106
    invoke-virtual {v0}, Lׅ/ns0;->Х()Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_3

    .line 111
    .line 112
    new-instance v0, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    const-string v6, "Clearing the bluetooth route because it is no longer selectable: "

    .line 115
    .line 116
    invoke-direct {v0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    iget-object v6, p0, Lׅ/aa0;->C:Lׅ/ns0;

    .line 120
    .line 121
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    iput-object v1, p0, Lׅ/aa0;->C:Lׅ/ns0;

    .line 132
    .line 133
    :cond_3
    iget-object v0, p0, Lׅ/aa0;->C:Lׅ/ns0;

    .line 134
    .line 135
    if-nez v0, :cond_5

    .line 136
    .line 137
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    const/4 v1, 0x0

    .line 142
    :cond_4
    if-ge v1, v0, :cond_5

    .line 143
    .line 144
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    add-int/lit8 v1, v1, 0x1

    .line 149
    .line 150
    check-cast v6, Lׅ/ns0;

    .line 151
    .line 152
    invoke-virtual {v6}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    if-ne v7, v3, :cond_4

    .line 157
    .line 158
    const-string v7, "android.media.intent.category.LIVE_AUDIO"

    .line 159
    .line 160
    invoke-virtual {v6, v7}, Lׅ/ns0;->Н(Ljava/lang/String;)Z

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    if-eqz v7, :cond_4

    .line 165
    .line 166
    const-string v7, "android.media.intent.category.LIVE_VIDEO"

    .line 167
    .line 168
    invoke-virtual {v6, v7}, Lׅ/ns0;->Н(Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    if-nez v7, :cond_4

    .line 173
    .line 174
    invoke-virtual {v6}, Lׅ/ns0;->Х()Z

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    if-eqz v7, :cond_4

    .line 179
    .line 180
    iput-object v6, p0, Lׅ/aa0;->C:Lׅ/ns0;

    .line 181
    .line 182
    new-instance v0, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    const-string v1, "Found bluetooth route: "

    .line 185
    .line 186
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    iget-object v1, p0, Lׅ/aa0;->C:Lׅ/ns0;

    .line 190
    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    :cond_5
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 202
    .line 203
    if-eqz v0, :cond_8

    .line 204
    .line 205
    iget-boolean v0, v0, Lׅ/ns0;->X:Z

    .line 206
    .line 207
    if-nez v0, :cond_6

    .line 208
    .line 209
    goto :goto_0

    .line 210
    :cond_6
    if-eqz p1, :cond_7

    .line 211
    .line 212
    invoke-virtual {p0}, Lׅ/aa0;->x()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0}, Lׅ/aa0;->K()V

    .line 216
    .line 217
    .line 218
    :cond_7
    return-void

    .line 219
    :cond_8
    :goto_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    const-string v0, "Unselecting the current route because it is no longer selectable: "

    .line 222
    .line 223
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 227
    .line 228
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-static {v2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0}, Lׅ/aa0;->А()Lׅ/ns0;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    const/4 v0, 0x1

    .line 243
    invoke-virtual {p0, p1, v5, v0}, Lׅ/aa0;->у(Lׅ/ns0;IZ)V

    .line 244
    .line 245
    .line 246
    return-void
.end method

.method public final Х()Lׅ/ns0;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "There is no currently selected route.  The media router has not yet been fully initialized."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final у(Lׅ/ns0;IZ)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v5, p3

    .line 6
    .line 7
    iget-object v0, v1, Lׅ/aa0;->A:Lׅ/ns0;

    .line 8
    .line 9
    if-ne v0, v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, v1, Lׅ/aa0;->o:Lׅ/ns0;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    if-ne v2, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    :goto_0
    iget-object v6, v1, Lׅ/aa0;->C:Lׅ/ns0;

    .line 22
    .line 23
    const/4 v7, 0x3

    .line 24
    const/4 v8, 0x0

    .line 25
    if-eqz v6, :cond_6

    .line 26
    .line 27
    if-eqz v0, :cond_6

    .line 28
    .line 29
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v6, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v9, "- Stacktrace: ["

    .line 40
    .line 41
    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/4 v9, 0x3

    .line 45
    :cond_2
    :goto_1
    array-length v10, v0

    .line 46
    if-ge v9, v10, :cond_3

    .line 47
    .line 48
    aget-object v10, v0, v9

    .line 49
    .line 50
    invoke-virtual {v10}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v11

    .line 54
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v11, "."

    .line 58
    .line 59
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v10}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v11

    .line 66
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v11, ":"

    .line 70
    .line 71
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v10}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    add-int/lit8 v9, v9, 0x1

    .line 82
    .line 83
    array-length v10, v0

    .line 84
    if-ge v9, v10, :cond_2

    .line 85
    .line 86
    const-string v10, ", "

    .line 87
    .line 88
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    const-string v0, "]"

    .line 93
    .line 94
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    iget-object v0, v1, Lׅ/aa0;->A:Lׅ/ns0;

    .line 98
    .line 99
    if-eqz v0, :cond_5

    .line 100
    .line 101
    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 102
    .line 103
    iget-object v9, v0, Lׅ/ns0;->A:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {}, Lׅ/os0;->B()V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lׅ/os0;->А()Lׅ/aa0;

    .line 109
    .line 110
    .line 111
    move-result-object v10

    .line 112
    iget-object v10, v10, Lׅ/aa0;->C:Lׅ/ns0;

    .line 113
    .line 114
    if-ne v10, v0, :cond_4

    .line 115
    .line 116
    const/4 v0, 0x1

    .line 117
    goto :goto_2

    .line 118
    :cond_4
    const/4 v0, 0x0

    .line 119
    :goto_2
    new-instance v10, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v9, "(BT="

    .line 128
    .line 129
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v0, ", syncMediaRoute1Provider="

    .line 136
    .line 137
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v0, ")"

    .line 144
    .line 145
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    goto :goto_3

    .line 153
    :cond_5
    move-object v0, v8

    .line 154
    :goto_3
    const-string v9, "AxMediaRouter"

    .line 155
    .line 156
    const-string v10, "Changing selection("

    .line 157
    .line 158
    const-string v11, ") to default while BT is available: pkgName="

    .line 159
    .line 160
    invoke-static {v10, v0, v11}, Lׅ/fw1;->O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    iget-object v10, v1, Lׅ/aa0;->X:Landroid/content/Context;

    .line 165
    .line 166
    invoke-virtual {v10}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v9, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 181
    .line 182
    .line 183
    :cond_6
    iget-object v0, v1, Lׅ/aa0;->С:Lׅ/ns0;

    .line 184
    .line 185
    if-eqz v0, :cond_7

    .line 186
    .line 187
    iput-object v8, v1, Lׅ/aa0;->С:Lׅ/ns0;

    .line 188
    .line 189
    iget-object v0, v1, Lׅ/aa0;->c:Lׅ/cs0;

    .line 190
    .line 191
    if-eqz v0, :cond_7

    .line 192
    .line 193
    invoke-virtual {v0, v7}, Lׅ/ds0;->x(I)V

    .line 194
    .line 195
    .line 196
    iget-object v0, v1, Lׅ/aa0;->c:Lׅ/cs0;

    .line 197
    .line 198
    invoke-virtual {v0}, Lׅ/ds0;->A()V

    .line 199
    .line 200
    .line 201
    iput-object v8, v1, Lׅ/aa0;->c:Lׅ/cs0;

    .line 202
    .line 203
    :cond_7
    invoke-virtual {v1}, Lׅ/aa0;->X()Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-eqz v0, :cond_d

    .line 208
    .line 209
    iget-object v0, v2, Lׅ/ns0;->В:Lׅ/ms0;

    .line 210
    .line 211
    iget-object v0, v0, Lׅ/ms0;->х:Lׅ/gs0;

    .line 212
    .line 213
    if-eqz v0, :cond_d

    .line 214
    .line 215
    iget-boolean v0, v0, Lׅ/gs0;->А:Z

    .line 216
    .line 217
    if-eqz v0, :cond_d

    .line 218
    .line 219
    invoke-virtual {v2}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    iget-object v6, v2, Lׅ/ns0;->B:Ljava/lang/String;

    .line 224
    .line 225
    new-instance v7, Landroid/os/Bundle;

    .line 226
    .line 227
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 228
    .line 229
    .line 230
    iget-object v9, v1, Lׅ/aa0;->X:Landroid/content/Context;

    .line 231
    .line 232
    invoke-virtual {v9}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v9

    .line 236
    const-string v10, "clientPackageName"

    .line 237
    .line 238
    invoke-virtual {v7, v10, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    new-instance v9, Lׅ/es0;

    .line 242
    .line 243
    invoke-direct {v9, v7}, Lׅ/es0;-><init>(Landroid/os/Bundle;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0, v6, v9}, Lׅ/fs0;->В(Ljava/lang/String;Lׅ/es0;)Lׅ/cs0;

    .line 247
    .line 248
    .line 249
    move-result-object v11

    .line 250
    if-eqz v11, :cond_c

    .line 251
    .line 252
    iget-object v0, v1, Lׅ/aa0;->X:Landroid/content/Context;

    .line 253
    .line 254
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 255
    .line 256
    const/16 v4, 0x1c

    .line 257
    .line 258
    if-lt v3, v4, :cond_8

    .line 259
    .line 260
    invoke-static {v0}, Lׅ/fo;->х(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    goto :goto_4

    .line 265
    :cond_8
    new-instance v3, Landroid/os/Handler;

    .line 266
    .line 267
    invoke-virtual {v0}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-direct {v3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 272
    .line 273
    .line 274
    new-instance v0, Lׅ/q9;

    .line 275
    .line 276
    const/4 v4, 0x1

    .line 277
    invoke-direct {v0, v3, v4}, Lׅ/q9;-><init>(Landroid/os/Handler;I)V

    .line 278
    .line 279
    .line 280
    :goto_4
    iget-object v12, v1, Lׅ/aa0;->f:Lׅ/w90;

    .line 281
    .line 282
    iget-object v6, v11, Lׅ/cs0;->В:Ljava/lang/Object;

    .line 283
    .line 284
    monitor-enter v6

    .line 285
    if-eqz v0, :cond_b

    .line 286
    .line 287
    if-eqz v12, :cond_a

    .line 288
    .line 289
    :try_start_0
    iput-object v0, v11, Lׅ/cs0;->B:Ljava/util/concurrent/Executor;

    .line 290
    .line 291
    iput-object v12, v11, Lׅ/cs0;->А:Lׅ/w90;

    .line 292
    .line 293
    iget-object v0, v11, Lׅ/cs0;->х:Ljava/util/ArrayList;

    .line 294
    .line 295
    if-eqz v0, :cond_9

    .line 296
    .line 297
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    if-nez v0, :cond_9

    .line 302
    .line 303
    iget-object v13, v11, Lׅ/cs0;->A:Lׅ/yr0;

    .line 304
    .line 305
    iget-object v14, v11, Lׅ/cs0;->х:Ljava/util/ArrayList;

    .line 306
    .line 307
    iput-object v8, v11, Lׅ/cs0;->A:Lׅ/yr0;

    .line 308
    .line 309
    iput-object v8, v11, Lׅ/cs0;->х:Ljava/util/ArrayList;

    .line 310
    .line 311
    iget-object v0, v11, Lׅ/cs0;->B:Ljava/util/concurrent/Executor;

    .line 312
    .line 313
    new-instance v10, Lׅ/as0;

    .line 314
    .line 315
    const/4 v15, 0x1

    .line 316
    invoke-direct/range {v10 .. v15}, Lׅ/as0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 317
    .line 318
    .line 319
    invoke-interface {v0, v10}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 320
    .line 321
    .line 322
    goto :goto_5

    .line 323
    :catchall_0
    move-exception v0

    .line 324
    goto :goto_6

    .line 325
    :cond_9
    :goto_5
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 326
    iput-object v2, v1, Lׅ/aa0;->С:Lׅ/ns0;

    .line 327
    .line 328
    iput-object v11, v1, Lׅ/aa0;->c:Lׅ/cs0;

    .line 329
    .line 330
    invoke-virtual {v11}, Lׅ/ds0;->х()V

    .line 331
    .line 332
    .line 333
    return-void

    .line 334
    :cond_a
    :try_start_1
    new-instance v0, Ljava/lang/NullPointerException;

    .line 335
    .line 336
    const-string v2, "Listener shouldn\'t be null"

    .line 337
    .line 338
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    throw v0

    .line 342
    :cond_b
    new-instance v0, Ljava/lang/NullPointerException;

    .line 343
    .line 344
    const-string v2, "Executor shouldn\'t be null"

    .line 345
    .line 346
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw v0

    .line 350
    :goto_6
    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 351
    throw v0

    .line 352
    :cond_c
    const-string v0, "AxMediaRouter"

    .line 353
    .line 354
    new-instance v6, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    const-string v7, "setSelectedRouteInternal: Failed to create dynamic group route controller. route="

    .line 357
    .line 358
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    invoke-static {v0, v6}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 369
    .line 370
    .line 371
    :cond_d
    invoke-virtual {v2}, Lׅ/ns0;->В()Lׅ/fs0;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    iget-object v6, v2, Lׅ/ns0;->B:Ljava/lang/String;

    .line 376
    .line 377
    new-instance v7, Landroid/os/Bundle;

    .line 378
    .line 379
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 380
    .line 381
    .line 382
    iget-object v9, v1, Lׅ/aa0;->X:Landroid/content/Context;

    .line 383
    .line 384
    invoke-virtual {v9}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v9

    .line 388
    const-string v10, "clientPackageName"

    .line 389
    .line 390
    invoke-virtual {v7, v10, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    new-instance v9, Lׅ/es0;

    .line 394
    .line 395
    invoke-direct {v9, v7}, Lׅ/es0;-><init>(Landroid/os/Bundle;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v0, v6, v9}, Lׅ/fs0;->A(Ljava/lang/String;Lׅ/es0;)Lׅ/ds0;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    if-eqz v0, :cond_e

    .line 403
    .line 404
    invoke-virtual {v0}, Lׅ/ds0;->х()V

    .line 405
    .line 406
    .line 407
    :cond_e
    iget-object v6, v1, Lׅ/aa0;->A:Lׅ/ns0;

    .line 408
    .line 409
    if-nez v6, :cond_f

    .line 410
    .line 411
    iput-object v2, v1, Lׅ/aa0;->A:Lׅ/ns0;

    .line 412
    .line 413
    iput-object v0, v1, Lׅ/aa0;->х:Lׅ/ds0;

    .line 414
    .line 415
    iget-object v0, v1, Lׅ/aa0;->В:Lׅ/x90;

    .line 416
    .line 417
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 418
    .line 419
    .line 420
    new-instance v3, Lׅ/z90;

    .line 421
    .line 422
    invoke-direct {v3, v8, v2, v5}, Lׅ/z90;-><init>(Lׅ/ns0;Lׅ/ns0;Z)V

    .line 423
    .line 424
    .line 425
    const/16 v2, 0x106

    .line 426
    .line 427
    invoke-virtual {v0, v2, v3}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    move/from16 v6, p2

    .line 432
    .line 433
    iput v6, v0, Landroid/os/Message;->arg1:I

    .line 434
    .line 435
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 436
    .line 437
    .line 438
    return-void

    .line 439
    :cond_f
    move/from16 v6, p2

    .line 440
    .line 441
    iget-object v7, v1, Lׅ/aa0;->Х:Lׅ/ls0;

    .line 442
    .line 443
    if-eqz v7, :cond_12

    .line 444
    .line 445
    iget-object v9, v7, Lׅ/ls0;->В:Lׅ/ds0;

    .line 446
    .line 447
    iget-boolean v10, v7, Lׅ/ls0;->y:Z

    .line 448
    .line 449
    if-nez v10, :cond_11

    .line 450
    .line 451
    iget-boolean v10, v7, Lׅ/ls0;->у:Z

    .line 452
    .line 453
    if-eqz v10, :cond_10

    .line 454
    .line 455
    goto :goto_7

    .line 456
    :cond_10
    iput-boolean v4, v7, Lׅ/ls0;->у:Z

    .line 457
    .line 458
    if-eqz v9, :cond_11

    .line 459
    .line 460
    invoke-virtual {v9, v3}, Lׅ/ds0;->x(I)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v9}, Lׅ/ds0;->A()V

    .line 464
    .line 465
    .line 466
    :cond_11
    :goto_7
    iput-object v8, v1, Lׅ/aa0;->Х:Lׅ/ls0;

    .line 467
    .line 468
    :cond_12
    move-object v3, v0

    .line 469
    new-instance v0, Lׅ/ls0;

    .line 470
    .line 471
    const/4 v6, 0x0

    .line 472
    const/4 v7, 0x0

    .line 473
    move/from16 v4, p2

    .line 474
    .line 475
    invoke-direct/range {v0 .. v7}, Lׅ/ls0;-><init>(Lׅ/aa0;Lׅ/ns0;Lׅ/ds0;IZLׅ/ns0;Ljava/util/Collection;)V

    .line 476
    .line 477
    .line 478
    iput-object v0, v1, Lׅ/aa0;->Х:Lׅ/ls0;

    .line 479
    .line 480
    invoke-virtual {v0}, Lׅ/ls0;->В()V

    .line 481
    .line 482
    .line 483
    return-void
.end method

.method public final х(Lׅ/ns0;)Lׅ/ds0;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/aa0;->A:Lׅ/ns0;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/aa0;->х:Lׅ/ds0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    instance-of v0, p1, Lׅ/ks0;

    .line 11
    .line 12
    iget-object v1, p0, Lׅ/aa0;->у:Ljava/util/HashMap;

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    move-object v0, p1

    .line 17
    check-cast v0, Lׅ/ks0;

    .line 18
    .line 19
    invoke-static {}, Lׅ/os0;->B()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lׅ/os0;->А()Lׅ/aa0;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    new-instance v3, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iget-object v2, v2, Lׅ/aa0;->у:Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-nez v4, :cond_2

    .line 49
    .line 50
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_1

    .line 69
    .line 70
    const/4 p1, 0x0

    .line 71
    return-object p1

    .line 72
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    new-instance p1, Ljava/lang/ClassCastException;

    .line 80
    .line 81
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    new-instance p1, Ljava/lang/ClassCastException;

    .line 93
    .line 94
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :cond_3
    iget-object v0, p0, Lׅ/aa0;->B:Ljava/util/HashMap;

    .line 99
    .line 100
    iget-object p1, p1, Lׅ/ns0;->А:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, Lׅ/ds0;

    .line 107
    .line 108
    if-eqz p1, :cond_4

    .line 109
    .line 110
    return-object p1

    .line 111
    :cond_4
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-nez v1, :cond_5

    .line 124
    .line 125
    return-object p1

    .line 126
    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    new-instance p1, Ljava/lang/ClassCastException;

    .line 134
    .line 135
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 136
    .line 137
    .line 138
    throw p1
.end method

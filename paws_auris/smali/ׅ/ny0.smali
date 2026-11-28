.class public final Lׅ/ny0;
.super Lׅ/my0;
.source "_"


# static fields
.field public static k:I = -0x1


# instance fields
.field public final j:Landroid/app/Notification;


# direct methods
.method public constructor <init>(Landroid/os/Looper;Lcom/auris/audioplayer/player/PlayerServiceCore;Lׅ/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lׅ/my0;-><init>(Landroid/os/Looper;Lcom/auris/audioplayer/player/PlayerServiceCore;Lׅ/i;)V

    .line 2
    .line 3
    .line 4
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 p3, 0x1a

    .line 7
    .line 8
    if-lt p1, p3, :cond_0

    .line 9
    .line 10
    new-instance p1, Landroid/app/Notification$Builder;

    .line 11
    .line 12
    iget-object p1, p2, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 13
    .line 14
    invoke-static {p1}, Lׅ/ly0;->B(Lcom/auris/audioplayer/player/PlayerService;)Landroid/app/Notification$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Landroid/app/Notification;

    .line 24
    .line 25
    invoke-direct {p1}, Landroid/app/Notification;-><init>()V

    .line 26
    .line 27
    .line 28
    :goto_0
    iput-object p1, p0, Lׅ/ny0;->j:Landroid/app/Notification;

    .line 29
    .line 30
    iget p2, p1, Landroid/app/Notification;->flags:I

    .line 31
    .line 32
    or-int/lit8 p2, p2, 0x2

    .line 33
    .line 34
    iput p2, p1, Landroid/app/Notification;->flags:I

    .line 35
    .line 36
    const-string p2, "transport"

    .line 37
    .line 38
    iput-object p2, p1, Landroid/app/Notification;->category:Ljava/lang/String;

    .line 39
    .line 40
    const/4 p2, 0x1

    .line 41
    iput p2, p1, Landroid/app/Notification;->visibility:I

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final A()Landroid/app/Notification;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ny0;->j:Landroid/app/Notification;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final H(Lׅ/z22;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lׅ/my0;->Н(Lׅ/z22;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final o(Lׅ/z22;)V
    .locals 14

    .line 1
    invoke-static {}, Lׅ/u31;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lׅ/my0;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    iget-object v2, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v1, v1, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const v3, 0x7f0d02f5

    .line 16
    .line 17
    .line 18
    const v4, 0x7f0d04ec

    .line 19
    .line 20
    .line 21
    const v5, 0x7f0d001e

    .line 22
    .line 23
    .line 24
    const v6, 0x1020016

    .line 25
    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    iget-object v8, p0, Lׅ/ny0;->j:Landroid/app/Notification;

    .line 29
    .line 30
    if-nez v8, :cond_0

    .line 31
    .line 32
    goto/16 :goto_3

    .line 33
    .line 34
    :cond_0
    iget-object v9, v8, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const v10, 0x7f0a0275

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v10}, Landroid/content/res/Resources;->getColor(I)I

    .line 42
    .line 43
    .line 44
    move-result v10

    .line 45
    const v11, 0x7f0a0276

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v11}, Landroid/content/res/Resources;->getColor(I)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const v10, 0x7f0a0279

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v10}, Landroid/content/res/Resources;->getColor(I)I

    .line 57
    .line 58
    .line 59
    move-result v10

    .line 60
    const v11, 0x7f0a027a

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v11}, Landroid/content/res/Resources;->getColor(I)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    :goto_0
    invoke-virtual {v9, v6, v10}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v9, v5, v2}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v9, v4, v2}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 74
    .line 75
    .line 76
    iget-object v11, v8, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 77
    .line 78
    invoke-virtual {v11, v6, v10}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v11, v5, v2}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v11, v3, v2}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v11, v4, v2}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v9, v0}, Lׅ/ny0;->С(Landroid/widget/RemoteViews;Z)V

    .line 91
    .line 92
    .line 93
    iget-object v2, v8, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 94
    .line 95
    invoke-virtual {p0, v2, v0}, Lׅ/ny0;->С(Landroid/widget/RemoteViews;Z)V

    .line 96
    .line 97
    .line 98
    sget-object v0, Lׅ/b40;->c1:Lׅ/xu1;

    .line 99
    .line 100
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 101
    .line 102
    const/high16 v2, 0x2000000

    .line 103
    .line 104
    const/16 v9, 0x1f

    .line 105
    .line 106
    const/high16 v10, 0x8000000

    .line 107
    .line 108
    const/high16 v11, 0x24000000

    .line 109
    .line 110
    const-class v12, Lcom/auris/audioplayer/MainActivity;

    .line 111
    .line 112
    if-eqz v0, :cond_3

    .line 113
    .line 114
    new-instance v0, Landroid/content/Intent;

    .line 115
    .line 116
    invoke-direct {v0, v1, v12}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v11}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    const-string v11, "com.auris.audioplayer.ACTION_SHOW_CURRENT"

    .line 124
    .line 125
    invoke-virtual {v0, v11}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 130
    .line 131
    if-lt v11, v9, :cond_2

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_2
    const/4 v2, 0x0

    .line 135
    :goto_1
    or-int/2addr v2, v10

    .line 136
    invoke-static {}, Lׅ/e0;->А()Landroid/os/Bundle;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    invoke-static {v1, v7, v0, v2, v9}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    iput-object v0, v8, Landroid/app/Notification;->contentIntent:Landroid/app/PendingIntent;

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_3
    new-instance v0, Landroid/content/Intent;

    .line 148
    .line 149
    invoke-direct {v0, v1, v12}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, v11}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 157
    .line 158
    if-lt v11, v9, :cond_4

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_4
    const/4 v2, 0x0

    .line 162
    :goto_2
    or-int/2addr v2, v10

    .line 163
    invoke-static {}, Lׅ/e0;->А()Landroid/os/Bundle;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    invoke-static {v1, v7, v0, v2, v9}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    iput-object v0, v8, Landroid/app/Notification;->contentIntent:Landroid/app/PendingIntent;

    .line 172
    .line 173
    :goto_3
    sget-object v0, Lׅ/m30;->с:Lׅ/xu1;

    .line 174
    .line 175
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 176
    .line 177
    iget-object v1, p0, Lׅ/my0;->d:Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {p1, v1, v0}, Lׅ/z22;->К(Ljava/lang/String;Z)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    sget-object v1, Lׅ/m30;->O:Lׅ/xu1;

    .line 184
    .line 185
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 186
    .line 187
    iget-object v2, p0, Lׅ/my0;->a:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {p1, v2, v1}, Lׅ/z22;->у(Ljava/lang/String;Z)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    iget-object v2, p0, Lׅ/my0;->b:Ljava/lang/String;

    .line 194
    .line 195
    invoke-virtual {p1, v2, v7}, Lׅ/z22;->y(Ljava/lang/String;Z)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    iget-object v8, p0, Lׅ/my0;->H:Ljava/lang/StringBuilder;

    .line 200
    .line 201
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    iget-wide v9, p1, Lׅ/z22;->Х:J

    .line 208
    .line 209
    const-wide/16 v11, 0x3e8

    .line 210
    .line 211
    cmp-long v13, v9, v11

    .line 212
    .line 213
    if-nez v13, :cond_5

    .line 214
    .line 215
    sget-object v9, Lׅ/m30;->a:Lׅ/xu1;

    .line 216
    .line 217
    iget-boolean v9, v9, Lׅ/ih;->А:Z

    .line 218
    .line 219
    if-nez v9, :cond_6

    .line 220
    .line 221
    :cond_5
    const-string v9, " - "

    .line 222
    .line 223
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    :cond_6
    iget-object v9, p0, Lׅ/ny0;->j:Landroid/app/Notification;

    .line 230
    .line 231
    if-nez v9, :cond_7

    .line 232
    .line 233
    return-void

    .line 234
    :cond_7
    iget-object v10, v9, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 235
    .line 236
    invoke-virtual {v10, v6, v0}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v10, v5, v8}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 240
    .line 241
    .line 242
    iget v8, p1, Lׅ/z22;->y:I

    .line 243
    .line 244
    iget v11, p1, Lׅ/z22;->x:I

    .line 245
    .line 246
    const/16 v12, 0x8

    .line 247
    .line 248
    if-ltz v8, :cond_8

    .line 249
    .line 250
    if-lez v11, :cond_8

    .line 251
    .line 252
    invoke-virtual {p1}, Lׅ/z22;->Х()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v8

    .line 256
    invoke-virtual {v10, v4, v8}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v10, v4, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 260
    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_8
    invoke-virtual {v10, v4, v12}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 264
    .line 265
    .line 266
    const/4 v8, 0x0

    .line 267
    :goto_4
    iget-object v10, v9, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 268
    .line 269
    invoke-virtual {v10, v6, v0}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v10, v5, v1}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v10, v3, v2}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 276
    .line 277
    .line 278
    if-eqz v8, :cond_9

    .line 279
    .line 280
    invoke-virtual {v10, v4, v8}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v10, v4, v7}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 284
    .line 285
    .line 286
    goto :goto_5

    .line 287
    :cond_9
    invoke-virtual {v10, v4, v12}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 288
    .line 289
    .line 290
    :goto_5
    sget-object v0, Lׅ/b40;->e1:Lׅ/av1;

    .line 291
    .line 292
    iget v0, v0, Lׅ/qg0;->А:I

    .line 293
    .line 294
    iput v0, v9, Landroid/app/Notification;->priority:I

    .line 295
    .line 296
    invoke-virtual {p0, p1, v7}, Lׅ/my0;->Н(Lׅ/z22;Z)V

    .line 297
    .line 298
    .line 299
    return-void
.end method

.method public final x(Lׅ/z22;ZZ)V
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/ny0;->j:Landroid/app/Notification;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance p3, Landroid/widget/RemoteViews;

    .line 7
    .line 8
    const v0, 0x7f040168

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lׅ/my0;->A:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {p3, v1, v0}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 14
    .line 15
    .line 16
    iput-object p3, p1, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 17
    .line 18
    new-instance p3, Landroid/widget/RemoteViews;

    .line 19
    .line 20
    const v0, 0x7f040169

    .line 21
    .line 22
    .line 23
    invoke-direct {p3, v1, v0}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    iput-object p3, p1, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 27
    .line 28
    :goto_0
    invoke-virtual {p0, p2}, Lׅ/ny0;->р(Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final С(Landroid/widget/RemoteViews;Z)V
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/my0;->B:Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 6
    .line 7
    iget-object v3, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v3}, Lׅ/yu0;->C(Landroid/content/Context;)Landroid/content/ComponentName;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v4, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->B:Lcom/auris/audioplayer/player/PlayerService;

    .line 14
    .line 15
    new-instance v5, Landroid/content/Intent;

    .line 16
    .line 17
    const-string v6, "com.auris.audioplayer.API_COMMAND"

    .line 18
    .line 19
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v7, "cmd"

    .line 23
    .line 24
    const/4 v8, 0x4

    .line 25
    invoke-virtual {v5, v7, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v5, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    const-string v9, "fromNotification"

    .line 34
    .line 35
    const/4 v10, 0x1

    .line 36
    invoke-virtual {v5, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    const-string v11, "src"

    .line 41
    .line 42
    const-string v12, "NotificationHelperDirect"

    .line 43
    .line 44
    invoke-virtual {v5, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 49
    .line 50
    const/16 v16, 0x4

    .line 51
    .line 52
    const/16 v8, 0x1f

    .line 53
    .line 54
    if-lt v13, v8, :cond_0

    .line 55
    .line 56
    const/high16 v17, 0x2000000

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/16 v17, 0x0

    .line 60
    .line 61
    :goto_0
    const/16 v18, 0x2

    .line 62
    .line 63
    or-int v14, v18, v17

    .line 64
    .line 65
    invoke-static {v4, v10, v5, v14}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    const v14, 0x7f0d0302

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v14, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 73
    .line 74
    .line 75
    new-instance v5, Landroid/content/Intent;

    .line 76
    .line 77
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const/4 v15, 0x5

    .line 81
    invoke-virtual {v5, v7, v15}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v5, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-virtual {v5, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-virtual {v5, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    if-lt v13, v8, :cond_1

    .line 98
    .line 99
    const/high16 v18, 0x2000000

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_1
    const/16 v18, 0x0

    .line 103
    .line 104
    :goto_1
    or-int v14, v16, v18

    .line 105
    .line 106
    const/4 v15, 0x3

    .line 107
    invoke-static {v4, v15, v5, v14}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    const v14, 0x7f0d0300

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v14, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 115
    .line 116
    .line 117
    new-instance v5, Landroid/content/Intent;

    .line 118
    .line 119
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5, v7, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    const-string v15, "keepService"

    .line 127
    .line 128
    invoke-virtual {v5, v15, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {v5, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-virtual {v5, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {v5, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    if-lt v13, v8, :cond_2

    .line 145
    .line 146
    const/high16 v15, 0x2000000

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_2
    const/4 v15, 0x0

    .line 150
    :goto_2
    const/16 v18, 0x6

    .line 151
    .line 152
    or-int v15, v18, v15

    .line 153
    .line 154
    const/4 v14, 0x5

    .line 155
    invoke-static {v4, v14, v5, v15}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    const v14, 0x7f0d0301

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v14, v5}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 163
    .line 164
    .line 165
    new-instance v5, Landroid/content/Intent;

    .line 166
    .line 167
    invoke-direct {v5, v6}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    const/16 v6, 0x64

    .line 171
    .line 172
    invoke-virtual {v5, v7, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    invoke-virtual {v5, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-virtual {v3, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v3, v11, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    if-lt v13, v8, :cond_3

    .line 189
    .line 190
    const/high16 v17, 0x2000000

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_3
    const/16 v17, 0x0

    .line 194
    .line 195
    :goto_3
    const/16 v5, 0x8

    .line 196
    .line 197
    or-int v5, v5, v17

    .line 198
    .line 199
    const/4 v6, 0x7

    .line 200
    invoke-static {v4, v6, v3, v5}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    const v4, 0x7f0d0303

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, v4, v3}, Landroid/widget/RemoteViews;->setOnClickPendingIntent(ILandroid/app/PendingIntent;)V

    .line 208
    .line 209
    .line 210
    if-eqz p2, :cond_4

    .line 211
    .line 212
    iget-object v2, v2, Lcom/auris/audioplayer/player/PlayerServiceCore;->X:Landroid/content/Context;

    .line 213
    .line 214
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    const v3, 0x7f0a0275

    .line 219
    .line 220
    .line 221
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 222
    .line 223
    .line 224
    move-result v2

    .line 225
    const-string v3, "setColorFilter"

    .line 226
    .line 227
    const v5, 0x7f0d0302

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, v5, v3, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 231
    .line 232
    .line 233
    const v5, 0x7f0d0300

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0, v5, v3, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v0, v14, v3, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v4, v3, v2}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 243
    .line 244
    .line 245
    :cond_4
    return-void
.end method

.method public final о(Lׅ/bh;Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/ny0;->j:Landroid/app/Notification;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_8

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p1}, Lׅ/bh;->Х()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Lׅ/bh;->A()Landroid/graphics/Bitmap;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move-object p1, v2

    .line 20
    :goto_0
    const-string v1, ""

    .line 21
    .line 22
    const-string v3, "NotificationHelperDirect"

    .line 23
    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    goto :goto_3

    .line 27
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-lez v4, :cond_4

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-gtz v4, :cond_3

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    :try_start_0
    iget v4, p0, Lׅ/my0;->X:I

    .line 41
    .line 42
    invoke-virtual {p0, p1, v4}, Lׅ/my0;->Р(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 43
    .line 44
    .line 45
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 46
    :try_start_1
    iget v5, p0, Lׅ/my0;->x:I

    .line 47
    .line 48
    invoke-virtual {p0, p1, v5}, Lׅ/my0;->Р(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 49
    .line 50
    .line 51
    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 52
    goto :goto_4

    .line 53
    :catch_0
    move-exception p1

    .line 54
    goto :goto_1

    .line 55
    :catch_1
    move-exception p1

    .line 56
    move-object v4, v2

    .line 57
    :goto_1
    invoke-static {v3, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 58
    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_4
    :goto_2
    const-string p1, "updateAACore bad bitmapAlbumArt=null"

    .line 62
    .line 63
    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    :goto_3
    move-object v4, v2

    .line 67
    :goto_4
    iget-object p1, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 68
    .line 69
    iget-object v0, v0, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 70
    .line 71
    const v5, 0x7f0d02fe

    .line 72
    .line 73
    .line 74
    const v6, 0x7f0d0262

    .line 75
    .line 76
    .line 77
    if-eqz p2, :cond_8

    .line 78
    .line 79
    :try_start_2
    iget p2, p0, Lׅ/my0;->y:I

    .line 80
    .line 81
    if-nez p2, :cond_5

    .line 82
    .line 83
    const/4 p2, 0x1

    .line 84
    goto :goto_5

    .line 85
    :cond_5
    const/4 p2, 0x0

    .line 86
    :goto_5
    iput p2, p0, Lׅ/my0;->y:I

    .line 87
    .line 88
    if-nez p2, :cond_6

    .line 89
    .line 90
    const p2, 0x7f0d0262

    .line 91
    .line 92
    .line 93
    goto :goto_6

    .line 94
    :cond_6
    const p2, 0x7f0d02fe

    .line 95
    .line 96
    .line 97
    :goto_6
    invoke-virtual {v0, p2, v2}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 98
    .line 99
    .line 100
    iget p2, p0, Lׅ/my0;->y:I

    .line 101
    .line 102
    const v2, 0x7f0d02fd

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v2, p2}, Landroid/widget/RemoteViews;->setDisplayedChild(II)V

    .line 106
    .line 107
    .line 108
    iget p2, p0, Lׅ/my0;->y:I

    .line 109
    .line 110
    if-nez p2, :cond_7

    .line 111
    .line 112
    const v5, 0x7f0d0262

    .line 113
    .line 114
    .line 115
    :cond_7
    invoke-virtual {p1, v5, v4}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 116
    .line 117
    .line 118
    iget p2, p0, Lׅ/my0;->y:I

    .line 119
    .line 120
    invoke-virtual {p1, v2, p2}, Landroid/widget/RemoteViews;->setDisplayedChild(II)V

    .line 121
    .line 122
    .line 123
    goto :goto_8

    .line 124
    :catchall_0
    move-exception p1

    .line 125
    goto :goto_9

    .line 126
    :cond_8
    iget p2, p0, Lׅ/my0;->y:I

    .line 127
    .line 128
    if-nez p2, :cond_9

    .line 129
    .line 130
    const p2, 0x7f0d0262

    .line 131
    .line 132
    .line 133
    goto :goto_7

    .line 134
    :cond_9
    const p2, 0x7f0d02fe

    .line 135
    .line 136
    .line 137
    :goto_7
    invoke-virtual {v0, p2, v2}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V

    .line 138
    .line 139
    .line 140
    iget p2, p0, Lׅ/my0;->y:I

    .line 141
    .line 142
    if-nez p2, :cond_a

    .line 143
    .line 144
    const v5, 0x7f0d0262

    .line 145
    .line 146
    .line 147
    :cond_a
    invoke-virtual {p1, v5, v4}, Landroid/widget/RemoteViews;->setImageViewBitmap(ILandroid/graphics/Bitmap;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 148
    .line 149
    .line 150
    :goto_8
    return-void

    .line 151
    :goto_9
    invoke-static {v3, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final р(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ny0;->j:Landroid/app/Notification;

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
    const v1, 0x7f020166

    .line 9
    .line 10
    .line 11
    iput v1, v0, Landroid/app/Notification;->icon:I

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const v1, 0x7f020165

    .line 15
    .line 16
    .line 17
    iput v1, v0, Landroid/app/Notification;->icon:I

    .line 18
    .line 19
    :goto_0
    iget-object v1, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    .line 20
    .line 21
    const v2, 0x7f020167

    .line 22
    .line 23
    .line 24
    const v3, 0x7f020168

    .line 25
    .line 26
    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    const v4, 0x7f020168

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    const v4, 0x7f020167

    .line 34
    .line 35
    .line 36
    :goto_1
    const v5, 0x7f0d0301

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v5, v4}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 40
    .line 41
    .line 42
    iget-object v1, v0, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    .line 43
    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    const v2, 0x7f020168

    .line 47
    .line 48
    .line 49
    :cond_3
    invoke-virtual {v1, v5, v2}, Landroid/widget/RemoteViews;->setImageViewResource(II)V

    .line 50
    .line 51
    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    invoke-virtual {p0}, Lׅ/my0;->х()Landroid/app/PendingIntent;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, v0, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 59
    .line 60
    iget p1, v0, Landroid/app/Notification;->flags:I

    .line 61
    .line 62
    and-int/lit8 p1, p1, -0x3

    .line 63
    .line 64
    iput p1, v0, Landroid/app/Notification;->flags:I

    .line 65
    .line 66
    return-void

    .line 67
    :cond_4
    const/4 p1, 0x0

    .line 68
    iput-object p1, v0, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    .line 69
    .line 70
    iget p1, v0, Landroid/app/Notification;->flags:I

    .line 71
    .line 72
    or-int/lit8 p1, p1, 0x2

    .line 73
    .line 74
    iput p1, v0, Landroid/app/Notification;->flags:I

    .line 75
    .line 76
    return-void
.end method

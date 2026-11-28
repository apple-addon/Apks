.class public final Lgc/f;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 4

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p2, p0

    .line 10
    :goto_0
    if-eqz p2, :cond_7

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const-string v1, "toString(...)"

    .line 17
    .line 18
    const v2, 0x7f03000f

    .line 19
    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    sparse-switch v0, :sswitch_data_0

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :sswitch_0
    const-string v0, "android.intent.action.MEDIA_BAD_REMOVAL"

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_4

    .line 34
    .line 35
    goto/16 :goto_3

    .line 36
    .line 37
    :sswitch_1
    const-string v0, "android.intent.action.MEDIA_NOFS"

    .line 38
    .line 39
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-nez p2, :cond_4

    .line 44
    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :sswitch_2
    const-string v0, "android.intent.action.MEDIA_EJECT"

    .line 48
    .line 49
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-nez p2, :cond_4

    .line 54
    .line 55
    goto/16 :goto_3

    .line 56
    .line 57
    :sswitch_3
    const-string v0, "android.intent.action.MEDIA_UNMOUNTED"

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    if-nez p2, :cond_4

    .line 64
    .line 65
    goto/16 :goto_3

    .line 66
    .line 67
    :sswitch_4
    const-string v0, "android.intent.action.MEDIA_MOUNTED"

    .line 68
    .line 69
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-nez p2, :cond_1

    .line 74
    .line 75
    goto/16 :goto_3

    .line 76
    .line 77
    :cond_1
    invoke-static {}, Lja/J;->a()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-static {}, Lja/J;->e()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz p1, :cond_2

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p1, :cond_2

    .line 92
    .line 93
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-eqz p1, :cond_2

    .line 98
    .line 99
    aget-object p1, p1, v3

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_2
    move-object p1, p0

    .line 103
    :goto_1
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    new-instance p1, Lcom/apple/android/music/download/b;

    .line 107
    .line 108
    invoke-direct {p1}, Lcom/apple/android/music/download/b;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Ls8/j;->h()Z

    .line 112
    .line 113
    .line 114
    invoke-static {}, Ls8/j;->h()Z

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    if-eqz p2, :cond_3

    .line 119
    .line 120
    if-eqz v0, :cond_3

    .line 121
    .line 122
    invoke-virtual {p1, v3}, Lcom/apple/android/music/download/b;->e(Z)Landroid/util/Pair;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast p1, Ljava/lang/Integer;

    .line 129
    .line 130
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-lez p1, :cond_3

    .line 135
    .line 136
    sget-object p1, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    .line 137
    .line 138
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 139
    .line 140
    sget-object p2, LXj/b;->b:LXj/b;

    .line 141
    .line 142
    new-instance v0, Lja/G;

    .line 143
    .line 144
    invoke-direct {v0, p1, p0}, Lja/G;-><init>(Lcom/apple/android/music/download/g;Lkotlin/coroutines/Continuation;)V

    .line 145
    .line 146
    .line 147
    invoke-static {p2, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    sget-object p1, LMa/b$b;->DOWNLOAD_LOCATION_SD_CARD:LMa/b$b;

    .line 151
    .line 152
    invoke-virtual {p1}, LMa/b$b;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    new-instance v0, Lja/E;

    .line 160
    .line 161
    invoke-direct {v0, p1, p0}, Lja/E;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 162
    .line 163
    .line 164
    invoke-static {p2, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    :cond_3
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    new-instance p1, Lcom/apple/android/music/download/events/ExternalSDCardMountedEvent;

    .line 172
    .line 173
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :sswitch_5
    const-string v0, "android.intent.action.MEDIA_REMOVED"

    .line 181
    .line 182
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    if-nez p2, :cond_4

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :sswitch_6
    const-string v0, "android.intent.action.MEDIA_SHARED"

    .line 190
    .line 191
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result p2

    .line 195
    if-nez p2, :cond_4

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_4
    invoke-static {}, Lja/J;->a()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    invoke-static {}, Lja/J;->a()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    if-eqz p1, :cond_5

    .line 206
    .line 207
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    if-eqz p1, :cond_5

    .line 212
    .line 213
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    if-eqz p1, :cond_5

    .line 218
    .line 219
    aget-object p1, p1, v3

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_5
    move-object p1, p0

    .line 223
    :goto_2
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    if-eqz p1, :cond_6

    .line 228
    .line 229
    sget-object p2, Lcom/apple/android/music/download/g;->APPSPACE:Lcom/apple/android/music/download/g;

    .line 230
    .line 231
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 232
    .line 233
    sget-object v0, LXj/b;->b:LXj/b;

    .line 234
    .line 235
    new-instance v2, Lja/G;

    .line 236
    .line 237
    invoke-direct {v2, p2, p0}, Lja/G;-><init>(Lcom/apple/android/music/download/g;Lkotlin/coroutines/Continuation;)V

    .line 238
    .line 239
    .line 240
    invoke-static {v0, v2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    sget-object p2, LMa/b$b;->DOWNLOAD_LOCATION_INTERNAL_STORAGE:LMa/b$b;

    .line 244
    .line 245
    invoke-virtual {p2}, LMa/b$b;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p2

    .line 249
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    new-instance v1, Lja/E;

    .line 253
    .line 254
    invoke-direct {v1, p2, p0}, Lja/E;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 255
    .line 256
    .line 257
    invoke-static {v0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    :cond_6
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    new-instance p2, Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;

    .line 265
    .line 266
    invoke-direct {p2, p1}, Lcom/apple/android/music/download/events/ExternalSDCardUnmountedEvent;-><init>(Z)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p0, p2}, Llh/b;->f(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    :cond_7
    :goto_3
    return-void

    .line 273
    :sswitch_data_0
    .sparse-switch
        -0x6cb4d57b -> :sswitch_6
        -0x6342a1e0 -> :sswitch_5
        -0x5a4113c8 -> :sswitch_4
        -0x39738481 -> :sswitch_3
        -0x254e496f -> :sswitch_2
        0xf54386e -> :sswitch_1
        0x79e65f52 -> :sswitch_0
    .end sparse-switch
.end method

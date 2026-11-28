.class public final LW7/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)Lzh/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Z)",
            "Lzh/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {p0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Lgc/d;->i(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, Ljava/lang/Throwable;

    .line 27
    .line 28
    const-string p1, "ShareUrlHelper Not connected to Internet"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance p1, LJh/d;

    .line 34
    .line 35
    invoke-direct {p1, p0}, LJh/d;-><init>(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_0
    instance-of p0, p1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 40
    .line 41
    if-eqz p0, :cond_3

    .line 42
    .line 43
    move-object p0, p1

    .line 44
    check-cast p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_3

    .line 51
    .line 52
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 53
    .line 54
    sget-object p2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 55
    .line 56
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 57
    .line 58
    .line 59
    move-result-wide v0

    .line 60
    new-instance p1, LM6/d;

    .line 61
    .line 62
    invoke-direct {p1, p0, p2, v0, v1}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-nez p0, :cond_1

    .line 70
    .line 71
    new-instance p0, Ljava/lang/Throwable;

    .line 72
    .line 73
    const-string p1, "ShareUrlHelper MediaLibrary instance is null"

    .line 74
    .line 75
    invoke-direct {p0, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance p1, LJh/d;

    .line 79
    .line 80
    invoke-direct {p1, p0}, LJh/d;-><init>(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    return-object p1

    .line 84
    :cond_1
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_2

    .line 91
    .line 92
    iget-object p2, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 93
    .line 94
    new-instance v0, LI6/y;

    .line 95
    .line 96
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 97
    .line 98
    iget-object v1, v1, LE5/b;->a:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    const-string v2, "y"

    .line 107
    .line 108
    invoke-direct {v0, v1, v2, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 109
    .line 110
    .line 111
    iput-object p2, v0, LI6/y;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 112
    .line 113
    iput-object p1, v0, LI6/y;->g:LM6/d;

    .line 114
    .line 115
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 116
    .line 117
    sget-object p2, LWh/a;->a:LOh/o;

    .line 118
    .line 119
    new-instance p2, LOh/d;

    .line 120
    .line 121
    invoke-direct {p2, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, p2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    new-instance p2, LG6/i;

    .line 129
    .line 130
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 131
    .line 132
    invoke-direct {p2, v0, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 133
    .line 134
    .line 135
    new-instance v1, LMh/f;

    .line 136
    .line 137
    invoke-direct {v1, p1, p2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 138
    .line 139
    .line 140
    new-instance p1, LG6/h;

    .line 141
    .line 142
    invoke-direct {p1, v0, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 143
    .line 144
    .line 145
    new-instance p2, LMh/d;

    .line 146
    .line 147
    invoke-direct {p2, v1, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 148
    .line 149
    .line 150
    new-instance p1, LG6/j;

    .line 151
    .line 152
    invoke-direct {p1, v0, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 153
    .line 154
    .line 155
    new-instance p0, LMh/g;

    .line 156
    .line 157
    invoke-direct {p0, p2, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_2
    new-instance p1, LA6/b;

    .line 162
    .line 163
    new-instance p2, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    const-string v0, "publishPlaylist error, state = "

    .line 166
    .line 167
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 171
    .line 172
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    :goto_0
    new-instance p1, LG4/c;

    .line 187
    .line 188
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 189
    .line 190
    .line 191
    new-instance p2, LJh/e;

    .line 192
    .line 193
    invoke-direct {p2, p0, p1}, LJh/e;-><init>(Lzh/m;LDh/h;)V

    .line 194
    .line 195
    .line 196
    new-instance p0, LG4/f;

    .line 197
    .line 198
    const/4 p1, 0x3

    .line 199
    invoke-direct {p0, p1}, LG4/f;-><init>(I)V

    .line 200
    .line 201
    .line 202
    new-instance p1, LJh/g;

    .line 203
    .line 204
    invoke-direct {p1, p2, p0}, LJh/g;-><init>(Lzh/g;LDh/g;)V

    .line 205
    .line 206
    .line 207
    return-object p1

    .line 208
    :cond_3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    instance-of p2, p1, Lcom/apple/android/music/model/Song;

    .line 213
    .line 214
    if-eqz p2, :cond_4

    .line 215
    .line 216
    check-cast p1, Lcom/apple/android/music/model/Song;

    .line 217
    .line 218
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 219
    .line 220
    .line 221
    move-result p2

    .line 222
    const/4 v0, 0x2

    .line 223
    if-ne p2, v0, :cond_4

    .line 224
    .line 225
    invoke-virtual {p1}, Lcom/apple/android/music/model/BasePlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    :cond_4
    if-eqz p0, :cond_7

    .line 230
    .line 231
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-eqz p1, :cond_5

    .line 236
    .line 237
    goto :goto_2

    .line 238
    :cond_5
    new-instance p1, LJ3/n;

    .line 239
    .line 240
    const/4 p2, 0x6

    .line 241
    invoke-direct {p1, p0, p2}, LJ3/n;-><init>(Ljava/lang/Object;I)V

    .line 242
    .line 243
    .line 244
    new-instance p0, LMh/a;

    .line 245
    .line 246
    invoke-direct {p0, p1}, LMh/a;-><init>(Lzh/p;)V

    .line 247
    .line 248
    .line 249
    instance-of p1, p0, LGh/b;

    .line 250
    .line 251
    if-eqz p1, :cond_6

    .line 252
    .line 253
    check-cast p0, LGh/b;

    .line 254
    .line 255
    invoke-interface {p0}, LGh/b;->a()Lzh/g;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    goto :goto_1

    .line 260
    :cond_6
    new-instance p1, LJh/f;

    .line 261
    .line 262
    invoke-direct {p1, p0}, LJh/f;-><init>(LMh/a;)V

    .line 263
    .line 264
    .line 265
    move-object p0, p1

    .line 266
    :goto_1
    new-instance p1, LJ3/C;

    .line 267
    .line 268
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    .line 273
    .line 274
    new-instance p2, LJh/g;

    .line 275
    .line 276
    invoke-direct {p2, p0, p1}, LJh/g;-><init>(Lzh/g;LDh/g;)V

    .line 277
    .line 278
    .line 279
    return-object p2

    .line 280
    :cond_7
    :goto_2
    sget-object p0, LJh/c;->a:LJh/c;

    .line 281
    .line 282
    return-object p0
.end method

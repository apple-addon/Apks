.class public final Lcom/apple/android/music/room2/PathRoomViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room2/PathRoomViewModel;-><init>(Ljava/lang/String;Ljava/util/Map;LAa/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/room2/b;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.room2.PathRoomViewModel$roomUiStateFlow$2$1"
    f = "PathRoomViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/room2/PathRoomViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room2/PathRoomViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/room2/PathRoomViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/room2/PathRoomViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room2/PathRoomViewModel$d;->b:Lcom/apple/android/music/room2/PathRoomViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/room2/PathRoomViewModel$d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/room2/PathRoomViewModel$d;->b:Lcom/apple/android/music/room2/PathRoomViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/room2/PathRoomViewModel$d;-><init>(Lcom/apple/android/music/room2/PathRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/room2/PathRoomViewModel$d;->a:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/room2/PathRoomViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/room2/PathRoomViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room2/PathRoomViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/room2/PathRoomViewModel$d;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_13

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    array-length v1, v1

    .line 20
    if-nez v1, :cond_13

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move-object v1, v0

    .line 36
    :goto_0
    instance-of v1, v1, Lcom/apple/android/music/mediaapi/models/Room;

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/room2/PathRoomViewModel$d;->b:Lcom/apple/android/music/room2/PathRoomViewModel;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x1

    .line 42
    if-eqz v1, :cond_a

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move-object p1, v0

    .line 58
    :goto_1
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    const-string v4, "contents"

    .line 67
    .line 68
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 73
    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-eqz v1, :cond_3

    .line 81
    .line 82
    invoke-static {v1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    move-object v1, v0

    .line 88
    :goto_2
    invoke-virtual {p0, v1}, Lcom/apple/android/music/room2/PathRoomViewModel;->prepareEntities(Ljava/util/List;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    move-object p0, v8

    .line 93
    check-cast p0, Ljava/util/Collection;

    .line 94
    .line 95
    if-eqz p0, :cond_9

    .line 96
    .line 97
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 98
    .line 99
    .line 100
    move-result p0

    .line 101
    if-eqz p0, :cond_4

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_4
    if-eqz p1, :cond_5

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    if-eqz p0, :cond_5

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getResourceTypes()[Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    if-eqz p0, :cond_5

    .line 117
    .line 118
    array-length p0, p0

    .line 119
    goto :goto_3

    .line 120
    :cond_5
    move p0, v2

    .line 121
    :goto_3
    new-instance v4, Lcom/apple/android/music/room2/b$c;

    .line 122
    .line 123
    if-eqz p1, :cond_6

    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    if-eqz v1, :cond_6

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    if-eqz v1, :cond_6

    .line 136
    .line 137
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    move-object v5, v1

    .line 142
    goto :goto_4

    .line 143
    :cond_6
    move-object v5, v0

    .line 144
    :goto_4
    if-eqz p1, :cond_7

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    :cond_7
    move-object v9, v0

    .line 151
    if-le p0, v3, :cond_8

    .line 152
    .line 153
    move v10, v3

    .line 154
    goto :goto_5

    .line 155
    :cond_8
    move v10, v2

    .line 156
    :goto_5
    const/4 v6, 0x0

    .line 157
    const/4 v7, 0x0

    .line 158
    invoke-direct/range {v4 .. v10}, Lcom/apple/android/music/room2/b$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V

    .line 159
    .line 160
    .line 161
    return-object v4

    .line 162
    :cond_9
    :goto_6
    new-instance p0, Lcom/apple/android/music/room2/b$a;

    .line 163
    .line 164
    invoke-direct {p0, v0}, Lcom/apple/android/music/room2/b$a;-><init>(Ljava/util/List;)V

    .line 165
    .line 166
    .line 167
    return-object p0

    .line 168
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    if-eqz v1, :cond_b

    .line 173
    .line 174
    invoke-static {v1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    goto :goto_7

    .line 179
    :cond_b
    move-object v1, v0

    .line 180
    :goto_7
    invoke-virtual {p0, v1}, Lcom/apple/android/music/room2/PathRoomViewModel;->prepareEntities(Ljava/util/List;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    move-object p0, v8

    .line 185
    check-cast p0, Ljava/util/Collection;

    .line 186
    .line 187
    if-eqz p0, :cond_12

    .line 188
    .line 189
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result p0

    .line 193
    if-eqz p0, :cond_c

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_c
    move-object p0, v8

    .line 197
    check-cast p0, Ljava/lang/Iterable;

    .line 198
    .line 199
    new-instance v1, Ljava/util/ArrayList;

    .line 200
    .line 201
    const/16 v4, 0xa

    .line 202
    .line 203
    invoke-static {p0, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 208
    .line 209
    .line 210
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    :goto_8
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    if-eqz v4, :cond_d

    .line 219
    .line 220
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 225
    .line 226
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    goto :goto_8

    .line 234
    :cond_d
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 239
    .line 240
    .line 241
    move-result p0

    .line 242
    new-instance v4, Lcom/apple/android/music/room2/b$c;

    .line 243
    .line 244
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    if-eqz v1, :cond_e

    .line 249
    .line 250
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;->getShortTitle()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    move-object v5, v1

    .line 255
    goto :goto_9

    .line 256
    :cond_e
    move-object v5, v0

    .line 257
    :goto_9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    if-eqz v1, :cond_f

    .line 262
    .line 263
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;->getShortTitle()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    move-object v6, v1

    .line 268
    goto :goto_a

    .line 269
    :cond_f
    move-object v6, v0

    .line 270
    :goto_a
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    if-eqz p1, :cond_10

    .line 275
    .line 276
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;->getSubtitle()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    :cond_10
    move-object v7, v0

    .line 281
    if-le p0, v3, :cond_11

    .line 282
    .line 283
    move v10, v3

    .line 284
    goto :goto_b

    .line 285
    :cond_11
    move v10, v2

    .line 286
    :goto_b
    const/4 v9, 0x0

    .line 287
    invoke-direct/range {v4 .. v10}, Lcom/apple/android/music/room2/b$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V

    .line 288
    .line 289
    .line 290
    return-object v4

    .line 291
    :cond_12
    :goto_c
    new-instance p0, Lcom/apple/android/music/room2/b$a;

    .line 292
    .line 293
    invoke-direct {p0, v0}, Lcom/apple/android/music/room2/b$a;-><init>(Ljava/util/List;)V

    .line 294
    .line 295
    .line 296
    return-object p0

    .line 297
    :cond_13
    new-instance p0, Lcom/apple/android/music/room2/b$a;

    .line 298
    .line 299
    if-eqz p1, :cond_14

    .line 300
    .line 301
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    if-eqz p1, :cond_14

    .line 306
    .line 307
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    :cond_14
    invoke-direct {p0, v0}, Lcom/apple/android/music/room2/b$a;-><init>(Ljava/util/List;)V

    .line 312
    .line 313
    .line 314
    return-object p0
.end method

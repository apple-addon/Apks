.class public final LI9/s;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectEntitiesSync$2"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:LI9/d;

.field public final synthetic b:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(LI9/d;Ljava/util/HashMap;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI9/s;->a:LI9/d;

    .line 2
    .line 3
    iput-object p2, p0, LI9/s;->b:Ljava/util/HashMap;

    .line 4
    .line 5
    iput-object p3, p0, LI9/s;->c:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, LI9/s;

    .line 2
    .line 3
    iget-object v0, p0, LI9/s;->b:Ljava/util/HashMap;

    .line 4
    .line 5
    iget-object v1, p0, LI9/s;->c:Ljava/util/ArrayList;

    .line 6
    .line 7
    iget-object p0, p0, LI9/s;->a:LI9/d;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LI9/s;-><init>(LI9/d;Ljava/util/HashMap;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LI9/s;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LI9/s;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LI9/s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v4, p0, LI9/s;->a:LI9/d;

    .line 7
    .line 8
    iget-object p1, v4, LI9/d;->g:Ljava/lang/String;

    .line 9
    .line 10
    iget-object p1, p0, LI9/s;->b:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 13
    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iget-wide v2, v4, LI9/d;->A:J

    .line 20
    .line 21
    const-wide/16 v5, 0x0

    .line 22
    .line 23
    cmp-long v2, v2, v5

    .line 24
    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    iput-wide v0, v4, LI9/d;->A:J

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p1}, Ljava/util/HashMap;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_9

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v7, "<get-keys>(...)"

    .line 40
    .line 41
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast v0, Ljava/lang/Iterable;

    .line 45
    .line 46
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    new-instance v2, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    new-instance v3, LN6/f$a;

    .line 59
    .line 60
    invoke-direct {v3}, LN6/f$a;-><init>()V

    .line 61
    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    iput-boolean v0, v3, LN6/h$a;->f:Z

    .line 65
    .line 66
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 67
    .line 68
    invoke-virtual {v3, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 69
    .line 70
    .line 71
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 72
    .line 73
    invoke-virtual {v3, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 74
    .line 75
    .line 76
    move-object v1, v5

    .line 77
    check-cast v1, Ljava/lang/Iterable;

    .line 78
    .line 79
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_1

    .line 88
    .line 89
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    check-cast v6, Ljava/lang/String;

    .line 94
    .line 95
    sget-object v8, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 96
    .line 97
    sget-object v9, LM6/d$b;->ID_TYPE_STORE_ID:LM6/d$b;

    .line 98
    .line 99
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 100
    .line 101
    .line 102
    move-result-wide v10

    .line 103
    new-instance v6, LM6/d;

    .line 104
    .line 105
    invoke-direct {v6, v8, v9, v10, v11}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    new-instance v1, LI9/p;

    .line 113
    .line 114
    const/4 v6, 0x0

    .line 115
    invoke-direct/range {v1 .. v6}, LI9/p;-><init>(Ljava/util/ArrayList;LN6/f$a;LI9/d;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 116
    .line 117
    .line 118
    sget-object v2, Lei/f;->a:Lei/f;

    .line 119
    .line 120
    invoke-static {v2, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 125
    .line 126
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    new-instance v3, Ljava/util/HashMap;

    .line 131
    .line 132
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 133
    .line 134
    .line 135
    :goto_1
    if-ge v0, v2, :cond_6

    .line 136
    .line 137
    invoke-virtual {v1, v0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    instance-of v6, v5, Lcom/apple/android/music/model/BaseContentItem;

    .line 142
    .line 143
    const/4 v8, 0x0

    .line 144
    if-eqz v6, :cond_2

    .line 145
    .line 146
    check-cast v5, Lcom/apple/android/music/model/BaseContentItem;

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_2
    move-object v5, v8

    .line 150
    :goto_2
    if-eqz v5, :cond_3

    .line 151
    .line 152
    invoke-virtual {v5}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 153
    .line 154
    .line 155
    move-result-wide v9

    .line 156
    new-instance v6, Ljava/lang/Long;

    .line 157
    .line 158
    invoke-direct {v6, v9, v10}, Ljava/lang/Long;-><init>(J)V

    .line 159
    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_3
    move-object v6, v8

    .line 163
    :goto_3
    if-eqz v5, :cond_4

    .line 164
    .line 165
    invoke-virtual {v5}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    :cond_4
    if-eqz v6, :cond_5

    .line 170
    .line 171
    if-eqz v8, :cond_5

    .line 172
    .line 173
    invoke-virtual {v3, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_6
    invoke-virtual {v3}, Ljava/util/HashMap;->isEmpty()Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-nez v0, :cond_7

    .line 184
    .line 185
    iget-object v0, v4, LI9/d;->h:LI9/y;

    .line 186
    .line 187
    iget-object v2, v0, LI9/y;->a:LK9/h;

    .line 188
    .line 189
    iget-object v2, v2, LK9/h;->d:Ljava/util/HashMap;

    .line 190
    .line 191
    invoke-interface {v2, v3}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v3}, Ljava/util/HashMap;->size()I

    .line 195
    .line 196
    .line 197
    iget-object v0, v0, LI9/y;->a:LK9/h;

    .line 198
    .line 199
    iget-object v0, v0, LK9/h;->d:Ljava/util/HashMap;

    .line 200
    .line 201
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 202
    .line 203
    .line 204
    :cond_7
    iget-object p0, p0, LI9/s;->c:Ljava/util/ArrayList;

    .line 205
    .line 206
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 207
    .line 208
    .line 209
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    check-cast v0, Ljava/lang/Iterable;

    .line 220
    .line 221
    invoke-static {v0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-interface {v2}, Ljava/util/Set;->size()I

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-eq v0, v2, :cond_8

    .line 244
    .line 245
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->j()[J

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-static {p1}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    invoke-static {p1}, Lbi/H;->u(Ljava/util/LinkedHashMap;)Ljava/util/Map;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 261
    .line 262
    .line 263
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    invoke-static {v4, p0}, LI9/d;->M(LI9/d;Ljava/util/List;)V

    .line 268
    .line 269
    .line 270
    iget p0, v4, LI9/d;->y:I

    .line 271
    .line 272
    add-int/lit8 p0, p0, 0x1

    .line 273
    .line 274
    iput p0, v4, LI9/d;->y:I

    .line 275
    .line 276
    goto :goto_4

    .line 277
    :cond_8
    iget p0, v4, LI9/d;->z:I

    .line 278
    .line 279
    add-int/lit8 p0, p0, 0x1

    .line 280
    .line 281
    iput p0, v4, LI9/d;->z:I

    .line 282
    .line 283
    :goto_4
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 284
    .line 285
    .line 286
    :cond_9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 287
    .line 288
    .line 289
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 290
    .line 291
    return-object p0
.end method

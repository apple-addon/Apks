.class public final LI9/d$i;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI9/d;->W(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Ljava/lang/Boolean;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectContainer$callback$1"
    f = "MediaApiPlaylistSessionImpl.kt"
    l = {
        0x6cd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LK9/h;

.field public b:Ljava/util/List;

.field public c:I

.field public final synthetic d:LI9/d;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field public final synthetic f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(LI9/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI9/d;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LI9/d$i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI9/d$i;->d:LI9/d;

    .line 2
    .line 3
    iput-object p2, p0, LI9/d$i;->e:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 4
    .line 5
    iput-object p3, p0, LI9/d$i;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iput-boolean p4, p0, LI9/d$i;->g:Z

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LI9/d$i;

    .line 2
    .line 3
    iget-object v3, p0, LI9/d$i;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-object v1, p0, LI9/d$i;->d:LI9/d;

    .line 6
    .line 7
    iget-object v2, p0, LI9/d$i;->e:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 8
    .line 9
    iget-boolean v4, p0, LI9/d$i;->g:Z

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LI9/d$i;-><init>(LI9/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, LI9/d$i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LI9/d$i;

    .line 13
    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, LI9/d$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LI9/d$i;->c:I

    .line 4
    .line 5
    iget-object v2, p0, LI9/d$i;->f:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget-boolean v4, p0, LI9/d$i;->g:Z

    .line 9
    .line 10
    const/4 v5, 0x1

    .line 11
    iget-object v6, p0, LI9/d$i;->d:LI9/d;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-ne v1, v5, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LI9/d$i;->b:Ljava/util/List;

    .line 18
    .line 19
    check-cast v0, Ljava/util/List;

    .line 20
    .line 21
    iget-object p0, p0, LI9/d$i;->a:LK9/h;

    .line 22
    .line 23
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, v6, LI9/d;->g:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LI9/d$i;->e:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    const/4 v7, 0x0

    .line 57
    aget-object v1, v1, v7

    .line 58
    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    const-string v7, "tracks"

    .line 68
    .line 69
    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 74
    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-eqz v1, :cond_2

    .line 82
    .line 83
    array-length v1, v1

    .line 84
    new-instance v7, Ljava/lang/Integer;

    .line 85
    .line 86
    invoke-direct {v7, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 87
    .line 88
    .line 89
    :cond_2
    sget-object v1, LK9/f;->a:LK9/f;

    .line 90
    .line 91
    iget-object v7, v6, LI9/d;->f:LEe/f;

    .line 92
    .line 93
    iget-boolean v8, v6, LI9/d;->d:Z

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {p1, v7, v8}, LK9/f;->b(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LEe/f;Z)LK9/h;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1}, LK9/h;->a()Ljava/util/ArrayList;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    iget-object v7, p1, LK9/h;->e:Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 109
    .line 110
    .line 111
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    if-nez v8, :cond_3

    .line 116
    .line 117
    iget-object v8, v6, LI9/d;->k:LXj/b;

    .line 118
    .line 119
    new-instance v9, LI9/d$i$a;

    .line 120
    .line 121
    invoke-direct {v9, v6, v7, v3}, LI9/d$i$a;-><init>(LI9/d;Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    .line 122
    .line 123
    .line 124
    const/4 v7, 0x2

    .line 125
    iget-object v10, v6, LI9/d;->o:LUj/d;

    .line 126
    .line 127
    invoke-static {v10, v8, v3, v9, v7}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    iput-object v7, v6, LI9/d;->s:LNj/J0;

    .line 132
    .line 133
    :cond_3
    invoke-virtual {v6, v1}, LI9/d;->S(Ljava/util/ArrayList;)Lkotlin/Pair;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    check-cast v7, Ljava/util/List;

    .line 142
    .line 143
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    check-cast v1, Ljava/util/List;

    .line 148
    .line 149
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-lez v1, :cond_7

    .line 154
    .line 155
    invoke-virtual {v6, v2}, LI9/d;->D(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    if-eqz v8, :cond_4

    .line 160
    .line 161
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    :cond_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    invoke-virtual {v8}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    iput-object p1, p0, LI9/d$i;->a:LK9/h;

    .line 172
    .line 173
    move-object v8, v7

    .line 174
    check-cast v8, Ljava/util/List;

    .line 175
    .line 176
    iput-object v8, p0, LI9/d$i;->b:Ljava/util/List;

    .line 177
    .line 178
    iput v5, p0, LI9/d$i;->c:I

    .line 179
    .line 180
    new-instance v8, LNj/l;

    .line 181
    .line 182
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-direct {v8, v5, p0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v8}, LNj/l;->s()V

    .line 190
    .line 191
    .line 192
    new-instance p0, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;

    .line 193
    .line 194
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 195
    .line 196
    .line 197
    move-result v5

    .line 198
    new-instance v9, LI9/d$i$b;

    .line 199
    .line 200
    invoke-direct {v9, v6, v8}, LI9/d$i$b;-><init>(LI9/d;LNj/l;)V

    .line 201
    .line 202
    .line 203
    invoke-direct {p0, v5, v1, v9}, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;-><init>(IILcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;)V

    .line 204
    .line 205
    .line 206
    iget-object v1, v6, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 207
    .line 208
    invoke-virtual {v1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v8}, LNj/l;->r()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    if-ne p0, v0, :cond_5

    .line 216
    .line 217
    return-object v0

    .line 218
    :cond_5
    move-object v0, p1

    .line 219
    move-object p1, p0

    .line 220
    move-object p0, v0

    .line 221
    move-object v0, v7

    .line 222
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 223
    .line 224
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 225
    .line 226
    .line 227
    move-result p1

    .line 228
    if-eqz p1, :cond_6

    .line 229
    .line 230
    iget-object p1, v6, LI9/d;->i:LK9/j;

    .line 231
    .line 232
    invoke-virtual {p1, p0, v3}, LK9/j;->d(LK9/h;Ljava/util/List;)V

    .line 233
    .line 234
    .line 235
    goto :goto_1

    .line 236
    :cond_6
    iget-object p1, v6, LI9/d;->i:LK9/j;

    .line 237
    .line 238
    invoke-virtual {p1, p0, v0}, LK9/j;->d(LK9/h;Ljava/util/List;)V

    .line 239
    .line 240
    .line 241
    :goto_1
    iget-object p0, v6, LI9/d;->g:Ljava/lang/String;

    .line 242
    .line 243
    invoke-virtual {v6, v2}, LI9/d;->D(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 244
    .line 245
    .line 246
    invoke-virtual {v6, v4}, LI9/d;->Y(Z)V

    .line 247
    .line 248
    .line 249
    goto :goto_2

    .line 250
    :cond_7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    iget-object p0, v6, LI9/d;->i:LK9/j;

    .line 258
    .line 259
    invoke-virtual {p0, p1, v3}, LK9/j;->d(LK9/h;Ljava/util/List;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v6, v4}, LI9/d;->Y(Z)V

    .line 263
    .line 264
    .line 265
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 266
    .line 267
    return-object p0
.end method

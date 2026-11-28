.class final Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getEntities(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Landroidx/lifecycle/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Landroidx/lifecycle/I<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1"
    f = "MediaApiRepositoryImpl.kt"
    l = {
        0x56d,
        0x57a,
        0x587,
        0x58a
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/lifecycle/I;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "",
        "<anonymous>",
        "(Landroidx/lifecycle/I;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $ids:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $queryParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $type:Ljava/lang/String;

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$ids:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$type:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$queryParams:Ljava/util/Map;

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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$ids:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$type:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$queryParams:Ljava/util/Map;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;-><init>(Ljava/util/List;Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Landroidx/lifecycle/I;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/I<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Landroidx/lifecycle/I;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->invoke(Landroidx/lifecycle/I;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v7, 0x0

    .line 11
    if-eqz v1, :cond_4

    .line 12
    .line 13
    if-eq v1, v2, :cond_3

    .line 14
    .line 15
    if-eq v1, v5, :cond_2

    .line 16
    .line 17
    if-eq v1, v4, :cond_1

    .line 18
    .line 19
    if-ne v1, v3, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$1:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Lp9/c;

    .line 28
    .line 29
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_9

    .line 33
    .line 34
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$1:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Lp9/c;

    .line 49
    .line 50
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    move-object p1, v1

    .line 54
    goto/16 :goto_7

    .line 55
    .line 56
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$2:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 59
    .line 60
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$1:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v2, Lp9/c;

    .line 63
    .line 64
    iget-object v5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v5, Landroidx/lifecycle/I;

    .line 67
    .line 68
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    goto/16 :goto_4

    .line 72
    .line 73
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$3:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 76
    .line 77
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$2:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v2, Lp9/c;

    .line 80
    .line 81
    iget-object v8, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$1:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v8, Ljava/util/List;

    .line 84
    .line 85
    iget-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v9, Landroidx/lifecycle/I;

    .line 88
    .line 89
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_1

    .line 93
    .line 94
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 98
    .line 99
    move-object v9, p1

    .line 100
    check-cast v9, Landroidx/lifecycle/I;

    .line 101
    .line 102
    new-instance v8, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$ids:Ljava/util/List;

    .line 108
    .line 109
    check-cast p1, Ljava/lang/Iterable;

    .line 110
    .line 111
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_5

    .line 120
    .line 121
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 132
    .line 133
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getCache$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->b()Lp9/c;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 142
    .line 143
    invoke-static {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 147
    .line 148
    .line 149
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$ids:Ljava/util/List;

    .line 150
    .line 151
    iget-object v10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$type:Ljava/lang/String;

    .line 152
    .line 153
    invoke-interface {p1, v10, v1}, Lp9/c;->d(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-static {v1}, LC9/G;->b(Ljava/util/List;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    if-eqz v1, :cond_a

    .line 162
    .line 163
    iget-object v10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 164
    .line 165
    invoke-static {v10}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 169
    .line 170
    .line 171
    move-result-object v10

    .line 172
    if-eqz v10, :cond_6

    .line 173
    .line 174
    array-length v10, v10

    .line 175
    new-instance v11, Ljava/lang/Integer;

    .line 176
    .line 177
    invoke-direct {v11, v10}, Ljava/lang/Integer;-><init>(I)V

    .line 178
    .line 179
    .line 180
    :cond_6
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 181
    .line 182
    .line 183
    move-result-object v10

    .line 184
    if-eqz v10, :cond_8

    .line 185
    .line 186
    array-length v10, v10

    .line 187
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 188
    .line 189
    .line 190
    move-result v11

    .line 191
    if-ne v10, v11, :cond_8

    .line 192
    .line 193
    iget-object v10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 194
    .line 195
    invoke-static {v10}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    iput-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 199
    .line 200
    iput-object v8, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$1:Ljava/lang/Object;

    .line 201
    .line 202
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$2:Ljava/lang/Object;

    .line 203
    .line 204
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$3:Ljava/lang/Object;

    .line 205
    .line 206
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->label:I

    .line 207
    .line 208
    invoke-interface {v9, v1, p0}, Landroidx/lifecycle/I;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    if-ne v2, v0, :cond_7

    .line 213
    .line 214
    goto/16 :goto_8

    .line 215
    .line 216
    :cond_7
    move-object v2, p1

    .line 217
    :goto_1
    invoke-interface {v8}, Ljava/util/List;->clear()V

    .line 218
    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_8
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    if-eqz v2, :cond_9

    .line 226
    .line 227
    array-length v10, v2

    .line 228
    move v11, v7

    .line 229
    :goto_2
    if-ge v11, v10, :cond_9

    .line 230
    .line 231
    aget-object v12, v2, v11

    .line 232
    .line 233
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v12

    .line 237
    invoke-static {v8}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 238
    .line 239
    .line 240
    move-result-object v13

    .line 241
    invoke-interface {v13, v12}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    add-int/lit8 v11, v11, 0x1

    .line 245
    .line 246
    goto :goto_2

    .line 247
    :cond_9
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 248
    .line 249
    invoke-static {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 254
    .line 255
    .line 256
    move-result v10

    .line 257
    new-instance v11, Ljava/lang/StringBuilder;

    .line 258
    .line 259
    const-string v12, "getEntities() missing "

    .line 260
    .line 261
    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    const-string v10, " ids"

    .line 268
    .line 269
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v10

    .line 276
    invoke-static {v2, v10}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    invoke-static {v2}, LNj/K;->c(I)V

    .line 281
    .line 282
    .line 283
    :cond_a
    move-object v2, p1

    .line 284
    :goto_3
    move-object p1, v8

    .line 285
    check-cast p1, Ljava/util/Collection;

    .line 286
    .line 287
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 288
    .line 289
    .line 290
    move-result p1

    .line 291
    if-nez p1, :cond_10

    .line 292
    .line 293
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 294
    .line 295
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getMediaApi(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lw9/a;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    iget-object v10, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$type:Ljava/lang/String;

    .line 300
    .line 301
    iget-object v11, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->$queryParams:Ljava/util/Map;

    .line 302
    .line 303
    iput-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 304
    .line 305
    iput-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$1:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$2:Ljava/lang/Object;

    .line 308
    .line 309
    iput-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$3:Ljava/lang/Object;

    .line 310
    .line 311
    iput v5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->label:I

    .line 312
    .line 313
    invoke-interface {p1, v10, v8, v11, p0}, Lw9/a;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    if-ne p1, v0, :cond_b

    .line 318
    .line 319
    goto :goto_8

    .line 320
    :cond_b
    move-object v5, v9

    .line 321
    :goto_4
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 322
    .line 323
    new-instance v8, Ljava/util/ArrayList;

    .line 324
    .line 325
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 326
    .line 327
    .line 328
    if-eqz p1, :cond_c

    .line 329
    .line 330
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 331
    .line 332
    .line 333
    move-result-object v9

    .line 334
    if-eqz v9, :cond_c

    .line 335
    .line 336
    array-length v10, v9

    .line 337
    move v11, v7

    .line 338
    :goto_5
    if-ge v11, v10, :cond_c

    .line 339
    .line 340
    aget-object v12, v9, v11

    .line 341
    .line 342
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    add-int/lit8 v11, v11, 0x1

    .line 346
    .line 347
    goto :goto_5

    .line 348
    :cond_c
    if-eqz v1, :cond_d

    .line 349
    .line 350
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    if-eqz v1, :cond_d

    .line 355
    .line 356
    array-length v9, v1

    .line 357
    move v10, v7

    .line 358
    :goto_6
    if-ge v10, v9, :cond_d

    .line 359
    .line 360
    aget-object v11, v1, v10

    .line 361
    .line 362
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    add-int/lit8 v10, v10, 0x1

    .line 366
    .line 367
    goto :goto_6

    .line 368
    :cond_d
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 369
    .line 370
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 371
    .line 372
    .line 373
    new-array v7, v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 374
    .line 375
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v7

    .line 379
    check-cast v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 380
    .line 381
    invoke-virtual {v1, v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 382
    .line 383
    .line 384
    iget-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 385
    .line 386
    invoke-static {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    iput-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 390
    .line 391
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$1:Ljava/lang/Object;

    .line 392
    .line 393
    iput-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$2:Ljava/lang/Object;

    .line 394
    .line 395
    iput v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->label:I

    .line 396
    .line 397
    invoke-interface {v5, v1, p0}, Landroidx/lifecycle/I;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    if-ne v1, v0, :cond_e

    .line 402
    .line 403
    goto :goto_8

    .line 404
    :cond_e
    :goto_7
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 405
    .line 406
    iput-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$0:Ljava/lang/Object;

    .line 407
    .line 408
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->L$1:Ljava/lang/Object;

    .line 409
    .line 410
    iput v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;->label:I

    .line 411
    .line 412
    invoke-static {v1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$trimCacheIfNeeded(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object p0

    .line 416
    if-ne p0, v0, :cond_f

    .line 417
    .line 418
    :goto_8
    return-object v0

    .line 419
    :cond_f
    move-object v0, p1

    .line 420
    move-object p0, v2

    .line 421
    :goto_9
    invoke-static {v0}, LC9/G;->s(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Ljava/util/ArrayList;

    .line 422
    .line 423
    .line 424
    move-result-object p1

    .line 425
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 426
    .line 427
    .line 428
    move-result-object p1

    .line 429
    :goto_a
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 430
    .line 431
    .line 432
    move-result v0

    .line 433
    if-eqz v0, :cond_10

    .line 434
    .line 435
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    check-cast v0, Lp9/a;

    .line 440
    .line 441
    invoke-interface {p0, v0}, Lp9/c;->a(Lp9/a;)V

    .line 442
    .line 443
    .line 444
    goto :goto_a

    .line 445
    :cond_10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 446
    .line 447
    return-object p0
.end method

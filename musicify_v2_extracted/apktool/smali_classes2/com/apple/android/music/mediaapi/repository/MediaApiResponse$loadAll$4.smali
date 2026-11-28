.class final Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->loadAll(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4"
    f = "MediaApiResponse.kt"
    l = {
        0xfd,
        0x104,
        0x109
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $completionCallback:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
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
.end field

.field final synthetic $scope:LNj/G;

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "LNj/G;",
            "Loi/p<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->$scope:LNj/G;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->$completionCallback:Loi/p;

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
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->$scope:LNj/G;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->$completionCallback:Loi/p;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->label:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v4, :cond_2

    .line 12
    .line 13
    if-eq v1, v3, :cond_1

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$2:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Ljava/lang/String;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$1:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lkotlin/jvm/internal/B;

    .line 37
    .line 38
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$0:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v6, Lkotlin/jvm/internal/D;

    .line 41
    .line 42
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$2:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, LPj/h;

    .line 49
    .line 50
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$1:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v6, Lkotlin/jvm/internal/B;

    .line 53
    .line 54
    iget-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$0:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v7, Lkotlin/jvm/internal/D;

    .line 57
    .line 58
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move-object p1, v7

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    new-instance p1, Lkotlin/jvm/internal/D;

    .line 67
    .line 68
    invoke-direct {p1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 69
    .line 70
    .line 71
    new-instance v1, Lkotlin/jvm/internal/B;

    .line 72
    .line 73
    invoke-direct {v1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 74
    .line 75
    .line 76
    :goto_0
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 77
    .line 78
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->hasAdditionalPages()Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    const/4 v7, 0x0

    .line 83
    if-eqz v6, :cond_8

    .line 84
    .line 85
    const/4 v6, 0x7

    .line 86
    invoke-static {v5, v6, v7}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    iget-object v8, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 91
    .line 92
    iget-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->$scope:LNj/G;

    .line 93
    .line 94
    new-instance v10, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;

    .line 95
    .line 96
    invoke-direct {v10, p1, v6, v1, v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4$1;-><init>(Lkotlin/jvm/internal/D;LPj/h;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V

    .line 97
    .line 98
    .line 99
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$0:Ljava/lang/Object;

    .line 100
    .line 101
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$1:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$2:Ljava/lang/Object;

    .line 104
    .line 105
    iput v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->label:I

    .line 106
    .line 107
    invoke-virtual {v8, v9, v10, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->loadNextPageAsync(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    if-ne v7, v0, :cond_4

    .line 112
    .line 113
    goto/16 :goto_3

    .line 114
    .line 115
    :cond_4
    move-object v11, v6

    .line 116
    move-object v6, v1

    .line 117
    move-object v1, v11

    .line 118
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$0:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$1:Ljava/lang/Object;

    .line 121
    .line 122
    const-string v7, "MediaApiResponse"

    .line 123
    .line 124
    iput-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$2:Ljava/lang/Object;

    .line 125
    .line 126
    iput v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->label:I

    .line 127
    .line 128
    invoke-interface {v1, p0}, LPj/v;->F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-ne v1, v0, :cond_5

    .line 133
    .line 134
    goto/16 :goto_3

    .line 135
    .line 136
    :cond_5
    move-object v11, v6

    .line 137
    move-object v6, p1

    .line 138
    move-object p1, v1

    .line 139
    move-object v1, v11

    .line 140
    :goto_2
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    if-eqz p1, :cond_6

    .line 150
    .line 151
    aget-object p1, p1, v5

    .line 152
    .line 153
    if-eqz p1, :cond_6

    .line 154
    .line 155
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    if-eqz p1, :cond_6

    .line 160
    .line 161
    iget-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 162
    .line 163
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getRelationshipName()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    invoke-interface {p1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 172
    .line 173
    if-eqz p1, :cond_6

    .line 174
    .line 175
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 179
    .line 180
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    if-eqz p1, :cond_7

    .line 185
    .line 186
    aget-object p1, p1, v5

    .line 187
    .line 188
    if-eqz p1, :cond_7

    .line 189
    .line 190
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    if-eqz p1, :cond_7

    .line 195
    .line 196
    iget-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 197
    .line 198
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getRelationshipName()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    invoke-interface {p1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 207
    .line 208
    if-eqz p1, :cond_7

    .line 209
    .line 210
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    if-eqz p1, :cond_7

    .line 215
    .line 216
    array-length p1, p1

    .line 217
    new-instance v7, Ljava/lang/Integer;

    .line 218
    .line 219
    invoke-direct {v7, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 220
    .line 221
    .line 222
    :cond_7
    move-object p1, v6

    .line 223
    goto/16 :goto_0

    .line 224
    .line 225
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->$completionCallback:Loi/p;

    .line 226
    .line 227
    iget-boolean v1, v1, Lkotlin/jvm/internal/B;->a:Z

    .line 228
    .line 229
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    iput-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$0:Ljava/lang/Object;

    .line 234
    .line 235
    iput-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$1:Ljava/lang/Object;

    .line 236
    .line 237
    iput-object v7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->L$2:Ljava/lang/Object;

    .line 238
    .line 239
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$loadAll$4;->label:I

    .line 240
    .line 241
    invoke-interface {p1, v1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    if-ne p0, v0, :cond_9

    .line 246
    .line 247
    :goto_3
    return-object v0

    .line 248
    :cond_9
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 249
    .line 250
    return-object p0
.end method

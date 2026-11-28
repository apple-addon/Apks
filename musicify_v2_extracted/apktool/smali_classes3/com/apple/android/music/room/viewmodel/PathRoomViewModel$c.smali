.class public final Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->load()Landroidx/lifecycle/H;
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
    c = "com.apple.android.music.room.viewmodel.PathRoomViewModel$load$2"
    f = "PathRoomViewModel.kt"
    l = {
        0x59
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/F;

.field public b:Lkotlin/jvm/internal/F;

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->d:Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;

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
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->d:Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;-><init>(Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->c:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->d:Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->b:Lkotlin/jvm/internal/F;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->a:Lkotlin/jvm/internal/F;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v2}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->getPath()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 39
    .line 40
    invoke-direct {v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 41
    .line 42
    .line 43
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;->FROM_PATH:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 44
    .line 45
    invoke-virtual {v4, v5, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withGroup(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 46
    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v2}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->getPathQueryParams()Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->a:Lkotlin/jvm/internal/F;

    .line 63
    .line 64
    iput-object p1, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->b:Lkotlin/jvm/internal/F;

    .line 65
    .line 66
    iput v3, p0, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel$c;->c:I

    .line 67
    .line 68
    invoke-interface {v1, v4, v5, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->getGroupResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-ne p0, v0, :cond_2

    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_2
    move-object v0, p1

    .line 76
    move-object p1, p0

    .line 77
    move-object p0, v0

    .line 78
    :goto_0
    iput-object p1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 79
    .line 80
    move-object p1, p0

    .line 81
    :cond_3
    new-instance p0, Lkotlin/jvm/internal/B;

    .line 82
    .line 83
    invoke-direct {p0}, Lkotlin/jvm/internal/B;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->getPathQueryParams()Ljava/util/Map;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const-string v1, "omit[resource]"

    .line 91
    .line 92
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    const/4 v1, 0x0

    .line 97
    if-nez v0, :cond_4

    .line 98
    .line 99
    iget-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 102
    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_5

    .line 110
    .line 111
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 116
    .line 117
    if-eqz v0, :cond_5

    .line 118
    .line 119
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    if-eqz v0, :cond_5

    .line 124
    .line 125
    const-string v4, "contents"

    .line 126
    .line 127
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 132
    .line 133
    if-eqz v0, :cond_5

    .line 134
    .line 135
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    if-eqz v0, :cond_5

    .line 140
    .line 141
    iput-boolean v3, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 142
    .line 143
    invoke-static {v2}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->access$getMSeeAllResult(Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    new-instance v4, Lcom/apple/android/music/common/T0;

    .line 148
    .line 149
    sget-object v5, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 150
    .line 151
    invoke-direct {v4, v5, v0, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v3, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_4
    iget-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 161
    .line 162
    if-eqz v0, :cond_5

    .line 163
    .line 164
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    if-eqz v0, :cond_5

    .line 169
    .line 170
    iput-boolean v3, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 171
    .line 172
    invoke-static {v2}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->access$getMSeeAllResult(Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    new-instance v4, Lcom/apple/android/music/common/T0;

    .line 177
    .line 178
    sget-object v5, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 179
    .line 180
    invoke-direct {v4, v5, v0, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v3, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    :cond_5
    :goto_1
    iget-boolean p0, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 187
    .line 188
    if-nez p0, :cond_7

    .line 189
    .line 190
    new-instance p0, Ljava/lang/Exception;

    .line 191
    .line 192
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 195
    .line 196
    if-eqz p1, :cond_6

    .line 197
    .line 198
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    goto :goto_2

    .line 203
    :cond_6
    move-object p1, v1

    .line 204
    :goto_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    const-string v3, "Unable to find array of entities in the response: "

    .line 207
    .line 208
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    invoke-static {v2}, Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;->access$getMSeeAllResult(Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 232
    .line 233
    sget-object v2, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 234
    .line 235
    invoke-direct {v0, v2, v1, p0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    :cond_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 242
    .line 243
    return-object p0
.end method

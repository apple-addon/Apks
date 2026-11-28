.class public final Lcom/apple/android/music/profiles/CuratorViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/CuratorViewModel;->getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V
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
    c = "com.apple.android.music.profiles.CuratorViewModel$getPageResponse$2"
    f = "CuratorViewModel.kt"
    l = {
        0x40,
        0x62
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/profiles/CuratorViewModel;

.field public final synthetic e:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/CuratorViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/profiles/CuratorViewModel;",
            "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/profiles/CuratorViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->d:Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->e:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance v0, Lcom/apple/android/music/profiles/CuratorViewModel$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->d:Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->e:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/profiles/CuratorViewModel$d;-><init>(Lcom/apple/android/music/profiles/CuratorViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->c:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/profiles/CuratorViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/CuratorViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->d:Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v3, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_3

    .line 20
    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 30
    .line 31
    iget-object v6, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v6, LNj/G;

    .line 34
    .line 35
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->c:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v6, p1

    .line 45
    check-cast v6, LNj/G;

    .line 46
    .line 47
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v2}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-nez p1, :cond_5

    .line 58
    .line 59
    iput-object v6, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->c:Ljava/lang/Object;

    .line 60
    .line 61
    iput-object v1, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 62
    .line 63
    iput v5, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->b:I

    .line 64
    .line 65
    invoke-static {v2, p0}, Lcom/apple/android/music/profiles/CuratorViewModel;->access$getCuratorIDFromLibrary(Lcom/apple/android/music/profiles/CuratorViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v0, :cond_3

    .line 70
    .line 71
    goto/16 :goto_2

    .line 72
    .line 73
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 74
    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    invoke-virtual {v2, p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setId(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_4
    new-instance p0, Ljava/lang/Exception;

    .line 82
    .line 83
    invoke-virtual {v2}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPersistentId()Ljava/lang/Long;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    new-instance v0, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v1, "Unable to get Curator Id from persistentID "

    .line 90
    .line 91
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string p1, " "

    .line 98
    .line 99
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    new-instance p1, Lcom/apple/android/music/profiles/W$a;

    .line 110
    .line 111
    invoke-direct {p1, v4}, Lcom/apple/android/music/profiles/W$a;-><init>(Ljava/util/List;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setUiState(Lcom/apple/android/music/profiles/W;)V

    .line 115
    .line 116
    .line 117
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 118
    .line 119
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 120
    .line 121
    invoke-direct {p1, v0, v4, p0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getMGenericProfileResult()Landroidx/lifecycle/MediatorLiveData;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0

    .line 134
    :cond_5
    :goto_1
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Curator;

    .line 135
    .line 136
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/Curator;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    invoke-virtual {p1, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    sget-object v7, Lcom/apple/android/music/mediaapi/models/Type;->CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 147
    .line 148
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-virtual {p1, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    new-instance v7, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 156
    .line 157
    invoke-direct {v7}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v7, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-static {v2}, Lcom/apple/android/music/profiles/CuratorViewModel;->access$getParams$p(Lcom/apple/android/music/profiles/CuratorViewModel;)Ljava/util/Map;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-virtual {p1, v7}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    new-instance v7, Ljava/lang/Integer;

    .line 173
    .line 174
    invoke-direct {v7, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 175
    .line 176
    .line 177
    invoke-static {v7}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-virtual {p1, v7}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    new-instance v8, Ljava/lang/Integer;

    .line 186
    .line 187
    invoke-direct {v8, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 188
    .line 189
    .line 190
    new-instance v5, Ljava/lang/Integer;

    .line 191
    .line 192
    invoke-direct {v5, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 193
    .line 194
    .line 195
    new-instance v9, Ljava/lang/Integer;

    .line 196
    .line 197
    const/16 v10, 0x8

    .line 198
    .line 199
    invoke-direct {v9, v10}, Ljava/lang/Integer;-><init>(I)V

    .line 200
    .line 201
    .line 202
    filled-new-array {v8, v5, v9}, [Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    invoke-static {v5}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    invoke-virtual {v7, v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-interface {v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    new-instance v1, Lcom/apple/android/music/profiles/CuratorViewModel$d$a;

    .line 222
    .line 223
    iget-object v5, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->e:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 224
    .line 225
    invoke-direct {v1, v2, v5, v6}, Lcom/apple/android/music/profiles/CuratorViewModel$d$a;-><init>(Lcom/apple/android/music/profiles/CuratorViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;LNj/G;)V

    .line 226
    .line 227
    .line 228
    iput-object v4, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->c:Ljava/lang/Object;

    .line 229
    .line 230
    iput-object v4, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 231
    .line 232
    iput v3, p0, Lcom/apple/android/music/profiles/CuratorViewModel$d;->b:I

    .line 233
    .line 234
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    if-ne p0, v0, :cond_6

    .line 239
    .line 240
    :goto_2
    return-object v0

    .line 241
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 242
    .line 243
    return-object p0
.end method

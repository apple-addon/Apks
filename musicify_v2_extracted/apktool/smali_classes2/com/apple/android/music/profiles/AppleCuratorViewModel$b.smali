.class public final Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/AppleCuratorViewModel;->getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V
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
    c = "com.apple.android.music.profiles.AppleCuratorViewModel$getPageResponse$2"
    f = "AppleCuratorViewModel.kt"
    l = {
        0x37
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/profiles/AppleCuratorViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/profiles/AppleCuratorViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/profiles/AppleCuratorViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->d:Lcom/apple/android/music/profiles/AppleCuratorViewModel;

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
    new-instance v0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->d:Lcom/apple/android/music/profiles/AppleCuratorViewModel;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/profiles/AppleCuratorViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->a:I

    .line 4
    .line 5
    const-string v2, "grouping"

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
    iget-object v0, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, LNj/G;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LNj/G;

    .line 34
    .line 35
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 36
    .line 37
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 38
    .line 39
    .line 40
    sget-object v4, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;->APPLE_CURATOR_ID:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 41
    .line 42
    iget-object v5, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->c:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v1, v4, v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withGroup(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 45
    .line 46
    .line 47
    new-instance v4, Lkotlin/Pair;

    .line 48
    .line 49
    const-string v5, "include"

    .line 50
    .line 51
    invoke-direct {v4, v5, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v4}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-static {v4}, LX8/r;->a(Ljava/util/Map;)Ljava/util/HashMap;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    sget-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 63
    .line 64
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iput-object p1, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->b:Ljava/lang/Object;

    .line 73
    .line 74
    iput v3, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->a:I

    .line 75
    .line 76
    invoke-interface {v5, v1, v4, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->getGroupResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-ne v1, v0, :cond_2

    .line 81
    .line 82
    return-object v0

    .line 83
    :cond_2
    move-object v0, p1

    .line 84
    move-object p1, v1

    .line 85
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 86
    .line 87
    const/4 v1, 0x0

    .line 88
    if-eqz p1, :cond_3

    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_3

    .line 95
    .line 96
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 101
    .line 102
    move-object v8, p1

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    move-object v8, v1

    .line 105
    :goto_1
    if-eqz v8, :cond_4

    .line 106
    .line 107
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    if-eqz p1, :cond_4

    .line 112
    .line 113
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 118
    .line 119
    if-eqz p1, :cond_4

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    if-eqz p1, :cond_4

    .line 126
    .line 127
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_4
    move-object p1, v1

    .line 135
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/profiles/AppleCuratorViewModel$b;->d:Lcom/apple/android/music/profiles/AppleCuratorViewModel;

    .line 136
    .line 137
    if-eqz v8, :cond_7

    .line 138
    .line 139
    if-eqz p1, :cond_7

    .line 140
    .line 141
    invoke-virtual {p0, v8}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    if-eqz v2, :cond_5

    .line 149
    .line 150
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    :cond_5
    invoke-virtual {p0, v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setUrl(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    sget-object v1, Lcom/apple/android/music/profiles/a;->a:Lcom/apple/android/music/profiles/a;

    .line 158
    .line 159
    invoke-virtual {v1, p1}, Lcom/apple/android/music/profiles/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-virtual {p0, v8}, Lcom/apple/android/music/profiles/AppleCuratorViewModel;->createProfileHeaderData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    invoke-static {p1}, Lcom/apple/android/music/profiles/a;->a(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    const-string p1, "<this>"

    .line 172
    .line 173
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    new-instance v3, Lcom/apple/android/music/profiles/W$d;

    .line 177
    .line 178
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getShortName()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    if-nez p1, :cond_6

    .line 187
    .line 188
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    :cond_6
    move-object v5, p1

    .line 193
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/profiles/W$d;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/profiles/d0;Ljava/util/List;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0, v3}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setUiState(Lcom/apple/android/music/profiles/W;)V

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_7
    new-instance p1, LK/V0;

    .line 201
    .line 202
    const/4 v2, 0x3

    .line 203
    invoke-direct {p1, v2}, LK/V0;-><init>(I)V

    .line 204
    .line 205
    .line 206
    invoke-static {v0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 207
    .line 208
    .line 209
    new-instance p1, Lcom/apple/android/music/profiles/W$a;

    .line 210
    .line 211
    invoke-direct {p1, v1}, Lcom/apple/android/music/profiles/W$a;-><init>(Ljava/util/List;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setUiState(Lcom/apple/android/music/profiles/W;)V

    .line 215
    .line 216
    .line 217
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    return-object p0
.end method

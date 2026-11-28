.class public final Lcom/apple/android/music/profiles/CuratorViewModel;
.super Lcom/apple/android/music/profiles/GenericProfileViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010%\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0010\u0010\u000c\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@\u00a2\u0006\u0004\u0008\u000f\u0010\rJ\"\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014\u00a2\u0006\u0004\u0008\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)\u00a8\u0006*"
    }
    d2 = {
        "Lcom/apple/android/music/profiles/CuratorViewModel;",
        "Lcom/apple/android/music/profiles/GenericProfileViewModel;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V",
        "",
        "fetchAppleCuratorGrouping",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "getCuratorIDFromLibrary",
        "LM6/d;",
        "itemInfo",
        "",
        "withQueryResults",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "queryLibraryEntityMetadata",
        "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;",
        "requestProfileType",
        "getPageResponse",
        "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "Lcom/apple/android/music/profiles/d0;",
        "createProfileHeaderData",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;",
        "",
        "Lcom/apple/android/music/profiles/o0;",
        "extractShelves",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;",
        "LNj/r0;",
        "curatorPageRequestJob",
        "LNj/r0;",
        "",
        "params",
        "Ljava/util/Map;",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private curatorPageRequestJob:LNj/r0;

.field private final params:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 1

    .line 1
    const-string v0, "activityLevelAttributesReaderInterface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerLevelAttributesReaderInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notifyActivityOfChanges"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/GenericProfileViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 17
    .line 18
    .line 19
    new-instance p1, Lkotlin/Pair;

    .line 20
    .line 21
    const-string p2, "extend"

    .line 22
    .line 23
    const-string p3, "editorialArtwork"

    .line 24
    .line 25
    invoke-direct {p1, p2, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance p2, Lkotlin/Pair;

    .line 29
    .line 30
    const-string p3, "include"

    .line 31
    .line 32
    const-string p4, "playlists"

    .line 33
    .line 34
    invoke-direct {p2, p3, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance p3, Lkotlin/Pair;

    .line 38
    .line 39
    const-string p4, "relate[playlists]"

    .line 40
    .line 41
    const-string v0, "curator"

    .line 42
    .line 43
    invoke-direct {p3, p4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    filled-new-array {p1, p2, p3}, [Lkotlin/Pair;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, Lcom/apple/android/music/profiles/CuratorViewModel;->params:Ljava/util/Map;

    .line 55
    .line 56
    return-void
.end method

.method public static final synthetic access$fetchAppleCuratorGrouping(Lcom/apple/android/music/profiles/CuratorViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/CuratorViewModel;->fetchAppleCuratorGrouping(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getCuratorIDFromLibrary(Lcom/apple/android/music/profiles/CuratorViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/CuratorViewModel;->getCuratorIDFromLibrary(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getParams$p(Lcom/apple/android/music/profiles/CuratorViewModel;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/CuratorViewModel;->params:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$queryLibraryEntityMetadata(Lcom/apple/android/music/profiles/CuratorViewModel;LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/CuratorViewModel;->queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final fetchAppleCuratorGrouping(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/profiles/CuratorViewModel$a;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;->e:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;->e:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/profiles/CuratorViewModel$a;-><init>(Lcom/apple/android/music/profiles/CuratorViewModel;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;->c:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;->e:I

    .line 34
    .line 35
    const-string v5, "grouping"

    .line 36
    .line 37
    const/4 v6, 0x1

    .line 38
    const/4 v7, 0x0

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    if-ne v4, v6, :cond_1

    .line 42
    .line 43
    iget-object v0, v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;->b:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v2, v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;->a:Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 46
    .line 47
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    move-object v10, v2

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-nez v1, :cond_3

    .line 68
    .line 69
    new-instance v1, Lcom/apple/android/music/profiles/W$a;

    .line 70
    .line 71
    invoke-direct {v1, v7}, Lcom/apple/android/music/profiles/W$a;-><init>(Ljava/util/List;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setUiState(Lcom/apple/android/music/profiles/W;)V

    .line 75
    .line 76
    .line 77
    new-instance v1, Lcom/apple/android/music/common/T0;

    .line 78
    .line 79
    sget-object v2, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 80
    .line 81
    invoke-direct {v1, v2, v7, v7}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getMGenericProfileResult()Landroidx/lifecycle/MediatorLiveData;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object v0

    .line 94
    :cond_3
    new-instance v4, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 95
    .line 96
    invoke-direct {v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 97
    .line 98
    .line 99
    sget-object v8, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;->APPLE_CURATOR_ID:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 100
    .line 101
    invoke-virtual {v4, v8, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withGroup(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    new-instance v8, Lkotlin/Pair;

    .line 106
    .line 107
    const-string v9, "include"

    .line 108
    .line 109
    invoke-direct {v8, v9, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v8}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    invoke-static {v8}, LX8/r;->a(Ljava/util/Map;)Ljava/util/HashMap;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    sget-object v9, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 121
    .line 122
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    iput-object v0, v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;->a:Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 131
    .line 132
    iput-object v1, v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;->b:Ljava/lang/String;

    .line 133
    .line 134
    iput v6, v2, Lcom/apple/android/music/profiles/CuratorViewModel$a;->e:I

    .line 135
    .line 136
    invoke-interface {v9, v4, v8, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->getGroupResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    if-ne v2, v3, :cond_4

    .line 141
    .line 142
    return-object v3

    .line 143
    :cond_4
    move-object v10, v0

    .line 144
    move-object v0, v1

    .line 145
    move-object v1, v2

    .line 146
    :goto_1
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 147
    .line 148
    if-eqz v1, :cond_5

    .line 149
    .line 150
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    if-eqz v1, :cond_5

    .line 155
    .line 156
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_5
    move-object v1, v7

    .line 164
    :goto_2
    if-eqz v1, :cond_6

    .line 165
    .line 166
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    if-eqz v2, :cond_6

    .line 171
    .line 172
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 177
    .line 178
    if-eqz v2, :cond_6

    .line 179
    .line 180
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    if-eqz v2, :cond_6

    .line 185
    .line 186
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_6
    move-object v2, v7

    .line 194
    :goto_3
    if-eqz v1, :cond_9

    .line 195
    .line 196
    if-eqz v2, :cond_9

    .line 197
    .line 198
    invoke-virtual {v10, v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v10}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    if-eqz v0, :cond_7

    .line 206
    .line 207
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    goto :goto_4

    .line 212
    :cond_7
    move-object v0, v7

    .line 213
    :goto_4
    invoke-virtual {v10, v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setUrl(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    sget-object v0, Lcom/apple/android/music/profiles/a;->a:Lcom/apple/android/music/profiles/a;

    .line 217
    .line 218
    invoke-virtual {v0, v2}, Lcom/apple/android/music/profiles/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    new-instance v8, Lcom/apple/android/music/profiles/CuratorViewModel$b;

    .line 223
    .line 224
    const-string v13, "isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z"

    .line 225
    .line 226
    const/4 v14, 0x0

    .line 227
    const/4 v9, 0x1

    .line 228
    const-class v11, Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 229
    .line 230
    const-string v12, "isHeroImageDark"

    .line 231
    .line 232
    invoke-direct/range {v8 .. v14}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 233
    .line 234
    .line 235
    invoke-static {v1, v8}, Lcom/apple/android/music/profiles/a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)Lcom/apple/android/music/profiles/d0;

    .line 236
    .line 237
    .line 238
    move-result-object v14

    .line 239
    invoke-static {v0}, Lcom/apple/android/music/profiles/a;->a(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 240
    .line 241
    .line 242
    move-result-object v15

    .line 243
    new-instance v11, Lcom/apple/android/music/profiles/W$d;

    .line 244
    .line 245
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v12

    .line 249
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getShortName()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    if-nez v0, :cond_8

    .line 254
    .line 255
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    :cond_8
    move-object v13, v0

    .line 260
    move-object/from16 v16, v1

    .line 261
    .line 262
    invoke-direct/range {v11 .. v16}, Lcom/apple/android/music/profiles/W$d;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/profiles/d0;Ljava/util/List;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 263
    .line 264
    .line 265
    move-object/from16 v1, v16

    .line 266
    .line 267
    invoke-virtual {v10, v11}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setUiState(Lcom/apple/android/music/profiles/W;)V

    .line 268
    .line 269
    .line 270
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 271
    .line 272
    sget-object v2, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 273
    .line 274
    invoke-direct {v0, v2, v1, v7}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v10}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getMGenericProfileResult()Landroidx/lifecycle/MediatorLiveData;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    goto :goto_5

    .line 285
    :cond_9
    new-instance v1, Lbb/b;

    .line 286
    .line 287
    const/4 v2, 0x2

    .line 288
    invoke-direct {v1, v0, v2}, Lbb/b;-><init>(Ljava/lang/Object;I)V

    .line 289
    .line 290
    .line 291
    invoke-static {v10, v1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 292
    .line 293
    .line 294
    new-instance v0, Lcom/apple/android/music/profiles/W$a;

    .line 295
    .line 296
    invoke-direct {v0, v7}, Lcom/apple/android/music/profiles/W$a;-><init>(Ljava/util/List;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v10, v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setUiState(Lcom/apple/android/music/profiles/W;)V

    .line 300
    .line 301
    .line 302
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 303
    .line 304
    return-object v0
.end method

.method private static final fetchAppleCuratorGrouping$lambda$2(Ljava/util/List;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const-string v0, "CuratorViewModel fallback: Successfully loaded "

    .line 6
    .line 7
    const-string v1, " shelves via apple-curator grouping"

    .line 8
    .line 9
    invoke-static {p0, v0, v1}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static final fetchAppleCuratorGrouping$lambda$3(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "CuratorViewModel fallback: Failed to get curator or grouping data for id="

    .line 2
    .line 3
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic g(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/profiles/CuratorViewModel;->fetchAppleCuratorGrouping$lambda$3(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getCuratorIDFromLibrary(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/profiles/CuratorViewModel$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/profiles/CuratorViewModel$c;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/profiles/CuratorViewModel$c;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/profiles/CuratorViewModel$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles/CuratorViewModel$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/profiles/CuratorViewModel$c;-><init>(Lcom/apple/android/music/profiles/CuratorViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/profiles/CuratorViewModel$c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/profiles/CuratorViewModel$c;->d:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/profiles/CuratorViewModel$c;->a:Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPersistentId()Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_d

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 62
    .line 63
    .line 64
    move-result-wide v6

    .line 65
    const-wide/16 v8, 0x0

    .line 66
    .line 67
    cmp-long v2, v6, v8

    .line 68
    .line 69
    if-lez v2, :cond_3

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    move-object p1, v5

    .line 73
    :goto_1
    if-eqz p1, :cond_d

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 76
    .line 77
    .line 78
    move-result-wide v6

    .line 79
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Curator;

    .line 80
    .line 81
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/Curator;-><init>()V

    .line 82
    .line 83
    .line 84
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->CURATORS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v6, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 94
    .line 95
    .line 96
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    if-eqz v2, :cond_4

    .line 101
    .line 102
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 103
    .line 104
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    goto :goto_2

    .line 109
    :cond_4
    move v2, v3

    .line 110
    :goto_2
    if-eqz v2, :cond_d

    .line 111
    .line 112
    invoke-static {p1}, LC9/G;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-eqz p1, :cond_d

    .line 117
    .line 118
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, LM6/d;

    .line 123
    .line 124
    if-nez p1, :cond_5

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_5
    iput-object p0, v0, Lcom/apple/android/music/profiles/CuratorViewModel$c;->a:Lcom/apple/android/music/profiles/CuratorViewModel;

    .line 128
    .line 129
    iput v4, v0, Lcom/apple/android/music/profiles/CuratorViewModel$c;->d:I

    .line 130
    .line 131
    invoke-direct {p0, p1, v3, v0}, Lcom/apple/android/music/profiles/CuratorViewModel;->queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    if-ne p1, v1, :cond_6

    .line 136
    .line 137
    return-object v1

    .line 138
    :cond_6
    :goto_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 139
    .line 140
    if-eqz p1, :cond_7

    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    goto :goto_4

    .line 147
    :cond_7
    move-object v0, v5

    .line 148
    :goto_4
    if-eqz v0, :cond_9

    .line 149
    .line 150
    array-length v0, v0

    .line 151
    if-nez v0, :cond_8

    .line 152
    .line 153
    move v0, v4

    .line 154
    goto :goto_5

    .line 155
    :cond_8
    move v0, v3

    .line 156
    :goto_5
    if-eqz v0, :cond_a

    .line 157
    .line 158
    :cond_9
    move v3, v4

    .line 159
    :cond_a
    const-string v0, "<this>"

    .line 160
    .line 161
    if-nez v3, :cond_c

    .line 162
    .line 163
    if-eqz p1, :cond_b

    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    if-eqz p1, :cond_b

    .line 170
    .line 171
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 176
    .line 177
    if-eqz p1, :cond_b

    .line 178
    .line 179
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    :cond_b
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    return-object v5

    .line 187
    :cond_c
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    :cond_d
    :goto_6
    return-object v5
.end method

.method private static final getCuratorIDFromLibrary$lambda$5(Lcom/apple/android/music/profiles/CuratorViewModel;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPersistentId()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "getCuratorID() from persistentId "

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static final getCuratorIDFromLibrary$lambda$8(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "curatorId got from ML "

    .line 2
    .line 3
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final getCuratorIDFromLibrary$lambda$9()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "getCuratorId() ERROR MediaLibrary could not find the correct id"

    .line 2
    .line 3
    return-object v0
.end method

.method private final queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/profiles/CuratorViewModel$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/profiles/CuratorViewModel$e;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/profiles/CuratorViewModel$e;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/profiles/CuratorViewModel$e;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles/CuratorViewModel$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/profiles/CuratorViewModel$e;-><init>(Lcom/apple/android/music/profiles/CuratorViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/profiles/CuratorViewModel$e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/profiles/CuratorViewModel$e;->d:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v3, :cond_1

    .line 36
    .line 37
    iget-boolean p2, v0, Lcom/apple/android/music/profiles/CuratorViewModel$e;->a:Z

    .line 38
    .line 39
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    if-nez p0, :cond_3

    .line 59
    .line 60
    return-object v2

    .line 61
    :cond_3
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 62
    .line 63
    invoke-virtual {p0, p1, v2}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    iput-boolean p2, v0, Lcom/apple/android/music/profiles/CuratorViewModel$e;->a:Z

    .line 68
    .line 69
    iput v3, v0, Lcom/apple/android/music/profiles/CuratorViewModel$e;->d:I

    .line 70
    .line 71
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-ne p0, p3, :cond_4

    .line 76
    .line 77
    return-object p3

    .line 78
    :cond_4
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 79
    .line 80
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    check-cast p0, Lcom/apple/android/medialibrary/results/l;

    .line 84
    .line 85
    const/4 p1, 0x4

    .line 86
    invoke-static {p0, p2, v2, p1}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0
.end method

.method private static final queryLibraryEntityMetadata$lambda$10(LM6/d;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "queryLibraryEntityMetadata() itemInfo: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public createProfileHeaderData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;
    .locals 14

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_COVER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {p1, v0, v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    move-object v9, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v9, v3

    .line 24
    :goto_0
    const/4 v4, 0x1

    .line 25
    if-eqz v9, :cond_2

    .line 26
    .line 27
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-nez v5, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v5, v1

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    :goto_1
    move v5, v4

    .line 37
    :goto_2
    xor-int/lit8 v11, v5, 0x1

    .line 38
    .line 39
    new-instance v5, Lcom/apple/android/music/profiles/d0;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    if-eqz v4, :cond_3

    .line 50
    .line 51
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    move-object v7, v4

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    move-object v7, v3

    .line 58
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    if-eqz v4, :cond_4

    .line 63
    .line 64
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    if-eqz v4, :cond_4

    .line 69
    .line 70
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    move-object v8, v4

    .line 75
    goto :goto_4

    .line 76
    :cond_4
    move-object v8, v3

    .line 77
    :goto_4
    if-eqz v0, :cond_5

    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    move-object v10, v4

    .line 84
    goto :goto_5

    .line 85
    :cond_5
    move-object v10, v3

    .line 86
    :goto_5
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->BRAND_LOGO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 87
    .line 88
    invoke-static {p1, v4, v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v12

    .line 92
    invoke-virtual {p0, v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z

    .line 93
    .line 94
    .line 95
    move-result v13

    .line 96
    invoke-direct/range {v5 .. v13}, Lcom/apple/android/music/profiles/d0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V

    .line 97
    .line 98
    .line 99
    return-object v5
.end method

.method public extractShelves(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/profiles/o0;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "entity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-static {p0}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    check-cast p0, Ljava/lang/Iterable;

    .line 42
    .line 43
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 49
    .line 50
    :goto_0
    check-cast p0, Ljava/lang/Iterable;

    .line 51
    .line 52
    new-instance v0, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_a

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    move-object v3, v1

    .line 72
    check-cast v3, Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const/4 v2, 0x0

    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    move-object v1, v2

    .line 89
    :goto_2
    if-eqz v1, :cond_4

    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    if-eqz v4, :cond_4

    .line 96
    .line 97
    invoke-static {v4}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    move-object v5, v4

    .line 102
    goto :goto_3

    .line 103
    :cond_4
    move-object v5, v2

    .line 104
    :goto_3
    move-object v4, v5

    .line 105
    check-cast v4, Ljava/util/Collection;

    .line 106
    .line 107
    if-eqz v4, :cond_9

    .line 108
    .line 109
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_5

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    const-string v6, "latest-releases"

    .line 121
    .line 122
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    if-eqz v7, :cond_6

    .line 127
    .line 128
    sget-object v7, LW8/c;->a:LW8/c;

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_6
    sget-object v7, LW8/c;->b:LW8/c;

    .line 132
    .line 133
    :goto_4
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    if-eqz v6, :cond_7

    .line 138
    .line 139
    const/4 v6, 0x3

    .line 140
    goto :goto_5

    .line 141
    :cond_7
    const/4 v6, 0x2

    .line 142
    :goto_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    if-eqz v8, :cond_8

    .line 147
    .line 148
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplayStyle()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    :cond_8
    const-string v8, "expanded"

    .line 153
    .line 154
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v10

    .line 158
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    invoke-static {v1}, Lcom/apple/android/music/utils/q0;->a(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    new-instance v2, Lcom/apple/android/music/profiles/o0;

    .line 167
    .line 168
    const/16 v11, 0x36a0

    .line 169
    .line 170
    move-object v12, v7

    .line 171
    move v7, v6

    .line 172
    move-object v6, v12

    .line 173
    invoke-direct/range {v2 .. v11}, Lcom/apple/android/music/profiles/o0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LW8/c;ILjava/lang/String;Ljava/lang/Integer;ZI)V

    .line 174
    .line 175
    .line 176
    :cond_9
    :goto_6
    if-eqz v2, :cond_2

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_a
    return-object v0
.end method

.method public getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V
    .locals 4

    .line 1
    const-string v0, "requestProfileType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/profiles/CuratorViewModel;->curatorPageRequestJob:LNj/r0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 25
    .line 26
    sget-object v2, LXj/b;->b:LXj/b;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getGenericProfileErrorHandler()LNj/D;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    new-instance v3, Lcom/apple/android/music/profiles/CuratorViewModel$d;

    .line 37
    .line 38
    invoke-direct {v3, p0, p1, v1}, Lcom/apple/android/music/profiles/CuratorViewModel$d;-><init>(Lcom/apple/android/music/profiles/CuratorViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    const/4 p1, 0x2

    .line 42
    invoke-static {v0, v2, v1, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lcom/apple/android/music/profiles/CuratorViewModel;->curatorPageRequestJob:LNj/r0;

    .line 47
    .line 48
    return-void
.end method

.class public final Lcom/apple/android/music/listennow/ListenNowRoomViewModel;
.super Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/listennow/ListenNowRoomViewModel$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel<",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 !2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000c\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001d\u0010\u000e\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\nH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R)\u0010\u001c\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\u00178BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\"\u0010\u001f\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n0\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 \u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/android/music/listennow/ListenNowRoomViewModel;",
        "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "onCleared",
        "()V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "getLiveResult",
        "()Landroidx/lifecycle/H;",
        "load",
        "notifyRecommendationRelationshipsUpdated",
        "",
        "requestForceRefresh",
        "Ljava/lang/Boolean;",
        "getRequestForceRefresh",
        "()Ljava/lang/Boolean;",
        "setRequestForceRefresh",
        "(Ljava/lang/Boolean;)V",
        "Landroidx/lifecycle/MediatorLiveData;",
        "mSeeAllRecommendationResult$delegate",
        "Lai/k;",
        "getMSeeAllRecommendationResult",
        "()Landroidx/lifecycle/MediatorLiveData;",
        "mSeeAllRecommendationResult",
        "",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "mSeeAllRecommendationsSources",
        "Ljava/util/Set;",
        "Companion",
        "a",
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

.field public static final Companion:Lcom/apple/android/music/listennow/ListenNowRoomViewModel$a;

.field private static final TAG:Ljava/lang/String; = "ListenNowRoomViewModel"


# instance fields
.field private final mSeeAllRecommendationResult$delegate:Lai/k;

.field private final mSeeAllRecommendationsSources:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;"
        }
    .end annotation
.end field

.field private requestForceRefresh:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->Companion:Lcom/apple/android/music/listennow/ListenNowRoomViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LF7/a;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-direct {p1, v0}, LF7/a;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->mSeeAllRecommendationResult$delegate:Lai/k;

    .line 20
    .line 21
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->mSeeAllRecommendationsSources:Ljava/util/Set;

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic b()Landroidx/lifecycle/MediatorLiveData;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->mSeeAllRecommendationResult_delegate$lambda$0()Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c(Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Landroidx/lifecycle/H;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->load$lambda$6(Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Landroidx/lifecycle/H;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MediatorLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->mSeeAllRecommendationResult$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/lifecycle/MediatorLiveData;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final load$lambda$6(Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Landroidx/lifecycle/H;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lkotlin/Unit;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v0

    .line 18
    :goto_0
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object v1, v0

    .line 26
    :goto_1
    if-eqz v1, :cond_2

    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    new-instance v3, Lcom/apple/android/music/common/T0;

    .line 33
    .line 34
    sget-object v4, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 35
    .line 36
    invoke-direct {v3, v4, v1, v0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto/16 :goto_a

    .line 43
    .line 44
    :cond_2
    new-instance v1, Ljava/lang/Exception;

    .line 45
    .line 46
    if-eqz p2, :cond_3

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    goto :goto_2

    .line 53
    :cond_3
    move-object v2, v0

    .line 54
    :goto_2
    if-eqz p2, :cond_4

    .line 55
    .line 56
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Error;

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    move-object v3, v0

    .line 70
    :goto_3
    new-instance v4, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string v5, "Unable to find a single Recommendation in the response: "

    .line 73
    .line 74
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, "   Error: "

    .line 81
    .line 82
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    if-eqz p2, :cond_a

    .line 99
    .line 100
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    if-eqz v2, :cond_a

    .line 105
    .line 106
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Error;

    .line 111
    .line 112
    if-eqz v2, :cond_a

    .line 113
    .line 114
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    if-nez v2, :cond_5

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_5
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    const/16 v4, 0x1f4

    .line 126
    .line 127
    if-eq v3, v4, :cond_9

    .line 128
    .line 129
    :goto_4
    if-nez v2, :cond_6

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_6
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    const/16 v4, 0x198

    .line 137
    .line 138
    if-eq v3, v4, :cond_9

    .line 139
    .line 140
    :goto_5
    if-nez v2, :cond_7

    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_7
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    const/16 v3, 0x1f8

    .line 148
    .line 149
    if-ne v2, v3, :cond_8

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_8
    :goto_6
    sget-object v2, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 153
    .line 154
    goto :goto_8

    .line 155
    :cond_9
    :goto_7
    sget-object v2, Lcom/apple/android/music/common/U0;->FAIL_RETRY_SUGGESTED:Lcom/apple/android/music/common/U0;

    .line 156
    .line 157
    :goto_8
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    new-instance v4, Lcom/apple/android/music/common/T0;

    .line 162
    .line 163
    invoke-direct {v4, v2, v0, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v3, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    goto :goto_a

    .line 170
    :cond_a
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    new-instance v3, Lcom/apple/android/music/common/T0;

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->canLoadContent()Z

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    if-eqz v4, :cond_b

    .line 181
    .line 182
    sget-object v4, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 183
    .line 184
    goto :goto_9

    .line 185
    :cond_b
    sget-object v4, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 186
    .line 187
    :goto_9
    invoke-direct {v3, v4, v0, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v2, v3}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :goto_a
    if-eqz p2, :cond_c

    .line 194
    .line 195
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 196
    .line 197
    .line 198
    move-result p2

    .line 199
    const/4 v0, 0x1

    .line 200
    if-ne p2, v0, :cond_c

    .line 201
    .line 202
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    invoke-virtual {p2, p1}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 207
    .line 208
    .line 209
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->mSeeAllRecommendationsSources:Ljava/util/Set;

    .line 210
    .line 211
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    return-object p0
.end method

.method private static final mSeeAllRecommendationResult_delegate$lambda$0()Landroidx/lifecycle/MediatorLiveData;
    .locals 1

    .line 1
    new-instance v0, Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public getLiveResult()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getRequestForceRefresh()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->requestForceRefresh:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public load()Landroidx/lifecycle/H;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            ">;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->getRecommendationId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    if-eqz v2, :cond_2

    .line 9
    .line 10
    new-instance v2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->getRecommendationId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const-string v4, "see-all"

    .line 17
    .line 18
    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 22
    .line 23
    invoke-direct {v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/4 v3, 0x1

    .line 31
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-static {v4}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v2, v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/16 v4, 0x8

    .line 44
    .line 45
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-static {v4}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v2, v4}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    sget-object v4, Lcom/apple/android/music/listennow/RecommendationHelper;->c:Lai/t;

    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/music/listennow/RecommendationHelper$b;->a()Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    sget-object v4, Lja/r;->a:Lja/r;

    .line 67
    .line 68
    sget-object v4, LNj/Y;->a:LXj/c;

    .line 69
    .line 70
    sget-object v4, LXj/b;->b:LXj/b;

    .line 71
    .line 72
    new-instance v5, Lja/u;

    .line 73
    .line 74
    const/4 v6, 0x0

    .line 75
    invoke-direct {v5, v1, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v4, v5}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    check-cast v4, Lj8/B;

    .line 83
    .line 84
    invoke-static {v4}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-virtual {v5}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {v6}, Ljava/util/Calendar;->getTimeZone()Ljava/util/TimeZone;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-virtual {v6}, Ljava/util/TimeZone;->getRawOffset()I

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    int-to-long v6, v6

    .line 113
    sget-object v8, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 114
    .line 115
    sget-object v9, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 116
    .line 117
    invoke-virtual {v8, v6, v7, v9}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v6

    .line 121
    const-wide/16 v8, 0x0

    .line 122
    .line 123
    cmp-long v8, v6, v8

    .line 124
    .line 125
    if-ltz v8, :cond_0

    .line 126
    .line 127
    const-string v8, "+"

    .line 128
    .line 129
    invoke-static {v6, v7, v8}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    goto :goto_0

    .line 134
    :cond_0
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    :goto_0
    const-string v7, "MusicCoverShelf"

    .line 139
    .line 140
    const-string v8, "MusicCircleCoverGrid"

    .line 141
    .line 142
    const-string v9, "MusicCoverGrid"

    .line 143
    .line 144
    filled-new-array {v9, v7, v8}, [Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    new-instance v7, Lkotlin/Pair;

    .line 149
    .line 150
    const-string v8, "name"

    .line 151
    .line 152
    const-string v9, "listen-now"

    .line 153
    .line 154
    invoke-direct {v7, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    new-instance v8, Lkotlin/Pair;

    .line 158
    .line 159
    const-string v9, "l"

    .line 160
    .line 161
    invoke-direct {v8, v9, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    new-instance v5, Lkotlin/Pair;

    .line 165
    .line 166
    const-string v9, "platform"

    .line 167
    .line 168
    const-string v11, "android"

    .line 169
    .line 170
    invoke-direct {v5, v9, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    new-instance v9, Lkotlin/Pair;

    .line 174
    .line 175
    const-string v11, "timezone"

    .line 176
    .line 177
    invoke-direct {v9, v11, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    new-instance v6, Lkotlin/Pair;

    .line 181
    .line 182
    const-string v11, "relate[editorial-items]"

    .line 183
    .line 184
    const-string v12, "contents"

    .line 185
    .line 186
    invoke-direct {v6, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    new-instance v11, Lkotlin/Pair;

    .line 190
    .line 191
    const-string v13, "include[personal-recommendation]"

    .line 192
    .line 193
    invoke-direct {v11, v13, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    new-instance v12, Lkotlin/Pair;

    .line 197
    .line 198
    const-string v13, "with"

    .line 199
    .line 200
    const-string v14, "library,friendsMix,social"

    .line 201
    .line 202
    invoke-direct {v12, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    new-instance v13, Lkotlin/Pair;

    .line 206
    .line 207
    const-string v14, "extend"

    .line 208
    .line 209
    const-string v15, "editorialCard,editorialVideo"

    .line 210
    .line 211
    invoke-direct {v13, v14, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    new-instance v14, Lkotlin/Pair;

    .line 215
    .line 216
    const-string v15, "omit[resource]"

    .line 217
    .line 218
    const-string v1, "autos"

    .line 219
    .line 220
    invoke-direct {v14, v15, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    new-instance v1, Lkotlin/Pair;

    .line 224
    .line 225
    const-string v15, "sparse"

    .line 226
    .line 227
    const-string v3, "library-playlists,library-albums"

    .line 228
    .line 229
    invoke-direct {v1, v15, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    new-instance v3, Lkotlin/Pair;

    .line 233
    .line 234
    const-string v15, "relate[albums]"

    .line 235
    .line 236
    move-object/from16 v17, v12

    .line 237
    .line 238
    const-string v12, "artists"

    .line 239
    .line 240
    invoke-direct {v3, v15, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    new-instance v15, Lkotlin/Pair;

    .line 244
    .line 245
    move-object/from16 v20, v1

    .line 246
    .line 247
    const-string v1, "relate[playlists]"

    .line 248
    .line 249
    move-object/from16 v21, v3

    .line 250
    .line 251
    const-string v3, "curator"

    .line 252
    .line 253
    invoke-direct {v15, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    move-object/from16 v18, v13

    .line 257
    .line 258
    const/4 v13, 0x0

    .line 259
    move-object/from16 v19, v14

    .line 260
    .line 261
    const/4 v14, 0x0

    .line 262
    move-object/from16 v16, v11

    .line 263
    .line 264
    const-string v11, ","

    .line 265
    .line 266
    move-object v1, v12

    .line 267
    const/4 v12, 0x0

    .line 268
    move-object/from16 v22, v15

    .line 269
    .line 270
    const/16 v15, 0x3e

    .line 271
    .line 272
    invoke-static/range {v10 .. v15}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    new-instance v10, Lkotlin/Pair;

    .line 277
    .line 278
    const-string v11, "displayFilter[kind]"

    .line 279
    .line 280
    invoke-direct {v10, v11, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    const-string v3, "venues"

    .line 284
    .line 285
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    move-object/from16 v26, v1

    .line 294
    .line 295
    check-cast v26, Ljava/lang/Iterable;

    .line 296
    .line 297
    const/16 v29, 0x0

    .line 298
    .line 299
    const/16 v30, 0x0

    .line 300
    .line 301
    const-string v27, ","

    .line 302
    .line 303
    const/16 v28, 0x0

    .line 304
    .line 305
    const/16 v31, 0x3e

    .line 306
    .line 307
    invoke-static/range {v26 .. v31}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    new-instance v3, Lkotlin/Pair;

    .line 312
    .line 313
    const-string v11, "include[concerts]"

    .line 314
    .line 315
    invoke-direct {v3, v11, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    new-instance v1, Lkotlin/Pair;

    .line 319
    .line 320
    const-string v11, "extend[concerts]"

    .line 321
    .line 322
    const-string v12, "tickets,eventDataProviders"

    .line 323
    .line 324
    invoke-direct {v1, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 325
    .line 326
    .line 327
    move-object/from16 v25, v1

    .line 328
    .line 329
    move-object/from16 v24, v3

    .line 330
    .line 331
    move-object v13, v5

    .line 332
    move-object v15, v6

    .line 333
    move-object v11, v7

    .line 334
    move-object v12, v8

    .line 335
    move-object v14, v9

    .line 336
    move-object/from16 v23, v10

    .line 337
    .line 338
    filled-new-array/range {v11 .. v25}, [Lkotlin/Pair;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    invoke-static {v1}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    if-eqz v4, :cond_1

    .line 347
    .line 348
    const-string v3, "geoHashLocation"

    .line 349
    .line 350
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    :cond_1
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    const/4 v2, 0x1

    .line 358
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSeeAll(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->shouldEmitExpiredResponse(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    const/4 v2, 0x0

    .line 367
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->ignoreCache(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    iget-object v2, v0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->requestForceRefresh:Ljava/lang/Boolean;

    .line 372
    .line 373
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 374
    .line 375
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v2

    .line 379
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forceRefresh(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    invoke-virtual {v0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->getRecommendationId()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 391
    .line 392
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    invoke-interface {v2, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    iget-object v2, v0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->mSeeAllRecommendationsSources:Ljava/util/Set;

    .line 401
    .line 402
    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    invoke-direct {v0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    new-instance v3, LI/y0;

    .line 410
    .line 411
    const/4 v4, 0x2

    .line 412
    invoke-direct {v3, v0, v4, v1}, LI/y0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    new-instance v4, Lcom/apple/android/music/listennow/ListenNowRoomViewModel$sam$androidx_lifecycle_Observer$0;

    .line 416
    .line 417
    invoke-direct {v4, v3}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v2, v1, v4}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 421
    .line 422
    .line 423
    invoke-direct {v0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    return-object v0

    .line 428
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 429
    .line 430
    const-string v1, "recommendationId MUST be set to a non-null value first before attempting to load the result!"

    .line 431
    .line 432
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    throw v0
.end method

.method public final notifyRecommendationRelationshipsUpdated()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onCleared()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->mSeeAllRecommendationsSources:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->getMSeeAllRecommendationResult()Landroidx/lifecycle/MediatorLiveData;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/lifecycle/H;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public final setRequestForceRefresh(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->requestForceRefresh:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

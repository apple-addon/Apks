.class public final Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->lookupSocialProfiles(Ljava/util/Collection;)V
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
    c = "com.apple.android.music.viewmodel.SocialBadgingViewModel$lookupSocialProfiles$1"
    f = "SocialBadgingViewModel.kt"
    l = {
        0x91
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

.field public final synthetic c:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->b:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->c:Ljava/util/Collection;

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
    new-instance p1, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->b:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->c:Ljava/util/Collection;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;-><init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->b:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMMediaApi(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Lw9/a;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget-object v4, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->c:Ljava/util/Collection;

    .line 44
    .line 45
    check-cast v4, Ljava/lang/Iterable;

    .line 46
    .line 47
    invoke-static {v4}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    iput v3, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$f;->a:I

    .line 52
    .line 53
    invoke-interface {v1, v4, p1, p0}, Lw9/a;->i(Ljava/util/Set;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v0, :cond_2

    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 61
    .line 62
    new-instance p0, Lkotlin/jvm/internal/B;

    .line 63
    .line 64
    invoke-direct {p0}, Lkotlin/jvm/internal/B;-><init>()V

    .line 65
    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    if-eqz p1, :cond_8

    .line 69
    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_8

    .line 75
    .line 76
    array-length v1, p1

    .line 77
    const/4 v4, 0x0

    .line 78
    :goto_1
    if-ge v4, v1, :cond_8

    .line 79
    .line 80
    aget-object v5, p1, v4

    .line 81
    .line 82
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMProfileIdToAdamIdsBackMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    check-cast v6, Ljava/util/List;

    .line 95
    .line 96
    if-eqz v6, :cond_7

    .line 97
    .line 98
    check-cast v6, Ljava/lang/Iterable;

    .line 99
    .line 100
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    :cond_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-eqz v7, :cond_7

    .line 109
    .line 110
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    check-cast v7, Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingMergeMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    invoke-interface {v8, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    check-cast v7, Ljava/util/List;

    .line 125
    .line 126
    if-eqz v7, :cond_3

    .line 127
    .line 128
    check-cast v7, Ljava/lang/Iterable;

    .line 129
    .line 130
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    :cond_4
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_3

    .line 139
    .line 140
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    check-cast v8, Lcom/apple/android/music/utils/t0;

    .line 145
    .line 146
    iget-object v9, v8, Lcom/apple/android/music/utils/t0;->a:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v9, Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v10

    .line 154
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v9

    .line 158
    if-eqz v9, :cond_4

    .line 159
    .line 160
    instance-of v9, v5, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 161
    .line 162
    if-eqz v9, :cond_5

    .line 163
    .line 164
    move-object v9, v5

    .line 165
    check-cast v9, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_5
    move-object v9, v0

    .line 169
    :goto_3
    if-eqz v9, :cond_6

    .line 170
    .line 171
    invoke-static {}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    iput-boolean v3, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_6
    move-object v9, v0

    .line 181
    :goto_4
    iput-object v9, v8, Lcom/apple/android/music/utils/t0;->b:Ljava/io/Serializable;

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_8
    iget-boolean p0, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 188
    .line 189
    if-eqz p0, :cond_9

    .line 190
    .line 191
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingResult(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 196
    .line 197
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 198
    .line 199
    invoke-static {v2}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingMergeMap$p(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Ljava/util/Map;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-direct {p1, v1, v2, v0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object p0
.end method

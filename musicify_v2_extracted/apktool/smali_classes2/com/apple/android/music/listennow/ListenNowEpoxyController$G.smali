.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/R0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildRecommendedFriendsSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Recommendation;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c()Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final k(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v1, v0

    .line 14
    :goto_0
    if-nez v1, :cond_1

    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/16 v2, 0x25

    .line 23
    .line 24
    if-ne v1, v2, :cond_7

    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 27
    .line 28
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMSocialHelper(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)LXa/c;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    const-string v2, "removeRecommendedFriend"

    .line 40
    .line 41
    invoke-static {v3, v2}, LXa/c;->f(Ljava/lang/String;Ljava/lang/String;)LMh/a;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    new-instance v3, LA/b;

    .line 46
    .line 47
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v4, Lcom/apple/android/music/common/D0;

    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v2, v3, v4}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const/4 v3, 0x0

    .line 76
    if-eqz v2, :cond_5

    .line 77
    .line 78
    const-string v4, "contents"

    .line 79
    .line 80
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 85
    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    if-eqz v2, :cond_5

    .line 93
    .line 94
    array-length v4, v2

    .line 95
    :goto_1
    if-ge p1, v4, :cond_5

    .line 96
    .line 97
    aget-object v5, v2, p1

    .line 98
    .line 99
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 100
    .line 101
    if-eqz v6, :cond_2

    .line 102
    .line 103
    check-cast v5, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_2
    move-object v5, v0

    .line 107
    :goto_2
    if-eqz v5, :cond_3

    .line 108
    .line 109
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    if-eqz v6, :cond_3

    .line 114
    .line 115
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    const/4 v7, 0x1

    .line 124
    if-ne v6, v7, :cond_3

    .line 125
    .line 126
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMRemovedRecommendedFriendIds(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Ljava/util/Set;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    const-string v8, "getId(...)"

    .line 135
    .line 136
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v3, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getSubtitle()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    invoke-static {v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMViewModel$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowViewModel;->notifyRecommendationsUpdated()V

    .line 156
    .line 157
    .line 158
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G$a;

    .line 159
    .line 160
    invoke-direct {v3, v1, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G$a;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1, v3}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 164
    .line 165
    .line 166
    move v3, v7

    .line 167
    :cond_3
    if-eqz v3, :cond_4

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_4
    add-int/lit8 p1, p1, 0x1

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_5
    :goto_3
    if-nez v3, :cond_6

    .line 174
    .line 175
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    new-instance p0, Ljava/lang/Throwable;

    .line 191
    .line 192
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 196
    .line 197
    .line 198
    :cond_6
    return-void

    .line 199
    :cond_7
    :goto_4
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    new-instance p0, Ljava/lang/Throwable;

    .line 203
    .line 204
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 208
    .line 209
    .line 210
    return-void
.end method

.method public final o(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v1, v0

    .line 14
    :goto_0
    if-nez v1, :cond_1

    .line 15
    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/16 v2, 0x25

    .line 23
    .line 24
    if-ne v1, v2, :cond_7

    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz v2, :cond_5

    .line 34
    .line 35
    const-string v4, "contents"

    .line 36
    .line 37
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 42
    .line 43
    if-eqz v2, :cond_5

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    if-eqz v2, :cond_5

    .line 50
    .line 51
    array-length v4, v2

    .line 52
    :goto_1
    if-ge p1, v4, :cond_5

    .line 53
    .line 54
    aget-object v5, v2, p1

    .line 55
    .line 56
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 57
    .line 58
    if-eqz v6, :cond_2

    .line 59
    .line 60
    check-cast v5, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move-object v5, v0

    .line 64
    :goto_2
    if-eqz v5, :cond_3

    .line 65
    .line 66
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    if-eqz v6, :cond_3

    .line 71
    .line 72
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    const/4 v7, 0x1

    .line 81
    if-ne v6, v7, :cond_3

    .line 82
    .line 83
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v5, v3}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 88
    .line 89
    .line 90
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getSubtitle()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 107
    .line 108
    invoke-static {v3}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMViewModel$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-virtual {v5}, Lcom/apple/android/music/listennow/ListenNowViewModel;->notifyRecommendationsUpdated()V

    .line 113
    .line 114
    .line 115
    new-instance v5, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G$b;

    .line 116
    .line 117
    invoke-direct {v5, v3, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController$G$b;-><init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3, v5}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 121
    .line 122
    .line 123
    move v3, v7

    .line 124
    :cond_3
    if-eqz v3, :cond_4

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_4
    add-int/lit8 p1, p1, 0x1

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_5
    :goto_3
    if-nez v3, :cond_6

    .line 131
    .line 132
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getTitle()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    new-instance p0, Ljava/lang/Throwable;

    .line 148
    .line 149
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 153
    .line 154
    .line 155
    :cond_6
    return-void

    .line 156
    :cond_7
    :goto_4
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getTAG$cp()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    new-instance p0, Ljava/lang/Throwable;

    .line 160
    .line 161
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 165
    .line 166
    .line 167
    return-void
.end method

.method public final r()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final v()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

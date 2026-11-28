.class public final Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation


# instance fields
.field cloudId:Ljava/lang/String;

.field private containerPersistentId:J

.field private containerStoreId:Ljava/lang/String;

.field private containerTitle:Ljava/lang/String;

.field private containerType:I

.field editorialVideos:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field globalShuffleMode:I

.field private insertionNotificationMode:I

.field isMirroringRemoteQueue:Z

.field private isPartial:Z

.field private items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/PlaybackItem;",
            ">;"
        }
    .end annotation
.end field

.field playActivityFeatureName:Ljava/lang/String;

.field playlistVersionHash:Ljava/lang/String;

.field recommendationId:Ljava/lang/String;

.field shuffleMode:I

.field startItemIndex:I

.field staticId:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    .line 14
    .line 15
    iput-boolean v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    .line 16
    .line 17
    iput v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->staticId:I

    .line 18
    .line 19
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isPartial:Z

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public album(Lcom/apple/android/music/model/Album;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerStoreId:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerPersistentId:J

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerTitle:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/model/Album;->getEditorialVideos()Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->editorialVideos:Ljava/util/Map;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/model/AlbumCollectionItem;->getCloudId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->cloudId:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/model/Album;->getChildrenIds()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/model/Album;->getChildren()Ljava/util/Map;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance v1, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 61
    .line 62
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->filterNonPlayableItems(Ljava/util/List;Ljava/util/Map;)V

    .line 63
    .line 64
    .line 65
    return-object p0
.end method

.method public build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public dataSource(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerStoreId:Ljava/lang/String;

    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    iput-wide v2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerPersistentId:J

    .line 10
    .line 11
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerTitle:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    .line 16
    .line 17
    instance-of v4, p1, Lp7/a;

    .line 18
    .line 19
    if-eqz v4, :cond_a

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    check-cast v4, Lp7/a;

    .line 23
    .line 24
    iget-object v5, v4, Lp7/a;->b:Landroid/os/Bundle;

    .line 25
    .line 26
    if-eqz v5, :cond_0

    .line 27
    .line 28
    const-string v6, "medialibrary_pid"

    .line 29
    .line 30
    invoke-virtual {v5, v6, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 31
    .line 32
    .line 33
    move-result-wide v2

    .line 34
    :cond_0
    iput-wide v2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerPersistentId:J

    .line 35
    .line 36
    iget-object v2, v4, Lp7/a;->b:Landroid/os/Bundle;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    new-instance v3, Ljava/lang/String;

    .line 41
    .line 42
    invoke-direct {v3}, Ljava/lang/String;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v4, "adamId"

    .line 46
    .line 47
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    if-nez v3, :cond_2

    .line 52
    .line 53
    :cond_1
    new-instance v3, Ljava/lang/String;

    .line 54
    .line 55
    invoke-direct {v3}, Ljava/lang/String;-><init>()V

    .line 56
    .line 57
    .line 58
    :cond_2
    iput-object v3, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerStoreId:Ljava/lang/String;

    .line 59
    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    const-string v3, "intent_key_content_type"

    .line 63
    .line 64
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    move v3, v0

    .line 70
    :goto_0
    invoke-static {v3}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->convertContainerTypeToMediaContainerType(I)I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    iput v3, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 75
    .line 76
    if-eqz v2, :cond_4

    .line 77
    .line 78
    new-instance v3, Ljava/lang/String;

    .line 79
    .line 80
    invoke-direct {v3}, Ljava/lang/String;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v4, "titleOfPage"

    .line 84
    .line 85
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    if-nez v3, :cond_5

    .line 90
    .line 91
    :cond_4
    new-instance v3, Ljava/lang/String;

    .line 92
    .line 93
    invoke-direct {v3}, Ljava/lang/String;-><init>()V

    .line 94
    .line 95
    .line 96
    :cond_5
    iput-object v3, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerTitle:Ljava/lang/String;

    .line 97
    .line 98
    if-eqz v2, :cond_6

    .line 99
    .line 100
    new-instance v3, Ljava/lang/String;

    .line 101
    .line 102
    invoke-direct {v3}, Ljava/lang/String;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v4, "intent_key_recommendation_id"

    .line 106
    .line 107
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    if-nez v3, :cond_7

    .line 112
    .line 113
    :cond_6
    new-instance v3, Ljava/lang/String;

    .line 114
    .line 115
    invoke-direct {v3}, Ljava/lang/String;-><init>()V

    .line 116
    .line 117
    .line 118
    :cond_7
    iput-object v3, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 119
    .line 120
    if-eqz v2, :cond_8

    .line 121
    .line 122
    new-instance v3, Ljava/lang/String;

    .line 123
    .line 124
    invoke-direct {v3}, Ljava/lang/String;-><init>()V

    .line 125
    .line 126
    .line 127
    const-string v4, "cloudVersionHash"

    .line 128
    .line 129
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    if-nez v2, :cond_9

    .line 134
    .line 135
    :cond_8
    new-instance v2, Ljava/lang/String;

    .line 136
    .line 137
    invoke-direct {v2}, Ljava/lang/String;-><init>()V

    .line 138
    .line 139
    .line 140
    :cond_9
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    .line 141
    .line 142
    :cond_a
    instance-of v2, p1, LY9/a;

    .line 143
    .line 144
    if-eqz v2, :cond_b

    .line 145
    .line 146
    const/4 v2, 0x1

    .line 147
    iput-boolean v2, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    .line 148
    .line 149
    :cond_b
    invoke-interface {p1}, LZ6/f;->getItemCount()I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    new-instance v3, Ljava/util/ArrayList;

    .line 154
    .line 155
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 156
    .line 157
    .line 158
    iput-object v3, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 159
    .line 160
    invoke-interface {p1}, LZ6/f;->isGroupedCollectionItemDataSource()Z

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    if-eqz v3, :cond_11

    .line 165
    .line 166
    move v1, v0

    .line 167
    :goto_1
    if-ge v0, v2, :cond_10

    .line 168
    .line 169
    invoke-interface {p1, v0}, LZ6/f;->getGroupedCollectionItemAtIndex(I)Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    if-nez v3, :cond_c

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_c
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    :cond_d
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    if-eqz v4, :cond_f

    .line 185
    .line 186
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 191
    .line 192
    instance-of v5, v4, Lcom/apple/android/music/model/PlaybackItem;

    .line 193
    .line 194
    if-eqz v5, :cond_d

    .line 195
    .line 196
    iget-object v5, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 197
    .line 198
    move-object v6, v4

    .line 199
    check-cast v6, Lcom/apple/android/music/model/PlaybackItem;

    .line 200
    .line 201
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    if-ne v4, p2, :cond_e

    .line 205
    .line 206
    iput v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 207
    .line 208
    :cond_e
    add-int/lit8 v1, v1, 0x1

    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_f
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_10
    return-object p0

    .line 215
    :cond_11
    const/4 v3, -0x1

    .line 216
    if-eqz p2, :cond_14

    .line 217
    .line 218
    move v4, v0

    .line 219
    :goto_4
    if-ge v4, v2, :cond_14

    .line 220
    .line 221
    invoke-interface {p1, v4}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    instance-of v6, v5, Lcom/apple/android/music/model/PlaybackItem;

    .line 226
    .line 227
    if-eqz v6, :cond_12

    .line 228
    .line 229
    if-ne v5, p2, :cond_13

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_12
    instance-of v6, v5, LZ6/h;

    .line 233
    .line 234
    if-eqz v6, :cond_13

    .line 235
    .line 236
    check-cast v5, LZ6/h;

    .line 237
    .line 238
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 239
    .line 240
    .line 241
    :cond_13
    add-int/lit8 v4, v4, 0x1

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_14
    move v4, v3

    .line 245
    :goto_5
    if-ne v4, v3, :cond_15

    .line 246
    .line 247
    if-eqz p2, :cond_15

    .line 248
    .line 249
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move v4, v0

    .line 253
    :cond_15
    iput v4, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 254
    .line 255
    add-int/lit8 v4, v4, -0x32

    .line 256
    .line 257
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    .line 258
    .line 259
    .line 260
    move-result p2

    .line 261
    add-int/lit8 v0, p2, 0x64

    .line 262
    .line 263
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    move v2, p2

    .line 268
    :goto_6
    if-ge v2, v0, :cond_18

    .line 269
    .line 270
    invoke-interface {p1, v2}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    instance-of v4, v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 275
    .line 276
    if-eqz v4, :cond_16

    .line 277
    .line 278
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 279
    .line 280
    check-cast v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 281
    .line 282
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    goto :goto_7

    .line 286
    :cond_16
    instance-of v4, v3, LZ6/h;

    .line 287
    .line 288
    if-eqz v4, :cond_17

    .line 289
    .line 290
    check-cast v3, LZ6/h;

    .line 291
    .line 292
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    .line 294
    .line 295
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 296
    .line 297
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    :cond_17
    :goto_7
    add-int/lit8 v2, v2, 0x1

    .line 301
    .line 302
    goto :goto_6

    .line 303
    :cond_18
    iget p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 304
    .line 305
    sub-int/2addr p1, p2

    .line 306
    iput p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 307
    .line 308
    return-object p0
.end method

.method public filterNonPlayableItems(Ljava/util/List;Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/a;->m()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    sget-object v3, Lja/L0;->c:LO2/e$a;

    .line 16
    .line 17
    invoke-virtual {v1, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 48
    .line 49
    instance-of v4, v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 50
    .line 51
    if-eqz v4, :cond_0

    .line 52
    .line 53
    instance-of v4, v3, Lcom/apple/android/music/model/Work;

    .line 54
    .line 55
    if-nez v4, :cond_0

    .line 56
    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_0

    .line 64
    .line 65
    if-nez v1, :cond_1

    .line 66
    .line 67
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 75
    .line 76
    check-cast v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 77
    .line 78
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public globalShuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public isMirroringRemoteQueue(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public item(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x1b

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x5

    .line 10
    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 15
    .line 16
    :goto_0
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerStoreId:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v1, 0x0

    .line 20
    .line 21
    iput-wide v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerPersistentId:J

    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerTitle:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 38
    .line 39
    return-object p0
.end method

.method public playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public playlist(Lcom/apple/android/music/model/Playlist;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerStoreId:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iput-wide v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerPersistentId:J

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerTitle:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseCollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getVersionHash()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/model/Playlist;->getEditorialVideos()Ljava/util/Map;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->editorialVideos:Ljava/util/Map;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/model/Playlist;->getCloudId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->cloudId:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getChildrenIds()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/model/Playlist;->getChildren()Ljava/util/Map;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance v1, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 61
    .line 62
    .line 63
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 64
    .line 65
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->filterNonPlayableItems(Ljava/util/List;Ljava/util/Map;)V

    .line 66
    .line 67
    .line 68
    return-object p0
.end method

.method public recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setContainerType(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setIsPartial(Z)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->isPartial:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public setStaticId(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->staticId:I

    .line 2
    .line 3
    return-object p0
.end method

.method public shuffleMode(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public startItemIndex(I)Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 2
    .line 3
    return-object p0
.end method

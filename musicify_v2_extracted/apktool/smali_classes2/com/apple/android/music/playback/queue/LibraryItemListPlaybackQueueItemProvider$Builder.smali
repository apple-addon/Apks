.class public final Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation


# instance fields
.field containerItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private containerPersistentId:J

.field private containerStoreId:Ljava/lang/String;

.field private containerTitle:Ljava/lang/String;

.field private containerType:I

.field globalShuffleMode:I

.field private items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/LibraryMediaItem;",
            ">;"
        }
    .end annotation
.end field

.field playActivityFeatureName:Ljava/lang/String;

.field playlistVersionHash:Ljava/lang/String;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field recommendationId:Ljava/lang/String;

.field shuffleMode:I

.field startItemIndex:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 9
    .line 10
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    .line 11
    .line 12
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerStoreId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public containerItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public dataSource(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 6
    .line 7
    instance-of v1, p1, Lp7/a;

    .line 8
    .line 9
    if-eqz v1, :cond_b

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    check-cast v1, Lp7/a;

    .line 13
    .line 14
    iget-object v2, v1, Lp7/a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    :cond_0
    iget-object v1, v1, Lp7/a;->b:Landroid/os/Bundle;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    new-instance v2, Ljava/lang/String;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/String;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v3, "titleOfPage"

    .line 30
    .line 31
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    :cond_1
    new-instance v2, Ljava/lang/String;

    .line 38
    .line 39
    invoke-direct {v2}, Ljava/lang/String;-><init>()V

    .line 40
    .line 41
    .line 42
    :cond_2
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerTitle:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v1, :cond_3

    .line 45
    .line 46
    new-instance v2, Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/lang/String;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v3, "intent_key_recommendation_id"

    .line 52
    .line 53
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-nez v2, :cond_4

    .line 58
    .line 59
    :cond_3
    new-instance v2, Ljava/lang/String;

    .line 60
    .line 61
    invoke-direct {v2}, Ljava/lang/String;-><init>()V

    .line 62
    .line 63
    .line 64
    :cond_4
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 65
    .line 66
    const-wide/16 v2, 0x0

    .line 67
    .line 68
    if-eqz v1, :cond_5

    .line 69
    .line 70
    const-string v4, "medialibrary_pid"

    .line 71
    .line 72
    invoke-virtual {v1, v4, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    :cond_5
    iput-wide v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerPersistentId:J

    .line 77
    .line 78
    if-eqz v1, :cond_6

    .line 79
    .line 80
    new-instance v2, Ljava/lang/String;

    .line 81
    .line 82
    invoke-direct {v2}, Ljava/lang/String;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v3, "adamId"

    .line 86
    .line 87
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    if-nez v2, :cond_7

    .line 92
    .line 93
    :cond_6
    new-instance v2, Ljava/lang/String;

    .line 94
    .line 95
    invoke-direct {v2}, Ljava/lang/String;-><init>()V

    .line 96
    .line 97
    .line 98
    :cond_7
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerStoreId:Ljava/lang/String;

    .line 99
    .line 100
    if-eqz v1, :cond_8

    .line 101
    .line 102
    const-string v2, "intent_key_content_type"

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    goto :goto_0

    .line 109
    :cond_8
    move v2, v0

    .line 110
    :goto_0
    invoke-static {v2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->convertContainerTypeToMediaContainerType(I)I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    iput v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->containerType:I

    .line 115
    .line 116
    if-eqz v1, :cond_9

    .line 117
    .line 118
    new-instance v2, Ljava/lang/String;

    .line 119
    .line 120
    invoke-direct {v2}, Ljava/lang/String;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v3, "cloudVersionHash"

    .line 124
    .line 125
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    if-nez v1, :cond_a

    .line 130
    .line 131
    :cond_9
    new-instance v1, Ljava/lang/String;

    .line 132
    .line 133
    invoke-direct {v1}, Ljava/lang/String;-><init>()V

    .line 134
    .line 135
    .line 136
    :cond_a
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    .line 137
    .line 138
    :cond_b
    invoke-interface {p1}, LZ6/f;->getItemCount()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    new-instance v2, Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 145
    .line 146
    .line 147
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 148
    .line 149
    invoke-interface {p1}, LZ6/f;->isGroupedCollectionItemDataSource()Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-eqz v2, :cond_f

    .line 154
    .line 155
    move v2, v0

    .line 156
    :goto_1
    if-ge v0, v1, :cond_12

    .line 157
    .line 158
    invoke-interface {p1, v0}, LZ6/f;->getGroupedCollectionItemAtIndex(I)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    :cond_c
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    if-eqz v4, :cond_e

    .line 171
    .line 172
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 177
    .line 178
    instance-of v5, v4, Lcom/apple/android/music/model/PlaybackItem;

    .line 179
    .line 180
    if-eqz v5, :cond_c

    .line 181
    .line 182
    new-instance v5, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 183
    .line 184
    move-object v6, v4

    .line 185
    check-cast v6, Lcom/apple/android/music/model/PlaybackItem;

    .line 186
    .line 187
    invoke-direct {v5, v6}, Lcom/apple/android/music/playback/model/LibraryMediaItem;-><init>(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 188
    .line 189
    .line 190
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 191
    .line 192
    invoke-interface {v6, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    if-eqz p2, :cond_d

    .line 196
    .line 197
    if-ne v4, p2, :cond_d

    .line 198
    .line 199
    iput v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 200
    .line 201
    :cond_d
    add-int/lit8 v2, v2, 0x1

    .line 202
    .line 203
    goto :goto_2

    .line 204
    :cond_e
    add-int/lit8 v0, v0, 0x1

    .line 205
    .line 206
    goto :goto_1

    .line 207
    :cond_f
    move v2, v0

    .line 208
    :goto_3
    if-ge v0, v1, :cond_12

    .line 209
    .line 210
    invoke-interface {p1, v0}, LZ6/f;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    instance-of v4, v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 215
    .line 216
    if-eqz v4, :cond_11

    .line 217
    .line 218
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->items:Ljava/util/List;

    .line 219
    .line 220
    new-instance v5, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 221
    .line 222
    move-object v6, v3

    .line 223
    check-cast v6, Lcom/apple/android/music/model/PlaybackItem;

    .line 224
    .line 225
    invoke-direct {v5, v6}, Lcom/apple/android/music/playback/model/LibraryMediaItem;-><init>(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    if-eqz p2, :cond_10

    .line 232
    .line 233
    if-ne v3, p2, :cond_10

    .line 234
    .line 235
    iput v2, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 236
    .line 237
    :cond_10
    add-int/lit8 v2, v2, 0x1

    .line 238
    .line 239
    :cond_11
    add-int/lit8 v0, v0, 0x1

    .line 240
    .line 241
    goto :goto_3

    .line 242
    :cond_12
    return-object p0
.end method

.method public globalShuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public startItemIndex(I)Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryItemListPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 2
    .line 3
    return-object p0
.end method

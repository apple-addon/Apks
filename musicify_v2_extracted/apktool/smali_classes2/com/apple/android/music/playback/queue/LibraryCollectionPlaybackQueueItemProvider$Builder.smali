.class public final Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation


# instance fields
.field private filterByEntities:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LM6/d;",
            ">;"
        }
    .end annotation
.end field

.field private final filterContentType:I

.field private filterFavoriteItems:Z

.field private final filterId:J

.field private filterOfflineContent:Z

.field private filterSubType:I

.field playActivityFeatureName:Ljava/lang/String;

.field shuffleMode:I

.field startItemIndex:I


# direct methods
.method public constructor <init>(IJ)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterSubType:I

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterOfflineContent:Z

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iput v1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 11
    .line 12
    iput v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterFavoriteItems:Z

    .line 15
    .line 16
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterContentType:I

    .line 17
    .line 18
    iput-wide p2, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterId:J

    .line 19
    .line 20
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterByEntities:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterContentType:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterFavoriteItems:Z

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterOfflineContent:Z

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterSubType:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public filterByEntities(Ljava/util/List;)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LM6/d;",
            ">;)",
            "Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterByEntities:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public filterFavoriteItems(Z)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterFavoriteItems:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public filterOfflineContent(Z)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterOfflineContent:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public filterSubType(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterSubType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->shuffleMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public startItemIndex(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->startItemIndex:I

    .line 2
    .line 3
    return-object p0
.end method

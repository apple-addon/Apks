.class public Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field private containerType:I

.field private index:I

.field private insertionNotificationMode:I

.field private insertionType:I

.field private itemType:I

.field private numOfItems:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->insertionType:I

    .line 6
    .line 7
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->containerType:I

    .line 8
    .line 9
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->itemType:I

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->index:I

    .line 13
    .line 14
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->numOfItems:I

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->insertionNotificationMode:I

    .line 18
    .line 19
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->containerType:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic b(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->index:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->insertionNotificationMode:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->insertionType:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->itemType:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->numOfItems:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public setContainerType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->containerType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setIndex(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->index:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setInsertionNotificationMode(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->insertionNotificationMode:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setInsertionType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->insertionType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setItemType(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->itemType:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setNumOfItems(I)Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->numOfItems:I

    .line 2
    .line 3
    return-object p0
.end method

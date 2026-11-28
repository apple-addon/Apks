.class public Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;
.super Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;
    }
.end annotation


# instance fields
.field private final containerType:I

.field private final index:I

.field private final insertionNotificationMode:I

.field private final insertionType:I

.field private final itemType:I

.field private final numOfItems:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;->ITEMS_ADDED:Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueUpdate$UpdateType;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->d(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->insertionType:I

    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->a(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->containerType:I

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->e(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->itemType:I

    .line 23
    .line 24
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->b(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->index:I

    .line 29
    .line 30
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->f(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->numOfItems:I

    .line 35
    .line 36
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;->c(Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded$Builder;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->insertionNotificationMode:I

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public getContainerType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->containerType:I

    .line 2
    .line 3
    return p0
.end method

.method public getIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->index:I

    .line 2
    .line 3
    return p0
.end method

.method public getInsertionNotificationMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->insertionNotificationMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getInsertionType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->insertionType:I

    .line 2
    .line 3
    return p0
.end method

.method public getItemType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->itemType:I

    .line 2
    .line 3
    return p0
.end method

.method public getNumOfItems()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->numOfItems:I

    .line 2
    .line 3
    return p0
.end method

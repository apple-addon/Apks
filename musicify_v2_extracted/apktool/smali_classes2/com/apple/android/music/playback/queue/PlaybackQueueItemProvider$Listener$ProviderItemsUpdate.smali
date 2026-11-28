.class public Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ProviderItemsUpdate"
.end annotation


# instance fields
.field private final postUpdateIndex:I

.field private final preUpdateIndex:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;->preUpdateIndex:I

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;->postUpdateIndex:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getPostUpdateIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;->postUpdateIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public getPreUpdateIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;->preUpdateIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ProviderItemsUpdate(preUpdateIndex: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;->preUpdateIndex:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", postUpdateIndex: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;->postUpdateIndex:I

    .line 19
    .line 20
    const-string v1, ")"

    .line 21
    .line 22
    invoke-static {p0, v1, v0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

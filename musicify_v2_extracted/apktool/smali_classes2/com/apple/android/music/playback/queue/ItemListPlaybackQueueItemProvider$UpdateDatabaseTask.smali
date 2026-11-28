.class final Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$UpdateDatabaseTask;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "UpdateDatabaseTask"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;


# direct methods
.method private constructor <init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$UpdateDatabaseTask;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$UpdateDatabaseTask;-><init>(Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;)V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider$UpdateDatabaseTask;->this$0:Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/ItemListPlaybackQueueItemProvider;->updateDatabase()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

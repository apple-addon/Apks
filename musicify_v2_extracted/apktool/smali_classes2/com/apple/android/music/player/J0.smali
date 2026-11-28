.class public final synthetic Lcom/apple/android/music/player/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/J0;->a:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/player/J0;->a:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 3
    .line 4
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->release(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

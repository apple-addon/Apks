.class public final synthetic Lcom/apple/android/music/playback/player/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;

.field public final synthetic b:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/c;->a:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/c;->b:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/c;->a:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/c;->b:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->a(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.class public final synthetic Lcom/apple/android/music/playback/player/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/playback/player/j;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/apple/android/music/playback/player/j;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/j;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/j;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/j;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/j;->c:J

    .line 6
    .line 7
    invoke-static {v2, v3, v0, v1}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->h(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

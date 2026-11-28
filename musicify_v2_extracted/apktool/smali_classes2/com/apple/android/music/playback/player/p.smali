.class public final synthetic Lcom/apple/android/music/playback/player/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/playback/player/p;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 5
    .line 6
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/p;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/playback/player/p;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/p;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/p;->b:J

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/player/p;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v1, v2, v0, p0}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->j(JLcom/apple/android/music/playback/player/PlaybackEventControl;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.class public final synthetic Lcom/apple/android/music/playback/player/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field public final synthetic b:J

.field public final synthetic c:Lcom/apple/android/music/playback/model/PlayerMediaItem;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;JLcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/f;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/f;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/playback/player/f;->c:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/playback/player/f;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-wide p6, p0, Lcom/apple/android/music/playback/player/f;->e:J

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/f;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/f;->b:J

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/playback/player/f;->c:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/playback/player/f;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/f;->e:J

    .line 10
    .line 11
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->k(Lcom/apple/android/music/playback/player/PlaybackEventControl;JLcom/apple/android/music/playback/model/PlayerMediaItem;Ljava/lang/String;J)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

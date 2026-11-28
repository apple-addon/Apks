.class public final synthetic Lcom/apple/android/music/playback/player/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;ILjava/lang/String;JJJJLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/r;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/playback/player/r;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/playback/player/r;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-wide p4, p0, Lcom/apple/android/music/playback/player/r;->d:J

    .line 11
    .line 12
    iput-wide p6, p0, Lcom/apple/android/music/playback/player/r;->e:J

    .line 13
    .line 14
    iput-wide p8, p0, Lcom/apple/android/music/playback/player/r;->f:J

    .line 15
    .line 16
    iput-wide p10, p0, Lcom/apple/android/music/playback/player/r;->g:J

    .line 17
    .line 18
    iput-object p12, p0, Lcom/apple/android/music/playback/player/r;->h:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/r;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/r;->e:J

    .line 4
    .line 5
    iget-wide v7, p0, Lcom/apple/android/music/playback/player/r;->f:J

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/playback/player/r;->b:I

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/playback/player/r;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/r;->d:J

    .line 12
    .line 13
    iget-wide v9, p0, Lcom/apple/android/music/playback/player/r;->g:J

    .line 14
    .line 15
    iget-object v11, p0, Lcom/apple/android/music/playback/player/r;->h:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static/range {v0 .. v11}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->i(Lcom/apple/android/music/playback/player/PlaybackEventControl;ILjava/lang/String;JJJJLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

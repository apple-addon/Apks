.class public final synthetic Lcom/apple/android/music/playback/player/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/PlaybackEventControl;JLjava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/d;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/d;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/playback/player/d;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/playback/player/d;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput p6, p0, Lcom/apple/android/music/playback/player/d;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/d;->a:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/playback/player/d;->b:J

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/playback/player/d;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/playback/player/d;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget v5, p0, Lcom/apple/android/music/playback/player/d;->e:I

    .line 10
    .line 11
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/playback/player/PlaybackEventControl;->q(Lcom/apple/android/music/playback/player/PlaybackEventControl;JLjava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

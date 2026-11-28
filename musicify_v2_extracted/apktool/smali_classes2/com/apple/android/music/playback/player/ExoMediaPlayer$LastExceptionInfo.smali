.class final Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/ExoMediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "LastExceptionInfo"
.end annotation


# static fields
.field private static final DUPLICATE_ERROR_DEBOUNCE_MS:J = 0x1f4L


# instance fields
.field final exception:Ljava/lang/Exception;

.field final timestampMs:J


# direct methods
.method public constructor <init>(Ljava/lang/Exception;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;->exception:Ljava/lang/Exception;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;->timestampMs:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public isDuplicate(Ljava/lang/Exception;J)Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;->timestampMs:J

    .line 2
    .line 3
    sub-long/2addr p2, v0

    .line 4
    const-wide/16 v0, 0x1f4

    .line 5
    .line 6
    cmp-long p2, p2, v0

    .line 7
    .line 8
    if-ltz p2, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$LastExceptionInfo;->exception:Ljava/lang/Exception;

    .line 13
    .line 14
    instance-of p2, p0, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;

    .line 15
    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    instance-of p2, p1, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;

    .line 19
    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0
.end method

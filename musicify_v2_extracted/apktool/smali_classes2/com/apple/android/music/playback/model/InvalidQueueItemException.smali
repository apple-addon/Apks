.class public final Lcom/apple/android/music/playback/model/InvalidQueueItemException;
.super Ljava/io/IOException;
.source "MusicApp"


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    const-string v0, "The playback queue item at index "

    .line 2
    .line 3
    const-string v1, " is invalid"

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

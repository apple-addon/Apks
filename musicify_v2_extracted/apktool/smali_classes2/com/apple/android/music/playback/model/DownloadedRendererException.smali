.class public Lcom/apple/android/music/playback/model/DownloadedRendererException;
.super Ljava/io/IOException;
.source "MusicApp"


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "There has been a renderer exception while playing a downloaded item "

    .line 2
    .line 3
    invoke-static {v0, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

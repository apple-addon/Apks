.class public final synthetic Lcom/apple/android/music/playback/player/cache/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/function/Function;


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/playback/player/cache/MediaAssetDownloadManager;->a(Ljava/lang/String;)Ljava/util/concurrent/Future;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

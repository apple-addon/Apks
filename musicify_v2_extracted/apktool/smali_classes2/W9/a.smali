.class public final LW9/a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.fastplayback.FastPlaybackController"
    f = "FastPlaybackController.kt"
    l = {
        0x58
    }
    m = "getMiniSinfs"
.end annotation


# instance fields
.field public a:LNj/G;

.field public b:Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;

.field public c:Ljava/util/Iterator;

.field public d:Ljava/util/ArrayList;

.field public synthetic e:Ljava/lang/Object;

.field public f:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LW9/a;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LW9/a;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LW9/a;->f:I

    .line 9
    .line 10
    sget-object p1, LW9/b;->a:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-static {p1, p1, p1, p0}, LW9/b;->a(LNj/G;Ljava/util/HashMap;Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

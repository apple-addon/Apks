.class public final Lcom/apple/android/music/player/fragment/e$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/x$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/e$e;->a:Lcom/apple/android/music/player/fragment/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/B;",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p1, "com.apple.android.music.playback.event.EVENT_AUDIO_VARIANT_CHANGED"

    .line 2
    .line 3
    iget-object p2, p2, LJ4/r4;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-static {p3}, Lcom/apple/android/music/playback/PlaybackExtras;->readPlaybackFormat(Landroid/os/Bundle;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/e$e;->a:Lcom/apple/android/music/player/fragment/e;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/e;->V1(Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p3}, Lcom/apple/android/music/player/fragment/m;->J1(Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

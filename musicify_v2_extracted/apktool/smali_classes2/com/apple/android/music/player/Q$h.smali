.class public final Lcom/apple/android/music/player/Q$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/apple/android/music/playback/player/PlaybackFormat;Lcom/apple/android/music/playback/player/PlaybackFormat;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackAudioVariantChanged$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/Q;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/playback/player/PlaybackFormat;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/Q;ILcom/apple/android/music/playback/player/PlaybackFormat;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/Q;",
            "I",
            "Lcom/apple/android/music/playback/player/PlaybackFormat;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q$h;->a:Lcom/apple/android/music/player/Q;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/player/Q$h;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/Q$h;->c:Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/player/Q$h;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/player/Q$h;->b:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/Q$h;->c:Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/Q$h;->a:Lcom/apple/android/music/player/Q;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/player/Q$h;-><init>(Lcom/apple/android/music/player/Q;ILcom/apple/android/music/playback/player/PlaybackFormat;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT"

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/player/Q$h;->b:I

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/player/Q$h;->c:Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/apple/android/music/playback/PlaybackExtras;->putPlaybackFormat(Landroid/os/Bundle;Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/player/Q$h;->a:Lcom/apple/android/music/player/Q;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    new-instance v1, LJ4/r4;

    .line 32
    .line 33
    const-string v2, "com.apple.android.music.playback.event.EVENT_AUDIO_VARIANT_CHANGED"

    .line 34
    .line 35
    sget-object v3, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-direct {v1, v2, v3}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1, p1}, LJ4/q2;->a(LJ4/r4;Landroid/os/Bundle;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/m0;->j(Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0
.end method

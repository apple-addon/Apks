.class public final Lcom/apple/android/music/player2/FullScreenVideoActivity$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/x$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/FullScreenVideoActivity;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/FullScreenVideoActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$f;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 1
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
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "args"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p2, LJ4/r4;->b:Ljava/lang/String;

    .line 12
    .line 13
    const-string p2, "com.apple.android.music.playback.event.EVENT_TRACKS_CHANGED"

    .line 14
    .line 15
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    sget p1, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$f;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 24
    .line 25
    invoke-virtual {p0, p3}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->Y(Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public final l(LJ4/B;)V
    .locals 1

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$f;->a:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->e0:Lai/t;

    .line 11
    .line 12
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, LJ4/x$a;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->d0:Lai/t;

    .line 22
    .line 23
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lz3/F$c;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, LJ4/B;->m(Lz3/F$c;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

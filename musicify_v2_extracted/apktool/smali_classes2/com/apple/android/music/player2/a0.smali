.class public final Lcom/apple/android/music/player2/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

.field public final synthetic b:Lz0/s0;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Lz0/s0;Lz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player2/FullScreenVideoViewModel;",
            "Lz0/s0;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/a0;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/a0;->b:Lz0/s0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player2/a0;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player2/a0;->b:Lz0/s0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/s0;->m()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    iget-object v3, p0, Lcom/apple/android/music/player2/a0;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 8
    .line 9
    invoke-virtual {v3, v1, v2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->notifyPlaybackPosition(J)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player2/a0;->c:Lz0/t0;

    .line 13
    .line 14
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-interface {p0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    invoke-virtual {v3, p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setArePlayerControlsVisible(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getMediaBrowser()LJ4/x;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-interface {v0}, Lz0/s0;->m()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    invoke-virtual {p0, v0, v1}, LJ4/B;->seekTo(J)V

    .line 34
    .line 35
    .line 36
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method

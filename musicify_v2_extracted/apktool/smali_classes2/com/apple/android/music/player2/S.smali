.class public final Lcom/apple/android/music/player2/S;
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


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/S;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/S;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getMediaBrowser()LJ4/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, LJ4/B;->getCurrentPosition()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-virtual {v0}, LJ4/B;->getDuration()J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    const-wide/16 v5, 0x0

    .line 18
    .line 19
    cmp-long v7, v3, v5

    .line 20
    .line 21
    if-gez v7, :cond_0

    .line 22
    .line 23
    move-wide v3, v5

    .line 24
    :cond_0
    const/16 v5, 0x2710

    .line 25
    .line 26
    int-to-long v5, v5

    .line 27
    add-long/2addr v1, v5

    .line 28
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    invoke-virtual {v0, v1, v2}, LJ4/B;->seekTo(J)V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setArePlayerControlsVisible(Z)V

    .line 37
    .line 38
    .line 39
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method

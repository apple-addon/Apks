.class public final Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$c;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$c;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string p1, "temperature"

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, -0x1

    .line 12
    :goto_0
    int-to-float p1, p1

    .line 13
    const/high16 p2, 0x41200000    # 10.0f

    .line 14
    .line 15
    div-float/2addr p1, p2

    .line 16
    const/4 p2, 0x0

    .line 17
    cmpl-float p2, p1, p2

    .line 18
    .line 19
    if-ltz p2, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$c;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    sget-object p2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p2, p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->setBatteryTemperature(F)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->isThermalThrottled()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->X1(F)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

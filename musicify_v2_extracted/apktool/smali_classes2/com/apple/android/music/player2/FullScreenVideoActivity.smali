.class public final Lcom/apple/android/music/player2/FullScreenVideoActivity;
.super Lk/d;
.source "MusicApp"

# interfaces
.implements Lia/a$a;
.implements Lia/a$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player2/FullScreenVideoActivity$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/android/music/player2/FullScreenVideoActivity;",
        "Lk/d;",
        "Lia/a$a;",
        "Lia/a$c;",
        "<init>",
        "()V",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic n0:I


# instance fields
.field public final d0:Lai/t;

.field public final e0:Lai/t;

.field public f0:Z

.field public g0:Z

.field public h0:Z

.field public final i0:Landroidx/lifecycle/d0;

.field public j0:Lq8/G;

.field public final k0:Lai/t;

.field public final l0:Lai/t;

.field public final m0:Lcom/apple/android/music/player2/FullScreenVideoActivity$b;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lk/d;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LAa/e;

    .line 5
    .line 6
    const/4 v1, 0x6

    .line 7
    invoke-direct {v0, p0, v1}, LAa/e;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->d0:Lai/t;

    .line 15
    .line 16
    new-instance v0, LAa/f;

    .line 17
    .line 18
    const/4 v1, 0x7

    .line 19
    invoke-direct {v0, p0, v1}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->e0:Lai/t;

    .line 27
    .line 28
    new-instance v0, Lcom/apple/android/music/player2/FullScreenVideoActivity$g;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity$g;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Landroidx/lifecycle/d0;

    .line 34
    .line 35
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 36
    .line 37
    const-class v3, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    new-instance v3, Lcom/apple/android/music/player2/FullScreenVideoActivity$h;

    .line 44
    .line 45
    invoke-direct {v3, p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity$h;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 46
    .line 47
    .line 48
    new-instance v4, Lcom/apple/android/music/player2/FullScreenVideoActivity$i;

    .line 49
    .line 50
    invoke-direct {v4, p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity$i;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {v1, v2, v3, v0, v4}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->i0:Landroidx/lifecycle/d0;

    .line 57
    .line 58
    new-instance v0, LBa/A;

    .line 59
    .line 60
    const/4 v1, 0x4

    .line 61
    invoke-direct {v0, p0, v1}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iput-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->k0:Lai/t;

    .line 69
    .line 70
    new-instance v0, LG5/d;

    .line 71
    .line 72
    const/4 v1, 0x3

    .line 73
    invoke-direct {v0, p0, v1}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iput-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->l0:Lai/t;

    .line 81
    .line 82
    new-instance v0, Lcom/apple/android/music/player2/FullScreenVideoActivity$b;

    .line 83
    .line 84
    invoke-direct {v0, p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity$b;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->m0:Lcom/apple/android/music/player2/FullScreenVideoActivity$b;

    .line 88
    .line 89
    return-void
.end method

.method public static final S(Lcom/apple/android/music/player2/FullScreenVideoActivity;LG5/b;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, LG5/b;->getState()LG5/b$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    sget-object v0, LG5/b$b;->c:LG5/b$b;

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-interface {p1}, LG5/b;->a()LG5/b$a;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sget-object p1, LG5/b$a;->c:LG5/b$a;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1
    const/4 p0, 0x0

    .line 32
    return p0
.end method


# virtual methods
.method public final T(Landroid/media/AudioManager;)V
    .locals 6

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->getStreamMinVolume(I)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-virtual {v5, v1, v2, v3}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getVolumeAsset(III)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    invoke-virtual {v4, v3}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setVolumeVectorResId(I)V

    .line 27
    .line 28
    .line 29
    if-eq v1, v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->isStreamMute(I)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 41
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isMuteDisplayed()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eq p1, v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setMuteDisplayed(Z)V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void
.end method

.method public final U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->i0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final V(LJ4/x;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->d0:Lai/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lz3/F$c;

    .line 8
    .line 9
    invoke-virtual {p1, v1}, LJ4/B;->Y(Lz3/F$c;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->e0:Lai/t;

    .line 13
    .line 14
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, LJ4/x$a;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lz3/F$c;

    .line 28
    .line 29
    const/4 v2, 0x4

    .line 30
    filled-new-array {v2}, [I

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v2}, Lcom/apple/android/music/player/f1;->c([I)Lz3/F$b;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v1, p1, v2}, Lz3/F$c;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lz3/F$c;

    .line 46
    .line 47
    invoke-virtual {p1}, LJ4/B;->i0()Lz3/y;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v0, v1}, Lz3/F$c;->onMediaMetadataChanged(Lz3/y;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, LJ4/B;->g()Landroid/os/Bundle;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->Y(Landroid/os/Bundle;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final W(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 4

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Bundle;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const-string v1, "com.apple.android.music.playback.command.COMMAND_ARGUMENT_SET_TEXT_TRACK"

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    new-instance v2, LJ4/r4;

    .line 22
    .line 23
    const-string v3, "com.apple.android.music.playback.command.SET_TEXT_TRACK"

    .line 24
    .line 25
    invoke-direct {v2, v3, v0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2, v0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setSelectedSubtitleTrack(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final X(Lz3/W;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget v1, p1, Lz3/W;->a:I

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catch_0
    move-exception p1

    .line 8
    goto :goto_5

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget v2, p1, Lz3/W;->b:I

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move v2, v0

    .line 16
    :goto_1
    if-eqz p1, :cond_2

    .line 17
    .line 18
    iget p1, p1, Lz3/W;->c:F

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_2
    const/high16 p1, 0x3f800000    # 1.0f

    .line 22
    .line 23
    :goto_2
    if-eqz v1, :cond_3

    .line 24
    .line 25
    if-eqz v2, :cond_3

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    goto :goto_3

    .line 29
    :cond_3
    move v3, v0

    .line 30
    :goto_3
    iput-boolean v3, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->f0:Z

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v3, :cond_4

    .line 34
    .line 35
    int-to-float v1, v1

    .line 36
    mul-float/2addr v1, p1

    .line 37
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p1, ":"

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    goto :goto_4

    .line 62
    :cond_4
    move-object p1, v4

    .line 63
    :goto_4
    if-eqz p1, :cond_6

    .line 64
    .line 65
    iget-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 66
    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {v1, p1}, Lq8/G;->o0(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_5
    const-string p1, "binding"

    .line 74
    .line 75
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    :goto_5
    invoke-static {p1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    iput-boolean v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->f0:Z

    .line 83
    .line 84
    :cond_6
    return-void
.end method

.method public final Y(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/playback/PlaybackExtras;->readAvailableTracks(Landroid/os/Bundle;)[Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    invoke-static {p1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    move-object p1, v0

    .line 14
    :goto_0
    if-nez p1, :cond_1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v2, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :cond_2
    :goto_1
    invoke-virtual {p1}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    const/4 v4, 0x3

    .line 36
    if-eqz v3, :cond_7

    .line 37
    .line 38
    invoke-virtual {p1}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const/4 v6, 0x1

    .line 49
    if-eq v5, v6, :cond_5

    .line 50
    .line 51
    if-eq v5, v4, :cond_3

    .line 52
    .line 53
    const/4 v4, 0x4

    .line 54
    if-eq v5, v4, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    sget-object v4, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 58
    .line 59
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    const/16 v5, 0x4000

    .line 64
    .line 65
    and-int/2addr v4, v5

    .line 66
    if-ne v4, v5, :cond_4

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_5
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getDisplayName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    if-eqz v4, :cond_2

    .line 78
    .line 79
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-nez v4, :cond_6

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_6
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p1, v2}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setSubtitleTracks(Ljava/util/List;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p1, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setLanguageTracks(Ljava/util/List;)V

    .line 102
    .line 103
    .line 104
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    new-instance v1, Lcom/apple/android/music/player2/FullScreenVideoActivity$j;

    .line 109
    .line 110
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoActivity$j;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p1, v0, v0, v1, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method public final Z(Landroid/view/Surface;)V
    .locals 1

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    :goto_0
    iput-boolean p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->h0:Z

    .line 24
    .line 25
    :cond_2
    return-void
.end method

.method public final onBrowserConnected(LJ4/x;)V
    .locals 1

    .line 1
    const-string v0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->V(LJ4/x;)V

    .line 7
    .line 8
    .line 9
    iget-boolean p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->g0:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, Lq8/G;->b0:Landroid/view/SurfaceView;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->Z(Landroid/view/Surface;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    const-string p0, "binding"

    .line 32
    .line 33
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    throw p0

    .line 38
    :cond_1
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 8

    .line 1
    new-instance v0, Le/G;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    sget-object v3, Le/E;->a:Le/E;

    .line 6
    .line 7
    invoke-direct {v0, v1, v1, v2, v3}, Le/G;-><init>(IIILoi/l;)V

    .line 8
    .line 9
    .line 10
    new-instance v4, Le/G;

    .line 11
    .line 12
    invoke-direct {v4, v1, v1, v2, v3}, Le/G;-><init>(IIILoi/l;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p0, v0, v4}, Le/n;->a(Lk/d;Le/G;Le/G;)V

    .line 16
    .line 17
    .line 18
    invoke-super {p0, p1}, Landroidx/fragment/app/t;->onCreate(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    const p1, 0x7f0d0038

    .line 22
    .line 23
    .line 24
    invoke-static {p0, p1}, Landroidx/databinding/g;->e(Lk/d;I)Landroidx/databinding/ViewDataBinding;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lq8/G;

    .line 29
    .line 30
    iget-object v0, p1, Lq8/G;->b0:Landroid/view/SurfaceView;

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    invoke-virtual {v0, v3}, Landroid/view/SurfaceView;->setSecure(Z)V

    .line 34
    .line 35
    .line 36
    new-instance v0, Lp1/i1$b;

    .line 37
    .line 38
    invoke-direct {v0, p0}, Lp1/i1$b;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 39
    .line 40
    .line 41
    iget-object v4, p1, Lq8/G;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 42
    .line 43
    invoke-virtual {v4, v0}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Lcom/apple/android/music/player2/FullScreenVideoActivity$e;

    .line 47
    .line 48
    invoke-direct {v0, p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity$e;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 49
    .line 50
    .line 51
    new-instance v5, LH0/h;

    .line 52
    .line 53
    const v6, 0x28f81e95

    .line 54
    .line 55
    .line 56
    invoke-direct {v5, v6, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v5}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p1, Lq8/G;->Z:Landroidx/media3/ui/SubtitleView;

    .line 63
    .line 64
    const-string v4, "subtitlesView"

    .line 65
    .line 66
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :try_start_0
    invoke-virtual {v0, v2}, Landroidx/media3/ui/SubtitleView;->setViewType(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    invoke-virtual {v0, v3}, Landroidx/media3/ui/SubtitleView;->setViewType(I)V

    .line 74
    .line 75
    .line 76
    :goto_0
    sget-object v2, Lbc/g;->K:Ljava/util/List;

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Landroidx/media3/ui/SubtitleView;->setCustomTypefaceUris(Ljava/util/List;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    const v4, 0x7f07060d

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getFloat(I)F

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    const v5, 0x7f07060c

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getFloat(I)F

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    const v6, 0x7f07060e

    .line 108
    .line 109
    .line 110
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getFloat(I)F

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    const v7, 0x7f07060b

    .line 119
    .line 120
    .line 121
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getFloat(I)F

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    iput v2, v0, Landroidx/media3/ui/SubtitleView;->f:F

    .line 126
    .line 127
    iput v4, v0, Landroidx/media3/ui/SubtitleView;->g:F

    .line 128
    .line 129
    iput v5, v0, Landroidx/media3/ui/SubtitleView;->h:F

    .line 130
    .line 131
    iput v6, v0, Landroidx/media3/ui/SubtitleView;->j:F

    .line 132
    .line 133
    invoke-virtual {v0}, Landroidx/media3/ui/SubtitleView;->a()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    const v4, 0x7f07060f

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getFloat(I)F

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    invoke-virtual {v0, v2}, Landroidx/media3/ui/SubtitleView;->setBackgroundRadius(F)V

    .line 148
    .line 149
    .line 150
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 151
    .line 152
    iget-object p1, p1, Lq8/G;->b0:Landroid/view/SurfaceView;

    .line 153
    .line 154
    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    new-instance v0, Lcom/apple/android/music/player2/d;

    .line 159
    .line 160
    invoke-direct {v0, p0}, Lcom/apple/android/music/player2/d;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 161
    .line 162
    .line 163
    invoke-interface {p1, v0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    sget-object v0, Landroid/provider/Settings$System;->CONTENT_URI:Landroid/net/Uri;

    .line 171
    .line 172
    iget-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->k0:Lai/t;

    .line 173
    .line 174
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    check-cast v2, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;

    .line 179
    .line 180
    invoke-virtual {p1, v0, v3, v2}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 181
    .line 182
    .line 183
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    new-instance v0, Lcom/apple/android/music/player2/e;

    .line 188
    .line 189
    const/4 v2, 0x0

    .line 190
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/player2/e;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V

    .line 191
    .line 192
    .line 193
    const/4 v3, 0x3

    .line 194
    invoke-static {p1, v2, v2, v0, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 195
    .line 196
    .line 197
    iget-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 198
    .line 199
    if-eqz p1, :cond_3

    .line 200
    .line 201
    new-instance v0, LGf/m;

    .line 202
    .line 203
    const/4 v4, 0x2

    .line 204
    invoke-direct {v0, p0, v4}, LGf/m;-><init>(Ljava/lang/Object;I)V

    .line 205
    .line 206
    .line 207
    iget-object p1, p1, Lq8/G;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 208
    .line 209
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 210
    .line 211
    .line 212
    const-string p1, "audio"

    .line 213
    .line 214
    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    instance-of v0, p1, Landroid/media/AudioManager;

    .line 219
    .line 220
    if-eqz v0, :cond_0

    .line 221
    .line 222
    check-cast p1, Landroid/media/AudioManager;

    .line 223
    .line 224
    goto :goto_1

    .line 225
    :cond_0
    move-object p1, v2

    .line 226
    :goto_1
    if-eqz p1, :cond_1

    .line 227
    .line 228
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->T(Landroid/media/AudioManager;)V

    .line 229
    .line 230
    .line 231
    :cond_1
    invoke-static {}, Lja/l;->a()LQj/b0;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    invoke-static {p1, v2, v3}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    new-instance v0, LU5/N;

    .line 240
    .line 241
    const/4 v4, 0x6

    .line 242
    invoke-direct {v0, p0, v4}, LU5/N;-><init>(Ljava/lang/Object;I)V

    .line 243
    .line 244
    .line 245
    new-instance v4, Lcom/apple/android/music/player2/FullScreenVideoActivity$sam$androidx_lifecycle_Observer$0;

    .line 246
    .line 247
    invoke-direct {v4, v0}, Lcom/apple/android/music/player2/FullScreenVideoActivity$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p1, p0, v4}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 251
    .line 252
    .line 253
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    new-instance v0, Lcom/apple/android/music/player2/f;

    .line 258
    .line 259
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/player2/f;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Lkotlin/coroutines/Continuation;)V

    .line 260
    .line 261
    .line 262
    invoke-static {p1, v2, v2, v0, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 263
    .line 264
    .line 265
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->m0:Lcom/apple/android/music/player2/FullScreenVideoActivity$b;

    .line 270
    .line 271
    invoke-virtual {p1, v1, v0, v1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 283
    .line 284
    .line 285
    move-result-object p0

    .line 286
    new-instance v0, Lx2/v;

    .line 287
    .line 288
    invoke-direct {v0, p0}, Lx2/v;-><init>(Landroid/view/View;)V

    .line 289
    .line 290
    .line 291
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 292
    .line 293
    const/16 v1, 0x23

    .line 294
    .line 295
    if-lt p0, v1, :cond_2

    .line 296
    .line 297
    new-instance p0, Lx2/W$c;

    .line 298
    .line 299
    invoke-direct {p0, p1, v0}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 300
    .line 301
    .line 302
    goto :goto_2

    .line 303
    :cond_2
    new-instance p0, Lx2/W$a;

    .line 304
    .line 305
    invoke-direct {p0, p1, v0}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 306
    .line 307
    .line 308
    :goto_2
    invoke-virtual {p0}, Lx2/W$a;->c()V

    .line 309
    .line 310
    .line 311
    const/16 p1, 0x207

    .line 312
    .line 313
    iget-object p0, p0, Lx2/W$a;->a:Landroid/view/WindowInsetsController;

    .line 314
    .line 315
    invoke-interface {p0, p1}, Landroid/view/WindowInsetsController;->hide(I)V

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :cond_3
    const-string p0, "binding"

    .line 320
    .line 321
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    throw v2
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Lk/d;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->e0:Lai/t;

    .line 9
    .line 10
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, LJ4/x$a;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 17
    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->d0:Lai/t;

    .line 22
    .line 23
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lz3/F$c;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, LJ4/B;->m(Lz3/F$c;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->k0:Lai/t;

    .line 37
    .line 38
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->m0:Lcom/apple/android/music/player2/FullScreenVideoActivity$b;

    .line 52
    .line 53
    invoke-virtual {v0, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/t;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->h0:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->Z(Landroid/view/Surface;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/t;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->g0:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, Lq8/G;->b0:Landroid/view/SurfaceView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->Z(Landroid/view/Surface;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    const-string p0, "binding"

    .line 27
    .line 28
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    throw p0

    .line 33
    :cond_1
    return-void
.end method

.method public final onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Lk/d;->onStart()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lia/a;->a:Lia/a;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->V(LJ4/x;)V

    .line 15
    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->g0:Z

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->j0:Lq8/G;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, v0, Lq8/G;->b0:Landroid/view/SurfaceView;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->Z(Landroid/view/Surface;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const-string p0, "binding"

    .line 40
    .line 41
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v1

    .line 45
    :cond_1
    invoke-static {p0}, Lia/a;->a(Lia/a$a;)V

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lia/a;->b()V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    const-string v0, "captioning"

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    instance-of v2, v0, Landroid/view/accessibility/CaptioningManager;

    .line 58
    .line 59
    if-eqz v2, :cond_3

    .line 60
    .line 61
    move-object v1, v0

    .line 62
    check-cast v1, Landroid/view/accessibility/CaptioningManager;

    .line 63
    .line 64
    :cond_3
    if-eqz v1, :cond_4

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {v1}, Landroid/view/accessibility/CaptioningManager;->getUserStyle()Landroid/view/accessibility/CaptioningManager$CaptionStyle;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v2, "getUserStyle(...)"

    .line 75
    .line 76
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Landroid/view/accessibility/CaptioningManager;->getFontScale()F

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setCaptionStyle(Landroid/view/accessibility/CaptioningManager$CaptionStyle;Ljava/lang/Float;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    return-void
.end method

.method public final onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lk/d;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->d0:Lai/t;

    .line 11
    .line 12
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lz3/F$c;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LJ4/B;->m(Lz3/F$c;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-static {p0}, Lia/a;->f(Lia/a$a;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

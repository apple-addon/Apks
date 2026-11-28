.class public final Lcom/apple/android/music/common/activity/PlayerActivity$l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/activity/PlayerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "l"
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/apple/android/music/common/activity/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->b:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->b:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/apple/android/music/common/activity/PlayerActivity;->l1:Z

    .line 4
    .line 5
    if-eqz v1, :cond_6

    .line 6
    .line 7
    iget-boolean p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->a:Z

    .line 8
    .line 9
    if-eqz p0, :cond_6

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    iput-boolean p0, v0, Lcom/apple/android/music/common/activity/PlayerActivity;->l1:Z

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const v1, 0x7f0a08c5

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v1}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    instance-of v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 26
    .line 27
    if-eqz v1, :cond_4

    .line 28
    .line 29
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->n1()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_3

    .line 36
    .line 37
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 38
    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    iget v1, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v1, -0x1

    .line 45
    :goto_0
    const/4 v2, 0x1

    .line 46
    if-ne v1, v2, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 50
    .line 51
    iget-object v1, v1, Lq8/Z4;->a0:Lq8/V9;

    .line 52
    .line 53
    iget-object v1, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/apple/android/music/player/NowPlayingContentView;->getVideoDisplay()Landroid/view/TextureView;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    new-instance v2, Landroid/view/Surface;

    .line 66
    .line 67
    invoke-direct {v2, v1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    const/4 v2, 0x0

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k1()Landroid/view/Surface;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    :goto_2
    if-eqz v2, :cond_5

    .line 78
    .line 79
    invoke-virtual {p0, v2}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->u1(Landroid/view/Surface;)V

    .line 80
    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_4
    sget-object v1, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 84
    .line 85
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    new-instance p0, Ljava/lang/ClassCastException;

    .line 89
    .line 90
    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 94
    .line 95
    .line 96
    :cond_5
    :goto_3
    new-instance p0, Landroid/content/Intent;

    .line 97
    .line 98
    const-class v1, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 99
    .line 100
    invoke-direct {p0, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 101
    .line 102
    .line 103
    const-string v1, "startEnterTransition"

    .line 104
    .line 105
    const v2, 0x7f01000c

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 109
    .line 110
    .line 111
    const-string v1, "startExitTransition"

    .line 112
    .line 113
    const v2, 0x7f01000d

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 117
    .line 118
    .line 119
    sget v1, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 120
    .line 121
    const v1, 0x7f0a0406

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/common/activity/PlayerActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 125
    .line 126
    .line 127
    :cond_6
    return-void
.end method

.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 6

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x5

    .line 3
    const/4 v2, 0x1

    .line 4
    filled-new-array {v0, v1, v2}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object p2, p2, Lz3/F$b;->a:Lz3/q;

    .line 9
    .line 10
    invoke-virtual {p2, v0}, Lz3/q;->a([I)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_5

    .line 15
    .line 16
    invoke-interface {p1}, Lz3/F;->c()Lz3/w;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const/4 v0, 0x0

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    move p2, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move p2, v0

    .line 26
    :goto_0
    invoke-interface {p1}, Lz3/F;->getPlaybackState()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iget-object v3, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->b:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 31
    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    iget-object v4, v3, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 35
    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    iget-object v4, v3, Lcom/apple/android/music/common/activity/PlayerActivity;->a1:LKh/b$a;

    .line 39
    .line 40
    sget-object v5, Lcom/apple/android/music/common/activity/PlayerActivity$m;->HIDE_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 41
    .line 42
    invoke-virtual {v4, v5}, LKh/b$a;->c(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget-object v4, v3, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 47
    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    iget-boolean v4, v3, Lcom/apple/android/music/common/activity/PlayerActivity;->g1:Z

    .line 51
    .line 52
    if-nez v4, :cond_2

    .line 53
    .line 54
    iget-object v4, v3, Lcom/apple/android/music/common/activity/PlayerActivity;->a1:LKh/b$a;

    .line 55
    .line 56
    sget-object v5, Lcom/apple/android/music/common/activity/PlayerActivity$m;->SHOW_MINI_PLAYER:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 57
    .line 58
    invoke-virtual {v4, v5}, LKh/b$a;->c(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_1
    if-eqz p2, :cond_4

    .line 62
    .line 63
    invoke-interface {p1}, Lz3/F;->O()Lz3/W;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    iget p2, p2, Lz3/W;->a:I

    .line 68
    .line 69
    if-eqz p2, :cond_3

    .line 70
    .line 71
    invoke-interface {p1}, Lz3/F;->O()Lz3/W;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    iget p2, p2, Lz3/W;->b:I

    .line 76
    .line 77
    if-eqz p2, :cond_3

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move v2, v0

    .line 81
    :goto_2
    iput-boolean v2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->a:Z

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity$l;->i()V

    .line 84
    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->a:Z

    .line 88
    .line 89
    :goto_3
    invoke-interface {p1}, Lz3/F;->getPlayWhenReady()Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    invoke-static {v1, p0}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    iget-object p1, v3, Lcom/apple/android/music/common/activity/PlayerActivity;->m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 98
    .line 99
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const/16 p2, 0x28

    .line 104
    .line 105
    invoke-virtual {p1, p2, p0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->b:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 4
    .line 5
    iget-boolean v1, v0, Lcom/apple/android/music/common/activity/PlayerActivity;->l1:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity$l;->i()V

    .line 8
    .line 9
    .line 10
    iget-object p0, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const-string v1, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    const-string p0, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 23
    .line 24
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v1, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    iget-object p1, v0, Lcom/apple/android/music/common/activity/PlayerActivity;->m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 37
    .line 38
    const/16 v3, 0x29

    .line 39
    .line 40
    invoke-virtual {p1, v3, p0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, v0, Lcom/apple/android/music/common/activity/PlayerActivity;->m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 44
    .line 45
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const/16 v0, 0x27

    .line 50
    .line 51
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public final onPlayerError(Lz3/D;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "com.apple.android.music.playback.event.PLAYBACK_ERROR"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->b:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/PlayerActivity;->f1(Lcom/apple/android/music/playback/model/MediaPlayerException;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, Lcom/apple/android/music/utils/B0;->t(Lcom/apple/android/music/playback/model/MediaPlayerException;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->s(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_0
    sget-object p1, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 71
    .line 72
    invoke-static {p0}, Lja/u0;->m(Ljava/util/ArrayList;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :catch_0
    sget-object p0, Lcom/apple/android/music/common/activity/PlayerActivity;->p1:Lcom/apple/android/music/common/activity/PlayerActivity$m;

    .line 77
    .line 78
    :cond_1
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->b:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->getMediaBrowser()LJ4/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, LJ4/B;->c()Lz3/w;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget v0, p1, Lz3/W;->a:I

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget p1, p1, Lz3/W;->b:I

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    :goto_0
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$l;->a:Z

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity$l;->i()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

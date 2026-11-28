.class public final Lcom/apple/android/music/common/fragment/MusicContentFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/fragment/MusicContentFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public a:Z

.field public b:LNj/J0;

.field public c:LNj/J0;

.field public final synthetic d:Lcom/apple/android/music/common/fragment/MusicContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 5
    .line 6
    return-void
.end method

.method public static final i(Lcom/apple/android/music/common/fragment/MusicContentFragment$c;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, LM9/p;->a:LM9/p;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget-boolean v0, LM9/p;->e:Z

    .line 10
    .line 11
    if-eqz v0, :cond_6

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->a:Z

    .line 14
    .line 15
    if-eqz v0, :cond_6

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    sput-boolean v0, LM9/p;->e:Z

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->n1()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    iget v1, v1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v1, -0x1

    .line 42
    :goto_0
    const/4 v2, 0x1

    .line 43
    if-ne v1, v2, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 47
    .line 48
    iget-object v1, v1, Lq8/Z4;->a0:Lq8/V9;

    .line 49
    .line 50
    iget-object v1, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/player/NowPlayingContentView;->getVideoDisplay()Landroid/view/TextureView;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    new-instance v2, Landroid/view/Surface;

    .line 63
    .line 64
    invoke-direct {v2, v1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    const/4 v2, 0x0

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k1()Landroid/view/Surface;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    :goto_2
    if-eqz v2, :cond_5

    .line 75
    .line 76
    invoke-virtual {v0, v2}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->u1(Landroid/view/Surface;)V

    .line 77
    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 81
    .line 82
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 83
    .line 84
    .line 85
    :cond_5
    :goto_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v0, :cond_6

    .line 90
    .line 91
    new-instance v1, Landroid/content/Intent;

    .line 92
    .line 93
    const-class v2, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 94
    .line 95
    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 96
    .line 97
    .line 98
    new-instance v2, Lk2/d$a;

    .line 99
    .line 100
    const v3, 0x7f01000c

    .line 101
    .line 102
    .line 103
    const v4, 0x7f01000d

    .line 104
    .line 105
    .line 106
    invoke-static {v0, v3, v4}, Landroid/app/ActivityOptions;->makeCustomAnimation(Landroid/content/Context;II)Landroid/app/ActivityOptions;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-direct {v2, v0}, Lk2/d$a;-><init>(Landroid/app/ActivityOptions;)V

    .line 111
    .line 112
    .line 113
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->T:Lh/c;

    .line 114
    .line 115
    invoke-virtual {p0, v1, v2}, Lh/c;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    return-void
.end method


# virtual methods
.method public final j(Lz3/y;)V
    .locals 3

    .line 1
    const-string v0, "mediaMetadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->L:Landroidx/lifecycle/d0;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 20
    .line 21
    const-string v1, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/16 v2, 0x29

    .line 28
    .line 29
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 37
    .line 38
    const-string v0, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/16 v0, 0x27

    .line 49
    .line 50
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 7

    .line 1
    const-string v0, "player"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    const/4 v1, 0x5

    .line 8
    filled-new-array {v0, v1}, [I

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object p2, p2, Lz3/F$b;->a:Lz3/q;

    .line 13
    .line 14
    invoke-virtual {p2, v0}, Lz3/q;->a([I)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_6

    .line 19
    .line 20
    invoke-interface {p1}, Lz3/F;->c()Lz3/w;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const/4 v0, 0x0

    .line 25
    const/4 v1, 0x1

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    move p2, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move p2, v0

    .line 31
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->b:LNj/J0;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {v2, v3}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 40
    .line 41
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    new-instance v5, Lcom/apple/android/music/common/fragment/l;

    .line 46
    .line 47
    invoke-direct {v5, v2, p2, v3}, Lcom/apple/android/music/common/fragment/l;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;ZLkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    const/4 v6, 0x3

    .line 51
    invoke-static {v4, v3, v3, v5, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    iput-object v4, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->b:LNj/J0;

    .line 56
    .line 57
    if-eqz p2, :cond_4

    .line 58
    .line 59
    invoke-interface {p1}, Lz3/F;->O()Lz3/W;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    iget p2, p2, Lz3/W;->a:I

    .line 64
    .line 65
    if-eqz p2, :cond_2

    .line 66
    .line 67
    invoke-interface {p1}, Lz3/F;->O()Lz3/W;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    iget p2, p2, Lz3/W;->b:I

    .line 72
    .line 73
    if-eqz p2, :cond_2

    .line 74
    .line 75
    move v0, v1

    .line 76
    :cond_2
    iput-boolean v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->a:Z

    .line 77
    .line 78
    invoke-interface {p1}, Lz3/F;->getPlayWhenReady()Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-eqz p2, :cond_5

    .line 83
    .line 84
    iget-object p2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->c:LNj/J0;

    .line 85
    .line 86
    if-eqz p2, :cond_3

    .line 87
    .line 88
    invoke-virtual {p2, v3}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    new-instance v0, Lcom/apple/android/music/common/fragment/m;

    .line 96
    .line 97
    invoke-direct {v0, v2, p0, v3}, Lcom/apple/android/music/common/fragment/m;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lcom/apple/android/music/common/fragment/MusicContentFragment$c;Lkotlin/coroutines/Continuation;)V

    .line 98
    .line 99
    .line 100
    invoke-static {p2, v3, v3, v0, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->c:LNj/J0;

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    iput-boolean v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->a:Z

    .line 108
    .line 109
    :cond_5
    :goto_1
    iget-object p0, v2, Lcom/apple/android/music/common/fragment/MusicContentFragment;->L:Landroidx/lifecycle/d0;

    .line 110
    .line 111
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 116
    .line 117
    invoke-interface {p1}, Lz3/F;->getPlaybackState()I

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    invoke-interface {p1}, Lz3/F;->getPlayWhenReady()Z

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    invoke-static {p2, p1}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const/16 p2, 0x28

    .line 134
    .line 135
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_6
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 1

    .line 1
    const-string v0, "mediaMetadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->j(Lz3/y;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onPlayerError(Lz3/D;)V
    .locals 3

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    instance-of v0, p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object p1, v1

    .line 19
    :goto_0
    if-nez p1, :cond_1

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/16 v2, 0xe

    .line 37
    .line 38
    if-eq v0, v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    instance-of v0, v0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 45
    .line 46
    if-eqz v0, :cond_7

    .line 47
    .line 48
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$c;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-nez p0, :cond_3

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {p0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    invoke-static {p0}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_5

    .line 84
    .line 85
    invoke-static {}, Lja/u0;->a()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-nez v2, :cond_5

    .line 90
    .line 91
    const/4 v2, 0x1

    .line 92
    goto :goto_1

    .line 93
    :cond_5
    const/4 v2, 0x0

    .line 94
    :goto_1
    if-nez v0, :cond_6

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-static {p0, p1, v1}, Lgc/d;->j(Landroid/content/Context;ILcom/apple/android/music/amplify/AmplifyRedeemCodeFragment$a;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_6
    if-eqz v2, :cond_7

    .line 105
    .line 106
    invoke-static {p0}, Lgc/d;->k(Landroid/content/Context;)V

    .line 107
    .line 108
    .line 109
    :cond_7
    :goto_2
    return-void
.end method

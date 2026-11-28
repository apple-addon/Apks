.class public Lcom/auraudio/music/Activity/StreamGenreInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/h0$a;
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final i:Ljava/lang/String; = "genre"


# instance fields
.field public a:Lt5/h0;

.field public b:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/String;

.field public e:Landroid/widget/TextView;

.field public f:Lcom/auraudio/music/ui/fragment/R1;

.field public g:Ljava/lang/String;

.field public h:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->c:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic A3(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->F3(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)Lt5/h0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 2
    .line 3
    return-object p0
.end method

.method private static D3(Ljava/util/List;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 25
    .line 26
    invoke-static {v0, v2}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->H3(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    return v1

    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 p0, -0x1

    .line 37
    return p0
.end method

.method private static E3(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_4

    .line 18
    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-static {v0, p2}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->H3(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_3

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 46
    .line 47
    :goto_0
    const/4 v0, 0x1

    .line 48
    invoke-static {p0, p1, p2, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    .line 49
    .line 50
    .line 51
    return v0

    .line 52
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 53
    .line 54
    .line 55
    :cond_4
    :goto_1
    return v1
.end method

.method private static F3(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "][uri="

    .line 5
    .line 6
    invoke-virtual {p3, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, -0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    const-string v2, "][startLocation="

    .line 15
    .line 16
    invoke-virtual {p3, v2, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-ne v2, v1, :cond_2

    .line 21
    .line 22
    return-void

    .line 23
    :cond_2
    add-int/lit8 v0, v0, 0x6

    .line 24
    .line 25
    invoke-virtual {p3, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    if-eqz p1, :cond_4

    .line 30
    .line 31
    if-nez p0, :cond_3

    .line 32
    .line 33
    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_3

    .line 38
    .line 39
    const/4 p0, 0x0

    .line 40
    goto :goto_0

    .line 41
    :cond_3
    const/16 p0, 0x8

    .line 42
    .line 43
    :goto_0
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    :cond_4
    return-void
.end method

.method private G3()V
    .locals 4

    .line 1
    const v0, 0x7f0a06f2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-direct {v1, p0, v2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const v1, 0x7f0d01a5

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const v1, 0x7f0d01a2

    .line 31
    .line 32
    .line 33
    :goto_0
    new-instance v2, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->c:Ljava/util/List;

    .line 36
    .line 37
    invoke-direct {v2, p0, p0, v1, v3}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$b;-><init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;Landroid/content/Context;ILjava/util/List;)V

    .line 38
    .line 39
    .line 40
    iput-object v2, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->b:LK6/a;

    .line 41
    .line 42
    new-instance v1, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$c;

    .line 43
    .line 44
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$c;-><init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v1}, LK6/b;->setOnItemClickListener(LK6/b$c;)V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->b:LK6/a;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 53
    .line 54
    .line 55
    const v1, 0x7f0a045a

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 63
    .line 64
    new-instance v2, Lcom/auraudio/music/Activity/A3;

    .line 65
    .line 66
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Activity/A3;-><init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;Landroidx/recyclerview/widget/RecyclerView;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$d;

    .line 73
    .line 74
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$d;-><init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;Lcom/auraudio/music/ui/widgets/PlayPositioningView;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;

    .line 81
    .line 82
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$e;-><init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method private static H3(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->getInstance()Lcom/auraudio/music/smartplayer/online/stream/StreamManager;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1, p0}, Lcom/auraudio/music/smartplayer/online/stream/StreamManager;->isStreamAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    return v0

    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-nez p0, :cond_2

    .line 29
    .line 30
    return v0

    .line 31
    :cond_2
    const-string v1, "][uri="

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/4 v2, -0x1

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    return v0

    .line 41
    :cond_3
    const-string v3, "][startLocation="

    .line 42
    .line 43
    invoke-virtual {p0, v3, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-ne v3, v2, :cond_4

    .line 48
    .line 49
    return v0

    .line 50
    :cond_4
    add-int/lit8 v1, v1, 0x6

    .line 51
    .line 52
    invoke-virtual {p0, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    iget-object p1, p1, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p1, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    return p0

    .line 63
    :catch_0
    move-exception p0

    .line 64
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    return v0
.end method

.method private synthetic I3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private L3()V
    .locals 0

    .line 1
    return-void
.end method

.method public static M3(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "genre"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private N3(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getLanShowValue(Landroid/content/Context;Z)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    const v0, 0x7f0a01c8

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/FrameLayout;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x8

    .line 35
    .line 36
    :cond_2
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->h:Lcom/auraudio/music/widget/m;

    .line 40
    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->H0()V

    .line 44
    .line 45
    .line 46
    :cond_4
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->h:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->h:Lcom/auraudio/music/widget/m;

    .line 11
    .line 12
    const v0, 0x7f0a01c8

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/FrameLayout;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->h:Lcom/auraudio/music/widget/m;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->N3(Landroid/content/res/Configuration;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->h:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->h:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->K3(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V

    return-void
.end method

.method private v2()V
    .locals 5

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/StreamGenreInfoActivityPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lt5/h0;->getView(Lt5/h0$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "genre"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->d:Ljava/lang/String;

    .line 22
    .line 23
    const v0, 0x7f0a0489

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/TextView;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->d:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f0a0122

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lcom/auraudio/music/Activity/y3;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/y3;-><init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 50
    .line 51
    .line 52
    const v0, 0x7f0a048d

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    const v2, 0x7f0a0a20

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    const v3, 0x7f0a0a23

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Landroid/widget/TextView;

    .line 78
    .line 79
    iput-object v3, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->e:Landroid/widget/TextView;

    .line 80
    .line 81
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    iget-object v3, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->e:Landroid/widget/TextView;

    .line 89
    .line 90
    invoke-virtual {v3, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 94
    .line 95
    .line 96
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v3, v2, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 101
    .line 102
    .line 103
    const v1, 0x7f0a0a1e

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const/4 v1, 0x4

    .line 111
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 112
    .line 113
    .line 114
    const v0, 0x7f0a0826

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 122
    .line 123
    new-instance v1, Lcom/auraudio/music/Activity/z3;

    .line 124
    .line 125
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/z3;-><init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V

    .line 129
    .line 130
    .line 131
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->G3()V

    .line 132
    .line 133
    .line 134
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->L3()V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 138
    .line 139
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 140
    .line 141
    .line 142
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->initBottomPlayBar()V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->f:Lcom/auraudio/music/ui/fragment/R1;

    .line 146
    .line 147
    if-nez v0, :cond_0

    .line 148
    .line 149
    new-instance v0, Lcom/auraudio/music/ui/fragment/R1;

    .line 150
    .line 151
    iget-object v1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->b:LK6/a;

    .line 152
    .line 153
    new-instance v2, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$a;

    .line 154
    .line 155
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity$a;-><init>(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)V

    .line 156
    .line 157
    .line 158
    invoke-direct {v0, p0, v1, v2}, Lcom/auraudio/music/ui/fragment/R1;-><init>(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$g;Lcom/auraudio/music/ui/fragment/R1$c;)V

    .line 159
    .line 160
    .line 161
    iput-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->f:Lcom/auraudio/music/ui/fragment/R1;

    .line 162
    .line 163
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->f:Lcom/auraudio/music/ui/fragment/R1;

    .line 164
    .line 165
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/R1;->b()V

    .line 166
    .line 167
    .line 168
    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->I3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->J3()V

    return-void
.end method

.method private x(I)V
    .locals 4

    .line 1
    const v0, 0x7f0a0a21

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v2, 0x7f1306e6

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v2, 0x1

    .line 26
    new-array v2, v2, [Ljava/lang/Object;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    aput-object p1, v2, v3

    .line 30
    .line 31
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/StreamGenreInfoActivity;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z3(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->E3(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public C3()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic J3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/h0;->refreshData()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic K3(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->q()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->D3(Ljava/util/List;)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, -0x1

    .line 10
    if-ne v0, p2, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public a(Z)V
    .locals 1

    .line 1
    const v0, 0x7f0a0826

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public clearData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->b:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->c:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->x(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public f(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->b:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->b:LK6/a;

    .line 7
    .line 8
    invoke-virtual {p1}, LK6/b;->getDatas()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->x(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public m(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "mLoadingUuid:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->g:Ljava/lang/String;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->b:LK6/a;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 10
    .line 11
    invoke-interface {p1}, Lt5/h0;->onClickPlayRandomButton()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 16
    .line 17
    invoke-interface {p1}, Lt5/h0;->onClickPlayAllMusicButton()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 22
    .line 23
    invoke-interface {p1}, Lt5/h0;->onClickChangeSortButton()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/h0;->onClickBatchModeButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 34
    .line 35
    invoke-interface {p1}, Lt5/h0;->onClickBackButton()V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void

    .line 39
    :sswitch_data_0
    .sparse-switch
        0x7f0a0122 -> :sswitch_4
        0x7f0a03e5 -> :sswitch_3
        0x7f0a03e6 -> :sswitch_2
        0x7f0a0a20 -> :sswitch_1
        0x7f0a0a23 -> :sswitch_0
    .end sparse-switch
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->N3(Landroid/content/res/Configuration;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const p1, 0x7f0d027d

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const p1, 0x7f0d027c

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->v2()V

    .line 24
    .line 25
    .line 26
    const p1, 0x7f0a0488

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LH6/a;->e()LH6/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, LH6/a;->a()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->f:Lcom/auraudio/music/ui/fragment/R1;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/R1;->e()V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->g:Ljava/lang/String;

    .line 22
    .line 23
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/h0;->onPause()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/h0;->onResume()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/h0;->onStart()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->a:Lt5/h0;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/h0;->onStop()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public q()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamGenreInfoActivity;->b:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LK6/b;->getDatas()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    return-void
.end method

.method public s(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public u(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 0

    .line 1
    return-void
.end method

.method public updateCover(Landroid/graphics/Bitmap;)V
    .locals 0

    return-void
.end method

.method public updateUI()V
    .locals 0

    return-void
.end method

.method public v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public w(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    return-void
.end method

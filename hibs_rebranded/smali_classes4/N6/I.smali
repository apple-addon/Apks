.class public LN6/I;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN6/I$e;
    }
.end annotation


# static fields
.field public static final p:Ljava/lang/String; = "floatingLyricPosX"

.field public static final q:Ljava/lang/String; = "floatingLyricPosY"

.field public static final r:Ljava/lang/String; = "floatingLyricSP_WINDOW_LOCKED"

.field public static final s:Ljava/lang/String; = "floatingLyricSP_LYRIC_COLOR"

.field public static final t:Ljava/lang/String; = "floatingLyricSP_LYRIC_FONT_SIZE"

.field public static final u:Ljava/lang/String; = "floatingLyricSP_ENABLED"

.field public static final v:I = 0x19


# instance fields
.field public a:Lf7/k;

.field public b:Lg7/d;

.field public final c:Ljava/lang/Runnable;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public final f:Ljava/lang/Runnable;

.field public g:Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;

.field public final h:LN6/S$d;

.field public i:Loa/c;

.field public j:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public k:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LN6/L;",
            ">;"
        }
    .end annotation
.end field

.field public l:I

.field public m:Z

.field public n:J

.field public o:Landroid/database/ContentObserver;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LN6/w;

    invoke-direct {v0, p0}, LN6/w;-><init>(LN6/I;)V

    iput-object v0, p0, LN6/I;->c:Ljava/lang/Runnable;

    .line 4
    new-instance v0, LN6/x;

    invoke-direct {v0, p0}, LN6/x;-><init>(LN6/I;)V

    iput-object v0, p0, LN6/I;->f:Ljava/lang/Runnable;

    .line 5
    new-instance v0, LN6/I$b;

    invoke-direct {v0, p0}, LN6/I$b;-><init>(LN6/I;)V

    iput-object v0, p0, LN6/I;->h:LN6/S$d;

    const-wide/16 v0, 0x0

    .line 6
    iput-wide v0, p0, LN6/I;->n:J

    return-void
.end method

.method public synthetic constructor <init>(LN6/I$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LN6/I;-><init>()V

    return-void
.end method

.method public static F()LN6/I;
    .locals 1

    .line 1
    invoke-static {}, LN6/I$e;->a()LN6/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic a(LN6/I;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN6/I;->b0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LN6/I;[IILf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LN6/I;->R([IILf7/k;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LN6/I;Lf7/k;Landroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->W(Lf7/k;Landroid/widget/FrameLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c0(Landroid/widget/ImageButton;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f0804af

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const v1, 0x7f0804b1

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method

.method public static synthetic d(LN6/I;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN6/I;->a0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LN6/I;Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->U(Lf7/k;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LN6/I;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->P(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(LN6/I;Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->Q(Lf7/k;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(Landroid/widget/ImageButton;)V
    .locals 0

    .line 1
    invoke-static {p0}, LN6/I;->c0(Landroid/widget/ImageButton;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(LN6/I;Lf7/k;Landroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->Y(Lf7/k;Landroid/widget/FrameLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(LN6/I;Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->T(Lf7/k;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(LN6/I;Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->V(Lf7/k;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(LN6/I;Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->Z(Lf7/k;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(LN6/I;Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->S(Lf7/k;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(LN6/I;Lf7/k;Landroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->X(Lf7/k;Landroid/widget/FrameLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(LN6/I;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LN6/I;->k:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic p(LN6/I;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN6/I;->y(I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic q(LN6/I;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN6/I;->t0(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(LN6/I;)Lf7/k;
    .locals 0

    .line 1
    iget-object p0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic s(LN6/I;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN6/I;->m0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t(LN6/I;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LN6/I;->r0(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(LN6/I;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    .line 1
    iget-object p0, p0, LN6/I;->j:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic v(LN6/I;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    .line 1
    iput-object p1, p0, LN6/I;->j:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic w(LN6/I;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN6/I;->D()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "activity"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/app/ActivityManager;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/ActivityManager;->getRunningTasks(I)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/app/ActivityManager$RunningTaskInfo;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/media/api/util/b;->a(Landroid/app/ActivityManager$RunningTaskInfo;)Landroid/content/ComponentName;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/Activity/A0;->a(Landroid/app/ActivityManager$RunningTaskInfo;)Landroid/content/ComponentName;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    return v0
.end method

.method public final B()V
    .locals 4

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const v1, 0x7f0a0729

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/16 v1, 0x8

    .line 18
    .line 19
    if-ne v0, v1, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 23
    .line 24
    invoke-virtual {v0}, Lf7/k;->o()Landroid/os/Handler;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, LN6/I;->c:Ljava/lang/Runnable;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 34
    .line 35
    invoke-virtual {v0}, Lf7/k;->o()Landroid/os/Handler;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v1, p0, LN6/I;->c:Ljava/lang/Runnable;

    .line 40
    .line 41
    const-wide/16 v2, 0x1388

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final C()V
    .locals 1

    .line 1
    iget-object v0, p0, LN6/I;->i:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LN6/I;->i:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final D()V
    .locals 5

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget v1, p0, LN6/I;->l:I

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    iget-object v1, p0, LN6/I;->k:Ljava/util/Map;

    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, LN6/I;->g0(Ljava/util/Map;I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/4 v1, -0x1

    .line 23
    const-string v2, ""

    .line 24
    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v2, v2}, LN6/I;->r0(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    :try_start_0
    iget-object v1, p0, LN6/I;->k:Ljava/util/Map;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-interface {v1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    iget-object v1, p0, LN6/I;->k:Ljava/util/Map;

    .line 46
    .line 47
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, LN6/L;

    .line 56
    .line 57
    iget-object v1, v1, LN6/L;->d:Ljava/lang/String;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    move-object v1, v2

    .line 63
    :goto_0
    iget-object v3, p0, LN6/I;->k:Ljava/util/Map;

    .line 64
    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    add-int/lit8 v0, v0, 0x1

    .line 68
    .line 69
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-interface {v3, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_2

    .line 78
    .line 79
    iget-object v2, p0, LN6/I;->k:Ljava/util/Map;

    .line 80
    .line 81
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, LN6/L;

    .line 90
    .line 91
    iget-object v2, v0, LN6/L;->d:Ljava/lang/String;

    .line 92
    .line 93
    :cond_2
    invoke-virtual {p0, v1, v2}, LN6/I;->r0(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    :goto_2
    return-void
.end method

.method public final E()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LN6/I;->N()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    invoke-virtual {p0, v0, v0}, LN6/I;->r0(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, LN6/I;->C()V

    .line 13
    .line 14
    .line 15
    const-wide/16 v0, 0x1f4

    .line 16
    .line 17
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 18
    .line 19
    invoke-static {v0, v1, v2}, Lja/B;->interval(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, LN6/I$c;

    .line 32
    .line 33
    invoke-direct {v1, p0}, LN6/I$c;-><init>(LN6/I;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, LN6/I;->i:Loa/c;

    .line 41
    .line 42
    return-void
.end method

.method public G()V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lf7/k;->o()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LN6/I;->c:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 15
    .line 16
    invoke-virtual {v0}, Lf7/k;->f()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LN6/I;->p0()V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, LN6/I;->C()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, LN6/I;->n0()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, LN6/I;->o0()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public H()V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lf7/k;->o()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LN6/I;->f:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, LN6/I;->G()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final I()V
    .locals 7

    .line 1
    iget-object v0, p0, LN6/I;->b:Lg7/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lg7/e;

    .line 6
    .line 7
    invoke-direct {v0}, Lg7/e;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LN6/I;->b:Lg7/d;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, LN6/I;->b:Lg7/d;

    .line 17
    .line 18
    new-instance v1, LN6/u;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LN6/u;-><init>(LN6/I;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lg7/d;->setOnLocationListener(Lg7/d$a;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lf7/k;->Z0(Landroid/app/Application;)Lf7/k;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f0d01d9

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lf7/k;->Q(I)Lf7/k;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const v1, 0x800055

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lf7/k;->W(I)Lf7/k;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, LN6/I;->b:Lg7/d;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lf7/k;->U(Lg7/d;)Lf7/k;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, LN6/A;

    .line 55
    .line 56
    invoke-direct {v1, p0}, LN6/A;-><init>(LN6/I;)V

    .line 57
    .line 58
    .line 59
    const v2, 0x7f0a0358

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v2, v1}, Lf7/k;->g0(ILf7/k$a;)Lf7/k;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, LN6/B;

    .line 67
    .line 68
    invoke-direct {v1, p0}, LN6/B;-><init>(LN6/I;)V

    .line 69
    .line 70
    .line 71
    const v2, 0x7f0a0359

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v2, v1}, Lf7/k;->g0(ILf7/k$a;)Lf7/k;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, LN6/C;

    .line 79
    .line 80
    invoke-direct {v1, p0}, LN6/C;-><init>(LN6/I;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lf7/k;->i0(Lf7/k$a;)Lf7/k;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    new-instance v1, LN6/D;

    .line 88
    .line 89
    invoke-direct {v1, p0}, LN6/D;-><init>(LN6/I;)V

    .line 90
    .line 91
    .line 92
    const v2, 0x7f0a0352

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v2, v1}, Lf7/k;->g0(ILf7/k$a;)Lf7/k;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    new-instance v1, LN6/E;

    .line 100
    .line 101
    invoke-direct {v1, p0}, LN6/E;-><init>(LN6/I;)V

    .line 102
    .line 103
    .line 104
    const v2, 0x7f0a0353

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v2, v1}, Lf7/k;->g0(ILf7/k$a;)Lf7/k;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    new-instance v1, LN6/F;

    .line 112
    .line 113
    invoke-direct {v1, p0}, LN6/F;-><init>(LN6/I;)V

    .line 114
    .line 115
    .line 116
    const v2, 0x7f0a0356

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v2, v1}, Lf7/k;->g0(ILf7/k$a;)Lf7/k;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    new-instance v1, LN6/G;

    .line 124
    .line 125
    invoke-direct {v1, p0}, LN6/G;-><init>(LN6/I;)V

    .line 126
    .line 127
    .line 128
    const v2, 0x7f0a0357

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v2, v1}, Lf7/k;->g0(ILf7/k$a;)Lf7/k;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    new-instance v1, LN6/H;

    .line 136
    .line 137
    invoke-direct {v1, p0}, LN6/H;-><init>(LN6/I;)V

    .line 138
    .line 139
    .line 140
    const v2, 0x7f0a0355

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v2, v1}, Lf7/k;->g0(ILf7/k$a;)Lf7/k;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    new-instance v1, LN6/v;

    .line 148
    .line 149
    invoke-direct {v1, p0}, LN6/v;-><init>(LN6/I;)V

    .line 150
    .line 151
    .line 152
    const v2, 0x7f0a043d

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v2, v1}, Lf7/k;->g0(ILf7/k$a;)Lf7/k;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    const v1, 0x7f0a04d4

    .line 160
    .line 161
    .line 162
    const/16 v2, 0x8

    .line 163
    .line 164
    invoke-virtual {v0, v1, v2}, Lf7/k;->H0(II)Lf7/k;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    const v1, 0x7f0a0729

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, v1, v2}, Lf7/k;->H0(II)Lf7/k;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iput-object v0, p0, LN6/I;->a:Lf7/k;

    .line 176
    .line 177
    const v0, -0x1c4fb5

    .line 178
    .line 179
    .line 180
    const v1, -0x569817

    .line 181
    .line 182
    .line 183
    const v2, -0x12a8a2

    .line 184
    .line 185
    .line 186
    const v3, -0xab390e

    .line 187
    .line 188
    .line 189
    const v4, -0xaf3270

    .line 190
    .line 191
    .line 192
    filled-new-array {v2, v3, v4, v0, v1}, [I

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    const v1, 0x7f0a0350

    .line 197
    .line 198
    .line 199
    const v2, 0x7f0a0351

    .line 200
    .line 201
    .line 202
    const v3, 0x7f0a034d

    .line 203
    .line 204
    .line 205
    const v4, 0x7f0a034e

    .line 206
    .line 207
    .line 208
    const v5, 0x7f0a034f

    .line 209
    .line 210
    .line 211
    filled-new-array {v3, v4, v5, v1, v2}, [I

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    const/4 v2, 0x0

    .line 216
    const/4 v3, 0x0

    .line 217
    :goto_0
    const/4 v4, 0x5

    .line 218
    if-ge v3, v4, :cond_1

    .line 219
    .line 220
    iget-object v4, p0, LN6/I;->a:Lf7/k;

    .line 221
    .line 222
    aget v5, v1, v3

    .line 223
    .line 224
    new-instance v6, LN6/z;

    .line 225
    .line 226
    invoke-direct {v6, p0, v0, v3}, LN6/z;-><init>(LN6/I;[II)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v4, v5, v6}, Lf7/k;->g0(ILf7/k$a;)Lf7/k;

    .line 230
    .line 231
    .line 232
    add-int/lit8 v3, v3, 0x1

    .line 233
    .line 234
    goto :goto_0

    .line 235
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    const/4 v4, 0x3

    .line 244
    aget v0, v0, v4

    .line 245
    .line 246
    const-string v4, "floatingLyricSP_LYRIC_COLOR"

    .line 247
    .line 248
    invoke-virtual {v1, v4, v3, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    invoke-virtual {p0, v0}, LN6/I;->s0(I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0}, LN6/I;->J()V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p0, v2}, LN6/I;->z(I)V

    .line 259
    .line 260
    .line 261
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 262
    .line 263
    const/16 v1, 0x1b

    .line 264
    .line 265
    if-ge v0, v1, :cond_2

    .line 266
    .line 267
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 268
    .line 269
    const v1, 0x7f0a09d9

    .line 270
    .line 271
    .line 272
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    const v1, 0x7f100017

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 280
    .line 281
    .line 282
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 283
    .line 284
    const v1, 0x7f0a09da

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    const v1, 0x7f100018

    .line 292
    .line 293
    .line 294
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 295
    .line 296
    .line 297
    :cond_2
    return-void
.end method

.method public final J()V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    const v1, 0x7f0a08e8

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/TextView;

    .line 11
    .line 12
    instance-of v1, v0, Lcom/auraudio/music/widget/StrokeTextView;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    check-cast v0, Lcom/auraudio/music/widget/StrokeTextView;

    .line 17
    .line 18
    const/high16 v1, 0x41000000    # 8.0f

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/widget/StrokeTextView;->setMarqueeSpeed(F)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final K()V
    .locals 2

    .line 1
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LN6/I;->h:LN6/S$d;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LN6/S;->addOnLyricDataListener(LN6/S$d;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final L()V
    .locals 4

    .line 1
    iget-object v0, p0, LN6/I;->o:Landroid/database/ContentObserver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LN6/I$d;

    .line 6
    .line 7
    new-instance v1, Landroid/os/Handler;

    .line 8
    .line 9
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, p0, v1}, LN6/I$d;-><init>(LN6/I;Landroid/os/Handler;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LN6/I;->o:Landroid/database/ContentObserver;

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "usbconfig"

    .line 26
    .line 27
    invoke-static {v1}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x0

    .line 32
    iget-object v3, p0, LN6/I;->o:Landroid/database/ContentObserver;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public M()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "floatingLyricSP_ENABLED"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public N()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "floatingLyricSP_WINDOW_LOCKED"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public final O()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "usbconfig"

    .line 11
    .line 12
    invoke-static {v1, v2}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v3, "work_mode"

    .line 25
    .line 26
    invoke-static {v2, v3}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, "audio"

    .line 31
    .line 32
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    const-string v1, "dacin"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_0

    .line 45
    .line 46
    const-string v1, "bluetooth"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v1

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    :goto_0
    const/4 v0, 0x1

    .line 58
    :cond_1
    return v0

    .line 59
    :goto_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    return v0
.end method

.method public final synthetic P(II)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "floatingLyricPosX"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "floatingLyricPosY"

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {p1, v0, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, LN6/I;->B()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final synthetic Q(Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN6/I;->d0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic R([IILf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    const p4, 0x7f0a08e8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3, p4}, Lf7/k;->j(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    check-cast p3, Landroid/widget/TextView;

    .line 9
    .line 10
    aget p4, p1, p2

    .line 11
    .line 12
    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    aget p1, p1, p2

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const-string p4, "floatingLyricSP_LYRIC_COLOR"

    .line 26
    .line 27
    invoke-virtual {p3, p4, p1, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, LN6/I;->B()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final synthetic S(Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    const p2, 0x7f0a04d4

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p2}, Lf7/k;->j(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    const/16 p2, 0x8

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LN6/I;->B()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final synthetic T(Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    const p2, 0x7f0a0729

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p2}, Lf7/k;->j(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    const/16 p2, 0x8

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, LN6/I;->i0()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LN6/I;->B()V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public final synthetic U(Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, LN6/I;->z(I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, LN6/I;->B()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final synthetic V(Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    invoke-virtual {p0, p1}, LN6/I;->z(I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, LN6/I;->B()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final synthetic W(Lf7/k;Landroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN6/I;->O()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->play()V

    .line 31
    .line 32
    .line 33
    :goto_0
    invoke-virtual {p0}, LN6/I;->u0()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, LN6/I;->B()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final synthetic X(Lf7/k;Landroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN6/I;->O()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 p2, 0x1

    .line 13
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->previous(Z)Z

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LN6/I;->B()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic Y(Lf7/k;Landroid/widget/FrameLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LN6/I;->O()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->next()Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LN6/I;->B()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final synthetic Z(Lf7/k;Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, LN6/I;->h0(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, LN6/I;->G()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final synthetic a0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LN6/I;->N()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    const v1, 0x7f0a0729

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/16 v1, 0x8

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final synthetic b0()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LN6/I;->j0(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LN6/I;->e0(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public e0(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "floatingLyricSP_WINDOW_LOCKED"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, LN6/I;->a:Lf7/k;

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    const v0, 0x7f0a0729

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lf7/k;->j(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/16 v0, 0x8

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    .line 34
    const/16 v0, 0x1f

    .line 35
    .line 36
    if-lt p1, v0, :cond_0

    .line 37
    .line 38
    iget-object p1, p0, LN6/I;->a:Lf7/k;

    .line 39
    .line 40
    const v0, 0x3f4ccccd    # 0.8f

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lf7/k;->f0(F)Lf7/k;

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object p1, p0, LN6/I;->a:Lf7/k;

    .line 47
    .line 48
    const/16 v0, 0x38

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lf7/k;->K0(I)Lf7/k;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget-object p1, p0, LN6/I;->a:Lf7/k;

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    const/16 v0, 0x28

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Lf7/k;->K0(I)Lf7/k;

    .line 61
    .line 62
    .line 63
    :cond_2
    :goto_0
    return-void
.end method

.method public f0(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/lyric/SongLrc;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x0

    .line 11
    if-lez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    iput-boolean p1, p0, LN6/I;->m:Z

    .line 17
    .line 18
    iget-object p1, p0, LN6/I;->k:Ljava/util/Map;

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    new-instance p1, Ljava/util/TreeMap;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/util/TreeMap;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LN6/I;->k:Ljava/util/Map;

    .line 28
    .line 29
    :cond_1
    iget-object p1, p0, LN6/I;->k:Ljava/util/Map;

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 32
    .line 33
    .line 34
    new-instance p1, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    iput v1, p0, LN6/I;->l:I

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 56
    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    const/4 v5, -0x1

    .line 64
    if-ne v4, v5, :cond_2

    .line 65
    .line 66
    :try_start_0
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/SongLrc;->a()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    iput v4, p0, LN6/I;->l:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :catch_0
    move-exception v4

    .line 78
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    :goto_2
    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    invoke-interface {v0, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 86
    .line 87
    .line 88
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-ge v1, p1, :cond_5

    .line 93
    .line 94
    new-instance p1, LN6/L;

    .line 95
    .line 96
    invoke-direct {p1}, LN6/L;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 104
    .line 105
    invoke-virtual {v2}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    iput v2, p1, LN6/L;->a:I

    .line 110
    .line 111
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 116
    .line 117
    invoke-virtual {v2}, Lcom/auraudio/music/ui/lyric/SongLrc;->a()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    iput-object v2, p1, LN6/L;->d:Ljava/lang/String;

    .line 122
    .line 123
    add-int/lit8 v2, v1, 0x1

    .line 124
    .line 125
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-ge v2, v3, :cond_4

    .line 130
    .line 131
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    check-cast v3, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 136
    .line 137
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    iput v3, p1, LN6/L;->b:I

    .line 142
    .line 143
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    check-cast v3, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 148
    .line 149
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    check-cast v4, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 158
    .line 159
    invoke-virtual {v4}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    sub-int/2addr v3, v4

    .line 164
    iput v3, p1, LN6/L;->c:I

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_4
    const v3, 0xf4240

    .line 168
    .line 169
    .line 170
    iput v3, p1, LN6/L;->b:I

    .line 171
    .line 172
    const/16 v3, 0x2710

    .line 173
    .line 174
    iput v3, p1, LN6/L;->c:I

    .line 175
    .line 176
    :goto_4
    iget-object v3, p0, LN6/I;->k:Ljava/util/Map;

    .line 177
    .line 178
    new-instance v4, Ljava/lang/Integer;

    .line 179
    .line 180
    invoke-direct {v4, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 181
    .line 182
    .line 183
    invoke-interface {v3, v4, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move v1, v2

    .line 187
    goto :goto_3

    .line 188
    :cond_5
    return-void
.end method

.method public g0(Ljava/util/Map;I)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LN6/L;",
            ">;I)I"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LN6/I;->m:Z

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    if-ne p2, v1, :cond_1

    .line 8
    .line 9
    return v1

    .line 10
    :cond_1
    if-eqz p1, :cond_6

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_2
    int-to-long v0, p2

    .line 20
    iget-wide v2, p0, LN6/I;->n:J

    .line 21
    .line 22
    add-long/2addr v0, v2

    .line 23
    long-to-int p2, v0

    .line 24
    const/4 v0, 0x0

    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-ge v1, v3, :cond_4

    .line 32
    .line 33
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, LN6/L;

    .line 42
    .line 43
    iget v3, v3, LN6/L;->a:I

    .line 44
    .line 45
    if-gt v3, p2, :cond_3

    .line 46
    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_4
    add-int/lit8 v2, v2, -0x1

    .line 53
    .line 54
    if-gez v2, :cond_5

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_5
    move v0, v2

    .line 58
    :goto_1
    return v0

    .line 59
    :cond_6
    :goto_2
    return v1
.end method

.method public h0(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "floatingLyricSP_ENABLED"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final i0()V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v1, 0x7f0a0729

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public j0(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LN6/I;->M()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFloatPermission(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    return-void

    .line 26
    :cond_2
    invoke-virtual {p0}, LN6/I;->I()V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LN6/I;->a:Lf7/k;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p1}, Lf7/k;->R0()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, LN6/I;->B()V

    .line 37
    .line 38
    .line 39
    :cond_3
    iget-object p1, p0, LN6/I;->b:Lg7/d;

    .line 40
    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string v0, "floatingLyricPosX"

    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v1, "floatingLyricPosY"

    .line 63
    .line 64
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v0, v1, v3, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    :try_start_0
    iget-object v1, p0, LN6/I;->b:Lg7/d;

    .line 73
    .line 74
    invoke-virtual {v1, p1, v0}, Lg7/d;->q(II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception p1

    .line 79
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    :goto_0
    invoke-virtual {p0}, LN6/I;->N()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_5

    .line 87
    .line 88
    invoke-virtual {p0}, LN6/I;->d0()V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    invoke-virtual {p0}, LN6/I;->q0()V

    .line 93
    .line 94
    .line 95
    :goto_1
    iget-object p1, p0, LN6/I;->g:Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;

    .line 96
    .line 97
    if-nez p1, :cond_6

    .line 98
    .line 99
    invoke-virtual {p0}, LN6/I;->x()V

    .line 100
    .line 101
    .line 102
    :cond_6
    invoke-virtual {p0}, LN6/I;->K()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, LN6/I;->E()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, LN6/I;->L()V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public k0()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x3e8

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, LN6/I;->l0(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l0(J)V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LN6/I;->I()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 9
    .line 10
    invoke-virtual {v0}, Lf7/k;->o()Landroid/os/Handler;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LN6/I;->f:Ljava/lang/Runnable;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 20
    .line 21
    invoke-virtual {v0}, Lf7/k;->o()Landroid/os/Handler;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, LN6/I;->f:Ljava/lang/Runnable;

    .line 26
    .line 27
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final m0()V
    .locals 1

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LN6/I;->O()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lf7/k;->f()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, LN6/I;->j0(Landroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
.end method

.method public final n0()V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->g:Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LN6/I;->g:Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final o0()V
    .locals 2

    .line 1
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LN6/I;->h:LN6/S$d;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LN6/S;->removeOnLyricDataListener(LN6/S$d;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final p0()V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->o:Landroid/database/ContentObserver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LN6/I;->o:Landroid/database/ContentObserver;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, LN6/I;->o:Landroid/database/ContentObserver;

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public q0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LN6/I;->e0(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final r0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    const v1, 0x7f0a08e8

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/TextView;

    .line 13
    .line 14
    iget-object v1, p0, LN6/I;->a:Lf7/k;

    .line 15
    .line 16
    const v2, 0x7f0a08e9

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Lf7/k;->j(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroid/widget/TextView;

    .line 24
    .line 25
    iget-object v2, p0, LN6/I;->d:Ljava/lang/String;

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    :cond_0
    iput-object p1, p0, LN6/I;->d:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setSelected(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-object p1, p0, LN6/I;->e:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_3

    .line 53
    .line 54
    :cond_2
    iput-object p2, p0, LN6/I;->e:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setSelected(Z)V

    .line 60
    .line 61
    .line 62
    :cond_3
    return-void
.end method

.method public final s0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    const v1, 0x7f0a08e8

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final t0(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v1, 0x7f0a08e8

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/TextView;

    .line 13
    .line 14
    iget-object v1, p0, LN6/I;->a:Lf7/k;

    .line 15
    .line 16
    const v2, 0x7f0a08e9

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v2}, Lf7/k;->j(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    const-string p1, ""

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public u0()V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->a:Lf7/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v1, 0x7f0a03c3

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/ImageButton;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    new-instance v1, LN6/y;

    .line 17
    .line 18
    invoke-direct {v1, v0}, LN6/y;-><init>(Landroid/widget/ImageButton;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    iget-object v0, p0, LN6/I;->g:Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LN6/I$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LN6/I$a;-><init>(LN6/I;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LN6/I;->g:Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LN6/I;->g:Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final y(I)Z
    .locals 3

    .line 1
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableMobileData()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, LO5/g;->o(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    :cond_1
    return v1

    .line 34
    :cond_2
    if-eqz p1, :cond_3

    .line 35
    .line 36
    if-ne p1, v2, :cond_4

    .line 37
    .line 38
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, LO5/g;->o(Landroid/content/Context;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    :cond_3
    const/4 v1, 0x1

    .line 49
    :cond_4
    return v1
.end method

.method public final z(I)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0x12

    .line 10
    .line 11
    const-string v3, "floatingLyricSP_LYRIC_FONT_SIZE"

    .line 12
    .line 13
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-lez p1, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x19

    .line 20
    .line 21
    add-int/2addr v0, p1

    .line 22
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    if-gez p1, :cond_1

    .line 28
    .line 29
    const/16 v1, 0xc

    .line 30
    .line 31
    add-int/2addr v0, p1

    .line 32
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1, v3, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, LN6/I;->a:Lf7/k;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    const v1, 0x7f0a08e8

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v1}, Lf7/k;->j(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Landroid/widget/TextView;

    .line 59
    .line 60
    int-to-float v0, v0

    .line 61
    const/4 v1, 0x2

    .line 62
    invoke-virtual {p1, v1, v0}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, LN6/I;->a:Lf7/k;

    .line 66
    .line 67
    const v2, 0x7f0a08e9

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v2}, Lf7/k;->j(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Landroid/widget/TextView;

    .line 75
    .line 76
    invoke-virtual {p1, v1, v0}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

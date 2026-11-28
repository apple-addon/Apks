.class public Lcom/auraudio/music/ui/fragment/R1;
.super LH4/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/R1$c;,
        Lcom/auraudio/music/ui/fragment/R1$b;,
        Lcom/auraudio/music/ui/fragment/R1$a;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/widget/BaseAdapter;

.field public c:Landroidx/recyclerview/widget/RecyclerView$g;

.field public d:Lcom/auraudio/music/ui/fragment/R1$c;

.field public e:Z

.field public f:Lcom/auraudio/music/ui/fragment/R1$b;

.field public g:Lcom/auraudio/music/ui/fragment/R1$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/widget/BaseAdapter;Lcom/auraudio/music/ui/fragment/R1$c;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LH4/v;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R1;->e:Z

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R1;->a:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/R1;->b:Landroid/widget/BaseAdapter;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/R1;->d:Lcom/auraudio/music/ui/fragment/R1$c;

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/R1;->b()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$g;Lcom/auraudio/music/ui/fragment/R1$c;)V
    .locals 1

    .line 7
    invoke-direct {p0}, LH4/v;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/R1;->e:Z

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R1;->a:Landroid/content/Context;

    .line 10
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/R1;->c:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 11
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/R1;->d:Lcom/auraudio/music/ui/fragment/R1$c;

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/R1;->b()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView$g;Lcom/auraudio/music/ui/fragment/R1$c;Z)V
    .locals 0

    .line 13
    invoke-direct {p0}, LH4/v;-><init>()V

    .line 14
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R1;->a:Landroid/content/Context;

    .line 15
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/R1;->c:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 16
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/R1;->d:Lcom/auraudio/music/ui/fragment/R1$c;

    .line 17
    iput-boolean p4, p0, Lcom/auraudio/music/ui/fragment/R1;->e:Z

    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/R1;->b()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/fragment/R1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/R1;->d()V

    return-void
.end method

.method private g()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R1;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/Q1;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/Q1;-><init>(Lcom/auraudio/music/ui/fragment/R1;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method


# virtual methods
.method public b()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R1;->c:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v0, v0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public final synthetic d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R1;->f:Lcom/auraudio/music/ui/fragment/R1$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/ui/fragment/R1$b;->a()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R1;->b:Landroid/widget/BaseAdapter;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/R1;->c()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R1;->c:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 23
    .line 24
    check-cast v0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->notifyDataSetChanged2()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R1;->c:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 35
    .line 36
    .line 37
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R1;->g:Lcom/auraudio/music/ui/fragment/R1$a;

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/auraudio/music/ui/fragment/R1$a;->a()V

    .line 42
    .line 43
    .line 44
    :cond_4
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f(Lcom/auraudio/music/ui/fragment/R1$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R1;->f:Lcom/auraudio/music/ui/fragment/R1$b;

    .line 2
    .line 3
    return-void
.end method

.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R1;->d:Lcom/auraudio/music/ui/fragment/R1$c;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/auraudio/music/ui/fragment/R1$c;->onUPAudioStart()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R1;->g()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R1;->d:Lcom/auraudio/music/ui/fragment/R1$c;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/auraudio/music/ui/fragment/R1$c;->onError()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R1;->g()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/R1;->e:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R1;->g()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R1;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/R1;->e:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R1;->g()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R1;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/R1;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setOnUpdateListener(Lcom/auraudio/music/ui/fragment/R1$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R1;->g:Lcom/auraudio/music/ui/fragment/R1$a;

    .line 2
    .line 3
    return-void
.end method

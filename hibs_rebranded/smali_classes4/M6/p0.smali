.class public LM6/p0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/p0$c;
    }
.end annotation


# static fields
.field public static final s:Ljava/lang/String; = "CustomLrcFragment"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public c:Landroid/view/View;

.field public d:Landroid/widget/Button;

.field public e:Lcom/auraudio/music/ui/lyric/b;

.field public f:Loa/c;

.field public g:Ljava/lang/String;

.field public h:I

.field public i:Landroid/app/Dialog;

.field public j:Loa/c;

.field public k:LM6/p0$c;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public final o:I

.field public final p:I

.field public final q:I

.field public r:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, LM6/p0;->o:I

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    iput v0, p0, LM6/p0;->p:I

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    iput v0, p0, LM6/p0;->q:I

    .line 12
    .line 13
    new-instance v0, LM6/p0$b;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LM6/p0$b;-><init>(LM6/p0;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LM6/p0;->r:Landroid/os/Handler;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic A1(LM6/p0;)I
    .locals 0

    .line 1
    iget p0, p0, LM6/p0;->h:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic B1(LM6/p0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/p0;->F1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(LM6/p0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/p0;->T1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(LM6/p0;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/p0;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method private F1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/p0;->i:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/p0;->i:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static Q1(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;ILjava/lang/String;)LM6/p0;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "MusicInfo"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "lrc"

    .line 12
    .line 13
    invoke-virtual {v0, p0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "position"

    .line 17
    .line 18
    invoke-virtual {v0, p0, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    const-string p0, "UUID"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, LM6/p0;

    .line 27
    .line 28
    invoke-direct {p0}, LM6/p0;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 32
    .line 33
    .line 34
    return-object p0
.end method

.method private S1(Ljava/lang/String;[B)V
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
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 23
    .line 24
    new-instance v1, LM6/p0$a;

    .line 25
    .line 26
    invoke-direct {v1, p0}, LM6/p0$a;-><init>(LM6/p0;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->sendFileInit(Ljava/lang/String;[BLcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private T1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/p0;->i:Landroid/app/Dialog;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LM6/p0;->a:Landroid/content/Context;

    .line 6
    .line 7
    const v1, 0x7f13035a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LM6/p0;->i:Landroid/app/Dialog;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LM6/p0;->i:Landroid/app/Dialog;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, LM6/p0;->i:Landroid/app/Dialog;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method private U1()V
    .locals 3

    .line 1
    const-wide/16 v0, 0x1f4

    .line 2
    .line 3
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Lja/B;->interval(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LM6/k0;

    .line 18
    .line 19
    invoke-direct {v1, p0}, LM6/k0;-><init>(LM6/p0;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, LM6/p0;->f:Loa/c;

    .line 27
    .line 28
    return-void
.end method

.method private W1()V
    .locals 4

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v1, v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 17
    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-static {v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicIdForPath(Lcom/auraudio/music/smartplayer/model/ItemModel;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    iget-object v1, p0, LM6/p0;->e:Lcom/auraudio/music/ui/lyric/b;

    .line 38
    .line 39
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/lyric/b;->w0(I)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public static synthetic s1(LM6/p0;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/p0;->N1(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t1(LM6/p0;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/p0;->O1(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/p0;Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/p0;->P1(Ljava/lang/Long;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/p0;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/p0;->H1(Ljava/lang/Boolean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(LM6/p0;Loa/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/p0;->M1(Loa/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(LM6/p0;)Landroid/widget/Button;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/p0;->d:Landroid/widget/Button;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(LM6/p0;)LM6/p0$c;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/p0;->k:LM6/p0$c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final G1(Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/lyric/b;-><init>(Landroid/app/Activity;Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LM6/p0;->e:Lcom/auraudio/music/ui/lyric/b;

    .line 12
    .line 13
    iget-object v1, p0, LM6/p0;->c:Landroid/view/View;

    .line 14
    .line 15
    check-cast v1, Landroid/view/ViewGroup;

    .line 16
    .line 17
    invoke-virtual {v0, v1, p1, p2}, Lcom/auraudio/music/ui/lyric/b;->c0(Landroid/view/ViewGroup;Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, LM6/p0;->e:Lcom/auraudio/music/ui/lyric/b;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/b;->A0()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final synthetic H1(Ljava/lang/Boolean;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, LH5/e;->f(Ljava/lang/String;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setImgUrl(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getFetchId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setFetchId(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object v0, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 40
    .line 41
    invoke-virtual {p1, v0}, LH5/e;->i(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final synthetic M1(Loa/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LM6/p0;->T1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic N1(Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LM6/p0;->F1()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LM6/p0;->d:Landroid/widget/Button;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LM6/p0;->k:LM6/p0$c;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget v0, p0, LM6/p0;->h:I

    .line 15
    .line 16
    invoke-interface {p1, v0}, LM6/p0$c;->B0(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v0, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LN6/S;->y(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final synthetic O1(Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LM6/p0;->F1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic P1(Ljava/lang/Long;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LM6/p0;->W1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public V1(ZIILjava/lang/String;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p2, v0, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 5
    .line 6
    invoke-virtual {v1, p4}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLrcUrl(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object p4, p0, LM6/p0;->n:Ljava/lang/String;

    .line 10
    .line 11
    iget-object p4, p0, LM6/p0;->d:Landroid/widget/Button;

    .line 12
    .line 13
    xor-int/2addr p1, v0

    .line 14
    invoke-virtual {p4, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, LM6/p0;->d:Landroid/widget/Button;

    .line 18
    .line 19
    new-instance p4, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const v1, 0x7f130090

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, "("

    .line 39
    .line 40
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string p2, "/"

    .line 47
    .line 48
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p2, ")"

    .line 55
    .line 56
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public onActivityCreated(Landroid/os/Bundle;)V
    .locals 4
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "UUID"

    .line 5
    .line 6
    const-string v1, "position"

    .line 7
    .line 8
    const-string v2, "lrc"

    .line 9
    .line 10
    const-string v3, "MusicInfo"

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 19
    .line 20
    iput-object v3, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 21
    .line 22
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iput-object v2, p0, LM6/p0;->g:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iput v1, p0, LM6/p0;->h:I

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, LM6/p0;->l:Ljava/lang/String;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 50
    .line 51
    iput-object p1, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, LM6/p0;->g:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    iput p1, p0, LM6/p0;->h:I

    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, LM6/p0;->l:Ljava/lang/String;

    .line 82
    .line 83
    :goto_0
    iget-object p1, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    iget-object v1, p0, LM6/p0;->a:Landroid/content/Context;

    .line 87
    .line 88
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/tools/Util;->getSendHlPath(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;ZLandroid/content/Context;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p0, LM6/p0;->m:Ljava/lang/String;

    .line 93
    .line 94
    new-instance p1, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, LM6/p0;->m:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string v0, "[transferFilePath=]"

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object p1, p0, LM6/p0;->m:Ljava/lang/String;

    .line 114
    .line 115
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 128
    .line 129
    const/4 v1, 0x1

    .line 130
    invoke-direct {v0, p1, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 131
    .line 132
    .line 133
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    iget-object v2, p0, LM6/p0;->g:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {p0, v2, v1}, LM6/p0;->G1(Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-eqz v2, :cond_1

    .line 155
    .line 156
    if-eqz p1, :cond_1

    .line 157
    .line 158
    invoke-static {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicIdForPath(Lcom/auraudio/music/smartplayer/model/ItemModel;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    if-eqz p1, :cond_1

    .line 171
    .line 172
    invoke-direct {p0}, LM6/p0;->U1()V

    .line 173
    .line 174
    .line 175
    :cond_1
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 1

    .line 1
    iput-object p1, p0, LM6/p0;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LM6/p0$c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, LM6/p0$c;

    .line 11
    .line 12
    iput-object p1, p0, LM6/p0;->k:LM6/p0$c;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LM6/p0;->m:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, p0, LM6/p0;->g:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-direct {p0, p1, v0}, LM6/p0;->S1(Ljava/lang/String;[B)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object p1, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 24
    .line 25
    iget-object v0, p0, LM6/p0;->g:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLrc(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 31
    .line 32
    iget-object v0, p0, LM6/p0;->n:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->setLrcUrl(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 38
    .line 39
    iget-object v0, p0, LM6/p0;->g:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {p1, v0}, LO5/f;->l(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)Lja/B;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v0, LM6/l0;

    .line 46
    .line 47
    invoke-direct {v0, p0}, LM6/l0;-><init>(LM6/p0;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    new-instance v0, LM6/m0;

    .line 71
    .line 72
    invoke-direct {v0, p0}, LM6/m0;-><init>(LM6/p0;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const-wide/16 v0, 0x3e8

    .line 80
    .line 81
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 82
    .line 83
    invoke-virtual {p1, v0, v1, v2}, Lja/B;->delay(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    new-instance v0, LM6/n0;

    .line 96
    .line 97
    invoke-direct {v0, p0}, LM6/n0;-><init>(LM6/p0;)V

    .line 98
    .line 99
    .line 100
    new-instance v1, LM6/o0;

    .line 101
    .line 102
    invoke-direct {v1, p0}, LM6/o0;-><init>(LM6/p0;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iput-object p1, p0, LM6/p0;->j:Loa/c;

    .line 110
    .line 111
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const p3, 0x7f0d0161

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const p2, 0x7f0a01eb

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iput-object p2, p0, LM6/p0;->c:Landroid/view/View;

    .line 17
    .line 18
    const p2, 0x7f0a012c

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Landroid/widget/Button;

    .line 26
    .line 27
    iput-object p2, p0, LM6/p0;->d:Landroid/widget/Button;

    .line 28
    .line 29
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iget-object p3, p0, LM6/p0;->d:Landroid/widget/Button;

    .line 37
    .line 38
    const v0, 0x7f08048c

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, p3, v0}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/p0;->F1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/p0;->f:Loa/c;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LM6/p0;->f:Loa/c;

    .line 15
    .line 16
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, LM6/p0;->j:Loa/c;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, LM6/p0;->j:Loa/c;

    .line 30
    .line 31
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 32
    .line 33
    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, LM6/p0;->f:Loa/c;

    .line 36
    .line 37
    iput-object v0, p0, LM6/p0;->j:Loa/c;

    .line 38
    .line 39
    iput-object v0, p0, LM6/p0;->k:LM6/p0$c;

    .line 40
    .line 41
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "onSaveInstanceState: "

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    iget v1, p0, LM6/p0;->h:I

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "CustomLrcFragment"

    .line 24
    .line 25
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    const-string v0, "MusicInfo"

    .line 29
    .line 30
    iget-object v1, p0, LM6/p0;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 31
    .line 32
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "lrc"

    .line 36
    .line 37
    iget-object v1, p0, LM6/p0;->g:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v0, "position"

    .line 43
    .line 44
    iget v1, p0, LM6/p0;->h:I

    .line 45
    .line 46
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    const-string v0, "UUID"

    .line 50
    .line 51
    iget-object v1, p0, LM6/p0;->l:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

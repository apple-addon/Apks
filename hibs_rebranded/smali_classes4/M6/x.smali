.class public LM6/x;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/x$g;,
        LM6/x$h;
    }
.end annotation


# static fields
.field public static final z:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/content/Context;

.field public c:LM6/x$h;

.field public final d:I

.field public final e:I

.field public f:I

.field public g:I

.field public h:Z

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:LM6/x$g;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/widget/TextView;

.field public q:Landroid/widget/TextView;

.field public r:Landroid/widget/TextView;

.field public s:Landroid/widget/TextView;

.field public t:Landroid/widget/TextView;

.field public u:Landroid/widget/TextView;

.field public v:Landroid/os/Handler;

.field public w:Landroid/widget/TextView;

.field public x:Landroid/widget/TextView;

.field public y:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LM6/x;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LM6/x;->z:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x9

    .line 5
    .line 6
    iput v0, p0, LM6/x;->d:I

    .line 7
    .line 8
    const/16 v0, 0xa

    .line 9
    .line 10
    iput v0, p0, LM6/x;->e:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput v0, p0, LM6/x;->f:I

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    iput v1, p0, LM6/x;->g:I

    .line 17
    .line 18
    iput-boolean v0, p0, LM6/x;->h:Z

    .line 19
    .line 20
    const-string v0, ""

    .line 21
    .line 22
    iput-object v0, p0, LM6/x;->i:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v0, p0, LM6/x;->j:Ljava/lang/String;

    .line 25
    .line 26
    iput-object v0, p0, LM6/x;->k:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v0, p0, LM6/x;->l:Ljava/lang/String;

    .line 29
    .line 30
    new-instance v0, LM6/x$d;

    .line 31
    .line 32
    invoke-direct {v0, p0}, LM6/x$d;-><init>(LM6/x;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, LM6/x;->v:Landroid/os/Handler;

    .line 36
    .line 37
    return-void
.end method

.method public static synthetic A1(LM6/x;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/x;->Z1()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic B1(LM6/x;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->u:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C1(LM6/x;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/x;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic E1(LM6/x;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->n:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(LM6/x;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G1(LM6/x;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/x;->c2()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic H1(LM6/x;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->p:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M1(LM6/x;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->r:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N1(LM6/x;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->s:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic O1(LM6/x;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->q:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P1(LM6/x;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->t:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic Q1(LM6/x;Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LM6/x;->q2(Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S1(LM6/x;Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LM6/x;->o2(Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T1(LM6/x;Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LM6/x;->r2(Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic U1(LM6/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/x;->x2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V1(LM6/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/x;->updateUI()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic W1(LM6/x;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/x;->n2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic X1(LM6/x;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/x;->w2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private g2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/x;->c:LM6/x$h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LM6/x$h;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LM6/x$h;-><init>(LM6/x;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LM6/x;->c:LM6/x$h;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LM6/x;->c:LM6/x$h;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public static k2(Landroid/widget/TextView;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "\u3000"

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic s1(LM6/x;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/x;->i2(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static s2(Landroid/widget/TextView;Landroid/content/Context;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 3
    .line 4
    .line 5
    new-instance v0, LM6/x$c;

    .line 6
    .line 7
    invoke-direct {v0, p1, p0}, LM6/x$c;-><init>(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic t1(LM6/x;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method private t2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/x;->c:LM6/x$h;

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
    iget-object v1, p0, LM6/x;->c:LM6/x$h;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, LM6/x;->c:LM6/x$h;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public static synthetic u1(LM6/x;Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LM6/x;->u2(Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private updateUI()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/x;->v:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LM6/x$e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LM6/x$e;-><init>(LM6/x;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic w1(LM6/x;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LM6/x;->h:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic x1(LM6/x;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/x;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method private x2()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, ":"

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, p0, LM6/x;->h:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, LM6/x;->b:Landroid/content/Context;

    .line 23
    .line 24
    const v3, 0x7f1304af

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0, v0}, LM6/x;->m2(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, LM6/x;->j:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p0, v0}, LM6/x;->l2(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, LM6/x;->u:Landroid/widget/TextView;

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    iget-object v1, p0, LM6/x;->l:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    iget-object v2, p0, LM6/x;->b:Landroid/content/Context;

    .line 65
    .line 66
    const v3, 0x7f1305b3

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p0, v0}, LM6/x;->m2(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, LM6/x;->i:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {p0, v0}, LM6/x;->l2(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, LM6/x;->u:Landroid/widget/TextView;

    .line 92
    .line 93
    if-eqz v0, :cond_1

    .line 94
    .line 95
    iget-object v1, p0, LM6/x;->k:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic y1(LM6/x;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x;->b:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(LM6/x;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/x;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public final Z1()I
    .locals 3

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
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return v1

    .line 17
    :cond_0
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    const v0, 0xf1ac

    .line 22
    .line 23
    .line 24
    return v0

    .line 25
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    instance-of v2, v2, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 34
    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    iget v0, p0, LM6/x;->f:I

    .line 38
    .line 39
    return v0

    .line 40
    :cond_2
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 41
    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    return v1

    .line 45
    :cond_3
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-nez v0, :cond_4

    .line 52
    .line 53
    return v1

    .line 54
    :cond_4
    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 55
    .line 56
    return v0
.end method

.method public final a2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p2, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final b2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public final c2()Landroid/content/Context;
    .locals 2

    .line 1
    iget-object v0, p0, LM6/x;->b:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    instance-of v1, v0, Landroid/app/Activity;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    check-cast v0, Landroid/app/Activity;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :cond_2
    iget-object v0, p0, LM6/x;->b:Landroid/content/Context;

    .line 34
    .line 35
    return-object v0
.end method

.method public final e2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/x;->y:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LM6/x$f;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LM6/x$f;-><init>(LM6/x;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LM6/x;->y:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, LM6/x;->y:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->setOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->onActivityResume()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final f2(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a0376

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, LM6/x;->b:Landroid/content/Context;

    .line 16
    .line 17
    const v3, 0x7f1302da

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v2, ":"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 37
    .line 38
    .line 39
    const v0, 0x7f0a0374

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Landroid/widget/TextView;

    .line 47
    .line 48
    iput-object v0, p0, LM6/x;->w:Landroid/widget/TextView;

    .line 49
    .line 50
    const v0, 0x7f0a0753

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/TextView;

    .line 58
    .line 59
    iput-object v0, p0, LM6/x;->x:Landroid/widget/TextView;

    .line 60
    .line 61
    const v0, 0x7f0a0752

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Landroid/widget/TextView;

    .line 69
    .line 70
    iput-object p1, p0, LM6/x;->u:Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-virtual {p0}, LM6/x;->Z1()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    iget-object v0, p0, LM6/x;->b:Landroid/content/Context;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    const v1, 0x7f130739

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/MediaInfo;->saFormatToString(ILjava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iput-object p1, p0, LM6/x;->i:Ljava/lang/String;

    .line 94
    .line 95
    invoke-direct {p0}, LM6/x;->x2()V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final h2()V
    .locals 2

    .line 1
    new-instance v0, LM6/x$g;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, LM6/x$g;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LM6/x;->m:LM6/x$g;

    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LM6/x;->m:LM6/x$g;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->registerRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final synthetic i2(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/x;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0657

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->stripPath(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final j2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/x;->y:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LM6/x;->y:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->removeOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, LM6/x;->y:Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;

    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public l2(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LM6/x;->w:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public m2(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/x;->x:Landroid/widget/TextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final n2()V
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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v1, LM6/x$b;

    .line 17
    .line 18
    invoke-direct {v1, p0, v0}, LM6/x$b;-><init>(LM6/x;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final o2(Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130737

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget v2, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 13
    .line 14
    iput v2, p0, LM6/x;->f:I

    .line 15
    .line 16
    const v2, 0x7f0a05be

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Landroid/widget/TextView;

    .line 24
    .line 25
    new-instance v3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const v4, 0x7f130635

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v4, ":"

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    const v2, 0x7f0a05bd

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Landroid/widget/TextView;

    .line 60
    .line 61
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v2, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 67
    .line 68
    .line 69
    const v2, 0x7f0a0097

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Landroid/widget/TextView;

    .line 77
    .line 78
    new-instance v3, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const v5, 0x7f130012

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    const v2, 0x7f0a007d

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Landroid/widget/TextView;

    .line 111
    .line 112
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 113
    .line 114
    const-string v5, ""

    .line 115
    .line 116
    if-eqz v3, :cond_0

    .line 117
    .line 118
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iget-object v6, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-nez v6, :cond_0

    .line 129
    .line 130
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 131
    .line 132
    invoke-static {p1, v6}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-eqz v6, :cond_1

    .line 141
    .line 142
    :cond_0
    move-object v3, v1

    .line 143
    :cond_1
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v2, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 147
    .line 148
    .line 149
    const v2, 0x7f0a00ba

    .line 150
    .line 151
    .line 152
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    check-cast v2, Landroid/widget/TextView;

    .line 157
    .line 158
    new-instance v3, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const v6, 0x7f130013

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    const v2, 0x7f0a00b9

    .line 184
    .line 185
    .line 186
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    check-cast v2, Landroid/widget/TextView;

    .line 191
    .line 192
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 193
    .line 194
    if-eqz v3, :cond_3

    .line 195
    .line 196
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    if-nez v3, :cond_3

    .line 201
    .line 202
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 203
    .line 204
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    iget-object v6, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 209
    .line 210
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    if-eqz v3, :cond_2

    .line 215
    .line 216
    goto :goto_0

    .line 217
    :cond_2
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_3
    :goto_0
    move-object v3, v1

    .line 221
    :goto_1
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 222
    .line 223
    .line 224
    const v2, 0x7f0a0a3b

    .line 225
    .line 226
    .line 227
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    check-cast v2, Landroid/widget/TextView;

    .line 232
    .line 233
    new-instance v3, Ljava/lang/StringBuilder;

    .line 234
    .line 235
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 236
    .line 237
    .line 238
    const v6, 0x7f13001f

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v6

    .line 245
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 256
    .line 257
    .line 258
    const v2, 0x7f0a0a3a

    .line 259
    .line 260
    .line 261
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    check-cast v2, Landroid/widget/TextView;

    .line 266
    .line 267
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 268
    .line 269
    if-eqz v3, :cond_5

    .line 270
    .line 271
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    if-eqz v3, :cond_4

    .line 276
    .line 277
    goto :goto_2

    .line 278
    :cond_4
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 279
    .line 280
    goto :goto_3

    .line 281
    :cond_5
    :goto_2
    move-object v3, v1

    .line 282
    :goto_3
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 283
    .line 284
    .line 285
    const v2, 0x7f0a0843

    .line 286
    .line 287
    .line 288
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    check-cast v2, Landroid/widget/TextView;

    .line 293
    .line 294
    new-instance v3, Ljava/lang/StringBuilder;

    .line 295
    .line 296
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 297
    .line 298
    .line 299
    const v6, 0x7f13001c

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v6

    .line 306
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 317
    .line 318
    .line 319
    const v2, 0x7f0a0841

    .line 320
    .line 321
    .line 322
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    check-cast v2, Landroid/widget/TextView;

    .line 327
    .line 328
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 329
    .line 330
    if-eqz v3, :cond_7

    .line 331
    .line 332
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    if-nez v3, :cond_7

    .line 337
    .line 338
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 339
    .line 340
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    iget-object v6, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 345
    .line 346
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v3

    .line 350
    if-eqz v3, :cond_6

    .line 351
    .line 352
    goto :goto_4

    .line 353
    :cond_6
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 354
    .line 355
    goto :goto_5

    .line 356
    :cond_7
    :goto_4
    move-object v3, v1

    .line 357
    :goto_5
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v2, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 361
    .line 362
    .line 363
    const v2, 0x7f0a0493

    .line 364
    .line 365
    .line 366
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    check-cast v2, Landroid/widget/TextView;

    .line 371
    .line 372
    new-instance v3, Ljava/lang/StringBuilder;

    .line 373
    .line 374
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 375
    .line 376
    .line 377
    const v6, 0x7f13001d

    .line 378
    .line 379
    .line 380
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v6

    .line 384
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v3

    .line 394
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 395
    .line 396
    .line 397
    const v2, 0x7f0a0492

    .line 398
    .line 399
    .line 400
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    check-cast v2, Landroid/widget/TextView;

    .line 405
    .line 406
    iget v3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 407
    .line 408
    int-to-long v6, v3

    .line 409
    invoke-static {v6, v7}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v3

    .line 413
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 414
    .line 415
    .line 416
    const v2, 0x7f0a07c4

    .line 417
    .line 418
    .line 419
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    check-cast v2, Landroid/widget/TextView;

    .line 424
    .line 425
    new-instance v3, Ljava/lang/StringBuilder;

    .line 426
    .line 427
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 428
    .line 429
    .line 430
    const v6, 0x7f13001b

    .line 431
    .line 432
    .line 433
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v6

    .line 437
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 438
    .line 439
    .line 440
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v3

    .line 447
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 448
    .line 449
    .line 450
    const v2, 0x7f0a07c3

    .line 451
    .line 452
    .line 453
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    check-cast v2, Landroid/widget/TextView;

    .line 458
    .line 459
    new-instance v3, Ljava/text/DecimalFormat;

    .line 460
    .line 461
    const-string v6, "#0.00"

    .line 462
    .line 463
    invoke-direct {v3, v6}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    iget-wide v6, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 467
    .line 468
    long-to-float v6, v6

    .line 469
    const/high16 v7, 0x44800000    # 1024.0f

    .line 470
    .line 471
    div-float/2addr v6, v7

    .line 472
    div-float/2addr v6, v7

    .line 473
    float-to-double v6, v6

    .line 474
    invoke-virtual {v3, v6, v7}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v3

    .line 478
    new-instance v6, Ljava/lang/StringBuilder;

    .line 479
    .line 480
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    const-string v3, " MB"

    .line 487
    .line 488
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 489
    .line 490
    .line 491
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 496
    .line 497
    .line 498
    const v2, 0x7f0a00e9

    .line 499
    .line 500
    .line 501
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 502
    .line 503
    .line 504
    move-result-object v2

    .line 505
    check-cast v2, Landroid/widget/TextView;

    .line 506
    .line 507
    new-instance v3, Ljava/lang/StringBuilder;

    .line 508
    .line 509
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 510
    .line 511
    .line 512
    const v6, 0x7f1300cf

    .line 513
    .line 514
    .line 515
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v6

    .line 519
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    .line 522
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v3

    .line 529
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 530
    .line 531
    .line 532
    const v2, 0x7f0a00e7

    .line 533
    .line 534
    .line 535
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 536
    .line 537
    .line 538
    move-result-object v2

    .line 539
    check-cast v2, Landroid/widget/TextView;

    .line 540
    .line 541
    new-instance v3, Ljava/lang/StringBuilder;

    .line 542
    .line 543
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 544
    .line 545
    .line 546
    iget-wide v6, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 547
    .line 548
    const-wide/16 v8, 0x3e8

    .line 549
    .line 550
    div-long/2addr v6, v8

    .line 551
    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    const-string v6, " kbps"

    .line 555
    .line 556
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v3

    .line 563
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 564
    .line 565
    .line 566
    const v2, 0x7f0a0752

    .line 567
    .line 568
    .line 569
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 570
    .line 571
    .line 572
    move-result-object v2

    .line 573
    check-cast v2, Landroid/widget/TextView;

    .line 574
    .line 575
    iput-object v2, p0, LM6/x;->u:Landroid/widget/TextView;

    .line 576
    .line 577
    new-instance v2, Ljava/lang/StringBuilder;

    .line 578
    .line 579
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 580
    .line 581
    .line 582
    iget-wide v6, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 583
    .line 584
    long-to-double v6, v6

    .line 585
    const-wide v8, 0x408f400000000000L    # 1000.0

    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    div-double/2addr v6, v8

    .line 591
    invoke-virtual {v2, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 592
    .line 593
    .line 594
    const-string v3, " kHz"

    .line 595
    .line 596
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 597
    .line 598
    .line 599
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v2

    .line 603
    iput-object v2, p0, LM6/x;->k:Ljava/lang/String;

    .line 604
    .line 605
    iget-object v3, p0, LM6/x;->u:Landroid/widget/TextView;

    .line 606
    .line 607
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 608
    .line 609
    .line 610
    const v2, 0x7f0a0755

    .line 611
    .line 612
    .line 613
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 614
    .line 615
    .line 616
    move-result-object v2

    .line 617
    check-cast v2, Landroid/widget/TextView;

    .line 618
    .line 619
    new-instance v3, Ljava/lang/StringBuilder;

    .line 620
    .line 621
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 622
    .line 623
    .line 624
    const v6, 0x7f130014

    .line 625
    .line 626
    .line 627
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v6

    .line 631
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 632
    .line 633
    .line 634
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 635
    .line 636
    .line 637
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v3

    .line 641
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 642
    .line 643
    .line 644
    const v2, 0x7f0a0754

    .line 645
    .line 646
    .line 647
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 648
    .line 649
    .line 650
    move-result-object v2

    .line 651
    check-cast v2, Landroid/widget/TextView;

    .line 652
    .line 653
    new-instance v3, Ljava/lang/StringBuilder;

    .line 654
    .line 655
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 656
    .line 657
    .line 658
    iget v6, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 659
    .line 660
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 661
    .line 662
    .line 663
    iget v6, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 664
    .line 665
    const/4 v7, 0x1

    .line 666
    if-le v6, v7, :cond_8

    .line 667
    .line 668
    const-string v6, " bits"

    .line 669
    .line 670
    goto :goto_6

    .line 671
    :cond_8
    const-string v6, " bit"

    .line 672
    .line 673
    :goto_6
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 674
    .line 675
    .line 676
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v3

    .line 680
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 681
    .line 682
    .line 683
    const v2, 0x7f0a0165

    .line 684
    .line 685
    .line 686
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 687
    .line 688
    .line 689
    move-result-object v2

    .line 690
    check-cast v2, Landroid/widget/TextView;

    .line 691
    .line 692
    new-instance v3, Ljava/lang/StringBuilder;

    .line 693
    .line 694
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 695
    .line 696
    .line 697
    const v6, 0x7f130015

    .line 698
    .line 699
    .line 700
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object v6

    .line 704
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 705
    .line 706
    .line 707
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 708
    .line 709
    .line 710
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 711
    .line 712
    .line 713
    move-result-object v3

    .line 714
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 715
    .line 716
    .line 717
    const v2, 0x7f0a015e

    .line 718
    .line 719
    .line 720
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 721
    .line 722
    .line 723
    move-result-object v2

    .line 724
    check-cast v2, Landroid/widget/TextView;

    .line 725
    .line 726
    new-instance v3, Ljava/lang/StringBuilder;

    .line 727
    .line 728
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 729
    .line 730
    .line 731
    iget v6, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 732
    .line 733
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 734
    .line 735
    .line 736
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 737
    .line 738
    .line 739
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 740
    .line 741
    .line 742
    move-result-object v3

    .line 743
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 744
    .line 745
    .line 746
    iget v2, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 747
    .line 748
    const v3, 0x7f130739

    .line 749
    .line 750
    .line 751
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object v3

    .line 755
    invoke-static {v2, v3}, Lcom/hiby/music/sdk/MediaInfo;->saFormatToString(ILjava/lang/String;)Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v2

    .line 759
    iput-object v2, p0, LM6/x;->i:Ljava/lang/String;

    .line 760
    .line 761
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 762
    .line 763
    .line 764
    move-result-object v2

    .line 765
    invoke-virtual {v2}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 766
    .line 767
    .line 768
    move-result v2

    .line 769
    if-nez v2, :cond_9

    .line 770
    .line 771
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 772
    .line 773
    .line 774
    move-result-object v2

    .line 775
    invoke-virtual {v2}, Lcom/auraudio/music/tools/MmqStateTools;->getMmqInfomationFromJNI()V

    .line 776
    .line 777
    .line 778
    :cond_9
    const v2, 0x7f0a0659

    .line 779
    .line 780
    .line 781
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 782
    .line 783
    .line 784
    move-result-object v2

    .line 785
    check-cast v2, Landroid/widget/TextView;

    .line 786
    .line 787
    new-instance v3, Ljava/lang/StringBuilder;

    .line 788
    .line 789
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 790
    .line 791
    .line 792
    const v5, 0x7f13001a

    .line 793
    .line 794
    .line 795
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v0

    .line 799
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 800
    .line 801
    .line 802
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 803
    .line 804
    .line 805
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 806
    .line 807
    .line 808
    move-result-object v0

    .line 809
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 810
    .line 811
    .line 812
    const v0, 0x7f0a0657

    .line 813
    .line 814
    .line 815
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 816
    .line 817
    .line 818
    move-result-object v0

    .line 819
    check-cast v0, Landroid/widget/TextView;

    .line 820
    .line 821
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 822
    .line 823
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 824
    .line 825
    .line 826
    move-result v2

    .line 827
    if-nez v2, :cond_a

    .line 828
    .line 829
    const-string v2, "http://127.0.0.1"

    .line 830
    .line 831
    invoke-virtual {p3, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 832
    .line 833
    .line 834
    move-result v2

    .line 835
    if-eqz v2, :cond_a

    .line 836
    .line 837
    invoke-static {p3}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->stripPath(Ljava/lang/String;)Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v1

    .line 841
    goto :goto_7

    .line 842
    :cond_a
    if-eqz p3, :cond_b

    .line 843
    .line 844
    const-string v2, "http"

    .line 845
    .line 846
    invoke-virtual {p3, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 847
    .line 848
    .line 849
    move-result v2

    .line 850
    if-eqz v2, :cond_b

    .line 851
    .line 852
    goto :goto_7

    .line 853
    :cond_b
    move-object v1, p3

    .line 854
    :goto_7
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 855
    .line 856
    .line 857
    invoke-static {v0, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 858
    .line 859
    .line 860
    const p1, 0x7f0a01b2

    .line 861
    .line 862
    .line 863
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 864
    .line 865
    .line 866
    move-result-object p1

    .line 867
    check-cast p1, Landroid/widget/TextView;

    .line 868
    .line 869
    const/16 p2, 0x8

    .line 870
    .line 871
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 872
    .line 873
    .line 874
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, LM6/x;->g:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, LM6/x;->g:I

    .line 8
    .line 9
    invoke-direct {p0}, LM6/x;->t2()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->onActivityPause()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 24
    .line 25
    .line 26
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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    :goto_0
    iput-object p2, p0, LM6/x;->b:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    const/4 p3, 0x0

    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    instance-of p2, p2, Lcom/auraudio/music/Activity/Main3Activity;

    .line 30
    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    const p2, 0x7f0d0147

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const p2, 0x7f0d0146

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    instance-of p2, p2, Lcom/auraudio/music/Activity/Main3Activity;

    .line 54
    .line 55
    if-eqz p2, :cond_3

    .line 56
    .line 57
    const p2, 0x7f0d0145

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    const p2, 0x7f0d0144

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    :goto_1
    const p2, 0x7f0a01c6

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    iput-object p2, p0, LM6/x;->a:Landroid/view/View;

    .line 80
    .line 81
    iget-object p3, p0, LM6/x;->b:Landroid/content/Context;

    .line 82
    .line 83
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    const v0, 0x7f06040c

    .line 88
    .line 89
    .line 90
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    invoke-virtual {p2, p3}, Landroid/view/View;->setBackgroundColor(I)V

    .line 95
    .line 96
    .line 97
    iget-object p2, p0, LM6/x;->a:Landroid/view/View;

    .line 98
    .line 99
    invoke-virtual {p0, p2}, LM6/x;->v2(Landroid/view/View;)V

    .line 100
    .line 101
    .line 102
    iget-object p2, p0, LM6/x;->a:Landroid/view/View;

    .line 103
    .line 104
    invoke-virtual {p0, p2}, LM6/x;->f2(Landroid/view/View;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, LM6/x;->n2()V

    .line 108
    .line 109
    .line 110
    invoke-direct {p0}, LM6/x;->updateUI()V

    .line 111
    .line 112
    .line 113
    iget-object p2, p0, LM6/x;->a:Landroid/view/View;

    .line 114
    .line 115
    invoke-virtual {p0, p2}, LM6/x;->y2(Landroid/view/View;)V

    .line 116
    .line 117
    .line 118
    return-object p1
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LM6/x;->t2()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->onActivityPause()V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LM6/x;->m:LM6/x$g;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, LM6/x;->m:LM6/x$g;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->unregisterRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LM6/x;->g2()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LM6/x;->e2()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, LM6/x;->h2()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->updataRoonImageAndLengResouce()V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->updateMmqInfoOnceTime()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, LM6/x$a;

    .line 9
    .line 10
    invoke-direct {v1, p0}, LM6/x$a;-><init>(LM6/x;)V

    .line 11
    .line 12
    .line 13
    const-string v2, "OnlineAudioMetaHelper"

    .line 14
    .line 15
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->setOnlineAudioMetaListener(Ljava/lang/String;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "OnlineAudioMetaHelper"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->removeOnlineAudioMetaListener(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LM6/x;->j2()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public p2(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, LM6/w;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LM6/w;-><init>(LM6/x;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final q2(Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130737

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v2, 0x7f0a05be

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroid/widget/TextView;

    .line 20
    .line 21
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const v4, 0x7f130635

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v4, ":"

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    const v2, 0x7f0a05bd

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Landroid/widget/TextView;

    .line 56
    .line 57
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->name:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v2, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 63
    .line 64
    .line 65
    const v2, 0x7f0a0097

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Landroid/widget/TextView;

    .line 73
    .line 74
    new-instance v3, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const v5, 0x7f130012

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    const v2, 0x7f0a007d

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    check-cast v2, Landroid/widget/TextView;

    .line 107
    .line 108
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    .line 109
    .line 110
    const-string v5, ""

    .line 111
    .line 112
    if-eqz v3, :cond_0

    .line 113
    .line 114
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    iget-object v6, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    if-nez v6, :cond_0

    .line 125
    .line 126
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 127
    .line 128
    invoke-static {p1, v6}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    if-eqz v6, :cond_1

    .line 137
    .line 138
    :cond_0
    move-object v3, v1

    .line 139
    :cond_1
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 140
    .line 141
    .line 142
    invoke-static {v2, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 143
    .line 144
    .line 145
    const v2, 0x7f0a0a3b

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    check-cast v2, Landroid/widget/TextView;

    .line 153
    .line 154
    new-instance v3, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    const v6, 0x7f1307d0

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 177
    .line 178
    .line 179
    const v2, 0x7f0a0a3a

    .line 180
    .line 181
    .line 182
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    check-cast v2, Landroid/widget/TextView;

    .line 187
    .line 188
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->workName:Ljava/lang/String;

    .line 189
    .line 190
    if-eqz v3, :cond_3

    .line 191
    .line 192
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-eqz v3, :cond_2

    .line 197
    .line 198
    goto :goto_0

    .line 199
    :cond_2
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->workName:Ljava/lang/String;

    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_3
    :goto_0
    move-object v3, v1

    .line 203
    :goto_1
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 204
    .line 205
    .line 206
    const v2, 0x7f0a0843

    .line 207
    .line 208
    .line 209
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    check-cast v2, Landroid/widget/TextView;

    .line 214
    .line 215
    new-instance v3, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 218
    .line 219
    .line 220
    const v6, 0x7f1301a1

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v6

    .line 227
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 238
    .line 239
    .line 240
    const v2, 0x7f0a0841

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    check-cast v2, Landroid/widget/TextView;

    .line 248
    .line 249
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->composer:Ljava/lang/String;

    .line 250
    .line 251
    if-eqz v3, :cond_5

    .line 252
    .line 253
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    if-nez v3, :cond_5

    .line 258
    .line 259
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 260
    .line 261
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->composer:Ljava/lang/String;

    .line 266
    .line 267
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result p1

    .line 271
    if-eqz p1, :cond_4

    .line 272
    .line 273
    goto :goto_2

    .line 274
    :cond_4
    iget-object v1, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->composer:Ljava/lang/String;

    .line 275
    .line 276
    :cond_5
    :goto_2
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    invoke-virtual {v2, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 284
    .line 285
    .line 286
    const p1, 0x7f0a0493

    .line 287
    .line 288
    .line 289
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    check-cast p1, Landroid/widget/TextView;

    .line 294
    .line 295
    new-instance v1, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 298
    .line 299
    .line 300
    const v2, 0x7f13001d

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 318
    .line 319
    .line 320
    const p1, 0x7f0a0492

    .line 321
    .line 322
    .line 323
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    check-cast p1, Landroid/widget/TextView;

    .line 328
    .line 329
    iget v1, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    .line 330
    .line 331
    int-to-long v1, v1

    .line 332
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 337
    .line 338
    .line 339
    const p1, 0x7f0a07c4

    .line 340
    .line 341
    .line 342
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    check-cast p1, Landroid/widget/TextView;

    .line 347
    .line 348
    new-instance v1, Ljava/lang/StringBuilder;

    .line 349
    .line 350
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 351
    .line 352
    .line 353
    const v2, 0x7f13001b

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 371
    .line 372
    .line 373
    const p1, 0x7f0a07c3

    .line 374
    .line 375
    .line 376
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 377
    .line 378
    .line 379
    move-result-object p1

    .line 380
    check-cast p1, Landroid/widget/TextView;

    .line 381
    .line 382
    new-instance v1, Ljava/text/DecimalFormat;

    .line 383
    .line 384
    const-string v2, "#0.00"

    .line 385
    .line 386
    invoke-direct {v1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    iget-object v2, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    .line 390
    .line 391
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 392
    .line 393
    .line 394
    move-result-wide v2

    .line 395
    long-to-float v2, v2

    .line 396
    const/high16 v3, 0x44800000    # 1024.0f

    .line 397
    .line 398
    div-float/2addr v2, v3

    .line 399
    div-float/2addr v2, v3

    .line 400
    float-to-double v2, v2

    .line 401
    invoke-virtual {v1, v2, v3}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    new-instance v2, Ljava/lang/StringBuilder;

    .line 406
    .line 407
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    const-string v1, " MB"

    .line 414
    .line 415
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 423
    .line 424
    .line 425
    const p1, 0x7f0a00e9

    .line 426
    .line 427
    .line 428
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 429
    .line 430
    .line 431
    move-result-object p1

    .line 432
    check-cast p1, Landroid/widget/TextView;

    .line 433
    .line 434
    new-instance v1, Ljava/lang/StringBuilder;

    .line 435
    .line 436
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 437
    .line 438
    .line 439
    const v2, 0x7f1300cf

    .line 440
    .line 441
    .line 442
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v2

    .line 446
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 457
    .line 458
    .line 459
    const p1, 0x7f0a00e7

    .line 460
    .line 461
    .line 462
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 463
    .line 464
    .line 465
    move-result-object p1

    .line 466
    check-cast p1, Landroid/widget/TextView;

    .line 467
    .line 468
    iget-object v1, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    .line 469
    .line 470
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 471
    .line 472
    .line 473
    move-result-wide v1

    .line 474
    const-wide/16 v5, 0x8

    .line 475
    .line 476
    mul-long v1, v1, v5

    .line 477
    .line 478
    iget v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    .line 479
    .line 480
    int-to-long v5, v3

    .line 481
    div-long/2addr v1, v5

    .line 482
    new-instance v3, Ljava/lang/StringBuilder;

    .line 483
    .line 484
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 488
    .line 489
    .line 490
    const-string v1, " kbps"

    .line 491
    .line 492
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 493
    .line 494
    .line 495
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 500
    .line 501
    .line 502
    const p1, 0x7f0a0753

    .line 503
    .line 504
    .line 505
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 506
    .line 507
    .line 508
    move-result-object p1

    .line 509
    check-cast p1, Landroid/widget/TextView;

    .line 510
    .line 511
    new-instance v1, Ljava/lang/StringBuilder;

    .line 512
    .line 513
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 514
    .line 515
    .line 516
    const v2, 0x7f1305b3

    .line 517
    .line 518
    .line 519
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v2

    .line 523
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 524
    .line 525
    .line 526
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 527
    .line 528
    .line 529
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 534
    .line 535
    .line 536
    const p1, 0x7f0a0752

    .line 537
    .line 538
    .line 539
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 540
    .line 541
    .line 542
    move-result-object p1

    .line 543
    check-cast p1, Landroid/widget/TextView;

    .line 544
    .line 545
    new-instance v1, Ljava/lang/StringBuilder;

    .line 546
    .line 547
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 548
    .line 549
    .line 550
    iget-wide v2, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleRate:J

    .line 551
    .line 552
    long-to-double v2, v2

    .line 553
    const-wide v5, 0x408f400000000000L    # 1000.0

    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    div-double/2addr v2, v5

    .line 559
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    const-string v2, " kHz"

    .line 563
    .line 564
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 565
    .line 566
    .line 567
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v1

    .line 571
    iput-object v1, p0, LM6/x;->k:Ljava/lang/String;

    .line 572
    .line 573
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 574
    .line 575
    .line 576
    const p1, 0x7f0a0755

    .line 577
    .line 578
    .line 579
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 580
    .line 581
    .line 582
    move-result-object p1

    .line 583
    check-cast p1, Landroid/widget/TextView;

    .line 584
    .line 585
    new-instance v1, Ljava/lang/StringBuilder;

    .line 586
    .line 587
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 588
    .line 589
    .line 590
    const v2, 0x7f130014

    .line 591
    .line 592
    .line 593
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 598
    .line 599
    .line 600
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 601
    .line 602
    .line 603
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v1

    .line 607
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 608
    .line 609
    .line 610
    const p1, 0x7f0a0754

    .line 611
    .line 612
    .line 613
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 614
    .line 615
    .line 616
    move-result-object p1

    .line 617
    check-cast p1, Landroid/widget/TextView;

    .line 618
    .line 619
    new-instance v1, Ljava/lang/StringBuilder;

    .line 620
    .line 621
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 622
    .line 623
    .line 624
    iget v2, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleSize:I

    .line 625
    .line 626
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 627
    .line 628
    .line 629
    const-string v2, " bits"

    .line 630
    .line 631
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 632
    .line 633
    .line 634
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object v1

    .line 638
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 639
    .line 640
    .line 641
    const p1, 0x7f0a0165

    .line 642
    .line 643
    .line 644
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 645
    .line 646
    .line 647
    move-result-object p1

    .line 648
    check-cast p1, Landroid/widget/TextView;

    .line 649
    .line 650
    new-instance v1, Ljava/lang/StringBuilder;

    .line 651
    .line 652
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 653
    .line 654
    .line 655
    const v2, 0x7f130015

    .line 656
    .line 657
    .line 658
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v0

    .line 662
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 663
    .line 664
    .line 665
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 666
    .line 667
    .line 668
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    move-result-object v0

    .line 672
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 673
    .line 674
    .line 675
    const p1, 0x7f0a015e

    .line 676
    .line 677
    .line 678
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 679
    .line 680
    .line 681
    move-result-object p1

    .line 682
    check-cast p1, Landroid/widget/TextView;

    .line 683
    .line 684
    const-string v0, "2"

    .line 685
    .line 686
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 687
    .line 688
    .line 689
    iget-object p1, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->format:Ljava/lang/String;

    .line 690
    .line 691
    iput-object p1, p0, LM6/x;->i:Ljava/lang/String;

    .line 692
    .line 693
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 694
    .line 695
    .line 696
    move-result-object p1

    .line 697
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 698
    .line 699
    .line 700
    move-result p1

    .line 701
    if-nez p1, :cond_6

    .line 702
    .line 703
    iget-object p1, p0, LM6/x;->i:Ljava/lang/String;

    .line 704
    .line 705
    invoke-virtual {p0, p1}, LM6/x;->l2(Ljava/lang/String;)V

    .line 706
    .line 707
    .line 708
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 709
    .line 710
    .line 711
    move-result-object p1

    .line 712
    invoke-virtual {p1}, Lcom/auraudio/music/tools/MmqStateTools;->getMmqInfomationFromJNI()V

    .line 713
    .line 714
    .line 715
    :cond_6
    const p1, 0x7f0a0659

    .line 716
    .line 717
    .line 718
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 719
    .line 720
    .line 721
    move-result-object p1

    .line 722
    check-cast p1, Landroid/widget/TextView;

    .line 723
    .line 724
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 725
    .line 726
    .line 727
    move-result-object p1

    .line 728
    check-cast p1, Landroid/view/View;

    .line 729
    .line 730
    const/16 p3, 0x8

    .line 731
    .line 732
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 733
    .line 734
    .line 735
    const p1, 0x7f0a01b2

    .line 736
    .line 737
    .line 738
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 739
    .line 740
    .line 741
    move-result-object p1

    .line 742
    check-cast p1, Landroid/widget/TextView;

    .line 743
    .line 744
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 745
    .line 746
    .line 747
    return-void
.end method

.method public final r2(Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f130737

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget v2, p4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 13
    .line 14
    iput v2, p0, LM6/x;->f:I

    .line 15
    .line 16
    const v2, 0x7f0a05be

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Landroid/widget/TextView;

    .line 24
    .line 25
    new-instance v3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const v4, 0x7f130635

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v4, ":"

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    const v2, 0x7f0a05bd

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Landroid/widget/TextView;

    .line 60
    .line 61
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->name:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v2, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 67
    .line 68
    .line 69
    const v2, 0x7f0a0097

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Landroid/widget/TextView;

    .line 77
    .line 78
    new-instance v3, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const v5, 0x7f130012

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    const v2, 0x7f0a007d

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Landroid/widget/TextView;

    .line 111
    .line 112
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    .line 113
    .line 114
    const-string v5, ""

    .line 115
    .line 116
    if-eqz v3, :cond_0

    .line 117
    .line 118
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iget-object v6, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-nez v6, :cond_0

    .line 129
    .line 130
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 131
    .line 132
    invoke-static {p1, v6}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-eqz v6, :cond_1

    .line 141
    .line 142
    :cond_0
    move-object v3, v1

    .line 143
    :cond_1
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v2, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 147
    .line 148
    .line 149
    const v2, 0x7f0a0a3b

    .line 150
    .line 151
    .line 152
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    check-cast v2, Landroid/widget/TextView;

    .line 157
    .line 158
    new-instance v3, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const v6, 0x7f1307d0

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    const v2, 0x7f0a0a3a

    .line 184
    .line 185
    .line 186
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    check-cast v2, Landroid/widget/TextView;

    .line 191
    .line 192
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->workName:Ljava/lang/String;

    .line 193
    .line 194
    if-eqz v3, :cond_3

    .line 195
    .line 196
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    if-eqz v3, :cond_2

    .line 201
    .line 202
    goto :goto_0

    .line 203
    :cond_2
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->workName:Ljava/lang/String;

    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_3
    :goto_0
    move-object v3, v1

    .line 207
    :goto_1
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 208
    .line 209
    .line 210
    const v2, 0x7f0a0843

    .line 211
    .line 212
    .line 213
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    check-cast v2, Landroid/widget/TextView;

    .line 218
    .line 219
    new-instance v3, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 222
    .line 223
    .line 224
    const v6, 0x7f1301a1

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v6

    .line 231
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 242
    .line 243
    .line 244
    const v2, 0x7f0a0841

    .line 245
    .line 246
    .line 247
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    check-cast v2, Landroid/widget/TextView;

    .line 252
    .line 253
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->composer:Ljava/lang/String;

    .line 254
    .line 255
    if-eqz v3, :cond_5

    .line 256
    .line 257
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    if-nez v3, :cond_5

    .line 262
    .line 263
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 264
    .line 265
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    iget-object v3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->composer:Ljava/lang/String;

    .line 270
    .line 271
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result p1

    .line 275
    if-eqz p1, :cond_4

    .line 276
    .line 277
    goto :goto_2

    .line 278
    :cond_4
    iget-object v1, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->composer:Ljava/lang/String;

    .line 279
    .line 280
    :cond_5
    :goto_2
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 281
    .line 282
    .line 283
    const p1, 0x7f0a0493

    .line 284
    .line 285
    .line 286
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    check-cast p1, Landroid/widget/TextView;

    .line 291
    .line 292
    new-instance v1, Ljava/lang/StringBuilder;

    .line 293
    .line 294
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 295
    .line 296
    .line 297
    const v2, 0x7f13001d

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 315
    .line 316
    .line 317
    const p1, 0x7f0a0492

    .line 318
    .line 319
    .line 320
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    check-cast p1, Landroid/widget/TextView;

    .line 325
    .line 326
    iget v1, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    .line 327
    .line 328
    int-to-long v1, v1

    .line 329
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 334
    .line 335
    .line 336
    const p1, 0x7f0a07c4

    .line 337
    .line 338
    .line 339
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    check-cast p1, Landroid/widget/TextView;

    .line 344
    .line 345
    new-instance v1, Ljava/lang/StringBuilder;

    .line 346
    .line 347
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 348
    .line 349
    .line 350
    const v2, 0x7f13001b

    .line 351
    .line 352
    .line 353
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 368
    .line 369
    .line 370
    const p1, 0x7f0a07c3

    .line 371
    .line 372
    .line 373
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    check-cast p1, Landroid/widget/TextView;

    .line 378
    .line 379
    new-instance v1, Ljava/text/DecimalFormat;

    .line 380
    .line 381
    const-string v2, "#0.00"

    .line 382
    .line 383
    invoke-direct {v1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    new-instance v1, Ljava/lang/StringBuilder;

    .line 387
    .line 388
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 389
    .line 390
    .line 391
    iget-object v2, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    .line 392
    .line 393
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    const-string v2, " MB"

    .line 397
    .line 398
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 406
    .line 407
    .line 408
    const p1, 0x7f0a00e9

    .line 409
    .line 410
    .line 411
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 412
    .line 413
    .line 414
    move-result-object p1

    .line 415
    check-cast p1, Landroid/widget/TextView;

    .line 416
    .line 417
    new-instance v1, Ljava/lang/StringBuilder;

    .line 418
    .line 419
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 420
    .line 421
    .line 422
    const v2, 0x7f1300cf

    .line 423
    .line 424
    .line 425
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 440
    .line 441
    .line 442
    const p1, 0x7f0a00e7

    .line 443
    .line 444
    .line 445
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 446
    .line 447
    .line 448
    move-result-object p1

    .line 449
    check-cast p1, Landroid/widget/TextView;

    .line 450
    .line 451
    iget-object v1, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    .line 452
    .line 453
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 454
    .line 455
    .line 456
    move-result-wide v1

    .line 457
    const-wide/high16 v5, 0x4090000000000000L    # 1024.0

    .line 458
    .line 459
    mul-double v1, v1, v5

    .line 460
    .line 461
    mul-double v1, v1, v5

    .line 462
    .line 463
    const-wide/high16 v5, 0x4020000000000000L    # 8.0

    .line 464
    .line 465
    mul-double v1, v1, v5

    .line 466
    .line 467
    iget p3, p3, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    .line 468
    .line 469
    int-to-double v5, p3

    .line 470
    div-double/2addr v1, v5

    .line 471
    double-to-long v1, v1

    .line 472
    new-instance p3, Ljava/lang/StringBuilder;

    .line 473
    .line 474
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 475
    .line 476
    .line 477
    invoke-virtual {p3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    const-string v1, " kbps"

    .line 481
    .line 482
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object p3

    .line 489
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 490
    .line 491
    .line 492
    new-instance p1, Ljava/lang/StringBuilder;

    .line 493
    .line 494
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 495
    .line 496
    .line 497
    iget-wide v1, p4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 498
    .line 499
    long-to-double v1, v1

    .line 500
    const-wide v5, 0x408f400000000000L    # 1000.0

    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    div-double/2addr v1, v5

    .line 506
    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    const-string p3, " kHz"

    .line 510
    .line 511
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 512
    .line 513
    .line 514
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object p1

    .line 518
    iput-object p1, p0, LM6/x;->k:Ljava/lang/String;

    .line 519
    .line 520
    iget p1, p4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 521
    .line 522
    const p3, 0x7f130739

    .line 523
    .line 524
    .line 525
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object p3

    .line 529
    invoke-static {p1, p3}, Lcom/hiby/music/sdk/MediaInfo;->saFormatToString(ILjava/lang/String;)Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object p1

    .line 533
    iput-object p1, p0, LM6/x;->i:Ljava/lang/String;

    .line 534
    .line 535
    const p1, 0x7f0a0753

    .line 536
    .line 537
    .line 538
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 539
    .line 540
    .line 541
    move-result-object p1

    .line 542
    check-cast p1, Landroid/widget/TextView;

    .line 543
    .line 544
    new-instance p3, Ljava/lang/StringBuilder;

    .line 545
    .line 546
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 547
    .line 548
    .line 549
    const v1, 0x7f1305b3

    .line 550
    .line 551
    .line 552
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object v1

    .line 556
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object p3

    .line 566
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 567
    .line 568
    .line 569
    const p1, 0x7f0a0752

    .line 570
    .line 571
    .line 572
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 573
    .line 574
    .line 575
    move-result-object p1

    .line 576
    check-cast p1, Landroid/widget/TextView;

    .line 577
    .line 578
    iput-object p1, p0, LM6/x;->u:Landroid/widget/TextView;

    .line 579
    .line 580
    const p1, 0x7f0a0755

    .line 581
    .line 582
    .line 583
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 584
    .line 585
    .line 586
    move-result-object p1

    .line 587
    check-cast p1, Landroid/widget/TextView;

    .line 588
    .line 589
    new-instance p3, Ljava/lang/StringBuilder;

    .line 590
    .line 591
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 592
    .line 593
    .line 594
    const v1, 0x7f130014

    .line 595
    .line 596
    .line 597
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 602
    .line 603
    .line 604
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 605
    .line 606
    .line 607
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object p3

    .line 611
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 612
    .line 613
    .line 614
    const p1, 0x7f0a0754

    .line 615
    .line 616
    .line 617
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 618
    .line 619
    .line 620
    move-result-object p1

    .line 621
    check-cast p1, Landroid/widget/TextView;

    .line 622
    .line 623
    new-instance p3, Ljava/lang/StringBuilder;

    .line 624
    .line 625
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 626
    .line 627
    .line 628
    iget p4, p4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 629
    .line 630
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 631
    .line 632
    .line 633
    const-string p4, " bits"

    .line 634
    .line 635
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object p3

    .line 642
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 643
    .line 644
    .line 645
    const p1, 0x7f0a0165

    .line 646
    .line 647
    .line 648
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 649
    .line 650
    .line 651
    move-result-object p1

    .line 652
    check-cast p1, Landroid/widget/TextView;

    .line 653
    .line 654
    new-instance p3, Ljava/lang/StringBuilder;

    .line 655
    .line 656
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 657
    .line 658
    .line 659
    const p4, 0x7f130015

    .line 660
    .line 661
    .line 662
    invoke-virtual {v0, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object p4

    .line 666
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 667
    .line 668
    .line 669
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 670
    .line 671
    .line 672
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 673
    .line 674
    .line 675
    move-result-object p3

    .line 676
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 677
    .line 678
    .line 679
    const p1, 0x7f0a015e

    .line 680
    .line 681
    .line 682
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 683
    .line 684
    .line 685
    move-result-object p1

    .line 686
    check-cast p1, Landroid/widget/TextView;

    .line 687
    .line 688
    const-string p3, "2"

    .line 689
    .line 690
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 691
    .line 692
    .line 693
    const p1, 0x7f0a0659

    .line 694
    .line 695
    .line 696
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 697
    .line 698
    .line 699
    move-result-object p1

    .line 700
    check-cast p1, Landroid/widget/TextView;

    .line 701
    .line 702
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 703
    .line 704
    .line 705
    move-result-object p1

    .line 706
    check-cast p1, Landroid/view/View;

    .line 707
    .line 708
    const/16 p3, 0x8

    .line 709
    .line 710
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 711
    .line 712
    .line 713
    const p1, 0x7f0a01b2

    .line 714
    .line 715
    .line 716
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 717
    .line 718
    .line 719
    move-result-object p1

    .line 720
    check-cast p1, Landroid/widget/TextView;

    .line 721
    .line 722
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 723
    .line 724
    .line 725
    invoke-direct {p0}, LM6/x;->x2()V

    .line 726
    .line 727
    .line 728
    return-void
.end method

.method public final u2(Landroid/content/Context;Landroid/view/View;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 8

    .line 1
    if-eqz p4, :cond_e

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_8

    .line 10
    .line 11
    :cond_0
    if-eqz p3, :cond_2

    .line 12
    .line 13
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 18
    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 26
    .line 27
    if-eq v0, v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 34
    .line 35
    if-ne v0, v1, :cond_2

    .line 36
    .line 37
    :cond_1
    return-void

    .line 38
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget v1, p4, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 47
    .line 48
    iput v1, p0, LM6/x;->f:I

    .line 49
    .line 50
    iget-object v1, p0, LM6/x;->a:Landroid/view/View;

    .line 51
    .line 52
    if-eqz v1, :cond_e

    .line 53
    .line 54
    const-class v1, LM6/x;

    .line 55
    .line 56
    monitor-enter v1

    .line 57
    const v2, 0x7f130737

    .line 58
    .line 59
    .line 60
    :try_start_0
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const v3, 0x7f0a05be

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    check-cast v3, Landroid/widget/TextView;

    .line 72
    .line 73
    new-instance v4, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    const v5, 0x7f130635

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v5, ":"

    .line 89
    .line 90
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    const v3, 0x7f0a05bd

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    check-cast v3, Landroid/widget/TextView;

    .line 108
    .line 109
    iget-object v4, p4, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    invoke-static {v3, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 115
    .line 116
    .line 117
    const v3, 0x7f0a0097

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    check-cast v3, Landroid/widget/TextView;

    .line 125
    .line 126
    new-instance v4, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    const v5, 0x7f130012

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v5, ":"

    .line 142
    .line 143
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    const v3, 0x7f0a007d

    .line 154
    .line 155
    .line 156
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    check-cast v3, Landroid/widget/TextView;

    .line 161
    .line 162
    invoke-virtual {p0, p3, p4}, LM6/x;->a2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    if-eqz v4, :cond_3

    .line 167
    .line 168
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/Util;->filterAlbumSign(Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    const-string v6, ""

    .line 173
    .line 174
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    if-nez v4, :cond_3

    .line 179
    .line 180
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->AlbumDBName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 181
    .line 182
    invoke-static {p1, v4}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    if-eqz v4, :cond_4

    .line 191
    .line 192
    goto :goto_0

    .line 193
    :catchall_0
    move-exception p1

    .line 194
    goto/16 :goto_7

    .line 195
    .line 196
    :cond_3
    :goto_0
    move-object v5, v2

    .line 197
    :cond_4
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v3, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 201
    .line 202
    .line 203
    const v3, 0x7f0a00ba

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    check-cast v3, Landroid/widget/TextView;

    .line 211
    .line 212
    new-instance v4, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 215
    .line 216
    .line 217
    const v5, 0x7f130013

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    const-string v5, ":"

    .line 228
    .line 229
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 237
    .line 238
    .line 239
    const v3, 0x7f0a00b9

    .line 240
    .line 241
    .line 242
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    check-cast v3, Landroid/widget/TextView;

    .line 247
    .line 248
    iget-object v4, p4, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 249
    .line 250
    if-eqz v4, :cond_6

    .line 251
    .line 252
    const-string v5, ""

    .line 253
    .line 254
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v4

    .line 258
    if-nez v4, :cond_6

    .line 259
    .line 260
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 261
    .line 262
    invoke-static {p1, v4}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v4

    .line 266
    iget-object v5, p4, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 267
    .line 268
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    if-eqz v4, :cond_5

    .line 273
    .line 274
    goto :goto_1

    .line 275
    :cond_5
    iget-object v4, p4, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 276
    .line 277
    goto :goto_2

    .line 278
    :cond_6
    :goto_1
    move-object v4, v2

    .line 279
    :goto_2
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 280
    .line 281
    .line 282
    const v3, 0x7f0a0a3b

    .line 283
    .line 284
    .line 285
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    check-cast v3, Landroid/widget/TextView;

    .line 290
    .line 291
    new-instance v4, Ljava/lang/StringBuilder;

    .line 292
    .line 293
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 294
    .line 295
    .line 296
    const v5, 0x7f13001f

    .line 297
    .line 298
    .line 299
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    const-string v5, ":"

    .line 307
    .line 308
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 316
    .line 317
    .line 318
    const v3, 0x7f0a0a3a

    .line 319
    .line 320
    .line 321
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    check-cast v3, Landroid/widget/TextView;

    .line 326
    .line 327
    invoke-virtual {p0, p3, p4}, LM6/x;->b2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/hiby/music/sdk/MediaInfo;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object p3

    .line 331
    if-eqz p3, :cond_7

    .line 332
    .line 333
    const-string v4, ""

    .line 334
    .line 335
    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    if-eqz v4, :cond_8

    .line 340
    .line 341
    :cond_7
    move-object p3, v2

    .line 342
    :cond_8
    invoke-virtual {v3, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 343
    .line 344
    .line 345
    const p3, 0x7f0a0843

    .line 346
    .line 347
    .line 348
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 349
    .line 350
    .line 351
    move-result-object p3

    .line 352
    check-cast p3, Landroid/widget/TextView;

    .line 353
    .line 354
    new-instance v3, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 357
    .line 358
    .line 359
    const v4, 0x7f13001c

    .line 360
    .line 361
    .line 362
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v4

    .line 366
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    const-string v4, ":"

    .line 370
    .line 371
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 379
    .line 380
    .line 381
    const p3, 0x7f0a0841

    .line 382
    .line 383
    .line 384
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 385
    .line 386
    .line 387
    move-result-object p3

    .line 388
    check-cast p3, Landroid/widget/TextView;

    .line 389
    .line 390
    iget-object v3, p4, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 391
    .line 392
    if-eqz v3, :cond_a

    .line 393
    .line 394
    const-string v4, ""

    .line 395
    .line 396
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    move-result v3

    .line 400
    if-nez v3, :cond_a

    .line 401
    .line 402
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 403
    .line 404
    invoke-static {p1, v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    iget-object v4, p4, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 409
    .line 410
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    move-result v3

    .line 414
    if-eqz v3, :cond_9

    .line 415
    .line 416
    goto :goto_3

    .line 417
    :cond_9
    iget-object v3, p4, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 418
    .line 419
    goto :goto_4

    .line 420
    :cond_a
    :goto_3
    move-object v3, v2

    .line 421
    :goto_4
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 422
    .line 423
    .line 424
    const p3, 0x7f0a0493

    .line 425
    .line 426
    .line 427
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 428
    .line 429
    .line 430
    move-result-object p3

    .line 431
    check-cast p3, Landroid/widget/TextView;

    .line 432
    .line 433
    new-instance v3, Ljava/lang/StringBuilder;

    .line 434
    .line 435
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 436
    .line 437
    .line 438
    const v4, 0x7f13001d

    .line 439
    .line 440
    .line 441
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    const-string v4, ":"

    .line 449
    .line 450
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 451
    .line 452
    .line 453
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 458
    .line 459
    .line 460
    const p3, 0x7f0a0492

    .line 461
    .line 462
    .line 463
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 464
    .line 465
    .line 466
    move-result-object p3

    .line 467
    check-cast p3, Landroid/widget/TextView;

    .line 468
    .line 469
    iget v3, p4, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 470
    .line 471
    int-to-long v3, v3

    .line 472
    invoke-static {v3, v4}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 477
    .line 478
    .line 479
    const p3, 0x7f0a07c4

    .line 480
    .line 481
    .line 482
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 483
    .line 484
    .line 485
    move-result-object p3

    .line 486
    check-cast p3, Landroid/widget/TextView;

    .line 487
    .line 488
    new-instance v3, Ljava/lang/StringBuilder;

    .line 489
    .line 490
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 491
    .line 492
    .line 493
    const v4, 0x7f13001b

    .line 494
    .line 495
    .line 496
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 501
    .line 502
    .line 503
    const-string v4, ":"

    .line 504
    .line 505
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    .line 508
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v3

    .line 512
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 513
    .line 514
    .line 515
    const p3, 0x7f0a07c3

    .line 516
    .line 517
    .line 518
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 519
    .line 520
    .line 521
    move-result-object p3

    .line 522
    check-cast p3, Landroid/widget/TextView;

    .line 523
    .line 524
    new-instance v3, Ljava/text/DecimalFormat;

    .line 525
    .line 526
    const-string v4, "#0.00"

    .line 527
    .line 528
    invoke-direct {v3, v4}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    iget-wide v4, p4, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 532
    .line 533
    long-to-float v4, v4

    .line 534
    const/high16 v5, 0x44800000    # 1024.0f

    .line 535
    .line 536
    div-float/2addr v4, v5

    .line 537
    div-float/2addr v4, v5

    .line 538
    float-to-double v4, v4

    .line 539
    invoke-virtual {v3, v4, v5}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v3

    .line 543
    new-instance v4, Ljava/lang/StringBuilder;

    .line 544
    .line 545
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 549
    .line 550
    .line 551
    const-string v3, " MB"

    .line 552
    .line 553
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v3

    .line 560
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 561
    .line 562
    .line 563
    const p3, 0x7f0a00e9

    .line 564
    .line 565
    .line 566
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 567
    .line 568
    .line 569
    move-result-object p3

    .line 570
    check-cast p3, Landroid/widget/TextView;

    .line 571
    .line 572
    new-instance v3, Ljava/lang/StringBuilder;

    .line 573
    .line 574
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 575
    .line 576
    .line 577
    const v4, 0x7f1300cf

    .line 578
    .line 579
    .line 580
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v4

    .line 584
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 585
    .line 586
    .line 587
    const-string v4, ":"

    .line 588
    .line 589
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    .line 592
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v3

    .line 596
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 597
    .line 598
    .line 599
    const p3, 0x7f0a00e7

    .line 600
    .line 601
    .line 602
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 603
    .line 604
    .line 605
    move-result-object p3

    .line 606
    check-cast p3, Landroid/widget/TextView;

    .line 607
    .line 608
    new-instance v3, Ljava/lang/StringBuilder;

    .line 609
    .line 610
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 611
    .line 612
    .line 613
    iget-wide v4, p4, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 614
    .line 615
    const-wide/16 v6, 0x3e8

    .line 616
    .line 617
    div-long/2addr v4, v6

    .line 618
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 619
    .line 620
    .line 621
    const-string v4, " kbps"

    .line 622
    .line 623
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 624
    .line 625
    .line 626
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v3

    .line 630
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 631
    .line 632
    .line 633
    const p3, 0x7f0a0755

    .line 634
    .line 635
    .line 636
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 637
    .line 638
    .line 639
    move-result-object p3

    .line 640
    check-cast p3, Landroid/widget/TextView;

    .line 641
    .line 642
    new-instance v3, Ljava/lang/StringBuilder;

    .line 643
    .line 644
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 645
    .line 646
    .line 647
    const v4, 0x7f130014

    .line 648
    .line 649
    .line 650
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 651
    .line 652
    .line 653
    move-result-object v4

    .line 654
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 655
    .line 656
    .line 657
    const-string v4, ":"

    .line 658
    .line 659
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 660
    .line 661
    .line 662
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v3

    .line 666
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 667
    .line 668
    .line 669
    const p3, 0x7f0a0754

    .line 670
    .line 671
    .line 672
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 673
    .line 674
    .line 675
    move-result-object p3

    .line 676
    check-cast p3, Landroid/widget/TextView;

    .line 677
    .line 678
    new-instance v3, Ljava/lang/StringBuilder;

    .line 679
    .line 680
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 681
    .line 682
    .line 683
    iget v4, p4, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 684
    .line 685
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 686
    .line 687
    .line 688
    iget v4, p4, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 689
    .line 690
    const/4 v5, 0x1

    .line 691
    if-le v4, v5, :cond_b

    .line 692
    .line 693
    const-string v4, " bits"

    .line 694
    .line 695
    goto :goto_5

    .line 696
    :cond_b
    const-string v4, " bit"

    .line 697
    .line 698
    :goto_5
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 699
    .line 700
    .line 701
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    move-result-object v3

    .line 705
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 706
    .line 707
    .line 708
    const p3, 0x7f0a0165

    .line 709
    .line 710
    .line 711
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 712
    .line 713
    .line 714
    move-result-object p3

    .line 715
    check-cast p3, Landroid/widget/TextView;

    .line 716
    .line 717
    new-instance v3, Ljava/lang/StringBuilder;

    .line 718
    .line 719
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 720
    .line 721
    .line 722
    const v4, 0x7f130015

    .line 723
    .line 724
    .line 725
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v4

    .line 729
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 730
    .line 731
    .line 732
    const-string v4, ":"

    .line 733
    .line 734
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 735
    .line 736
    .line 737
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 738
    .line 739
    .line 740
    move-result-object v3

    .line 741
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 742
    .line 743
    .line 744
    const p3, 0x7f0a015e

    .line 745
    .line 746
    .line 747
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 748
    .line 749
    .line 750
    move-result-object p3

    .line 751
    check-cast p3, Landroid/widget/TextView;

    .line 752
    .line 753
    new-instance v3, Ljava/lang/StringBuilder;

    .line 754
    .line 755
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 756
    .line 757
    .line 758
    iget v4, p4, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 759
    .line 760
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 761
    .line 762
    .line 763
    const-string v4, ""

    .line 764
    .line 765
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 766
    .line 767
    .line 768
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 769
    .line 770
    .line 771
    move-result-object v3

    .line 772
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 773
    .line 774
    .line 775
    const p3, 0x7f0a0376

    .line 776
    .line 777
    .line 778
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 779
    .line 780
    .line 781
    move-result-object p3

    .line 782
    check-cast p3, Landroid/widget/TextView;

    .line 783
    .line 784
    new-instance v3, Ljava/lang/StringBuilder;

    .line 785
    .line 786
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 787
    .line 788
    .line 789
    const v4, 0x7f1302da

    .line 790
    .line 791
    .line 792
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v4

    .line 796
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 797
    .line 798
    .line 799
    const-string v4, ":"

    .line 800
    .line 801
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 802
    .line 803
    .line 804
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 805
    .line 806
    .line 807
    move-result-object v3

    .line 808
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 809
    .line 810
    .line 811
    const p3, 0x7f0a0374

    .line 812
    .line 813
    .line 814
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 815
    .line 816
    .line 817
    move-result-object p3

    .line 818
    check-cast p3, Landroid/widget/TextView;

    .line 819
    .line 820
    iget v3, p4, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 821
    .line 822
    const v4, 0x7f130739

    .line 823
    .line 824
    .line 825
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 826
    .line 827
    .line 828
    move-result-object v4

    .line 829
    invoke-static {v3, v4}, Lcom/hiby/music/sdk/MediaInfo;->saFormatToString(ILjava/lang/String;)Ljava/lang/String;

    .line 830
    .line 831
    .line 832
    move-result-object v3

    .line 833
    iput-object v3, p0, LM6/x;->i:Ljava/lang/String;

    .line 834
    .line 835
    invoke-virtual {p3, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 836
    .line 837
    .line 838
    iget-object p3, p4, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 839
    .line 840
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 841
    .line 842
    .line 843
    move-result p4

    .line 844
    const v3, 0x7f0a0657

    .line 845
    .line 846
    .line 847
    const v4, 0x7f0a0659

    .line 848
    .line 849
    .line 850
    if-nez p4, :cond_c

    .line 851
    .line 852
    const-string p4, "http://127.0.0.1"

    .line 853
    .line 854
    invoke-virtual {p3, p4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 855
    .line 856
    .line 857
    move-result p4

    .line 858
    if-eqz p4, :cond_c

    .line 859
    .line 860
    const-string p4, "?path="

    .line 861
    .line 862
    invoke-virtual {p3, p4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 863
    .line 864
    .line 865
    move-result p4

    .line 866
    if-eqz p4, :cond_c

    .line 867
    .line 868
    invoke-virtual {p2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 869
    .line 870
    .line 871
    move-result-object p4

    .line 872
    check-cast p4, Landroid/widget/TextView;

    .line 873
    .line 874
    const/4 v0, 0x0

    .line 875
    invoke-virtual {p4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 876
    .line 877
    .line 878
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 879
    .line 880
    .line 881
    move-result-object p2

    .line 882
    check-cast p2, Landroid/widget/TextView;

    .line 883
    .line 884
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 885
    .line 886
    .line 887
    invoke-static {p3}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->stripPath(Ljava/lang/String;)Ljava/lang/String;

    .line 888
    .line 889
    .line 890
    move-result-object p3

    .line 891
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 892
    .line 893
    .line 894
    goto :goto_6

    .line 895
    :cond_c
    if-eqz p3, :cond_d

    .line 896
    .line 897
    const-string p4, "http"

    .line 898
    .line 899
    invoke-virtual {p3, p4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 900
    .line 901
    .line 902
    move-result p4

    .line 903
    if-eqz p4, :cond_d

    .line 904
    .line 905
    invoke-virtual {p2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 906
    .line 907
    .line 908
    move-result-object p3

    .line 909
    check-cast p3, Landroid/widget/TextView;

    .line 910
    .line 911
    const/4 p4, 0x4

    .line 912
    invoke-virtual {p3, p4}, Landroid/view/View;->setVisibility(I)V

    .line 913
    .line 914
    .line 915
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 916
    .line 917
    .line 918
    move-result-object p2

    .line 919
    check-cast p2, Landroid/widget/TextView;

    .line 920
    .line 921
    invoke-virtual {p2, p4}, Landroid/view/View;->setVisibility(I)V

    .line 922
    .line 923
    .line 924
    goto :goto_6

    .line 925
    :cond_d
    invoke-virtual {p2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 926
    .line 927
    .line 928
    move-result-object p4

    .line 929
    check-cast p4, Landroid/widget/TextView;

    .line 930
    .line 931
    new-instance v4, Ljava/lang/StringBuilder;

    .line 932
    .line 933
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 934
    .line 935
    .line 936
    const v5, 0x7f13001a

    .line 937
    .line 938
    .line 939
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 940
    .line 941
    .line 942
    move-result-object v0

    .line 943
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 944
    .line 945
    .line 946
    const-string v0, ":"

    .line 947
    .line 948
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 949
    .line 950
    .line 951
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 952
    .line 953
    .line 954
    move-result-object v0

    .line 955
    invoke-virtual {p4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 956
    .line 957
    .line 958
    invoke-virtual {p2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 959
    .line 960
    .line 961
    move-result-object p2

    .line 962
    check-cast p2, Landroid/widget/TextView;

    .line 963
    .line 964
    invoke-static {p3, v2}, Lcom/auraudio/music/tools/AudioOptionTool;->checkShowPath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 965
    .line 966
    .line 967
    move-result-object p3

    .line 968
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 969
    .line 970
    .line 971
    :goto_6
    invoke-static {p2, p1}, LM6/x;->s2(Landroid/widget/TextView;Landroid/content/Context;)V

    .line 972
    .line 973
    .line 974
    invoke-direct {p0}, LM6/x;->x2()V

    .line 975
    .line 976
    .line 977
    monitor-exit v1

    .line 978
    goto :goto_8

    .line 979
    :goto_7
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 980
    throw p1

    .line 981
    :cond_e
    :goto_8
    return-void
.end method

.method public final v2(Landroid/view/View;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, LM6/x;->b:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LM6/x;->a:Landroid/view/View;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const v1, 0x7f130737

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const v2, 0x7f0a05be

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Landroid/widget/TextView;

    .line 33
    .line 34
    new-instance v3, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const v4, 0x7f130635

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v4, ":"

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 62
    .line 63
    .line 64
    const v2, 0x7f0a05bd

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Landroid/widget/TextView;

    .line 72
    .line 73
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    const v2, 0x7f0a0097

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Landroid/widget/TextView;

    .line 84
    .line 85
    new-instance v3, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    const v5, 0x7f130012

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 111
    .line 112
    .line 113
    const v2, 0x7f0a007d

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    check-cast v2, Landroid/widget/TextView;

    .line 121
    .line 122
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    const v2, 0x7f0a00ba

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    check-cast v2, Landroid/widget/TextView;

    .line 133
    .line 134
    new-instance v3, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    const v5, 0x7f130013

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 160
    .line 161
    .line 162
    const v2, 0x7f0a00b9

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    check-cast v2, Landroid/widget/TextView;

    .line 170
    .line 171
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    const v2, 0x7f0a0a3b

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Landroid/widget/TextView;

    .line 182
    .line 183
    new-instance v3, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 186
    .line 187
    .line 188
    const v5, 0x7f13001f

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 206
    .line 207
    .line 208
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 209
    .line 210
    .line 211
    const v2, 0x7f0a0a3a

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    check-cast v2, Landroid/widget/TextView;

    .line 219
    .line 220
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 221
    .line 222
    .line 223
    const v2, 0x7f0a0843

    .line 224
    .line 225
    .line 226
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    check-cast v2, Landroid/widget/TextView;

    .line 231
    .line 232
    new-instance v3, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 235
    .line 236
    .line 237
    const v5, 0x7f13001c

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 255
    .line 256
    .line 257
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 258
    .line 259
    .line 260
    const v2, 0x7f0a0841

    .line 261
    .line 262
    .line 263
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    check-cast v2, Landroid/widget/TextView;

    .line 268
    .line 269
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 270
    .line 271
    .line 272
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 273
    .line 274
    .line 275
    const v2, 0x7f0a0493

    .line 276
    .line 277
    .line 278
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    check-cast v2, Landroid/widget/TextView;

    .line 283
    .line 284
    new-instance v3, Ljava/lang/StringBuilder;

    .line 285
    .line 286
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 287
    .line 288
    .line 289
    const v5, 0x7f13001d

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 307
    .line 308
    .line 309
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 310
    .line 311
    .line 312
    const v2, 0x7f0a0492

    .line 313
    .line 314
    .line 315
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    check-cast v2, Landroid/widget/TextView;

    .line 320
    .line 321
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 322
    .line 323
    .line 324
    const v2, 0x7f0a07c4

    .line 325
    .line 326
    .line 327
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    check-cast v2, Landroid/widget/TextView;

    .line 332
    .line 333
    new-instance v3, Ljava/lang/StringBuilder;

    .line 334
    .line 335
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 336
    .line 337
    .line 338
    const v5, 0x7f13001b

    .line 339
    .line 340
    .line 341
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v5

    .line 345
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 356
    .line 357
    .line 358
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 359
    .line 360
    .line 361
    const v2, 0x7f0a07c3

    .line 362
    .line 363
    .line 364
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    check-cast v2, Landroid/widget/TextView;

    .line 369
    .line 370
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 371
    .line 372
    .line 373
    const v2, 0x7f0a00e9

    .line 374
    .line 375
    .line 376
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    check-cast v2, Landroid/widget/TextView;

    .line 381
    .line 382
    new-instance v3, Ljava/lang/StringBuilder;

    .line 383
    .line 384
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 385
    .line 386
    .line 387
    const v5, 0x7f1300cf

    .line 388
    .line 389
    .line 390
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v5

    .line 394
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 405
    .line 406
    .line 407
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 408
    .line 409
    .line 410
    const v2, 0x7f0a00e7

    .line 411
    .line 412
    .line 413
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    check-cast v2, Landroid/widget/TextView;

    .line 418
    .line 419
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 420
    .line 421
    .line 422
    const v2, 0x7f0a0753

    .line 423
    .line 424
    .line 425
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    check-cast v2, Landroid/widget/TextView;

    .line 430
    .line 431
    new-instance v3, Ljava/lang/StringBuilder;

    .line 432
    .line 433
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 434
    .line 435
    .line 436
    const v5, 0x7f1305b3

    .line 437
    .line 438
    .line 439
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v5

    .line 443
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 454
    .line 455
    .line 456
    const v3, 0x7f0a0752

    .line 457
    .line 458
    .line 459
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 460
    .line 461
    .line 462
    move-result-object v5

    .line 463
    check-cast v5, Landroid/widget/TextView;

    .line 464
    .line 465
    iput-object v5, p0, LM6/x;->u:Landroid/widget/TextView;

    .line 466
    .line 467
    iput-object v1, p0, LM6/x;->k:Ljava/lang/String;

    .line 468
    .line 469
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 470
    .line 471
    .line 472
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 476
    .line 477
    .line 478
    move-result-object v2

    .line 479
    check-cast v2, Landroid/widget/TextView;

    .line 480
    .line 481
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 482
    .line 483
    .line 484
    const v2, 0x7f0a0755

    .line 485
    .line 486
    .line 487
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 488
    .line 489
    .line 490
    move-result-object v2

    .line 491
    check-cast v2, Landroid/widget/TextView;

    .line 492
    .line 493
    new-instance v3, Ljava/lang/StringBuilder;

    .line 494
    .line 495
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 496
    .line 497
    .line 498
    const v5, 0x7f130014

    .line 499
    .line 500
    .line 501
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v5

    .line 505
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    .line 508
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 509
    .line 510
    .line 511
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v3

    .line 515
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 516
    .line 517
    .line 518
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 519
    .line 520
    .line 521
    const v2, 0x7f0a0754

    .line 522
    .line 523
    .line 524
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    check-cast v2, Landroid/widget/TextView;

    .line 529
    .line 530
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 531
    .line 532
    .line 533
    const v2, 0x7f0a0165

    .line 534
    .line 535
    .line 536
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 537
    .line 538
    .line 539
    move-result-object v2

    .line 540
    check-cast v2, Landroid/widget/TextView;

    .line 541
    .line 542
    new-instance v3, Ljava/lang/StringBuilder;

    .line 543
    .line 544
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 545
    .line 546
    .line 547
    const v5, 0x7f130015

    .line 548
    .line 549
    .line 550
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v5

    .line 554
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 555
    .line 556
    .line 557
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 565
    .line 566
    .line 567
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 568
    .line 569
    .line 570
    const v2, 0x7f0a015e

    .line 571
    .line 572
    .line 573
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 574
    .line 575
    .line 576
    move-result-object v2

    .line 577
    check-cast v2, Landroid/widget/TextView;

    .line 578
    .line 579
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 580
    .line 581
    .line 582
    const v2, 0x7f0a0376

    .line 583
    .line 584
    .line 585
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 586
    .line 587
    .line 588
    move-result-object v2

    .line 589
    check-cast v2, Landroid/widget/TextView;

    .line 590
    .line 591
    new-instance v3, Ljava/lang/StringBuilder;

    .line 592
    .line 593
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 594
    .line 595
    .line 596
    const v5, 0x7f1302da

    .line 597
    .line 598
    .line 599
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v5

    .line 603
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 604
    .line 605
    .line 606
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v3

    .line 613
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 614
    .line 615
    .line 616
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 617
    .line 618
    .line 619
    const v2, 0x7f0a0374

    .line 620
    .line 621
    .line 622
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 623
    .line 624
    .line 625
    move-result-object v2

    .line 626
    check-cast v2, Landroid/widget/TextView;

    .line 627
    .line 628
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 629
    .line 630
    .line 631
    const v2, 0x7f0a0659

    .line 632
    .line 633
    .line 634
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 635
    .line 636
    .line 637
    move-result-object v2

    .line 638
    check-cast v2, Landroid/widget/TextView;

    .line 639
    .line 640
    new-instance v3, Ljava/lang/StringBuilder;

    .line 641
    .line 642
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 643
    .line 644
    .line 645
    const v5, 0x7f13001a

    .line 646
    .line 647
    .line 648
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v0

    .line 652
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 653
    .line 654
    .line 655
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 656
    .line 657
    .line 658
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v0

    .line 662
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 663
    .line 664
    .line 665
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 666
    .line 667
    .line 668
    const v0, 0x7f0a0657

    .line 669
    .line 670
    .line 671
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 672
    .line 673
    .line 674
    move-result-object p1

    .line 675
    check-cast p1, Landroid/widget/TextView;

    .line 676
    .line 677
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 678
    .line 679
    .line 680
    :cond_1
    return-void
.end method

.method public final w2()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LM6/x;->Z1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const v2, 0x7f130739

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaInfo;->saFormatToString(ILjava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, LM6/x;->i:Ljava/lang/String;

    .line 21
    .line 22
    invoke-direct {p0}, LM6/x;->x2()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final y2(Landroid/view/View;)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iget-object v0, p0, LM6/x;->b:Landroid/content/Context;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, LM6/x;->a:Landroid/view/View;

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    const v1, 0x7f130737

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const v2, 0x7f0a05be

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Landroid/widget/TextView;

    .line 44
    .line 45
    new-instance v3, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const v4, 0x7f130635

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v4, ":"

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    const v2, 0x7f0a05bd

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Landroid/widget/TextView;

    .line 80
    .line 81
    iput-object v2, p0, LM6/x;->n:Landroid/widget/TextView;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 84
    .line 85
    .line 86
    const v2, 0x7f0a0097

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Landroid/widget/TextView;

    .line 94
    .line 95
    new-instance v3, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const v5, 0x7f130012

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 121
    .line 122
    .line 123
    const v2, 0x7f0a007d

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    check-cast v2, Landroid/widget/TextView;

    .line 131
    .line 132
    iput-object v2, p0, LM6/x;->p:Landroid/widget/TextView;

    .line 133
    .line 134
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    const v2, 0x7f0a00ba

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    check-cast v2, Landroid/widget/TextView;

    .line 145
    .line 146
    new-instance v3, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    .line 150
    .line 151
    const v5, 0x7f130013

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 169
    .line 170
    .line 171
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 172
    .line 173
    .line 174
    const v2, 0x7f0a00b9

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Landroid/widget/TextView;

    .line 182
    .line 183
    iput-object v2, p0, LM6/x;->o:Landroid/widget/TextView;

    .line 184
    .line 185
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 186
    .line 187
    .line 188
    const v2, 0x7f0a0493

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    check-cast v2, Landroid/widget/TextView;

    .line 196
    .line 197
    new-instance v3, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 200
    .line 201
    .line 202
    const v5, 0x7f13001d

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v5

    .line 209
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 220
    .line 221
    .line 222
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 223
    .line 224
    .line 225
    const v2, 0x7f0a0492

    .line 226
    .line 227
    .line 228
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    check-cast v2, Landroid/widget/TextView;

    .line 233
    .line 234
    iput-object v2, p0, LM6/x;->r:Landroid/widget/TextView;

    .line 235
    .line 236
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 237
    .line 238
    .line 239
    const v2, 0x7f0a0755

    .line 240
    .line 241
    .line 242
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    check-cast v2, Landroid/widget/TextView;

    .line 247
    .line 248
    new-instance v3, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 251
    .line 252
    .line 253
    const v5, 0x7f130014

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 271
    .line 272
    .line 273
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 274
    .line 275
    .line 276
    const v2, 0x7f0a0754

    .line 277
    .line 278
    .line 279
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    check-cast v2, Landroid/widget/TextView;

    .line 284
    .line 285
    iput-object v2, p0, LM6/x;->q:Landroid/widget/TextView;

    .line 286
    .line 287
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 288
    .line 289
    .line 290
    const v2, 0x7f0a0165

    .line 291
    .line 292
    .line 293
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    check-cast v2, Landroid/widget/TextView;

    .line 298
    .line 299
    new-instance v3, Ljava/lang/StringBuilder;

    .line 300
    .line 301
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 302
    .line 303
    .line 304
    const v5, 0x7f130015

    .line 305
    .line 306
    .line 307
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v3

    .line 321
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 322
    .line 323
    .line 324
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 325
    .line 326
    .line 327
    const v2, 0x7f0a015e

    .line 328
    .line 329
    .line 330
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 331
    .line 332
    .line 333
    move-result-object v2

    .line 334
    check-cast v2, Landroid/widget/TextView;

    .line 335
    .line 336
    iput-object v2, p0, LM6/x;->t:Landroid/widget/TextView;

    .line 337
    .line 338
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 339
    .line 340
    .line 341
    const v2, 0x7f0a0376

    .line 342
    .line 343
    .line 344
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    check-cast v2, Landroid/widget/TextView;

    .line 349
    .line 350
    new-instance v3, Ljava/lang/StringBuilder;

    .line 351
    .line 352
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 353
    .line 354
    .line 355
    const v5, 0x7f1302da

    .line 356
    .line 357
    .line 358
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v3

    .line 372
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 373
    .line 374
    .line 375
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 376
    .line 377
    .line 378
    const v2, 0x7f0a0374

    .line 379
    .line 380
    .line 381
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    check-cast v2, Landroid/widget/TextView;

    .line 386
    .line 387
    iput-object v2, p0, LM6/x;->s:Landroid/widget/TextView;

    .line 388
    .line 389
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 390
    .line 391
    .line 392
    const v2, 0x7f0a0753

    .line 393
    .line 394
    .line 395
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    check-cast v2, Landroid/widget/TextView;

    .line 400
    .line 401
    new-instance v3, Ljava/lang/StringBuilder;

    .line 402
    .line 403
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 404
    .line 405
    .line 406
    const v5, 0x7f1305b3

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 414
    .line 415
    .line 416
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 424
    .line 425
    .line 426
    invoke-static {v2}, LM6/x;->k2(Landroid/widget/TextView;)V

    .line 427
    .line 428
    .line 429
    const v0, 0x7f0a0752

    .line 430
    .line 431
    .line 432
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    check-cast v0, Landroid/widget/TextView;

    .line 437
    .line 438
    iput-object v0, p0, LM6/x;->u:Landroid/widget/TextView;

    .line 439
    .line 440
    iput-object v1, p0, LM6/x;->k:Ljava/lang/String;

    .line 441
    .line 442
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 443
    .line 444
    .line 445
    const v0, 0x7f0a0659

    .line 446
    .line 447
    .line 448
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 449
    .line 450
    .line 451
    move-result-object p1

    .line 452
    const/4 v0, 0x4

    .line 453
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 454
    .line 455
    .line 456
    :cond_2
    return-void
.end method

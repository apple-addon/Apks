.class public LG5/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG5/a$i;,
        LG5/a$j;
    }
.end annotation


# static fields
.field public static final h:Ljava/lang/String; = "HibyLinkCoverAndLrcAuto"

.field public static i:Landroid/content/Context; = null

.field public static final j:[Ljava/lang/String;

.field public static k:LG5/a; = null

.field public static final l:I = 0x1

.field public static final m:I = 0x2

.field public static final n:I = 0x3

.field public static final o:I = 0x5


# instance fields
.field public a:LG5/a$j;

.field public b:Lcom/auraudio/music/smartplayer/player/PlayerManager$PlayerManagerEventListener;

.field public c:LG5/a$i;

.field public d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const-string v5, "<url>"

    .line 2
    .line 3
    const-string v6, "</>"

    .line 4
    .line 5
    const-string v0, "<protocol>"

    .line 6
    .line 7
    const-string v1, "<type>"

    .line 8
    .line 9
    const-string v2, "<index>"

    .line 10
    .line 11
    const-string v3, "<auto>"

    .line 12
    .line 13
    const-string v4, "<name>"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, LG5/a;->j:[Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    new-instance v1, LG5/a$c;

    .line 7
    .line 8
    invoke-direct {v1, p0}, LG5/a$c;-><init>(LG5/a;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LG5/a;->g:Landroid/os/Handler;

    .line 15
    .line 16
    sget-object v0, LG5/a;->i:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, LG5/a;->f:Ljava/lang/String;

    .line 29
    .line 30
    return-void
.end method

.method public static synthetic a(LG5/a;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LG5/a;->y()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(LG5/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LG5/a;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Z)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LG5/a;->u(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Z)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(LG5/a;Ljava/lang/String;[B)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LG5/a;->D(Ljava/lang/String;[B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LG5/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG5/a;->A(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LG5/a;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, LG5/a;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic g(LG5/a;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, LG5/a;->g:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(LG5/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LG5/a;->q()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(LG5/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LG5/a;->z()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(LG5/a;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 0

    .line 1
    iget-object p0, p0, LG5/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 0

    .line 1
    iput-object p1, p0, LG5/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic l(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG5/a;->C(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG5/a;->r(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG5/a;->s(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(LG5/a;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG5/a;->x(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic p(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LG5/a;->E(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static t(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x2e

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, -0x1

    .line 16
    if-le v0, v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ge v0, v1, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    :cond_0
    return-object p0
.end method

.method public static w(Landroid/content/Context;)LG5/a;
    .locals 0

    .line 1
    sput-object p0, LG5/a;->i:Landroid/content/Context;

    .line 2
    .line 3
    sget-object p0, LG5/a;->k:LG5/a;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    new-instance p0, LG5/a;

    .line 8
    .line 9
    invoke-direct {p0}, LG5/a;-><init>()V

    .line 10
    .line 11
    .line 12
    sput-object p0, LG5/a;->k:LG5/a;

    .line 13
    .line 14
    :cond_0
    sget-object p0, LG5/a;->k:LG5/a;

    .line 15
    .line 16
    return-object p0
.end method


# virtual methods
.method public final A(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "hl_lrc_path"

    .line 6
    .line 7
    sget-object v2, LG5/a;->i:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final B()V
    .locals 3

    .line 1
    iget-object v0, p0, LG5/a;->d:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "\u672a\u77e5"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "\\htp"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance v1, LG5/a$e;

    .line 37
    .line 38
    invoke-direct {v1, p0, v0}, LG5/a$e;-><init>(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v1}, Lja/B;->create(Lja/E;)Lja/B;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, LG5/a$d;

    .line 62
    .line 63
    invoke-direct {v1, p0}, LG5/a$d;-><init>(LG5/a;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lja/B;->subscribe()Loa/c;

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_0
    return-void
.end method

.method public final C(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 3

    .line 1
    iget-object v0, p0, LG5/a;->e:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LG5/a;->v(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "\u672a\u77e5"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, "\\htp"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, LF5/e;->f()LF5/e;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1, p1}, LF5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/e;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, LF5/e;->e()Lja/B;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {}, LF5/e;->f()LF5/e;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2, p1}, LF5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/e;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v2}, LF5/e;->b()Lja/B;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v1, v2}, Lja/B;->concat(Lja/G;Lja/G;)Lja/B;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    new-instance v2, LG5/a$g;

    .line 69
    .line 70
    invoke-direct {v2, p0}, LG5/a$g;-><init>(LG5/a;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v2}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v1, v2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v1, v2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    new-instance v2, LG5/a$f;

    .line 94
    .line 95
    invoke-direct {v2, p0, p1, v0}, LG5/a$f;-><init>(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v2}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1}, Lja/B;->subscribe()Loa/c;

    .line 103
    .line 104
    .line 105
    :cond_1
    :goto_0
    return-void
.end method

.method public final D(Ljava/lang/String;[B)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p1, "[transferFilePath=]"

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
    move-result-object p1

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 40
    .line 41
    new-instance v1, LG5/a$a;

    .line 42
    .line 43
    invoke-direct {v1, p0}, LG5/a$a;-><init>(LG5/a;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->sendFileInit(Ljava/lang/String;[BLcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final E(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrc()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p2, p1}, LG5/a;->F(Ljava/lang/String;[B)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final F(Ljava/lang/String;[B)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string p1, "[transferFilePath=]"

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
    move-result-object p1

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 40
    .line 41
    new-instance v1, LG5/a$b;

    .line 42
    .line 43
    invoke-direct {v1, p0}, LG5/a$b;-><init>(LG5/a;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->sendFileInit(Ljava/lang/String;[BLcom/auraudio/music/smartplayer/utils/HLTransferFileHelper$OnTransferFileListener;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public G()V
    .locals 2

    .line 1
    iget-object v0, p0, LG5/a;->c:LG5/a$i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LG5/a$i;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LG5/a$i;-><init>(LG5/a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LG5/a;->c:LG5/a$i;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LG5/a;->c:LG5/a$i;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->addOnStateEventListener(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkEventListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final q()V
    .locals 2

    .line 1
    iget-object v0, p0, LG5/a;->a:LG5/a$j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LG5/a$j;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LG5/a$j;-><init>(LG5/a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LG5/a;->a:LG5/a$j;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LG5/a;->a:LG5/a$j;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final r(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 3

    .line 1
    sget-object v0, LG5/a;->i:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LI2/c;->N0()LI2/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, LG5/a$h;

    .line 24
    .line 25
    const/16 v2, 0x190

    .line 26
    .line 27
    invoke-direct {v1, p0, v2, v2, p1}, LG5/a$h;-><init>(LG5/a;IILcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final s(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LK5/g;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ")",
            "LK5/g<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, LF5/b;->l()LF5/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicNameSearch()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getSingerNameSearch()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getAlbumNameSearch()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v6, 0x1

    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    iget-object v4, p0, LG5/a;->f:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v1, 0x0

    .line 36
    :goto_0
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_1

    .line 41
    .line 42
    iget-object v4, p0, LG5/a;->f:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_1

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const/4 v2, 0x0

    .line 53
    :goto_1
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_2

    .line 58
    .line 59
    iget-object v4, p0, LG5/a;->f:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_2

    .line 66
    .line 67
    const/4 v5, 0x1

    .line 68
    :cond_2
    new-instance v3, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v4, 0x4

    .line 74
    const/4 v7, 0x3

    .line 75
    if-eqz v5, :cond_3

    .line 76
    .line 77
    if-eqz v2, :cond_3

    .line 78
    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    new-instance v1, LK5/f;

    .line 82
    .line 83
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-direct {v1, p1, v2, v4}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    new-instance v1, LK5/f;

    .line 94
    .line 95
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const/4 v5, 0x5

    .line 100
    invoke-direct {v1, p1, v2, v5}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    new-instance v1, LK5/l;

    .line 107
    .line 108
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-direct {v1, p1, v2, v4}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    new-instance v1, LK5/l;

    .line 119
    .line 120
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-direct {v1, p1, v2, v5}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    new-instance v1, LK5/p;

    .line 131
    .line 132
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-direct {v1, p1, v2, v4}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    new-instance v1, LK5/p;

    .line 143
    .line 144
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-direct {v1, p1, v2, v5}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    new-instance v1, LK5/j;

    .line 155
    .line 156
    invoke-virtual {v0}, LF5/c;->d()Ljava/util/HashMap;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-direct {v1, p1, v2}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    new-instance v1, LK5/f;

    .line 167
    .line 168
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-direct {v1, p1, v2, v7}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    new-instance v1, LK5/l;

    .line 179
    .line 180
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-direct {v1, p1, v2, v7}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    new-instance v1, LK5/p;

    .line 191
    .line 192
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-direct {v1, p1, v0, v7}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 197
    .line 198
    .line 199
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    goto/16 :goto_2

    .line 203
    .line 204
    :cond_3
    if-eqz v5, :cond_4

    .line 205
    .line 206
    if-eqz v2, :cond_4

    .line 207
    .line 208
    new-instance v1, LK5/f;

    .line 209
    .line 210
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-direct {v1, p1, v2, v4}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 215
    .line 216
    .line 217
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    new-instance v1, LK5/l;

    .line 221
    .line 222
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-direct {v1, p1, v2, v4}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 227
    .line 228
    .line 229
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    new-instance v1, LK5/p;

    .line 233
    .line 234
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-direct {v1, p1, v2, v4}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 239
    .line 240
    .line 241
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    new-instance v1, LK5/f;

    .line 245
    .line 246
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-direct {v1, p1, v2, v7}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 251
    .line 252
    .line 253
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    new-instance v1, LK5/l;

    .line 257
    .line 258
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-direct {v1, p1, v2, v7}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    new-instance v1, LK5/p;

    .line 269
    .line 270
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-direct {v1, p1, v0, v7}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    goto/16 :goto_2

    .line 281
    .line 282
    :cond_4
    if-eqz v5, :cond_5

    .line 283
    .line 284
    new-instance v1, LK5/l;

    .line 285
    .line 286
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-direct {v1, p1, v2, v7}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 291
    .line 292
    .line 293
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    new-instance v1, LK5/f;

    .line 297
    .line 298
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    invoke-direct {v1, p1, v2, v7}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 303
    .line 304
    .line 305
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    new-instance v1, LK5/p;

    .line 309
    .line 310
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-direct {v1, p1, v0, v7}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 315
    .line 316
    .line 317
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    goto/16 :goto_2

    .line 321
    .line 322
    :cond_5
    if-eqz v2, :cond_6

    .line 323
    .line 324
    if-eqz v1, :cond_6

    .line 325
    .line 326
    new-instance v1, LK5/f;

    .line 327
    .line 328
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    const/4 v4, 0x6

    .line 333
    invoke-direct {v1, p1, v2, v4}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 334
    .line 335
    .line 336
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    new-instance v1, LK5/l;

    .line 340
    .line 341
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    invoke-direct {v1, p1, v2, v4}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 346
    .line 347
    .line 348
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    new-instance v1, LK5/p;

    .line 352
    .line 353
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    invoke-direct {v1, p1, v2, v4}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 358
    .line 359
    .line 360
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    new-instance v1, LK5/j;

    .line 364
    .line 365
    invoke-virtual {v0}, LF5/c;->d()Ljava/util/HashMap;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    invoke-direct {v1, p1, v0}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 370
    .line 371
    .line 372
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    goto :goto_2

    .line 376
    :cond_6
    if-eqz v2, :cond_7

    .line 377
    .line 378
    new-instance v1, LK5/l;

    .line 379
    .line 380
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    const/4 v4, 0x2

    .line 385
    invoke-direct {v1, p1, v2, v4}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 386
    .line 387
    .line 388
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    new-instance v1, LK5/f;

    .line 392
    .line 393
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    invoke-direct {v1, p1, v2, v4}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 398
    .line 399
    .line 400
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    new-instance v1, LK5/p;

    .line 404
    .line 405
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    invoke-direct {v1, p1, v0, v4}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 410
    .line 411
    .line 412
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    goto :goto_2

    .line 416
    :cond_7
    if-eqz v1, :cond_8

    .line 417
    .line 418
    new-instance v1, LK5/l;

    .line 419
    .line 420
    invoke-virtual {v0}, LF5/c;->e()Ljava/util/HashMap;

    .line 421
    .line 422
    .line 423
    move-result-object v2

    .line 424
    invoke-direct {v1, p1, v2, v6}, LK5/l;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 425
    .line 426
    .line 427
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    new-instance v1, LK5/j;

    .line 431
    .line 432
    invoke-virtual {v0}, LF5/c;->d()Ljava/util/HashMap;

    .line 433
    .line 434
    .line 435
    move-result-object v2

    .line 436
    invoke-direct {v1, p1, v2}, LK5/j;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;)V

    .line 437
    .line 438
    .line 439
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    new-instance v1, LK5/f;

    .line 443
    .line 444
    invoke-virtual {v0}, LF5/c;->b()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    invoke-direct {v1, p1, v2, v6}, LK5/f;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;I)V

    .line 449
    .line 450
    .line 451
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    new-instance v1, LK5/p;

    .line 455
    .line 456
    invoke-virtual {v0}, LF5/c;->g()Ljava/util/HashMap;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    invoke-direct {v1, p1, v0, v6}, LK5/p;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/HashMap;I)V

    .line 461
    .line 462
    .line 463
    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    :cond_8
    :goto_2
    new-instance v0, LK5/q;

    .line 467
    .line 468
    invoke-direct {v0, p1, v3}, LK5/q;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/util/List;)V

    .line 469
    .line 470
    .line 471
    return-object v0
.end method

.method public final u(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Z)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, LG5/a;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v0, ".png"

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, LG5/a;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v0, ".lrc"

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    sget-object v2, LG5/a;->j:[Ljava/lang/String;

    .line 56
    .line 57
    const/4 v3, 0x0

    .line 58
    aget-object v3, v2, v3

    .line 59
    .line 60
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    if-eqz p2, :cond_1

    .line 64
    .line 65
    const-string p2, "cover"

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    const-string p2, "lrc"

    .line 69
    .line 70
    :goto_1
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const/4 p2, 0x3

    .line 74
    aget-object p2, v2, p2

    .line 75
    .line 76
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string p2, "1"

    .line 80
    .line 81
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const/4 p2, 0x4

    .line 85
    aget-object p2, v2, p2

    .line 86
    .line 87
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicName()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const/4 p1, 0x5

    .line 98
    aget-object p1, v2, p1

    .line 99
    .line 100
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const/4 p1, 0x6

    .line 107
    aget-object p1, v2, p1

    .line 108
    .line 109
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    return-object p1
.end method

.method public final v(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-virtual {p0, p1, p2}, LG5/a;->u(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Z)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v0, "<name>"

    .line 15
    .line 16
    const-string v1, "<auto>1<name>"

    .line 17
    .line 18
    invoke-virtual {p2, v0, v1}, Ljava/lang/String;->replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const-string v0, "a:"

    .line 23
    .line 24
    const-string v1, "\\\\a"

    .line 25
    .line 26
    invoke-virtual {p2, v0, v1}, Ljava/lang/String;->replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string p2, "</>"

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public final x(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const-string v0, "]"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/16 v1, 0x1e

    .line 12
    .line 13
    if-le p1, v1, :cond_0

    .line 14
    .line 15
    array-length p1, v0

    .line 16
    const/4 v0, 0x3

    .line 17
    if-lt p1, v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    return p1
.end method

.method public final y()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->AUTO_MATCH:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v2, LG5/a;->i:Landroid/content/Context;

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isHasMobileData()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    sget-object v0, LG5/a;->i:Landroid/content/Context;

    .line 25
    .line 26
    invoke-static {v0}, LO5/g;->o(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    :cond_0
    return v2

    .line 34
    :cond_1
    if-nez v0, :cond_2

    .line 35
    .line 36
    sget-object v0, LG5/a;->i:Landroid/content/Context;

    .line 37
    .line 38
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    return v0

    .line 43
    :cond_2
    if-ne v0, v3, :cond_3

    .line 44
    .line 45
    sget-object v0, LG5/a;->i:Landroid/content/Context;

    .line 46
    .line 47
    invoke-static {v0}, LO5/g;->o(Landroid/content/Context;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    return v0

    .line 52
    :cond_3
    return v2
.end method

.method public final z()V
    .locals 2

    .line 1
    iget-object v0, p0, LG5/a;->a:LG5/a$j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LG5/a;->a:LG5/a$j;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, LG5/a;->a:LG5/a$j;

    .line 17
    .line 18
    return-void
.end method

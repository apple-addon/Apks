.class public Lcom/auraudio/music/ui/lyric/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/lyric/b$n;
    }
.end annotation


# static fields
.field public static l:Ljava/util/Map; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final m:Ljava/lang/String; = "lrc_settings"

.field public static final n:Ljava/lang/String; = "lrc_text_color_position"

.field public static final o:Ljava/lang/String; = "lrc_text_color"

.field public static final p:Ljava/lang/String; = "lrc_text_size_position"

.field public static final q:Ljava/lang/String;


# instance fields
.field public a:Lcom/auraudio/music/ui/lyric/a;

.field public b:Landroid/app/Activity;

.field public c:Landroid/view/View;

.field public d:Lcom/auraudio/music/ui/lyric/b$n;

.field public e:I

.field public f:Landroid/view/ViewGroup;

.field public g:Landroid/view/View$OnClickListener;

.field public h:Z

.field public i:Ljava/lang/String;

.field public j:LP6/i;

.field public k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, "HibyMusic"

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, "Lyrics"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/auraudio/music/ui/lyric/b;->q:Ljava/lang/String;

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/lyric/b;->e:I

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/ui/lyric/b;->h:Z

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/auraudio/music/ui/lyric/b;->c:Landroid/view/View;

    .line 12
    .line 13
    return-void
.end method

.method public static B(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    const-string v1, "#"

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    sget-object v1, Lcom/auraudio/music/ui/lyric/b;->q:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static F(Landroid/content/Context;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ShowLyricSetting"

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->h0(Ljava/lang/Boolean;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/lyric/b;LP6/n$d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->d0(LP6/n$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/Object;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->j0(Ljava/lang/Object;)Landroid/util/SparseArray;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/lyric/b;Landroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->m0(Landroid/util/SparseArray;)V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->p0(Ljava/lang/Boolean;)V

    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/Object;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->n0(Ljava/lang/Object;)Landroid/util/SparseArray;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/lyric/b;Landroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->k0(Landroid/util/SparseArray;)V

    return-void
.end method

.method public static synthetic h(Lcom/auraudio/music/ui/lyric/b;Landroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->g0(Landroid/util/SparseArray;)V

    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/ui/lyric/b;Landroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->q0(Landroid/util/SparseArray;)V

    return-void
.end method

.method public static synthetic j(Lcom/auraudio/music/ui/lyric/b;Landroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->i0(Landroid/util/SparseArray;)V

    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/Object;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->f0(Ljava/lang/Object;)Landroid/util/SparseArray;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic l(Lcom/auraudio/music/ui/lyric/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->e0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/ui/lyric/b;Landroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->o0(Landroid/util/SparseArray;)V

    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->l0(Ljava/lang/Boolean;)V

    return-void
.end method

.method public static synthetic o(Lcom/auraudio/music/ui/lyric/b;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/lyric/b;->h:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic p(Lcom/auraudio/music/ui/lyric/b;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic q(Lcom/auraudio/music/ui/lyric/b;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->s0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lcom/auraudio/music/ui/lyric/b;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->u0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(Lcom/auraudio/music/ui/lyric/b;)Lcom/auraudio/music/ui/lyric/b$n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/lyric/b;->d:Lcom/auraudio/music/ui/lyric/b$n;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic t(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/lyric/b;->D0(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(Lcom/auraudio/music/ui/lyric/b;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->G()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic v(Lcom/auraudio/music/ui/lyric/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->r0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Lcom/auraudio/music/ui/lyric/b;I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->A(I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic x(Lcom/auraudio/music/ui/lyric/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->E0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z(Lcom/auraudio/music/ui/lyric/b;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->t0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A(I)Z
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

.method public A0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->n()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->f:Landroid/view/ViewGroup;

    .line 8
    .line 9
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/ui/lyric/b;->H(Landroid/view/ViewGroup;Landroid/view/View;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->f:Landroid/view/ViewGroup;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->g:Landroid/view/View$OnClickListener;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->f:Landroid/view/ViewGroup;

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method public B0()V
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
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/String;

    .line 23
    .line 24
    new-instance v2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 25
    .line 26
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 27
    .line 28
    .line 29
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/lyric/b;->E(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0, v0, v2}, Lcom/auraudio/music/ui/lyric/b;->H0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/lyric/b;->C(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0, v0, v2}, Lcom/auraudio/music/ui/lyric/b;->F0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    invoke-virtual {p0, v1, v2}, Lcom/auraudio/music/ui/lyric/b;->D0(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final C(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    instance-of v1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 14
    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    :cond_1
    const/4 v0, 0x1

    .line 18
    :cond_2
    return v0
.end method

.method public C0(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/lyric/a;->x(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 17
    .line 18
    new-instance v0, Lcom/auraudio/music/ui/lyric/b$i;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/lyric/b$i;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/lyric/b;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public final D0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/ui/lyric/a;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 18
    .line 19
    new-instance p2, Lcom/auraudio/music/ui/lyric/b$g;

    .line 20
    .line 21
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/lyric/b$g;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    return-void
.end method

.method public final E(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v1, "[onedrive]"

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_1
    return v0
.end method

.method public final E0()V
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
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1}, LO5/f;->b(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_2

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/lyric/a;->y(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 51
    .line 52
    new-instance v1, Lcom/auraudio/music/ui/lyric/b$j;

    .line 53
    .line 54
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/lyric/b$j;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    return-void
.end method

.method public final F0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    new-instance p1, Lcom/auraudio/music/ui/lyric/b$h;

    .line 14
    .line 15
    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/ui/lyric/b$h;-><init>(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils;->getTrack(JLcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final G()Z
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/ui/lyric/a;->m()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 21
    .line 22
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/a;->m()Ljava/util/ArrayList;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-ge v1, v3, :cond_0

    .line 31
    .line 32
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 33
    .line 34
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/a;->m()Ljava/util/ArrayList;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/auraudio/music/ui/lyric/SongLrc;->a()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    add-int/lit8 v1, v1, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "\u8be5\u6b4c\u8bcd\u4e0d\u652f\u6301\u81ea\u52a8\u6eda\u52a8"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_1

    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    return v0

    .line 68
    :cond_1
    return v2
.end method

.method public final G0(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final H(Landroid/view/ViewGroup;Landroid/view/View;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    return v0
.end method

.method public final H0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/lang/String;)V
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->getLyricPath()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "LyricPath"

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getPropertyInUuid(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v1, "id"

    .line 33
    .line 34
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getPropertyInUuid(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const-string v0, ""

    .line 40
    .line 41
    move-object p1, v0

    .line 42
    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    move-object p1, v0

    .line 50
    :goto_1
    invoke-virtual {p0, p1, p2, v1}, Lcom/auraudio/music/ui/lyric/b;->G0(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public I()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-string v1, "/"

    .line 7
    .line 8
    const-string v2, "null"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/ui/lyric/a;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public J()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->i()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 10
    .line 11
    return-void
.end method

.method public K(Landroid/view/ViewGroup;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->n()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/lyric/b;->H(Landroid/view/ViewGroup;Landroid/view/View;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public final L()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/skinloader/a;->G()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const v0, 0x7f060030

    .line 26
    .line 27
    .line 28
    return v0

    .line 29
    :cond_0
    const v0, 0x7f060414

    .line 30
    .line 31
    .line 32
    return v0

    .line 33
    :cond_1
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_3

    .line 38
    .line 39
    const-string v1, "black"

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const v0, 0x7f0600d4

    .line 49
    .line 50
    .line 51
    return v0

    .line 52
    :cond_3
    :goto_0
    const v0, 0x7f060393

    .line 53
    .line 54
    .line 55
    return v0
.end method

.method public final M(I)Landroid/util/SparseArray;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            ">;"
        }
    .end annotation

    .annotation build Lf/Q;
    .end annotation

    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    new-instance v2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-direct {v2, v1, v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 25
    .line 26
    .line 27
    invoke-static {v2}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->getmLyricTimeSpeed()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez p1, :cond_1

    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    add-int/2addr p1, v2

    .line 46
    :goto_0
    invoke-virtual {v0, p1, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public N()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->n()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final O()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->L()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const-string v1, "lrc_settings"

    .line 16
    .line 17
    const-string v2, "lrc_text_color"

    .line 18
    .line 19
    invoke-virtual {p0, v1, v2, v0}, Lcom/auraudio/music/ui/lyric/b;->S(Ljava/lang/String;Ljava/lang/String;I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0
.end method

.method public final P(Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->Q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->d(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final Q()I
    .locals 3

    .line 1
    const-string v0, "lrc_text_color_position"

    .line 2
    .line 3
    const/16 v1, 0x276

    .line 4
    .line 5
    const-string v2, "lrc_settings"

    .line 6
    .line 7
    invoke-virtual {p0, v2, v0, v1}, Lcom/auraudio/music/ui/lyric/b;->S(Ljava/lang/String;Ljava/lang/String;I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final R()I
    .locals 3

    .line 1
    const-string v0, "lrc_text_size_position"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "lrc_settings"

    .line 5
    .line 6
    invoke-virtual {p0, v2, v0, v1}, Lcom/auraudio/music/ui/lyric/b;->S(Ljava/lang/String;Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public final S(Ljava/lang/String;Ljava/lang/String;I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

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
    :cond_0
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, p1, v1}, Landroid/content/ContextWrapper;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1, p2, p3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public T()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/ui/lyric/SongLrc;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/ui/lyric/a;->h:Ljava/util/ArrayList;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public U()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->j:LP6/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->j:LP6/i;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final V(Landroid/view/View;)Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;
    .locals 1

    .line 1
    const v0, 0x7f0a067e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;

    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/ui/lyric/b$c;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/lyric/b$c;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->setOnColorPickSeekBarListener(Lcom/auraudio/music/ui/widgets/ColorPickSeekbar$a;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->W(Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;)V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public final W(Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->Q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;->setPosition(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final X(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a04e8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->isCloudAudio()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v1, 0x0

    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    const v0, 0x7f0a011c

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v0, LN6/j;

    .line 47
    .line 48
    invoke-direct {v0, p0}, LN6/j;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    :goto_0
    const/16 p1, 0x8

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final Y(Landroid/view/View;)V
    .locals 8

    .line 1
    const v0, 0x7f0a0681

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageButton;

    .line 9
    .line 10
    const v1, 0x7f0a0685

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/ImageButton;

    .line 18
    .line 19
    const v2, 0x7f0a0683

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroid/widget/ImageButton;

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-nez v2, :cond_0

    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    new-instance v3, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 44
    .line 45
    const/4 v4, 0x1

    .line 46
    invoke-direct {v3, v2, v4}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 47
    .line 48
    .line 49
    invoke-static {v3}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    iput-object v2, p0, Lcom/auraudio/music/ui/lyric/b;->k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 54
    .line 55
    invoke-static {v0}, LN5/c;->a(Landroid/view/View;)Lja/B;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 60
    .line 61
    const-wide/16 v3, 0x1f4

    .line 62
    .line 63
    invoke-virtual {v0, v3, v4, v2}, Lja/B;->throttleFirst(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    new-instance v5, LN6/l;

    .line 68
    .line 69
    invoke-direct {v5, p0}, LN6/l;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v5}, Lja/B;->map(Lra/o;)Lja/B;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Lja/B;->share()Lja/B;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    new-instance v5, LN6/m;

    .line 81
    .line 82
    invoke-direct {v5, p0}, LN6/m;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v5}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 86
    .line 87
    .line 88
    const-wide/16 v5, 0xbb8

    .line 89
    .line 90
    invoke-virtual {v0, v5, v6, v2}, Lja/B;->debounce(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    invoke-virtual {v0, v7}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    new-instance v7, LN6/n;

    .line 103
    .line 104
    invoke-direct {v7, p0}, LN6/n;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v7}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 108
    .line 109
    .line 110
    invoke-static {p1}, LN5/c;->a(Landroid/view/View;)Lja/B;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-virtual {p1, v3, v4, v2}, Lja/B;->throttleFirst(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    new-instance v0, LN6/o;

    .line 119
    .line 120
    invoke-direct {v0, p0}, LN6/o;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, Lja/B;->share()Lja/B;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    new-instance v0, LN6/p;

    .line 132
    .line 133
    invoke-direct {v0, p0}, LN6/p;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v5, v6, v2}, Lja/B;->debounce(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    new-instance v0, LN6/q;

    .line 152
    .line 153
    invoke-direct {v0, p0}, LN6/q;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 157
    .line 158
    .line 159
    invoke-static {v1}, LN5/c;->a(Landroid/view/View;)Lja/B;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-virtual {p1, v3, v4, v2}, Lja/B;->throttleFirst(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    new-instance v0, LN6/r;

    .line 168
    .line 169
    invoke-direct {v0, p0}, LN6/r;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {p1}, Lja/B;->share()Lja/B;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    new-instance v0, LN6/s;

    .line 181
    .line 182
    invoke-direct {v0, p0}, LN6/s;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, v5, v6, v2}, Lja/B;->debounce(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    new-instance v0, LN6/t;

    .line 201
    .line 202
    invoke-direct {v0, p0}, LN6/t;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 206
    .line 207
    .line 208
    return-void
.end method

.method public final Z(Landroid/view/View;)Landroid/widget/SeekBar;
    .locals 2

    .line 1
    const v0, 0x7f0a0680

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/widget/SeekBar;

    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/ui/lyric/b$d;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/lyric/b$d;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->R()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setTextSize_Sincrease(I)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public final a0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/lyric/a;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/lyric/a;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 13
    .line 14
    new-instance v1, Lcom/auraudio/music/ui/lyric/b$k;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/lyric/b$k;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/a;->u(Lcom/auraudio/music/ui/lyric/PlayLyricView$c;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/auraudio/music/ui/lyric/b$l;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/lyric/b$l;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setOnTouchUpListener(Lcom/auraudio/music/ui/lyric/PlayLyricView$d;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Lcom/auraudio/music/ui/lyric/b$m;

    .line 43
    .line 44
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/lyric/b$m;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, Lcom/auraudio/music/ui/lyric/b$a;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/lyric/b$a;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setOnPlayButtonClickListener(Landroid/view/View$OnClickListener;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->R()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setTextSize_Sincrease(I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->O()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setTextColor(I)V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 91
    .line 92
    new-instance v1, Lcom/auraudio/music/ui/lyric/b$b;

    .line 93
    .line 94
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/lyric/b$b;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/a;->t(Lcom/auraudio/music/ui/lyric/a$b;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public b0(Landroid/view/ViewGroup;Landroid/view/View$OnClickListener;Lcom/auraudio/music/ui/lyric/b$n;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/auraudio/music/ui/lyric/b;->d:Lcom/auraudio/music/ui/lyric/b$n;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->f:Landroid/view/ViewGroup;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/ui/lyric/b;->g:Landroid/view/View$OnClickListener;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->a0()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c0(Landroid/view/ViewGroup;Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 1

    .line 1
    iput-object p3, p0, Lcom/auraudio/music/ui/lyric/b;->k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->f:Landroid/view/ViewGroup;

    .line 4
    .line 5
    new-instance p1, Lcom/auraudio/music/ui/lyric/a;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {p1, v0}, Lcom/auraudio/music/ui/lyric/a;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/ui/lyric/b$e;

    .line 15
    .line 16
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/ui/lyric/b$e;-><init>(Lcom/auraudio/music/ui/lyric/b;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/lyric/a;->u(Lcom/auraudio/music/ui/lyric/PlayLyricView$c;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance p3, Lcom/auraudio/music/ui/lyric/b$f;

    .line 29
    .line 30
    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/lyric/b$f;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p3}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setOnTouchUpListener(Lcom/auraudio/music/ui/lyric/PlayLyricView$d;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/lyric/b;->C0(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->R()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-object p2, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 44
    .line 45
    invoke-virtual {p2}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setTextSize_Sincrease(I)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->O()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setTextColor(I)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/4 p2, 0x0

    .line 72
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->M(Z)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final synthetic d0(LP6/n$d;)V
    .locals 3

    .line 1
    iget-object v0, p1, LP6/n$d;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 11
    .line 12
    iget-object v1, p1, LP6/n$d;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 18
    .line 19
    new-instance v1, Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 20
    .line 21
    invoke-direct {v1}, Lcom/auraudio/music/database/entity/local/AudioModel;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iput-object v2, v1, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 29
    .line 30
    iget-object p1, p1, LP6/n$d;->b:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p1, v1, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcEncoding:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrcPath()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, v1, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcUri:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {}, La5/d;->c()La5/d;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1, v1}, La5/d;->e(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/b;->B0()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final synthetic e0(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/a;->k()LN6/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LN6/a;->d()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v0, LP6/n;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-direct {v0, v1}, LP6/n;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, LN6/k;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LN6/k;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, LP6/n;->setOnSelectedListener(LP6/n$e;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 27
    .line 28
    const v2, 0x7f13015c

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1, p1}, LP6/n;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final synthetic f0(Ljava/lang/Object;)Landroid/util/SparseArray;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/16 p1, 0x1f4

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->M(I)Landroid/util/SparseArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final synthetic g0(Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->x()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic h0(Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LN6/S;->y(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic i0(Landroid/util/SparseArray;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    int-to-long v1, v1

    .line 14
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrc()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 35
    .line 36
    invoke-static {v1, v2, v3, p1, v0}, LO5/f;->n(JLjava/lang/String;Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, LN6/g;

    .line 41
    .line 42
    invoke-direct {v0, p0}, LN6/g;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 43
    .line 44
    .line 45
    new-instance v1, LB4/Q;

    .line 46
    .line 47
    invoke-direct {v1}, LB4/Q;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method

.method public final synthetic j0(Ljava/lang/Object;)Landroid/util/SparseArray;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/16 p1, -0x1f4

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->M(I)Landroid/util/SparseArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final synthetic k0(Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->v()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic l0(Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LN6/S;->y(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic m0(Landroid/util/SparseArray;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    int-to-long v1, v1

    .line 14
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrc()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 35
    .line 36
    invoke-static {v1, v2, v3, p1, v0}, LO5/f;->n(JLjava/lang/String;Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, LN6/h;

    .line 41
    .line 42
    invoke-direct {v0, p0}, LN6/h;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 43
    .line 44
    .line 45
    new-instance v1, LB4/Q;

    .line 46
    .line 47
    invoke-direct {v1}, LB4/Q;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method

.method public final synthetic n0(Ljava/lang/Object;)Landroid/util/SparseArray;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/b;->M(I)Landroid/util/SparseArray;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final synthetic o0(Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->w()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic p0(Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LN6/S;->y(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final synthetic q0(Landroid/util/SparseArray;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    int-to-long v1, v1

    .line 14
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLrc()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->k:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 35
    .line 36
    invoke-static {v1, v2, v3, p1, v0}, LO5/f;->n(JLjava/lang/String;Ljava/lang/String;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Lja/B;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance v0, LN6/i;

    .line 41
    .line 42
    invoke-direct {v0, p0}, LN6/i;-><init>(Lcom/auraudio/music/ui/lyric/b;)V

    .line 43
    .line 44
    .line 45
    new-instance v1, LB4/Q;

    .line 46
    .line 47
    invoke-direct {v1}, LB4/Q;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method

.method public final r0()V
    .locals 2

    .line 1
    new-instance v0, LP6/i;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LP6/i;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->j:LP6/i;

    .line 9
    .line 10
    const v1, 0x7f0d00e7

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LP6/i;->a(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/lyric/b;->V(Landroid/view/View;)Lcom/auraudio/music/ui/widgets/ColorPickSeekbar;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/lyric/b;->Z(Landroid/view/View;)Landroid/widget/SeekBar;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/lyric/b;->Y(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/lyric/b;->X(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->c:Landroid/view/View;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->j:LP6/i;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, LP6/i;->d(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final s0(I)V
    .locals 2

    .line 1
    const-string v0, "lrc_settings"

    .line 2
    .line 3
    const-string v1, "lrc_text_color"

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1, p1}, Lcom/auraudio/music/ui/lyric/b;->v0(Ljava/lang/String;Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final t0(I)V
    .locals 2

    .line 1
    const-string v0, "lrc_settings"

    .line 2
    .line 3
    const-string v1, "lrc_text_color_position"

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1, p1}, Lcom/auraudio/music/ui/lyric/b;->v0(Ljava/lang/String;Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final u0(I)V
    .locals 2

    .line 1
    const-string v0, "lrc_settings"

    .line 2
    .line 3
    const-string v1, "lrc_text_size_position"

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1, p1}, Lcom/auraudio/music/ui/lyric/b;->v0(Ljava/lang/String;Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final v0(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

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
    :cond_0
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, p1, v1}, Landroid/content/ContextWrapper;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1, p2, p3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 19
    .line 20
    .line 21
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public w0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setPosition(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public x0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setPositionRefreshNow(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public y0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/lyric/b;->e:I

    .line 2
    .line 3
    return-void
.end method

.method public z0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->n()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->f:Landroid/view/ViewGroup;

    .line 8
    .line 9
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/ui/lyric/b;->H(Landroid/view/ViewGroup;Landroid/view/View;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->f:Landroid/view/ViewGroup;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget v2, p0, Lcom/auraudio/music/ui/lyric/b;->e:I

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    new-instance v2, Landroid/widget/RelativeLayout$LayoutParams;

    .line 26
    .line 27
    iget v3, p0, Lcom/auraudio/music/ui/lyric/b;->e:I

    .line 28
    .line 29
    sub-int/2addr v1, v3

    .line 30
    const/4 v3, -0x1

    .line 31
    invoke-direct {v2, v3, v1}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 38
    .line 39
    const/high16 v2, 0x41a00000    # 20.0f

    .line 40
    .line 41
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    iget-object v3, p0, Lcom/auraudio/music/ui/lyric/b;->b:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-static {v3, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-virtual {v0, v3, v1, v3, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->f:Landroid/view/ViewGroup;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b;->a:Lcom/auraudio/music/ui/lyric/a;

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/a;->l()Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->g:Landroid/view/View$OnClickListener;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/lyric/b;->f:Landroid/view/ViewGroup;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.class public Lcom/auraudio/music/service/HiByMusicService;
.super Landroid/service/media/MediaBrowserService;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/service/HiByMusicService$l;,
        Lcom/auraudio/music/service/HiByMusicService$h;,
        Lcom/auraudio/music/service/HiByMusicService$n;,
        Lcom/auraudio/music/service/HiByMusicService$p;,
        Lcom/auraudio/music/service/HiByMusicService$o;,
        Lcom/auraudio/music/service/HiByMusicService$j;,
        Lcom/auraudio/music/service/HiByMusicService$k;,
        Lcom/auraudio/music/service/HiByMusicService$m;,
        Lcom/auraudio/music/service/HiByMusicService$i;
    }
.end annotation


# static fields
.field public static final E:Lorg/apache/log4j/Logger;

.field public static final H:I = 0x1

.field public static final I:I = 0x2

.field public static final K:I = 0x3

.field public static final L:I = 0x4

.field public static final M:I = 0x5

.field public static final O:I = 0x6

.field public static final Q:I = 0x7

.field public static final T:Ljava/lang/String; = "android.media.browse.SEARCH_SUPPORTED"

.field public static final X:Ljava/lang/String; = "HiByMusicService"

.field public static final Y:Ljava/lang/String; = "com.auraudio.music.serviceinit"


# instance fields
.field public C:Z

.field public D:Loa/c;

.field public a:Landroid/content/Context;

.field public b:Lcom/auraudio/music/service/HiByMusicService$i;

.field public c:Lcom/auraudio/music/service/HiByMusicService$n;

.field public d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public e:Landroid/media/MediaMetadata$Builder;

.field public final f:LR4/g;

.field public g:Lcom/auraudio/music/service/HiByMusicService$p;

.field public h:Lcom/auraudio/music/service/HiByMusicService$m;

.field public i:Lcom/auraudio/music/service/HiByMusicService$o;

.field public j:LR4/e;

.field public k:Z

.field public l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/media/MediaMetadata;",
            ">;"
        }
    .end annotation
.end field

.field public m:Lcom/auraudio/music/service/HiByMusicService$h;

.field public n:Z

.field public o:Z

.field public p:Landroid/media/AudioFocusRequest;

.field public q:Z

.field public r:Lcom/auraudio/music/service/HiByMusicService$k;

.field public s:Lcom/auraudio/music/service/HiByMusicService$l;

.field public t:Lcom/auraudio/music/service/HiByMusicService$j;

.field public u:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation
.end field

.field public v:Z

.field public w:Z

.field public x:Landroid/media/AudioTrack;

.field public y:I

.field public z:Landroid/os/Handler;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/service/HiByMusicService;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/service/HiByMusicService;->E:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/service/media/MediaBrowserService;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LR4/g;

    .line 5
    .line 6
    invoke-direct {v0}, LR4/g;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->f:LR4/g;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/service/HiByMusicService;->k:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/service/HiByMusicService;->n:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/service/HiByMusicService;->o:Z

    .line 17
    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/service/HiByMusicService;->q:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/service/HiByMusicService;->w:Z

    .line 21
    .line 22
    iput v0, p0, Lcom/auraudio/music/service/HiByMusicService;->y:I

    .line 23
    .line 24
    new-instance v1, Landroid/os/Handler;

    .line 25
    .line 26
    new-instance v2, Lcom/auraudio/music/service/HiByMusicService$a;

    .line 27
    .line 28
    invoke-direct {v2, p0}, Lcom/auraudio/music/service/HiByMusicService$a;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->z:Landroid/os/Handler;

    .line 35
    .line 36
    iput-boolean v0, p0, Lcom/auraudio/music/service/HiByMusicService;->C:Z

    .line 37
    .line 38
    return-void
.end method

.method public static synthetic A(Lcom/auraudio/music/service/HiByMusicService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/service/HiByMusicService;->o:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic B(Lcom/auraudio/music/service/HiByMusicService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/service/HiByMusicService;->q:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic C(Lcom/auraudio/music/service/HiByMusicService;)Landroid/media/AudioTrack;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/service/HiByMusicService;->x:Landroid/media/AudioTrack;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/service/HiByMusicService;->E:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic E(Lcom/auraudio/music/service/HiByMusicService;)LR4/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/service/HiByMusicService;->f:LR4/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->g0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G(Lcom/auraudio/music/service/HiByMusicService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/service/HiByMusicService;->w:Z

    .line 2
    .line 3
    return p0
.end method

.method public static varargs I(Ljava/lang/Iterable;[Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Landroid/media/MediaMetadata;",
            ">;[",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Landroid/media/session/MediaSession$QueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroid/media/MediaMetadata;

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/media/MediaMetadata;->getDescription()Landroid/media/MediaDescription;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Landroid/media/MediaDescription;->getMediaId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-static {v3, p1}, LR4/h;->a(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    new-instance v4, Landroid/media/MediaMetadata$Builder;

    .line 36
    .line 37
    invoke-direct {v4, v2}, Landroid/media/MediaMetadata$Builder;-><init>(Landroid/media/MediaMetadata;)V

    .line 38
    .line 39
    .line 40
    const-string v2, "android.media.metadata.MEDIA_ID"

    .line 41
    .line 42
    invoke-virtual {v4, v2, v3}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2}, Landroid/media/MediaMetadata$Builder;->build()Landroid/media/MediaMetadata;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    new-instance v3, Landroid/media/session/MediaSession$QueueItem;

    .line 51
    .line 52
    invoke-virtual {v2}, Landroid/media/MediaMetadata;->getDescription()Landroid/media/MediaDescription;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    add-int/lit8 v4, v1, 0x1

    .line 57
    .line 58
    int-to-long v5, v1

    .line 59
    invoke-direct {v3, v2, v5, v6}, Landroid/media/session/MediaSession$QueueItem;-><init>(Landroid/media/MediaDescription;J)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move v1, v4

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    return-object v0
.end method

.method public static P(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "device_theme"

    .line 6
    .line 7
    invoke-static {p0, v0}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "eva"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static Q(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "device_theme"

    .line 6
    .line 7
    invoke-static {p0, v0}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "new"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static synthetic a(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->M()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/service/HiByMusicService;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/service/HiByMusicService;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/service/HiByMusicService;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/service/HiByMusicService;->z:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/service/HiByMusicService;->X(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/service/HiByMusicService;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/service/HiByMusicService;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic g(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Landroid/media/MediaMetadata;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/service/HiByMusicService;->O(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Landroid/media/MediaMetadata;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/service/HiByMusicService;->d0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->h0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->f0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/service/HiByMusicService;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->J()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/auraudio/music/service/HiByMusicService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/service/HiByMusicService;->C:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic m(Lcom/auraudio/music/service/HiByMusicService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/service/HiByMusicService;->C:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic n(Lcom/auraudio/music/service/HiByMusicService;Z)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/service/HiByMusicService;->V(Z)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic o(Lcom/auraudio/music/service/HiByMusicService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/service/HiByMusicService;->n:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic p(Lcom/auraudio/music/service/HiByMusicService;)Loa/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/service/HiByMusicService;->D:Loa/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic q(Lcom/auraudio/music/service/HiByMusicService;Loa/c;)Loa/c;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService;->D:Loa/c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic r(Lcom/auraudio/music/service/HiByMusicService;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/service/HiByMusicService;->n:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic s(Lcom/auraudio/music/service/HiByMusicService;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LR4/g$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/service/HiByMusicService;->e0(Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LR4/g$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t(Lcom/auraudio/music/service/HiByMusicService;)LR4/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u(Lcom/auraudio/music/service/HiByMusicService;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/service/HiByMusicService;->Y(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Lcom/auraudio/music/service/HiByMusicService;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/service/HiByMusicService;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w(Lcom/auraudio/music/service/HiByMusicService;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/service/HiByMusicService;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x(Lcom/auraudio/music/service/HiByMusicService;Ljava/lang/String;Landroid/os/Bundle;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/service/HiByMusicService;->L(Ljava/lang/String;Landroid/os/Bundle;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic y(Lcom/auraudio/music/service/HiByMusicService;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/service/HiByMusicService;->R(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Lcom/auraudio/music/service/HiByMusicService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/service/HiByMusicService;->o:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final H(Landroid/content/Context;)Z
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->getSystemLockScreen(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    :cond_1
    if-eqz p1, :cond_3

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    :cond_2
    const/4 v0, 0x1

    .line 47
    :cond_3
    return v0
.end method

.method public final J()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/service/HiByMusicService;->H(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v1, 0x1a

    .line 12
    .line 13
    if-ge v0, v1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/SystemScreenTool;->getInstance()Lcom/auraudio/music/tools/SystemScreenTool;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemScreenTool;->disableKeyGuard()V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->Z()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-static {}, Lcom/auraudio/music/tools/SystemScreenTool;->getInstance()Lcom/auraudio/music/tools/SystemScreenTool;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemScreenTool;->reenableKeyguard()V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public final K()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->I()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const v0, 0x7f080348

    .line 12
    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    invoke-static {p0}, Lcom/auraudio/music/service/HiByMusicService;->P(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const v0, 0x7f080175

    .line 22
    .line 23
    .line 24
    return v0

    .line 25
    :cond_1
    invoke-static {p0}, Lcom/auraudio/music/service/HiByMusicService;->Q(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const v0, 0x7f080176

    .line 32
    .line 33
    .line 34
    return v0

    .line 35
    :cond_2
    const v0, 0x7f08007a

    .line 36
    .line 37
    .line 38
    return v0
.end method

.method public final L(Ljava/lang/String;Landroid/os/Bundle;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            ")",
            "Ljava/util/List<",
            "Landroid/media/session/MediaSession$QueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LR4/j;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LR4/j;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p2, v0, LR4/j;->f:Z

    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, LR4/e;->L(Ljava/lang/String;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_8

    .line 23
    .line 24
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 25
    .line 26
    iget-object v1, v0, LR4/j;->j:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p2, v1}, LR4/e;->L(Ljava/lang/String;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-boolean p2, v0, LR4/j;->d:Z

    .line 34
    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 38
    .line 39
    invoke-virtual {p2, p1}, LR4/e;->N(Ljava/lang/String;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_8

    .line 50
    .line 51
    :cond_2
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 52
    .line 53
    iget-object v1, v0, LR4/j;->h:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {p2, v1}, LR4/e;->N(Ljava/lang/String;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    goto :goto_0

    .line 60
    :cond_3
    iget-boolean p2, v0, LR4/j;->e:Z

    .line 61
    .line 62
    if-eqz p2, :cond_5

    .line 63
    .line 64
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 65
    .line 66
    invoke-virtual {p2, p1}, LR4/e;->M(Ljava/lang/String;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    if-eqz p2, :cond_4

    .line 71
    .line 72
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_8

    .line 77
    .line 78
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 79
    .line 80
    iget-object v1, v0, LR4/j;->i:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p2, v1}, LR4/e;->M(Ljava/lang/String;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    goto :goto_0

    .line 87
    :cond_5
    iget-boolean p2, v0, LR4/j;->g:Z

    .line 88
    .line 89
    if-eqz p2, :cond_7

    .line 90
    .line 91
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 92
    .line 93
    invoke-virtual {p2, p1}, LR4/e;->O(Ljava/lang/String;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    if-eqz p2, :cond_6

    .line 98
    .line 99
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_8

    .line 104
    .line 105
    :cond_6
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 106
    .line 107
    iget-object v1, v0, LR4/j;->k:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {p2, v1}, LR4/e;->O(Ljava/lang/String;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    goto :goto_0

    .line 114
    :cond_7
    const/4 p2, 0x0

    .line 115
    :cond_8
    :goto_0
    iget-boolean v0, v0, LR4/j;->c:Z

    .line 116
    .line 117
    if-nez v0, :cond_9

    .line 118
    .line 119
    if-eqz p2, :cond_9

    .line 120
    .line 121
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_a

    .line 126
    .line 127
    :cond_9
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 128
    .line 129
    invoke-virtual {p2, p1}, LR4/e;->O(Ljava/lang/String;)Ljava/util/List;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_a

    .line 138
    .line 139
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 140
    .line 141
    invoke-virtual {p2, p1}, LR4/e;->N(Ljava/lang/String;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    :cond_a
    const-string v0, "_SEARCH_"

    .line 146
    .line 147
    filled-new-array {v0, p1}, [Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-static {p2, p1}, Lcom/auraudio/music/service/HiByMusicService;->I(Ljava/lang/Iterable;[Ljava/lang/String;)Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    return-object p1
.end method

.method public final M()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/service/HiByMusicService;->v:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/service/HiByMusicService;->v:Z

    .line 8
    .line 9
    new-instance v1, LR4/e;

    .line 10
    .line 11
    invoke-direct {v1}, LR4/e;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 29
    .line 30
    invoke-virtual {v1}, LR4/e;->G()V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->N()V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->m:Lcom/auraudio/music/service/HiByMusicService$h;

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$h;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$h;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 43
    .line 44
    .line 45
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->m:Lcom/auraudio/music/service/HiByMusicService$h;

    .line 46
    .line 47
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->m:Lcom/auraudio/music/service/HiByMusicService$h;

    .line 52
    .line 53
    invoke-virtual {v1, v2}, LR4/i;->y(LR4/i$d;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->c:Lcom/auraudio/music/service/HiByMusicService$n;

    .line 57
    .line 58
    if-nez v1, :cond_3

    .line 59
    .line 60
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$n;

    .line 61
    .line 62
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$n;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->c:Lcom/auraudio/music/service/HiByMusicService$n;

    .line 66
    .line 67
    :cond_3
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->c:Lcom/auraudio/music/service/HiByMusicService$n;

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Lcom/hiby/music/sdk/MediaPlayer;->setPlayMusicChangeLisener(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->g:Lcom/auraudio/music/service/HiByMusicService$p;

    .line 77
    .line 78
    if-nez v1, :cond_4

    .line 79
    .line 80
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$p;

    .line 81
    .line 82
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$p;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 83
    .line 84
    .line 85
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->g:Lcom/auraudio/music/service/HiByMusicService$p;

    .line 86
    .line 87
    :cond_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->g:Lcom/auraudio/music/service/HiByMusicService$p;

    .line 92
    .line 93
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 94
    .line 95
    .line 96
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->i:Lcom/auraudio/music/service/HiByMusicService$o;

    .line 97
    .line 98
    if-nez v1, :cond_5

    .line 99
    .line 100
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$o;

    .line 101
    .line 102
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$o;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 103
    .line 104
    .line 105
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->i:Lcom/auraudio/music/service/HiByMusicService$o;

    .line 106
    .line 107
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getFavPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 116
    .line 117
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->t:Lcom/auraudio/music/service/HiByMusicService$j;

    .line 118
    .line 119
    if-nez v1, :cond_6

    .line 120
    .line 121
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$j;

    .line 122
    .line 123
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$j;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 124
    .line 125
    .line 126
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->t:Lcom/auraudio/music/service/HiByMusicService$j;

    .line 127
    .line 128
    :cond_6
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 129
    .line 130
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->t:Lcom/auraudio/music/service/HiByMusicService$j;

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 133
    .line 134
    .line 135
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->i:Lcom/auraudio/music/service/HiByMusicService$o;

    .line 140
    .line 141
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 142
    .line 143
    .line 144
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->z:Landroid/os/Handler;

    .line 145
    .line 146
    const/4 v2, 0x5

    .line 147
    invoke-virtual {v1, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 148
    .line 149
    .line 150
    const-string v1, "audio"

    .line 151
    .line 152
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    check-cast v1, Landroid/media/AudioManager;

    .line 157
    .line 158
    invoke-virtual {v1}, Landroid/media/AudioManager;->isMusicActive()Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    iput-boolean v1, p0, Lcom/auraudio/music/service/HiByMusicService;->k:Z

    .line 163
    .line 164
    if-nez v1, :cond_7

    .line 165
    .line 166
    const/4 v1, 0x0

    .line 167
    invoke-virtual {p0, v1}, Lcom/auraudio/music/service/HiByMusicService;->V(Z)Z

    .line 168
    .line 169
    .line 170
    :cond_7
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->T()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->S()V

    .line 174
    .line 175
    .line 176
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v1}, LR4/i;->r()Landroid/media/session/MediaSession$Token;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {p0, v1}, Landroid/service/media/MediaBrowserService;->setSessionToken(Landroid/media/session/MediaSession$Token;)V

    .line 185
    .line 186
    .line 187
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->z:Landroid/os/Handler;

    .line 188
    .line 189
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 190
    .line 191
    .line 192
    return-void
.end method

.method public final N()V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    const-string v1, "com.google.android.gms.car.media.STATUS"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->b:Lcom/auraudio/music/service/HiByMusicService$i;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$i;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$i;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->b:Lcom/auraudio/music/service/HiByMusicService$i;

    .line 18
    .line 19
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->b:Lcom/auraudio/music/service/HiByMusicService$i;

    .line 20
    .line 21
    invoke-static {p0, v1, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final O(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Landroid/media/MediaMetadata;
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 3
    .line 4
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    goto :goto_0

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 10
    .line 11
    .line 12
    move-object v1, v0

    .line 13
    :goto_0
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object p1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 21
    .line 22
    iget v3, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mLength:I

    .line 23
    .line 24
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v4, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 27
    .line 28
    if-nez v4, :cond_1

    .line 29
    .line 30
    new-instance v4, Landroid/media/MediaMetadata$Builder;

    .line 31
    .line 32
    invoke-direct {v4}, Landroid/media/MediaMetadata$Builder;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v4, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 36
    .line 37
    :cond_1
    iget-object v4, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 38
    .line 39
    const-string v5, "android.media.metadata.MEDIA_ID"

    .line 40
    .line 41
    invoke-virtual {v4, v5, v1}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v4, "android.media.metadata.ALBUM"

    .line 46
    .line 47
    invoke-virtual {v1, v4, v2}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {}, LN6/K;->m()LN6/K;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2, p1, v0}, LN6/K;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v2, "android.media.metadata.ARTIST"

    .line 60
    .line 61
    invoke-virtual {v1, v2, v0}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "android.media.metadata.DURATION"

    .line 66
    .line 67
    int-to-long v2, v3

    .line 68
    invoke-virtual {v0, v1, v2, v3}, Landroid/media/MediaMetadata$Builder;->putLong(Ljava/lang/String;J)Landroid/media/MediaMetadata$Builder;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {}, LN6/K;->m()LN6/K;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1, p1}, LN6/K;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    const-string v1, "android.media.metadata.TITLE"

    .line 81
    .line 82
    invoke-virtual {v0, v1, p1}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsXiaopengCar()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_2

    .line 90
    .line 91
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_2

    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCar()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_2

    .line 102
    .line 103
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/Util;->isCarDevice(Landroid/content/Context;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 110
    .line 111
    const-string v0, "playMode"

    .line 112
    .line 113
    const-string v1, "Music"

    .line 114
    .line 115
    invoke-virtual {p1, v0, v1}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 116
    .line 117
    .line 118
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 119
    .line 120
    invoke-virtual {p1}, Landroid/media/MediaMetadata$Builder;->build()Landroid/media/MediaMetadata;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    const-string v0, "android.media.metadata.ALBUM_ART"

    .line 125
    .line 126
    invoke-virtual {p1, v0}, Landroid/media/MediaMetadata;->containsKey(Ljava/lang/String;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eqz v1, :cond_4

    .line 131
    .line 132
    invoke-virtual {p1, v0}, Landroid/media/MediaMetadata;->getBitmap(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-eqz v1, :cond_4

    .line 137
    .line 138
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_4

    .line 143
    .line 144
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->K()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    invoke-static {p1, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 157
    .line 158
    invoke-virtual {v1, v0, p1}, Landroid/media/MediaMetadata$Builder;->putBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/media/MediaMetadata$Builder;

    .line 159
    .line 160
    .line 161
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 162
    .line 163
    invoke-virtual {p1}, Landroid/media/MediaMetadata$Builder;->build()Landroid/media/MediaMetadata;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    :cond_4
    return-object p1
.end method

.method public OnEvent(LH4/D;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->u:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    .line 2
    iput-boolean v1, p0, Lcom/auraudio/music/service/HiByMusicService;->q:Z

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v2, LH4/D;->v:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/service/HiByMusicService;->q:Z

    goto :goto_0

    .line 5
    :cond_1
    iget-object p1, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v0, LH4/D;->E:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 6
    invoke-virtual {p0, v1}, Lcom/auraudio/music/service/HiByMusicService;->V(Z)Z

    :cond_2
    :goto_0
    return-void
.end method

.method public OnEvent(LJ4/r;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 7
    invoke-virtual {p1}, LJ4/r;->a()I

    move-result v0

    sget v1, LJ4/r;->b:I

    if-ne v0, v1, :cond_0

    .line 8
    invoke-static {}, LJ4/p;->s()LJ4/p;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 9
    invoke-static {}, LJ4/p;->s()LJ4/p;

    move-result-object p1

    invoke-virtual {p1}, LJ4/p;->b0()V

    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p1}, LJ4/r;->a()I

    move-result v0

    sget v1, LJ4/r;->c:I

    if-ne v0, v1, :cond_1

    .line 11
    invoke-static {}, LJ4/p;->s()LJ4/p;

    move-result-object p1

    invoke-virtual {p1}, LJ4/p;->b0()V

    goto :goto_0

    .line 12
    :cond_1
    invoke-virtual {p1}, LJ4/r;->a()I

    move-result v0

    sget v1, LJ4/r;->d:I

    if-ne v0, v1, :cond_2

    .line 13
    invoke-static {}, LJ4/p;->s()LJ4/p;

    move-result-object p1

    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    move-result v0

    invoke-virtual {p1, v0}, LJ4/p;->a0(Z)V

    goto :goto_0

    .line 14
    :cond_2
    invoke-virtual {p1}, LJ4/r;->a()I

    move-result p1

    sget v0, LJ4/r;->e:I

    if-ne p1, v0, :cond_3

    .line 15
    invoke-static {}, LJ4/p;->s()LJ4/p;

    move-result-object p1

    invoke-virtual {p1}, LJ4/p;->k()V

    :cond_3
    :goto_0
    return-void
.end method

.method public final R(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/media/session/MediaSession$QueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LR4/e;->w()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-lez v1, :cond_3

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x0

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/media/session/MediaSession$QueueItem;

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/media/session/MediaSession$QueueItem;->getDescription()Landroid/media/MediaDescription;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Landroid/media/MediaDescription;->getMediaId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    const-string v3, "[pathbase]"

    .line 50
    .line 51
    invoke-virtual {v1, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    :goto_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-ge v2, v3, :cond_0

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 70
    .line 71
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_1

    .line 80
    .line 81
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 86
    .line 87
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-lez p1, :cond_3

    .line 102
    .line 103
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(I)Z

    .line 108
    .line 109
    .line 110
    :cond_3
    return-void
.end method

.method public final S()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->r:Lcom/auraudio/music/service/HiByMusicService$k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/content/IntentFilter;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "android.intent.action.SCREEN_OFF"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$k;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$k;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->r:Lcom/auraudio/music/service/HiByMusicService$k;

    .line 21
    .line 22
    invoke-static {p0, v1, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final T()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final U()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "com.auraudio.music.serviceinit"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->s:Lcom/auraudio/music/service/HiByMusicService$l;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$l;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$l;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->s:Lcom/auraudio/music/service/HiByMusicService$l;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->a:Landroid/content/Context;

    .line 23
    .line 24
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->s:Lcom/auraudio/music/service/HiByMusicService$l;

    .line 29
    .line 30
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final V(Z)Z
    .locals 5

    .line 1
    const-string v0, "audio"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/media/AudioManager;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->h:Lcom/auraudio/music/service/HiByMusicService$m;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$m;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$m;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->h:Lcom/auraudio/music/service/HiByMusicService$m;

    .line 19
    .line 20
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    const/16 v2, 0x1a

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    if-lt v1, v2, :cond_4

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->p:Landroid/media/AudioFocusRequest;

    .line 29
    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    new-instance v1, Landroid/media/AudioAttributes$Builder;

    .line 33
    .line 34
    invoke-direct {v1}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v4}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/4 v2, 0x2

    .line 42
    invoke-virtual {v1, v2}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v4}, Lcom/hiby/music/roon/util/g;->a(I)Landroid/media/AudioFocusRequest$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {v2, v1}, Lcom/hiby/music/roon/util/c;->a(Landroid/media/AudioFocusRequest$Builder;Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v1, v4}, Lcom/hiby/music/roon/util/d;->a(Landroid/media/AudioFocusRequest$Builder;Z)Landroid/media/AudioFocusRequest$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->h:Lcom/auraudio/music/service/HiByMusicService$m;

    .line 63
    .line 64
    invoke-static {v1, v2}, Lcom/hiby/music/roon/util/e;->a(Landroid/media/AudioFocusRequest$Builder;Landroid/media/AudioManager$OnAudioFocusChangeListener;)Landroid/media/AudioFocusRequest$Builder;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {v1}, Lcom/hiby/music/roon/util/f;->a(Landroid/media/AudioFocusRequest$Builder;)Landroid/media/AudioFocusRequest;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->p:Landroid/media/AudioFocusRequest;

    .line 73
    .line 74
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->p:Landroid/media/AudioFocusRequest;

    .line 75
    .line 76
    invoke-static {v0, v1}, Lcom/hiby/music/roon/util/b;->a(Landroid/media/AudioManager;Landroid/media/AudioFocusRequest;)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-ne v0, v4, :cond_3

    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_2

    .line 87
    .line 88
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iget-boolean v1, p0, Lcom/auraudio/music/service/HiByMusicService;->o:Z

    .line 93
    .line 94
    invoke-virtual {v0, v1}, LR4/i;->x(Z)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, LR4/i;->w()V

    .line 103
    .line 104
    .line 105
    :goto_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/service/HiByMusicService;->W(Z)V

    .line 106
    .line 107
    .line 108
    iput-boolean v4, p0, Lcom/auraudio/music/service/HiByMusicService;->o:Z

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_3
    iput-boolean v3, p0, Lcom/auraudio/music/service/HiByMusicService;->o:Z

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService;->h:Lcom/auraudio/music/service/HiByMusicService$m;

    .line 115
    .line 116
    const/4 v1, 0x3

    .line 117
    invoke-virtual {v0, p1, v1, v4}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioManager$OnAudioFocusChangeListener;II)I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-ne p1, v4, :cond_6

    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductR6()Z

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    if-eqz p1, :cond_5

    .line 128
    .line 129
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iget-boolean v0, p0, Lcom/auraudio/music/service/HiByMusicService;->o:Z

    .line 134
    .line 135
    invoke-virtual {p1, v0}, LR4/i;->x(Z)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_5
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p1}, LR4/i;->w()V

    .line 144
    .line 145
    .line 146
    :goto_1
    iput-boolean v4, p0, Lcom/auraudio/music/service/HiByMusicService;->o:Z

    .line 147
    .line 148
    :goto_2
    const/4 v3, 0x1

    .line 149
    goto :goto_3

    .line 150
    :cond_6
    iput-boolean v3, p0, Lcom/auraudio/music/service/HiByMusicService;->o:Z

    .line 151
    .line 152
    :goto_3
    return v3
.end method

.method public final W(Z)V
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->getAudioTrack()Landroid/media/AudioTrack;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtilsHiRes;->resume()V

    .line 14
    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtils;->getAudioTrack()Landroid/media/AudioTrack;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtils;->resume()V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->x:Landroid/media/AudioTrack;

    .line 34
    .line 35
    if-nez v0, :cond_2

    .line 36
    .line 37
    const/16 v0, 0xc

    .line 38
    .line 39
    const/4 v1, 0x2

    .line 40
    const v4, 0xac44

    .line 41
    .line 42
    .line 43
    invoke-static {v4, v0, v1}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const/16 v1, 0x8

    .line 48
    .line 49
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    new-instance v0, Landroid/media/AudioTrack;

    .line 54
    .line 55
    const/4 v6, 0x2

    .line 56
    const/4 v8, 0x1

    .line 57
    const/4 v3, 0x3

    .line 58
    const/16 v5, 0xc

    .line 59
    .line 60
    move-object v2, v0

    .line 61
    invoke-direct/range {v2 .. v8}, Landroid/media/AudioTrack;-><init>(IIIIII)V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->x:Landroid/media/AudioTrack;

    .line 65
    .line 66
    :cond_2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->x:Landroid/media/AudioTrack;

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/media/AudioTrack;->play()V

    .line 69
    .line 70
    .line 71
    if-nez p1, :cond_3

    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->x:Landroid/media/AudioTrack;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catch_0
    move-exception v0

    .line 80
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    :goto_0
    if-eqz p1, :cond_4

    .line 84
    .line 85
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const/4 v0, 0x1

    .line 90
    invoke-virtual {p1, v0}, LR4/i;->H(Z)V

    .line 91
    .line 92
    .line 93
    :cond_4
    :goto_1
    return-void
.end method

.method public final X(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/service/HiByMusicService$g;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    const p1, 0x7f130440

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const p1, 0x7f130443

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const p1, 0x7f130445

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const p1, 0x7f130444

    .line 31
    .line 32
    .line 33
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, LH4/D;

    .line 38
    .line 39
    sget-object v2, LH4/D;->C:Ljava/lang/String;

    .line 40
    .line 41
    invoke-direct {v1, v2, p1}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final Y(I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, LE5/r;->i()LE5/r;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LE5/r;->g()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, LR4/i;->u()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {p1}, LE5/r;->q(I)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, LE5/r;->i()LE5/r;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, LE5/r;->h()V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public final Z()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->a:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const/high16 v1, 0x10000000

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public final a0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->r:Lcom/auraudio/music/service/HiByMusicService$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->r:Lcom/auraudio/music/service/HiByMusicService$k;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final b0()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final c0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->s:Lcom/auraudio/music/service/HiByMusicService$l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->a:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->s:Lcom/auraudio/music/service/HiByMusicService$l;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final d0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/service/HiByMusicService;->f:LR4/g;

    .line 4
    .line 5
    invoke-virtual {p1}, LR4/g;->b()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->f:LR4/g;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1, p1}, LR4/g;->a(Ljava/lang/String;Ljava/lang/Object;)LR4/g$b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->isCloudAudio()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/16 v2, 0x12c

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v3, v1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, LI2/g;->K0()LI2/c;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sget-object v3, LO2/c;->e:LO2/c;

    .line 48
    .line 49
    invoke-virtual {v1, v3}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1, v2, v2}, LI2/b;->x0(II)LI2/b;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    new-instance v2, Lcom/auraudio/music/service/HiByMusicService$c;

    .line 58
    .line 59
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/service/HiByMusicService$c;-><init>(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LR4/g$b;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v2}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 67
    .line 68
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-static {p0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    const-class v4, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 80
    .line 81
    invoke-virtual {v3, v4}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v3}, LI2/g;->K0()LI2/c;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    sget-object v4, LO2/c;->e:LO2/c;

    .line 90
    .line 91
    invoke-virtual {v3, v4}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v3, v1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1, v2, v2}, LI2/b;->x0(II)LI2/b;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    new-instance v2, Lcom/auraudio/music/service/HiByMusicService$d;

    .line 104
    .line 105
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/service/HiByMusicService$d;-><init>(Lcom/auraudio/music/service/HiByMusicService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LR4/g$b;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v2}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 109
    .line 110
    .line 111
    :goto_0
    return-void
.end method

.method public final e0(Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;LR4/g$b;)V
    .locals 4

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
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->f:LR4/g;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    move-object v3, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    :goto_0
    invoke-virtual {v1, p3, v3, v0}, LR4/g;->c(LR4/g$b;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-eqz p3, :cond_5

    .line 25
    .line 26
    iget-object p3, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 27
    .line 28
    if-eqz p3, :cond_5

    .line 29
    .line 30
    if-nez p2, :cond_1

    .line 31
    .line 32
    move-object p3, v2

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 39
    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 48
    .line 49
    invoke-static {p3, p2, v2, v0}, LR4/g;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-nez p2, :cond_3

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    if-nez p1, :cond_4

    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->K()I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    invoke-static {p1, p2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    :cond_4
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 71
    .line 72
    const-string p3, "android.media.metadata.ALBUM_ART"

    .line 73
    .line 74
    invoke-virtual {p2, p3, p1}, Landroid/media/MediaMetadata$Builder;->putBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/media/MediaMetadata$Builder;

    .line 75
    .line 76
    .line 77
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object p2, p0, Lcom/auraudio/music/service/HiByMusicService;->e:Landroid/media/MediaMetadata$Builder;

    .line 82
    .line 83
    invoke-virtual {p2}, Landroid/media/MediaMetadata$Builder;->build()Landroid/media/MediaMetadata;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p1, p2}, LR4/i;->z(Landroid/media/MediaMetadata;)V

    .line 88
    .line 89
    .line 90
    :cond_5
    :goto_3
    return-void
.end method

.method public final f0()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Lcom/auraudio/music/service/HiByMusicService$f;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/auraudio/music/service/HiByMusicService$f;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, LNa/b;->d()Lja/J;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$e;

    .line 40
    .line 41
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$e;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void
.end method

.method public final g0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->D:Loa/c;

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
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->D:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const-wide/16 v0, 0xfa

    .line 17
    .line 18
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    invoke-static {v0, v1, v2}, Lja/B;->interval(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/auraudio/music/service/HiByMusicService$b;

    .line 33
    .line 34
    invoke-direct {v1, p0}, Lcom/auraudio/music/service/HiByMusicService$b;-><init>(Lcom/auraudio/music/service/HiByMusicService;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->D:Loa/c;

    .line 42
    .line 43
    return-void
.end method

.method public final h0()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lcom/auraudio/music/service/HiByMusicService;->O(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Landroid/media/MediaMetadata;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, LR4/i;->z(Landroid/media/MediaMetadata;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->d:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lcom/auraudio/music/service/HiByMusicService;->d0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public onCreate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/service/media/MediaBrowserService;->onCreate()V

    .line 2
    .line 3
    .line 4
    iput-object p0, p0, Lcom/auraudio/music/service/HiByMusicService;->a:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->U()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->M()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->f:LR4/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LR4/g;->b()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/auraudio/music/service/HiByMusicService;->E:Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    const-string v1, "onDestroy: "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->b:Lcom/auraudio/music/service/HiByMusicService$i;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->b:Lcom/auraudio/music/service/HiByMusicService$i;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->c:Lcom/auraudio/music/service/HiByMusicService$n;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->c:Lcom/auraudio/music/service/HiByMusicService$n;

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Lcom/hiby/music/sdk/MediaPlayer;->removeMusicChangeLisenner(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->c:Lcom/auraudio/music/service/HiByMusicService$n;

    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->g:Lcom/auraudio/music/service/HiByMusicService$p;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->g:Lcom/auraudio/music/service/HiByMusicService$p;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 49
    .line 50
    .line 51
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->g:Lcom/auraudio/music/service/HiByMusicService$p;

    .line 52
    .line 53
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->i:Lcom/auraudio/music/service/HiByMusicService$o;

    .line 54
    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->i:Lcom/auraudio/music/service/HiByMusicService$o;

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 64
    .line 65
    .line 66
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->i:Lcom/auraudio/music/service/HiByMusicService$o;

    .line 67
    .line 68
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->m:Lcom/auraudio/music/service/HiByMusicService$h;

    .line 69
    .line 70
    if-eqz v0, :cond_4

    .line 71
    .line 72
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0, v1}, LR4/i;->y(LR4/i$d;)V

    .line 77
    .line 78
    .line 79
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->m:Lcom/auraudio/music/service/HiByMusicService$h;

    .line 80
    .line 81
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->u:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 82
    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    iget-object v2, p0, Lcom/auraudio/music/service/HiByMusicService;->t:Lcom/auraudio/music/service/HiByMusicService$j;

    .line 86
    .line 87
    if-eqz v2, :cond_5

    .line 88
    .line 89
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 90
    .line 91
    .line 92
    iput-object v1, p0, Lcom/auraudio/music/service/HiByMusicService;->t:Lcom/auraudio/music/service/HiByMusicService$j;

    .line 93
    .line 94
    :cond_5
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->b0()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->a0()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/auraudio/music/service/HiByMusicService;->c0()V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public onGetRoot(Ljava/lang/String;ILandroid/os/Bundle;)Landroid/service/media/MediaBrowserService$BrowserRoot;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    new-instance p1, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p2, "android.media.browse.SEARCH_SUPPORTED"

    .line 7
    .line 8
    const/4 p3, 0x1

    .line 9
    invoke-virtual {p1, p2, p3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    new-instance p2, Landroid/service/media/MediaBrowserService$BrowserRoot;

    .line 13
    .line 14
    const-string p3, "_ROOT_"

    .line 15
    .line 16
    invoke-direct {p2, p3, p1}, Landroid/service/media/MediaBrowserService$BrowserRoot;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    return-object p2
.end method

.method public onLoadChildren(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/service/media/MediaBrowserService$Result;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/service/media/MediaBrowserService$Result<",
            "Ljava/util/List<",
            "Landroid/media/browse/MediaBrowser$MediaItem;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/service/HiByMusicService;->j:LR4/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, p1, v1}, LR4/e;->x(Ljava/lang/String;Landroid/content/res/Resources;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p2, p1}, Landroid/service/media/MediaBrowserService$Result;->sendResult(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

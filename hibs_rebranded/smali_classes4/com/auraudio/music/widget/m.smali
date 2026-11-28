.class public Lcom/auraudio/music/widget/m;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/widget/m$h;,
        Lcom/auraudio/music/widget/m$j;,
        Lcom/auraudio/music/widget/m$k;,
        Lcom/auraudio/music/widget/m$i;
    }
.end annotation


# static fields
.field public static final F:I = 0x10

.field public static final G:Ljava/lang/String; = "BottomPlayBar"


# instance fields
.field public A:I

.field public B:Landroid/os/Handler;

.field public C:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

.field public D:Ljava/lang/String;

.field public final E:Ljava/lang/Runnable;

.field public a:Landroid/view/View;

.field public b:Landroid/content/Context;

.field public c:Landroid/app/Activity;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/ImageView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/ImageButton;

.field public i:Landroid/widget/ImageButton;

.field public j:Landroid/widget/ImageButton;

.field public k:Lcom/auraudio/music/ui/widgets/ArcView;

.field public l:Lcom/auraudio/music/widget/m$k;

.field public m:Loa/c;

.field public n:LP6/A;

.field public o:LP6/j2;

.field public p:LS7/c;

.field public q:LY7/d;

.field public r:Z

.field public s:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

.field public t:I

.field public u:Loa/c;

.field public v:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

.field public w:Lcom/hiby/music/roon/util/RoonOutPutCallBack;

.field public x:J

.field public y:Ljava/lang/Runnable;

.field public volatile z:Z


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/widget/m;->r:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/auraudio/music/widget/m;->t:I

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/widget/m$h;

    .line 11
    .line 12
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v1, v2}, Lcom/auraudio/music/widget/m$h;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->w:Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 21
    .line 22
    iput v0, p0, Lcom/auraudio/music/widget/m;->A:I

    .line 23
    .line 24
    new-instance v0, Landroid/os/Handler;

    .line 25
    .line 26
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Lcom/auraudio/music/widget/m$b;

    .line 31
    .line 32
    invoke-direct {v2, p0}, Lcom/auraudio/music/widget/m$b;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v0, v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->B:Landroid/os/Handler;

    .line 39
    .line 40
    const-string v0, ""

    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->D:Ljava/lang/String;

    .line 43
    .line 44
    new-instance v0, Lcom/auraudio/music/widget/j;

    .line 45
    .line 46
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/j;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->E:Ljava/lang/Runnable;

    .line 50
    .line 51
    iput-object p1, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 52
    .line 53
    iput-object p1, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->W()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->H()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->w0()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->V()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->n0()V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    new-instance v0, Lcom/auraudio/music/widget/k;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/k;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->setOnPlaylistEvent(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public static synthetic A(Lcom/auraudio/music/widget/m;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B(Lcom/auraudio/music/widget/m;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->h:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C(Lcom/auraudio/music/widget/m;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/widget/m;->A:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic D(Lcom/auraudio/music/widget/m;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Z
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/auraudio/music/widget/m;->X(JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic E(Lcom/auraudio/music/widget/m;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F(Lcom/auraudio/music/widget/m;)LS7/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->p:LS7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G(Lcom/auraudio/music/widget/m;)LY7/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->S()LY7/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static O(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getOpacity()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, -0x1

    .line 14
    if-eq v2, v3, :cond_0

    .line 15
    .line 16
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v2, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 20
    .line 21
    :goto_0
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Landroid/graphics/Canvas;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-virtual {p0, v4, v4, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public static synthetic a(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->f0()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->Z()V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->U()V

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/widget/m;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/widget/m;->e0(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/widget/m;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p7}, Lcom/auraudio/music/widget/m;->a0(JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/widget/m;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m;->g0(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/widget/m;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public static synthetic h(Lcom/auraudio/music/widget/m;Lcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/widget/m;->b0(Lcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/widget/m;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m;->h0(I)V

    return-void
.end method

.method public static synthetic j(Lcom/auraudio/music/widget/m;Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m;->d0(Lcom/hiby/music/sdk/MediaInfo;)V

    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/widget/m;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic l(Lcom/auraudio/music/widget/m;)Lcom/auraudio/music/ui/view/FloatingPlayBarView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->v:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->C0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/widget/m;Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Lcom/auraudio/music/ui/view/FloatingPlayBarView;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m;->v:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic o(Lcom/auraudio/music/widget/m;)LP6/j2;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->o:LP6/j2;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic p(Lcom/auraudio/music/widget/m;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m;->D:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic q(Lcom/auraudio/music/widget/m;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/widget/m;->r:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic r(Lcom/auraudio/music/widget/m;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m;->D0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(Lcom/auraudio/music/widget/m;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->T()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic t(Lcom/auraudio/music/widget/m;Loa/c;)Loa/c;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m;->u:Loa/c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic u(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->J()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Lcom/auraudio/music/widget/m;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->f:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w(Lcom/auraudio/music/widget/m;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->g:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x(Lcom/auraudio/music/widget/m;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y(Lcom/auraudio/music/widget/m;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m;->z0(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Lcom/auraudio/music/widget/m;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m;->A0(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A0(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public B0(Z)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget v1, p0, Lcom/auraudio/music/widget/m;->A:I

    .line 5
    .line 6
    if-ne v1, v0, :cond_1

    .line 7
    .line 8
    :cond_0
    if-nez p1, :cond_2

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/widget/m;->A:I

    .line 11
    .line 12
    if-ne v1, v0, :cond_2

    .line 13
    .line 14
    :cond_1
    iput p1, p0, Lcom/auraudio/music/widget/m;->A:I

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/widget/m;->B:Landroid/os/Handler;

    .line 17
    .line 18
    const/16 v0, 0x10

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 21
    .line 22
    .line 23
    :cond_2
    return-void
.end method

.method public final C0()V
    .locals 1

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/m;->B0(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final D0(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/widget/m;->t:I

    .line 2
    .line 3
    if-le p1, v0, :cond_0

    .line 4
    .line 5
    sub-int/2addr p1, v0

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    mul-int/lit8 p1, p1, 0x64

    .line 21
    .line 22
    div-int/2addr p1, v0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p1, 0x0

    .line 25
    :goto_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m;->E0(I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public E0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->k:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/widget/c;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/widget/c;-><init>(Lcom/auraudio/music/widget/m;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public F0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->k:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/ArcView;->f(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public G0()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/widget/m;->z:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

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
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->r0()V

    .line 21
    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_1
    new-instance v2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-direct {v2, v1, v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 28
    .line 29
    .line 30
    iget-object v3, v2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v4, v2, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p0, v3, v4}, Lcom/auraudio/music/widget/m;->q0(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    sget-object v4, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurrentCover()Landroid/graphics/Bitmap;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {p0, v2}, Lcom/auraudio/music/widget/m;->t0(Landroid/graphics/Bitmap;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {p0, v0, v1, v2}, Lcom/auraudio/music/widget/m;->i0(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const/4 v2, 0x0

    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    check-cast v1, Ljava/lang/Integer;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    const/4 v1, 0x0

    .line 77
    :goto_1
    iput v1, p0, Lcom/auraudio/music/widget/m;->t:I

    .line 78
    .line 79
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    iget v4, p0, Lcom/auraudio/music/widget/m;->t:I

    .line 88
    .line 89
    if-le v3, v4, :cond_4

    .line 90
    .line 91
    sub-int/2addr v3, v4

    .line 92
    :cond_4
    if-eqz v1, :cond_5

    .line 93
    .line 94
    mul-int/lit8 v3, v3, 0x64

    .line 95
    .line 96
    div-int v2, v3, v1

    .line 97
    .line 98
    :cond_5
    invoke-virtual {p0, v2}, Lcom/auraudio/music/widget/m;->E0(I)V

    .line 99
    .line 100
    .line 101
    :goto_2
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    invoke-virtual {p0, v0}, Lcom/auraudio/music/widget/m;->B0(Z)V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_6

    .line 117
    .line 118
    invoke-static {}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->getInstance()Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0}, Lcom/hiby/music/roon/util/RoonOtHbTrackUtils;->updataRoonImageAndLengResouce()V

    .line 123
    .line 124
    .line 125
    :cond_6
    return-void
.end method

.method public final H()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m$k;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m$k;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->l:Lcom/auraudio/music/widget/m$k;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->l:Lcom/auraudio/music/widget/m$k;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->l:Lcom/auraudio/music/widget/m$k;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public H0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 15
    .line 16
    const/16 v1, 0x8

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public final I(Landroid/app/Activity;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/widget/FrameLayout;

    .line 6
    .line 7
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 8
    .line 9
    const/high16 v2, 0x42700000    # 60.0f

    .line 10
    .line 11
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, -0x1

    .line 16
    invoke-direct {v1, v3, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x50

    .line 20
    .line 21
    iput v2, v1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Landroid/widget/FrameLayout;

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final J()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->u:Loa/c;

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
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->u:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final K()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/widget/m;->x:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    add-long/2addr v0, v2

    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/widget/m;->x:J

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->y:Ljava/lang/Runnable;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->B:Landroid/os/Handler;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->y:Ljava/lang/Runnable;

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public L()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->y0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final M(JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Lh3/f;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(J",
            "Lcom/auraudio/music/smartplayer/xmodule/Xid;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Landroid/widget/ImageView;",
            ")",
            "Lh3/f<",
            "TT;",
            "LZ2/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v8, Lcom/auraudio/music/widget/m$c;

    .line 2
    .line 3
    move-object v0, v8

    .line 4
    move-object v1, p0

    .line 5
    move-wide v2, p1

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move-object v7, p6

    .line 10
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/widget/m$c;-><init>(Lcom/auraudio/music/widget/m;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 11
    .line 12
    .line 13
    return-object v8
.end method

.method public N()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/widget/m;->z:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/widget/l;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/l;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->n:LP6/A;

    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->p:LS7/c;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->q:LY7/d;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->L()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->p0()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->x0()V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iget-object v2, p0, Lcom/auraudio/music/widget/m;->w:Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lcom/hiby/music/roon/RoonServer;->unregisterRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->v:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->m()V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->v:Lcom/auraudio/music/ui/view/FloatingPlayBarView;

    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method public final P(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const-string v0, "null"

    .line 5
    .line 6
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    instance-of v0, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mainFile()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    iput-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 31
    .line 32
    :cond_1
    iget-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 33
    .line 34
    const-string v0, " 00"

    .line 35
    .line 36
    invoke-virtual {p2, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    iget-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 43
    .line 44
    const-string v1, "/"

    .line 45
    .line 46
    invoke-virtual {p2, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    iget-object v2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v2, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-virtual {p2, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    iput-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 63
    .line 64
    :cond_2
    return-void
.end method

.method public Q()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public R()Landroid/graphics/drawable/Drawable;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f080492

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public final S()LY7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->q:LY7/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/widget/m$g;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m$g;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->q:LY7/d;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->q:LY7/d;

    .line 13
    .line 14
    return-object v0
.end method

.method public final T()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->C:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/widget/m$f;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m$f;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->C:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->C:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 13
    .line 14
    return-object v0
.end method

.method public final U()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->E:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->D:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    const-string v0, "next"

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->D:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playNext()Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const-string v0, "prev"

    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->D:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playPrevious()Z

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_0
    const-string v0, ""

    .line 58
    .line 59
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->D:Ljava/lang/String;

    .line 60
    .line 61
    :cond_2
    return-void
.end method

.method public final V()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->w:Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->registerRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final W()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->K()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 9
    .line 10
    invoke-static {v0}, LI2/l;->j(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "bottomPlayBarNewUI"

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const v1, 0x7f0d01d7

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const v1, 0x7f0d01d6

    .line 35
    .line 36
    .line 37
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 38
    .line 39
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-virtual {v2, v1, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 49
    .line 50
    const-string v2, "mView_BottomPlayBar"

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 56
    .line 57
    const v2, 0x7f0a01f0

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->d:Landroid/view/View;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 67
    .line 68
    const v2, 0x7f0a0692

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Landroid/widget/ImageView;

    .line 76
    .line 77
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 80
    .line 81
    const v2, 0x7f0a0695

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/widget/TextView;

    .line 89
    .line 90
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->f:Landroid/widget/TextView;

    .line 91
    .line 92
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 93
    .line 94
    const v2, 0x7f0a0694

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, Landroid/widget/TextView;

    .line 102
    .line 103
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->g:Landroid/widget/TextView;

    .line 104
    .line 105
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 106
    .line 107
    const v2, 0x7f0a068e

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Lcom/auraudio/music/ui/widgets/ArcView;

    .line 115
    .line 116
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->k:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 119
    .line 120
    const v2, 0x7f0a0690

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    check-cast v1, Landroid/widget/ImageButton;

    .line 128
    .line 129
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->h:Landroid/widget/ImageButton;

    .line 130
    .line 131
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 132
    .line 133
    const v2, 0x7f0a068f

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Landroid/widget/ImageButton;

    .line 141
    .line 142
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->i:Landroid/widget/ImageButton;

    .line 143
    .line 144
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 145
    .line 146
    const v2, 0x7f0a0691

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    check-cast v1, Landroid/widget/ImageButton;

    .line 154
    .line 155
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->j:Landroid/widget/ImageButton;

    .line 156
    .line 157
    new-instance v1, Lcom/auraudio/music/widget/m$j;

    .line 158
    .line 159
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/m$j;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 160
    .line 161
    .line 162
    iget-object v2, p0, Lcom/auraudio/music/widget/m;->d:Landroid/view/View;

    .line 163
    .line 164
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 165
    .line 166
    .line 167
    iget-object v2, p0, Lcom/auraudio/music/widget/m;->h:Landroid/widget/ImageButton;

    .line 168
    .line 169
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 170
    .line 171
    .line 172
    iget-object v2, p0, Lcom/auraudio/music/widget/m;->i:Landroid/widget/ImageButton;

    .line 173
    .line 174
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 175
    .line 176
    .line 177
    iget-object v2, p0, Lcom/auraudio/music/widget/m;->j:Landroid/widget/ImageButton;

    .line 178
    .line 179
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 180
    .line 181
    .line 182
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 183
    .line 184
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-eqz v1, :cond_2

    .line 189
    .line 190
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 191
    .line 192
    const/16 v2, 0x8

    .line 193
    .line 194
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 195
    .line 196
    .line 197
    goto :goto_1

    .line 198
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 199
    .line 200
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 201
    .line 202
    .line 203
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-nez v1, :cond_3

    .line 208
    .line 209
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsXiaopengCar()Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-eqz v1, :cond_4

    .line 214
    .line 215
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    .line 216
    .line 217
    new-instance v2, Lcom/auraudio/music/widget/m$a;

    .line 218
    .line 219
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/widget/m$a;-><init>(Lcom/auraudio/music/widget/m;Z)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 223
    .line 224
    .line 225
    :cond_4
    return-void
.end method

.method public final X(JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Z
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/widget/m;->x:J

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 8
    .line 9
    if-ne p6, p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p3, p4, p5}, Lcom/auraudio/music/widget/m;->Y(Lcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    return p1
.end method

.method public final Y(Lcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/widget/m;->z:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :goto_0
    if-eqz v2, :cond_2

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {p2, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 50
    .line 51
    invoke-virtual {v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {p3, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    :cond_2
    :goto_1
    return v1
.end method

.method public final synthetic Z()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->K()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 5
    .line 6
    invoke-static {v0}, LI2/l;->j(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic a0(JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->y:Ljava/lang/Runnable;

    .line 3
    .line 4
    invoke-virtual/range {p0 .. p6}, Lcom/auraudio/music/widget/m;->X(JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    move-object v0, p0

    .line 12
    move-object v1, p7

    .line 13
    move-wide v2, p1

    .line 14
    move-object v4, p3

    .line 15
    move-object v5, p4

    .line 16
    move-object v6, p5

    .line 17
    move-object v7, p6

    .line 18
    invoke-virtual/range {v0 .. v7}, Lcom/auraudio/music/widget/m;->j0(Lcom/auraudio/music/smartplayer/model/ItemModel;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final synthetic b0(Lcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 10

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/widget/m;->Y(Lcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;)Z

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
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->K()V

    .line 9
    .line 10
    .line 11
    iget-wide v3, p0, Lcom/auraudio/music/widget/m;->x:J

    .line 12
    .line 13
    iget-object v8, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/widget/i;

    .line 16
    .line 17
    move-object v1, v0

    .line 18
    move-object v2, p0

    .line 19
    move-object v5, p1

    .line 20
    move-object v6, p2

    .line 21
    move-object v7, p3

    .line 22
    move-object v9, p4

    .line 23
    invoke-direct/range {v1 .. v9}, Lcom/auraudio/music/widget/i;-><init>(Lcom/auraudio/music/widget/m;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->y:Ljava/lang/Runnable;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/widget/m;->B:Landroid/os/Handler;

    .line 29
    .line 30
    const-wide/16 p2, 0x32

    .line 31
    .line 32
    invoke-virtual {p1, v0, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final synthetic c0(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->U()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic d0(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    const v1, 0x7f130737

    .line 4
    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    const-string v2, "null"

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->uri:Ljava/lang/String;

    .line 17
    .line 18
    const-string v2, "http://cdn.sonyselect"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->f:Landroid/widget/TextView;

    .line 27
    .line 28
    iget-object v2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 37
    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    :goto_0
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    iget-object v2, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 51
    .line 52
    :goto_1
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 56
    .line 57
    const-string v2, "sDefaultsArtistsName"

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_4

    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->g:Landroid/widget/TextView;

    .line 66
    .line 67
    iget-object v3, p1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_3

    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    iget-object p1, p1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 85
    .line 86
    :goto_2
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    return-void
.end method

.method public final synthetic e0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->f:Landroid/widget/TextView;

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
    iget-object p1, p0, Lcom/auraudio/music/widget/m;->g:Landroid/widget/TextView;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final synthetic f0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->s0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic g0(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/auraudio/music/widget/m;->r:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/widget/m;->r:Z

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 23
    .line 24
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ImageTransitionTool;->startImageTransition(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 33
    .line 34
    const v1, 0x7f080492

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public final synthetic h0(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->k:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 2
    .line 3
    int-to-double v1, p1

    .line 4
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/ArcView;->setProgress(Ljava/lang/Double;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final i0(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 6

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    move-object v4, p1

    .line 16
    check-cast v4, Ljava/lang/String;

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 19
    .line 20
    new-instance p2, Lcom/auraudio/music/widget/h;

    .line 21
    .line 22
    move-object v0, p2

    .line 23
    move-object v1, p0

    .line 24
    move-object v5, p3

    .line 25
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/widget/h;-><init>(Lcom/auraudio/music/widget/m;Lcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final j0(Lcom/auraudio/music/smartplayer/model/ItemModel;JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 7

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f080492

    .line 6
    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 20
    .line 21
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, LI2/f;->g0()LI2/f;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object v0, LO2/c;->c:LO2/c;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    move-object v0, p0

    .line 54
    move-wide v1, p2

    .line 55
    move-object v3, p4

    .line 56
    move-object v4, p5

    .line 57
    move-object v5, p6

    .line 58
    move-object v6, p7

    .line 59
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/widget/m;->M(JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Lh3/f;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1, p2}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1, p7}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    const/16 v0, 0x46

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    const/16 v0, 0x3c

    .line 81
    .line 82
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 83
    .line 84
    int-to-float v0, v0

    .line 85
    invoke-static {v2, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->dip2px(Landroid/content/Context;F)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iget-object v2, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 94
    .line 95
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-static {v2}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    const-class v3, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 104
    .line 105
    invoke-virtual {v2, v3}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    sget-object v3, LO2/c;->e:LO2/c;

    .line 110
    .line 111
    invoke-virtual {v2, v3}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v3, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v2, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v1, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1, v0, v0}, LI2/f;->w0(II)LI2/f;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    move-object v0, p0

    .line 136
    move-wide v1, p2

    .line 137
    move-object v3, p4

    .line 138
    move-object v4, p5

    .line 139
    move-object v5, p6

    .line 140
    move-object v6, p7

    .line 141
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/widget/m;->M(JLcom/auraudio/music/smartplayer/xmodule/Xid;Ljava/lang/String;Ljava/lang/String;Landroid/widget/ImageView;)Lh3/f;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p1, p2}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1, p7}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public k0()V
    .locals 4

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
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->playpause()V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "[sony]"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->T()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 70
    .line 71
    new-instance v2, Lcom/auraudio/music/widget/m$e;

    .line 72
    .line 73
    invoke-direct {v2, p0}, Lcom/auraudio/music/widget/m$e;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 74
    .line 75
    .line 76
    const/4 v3, 0x1

    .line 77
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/tools/SettingItemTool;->showMobileDataTips(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/user/Callback;Z)V

    .line 78
    .line 79
    .line 80
    :goto_1
    return-void
.end method

.method public l0()V
    .locals 1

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playNext()Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public m0()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->v0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final n0()V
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

.method public final o0()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->s:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onEvent(LH4/C;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 3
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    .line 4
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/ViewGroup;

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_0
    const/4 p1, 0x0

    const/4 v0, -0x1

    .line 8
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->W()V

    if-eqz p1, :cond_2

    if-ltz v0, :cond_1

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    invoke-virtual {p1, v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    goto :goto_1

    .line 10
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->a:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 11
    :cond_2
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object p1

    if-eqz p1, :cond_4

    iget-object p1, p0, Lcom/auraudio/music/widget/m;->h:Landroid/widget/ImageButton;

    if-eqz p1, :cond_4

    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/widget/m;->h:Landroid/widget/ImageButton;

    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v1

    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    move-result v1

    if-eqz v1, :cond_3

    const v1, 0x7f0804b3

    goto :goto_2

    :cond_3
    const v1, 0x7f0804b4

    :goto_2
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    .line 13
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_4
    :goto_4
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget v0, p1, LH4/D;->b:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    iget-object p1, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v0, LH4/D;->w:Ljava/lang/String;

    if-ne p1, v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->G0()V

    :cond_0
    return-void
.end method

.method public onMetaGetCallback(Ln5/f;)V
    .locals 6
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    const-string v0, "&path="

    .line 2
    .line 3
    const-string v1, "?path="

    .line 4
    .line 5
    iget-object p1, p1, Ln5/f;->a:Lcom/hiby/music/sdk/MediaInfo;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    :try_start_0
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Ljava/lang/String;

    .line 37
    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 46
    .line 47
    if-eq v4, v5, :cond_9

    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 54
    .line 55
    if-eq v4, v5, :cond_9

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 62
    .line 63
    if-ne v4, v5, :cond_2

    .line 64
    .line 65
    goto/16 :goto_2

    .line 66
    .line 67
    :cond_2
    iget-object v4, p1, Lcom/hiby/music/sdk/MediaInfo;->uri:Ljava/lang/String;

    .line 68
    .line 69
    const-string v5, "[common]"

    .line 70
    .line 71
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-eqz v5, :cond_3

    .line 76
    .line 77
    const/16 v3, 0x8

    .line 78
    .line 79
    invoke-virtual {v4, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    goto :goto_0

    .line 84
    :catch_0
    move-exception p1

    .line 85
    goto/16 :goto_3

    .line 86
    .line 87
    :cond_3
    :goto_0
    invoke-static {v3}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->isSmbProxyUrl(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    const-string v5, "UTF-8"

    .line 92
    .line 93
    if-eqz v4, :cond_4

    .line 94
    .line 95
    :try_start_1
    invoke-virtual {v3, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    add-int/lit8 v0, v0, 0x6

    .line 100
    .line 101
    invoke-virtual {v3, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0, v5}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iget-object v3, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v3, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    add-int/lit8 v1, v1, 0x6

    .line 116
    .line 117
    invoke-virtual {v3, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-static {v1, v5}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_6

    .line 130
    .line 131
    return-void

    .line 132
    :cond_4
    invoke-static {v3}, Lcom/hiby/music/sdk/meta/MetaGetter;->isBaiduUrl(Ljava/lang/String;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_5

    .line 137
    .line 138
    invoke-virtual {v3, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    add-int/lit8 v1, v1, 0x6

    .line 143
    .line 144
    invoke-virtual {v3, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {v1, v5}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    iget-object v3, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {v3, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    add-int/lit8 v0, v0, 0x6

    .line 159
    .line 160
    invoke-virtual {v3, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-static {v0, v5}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-nez v0, :cond_6

    .line 173
    .line 174
    return-void

    .line 175
    :cond_5
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 176
    .line 177
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-nez v0, :cond_6

    .line 182
    .line 183
    return-void

    .line 184
    :cond_6
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;

    .line 189
    .line 190
    if-eqz v1, :cond_7

    .line 191
    .line 192
    instance-of v0, v2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    .line 193
    .line 194
    if-eqz v0, :cond_8

    .line 195
    .line 196
    move-object v0, v2

    .line 197
    check-cast v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    .line 198
    .line 199
    iget v0, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->duration:I

    .line 200
    .line 201
    if-nez v0, :cond_8

    .line 202
    .line 203
    move-object v0, v2

    .line 204
    check-cast v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    .line 205
    .line 206
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 207
    .line 208
    iput v1, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->duration:I

    .line 209
    .line 210
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->updateOnlineAudioInfo()V

    .line 215
    .line 216
    .line 217
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v0, v2}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 222
    .line 223
    .line 224
    goto :goto_1

    .line 225
    :cond_7
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;

    .line 226
    .line 227
    if-eqz v1, :cond_8

    .line 228
    .line 229
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;

    .line 230
    .line 231
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/widget/m;->P(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 232
    .line 233
    .line 234
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 235
    .line 236
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 237
    .line 238
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 239
    .line 240
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 241
    .line 242
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 243
    .line 244
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 245
    .line 246
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->startLocation:I

    .line 247
    .line 248
    iget-wide v3, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 249
    .line 250
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 251
    .line 252
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 253
    .line 254
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 255
    .line 256
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 257
    .line 258
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 259
    .line 260
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 261
    .line 262
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 263
    .line 264
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 265
    .line 266
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 267
    .line 268
    iget-wide v3, p1, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 269
    .line 270
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 271
    .line 272
    iget-wide v3, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 273
    .line 274
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 275
    .line 276
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 277
    .line 278
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 279
    .line 280
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 281
    .line 282
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 283
    .line 284
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 285
    .line 286
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 287
    .line 288
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 289
    .line 290
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->trackno:I

    .line 291
    .line 292
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 293
    .line 294
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->diskno:I

    .line 295
    .line 296
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 297
    .line 298
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->audiotype:I

    .line 299
    .line 300
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 301
    .line 302
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->cuename:Ljava/lang/String;

    .line 303
    .line 304
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 305
    .line 306
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->index:I

    .line 307
    .line 308
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 309
    .line 310
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 311
    .line 312
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 313
    .line 314
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->isMmqEncoding:I

    .line 315
    .line 316
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 317
    .line 318
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->albumArtist:Ljava/lang/String;

    .line 319
    .line 320
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-virtual {v0, v2}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 325
    .line 326
    .line 327
    :cond_8
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 328
    .line 329
    .line 330
    new-instance v0, Lcom/auraudio/music/widget/f;

    .line 331
    .line 332
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/widget/f;-><init>(Lcom/auraudio/music/widget/m;Lcom/hiby/music/sdk/MediaInfo;)V

    .line 333
    .line 334
    .line 335
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 336
    .line 337
    .line 338
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    new-instance v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiCollectionMessage;

    .line 343
    .line 344
    sget v1, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_TRACK:I

    .line 345
    .line 346
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiCollectionMessage;-><init>(I)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 350
    .line 351
    .line 352
    goto :goto_4

    .line 353
    :cond_9
    :goto_2
    return-void

    .line 354
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 355
    .line 356
    .line 357
    :goto_4
    return-void
.end method

.method public onPlayerErrorEvent(Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;->getErrorCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x206

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 13
    .line 14
    const v2, 0x7f13028a

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;->getArgs()[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v0, 0x0

    .line 29
    aget-object p1, p1, v0

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/auraudio/music/widget/m;->D:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catch_0
    move-exception p1

    .line 39
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->E:Ljava/lang/Runnable;

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/widget/m;->D:Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->E:Ljava/lang/Runnable;

    .line 72
    .line 73
    const-wide/16 v1, 0x3e8

    .line 74
    .line 75
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 76
    .line 77
    .line 78
    :cond_1
    :goto_1
    return-void
.end method

.method public final p0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->l:Lcom/auraudio/music/widget/m$k;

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
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->l:Lcom/auraudio/music/widget/m$k;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->l:Lcom/auraudio/music/widget/m$k;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->l:Lcom/auraudio/music/widget/m$k;

    .line 26
    .line 27
    return-void
.end method

.method public q0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/widget/e;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/widget/e;-><init>(Lcom/auraudio/music/widget/m;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public r0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/widget/d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/d;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s0()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/widget/m;->z:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->K()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 10
    .line 11
    invoke-static {v0}, LI2/l;->j(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->R()Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->f:Landroid/widget/TextView;

    .line 26
    .line 27
    const v1, 0x7f13019f

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->g:Landroid/widget/TextView;

    .line 34
    .line 35
    const v1, 0x7f1301dd

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->k:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 42
    .line 43
    const-wide/16 v1, 0x0

    .line 44
    .line 45
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/ArcView;->setProgress(Ljava/lang/Double;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->h:Landroid/widget/ImageButton;

    .line 57
    .line 58
    const v2, 0x7f0804b4

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public t0(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/widget/g;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/widget/g;-><init>(Lcom/auraudio/music/widget/m;Landroid/graphics/Bitmap;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public u0(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/widget/m$d;-><init>(Lcom/auraudio/music/widget/m;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final v0()V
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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    sget-object v2, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_4

    .line 43
    .line 44
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylistName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylistName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_4

    .line 59
    .line 60
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 61
    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 67
    .line 68
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->b:Landroid/content/Context;

    .line 69
    .line 70
    if-nez v0, :cond_2

    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->n:LP6/A;

    .line 74
    .line 75
    if-nez v1, :cond_3

    .line 76
    .line 77
    new-instance v1, LP6/j2;

    .line 78
    .line 79
    invoke-direct {v1, v0}, LP6/j2;-><init>(Landroid/content/Context;)V

    .line 80
    .line 81
    .line 82
    iput-object v1, p0, Lcom/auraudio/music/widget/m;->o:LP6/j2;

    .line 83
    .line 84
    invoke-virtual {v1}, LP6/j2;->o()LP6/A;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->n:LP6/A;

    .line 89
    .line 90
    :cond_3
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->o:LP6/j2;

    .line 91
    .line 92
    invoke-virtual {v0}, LP6/j2;->E()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->n:LP6/A;

    .line 101
    .line 102
    invoke-virtual {v0}, LP6/A;->show()V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->c:Landroid/app/Activity;

    .line 107
    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    const v2, 0x7f1301cb

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_5
    :goto_2
    return-void
.end method

.method public w0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->s:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/widget/m$i;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m$i;-><init>(Lcom/auraudio/music/widget/m;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/widget/m;->s:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/widget/m;->o0()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final x0()V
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

.method public final y0()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/widget/m;->s:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final z0(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.class public Lcom/auraudio/music/ui/view/FloatingPlayBarView;
.super Landroid/widget/LinearLayout;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;,
        Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;,
        Lcom/auraudio/music/ui/view/FloatingPlayBarView$c;
    }
.end annotation


# static fields
.field public static final r:Ljava/lang/String; = "FloatingPlayBarView"


# instance fields
.field public a:Landroid/widget/ImageView;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/ImageButton;

.field public d:Landroid/content/Context;

.field public e:Landroid/view/View;

.field public f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

.field public g:Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;

.field public h:Lcom/bumptech/glide/request/target/c;

.field public i:Lh3/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh3/f<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public j:I

.field public k:I

.field public l:J

.field public m:Z

.field public n:I

.field public o:I

.field public p:I

.field public q:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p2, 0x0

    .line 5
    iput-boolean p2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->m:Z

    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->n:I

    .line 7
    iput p2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->o:I

    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->y()I

    move-result p2

    iput p2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->p:I

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->x()I

    move-result p2

    iput p2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->q:I

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->q()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->c:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Lcom/bumptech/glide/request/target/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->h:Lcom/bumptech/glide/request/target/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->w()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/view/FloatingPlayBarView;Lcom/bumptech/glide/request/target/c;)Lcom/bumptech/glide/request/target/c;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->h:Lcom/bumptech/glide/request/target/c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->a:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/view/FloatingPlayBarView;Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->z(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method private getStatusBarHeight()I
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getTopActivity()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 15
    .line 16
    .line 17
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    return v0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public static synthetic h(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->b:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->t()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lcom/auraudio/music/ui/view/FloatingPlayBarView;IIII)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->C(IIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->v()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 15
    .line 16
    const-class v2, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g:Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g:Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g:Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final C(IIII)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->n:I

    .line 2
    .line 3
    if-ge p2, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    add-int p4, v0, p2

    .line 10
    .line 11
    move p2, v0

    .line 12
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->q:I

    .line 13
    .line 14
    if-le p4, v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    sub-int p2, v0, p2

    .line 21
    .line 22
    iget p4, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->q:I

    .line 23
    .line 24
    :cond_1
    iget v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->o:I

    .line 25
    .line 26
    if-ge p1, v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget p3, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->o:I

    .line 33
    .line 34
    add-int/2addr p3, p1

    .line 35
    move p1, v0

    .line 36
    :cond_2
    iget v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->p:I

    .line 37
    .line 38
    if-le p3, v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    sub-int p1, v0, p1

    .line 45
    .line 46
    iget p3, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->p:I

    .line 47
    .line 48
    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/view/View;->layout(IIII)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public D()V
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
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->r(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->r(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public m()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->B()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x8

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public n(Landroid/content/Context;F)F
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/high16 p1, -0x40800000    # -1.0f

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 15
    .line 16
    mul-float p1, p1, p2

    .line 17
    .line 18
    :goto_0
    return p1
.end method

.method public o()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->u()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;-><init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->D()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a067c

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playOrPause(Z)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->play()Z

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 12

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    float-to-int v0, v0

    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    float-to-int v1, v1

    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-eqz p1, :cond_a

    .line 18
    .line 19
    if-eq p1, v3, :cond_8

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    if-eq p1, v4, :cond_0

    .line 23
    .line 24
    goto/16 :goto_0

    .line 25
    .line 26
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->j:I

    .line 27
    .line 28
    sub-int/2addr v0, p1

    .line 29
    iget p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->k:I

    .line 30
    .line 31
    sub-int/2addr v1, p1

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    :cond_1
    const/4 v2, 0x1

    .line 37
    :cond_2
    iput-boolean v2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->m:Z

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-object v2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 44
    .line 45
    invoke-virtual {v2}, Landroid/view/View;->getX()F

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    float-to-int v2, v2

    .line 50
    iget-object v5, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 51
    .line 52
    invoke-virtual {v5}, Landroid/view/View;->getX()F

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    float-to-int v5, v5

    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    add-int/2addr v5, v6

    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    add-int v7, v2, v0

    .line 67
    .line 68
    add-int v8, p1, v1

    .line 69
    .line 70
    add-int v9, v5, v0

    .line 71
    .line 72
    add-int v10, v6, v1

    .line 73
    .line 74
    iget v11, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->n:I

    .line 75
    .line 76
    if-ge v8, v11, :cond_3

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    add-int v10, v11, v1

    .line 83
    .line 84
    sub-int v1, v11, p1

    .line 85
    .line 86
    move v8, v11

    .line 87
    :cond_3
    iget p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->q:I

    .line 88
    .line 89
    if-le v10, p1, :cond_4

    .line 90
    .line 91
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    sub-int v8, p1, v1

    .line 96
    .line 97
    iget v10, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->q:I

    .line 98
    .line 99
    sub-int v1, v10, v6

    .line 100
    .line 101
    :cond_4
    iget p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->o:I

    .line 102
    .line 103
    if-ge v7, p1, :cond_5

    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iget v6, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->o:I

    .line 110
    .line 111
    add-int v9, v0, v6

    .line 112
    .line 113
    sub-int v0, p1, v2

    .line 114
    .line 115
    move v7, p1

    .line 116
    :cond_5
    iget p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->p:I

    .line 117
    .line 118
    if-le v9, p1, :cond_6

    .line 119
    .line 120
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    sub-int v7, p1, v0

    .line 125
    .line 126
    iget v9, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->p:I

    .line 127
    .line 128
    sub-int v0, v9, v5

    .line 129
    .line 130
    :cond_6
    invoke-virtual {p0, v7, v8, v9, v10}, Landroid/view/View;->layout(IIII)V

    .line 131
    .line 132
    .line 133
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-gt p1, v4, :cond_7

    .line 138
    .line 139
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-le p1, v4, :cond_b

    .line 144
    .line 145
    :cond_7
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->w()V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_8
    iget-boolean p1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->m:Z

    .line 150
    .line 151
    if-nez p1, :cond_9

    .line 152
    .line 153
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 154
    .line 155
    .line 156
    move-result-wide v0

    .line 157
    iget-wide v4, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->l:J

    .line 158
    .line 159
    sub-long/2addr v0, v4

    .line 160
    const-wide/16 v4, 0x12c

    .line 161
    .line 162
    cmp-long p1, v0, v4

    .line 163
    .line 164
    if-gez p1, :cond_9

    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->A()V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_9
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->w()V

    .line 171
    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_a
    iput v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->j:I

    .line 175
    .line 176
    iput v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->k:I

    .line 177
    .line 178
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 179
    .line 180
    .line 181
    move-result-wide v0

    .line 182
    iput-wide v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->l:J

    .line 183
    .line 184
    iput-boolean v2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->m:Z

    .line 185
    .line 186
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->p()V

    .line 187
    .line 188
    .line 189
    :cond_b
    :goto_0
    return v3
.end method

.method public final p()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iput v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->n:I

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->getStatusBarHeight()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iput v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->n:I

    .line 26
    .line 27
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iput v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->o:I

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iput v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->p:I

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->q:I

    .line 44
    .line 45
    return-void
.end method

.method public final q()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f0d0132

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 17
    .line 18
    const v1, 0x7f0a07de

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/ImageView;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->a:Landroid/widget/ImageView;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 30
    .line 31
    const v1, 0x7f0a07e6

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/widget/TextView;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->b:Landroid/widget/TextView;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 43
    .line 44
    const v1, 0x7f0a067c

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/widget/ImageButton;

    .line 52
    .line 53
    iput-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->c:Landroid/widget/ImageButton;

    .line 54
    .line 55
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 59
    .line 60
    if-nez v0, :cond_0

    .line 61
    .line 62
    new-instance v0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;-><init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->f:Lcom/auraudio/music/ui/view/FloatingPlayBarView$d;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 78
    .line 79
    .line 80
    :cond_0
    return-void
.end method

.method public final r(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$a;-><init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lja/B;->subscribe()Loa/c;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public s(Landroid/content/Context;F)F
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/high16 p1, -0x40800000    # -1.0f

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 19
    .line 20
    div-float p1, p2, p1

    .line 21
    .line 22
    :goto_0
    return p1
.end method

.method public final t()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, ""

    .line 8
    .line 9
    const-string v3, "float_position"

    .line 10
    .line 11
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public final u()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g:Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;-><init>(Lcom/auraudio/music/ui/view/FloatingPlayBarView;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g:Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->g:Lcom/auraudio/music/ui/view/FloatingPlayBarView$b;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final v()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->p()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-object v3, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->y()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    iget-object v5, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 33
    .line 34
    const/high16 v6, 0x42480000    # 50.0f

    .line 35
    .line 36
    invoke-virtual {p0, v5, v6}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->n(Landroid/content/Context;F)F

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    float-to-int v5, v5

    .line 41
    sub-int/2addr v4, v5

    .line 42
    sub-int/2addr v4, v2

    .line 43
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->x()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    iget-object v6, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 48
    .line 49
    const/high16 v7, 0x41f00000    # 30.0f

    .line 50
    .line 51
    invoke-virtual {p0, v6, v7}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->n(Landroid/content/Context;F)F

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    float-to-int v6, v6

    .line 56
    sub-int/2addr v5, v6

    .line 57
    sub-int/2addr v5, v3

    .line 58
    add-int/2addr v0, v4

    .line 59
    add-int/2addr v1, v5

    .line 60
    add-int/2addr v2, v4

    .line 61
    add-int/2addr v3, v5

    .line 62
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->C(IIII)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final w()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, ","

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v3, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->e:Landroid/view/View;

    .line 49
    .line 50
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iget-object v2, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 62
    .line 63
    const-string v3, "float_position"

    .line 64
    .line 65
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public x()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 14
    .line 15
    return v0
.end method

.method public y()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 14
    .line 15
    return v0
.end method

.method public final z(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p2}, LP/m;->a(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)LP/l;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->d:Landroid/content/Context;

    .line 12
    .line 13
    const/high16 v1, 0x41200000    # 10.0f

    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/view/FloatingPlayBarView;->n(Landroid/content/Context;F)F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p2, v0}, LP/l;->m(F)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

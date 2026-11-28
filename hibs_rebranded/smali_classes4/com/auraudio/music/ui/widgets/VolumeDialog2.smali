.class public Lcom/auraudio/music/ui/widgets/VolumeDialog2;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/app/Dialog;

.field public c:Landroid/media/AudioManager;

.field public d:I

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:I

.field public k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/ImageView;

.field public n:Landroid/widget/ImageView;

.field public final o:I

.field public p:Landroid/os/Handler;

.field public q:Ljava/lang/String;

.field public r:Landroid/content/DialogInterface$OnDismissListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 25
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 26
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->d:I

    const/4 v0, 0x2

    .line 27
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->e:I

    const/4 v0, 0x3

    .line 28
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->f:I

    const/4 v0, 0x4

    .line 29
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->g:I

    const/4 v0, 0x5

    .line 30
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->h:I

    const/4 v0, 0x6

    .line 31
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i:I

    const/4 v0, 0x7

    .line 32
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->j:I

    const/16 v0, 0x64

    .line 33
    iput v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->o:I

    .line 34
    new-instance v0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 35
    const-string v0, "VolumeState"

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->q:Ljava/lang/String;

    .line 36
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->a:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 13
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x0

    .line 14
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->d:I

    const/4 p2, 0x2

    .line 15
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->e:I

    const/4 p2, 0x3

    .line 16
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->f:I

    const/4 p2, 0x4

    .line 17
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->g:I

    const/4 p2, 0x5

    .line 18
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->h:I

    const/4 p2, 0x6

    .line 19
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i:I

    const/4 p2, 0x7

    .line 20
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->j:I

    const/16 p2, 0x64

    .line 21
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->o:I

    .line 22
    new-instance p2, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 23
    const-string p2, "VolumeState"

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->q:Ljava/lang/String;

    .line 24
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->a:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x0

    .line 2
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->d:I

    const/4 p2, 0x2

    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->e:I

    const/4 p2, 0x3

    .line 4
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->f:I

    const/4 p2, 0x4

    .line 5
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->g:I

    const/4 p2, 0x5

    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->h:I

    const/4 p2, 0x6

    .line 7
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i:I

    const/4 p2, 0x7

    .line 8
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->j:I

    const/16 p2, 0x64

    .line 9
    iput p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->o:I

    .line 10
    new-instance p2, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$h;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 11
    const-string p2, "VolumeState"

    iput-object p2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->q:Ljava/lang/String;

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->a:Landroid/content/Context;

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/VolumeDialog2;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->y(ILandroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->r()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->s()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->l:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/widgets/VolumeDialog2;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->o(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)Landroid/media/AudioManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 2
    .line 3
    return-object p0
.end method

.method private getVolume()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method private getVolumeState()I
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->a:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "VolumeState"

    .line 8
    .line 9
    const/4 v3, -0x1

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->getVolume()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-ne v0, v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, v3}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->q(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    move v3, v0

    .line 28
    :goto_1
    return v3
.end method


# virtual methods
.method public getMaxVolume()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final h()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->getVolumeState()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public i()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->j()Z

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
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    invoke-virtual {v0, v2}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iput v1, v2, Landroid/os/Message;->what:I

    .line 34
    .line 35
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, v2, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 42
    .line 43
    const-wide/16 v3, 0xbb8

    .line 44
    .line 45
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public j()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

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
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public k()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz v0, :cond_1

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
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->s()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->n()V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public l()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->j()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final m(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a0a02

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;

    .line 11
    .line 12
    const v0, 0x7f0a098b

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->l:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a039b

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/ImageView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->n:Landroid/widget/ImageView;

    .line 33
    .line 34
    const v0, 0x7f0a0408

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroid/widget/ImageView;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->m:Landroid/widget/ImageView;

    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->n:Landroid/widget/ImageView;

    .line 46
    .line 47
    new-instance v0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$b;

    .line 48
    .line 49
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$b;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->m:Landroid/widget/ImageView;

    .line 56
    .line 57
    new-instance v0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$c;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$c;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;

    .line 66
    .line 67
    new-instance v0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$d;

    .line 68
    .line 69
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$d;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;

    .line 76
    .line 77
    new-instance v0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$e;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$e;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->setOnDegressChangeListener(Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$a;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;

    .line 86
    .line 87
    new-instance v0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$f;

    .line 88
    .line 89
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$f;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->setOnVolumeChangedListener(Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$c;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;

    .line 96
    .line 97
    new-instance v0, Lcom/auraudio/music/ui/widgets/VolumeDialog2$g;

    .line 98
    .line 99
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$g;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->setOnTouchEventListener(Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView$b;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public n()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->a:Landroid/content/Context;

    .line 6
    .line 7
    const-string v1, "audio"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/media/AudioManager;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 16
    .line 17
    :cond_0
    new-instance v0, Landroid/app/Dialog;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->a:Landroid/content/Context;

    .line 20
    .line 21
    const v2, 0x7f140155

    .line 22
    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/4 v2, 0x0

    .line 38
    iput-object v2, v1, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    .line 39
    .line 40
    const/16 v3, 0x64

    .line 41
    .line 42
    iput v3, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

    .line 48
    .line 49
    const/4 v1, 0x1

    .line 50
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->a:Landroid/content/Context;

    .line 54
    .line 55
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const v1, 0x7f0d00f8

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->m(Landroid/view/View;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

    .line 75
    .line 76
    new-instance v1, Lcom/auraudio/music/ui/widgets/VolumeDialog2$a;

    .line 77
    .line 78
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2$a;-><init>(Lcom/auraudio/music/ui/widgets/VolumeDialog2;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->r:Landroid/content/DialogInterface$OnDismissListener;

    .line 85
    .line 86
    if-eqz v0, :cond_1

    .line 87
    .line 88
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

    .line 89
    .line 90
    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 91
    .line 92
    .line 93
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->b:Landroid/app/Dialog;

    .line 94
    .line 95
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 99
    .line 100
    const/4 v1, 0x7

    .line 101
    const-wide/16 v2, 0x32

    .line 102
    .line 103
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public final o(I)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-gez p1, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/16 v1, 0x64

    .line 7
    .line 8
    if-le p1, v1, :cond_1

    .line 9
    .line 10
    const/16 p1, 0x64

    .line 11
    .line 12
    :cond_1
    :goto_0
    int-to-float p1, p1

    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->getMaxVolume()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    int-to-float v1, v1

    .line 18
    const/high16 v2, 0x42c80000    # 100.0f

    .line 19
    .line 20
    div-float/2addr v2, v1

    .line 21
    div-float/2addr p1, v2

    .line 22
    float-to-int p1, p1

    .line 23
    if-gez p1, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->getMaxVolume()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-le p1, v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->getMaxVolume()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    goto :goto_1

    .line 37
    :cond_3
    move v0, p1

    .line 38
    :goto_1
    return v0
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Handler;->hasMessages(I)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p:Landroid/os/Handler;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 29
    .line 30
    .line 31
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i()V

    .line 32
    .line 33
    .line 34
    :goto_0
    const/4 p1, 0x0

    .line 35
    return p1
.end method

.method public onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final p()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->getVolumeState()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->q(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->setVolume(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->u()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final q(I)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "VolumeState"

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final r()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->getVolumeState()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->getVolume()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->q(I)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->setVolume(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->q(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->setVolume(I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public final s()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->u()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->t()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->r:Landroid/content/DialogInterface$OnDismissListener;

    .line 2
    .line 3
    return-void
.end method

.method public setVolume(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, v1, p1, v2}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public t()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->w(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->l:Landroid/widget/TextView;

    .line 13
    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v3, ""

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k:Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/ui/widgets/VolumeHalfZoomImageView;->x(ZI)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final u()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->h()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x4

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->l:Landroid/widget/TextView;

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->n:Landroid/widget/ImageView;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->l:Landroid/widget/TextView;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->n:Landroid/widget/ImageView;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public v()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x3

    .line 6
    invoke-virtual {v0, v3, v1, v2}, Landroid/media/AudioManager;->adjustStreamVolume(III)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final w(I)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->getMaxVolume()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x42c80000    # 100.0f

    .line 6
    .line 7
    int-to-float v2, v0

    .line 8
    div-float/2addr v1, v2

    .line 9
    int-to-float v2, p1

    .line 10
    mul-float v1, v1, v2

    .line 11
    .line 12
    float-to-int v1, v1

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    const/16 p1, 0x64

    .line 16
    .line 17
    if-eq v1, p1, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x64

    .line 20
    .line 21
    :cond_0
    return v1
.end method

.method public x()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->c:Landroid/media/AudioManager;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x3

    .line 6
    invoke-virtual {v0, v3, v1, v2}, Landroid/media/AudioManager;->adjustStreamVolume(III)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final y(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getAction()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->x()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->t()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return v1

    .line 28
    :cond_1
    const/16 v0, 0x18

    .line 29
    .line 30
    if-ne p1, v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {p2}, Landroid/view/KeyEvent;->getAction()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->k()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->p()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->v()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->t()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/VolumeDialog2;->i()V

    .line 51
    .line 52
    .line 53
    :cond_2
    return v1

    .line 54
    :cond_3
    const/4 p1, 0x0

    .line 55
    return p1
.end method

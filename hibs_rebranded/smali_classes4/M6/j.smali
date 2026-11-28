.class public LM6/j;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnLongClickListener;
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/j$i;,
        LM6/j$j;
    }
.end annotation


# static fields
.field public static final I:Ljava/lang/String; = "audio_vumeter_enabled"

.field public static final K:Ljava/lang/String; = "AudioPlayCoverFragment"


# instance fields
.field public C:I

.field public D:Landroid/view/View$OnClickListener;

.field public E:Lcom/bumptech/glide/request/target/j;

.field public H:Landroid/os/Handler;

.field public a:Landroid/widget/ImageView;

.field public b:Landroid/widget/ImageView;

.field public c:LM6/j$j;

.field public d:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

.field public e:J

.field public f:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public g:Landroid/app/Activity;

.field public h:I

.field public i:Z

.field public j:LI2/b;

.field public k:I

.field public l:I

.field public m:I

.field public n:Lcom/hiby/music/roon/util/RoonOutPutCallBack;

.field public o:Loa/c;

.field public p:Z

.field public q:Landroid/widget/TextView;

.field public r:Landroid/widget/TextView;

.field public s:Landroid/widget/TextView;

.field public t:Landroid/view/View;

.field public u:Ljava/lang/Runnable;

.field public v:Ljava/lang/Runnable;

.field public w:Landroid/view/View;

.field public x:Landroid/graphics/Bitmap;

.field public y:F

.field public z:I


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, LM6/j;->e:J

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, LM6/j;->i:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput v1, p0, LM6/j;->k:I

    .line 13
    .line 14
    const/4 v2, -0x1

    .line 15
    iput v2, p0, LM6/j;->m:I

    .line 16
    .line 17
    new-instance v2, LM6/j$i;

    .line 18
    .line 19
    new-instance v3, Ljava/lang/ref/WeakReference;

    .line 20
    .line 21
    invoke-direct {v3, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v2, v3}, LM6/j$i;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 25
    .line 26
    .line 27
    iput-object v2, p0, LM6/j;->n:Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 28
    .line 29
    iput-boolean v0, p0, LM6/j;->p:Z

    .line 30
    .line 31
    new-instance v0, LM6/j$a;

    .line 32
    .line 33
    invoke-direct {v0, p0}, LM6/j$a;-><init>(LM6/j;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, LM6/j;->u:Ljava/lang/Runnable;

    .line 37
    .line 38
    iput v1, p0, LM6/j;->C:I

    .line 39
    .line 40
    new-instance v0, LM6/h;

    .line 41
    .line 42
    invoke-direct {v0, p0}, LM6/h;-><init>(LM6/j;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, LM6/j;->D:Landroid/view/View$OnClickListener;

    .line 46
    .line 47
    new-instance v0, Landroid/os/Handler;

    .line 48
    .line 49
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, LM6/j;->H:Landroid/os/Handler;

    .line 53
    .line 54
    return-void
.end method

.method public static synthetic A1(LM6/j;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/j;->A2(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private A2(Landroid/graphics/Bitmap;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LM6/j;->l2()Z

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
    const/4 v0, 0x4

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-ne p1, v0, :cond_5

    .line 41
    .line 42
    invoke-virtual {p0}, LM6/j;->c2()Landroid/graphics/Bitmap;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_2
    iget-object v1, p0, LM6/j;->b:Landroid/widget/ImageView;

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 52
    .line 53
    const/4 v2, 0x0

    .line 54
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, LM6/j;->w:Landroid/view/View;

    .line 58
    .line 59
    if-eqz v1, :cond_4

    .line 60
    .line 61
    iget-object v3, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_3

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    const/4 v0, 0x0

    .line 71
    :goto_1
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 72
    .line 73
    .line 74
    :cond_4
    iget-object v0, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 75
    .line 76
    new-instance v1, LM6/j$c;

    .line 77
    .line 78
    invoke-direct {v1, p0, p1}, LM6/j$c;-><init>(LM6/j;Landroid/graphics/Bitmap;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    invoke-direct {p0}, LM6/j;->v2()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 90
    .line 91
    .line 92
    :goto_3
    return-void
.end method

.method public static synthetic B1(LM6/j;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/j;->C2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(LM6/j;Loa/c;)Loa/c;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/j;->o:Loa/c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static D2(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    int-to-float v2, p1

    .line 10
    const/high16 v3, 0x3f800000    # 1.0f

    .line 11
    .line 12
    mul-float v2, v2, v3

    .line 13
    .line 14
    int-to-float v0, v0

    .line 15
    div-float/2addr v2, v0

    .line 16
    int-to-float v0, p2

    .line 17
    mul-float v0, v0, v3

    .line 18
    .line 19
    int-to-float v1, v1

    .line 20
    div-float/2addr v0, v1

    .line 21
    new-instance v1, Landroid/graphics/Matrix;

    .line 22
    .line 23
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 24
    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-virtual {v1, v2, v0, v3, v3}, Landroid/graphics/Matrix;->postScale(FFFF)Z

    .line 28
    .line 29
    .line 30
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 31
    .line 32
    invoke-static {p1, p2, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance p2, Landroid/graphics/Canvas;

    .line 37
    .line 38
    invoke-direct {p2, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Landroid/graphics/Paint;

    .line 42
    .line 43
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, p0, v1, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 47
    .line 48
    .line 49
    return-object p1
.end method

.method public static synthetic E1(LM6/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/j;->U1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(LM6/j;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic G1(LM6/j;Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/j;->n2(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic H1(LM6/j;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M1(LM6/j;ILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/j;->z2(ILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic N1(LM6/j;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/j;->e2(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic O1(LM6/j;)I
    .locals 0

    .line 1
    iget p0, p0, LM6/j;->l:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic P1(LM6/j;Landroid/widget/ImageView;Landroid/graphics/Bitmap;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LM6/j;->y2(Landroid/widget/ImageView;Landroid/graphics/Bitmap;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q1(LM6/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/j;->v2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private S1()V
    .locals 2

    .line 1
    new-instance v0, LM6/j$j;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LM6/j$j;-><init>(LM6/j;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LM6/j;->c:LM6/j$j;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LM6/j;->c:LM6/j$j;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private T1()V
    .locals 2

    .line 1
    new-instance v0, LM6/j$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LM6/j$d;-><init>(LM6/j;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LM6/j;->d:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LM6/j;->d:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private U1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/j;->o:Loa/c;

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
    iget-object v0, p0, LM6/j;->o:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private V1()V
    .locals 4

    .line 1
    const-string v0, "DAP17"

    .line 2
    .line 3
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    long-to-int v1, v0

    .line 16
    iput v1, p0, LM6/j;->z:I

    .line 17
    .line 18
    iget-object v0, p0, LM6/j;->H:Landroid/os/Handler;

    .line 19
    .line 20
    iget-object v1, p0, LM6/j;->u:Ljava/lang/Runnable;

    .line 21
    .line 22
    const-wide/16 v2, 0x3e8

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method private W1()V
    .locals 4

    .line 1
    const-string v0, "DAP17"

    .line 2
    .line 3
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    long-to-int v1, v0

    .line 16
    iget v0, p0, LM6/j;->z:I

    .line 17
    .line 18
    sub-int/2addr v1, v0

    .line 19
    int-to-float v0, v1

    .line 20
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 21
    .line 22
    cmpg-float v1, v0, v1

    .line 23
    .line 24
    if-gez v1, :cond_0

    .line 25
    .line 26
    invoke-direct {p0}, LM6/j;->w2()V

    .line 27
    .line 28
    .line 29
    :cond_0
    const/high16 v1, 0x41a00000    # 20.0f

    .line 30
    .line 31
    cmpl-float v0, v0, v1

    .line 32
    .line 33
    if-lez v0, :cond_2

    .line 34
    .line 35
    iget v0, p0, LM6/j;->C:I

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    add-int/2addr v0, v1

    .line 39
    iput v0, p0, LM6/j;->C:I

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    if-ne v0, v2, :cond_1

    .line 43
    .line 44
    iget-object v0, p0, LM6/j;->H:Landroid/os/Handler;

    .line 45
    .line 46
    iget-object v1, p0, LM6/j;->v:Ljava/lang/Runnable;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0}, LM6/j;->r2()V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    if-ne v0, v1, :cond_2

    .line 56
    .line 57
    new-instance v0, LM6/j$e;

    .line 58
    .line 59
    invoke-direct {v0, p0}, LM6/j$e;-><init>(LM6/j;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, LM6/j;->v:Ljava/lang/Runnable;

    .line 63
    .line 64
    iget-object v1, p0, LM6/j;->H:Landroid/os/Handler;

    .line 65
    .line 66
    const-wide/16 v2, 0x1f4

    .line 67
    .line 68
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 69
    .line 70
    .line 71
    :cond_2
    :goto_0
    return-void
.end method

.method private Z1(Landroid/content/Context;I)I
    .locals 1

    .line 1
    int-to-float p2, p2

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {v0, p2, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    float-to-int p1, p1

    .line 16
    return p1
.end method

.method private b2()I
    .locals 1

    .line 1
    iget v0, p0, LM6/j;->k:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getDeviceWidth(Landroid/content/Context;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, LM6/j;->k:I

    .line 14
    .line 15
    :cond_0
    iget v0, p0, LM6/j;->k:I

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const/16 v0, 0x3e8

    .line 20
    .line 21
    iput v0, p0, LM6/j;->k:I

    .line 22
    .line 23
    :cond_1
    iget v0, p0, LM6/j;->k:I

    .line 24
    .line 25
    return v0
.end method

.method private f2()Lcom/bumptech/glide/request/target/j;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/j;->E:Lcom/bumptech/glide/request/target/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LM6/j$f;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LM6/j$f;-><init>(LM6/j;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LM6/j;->E:Lcom/bumptech/glide/request/target/j;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LM6/j;->E:Lcom/bumptech/glide/request/target/j;

    .line 13
    .line 14
    return-object v0
.end method

.method private i2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 21
    .line 22
    invoke-static {v0}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-class v1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sget-object v1, LO2/c;->e:LO2/c;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, LM6/j$b;

    .line 43
    .line 44
    invoke-direct {v1, p0}, LM6/j$b;-><init>(LM6/j;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, LI2/b;->v0(Lh3/f;)LI2/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, LM6/j;->j:LI2/b;

    .line 52
    .line 53
    :cond_1
    :goto_0
    return-void
.end method

.method private j2()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "ALBUM_COVER_SET"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, LM6/j;->l:I

    .line 17
    .line 18
    return-void
.end method

.method private k2()V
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
    iget-object v1, p0, LM6/j;->n:Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->registerRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private r2()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LM6/j;->C:I

    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const-string v2, "isOpenDAP17CoverShowActivity"

    .line 9
    .line 10
    iget-object v3, p0, LM6/j;->g:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v2, v3, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 19
    .line 20
    new-instance v1, Landroid/content/Intent;

    .line 21
    .line 22
    iget-object v2, p0, LM6/j;->g:Landroid/app/Activity;

    .line 23
    .line 24
    const-class v3, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 25
    .line 26
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method private registerEventBus()V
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

.method public static synthetic s1(LM6/j;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/j;->q2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private s2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/j;->c:LM6/j$j;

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
    iget-object v1, p0, LM6/j;->c:LM6/j$j;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, LM6/j;->c:LM6/j$j;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic t1(LM6/j;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/j;->o2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private t2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/j;->d:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LM6/j;->d:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public static synthetic u1(LM6/j;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/j;->p2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private u2()V
    .locals 0

    .line 1
    return-void
.end method

.method private unregisterEventBus()V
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

.method private updateUI()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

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
    iget-object v0, p0, LM6/j;->H:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v1, LM6/j$g;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LM6/j$g;-><init>(LM6/j;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private v2()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LM6/j;->l2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LM6/j;->g2()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, LM6/j;->b:Landroid/widget/ImageView;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static synthetic w1(LM6/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/j;->r2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private w2()V
    .locals 2

    .line 1
    const-string v0, "DAP17"

    .line 2
    .line 3
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/j;->H:Landroid/os/Handler;

    .line 12
    .line 13
    iget-object v1, p0, LM6/j;->u:Ljava/lang/Runnable;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic x1(LM6/j;I)I
    .locals 0

    .line 1
    iput p1, p0, LM6/j;->C:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic y1(LM6/j;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/j;->f:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z1(LM6/j;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LM6/j;->i:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public B2()V
    .locals 2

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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LM6/i;

    .line 13
    .line 14
    invoke-direct {v1, p0}, LM6/i;-><init>(LM6/j;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final C2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, p1, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LM6/j;->q:Landroid/widget/TextView;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object p1, p0, LM6/j;->r:Landroid/widget/TextView;

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    iget-object p1, p0, LM6/j;->s:Landroid/widget/TextView;

    .line 29
    .line 30
    if-eqz p1, :cond_3

    .line 31
    .line 32
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    :cond_3
    return-void
.end method

.method public X1()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LM6/j;->i:Z

    .line 3
    .line 4
    return-void
.end method

.method public a2()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LM6/j;->i:Z

    .line 3
    .line 4
    return-void
.end method

.method public final c2()Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    iget-object v0, p0, LM6/j;->x:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f080348

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LM6/j;->x:Landroid/graphics/Bitmap;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LM6/j;->x:Landroid/graphics/Bitmap;

    .line 21
    .line 22
    return-object v0
.end method

.method public final e2(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroid/graphics/Canvas;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v3, Landroid/graphics/Rect;

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-direct {v3, v6, v6, v4, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Landroid/graphics/RectF;

    .line 40
    .line 41
    invoke-direct {v4, v3}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0}, LM6/j;->b2()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    div-int/lit8 v5, v5, 0xf

    .line 49
    .line 50
    int-to-float v5, v5

    .line 51
    const/4 v7, 0x1

    .line 52
    invoke-virtual {v2, v7}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v6, v6, v6, v6}, Landroid/graphics/Canvas;->drawARGB(IIII)V

    .line 56
    .line 57
    .line 58
    const/high16 v6, -0x10000

    .line 59
    .line 60
    invoke-virtual {v2, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v4, v5, v5, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 64
    .line 65
    .line 66
    new-instance v4, Landroid/graphics/PorterDuffXfermode;

    .line 67
    .line 68
    sget-object v5, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 69
    .line 70
    invoke-direct {v4, v5}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, p1, v3, v3, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 77
    .line 78
    .line 79
    return-object v0
.end method

.method public final g2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/j;->b:Landroid/widget/ImageView;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LM6/j;->t:Landroid/view/View;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final h2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/j;->t:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final l2()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LM6/j;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 21
    .line 22
    instance-of v0, v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    return v0
.end method

.method public final m2()Z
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
    const/4 v2, 0x1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v3, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 40
    .line 41
    invoke-virtual {v1, v3}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylistName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    :cond_2
    :goto_0
    return v2
.end method

.method public final n2(Landroid/content/Context;)Z
    .locals 1

    .line 1
    iget v0, p0, LM6/j;->l:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public final synthetic o2(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, LM6/j;->g:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of p1, p1, Lcom/auraudio/music/Activity/Main3Activity;

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LM6/j;->m2()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, LM6/j;->g:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v1, 0x7f1301cb

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance p1, Landroid/content/Intent;

    .line 31
    .line 32
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 33
    .line 34
    const-class v1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 35
    .line 36
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Landroid/app/Activity;

    .line 5
    .line 6
    iput-object p1, p0, LM6/j;->g:Landroid/app/Activity;

    .line 7
    .line 8
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, LM6/j;->m:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, LM6/j;->m:I

    .line 8
    .line 9
    invoke-direct {p0}, LM6/j;->s2()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-static {v0}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LI2/l;->n()V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2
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
    iget-object p2, p0, LM6/j;->g:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 p3, 0x0

    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    const p2, 0x7f0d0167

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const p2, 0x7f0d0166

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_2

    .line 37
    .line 38
    const p2, 0x7f0d0165

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p2}, Lcom/auraudio/music/skinloader/a;->I()Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_3

    .line 55
    .line 56
    const p2, 0x7f0d0164

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    const p2, 0x7f0d0163

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    :goto_0
    const p2, 0x7f0a0402

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    check-cast p2, Landroid/widget/ImageView;

    .line 79
    .line 80
    iput-object p2, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 81
    .line 82
    const p2, 0x7f0a0405

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    check-cast p2, Landroid/widget/ImageView;

    .line 90
    .line 91
    iput-object p2, p0, LM6/j;->b:Landroid/widget/ImageView;

    .line 92
    .line 93
    const p2, 0x7f0a0403

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    check-cast p2, Landroid/widget/ImageView;

    .line 101
    .line 102
    const v0, 0x7f0a09e7

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iput-object v0, p0, LM6/j;->t:Landroid/view/View;

    .line 110
    .line 111
    iget-boolean v0, p0, LM6/j;->p:Z

    .line 112
    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    const v0, 0x7f0a090d

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Landroid/widget/TextView;

    .line 123
    .line 124
    iput-object v0, p0, LM6/j;->q:Landroid/widget/TextView;

    .line 125
    .line 126
    const v0, 0x7f0a090c

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Landroid/widget/TextView;

    .line 134
    .line 135
    iput-object v0, p0, LM6/j;->r:Landroid/widget/TextView;

    .line 136
    .line 137
    const v0, 0x7f0a090b

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Landroid/widget/TextView;

    .line 145
    .line 146
    iput-object v0, p0, LM6/j;->s:Landroid/widget/TextView;

    .line 147
    .line 148
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p0, v0}, LM6/j;->C2(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 157
    .line 158
    .line 159
    :cond_4
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Lcom/auraudio/music/skinloader/a;->I()Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_5

    .line 168
    .line 169
    invoke-direct {p0, p3}, LM6/j;->A2(Landroid/graphics/Bitmap;)V

    .line 170
    .line 171
    .line 172
    :cond_5
    invoke-virtual {p0}, LM6/j;->l2()Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-eqz v0, :cond_6

    .line 177
    .line 178
    invoke-virtual {p0}, LM6/j;->g2()V

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_6
    invoke-virtual {p0}, LM6/j;->h2()V

    .line 183
    .line 184
    .line 185
    :goto_1
    invoke-direct {p0}, LM6/j;->registerEventBus()V

    .line 186
    .line 187
    .line 188
    invoke-direct {p0}, LM6/j;->S1()V

    .line 189
    .line 190
    .line 191
    invoke-direct {p0}, LM6/j;->T1()V

    .line 192
    .line 193
    .line 194
    invoke-direct {p0}, LM6/j;->i2()V

    .line 195
    .line 196
    .line 197
    invoke-direct {p0}, LM6/j;->k2()V

    .line 198
    .line 199
    .line 200
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    if-eqz v0, :cond_7

    .line 209
    .line 210
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    sget-object v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 215
    .line 216
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_8

    .line 221
    .line 222
    :cond_7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkSupportSendFileByHB()Z

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    if-eqz v0, :cond_9

    .line 227
    .line 228
    :cond_8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableMatchLyricAndCoverOnline()Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_9

    .line 233
    .line 234
    new-instance v0, Landroid/view/ViewConfiguration;

    .line 235
    .line 236
    invoke-direct {v0}, Landroid/view/ViewConfiguration;-><init>()V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    iput v0, p0, LM6/j;->h:I

    .line 244
    .line 245
    iget-object v0, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 246
    .line 247
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 248
    .line 249
    .line 250
    iget-object v0, p0, LM6/j;->b:Landroid/widget/ImageView;

    .line 251
    .line 252
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 256
    .line 257
    .line 258
    :cond_9
    iget-object p2, p0, LM6/j;->g:Landroid/app/Activity;

    .line 259
    .line 260
    instance-of v0, p2, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 261
    .line 262
    if-eqz v0, :cond_a

    .line 263
    .line 264
    check-cast p2, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 265
    .line 266
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/AudioPlayActivity;->w4()Landroid/view/View;

    .line 267
    .line 268
    .line 269
    move-result-object p3

    .line 270
    goto :goto_2

    .line 271
    :cond_a
    instance-of v0, p2, Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 272
    .line 273
    if-eqz v0, :cond_b

    .line 274
    .line 275
    check-cast p2, Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 276
    .line 277
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->D3()Landroid/view/View;

    .line 278
    .line 279
    .line 280
    move-result-object p3

    .line 281
    :cond_b
    :goto_2
    if-eqz p3, :cond_c

    .line 282
    .line 283
    new-instance p2, LM6/g;

    .line 284
    .line 285
    invoke-direct {p2, p0, p3}, LM6/g;-><init>(LM6/j;Landroid/view/View;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p3, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 289
    .line 290
    .line 291
    :cond_c
    invoke-direct {p0}, LM6/j;->j2()V

    .line 292
    .line 293
    .line 294
    iget-object p2, p0, LM6/j;->g:Landroid/app/Activity;

    .line 295
    .line 296
    invoke-virtual {p0, p2}, LM6/j;->n2(Landroid/content/Context;)Z

    .line 297
    .line 298
    .line 299
    move-result p2

    .line 300
    if-eqz p2, :cond_d

    .line 301
    .line 302
    iget-object p2, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 303
    .line 304
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 305
    .line 306
    .line 307
    move-result-object p2

    .line 308
    check-cast p2, Landroid/widget/RelativeLayout$LayoutParams;

    .line 309
    .line 310
    iget-object p3, p0, LM6/j;->g:Landroid/app/Activity;

    .line 311
    .line 312
    invoke-static {p3}, Lcom/auraudio/music/tools/Util;->getDeviceWidth(Landroid/content/Context;)I

    .line 313
    .line 314
    .line 315
    move-result p3

    .line 316
    div-int/lit8 p3, p3, 0xa

    .line 317
    .line 318
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 319
    .line 320
    const/16 v1, 0x64

    .line 321
    .line 322
    invoke-direct {p0, v0, v1}, LM6/j;->Z1(Landroid/content/Context;I)I

    .line 323
    .line 324
    .line 325
    move-result v0

    .line 326
    const/4 v1, 0x0

    .line 327
    invoke-virtual {p2, v1, v1, v1, v0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 328
    .line 329
    .line 330
    const/16 v0, 0xe

    .line 331
    .line 332
    invoke-virtual {p2, v0}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    .line 333
    .line 334
    .line 335
    iget-object v0, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 336
    .line 337
    invoke-virtual {v0, p3, v1, p3, v1}, Landroid/view/View;->setPadding(IIII)V

    .line 338
    .line 339
    .line 340
    iget-object p3, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 341
    .line 342
    sget-object v0, Landroid/widget/ImageView$ScaleType;->CENTER_INSIDE:Landroid/widget/ImageView$ScaleType;

    .line 343
    .line 344
    invoke-virtual {p3, v0}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 345
    .line 346
    .line 347
    iget-object p3, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 348
    .line 349
    invoke-virtual {p3, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 350
    .line 351
    .line 352
    :cond_d
    return-object p1
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/j;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LM6/j;->s2()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, LM6/j;->t2()V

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
    iget-object v0, p0, LM6/j;->n:Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, LM6/j;->n:Lcom/hiby/music/roon/util/RoonOutPutCallBack;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->unregisterRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget v0, p1, LH4/D;->b:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p1, p1, LH4/D;->a:Ljava/lang/String;

    .line 7
    .line 8
    sget-object v0, LH4/D;->w:Ljava/lang/String;

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, LM6/j;->g:Landroid/app/Activity;

    .line 13
    .line 14
    new-instance v0, LM6/j$h;

    .line 15
    .line 16
    invoke-direct {v0, p0}, LM6/j$h;-><init>(LM6/j;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableMatchLyricAndCoverOnline()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 30
    .line 31
    invoke-direct {v2, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v2}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {v1, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->V3(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return v0
.end method

.method public onResume()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/j;->g:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, LM6/j;->u2()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LM6/j;->updateUI()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LM6/j;->B2()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LM6/j;->w2()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    if-eq v0, p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-direct {p0}, LM6/j;->w2()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iget v0, p0, LM6/j;->y:F

    .line 23
    .line 24
    sub-float/2addr v0, p2

    .line 25
    const/high16 p2, 0x41f00000    # 30.0f

    .line 26
    .line 27
    div-float/2addr v0, p2

    .line 28
    iget p2, p0, LM6/j;->h:I

    .line 29
    .line 30
    int-to-float p2, p2

    .line 31
    cmpl-float p2, v0, p2

    .line 32
    .line 33
    if-lez p2, :cond_2

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableMatchLyricAndCoverOnline()Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-eqz p2, :cond_2

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-eqz p1, :cond_4

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-nez p2, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 62
    .line 63
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->V3(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-direct {p0}, LM6/j;->W1()V

    .line 75
    .line 76
    .line 77
    iget-object p2, p0, LM6/j;->D:Landroid/view/View$OnClickListener;

    .line 78
    .line 79
    if-eqz p2, :cond_4

    .line 80
    .line 81
    invoke-interface {p2, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    iput p1, p0, LM6/j;->y:F

    .line 90
    .line 91
    invoke-direct {p0}, LM6/j;->V1()V

    .line 92
    .line 93
    .line 94
    :cond_4
    :goto_0
    return v1
.end method

.method public final synthetic p2(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, v0, Landroid/widget/RelativeLayout$LayoutParams;->topMargin:I

    .line 14
    .line 15
    iget-object p1, p0, LM6/j;->a:Landroid/widget/ImageView;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final synthetic q2()V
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
    if-nez v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-direct {p0, v0}, LM6/j;->A2(Landroid/graphics/Bitmap;)V

    .line 17
    .line 18
    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    sget-object v3, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->getCurrentCover()Landroid/graphics/Bitmap;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-direct {p0, v0}, LM6/j;->A2(Landroid/graphics/Bitmap;)V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_4

    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_3

    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-static {v1}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, LI2/b;->g0()LI2/b;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-direct {p0}, LM6/j;->b2()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    invoke-direct {p0}, LM6/j;->b2()I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    invoke-virtual {v0, v1, v2}, LI2/b;->x0(II)LI2/b;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-direct {p0}, LM6/j;->f2()Lcom/bumptech/glide/request/target/j;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 120
    .line 121
    .line 122
    :cond_3
    :goto_0
    return-void

    .line 123
    :cond_4
    iget-object v1, p0, LM6/j;->f:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 124
    .line 125
    if-eqz v1, :cond_5

    .line 126
    .line 127
    invoke-virtual {v1}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getMusicId()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-nez v1, :cond_6

    .line 138
    .line 139
    :cond_5
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iput-object v0, p0, LM6/j;->f:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 144
    .line 145
    :cond_6
    :try_start_0
    iget v0, p0, LM6/j;->l:I

    .line 146
    .line 147
    const/4 v1, 0x2

    .line 148
    if-ne v0, v1, :cond_7

    .line 149
    .line 150
    iget-object v0, p0, LM6/j;->j:LI2/b;

    .line 151
    .line 152
    invoke-virtual {v0}, LI2/b;->s0()LI2/b;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iget-object v1, p0, LM6/j;->f:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 157
    .line 158
    invoke-virtual {v0, v1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-direct {p0}, LM6/j;->f2()Lcom/bumptech/glide/request/target/j;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :catchall_0
    move-exception v0

    .line 171
    goto :goto_1

    .line 172
    :cond_7
    iget-object v0, p0, LM6/j;->j:LI2/b;

    .line 173
    .line 174
    invoke-virtual {v0}, LI2/b;->g0()LI2/b;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iget-object v1, p0, LM6/j;->f:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 179
    .line 180
    invoke-virtual {v0, v1}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-direct {p0}, LM6/j;->b2()I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    invoke-direct {p0}, LM6/j;->b2()I

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    invoke-virtual {v0, v1, v2}, LI2/b;->x0(II)LI2/b;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-direct {p0}, LM6/j;->f2()Lcom/bumptech/glide/request/target/j;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 201
    .line 202
    .line 203
    goto :goto_2

    .line 204
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 205
    .line 206
    .line 207
    :goto_2
    return-void
.end method

.method public x2(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/j;->f:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    return-void
.end method

.method public final y2(Landroid/widget/ImageView;Landroid/graphics/Bitmap;I)V
    .locals 15

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    int-to-float v1, v1

    .line 8
    const/high16 v2, 0x3f800000    # 1.0f

    .line 9
    .line 10
    mul-float v1, v1, v2

    .line 11
    .line 12
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    int-to-float v3, v3

    .line 17
    div-float/2addr v1, v3

    .line 18
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    int-to-float v3, v3

    .line 23
    mul-float v3, v3, v2

    .line 24
    .line 25
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    int-to-float v4, v4

    .line 30
    div-float/2addr v3, v4

    .line 31
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    new-instance v10, Landroid/graphics/Matrix;

    .line 36
    .line 37
    invoke-direct {v10}, Landroid/graphics/Matrix;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v10, v4, v4}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 41
    .line 42
    .line 43
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    int-to-float v5, v5

    .line 48
    mul-float v5, v5, v4

    .line 49
    .line 50
    float-to-int v5, v5

    .line 51
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getWidth()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    const/4 v7, 0x2

    .line 56
    const/4 v12, 0x0

    .line 57
    if-ne v5, v6, :cond_0

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    int-to-float v5, v5

    .line 66
    mul-float v5, v5, v4

    .line 67
    .line 68
    float-to-int v4, v5

    .line 69
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getWidth()I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    sub-int/2addr v4, v5

    .line 74
    div-int/2addr v4, v7

    .line 75
    :goto_0
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getWidth()I

    .line 76
    .line 77
    .line 78
    move-result v13

    .line 79
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getHeight()I

    .line 80
    .line 81
    .line 82
    move-result v14

    .line 83
    move/from16 v5, p3

    .line 84
    .line 85
    if-ne v5, v7, :cond_2

    .line 86
    .line 87
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-virtual {v10, v1, v1}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 92
    .line 93
    .line 94
    sget-object v3, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    .line 95
    .line 96
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 97
    .line 98
    .line 99
    cmpg-float v2, v1, v2

    .line 100
    .line 101
    if-gez v2, :cond_1

    .line 102
    .line 103
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    int-to-float v2, v2

    .line 108
    mul-float v2, v2, v1

    .line 109
    .line 110
    float-to-int v2, v2

    .line 111
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    int-to-float v3, v3

    .line 116
    mul-float v3, v3, v1

    .line 117
    .line 118
    float-to-int v1, v3

    .line 119
    move-object/from16 v3, p2

    .line 120
    .line 121
    invoke-static {v3, v2, v1}, LM6/j;->D2(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 126
    .line 127
    .line 128
    goto :goto_2

    .line 129
    :catch_0
    move-exception v0

    .line 130
    goto :goto_1

    .line 131
    :cond_1
    move-object/from16 v3, p2

    .line 132
    .line 133
    invoke-virtual/range {p1 .. p2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_2
    move-object/from16 v3, p2

    .line 138
    .line 139
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    const/4 v11, 0x1

    .line 148
    const/4 v6, 0x0

    .line 149
    const/4 v7, 0x0

    .line 150
    move-object/from16 v5, p2

    .line 151
    .line 152
    invoke-static/range {v5 .. v11}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-static {v1, v4, v12, v13, v14}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_1

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :catch_1
    const-string v0, "AudioPlayCover"

    .line 165
    .line 166
    const-string v1, "updateAdjustBitmap: OutOfMemory"

    .line 167
    .line 168
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 169
    .line 170
    .line 171
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 172
    .line 173
    .line 174
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 175
    .line 176
    .line 177
    goto :goto_2

    .line 178
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 179
    .line 180
    .line 181
    :goto_2
    return-void
.end method

.method public final z2(ILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 10

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    int-to-float v1, p1

    .line 4
    mul-float v1, v1, v0

    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    int-to-float v0, v0

    .line 11
    div-float v0, v1, v0

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    int-to-float v2, v2

    .line 18
    div-float/2addr v1, v2

    .line 19
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    new-instance v6, Landroid/graphics/Matrix;

    .line 24
    .line 25
    invoke-direct {v6}, Landroid/graphics/Matrix;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v6, v0, v0}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    int-to-float v1, v1

    .line 36
    mul-float v1, v1, v0

    .line 37
    .line 38
    float-to-int v1, v1

    .line 39
    const/4 v8, 0x0

    .line 40
    if-ne v1, p1, :cond_0

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    int-to-float v1, v1

    .line 49
    mul-float v1, v1, v0

    .line 50
    .line 51
    float-to-int v0, v1

    .line 52
    sub-int/2addr v0, p1

    .line 53
    div-int/lit8 v0, v0, 0x2

    .line 54
    .line 55
    :goto_0
    const/4 v9, 0x0

    .line 56
    :try_start_0
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    const/4 v7, 0x1

    .line 65
    const/4 v2, 0x0

    .line 66
    const/4 v3, 0x0

    .line 67
    move-object v1, p2

    .line 68
    invoke-static/range {v1 .. v7}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    invoke-static {v9, v0, v8, p1, p1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    .line 73
    .line 74
    .line 75
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_1

    .line 76
    goto :goto_3

    .line 77
    :catch_0
    move-exception p1

    .line 78
    goto :goto_2

    .line 79
    :catch_1
    const-string p1, "AudioPlayCover"

    .line 80
    .line 81
    const-string p2, "updateAdjustBitmap: OutOfMemory"

    .line 82
    .line 83
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 87
    .line 88
    .line 89
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 90
    .line 91
    .line 92
    :goto_1
    move-object p1, v9

    .line 93
    goto :goto_3

    .line 94
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :goto_3
    return-object p1
.end method

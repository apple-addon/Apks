.class public LP6/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/c$d;,
        LP6/c$c;
    }
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/widget/ImageView;

.field public c:I

.field public d:I

.field public e:Landroid/os/Handler;

.field public f:LP6/c$d;

.field public g:Z

.field public h:Landroid/widget/LinearLayout;

.field public i:LP6/c$c;

.field public j:J

.field public k:Landroid/content/Context;

.field public l:Z

.field public m:Landroid/widget/LinearLayout;

.field public n:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    iput v0, p0, LP6/c;->c:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, LP6/c;->d:I

    .line 9
    .line 10
    new-instance v1, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, LP6/c;->e:Landroid/os/Handler;

    .line 16
    .line 17
    iput-boolean v0, p0, LP6/c;->g:Z

    .line 18
    .line 19
    iput-boolean v0, p0, LP6/c;->l:Z

    .line 20
    .line 21
    const v0, 0x7f0d007b

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {p1, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, LP6/c;->a:Landroid/view/View;

    .line 30
    .line 31
    iput-object p1, p0, LP6/c;->k:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {p0, v0}, LP6/c;->k(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public static synthetic a(LP6/c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LP6/c;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(LP6/c;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/c;->k:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(LP6/c;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LP6/c;->j:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic d(LP6/c;)LP6/c$c;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/c;->i:LP6/c$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(LP6/c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LP6/c;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic f(LP6/c;)I
    .locals 0

    .line 1
    iget p0, p0, LP6/c;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic g(LP6/c;)I
    .locals 2

    .line 1
    iget v0, p0, LP6/c;->d:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 4
    .line 5
    iput v1, p0, LP6/c;->d:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic h(LP6/c;)LP6/c$d;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/c;->f:LP6/c$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(LP6/c;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/c;->e:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public j()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/c;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a0071

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageView;

    .line 9
    .line 10
    iput-object v0, p0, LP6/c;->b:Landroid/widget/ImageView;

    .line 11
    .line 12
    const v0, 0x7f0a023b

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/LinearLayout;

    .line 20
    .line 21
    iput-object v0, p0, LP6/c;->m:Landroid/widget/LinearLayout;

    .line 22
    .line 23
    const v0, 0x7f0a023c

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/TextView;

    .line 31
    .line 32
    iput-object v0, p0, LP6/c;->n:Landroid/widget/TextView;

    .line 33
    .line 34
    const v0, 0x7f0a0068

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroid/widget/LinearLayout;

    .line 42
    .line 43
    iput-object p1, p0, LP6/c;->h:Landroid/widget/LinearLayout;

    .line 44
    .line 45
    invoke-virtual {p0}, LP6/c;->m()V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LP6/c;->b:Landroid/widget/ImageView;

    .line 49
    .line 50
    new-instance v0, LP6/c$a;

    .line 51
    .line 52
    invoke-direct {v0, p0}, LP6/c$a;-><init>(LP6/c;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, LP6/c;->h:Landroid/widget/LinearLayout;

    .line 59
    .line 60
    new-instance v0, LP6/c$b;

    .line 61
    .line 62
    invoke-direct {v0, p0}, LP6/c$b;-><init>(LP6/c;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public l()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LP6/c;->l:Z

    .line 3
    .line 4
    iget-object v1, p0, LP6/c;->m:Landroid/widget/LinearLayout;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, LP6/c;->n:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LP6/c;->k:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const v2, 0x7f1301b5

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const/4 v2, 0x1

    .line 34
    new-array v2, v2, [Ljava/lang/Object;

    .line 35
    .line 36
    const-string v3, "2026"

    .line 37
    .line 38
    aput-object v3, v2, v0

    .line 39
    .line 40
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, LP6/c;->n:Landroid/widget/TextView;

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object v1, p0, LP6/c;->a:Landroid/view/View;

    .line 54
    .line 55
    const v2, 0x7f0603d6

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final m()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 2
    .line 3
    iget-object v1, p0, LP6/c;->k:Landroid/content/Context;

    .line 4
    .line 5
    check-cast v1, Landroid/app/Activity;

    .line 6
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

    .line 18
    iget-object v1, p0, LP6/c;->h:Landroid/widget/LinearLayout;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    .line 25
    .line 26
    iget-object v2, p0, LP6/c;->k:Landroid/content/Context;

    .line 27
    .line 28
    const/high16 v3, 0x41400000    # 12.0f

    .line 29
    .line 30
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    add-int/2addr v2, v0

    .line 35
    iget-object v0, p0, LP6/c;->k:Landroid/content/Context;

    .line 36
    .line 37
    invoke-static {v0, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-virtual {v1, v3, v2, v0, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, LP6/c;->h:Landroid/widget/LinearLayout;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public n()V
    .locals 4

    .line 1
    new-instance v0, LP6/c$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/c$d;-><init>(LP6/c;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LP6/c;->f:LP6/c$d;

    .line 7
    .line 8
    iget v0, p0, LP6/c;->c:I

    .line 9
    .line 10
    iput v0, p0, LP6/c;->d:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, LP6/c;->g:Z

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iput-wide v0, p0, LP6/c;->j:J

    .line 20
    .line 21
    iget-object v0, p0, LP6/c;->e:Landroid/os/Handler;

    .line 22
    .line 23
    iget-object v1, p0, LP6/c;->f:LP6/c$d;

    .line 24
    .line 25
    const-wide/16 v2, 0x3e8

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public o(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LP6/c;->l:Z

    .line 3
    .line 4
    iget-object v0, p0, LP6/c;->m:Landroid/widget/LinearLayout;

    .line 5
    .line 6
    const/16 v1, 0x8

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LP6/c;->n:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LP6/c;->b:Landroid/widget/ImageView;

    .line 17
    .line 18
    sget-object v1, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/c;->b:Landroid/widget/ImageView;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, LP6/c;->h:Landroid/widget/LinearLayout;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public p(LP6/c$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/c;->i:LP6/c$c;

    .line 2
    .line 3
    return-void
.end method

.method public q()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/c;->k:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->getFile(Landroid/content/Context;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LP6/c;->k:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal2(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    iput-boolean v1, p0, LP6/c;->l:Z

    .line 19
    .line 20
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, v0}, LP6/c;->o(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catch_0
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {p0}, LP6/c;->r()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, LP6/c;->l()V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method public r()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LP6/c;->g:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LP6/c;->d:I

    .line 6
    .line 7
    iget-object v0, p0, LP6/c;->i:LP6/c$c;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, LP6/c$c;->a()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

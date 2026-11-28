.class public Lm4/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/view/WindowManager;

.field public c:Landroid/view/WindowManager$LayoutParams;

.field public d:I

.field public e:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)Landroid/view/View;
    .locals 3

    .line 1
    new-instance v0, Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->destroyDrawingCache()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {p1, v1}, Landroid/view/View;->setDrawingCacheEnabled(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getDrawingCache()Landroid/graphics/Bitmap;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    .line 30
    .line 31
    const/4 v2, -0x2

    .line 32
    invoke-direct {v1, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-object v0
.end method

.method public b(Landroid/view/View;FFF)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lm4/a;->a(Landroid/view/View;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lm4/a;->a:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "window"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/view/WindowManager;

    .line 18
    .line 19
    iput-object v0, p0, Lm4/a;->b:Landroid/view/WindowManager;

    .line 20
    .line 21
    iget-object v0, p0, Lm4/a;->a:Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lm4/a;->e(Landroid/view/View;)Landroid/view/WindowManager$LayoutParams;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lm4/a;->c:Landroid/view/WindowManager$LayoutParams;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    int-to-float v1, v1

    .line 34
    mul-float v1, v1, p4

    .line 35
    .line 36
    float-to-int v1, v1

    .line 37
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 38
    .line 39
    iget-object v0, p0, Lm4/a;->c:Landroid/view/WindowManager$LayoutParams;

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    int-to-float v1, v1

    .line 46
    mul-float v1, v1, p4

    .line 47
    .line 48
    float-to-int p4, v1

    .line 49
    iput p4, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lm4/a;->d(Landroid/view/View;)[I

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iget-object p4, p0, Lm4/a;->c:Landroid/view/WindowManager$LayoutParams;

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    aget v1, p1, v0

    .line 59
    .line 60
    iput v1, p4, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    aget v2, p1, v1

    .line 64
    .line 65
    iput v2, p4, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 66
    .line 67
    iget-object v2, p0, Lm4/a;->b:Landroid/view/WindowManager;

    .line 68
    .line 69
    iget-object v3, p0, Lm4/a;->a:Landroid/view/View;

    .line 70
    .line 71
    invoke-interface {v2, v3, p4}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 72
    .line 73
    .line 74
    aget p4, p1, v0

    .line 75
    .line 76
    int-to-float p4, p4

    .line 77
    sub-float/2addr p2, p4

    .line 78
    float-to-int p2, p2

    .line 79
    iput p2, p0, Lm4/a;->d:I

    .line 80
    .line 81
    aget p1, p1, v1

    .line 82
    .line 83
    int-to-float p1, p1

    .line 84
    sub-float/2addr p3, p1

    .line 85
    float-to-int p1, p3

    .line 86
    iput p1, p0, Lm4/a;->e:I

    .line 87
    .line 88
    return-void
.end method

.method public c()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lm4/a;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public d(Landroid/view/View;)[I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public final e(Landroid/view/View;)Landroid/view/WindowManager$LayoutParams;
    .locals 1

    .line 1
    new-instance v0, Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, v0, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 14
    .line 15
    const/4 p1, -0x3

    .line 16
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->format:I

    .line 17
    .line 18
    const p1, 0x40320

    .line 19
    .line 20
    .line 21
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 22
    .line 23
    const/16 p1, 0x33

    .line 24
    .line 25
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 26
    .line 27
    return-object v0
.end method

.method public f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm4/a;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, Lm4/a;->b:Landroid/view/WindowManager;

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/content/ContextWrapper;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    instance-of v1, v0, Landroid/app/Activity;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    check-cast v0, Landroid/app/Activity;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, Lm4/a;->b:Landroid/view/WindowManager;

    .line 38
    .line 39
    iget-object v1, p0, Lm4/a;->a:Landroid/view/View;

    .line 40
    .line 41
    invoke-interface {v0, v1}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    :try_start_0
    iget-object v0, p0, Lm4/a;->b:Landroid/view/WindowManager;

    .line 46
    .line 47
    iget-object v1, p0, Lm4/a;->a:Landroid/view/View;

    .line 48
    .line 49
    invoke-interface {v0, v1}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catch_0
    move-exception v0

    .line 54
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    :try_start_1
    iget-object v0, p0, Lm4/a;->b:Landroid/view/WindowManager;

    .line 59
    .line 60
    iget-object v1, p0, Lm4/a;->a:Landroid/view/View;

    .line 61
    .line 62
    invoke-interface {v0, v1}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_1
    move-exception v0

    .line 67
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 68
    .line 69
    .line 70
    :cond_2
    :goto_0
    return-void
.end method

.method public g(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lm4/a;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lm4/a;->c:Landroid/view/WindowManager$LayoutParams;

    .line 6
    .line 7
    iget v2, p0, Lm4/a;->d:I

    .line 8
    .line 9
    sub-int/2addr p1, v2

    .line 10
    iput p1, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 11
    .line 12
    iget p1, p0, Lm4/a;->e:I

    .line 13
    .line 14
    sub-int/2addr p2, p1

    .line 15
    iput p2, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 16
    .line 17
    iget-object p1, p0, Lm4/a;->b:Landroid/view/WindowManager;

    .line 18
    .line 19
    invoke-interface {p1, v0, v1}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public h(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lm4/a;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, Landroid/widget/ImageView;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/widget/ImageView;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

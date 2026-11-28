.class public Lcom/auraudio/music/ui/widgets/RepeatingImageButton;
.super Landroid/widget/ImageButton;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/RepeatingImageButton$b;
    }
.end annotation


# instance fields
.field public a:J

.field public b:I

.field public c:Lcom/auraudio/music/ui/widgets/RepeatingImageButton$b;

.field public d:J

.field public final e:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x1010072

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ImageButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const-wide/16 p1, 0x1f4

    .line 4
    iput-wide p1, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->d:J

    .line 5
    new-instance p1, Lcom/auraudio/music/ui/widgets/RepeatingImageButton$a;

    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/widgets/RepeatingImageButton$a;-><init>(Lcom/auraudio/music/ui/widgets/RepeatingImageButton;)V

    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->e:Ljava/lang/Runnable;

    const/4 p1, 0x1

    .line 6
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 7
    invoke-virtual {p0, p1}, Landroid/view/View;->setLongClickable(Z)V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/RepeatingImageButton;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->c(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/RepeatingImageButton;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->d:J

    .line 2
    .line 3
    return-wide v0
.end method


# virtual methods
.method public final c(Z)V
    .locals 5

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->c:Lcom/auraudio/music/ui/widgets/RepeatingImageButton$b;

    .line 6
    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    iget-wide v3, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->a:J

    .line 10
    .line 11
    sub-long/2addr v0, v3

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, -0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget p1, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->b:I

    .line 17
    .line 18
    add-int/lit8 v3, p1, 0x1

    .line 19
    .line 20
    iput v3, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->b:I

    .line 21
    .line 22
    :goto_0
    invoke-interface {v2, p0, v0, v1, p1}, Lcom/auraudio/music/ui/widgets/RepeatingImageButton$b;->a(Landroid/view/View;JI)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public d(Lcom/auraudio/music/ui/widgets/RepeatingImageButton$b;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->c:Lcom/auraudio/music/ui/widgets/RepeatingImageButton$b;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->d:J

    .line 4
    .line 5
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    const/16 v0, 0x17

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x42

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1, p2}, Landroid/widget/ImageButton;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/widget/ImageButton;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 5

    .line 1
    const/16 v0, 0x17

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x42

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->e:Ljava/lang/Runnable;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    iget-wide v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->a:J

    .line 16
    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    cmp-long v4, v0, v2

    .line 20
    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->c(Z)V

    .line 25
    .line 26
    .line 27
    iput-wide v2, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->a:J

    .line 28
    .line 29
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/widget/ImageButton;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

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
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->e:Ljava/lang/Runnable;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    iget-wide v2, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->a:J

    .line 14
    .line 15
    const-wide/16 v4, 0x0

    .line 16
    .line 17
    cmp-long v0, v2, v4

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->c(Z)V

    .line 22
    .line 23
    .line 24
    iput-wide v4, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->a:J

    .line 25
    .line 26
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/ImageButton;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public performLongClick()Z
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->a:J

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->b:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/RepeatingImageButton;->e:Ljava/lang/Runnable;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0
.end method

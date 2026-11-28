.class public Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->c(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)Landroid/widget/LinearLayout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    int-to-float v0, v0

    .line 12
    invoke-static {p1, v0}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->b(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;F)F

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->a(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v0, 0x0

    .line 22
    cmpl-float p1, p1, v0

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->d(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->a(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)F

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    iget-object v2, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 41
    .line 42
    invoke-static {v2}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->e(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)F

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    mul-float v1, v1, v2

    .line 47
    .line 48
    invoke-static {p1, v1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->b(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;F)F

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->a(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)F

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    const/high16 v1, 0x40000000    # 2.0f

    .line 62
    .line 63
    cmpg-float p1, p1, v1

    .line 64
    .line 65
    if-gtz p1, :cond_0

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 68
    .line 69
    invoke-static {p1, v0}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->b(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;F)F

    .line 70
    .line 71
    .line 72
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 73
    .line 74
    invoke-static {p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->c(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)Landroid/widget/LinearLayout;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iget-object v0, p0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg$a;->a:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;

    .line 79
    .line 80
    invoke-static {v0}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;->a(Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollviewWithTabBg;)F

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    float-to-int v0, v0

    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->scrollTo(II)V

    .line 87
    .line 88
    .line 89
    const-wide/16 v2, 0x3

    .line 90
    .line 91
    invoke-virtual {p0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 92
    .line 93
    .line 94
    :cond_1
    return-void
.end method

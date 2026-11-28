.class public Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "l"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;->b:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    if-eq p1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-object p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;->b:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 18
    .line 19
    iget v2, p2, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->R8:I

    .line 20
    .line 21
    int-to-float v2, v2

    .line 22
    sub-float/2addr p1, v2

    .line 23
    const/high16 v2, 0x41200000    # 10.0f

    .line 24
    .line 25
    cmpl-float p1, p1, v2

    .line 26
    .line 27
    if-lez p1, :cond_2

    .line 28
    .line 29
    invoke-static {p2, v1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->J3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Z)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;->b:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 34
    .line 35
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    float-to-int v2, v2

    .line 40
    iput v2, p1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->R8:I

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;->b:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    float-to-int p2, p2

    .line 49
    iput p2, p1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->ba:I

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;->b:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 52
    .line 53
    iput-boolean v1, p1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Ua:Z

    .line 54
    .line 55
    iget-object p2, p1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->gb:Landroid/os/Handler;

    .line 56
    .line 57
    iget-object p1, p1, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->eb:Ljava/lang/Runnable;

    .line 58
    .line 59
    const-wide/16 v1, 0xfa

    .line 60
    .line 61
    invoke-virtual {p2, p1, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 62
    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;->b:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 65
    .line 66
    const/16 p2, 0x9

    .line 67
    .line 68
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->I3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)I

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$l;->b:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 72
    .line 73
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->J3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Z)Z

    .line 74
    .line 75
    .line 76
    :cond_2
    :goto_0
    return v0
.end method

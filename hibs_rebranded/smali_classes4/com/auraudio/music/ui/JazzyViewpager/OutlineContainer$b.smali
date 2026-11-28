.class public Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 6
    .line 7
    invoke-static {v2}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->a(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    sub-long/2addr v0, v2

    .line 12
    const-wide/16 v2, 0x1f4

    .line 13
    .line 14
    cmp-long v4, v0, v2

    .line 15
    .line 16
    if-ltz v4, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;F)F

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->stop()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 36
    .line 37
    invoke-static {v2}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->c(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)Landroid/view/animation/Interpolator;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    long-to-float v0, v0

    .line 42
    const/high16 v1, 0x43fa0000    # 500.0f

    .line 43
    .line 44
    div-float/2addr v0, v1

    .line 45
    const/high16 v1, 0x3f800000    # 1.0f

    .line 46
    .line 47
    sub-float/2addr v1, v0

    .line 48
    invoke-interface {v3, v1}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-static {v2, v0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->b(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;F)F

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer$b;->a:Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;->d(Lcom/auraudio/music/ui/JazzyViewpager/OutlineContainer;)Ljava/lang/Runnable;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const-wide/16 v2, 0x10

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 69
    .line 70
    .line 71
    return-void
.end method

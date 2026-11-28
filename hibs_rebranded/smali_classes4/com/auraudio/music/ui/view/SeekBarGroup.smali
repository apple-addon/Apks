.class public Lcom/auraudio/music/ui/view/SeekBarGroup;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# instance fields
.field public a:Lcom/auraudio/music/ui/view/SeekBarbackgroundView;

.field public b:Lcom/auraudio/music/ui/view/SeekbarView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/view/SeekBarGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance p2, Lcom/auraudio/music/ui/view/SeekBarbackgroundView;

    invoke-direct {p2, p1}, Lcom/auraudio/music/ui/view/SeekBarbackgroundView;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/view/SeekBarGroup;->a:Lcom/auraudio/music/ui/view/SeekBarbackgroundView;

    .line 5
    new-instance p2, Lcom/auraudio/music/ui/view/SeekbarView;

    invoke-direct {p2, p1}, Lcom/auraudio/music/ui/view/SeekbarView;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lcom/auraudio/music/ui/view/SeekBarGroup;->b:Lcom/auraudio/music/ui/view/SeekbarView;

    .line 6
    const-string p2, "window"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/WindowManager;

    .line 7
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Display;->getWidth()I

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekBarGroup;->b:Lcom/auraudio/music/ui/view/SeekbarView;

    iget-object p2, p0, Lcom/auraudio/music/ui/view/SeekBarGroup;->a:Lcom/auraudio/music/ui/view/SeekBarbackgroundView;

    invoke-virtual {p2}, Lcom/auraudio/music/ui/view/SeekBarbackgroundView;->getBackgruondViewWidth()I

    move-result p2

    iget-object p3, p0, Lcom/auraudio/music/ui/view/SeekBarGroup;->a:Lcom/auraudio/music/ui/view/SeekBarbackgroundView;

    invoke-virtual {p3}, Lcom/auraudio/music/ui/view/SeekBarbackgroundView;->getBackgroundViewHeight()I

    move-result p3

    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/ui/view/SeekbarView;->u(II)V

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekBarGroup;->a:Lcom/auraudio/music/ui/view/SeekBarbackgroundView;

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekBarGroup;->b:Lcom/auraudio/music/ui/view/SeekbarView;

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public getSeekbarView()Lcom/auraudio/music/ui/view/SeekbarView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekBarGroup;->b:Lcom/auraudio/music/ui/view/SeekbarView;

    .line 2
    .line 3
    return-object v0
.end method

.method public setSeekbarSlide(Landroid/widget/ScrollView;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekBarGroup;->b:Lcom/auraudio/music/ui/view/SeekbarView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/view/SeekbarView;->setScrollView(Landroid/widget/ScrollView;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

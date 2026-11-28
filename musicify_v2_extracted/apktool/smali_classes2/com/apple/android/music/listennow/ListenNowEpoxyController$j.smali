.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$j;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->animateLiveBadgingUpdate(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/TextView;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:F


# direct methods
.method public constructor <init>(FLandroid/widget/TextView;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j;->a:Landroid/widget/TextView;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j;->c:F

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j;->a:Landroid/widget/TextView;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j;->b:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1, v1, v0}, Landroid/view/View;->measure(II)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    int-to-float v0, v0

    .line 30
    const/high16 v1, 0x40000000    # 2.0f

    .line 31
    .line 32
    div-float/2addr v0, v1

    .line 33
    invoke-virtual {p1, v0}, Landroid/view/View;->setPivotX(F)V

    .line 34
    .line 35
    .line 36
    iget p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$j;->c:F

    .line 37
    .line 38
    div-float/2addr p0, v1

    .line 39
    invoke-virtual {p1, p0}, Landroid/view/View;->setPivotY(F)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

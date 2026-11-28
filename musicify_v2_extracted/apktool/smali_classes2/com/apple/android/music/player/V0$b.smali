.class public final Lcom/apple/android/music/player/V0$b;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/V0;->N(Landroidx/recyclerview/widget/RecyclerView$D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final synthetic b:Lq8/m9;

.field public final synthetic c:Lcom/apple/android/music/player/V0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/V0;Landroidx/constraintlayout/widget/ConstraintLayout;Lq8/m9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/V0$b;->c:Lcom/apple/android/music/player/V0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/V0$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/V0$b;->b:Lq8/m9;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/V0$b;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleX(F)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleY(F)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/player/V0$b;->b:Lq8/m9;

    .line 15
    .line 16
    iget-object v1, p1, Lq8/m9;->X:Landroid/widget/ImageView;

    .line 17
    .line 18
    iget-object v2, p1, Lq8/m9;->Y:Landroid/widget/ImageView;

    .line 19
    .line 20
    iget-object p1, p1, Lq8/m9;->Z:Landroid/widget/ImageView;

    .line 21
    .line 22
    filled-new-array {v1, v2, p1}, [Landroid/widget/ImageView;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p0, p0, Lcom/apple/android/music/player/V0$b;->c:Lcom/apple/android/music/player/V0;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/player/V0;->W()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    const/4 v1, 0x0

    .line 33
    :goto_0
    const/4 v2, 0x3

    .line 34
    if-ge v1, v2, :cond_0

    .line 35
    .line 36
    aget-object v2, p1, v1

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Landroid/view/View;->setAlpha(F)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v1, v1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-void
.end method

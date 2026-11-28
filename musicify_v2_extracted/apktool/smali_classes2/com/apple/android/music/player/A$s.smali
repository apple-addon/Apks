.class public final Lcom/apple/android/music/player/A$s;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A;->N(Landroidx/recyclerview/widget/RecyclerView$D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final synthetic b:Landroidx/databinding/ViewDataBinding;

.field public final synthetic c:Lcom/apple/android/music/player/A;


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/player/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/A$s;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/A$s;->b:Landroidx/databinding/ViewDataBinding;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/A$s;->c:Lcom/apple/android/music/player/A;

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
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/A$s;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 7
    .line 8
    const/high16 v0, 0x3f800000    # 1.0f

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleX(F)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleY(F)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/apple/android/music/player/A$s;->b:Landroidx/databinding/ViewDataBinding;

    .line 20
    .line 21
    check-cast p1, Lq8/m9;

    .line 22
    .line 23
    iget-object v1, p1, Lq8/m9;->X:Landroid/widget/ImageView;

    .line 24
    .line 25
    iget-object v2, p1, Lq8/m9;->Y:Landroid/widget/ImageView;

    .line 26
    .line 27
    iget-object p1, p1, Lq8/m9;->Z:Landroid/widget/ImageView;

    .line 28
    .line 29
    filled-new-array {v1, v2, p1}, [Landroid/widget/ImageView;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object p0, p0, Lcom/apple/android/music/player/A$s;->c:Lcom/apple/android/music/player/A;

    .line 34
    .line 35
    iget p0, p0, Lcom/apple/android/music/player/A;->I:I

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    :goto_0
    const/4 v2, 0x3

    .line 39
    if-ge v1, v2, :cond_0

    .line 40
    .line 41
    aget-object v2, p1, v1

    .line 42
    .line 43
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v0}, Landroid/view/View;->setAlpha(F)V

    .line 47
    .line 48
    .line 49
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-void
.end method

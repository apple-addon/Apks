.class public final Lcom/apple/android/music/library/fragments/C;
.super Landroidx/databinding/h$a;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/C;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/databinding/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/databinding/h;)V
    .locals 3

    .line 1
    const/16 v0, 0xb6

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    invoke-interface {p2, p0}, Landroidx/databinding/h;->removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/C;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 11
    .line 12
    iget-object p1, p1, Lq8/s8;->g0:Lq8/T0;

    .line 13
    .line 14
    iget p1, p1, Lq8/T0;->d0:F

    .line 15
    .line 16
    new-instance p2, Landroid/util/TypedValue;

    .line 17
    .line 18
    invoke-direct {p2}, Landroid/util/TypedValue;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 22
    .line 23
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const v1, 0x7f0705f7

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-virtual {v0, v1, p2, v2}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2}, Landroid/util/TypedValue;->getFloat()F

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 41
    .line 42
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const v1, 0x7f050016

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    const/high16 v0, -0x40800000    # -1.0f

    .line 58
    .line 59
    mul-float/2addr p2, v0

    .line 60
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 61
    .line 62
    iget-object p0, p0, Lq8/s8;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 63
    .line 64
    mul-float/2addr p1, p2

    .line 65
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 66
    .line 67
    .line 68
    :cond_1
    return-void
.end method

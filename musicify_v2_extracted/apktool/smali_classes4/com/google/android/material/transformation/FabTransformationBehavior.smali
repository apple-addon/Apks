.class public abstract Lcom/google/android/material/transformation/FabTransformationBehavior;
.super Lcom/google/android/material/transformation/ExpandableTransformationBehavior;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/transformation/FabTransformationBehavior$b;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final c:Landroid/graphics/Rect;

.field public final d:Landroid/graphics/RectF;

.field public final e:Landroid/graphics/RectF;

.field public final f:[I

.field public g:F

.field public h:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/transformation/ExpandableTransformationBehavior;-><init>()V

    .line 2
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->c:Landroid/graphics/Rect;

    .line 3
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->d:Landroid/graphics/RectF;

    .line 4
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->e:Landroid/graphics/RectF;

    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [I

    iput-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->f:[I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/transformation/ExpandableTransformationBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 7
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->c:Landroid/graphics/Rect;

    .line 8
    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->d:Landroid/graphics/RectF;

    .line 9
    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->e:Landroid/graphics/RectF;

    const/4 p1, 0x2

    .line 10
    new-array p1, p1, [I

    iput-object p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->f:[I

    return-void
.end method

.method public static C(Lcom/google/android/material/transformation/FabTransformationBehavior$b;LXe/i;F)F
    .locals 6

    .line 1
    iget-wide v0, p1, LXe/i;->a:J

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 4
    .line 5
    const-string v2, "expansion"

    .line 6
    .line 7
    invoke-virtual {p0, v2}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iget-wide v2, p0, LXe/i;->a:J

    .line 12
    .line 13
    iget-wide v4, p0, LXe/i;->b:J

    .line 14
    .line 15
    add-long/2addr v2, v4

    .line 16
    const-wide/16 v4, 0x11

    .line 17
    .line 18
    add-long/2addr v2, v4

    .line 19
    sub-long/2addr v2, v0

    .line 20
    long-to-float p0, v2

    .line 21
    iget-wide v0, p1, LXe/i;->b:J

    .line 22
    .line 23
    long-to-float v0, v0

    .line 24
    div-float/2addr p0, v0

    .line 25
    invoke-virtual {p1}, LXe/i;->b()Landroid/animation/TimeInterpolator;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p1, p0}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    const/4 p1, 0x0

    .line 34
    invoke-static {p2, p1, p0}, LXe/b;->a(FFF)F

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
.end method

.method public static z(FFZLcom/google/android/material/transformation/FabTransformationBehavior$b;)Landroid/util/Pair;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float p0, p0, v0

    .line 3
    .line 4
    if-eqz p0, :cond_4

    .line 5
    .line 6
    cmpl-float p0, p1, v0

    .line 7
    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    cmpg-float p1, p1, v0

    .line 14
    .line 15
    if-ltz p1, :cond_2

    .line 16
    .line 17
    :cond_1
    if-nez p2, :cond_3

    .line 18
    .line 19
    if-lez p0, :cond_3

    .line 20
    .line 21
    :cond_2
    iget-object p0, p3, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 22
    .line 23
    const-string p1, "translationXCurveUpwards"

    .line 24
    .line 25
    invoke-virtual {p0, p1}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    iget-object p1, p3, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 30
    .line 31
    const-string p2, "translationYCurveUpwards"

    .line 32
    .line 33
    invoke-virtual {p1, p2}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    goto :goto_1

    .line 38
    :cond_3
    iget-object p0, p3, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 39
    .line 40
    const-string p1, "translationXCurveDownwards"

    .line 41
    .line 42
    invoke-virtual {p0, p1}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iget-object p1, p3, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 47
    .line 48
    const-string p2, "translationYCurveDownwards"

    .line 49
    .line 50
    invoke-virtual {p1, p2}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    goto :goto_1

    .line 55
    :cond_4
    :goto_0
    iget-object p0, p3, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 56
    .line 57
    const-string p1, "translationXLinear"

    .line 58
    .line 59
    invoke-virtual {p0, p1}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    iget-object p1, p3, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 64
    .line 65
    const-string p2, "translationYLinear"

    .line 66
    .line 67
    invoke-virtual {p1, p2}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    :goto_1
    new-instance p2, Landroid/util/Pair;

    .line 72
    .line 73
    invoke-direct {p2, p0, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-object p2
.end method


# virtual methods
.method public final A(Landroid/view/View;Landroid/view/View;LC4/f;)F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->d:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->e:Landroid/graphics/RectF;

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/transformation/FabTransformationBehavior;->D(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 6
    .line 7
    .line 8
    iget p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->g:F

    .line 9
    .line 10
    iget v2, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->h:F

    .line 11
    .line 12
    invoke-virtual {v0, p1, v2}, Landroid/graphics/RectF;->offset(FF)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2, v1}, Lcom/google/android/material/transformation/FabTransformationBehavior;->D(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/graphics/RectF;->centerX()F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-virtual {v0}, Landroid/graphics/RectF;->centerX()F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    sub-float/2addr p0, p1

    .line 30
    const/4 p1, 0x0

    .line 31
    add-float/2addr p0, p1

    .line 32
    return p0
.end method

.method public final B(Landroid/view/View;Landroid/view/View;LC4/f;)F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->d:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->e:Landroid/graphics/RectF;

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/google/android/material/transformation/FabTransformationBehavior;->D(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 6
    .line 7
    .line 8
    iget p1, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->g:F

    .line 9
    .line 10
    iget v2, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->h:F

    .line 11
    .line 12
    invoke-virtual {v0, p1, v2}, Landroid/graphics/RectF;->offset(FF)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2, v1}, Lcom/google/android/material/transformation/FabTransformationBehavior;->D(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/graphics/RectF;->centerY()F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-virtual {v0}, Landroid/graphics/RectF;->centerY()F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    sub-float/2addr p0, p1

    .line 30
    const/4 p1, 0x0

    .line 31
    add-float/2addr p0, p1

    .line 32
    return p0
.end method

.method public final D(Landroid/view/View;Landroid/graphics/RectF;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {p2, v2, v2, v0, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/material/transformation/FabTransformationBehavior;->f:[I

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Landroid/view/View;->getLocationInWindow([I)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    aget v0, p0, v0

    .line 22
    .line 23
    int-to-float v0, v0

    .line 24
    const/4 v1, 0x1

    .line 25
    aget p0, p0, v1

    .line 26
    .line 27
    int-to-float p0, p0

    .line 28
    invoke-virtual {p2, v0, p0}, Landroid/graphics/RectF;->offsetTo(FF)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    neg-float p0, p0

    .line 36
    float-to-int p0, p0

    .line 37
    int-to-float p0, p0

    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    neg-float p1, p1

    .line 43
    float-to-int p1, p1

    .line 44
    int-to-float p1, p1

    .line 45
    invoke-virtual {p2, p0, p1}, Landroid/graphics/RectF;->offset(FF)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public abstract E(Landroid/content/Context;Z)Lcom/google/android/material/transformation/FabTransformationBehavior$b;
.end method

.method public final g(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/16 p1, 0x8

    .line 6
    .line 7
    if-eq p0, p1, :cond_2

    .line 8
    .line 9
    instance-of p0, p3, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    check-cast p3, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 14
    .line 15
    invoke-virtual {p3}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->getExpandedComponentIdHint()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-ne p0, p1, :cond_1

    .line 26
    .line 27
    :cond_0
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return p0

    .line 31
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string p1, "This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead."

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0
.end method

.method public final h(Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;)V
    .locals 0

    .line 1
    iget p0, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->h:I

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/16 p0, 0x50

    .line 6
    .line 7
    iput p0, p1, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->h:I

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final y(Landroid/view/View;Landroid/view/View;ZZ)Landroid/animation/AnimatorSet;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v6

    .line 15
    invoke-virtual {v0, v6, v3}, Lcom/google/android/material/transformation/FabTransformationBehavior;->E(Landroid/content/Context;Z)Lcom/google/android/material/transformation/FabTransformationBehavior$b;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/view/View;->getTranslationX()F

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    iput v7, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->g:F

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    iput v7, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->h:F

    .line 32
    .line 33
    :cond_0
    new-instance v7, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v8, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    sget-object v9, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 44
    .line 45
    invoke-static {v2}, Lx2/E$d;->d(Landroid/view/View;)F

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    invoke-static {v1}, Lx2/E$d;->d(Landroid/view/View;)F

    .line 50
    .line 51
    .line 52
    move-result v10

    .line 53
    sub-float/2addr v9, v10

    .line 54
    const/4 v10, 0x0

    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    if-nez p4, :cond_1

    .line 58
    .line 59
    neg-float v9, v9

    .line 60
    invoke-virtual {v2, v9}, Landroid/view/View;->setTranslationZ(F)V

    .line 61
    .line 62
    .line 63
    :cond_1
    sget-object v9, Landroid/view/View;->TRANSLATION_Z:Landroid/util/Property;

    .line 64
    .line 65
    new-array v11, v5, [F

    .line 66
    .line 67
    aput v10, v11, v4

    .line 68
    .line 69
    invoke-static {v2, v9, v11}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    sget-object v11, Landroid/view/View;->TRANSLATION_Z:Landroid/util/Property;

    .line 75
    .line 76
    neg-float v9, v9

    .line 77
    new-array v12, v5, [F

    .line 78
    .line 79
    aput v9, v12, v4

    .line 80
    .line 81
    invoke-static {v2, v11, v12}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    :goto_0
    iget-object v11, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 86
    .line 87
    const-string v12, "elevation"

    .line 88
    .line 89
    invoke-virtual {v11, v12}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 90
    .line 91
    .line 92
    move-result-object v11

    .line 93
    invoke-virtual {v11, v9}, LXe/i;->a(Landroid/animation/Animator;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    iget-object v9, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->d:Landroid/graphics/RectF;

    .line 100
    .line 101
    iget-object v11, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->b:LC4/f;

    .line 102
    .line 103
    invoke-virtual {v0, v1, v2, v11}, Lcom/google/android/material/transformation/FabTransformationBehavior;->A(Landroid/view/View;Landroid/view/View;LC4/f;)F

    .line 104
    .line 105
    .line 106
    move-result v11

    .line 107
    iget-object v12, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->b:LC4/f;

    .line 108
    .line 109
    invoke-virtual {v0, v1, v2, v12}, Lcom/google/android/material/transformation/FabTransformationBehavior;->B(Landroid/view/View;Landroid/view/View;LC4/f;)F

    .line 110
    .line 111
    .line 112
    move-result v12

    .line 113
    invoke-static {v11, v12, v3, v6}, Lcom/google/android/material/transformation/FabTransformationBehavior;->z(FFZLcom/google/android/material/transformation/FabTransformationBehavior$b;)Landroid/util/Pair;

    .line 114
    .line 115
    .line 116
    move-result-object v13

    .line 117
    iget-object v14, v13, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v14, LXe/i;

    .line 120
    .line 121
    iget-object v13, v13, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v13, LXe/i;

    .line 124
    .line 125
    iget-object v15, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->e:Landroid/graphics/RectF;

    .line 126
    .line 127
    move/from16 v16, v4

    .line 128
    .line 129
    iget-object v4, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->c:Landroid/graphics/Rect;

    .line 130
    .line 131
    if-eqz v3, :cond_4

    .line 132
    .line 133
    move/from16 v17, v10

    .line 134
    .line 135
    if-nez p4, :cond_3

    .line 136
    .line 137
    neg-float v10, v11

    .line 138
    invoke-virtual {v2, v10}, Landroid/view/View;->setTranslationX(F)V

    .line 139
    .line 140
    .line 141
    neg-float v10, v12

    .line 142
    invoke-virtual {v2, v10}, Landroid/view/View;->setTranslationY(F)V

    .line 143
    .line 144
    .line 145
    :cond_3
    sget-object v10, Landroid/view/View;->TRANSLATION_X:Landroid/util/Property;

    .line 146
    .line 147
    move-object/from16 v18, v8

    .line 148
    .line 149
    new-array v8, v5, [F

    .line 150
    .line 151
    aput v17, v8, v16

    .line 152
    .line 153
    invoke-static {v2, v10, v8}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    sget-object v10, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 158
    .line 159
    move-object/from16 v19, v8

    .line 160
    .line 161
    new-array v8, v5, [F

    .line 162
    .line 163
    aput v17, v8, v16

    .line 164
    .line 165
    invoke-static {v2, v10, v8}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    neg-float v10, v11

    .line 170
    neg-float v11, v12

    .line 171
    invoke-static {v6, v14, v10}, Lcom/google/android/material/transformation/FabTransformationBehavior;->C(Lcom/google/android/material/transformation/FabTransformationBehavior$b;LXe/i;F)F

    .line 172
    .line 173
    .line 174
    move-result v10

    .line 175
    invoke-static {v6, v13, v11}, Lcom/google/android/material/transformation/FabTransformationBehavior;->C(Lcom/google/android/material/transformation/FabTransformationBehavior$b;LXe/i;F)F

    .line 176
    .line 177
    .line 178
    move-result v11

    .line 179
    invoke-virtual {v2, v4}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v9, v4}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, v2, v15}, Lcom/google/android/material/transformation/FabTransformationBehavior;->D(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v15, v10, v11}, Landroid/graphics/RectF;->offset(FF)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v15, v9}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    .line 192
    .line 193
    .line 194
    invoke-virtual {v9, v15}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    .line 195
    .line 196
    .line 197
    move-object v10, v8

    .line 198
    move-object/from16 v8, v19

    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_4
    move-object/from16 v18, v8

    .line 202
    .line 203
    move/from16 v17, v10

    .line 204
    .line 205
    sget-object v8, Landroid/view/View;->TRANSLATION_X:Landroid/util/Property;

    .line 206
    .line 207
    neg-float v10, v11

    .line 208
    new-array v11, v5, [F

    .line 209
    .line 210
    aput v10, v11, v16

    .line 211
    .line 212
    invoke-static {v2, v8, v11}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    sget-object v10, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 217
    .line 218
    neg-float v11, v12

    .line 219
    new-array v12, v5, [F

    .line 220
    .line 221
    aput v11, v12, v16

    .line 222
    .line 223
    invoke-static {v2, v10, v12}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 224
    .line 225
    .line 226
    move-result-object v10

    .line 227
    :goto_1
    invoke-virtual {v14, v8}, LXe/i;->a(Landroid/animation/Animator;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v13, v10}, LXe/i;->a(Landroid/animation/Animator;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    invoke-virtual {v9}, Landroid/graphics/RectF;->width()F

    .line 240
    .line 241
    .line 242
    move-result v8

    .line 243
    invoke-virtual {v9}, Landroid/graphics/RectF;->height()F

    .line 244
    .line 245
    .line 246
    move-result v10

    .line 247
    iget-object v11, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->b:LC4/f;

    .line 248
    .line 249
    invoke-virtual {v0, v1, v2, v11}, Lcom/google/android/material/transformation/FabTransformationBehavior;->A(Landroid/view/View;Landroid/view/View;LC4/f;)F

    .line 250
    .line 251
    .line 252
    move-result v11

    .line 253
    iget-object v12, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->b:LC4/f;

    .line 254
    .line 255
    invoke-virtual {v0, v1, v2, v12}, Lcom/google/android/material/transformation/FabTransformationBehavior;->B(Landroid/view/View;Landroid/view/View;LC4/f;)F

    .line 256
    .line 257
    .line 258
    move-result v12

    .line 259
    invoke-static {v11, v12, v3, v6}, Lcom/google/android/material/transformation/FabTransformationBehavior;->z(FFZLcom/google/android/material/transformation/FabTransformationBehavior$b;)Landroid/util/Pair;

    .line 260
    .line 261
    .line 262
    move-result-object v13

    .line 263
    iget-object v14, v13, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v14, LXe/i;

    .line 266
    .line 267
    iget-object v13, v13, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast v13, LXe/i;

    .line 270
    .line 271
    sget-object v5, Landroid/view/View;->TRANSLATION_X:Landroid/util/Property;

    .line 272
    .line 273
    if-eqz v3, :cond_5

    .line 274
    .line 275
    :goto_2
    move/from16 v19, v11

    .line 276
    .line 277
    move/from16 v20, v12

    .line 278
    .line 279
    const/4 v11, 0x1

    .line 280
    goto :goto_3

    .line 281
    :cond_5
    iget v11, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->g:F

    .line 282
    .line 283
    goto :goto_2

    .line 284
    :goto_3
    new-array v12, v11, [F

    .line 285
    .line 286
    aput v19, v12, v16

    .line 287
    .line 288
    invoke-static {v1, v5, v12}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 289
    .line 290
    .line 291
    move-result-object v5

    .line 292
    sget-object v12, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 293
    .line 294
    if-eqz v3, :cond_6

    .line 295
    .line 296
    goto :goto_4

    .line 297
    :cond_6
    iget v3, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->h:F

    .line 298
    .line 299
    move/from16 v20, v3

    .line 300
    .line 301
    :goto_4
    new-array v3, v11, [F

    .line 302
    .line 303
    aput v20, v3, v16

    .line 304
    .line 305
    invoke-static {v1, v12, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    invoke-virtual {v14, v5}, LXe/i;->a(Landroid/animation/Animator;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v13, v3}, LXe/i;->a(Landroid/animation/Animator;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    instance-of v3, v2, Ljf/e;

    .line 322
    .line 323
    if-eqz v3, :cond_7

    .line 324
    .line 325
    instance-of v5, v1, Landroid/widget/ImageView;

    .line 326
    .line 327
    if-nez v5, :cond_8

    .line 328
    .line 329
    :cond_7
    :goto_5
    move-object/from16 v5, v18

    .line 330
    .line 331
    goto :goto_7

    .line 332
    :cond_8
    move-object v5, v2

    .line 333
    check-cast v5, Ljf/e;

    .line 334
    .line 335
    move-object v11, v1

    .line 336
    check-cast v11, Landroid/widget/ImageView;

    .line 337
    .line 338
    invoke-virtual {v11}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 339
    .line 340
    .line 341
    move-result-object v11

    .line 342
    if-nez v11, :cond_9

    .line 343
    .line 344
    goto :goto_5

    .line 345
    :cond_9
    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 346
    .line 347
    .line 348
    const/16 v12, 0xff

    .line 349
    .line 350
    if-eqz p3, :cond_b

    .line 351
    .line 352
    if-nez p4, :cond_a

    .line 353
    .line 354
    invoke-virtual {v11, v12}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 355
    .line 356
    .line 357
    :cond_a
    sget-object v12, LXe/e;->a:LXe/e;

    .line 358
    .line 359
    filled-new-array/range {v16 .. v16}, [I

    .line 360
    .line 361
    .line 362
    move-result-object v13

    .line 363
    invoke-static {v11, v12, v13}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 364
    .line 365
    .line 366
    move-result-object v12

    .line 367
    goto :goto_6

    .line 368
    :cond_b
    sget-object v13, LXe/e;->a:LXe/e;

    .line 369
    .line 370
    filled-new-array {v12}, [I

    .line 371
    .line 372
    .line 373
    move-result-object v12

    .line 374
    invoke-static {v11, v13, v12}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 375
    .line 376
    .line 377
    move-result-object v12

    .line 378
    :goto_6
    new-instance v13, Lcom/google/android/material/transformation/a;

    .line 379
    .line 380
    invoke-direct {v13, v2}, Lcom/google/android/material/transformation/a;-><init>(Landroid/view/View;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v12, v13}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 384
    .line 385
    .line 386
    iget-object v13, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 387
    .line 388
    const-string v14, "iconFade"

    .line 389
    .line 390
    invoke-virtual {v13, v14}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 391
    .line 392
    .line 393
    move-result-object v13

    .line 394
    invoke-virtual {v13, v12}, LXe/i;->a(Landroid/animation/Animator;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    new-instance v12, Lcom/google/android/material/transformation/b;

    .line 401
    .line 402
    invoke-direct {v12, v5, v11}, Lcom/google/android/material/transformation/b;-><init>(Ljf/e;Landroid/graphics/drawable/Drawable;)V

    .line 403
    .line 404
    .line 405
    move-object/from16 v5, v18

    .line 406
    .line 407
    invoke-virtual {v5, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    :goto_7
    if-nez v3, :cond_c

    .line 411
    .line 412
    move/from16 v18, v3

    .line 413
    .line 414
    goto/16 :goto_b

    .line 415
    .line 416
    :cond_c
    move-object v11, v2

    .line 417
    check-cast v11, Ljf/e;

    .line 418
    .line 419
    iget-object v12, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->b:LC4/f;

    .line 420
    .line 421
    invoke-virtual {v0, v1, v9}, Lcom/google/android/material/transformation/FabTransformationBehavior;->D(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 422
    .line 423
    .line 424
    iget v13, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->g:F

    .line 425
    .line 426
    iget v14, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->h:F

    .line 427
    .line 428
    invoke-virtual {v9, v13, v14}, Landroid/graphics/RectF;->offset(FF)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v0, v2, v15}, Lcom/google/android/material/transformation/FabTransformationBehavior;->D(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v0, v1, v2, v12}, Lcom/google/android/material/transformation/FabTransformationBehavior;->A(Landroid/view/View;Landroid/view/View;LC4/f;)F

    .line 435
    .line 436
    .line 437
    move-result v12

    .line 438
    neg-float v12, v12

    .line 439
    move/from16 v13, v17

    .line 440
    .line 441
    invoke-virtual {v15, v12, v13}, Landroid/graphics/RectF;->offset(FF)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v9}, Landroid/graphics/RectF;->centerX()F

    .line 445
    .line 446
    .line 447
    move-result v12

    .line 448
    iget v13, v15, Landroid/graphics/RectF;->left:F

    .line 449
    .line 450
    sub-float/2addr v12, v13

    .line 451
    iget-object v13, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->b:LC4/f;

    .line 452
    .line 453
    invoke-virtual {v0, v1, v9}, Lcom/google/android/material/transformation/FabTransformationBehavior;->D(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 454
    .line 455
    .line 456
    iget v14, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->g:F

    .line 457
    .line 458
    move/from16 v18, v3

    .line 459
    .line 460
    iget v3, v0, Lcom/google/android/material/transformation/FabTransformationBehavior;->h:F

    .line 461
    .line 462
    invoke-virtual {v9, v14, v3}, Landroid/graphics/RectF;->offset(FF)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v0, v2, v15}, Lcom/google/android/material/transformation/FabTransformationBehavior;->D(Landroid/view/View;Landroid/graphics/RectF;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v0, v1, v2, v13}, Lcom/google/android/material/transformation/FabTransformationBehavior;->B(Landroid/view/View;Landroid/view/View;LC4/f;)F

    .line 469
    .line 470
    .line 471
    move-result v0

    .line 472
    neg-float v0, v0

    .line 473
    const/4 v13, 0x0

    .line 474
    invoke-virtual {v15, v13, v0}, Landroid/graphics/RectF;->offset(FF)V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v9}, Landroid/graphics/RectF;->centerY()F

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    iget v3, v15, Landroid/graphics/RectF;->top:F

    .line 482
    .line 483
    sub-float/2addr v0, v3

    .line 484
    move-object v3, v1

    .line 485
    check-cast v3, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    .line 486
    .line 487
    invoke-virtual {v3}, Landroid/view/View;->isLaidOut()Z

    .line 488
    .line 489
    .line 490
    move-result v9

    .line 491
    if-eqz v9, :cond_d

    .line 492
    .line 493
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 494
    .line 495
    .line 496
    move-result v9

    .line 497
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 498
    .line 499
    .line 500
    move-result v13

    .line 501
    move/from16 v14, v16

    .line 502
    .line 503
    invoke-virtual {v4, v14, v14, v9, v13}, Landroid/graphics/Rect;->set(IIII)V

    .line 504
    .line 505
    .line 506
    invoke-virtual {v3, v4}, Lcom/google/android/material/floatingactionbutton/FloatingActionButton;->k(Landroid/graphics/Rect;)V

    .line 507
    .line 508
    .line 509
    :cond_d
    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    .line 510
    .line 511
    .line 512
    move-result v3

    .line 513
    int-to-float v3, v3

    .line 514
    const/high16 v4, 0x40000000    # 2.0f

    .line 515
    .line 516
    div-float/2addr v3, v4

    .line 517
    iget-object v4, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 518
    .line 519
    const-string v9, "expansion"

    .line 520
    .line 521
    invoke-virtual {v4, v9}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 522
    .line 523
    .line 524
    move-result-object v4

    .line 525
    const-wide/16 v13, 0x0

    .line 526
    .line 527
    if-eqz p3, :cond_11

    .line 528
    .line 529
    if-nez p4, :cond_e

    .line 530
    .line 531
    new-instance v9, Ljf/e$d;

    .line 532
    .line 533
    invoke-direct {v9, v12, v0, v3}, Ljf/e$d;-><init>(FFF)V

    .line 534
    .line 535
    .line 536
    invoke-interface {v11, v9}, Ljf/e;->setRevealInfo(Ljf/e$d;)V

    .line 537
    .line 538
    .line 539
    :cond_e
    if-eqz p4, :cond_f

    .line 540
    .line 541
    invoke-interface {v11}, Ljf/e;->getRevealInfo()Ljf/e$d;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    iget v3, v3, Ljf/e$d;->c:F

    .line 546
    .line 547
    :cond_f
    invoke-static {v12, v0, v8, v10}, Lla/f0;->q(FFFF)F

    .line 548
    .line 549
    .line 550
    move-result v8

    .line 551
    invoke-static {v11, v12, v0, v8}, Ljf/b;->a(Ljf/e;FFF)Landroid/animation/AnimatorSet;

    .line 552
    .line 553
    .line 554
    move-result-object v8

    .line 555
    new-instance v9, Lcom/google/android/material/transformation/c;

    .line 556
    .line 557
    invoke-direct {v9, v11}, Lcom/google/android/material/transformation/c;-><init>(Ljf/e;)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v8, v9}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 561
    .line 562
    .line 563
    iget-wide v9, v4, LXe/i;->a:J

    .line 564
    .line 565
    float-to-int v12, v12

    .line 566
    float-to-int v0, v0

    .line 567
    cmp-long v15, v9, v13

    .line 568
    .line 569
    if-lez v15, :cond_10

    .line 570
    .line 571
    invoke-static {v2, v12, v0, v3, v3}, Landroid/view/ViewAnimationUtils;->createCircularReveal(Landroid/view/View;IIFF)Landroid/animation/Animator;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    invoke-virtual {v0, v13, v14}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v0, v9, v10}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    .line 579
    .line 580
    .line 581
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    :cond_10
    move-object v15, v11

    .line 585
    goto/16 :goto_a

    .line 586
    .line 587
    :cond_11
    invoke-interface {v11}, Ljf/e;->getRevealInfo()Ljf/e$d;

    .line 588
    .line 589
    .line 590
    move-result-object v8

    .line 591
    iget v8, v8, Ljf/e$d;->c:F

    .line 592
    .line 593
    invoke-static {v11, v12, v0, v3}, Ljf/b;->a(Ljf/e;FFF)Landroid/animation/AnimatorSet;

    .line 594
    .line 595
    .line 596
    move-result-object v9

    .line 597
    move-wide/from16 v20, v13

    .line 598
    .line 599
    iget-wide v13, v4, LXe/i;->a:J

    .line 600
    .line 601
    float-to-int v10, v12

    .line 602
    float-to-int v0, v0

    .line 603
    cmp-long v12, v13, v20

    .line 604
    .line 605
    if-lez v12, :cond_12

    .line 606
    .line 607
    invoke-static {v2, v10, v0, v8, v8}, Landroid/view/ViewAnimationUtils;->createCircularReveal(Landroid/view/View;IIFF)Landroid/animation/Animator;

    .line 608
    .line 609
    .line 610
    move-result-object v8

    .line 611
    move-object v15, v11

    .line 612
    move-wide/from16 v11, v20

    .line 613
    .line 614
    invoke-virtual {v8, v11, v12}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 615
    .line 616
    .line 617
    invoke-virtual {v8, v13, v14}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    .line 618
    .line 619
    .line 620
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    goto :goto_8

    .line 624
    :cond_12
    move-object v15, v11

    .line 625
    move-wide/from16 v11, v20

    .line 626
    .line 627
    :goto_8
    iget-object v8, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 628
    .line 629
    iget-object v8, v8, LXe/h;->a:LF/b0;

    .line 630
    .line 631
    iget v13, v8, LF/b0;->c:I

    .line 632
    .line 633
    const/4 v14, 0x0

    .line 634
    :goto_9
    if-ge v14, v13, :cond_13

    .line 635
    .line 636
    invoke-virtual {v8, v14}, LF/b0;->l(I)Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v20

    .line 640
    move-object/from16 v21, v8

    .line 641
    .line 642
    move-object/from16 v8, v20

    .line 643
    .line 644
    check-cast v8, LXe/i;

    .line 645
    .line 646
    move/from16 v20, v13

    .line 647
    .line 648
    move/from16 p0, v14

    .line 649
    .line 650
    iget-wide v13, v8, LXe/i;->a:J

    .line 651
    .line 652
    move-object/from16 v22, v9

    .line 653
    .line 654
    iget-wide v8, v8, LXe/i;->b:J

    .line 655
    .line 656
    add-long/2addr v13, v8

    .line 657
    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->max(JJ)J

    .line 658
    .line 659
    .line 660
    move-result-wide v11

    .line 661
    const/16 v19, 0x1

    .line 662
    .line 663
    add-int/lit8 v14, p0, 0x1

    .line 664
    .line 665
    move/from16 v13, v20

    .line 666
    .line 667
    move-object/from16 v8, v21

    .line 668
    .line 669
    move-object/from16 v9, v22

    .line 670
    .line 671
    goto :goto_9

    .line 672
    :cond_13
    move-object/from16 v22, v9

    .line 673
    .line 674
    iget-wide v8, v4, LXe/i;->a:J

    .line 675
    .line 676
    iget-wide v13, v4, LXe/i;->b:J

    .line 677
    .line 678
    add-long/2addr v8, v13

    .line 679
    cmp-long v13, v8, v11

    .line 680
    .line 681
    if-gez v13, :cond_14

    .line 682
    .line 683
    invoke-static {v2, v10, v0, v3, v3}, Landroid/view/ViewAnimationUtils;->createCircularReveal(Landroid/view/View;IIFF)Landroid/animation/Animator;

    .line 684
    .line 685
    .line 686
    move-result-object v0

    .line 687
    invoke-virtual {v0, v8, v9}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 688
    .line 689
    .line 690
    sub-long/2addr v11, v8

    .line 691
    invoke-virtual {v0, v11, v12}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    .line 692
    .line 693
    .line 694
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 695
    .line 696
    .line 697
    :cond_14
    move-object/from16 v8, v22

    .line 698
    .line 699
    :goto_a
    invoke-virtual {v4, v8}, LXe/i;->a(Landroid/animation/Animator;)V

    .line 700
    .line 701
    .line 702
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 703
    .line 704
    .line 705
    new-instance v0, Ljf/a;

    .line 706
    .line 707
    invoke-direct {v0, v15}, Ljf/a;-><init>(Ljf/e;)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 711
    .line 712
    .line 713
    :goto_b
    if-nez v18, :cond_15

    .line 714
    .line 715
    goto :goto_e

    .line 716
    :cond_15
    move-object v0, v2

    .line 717
    check-cast v0, Ljf/e;

    .line 718
    .line 719
    sget-object v3, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 720
    .line 721
    invoke-static {v1}, Lx2/E$d;->b(Landroid/view/View;)Landroid/content/res/ColorStateList;

    .line 722
    .line 723
    .line 724
    move-result-object v3

    .line 725
    if-eqz v3, :cond_16

    .line 726
    .line 727
    invoke-virtual {v1}, Landroid/view/View;->getDrawableState()[I

    .line 728
    .line 729
    .line 730
    move-result-object v4

    .line 731
    invoke-virtual {v3}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 732
    .line 733
    .line 734
    move-result v8

    .line 735
    invoke-virtual {v3, v4, v8}, Landroid/content/res/ColorStateList;->getColorForState([II)I

    .line 736
    .line 737
    .line 738
    move-result v3

    .line 739
    goto :goto_c

    .line 740
    :cond_16
    const/4 v3, 0x0

    .line 741
    :goto_c
    const v4, 0xffffff

    .line 742
    .line 743
    .line 744
    and-int/2addr v4, v3

    .line 745
    if-eqz p3, :cond_18

    .line 746
    .line 747
    if-nez p4, :cond_17

    .line 748
    .line 749
    invoke-interface {v0, v3}, Ljf/e;->setCircularRevealScrimColor(I)V

    .line 750
    .line 751
    .line 752
    :cond_17
    sget-object v3, Ljf/e$c;->a:Ljf/e$c;

    .line 753
    .line 754
    filled-new-array {v4}, [I

    .line 755
    .line 756
    .line 757
    move-result-object v4

    .line 758
    invoke-static {v0, v3, v4}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    goto :goto_d

    .line 763
    :cond_18
    sget-object v4, Ljf/e$c;->a:Ljf/e$c;

    .line 764
    .line 765
    filled-new-array {v3}, [I

    .line 766
    .line 767
    .line 768
    move-result-object v3

    .line 769
    invoke-static {v0, v4, v3}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    :goto_d
    sget-object v3, LXe/c;->a:LXe/c;

    .line 774
    .line 775
    invoke-virtual {v0, v3}, Landroid/animation/ValueAnimator;->setEvaluator(Landroid/animation/TypeEvaluator;)V

    .line 776
    .line 777
    .line 778
    iget-object v3, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 779
    .line 780
    const-string v4, "color"

    .line 781
    .line 782
    invoke-virtual {v3, v4}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 783
    .line 784
    .line 785
    move-result-object v3

    .line 786
    invoke-virtual {v3, v0}, LXe/i;->a(Landroid/animation/Animator;)V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    :goto_e
    instance-of v0, v2, Landroid/view/ViewGroup;

    .line 793
    .line 794
    if-nez v0, :cond_19

    .line 795
    .line 796
    goto :goto_11

    .line 797
    :cond_19
    instance-of v0, v2, Ljf/e;

    .line 798
    .line 799
    const v0, 0x7f0a0805

    .line 800
    .line 801
    .line 802
    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 803
    .line 804
    .line 805
    move-result-object v0

    .line 806
    const/4 v3, 0x0

    .line 807
    if-eqz v0, :cond_1a

    .line 808
    .line 809
    instance-of v4, v0, Landroid/view/ViewGroup;

    .line 810
    .line 811
    if-eqz v4, :cond_1d

    .line 812
    .line 813
    move-object v3, v0

    .line 814
    check-cast v3, Landroid/view/ViewGroup;

    .line 815
    .line 816
    goto :goto_10

    .line 817
    :cond_1a
    instance-of v0, v2, LJf/c;

    .line 818
    .line 819
    if-nez v0, :cond_1c

    .line 820
    .line 821
    instance-of v0, v2, LJf/b;

    .line 822
    .line 823
    if-eqz v0, :cond_1b

    .line 824
    .line 825
    goto :goto_f

    .line 826
    :cond_1b
    move-object v3, v2

    .line 827
    check-cast v3, Landroid/view/ViewGroup;

    .line 828
    .line 829
    goto :goto_10

    .line 830
    :cond_1c
    :goto_f
    move-object v0, v2

    .line 831
    check-cast v0, Landroid/view/ViewGroup;

    .line 832
    .line 833
    const/4 v14, 0x0

    .line 834
    invoke-virtual {v0, v14}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    instance-of v4, v0, Landroid/view/ViewGroup;

    .line 839
    .line 840
    if-eqz v4, :cond_1d

    .line 841
    .line 842
    move-object v3, v0

    .line 843
    check-cast v3, Landroid/view/ViewGroup;

    .line 844
    .line 845
    :cond_1d
    :goto_10
    if-nez v3, :cond_1e

    .line 846
    .line 847
    :goto_11
    const/16 v16, 0x0

    .line 848
    .line 849
    goto :goto_13

    .line 850
    :cond_1e
    if-eqz p3, :cond_20

    .line 851
    .line 852
    if-nez p4, :cond_1f

    .line 853
    .line 854
    sget-object v0, LXe/d;->a:LXe/d;

    .line 855
    .line 856
    const/16 v17, 0x0

    .line 857
    .line 858
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 859
    .line 860
    .line 861
    move-result-object v4

    .line 862
    invoke-virtual {v0, v3, v4}, LXe/d;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 863
    .line 864
    .line 865
    :cond_1f
    sget-object v0, LXe/d;->a:LXe/d;

    .line 866
    .line 867
    const/4 v11, 0x1

    .line 868
    new-array v4, v11, [F

    .line 869
    .line 870
    const/high16 v8, 0x3f800000    # 1.0f

    .line 871
    .line 872
    const/16 v16, 0x0

    .line 873
    .line 874
    aput v8, v4, v16

    .line 875
    .line 876
    invoke-static {v3, v0, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 877
    .line 878
    .line 879
    move-result-object v0

    .line 880
    goto :goto_12

    .line 881
    :cond_20
    const/4 v11, 0x1

    .line 882
    const/16 v16, 0x0

    .line 883
    .line 884
    sget-object v0, LXe/d;->a:LXe/d;

    .line 885
    .line 886
    new-array v4, v11, [F

    .line 887
    .line 888
    const/16 v17, 0x0

    .line 889
    .line 890
    aput v17, v4, v16

    .line 891
    .line 892
    invoke-static {v3, v0, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 893
    .line 894
    .line 895
    move-result-object v0

    .line 896
    :goto_12
    iget-object v3, v6, Lcom/google/android/material/transformation/FabTransformationBehavior$b;->a:LXe/h;

    .line 897
    .line 898
    const-string v4, "contentFade"

    .line 899
    .line 900
    invoke-virtual {v3, v4}, LXe/h;->f(Ljava/lang/String;)LXe/i;

    .line 901
    .line 902
    .line 903
    move-result-object v3

    .line 904
    invoke-virtual {v3, v0}, LXe/i;->a(Landroid/animation/Animator;)V

    .line 905
    .line 906
    .line 907
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 908
    .line 909
    .line 910
    :goto_13
    new-instance v0, Landroid/animation/AnimatorSet;

    .line 911
    .line 912
    invoke-direct {v0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 913
    .line 914
    .line 915
    invoke-static {v0, v7}, LN5/b0;->i(Landroid/animation/AnimatorSet;Ljava/util/ArrayList;)V

    .line 916
    .line 917
    .line 918
    new-instance v3, Lcom/google/android/material/transformation/FabTransformationBehavior$a;

    .line 919
    .line 920
    move/from16 v4, p3

    .line 921
    .line 922
    invoke-direct {v3, v2, v1, v4}, Lcom/google/android/material/transformation/FabTransformationBehavior$a;-><init>(Landroid/view/View;Landroid/view/View;Z)V

    .line 923
    .line 924
    .line 925
    invoke-virtual {v0, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 926
    .line 927
    .line 928
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 929
    .line 930
    .line 931
    move-result v1

    .line 932
    move/from16 v4, v16

    .line 933
    .line 934
    :goto_14
    if-ge v4, v1, :cond_21

    .line 935
    .line 936
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 937
    .line 938
    .line 939
    move-result-object v2

    .line 940
    check-cast v2, Landroid/animation/Animator$AnimatorListener;

    .line 941
    .line 942
    invoke-virtual {v0, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 943
    .line 944
    .line 945
    const/16 v19, 0x1

    .line 946
    .line 947
    add-int/lit8 v4, v4, 0x1

    .line 948
    .line 949
    goto :goto_14

    .line 950
    :cond_21
    return-object v0
.end method

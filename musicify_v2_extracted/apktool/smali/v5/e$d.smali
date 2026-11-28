.class public final Lv5/e$d;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv5/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public a:Z

.field public final b:Landroid/graphics/Matrix;

.field public final c:Z

.field public final d:Z

.field public final e:Landroid/view/View;

.field public final f:Lv5/e$f;

.field public final g:Lv5/e$e;

.field public final h:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Landroid/view/View;Lv5/e$f;Lv5/e$e;Landroid/graphics/Matrix;ZZ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Matrix;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lv5/e$d;->b:Landroid/graphics/Matrix;

    .line 10
    .line 11
    iput-boolean p5, p0, Lv5/e$d;->c:Z

    .line 12
    .line 13
    iput-boolean p6, p0, Lv5/e$d;->d:Z

    .line 14
    .line 15
    iput-object p1, p0, Lv5/e$d;->e:Landroid/view/View;

    .line 16
    .line 17
    iput-object p2, p0, Lv5/e$d;->f:Lv5/e$f;

    .line 18
    .line 19
    iput-object p3, p0, Lv5/e$d;->g:Lv5/e$e;

    .line 20
    .line 21
    iput-object p4, p0, Lv5/e$d;->h:Landroid/graphics/Matrix;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lv5/e$d;->a:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 4

    .line 1
    iget-boolean p1, p0, Lv5/e$d;->a:Z

    .line 2
    .line 3
    iget-object v0, p0, Lv5/e$d;->f:Lv5/e$f;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, Lv5/e$d;->e:Landroid/view/View;

    .line 7
    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    iget-boolean p1, p0, Lv5/e$d;->c:Z

    .line 11
    .line 12
    const v3, 0x7f0a0b20

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-boolean p1, p0, Lv5/e$d;->d:Z

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lv5/e$d;->b:Landroid/graphics/Matrix;

    .line 22
    .line 23
    iget-object p0, p0, Lv5/e$d;->h:Landroid/graphics/Matrix;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    sget-object p0, Lv5/e;->h0:[Ljava/lang/String;

    .line 35
    .line 36
    iget p0, v0, Lv5/e$f;->a:F

    .line 37
    .line 38
    invoke-virtual {v2, p0}, Landroid/view/View;->setTranslationX(F)V

    .line 39
    .line 40
    .line 41
    iget p0, v0, Lv5/e$f;->b:F

    .line 42
    .line 43
    invoke-virtual {v2, p0}, Landroid/view/View;->setTranslationY(F)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 47
    .line 48
    iget p0, v0, Lv5/e$f;->c:F

    .line 49
    .line 50
    invoke-static {v2, p0}, Lx2/E$d;->o(Landroid/view/View;F)V

    .line 51
    .line 52
    .line 53
    iget p0, v0, Lv5/e$f;->d:F

    .line 54
    .line 55
    invoke-virtual {v2, p0}, Landroid/view/View;->setScaleX(F)V

    .line 56
    .line 57
    .line 58
    iget p0, v0, Lv5/e$f;->e:F

    .line 59
    .line 60
    invoke-virtual {v2, p0}, Landroid/view/View;->setScaleY(F)V

    .line 61
    .line 62
    .line 63
    iget p0, v0, Lv5/e$f;->f:F

    .line 64
    .line 65
    invoke-virtual {v2, p0}, Landroid/view/View;->setRotationX(F)V

    .line 66
    .line 67
    .line 68
    iget p0, v0, Lv5/e$f;->g:F

    .line 69
    .line 70
    invoke-virtual {v2, p0}, Landroid/view/View;->setRotationY(F)V

    .line 71
    .line 72
    .line 73
    iget p0, v0, Lv5/e$f;->h:F

    .line 74
    .line 75
    invoke-virtual {v2, p0}, Landroid/view/View;->setRotation(F)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    invoke-virtual {v2, v3, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const p0, 0x7f0a08a3

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, p0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    :goto_0
    sget-object p0, Lv5/x;->a:Lv5/x$a;

    .line 89
    .line 90
    invoke-virtual {v2, v1}, Landroid/view/View;->setAnimationMatrix(Landroid/graphics/Matrix;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    sget-object p0, Lv5/e;->h0:[Ljava/lang/String;

    .line 97
    .line 98
    iget p0, v0, Lv5/e$f;->a:F

    .line 99
    .line 100
    invoke-virtual {v2, p0}, Landroid/view/View;->setTranslationX(F)V

    .line 101
    .line 102
    .line 103
    iget p0, v0, Lv5/e$f;->b:F

    .line 104
    .line 105
    invoke-virtual {v2, p0}, Landroid/view/View;->setTranslationY(F)V

    .line 106
    .line 107
    .line 108
    sget-object p0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 109
    .line 110
    iget p0, v0, Lv5/e$f;->c:F

    .line 111
    .line 112
    invoke-static {v2, p0}, Lx2/E$d;->o(Landroid/view/View;F)V

    .line 113
    .line 114
    .line 115
    iget p0, v0, Lv5/e$f;->d:F

    .line 116
    .line 117
    invoke-virtual {v2, p0}, Landroid/view/View;->setScaleX(F)V

    .line 118
    .line 119
    .line 120
    iget p0, v0, Lv5/e$f;->e:F

    .line 121
    .line 122
    invoke-virtual {v2, p0}, Landroid/view/View;->setScaleY(F)V

    .line 123
    .line 124
    .line 125
    iget p0, v0, Lv5/e$f;->f:F

    .line 126
    .line 127
    invoke-virtual {v2, p0}, Landroid/view/View;->setRotationX(F)V

    .line 128
    .line 129
    .line 130
    iget p0, v0, Lv5/e$f;->g:F

    .line 131
    .line 132
    invoke-virtual {v2, p0}, Landroid/view/View;->setRotationY(F)V

    .line 133
    .line 134
    .line 135
    iget p0, v0, Lv5/e$f;->h:F

    .line 136
    .line 137
    invoke-virtual {v2, p0}, Landroid/view/View;->setRotation(F)V

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method public final onAnimationPause(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lv5/e$d;->g:Lv5/e$e;

    .line 2
    .line 3
    iget-object p1, p1, Lv5/e$e;->a:Landroid/graphics/Matrix;

    .line 4
    .line 5
    iget-object v0, p0, Lv5/e$d;->b:Landroid/graphics/Matrix;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0a0b20

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lv5/e$d;->e:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v1, p1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lv5/e$d;->f:Lv5/e$f;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    sget-object p1, Lv5/e;->h0:[Ljava/lang/String;

    .line 24
    .line 25
    iget p1, p0, Lv5/e$f;->a:F

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 28
    .line 29
    .line 30
    iget p1, p0, Lv5/e$f;->b:F

    .line 31
    .line 32
    invoke-virtual {v1, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 33
    .line 34
    .line 35
    sget-object p1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 36
    .line 37
    iget p1, p0, Lv5/e$f;->c:F

    .line 38
    .line 39
    invoke-static {v1, p1}, Lx2/E$d;->o(Landroid/view/View;F)V

    .line 40
    .line 41
    .line 42
    iget p1, p0, Lv5/e$f;->d:F

    .line 43
    .line 44
    invoke-virtual {v1, p1}, Landroid/view/View;->setScaleX(F)V

    .line 45
    .line 46
    .line 47
    iget p1, p0, Lv5/e$f;->e:F

    .line 48
    .line 49
    invoke-virtual {v1, p1}, Landroid/view/View;->setScaleY(F)V

    .line 50
    .line 51
    .line 52
    iget p1, p0, Lv5/e$f;->f:F

    .line 53
    .line 54
    invoke-virtual {v1, p1}, Landroid/view/View;->setRotationX(F)V

    .line 55
    .line 56
    .line 57
    iget p1, p0, Lv5/e$f;->g:F

    .line 58
    .line 59
    invoke-virtual {v1, p1}, Landroid/view/View;->setRotationY(F)V

    .line 60
    .line 61
    .line 62
    iget p0, p0, Lv5/e$f;->h:F

    .line 63
    .line 64
    invoke-virtual {v1, p0}, Landroid/view/View;->setRotation(F)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final onAnimationResume(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lv5/e$d;->e:Landroid/view/View;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lx2/E$d;->o(Landroid/view/View;F)V

    .line 13
    .line 14
    .line 15
    const/high16 v0, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/view/View;->setScaleX(F)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroid/view/View;->setScaleY(F)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/view/View;->setRotationX(F)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/view/View;->setRotationY(F)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroid/view/View;->setRotation(F)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

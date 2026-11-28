.class public final Lcom/apple/android/music/common/I0;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/I0$b;
    }
.end annotation


# static fields
.field public static l:Landroid/graphics/Rect;


# instance fields
.field public final a:Landroid/view/View;

.field public final b:I

.field public final c:I

.field public final d:Lcom/apple/android/music/common/I0$b;

.field public final e:[I

.field public final f:Landroid/graphics/Rect;

.field public g:Landroid/view/View;

.field public h:Landroid/view/View;

.field public i:Z

.field public j:F

.field public final k:Lcom/apple/android/music/common/I0$a;


# direct methods
.method public constructor <init>(Landroid/view/View;IILcom/apple/android/music/common/I0$b;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/common/I0;->j:F

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/common/I0$a;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/I0$a;-><init>(Lcom/apple/android/music/common/I0;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/common/I0;->k:Lcom/apple/android/music/common/I0$a;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/I0;->a:Landroid/view/View;

    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/common/I0;->l:Landroid/graphics/Rect;

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    new-instance v1, Landroid/graphics/Rect;

    .line 23
    .line 24
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v1, Lcom/apple/android/music/common/I0;->l:Landroid/graphics/Rect;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1, v0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iput p2, p0, Lcom/apple/android/music/common/I0;->b:I

    .line 37
    .line 38
    iput p3, p0, Lcom/apple/android/music/common/I0;->c:I

    .line 39
    .line 40
    iput-object p4, p0, Lcom/apple/android/music/common/I0;->d:Lcom/apple/android/music/common/I0$b;

    .line 41
    .line 42
    const/4 p1, 0x2

    .line 43
    new-array p1, p1, [I

    .line 44
    .line 45
    iput-object p1, p0, Lcom/apple/android/music/common/I0;->e:[I

    .line 46
    .line 47
    new-instance p1, Landroid/graphics/Rect;

    .line 48
    .line 49
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lcom/apple/android/music/common/I0;->f:Landroid/graphics/Rect;

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/I0;->h:Landroid/view/View;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/I0;->g:Landroid/view/View;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/common/I0;->h:Landroid/view/View;

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/common/I0;->i:Z

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/I0;->g:Landroid/view/View;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/common/I0;->e(II)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-boolean p1, p0, Lcom/apple/android/music/common/I0;->i:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/common/I0;->e(II)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-boolean p1, p0, Lcom/apple/android/music/common/I0;->i:Z

    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final d(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/apple/android/music/common/I0;->b:I

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/common/I0;->i:Z

    .line 11
    .line 12
    iget v0, p0, Lcom/apple/android/music/common/I0;->c:I

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/common/I0;->g:Landroid/view/View;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iput-object p1, p0, Lcom/apple/android/music/common/I0;->h:Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/common/I0;->f()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final e(II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/I0;->g:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, p0, Lcom/apple/android/music/common/I0;->e:[I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    aget v0, v3, v2

    .line 14
    .line 15
    sub-int/2addr v0, p1

    .line 16
    aput v0, v3, v2

    .line 17
    .line 18
    aget p1, v3, v1

    .line 19
    .line 20
    sub-int/2addr p1, p2

    .line 21
    aput p1, v3, v1

    .line 22
    .line 23
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/I0;->g:Landroid/view/View;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    :cond_1
    aget p1, v3, v1

    .line 32
    .line 33
    int-to-float p1, p1

    .line 34
    iget-object p2, p0, Lcom/apple/android/music/common/I0;->g:Landroid/view/View;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    if-eqz p2, :cond_2

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move p2, v0

    .line 45
    :goto_1
    sub-float/2addr p1, p2

    .line 46
    float-to-int p1, p1

    .line 47
    add-int p2, p1, v2

    .line 48
    .line 49
    iget-object v1, p0, Lcom/apple/android/music/common/I0;->g:Landroid/view/View;

    .line 50
    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/common/I0;->a:Landroid/view/View;

    .line 58
    .line 59
    if-eqz v1, :cond_4

    .line 60
    .line 61
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/common/I0;->h:Landroid/view/View;

    .line 66
    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    :cond_5
    :goto_2
    sget-object v1, Lcom/apple/android/music/common/I0;->l:Landroid/graphics/Rect;

    .line 73
    .line 74
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 75
    .line 76
    if-ge p1, v1, :cond_7

    .line 77
    .line 78
    sub-int/2addr p2, v1

    .line 79
    if-gtz p2, :cond_6

    .line 80
    .line 81
    const/high16 v0, 0x3f800000    # 1.0f

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_6
    sub-int p1, v2, p2

    .line 85
    .line 86
    int-to-float p1, p1

    .line 87
    int-to-float p2, v2

    .line 88
    div-float v0, p1, p2

    .line 89
    .line 90
    :cond_7
    :goto_3
    iput v0, p0, Lcom/apple/android/music/common/I0;->j:F

    .line 91
    .line 92
    iget-object p1, p0, Lcom/apple/android/music/common/I0;->d:Lcom/apple/android/music/common/I0$b;

    .line 93
    .line 94
    iget p0, p0, Lcom/apple/android/music/common/I0;->c:I

    .line 95
    .line 96
    invoke-interface {p1, p0, v0}, Lcom/apple/android/music/common/I0$b;->onTitleViewScrolled(IF)V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/I0;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/apple/android/music/common/I0;->l:Landroid/graphics/Rect;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    sget-object v0, Lcom/apple/android/music/common/I0;->l:Landroid/graphics/Rect;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 24
    .line 25
    .line 26
    iget-boolean v0, p0, Lcom/apple/android/music/common/I0;->i:Z

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/common/I0;->g:Landroid/view/View;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p0, v0, v0}, Lcom/apple/android/music/common/I0;->e(II)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

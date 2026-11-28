.class public final Lq/x$e;
.super Lq/K;
.source "MusicApp"

# interfaces
.implements Lq/x$g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public c0:Ljava/lang/CharSequence;

.field public d0:Lq/x$d;

.field public final e0:Landroid/graphics/Rect;

.field public f0:I

.field public final synthetic g0:Lq/x;


# direct methods
.method public constructor <init>(Lq/x;Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq/x$e;->g0:Lq/x;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, Lq/K;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lq/x$e;->e0:Landroid/graphics/Rect;

    .line 12
    .line 13
    iput-object p1, p0, Lq/K;->L:Landroid/view/View;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lq/K;->a0:Z

    .line 17
    .line 18
    iget-object p2, p0, Lq/K;->b0:Lq/q;

    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    .line 21
    .line 22
    .line 23
    new-instance p1, Lq/x$e$a;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Lq/x$e$a;-><init>(Lq/x$e;)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lq/K;->M:Landroid/widget/AdapterView$OnItemClickListener;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final f()Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/x$e;->c0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq/x$e;->c0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-void
.end method

.method public final j(I)V
    .locals 0

    .line 1
    iput p1, p0, Lq/x$e;->f0:I

    .line 2
    .line 3
    return-void
.end method

.method public final k(II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lq/K;->b0:Lq/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Lq/x$e;->s()V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    iget-object v3, p0, Lq/K;->b0:Lq/q;

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Landroid/widget/PopupWindow;->setInputMethodMode(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lq/K;->a()V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lq/K;->c:Lq/G;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    invoke-virtual {v2, v3}, Landroid/widget/AbsListView;->setChoiceMode(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, p1}, Landroid/view/View;->setTextDirection(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, p2}, Landroid/view/View;->setTextAlignment(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lq/x$e;->g0:Lq/x;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    iget-object v2, p0, Lq/K;->c:Lq/G;

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    if-eqz v2, :cond_0

    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {v2, v0}, Lq/G;->setListSelectionHidden(Z)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, p2}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Landroid/widget/AbsListView;->getChoiceMode()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    invoke-virtual {v2, p2, v3}, Landroid/widget/AbsListView;->setItemChecked(IZ)V

    .line 61
    .line 62
    .line 63
    :cond_0
    if-eqz v1, :cond_1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    new-instance p2, Lq/x$e$b;

    .line 73
    .line 74
    invoke-direct {p2, p0}, Lq/x$e$b;-><init>(Lq/x$e;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, p2}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 78
    .line 79
    .line 80
    new-instance p1, Lq/x$e$c;

    .line 81
    .line 82
    invoke-direct {p1, p0, p2}, Lq/x$e$c;-><init>(Lq/x$e;Lq/x$e$b;)V

    .line 83
    .line 84
    .line 85
    iget-object p0, p0, Lq/K;->b0:Lq/q;

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    :goto_0
    return-void
.end method

.method public final n(Landroid/widget/ListAdapter;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lq/K;->n(Landroid/widget/ListAdapter;)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lq/x$d;

    .line 5
    .line 6
    iput-object p1, p0, Lq/x$e;->d0:Lq/x$d;

    .line 7
    .line 8
    return-void
.end method

.method public final s()V
    .locals 10

    .line 1
    iget-object v0, p0, Lq/K;->b0:Lq/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lq/x$e;->g0:Lq/x;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    iget-object v4, v2, Lq/x;->h:Landroid/graphics/Rect;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v1, v4}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/view/View;->getLayoutDirection()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-ne v1, v3, :cond_0

    .line 22
    .line 23
    iget v1, v4, Landroid/graphics/Rect;->right:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget v1, v4, Landroid/graphics/Rect;->left:I

    .line 27
    .line 28
    neg-int v1, v1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v1, 0x0

    .line 31
    iput v1, v4, Landroid/graphics/Rect;->right:I

    .line 32
    .line 33
    iput v1, v4, Landroid/graphics/Rect;->left:I

    .line 34
    .line 35
    :goto_0
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    iget v8, v2, Lq/x;->g:I

    .line 48
    .line 49
    const/4 v9, -0x2

    .line 50
    if-ne v8, v9, :cond_3

    .line 51
    .line 52
    iget-object v8, p0, Lq/x$e;->d0:Lq/x$d;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v2, v8, v0}, Lq/x;->a(Landroid/widget/SpinnerAdapter;Landroid/graphics/drawable/Drawable;)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    invoke-virtual {v8}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    iget v8, v8, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 75
    .line 76
    iget v9, v4, Landroid/graphics/Rect;->left:I

    .line 77
    .line 78
    sub-int/2addr v8, v9

    .line 79
    iget v4, v4, Landroid/graphics/Rect;->right:I

    .line 80
    .line 81
    sub-int/2addr v8, v4

    .line 82
    if-le v0, v8, :cond_2

    .line 83
    .line 84
    move v0, v8

    .line 85
    :cond_2
    sub-int v4, v7, v5

    .line 86
    .line 87
    sub-int/2addr v4, v6

    .line 88
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-virtual {p0, v0}, Lq/K;->r(I)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    const/4 v0, -0x1

    .line 97
    if-ne v8, v0, :cond_4

    .line 98
    .line 99
    sub-int v0, v7, v5

    .line 100
    .line 101
    sub-int/2addr v0, v6

    .line 102
    invoke-virtual {p0, v0}, Lq/K;->r(I)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_4
    invoke-virtual {p0, v8}, Lq/K;->r(I)V

    .line 107
    .line 108
    .line 109
    :goto_1
    invoke-virtual {v2}, Landroid/view/View;->getLayoutDirection()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-ne v0, v3, :cond_5

    .line 114
    .line 115
    sub-int/2addr v7, v6

    .line 116
    iget v0, p0, Lq/K;->e:I

    .line 117
    .line 118
    sub-int/2addr v7, v0

    .line 119
    iget v0, p0, Lq/x$e;->f0:I

    .line 120
    .line 121
    sub-int/2addr v7, v0

    .line 122
    add-int/2addr v7, v1

    .line 123
    goto :goto_2

    .line 124
    :cond_5
    iget v0, p0, Lq/x$e;->f0:I

    .line 125
    .line 126
    add-int/2addr v5, v0

    .line 127
    add-int v7, v5, v1

    .line 128
    .line 129
    :goto_2
    iput v7, p0, Lq/K;->f:I

    .line 130
    .line 131
    return-void
.end method

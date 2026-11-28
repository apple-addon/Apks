.class public final Lׅ/qj;
.super Lׅ/yt0;
.source "_"

# interfaces
.implements Landroid/view/View$OnKeyListener;
.implements Landroid/widget/PopupWindow$OnDismissListener;


# instance fields
.field public final A:Landroid/content/Context;

.field public C:I

.field public final H:Ljava/util/ArrayList;

.field public final K:Landroid/os/Handler;

.field public O:I

.field public final P:Lׅ/p7;

.field public final X:I

.field public a:I

.field public b:Z

.field public c:Z

.field public d:Z

.field public e:Lׅ/fu0;

.field public f:Landroid/view/ViewTreeObserver;

.field public g:Landroid/widget/PopupWindow$OnDismissListener;

.field public h:Z

.field public o:Landroid/view/View;

.field public final p:Lׅ/c5;

.field public final x:I

.field public final y:Z

.field public О:I

.field public final Р:Ljava/util/ArrayList;

.field public С:Z

.field public о:Landroid/view/View;

.field public final р:Lׅ/nj;

.field public с:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/View;IZ)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/qj;->H:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Lׅ/p7;

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    invoke-direct {v0, v1, p0}, Lׅ/p7;-><init>(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lׅ/qj;->P:Lׅ/p7;

    .line 25
    .line 26
    new-instance v0, Lׅ/nj;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {v0, v1, p0}, Lׅ/nj;-><init>(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lׅ/qj;->р:Lׅ/nj;

    .line 33
    .line 34
    new-instance v0, Lׅ/c5;

    .line 35
    .line 36
    const/16 v1, 0x11

    .line 37
    .line 38
    invoke-direct {v0, v1, p0}, Lׅ/c5;-><init>(ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lׅ/qj;->p:Lׅ/c5;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    iput v0, p0, Lׅ/qj;->О:I

    .line 45
    .line 46
    iput v0, p0, Lׅ/qj;->O:I

    .line 47
    .line 48
    iput-object p1, p0, Lׅ/qj;->A:Landroid/content/Context;

    .line 49
    .line 50
    iput-object p2, p0, Lׅ/qj;->о:Landroid/view/View;

    .line 51
    .line 52
    iput p3, p0, Lׅ/qj;->x:I

    .line 53
    .line 54
    iput-boolean p4, p0, Lׅ/qj;->y:Z

    .line 55
    .line 56
    iput-boolean v0, p0, Lׅ/qj;->b:Z

    .line 57
    .line 58
    invoke-virtual {p2}, Landroid/view/View;->getLayoutDirection()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    const/4 p3, 0x1

    .line 63
    if-ne p2, p3, :cond_0

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/4 v0, 0x1

    .line 67
    :goto_0
    iput v0, p0, Lׅ/qj;->C:I

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    iget p2, p2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 78
    .line 79
    div-int/lit8 p2, p2, 0x2

    .line 80
    .line 81
    const p3, 0x7f0b007b

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iput p1, p0, Lׅ/qj;->X:I

    .line 93
    .line 94
    new-instance p1, Landroid/os/Handler;

    .line 95
    .line 96
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object p1, p0, Lׅ/qj;->K:Landroid/os/Handler;

    .line 100
    .line 101
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lׅ/pj;

    .line 17
    .line 18
    iget-object v3, v3, Lׅ/pj;->В:Lׅ/eu0;

    .line 19
    .line 20
    iget-object v3, v3, Lׅ/cm0;->X:Lׅ/wx;

    .line 21
    .line 22
    invoke-virtual {v3}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    instance-of v4, v3, Landroid/widget/HeaderViewListAdapter;

    .line 27
    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    check-cast v3, Landroid/widget/HeaderViewListAdapter;

    .line 31
    .line 32
    invoke-virtual {v3}, Landroid/widget/HeaderViewListAdapter;->getWrappedAdapter()Landroid/widget/ListAdapter;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lׅ/mt0;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    check-cast v3, Lׅ/mt0;

    .line 40
    .line 41
    :goto_1
    invoke-virtual {v3}, Lׅ/mt0;->notifyDataSetChanged()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return-void
.end method

.method public final B(Lׅ/ny1;)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :cond_0
    const/4 v4, 0x1

    .line 10
    if-ge v3, v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 17
    .line 18
    check-cast v5, Lׅ/pj;

    .line 19
    .line 20
    iget-object v6, v5, Lׅ/pj;->B:Lׅ/ot0;

    .line 21
    .line 22
    if-ne p1, v6, :cond_0

    .line 23
    .line 24
    iget-object p1, v5, Lׅ/pj;->В:Lׅ/eu0;

    .line 25
    .line 26
    iget-object p1, p1, Lׅ/cm0;->X:Lׅ/wx;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 29
    .line 30
    .line 31
    return v4

    .line 32
    :cond_1
    invoke-virtual {p1}, Lׅ/ot0;->hasVisibleItems()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lׅ/qj;->у(Lׅ/ot0;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lׅ/qj;->e:Lׅ/fu0;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    invoke-interface {v0, p1}, Lׅ/fu0;->Р(Lׅ/ot0;)Z

    .line 46
    .line 47
    .line 48
    :cond_2
    return v4

    .line 49
    :cond_3
    return v2
.end method

.method public final H(I)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/qj;->О:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lׅ/qj;->О:I

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/qj;->о:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1, v0}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lׅ/qj;->O:I

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final K(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/qj;->о:Landroid/view/View;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lׅ/qj;->о:Landroid/view/View;

    .line 6
    .line 7
    iget v0, p0, Lׅ/qj;->О:I

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {v0, p1}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lׅ/qj;->O:I

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final P(Landroid/widget/PopupWindow$OnDismissListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/qj;->g:Landroid/widget/PopupWindow$OnDismissListener;

    .line 2
    .line 3
    return-void
.end method

.method public final dismiss()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-lez v1, :cond_1

    .line 8
    .line 9
    new-array v2, v1, [Lׅ/pj;

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, [Lׅ/pj;

    .line 16
    .line 17
    add-int/lit8 v1, v1, -0x1

    .line 18
    .line 19
    :goto_0
    if-ltz v1, :cond_1

    .line 20
    .line 21
    aget-object v2, v0, v1

    .line 22
    .line 23
    iget-object v3, v2, Lׅ/pj;->В:Lׅ/eu0;

    .line 24
    .line 25
    iget-object v3, v3, Lׅ/cm0;->g:Lׅ/h7;

    .line 26
    .line 27
    invoke-virtual {v3}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    iget-object v2, v2, Lׅ/pj;->В:Lׅ/eu0;

    .line 34
    .line 35
    invoke-virtual {v2}, Lׅ/cm0;->dismiss()V

    .line 36
    .line 37
    .line 38
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-void
.end method

.method public final isShowing()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-lez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lׅ/pj;

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/pj;->В:Lׅ/eu0;

    .line 17
    .line 18
    iget-object v0, v0, Lׅ/cm0;->g:Lׅ/h7;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    return v0

    .line 28
    :cond_0
    return v2
.end method

.method public final onDismiss()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    check-cast v4, Lׅ/pj;

    .line 16
    .line 17
    iget-object v5, v4, Lׅ/pj;->В:Lׅ/eu0;

    .line 18
    .line 19
    iget-object v5, v5, Lׅ/cm0;->g:Lׅ/h7;

    .line 20
    .line 21
    invoke-virtual {v5}, Landroid/widget/PopupWindow;->isShowing()Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-nez v5, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v4, 0x0

    .line 32
    :goto_1
    if-eqz v4, :cond_2

    .line 33
    .line 34
    iget-object v0, v4, Lׅ/pj;->B:Lׅ/ot0;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Lׅ/ot0;->А(Z)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p3, 0x1

    .line 6
    if-ne p1, p3, :cond_0

    .line 7
    .line 8
    const/16 p1, 0x52

    .line 9
    .line 10
    if-ne p2, p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/qj;->dismiss()V

    .line 13
    .line 14
    .line 15
    return p3

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public final p(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/qj;->c:Z

    .line 3
    .line 4
    iput p1, p0, Lׅ/qj;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public final show()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lׅ/qj;->isShowing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/qj;->H:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    add-int/lit8 v3, v3, 0x1

    .line 23
    .line 24
    check-cast v4, Lׅ/ot0;

    .line 25
    .line 26
    invoke-virtual {p0, v4}, Lׅ/qj;->О(Lׅ/ot0;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lׅ/qj;->о:Landroid/view/View;

    .line 34
    .line 35
    iput-object v0, p0, Lׅ/qj;->o:Landroid/view/View;

    .line 36
    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    iget-object v1, p0, Lׅ/qj;->f:Landroid/view/ViewTreeObserver;

    .line 40
    .line 41
    if-nez v1, :cond_2

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lׅ/qj;->f:Landroid/view/ViewTreeObserver;

    .line 49
    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    iget-object v1, p0, Lׅ/qj;->P:Lׅ/p7;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    iget-object v0, p0, Lׅ/qj;->o:Landroid/view/View;

    .line 58
    .line 59
    iget-object v1, p0, Lׅ/qj;->р:Lׅ/nj;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 62
    .line 63
    .line 64
    :cond_4
    :goto_1
    return-void
.end method

.method public final x()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final В(Lׅ/ot0;Z)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    check-cast v4, Lׅ/pj;

    .line 16
    .line 17
    iget-object v4, v4, Lׅ/pj;->B:Lׅ/ot0;

    .line 18
    .line 19
    if-ne p1, v4, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v3, -0x1

    .line 26
    :goto_1
    if-gez v3, :cond_2

    .line 27
    .line 28
    goto/16 :goto_4

    .line 29
    .line 30
    :cond_2
    add-int/lit8 v1, v3, 0x1

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-ge v1, v4, :cond_3

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lׅ/pj;

    .line 43
    .line 44
    iget-object v1, v1, Lׅ/pj;->B:Lׅ/ot0;

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Lׅ/ot0;->А(Z)V

    .line 47
    .line 48
    .line 49
    :cond_3
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Lׅ/pj;

    .line 54
    .line 55
    iget-object v3, v1, Lׅ/pj;->B:Lׅ/ot0;

    .line 56
    .line 57
    iget-object v1, v1, Lׅ/pj;->В:Lׅ/eu0;

    .line 58
    .line 59
    iget-object v4, v1, Lׅ/cm0;->g:Lׅ/h7;

    .line 60
    .line 61
    invoke-virtual {v3, p0}, Lׅ/ot0;->р(Lׅ/gu0;)V

    .line 62
    .line 63
    .line 64
    iget-boolean v3, p0, Lׅ/qj;->h:Z

    .line 65
    .line 66
    const/4 v5, 0x0

    .line 67
    if-eqz v3, :cond_5

    .line 68
    .line 69
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 70
    .line 71
    const/16 v6, 0x17

    .line 72
    .line 73
    if-lt v3, v6, :cond_4

    .line 74
    .line 75
    invoke-static {v4, v5}, Lׅ/bu0;->B(Landroid/widget/PopupWindow;Landroid/transition/Transition;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    invoke-virtual {v4, v2}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 79
    .line 80
    .line 81
    :cond_5
    invoke-virtual {v1}, Lׅ/cm0;->dismiss()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    const/4 v3, 0x1

    .line 89
    if-lez v1, :cond_6

    .line 90
    .line 91
    add-int/lit8 v4, v1, -0x1

    .line 92
    .line 93
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    check-cast v4, Lׅ/pj;

    .line 98
    .line 99
    iget v4, v4, Lׅ/pj;->А:I

    .line 100
    .line 101
    iput v4, p0, Lׅ/qj;->C:I

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_6
    iget-object v4, p0, Lׅ/qj;->о:Landroid/view/View;

    .line 105
    .line 106
    invoke-virtual {v4}, Landroid/view/View;->getLayoutDirection()I

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    if-ne v4, v3, :cond_7

    .line 111
    .line 112
    const/4 v4, 0x0

    .line 113
    goto :goto_2

    .line 114
    :cond_7
    const/4 v4, 0x1

    .line 115
    :goto_2
    iput v4, p0, Lׅ/qj;->C:I

    .line 116
    .line 117
    :goto_3
    if-nez v1, :cond_b

    .line 118
    .line 119
    invoke-virtual {p0}, Lׅ/qj;->dismiss()V

    .line 120
    .line 121
    .line 122
    iget-object p2, p0, Lׅ/qj;->e:Lׅ/fu0;

    .line 123
    .line 124
    if-eqz p2, :cond_8

    .line 125
    .line 126
    invoke-interface {p2, p1, v3}, Lׅ/fu0;->В(Lׅ/ot0;Z)V

    .line 127
    .line 128
    .line 129
    :cond_8
    iget-object p1, p0, Lׅ/qj;->f:Landroid/view/ViewTreeObserver;

    .line 130
    .line 131
    if-eqz p1, :cond_a

    .line 132
    .line 133
    invoke-virtual {p1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-eqz p1, :cond_9

    .line 138
    .line 139
    iget-object p1, p0, Lׅ/qj;->f:Landroid/view/ViewTreeObserver;

    .line 140
    .line 141
    iget-object p2, p0, Lׅ/qj;->P:Lׅ/p7;

    .line 142
    .line 143
    invoke-virtual {p1, p2}, Landroid/view/ViewTreeObserver;->removeGlobalOnLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 144
    .line 145
    .line 146
    :cond_9
    iput-object v5, p0, Lׅ/qj;->f:Landroid/view/ViewTreeObserver;

    .line 147
    .line 148
    :cond_a
    iget-object p1, p0, Lׅ/qj;->o:Landroid/view/View;

    .line 149
    .line 150
    iget-object p2, p0, Lׅ/qj;->р:Lׅ/nj;

    .line 151
    .line 152
    invoke-virtual {p1, p2}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lׅ/qj;->g:Landroid/widget/PopupWindow$OnDismissListener;

    .line 156
    .line 157
    invoke-interface {p1}, Landroid/widget/PopupWindow$OnDismissListener;->onDismiss()V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_b
    if-eqz p2, :cond_c

    .line 162
    .line 163
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    check-cast p1, Lׅ/pj;

    .line 168
    .line 169
    iget-object p1, p1, Lׅ/pj;->B:Lׅ/ot0;

    .line 170
    .line 171
    invoke-virtual {p1, v2}, Lׅ/ot0;->А(Z)V

    .line 172
    .line 173
    .line 174
    :cond_c
    :goto_4
    return-void
.end method

.method public final Н(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lׅ/qj;->b:Z

    .line 2
    .line 3
    return-void
.end method

.method public final О(Lׅ/ot0;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/qj;->A:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    new-instance v4, Lׅ/mt0;

    .line 12
    .line 13
    iget-boolean v5, v0, Lׅ/qj;->y:Z

    .line 14
    .line 15
    const v6, 0x7f04000e

    .line 16
    .line 17
    .line 18
    invoke-direct {v4, v1, v3, v5, v6}, Lׅ/mt0;-><init>(Lׅ/ot0;Landroid/view/LayoutInflater;ZI)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/qj;->isShowing()Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v6, 0x0

    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    iget-boolean v5, v0, Lׅ/qj;->b:Z

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    invoke-virtual {v0}, Lׅ/qj;->isShowing()Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_2

    .line 38
    .line 39
    iget-object v5, v1, Lׅ/ot0;->y:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/4 v7, 0x0

    .line 46
    :goto_0
    if-ge v7, v5, :cond_2

    .line 47
    .line 48
    invoke-virtual {v1, v7}, Lׅ/ot0;->getItem(I)Landroid/view/MenuItem;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    invoke-interface {v8}, Landroid/view/MenuItem;->isVisible()Z

    .line 53
    .line 54
    .line 55
    move-result v9

    .line 56
    if-eqz v9, :cond_1

    .line 57
    .line 58
    invoke-interface {v8}, Landroid/view/MenuItem;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    if-eqz v8, :cond_1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    :goto_1
    iget v5, v0, Lׅ/qj;->X:I

    .line 69
    .line 70
    invoke-static {v4, v2, v5}, Lׅ/yt0;->К(Landroid/widget/ListAdapter;Landroid/content/Context;I)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    new-instance v7, Lׅ/eu0;

    .line 75
    .line 76
    iget v8, v0, Lׅ/qj;->x:I

    .line 77
    .line 78
    const/4 v9, 0x0

    .line 79
    invoke-direct {v7, v2, v9, v8, v6}, Lׅ/cm0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 80
    .line 81
    .line 82
    iget-object v2, v0, Lׅ/qj;->p:Lׅ/c5;

    .line 83
    .line 84
    iput-object v2, v7, Lׅ/eu0;->k:Lׅ/c5;

    .line 85
    .line 86
    iput-object v0, v7, Lׅ/cm0;->C:Landroid/widget/AdapterView$OnItemClickListener;

    .line 87
    .line 88
    iget-object v2, v7, Lׅ/cm0;->g:Lׅ/h7;

    .line 89
    .line 90
    invoke-virtual {v2, v0}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 91
    .line 92
    .line 93
    iget-object v8, v0, Lׅ/qj;->о:Landroid/view/View;

    .line 94
    .line 95
    iput-object v8, v7, Lׅ/cm0;->o:Landroid/view/View;

    .line 96
    .line 97
    iget v8, v0, Lׅ/qj;->O:I

    .line 98
    .line 99
    iput v8, v7, Lׅ/cm0;->О:I

    .line 100
    .line 101
    const/4 v8, 0x1

    .line 102
    iput-boolean v8, v7, Lׅ/cm0;->f:Z

    .line 103
    .line 104
    invoke-virtual {v2, v8}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    .line 105
    .line 106
    .line 107
    const/4 v10, 0x2

    .line 108
    invoke-virtual {v2, v10}, Landroid/widget/PopupWindow;->setInputMethodMode(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v7, v4}, Lׅ/cm0;->K(Landroid/widget/ListAdapter;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v7, v5}, Lׅ/cm0;->H(I)V

    .line 115
    .line 116
    .line 117
    iget v4, v0, Lׅ/qj;->O:I

    .line 118
    .line 119
    iput v4, v7, Lׅ/cm0;->О:I

    .line 120
    .line 121
    iget-object v4, v0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 122
    .line 123
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 124
    .line 125
    .line 126
    move-result v11

    .line 127
    if-lez v11, :cond_c

    .line 128
    .line 129
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 130
    .line 131
    .line 132
    move-result v11

    .line 133
    sub-int/2addr v11, v8

    .line 134
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    check-cast v11, Lׅ/pj;

    .line 139
    .line 140
    iget-object v12, v11, Lׅ/pj;->B:Lׅ/ot0;

    .line 141
    .line 142
    iget-object v13, v12, Lׅ/ot0;->y:Ljava/util/ArrayList;

    .line 143
    .line 144
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 145
    .line 146
    .line 147
    move-result v13

    .line 148
    const/4 v14, 0x0

    .line 149
    :goto_2
    if-ge v14, v13, :cond_4

    .line 150
    .line 151
    invoke-virtual {v12, v14}, Lׅ/ot0;->getItem(I)Landroid/view/MenuItem;

    .line 152
    .line 153
    .line 154
    move-result-object v15

    .line 155
    invoke-interface {v15}, Landroid/view/MenuItem;->hasSubMenu()Z

    .line 156
    .line 157
    .line 158
    move-result v16

    .line 159
    if-eqz v16, :cond_3

    .line 160
    .line 161
    invoke-interface {v15}, Landroid/view/MenuItem;->getSubMenu()Landroid/view/SubMenu;

    .line 162
    .line 163
    .line 164
    move-result-object v10

    .line 165
    if-ne v1, v10, :cond_3

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_3
    add-int/lit8 v14, v14, 0x1

    .line 169
    .line 170
    const/4 v10, 0x2

    .line 171
    goto :goto_2

    .line 172
    :cond_4
    move-object v15, v9

    .line 173
    :goto_3
    if-nez v15, :cond_5

    .line 174
    .line 175
    move-object v6, v9

    .line 176
    const/16 v17, 0x0

    .line 177
    .line 178
    goto :goto_8

    .line 179
    :cond_5
    iget-object v10, v11, Lׅ/pj;->В:Lׅ/eu0;

    .line 180
    .line 181
    iget-object v10, v10, Lׅ/cm0;->X:Lׅ/wx;

    .line 182
    .line 183
    invoke-virtual {v10}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 184
    .line 185
    .line 186
    move-result-object v12

    .line 187
    instance-of v13, v12, Landroid/widget/HeaderViewListAdapter;

    .line 188
    .line 189
    if-eqz v13, :cond_6

    .line 190
    .line 191
    check-cast v12, Landroid/widget/HeaderViewListAdapter;

    .line 192
    .line 193
    invoke-virtual {v12}, Landroid/widget/HeaderViewListAdapter;->getHeadersCount()I

    .line 194
    .line 195
    .line 196
    move-result v13

    .line 197
    invoke-virtual {v12}, Landroid/widget/HeaderViewListAdapter;->getWrappedAdapter()Landroid/widget/ListAdapter;

    .line 198
    .line 199
    .line 200
    move-result-object v12

    .line 201
    check-cast v12, Lׅ/mt0;

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_6
    check-cast v12, Lׅ/mt0;

    .line 205
    .line 206
    const/4 v13, 0x0

    .line 207
    :goto_4
    invoke-virtual {v12}, Lׅ/mt0;->getCount()I

    .line 208
    .line 209
    .line 210
    move-result v14

    .line 211
    const/4 v9, 0x0

    .line 212
    const/16 v17, 0x0

    .line 213
    .line 214
    :goto_5
    const/4 v6, -0x1

    .line 215
    if-ge v9, v14, :cond_8

    .line 216
    .line 217
    invoke-virtual {v12, v9}, Lׅ/mt0;->B(I)Lׅ/tt0;

    .line 218
    .line 219
    .line 220
    move-result-object v8

    .line 221
    if-ne v15, v8, :cond_7

    .line 222
    .line 223
    goto :goto_6

    .line 224
    :cond_7
    add-int/lit8 v9, v9, 0x1

    .line 225
    .line 226
    const/4 v8, 0x1

    .line 227
    goto :goto_5

    .line 228
    :cond_8
    const/4 v9, -0x1

    .line 229
    :goto_6
    if-ne v9, v6, :cond_a

    .line 230
    .line 231
    :cond_9
    :goto_7
    const/4 v6, 0x0

    .line 232
    goto :goto_8

    .line 233
    :cond_a
    add-int/2addr v9, v13

    .line 234
    invoke-virtual {v10}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    sub-int/2addr v9, v6

    .line 239
    if-ltz v9, :cond_9

    .line 240
    .line 241
    invoke-virtual {v10}, Landroid/view/ViewGroup;->getChildCount()I

    .line 242
    .line 243
    .line 244
    move-result v6

    .line 245
    if-lt v9, v6, :cond_b

    .line 246
    .line 247
    goto :goto_7

    .line 248
    :cond_b
    invoke-virtual {v10, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    goto :goto_8

    .line 253
    :cond_c
    const/16 v17, 0x0

    .line 254
    .line 255
    const/4 v6, 0x0

    .line 256
    const/4 v11, 0x0

    .line 257
    :goto_8
    if-eqz v6, :cond_19

    .line 258
    .line 259
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 260
    .line 261
    const/16 v9, 0x1c

    .line 262
    .line 263
    if-gt v8, v9, :cond_d

    .line 264
    .line 265
    sget-object v8, Lׅ/eu0;->l:Ljava/lang/reflect/Method;

    .line 266
    .line 267
    if-eqz v8, :cond_e

    .line 268
    .line 269
    const/4 v9, 0x1

    .line 270
    :try_start_0
    new-array v10, v9, [Ljava/lang/Object;

    .line 271
    .line 272
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 273
    .line 274
    aput-object v9, v10, v17

    .line 275
    .line 276
    invoke-virtual {v8, v2, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 277
    .line 278
    .line 279
    goto :goto_9

    .line 280
    :catch_0
    const-string v8, "MenuPopupWindow"

    .line 281
    .line 282
    const-string v9, "Could not invoke setTouchModal() on PopupWindow. Oh well."

    .line 283
    .line 284
    invoke-static {v8, v9}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 285
    .line 286
    .line 287
    goto :goto_9

    .line 288
    :cond_d
    const/4 v8, 0x0

    .line 289
    invoke-static {v2, v8}, Lׅ/cu0;->В(Landroid/widget/PopupWindow;Z)V

    .line 290
    .line 291
    .line 292
    :cond_e
    :goto_9
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 293
    .line 294
    const/16 v9, 0x17

    .line 295
    .line 296
    if-lt v8, v9, :cond_f

    .line 297
    .line 298
    const/4 v9, 0x0

    .line 299
    invoke-static {v2, v9}, Lׅ/bu0;->В(Landroid/widget/PopupWindow;Landroid/transition/Transition;)V

    .line 300
    .line 301
    .line 302
    :cond_f
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 303
    .line 304
    .line 305
    move-result v2

    .line 306
    const/16 v18, 0x1

    .line 307
    .line 308
    add-int/lit8 v2, v2, -0x1

    .line 309
    .line 310
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    check-cast v2, Lׅ/pj;

    .line 315
    .line 316
    iget-object v2, v2, Lׅ/pj;->В:Lׅ/eu0;

    .line 317
    .line 318
    iget-object v2, v2, Lׅ/cm0;->X:Lׅ/wx;

    .line 319
    .line 320
    const/4 v9, 0x2

    .line 321
    new-array v10, v9, [I

    .line 322
    .line 323
    invoke-virtual {v2, v10}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 324
    .line 325
    .line 326
    new-instance v9, Landroid/graphics/Rect;

    .line 327
    .line 328
    invoke-direct {v9}, Landroid/graphics/Rect;-><init>()V

    .line 329
    .line 330
    .line 331
    iget-object v12, v0, Lׅ/qj;->o:Landroid/view/View;

    .line 332
    .line 333
    invoke-virtual {v12, v9}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 334
    .line 335
    .line 336
    iget v12, v0, Lׅ/qj;->C:I

    .line 337
    .line 338
    const/4 v13, 0x1

    .line 339
    if-ne v12, v13, :cond_12

    .line 340
    .line 341
    const/16 v17, 0x0

    .line 342
    .line 343
    aget v10, v10, v17

    .line 344
    .line 345
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    add-int/2addr v2, v10

    .line 350
    add-int/2addr v2, v5

    .line 351
    iget v9, v9, Landroid/graphics/Rect;->right:I

    .line 352
    .line 353
    if-le v2, v9, :cond_11

    .line 354
    .line 355
    :cond_10
    const/4 v2, 0x0

    .line 356
    :goto_a
    const/4 v9, 0x1

    .line 357
    goto :goto_c

    .line 358
    :cond_11
    :goto_b
    const/4 v2, 0x1

    .line 359
    goto :goto_a

    .line 360
    :cond_12
    const/16 v17, 0x0

    .line 361
    .line 362
    aget v2, v10, v17

    .line 363
    .line 364
    sub-int/2addr v2, v5

    .line 365
    if-gez v2, :cond_10

    .line 366
    .line 367
    goto :goto_b

    .line 368
    :goto_c
    if-ne v2, v9, :cond_13

    .line 369
    .line 370
    const/4 v9, 0x1

    .line 371
    goto :goto_d

    .line 372
    :cond_13
    const/4 v9, 0x0

    .line 373
    :goto_d
    iput v2, v0, Lׅ/qj;->C:I

    .line 374
    .line 375
    const/16 v2, 0x1a

    .line 376
    .line 377
    const/4 v10, 0x5

    .line 378
    if-lt v8, v2, :cond_14

    .line 379
    .line 380
    iput-object v6, v7, Lׅ/cm0;->o:Landroid/view/View;

    .line 381
    .line 382
    const/4 v2, 0x0

    .line 383
    const/4 v8, 0x0

    .line 384
    goto :goto_e

    .line 385
    :cond_14
    const/4 v2, 0x2

    .line 386
    new-array v8, v2, [I

    .line 387
    .line 388
    iget-object v12, v0, Lׅ/qj;->о:Landroid/view/View;

    .line 389
    .line 390
    invoke-virtual {v12, v8}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 391
    .line 392
    .line 393
    new-array v2, v2, [I

    .line 394
    .line 395
    invoke-virtual {v6, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 396
    .line 397
    .line 398
    iget v12, v0, Lׅ/qj;->O:I

    .line 399
    .line 400
    and-int/lit8 v12, v12, 0x7

    .line 401
    .line 402
    const/16 v17, 0x0

    .line 403
    .line 404
    if-ne v12, v10, :cond_15

    .line 405
    .line 406
    aget v12, v8, v17

    .line 407
    .line 408
    iget-object v13, v0, Lׅ/qj;->о:Landroid/view/View;

    .line 409
    .line 410
    invoke-virtual {v13}, Landroid/view/View;->getWidth()I

    .line 411
    .line 412
    .line 413
    move-result v13

    .line 414
    add-int/2addr v13, v12

    .line 415
    aput v13, v8, v17

    .line 416
    .line 417
    aget v12, v2, v17

    .line 418
    .line 419
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 420
    .line 421
    .line 422
    move-result v13

    .line 423
    add-int/2addr v13, v12

    .line 424
    aput v13, v2, v17

    .line 425
    .line 426
    :cond_15
    aget v12, v2, v17

    .line 427
    .line 428
    aget v13, v8, v17

    .line 429
    .line 430
    sub-int/2addr v12, v13

    .line 431
    const/16 v18, 0x1

    .line 432
    .line 433
    aget v2, v2, v18

    .line 434
    .line 435
    aget v8, v8, v18

    .line 436
    .line 437
    sub-int v8, v2, v8

    .line 438
    .line 439
    move v2, v8

    .line 440
    move v8, v12

    .line 441
    :goto_e
    iget v12, v0, Lׅ/qj;->O:I

    .line 442
    .line 443
    and-int/2addr v12, v10

    .line 444
    if-ne v12, v10, :cond_18

    .line 445
    .line 446
    if-eqz v9, :cond_16

    .line 447
    .line 448
    add-int/2addr v8, v5

    .line 449
    goto :goto_f

    .line 450
    :cond_16
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 451
    .line 452
    .line 453
    move-result v5

    .line 454
    :cond_17
    sub-int/2addr v8, v5

    .line 455
    goto :goto_f

    .line 456
    :cond_18
    if-eqz v9, :cond_17

    .line 457
    .line 458
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 459
    .line 460
    .line 461
    move-result v5

    .line 462
    add-int/2addr v8, v5

    .line 463
    :goto_f
    iput v8, v7, Lׅ/cm0;->K:I

    .line 464
    .line 465
    const/4 v9, 0x1

    .line 466
    iput-boolean v9, v7, Lׅ/cm0;->p:Z

    .line 467
    .line 468
    iput-boolean v9, v7, Lׅ/cm0;->р:Z

    .line 469
    .line 470
    invoke-virtual {v7, v2}, Lׅ/cm0;->Х(I)V

    .line 471
    .line 472
    .line 473
    goto :goto_11

    .line 474
    :cond_19
    iget-boolean v2, v0, Lׅ/qj;->С:Z

    .line 475
    .line 476
    if-eqz v2, :cond_1a

    .line 477
    .line 478
    iget v2, v0, Lׅ/qj;->с:I

    .line 479
    .line 480
    iput v2, v7, Lׅ/cm0;->K:I

    .line 481
    .line 482
    :cond_1a
    iget-boolean v2, v0, Lׅ/qj;->c:Z

    .line 483
    .line 484
    if-eqz v2, :cond_1b

    .line 485
    .line 486
    iget v2, v0, Lׅ/qj;->a:I

    .line 487
    .line 488
    invoke-virtual {v7, v2}, Lׅ/cm0;->Х(I)V

    .line 489
    .line 490
    .line 491
    :cond_1b
    iget-object v2, v0, Lׅ/yt0;->B:Landroid/graphics/Rect;

    .line 492
    .line 493
    if-eqz v2, :cond_1c

    .line 494
    .line 495
    new-instance v9, Landroid/graphics/Rect;

    .line 496
    .line 497
    invoke-direct {v9, v2}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 498
    .line 499
    .line 500
    goto :goto_10

    .line 501
    :cond_1c
    const/4 v9, 0x0

    .line 502
    :goto_10
    iput-object v9, v7, Lׅ/cm0;->e:Landroid/graphics/Rect;

    .line 503
    .line 504
    :goto_11
    new-instance v2, Lׅ/pj;

    .line 505
    .line 506
    iget v5, v0, Lׅ/qj;->C:I

    .line 507
    .line 508
    invoke-direct {v2, v7, v1, v5}, Lׅ/pj;-><init>(Lׅ/eu0;Lׅ/ot0;I)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 512
    .line 513
    .line 514
    invoke-virtual {v7}, Lׅ/cm0;->show()V

    .line 515
    .line 516
    .line 517
    iget-object v2, v7, Lׅ/cm0;->X:Lׅ/wx;

    .line 518
    .line 519
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 520
    .line 521
    .line 522
    if-nez v11, :cond_1d

    .line 523
    .line 524
    iget-boolean v4, v0, Lׅ/qj;->d:Z

    .line 525
    .line 526
    if-eqz v4, :cond_1d

    .line 527
    .line 528
    iget-object v4, v1, Lׅ/ot0;->О:Ljava/lang/CharSequence;

    .line 529
    .line 530
    if-eqz v4, :cond_1d

    .line 531
    .line 532
    const v4, 0x7f040015

    .line 533
    .line 534
    .line 535
    const/4 v8, 0x0

    .line 536
    invoke-virtual {v3, v4, v2, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 537
    .line 538
    .line 539
    move-result-object v3

    .line 540
    check-cast v3, Landroid/widget/FrameLayout;

    .line 541
    .line 542
    const v4, 0x1020016

    .line 543
    .line 544
    .line 545
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 546
    .line 547
    .line 548
    move-result-object v4

    .line 549
    check-cast v4, Landroid/widget/TextView;

    .line 550
    .line 551
    invoke-virtual {v3, v8}, Landroid/view/View;->setEnabled(Z)V

    .line 552
    .line 553
    .line 554
    iget-object v1, v1, Lׅ/ot0;->О:Ljava/lang/CharSequence;

    .line 555
    .line 556
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 557
    .line 558
    .line 559
    const/4 v9, 0x0

    .line 560
    invoke-virtual {v2, v3, v9, v8}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    .line 561
    .line 562
    .line 563
    invoke-virtual {v7}, Lׅ/cm0;->show()V

    .line 564
    .line 565
    .line 566
    :cond_1d
    return-void
.end method

.method public final Р(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/qj;->С:Z

    .line 3
    .line 4
    iput p1, p0, Lׅ/qj;->с:I

    .line 5
    .line 6
    return-void
.end method

.method public final Х(Lׅ/fu0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/qj;->e:Lׅ/fu0;

    .line 2
    .line 3
    return-void
.end method

.method public final р(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lׅ/qj;->d:Z

    .line 2
    .line 3
    return-void
.end method

.method public final у(Lׅ/ot0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/qj;->A:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {p1, p0, v0}, Lׅ/ot0;->B(Lׅ/gu0;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lׅ/qj;->isShowing()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lׅ/qj;->О(Lׅ/ot0;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lׅ/qj;->H:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final х()Lׅ/wx;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/qj;->Р:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/lit8 v1, v1, -0x1

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lׅ/pj;

    .line 22
    .line 23
    iget-object v0, v0, Lׅ/pj;->В:Lׅ/eu0;

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/cm0;->X:Lׅ/wx;

    .line 26
    .line 27
    return-object v0
.end method

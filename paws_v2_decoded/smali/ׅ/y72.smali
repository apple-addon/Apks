.class public abstract Lׅ/y72;
.super Lׅ/to;
.source "_"


# instance fields
.field public В:Lׅ/a00;


# virtual methods
.method public X(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lׅ/y72;->p(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/y72;->В:Lׅ/a00;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    new-instance p1, Lׅ/a00;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p2, p1, Lׅ/a00;->А:Ljava/lang/Object;

    .line 14
    .line 15
    iput-object p1, p0, Lׅ/y72;->В:Lׅ/a00;

    .line 16
    .line 17
    :cond_0
    iget-object p1, p0, Lׅ/y72;->В:Lׅ/a00;

    .line 18
    .line 19
    iget-object p2, p1, Lׅ/a00;->А:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p2, Landroid/view/View;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    iput p3, p1, Lׅ/a00;->В:I

    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    iput p2, p1, Lׅ/a00;->B:I

    .line 34
    .line 35
    iget-object p1, p0, Lׅ/y72;->В:Lׅ/a00;

    .line 36
    .line 37
    iget-object p2, p1, Lׅ/a00;->А:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p2, Landroid/view/View;

    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    iget v0, p1, Lׅ/a00;->В:I

    .line 46
    .line 47
    sub-int/2addr p3, v0

    .line 48
    rsub-int/lit8 p3, p3, 0x0

    .line 49
    .line 50
    invoke-static {p2, p3}, Lׅ/j72;->Н(Landroid/view/View;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    iget p1, p1, Lׅ/a00;->B:I

    .line 58
    .line 59
    sub-int/2addr p3, p1

    .line 60
    rsub-int/lit8 p1, p3, 0x0

    .line 61
    .line 62
    invoke-static {p2, p1}, Lׅ/j72;->K(Landroid/view/View;I)V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x1

    .line 66
    return p1
.end method

.method public p(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p1, p2, p3}, Landroidx/coordinatorlayout/widget/CoordinatorLayout;->р(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

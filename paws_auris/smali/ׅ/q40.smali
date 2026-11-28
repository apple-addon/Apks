.class public final Lׅ/q40;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public X:Ljava/lang/Object;

.field public А:I

.field public В:I

.field public Х:I

.field public х:Z


# virtual methods
.method public В(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/q40;->A:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ltz v0, :cond_0

    .line 5
    .line 6
    const/4 v2, -0x1

    .line 7
    iput v2, p0, Lׅ/q40;->A:I

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->n(I)V

    .line 10
    .line 11
    .line 12
    iput-boolean v1, p0, Lׅ/q40;->х:Z

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-boolean v0, p0, Lׅ/q40;->х:Z

    .line 16
    .line 17
    if-eqz v0, :cond_5

    .line 18
    .line 19
    iget-object v0, p0, Lׅ/q40;->X:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Landroid/view/animation/Interpolator;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget v3, p0, Lׅ/q40;->А:I

    .line 27
    .line 28
    if-lt v3, v2, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string v0, "If you provide an interpolator, you must set a positive duration"

    .line 34
    .line 35
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_2
    :goto_0
    iget v3, p0, Lׅ/q40;->А:I

    .line 40
    .line 41
    if-lt v3, v2, :cond_4

    .line 42
    .line 43
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/rc1;

    .line 44
    .line 45
    iget v4, p0, Lׅ/q40;->В:I

    .line 46
    .line 47
    iget v5, p0, Lׅ/q40;->B:I

    .line 48
    .line 49
    invoke-virtual {p1, v4, v5, v3, v0}, Lׅ/rc1;->B(IIILandroid/view/animation/Interpolator;)V

    .line 50
    .line 51
    .line 52
    iget p1, p0, Lׅ/q40;->Х:I

    .line 53
    .line 54
    add-int/2addr p1, v2

    .line 55
    iput p1, p0, Lׅ/q40;->Х:I

    .line 56
    .line 57
    const/16 v0, 0xa

    .line 58
    .line 59
    if-le p1, v0, :cond_3

    .line 60
    .line 61
    const-string p1, "RecyclerView"

    .line 62
    .line 63
    const-string v0, "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary"

    .line 64
    .line 65
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    :cond_3
    iput-boolean v1, p0, Lׅ/q40;->х:Z

    .line 69
    .line 70
    return-void

    .line 71
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v0, "Scroll duration must be a positive number"

    .line 74
    .line 75
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p1

    .line 79
    :cond_5
    iput v1, p0, Lׅ/q40;->Х:I

    .line 80
    .line 81
    return-void
.end method

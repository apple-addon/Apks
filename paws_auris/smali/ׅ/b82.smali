.class public final Lׅ/b82;
.super Lׅ/so1;
.source "_"


# direct methods
.method public constructor <init>(ILandroid/view/View;Z)V
    .locals 4

    .line 1
    new-instance v0, Lׅ/m22;

    .line 2
    .line 3
    new-instance v1, Lׅ/hc;

    .line 4
    .line 5
    new-instance v2, Lׅ/xp;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-direct {v2, v3}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v1, v2, p3}, Lׅ/hc;-><init>(Lׅ/xp;Z)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1}, Lׅ/m22;-><init>(Lׅ/hc;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, p2, p3, v0}, Lׅ/so1;-><init>(Landroid/view/View;ZLׅ/j0;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    sget-object p3, Lׅ/yu0;->p:[I

    .line 28
    .line 29
    invoke-virtual {p2, p3}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    const/4 p3, 0x0

    .line 34
    const/high16 v0, -0x1000000

    .line 35
    .line 36
    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    iput p3, p0, Lׅ/so1;->o:I

    .line 41
    .line 42
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 43
    .line 44
    .line 45
    iput p1, p0, Lׅ/so1;->H:I

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final J()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/so1;->O()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/so1;->B:Landroid/view/View;

    .line 5
    .line 6
    instance-of v1, v0, Lׅ/a82;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lׅ/a82;

    .line 11
    .line 12
    check-cast v0, Lcom/auris/widget/player/SubAAButtonsLayout;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auris/widget/player/SubAAButtonsLayout;->E1()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

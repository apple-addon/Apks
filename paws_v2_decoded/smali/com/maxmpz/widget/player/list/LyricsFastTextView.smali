.class public final Lcom/maxmpz/widget/player/list/LyricsFastTextView;
.super Lcom/maxmpz/widget/base/FastTextView;
.source "_"


# instance fields
.field public w0:I

.field public x0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/high16 p1, -0x80000000

    .line 5
    .line 6
    iput p1, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->w0:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final I0(Lׅ/nm1;IZ)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lׅ/dm1;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lׅ/dm1;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast v0, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget v0, v0, Lׅ/rm1;->x:I

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    :goto_1
    const v2, 0x7f0d06d5

    .line 27
    .line 28
    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    if-eq p2, v2, :cond_7

    .line 32
    .line 33
    :cond_2
    if-nez p2, :cond_3

    .line 34
    .line 35
    if-eq v0, v2, :cond_7

    .line 36
    .line 37
    :cond_3
    const v2, 0x7f0d06de

    .line 38
    .line 39
    .line 40
    const v3, 0x7f0d013b

    .line 41
    .line 42
    .line 43
    if-ne v0, v3, :cond_4

    .line 44
    .line 45
    if-eq p2, v2, :cond_7

    .line 46
    .line 47
    :cond_4
    if-ne p2, v3, :cond_5

    .line 48
    .line 49
    if-eq v0, v2, :cond_7

    .line 50
    .line 51
    :cond_5
    const v2, 0x7f0d06dd

    .line 52
    .line 53
    .line 54
    const v3, 0x7f0d0293

    .line 55
    .line 56
    .line 57
    if-ne v0, v3, :cond_6

    .line 58
    .line 59
    if-eq p2, v2, :cond_7

    .line 60
    .line 61
    :cond_6
    if-ne p2, v3, :cond_8

    .line 62
    .line 63
    if-ne v0, v2, :cond_8

    .line 64
    .line 65
    :cond_7
    const/4 v0, 0x1

    .line 66
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->x0:Z

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_8
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->x0:Z

    .line 70
    .line 71
    :goto_2
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/widget/base/FastTextView;->I0(Lׅ/nm1;IZ)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastTextView;->Q(Lׅ/nm1;ZII)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->x0:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->x0:Z

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/high16 p1, -0x80000000

    .line 13
    .line 14
    iput p1, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->w0:I

    .line 15
    .line 16
    return-void
.end method

.method public final T(Landroid/database/CharArrayBuffer;I)V
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    iput v0, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->w0:I

    .line 4
    .line 5
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final o(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->w0:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->w0:I

    .line 8
    .line 9
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->x0:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget p1, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->w0:I

    .line 14
    .line 15
    :cond_1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->o(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->x0:Z

    .line 6
    .line 7
    const/high16 v0, -0x80000000

    .line 8
    .line 9
    iput v0, p0, Lcom/maxmpz/widget/player/list/LyricsFastTextView;->w0:I

    .line 10
    .line 11
    return-void
.end method

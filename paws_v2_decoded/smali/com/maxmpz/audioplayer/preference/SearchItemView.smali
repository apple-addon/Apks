.class public Lcom/maxmpz/audioplayer/preference/SearchItemView;
.super Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;
.source "_"

# interfaces
.implements Lׅ/d61;


# instance fields
.field public D:Lcom/maxmpz/widget/base/FastTextView;

.field public u:I

.field public v:Lcom/maxmpz/widget/base/FastTextView;

.field public w:Lcom/maxmpz/widget/base/FastTextView;

.field public z:Lcom/maxmpz/widget/base/FastTextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayoutWithViewCacheOpt;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/SearchItemView;->u:I

    .line 2
    .line 3
    return-void
.end method

.method public final X()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/SearchItemView;->u:I

    .line 2
    .line 3
    return v0
.end method

.method public final onFinishInflate()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const v4, 0x7f0d01de

    .line 20
    .line 21
    .line 22
    if-ne v3, v4, :cond_0

    .line 23
    .line 24
    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 25
    .line 26
    iput-object v2, p0, Lcom/maxmpz/audioplayer/preference/SearchItemView;->v:Lcom/maxmpz/widget/base/FastTextView;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const v4, 0x7f0d057d

    .line 30
    .line 31
    .line 32
    if-ne v3, v4, :cond_1

    .line 33
    .line 34
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 35
    .line 36
    const v3, 0x7f0d001d

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lcom/maxmpz/widget/base/FastTextView;

    .line 44
    .line 45
    iput-object v3, p0, Lcom/maxmpz/audioplayer/preference/SearchItemView;->w:Lcom/maxmpz/widget/base/FastTextView;

    .line 46
    .line 47
    const v3, 0x7f0d001e

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Lcom/maxmpz/widget/base/FastTextView;

    .line 55
    .line 56
    iput-object v3, p0, Lcom/maxmpz/audioplayer/preference/SearchItemView;->z:Lcom/maxmpz/widget/base/FastTextView;

    .line 57
    .line 58
    const v3, 0x7f0d02f5

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 66
    .line 67
    iput-object v2, p0, Lcom/maxmpz/audioplayer/preference/SearchItemView;->D:Lcom/maxmpz/widget/base/FastTextView;

    .line 68
    .line 69
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    return-void
.end method

.method public final performClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lׅ/ww0;->b(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.class public final Lׅ/uf;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic A:Landroid/view/ViewGroup;

.field public final synthetic B:Lcom/maxmpz/widget/base/FastLayout;

.field public final synthetic X:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/base/FastLayout;Landroid/view/ViewGroup;Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/uf;->B:Lcom/maxmpz/widget/base/FastLayout;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/uf;->A:Landroid/view/ViewGroup;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/uf;->X:Landroid/graphics/Rect;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 5

    .line 1
    invoke-static {}, Landroid/view/WindowInsets$Type;->statusBars()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p2, p1}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v0, Landroid/view/WindowInsets$Builder;

    .line 10
    .line 11
    invoke-direct {v0, p2}, Landroid/view/WindowInsets$Builder;-><init>(Landroid/view/WindowInsets;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Landroid/view/WindowInsets$Type;->statusBars()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {v0, v1, p1}, Landroid/view/WindowInsets$Builder;->setInsetsIgnoringVisibility(ILandroid/graphics/Insets;)Landroid/view/WindowInsets$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroid/view/WindowInsets$Builder;->build()Landroid/view/WindowInsets;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Lׅ/uf;->B:Lcom/maxmpz/widget/base/FastLayout;

    .line 27
    .line 28
    iput-object p1, v0, Lcom/maxmpz/widget/base/FastLayout;->n:Landroid/view/WindowInsets;

    .line 29
    .line 30
    const/high16 p1, -0x80000000

    .line 31
    .line 32
    iput p1, v0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 33
    .line 34
    iget-object p1, p0, Lׅ/uf;->A:Landroid/view/ViewGroup;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    if-ne v0, v1, :cond_0

    .line 48
    .line 49
    invoke-static {}, Landroid/view/WindowInsets$Type;->systemBars()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-static {}, Landroid/view/WindowInsets$Type;->displayCutout()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    or-int/2addr v0, v1

    .line 58
    invoke-virtual {p2, v0}, Landroid/view/WindowInsets;->getInsets(I)Landroid/graphics/Insets;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    iget-object v0, p0, Lׅ/uf;->X:Landroid/graphics/Rect;

    .line 63
    .line 64
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 65
    .line 66
    invoke-static {p2}, Lׅ/jc;->х(Landroid/graphics/Insets;)I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    add-int/2addr v1, v2

    .line 71
    iget v2, v0, Landroid/graphics/Rect;->top:I

    .line 72
    .line 73
    iget v3, v0, Landroid/graphics/Rect;->right:I

    .line 74
    .line 75
    invoke-static {p2}, Lׅ/jc;->K(Landroid/graphics/Insets;)I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    add-int/2addr v3, v4

    .line 80
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 81
    .line 82
    invoke-static {p2}, Lׅ/jc;->Н(Landroid/graphics/Insets;)I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    add-int/2addr v0, p2

    .line 87
    invoke-virtual {p1, v1, v2, v3, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 88
    .line 89
    .line 90
    :cond_0
    invoke-static {}, Lׅ/kw0;->A()Landroid/view/WindowInsets;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1
.end method

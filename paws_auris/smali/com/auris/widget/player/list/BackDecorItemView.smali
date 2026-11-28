.class public Lcom/auris/widget/player/list/BackDecorItemView;
.super Lcom/auris/widget/list/ItemSceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/i71;
.implements Lׅ/h71;
.implements Lׅ/gb2;


# instance fields
.field public v:I

.field public w:Lcom/auris/widget/base/FastButton;

.field public z:Landroid/view/WindowInsets;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/widget/list/ItemSceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auris/widget/player/list/BackDecorItemView;->v:I

    .line 2
    .line 3
    return-void
.end method

.method public final S()Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/list/BackDecorItemView;->z:Landroid/view/WindowInsets;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/auris/widget/base/FastLayout;->S()Landroid/view/WindowInsets;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    return-object v0
.end method

.method public final U(Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auris/widget/player/list/BackDecorItemView;->z:Landroid/view/WindowInsets;

    .line 2
    .line 3
    return-void
.end method

.method public final X()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auris/widget/player/list/BackDecorItemView;->v:I

    .line 2
    .line 3
    return v0
.end method

.method public final onFinishInflate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d001d

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auris/widget/base/FastButton;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auris/widget/player/list/BackDecorItemView;->w:Lcom/auris/widget/base/FastButton;

    .line 14
    .line 15
    return-void
.end method

.method public final y0(ILjava/lang/String;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auris/widget/player/list/BackDecorItemView;->v:I

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auris/widget/player/list/BackDecorItemView;->w:Lcom/auris/widget/base/FastButton;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

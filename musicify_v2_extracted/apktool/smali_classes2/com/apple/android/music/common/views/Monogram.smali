.class public Lcom/apple/android/music/common/views/Monogram;
.super Landroid/widget/FrameLayout;
.source "MusicApp"


# static fields
.field public static final synthetic f:I


# instance fields
.field public final a:Lcom/apple/android/music/common/views/CustomTextView;

.field public final b:Lcom/apple/android/music/common/views/CircleView;

.field public final c:I

.field public final d:I

.field public final e:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/Monogram;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/Monogram;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    invoke-static {p3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p3

    const v0, 0x7f0d07a9

    const/4 v1, 0x1

    invoke-virtual {p3, v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    const p3, 0x7f0a065a

    .line 5
    invoke-virtual {p0, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Lcom/apple/android/music/common/views/CustomTextView;

    iput-object p3, p0, Lcom/apple/android/music/common/views/Monogram;->a:Lcom/apple/android/music/common/views/CustomTextView;

    const p3, 0x7f0a0659

    .line 6
    invoke-virtual {p0, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Lcom/apple/android/music/common/views/CircleView;

    iput-object p3, p0, Lcom/apple/android/music/common/views/Monogram;->b:Lcom/apple/android/music/common/views/CircleView;

    if-eqz p2, :cond_1

    .line 7
    sget-object p3, Lcom/apple/android/music/P0;->l:[I

    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 p3, 0x5

    const/4 v0, 0x0

    .line 8
    invoke-virtual {p2, p3, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    iput-boolean p3, p0, Lcom/apple/android/music/common/views/Monogram;->e:Z

    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p3, 0x7f060452

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    const/4 p3, 0x4

    invoke-virtual {p2, p3, p1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/common/views/Monogram;->c:I

    .line 10
    invoke-virtual {p2, v0, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/common/views/Monogram;->d:I

    .line 11
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p1

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v1, 0x7f0700e4

    invoke-virtual {p3, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p3

    const/4 v1, 0x3

    invoke-virtual {p2, v1, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f0700e5

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    const/4 v2, 0x2

    invoke-virtual {p2, v2, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v1

    .line 14
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 15
    iget-object p2, p0, Lcom/apple/android/music/common/views/Monogram;->a:Lcom/apple/android/music/common/views/CustomTextView;

    iget v2, p0, Lcom/apple/android/music/common/views/Monogram;->c:I

    invoke-virtual {p2, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 16
    iget-object p2, p0, Lcom/apple/android/music/common/views/Monogram;->a:Lcom/apple/android/music/common/views/CustomTextView;

    int-to-float v1, v1

    invoke-virtual {p2, v0, v1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 17
    iget p2, p0, Lcom/apple/android/music/common/views/Monogram;->d:I

    if-eqz p2, :cond_0

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/common/views/Monogram;->b:Lcom/apple/android/music/common/views/CircleView;

    invoke-virtual {v0, p2}, Lcom/apple/android/music/common/views/CircleView;->setColor(I)V

    .line 19
    iget-object p2, p0, Lcom/apple/android/music/common/views/Monogram;->b:Lcom/apple/android/music/common/views/CircleView;

    invoke-virtual {p2, p3}, Lcom/apple/android/music/common/views/CircleView;->setRadius(I)V

    .line 20
    iget-object p0, p0, Lcom/apple/android/music/common/views/Monogram;->b:Lcom/apple/android/music/common/views/CircleView;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/CircleView;->setStroke(I)V

    return-void

    .line 21
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/Monogram;->b:Lcom/apple/android/music/common/views/CircleView;

    const/16 p1, 0x8

    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/utils/i;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, 0x0

    .line 11
    if-le v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :goto_0
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/Monogram;->e:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/common/views/Monogram;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    invoke-static {v0}, LB2/f;->a(Landroid/widget/TextView;)Lv2/b$a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {p1, v1}, Lv2/b;->a(Ljava/lang/CharSequence;Lv2/b$a;)Lv2/b$b;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v0, p1}, Lq/A;->setTextFuture(Ljava/util/concurrent/Future;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/views/Monogram;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/common/views/Monogram;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    iget p1, p0, Lcom/apple/android/music/common/views/Monogram;->d:I

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/common/views/Monogram;->b:Lcom/apple/android/music/common/views/CircleView;

    .line 59
    .line 60
    invoke-virtual {p0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method public getText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/Monogram;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    invoke-virtual {p0}, Lq/A;->getText()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public setInitialsSize(F)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/Monogram;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0, p1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setUserName(Ljava/lang/CharSequence;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 2
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/Monogram;->a(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public setUserName(Ljava/lang/String;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/Monogram;->a(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

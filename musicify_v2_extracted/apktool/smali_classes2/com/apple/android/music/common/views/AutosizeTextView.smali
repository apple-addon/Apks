.class public Lcom/apple/android/music/common/views/AutosizeTextView;
.super Lcom/apple/android/music/common/views/CustomTextView;
.source "MusicApp"


# instance fields
.field public W:Landroid/text/Spanned;

.field public final a0:Lcom/apple/android/music/utils/w;

.field public b0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/AutosizeTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/AutosizeTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/views/CustomTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, 0x0

    .line 4
    iput-boolean p3, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->b0:Z

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    const v0, 0x7f070404

    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p3

    if-eqz p2, :cond_0

    .line 6
    sget-object v0, Lcom/apple/android/music/P0;->b:[I

    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x1

    .line 7
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p3

    .line 8
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextSize()F

    move-result p1

    .line 10
    new-instance p2, Lcom/apple/android/music/utils/w;

    invoke-direct {p2, p3, p1}, Lcom/apple/android/music/utils/w;-><init>(FF)V

    iput-object p2, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->a0:Lcom/apple/android/music/utils/w;

    .line 11
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    move-result-object p1

    invoke-virtual {p1}, Landroid/graphics/Paint;->descent()F

    move-result p1

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-virtual {p0, p1, p2}, Landroid/widget/TextView;->setLineSpacing(FF)V

    return-void
.end method


# virtual methods
.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lq/A;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->W:Landroid/text/Spanned;

    .line 7
    .line 8
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object p2, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->a0:Lcom/apple/android/music/utils/w;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2, p0}, Lcom/apple/android/music/utils/w;->b(Landroid/widget/TextView;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->b0:Z

    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/common/views/b;

    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/common/views/b;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-virtual {p2, p0}, Lcom/apple/android/music/utils/w;->c(Landroid/widget/TextView;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public setCompactTextAlternative(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const-string p1, ""

    .line 5
    .line 6
    :goto_0
    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->W:Landroid/text/Spanned;

    .line 11
    .line 12
    return-void
.end method

.method public setMaxTextSize(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->a0:Lcom/apple/android/music/utils/w;

    .line 2
    .line 3
    iput p1, p0, Lcom/apple/android/music/utils/w;->a:F

    .line 4
    .line 5
    return-void
.end method

.method public setMinTextSize(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->a0:Lcom/apple/android/music/utils/w;

    .line 2
    .line 3
    iput p1, p0, Lcom/apple/android/music/utils/w;->b:F

    .line 4
    .line 5
    return-void
.end method

.method public final setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->b0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/common/views/AutosizeTextView;->W:Landroid/text/Spanned;

    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/views/CustomTextView;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/views/CustomTextView;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

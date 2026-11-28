.class public Lcom/auraudio/music/dingfang/MoreTextView;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# instance fields
.field protected containerView:Landroid/widget/LinearLayout;

.field protected contentView:Landroid/widget/TextView;

.field public defaultLine:I

.field public defaultTextColor:I

.field public defaultTextSize:I

.field private deltaHeight:I

.field protected expandView:Landroid/widget/ImageView;

.field private expanding:Z

.field protected maxLine:I

.field protected text:Ljava/lang/String;

.field protected textColor:I

.field protected textSize:F

.field protected titleView:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0603e2

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->defaultTextColor:I

    .line 16
    .line 17
    const/16 v0, 0xc

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->defaultTextSize:I

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    iput v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->defaultLine:I

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->deltaHeight:I

    .line 26
    .line 27
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->expanding:Z

    .line 28
    .line 29
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const v1, 0x7f0d0115

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/LinearLayout;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->containerView:Landroid/widget/LinearLayout;

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/MoreTextView;->initalize()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/dingfang/MoreTextView;->initWithAttrs(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/dingfang/MoreTextView;->bindListener()V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->containerView:Landroid/widget/LinearLayout;

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/MoreTextView;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->expanding:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/dingfang/MoreTextView;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->expanding:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/MoreTextView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->deltaHeight:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/dingfang/MoreTextView;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->deltaHeight:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/MoreTextView;Landroid/widget/TextView;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MoreTextView;->getTextViewHeight(Landroid/widget/TextView;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static dip2px(Landroid/content/Context;F)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    mul-float p1, p1, p0

    .line 12
    .line 13
    const/high16 p0, 0x3f000000    # 0.5f

    .line 14
    .line 15
    add-float/2addr p1, p0

    .line 16
    float-to-int p0, p1

    .line 17
    return p0
.end method

.method private getTextViewHeight(Landroid/widget/TextView;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroid/widget/TextView;->getLineCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Landroid/text/Layout;->getLineTop(I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundPaddingTop()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Landroid/widget/TextView;->getCompoundPaddingBottom()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    add-int/2addr v1, p1

    .line 22
    add-int/2addr v0, v1

    .line 23
    return v0
.end method


# virtual methods
.method public bindListener()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/MoreTextView$2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/MoreTextView$2;-><init>(Lcom/auraudio/music/dingfang/MoreTextView;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bindTextView(IFILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/auraudio/music/dingfang/MoreTextView;->containerView:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    const v0, 0x7f0603e2

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->contentView:Landroid/widget/TextView;

    .line 14
    .line 15
    invoke-virtual {p1, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->contentView:Landroid/widget/TextView;

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    const p4, 0x3fcccccd    # 1.6f

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2, p4}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->contentView:Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 30
    .line 31
    .line 32
    new-instance p1, Lcom/auraudio/music/dingfang/MoreTextView$1;

    .line 33
    .line 34
    invoke-direct {p1, p0, p3}, Lcom/auraudio/music/dingfang/MoreTextView$1;-><init>(Lcom/auraudio/music/dingfang/MoreTextView;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public getTextView()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->contentView:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object v0
.end method

.method public initWithAttrs(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/R$styleable;->MoreTextStyle:[I

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x2

    .line 8
    iget v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->defaultTextColor:I

    .line 9
    .line 10
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    const/4 v0, 0x3

    .line 15
    iget v1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->defaultTextSize:I

    .line 16
    .line 17
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    int-to-float v0, v0

    .line 22
    iput v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->textSize:F

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iget v1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->defaultLine:I

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->maxLine:I

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->text:Ljava/lang/String;

    .line 39
    .line 40
    iget v1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->textSize:F

    .line 41
    .line 42
    iget v2, p0, Lcom/auraudio/music/dingfang/MoreTextView;->maxLine:I

    .line 43
    .line 44
    invoke-virtual {p0, p2, v1, v2, v0}, Lcom/auraudio/music/dingfang/MoreTextView;->bindTextView(IFILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public initalize()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x5

    .line 6
    invoke-virtual {p0, v0}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->containerView:Landroid/widget/LinearLayout;

    .line 10
    .line 11
    const v1, 0x7f0a0581

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroid/widget/TextView;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->contentView:Landroid/widget/TextView;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->containerView:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    const v1, 0x7f0a0582

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/TextView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->titleView:Landroid/widget/TextView;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->containerView:Landroid/widget/LinearLayout;

    .line 36
    .line 37
    const v1, 0x7f0a0580

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/ImageView;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->expandView:Landroid/widget/ImageView;

    .line 47
    .line 48
    return-void
.end method

.method public setText(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->contentView:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->expandView:Landroid/widget/ImageView;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->contentView:Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/TextView;->getLineCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget v1, p0, Lcom/auraudio/music/dingfang/MoreTextView;->maxLine:I

    .line 15
    .line 16
    if-le v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v0, 0x8

    .line 21
    .line 22
    :goto_0
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MoreTextView;->titleView:Landroid/widget/TextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

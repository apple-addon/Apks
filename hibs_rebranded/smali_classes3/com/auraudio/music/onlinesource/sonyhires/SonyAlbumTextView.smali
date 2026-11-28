.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# instance fields
.field public a:Landroid/widget/LinearLayout;

.field public b:Landroid/widget/TextView;

.field public c:Landroid/widget/ImageView;

.field public d:I

.field public e:F

.field public f:I

.field public g:Ljava/lang/String;

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x1000000

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->h:I

    .line 7
    .line 8
    const/16 v0, 0xc

    .line 9
    .line 10
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->i:I

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->j:I

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->k:I

    .line 17
    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->l:Z

    .line 19
    .line 20
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const v1, 0x7f0d028c

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/widget/LinearLayout;

    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->a:Landroid/widget/LinearLayout;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->k()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->j(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->f()V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->a:Landroid/widget/LinearLayout;

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->l:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic c(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->k:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic e(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;Landroid/widget/TextView;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->i(Landroid/widget/TextView;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static h(Landroid/content/Context;F)I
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


# virtual methods
.method public f()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public g(IFILjava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p1, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    const p4, 0x3fcccccd    # 1.6f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2, p4}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 18
    .line 19
    .line 20
    new-instance p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$a;

    .line 21
    .line 22
    invoke-direct {p1, p0, p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getTextView()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(Landroid/widget/TextView;)I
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

.method public j(Landroid/content/Context;Landroid/util/AttributeSet;)V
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
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->h:I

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
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->i:I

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
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->e:F

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->j:I

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->f:I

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->g:Ljava/lang/String;

    .line 39
    .line 40
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->e:F

    .line 41
    .line 42
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->f:I

    .line 43
    .line 44
    invoke-virtual {p0, p2, v1, v2, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->g(IFILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public k()V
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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->a:Landroid/widget/LinearLayout;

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
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->a:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    const v1, 0x7f0a0580

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/ImageView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->c:Landroid/widget/ImageView;

    .line 34
    .line 35
    return-void
.end method

.method public setText(Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->c:Landroid/widget/ImageView;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->b:Landroid/widget/TextView;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/TextView;->getLineCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumTextView;->f:I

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

.class public Lcom/auraudio/music/widget/CodeView;
.super Landroid/widget/RelativeLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/widget/CodeView$b;
    }
.end annotation


# instance fields
.field public a:[Landroid/widget/TextView;

.field public b:Lcom/auraudio/music/widget/CodeEditText;

.field public c:I

.field public d:F

.field public e:I

.field public f:I

.field public g:Landroid/graphics/drawable/Drawable;

.field public h:Landroid/graphics/drawable/Drawable;

.field public i:Z

.field public j:F

.field public k:I

.field public final l:Ljava/lang/StringBuilder;

.field public m:Lcom/auraudio/music/widget/CodeView$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/widget/CodeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/widget/CodeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/widget/CodeView;->i:Z

    const/4 v1, 0x0

    .line 5
    iput v1, p0, Lcom/auraudio/music/widget/CodeView;->j:F

    .line 6
    iput v0, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/widget/CodeView;->l:Ljava/lang/StringBuilder;

    .line 8
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/widget/CodeView;->g(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/widget/CodeView;Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/widget/CodeView;->j(Landroid/view/View;ILandroid/view/KeyEvent;)Z

    move-result p0

    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/widget/CodeView;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/widget/CodeView;->setText(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/widget/CodeView;)Lcom/auraudio/music/widget/CodeEditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 2
    .line 3
    return-object p0
.end method

.method private setText(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/widget/CodeView;->c:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/widget/CodeView;->a:[Landroid/widget/TextView;

    .line 9
    .line 10
    aget-object v0, v1, v0

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    iget p1, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 16
    .line 17
    add-int/lit8 p1, p1, 0x1

    .line 18
    .line 19
    iput p1, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/widget/CodeView;->l()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/widget/CodeView;->m:Lcom/auraudio/music/widget/CodeView$b;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/widget/CodeView;->getContent()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {p1, v0}, Lcom/auraudio/music/widget/CodeView$b;->onChanged(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method


# virtual methods
.method public d()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/CodeView;->a:[Landroid/widget/TextView;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    if-ge v3, v1, :cond_0

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    const-string v5, ""

    .line 11
    .line 12
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iput v2, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/widget/CodeView;->l()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 7
    .line 8
    iput v0, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/widget/CodeView;->a:[Landroid/widget/TextView;

    .line 11
    .line 12
    aget-object v0, v1, v0

    .line 13
    .line 14
    const-string v1, ""

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/widget/CodeView;->l()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final f(FLandroid/content/Context;)F
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {v0, p1, p2}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final g(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/R$styleable;->CodeView:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, p2, v0, p3, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    const/4 p3, 0x4

    .line 9
    invoke-virtual {p2, p3, p3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    iput p3, p0, Lcom/auraudio/music/widget/CodeView;->c:I

    .line 14
    .line 15
    const/high16 p3, 0x42480000    # 50.0f

    .line 16
    .line 17
    invoke-virtual {p0, p3, p1}, Lcom/auraudio/music/widget/CodeView;->f(FLandroid/content/Context;)F

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    float-to-int p3, p3

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-virtual {p2, v0, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    int-to-float p3, p3

    .line 28
    iput p3, p0, Lcom/auraudio/music/widget/CodeView;->d:F

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    const v0, 0x7f060056

    .line 35
    .line 36
    .line 37
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    const/4 v0, 0x2

    .line 42
    invoke-virtual {p2, v0, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    iput p3, p0, Lcom/auraudio/music/widget/CodeView;->e:I

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    const v0, 0x7f07043c

    .line 53
    .line 54
    .line 55
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    const/4 v0, 0x5

    .line 60
    invoke-virtual {p2, v0, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 61
    .line 62
    .line 63
    move-result p3

    .line 64
    iput p3, p0, Lcom/auraudio/music/widget/CodeView;->f:I

    .line 65
    .line 66
    const/4 p3, 0x1

    .line 67
    invoke-virtual {p2, p3}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    iput-object p3, p0, Lcom/auraudio/music/widget/CodeView;->g:Landroid/graphics/drawable/Drawable;

    .line 72
    .line 73
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    iput-object p3, p0, Lcom/auraudio/music/widget/CodeView;->h:Landroid/graphics/drawable/Drawable;

    .line 78
    .line 79
    const/4 p3, 0x3

    .line 80
    invoke-virtual {p2, p3, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    iput-boolean p3, p0, Lcom/auraudio/music/widget/CodeView;->i:Z

    .line 85
    .line 86
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 87
    .line 88
    .line 89
    iget-object p2, p0, Lcom/auraudio/music/widget/CodeView;->g:Landroid/graphics/drawable/Drawable;

    .line 90
    .line 91
    if-nez p2, :cond_0

    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    const p3, 0x7f0800b0

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    iput-object p2, p0, Lcom/auraudio/music/widget/CodeView;->g:Landroid/graphics/drawable/Drawable;

    .line 105
    .line 106
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/widget/CodeView;->h:Landroid/graphics/drawable/Drawable;

    .line 107
    .line 108
    if-nez p2, :cond_1

    .line 109
    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    const p3, 0x7f0800af

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    iput-object p2, p0, Lcom/auraudio/music/widget/CodeView;->h:Landroid/graphics/drawable/Drawable;

    .line 122
    .line 123
    :cond_1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/CodeView;->i(Landroid/content/Context;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/auraudio/music/widget/CodeView;->h()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/auraudio/music/widget/CodeView;->l()V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public getContent()Ljava/lang/String;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/widget/CodeView;->l:Ljava/lang/StringBuilder;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    invoke-virtual {v1, v0, v2}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/widget/CodeView;->a:[Landroid/widget/TextView;

    .line 17
    .line 18
    array-length v2, v1

    .line 19
    :goto_1
    if-ge v0, v2, :cond_0

    .line 20
    .line 21
    aget-object v3, v1, v0

    .line 22
    .line 23
    iget-object v4, p0, Lcom/auraudio/music/widget/CodeView;->l:Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-virtual {v3}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/widget/CodeView;->l:Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0
.end method

.method public final h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/widget/CodeView$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/CodeView$a;-><init>(Lcom/auraudio/music/widget/CodeView;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/widget/q;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/q;-><init>(Lcom/auraudio/music/widget/CodeView;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/widget/CodeEditText;->setSoftKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final i(Landroid/content/Context;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/widget/CodeView;->c:I

    .line 2
    .line 3
    new-array v0, v0, [Landroid/widget/TextView;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/auraudio/music/widget/CodeView;->a:[Landroid/widget/TextView;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    iget v2, p0, Lcom/auraudio/music/widget/CodeView;->c:I

    .line 10
    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    new-instance v2, Landroid/widget/TextView;

    .line 14
    .line 15
    invoke-direct {v2, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    const/16 v3, 0x11

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 21
    .line 22
    .line 23
    iget v3, p0, Lcom/auraudio/music/widget/CodeView;->e:I

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 26
    .line 27
    .line 28
    iget v3, p0, Lcom/auraudio/music/widget/CodeView;->f:I

    .line 29
    .line 30
    int-to-float v3, v3

    .line 31
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 35
    .line 36
    .line 37
    iget-boolean v3, p0, Lcom/auraudio/music/widget/CodeView;->i:Z

    .line 38
    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    const/16 v3, 0x12

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setInputType(I)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/widget/CodeView;->a:[Landroid/widget/TextView;

    .line 47
    .line 48
    aput-object v2, v3, v1

    .line 49
    .line 50
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Landroid/widget/RelativeLayout$LayoutParams;

    .line 58
    .line 59
    const/16 v3, 0xf

    .line 60
    .line 61
    invoke-virtual {v2, v3}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    .line 62
    .line 63
    .line 64
    iget v3, p0, Lcom/auraudio/music/widget/CodeView;->d:F

    .line 65
    .line 66
    float-to-int v4, v3

    .line 67
    iput v4, v2, Landroid/widget/RelativeLayout$LayoutParams;->width:I

    .line 68
    .line 69
    float-to-int v3, v3

    .line 70
    iput v3, v2, Landroid/widget/RelativeLayout$LayoutParams;->height:I

    .line 71
    .line 72
    add-int/lit8 v1, v1, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    new-instance v1, Lcom/auraudio/music/widget/CodeEditText;

    .line 76
    .line 77
    invoke-direct {v1, p1}, Lcom/auraudio/music/widget/CodeEditText;-><init>(Landroid/content/Context;)V

    .line 78
    .line 79
    .line 80
    iput-object v1, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 81
    .line 82
    invoke-virtual {v1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 91
    .line 92
    const/4 v0, 0x2

    .line 93
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setInputType(I)V

    .line 94
    .line 95
    .line 96
    const p1, 0x7f080164

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/CodeView;->setCursorRes(I)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 103
    .line 104
    const/4 v0, -0x1

    .line 105
    invoke-virtual {p0, p1, v0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    .line 106
    .line 107
    .line 108
    return-void
.end method

.method public final synthetic j(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/16 p1, 0x43

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/widget/CodeView;->e()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public final k()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    int-to-float v0, v0

    .line 16
    iget v1, p0, Lcom/auraudio/music/widget/CodeView;->c:I

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-le v1, v2, :cond_0

    .line 20
    .line 21
    iget v3, p0, Lcom/auraudio/music/widget/CodeView;->d:F

    .line 22
    .line 23
    int-to-float v4, v1

    .line 24
    mul-float v3, v3, v4

    .line 25
    .line 26
    sub-float v3, v0, v3

    .line 27
    .line 28
    sub-int/2addr v1, v2

    .line 29
    int-to-float v1, v1

    .line 30
    div-float/2addr v3, v1

    .line 31
    iput v3, p0, Lcom/auraudio/music/widget/CodeView;->j:F

    .line 32
    .line 33
    :goto_0
    iget v1, p0, Lcom/auraudio/music/widget/CodeView;->c:I

    .line 34
    .line 35
    if-ge v2, v1, :cond_0

    .line 36
    .line 37
    iget v1, p0, Lcom/auraudio/music/widget/CodeView;->d:F

    .line 38
    .line 39
    int-to-float v3, v2

    .line 40
    mul-float v1, v1, v3

    .line 41
    .line 42
    iget v4, p0, Lcom/auraudio/music/widget/CodeView;->j:F

    .line 43
    .line 44
    mul-float v4, v4, v3

    .line 45
    .line 46
    add-float/2addr v1, v4

    .line 47
    iget-object v3, p0, Lcom/auraudio/music/widget/CodeView;->a:[Landroid/widget/TextView;

    .line 48
    .line 49
    aget-object v3, v3, v2

    .line 50
    .line 51
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Landroid/widget/RelativeLayout$LayoutParams;

    .line 56
    .line 57
    float-to-int v1, v1

    .line 58
    iput v1, v3, Landroid/widget/RelativeLayout$LayoutParams;->leftMargin:I

    .line 59
    .line 60
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 64
    .line 65
    float-to-int v0, v0

    .line 66
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setWidth(I)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 70
    .line 71
    iget v1, p0, Lcom/auraudio/music/widget/CodeView;->d:F

    .line 72
    .line 73
    float-to-int v1, v1

    .line 74
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setHeight(I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Landroid/widget/RelativeLayout$LayoutParams;

    .line 84
    .line 85
    const/16 v1, 0xf

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final l()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget v2, p0, Lcom/auraudio/music/widget/CodeView;->c:I

    .line 4
    .line 5
    if-ge v1, v2, :cond_1

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/widget/CodeView;->a:[Landroid/widget/TextView;

    .line 8
    .line 9
    aget-object v2, v2, v1

    .line 10
    .line 11
    iget v3, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    iget-object v3, p0, Lcom/auraudio/music/widget/CodeView;->h:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/widget/CodeView;->g:Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 24
    .line 25
    .line 26
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x1

    .line 30
    if-le v2, v1, :cond_3

    .line 31
    .line 32
    iget v3, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 33
    .line 34
    if-ge v3, v2, :cond_2

    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 37
    .line 38
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setCursorVisible(Z)V

    .line 39
    .line 40
    .line 41
    iget v1, p0, Lcom/auraudio/music/widget/CodeView;->d:F

    .line 42
    .line 43
    const/high16 v2, 0x40000000    # 2.0f

    .line 44
    .line 45
    div-float v2, v1, v2

    .line 46
    .line 47
    iget v3, p0, Lcom/auraudio/music/widget/CodeView;->k:I

    .line 48
    .line 49
    int-to-float v4, v3

    .line 50
    mul-float v4, v4, v1

    .line 51
    .line 52
    add-float/2addr v2, v4

    .line 53
    int-to-float v1, v3

    .line 54
    iget v3, p0, Lcom/auraudio/music/widget/CodeView;->j:F

    .line 55
    .line 56
    mul-float v1, v1, v3

    .line 57
    .line 58
    add-float/2addr v2, v1

    .line 59
    iget-object v1, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 60
    .line 61
    float-to-int v2, v2

    .line 62
    invoke-virtual {v1, v2, v0, v0, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setCursorVisible(Z)V

    .line 69
    .line 70
    .line 71
    :cond_3
    :goto_2
    return-void
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/RelativeLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    iget p1, p0, Lcom/auraudio/music/widget/CodeView;->j:F

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    cmpl-float p1, p1, p2

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/widget/CodeView;->k()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onMeasure(II)V
    .locals 2

    .line 1
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, -0x80000000

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/high16 p2, 0x42a00000    # 80.0f

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, p2, v0}, Lcom/auraudio/music/widget/CodeView;->f(FLandroid/content/Context;)F

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    float-to-int p2, p2

    .line 20
    const/high16 v0, 0x40000000    # 2.0f

    .line 21
    .line 22
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/widget/RelativeLayout;->onMeasure(II)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public setCursorRes(I)V
    .locals 2
    .param p1    # I
        .annotation build Lf/v;
        .end annotation
    .end param

    .line 1
    :try_start_0
    const-class v0, Landroid/widget/TextView;

    .line 2
    .line 3
    const-string v1, "mCursorDrawableRes"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/widget/CodeView;->b:Lcom/auraudio/music/widget/CodeEditText;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, v1, p1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    :catch_0
    return-void
.end method

.method public setOnTextChangedListener(Lcom/auraudio/music/widget/CodeView$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/CodeView;->m:Lcom/auraudio/music/widget/CodeView$b;

    .line 2
    .line 3
    return-void
.end method

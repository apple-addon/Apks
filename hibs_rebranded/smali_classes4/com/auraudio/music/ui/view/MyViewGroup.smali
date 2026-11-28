.class public Lcom/auraudio/music/ui/view/MyViewGroup;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# static fields
.field public static l:I


# instance fields
.field public a:Lcom/auraudio/music/ui/view/BackgroundView;

.field public b:Lcom/auraudio/music/ui/view/LineView;

.field public c:Landroid/widget/Button;

.field public d:Landroid/widget/TextView;

.field public e:Ljava/lang/String;

.field public f:Z

.field public final g:[I

.field public h:[Ljava/lang/String;

.field public i:Landroid/content/Context;

.field public j:I

.field public k:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/view/MyViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/view/MyViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 6

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    const-string p2, "%sHz  |  %sdB  |  \u9891\u5bbd%s"

    iput-object p2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->e:Ljava/lang/String;

    const/4 p2, 0x0

    .line 5
    iput-boolean p2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->f:Z

    const/16 p3, 0xc

    .line 6
    new-array v0, p3, [I

    fill-array-data v0, :array_0

    iput-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->g:[I

    .line 7
    const-string v0, "0"

    const-string v1, "0.6"

    filled-new-array {v0, v0, v1}, [Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->h:[Ljava/lang/String;

    .line 8
    new-instance v2, Lcom/auraudio/music/ui/view/BackgroundView;

    invoke-direct {v2, p1}, Lcom/auraudio/music/ui/view/BackgroundView;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->a:Lcom/auraudio/music/ui/view/BackgroundView;

    .line 9
    new-instance v2, Lcom/auraudio/music/ui/view/LineView;

    invoke-direct {v2, p1}, Lcom/auraudio/music/ui/view/LineView;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    .line 10
    const-string v2, "window"

    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/WindowManager;

    .line 11
    invoke-interface {v2}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Display;->getWidth()I

    move-result v2

    .line 12
    div-int/lit8 v3, v2, 0xc

    sput v3, Lcom/auraudio/music/ui/view/MyViewGroup;->l:I

    .line 13
    iget-object v3, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->a:Lcom/auraudio/music/ui/view/BackgroundView;

    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 14
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v4, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->a:Lcom/auraudio/music/ui/view/BackgroundView;

    invoke-virtual {v4}, Lcom/auraudio/music/ui/view/BackgroundView;->getBackgroundHeight()I

    move-result v4

    const/16 v5, 0x11

    invoke-direct {v3, v2, v4, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 15
    iget-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    invoke-virtual {p0, v2, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 16
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    const/high16 v3, 0x41400000    # 12.0f

    .line 17
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 18
    iget-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    const/4 v3, -0x1

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 19
    iget-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    iget-object v3, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->e:Ljava/lang/String;

    const/4 v4, 0x3

    new-array v4, v4, [Ljava/lang/Object;

    aput-object v0, v4, p2

    const/4 v5, 0x1

    aput-object v0, v4, v5

    const/4 v0, 0x2

    aput-object v1, v4, v0

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setLines(I)V

    const/high16 v0, 0x41200000    # 10.0f

    .line 21
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/view/MyViewGroup;->k(Landroid/content/Context;F)I

    move-result v0

    const/high16 v1, 0x40c00000    # 6.0f

    .line 22
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/view/MyViewGroup;->k(Landroid/content/Context;F)I

    move-result p1

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    invoke-virtual {v1, p3, v0, p2, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 24
    iget-object p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 25
    iget-object p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/ui/view/MyViewGroup$a;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/view/MyViewGroup$a;-><init>(Lcom/auraudio/music/ui/view/MyViewGroup;)V

    invoke-virtual {p1, p2}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 26
    iget-object p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    new-instance p2, Lcom/auraudio/music/ui/view/MyViewGroup$b;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/view/MyViewGroup$b;-><init>(Lcom/auraudio/music/ui/view/MyViewGroup;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    new-instance p2, Lcom/auraudio/music/ui/view/MyViewGroup$c;

    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/view/MyViewGroup$c;-><init>(Lcom/auraudio/music/ui/view/MyViewGroup;)V

    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/view/LineView;->setOnPointMoveListener(Lcom/auraudio/music/ui/view/LineView$a;)V

    return-void

    :array_0
    .array-data 4
        0x0
        0x1e
        0x32
        0x64
        0xc8
        0x1f4
        0x3e8
        0x7d0
        0xfa0
        0x1770
        0x2710
        0x3e80
    .end array-data
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/view/MyViewGroup;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/view/MyViewGroup;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->j:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/view/MyViewGroup;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->k:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/view/MyViewGroup;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->i:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/view/MyViewGroup;)[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->h:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/view/MyViewGroup;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/view/MyViewGroup;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/MyViewGroup;->i(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lcom/auraudio/music/ui/view/MyViewGroup;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/MyViewGroup;->j(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static k(Landroid/content/Context;F)I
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
.method public getDataList()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "[F>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/LineView;->getPointList()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getLineIndex()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/LineView;->getLineIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getShowDbY()[I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->a:Lcom/auraudio/music/ui/view/BackgroundView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/BackgroundView;->getShowDbY()[I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSingerIndex()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/LineView;->getSingerIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getTextValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final i(I)Ljava/lang/String;
    .locals 8

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "valueX="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, "\u5355\u4f4d\u503c\uff1a"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    sget v2, Lcom/auraudio/music/ui/view/MyViewGroup;->l:I

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->g:[I

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    aget v3, v1, v2

    .line 37
    .line 38
    array-length v4, v1

    .line 39
    add-int/lit8 v4, v4, -0x1

    .line 40
    .line 41
    aget v1, v1, v4

    .line 42
    .line 43
    sget v4, Lcom/auraudio/music/ui/view/MyViewGroup;->l:I

    .line 44
    .line 45
    div-int v4, p1, v4

    .line 46
    .line 47
    new-instance v5, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v6, " \u7d22\u5f15\u5757 \uff1a"

    .line 53
    .line 54
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v0, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/16 v5, 0xb

    .line 68
    .line 69
    if-lez v4, :cond_0

    .line 70
    .line 71
    if-ge v4, v5, :cond_0

    .line 72
    .line 73
    iget-object v1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->g:[I

    .line 74
    .line 75
    aget v3, v1, v4

    .line 76
    .line 77
    add-int/lit8 v5, v4, 0x1

    .line 78
    .line 79
    aget v1, v1, v5

    .line 80
    .line 81
    sub-int v5, v1, v3

    .line 82
    .line 83
    const-string v6, "-----------------start------------------"

    .line 84
    .line 85
    invoke-virtual {v0, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    new-instance v6, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v7, "\u7d22\u5f15\u503c\uff1a"

    .line 94
    .line 95
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v7, "\u6700\u5c0f\u503c\uff1a"

    .line 102
    .line 103
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v7, "\u6700\u5927\u503c\uff1a"

    .line 110
    .line 111
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v1, "unit="

    .line 118
    .line 119
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    sget v1, Lcom/auraudio/music/ui/view/MyViewGroup;->l:I

    .line 133
    .line 134
    mul-int v4, v4, v1

    .line 135
    .line 136
    sub-int/2addr p1, v4

    .line 137
    invoke-static {p1, v1}, LP6/P0;->a(II)D

    .line 138
    .line 139
    .line 140
    move-result-wide v6

    .line 141
    new-instance p1, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    const-string v1, "\u767e\u5206\u6bd4\uff1a"

    .line 147
    .line 148
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    new-instance p1, Ljava/math/BigDecimal;

    .line 162
    .line 163
    int-to-double v4, v5

    .line 164
    mul-double v6, v6, v4

    .line 165
    .line 166
    invoke-direct {p1, v6, v7}, Ljava/math/BigDecimal;-><init>(D)V

    .line 167
    .line 168
    .line 169
    const/4 v1, 0x4

    .line 170
    invoke-virtual {p1, v2, v1}, Ljava/math/BigDecimal;->setScale(II)Ljava/math/BigDecimal;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {p1}, Ljava/math/BigDecimal;->doubleValue()D

    .line 175
    .line 176
    .line 177
    move-result-wide v1

    .line 178
    new-instance p1, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    const-string v4, "\u7ed3\u679c\uff1a"

    .line 184
    .line 185
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    const-string p1, "------------------end-----------------"

    .line 199
    .line 200
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    int-to-double v3, v3

    .line 204
    add-double/2addr v3, v1

    .line 205
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    return-object p1

    .line 210
    :cond_0
    if-nez v4, :cond_1

    .line 211
    .line 212
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    return-object p1

    .line 217
    :cond_1
    if-ne v4, v5, :cond_2

    .line 218
    .line 219
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    return-object p1

    .line 224
    :cond_2
    const-string p1, "0"

    .line 225
    .line 226
    return-object p1
.end method

.method public final j(I)Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->a:Lcom/auraudio/music/ui/view/BackgroundView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/BackgroundView;->getBackgroundHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "valueY="

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    if-eqz p1, :cond_4

    .line 30
    .line 31
    div-int/lit8 v2, v0, 0x2

    .line 32
    .line 33
    if-lt p1, v2, :cond_0

    .line 34
    .line 35
    sub-int/2addr p1, v2

    .line 36
    neg-int p1, p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    if-ge p1, v2, :cond_1

    .line 39
    .line 40
    sub-int p1, v2, p1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 p1, 0x0

    .line 44
    :goto_0
    mul-int/lit8 p1, p1, 0x1e

    .line 45
    .line 46
    div-int/2addr p1, v0

    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v2, "dB="

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    const/16 v1, 0xf

    .line 72
    .line 73
    if-gt v0, v1, :cond_2

    .line 74
    .line 75
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :cond_2
    if-le p1, v1, :cond_3

    .line 81
    .line 82
    const-string p1, "15"

    .line 83
    .line 84
    return-object p1

    .line 85
    :cond_3
    const-string p1, "-15"

    .line 86
    .line 87
    return-object p1

    .line 88
    :cond_4
    const-string p1, "0"

    .line 89
    .line 90
    return-object p1
.end method

.method public l(Ljava/util/ArrayList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "LH4/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/MyViewGroup;->s()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, LH4/e;

    .line 14
    .line 15
    invoke-virtual {v1}, LH4/e;->d()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/view/LineView;->h(Ljava/util/ArrayList;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public m(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->i:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method

.method public n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->h:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v2, v0, v1

    .line 5
    .line 6
    const/4 v3, 0x1

    .line 7
    aget-object v4, v0, v3

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    aget-object v0, v0, v4

    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const-string v0, ""

    .line 21
    .line 22
    if-eq p1, v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->e:Ljava/lang/String;

    .line 27
    .line 28
    const/4 v5, 0x3

    .line 29
    new-array v5, v5, [Ljava/lang/Object;

    .line 30
    .line 31
    aput-object p1, v5, v1

    .line 32
    .line 33
    aput-object p2, v5, v3

    .line 34
    .line 35
    aput-object p3, v5, v4

    .line 36
    .line 37
    invoke-static {v2, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public o()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->i:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "equalizer"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->f:Z

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iput-boolean v3, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->f:Z

    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/MyViewGroup;->o()V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->f:Z

    .line 5
    .line 6
    return p1
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onMeasure(II)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, Landroid/view/View;->measure(II)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public p()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/LineView;->l()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/view/LineView;->k(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public r(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/view/LineView;->n(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public s()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->b:Lcom/auraudio/music/ui/view/LineView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/view/LineView;->o()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->d:Landroid/widget/TextView;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/view/MyViewGroup;->e:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    new-array v2, v2, [Ljava/lang/Object;

    .line 12
    .line 13
    const-string v3, "0"

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    aput-object v3, v2, v4

    .line 17
    .line 18
    const/4 v4, 0x1

    .line 19
    aput-object v3, v2, v4

    .line 20
    .line 21
    const-string v3, "1"

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    aput-object v3, v2, v4

    .line 25
    .line 26
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

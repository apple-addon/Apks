.class public abstract Landroidx/recyclerview/widget/p$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "d"
.end annotation


# static fields
.field public static final b:Landroidx/recyclerview/widget/p$d$a;

.field public static final c:Landroidx/recyclerview/widget/p$d$b;


# instance fields
.field public a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/p$d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/recyclerview/widget/p$d;->b:Landroidx/recyclerview/widget/p$d$a;

    .line 7
    .line 8
    new-instance v0, Landroidx/recyclerview/widget/p$d$b;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Landroidx/recyclerview/widget/p$d;->c:Landroidx/recyclerview/widget/p$d$b;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/recyclerview/widget/p$d;->a:I

    .line 6
    .line 7
    return-void
.end method

.method public static d(II)I
    .locals 3

    .line 1
    const v0, 0x303030

    .line 2
    .line 3
    .line 4
    and-int v1, p0, v0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    return p0

    .line 9
    :cond_0
    not-int v2, v1

    .line 10
    and-int/2addr p0, v2

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    shr-int/lit8 p1, v1, 0x2

    .line 14
    .line 15
    :goto_0
    or-int/2addr p0, p1

    .line 16
    return p0

    .line 17
    :cond_1
    shr-int/lit8 p1, v1, 0x1

    .line 18
    .line 19
    const v1, -0x303031

    .line 20
    .line 21
    .line 22
    and-int/2addr v1, p1

    .line 23
    or-int/2addr p0, v1

    .line 24
    and-int/2addr p1, v0

    .line 25
    shr-int/lit8 p1, p1, 0x2

    .line 26
    .line 27
    goto :goto_0
.end method

.method public static e(II)I
    .locals 3

    .line 1
    const v0, 0xc0c0c

    .line 2
    .line 3
    .line 4
    and-int v1, p0, v0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    return p0

    .line 9
    :cond_0
    not-int v2, v1

    .line 10
    and-int/2addr p0, v2

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    shl-int/lit8 p1, v1, 0x2

    .line 14
    .line 15
    :goto_0
    or-int/2addr p0, p1

    .line 16
    return p0

    .line 17
    :cond_1
    shl-int/lit8 p1, v1, 0x1

    .line 18
    .line 19
    const v1, -0xc0c0d

    .line 20
    .line 21
    .line 22
    and-int/2addr v1, p1

    .line 23
    or-int/2addr p0, v1

    .line 24
    and-int/2addr p1, v0

    .line 25
    shl-int/lit8 p1, p1, 0x2

    .line 26
    .line 27
    goto :goto_0
.end method

.method public static n(II)I
    .locals 1

    .line 1
    or-int v0, p1, p0

    .line 2
    .line 3
    shl-int/lit8 p1, p1, 0x8

    .line 4
    .line 5
    or-int/2addr p1, v0

    .line 6
    shl-int/lit8 p0, p0, 0x10

    .line 7
    .line 8
    or-int/2addr p0, p1

    .line 9
    return p0
.end method


# virtual methods
.method public a(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public b(Landroidx/recyclerview/widget/RecyclerView$D;Ljava/util/ArrayList;II)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 11
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnknownNullness"
        }
    .end annotation

    .line 1
    iget-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    add-int/2addr p0, p3

    .line 8
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/2addr v0, p4

    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    sub-int v1, p3, v1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    sub-int v2, p4, v2

    .line 26
    .line 27
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, -0x1

    .line 33
    const/4 v6, 0x0

    .line 34
    :goto_0
    if-ge v6, v3, :cond_4

    .line 35
    .line 36
    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    check-cast v7, Landroidx/recyclerview/widget/RecyclerView$D;

    .line 41
    .line 42
    if-lez v1, :cond_0

    .line 43
    .line 44
    iget-object v8, v7, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 45
    .line 46
    invoke-virtual {v8}, Landroid/view/View;->getRight()I

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    sub-int/2addr v8, p0

    .line 51
    if-gez v8, :cond_0

    .line 52
    .line 53
    iget-object v9, v7, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 54
    .line 55
    invoke-virtual {v9}, Landroid/view/View;->getRight()I

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    .line 60
    .line 61
    .line 62
    move-result v10

    .line 63
    if-le v9, v10, :cond_0

    .line 64
    .line 65
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    if-le v8, v5, :cond_0

    .line 70
    .line 71
    move-object v4, v7

    .line 72
    move v5, v8

    .line 73
    :cond_0
    if-gez v1, :cond_1

    .line 74
    .line 75
    iget-object v8, v7, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 76
    .line 77
    invoke-virtual {v8}, Landroid/view/View;->getLeft()I

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    sub-int/2addr v8, p3

    .line 82
    if-lez v8, :cond_1

    .line 83
    .line 84
    iget-object v9, v7, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 85
    .line 86
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    if-ge v9, v10, :cond_1

    .line 95
    .line 96
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    if-le v8, v5, :cond_1

    .line 101
    .line 102
    move-object v4, v7

    .line 103
    move v5, v8

    .line 104
    :cond_1
    if-gez v2, :cond_2

    .line 105
    .line 106
    iget-object v8, v7, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 107
    .line 108
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    sub-int/2addr v8, p4

    .line 113
    if-lez v8, :cond_2

    .line 114
    .line 115
    iget-object v9, v7, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 116
    .line 117
    invoke-virtual {v9}, Landroid/view/View;->getTop()I

    .line 118
    .line 119
    .line 120
    move-result v9

    .line 121
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    if-ge v9, v10, :cond_2

    .line 126
    .line 127
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    if-le v8, v5, :cond_2

    .line 132
    .line 133
    move-object v4, v7

    .line 134
    move v5, v8

    .line 135
    :cond_2
    if-lez v2, :cond_3

    .line 136
    .line 137
    iget-object v8, v7, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 138
    .line 139
    invoke-virtual {v8}, Landroid/view/View;->getBottom()I

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    sub-int/2addr v8, v0

    .line 144
    if-gez v8, :cond_3

    .line 145
    .line 146
    iget-object v9, v7, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 147
    .line 148
    invoke-virtual {v9}, Landroid/view/View;->getBottom()I

    .line 149
    .line 150
    .line 151
    move-result v9

    .line 152
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    if-le v9, v10, :cond_3

    .line 157
    .line 158
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    if-le v8, v5, :cond_3

    .line 163
    .line 164
    move-object v4, v7

    .line 165
    move v5, v8

    .line 166
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_4
    return-object v4
.end method

.method public c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 1

    .line 1
    iget-object p0, p2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 2
    .line 3
    const p1, 0x7f0a06a8

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    instance-of v0, p2, Ljava/lang/Float;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p2, Ljava/lang/Float;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 21
    .line 22
    invoke-static {p0, p2}, Lx2/E$d;->k(Landroid/view/View;F)V

    .line 23
    .line 24
    .line 25
    :cond_0
    const/4 p2, 0x0

    .line 26
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public f(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I
.end method

.method public h(F)F
    .locals 0

    .line 1
    return p1
.end method

.method public i(Landroidx/recyclerview/widget/RecyclerView$D;)F
    .locals 0

    .line 1
    const/high16 p0, 0x3f000000    # 0.5f

    .line 2
    .line 3
    return p0
.end method

.method public j(F)F
    .locals 0

    .line 1
    return p1
.end method

.method public k(Landroidx/recyclerview/widget/RecyclerView;IIIJ)I
    .locals 2

    .line 1
    iget p4, p0, Landroidx/recyclerview/widget/p$d;->a:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-ne p4, v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const p4, 0x7f0701c4

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Landroidx/recyclerview/widget/p$d;->a:I

    .line 18
    .line 19
    :cond_0
    iget p0, p0, Landroidx/recyclerview/widget/p$d;->a:I

    .line 20
    .line 21
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    int-to-float p4, p3

    .line 26
    invoke-static {p4}, Ljava/lang/Math;->signum(F)F

    .line 27
    .line 28
    .line 29
    move-result p4

    .line 30
    float-to-int p4, p4

    .line 31
    int-to-float p1, p1

    .line 32
    const/high16 v1, 0x3f800000    # 1.0f

    .line 33
    .line 34
    mul-float/2addr p1, v1

    .line 35
    int-to-float p2, p2

    .line 36
    div-float/2addr p1, p2

    .line 37
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    mul-int/2addr p4, p0

    .line 42
    int-to-float p0, p4

    .line 43
    sget-object p2, Landroidx/recyclerview/widget/p$d;->c:Landroidx/recyclerview/widget/p$d$b;

    .line 44
    .line 45
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/p$d$b;->getInterpolation(F)F

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    mul-float/2addr p1, p0

    .line 50
    float-to-int p0, p1

    .line 51
    const-wide/16 p1, 0x7d0

    .line 52
    .line 53
    cmp-long p1, p5, p1

    .line 54
    .line 55
    if-lez p1, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    long-to-float p1, p5

    .line 59
    const/high16 p2, 0x44fa0000    # 2000.0f

    .line 60
    .line 61
    div-float v1, p1, p2

    .line 62
    .line 63
    :goto_0
    int-to-float p0, p0

    .line 64
    sget-object p1, Landroidx/recyclerview/widget/p$d;->b:Landroidx/recyclerview/widget/p$d$a;

    .line 65
    .line 66
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/p$d$a;->getInterpolation(F)F

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    mul-float/2addr p1, p0

    .line 71
    float-to-int p0, p1

    .line 72
    if-nez p0, :cond_3

    .line 73
    .line 74
    if-lez p3, :cond_2

    .line 75
    .line 76
    const/4 p0, 0x1

    .line 77
    return p0

    .line 78
    :cond_2
    return v0

    .line 79
    :cond_3
    return p0
.end method

.method public l()Z
    .locals 0

    .line 1
    instance-of p0, p0, Ld9/e;

    .line 2
    .line 3
    xor-int/lit8 p0, p0, 0x1

    .line 4
    .line 5
    return p0
.end method

.method public m()Z
    .locals 0

    .line 1
    instance-of p0, p0, Ld9/e;

    .line 2
    .line 3
    xor-int/lit8 p0, p0, 0x1

    .line 4
    .line 5
    return p0
.end method

.method public o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V
    .locals 3

    .line 1
    iget-object p0, p3, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 2
    .line 3
    if-eqz p7, :cond_3

    .line 4
    .line 5
    const p1, 0x7f0a06a8

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    if-nez p3, :cond_3

    .line 13
    .line 14
    sget-object p3, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 15
    .line 16
    invoke-static {p0}, Lx2/E$d;->d(Landroid/view/View;)F

    .line 17
    .line 18
    .line 19
    move-result p3

    .line 20
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result p6

    .line 28
    const/4 p7, 0x0

    .line 29
    const/4 v0, 0x0

    .line 30
    :goto_0
    if-ge v0, p6, :cond_2

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-ne v1, p0, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    sget-object v2, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 40
    .line 41
    invoke-static {v1}, Lx2/E$d;->d(Landroid/view/View;)F

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    cmpl-float v2, v1, p7

    .line 46
    .line 47
    if-lez v2, :cond_1

    .line 48
    .line 49
    move p7, v1

    .line 50
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/high16 p2, 0x3f800000    # 1.0f

    .line 54
    .line 55
    add-float/2addr p7, p2

    .line 56
    invoke-static {p0, p7}, Lx2/E$d;->k(Landroid/view/View;F)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1, p3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    invoke-virtual {p0, p4}, Landroid/view/View;->setTranslationX(F)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, p5}, Landroid/view/View;->setTranslationY(F)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public p(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FIZ)V
    .locals 0
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$D;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param

    .line 1
    iget-object p0, p3, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 2
    .line 3
    return-void
.end method

.method public abstract q(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z
.end method

.method public r(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;ILandroidx/recyclerview/widget/RecyclerView$D;III)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of p3, p0, Landroidx/recyclerview/widget/p$g;

    .line 6
    .line 7
    iget-object p4, p4, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    check-cast p0, Landroidx/recyclerview/widget/p$g;

    .line 12
    .line 13
    iget-object p1, p2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 14
    .line 15
    invoke-interface {p0, p1, p4}, Landroidx/recyclerview/widget/p$g;->f(Landroid/view/View;Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->r()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    invoke-static {p4}, Landroidx/recyclerview/widget/RecyclerView$n;->O(Landroid/view/View;)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    if-gt p2, p3, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1, p5}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-static {p4}, Landroidx/recyclerview/widget/RecyclerView$n;->R(Landroid/view/View;)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 47
    .line 48
    .line 49
    move-result p6

    .line 50
    sub-int/2addr p3, p6

    .line 51
    if-lt p2, p3, :cond_2

    .line 52
    .line 53
    invoke-virtual {p1, p5}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 54
    .line 55
    .line 56
    :cond_2
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->s()Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_4

    .line 61
    .line 62
    invoke-static {p4}, Landroidx/recyclerview/widget/RecyclerView$n;->S(Landroid/view/View;)I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-gt p0, p2, :cond_3

    .line 71
    .line 72
    invoke-virtual {p1, p5}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 73
    .line 74
    .line 75
    :cond_3
    invoke-static {p4}, Landroidx/recyclerview/widget/RecyclerView$n;->M(Landroid/view/View;)I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    sub-int/2addr p2, p3

    .line 88
    if-lt p0, p2, :cond_4

    .line 89
    .line 90
    invoke-virtual {p1, p5}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 91
    .line 92
    .line 93
    :cond_4
    return-void
.end method

.method public s(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract t(Landroidx/recyclerview/widget/RecyclerView$D;I)V
.end method

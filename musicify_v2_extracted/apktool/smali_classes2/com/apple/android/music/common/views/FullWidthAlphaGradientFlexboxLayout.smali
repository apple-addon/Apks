.class public final Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;
.super Lcom/google/android/flexbox/FlexboxLayout;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;,
        Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0011\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u001b\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0008B#\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0004\u0010\u000bJ\u0017\u0010\u000e\u001a\u000c\u0012\u0008\u0012\u00060\rR\u00020\u00000\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;",
        "Lcom/google/android/flexbox/FlexboxLayout;",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "Landroid/util/AttributeSet;",
        "attrs",
        "(Landroid/content/Context;Landroid/util/AttributeSet;)V",
        "",
        "defStyleAttr",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "",
        "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;",
        "getAllMasks",
        "()Ljava/util/List;",
        "Landroid/graphics/Paint;",
        "value",
        "V",
        "Landroid/graphics/Paint;",
        "getCanvasLayerPaint",
        "()Landroid/graphics/Paint;",
        "setCanvasLayerPaint",
        "(Landroid/graphics/Paint;)V",
        "canvasLayerPaint",
        "a",
        "b",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final W:[I


# instance fields
.field public final T:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;",
            ">;"
        }
    .end annotation
.end field

.field public final U:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;",
            ">;"
        }
    .end annotation
.end field

.field public V:Landroid/graphics/Paint;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/high16 v0, -0x1000000

    .line 2
    .line 3
    filled-new-array {v0, v0}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->W:[I

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/flexbox/FlexboxLayout;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 3
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/google/android/flexbox/FlexboxLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 5
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 6
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0, p1, p2, p3}, Lcom/google/android/flexbox/FlexboxLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 8
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 9
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    return-void
.end method

.method public static A(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;)Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string v1, "position"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    add-int/lit8 p0, p0, -0x1

    .line 24
    .line 25
    invoke-virtual {v1, p0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    sget-object v1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->BOTTOM:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 33
    .line 34
    if-ne v0, v1, :cond_1

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    add-int/lit8 v0, v0, -0x1

    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_1
    const/4 p0, 0x0

    .line 58
    return-object p0
.end method


# virtual methods
.method public final B(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/lang/Integer;
    .locals 4

    .line 1
    const-string v0, "position"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 7
    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 14
    .line 15
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    const/4 v0, 0x0

    .line 20
    :goto_1
    if-ge v0, p2, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {p0, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 31
    .line 32
    iget v3, v2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->c:I

    .line 33
    .line 34
    iget v2, v2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->d:I

    .line 35
    .line 36
    if-gt p1, v2, :cond_1

    .line 37
    .line 38
    if-gt v3, p1, :cond_1

    .line 39
    .line 40
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/4 p0, 0x0

    .line 49
    return-object p0
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "canvas"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/16 v5, 0x8

    .line 23
    .line 24
    if-eq v4, v5, :cond_a

    .line 25
    .line 26
    if-eqz v2, :cond_a

    .line 27
    .line 28
    if-eqz v3, :cond_a

    .line 29
    .line 30
    iget-object v2, v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 31
    .line 32
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_0

    .line 37
    .line 38
    goto/16 :goto_6

    .line 39
    .line 40
    :cond_0
    iget-object v3, v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 41
    .line 42
    filled-new-array {v2, v3}, [Landroid/util/SparseArray;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    const/4 v8, 0x0

    .line 47
    move v2, v8

    .line 48
    :goto_0
    const/4 v9, 0x2

    .line 49
    if-ge v2, v9, :cond_5

    .line 50
    .line 51
    aget-object v3, v7, v2

    .line 52
    .line 53
    move v4, v8

    .line 54
    :goto_1
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-ge v4, v5, :cond_4

    .line 59
    .line 60
    add-int/lit8 v5, v4, 0x1

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 67
    .line 68
    iget-boolean v6, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->j:Z

    .line 69
    .line 70
    if-eqz v6, :cond_3

    .line 71
    .line 72
    iget-object v6, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->k:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 73
    .line 74
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    iget v10, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->a:I

    .line 79
    .line 80
    if-lez v10, :cond_1

    .line 81
    .line 82
    invoke-virtual {v6}, Landroid/view/View;->getPaddingTop()I

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    add-int/2addr v11, v10

    .line 87
    goto :goto_2

    .line 88
    :cond_1
    move v11, v8

    .line 89
    :goto_2
    iget v10, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->b:I

    .line 90
    .line 91
    invoke-virtual {v6}, Landroid/view/View;->getPaddingTop()I

    .line 92
    .line 93
    .line 94
    move-result v12

    .line 95
    add-int/2addr v12, v10

    .line 96
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 97
    .line 98
    .line 99
    move-result v10

    .line 100
    invoke-virtual {v6}, Landroid/view/View;->getPaddingBottom()I

    .line 101
    .line 102
    .line 103
    move-result v13

    .line 104
    sub-int/2addr v10, v13

    .line 105
    if-ne v12, v10, :cond_2

    .line 106
    .line 107
    invoke-virtual {v6}, Landroid/view/View;->getHeight()I

    .line 108
    .line 109
    .line 110
    move-result v12

    .line 111
    :cond_2
    iget-object v6, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->e:Landroid/graphics/Rect;

    .line 112
    .line 113
    invoke-virtual {v6, v8, v11, v9, v12}, Landroid/graphics/Rect;->set(IIII)V

    .line 114
    .line 115
    .line 116
    iget-object v6, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->f:Landroid/graphics/Paint;

    .line 117
    .line 118
    new-instance v12, Landroid/graphics/LinearGradient;

    .line 119
    .line 120
    int-to-float v13, v8

    .line 121
    int-to-float v14, v11

    .line 122
    int-to-float v15, v9

    .line 123
    iget-object v9, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->g:[I

    .line 124
    .line 125
    iget-object v10, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->h:[F

    .line 126
    .line 127
    sget-object v19, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 128
    .line 129
    move/from16 v16, v14

    .line 130
    .line 131
    move-object/from16 v17, v9

    .line 132
    .line 133
    move-object/from16 v18, v10

    .line 134
    .line 135
    invoke-direct/range {v12 .. v19}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v6, v12}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 139
    .line 140
    .line 141
    iput-boolean v8, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->j:Z

    .line 142
    .line 143
    :cond_3
    move v4, v5

    .line 144
    goto :goto_1

    .line 145
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    int-to-float v4, v2

    .line 153
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    int-to-float v5, v2

    .line 158
    iget-object v6, v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->V:Landroid/graphics/Paint;

    .line 159
    .line 160
    const/4 v2, 0x0

    .line 161
    const/4 v3, 0x0

    .line 162
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    invoke-super/range {p0 .. p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 167
    .line 168
    .line 169
    move v0, v8

    .line 170
    :goto_3
    if-ge v0, v9, :cond_9

    .line 171
    .line 172
    aget-object v3, v7, v0

    .line 173
    .line 174
    move v4, v8

    .line 175
    :goto_4
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 176
    .line 177
    .line 178
    move-result v5

    .line 179
    if-ge v4, v5, :cond_8

    .line 180
    .line 181
    add-int/lit8 v5, v4, 0x1

    .line 182
    .line 183
    invoke-virtual {v3, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    check-cast v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 188
    .line 189
    iget-object v6, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->e:Landroid/graphics/Rect;

    .line 190
    .line 191
    iget v10, v6, Landroid/graphics/Rect;->left:I

    .line 192
    .line 193
    iget v11, v6, Landroid/graphics/Rect;->right:I

    .line 194
    .line 195
    if-ge v10, v11, :cond_7

    .line 196
    .line 197
    iget v10, v6, Landroid/graphics/Rect;->top:I

    .line 198
    .line 199
    iget v11, v6, Landroid/graphics/Rect;->bottom:I

    .line 200
    .line 201
    if-lt v10, v11, :cond_6

    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_6
    iget-object v4, v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->f:Landroid/graphics/Paint;

    .line 205
    .line 206
    invoke-virtual {v1, v6, v4}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 207
    .line 208
    .line 209
    :cond_7
    :goto_5
    move v4, v5

    .line 210
    goto :goto_4

    .line 211
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_9
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_a
    :goto_6
    invoke-super/range {p0 .. p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 219
    .line 220
    .line 221
    return-void
.end method

.method public final getAllMasks()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    filled-new-array {v0, p0}, [Landroid/util/SparseArray;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const/4 v0, 0x0

    .line 30
    move v2, v0

    .line 31
    :goto_0
    const/4 v3, 0x2

    .line 32
    if-ge v2, v3, :cond_3

    .line 33
    .line 34
    aget-object v3, p0, v2

    .line 35
    .line 36
    move v4, v0

    .line 37
    :goto_1
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-ge v4, v5, :cond_1

    .line 42
    .line 43
    const/4 v5, 0x1

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    move v5, v0

    .line 46
    :goto_2
    if-eqz v5, :cond_2

    .line 47
    .line 48
    add-int/lit8 v5, v4, 0x1

    .line 49
    .line 50
    invoke-virtual {v3, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 55
    .line 56
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move v4, v5

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    return-object v1
.end method

.method public final getCanvasLayerPaint()Landroid/graphics/Paint;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->V:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 7
    .line 8
    filled-new-array {p1, p0}, [Landroid/util/SparseArray;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const/4 p1, 0x0

    .line 13
    :goto_0
    const/4 p2, 0x2

    .line 14
    if-ge p1, p2, :cond_1

    .line 15
    .line 16
    aget-object p2, p0, p1

    .line 17
    .line 18
    new-instance p3, Lw2/e;

    .line 19
    .line 20
    invoke-direct {p3, p2}, Lw2/e;-><init>(Landroid/util/SparseArray;)V

    .line 21
    .line 22
    .line 23
    :goto_1
    invoke-virtual {p3}, Lw2/e;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    invoke-virtual {p3}, Lw2/e;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 34
    .line 35
    const/4 p4, 0x1

    .line 36
    iput-boolean p4, p2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->j:Z

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-void
.end method

.method public final setCanvasLayerPaint(Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->V:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPadding(IIII)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Landroid/util/SparseArray;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    const/4 v2, 0x2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    aget-object v2, v0, v1

    .line 14
    .line 15
    new-instance v3, Lw2/e;

    .line 16
    .line 17
    invoke-direct {v3, v2}, Lw2/e;-><init>(Landroid/util/SparseArray;)V

    .line 18
    .line 19
    .line 20
    :goto_1
    invoke-virtual {v3}, Lw2/e;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v3}, Lw2/e;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    iput-boolean v4, v2, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->j:Z

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->setPadding(IIII)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final v()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/util/SparseArray;->clear()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final w(Ljava/lang/Integer;Loi/l;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            "Loi/l<",
            "-",
            "LUd/c;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p2

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/flexbox/FlexboxLayout;->getFlexLines()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v2, "getFlexLines(...)"

    .line 8
    .line 9
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Ljava/lang/Iterable;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v7

    .line 18
    const/4 v8, 0x0

    .line 19
    move v2, v8

    .line 20
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_5

    .line 25
    .line 26
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    move-object v9, v0

    .line 31
    check-cast v9, LUd/c;

    .line 32
    .line 33
    iget v0, v9, LUd/c;->o:I

    .line 34
    .line 35
    sget-object v3, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 36
    .line 37
    iget-object v10, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 38
    .line 39
    invoke-virtual {v10, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    move v13, v2

    .line 46
    goto :goto_4

    .line 47
    :cond_0
    const/4 v11, 0x1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    if-eqz v6, :cond_1

    .line 51
    .line 52
    invoke-interface {v6, v9}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move v12, v11

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    :goto_1
    move v12, v8

    .line 68
    :goto_2
    if-eqz v12, :cond_3

    .line 69
    .line 70
    if-eqz p1, :cond_3

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    iget v0, v9, LUd/c;->g:I

    .line 78
    .line 79
    :goto_3
    iget v4, v9, LUd/c;->o:I

    .line 80
    .line 81
    iget v3, v9, LUd/c;->h:I

    .line 82
    .line 83
    add-int/2addr v3, v4

    .line 84
    add-int/lit8 v5, v3, -0x1

    .line 85
    .line 86
    add-int v3, v2, v0

    .line 87
    .line 88
    new-instance v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 89
    .line 90
    move-object v1, p0

    .line 91
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;-><init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IIII)V

    .line 92
    .line 93
    .line 94
    move v13, v2

    .line 95
    move v2, v3

    .line 96
    invoke-virtual {v10, v4, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    if-eqz v12, :cond_4

    .line 100
    .line 101
    iget v4, v9, LUd/c;->o:I

    .line 102
    .line 103
    iget v0, v9, LUd/c;->h:I

    .line 104
    .line 105
    add-int/2addr v0, v4

    .line 106
    add-int/lit8 v5, v0, -0x1

    .line 107
    .line 108
    iget v0, v9, LUd/c;->g:I

    .line 109
    .line 110
    add-int v3, v13, v0

    .line 111
    .line 112
    iget-object v10, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 113
    .line 114
    new-instance v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 115
    .line 116
    move-object v1, p0

    .line 117
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;-><init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;IIII)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v10, v4, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    :goto_4
    iget v0, v9, LUd/c;->g:I

    .line 124
    .line 125
    add-int v2, v13, v0

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public final x(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "position"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 14
    .line 15
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    move v1, v0

    .line 31
    :goto_1
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ge v1, v2, :cond_2

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move v2, v0

    .line 40
    :goto_2
    if-eqz v2, :cond_3

    .line 41
    .line 42
    add-int/lit8 v2, v1, 0x1

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 49
    .line 50
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move v1, v2

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    return-object p1
.end method

.method public final y(ILcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;
    .locals 4

    .line 1
    const-string v0, "position"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 7
    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 14
    .line 15
    :goto_0
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 p2, 0x0

    .line 20
    if-ltz p1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    sub-int/2addr v0, p1

    .line 27
    new-array v1, v0, [Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 28
    .line 29
    :goto_1
    if-ge p2, v0, :cond_1

    .line 30
    .line 31
    add-int v2, p1, p2

    .line 32
    .line 33
    invoke-virtual {p0, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const-string v3, "valueAt(...)"

    .line 38
    .line 39
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    aput-object v2, v1, p2

    .line 43
    .line 44
    add-int/lit8 p2, p2, 0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    return-object v1

    .line 48
    :cond_2
    new-array p0, p2, [Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 49
    .line 50
    return-object p0
.end method

.method public final z(Ljava/lang/Integer;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;)[Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;
    .locals 3

    .line 1
    const-string v0, "position"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;->TOP:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$b;

    .line 7
    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->T:Landroid/util/SparseArray;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;->U:Landroid/util/SparseArray;

    .line 14
    .line 15
    :goto_0
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {p0, p1}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 p1, -0x1

    .line 27
    :goto_1
    const/4 p2, 0x0

    .line 28
    if-ltz p1, :cond_3

    .line 29
    .line 30
    add-int/lit8 p1, p1, 0x1

    .line 31
    .line 32
    new-array v0, p1, [Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 33
    .line 34
    :goto_2
    if-ge p2, p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "valueAt(...)"

    .line 41
    .line 42
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    aput-object v1, v0, p2

    .line 46
    .line 47
    add-int/lit8 p2, p2, 0x1

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    return-object v0

    .line 51
    :cond_3
    new-array p0, p2, [Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 52
    .line 53
    return-object p0
.end method

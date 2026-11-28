.class public Lcom/auraudio/music/ui/view/SeekView;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/view/SeekView$a;,
        Lcom/auraudio/music/ui/view/SeekView$b;
    }
.end annotation


# static fields
.field public static final q:I = 0xa


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Landroid/graphics/Bitmap;

.field public c:Z

.field public d:I

.field public e:Landroid/widget/ScrollView;

.field public f:F

.field public g:F

.field public h:F

.field public i:Z

.field public j:F

.field public k:Z

.field public l:[I

.field public m:[I

.field public n:I

.field public o:Lcom/auraudio/music/ui/view/SeekView$b;

.field public p:Lcom/auraudio/music/ui/view/SeekView$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/ui/view/SeekView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/ui/view/SeekView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 49

    move-object/from16 v0, p0

    .line 3
    invoke-direct/range {p0 .. p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f080444

    invoke-static {v1, v2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    const/4 v1, 0x1

    .line 5
    iput-boolean v1, v0, Lcom/auraudio/music/ui/view/SeekView;->c:Z

    const/16 v1, 0xd5

    const/16 v2, 0x4c

    const/16 v3, 0x39

    .line 6
    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v4

    const/16 v1, 0xd4

    const/16 v2, 0x4e

    const/16 v5, 0x38

    invoke-static {v5, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v1

    const/16 v2, 0x50

    const/16 v12, 0xd3

    invoke-static {v5, v12, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v6

    const/16 v2, 0xd2

    const/16 v5, 0x53

    .line 7
    invoke-static {v3, v2, v5}, Landroid/graphics/Color;->rgb(III)I

    move-result v7

    const/16 v2, 0x35

    const/16 v3, 0xc1

    const/16 v13, 0x7c

    invoke-static {v2, v3, v13}, Landroid/graphics/Color;->rgb(III)I

    move-result v8

    const/16 v2, 0x34

    const/16 v3, 0xbc

    const/16 v14, 0x89

    invoke-static {v2, v3, v14}, Landroid/graphics/Color;->rgb(III)I

    move-result v9

    const/16 v2, 0xa2

    const/16 v5, 0x32

    const/16 v15, 0xb1

    invoke-static {v5, v15, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v10

    const/16 v2, 0x31

    const/16 v5, 0xac

    invoke-static {v2, v5, v15}, Landroid/graphics/Color;->rgb(III)I

    move-result v11

    move v5, v1

    filled-new-array/range {v4 .. v11}, [I

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekView;->l:[I

    const/16 v1, 0xff

    const/4 v2, 0x0

    .line 8
    invoke-static {v1, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v16

    const/16 v4, 0xfb

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v17

    const/16 v4, 0xf8

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v18

    const/16 v4, 0xf5

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v19

    const/16 v4, 0xf1

    .line 9
    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v20

    const/16 v4, 0xeb

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v21

    const/16 v4, 0xe7

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v22

    const/16 v4, 0xe3

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v23

    const/16 v4, 0xde

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v24

    const/16 v4, 0xd9

    .line 10
    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v25

    invoke-static {v1, v12, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v26

    const/16 v4, 0xcd

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v27

    const/16 v4, 0xc8

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v28

    const/16 v4, 0xc2

    invoke-static {v1, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v29

    .line 11
    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v30

    const/16 v3, 0xb7

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v31

    invoke-static {v1, v15, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v32

    const/16 v3, 0xab

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v33

    const/16 v3, 0xa7

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v34

    const/16 v3, 0xa1

    .line 12
    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v35

    const/16 v3, 0x9c

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v36

    const/16 v3, 0x96

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v37

    const/16 v3, 0x93

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v38

    const/16 v3, 0x8e

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v39

    .line 13
    invoke-static {v1, v14, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v40

    const/16 v3, 0x85

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v41

    const/16 v3, 0x81

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v42

    invoke-static {v1, v13, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v43

    const/16 v3, 0x79

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v44

    const/16 v3, 0x76

    .line 14
    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v45

    const/16 v3, 0x73

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v46

    const/16 v3, 0x71

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v47

    const/16 v3, 0x6e

    invoke-static {v1, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v48

    filled-new-array/range {v16 .. v48}, [I

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekView;->m:[I

    move-object/from16 v1, p1

    .line 15
    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekView;->a:Landroid/content/Context;

    .line 16
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "miku"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 17
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f080223

    invoke-static {v1, v2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    const v1, -0x1bb8a

    .line 18
    filled-new-array {v1, v1}, [I

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekView;->m:[I

    const v1, -0xfa6460

    .line 19
    filled-new-array {v1, v1}, [I

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekView;->l:[I

    :cond_0
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekView;->i:Z

    .line 3
    .line 4
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekView;->c:Z

    .line 3
    .line 4
    return-void
.end method

.method public final c(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/Paint;->reset()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 12
    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    int-to-float v1, v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x2

    .line 25
    div-int/2addr v1, v2

    .line 26
    iget v3, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    div-int/2addr v4, v2

    .line 33
    iget-object v5, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    div-int/2addr v5, v2

    .line 40
    sub-int/2addr v4, v5

    .line 41
    int-to-float v4, v4

    .line 42
    const/4 v5, 0x0

    .line 43
    cmpl-float v3, v3, v4

    .line 44
    .line 45
    if-lez v3, :cond_0

    .line 46
    .line 47
    new-instance v3, Landroid/graphics/SweepGradient;

    .line 48
    .line 49
    int-to-float v4, v1

    .line 50
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    div-int/2addr v6, v2

    .line 55
    add-int/lit8 v6, v6, 0x14

    .line 56
    .line 57
    int-to-float v6, v6

    .line 58
    iget-object v7, p0, Lcom/auraudio/music/ui/view/SeekView;->m:[I

    .line 59
    .line 60
    invoke-direct {v3, v4, v6, v7, v5}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    new-instance v3, Landroid/graphics/SweepGradient;

    .line 65
    .line 66
    int-to-float v4, v1

    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    div-int/2addr v6, v2

    .line 72
    add-int/lit8 v6, v6, 0x14

    .line 73
    .line 74
    int-to-float v6, v6

    .line 75
    iget-object v7, p0, Lcom/auraudio/music/ui/view/SeekView;->l:[I

    .line 76
    .line 77
    invoke-direct {v3, v4, v6, v7, v5}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 78
    .line 79
    .line 80
    :goto_0
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 81
    .line 82
    .line 83
    const/4 v3, 0x1

    .line 84
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 85
    .line 86
    .line 87
    new-instance v3, Landroid/graphics/DashPathEffect;

    .line 88
    .line 89
    new-array v4, v2, [F

    .line 90
    .line 91
    fill-array-data v4, :array_0

    .line 92
    .line 93
    .line 94
    const/4 v5, 0x0

    .line 95
    invoke-direct {v3, v4, v5}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 99
    .line 100
    .line 101
    new-instance v3, Landroid/graphics/Path;

    .line 102
    .line 103
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 104
    .line 105
    .line 106
    int-to-float v1, v1

    .line 107
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    div-int/2addr v4, v2

    .line 112
    int-to-float v4, v4

    .line 113
    invoke-virtual {v3, v1, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 114
    .line 115
    .line 116
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 117
    .line 118
    iget-object v4, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 119
    .line 120
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    div-int/2addr v4, v2

    .line 125
    int-to-float v4, v4

    .line 126
    add-float/2addr v1, v4

    .line 127
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    div-int/2addr v4, v2

    .line 132
    int-to-float v2, v4

    .line 133
    invoke-virtual {v3, v1, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v3, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    nop

    .line 141
    :array_0
    .array-data 4
        0x41200000    # 10.0f
        0x40a00000    # 5.0f
    .end array-data
.end method

.method public final d(Landroid/graphics/Canvas;FFFF)V
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/Paint;->reset()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SeekView;->a:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const v2, 0x7f0603d9

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v1}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "miku"

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    const v1, 0x3338c5ba

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 50
    .line 51
    .line 52
    :cond_0
    const/high16 v1, 0x41200000    # 10.0f

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 55
    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 59
    .line 60
    .line 61
    new-instance v1, Landroid/graphics/Path;

    .line 62
    .line 63
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p2, p3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, p4, p5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public final e(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    div-int/lit8 v2, v2, 0x2

    .line 10
    .line 11
    iget-object v3, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    div-int/lit8 v3, v3, 0x2

    .line 18
    .line 19
    sub-int/2addr v2, v3

    .line 20
    int-to-float v2, v2

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final f(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/Paint;->reset()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 12
    .line 13
    .line 14
    const/high16 v1, 0x40000000    # 2.0f

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 21
    .line 22
    .line 23
    const/16 v1, 0x50

    .line 24
    .line 25
    const/16 v2, 0x55

    .line 26
    .line 27
    const/16 v3, 0x39

    .line 28
    .line 29
    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 34
    .line 35
    .line 36
    new-instance v1, Landroid/graphics/Path;

    .line 37
    .line 38
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    div-int/lit8 v2, v2, 0x2

    .line 46
    .line 47
    int-to-float v2, v2

    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    div-int/lit8 v3, v3, 0x2

    .line 53
    .line 54
    add-int/lit8 v3, v3, 0xa

    .line 55
    .line 56
    int-to-float v3, v3

    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    div-int/lit8 v4, v4, 0x2

    .line 62
    .line 63
    int-to-float v4, v4

    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    div-int/lit8 v5, v5, 0x2

    .line 69
    .line 70
    iget-object v6, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 71
    .line 72
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    div-int/lit8 v6, v6, 0x2

    .line 77
    .line 78
    add-int/2addr v5, v6

    .line 79
    add-int/lit8 v5, v5, 0xf

    .line 80
    .line 81
    int-to-float v5, v5

    .line 82
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final g(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/Paint;->reset()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 12
    .line 13
    .line 14
    const/high16 v1, 0x40000000    # 2.0f

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 21
    .line 22
    .line 23
    const/16 v1, 0x50

    .line 24
    .line 25
    const/16 v2, 0x55

    .line 26
    .line 27
    const/16 v3, 0x39

    .line 28
    .line 29
    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 34
    .line 35
    .line 36
    new-instance v1, Landroid/graphics/Path;

    .line 37
    .line 38
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    div-int/lit8 v2, v2, 0x2

    .line 46
    .line 47
    int-to-float v2, v2

    .line 48
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    div-int/lit8 v3, v3, 0x2

    .line 53
    .line 54
    add-int/lit8 v3, v3, -0xa

    .line 55
    .line 56
    int-to-float v3, v3

    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    div-int/lit8 v4, v4, 0x2

    .line 62
    .line 63
    int-to-float v4, v4

    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    div-int/lit8 v5, v5, 0x2

    .line 69
    .line 70
    iget-object v6, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 71
    .line 72
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    div-int/lit8 v6, v6, 0x2

    .line 77
    .line 78
    sub-int/2addr v5, v6

    .line 79
    add-int/lit8 v5, v5, -0xf

    .line 80
    .line 81
    int-to-float v5, v5

    .line 82
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public getOpen()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekView;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public getProgress()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekView;->j:F

    .line 4
    .line 5
    cmpg-float v2, v0, v1

    .line 6
    .line 7
    if-gez v2, :cond_0

    .line 8
    .line 9
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekView;->d:I

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    div-int/lit8 v2, v2, 0x2

    .line 16
    .line 17
    iget-object v3, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    div-int/lit8 v3, v3, 0x2

    .line 24
    .line 25
    sub-int/2addr v2, v3

    .line 26
    int-to-float v2, v2

    .line 27
    div-float/2addr v0, v2

    .line 28
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekView;->d:I

    .line 29
    .line 30
    int-to-float v2, v2

    .line 31
    mul-float v0, v0, v2

    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    sub-int/2addr v1, v0

    .line 38
    neg-int v0, v1

    .line 39
    return v0

    .line 40
    :cond_0
    cmpl-float v2, v0, v1

    .line 41
    .line 42
    if-lez v2, :cond_1

    .line 43
    .line 44
    sub-float/2addr v0, v1

    .line 45
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    div-int/lit8 v1, v1, 0x2

    .line 52
    .line 53
    int-to-float v1, v1

    .line 54
    add-float/2addr v0, v1

    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    div-int/lit8 v1, v1, 0x2

    .line 60
    .line 61
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 62
    .line 63
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    div-int/lit8 v2, v2, 0x2

    .line 68
    .line 69
    sub-int/2addr v1, v2

    .line 70
    int-to-float v1, v1

    .line 71
    div-float/2addr v0, v1

    .line 72
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekView;->d:I

    .line 73
    .line 74
    int-to-float v1, v1

    .line 75
    mul-float v0, v0, v1

    .line 76
    .line 77
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    return v0

    .line 82
    :cond_1
    const/4 v0, 0x0

    .line 83
    return v0
.end method

.method public h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekView;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public i()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekView;->c:Z

    .line 3
    .line 4
    return-void
.end method

.method public j(II)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/auraudio/music/ui/view/SeekView;->d:I

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/SeekView;->i:Z

    .line 8
    .line 9
    return-void
.end method

.method public final k()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekView;->n:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekView;->n:I

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekView;->o:Lcom/auraudio/music/ui/view/SeekView$b;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-interface {v0, p0, v1}, Lcom/auraudio/music/ui/view/SeekView$b;->a(Lcom/auraudio/music/ui/view/SeekView;I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    div-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    int-to-float v3, v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    div-int/lit8 v0, v0, 0x2

    .line 15
    .line 16
    int-to-float v4, v0

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    div-int/lit8 v1, v1, 0x2

    .line 28
    .line 29
    sub-int/2addr v0, v1

    .line 30
    int-to-float v5, v0

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    div-int/lit8 v0, v0, 0x2

    .line 36
    .line 37
    int-to-float v6, v0

    .line 38
    move-object v1, p0

    .line 39
    move-object v2, p1

    .line 40
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/ui/view/SeekView;->d(Landroid/graphics/Canvas;FFFF)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/SeekView;->g(Landroid/graphics/Canvas;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/SeekView;->f(Landroid/graphics/Canvas;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/SeekView;->c(Landroid/graphics/Canvas;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/SeekView;->e(Landroid/graphics/Canvas;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public onMeasure(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 12
    .line 13
    .line 14
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 15
    .line 16
    .line 17
    div-int/lit8 p1, p1, 0x2

    .line 18
    .line 19
    int-to-float p1, p1

    .line 20
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekView;->j:F

    .line 21
    .line 22
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/auraudio/music/ui/view/SeekView;->k:Z

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/SeekView;->k:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekView;->p:Lcom/auraudio/music/ui/view/SeekView$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/auraudio/music/ui/view/SeekView;->c:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, p0}, Lcom/auraudio/music/ui/view/SeekView$a;->a(Lcom/auraudio/music/ui/view/SeekView;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekView;->f:F

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekView;->g:F

    .line 30
    .line 31
    iget p1, p0, Lcom/auraudio/music/ui/view/SeekView;->f:F

    .line 32
    .line 33
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 34
    .line 35
    cmpl-float v2, p1, v0

    .line 36
    .line 37
    if-ltz v2, :cond_1

    .line 38
    .line 39
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 40
    .line 41
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    int-to-float v2, v2

    .line 46
    add-float/2addr v0, v2

    .line 47
    cmpg-float p1, p1, v0

    .line 48
    .line 49
    if-gtz p1, :cond_1

    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_1
    return v1

    .line 54
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    const/4 v2, 0x1

    .line 59
    const/4 v3, 0x2

    .line 60
    if-ne v0, v3, :cond_6

    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekView;->e:Landroid/widget/ScrollView;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Landroid/widget/ScrollView;->requestDisallowInterceptTouchEvent(Z)V

    .line 67
    .line 68
    .line 69
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    div-int/2addr v0, v3

    .line 80
    int-to-float v0, v0

    .line 81
    sub-float/2addr p1, v0

    .line 82
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 83
    .line 84
    const/4 v0, 0x0

    .line 85
    cmpg-float v1, p1, v0

    .line 86
    .line 87
    if-gez v1, :cond_4

    .line 88
    .line 89
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 97
    .line 98
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    sub-int/2addr v0, v1

    .line 103
    int-to-float v0, v0

    .line 104
    cmpl-float p1, p1, v0

    .line 105
    .line 106
    if-lez p1, :cond_5

    .line 107
    .line 108
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 113
    .line 114
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    sub-int/2addr p1, v0

    .line 119
    int-to-float p1, p1

    .line 120
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 121
    .line 122
    :cond_5
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekView;->k()V

    .line 123
    .line 124
    .line 125
    iput-boolean v2, p0, Lcom/auraudio/music/ui/view/SeekView;->i:Z

    .line 126
    .line 127
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 128
    .line 129
    .line 130
    goto/16 :goto_2

    .line 131
    .line 132
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-ne v0, v2, :cond_b

    .line 137
    .line 138
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekView;->f:F

    .line 143
    .line 144
    sub-float/2addr v0, v2

    .line 145
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    const/high16 v2, 0x41200000    # 10.0f

    .line 150
    .line 151
    cmpg-float v0, v0, v2

    .line 152
    .line 153
    if-gez v0, :cond_9

    .line 154
    .line 155
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    iget v4, p0, Lcom/auraudio/music/ui/view/SeekView;->g:F

    .line 160
    .line 161
    sub-float/2addr v0, v4

    .line 162
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    cmpg-float v0, v0, v2

    .line 167
    .line 168
    if-gez v0, :cond_9

    .line 169
    .line 170
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    div-int/lit8 v2, v2, 0x3

    .line 179
    .line 180
    int-to-float v2, v2

    .line 181
    cmpg-float v0, v0, v2

    .line 182
    .line 183
    if-gez v0, :cond_7

    .line 184
    .line 185
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekView;->p:Lcom/auraudio/music/ui/view/SeekView$a;

    .line 186
    .line 187
    if-eqz p1, :cond_9

    .line 188
    .line 189
    invoke-interface {p1, p0}, Lcom/auraudio/music/ui/view/SeekView$a;->c(Lcom/auraudio/music/ui/view/SeekView;)V

    .line 190
    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    div-int/lit8 v0, v0, 0x3

    .line 202
    .line 203
    mul-int/lit8 v0, v0, 0x2

    .line 204
    .line 205
    int-to-float v0, v0

    .line 206
    cmpl-float p1, p1, v0

    .line 207
    .line 208
    if-lez p1, :cond_8

    .line 209
    .line 210
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekView;->p:Lcom/auraudio/music/ui/view/SeekView$a;

    .line 211
    .line 212
    if-eqz p1, :cond_9

    .line 213
    .line 214
    invoke-interface {p1, p0}, Lcom/auraudio/music/ui/view/SeekView$a;->e(Lcom/auraudio/music/ui/view/SeekView;)V

    .line 215
    .line 216
    .line 217
    goto :goto_1

    .line 218
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekView;->p:Lcom/auraudio/music/ui/view/SeekView$a;

    .line 219
    .line 220
    if-eqz p1, :cond_9

    .line 221
    .line 222
    invoke-interface {p1, p0}, Lcom/auraudio/music/ui/view/SeekView$a;->b(Lcom/auraudio/music/ui/view/SeekView;)V

    .line 223
    .line 224
    .line 225
    :cond_9
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekView;->e:Landroid/widget/ScrollView;

    .line 226
    .line 227
    if-eqz p1, :cond_a

    .line 228
    .line 229
    invoke-virtual {p1, v1}, Landroid/widget/ScrollView;->requestDisallowInterceptTouchEvent(Z)V

    .line 230
    .line 231
    .line 232
    :cond_a
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 233
    .line 234
    .line 235
    move-result p1

    .line 236
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/view/SeekView;->setProgress(I)V

    .line 237
    .line 238
    .line 239
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekView;->p:Lcom/auraudio/music/ui/view/SeekView$a;

    .line 240
    .line 241
    if-eqz p1, :cond_b

    .line 242
    .line 243
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekView;->getProgress()I

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    invoke-interface {p1, p0, v0}, Lcom/auraudio/music/ui/view/SeekView$a;->d(Lcom/auraudio/music/ui/view/SeekView;I)V

    .line 248
    .line 249
    .line 250
    :cond_b
    :goto_2
    iget-boolean p1, p0, Lcom/auraudio/music/ui/view/SeekView;->c:Z

    .line 251
    .line 252
    return p1
.end method

.method public setMax(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekView;->d:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setOnActionListener(Lcom/auraudio/music/ui/view/SeekView$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SeekView;->p:Lcom/auraudio/music/ui/view/SeekView$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnProgressChangedListener(Lcom/auraudio/music/ui/view/SeekView$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SeekView;->o:Lcom/auraudio/music/ui/view/SeekView$b;

    .line 2
    .line 3
    return-void
.end method

.method public setParentScrollView(Landroid/widget/ScrollView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SeekView;->e:Landroid/widget/ScrollView;

    .line 2
    .line 3
    return-void
.end method

.method public setProgress(I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekView;->d:I

    .line 2
    .line 3
    neg-int v1, v0

    .line 4
    if-ge p1, v1, :cond_0

    .line 5
    .line 6
    neg-int p1, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-le p1, v0, :cond_1

    .line 9
    .line 10
    move p1, v0

    .line 11
    :cond_1
    :goto_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 12
    .line 13
    if-gez p1, :cond_2

    .line 14
    .line 15
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekView;->j:F

    .line 16
    .line 17
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    div-int/lit8 v2, v2, 0x2

    .line 24
    .line 25
    int-to-float v2, v2

    .line 26
    sub-float/2addr v1, v2

    .line 27
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    int-to-float p1, p1

    .line 32
    mul-float p1, p1, v0

    .line 33
    .line 34
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekView;->d:I

    .line 35
    .line 36
    int-to-float v0, v0

    .line 37
    div-float/2addr p1, v0

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    div-int/lit8 v0, v0, 0x2

    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 45
    .line 46
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    div-int/lit8 v2, v2, 0x2

    .line 51
    .line 52
    sub-int/2addr v0, v2

    .line 53
    int-to-float v0, v0

    .line 54
    mul-float p1, p1, v0

    .line 55
    .line 56
    sub-float/2addr v1, p1

    .line 57
    iput v1, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    if-lez p1, :cond_3

    .line 61
    .line 62
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekView;->j:F

    .line 63
    .line 64
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 65
    .line 66
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    div-int/lit8 v2, v2, 0x2

    .line 71
    .line 72
    int-to-float v2, v2

    .line 73
    sub-float/2addr v1, v2

    .line 74
    int-to-float p1, p1

    .line 75
    mul-float p1, p1, v0

    .line 76
    .line 77
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekView;->d:I

    .line 78
    .line 79
    int-to-float v0, v0

    .line 80
    div-float/2addr p1, v0

    .line 81
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    div-int/lit8 v0, v0, 0x2

    .line 86
    .line 87
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 88
    .line 89
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    div-int/lit8 v2, v2, 0x2

    .line 94
    .line 95
    sub-int/2addr v0, v2

    .line 96
    int-to-float v0, v0

    .line 97
    mul-float p1, p1, v0

    .line 98
    .line 99
    add-float/2addr v1, p1

    .line 100
    iput v1, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    iget p1, p0, Lcom/auraudio/music/ui/view/SeekView;->j:F

    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekView;->b:Landroid/graphics/Bitmap;

    .line 106
    .line 107
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    div-int/lit8 v0, v0, 0x2

    .line 112
    .line 113
    int-to-float v0, v0

    .line 114
    sub-float/2addr p1, v0

    .line 115
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekView;->h:F

    .line 116
    .line 117
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekView;->k()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 121
    .line 122
    .line 123
    return-void
.end method

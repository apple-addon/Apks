.class public Lcom/auraudio/music/buttom/playview/CircleProgress$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/buttom/playview/CircleProgress;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:Landroid/graphics/RectF;

.field public b:Z

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:Landroid/graphics/Paint;

.field public h:Landroid/graphics/Paint;

.field public i:Landroid/graphics/Paint;

.field public final synthetic j:Lcom/auraudio/music/buttom/playview/CircleProgress;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/buttom/playview/CircleProgress;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->j:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/graphics/RectF;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->a:Landroid/graphics/RectF;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->b:Z

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->c:I

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->d:I

    .line 20
    .line 21
    const/16 v0, -0x3400

    .line 22
    .line 23
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->e:I

    .line 24
    .line 25
    const/16 v0, -0x5a

    .line 26
    .line 27
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->f:I

    .line 28
    .line 29
    new-instance v0, Landroid/graphics/Paint;

    .line 30
    .line 31
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->g:Landroid/graphics/Paint;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->g:Landroid/graphics/Paint;

    .line 40
    .line 41
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->g:Landroid/graphics/Paint;

    .line 47
    .line 48
    iget v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->d:I

    .line 49
    .line 50
    int-to-float v2, v2

    .line 51
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->g:Landroid/graphics/Paint;

    .line 55
    .line 56
    iget v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->e:I

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Landroid/graphics/Paint;

    .line 62
    .line 63
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->h:Landroid/graphics/Paint;

    .line 67
    .line 68
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->h:Landroid/graphics/Paint;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->h:Landroid/graphics/Paint;

    .line 77
    .line 78
    iget v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->d:I

    .line 79
    .line 80
    int-to-float v2, v2

    .line 81
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->h:Landroid/graphics/Paint;

    .line 85
    .line 86
    iget v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->e:I

    .line 87
    .line 88
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Landroid/graphics/Paint;

    .line 92
    .line 93
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->i:Landroid/graphics/Paint;

    .line 97
    .line 98
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->i:Landroid/graphics/Paint;

    .line 102
    .line 103
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->i:Landroid/graphics/Paint;

    .line 107
    .line 108
    iget v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->d:I

    .line 109
    .line 110
    int-to-float v0, v0

    .line 111
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->i:Landroid/graphics/Paint;

    .line 115
    .line 116
    const v0, -0x777778

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 120
    .line 121
    .line 122
    return-void
.end method


# virtual methods
.method public a(II)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->a:Landroid/graphics/RectF;

    .line 6
    .line 7
    iget v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->d:I

    .line 8
    .line 9
    div-int/lit8 v3, v2, 0x2

    .line 10
    .line 11
    add-int/2addr v3, v0

    .line 12
    int-to-float v3, v3

    .line 13
    div-int/lit8 v4, v2, 0x2

    .line 14
    .line 15
    add-int/2addr v4, v0

    .line 16
    int-to-float v4, v4

    .line 17
    div-int/lit8 v5, v2, 0x2

    .line 18
    .line 19
    sub-int/2addr p1, v5

    .line 20
    sub-int/2addr p1, v0

    .line 21
    int-to-float p1, p1

    .line 22
    div-int/lit8 v2, v2, 0x2

    .line 23
    .line 24
    sub-int/2addr p2, v2

    .line 25
    sub-int/2addr p2, v0

    .line 26
    int-to-float p2, p2

    .line 27
    invoke-virtual {v1, v3, v4, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->j:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->j:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iget-object v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->j:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 44
    .line 45
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iget-object v3, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->j:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 50
    .line 51
    invoke-virtual {v3}, Landroid/view/View;->getPaddingBottom()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    iget-object v4, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->a:Landroid/graphics/RectF;

    .line 56
    .line 57
    iget v5, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->d:I

    .line 58
    .line 59
    div-int/lit8 v6, v5, 0x2

    .line 60
    .line 61
    add-int/2addr v0, v6

    .line 62
    int-to-float v0, v0

    .line 63
    div-int/lit8 v6, v5, 0x2

    .line 64
    .line 65
    add-int/2addr v2, v6

    .line 66
    int-to-float v2, v2

    .line 67
    sub-int/2addr p1, v1

    .line 68
    div-int/lit8 v1, v5, 0x2

    .line 69
    .line 70
    sub-int/2addr p1, v1

    .line 71
    int-to-float p1, p1

    .line 72
    sub-int/2addr p2, v3

    .line 73
    div-int/lit8 v5, v5, 0x2

    .line 74
    .line 75
    sub-int/2addr p2, v5

    .line 76
    int-to-float p2, p2

    .line 77
    invoke-virtual {v4, v0, v2, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 78
    .line 79
    .line 80
    :goto_0
    return-void
.end method

.method public b(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->b:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->g:Landroid/graphics/Paint;

    .line 6
    .line 7
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->h:Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->i:Landroid/graphics/Paint;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->g:Landroid/graphics/Paint;

    .line 24
    .line 25
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->h:Landroid/graphics/Paint;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->i:Landroid/graphics/Paint;

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    return-void
.end method

.method public c(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->g:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 4
    .line 5
    .line 6
    const v0, 0xffffff

    .line 7
    .line 8
    .line 9
    and-int/2addr p1, v0

    .line 10
    const/high16 v0, 0x66000000

    .line 11
    .line 12
    or-int/2addr p1, v0

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->h:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public d(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->g:Landroid/graphics/Paint;

    .line 2
    .line 3
    int-to-float p1, p1

    .line 4
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->h:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$b;->i:Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

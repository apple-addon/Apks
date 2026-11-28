.class public Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;
.super Landroid/view/View;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton$a;
    }
.end annotation


# static fields
.field public static t:Ljava/lang/String; = "left"

.field public static u:Ljava/lang/String; = "right"


# instance fields
.field public a:Landroid/graphics/Bitmap;

.field public b:Landroid/graphics/Bitmap;

.field public c:Landroid/graphics/Paint;

.field public d:I

.field public e:I

.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton$a;

.field public l:F

.field public m:F

.field public n:F

.field public o:F

.field public p:F

.field public q:F

.field public r:F

.field public s:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 5
    const-string p1, "\u5df2\u4e0b\u8f7d"

    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->f:Ljava/lang/String;

    .line 6
    const-string p1, "\u4e0b\u8f7d\u4e2d"

    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->g:Ljava/lang/String;

    const/high16 p1, 0x42380000    # 46.0f

    .line 7
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->n:F

    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->b()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->h:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->h:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->e:I

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->k:Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton$a;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton$a;->b()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->k:Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton$a;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-interface {v0}, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton$a;->a()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0801b9

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->a:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const v1, 0x7f0801bb

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->b:Landroid/graphics/Bitmap;

    .line 26
    .line 27
    new-instance v0, Landroid/graphics/Paint;

    .line 28
    .line 29
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->a:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->b:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    sub-int/2addr v0, v1

    .line 47
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->e:I

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 50
    .line 51
    const/high16 v1, 0x420c0000    # 35.0f

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 57
    .line 58
    const-string v1, "\u5df2\u4e0b\u8f7d"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->l:F

    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/graphics/Paint;->getFontMetricsInt()Landroid/graphics/Paint$FontMetricsInt;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->b:Landroid/graphics/Bitmap;

    .line 73
    .line 74
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    div-int/lit8 v1, v1, 0x2

    .line 79
    .line 80
    iget v2, v0, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 81
    .line 82
    iget v0, v0, Landroid/graphics/Paint$FontMetricsInt;->ascent:I

    .line 83
    .line 84
    sub-int/2addr v2, v0

    .line 85
    div-int/lit8 v2, v2, 0x2

    .line 86
    .line 87
    add-int/2addr v1, v2

    .line 88
    add-int/lit8 v1, v1, -0x4

    .line 89
    .line 90
    int-to-float v0, v1

    .line 91
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->o:F

    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 94
    .line 95
    const-string v1, "\u4e0b\u8f7d\u4e2d"

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->m:F

    .line 102
    .line 103
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->a:Landroid/graphics/Bitmap;

    .line 104
    .line 105
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->b:Landroid/graphics/Bitmap;

    .line 110
    .line 111
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    div-int/lit8 v1, v1, 0x2

    .line 116
    .line 117
    sub-int/2addr v0, v1

    .line 118
    int-to-float v0, v0

    .line 119
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->m:F

    .line 120
    .line 121
    const/high16 v2, 0x40000000    # 2.0f

    .line 122
    .line 123
    div-float/2addr v1, v2

    .line 124
    sub-float/2addr v0, v1

    .line 125
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->p:F

    .line 126
    .line 127
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->b:Landroid/graphics/Bitmap;

    .line 128
    .line 129
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    div-int/lit8 v0, v0, 0x2

    .line 134
    .line 135
    int-to-float v0, v0

    .line 136
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->l:F

    .line 137
    .line 138
    div-float/2addr v1, v2

    .line 139
    sub-float/2addr v0, v1

    .line 140
    const/high16 v1, 0x40a00000    # 5.0f

    .line 141
    .line 142
    add-float/2addr v0, v1

    .line 143
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->n:F

    .line 144
    .line 145
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 146
    .line 147
    const/4 v1, 0x1

    .line 148
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->s:F

    .line 5
    .line 6
    add-float/2addr v0, v1

    .line 7
    float-to-int v0, v0

    .line 8
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->e:I

    .line 11
    .line 12
    if-le v0, v1, :cond_0

    .line 13
    .line 14
    iput v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    if-gez v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 21
    .line 22
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->h:Z

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->h:Z

    .line 3
    .line 4
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->e:I

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->a:Landroid/graphics/Bitmap;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 10
    .line 11
    .line 12
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    add-int/lit8 v0, v0, 0x5

    .line 17
    .line 18
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    add-int/lit8 v0, v0, -0x5

    .line 22
    .line 23
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 24
    .line 25
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->b:Landroid/graphics/Bitmap;

    .line 26
    .line 27
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 28
    .line 29
    add-int/lit8 v1, v1, 0x5

    .line 30
    .line 31
    int-to-float v1, v1

    .line 32
    const/high16 v2, 0x40a00000    # 5.0f

    .line 33
    .line 34
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 35
    .line 36
    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 37
    .line 38
    .line 39
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->h:Z

    .line 40
    .line 41
    const-string v1, "\u5df2\u4e0b\u8f7d"

    .line 42
    .line 43
    const/4 v2, 0x3

    .line 44
    const/16 v3, 0xd3

    .line 45
    .line 46
    const/16 v4, 0xff

    .line 47
    .line 48
    const-string v5, "\u4e0b\u8f7d\u4e2d"

    .line 49
    .line 50
    const/16 v6, 0x22

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 55
    .line 56
    invoke-static {v6, v6, v6}, Landroid/graphics/Color;->rgb(III)I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 61
    .line 62
    .line 63
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->p:F

    .line 64
    .line 65
    iget v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->o:F

    .line 66
    .line 67
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 68
    .line 69
    invoke-virtual {p1, v5, v0, v6, v7}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 73
    .line 74
    invoke-static {v4, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 79
    .line 80
    .line 81
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->n:F

    .line 82
    .line 83
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->o:F

    .line 84
    .line 85
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 86
    .line 87
    invoke-virtual {p1, v1, v0, v2, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 92
    .line 93
    invoke-static {v6, v6, v6}, Landroid/graphics/Color;->rgb(III)I

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 98
    .line 99
    .line 100
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->n:F

    .line 101
    .line 102
    iget v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->o:F

    .line 103
    .line 104
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 105
    .line 106
    invoke-virtual {p1, v1, v0, v6, v7}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 110
    .line 111
    invoke-static {v4, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 116
    .line 117
    .line 118
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->p:F

    .line 119
    .line 120
    iget v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->o:F

    .line 121
    .line 122
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->c:Landroid/graphics/Paint;

    .line 123
    .line 124
    invoke-virtual {p1, v5, v0, v1, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 125
    .line 126
    .line 127
    :goto_1
    return-void
.end method

.method public onMeasure(II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->a:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->a:Landroid/graphics/Bitmap;

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-eqz p1, :cond_4

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    if-eq p1, v1, :cond_1

    .line 11
    .line 12
    if-eq p1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->r:F

    .line 20
    .line 21
    iget v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->q:F

    .line 22
    .line 23
    sub-float/2addr p1, v2

    .line 24
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->s:F

    .line 25
    .line 26
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->j:Z

    .line 27
    .line 28
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->i:Z

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->q:F

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->i:Z

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->a()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->j:Z

    .line 45
    .line 46
    if-eqz p1, :cond_5

    .line 47
    .line 48
    iget p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->d:I

    .line 49
    .line 50
    iget p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->e:I

    .line 51
    .line 52
    div-int/2addr p2, v2

    .line 53
    if-le p1, p2, :cond_3

    .line 54
    .line 55
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->h:Z

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->h:Z

    .line 59
    .line 60
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->a()V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_4
    iput-boolean v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->i:Z

    .line 65
    .line 66
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    iput p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->q:F

    .line 71
    .line 72
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->j:Z

    .line 73
    .line 74
    :cond_5
    :goto_1
    return v1
.end method

.method public setMoveToListener(Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton;->k:Lcom/auraudio/music/onlinesource/sonyhires/uibean/DownloadButton$a;

    .line 2
    .line 3
    return-void
.end method

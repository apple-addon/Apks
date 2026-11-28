.class public Lcom/auraudio/music/sortlistview/SideBar;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/sortlistview/SideBar$a;
    }
.end annotation


# static fields
.field public static i:Lcom/auraudio/music/sortlistview/SideBar;


# instance fields
.field public a:Lcom/auraudio/music/sortlistview/SideBar$a;

.field public b:Landroid/content/Context;

.field public c:[Ljava/lang/String;

.field public d:I

.field public e:J

.field public f:Z

.field public g:Landroid/graphics/Paint;

.field public h:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 28

    move-object/from16 v0, p0

    .line 13
    invoke-direct/range {p0 .. p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 14
    const-string v26, "Z"

    const-string v27, "#"

    const-string v1, "A"

    const-string v2, "B"

    const-string v3, "C"

    const-string v4, "D"

    const-string v5, "E"

    const-string v6, "F"

    const-string v7, "G"

    const-string v8, "H"

    const-string v9, "I"

    const-string v10, "J"

    const-string v11, "K"

    const-string v12, "L"

    const-string v13, "M"

    const-string v14, "N"

    const-string v15, "O"

    const-string v16, "P"

    const-string v17, "Q"

    const-string v18, "R"

    const-string v19, "S"

    const-string v20, "T"

    const-string v21, "U"

    const-string v22, "V"

    const-string v23, "W"

    const-string v24, "X"

    const-string v25, "Y"

    filled-new-array/range {v1 .. v27}, [Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    const/4 v1, -0x1

    .line 15
    iput v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->d:I

    const/4 v1, 0x0

    .line 16
    iput-boolean v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->f:Z

    .line 17
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    .line 18
    iput-object v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->b:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 28

    move-object/from16 v0, p0

    .line 7
    invoke-direct/range {p0 .. p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 8
    const-string v26, "Z"

    const-string v27, "#"

    const-string v1, "A"

    const-string v2, "B"

    const-string v3, "C"

    const-string v4, "D"

    const-string v5, "E"

    const-string v6, "F"

    const-string v7, "G"

    const-string v8, "H"

    const-string v9, "I"

    const-string v10, "J"

    const-string v11, "K"

    const-string v12, "L"

    const-string v13, "M"

    const-string v14, "N"

    const-string v15, "O"

    const-string v16, "P"

    const-string v17, "Q"

    const-string v18, "R"

    const-string v19, "S"

    const-string v20, "T"

    const-string v21, "U"

    const-string v22, "V"

    const-string v23, "W"

    const-string v24, "X"

    const-string v25, "Y"

    filled-new-array/range {v1 .. v27}, [Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    const/4 v1, -0x1

    .line 9
    iput v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->d:I

    const/4 v1, 0x0

    .line 10
    iput-boolean v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->f:Z

    .line 11
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    .line 12
    iput-object v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->b:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 28

    move-object/from16 v0, p0

    .line 1
    invoke-direct/range {p0 .. p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    const-string v26, "Z"

    const-string v27, "#"

    const-string v1, "A"

    const-string v2, "B"

    const-string v3, "C"

    const-string v4, "D"

    const-string v5, "E"

    const-string v6, "F"

    const-string v7, "G"

    const-string v8, "H"

    const-string v9, "I"

    const-string v10, "J"

    const-string v11, "K"

    const-string v12, "L"

    const-string v13, "M"

    const-string v14, "N"

    const-string v15, "O"

    const-string v16, "P"

    const-string v17, "Q"

    const-string v18, "R"

    const-string v19, "S"

    const-string v20, "T"

    const-string v21, "U"

    const-string v22, "V"

    const-string v23, "W"

    const-string v24, "X"

    const-string v25, "Y"

    filled-new-array/range {v1 .. v27}, [Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    const/4 v1, -0x1

    .line 3
    iput v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->d:I

    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->f:Z

    .line 5
    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    move-object/from16 v1, p1

    .line 6
    iput-object v1, v0, Lcom/auraudio/music/sortlistview/SideBar;->b:Landroid/content/Context;

    return-void
.end method

.method public static a()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/sortlistview/SideBar;->i:Lcom/auraudio/music/sortlistview/SideBar;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/sortlistview/SideBar;->b()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method


# virtual methods
.method public b()V
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, -0x1

    .line 11
    iput v0, p0, Lcom/auraudio/music/sortlistview/SideBar;->d:I

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/SideBar;->h:Landroid/widget/TextView;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 9

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget v1, p0, Lcom/auraudio/music/sortlistview/SideBar;->d:I

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/SideBar;->a:Lcom/auraudio/music/sortlistview/SideBar$a;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    int-to-float v3, v3

    .line 18
    div-float/2addr p1, v3

    .line 19
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    .line 20
    .line 21
    array-length v3, v3

    .line 22
    int-to-float v3, v3

    .line 23
    mul-float p1, p1, v3

    .line 24
    .line 25
    float-to-int p1, p1

    .line 26
    const/4 v3, 0x1

    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    if-eq v0, v3, :cond_2

    .line 31
    .line 32
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v5

    .line 36
    iget-wide v7, p0, Lcom/auraudio/music/sortlistview/SideBar;->e:J

    .line 37
    .line 38
    sub-long/2addr v5, v7

    .line 39
    const-wide/16 v7, 0x2bc

    .line 40
    .line 41
    cmp-long v0, v5, v7

    .line 42
    .line 43
    if-lez v0, :cond_4

    .line 44
    .line 45
    if-eq v1, p1, :cond_4

    .line 46
    .line 47
    if-ltz p1, :cond_4

    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    .line 50
    .line 51
    array-length v1, v0

    .line 52
    if-ge p1, v1, :cond_4

    .line 53
    .line 54
    if-eqz v2, :cond_0

    .line 55
    .line 56
    aget-object v0, v0, p1

    .line 57
    .line 58
    invoke-interface {v2, v0}, Lcom/auraudio/music/sortlistview/SideBar$a;->onTouchingLetterChanged(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/SideBar;->h:Landroid/widget/TextView;

    .line 62
    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    .line 66
    .line 67
    aget-object v1, v1, p1

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/SideBar;->h:Landroid/widget/TextView;

    .line 73
    .line 74
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    :cond_1
    iput-boolean v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->f:Z

    .line 78
    .line 79
    iput p1, p0, Lcom/auraudio/music/sortlistview/SideBar;->d:I

    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    new-instance p1, Landroid/graphics/drawable/ColorDrawable;

    .line 86
    .line 87
    invoke-direct {p1, v4}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 91
    .line 92
    .line 93
    iput-boolean v4, p0, Lcom/auraudio/music/sortlistview/SideBar;->f:Z

    .line 94
    .line 95
    const/4 p1, -0x1

    .line 96
    iput p1, p0, Lcom/auraudio/music/sortlistview/SideBar;->d:I

    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/SideBar;->h:Landroid/widget/TextView;

    .line 102
    .line 103
    if-eqz p1, :cond_4

    .line 104
    .line 105
    const/4 v0, 0x4

    .line 106
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 111
    .line 112
    .line 113
    move-result-wide v0

    .line 114
    iput-wide v0, p0, Lcom/auraudio/music/sortlistview/SideBar;->e:J

    .line 115
    .line 116
    :cond_4
    :goto_0
    return v3
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    .line 13
    .line 14
    array-length v2, v2

    .line 15
    div-int/2addr v0, v2

    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    .line 18
    .line 19
    array-length v3, v3

    .line 20
    if-ge v2, v3, :cond_2

    .line 21
    .line 22
    iget-boolean v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->f:Z

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 27
    .line 28
    const-string v4, "#2EB0D0"

    .line 29
    .line 30
    invoke-static {v4}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const v5, 0x7f06040c

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getColor(I)I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 52
    .line 53
    .line 54
    :goto_1
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 55
    .line 56
    sget-object v4, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    .line 57
    .line 58
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 59
    .line 60
    .line 61
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 62
    .line 63
    const/4 v4, 0x1

    .line 64
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 65
    .line 66
    .line 67
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 68
    .line 69
    const/high16 v5, 0x41a00000    # 20.0f

    .line 70
    .line 71
    invoke-virtual {v3, v5}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 72
    .line 73
    .line 74
    iget v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->d:I

    .line 75
    .line 76
    const/high16 v5, 0x40000000    # 2.0f

    .line 77
    .line 78
    if-ne v2, v3, :cond_1

    .line 79
    .line 80
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    const v7, 0x7f060413

    .line 87
    .line 88
    .line 89
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getColor(I)I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    invoke-virtual {v3, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 94
    .line 95
    .line 96
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 97
    .line 98
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 99
    .line 100
    .line 101
    div-int/lit8 v3, v1, 0x2

    .line 102
    .line 103
    int-to-float v3, v3

    .line 104
    iget-object v4, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 105
    .line 106
    iget-object v6, p0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    .line 107
    .line 108
    aget-object v6, v6, v2

    .line 109
    .line 110
    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    div-float/2addr v4, v5

    .line 115
    sub-float/2addr v3, v4

    .line 116
    mul-int v4, v0, v2

    .line 117
    .line 118
    add-int/2addr v4, v0

    .line 119
    int-to-float v4, v4

    .line 120
    iget-object v5, p0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    .line 121
    .line 122
    aget-object v5, v5, v2

    .line 123
    .line 124
    iget-object v6, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 125
    .line 126
    invoke-virtual {p1, v5, v3, v4, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 127
    .line 128
    .line 129
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 130
    .line 131
    invoke-virtual {v3}, Landroid/graphics/Paint;->reset()V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_1
    div-int/lit8 v3, v1, 0x2

    .line 136
    .line 137
    int-to-float v3, v3

    .line 138
    iget-object v4, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 139
    .line 140
    iget-object v6, p0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    .line 141
    .line 142
    aget-object v6, v6, v2

    .line 143
    .line 144
    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    div-float/2addr v4, v5

    .line 149
    sub-float/2addr v3, v4

    .line 150
    mul-int v4, v0, v2

    .line 151
    .line 152
    add-int/2addr v4, v0

    .line 153
    int-to-float v4, v4

    .line 154
    iget-object v5, p0, Lcom/auraudio/music/sortlistview/SideBar;->c:[Ljava/lang/String;

    .line 155
    .line 156
    aget-object v5, v5, v2

    .line 157
    .line 158
    iget-object v6, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 159
    .line 160
    invoke-virtual {p1, v5, v3, v4, v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 161
    .line 162
    .line 163
    iget-object v3, p0, Lcom/auraudio/music/sortlistview/SideBar;->g:Landroid/graphics/Paint;

    .line 164
    .line 165
    invoke-virtual {v3}, Landroid/graphics/Paint;->reset()V

    .line 166
    .line 167
    .line 168
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 169
    .line 170
    goto/16 :goto_0

    .line 171
    .line 172
    :cond_2
    return-void
.end method

.method public setOnTouchingLetterChangedListener(Lcom/auraudio/music/sortlistview/SideBar$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/SideBar;->a:Lcom/auraudio/music/sortlistview/SideBar$a;

    .line 2
    .line 3
    return-void
.end method

.method public setTextView(Landroid/widget/TextView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/SideBar;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    return-void
.end method

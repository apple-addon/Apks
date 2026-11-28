.class public LO6/e;
.super LO6/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO6/e$a;,
        LO6/e$b;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/widget/SeekBar;

.field public c:Landroid/view/View;

.field public d:F

.field public e:F

.field public f:I

.field public g:Ljava/lang/String;

.field public h:LE4/a;

.field public i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

.field public j:Z

.field public k:F

.field public l:I

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;FFLE4/a;IF)V
    .locals 2

    .line 1
    invoke-direct {p0}, LO6/w;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LO6/e;->j:Z

    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    iput v1, p0, LO6/e;->k:F

    .line 4
    iput-object p1, p0, LO6/e;->a:Landroid/content/Context;

    .line 5
    iput p2, p0, LO6/e;->d:F

    .line 6
    iput p5, p0, LO6/e;->l:I

    .line 7
    iput p3, p0, LO6/e;->e:F

    sub-float/2addr p3, p2

    div-float/2addr p3, p6

    const/high16 v1, 0x447a0000    # 1000.0f

    mul-float p3, p3, v1

    .line 8
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    move-result p3

    div-int/lit16 p3, p3, 0x3e8

    iput p3, p0, LO6/e;->f:I

    .line 9
    iput-object p4, p0, LO6/e;->h:LE4/a;

    .line 10
    iput p6, p0, LO6/e;->k:F

    const p3, 0x7f0d026d

    const/4 v1, 0x0

    .line 11
    invoke-static {p1, p3, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/SeekBar;

    iput-object p3, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 12
    iget v1, p0, LO6/e;->f:I

    if-lez v1, :cond_0

    .line 13
    invoke-virtual {p3, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p3, v0}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 15
    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p3

    invoke-virtual {p3}, Lcom/auraudio/music/skinloader/a;->x()I

    move-result p3

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    .line 16
    iget-object p3, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 17
    invoke-virtual {p3}, Landroid/widget/ProgressBar;->getProgressDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p3

    check-cast p3, Landroid/graphics/drawable/LayerDrawable;

    .line 18
    invoke-virtual {p3, v0}, Landroid/graphics/drawable/LayerDrawable;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p3

    if-eqz p3, :cond_1

    .line 19
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->SRC:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {p3, p1, v0}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 20
    iget-object p1, p0, LO6/e;->b:Landroid/widget/SeekBar;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 21
    :cond_1
    invoke-virtual {p0, p2, p4, p5, p6}, LO6/e;->n(FLE4/a;IF)V

    .line 22
    iget-object p1, p0, LO6/e;->b:Landroid/widget/SeekBar;

    new-instance p2, LO6/e$a;

    invoke-direct {p2, p0}, LO6/e$a;-><init>(LO6/e;)V

    invoke-virtual {p1, p2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LE4/a;FFIF)V
    .locals 7

    .line 23
    invoke-direct {p0}, LO6/w;-><init>()V

    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, LO6/e;->j:Z

    const/high16 v1, 0x3f800000    # 1.0f

    .line 25
    iput v1, p0, LO6/e;->k:F

    .line 26
    iput-object p1, p0, LO6/e;->a:Landroid/content/Context;

    .line 27
    iput-object p2, p0, LO6/e;->h:LE4/a;

    .line 28
    iput p5, p0, LO6/e;->l:I

    .line 29
    new-instance v1, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    invoke-direct {v1, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    const/4 p1, 0x0

    .line 30
    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->d(Z)V

    .line 31
    iget-object v1, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    invoke-virtual {v1, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->e(Z)V

    .line 32
    iput p3, p0, LO6/e;->d:F

    .line 33
    iput p4, p0, LO6/e;->e:F

    .line 34
    iput p6, p0, LO6/e;->k:F

    sub-float/2addr p4, p3

    div-float/2addr p4, p6

    const/high16 p1, 0x447a0000    # 1000.0f

    mul-float p4, p4, p1

    .line 35
    invoke-static {p4}, Ljava/lang/Math;->round(F)I

    move-result p1

    div-int/lit16 p1, p1, 0x3e8

    iput p1, p0, LO6/e;->f:I

    if-lez p1, :cond_0

    .line 36
    iget-object p4, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    invoke-virtual {p4, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setMax(I)V

    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setMax(I)V

    .line 38
    :goto_0
    iget-object v2, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    move-object v1, p0

    move v3, p3

    move-object v4, p2

    move v5, p5

    move v6, p6

    invoke-virtual/range {v1 .. v6}, LO6/e;->o(Lcom/auraudio/music/ui/widgets/MyEgualizerBar;FLE4/a;IF)V

    .line 39
    iget-object p1, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    new-instance p2, LO6/e$b;

    invoke-direct {p2, p0}, LO6/e$b;-><init>(LO6/e;)V

    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setOnChangetListener(Lcom/auraudio/music/ui/widgets/MyEgualizerBar$a;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;FFLE4/a;IF)V
    .locals 3

    .line 40
    invoke-direct {p0}, LO6/w;-><init>()V

    const/4 v0, 0x1

    .line 41
    iput-boolean v0, p0, LO6/e;->j:Z

    const/high16 v1, 0x3f800000    # 1.0f

    .line 42
    iput v1, p0, LO6/e;->k:F

    const v1, 0x7f0d026c

    const/4 v2, 0x0

    .line 43
    invoke-static {p1, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, LO6/e;->c:Landroid/view/View;

    const v1, 0x7f0a0795

    .line 44
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/SeekBar;

    iput-object p1, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 45
    iput p7, p0, LO6/e;->l:I

    .line 46
    iput p4, p0, LO6/e;->d:F

    .line 47
    iput p5, p0, LO6/e;->e:F

    sub-float/2addr p5, p4

    div-float/2addr p5, p8

    const/high16 p1, 0x447a0000    # 1000.0f

    mul-float p5, p5, p1

    .line 48
    invoke-static {p5}, Ljava/lang/Math;->round(F)I

    move-result p1

    div-int/lit16 p1, p1, 0x3e8

    iput p1, p0, LO6/e;->f:I

    .line 49
    iput p8, p0, LO6/e;->k:F

    .line 50
    iput-object p6, p0, LO6/e;->h:LE4/a;

    if-lez p1, :cond_0

    .line 51
    iget-object p5, p0, LO6/e;->b:Landroid/widget/SeekBar;

    invoke-virtual {p5, p1}, Landroid/widget/ProgressBar;->setMax(I)V

    goto :goto_0

    .line 52
    :cond_0
    iget-object p1, p0, LO6/e;->b:Landroid/widget/SeekBar;

    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 53
    :goto_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    iget-object p5, p0, LO6/e;->b:Landroid/widget/SeekBar;

    const/4 v0, 0x0

    invoke-virtual {p1, p5, v0}, Lcom/auraudio/music/skinloader/a;->l0(Landroid/widget/SeekBar;Z)V

    .line 54
    iget-object p1, p0, LO6/e;->c:Landroid/view/View;

    const p5, 0x7f0a087d

    invoke-virtual {p1, p5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 55
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 56
    iget-object p1, p0, LO6/e;->c:Landroid/view/View;

    const p2, 0x7f0a087e

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    .line 57
    invoke-virtual {p1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    invoke-virtual {p0, p4, p6, p7, p8}, LO6/e;->n(FLE4/a;IF)V

    .line 59
    iget-object p1, p0, LO6/e;->b:Landroid/widget/SeekBar;

    new-instance p2, LO6/e$a;

    invoke-direct {p2, p0}, LO6/e$a;-><init>(LO6/e;)V

    invoke-virtual {p1, p2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    return-void
.end method

.method public static synthetic j(LO6/e;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO6/e;->q(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public f(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LO6/e;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g()V
    .locals 0

    .line 1
    invoke-super {p0}, LO6/w;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LO6/e;->s()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public h(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO6/e;->w(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO6/e;->w(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public k()Landroid/widget/SeekBar;
    .locals 1

    .line 1
    iget-object v0, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LO6/e;->c:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Lcom/auraudio/music/ui/widgets/MyEgualizerBar;
    .locals 1

    .line 1
    iget-object v0, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n(FLE4/a;IF)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    invoke-virtual/range {p2 .. p2}, LE4/a;->c()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual/range {p2 .. p2}, LE4/a;->g()Z

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    const/4 v6, 0x3

    .line 18
    const-string v7, "int64"

    .line 19
    .line 20
    const/4 v8, 0x2

    .line 21
    const-string v9, "int32"

    .line 22
    .line 23
    const/4 v10, 0x1

    .line 24
    const-string v11, "float"

    .line 25
    .line 26
    const/4 v12, 0x0

    .line 27
    const-string v13, "double"

    .line 28
    .line 29
    const/4 v14, -0x1

    .line 30
    const-wide v15, 0x408f400000000000L    # 1000.0

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    const/high16 v17, 0x447a0000    # 1000.0f

    .line 36
    .line 37
    if-eqz v5, :cond_4

    .line 38
    .line 39
    move-object/from16 v2, p2

    .line 40
    .line 41
    check-cast v2, LE4/j;

    .line 42
    .line 43
    invoke-virtual {v2}, LE4/e;->u()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v2}, LE4/e;->s()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    sparse-switch v5, :sswitch_data_0

    .line 59
    .line 60
    .line 61
    :goto_0
    const/4 v6, -0x1

    .line 62
    goto :goto_1

    .line 63
    :sswitch_0
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_3

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :sswitch_1
    invoke-virtual {v2, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-nez v2, :cond_0

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    const/4 v6, 0x2

    .line 78
    goto :goto_1

    .line 79
    :sswitch_2
    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-nez v2, :cond_1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    const/4 v6, 0x1

    .line 87
    goto :goto_1

    .line 88
    :sswitch_3
    invoke-virtual {v2, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-nez v2, :cond_2

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    const/4 v6, 0x0

    .line 96
    :cond_3
    :goto_1
    packed-switch v6, :pswitch_data_0

    .line 97
    .line 98
    .line 99
    goto/16 :goto_4

    .line 100
    .line 101
    :pswitch_0
    :try_start_0
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    int-to-float v2, v2

    .line 106
    sub-float/2addr v2, v0

    .line 107
    div-float/2addr v2, v3

    .line 108
    mul-float v2, v2, v17

    .line 109
    .line 110
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    int-to-float v0, v0

    .line 115
    div-float v0, v0, v17

    .line 116
    .line 117
    float-to-int v0, v0

    .line 118
    invoke-virtual {v1, v0}, LO6/e;->u(I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 119
    .line 120
    .line 121
    goto/16 :goto_4

    .line 122
    .line 123
    :catch_0
    move-exception v0

    .line 124
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    goto/16 :goto_4

    .line 128
    .line 129
    :pswitch_1
    :try_start_1
    invoke-static {v4}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    sub-float/2addr v2, v0

    .line 134
    div-float/2addr v2, v3

    .line 135
    mul-float v2, v2, v17

    .line 136
    .line 137
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    int-to-float v0, v0

    .line 142
    div-float v0, v0, v17

    .line 143
    .line 144
    float-to-int v0, v0

    .line 145
    invoke-virtual {v1, v0}, LO6/e;->u(I)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 146
    .line 147
    .line 148
    goto/16 :goto_4

    .line 149
    .line 150
    :catch_1
    move-exception v0

    .line 151
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    goto/16 :goto_4

    .line 155
    .line 156
    :pswitch_2
    :try_start_2
    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 157
    .line 158
    .line 159
    move-result-wide v4

    .line 160
    float-to-double v6, v0

    .line 161
    sub-double/2addr v4, v6

    .line 162
    float-to-double v2, v3

    .line 163
    div-double/2addr v4, v2

    .line 164
    mul-double v4, v4, v15

    .line 165
    .line 166
    invoke-static {v4, v5}, Ljava/lang/Math;->round(D)J

    .line 167
    .line 168
    .line 169
    move-result-wide v2

    .line 170
    long-to-double v2, v2

    .line 171
    div-double/2addr v2, v15

    .line 172
    double-to-int v0, v2

    .line 173
    invoke-virtual {v1, v0}, LO6/e;->u(I)V
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 174
    .line 175
    .line 176
    goto/16 :goto_4

    .line 177
    .line 178
    :catch_2
    move-exception v0

    .line 179
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_4

    .line 183
    .line 184
    :cond_4
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    if-nez v5, :cond_c

    .line 189
    .line 190
    move-object/from16 v5, p2

    .line 191
    .line 192
    check-cast v5, LE4/j;

    .line 193
    .line 194
    invoke-virtual {v5}, LE4/e;->s()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 199
    .line 200
    .line 201
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 202
    .line 203
    .line 204
    move-result v18

    .line 205
    sparse-switch v18, :sswitch_data_1

    .line 206
    .line 207
    .line 208
    :goto_2
    const/4 v6, -0x1

    .line 209
    goto :goto_3

    .line 210
    :sswitch_4
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    if-nez v5, :cond_8

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :sswitch_5
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-nez v5, :cond_5

    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_5
    const/4 v6, 0x2

    .line 225
    goto :goto_3

    .line 226
    :sswitch_6
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    if-nez v5, :cond_6

    .line 231
    .line 232
    goto :goto_2

    .line 233
    :cond_6
    const/4 v6, 0x1

    .line 234
    goto :goto_3

    .line 235
    :sswitch_7
    invoke-virtual {v5, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v5

    .line 239
    if-nez v5, :cond_7

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_7
    const/4 v6, 0x0

    .line 243
    :cond_8
    :goto_3
    packed-switch v6, :pswitch_data_1

    .line 244
    .line 245
    .line 246
    goto :goto_4

    .line 247
    :pswitch_3
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 248
    .line 249
    .line 250
    move-result-object v5

    .line 251
    invoke-virtual {v5, v2, v4}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    const/16 v4, -0x14

    .line 256
    .line 257
    if-ge v2, v4, :cond_9

    .line 258
    .line 259
    const/16 v2, -0x14

    .line 260
    .line 261
    :cond_9
    int-to-float v2, v2

    .line 262
    sub-float/2addr v2, v0

    .line 263
    div-float/2addr v2, v3

    .line 264
    mul-float v2, v2, v17

    .line 265
    .line 266
    :try_start_3
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    int-to-float v0, v0

    .line 271
    div-float v0, v0, v17

    .line 272
    .line 273
    float-to-int v0, v0

    .line 274
    invoke-virtual {v1, v0}, LO6/e;->u(I)V
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_3

    .line 275
    .line 276
    .line 277
    goto :goto_4

    .line 278
    :catch_3
    move-exception v0

    .line 279
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 280
    .line 281
    .line 282
    goto :goto_4

    .line 283
    :pswitch_4
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    invoke-virtual {v5, v2, v4}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoFloat(ILjava/lang/String;)F

    .line 288
    .line 289
    .line 290
    move-result v2

    .line 291
    const/high16 v4, -0x3e600000    # -20.0f

    .line 292
    .line 293
    cmpg-float v5, v2, v4

    .line 294
    .line 295
    if-gez v5, :cond_a

    .line 296
    .line 297
    const/high16 v2, -0x3e600000    # -20.0f

    .line 298
    .line 299
    :cond_a
    sub-float/2addr v2, v0

    .line 300
    div-float/2addr v2, v3

    .line 301
    mul-float v2, v2, v17

    .line 302
    .line 303
    :try_start_4
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    int-to-float v0, v0

    .line 308
    div-float v0, v0, v17

    .line 309
    .line 310
    float-to-int v0, v0

    .line 311
    invoke-virtual {v1, v0}, LO6/e;->u(I)V
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_4

    .line 312
    .line 313
    .line 314
    goto :goto_4

    .line 315
    :catch_4
    move-exception v0

    .line 316
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 317
    .line 318
    .line 319
    goto :goto_4

    .line 320
    :pswitch_5
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 321
    .line 322
    .line 323
    move-result-object v5

    .line 324
    invoke-virtual {v5, v2, v4}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoDouble(ILjava/lang/String;)D

    .line 325
    .line 326
    .line 327
    move-result-wide v4

    .line 328
    const-wide/high16 v6, -0x3fcc000000000000L    # -20.0

    .line 329
    .line 330
    cmpg-double v2, v4, v6

    .line 331
    .line 332
    if-gez v2, :cond_b

    .line 333
    .line 334
    move-wide v4, v6

    .line 335
    :cond_b
    float-to-double v6, v0

    .line 336
    sub-double/2addr v4, v6

    .line 337
    float-to-double v2, v3

    .line 338
    div-double/2addr v4, v2

    .line 339
    mul-double v4, v4, v15

    .line 340
    .line 341
    :try_start_5
    invoke-static {v4, v5}, Ljava/lang/Math;->round(D)J

    .line 342
    .line 343
    .line 344
    move-result-wide v2

    .line 345
    long-to-double v2, v2

    .line 346
    div-double/2addr v2, v15

    .line 347
    double-to-int v0, v2

    .line 348
    invoke-virtual {v1, v0}, LO6/e;->u(I)V
    :try_end_5
    .catch Ljava/lang/NumberFormatException; {:try_start_5 .. :try_end_5} :catch_5

    .line 349
    .line 350
    .line 351
    goto :goto_4

    .line 352
    :catch_5
    move-exception v0

    .line 353
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 354
    .line 355
    .line 356
    :cond_c
    :goto_4
    return-void

    .line 357
    :sswitch_data_0
    .sparse-switch
        -0x4f08842f -> :sswitch_3
        0x5d0225c -> :sswitch_2
        0x5fb5e8e -> :sswitch_1
        0x5fb5eed -> :sswitch_0
    .end sparse-switch

    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    :sswitch_data_1
    .sparse-switch
        -0x4f08842f -> :sswitch_7
        0x5d0225c -> :sswitch_6
        0x5fb5e8e -> :sswitch_5
        0x5fb5eed -> :sswitch_4
    .end sparse-switch

    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method

.method public final o(Lcom/auraudio/music/ui/widgets/MyEgualizerBar;FLE4/a;IF)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    move/from16 v4, p5

    .line 10
    .line 11
    invoke-virtual/range {p3 .. p3}, LE4/a;->c()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    if-nez v6, :cond_9

    .line 20
    .line 21
    move-object/from16 v6, p3

    .line 22
    .line 23
    check-cast v6, LE4/j;

    .line 24
    .line 25
    invoke-virtual {v6}, LE4/e;->u()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-virtual/range {p3 .. p3}, LE4/a;->g()Z

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    const-string v10, "int64"

    .line 34
    .line 35
    const/4 v11, 0x2

    .line 36
    const-string v12, "int32"

    .line 37
    .line 38
    const/4 v13, 0x1

    .line 39
    const-string v14, "float"

    .line 40
    .line 41
    const/4 v15, 0x0

    .line 42
    const-string v9, "double"

    .line 43
    .line 44
    const/16 v16, -0x1

    .line 45
    .line 46
    const-wide v17, 0x408f400000000000L    # 1000.0

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    const/high16 v19, 0x447a0000    # 1000.0f

    .line 52
    .line 53
    if-eqz v8, :cond_4

    .line 54
    .line 55
    invoke-virtual {v6}, LE4/e;->s()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    sparse-switch v5, :sswitch_data_0

    .line 67
    .line 68
    .line 69
    :goto_0
    const/4 v9, -0x1

    .line 70
    goto :goto_1

    .line 71
    :sswitch_0
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_0

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    const/4 v9, 0x3

    .line 79
    goto :goto_1

    .line 80
    :sswitch_1
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-nez v3, :cond_1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    const/4 v9, 0x2

    .line 88
    goto :goto_1

    .line 89
    :sswitch_2
    invoke-virtual {v3, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    if-nez v3, :cond_2

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    const/4 v9, 0x1

    .line 97
    goto :goto_1

    .line 98
    :sswitch_3
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-nez v3, :cond_3

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_3
    const/4 v9, 0x0

    .line 106
    :goto_1
    packed-switch v9, :pswitch_data_0

    .line 107
    .line 108
    .line 109
    goto/16 :goto_4

    .line 110
    .line 111
    :pswitch_0
    :try_start_0
    invoke-static {v7}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    int-to-float v3, v3

    .line 116
    sub-float/2addr v3, v2

    .line 117
    div-float/2addr v3, v4

    .line 118
    mul-float v3, v3, v19

    .line 119
    .line 120
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    int-to-float v2, v2

    .line 125
    div-float v2, v2, v19

    .line 126
    .line 127
    float-to-int v2, v2

    .line 128
    invoke-virtual {v1, v0, v2}, LO6/e;->r(Lcom/auraudio/music/ui/widgets/MyEgualizerBar;I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    .line 130
    .line 131
    goto/16 :goto_4

    .line 132
    .line 133
    :catch_0
    move-exception v0

    .line 134
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_4

    .line 138
    .line 139
    :pswitch_1
    :try_start_1
    invoke-static {v7}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    sub-float/2addr v3, v2

    .line 144
    div-float/2addr v3, v4

    .line 145
    mul-float v3, v3, v19

    .line 146
    .line 147
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    int-to-float v2, v2

    .line 152
    div-float v2, v2, v19

    .line 153
    .line 154
    float-to-int v2, v2

    .line 155
    invoke-virtual {v1, v0, v2}, LO6/e;->r(Lcom/auraudio/music/ui/widgets/MyEgualizerBar;I)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 156
    .line 157
    .line 158
    goto/16 :goto_4

    .line 159
    .line 160
    :catch_1
    move-exception v0

    .line 161
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_4

    .line 165
    .line 166
    :pswitch_2
    :try_start_2
    invoke-static {v7}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 167
    .line 168
    .line 169
    move-result-wide v5

    .line 170
    float-to-double v2, v2

    .line 171
    sub-double/2addr v5, v2

    .line 172
    float-to-double v2, v4

    .line 173
    div-double/2addr v5, v2

    .line 174
    mul-double v5, v5, v17

    .line 175
    .line 176
    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    .line 177
    .line 178
    .line 179
    move-result-wide v2

    .line 180
    long-to-double v2, v2

    .line 181
    div-double v2, v2, v17

    .line 182
    .line 183
    double-to-int v2, v2

    .line 184
    invoke-virtual {v1, v0, v2}, LO6/e;->r(Lcom/auraudio/music/ui/widgets/MyEgualizerBar;I)V
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 185
    .line 186
    .line 187
    goto/16 :goto_4

    .line 188
    .line 189
    :catch_2
    move-exception v0

    .line 190
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 191
    .line 192
    .line 193
    goto/16 :goto_4

    .line 194
    .line 195
    :cond_4
    invoke-virtual {v6}, LE4/e;->s()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    sparse-switch v6, :sswitch_data_1

    .line 207
    .line 208
    .line 209
    :goto_2
    const/4 v9, -0x1

    .line 210
    goto :goto_3

    .line 211
    :sswitch_4
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-nez v0, :cond_5

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_5
    const/4 v9, 0x3

    .line 219
    goto :goto_3

    .line 220
    :sswitch_5
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    if-nez v0, :cond_6

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_6
    const/4 v9, 0x2

    .line 228
    goto :goto_3

    .line 229
    :sswitch_6
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-nez v0, :cond_7

    .line 234
    .line 235
    goto :goto_2

    .line 236
    :cond_7
    const/4 v9, 0x1

    .line 237
    goto :goto_3

    .line 238
    :sswitch_7
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-nez v0, :cond_8

    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_8
    const/4 v9, 0x0

    .line 246
    :goto_3
    packed-switch v9, :pswitch_data_1

    .line 247
    .line 248
    .line 249
    goto :goto_4

    .line 250
    :pswitch_3
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v0, v3, v5}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    int-to-float v0, v0

    .line 259
    sub-float/2addr v0, v2

    .line 260
    div-float/2addr v0, v4

    .line 261
    mul-float v0, v0, v19

    .line 262
    .line 263
    :try_start_3
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    int-to-float v0, v0

    .line 268
    div-float v0, v0, v19

    .line 269
    .line 270
    float-to-int v0, v0

    .line 271
    invoke-virtual {v1, v0}, LO6/e;->u(I)V
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_3

    .line 272
    .line 273
    .line 274
    goto :goto_4

    .line 275
    :catch_3
    move-exception v0

    .line 276
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 277
    .line 278
    .line 279
    goto :goto_4

    .line 280
    :pswitch_4
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v0, v3, v5}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoFloat(ILjava/lang/String;)F

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    sub-float/2addr v0, v2

    .line 289
    div-float/2addr v0, v4

    .line 290
    mul-float v0, v0, v19

    .line 291
    .line 292
    :try_start_4
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    int-to-float v0, v0

    .line 297
    div-float v0, v0, v19

    .line 298
    .line 299
    float-to-int v0, v0

    .line 300
    invoke-virtual {v1, v0}, LO6/e;->u(I)V
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_4

    .line 301
    .line 302
    .line 303
    goto :goto_4

    .line 304
    :catch_4
    move-exception v0

    .line 305
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 306
    .line 307
    .line 308
    goto :goto_4

    .line 309
    :pswitch_5
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    invoke-virtual {v0, v3, v5}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoDouble(ILjava/lang/String;)D

    .line 314
    .line 315
    .line 316
    move-result-wide v5

    .line 317
    float-to-double v2, v2

    .line 318
    sub-double/2addr v5, v2

    .line 319
    float-to-double v2, v4

    .line 320
    div-double/2addr v5, v2

    .line 321
    mul-double v5, v5, v17

    .line 322
    .line 323
    :try_start_5
    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    .line 324
    .line 325
    .line 326
    move-result-wide v2

    .line 327
    long-to-double v2, v2

    .line 328
    div-double v2, v2, v17

    .line 329
    .line 330
    double-to-int v0, v2

    .line 331
    invoke-virtual {v1, v0}, LO6/e;->u(I)V
    :try_end_5
    .catch Ljava/lang/NumberFormatException; {:try_start_5 .. :try_end_5} :catch_5

    .line 332
    .line 333
    .line 334
    goto :goto_4

    .line 335
    :catch_5
    move-exception v0

    .line 336
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 337
    .line 338
    .line 339
    :cond_9
    :goto_4
    return-void

    .line 340
    nop

    .line 341
    :sswitch_data_0
    .sparse-switch
        -0x4f08842f -> :sswitch_3
        0x5d0225c -> :sswitch_2
        0x5fb5e8e -> :sswitch_1
        0x5fb5eed -> :sswitch_0
    .end sparse-switch

    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    :sswitch_data_1
    .sparse-switch
        -0x4f08842f -> :sswitch_7
        0x5d0225c -> :sswitch_6
        0x5fb5e8e -> :sswitch_5
        0x5fb5eed -> :sswitch_4
    .end sparse-switch

    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method

.method public p()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO6/e;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public final q(I)V
    .locals 6

    .line 1
    iget-boolean v0, p0, LO6/e;->j:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, LO6/e;->j:Z

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, LO6/e;->h:LE4/a;

    .line 10
    .line 11
    check-cast v0, LE4/j;

    .line 12
    .line 13
    invoke-virtual {v0}, LE4/e;->s()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, -0x1

    .line 25
    sparse-switch v2, :sswitch_data_0

    .line 26
    .line 27
    .line 28
    :goto_0
    const/4 v1, -0x1

    .line 29
    goto :goto_1

    .line 30
    :sswitch_0
    const-string v1, "int64"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v1, 0x3

    .line 40
    goto :goto_1

    .line 41
    :sswitch_1
    const-string v1, "int32"

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v1, 0x2

    .line 51
    goto :goto_1

    .line 52
    :sswitch_2
    const-string v2, "float"

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_4

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :sswitch_3
    const-string v1, "double"

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    const/4 v1, 0x0

    .line 71
    :cond_4
    :goto_1
    const/high16 v0, 0x447a0000    # 1000.0f

    .line 72
    .line 73
    const-string v2, ""

    .line 74
    .line 75
    packed-switch v1, :pswitch_data_0

    .line 76
    .line 77
    .line 78
    goto/16 :goto_3

    .line 79
    .line 80
    :pswitch_0
    int-to-float p1, p1

    .line 81
    iget v1, p0, LO6/e;->k:F

    .line 82
    .line 83
    mul-float p1, p1, v1

    .line 84
    .line 85
    iget v1, p0, LO6/e;->d:F

    .line 86
    .line 87
    add-float/2addr p1, v1

    .line 88
    mul-float p1, p1, v0

    .line 89
    .line 90
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    int-to-float p1, p1

    .line 95
    div-float/2addr p1, v0

    .line 96
    float-to-int p1, p1

    .line 97
    new-instance v0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iput-object v0, p0, LO6/e;->g:Ljava/lang/String;

    .line 113
    .line 114
    iget-object v0, p0, LO6/e;->h:LE4/a;

    .line 115
    .line 116
    invoke-virtual {v0}, LE4/a;->g()Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_5

    .line 121
    .line 122
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iget-object v1, p0, LO6/e;->h:LE4/a;

    .line 127
    .line 128
    invoke-virtual {v1}, LE4/a;->b()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    iget-object v3, p0, LO6/e;->h:LE4/a;

    .line 133
    .line 134
    invoke-virtual {v3}, LE4/a;->c()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    new-instance v4, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {v0, v1, v3, p1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->setValue(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 154
    .line 155
    .line 156
    goto/16 :goto_3

    .line 157
    .line 158
    :cond_5
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    iget v1, p0, LO6/e;->l:I

    .line 163
    .line 164
    iget-object v2, p0, LO6/e;->h:LE4/a;

    .line 165
    .line 166
    invoke-virtual {v2}, LE4/a;->c()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v0, v1, v2, p1}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoInt(ILjava/lang/String;I)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_3

    .line 174
    .line 175
    :pswitch_1
    int-to-float p1, p1

    .line 176
    iget v1, p0, LO6/e;->k:F

    .line 177
    .line 178
    mul-float p1, p1, v1

    .line 179
    .line 180
    iget v1, p0, LO6/e;->d:F

    .line 181
    .line 182
    add-float/2addr p1, v1

    .line 183
    mul-float p1, p1, v0

    .line 184
    .line 185
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    int-to-float p1, p1

    .line 190
    div-float/2addr p1, v0

    .line 191
    new-instance v0, Ljava/lang/StringBuilder;

    .line 192
    .line 193
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    iput-object v0, p0, LO6/e;->g:Ljava/lang/String;

    .line 207
    .line 208
    iget-object v0, p0, LO6/e;->h:LE4/a;

    .line 209
    .line 210
    invoke-virtual {v0}, LE4/a;->g()Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_6

    .line 215
    .line 216
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    iget-object v1, p0, LO6/e;->h:LE4/a;

    .line 221
    .line 222
    invoke-virtual {v1}, LE4/a;->b()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    iget-object v3, p0, LO6/e;->h:LE4/a;

    .line 227
    .line 228
    invoke-virtual {v3}, LE4/a;->c()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    new-instance v4, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-virtual {v0, v1, v3, p1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->setValue(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 248
    .line 249
    .line 250
    goto :goto_3

    .line 251
    :cond_6
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    iget v1, p0, LO6/e;->l:I

    .line 256
    .line 257
    iget-object v2, p0, LO6/e;->h:LE4/a;

    .line 258
    .line 259
    invoke-virtual {v2}, LE4/a;->c()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    invoke-virtual {v0, v1, v2, p1}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoFloat(ILjava/lang/String;F)V

    .line 264
    .line 265
    .line 266
    goto :goto_3

    .line 267
    :pswitch_2
    int-to-double v0, p1

    .line 268
    iget p1, p0, LO6/e;->k:F

    .line 269
    .line 270
    float-to-double v3, p1

    .line 271
    mul-double v0, v0, v3

    .line 272
    .line 273
    iget p1, p0, LO6/e;->d:F

    .line 274
    .line 275
    float-to-double v3, p1

    .line 276
    add-double/2addr v0, v3

    .line 277
    const-wide v3, 0x408f400000000000L    # 1000.0

    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    mul-double v0, v0, v3

    .line 283
    .line 284
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 285
    .line 286
    .line 287
    move-result-wide v0

    .line 288
    long-to-double v0, v0

    .line 289
    div-double/2addr v0, v3

    .line 290
    iget-object p1, p0, LO6/e;->h:LE4/a;

    .line 291
    .line 292
    invoke-virtual {p1}, LE4/a;->g()Z

    .line 293
    .line 294
    .line 295
    move-result p1

    .line 296
    if-eqz p1, :cond_7

    .line 297
    .line 298
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    iget-object v3, p0, LO6/e;->h:LE4/a;

    .line 303
    .line 304
    invoke-virtual {v3}, LE4/a;->b()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v3

    .line 308
    iget-object v4, p0, LO6/e;->h:LE4/a;

    .line 309
    .line 310
    invoke-virtual {v4}, LE4/a;->c()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    new-instance v5, Ljava/lang/StringBuilder;

    .line 315
    .line 316
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v5, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    invoke-virtual {p1, v3, v4, v5}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->setValue(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 330
    .line 331
    .line 332
    goto :goto_2

    .line 333
    :cond_7
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    iget v3, p0, LO6/e;->l:I

    .line 338
    .line 339
    iget-object v4, p0, LO6/e;->h:LE4/a;

    .line 340
    .line 341
    invoke-virtual {v4}, LE4/a;->c()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    invoke-virtual {p1, v3, v4, v0, v1}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoDouble(ILjava/lang/String;D)V

    .line 346
    .line 347
    .line 348
    :goto_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 349
    .line 350
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 351
    .line 352
    .line 353
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    iput-object p1, p0, LO6/e;->g:Ljava/lang/String;

    .line 364
    .line 365
    :goto_3
    invoke-virtual {p0}, LO6/e;->s()V

    .line 366
    .line 367
    .line 368
    return-void

    .line 369
    :sswitch_data_0
    .sparse-switch
        -0x4f08842f -> :sswitch_3
        0x5d0225c -> :sswitch_2
        0x5fb5e8e -> :sswitch_1
        0x5fb5eed -> :sswitch_0
    .end sparse-switch

    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final r(Lcom/auraudio/music/ui/widgets/MyEgualizerBar;I)V
    .locals 1

    .line 1
    if-ltz p2, :cond_0

    .line 2
    .line 3
    iget v0, p0, LO6/e;->f:I

    .line 4
    .line 5
    if-gt p2, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setprogress(I)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    if-gez p2, :cond_1

    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setprogress(I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget v0, p0, LO6/e;->f:I

    .line 19
    .line 20
    if-le p2, v0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setprogress(I)V

    .line 23
    .line 24
    .line 25
    :cond_2
    :goto_0
    return-void
.end method

.method public final s()V
    .locals 4

    .line 1
    iget-object v0, p0, LO6/e;->h:LE4/a;

    .line 2
    .line 3
    check-cast v0, LE4/j;

    .line 4
    .line 5
    invoke-virtual {v0}, LE4/e;->t()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/DSPCtrl;->getInstance()Lcom/auraudio/music/tools/DSPCtrl;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DSPCtrl;->getAllViewlintener()Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/util/List;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, LO6/w;

    .line 46
    .line 47
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    iget-object v2, p0, LO6/e;->h:LE4/a;

    .line 54
    .line 55
    check-cast v2, LE4/j;

    .line 56
    .line 57
    invoke-virtual {v2}, LE4/e;->s()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iget-object v3, p0, LO6/e;->g:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v1, v2, v3}, LO6/w;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    return-void
.end method

.method public t(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO6/e;->j:Z

    .line 2
    .line 3
    return-void
.end method

.method public final u(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, LO6/e;->f:I

    .line 4
    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, LO6/e;->q(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    if-gez p1, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, LO6/e;->q(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget v0, p0, LO6/e;->f:I

    .line 29
    .line 30
    if-le p1, v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0, v0}, LO6/e;->q(I)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 36
    .line 37
    iget v0, p0, LO6/e;->f:I

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    return-void
.end method

.method public final v(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LO6/e;->j:Z

    .line 3
    .line 4
    iget v0, p0, LO6/e;->d:F

    .line 5
    .line 6
    sub-float/2addr p1, v0

    .line 7
    float-to-int p1, p1

    .line 8
    int-to-float p1, p1

    .line 9
    iget v0, p0, LO6/e;->k:F

    .line 10
    .line 11
    div-float/2addr p1, v0

    .line 12
    float-to-int p1, p1

    .line 13
    iget-object v0, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setprogress(I)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public final w(Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LO6/e;->j:Z

    .line 3
    .line 4
    :try_start_0
    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget v0, p0, LO6/e;->d:F

    .line 9
    .line 10
    sub-float/2addr p1, v0

    .line 11
    iget v0, p0, LO6/e;->k:F

    .line 12
    .line 13
    div-float/2addr p1, v0

    .line 14
    float-to-int p1, p1

    .line 15
    iget-object v0, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setprogress(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :catch_0
    move-exception p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    iput-boolean p1, p0, LO6/e;->j:Z

    .line 38
    .line 39
    :cond_1
    :goto_1
    return-void
.end method

.method public final x(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LO6/e;->j:Z

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v3, -0x1

    .line 13
    sparse-switch v1, :sswitch_data_0

    .line 14
    .line 15
    .line 16
    :goto_0
    const/4 v0, -0x1

    .line 17
    goto :goto_1

    .line 18
    :sswitch_0
    const-string v0, "int64"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x3

    .line 28
    goto :goto_1

    .line 29
    :sswitch_1
    const-string v0, "int32"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v0, 0x2

    .line 39
    goto :goto_1

    .line 40
    :sswitch_2
    const-string v0, "float"

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 v0, 0x1

    .line 50
    goto :goto_1

    .line 51
    :sswitch_3
    const-string v1, "double"

    .line 52
    .line 53
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_3

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    :goto_1
    packed-switch v0, :pswitch_data_0

    .line 61
    .line 62
    .line 63
    goto/16 :goto_5

    .line 64
    .line 65
    :pswitch_0
    :try_start_0
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    int-to-float p1, p1

    .line 70
    iget p2, p0, LO6/e;->d:F

    .line 71
    .line 72
    sub-float/2addr p1, p2

    .line 73
    iget p2, p0, LO6/e;->k:F

    .line 74
    .line 75
    div-float/2addr p1, p2

    .line 76
    float-to-int p1, p1

    .line 77
    iget-object p2, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    .line 78
    .line 79
    if-eqz p2, :cond_4

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setprogress(I)V

    .line 82
    .line 83
    .line 84
    goto :goto_5

    .line 85
    :catch_0
    move-exception p1

    .line 86
    goto :goto_2

    .line 87
    :cond_4
    iget-object p2, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 88
    .line 89
    if-eqz p2, :cond_7

    .line 90
    .line 91
    invoke-virtual {p2, p1}, Landroid/widget/ProgressBar;->setProgress(I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 92
    .line 93
    .line 94
    goto :goto_5

    .line 95
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    iput-boolean v2, p0, LO6/e;->j:Z

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :pswitch_1
    :try_start_1
    invoke-static {p2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iget p2, p0, LO6/e;->d:F

    .line 106
    .line 107
    sub-float/2addr p1, p2

    .line 108
    iget p2, p0, LO6/e;->k:F

    .line 109
    .line 110
    div-float/2addr p1, p2

    .line 111
    float-to-int p1, p1

    .line 112
    iget-object p2, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    .line 113
    .line 114
    if-eqz p2, :cond_5

    .line 115
    .line 116
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setprogress(I)V

    .line 117
    .line 118
    .line 119
    goto :goto_5

    .line 120
    :catch_1
    move-exception p1

    .line 121
    goto :goto_3

    .line 122
    :cond_5
    iget-object p2, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 123
    .line 124
    if-eqz p2, :cond_7

    .line 125
    .line 126
    invoke-virtual {p2, p1}, Landroid/widget/ProgressBar;->setProgress(I)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 127
    .line 128
    .line 129
    goto :goto_5

    .line 130
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    iput-boolean v2, p0, LO6/e;->j:Z

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :pswitch_2
    :try_start_2
    invoke-static {p2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 137
    .line 138
    .line 139
    move-result-wide p1

    .line 140
    iget v0, p0, LO6/e;->d:F

    .line 141
    .line 142
    float-to-double v0, v0

    .line 143
    sub-double/2addr p1, v0

    .line 144
    iget v0, p0, LO6/e;->k:F

    .line 145
    .line 146
    float-to-double v0, v0

    .line 147
    div-double/2addr p1, v0

    .line 148
    double-to-int p1, p1

    .line 149
    iget-object p2, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    .line 150
    .line 151
    if-eqz p2, :cond_6

    .line 152
    .line 153
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/MyEgualizerBar;->setprogress(I)V

    .line 154
    .line 155
    .line 156
    iget-object p2, p0, LO6/e;->i:Lcom/auraudio/music/ui/widgets/MyEgualizerBar;

    .line 157
    .line 158
    invoke-virtual {p0, p2, p1}, LO6/e;->r(Lcom/auraudio/music/ui/widgets/MyEgualizerBar;I)V

    .line 159
    .line 160
    .line 161
    goto :goto_5

    .line 162
    :catch_2
    move-exception p1

    .line 163
    goto :goto_4

    .line 164
    :cond_6
    iget-object p2, p0, LO6/e;->b:Landroid/widget/SeekBar;

    .line 165
    .line 166
    if-eqz p2, :cond_7

    .line 167
    .line 168
    invoke-virtual {p0, p1}, LO6/e;->u(I)V
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 169
    .line 170
    .line 171
    goto :goto_5

    .line 172
    :goto_4
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    iput-boolean v2, p0, LO6/e;->j:Z

    .line 176
    .line 177
    :cond_7
    :goto_5
    return-void

    .line 178
    nop

    .line 179
    :sswitch_data_0
    .sparse-switch
        -0x4f08842f -> :sswitch_3
        0x5d0225c -> :sswitch_2
        0x5fb5e8e -> :sswitch_1
        0x5fb5eed -> :sswitch_0
    .end sparse-switch

    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

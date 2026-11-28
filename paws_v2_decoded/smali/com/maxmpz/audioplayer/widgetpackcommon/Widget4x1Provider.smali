.class public final Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x1Provider;
.super Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;
.source "_"


# static fields
.field public static final c:Lׅ/y3;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/y3;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v2, v1}, Lׅ/y3;-><init>(BI)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x1Provider;->c:Lׅ/y3;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x2Provider;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x19

    .line 5
    .line 6
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->x:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->y:F

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final A(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V
    .locals 1

    .line 1
    const p1, 0x7f0d033d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p4, p1}, Landroid/widget/RemoteViews;->removeAllViews(I)V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p2, Lׅ/v92;->B:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget p3, p3, Lׅ/s92;->A:I

    .line 12
    .line 13
    and-int/lit8 p3, p3, 0x10

    .line 14
    .line 15
    if-eqz p3, :cond_1

    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    invoke-virtual {p4, p1, p3}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 19
    .line 20
    .line 21
    iget p3, p2, Lׅ/v92;->В:I

    .line 22
    .line 23
    const/16 v0, 0xc8

    .line 24
    .line 25
    if-lt p3, v0, :cond_0

    .line 26
    .line 27
    if-eqz p5, :cond_0

    .line 28
    .line 29
    iget p3, p2, Lׅ/v92;->X:I

    .line 30
    .line 31
    iget p2, p2, Lׅ/v92;->x:I

    .line 32
    .line 33
    if-ltz p3, :cond_0

    .line 34
    .line 35
    if-lez p2, :cond_0

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    add-int/lit8 p3, p3, 0x1

    .line 43
    .line 44
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string p3, "/"

    .line 48
    .line 49
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const p3, 0x7f0d026b

    .line 60
    .line 61
    .line 62
    invoke-virtual {p5, p3, p2}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p4, p1, p5}, Landroid/widget/RemoteViews;->addView(ILandroid/widget/RemoteViews;)V

    .line 66
    .line 67
    .line 68
    :cond_0
    return-void

    .line 69
    :cond_1
    const/16 p2, 0x8

    .line 70
    .line 71
    invoke-virtual {p4, p1, p2}, Landroid/widget/RemoteViews;->setViewVisibility(II)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final C(Lׅ/s92;)I
    .locals 0

    .line 1
    const p1, 0x7f040229

    .line 2
    .line 3
    .line 4
    return p1
.end method

.method public final P(ILandroid/content/res/Resources;)I
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const p1, 0x7f0b042c

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :pswitch_1
    const p1, 0x7f0b0429

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :pswitch_2
    const p1, 0x7f0b0428

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :pswitch_3
    const p1, 0x7f0b0431

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :pswitch_4
    const p1, 0x7f0b0430

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    return p1

    .line 44
    :pswitch_5
    const p1, 0x7f0b042f

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    return p1

    .line 52
    :pswitch_6
    const p1, 0x7f0b042e

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1

    .line 60
    :pswitch_7
    const p1, 0x7f0b042d

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    return p1

    .line 68
    :pswitch_8
    const p1, 0x7f0b042b

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    return p1

    .line 76
    :pswitch_9
    const p1, 0x7f0b042a

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    return p1

    .line 84
    :pswitch_a
    const p1, 0x7f0b0427

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    return p1

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final i(Lׅ/s92;Landroid/widget/RemoteViews;)V
    .locals 5

    .line 1
    iget v0, p1, Lׅ/s92;->a:I

    .line 2
    .line 3
    const v1, 0x7f0d0348

    .line 4
    .line 5
    .line 6
    const v2, 0x7f0d033b

    .line 7
    .line 8
    .line 9
    const/4 v3, 0x3

    .line 10
    const-string v4, "setGravity"

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    iget v0, p1, Lׅ/s92;->A:I

    .line 15
    .line 16
    and-int/lit16 v0, v0, 0x1000

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget p1, p1, Lׅ/s92;->X:I

    .line 21
    .line 22
    const/4 v0, 0x7

    .line 23
    if-ge p1, v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p2, v2, v4, v3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, v1, v4, v3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v3, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p1, 0x2

    .line 35
    if-eq v0, p1, :cond_3

    .line 36
    .line 37
    if-eq v0, v3, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v3, 0x5

    .line 41
    goto :goto_0

    .line 42
    :cond_3
    const/16 v3, 0x11

    .line 43
    .line 44
    :goto_0
    invoke-virtual {p2, v2, v4, v3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v1, v4, v3}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final n(Landroid/content/res/Resources;Landroid/widget/RemoteViews;Lׅ/s92;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final q(Landroid/content/Context;Landroid/widget/RemoteViews;Lׅ/s92;IIIIZ)V
    .locals 13

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    const v2, 0x7f0d0336

    .line 4
    .line 5
    .line 6
    move/from16 v4, p4

    .line 7
    .line 8
    move/from16 v6, p4

    .line 9
    .line 10
    move-object v1, p2

    .line 11
    move/from16 v3, p4

    .line 12
    .line 13
    move/from16 v5, p5

    .line 14
    .line 15
    invoke-virtual/range {v1 .. v6}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 16
    .line 17
    .line 18
    const/4 v11, 0x0

    .line 19
    const/4 v12, 0x0

    .line 20
    const v8, 0x7f0d0335

    .line 21
    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v10, 0x0

    .line 25
    move-object v7, p2

    .line 26
    invoke-virtual/range {v7 .. v12}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 38
    .line 39
    iget v1, v0, Lׅ/s92;->С:F

    .line 40
    .line 41
    mul-float v1, v1, p1

    .line 42
    .line 43
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int v1, v1, p6

    .line 48
    .line 49
    if-eqz p8, :cond_0

    .line 50
    .line 51
    move v2, v1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move/from16 v2, p7

    .line 54
    .line 55
    :goto_0
    iget v3, v0, Lׅ/s92;->c:F

    .line 56
    .line 57
    mul-float v3, v3, p1

    .line 58
    .line 59
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    iget v0, v0, Lׅ/s92;->с:F

    .line 64
    .line 65
    mul-float v0, v0, p1

    .line 66
    .line 67
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    const v0, 0x7f0d0237

    .line 72
    .line 73
    .line 74
    move v4, v3

    .line 75
    move-object/from16 p3, p2

    .line 76
    .line 77
    move/from16 p5, v1

    .line 78
    .line 79
    move/from16 p7, v2

    .line 80
    .line 81
    move/from16 p6, v3

    .line 82
    .line 83
    move/from16 p8, v4

    .line 84
    .line 85
    const p4, 0x7f0d0237

    .line 86
    .line 87
    .line 88
    invoke-virtual/range {p3 .. p8}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 89
    .line 90
    .line 91
    const/4 v0, 0x0

    .line 92
    const/4 v1, 0x0

    .line 93
    const v2, 0x7f0d0504

    .line 94
    .line 95
    .line 96
    const/4 v3, 0x0

    .line 97
    move/from16 p6, p1

    .line 98
    .line 99
    const p4, 0x7f0d0504

    .line 100
    .line 101
    .line 102
    const/16 p5, 0x0

    .line 103
    .line 104
    const/16 p7, 0x0

    .line 105
    .line 106
    const/16 p8, 0x0

    .line 107
    .line 108
    invoke-virtual/range {p3 .. p8}, Landroid/widget/RemoteViews;->setViewPadding(IIIII)V

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public final t(Lׅ/s92;Landroid/content/res/Resources;)I
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    iget p1, p1, Lׅ/s92;->o:I

    .line 4
    .line 5
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    .line 14
    .line 15
    const/high16 v0, 0x3fc00000    # 1.5f

    .line 16
    .line 17
    mul-float p2, p2, v0

    .line 18
    .line 19
    const/high16 v0, 0x40700000    # 3.75f

    .line 20
    .line 21
    div-float/2addr p2, v0

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {p1, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->Н(IZ)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    int-to-float p1, p1

    .line 28
    mul-float p1, p1, p2

    .line 29
    .line 30
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public final К()Ljava/lang/Class;
    .locals 1

    .line 1
    const-class v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x1Configure;

    .line 2
    .line 3
    return-object v0
.end method

.method public final р()Lׅ/y3;
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/Widget4x1Provider;->c:Lׅ/y3;

    .line 2
    .line 3
    return-object v0
.end method

.method public final с()Lׅ/s92;
    .locals 1

    .line 1
    new-instance v0, Lׅ/o92;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/s92;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final у(Lׅ/v92;Lׅ/s92;)I
    .locals 2

    .line 1
    iget v0, p2, Lׅ/s92;->X:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    const p1, 0x7f04023e

    .line 7
    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->k(Lׅ/v92;Lׅ/s92;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    const p2, 0x7f04022e

    .line 17
    .line 18
    .line 19
    const v0, 0x7f04022f

    .line 20
    .line 21
    .line 22
    const v1, 0x7f04022d

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v1, p2, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->f(Lׅ/v92;III)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_1
    const p1, 0x7f04022b

    .line 31
    .line 32
    .line 33
    return p1
.end method

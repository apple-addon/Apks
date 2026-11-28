.class public Lcom/auris/widget/player/InfoTextView;
.super Landroid/widget/TextView;
.source "_"

# interfaces
.implements Lׅ/l02;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "AppCompatCustomView"
    }
.end annotation


# instance fields
.field public final B:Lcom/auris/audioplayer/widget/DSPInfoHelper;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    sget-object v1, Lׅ/wa1;->F:[I

    .line 6
    .line 7
    invoke-virtual {p1, p2, v1, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 16
    .line 17
    .line 18
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const-string v3, "InfoTextHelper"

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/16 v4, 0x2e

    .line 31
    .line 32
    if-ne v1, v4, :cond_0

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcom/auris/widget/app/BasePowerWidgetApplication;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    const-string v1, "com.auris.audioplayer"

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :cond_0
    :try_start_0
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const/4 v2, 0x3

    .line 54
    new-array v4, v2, [Ljava/lang/Class;

    .line 55
    .line 56
    const-class v5, Landroid/content/Context;

    .line 57
    .line 58
    aput-object v5, v4, v0

    .line 59
    .line 60
    const-class v5, Landroid/util/AttributeSet;

    .line 61
    .line 62
    const/4 v6, 0x1

    .line 63
    aput-object v5, v4, v6

    .line 64
    .line 65
    const-class v5, Landroid/widget/TextView;

    .line 66
    .line 67
    const/4 v7, 0x2

    .line 68
    aput-object v5, v4, v7

    .line 69
    .line 70
    invoke-virtual {v1, v4}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    new-array v2, v2, [Ljava/lang/Object;

    .line 75
    .line 76
    aput-object p1, v2, v0

    .line 77
    .line 78
    aput-object p2, v2, v6

    .line 79
    .line 80
    aput-object p0, v2, v7

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 87
    .line 88
    iput-object p1, p0, Lcom/auris/widget/player/InfoTextView;->B:Lcom/auris/audioplayer/widget/DSPInfoHelper;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    .line 90
    return-void

    .line 91
    :catch_0
    move-exception p1

    .line 92
    goto :goto_0

    .line 93
    :catch_1
    move-exception p1

    .line 94
    goto :goto_0

    .line 95
    :catch_2
    move-exception p1

    .line 96
    goto :goto_0

    .line 97
    :catch_3
    move-exception p1

    .line 98
    goto :goto_0

    .line 99
    :catch_4
    move-exception p1

    .line 100
    goto :goto_0

    .line 101
    :catch_5
    move-exception p1

    .line 102
    goto :goto_0

    .line 103
    :catch_6
    move-exception p1

    .line 104
    :goto_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 105
    .line 106
    invoke-direct {p2, v3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    throw p2

    .line 110
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 111
    .line 112
    invoke-direct {p1, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p1
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/widget/TextView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/InfoTextView;->B:Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 5
    .line 6
    iget-boolean v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Р:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v2, 0x7f0d0035

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v2}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    .line 22
    .line 23
    invoke-interface {v2}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iput-object v2, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X:Lcom/auris/widget/MsgBus;

    .line 28
    .line 29
    invoke-interface {v2, v0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    const v2, 0x7f0d0033

    .line 33
    .line 34
    .line 35
    invoke-static {v1, v2}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    .line 40
    .line 41
    invoke-interface {v1}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iput-object v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->x:Lcom/auris/widget/MsgBus;

    .line 46
    .line 47
    invoke-interface {v1, v0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 48
    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->О(Z)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/InfoTextView;->B:Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->р()V

    .line 4
    .line 5
    .line 6
    iget-boolean v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Р:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    iget-object v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X:Lcom/auris/widget/MsgBus;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 16
    .line 17
    iput-object v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->X:Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    iget-object v2, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->x:Lcom/auris/widget/MsgBus;

    .line 20
    .line 21
    invoke-interface {v2, v0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    sget-object v2, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 25
    .line 26
    iput-object v2, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->y:Lcom/auris/widget/StateBus;

    .line 27
    .line 28
    iput-object v2, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->K:Lcom/auris/widget/StateBus;

    .line 29
    .line 30
    iput-object v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->x:Lcom/auris/widget/MsgBus;

    .line 31
    .line 32
    iget-object v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->о:Lׅ/xr;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput-object v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->о:Lׅ/xr;

    .line 38
    .line 39
    :cond_0
    invoke-super {p0}, Landroid/widget/TextView;->onDetachedFromWindow()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/TextView;->onFinishTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/InfoTextView;->B:Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Р:Z

    .line 8
    .line 9
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 7

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/TextView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    iget-object p3, p1, Lcom/auris/widget/player/InfoTextView;->B:Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 7
    .line 8
    iget-object p4, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->о:Lׅ/xr;

    .line 9
    .line 10
    if-nez p4, :cond_2

    .line 11
    .line 12
    iget p4, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->o:I

    .line 13
    .line 14
    const/4 p5, -0x1

    .line 15
    if-eq p4, p5, :cond_2

    .line 16
    .line 17
    iget-object p4, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 18
    .line 19
    invoke-virtual {p4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    .line 21
    .line 22
    move-result-object p4

    .line 23
    check-cast p4, Landroid/view/ViewGroup;

    .line 24
    .line 25
    iget v0, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->o:I

    .line 26
    .line 27
    invoke-virtual {p4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p4

    .line 31
    iput p5, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->o:I

    .line 32
    .line 33
    if-eqz p4, :cond_2

    .line 34
    .line 35
    new-instance p5, Lׅ/xr;

    .line 36
    .line 37
    iget-object v0, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    .line 38
    .line 39
    invoke-direct {p5, v0}, Lׅ/xr;-><init>(Landroid/content/res/Resources;)V

    .line 40
    .line 41
    .line 42
    iput-object p5, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->о:Lׅ/xr;

    .line 43
    .line 44
    iget-object v0, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->C:Landroid/content/res/ColorStateList;

    .line 45
    .line 46
    iput-object v0, p5, Lׅ/xr;->X:Landroid/content/res/ColorStateList;

    .line 47
    .line 48
    iget v0, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->С:I

    .line 49
    .line 50
    iget v1, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->c:I

    .line 51
    .line 52
    iget v2, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->с:I

    .line 53
    .line 54
    iget v3, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->a:I

    .line 55
    .line 56
    iget v4, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->d:I

    .line 57
    .line 58
    iget v5, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->e:I

    .line 59
    .line 60
    iget v6, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->b:I

    .line 61
    .line 62
    iput v0, p5, Lׅ/xr;->K:I

    .line 63
    .line 64
    iput v1, p5, Lׅ/xr;->H:I

    .line 65
    .line 66
    iput v2, p5, Lׅ/xr;->Р:I

    .line 67
    .line 68
    iput v3, p5, Lׅ/xr;->P:I

    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    const/4 v1, 0x1

    .line 72
    if-eqz v4, :cond_0

    .line 73
    .line 74
    new-instance v2, Landroid/graphics/Paint;

    .line 75
    .line 76
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v2, p5, Lׅ/xr;->x:Landroid/graphics/Paint;

    .line 80
    .line 81
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 82
    .line 83
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 84
    .line 85
    .line 86
    iget-object v2, p5, Lׅ/xr;->x:Landroid/graphics/Paint;

    .line 87
    .line 88
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 89
    .line 90
    .line 91
    iget-object v2, p5, Lׅ/xr;->x:Landroid/graphics/Paint;

    .line 92
    .line 93
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    iput-object v0, p5, Lׅ/xr;->x:Landroid/graphics/Paint;

    .line 98
    .line 99
    :goto_0
    if-lez v6, :cond_1

    .line 100
    .line 101
    if-eqz v5, :cond_1

    .line 102
    .line 103
    new-instance v0, Landroid/graphics/Paint;

    .line 104
    .line 105
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 106
    .line 107
    .line 108
    iput-object v0, p5, Lׅ/xr;->y:Landroid/graphics/Paint;

    .line 109
    .line 110
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 111
    .line 112
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p5, Lׅ/xr;->y:Landroid/graphics/Paint;

    .line 116
    .line 117
    int-to-float v2, v6

    .line 118
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p5, Lׅ/xr;->y:Landroid/graphics/Paint;

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 124
    .line 125
    .line 126
    iget-object p5, p5, Lׅ/xr;->y:Landroid/graphics/Paint;

    .line 127
    .line 128
    invoke-virtual {p5, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_1
    iput-object v0, p5, Lׅ/xr;->y:Landroid/graphics/Paint;

    .line 133
    .line 134
    :goto_1
    iget-object p5, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->о:Lׅ/xr;

    .line 135
    .line 136
    invoke-virtual {p4, p5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 137
    .line 138
    .line 139
    :cond_2
    iget-boolean p4, p3, Lcom/auris/audioplayer/widget/DSPInfoHelper;->f:Z

    .line 140
    .line 141
    if-nez p4, :cond_4

    .line 142
    .line 143
    if-eqz p2, :cond_3

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_3
    return-void

    .line 147
    :cond_4
    :goto_2
    invoke-virtual {p3}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->К()V

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public final onLinkClicked(Lׅ/m02;)V
    .locals 6

    .line 1
    iget-object v1, p0, Lcom/auris/widget/player/InfoTextView;->B:Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 2
    .line 3
    iget-object v0, v1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v2, 0x7f0d015c

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v4, 0x0

    .line 17
    iget-object v5, p1, Lׅ/m02;->B:Landroid/os/Bundle;

    .line 18
    .line 19
    const v2, 0x7f0d003e

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onMeasure(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/TextView;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/TextView;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/TextView;->onStartTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/InfoTextView;->B:Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lcom/auris/audioplayer/widget/DSPInfoHelper;->Р:Z

    .line 8
    .line 9
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/TextView;->onTextChanged(Ljava/lang/CharSequence;III)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auris/widget/player/InfoTextView;->B:Lcom/auris/audioplayer/widget/DSPInfoHelper;

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p2, p1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->о:Lׅ/xr;

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auris/audioplayer/widget/DSPInfoHelper;->К()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 p2, 0x1

    .line 17
    iput-boolean p2, p1, Lcom/auris/audioplayer/widget/DSPInfoHelper;->f:Z

    .line 18
    .line 19
    :cond_1
    return-void
.end method

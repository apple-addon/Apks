.class public Lcom/maxmpz/widget/player/InfoTextView;
.super Landroid/widget/TextView;
.source "_"

# interfaces
.implements Lׅ/l02;


# instance fields
.field public final B:Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/widget/player/InfoTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/InfoTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/maxmpz/widget/player/InfoTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 6

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    sget-object v0, Lׅ/m91;->I:[I

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p3

    const/4 p4, 0x0

    .line 6
    invoke-virtual {p3, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 7
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 8
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p3

    const-string v1, "InfoTextHelper"

    if-nez p3, :cond_1

    .line 9
    invoke-virtual {v0, p4}, Ljava/lang/String;->charAt(I)C

    move-result p3

    const/16 v2, 0x2e

    if-ne p3, v2, :cond_0

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p3

    check-cast p3, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p3, "com.maxmpz.audioplayer"

    invoke-virtual {p3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 11
    :cond_0
    :try_start_0
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p3

    const/4 v0, 0x3

    .line 12
    new-array v2, v0, [Ljava/lang/Class;

    const-class v3, Landroid/content/Context;

    aput-object v3, v2, p4

    const-class v3, Landroid/util/AttributeSet;

    const/4 v4, 0x1

    aput-object v3, v2, v4

    const-class v3, Landroid/widget/TextView;

    const/4 v5, 0x2

    aput-object v3, v2, v5

    invoke-virtual {p3, v2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object p3

    .line 13
    new-array v0, v0, [Ljava/lang/Object;

    aput-object p1, v0, p4

    aput-object p2, v0, v4

    aput-object p0, v0, v5

    invoke-virtual {p3, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    iput-object p1, p0, Lcom/maxmpz/widget/player/InfoTextView;->B:Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_0

    :catch_2
    move-exception p1

    goto :goto_0

    :catch_3
    move-exception p1

    goto :goto_0

    :catch_4
    move-exception p1

    goto :goto_0

    :catch_5
    move-exception p1

    goto :goto_0

    :catch_6
    move-exception p1

    .line 14
    :goto_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    .line 15
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/InfoTextView;->B:Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    .line 5
    .line 6
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р:Z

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
    invoke-static {v1, v2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    invoke-interface {v2}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iput-object v2, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X:Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    invoke-interface {v2, v0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    const v2, 0x7f0d0033

    .line 33
    .line 34
    .line 35
    invoke-static {v1, v2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    .line 40
    .line 41
    invoke-interface {v1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iput-object v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x:Lcom/maxmpz/widget/MsgBus;

    .line 46
    .line 47
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 48
    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->O(Z)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/InfoTextView;->B:Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->p()V

    .line 4
    .line 5
    .line 6
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X:Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 16
    .line 17
    iput-object v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X:Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x:Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    invoke-interface {v2, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    sget-object v2, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 25
    .line 26
    iput-object v2, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    .line 27
    .line 28
    iput-object v2, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    .line 29
    .line 30
    iput-object v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x:Lcom/maxmpz/widget/MsgBus;

    .line 31
    .line 32
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->о:Lׅ/qq;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    iput-object v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->о:Lׅ/qq;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/InfoTextView;->B:Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р:Z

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
    iget-object p3, p1, Lcom/maxmpz/widget/player/InfoTextView;->B:Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    .line 7
    .line 8
    iget-object p4, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->о:Lׅ/qq;

    .line 9
    .line 10
    if-nez p4, :cond_2

    .line 11
    .line 12
    iget p4, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->o:I

    .line 13
    .line 14
    const/4 p5, -0x1

    .line 15
    if-eq p4, p5, :cond_2

    .line 16
    .line 17
    iget-object p4, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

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
    iget v0, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->o:I

    .line 26
    .line 27
    invoke-virtual {p4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p4

    .line 31
    iput p5, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->o:I

    .line 32
    .line 33
    if-eqz p4, :cond_2

    .line 34
    .line 35
    new-instance p5, Lׅ/qq;

    .line 36
    .line 37
    iget-object v0, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    .line 38
    .line 39
    invoke-direct {p5, v0}, Lׅ/qq;-><init>(Landroid/content/res/Resources;)V

    .line 40
    .line 41
    .line 42
    iput-object p5, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->о:Lׅ/qq;

    .line 43
    .line 44
    iget-object v0, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->C:Landroid/content/res/ColorStateList;

    .line 45
    .line 46
    iput-object v0, p5, Lׅ/qq;->X:Landroid/content/res/ColorStateList;

    .line 47
    .line 48
    iget v0, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->С:I

    .line 49
    .line 50
    iget v1, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->c:I

    .line 51
    .line 52
    iget v2, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->с:I

    .line 53
    .line 54
    iget v3, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->a:I

    .line 55
    .line 56
    iget v4, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->d:I

    .line 57
    .line 58
    iget v5, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->e:I

    .line 59
    .line 60
    iget v6, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->b:I

    .line 61
    .line 62
    iput v0, p5, Lׅ/qq;->K:I

    .line 63
    .line 64
    iput v1, p5, Lׅ/qq;->H:I

    .line 65
    .line 66
    iput v2, p5, Lׅ/qq;->Р:I

    .line 67
    .line 68
    iput v3, p5, Lׅ/qq;->P:I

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
    iput-object v2, p5, Lׅ/qq;->x:Landroid/graphics/Paint;

    .line 80
    .line 81
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 82
    .line 83
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 84
    .line 85
    .line 86
    iget-object v2, p5, Lׅ/qq;->x:Landroid/graphics/Paint;

    .line 87
    .line 88
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 89
    .line 90
    .line 91
    iget-object v2, p5, Lׅ/qq;->x:Landroid/graphics/Paint;

    .line 92
    .line 93
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    iput-object v0, p5, Lׅ/qq;->x:Landroid/graphics/Paint;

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
    iput-object v0, p5, Lׅ/qq;->y:Landroid/graphics/Paint;

    .line 109
    .line 110
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 111
    .line 112
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p5, Lׅ/qq;->y:Landroid/graphics/Paint;

    .line 116
    .line 117
    int-to-float v2, v6

    .line 118
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p5, Lׅ/qq;->y:Landroid/graphics/Paint;

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 124
    .line 125
    .line 126
    iget-object p5, p5, Lׅ/qq;->y:Landroid/graphics/Paint;

    .line 127
    .line 128
    invoke-virtual {p5, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_1
    iput-object v0, p5, Lׅ/qq;->y:Landroid/graphics/Paint;

    .line 133
    .line 134
    :goto_1
    iget-object p5, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->о:Lׅ/qq;

    .line 135
    .line 136
    invoke-virtual {p4, p5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 137
    .line 138
    .line 139
    :cond_2
    iget-boolean p4, p3, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->f:Z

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
    invoke-virtual {p3}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K()V

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public final onLinkClicked(Lׅ/m02;)V
    .locals 6

    .line 1
    iget-object v1, p0, Lcom/maxmpz/widget/player/InfoTextView;->B:Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    .line 2
    .line 3
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v2, p1, Lׅ/m02;->B:Landroid/os/Bundle;

    .line 10
    .line 11
    const-string v3, "__analysis"

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const p1, 0x7f0d0037

    .line 20
    .line 21
    .line 22
    invoke-static {v0, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    const v2, 0x7f0d005e

    .line 29
    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    const v2, 0x7f0d015c

    .line 37
    .line 38
    .line 39
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const/4 v4, 0x0

    .line 44
    iget-object v5, p1, Lׅ/m02;->B:Landroid/os/Bundle;

    .line 45
    .line 46
    const v2, 0x7f0d003e

    .line 47
    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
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
    iget-object v0, p0, Lcom/maxmpz/widget/player/InfoTextView;->B:Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Р:Z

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
    iget-object p1, p0, Lcom/maxmpz/widget/player/InfoTextView;->B:Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p2, p1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->о:Lׅ/qq;

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 p2, 0x1

    .line 17
    iput-boolean p2, p1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->f:Z

    .line 18
    .line 19
    :cond_1
    return-void
.end method

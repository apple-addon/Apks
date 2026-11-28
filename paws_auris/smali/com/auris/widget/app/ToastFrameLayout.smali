.class public Lcom/auris/widget/app/ToastFrameLayout;
.super Lׅ/ye;
.source "_"


# instance fields
.field public a0:Lcom/auris/widget/MsgBus;

.field public final b0:[Lׅ/a4;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/ye;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/auris/widget/app/ToastFrameLayout;->a0:Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    const/4 p1, 0x3

    .line 9
    new-array p1, p1, [Lׅ/a4;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auris/widget/app/ToastFrameLayout;->b0:[Lׅ/a4;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/ye;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0d0034

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auris/widget/app/ToastFrameLayout;->a0:Lcom/auris/widget/MsgBus;

    .line 16
    .line 17
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 8

    .line 1
    const v3, 0x7f0d00d8

    .line 2
    .line 3
    .line 4
    const/4 v4, 0x1

    .line 5
    if-ne p2, v3, :cond_0

    .line 6
    .line 7
    if-ne p4, v4, :cond_8

    .line 8
    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    const v3, 0x7f0f0084

    .line 13
    .line 14
    .line 15
    const v4, 0x7f0f000a

    .line 16
    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    move-object v0, p0

    .line 20
    move v1, p3

    .line 21
    invoke-virtual/range {v0 .. v7}, Lcom/auris/widget/app/ToastFrameLayout;->x1(IIIIZLjava/lang/CharSequence;I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const/4 v5, 0x0

    .line 26
    const v6, 0x7f0d00d9

    .line 27
    .line 28
    .line 29
    if-eq p2, v6, :cond_4

    .line 30
    .line 31
    const v7, 0x7f0d054f

    .line 32
    .line 33
    .line 34
    if-ne p2, v7, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const v6, 0x7f0d005b

    .line 38
    .line 39
    .line 40
    if-ne p2, v6, :cond_3

    .line 41
    .line 42
    if-ne p4, v4, :cond_8

    .line 43
    .line 44
    if-eqz p3, :cond_2

    .line 45
    .line 46
    sget-object v0, Lׅ/c40;->G:Lׅ/pg0;

    .line 47
    .line 48
    iget v1, v0, Lׅ/qg0;->А:I

    .line 49
    .line 50
    add-int/2addr v1, v4

    .line 51
    invoke-virtual {v0, v1}, Lׅ/qg0;->у(I)V

    .line 52
    .line 53
    .line 54
    const/16 v0, 0x9

    .line 55
    .line 56
    if-ge v1, v0, :cond_2

    .line 57
    .line 58
    mul-int/lit16 v5, p3, 0xbb8

    .line 59
    .line 60
    move v7, v5

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v7, 0x0

    .line 63
    :goto_0
    const/4 v5, 0x1

    .line 64
    const/4 v6, 0x0

    .line 65
    const/4 v2, 0x2

    .line 66
    const v3, 0x7f0f008f

    .line 67
    .line 68
    .line 69
    const v4, 0x7f0f0005

    .line 70
    .line 71
    .line 72
    move-object v0, p0

    .line 73
    move v1, p3

    .line 74
    invoke-virtual/range {v0 .. v7}, Lcom/auris/widget/app/ToastFrameLayout;->x1(IIIIZLjava/lang/CharSequence;I)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_3
    invoke-super/range {p0 .. p5}, Lׅ/ye;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_4
    :goto_1
    if-ne p2, v6, :cond_5

    .line 83
    .line 84
    const/4 v5, 0x1

    .line 85
    :cond_5
    if-ne p4, v4, :cond_6

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_6
    if-nez v5, :cond_8

    .line 89
    .line 90
    :goto_2
    if-nez v5, :cond_7

    .line 91
    .line 92
    instance-of v0, p5, Ljava/lang/CharSequence;

    .line 93
    .line 94
    if-eqz v0, :cond_7

    .line 95
    .line 96
    move-object v0, p5

    .line 97
    check-cast v0, Ljava/lang/CharSequence;

    .line 98
    .line 99
    :goto_3
    move-object v6, v0

    .line 100
    goto :goto_4

    .line 101
    :cond_7
    const/4 v0, 0x0

    .line 102
    goto :goto_3

    .line 103
    :goto_4
    const/4 v7, 0x0

    .line 104
    const/4 v2, 0x1

    .line 105
    const v3, 0x7f0f008b

    .line 106
    .line 107
    .line 108
    const v4, 0x7f0f0010

    .line 109
    .line 110
    .line 111
    move-object v0, p0

    .line 112
    move v1, p3

    .line 113
    invoke-virtual/range {v0 .. v7}, Lcom/auris/widget/app/ToastFrameLayout;->x1(IIIIZLjava/lang/CharSequence;I)V

    .line 114
    .line 115
    .line 116
    :cond_8
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/app/ToastFrameLayout;->a0:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/ye;->onDetachedFromWindow()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final x1(IIIIZLjava/lang/CharSequence;I)V
    .locals 8

    .line 1
    iget-object v3, p0, Lcom/auris/widget/app/ToastFrameLayout;->b0:[Lׅ/a4;

    .line 2
    .line 3
    aget-object v4, v3, p2

    .line 4
    .line 5
    if-nez v4, :cond_0

    .line 6
    .line 7
    new-instance v4, Lׅ/a4;

    .line 8
    .line 9
    const/4 v5, 0x5

    .line 10
    invoke-direct {v4, v5}, Lׅ/a4;-><init>(I)V

    .line 11
    .line 12
    .line 13
    aput-object v4, v3, p2

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v3, p3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iput-object v3, v4, Lׅ/a4;->X:Ljava/lang/Object;

    .line 24
    .line 25
    if-eqz p4, :cond_0

    .line 26
    .line 27
    iput p4, v4, Lׅ/a4;->A:I

    .line 28
    .line 29
    :cond_0
    iget v1, v4, Lׅ/a4;->A:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget v5, v4, Lׅ/a4;->A:I

    .line 39
    .line 40
    invoke-virtual {v1, v5}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->length()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-ge p1, v5, :cond_2

    .line 49
    .line 50
    invoke-virtual {v1, p1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    iget v6, v5, Landroid/util/TypedValue;->type:I

    .line 55
    .line 56
    const/4 v7, 0x2

    .line 57
    if-ne v6, v7, :cond_1

    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v3}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    iget v6, v5, Landroid/util/TypedValue;->data:I

    .line 68
    .line 69
    const/4 v7, 0x1

    .line 70
    invoke-virtual {v3, v6, v5, v7}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 71
    .line 72
    .line 73
    iget v3, v5, Landroid/util/TypedValue;->resourceId:I

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    invoke-virtual {v1, p1, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    :goto_0
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 81
    .line 82
    .line 83
    move v1, v3

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    const/4 v1, 0x0

    .line 86
    :goto_1
    if-ltz p1, :cond_4

    .line 87
    .line 88
    iget-object v3, v4, Lׅ/a4;->X:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v3, [Ljava/lang/String;

    .line 91
    .line 92
    array-length v3, v3

    .line 93
    if-ge p1, v3, :cond_4

    .line 94
    .line 95
    if-eqz p5, :cond_3

    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    const v5, 0x7f080315

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    goto :goto_2

    .line 109
    :cond_3
    move-object v3, p6

    .line 110
    :goto_2
    iget-object v4, v4, Lׅ/a4;->X:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v4, [Ljava/lang/String;

    .line 113
    .line 114
    aget-object v0, v4, p1

    .line 115
    .line 116
    const/4 v6, 0x0

    .line 117
    const/4 v2, -0x1

    .line 118
    const/4 v7, 0x0

    .line 119
    move v5, p7

    .line 120
    move-object v4, v3

    .line 121
    move-object v3, v0

    .line 122
    move-object v0, p0

    .line 123
    invoke-virtual/range {v0 .. v7}, Lׅ/ye;->v1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 124
    .line 125
    .line 126
    :cond_4
    return-void
.end method

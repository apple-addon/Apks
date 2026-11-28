.class public Lcom/auris/widget/player/MilkWidget;
.super Landroid/view/SurfaceView;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;
.implements Landroid/view/SurfaceHolder$Callback;
.implements Lׅ/nv0;
.implements Lׅ/xu0;


# instance fields
.field public A:Z

.field public final B:Lcom/auris/milk/MilkRenderer;

.field public C:Z

.field public H:Lcom/auris/widget/MsgBus;

.field public final K:Z

.field public final O:Landroid/app/Activity;

.field public P:Lcom/auris/widget/MsgBus;

.field public o:Z

.field public p:Z

.field public final x:F

.field public final y:F

.field public О:Z

.field public final Р:Lcom/auris/widget/StateBus;

.field public о:Lׅ/cv0;

.field public final р:Lcom/auris/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 17

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    const/4 v13, 0x0

    .line 8
    invoke-direct {v2, v12, v0, v13, v13}, Landroid/view/SurfaceView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 9
    .line 10
    .line 11
    const/4 v14, 0x1

    .line 12
    iput-boolean v14, v2, Lcom/auris/widget/player/MilkWidget;->A:Z

    .line 13
    .line 14
    sget-object v1, Lׅ/na1;->В:[I

    .line 15
    .line 16
    invoke-virtual {v12, v0, v1, v13, v13}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 17
    .line 18
    .line 19
    move-result-object v15

    .line 20
    const/high16 v0, -0x1000000

    .line 21
    .line 22
    invoke-virtual {v15, v13, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    const/4 v0, -0x1

    .line 27
    invoke-virtual {v15, v14, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    const/16 v1, 0xc

    .line 32
    .line 33
    const/high16 v3, 0x3f800000    # 1.0f

    .line 34
    .line 35
    invoke-virtual {v15, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    iput v1, v2, Lcom/auris/widget/player/MilkWidget;->x:F

    .line 40
    .line 41
    const/16 v1, 0x9

    .line 42
    .line 43
    invoke-virtual {v15, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    iput v1, v2, Lcom/auris/widget/player/MilkWidget;->y:F

    .line 48
    .line 49
    const/16 v1, 0xf

    .line 50
    .line 51
    invoke-virtual {v15, v1, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    const/16 v0, 0xb

    .line 56
    .line 57
    const/high16 v1, -0x40800000    # -1.0f

    .line 58
    .line 59
    invoke-virtual {v15, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    const/16 v0, 0xa

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    invoke-virtual {v15, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    const/16 v0, 0x8

    .line 71
    .line 72
    invoke-virtual {v15, v0, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 73
    .line 74
    .line 75
    move-result v10

    .line 76
    const/16 v0, 0xe

    .line 77
    .line 78
    invoke-virtual {v15, v0, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-static {v12, v0}, Lׅ/uh;->О(Landroid/content/Context;I)Lׅ/f0;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const/16 v1, 0xd

    .line 87
    .line 88
    invoke-virtual {v15, v1, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    invoke-static {v12, v1}, Lׅ/uh;->О(Landroid/content/Context;I)Lׅ/f0;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const/4 v3, 0x2

    .line 97
    new-array v3, v3, [Lׅ/f0;

    .line 98
    .line 99
    aput-object v0, v3, v13

    .line 100
    .line 101
    aput-object v1, v3, v14

    .line 102
    .line 103
    new-instance v0, Lcom/auris/milk/MilkRenderer;

    .line 104
    .line 105
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    move-object v4, v3

    .line 110
    const/4 v3, 0x2

    .line 111
    move-object v11, v4

    .line 112
    sget-boolean v4, Lׅ/i90;->A:Z

    .line 113
    .line 114
    move-object/from16 v16, v11

    .line 115
    .line 116
    const/4 v11, 0x0

    .line 117
    move-object/from16 v13, v16

    .line 118
    .line 119
    invoke-direct/range {v0 .. v11}, Lcom/auris/milk/MilkRenderer;-><init>(Landroid/content/Context;Landroid/view/View;IIIIIFFFF)V

    .line 120
    .line 121
    .line 122
    iget-object v1, v0, Lcom/auris/milk/MilkRenderer;->х:Lcom/auris/milk/MilkLoader;

    .line 123
    .line 124
    iput-object v13, v1, Lcom/auris/milk/MilkLoader;->P:[Lׅ/f0;

    .line 125
    .line 126
    iput-object v0, v2, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 127
    .line 128
    const/16 v0, 0x10

    .line 129
    .line 130
    invoke-virtual {v15, v0, v14}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    iput-boolean v0, v2, Lcom/auris/widget/player/MilkWidget;->K:Z

    .line 135
    .line 136
    invoke-virtual {v15}, Landroid/content/res/TypedArray;->recycle()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-interface {v0, v2}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 144
    .line 145
    .line 146
    const/4 v0, 0x0

    .line 147
    invoke-virtual {v2, v0, v0}, Lcom/auris/widget/player/MilkWidget;->B(IZ)V

    .line 148
    .line 149
    .line 150
    invoke-static {v12}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iput-object v0, v2, Lcom/auris/widget/player/MilkWidget;->O:Landroid/app/Activity;

    .line 155
    .line 156
    const v0, 0x7f0d015d

    .line 157
    .line 158
    .line 159
    invoke-static {v12, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    iput-object v0, v2, Lcom/auris/widget/player/MilkWidget;->H:Lcom/auris/widget/MsgBus;

    .line 164
    .line 165
    const v0, 0x7f0d0033

    .line 166
    .line 167
    .line 168
    invoke-static {v12, v0}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    iput-object v0, v2, Lcom/auris/widget/player/MilkWidget;->Р:Lcom/auris/widget/StateBus;

    .line 173
    .line 174
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iput-object v0, v2, Lcom/auris/widget/player/MilkWidget;->P:Lcom/auris/widget/MsgBus;

    .line 179
    .line 180
    const v0, 0x7f0d0034

    .line 181
    .line 182
    .line 183
    invoke-static {v12, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iput-object v0, v2, Lcom/auris/widget/player/MilkWidget;->р:Lcom/auris/widget/MsgBus;

    .line 188
    .line 189
    iget-object v0, v2, Lcom/auris/widget/player/MilkWidget;->H:Lcom/auris/widget/MsgBus;

    .line 190
    .line 191
    invoke-interface {v0, v2}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 192
    .line 193
    .line 194
    iget-object v0, v2, Lcom/auris/widget/player/MilkWidget;->P:Lcom/auris/widget/MsgBus;

    .line 195
    .line 196
    invoke-interface {v0, v2}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2}, Lcom/auris/widget/player/MilkWidget;->Х()V

    .line 200
    .line 201
    .line 202
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;Lׅ/bh;ZLׅ/wu0;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, p4, p5}, Lcom/auris/milk/MilkRenderer;->c(Lׅ/rm;ZLׅ/wu0;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B(IZ)V
    .locals 2

    .line 1
    iput-boolean p2, p0, Lcom/auris/widget/player/MilkWidget;->C:Z

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->у()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->К()V

    .line 10
    .line 11
    .line 12
    :goto_0
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/auris/milk/MilkRenderer;->В:Lcom/auris/milk/B;

    .line 15
    .line 16
    iget-boolean v0, v0, Lcom/auris/milk/MilkRenderer;->P:Z

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    const/16 v0, 0xd

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v0, p2, p1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public final K()V
    .locals 5

    .line 1
    const v0, 0x7f0d00c4

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lcom/auris/widget/player/MilkWidget;->Р:Lcom/auris/widget/StateBus;

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lׅ/cv0;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/MilkWidget;->X(Lׅ/cv0;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    const v0, 0x7f0d00c7

    .line 18
    .line 19
    .line 20
    invoke-interface {v1, v0}, Lcom/auris/widget/StateBus;->getLongState(I)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    const-wide/16 v2, 0x0

    .line 25
    .line 26
    cmp-long v4, v0, v2

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    iget-object v2, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 31
    .line 32
    invoke-virtual {v2, v0, v1}, Lcom/auris/milk/MilkRenderer;->a(J)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public final X(Lׅ/cv0;)V
    .locals 6

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->о:Lׅ/cv0;

    .line 4
    .line 5
    if-eq v0, p1, :cond_3

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget v1, p1, Lׅ/cv0;->y:I

    .line 10
    .line 11
    iget v2, v0, Lׅ/cv0;->y:I

    .line 12
    .line 13
    if-eq v1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 19
    :goto_1
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-wide v2, v0, Lׅ/cv0;->В:J

    .line 22
    .line 23
    iget-wide v4, p1, Lׅ/cv0;->В:J

    .line 24
    .line 25
    cmp-long v0, v2, v4

    .line 26
    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    :cond_2
    iget-object v0, p1, Lׅ/cv0;->А:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v2, p1, Lׅ/cv0;->Х:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 36
    .line 37
    invoke-virtual {v3, v0, v2, v1}, Lcom/auris/milk/MilkRenderer;->C(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/auris/widget/player/MilkWidget;->о:Lׅ/cv0;

    .line 41
    .line 42
    :cond_3
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->x()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 5
    .line 6
    iget-object v1, v0, Lcom/auris/milk/MilkRenderer;->В:Lcom/auris/milk/B;

    .line 7
    .line 8
    iget-boolean v0, v0, Lcom/auris/milk/MilkRenderer;->P:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/16 v0, 0xc

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x1

    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-virtual {v1, v0, v3, v4, v2}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->K()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 5

    .line 1
    const p1, 0x7f0d005c

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->Х()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const p1, 0x7f0d008e

    .line 11
    .line 12
    .line 13
    if-ne p2, p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->K()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    const p1, 0x7f0d0094

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 23
    .line 24
    if-ne p2, p1, :cond_2

    .line 25
    .line 26
    int-to-long p1, p3

    .line 27
    int-to-long p3, p4

    .line 28
    const/16 p5, 0x20

    .line 29
    .line 30
    shl-long/2addr p3, p5

    .line 31
    or-long/2addr p1, p3

    .line 32
    invoke-virtual {v0, p1, p2}, Lcom/auris/milk/MilkRenderer;->a(J)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    const p1, 0x7f0d0095

    .line 37
    .line 38
    .line 39
    if-ne p2, p1, :cond_3

    .line 40
    .line 41
    check-cast p5, Lׅ/cv0;

    .line 42
    .line 43
    invoke-virtual {p0, p5}, Lcom/auris/widget/player/MilkWidget;->X(Lׅ/cv0;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_3
    const p1, 0x7f0d0185

    .line 48
    .line 49
    .line 50
    const/16 p3, 0xb

    .line 51
    .line 52
    const/16 p4, 0xa

    .line 53
    .line 54
    const/16 v1, 0x1e

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    const/4 v3, 0x0

    .line 58
    iget-object v4, p0, Lcom/auris/widget/player/MilkWidget;->O:Landroid/app/Activity;

    .line 59
    .line 60
    if-ne p2, p1, :cond_6

    .line 61
    .line 62
    if-ne p5, v4, :cond_c

    .line 63
    .line 64
    invoke-virtual {v4}, Landroid/app/Activity;->isFinishing()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_c

    .line 69
    .line 70
    iput-boolean v2, p0, Lcom/auris/widget/player/MilkWidget;->o:Z

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->у()V

    .line 73
    .line 74
    .line 75
    iget-boolean p1, p0, Lcom/auris/widget/player/MilkWidget;->A:Z

    .line 76
    .line 77
    if-nez p1, :cond_4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    const/4 v1, 0x0

    .line 81
    :goto_0
    iget-object p1, v0, Lcom/auris/milk/MilkRenderer;->В:Lcom/auris/milk/B;

    .line 82
    .line 83
    iget-boolean p2, v0, Lcom/auris/milk/MilkRenderer;->P:Z

    .line 84
    .line 85
    if-nez p2, :cond_5

    .line 86
    .line 87
    invoke-virtual {p1, p4}, Landroid/os/Handler;->removeMessages(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, p3}, Landroid/os/Handler;->removeMessages(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, p4, v1, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 98
    .line 99
    .line 100
    :cond_5
    iput-boolean v3, p0, Lcom/auris/widget/player/MilkWidget;->A:Z

    .line 101
    .line 102
    return-void

    .line 103
    :cond_6
    const p1, 0x7f0d0186

    .line 104
    .line 105
    .line 106
    if-ne p2, p1, :cond_9

    .line 107
    .line 108
    if-ne p5, v4, :cond_c

    .line 109
    .line 110
    iget-boolean p1, p0, Lcom/auris/widget/player/MilkWidget;->О:Z

    .line 111
    .line 112
    if-eqz p1, :cond_c

    .line 113
    .line 114
    iput-boolean v2, p0, Lcom/auris/widget/player/MilkWidget;->o:Z

    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->у()V

    .line 117
    .line 118
    .line 119
    iget-boolean p1, p0, Lcom/auris/widget/player/MilkWidget;->A:Z

    .line 120
    .line 121
    if-nez p1, :cond_7

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_7
    const/4 v1, 0x0

    .line 125
    :goto_1
    iget-object p1, v0, Lcom/auris/milk/MilkRenderer;->В:Lcom/auris/milk/B;

    .line 126
    .line 127
    iget-boolean p2, v0, Lcom/auris/milk/MilkRenderer;->P:Z

    .line 128
    .line 129
    if-nez p2, :cond_8

    .line 130
    .line 131
    invoke-virtual {p1, p4}, Landroid/os/Handler;->removeMessages(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1, p3}, Landroid/os/Handler;->removeMessages(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, p4, v1, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 142
    .line 143
    .line 144
    :cond_8
    iput-boolean v3, p0, Lcom/auris/widget/player/MilkWidget;->A:Z

    .line 145
    .line 146
    iput-boolean v3, p0, Lcom/auris/widget/player/MilkWidget;->О:Z

    .line 147
    .line 148
    return-void

    .line 149
    :cond_9
    const p1, 0x7f0d0187

    .line 150
    .line 151
    .line 152
    if-ne p2, p1, :cond_a

    .line 153
    .line 154
    if-ne p5, v4, :cond_c

    .line 155
    .line 156
    :try_start_0
    invoke-virtual {v4, v2}, Landroid/app/Activity;->requestVisibleBehind(Z)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :catchall_0
    move-exception p1

    .line 161
    const-string p2, "MilkWidget"

    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-static {p2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    :goto_2
    iput-boolean v2, p0, Lcom/auris/widget/player/MilkWidget;->О:Z

    .line 171
    .line 172
    return-void

    .line 173
    :cond_a
    const p1, 0x7f0d0188

    .line 174
    .line 175
    .line 176
    if-ne p2, p1, :cond_b

    .line 177
    .line 178
    if-ne p5, v4, :cond_c

    .line 179
    .line 180
    iput-boolean v3, p0, Lcom/auris/widget/player/MilkWidget;->О:Z

    .line 181
    .line 182
    invoke-virtual {v0}, Lcom/auris/milk/MilkRenderer;->d()V

    .line 183
    .line 184
    .line 185
    iput-boolean v3, p0, Lcom/auris/widget/player/MilkWidget;->o:Z

    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->К()V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_b
    const p1, 0x7f0d0189

    .line 192
    .line 193
    .line 194
    if-ne p2, p1, :cond_c

    .line 195
    .line 196
    if-ne p5, v4, :cond_c

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->y()V

    .line 199
    .line 200
    .line 201
    :cond_c
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auris/widget/player/MilkWidget;->y()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/SurfaceView;->onDetachedFromWindow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/SurfaceView;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 2
    .line 3
    iget-object p2, p1, Lcom/auris/milk/MilkRenderer;->В:Lcom/auris/milk/B;

    .line 4
    .line 5
    iget-boolean p1, p1, Lcom/auris/milk/MilkRenderer;->P:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x5

    .line 10
    invoke-virtual {p2, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p1, p3, p4}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 6
    .line 7
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/auris/milk/MilkRenderer;->o(Landroid/view/Surface;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-boolean v0, p1, Lcom/auris/milk/MilkRenderer;->P:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auris/milk/MilkRenderer;->В()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p1, Lcom/auris/milk/MilkRenderer;->К:Z

    .line 13
    .line 14
    iget-object v0, p1, Lcom/auris/milk/MilkRenderer;->с:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    :try_start_1
    iget-object v1, p1, Lcom/auris/milk/MilkRenderer;->В:Lcom/auris/milk/B;

    .line 18
    .line 19
    const/16 v2, 0x10

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p1, Lcom/auris/milk/MilkRenderer;->с:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 27
    .line 28
    .line 29
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 30
    :try_start_2
    iget-object v0, p1, Lcom/auris/milk/MilkRenderer;->a:Ljava/lang/Object;

    .line 31
    .line 32
    monitor-enter v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 33
    :try_start_3
    iget-object v1, p1, Lcom/auris/milk/MilkRenderer;->В:Lcom/auris/milk/B;

    .line 34
    .line 35
    const/4 v2, -0x3

    .line 36
    invoke-virtual {v1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 41
    .line 42
    .line 43
    :try_start_4
    iget-object v1, p1, Lcom/auris/milk/MilkRenderer;->a:Ljava/lang/Object;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception v1

    .line 50
    goto :goto_1

    .line 51
    :catch_0
    move-exception v1

    .line 52
    :try_start_5
    const-string v2, "MilkRenderer"

    .line 53
    .line 54
    const-string v3, ""

    .line 55
    .line 56
    invoke-static {v2, v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 57
    .line 58
    .line 59
    :goto_0
    monitor-exit v0

    .line 60
    goto :goto_2

    .line 61
    :goto_1
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 62
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 63
    :catchall_1
    move-exception v0

    .line 64
    goto :goto_3

    .line 65
    :catchall_2
    move-exception v1

    .line 66
    :try_start_7
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 67
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 68
    :cond_0
    :goto_2
    monitor-exit p1

    .line 69
    return-void

    .line 70
    :goto_3
    :try_start_9
    monitor-exit p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 71
    throw v0
.end method

.method public final x()V
    .locals 14

    .line 1
    invoke-super {p0}, Landroid/view/SurfaceView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 5
    .line 6
    iget-boolean v1, v0, Lcom/auris/milk/MilkRenderer;->P:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget v7, v0, Lcom/auris/milk/MilkRenderer;->b:I

    .line 11
    .line 12
    iget v8, v0, Lcom/auris/milk/MilkRenderer;->d:I

    .line 13
    .line 14
    iget-object v1, v0, Lcom/auris/milk/MilkRenderer;->х:Lcom/auris/milk/MilkLoader;

    .line 15
    .line 16
    iget v9, v1, Lcom/auris/milk/MilkLoader;->х:I

    .line 17
    .line 18
    iget v10, v1, Lcom/auris/milk/MilkLoader;->Х:F

    .line 19
    .line 20
    iget v11, v1, Lcom/auris/milk/MilkLoader;->X:F

    .line 21
    .line 22
    iget v12, v1, Lcom/auris/milk/MilkLoader;->x:F

    .line 23
    .line 24
    iget v13, v0, Lcom/auris/milk/MilkRenderer;->O:F

    .line 25
    .line 26
    iget-object v0, v1, Lcom/auris/milk/MilkLoader;->P:[Lׅ/f0;

    .line 27
    .line 28
    new-instance v2, Lcom/auris/milk/MilkRenderer;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v5, 0x2

    .line 35
    sget-boolean v6, Lׅ/i90;->A:Z

    .line 36
    .line 37
    move-object v4, p0

    .line 38
    invoke-direct/range {v2 .. v13}, Lcom/auris/milk/MilkRenderer;-><init>(Landroid/content/Context;Landroid/view/View;IIIIIFFFF)V

    .line 39
    .line 40
    .line 41
    iget-object v1, v2, Lcom/auris/milk/MilkRenderer;->х:Lcom/auris/milk/MilkLoader;

    .line 42
    .line 43
    iput-object v0, v1, Lcom/auris/milk/MilkLoader;->P:[Lׅ/f0;

    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public final y()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/auris/milk/MilkRenderer;->P:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auris/widget/player/MilkWidget;->H:Lcom/auris/widget/MsgBus;

    .line 8
    .line 9
    invoke-interface {v1, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/auris/widget/player/MilkWidget;->H:Lcom/auris/widget/MsgBus;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auris/widget/player/MilkWidget;->P:Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    invoke-interface {v2, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/auris/widget/player/MilkWidget;->P:Lcom/auris/widget/MsgBus;

    .line 22
    .line 23
    :cond_0
    iget-boolean v1, v0, Lcom/auris/milk/MilkRenderer;->P:Z

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auris/milk/MilkRenderer;->С()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final А(ZZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/auris/milk/MilkRenderer;->B(ZZZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final В(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auris/milk/MilkRenderer;->с(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final К()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/MilkWidget;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auris/widget/player/MilkWidget;->o:Z

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/auris/widget/player/MilkWidget;->C:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v2, p0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    iget-object v1, p0, Lcom/auris/widget/player/MilkWidget;->р:Lcom/auris/widget/MsgBus;

    .line 19
    .line 20
    const v3, 0x7f0d00ec

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    move-object v2, p0

    .line 25
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput-boolean v0, v2, Lcom/auris/widget/player/MilkWidget;->p:Z

    .line 30
    .line 31
    :goto_1
    return-void
.end method

.method public final Х()V
    .locals 7

    .line 1
    sget-object v0, Lׅ/c40;->n:Lׅ/av1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/auris/milk/MilkRenderer;->х:Lcom/auris/milk/MilkLoader;

    .line 8
    .line 9
    iput v0, v1, Lcom/auris/milk/MilkLoader;->К:I

    .line 10
    .line 11
    sget-object v0, Lׅ/c40;->r:Lׅ/av1;

    .line 12
    .line 13
    iget v0, v0, Lׅ/qg0;->А:I

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const/16 v3, 0xa

    .line 17
    .line 18
    if-ge v0, v3, :cond_0

    .line 19
    .line 20
    shl-int v0, v2, v0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const v0, 0x7fffffff

    .line 24
    .line 25
    .line 26
    :goto_0
    iput v0, v1, Lcom/auris/milk/MilkLoader;->K:I

    .line 27
    .line 28
    sget-object v0, Lׅ/c40;->s:Lׅ/av1;

    .line 29
    .line 30
    iget v0, v0, Lׅ/qg0;->А:I

    .line 31
    .line 32
    int-to-float v0, v0

    .line 33
    const/high16 v4, 0x42c80000    # 100.0f

    .line 34
    .line 35
    div-float/2addr v0, v4

    .line 36
    iget v5, p0, Lcom/auris/widget/player/MilkWidget;->x:F

    .line 37
    .line 38
    mul-float v0, v0, v5

    .line 39
    .line 40
    iput v0, v1, Lcom/auris/milk/MilkLoader;->y:F

    .line 41
    .line 42
    sget-object v0, Lׅ/c40;->q:Lׅ/av1;

    .line 43
    .line 44
    iget v0, v0, Lׅ/qg0;->А:I

    .line 45
    .line 46
    int-to-float v0, v0

    .line 47
    div-float/2addr v0, v4

    .line 48
    iget v4, p0, Lcom/auris/widget/player/MilkWidget;->y:F

    .line 49
    .line 50
    mul-float v0, v0, v4

    .line 51
    .line 52
    iput v0, v1, Lcom/auris/milk/MilkLoader;->у:F

    .line 53
    .line 54
    sget-object v0, Lׅ/c40;->q0:Lׅ/av1;

    .line 55
    .line 56
    iget v0, v0, Lׅ/qg0;->А:I

    .line 57
    .line 58
    sget-object v4, Lׅ/c40;->r0:Lׅ/dv1;

    .line 59
    .line 60
    iget-object v4, v4, Lׅ/fy1;->А:Ljava/lang/String;

    .line 61
    .line 62
    iget-boolean v5, p0, Lcom/auris/widget/player/MilkWidget;->K:Z

    .line 63
    .line 64
    const/4 v6, 0x0

    .line 65
    if-eqz v5, :cond_1

    .line 66
    .line 67
    sget-object v5, Lׅ/c40;->s0:Lׅ/xu1;

    .line 68
    .line 69
    iget-boolean v5, v5, Lׅ/ih;->А:Z

    .line 70
    .line 71
    if-eqz v5, :cond_1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const/4 v2, 0x0

    .line 75
    :goto_1
    invoke-static {v0, v6, v3}, Lcom/auris/utils/Utils;->у(III)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iget v3, v1, Lcom/auris/milk/MilkLoader;->Н:I

    .line 80
    .line 81
    if-ne v0, v3, :cond_3

    .line 82
    .line 83
    iget-object v3, v1, Lcom/auris/milk/MilkLoader;->H:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {v3, v4}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_3

    .line 90
    .line 91
    iget-boolean v3, v1, Lcom/auris/milk/MilkLoader;->Р:Z

    .line 92
    .line 93
    if-eq v2, v3, :cond_2

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_2
    return-void

    .line 97
    :cond_3
    :goto_2
    iput v0, v1, Lcom/auris/milk/MilkLoader;->Н:I

    .line 98
    .line 99
    iput-object v4, v1, Lcom/auris/milk/MilkLoader;->H:Ljava/lang/String;

    .line 100
    .line 101
    iput-boolean v2, v1, Lcom/auris/milk/MilkLoader;->Р:Z

    .line 102
    .line 103
    iput v6, v1, Lcom/auris/milk/MilkLoader;->O:I

    .line 104
    .line 105
    return-void
.end method

.method public final у()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/MilkWidget;->C:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auris/widget/player/MilkWidget;->o:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/auris/widget/player/MilkWidget;->p:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    iget-object v1, p0, Lcom/auris/widget/player/MilkWidget;->р:Lcom/auris/widget/MsgBus;

    .line 16
    .line 17
    const v3, 0x7f0d00ec

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    move-object v2, p0

    .line 22
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, v2, Lcom/auris/widget/player/MilkWidget;->p:Z

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    move-object v2, p0

    .line 30
    return-void
.end method

.method public final х(IIII)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/MilkWidget;->B:Lcom/auris/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/auris/milk/MilkRenderer;->b(IIII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

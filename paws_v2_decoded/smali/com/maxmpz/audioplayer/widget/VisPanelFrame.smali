.class public final Lcom/maxmpz/audioplayer/widget/VisPanelFrame;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/ug0;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/hm1;
.implements Lׅ/rl;
.implements Lׅ/xb;
.implements Lׅ/wy0;
.implements Landroid/text/TextWatcher;


# static fields
.field public static final g0:[Ljava/lang/String;


# instance fields
.field public final D:Lcom/maxmpz/widget/MsgBus;

.field public E:Lcom/maxmpz/widget/list/PowerList;

.field public F:Lׅ/q82;

.field public G:Lׅ/q82;

.field public final I:I

.field public final J:I

.field public L:I

.field public M:Lׅ/zb;

.field public N:Lcom/maxmpz/widget/base/EditText;

.field public final Q:Lׅ/bn0;

.field public final R:Lcom/maxmpz/widget/StateBus;

.field public final S:Lcom/maxmpz/widget/MsgBus;

.field public T:Lׅ/xt0;

.field public U:J

.field public V:Lׅ/s51;

.field public W:Ljava/lang/String;

.field public final a0:Ljava/util/HashMap;

.field public final b0:Landroid/content/pm/PackageManager;

.field public c0:Lׅ/u62;

.field public d0:Lׅ/k32;

.field public e0:Lׅ/k32;

.field public f0:Z

.field public final t:Lׅ/xf0;

.field public u:I

.field public final v:Lׅ/hm;

.field public w:Lcom/maxmpz/widget/base/Shim;

.field public final z:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const-string v4, "milk_preset_containers.type"

    .line 2
    .line 3
    const-string v5, "milk_presets.rating"

    .line 4
    .line 5
    const-string v0, "milk_presets._id"

    .line 6
    .line 7
    const-string v1, "milk_presets.name"

    .line 8
    .line 9
    const-string v2, "milk_presets.author"

    .line 10
    .line 11
    const-string v3, "milk_preset_containers.name"

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->g0:[Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 11

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    new-instance v0, Lׅ/xf0;

    const/16 v1, 0x8

    const/4 v2, 0x0

    .line 4
    invoke-direct {v0, v1, v2}, Lׅ/xf0;-><init>(II)V

    .line 5
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->t:Lׅ/xf0;

    .line 6
    iput v2, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    const/4 v3, -0x1

    .line 7
    iput v3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->L:I

    .line 8
    new-instance v3, Lׅ/bn0;

    const/16 v4, 0x20

    invoke-direct {v3, v4}, Lׅ/bn0;-><init>(I)V

    iput-object v3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->Q:Lׅ/bn0;

    .line 9
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->a0:Ljava/util/HashMap;

    .line 10
    new-instance v4, Lׅ/hm;

    const/4 v10, 0x0

    move-object v9, p0

    move-object v5, p1

    move-object v6, p2

    move v7, p3

    move v8, p4

    invoke-direct/range {v4 .. v10}, Lׅ/hm;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;Lׅ/dm;)V

    iput-object v4, v9, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    const p1, 0x7f0d015b

    .line 11
    invoke-static {v5, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object p1

    iput-object p1, v9, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->D:Lcom/maxmpz/widget/MsgBus;

    const p1, 0x7f0d015d

    .line 12
    invoke-static {v5, p1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object p1

    iput-object p1, v9, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->z:Lcom/maxmpz/widget/MsgBus;

    const p1, 0x7f0d0033

    .line 13
    invoke-static {v5, p1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    move-result-object p1

    iput-object p1, v9, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->R:Lcom/maxmpz/widget/StateBus;

    .line 14
    invoke-interface {p1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    move-result-object p1

    iput-object p1, v9, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->S:Lcom/maxmpz/widget/MsgBus;

    .line 15
    sget-object p1, Lׅ/m91;->T0:[I

    invoke-virtual {v5, v6, p1, v7, v8}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/16 p2, 0x64

    .line 16
    invoke-virtual {p1, v2, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, v9, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->I:I

    const/4 p3, 0x1

    .line 17
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, v9, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->J:I

    .line 18
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    const/high16 p1, 0x7f080000

    .line 19
    invoke-virtual {v5, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/16 p2, 0xa

    invoke-virtual {v0, p2, p1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    const p1, 0x7f080a75

    .line 20
    invoke-virtual {v5, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x5

    invoke-virtual {v0, p2, p1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    const p1, 0x7f080a74

    .line 21
    invoke-virtual {v5, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p3, p1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    const p1, 0x7f080a76

    .line 22
    invoke-virtual {v5, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/16 p2, 0x14

    invoke-virtual {v0, p2, p1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    const p1, 0x7f080002

    .line 23
    invoke-virtual {v5, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/16 p2, 0xf

    invoke-virtual {v0, p2, p1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    const p1, 0x7f080a77

    .line 24
    invoke-virtual {v5, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 25
    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p1

    iput-object p1, v9, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->b0:Landroid/content/pm/PackageManager;

    .line 26
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1c

    if-lt p1, p2, :cond_0

    .line 27
    sget-object p1, Lׅ/iz0;->В:Lׅ/у;

    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final I0(Lׅ/nm1;IZ)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    iget-object v2, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->E:Lcom/maxmpz/widget/list/PowerList;

    .line 6
    .line 7
    if-eqz v2, :cond_9

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v4, v2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 14
    .line 15
    invoke-virtual {v4}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 20
    .line 21
    iget-object v6, v5, Lׅ/hm;->B:Lׅ/em;

    .line 22
    .line 23
    iget v7, v6, Lׅ/em;->А:I

    .line 24
    .line 25
    const-wide/16 v8, -0x1

    .line 26
    .line 27
    const/4 v10, -0x1

    .line 28
    if-ne v0, v7, :cond_5

    .line 29
    .line 30
    instance-of v7, v4, Lׅ/ju0;

    .line 31
    .line 32
    if-eqz v7, :cond_5

    .line 33
    .line 34
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->G:Lׅ/q82;

    .line 35
    .line 36
    iget-object v6, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->d0:Lׅ/k32;

    .line 37
    .line 38
    const/4 v7, 0x1

    .line 39
    const/4 v11, 0x0

    .line 40
    if-nez v6, :cond_0

    .line 41
    .line 42
    new-instance v6, Lׅ/n62;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v12

    .line 48
    invoke-virtual {v12}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 49
    .line 50
    .line 51
    move-result-object v12

    .line 52
    iget v12, v12, Landroid/util/DisplayMetrics;->density:F

    .line 53
    .line 54
    iget v13, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->J:I

    .line 55
    .line 56
    invoke-direct {v6, v7, v13, v12}, Lׅ/n62;-><init>(IIF)V

    .line 57
    .line 58
    .line 59
    const v12, 0x7f0d029d

    .line 60
    .line 61
    .line 62
    iput v12, v6, Lׅ/k0;->с:I

    .line 63
    .line 64
    new-instance v12, Lׅ/z12;

    .line 65
    .line 66
    new-instance v13, Lׅ/k90;

    .line 67
    .line 68
    new-instance v14, Lׅ/qo;

    .line 69
    .line 70
    invoke-direct {v14, v3}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v13, v14, v11}, Lׅ/k90;-><init>(Lׅ/qo;Z)V

    .line 74
    .line 75
    .line 76
    invoke-direct {v12, v13}, Lׅ/z12;-><init>(Lׅ/fc;)V

    .line 77
    .line 78
    .line 79
    new-instance v3, Lׅ/k32;

    .line 80
    .line 81
    invoke-direct {v3, v6, v0, v12, v11}, Lׅ/k32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    iput-object v3, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->d0:Lׅ/k32;

    .line 85
    .line 86
    move-object/from16 v16, v3

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_0
    move-object/from16 v16, v6

    .line 90
    .line 91
    :goto_0
    move-object v3, v4

    .line 92
    check-cast v3, Lׅ/ys1;

    .line 93
    .line 94
    invoke-interface {v3}, Lׅ/ys1;->H()I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    iget-object v6, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->F:Lׅ/q82;

    .line 99
    .line 100
    invoke-virtual {v6, v3}, Lׅ/cd;->х(I)J

    .line 101
    .line 102
    .line 103
    move-result-wide v18

    .line 104
    cmp-long v6, v18, v8

    .line 105
    .line 106
    if-eqz v6, :cond_1

    .line 107
    .line 108
    iget-object v6, v4, Lׅ/aj0;->B:Lׅ/p9;

    .line 109
    .line 110
    invoke-virtual {v6}, Lׅ/p9;->B()I

    .line 111
    .line 112
    .line 113
    move-result v21

    .line 114
    iget-object v4, v4, Lׅ/aj0;->B:Lׅ/p9;

    .line 115
    .line 116
    invoke-virtual {v4}, Lׅ/p9;->А()I

    .line 117
    .line 118
    .line 119
    move-result v22

    .line 120
    const/16 v23, 0x0

    .line 121
    .line 122
    iget-object v0, v0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 123
    .line 124
    move-object/from16 v17, v0

    .line 125
    .line 126
    move/from16 v20, v3

    .line 127
    .line 128
    invoke-static/range {v17 .. v23}, Lׅ/i2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 129
    .line 130
    .line 131
    move-result v10

    .line 132
    move/from16 v17, v20

    .line 133
    .line 134
    move/from16 v18, v10

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_1
    move/from16 v17, v3

    .line 138
    .line 139
    const/16 v18, -0x1

    .line 140
    .line 141
    :goto_1
    iget-object v13, v2, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 142
    .line 143
    const/16 v21, 0x0

    .line 144
    .line 145
    const/4 v15, 0x0

    .line 146
    const-class v14, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;

    .line 147
    .line 148
    const/16 v19, 0x0

    .line 149
    .line 150
    const/16 v20, 0x1

    .line 151
    .line 152
    invoke-virtual/range {v13 .. v21}, Lׅ/l32;->X(Ljava/lang/Class;Lׅ/x22;Lׅ/k32;IIZZLׅ/f32;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_9

    .line 157
    .line 158
    iput v7, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 159
    .line 160
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->E:Lcom/maxmpz/widget/list/PowerList;

    .line 161
    .line 162
    const/4 v2, 0x0

    .line 163
    if-eqz v0, :cond_2

    .line 164
    .line 165
    iget-object v3, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->V:Lׅ/s51;

    .line 166
    .line 167
    if-eqz v3, :cond_2

    .line 168
    .line 169
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 170
    .line 171
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    iget-object v3, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->V:Lׅ/s51;

    .line 176
    .line 177
    invoke-static {v0, v3}, Lׅ/s21;->у(Lׅ/aj0;Lׅ/s51;)V

    .line 178
    .line 179
    .line 180
    iput-object v2, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->V:Lׅ/s51;

    .line 181
    .line 182
    :cond_2
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->w:Lcom/maxmpz/widget/base/Shim;

    .line 183
    .line 184
    if-nez v0, :cond_3

    .line 185
    .line 186
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-interface {v3}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    check-cast v3, Landroid/view/View;

    .line 195
    .line 196
    const v4, 0x7f0d02e4

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    instance-of v4, v3, Lcom/maxmpz/widget/base/Shim;

    .line 204
    .line 205
    if-eqz v4, :cond_3

    .line 206
    .line 207
    move-object v0, v3

    .line 208
    check-cast v0, Lcom/maxmpz/widget/base/Shim;

    .line 209
    .line 210
    iput-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->w:Lcom/maxmpz/widget/base/Shim;

    .line 211
    .line 212
    invoke-virtual {v0, v11, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0, v7}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 216
    .line 217
    .line 218
    :cond_3
    if-eqz v0, :cond_4

    .line 219
    .line 220
    iput-object v5, v0, Lcom/maxmpz/widget/base/Shim;->B:Lׅ/vt1;

    .line 221
    .line 222
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 223
    .line 224
    .line 225
    :cond_4
    const/4 v4, 0x0

    .line 226
    const/4 v5, 0x0

    .line 227
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->z:Lcom/maxmpz/widget/MsgBus;

    .line 228
    .line 229
    const v2, 0x7f0d0058

    .line 230
    .line 231
    .line 232
    const v3, 0x7f0d02e8

    .line 233
    .line 234
    .line 235
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    return-void

    .line 239
    :cond_5
    iget v3, v6, Lׅ/em;->B:I

    .line 240
    .line 241
    if-ne v0, v3, :cond_9

    .line 242
    .line 243
    instance-of v0, v4, Lׅ/n62;

    .line 244
    .line 245
    if-eqz v0, :cond_9

    .line 246
    .line 247
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u1()Lׅ/k32;

    .line 248
    .line 249
    .line 250
    move-result-object v14

    .line 251
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->G:Lׅ/q82;

    .line 252
    .line 253
    iget v3, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->L:I

    .line 254
    .line 255
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->T:Lׅ/xt0;

    .line 256
    .line 257
    if-ne v3, v10, :cond_6

    .line 258
    .line 259
    if-eqz v5, :cond_6

    .line 260
    .line 261
    iget-wide v5, v5, Lׅ/xt0;->В:J

    .line 262
    .line 263
    iget-object v3, v4, Lׅ/aj0;->B:Lׅ/p9;

    .line 264
    .line 265
    invoke-virtual {v3}, Lׅ/p9;->B()I

    .line 266
    .line 267
    .line 268
    move-result v19

    .line 269
    iget-object v3, v4, Lׅ/aj0;->B:Lׅ/p9;

    .line 270
    .line 271
    invoke-virtual {v3}, Lׅ/p9;->А()I

    .line 272
    .line 273
    .line 274
    move-result v20

    .line 275
    const/16 v21, 0x0

    .line 276
    .line 277
    iget-object v15, v0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 278
    .line 279
    const/16 v18, -0x1

    .line 280
    .line 281
    move-wide/from16 v16, v5

    .line 282
    .line 283
    invoke-static/range {v15 .. v21}, Lׅ/i2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 284
    .line 285
    .line 286
    move-result v3

    .line 287
    :cond_6
    move v15, v3

    .line 288
    iput v10, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->L:I

    .line 289
    .line 290
    iget-object v3, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->F:Lׅ/q82;

    .line 291
    .line 292
    if-eq v15, v10, :cond_7

    .line 293
    .line 294
    invoke-virtual {v0, v15}, Lׅ/cd;->х(I)J

    .line 295
    .line 296
    .line 297
    move-result-wide v16

    .line 298
    cmp-long v0, v16, v8

    .line 299
    .line 300
    if-eqz v0, :cond_7

    .line 301
    .line 302
    iget-object v0, v4, Lׅ/aj0;->B:Lׅ/p9;

    .line 303
    .line 304
    invoke-virtual {v0}, Lׅ/p9;->B()I

    .line 305
    .line 306
    .line 307
    move-result v19

    .line 308
    iget-object v0, v4, Lׅ/aj0;->B:Lׅ/p9;

    .line 309
    .line 310
    invoke-virtual {v0}, Lׅ/p9;->А()I

    .line 311
    .line 312
    .line 313
    move-result v20

    .line 314
    const/16 v21, 0x0

    .line 315
    .line 316
    iget-object v0, v3, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 317
    .line 318
    move/from16 v18, v15

    .line 319
    .line 320
    move-object v15, v0

    .line 321
    invoke-static/range {v15 .. v21}, Lׅ/i2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    move/from16 v15, v18

    .line 326
    .line 327
    goto :goto_2

    .line 328
    :cond_7
    const/4 v0, -0x1

    .line 329
    :goto_2
    if-eq v0, v10, :cond_8

    .line 330
    .line 331
    iget-object v3, v14, Lׅ/k32;->A:Ljava/lang/Object;

    .line 332
    .line 333
    check-cast v3, Lׅ/aj0;

    .line 334
    .line 335
    check-cast v3, Lׅ/ju0;

    .line 336
    .line 337
    iput v0, v3, Lׅ/P;->r:I

    .line 338
    .line 339
    :cond_8
    iget-object v11, v2, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 340
    .line 341
    const/16 v19, 0x0

    .line 342
    .line 343
    const/4 v13, 0x0

    .line 344
    const-class v12, Lcom/maxmpz/widget/list/PowerListSharedItemTransition;

    .line 345
    .line 346
    const/16 v17, 0x0

    .line 347
    .line 348
    const/16 v18, 0x1

    .line 349
    .line 350
    move/from16 v16, v0

    .line 351
    .line 352
    invoke-virtual/range {v11 .. v19}, Lׅ/l32;->X(Ljava/lang/Class;Lׅ/x22;Lׅ/k32;IIZZLׅ/f32;)Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    if-eqz v0, :cond_9

    .line 357
    .line 358
    const/4 v0, 0x2

    .line 359
    iput v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 360
    .line 361
    :cond_9
    return-void
.end method

.method public final J0(Landroid/view/View;)I
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d02e7

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_2

    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 11
    .line 12
    invoke-virtual {p1}, Lׅ/hm;->А()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const p1, 0x7f0d005b

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->z:Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    invoke-interface {v2, p1, v1, v1, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->N:Lcom/maxmpz/widget/base/EditText;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    const-string p1, ""

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v0, 0x1

    .line 50
    invoke-virtual {p1, v1, v0}, Lׅ/hm;->d(ZZ)V

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_0
    const/4 p1, 0x2

    .line 54
    return p1
.end method

.method public final O(Lׅ/s51;Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object p1, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    check-cast p1, Lcom/maxmpz/audioplayer/widget/VisPanelItemView;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0x7f0d029c

    .line 13
    .line 14
    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    iget-wide v0, p1, Lcom/maxmpz/widget/player/list/AAItemView;->w:J

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1, p2}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->w1(JLandroid/view/View;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public final synthetic O0(Lׅ/s51;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->E:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 6
    .line 7
    iget p3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 8
    .line 9
    const/4 p4, 0x1

    .line 10
    const/4 v0, 0x3

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    if-ne p3, p4, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1, p2, v2, v2, v1}, Lׅ/l32;->A(ZZZF)V

    .line 16
    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 21
    .line 22
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->M:Lׅ/zb;

    .line 23
    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Lׅ/zb;->B(Lׅ/xb;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v1()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    const/4 p4, 0x2

    .line 35
    if-ne p3, p4, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1, p2, v2, v2, v1}, Lׅ/l32;->A(ZZZF)V

    .line 38
    .line 39
    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v1()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 47
    .line 48
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->M:Lׅ/zb;

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Lׅ/zb;->B(Lׅ/xb;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    return-void
.end method

.method public final synthetic U(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic W(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final W0(Lׅ/nm1;F)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->E:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    :cond_0
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lׅ/ej0;->О(F)Z

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final f(Lׅ/s51;Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object p1, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    check-cast p1, Lcom/maxmpz/audioplayer/widget/VisPanelItemView;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v1, 0x7f0d029c

    .line 13
    .line 14
    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    iget-wide v0, p1, Lcom/maxmpz/widget/player/list/AAItemView;->w:J

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1, p2}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->w1(JLandroid/view/View;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method

.method public final synthetic h0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x2

    .line 2
    return p1
.end method

.method public final onAttachedToWindow()V
    .locals 12

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/view/ViewGroup;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lׅ/hm;->onViewAttachedToWindow(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->E:Lcom/maxmpz/widget/list/PowerList;

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    const v0, 0x7f0d02eb

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    move-object v4, v0

    .line 31
    check-cast v4, Lcom/maxmpz/widget/list/PowerList;

    .line 32
    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    invoke-static {v2}, Lׅ/oz1;->B(Landroid/content/Context;)Lׅ/u62;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    iput-object v3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->c0:Lׅ/u62;

    .line 40
    .line 41
    new-instance v0, Lׅ/q82;

    .line 42
    .line 43
    const/4 v5, 0x1

    .line 44
    move-object v1, p0

    .line 45
    invoke-direct/range {v0 .. v5}, Lׅ/q82;-><init>(Lcom/maxmpz/audioplayer/widget/VisPanelFrame;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;I)V

    .line 46
    .line 47
    .line 48
    iput-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->F:Lׅ/q82;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u1()Lׅ/k32;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v3, v4, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 55
    .line 56
    iget-object v5, v0, Lׅ/k32;->A:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v5, Lׅ/aj0;

    .line 59
    .line 60
    iget-object v6, v0, Lׅ/k32;->X:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v6, Lׅ/a61;

    .line 63
    .line 64
    iget-object v0, v0, Lׅ/k32;->x:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Lׅ/x61;

    .line 67
    .line 68
    invoke-virtual {v3, v5, v6, v0}, Lׅ/l32;->Х(Lׅ/aj0;Lׅ/a61;Lׅ/x61;)V

    .line 69
    .line 70
    .line 71
    iput-object v1, v4, Lcom/maxmpz/widget/list/PowerList;->P:Lׅ/ug0;

    .line 72
    .line 73
    iput-object v1, v4, Lcom/maxmpz/widget/list/PowerList;->o:Lcom/maxmpz/widget/base/FastLayout;

    .line 74
    .line 75
    iput-object v4, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->E:Lcom/maxmpz/widget/list/PowerList;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    move-object v1, p0

    .line 79
    :goto_0
    const v0, 0x7f0d02ea

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Lcom/maxmpz/widget/base/EditText;

    .line 87
    .line 88
    iput-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->N:Lcom/maxmpz/widget/base/EditText;

    .line 89
    .line 90
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 91
    .line 92
    .line 93
    sget-boolean v0, Lׅ/zb;->Р:Z

    .line 94
    .line 95
    invoke-static {v2}, Lׅ/mr;->b(Landroid/content/Context;)Lׅ/zb;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iput-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->M:Lׅ/zb;

    .line 100
    .line 101
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->z:Lcom/maxmpz/widget/MsgBus;

    .line 102
    .line 103
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 104
    .line 105
    .line 106
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->D:Lcom/maxmpz/widget/MsgBus;

    .line 107
    .line 108
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 109
    .line 110
    .line 111
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->S:Lcom/maxmpz/widget/MsgBus;

    .line 112
    .line 113
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 114
    .line 115
    .line 116
    const/4 v9, 0x0

    .line 117
    const/4 v10, 0x0

    .line 118
    iget-object v6, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->z:Lcom/maxmpz/widget/MsgBus;

    .line 119
    .line 120
    const v8, 0x7f0d00f0

    .line 121
    .line 122
    .line 123
    move-object v11, p0

    .line 124
    move-object v7, v1

    .line 125
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->R:Lcom/maxmpz/widget/StateBus;

    .line 129
    .line 130
    const v2, 0x7f0d00c4

    .line 131
    .line 132
    .line 133
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Lׅ/xt0;

    .line 138
    .line 139
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->x1(Lׅ/xt0;)V

    .line 140
    .line 141
    .line 142
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    const p1, 0x7f0d008e

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->R:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    const p2, 0x7f0d00c4

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lׅ/xt0;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->x1(Lׅ/xt0;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const p1, 0x7f0d0095

    .line 22
    .line 23
    .line 24
    if-ne p2, p1, :cond_1

    .line 25
    .line 26
    check-cast p5, Lׅ/xt0;

    .line 27
    .line 28
    invoke-virtual {p0, p5}, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->x1(Lׅ/xt0;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const p1, 0x7f0d0097

    .line 33
    .line 34
    .line 35
    const/4 p4, 0x0

    .line 36
    const/4 p5, 0x1

    .line 37
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 38
    .line 39
    if-eq p2, p1, :cond_5

    .line 40
    .line 41
    const p1, 0x7f0d0098

    .line 42
    .line 43
    .line 44
    if-ne p2, p1, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const p1, 0x7f0d0055

    .line 48
    .line 49
    .line 50
    if-eq p2, p1, :cond_4

    .line 51
    .line 52
    const p1, 0x7f0d0052

    .line 53
    .line 54
    .line 55
    if-eq p2, p1, :cond_4

    .line 56
    .line 57
    const p1, 0x7f0d0628

    .line 58
    .line 59
    .line 60
    if-eq p2, p1, :cond_4

    .line 61
    .line 62
    const p1, 0x7f0d0054

    .line 63
    .line 64
    .line 65
    if-ne p2, p1, :cond_3

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    const p1, 0x7f0d008b

    .line 69
    .line 70
    .line 71
    if-ne p2, p1, :cond_6

    .line 72
    .line 73
    if-nez p3, :cond_6

    .line 74
    .line 75
    invoke-virtual {v0}, Lׅ/hm;->А()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_6

    .line 80
    .line 81
    invoke-virtual {v0, p4, p5}, Lׅ/hm;->d(ZZ)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_4
    :goto_0
    invoke-virtual {v0}, Lׅ/hm;->А()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_6

    .line 90
    .line 91
    invoke-virtual {v0, p4, p5}, Lׅ/hm;->d(ZZ)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_5
    :goto_1
    if-eq p3, p5, :cond_6

    .line 96
    .line 97
    invoke-virtual {v0}, Lׅ/hm;->А()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_6

    .line 102
    .line 103
    invoke-virtual {v0, p4, p5}, Lׅ/hm;->d(ZZ)V

    .line 104
    .line 105
    .line 106
    :cond_6
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->S:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->z:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->D:Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->M:Lׅ/zb;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->M:Lׅ/zb;

    .line 30
    .line 31
    :cond_0
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->w:Lcom/maxmpz/widget/base/Shim;

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->z:Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    const v4, 0x7f0d00f0

    .line 38
    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    move-object v3, p0

    .line 42
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final onItemClick(Lׅ/s51;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/hm;->А()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->V:Lׅ/s51;

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v1}, Landroid/view/View;->setPressed(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->G:Lׅ/q82;

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    new-instance v1, Lׅ/q82;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    iget-object v4, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->c0:Lׅ/u62;

    .line 31
    .line 32
    iget-object v5, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->E:Lcom/maxmpz/widget/list/PowerList;

    .line 33
    .line 34
    const/4 v6, 0x0

    .line 35
    move-object v2, p0

    .line 36
    invoke-direct/range {v1 .. v6}, Lׅ/q82;-><init>(Lcom/maxmpz/audioplayer/widget/VisPanelFrame;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;I)V

    .line 37
    .line 38
    .line 39
    iput-object v1, v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->G:Lׅ/q82;

    .line 40
    .line 41
    invoke-virtual {v1}, Lׅ/cd;->С()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    move-object v2, p0

    .line 46
    iget-object v1, p1, Lׅ/eh0;->р:Lׅ/kl0;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    iget-object v3, v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->T:Lׅ/xt0;

    .line 51
    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    check-cast v1, Lׅ/uv0;

    .line 55
    .line 56
    iget v1, v1, Lׅ/uv0;->O:I

    .line 57
    .line 58
    iget v3, v3, Lׅ/xt0;->y:I

    .line 59
    .line 60
    if-eq v1, v3, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-virtual {v0}, Lׅ/hm;->B()V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lׅ/cd;->С()V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_3
    move-object v2, p0

    .line 72
    iget v0, p1, Lׅ/s51;->В:I

    .line 73
    .line 74
    iput v0, v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->L:I

    .line 75
    .line 76
    iget-object v0, p1, Lׅ/s51;->A:Landroid/view/View;

    .line 77
    .line 78
    check-cast v0, Lcom/maxmpz/audioplayer/widget/VisPanelItemView;

    .line 79
    .line 80
    const-wide/16 v3, -0x1

    .line 81
    .line 82
    if-nez v0, :cond_4

    .line 83
    .line 84
    move-wide v0, v3

    .line 85
    goto :goto_1

    .line 86
    :cond_4
    iget-wide v0, v0, Lcom/maxmpz/widget/player/list/AAItemView;->w:J

    .line 87
    .line 88
    :goto_1
    iget-object v5, v2, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->E:Lcom/maxmpz/widget/list/PowerList;

    .line 89
    .line 90
    if-eqz v5, :cond_5

    .line 91
    .line 92
    iget-object v5, v5, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 93
    .line 94
    invoke-virtual {v5}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-static {v5, p1}, Lׅ/s21;->у(Lׅ/aj0;Lׅ/s51;)V

    .line 99
    .line 100
    .line 101
    :cond_5
    iget v10, p1, Lׅ/s51;->В:I

    .line 102
    .line 103
    cmp-long p1, v0, v3

    .line 104
    .line 105
    if-eqz p1, :cond_6

    .line 106
    .line 107
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const v3, 0x7f0d0034

    .line 112
    .line 113
    .line 114
    invoke-static {p1, v3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    const/4 v11, 0x0

    .line 119
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 120
    .line 121
    .line 122
    move-result-object v12

    .line 123
    const v9, 0x7f0d00e7

    .line 124
    .line 125
    .line 126
    move-object v8, v2

    .line 127
    invoke-interface/range {v7 .. v12}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_6
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p2, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->W:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {p2, p1}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->W:Ljava/lang/String;

    .line 18
    .line 19
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->G:Lׅ/q82;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Lׅ/cd;->С()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final s0()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v2, v1}, Lׅ/hm;->d(ZZ)V

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    return v2
.end method

.method public final u0(IIZ)Z
    .locals 9

    .line 1
    const/4 p2, 0x1

    .line 2
    if-nez p3, :cond_0

    .line 3
    .line 4
    goto :goto_1

    .line 5
    :cond_0
    iget p3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 6
    .line 7
    if-nez p3, :cond_1

    .line 8
    .line 9
    iget-object p3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->F:Lׅ/q82;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    iget-object p3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->G:Lׅ/q82;

    .line 13
    .line 14
    :goto_0
    if-eqz p3, :cond_2

    .line 15
    .line 16
    invoke-virtual {p3, p1}, Lׅ/cd;->х(I)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    const-wide/16 v2, 0x0

    .line 21
    .line 22
    cmp-long p3, v0, v2

    .line 23
    .line 24
    if-eqz p3, :cond_2

    .line 25
    .line 26
    const-wide/16 v2, -0x1

    .line 27
    .line 28
    cmp-long p3, v0, v2

    .line 29
    .line 30
    if-eqz p3, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    const v2, 0x7f0d0034

    .line 37
    .line 38
    .line 39
    invoke-static {p3, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/4 v7, 0x0

    .line 44
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    const v5, 0x7f0d00e7

    .line 49
    .line 50
    .line 51
    move-object v4, p0

    .line 52
    move v6, p1

    .line 53
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    :goto_1
    return p2
.end method

.method public final u1()Lׅ/k32;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->e0:Lׅ/k32;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lׅ/ju0;

    .line 10
    .line 11
    iget v2, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->I:I

    .line 12
    .line 13
    invoke-direct {v1, v2}, Lׅ/ju0;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lׅ/ku0;

    .line 17
    .line 18
    new-instance v3, Lׅ/qo;

    .line 19
    .line 20
    invoke-direct {v3, v0}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {v2, v3, v1, v0}, Lׅ/w;-><init>(Lׅ/qo;Lׅ/v;Z)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lׅ/k32;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->F:Lׅ/q82;

    .line 30
    .line 31
    new-instance v4, Lׅ/d0;

    .line 32
    .line 33
    invoke-direct {v4, v2}, Lׅ/m0;-><init>(Lׅ/r61;)V

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v0, v1, v3, v4, v2}, Lׅ/k32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->e0:Lׅ/k32;

    .line 41
    .line 42
    :cond_0
    return-object v0
.end method

.method public final v1()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->M:Lׅ/zb;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->w:Lcom/maxmpz/widget/base/Shim;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 14
    .line 15
    iget-object v3, v0, Lcom/maxmpz/widget/base/Shim;->B:Lׅ/vt1;

    .line 16
    .line 17
    if-ne v3, v2, :cond_1

    .line 18
    .line 19
    iput-object v1, v0, Lcom/maxmpz/widget/base/Shim;->B:Lׅ/vt1;

    .line 20
    .line 21
    :cond_1
    const/16 v2, 0x8

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    :cond_2
    const/4 v0, 0x0

    .line 27
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 28
    .line 29
    const v2, 0x7f0d0059

    .line 30
    .line 31
    .line 32
    const v3, 0x7f0d02e8

    .line 33
    .line 34
    .line 35
    iget-object v4, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->z:Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    invoke-interface {v4, v2, v3, v0, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->f0:Z

    .line 41
    .line 42
    if-eqz v1, :cond_4

    .line 43
    .line 44
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->f0:Z

    .line 45
    .line 46
    sget-object v1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sget-object v1, Lׅ/q20;->Y:Lׅ/ci0;

    .line 52
    .line 53
    iget v1, v1, Lׅ/zf0;->А:I

    .line 54
    .line 55
    const/4 v2, 0x4

    .line 56
    if-eq v1, v2, :cond_3

    .line 57
    .line 58
    sget-object v1, Lׅ/pl2;->х:Lׅ/wt0;

    .line 59
    .line 60
    invoke-interface {v1}, Lׅ/wt0;->Х()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const v2, 0x7f0d015b

    .line 71
    .line 72
    .line 73
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const v2, 0x7f0d004a

    .line 78
    .line 79
    .line 80
    sget-object v3, Lׅ/cu0;->x:Lׅ/cu0;

    .line 81
    .line 82
    invoke-interface {v1, v2, v0, v0, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_4
    sget-object v1, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Lׅ/m30;->c(Z)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final w1(JLandroid/view/View;)V
    .locals 9

    .line 1
    check-cast p3, Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 2
    .line 3
    iget p3, p3, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->y:I

    .line 4
    .line 5
    add-int/lit8 v0, p3, 0x1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->Q:Lׅ/bn0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v2, p1, p2}, Lׅ/bn0;->B(IJ)I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    and-int/lit8 v3, v3, -0x8

    .line 15
    .line 16
    or-int/2addr v0, v3

    .line 17
    invoke-virtual {v1, v0, p1, p2}, Lׅ/bn0;->A(IJ)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    if-eq p3, v0, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    if-eq p3, v1, :cond_0

    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v6, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v2, 0x5

    .line 31
    const/4 v6, 0x5

    .line 32
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    const v1, 0x7f0d0037

    .line 37
    .line 38
    .line 39
    invoke-static {p3, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/4 v7, 0x0

    .line 44
    invoke-static {p1, p2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    const v5, 0x7f0d012e

    .line 49
    .line 50
    .line 51
    move-object v4, p0

    .line 52
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-boolean v0, v4, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->f0:Z

    .line 56
    .line 57
    return-void
.end method

.method public final x1(Lׅ/xt0;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->E:Lcom/maxmpz/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->F:Lׅ/q82;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->G:Lׅ/q82;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->T:Lׅ/xt0;

    .line 8
    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    iput-wide v3, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->U:J

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Lׅ/cd;->С()V

    .line 18
    .line 19
    .line 20
    :cond_0
    if-eqz v2, :cond_7

    .line 21
    .line 22
    iget-object p1, v2, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 23
    .line 24
    if-eqz p1, :cond_7

    .line 25
    .line 26
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-lez p1, :cond_7

    .line 31
    .line 32
    invoke-virtual {v2}, Lׅ/cd;->С()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget v3, p1, Lׅ/xt0;->y:I

    .line 37
    .line 38
    iget-wide v4, p1, Lׅ/xt0;->В:J

    .line 39
    .line 40
    iput-wide v4, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->U:J

    .line 41
    .line 42
    if-eqz v1, :cond_4

    .line 43
    .line 44
    iget-object v6, v1, Lׅ/eh0;->р:Lׅ/kl0;

    .line 45
    .line 46
    check-cast v6, Lׅ/uv0;

    .line 47
    .line 48
    if-eqz v6, :cond_3

    .line 49
    .line 50
    iget v6, v6, Lׅ/uv0;->O:I

    .line 51
    .line 52
    if-eq v6, v3, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    if-eqz v0, :cond_4

    .line 56
    .line 57
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->v:Lׅ/hm;

    .line 58
    .line 59
    invoke-virtual {v1}, Lׅ/hm;->А()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    iget p1, p1, Lׅ/xt0;->у:I

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    :goto_0
    iget p1, v1, Lׅ/cd;->c:I

    .line 72
    .line 73
    add-int/lit8 p1, p1, 0x1

    .line 74
    .line 75
    iput p1, v1, Lׅ/cd;->c:I

    .line 76
    .line 77
    invoke-virtual {v1}, Lׅ/cd;->С()V

    .line 78
    .line 79
    .line 80
    :cond_4
    :goto_1
    if-eqz v2, :cond_7

    .line 81
    .line 82
    iget p1, p0, Lcom/maxmpz/audioplayer/widget/VisPanelFrame;->u:I

    .line 83
    .line 84
    const/4 v1, 0x3

    .line 85
    if-ne p1, v1, :cond_7

    .line 86
    .line 87
    iget-object p1, v2, Lׅ/eh0;->р:Lׅ/kl0;

    .line 88
    .line 89
    check-cast p1, Lׅ/uv0;

    .line 90
    .line 91
    if-eqz p1, :cond_6

    .line 92
    .line 93
    iget p1, p1, Lׅ/uv0;->O:I

    .line 94
    .line 95
    if-eq p1, v3, :cond_5

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    if-eqz v0, :cond_7

    .line 99
    .line 100
    iget-object p1, v0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 101
    .line 102
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-static {p1, v4, v5}, Lׅ/s21;->p(Lׅ/aj0;J)Lׅ/s51;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-static {p1, v0}, Lׅ/s21;->у(Lׅ/aj0;Lׅ/s51;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_6
    :goto_2
    invoke-virtual {v2}, Lׅ/cd;->С()V

    .line 115
    .line 116
    .line 117
    :cond_7
    return-void
.end method

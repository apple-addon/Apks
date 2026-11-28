.class public final Lcom/auris/audioplayer/widget/VisPanelFrame;
.super Lcom/auris/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/lh0;
.implements Lcom/auris/widget/MsgBusSubscriber;
.implements Lׅ/tn1;
.implements Lׅ/gm;
.implements Lׅ/yb;
.implements Lׅ/c01;
.implements Landroid/text/TextWatcher;


# static fields
.field public static final g0:[Ljava/lang/String;


# instance fields
.field public final D:Lcom/auris/widget/MsgBus;

.field public E:Lcom/auris/widget/list/PowerList;

.field public F:Lׅ/a92;

.field public G:Lׅ/a92;

.field public final I:I

.field public final J:I

.field public L:I

.field public M:Lׅ/ac;

.field public N:Lcom/auris/widget/base/EditText;

.field public final Q:Lׅ/un0;

.field public final R:Lcom/auris/widget/StateBus;

.field public final S:Lcom/auris/widget/MsgBus;

.field public T:Lׅ/cv0;

.field public U:J

.field public V:Lׅ/x61;

.field public W:Ljava/lang/String;

.field public final a0:Ljava/util/HashMap;

.field public final b0:Landroid/content/pm/PackageManager;

.field public c0:Lׅ/e72;

.field public d0:Lׅ/l22;

.field public e0:Lׅ/l22;

.field public f0:Z

.field public final t:Lׅ/og0;

.field public u:I

.field public final v:Lׅ/xm;

.field public w:Lcom/auris/widget/base/Shim;

.field public final z:Lcom/auris/widget/MsgBus;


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
    sput-object v0, Lcom/auris/audioplayer/widget/VisPanelFrame;->g0:[Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 10

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v3, v4}, Lcom/auris/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    .line 5
    .line 6
    new-instance v7, Lׅ/og0;

    .line 7
    .line 8
    const/16 v8, 0x8

    .line 9
    .line 10
    const/4 v9, 0x0

    .line 11
    invoke-direct {v7, v8, v9}, Lׅ/og0;-><init>(II)V

    .line 12
    .line 13
    .line 14
    iput-object v7, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->t:Lׅ/og0;

    .line 15
    .line 16
    iput v9, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

    .line 17
    .line 18
    const/4 v0, -0x1

    .line 19
    iput v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->L:I

    .line 20
    .line 21
    new-instance v0, Lׅ/un0;

    .line 22
    .line 23
    const/16 v1, 0x20

    .line 24
    .line 25
    invoke-direct {v0, v1}, Lׅ/un0;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->Q:Lׅ/un0;

    .line 29
    .line 30
    new-instance v0, Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-direct {v0, v8}, Ljava/util/HashMap;-><init>(I)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->a0:Ljava/util/HashMap;

    .line 36
    .line 37
    new-instance v0, Lׅ/xm;

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    move-object v5, p0

    .line 41
    move-object v1, p1

    .line 42
    move-object v2, p2

    .line 43
    invoke-direct/range {v0 .. v6}, Lׅ/xm;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;Lׅ/tm;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, v5, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

    .line 47
    .line 48
    const p1, 0x7f0d015b

    .line 49
    .line 50
    .line 51
    invoke-static {v1, p1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, v5, Lcom/auris/audioplayer/widget/VisPanelFrame;->D:Lcom/auris/widget/MsgBus;

    .line 56
    .line 57
    const p1, 0x7f0d015d

    .line 58
    .line 59
    .line 60
    invoke-static {v1, p1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, v5, Lcom/auris/audioplayer/widget/VisPanelFrame;->z:Lcom/auris/widget/MsgBus;

    .line 65
    .line 66
    const p1, 0x7f0d0033

    .line 67
    .line 68
    .line 69
    invoke-static {v1, p1}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, v5, Lcom/auris/audioplayer/widget/VisPanelFrame;->R:Lcom/auris/widget/StateBus;

    .line 74
    .line 75
    invoke-interface {p1}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iput-object p1, v5, Lcom/auris/audioplayer/widget/VisPanelFrame;->S:Lcom/auris/widget/MsgBus;

    .line 80
    .line 81
    sget-object p1, Lׅ/wa1;->Q0:[I

    .line 82
    .line 83
    invoke-virtual {v1, v2, p1, v3, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const/16 p2, 0x64

    .line 88
    .line 89
    invoke-virtual {p1, v9, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iput v0, v5, Lcom/auris/audioplayer/widget/VisPanelFrame;->I:I

    .line 94
    .line 95
    const/4 v0, 0x1

    .line 96
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    iput p2, v5, Lcom/auris/audioplayer/widget/VisPanelFrame;->J:I

    .line 101
    .line 102
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 103
    .line 104
    .line 105
    const/high16 p1, 0x7f080000

    .line 106
    .line 107
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const/16 p2, 0xa

    .line 112
    .line 113
    invoke-virtual {v7, p2, p1}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    const p1, 0x7f0809ab

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    const/4 p2, 0x5

    .line 124
    invoke-virtual {v7, p2, p1}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    const p1, 0x7f0809aa

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {v7, v0, p1}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    const p1, 0x7f0809ac

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    const/16 p2, 0x14

    .line 145
    .line 146
    invoke-virtual {v7, p2, p1}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    const p1, 0x7f080002

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    const/16 p2, 0xf

    .line 157
    .line 158
    invoke-virtual {v7, p2, p1}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    const p1, 0x7f0809ad

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {v7, v8, p1}, Lׅ/og0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    iput-object p1, v5, Lcom/auris/audioplayer/widget/VisPanelFrame;->b0:Landroid/content/pm/PackageManager;

    .line 176
    .line 177
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 178
    .line 179
    const/16 p2, 0x1c

    .line 180
    .line 181
    if-lt p1, p2, :cond_0

    .line 182
    .line 183
    sget-object p1, Lׅ/n01;->В:Lׅ/у;

    .line 184
    .line 185
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 186
    .line 187
    .line 188
    :cond_0
    return-void
.end method


# virtual methods
.method public final H0(Lׅ/zn1;IZ)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    iget-object v2, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->E:Lcom/auris/widget/list/PowerList;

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
    iget-object v4, v2, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 14
    .line 15
    invoke-virtual {v4}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    iget-object v5, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

    .line 20
    .line 21
    iget-object v6, v5, Lׅ/xm;->B:Lׅ/um;

    .line 22
    .line 23
    iget v7, v6, Lׅ/um;->А:I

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
    instance-of v7, v4, Lׅ/ov0;

    .line 31
    .line 32
    if-eqz v7, :cond_5

    .line 33
    .line 34
    iget-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->G:Lׅ/a92;

    .line 35
    .line 36
    iget-object v6, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->d0:Lׅ/l22;

    .line 37
    .line 38
    const/4 v7, 0x1

    .line 39
    const/4 v11, 0x0

    .line 40
    if-nez v6, :cond_0

    .line 41
    .line 42
    new-instance v6, Lׅ/w62;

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
    iget v13, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->J:I

    .line 55
    .line 56
    invoke-direct {v6, v7, v13, v12}, Lׅ/w62;-><init>(IIF)V

    .line 57
    .line 58
    .line 59
    const v12, 0x7f0d029d

    .line 60
    .line 61
    .line 62
    iput v12, v6, Lׅ/h0;->с:I

    .line 63
    .line 64
    new-instance v12, Lׅ/m22;

    .line 65
    .line 66
    new-instance v13, Lׅ/sa0;

    .line 67
    .line 68
    new-instance v14, Lׅ/xp;

    .line 69
    .line 70
    invoke-direct {v14, v3}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v13, v14, v11}, Lׅ/sa0;-><init>(Lׅ/xp;Z)V

    .line 74
    .line 75
    .line 76
    invoke-direct {v12, v13}, Lׅ/m22;-><init>(Lׅ/hc;)V

    .line 77
    .line 78
    .line 79
    new-instance v3, Lׅ/l22;

    .line 80
    .line 81
    const/4 v13, 0x1

    .line 82
    invoke-direct {v3, v6, v0, v12, v13}, Lׅ/l22;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    iput-object v3, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->d0:Lׅ/l22;

    .line 86
    .line 87
    move-object/from16 v17, v3

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    move-object/from16 v17, v6

    .line 91
    .line 92
    :goto_0
    move-object v3, v4

    .line 93
    check-cast v3, Lׅ/ju1;

    .line 94
    .line 95
    invoke-interface {v3}, Lׅ/ju1;->H()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    iget-object v6, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->F:Lׅ/a92;

    .line 100
    .line 101
    invoke-virtual {v6, v3}, Lׅ/cd;->х(I)J

    .line 102
    .line 103
    .line 104
    move-result-wide v19

    .line 105
    cmp-long v6, v19, v8

    .line 106
    .line 107
    if-eqz v6, :cond_1

    .line 108
    .line 109
    iget-object v6, v4, Lׅ/rj0;->B:Lׅ/u9;

    .line 110
    .line 111
    invoke-virtual {v6}, Lׅ/u9;->B()I

    .line 112
    .line 113
    .line 114
    move-result v22

    .line 115
    iget-object v4, v4, Lׅ/rj0;->B:Lׅ/u9;

    .line 116
    .line 117
    invoke-virtual {v4}, Lׅ/u9;->А()I

    .line 118
    .line 119
    .line 120
    move-result v23

    .line 121
    const/16 v24, 0x0

    .line 122
    .line 123
    iget-object v0, v0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 124
    .line 125
    move-object/from16 v18, v0

    .line 126
    .line 127
    move/from16 v21, v3

    .line 128
    .line 129
    invoke-static/range {v18 .. v24}, Lׅ/l2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    move/from16 v18, v21

    .line 134
    .line 135
    move/from16 v19, v10

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_1
    move/from16 v18, v3

    .line 139
    .line 140
    const/16 v19, -0x1

    .line 141
    .line 142
    :goto_1
    iget-object v14, v2, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 143
    .line 144
    const/16 v22, 0x0

    .line 145
    .line 146
    const/16 v16, 0x0

    .line 147
    .line 148
    const-class v15, Lcom/auris/widget/list/PowerListSharedItemTransition;

    .line 149
    .line 150
    const/16 v20, 0x0

    .line 151
    .line 152
    const/16 v21, 0x1

    .line 153
    .line 154
    invoke-virtual/range {v14 .. v22}, Lׅ/x32;->X(Ljava/lang/Class;Lׅ/k32;Lׅ/l22;IIZZLcom/auris/audioplayer/widget/Navbar;)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_9

    .line 159
    .line 160
    iput v7, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

    .line 161
    .line 162
    iget-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->E:Lcom/auris/widget/list/PowerList;

    .line 163
    .line 164
    const/4 v2, 0x0

    .line 165
    if-eqz v0, :cond_2

    .line 166
    .line 167
    iget-object v3, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->V:Lׅ/x61;

    .line 168
    .line 169
    if-eqz v3, :cond_2

    .line 170
    .line 171
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 172
    .line 173
    invoke-virtual {v0}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    iget-object v3, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->V:Lׅ/x61;

    .line 178
    .line 179
    invoke-static {v0, v3}, Lׅ/yu0;->К(Lׅ/rj0;Lׅ/x61;)V

    .line 180
    .line 181
    .line 182
    iput-object v2, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->V:Lׅ/x61;

    .line 183
    .line 184
    :cond_2
    iget-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->w:Lcom/auris/widget/base/Shim;

    .line 185
    .line 186
    if-nez v0, :cond_3

    .line 187
    .line 188
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    invoke-interface {v3}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    check-cast v3, Landroid/view/View;

    .line 197
    .line 198
    const v4, 0x7f0d02e4

    .line 199
    .line 200
    .line 201
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    instance-of v4, v3, Lcom/auris/widget/base/Shim;

    .line 206
    .line 207
    if-eqz v4, :cond_3

    .line 208
    .line 209
    move-object v0, v3

    .line 210
    check-cast v0, Lcom/auris/widget/base/Shim;

    .line 211
    .line 212
    iput-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->w:Lcom/auris/widget/base/Shim;

    .line 213
    .line 214
    invoke-virtual {v0, v11, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0, v7}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 218
    .line 219
    .line 220
    :cond_3
    if-eqz v0, :cond_4

    .line 221
    .line 222
    iput-object v5, v0, Lcom/auris/widget/base/Shim;->B:Lׅ/ev1;

    .line 223
    .line 224
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 225
    .line 226
    .line 227
    :cond_4
    const/4 v4, 0x0

    .line 228
    const/4 v5, 0x0

    .line 229
    iget-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->z:Lcom/auris/widget/MsgBus;

    .line 230
    .line 231
    const v2, 0x7f0d0058

    .line 232
    .line 233
    .line 234
    const v3, 0x7f0d02e8

    .line 235
    .line 236
    .line 237
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    return-void

    .line 241
    :cond_5
    iget v3, v6, Lׅ/um;->B:I

    .line 242
    .line 243
    if-ne v0, v3, :cond_9

    .line 244
    .line 245
    instance-of v0, v4, Lׅ/w62;

    .line 246
    .line 247
    if-eqz v0, :cond_9

    .line 248
    .line 249
    invoke-virtual {v1}, Lcom/auris/audioplayer/widget/VisPanelFrame;->t1()Lׅ/l22;

    .line 250
    .line 251
    .line 252
    move-result-object v14

    .line 253
    iget-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->G:Lׅ/a92;

    .line 254
    .line 255
    iget v3, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->L:I

    .line 256
    .line 257
    iget-object v5, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->T:Lׅ/cv0;

    .line 258
    .line 259
    if-ne v3, v10, :cond_6

    .line 260
    .line 261
    if-eqz v5, :cond_6

    .line 262
    .line 263
    iget-wide v5, v5, Lׅ/cv0;->В:J

    .line 264
    .line 265
    iget-object v3, v4, Lׅ/rj0;->B:Lׅ/u9;

    .line 266
    .line 267
    invoke-virtual {v3}, Lׅ/u9;->B()I

    .line 268
    .line 269
    .line 270
    move-result v19

    .line 271
    iget-object v3, v4, Lׅ/rj0;->B:Lׅ/u9;

    .line 272
    .line 273
    invoke-virtual {v3}, Lׅ/u9;->А()I

    .line 274
    .line 275
    .line 276
    move-result v20

    .line 277
    const/16 v21, 0x0

    .line 278
    .line 279
    iget-object v15, v0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 280
    .line 281
    const/16 v18, -0x1

    .line 282
    .line 283
    move-wide/from16 v16, v5

    .line 284
    .line 285
    invoke-static/range {v15 .. v21}, Lׅ/l2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 286
    .line 287
    .line 288
    move-result v3

    .line 289
    :cond_6
    move v15, v3

    .line 290
    iput v10, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->L:I

    .line 291
    .line 292
    iget-object v3, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->F:Lׅ/a92;

    .line 293
    .line 294
    if-eq v15, v10, :cond_7

    .line 295
    .line 296
    invoke-virtual {v0, v15}, Lׅ/cd;->х(I)J

    .line 297
    .line 298
    .line 299
    move-result-wide v16

    .line 300
    cmp-long v0, v16, v8

    .line 301
    .line 302
    if-eqz v0, :cond_7

    .line 303
    .line 304
    iget-object v0, v4, Lׅ/rj0;->B:Lׅ/u9;

    .line 305
    .line 306
    invoke-virtual {v0}, Lׅ/u9;->B()I

    .line 307
    .line 308
    .line 309
    move-result v19

    .line 310
    iget-object v0, v4, Lׅ/rj0;->B:Lׅ/u9;

    .line 311
    .line 312
    invoke-virtual {v0}, Lׅ/u9;->А()I

    .line 313
    .line 314
    .line 315
    move-result v20

    .line 316
    const/16 v21, 0x0

    .line 317
    .line 318
    iget-object v0, v3, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 319
    .line 320
    move/from16 v18, v15

    .line 321
    .line 322
    move-object v15, v0

    .line 323
    invoke-static/range {v15 .. v21}, Lׅ/l2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    move/from16 v15, v18

    .line 328
    .line 329
    goto :goto_2

    .line 330
    :cond_7
    const/4 v0, -0x1

    .line 331
    :goto_2
    if-eq v0, v10, :cond_8

    .line 332
    .line 333
    iget-object v3, v14, Lׅ/l22;->A:Ljava/lang/Object;

    .line 334
    .line 335
    check-cast v3, Lׅ/rj0;

    .line 336
    .line 337
    check-cast v3, Lׅ/ov0;

    .line 338
    .line 339
    iput v0, v3, Lׅ/P;->q:I

    .line 340
    .line 341
    :cond_8
    iget-object v11, v2, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 342
    .line 343
    const/16 v19, 0x0

    .line 344
    .line 345
    const/4 v13, 0x0

    .line 346
    const-class v12, Lcom/auris/widget/list/PowerListSharedItemTransition;

    .line 347
    .line 348
    const/16 v17, 0x0

    .line 349
    .line 350
    const/16 v18, 0x1

    .line 351
    .line 352
    move/from16 v16, v0

    .line 353
    .line 354
    invoke-virtual/range {v11 .. v19}, Lׅ/x32;->X(Ljava/lang/Class;Lׅ/k32;Lׅ/l22;IIZZLcom/auris/audioplayer/widget/Navbar;)Z

    .line 355
    .line 356
    .line 357
    move-result v0

    .line 358
    if-eqz v0, :cond_9

    .line 359
    .line 360
    const/4 v0, 0x2

    .line 361
    iput v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

    .line 362
    .line 363
    :cond_9
    return-void
.end method

.method public final I0(Landroid/view/View;)I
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
    iget-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

    .line 11
    .line 12
    invoke-virtual {p1}, Lׅ/xm;->А()Z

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
    iget-object v2, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->z:Lcom/auris/widget/MsgBus;

    .line 24
    .line 25
    invoke-interface {v2, p1, v1, v1, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->N:Lcom/auris/widget/base/EditText;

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
    invoke-virtual {p1, v1, v0}, Lׅ/xm;->d(ZZ)V

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_0
    const/4 p1, 0x2

    .line 54
    return p1
.end method

.method public final N(Lׅ/zn1;ZII)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->E:Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    iget-object p1, p1, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 6
    .line 7
    iget p3, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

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
    invoke-virtual {p1, p2, v2, v2, v1}, Lׅ/x32;->A(ZZZF)V

    .line 16
    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    iput v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->M:Lׅ/ac;

    .line 23
    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Lׅ/ac;->B(Lׅ/yb;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/VisPanelFrame;->u1()V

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
    invoke-virtual {p1, p2, v2, v2, v1}, Lׅ/x32;->A(ZZZF)V

    .line 38
    .line 39
    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/VisPanelFrame;->u1()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    iput v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

    .line 47
    .line 48
    iget-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->M:Lׅ/ac;

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Lׅ/ac;->B(Lׅ/yb;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    return-void
.end method

.method public final synthetic N0(Lׅ/x61;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final O(Lׅ/x61;Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object p1, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 2
    .line 3
    check-cast p1, Lcom/auris/audioplayer/widget/VisPanelItemView;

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
    iget-wide v0, p1, Lcom/auris/widget/player/list/AAItemView;->w:J

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1, p2}, Lcom/auris/audioplayer/widget/VisPanelFrame;->v1(JLandroid/view/View;)V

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

.method public final synthetic T(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic V(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final V0(Lׅ/zn1;F)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->E:Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    iget v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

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
    iget-object p1, p1, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lׅ/vj0;->О(F)Z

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

.method public final f(Lׅ/x61;Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object p1, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 2
    .line 3
    check-cast p1, Lcom/auris/audioplayer/widget/VisPanelItemView;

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
    iget-wide v0, p1, Lcom/auris/widget/player/list/AAItemView;->w:J

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1, p2}, Lcom/auris/audioplayer/widget/VisPanelFrame;->v1(JLandroid/view/View;)V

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

.method public final synthetic g0(FF)V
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
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lׅ/xm;->onViewAttachedToWindow(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->E:Lcom/auris/widget/list/PowerList;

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
    check-cast v4, Lcom/auris/widget/list/PowerList;

    .line 32
    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    invoke-static {v2}, Lׅ/c22;->А(Landroid/content/Context;)Lׅ/e72;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    iput-object v3, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->c0:Lׅ/e72;

    .line 40
    .line 41
    new-instance v0, Lׅ/a92;

    .line 42
    .line 43
    const/4 v5, 0x1

    .line 44
    move-object v1, p0

    .line 45
    invoke-direct/range {v0 .. v5}, Lׅ/a92;-><init>(Lcom/auris/audioplayer/widget/VisPanelFrame;Landroid/content/Context;Lׅ/e72;Lcom/auris/widget/list/PowerList;I)V

    .line 46
    .line 47
    .line 48
    iput-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->F:Lׅ/a92;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/VisPanelFrame;->t1()Lׅ/l22;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v3, v4, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 55
    .line 56
    iget-object v5, v0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v5, Lׅ/rj0;

    .line 59
    .line 60
    iget-object v6, v0, Lׅ/l22;->X:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v6, Lׅ/f71;

    .line 63
    .line 64
    iget-object v0, v0, Lׅ/l22;->x:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, Lׅ/c81;

    .line 67
    .line 68
    invoke-virtual {v3, v5, v6, v0}, Lׅ/x32;->Х(Lׅ/rj0;Lׅ/f71;Lׅ/c81;)V

    .line 69
    .line 70
    .line 71
    iput-object v1, v4, Lcom/auris/widget/list/PowerList;->P:Lׅ/lh0;

    .line 72
    .line 73
    iput-object v1, v4, Lcom/auris/widget/list/PowerList;->o:Lcom/auris/widget/base/FastLayout;

    .line 74
    .line 75
    iput-object v4, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->E:Lcom/auris/widget/list/PowerList;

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
    check-cast v0, Lcom/auris/widget/base/EditText;

    .line 87
    .line 88
    iput-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->N:Lcom/auris/widget/base/EditText;

    .line 89
    .line 90
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 91
    .line 92
    .line 93
    sget-boolean v0, Lׅ/ac;->Р:Z

    .line 94
    .line 95
    invoke-static {v2}, Lׅ/uh;->k(Landroid/content/Context;)Lׅ/ac;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iput-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->M:Lׅ/ac;

    .line 100
    .line 101
    iget-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->z:Lcom/auris/widget/MsgBus;

    .line 102
    .line 103
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 104
    .line 105
    .line 106
    iget-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->D:Lcom/auris/widget/MsgBus;

    .line 107
    .line 108
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 109
    .line 110
    .line 111
    iget-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->S:Lcom/auris/widget/MsgBus;

    .line 112
    .line 113
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 114
    .line 115
    .line 116
    const/4 v9, 0x0

    .line 117
    const/4 v10, 0x0

    .line 118
    iget-object v6, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->z:Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v6 .. v11}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    iget-object v0, v1, Lcom/auris/audioplayer/widget/VisPanelFrame;->R:Lcom/auris/widget/StateBus;

    .line 129
    .line 130
    const v2, 0x7f0d00c4

    .line 131
    .line 132
    .line 133
    invoke-interface {v0, v2}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Lׅ/cv0;

    .line 138
    .line 139
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/widget/VisPanelFrame;->w1(Lׅ/cv0;)V

    .line 140
    .line 141
    .line 142
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 1

    .line 1
    const p1, 0x7f0d008e

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->R:Lcom/auris/widget/StateBus;

    .line 7
    .line 8
    const p2, 0x7f0d00c4

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lׅ/cv0;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/auris/audioplayer/widget/VisPanelFrame;->w1(Lׅ/cv0;)V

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
    check-cast p5, Lׅ/cv0;

    .line 27
    .line 28
    invoke-virtual {p0, p5}, Lcom/auris/audioplayer/widget/VisPanelFrame;->w1(Lׅ/cv0;)V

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
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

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
    invoke-virtual {v0}, Lׅ/xm;->А()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_6

    .line 80
    .line 81
    invoke-virtual {v0, p4, p5}, Lׅ/xm;->d(ZZ)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_4
    :goto_0
    invoke-virtual {v0}, Lׅ/xm;->А()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_6

    .line 90
    .line 91
    invoke-virtual {v0, p4, p5}, Lׅ/xm;->d(ZZ)V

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
    invoke-virtual {v0}, Lׅ/xm;->А()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_6

    .line 102
    .line 103
    invoke-virtual {v0, p4, p5}, Lׅ/xm;->d(ZZ)V

    .line 104
    .line 105
    .line 106
    :cond_6
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->S:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->z:Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->D:Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->M:Lׅ/ac;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Lׅ/ac;->х(Lׅ/yb;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->M:Lׅ/ac;

    .line 30
    .line 31
    :cond_0
    iput-object v1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->w:Lcom/auris/widget/base/Shim;

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    iget-object v2, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->z:Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v2 .. v7}, Lcom/auris/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-super {p0}, Lcom/auris/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final onItemClick(Lׅ/x61;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/xm;->А()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->V:Lׅ/x61;

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/x61;->A:Landroid/view/View;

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
    iget-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->G:Lׅ/a92;

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    new-instance v1, Lׅ/a92;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    iget-object v4, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->c0:Lׅ/e72;

    .line 31
    .line 32
    iget-object v5, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->E:Lcom/auris/widget/list/PowerList;

    .line 33
    .line 34
    const/4 v6, 0x0

    .line 35
    move-object v2, p0

    .line 36
    invoke-direct/range {v1 .. v6}, Lׅ/a92;-><init>(Lcom/auris/audioplayer/widget/VisPanelFrame;Landroid/content/Context;Lׅ/e72;Lcom/auris/widget/list/PowerList;I)V

    .line 37
    .line 38
    .line 39
    iput-object v1, v2, Lcom/auris/audioplayer/widget/VisPanelFrame;->G:Lׅ/a92;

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
    iget-object v1, p1, Lׅ/vh0;->р:Lׅ/em0;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    iget-object v3, v2, Lcom/auris/audioplayer/widget/VisPanelFrame;->T:Lׅ/cv0;

    .line 51
    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    check-cast v1, Lׅ/bx0;

    .line 55
    .line 56
    iget v1, v1, Lׅ/bx0;->O:I

    .line 57
    .line 58
    iget v3, v3, Lׅ/cv0;->y:I

    .line 59
    .line 60
    if-eq v1, v3, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-virtual {v0}, Lׅ/xm;->B()V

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
    iget v0, p1, Lׅ/x61;->В:I

    .line 73
    .line 74
    iput v0, v2, Lcom/auris/audioplayer/widget/VisPanelFrame;->L:I

    .line 75
    .line 76
    iget-object v0, p1, Lׅ/x61;->A:Landroid/view/View;

    .line 77
    .line 78
    check-cast v0, Lcom/auris/audioplayer/widget/VisPanelItemView;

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
    iget-wide v0, v0, Lcom/auris/widget/player/list/AAItemView;->w:J

    .line 87
    .line 88
    :goto_1
    iget-object v5, v2, Lcom/auris/audioplayer/widget/VisPanelFrame;->E:Lcom/auris/widget/list/PowerList;

    .line 89
    .line 90
    if-eqz v5, :cond_5

    .line 91
    .line 92
    iget-object v5, v5, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 93
    .line 94
    invoke-virtual {v5}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-static {v5, p1}, Lׅ/yu0;->К(Lׅ/rj0;Lׅ/x61;)V

    .line 99
    .line 100
    .line 101
    :cond_5
    iget v10, p1, Lׅ/x61;->В:I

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
    invoke-static {p1, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v7 .. v12}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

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
    iget-object p2, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->W:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {p2, p1}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    iput-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->W:Ljava/lang/String;

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->G:Lׅ/a92;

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

.method public final r0()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v2, v1}, Lׅ/xm;->d(ZZ)V

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    return v2
.end method

.method public final t0(IIZ)Z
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
    iget p3, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

    .line 6
    .line 7
    if-nez p3, :cond_1

    .line 8
    .line 9
    iget-object p3, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->F:Lׅ/a92;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    iget-object p3, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->G:Lׅ/a92;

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
    invoke-static {p3, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    :goto_1
    return p2
.end method

.method public final t1()Lׅ/l22;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->e0:Lׅ/l22;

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
    new-instance v1, Lׅ/ov0;

    .line 10
    .line 11
    iget v2, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->I:I

    .line 12
    .line 13
    invoke-direct {v1, v2}, Lׅ/ov0;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lׅ/pv0;

    .line 17
    .line 18
    new-instance v3, Lׅ/xp;

    .line 19
    .line 20
    invoke-direct {v3, v0}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {v2, v3, v1, v0}, Lׅ/w;-><init>(Lׅ/xp;Lׅ/v;Z)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lׅ/l22;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->F:Lׅ/a92;

    .line 30
    .line 31
    new-instance v4, Lׅ/a0;

    .line 32
    .line 33
    invoke-direct {v4, v2}, Lׅ/j0;-><init>(Lׅ/w71;)V

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    invoke-direct {v0, v1, v3, v4, v2}, Lׅ/l22;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->e0:Lׅ/l22;

    .line 41
    .line 42
    :cond_0
    return-object v0
.end method

.method public final u1()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->M:Lׅ/ac;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lׅ/ac;->х(Lׅ/yb;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->w:Lcom/auris/widget/base/Shim;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

    .line 14
    .line 15
    iget-object v3, v0, Lcom/auris/widget/base/Shim;->B:Lׅ/ev1;

    .line 16
    .line 17
    if-ne v3, v2, :cond_1

    .line 18
    .line 19
    iput-object v1, v0, Lcom/auris/widget/base/Shim;->B:Lׅ/ev1;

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
    iput v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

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
    iget-object v4, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->z:Lcom/auris/widget/MsgBus;

    .line 36
    .line 37
    invoke-interface {v4, v2, v3, v0, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-boolean v1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->f0:Z

    .line 41
    .line 42
    if-eqz v1, :cond_4

    .line 43
    .line 44
    iput-boolean v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->f0:Z

    .line 45
    .line 46
    sget-object v1, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    sget-object v1, Lׅ/c40;->W:Lׅ/ti0;

    .line 52
    .line 53
    iget v1, v1, Lׅ/qg0;->А:I

    .line 54
    .line 55
    const/4 v2, 0x4

    .line 56
    if-eq v1, v2, :cond_3

    .line 57
    .line 58
    sget-object v1, Lׅ/uh;->A:Lׅ/bv0;

    .line 59
    .line 60
    invoke-interface {v1}, Lׅ/bv0;->Х()Z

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
    invoke-static {v1, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const v2, 0x7f0d004a

    .line 78
    .line 79
    .line 80
    sget-object v3, Lׅ/hv0;->A:Lׅ/hv0;

    .line 81
    .line 82
    invoke-interface {v1, v2, v0, v0, v3}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_4
    sget-object v1, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Lׅ/y40;->С(Z)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final v1(JLandroid/view/View;)V
    .locals 9

    .line 1
    check-cast p3, Lcom/auris/widget/base/FastCheckBoxOnly;

    .line 2
    .line 3
    iget p3, p3, Lcom/auris/widget/base/FastCheckBoxOnly;->y:I

    .line 4
    .line 5
    add-int/lit8 v0, p3, 0x1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->Q:Lׅ/un0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v2, p1, p2}, Lׅ/un0;->B(IJ)I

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
    invoke-virtual {v1, v0, p1, p2}, Lׅ/un0;->A(IJ)V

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
    invoke-static {p3, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-boolean v0, v4, Lcom/auris/audioplayer/widget/VisPanelFrame;->f0:Z

    .line 56
    .line 57
    return-void
.end method

.method public final w1(Lׅ/cv0;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->E:Lcom/auris/widget/list/PowerList;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->F:Lׅ/a92;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->G:Lׅ/a92;

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->T:Lׅ/cv0;

    .line 8
    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    iput-wide v3, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->U:J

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
    iget v3, p1, Lׅ/cv0;->y:I

    .line 37
    .line 38
    iget-wide v4, p1, Lׅ/cv0;->В:J

    .line 39
    .line 40
    iput-wide v4, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->U:J

    .line 41
    .line 42
    if-eqz v1, :cond_4

    .line 43
    .line 44
    iget-object v6, v1, Lׅ/vh0;->р:Lׅ/em0;

    .line 45
    .line 46
    check-cast v6, Lׅ/bx0;

    .line 47
    .line 48
    if-eqz v6, :cond_3

    .line 49
    .line 50
    iget v6, v6, Lׅ/bx0;->O:I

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
    iget-object v1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->v:Lׅ/xm;

    .line 58
    .line 59
    invoke-virtual {v1}, Lׅ/xm;->А()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    iget p1, p1, Lׅ/cv0;->у:I

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Lcom/auris/widget/list/PowerList;->Z(I)V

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
    iget p1, p0, Lcom/auris/audioplayer/widget/VisPanelFrame;->u:I

    .line 83
    .line 84
    const/4 v1, 0x3

    .line 85
    if-ne p1, v1, :cond_7

    .line 86
    .line 87
    iget-object p1, v2, Lׅ/vh0;->р:Lׅ/em0;

    .line 88
    .line 89
    check-cast p1, Lׅ/bx0;

    .line 90
    .line 91
    if-eqz p1, :cond_6

    .line 92
    .line 93
    iget p1, p1, Lׅ/bx0;->O:I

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
    iget-object p1, v0, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 101
    .line 102
    invoke-virtual {p1}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-static {p1, v4, v5}, Lׅ/yu0;->р(Lׅ/rj0;J)Lׅ/x61;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-static {p1, v0}, Lׅ/yu0;->К(Lׅ/rj0;Lׅ/x61;)V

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

.class public abstract Lׅ/ye;
.super Lcom/auris/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lcom/auris/widget/MsgBusSubscriber;
.implements Lׅ/tm;
.implements Lׅ/un1;
.implements Lׅ/gm;


# instance fields
.field public final D:I

.field public E:Z

.field public F:Z

.field public G:Z

.field public I:Z

.field public final J:I

.field public L:[Ljava/lang/CharSequence;

.field public M:J

.field public N:Z

.field public final Q:I

.field public R:I

.field public S:Z

.field public final T:Lׅ/oy;

.field public U:Z

.field public final V:Lׅ/ve;

.field public final W:Lׅ/ve;

.field public final t:Lׅ/xm;

.field public u:Lcom/auris/widget/MsgBus;

.field public v:Lcom/auris/widget/base/FastTextView;

.field public w:Landroid/view/View;

.field public z:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v3, v4}, Lcom/auris/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 7
    .line 8
    iput-object v0, p0, Lׅ/ye;->u:Lcom/auris/widget/MsgBus;

    .line 9
    .line 10
    new-instance v0, Lׅ/ve;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, v1}, Lׅ/ve;-><init>(Lׅ/ye;I)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/ye;->V:Lׅ/ve;

    .line 17
    .line 18
    new-instance v0, Lׅ/ve;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-direct {v0, p0, v1}, Lׅ/ve;-><init>(Lׅ/ye;I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lׅ/ye;->W:Lׅ/ve;

    .line 25
    .line 26
    new-instance v0, Lׅ/xm;

    .line 27
    .line 28
    move-object v6, p0

    .line 29
    move-object v5, p0

    .line 30
    move-object v1, p1

    .line 31
    move-object v2, p2

    .line 32
    invoke-direct/range {v0 .. v6}, Lׅ/xm;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;Lׅ/tm;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, v5, Lׅ/ye;->t:Lׅ/xm;

    .line 36
    .line 37
    sget-object p1, Lׅ/wa1;->L0:[I

    .line 38
    .line 39
    invoke-virtual {v1, v2, p1, v3, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 p2, 0x0

    .line 44
    const/16 v0, 0xfa

    .line 45
    .line 46
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iput p2, v5, Lׅ/ye;->D:I

    .line 51
    .line 52
    const/4 p2, 0x1

    .line 53
    const v0, 0x7f0d0056

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    iput p2, v5, Lׅ/ye;->J:I

    .line 61
    .line 62
    const/4 p2, 0x2

    .line 63
    const/4 v0, -0x1

    .line 64
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    iput p2, v5, Lׅ/ye;->Q:I

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 71
    .line 72
    .line 73
    if-ltz p2, :cond_0

    .line 74
    .line 75
    new-instance p1, Lׅ/oy;

    .line 76
    .line 77
    const-class p2, Lׅ/xe;

    .line 78
    .line 79
    invoke-direct {p1, p2}, Lׅ/oy;-><init>(Ljava/lang/Class;)V

    .line 80
    .line 81
    .line 82
    iput-object p1, v5, Lׅ/ye;->T:Lׅ/oy;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    const/4 p1, 0x0

    .line 86
    iput-object p1, v5, Lׅ/ye;->T:Lׅ/oy;

    .line 87
    .line 88
    :goto_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 89
    .line 90
    const/16 p2, 0x1c

    .line 91
    .line 92
    if-lt p1, p2, :cond_1

    .line 93
    .line 94
    sget-object p1, Lׅ/n01;->В:Lׅ/у;

    .line 95
    .line 96
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 97
    .line 98
    .line 99
    :cond_1
    return-void
.end method


# virtual methods
.method public final H0(Lׅ/zn1;IZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final I0(Landroid/view/View;)I
    .locals 1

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
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lׅ/ye;->N:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Lׅ/ye;->t1()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 p1, 0x2

    .line 17
    return p1
.end method

.method public final N(Lׅ/zn1;ZII)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lׅ/ye;->I:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lׅ/ye;->I:Z

    .line 7
    .line 8
    iget-object p1, p0, Lׅ/ye;->W:Lׅ/ve;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x2

    .line 2
    return p1
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ye;->t:Lׅ/xm;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lׅ/xm;->onViewAttachedToWindow(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f0d015d

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lׅ/ye;->u:Lcom/auris/widget/MsgBus;

    .line 21
    .line 22
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 10

    .line 1
    iget v3, p0, Lׅ/ye;->J:I

    .line 2
    .line 3
    if-ne p2, v3, :cond_e

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    check-cast v4, Lcom/auris/widget/StateBus;

    .line 22
    .line 23
    const v5, 0x7f0d030b

    .line 24
    .line 25
    .line 26
    invoke-interface {v4, v5}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Landroid/app/Activity;

    .line 31
    .line 32
    if-eq v3, v5, :cond_0

    .line 33
    .line 34
    const v6, 0x7f0d03ec

    .line 35
    .line 36
    .line 37
    invoke-interface {v4, v6}, Lcom/auris/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Landroid/app/Activity;

    .line 42
    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    move-object v5, v4

    .line 46
    :cond_0
    const/4 v4, 0x2

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v8, 0x1

    .line 50
    if-ne v3, v5, :cond_6

    .line 51
    .line 52
    instance-of v3, p5, [I

    .line 53
    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    move-object v2, p5

    .line 57
    check-cast v2, [I

    .line 58
    .line 59
    array-length v3, v2

    .line 60
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    :goto_0
    array-length v9, v2

    .line 64
    if-ge v5, v9, :cond_1

    .line 65
    .line 66
    aget v9, v2, v5

    .line 67
    .line 68
    invoke-virtual {v0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    aput-object v9, v3, v5

    .line 73
    .line 74
    add-int/lit8 v5, v5, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    move-object v2, v3

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    move-object v2, p5

    .line 80
    :goto_1
    instance-of v0, v2, Ljava/lang/CharSequence;

    .line 81
    .line 82
    const/4 v3, 0x1

    .line 83
    const/4 v8, 0x0

    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    check-cast v2, Ljava/lang/CharSequence;

    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    new-array v7, v4, [Ljava/lang/CharSequence;

    .line 90
    .line 91
    aput-object v2, v7, v0

    .line 92
    .line 93
    const/4 v5, 0x0

    .line 94
    aput-object v5, v7, v3

    .line 95
    .line 96
    const/4 v3, 0x0

    .line 97
    move-object v1, p0

    .line 98
    move v6, p4

    .line 99
    move-object v4, v2

    .line 100
    move v2, p3

    .line 101
    invoke-virtual/range {v1 .. v8}, Lׅ/ye;->v1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    const/4 v0, 0x0

    .line 106
    instance-of v1, v2, [Ljava/lang/CharSequence;

    .line 107
    .line 108
    if-eqz v1, :cond_5

    .line 109
    .line 110
    move-object v7, v2

    .line 111
    check-cast v7, [Ljava/lang/CharSequence;

    .line 112
    .line 113
    array-length v1, v7

    .line 114
    if-lt v1, v3, :cond_10

    .line 115
    .line 116
    aget-object v4, v7, v0

    .line 117
    .line 118
    array-length v0, v7

    .line 119
    if-le v0, v3, :cond_4

    .line 120
    .line 121
    aget-object v6, v7, v3

    .line 122
    .line 123
    :cond_4
    move-object v5, v6

    .line 124
    const/4 v3, 0x0

    .line 125
    move-object v1, p0

    .line 126
    move v2, p3

    .line 127
    move v6, p4

    .line 128
    invoke-virtual/range {v1 .. v8}, Lׅ/ye;->v1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_5
    instance-of v0, v2, Lׅ/t12;

    .line 133
    .line 134
    if-eqz v0, :cond_10

    .line 135
    .line 136
    check-cast v2, Lׅ/t12;

    .line 137
    .line 138
    iget-object v4, v2, Lׅ/t12;->В:Ljava/lang/String;

    .line 139
    .line 140
    iget-object v5, v2, Lׅ/t12;->B:Ljava/lang/String;

    .line 141
    .line 142
    const/4 v7, 0x0

    .line 143
    const/4 v8, 0x1

    .line 144
    const/4 v3, 0x0

    .line 145
    move-object v1, p0

    .line 146
    move v2, p3

    .line 147
    move v6, p4

    .line 148
    invoke-virtual/range {v1 .. v8}, Lׅ/ye;->v1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_6
    const/4 v0, 0x0

    .line 153
    const/4 v3, 0x1

    .line 154
    new-instance v7, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    instance-of v8, p5, Ljava/lang/CharSequence;

    .line 160
    .line 161
    if-eqz v8, :cond_7

    .line 162
    .line 163
    invoke-virtual {p5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-static {v2}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    if-nez v4, :cond_a

    .line 172
    .line 173
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_7
    instance-of v8, p5, [Ljava/lang/CharSequence;

    .line 178
    .line 179
    if-eqz v8, :cond_a

    .line 180
    .line 181
    move-object v2, p5

    .line 182
    check-cast v2, [Ljava/lang/CharSequence;

    .line 183
    .line 184
    array-length v8, v2

    .line 185
    if-lt v8, v3, :cond_8

    .line 186
    .line 187
    aget-object v8, v2, v0

    .line 188
    .line 189
    invoke-static {v8}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result v8

    .line 193
    if-nez v8, :cond_8

    .line 194
    .line 195
    aget-object v8, v2, v0

    .line 196
    .line 197
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    :cond_8
    array-length v8, v2

    .line 201
    if-lt v8, v4, :cond_a

    .line 202
    .line 203
    aget-object v4, v2, v3

    .line 204
    .line 205
    invoke-static {v4}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    if-nez v4, :cond_a

    .line 210
    .line 211
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    if-lez v4, :cond_9

    .line 216
    .line 217
    const-string v4, "\n"

    .line 218
    .line 219
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    :cond_9
    aget-object v2, v2, v3

    .line 223
    .line 224
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    :cond_a
    :goto_2
    iget-boolean v2, p0, Lׅ/ye;->S:Z

    .line 228
    .line 229
    const-string v4, ""

    .line 230
    .line 231
    const-string v8, "ToastFrameLayout"

    .line 232
    .line 233
    if-nez v2, :cond_d

    .line 234
    .line 235
    if-eqz v5, :cond_d

    .line 236
    .line 237
    invoke-static {v7}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-nez v2, :cond_10

    .line 242
    .line 243
    :try_start_0
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-static {v7}, Lcom/auris/utils/TUtils;->А(Ljava/lang/CharSequence;)Z

    .line 248
    .line 249
    .line 250
    move-result v9

    .line 251
    if-eqz v9, :cond_b

    .line 252
    .line 253
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 254
    .line 255
    .line 256
    move-result-object v9

    .line 257
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    invoke-static {v9, v7, v0, v6, v6}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    if-eqz v6, :cond_b

    .line 266
    .line 267
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    goto :goto_3

    .line 272
    :catchall_0
    move-exception v0

    .line 273
    goto :goto_5

    .line 274
    :cond_b
    :goto_3
    const/16 v6, 0x7d0

    .line 275
    .line 276
    if-lt p4, v6, :cond_c

    .line 277
    .line 278
    const/4 v7, 0x1

    .line 279
    goto :goto_4

    .line 280
    :cond_c
    const/4 v7, 0x0

    .line 281
    :goto_4
    invoke-static {v5, v2, v7}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :goto_5
    invoke-static {v8, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :cond_d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 294
    .line 295
    const-string v2, "FAILED to show toast="

    .line 296
    .line 297
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-static {v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 311
    .line 312
    .line 313
    return-void

    .line 314
    :cond_e
    const v3, 0x7f0d0433

    .line 315
    .line 316
    .line 317
    if-ne p2, v3, :cond_10

    .line 318
    .line 319
    iget-object v0, p0, Lׅ/ye;->t:Lׅ/xm;

    .line 320
    .line 321
    invoke-virtual {v0}, Lׅ/xm;->А()Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-nez v0, :cond_10

    .line 326
    .line 327
    instance-of v0, p5, [Ljava/lang/CharSequence;

    .line 328
    .line 329
    if-eqz v0, :cond_10

    .line 330
    .line 331
    iget-object v0, p0, Lׅ/ye;->L:[Ljava/lang/CharSequence;

    .line 332
    .line 333
    move-object v2, p5

    .line 334
    check-cast v2, [Ljava/lang/CharSequence;

    .line 335
    .line 336
    invoke-static {v0, v2}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v0

    .line 340
    if-nez v0, :cond_f

    .line 341
    .line 342
    goto :goto_6

    .line 343
    :cond_f
    invoke-virtual {p0}, Lׅ/ye;->t1()V

    .line 344
    .line 345
    .line 346
    :cond_10
    :goto_6
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ye;->t:Lׅ/xm;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ye;->u:Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lׅ/ye;->L:[Ljava/lang/CharSequence;

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/ye;->V:Lׅ/ve;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lׅ/ye;->W:Lׅ/ve;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    invoke-super {p0}, Lcom/auris/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onFinishInflate()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_4

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const v4, 0x7f0d01e1

    .line 20
    .line 21
    .line 22
    if-ne v3, v4, :cond_0

    .line 23
    .line 24
    check-cast v2, Lcom/auris/widget/base/FastTextView;

    .line 25
    .line 26
    iput-object v2, p0, Lׅ/ye;->v:Lcom/auris/widget/base/FastTextView;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const v4, 0x7f0d001d

    .line 30
    .line 31
    .line 32
    if-ne v3, v4, :cond_1

    .line 33
    .line 34
    iput-object v2, p0, Lׅ/ye;->w:Landroid/view/View;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const v5, 0x7f0d001e

    .line 38
    .line 39
    .line 40
    if-ne v3, v5, :cond_2

    .line 41
    .line 42
    iput-object v2, p0, Lׅ/ye;->z:Landroid/view/View;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const v6, 0x7f0d021d

    .line 46
    .line 47
    .line 48
    if-ne v3, v6, :cond_3

    .line 49
    .line 50
    check-cast v2, Lcom/auris/widget/base/FastLayout;

    .line 51
    .line 52
    invoke-virtual {v2, v4}, Lcom/auris/widget/base/FastLayout;->i1(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iput-object v3, p0, Lׅ/ye;->w:Landroid/view/View;

    .line 57
    .line 58
    invoke-virtual {v2, v5}, Lcom/auris/widget/base/FastLayout;->i1(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iput-object v2, p0, Lׅ/ye;->z:Landroid/view/View;

    .line 63
    .line 64
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ye;->t:Lׅ/xm;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lׅ/xm;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public final requestLayout()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ye;->E:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/auris/widget/base/FastLayout;->requestLayout()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final t1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ye;->V:Lׅ/ve;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lׅ/ye;->F:Z

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, p0, Lׅ/ye;->R:I

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {v2}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    instance-of v3, v2, Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    check-cast v2, Lcom/auris/widget/app/BasePowerWidgetActivity;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/auris/widget/app/BasePowerWidgetActivity;->isActivityStarted()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    :cond_1
    :goto_0
    iget-object v2, p0, Lׅ/ye;->t:Lׅ/xm;

    .line 37
    .line 38
    invoke-virtual {v2, v1, v0}, Lׅ/xm;->d(ZZ)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final u1()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/ye;->T:Lׅ/oy;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    :goto_0
    move-object v5, p0

    .line 6
    goto :goto_2

    .line 7
    :cond_0
    iget v1, v0, Lׅ/oy;->A:I

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lׅ/oy;->х(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lׅ/xe;

    .line 18
    .line 19
    iget v0, v0, Lׅ/oy;->A:I

    .line 20
    .line 21
    if-lez v0, :cond_2

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    const/4 v0, 0x0

    .line 26
    :goto_1
    iget v3, v2, Lׅ/xe;->х:I

    .line 27
    .line 28
    iget v4, p0, Lׅ/ye;->Q:I

    .line 29
    .line 30
    if-lez v4, :cond_3

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    :cond_3
    move v10, v3

    .line 39
    iget v6, v2, Lׅ/xe;->В:I

    .line 40
    .line 41
    iget v7, v2, Lׅ/xe;->B:I

    .line 42
    .line 43
    iget-object v8, v2, Lׅ/xe;->А:Ljava/lang/CharSequence;

    .line 44
    .line 45
    iget-object v9, v2, Lׅ/xe;->A:Ljava/lang/CharSequence;

    .line 46
    .line 47
    iget-object v2, v2, Lׅ/xe;->Х:[Ljava/lang/CharSequence;

    .line 48
    .line 49
    move-object v11, v2

    .line 50
    check-cast v11, [Ljava/lang/CharSequence;

    .line 51
    .line 52
    const/4 v12, 0x0

    .line 53
    move-object v5, p0

    .line 54
    invoke-virtual/range {v5 .. v12}, Lׅ/ye;->w1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 55
    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    if-lez v4, :cond_4

    .line 60
    .line 61
    iput-boolean v1, v5, Lׅ/ye;->F:Z

    .line 62
    .line 63
    iget-object v0, v5, Lׅ/ye;->V:Lׅ/ve;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 66
    .line 67
    .line 68
    int-to-long v1, v4

    .line 69
    invoke-virtual {p0, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 70
    .line 71
    .line 72
    :cond_4
    :goto_2
    return-void
.end method

.method public final v1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V
    .locals 10

    .line 1
    move-object/from16 v0, p6

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v6, 0x2

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    array-length v7, v0

    .line 9
    if-eq v7, v6, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    move-object v6, v0

    .line 13
    goto :goto_2

    .line 14
    :cond_1
    :goto_1
    new-array v0, v6, [Ljava/lang/CharSequence;

    .line 15
    .line 16
    aput-object p3, v0, v1

    .line 17
    .line 18
    aput-object p4, v0, v2

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :goto_2
    iget v0, p0, Lׅ/ye;->Q:I

    .line 22
    .line 23
    if-ltz v0, :cond_2

    .line 24
    .line 25
    iget-object v7, p0, Lׅ/ye;->t:Lׅ/xm;

    .line 26
    .line 27
    invoke-virtual {v7}, Lׅ/xm;->А()Z

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    iget-object v9, p0, Lׅ/ye;->T:Lׅ/oy;

    .line 32
    .line 33
    if-eqz v8, :cond_3

    .line 34
    .line 35
    if-eqz v9, :cond_2

    .line 36
    .line 37
    iget v8, v9, Lׅ/oy;->A:I

    .line 38
    .line 39
    if-nez v8, :cond_3

    .line 40
    .line 41
    :cond_2
    move-object v0, p0

    .line 42
    move v1, p1

    .line 43
    move v2, p2

    .line 44
    move-object v3, p3

    .line 45
    move-object v4, p4

    .line 46
    move v5, p5

    .line 47
    move/from16 v7, p7

    .line 48
    .line 49
    goto/16 :goto_5

    .line 50
    .line 51
    :cond_3
    if-nez v0, :cond_5

    .line 52
    .line 53
    if-nez v9, :cond_4

    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_4
    new-instance v0, Lׅ/xe;

    .line 57
    .line 58
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 59
    .line 60
    .line 61
    iput p1, v0, Lׅ/xe;->В:I

    .line 62
    .line 63
    iput p2, v0, Lׅ/xe;->B:I

    .line 64
    .line 65
    iput-object p3, v0, Lׅ/xe;->А:Ljava/lang/CharSequence;

    .line 66
    .line 67
    iput-object p4, v0, Lׅ/xe;->A:Ljava/lang/CharSequence;

    .line 68
    .line 69
    iput p5, v0, Lׅ/xe;->х:I

    .line 70
    .line 71
    iput-object v6, v0, Lׅ/xe;->Х:[Ljava/lang/CharSequence;

    .line 72
    .line 73
    invoke-virtual {v9, v0}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_5
    if-nez v9, :cond_6

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    if-nez v9, :cond_7

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_7
    new-instance v8, Lׅ/xe;

    .line 84
    .line 85
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 86
    .line 87
    .line 88
    iput p1, v8, Lׅ/xe;->В:I

    .line 89
    .line 90
    iput p2, v8, Lׅ/xe;->B:I

    .line 91
    .line 92
    iput-object p3, v8, Lׅ/xe;->А:Ljava/lang/CharSequence;

    .line 93
    .line 94
    iput-object p4, v8, Lׅ/xe;->A:Ljava/lang/CharSequence;

    .line 95
    .line 96
    iput p5, v8, Lׅ/xe;->х:I

    .line 97
    .line 98
    iput-object v6, v8, Lׅ/xe;->Х:[Ljava/lang/CharSequence;

    .line 99
    .line 100
    invoke-virtual {v9, v8}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :goto_3
    iget p1, v9, Lׅ/oy;->A:I

    .line 104
    .line 105
    if-ne p1, v2, :cond_8

    .line 106
    .line 107
    invoke-virtual {v7}, Lׅ/xm;->А()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-nez p1, :cond_8

    .line 112
    .line 113
    iget-object p1, p0, Lׅ/ye;->L:[Ljava/lang/CharSequence;

    .line 114
    .line 115
    invoke-static {p1, v6}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_8

    .line 120
    .line 121
    invoke-virtual {p0}, Lׅ/ye;->u1()V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_8
    iget p1, p0, Lׅ/ye;->R:I

    .line 126
    .line 127
    const p2, 0x7fffffff

    .line 128
    .line 129
    .line 130
    if-eq p1, p2, :cond_a

    .line 131
    .line 132
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 133
    .line 134
    .line 135
    move-result-wide p1

    .line 136
    iget-wide v2, p0, Lׅ/ye;->M:J

    .line 137
    .line 138
    sub-long/2addr p1, v2

    .line 139
    int-to-long v2, v0

    .line 140
    sub-long/2addr v2, p1

    .line 141
    long-to-int p1, v2

    .line 142
    invoke-virtual {v7}, Lׅ/xm;->А()Z

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    if-nez p2, :cond_9

    .line 147
    .line 148
    if-lez p1, :cond_9

    .line 149
    .line 150
    iput-boolean v1, p0, Lׅ/ye;->F:Z

    .line 151
    .line 152
    iget-object p2, p0, Lׅ/ye;->V:Lׅ/ve;

    .line 153
    .line 154
    invoke-virtual {p0, p2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 155
    .line 156
    .line 157
    int-to-long v0, p1

    .line 158
    invoke-virtual {p0, p2, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_9
    invoke-virtual {p0}, Lׅ/ye;->t1()V

    .line 163
    .line 164
    .line 165
    :cond_a
    :goto_4
    return-void

    .line 166
    :goto_5
    invoke-virtual/range {v0 .. v7}, Lׅ/ye;->w1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 167
    .line 168
    .line 169
    return-void
.end method

.method public final w1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V
    .locals 6

    .line 1
    iput p5, p0, Lׅ/ye;->R:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lׅ/ye;->E:Z

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ye;->v:Lcom/auris/widget/base/FastTextView;

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/ye;->t:Lׅ/xm;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz p1, :cond_7

    .line 13
    .line 14
    iget-boolean v5, p0, Lׅ/ye;->U:Z

    .line 15
    .line 16
    if-nez v5, :cond_1

    .line 17
    .line 18
    if-eqz p7, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p7

    .line 24
    const v5, 0x7f010460

    .line 25
    .line 26
    .line 27
    invoke-static {p7, v5}, Lcom/auris/utils/AUtils;->u(Landroid/content/Context;I)I

    .line 28
    .line 29
    .line 30
    move-result p7

    .line 31
    invoke-static {p7}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 32
    .line 33
    .line 34
    move-result-object p7

    .line 35
    iput-object p7, v1, Lcom/auris/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iput-object v3, v1, Lcom/auris/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 39
    .line 40
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p7

    .line 44
    filled-new-array {p1}, [I

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {p7, v5}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 49
    .line 50
    .line 51
    move-result-object p7

    .line 52
    invoke-virtual {p7, v4, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_2

    .line 57
    .line 58
    move p1, v5

    .line 59
    :cond_2
    invoke-virtual {p7}, Landroid/content/res/TypedArray;->recycle()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Lׅ/xm;->А()Z

    .line 63
    .line 64
    .line 65
    move-result p7

    .line 66
    if-eqz p7, :cond_3

    .line 67
    .line 68
    const/4 p7, 0x0

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    const/16 p7, 0xfa

    .line 71
    .line 72
    :goto_1
    invoke-virtual {v1}, Lcom/auris/widget/base/FastTextView;->e()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-ne v5, p1, :cond_5

    .line 77
    .line 78
    iget-object p1, v1, Lcom/auris/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 79
    .line 80
    if-eqz p1, :cond_6

    .line 81
    .line 82
    instance-of v5, p1, Landroid/graphics/drawable/DrawableContainer;

    .line 83
    .line 84
    if-eqz v5, :cond_4

    .line 85
    .line 86
    move-object v5, p1

    .line 87
    check-cast v5, Landroid/graphics/drawable/DrawableContainer;

    .line 88
    .line 89
    invoke-virtual {v5, p7}, Landroid/graphics/drawable/DrawableContainer;->setEnterFadeDuration(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, p7}, Landroid/graphics/drawable/DrawableContainer;->setExitFadeDuration(I)V

    .line 93
    .line 94
    .line 95
    :cond_4
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 96
    .line 97
    .line 98
    iget-object p1, v1, Lcom/auris/widget/base/FastTextView;->q0:Lׅ/c50;

    .line 99
    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    iget-object p1, p1, Lׅ/c50;->A:Landroid/graphics/drawable/Drawable;

    .line 103
    .line 104
    if-eqz p1, :cond_6

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    invoke-virtual {v1, p1, p2, p7, v0}, Lcom/auris/widget/base/FastTextView;->F(IIIZ)V

    .line 111
    .line 112
    .line 113
    :cond_6
    :goto_2
    iput-boolean v0, p0, Lׅ/ye;->G:Z

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_7
    iput-boolean v4, p0, Lׅ/ye;->G:Z

    .line 117
    .line 118
    :goto_3
    iput-boolean v4, p0, Lׅ/ye;->E:Z

    .line 119
    .line 120
    iget-object p1, p0, Lׅ/ye;->w:Landroid/view/View;

    .line 121
    .line 122
    invoke-static {p1, p3}, Lׅ/w02;->Х(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    instance-of p2, p1, Lcom/auris/widget/base/TextView;

    .line 126
    .line 127
    if-eqz p2, :cond_8

    .line 128
    .line 129
    check-cast p1, Lcom/auris/widget/base/TextView;

    .line 130
    .line 131
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 136
    .line 137
    .line 138
    :cond_8
    iget-object p1, p0, Lׅ/ye;->z:Landroid/view/View;

    .line 139
    .line 140
    if-eqz p4, :cond_b

    .line 141
    .line 142
    invoke-interface {p4}, Ljava/lang/CharSequence;->length()I

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    if-nez p2, :cond_9

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_9
    instance-of p2, p4, Ljava/lang/String;

    .line 150
    .line 151
    if-eqz p2, :cond_a

    .line 152
    .line 153
    move-object p2, p4

    .line 154
    check-cast p2, Ljava/lang/String;

    .line 155
    .line 156
    invoke-static {p2}, Lcom/auris/utils/TUtils;->A(Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result p3

    .line 160
    if-eqz p3, :cond_a

    .line 161
    .line 162
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 163
    .line 164
    .line 165
    move-result-object p3

    .line 166
    invoke-static {p3, p2, v4, v3, v3}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 167
    .line 168
    .line 169
    move-result-object p4

    .line 170
    :cond_a
    invoke-static {p1, p4}, Lׅ/w02;->Х(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 171
    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_b
    :goto_4
    invoke-static {p1, v3}, Lׅ/w02;->Х(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    :goto_5
    instance-of p2, p1, Lcom/auris/widget/base/TextView;

    .line 178
    .line 179
    if-eqz p2, :cond_c

    .line 180
    .line 181
    check-cast p1, Lcom/auris/widget/base/TextView;

    .line 182
    .line 183
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 188
    .line 189
    .line 190
    new-instance p2, Lׅ/we;

    .line 191
    .line 192
    const/4 p3, 0x0

    .line 193
    invoke-direct {p2, p3, p0}, Lׅ/we;-><init>(ILjava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 197
    .line 198
    .line 199
    :cond_c
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 200
    .line 201
    .line 202
    move-result p1

    .line 203
    const/16 p2, 0x8

    .line 204
    .line 205
    if-ne p1, p2, :cond_d

    .line 206
    .line 207
    const/4 p1, 0x4

    .line 208
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 209
    .line 210
    .line 211
    const p2, 0x7f0d0133

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    check-cast p2, Lׅ/zn1;

    .line 219
    .line 220
    invoke-virtual {p2, p1}, Lׅ/zn1;->А(I)V

    .line 221
    .line 222
    .line 223
    :cond_d
    iget-object p1, v2, Lׅ/xm;->x:Lׅ/yn1;

    .line 224
    .line 225
    check-cast p1, Lׅ/do1;

    .line 226
    .line 227
    iget p2, p1, Lׅ/do1;->X:I

    .line 228
    .line 229
    iput-boolean v4, p0, Lׅ/ye;->I:Z

    .line 230
    .line 231
    const p3, 0x7f0d021c

    .line 232
    .line 233
    .line 234
    if-eqz p2, :cond_13

    .line 235
    .line 236
    if-ne p2, p3, :cond_e

    .line 237
    .line 238
    goto :goto_7

    .line 239
    :cond_e
    iget-boolean p3, p0, Lׅ/ye;->G:Z

    .line 240
    .line 241
    const p4, 0x7f0d021b

    .line 242
    .line 243
    .line 244
    const p7, 0x7f0d021a

    .line 245
    .line 246
    .line 247
    if-eqz p3, :cond_f

    .line 248
    .line 249
    const v1, 0x7f0d021a

    .line 250
    .line 251
    .line 252
    goto :goto_6

    .line 253
    :cond_f
    const v1, 0x7f0d021b

    .line 254
    .line 255
    .line 256
    :goto_6
    if-eq p2, v1, :cond_11

    .line 257
    .line 258
    if-eqz p3, :cond_10

    .line 259
    .line 260
    const p4, 0x7f0d021a

    .line 261
    .line 262
    .line 263
    :cond_10
    invoke-virtual {p1, p4}, Lׅ/do1;->f(I)Z

    .line 264
    .line 265
    .line 266
    goto :goto_8

    .line 267
    :cond_11
    iget p1, p1, Lׅ/do1;->B:I

    .line 268
    .line 269
    if-eqz p1, :cond_12

    .line 270
    .line 271
    iput-boolean v0, p0, Lׅ/ye;->I:Z

    .line 272
    .line 273
    goto :goto_8

    .line 274
    :cond_12
    invoke-virtual {p0}, Lcom/auris/widget/base/FastLayout;->forceLayout()V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    check-cast p1, Landroid/view/View;

    .line 282
    .line 283
    invoke-static {p1}, Lcom/auris/utils/AUtils;->о(Landroid/view/View;)V

    .line 284
    .line 285
    .line 286
    goto :goto_8

    .line 287
    :cond_13
    :goto_7
    iget-boolean p2, p0, Lׅ/ye;->G:Z

    .line 288
    .line 289
    if-eqz p2, :cond_14

    .line 290
    .line 291
    const/4 p3, 0x0

    .line 292
    :cond_14
    invoke-virtual {p1, p0, p3, v0, v3}, Lׅ/do1;->g(Landroid/view/ViewGroup;IZLׅ/oy;)Z

    .line 293
    .line 294
    .line 295
    invoke-virtual {v2}, Lׅ/xm;->B()V

    .line 296
    .line 297
    .line 298
    :goto_8
    iput-object p6, p0, Lׅ/ye;->L:[Ljava/lang/CharSequence;

    .line 299
    .line 300
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 301
    .line 302
    .line 303
    move-result-wide p1

    .line 304
    iput-wide p1, p0, Lׅ/ye;->M:J

    .line 305
    .line 306
    iput-boolean v4, p0, Lׅ/ye;->N:Z

    .line 307
    .line 308
    const p1, 0x7fffffff

    .line 309
    .line 310
    .line 311
    iget-object p2, p0, Lׅ/ye;->V:Lׅ/ve;

    .line 312
    .line 313
    if-eq p5, p1, :cond_16

    .line 314
    .line 315
    if-lez p5, :cond_15

    .line 316
    .line 317
    goto :goto_9

    .line 318
    :cond_15
    iget p5, p0, Lׅ/ye;->D:I

    .line 319
    .line 320
    :goto_9
    iput-boolean v4, p0, Lׅ/ye;->F:Z

    .line 321
    .line 322
    invoke-virtual {p0, p2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 323
    .line 324
    .line 325
    int-to-long p3, p5

    .line 326
    invoke-virtual {p0, p2, p3, p4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 327
    .line 328
    .line 329
    return-void

    .line 330
    :cond_16
    invoke-virtual {p0, p2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 331
    .line 332
    .line 333
    return-void
.end method

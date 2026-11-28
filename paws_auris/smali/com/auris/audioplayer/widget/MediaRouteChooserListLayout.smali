.class public Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;
.super Lׅ/rd;
.source "_"

# interfaces
.implements Lׅ/v32;


# static fields
.field public static final L0:Z


# instance fields
.field public final D0:Lׅ/os0;

.field public final E0:Lׅ/ur0;

.field public F0:Lׅ/hs0;

.field public G0:Z

.field public H0:J

.field public I0:I

.field public final J0:Lׅ/x8;

.field public final K0:Lׅ/u70;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    sput-boolean v0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->L0:Z

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lׅ/be;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    sget-object p2, Lׅ/hs0;->А:Lׅ/hs0;

    .line 6
    .line 7
    iput-object p2, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->F0:Lׅ/hs0;

    .line 8
    .line 9
    sget-object p2, Lׅ/b40;->U1:Lׅ/ti0;

    .line 10
    .line 11
    iget p2, p2, Lׅ/qg0;->А:I

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-static {p2, v0, v1}, Lcom/auris/utils/Utils;->у(III)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iput p2, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->I0:I

    .line 19
    .line 20
    new-instance p2, Lׅ/x8;

    .line 21
    .line 22
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/16 v2, 0xa

    .line 27
    .line 28
    invoke-direct {p2, p0, v1, v2}, Lׅ/x8;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->J0:Lׅ/x8;

    .line 32
    .line 33
    new-instance p2, Lׅ/u70;

    .line 34
    .line 35
    const/16 v1, 0xc

    .line 36
    .line 37
    invoke-direct {p2, v1, p0}, Lׅ/u70;-><init>(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object p2, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->K0:Lׅ/u70;

    .line 41
    .line 42
    iput-boolean v0, p0, Lׅ/be;->x0:Z

    .line 43
    .line 44
    const/4 p2, 0x1

    .line 45
    iput p2, p0, Lcom/auris/widget/base/В;->I:I

    .line 46
    .line 47
    iput-boolean v0, p0, Lׅ/be;->y0:Z

    .line 48
    .line 49
    iput-boolean v0, p0, Lׅ/be;->z0:Z

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {p1}, Lׅ/os0;->A(Landroid/content/Context;)Lׅ/os0;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->D0:Lׅ/os0;

    .line 60
    .line 61
    new-instance p1, Lׅ/ur0;

    .line 62
    .line 63
    const/4 p2, 0x0

    .line 64
    invoke-direct {p1, p2, p0}, Lׅ/ur0;-><init>(ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->E0:Lׅ/ur0;

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public final E(Lׅ/k32;ZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final K0(Lׅ/k32;ZZZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final K1(Landroid/content/Context;Lׅ/e72;Lׅ/ae;)Lׅ/e4;
    .locals 0

    .line 1
    new-instance p3, Lׅ/vr0;

    .line 2
    .line 3
    invoke-direct {p3, p0, p1, p2}, Lׅ/vr0;-><init>(Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;Landroid/content/Context;Lׅ/e72;)V

    .line 4
    .line 5
    .line 6
    return-object p3
.end method

.method public final L1()Lׅ/l22;
    .locals 5

    .line 1
    iget v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->I0:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget v2, p0, Lׅ/be;->k0:I

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v0, v3, :cond_1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget v2, p0, Lׅ/be;->l0:I

    .line 14
    .line 15
    :cond_1
    :goto_0
    new-instance v0, Lׅ/w62;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget v3, v3, Landroid/util/DisplayMetrics;->density:F

    .line 26
    .line 27
    invoke-direct {v0, v1, v2, v3}, Lׅ/w62;-><init>(IIF)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    new-instance v2, Lׅ/m22;

    .line 35
    .line 36
    new-instance v3, Lׅ/sa0;

    .line 37
    .line 38
    new-instance v4, Lׅ/xp;

    .line 39
    .line 40
    invoke-direct {v4, v1}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-direct {v3, v4, v1}, Lׅ/sa0;-><init>(Lׅ/xp;Z)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v2, v3}, Lׅ/m22;-><init>(Lׅ/hc;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lׅ/l22;

    .line 51
    .line 52
    iget-object v3, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 53
    .line 54
    const/4 v4, 0x1

    .line 55
    invoke-direct {v1, v0, v3, v2, v4}, Lׅ/l22;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    return-object v1
.end method

.method public final R1()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/rd;->R1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->K:Lׅ/x32;

    .line 7
    .line 8
    iput-object p0, v0, Lׅ/x32;->y:Landroid/view/ViewGroup;

    .line 9
    .line 10
    return-void
.end method

.method public final U1(Lׅ/lf1;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final W1()V
    .locals 12

    .line 1
    iget-boolean v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->G0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_d

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->D0:Lׅ/os0;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lׅ/os0;->B()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lׅ/os0;->А()Lׅ/aa0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v0, v0, Lׅ/aa0;->y:Ljava/util/ArrayList;

    .line 18
    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    if-eqz v0, :cond_9

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    goto/16 :goto_3

    .line 34
    .line 35
    :cond_0
    sget-boolean v3, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->L0:Z

    .line 36
    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 40
    .line 41
    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    const/4 v4, 0x0

    .line 49
    const/4 v5, 0x0

    .line 50
    :cond_2
    :goto_0
    if-ge v5, v3, :cond_9

    .line 51
    .line 52
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    add-int/lit8 v5, v5, 0x1

    .line 57
    .line 58
    check-cast v6, Lׅ/ns0;

    .line 59
    .line 60
    if-nez v6, :cond_3

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    const/4 v8, 0x0

    .line 68
    :cond_4
    if-ge v8, v7, :cond_8

    .line 69
    .line 70
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v9

    .line 74
    add-int/lit8 v8, v8, 0x1

    .line 75
    .line 76
    check-cast v9, Lׅ/ns0;

    .line 77
    .line 78
    if-eqz v9, :cond_2

    .line 79
    .line 80
    if-ne v9, v6, :cond_5

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_5
    iget-object v10, v9, Lׅ/ns0;->A:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v11, v6, Lׅ/ns0;->A:Ljava/lang/String;

    .line 86
    .line 87
    invoke-static {v10, v11}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    if-eqz v10, :cond_4

    .line 92
    .line 93
    iget-object v10, v9, Lׅ/ns0;->В:Lׅ/ms0;

    .line 94
    .line 95
    iget-object v10, v10, Lׅ/ms0;->A:Lׅ/yf0;

    .line 96
    .line 97
    iget-object v10, v10, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v10, Landroid/content/ComponentName;

    .line 100
    .line 101
    invoke-virtual {v10}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    iget-object v11, v6, Lׅ/ns0;->В:Lׅ/ms0;

    .line 106
    .line 107
    iget-object v11, v11, Lׅ/ms0;->A:Lׅ/yf0;

    .line 108
    .line 109
    iget-object v11, v11, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v11, Landroid/content/ComponentName;

    .line 112
    .line 113
    invoke-virtual {v11}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    invoke-static {v10, v11}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 118
    .line 119
    .line 120
    move-result v10

    .line 121
    if-eqz v10, :cond_4

    .line 122
    .line 123
    iget-boolean v10, v9, Lׅ/ns0;->X:Z

    .line 124
    .line 125
    iget-boolean v11, v6, Lׅ/ns0;->X:Z

    .line 126
    .line 127
    if-ne v10, v11, :cond_4

    .line 128
    .line 129
    invoke-virtual {v9}, Lׅ/ns0;->А()Z

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    invoke-virtual {v6}, Lׅ/ns0;->А()Z

    .line 134
    .line 135
    .line 136
    move-result v11

    .line 137
    if-ne v10, v11, :cond_4

    .line 138
    .line 139
    invoke-virtual {v9}, Lׅ/ns0;->х()Z

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    invoke-virtual {v6}, Lׅ/ns0;->х()Z

    .line 144
    .line 145
    .line 146
    move-result v11

    .line 147
    if-ne v10, v11, :cond_4

    .line 148
    .line 149
    iget-boolean v10, v9, Lׅ/ns0;->x:Z

    .line 150
    .line 151
    iget-boolean v11, v6, Lׅ/ns0;->x:Z

    .line 152
    .line 153
    if-ne v10, v11, :cond_4

    .line 154
    .line 155
    iget-boolean v10, v9, Lׅ/ns0;->у:Z

    .line 156
    .line 157
    iget-boolean v11, v6, Lׅ/ns0;->у:Z

    .line 158
    .line 159
    if-ne v10, v11, :cond_4

    .line 160
    .line 161
    invoke-static {}, Lׅ/os0;->B()V

    .line 162
    .line 163
    .line 164
    invoke-static {}, Lׅ/os0;->А()Lׅ/aa0;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    iget-object v10, v10, Lׅ/aa0;->C:Lׅ/ns0;

    .line 169
    .line 170
    if-ne v10, v9, :cond_6

    .line 171
    .line 172
    const/4 v10, 0x1

    .line 173
    goto :goto_1

    .line 174
    :cond_6
    const/4 v10, 0x0

    .line 175
    :goto_1
    invoke-static {}, Lׅ/os0;->B()V

    .line 176
    .line 177
    .line 178
    invoke-static {}, Lׅ/os0;->А()Lׅ/aa0;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    iget-object v11, v11, Lׅ/aa0;->C:Lׅ/ns0;

    .line 183
    .line 184
    if-ne v11, v6, :cond_7

    .line 185
    .line 186
    const/4 v11, 0x1

    .line 187
    goto :goto_2

    .line 188
    :cond_7
    const/4 v11, 0x0

    .line 189
    :goto_2
    if-ne v10, v11, :cond_4

    .line 190
    .line 191
    iget v9, v9, Lׅ/ns0;->H:I

    .line 192
    .line 193
    iget v10, v6, Lׅ/ns0;->H:I

    .line 194
    .line 195
    if-ne v9, v10, :cond_4

    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :cond_8
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_9
    :goto_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    :goto_4
    add-int/lit8 v3, v0, -0x1

    .line 209
    .line 210
    if-lez v0, :cond_b

    .line 211
    .line 212
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Lׅ/ns0;

    .line 217
    .line 218
    if-eqz v0, :cond_a

    .line 219
    .line 220
    iget-object v4, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->F0:Lׅ/hs0;

    .line 221
    .line 222
    invoke-virtual {v4}, Lׅ/hs0;->А()Ljava/util/ArrayList;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0}, Lׅ/ns0;->A()Z

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    if-nez v4, :cond_a

    .line 230
    .line 231
    iget-boolean v4, v0, Lׅ/ns0;->X:Z

    .line 232
    .line 233
    if-eqz v4, :cond_a

    .line 234
    .line 235
    iget-object v4, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->F0:Lׅ/hs0;

    .line 236
    .line 237
    invoke-virtual {v0, v4}, Lׅ/ns0;->x(Lׅ/hs0;)Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_a

    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_a
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    :goto_5
    move v0, v3

    .line 248
    goto :goto_4

    .line 249
    :cond_b
    sget-object v0, Lׅ/xx;->А:Lׅ/xx;

    .line 250
    .line 251
    invoke-static {v1, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 252
    .line 253
    .line 254
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 255
    .line 256
    .line 257
    move-result-wide v3

    .line 258
    iget-wide v5, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->H0:J

    .line 259
    .line 260
    sub-long/2addr v3, v5

    .line 261
    const-wide/16 v5, 0x12c

    .line 262
    .line 263
    cmp-long v0, v3, v5

    .line 264
    .line 265
    if-ltz v0, :cond_c

    .line 266
    .line 267
    invoke-virtual {p0, v1}, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->X1(Ljava/util/List;)V

    .line 268
    .line 269
    .line 270
    return-void

    .line 271
    :cond_c
    iget-object v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->J0:Lׅ/x8;

    .line 272
    .line 273
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0, v2, v1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    iget-wide v2, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->H0:J

    .line 281
    .line 282
    add-long/2addr v2, v5

    .line 283
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 284
    .line 285
    .line 286
    :cond_d
    return-void
.end method

.method public final X1(Ljava/util/List;)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->H0:J

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 8
    .line 9
    if-eqz v0, :cond_4

    .line 10
    .line 11
    check-cast v0, Lׅ/vr0;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/f71;->у()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    invoke-virtual {v0}, Lׅ/f71;->y()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_4

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x0

    .line 34
    :goto_0
    invoke-virtual {v0, v1}, Lׅ/f71;->p(I)V

    .line 35
    .line 36
    .line 37
    iget-object v1, v0, Lׅ/vr0;->о:Ljava/util/ArrayList;

    .line 38
    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    new-instance v1, Ljava/util/ArrayList;

    .line 42
    .line 43
    iget v2, v0, Lׅ/f71;->x:I

    .line 44
    .line 45
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    .line 47
    .line 48
    iput-object v1, v0, Lׅ/vr0;->о:Ljava/util/ArrayList;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 52
    .line 53
    .line 54
    :goto_1
    if-eqz p1, :cond_3

    .line 55
    .line 56
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 57
    .line 58
    .line 59
    :cond_3
    invoke-virtual {v0}, Lׅ/f71;->К()V

    .line 60
    .line 61
    .line 62
    :cond_4
    :goto_2
    return-void
.end method

.method public final b1(Ljava/lang/Class;Lׅ/k32;[I)Lׅ/l22;
    .locals 0

    .line 1
    const-class p2, Lcom/auris/widget/list/TransType$TransTypeZoomIn;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget p1, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->I0:I

    .line 10
    .line 11
    add-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-class p2, Lcom/auris/widget/list/TransType$TransTypeZoomOut;

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    iget p1, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->I0:I

    .line 23
    .line 24
    add-int/lit8 p1, p1, -0x1

    .line 25
    .line 26
    :goto_0
    const/4 p2, 0x0

    .line 27
    const/4 p3, 0x2

    .line 28
    invoke-static {p1, p2, p3}, Lcom/auris/utils/Utils;->у(III)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget p2, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->I0:I

    .line 33
    .line 34
    if-ne p1, p2, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iput p1, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->I0:I

    .line 38
    .line 39
    sget-object p2, Lׅ/b40;->U1:Lׅ/ti0;

    .line 40
    .line 41
    invoke-virtual {p2, p1}, Lׅ/qg0;->у(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->L1()Lׅ/l22;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1

    .line 49
    :cond_2
    :goto_1
    const/4 p1, 0x0

    .line 50
    return-object p1
.end method

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Lׅ/be;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->R1()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "route_selector"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->D0:Lׅ/os0;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->E0:Lׅ/ur0;

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-static {v0}, Lׅ/hs0;->B(Landroid/os/Bundle;)Lׅ/hs0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object v4, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->F0:Lׅ/hs0;

    .line 39
    .line 40
    invoke-virtual {v4, v0}, Lׅ/hs0;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_1

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->F0:Lׅ/hs0;

    .line 47
    .line 48
    iget-boolean v4, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->G0:Z

    .line 49
    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Lׅ/os0;->X(Lׅ/is0;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v0, v2, v3}, Lׅ/os0;->В(Lׅ/hs0;Lׅ/is0;I)V

    .line 56
    .line 57
    .line 58
    :cond_0
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->W1()V

    .line 59
    .line 60
    .line 61
    :cond_1
    invoke-super {p0}, Lׅ/be;->onAttachedToWindow()V

    .line 62
    .line 63
    .line 64
    iput-boolean v3, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->G0:Z

    .line 65
    .line 66
    iget-object v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->F0:Lׅ/hs0;

    .line 67
    .line 68
    invoke-virtual {v1, v0, v2, v3}, Lׅ/os0;->В(Lׅ/hs0;Lׅ/is0;I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->W1()V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/rd;->M1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->J0:Lׅ/x8;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->K0:Lׅ/u70;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->G0:Z

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->D0:Lׅ/os0;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auris/audioplayer/widget/MediaRouteChooserListLayout;->E0:Lׅ/ur0;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lׅ/os0;->X(Lׅ/is0;)V

    .line 23
    .line 24
    .line 25
    invoke-super {p0}, Lׅ/be;->onDetachedFromWindow()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onItemClick(Lׅ/x61;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 2
    .line 3
    check-cast v0, Lׅ/vr0;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget v1, v1, Lcom/auris/widget/list/PowerList;->A:I

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget p1, p1, Lׅ/x61;->В:I

    .line 16
    .line 17
    :try_start_0
    iget-object v0, v0, Lׅ/vr0;->о:Ljava/util/ArrayList;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    if-ltz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ge p1, v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lׅ/ns0;

    .line 34
    .line 35
    iget-boolean v0, p1, Lׅ/ns0;->X:Z

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-virtual {p1, v0}, Lׅ/ns0;->K(Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p1}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-virtual {p1, v1, v0}, Lcom/auris/widget/base/DialogBehavior;->d(ZZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    const-string v0, "MediaRouteChooserListLayout"

    .line 58
    .line 59
    const-string v1, ""

    .line 60
    .line 61
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 62
    .line 63
    .line 64
    :cond_0
    return-void
.end method

.method public final s0(Ljava/lang/Class;)Ljava/lang/Class;
    .locals 0

    .line 1
    return-object p1
.end method

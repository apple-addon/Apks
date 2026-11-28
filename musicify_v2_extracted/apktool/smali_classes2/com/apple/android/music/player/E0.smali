.class public final Lcom/apple/android/music/player/E0;
.super Lq8/W2;
.source "MusicApp"

# interfaces
.implements Lq8/kb;


# static fields
.field public static final d:Landroid/view/animation/DecelerateInterpolator;


# instance fields
.field public final b:Landroidx/recyclerview/widget/RecyclerView$f;

.field public final c:Lcom/apple/android/music/player/e1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 2
    .line 3
    const v1, 0x3f99999a    # 1.2f

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, v1}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/player/E0;->d:Landroid/view/animation/DecelerateInterpolator;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/player/e1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lq8/W2;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/E0;->b:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/E0;->c:Lcom/apple/android/music/player/e1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final C(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/E0;->b:Landroidx/recyclerview/widget/RecyclerView$f;

    .line 2
    .line 3
    instance-of p2, p0, Lea/a;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p0, Lea/a;

    .line 8
    .line 9
    iget-boolean p0, p0, Lea/a;->k:Z

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const p0, 0x7f080322

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final P(Landroid/view/View;IZ)V
    .locals 11

    .line 1
    const/4 p0, 0x1

    .line 2
    const/4 v0, 0x0

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, Landroid/view/animation/Animation;->cancel()V

    .line 15
    .line 16
    .line 17
    :cond_0
    const v2, 0x7f0a0407

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/cardview/widget/CardView;

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const v3, 0x7f0a011d

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    :cond_2
    const v3, 0x7f0a08e4

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Ljava/lang/Integer;

    .line 50
    .line 51
    const v5, 0x7f0a08e3

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, Ljava/lang/Boolean;

    .line 59
    .line 60
    if-eqz v4, :cond_3

    .line 61
    .line 62
    if-eqz v6, :cond_3

    .line 63
    .line 64
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-ne v4, p2, :cond_3

    .line 69
    .line 70
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-ne v4, p3, :cond_3

    .line 75
    .line 76
    :goto_0
    return-void

    .line 77
    :cond_3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-virtual {p1, v3, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {p1, v5, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/view/View;->getScaleX()F

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    invoke-virtual {v2}, Landroidx/cardview/widget/CardView;->getCardElevation()F

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    const v7, 0x7f070512

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    int-to-float v6, v6

    .line 119
    if-ne p2, v1, :cond_4

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    const p3, 0x7f070513

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    int-to-float v6, p2

    .line 137
    const p2, 0x3f59999a    # 0.85f

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_4
    if-eqz p3, :cond_5

    .line 142
    .line 143
    const p2, 0x3f733333    # 0.95f

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_5
    const/high16 p2, 0x3f800000    # 1.0f

    .line 148
    .line 149
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 150
    .line 151
    .line 152
    move-result p3

    .line 153
    if-eqz p3, :cond_6

    .line 154
    .line 155
    invoke-virtual {p1}, Landroid/view/View;->isShown()Z

    .line 156
    .line 157
    .line 158
    move-result p3

    .line 159
    if-eqz p3, :cond_6

    .line 160
    .line 161
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 162
    .line 163
    .line 164
    move-result p3

    .line 165
    if-eqz p3, :cond_6

    .line 166
    .line 167
    sget-object p3, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 168
    .line 169
    new-array v7, v1, [F

    .line 170
    .line 171
    aput v3, v7, v0

    .line 172
    .line 173
    aput p2, v7, p0

    .line 174
    .line 175
    invoke-static {p1, p3, v7}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 176
    .line 177
    .line 178
    move-result-object p3

    .line 179
    const-wide/16 v7, 0x12c

    .line 180
    .line 181
    invoke-virtual {p3, v7, v8}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    sget-object v9, Lcom/apple/android/music/player/E0;->d:Landroid/view/animation/DecelerateInterpolator;

    .line 186
    .line 187
    invoke-virtual {v3, v9}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 188
    .line 189
    .line 190
    sget-object v3, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 191
    .line 192
    new-array v10, v1, [F

    .line 193
    .line 194
    aput v4, v10, v0

    .line 195
    .line 196
    aput p2, v10, p0

    .line 197
    .line 198
    invoke-static {p1, v3, v10}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-virtual {p1, v7, v8}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    invoke-virtual {p2, v9}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 207
    .line 208
    .line 209
    const-string p2, "cardElevation"

    .line 210
    .line 211
    new-array v3, v1, [F

    .line 212
    .line 213
    aput v5, v3, v0

    .line 214
    .line 215
    aput v6, v3, p0

    .line 216
    .line 217
    invoke-static {v2, p2, v3}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    invoke-virtual {p2, v7, v8}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-virtual {v2, v9}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 226
    .line 227
    .line 228
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 229
    .line 230
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 231
    .line 232
    .line 233
    const/4 v3, 0x3

    .line 234
    new-array v3, v3, [Landroid/animation/Animator;

    .line 235
    .line 236
    aput-object p3, v3, v0

    .line 237
    .line 238
    aput-object p1, v3, p0

    .line 239
    .line 240
    aput-object p2, v3, v1

    .line 241
    .line 242
    invoke-virtual {v2, v3}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v2}, Landroid/animation/AnimatorSet;->start()V

    .line 246
    .line 247
    .line 248
    return-void

    .line 249
    :cond_6
    invoke-virtual {p1, p2}, Landroid/view/View;->setScaleX(F)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p1, p2}, Landroid/view/View;->setScaleY(F)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v2, v6}, Landroidx/cardview/widget/CardView;->setCardElevation(F)V

    .line 256
    .line 257
    .line 258
    return-void
.end method

.method public final Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 5

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, p0

    .line 10
    :goto_0
    if-eqz p4, :cond_1

    .line 11
    .line 12
    invoke-interface {p4}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move v1, p0

    .line 18
    :goto_1
    iget v2, p2, Lcom/apple/android/music/player/Y0;->c:I

    .line 19
    .line 20
    if-eqz p3, :cond_2

    .line 21
    .line 22
    invoke-interface {p3}, Lcom/apple/android/music/model/PlaybackItem;->getCollectionName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    invoke-interface {p3}, Lcom/apple/android/music/model/PlaybackItem;->isLiveRadio()Z

    .line 26
    .line 27
    .line 28
    :cond_2
    const/4 p3, 0x1

    .line 29
    if-eqz p4, :cond_3

    .line 30
    .line 31
    invoke-interface {p4}, Lcom/apple/android/music/model/CollectionItemView;->getNameRaw()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    instance-of v3, p4, Lcom/apple/android/music/model/RadioStation;

    .line 35
    .line 36
    if-eqz v3, :cond_3

    .line 37
    .line 38
    check-cast p4, Lcom/apple/android/music/model/RadioStation;

    .line 39
    .line 40
    invoke-virtual {p4}, Lcom/apple/android/music/model/RadioStation;->getStreamType()Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    sget-object v4, Lcom/apple/android/music/model/RadioStation$StreamType;->Other:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 45
    .line 46
    if-ne v3, v4, :cond_3

    .line 47
    .line 48
    invoke-virtual {p4}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {p4}, Lcom/apple/android/music/model/RadioStation;->getStreamType()Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 52
    .line 53
    .line 54
    move-result-object p4

    .line 55
    invoke-static {p4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move p4, p3

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    move p4, p0

    .line 61
    :goto_2
    const/16 v3, 0x12c

    .line 62
    .line 63
    if-le v2, v3, :cond_5

    .line 64
    .line 65
    const/16 v2, 0x1e

    .line 66
    .line 67
    if-eq v0, v2, :cond_4

    .line 68
    .line 69
    const/16 v2, 0x1b

    .line 70
    .line 71
    if-eq v0, v2, :cond_4

    .line 72
    .line 73
    const/16 v2, 0xe

    .line 74
    .line 75
    if-eq v0, v2, :cond_4

    .line 76
    .line 77
    const/16 v2, 0x2a

    .line 78
    .line 79
    if-eq v0, v2, :cond_4

    .line 80
    .line 81
    const/16 v0, 0x9

    .line 82
    .line 83
    if-ne v1, v0, :cond_5

    .line 84
    .line 85
    iget-boolean v0, p2, Lcom/apple/android/music/player/Y0;->a:Z

    .line 86
    .line 87
    if-nez v0, :cond_5

    .line 88
    .line 89
    if-nez p4, :cond_5

    .line 90
    .line 91
    :cond_4
    move p0, p3

    .line 92
    :cond_5
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 93
    .line 94
    .line 95
    move-result p4

    .line 96
    const v0, 0x7f0a08ec

    .line 97
    .line 98
    .line 99
    const v1, 0x7f140ba2

    .line 100
    .line 101
    .line 102
    const v2, 0x7f140230

    .line 103
    .line 104
    .line 105
    if-ne p4, v0, :cond_7

    .line 106
    .line 107
    if-eqz p0, :cond_6

    .line 108
    .line 109
    const p0, 0x7f0805f3

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-virtual {p1, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_6
    const p0, 0x7f08061d

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {p1, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    iget-boolean p0, p2, Lcom/apple/android/music/player/Y0;->e:Z

    .line 148
    .line 149
    invoke-virtual {p1, p0}, Landroid/view/View;->setEnabled(Z)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_7
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 154
    .line 155
    .line 156
    move-result p4

    .line 157
    const v0, 0x7f0a083e

    .line 158
    .line 159
    .line 160
    const v3, 0x7f140ba1

    .line 161
    .line 162
    .line 163
    const v4, 0x7f14023b

    .line 164
    .line 165
    .line 166
    if-ne p4, v0, :cond_9

    .line 167
    .line 168
    if-eqz p0, :cond_8

    .line 169
    .line 170
    const p0, 0x7f0805fa

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    invoke-virtual {p1, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_8
    const p0, 0x7f0805f9

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    invoke-virtual {p1, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 206
    .line 207
    .line 208
    iget-boolean p0, p2, Lcom/apple/android/music/player/Y0;->f:Z

    .line 209
    .line 210
    invoke-virtual {p1, p0}, Landroid/view/View;->setEnabled(Z)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :cond_9
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 215
    .line 216
    .line 217
    move-result p4

    .line 218
    const v0, 0x7f0a0791

    .line 219
    .line 220
    .line 221
    if-ne p4, v0, :cond_b

    .line 222
    .line 223
    if-eqz p0, :cond_a

    .line 224
    .line 225
    const p0, 0x7f080603

    .line 226
    .line 227
    .line 228
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    invoke-virtual {p1, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p1, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :cond_a
    const p0, 0x7f080602

    .line 247
    .line 248
    .line 249
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    invoke-virtual {p1, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 261
    .line 262
    .line 263
    iget-boolean p0, p2, Lcom/apple/android/music/player/Y0;->f:Z

    .line 264
    .line 265
    invoke-virtual {p1, p0}, Landroid/view/View;->setEnabled(Z)V

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :cond_b
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 270
    .line 271
    .line 272
    move-result p4

    .line 273
    const v0, 0x7f0a078e

    .line 274
    .line 275
    .line 276
    if-ne p4, v0, :cond_d

    .line 277
    .line 278
    if-eqz p0, :cond_c

    .line 279
    .line 280
    const p0, 0x7f08060d

    .line 281
    .line 282
    .line 283
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    invoke-virtual {p1, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {p1, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 298
    .line 299
    .line 300
    return-void

    .line 301
    :cond_c
    const p0, 0x7f08060c

    .line 302
    .line 303
    .line 304
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object p0

    .line 315
    invoke-virtual {p1, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 316
    .line 317
    .line 318
    iget-boolean p0, p2, Lcom/apple/android/music/player/Y0;->e:Z

    .line 319
    .line 320
    invoke-virtual {p1, p0}, Landroid/view/View;->setEnabled(Z)V

    .line 321
    .line 322
    .line 323
    :cond_d
    return-void
.end method

.method public final c(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 3

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/model/Song;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getWorkName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "view"

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    sget-object v2, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p1, p0, v1}, Lcom/apple/android/music/utils/i1;->s(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, p2}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getShowWorkAsDisplayName()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_2

    .line 38
    .line 39
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getMovementName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-nez p0, :cond_1

    .line 44
    .line 45
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getWorkName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string v0, ": "

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getMovementName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getMovementName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_3

    .line 80
    .line 81
    new-instance p0, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getMovementNumber()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-static {v0}, Lcom/apple/android/music/model/RomanLiteralUtils;->getRomanLiteral(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v0, ". "

    .line 98
    .line 99
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getMovementName()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_3
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    sget-object v2, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 126
    .line 127
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-static {p1, p0, v1}, Lcom/apple/android/music/utils/i1;->s(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;Z)V

    .line 131
    .line 132
    .line 133
    invoke-static {p1, p2}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_4
    invoke-super {p0, p1, p2}, Lq8/W2;->c(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method public final f(Landroid/content/Context;LZ6/f;)Lcom/apple/android/music/common/R0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/E0;->c:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o()Lq8/kb;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const p3, 0x7f0a064e

    .line 6
    .line 7
    .line 8
    if-ne p2, p3, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const p3, 0x7f0700e6

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    float-to-int p2, p2

    .line 26
    int-to-float v2, p2

    .line 27
    move v3, v2

    .line 28
    move-object v0, p0

    .line 29
    move-object v1, p1

    .line 30
    move-object v4, p4

    .line 31
    move v5, p5

    .line 32
    invoke-super/range {v0 .. v5}, Lq8/W2;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    const p3, 0x7f0a0ae8

    .line 41
    .line 42
    .line 43
    if-ne p2, p3, :cond_1

    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    const/4 p3, 0x0

    .line 47
    invoke-super/range {p0 .. p5}, Lq8/W2;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method

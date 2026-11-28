.class public final LW7/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW7/d$c;
    }
.end annotation


# static fields
.field public static final a:Landroid/content/Context;

.field public static final b:Ljava/util/HashSet;

.field public static final c:LW7/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LW7/d;->a:Landroid/content/Context;

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LW7/d;->b:Ljava/util/HashSet;

    .line 15
    .line 16
    new-instance v0, LW7/d$a;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/google/android/material/snackbar/Snackbar$a;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, LW7/d;->c:LW7/d$a;

    .line 22
    .line 23
    return-void
.end method

.method public static a()V
    .locals 4

    .line 1
    sget-object v0, LW7/d;->b:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/google/android/material/snackbar/Snackbar;

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-virtual {v2, v3}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->c(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static b(LW7/d$c;I)I
    .locals 9

    .line 1
    sget-object v0, LW7/d$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/16 v0, 0x21

    .line 10
    .line 11
    const/16 v1, 0x1e

    .line 12
    .line 13
    const/16 v2, 0x1b

    .line 14
    .line 15
    const/16 v3, 0x1a

    .line 16
    .line 17
    const/4 v4, 0x5

    .line 18
    const/4 v5, 0x4

    .line 19
    const/4 v6, 0x3

    .line 20
    const/4 v7, 0x2

    .line 21
    const/4 v8, 0x1

    .line 22
    packed-switch p0, :pswitch_data_0

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :pswitch_0
    if-eq p1, v8, :cond_5

    .line 28
    .line 29
    if-eq p1, v7, :cond_4

    .line 30
    .line 31
    if-eq p1, v6, :cond_3

    .line 32
    .line 33
    if-eq p1, v5, :cond_2

    .line 34
    .line 35
    if-eq p1, v4, :cond_3

    .line 36
    .line 37
    if-eq p1, v3, :cond_1

    .line 38
    .line 39
    if-eq p1, v2, :cond_1

    .line 40
    .line 41
    if-eq p1, v1, :cond_0

    .line 42
    .line 43
    if-eq p1, v0, :cond_1

    .line 44
    .line 45
    const p0, 0x7f140a38

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :cond_0
    const p0, 0x7f140a39

    .line 50
    .line 51
    .line 52
    return p0

    .line 53
    :cond_1
    const p0, 0x7f140a3d

    .line 54
    .line 55
    .line 56
    return p0

    .line 57
    :cond_2
    const p0, 0x7f140a3b

    .line 58
    .line 59
    .line 60
    return p0

    .line 61
    :cond_3
    const p0, 0x7f140a37

    .line 62
    .line 63
    .line 64
    return p0

    .line 65
    :cond_4
    const p0, 0x7f140a3a

    .line 66
    .line 67
    .line 68
    return p0

    .line 69
    :cond_5
    const p0, 0x7f140a3c

    .line 70
    .line 71
    .line 72
    return p0

    .line 73
    :pswitch_1
    const p0, 0x7f140a4e

    .line 74
    .line 75
    .line 76
    return p0

    .line 77
    :pswitch_2
    const p0, 0x7f140a6a

    .line 78
    .line 79
    .line 80
    return p0

    .line 81
    :pswitch_3
    const p0, 0x7f140a6b

    .line 82
    .line 83
    .line 84
    return p0

    .line 85
    :pswitch_4
    const p0, 0x7f140a4c

    .line 86
    .line 87
    .line 88
    return p0

    .line 89
    :pswitch_5
    if-eq p1, v8, :cond_c

    .line 90
    .line 91
    if-eq p1, v7, :cond_b

    .line 92
    .line 93
    if-eq p1, v6, :cond_a

    .line 94
    .line 95
    if-eq p1, v5, :cond_9

    .line 96
    .line 97
    if-eq p1, v4, :cond_a

    .line 98
    .line 99
    if-eq p1, v3, :cond_8

    .line 100
    .line 101
    if-eq p1, v2, :cond_7

    .line 102
    .line 103
    if-eq p1, v1, :cond_6

    .line 104
    .line 105
    if-eq p1, v0, :cond_8

    .line 106
    .line 107
    const p0, 0x7f140a40

    .line 108
    .line 109
    .line 110
    return p0

    .line 111
    :cond_6
    const p0, 0x7f140a41

    .line 112
    .line 113
    .line 114
    return p0

    .line 115
    :cond_7
    const p0, 0x7f140a45

    .line 116
    .line 117
    .line 118
    return p0

    .line 119
    :cond_8
    const p0, 0x7f140a46

    .line 120
    .line 121
    .line 122
    return p0

    .line 123
    :cond_9
    const p0, 0x7f140a43

    .line 124
    .line 125
    .line 126
    return p0

    .line 127
    :cond_a
    const p0, 0x7f140a3f

    .line 128
    .line 129
    .line 130
    return p0

    .line 131
    :cond_b
    const p0, 0x7f140a42

    .line 132
    .line 133
    .line 134
    return p0

    .line 135
    :cond_c
    const p0, 0x7f140a44

    .line 136
    .line 137
    .line 138
    return p0

    .line 139
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static c(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;
    .locals 11

    .line 1
    const v0, 0x7f0a08c5

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v1, v1, Lcom/apple/android/music/common/MainActivity;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v5, LM9/p;->a:LM9/p;

    .line 24
    .line 25
    instance-of v5, v1, Landroidx/fragment/app/t;

    .line 26
    .line 27
    sget-object v6, LM9/p;->a:LM9/p;

    .line 28
    .line 29
    if-eqz v5, :cond_0

    .line 30
    .line 31
    check-cast v1, Landroidx/fragment/app/t;

    .line 32
    .line 33
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {v1}, LM9/p;->i(Landroidx/fragment/app/t;)Landroidx/fragment/app/o;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    instance-of v5, v1, Landroid/view/ContextThemeWrapper;

    .line 42
    .line 43
    if-eqz v5, :cond_2

    .line 44
    .line 45
    check-cast v1, Landroid/view/ContextThemeWrapper;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    instance-of v5, v1, Landroidx/fragment/app/t;

    .line 52
    .line 53
    if-eqz v5, :cond_1

    .line 54
    .line 55
    check-cast v1, Landroidx/fragment/app/t;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move-object v1, v4

    .line 59
    :goto_0
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {v1}, LM9/p;->i(Landroidx/fragment/app/t;)Landroidx/fragment/app/o;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move-object v1, v4

    .line 70
    :goto_1
    instance-of v1, v1, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 71
    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    move v1, v3

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    move v1, v2

    .line 77
    :goto_2
    sget-object v5, Lcom/google/android/material/snackbar/Snackbar;->E:[I

    .line 78
    .line 79
    move-object v5, p0

    .line 80
    move-object v6, v4

    .line 81
    :cond_4
    instance-of v7, v5, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 82
    .line 83
    if-eqz v7, :cond_5

    .line 84
    .line 85
    check-cast v5, Landroid/view/ViewGroup;

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_5
    instance-of v7, v5, Landroid/widget/FrameLayout;

    .line 89
    .line 90
    if-eqz v7, :cond_7

    .line 91
    .line 92
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    const v7, 0x1020002

    .line 97
    .line 98
    .line 99
    if-ne v6, v7, :cond_6

    .line 100
    .line 101
    check-cast v5, Landroid/view/ViewGroup;

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_6
    move-object v6, v5

    .line 105
    check-cast v6, Landroid/view/ViewGroup;

    .line 106
    .line 107
    :cond_7
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    instance-of v7, v5, Landroid/view/View;

    .line 112
    .line 113
    if-eqz v7, :cond_8

    .line 114
    .line 115
    check-cast v5, Landroid/view/View;

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_8
    move-object v5, v4

    .line 119
    :goto_3
    if-nez v5, :cond_4

    .line 120
    .line 121
    move-object v5, v6

    .line 122
    :goto_4
    if-eqz v5, :cond_10

    .line 123
    .line 124
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-static {v6}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    sget-object v8, Lcom/google/android/material/snackbar/Snackbar;->E:[I

    .line 133
    .line 134
    invoke-virtual {v6, v8}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    const/4 v9, -0x1

    .line 139
    invoke-virtual {v8, v2, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    invoke-virtual {v8, v3, v9}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V

    .line 148
    .line 149
    .line 150
    if-eq v10, v9, :cond_9

    .line 151
    .line 152
    if-eq v3, v9, :cond_9

    .line 153
    .line 154
    const v3, 0x7f0d0469

    .line 155
    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_9
    const v3, 0x7f0d01f3

    .line 159
    .line 160
    .line 161
    :goto_5
    invoke-virtual {v7, v3, v5, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    check-cast v3, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 166
    .line 167
    new-instance v7, Lcom/google/android/material/snackbar/Snackbar;

    .line 168
    .line 169
    invoke-direct {v7, v6, v5, v3, v3}, Lcom/google/android/material/snackbar/Snackbar;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/google/android/material/snackbar/SnackbarContentLayout;Lcom/google/android/material/snackbar/SnackbarContentLayout;)V

    .line 170
    .line 171
    .line 172
    iget-object v3, v7, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->i:Lcom/google/android/material/snackbar/BaseTransientBottomBar$g;

    .line 173
    .line 174
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    check-cast v5, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 179
    .line 180
    invoke-virtual {v5}, Lcom/google/android/material/snackbar/SnackbarContentLayout;->getMessageView()Landroid/widget/TextView;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    invoke-virtual {v5, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 185
    .line 186
    .line 187
    iput p2, v7, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->k:I

    .line 188
    .line 189
    invoke-virtual {v7, v0}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->h(Landroid/view/View;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    check-cast p1, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 197
    .line 198
    invoke-virtual {p1}, Lcom/google/android/material/snackbar/SnackbarContentLayout;->getMessageView()Landroid/widget/TextView;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-virtual {p1, v9}, Landroid/widget/TextView;->setTextColor(I)V

    .line 203
    .line 204
    .line 205
    sget-object p1, LW7/d;->c:LW7/d$a;

    .line 206
    .line 207
    invoke-virtual {v7, p1}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->a(Lcom/google/android/material/snackbar/Snackbar$a;)V

    .line 208
    .line 209
    .line 210
    if-nez v0, :cond_a

    .line 211
    .line 212
    if-eqz v1, :cond_a

    .line 213
    .line 214
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    new-instance p1, Ljava/lang/Throwable;

    .line 225
    .line 226
    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p1}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 230
    .line 231
    .line 232
    :cond_a
    const/high16 p1, 0x447a0000    # 1000.0f

    .line 233
    .line 234
    invoke-virtual {v3, p1}, Landroid/view/View;->setZ(F)V

    .line 235
    .line 236
    .line 237
    const p1, 0x7f0a0a02

    .line 238
    .line 239
    .line 240
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    check-cast p1, Landroid/widget/TextView;

    .line 245
    .line 246
    if-eqz p1, :cond_b

    .line 247
    .line 248
    const/16 p2, 0xc

    .line 249
    .line 250
    invoke-static {p1, v4, v4, v2, p2}, Lcom/apple/android/music/utils/i1;->q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V

    .line 251
    .line 252
    .line 253
    :cond_b
    invoke-virtual {v7}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->d()Landroid/view/View;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    if-eqz p1, :cond_f

    .line 258
    .line 259
    :try_start_0
    invoke-static {p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->D(Landroid/view/View;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 260
    .line 261
    .line 262
    move-result-object p2

    .line 263
    iget p2, p2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 264
    .line 265
    const/4 v0, 0x3

    .line 266
    if-eq p2, v0, :cond_e

    .line 267
    .line 268
    const/4 v0, 0x4

    .line 269
    if-eq p2, v0, :cond_c

    .line 270
    .line 271
    goto :goto_6

    .line 272
    :cond_c
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    check-cast p1, Landroid/view/View;

    .line 277
    .line 278
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 279
    .line 280
    .line 281
    move-result p1

    .line 282
    const/4 p2, 0x0

    .line 283
    cmpl-float p1, p1, p2

    .line 284
    .line 285
    if-nez p1, :cond_f

    .line 286
    .line 287
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 292
    .line 293
    .line 294
    move-result p0

    .line 295
    if-eqz p0, :cond_d

    .line 296
    .line 297
    invoke-virtual {v7, v4}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->h(Landroid/view/View;)V

    .line 298
    .line 299
    .line 300
    goto :goto_6

    .line 301
    :cond_d
    const p0, 0x7f0a0164

    .line 302
    .line 303
    .line 304
    invoke-virtual {v7, p0}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->g(I)V

    .line 305
    .line 306
    .line 307
    goto :goto_6

    .line 308
    :cond_e
    const p0, 0x7f0a0822

    .line 309
    .line 310
    .line 311
    invoke-virtual {v7, p0}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->g(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 312
    .line 313
    .line 314
    :catch_0
    :cond_f
    :goto_6
    sget-object p0, LW7/d;->b:Ljava/util/HashSet;

    .line 315
    .line 316
    invoke-virtual {p0, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    return-object v7

    .line 320
    :cond_10
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 321
    .line 322
    const-string p1, "No suitable parent found from the given view. Please provide a valid view."

    .line 323
    .line 324
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    throw p0
.end method

.method public static d(Lcom/google/android/material/snackbar/Snackbar;I)V
    .locals 3

    .line 1
    const v0, 0x7f0a0a02

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->i:Lcom/google/android/material/snackbar/BaseTransientBottomBar$g;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Landroid/widget/TextView;

    .line 11
    .line 12
    sget-object v0, LW7/d;->a:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 19
    .line 20
    sget-object v2, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 21
    .line 22
    const-string v2, "icon"

    .line 23
    .line 24
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v2, "mode"

    .line 28
    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 33
    .line 34
    .line 35
    const/4 v2, -0x1

    .line 36
    invoke-virtual {p1, v2, v1}, Landroid/graphics/drawable/Drawable;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 37
    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {p0, p1, v1, v1, v1}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const v0, 0x7f0700e6

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelOffset(I)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    .line 55
    .line 56
    .line 57
    const/16 p1, 0x10

    .line 58
    .line 59
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setGravity(I)V

    .line 60
    .line 61
    .line 62
    const/4 p1, 0x0

    .line 63
    const/16 v0, 0xc

    .line 64
    .line 65
    invoke-static {p0, v1, v1, p1, v0}, Lcom/apple/android/music/utils/i1;->q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public static e(Landroid/view/View;ILW7/d$c;Landroid/view/View$OnClickListener;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {p2, p1}, LW7/d;->b(LW7/d$c;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    sget-object v0, LW7/d;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, -0x1

    .line 14
    invoke-static {p0, v0, v1}, LW7/d;->c(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p2}, LW7/d$c;->a(LW7/d$c;)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-static {p0, p2}, LW7/d;->d(Lcom/google/android/material/snackbar/Snackbar;I)V

    .line 23
    .line 24
    .line 25
    iget-object p2, p0, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->i:Lcom/google/android/material/snackbar/BaseTransientBottomBar$g;

    .line 26
    .line 27
    invoke-virtual {p2, p3}, Lcom/google/android/material/snackbar/BaseTransientBottomBar$g;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/google/android/material/snackbar/Snackbar;->l()V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public static f(Landroid/view/View;LW7/d$c;Landroid/view/View$OnClickListener;)V
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, LW7/d$c;->e(LW7/d$c;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {p0, v0, v1}, LW7/d;->c(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const v0, 0x7f1407d9

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0, p2}, Lcom/google/android/material/snackbar/Snackbar;->k(ILandroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    sget-object p2, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/U;->a()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const v0, 0x7f060081

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v0}, Landroid/content/Context;->getColor(I)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    iget-object v0, p0, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->i:Lcom/google/android/material/snackbar/BaseTransientBottomBar$g;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lcom/google/android/material/snackbar/SnackbarContentLayout;

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/google/android/material/snackbar/SnackbarContentLayout;->getActionView()Landroid/widget/Button;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, LW7/d$c;->a(LW7/d$c;)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-static {p0, p1}, LW7/d;->d(Lcom/google/android/material/snackbar/Snackbar;I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/google/android/material/snackbar/Snackbar;->l()V

    .line 62
    .line 63
    .line 64
    :cond_0
    return-void
.end method

.method public static g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p4}, LW7/d;->c(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p3}, Lcom/google/android/material/snackbar/BaseTransientBottomBar;->a(Lcom/google/android/material/snackbar/Snackbar$a;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {p2}, LW7/d$c;->a(LW7/d$c;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-static {p0, p1}, LW7/d;->d(Lcom/google/android/material/snackbar/Snackbar;I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/android/material/snackbar/Snackbar;->l()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

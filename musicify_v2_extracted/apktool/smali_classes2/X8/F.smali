.class public final synthetic LX8/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LX8/F;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX8/F;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LX8/F;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    iget p1, p0, LX8/F;->a:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LX8/F;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const-string v2, "mBinding"

    .line 14
    .line 15
    if-eqz v0, :cond_7

    .line 16
    .line 17
    const-string v3, "floatingAppBarContainer"

    .line 18
    .line 19
    iget-object v0, v0, Lq8/tb;->d0:Landroidx/compose/ui/platform/ComposeView;

    .line 20
    .line 21
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/16 v3, 0x8

    .line 25
    .line 26
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    iget-object v4, p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 30
    .line 31
    if-eqz v4, :cond_6

    .line 32
    .line 33
    const/4 v9, 0x6

    .line 34
    const/4 v10, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    const-wide/16 v6, 0x0

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateHeader$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZJLandroidx/databinding/ViewDataBinding;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {v3}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    iget-object p0, p0, LX8/F;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p0, Lq8/R1;

    .line 54
    .line 55
    iget-object p0, p0, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    sub-int p0, v3, p0

    .line 62
    .line 63
    div-int/lit8 p0, p0, 0x2

    .line 64
    .line 65
    iget-object v4, p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 66
    .line 67
    if-eqz v4, :cond_5

    .line 68
    .line 69
    iget-object v4, v4, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 70
    .line 71
    invoke-virtual {v4}, Landroid/view/View;->getPaddingTop()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    sub-int v3, v4, v3

    .line 76
    .line 77
    add-int/2addr v3, p0

    .line 78
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 79
    .line 80
    if-eqz p0, :cond_4

    .line 81
    .line 82
    filled-new-array {v4, v3}, [I

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget-object p0, p0, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 87
    .line 88
    sget-object v4, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 89
    .line 90
    invoke-static {p0, v4, v3}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-eqz v0, :cond_0

    .line 95
    .line 96
    invoke-virtual {v0}, Landroid/animation/Animator;->getDuration()J

    .line 97
    .line 98
    .line 99
    move-result-wide v3

    .line 100
    goto :goto_0

    .line 101
    :cond_0
    const-wide/16 v3, 0x0

    .line 102
    .line 103
    :goto_0
    invoke-virtual {p0, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 104
    .line 105
    .line 106
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->Companion:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$e;

    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getHEADER_ANIMATION_INTERPOLATOR$cp()Landroid/view/animation/PathInterpolator;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p0, v0}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Landroid/animation/ObjectAnimator;->start()V

    .line 119
    .line 120
    .line 121
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 122
    .line 123
    if-eqz p0, :cond_3

    .line 124
    .line 125
    const-string v0, "collapseLayout"

    .line 126
    .line 127
    iget-object p0, p0, Lq8/tb;->a0:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 128
    .line 129
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_2

    .line 137
    .line 138
    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout$e;

    .line 139
    .line 140
    iget v3, v0, Lcom/google/android/material/appbar/AppBarLayout$e;->a:I

    .line 141
    .line 142
    or-int/lit8 v3, v3, 0x2

    .line 143
    .line 144
    iput v3, v0, Lcom/google/android/material/appbar/AppBarLayout$e;->a:I

    .line 145
    .line 146
    invoke-virtual {p0, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 147
    .line 148
    .line 149
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 150
    .line 151
    if-eqz p0, :cond_1

    .line 152
    .line 153
    const-string v0, "nonUberSearchFilter"

    .line 154
    .line 155
    iget-object p0, p0, Lq8/tb;->e0:Lq8/R1;

    .line 156
    .line 157
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->D1(Lq8/R1;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw v1

    .line 168
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 169
    .line 170
    const-string p1, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams"

    .line 171
    .line 172
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw p0

    .line 176
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw v1

    .line 180
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw v1

    .line 184
    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw v1

    .line 188
    :cond_6
    const-string p0, "playlistPageController"

    .line 189
    .line 190
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw v1

    .line 194
    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw v1

    .line 198
    :pswitch_0
    new-instance p1, Lu/a$d;

    .line 199
    .line 200
    invoke-direct {p1}, Lu/a$d;-><init>()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1}, Lu/a$d;->a()Lu/a;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    iget-object v0, p0, LX8/F;->b:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Link;

    .line 210
    .line 211
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Link;->getUrl()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    if-eqz v0, :cond_a

    .line 216
    .line 217
    :try_start_0
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-virtual {v1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v2
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 225
    iget-object p0, p0, LX8/F;->c:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast p0, LX8/m0;

    .line 228
    .line 229
    if-eqz v2, :cond_9

    .line 230
    .line 231
    :try_start_1
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    if-nez v2, :cond_8

    .line 236
    .line 237
    goto :goto_1

    .line 238
    :cond_8
    iget-object p0, p0, LX8/m0;->a:Le/i;

    .line 239
    .line 240
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {p1, p0, v0}, Lu/a;->a(Landroid/content/Context;Landroid/net/Uri;)V

    .line 245
    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_9
    :goto_1
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    const-string v1, "https"

    .line 253
    .line 254
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 255
    .line 256
    .line 257
    iget-object p0, p0, LX8/m0;->a:Le/i;

    .line 258
    .line 259
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {p1, p0, v0}, Lu/a;->a(Landroid/content/Context;Landroid/net/Uri;)V
    :try_end_1
    .catch Landroid/content/ActivityNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    .line 264
    .line 265
    .line 266
    :catch_0
    :cond_a
    :goto_2
    return-void

    .line 267
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

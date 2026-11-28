.class public final synthetic Lbb/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbb/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lbb/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lbb/d;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, Lbb/d;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 10
    .line 11
    invoke-static {v1, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->L(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 16
    .line 17
    check-cast v1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 18
    .line 19
    iget-object p0, v1, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, Lcom/apple/android/music/player/e1;->M0(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_1
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 33
    .line 34
    iget-object v2, v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 35
    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    const-wide/16 v4, 0x0

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v7, 0x6

    .line 43
    const/4 v8, 0x0

    .line 44
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateHeader$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZJLandroidx/databinding/ViewDataBinding;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    iget-object p1, v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 49
    .line 50
    const-string v2, "mBinding"

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    iget-object p1, p1, Lq8/tb;->i0:Lq8/R1;

    .line 55
    .line 56
    const-string v3, "uberSearchFilter"

    .line 57
    .line 58
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->D1(Lq8/R1;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Lm7/f;->b()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p0, :cond_0

    .line 73
    .line 74
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/a2;

    .line 75
    .line 76
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/a2;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    iget-object p0, v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 84
    .line 85
    if-eqz p0, :cond_1

    .line 86
    .line 87
    iget-object p0, p0, Lq8/tb;->i0:Lq8/R1;

    .line 88
    .line 89
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 92
    .line 93
    .line 94
    :goto_0
    return-void

    .line 95
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw v0

    .line 99
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw v0

    .line 103
    :cond_3
    const-string p0, "playlistPageController"

    .line 104
    .line 105
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw v0

    .line 109
    :pswitch_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    if-eqz p0, :cond_4

    .line 114
    .line 115
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    goto :goto_1

    .line 122
    :cond_4
    const/4 p0, 0x0

    .line 123
    :goto_1
    check-cast v1, Lcom/apple/android/music/social/lightidentity/a;

    .line 124
    .line 125
    invoke-virtual {v1, p0}, Lcom/apple/android/music/social/lightidentity/a;->showLoader(Z)V

    .line 126
    .line 127
    .line 128
    new-instance p1, Lkotlin/jvm/internal/B;

    .line 129
    .line 130
    invoke-direct {p1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 131
    .line 132
    .line 133
    iget-object v2, v1, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 134
    .line 135
    if-eqz v2, :cond_6

    .line 136
    .line 137
    iget-object v2, v2, Lq8/i7;->d0:Lcom/apple/android/music/common/views/CustomEditText;

    .line 138
    .line 139
    if-eqz v2, :cond_5

    .line 140
    .line 141
    invoke-virtual {v2}, Lq/k;->getText()Landroid/text/Editable;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    goto :goto_2

    .line 146
    :cond_5
    move-object v2, v0

    .line 147
    :goto_2
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v1}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUserName()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    xor-int/lit8 v3, v3, 0x1

    .line 164
    .line 165
    iput-boolean v3, p1, Lkotlin/jvm/internal/B;->a:Z

    .line 166
    .line 167
    invoke-virtual {v1}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v3, v2}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->setUserName(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_6
    if-nez p0, :cond_7

    .line 175
    .line 176
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 181
    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_7
    iget-boolean p0, v1, Lcom/apple/android/music/social/lightidentity/a;->c:Z

    .line 185
    .line 186
    if-eqz p0, :cond_a

    .line 187
    .line 188
    iget-object p0, v1, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 189
    .line 190
    if-eqz p0, :cond_8

    .line 191
    .line 192
    iget-object p0, p0, Lq8/i7;->h0:Ljava/lang/String;

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_8
    move-object p0, v0

    .line 196
    :goto_3
    if-eqz p0, :cond_a

    .line 197
    .line 198
    invoke-virtual {v1}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    iget-object p1, v1, Lcom/apple/android/music/social/lightidentity/a;->b:Lq8/i7;

    .line 203
    .line 204
    if-eqz p1, :cond_9

    .line 205
    .line 206
    iget-object v0, p1, Lq8/i7;->h0:Ljava/lang/String;

    .line 207
    .line 208
    :cond_9
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0, v0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->updateProfileImage(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    goto :goto_4

    .line 215
    :cond_a
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    const-string v2, "getViewLifecycleOwner(...)"

    .line 220
    .line 221
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 229
    .line 230
    sget-object v2, LXj/b;->b:LXj/b;

    .line 231
    .line 232
    new-instance v3, Lcom/apple/android/music/social/lightidentity/a$b;

    .line 233
    .line 234
    invoke-direct {v3, v1, p1, v0}, Lcom/apple/android/music/social/lightidentity/a$b;-><init>(Lcom/apple/android/music/social/lightidentity/a;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V

    .line 235
    .line 236
    .line 237
    const/4 p1, 0x2

    .line 238
    invoke-static {p0, v2, v0, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 239
    .line 240
    .line 241
    :goto_4
    return-void

    .line 242
    nop

    .line 243
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

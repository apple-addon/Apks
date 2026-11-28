.class public final synthetic LAa/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LAa/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAa/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget v2, p0, LAa/e;->a:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->c:I

    .line 9
    .line 10
    new-instance v0, Lic/b;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 13
    .line 14
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;-><init>(LN8/q;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v0, v1}, Lic/b;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :pswitch_0
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 28
    .line 29
    sget v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    instance-of v0, v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string v0, "requireActivity(...)"

    .line 44
    .line 45
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 49
    .line 50
    instance-of v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, Lcom/apple/android/music/utils/i;->c:Lcom/apple/android/music/utils/o;

    .line 59
    .line 60
    if-eqz v1, :cond_0

    .line 61
    .line 62
    invoke-virtual {v1}, LSh/a;->dispose()V

    .line 63
    .line 64
    .line 65
    :cond_0
    new-instance v1, Lcom/apple/android/music/utils/o;

    .line 66
    .line 67
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/utils/o;-><init>(Landroidx/fragment/app/t;LO7/g;)V

    .line 68
    .line 69
    .line 70
    iget-object p0, v0, LO7/g;->e:LXh/b;

    .line 71
    .line 72
    invoke-virtual {p0, v1}, Lzh/i;->d(Lzh/k;)V

    .line 73
    .line 74
    .line 75
    sput-object v1, Lcom/apple/android/music/utils/i;->c:Lcom/apple/android/music/utils/o;

    .line 76
    .line 77
    invoke-virtual {v0}, LO7/g;->e()V

    .line 78
    .line 79
    .line 80
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0

    .line 83
    :pswitch_1
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p0, Lcom/apple/android/music/radio2/RadioViewModel;

    .line 86
    .line 87
    invoke-static {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->d(Lcom/apple/android/music/radio2/RadioViewModel;)LAh/b;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :pswitch_2
    sget v0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 93
    .line 94
    new-instance v0, Lcom/apple/android/music/player2/FullScreenVideoActivity$a;

    .line 95
    .line 96
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 99
    .line 100
    invoke-direct {v0, p0}, Lcom/apple/android/music/player2/FullScreenVideoActivity$a;-><init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V

    .line 101
    .line 102
    .line 103
    return-object v0

    .line 104
    :pswitch_3
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;

    .line 107
    .line 108
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireParentFragment()Landroidx/fragment/app/o;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireParentFragment()Landroidx/fragment/app/o;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    const-string v0, "requireParentFragment(...)"

    .line 117
    .line 118
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    return-object p0

    .line 122
    :pswitch_4
    sget v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 123
    .line 124
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast p0, LB7/e;

    .line 127
    .line 128
    iget-object p0, p0, LB7/e;->c:Lz0/C0;

    .line 129
    .line 130
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    check-cast p0, LB7/b;

    .line 135
    .line 136
    if-eqz p0, :cond_2

    .line 137
    .line 138
    iget-boolean p0, p0, LB7/b;->b:Z

    .line 139
    .line 140
    if-ne p0, v1, :cond_2

    .line 141
    .line 142
    move v0, v1

    .line 143
    :cond_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    return-object p0

    .line 148
    :pswitch_5
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast p0, LI/c;

    .line 151
    .line 152
    invoke-virtual {p0}, LI/c;->d()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    check-cast p0, LO1/f;

    .line 157
    .line 158
    return-object p0

    .line 159
    :pswitch_6
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast p0, LJ1/d;

    .line 162
    .line 163
    iget-object v0, p0, LJ1/d;->c:Lz0/C0;

    .line 164
    .line 165
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, LU0/f;

    .line 170
    .line 171
    iget-wide v0, v0, LU0/f;->a:J

    .line 172
    .line 173
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    cmp-long v0, v0, v2

    .line 179
    .line 180
    if-nez v0, :cond_3

    .line 181
    .line 182
    goto :goto_0

    .line 183
    :cond_3
    iget-object v0, p0, LJ1/d;->c:Lz0/C0;

    .line 184
    .line 185
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    check-cast v1, LU0/f;

    .line 190
    .line 191
    iget-wide v1, v1, LU0/f;->a:J

    .line 192
    .line 193
    invoke-static {v1, v2}, LU0/f;->e(J)Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    if-eqz v1, :cond_4

    .line 198
    .line 199
    :goto_0
    const/4 p0, 0x0

    .line 200
    goto :goto_1

    .line 201
    :cond_4
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    check-cast v0, LU0/f;

    .line 206
    .line 207
    iget-wide v0, v0, LU0/f;->a:J

    .line 208
    .line 209
    iget-object p0, p0, LJ1/d;->a:LV0/d0;

    .line 210
    .line 211
    invoke-virtual {p0, v0, v1}, LV0/d0;->b(J)Landroid/graphics/Shader;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    :goto_1
    return-object p0

    .line 216
    :pswitch_7
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast p0, LG5/g;

    .line 219
    .line 220
    iget-object v2, p0, LG5/g;->c:LE5/b;

    .line 221
    .line 222
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v2, Ljava/lang/ClassLoader;

    .line 225
    .line 226
    const-string v3, "androidx.window.extensions.WindowExtensions"

    .line 227
    .line 228
    invoke-virtual {v2, v3}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    const-string v3, "loadClass(...)"

    .line 233
    .line 234
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    new-array v3, v0, [Ljava/lang/Class;

    .line 238
    .line 239
    const-string v4, "getWindowLayoutComponent"

    .line 240
    .line 241
    invoke-virtual {v2, v4, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {p0}, LG5/g;->b()Ljava/lang/Class;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    invoke-static {v3}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    if-eqz v3, :cond_5

    .line 261
    .line 262
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    invoke-virtual {v2, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result p0

    .line 270
    if-eqz p0, :cond_5

    .line 271
    .line 272
    move v0, v1

    .line 273
    :cond_5
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    return-object p0

    .line 278
    :pswitch_8
    iget-object p0, p0, LAa/e;->b:Ljava/lang/Object;

    .line 279
    .line 280
    check-cast p0, Lcom/apple/android/music/room2/PathRoomFragment;

    .line 281
    .line 282
    invoke-static {p0}, Lcom/apple/android/music/room2/PathRoomFragment;->t1(Lcom/apple/android/music/room2/PathRoomFragment;)Landroidx/lifecycle/e0$c;

    .line 283
    .line 284
    .line 285
    move-result-object p0

    .line 286
    return-object p0

    .line 287
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

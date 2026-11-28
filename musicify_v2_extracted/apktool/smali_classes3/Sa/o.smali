.class public final synthetic LSa/o;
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
    iput p2, p0, LSa/o;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/o;->b:Ljava/lang/Object;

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
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LSa/o;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LSa/o;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lt7/e;

    .line 11
    .line 12
    iget-object p0, v2, Lt7/e;->e:Lz0/M;

    .line 13
    .line 14
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-virtual {v2}, Lt7/e;->a()F

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    iget-object v2, v2, Lt7/e;->f:Lt7/a;

    .line 29
    .line 30
    const-string v4, "band"

    .line 31
    .line 32
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    cmpg-float v5, p0, v4

    .line 37
    .line 38
    if-gez v5, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move v0, v1

    .line 42
    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    :goto_1
    move v2, v4

    .line 47
    goto :goto_2

    .line 48
    :cond_1
    invoke-virtual {v2}, Lt7/a;->e()F

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-virtual {v2}, Lt7/a;->a()F

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    cmpg-float v6, v3, v4

    .line 57
    .line 58
    if-nez v6, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    mul-float/2addr v5, v3

    .line 62
    mul-float/2addr v2, v3

    .line 63
    sub-float v6, p0, v5

    .line 64
    .line 65
    sub-float/2addr v2, v5

    .line 66
    div-float/2addr v6, v2

    .line 67
    invoke-static {v6, v4, v1}, Lui/j;->g(FFF)F

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    :goto_2
    if-eqz v0, :cond_4

    .line 72
    .line 73
    neg-float v5, p0

    .line 74
    cmpg-float v6, v3, v1

    .line 75
    .line 76
    if-gez v6, :cond_3

    .line 77
    .line 78
    move v3, v1

    .line 79
    :cond_3
    div-float/2addr v5, v3

    .line 80
    invoke-static {v5, v4, v1}, Lui/j;->g(FFF)F

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    :cond_4
    new-instance v3, Lt7/b;

    .line 85
    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    const v0, 0x3f733333    # 0.95f

    .line 89
    .line 90
    .line 91
    :goto_3
    mul-float/2addr p0, v0

    .line 92
    goto :goto_4

    .line 93
    :cond_5
    const/high16 v0, 0x3e800000    # 0.25f

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :goto_4
    const v0, 0x3d4cccd0    # 0.050000012f

    .line 97
    .line 98
    .line 99
    mul-float/2addr v4, v0

    .line 100
    add-float/2addr v4, v1

    .line 101
    sub-float/2addr v1, v2

    .line 102
    invoke-direct {v3, p0, v4, v1, v2}, Lt7/b;-><init>(FFFF)V

    .line 103
    .line 104
    .line 105
    return-object v3

    .line 106
    :pswitch_0
    check-cast v2, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 107
    .line 108
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->l(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :pswitch_1
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 118
    .line 119
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getPickedImageUri()Landroidx/lifecycle/MutableLiveData;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    sget-object v0, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 128
    .line 129
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :pswitch_2
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 136
    .line 137
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 138
    .line 139
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    sget-object v0, LSa/w;->APNS_ENVIRONMENT:LSa/w;

    .line 144
    .line 145
    sget-object v1, Lja/B;->a:Lja/B;

    .line 146
    .line 147
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    sget-object v2, Lja/B;->f:LO2/e$a;

    .line 152
    .line 153
    sget-object v3, Lja/B;->g:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v1, v2, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    check-cast v1, Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->showSelectionDialog(LSa/w;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object p0

    .line 167
    :pswitch_3
    check-cast v2, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 168
    .line 169
    invoke-virtual {v2, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setShowBottomSheet(Z)V

    .line 170
    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0

    .line 175
    :pswitch_4
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 176
    .line 177
    invoke-static {v2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->u1(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)Z

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    return-object p0

    .line 186
    :pswitch_5
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 187
    .line 188
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 189
    .line 190
    check-cast v2, Lz0/t0;

    .line 191
    .line 192
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    return-object p0

    .line 198
    :pswitch_6
    check-cast v2, LU/L;

    .line 199
    .line 200
    invoke-virtual {v2}, LU/L;->h()I

    .line 201
    .line 202
    .line 203
    move-result p0

    .line 204
    if-gtz p0, :cond_7

    .line 205
    .line 206
    invoke-virtual {v2}, LU/L;->i()I

    .line 207
    .line 208
    .line 209
    move-result p0

    .line 210
    if-lez p0, :cond_6

    .line 211
    .line 212
    goto :goto_5

    .line 213
    :cond_6
    move v0, v1

    .line 214
    :cond_7
    :goto_5
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    return-object p0

    .line 219
    :pswitch_7
    sget p0, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->e:I

    .line 220
    .line 221
    check-cast v2, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

    .line 222
    .line 223
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->y1()V

    .line 224
    .line 225
    .line 226
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 227
    .line 228
    return-object p0

    .line 229
    :pswitch_8
    sget-object p0, LWb/C;->Companion:LWb/C$a;

    .line 230
    .line 231
    check-cast v2, LWb/A;

    .line 232
    .line 233
    iget-object v0, v2, LWb/A;->e:Lz0/z0;

    .line 234
    .line 235
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 240
    .line 241
    .line 242
    invoke-static {v0}, LWb/C$a;->a(F)LWb/C;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    return-object p0

    .line 247
    :pswitch_9
    check-cast v2, LI/c;

    .line 248
    .line 249
    invoke-virtual {v2}, LI/c;->d()Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    check-cast p0, LO1/f;

    .line 254
    .line 255
    return-object p0

    .line 256
    :pswitch_a
    check-cast v2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;

    .line 257
    .line 258
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->b(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    return-object p0

    .line 263
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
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

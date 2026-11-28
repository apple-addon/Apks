.class public final synthetic Lbi/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/V0;I)V
    .locals 0

    .line 1
    const/4 p2, 0x3

    iput p2, p0, Lbi/d;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbi/d;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Lbi/d;->a:I

    iput-object p1, p0, Lbi/d;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x2

    .line 2
    const-string v1, "it"

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    iget-object v4, p0, Lbi/d;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, Lbi/d;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    sget p1, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 20
    .line 21
    new-instance p1, Lcom/apple/android/music/common/views/b0;

    .line 22
    .line 23
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 24
    .line 25
    .line 26
    check-cast v4, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 27
    .line 28
    invoke-virtual {v4, p1}, Lcom/apple/android/music/profiles2/ArtistFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 35
    .line 36
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lja/Y;->a:Lja/Y;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast v4, Lcom/apple/android/music/library/model/LibrarySections;

    .line 49
    .line 50
    invoke-static {v4}, Lja/Y;->b(Lcom/apple/android/music/library/model/LibrarySections;)LO2/e$a;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {p0, p1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Ljava/lang/Boolean;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_1
    check-cast p1, Loi/a;

    .line 64
    .line 65
    check-cast v4, Lg0/b;

    .line 66
    .line 67
    iget-object p0, v4, Lg0/b;->a:Landroid/view/View;

    .line 68
    .line 69
    invoke-virtual {p0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-eqz p0, :cond_0

    .line 74
    .line 75
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    goto :goto_0

    .line 80
    :cond_0
    const/4 p0, 0x0

    .line 81
    :goto_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-ne p0, v0, :cond_1

    .line 86
    .line 87
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_1
    iget-object p0, v4, Lg0/b;->a:Landroid/view/View;

    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-eqz p0, :cond_2

    .line 98
    .line 99
    new-instance v0, Lcom/apple/android/music/library/fragments/p;

    .line 100
    .line 101
    invoke-direct {v0, p1, v3}, Lcom/apple/android/music/library/fragments/p;-><init>(Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 105
    .line 106
    .line 107
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0

    .line 110
    :pswitch_2
    check-cast v4, Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;

    .line 111
    .line 112
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 113
    .line 114
    invoke-static {v4, p1}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->d(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0

    .line 123
    :pswitch_3
    check-cast p1, Landroid/widget/TextView;

    .line 124
    .line 125
    check-cast v4, Lcom/apple/android/music/player/V0;

    .line 126
    .line 127
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    sget-object p0, Landroid/view/View;->SCALE_X:Landroid/util/Property;

    .line 131
    .line 132
    iget v1, v4, Lcom/apple/android/music/player/V0;->v:F

    .line 133
    .line 134
    iget v4, v4, Lcom/apple/android/music/player/V0;->u:F

    .line 135
    .line 136
    new-array v5, v0, [F

    .line 137
    .line 138
    aput v1, v5, v2

    .line 139
    .line 140
    aput v4, v5, v3

    .line 141
    .line 142
    invoke-static {p0, v5}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    sget-object v5, Landroid/view/View;->SCALE_Y:Landroid/util/Property;

    .line 147
    .line 148
    new-array v0, v0, [F

    .line 149
    .line 150
    aput v1, v0, v2

    .line 151
    .line 152
    aput v4, v0, v3

    .line 153
    .line 154
    invoke-static {v5, v0}, Landroid/animation/PropertyValuesHolder;->ofFloat(Landroid/util/Property;[F)Landroid/animation/PropertyValuesHolder;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    filled-new-array {p0, v0}, [Landroid/animation/PropertyValuesHolder;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-static {p1, p0}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    const/16 p1, 0x96

    .line 167
    .line 168
    int-to-long v0, p1

    .line 169
    invoke-virtual {p0, v0, v1}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 170
    .line 171
    .line 172
    const/16 p1, 0x1f4

    .line 173
    .line 174
    int-to-long v0, p1

    .line 175
    invoke-virtual {p0, v0, v1}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 176
    .line 177
    .line 178
    sget-object p1, Lcom/apple/android/music/utils/G;->i:Landroid/view/animation/PathInterpolator;

    .line 179
    .line 180
    invoke-virtual {p0, p1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 181
    .line 182
    .line 183
    return-object p0

    .line 184
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 185
    .line 186
    if-nez p1, :cond_3

    .line 187
    .line 188
    check-cast v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 189
    .line 190
    iget-object p0, v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 191
    .line 192
    iget-object p1, p0, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 193
    .line 194
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    if-nez p1, :cond_4

    .line 199
    .line 200
    iget-object p0, p0, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 201
    .line 202
    invoke-virtual {p0}, Landroid/view/View;->isActivated()Z

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    if-eqz p0, :cond_4

    .line 207
    .line 208
    invoke-virtual {v4, v2}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->q(Z)V

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_3
    sget p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 213
    .line 214
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    return-object p0

    .line 220
    :pswitch_5
    check-cast v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 221
    .line 222
    check-cast p1, Ljava/lang/Boolean;

    .line 223
    .line 224
    invoke-static {v4, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->b(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Ljava/lang/Boolean;)Landroidx/lifecycle/H;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    return-object p0

    .line 229
    :pswitch_6
    check-cast p1, Ljava/util/Map$Entry;

    .line 230
    .line 231
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    check-cast v4, Lbi/e;

    .line 235
    .line 236
    new-instance p0, Ljava/lang/StringBuilder;

    .line 237
    .line 238
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 239
    .line 240
    .line 241
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    const-string v1, "(this Map)"

    .line 246
    .line 247
    if-ne v0, v4, :cond_5

    .line 248
    .line 249
    move-object v0, v1

    .line 250
    goto :goto_3

    .line 251
    :cond_5
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    :goto_3
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    const/16 v0, 0x3d

    .line 259
    .line 260
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    if-ne p1, v4, :cond_6

    .line 268
    .line 269
    goto :goto_4

    .line 270
    :cond_6
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    :goto_4
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    return-object p0

    .line 282
    nop

    .line 283
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

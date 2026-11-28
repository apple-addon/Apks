.class public final synthetic LBa/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LBa/f0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget v1, p0, LBa/f0;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    check-cast p1, Lz0/p0;

    .line 8
    .line 9
    iget-object p0, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lz0/o0;

    .line 12
    .line 13
    iget-object p0, p0, Lz0/o0;->a:Lz0/l1;

    .line 14
    .line 15
    iget-object p1, p1, Lz0/p0;->e:Lz0/a;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lz0/l1;->d(Lz0/a;)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_0
    check-cast p1, LX0/e;

    .line 27
    .line 28
    const-string v0, "$this$record"

    .line 29
    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, LX0/c;

    .line 36
    .line 37
    invoke-interface {p0}, LX0/c;->Z1()V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, Lz0/t0;

    .line 51
    .line 52
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_2
    iget-object p0, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;

    .line 61
    .line 62
    check-cast p1, Lcom/apple/android/music/common/v0;

    .line 63
    .line 64
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->a(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;Lcom/apple/android/music/common/v0;)Lkotlin/Unit;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 70
    .line 71
    iget-object p0, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 74
    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    sget v1, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->L:I

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-eqz p1, :cond_1

    .line 84
    .line 85
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 90
    .line 91
    if-eqz p1, :cond_1

    .line 92
    .line 93
    iget-object v1, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j:Landroidx/lifecycle/MediatorLiveData;

    .line 94
    .line 95
    if-eqz v1, :cond_0

    .line 96
    .line 97
    new-instance v2, Lcom/apple/android/music/common/T0;

    .line 98
    .line 99
    sget-object v3, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 100
    .line 101
    invoke-direct {v2, v3, p1, v0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_0
    move-object p1, v0

    .line 111
    :goto_0
    if-nez p1, :cond_2

    .line 112
    .line 113
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->j:Landroidx/lifecycle/MediatorLiveData;

    .line 114
    .line 115
    if-eqz p0, :cond_2

    .line 116
    .line 117
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 118
    .line 119
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 120
    .line 121
    invoke-direct {p1, v1, v0, v0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0

    .line 130
    :pswitch_4
    check-cast p1, Ljava/lang/String;

    .line 131
    .line 132
    sget v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 133
    .line 134
    const-string v1, "key"

    .line 135
    .line 136
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget-object p0, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v1, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->getViewRelationship(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    if-nez v1, :cond_3

    .line 152
    .line 153
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    if-nez v2, :cond_4

    .line 161
    .line 162
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_4
    invoke-virtual {p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-virtual {p0, v1, v2, p1, v0}, Lcom/apple/android/music/common/t0;->B0(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Landroid/view/View;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 170
    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    :goto_1
    return-object p0

    .line 175
    :pswitch_5
    iget-object p0, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast p0, Loi/l;

    .line 178
    .line 179
    check-cast p1, LM0/l;

    .line 180
    .line 181
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    check-cast p0, LM0/g;

    .line 186
    .line 187
    sget-object p1, LM0/n;->c:Ljava/lang/Object;

    .line 188
    .line 189
    monitor-enter p1

    .line 190
    :try_start_0
    sget-object v0, LM0/n;->d:LM0/l;

    .line 191
    .line 192
    invoke-virtual {p0}, LM0/g;->g()J

    .line 193
    .line 194
    .line 195
    move-result-wide v1

    .line 196
    invoke-virtual {v0, v1, v2}, LM0/l;->q(J)LM0/l;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    sput-object v0, LM0/n;->d:LM0/l;

    .line 201
    .line 202
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 203
    .line 204
    monitor-exit p1

    .line 205
    return-object p0

    .line 206
    :catchall_0
    move-exception p0

    .line 207
    monitor-exit p1

    .line 208
    throw p0

    .line 209
    :pswitch_6
    check-cast p1, LV0/M;

    .line 210
    .line 211
    const-string v0, "$this$graphicsLayer"

    .line 212
    .line 213
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    iget-object p0, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast p0, LCk/c0;

    .line 219
    .line 220
    invoke-virtual {p0}, LCk/K;->e()J

    .line 221
    .line 222
    .line 223
    move-result-wide v0

    .line 224
    const-wide v2, 0xffffffffL

    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    and-long/2addr v0, v2

    .line 230
    long-to-int v0, v0

    .line 231
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    invoke-interface {p1, v0}, LV0/M;->F(F)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0}, LCk/K;->e()J

    .line 239
    .line 240
    .line 241
    move-result-wide v0

    .line 242
    const/16 p0, 0x20

    .line 243
    .line 244
    shr-long/2addr v0, p0

    .line 245
    long-to-int p0, v0

    .line 246
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 247
    .line 248
    .line 249
    move-result p0

    .line 250
    invoke-interface {p1, p0}, LV0/M;->L1(F)V

    .line 251
    .line 252
    .line 253
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 254
    .line 255
    return-object p0

    .line 256
    :pswitch_7
    check-cast p1, Ljava/lang/Boolean;

    .line 257
    .line 258
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 259
    .line 260
    .line 261
    move-result p1

    .line 262
    xor-int/lit8 p1, p1, 0x1

    .line 263
    .line 264
    iget-object p0, p0, LBa/f0;->b:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 267
    .line 268
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setTopGradientVisible(Z)V

    .line 269
    .line 270
    .line 271
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 272
    .line 273
    return-object p0

    .line 274
    nop

    .line 275
    :pswitch_data_0
    .packed-switch 0x0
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

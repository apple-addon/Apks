.class public final synthetic LF5/j;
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
    iput p2, p0, LF5/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF5/j;->b:Ljava/lang/Object;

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
    .locals 9

    .line 1
    iget-object v0, p0, LF5/j;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LF5/j;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "requireContext(...)"

    .line 17
    .line 18
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v0, 0x7f08085c

    .line 22
    .line 23
    .line 24
    invoke-static {p0, v0}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const v0, 0x7f08085d

    .line 29
    .line 30
    .line 31
    invoke-static {p0, v0}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const v0, 0x7f08085e

    .line 36
    .line 37
    .line 38
    invoke-static {p0, v0}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const v0, 0x7f08085f

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v0}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    const v0, 0x7f080860

    .line 50
    .line 51
    .line 52
    invoke-static {p0, v0}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    const v0, 0x7f080861

    .line 57
    .line 58
    .line 59
    invoke-static {p0, v0}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    const v0, 0x7f080862

    .line 64
    .line 65
    .line 66
    invoke-static {p0, v0}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    const v0, 0x7f080863

    .line 71
    .line 72
    .line 73
    invoke-static {p0, v0}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    filled-new-array/range {v1 .. v8}, [Landroid/graphics/Bitmap;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const v1, 0x7f0807e8

    .line 86
    .line 87
    .line 88
    invoke-static {p0, v1}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const v2, 0x7f0807e9

    .line 93
    .line 94
    .line 95
    invoke-static {p0, v2}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const v3, 0x7f0807ea

    .line 100
    .line 101
    .line 102
    invoke-static {p0, v3}, Lwa/L;->b(Landroid/content/Context;I)Landroid/graphics/Bitmap;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    filled-new-array {v1, v2, p0}, [Landroid/graphics/Bitmap;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    new-instance v1, Lwa/E0;

    .line 115
    .line 116
    invoke-direct {v1, v0, p0}, Lwa/E0;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 117
    .line 118
    .line 119
    return-object v1

    .line 120
    :pswitch_0
    check-cast v0, LI/n;

    .line 121
    .line 122
    iget-object p0, v0, LI/n;->b:Lz0/C0;

    .line 123
    .line 124
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    check-cast p0, LU0/c;

    .line 129
    .line 130
    iget-wide v0, p0, LU0/c;->a:J

    .line 131
    .line 132
    new-instance p0, LU0/c;

    .line 133
    .line 134
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 135
    .line 136
    .line 137
    return-object p0

    .line 138
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 139
    .line 140
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    const-string v0, "header title="

    .line 145
    .line 146
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :pswitch_2
    check-cast v0, Ljava/lang/IllegalStateException;

    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    const-string v0, "loadUserProfileWithHandleSuggestion() failed: "

    .line 158
    .line 159
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    return-object p0

    .line 164
    :pswitch_3
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 165
    .line 166
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->c(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;)Lkotlin/Unit;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    return-object p0

    .line 171
    :pswitch_4
    check-cast v0, Lcom/apple/android/music/ui/modal/Z;

    .line 172
    .line 173
    iget-object p0, v0, Lcom/apple/android/music/ui/modal/Z;->d:Loi/a;

    .line 174
    .line 175
    if-eqz p0, :cond_0

    .line 176
    .line 177
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0

    .line 183
    :pswitch_5
    check-cast v0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 184
    .line 185
    invoke-static {v0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->r1(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)Lic/b;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    return-object p0

    .line 190
    :pswitch_6
    check-cast v0, LF7/c;

    .line 191
    .line 192
    invoke-virtual {v0}, LF7/c;->invoke()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    return-object p0

    .line 198
    :pswitch_7
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 199
    .line 200
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->c(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)Z

    .line 201
    .line 202
    .line 203
    move-result p0

    .line 204
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    return-object p0

    .line 209
    :pswitch_8
    check-cast v0, Loi/a;

    .line 210
    .line 211
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    return-object p0

    .line 217
    :pswitch_9
    new-instance p0, LU5/j;

    .line 218
    .line 219
    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    .line 220
    .line 221
    invoke-direct {p0, v0}, LU5/j;-><init>(Landroidx/room/w;)V

    .line 222
    .line 223
    .line 224
    return-object p0

    .line 225
    :pswitch_a
    check-cast v0, LF5/k;

    .line 226
    .line 227
    iget p0, v0, LF5/k;->a:I

    .line 228
    .line 229
    int-to-long v1, p0

    .line 230
    invoke-static {v1, v2}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    const/16 v1, 0x20

    .line 235
    .line 236
    invoke-virtual {p0, v1}, Ljava/math/BigInteger;->shiftLeft(I)Ljava/math/BigInteger;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    iget v2, v0, LF5/k;->b:I

    .line 241
    .line 242
    int-to-long v2, v2

    .line 243
    invoke-static {v2, v3}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-virtual {p0, v2}, Ljava/math/BigInteger;->or(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-virtual {p0, v1}, Ljava/math/BigInteger;->shiftLeft(I)Ljava/math/BigInteger;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    iget v0, v0, LF5/k;->c:I

    .line 256
    .line 257
    int-to-long v0, v0

    .line 258
    invoke-static {v0, v1}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-virtual {p0, v0}, Ljava/math/BigInteger;->or(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    return-object p0

    .line 267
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

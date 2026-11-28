.class public final synthetic LCk/H;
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
    iput p2, p0, LCk/H;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/H;->b:Ljava/lang/Object;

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
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LCk/H;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LCk/H;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, LX0/e;

    .line 11
    .line 12
    const-string p0, "$this$Canvas"

    .line 13
    .line 14
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget-wide p0, LV0/y;->e:J

    .line 18
    .line 19
    new-instance v0, LV0/y;

    .line 20
    .line 21
    invoke-direct {v0, p0, p1}, LV0/y;-><init>(J)V

    .line 22
    .line 23
    .line 24
    sget-wide p0, LV0/y;->h:J

    .line 25
    .line 26
    new-instance v3, LV0/y;

    .line 27
    .line 28
    invoke-direct {v3, p0, p1}, LV0/y;-><init>(J)V

    .line 29
    .line 30
    .line 31
    filled-new-array {v0, v3}, [LV0/y;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-wide/16 v3, 0x0

    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    const/16 v0, 0xe

    .line 43
    .line 44
    invoke-static {p1, v0, v3, v4, p0}, LV0/v$a;->e(FIJLjava/util/List;)LV0/Z;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v1, Lz0/q0;

    .line 49
    .line 50
    invoke-interface {v1}, Lz0/W;->a()F

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    const/4 p1, 0x2

    .line 55
    int-to-float p1, p1

    .line 56
    div-float/2addr p0, p1

    .line 57
    invoke-interface {v1}, Lz0/W;->a()F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    div-float/2addr v0, p1

    .line 62
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    int-to-long p0, p0

    .line 67
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    int-to-long v0, v0

    .line 72
    const/16 v4, 0x20

    .line 73
    .line 74
    shl-long/2addr p0, v4

    .line 75
    const-wide v4, 0xffffffffL

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    and-long/2addr v0, v4

    .line 81
    or-long v5, p0, v0

    .line 82
    .line 83
    sget-object v7, LX0/i;->a:LX0/i;

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    const/16 v8, 0x15

    .line 87
    .line 88
    const/16 v9, 0x2a

    .line 89
    .line 90
    invoke-static/range {v2 .. v9}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V

    .line 91
    .line 92
    .line 93
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0

    .line 96
    :pswitch_0
    check-cast p1, Landroid/net/Uri;

    .line 97
    .line 98
    const-string p0, "uri"

    .line 99
    .line 100
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    check-cast v1, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 104
    .line 105
    invoke-virtual {v1}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getPickedImageUri()Landroidx/lifecycle/MutableLiveData;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0

    .line 119
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 120
    .line 121
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 122
    .line 123
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->S()V

    .line 124
    .line 125
    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 130
    .line 131
    check-cast v1, Lcom/apple/android/music/common/ReactionsFragment;

    .line 132
    .line 133
    invoke-virtual {v1}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getMostRecentReactions(ILjava/lang/String;)Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/ReactionsFragment;->e1(Ljava/util/List;)V

    .line 142
    .line 143
    .line 144
    iget-object p0, v1, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 145
    .line 146
    if-eqz p0, :cond_0

    .line 147
    .line 148
    iget-object p0, p0, Lq8/i5;->X:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 149
    .line 150
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->setSelectedEmoji(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->updateReaction(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    .line 162
    return-object p0

    .line 163
    :cond_0
    const-string p0, "binding"

    .line 164
    .line 165
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    const/4 p0, 0x0

    .line 169
    throw p0

    .line 170
    :pswitch_3
    check-cast v1, Lcom/apple/android/music/common/BaseViewModel;

    .line 171
    .line 172
    check-cast p1, Lw6/c;

    .line 173
    .line 174
    invoke-static {v1, p1}, Lcom/apple/android/music/common/BaseViewModel;->a(Lcom/apple/android/music/common/BaseViewModel;Lw6/c;)Lkotlin/Unit;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    return-object p0

    .line 179
    :pswitch_4
    check-cast p1, LE1/p;

    .line 180
    .line 181
    check-cast v1, Lb0/U0;

    .line 182
    .line 183
    iget-object p0, v1, Lb0/U0;->r:Lb0/Q0;

    .line 184
    .line 185
    iget p1, p1, LE1/p;->a:I

    .line 186
    .line 187
    invoke-virtual {p0, p1}, Lb0/Q0;->b(I)Z

    .line 188
    .line 189
    .line 190
    move-result p0

    .line 191
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    return-object p0

    .line 196
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 197
    .line 198
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 199
    .line 200
    .line 201
    move-result p0

    .line 202
    check-cast v1, Ljava/util/List;

    .line 203
    .line 204
    invoke-interface {v1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 209
    .line 210
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    new-instance v0, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string p0, "-"

    .line 223
    .line 224
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    return-object p0

    .line 235
    :pswitch_6
    check-cast p1, LCk/l;

    .line 236
    .line 237
    const-string p0, "it"

    .line 238
    .line 239
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    invoke-interface {p1}, LCk/l;->getIndex()I

    .line 243
    .line 244
    .line 245
    move-result p0

    .line 246
    check-cast v1, LCk/l;

    .line 247
    .line 248
    invoke-interface {v1}, LCk/l;->getIndex()I

    .line 249
    .line 250
    .line 251
    move-result p1

    .line 252
    if-eq p0, p1, :cond_1

    .line 253
    .line 254
    goto :goto_0

    .line 255
    :cond_1
    const/4 v0, 0x0

    .line 256
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    return-object p0

    .line 261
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

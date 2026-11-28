.class public final synthetic LD1/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LD1/h;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LD1/h;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LD1/h;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LD1/h;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LD1/h;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LD1/h;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Lcom/apple/android/music/utils/K0;

    .line 13
    .line 14
    check-cast v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 15
    .line 16
    iget-object p0, v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->b:Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 17
    .line 18
    check-cast v2, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 19
    .line 20
    if-ne v2, p0, :cond_2

    .line 21
    .line 22
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0, v1}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->setLoading(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    instance-of v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    move-object v0, p0

    .line 38
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 39
    .line 40
    :cond_0
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    :goto_0
    return-object p0

    .line 54
    :pswitch_0
    check-cast p1, LV/x;

    .line 55
    .line 56
    sget p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 57
    .line 58
    const-string p0, "$this$item"

    .line 59
    .line 60
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast v2, Landroid/content/Context;

    .line 64
    .line 65
    check-cast v3, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 66
    .line 67
    invoke-virtual {v3, v2}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->y1(Landroid/content/Context;)I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    invoke-static {p0}, LGj/a;->b(I)J

    .line 72
    .line 73
    .line 74
    move-result-wide p0

    .line 75
    new-instance v0, LV/c;

    .line 76
    .line 77
    invoke-direct {v0, p0, p1}, LV/c;-><init>(J)V

    .line 78
    .line 79
    .line 80
    return-object v0

    .line 81
    :pswitch_1
    check-cast p1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->getEmojiGroups()Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    check-cast p0, Ljava/util/Collection;

    .line 88
    .line 89
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_3

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->getEmojiItems()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, Ljava/util/Collection;

    .line 100
    .line 101
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    if-nez p0, :cond_4

    .line 106
    .line 107
    :cond_3
    const/16 p0, 0x8

    .line 108
    .line 109
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 110
    .line 111
    invoke-virtual {v3, p0}, Landroid/view/View;->setVisibility(I)V

    .line 112
    .line 113
    .line 114
    check-cast v2, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;

    .line 115
    .line 116
    invoke-virtual {v2, p1}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p0

    .line 122
    :pswitch_2
    check-cast v3, LM5/C$b;

    .line 123
    .line 124
    check-cast v2, Ljava/lang/String;

    .line 125
    .line 126
    check-cast p1, Lo5/a;

    .line 127
    .line 128
    const-string p0, "_connection"

    .line 129
    .line 130
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string p0, "UPDATE workspec SET state=? WHERE id=?"

    .line 134
    .line 135
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    :try_start_0
    invoke-static {v3}, LU5/X;->i(LM5/C$b;)I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    int-to-long v3, v0

    .line 144
    invoke-interface {p0, v1, v3, v4}, Lo5/c;->y(IJ)V

    .line 145
    .line 146
    .line 147
    const/4 v0, 0x2

    .line 148
    invoke-interface {p0, v0, v2}, Lo5/c;->J(ILjava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 152
    .line 153
    .line 154
    invoke-static {p1}, LD0/n;->g(Lo5/a;)I

    .line 155
    .line 156
    .line 157
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 158
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 159
    .line 160
    .line 161
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :catchall_0
    move-exception p1

    .line 167
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 168
    .line 169
    .line 170
    throw p1

    .line 171
    :pswitch_3
    check-cast p1, Lz0/S;

    .line 172
    .line 173
    check-cast v3, LI/C0;

    .line 174
    .line 175
    iget-object p0, v3, LI/C0;->i:LM0/q;

    .line 176
    .line 177
    check-cast v2, LI/C0$d;

    .line 178
    .line 179
    invoke-virtual {p0, v2}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    new-instance p0, LI/N0;

    .line 183
    .line 184
    invoke-direct {p0, v3, v2}, LI/N0;-><init>(LI/C0;LI/C0$d;)V

    .line 185
    .line 186
    .line 187
    return-object p0

    .line 188
    :pswitch_4
    check-cast p1, Loi/l;

    .line 189
    .line 190
    check-cast v3, LD1/i;

    .line 191
    .line 192
    iget-object p0, v3, LD1/i;->d:LD1/m;

    .line 193
    .line 194
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    check-cast v2, LD1/x;

    .line 198
    .line 199
    iget-object p0, v2, LD1/x;->a:LD1/f;

    .line 200
    .line 201
    instance-of p1, p0, LD1/l;

    .line 202
    .line 203
    if-nez p1, :cond_a

    .line 204
    .line 205
    iget-object p1, v3, LD1/i;->e:LD1/t;

    .line 206
    .line 207
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    iget p1, v2, LD1/x;->c:I

    .line 211
    .line 212
    iget-object v1, v2, LD1/x;->b:LD1/p;

    .line 213
    .line 214
    if-eqz p0, :cond_7

    .line 215
    .line 216
    instance-of v2, p0, LD1/d;

    .line 217
    .line 218
    if-eqz v2, :cond_5

    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_5
    instance-of v2, p0, LD1/r;

    .line 222
    .line 223
    if-eqz v2, :cond_6

    .line 224
    .line 225
    check-cast p0, LD1/r;

    .line 226
    .line 227
    iget-object p0, p0, LD1/r;->f:Ljava/lang/String;

    .line 228
    .line 229
    invoke-static {p0, v1, p1}, LD1/v;->c(Ljava/lang/String;LD1/p;I)Landroid/graphics/Typeface;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    goto :goto_2

    .line 234
    :cond_6
    instance-of p1, p0, LD1/s;

    .line 235
    .line 236
    if-eqz p1, :cond_8

    .line 237
    .line 238
    check-cast p0, LD1/s;

    .line 239
    .line 240
    iget-object p0, p0, LD1/s;->f:LE8/d;

    .line 241
    .line 242
    iget-object p0, p0, LE8/d;->a:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast p0, Landroid/graphics/Typeface;

    .line 245
    .line 246
    goto :goto_2

    .line 247
    :cond_7
    :goto_1
    invoke-static {v0, v1, p1}, LD1/v;->c(Ljava/lang/String;LD1/p;I)Landroid/graphics/Typeface;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    :goto_2
    new-instance v0, LD1/A$a;

    .line 252
    .line 253
    invoke-direct {v0, p0}, LD1/A$a;-><init>(Landroid/graphics/Typeface;)V

    .line 254
    .line 255
    .line 256
    :cond_8
    if-eqz v0, :cond_9

    .line 257
    .line 258
    return-object v0

    .line 259
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 260
    .line 261
    const-string p1, "Could not load font"

    .line 262
    .line 263
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    throw p0

    .line 267
    :cond_a
    check-cast p0, LD1/l;

    .line 268
    .line 269
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    new-instance p0, Ljava/util/ArrayList;

    .line 273
    .line 274
    throw v0

    .line 275
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

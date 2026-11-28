.class public final synthetic Lb9/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lb9/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lb9/d;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lb9/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, v0, Lb9/d;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget v0, v0, Lb9/d;->a:I

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    check-cast v2, Lz0/t0;

    .line 15
    .line 16
    invoke-interface {v2, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    check-cast v1, Lla/d;

    .line 20
    .line 21
    iget-object v0, v1, Lla/d;->s:Lcom/apple/android/music/profiles2/ArtistFragment$e;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/profiles2/ArtistFragment$e;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object v0

    .line 29
    :pswitch_0
    check-cast v1, Le0/d;

    .line 30
    .line 31
    iget-object v0, v1, Le0/d;->d:Loi/l;

    .line 32
    .line 33
    check-cast v2, Le0/g;

    .line 34
    .line 35
    invoke-interface {v0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object v0

    .line 41
    :pswitch_1
    check-cast v1, Landroidx/lifecycle/C;

    .line 42
    .line 43
    check-cast v2, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 44
    .line 45
    invoke-static {v1, v2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->b(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/l;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0

    .line 50
    :pswitch_2
    sget v0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->f:I

    .line 51
    .line 52
    move-object v4, v1

    .line 53
    check-cast v4, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;

    .line 54
    .line 55
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x1

    .line 60
    const/4 v3, 0x0

    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    const-string v5, "intent_key_family_invitee_under18"

    .line 64
    .line 65
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-ne v0, v1, :cond_0

    .line 70
    .line 71
    move v3, v1

    .line 72
    :cond_0
    check-cast v2, Lz0/t0;

    .line 73
    .line 74
    const/4 v0, 0x3

    .line 75
    const/4 v9, 0x0

    .line 76
    iget-object v5, v4, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->e:Lz0/C0;

    .line 77
    .line 78
    const-string v6, "getViewLifecycleOwner(...)"

    .line 79
    .line 80
    if-eqz v3, :cond_7

    .line 81
    .line 82
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Ljava/lang/Boolean;

    .line 87
    .line 88
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    if-eqz v5, :cond_1

    .line 103
    .line 104
    goto/16 :goto_1

    .line 105
    .line 106
    :cond_1
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    if-nez v5, :cond_2

    .line 111
    .line 112
    goto/16 :goto_1

    .line 113
    .line 114
    :cond_2
    const-string v7, "key_intent_invitee_emailid"

    .line 115
    .line 116
    invoke-virtual {v5, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    if-nez v8, :cond_3

    .line 121
    .line 122
    goto/16 :goto_1

    .line 123
    .line 124
    :cond_3
    invoke-virtual {v4}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    if-eqz v10, :cond_4

    .line 129
    .line 130
    iget-object v10, v10, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityToken:Ljava/lang/String;

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_4
    move-object v10, v9

    .line 134
    :goto_0
    const-string v11, "intent_key_family_invitee_username"

    .line 135
    .line 136
    invoke-virtual {v5, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v11

    .line 140
    const-string v12, "intent_key_send_invitation_only"

    .line 141
    .line 142
    invoke-virtual {v5, v12}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    if-eqz v5, :cond_5

    .line 147
    .line 148
    invoke-virtual {v4, v1}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->z1(Z)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    move v6, v3

    .line 163
    new-instance v3, Lb9/e;

    .line 164
    .line 165
    move-object v5, v8

    .line 166
    const/4 v8, 0x0

    .line 167
    move-object v7, v10

    .line 168
    invoke-direct/range {v3 .. v8}, Lb9/e;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 169
    .line 170
    .line 171
    invoke-static {v1, v9, v9, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_5
    move-object v5, v8

    .line 176
    move-object v9, v10

    .line 177
    invoke-static {v4}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 178
    .line 179
    .line 180
    move-result-object v12

    .line 181
    new-instance v0, Lkotlin/Pair;

    .line 182
    .line 183
    invoke-direct {v0, v7, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    new-instance v1, Lkotlin/Pair;

    .line 187
    .line 188
    const-string v3, "key_intent_has_asktobuy_enabled"

    .line 189
    .line 190
    invoke-direct {v1, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    sget-object v2, Lcom/apple/android/music/utils/G;->c:Ljava/lang/String;

    .line 194
    .line 195
    new-instance v3, Lkotlin/Pair;

    .line 196
    .line 197
    invoke-direct {v3, v2, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    filled-new-array {v0, v1, v3}, [Lkotlin/Pair;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-static {v0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 205
    .line 206
    .line 207
    move-result-object v14

    .line 208
    if-eqz v11, :cond_6

    .line 209
    .line 210
    const-string v0, "key_intent_contact_display_name"

    .line 211
    .line 212
    invoke-virtual {v14, v0, v11}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    :cond_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 216
    .line 217
    const/4 v15, 0x0

    .line 218
    const/16 v16, 0x0

    .line 219
    .line 220
    const v13, 0x7f0a03d0

    .line 221
    .line 222
    .line 223
    const/16 v17, 0xc

    .line 224
    .line 225
    invoke-static/range {v12 .. v17}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 226
    .line 227
    .line 228
    goto :goto_1

    .line 229
    :cond_7
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    check-cast v2, Ljava/lang/Boolean;

    .line 234
    .line 235
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    invoke-virtual {v5}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    check-cast v3, Ljava/lang/Boolean;

    .line 244
    .line 245
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    if-eqz v3, :cond_8

    .line 250
    .line 251
    goto :goto_1

    .line 252
    :cond_8
    invoke-virtual {v4}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    if-nez v3, :cond_9

    .line 257
    .line 258
    goto :goto_1

    .line 259
    :cond_9
    invoke-virtual {v3, v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->setAskToBuy(Z)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v4, v1}, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;->z1(Z)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    new-instance v2, Lb9/f;

    .line 277
    .line 278
    invoke-direct {v2, v4, v3, v9}, Lb9/f;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lkotlin/coroutines/Continuation;)V

    .line 279
    .line 280
    .line 281
    invoke-static {v1, v9, v9, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 282
    .line 283
    .line 284
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 285
    .line 286
    return-object v0

    .line 287
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.class public final synthetic LK/P;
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
    iput p2, p0, LK/P;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/P;->b:Ljava/lang/Object;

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
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LK/P;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LK/P;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lm1/A;

    .line 11
    .line 12
    const-string p0, "<this>"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p1}, Lm1/A;->a()J

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    const-wide v0, 0xffffffffL

    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    and-long/2addr p0, v0

    .line 27
    long-to-int p0, p0

    .line 28
    check-cast v2, Lz0/r0;

    .line 29
    .line 30
    invoke-interface {v2, p0}, Lz0/r0;->f(I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 37
    .line 38
    const-string p0, "$this$DisposableEffect"

    .line 39
    .line 40
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance p0, Lla/l1;

    .line 44
    .line 45
    check-cast v2, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 46
    .line 47
    invoke-direct {p0, v2}, Lla/l1;-><init>(Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;)V

    .line 48
    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_1
    check-cast p1, LR0/d;

    .line 52
    .line 53
    check-cast v2, Ll0/b1;

    .line 54
    .line 55
    invoke-static {v2}, LM/c;->a(Ln1/f;)LM/a;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-eqz p0, :cond_4

    .line 60
    .line 61
    iget-object p0, p1, LR0/d;->a:Landroid/view/DragEvent;

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/DragEvent;->getClipData()Landroid/content/ClipData;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Landroid/content/ClipData;->getItemCount()I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    :goto_0
    if-ge v0, v3, :cond_4

    .line 72
    .line 73
    invoke-virtual {p0, v0}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    if-eqz v4, :cond_3

    .line 82
    .line 83
    invoke-virtual {v4}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    const-string v5, "content"

    .line 88
    .line 89
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_3

    .line 94
    .line 95
    iget-object p0, v2, LO0/i$c;->a:LO0/i$c;

    .line 96
    .line 97
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 98
    .line 99
    if-eqz p0, :cond_4

    .line 100
    .line 101
    invoke-static {v2}, Lo1/l;->a(Lo1/j;)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    :goto_1
    instance-of v0, p0, Landroid/content/ContextWrapper;

    .line 110
    .line 111
    if-eqz v0, :cond_1

    .line 112
    .line 113
    instance-of v0, p0, Landroid/app/Activity;

    .line 114
    .line 115
    if-eqz v0, :cond_0

    .line 116
    .line 117
    check-cast p0, Landroid/app/Activity;

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_0
    check-cast p0, Landroid/content/ContextWrapper;

    .line 121
    .line 122
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    goto :goto_1

    .line 127
    :cond_1
    const/4 p0, 0x0

    .line 128
    :goto_2
    if-nez p0, :cond_2

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_2
    iget-object p1, p1, LR0/d;->a:Landroid/view/DragEvent;

    .line 132
    .line 133
    invoke-virtual {p0, p1}, Landroid/app/Activity;->requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;

    .line 134
    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_3
    add-int/2addr v0, v1

    .line 138
    goto :goto_0

    .line 139
    :cond_4
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_2
    check-cast p1, LBa/l0;

    .line 143
    .line 144
    sget-object p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 145
    .line 146
    check-cast v2, Lq8/lc;

    .line 147
    .line 148
    iget-object p0, v2, Lq8/lc;->b0:Landroid/widget/RelativeLayout;

    .line 149
    .line 150
    sget-object v0, Landroid/graphics/BlendMode;->SRC_OVER:Landroid/graphics/BlendMode;

    .line 151
    .line 152
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackgroundTintBlendMode(Landroid/graphics/BlendMode;)V

    .line 153
    .line 154
    .line 155
    iget-object p0, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 156
    .line 157
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    const v0, 0x7f060020

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0, v0}, Landroid/content/Context;->getColor(I)I

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    iget-boolean p1, p1, LBa/l0;->a:Z

    .line 173
    .line 174
    if-eqz p1, :cond_5

    .line 175
    .line 176
    sget p1, LBa/j0;->c:F

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_5
    sget p1, LBa/j0;->b:F

    .line 180
    .line 181
    :goto_4
    const/16 v0, 0xff

    .line 182
    .line 183
    int-to-float v0, v0

    .line 184
    mul-float/2addr p1, v0

    .line 185
    invoke-static {p1}, Lqi/a;->b(F)I

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    invoke-virtual {p0, p1}, Landroid/content/res/ColorStateList;->withAlpha(I)Landroid/content/res/ColorStateList;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    iget-object p1, v2, Lq8/lc;->b0:Landroid/widget/RelativeLayout;

    .line 194
    .line 195
    invoke-virtual {p1, p0}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    .line 196
    .line 197
    .line 198
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 199
    .line 200
    return-object p0

    .line 201
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/utils/StoreListener$a;

    .line 202
    .line 203
    const-string p0, "signInEvent"

    .line 204
    .line 205
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    check-cast v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 212
    .line 213
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    sget-object p0, Lcom/apple/android/music/utils/StoreListener$a;->SIGN_IN_CANCELLED:Lcom/apple/android/music/utils/StoreListener$a;

    .line 217
    .line 218
    if-ne p1, p0, :cond_6

    .line 219
    .line 220
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->onSignInCancelled()V

    .line 221
    .line 222
    .line 223
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 224
    .line 225
    return-object p0

    .line 226
    :pswitch_4
    check-cast p1, LJ9/a;

    .line 227
    .line 228
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 229
    .line 230
    const/16 p0, 0x38

    .line 231
    .line 232
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 233
    .line 234
    invoke-virtual {v2, p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 238
    .line 239
    return-object p0

    .line 240
    :pswitch_5
    check-cast p1, Lr9/g;

    .line 241
    .line 242
    iget-object p0, p1, Lr9/g;->a:Lcom/apple/android/music/mediaapi/models/Error;

    .line 243
    .line 244
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 248
    .line 249
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 250
    .line 251
    if-eqz p0, :cond_7

    .line 252
    .line 253
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 254
    .line 255
    .line 256
    :cond_7
    iget-object p0, p1, Lr9/g;->a:Lcom/apple/android/music/mediaapi/models/Error;

    .line 257
    .line 258
    if-eqz p0, :cond_8

    .line 259
    .line 260
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_8
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    new-instance p1, Landroid/os/Bundle;

    .line 269
    .line 270
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 271
    .line 272
    .line 273
    const-string v0, "leaveCollab"

    .line 274
    .line 275
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->setResultBundle(Landroid/os/Bundle;)V

    .line 279
    .line 280
    .line 281
    invoke-static {v2}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 282
    .line 283
    .line 284
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 285
    .line 286
    return-object p0

    .line 287
    :pswitch_6
    check-cast p1, Ljava/lang/String;

    .line 288
    .line 289
    const-string p0, "it"

    .line 290
    .line 291
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    sget p0, Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;->e:I

    .line 295
    .line 296
    check-cast v2, Lz0/t0;

    .line 297
    .line 298
    invoke-interface {v2, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 302
    .line 303
    return-object p0

    .line 304
    :pswitch_7
    check-cast p1, Ljava/lang/Boolean;

    .line 305
    .line 306
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 307
    .line 308
    .line 309
    move-result p0

    .line 310
    sget p1, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 311
    .line 312
    check-cast v2, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 313
    .line 314
    invoke-virtual {v2}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->A1()Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    invoke-virtual {p1, p0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->setContactsPermission(Z)V

    .line 319
    .line 320
    .line 321
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 322
    .line 323
    return-object p0

    .line 324
    :pswitch_8
    check-cast p1, Li1/x;

    .line 325
    .line 326
    check-cast v2, Loi/a;

    .line 327
    .line 328
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 332
    .line 333
    return-object p0

    .line 334
    :pswitch_9
    check-cast p1, Lo1/L0;

    .line 335
    .line 336
    check-cast v2, Lkotlin/jvm/internal/B;

    .line 337
    .line 338
    iget-boolean p0, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 339
    .line 340
    if-nez p0, :cond_9

    .line 341
    .line 342
    const-string p0, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode"

    .line 343
    .line 344
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    check-cast p1, LO/P0;

    .line 348
    .line 349
    iget-boolean p0, p1, LO/P0;->M:Z

    .line 350
    .line 351
    if-eqz p0, :cond_a

    .line 352
    .line 353
    :cond_9
    move v0, v1

    .line 354
    :cond_a
    iput-boolean v0, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 355
    .line 356
    xor-int/lit8 p0, v0, 0x1

    .line 357
    .line 358
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    return-object p0

    .line 363
    :pswitch_data_0
    .packed-switch 0x0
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

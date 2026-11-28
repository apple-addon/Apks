.class public final synthetic Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$c;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x3

    .line 3
    check-cast p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 4
    .line 5
    const-string v2, "p0"

    .line 6
    .line 7
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 13
    .line 14
    sget v2, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->e:I

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    sget-object v2, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$e;->a:[I

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    aget v2, v2, v3

    .line 26
    .line 27
    const/4 v3, 0x6

    .line 28
    const/4 v4, 0x0

    .line 29
    const v5, 0x7f140295

    .line 30
    .line 31
    .line 32
    const-string v6, "getString(...)"

    .line 33
    .line 34
    if-eq v2, v0, :cond_3

    .line 35
    .line 36
    const/4 v7, 0x2

    .line 37
    if-eq v2, v7, :cond_2

    .line 38
    .line 39
    if-eq v2, v1, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x4

    .line 42
    if-eq v2, v0, :cond_8

    .line 43
    .line 44
    const/4 v0, 0x5

    .line 45
    if-ne v2, v0, :cond_0

    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_0
    new-instance p0, Lai/n;

    .line 50
    .line 51
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_1
    move v2, v0

    .line 56
    new-instance v0, Lcom/apple/android/music/ui/modal/V;

    .line 57
    .line 58
    const v1, 0x7f140542

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const v7, 0x7f140541

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v7}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    new-instance v8, Lcom/apple/android/music/ui/modal/V$b;

    .line 73
    .line 74
    invoke-virtual {p0, v5}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-direct {v8, v5, v4, v3}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 82
    .line 83
    .line 84
    new-instance v3, Lcom/apple/android/music/ui/modal/V$b;

    .line 85
    .line 86
    const v4, 0x7f140540

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    new-instance v5, LR5/a;

    .line 97
    .line 98
    invoke-direct {v5, p0, v2, p1}, LR5/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-direct {v3, v4, v2, v5}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 102
    .line 103
    .line 104
    filled-new-array {v8, v3}, [Lcom/apple/android/music/ui/modal/V$b;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    const/4 v4, 0x0

    .line 113
    const/16 v5, 0x38

    .line 114
    .line 115
    move-object v2, v7

    .line 116
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 117
    .line 118
    .line 119
    move-object v4, v0

    .line 120
    goto/16 :goto_3

    .line 121
    .line 122
    :cond_2
    move v2, v0

    .line 123
    move v0, v1

    .line 124
    new-instance v1, Lcom/apple/android/music/ui/modal/V;

    .line 125
    .line 126
    const v7, 0x7f140555

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v7}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    const v8, 0x7f140554

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v8}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    new-instance v9, Lcom/apple/android/music/ui/modal/V$b;

    .line 141
    .line 142
    const v10, 0x7f140553

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v10}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    invoke-static {v10, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    new-instance v11, LGj/m;

    .line 153
    .line 154
    invoke-direct {v11, p0, v0, p1}, LGj/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    invoke-direct {v9, v10, v2, v11}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 158
    .line 159
    .line 160
    new-instance v0, Lcom/apple/android/music/ui/modal/V$b;

    .line 161
    .line 162
    invoke-virtual {p0, v5}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-direct {v0, v2, v4, v3}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 170
    .line 171
    .line 172
    filled-new-array {v9, v0}, [Lcom/apple/android/music/ui/modal/V$b;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    sget-object v5, Lcom/apple/android/music/ui/modal/V$a;->HORIZONTAL:Lcom/apple/android/music/ui/modal/V$a;

    .line 181
    .line 182
    const/16 v6, 0x30

    .line 183
    .line 184
    move-object v2, v7

    .line 185
    move-object v3, v8

    .line 186
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 187
    .line 188
    .line 189
    move-object v4, v1

    .line 190
    goto/16 :goto_3

    .line 191
    .line 192
    :cond_3
    move v12, v1

    .line 193
    move v1, v0

    .line 194
    move v0, v12

    .line 195
    new-instance v2, Lcom/apple/android/music/ui/modal/V;

    .line 196
    .line 197
    const v7, 0x7f140547

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0, v7}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v7

    .line 204
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 205
    .line 206
    .line 207
    move-result-object v8

    .line 208
    if-eqz v8, :cond_4

    .line 209
    .line 210
    const-string v9, "key_family_member_details"

    .line 211
    .line 212
    invoke-virtual {v8, v9}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    goto :goto_0

    .line 217
    :cond_4
    move-object v8, v4

    .line 218
    :goto_0
    instance-of v9, v8, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 219
    .line 220
    if-eqz v9, :cond_5

    .line 221
    .line 222
    check-cast v8, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 223
    .line 224
    goto :goto_1

    .line 225
    :cond_5
    move-object v8, v4

    .line 226
    :goto_1
    if-eqz v8, :cond_6

    .line 227
    .line 228
    invoke-virtual {v8}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getFirstName()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v8

    .line 232
    goto :goto_2

    .line 233
    :cond_6
    move-object v8, v4

    .line 234
    :goto_2
    if-nez v8, :cond_7

    .line 235
    .line 236
    const-string v8, ""

    .line 237
    .line 238
    :cond_7
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v8

    .line 242
    const v9, 0x7f140546

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0, v9, v8}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v8

    .line 249
    new-instance v9, Lcom/apple/android/music/ui/modal/V$b;

    .line 250
    .line 251
    invoke-virtual {p0, v5}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    invoke-direct {v9, v5, v4, v3}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 259
    .line 260
    .line 261
    new-instance v3, Lcom/apple/android/music/ui/modal/V$b;

    .line 262
    .line 263
    const v4, 0x7f140545

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    new-instance v5, LCk/E;

    .line 274
    .line 275
    invoke-direct {v5, p0, v0, p1}, LCk/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    invoke-direct {v3, v4, v1, v5}, Lcom/apple/android/music/ui/modal/V$b;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 279
    .line 280
    .line 281
    filled-new-array {v9, v3}, [Lcom/apple/android/music/ui/modal/V$b;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    const/4 v6, 0x0

    .line 290
    move-object v3, v7

    .line 291
    const/16 v7, 0x38

    .line 292
    .line 293
    move-object v4, v8

    .line 294
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/ui/modal/V;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/android/music/ui/modal/V$a;I)V

    .line 295
    .line 296
    .line 297
    move-object v4, v2

    .line 298
    :cond_8
    :goto_3
    if-nez v4, :cond_9

    .line 299
    .line 300
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-virtual {p0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->performAction(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;)V

    .line 309
    .line 310
    .line 311
    goto :goto_4

    .line 312
    :cond_9
    invoke-virtual {p0, v4}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 313
    .line 314
    .line 315
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 316
    .line 317
    return-object p0
.end method

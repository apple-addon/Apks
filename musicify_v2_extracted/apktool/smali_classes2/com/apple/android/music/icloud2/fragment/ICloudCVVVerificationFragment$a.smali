.class public final Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

.field public final synthetic b:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$a;->a:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$a;->b:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$a;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "$this$FlowScaffold"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v3, 0x11

    .line 25
    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-ne v1, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v2}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_3

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$a;->a:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 43
    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_2
    iget-object v3, v0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$a;->b:Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;

    .line 49
    .line 50
    invoke-virtual {v3}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;->getVerificationType()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    invoke-virtual {v4, v5}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->isCVVValidation(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 63
    .line 64
    const/high16 v6, 0x3f800000    # 1.0f

    .line 65
    .line 66
    invoke-static {v5, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    const v6, 0x7f0700e6

    .line 71
    .line 72
    .line 73
    invoke-static {v2, v6}, LE1/M;->f(Lz0/n;I)F

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    const v7, 0x7f07050d

    .line 78
    .line 79
    .line 80
    invoke-static {v2, v7}, LE1/M;->f(Lz0/n;I)F

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    invoke-static {v5, v6, v7}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    sget v6, Lz1/c;->e:I

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;->getCardDetails()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    const-string v7, "intent_key_is_create_child_id"

    .line 95
    .line 96
    const/4 v8, 0x0

    .line 97
    const/4 v9, 0x1

    .line 98
    const-string v10, ""

    .line 99
    .line 100
    const-string v11, "getString(...)"

    .line 101
    .line 102
    if-eqz v4, :cond_5

    .line 103
    .line 104
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 105
    .line 106
    .line 107
    move-result-object v12

    .line 108
    if-eqz v12, :cond_3

    .line 109
    .line 110
    invoke-virtual {v12, v7, v8}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 111
    .line 112
    .line 113
    move-result v12

    .line 114
    if-ne v12, v9, :cond_3

    .line 115
    .line 116
    move v12, v9

    .line 117
    goto :goto_1

    .line 118
    :cond_3
    move v12, v8

    .line 119
    :goto_1
    if-eqz v12, :cond_5

    .line 120
    .line 121
    if-nez v6, :cond_4

    .line 122
    .line 123
    move-object v6, v10

    .line 124
    :cond_4
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    const v7, 0x7f140164

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3, v7, v6}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_5
    if-eqz v4, :cond_7

    .line 140
    .line 141
    if-nez v6, :cond_6

    .line 142
    .line 143
    move-object v6, v10

    .line 144
    :cond_6
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    const v7, 0x7f140535

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3, v7, v6}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_7
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 160
    .line 161
    .line 162
    move-result-object v6

    .line 163
    if-eqz v6, :cond_8

    .line 164
    .line 165
    invoke-virtual {v6, v7, v8}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-ne v6, v9, :cond_8

    .line 170
    .line 171
    move v8, v9

    .line 172
    :cond_8
    if-eqz v8, :cond_9

    .line 173
    .line 174
    const v6, 0x7f140165

    .line 175
    .line 176
    .line 177
    invoke-virtual {v3, v6}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_9
    const v6, 0x7f140534

    .line 186
    .line 187
    .line 188
    invoke-virtual {v3, v6}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v6

    .line 192
    invoke-static {v6, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    :goto_2
    const/4 v7, 0x6

    .line 196
    const/4 v8, 0x0

    .line 197
    invoke-static {v6, v8, v7}, Lz1/n;->a(Ljava/lang/String;Lz1/S;I)Lz1/c;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 202
    .line 203
    invoke-interface {v2, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    check-cast v7, Lbc/g;

    .line 208
    .line 209
    iget-object v7, v7, Lbc/g;->t:Lg8/a;

    .line 210
    .line 211
    invoke-virtual {v7, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 212
    .line 213
    .line 214
    move-result-object v19

    .line 215
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 216
    .line 217
    invoke-interface {v2, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    check-cast v7, Lbc/a;

    .line 222
    .line 223
    iget-wide v10, v7, Lbc/a;->A:J

    .line 224
    .line 225
    const/16 v22, 0x0

    .line 226
    .line 227
    const v23, 0x3fff8

    .line 228
    .line 229
    .line 230
    move-object/from16 v20, v2

    .line 231
    .line 232
    move-object v2, v6

    .line 233
    const-wide/16 v6, 0x0

    .line 234
    .line 235
    move-object v13, v8

    .line 236
    move v12, v9

    .line 237
    const-wide/16 v8, 0x0

    .line 238
    .line 239
    move-object v14, v3

    .line 240
    move-object v3, v5

    .line 241
    move-wide/from16 v30, v10

    .line 242
    .line 243
    move v11, v4

    .line 244
    move-wide/from16 v4, v30

    .line 245
    .line 246
    const/4 v10, 0x0

    .line 247
    move v15, v11

    .line 248
    move/from16 v16, v12

    .line 249
    .line 250
    const-wide/16 v11, 0x0

    .line 251
    .line 252
    move-object/from16 v17, v13

    .line 253
    .line 254
    const/4 v13, 0x0

    .line 255
    move-object/from16 v18, v14

    .line 256
    .line 257
    const/4 v14, 0x0

    .line 258
    move/from16 v21, v15

    .line 259
    .line 260
    const/4 v15, 0x0

    .line 261
    move/from16 v24, v16

    .line 262
    .line 263
    const/16 v16, 0x0

    .line 264
    .line 265
    move-object/from16 v25, v17

    .line 266
    .line 267
    const/16 v17, 0x0

    .line 268
    .line 269
    move-object/from16 v26, v18

    .line 270
    .line 271
    const/16 v18, 0x0

    .line 272
    .line 273
    move/from16 v27, v21

    .line 274
    .line 275
    const/16 v21, 0x0

    .line 276
    .line 277
    move-object/from16 v28, v26

    .line 278
    .line 279
    move/from16 v29, v27

    .line 280
    .line 281
    invoke-static/range {v2 .. v23}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 282
    .line 283
    .line 284
    move-object/from16 v2, v20

    .line 285
    .line 286
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/k;

    .line 287
    .line 288
    iget-object v0, v0, Lcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment$a;->c:Lz0/t0;

    .line 289
    .line 290
    move-object/from16 v14, v28

    .line 291
    .line 292
    move/from16 v15, v29

    .line 293
    .line 294
    invoke-direct {v3, v0, v15, v14, v1}, Lcom/apple/android/music/icloud2/fragment/k;-><init>(Lz0/t0;ZLcom/apple/android/music/icloud2/fragment/ICloudCVVVerificationFragment;Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;)V

    .line 295
    .line 296
    .line 297
    const v0, -0x6f0d2809

    .line 298
    .line 299
    .line 300
    const/4 v12, 0x1

    .line 301
    invoke-static {v0, v12, v3, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    const/16 v1, 0x30

    .line 306
    .line 307
    const/4 v13, 0x0

    .line 308
    invoke-static {v13, v0, v2, v1, v12}, La9/s;->a(LO0/i;LH0/h;Lz0/n;II)V

    .line 309
    .line 310
    .line 311
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 312
    .line 313
    return-object v0
.end method

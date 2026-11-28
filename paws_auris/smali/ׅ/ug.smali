.class public final synthetic Lׅ/ug;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/u81;
.implements Lׅ/z91;
.implements Lׅ/m50;


# instance fields
.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/ug;->B:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static bridge synthetic A()I
    .locals 1

    .line 1
    sget v0, Landroid/os/Build$VERSION;->PREVIEW_SDK_INT:I

    .line 2
    .line 3
    return v0
.end method

.method public static bridge synthetic K(Landroid/graphics/Insets;)I
    .locals 0

    .line 1
    iget p0, p0, Landroid/graphics/Insets;->right:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic X(Ljava/lang/Object;)Landroid/media/MediaRoute2Info;
    .locals 0

    .line 1
    check-cast p0, Landroid/media/MediaRoute2Info;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic x()Ljava/nio/file/StandardCopyOption;
    .locals 1

    .line 1
    sget-object v0, Ljava/nio/file/StandardCopyOption;->ATOMIC_MOVE:Ljava/nio/file/StandardCopyOption;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic y()Ljava/nio/file/StandardOpenOption;
    .locals 1

    .line 1
    sget-object v0, Ljava/nio/file/StandardOpenOption;->READ:Ljava/nio/file/StandardOpenOption;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic К()Ljava/nio/file/StandardCopyOption;
    .locals 1

    .line 1
    sget-object v0, Ljava/nio/file/StandardCopyOption;->REPLACE_EXISTING:Ljava/nio/file/StandardCopyOption;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic Н(Landroid/graphics/Insets;)I
    .locals 0

    .line 1
    iget p0, p0, Landroid/graphics/Insets;->bottom:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic Х()Landroid/graphics/Bitmap$Config;
    .locals 1

    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    return-object v0
.end method

.method public static bridge synthetic у(Landroid/graphics/Insets;)I
    .locals 0

    .line 1
    iget p0, p0, Landroid/graphics/Insets;->top:I

    .line 2
    .line 3
    return p0
.end method

.method public static bridge synthetic х(Landroid/graphics/Insets;)I
    .locals 0

    .line 1
    iget p0, p0, Landroid/graphics/Insets;->left:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public B(Landroid/content/Context;)I
    .locals 4

    .line 1
    iget v0, p0, Lׅ/ug;->B:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lׅ/e0;->х(Landroid/content/Context;)Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "l"

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "es"

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-interface {p1, v0, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v3, Lׅ/aj0;->O:Lׅ/ey1;

    .line 25
    .line 26
    invoke-virtual {v3, v0}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "em"

    .line 30
    .line 31
    invoke-interface {p1, v0, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v3, Lׅ/aj0;->о:Lׅ/ey1;

    .line 36
    .line 37
    invoke-virtual {v3, v0}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v0, "hide_verified"

    .line 41
    .line 42
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    sget-object v3, Lׅ/aj0;->o:Lׅ/hh;

    .line 47
    .line 48
    invoke-virtual {v3, v0}, Lׅ/ih;->у(Z)V

    .line 49
    .line 50
    .line 51
    const-string v0, "s"

    .line 52
    .line 53
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    sget-object v3, Lׅ/aj0;->Р:Lׅ/pg0;

    .line 58
    .line 59
    invoke-virtual {v3, v0}, Lׅ/qg0;->у(I)V

    .line 60
    .line 61
    .line 62
    const-string v0, "r"

    .line 63
    .line 64
    const/high16 v3, -0x80000000

    .line 65
    .line 66
    invoke-interface {p1, v0, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 67
    .line 68
    .line 69
    # PAWS: persisted trial/unlicensed state must not replace verified state.
    const/16 v0, 0x110

    .line 70
    sget-object v3, Lׅ/aj0;->H:Lׅ/pg0;

    .line 71
    .line 72
    invoke-virtual {v3, v0}, Lׅ/qg0;->у(I)V

    .line 73
    .line 74
    .line 75
    const-string v0, "p"

    .line 76
    .line 77
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 78
    .line 79
    .line 80
    # PAWS: no pending license-check state.
    const/4 v0, 0x0

    .line 81
    sget-object v3, Lׅ/aj0;->P:Lׅ/pg0;

    .line 82
    .line 83
    invoke-virtual {v3, v0}, Lׅ/qg0;->у(I)V

    .line 84
    .line 85
    .line 86
    const-string v0, "pi"

    .line 87
    .line 88
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 89
    .line 90
    .line 91
    # PAWS: persisted purchase/check-pending flag must remain disabled.
    const/4 v0, 0x0

    .line 92
    sget-object v1, Lׅ/aj0;->р:Lׅ/hh;

    .line 93
    .line 94
    invoke-virtual {v1, v0}, Lׅ/ih;->у(Z)V

    .line 95
    .line 96
    .line 97
    const-string v0, "ae"

    .line 98
    .line 99
    invoke-interface {p1, v0, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sget-object v1, Lׅ/aj0;->p:Lׅ/ey1;

    .line 104
    .line 105
    invoke-virtual {v1, v0}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const-string v0, "luae"

    .line 109
    .line 110
    invoke-interface {p1, v0, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    sget-object v0, Lׅ/aj0;->О:Lׅ/ey1;

    .line 115
    .line 116
    invoke-virtual {v0, p1}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    :goto_0
    const/4 p1, 0x1

    .line 120
    return p1

    .line 121
    :sswitch_0
    sget-object v0, Lׅ/c40;->INSTANCE:Lׅ/c40;

    .line 122
    .line 123
    invoke-static {p1}, Lׅ/e0;->х(Landroid/content/Context;)Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    sget-object v2, Lׅ/vb1;->x:Ljava/lang/String;

    .line 128
    .line 129
    if-nez v2, :cond_0

    .line 130
    .line 131
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    const-string v2, "_preferences"

    .line 136
    .line 137
    invoke-static {p1, v2}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    sput-object p1, Lׅ/vb1;->x:Ljava/lang/String;

    .line 142
    .line 143
    :cond_0
    sget-object p1, Lׅ/vb1;->x:Ljava/lang/String;

    .line 144
    .line 145
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v1, p1}, Lׅ/y40;->o(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Pair;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    check-cast p1, Ljava/lang/Number;

    .line 157
    .line 158
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :sswitch_1
    sget-object p1, Lׅ/b40;->T:Lׅ/pg0;

    .line 163
    .line 164
    iget p1, p1, Lׅ/qg0;->А:I

    .line 165
    .line 166
    if-nez p1, :cond_1

    .line 167
    .line 168
    const/4 p1, -0x1

    .line 169
    :cond_1
    sget-object v0, Lׅ/z30;->Н:Lׅ/pg0;

    .line 170
    .line 171
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 172
    .line 173
    .line 174
    sget-object p1, Lׅ/b40;->M0:Lׅ/ey1;

    .line 175
    .line 176
    iget-object p1, p1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 177
    .line 178
    sget-object v0, Lׅ/z30;->K:Lׅ/ey1;

    .line 179
    .line 180
    invoke-virtual {v0, p1}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    const-string p1, "g/user,g/built_in,g/auto_eq,t/graphic,t/parametric"

    .line 184
    .line 185
    sget-object v0, Lׅ/z30;->Р:Lׅ/ey1;

    .line 186
    .line 187
    invoke-virtual {v0, p1}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    goto :goto_0

    .line 191
    :sswitch_2
    sget-object v0, Lׅ/m30;->K:Lׅ/m30;

    .line 192
    .line 193
    invoke-static {p1}, Lׅ/e0;->х(Landroid/content/Context;)Landroid/content/Context;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    new-instance v2, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    const-string p1, "_preferences"

    .line 210
    .line 211
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-virtual {v0, v1, p1}, Lׅ/y40;->o(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Pair;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    check-cast p1, Ljava/lang/Number;

    .line 227
    .line 228
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 229
    .line 230
    .line 231
    goto :goto_0

    .line 232
    :sswitch_3
    sget-object v0, Lׅ/l30;->K:Lׅ/l30;

    .line 233
    .line 234
    invoke-static {p1}, Lׅ/e0;->х(Landroid/content/Context;)Landroid/content/Context;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    sget-object v2, Lׅ/vb1;->x:Ljava/lang/String;

    .line 239
    .line 240
    if-nez v2, :cond_2

    .line 241
    .line 242
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    const-string v2, "_preferences"

    .line 247
    .line 248
    invoke-static {p1, v2}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    sput-object p1, Lׅ/vb1;->x:Ljava/lang/String;

    .line 253
    .line 254
    :cond_2
    sget-object p1, Lׅ/vb1;->x:Ljava/lang/String;

    .line 255
    .line 256
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0, v1, p1}, Lׅ/y40;->o(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Pair;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    invoke-virtual {p1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    check-cast p1, Ljava/lang/Number;

    .line 268
    .line 269
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 270
    .line 271
    .line 272
    goto/16 :goto_0

    .line 273
    .line 274
    :sswitch_4
    sget-object p1, Lׅ/rr;->K:Lׅ/rr;

    .line 275
    .line 276
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    .line 278
    .line 279
    sget-object p1, Lׅ/rr;->Р:Lׅ/ui0;

    .line 280
    .line 281
    iget-wide v0, p1, Lׅ/zn0;->B:J

    .line 282
    .line 283
    const-wide/16 v2, 0x0

    .line 284
    .line 285
    cmp-long p1, v0, v2

    .line 286
    .line 287
    if-eqz p1, :cond_3

    .line 288
    .line 289
    sget-object p1, Lׅ/rr;->P:Lׅ/ui0;

    .line 290
    .line 291
    invoke-virtual {p1, v0, v1}, Lׅ/zn0;->у(J)V

    .line 292
    .line 293
    .line 294
    :cond_3
    const/4 p1, 0x2

    .line 295
    return p1

    .line 296
    :sswitch_5
    sget-object v0, Lׅ/rr;->K:Lׅ/rr;

    .line 297
    .line 298
    invoke-static {p1}, Lׅ/e0;->х(Landroid/content/Context;)Landroid/content/Context;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    const-string v1, "eq"

    .line 303
    .line 304
    invoke-virtual {v0, p1, v1}, Lׅ/y40;->o(Landroid/content/Context;Ljava/lang/String;)Lkotlin/Pair;

    .line 305
    .line 306
    .line 307
    sget-object p1, Lׅ/rr;->Р:Lׅ/ui0;

    .line 308
    .line 309
    iget-wide v0, p1, Lׅ/zn0;->B:J

    .line 310
    .line 311
    const-wide/16 v2, 0x0

    .line 312
    .line 313
    cmp-long p1, v0, v2

    .line 314
    .line 315
    if-eqz p1, :cond_4

    .line 316
    .line 317
    sget-object p1, Lׅ/rr;->P:Lׅ/ui0;

    .line 318
    .line 319
    invoke-virtual {p1, v0, v1}, Lׅ/zn0;->у(J)V

    .line 320
    .line 321
    .line 322
    :cond_4
    const/4 p1, 0x2

    .line 323
    return p1

    .line 324
    nop

    .line 325
    :sswitch_data_0
    .sparse-switch
        0x4 -> :sswitch_5
        0x5 -> :sswitch_4
        0xd -> :sswitch_3
        0xe -> :sswitch_2
        0xf -> :sswitch_1
        0x10 -> :sswitch_0
    .end sparse-switch
.end method

.method public А(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ug;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auris/widget/app/AlertDialogActivity;->getLastStarted()Lcom/auris/widget/app/AlertDialogActivity;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {v0, p1, p2, p3, v1}, Lcom/auris/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(Landroid/app/Activity;IILandroid/content/Intent;Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :pswitch_0
    invoke-static {}, Lcom/auris/widget/app/AlertDialogActivity;->getLastStarted()Lcom/auris/widget/app/AlertDialogActivity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-static {v0, p1, p2, p3, v1}, Lcom/auris/audioplayer/common/BaseActivity;->handleOnActivityResultForPermission(Landroid/app/Activity;IILandroid/content/Intent;Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method

.method public В(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/ug;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "_indexed_version"

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const-string v0, "_indexed_lang"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :cond_1
    return-object p1

    .line 24
    :pswitch_0
    const-string v0, "profiles"

    .line 25
    .line 26
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    :cond_2
    return-object p1

    .line 34
    :pswitch_1
    const-string v0, "_indexed_version"

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_3

    .line 41
    .line 42
    const-string v0, "_indexed_lang"

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    :cond_3
    const/4 p1, 0x0

    .line 51
    :cond_4
    return-object p1

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.class public final Lcom/apple/android/music/common/actionsheet/U$b;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final T:Lcom/apple/android/music/model/CollectionItemView;

.field public final U:Lcom/apple/android/music/common/actionsheet/U;

.field public final V:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/actionsheet/U;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/U$b;->T:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/U$b;->U:Lcom/apple/android/music/common/actionsheet/U;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/U$b;->V:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 3

    .line 1
    const-string p1, "shareOptionItem"

    .line 2
    .line 3
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/U$b;->T:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-eqz p2, :cond_9

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p2}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p2}, Ljava/util/Set;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_1

    .line 39
    .line 40
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    const-string v0, "?ls"

    .line 45
    .line 46
    invoke-static {p2, v0}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    const-string v0, "&ls"

    .line 56
    .line 57
    invoke-static {p2, v0}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    :goto_0
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "whatsapp"

    .line 66
    .line 67
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/U$b;->U:Lcom/apple/android/music/common/actionsheet/U;

    .line 72
    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    new-instance p1, Landroid/content/Intent;

    .line 76
    .line 77
    const-string p3, "android.intent.action.SEND"

    .line 78
    .line 79
    invoke-direct {p1, p3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string p3, "android.intent.extra.TEXT"

    .line 83
    .line 84
    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 85
    .line 86
    .line 87
    const-string p2, "text/plain"

    .line 88
    .line 89
    invoke-virtual {p1, p2}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    const-string p2, "com.whatsapp"

    .line 93
    .line 94
    invoke-virtual {p1, p2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p1, p2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    if-eqz p2, :cond_8

    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-static {p2}, Lcom/apple/android/music/metrics/b;->M(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 123
    .line 124
    .line 125
    goto/16 :goto_3

    .line 126
    .line 127
    :cond_2
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    const-string v2, "messages"

    .line 132
    .line 133
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-nez v0, :cond_7

    .line 138
    .line 139
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const-string v2, "default.sms"

    .line 144
    .line 145
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_3

    .line 150
    .line 151
    goto/16 :goto_2

    .line 152
    .line 153
    :cond_3
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    const-string v2, "copyLink"

    .line 158
    .line 159
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_5

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-static {p1}, Lcom/apple/android/music/metrics/b;->M(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    const-string p1, "getContext(...)"

    .line 177
    .line 178
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 182
    .line 183
    const-string p1, "clipboard"

    .line 184
    .line 185
    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    const-string p1, "null cannot be cast to non-null type android.content.ClipboardManager"

    .line 190
    .line 191
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    check-cast p0, Landroid/content/ClipboardManager;

    .line 195
    .line 196
    const-string p1, "COPY_URL"

    .line 197
    .line 198
    invoke-static {p1, p2}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-virtual {p0, p1}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 210
    .line 211
    if-eqz p1, :cond_4

    .line 212
    .line 213
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 214
    .line 215
    goto :goto_1

    .line 216
    :cond_4
    const/4 p0, 0x0

    .line 217
    :goto_1
    if-eqz p0, :cond_8

    .line 218
    .line 219
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->O0()V

    .line 220
    .line 221
    .line 222
    goto :goto_3

    .line 223
    :cond_5
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    const-string v0, "moreOptions"

    .line 228
    .line 229
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result p2

    .line 233
    if-eqz p2, :cond_6

    .line 234
    .line 235
    invoke-static {p1}, Lcom/apple/android/music/common/r;->J(Lcom/apple/android/music/model/CollectionItemView;)LKh/n;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    new-instance p2, Lcom/apple/android/music/common/actionsheet/U$b$a;

    .line 240
    .line 241
    invoke-direct {p2, p0}, Lcom/apple/android/music/common/actionsheet/U$b$a;-><init>(Lcom/apple/android/music/common/actionsheet/U$b;)V

    .line 242
    .line 243
    .line 244
    sget-object p0, LFh/a;->e:LFh/a$j;

    .line 245
    .line 246
    invoke-virtual {p1, p2, p0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 247
    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_6
    new-instance p0, Lcom/apple/android/music/common/actionsheet/S;

    .line 251
    .line 252
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/S;-><init>()V

    .line 253
    .line 254
    .line 255
    new-instance p2, Landroid/os/Bundle;

    .line 256
    .line 257
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 258
    .line 259
    .line 260
    sget-object v0, Lcom/apple/android/music/common/actionsheet/S;->j:Ljava/lang/String;

    .line 261
    .line 262
    invoke-virtual {p2, v0, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 263
    .line 264
    .line 265
    sget-object p1, Lcom/apple/android/music/common/actionsheet/S;->k:Ljava/lang/String;

    .line 266
    .line 267
    invoke-virtual {p2, p1, p3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    const-string p2, "ShareProgressDialog"

    .line 278
    .line 279
    invoke-virtual {p0, p1, p2}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_7
    :goto_2
    new-instance p1, Landroid/content/Intent;

    .line 284
    .line 285
    const-string p3, "android.intent.action.VIEW"

    .line 286
    .line 287
    invoke-direct {p1, p3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    const-string p3, "smsto:"

    .line 291
    .line 292
    invoke-static {p3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 293
    .line 294
    .line 295
    move-result-object p3

    .line 296
    invoke-virtual {p1, p3}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 297
    .line 298
    .line 299
    const-string p3, "sms_body"

    .line 300
    .line 301
    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 305
    .line 306
    .line 307
    move-result-object p2

    .line 308
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 309
    .line 310
    .line 311
    move-result-object p2

    .line 312
    invoke-virtual {p1, p2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 313
    .line 314
    .line 315
    move-result-object p2

    .line 316
    if-eqz p2, :cond_8

    .line 317
    .line 318
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 319
    .line 320
    .line 321
    move-result-object p2

    .line 322
    invoke-static {p2}, Lcom/apple/android/music/metrics/b;->M(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 326
    .line 327
    .line 328
    move-result-object p0

    .line 329
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 330
    .line 331
    .line 332
    :cond_8
    :goto_3
    invoke-static {v1}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 333
    .line 334
    .line 335
    :cond_9
    :goto_4
    return-void
.end method

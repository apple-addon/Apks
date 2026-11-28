.class public final Le/i$e;
.super Lh/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/i;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic h:Le/i;


# direct methods
.method public constructor <init>(Le/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le/i$e;->h:Le/i;

    .line 2
    .line 3
    invoke-direct {p0}, Lh/e;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(ILi/a;Ljava/lang/Object;Lk2/d$a;)V
    .locals 9

    .line 1
    const-string v0, "contract"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Le/i$e;->h:Le/i;

    .line 7
    .line 8
    invoke-virtual {p2, v1, p3}, Li/a;->b(Landroid/content/Context;Ljava/lang/Object;)Li/a$a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance p2, Landroid/os/Handler;

    .line 15
    .line 16
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 21
    .line 22
    .line 23
    new-instance p3, Le/j;

    .line 24
    .line 25
    invoke-direct {p3, p0, p1, v0}, Le/j;-><init>(Le/i$e;ILi/a$a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    invoke-virtual {p2, v1, p3}, Li/a;->a(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    if-eqz p3, :cond_1

    .line 41
    .line 42
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p3}, Landroid/os/Bundle;->getClassLoader()Ljava/lang/ClassLoader;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    if-nez p3, :cond_1

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-virtual {p2, p3}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    const-string p3, "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE"

    .line 63
    .line 64
    invoke-virtual {p2, p3}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    invoke-virtual {p2, p3}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 71
    .line 72
    .line 73
    move-result-object p4

    .line 74
    invoke-virtual {p2, p3}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    move-object v8, p4

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    if-eqz p4, :cond_3

    .line 80
    .line 81
    iget-object p3, p4, Lk2/d$a;->a:Landroid/app/ActivityOptions;

    .line 82
    .line 83
    invoke-virtual {p3}, Landroid/app/ActivityOptions;->toBundle()Landroid/os/Bundle;

    .line 84
    .line 85
    .line 86
    move-result-object p4

    .line 87
    goto :goto_0

    .line 88
    :cond_3
    const/4 p4, 0x0

    .line 89
    goto :goto_0

    .line 90
    :goto_1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    const-string p4, "androidx.activity.result.contract.action.REQUEST_PERMISSIONS"

    .line 95
    .line 96
    invoke-virtual {p4, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p3

    .line 100
    if-eqz p3, :cond_d

    .line 101
    .line 102
    const-string p0, "androidx.activity.result.contract.extra.PERMISSIONS"

    .line 103
    .line 104
    invoke-virtual {p2, p0}, Landroid/content/Intent;->getStringArrayExtra(Ljava/lang/String;)[Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    const/4 p2, 0x0

    .line 109
    if-nez p0, :cond_4

    .line 110
    .line 111
    new-array p0, p2, [Ljava/lang/String;

    .line 112
    .line 113
    :cond_4
    new-instance p3, Ljava/util/HashSet;

    .line 114
    .line 115
    invoke-direct {p3}, Ljava/util/HashSet;-><init>()V

    .line 116
    .line 117
    .line 118
    move p4, p2

    .line 119
    :goto_2
    array-length v0, p0

    .line 120
    if-ge p4, v0, :cond_7

    .line 121
    .line 122
    aget-object v0, p0, p4

    .line 123
    .line 124
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-nez v0, :cond_6

    .line 129
    .line 130
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 131
    .line 132
    const/16 v2, 0x21

    .line 133
    .line 134
    if-ge v0, v2, :cond_5

    .line 135
    .line 136
    aget-object v0, p0, p4

    .line 137
    .line 138
    const-string v2, "android.permission.POST_NOTIFICATIONS"

    .line 139
    .line 140
    invoke-static {v0, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-eqz v0, :cond_5

    .line 145
    .line 146
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {p3, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    :cond_5
    add-int/lit8 p4, p4, 0x1

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 157
    .line 158
    new-instance p2, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    const-string p3, "Permission request for permissions "

    .line 161
    .line 162
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-static {p0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    const-string p3, " must not contain null or empty values"

    .line 170
    .line 171
    invoke-static {p2, p0, p3}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p1

    .line 179
    :cond_7
    invoke-virtual {p3}, Ljava/util/HashSet;->size()I

    .line 180
    .line 181
    .line 182
    move-result p4

    .line 183
    if-lez p4, :cond_8

    .line 184
    .line 185
    array-length v0, p0

    .line 186
    sub-int/2addr v0, p4

    .line 187
    new-array v0, v0, [Ljava/lang/String;

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_8
    move-object v0, p0

    .line 191
    :goto_3
    if-lez p4, :cond_b

    .line 192
    .line 193
    array-length v2, p0

    .line 194
    if-ne p4, v2, :cond_9

    .line 195
    .line 196
    goto :goto_6

    .line 197
    :cond_9
    move p4, p2

    .line 198
    :goto_4
    array-length v2, p0

    .line 199
    if-ge p2, v2, :cond_b

    .line 200
    .line 201
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-virtual {p3, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    if-nez v2, :cond_a

    .line 210
    .line 211
    add-int/lit8 v2, p4, 0x1

    .line 212
    .line 213
    aget-object v3, p0, p2

    .line 214
    .line 215
    aput-object v3, v0, p4

    .line 216
    .line 217
    move p4, v2

    .line 218
    :cond_a
    add-int/lit8 p2, p2, 0x1

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_b
    instance-of p2, v1, Lk2/a;

    .line 222
    .line 223
    if-eqz p2, :cond_c

    .line 224
    .line 225
    move-object p2, v1

    .line 226
    check-cast p2, Lk2/a;

    .line 227
    .line 228
    :cond_c
    invoke-virtual {v1, p0, p1}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :cond_d
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p3

    .line 236
    const-string p4, "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"

    .line 237
    .line 238
    invoke-virtual {p4, p3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result p3

    .line 242
    if-eqz p3, :cond_e

    .line 243
    .line 244
    const-string p3, "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST"

    .line 245
    .line 246
    invoke-virtual {p2, p3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 247
    .line 248
    .line 249
    move-result-object p2

    .line 250
    check-cast p2, Lh/j;

    .line 251
    .line 252
    :try_start_0
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    iget-object v2, p2, Lh/j;->a:Landroid/content/IntentSender;

    .line 256
    .line 257
    iget-object v4, p2, Lh/j;->b:Landroid/content/Intent;

    .line 258
    .line 259
    iget v5, p2, Lh/j;->c:I

    .line 260
    .line 261
    iget v6, p2, Lh/j;->d:I
    :try_end_0
    .catch Landroid/content/IntentSender$SendIntentException; {:try_start_0 .. :try_end_0} :catch_1

    .line 262
    .line 263
    const/4 v7, 0x0

    .line 264
    move v3, p1

    .line 265
    :try_start_1
    invoke-virtual/range {v1 .. v8}, Le/i;->startIntentSenderForResult(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V
    :try_end_1
    .catch Landroid/content/IntentSender$SendIntentException; {:try_start_1 .. :try_end_1} :catch_0

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :catch_0
    move-exception v0

    .line 270
    goto :goto_5

    .line 271
    :catch_1
    move-exception v0

    .line 272
    move v3, p1

    .line 273
    :goto_5
    move-object p1, v0

    .line 274
    new-instance p2, Landroid/os/Handler;

    .line 275
    .line 276
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 277
    .line 278
    .line 279
    move-result-object p3

    .line 280
    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 281
    .line 282
    .line 283
    new-instance p3, Le/k;

    .line 284
    .line 285
    invoke-direct {p3, p0, v3, p1}, Le/k;-><init>(Le/i$e;ILandroid/content/IntentSender$SendIntentException;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 289
    .line 290
    .line 291
    :goto_6
    return-void

    .line 292
    :cond_e
    move v3, p1

    .line 293
    invoke-virtual {v1, p2, v3, v8}, Le/i;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    .line 294
    .line 295
    .line 296
    return-void
.end method

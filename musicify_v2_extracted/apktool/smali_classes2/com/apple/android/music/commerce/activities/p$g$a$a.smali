.class public final Lcom/apple/android/music/commerce/activities/p$g$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/activities/p$g$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/activities/p;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/activities/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/p$g$a$a;->a:Lcom/apple/android/music/commerce/activities/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/utils/V;

    .line 2
    .line 3
    sget p2, Lcom/apple/android/music/commerce/activities/p;->i0:I

    .line 4
    .line 5
    sget-object p2, Lcom/apple/android/music/utils/O;->a:Lcom/apple/android/music/utils/O;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string p2, "<this>"

    .line 11
    .line 12
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p2}, Lvi/d;->h()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    instance-of p2, p1, Lcom/apple/android/music/utils/P;

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/p$g$a$a;->a:Lcom/apple/android/music/commerce/activities/p;

    .line 34
    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p1, Lcom/apple/android/music/utils/P;

    .line 42
    .line 43
    iget-object p1, p1, Lcom/apple/android/music/utils/P;->a:Lg7/a;

    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/apple/android/music/account/DialogConnectorViewModel;->showAuthenticationDialog(Lg7/a;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :cond_0
    instance-of p2, p1, Lcom/apple/android/music/utils/O;

    .line 51
    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->hideAuthenticationDialog()V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_1
    instance-of p2, p1, Lcom/apple/android/music/utils/L;

    .line 64
    .line 65
    if-eqz p2, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p1, Lcom/apple/android/music/utils/L;

    .line 72
    .line 73
    iget-object p1, p1, Lcom/apple/android/music/utils/L;->a:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lcom/apple/android/music/account/DialogConnectorViewModel;->showAMSAuthWithType(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_2
    instance-of p2, p1, Lcom/apple/android/music/utils/N;

    .line 81
    .line 82
    const/4 v0, 0x1

    .line 83
    const/4 v1, 0x0

    .line 84
    if-eqz p2, :cond_5

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p2}, Lcom/apple/android/music/account/DialogConnectorViewModel;->getDialogState()Lg7/a;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    if-eqz p2, :cond_3

    .line 95
    .line 96
    iget-object v1, p2, Lg7/a;->a:Lyb/c;

    .line 97
    .line 98
    :cond_3
    check-cast p1, Lcom/apple/android/music/utils/N;

    .line 99
    .line 100
    iget-object p1, p1, Lcom/apple/android/music/utils/N;->a:Lg7/a;

    .line 101
    .line 102
    iget-object p2, p1, Lg7/a;->a:Lyb/c;

    .line 103
    .line 104
    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_4

    .line 109
    .line 110
    new-instance p0, Lyb/d;

    .line 111
    .line 112
    invoke-direct {p0}, Lyb/d;-><init>()V

    .line 113
    .line 114
    .line 115
    iput-boolean v0, p0, Lyb/d;->c:Z

    .line 116
    .line 117
    iget-object p1, p1, Lg7/a;->b:Loi/l;

    .line 118
    .line 119
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    goto/16 :goto_0

    .line 123
    .line 124
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {p0, p1}, Lcom/apple/android/music/account/DialogConnectorViewModel;->showAuthFlowDialog(Lg7/a;)V

    .line 129
    .line 130
    .line 131
    goto/16 :goto_0

    .line 132
    .line 133
    :cond_5
    sget-object p2, Lcom/apple/android/music/utils/M;->a:Lcom/apple/android/music/utils/M;

    .line 134
    .line 135
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    if-eqz p2, :cond_6

    .line 140
    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-virtual {p0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->hideAuthFlowDialog()V

    .line 146
    .line 147
    .line 148
    goto/16 :goto_0

    .line 149
    .line 150
    :cond_6
    instance-of p2, p1, Lcom/apple/android/music/utils/S;

    .line 151
    .line 152
    if-eqz p2, :cond_7

    .line 153
    .line 154
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    check-cast p1, Lcom/apple/android/music/utils/S;

    .line 159
    .line 160
    iget-object p2, p1, Lcom/apple/android/music/utils/S;->a:Ljava/lang/String;

    .line 161
    .line 162
    iget-object p1, p1, Lcom/apple/android/music/utils/S;->b:Loi/l;

    .line 163
    .line 164
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/account/DialogConnectorViewModel;->showCommerceWebDialog(Ljava/lang/String;Loi/l;)V

    .line 165
    .line 166
    .line 167
    goto :goto_0

    .line 168
    :cond_7
    instance-of p2, p1, Lcom/apple/android/music/utils/Q;

    .line 169
    .line 170
    if-eqz p2, :cond_9

    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {p1}, Lcom/apple/android/music/account/DialogConnectorViewModel;->consumePendingCommerceWebViewCallback()Loi/l;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_8

    .line 181
    .line 182
    new-instance p2, Lyb/d;

    .line 183
    .line 184
    invoke-direct {p2}, Lyb/d;-><init>()V

    .line 185
    .line 186
    .line 187
    iput-boolean v0, p2, Lyb/d;->c:Z

    .line 188
    .line 189
    invoke-interface {p1, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-virtual {p0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->hideCommerceWebDialog()V

    .line 197
    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_9
    instance-of p2, p1, Lcom/apple/android/music/utils/U;

    .line 201
    .line 202
    if-eqz p2, :cond_a

    .line 203
    .line 204
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    check-cast p1, Lcom/apple/android/music/utils/U;

    .line 209
    .line 210
    iget-object p1, p1, Lcom/apple/android/music/utils/U;->a:Loi/l;

    .line 211
    .line 212
    invoke-virtual {p2, p1}, Lcom/apple/android/music/account/DialogConnectorViewModel;->setPendingPrivacySplashCallback(Loi/l;)V

    .line 213
    .line 214
    .line 215
    new-instance p1, Landroid/content/Intent;

    .line 216
    .line 217
    const-class p2, Lcom/apple/android/music/common/activity/StaticHtmlActivity;

    .line 218
    .line 219
    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 220
    .line 221
    .line 222
    const p2, 0x7f140002

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    const-string v0, "detail_page_privacy_apple_id"

    .line 230
    .line 231
    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 232
    .line 233
    .line 234
    const-string p2, "startEnterTransition"

    .line 235
    .line 236
    const v0, 0x7f010014

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 240
    .line 241
    .line 242
    const-string p2, "finishExitTransition"

    .line 243
    .line 244
    const v0, 0x7f01000f

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 248
    .line 249
    .line 250
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/p;->h0:Lh/g;

    .line 251
    .line 252
    invoke-virtual {p0, p1, v1}, Lh/g;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 253
    .line 254
    .line 255
    goto :goto_0

    .line 256
    :cond_a
    instance-of p1, p1, Lcom/apple/android/music/utils/T;

    .line 257
    .line 258
    if-eqz p1, :cond_c

    .line 259
    .line 260
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    invoke-virtual {p0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->consumePendingPrivacySplashCallback()Loi/l;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    if-eqz p0, :cond_b

    .line 269
    .line 270
    new-instance p1, Lyb/d;

    .line 271
    .line 272
    invoke-direct {p1}, Lyb/d;-><init>()V

    .line 273
    .line 274
    .line 275
    iput-boolean v0, p1, Lyb/d;->c:Z

    .line 276
    .line 277
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    :cond_b
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 281
    .line 282
    return-object p0

    .line 283
    :cond_c
    new-instance p0, Lai/n;

    .line 284
    .line 285
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 286
    .line 287
    .line 288
    throw p0
.end method

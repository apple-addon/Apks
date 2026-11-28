.class public final Lcom/apple/android/music/commerce/fragments/P;
.super Landroid/webkit/WebViewClient;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/P;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "url"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/P;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p2, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p2}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    :cond_0
    const-string p2, ""

    .line 28
    .line 29
    :cond_1
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/WebViewModel;->setCurrentlyLoadedUrl(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->shouldUpdateButtonsOnPageFinished()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    const/4 v0, 0x1

    .line 45
    if-ne p2, v0, :cond_8

    .line 46
    .line 47
    new-instance p2, Landroid/os/Handler;

    .line 48
    .line 49
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-direct {p2, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lcom/apple/android/music/commerce/fragments/L;

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/fragments/L;-><init>(Ljava/lang/Object;I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-virtual {p2, p1}, Lcom/apple/android/music/commerce/WebViewModel;->updateButtonsOnPageFinished(Z)V

    .line 70
    .line 71
    .line 72
    iget-object p2, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->l:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/WebViewModel;->getUrl()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    if-eqz p2, :cond_3

    .line 85
    .line 86
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_2

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->B1(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->isSubscriptionWasSuccess()Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    const-string v1, "\');"

    .line 113
    .line 114
    if-eqz p2, :cond_4

    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getSubscriptionStatus()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getSubscriptionStatus()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-static {p2}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getSubscriptionResponseWrapped(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    new-instance v0, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    const-string v2, "javascript:Android.subscriptionStatusChange( \'"

    .line 142
    .line 143
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierLinked()Z

    .line 168
    .line 169
    .line 170
    move-result p2

    .line 171
    if-eqz p2, :cond_7

    .line 172
    .line 173
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubled()Z

    .line 178
    .line 179
    .line 180
    move-result p2

    .line 181
    if-nez p2, :cond_7

    .line 182
    .line 183
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubledExternal()Z

    .line 188
    .line 189
    .line 190
    move-result p2

    .line 191
    if-nez p2, :cond_7

    .line 192
    .line 193
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    if-eqz p2, :cond_6

    .line 202
    .line 203
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 204
    .line 205
    if-eqz p1, :cond_5

    .line 206
    .line 207
    const/4 p2, -0x1

    .line 208
    invoke-virtual {p1, p2}, Lcom/apple/android/music/common/views/Loader;->setBackgroundColor(I)V

    .line 209
    .line 210
    .line 211
    :cond_5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    new-instance p2, Ljava/lang/StringBuilder;

    .line 234
    .line 235
    const-string v0, "javascript:Android.carrierStatusChange( \'"

    .line 236
    .line 237
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    return-void

    .line 254
    :cond_6
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :cond_7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 259
    .line 260
    .line 261
    :cond_8
    return-void
.end method

.method public final onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    const-string p3, "view"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "url"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/P;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const p2, 0x7f060040

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getColor(I)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/Loader;->setBackgroundColor(I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "request"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "error"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/P;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final onReceivedHttpError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "request"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "errorResponse"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-super {p0, p1, p2, p3}, Landroid/webkit/WebViewClient;->onReceivedHttpError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p3}, Landroid/webkit/WebResourceResponse;->getStatusCode()I

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/P;->a:Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

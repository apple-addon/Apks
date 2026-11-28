.class public Lcom/apple/android/music/commerce/jsinterface/ITunes;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;,
        Lcom/apple/android/music/commerce/jsinterface/ITunes$Buttons;,
        Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;,
        Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;,
        Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;,
        Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "ITunes"


# instance fields
.field private volatile bag:Lcom/apple/android/music/storeapi/model/Bag;

.field private final baseURL:Ljava/lang/String;

.field private fairplayContext:Lcom/apple/android/music/commerce/jsinterface/helper/FairPlayContext;

.field private volatile localStorage:Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;

.field private volatile primaryAccount:Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;

.field private protocolString:Ljava/lang/String;

.field private storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

.field private volatile subscriptionOffers:Ljava/lang/String;

.field private volatile subscriptionStatusCoordinator:Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator;

.field private volatile telephony:Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;

.field private volatile userDsId:Ljava/lang/String;

.field private volatile userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

.field private volatile userInfoString:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->baseURL:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 7
    .line 8
    new-instance p1, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-direct {p1, p2}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 15
    .line 16
    return-void
.end method

.method private closePage(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "key_contextstring"

    .line 2
    .line 3
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "key_protocolstring"

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->protocolString:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static getCarrierResponseWrapped(Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->setCarrierBundlingStatus(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->setSessionIdentifier(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->setFinal(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->setIsCarrierFamily(Z)V

    .line 14
    .line 15
    .line 16
    if-eqz p5, :cond_0

    .line 17
    .line 18
    invoke-virtual {p5}, Ljava/lang/String;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0, p5}, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->setCarrierSubscriptionUrl(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, p4}, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->setCarrierResponseError(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    new-instance p1, Lcom/google/gson/Gson;

    .line 37
    .line 38
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_2
    const/4 p0, 0x0

    .line 47
    return-object p0
.end method

.method private getHeadersMap()Ljava/util/Map;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "X-Apple-AMD"

    .line 2
    .line 3
    const-string v1, "X-Apple-AMD-M"

    .line 4
    .line 5
    const-string v2, "X-Dsid"

    .line 6
    .line 7
    const-string v3, "X-Token"

    .line 8
    .line 9
    filled-new-array {v0, v0, v1, v2, v3}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "Accept-Language"

    .line 14
    .line 15
    const-string v2, "X-Apple-Store-Front"

    .line 16
    .line 17
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    new-instance v4, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 24
    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    move v6, v5

    .line 28
    :goto_0
    const/4 v7, 0x2

    .line 29
    if-ge v6, v7, :cond_6

    .line 30
    .line 31
    aget-object v7, v3, v6

    .line 32
    .line 33
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    invoke-static {v8}, Lxb/c;->a(Llb/b;)Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    invoke-interface {v8, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    check-cast v8, Ljava/lang/String;

    .line 46
    .line 47
    if-eqz v8, :cond_0

    .line 48
    .line 49
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-nez v9, :cond_0

    .line 54
    .line 55
    invoke-virtual {v4, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_0
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-nez v8, :cond_2

    .line 67
    .line 68
    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-nez v8, :cond_1

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    invoke-virtual {v8}, Llb/b;->k()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-virtual {v8}, Llb/b;->k()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-virtual {v4, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_2
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    invoke-virtual {v8}, Llb/a;->g()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    const-string v9, "_"

    .line 103
    .line 104
    invoke-static {v8, v9, v5}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 105
    .line 106
    .line 107
    move-result v10

    .line 108
    if-eqz v10, :cond_5

    .line 109
    .line 110
    const-string v10, "-"

    .line 111
    .line 112
    invoke-static {v8, v9, v10}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    const-string v9, "zh-CN"

    .line 117
    .line 118
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    if-eqz v9, :cond_3

    .line 123
    .line 124
    const-string v8, "zh-Hans"

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_3
    const-string v9, "zh-TW"

    .line 128
    .line 129
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 130
    .line 131
    .line 132
    move-result v9

    .line 133
    if-nez v9, :cond_4

    .line 134
    .line 135
    const-string v9, "zh-HK"

    .line 136
    .line 137
    invoke-virtual {v8, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result v9

    .line 141
    if-eqz v9, :cond_5

    .line 142
    .line 143
    :cond_4
    const-string v8, "zh-Hant"

    .line 144
    .line 145
    :cond_5
    :goto_1
    invoke-virtual {v4, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_6
    :goto_3
    const/4 v1, 0x5

    .line 152
    if-ge v5, v1, :cond_8

    .line 153
    .line 154
    aget-object v1, v0, v5

    .line 155
    .line 156
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-static {v2}, Lxb/c;->a(Llb/b;)Ljava/util/Map;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    check-cast v2, Ljava/lang/String;

    .line 169
    .line 170
    if-eqz v2, :cond_7

    .line 171
    .line 172
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    if-nez v3, :cond_7

    .line 177
    .line 178
    invoke-virtual {v4, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    :cond_7
    add-int/lit8 v5, v5, 0x1

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 185
    .line 186
    invoke-interface {v0}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->getAppContext()Landroid/content/Context;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 191
    .line 192
    .line 193
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 194
    .line 195
    invoke-interface {p0}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->getAppContext()Landroid/content/Context;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    if-eqz p0, :cond_9

    .line 204
    .line 205
    const-string p0, "x-android-apple-music-source"

    .line 206
    .line 207
    const-string v0, "GooglePlay"

    .line 208
    .line 209
    invoke-virtual {v4, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    :cond_9
    return-object v4
.end method

.method public static getSubscriptionResponseWrapped(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getSubscriptionWrapper(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static getSubscriptionWrapper(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;
    .locals 5

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;

    .line 11
    .line 12
    invoke-direct {v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lorg/json/JSONObject;->quote(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x1

    .line 24
    sub-int/2addr v2, v3

    .line 25
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->setRawResponseData(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    if-eqz p0, :cond_4

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lcom/apple/android/music/model/subscription/MusicEnumsKt;->toMusicStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    if-eq v0, v2, :cond_1

    .line 52
    .line 53
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicStatus;->UNLINKED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 54
    .line 55
    if-ne v0, v2, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    move v2, v4

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    :goto_0
    move v2, v3

    .line 61
    :goto_1
    invoke-virtual {v1, v2}, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->setIsSubscribed(Z)V

    .line 62
    .line 63
    .line 64
    invoke-static {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getUserAccountStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v2}, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->setAccountStatus(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getFamily()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    if-eqz v2, :cond_2

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getFamily()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusFamily;->getHasFamily()Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_2

    .line 86
    .line 87
    move v2, v3

    .line 88
    goto :goto_2

    .line 89
    :cond_2
    move v2, v4

    .line 90
    :goto_2
    invoke-virtual {v1, v2}, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->setFamilySubscription(Z)V

    .line 91
    .line 92
    .line 93
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->isPurchaser()Ljava/lang/Boolean;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-virtual {v2, p0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    invoke-virtual {v1, p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->setIsPurchaser(Z)V

    .line 108
    .line 109
    .line 110
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicStatus;->UNLINKED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 111
    .line 112
    if-ne v0, p0, :cond_3

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_3
    move v3, v4

    .line 116
    :goto_3
    invoke-virtual {v1, v3}, Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;->setIsUnlinked(Z)V

    .line 117
    .line 118
    .line 119
    :cond_4
    return-object v1
.end method

.method private static getUserAccountStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/model/subscription/MusicEnumsKt;->toMusicReason(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicReason;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Lcom/apple/android/music/model/subscription/MusicEnumsKt;->toMusicStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;)Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicReason;->INVALID_TOKEN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 18
    .line 19
    if-eq v0, v2, :cond_3

    .line 20
    .line 21
    sget-object v2, Lcom/apple/android/music/model/subscription/MusicReason;->NOT_LOGGED_IN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 22
    .line 23
    if-ne v0, v2, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 27
    .line 28
    if-ne v1, p0, :cond_1

    .line 29
    .line 30
    const-string p0, "Subscribed"

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_1
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicStatus;->DISABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 34
    .line 35
    if-ne v1, p0, :cond_2

    .line 36
    .line 37
    const-string p0, "Not Subscribed"

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_2
    const-string p0, "Unknown"

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->getMusic()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;->getReason()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    const-string p0, "Needs Authentication"

    .line 51
    .line 52
    return-object p0
.end method

.method private postJS(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "key_stringJs"

    .line 2
    .line 3
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x10

    .line 8
    .line 9
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private postMessage(ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->handleMessage(ILandroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private postMessageInMainThread(ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->handleMessageInMainThread(ILandroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method


# virtual methods
.method public addEventListener(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public addProtocol(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->protocolString:Ljava/lang/String;

    .line 10
    .line 11
    const-string v0, "key_protocolstring"

    .line 12
    .line 13
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x5

    .line 18
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public alert(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    return-void
.end method

.method public alert(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2
    return-void
.end method

.method public androidTest(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "javascript:"

    .line 2
    .line 3
    const-string v1, "();"

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postJS(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public androidTest2(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "javascript:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "( "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ");"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postJS(Ljava/lang/String;)V

    return-void
.end method

.method public androidTest2(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 3
    const-string v0, "javascript:"

    const-string v1, "(\'"

    const-string v2, "\');"

    .line 4
    invoke-static {v0, p1, v1, p2, v2}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postJS(Ljava/lang/String;)V

    return-void
.end method

.method public authenticate(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "key_string_callback"

    .line 2
    .line 3
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0xa

    .line 8
    .line 9
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public buyAction(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "key_buy_params"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "key_string_callback"

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x3

    .line 17
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public canSetAllowExplicit()Z
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public confirm(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 8
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 9
    const-string p2, "key_positivebuttontitle"

    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    const-string p2, "key_negativebuttontitle"

    invoke-virtual {p1, p2, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p2, 0x4

    .line 11
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    const/4 p0, 0x1

    return p0
.end method

.method public confirm(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 2
    const-string v1, "key_message"

    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    const-string p1, "key_title"

    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    const-string p1, "key_positivebuttontitle"

    invoke-virtual {v0, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    const-string p1, "key_negativebuttontitle"

    invoke-virtual {v0, p1, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    const-string p1, "key_positivebuttoncallback"

    invoke-virtual {v0, p1, p5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x4

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    const/4 p0, 0x0

    return p0
.end method

.method public createAccount()V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    const/16 v0, 0xd

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    return-void
.end method

.method public createAccount(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    const-string v0, "key_create_account_type"

    .line 3
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const/16 v0, 0xd

    .line 4
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    return-void
.end method

.method public createButton()Ljava/lang/Object;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 4
    new-instance p0, Lcom/apple/android/music/commerce/jsinterface/toolbar/ScriptButton;

    invoke-direct {p0}, Lcom/apple/android/music/commerce/jsinterface/toolbar/ScriptButton;-><init>()V

    return-object p0
.end method

.method public createButton(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 3
    new-instance p0, Lcom/apple/android/music/commerce/jsinterface/toolbar/ScriptButton;

    invoke-direct {p0}, Lcom/apple/android/music/commerce/jsinterface/toolbar/ScriptButton;-><init>()V

    return-object p0
.end method

.method public createButton(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/commerce/jsinterface/toolbar/ScriptButton;

    invoke-direct {p0}, Lcom/apple/android/music/commerce/jsinterface/toolbar/ScriptButton;-><init>()V

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/toolbar/ScriptButton;->setTitle(Ljava/lang/String;)V

    return-object p0
.end method

.method public createCarrierBundleSubscriptionStatusRequest(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "key_string_callback"

    .line 2
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    .line 3
    const-string v0, "true"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const-string v0, "key_isdeeplink"

    invoke-virtual {p1, v0, p2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const/16 p2, 0x9

    .line 4
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    return-void
.end method

.method public createCarrierBundleSubscriptionStatusRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 8
    const-string v0, "key_string_callback"

    .line 9
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    .line 10
    const-string v0, "true"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    const-string v1, "key_isdeeplink"

    invoke-virtual {p1, v1, p2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 11
    invoke-virtual {p3, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    const-string p3, "key_isinternallink"

    invoke-virtual {p1, p3, p2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const/16 p2, 0x9

    .line 12
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    return-void
.end method

.method public createDialog()V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    const/4 v0, 0x6

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    return-void
.end method

.method public createDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 3
    const-string v1, "key_message"

    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    const-string p2, "key_title"

    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    const-string p1, "key_positivebuttontitle"

    invoke-virtual {v0, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    const-string p1, "key_positivebuttoncallback"

    invoke-virtual {v0, p1, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x4

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    return-void
.end method

.method public createDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 8
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 9
    const-string v1, "key_message"

    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    const-string p2, "key_title"

    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    const-string p1, "key_positivebuttontitle"

    invoke-virtual {v0, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    const-string p1, "key_positivebuttoncallback"

    invoke-virtual {v0, p1, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    const-string p1, "key_negativebuttontitle"

    invoke-virtual {v0, p1, p5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    const-string p1, "key_negativebuttoncallback"

    invoke-virtual {v0, p1, p6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x4

    .line 15
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    return-void
.end method

.method public createDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 16
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 17
    const-string v1, "key_message"

    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    const-string p2, "key_title"

    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    const-string p1, "key_positivebuttontitle"

    invoke-virtual {v0, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    const-string p1, "key_positivebuttoncallback"

    invoke-virtual {v0, p1, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    const-string p1, "key_negativebuttontitle"

    invoke-virtual {v0, p1, p5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    const-string p1, "key_negativebuttoncallback"

    invoke-virtual {v0, p1, p6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    const-string p1, "key_neutralbuttontitle"

    invoke-virtual {v0, p1, p7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    const-string p1, "key_neutralbuttoncallback"

    invoke-virtual {v0, p1, p8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x4

    .line 25
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    return-void
.end method

.method public createNavigationButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "key_button_label"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "key_button_actiononclick"

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "key_button_position"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    invoke-interface {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->handleMessageInMainThread(ILandroid/os/Bundle;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public createSubscriptionStatusRequest(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->createSubscriptionStatusRequest(Ljava/lang/String;Z)V

    return-void
.end method

.method public createSubscriptionStatusRequest(Ljava/lang/String;Z)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 3
    const-string v1, "key_string_callback"

    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    const-string p1, "key_forcecheck_subscriptionstatus"

    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const/16 p1, 0x8

    .line 5
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    return-void
.end method

.method public createSystemButton(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/commerce/jsinterface/toolbar/ScriptButton;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/commerce/jsinterface/toolbar/ScriptButton;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public createTextField(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    return-void
.end method

.method public createTracklist(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    return-void
.end method

.method public disableNavigationButton(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    return-void
.end method

.method public dismiss(Ljava/lang/Object;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->closePage(Ljava/lang/String;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public dismissCurrentPage()V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->closePage(Ljava/lang/String;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public dismissSheet()V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->closePage(Ljava/lang/String;)V

    return-void
.end method

.method public dismissSheet(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->closePage(Ljava/lang/String;)V

    return-void
.end method

.method public dismissSheetWithAction(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "key_contextstring"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "key_close_action_type"

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "key_close_action_details"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public getAccountCreationSecureContext()Lcom/apple/android/music/commerce/jsinterface/helper/FairPlayContext;
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->fairplayContext:Lcom/apple/android/music/commerce/jsinterface/helper/FairPlayContext;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/helper/FairPlayContext;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/commerce/jsinterface/helper/FairPlayContext;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->fairplayContext:Lcom/apple/android/music/commerce/jsinterface/helper/FairPlayContext;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->fairplayContext:Lcom/apple/android/music/commerce/jsinterface/helper/FairPlayContext;

    .line 13
    .line 14
    return-object p0
.end method

.method public getAppData()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfoString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getApplicationIdentifier()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->getAppContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getApplicationVersion()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->l()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    const-string p0, "7.0.3"

    .line 9
    .line 10
    return-object p0
.end method

.method public getBag()V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    return-void
.end method

.method public getBagValue([Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 5
    .line 6
    if-eqz v1, :cond_2

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 12
    .line 13
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;[Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    instance-of p1, p0, Ljava/util/Map;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    new-instance p1, Lorg/json/JSONObject;

    .line 22
    .line 23
    check-cast p0, Ljava/util/Map;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    instance-of p1, p0, Ljava/util/Collection;

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    new-instance p1, Lorg/json/JSONArray;

    .line 38
    .line 39
    check-cast p0, Ljava/util/Collection;

    .line 40
    .line 41
    invoke-direct {p1, p0}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_1
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0}, Lcom/apple/android/music/storeapi/model/BagConfigKt;->replaceCookie(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_2
    return-object v0
.end method

.method public getBaseURL()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->baseURL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getBillingSource()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->getAppContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const-string p0, "GooglePlay"

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const-string p0, "Apple"

    .line 17
    .line 18
    return-object p0
.end method

.method public getHttpHeaders()Ljava/lang/String;
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getHeadersMap()Ljava/util/Map;

    move-result-object p0

    .line 2
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getHttpHeaders(Ljava/lang/String;)Ljava/lang/String;
    .locals 4
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getHeadersMap()Ljava/util/Map;

    move-result-object p0

    .line 4
    invoke-static {}, LJ3/F;->b()J

    move-result-wide v0

    .line 5
    invoke-static {}, LD1/v;->e()Llb/b;

    move-result-object v2

    invoke-virtual {v2}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    move-result-object v2

    const/4 v3, 0x0

    .line 6
    invoke-interface {v2, p1, v0, v1, v3}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->getCookieForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/lang/String;

    move-result-object p1

    .line 7
    const-string v0, "Cookie"

    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1, p0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getLocalStorage()Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->localStorage:Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->getAppContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;->newInstance(Landroid/content/Context;)Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->localStorage:Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->localStorage:Lcom/apple/android/music/commerce/jsinterface/app/LocalStorage;

    .line 22
    .line 23
    return-object p0
.end method

.method public getMachineGUID()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getMachineSerialNumber()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    sget-object p0, Landroid/os/Build;->SERIAL:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getNavigationBar()Ljava/lang/Object;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getPrimaryAccount()Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->primaryAccount:Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->getAppContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->primaryAccount:Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;

    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->primaryAccount:Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;

    .line 19
    .line 20
    return-object p0
.end method

.method public getProtocolString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->protocolString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRawSubscriptionOffers()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->subscriptionOffers:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getStoreFront()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/b;->k()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getStorePlatformData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "key_id"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "key_string_callback"

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/16 p1, 0x11

    .line 17
    .line 18
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public getStringForSystemButton(Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$Buttons;->getByName(Ljava/lang/String;)Lcom/apple/android/music/commerce/jsinterface/ITunes$Buttons;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes$Buttons;->getLabel()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getSubscriptionOffers()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->subscriptionOffers:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSubscriptionStatusCoordinator()Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator;
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->subscriptionStatusCoordinator:Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->subscriptionStatusCoordinator:Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->subscriptionStatusCoordinator:Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator;

    .line 13
    .line 14
    return-object p0
.end method

.method public getTelephony()Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->telephony:Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->getAppContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;->newInstance(Landroid/content/Context;)Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->telephony:Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->telephony:Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;

    .line 22
    .line 23
    return-object p0
.end method

.method public getUserAppleID()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getPrimaryAccount()Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;->getAppleId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getUserDSID()Ljava/lang/String;
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userDsId:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userDsId:Ljava/lang/String;

    .line 32
    .line 33
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userDsId:Ljava/lang/String;

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_1
    const-string p0, "0"

    .line 37
    .line 38
    return-object p0
.end method

.method public getUserFullName()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getPrimaryAccount()Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/jsinterface/account/PrimaryAccount;->getUserName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getViewController()Ljava/lang/Object;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public init()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfoString:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method

.method public isExplicitAllowed()Z
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-static {}, Lja/U;->c()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public isTablet()Z
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->getAppContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public launchNativeBuyFlow(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/16 p1, 0x16

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public log(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    return-void
.end method

.method public loggingEnabled()Z
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public makeHttpRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 2
    const-string v1, "key_method"

    invoke-virtual {v0, v1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    const-string p3, "key_data"

    invoke-virtual {v0, p3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    const-string p2, "key_url"

    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    const-string p1, "key_string_callback"

    invoke-virtual {v0, p1, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/16 p1, 0xf

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    return-void
.end method

.method public makeHttpRequest(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 7
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 8
    const-string v1, "key_method"

    invoke-virtual {v0, v1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    const-string p3, "key_post_method_type"

    invoke-virtual {v0, p3, p4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    const-string p3, "key_data"

    invoke-virtual {v0, p3, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    const-string p2, "key_url"

    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    const-string p1, "key_string_callback"

    invoke-virtual {v0, p1, p5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/16 p1, 0xf

    .line 13
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    return-void
.end method

.method public notifySMSCodeRequested()V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onLoaded(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    return-void
.end method

.method public openExternalURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    new-instance p0, LG7/a;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, p1, p2, p3, v0}, LG7/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->b(LG7/a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public openURL(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->toString()Ljava/lang/String;

    .line 2
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 3
    const-string v1, "key_externalurl"

    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x7

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    return-void
.end method

.method public openURL(Ljava/lang/String;Z)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 5
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    new-instance p0, LG7/a;

    xor-int/lit8 p2, p2, 0x1

    invoke-direct {p0, p1, p2}, LG7/a;-><init>(Ljava/lang/String;Z)V

    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->b(LG7/a;)V

    return-void
.end method

.method public processXML(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->protocolString:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public recordMetricEvent(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "key_json_string_metric_event"

    .line 2
    .line 3
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x15

    .line 8
    .line 9
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public removeEventListener(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    return-void
.end method

.method public removeNavigationButton(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "key_button_position"

    .line 2
    .line 3
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-interface {p0, v0, p1}, Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;->handleMessageInMainThread(ILandroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setAgeVerificationExpirationDate(JLjava/lang/String;)V
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance p1, Lcom/apple/android/music/commerce/events/ExplicitTimeStampUpdatedEvent;

    .line 6
    .line 7
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setAllowExplicit(Z)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    invoke-static {p1}, Lja/L0;->g(Z)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    new-instance v0, Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-boolean p1, v0, Lcom/apple/android/music/commerce/events/ExplicitSettingsUpdateEvent;->a:Z

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setBag(Lcom/apple/android/music/storeapi/model/Bag;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->bag:Lcom/apple/android/music/storeapi/model/Bag;

    .line 2
    .line 3
    return-void
.end method

.method public setCurrentTab(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->setCurrentTab(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setOriginalUrl(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->setOriginalUrl(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setPageReady()V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setPageTitle(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "key_page_title"

    .line 2
    .line 3
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x13

    .line 8
    .line 9
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessageInMainThread(ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public setReason(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->setReason(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setStoreLocString(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->setLoc(Ljava/util/Map;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setStorePlatformData(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->userInfo:Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$UserInfo;->setStorePlatformData(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setSubscriptionOffers(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->subscriptionOffers:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUserSelectedPhoneNumber(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getTelephony()Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/jsinterface/helper/Telephony;->setPhoneNumber(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public signOut()V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const/16 v0, 0x12

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public sonosIntentError(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "key_string_callback"

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "key_errormessage"

    .line 13
    .line 14
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p1, "key_status"

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const/16 p1, 0xe

    .line 24
    .line 25
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public sonosIntentResponse(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "key_string_callback"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "key_errormessage"

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p1, "key_status"

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const/16 p1, 0xe

    .line 24
    .line 25
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public systemVersion()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    sget-object p0, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string p0, "iTunes"

    .line 2
    .line 3
    return-object p0
.end method

.method public toolbarItems()Ljava/lang/Object;
    .locals 0
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public updateLastKnownCarrierBundleStatus(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    const-string v0, "key_carrierbundlestatus"

    .line 2
    .line 3
    invoke-static {v0, p1}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0xc

    .line 8
    .line 9
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->postMessage(ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public updateStoreEventsListener(Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes;->storeEventsListener:Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;

    .line 2
    .line 3
    return-void
.end method

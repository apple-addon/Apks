.class public final Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7$Companion;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# annotations
.annotation runtime Lac/I;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J6\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\u0008\u00030\u001b2\n\u0010\u001c\u001a\u0006\u0012\u0002\u0008\u00030\u001b2\n\u0010\u001d\u001a\u0006\u0012\u0002\u0008\u00030\u001bH\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J0\u0010 \u001a\u0004\u0018\u00010\u00172\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010%H\u0096\u0002\u00a2\u0006\u0002\u0010&R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u000cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000fR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\nR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\nR\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\n\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7$Companion;",
        "Ljava/lang/reflect/InvocationHandler;",
        "()V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "iapPurchaseDetailsMap",
        "",
        "Lorg/json/JSONObject;",
        "getIapPurchaseDetailsMap",
        "()Ljava/util/Map;",
        "instance",
        "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;",
        "isServiceConnected",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "()Ljava/util/concurrent/atomic/AtomicBoolean;",
        "productDetailsMap",
        "getProductDetailsMap",
        "purchaseTokenToOrderIdMap",
        "getPurchaseTokenToOrderIdMap",
        "subsPurchaseDetailsMap",
        "getSubsPurchaseDetailsMap",
        "createBillingClient",
        "",
        "context",
        "Landroid/content/Context;",
        "billingClientClazz",
        "Ljava/lang/Class;",
        "billingClientBuilderClazz",
        "purchasesUpdatedListenerClazz",
        "createInstance",
        "getOrCreateInstance",
        "invoke",
        "proxy",
        "m",
        "Ljava/lang/reflect/Method;",
        "args",
        "",
        "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;",
        "facebook-core_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7$Companion;-><init>()V

    return-void
.end method

.method private final createBillingClient(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v1, v0, [Ljava/lang/Class;

    .line 3
    .line 4
    const-class v2, Landroid/content/Context;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput-object v2, v1, v3

    .line 8
    .line 9
    const-string v2, "newBuilder"

    .line 10
    .line 11
    invoke-static {p2, v2, v1}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "setListener"

    .line 16
    .line 17
    new-array v4, v0, [Ljava/lang/Class;

    .line 18
    .line 19
    aput-object p4, v4, v3

    .line 20
    .line 21
    invoke-static {p3, v2, v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-array v4, v3, [Ljava/lang/Class;

    .line 26
    .line 27
    const-string v5, "enablePendingPurchases"

    .line 28
    .line 29
    invoke-static {p3, v5, v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    const-string v5, "build"

    .line 34
    .line 35
    new-array v6, v3, [Ljava/lang/Class;

    .line 36
    .line 37
    invoke-static {p3, v5, v6}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    const/4 v6, 0x0

    .line 42
    if-eqz v5, :cond_2

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    if-nez v4, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    new-array v7, v0, [Ljava/lang/Object;

    .line 52
    .line 53
    aput-object p1, v7, v3

    .line 54
    .line 55
    invoke-static {p2, v1, v6, v7}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    new-array v1, v0, [Ljava/lang/Class;

    .line 64
    .line 65
    aput-object p4, v1, v3

    .line 66
    .line 67
    invoke-static {p2, v1, p0}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    new-array p4, v0, [Ljava/lang/Object;

    .line 72
    .line 73
    aput-object p2, p4, v3

    .line 74
    .line 75
    invoke-static {p3, v2, p1, p4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-nez p1, :cond_1

    .line 80
    .line 81
    return-object v6

    .line 82
    :cond_1
    new-array p2, v3, [Ljava/lang/Object;

    .line 83
    .line 84
    invoke-static {p3, v4, p1, p2}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-array p2, v3, [Ljava/lang/Object;

    .line 89
    .line 90
    invoke-static {p3, v5, p1, p2}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1

    .line 95
    :cond_2
    :goto_0
    return-object v6
.end method

.method private final createInstance(Landroid/content/Context;)Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;
    .locals 49

    .line 1
    const-string v3, "com.android.billingclient.api.BillingClient"

    .line 2
    .line 3
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    const-string v3, "com.android.billingclient.api.Purchase"

    .line 8
    .line 9
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v7

    .line 13
    const-string v3, "com.android.billingclient.api.ProductDetails"

    .line 14
    .line 15
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    const-string v3, "com.android.billingclient.api.PurchaseHistoryRecord"

    .line 20
    .line 21
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v9

    .line 25
    const-string v3, "com.android.billingclient.api.QueryProductDetailsParams$Product"

    .line 26
    .line 27
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    const-string v3, "com.android.billingclient.api.BillingResult"

    .line 32
    .line 33
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object v11

    .line 37
    const-string v3, "com.android.billingclient.api.QueryProductDetailsParams"

    .line 38
    .line 39
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v12

    .line 43
    const-string v3, "com.android.billingclient.api.QueryPurchaseHistoryParams"

    .line 44
    .line 45
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object v13

    .line 49
    const-string v3, "com.android.billingclient.api.QueryPurchasesParams"

    .line 50
    .line 51
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object v14

    .line 55
    const-string v3, "com.android.billingclient.api.QueryProductDetailsParams$Builder"

    .line 56
    .line 57
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    move-result-object v15

    .line 61
    const-string v3, "com.android.billingclient.api.QueryPurchaseHistoryParams$Builder"

    .line 62
    .line 63
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    const-string v4, "com.android.billingclient.api.QueryPurchasesParams$Builder"

    .line 68
    .line 69
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    const-string v4, "com.android.billingclient.api.QueryProductDetailsParams$Product$Builder"

    .line 74
    .line 75
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    const-string v16, "com.android.billingclient.api.BillingClient$Builder"

    .line 80
    .line 81
    invoke-static/range {v16 .. v16}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string v16, "com.android.billingclient.api.PurchasesUpdatedListener"

    .line 86
    .line 87
    invoke-static/range {v16 .. v16}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const-string v16, "com.android.billingclient.api.BillingClientStateListener"

    .line 92
    .line 93
    invoke-static/range {v16 .. v16}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    move-result-object v19

    .line 97
    const-string v16, "com.android.billingclient.api.ProductDetailsResponseListener"

    .line 98
    .line 99
    invoke-static/range {v16 .. v16}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    move-result-object v20

    .line 103
    const-string v16, "com.android.billingclient.api.PurchasesResponseListener"

    .line 104
    .line 105
    invoke-static/range {v16 .. v16}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    move-result-object v21

    .line 109
    const-string v16, "com.android.billingclient.api.PurchaseHistoryResponseListener"

    .line 110
    .line 111
    invoke-static/range {v16 .. v16}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    move-result-object v22

    .line 115
    const-string v0, "Failed to create Google Play billing library wrapper for in-app purchase auto-logging"

    .line 116
    .line 117
    const/16 v23, 0x0

    .line 118
    .line 119
    if-eqz v6, :cond_0

    .line 120
    .line 121
    if-eqz v7, :cond_0

    .line 122
    .line 123
    if-eqz v8, :cond_0

    .line 124
    .line 125
    if-eqz v9, :cond_0

    .line 126
    .line 127
    if-eqz v10, :cond_0

    .line 128
    .line 129
    if-eqz v11, :cond_0

    .line 130
    .line 131
    if-eqz v12, :cond_0

    .line 132
    .line 133
    if-eqz v13, :cond_0

    .line 134
    .line 135
    if-eqz v14, :cond_0

    .line 136
    .line 137
    if-eqz v15, :cond_0

    .line 138
    .line 139
    if-eqz v3, :cond_0

    .line 140
    .line 141
    if-eqz v5, :cond_0

    .line 142
    .line 143
    if-eqz v4, :cond_0

    .line 144
    .line 145
    if-eqz v1, :cond_0

    .line 146
    .line 147
    if-eqz v2, :cond_0

    .line 148
    .line 149
    if-eqz v19, :cond_0

    .line 150
    .line 151
    if-eqz v20, :cond_0

    .line 152
    .line 153
    if-eqz v21, :cond_0

    .line 154
    .line 155
    if-nez v22, :cond_1

    .line 156
    .line 157
    :cond_0
    move-object v1, v0

    .line 158
    goto/16 :goto_1

    .line 159
    .line 160
    :cond_1
    move-object/from16 v24, v0

    .line 161
    .line 162
    const-string v0, "queryPurchasesAsync"

    .line 163
    .line 164
    move-object/from16 v25, v1

    .line 165
    .line 166
    move-object/from16 v26, v2

    .line 167
    .line 168
    const/4 v1, 0x2

    .line 169
    new-array v2, v1, [Ljava/lang/Class;

    .line 170
    .line 171
    const/4 v1, 0x0

    .line 172
    aput-object v14, v2, v1

    .line 173
    .line 174
    const/4 v1, 0x1

    .line 175
    aput-object v21, v2, v1

    .line 176
    .line 177
    invoke-static {v6, v0, v2}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    const/4 v2, 0x0

    .line 182
    new-array v1, v2, [Ljava/lang/Class;

    .line 183
    .line 184
    move-object/from16 v27, v0

    .line 185
    .line 186
    const-string v0, "newBuilder"

    .line 187
    .line 188
    invoke-static {v14, v0, v1}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    move-object/from16 v18, v14

    .line 193
    .line 194
    new-array v14, v2, [Ljava/lang/Class;

    .line 195
    .line 196
    const-string v2, "build"

    .line 197
    .line 198
    invoke-static {v5, v2, v14}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 199
    .line 200
    .line 201
    move-result-object v29

    .line 202
    const-class v14, Ljava/lang/String;

    .line 203
    .line 204
    move-object/from16 v30, v1

    .line 205
    .line 206
    move-object/from16 v17, v11

    .line 207
    .line 208
    const/4 v1, 0x1

    .line 209
    new-array v11, v1, [Ljava/lang/Class;

    .line 210
    .line 211
    const/4 v1, 0x0

    .line 212
    aput-object v14, v11, v1

    .line 213
    .line 214
    move-object/from16 v28, v8

    .line 215
    .line 216
    const-string v8, "setProductType"

    .line 217
    .line 218
    invoke-static {v5, v8, v11}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 219
    .line 220
    .line 221
    move-result-object v32

    .line 222
    new-array v11, v1, [Ljava/lang/Class;

    .line 223
    .line 224
    const-string v1, "getOriginalJson"

    .line 225
    .line 226
    invoke-static {v7, v1, v11}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 227
    .line 228
    .line 229
    move-result-object v34

    .line 230
    const-string v11, "queryPurchaseHistoryAsync"

    .line 231
    .line 232
    move-object/from16 v35, v5

    .line 233
    .line 234
    move-object/from16 v36, v7

    .line 235
    .line 236
    const/4 v5, 0x2

    .line 237
    new-array v7, v5, [Ljava/lang/Class;

    .line 238
    .line 239
    const/4 v5, 0x0

    .line 240
    aput-object v13, v7, v5

    .line 241
    .line 242
    const/4 v5, 0x1

    .line 243
    aput-object v22, v7, v5

    .line 244
    .line 245
    invoke-static {v6, v11, v7}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 246
    .line 247
    .line 248
    move-result-object v31

    .line 249
    const/4 v7, 0x0

    .line 250
    new-array v11, v7, [Ljava/lang/Class;

    .line 251
    .line 252
    invoke-static {v13, v0, v11}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 253
    .line 254
    .line 255
    move-result-object v33

    .line 256
    new-array v11, v7, [Ljava/lang/Class;

    .line 257
    .line 258
    invoke-static {v3, v2, v11}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 259
    .line 260
    .line 261
    move-result-object v37

    .line 262
    new-array v11, v5, [Ljava/lang/Class;

    .line 263
    .line 264
    aput-object v14, v11, v7

    .line 265
    .line 266
    invoke-static {v3, v8, v11}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 267
    .line 268
    .line 269
    move-result-object v38

    .line 270
    new-array v11, v7, [Ljava/lang/Class;

    .line 271
    .line 272
    invoke-static {v9, v1, v11}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    const-string v11, "queryProductDetailsAsync"

    .line 277
    .line 278
    const/4 v5, 0x2

    .line 279
    new-array v5, v5, [Ljava/lang/Class;

    .line 280
    .line 281
    aput-object v12, v5, v7

    .line 282
    .line 283
    const/4 v7, 0x1

    .line 284
    aput-object v20, v5, v7

    .line 285
    .line 286
    invoke-static {v6, v11, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 287
    .line 288
    .line 289
    move-result-object v39

    .line 290
    const/4 v5, 0x0

    .line 291
    new-array v11, v5, [Ljava/lang/Class;

    .line 292
    .line 293
    invoke-static {v12, v0, v11}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 294
    .line 295
    .line 296
    move-result-object v40

    .line 297
    new-array v11, v5, [Ljava/lang/Class;

    .line 298
    .line 299
    invoke-static {v15, v2, v11}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 300
    .line 301
    .line 302
    move-result-object v41

    .line 303
    new-array v11, v7, [Ljava/lang/Class;

    .line 304
    .line 305
    const-class v16, Ljava/util/List;

    .line 306
    .line 307
    aput-object v16, v11, v5

    .line 308
    .line 309
    const-string v7, "setProductList"

    .line 310
    .line 311
    invoke-static {v15, v7, v11}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 312
    .line 313
    .line 314
    move-result-object v42

    .line 315
    new-array v7, v5, [Ljava/lang/Class;

    .line 316
    .line 317
    invoke-static {v10, v0, v7}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    new-array v7, v5, [Ljava/lang/Class;

    .line 322
    .line 323
    invoke-static {v4, v2, v7}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    const-string v7, "setProductId"

    .line 328
    .line 329
    move-object/from16 v16, v3

    .line 330
    .line 331
    const/4 v11, 0x1

    .line 332
    new-array v3, v11, [Ljava/lang/Class;

    .line 333
    .line 334
    aput-object v14, v3, v5

    .line 335
    .line 336
    invoke-static {v4, v7, v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    new-array v7, v11, [Ljava/lang/Class;

    .line 341
    .line 342
    aput-object v14, v7, v5

    .line 343
    .line 344
    invoke-static {v4, v8, v7}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 345
    .line 346
    .line 347
    move-result-object v43

    .line 348
    const-string v7, "toString"

    .line 349
    .line 350
    new-array v8, v5, [Ljava/lang/Class;

    .line 351
    .line 352
    move-object/from16 v14, v28

    .line 353
    .line 354
    invoke-static {v14, v7, v8}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 355
    .line 356
    .line 357
    move-result-object v45

    .line 358
    const-string v7, "startConnection"

    .line 359
    .line 360
    new-array v8, v11, [Ljava/lang/Class;

    .line 361
    .line 362
    aput-object v19, v8, v5

    .line 363
    .line 364
    invoke-static {v6, v7, v8}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 365
    .line 366
    .line 367
    move-result-object v46

    .line 368
    const-string v7, "getResponseCode"

    .line 369
    .line 370
    new-array v5, v5, [Ljava/lang/Class;

    .line 371
    .line 372
    move-object/from16 v11, v17

    .line 373
    .line 374
    invoke-static {v11, v7, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 375
    .line 376
    .line 377
    move-result-object v47

    .line 378
    if-eqz v27, :cond_4

    .line 379
    .line 380
    if-eqz v30, :cond_4

    .line 381
    .line 382
    if-eqz v29, :cond_4

    .line 383
    .line 384
    if-eqz v32, :cond_4

    .line 385
    .line 386
    if-eqz v34, :cond_4

    .line 387
    .line 388
    if-eqz v31, :cond_4

    .line 389
    .line 390
    if-eqz v33, :cond_4

    .line 391
    .line 392
    if-eqz v37, :cond_4

    .line 393
    .line 394
    if-eqz v38, :cond_4

    .line 395
    .line 396
    if-eqz v1, :cond_4

    .line 397
    .line 398
    if-eqz v39, :cond_4

    .line 399
    .line 400
    if-eqz v40, :cond_4

    .line 401
    .line 402
    if-eqz v41, :cond_4

    .line 403
    .line 404
    if-eqz v42, :cond_4

    .line 405
    .line 406
    if-eqz v0, :cond_4

    .line 407
    .line 408
    if-eqz v2, :cond_4

    .line 409
    .line 410
    if-eqz v3, :cond_4

    .line 411
    .line 412
    if-eqz v43, :cond_4

    .line 413
    .line 414
    if-eqz v45, :cond_4

    .line 415
    .line 416
    if-eqz v46, :cond_4

    .line 417
    .line 418
    if-nez v47, :cond_2

    .line 419
    .line 420
    goto/16 :goto_0

    .line 421
    .line 422
    :cond_2
    move-object/from16 v8, p0

    .line 423
    .line 424
    move-object/from16 v5, p1

    .line 425
    .line 426
    move-object/from16 v17, v4

    .line 427
    .line 428
    move-object/from16 v7, v25

    .line 429
    .line 430
    move-object/from16 v4, v26

    .line 431
    .line 432
    invoke-direct {v8, v5, v6, v7, v4}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7$Companion;->createBillingClient(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    if-nez v5, :cond_3

    .line 437
    .line 438
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$getTAG$cp()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    const-string v1, "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging"

    .line 443
    .line 444
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 445
    .line 446
    .line 447
    return-object v23

    .line 448
    :cond_3
    new-instance v48, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;

    .line 449
    .line 450
    move-object/from16 v23, v17

    .line 451
    .line 452
    move-object/from16 v4, v48

    .line 453
    .line 454
    const/16 v44, 0x0

    .line 455
    .line 456
    move-object/from16 v17, v35

    .line 457
    .line 458
    move-object/from16 v7, v36

    .line 459
    .line 460
    move-object v8, v14

    .line 461
    move-object/from16 v14, v18

    .line 462
    .line 463
    move-object/from16 v18, v23

    .line 464
    .line 465
    move-object/from16 v23, v27

    .line 466
    .line 467
    move-object/from16 v24, v30

    .line 468
    .line 469
    move-object/from16 v25, v29

    .line 470
    .line 471
    move-object/from16 v26, v32

    .line 472
    .line 473
    move-object/from16 v27, v34

    .line 474
    .line 475
    move-object/from16 v28, v31

    .line 476
    .line 477
    move-object/from16 v29, v33

    .line 478
    .line 479
    move-object/from16 v30, v37

    .line 480
    .line 481
    move-object/from16 v31, v38

    .line 482
    .line 483
    move-object/from16 v32, v1

    .line 484
    .line 485
    move-object/from16 v33, v39

    .line 486
    .line 487
    move-object/from16 v34, v40

    .line 488
    .line 489
    move-object/from16 v35, v41

    .line 490
    .line 491
    move-object/from16 v36, v42

    .line 492
    .line 493
    move-object/from16 v37, v0

    .line 494
    .line 495
    move-object/from16 v38, v2

    .line 496
    .line 497
    move-object/from16 v39, v3

    .line 498
    .line 499
    move-object/from16 v40, v43

    .line 500
    .line 501
    move-object/from16 v41, v45

    .line 502
    .line 503
    move-object/from16 v42, v46

    .line 504
    .line 505
    move-object/from16 v43, v47

    .line 506
    .line 507
    invoke-direct/range {v4 .. v44}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lzc/w;)V

    .line 508
    .line 509
    .line 510
    invoke-static/range {v48 .. v48}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$setInstance$cp(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;)V

    .line 511
    .line 512
    .line 513
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$getInstance$cp()Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    return-object v0

    .line 518
    :cond_4
    :goto_0
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$getTAG$cp()Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    move-object/from16 v1, v24

    .line 523
    .line 524
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 525
    .line 526
    .line 527
    return-object v23

    .line 528
    :goto_1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$getTAG$cp()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 533
    .line 534
    .line 535
    return-object v23
.end method


# virtual methods
.method public final getIapPurchaseDetailsMap()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$getIapPurchaseDetailsMap$cp()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final declared-synchronized getOrCreateInstance(Landroid/content/Context;)Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "context"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$getInstance$cp()Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7$Companion;->createInstance(Landroid/content/Context;)Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;

    .line 14
    .line 15
    .line 16
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit p0

    .line 21
    return-object v0

    .line 22
    :goto_1
    monitor-exit p0

    .line 23
    throw p1
.end method

.method public final getProductDetailsMap()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$getProductDetailsMap$cp()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final getPurchaseTokenToOrderIdMap()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$getPurchaseTokenToOrderIdMap$cp()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final getSubsPurchaseDetailsMap()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$getSubsPurchaseDetailsMap$cp()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/reflect/Method;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # [Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    const-string p3, "proxy"

    invoke-static {p1, p3}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "m"

    invoke-static {p2, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final isServiceConnected()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV5V7;->access$isServiceConnected$cp()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

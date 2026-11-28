.class public final Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0008\u0019\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008F\u0010GJ\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006JU\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0008\u001a\u0006\u0012\u0002\u0008\u00030\u00072\n\u0010\t\u001a\u0006\u0012\u0002\u0008\u00030\u00072\n\u0010\n\u001a\u0006\u0012\u0002\u0008\u00030\u00072\n\u0010\u000b\u001a\u0006\u0012\u0002\u0008\u00030\u00072\n\u0010\u000c\u001a\u0006\u0012\u0002\u0008\u00030\u0007H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u0006J2\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010H\u0096\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u0017\u0010!\u001a\u00020 8\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008!\u0010#R<\u0010(\u001a\u001c\u0012\u0004\u0012\u00020%\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\'0&\u0012\u0004\u0012\u00020\u0012\u0018\u00010$8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008(\u0010)\u001a\u0004\u0008*\u0010+\"\u0004\u0008,\u0010-R#\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\'0.8\u0006\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103R#\u00104\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\'0.8\u0006\u00a2\u0006\u000c\n\u0004\u00084\u00101\u001a\u0004\u00085\u00103R#\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\'0.8\u0006\u00a2\u0006\u000c\n\u0004\u00086\u00101\u001a\u0004\u00087\u00103R\u0014\u00108\u001a\u00020%8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0014\u0010:\u001a\u00020/8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0014\u0010<\u001a\u00020/8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008<\u0010;R\u0014\u0010=\u001a\u00020/8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008=\u0010;R\u001c\u0010?\u001a\n >*\u0004\u0018\u00010/0/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010;R\u0014\u0010@\u001a\u00020/8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008@\u0010;R\u0014\u0010A\u001a\u00020/8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008A\u0010;R\u0018\u0010B\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0014\u0010D\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010E\u00a8\u0006H"
    }
    d2 = {
        "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;",
        "Ljava/lang/reflect/InvocationHandler;",
        "Landroid/content/Context;",
        "context",
        "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;",
        "createInstance",
        "(Landroid/content/Context;)Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;",
        "Ljava/lang/Class;",
        "billingClientClazz",
        "billingClientBuilderClazz",
        "purchasesUpdatedListenerClazz",
        "pendingPurchasesParamsClazz",
        "pendingPurchasesParamsBuilderClazz",
        "",
        "createBillingClient",
        "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;",
        "",
        "args",
        "Lac/T0;",
        "handlePurchasesUpdated",
        "([Ljava/lang/Object;)V",
        "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;",
        "result",
        "publishQueryResult$facebook_core_release",
        "(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;)V",
        "publishQueryResult",
        "getOrCreateInstance",
        "proxy",
        "Ljava/lang/reflect/Method;",
        "method",
        "invoke",
        "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "isServiceConnected",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "()Ljava/util/concurrent/atomic/AtomicBoolean;",
        "Lkotlin/Function2;",
        "",
        "",
        "Lorg/json/JSONObject;",
        "purchasesUpdatedHandler",
        "Lyc/p;",
        "getPurchasesUpdatedHandler$facebook_core_release",
        "()Lyc/p;",
        "setPurchasesUpdatedHandler$facebook_core_release",
        "(Lyc/p;)V",
        "",
        "",
        "iapPurchaseDetailsMap",
        "Ljava/util/Map;",
        "getIapPurchaseDetailsMap",
        "()Ljava/util/Map;",
        "subsPurchaseDetailsMap",
        "getSubsPurchaseDetailsMap",
        "productDetailsMap",
        "getProductDetailsMap",
        "BILLING_RESPONSE_OK",
        "I",
        "METHOD_GET_PRODUCT_DETAILS_LIST",
        "Ljava/lang/String;",
        "PRODUCT_DETAILS_JSON_PREFIX",
        "PRODUCT_DETAILS_JSON_SUFFIX",
        "kotlin.jvm.PlatformType",
        "TAG",
        "WRAPPER_BUILD_ERROR",
        "WRAPPER_CREATION_ERROR",
        "instance",
        "Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;",
        "lock",
        "Ljava/lang/Object;",
        "<init>",
        "()V",
        "facebook-core_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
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
    invoke-direct {p0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;-><init>()V

    return-void
.end method

.method private final createBillingClient(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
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
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    move-object/from16 v3, p6

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    new-array v5, v4, [Ljava/lang/Class;

    .line 11
    .line 12
    const-class v6, Landroid/content/Context;

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    aput-object v6, v5, v7

    .line 16
    .line 17
    const-string v6, "newBuilder"

    .line 18
    .line 19
    invoke-static {v0, v6, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    const-string v8, "setListener"

    .line 24
    .line 25
    new-array v9, v4, [Ljava/lang/Class;

    .line 26
    .line 27
    aput-object p4, v9, v7

    .line 28
    .line 29
    invoke-static {v1, v8, v9}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    const-string v9, "enablePendingPurchases"

    .line 34
    .line 35
    new-array v10, v4, [Ljava/lang/Class;

    .line 36
    .line 37
    aput-object v2, v10, v7

    .line 38
    .line 39
    invoke-static {v1, v9, v10}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    new-array v10, v7, [Ljava/lang/Class;

    .line 44
    .line 45
    const-string v11, "build"

    .line 46
    .line 47
    invoke-static {v1, v11, v10}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    new-array v12, v7, [Ljava/lang/Class;

    .line 52
    .line 53
    invoke-static {v2, v6, v12}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    const-string v12, "enableOneTimeProducts"

    .line 58
    .line 59
    new-array v13, v7, [Ljava/lang/Class;

    .line 60
    .line 61
    invoke-static {v3, v12, v13}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 62
    .line 63
    .line 64
    move-result-object v12

    .line 65
    new-array v13, v7, [Ljava/lang/Class;

    .line 66
    .line 67
    invoke-static {v3, v11, v13}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 68
    .line 69
    .line 70
    move-result-object v11

    .line 71
    const/4 v13, 0x0

    .line 72
    if-eqz v5, :cond_0

    .line 73
    .line 74
    if-eqz v8, :cond_0

    .line 75
    .line 76
    if-eqz v9, :cond_0

    .line 77
    .line 78
    if-eqz v10, :cond_0

    .line 79
    .line 80
    if-eqz v6, :cond_0

    .line 81
    .line 82
    if-eqz v12, :cond_0

    .line 83
    .line 84
    if-nez v11, :cond_1

    .line 85
    .line 86
    :cond_0
    move-object/from16 v15, p0

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    new-array v14, v4, [Ljava/lang/Object;

    .line 90
    .line 91
    aput-object p1, v14, v7

    .line 92
    .line 93
    invoke-static {v0, v5, v13, v14}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-nez v0, :cond_2

    .line 98
    .line 99
    return-object v13

    .line 100
    :cond_2
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    new-array v14, v4, [Ljava/lang/Class;

    .line 105
    .line 106
    aput-object p4, v14, v7

    .line 107
    .line 108
    move-object/from16 v15, p0

    .line 109
    .line 110
    invoke-static {v5, v14, v15}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    new-array v14, v4, [Ljava/lang/Object;

    .line 115
    .line 116
    aput-object v5, v14, v7

    .line 117
    .line 118
    invoke-static {v1, v8, v0, v14}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-nez v0, :cond_3

    .line 123
    .line 124
    return-object v13

    .line 125
    :cond_3
    new-array v5, v7, [Ljava/lang/Object;

    .line 126
    .line 127
    invoke-static {v2, v6, v13, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    if-nez v2, :cond_4

    .line 132
    .line 133
    return-object v13

    .line 134
    :cond_4
    new-array v5, v7, [Ljava/lang/Object;

    .line 135
    .line 136
    invoke-static {v3, v12, v2, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    if-nez v2, :cond_5

    .line 141
    .line 142
    return-object v13

    .line 143
    :cond_5
    new-array v5, v7, [Ljava/lang/Object;

    .line 144
    .line 145
    invoke-static {v3, v11, v2, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    if-nez v2, :cond_6

    .line 150
    .line 151
    return-object v13

    .line 152
    :cond_6
    new-array v3, v4, [Ljava/lang/Object;

    .line 153
    .line 154
    aput-object v2, v3, v7

    .line 155
    .line 156
    invoke-static {v1, v9, v0, v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    if-nez v0, :cond_7

    .line 161
    .line 162
    return-object v13

    .line 163
    :cond_7
    new-array v2, v7, [Ljava/lang/Object;

    .line 164
    .line 165
    invoke-static {v1, v10, v0, v2}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    return-object v0

    .line 170
    :goto_0
    return-object v13
.end method

.method private final createInstance(Landroid/content/Context;)Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;
    .locals 42

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    const-string v3, "com.android.billingclient.api.BillingClient"

    .line 5
    .line 6
    invoke-static {v3}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    const-string v4, "com.android.billingclient.api.Purchase"

    .line 11
    .line 12
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v11

    .line 16
    const-string v4, "com.android.billingclient.api.ProductDetails"

    .line 17
    .line 18
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object v12

    .line 22
    const-string v4, "com.android.billingclient.api.QueryProductDetailsParams$Product"

    .line 23
    .line 24
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object v13

    .line 28
    const-string v4, "com.android.billingclient.api.BillingResult"

    .line 29
    .line 30
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v14

    .line 34
    const-string v4, "com.android.billingclient.api.QueryProductDetailsParams"

    .line 35
    .line 36
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v15

    .line 40
    const-string v4, "com.android.billingclient.api.QueryPurchasesParams"

    .line 41
    .line 42
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    move-result-object v10

    .line 46
    const-string v4, "com.android.billingclient.api.PendingPurchasesParams"

    .line 47
    .line 48
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    const-string v4, "com.android.billingclient.api.QueryProductDetailsParams$Builder"

    .line 53
    .line 54
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    const-string v4, "com.android.billingclient.api.QueryPurchasesParams$Builder"

    .line 59
    .line 60
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    const-string v4, "com.android.billingclient.api.QueryProductDetailsParams$Product$Builder"

    .line 65
    .line 66
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    const-string v4, "com.android.billingclient.api.BillingClient$Builder"

    .line 71
    .line 72
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    move-result-object v16

    .line 76
    const-string v4, "com.android.billingclient.api.PendingPurchasesParams$Builder"

    .line 77
    .line 78
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    move-result-object v17

    .line 82
    const-string v4, "com.android.billingclient.api.PurchasesUpdatedListener"

    .line 83
    .line 84
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    move-result-object v18

    .line 88
    const-string v4, "com.android.billingclient.api.BillingClientStateListener"

    .line 89
    .line 90
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    move-result-object v19

    .line 94
    const-string v4, "com.android.billingclient.api.ProductDetailsResponseListener"

    .line 95
    .line 96
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    move-result-object v20

    .line 100
    const-string v4, "com.android.billingclient.api.PurchasesResponseListener"

    .line 101
    .line 102
    invoke-static {v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object v21

    .line 106
    const-string v4, "Failed to create Google Play billing library wrapper for in-app purchase auto-logging"

    .line 107
    .line 108
    const/16 v22, 0x0

    .line 109
    .line 110
    if-eqz v3, :cond_0

    .line 111
    .line 112
    if-eqz v11, :cond_0

    .line 113
    .line 114
    if-eqz v12, :cond_0

    .line 115
    .line 116
    if-eqz v13, :cond_0

    .line 117
    .line 118
    if-eqz v14, :cond_0

    .line 119
    .line 120
    if-eqz v15, :cond_0

    .line 121
    .line 122
    if-eqz v10, :cond_0

    .line 123
    .line 124
    if-eqz v9, :cond_0

    .line 125
    .line 126
    if-eqz v8, :cond_0

    .line 127
    .line 128
    if-eqz v7, :cond_0

    .line 129
    .line 130
    if-eqz v6, :cond_0

    .line 131
    .line 132
    if-eqz v16, :cond_0

    .line 133
    .line 134
    if-eqz v17, :cond_0

    .line 135
    .line 136
    if-eqz v18, :cond_0

    .line 137
    .line 138
    if-eqz v19, :cond_0

    .line 139
    .line 140
    if-eqz v20, :cond_0

    .line 141
    .line 142
    if-nez v21, :cond_1

    .line 143
    .line 144
    :cond_0
    move-object v1, v4

    .line 145
    goto/16 :goto_1

    .line 146
    .line 147
    :cond_1
    const-string v5, "queryPurchasesAsync"

    .line 148
    .line 149
    move-object/from16 v23, v4

    .line 150
    .line 151
    new-array v4, v0, [Ljava/lang/Class;

    .line 152
    .line 153
    aput-object v10, v4, v2

    .line 154
    .line 155
    aput-object v21, v4, v1

    .line 156
    .line 157
    invoke-static {v3, v5, v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 158
    .line 159
    .line 160
    move-result-object v24

    .line 161
    new-array v4, v2, [Ljava/lang/Class;

    .line 162
    .line 163
    const-string v5, "newBuilder"

    .line 164
    .line 165
    invoke-static {v10, v5, v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 166
    .line 167
    .line 168
    move-result-object v25

    .line 169
    new-array v4, v2, [Ljava/lang/Class;

    .line 170
    .line 171
    const-string v0, "build"

    .line 172
    .line 173
    invoke-static {v7, v0, v4}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 174
    .line 175
    .line 176
    move-result-object v27

    .line 177
    const-class v4, Ljava/lang/String;

    .line 178
    .line 179
    move-object/from16 v28, v10

    .line 180
    .line 181
    new-array v10, v1, [Ljava/lang/Class;

    .line 182
    .line 183
    aput-object v4, v10, v2

    .line 184
    .line 185
    const-string v1, "setProductType"

    .line 186
    .line 187
    invoke-static {v7, v1, v10}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 188
    .line 189
    .line 190
    move-result-object v30

    .line 191
    const-string v10, "getOriginalJson"

    .line 192
    .line 193
    move-object/from16 v31, v7

    .line 194
    .line 195
    new-array v7, v2, [Ljava/lang/Class;

    .line 196
    .line 197
    invoke-static {v11, v10, v7}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 198
    .line 199
    .line 200
    move-result-object v32

    .line 201
    const-string v7, "queryProductDetailsAsync"

    .line 202
    .line 203
    const/4 v10, 0x2

    .line 204
    new-array v10, v10, [Ljava/lang/Class;

    .line 205
    .line 206
    aput-object v15, v10, v2

    .line 207
    .line 208
    const/4 v2, 0x1

    .line 209
    aput-object v20, v10, v2

    .line 210
    .line 211
    invoke-static {v3, v7, v10}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 212
    .line 213
    .line 214
    move-result-object v29

    .line 215
    const/4 v7, 0x0

    .line 216
    new-array v10, v7, [Ljava/lang/Class;

    .line 217
    .line 218
    invoke-static {v15, v5, v10}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 219
    .line 220
    .line 221
    move-result-object v26

    .line 222
    new-array v10, v7, [Ljava/lang/Class;

    .line 223
    .line 224
    invoke-static {v8, v0, v10}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 225
    .line 226
    .line 227
    move-result-object v33

    .line 228
    new-array v10, v2, [Ljava/lang/Class;

    .line 229
    .line 230
    const-class v34, Ljava/util/List;

    .line 231
    .line 232
    aput-object v34, v10, v7

    .line 233
    .line 234
    const-string v2, "setProductList"

    .line 235
    .line 236
    invoke-static {v8, v2, v10}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    new-array v10, v7, [Ljava/lang/Class;

    .line 241
    .line 242
    invoke-static {v13, v5, v10}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 243
    .line 244
    .line 245
    move-result-object v36

    .line 246
    new-array v5, v7, [Ljava/lang/Class;

    .line 247
    .line 248
    invoke-static {v6, v0, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    const-string v5, "setProductId"

    .line 253
    .line 254
    move-object/from16 v34, v8

    .line 255
    .line 256
    const/4 v10, 0x1

    .line 257
    new-array v8, v10, [Ljava/lang/Class;

    .line 258
    .line 259
    aput-object v4, v8, v7

    .line 260
    .line 261
    invoke-static {v6, v5, v8}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 262
    .line 263
    .line 264
    move-result-object v37

    .line 265
    new-array v5, v10, [Ljava/lang/Class;

    .line 266
    .line 267
    aput-object v4, v5, v7

    .line 268
    .line 269
    invoke-static {v6, v1, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    const-string v4, "toString"

    .line 274
    .line 275
    new-array v5, v7, [Ljava/lang/Class;

    .line 276
    .line 277
    invoke-static {v12, v4, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 278
    .line 279
    .line 280
    move-result-object v38

    .line 281
    const-string v4, "startConnection"

    .line 282
    .line 283
    new-array v5, v10, [Ljava/lang/Class;

    .line 284
    .line 285
    aput-object v19, v5, v7

    .line 286
    .line 287
    invoke-static {v3, v4, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 288
    .line 289
    .line 290
    move-result-object v39

    .line 291
    const-string v4, "getResponseCode"

    .line 292
    .line 293
    new-array v5, v7, [Ljava/lang/Class;

    .line 294
    .line 295
    invoke-static {v14, v4, v5}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 296
    .line 297
    .line 298
    move-result-object v40

    .line 299
    if-eqz v24, :cond_4

    .line 300
    .line 301
    if-eqz v25, :cond_4

    .line 302
    .line 303
    if-eqz v27, :cond_4

    .line 304
    .line 305
    if-eqz v30, :cond_4

    .line 306
    .line 307
    if-eqz v32, :cond_4

    .line 308
    .line 309
    if-eqz v29, :cond_4

    .line 310
    .line 311
    if-eqz v26, :cond_4

    .line 312
    .line 313
    if-eqz v33, :cond_4

    .line 314
    .line 315
    if-eqz v2, :cond_4

    .line 316
    .line 317
    if-eqz v36, :cond_4

    .line 318
    .line 319
    if-eqz v0, :cond_4

    .line 320
    .line 321
    if-eqz v37, :cond_4

    .line 322
    .line 323
    if-eqz v1, :cond_4

    .line 324
    .line 325
    if-eqz v38, :cond_4

    .line 326
    .line 327
    if-eqz v39, :cond_4

    .line 328
    .line 329
    if-nez v40, :cond_2

    .line 330
    .line 331
    goto/16 :goto_0

    .line 332
    .line 333
    :cond_2
    move-object/from16 v4, p0

    .line 334
    .line 335
    move-object/from16 v5, p1

    .line 336
    .line 337
    move-object/from16 v23, v6

    .line 338
    .line 339
    move-object v6, v3

    .line 340
    move-object/from16 v7, v16

    .line 341
    .line 342
    move-object/from16 v16, v34

    .line 343
    .line 344
    move-object/from16 v8, v18

    .line 345
    .line 346
    move-object/from16 v18, v28

    .line 347
    .line 348
    move-object/from16 v10, v17

    .line 349
    .line 350
    invoke-direct/range {v4 .. v10}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;->createBillingClient(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v5

    .line 354
    if-nez v5, :cond_3

    .line 355
    .line 356
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getTAG$cp()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    const-string v1, "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging"

    .line 361
    .line 362
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 363
    .line 364
    .line 365
    return-object v22

    .line 366
    :cond_3
    new-instance v41, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;

    .line 367
    .line 368
    move-object/from16 v4, v41

    .line 369
    .line 370
    const/16 v35, 0x0

    .line 371
    .line 372
    move-object v6, v3

    .line 373
    move-object v7, v11

    .line 374
    move-object v8, v12

    .line 375
    move-object v9, v13

    .line 376
    move-object v10, v14

    .line 377
    move-object v11, v15

    .line 378
    move-object/from16 v12, v18

    .line 379
    .line 380
    move-object/from16 v13, v16

    .line 381
    .line 382
    move-object/from16 v14, v31

    .line 383
    .line 384
    move-object/from16 v15, v23

    .line 385
    .line 386
    move-object/from16 v16, v19

    .line 387
    .line 388
    move-object/from16 v17, v20

    .line 389
    .line 390
    move-object/from16 v18, v21

    .line 391
    .line 392
    move-object/from16 v19, v24

    .line 393
    .line 394
    move-object/from16 v20, v25

    .line 395
    .line 396
    move-object/from16 v21, v27

    .line 397
    .line 398
    move-object/from16 v22, v30

    .line 399
    .line 400
    move-object/from16 v23, v32

    .line 401
    .line 402
    move-object/from16 v24, v29

    .line 403
    .line 404
    move-object/from16 v25, v26

    .line 405
    .line 406
    move-object/from16 v26, v33

    .line 407
    .line 408
    move-object/from16 v27, v2

    .line 409
    .line 410
    move-object/from16 v28, v36

    .line 411
    .line 412
    move-object/from16 v29, v0

    .line 413
    .line 414
    move-object/from16 v30, v37

    .line 415
    .line 416
    move-object/from16 v31, v1

    .line 417
    .line 418
    move-object/from16 v32, v38

    .line 419
    .line 420
    move-object/from16 v33, v39

    .line 421
    .line 422
    move-object/from16 v34, v40

    .line 423
    .line 424
    invoke-direct/range {v4 .. v35}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lzc/w;)V

    .line 425
    .line 426
    .line 427
    invoke-static/range {v41 .. v41}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$setInstance$cp(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;)V

    .line 428
    .line 429
    .line 430
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getInstance$cp()Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    return-object v0

    .line 435
    :cond_4
    :goto_0
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getTAG$cp()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    move-object/from16 v1, v23

    .line 440
    .line 441
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 442
    .line 443
    .line 444
    return-object v22

    .line 445
    :goto_1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getTAG$cp()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 450
    .line 451
    .line 452
    return-object v22
.end method

.method private final handlePurchasesUpdated([Ljava/lang/Object;)V
    .locals 9

    .line 1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getInstance$cp()Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p1, :cond_8

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p1, v1}, Lcc/l;->qf([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    goto/16 :goto_5

    .line 18
    .line 19
    :cond_1
    const/4 v3, 0x1

    .line 20
    invoke-static {p1, v3}, Lcc/l;->qf([Ljava/lang/Object;I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    instance-of v3, p1, Ljava/util/List;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    check-cast p1, Ljava/util/List;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    move-object p1, v4

    .line 33
    :goto_0
    if-nez p1, :cond_3

    .line 34
    .line 35
    return-void

    .line 36
    :cond_3
    invoke-static {v0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getBillingResultClazz$p(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;)Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-static {v0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getBillingResultGetResponseCodeMethod$p(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;)Ljava/lang/reflect/Method;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    new-array v6, v1, [Ljava/lang/Object;

    .line 45
    .line 46
    invoke-static {v3, v5, v2, v6}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    instance-of v3, v2, Ljava/lang/Integer;

    .line 51
    .line 52
    if-eqz v3, :cond_4

    .line 53
    .line 54
    check-cast v2, Ljava/lang/Integer;

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    move-object v2, v4

    .line 58
    :goto_1
    if-eqz v2, :cond_8

    .line 59
    .line 60
    new-instance v3, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_7

    .line 74
    .line 75
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    :try_start_0
    invoke-static {v0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getPurchaseClazz$p(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;)Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    invoke-static {v0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getPurchaseGetOriginalJsonMethod$p(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;)Ljava/lang/reflect/Method;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    new-array v8, v1, [Ljava/lang/Object;

    .line 88
    .line 89
    invoke-static {v6, v7, v5, v8}, Lcom/facebook/appevents/iap/InAppPurchaseUtils;->invokeMethod(Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    instance-of v6, v5, Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v6, :cond_5

    .line 96
    .line 97
    check-cast v5, Ljava/lang/String;

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :catch_0
    move-exception v5

    .line 101
    goto :goto_4

    .line 102
    :cond_5
    move-object v5, v4

    .line 103
    :goto_3
    if-nez v5, :cond_6

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_6
    new-instance v6, Lorg/json/JSONObject;

    .line 107
    .line 108
    invoke-direct {v6, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :goto_4
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getTAG$cp()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    const-string v7, "Failed to parse a GPBL 8 realtime purchase update"

    .line 120
    .line 121
    invoke-static {v6, v7, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_7
    invoke-virtual {p0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;->getPurchasesUpdatedHandler$facebook_core_release()Lyc/p;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-eqz p1, :cond_8

    .line 130
    .line 131
    invoke-interface {p1, v2, v3}, Lyc/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    :cond_8
    :goto_5
    return-void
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
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getIapPurchaseDetailsMap$cp()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final getOrCreateInstance(Landroid/content/Context;)Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getLock$cp()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getInstance$cp()Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    sget-object v1, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->Companion:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;

    .line 18
    .line 19
    invoke-direct {v1, p1}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;->createInstance(Landroid/content/Context;)Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;

    .line 20
    .line 21
    .line 22
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    monitor-exit v0

    .line 27
    return-object v1

    .line 28
    :goto_1
    monitor-exit v0

    .line 29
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
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getProductDetailsMap$cp()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final getPurchasesUpdatedHandler$facebook_core_release()Lyc/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lyc/p<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lorg/json/JSONObject;",
            ">;",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getPurchasesUpdatedHandler$cp()Lyc/p;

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
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$getSubsPurchaseDetailsMap$cp()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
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

    .line 1
    const-string v0, "proxy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "method"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string p2, "onPurchasesUpdated"

    .line 16
    .line 17
    invoke-static {p1, p2}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-direct {p0, p3}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;->handlePurchasesUpdated([Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return-object p1
.end method

.method public final isServiceConnected()Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$isServiceConnected$cp()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final publishQueryResult$facebook_core_release(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;)V
    .locals 2
    .param p1    # Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;->getProductDetailsMap()Ljava/util/Map;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;->getProductDetails()Ljava/util/Map;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;->getProductType()Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;->INAPP:Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;

    .line 22
    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;->getIapPurchaseDetailsMap()Ljava/util/Map;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$Companion;->getSubsPurchaseDetailsMap()Ljava/util/Map;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    invoke-virtual {p1}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$PurchaseQueryResult;->getPurchaseDetails()Ljava/util/Map;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final setPurchasesUpdatedHandler$facebook_core_release(Lyc/p;)V
    .locals 0
    .param p1    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lorg/json/JSONObject;",
            ">;",
            "Lac/T0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->access$setPurchasesUpdatedHandler$cp(Lyc/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

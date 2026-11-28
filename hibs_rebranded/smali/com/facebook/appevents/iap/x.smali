.class public final synthetic Lcom/facebook/appevents/iap/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;

.field public final synthetic b:Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;

.field public final synthetic e:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;Ljava/util/List;Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/appevents/iap/x;->a:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;

    iput-object p2, p0, Lcom/facebook/appevents/iap/x;->b:Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;

    iput-object p3, p0, Lcom/facebook/appevents/iap/x;->c:Ljava/util/List;

    iput-object p4, p0, Lcom/facebook/appevents/iap/x;->d:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;

    iput-object p5, p0, Lcom/facebook/appevents/iap/x;->e:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/appevents/iap/x;->a:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;

    iget-object v1, p0, Lcom/facebook/appevents/iap/x;->b:Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;

    iget-object v2, p0, Lcom/facebook/appevents/iap/x;->c:Ljava/util/List;

    iget-object v3, p0, Lcom/facebook/appevents/iap/x;->d:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;

    iget-object v4, p0, Lcom/facebook/appevents/iap/x;->e:Ljava/util/Map;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->f(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;Lcom/facebook/appevents/iap/InAppPurchaseUtils$IAPProductType;Ljava/util/List;Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;Ljava/util/Map;)V

    return-void
.end method

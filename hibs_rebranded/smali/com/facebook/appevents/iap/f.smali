.class public final synthetic Lcom/facebook/appevents/iap/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lzc/l0$h;

.field public final synthetic b:Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lzc/l0$h;Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/appevents/iap/f;->a:Lzc/l0$h;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/facebook/appevents/iap/f;->b:Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/facebook/appevents/iap/f;->c:Landroid/content/Context;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/appevents/iap/f;->a:Lzc/l0$h;

    iget-object v1, p0, Lcom/facebook/appevents/iap/f;->b:Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;

    iget-object v2, p0, Lcom/facebook/appevents/iap/f;->c:Landroid/content/Context;

    invoke-static {v0, v1, v2}, Lcom/facebook/appevents/iap/InAppPurchaseAutoLogger;->i(Lzc/l0$h;Lcom/facebook/appevents/iap/InAppPurchaseUtils$BillingClientVersion;Landroid/content/Context;)V

    return-void
.end method

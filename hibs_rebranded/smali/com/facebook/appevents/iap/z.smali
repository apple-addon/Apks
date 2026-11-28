.class public final synthetic Lcom/facebook/appevents/iap/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;


# instance fields
.field public final synthetic a:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;

.field public final synthetic b:Lzc/l0$a;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;Lzc/l0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/appevents/iap/z;->a:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/facebook/appevents/iap/z;->b:Lzc/l0$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onComplete(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/appevents/iap/z;->a:Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;

    iget-object v1, p0, Lcom/facebook/appevents/iap/z;->b:Lzc/l0$a;

    invoke-static {v0, v1, p1}, Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus;->c(Lcom/facebook/appevents/iap/InAppPurchaseBillingClientWrapperV8Plus$QueryResultCallback;Lzc/l0$a;Z)V

    return-void
.end method

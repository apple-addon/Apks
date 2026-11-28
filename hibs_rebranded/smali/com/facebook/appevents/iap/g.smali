.class public final synthetic Lcom/facebook/appevents/iap/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:J

.field public final synthetic c:Lcom/facebook/appevents/iap/InAppPurchaseAutoLogger$V8QueryState;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;JLcom/facebook/appevents/iap/InAppPurchaseAutoLogger$V8QueryState;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/appevents/iap/g;->a:Landroid/content/Context;

    iput-wide p2, p0, Lcom/facebook/appevents/iap/g;->b:J

    iput-object p4, p0, Lcom/facebook/appevents/iap/g;->c:Lcom/facebook/appevents/iap/InAppPurchaseAutoLogger$V8QueryState;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/appevents/iap/g;->a:Landroid/content/Context;

    iget-wide v1, p0, Lcom/facebook/appevents/iap/g;->b:J

    iget-object v3, p0, Lcom/facebook/appevents/iap/g;->c:Lcom/facebook/appevents/iap/InAppPurchaseAutoLogger$V8QueryState;

    invoke-static {v0, v1, v2, v3}, Lcom/facebook/appevents/iap/InAppPurchaseAutoLogger;->h(Landroid/content/Context;JLcom/facebook/appevents/iap/InAppPurchaseAutoLogger$V8QueryState;)V

    return-void
.end method

.class public final synthetic Lcom/android/billingclient/api/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/j;

.field public final synthetic b:Lcom/android/billingclient/api/B;

.field public final synthetic c:Lcom/android/billingclient/api/F;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/B;Lcom/android/billingclient/api/F;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/b0;->a:Lcom/android/billingclient/api/j;

    iput-object p2, p0, Lcom/android/billingclient/api/b0;->b:Lcom/android/billingclient/api/B;

    iput-object p3, p0, Lcom/android/billingclient/api/b0;->c:Lcom/android/billingclient/api/F;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/b0;->a:Lcom/android/billingclient/api/j;

    iget-object v1, p0, Lcom/android/billingclient/api/b0;->b:Lcom/android/billingclient/api/B;

    iget-object v2, p0, Lcom/android/billingclient/api/b0;->c:Lcom/android/billingclient/api/F;

    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/j;->w1(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/B;Lcom/android/billingclient/api/F;)Ljava/lang/Object;

    const/4 v0, 0x0

    return-object v0
.end method

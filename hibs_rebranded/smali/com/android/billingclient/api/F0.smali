.class public final synthetic Lcom/android/billingclient/api/F0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/S0;

.field public final synthetic b:Lcom/android/billingclient/api/F;

.field public final synthetic c:Lcom/android/billingclient/api/B;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/S0;Lcom/android/billingclient/api/F;Lcom/android/billingclient/api/B;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/F0;->a:Lcom/android/billingclient/api/S0;

    iput-object p2, p0, Lcom/android/billingclient/api/F0;->b:Lcom/android/billingclient/api/F;

    iput-object p3, p0, Lcom/android/billingclient/api/F0;->c:Lcom/android/billingclient/api/B;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/F0;->a:Lcom/android/billingclient/api/S0;

    iget-object v1, p0, Lcom/android/billingclient/api/F0;->b:Lcom/android/billingclient/api/F;

    iget-object v2, p0, Lcom/android/billingclient/api/F0;->c:Lcom/android/billingclient/api/B;

    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/S0;->P1(Lcom/android/billingclient/api/S0;Lcom/android/billingclient/api/F;Lcom/android/billingclient/api/B;)V

    return-void
.end method

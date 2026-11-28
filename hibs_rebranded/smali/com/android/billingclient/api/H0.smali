.class public final synthetic Lcom/android/billingclient/api/H0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/S0;

.field public final synthetic b:Lcom/android/billingclient/api/p;

.field public final synthetic c:Lcom/android/billingclient/api/q;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/S0;Lcom/android/billingclient/api/p;Lcom/android/billingclient/api/q;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/H0;->a:Lcom/android/billingclient/api/S0;

    iput-object p2, p0, Lcom/android/billingclient/api/H0;->b:Lcom/android/billingclient/api/p;

    iput-object p3, p0, Lcom/android/billingclient/api/H0;->c:Lcom/android/billingclient/api/q;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/H0;->a:Lcom/android/billingclient/api/S0;

    iget-object v1, p0, Lcom/android/billingclient/api/H0;->b:Lcom/android/billingclient/api/p;

    iget-object v2, p0, Lcom/android/billingclient/api/H0;->c:Lcom/android/billingclient/api/q;

    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/S0;->O1(Lcom/android/billingclient/api/S0;Lcom/android/billingclient/api/p;Lcom/android/billingclient/api/q;)V

    return-void
.end method

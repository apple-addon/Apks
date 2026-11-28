.class public final synthetic Lcom/android/billingclient/api/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/j;

.field public final synthetic b:Lcom/android/billingclient/api/u;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/u;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/g0;->a:Lcom/android/billingclient/api/j;

    iput-object p2, p0, Lcom/android/billingclient/api/g0;->b:Lcom/android/billingclient/api/u;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/g0;->a:Lcom/android/billingclient/api/j;

    iget-object v1, p0, Lcom/android/billingclient/api/g0;->b:Lcom/android/billingclient/api/u;

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/j;->x(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/u;Ljava/lang/String;)Ljava/lang/Void;

    return-object v2
.end method

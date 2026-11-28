.class public final synthetic Lcom/android/billingclient/api/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/j;

.field public final synthetic b:Lcom/android/billingclient/api/q;

.field public final synthetic c:Lcom/android/billingclient/api/p;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/q;Lcom/android/billingclient/api/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/a0;->a:Lcom/android/billingclient/api/j;

    iput-object p2, p0, Lcom/android/billingclient/api/a0;->b:Lcom/android/billingclient/api/q;

    iput-object p3, p0, Lcom/android/billingclient/api/a0;->c:Lcom/android/billingclient/api/p;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/android/billingclient/api/a0;->a:Lcom/android/billingclient/api/j;

    iget-object v1, p0, Lcom/android/billingclient/api/a0;->b:Lcom/android/billingclient/api/q;

    iget-object v2, p0, Lcom/android/billingclient/api/a0;->c:Lcom/android/billingclient/api/p;

    invoke-static {v0, v1, v2}, Lcom/android/billingclient/api/j;->v1(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/q;Lcom/android/billingclient/api/p;)Ljava/lang/Object;

    const/4 v0, 0x0

    return-object v0
.end method

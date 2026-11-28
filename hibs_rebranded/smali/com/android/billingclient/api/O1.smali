.class public final synthetic Lcom/android/billingclient/api/O1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/j;

.field public final synthetic b:Lcom/android/billingclient/api/e;

.field public final synthetic c:Landroid/app/Activity;

.field public final synthetic d:Landroid/os/ResultReceiver;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/e;Landroid/app/Activity;Landroid/os/ResultReceiver;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/O1;->a:Lcom/android/billingclient/api/j;

    iput-object p2, p0, Lcom/android/billingclient/api/O1;->b:Lcom/android/billingclient/api/e;

    iput-object p3, p0, Lcom/android/billingclient/api/O1;->c:Landroid/app/Activity;

    iput-object p4, p0, Lcom/android/billingclient/api/O1;->d:Landroid/os/ResultReceiver;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lcom/android/billingclient/api/O1;->a:Lcom/android/billingclient/api/j;

    iget-object v1, p0, Lcom/android/billingclient/api/O1;->b:Lcom/android/billingclient/api/e;

    iget-object v2, p0, Lcom/android/billingclient/api/O1;->c:Landroid/app/Activity;

    iget-object v3, p0, Lcom/android/billingclient/api/O1;->d:Landroid/os/ResultReceiver;

    invoke-static {v0, v1, v2, v3}, Lcom/android/billingclient/api/j;->D1(Lcom/android/billingclient/api/j;Lcom/android/billingclient/api/e;Landroid/app/Activity;Landroid/os/ResultReceiver;)Ljava/lang/Void;

    const/4 v0, 0x0

    return-object v0
.end method

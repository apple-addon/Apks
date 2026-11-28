.class public final synthetic Ls6/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/b;

.field public final synthetic b:Ls6/j;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Ls6/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/w;->a:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iput-object p2, p0, Ls6/w;->b:Ls6/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzx:Lcom/google/android/gms/internal/play_billing/A2;

    .line 2
    .line 3
    sget-object v1, Lcom/android/billingclient/api/i;->k:Lcom/android/billingclient/api/d;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    iget-object v3, p0, Ls6/w;->a:Lcom/android/billingclient/api/b;

    .line 7
    .line 8
    invoke-virtual {v3, v2, v1, v0}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ls6/o;

    .line 12
    .line 13
    sget-object v2, Lcom/google/android/gms/internal/play_billing/D;->b:Lcom/google/android/gms/internal/play_billing/A;

    .line 14
    .line 15
    sget-object v2, Lcom/google/android/gms/internal/play_billing/J;->e:Lcom/google/android/gms/internal/play_billing/J;

    .line 16
    .line 17
    invoke-direct {v0, v2, v2}, Ls6/o;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Ls6/w;->b:Ls6/j;

    .line 21
    .line 22
    invoke-interface {p0, v1, v0}, Ls6/j;->onProductDetailsResponse(Lcom/android/billingclient/api/d;Ls6/o;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

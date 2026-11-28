.class public final synthetic Ls6/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ls6/D;


# direct methods
.method public synthetic constructor <init>(Ls6/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/C;->a:Ls6/D;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object p0, p0, Ls6/C;->a:Ls6/D;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object v1, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/b;->E(I)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzx:Lcom/google/android/gms/internal/play_billing/A2;

    .line 10
    .line 11
    sget-object v2, Lcom/android/billingclient/api/i;->k:Lcom/android/billingclient/api/d;

    .line 12
    .line 13
    invoke-virtual {v1, v2, v0}, Lcom/android/billingclient/api/b;->D(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v2}, Ls6/D;->d(Lcom/android/billingclient/api/d;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

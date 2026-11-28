.class public final synthetic Ls6/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/b;

.field public final synthetic b:Landroid/os/Bundle;

.field public final synthetic c:Landroid/app/Activity;

.field public final synthetic d:Ls6/A;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Landroid/os/Bundle;Landroid/app/Activity;Ls6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/x;->a:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iput-object p2, p0, Ls6/x;->b:Landroid/os/Bundle;

    .line 7
    .line 8
    iput-object p3, p0, Ls6/x;->c:Landroid/app/Activity;

    .line 9
    .line 10
    iput-object p4, p0, Ls6/x;->d:Ls6/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Ls6/x;->a:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    iget-object v1, p0, Ls6/x;->b:Landroid/os/Bundle;

    .line 4
    .line 5
    iget-object v2, p0, Ls6/x;->c:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object p0, p0, Ls6/x;->d:Ls6/A;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, -0x1

    .line 11
    :try_start_0
    iget-object v5, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter v5
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    :try_start_1
    iget-object v6, v0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 15
    .line 16
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    if-nez v6, :cond_0

    .line 18
    .line 19
    :try_start_2
    sget-object p0, Lcom/google/android/gms/internal/play_billing/A2;->zzbc:Lcom/google/android/gms/internal/play_billing/A2;

    .line 20
    .line 21
    invoke-virtual {v0, v4, p0, v3}, Lcom/android/billingclient/api/b;->A(ILcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V

    .line 22
    .line 23
    .line 24
    return-object v3

    .line 25
    :catch_0
    move-exception p0

    .line 26
    goto :goto_0

    .line 27
    :catch_1
    move-exception p0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget-object v5, v0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    new-instance v7, Ls6/F;

    .line 36
    .line 37
    new-instance v8, Ljava/lang/ref/WeakReference;

    .line 38
    .line 39
    invoke-direct {v8, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v7, v8, p0}, Ls6/F;-><init>(Ljava/lang/ref/WeakReference;Ls6/A;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v6, v5, v1, v7}, Lcom/google/android/gms/internal/play_billing/f;->d2(Ljava/lang/String;Landroid/os/Bundle;Ls6/F;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 46
    .line 47
    .line 48
    return-object v3

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    :try_start_3
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 51
    :try_start_4
    throw p0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 52
    :goto_0
    const/4 v1, 0x6

    .line 53
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzbb:Lcom/google/android/gms/internal/play_billing/A2;

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2, p0}, Lcom/android/billingclient/api/b;->A(ILcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :goto_1
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzbb:Lcom/google/android/gms/internal/play_billing/A2;

    .line 60
    .line 61
    invoke-virtual {v0, v4, v1, p0}, Lcom/android/billingclient/api/b;->A(ILcom/google/android/gms/internal/play_billing/A2;Ljava/lang/Exception;)V

    .line 62
    .line 63
    .line 64
    :goto_2
    return-object v3
.end method

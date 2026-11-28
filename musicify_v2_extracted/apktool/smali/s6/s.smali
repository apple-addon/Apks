.class public final synthetic Ls6/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/b;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/s;->a:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iput-object p2, p0, Ls6/s;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Ls6/s;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Ls6/s;->a:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    iget-object v1, p0, Ls6/s;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Ls6/s;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :try_start_0
    iget-object v2, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v2
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    :try_start_1
    iget-object v3, v0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 14
    .line 15
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    :try_start_2
    sget-object p0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 19
    .line 20
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzbc:Lcom/google/android/gms/internal/play_billing/A2;

    .line 21
    .line 22
    invoke-static {p0, v0}, Lcom/google/android/gms/internal/play_billing/C;->c(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    iget-object v0, v0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v3, v0, v1, p0}, Lcom/google/android/gms/internal/play_billing/f;->w3(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object p0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 37
    return-object p0

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 40
    :try_start_4
    throw p0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 41
    :catch_0
    move-exception p0

    .line 42
    sget-object v0, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 43
    .line 44
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zze:Lcom/google/android/gms/internal/play_billing/A2;

    .line 45
    .line 46
    invoke-static {p0}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/C;->c(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    const-string v1, "ADDITIONAL_LOG_DETAILS"

    .line 57
    .line 58
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_1
    move-exception p0

    .line 63
    sget-object v0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 64
    .line 65
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zze:Lcom/google/android/gms/internal/play_billing/A2;

    .line 66
    .line 67
    invoke-static {p0}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/C;->c(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)Landroid/os/Bundle;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz p0, :cond_1

    .line 76
    .line 77
    const-string v1, "ADDITIONAL_LOG_DETAILS"

    .line 78
    .line 79
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    :goto_0
    return-object v0
.end method

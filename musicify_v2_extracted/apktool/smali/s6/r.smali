.class public final synthetic Ls6/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/android/billingclient/api/b;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Lcom/android/billingclient/api/b;ILjava/lang/String;Ljava/lang/String;Lcom/android/billingclient/api/c;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls6/r;->a:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    iput p2, p0, Ls6/r;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Ls6/r;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Ls6/r;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p6, p0, Ls6/r;->e:Landroid/os/Bundle;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Ls6/r;->a:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    iget v2, p0, Ls6/r;->b:I

    .line 4
    .line 5
    iget-object v4, p0, Ls6/r;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v5, p0, Ls6/r;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v6, p0, Ls6/r;->e:Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    :try_start_0
    iget-object p0, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter p0
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    :try_start_1
    iget-object v1, v0, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 18
    .line 19
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    :try_start_2
    sget-object p0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 23
    .line 24
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzbc:Lcom/google/android/gms/internal/play_billing/A2;

    .line 25
    .line 26
    invoke-static {p0, v0}, Lcom/google/android/gms/internal/play_billing/C;->c(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)Landroid/os/Bundle;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    iget-object p0, v0, Lcom/android/billingclient/api/b;->g:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface/range {v1 .. v6}, Lcom/google/android/gms/internal/play_billing/f;->Y1(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p0
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 41
    return-object p0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 44
    :try_start_4
    throw v0
    :try_end_4
    .catch Landroid/os/DeadObjectException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 45
    :catch_0
    move-exception v0

    .line 46
    move-object p0, v0

    .line 47
    sget-object v0, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 48
    .line 49
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zze:Lcom/google/android/gms/internal/play_billing/A2;

    .line 50
    .line 51
    invoke-static {p0}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/C;->c(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)Landroid/os/Bundle;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-eqz p0, :cond_1

    .line 60
    .line 61
    const-string v1, "ADDITIONAL_LOG_DETAILS"

    .line 62
    .line 63
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catch_1
    move-exception v0

    .line 68
    move-object p0, v0

    .line 69
    sget-object v0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 70
    .line 71
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zze:Lcom/google/android/gms/internal/play_billing/A2;

    .line 72
    .line 73
    invoke-static {p0}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/C;->c(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)Landroid/os/Bundle;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-eqz p0, :cond_1

    .line 82
    .line 83
    const-string v1, "ADDITIONAL_LOG_DETAILS"

    .line 84
    .line 85
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    :goto_0
    return-object v0
.end method

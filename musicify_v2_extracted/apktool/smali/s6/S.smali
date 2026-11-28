.class public final Ls6/S;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Lcom/google/android/gms/internal/play_billing/E0;Lcom/google/android/gms/internal/play_billing/c2;)Landroid/os/Bundle;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/K0;->b()[B

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v1, "REQUEST_METADATA"

    .line 11
    .line 12
    invoke-virtual {v0, v1, p0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/K0;->b()[B

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string p1, "REQUEST_PARAMS"

    .line 20
    .line 21
    invoke-virtual {v0, p1, p0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public static b(Landroid/content/Context;Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/E0;
    .locals 3

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/E0;->t()Lcom/google/android/gms/internal/play_billing/D0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 9
    .line 10
    check-cast v1, Lcom/google/android/gms/internal/play_billing/E0;

    .line 11
    .line 12
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/E0;->x(Lcom/google/android/gms/internal/play_billing/E0;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 16
    .line 17
    .line 18
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 19
    .line 20
    check-cast v1, Lcom/google/android/gms/internal/play_billing/E0;

    .line 21
    .line 22
    invoke-static {v1}, Lcom/google/android/gms/internal/play_billing/E0;->y(Lcom/google/android/gms/internal/play_billing/E0;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 30
    .line 31
    .line 32
    iget-object v2, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 33
    .line 34
    check-cast v2, Lcom/google/android/gms/internal/play_billing/E0;

    .line 35
    .line 36
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/play_billing/E0;->v(Lcom/google/android/gms/internal/play_billing/E0;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 40
    .line 41
    .line 42
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 43
    .line 44
    check-cast v1, Lcom/google/android/gms/internal/play_billing/E0;

    .line 45
    .line 46
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/E0;->w(Lcom/google/android/gms/internal/play_billing/E0;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const/4 v1, 0x0

    .line 58
    invoke-virtual {p1, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    iget p0, p0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 63
    .line 64
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    goto :goto_0

    .line 69
    :catch_0
    sget p0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 70
    .line 71
    const/4 p0, 0x5

    .line 72
    const-string p1, "DelegationApiParamsBuilder"

    .line 73
    .line 74
    invoke-static {p1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 75
    .line 76
    .line 77
    const/4 p0, 0x0

    .line 78
    :goto_0
    if-eqz p0, :cond_0

    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 81
    .line 82
    .line 83
    iget-object p1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 84
    .line 85
    check-cast p1, Lcom/google/android/gms/internal/play_billing/E0;

    .line 86
    .line 87
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/play_billing/E0;->u(Lcom/google/android/gms/internal/play_billing/E0;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_0
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    check-cast p0, Lcom/google/android/gms/internal/play_billing/E0;

    .line 95
    .line 96
    return-object p0
.end method

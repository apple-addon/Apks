.class public final synthetic Lcom/google/android/gms/internal/measurement/E2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LTf/r;


# instance fields
.field public synthetic a:Landroid/content/Context;


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/E2;->a:Landroid/content/Context;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/measurement/z2$a;->a:LTf/h;

    .line 4
    .line 5
    if-nez v0, :cond_5

    .line 6
    .line 7
    const-class v1, Lcom/google/android/gms/internal/measurement/z2$a;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    sget-object v0, Lcom/google/android/gms/internal/measurement/z2$a;->a:LTf/h;

    .line 11
    .line 12
    if-nez v0, :cond_4

    .line 13
    .line 14
    sget-object v0, Landroid/os/Build;->TYPE:Ljava/lang/String;

    .line 15
    .line 16
    sget-object v2, Landroid/os/Build;->TAGS:Ljava/lang/String;

    .line 17
    .line 18
    sget-object v3, Lcom/google/android/gms/internal/measurement/D2;->a:LF/a;

    .line 19
    .line 20
    const-string v3, "eng"

    .line 21
    .line 22
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    const-string v3, "userdebug"

    .line 29
    .line 30
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    :cond_0
    const-string v0, "dev-keys"

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    const-string v0, "test-keys"

    .line 45
    .line 46
    invoke-virtual {v2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    sget-object p0, LTf/a;->a:LTf/a;

    .line 54
    .line 55
    :goto_0
    move-object v0, p0

    .line 56
    goto :goto_3

    .line 57
    :cond_2
    :goto_1
    invoke-virtual {p0}, Landroid/content/Context;->isDeviceProtectedStorage()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->createDeviceProtectedStorageContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    :goto_2
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/z2;->a(Landroid/content/Context;)LTf/h;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    goto :goto_0

    .line 73
    :goto_3
    sput-object v0, Lcom/google/android/gms/internal/measurement/z2$a;->a:LTf/h;

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :catchall_0
    move-exception p0

    .line 77
    goto :goto_5

    .line 78
    :cond_4
    :goto_4
    monitor-exit v1

    .line 79
    return-object v0

    .line 80
    :goto_5
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    throw p0

    .line 82
    :cond_5
    return-object v0
.end method

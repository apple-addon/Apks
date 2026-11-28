.class public final Lcom/google/android/gms/internal/measurement/N5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/P5;


# static fields
.field public static final a:Lcom/google/android/gms/internal/measurement/J2;

.field public static final b:Lcom/google/android/gms/internal/measurement/J2;

.field public static final c:Lcom/google/android/gms/internal/measurement/J2;

.field public static final d:Lcom/google/android/gms/internal/measurement/J2;

.field public static final e:Lcom/google/android/gms/internal/measurement/J2;

.field public static final f:Lcom/google/android/gms/internal/measurement/J2;

.field public static final g:Lcom/google/android/gms/internal/measurement/J2;

.field public static final h:Lcom/google/android/gms/internal/measurement/J2;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const-string v0, "com.google.android.gms.measurement"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/D2;->a(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    new-instance v1, Lcom/google/android/gms/internal/measurement/K2;

    .line 8
    .line 9
    const/4 v6, 0x1

    .line 10
    const-string v3, ""

    .line 11
    .line 12
    const-string v4, ""

    .line 13
    .line 14
    const/4 v5, 0x1

    .line 15
    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/K2;-><init>(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;ZZ)V

    .line 16
    .line 17
    .line 18
    const-string v0, "measurement.sgtm.client.scion_upload_action"

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/google/android/gms/internal/measurement/N5;->a:Lcom/google/android/gms/internal/measurement/J2;

    .line 26
    .line 27
    const-string v0, "measurement.sgtm.client.upload_on_backgrounded.dev"

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-virtual {v1, v0, v3}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lcom/google/android/gms/internal/measurement/N5;->b:Lcom/google/android/gms/internal/measurement/J2;

    .line 35
    .line 36
    const-string v0, "measurement.sgtm.google_signal.enable"

    .line 37
    .line 38
    invoke-virtual {v1, v0, v3}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sput-object v0, Lcom/google/android/gms/internal/measurement/N5;->c:Lcom/google/android/gms/internal/measurement/J2;

    .line 43
    .line 44
    const-string v0, "measurement.sgtm.no_proxy.client"

    .line 45
    .line 46
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lcom/google/android/gms/internal/measurement/N5;->d:Lcom/google/android/gms/internal/measurement/J2;

    .line 51
    .line 52
    const-string v0, "measurement.sgtm.no_proxy.service"

    .line 53
    .line 54
    invoke-virtual {v1, v0, v3}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sput-object v0, Lcom/google/android/gms/internal/measurement/N5;->e:Lcom/google/android/gms/internal/measurement/J2;

    .line 59
    .line 60
    const-string v0, "measurement.sgtm.preview_mode_enabled"

    .line 61
    .line 62
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 63
    .line 64
    .line 65
    const-string v0, "measurement.sgtm.rollout_percentage_fix"

    .line 66
    .line 67
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 68
    .line 69
    .line 70
    const-string v0, "measurement.sgtm.service"

    .line 71
    .line 72
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 73
    .line 74
    .line 75
    const-string v0, "measurement.sgtm.service.batching_on_backgrounded"

    .line 76
    .line 77
    invoke-virtual {v1, v0, v3}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Lcom/google/android/gms/internal/measurement/N5;->f:Lcom/google/android/gms/internal/measurement/J2;

    .line 82
    .line 83
    const-string v0, "measurement.sgtm.upload_queue"

    .line 84
    .line 85
    invoke-virtual {v1, v0, v3}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Lcom/google/android/gms/internal/measurement/N5;->g:Lcom/google/android/gms/internal/measurement/J2;

    .line 90
    .line 91
    const-string v0, "measurement.sgtm.upload_on_uninstall"

    .line 92
    .line 93
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    sput-object v0, Lcom/google/android/gms/internal/measurement/N5;->h:Lcom/google/android/gms/internal/measurement/J2;

    .line 98
    .line 99
    const-string v0, "measurement.id.sgtm"

    .line 100
    .line 101
    const-wide/16 v2, 0x0

    .line 102
    .line 103
    invoke-virtual {v1, v2, v3, v0}, Lcom/google/android/gms/internal/measurement/K2;->a(JLjava/lang/String;)Lcom/google/android/gms/internal/measurement/G2;

    .line 104
    .line 105
    .line 106
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/N5;->a:Lcom/google/android/gms/internal/measurement/J2;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/C2;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/N5;->b:Lcom/google/android/gms/internal/measurement/J2;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/C2;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/N5;->c:Lcom/google/android/gms/internal/measurement/J2;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/C2;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final d()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/N5;->e:Lcom/google/android/gms/internal/measurement/J2;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/C2;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/N5;->f:Lcom/google/android/gms/internal/measurement/J2;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/C2;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/N5;->d:Lcom/google/android/gms/internal/measurement/J2;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/C2;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final g()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/N5;->h:Lcom/google/android/gms/internal/measurement/J2;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/C2;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final h()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/N5;->g:Lcom/google/android/gms/internal/measurement/J2;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/C2;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

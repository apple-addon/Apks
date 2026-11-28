.class public final Lcom/google/android/gms/internal/measurement/M5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/J5;


# static fields
.field public static final a:Lcom/google/android/gms/internal/measurement/J2;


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
    const-string v0, "measurement.client.sessions.background_sessions_enabled"

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 22
    .line 23
    .line 24
    const-string v0, "measurement.client.sessions.enable_fix_background_engagement"

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-virtual {v1, v0, v3}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lcom/google/android/gms/internal/measurement/M5;->a:Lcom/google/android/gms/internal/measurement/J2;

    .line 32
    .line 33
    const-string v0, "measurement.client.sessions.immediate_start_enabled_foreground"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 36
    .line 37
    .line 38
    const-string v0, "measurement.client.sessions.enable_pause_engagement_in_background"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 41
    .line 42
    .line 43
    const-string v0, "measurement.client.sessions.remove_expired_session_properties_enabled"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 46
    .line 47
    .line 48
    const-string v0, "measurement.client.sessions.session_id_enabled"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 51
    .line 52
    .line 53
    const-string v0, "measurement.id.client.sessions.enable_fix_background_engagement"

    .line 54
    .line 55
    const-wide/16 v2, 0x0

    .line 56
    .line 57
    invoke-virtual {v1, v2, v3, v0}, Lcom/google/android/gms/internal/measurement/K2;->a(JLjava/lang/String;)Lcom/google/android/gms/internal/measurement/G2;

    .line 58
    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/M5;->a:Lcom/google/android/gms/internal/measurement/J2;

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

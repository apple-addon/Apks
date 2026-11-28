.class public final Lcom/google/android/gms/internal/measurement/E4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/F4;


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
    const-string v0, "measurement.service.ad_impression.convert_value_to_double"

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
    sput-object v0, Lcom/google/android/gms/internal/measurement/E4;->a:Lcom/google/android/gms/internal/measurement/J2;

    .line 26
    .line 27
    const-string v0, "measurement.client.ad_impression"

    .line 28
    .line 29
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 30
    .line 31
    .line 32
    const-string v0, "measurement.service.separate_public_internal_event_blacklisting"

    .line 33
    .line 34
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 35
    .line 36
    .line 37
    const-string v0, "measurement.service.ad_impression"

    .line 38
    .line 39
    invoke-virtual {v1, v0, v2}, Lcom/google/android/gms/internal/measurement/K2;->b(Ljava/lang/String;Z)Lcom/google/android/gms/internal/measurement/J2;

    .line 40
    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/E4;->a:Lcom/google/android/gms/internal/measurement/J2;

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

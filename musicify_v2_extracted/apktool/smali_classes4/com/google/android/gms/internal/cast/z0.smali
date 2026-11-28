.class public final Lcom/google/android/gms/internal/cast/z0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:[Lje/d;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lje/d;

    .line 2
    .line 3
    const-wide/16 v3, 0x1

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    const-string v1, "usage_and_diagnostics_listener"

    .line 7
    .line 8
    const/4 v2, -0x1

    .line 9
    invoke-direct/range {v0 .. v5}, Lje/d;-><init>(Ljava/lang/String;IJZ)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lje/d;

    .line 13
    .line 14
    const-wide/16 v4, 0x1

    .line 15
    .line 16
    const/4 v6, 0x1

    .line 17
    const-string v2, "usage_and_diagnostics_consents"

    .line 18
    .line 19
    const/4 v3, -0x1

    .line 20
    invoke-direct/range {v1 .. v6}, Lje/d;-><init>(Ljava/lang/String;IJZ)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lje/d;

    .line 24
    .line 25
    const-wide/16 v5, 0x1

    .line 26
    .line 27
    const/4 v7, 0x1

    .line 28
    const-string v3, "usage_and_diagnostics_check_consents"

    .line 29
    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-direct/range {v2 .. v7}, Lje/d;-><init>(Ljava/lang/String;IJZ)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Lje/d;

    .line 35
    .line 36
    const-wide/16 v6, 0x1

    .line 37
    .line 38
    const/4 v8, 0x1

    .line 39
    const-string v4, "usage_and_diagnostics_settings_access"

    .line 40
    .line 41
    const/4 v5, -0x1

    .line 42
    invoke-direct/range {v3 .. v8}, Lje/d;-><init>(Ljava/lang/String;IJZ)V

    .line 43
    .line 44
    .line 45
    new-instance v4, Lje/d;

    .line 46
    .line 47
    const-wide/16 v7, 0x1

    .line 48
    .line 49
    const/4 v9, 0x0

    .line 50
    const-string v5, "el_capitan"

    .line 51
    .line 52
    const/4 v6, -0x1

    .line 53
    invoke-direct/range {v4 .. v9}, Lje/d;-><init>(Ljava/lang/String;IJZ)V

    .line 54
    .line 55
    .line 56
    filled-new-array {v0, v1, v2, v3, v4}, [Lje/d;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sput-object v0, Lcom/google/android/gms/internal/cast/z0;->a:[Lje/d;

    .line 61
    .line 62
    return-void
.end method

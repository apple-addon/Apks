.class public abstract Lׅ/bm2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:[Lcom/google/android/gms/common/Feature;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/google/android/gms/common/Feature;

    .line 2
    .line 3
    const-string v1, "usage_and_diagnostics_listener"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/google/android/gms/common/Feature;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/google/android/gms/common/Feature;

    .line 9
    .line 10
    const-string v2, "usage_and_diagnostics_consents"

    .line 11
    .line 12
    invoke-direct {v1, v2}, Lcom/google/android/gms/common/Feature;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Lcom/google/android/gms/common/Feature;

    .line 16
    .line 17
    const-string v3, "usage_and_diagnostics_check_consents"

    .line 18
    .line 19
    invoke-direct {v2, v3}, Lcom/google/android/gms/common/Feature;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lcom/google/android/gms/common/Feature;

    .line 23
    .line 24
    const-string v4, "usage_and_diagnostics_settings_access"

    .line 25
    .line 26
    invoke-direct {v3, v4}, Lcom/google/android/gms/common/Feature;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v4, Lcom/google/android/gms/common/Feature;

    .line 30
    .line 31
    const-string v5, "el_capitan"

    .line 32
    .line 33
    invoke-direct {v4, v5}, Lcom/google/android/gms/common/Feature;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const/4 v5, 0x5

    .line 37
    new-array v5, v5, [Lcom/google/android/gms/common/Feature;

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    aput-object v0, v5, v6

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    aput-object v1, v5, v0

    .line 44
    .line 45
    const/4 v0, 0x2

    .line 46
    aput-object v2, v5, v0

    .line 47
    .line 48
    const/4 v0, 0x3

    .line 49
    aput-object v3, v5, v0

    .line 50
    .line 51
    const/4 v0, 0x4

    .line 52
    aput-object v4, v5, v0

    .line 53
    .line 54
    sput-object v5, Lׅ/bm2;->В:[Lcom/google/android/gms/common/Feature;

    .line 55
    .line 56
    return-void
.end method

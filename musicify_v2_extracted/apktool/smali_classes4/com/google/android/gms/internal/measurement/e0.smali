.class public final enum Lcom/google/android/gms/internal/measurement/e0;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/android/gms/internal/measurement/e0;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum zza:Lcom/google/android/gms/internal/measurement/e0;

.field public static final enum zzb:Lcom/google/android/gms/internal/measurement/e0;

.field public static final enum zzc:Lcom/google/android/gms/internal/measurement/e0;

.field private static final enum zzd:Lcom/google/android/gms/internal/measurement/e0;

.field private static final synthetic zze:[Lcom/google/android/gms/internal/measurement/e0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/e0;

    .line 2
    .line 3
    const-string v1, "ALL_CHECKS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/internal/measurement/e0;->zza:Lcom/google/android/gms/internal/measurement/e0;

    .line 10
    .line 11
    new-instance v1, Lcom/google/android/gms/internal/measurement/e0;

    .line 12
    .line 13
    const-string v2, "SKIP_COMPLIANCE_CHECK"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/google/android/gms/internal/measurement/e0;->zzb:Lcom/google/android/gms/internal/measurement/e0;

    .line 20
    .line 21
    new-instance v2, Lcom/google/android/gms/internal/measurement/e0;

    .line 22
    .line 23
    const-string v3, "SKIP_SECURITY_CHECK"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lcom/google/android/gms/internal/measurement/e0;->zzd:Lcom/google/android/gms/internal/measurement/e0;

    .line 30
    .line 31
    new-instance v3, Lcom/google/android/gms/internal/measurement/e0;

    .line 32
    .line 33
    const-string v4, "NO_CHECKS"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lcom/google/android/gms/internal/measurement/e0;->zzc:Lcom/google/android/gms/internal/measurement/e0;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [Lcom/google/android/gms/internal/measurement/e0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/google/android/gms/internal/measurement/e0;->zze:[Lcom/google/android/gms/internal/measurement/e0;

    .line 46
    .line 47
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static values()[Lcom/google/android/gms/internal/measurement/e0;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/e0;->zze:[Lcom/google/android/gms/internal/measurement/e0;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/google/android/gms/internal/measurement/e0;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/gms/internal/measurement/e0;

    .line 8
    .line 9
    return-object v0
.end method

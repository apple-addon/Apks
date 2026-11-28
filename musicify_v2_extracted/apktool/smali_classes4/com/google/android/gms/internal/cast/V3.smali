.class public final Lcom/google/android/gms/internal/cast/V3;
.super Lcom/google/android/gms/internal/cast/K6;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/cast/j7;


# static fields
.field private static final zzl:Lcom/google/android/gms/internal/cast/V3;


# instance fields
.field private zzb:I

.field private zzd:Lcom/google/android/gms/internal/cast/T3;

.field private zze:I

.field private zzf:Ljava/lang/String;

.field private zzg:Ljava/lang/String;

.field private zzh:Lcom/google/android/gms/internal/cast/y5;

.field private zzi:Lcom/google/android/gms/internal/cast/x5;

.field private zzj:I

.field private zzk:Lcom/google/android/gms/internal/cast/v5;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/V3;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/V3;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/V3;->zzl:Lcom/google/android/gms/internal/cast/V3;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/cast/V3;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/cast/K6;->j(Ljava/lang/Class;Lcom/google/android/gms/internal/cast/K6;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/cast/K6;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/V3;->zzf:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/V3;->zzg:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final l(ILcom/google/android/gms/internal/cast/K6;)Ljava/lang/Object;
    .locals 11

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    if-eqz p1, :cond_4

    .line 4
    .line 5
    const/4 p0, 0x2

    .line 6
    if-eq p1, p0, :cond_3

    .line 7
    .line 8
    const/4 p0, 0x3

    .line 9
    if-eq p1, p0, :cond_2

    .line 10
    .line 11
    const/4 p0, 0x4

    .line 12
    if-eq p1, p0, :cond_1

    .line 13
    .line 14
    const/4 p0, 0x5

    .line 15
    if-ne p1, p0, :cond_0

    .line 16
    .line 17
    sget-object p0, Lcom/google/android/gms/internal/cast/V3;->zzl:Lcom/google/android/gms/internal/cast/V3;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    throw p0

    .line 22
    :cond_1
    new-instance p0, Lcom/google/android/gms/internal/cast/U3;

    .line 23
    .line 24
    sget-object p1, Lcom/google/android/gms/internal/cast/V3;->zzl:Lcom/google/android/gms/internal/cast/V3;

    .line 25
    .line 26
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/cast/H6;-><init>(Lcom/google/android/gms/internal/cast/K6;)V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    new-instance p0, Lcom/google/android/gms/internal/cast/V3;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/google/android/gms/internal/cast/V3;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_3
    sget-object v3, Lcom/google/android/gms/internal/cast/A1;->b:Lcom/google/android/gms/internal/cast/A1;

    .line 37
    .line 38
    sget-object v9, Lcom/google/android/gms/internal/cast/U1;->b:Lcom/google/android/gms/internal/cast/U1;

    .line 39
    .line 40
    const-string v7, "zzi"

    .line 41
    .line 42
    const-string v8, "zzj"

    .line 43
    .line 44
    const-string v0, "zzb"

    .line 45
    .line 46
    const-string v1, "zzd"

    .line 47
    .line 48
    const-string v2, "zze"

    .line 49
    .line 50
    const-string v4, "zzf"

    .line 51
    .line 52
    const-string v5, "zzg"

    .line 53
    .line 54
    const-string v6, "zzh"

    .line 55
    .line 56
    const-string v10, "zzk"

    .line 57
    .line 58
    filled-new-array/range {v0 .. v10}, [Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    sget-object p1, Lcom/google/android/gms/internal/cast/V3;->zzl:Lcom/google/android/gms/internal/cast/V3;

    .line 63
    .line 64
    new-instance p2, Lcom/google/android/gms/internal/cast/q7;

    .line 65
    .line 66
    const-string v0, "\u0001\u0008\u0000\u0001\u0001\u0008\u0008\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u180c\u0001\u0003\u1008\u0002\u0004\u1008\u0003\u0005\u1009\u0004\u0006\u1009\u0005\u0007\u180c\u0006\u0008\u1009\u0007"

    .line 67
    .line 68
    invoke-direct {p2, p1, v0, p0}, Lcom/google/android/gms/internal/cast/q7;-><init>(Lcom/google/android/gms/internal/cast/i7;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-object p2

    .line 72
    :cond_4
    const/4 p0, 0x1

    .line 73
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

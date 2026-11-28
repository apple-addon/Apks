.class public final Lcom/google/android/gms/internal/cast/T3;
.super Lcom/google/android/gms/internal/cast/K6;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/cast/j7;


# static fields
.field private static final zzi:Lcom/google/android/gms/internal/cast/T3;


# instance fields
.field private zzb:I

.field private zzd:I

.field private zze:Ljava/lang/Object;

.field private zzf:I

.field private zzg:Ljava/lang/String;

.field private zzh:Lcom/google/android/gms/internal/cast/P6;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/T3;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/T3;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/T3;->zzi:Lcom/google/android/gms/internal/cast/T3;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/cast/T3;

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
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/T3;->zzd:I

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/T3;->zzg:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v0, Lcom/google/android/gms/internal/cast/p7;->e:Lcom/google/android/gms/internal/cast/p7;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/T3;->zzh:Lcom/google/android/gms/internal/cast/P6;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final l(ILcom/google/android/gms/internal/cast/K6;)Ljava/lang/Object;
    .locals 10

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
    sget-object p0, Lcom/google/android/gms/internal/cast/T3;->zzi:Lcom/google/android/gms/internal/cast/T3;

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
    new-instance p0, Lcom/google/android/gms/internal/cast/S3;

    .line 23
    .line 24
    sget-object p1, Lcom/google/android/gms/internal/cast/T3;->zzi:Lcom/google/android/gms/internal/cast/T3;

    .line 25
    .line 26
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/cast/H6;-><init>(Lcom/google/android/gms/internal/cast/K6;)V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    new-instance p0, Lcom/google/android/gms/internal/cast/T3;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/google/android/gms/internal/cast/T3;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_3
    sget-object v4, Lcom/google/android/gms/internal/cast/V1;->b:Lcom/google/android/gms/internal/cast/V1;

    .line 37
    .line 38
    const-string v6, "zzh"

    .line 39
    .line 40
    const-class v7, Lcom/google/android/gms/internal/cast/s4;

    .line 41
    .line 42
    const-string v0, "zze"

    .line 43
    .line 44
    const-string v1, "zzd"

    .line 45
    .line 46
    const-string v2, "zzb"

    .line 47
    .line 48
    const-string v3, "zzf"

    .line 49
    .line 50
    const-string v5, "zzg"

    .line 51
    .line 52
    const-class v8, Lcom/google/android/gms/internal/cast/y5;

    .line 53
    .line 54
    const-class v9, Lcom/google/android/gms/internal/cast/x5;

    .line 55
    .line 56
    filled-new-array/range {v0 .. v9}, [Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    sget-object p1, Lcom/google/android/gms/internal/cast/T3;->zzi:Lcom/google/android/gms/internal/cast/T3;

    .line 61
    .line 62
    new-instance p2, Lcom/google/android/gms/internal/cast/q7;

    .line 63
    .line 64
    const-string v0, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u180c\u0000\u0002\u1008\u0001\u0003\u001b\u0004<\u0000\u0005<\u0000"

    .line 65
    .line 66
    invoke-direct {p2, p1, v0, p0}, Lcom/google/android/gms/internal/cast/q7;-><init>(Lcom/google/android/gms/internal/cast/i7;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-object p2

    .line 70
    :cond_4
    const/4 p0, 0x1

    .line 71
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0
.end method

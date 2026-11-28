.class public final Lcom/google/android/gms/internal/cast/w;
.super Lcom/google/android/gms/internal/cast/K6;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/cast/j7;


# static fields
.field private static final zzg:Lcom/google/android/gms/internal/cast/w;


# instance fields
.field private zzb:Lcom/google/android/gms/internal/cast/P6;

.field private zzd:Lcom/google/android/gms/internal/cast/P6;

.field private zze:Lcom/google/android/gms/internal/cast/P6;

.field private zzf:Lcom/google/android/gms/internal/cast/P6;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/w;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/w;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/w;->zzg:Lcom/google/android/gms/internal/cast/w;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/cast/w;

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
    sget-object v0, Lcom/google/android/gms/internal/cast/p7;->e:Lcom/google/android/gms/internal/cast/p7;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/w;->zzb:Lcom/google/android/gms/internal/cast/P6;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/w;->zzd:Lcom/google/android/gms/internal/cast/P6;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/w;->zze:Lcom/google/android/gms/internal/cast/P6;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/w;->zzf:Lcom/google/android/gms/internal/cast/P6;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final l(ILcom/google/android/gms/internal/cast/K6;)Ljava/lang/Object;
    .locals 8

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
    sget-object p0, Lcom/google/android/gms/internal/cast/w;->zzg:Lcom/google/android/gms/internal/cast/w;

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
    new-instance p0, Lcom/google/android/gms/internal/cast/v;

    .line 23
    .line 24
    sget-object p1, Lcom/google/android/gms/internal/cast/w;->zzg:Lcom/google/android/gms/internal/cast/w;

    .line 25
    .line 26
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/cast/H6;-><init>(Lcom/google/android/gms/internal/cast/K6;)V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    new-instance p0, Lcom/google/android/gms/internal/cast/w;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/google/android/gms/internal/cast/w;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_3
    const-string v4, "zze"

    .line 37
    .line 38
    const-class v5, Lcom/google/android/gms/internal/cast/u;

    .line 39
    .line 40
    const-string v0, "zzb"

    .line 41
    .line 42
    const-class v1, Lcom/google/android/gms/internal/cast/u;

    .line 43
    .line 44
    const-string v2, "zzd"

    .line 45
    .line 46
    const-class v3, Lcom/google/android/gms/internal/cast/q;

    .line 47
    .line 48
    const-string v6, "zzf"

    .line 49
    .line 50
    const-class v7, Lcom/google/android/gms/internal/cast/q;

    .line 51
    .line 52
    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    sget-object p1, Lcom/google/android/gms/internal/cast/w;->zzg:Lcom/google/android/gms/internal/cast/w;

    .line 57
    .line 58
    new-instance p2, Lcom/google/android/gms/internal/cast/q7;

    .line 59
    .line 60
    const-string v0, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b"

    .line 61
    .line 62
    invoke-direct {p2, p1, v0, p0}, Lcom/google/android/gms/internal/cast/q7;-><init>(Lcom/google/android/gms/internal/cast/i7;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-object p2

    .line 66
    :cond_4
    const/4 p0, 0x1

    .line 67
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method

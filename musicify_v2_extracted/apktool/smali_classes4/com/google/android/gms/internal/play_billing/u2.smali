.class public final Lcom/google/android/gms/internal/play_billing/u2;
.super Lcom/google/android/gms/internal/play_billing/p1;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/M1;


# static fields
.field private static final zzb:Lcom/google/android/gms/internal/play_billing/u2;


# instance fields
.field private zzd:I

.field private zze:I

.field private zzf:Ljava/lang/Object;

.field private zzg:I

.field private zzh:Lcom/google/android/gms/internal/play_billing/B2;

.field private zzi:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/play_billing/u2;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/play_billing/u2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/play_billing/u2;->zzb:Lcom/google/android/gms/internal/play_billing/u2;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/play_billing/u2;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/play_billing/p1;->e(Ljava/lang/Class;Lcom/google/android/gms/internal/play_billing/p1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/p1;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/play_billing/u2;->zze:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/B2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzh:Lcom/google/android/gms/internal/play_billing/B2;

    .line 2
    .line 3
    iget p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzd:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzd:I

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic B(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/Q2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzf:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zze:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic t(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/V2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzf:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x7

    .line 4
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zze:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic u(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/k3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzf:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x6

    .line 4
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zze:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic v(Lcom/google/android/gms/internal/play_billing/u2;I)V
    .locals 0

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzg:I

    .line 4
    .line 5
    iget p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzd:I

    .line 6
    .line 7
    or-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzd:I

    .line 10
    .line 11
    return-void
.end method

.method public static w()Lcom/google/android/gms/internal/play_billing/t2;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/u2;->zzb:Lcom/google/android/gms/internal/play_billing/u2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/p1;->j()Lcom/google/android/gms/internal/play_billing/l1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/play_billing/t2;

    .line 8
    .line 9
    return-object v0
.end method

.method public static x([B)Lcom/google/android/gms/internal/play_billing/u2;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/gms/internal/play_billing/B1;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/u2;->zzb:Lcom/google/android/gms/internal/play_billing/u2;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/google/android/gms/internal/play_billing/p1;->q(Lcom/google/android/gms/internal/play_billing/p1;[B)Lcom/google/android/gms/internal/play_billing/p1;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/gms/internal/play_billing/u2;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic z(Lcom/google/android/gms/internal/play_billing/u2;Lcom/google/android/gms/internal/play_billing/F2;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/F2;->a()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzi:I

    .line 6
    .line 7
    iget p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzd:I

    .line 8
    .line 9
    or-int/lit8 p1, p1, 0x4

    .line 10
    .line 11
    iput p1, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzd:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final i(I)Ljava/lang/Object;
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
    sget-object p0, Lcom/google/android/gms/internal/play_billing/u2;->zzb:Lcom/google/android/gms/internal/play_billing/u2;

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
    new-instance p0, Lcom/google/android/gms/internal/play_billing/t2;

    .line 23
    .line 24
    sget-object p1, Lcom/google/android/gms/internal/play_billing/u2;->zzb:Lcom/google/android/gms/internal/play_billing/u2;

    .line 25
    .line 26
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/play_billing/l1;-><init>(Lcom/google/android/gms/internal/play_billing/p1;)V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    new-instance p0, Lcom/google/android/gms/internal/play_billing/u2;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/u2;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_3
    sget-object v4, Lcom/google/android/gms/internal/play_billing/v2;->a:Lcom/google/android/gms/internal/play_billing/v2;

    .line 37
    .line 38
    sget-object v8, Lcom/google/android/gms/internal/play_billing/E2;->a:Lcom/google/android/gms/internal/play_billing/E2;

    .line 39
    .line 40
    const-class v6, Lcom/google/android/gms/internal/play_billing/Q2;

    .line 41
    .line 42
    const-string v7, "zzi"

    .line 43
    .line 44
    const-string v0, "zzf"

    .line 45
    .line 46
    const-string v1, "zze"

    .line 47
    .line 48
    const-string v2, "zzd"

    .line 49
    .line 50
    const-string v3, "zzg"

    .line 51
    .line 52
    const-string v5, "zzh"

    .line 53
    .line 54
    const-class v9, Lcom/google/android/gms/internal/play_billing/k3;

    .line 55
    .line 56
    const-class v10, Lcom/google/android/gms/internal/play_billing/V2;

    .line 57
    .line 58
    filled-new-array/range {v0 .. v10}, [Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    sget-object p1, Lcom/google/android/gms/internal/play_billing/u2;->zzb:Lcom/google/android/gms/internal/play_billing/u2;

    .line 63
    .line 64
    new-instance v0, Lcom/google/android/gms/internal/play_billing/S1;

    .line 65
    .line 66
    const-string v1, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001\u180c\u0000\u0002\u1009\u0001\u0004<\u0000\u0005\u180c\u0002\u0006<\u0000\u0007<\u0000"

    .line 67
    .line 68
    invoke-direct {v0, p1, v1, p0}, Lcom/google/android/gms/internal/play_billing/S1;-><init>(Lcom/google/android/gms/internal/play_billing/L1;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-object v0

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

.method public final y()Lcom/google/android/gms/internal/play_billing/V2;
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/play_billing/u2;->zze:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/u2;->zzf:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/google/android/gms/internal/play_billing/V2;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/V2;->t()Lcom/google/android/gms/internal/play_billing/V2;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.class public final Lcom/google/android/gms/internal/cast/S2;
.super Lcom/google/android/gms/internal/cast/K6;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/cast/j7;


# static fields
.field private static final zzh:Lcom/google/android/gms/internal/cast/S2;


# instance fields
.field private zzb:I

.field private zzd:Lcom/google/android/gms/internal/cast/Z2;

.field private zze:Lcom/google/android/gms/internal/cast/l4;

.field private zzf:Lcom/google/android/gms/internal/cast/P6;

.field private zzg:Lcom/google/android/gms/internal/cast/N6;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/S2;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/S2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/S2;->zzh:Lcom/google/android/gms/internal/cast/S2;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/cast/S2;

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
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/S2;->zzf:Lcom/google/android/gms/internal/cast/P6;

    .line 7
    .line 8
    sget-object v0, Lcom/google/android/gms/internal/cast/L6;->e:Lcom/google/android/gms/internal/cast/L6;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/S2;->zzg:Lcom/google/android/gms/internal/cast/N6;

    .line 11
    .line 12
    return-void
.end method

.method public static p()Lcom/google/android/gms/internal/cast/R2;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/cast/S2;->zzh:Lcom/google/android/gms/internal/cast/S2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/K6;->f()Lcom/google/android/gms/internal/cast/H6;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/cast/R2;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final l(ILcom/google/android/gms/internal/cast/K6;)Ljava/lang/Object;
    .locals 7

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
    sget-object p0, Lcom/google/android/gms/internal/cast/S2;->zzh:Lcom/google/android/gms/internal/cast/S2;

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
    new-instance p0, Lcom/google/android/gms/internal/cast/R2;

    .line 23
    .line 24
    sget-object p1, Lcom/google/android/gms/internal/cast/S2;->zzh:Lcom/google/android/gms/internal/cast/S2;

    .line 25
    .line 26
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/cast/H6;-><init>(Lcom/google/android/gms/internal/cast/K6;)V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    new-instance p0, Lcom/google/android/gms/internal/cast/S2;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/google/android/gms/internal/cast/S2;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_3
    sget-object v6, Lcom/google/android/gms/internal/cast/M2;->a:Lcom/google/android/gms/internal/cast/M2;

    .line 37
    .line 38
    const-class v4, Lcom/google/android/gms/internal/cast/f4;

    .line 39
    .line 40
    const-string v5, "zzg"

    .line 41
    .line 42
    const-string v0, "zzb"

    .line 43
    .line 44
    const-string v1, "zzd"

    .line 45
    .line 46
    const-string v2, "zze"

    .line 47
    .line 48
    const-string v3, "zzf"

    .line 49
    .line 50
    filled-new-array/range {v0 .. v6}, [Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    sget-object p1, Lcom/google/android/gms/internal/cast/S2;->zzh:Lcom/google/android/gms/internal/cast/S2;

    .line 55
    .line 56
    new-instance p2, Lcom/google/android/gms/internal/cast/q7;

    .line 57
    .line 58
    const-string v0, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u1009\u0000\u0002\u1009\u0001\u0003\u001b\u0004\u081e"

    .line 59
    .line 60
    invoke-direct {p2, p1, v0, p0}, Lcom/google/android/gms/internal/cast/q7;-><init>(Lcom/google/android/gms/internal/cast/i7;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-object p2

    .line 64
    :cond_4
    const/4 p0, 0x1

    .line 65
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public final synthetic q(Lcom/google/android/gms/internal/cast/Z2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/S2;->zzd:Lcom/google/android/gms/internal/cast/Z2;

    .line 2
    .line 3
    iget p1, p0, Lcom/google/android/gms/internal/cast/S2;->zzb:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/cast/S2;->zzb:I

    .line 8
    .line 9
    return-void
.end method

.method public final r(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/S2;->zzg:Lcom/google/android/gms/internal/cast/N6;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lcom/google/android/gms/internal/cast/l6;

    .line 5
    .line 6
    iget-boolean v1, v1, Lcom/google/android/gms/internal/cast/l6;->a:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/2addr v1, v1

    .line 15
    check-cast v0, Lcom/google/android/gms/internal/cast/L6;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/cast/L6;->e(I)Lcom/google/android/gms/internal/cast/L6;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/S2;->zzg:Lcom/google/android/gms/internal/cast/N6;

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lcom/google/android/gms/internal/cast/N2;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/S2;->zzg:Lcom/google/android/gms/internal/cast/N6;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/N2;->a()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    check-cast v1, Lcom/google/android/gms/internal/cast/L6;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/cast/L6;->g(I)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

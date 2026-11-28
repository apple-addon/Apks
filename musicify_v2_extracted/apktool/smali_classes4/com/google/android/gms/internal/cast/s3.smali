.class public final Lcom/google/android/gms/internal/cast/s3;
.super Lcom/google/android/gms/internal/cast/K6;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/cast/j7;


# static fields
.field private static final zzm:Lcom/google/android/gms/internal/cast/s3;


# instance fields
.field private zzb:I

.field private zzd:Lcom/google/android/gms/internal/cast/H3;

.field private zze:J

.field private zzf:I

.field private zzg:Lcom/google/android/gms/internal/cast/P6;

.field private zzh:Lcom/google/android/gms/internal/cast/P6;

.field private zzi:Lcom/google/android/gms/internal/cast/P6;

.field private zzj:Lcom/google/android/gms/internal/cast/P6;

.field private zzk:Lcom/google/android/gms/internal/cast/P6;

.field private zzl:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/s3;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/s3;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/s3;->zzm:Lcom/google/android/gms/internal/cast/s3;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/cast/s3;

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
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzg:Lcom/google/android/gms/internal/cast/P6;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzh:Lcom/google/android/gms/internal/cast/P6;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzi:Lcom/google/android/gms/internal/cast/P6;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzj:Lcom/google/android/gms/internal/cast/P6;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzk:Lcom/google/android/gms/internal/cast/P6;

    .line 15
    .line 16
    return-void
.end method

.method public static p()Lcom/google/android/gms/internal/cast/r3;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/cast/s3;->zzm:Lcom/google/android/gms/internal/cast/s3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/K6;->f()Lcom/google/android/gms/internal/cast/H6;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/cast/r3;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final l(ILcom/google/android/gms/internal/cast/K6;)Ljava/lang/Object;
    .locals 17

    .line 1
    add-int/lit8 v0, p1, -0x1

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x4

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x5

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    sget-object v0, Lcom/google/android/gms/internal/cast/s3;->zzm:Lcom/google/android/gms/internal/cast/s3;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    throw v0

    .line 22
    :cond_1
    new-instance v0, Lcom/google/android/gms/internal/cast/r3;

    .line 23
    .line 24
    sget-object v1, Lcom/google/android/gms/internal/cast/s3;->zzm:Lcom/google/android/gms/internal/cast/s3;

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/H6;-><init>(Lcom/google/android/gms/internal/cast/K6;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_2
    new-instance v0, Lcom/google/android/gms/internal/cast/s3;

    .line 31
    .line 32
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/s3;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_3
    sget-object v5, Lcom/google/android/gms/internal/cast/E2;->a:Lcom/google/android/gms/internal/cast/E2;

    .line 37
    .line 38
    const-class v13, Lcom/google/android/gms/internal/cast/v3;

    .line 39
    .line 40
    const-string v14, "zzk"

    .line 41
    .line 42
    const-string v1, "zzb"

    .line 43
    .line 44
    const-string v2, "zzd"

    .line 45
    .line 46
    const-string v3, "zze"

    .line 47
    .line 48
    const-string v4, "zzf"

    .line 49
    .line 50
    const-string v6, "zzg"

    .line 51
    .line 52
    const-class v7, Lcom/google/android/gms/internal/cast/q3;

    .line 53
    .line 54
    const-string v8, "zzh"

    .line 55
    .line 56
    const-class v9, Lcom/google/android/gms/internal/cast/m3;

    .line 57
    .line 58
    const-string v10, "zzi"

    .line 59
    .line 60
    const-class v11, Lcom/google/android/gms/internal/cast/x3;

    .line 61
    .line 62
    const-string v12, "zzj"

    .line 63
    .line 64
    const-class v15, Lcom/google/android/gms/internal/cast/o3;

    .line 65
    .line 66
    const-string v16, "zzl"

    .line 67
    .line 68
    filled-new-array/range {v1 .. v16}, [Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget-object v1, Lcom/google/android/gms/internal/cast/s3;->zzm:Lcom/google/android/gms/internal/cast/s3;

    .line 73
    .line 74
    new-instance v2, Lcom/google/android/gms/internal/cast/q7;

    .line 75
    .line 76
    const-string v3, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0005\u0000\u0001\u1009\u0000\u0002\u1005\u0001\u0003\u180c\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b\u0008\u001b\t\u1004\u0003"

    .line 77
    .line 78
    invoke-direct {v2, v1, v3, v0}, Lcom/google/android/gms/internal/cast/q7;-><init>(Lcom/google/android/gms/internal/cast/i7;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-object v2

    .line 82
    :cond_4
    const/4 v0, 0x1

    .line 83
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    return-object v0
.end method

.method public final synthetic q(Lcom/google/android/gms/internal/cast/H3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/s3;->zzd:Lcom/google/android/gms/internal/cast/H3;

    .line 2
    .line 3
    iget p1, p0, Lcom/google/android/gms/internal/cast/s3;->zzb:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/cast/s3;->zzb:I

    .line 8
    .line 9
    return-void
.end method

.method public final synthetic r(J)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzb:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzb:I

    .line 6
    .line 7
    iput-wide p1, p0, Lcom/google/android/gms/internal/cast/s3;->zze:J

    .line 8
    .line 9
    return-void
.end method

.method public final s(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzg:Lcom/google/android/gms/internal/cast/P6;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/gms/internal/cast/P6;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v1

    .line 14
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/cast/P6;->m(I)Lcom/google/android/gms/internal/cast/P6;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzg:Lcom/google/android/gms/internal/cast/P6;

    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/s3;->zzg:Lcom/google/android/gms/internal/cast/P6;

    .line 21
    .line 22
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/cast/j6;->e(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final t(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzh:Lcom/google/android/gms/internal/cast/P6;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/gms/internal/cast/P6;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v1

    .line 14
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/cast/P6;->m(I)Lcom/google/android/gms/internal/cast/P6;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzh:Lcom/google/android/gms/internal/cast/P6;

    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/s3;->zzh:Lcom/google/android/gms/internal/cast/P6;

    .line 21
    .line 22
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/cast/j6;->e(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final u(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzi:Lcom/google/android/gms/internal/cast/P6;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/gms/internal/cast/P6;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v1

    .line 14
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/cast/P6;->m(I)Lcom/google/android/gms/internal/cast/P6;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzi:Lcom/google/android/gms/internal/cast/P6;

    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/s3;->zzi:Lcom/google/android/gms/internal/cast/P6;

    .line 21
    .line 22
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/cast/j6;->e(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final v(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzj:Lcom/google/android/gms/internal/cast/P6;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/gms/internal/cast/P6;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v1

    .line 14
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/cast/P6;->m(I)Lcom/google/android/gms/internal/cast/P6;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzj:Lcom/google/android/gms/internal/cast/P6;

    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/s3;->zzj:Lcom/google/android/gms/internal/cast/P6;

    .line 21
    .line 22
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/cast/j6;->e(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final w(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzk:Lcom/google/android/gms/internal/cast/P6;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/gms/internal/cast/P6;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    add-int/2addr v1, v1

    .line 14
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/cast/P6;->m(I)Lcom/google/android/gms/internal/cast/P6;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzk:Lcom/google/android/gms/internal/cast/P6;

    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/s3;->zzk:Lcom/google/android/gms/internal/cast/P6;

    .line 21
    .line 22
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/cast/j6;->e(Ljava/util/ArrayList;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final synthetic x(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzb:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/s3;->zzb:I

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/cast/s3;->zzl:I

    .line 8
    .line 9
    return-void
.end method

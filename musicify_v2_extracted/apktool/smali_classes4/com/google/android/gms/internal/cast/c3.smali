.class public final Lcom/google/android/gms/internal/cast/c3;
.super Lcom/google/android/gms/internal/cast/K6;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/cast/j7;


# static fields
.field private static final zzs:Lcom/google/android/gms/internal/cast/c3;


# instance fields
.field private zzb:I

.field private zzd:Lcom/google/android/gms/internal/cast/H3;

.field private zze:Z

.field private zzf:J

.field private zzg:I

.field private zzh:I

.field private zzi:I

.field private zzj:I

.field private zzk:I

.field private zzl:Lcom/google/android/gms/internal/cast/V4;

.field private zzm:I

.field private zzn:I

.field private zzo:Z

.field private zzp:I

.field private zzq:I

.field private zzr:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/c3;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/c3;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/c3;->zzs:Lcom/google/android/gms/internal/cast/c3;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/cast/c3;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/cast/K6;->j(Ljava/lang/Class;Lcom/google/android/gms/internal/cast/K6;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/cast/K6;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static p()Lcom/google/android/gms/internal/cast/b3;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/cast/c3;->zzs:Lcom/google/android/gms/internal/cast/c3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/K6;->f()Lcom/google/android/gms/internal/cast/H6;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/cast/b3;

    .line 8
    .line 9
    return-object v0
.end method

.method public static q(Lcom/google/android/gms/internal/cast/c3;)Lcom/google/android/gms/internal/cast/b3;
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/cast/c3;->zzs:Lcom/google/android/gms/internal/cast/c3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/cast/K6;->f()Lcom/google/android/gms/internal/cast/H6;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/H6;->a:Lcom/google/android/gms/internal/cast/K6;

    .line 8
    .line 9
    invoke-virtual {v1, p0}, Lcom/google/android/gms/internal/cast/K6;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    iget-object v2, v0, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 16
    .line 17
    invoke-virtual {v2}, Lcom/google/android/gms/internal/cast/K6;->m()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-virtual {v1, v2, v3}, Lcom/google/android/gms/internal/cast/K6;->l(ILcom/google/android/gms/internal/cast/K6;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/google/android/gms/internal/cast/K6;

    .line 30
    .line 31
    iget-object v2, v0, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 32
    .line 33
    sget-object v3, Lcom/google/android/gms/internal/cast/o7;->c:Lcom/google/android/gms/internal/cast/o7;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, v4}, Lcom/google/android/gms/internal/cast/o7;->a(Ljava/lang/Class;)Lcom/google/android/gms/internal/cast/r7;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-interface {v3, v1, v2}, Lcom/google/android/gms/internal/cast/r7;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iput-object v1, v0, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 47
    .line 48
    :cond_0
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 49
    .line 50
    sget-object v2, Lcom/google/android/gms/internal/cast/o7;->c:Lcom/google/android/gms/internal/cast/o7;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/cast/o7;->a(Ljava/lang/Class;)Lcom/google/android/gms/internal/cast/r7;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-interface {v2, v1, p0}, Lcom/google/android/gms/internal/cast/r7;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    check-cast v0, Lcom/google/android/gms/internal/cast/b3;

    .line 64
    .line 65
    return-object v0
.end method

.method public static r()Lcom/google/android/gms/internal/cast/c3;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/cast/c3;->zzs:Lcom/google/android/gms/internal/cast/c3;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final synthetic A(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x2000

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzq:I

    .line 8
    .line 9
    return-void
.end method

.method public final synthetic B(Z)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x4000

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzr:Z

    .line 8
    .line 9
    return-void
.end method

.method public final l(ILcom/google/android/gms/internal/cast/K6;)Ljava/lang/Object;
    .locals 20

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
    sget-object v0, Lcom/google/android/gms/internal/cast/c3;->zzs:Lcom/google/android/gms/internal/cast/c3;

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
    new-instance v0, Lcom/google/android/gms/internal/cast/b3;

    .line 23
    .line 24
    sget-object v1, Lcom/google/android/gms/internal/cast/c3;->zzs:Lcom/google/android/gms/internal/cast/c3;

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/H6;-><init>(Lcom/google/android/gms/internal/cast/K6;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_2
    new-instance v0, Lcom/google/android/gms/internal/cast/c3;

    .line 31
    .line 32
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/c3;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_3
    sget-object v7, Lcom/google/android/gms/internal/cast/s;->b:Lcom/google/android/gms/internal/cast/s;

    .line 37
    .line 38
    sget-object v9, Lcom/google/android/gms/internal/cast/I1;->a:Lcom/google/android/gms/internal/cast/I1;

    .line 39
    .line 40
    sget-object v14, Lcom/google/android/gms/internal/cast/W1;->a:Lcom/google/android/gms/internal/cast/W1;

    .line 41
    .line 42
    const-string v16, "zzo"

    .line 43
    .line 44
    const-string v17, "zzp"

    .line 45
    .line 46
    const-string v1, "zzb"

    .line 47
    .line 48
    const-string v2, "zzd"

    .line 49
    .line 50
    const-string v3, "zze"

    .line 51
    .line 52
    const-string v4, "zzf"

    .line 53
    .line 54
    const-string v5, "zzg"

    .line 55
    .line 56
    const-string v6, "zzh"

    .line 57
    .line 58
    const-string v8, "zzi"

    .line 59
    .line 60
    const-string v10, "zzj"

    .line 61
    .line 62
    const-string v11, "zzk"

    .line 63
    .line 64
    const-string v12, "zzl"

    .line 65
    .line 66
    const-string v13, "zzm"

    .line 67
    .line 68
    const-string v15, "zzn"

    .line 69
    .line 70
    const-string v18, "zzq"

    .line 71
    .line 72
    const-string v19, "zzr"

    .line 73
    .line 74
    filled-new-array/range {v1 .. v19}, [Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sget-object v1, Lcom/google/android/gms/internal/cast/c3;->zzs:Lcom/google/android/gms/internal/cast/c3;

    .line 79
    .line 80
    new-instance v2, Lcom/google/android/gms/internal/cast/q7;

    .line 81
    .line 82
    const-string v3, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1007\u0001\u0003\u1005\u0002\u0004\u1006\u0003\u0005\u180c\u0004\u0006\u180c\u0005\u0007\u1004\u0006\u0008\u1004\u0007\t\u1009\u0008\n\u180c\t\u000b\u1004\n\u000c\u1007\u000b\r\u1004\u000c\u000e\u1004\r\u000f\u1007\u000e"

    .line 83
    .line 84
    invoke-direct {v2, v1, v3, v0}, Lcom/google/android/gms/internal/cast/q7;-><init>(Lcom/google/android/gms/internal/cast/i7;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-object v2

    .line 88
    :cond_4
    const/4 v0, 0x1

    .line 89
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    return-object v0
.end method

.method public final synthetic s(Lcom/google/android/gms/internal/cast/H3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzd:Lcom/google/android/gms/internal/cast/H3;

    .line 2
    .line 3
    iget p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 8
    .line 9
    return-void
.end method

.method public final synthetic t(Z)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/google/android/gms/internal/cast/c3;->zze:Z

    .line 8
    .line 9
    return-void
.end method

.method public final synthetic u(J)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 6
    .line 7
    iput-wide p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzf:J

    .line 8
    .line 9
    return-void
.end method

.method public final synthetic v(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x40

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzj:I

    .line 8
    .line 9
    return-void
.end method

.method public final synthetic w(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x80

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzk:I

    .line 8
    .line 9
    return-void
.end method

.method public final synthetic x(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x400

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzn:I

    .line 8
    .line 9
    return-void
.end method

.method public final synthetic y(Z)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x800

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzo:Z

    .line 8
    .line 9
    return-void
.end method

.method public final synthetic z(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 2
    .line 3
    or-int/lit16 v0, v0, 0x1000

    .line 4
    .line 5
    iput v0, p0, Lcom/google/android/gms/internal/cast/c3;->zzb:I

    .line 6
    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/cast/c3;->zzp:I

    .line 8
    .line 9
    return-void
.end method

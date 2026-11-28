.class public final Lcom/google/android/gms/internal/measurement/S1;
.super Lcom/google/android/gms/internal/measurement/t3;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/V3;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/gms/internal/measurement/S1$d;,
        Lcom/google/android/gms/internal/measurement/S1$b;,
        Lcom/google/android/gms/internal/measurement/S1$c;,
        Lcom/google/android/gms/internal/measurement/S1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/internal/measurement/t3<",
        "Lcom/google/android/gms/internal/measurement/S1;",
        "Lcom/google/android/gms/internal/measurement/S1$a;",
        ">;",
        "Lcom/google/android/gms/internal/measurement/V3;"
    }
.end annotation


# static fields
.field private static final zzc:Lcom/google/android/gms/internal/measurement/S1;

.field private static volatile zzd:Lcom/google/android/gms/internal/measurement/Z3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/Z3<",
            "Lcom/google/android/gms/internal/measurement/S1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private zze:I

.field private zzf:I

.field private zzg:I

.field private zzh:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/S1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/S1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/measurement/S1;->zzc:Lcom/google/android/gms/internal/measurement/S1;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/measurement/S1;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/measurement/t3;->n(Ljava/lang/Class;Lcom/google/android/gms/internal/measurement/t3;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/t3;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic A()Lcom/google/android/gms/internal/measurement/S1;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/S1;->zzc:Lcom/google/android/gms/internal/measurement/S1;

    .line 2
    .line 3
    return-object v0
.end method

.method public static B()Lcom/google/android/gms/internal/measurement/S1;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/S1;->zzc:Lcom/google/android/gms/internal/measurement/S1;

    .line 2
    .line 3
    return-object v0
.end method

.method public static t()Lcom/google/android/gms/internal/measurement/S1$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/S1;->zzc:Lcom/google/android/gms/internal/measurement/S1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3;->o()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/measurement/S1$a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic u(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$b;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/S1$b;->a()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/google/android/gms/internal/measurement/S1;->zzg:I

    .line 6
    .line 7
    iget p1, p0, Lcom/google/android/gms/internal/measurement/S1;->zze:I

    .line 8
    .line 9
    or-int/lit8 p1, p1, 0x2

    .line 10
    .line 11
    iput p1, p0, Lcom/google/android/gms/internal/measurement/S1;->zze:I

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic v(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$c;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/S1$c;->a()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/google/android/gms/internal/measurement/S1;->zzh:I

    .line 6
    .line 7
    iget p1, p0, Lcom/google/android/gms/internal/measurement/S1;->zze:I

    .line 8
    .line 9
    or-int/lit8 p1, p1, 0x4

    .line 10
    .line 11
    iput p1, p0, Lcom/google/android/gms/internal/measurement/S1;->zze:I

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic w(Lcom/google/android/gms/internal/measurement/S1;Lcom/google/android/gms/internal/measurement/S1$d;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/S1$d;->a()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/google/android/gms/internal/measurement/S1;->zzf:I

    .line 6
    .line 7
    iget p1, p0, Lcom/google/android/gms/internal/measurement/S1;->zze:I

    .line 8
    .line 9
    or-int/lit8 p1, p1, 0x1

    .line 10
    .line 11
    iput p1, p0, Lcom/google/android/gms/internal/measurement/S1;->zze:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final l(I)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/D1;->a:[I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    sub-int/2addr p1, v0

    .line 5
    aget p0, p0, p1

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    throw p0

    .line 12
    :pswitch_0
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :pswitch_1
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    const-class p1, Lcom/google/android/gms/internal/measurement/S1;

    .line 22
    .line 23
    monitor-enter p1

    .line 24
    :try_start_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

    .line 25
    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    new-instance p0, Lcom/google/android/gms/internal/measurement/t3$a;

    .line 29
    .line 30
    const/4 v0, 0x5

    .line 31
    invoke-direct {p0, v0}, LGj/p;-><init>(I)V

    .line 32
    .line 33
    .line 34
    sput-object p0, Lcom/google/android/gms/internal/measurement/S1;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    move-object p0, v0

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    :goto_0
    monitor-exit p1

    .line 41
    return-object p0

    .line 42
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw p0

    .line 44
    :cond_1
    return-object p0

    .line 45
    :pswitch_2
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1;->zzc:Lcom/google/android/gms/internal/measurement/S1;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_3
    const-string v0, "zze"

    .line 49
    .line 50
    const-string v1, "zzf"

    .line 51
    .line 52
    sget-object v2, Lcom/google/android/gms/internal/measurement/a2;->a:Lcom/google/android/gms/internal/measurement/a2;

    .line 53
    .line 54
    const-string v3, "zzg"

    .line 55
    .line 56
    sget-object v4, Lcom/google/android/gms/internal/measurement/Y1;->a:Lcom/google/android/gms/internal/measurement/Y1;

    .line 57
    .line 58
    const-string v5, "zzh"

    .line 59
    .line 60
    sget-object v6, Lcom/google/android/gms/internal/measurement/Z1;->a:Lcom/google/android/gms/internal/measurement/Z1;

    .line 61
    .line 62
    filled-new-array/range {v0 .. v6}, [Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    const-string p1, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u180c\u0000\u0002\u180c\u0001\u0003\u180c\u0002"

    .line 67
    .line 68
    sget-object v0, Lcom/google/android/gms/internal/measurement/S1;->zzc:Lcom/google/android/gms/internal/measurement/S1;

    .line 69
    .line 70
    new-instance v1, Lcom/google/android/gms/internal/measurement/e4;

    .line 71
    .line 72
    invoke-direct {v1, v0, p1, p0}, Lcom/google/android/gms/internal/measurement/e4;-><init>(Lcom/google/android/gms/internal/measurement/T3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-object v1

    .line 76
    :pswitch_4
    new-instance p0, Lcom/google/android/gms/internal/measurement/S1$a;

    .line 77
    .line 78
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/S1$a;-><init>()V

    .line 79
    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_5
    new-instance p0, Lcom/google/android/gms/internal/measurement/S1;

    .line 83
    .line 84
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/S1;-><init>()V

    .line 85
    .line 86
    .line 87
    return-object p0

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final x()Lcom/google/android/gms/internal/measurement/S1$b;
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/measurement/S1;->zzg:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/S1$b;->e(I)Lcom/google/android/gms/internal/measurement/S1$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$b;->zza:Lcom/google/android/gms/internal/measurement/S1$b;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public final y()Lcom/google/android/gms/internal/measurement/S1$c;
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/measurement/S1;->zzh:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/S1$c;->e(I)Lcom/google/android/gms/internal/measurement/S1$c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$c;->zza:Lcom/google/android/gms/internal/measurement/S1$c;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public final z()Lcom/google/android/gms/internal/measurement/S1$d;
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/measurement/S1;->zzf:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/S1$d;->e(I)Lcom/google/android/gms/internal/measurement/S1$d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/google/android/gms/internal/measurement/S1$d;->zza:Lcom/google/android/gms/internal/measurement/S1$d;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.class public final Lcom/google/android/gms/internal/measurement/Q1;
.super Lcom/google/android/gms/internal/measurement/t3;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/V3;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/gms/internal/measurement/Q1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/internal/measurement/t3<",
        "Lcom/google/android/gms/internal/measurement/Q1;",
        "Lcom/google/android/gms/internal/measurement/Q1$a;",
        ">;",
        "Lcom/google/android/gms/internal/measurement/V3;"
    }
.end annotation


# static fields
.field private static final zzc:Lcom/google/android/gms/internal/measurement/Q1;

.field private static volatile zzd:Lcom/google/android/gms/internal/measurement/Z3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/Z3<",
            "Lcom/google/android/gms/internal/measurement/Q1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private zze:Lcom/google/android/gms/internal/measurement/z3;

.field private zzf:Lcom/google/android/gms/internal/measurement/z3;

.field private zzg:Lcom/google/android/gms/internal/measurement/C3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/C3<",
            "Lcom/google/android/gms/internal/measurement/I1;",
            ">;"
        }
    .end annotation
.end field

.field private zzh:Lcom/google/android/gms/internal/measurement/C3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/C3<",
            "Lcom/google/android/gms/internal/measurement/R1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/Q1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/Q1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/measurement/Q1;->zzc:Lcom/google/android/gms/internal/measurement/Q1;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/measurement/Q1;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/measurement/t3;->n(Ljava/lang/Class;Lcom/google/android/gms/internal/measurement/t3;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/t3;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/gms/internal/measurement/L3;->e:Lcom/google/android/gms/internal/measurement/L3;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zze:Lcom/google/android/gms/internal/measurement/z3;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzf:Lcom/google/android/gms/internal/measurement/z3;

    .line 9
    .line 10
    sget-object v0, Lcom/google/android/gms/internal/measurement/c4;->e:Lcom/google/android/gms/internal/measurement/c4;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzg:Lcom/google/android/gms/internal/measurement/C3;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzh:Lcom/google/android/gms/internal/measurement/C3;

    .line 15
    .line 16
    return-void
.end method

.method public static A(Lcom/google/android/gms/internal/measurement/Q1;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/c4;->e:Lcom/google/android/gms/internal/measurement/c4;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzh:Lcom/google/android/gms/internal/measurement/C3;

    .line 4
    .line 5
    return-void
.end method

.method public static B(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzh:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/C3;->c()Z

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
    shl-int/lit8 v1, v1, 0x1

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/measurement/C3;->l(I)Lcom/google/android/gms/internal/measurement/C3;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzh:Lcom/google/android/gms/internal/measurement/C3;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzh:Lcom/google/android/gms/internal/measurement/C3;

    .line 22
    .line 23
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/measurement/Q2;->g(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static D(Lcom/google/android/gms/internal/measurement/Q1;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/L3;->e:Lcom/google/android/gms/internal/measurement/L3;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zze:Lcom/google/android/gms/internal/measurement/z3;

    .line 4
    .line 5
    return-void
.end method

.method public static E(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zze:Lcom/google/android/gms/internal/measurement/z3;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lcom/google/android/gms/internal/measurement/S2;

    .line 5
    .line 6
    iget-boolean v1, v1, Lcom/google/android/gms/internal/measurement/S2;->a:Z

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
    shl-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    check-cast v0, Lcom/google/android/gms/internal/measurement/L3;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/measurement/L3;->f(I)Lcom/google/android/gms/internal/measurement/L3;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zze:Lcom/google/android/gms/internal/measurement/z3;

    .line 23
    .line 24
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zze:Lcom/google/android/gms/internal/measurement/z3;

    .line 25
    .line 26
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/measurement/Q2;->g(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static F()Lcom/google/android/gms/internal/measurement/Q1$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/Q1;->zzc:Lcom/google/android/gms/internal/measurement/Q1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3;->o()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/measurement/Q1$a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static bridge synthetic G()Lcom/google/android/gms/internal/measurement/Q1;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/Q1;->zzc:Lcom/google/android/gms/internal/measurement/Q1;

    .line 2
    .line 3
    return-object v0
.end method

.method public static H()Lcom/google/android/gms/internal/measurement/Q1;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/Q1;->zzc:Lcom/google/android/gms/internal/measurement/Q1;

    .line 2
    .line 3
    return-object v0
.end method

.method public static u(Lcom/google/android/gms/internal/measurement/Q1;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/c4;->e:Lcom/google/android/gms/internal/measurement/c4;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzg:Lcom/google/android/gms/internal/measurement/C3;

    .line 4
    .line 5
    return-void
.end method

.method public static v(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzg:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/C3;->c()Z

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
    shl-int/lit8 v1, v1, 0x1

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lcom/google/android/gms/internal/measurement/C3;->l(I)Lcom/google/android/gms/internal/measurement/C3;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzg:Lcom/google/android/gms/internal/measurement/C3;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzg:Lcom/google/android/gms/internal/measurement/C3;

    .line 22
    .line 23
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/measurement/Q2;->g(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static x(Lcom/google/android/gms/internal/measurement/Q1;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/L3;->e:Lcom/google/android/gms/internal/measurement/L3;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzf:Lcom/google/android/gms/internal/measurement/z3;

    .line 4
    .line 5
    return-void
.end method

.method public static y(Lcom/google/android/gms/internal/measurement/Q1;Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzf:Lcom/google/android/gms/internal/measurement/z3;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lcom/google/android/gms/internal/measurement/S2;

    .line 5
    .line 6
    iget-boolean v1, v1, Lcom/google/android/gms/internal/measurement/S2;->a:Z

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
    shl-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    check-cast v0, Lcom/google/android/gms/internal/measurement/L3;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/measurement/L3;->f(I)Lcom/google/android/gms/internal/measurement/L3;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzf:Lcom/google/android/gms/internal/measurement/z3;

    .line 23
    .line 24
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzf:Lcom/google/android/gms/internal/measurement/z3;

    .line 25
    .line 26
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/measurement/Q2;->g(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final C()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zze:Lcom/google/android/gms/internal/measurement/z3;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final I()Lcom/google/android/gms/internal/measurement/C3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzg:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    return-object p0
.end method

.method public final J()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzf:Lcom/google/android/gms/internal/measurement/z3;

    .line 2
    .line 3
    return-object p0
.end method

.method public final K()Lcom/google/android/gms/internal/measurement/C3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzh:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    return-object p0
.end method

.method public final L()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zze:Lcom/google/android/gms/internal/measurement/z3;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l(I)Ljava/lang/Object;
    .locals 6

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
    sget-object p0, Lcom/google/android/gms/internal/measurement/Q1;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    const-class p1, Lcom/google/android/gms/internal/measurement/Q1;

    .line 22
    .line 23
    monitor-enter p1

    .line 24
    :try_start_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/Q1;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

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
    sput-object p0, Lcom/google/android/gms/internal/measurement/Q1;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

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
    sget-object p0, Lcom/google/android/gms/internal/measurement/Q1;->zzc:Lcom/google/android/gms/internal/measurement/Q1;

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
    const-string v2, "zzg"

    .line 53
    .line 54
    const-class v3, Lcom/google/android/gms/internal/measurement/I1;

    .line 55
    .line 56
    const-string v4, "zzh"

    .line 57
    .line 58
    const-class v5, Lcom/google/android/gms/internal/measurement/R1;

    .line 59
    .line 60
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const-string p1, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b"

    .line 65
    .line 66
    sget-object v0, Lcom/google/android/gms/internal/measurement/Q1;->zzc:Lcom/google/android/gms/internal/measurement/Q1;

    .line 67
    .line 68
    new-instance v1, Lcom/google/android/gms/internal/measurement/e4;

    .line 69
    .line 70
    invoke-direct {v1, v0, p1, p0}, Lcom/google/android/gms/internal/measurement/e4;-><init>(Lcom/google/android/gms/internal/measurement/T3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return-object v1

    .line 74
    :pswitch_4
    new-instance p0, Lcom/google/android/gms/internal/measurement/Q1$a;

    .line 75
    .line 76
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/Q1$a;-><init>()V

    .line 77
    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_5
    new-instance p0, Lcom/google/android/gms/internal/measurement/Q1;

    .line 81
    .line 82
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/Q1;-><init>()V

    .line 83
    .line 84
    .line 85
    return-object p0

    .line 86
    nop

    .line 87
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

.method public final t()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzg:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final w()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzf:Lcom/google/android/gms/internal/measurement/z3;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final z()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/Q1;->zzh:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.class public final Lcom/google/android/gms/internal/measurement/t1;
.super Lcom/google/android/gms/internal/measurement/t3;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/V3;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/gms/internal/measurement/t1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/internal/measurement/t3<",
        "Lcom/google/android/gms/internal/measurement/t1;",
        "Lcom/google/android/gms/internal/measurement/t1$a;",
        ">;",
        "Lcom/google/android/gms/internal/measurement/V3;"
    }
.end annotation


# static fields
.field private static final zzc:Lcom/google/android/gms/internal/measurement/t1;

.field private static volatile zzd:Lcom/google/android/gms/internal/measurement/Z3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/Z3<",
            "Lcom/google/android/gms/internal/measurement/t1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private zze:I

.field private zzf:J

.field private zzg:Ljava/lang/String;

.field private zzh:I

.field private zzi:Lcom/google/android/gms/internal/measurement/C3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/C3<",
            "Lcom/google/android/gms/internal/measurement/x1;",
            ">;"
        }
    .end annotation
.end field

.field private zzj:Lcom/google/android/gms/internal/measurement/C3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/C3<",
            "Lcom/google/android/gms/internal/measurement/s1;",
            ">;"
        }
    .end annotation
.end field

.field private zzk:Lcom/google/android/gms/internal/measurement/C3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/C3<",
            "Lcom/google/android/gms/internal/measurement/i1;",
            ">;"
        }
    .end annotation
.end field

.field private zzl:Ljava/lang/String;

.field private zzm:Z

.field private zzn:Lcom/google/android/gms/internal/measurement/C3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/C3<",
            "Lcom/google/android/gms/internal/measurement/d2;",
            ">;"
        }
    .end annotation
.end field

.field private zzo:Lcom/google/android/gms/internal/measurement/C3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/C3<",
            "Lcom/google/android/gms/internal/measurement/r1;",
            ">;"
        }
    .end annotation
.end field

.field private zzp:Ljava/lang/String;

.field private zzq:Ljava/lang/String;

.field private zzr:Lcom/google/android/gms/internal/measurement/q1;

.field private zzs:Lcom/google/android/gms/internal/measurement/v1;

.field private zzt:Lcom/google/android/gms/internal/measurement/y1;

.field private zzu:Lcom/google/android/gms/internal/measurement/w1;

.field private zzv:Lcom/google/android/gms/internal/measurement/u1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/t1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/measurement/t1;->zzc:Lcom/google/android/gms/internal/measurement/t1;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/measurement/t1;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/measurement/t3;->n(Ljava/lang/Class;Lcom/google/android/gms/internal/measurement/t3;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/t3;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzg:Ljava/lang/String;

    .line 7
    .line 8
    sget-object v1, Lcom/google/android/gms/internal/measurement/c4;->e:Lcom/google/android/gms/internal/measurement/c4;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/google/android/gms/internal/measurement/t1;->zzi:Lcom/google/android/gms/internal/measurement/C3;

    .line 11
    .line 12
    iput-object v1, p0, Lcom/google/android/gms/internal/measurement/t1;->zzj:Lcom/google/android/gms/internal/measurement/C3;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/google/android/gms/internal/measurement/t1;->zzk:Lcom/google/android/gms/internal/measurement/C3;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzl:Ljava/lang/String;

    .line 17
    .line 18
    iput-object v1, p0, Lcom/google/android/gms/internal/measurement/t1;->zzn:Lcom/google/android/gms/internal/measurement/C3;

    .line 19
    .line 20
    iput-object v1, p0, Lcom/google/android/gms/internal/measurement/t1;->zzo:Lcom/google/android/gms/internal/measurement/C3;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzp:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzq:Ljava/lang/String;

    .line 25
    .line 26
    return-void
.end method

.method public static B()Lcom/google/android/gms/internal/measurement/t1$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/t1;->zzc:Lcom/google/android/gms/internal/measurement/t1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/t3;->o()Lcom/google/android/gms/internal/measurement/t3$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/gms/internal/measurement/t1$a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static bridge synthetic C()Lcom/google/android/gms/internal/measurement/t1;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/t1;->zzc:Lcom/google/android/gms/internal/measurement/t1;

    .line 2
    .line 3
    return-object v0
.end method

.method public static D()Lcom/google/android/gms/internal/measurement/t1;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/t1;->zzc:Lcom/google/android/gms/internal/measurement/t1;

    .line 2
    .line 3
    return-object v0
.end method

.method public static v(Lcom/google/android/gms/internal/measurement/t1;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/c4;->e:Lcom/google/android/gms/internal/measurement/c4;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzk:Lcom/google/android/gms/internal/measurement/C3;

    .line 4
    .line 5
    return-void
.end method

.method public static w(Lcom/google/android/gms/internal/measurement/t1;ILcom/google/android/gms/internal/measurement/s1;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzj:Lcom/google/android/gms/internal/measurement/C3;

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
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzj:Lcom/google/android/gms/internal/measurement/C3;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzj:Lcom/google/android/gms/internal/measurement/C3;

    .line 22
    .line 23
    invoke-interface {p0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static y(Lcom/google/android/gms/internal/measurement/t1;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/c4;->e:Lcom/google/android/gms/internal/measurement/c4;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzn:Lcom/google/android/gms/internal/measurement/C3;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final A()Lcom/google/android/gms/internal/measurement/q1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzr:Lcom/google/android/gms/internal/measurement/q1;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/google/android/gms/internal/measurement/q1;->t()Lcom/google/android/gms/internal/measurement/q1;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public final E()Lcom/google/android/gms/internal/measurement/y1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzt:Lcom/google/android/gms/internal/measurement/y1;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/google/android/gms/internal/measurement/y1;->u()Lcom/google/android/gms/internal/measurement/y1;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    return-object p0
.end method

.method public final F()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzg:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final G()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzp:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final H()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/android/gms/internal/measurement/i1;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzk:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    return-object p0
.end method

.method public final I()Lcom/google/android/gms/internal/measurement/C3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzo:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    return-object p0
.end method

.method public final J()Lcom/google/android/gms/internal/measurement/C3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzn:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    return-object p0
.end method

.method public final K()Lcom/google/android/gms/internal/measurement/C3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzi:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    return-object p0
.end method

.method public final L()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zze:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x80

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final M()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zze:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x2

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final N()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zze:I

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0x200

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final O()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zze:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final l(I)Ljava/lang/Object;
    .locals 25

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/A1;->a:[I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/lit8 v2, p1, -0x1

    .line 5
    .line 6
    aget v0, v0, v2

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0

    .line 13
    :pswitch_0
    invoke-static {v1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :pswitch_1
    sget-object v0, Lcom/google/android/gms/internal/measurement/t1;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const-class v1, Lcom/google/android/gms/internal/measurement/t1;

    .line 23
    .line 24
    monitor-enter v1

    .line 25
    :try_start_0
    sget-object v0, Lcom/google/android/gms/internal/measurement/t1;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    new-instance v0, Lcom/google/android/gms/internal/measurement/t3$a;

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    invoke-direct {v0, v2}, LGj/p;-><init>(I)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/google/android/gms/internal/measurement/t1;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    :goto_0
    monitor-exit v1

    .line 41
    return-object v0

    .line 42
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw v0

    .line 44
    :cond_1
    return-object v0

    .line 45
    :pswitch_2
    sget-object v0, Lcom/google/android/gms/internal/measurement/t1;->zzc:Lcom/google/android/gms/internal/measurement/t1;

    .line 46
    .line 47
    return-object v0

    .line 48
    :pswitch_3
    const-string v2, "zze"

    .line 49
    .line 50
    const-string v3, "zzf"

    .line 51
    .line 52
    const-string v4, "zzg"

    .line 53
    .line 54
    const-string v5, "zzh"

    .line 55
    .line 56
    const-string v6, "zzi"

    .line 57
    .line 58
    const-class v7, Lcom/google/android/gms/internal/measurement/x1;

    .line 59
    .line 60
    const-string v8, "zzj"

    .line 61
    .line 62
    const-class v9, Lcom/google/android/gms/internal/measurement/s1;

    .line 63
    .line 64
    const-string v10, "zzk"

    .line 65
    .line 66
    const-class v11, Lcom/google/android/gms/internal/measurement/i1;

    .line 67
    .line 68
    const-string v12, "zzl"

    .line 69
    .line 70
    const-string v13, "zzm"

    .line 71
    .line 72
    const-string v14, "zzn"

    .line 73
    .line 74
    const-class v15, Lcom/google/android/gms/internal/measurement/d2;

    .line 75
    .line 76
    const-string v16, "zzo"

    .line 77
    .line 78
    const-class v17, Lcom/google/android/gms/internal/measurement/r1;

    .line 79
    .line 80
    const-string v18, "zzp"

    .line 81
    .line 82
    const-string v19, "zzq"

    .line 83
    .line 84
    const-string v20, "zzr"

    .line 85
    .line 86
    const-string v21, "zzs"

    .line 87
    .line 88
    const-string v22, "zzt"

    .line 89
    .line 90
    const-string v23, "zzu"

    .line 91
    .line 92
    const-string v24, "zzv"

    .line 93
    .line 94
    filled-new-array/range {v2 .. v24}, [Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    const-string v1, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001\u1002\u0000\u0002\u1008\u0001\u0003\u1004\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u1008\u0003\u0008\u1007\u0004\t\u001b\n\u001b\u000b\u1008\u0005\u000e\u1008\u0006\u000f\u1009\u0007\u0010\u1009\u0008\u0011\u1009\t\u0012\u1009\n\u0013\u1009\u000b"

    .line 99
    .line 100
    sget-object v2, Lcom/google/android/gms/internal/measurement/t1;->zzc:Lcom/google/android/gms/internal/measurement/t1;

    .line 101
    .line 102
    new-instance v3, Lcom/google/android/gms/internal/measurement/e4;

    .line 103
    .line 104
    invoke-direct {v3, v2, v1, v0}, Lcom/google/android/gms/internal/measurement/e4;-><init>(Lcom/google/android/gms/internal/measurement/T3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    return-object v3

    .line 108
    :pswitch_4
    new-instance v0, Lcom/google/android/gms/internal/measurement/t1$a;

    .line 109
    .line 110
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/t1$a;-><init>()V

    .line 111
    .line 112
    .line 113
    return-object v0

    .line 114
    :pswitch_5
    new-instance v0, Lcom/google/android/gms/internal/measurement/t1;

    .line 115
    .line 116
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/t1;-><init>()V

    .line 117
    .line 118
    .line 119
    return-object v0

    .line 120
    nop

    .line 121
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
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzn:Lcom/google/android/gms/internal/measurement/C3;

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

.method public final u(I)Lcom/google/android/gms/internal/measurement/s1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzj:Lcom/google/android/gms/internal/measurement/C3;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/gms/internal/measurement/s1;

    .line 8
    .line 9
    return-object p0
.end method

.method public final x()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzj:Lcom/google/android/gms/internal/measurement/C3;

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

.method public final z()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/gms/internal/measurement/t1;->zzf:J

    .line 2
    .line 3
    return-wide v0
.end method

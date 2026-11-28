.class public final Lcom/google/android/gms/internal/measurement/q1$a;
.super Lcom/google/android/gms/internal/measurement/t3;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/V3;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/gms/internal/measurement/q1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/gms/internal/measurement/q1$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/internal/measurement/t3<",
        "Lcom/google/android/gms/internal/measurement/q1$a;",
        "Lcom/google/android/gms/internal/measurement/q1$a$a;",
        ">;",
        "Lcom/google/android/gms/internal/measurement/V3;"
    }
.end annotation


# static fields
.field private static final zzc:Lcom/google/android/gms/internal/measurement/q1$a;

.field private static volatile zzd:Lcom/google/android/gms/internal/measurement/Z3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/internal/measurement/Z3<",
            "Lcom/google/android/gms/internal/measurement/q1$a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private zze:I

.field private zzf:I

.field private zzg:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/q1$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/q1$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/measurement/q1$a;->zzc:Lcom/google/android/gms/internal/measurement/q1$a;

    .line 7
    .line 8
    const-class v1, Lcom/google/android/gms/internal/measurement/q1$a;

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


# virtual methods
.method public final l(I)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/A1;->a:[I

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
    sget-object p0, Lcom/google/android/gms/internal/measurement/q1$a;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    const-class p1, Lcom/google/android/gms/internal/measurement/q1$a;

    .line 22
    .line 23
    monitor-enter p1

    .line 24
    :try_start_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/q1$a;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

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
    sput-object p0, Lcom/google/android/gms/internal/measurement/q1$a;->zzd:Lcom/google/android/gms/internal/measurement/Z3;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    :goto_0
    monitor-exit p1

    .line 40
    return-object p0

    .line 41
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p0

    .line 43
    :cond_1
    return-object p0

    .line 44
    :pswitch_2
    sget-object p0, Lcom/google/android/gms/internal/measurement/q1$a;->zzc:Lcom/google/android/gms/internal/measurement/q1$a;

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_3
    const-string p0, "zze"

    .line 48
    .line 49
    const-string p1, "zzf"

    .line 50
    .line 51
    sget-object v0, Lcom/google/android/gms/internal/measurement/C1;->a:Lcom/google/android/gms/internal/measurement/C1;

    .line 52
    .line 53
    const-string v1, "zzg"

    .line 54
    .line 55
    sget-object v2, Lcom/google/android/gms/internal/measurement/B1;->a:Lcom/google/android/gms/internal/measurement/B1;

    .line 56
    .line 57
    filled-new-array {p0, p1, v0, v1, v2}, [Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-string p1, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u180c\u0000\u0002\u180c\u0001"

    .line 62
    .line 63
    sget-object v0, Lcom/google/android/gms/internal/measurement/q1$a;->zzc:Lcom/google/android/gms/internal/measurement/q1$a;

    .line 64
    .line 65
    new-instance v1, Lcom/google/android/gms/internal/measurement/e4;

    .line 66
    .line 67
    invoke-direct {v1, v0, p1, p0}, Lcom/google/android/gms/internal/measurement/e4;-><init>(Lcom/google/android/gms/internal/measurement/T3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-object v1

    .line 71
    :pswitch_4
    new-instance p0, Lcom/google/android/gms/internal/measurement/q1$a$a;

    .line 72
    .line 73
    sget-object p1, Lcom/google/android/gms/internal/measurement/q1$a;->zzc:Lcom/google/android/gms/internal/measurement/q1$a;

    .line 74
    .line 75
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/measurement/t3$b;-><init>(Lcom/google/android/gms/internal/measurement/t3;)V

    .line 76
    .line 77
    .line 78
    return-object p0

    .line 79
    :pswitch_5
    new-instance p0, Lcom/google/android/gms/internal/measurement/q1$a;

    .line 80
    .line 81
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/q1$a;-><init>()V

    .line 82
    .line 83
    .line 84
    return-object p0

    .line 85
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

.method public final t()Lcom/google/android/gms/internal/measurement/q1$d;
    .locals 1

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/measurement/q1$a;->zzg:I

    .line 2
    .line 3
    if-eqz p0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p0, v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p0, v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/q1$d;->zzc:Lcom/google/android/gms/internal/measurement/q1$d;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    sget-object p0, Lcom/google/android/gms/internal/measurement/q1$d;->zzb:Lcom/google/android/gms/internal/measurement/q1$d;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_2
    sget-object p0, Lcom/google/android/gms/internal/measurement/q1$d;->zza:Lcom/google/android/gms/internal/measurement/q1$d;

    .line 20
    .line 21
    :goto_0
    if-nez p0, :cond_3

    .line 22
    .line 23
    sget-object p0, Lcom/google/android/gms/internal/measurement/q1$d;->zza:Lcom/google/android/gms/internal/measurement/q1$d;

    .line 24
    .line 25
    :cond_3
    return-object p0
.end method

.method public final u()Lcom/google/android/gms/internal/measurement/q1$e;
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/gms/internal/measurement/q1$a;->zzf:I

    .line 2
    .line 3
    invoke-static {p0}, Lcom/google/android/gms/internal/measurement/q1$e;->a(I)Lcom/google/android/gms/internal/measurement/q1$e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/google/android/gms/internal/measurement/q1$e;->zza:Lcom/google/android/gms/internal/measurement/q1$e;

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

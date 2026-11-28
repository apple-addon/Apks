.class public final Lׅ/jp2;
.super Lׅ/gm2;
.source "_"


# static fields
.field private static final zzb:Lׅ/jp2;


# instance fields
.field private zzd:I

.field private zze:Lׅ/nm2;

.field private zzf:Ljava/lang/String;

.field private zzg:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/jp2;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/jp2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/jp2;->zzb:Lׅ/jp2;

    .line 7
    .line 8
    const-class v1, Lׅ/jp2;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lׅ/gm2;->К(Ljava/lang/Class;Lׅ/gm2;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lׅ/gm2;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/kn2;->y:Lׅ/kn2;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/jp2;->zze:Lׅ/nm2;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/jp2;->zzf:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic H(Lׅ/jp2;Z)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/jp2;->zzd:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lׅ/jp2;->zzd:I

    .line 6
    .line 7
    iput-boolean p1, p0, Lׅ/jp2;->zzg:Z

    .line 8
    .line 9
    return-void
.end method

.method public static Р()Lׅ/jp2;
    .locals 1

    .line 1
    sget-object v0, Lׅ/jp2;->zzb:Lׅ/jp2;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final A(I)Ljava/lang/Object;
    .locals 6

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p1, :cond_4

    .line 5
    .line 6
    const/4 v1, 0x5

    .line 7
    const/4 v2, 0x4

    .line 8
    const/4 v3, 0x3

    .line 9
    const/4 v4, 0x2

    .line 10
    if-eq p1, v4, :cond_3

    .line 11
    .line 12
    if-eq p1, v3, :cond_2

    .line 13
    .line 14
    if-eq p1, v2, :cond_1

    .line 15
    .line 16
    if-ne p1, v1, :cond_0

    .line 17
    .line 18
    sget-object p1, Lׅ/jp2;->zzb:Lׅ/jp2;

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    throw p1

    .line 23
    :cond_1
    new-instance p1, Lׅ/hp2;

    .line 24
    .line 25
    sget-object v0, Lׅ/jp2;->zzb:Lׅ/jp2;

    .line 26
    .line 27
    invoke-direct {p1, v0}, Lׅ/em2;-><init>(Lׅ/gm2;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_2
    new-instance p1, Lׅ/jp2;

    .line 32
    .line 33
    invoke-direct {p1}, Lׅ/jp2;-><init>()V

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_3
    new-array p1, v1, [Ljava/lang/Object;

    .line 38
    .line 39
    const-string v1, "zzd"

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    aput-object v1, p1, v5

    .line 43
    .line 44
    const-string v1, "zze"

    .line 45
    .line 46
    aput-object v1, p1, v0

    .line 47
    .line 48
    const-class v0, Lׅ/ip2;

    .line 49
    .line 50
    aput-object v0, p1, v4

    .line 51
    .line 52
    const-string v0, "zzf"

    .line 53
    .line 54
    aput-object v0, p1, v3

    .line 55
    .line 56
    const-string v0, "zzg"

    .line 57
    .line 58
    aput-object v0, p1, v2

    .line 59
    .line 60
    sget-object v0, Lׅ/jp2;->zzb:Lׅ/jp2;

    .line 61
    .line 62
    new-instance v1, Lׅ/mn2;

    .line 63
    .line 64
    const-string v2, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002\u1008\u0000\u0003\u1007\u0001"

    .line 65
    .line 66
    invoke-direct {v1, v0, v2, p1}, Lׅ/mn2;-><init>(Lׅ/cl2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_4
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    return-object p1
.end method

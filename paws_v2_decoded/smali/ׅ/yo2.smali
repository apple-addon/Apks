.class public final Lׅ/yo2;
.super Lׅ/tl2;
.source "_"


# static fields
.field private static final zzb:Lׅ/yo2;


# instance fields
.field private zzd:I

.field private zze:I

.field private zzf:Ljava/lang/Object;

.field private zzg:Lׅ/no2;

.field private zzh:Lׅ/oo2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/yo2;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/yo2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/yo2;->zzb:Lׅ/yo2;

    .line 7
    .line 8
    const-class v1, Lׅ/yo2;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lׅ/tl2;->К(Ljava/lang/Class;Lׅ/tl2;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lׅ/tl2;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lׅ/yo2;->zze:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic H(Lׅ/yo2;Lׅ/do2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/yo2;->zzf:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    iput p1, p0, Lׅ/yo2;->zze:I

    .line 5
    .line 6
    return-void
.end method

.method public static O()Lׅ/xo2;
    .locals 1

    .line 1
    sget-object v0, Lׅ/yo2;->zzb:Lׅ/yo2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/tl2;->Х()Lׅ/rl2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/xo2;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic P(Lׅ/yo2;Lׅ/jo2;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/yo2;->zzf:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 p1, 0x7

    .line 7
    iput p1, p0, Lׅ/yo2;->zze:I

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic p(Lׅ/yo2;Lׅ/bp2;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/yo2;->zzf:Ljava/lang/Object;

    .line 5
    .line 6
    const/16 p1, 0x8

    .line 7
    .line 8
    iput p1, p0, Lׅ/yo2;->zze:I

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic О(Lׅ/yo2;Lׅ/cp2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/yo2;->zzf:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    iput p1, p0, Lׅ/yo2;->zze:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic Р(Lׅ/yo2;Lׅ/fo2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/yo2;->zzf:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    iput p1, p0, Lׅ/yo2;->zze:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic р(Lׅ/yo2;Lׅ/no2;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/yo2;->zzg:Lׅ/no2;

    .line 5
    .line 6
    iget p1, p0, Lׅ/yo2;->zzd:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 9
    .line 10
    iput p1, p0, Lׅ/yo2;->zzd:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final A(I)Ljava/lang/Object;
    .locals 7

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
    sget-object p1, Lׅ/yo2;->zzb:Lׅ/yo2;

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
    new-instance p1, Lׅ/xo2;

    .line 24
    .line 25
    sget-object v0, Lׅ/yo2;->zzb:Lׅ/yo2;

    .line 26
    .line 27
    invoke-direct {p1, v0}, Lׅ/rl2;-><init>(Lׅ/tl2;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_2
    new-instance p1, Lׅ/yo2;

    .line 32
    .line 33
    invoke-direct {p1}, Lׅ/yo2;-><init>()V

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_3
    const/16 p1, 0xb

    .line 38
    .line 39
    new-array p1, p1, [Ljava/lang/Object;

    .line 40
    .line 41
    const-string v5, "zzf"

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    aput-object v5, p1, v6

    .line 45
    .line 46
    const-string v5, "zze"

    .line 47
    .line 48
    aput-object v5, p1, v0

    .line 49
    .line 50
    const-string v0, "zzd"

    .line 51
    .line 52
    aput-object v0, p1, v4

    .line 53
    .line 54
    const-string v0, "zzg"

    .line 55
    .line 56
    aput-object v0, p1, v3

    .line 57
    .line 58
    const-class v0, Lׅ/do2;

    .line 59
    .line 60
    aput-object v0, p1, v2

    .line 61
    .line 62
    const-class v0, Lׅ/fo2;

    .line 63
    .line 64
    aput-object v0, p1, v1

    .line 65
    .line 66
    const-class v0, Lׅ/cp2;

    .line 67
    .line 68
    const/4 v1, 0x6

    .line 69
    aput-object v0, p1, v1

    .line 70
    .line 71
    const-class v0, Lׅ/lo2;

    .line 72
    .line 73
    const/4 v1, 0x7

    .line 74
    aput-object v0, p1, v1

    .line 75
    .line 76
    const-string v0, "zzh"

    .line 77
    .line 78
    const/16 v1, 0x8

    .line 79
    .line 80
    aput-object v0, p1, v1

    .line 81
    .line 82
    const-class v0, Lׅ/jo2;

    .line 83
    .line 84
    const/16 v1, 0x9

    .line 85
    .line 86
    aput-object v0, p1, v1

    .line 87
    .line 88
    const-class v0, Lׅ/bp2;

    .line 89
    .line 90
    const/16 v1, 0xa

    .line 91
    .line 92
    aput-object v0, p1, v1

    .line 93
    .line 94
    sget-object v0, Lׅ/yo2;->zzb:Lׅ/yo2;

    .line 95
    .line 96
    new-instance v1, Lׅ/zm2;

    .line 97
    .line 98
    const-string v2, "\u0004\u0008\u0001\u0001\u0001\u0008\u0008\u0000\u0000\u0000\u0001\u1009\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006\u1009\u0001\u0007<\u0000\u0008<\u0000"

    .line 99
    .line 100
    invoke-direct {v1, v0, v2, p1}, Lׅ/zm2;-><init>(Lׅ/pk2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-object v1

    .line 104
    :cond_4
    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    return-object p1
.end method

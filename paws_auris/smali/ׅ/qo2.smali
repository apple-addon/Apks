.class public final Lׅ/qo2;
.super Lׅ/gm2;
.source "_"


# static fields
.field private static final zzb:Lׅ/qo2;


# instance fields
.field private zzd:I

.field private zze:I

.field private zzf:Ljava/lang/Object;

.field private zzg:I

.field private zzh:Lׅ/vo2;

.field private zzi:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/qo2;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/qo2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/qo2;->zzb:Lׅ/qo2;

    .line 7
    .line 8
    const-class v1, Lׅ/qo2;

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
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lׅ/qo2;->zze:I

    .line 6
    .line 7
    return-void
.end method

.method public static H([BLׅ/vl2;)Lׅ/qo2;
    .locals 7

    .line 1
    sget-object v0, Lׅ/qo2;->zzb:Lׅ/qo2;

    .line 2
    .line 3
    array-length v5, p0

    .line 4
    if-nez v5, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x4

    .line 8
    invoke-virtual {v0, v1}, Lׅ/qo2;->A(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v2, v0

    .line 13
    check-cast v2, Lׅ/gm2;

    .line 14
    .line 15
    :try_start_0
    sget-object v0, Lׅ/jn2;->А:Lׅ/jn2;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lׅ/jn2;->В(Ljava/lang/Class;)Lׅ/nn2;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v6, Lׅ/hl2;

    .line 26
    .line 27
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    move-object v3, p0

    .line 35
    invoke-interface/range {v1 .. v6}, Lׅ/nn2;->у(Ljava/lang/Object;[BIILׅ/hl2;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v1, v2}, Lׅ/nn2;->А(Ljava/lang/Object;)V
    :try_end_0
    .catch Lׅ/sm2; {:try_start_0 .. :try_end_0} :catch_3
    .catch Lׅ/un2; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    move-object v0, v2

    .line 42
    :goto_0
    if-eqz v0, :cond_2

    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    invoke-static {v0, p0}, Lׅ/gm2;->А(Lׅ/gm2;Z)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    new-instance p0, Lׅ/un2;

    .line 53
    .line 54
    invoke-direct {p0}, Lׅ/un2;-><init>()V

    .line 55
    .line 56
    .line 57
    new-instance p1, Lׅ/sm2;

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1

    .line 67
    :cond_2
    :goto_1
    check-cast v0, Lׅ/qo2;

    .line 68
    .line 69
    return-object v0

    .line 70
    :catch_0
    new-instance p0, Lׅ/sm2;

    .line 71
    .line 72
    const-string p1, "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."

    .line 73
    .line 74
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0

    .line 78
    :catch_1
    move-exception v0

    .line 79
    move-object p0, v0

    .line 80
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    instance-of p1, p1, Lׅ/sm2;

    .line 85
    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Lׅ/sm2;

    .line 93
    .line 94
    throw p0

    .line 95
    :cond_3
    new-instance p1, Lׅ/sm2;

    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-direct {p1, v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    throw p1

    .line 105
    :catch_2
    move-exception v0

    .line 106
    move-object p0, v0

    .line 107
    new-instance p1, Lׅ/sm2;

    .line 108
    .line 109
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1

    .line 117
    :catch_3
    move-exception v0

    .line 118
    move-object p0, v0

    .line 119
    throw p0
.end method

.method public static synthetic O(Lׅ/qo2;Lׅ/rp2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/qo2;->zzf:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x6

    .line 4
    iput p1, p0, Lׅ/qo2;->zze:I

    .line 5
    .line 6
    return-void
.end method

.method public static P(Lׅ/qo2;Lׅ/xo2;)V
    .locals 0

    .line 1
    iget p1, p1, Lׅ/xo2;->B:I

    .line 2
    .line 3
    iput p1, p0, Lׅ/qo2;->zzi:I

    .line 4
    .line 5
    iget p1, p0, Lׅ/qo2;->zzd:I

    .line 6
    .line 7
    or-int/lit8 p1, p1, 0x4

    .line 8
    .line 9
    iput p1, p0, Lׅ/qo2;->zzd:I

    .line 10
    .line 11
    return-void
.end method

.method public static o()Lׅ/oo2;
    .locals 1

    .line 1
    sget-object v0, Lׅ/qo2;->zzb:Lׅ/qo2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/gm2;->Х()Lׅ/em2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/oo2;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic p(Lׅ/qo2;Lׅ/dp2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/qo2;->zzf:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    iput p1, p0, Lׅ/qo2;->zze:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic О(Lׅ/qo2;Lׅ/jp2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/qo2;->zzf:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 p1, 0x7

    .line 4
    iput p1, p0, Lׅ/qo2;->zze:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic о(Lׅ/qo2;I)V
    .locals 0

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    iput p1, p0, Lׅ/qo2;->zzg:I

    .line 4
    .line 5
    iget p1, p0, Lׅ/qo2;->zzd:I

    .line 6
    .line 7
    or-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    iput p1, p0, Lׅ/qo2;->zzd:I

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic р(Lׅ/qo2;Lׅ/vo2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/qo2;->zzh:Lׅ/vo2;

    .line 2
    .line 3
    iget p1, p0, Lׅ/qo2;->zzd:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    iput p1, p0, Lׅ/qo2;->zzd:I

    .line 8
    .line 9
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
    sget-object p1, Lׅ/qo2;->zzb:Lׅ/qo2;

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
    new-instance p1, Lׅ/oo2;

    .line 24
    .line 25
    sget-object v0, Lׅ/qo2;->zzb:Lׅ/qo2;

    .line 26
    .line 27
    invoke-direct {p1, v0}, Lׅ/em2;-><init>(Lׅ/gm2;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_2
    new-instance p1, Lׅ/qo2;

    .line 32
    .line 33
    invoke-direct {p1}, Lׅ/qo2;-><init>()V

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
    sget-object v0, Lׅ/al2;->А:Lׅ/al2;

    .line 59
    .line 60
    aput-object v0, p1, v2

    .line 61
    .line 62
    const-string v0, "zzh"

    .line 63
    .line 64
    aput-object v0, p1, v1

    .line 65
    .line 66
    const-class v0, Lׅ/dp2;

    .line 67
    .line 68
    const/4 v1, 0x6

    .line 69
    aput-object v0, p1, v1

    .line 70
    .line 71
    const-string v0, "zzi"

    .line 72
    .line 73
    const/4 v1, 0x7

    .line 74
    aput-object v0, p1, v1

    .line 75
    .line 76
    sget-object v0, Lׅ/al2;->х:Lׅ/al2;

    .line 77
    .line 78
    const/16 v1, 0x8

    .line 79
    .line 80
    aput-object v0, p1, v1

    .line 81
    .line 82
    const-class v0, Lׅ/rp2;

    .line 83
    .line 84
    const/16 v1, 0x9

    .line 85
    .line 86
    aput-object v0, p1, v1

    .line 87
    .line 88
    const-class v0, Lׅ/jp2;

    .line 89
    .line 90
    const/16 v1, 0xa

    .line 91
    .line 92
    aput-object v0, p1, v1

    .line 93
    .line 94
    sget-object v0, Lׅ/qo2;->zzb:Lׅ/qo2;

    .line 95
    .line 96
    new-instance v1, Lׅ/mn2;

    .line 97
    .line 98
    const-string v2, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001\u180c\u0000\u0002\u1009\u0001\u0004<\u0000\u0005\u180c\u0002\u0006<\u0000\u0007<\u0000"

    .line 99
    .line 100
    invoke-direct {v1, v0, v2, p1}, Lׅ/mn2;-><init>(Lׅ/cl2;Ljava/lang/String;[Ljava/lang/Object;)V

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

.method public final Р()Lׅ/jp2;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/qo2;->zze:I

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/qo2;->zzf:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/jp2;

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    invoke-static {}, Lׅ/jp2;->Р()Lׅ/jp2;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

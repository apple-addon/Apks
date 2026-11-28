.class public final Lׅ/rt2;
.super Lׅ/jv2;
.source "_"


# static fields
.field private static final zzb:Lׅ/rt2;


# instance fields
.field private zzd:I

.field private zze:I

.field private zzf:I

.field private zzg:Lׅ/nv2;

.field private zzh:Lׅ/nv2;

.field private zzi:I

.field private zzj:Lׅ/lv2;

.field private zzk:Z

.field private zzl:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/rt2;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/rt2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/rt2;->zzb:Lׅ/rt2;

    .line 7
    .line 8
    const-class v1, Lׅ/rt2;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lׅ/jv2;->х(Ljava/lang/Class;Lׅ/jv2;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lׅ/jv2;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lׅ/cw2;->y:Lׅ/cw2;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/rt2;->zzg:Lׅ/nv2;

    .line 7
    .line 8
    iput-object v0, p0, Lׅ/rt2;->zzh:Lׅ/nv2;

    .line 9
    .line 10
    sget-object v0, Lׅ/kv2;->y:Lׅ/kv2;

    .line 11
    .line 12
    iput-object v0, p0, Lׅ/rt2;->zzj:Lׅ/lv2;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final x(ILׅ/jv2;)Ljava/lang/Object;
    .locals 6

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    if-eqz p1, :cond_4

    .line 5
    .line 6
    const/4 v0, 0x5

    .line 7
    const/4 v1, 0x4

    .line 8
    const/4 v2, 0x3

    .line 9
    const/4 v3, 0x2

    .line 10
    if-eq p1, v3, :cond_3

    .line 11
    .line 12
    if-eq p1, v2, :cond_2

    .line 13
    .line 14
    if-eq p1, v1, :cond_1

    .line 15
    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    sget-object p1, Lׅ/rt2;->zzb:Lׅ/rt2;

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
    new-instance p1, Lׅ/qt2;

    .line 24
    .line 25
    sget-object p2, Lׅ/rt2;->zzb:Lׅ/rt2;

    .line 26
    .line 27
    invoke-direct {p1, p2}, Lׅ/iv2;-><init>(Lׅ/jv2;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_2
    new-instance p1, Lׅ/rt2;

    .line 32
    .line 33
    invoke-direct {p1}, Lׅ/rt2;-><init>()V

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_3
    const/16 p1, 0xf

    .line 38
    .line 39
    new-array p1, p1, [Ljava/lang/Object;

    .line 40
    .line 41
    const-string v4, "zzd"

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    aput-object v4, p1, v5

    .line 45
    .line 46
    const-string v4, "zze"

    .line 47
    .line 48
    aput-object v4, p1, p2

    .line 49
    .line 50
    sget-object p2, Lׅ/ta0;->H:Lׅ/ta0;

    .line 51
    .line 52
    aput-object p2, p1, v3

    .line 53
    .line 54
    const-string v3, "zzf"

    .line 55
    .line 56
    aput-object v3, p1, v2

    .line 57
    .line 58
    sget-object v2, Lׅ/ya0;->X:Lׅ/ya0;

    .line 59
    .line 60
    aput-object v2, p1, v1

    .line 61
    .line 62
    const-string v1, "zzg"

    .line 63
    .line 64
    aput-object v1, p1, v0

    .line 65
    .line 66
    const/4 v0, 0x6

    .line 67
    const-class v1, Lׅ/rr2;

    .line 68
    .line 69
    aput-object v1, p1, v0

    .line 70
    .line 71
    const-string v0, "zzh"

    .line 72
    .line 73
    const/4 v2, 0x7

    .line 74
    aput-object v0, p1, v2

    .line 75
    .line 76
    const/16 v0, 0x8

    .line 77
    .line 78
    aput-object v1, p1, v0

    .line 79
    .line 80
    const-string v0, "zzi"

    .line 81
    .line 82
    const/16 v1, 0x9

    .line 83
    .line 84
    aput-object v0, p1, v1

    .line 85
    .line 86
    sget-object v0, Lׅ/sa0;->x:Lׅ/sa0;

    .line 87
    .line 88
    const/16 v1, 0xa

    .line 89
    .line 90
    aput-object v0, p1, v1

    .line 91
    .line 92
    const-string v0, "zzj"

    .line 93
    .line 94
    const/16 v1, 0xb

    .line 95
    .line 96
    aput-object v0, p1, v1

    .line 97
    .line 98
    const/16 v0, 0xc

    .line 99
    .line 100
    aput-object p2, p1, v0

    .line 101
    .line 102
    const-string p2, "zzk"

    .line 103
    .line 104
    const/16 v0, 0xd

    .line 105
    .line 106
    aput-object p2, p1, v0

    .line 107
    .line 108
    const-string p2, "zzl"

    .line 109
    .line 110
    const/16 v0, 0xe

    .line 111
    .line 112
    aput-object p2, p1, v0

    .line 113
    .line 114
    sget-object p2, Lׅ/rt2;->zzb:Lׅ/rt2;

    .line 115
    .line 116
    new-instance v0, Lׅ/dw2;

    .line 117
    .line 118
    const-string v1, "\u0001\u0008\u0000\u0001\u0001\u0008\u0008\u0000\u0003\u0000\u0001\u180c\u0000\u0002\u180c\u0001\u0003\u001b\u0004\u001b\u0005\u180c\u0002\u0006\u082c\u0007\u1007\u0003\u0008\u1007\u0004"

    .line 119
    .line 120
    invoke-direct {v0, p2, v1, p1}, Lׅ/dw2;-><init>(Lׅ/xu2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    return-object v0

    .line 124
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1
.end method

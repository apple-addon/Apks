.class public final Lz3/k;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:I

.field public static final b:Ljava/util/UUID;

.field public static final c:Ljava/util/UUID;

.field public static final d:Ljava/util/UUID;

.field public static final e:Ljava/util/UUID;

.field public static final f:Ljava/util/UUID;

.field public static final g:Ljava/util/UUID;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    invoke-static {}, Landroid/os/IBinder;->getSuggestedMaxIpcSizeBytes()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput v0, Lz3/k;->a:I

    .line 6
    .line 7
    new-instance v0, Ljava/util/UUID;

    .line 8
    .line 9
    const-wide/16 v1, 0x0

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v1, v2}, Ljava/util/UUID;-><init>(JJ)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lz3/k;->b:Ljava/util/UUID;

    .line 15
    .line 16
    new-instance v0, Ljava/util/UUID;

    .line 17
    .line 18
    const-wide v1, 0x1077efecc0b24d02L

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    const-wide v3, -0x531cc3e1ad1d04b5L    # -1.8442503140481377E-92

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    invoke-direct {v0, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lz3/k;->c:Ljava/util/UUID;

    .line 32
    .line 33
    new-instance v0, Ljava/util/UUID;

    .line 34
    .line 35
    const-wide v1, -0x1d8e62a7567a4c37L    # -1.6229728350858627E166

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    const-wide v3, 0x781ab030af78d30eL    # 3.524813189889319E270

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    invoke-direct {v0, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lz3/k;->d:Ljava/util/UUID;

    .line 49
    .line 50
    new-instance v0, Ljava/util/UUID;

    .line 51
    .line 52
    const-wide v1, -0x121074568629b532L    # -3.563403477674908E221

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    const-wide v3, -0x5c37d8232ae2de13L

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    invoke-direct {v0, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lz3/k;->e:Ljava/util/UUID;

    .line 66
    .line 67
    new-instance v0, Ljava/util/UUID;

    .line 68
    .line 69
    const-wide v1, -0x65fb0f8667bfbd7aL

    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    const-wide v3, -0x546d19a41f77a06bL    # -8.640911267670052E-99

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    invoke-direct {v0, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    .line 80
    .line 81
    .line 82
    sput-object v0, Lz3/k;->f:Ljava/util/UUID;

    .line 83
    .line 84
    new-instance v0, Ljava/util/UUID;

    .line 85
    .line 86
    const-wide v1, 0x7de02f8a7ea24ea4L    # 2.1170806122482887E298

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    const-wide v3, -0x6979324a0b1b7f1eL

    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    invoke-direct {v0, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    .line 97
    .line 98
    .line 99
    sput-object v0, Lz3/k;->g:Ljava/util/UUID;

    .line 100
    .line 101
    return-void
.end method

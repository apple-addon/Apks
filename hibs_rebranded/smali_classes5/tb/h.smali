.class public abstract Ltb/h;
.super Lsb/b;
.source "SourceFile"


# static fields
.field public static final fb:Lorg/slf4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Ltb/h;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ltb/h;->fb:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lsb/b;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public F0([BI)I
    .locals 3

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput-byte v1, p1, p2

    .line 5
    .line 6
    add-int/lit8 v2, p2, 0x2

    .line 7
    .line 8
    aput-byte v1, p1, v0

    .line 9
    .line 10
    add-int/lit8 v0, p2, 0x3

    .line 11
    .line 12
    aput-byte v1, p1, v2

    .line 13
    .line 14
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lsb/b;->b4:I

    .line 19
    .line 20
    iget v1, p0, Lsb/b;->Ta:I

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iput v0, p0, Lsb/b;->Ta:I

    .line 25
    .line 26
    :cond_0
    add-int/lit8 v0, p2, 0x7

    .line 27
    .line 28
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iput v0, p0, Lsb/b;->h4:I

    .line 33
    .line 34
    add-int/lit8 v0, p2, 0xb

    .line 35
    .line 36
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput v0, p0, Lsb/b;->I4:I

    .line 41
    .line 42
    add-int/lit8 v0, p2, 0xf

    .line 43
    .line 44
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iput v0, p0, Lsb/b;->R4:I

    .line 49
    .line 50
    add-int/lit8 v0, p2, 0x13

    .line 51
    .line 52
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iput v0, p0, Lsb/b;->h5:I

    .line 57
    .line 58
    add-int/lit8 v0, p2, 0x17

    .line 59
    .line 60
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {p0, v0}, Lsb/b;->j1(I)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v0, p2, 0x1b

    .line 68
    .line 69
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput v0, p0, Lsb/b;->h6:I

    .line 74
    .line 75
    add-int/lit8 v0, p2, 0x1f

    .line 76
    .line 77
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iput v0, p0, Lsb/b;->R8:I

    .line 82
    .line 83
    add-int/lit8 v0, p2, 0x23

    .line 84
    .line 85
    aget-byte p1, p1, v0

    .line 86
    .line 87
    and-int/lit16 p1, p1, 0xff

    .line 88
    .line 89
    iput p1, p0, Lsb/b;->ba:I

    .line 90
    .line 91
    add-int/lit8 v0, p2, 0x25

    .line 92
    .line 93
    if-eqz p1, :cond_1

    .line 94
    .line 95
    sget-object p1, Ltb/h;->fb:Lorg/slf4j/Logger;

    .line 96
    .line 97
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    if-eqz v1, :cond_1

    .line 102
    .line 103
    new-instance v1, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v2, "setupCount is not zero: "

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget v2, p0, Lsb/b;->ba:I

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-interface {p1, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_1
    sub-int/2addr v0, p2

    .line 126
    return v0
.end method

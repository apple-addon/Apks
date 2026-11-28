.class public abstract LXb/N;
.super LXb/Z;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LXb/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public k([BI)I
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
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, LXb/Z;->p2:I

    .line 19
    .line 20
    iget v1, p0, LXb/Z;->V3:I

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iput v0, p0, LXb/Z;->V3:I

    .line 25
    .line 26
    :cond_0
    add-int/lit8 v0, p2, 0x7

    .line 27
    .line 28
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iput v0, p0, LXb/Z;->q2:I

    .line 33
    .line 34
    add-int/lit8 v0, p2, 0xb

    .line 35
    .line 36
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput v0, p0, LXb/Z;->x2:I

    .line 41
    .line 42
    add-int/lit8 v0, p2, 0xf

    .line 43
    .line 44
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    iput v0, p0, LXb/Z;->y2:I

    .line 49
    .line 50
    add-int/lit8 v0, p2, 0x13

    .line 51
    .line 52
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iput v0, p0, LXb/Z;->C2:I

    .line 57
    .line 58
    add-int/lit8 v0, p2, 0x17

    .line 59
    .line 60
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, p0, LXb/Z;->b4:I

    .line 65
    .line 66
    add-int/lit8 v0, p2, 0x1b

    .line 67
    .line 68
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iput v0, p0, LXb/Z;->I2:I

    .line 73
    .line 74
    add-int/lit8 v0, p2, 0x1f

    .line 75
    .line 76
    invoke-static {p1, v0}, LXb/y;->h([BI)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    iput v0, p0, LXb/Z;->V2:I

    .line 81
    .line 82
    add-int/lit8 v0, p2, 0x23

    .line 83
    .line 84
    aget-byte p1, p1, v0

    .line 85
    .line 86
    and-int/lit16 p1, p1, 0xff

    .line 87
    .line 88
    iput p1, p0, LXb/Z;->h3:I

    .line 89
    .line 90
    add-int/lit8 v0, p2, 0x25

    .line 91
    .line 92
    if-eqz p1, :cond_1

    .line 93
    .line 94
    sget p1, LYb/f;->b:I

    .line 95
    .line 96
    const/4 v1, 0x3

    .line 97
    if-lt p1, v1, :cond_1

    .line 98
    .line 99
    sget-object p1, LXb/y;->z:LYb/f;

    .line 100
    .line 101
    new-instance v1, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    .line 105
    .line 106
    const-string v2, "setupCount is not zero: "

    .line 107
    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    iget v2, p0, LXb/Z;->h3:I

    .line 112
    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {p1, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_1
    sub-int/2addr v0, p2

    .line 124
    return v0
.end method

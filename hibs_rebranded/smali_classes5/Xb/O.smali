.class public LXb/O;
.super LXb/c;
.source "SourceFile"


# static fields
.field public static final I4:I = 0x0

.field public static final R4:I = 0x10

.field public static final R8:I = 0x40

.field public static final Sa:I = 0x4000

.field public static final Ta:I = 0x10

.field public static final Ua:I = 0x0

.field public static final V3:I = 0x1

.field public static final Va:I = 0x1

.field public static final Wa:I = 0x2

.field public static final Xa:I

.field public static final b4:I = 0x2

.field public static final ba:I = 0x1000

.field public static final h4:I = 0x4

.field public static final h5:I = 0x20

.field public static final h6:I = 0x30


# instance fields
.field public C2:I

.field public I2:I

.field public V2:I

.field public h3:I

.field public q3:I

.field public x2:I

.field public y2:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "jcifs.smb.client.OpenAndX.ReadAndX"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput v0, LXb/O;->Xa:I

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IILXb/y;)V
    .locals 1

    .line 1
    invoke-direct {p0, p4}, LXb/c;-><init>(LXb/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXb/y;->w:Ljava/lang/String;

    .line 5
    .line 6
    const/16 p1, 0x2d

    .line 7
    .line 8
    iput-byte p1, p0, LXb/y;->c:B

    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    and-int/2addr p2, p1

    .line 12
    iput p2, p0, LXb/O;->y2:I

    .line 13
    .line 14
    const/4 p4, 0x2

    .line 15
    if-ne p2, p1, :cond_0

    .line 16
    .line 17
    iput p4, p0, LXb/O;->y2:I

    .line 18
    .line 19
    :cond_0
    iget p1, p0, LXb/O;->y2:I

    .line 20
    .line 21
    const/16 p2, 0x40

    .line 22
    .line 23
    or-int/2addr p1, p2

    .line 24
    and-int/lit8 p1, p1, -0x2

    .line 25
    .line 26
    iput p1, p0, LXb/O;->y2:I

    .line 27
    .line 28
    const/16 p1, 0x16

    .line 29
    .line 30
    iput p1, p0, LXb/O;->C2:I

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    iput p1, p0, LXb/O;->I2:I

    .line 34
    .line 35
    and-int/lit8 p1, p3, 0x40

    .line 36
    .line 37
    const/16 v0, 0x10

    .line 38
    .line 39
    if-ne p1, p2, :cond_2

    .line 40
    .line 41
    and-int/lit8 p1, p3, 0x10

    .line 42
    .line 43
    if-ne p1, v0, :cond_1

    .line 44
    .line 45
    const/16 p1, 0x12

    .line 46
    .line 47
    iput p1, p0, LXb/O;->h3:I

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iput p4, p0, LXb/O;->h3:I

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    and-int/lit8 p1, p3, 0x10

    .line 54
    .line 55
    if-ne p1, v0, :cond_4

    .line 56
    .line 57
    const/16 p1, 0x20

    .line 58
    .line 59
    and-int/lit8 p2, p3, 0x20

    .line 60
    .line 61
    if-ne p2, p1, :cond_3

    .line 62
    .line 63
    iput v0, p0, LXb/O;->h3:I

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const/16 p1, 0x11

    .line 67
    .line 68
    iput p1, p0, LXb/O;->h3:I

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    const/4 p1, 0x1

    .line 72
    iput p1, p0, LXb/O;->h3:I

    .line 73
    .line 74
    :goto_0
    return-void
.end method


# virtual methods
.method public D(B)I
    .locals 1

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget p1, LXb/O;->Xa:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public d([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public k([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public t([BI)I
    .locals 2

    .line 1
    iget-boolean v0, p0, LXb/y;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    add-int/lit8 v0, p2, 0x1

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    aput-byte v1, p1, p2

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, p2

    .line 12
    :goto_0
    iget-object v1, p0, LXb/y;->w:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p0, v1, p1, v0}, LXb/y;->z(Ljava/lang/String;[BI)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    add-int/2addr v0, p1

    .line 19
    sub-int/2addr v0, p2

    .line 20
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "SmbComOpenAndX["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, LXb/c;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",flags=0x"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, LXb/O;->x2:I

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ",desiredAccess=0x"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v2, p0, LXb/O;->y2:I

    .line 41
    .line 42
    const/4 v4, 0x4

    .line 43
    invoke-static {v2, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, ",searchAttributes=0x"

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget v2, p0, LXb/O;->C2:I

    .line 56
    .line 57
    invoke-static {v2, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, ",fileAttributes=0x"

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget v2, p0, LXb/O;->I2:I

    .line 70
    .line 71
    invoke-static {v2, v4}, LYb/e;->d(II)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v2, ",creationTime="

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    new-instance v2, Ljava/util/Date;

    .line 84
    .line 85
    iget v4, p0, LXb/O;->V2:I

    .line 86
    .line 87
    int-to-long v4, v4

    .line 88
    invoke-direct {v2, v4, v5}, Ljava/util/Date;-><init>(J)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v2, ",openFunction=0x"

    .line 95
    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    iget v2, p0, LXb/O;->h3:I

    .line 100
    .line 101
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v2, ",allocationSize="

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget v2, p0, LXb/O;->q3:I

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v2, ",fileName="

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    iget-object v2, p0, LXb/y;->w:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v2, "]"

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return-object v0
.end method

.method public y([BI)I
    .locals 4

    .line 1
    iget v0, p0, LXb/O;->x2:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LXb/y;->v(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    iget v1, p0, LXb/O;->y2:I

    .line 10
    .line 11
    int-to-long v1, v1

    .line 12
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x4

    .line 16
    .line 17
    iget v1, p0, LXb/O;->C2:I

    .line 18
    .line 19
    int-to-long v1, v1

    .line 20
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, p2, 0x6

    .line 24
    .line 25
    iget v1, p0, LXb/O;->I2:I

    .line 26
    .line 27
    int-to-long v1, v1

    .line 28
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, p2, 0x8

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    iput v1, p0, LXb/O;->V2:I

    .line 35
    .line 36
    int-to-long v2, v1

    .line 37
    invoke-static {v2, v3, p1, v0}, LXb/y;->w(J[BI)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v0, p2, 0xc

    .line 41
    .line 42
    iget v2, p0, LXb/O;->h3:I

    .line 43
    .line 44
    int-to-long v2, v2

    .line 45
    invoke-static {v2, v3, p1, v0}, LXb/y;->v(J[BI)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v0, p2, 0xe

    .line 49
    .line 50
    iget v2, p0, LXb/O;->q3:I

    .line 51
    .line 52
    int-to-long v2, v2

    .line 53
    invoke-static {v2, v3, p1, v0}, LXb/y;->w(J[BI)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v0, p2, 0x12

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    :goto_0
    const/16 v3, 0x8

    .line 60
    .line 61
    if-ge v2, v3, :cond_0

    .line 62
    .line 63
    add-int/lit8 v3, v0, 0x1

    .line 64
    .line 65
    aput-byte v1, p1, v0

    .line 66
    .line 67
    add-int/lit8 v2, v2, 0x1

    .line 68
    .line 69
    move v0, v3

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    sub-int/2addr v0, p2

    .line 72
    return v0
.end method

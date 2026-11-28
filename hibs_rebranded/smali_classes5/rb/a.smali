.class public Lrb/a;
.super Lsb/a;
.source "SourceFile"


# static fields
.field public static final Db:I = -0x1

.field public static final Eb:I = -0x80000000

.field public static final Fb:[Ljava/lang/String;


# instance fields
.field public Ab:Ljava/lang/String;

.field public Bb:Ljava/lang/String;

.field public Cb:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "WrLehDO\u0000B16BBDz\u0000"

    .line 2
    .line 3
    const-string v1, "WrLehDz\u0000B16BBDz\u0000"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lrb/a;->Fb:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Ldb/i;Ljava/lang/String;I)V
    .locals 2

    .line 1
    const/16 v0, 0x25

    .line 2
    .line 3
    const/16 v1, 0x68

    .line 4
    .line 5
    invoke-direct {p0, p1, v0, v1}, Lsb/a;-><init>(Ldb/i;BB)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lrb/a;->Bb:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Lrb/a;->Ab:Ljava/lang/String;

    .line 12
    .line 13
    iput p3, p0, Lrb/a;->Cb:I

    .line 14
    .line 15
    const-string p1, "\\PIPE\\LANMAN"

    .line 16
    .line 17
    iput-object p1, p0, Lsb/a;->db:Ljava/lang/String;

    .line 18
    .line 19
    const/16 p1, 0x8

    .line 20
    .line 21
    iput p1, p0, Lsb/a;->Xa:I

    .line 22
    .line 23
    const/16 p1, 0x4000

    .line 24
    .line 25
    iput p1, p0, Lsb/a;->Ya:I

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    iput-byte p1, p0, Lsb/a;->Za:B

    .line 29
    .line 30
    iput p1, p0, Lsb/a;->bb:I

    .line 31
    .line 32
    const/16 p1, 0x1388

    .line 33
    .line 34
    iput p1, p0, Lsb/a;->ab:I

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public c1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public d1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public e1([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public g1(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0}, Lsb/a;->reset()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lrb/a;->Bb:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public l1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public m1([BI)I
    .locals 7

    .line 1
    invoke-virtual {p0}, Lsb/a;->Z0()B

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x68

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    :goto_0
    :try_start_0
    sget-object v1, Lrb/a;->Fb:[Ljava/lang/String;

    .line 15
    .line 16
    aget-object v1, v1, v0

    .line 17
    .line 18
    const-string v4, "ASCII"

    .line 19
    .line 20
    invoke-virtual {v1, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 21
    .line 22
    .line 23
    move-result-object v1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    invoke-virtual {p0}, Lsb/a;->Z0()B

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    and-int/lit16 v4, v4, 0xff

    .line 29
    .line 30
    int-to-long v4, v4

    .line 31
    invoke-static {v4, v5, p1, p2}, LFb/a;->f(J[BI)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v4, p2, 0x2

    .line 35
    .line 36
    array-length v5, v1

    .line 37
    invoke-static {v1, v3, p1, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 38
    .line 39
    .line 40
    array-length v1, v1

    .line 41
    add-int/2addr v4, v1

    .line 42
    const-wide/16 v5, 0x1

    .line 43
    .line 44
    invoke-static {v5, v6, p1, v4}, LFb/a;->f(J[BI)V

    .line 45
    .line 46
    .line 47
    add-int/lit8 v1, v4, 0x2

    .line 48
    .line 49
    iget v5, p0, Lsb/a;->Ya:I

    .line 50
    .line 51
    int-to-long v5, v5

    .line 52
    invoke-static {v5, v6, p1, v1}, LFb/a;->f(J[BI)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v1, v4, 0x4

    .line 56
    .line 57
    iget v5, p0, Lrb/a;->Cb:I

    .line 58
    .line 59
    int-to-long v5, v5

    .line 60
    invoke-static {v5, v6, p1, v1}, LFb/a;->g(J[BI)V

    .line 61
    .line 62
    .line 63
    add-int/lit8 v4, v4, 0x8

    .line 64
    .line 65
    iget-object v1, p0, Lrb/a;->Ab:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p0, v1, p1, v4, v3}, Lpb/c;->X0(Ljava/lang/String;[BIZ)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    add-int/2addr v4, v1

    .line 76
    if-ne v0, v2, :cond_1

    .line 77
    .line 78
    iget-object v0, p0, Lrb/a;->Bb:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p0, v0, p1, v4, v3}, Lpb/c;->X0(Ljava/lang/String;[BIZ)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    add-int/2addr v4, p1

    .line 89
    :cond_1
    sub-int/2addr v4, p2

    .line 90
    return v4

    .line 91
    :catch_0
    return v3
.end method

.method public n1([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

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
    const-string v2, "NetServerEnum2["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lsb/a;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",name="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lsb/a;->db:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",serverTypes="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, Lrb/a;->Cb:I

    .line 36
    .line 37
    const/4 v3, -0x1

    .line 38
    if-ne v2, v3, :cond_0

    .line 39
    .line 40
    const-string v2, "SV_TYPE_ALL"

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const-string v2, "SV_TYPE_DOMAIN_ENUM"

    .line 44
    .line 45
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v2, "]"

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-object v0
.end method

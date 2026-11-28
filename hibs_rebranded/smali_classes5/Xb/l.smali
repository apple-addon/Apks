.class public LXb/l;
.super LXb/Y;
.source "SourceFile"


# static fields
.field public static final ub:I = -0x1

.field public static final vb:I = -0x80000000

.field public static final wb:[Ljava/lang/String;


# instance fields
.field public rb:Ljava/lang/String;

.field public sb:Ljava/lang/String;

.field public tb:I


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
    sput-object v0, LXb/l;->wb:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, LXb/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LXb/l;->sb:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p1, p0, LXb/l;->rb:Ljava/lang/String;

    .line 8
    .line 9
    iput p2, p0, LXb/l;->tb:I

    .line 10
    .line 11
    const/16 p1, 0x25

    .line 12
    .line 13
    iput-byte p1, p0, LXb/y;->c:B

    .line 14
    .line 15
    const/16 p1, 0x68

    .line 16
    .line 17
    iput-byte p1, p0, LXb/Y;->Ta:B

    .line 18
    .line 19
    const-string p1, "\\PIPE\\LANMAN"

    .line 20
    .line 21
    iput-object p1, p0, LXb/Y;->Ua:Ljava/lang/String;

    .line 22
    .line 23
    const/16 p1, 0x8

    .line 24
    .line 25
    iput p1, p0, LXb/Y;->h5:I

    .line 26
    .line 27
    const/16 p1, 0x4000

    .line 28
    .line 29
    iput p1, p0, LXb/Y;->h6:I

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    iput-byte p1, p0, LXb/Y;->R8:B

    .line 33
    .line 34
    iput p1, p0, LXb/Y;->Sa:I

    .line 35
    .line 36
    const/16 p1, 0x1388

    .line 37
    .line 38
    iput p1, p0, LXb/Y;->ba:I

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public D([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public E([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public G(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0}, LXb/Y;->r()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LXb/l;->sb:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public H([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public I([BI)I
    .locals 7

    .line 1
    iget-byte v0, p0, LXb/Y;->Ta:B

    .line 2
    .line 3
    const/16 v1, 0x68

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    :goto_0
    :try_start_0
    sget-object v1, LXb/l;->wb:[Ljava/lang/String;

    .line 13
    .line 14
    aget-object v1, v1, v0

    .line 15
    .line 16
    const-string v4, "ASCII"

    .line 17
    .line 18
    invoke-virtual {v1, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 19
    .line 20
    .line 21
    move-result-object v1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    iget-byte v4, p0, LXb/Y;->Ta:B

    .line 23
    .line 24
    and-int/lit16 v4, v4, 0xff

    .line 25
    .line 26
    int-to-long v4, v4

    .line 27
    invoke-static {v4, v5, p1, p2}, LXb/y;->v(J[BI)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v4, p2, 0x2

    .line 31
    .line 32
    array-length v5, v1

    .line 33
    invoke-static {v1, v3, p1, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 34
    .line 35
    .line 36
    array-length v1, v1

    .line 37
    add-int/2addr v4, v1

    .line 38
    const-wide/16 v5, 0x1

    .line 39
    .line 40
    invoke-static {v5, v6, p1, v4}, LXb/y;->v(J[BI)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v4, 0x2

    .line 44
    .line 45
    iget v5, p0, LXb/Y;->h6:I

    .line 46
    .line 47
    int-to-long v5, v5

    .line 48
    invoke-static {v5, v6, p1, v1}, LXb/y;->v(J[BI)V

    .line 49
    .line 50
    .line 51
    add-int/lit8 v1, v4, 0x4

    .line 52
    .line 53
    iget v5, p0, LXb/l;->tb:I

    .line 54
    .line 55
    int-to-long v5, v5

    .line 56
    invoke-static {v5, v6, p1, v1}, LXb/y;->w(J[BI)V

    .line 57
    .line 58
    .line 59
    add-int/lit8 v4, v4, 0x8

    .line 60
    .line 61
    iget-object v1, p0, LXb/l;->rb:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p0, v1, p1, v4, v3}, LXb/y;->A(Ljava/lang/String;[BIZ)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    add-int/2addr v4, v1

    .line 72
    if-ne v0, v2, :cond_1

    .line 73
    .line 74
    iget-object v0, p0, LXb/l;->sb:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p0, v0, p1, v4, v3}, LXb/y;->A(Ljava/lang/String;[BIZ)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    add-int/2addr v4, p1

    .line 85
    :cond_1
    sub-int/2addr v4, p2

    .line 86
    return v4

    .line 87
    :catch_0
    return v3
.end method

.method public J([BI)I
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
    invoke-super {p0}, LXb/Y;->toString()Ljava/lang/String;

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
    iget-object v2, p0, LXb/Y;->Ua:Ljava/lang/String;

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
    iget v2, p0, LXb/l;->tb:I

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

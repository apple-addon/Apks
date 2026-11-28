.class public LYb/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:[B

.field public b:I

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LYb/i;->a([BII)V

    return-void
.end method


# virtual methods
.method public a([BII)V
    .locals 7

    .line 1
    const/16 v0, 0x100

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    iput-object v1, p0, LYb/i;->a:[B

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, p0, LYb/i;->b:I

    .line 9
    .line 10
    :goto_0
    iget v2, p0, LYb/i;->b:I

    .line 11
    .line 12
    if-ge v2, v0, :cond_0

    .line 13
    .line 14
    iget-object v3, p0, LYb/i;->a:[B

    .line 15
    .line 16
    int-to-byte v4, v2

    .line 17
    aput-byte v4, v3, v2

    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    iput v2, p0, LYb/i;->b:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iput v1, p0, LYb/i;->c:I

    .line 25
    .line 26
    iput v1, p0, LYb/i;->b:I

    .line 27
    .line 28
    :goto_1
    iget v2, p0, LYb/i;->b:I

    .line 29
    .line 30
    if-ge v2, v0, :cond_1

    .line 31
    .line 32
    iget v3, p0, LYb/i;->c:I

    .line 33
    .line 34
    rem-int v4, v2, p3

    .line 35
    .line 36
    add-int/2addr v4, p2

    .line 37
    aget-byte v4, p1, v4

    .line 38
    .line 39
    add-int/2addr v3, v4

    .line 40
    iget-object v4, p0, LYb/i;->a:[B

    .line 41
    .line 42
    aget-byte v5, v4, v2

    .line 43
    .line 44
    add-int/2addr v3, v5

    .line 45
    and-int/lit16 v3, v3, 0xff

    .line 46
    .line 47
    iput v3, p0, LYb/i;->c:I

    .line 48
    .line 49
    aget-byte v6, v4, v3

    .line 50
    .line 51
    aput-byte v6, v4, v2

    .line 52
    .line 53
    aput-byte v5, v4, v3

    .line 54
    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    iput v2, p0, LYb/i;->b:I

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    iput v1, p0, LYb/i;->c:I

    .line 61
    .line 62
    iput v1, p0, LYb/i;->b:I

    .line 63
    .line 64
    return-void
.end method

.method public b([BII[BI)V
    .locals 5

    .line 1
    add-int/2addr p3, p2

    .line 2
    :goto_0
    if-ge p2, p3, :cond_0

    .line 3
    .line 4
    iget v0, p0, LYb/i;->b:I

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    and-int/lit16 v0, v0, 0xff

    .line 9
    .line 10
    iput v0, p0, LYb/i;->b:I

    .line 11
    .line 12
    iget v1, p0, LYb/i;->c:I

    .line 13
    .line 14
    iget-object v2, p0, LYb/i;->a:[B

    .line 15
    .line 16
    aget-byte v3, v2, v0

    .line 17
    .line 18
    add-int/2addr v1, v3

    .line 19
    and-int/lit16 v1, v1, 0xff

    .line 20
    .line 21
    iput v1, p0, LYb/i;->c:I

    .line 22
    .line 23
    aget-byte v4, v2, v1

    .line 24
    .line 25
    aput-byte v4, v2, v0

    .line 26
    .line 27
    aput-byte v3, v2, v1

    .line 28
    .line 29
    add-int/lit8 v1, p5, 0x1

    .line 30
    .line 31
    add-int/lit8 v4, p2, 0x1

    .line 32
    .line 33
    aget-byte p2, p1, p2

    .line 34
    .line 35
    aget-byte v0, v2, v0

    .line 36
    .line 37
    add-int/2addr v0, v3

    .line 38
    and-int/lit16 v0, v0, 0xff

    .line 39
    .line 40
    aget-byte v0, v2, v0

    .line 41
    .line 42
    xor-int/2addr p2, v0

    .line 43
    int-to-byte p2, p2

    .line 44
    aput-byte p2, p4, p5

    .line 45
    .line 46
    move p5, v1

    .line 47
    move p2, v4

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    return-void
.end method

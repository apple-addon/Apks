.class public abstract Lׅ/zx1;
.super Lׅ/ce;
.source "_"


# instance fields
.field public final B:Ljava/lang/String;

.field public А:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lׅ/y10;Lׅ/l30;)V
    .locals 3

    .line 1
    invoke-direct {p0, p2}, Lׅ/ce;-><init>(Lׅ/y10;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/zx1;->B:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz p3, :cond_9

    .line 7
    .line 8
    iget p2, p3, Lׅ/l30;->X:I

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    add-int/2addr p2, v0

    .line 12
    iput p2, p3, Lׅ/l30;->X:I

    .line 13
    .line 14
    iget-object p2, p3, Lׅ/l30;->A:Ljava/nio/MappedByteBuffer;

    .line 15
    .line 16
    if-eqz p2, :cond_6

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/nio/Buffer;->position()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    add-int/lit8 v2, v2, -0x8

    .line 27
    .line 28
    if-le v1, v2, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->getInt()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-gt v0, v1, :cond_4

    .line 36
    .line 37
    const v0, 0x100001

    .line 38
    .line 39
    .line 40
    if-ge v1, v0, :cond_4

    .line 41
    .line 42
    iget-object v0, p3, Lׅ/l30;->y:[B

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    array-length v2, v0

    .line 47
    if-ge v2, v1, :cond_2

    .line 48
    .line 49
    :cond_1
    mul-int/lit8 v0, v1, 0x2

    .line 50
    .line 51
    const/high16 v2, 0x100000

    .line 52
    .line 53
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    new-array v0, v0, [B

    .line 58
    .line 59
    iput-object v0, p3, Lׅ/l30;->y:[B

    .line 60
    .line 61
    :cond_2
    invoke-virtual {p2}, Ljava/nio/Buffer;->position()I

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    sub-int/2addr v2, v1

    .line 70
    if-le p3, v2, :cond_3

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    const/4 p3, 0x0

    .line 74
    invoke-virtual {p2, v0, p3, v1}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 75
    .line 76
    .line 77
    new-instance p2, Ljava/lang/String;

    .line 78
    .line 79
    sget-object v2, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 80
    .line 81
    invoke-direct {p2, v0, p3, v1, v2}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    if-nez v1, :cond_5

    .line 86
    .line 87
    const-string p2, ""

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_5
    const/4 p2, 0x0

    .line 91
    :goto_0
    if-nez p2, :cond_7

    .line 92
    .line 93
    :cond_6
    :goto_1
    move-object p2, p1

    .line 94
    :cond_7
    if-nez p2, :cond_8

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_8
    move-object p1, p2

    .line 98
    :cond_9
    :goto_2
    iput-object p1, p0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 99
    .line 100
    return-void
.end method


# virtual methods
.method public final x()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final y()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zx1;->B:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Х(Ljava/lang/Object;)V
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final у(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/ce;->В:Lׅ/y10;

    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/y10;->А()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

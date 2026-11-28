.class public final Lׅ/n82;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final y:[Lׅ/x61;


# instance fields
.field public A:I

.field public B:Z

.field public final X:Ljava/lang/Object;

.field public x:[Ljava/lang/Object;

.field public А:I

.field public В:I

.field public Х:I

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lׅ/x61;

    .line 3
    .line 4
    sput-object v0, Lׅ/n82;->y:[Lׅ/x61;

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lׅ/x61;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lׅ/x61;-><init>(Z)V

    iput-object v0, p0, Lׅ/n82;->X:Ljava/lang/Object;

    .line 3
    sget-object v0, Lׅ/n82;->y:[Lׅ/x61;

    iput-object v0, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    const/4 v0, 0x4

    .line 4
    iput v0, p0, Lׅ/n82;->В:I

    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lׅ/n82;->A:I

    return-void
.end method

.method public constructor <init>(Lokio/Buffer;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Lׅ/n82;->X:Ljava/lang/Object;

    const p1, 0x7fffffff

    .line 8
    iput p1, p0, Lׅ/n82;->В:I

    const/16 p1, 0x1000

    .line 9
    iput p1, p0, Lׅ/n82;->А:I

    const/16 p1, 0x8

    .line 10
    new-array p1, p1, [Lׅ/jb0;

    iput-object p1, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    const/4 p1, 0x7

    .line 11
    iput p1, p0, Lׅ/n82;->A:I

    return-void
.end method


# virtual methods
.method public A()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/n82;->А:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/n82;->Х:I

    .line 4
    .line 5
    add-int/2addr v1, v0

    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v2, [Lׅ/x61;

    .line 11
    .line 12
    array-length v3, v2

    .line 13
    if-lt v1, v3, :cond_0

    .line 14
    .line 15
    array-length v2, v2

    .line 16
    sub-int/2addr v1, v2

    .line 17
    :cond_0
    if-ltz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Lׅ/n82;->х(II)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public B(I)Lׅ/x61;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Lׅ/x61;

    .line 4
    .line 5
    iget v1, p0, Lׅ/n82;->х:I

    .line 6
    .line 7
    if-lt p1, v1, :cond_2

    .line 8
    .line 9
    iget v2, p0, Lׅ/n82;->Х:I

    .line 10
    .line 11
    add-int/2addr v2, v1

    .line 12
    if-ge p1, v2, :cond_2

    .line 13
    .line 14
    iget v2, p0, Lׅ/n82;->А:I

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    sub-int v1, p1, v1

    .line 18
    .line 19
    array-length v2, v0

    .line 20
    if-lt v1, v2, :cond_0

    .line 21
    .line 22
    array-length v2, v0

    .line 23
    sub-int/2addr v1, v2

    .line 24
    :cond_0
    aget-object v0, v0, v1

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iput p1, v0, Lׅ/x61;->B:I

    .line 29
    .line 30
    :cond_1
    return-object v0

    .line 31
    :cond_2
    new-instance v0, Ljava/lang/RuntimeException;

    .line 32
    .line 33
    iget v1, p0, Lׅ/n82;->х:I

    .line 34
    .line 35
    iget v2, p0, Lׅ/n82;->Х:I

    .line 36
    .line 37
    add-int/2addr v2, v1

    .line 38
    const-string v3, " is out of visible posses ["

    .line 39
    .line 40
    const-string v4, "-"

    .line 41
    .line 42
    const-string v5, "pos="

    .line 43
    .line 44
    invoke-static {v5, p1, v3, v1, v4}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string v1, ")"

    .line 49
    .line 50
    invoke-static {v2, v1, p1}, Lׅ/fw1;->Х(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public X(ILׅ/x61;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Lׅ/x61;

    .line 4
    .line 5
    iget v1, p0, Lׅ/n82;->A:I

    .line 6
    .line 7
    if-ltz v1, :cond_3

    .line 8
    .line 9
    iget v1, p0, Lׅ/n82;->х:I

    .line 10
    .line 11
    if-lt p1, v1, :cond_2

    .line 12
    .line 13
    iget v2, p0, Lׅ/n82;->Х:I

    .line 14
    .line 15
    add-int/2addr v2, v1

    .line 16
    if-ge p1, v2, :cond_2

    .line 17
    .line 18
    iget v2, p0, Lׅ/n82;->А:I

    .line 19
    .line 20
    sub-int/2addr v1, v2

    .line 21
    sub-int v1, p1, v1

    .line 22
    .line 23
    array-length v2, v0

    .line 24
    if-lt v1, v2, :cond_0

    .line 25
    .line 26
    array-length v2, v0

    .line 27
    sub-int/2addr v1, v2

    .line 28
    :cond_0
    if-eqz p2, :cond_1

    .line 29
    .line 30
    iput p1, p2, Lׅ/x61;->B:I

    .line 31
    .line 32
    :cond_1
    aput-object p2, v0, v1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    new-instance p2, Ljava/lang/RuntimeException;

    .line 36
    .line 37
    const-string v0, "pos="

    .line 38
    .line 39
    const-string v1, " is out of visible posses"

    .line 40
    .line 41
    invoke-static {p1, v0, v1}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p2

    .line 49
    :cond_3
    new-instance p1, Ljava/lang/RuntimeException;

    .line 50
    .line 51
    const-string p2, "non inited ring"

    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public x(II)V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/n82;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/x61;

    .line 4
    .line 5
    iget v1, p0, Lׅ/n82;->х:I

    .line 6
    .line 7
    if-lt p1, v1, :cond_0

    .line 8
    .line 9
    iget v2, p0, Lׅ/n82;->Х:I

    .line 10
    .line 11
    add-int/2addr v1, v2

    .line 12
    if-ge p1, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lׅ/n82;->B(I)Lׅ/x61;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v1, v0

    .line 20
    :goto_0
    iget v2, p0, Lׅ/n82;->х:I

    .line 21
    .line 22
    if-lt p2, v2, :cond_1

    .line 23
    .line 24
    iget v3, p0, Lׅ/n82;->Х:I

    .line 25
    .line 26
    add-int/2addr v2, v3

    .line 27
    if-ge p2, v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Lׅ/n82;->B(I)Lׅ/x61;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-object v2, v0

    .line 35
    :goto_1
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x1

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_2

    .line 47
    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1, v4}, Lׅ/x61;->х(Z)V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_3

    .line 59
    .line 60
    invoke-virtual {p0, p1, v2}, Lׅ/n82;->X(ILׅ/x61;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_2
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_4

    .line 68
    .line 69
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_4

    .line 74
    .line 75
    if-eqz v2, :cond_5

    .line 76
    .line 77
    invoke-virtual {v2, v4}, Lׅ/x61;->х(Z)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_4
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-nez p1, :cond_5

    .line 86
    .line 87
    invoke-virtual {p0, p2, v1}, Lׅ/n82;->X(ILׅ/x61;)V

    .line 88
    .line 89
    .line 90
    :cond_5
    return-void
.end method

.method public y(Lokio/ByteString;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/n82;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lokio/Buffer;

    .line 4
    .line 5
    const-string v1, "data"

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lׅ/de0;->В:[I

    .line 11
    .line 12
    invoke-virtual {p1}, Lokio/ByteString;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    move-wide v6, v2

    .line 20
    const/4 v5, 0x0

    .line 21
    :goto_0
    if-ge v5, v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, v5}, Lokio/ByteString;->getByte(I)B

    .line 24
    .line 25
    .line 26
    move-result v8

    .line 27
    sget-object v9, Lׅ/fc2;->В:[B

    .line 28
    .line 29
    and-int/lit16 v8, v8, 0xff

    .line 30
    .line 31
    sget-object v9, Lׅ/de0;->B:[B

    .line 32
    .line 33
    aget-byte v8, v9, v8

    .line 34
    .line 35
    int-to-long v8, v8

    .line 36
    add-long/2addr v6, v8

    .line 37
    add-int/lit8 v5, v5, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v1, 0x7

    .line 41
    int-to-long v8, v1

    .line 42
    add-long/2addr v6, v8

    .line 43
    const/4 v1, 0x3

    .line 44
    shr-long v5, v6, v1

    .line 45
    .line 46
    long-to-int v1, v5

    .line 47
    invoke-virtual {p1}, Lokio/ByteString;->size()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    const/16 v6, 0x7f

    .line 52
    .line 53
    if-ge v1, v5, :cond_4

    .line 54
    .line 55
    new-instance v1, Lokio/Buffer;

    .line 56
    .line 57
    invoke-direct {v1}, Lokio/Buffer;-><init>()V

    .line 58
    .line 59
    .line 60
    sget-object v5, Lׅ/de0;->В:[I

    .line 61
    .line 62
    invoke-virtual {p1}, Lokio/ByteString;->size()I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    const/4 v7, 0x0

    .line 67
    :goto_1
    if-ge v4, v5, :cond_2

    .line 68
    .line 69
    invoke-virtual {p1, v4}, Lokio/ByteString;->getByte(I)B

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    sget-object v9, Lׅ/fc2;->В:[B

    .line 74
    .line 75
    and-int/lit16 v8, v8, 0xff

    .line 76
    .line 77
    sget-object v9, Lׅ/de0;->В:[I

    .line 78
    .line 79
    aget v9, v9, v8

    .line 80
    .line 81
    sget-object v10, Lׅ/de0;->B:[B

    .line 82
    .line 83
    aget-byte v8, v10, v8

    .line 84
    .line 85
    shl-long/2addr v2, v8

    .line 86
    int-to-long v9, v9

    .line 87
    or-long/2addr v2, v9

    .line 88
    add-int/2addr v7, v8

    .line 89
    :goto_2
    const/16 v8, 0x8

    .line 90
    .line 91
    if-lt v7, v8, :cond_1

    .line 92
    .line 93
    add-int/lit8 v7, v7, -0x8

    .line 94
    .line 95
    shr-long v8, v2, v7

    .line 96
    .line 97
    long-to-int v9, v8

    .line 98
    invoke-interface {v1, v9}, Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    if-lez v7, :cond_3

    .line 106
    .line 107
    rsub-int/lit8 p1, v7, 0x8

    .line 108
    .line 109
    shl-long/2addr v2, p1

    .line 110
    const-wide/16 v4, 0xff

    .line 111
    .line 112
    ushr-long/2addr v4, v7

    .line 113
    or-long/2addr v2, v4

    .line 114
    long-to-int p1, v2

    .line 115
    invoke-interface {v1, p1}, Lokio/BufferedSink;->writeByte(I)Lokio/BufferedSink;

    .line 116
    .line 117
    .line 118
    :cond_3
    invoke-virtual {v1}, Lokio/Buffer;->readByteString()Lokio/ByteString;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, Lokio/ByteString;->size()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    const/16 v2, 0x80

    .line 127
    .line 128
    invoke-virtual {p0, v1, v6, v2}, Lׅ/n82;->К(III)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, p1}, Lokio/Buffer;->write(Lokio/ByteString;)Lokio/Buffer;

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_4
    invoke-virtual {p1}, Lokio/ByteString;->size()I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    invoke-virtual {p0, v1, v6, v4}, Lׅ/n82;->К(III)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, p1}, Lokio/Buffer;->write(Lokio/ByteString;)Lokio/Buffer;

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method public А(Lׅ/jb0;)V
    .locals 6

    .line 1
    iget v0, p1, Lׅ/jb0;->А:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/n82;->А:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-le v0, v1, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, [Lׅ/jb0;

    .line 11
    .line 12
    array-length v0, p1

    .line 13
    invoke-static {v2, v0, p1}, Lkotlin/collections/ArraysKt;->K(II[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, [Lׅ/jb0;

    .line 19
    .line 20
    array-length p1, p1

    .line 21
    add-int/lit8 p1, p1, -0x1

    .line 22
    .line 23
    iput p1, p0, Lׅ/n82;->A:I

    .line 24
    .line 25
    iput v2, p0, Lׅ/n82;->х:I

    .line 26
    .line 27
    iput v2, p0, Lׅ/n82;->Х:I

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iget v3, p0, Lׅ/n82;->Х:I

    .line 31
    .line 32
    add-int/2addr v3, v0

    .line 33
    sub-int/2addr v3, v1

    .line 34
    invoke-virtual {p0, v3}, Lׅ/n82;->В(I)V

    .line 35
    .line 36
    .line 37
    iget v1, p0, Lׅ/n82;->х:I

    .line 38
    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    iget-object v3, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v3, [Lׅ/jb0;

    .line 44
    .line 45
    array-length v4, v3

    .line 46
    if-le v1, v4, :cond_1

    .line 47
    .line 48
    array-length v1, v3

    .line 49
    mul-int/lit8 v1, v1, 0x2

    .line 50
    .line 51
    new-array v1, v1, [Lׅ/jb0;

    .line 52
    .line 53
    array-length v4, v3

    .line 54
    array-length v5, v3

    .line 55
    invoke-static {v3, v2, v1, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v2, [Lׅ/jb0;

    .line 61
    .line 62
    array-length v2, v2

    .line 63
    add-int/lit8 v2, v2, -0x1

    .line 64
    .line 65
    iput v2, p0, Lׅ/n82;->A:I

    .line 66
    .line 67
    iput-object v1, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 68
    .line 69
    :cond_1
    iget v1, p0, Lׅ/n82;->A:I

    .line 70
    .line 71
    add-int/lit8 v2, v1, -0x1

    .line 72
    .line 73
    iput v2, p0, Lׅ/n82;->A:I

    .line 74
    .line 75
    iget-object v2, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, [Lׅ/jb0;

    .line 78
    .line 79
    aput-object p1, v2, v1

    .line 80
    .line 81
    iget p1, p0, Lׅ/n82;->х:I

    .line 82
    .line 83
    add-int/lit8 p1, p1, 0x1

    .line 84
    .line 85
    iput p1, p0, Lׅ/n82;->х:I

    .line 86
    .line 87
    iget p1, p0, Lׅ/n82;->Х:I

    .line 88
    .line 89
    add-int/2addr p1, v0

    .line 90
    iput p1, p0, Lׅ/n82;->Х:I

    .line 91
    .line 92
    return-void
.end method

.method public В(I)V
    .locals 4

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, [Lׅ/jb0;

    .line 6
    .line 7
    array-length v0, v0

    .line 8
    add-int/lit8 v0, v0, -0x1

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    iget v2, p0, Lׅ/n82;->A:I

    .line 12
    .line 13
    if-lt v0, v2, :cond_0

    .line 14
    .line 15
    if-lez p1, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, [Lׅ/jb0;

    .line 20
    .line 21
    aget-object v2, v2, v0

    .line 22
    .line 23
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget v2, v2, Lׅ/jb0;->А:I

    .line 27
    .line 28
    sub-int/2addr p1, v2

    .line 29
    iget v2, p0, Lׅ/n82;->Х:I

    .line 30
    .line 31
    iget-object v3, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, [Lׅ/jb0;

    .line 34
    .line 35
    aget-object v3, v3, v0

    .line 36
    .line 37
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget v3, v3, Lׅ/jb0;->А:I

    .line 41
    .line 42
    sub-int/2addr v2, v3

    .line 43
    iput v2, p0, Lׅ/n82;->Х:I

    .line 44
    .line 45
    iget v2, p0, Lׅ/n82;->х:I

    .line 46
    .line 47
    add-int/lit8 v2, v2, -0x1

    .line 48
    .line 49
    iput v2, p0, Lׅ/n82;->х:I

    .line 50
    .line 51
    add-int/lit8 v1, v1, 0x1

    .line 52
    .line 53
    add-int/lit8 v0, v0, -0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object p1, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p1, [Lׅ/jb0;

    .line 59
    .line 60
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    add-int v0, v2, v1

    .line 63
    .line 64
    iget v3, p0, Lׅ/n82;->х:I

    .line 65
    .line 66
    invoke-static {p1, v2, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, [Lׅ/jb0;

    .line 72
    .line 73
    iget v0, p0, Lׅ/n82;->A:I

    .line 74
    .line 75
    add-int/lit8 v0, v0, 0x1

    .line 76
    .line 77
    add-int v2, v0, v1

    .line 78
    .line 79
    const/4 v3, 0x0

    .line 80
    invoke-static {p1, v0, v2, v3}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget p1, p0, Lׅ/n82;->A:I

    .line 84
    .line 85
    add-int/2addr p1, v1

    .line 86
    iput p1, p0, Lׅ/n82;->A:I

    .line 87
    .line 88
    :cond_1
    return-void
.end method

.method public К(III)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/n82;->X:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lokio/Buffer;

    .line 4
    .line 5
    if-ge p1, p2, :cond_0

    .line 6
    .line 7
    or-int/2addr p1, p3

    .line 8
    invoke-virtual {v0, p1}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    or-int/2addr p3, p2

    .line 13
    invoke-virtual {v0, p3}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 14
    .line 15
    .line 16
    sub-int/2addr p1, p2

    .line 17
    :goto_0
    const/16 p2, 0x80

    .line 18
    .line 19
    if-lt p1, p2, :cond_1

    .line 20
    .line 21
    and-int/lit8 p3, p1, 0x7f

    .line 22
    .line 23
    or-int/2addr p2, p3

    .line 24
    invoke-virtual {v0, p2}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 25
    .line 26
    .line 27
    ushr-int/lit8 p1, p1, 0x7

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v0, p1}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public Х(II)V
    .locals 11

    .line 1
    iget v0, p0, Lׅ/n82;->х:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/n82;->А:I

    .line 4
    .line 5
    iget v2, p0, Lׅ/n82;->A:I

    .line 6
    .line 7
    iget v3, p0, Lׅ/n82;->Х:I

    .line 8
    .line 9
    if-ltz p1, :cond_1c

    .line 10
    .line 11
    const/4 v4, -0x1

    .line 12
    if-ge p2, p1, :cond_0

    .line 13
    .line 14
    sub-int v5, p2, p1

    .line 15
    .line 16
    if-ne v5, v4, :cond_1c

    .line 17
    .line 18
    :cond_0
    add-int v5, v0, v3

    .line 19
    .line 20
    const/4 v6, 0x1

    .line 21
    sub-int/2addr v5, v6

    .line 22
    iget-boolean v7, p0, Lׅ/n82;->B:Z

    .line 23
    .line 24
    if-eqz v7, :cond_2

    .line 25
    .line 26
    if-le p1, v0, :cond_1

    .line 27
    .line 28
    move p1, v0

    .line 29
    :cond_1
    if-ge p2, v5, :cond_2

    .line 30
    .line 31
    move p2, v5

    .line 32
    :cond_2
    if-ne p1, v0, :cond_3

    .line 33
    .line 34
    if-ne p2, v5, :cond_3

    .line 35
    .line 36
    return-void

    .line 37
    :cond_3
    iget-object v5, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v5, [Lׅ/x61;

    .line 40
    .line 41
    const/4 v7, 0x0

    .line 42
    if-ltz v2, :cond_7

    .line 43
    .line 44
    array-length v8, v5

    .line 45
    if-gt v1, v2, :cond_4

    .line 46
    .line 47
    sub-int v9, v2, v1

    .line 48
    .line 49
    :goto_0
    add-int/2addr v9, v6

    .line 50
    goto :goto_1

    .line 51
    :cond_4
    sub-int v9, v8, v1

    .line 52
    .line 53
    add-int/2addr v9, v2

    .line 54
    goto :goto_0

    .line 55
    :goto_1
    if-ltz v9, :cond_6

    .line 56
    .line 57
    if-gt v9, v8, :cond_6

    .line 58
    .line 59
    if-eq v9, v3, :cond_8

    .line 60
    .line 61
    if-nez v3, :cond_5

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_5
    new-instance p1, Ljava/lang/RuntimeException;

    .line 65
    .line 66
    const-string p2, " != mVisibleLen="

    .line 67
    .line 68
    const-string v0, " mFirstVisibleIndex="

    .line 69
    .line 70
    const-string v4, "visibleItems="

    .line 71
    .line 72
    invoke-static {v4, v9, p2, v3, v0}, Lׅ/fw1;->О(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    const-string v0, " mLastVisibleIndex="

    .line 77
    .line 78
    const-string v3, " mItemRing.length="

    .line 79
    .line 80
    invoke-static {p2, v1, v0, v2, v3}, Lׅ/su0;->d(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p1

    .line 94
    :cond_6
    new-instance p1, Ljava/lang/RuntimeException;

    .line 95
    .line 96
    const-string p2, "bad visibleItems="

    .line 97
    .line 98
    invoke-static {v9, p2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p1

    .line 106
    :cond_7
    const/4 v9, 0x0

    .line 107
    :cond_8
    :goto_2
    sub-int v3, v0, v1

    .line 108
    .line 109
    if-lez v9, :cond_10

    .line 110
    .line 111
    add-int/2addr v9, v0

    .line 112
    sub-int/2addr v9, v6

    .line 113
    if-lt p1, v0, :cond_b

    .line 114
    .line 115
    if-gt p1, v9, :cond_b

    .line 116
    .line 117
    if-le p1, v0, :cond_a

    .line 118
    .line 119
    array-length v8, v5

    .line 120
    add-int/lit8 v10, p1, -0x1

    .line 121
    .line 122
    sub-int/2addr v10, v3

    .line 123
    if-lt v10, v8, :cond_9

    .line 124
    .line 125
    sub-int/2addr v10, v8

    .line 126
    :cond_9
    invoke-virtual {p0, v1, v10}, Lׅ/n82;->х(II)V

    .line 127
    .line 128
    .line 129
    :cond_a
    const/4 v8, 0x1

    .line 130
    goto :goto_3

    .line 131
    :cond_b
    const/4 v8, 0x0

    .line 132
    :goto_3
    sub-int/2addr v0, v6

    .line 133
    if-lt p2, v0, :cond_e

    .line 134
    .line 135
    if-gt p2, v9, :cond_e

    .line 136
    .line 137
    if-ge p2, v9, :cond_d

    .line 138
    .line 139
    array-length v0, v5

    .line 140
    add-int/lit8 v9, p2, 0x1

    .line 141
    .line 142
    sub-int/2addr v9, v3

    .line 143
    if-lt v9, v0, :cond_c

    .line 144
    .line 145
    sub-int/2addr v9, v0

    .line 146
    :cond_c
    invoke-virtual {p0, v9, v2}, Lׅ/n82;->х(II)V

    .line 147
    .line 148
    .line 149
    :cond_d
    add-int/lit8 v8, v8, 0x1

    .line 150
    .line 151
    :cond_e
    if-eqz v8, :cond_f

    .line 152
    .line 153
    if-gez p2, :cond_11

    .line 154
    .line 155
    :cond_f
    invoke-virtual {p0, v1, v2}, Lׅ/n82;->х(II)V

    .line 156
    .line 157
    .line 158
    :cond_10
    const/4 v8, 0x0

    .line 159
    :cond_11
    sub-int v0, p2, p1

    .line 160
    .line 161
    add-int/lit8 v1, v0, 0x1

    .line 162
    .line 163
    iget-object v2, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v2, [Lׅ/x61;

    .line 166
    .line 167
    array-length v9, v2

    .line 168
    if-ge v9, v1, :cond_15

    .line 169
    .line 170
    if-lt v1, v6, :cond_14

    .line 171
    .line 172
    iget p2, p0, Lׅ/n82;->В:I

    .line 173
    .line 174
    add-int/2addr p2, v1

    .line 175
    new-array p2, p2, [Lׅ/x61;

    .line 176
    .line 177
    array-length v3, v2

    .line 178
    if-lez v3, :cond_13

    .line 179
    .line 180
    iget v3, p0, Lׅ/n82;->х:I

    .line 181
    .line 182
    if-gt p1, v3, :cond_12

    .line 183
    .line 184
    sub-int/2addr v3, p1

    .line 185
    iget v4, p0, Lׅ/n82;->А:I

    .line 186
    .line 187
    invoke-static {v2, v4, p2, v3}, Lׅ/dc0;->B([Lׅ/x61;I[Lׅ/x61;I)V

    .line 188
    .line 189
    .line 190
    goto :goto_4

    .line 191
    :cond_12
    if-le p1, v3, :cond_13

    .line 192
    .line 193
    sub-int v3, p1, v3

    .line 194
    .line 195
    invoke-static {v2, v3, p2, v7}, Lׅ/dc0;->B([Lׅ/x61;I[Lׅ/x61;I)V

    .line 196
    .line 197
    .line 198
    :cond_13
    :goto_4
    iput-object p2, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 199
    .line 200
    iput v7, p0, Lׅ/n82;->А:I

    .line 201
    .line 202
    iput v0, p0, Lׅ/n82;->A:I

    .line 203
    .line 204
    goto :goto_7

    .line 205
    :cond_14
    new-instance p1, Ljava/lang/RuntimeException;

    .line 206
    .line 207
    const-string p2, "bad length="

    .line 208
    .line 209
    invoke-static {v1, p2}, Lׅ/su0;->О(ILjava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw p1

    .line 217
    :cond_15
    if-nez v8, :cond_16

    .line 218
    .line 219
    iput v7, p0, Lׅ/n82;->А:I

    .line 220
    .line 221
    iput v0, p0, Lׅ/n82;->A:I

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_16
    array-length v0, v5

    .line 225
    sub-int v2, p1, v3

    .line 226
    .line 227
    if-lt v2, v0, :cond_17

    .line 228
    .line 229
    sub-int/2addr v2, v0

    .line 230
    goto :goto_5

    .line 231
    :cond_17
    if-gez v2, :cond_18

    .line 232
    .line 233
    add-int/2addr v2, v0

    .line 234
    :cond_18
    :goto_5
    iput v2, p0, Lׅ/n82;->А:I

    .line 235
    .line 236
    if-ltz p2, :cond_1b

    .line 237
    .line 238
    sub-int/2addr p2, v3

    .line 239
    if-lt p2, v0, :cond_19

    .line 240
    .line 241
    sub-int/2addr p2, v0

    .line 242
    if-lt p2, v0, :cond_1a

    .line 243
    .line 244
    sub-int/2addr p2, v0

    .line 245
    goto :goto_6

    .line 246
    :cond_19
    if-gez p2, :cond_1a

    .line 247
    .line 248
    add-int/2addr p2, v0

    .line 249
    :cond_1a
    :goto_6
    iput p2, p0, Lׅ/n82;->A:I

    .line 250
    .line 251
    goto :goto_7

    .line 252
    :cond_1b
    iput v4, p0, Lׅ/n82;->A:I

    .line 253
    .line 254
    :goto_7
    iput p1, p0, Lׅ/n82;->х:I

    .line 255
    .line 256
    iput v1, p0, Lׅ/n82;->Х:I

    .line 257
    .line 258
    return-void

    .line 259
    :cond_1c
    new-instance v0, Ljava/lang/RuntimeException;

    .line 260
    .line 261
    const-string v1, "bad fv/lv="

    .line 262
    .line 263
    const-string v2, "/"

    .line 264
    .line 265
    invoke-static {p1, v1, p2, v2}, Lׅ/su0;->O(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    throw v0
.end method

.method public у(Ljava/util/ArrayList;)V
    .locals 13

    .line 1
    iget-boolean v0, p0, Lׅ/n82;->B:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget v0, p0, Lׅ/n82;->В:I

    .line 7
    .line 8
    iget v2, p0, Lׅ/n82;->А:I

    .line 9
    .line 10
    const/16 v3, 0x20

    .line 11
    .line 12
    const/16 v4, 0x1f

    .line 13
    .line 14
    if-ge v0, v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v0, v4, v3}, Lׅ/n82;->К(III)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iput-boolean v1, p0, Lׅ/n82;->B:Z

    .line 20
    .line 21
    const v0, 0x7fffffff

    .line 22
    .line 23
    .line 24
    iput v0, p0, Lׅ/n82;->В:I

    .line 25
    .line 26
    iget v0, p0, Lׅ/n82;->А:I

    .line 27
    .line 28
    invoke-virtual {p0, v0, v4, v3}, Lׅ/n82;->К(III)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/4 v2, 0x0

    .line 36
    :goto_0
    if-ge v2, v0, :cond_b

    .line 37
    .line 38
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lׅ/jb0;

    .line 43
    .line 44
    iget-object v4, v3, Lׅ/jb0;->В:Lokio/ByteString;

    .line 45
    .line 46
    invoke-virtual {v4}, Lokio/ByteString;->toAsciiLowercase()Lokio/ByteString;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    iget-object v5, v3, Lׅ/jb0;->B:Lokio/ByteString;

    .line 51
    .line 52
    sget-object v6, Lׅ/wb0;->B:Ljava/util/Map;

    .line 53
    .line 54
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, Ljava/lang/Integer;

    .line 59
    .line 60
    const/4 v7, -0x1

    .line 61
    if-eqz v6, :cond_4

    .line 62
    .line 63
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    add-int/lit8 v8, v6, 0x1

    .line 68
    .line 69
    const/4 v9, 0x2

    .line 70
    if-gt v9, v8, :cond_3

    .line 71
    .line 72
    const/16 v9, 0x8

    .line 73
    .line 74
    if-ge v8, v9, :cond_3

    .line 75
    .line 76
    sget-object v9, Lׅ/wb0;->В:[Lׅ/jb0;

    .line 77
    .line 78
    aget-object v10, v9, v6

    .line 79
    .line 80
    iget-object v10, v10, Lׅ/jb0;->B:Lokio/ByteString;

    .line 81
    .line 82
    invoke-static {v10, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_2

    .line 87
    .line 88
    move v6, v8

    .line 89
    goto :goto_2

    .line 90
    :cond_2
    aget-object v9, v9, v8

    .line 91
    .line 92
    iget-object v9, v9, Lׅ/jb0;->B:Lokio/ByteString;

    .line 93
    .line 94
    invoke-static {v9, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    if-eqz v9, :cond_3

    .line 99
    .line 100
    add-int/lit8 v6, v6, 0x2

    .line 101
    .line 102
    move v12, v8

    .line 103
    move v8, v6

    .line 104
    move v6, v12

    .line 105
    goto :goto_2

    .line 106
    :cond_3
    move v6, v8

    .line 107
    :goto_1
    const/4 v8, -0x1

    .line 108
    goto :goto_2

    .line 109
    :cond_4
    const/4 v6, -0x1

    .line 110
    goto :goto_1

    .line 111
    :goto_2
    if-ne v8, v7, :cond_7

    .line 112
    .line 113
    iget v9, p0, Lׅ/n82;->A:I

    .line 114
    .line 115
    add-int/lit8 v9, v9, 0x1

    .line 116
    .line 117
    iget-object v10, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v10, [Lׅ/jb0;

    .line 120
    .line 121
    array-length v10, v10

    .line 122
    :goto_3
    if-ge v9, v10, :cond_7

    .line 123
    .line 124
    iget-object v11, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v11, [Lׅ/jb0;

    .line 127
    .line 128
    aget-object v11, v11, v9

    .line 129
    .line 130
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget-object v11, v11, Lׅ/jb0;->В:Lokio/ByteString;

    .line 134
    .line 135
    invoke-static {v11, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-eqz v11, :cond_6

    .line 140
    .line 141
    iget-object v11, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 142
    .line 143
    check-cast v11, [Lׅ/jb0;

    .line 144
    .line 145
    aget-object v11, v11, v9

    .line 146
    .line 147
    invoke-static {v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object v11, v11, Lׅ/jb0;->B:Lokio/ByteString;

    .line 151
    .line 152
    invoke-static {v11, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v11

    .line 156
    if-eqz v11, :cond_5

    .line 157
    .line 158
    iget v8, p0, Lׅ/n82;->A:I

    .line 159
    .line 160
    sub-int/2addr v9, v8

    .line 161
    sget-object v8, Lׅ/wb0;->В:[Lׅ/jb0;

    .line 162
    .line 163
    array-length v8, v8

    .line 164
    add-int/2addr v8, v9

    .line 165
    goto :goto_4

    .line 166
    :cond_5
    if-ne v6, v7, :cond_6

    .line 167
    .line 168
    iget v6, p0, Lׅ/n82;->A:I

    .line 169
    .line 170
    sub-int v6, v9, v6

    .line 171
    .line 172
    sget-object v11, Lׅ/wb0;->В:[Lׅ/jb0;

    .line 173
    .line 174
    array-length v11, v11

    .line 175
    add-int/2addr v6, v11

    .line 176
    :cond_6
    add-int/lit8 v9, v9, 0x1

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_7
    :goto_4
    if-eq v8, v7, :cond_8

    .line 180
    .line 181
    const/16 v3, 0x7f

    .line 182
    .line 183
    const/16 v4, 0x80

    .line 184
    .line 185
    invoke-virtual {p0, v8, v3, v4}, Lׅ/n82;->К(III)V

    .line 186
    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_8
    const/16 v8, 0x40

    .line 190
    .line 191
    if-ne v6, v7, :cond_9

    .line 192
    .line 193
    iget-object v6, p0, Lׅ/n82;->X:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast v6, Lokio/Buffer;

    .line 196
    .line 197
    invoke-virtual {v6, v8}, Lokio/Buffer;->writeByte(I)Lokio/Buffer;

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0, v4}, Lׅ/n82;->y(Lokio/ByteString;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, v5}, Lׅ/n82;->y(Lokio/ByteString;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, v3}, Lׅ/n82;->А(Lׅ/jb0;)V

    .line 207
    .line 208
    .line 209
    goto :goto_5

    .line 210
    :cond_9
    sget-object v7, Lׅ/jb0;->A:Lokio/ByteString;

    .line 211
    .line 212
    invoke-virtual {v4, v7}, Lokio/ByteString;->startsWith(Lokio/ByteString;)Z

    .line 213
    .line 214
    .line 215
    move-result v7

    .line 216
    if-eqz v7, :cond_a

    .line 217
    .line 218
    sget-object v7, Lׅ/jb0;->y:Lokio/ByteString;

    .line 219
    .line 220
    invoke-static {v7, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v4

    .line 224
    if-nez v4, :cond_a

    .line 225
    .line 226
    const/16 v3, 0xf

    .line 227
    .line 228
    invoke-virtual {p0, v6, v3, v1}, Lׅ/n82;->К(III)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0, v5}, Lׅ/n82;->y(Lokio/ByteString;)V

    .line 232
    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_a
    const/16 v4, 0x3f

    .line 236
    .line 237
    invoke-virtual {p0, v6, v4, v8}, Lׅ/n82;->К(III)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v5}, Lׅ/n82;->y(Lokio/ByteString;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0, v3}, Lׅ/n82;->А(Lׅ/jb0;)V

    .line 244
    .line 245
    .line 246
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 247
    .line 248
    goto/16 :goto_0

    .line 249
    .line 250
    :cond_b
    return-void
.end method

.method public х(II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/n82;->x:[Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [Lׅ/x61;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-ge p2, p1, :cond_3

    .line 7
    .line 8
    if-ltz p2, :cond_1

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    aget-object v3, v0, v2

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v3, v1}, Lׅ/x61;->х(Z)V

    .line 16
    .line 17
    .line 18
    :cond_0
    if-eq v2, p2, :cond_1

    .line 19
    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    array-length p2, v0

    .line 24
    :goto_1
    if-ge p1, p2, :cond_5

    .line 25
    .line 26
    aget-object v2, v0, p1

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Lׅ/x61;->х(Z)V

    .line 31
    .line 32
    .line 33
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_3
    if-gt p1, p2, :cond_5

    .line 37
    .line 38
    :goto_2
    aget-object v2, v0, p1

    .line 39
    .line 40
    if-eqz v2, :cond_4

    .line 41
    .line 42
    invoke-virtual {v2, v1}, Lׅ/x61;->х(Z)V

    .line 43
    .line 44
    .line 45
    :cond_4
    if-eq p1, p2, :cond_5

    .line 46
    .line 47
    add-int/lit8 p1, p1, 0x1

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_5
    return-void
.end method

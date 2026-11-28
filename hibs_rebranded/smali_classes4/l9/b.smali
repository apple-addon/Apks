.class public Ll9/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:[C


# instance fields
.field public a:[B

.field public b:I

.field public c:Z

.field public d:Ljava/io/Writer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x40

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Ll9/b;->e:[C

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 2
        0x41s
        0x42s
        0x43s
        0x44s
        0x45s
        0x46s
        0x47s
        0x48s
        0x49s
        0x4as
        0x4bs
        0x4cs
        0x4ds
        0x4es
        0x4fs
        0x50s
        0x51s
        0x52s
        0x53s
        0x54s
        0x55s
        0x56s
        0x57s
        0x58s
        0x59s
        0x5as
        0x61s
        0x62s
        0x63s
        0x64s
        0x65s
        0x66s
        0x67s
        0x68s
        0x69s
        0x6as
        0x6bs
        0x6cs
        0x6ds
        0x6es
        0x6fs
        0x70s
        0x71s
        0x72s
        0x73s
        0x74s
        0x75s
        0x76s
        0x77s
        0x78s
        0x79s
        0x7as
        0x30s
        0x31s
        0x32s
        0x33s
        0x34s
        0x35s
        0x36s
        0x37s
        0x38s
        0x39s
        0x2bs
        0x2cs
    .end array-data
.end method

.method public constructor <init>(Ljava/io/Writer;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    new-array v0, v0, [B

    .line 6
    .line 7
    iput-object v0, p0, Ll9/b;->a:[B

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Ll9/b;->b:I

    .line 11
    .line 12
    iput-boolean v0, p0, Ll9/b;->c:Z

    .line 13
    .line 14
    iput-object p1, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 15
    .line 16
    return-void
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    new-instance v2, Ljava/io/CharArrayWriter;

    .line 7
    .line 8
    invoke-direct {v2, v1}, Ljava/io/CharArrayWriter;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    :goto_0
    if-lt v4, v1, :cond_2

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {v3}, Ll9/b;->c()V

    .line 19
    .line 20
    .line 21
    :cond_0
    if-eqz v5, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/io/CharArrayWriter;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :cond_1
    return-object p0

    .line 28
    :cond_2
    aget-char v6, v0, v4

    .line 29
    .line 30
    const/16 v7, 0x20

    .line 31
    .line 32
    const/4 v8, 0x1

    .line 33
    if-lt v6, v7, :cond_5

    .line 34
    .line 35
    const/16 v7, 0x7e

    .line 36
    .line 37
    if-gt v6, v7, :cond_5

    .line 38
    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    invoke-virtual {v3}, Ll9/b;->c()V

    .line 42
    .line 43
    .line 44
    :cond_3
    const/16 v7, 0x26

    .line 45
    .line 46
    if-ne v6, v7, :cond_4

    .line 47
    .line 48
    invoke-virtual {v2, v7}, Ljava/io/CharArrayWriter;->write(I)V

    .line 49
    .line 50
    .line 51
    const/16 v5, 0x2d

    .line 52
    .line 53
    invoke-virtual {v2, v5}, Ljava/io/CharArrayWriter;->write(I)V

    .line 54
    .line 55
    .line 56
    const/4 v5, 0x1

    .line 57
    goto :goto_1

    .line 58
    :cond_4
    invoke-virtual {v2, v6}, Ljava/io/CharArrayWriter;->write(I)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_5
    if-nez v3, :cond_6

    .line 63
    .line 64
    new-instance v3, Ll9/b;

    .line 65
    .line 66
    invoke-direct {v3, v2}, Ll9/b;-><init>(Ljava/io/Writer;)V

    .line 67
    .line 68
    .line 69
    const/4 v5, 0x1

    .line 70
    :cond_6
    invoke-virtual {v3, v6}, Ll9/b;->d(I)V

    .line 71
    .line 72
    .line 73
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 74
    .line 75
    goto :goto_0
.end method


# virtual methods
.method public b()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Ll9/b;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x4

    .line 5
    const/4 v3, 0x1

    .line 6
    if-ne v0, v3, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Ll9/b;->a:[B

    .line 9
    .line 10
    aget-byte v0, v0, v1

    .line 11
    .line 12
    iget-object v1, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 13
    .line 14
    sget-object v3, Ll9/b;->e:[C

    .line 15
    .line 16
    ushr-int/lit8 v4, v0, 0x2

    .line 17
    .line 18
    and-int/lit8 v4, v4, 0x3f

    .line 19
    .line 20
    aget-char v4, v3, v4

    .line 21
    .line 22
    invoke-virtual {v1, v4}, Ljava/io/Writer;->write(I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 26
    .line 27
    shl-int/2addr v0, v2

    .line 28
    and-int/lit8 v0, v0, 0x30

    .line 29
    .line 30
    aget-char v0, v3, v0

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/io/Writer;->write(I)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v4, 0x2

    .line 37
    if-ne v0, v4, :cond_1

    .line 38
    .line 39
    iget-object v0, p0, Ll9/b;->a:[B

    .line 40
    .line 41
    aget-byte v1, v0, v1

    .line 42
    .line 43
    aget-byte v0, v0, v3

    .line 44
    .line 45
    iget-object v3, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 46
    .line 47
    sget-object v5, Ll9/b;->e:[C

    .line 48
    .line 49
    ushr-int/lit8 v6, v1, 0x2

    .line 50
    .line 51
    and-int/lit8 v6, v6, 0x3f

    .line 52
    .line 53
    aget-char v6, v5, v6

    .line 54
    .line 55
    invoke-virtual {v3, v6}, Ljava/io/Writer;->write(I)V

    .line 56
    .line 57
    .line 58
    iget-object v3, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 59
    .line 60
    shl-int/2addr v1, v2

    .line 61
    and-int/lit8 v1, v1, 0x30

    .line 62
    .line 63
    ushr-int/lit8 v2, v0, 0x4

    .line 64
    .line 65
    and-int/lit8 v2, v2, 0xf

    .line 66
    .line 67
    add-int/2addr v1, v2

    .line 68
    aget-char v1, v5, v1

    .line 69
    .line 70
    invoke-virtual {v3, v1}, Ljava/io/Writer;->write(I)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 74
    .line 75
    shl-int/2addr v0, v4

    .line 76
    and-int/lit8 v0, v0, 0x3c

    .line 77
    .line 78
    aget-char v0, v5, v0

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Ljava/io/Writer;->write(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    iget-object v0, p0, Ll9/b;->a:[B

    .line 85
    .line 86
    aget-byte v5, v0, v1

    .line 87
    .line 88
    aget-byte v3, v0, v3

    .line 89
    .line 90
    aget-byte v0, v0, v4

    .line 91
    .line 92
    iget-object v6, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 93
    .line 94
    sget-object v7, Ll9/b;->e:[C

    .line 95
    .line 96
    ushr-int/lit8 v8, v5, 0x2

    .line 97
    .line 98
    and-int/lit8 v8, v8, 0x3f

    .line 99
    .line 100
    aget-char v8, v7, v8

    .line 101
    .line 102
    invoke-virtual {v6, v8}, Ljava/io/Writer;->write(I)V

    .line 103
    .line 104
    .line 105
    iget-object v6, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 106
    .line 107
    shl-int/2addr v5, v2

    .line 108
    and-int/lit8 v5, v5, 0x30

    .line 109
    .line 110
    ushr-int/lit8 v8, v3, 0x4

    .line 111
    .line 112
    and-int/lit8 v8, v8, 0xf

    .line 113
    .line 114
    add-int/2addr v5, v8

    .line 115
    aget-char v5, v7, v5

    .line 116
    .line 117
    invoke-virtual {v6, v5}, Ljava/io/Writer;->write(I)V

    .line 118
    .line 119
    .line 120
    iget-object v5, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 121
    .line 122
    shl-int/2addr v3, v4

    .line 123
    and-int/lit8 v3, v3, 0x3c

    .line 124
    .line 125
    ushr-int/lit8 v4, v0, 0x6

    .line 126
    .line 127
    const/4 v6, 0x3

    .line 128
    and-int/2addr v4, v6

    .line 129
    add-int/2addr v3, v4

    .line 130
    aget-char v3, v7, v3

    .line 131
    .line 132
    invoke-virtual {v5, v3}, Ljava/io/Writer;->write(I)V

    .line 133
    .line 134
    .line 135
    iget-object v3, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 136
    .line 137
    and-int/lit8 v0, v0, 0x3f

    .line 138
    .line 139
    aget-char v0, v7, v0

    .line 140
    .line 141
    invoke-virtual {v3, v0}, Ljava/io/Writer;->write(I)V

    .line 142
    .line 143
    .line 144
    iget v0, p0, Ll9/b;->b:I

    .line 145
    .line 146
    if-ne v0, v2, :cond_2

    .line 147
    .line 148
    iget-object v0, p0, Ll9/b;->a:[B

    .line 149
    .line 150
    aget-byte v2, v0, v6

    .line 151
    .line 152
    aput-byte v2, v0, v1

    .line 153
    .line 154
    :cond_2
    :goto_0
    return-void
.end method

.method public c()V
    .locals 3

    .line 1
    :try_start_0
    iget v0, p0, Ll9/b;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Ll9/b;->b()V

    .line 7
    .line 8
    .line 9
    iput v1, p0, Ll9/b;->b:I

    .line 10
    .line 11
    :cond_0
    iget-boolean v0, p0, Ll9/b;->c:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 16
    .line 17
    const/16 v2, 0x2d

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ljava/io/Writer;->write(I)V

    .line 20
    .line 21
    .line 22
    iput-boolean v1, p0, Ll9/b;->c:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    :catch_0
    :cond_1
    return-void
.end method

.method public d(I)V
    .locals 4

    .line 1
    :try_start_0
    iget-boolean v0, p0, Ll9/b;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Ll9/b;->c:Z

    .line 7
    .line 8
    iget-object v0, p0, Ll9/b;->d:Ljava/io/Writer;

    .line 9
    .line 10
    const/16 v1, 0x26

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/io/Writer;->write(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Ll9/b;->a:[B

    .line 16
    .line 17
    iget v1, p0, Ll9/b;->b:I

    .line 18
    .line 19
    add-int/lit8 v2, v1, 0x1

    .line 20
    .line 21
    shr-int/lit8 v3, p1, 0x8

    .line 22
    .line 23
    int-to-byte v3, v3

    .line 24
    aput-byte v3, v0, v1

    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x2

    .line 27
    .line 28
    iput v1, p0, Ll9/b;->b:I

    .line 29
    .line 30
    and-int/lit16 p1, p1, 0xff

    .line 31
    .line 32
    int-to-byte p1, p1

    .line 33
    aput-byte p1, v0, v2

    .line 34
    .line 35
    const/4 p1, 0x3

    .line 36
    if-lt v1, p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Ll9/b;->b()V

    .line 39
    .line 40
    .line 41
    iget v0, p0, Ll9/b;->b:I

    .line 42
    .line 43
    sub-int/2addr v0, p1

    .line 44
    iput v0, p0, Ll9/b;->b:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    :catch_0
    :cond_1
    return-void
.end method

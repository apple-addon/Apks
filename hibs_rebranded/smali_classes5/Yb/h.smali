.class public LYb/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:I = 0x1b58

.field public static final d:I = 0x1

.field public static final e:I = 0x2

.field public static final f:I = 0x3

.field public static final g:I = 0x4

.field public static final h:I = 0x5


# instance fields
.field public a:[B

.field public b:I


# direct methods
.method public constructor <init>()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x1b58

    .line 5
    .line 6
    new-array v1, v0, [B

    .line 7
    .line 8
    iput-object v1, p0, LYb/h;->a:[B

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "jcifs/util/mime.map"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/ClassLoader;->getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    iput v2, p0, LYb/h;->b:I

    .line 26
    .line 27
    :goto_0
    iget-object v2, p0, LYb/h;->a:[B

    .line 28
    .line 29
    iget v3, p0, LYb/h;->b:I

    .line 30
    .line 31
    rsub-int v4, v3, 0x1b58

    .line 32
    .line 33
    invoke-virtual {v1, v2, v3, v4}, Ljava/io/InputStream;->read([BII)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/4 v3, -0x1

    .line 38
    if-eq v2, v3, :cond_0

    .line 39
    .line 40
    iget v3, p0, LYb/h;->b:I

    .line 41
    .line 42
    add-int/2addr v3, v2

    .line 43
    iput v3, p0, LYb/h;->b:I

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget v2, p0, LYb/h;->b:I

    .line 47
    .line 48
    const/16 v3, 0x64

    .line 49
    .line 50
    if-lt v2, v3, :cond_1

    .line 51
    .line 52
    if-eq v2, v0, :cond_1

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 59
    .line 60
    const-string v1, "Error reading jcifs/util/mime.map resource"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "application/octet-stream"

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LYb/h;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/16 v1, 0x80

    .line 4
    .line 5
    new-array v1, v1, [B

    .line 6
    .line 7
    const/16 v2, 0x10

    .line 8
    .line 9
    new-array v2, v2, [B

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const-string v4, "ASCII"

    .line 16
    .line 17
    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/4 v5, 0x1

    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v8, 0x1

    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v10, 0x0

    .line 26
    :goto_0
    iget v11, v0, LYb/h;->b:I

    .line 27
    .line 28
    if-ge v7, v11, :cond_10

    .line 29
    .line 30
    iget-object v11, v0, LYb/h;->a:[B

    .line 31
    .line 32
    aget-byte v11, v11, v7

    .line 33
    .line 34
    const/4 v12, 0x4

    .line 35
    const/4 v13, 0x3

    .line 36
    const/4 v15, 0x2

    .line 37
    const/16 v6, 0x9

    .line 38
    .line 39
    const/16 v14, 0x20

    .line 40
    .line 41
    if-eq v8, v5, :cond_9

    .line 42
    .line 43
    const/16 v5, 0xa

    .line 44
    .line 45
    if-eq v8, v15, :cond_8

    .line 46
    .line 47
    if-eq v8, v13, :cond_c

    .line 48
    .line 49
    const/4 v13, 0x5

    .line 50
    if-eq v8, v12, :cond_0

    .line 51
    .line 52
    if-eq v8, v13, :cond_2

    .line 53
    .line 54
    goto/16 :goto_4

    .line 55
    .line 56
    :cond_0
    if-eq v11, v14, :cond_f

    .line 57
    .line 58
    if-ne v11, v6, :cond_1

    .line 59
    .line 60
    goto/16 :goto_4

    .line 61
    .line 62
    :cond_1
    const/4 v8, 0x5

    .line 63
    :cond_2
    if-eq v11, v6, :cond_3

    .line 64
    .line 65
    if-eq v11, v5, :cond_3

    .line 66
    .line 67
    if-eq v11, v14, :cond_3

    .line 68
    .line 69
    const/16 v6, 0x23

    .line 70
    .line 71
    if-eq v11, v6, :cond_3

    .line 72
    .line 73
    add-int/lit8 v5, v9, 0x1

    .line 74
    .line 75
    aput-byte v11, v2, v9

    .line 76
    .line 77
    move v9, v5

    .line 78
    goto :goto_4

    .line 79
    :cond_3
    const/4 v6, 0x0

    .line 80
    :goto_1
    if-ge v6, v9, :cond_4

    .line 81
    .line 82
    array-length v12, v3

    .line 83
    if-ne v9, v12, :cond_4

    .line 84
    .line 85
    aget-byte v12, v2, v6

    .line 86
    .line 87
    aget-byte v13, v3, v6

    .line 88
    .line 89
    if-ne v12, v13, :cond_4

    .line 90
    .line 91
    add-int/lit8 v6, v6, 0x1

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    array-length v9, v3

    .line 95
    if-ne v6, v9, :cond_5

    .line 96
    .line 97
    new-instance v2, Ljava/lang/String;

    .line 98
    .line 99
    const/4 v13, 0x0

    .line 100
    invoke-direct {v2, v1, v13, v10, v4}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-object v2

    .line 104
    :cond_5
    const/16 v6, 0x23

    .line 105
    .line 106
    const/4 v13, 0x0

    .line 107
    if-ne v11, v6, :cond_6

    .line 108
    .line 109
    const/4 v8, 0x2

    .line 110
    goto :goto_2

    .line 111
    :cond_6
    if-ne v11, v5, :cond_7

    .line 112
    .line 113
    const/4 v8, 0x1

    .line 114
    const/4 v10, 0x0

    .line 115
    :cond_7
    :goto_2
    const/4 v9, 0x0

    .line 116
    goto :goto_4

    .line 117
    :cond_8
    const/4 v13, 0x0

    .line 118
    if-ne v11, v5, :cond_f

    .line 119
    .line 120
    const/4 v8, 0x1

    .line 121
    const/4 v9, 0x0

    .line 122
    const/4 v10, 0x0

    .line 123
    goto :goto_4

    .line 124
    :cond_9
    const/4 v5, 0x0

    .line 125
    if-eq v11, v14, :cond_f

    .line 126
    .line 127
    if-ne v11, v6, :cond_a

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_a
    const/16 v5, 0x23

    .line 131
    .line 132
    if-ne v11, v5, :cond_b

    .line 133
    .line 134
    const/4 v8, 0x2

    .line 135
    goto :goto_4

    .line 136
    :cond_b
    const/4 v8, 0x3

    .line 137
    :cond_c
    if-eq v11, v14, :cond_e

    .line 138
    .line 139
    if-ne v11, v6, :cond_d

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_d
    add-int/lit8 v5, v10, 0x1

    .line 143
    .line 144
    aput-byte v11, v1, v10

    .line 145
    .line 146
    move v10, v5

    .line 147
    goto :goto_4

    .line 148
    :cond_e
    :goto_3
    const/4 v8, 0x4

    .line 149
    :cond_f
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 150
    .line 151
    const/4 v5, 0x1

    .line 152
    goto :goto_0

    .line 153
    :cond_10
    return-object p2
.end method

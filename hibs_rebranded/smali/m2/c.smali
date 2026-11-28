.class public final Lm2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lm2/c;->a:Z

    .line 5
    .line 6
    const/16 p1, 0x18

    .line 7
    .line 8
    invoke-static {p1}, Lu2/n;->g(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lm2/c;->b:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method

.method public static a(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static b(I)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v1, 0x1

    .line 10
    new-array v1, v1, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    aput-object p0, v1, v2

    .line 14
    .line 15
    const-string p0, "%05d"

    .line 16
    .line 17
    invoke-static {v0, p0, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static e(Ljava/lang/String;Ljava/lang/String;)[B
    .locals 0

    .line 1
    invoke-static {p0, p1}, Li2/d;->a(Ljava/lang/String;Ljava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(Ljava/lang/String;[BLjava/lang/String;)[B
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Li2/e;->b(Ljava/lang/String;[BLjava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static varargs g([[B)[B
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_6

    .line 3
    .line 4
    array-length v1, p0

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_b

    .line 8
    .line 9
    :cond_0
    :try_start_0
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 12
    .line 13
    .line 14
    :try_start_1
    new-instance v2, Ljava/io/DataOutputStream;

    .line 15
    .line 16
    invoke-direct {v2, v1}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 17
    .line 18
    .line 19
    :try_start_2
    array-length v3, p0

    .line 20
    const/4 v4, 0x0

    .line 21
    :goto_0
    if-ge v4, v3, :cond_1

    .line 22
    .line 23
    aget-object v5, p0, v4

    .line 24
    .line 25
    array-length v6, v5

    .line 26
    invoke-static {v6}, Lm2/c;->b(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-virtual {v6}, Ljava/lang/String;->getBytes()[B

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    invoke-virtual {v2, v6}, Ljava/io/OutputStream;->write([B)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v5}, Ljava/io/OutputStream;->write([B)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v4, v4, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto :goto_2

    .line 45
    :catch_0
    move-exception p0

    .line 46
    goto :goto_6

    .line 47
    :cond_1
    invoke-virtual {v2}, Ljava/io/DataOutputStream;->flush()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 51
    .line 52
    .line 53
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 54
    :try_start_3
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    .line 55
    .line 56
    .line 57
    goto :goto_8

    .line 58
    :catchall_1
    move-exception p0

    .line 59
    goto :goto_1

    .line 60
    :catch_1
    move-exception p0

    .line 61
    goto :goto_3

    .line 62
    :goto_1
    move-object v2, v0

    .line 63
    :goto_2
    move-object v0, v1

    .line 64
    goto :goto_9

    .line 65
    :goto_3
    move-object v2, v0

    .line 66
    goto :goto_6

    .line 67
    :catchall_2
    move-exception p0

    .line 68
    goto :goto_4

    .line 69
    :catch_2
    move-exception p0

    .line 70
    goto :goto_5

    .line 71
    :goto_4
    move-object v2, v0

    .line 72
    goto :goto_9

    .line 73
    :goto_5
    move-object v1, v0

    .line 74
    move-object v2, v1

    .line 75
    :goto_6
    :try_start_4
    invoke-static {p0}, Lu2/e;->e(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 76
    .line 77
    .line 78
    if-eqz v1, :cond_2

    .line 79
    .line 80
    :try_start_5
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 81
    .line 82
    .line 83
    goto :goto_7

    .line 84
    :catch_3
    nop

    .line 85
    :cond_2
    :goto_7
    if-eqz v2, :cond_3

    .line 86
    .line 87
    :catch_4
    :goto_8
    :try_start_6
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    .line 88
    .line 89
    .line 90
    :catch_5
    :cond_3
    return-object v0

    .line 91
    :goto_9
    if-eqz v0, :cond_4

    .line 92
    .line 93
    :try_start_7
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_6

    .line 94
    .line 95
    .line 96
    goto :goto_a

    .line 97
    :catch_6
    nop

    .line 98
    :cond_4
    :goto_a
    if-eqz v2, :cond_5

    .line 99
    .line 100
    :try_start_8
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_7

    .line 101
    .line 102
    .line 103
    :catch_7
    :cond_5
    throw p0

    .line 104
    :cond_6
    :goto_b
    return-object v0
.end method

.method public static h(Ljava/lang/String;[BLjava/lang/String;)[B
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Li2/e;->d(Ljava/lang/String;[BLjava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public c(Lm2/d;Ljava/lang/String;)Lm2/b;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 3
    .line 4
    invoke-virtual {p1}, Lm2/d;->a()[B

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-direct {v1, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    :try_start_1
    new-array v3, v2, [B

    .line 13
    .line 14
    invoke-virtual {v1, v3}, Ljava/io/InputStream;->read([B)I

    .line 15
    .line 16
    .line 17
    new-instance v4, Ljava/lang/String;

    .line 18
    .line 19
    invoke-direct {v4, v3}, Ljava/lang/String;-><init>([B)V

    .line 20
    .line 21
    .line 22
    invoke-static {v4}, Lm2/c;->a(Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    new-array v3, v3, [B

    .line 27
    .line 28
    invoke-virtual {v1, v3}, Ljava/io/InputStream;->read([B)I

    .line 29
    .line 30
    .line 31
    new-instance v4, Ljava/lang/String;

    .line 32
    .line 33
    invoke-direct {v4, v3}, Ljava/lang/String;-><init>([B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    .line 35
    .line 36
    :try_start_2
    new-array v2, v2, [B

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/io/InputStream;->read([B)I

    .line 39
    .line 40
    .line 41
    new-instance v3, Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {v3, v2}, Ljava/lang/String;-><init>([B)V

    .line 44
    .line 45
    .line 46
    invoke-static {v3}, Lm2/c;->a(Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-lez v2, :cond_2

    .line 51
    .line 52
    new-array v2, v2, [B

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/io/InputStream;->read([B)I

    .line 55
    .line 56
    .line 57
    iget-boolean v3, p0, Lm2/c;->a:Z

    .line 58
    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    iget-object v3, p0, Lm2/c;->b:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v3, v2, p2}, Lm2/c;->f(Ljava/lang/String;[BLjava/lang/String;)[B

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    goto :goto_0

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    move-object v0, v1

    .line 70
    goto :goto_5

    .line 71
    :catch_0
    move-exception p1

    .line 72
    goto :goto_2

    .line 73
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lm2/d;->b()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_1

    .line 78
    .line 79
    invoke-static {v2}, Li2/b;->b([B)[B

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    :cond_1
    new-instance p1, Ljava/lang/String;

    .line 84
    .line 85
    invoke-direct {p1, v2}, Ljava/lang/String;-><init>([B)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    move-object p1, v0

    .line 90
    :goto_1
    :try_start_3
    invoke-virtual {v1}, Ljava/io/ByteArrayInputStream;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :catch_1
    nop

    .line 95
    goto :goto_4

    .line 96
    :catch_2
    move-exception p1

    .line 97
    move-object v4, v0

    .line 98
    goto :goto_2

    .line 99
    :catchall_1
    move-exception p1

    .line 100
    goto :goto_5

    .line 101
    :catch_3
    move-exception p1

    .line 102
    move-object v1, v0

    .line 103
    move-object v4, v1

    .line 104
    :goto_2
    :try_start_4
    invoke-static {p1}, Lu2/e;->e(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 105
    .line 106
    .line 107
    if-eqz v1, :cond_3

    .line 108
    .line 109
    :try_start_5
    invoke-virtual {v1}, Ljava/io/ByteArrayInputStream;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :catch_4
    nop

    .line 114
    :cond_3
    :goto_3
    move-object p1, v0

    .line 115
    :goto_4
    if-nez v4, :cond_4

    .line 116
    .line 117
    if-nez p1, :cond_4

    .line 118
    .line 119
    return-object v0

    .line 120
    :cond_4
    new-instance p2, Lm2/b;

    .line 121
    .line 122
    invoke-direct {p2, v4, p1}, Lm2/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    return-object p2

    .line 126
    :goto_5
    if-eqz v0, :cond_5

    .line 127
    .line 128
    :try_start_6
    invoke-virtual {v0}, Ljava/io/ByteArrayInputStream;->close()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    .line 129
    .line 130
    .line 131
    :catch_5
    :cond_5
    throw p1
.end method

.method public d(Lm2/b;ZLjava/lang/String;)Lm2/d;
    .locals 6

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Lm2/b;->b()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {v3}, Ljava/lang/String;->getBytes()[B

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {p1}, Lm2/b;->a()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p2, :cond_1

    .line 25
    .line 26
    :try_start_0
    invoke-static {p1}, Li2/b;->a([B)[B

    .line 27
    .line 28
    .line 29
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    goto :goto_0

    .line 31
    :catch_0
    nop

    .line 32
    const/4 p2, 0x0

    .line 33
    :cond_1
    :goto_0
    iget-boolean v4, p0, Lm2/c;->a:Z

    .line 34
    .line 35
    if-eqz v4, :cond_2

    .line 36
    .line 37
    iget-object v4, p0, Lm2/c;->b:Ljava/lang/String;

    .line 38
    .line 39
    sget-object v5, Le2/a;->f:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v4, v5}, Lm2/c;->e(Ljava/lang/String;Ljava/lang/String;)[B

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    iget-object v5, p0, Lm2/c;->b:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v5, p1, p3}, Lm2/c;->h(Ljava/lang/String;[BLjava/lang/String;)[B

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/4 p3, 0x3

    .line 52
    new-array p3, p3, [[B

    .line 53
    .line 54
    aput-object v3, p3, v2

    .line 55
    .line 56
    aput-object v4, p3, v1

    .line 57
    .line 58
    aput-object p1, p3, v0

    .line 59
    .line 60
    invoke-static {p3}, Lm2/c;->g([[B)[B

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    new-array p3, v0, [[B

    .line 66
    .line 67
    aput-object v3, p3, v2

    .line 68
    .line 69
    aput-object p1, p3, v1

    .line 70
    .line 71
    invoke-static {p3}, Lm2/c;->g([[B)[B

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :goto_1
    new-instance p3, Lm2/d;

    .line 76
    .line 77
    invoke-direct {p3, p2, p1}, Lm2/d;-><init>(Z[B)V

    .line 78
    .line 79
    .line 80
    return-object p3
.end method

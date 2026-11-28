.class public LK2/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Ljava/lang/String; = "GifHeaderParser"

.field public static final f:I = 0x3

.field public static final g:I = 0xa

.field public static final h:I = 0x100


# instance fields
.field public final a:[B

.field public b:Ljava/nio/ByteBuffer;

.field public c:LK2/c;

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x100

    .line 5
    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    iput-object v0, p0, LK2/d;->a:[B

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput v0, p0, LK2/d;->d:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 3
    .line 4
    iput-object v0, p0, LK2/d;->c:LK2/c;

    .line 5
    .line 6
    return-void
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 2
    .line 3
    iget v0, v0, LK2/c;->b:I

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public c()LK2/c;
    .locals 2

    .line 1
    iget-object v0, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, LK2/d;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {p0}, LK2/d;->j()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, LK2/d;->b()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, LK2/d;->h()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 27
    .line 28
    iget v1, v0, LK2/c;->c:I

    .line 29
    .line 30
    if-gez v1, :cond_1

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    iput v1, v0, LK2/c;->b:I

    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string v1, "You must call setData() before parseHeader()"

    .line 41
    .line 42
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0
.end method

.method public final d()I
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->get()B

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    and-int/lit16 v0, v0, 0xff

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput v1, v0, LK2/c;->b:I

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public final e()V
    .locals 8

    .line 1
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 2
    .line 3
    iget-object v0, v0, LK2/c;->d:LK2/b;

    .line 4
    .line 5
    invoke-virtual {p0}, LK2/d;->m()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iput v1, v0, LK2/b;->a:I

    .line 10
    .line 11
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 12
    .line 13
    iget-object v0, v0, LK2/c;->d:LK2/b;

    .line 14
    .line 15
    invoke-virtual {p0}, LK2/d;->m()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iput v1, v0, LK2/b;->b:I

    .line 20
    .line 21
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 22
    .line 23
    iget-object v0, v0, LK2/c;->d:LK2/b;

    .line 24
    .line 25
    invoke-virtual {p0}, LK2/d;->m()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iput v1, v0, LK2/b;->c:I

    .line 30
    .line 31
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 32
    .line 33
    iget-object v0, v0, LK2/c;->d:LK2/b;

    .line 34
    .line 35
    invoke-virtual {p0}, LK2/d;->m()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    iput v1, v0, LK2/b;->d:I

    .line 40
    .line 41
    invoke-virtual {p0}, LK2/d;->d()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    and-int/lit16 v1, v0, 0x80

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    const/4 v3, 0x1

    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 v1, 0x0

    .line 54
    :goto_0
    and-int/lit8 v4, v0, 0x7

    .line 55
    .line 56
    add-int/2addr v4, v3

    .line 57
    int-to-double v4, v4

    .line 58
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 59
    .line 60
    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 61
    .line 62
    .line 63
    move-result-wide v4

    .line 64
    double-to-int v4, v4

    .line 65
    iget-object v5, p0, LK2/d;->c:LK2/c;

    .line 66
    .line 67
    iget-object v5, v5, LK2/c;->d:LK2/b;

    .line 68
    .line 69
    and-int/lit8 v0, v0, 0x40

    .line 70
    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    const/4 v2, 0x1

    .line 74
    :cond_1
    iput-boolean v2, v5, LK2/b;->e:Z

    .line 75
    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {p0, v4}, LK2/d;->g(I)[I

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput-object v0, v5, LK2/b;->k:[I

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    const/4 v0, 0x0

    .line 86
    iput-object v0, v5, LK2/b;->k:[I

    .line 87
    .line 88
    :goto_1
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 89
    .line 90
    iget-object v0, v0, LK2/c;->d:LK2/b;

    .line 91
    .line 92
    iget-object v1, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    iput v1, v0, LK2/b;->j:I

    .line 99
    .line 100
    invoke-virtual {p0}, LK2/d;->q()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, LK2/d;->b()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    return-void

    .line 110
    :cond_3
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 111
    .line 112
    iget v1, v0, LK2/c;->c:I

    .line 113
    .line 114
    add-int/2addr v1, v3

    .line 115
    iput v1, v0, LK2/c;->c:I

    .line 116
    .line 117
    iget-object v1, v0, LK2/c;->e:Ljava/util/List;

    .line 118
    .line 119
    iget-object v0, v0, LK2/c;->d:LK2/b;

    .line 120
    .line 121
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public final f()I
    .locals 6

    .line 1
    invoke-virtual {p0}, LK2/d;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, LK2/d;->d:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-lez v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    :try_start_0
    iget v0, p0, LK2/d;->d:I

    .line 12
    .line 13
    if-ge v1, v0, :cond_1

    .line 14
    .line 15
    sub-int/2addr v0, v1

    .line 16
    iget-object v2, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    iget-object v3, p0, LK2/d;->a:[B

    .line 19
    .line 20
    invoke-virtual {v2, v3, v1, v0}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    add-int/2addr v1, v0

    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception v2

    .line 26
    const/4 v3, 0x3

    .line 27
    const-string v4, "GifHeaderParser"

    .line 28
    .line 29
    invoke-static {v4, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    new-instance v3, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v5, "Error Reading Block n: "

    .line 41
    .line 42
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v5, " count: "

    .line 49
    .line 50
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v0, " blockSize: "

    .line 57
    .line 58
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget v0, p0, LK2/d;->d:I

    .line 62
    .line 63
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {v4, v0, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 71
    .line 72
    .line 73
    :cond_0
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 74
    .line 75
    const/4 v2, 0x1

    .line 76
    iput v2, v0, LK2/c;->b:I

    .line 77
    .line 78
    :cond_1
    return v1
.end method

.method public final g(I)[I
    .locals 9

    .line 1
    mul-int/lit8 v0, p1, 0x3

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    iget-object v2, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x100

    .line 12
    .line 13
    new-array v1, v2, [I

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    if-ge v2, p1, :cond_1

    .line 18
    .line 19
    add-int/lit8 v4, v3, 0x1

    .line 20
    .line 21
    aget-byte v5, v0, v3

    .line 22
    .line 23
    and-int/lit16 v5, v5, 0xff

    .line 24
    .line 25
    add-int/lit8 v6, v3, 0x2

    .line 26
    .line 27
    aget-byte v4, v0, v4

    .line 28
    .line 29
    and-int/lit16 v4, v4, 0xff

    .line 30
    .line 31
    add-int/lit8 v3, v3, 0x3

    .line 32
    .line 33
    aget-byte v6, v0, v6

    .line 34
    .line 35
    and-int/lit16 v6, v6, 0xff

    .line 36
    .line 37
    add-int/lit8 v7, v2, 0x1

    .line 38
    .line 39
    shl-int/lit8 v5, v5, 0x10

    .line 40
    .line 41
    const/high16 v8, -0x1000000

    .line 42
    .line 43
    or-int/2addr v5, v8

    .line 44
    shl-int/lit8 v4, v4, 0x8

    .line 45
    .line 46
    or-int/2addr v4, v5

    .line 47
    or-int/2addr v4, v6

    .line 48
    aput v4, v1, v2
    :try_end_0
    .catch Ljava/nio/BufferUnderflowException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    move v2, v7

    .line 51
    goto :goto_0

    .line 52
    :catch_0
    move-exception p1

    .line 53
    const-string v0, "GifHeaderParser"

    .line 54
    .line 55
    const/4 v2, 0x3

    .line 56
    invoke-static {v0, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    const-string v2, "Format Error Reading Color Table"

    .line 63
    .line 64
    invoke-static {v0, v2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 65
    .line 66
    .line 67
    :cond_0
    iget-object p1, p0, LK2/d;->c:LK2/c;

    .line 68
    .line 69
    const/4 v0, 0x1

    .line 70
    iput v0, p1, LK2/c;->b:I

    .line 71
    .line 72
    :cond_1
    return-object v1
.end method

.method public final h()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-nez v1, :cond_a

    .line 4
    .line 5
    invoke-virtual {p0}, LK2/d;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_a

    .line 10
    .line 11
    invoke-virtual {p0}, LK2/d;->d()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/16 v3, 0x21

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    if-eq v2, v3, :cond_3

    .line 19
    .line 20
    const/16 v3, 0x2c

    .line 21
    .line 22
    if-eq v2, v3, :cond_1

    .line 23
    .line 24
    const/16 v3, 0x3b

    .line 25
    .line 26
    if-eq v2, v3, :cond_0

    .line 27
    .line 28
    iget-object v2, p0, LK2/d;->c:LK2/c;

    .line 29
    .line 30
    iput v4, v2, LK2/c;->b:I

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object v2, p0, LK2/d;->c:LK2/c;

    .line 36
    .line 37
    iget-object v3, v2, LK2/c;->d:LK2/b;

    .line 38
    .line 39
    if-nez v3, :cond_2

    .line 40
    .line 41
    new-instance v3, LK2/b;

    .line 42
    .line 43
    invoke-direct {v3}, LK2/b;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v3, v2, LK2/c;->d:LK2/b;

    .line 47
    .line 48
    :cond_2
    invoke-virtual {p0}, LK2/d;->e()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    invoke-virtual {p0}, LK2/d;->d()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eq v2, v4, :cond_9

    .line 57
    .line 58
    const/16 v3, 0xf9

    .line 59
    .line 60
    if-eq v2, v3, :cond_8

    .line 61
    .line 62
    const/16 v3, 0xfe

    .line 63
    .line 64
    if-eq v2, v3, :cond_7

    .line 65
    .line 66
    const/16 v3, 0xff

    .line 67
    .line 68
    if-eq v2, v3, :cond_4

    .line 69
    .line 70
    invoke-virtual {p0}, LK2/d;->p()V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    invoke-virtual {p0}, LK2/d;->f()I

    .line 75
    .line 76
    .line 77
    const-string v2, ""

    .line 78
    .line 79
    const/4 v3, 0x0

    .line 80
    :goto_1
    const/16 v4, 0xb

    .line 81
    .line 82
    if-ge v3, v4, :cond_5

    .line 83
    .line 84
    new-instance v4, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget-object v2, p0, LK2/d;->a:[B

    .line 93
    .line 94
    aget-byte v2, v2, v3

    .line 95
    .line 96
    int-to-char v2, v2

    .line 97
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    add-int/lit8 v3, v3, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_5
    const-string v3, "NETSCAPE2.0"

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_6

    .line 114
    .line 115
    invoke-virtual {p0}, LK2/d;->l()V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_6
    invoke-virtual {p0}, LK2/d;->p()V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_7
    invoke-virtual {p0}, LK2/d;->p()V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_8
    iget-object v2, p0, LK2/d;->c:LK2/c;

    .line 128
    .line 129
    new-instance v3, LK2/b;

    .line 130
    .line 131
    invoke-direct {v3}, LK2/b;-><init>()V

    .line 132
    .line 133
    .line 134
    iput-object v3, v2, LK2/c;->d:LK2/b;

    .line 135
    .line 136
    invoke-virtual {p0}, LK2/d;->i()V

    .line 137
    .line 138
    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :cond_9
    invoke-virtual {p0}, LK2/d;->p()V

    .line 142
    .line 143
    .line 144
    goto/16 :goto_0

    .line 145
    .line 146
    :cond_a
    return-void
.end method

.method public final i()V
    .locals 4

    .line 1
    invoke-virtual {p0}, LK2/d;->d()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LK2/d;->d()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-object v1, p0, LK2/d;->c:LK2/c;

    .line 9
    .line 10
    iget-object v1, v1, LK2/c;->d:LK2/b;

    .line 11
    .line 12
    and-int/lit8 v2, v0, 0x1c

    .line 13
    .line 14
    shr-int/lit8 v2, v2, 0x2

    .line 15
    .line 16
    iput v2, v1, LK2/b;->g:I

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iput v3, v1, LK2/b;->g:I

    .line 22
    .line 23
    :cond_0
    and-int/2addr v0, v3

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v3, 0x0

    .line 28
    :goto_0
    iput-boolean v3, v1, LK2/b;->f:Z

    .line 29
    .line 30
    invoke-virtual {p0}, LK2/d;->m()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x3

    .line 35
    const/16 v2, 0xa

    .line 36
    .line 37
    if-ge v0, v1, :cond_2

    .line 38
    .line 39
    const/16 v0, 0xa

    .line 40
    .line 41
    :cond_2
    iget-object v1, p0, LK2/d;->c:LK2/c;

    .line 42
    .line 43
    iget-object v1, v1, LK2/c;->d:LK2/b;

    .line 44
    .line 45
    mul-int/lit8 v0, v0, 0xa

    .line 46
    .line 47
    iput v0, v1, LK2/b;->i:I

    .line 48
    .line 49
    invoke-virtual {p0}, LK2/d;->d()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, v1, LK2/b;->h:I

    .line 54
    .line 55
    invoke-virtual {p0}, LK2/d;->d()I

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final j()V
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    const/4 v2, 0x6

    .line 5
    if-ge v1, v2, :cond_0

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LK2/d;->d()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    int-to-char v0, v0

    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-string v1, "GIF"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    iput v1, v0, LK2/c;->b:I

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    invoke-virtual {p0}, LK2/d;->k()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 48
    .line 49
    iget-boolean v0, v0, LK2/c;->h:Z

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0}, LK2/d;->b()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_2

    .line 58
    .line 59
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 60
    .line 61
    iget v1, v0, LK2/c;->i:I

    .line 62
    .line 63
    invoke-virtual {p0, v1}, LK2/d;->g(I)[I

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iput-object v1, v0, LK2/c;->a:[I

    .line 68
    .line 69
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 70
    .line 71
    iget-object v1, v0, LK2/c;->a:[I

    .line 72
    .line 73
    iget v2, v0, LK2/c;->j:I

    .line 74
    .line 75
    aget v1, v1, v2

    .line 76
    .line 77
    iput v1, v0, LK2/c;->l:I

    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method public final k()V
    .locals 3

    .line 1
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LK2/d;->m()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iput v1, v0, LK2/c;->f:I

    .line 8
    .line 9
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 10
    .line 11
    invoke-virtual {p0}, LK2/d;->m()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v1, v0, LK2/c;->g:I

    .line 16
    .line 17
    invoke-virtual {p0}, LK2/d;->d()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, LK2/d;->c:LK2/c;

    .line 22
    .line 23
    and-int/lit16 v2, v0, 0x80

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, 0x0

    .line 30
    :goto_0
    iput-boolean v2, v1, LK2/c;->h:Z

    .line 31
    .line 32
    and-int/lit8 v0, v0, 0x7

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    shl-int v0, v2, v0

    .line 36
    .line 37
    iput v0, v1, LK2/c;->i:I

    .line 38
    .line 39
    invoke-virtual {p0}, LK2/d;->d()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, v1, LK2/c;->j:I

    .line 44
    .line 45
    iget-object v0, p0, LK2/d;->c:LK2/c;

    .line 46
    .line 47
    invoke-virtual {p0}, LK2/d;->d()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    iput v1, v0, LK2/c;->k:I

    .line 52
    .line 53
    return-void
.end method

.method public final l()V
    .locals 3

    .line 1
    :cond_0
    invoke-virtual {p0}, LK2/d;->f()I

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LK2/d;->a:[B

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aget-byte v1, v0, v1

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_1

    .line 11
    .line 12
    aget-byte v1, v0, v2

    .line 13
    .line 14
    and-int/lit16 v1, v1, 0xff

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aget-byte v0, v0, v2

    .line 18
    .line 19
    and-int/lit16 v0, v0, 0xff

    .line 20
    .line 21
    iget-object v2, p0, LK2/d;->c:LK2/c;

    .line 22
    .line 23
    shl-int/lit8 v0, v0, 0x8

    .line 24
    .line 25
    or-int/2addr v0, v1

    .line 26
    iput v0, v2, LK2/c;->m:I

    .line 27
    .line 28
    :cond_1
    iget v0, p0, LK2/d;->d:I

    .line 29
    .line 30
    if-lez v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, LK2/d;->b()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public final m()I
    .locals 1

    .line 1
    iget-object v0, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getShort()S

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final n()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 3
    .line 4
    iget-object v0, p0, LK2/d;->a:[B

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([BB)V

    .line 8
    .line 9
    .line 10
    new-instance v0, LK2/c;

    .line 11
    .line 12
    invoke-direct {v0}, LK2/c;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LK2/d;->c:LK2/c;

    .line 16
    .line 17
    iput v1, p0, LK2/d;->d:I

    .line 18
    .line 19
    return-void
.end method

.method public o([B)LK2/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, LK2/d;->n()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-static {p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 16
    .line 17
    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    iget-object p1, p0, LK2/d;->c:LK2/c;

    .line 27
    .line 28
    const/4 v0, 0x2

    .line 29
    iput v0, p1, LK2/c;->b:I

    .line 30
    .line 31
    :goto_0
    return-object p0
.end method

.method public final p()V
    .locals 3

    .line 1
    :cond_0
    invoke-virtual {p0}, LK2/d;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LK2/d;->b:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    add-int/2addr v2, v0

    .line 12
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 13
    .line 14
    .line 15
    if-gtz v0, :cond_0

    .line 16
    .line 17
    return-void
.end method

.method public final q()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LK2/d;->d()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LK2/d;->p()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

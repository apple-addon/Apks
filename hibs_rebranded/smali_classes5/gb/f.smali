.class public abstract Lgb/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lgb/c;
.implements Ljava/lang/AutoCloseable;


# static fields
.field public static final g:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public final a:Lgb/b;

.field public b:I

.field public c:I

.field public d:I

.field public e:Lgb/i;

.field public f:Ldb/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lgb/f;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x10b8

    .line 2
    iput v0, p0, Lgb/f;->b:I

    .line 3
    iput v0, p0, Lgb/f;->c:I

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lgb/f;->d:I

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lgb/f;->e:Lgb/i;

    .line 6
    iput-object p1, p0, Lgb/f;->f:Ldb/d;

    .line 7
    iput-object v0, p0, Lgb/f;->a:Lgb/b;

    return-void
.end method

.method public constructor <init>(Ldb/d;Lgb/b;)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x10b8

    .line 9
    iput v0, p0, Lgb/f;->b:I

    .line 10
    iput v0, p0, Lgb/f;->c:I

    const/4 v0, 0x0

    .line 11
    iput v0, p0, Lgb/f;->d:I

    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lgb/f;->e:Lgb/i;

    .line 13
    iput-object p1, p0, Lgb/f;->f:Ldb/d;

    .line 14
    iput-object p2, p0, Lgb/f;->a:Lgb/b;

    return-void
.end method

.method public static H(Ljava/lang/String;)Lgb/b;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lgb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    move-object v5, v1

    .line 8
    move-object v6, v5

    .line 9
    move-object v7, v6

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    :cond_0
    aget-char v8, v0, v2

    .line 13
    .line 14
    const/4 v9, 0x1

    .line 15
    if-eqz v3, :cond_b

    .line 16
    .line 17
    const/16 v10, 0x5d

    .line 18
    .line 19
    const/4 v11, 0x5

    .line 20
    const/4 v12, 0x2

    .line 21
    if-eq v3, v9, :cond_6

    .line 22
    .line 23
    if-eq v3, v12, :cond_8

    .line 24
    .line 25
    if-eq v3, v11, :cond_1

    .line 26
    .line 27
    array-length v2, v0

    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_1
    const/16 v11, 0x3d

    .line 31
    .line 32
    if-ne v8, v11, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    :goto_0
    add-int/lit8 v4, v2, 0x1

    .line 43
    .line 44
    goto/16 :goto_2

    .line 45
    .line 46
    :cond_2
    const/16 v11, 0x2c

    .line 47
    .line 48
    if-eq v8, v11, :cond_3

    .line 49
    .line 50
    if-ne v8, v10, :cond_c

    .line 51
    .line 52
    :cond_3
    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    add-int/lit8 v8, v2, 0x1

    .line 61
    .line 62
    if-nez v5, :cond_4

    .line 63
    .line 64
    const-string v5, "endpoint"

    .line 65
    .line 66
    :cond_4
    if-eqz v6, :cond_5

    .line 67
    .line 68
    invoke-virtual {v6, v5, v4}, Lgb/b;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_5
    move-object v5, v1

    .line 72
    move v4, v8

    .line 73
    goto :goto_2

    .line 74
    :cond_6
    const/16 v13, 0x5c

    .line 75
    .line 76
    if-ne v8, v13, :cond_7

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_7
    const/4 v3, 0x2

    .line 80
    :cond_8
    const/16 v12, 0x5b

    .line 81
    .line 82
    if-ne v8, v12, :cond_c

    .line 83
    .line 84
    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-nez v4, :cond_a

    .line 97
    .line 98
    add-int/lit8 v3, v2, 0x1

    .line 99
    .line 100
    invoke-virtual {p0, v12, v3}, Ljava/lang/String;->indexOf(II)I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    invoke-virtual {p0, v10, v2}, Ljava/lang/String;->indexOf(II)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-ltz v3, :cond_9

    .line 109
    .line 110
    if-ltz v4, :cond_9

    .line 111
    .line 112
    add-int/lit8 v6, v3, -0x1

    .line 113
    .line 114
    if-ne v4, v6, :cond_9

    .line 115
    .line 116
    add-int/lit8 v4, v4, 0x1

    .line 117
    .line 118
    invoke-virtual {p0, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    move v14, v3

    .line 123
    move-object v3, v2

    .line 124
    move v2, v14

    .line 125
    goto :goto_1

    .line 126
    :cond_9
    const-string v3, "127.0.0.1"

    .line 127
    .line 128
    :cond_a
    :goto_1
    new-instance v6, Lgb/b;

    .line 129
    .line 130
    invoke-direct {v6, v7, v3}, Lgb/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    add-int/lit8 v3, v2, 0x1

    .line 134
    .line 135
    move v4, v3

    .line 136
    const/4 v3, 0x5

    .line 137
    goto :goto_2

    .line 138
    :cond_b
    const/16 v10, 0x3a

    .line 139
    .line 140
    if-ne v8, v10, :cond_c

    .line 141
    .line 142
    invoke-virtual {p0, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    add-int/lit8 v3, v2, 0x1

    .line 147
    .line 148
    move v4, v3

    .line 149
    const/4 v3, 0x1

    .line 150
    :cond_c
    :goto_2
    add-int/2addr v2, v9

    .line 151
    array-length v8, v0

    .line 152
    if-lt v2, v8, :cond_0

    .line 153
    .line 154
    if-eqz v6, :cond_d

    .line 155
    .line 156
    invoke-virtual {v6}, Lgb/b;->b()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    if-eqz v0, :cond_d

    .line 161
    .line 162
    return-object v6

    .line 163
    :cond_d
    new-instance v0, Lgb/e;

    .line 164
    .line 165
    new-instance v1, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string v2, "Invalid binding URL: "

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-direct {v0, p0}, Lgb/e;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw v0
.end method

.method public static k(Ljava/lang/String;Ldb/d;)Lgb/f;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Lgb/e;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0}, Lgb/f;->m(Ljava/lang/String;Ldb/d;Z)Lgb/f;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static m(Ljava/lang/String;Ldb/d;Z)Lgb/f;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Lgb/e;
        }
    .end annotation

    .line 1
    const-string v0, "ncacn_np:"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lgb/h;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1, p2}, Lgb/h;-><init>(Ljava/lang/String;Ldb/d;Z)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance p1, Lgb/e;

    .line 16
    .line 17
    new-instance p2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v0, "DCERPC transport not supported: "

    .line 23
    .line 24
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-direct {p1, p0}, Lgb/e;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1
.end method


# virtual methods
.method public abstract C()Ljava/lang/String;
.end method

.method public abstract D()Ldb/d;
.end method

.method public final J(Lgb/g;[B)[B
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lgb/e;,
            Lib/b;
        }
    .end annotation

    .line 1
    iget v0, p1, Lgb/g;->a:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-ne v0, v2, :cond_0

    .line 7
    .line 8
    iget v0, p1, Lgb/g;->c:I

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/16 v0, 0x18

    .line 12
    .line 13
    :goto_0
    iget v3, p0, Lgb/f;->c:I

    .line 14
    .line 15
    new-array v3, v3, [B

    .line 16
    .line 17
    new-instance v4, Lib/a;

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    invoke-direct {v4, v3, v5}, Lib/a;-><init>([BI)V

    .line 21
    .line 22
    .line 23
    :goto_1
    invoke-virtual {p1, v2}, Lgb/g;->J(I)Z

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    if-nez v6, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0, v3}, Lgb/f;->e([B)I

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v4}, Lgb/f;->i0(Lib/a;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4}, Lib/a;->w()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v4}, Lgb/g;->p(Lib/a;)V

    .line 39
    .line 40
    .line 41
    iget v6, p1, Lgb/g;->c:I

    .line 42
    .line 43
    sub-int/2addr v6, v1

    .line 44
    add-int v7, v0, v6

    .line 45
    .line 46
    array-length v8, p2

    .line 47
    if-le v7, v8, :cond_1

    .line 48
    .line 49
    new-array v8, v7, [B

    .line 50
    .line 51
    invoke-static {p2, v5, v8, v5, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 52
    .line 53
    .line 54
    move-object p2, v8

    .line 55
    :cond_1
    invoke-static {v3, v1, p2, v0, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 56
    .line 57
    .line 58
    move v0, v7

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    return-object p2
.end method

.method public final X(Lgb/g;[BLib/a;)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Lib/a;->t()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x18

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_4

    .line 10
    .line 11
    sub-int v3, v0, v2

    .line 12
    .line 13
    add-int/lit8 v4, v3, 0x18

    .line 14
    .line 15
    iget v5, p0, Lgb/f;->b:I

    .line 16
    .line 17
    const/4 v6, 0x2

    .line 18
    if-le v4, v5, :cond_0

    .line 19
    .line 20
    iget v3, p1, Lgb/g;->b:I

    .line 21
    .line 22
    and-int/lit8 v3, v3, -0x3

    .line 23
    .line 24
    iput v3, p1, Lgb/g;->b:I

    .line 25
    .line 26
    add-int/lit8 v3, v5, -0x18

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget v4, p1, Lgb/g;->b:I

    .line 30
    .line 31
    or-int/2addr v4, v6

    .line 32
    iput v4, p1, Lgb/g;->b:I

    .line 33
    .line 34
    iput v3, p1, Lgb/g;->e:I

    .line 35
    .line 36
    :goto_1
    add-int/lit8 v4, v3, 0x18

    .line 37
    .line 38
    iput v4, p1, Lgb/g;->c:I

    .line 39
    .line 40
    if-lez v2, :cond_1

    .line 41
    .line 42
    iget v4, p1, Lgb/g;->b:I

    .line 43
    .line 44
    and-int/lit8 v4, v4, -0x2

    .line 45
    .line 46
    iput v4, p1, Lgb/g;->b:I

    .line 47
    .line 48
    :cond_1
    iget v4, p1, Lgb/g;->b:I

    .line 49
    .line 50
    const/4 v5, 0x3

    .line 51
    and-int/2addr v4, v5

    .line 52
    if-eq v4, v5, :cond_2

    .line 53
    .line 54
    iput v2, p3, Lib/a;->d:I

    .line 55
    .line 56
    invoke-virtual {p3}, Lib/a;->w()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p3}, Lgb/g;->u(Lib/a;)V

    .line 60
    .line 61
    .line 62
    iget v4, p1, Lgb/g;->e:I

    .line 63
    .line 64
    invoke-virtual {p3, v4}, Lib/a;->k(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3, v1}, Lib/a;->m(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Lgb/g;->D()I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    invoke-virtual {p3, v4}, Lib/a;->m(I)V

    .line 75
    .line 76
    .line 77
    :cond_2
    iget v4, p1, Lgb/g;->b:I

    .line 78
    .line 79
    and-int/2addr v4, v6

    .line 80
    if-eq v4, v6, :cond_3

    .line 81
    .line 82
    iget v4, p1, Lgb/g;->c:I

    .line 83
    .line 84
    invoke-virtual {p0, p2, v2, v4}, Lgb/f;->f([BII)V

    .line 85
    .line 86
    .line 87
    add-int/2addr v2, v3

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    return v2

    .line 90
    :cond_4
    new-instance p1, Ljava/io/IOException;

    .line 91
    .line 92
    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    .line 93
    .line 94
    .line 95
    throw p1
.end method

.method public a0(Lgb/g;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lgb/e;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lgb/f;->d:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lgb/f;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lgb/f;->f:Ldb/d;

    .line 9
    .line 10
    invoke-interface {v0}, Ldb/d;->n()Ldb/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ldb/c;->getBuffer()[B

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lgb/f;->f:Ldb/d;

    .line 19
    .line 20
    invoke-interface {v1}, Ldb/d;->n()Ldb/c;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Ldb/c;->getBuffer()[B

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :try_start_0
    invoke-virtual {p0, p1, v1}, Lgb/f;->i(Lgb/g;[B)Lib/a;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p0, p1, v1, v2}, Lgb/f;->X(Lgb/g;[BLib/a;)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    iget v3, p1, Lgb/g;->c:I

    .line 37
    .line 38
    invoke-virtual {p0, v1, v2, v3, v0}, Lgb/f;->g([BII[B)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    const/4 v3, 0x0

    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    new-instance v4, Lib/a;

    .line 46
    .line 47
    invoke-direct {v4, v0, v3}, Lib/a;-><init>([BI)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v4}, Lgb/f;->i0(Lib/a;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v3}, Lib/a;->x(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v4}, Lgb/g;->p(Lib/a;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    :goto_0
    if-eqz v2, :cond_2

    .line 63
    .line 64
    const/4 v2, 0x2

    .line 65
    invoke-virtual {p1, v2}, Lgb/g;->J(I)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-nez v2, :cond_2

    .line 70
    .line 71
    new-instance v2, Lib/a;

    .line 72
    .line 73
    invoke-virtual {p0, p1, v0}, Lgb/f;->J(Lgb/g;[B)[B

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-direct {v2, v4, v3}, Lib/a;-><init>([BI)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    new-instance v2, Lib/a;

    .line 82
    .line 83
    invoke-direct {v2, v0, v3}, Lib/a;-><init>([BI)V

    .line 84
    .line 85
    .line 86
    :goto_1
    invoke-virtual {p1, v2}, Lgb/g;->k(Lib/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    .line 89
    iget-object v2, p0, Lgb/f;->f:Ldb/d;

    .line 90
    .line 91
    invoke-interface {v2}, Ldb/d;->n()Ldb/c;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-interface {v2, v0}, Ldb/c;->a([B)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lgb/f;->f:Ldb/d;

    .line 99
    .line 100
    invoke-interface {v0}, Ldb/d;->n()Ldb/c;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {v0, v1}, Ldb/c;->a([B)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Lgb/g;->H()Lgb/e;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    if-nez p1, :cond_3

    .line 112
    .line 113
    return-void

    .line 114
    :cond_3
    throw p1

    .line 115
    :goto_2
    iget-object v2, p0, Lgb/f;->f:Ldb/d;

    .line 116
    .line 117
    invoke-interface {v2}, Ldb/d;->n()Ldb/c;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-interface {v2, v0}, Ldb/c;->a([B)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lgb/f;->f:Ldb/d;

    .line 125
    .line 126
    invoke-interface {v0}, Ldb/d;->n()Ldb/c;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-interface {v0, v1}, Ldb/c;->a([B)V

    .line 131
    .line 132
    .line 133
    throw p1
.end method

.method public c()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lgb/e;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput v0, p0, Lgb/f;->d:I

    .line 4
    .line 5
    new-instance v0, Lgb/a;

    .line 6
    .line 7
    iget-object v1, p0, Lgb/f;->a:Lgb/b;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, Lgb/a;-><init>(Lgb/b;Lgb/f;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lgb/f;->a0(Lgb/g;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    :try_start_1
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    const/4 v1, 0x0

    .line 21
    iput v1, p0, Lgb/f;->d:I

    .line 22
    .line 23
    throw v0

    .line 24
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lgb/f;->d:I

    .line 3
    .line 4
    return-void
.end method

.method public d0(Lgb/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lgb/f;->e:Lgb/i;

    .line 2
    .line 3
    return-void
.end method

.method public abstract e([B)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract f([BII)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract g([BII[B)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public final i(Lgb/g;[B)Lib/a;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;,
            Lgb/e;
        }
    .end annotation

    .line 1
    new-instance v0, Lib/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p2, v1}, Lib/a;-><init>([BI)V

    .line 5
    .line 6
    .line 7
    const/4 p2, 0x3

    .line 8
    iput p2, p1, Lgb/g;->b:I

    .line 9
    .line 10
    sget-object p2, Lgb/f;->g:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iput p2, p1, Lgb/g;->d:I

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lgb/g;->m(Lib/a;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lgb/f;->e:Lgb/i;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lib/a;->x(I)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lgb/f;->e:Lgb/i;

    .line 29
    .line 30
    invoke-interface {p1, v0}, Lgb/i;->b(Lib/a;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-object v0
.end method

.method public final i0(Lib/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lgb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lib/a;->w()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x8

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lib/a;->x(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lib/a;->f()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Lib/a;->y(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lgb/f;->e:Lgb/i;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0, p1}, Lgb/i;->a(Lib/a;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public j()Lgb/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lgb/f;->a:Lgb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()I
    .locals 1

    .line 1
    iget v0, p0, Lgb/f;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public s()I
    .locals 1

    .line 1
    iget v0, p0, Lgb/f;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public abstract t()[B
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lgb/f;->a:Lgb/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lgb/b;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public abstract u()Ljava/lang/String;
.end method

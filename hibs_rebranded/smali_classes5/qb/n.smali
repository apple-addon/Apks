.class public Lqb/n;
.super Lpb/c;
.source "SourceFile"

# interfaces
.implements Llb/m;


# static fields
.field public static final R8:Lorg/slf4j/Logger;


# instance fields
.field public I4:I

.field public R4:I

.field public V2:I

.field public V3:I

.field public b4:I

.field public h3:Lqb/b;

.field public h4:I

.field public h5:I

.field public h6:Z

.field public q3:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lqb/n;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lqb/n;->R8:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/d;)V
    .locals 1

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lpb/c;-><init>(Ldb/i;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lqb/n;->h5:I

    .line 10
    .line 11
    new-instance v0, Lqb/b;

    .line 12
    .line 13
    invoke-direct {v0}, Lqb/b;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 17
    .line 18
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ldb/i;->h0()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput v0, p0, Lqb/n;->R4:I

    .line 27
    .line 28
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Ldb/i;->o0()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput v0, p0, Lqb/n;->q3:I

    .line 37
    .line 38
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Ldb/i;->c0()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iput v0, p0, Lqb/n;->V3:I

    .line 47
    .line 48
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {v0}, Ldb/i;->getSendBufferSize()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iput v0, p0, Lqb/n;->b4:I

    .line 57
    .line 58
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {v0}, Ldb/i;->getReceiveBufferSize()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iput v0, p0, Lqb/n;->h4:I

    .line 67
    .line 68
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {v0}, Ldb/i;->g()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iput v0, p0, Lqb/n;->I4:I

    .line 77
    .line 78
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-interface {p1}, Ldb/i;->m0()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    iput-boolean p1, p0, Lqb/n;->h6:Z

    .line 87
    .line 88
    return-void
.end method


# virtual methods
.method public C()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 2
    .line 3
    iget-boolean v0, v0, Lqb/b;->l:Z

    .line 4
    .line 5
    return v0
.end method

.method public D0([BI)I
    .locals 5

    .line 1
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 2
    .line 3
    iget v1, v0, Lqb/b;->f:I

    .line 4
    .line 5
    const/high16 v2, -0x80000000

    .line 6
    .line 7
    and-int/2addr v1, v2

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_2

    .line 10
    .line 11
    iget v1, v0, Lqb/b;->q:I

    .line 12
    .line 13
    new-array v3, v1, [B

    .line 14
    .line 15
    iput-object v3, v0, Lqb/b;->r:[B

    .line 16
    .line 17
    invoke-static {p1, p2, v3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 21
    .line 22
    iget v1, v0, Lqb/b;->q:I

    .line 23
    .line 24
    add-int v2, p2, v1

    .line 25
    .line 26
    iget v3, p0, Lpb/c;->l:I

    .line 27
    .line 28
    if-le v3, v1, :cond_1

    .line 29
    .line 30
    iget v0, p0, Lqb/n;->q3:I

    .line 31
    .line 32
    const v1, 0x8000

    .line 33
    .line 34
    .line 35
    and-int/2addr v0, v1

    .line 36
    const/16 v3, 0x100

    .line 37
    .line 38
    if-ne v0, v1, :cond_0

    .line 39
    .line 40
    invoke-static {p1, v2, v3}, LNb/f;->b([BII)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 45
    .line 46
    invoke-static {p1, v2, v0}, LNb/f;->d([BII)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, v1, Lqb/b;->g:Ljava/lang/String;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-static {p1, v2, v3}, LNb/f;->a([BII)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 58
    .line 59
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-static {p1, v2, v0, v3}, LNb/f;->c([BIILdb/i;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, v1, Lqb/b;->g:Ljava/lang/String;

    .line 68
    .line 69
    :goto_0
    add-int/2addr v2, v0

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    new-instance p1, Ljava/lang/String;

    .line 72
    .line 73
    invoke-direct {p1}, Ljava/lang/String;-><init>()V

    .line 74
    .line 75
    .line 76
    iput-object p1, v0, Lqb/b;->g:Ljava/lang/String;

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    const/16 v1, 0x10

    .line 80
    .line 81
    new-array v3, v1, [B

    .line 82
    .line 83
    iput-object v3, v0, Lqb/b;->s:[B

    .line 84
    .line 85
    invoke-static {p1, p2, v3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 89
    .line 90
    iget-object v3, v0, Lqb/b;->s:[B

    .line 91
    .line 92
    array-length v3, v3

    .line 93
    add-int/2addr v3, p2

    .line 94
    new-instance v4, Ljava/lang/String;

    .line 95
    .line 96
    invoke-direct {v4}, Ljava/lang/String;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object v4, v0, Lqb/b;->g:Ljava/lang/String;

    .line 100
    .line 101
    iget v0, p0, Lpb/c;->l:I

    .line 102
    .line 103
    if-le v0, v1, :cond_3

    .line 104
    .line 105
    iget-object v4, p0, Lqb/n;->h3:Lqb/b;

    .line 106
    .line 107
    sub-int/2addr v0, v1

    .line 108
    iput v0, v4, Lqb/b;->q:I

    .line 109
    .line 110
    new-array v1, v0, [B

    .line 111
    .line 112
    iput-object v1, v4, Lqb/b;->r:[B

    .line 113
    .line 114
    invoke-static {p1, v3, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 115
    .line 116
    .line 117
    sget-object p1, Lqb/n;->R8:Lorg/slf4j/Logger;

    .line 118
    .line 119
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_3

    .line 124
    .line 125
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 126
    .line 127
    iget-object v1, v0, Lqb/b;->r:[B

    .line 128
    .line 129
    iget v0, v0, Lqb/b;->q:I

    .line 130
    .line 131
    invoke-static {v1, v2, v0}, LNb/e;->f([BII)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const/4 v1, 0x1

    .line 136
    new-array v1, v1, [Ljava/lang/Object;

    .line 137
    .line 138
    aput-object v0, v1, v2

    .line 139
    .line 140
    const-string v0, "Have initial token %s"

    .line 141
    .line 142
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    :cond_3
    move v2, v3

    .line 150
    :goto_1
    sub-int/2addr v2, p2

    .line 151
    return v2
.end method

.method public F0([BI)I
    .locals 7

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lqb/n;->V2:I

    .line 6
    .line 7
    add-int/lit8 v1, p2, 0x2

    .line 8
    .line 9
    const/16 v2, 0xa

    .line 10
    .line 11
    if-le v0, v2, :cond_0

    .line 12
    .line 13
    sub-int/2addr v1, p2

    .line 14
    return v1

    .line 15
    :cond_0
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 16
    .line 17
    add-int/lit8 v2, p2, 0x3

    .line 18
    .line 19
    aget-byte v1, p1, v1

    .line 20
    .line 21
    and-int/lit16 v3, v1, 0xff

    .line 22
    .line 23
    iput v3, v0, Lqb/b;->h:I

    .line 24
    .line 25
    and-int/lit8 v3, v1, 0x1

    .line 26
    .line 27
    iput v3, v0, Lqb/b;->i:I

    .line 28
    .line 29
    and-int/lit8 v3, v1, 0x2

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x1

    .line 33
    const/4 v6, 0x2

    .line 34
    if-ne v3, v6, :cond_1

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x0

    .line 39
    :goto_0
    iput-boolean v3, v0, Lqb/b;->j:Z

    .line 40
    .line 41
    and-int/lit8 v3, v1, 0x4

    .line 42
    .line 43
    const/4 v6, 0x4

    .line 44
    if-ne v3, v6, :cond_2

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/4 v3, 0x0

    .line 49
    :goto_1
    iput-boolean v3, v0, Lqb/b;->k:Z

    .line 50
    .line 51
    const/16 v3, 0x8

    .line 52
    .line 53
    and-int/2addr v1, v3

    .line 54
    if-ne v1, v3, :cond_3

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    :cond_3
    iput-boolean v4, v0, Lqb/b;->l:Z

    .line 58
    .line 59
    invoke-static {p1, v2}, LFb/a;->a([BI)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    iput v1, v0, Lqb/b;->c:I

    .line 64
    .line 65
    add-int/lit8 v0, p2, 0x5

    .line 66
    .line 67
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 68
    .line 69
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput v0, v1, Lqb/b;->m:I

    .line 74
    .line 75
    add-int/lit8 v0, p2, 0x7

    .line 76
    .line 77
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 78
    .line 79
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput v0, v1, Lqb/b;->d:I

    .line 84
    .line 85
    add-int/lit8 v0, p2, 0xb

    .line 86
    .line 87
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 88
    .line 89
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iput v0, v1, Lqb/b;->n:I

    .line 94
    .line 95
    add-int/lit8 v0, p2, 0xf

    .line 96
    .line 97
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 98
    .line 99
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iput v0, v1, Lqb/b;->e:I

    .line 104
    .line 105
    add-int/lit8 v0, p2, 0x13

    .line 106
    .line 107
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 108
    .line 109
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iput v0, v1, Lqb/b;->f:I

    .line 114
    .line 115
    add-int/lit8 v0, p2, 0x17

    .line 116
    .line 117
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 118
    .line 119
    invoke-static {p1, v0}, LFb/a;->d([BI)J

    .line 120
    .line 121
    .line 122
    move-result-wide v2

    .line 123
    iput-wide v2, v1, Lqb/b;->o:J

    .line 124
    .line 125
    add-int/lit8 v0, p2, 0x1f

    .line 126
    .line 127
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    const/16 v1, 0x7fff

    .line 132
    .line 133
    if-le v0, v1, :cond_4

    .line 134
    .line 135
    const/high16 v1, 0x10000

    .line 136
    .line 137
    sub-int/2addr v1, v0

    .line 138
    mul-int/lit8 v0, v1, -0x1

    .line 139
    .line 140
    :cond_4
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 141
    .line 142
    iput v0, v1, Lqb/b;->p:I

    .line 143
    .line 144
    add-int/lit8 v0, p2, 0x21

    .line 145
    .line 146
    add-int/lit8 v2, p2, 0x22

    .line 147
    .line 148
    aget-byte p1, p1, v0

    .line 149
    .line 150
    and-int/lit16 p1, p1, 0xff

    .line 151
    .line 152
    iput p1, v1, Lqb/b;->q:I

    .line 153
    .line 154
    sub-int/2addr v2, p2

    .line 155
    return v2
.end method

.method public L()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lqb/n;->b1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public Q(LOb/e;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lpb/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    check-cast p1, Lpb/c;

    .line 7
    .line 8
    iget-boolean v0, p0, Lqb/n;->h6:Z

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lpb/c;->R0(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public S(Ldb/d;Llb/l;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lqb/n;->Y0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xa

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-le v0, v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 12
    .line 13
    iget v1, v0, Lqb/b;->f:I

    .line 14
    .line 15
    const/high16 v3, -0x80000000

    .line 16
    .line 17
    and-int/2addr v1, v3

    .line 18
    if-eq v1, v3, :cond_1

    .line 19
    .line 20
    iget v0, v0, Lqb/b;->q:I

    .line 21
    .line 22
    const/16 v1, 0x8

    .line 23
    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, Ldb/i;->t0()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    sget-object p1, Lqb/n;->R8:Lorg/slf4j/Logger;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v0, "Unexpected encryption key length: "

    .line 44
    .line 45
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 49
    .line 50
    iget v0, v0, Lqb/b;->q:I

    .line 51
    .line 52
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    return v2

    .line 63
    :cond_1
    invoke-interface {p2}, Llb/l;->h()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 70
    .line 71
    iget-boolean v1, v0, Lqb/b;->l:Z

    .line 72
    .line 73
    if-nez v1, :cond_3

    .line 74
    .line 75
    iget-boolean v0, v0, Lqb/b;->k:Z

    .line 76
    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {v0}, Ldb/i;->d()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_2

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    iget p2, p0, Lqb/n;->q3:I

    .line 91
    .line 92
    const v0, 0xffeb

    .line 93
    .line 94
    .line 95
    and-int/2addr p2, v0

    .line 96
    iput p2, p0, Lqb/n;->q3:I

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    :goto_0
    iget v0, p0, Lqb/n;->q3:I

    .line 100
    .line 101
    or-int/lit8 v0, v0, 0x4

    .line 102
    .line 103
    iput v0, p0, Lqb/n;->q3:I

    .line 104
    .line 105
    invoke-interface {p2}, Llb/l;->h()Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    if-nez p2, :cond_4

    .line 110
    .line 111
    invoke-virtual {p0}, Lqb/n;->C()Z

    .line 112
    .line 113
    .line 114
    move-result p2

    .line 115
    if-eqz p2, :cond_5

    .line 116
    .line 117
    :cond_4
    iget p2, p0, Lqb/n;->q3:I

    .line 118
    .line 119
    or-int/lit8 p2, p2, 0x10

    .line 120
    .line 121
    iput p2, p0, Lqb/n;->q3:I

    .line 122
    .line 123
    :cond_5
    :goto_1
    sget-object p2, Lqb/n;->R8:Lorg/slf4j/Logger;

    .line 124
    .line 125
    invoke-interface {p2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_8

    .line 130
    .line 131
    new-instance v0, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v1, "Signing "

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    iget v1, p0, Lqb/n;->q3:I

    .line 142
    .line 143
    and-int/lit8 v1, v1, 0x4

    .line 144
    .line 145
    if-eqz v1, :cond_6

    .line 146
    .line 147
    const-string v1, "enabled "

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_6
    const-string v1, "not-enabled "

    .line 151
    .line 152
    :goto_2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    iget v1, p0, Lqb/n;->q3:I

    .line 156
    .line 157
    and-int/lit8 v1, v1, 0x10

    .line 158
    .line 159
    if-eqz v1, :cond_7

    .line 160
    .line 161
    const-string v1, "required"

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_7
    const-string v1, "not-required"

    .line 165
    .line 166
    :goto_3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-interface {p2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    :cond_8
    iget v0, p0, Lqb/n;->V3:I

    .line 177
    .line 178
    iget-object v1, p0, Lqb/n;->h3:Lqb/b;

    .line 179
    .line 180
    iget v1, v1, Lqb/b;->c:I

    .line 181
    .line 182
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    iput v0, p0, Lqb/n;->V3:I

    .line 187
    .line 188
    const/4 v1, 0x1

    .line 189
    if-ge v0, v1, :cond_9

    .line 190
    .line 191
    iput v1, p0, Lqb/n;->V3:I

    .line 192
    .line 193
    :cond_9
    iget v0, p0, Lqb/n;->b4:I

    .line 194
    .line 195
    iget-object v4, p0, Lqb/n;->h3:Lqb/b;

    .line 196
    .line 197
    iget v4, v4, Lqb/b;->d:I

    .line 198
    .line 199
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    iput v0, p0, Lqb/n;->b4:I

    .line 204
    .line 205
    iget v0, p0, Lqb/n;->h4:I

    .line 206
    .line 207
    iget-object v4, p0, Lqb/n;->h3:Lqb/b;

    .line 208
    .line 209
    iget v4, v4, Lqb/b;->d:I

    .line 210
    .line 211
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    iput v0, p0, Lqb/n;->h4:I

    .line 216
    .line 217
    iget v0, p0, Lqb/n;->I4:I

    .line 218
    .line 219
    iget-object v4, p0, Lqb/n;->h3:Lqb/b;

    .line 220
    .line 221
    iget v4, v4, Lqb/b;->d:I

    .line 222
    .line 223
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    iput v0, p0, Lqb/n;->I4:I

    .line 228
    .line 229
    iget v0, p0, Lqb/n;->R4:I

    .line 230
    .line 231
    iget-object v4, p0, Lqb/n;->h3:Lqb/b;

    .line 232
    .line 233
    iget v4, v4, Lqb/b;->f:I

    .line 234
    .line 235
    and-int/2addr v0, v4

    .line 236
    iput v0, p0, Lqb/n;->R4:I

    .line 237
    .line 238
    and-int/2addr v4, v3

    .line 239
    if-ne v4, v3, :cond_a

    .line 240
    .line 241
    or-int/2addr v0, v3

    .line 242
    iput v0, p0, Lqb/n;->R4:I

    .line 243
    .line 244
    :cond_a
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-interface {v0}, Ldb/i;->m0()Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-nez v0, :cond_b

    .line 253
    .line 254
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-interface {v0}, Ldb/i;->C()Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    if-eqz v0, :cond_c

    .line 263
    .line 264
    :cond_b
    iget v0, p0, Lqb/n;->R4:I

    .line 265
    .line 266
    or-int/lit8 v0, v0, 0x4

    .line 267
    .line 268
    iput v0, p0, Lqb/n;->R4:I

    .line 269
    .line 270
    :cond_c
    iget v0, p0, Lqb/n;->R4:I

    .line 271
    .line 272
    and-int/lit8 v0, v0, 0x4

    .line 273
    .line 274
    if-nez v0, :cond_e

    .line 275
    .line 276
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    invoke-interface {p1}, Ldb/i;->C()Z

    .line 281
    .line 282
    .line 283
    move-result p1

    .line 284
    if-eqz p1, :cond_d

    .line 285
    .line 286
    iget p1, p0, Lqb/n;->R4:I

    .line 287
    .line 288
    or-int/lit8 p1, p1, 0x4

    .line 289
    .line 290
    iput p1, p0, Lqb/n;->R4:I

    .line 291
    .line 292
    iput-boolean v1, p0, Lqb/n;->h6:Z

    .line 293
    .line 294
    goto :goto_4

    .line 295
    :cond_d
    iput-boolean v2, p0, Lqb/n;->h6:Z

    .line 296
    .line 297
    iget p1, p0, Lqb/n;->q3:I

    .line 298
    .line 299
    and-int/lit16 p1, p1, 0x7fff

    .line 300
    .line 301
    iput p1, p0, Lqb/n;->q3:I

    .line 302
    .line 303
    goto :goto_4

    .line 304
    :cond_e
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    invoke-interface {p1}, Ldb/i;->m0()Z

    .line 309
    .line 310
    .line 311
    move-result p1

    .line 312
    iput-boolean p1, p0, Lqb/n;->h6:Z

    .line 313
    .line 314
    :goto_4
    iget-boolean p1, p0, Lqb/n;->h6:Z

    .line 315
    .line 316
    if-eqz p1, :cond_f

    .line 317
    .line 318
    const-string p1, "Unicode is enabled"

    .line 319
    .line 320
    invoke-interface {p2, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    goto :goto_5

    .line 324
    :cond_f
    const-string p1, "Unicode is disabled"

    .line 325
    .line 326
    invoke-interface {p2, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    :goto_5
    return v1
.end method

.method public T()Z
    .locals 2

    .line 1
    iget v0, p0, Lqb/n;->q3:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-ne v0, v1, :cond_0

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

.method public T0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public V0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public W(I)Z
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->R4:I

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public Y0()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->V2:I

    .line 2
    .line 3
    return v0
.end method

.method public Z0()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->R4:I

    .line 2
    .line 3
    return v0
.end method

.method public a1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->q3:I

    .line 2
    .line 3
    return v0
.end method

.method public b1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->V3:I

    .line 2
    .line 3
    return v0
.end method

.method public c1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->b4:I

    .line 2
    .line 3
    return v0
.end method

.method public d()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 2
    .line 3
    iget-boolean v1, v0, Lqb/b;->k:Z

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    iget-boolean v0, v0, Lqb/b;->l:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public d1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->h5:I

    .line 2
    .line 3
    return v0
.end method

.method public e1()Lqb/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lqb/n;->h3:Lqb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->I4:I

    .line 2
    .line 3
    return v0
.end method

.method public getReceiveBufferSize()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->h4:I

    .line 2
    .line 3
    return v0
.end method

.method public getSendBufferSize()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/n;->b4:I

    .line 2
    .line 3
    return v0
.end method

.method public l(Llb/b;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lpb/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    check-cast p1, Lpb/c;

    .line 7
    .line 8
    iget v0, p0, Lqb/n;->q3:I

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lpb/c;->t(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lpb/c;->A0()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    iget-boolean v0, p0, Lqb/n;->h6:Z

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 27
    :goto_1
    invoke-virtual {p1, v0}, Lpb/c;->R0(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lpb/c;->C0()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    const v0, 0x8000

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Lpb/c;->t(I)V

    .line 40
    .line 41
    .line 42
    :cond_3
    instance-of v0, p1, Lsb/a;

    .line 43
    .line 44
    if-eqz v0, :cond_4

    .line 45
    .line 46
    check-cast p1, Lsb/a;

    .line 47
    .line 48
    iget v0, p0, Lqb/n;->b4:I

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lsb/a;->i1(I)V

    .line 51
    .line 52
    .line 53
    :cond_4
    return-void
.end method

.method public m(Ldb/d;Z)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public m0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->p0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/16 v0, 0x1000

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lqb/n;->W(I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return v0
.end method

.method public q()Ldb/n;
    .locals 1

    .line 1
    sget-object v0, Ldb/n;->c:Ldb/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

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
    const-string v2, "SmbComNegotiateResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lpb/c;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",wordCount="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, Lpb/c;->k:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",dialectIndex="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, Lqb/n;->V2:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",securityMode=0x"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 46
    .line 47
    iget v2, v2, Lqb/b;->h:I

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, ",security="

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 63
    .line 64
    iget v2, v2, Lqb/b;->i:I

    .line 65
    .line 66
    if-nez v2, :cond_0

    .line 67
    .line 68
    const-string v2, "share"

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    const-string v2, "user"

    .line 72
    .line 73
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v2, ",encryptedPasswords="

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 82
    .line 83
    iget-boolean v2, v2, Lqb/b;->j:Z

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v2, ",maxMpxCount="

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 94
    .line 95
    iget v2, v2, Lqb/b;->c:I

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v2, ",maxNumberVcs="

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 106
    .line 107
    iget v2, v2, Lqb/b;->m:I

    .line 108
    .line 109
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v2, ",maxBufferSize="

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 118
    .line 119
    iget v2, v2, Lqb/b;->d:I

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v2, ",maxRawSize="

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 130
    .line 131
    iget v2, v2, Lqb/b;->n:I

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v2, ",sessionKey=0x"

    .line 137
    .line 138
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 142
    .line 143
    iget v2, v2, Lqb/b;->e:I

    .line 144
    .line 145
    const/16 v3, 0x8

    .line 146
    .line 147
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    const-string v2, ",capabilities=0x"

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 160
    .line 161
    iget v2, v2, Lqb/b;->f:I

    .line 162
    .line 163
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v2, ",serverTime="

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    new-instance v2, Ljava/util/Date;

    .line 176
    .line 177
    iget-object v3, p0, Lqb/n;->h3:Lqb/b;

    .line 178
    .line 179
    iget-wide v3, v3, Lqb/b;->o:J

    .line 180
    .line 181
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    const-string v2, ",serverTimeZone="

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 193
    .line 194
    iget v2, v2, Lqb/b;->p:I

    .line 195
    .line 196
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string v2, ",encryptionKeyLength="

    .line 200
    .line 201
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 205
    .line 206
    iget v2, v2, Lqb/b;->q:I

    .line 207
    .line 208
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    const-string v2, ",byteCount="

    .line 212
    .line 213
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    iget v2, p0, Lpb/c;->l:I

    .line 217
    .line 218
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    const-string v2, ",oemDomainName="

    .line 222
    .line 223
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    iget-object v2, p0, Lqb/n;->h3:Lqb/b;

    .line 227
    .line 228
    iget-object v2, v2, Lqb/b;->g:Ljava/lang/String;

    .line 229
    .line 230
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const-string v2, "]"

    .line 234
    .line 235
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    return-object v0
.end method

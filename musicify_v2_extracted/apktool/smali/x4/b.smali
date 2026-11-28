.class public final Lx4/b;
.super Lx4/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx4/b$b;,
        Lx4/b$c;,
        Lx4/b$a;
    }
.end annotation


# instance fields
.field public final h:LC3/K;

.field public final i:LC3/I;

.field public j:I

.field public final k:I

.field public final l:[Lx4/b$b;

.field public m:Lx4/b$b;

.field public n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LB3/a;",
            ">;"
        }
    .end annotation
.end field

.field public o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LB3/a;",
            ">;"
        }
    .end annotation
.end field

.field public p:Lx4/b$c;

.field public q:I


# direct methods
.method public constructor <init>(ILjava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "[B>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lx4/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lx4/b;->h:LC3/K;

    .line 10
    .line 11
    new-instance v0, LC3/I;

    .line 12
    .line 13
    invoke-direct {v0}, LC3/I;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lx4/b;->i:LC3/I;

    .line 17
    .line 18
    const/4 v0, -0x1

    .line 19
    iput v0, p0, Lx4/b;->j:I

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-ne p1, v0, :cond_0

    .line 23
    .line 24
    move p1, v1

    .line 25
    :cond_0
    iput p1, p0, Lx4/b;->k:I

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    sget-object v0, LC3/l;->a:[B

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-ne v0, v1, :cond_1

    .line 37
    .line 38
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, [B

    .line 43
    .line 44
    array-length v0, v0

    .line 45
    if-ne v0, v1, :cond_1

    .line 46
    .line 47
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    check-cast p2, [B

    .line 52
    .line 53
    aget-byte p2, p2, p1

    .line 54
    .line 55
    :cond_1
    const/16 p2, 0x8

    .line 56
    .line 57
    new-array v0, p2, [Lx4/b$b;

    .line 58
    .line 59
    iput-object v0, p0, Lx4/b;->l:[Lx4/b$b;

    .line 60
    .line 61
    move v0, p1

    .line 62
    :goto_0
    if-ge v0, p2, :cond_2

    .line 63
    .line 64
    iget-object v2, p0, Lx4/b;->l:[Lx4/b$b;

    .line 65
    .line 66
    new-instance v3, Lx4/b$b;

    .line 67
    .line 68
    invoke-direct {v3}, Lx4/b$b;-><init>()V

    .line 69
    .line 70
    .line 71
    aput-object v3, v2, v0

    .line 72
    .line 73
    add-int/2addr v0, v1

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    iget-object p2, p0, Lx4/b;->l:[Lx4/b$b;

    .line 76
    .line 77
    aget-object p1, p2, p1

    .line 78
    .line 79
    iput-object p1, p0, Lx4/b;->m:Lx4/b$b;

    .line 80
    .line 81
    return-void
.end method


# virtual methods
.method public final c()LDg/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lx4/b;->n:Ljava/util/List;

    .line 2
    .line 3
    iput-object v0, p0, Lx4/b;->o:Ljava/util/List;

    .line 4
    .line 5
    new-instance p0, LDg/i;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    check-cast v0, Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {p0, v0}, LDg/i;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final d(Lx4/c$a;)V
    .locals 9

    .line 1
    iget-object p1, p1, LH3/f;->d:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget-object v1, p0, Lx4/b;->h:LC3/K;

    .line 15
    .line 16
    invoke-virtual {v1, v0, p1}, LC3/K;->L([BI)V

    .line 17
    .line 18
    .line 19
    :cond_0
    :goto_0
    invoke-virtual {v1}, LC3/K;->a()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v0, 0x3

    .line 24
    if-lt p1, v0, :cond_9

    .line 25
    .line 26
    invoke-virtual {v1}, LC3/K;->A()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    and-int/lit8 v2, p1, 0x3

    .line 31
    .line 32
    const/4 v3, 0x4

    .line 33
    and-int/2addr p1, v3

    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    if-ne p1, v3, :cond_1

    .line 37
    .line 38
    move p1, v4

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move p1, v5

    .line 41
    :goto_1
    invoke-virtual {v1}, LC3/K;->A()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    int-to-byte v6, v6

    .line 46
    invoke-virtual {v1}, LC3/K;->A()I

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    int-to-byte v7, v7

    .line 51
    const/4 v8, 0x2

    .line 52
    if-eq v2, v8, :cond_2

    .line 53
    .line 54
    if-eq v2, v0, :cond_2

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    if-nez p1, :cond_3

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    if-ne v2, v0, :cond_6

    .line 61
    .line 62
    invoke-virtual {p0}, Lx4/b;->g()V

    .line 63
    .line 64
    .line 65
    and-int/lit16 p1, v6, 0xc0

    .line 66
    .line 67
    shr-int/lit8 p1, p1, 0x6

    .line 68
    .line 69
    iget v0, p0, Lx4/b;->j:I

    .line 70
    .line 71
    const/4 v2, -0x1

    .line 72
    if-eq v0, v2, :cond_4

    .line 73
    .line 74
    add-int/lit8 v0, v0, 0x1

    .line 75
    .line 76
    rem-int/2addr v0, v3

    .line 77
    if-eq p1, v0, :cond_4

    .line 78
    .line 79
    invoke-virtual {p0}, Lx4/b;->i()V

    .line 80
    .line 81
    .line 82
    new-instance v0, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    const-string v2, "Sequence number discontinuity. previous="

    .line 85
    .line 86
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget v2, p0, Lx4/b;->j:I

    .line 90
    .line 91
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v2, " current="

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :cond_4
    iput p1, p0, Lx4/b;->j:I

    .line 110
    .line 111
    and-int/lit8 v0, v6, 0x3f

    .line 112
    .line 113
    if-nez v0, :cond_5

    .line 114
    .line 115
    const/16 v0, 0x40

    .line 116
    .line 117
    :cond_5
    new-instance v2, Lx4/b$c;

    .line 118
    .line 119
    invoke-direct {v2, p1, v0}, Lx4/b$c;-><init>(II)V

    .line 120
    .line 121
    .line 122
    iput-object v2, p0, Lx4/b;->p:Lx4/b$c;

    .line 123
    .line 124
    iput v4, v2, Lx4/b$c;->d:I

    .line 125
    .line 126
    iget-object p1, v2, Lx4/b$c;->c:[B

    .line 127
    .line 128
    aput-byte v7, p1, v5

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_6
    if-ne v2, v8, :cond_7

    .line 132
    .line 133
    move v5, v4

    .line 134
    :cond_7
    invoke-static {v5}, LF3/m;->n(Z)V

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, Lx4/b;->p:Lx4/b$c;

    .line 138
    .line 139
    if-nez p1, :cond_8

    .line 140
    .line 141
    const-string p1, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START"

    .line 142
    .line 143
    invoke-static {p1}, LC3/x;->d(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_8
    iget-object v0, p1, Lx4/b$c;->c:[B

    .line 148
    .line 149
    iget v2, p1, Lx4/b$c;->d:I

    .line 150
    .line 151
    add-int/lit8 v3, v2, 0x1

    .line 152
    .line 153
    iput v3, p1, Lx4/b$c;->d:I

    .line 154
    .line 155
    aput-byte v6, v0, v2

    .line 156
    .line 157
    add-int/2addr v2, v8

    .line 158
    iput v2, p1, Lx4/b$c;->d:I

    .line 159
    .line 160
    aput-byte v7, v0, v3

    .line 161
    .line 162
    :goto_2
    iget-object p1, p0, Lx4/b;->p:Lx4/b$c;

    .line 163
    .line 164
    iget v0, p1, Lx4/b$c;->d:I

    .line 165
    .line 166
    iget p1, p1, Lx4/b$c;->b:I

    .line 167
    .line 168
    mul-int/2addr p1, v8

    .line 169
    sub-int/2addr p1, v4

    .line 170
    if-ne v0, p1, :cond_0

    .line 171
    .line 172
    invoke-virtual {p0}, Lx4/b;->g()V

    .line 173
    .line 174
    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :cond_9
    return-void
.end method

.method public final f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lx4/b;->n:Ljava/util/List;

    .line 2
    .line 3
    iget-object p0, p0, Lx4/b;->o:Ljava/util/List;

    .line 4
    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final flush()V
    .locals 3

    .line 1
    invoke-super {p0}, Lx4/c;->flush()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lx4/b;->n:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lx4/b;->o:Ljava/util/List;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, p0, Lx4/b;->q:I

    .line 11
    .line 12
    iget-object v2, p0, Lx4/b;->l:[Lx4/b$b;

    .line 13
    .line 14
    aget-object v1, v2, v1

    .line 15
    .line 16
    iput-object v1, p0, Lx4/b;->m:Lx4/b$b;

    .line 17
    .line 18
    invoke-virtual {p0}, Lx4/b;->i()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lx4/b;->p:Lx4/b$c;

    .line 22
    .line 23
    return-void
.end method

.method public final g()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lx4/b;->p:Lx4/b$c;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v2, v1, Lx4/b$c;->d:I

    .line 9
    .line 10
    iget v1, v1, Lx4/b$c;->b:I

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    mul-int/2addr v1, v3

    .line 14
    const/4 v4, 0x1

    .line 15
    sub-int/2addr v1, v4

    .line 16
    if-eq v2, v1, :cond_1

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v2, "DtvCcPacket ended prematurely; size is "

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, v0, Lx4/b;->p:Lx4/b$c;

    .line 26
    .line 27
    iget v2, v2, Lx4/b$c;->b:I

    .line 28
    .line 29
    mul-int/2addr v2, v3

    .line 30
    sub-int/2addr v2, v4

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ", but current index is "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v2, v0, Lx4/b;->p:Lx4/b$c;

    .line 40
    .line 41
    iget v2, v2, Lx4/b$c;->d:I

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v2, " (sequence number "

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v2, v0, Lx4/b;->p:Lx4/b$c;

    .line 52
    .line 53
    iget v2, v2, Lx4/b$c;->a:I

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, ");"

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    iget-object v1, v0, Lx4/b;->p:Lx4/b$c;

    .line 71
    .line 72
    iget-object v2, v1, Lx4/b$c;->c:[B

    .line 73
    .line 74
    iget v1, v1, Lx4/b$c;->d:I

    .line 75
    .line 76
    iget-object v5, v0, Lx4/b;->i:LC3/I;

    .line 77
    .line 78
    invoke-virtual {v5, v2, v1}, LC3/I;->l([BI)V

    .line 79
    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    :goto_0
    invoke-virtual {v5}, LC3/I;->b()I

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-lez v6, :cond_38

    .line 87
    .line 88
    const/4 v6, 0x3

    .line 89
    invoke-virtual {v5, v6}, LC3/I;->g(I)I

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    const/4 v8, 0x5

    .line 94
    invoke-virtual {v5, v8}, LC3/I;->g(I)I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    const/4 v9, 0x6

    .line 99
    const/4 v10, 0x7

    .line 100
    if-ne v7, v10, :cond_2

    .line 101
    .line 102
    invoke-virtual {v5, v3}, LC3/I;->o(I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5, v9}, LC3/I;->g(I)I

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    if-ge v7, v10, :cond_2

    .line 110
    .line 111
    const-string v11, "Invalid extended service number: "

    .line 112
    .line 113
    invoke-static {v7, v11}, LA3/f;->f(ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :cond_2
    if-nez v8, :cond_3

    .line 117
    .line 118
    if-eqz v7, :cond_38

    .line 119
    .line 120
    new-instance v1, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    const-string v3, "serviceNumber is non-zero ("

    .line 123
    .line 124
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v3, ") when blockSize is 0"

    .line 131
    .line 132
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_16

    .line 143
    .line 144
    :cond_3
    iget v11, v0, Lx4/b;->k:I

    .line 145
    .line 146
    if-eq v7, v11, :cond_4

    .line 147
    .line 148
    invoke-virtual {v5, v8}, LC3/I;->p(I)V

    .line 149
    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_4
    invoke-virtual {v5}, LC3/I;->e()I

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    mul-int/lit8 v8, v8, 0x8

    .line 157
    .line 158
    add-int/2addr v8, v7

    .line 159
    :goto_1
    invoke-virtual {v5}, LC3/I;->e()I

    .line 160
    .line 161
    .line 162
    move-result v7

    .line 163
    if-ge v7, v8, :cond_37

    .line 164
    .line 165
    const/16 v7, 0x8

    .line 166
    .line 167
    invoke-virtual {v5, v7}, LC3/I;->g(I)I

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    const/16 v14, 0x17

    .line 172
    .line 173
    const/16 v12, 0x9f

    .line 174
    .line 175
    const/16 v15, 0x7f

    .line 176
    .line 177
    const/16 v1, 0x18

    .line 178
    .line 179
    const/16 v13, 0x1f

    .line 180
    .line 181
    const/16 v4, 0x10

    .line 182
    .line 183
    if-eq v11, v4, :cond_21

    .line 184
    .line 185
    const/16 v9, 0xa

    .line 186
    .line 187
    if-gt v11, v13, :cond_a

    .line 188
    .line 189
    if-eqz v11, :cond_9

    .line 190
    .line 191
    if-eq v11, v6, :cond_8

    .line 192
    .line 193
    if-eq v11, v7, :cond_7

    .line 194
    .line 195
    packed-switch v11, :pswitch_data_0

    .line 196
    .line 197
    .line 198
    const/16 v9, 0x11

    .line 199
    .line 200
    if-lt v11, v9, :cond_5

    .line 201
    .line 202
    if-gt v11, v14, :cond_5

    .line 203
    .line 204
    new-instance v1, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    const-string v4, "Currently unsupported COMMAND_EXT1 Command: "

    .line 207
    .line 208
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v5, v7}, LC3/I;->o(I)V

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_5
    if-lt v11, v1, :cond_6

    .line 226
    .line 227
    if-gt v11, v13, :cond_6

    .line 228
    .line 229
    new-instance v1, Ljava/lang/StringBuilder;

    .line 230
    .line 231
    const-string v7, "Currently unsupported COMMAND_P16 Command: "

    .line 232
    .line 233
    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v5, v4}, LC3/I;->o(I)V

    .line 247
    .line 248
    .line 249
    goto :goto_2

    .line 250
    :cond_6
    const-string v1, "Invalid C0 command: "

    .line 251
    .line 252
    invoke-static {v11, v1}, LA3/f;->f(ILjava/lang/String;)V

    .line 253
    .line 254
    .line 255
    goto :goto_2

    .line 256
    :pswitch_0
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 257
    .line 258
    invoke-virtual {v1, v9}, Lx4/b$b;->a(C)V

    .line 259
    .line 260
    .line 261
    goto :goto_2

    .line 262
    :pswitch_1
    invoke-virtual {v0}, Lx4/b;->i()V

    .line 263
    .line 264
    .line 265
    goto :goto_2

    .line 266
    :cond_7
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 267
    .line 268
    iget-object v1, v1, Lx4/b$b;->b:Landroid/text/SpannableStringBuilder;

    .line 269
    .line 270
    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    .line 271
    .line 272
    .line 273
    move-result v4

    .line 274
    if-lez v4, :cond_9

    .line 275
    .line 276
    add-int/lit8 v7, v4, -0x1

    .line 277
    .line 278
    invoke-virtual {v1, v7, v4}, Landroid/text/SpannableStringBuilder;->delete(II)Landroid/text/SpannableStringBuilder;

    .line 279
    .line 280
    .line 281
    goto :goto_2

    .line 282
    :cond_8
    invoke-virtual {v0}, Lx4/b;->h()Ljava/util/List;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    iput-object v1, v0, Lx4/b;->n:Ljava/util/List;

    .line 287
    .line 288
    :cond_9
    :goto_2
    :pswitch_2
    move v4, v3

    .line 289
    move v3, v6

    .line 290
    move v11, v10

    .line 291
    goto :goto_4

    .line 292
    :cond_a
    if-gt v11, v15, :cond_c

    .line 293
    .line 294
    if-ne v11, v15, :cond_b

    .line 295
    .line 296
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 297
    .line 298
    const/16 v2, 0x266b

    .line 299
    .line 300
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 301
    .line 302
    .line 303
    goto :goto_3

    .line 304
    :cond_b
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 305
    .line 306
    and-int/lit16 v2, v11, 0xff

    .line 307
    .line 308
    int-to-char v2, v2

    .line 309
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 310
    .line 311
    .line 312
    :goto_3
    move v4, v3

    .line 313
    move v3, v6

    .line 314
    move v11, v10

    .line 315
    const/4 v2, 0x1

    .line 316
    :goto_4
    const/4 v9, 0x1

    .line 317
    const/4 v10, 0x0

    .line 318
    :goto_5
    const/4 v12, 0x6

    .line 319
    goto/16 :goto_15

    .line 320
    .line 321
    :cond_c
    if-gt v11, v12, :cond_1f

    .line 322
    .line 323
    const/4 v2, 0x4

    .line 324
    iget-object v12, v0, Lx4/b;->l:[Lx4/b$b;

    .line 325
    .line 326
    packed-switch v11, :pswitch_data_1

    .line 327
    .line 328
    .line 329
    :pswitch_3
    const-string v1, "Invalid C1 command: "

    .line 330
    .line 331
    invoke-static {v11, v1}, LA3/f;->f(ILjava/lang/String;)V

    .line 332
    .line 333
    .line 334
    :pswitch_4
    move v3, v6

    .line 335
    :cond_d
    :goto_6
    const/4 v9, 0x1

    .line 336
    :cond_e
    const/4 v10, 0x0

    .line 337
    goto/16 :goto_10

    .line 338
    .line 339
    :pswitch_5
    add-int/lit16 v11, v11, -0x98

    .line 340
    .line 341
    aget-object v1, v12, v11

    .line 342
    .line 343
    invoke-virtual {v5, v3}, LC3/I;->o(I)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 347
    .line 348
    .line 349
    move-result v4

    .line 350
    invoke-virtual {v5, v3}, LC3/I;->o(I)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v5, v6}, LC3/I;->g(I)I

    .line 354
    .line 355
    .line 356
    move-result v9

    .line 357
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 358
    .line 359
    .line 360
    move-result v13

    .line 361
    invoke-virtual {v5, v10}, LC3/I;->g(I)I

    .line 362
    .line 363
    .line 364
    move-result v14

    .line 365
    invoke-virtual {v5, v7}, LC3/I;->g(I)I

    .line 366
    .line 367
    .line 368
    move-result v7

    .line 369
    invoke-virtual {v5, v2}, LC3/I;->g(I)I

    .line 370
    .line 371
    .line 372
    move-result v15

    .line 373
    invoke-virtual {v5, v2}, LC3/I;->g(I)I

    .line 374
    .line 375
    .line 376
    move-result v2

    .line 377
    invoke-virtual {v5, v3}, LC3/I;->o(I)V

    .line 378
    .line 379
    .line 380
    const/4 v10, 0x6

    .line 381
    invoke-virtual {v5, v10}, LC3/I;->o(I)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v5, v3}, LC3/I;->o(I)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v5, v6}, LC3/I;->g(I)I

    .line 388
    .line 389
    .line 390
    move-result v10

    .line 391
    invoke-virtual {v5, v6}, LC3/I;->g(I)I

    .line 392
    .line 393
    .line 394
    move-result v3

    .line 395
    const/4 v6, 0x1

    .line 396
    iput-boolean v6, v1, Lx4/b$b;->c:Z

    .line 397
    .line 398
    iput-boolean v4, v1, Lx4/b$b;->d:Z

    .line 399
    .line 400
    iput v9, v1, Lx4/b$b;->e:I

    .line 401
    .line 402
    iput-boolean v13, v1, Lx4/b$b;->f:Z

    .line 403
    .line 404
    iput v14, v1, Lx4/b$b;->g:I

    .line 405
    .line 406
    iput v7, v1, Lx4/b$b;->h:I

    .line 407
    .line 408
    iput v15, v1, Lx4/b$b;->i:I

    .line 409
    .line 410
    iget v4, v1, Lx4/b$b;->j:I

    .line 411
    .line 412
    add-int/2addr v2, v6

    .line 413
    if-eq v4, v2, :cond_10

    .line 414
    .line 415
    iput v2, v1, Lx4/b$b;->j:I

    .line 416
    .line 417
    :goto_7
    iget-object v2, v1, Lx4/b$b;->a:Ljava/util/ArrayList;

    .line 418
    .line 419
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    iget v6, v1, Lx4/b$b;->j:I

    .line 424
    .line 425
    if-ge v4, v6, :cond_f

    .line 426
    .line 427
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 428
    .line 429
    .line 430
    move-result v4

    .line 431
    const/16 v6, 0xf

    .line 432
    .line 433
    if-lt v4, v6, :cond_10

    .line 434
    .line 435
    :cond_f
    const/4 v4, 0x0

    .line 436
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    goto :goto_7

    .line 440
    :cond_10
    if-eqz v10, :cond_11

    .line 441
    .line 442
    iget v2, v1, Lx4/b$b;->l:I

    .line 443
    .line 444
    if-eq v2, v10, :cond_11

    .line 445
    .line 446
    iput v10, v1, Lx4/b$b;->l:I

    .line 447
    .line 448
    add-int/lit8 v10, v10, -0x1

    .line 449
    .line 450
    sget-object v2, Lx4/b$b;->B:[I

    .line 451
    .line 452
    aget v2, v2, v10

    .line 453
    .line 454
    sget-object v4, Lx4/b$b;->A:[Z

    .line 455
    .line 456
    aget-boolean v4, v4, v10

    .line 457
    .line 458
    sget-object v4, Lx4/b$b;->y:[I

    .line 459
    .line 460
    aget v4, v4, v10

    .line 461
    .line 462
    sget-object v4, Lx4/b$b;->z:[I

    .line 463
    .line 464
    aget v4, v4, v10

    .line 465
    .line 466
    sget-object v4, Lx4/b$b;->x:[I

    .line 467
    .line 468
    aget v4, v4, v10

    .line 469
    .line 470
    iput v2, v1, Lx4/b$b;->n:I

    .line 471
    .line 472
    iput v4, v1, Lx4/b$b;->k:I

    .line 473
    .line 474
    :cond_11
    if-eqz v3, :cond_12

    .line 475
    .line 476
    iget v2, v1, Lx4/b$b;->m:I

    .line 477
    .line 478
    if-eq v2, v3, :cond_12

    .line 479
    .line 480
    iput v3, v1, Lx4/b$b;->m:I

    .line 481
    .line 482
    add-int/lit8 v3, v3, -0x1

    .line 483
    .line 484
    sget-object v2, Lx4/b$b;->D:[I

    .line 485
    .line 486
    aget v2, v2, v3

    .line 487
    .line 488
    sget-object v2, Lx4/b$b;->C:[I

    .line 489
    .line 490
    aget v2, v2, v3

    .line 491
    .line 492
    const/4 v4, 0x0

    .line 493
    invoke-virtual {v1, v4, v4}, Lx4/b$b;->e(ZZ)V

    .line 494
    .line 495
    .line 496
    sget-object v2, Lx4/b$b;->E:[I

    .line 497
    .line 498
    aget v2, v2, v3

    .line 499
    .line 500
    sget v3, Lx4/b$b;->v:I

    .line 501
    .line 502
    invoke-virtual {v1, v3, v2}, Lx4/b$b;->f(II)V

    .line 503
    .line 504
    .line 505
    :cond_12
    iget v1, v0, Lx4/b;->q:I

    .line 506
    .line 507
    if-eq v1, v11, :cond_13

    .line 508
    .line 509
    iput v11, v0, Lx4/b;->q:I

    .line 510
    .line 511
    aget-object v1, v12, v11

    .line 512
    .line 513
    iput-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 514
    .line 515
    :cond_13
    :goto_8
    const/4 v3, 0x3

    .line 516
    goto/16 :goto_6

    .line 517
    .line 518
    :pswitch_6
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 519
    .line 520
    iget-boolean v1, v1, Lx4/b$b;->c:Z

    .line 521
    .line 522
    if-nez v1, :cond_14

    .line 523
    .line 524
    const/16 v1, 0x20

    .line 525
    .line 526
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    .line 527
    .line 528
    .line 529
    goto :goto_8

    .line 530
    :cond_14
    const/4 v1, 0x2

    .line 531
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 532
    .line 533
    .line 534
    move-result v2

    .line 535
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 536
    .line 537
    .line 538
    move-result v3

    .line 539
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 540
    .line 541
    .line 542
    move-result v4

    .line 543
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 544
    .line 545
    .line 546
    move-result v6

    .line 547
    invoke-static {v3, v4, v6, v2}, Lx4/b$b;->c(IIII)I

    .line 548
    .line 549
    .line 550
    move-result v2

    .line 551
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 552
    .line 553
    .line 554
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 555
    .line 556
    .line 557
    move-result v3

    .line 558
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 559
    .line 560
    .line 561
    move-result v4

    .line 562
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 563
    .line 564
    .line 565
    move-result v6

    .line 566
    const/4 v9, 0x0

    .line 567
    invoke-static {v3, v4, v6, v9}, Lx4/b$b;->c(IIII)I

    .line 568
    .line 569
    .line 570
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 571
    .line 572
    .line 573
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 574
    .line 575
    .line 576
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 577
    .line 578
    .line 579
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 580
    .line 581
    .line 582
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 583
    .line 584
    .line 585
    move-result v3

    .line 586
    invoke-virtual {v5, v7}, LC3/I;->o(I)V

    .line 587
    .line 588
    .line 589
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 590
    .line 591
    iput v2, v1, Lx4/b$b;->n:I

    .line 592
    .line 593
    iput v3, v1, Lx4/b$b;->k:I

    .line 594
    .line 595
    goto :goto_8

    .line 596
    :pswitch_7
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 597
    .line 598
    iget-boolean v1, v1, Lx4/b$b;->c:Z

    .line 599
    .line 600
    if-nez v1, :cond_15

    .line 601
    .line 602
    invoke-virtual {v5, v4}, LC3/I;->o(I)V

    .line 603
    .line 604
    .line 605
    goto :goto_8

    .line 606
    :cond_15
    invoke-virtual {v5, v2}, LC3/I;->o(I)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v5, v2}, LC3/I;->g(I)I

    .line 610
    .line 611
    .line 612
    move-result v1

    .line 613
    const/4 v2, 0x2

    .line 614
    invoke-virtual {v5, v2}, LC3/I;->o(I)V

    .line 615
    .line 616
    .line 617
    const/4 v10, 0x6

    .line 618
    invoke-virtual {v5, v10}, LC3/I;->g(I)I

    .line 619
    .line 620
    .line 621
    iget-object v2, v0, Lx4/b;->m:Lx4/b$b;

    .line 622
    .line 623
    iget v3, v2, Lx4/b$b;->u:I

    .line 624
    .line 625
    if-eq v3, v1, :cond_16

    .line 626
    .line 627
    invoke-virtual {v2, v9}, Lx4/b$b;->a(C)V

    .line 628
    .line 629
    .line 630
    :cond_16
    iput v1, v2, Lx4/b$b;->u:I

    .line 631
    .line 632
    goto :goto_8

    .line 633
    :pswitch_8
    iget-object v2, v0, Lx4/b;->m:Lx4/b$b;

    .line 634
    .line 635
    iget-boolean v2, v2, Lx4/b$b;->c:Z

    .line 636
    .line 637
    if-nez v2, :cond_17

    .line 638
    .line 639
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    .line 640
    .line 641
    .line 642
    goto :goto_8

    .line 643
    :cond_17
    const/4 v1, 0x2

    .line 644
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 645
    .line 646
    .line 647
    move-result v2

    .line 648
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 649
    .line 650
    .line 651
    move-result v3

    .line 652
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 653
    .line 654
    .line 655
    move-result v4

    .line 656
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 657
    .line 658
    .line 659
    move-result v6

    .line 660
    invoke-static {v3, v4, v6, v2}, Lx4/b$b;->c(IIII)I

    .line 661
    .line 662
    .line 663
    move-result v2

    .line 664
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 665
    .line 666
    .line 667
    move-result v3

    .line 668
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 669
    .line 670
    .line 671
    move-result v4

    .line 672
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 673
    .line 674
    .line 675
    move-result v6

    .line 676
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 677
    .line 678
    .line 679
    move-result v7

    .line 680
    invoke-static {v4, v6, v7, v3}, Lx4/b$b;->c(IIII)I

    .line 681
    .line 682
    .line 683
    move-result v3

    .line 684
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    .line 685
    .line 686
    .line 687
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 688
    .line 689
    .line 690
    move-result v4

    .line 691
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 692
    .line 693
    .line 694
    move-result v6

    .line 695
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 696
    .line 697
    .line 698
    move-result v7

    .line 699
    const/4 v9, 0x0

    .line 700
    invoke-static {v4, v6, v7, v9}, Lx4/b$b;->c(IIII)I

    .line 701
    .line 702
    .line 703
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 704
    .line 705
    invoke-virtual {v1, v2, v3}, Lx4/b$b;->f(II)V

    .line 706
    .line 707
    .line 708
    goto/16 :goto_8

    .line 709
    .line 710
    :pswitch_9
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 711
    .line 712
    iget-boolean v1, v1, Lx4/b$b;->c:Z

    .line 713
    .line 714
    if-nez v1, :cond_18

    .line 715
    .line 716
    invoke-virtual {v5, v4}, LC3/I;->o(I)V

    .line 717
    .line 718
    .line 719
    goto/16 :goto_8

    .line 720
    .line 721
    :cond_18
    invoke-virtual {v5, v2}, LC3/I;->g(I)I

    .line 722
    .line 723
    .line 724
    const/4 v1, 0x2

    .line 725
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 726
    .line 727
    .line 728
    invoke-virtual {v5, v1}, LC3/I;->g(I)I

    .line 729
    .line 730
    .line 731
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 732
    .line 733
    .line 734
    move-result v1

    .line 735
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 736
    .line 737
    .line 738
    move-result v2

    .line 739
    const/4 v3, 0x3

    .line 740
    invoke-virtual {v5, v3}, LC3/I;->g(I)I

    .line 741
    .line 742
    .line 743
    invoke-virtual {v5, v3}, LC3/I;->g(I)I

    .line 744
    .line 745
    .line 746
    iget-object v4, v0, Lx4/b;->m:Lx4/b$b;

    .line 747
    .line 748
    invoke-virtual {v4, v1, v2}, Lx4/b$b;->e(ZZ)V

    .line 749
    .line 750
    .line 751
    goto/16 :goto_6

    .line 752
    .line 753
    :pswitch_a
    move v3, v6

    .line 754
    invoke-virtual {v0}, Lx4/b;->i()V

    .line 755
    .line 756
    .line 757
    goto/16 :goto_6

    .line 758
    .line 759
    :pswitch_b
    move v3, v6

    .line 760
    invoke-virtual {v5, v7}, LC3/I;->o(I)V

    .line 761
    .line 762
    .line 763
    goto/16 :goto_6

    .line 764
    .line 765
    :pswitch_c
    move v3, v6

    .line 766
    const/4 v1, 0x1

    .line 767
    :goto_9
    if-gt v1, v7, :cond_d

    .line 768
    .line 769
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 770
    .line 771
    .line 772
    move-result v2

    .line 773
    if-eqz v2, :cond_19

    .line 774
    .line 775
    rsub-int/lit8 v2, v1, 0x8

    .line 776
    .line 777
    aget-object v2, v12, v2

    .line 778
    .line 779
    invoke-virtual {v2}, Lx4/b$b;->d()V

    .line 780
    .line 781
    .line 782
    :cond_19
    add-int/lit8 v1, v1, 0x1

    .line 783
    .line 784
    goto :goto_9

    .line 785
    :pswitch_d
    move v3, v6

    .line 786
    const/4 v6, 0x1

    .line 787
    :goto_a
    if-gt v6, v7, :cond_d

    .line 788
    .line 789
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 790
    .line 791
    .line 792
    move-result v1

    .line 793
    if-eqz v1, :cond_1a

    .line 794
    .line 795
    rsub-int/lit8 v1, v6, 0x8

    .line 796
    .line 797
    aget-object v1, v12, v1

    .line 798
    .line 799
    iget-boolean v2, v1, Lx4/b$b;->d:Z

    .line 800
    .line 801
    const/16 v16, 0x1

    .line 802
    .line 803
    xor-int/lit8 v2, v2, 0x1

    .line 804
    .line 805
    iput-boolean v2, v1, Lx4/b$b;->d:Z

    .line 806
    .line 807
    :cond_1a
    add-int/lit8 v6, v6, 0x1

    .line 808
    .line 809
    goto :goto_a

    .line 810
    :pswitch_e
    move v3, v6

    .line 811
    const/4 v6, 0x1

    .line 812
    :goto_b
    if-gt v6, v7, :cond_d

    .line 813
    .line 814
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 815
    .line 816
    .line 817
    move-result v1

    .line 818
    if-eqz v1, :cond_1b

    .line 819
    .line 820
    rsub-int/lit8 v1, v6, 0x8

    .line 821
    .line 822
    aget-object v1, v12, v1

    .line 823
    .line 824
    const/4 v4, 0x0

    .line 825
    iput-boolean v4, v1, Lx4/b$b;->d:Z

    .line 826
    .line 827
    :cond_1b
    add-int/lit8 v6, v6, 0x1

    .line 828
    .line 829
    goto :goto_b

    .line 830
    :pswitch_f
    move v3, v6

    .line 831
    const/4 v6, 0x1

    .line 832
    :goto_c
    if-gt v6, v7, :cond_d

    .line 833
    .line 834
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 835
    .line 836
    .line 837
    move-result v1

    .line 838
    if-eqz v1, :cond_1c

    .line 839
    .line 840
    rsub-int/lit8 v1, v6, 0x8

    .line 841
    .line 842
    aget-object v1, v12, v1

    .line 843
    .line 844
    const/4 v9, 0x1

    .line 845
    iput-boolean v9, v1, Lx4/b$b;->d:Z

    .line 846
    .line 847
    goto :goto_d

    .line 848
    :cond_1c
    const/4 v9, 0x1

    .line 849
    :goto_d
    add-int/lit8 v6, v6, 0x1

    .line 850
    .line 851
    goto :goto_c

    .line 852
    :pswitch_10
    move v3, v6

    .line 853
    const/4 v9, 0x1

    .line 854
    move v6, v9

    .line 855
    :goto_e
    if-gt v6, v7, :cond_e

    .line 856
    .line 857
    invoke-virtual {v5}, LC3/I;->f()Z

    .line 858
    .line 859
    .line 860
    move-result v1

    .line 861
    if-eqz v1, :cond_1d

    .line 862
    .line 863
    rsub-int/lit8 v1, v6, 0x8

    .line 864
    .line 865
    aget-object v1, v12, v1

    .line 866
    .line 867
    iget-object v2, v1, Lx4/b$b;->a:Ljava/util/ArrayList;

    .line 868
    .line 869
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 870
    .line 871
    .line 872
    iget-object v2, v1, Lx4/b$b;->b:Landroid/text/SpannableStringBuilder;

    .line 873
    .line 874
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->clear()V

    .line 875
    .line 876
    .line 877
    const/4 v2, -0x1

    .line 878
    iput v2, v1, Lx4/b$b;->o:I

    .line 879
    .line 880
    iput v2, v1, Lx4/b$b;->p:I

    .line 881
    .line 882
    iput v2, v1, Lx4/b$b;->q:I

    .line 883
    .line 884
    iput v2, v1, Lx4/b$b;->s:I

    .line 885
    .line 886
    const/4 v10, 0x0

    .line 887
    iput v10, v1, Lx4/b$b;->u:I

    .line 888
    .line 889
    goto :goto_f

    .line 890
    :cond_1d
    const/4 v10, 0x0

    .line 891
    :goto_f
    add-int/lit8 v6, v6, 0x1

    .line 892
    .line 893
    goto :goto_e

    .line 894
    :pswitch_11
    move v3, v6

    .line 895
    const/4 v9, 0x1

    .line 896
    const/4 v10, 0x0

    .line 897
    add-int/lit8 v11, v11, -0x80

    .line 898
    .line 899
    iget v1, v0, Lx4/b;->q:I

    .line 900
    .line 901
    if-eq v1, v11, :cond_1e

    .line 902
    .line 903
    iput v11, v0, Lx4/b;->q:I

    .line 904
    .line 905
    aget-object v1, v12, v11

    .line 906
    .line 907
    iput-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 908
    .line 909
    :cond_1e
    :goto_10
    move v2, v9

    .line 910
    :goto_11
    const/4 v4, 0x2

    .line 911
    const/4 v11, 0x7

    .line 912
    goto/16 :goto_5

    .line 913
    .line 914
    :cond_1f
    move v3, v6

    .line 915
    const/16 v1, 0xff

    .line 916
    .line 917
    const/4 v9, 0x1

    .line 918
    const/4 v10, 0x0

    .line 919
    if-gt v11, v1, :cond_20

    .line 920
    .line 921
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 922
    .line 923
    and-int/lit16 v2, v11, 0xff

    .line 924
    .line 925
    int-to-char v2, v2

    .line 926
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 927
    .line 928
    .line 929
    goto :goto_10

    .line 930
    :cond_20
    const-string v1, "Invalid base command: "

    .line 931
    .line 932
    invoke-static {v11, v1}, LA3/f;->f(ILjava/lang/String;)V

    .line 933
    .line 934
    .line 935
    goto :goto_11

    .line 936
    :cond_21
    move v3, v6

    .line 937
    const/4 v9, 0x1

    .line 938
    const/4 v10, 0x0

    .line 939
    invoke-virtual {v5, v7}, LC3/I;->g(I)I

    .line 940
    .line 941
    .line 942
    move-result v6

    .line 943
    if-gt v6, v13, :cond_25

    .line 944
    .line 945
    const/4 v11, 0x7

    .line 946
    if-gt v6, v11, :cond_22

    .line 947
    .line 948
    goto/16 :goto_13

    .line 949
    .line 950
    :cond_22
    const/16 v12, 0xf

    .line 951
    .line 952
    if-gt v6, v12, :cond_23

    .line 953
    .line 954
    invoke-virtual {v5, v7}, LC3/I;->o(I)V

    .line 955
    .line 956
    .line 957
    goto/16 :goto_13

    .line 958
    .line 959
    :cond_23
    if-gt v6, v14, :cond_24

    .line 960
    .line 961
    invoke-virtual {v5, v4}, LC3/I;->o(I)V

    .line 962
    .line 963
    .line 964
    goto/16 :goto_13

    .line 965
    .line 966
    :cond_24
    if-gt v6, v13, :cond_30

    .line 967
    .line 968
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    .line 969
    .line 970
    .line 971
    goto/16 :goto_13

    .line 972
    .line 973
    :cond_25
    const/4 v11, 0x7

    .line 974
    const/16 v1, 0xa0

    .line 975
    .line 976
    if-gt v6, v15, :cond_31

    .line 977
    .line 978
    const/16 v4, 0x20

    .line 979
    .line 980
    if-eq v6, v4, :cond_2f

    .line 981
    .line 982
    const/16 v2, 0x21

    .line 983
    .line 984
    if-eq v6, v2, :cond_2e

    .line 985
    .line 986
    const/16 v1, 0x25

    .line 987
    .line 988
    if-eq v6, v1, :cond_2d

    .line 989
    .line 990
    const/16 v1, 0x2a

    .line 991
    .line 992
    if-eq v6, v1, :cond_2c

    .line 993
    .line 994
    const/16 v1, 0x2c

    .line 995
    .line 996
    if-eq v6, v1, :cond_2b

    .line 997
    .line 998
    const/16 v1, 0x3f

    .line 999
    .line 1000
    if-eq v6, v1, :cond_2a

    .line 1001
    .line 1002
    const/16 v1, 0x39

    .line 1003
    .line 1004
    if-eq v6, v1, :cond_29

    .line 1005
    .line 1006
    const/16 v1, 0x3a

    .line 1007
    .line 1008
    if-eq v6, v1, :cond_28

    .line 1009
    .line 1010
    const/16 v1, 0x3c

    .line 1011
    .line 1012
    if-eq v6, v1, :cond_27

    .line 1013
    .line 1014
    const/16 v1, 0x3d

    .line 1015
    .line 1016
    if-eq v6, v1, :cond_26

    .line 1017
    .line 1018
    packed-switch v6, :pswitch_data_2

    .line 1019
    .line 1020
    .line 1021
    packed-switch v6, :pswitch_data_3

    .line 1022
    .line 1023
    .line 1024
    const-string v1, "Invalid G2 character: "

    .line 1025
    .line 1026
    invoke-static {v6, v1}, LA3/f;->f(ILjava/lang/String;)V

    .line 1027
    .line 1028
    .line 1029
    goto/16 :goto_12

    .line 1030
    .line 1031
    :pswitch_12
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1032
    .line 1033
    const/16 v2, 0x250c

    .line 1034
    .line 1035
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1036
    .line 1037
    .line 1038
    goto/16 :goto_12

    .line 1039
    .line 1040
    :pswitch_13
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1041
    .line 1042
    const/16 v2, 0x2518

    .line 1043
    .line 1044
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1045
    .line 1046
    .line 1047
    goto/16 :goto_12

    .line 1048
    .line 1049
    :pswitch_14
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1050
    .line 1051
    const/16 v2, 0x2500

    .line 1052
    .line 1053
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1054
    .line 1055
    .line 1056
    goto/16 :goto_12

    .line 1057
    .line 1058
    :pswitch_15
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1059
    .line 1060
    const/16 v2, 0x2514

    .line 1061
    .line 1062
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1063
    .line 1064
    .line 1065
    goto/16 :goto_12

    .line 1066
    .line 1067
    :pswitch_16
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1068
    .line 1069
    const/16 v2, 0x2510

    .line 1070
    .line 1071
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1072
    .line 1073
    .line 1074
    goto/16 :goto_12

    .line 1075
    .line 1076
    :pswitch_17
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1077
    .line 1078
    const/16 v2, 0x2502

    .line 1079
    .line 1080
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1081
    .line 1082
    .line 1083
    goto/16 :goto_12

    .line 1084
    .line 1085
    :pswitch_18
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1086
    .line 1087
    const/16 v2, 0x215e

    .line 1088
    .line 1089
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1090
    .line 1091
    .line 1092
    goto/16 :goto_12

    .line 1093
    .line 1094
    :pswitch_19
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1095
    .line 1096
    const/16 v2, 0x215d

    .line 1097
    .line 1098
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1099
    .line 1100
    .line 1101
    goto/16 :goto_12

    .line 1102
    .line 1103
    :pswitch_1a
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1104
    .line 1105
    const/16 v2, 0x215c

    .line 1106
    .line 1107
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1108
    .line 1109
    .line 1110
    goto/16 :goto_12

    .line 1111
    .line 1112
    :pswitch_1b
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1113
    .line 1114
    const/16 v2, 0x215b

    .line 1115
    .line 1116
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1117
    .line 1118
    .line 1119
    goto/16 :goto_12

    .line 1120
    .line 1121
    :pswitch_1c
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1122
    .line 1123
    const/16 v2, 0x2022

    .line 1124
    .line 1125
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1126
    .line 1127
    .line 1128
    goto/16 :goto_12

    .line 1129
    .line 1130
    :pswitch_1d
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1131
    .line 1132
    const/16 v2, 0x201d

    .line 1133
    .line 1134
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1135
    .line 1136
    .line 1137
    goto/16 :goto_12

    .line 1138
    .line 1139
    :pswitch_1e
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1140
    .line 1141
    const/16 v2, 0x201c

    .line 1142
    .line 1143
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1144
    .line 1145
    .line 1146
    goto/16 :goto_12

    .line 1147
    .line 1148
    :pswitch_1f
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1149
    .line 1150
    const/16 v2, 0x2019

    .line 1151
    .line 1152
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1153
    .line 1154
    .line 1155
    goto :goto_12

    .line 1156
    :pswitch_20
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1157
    .line 1158
    const/16 v2, 0x2018

    .line 1159
    .line 1160
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1161
    .line 1162
    .line 1163
    goto :goto_12

    .line 1164
    :pswitch_21
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1165
    .line 1166
    const/16 v2, 0x2588

    .line 1167
    .line 1168
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1169
    .line 1170
    .line 1171
    goto :goto_12

    .line 1172
    :cond_26
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1173
    .line 1174
    const/16 v2, 0x2120

    .line 1175
    .line 1176
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1177
    .line 1178
    .line 1179
    goto :goto_12

    .line 1180
    :cond_27
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1181
    .line 1182
    const/16 v2, 0x153

    .line 1183
    .line 1184
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1185
    .line 1186
    .line 1187
    goto :goto_12

    .line 1188
    :cond_28
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1189
    .line 1190
    const/16 v2, 0x161

    .line 1191
    .line 1192
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1193
    .line 1194
    .line 1195
    goto :goto_12

    .line 1196
    :cond_29
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1197
    .line 1198
    const/16 v2, 0x2122

    .line 1199
    .line 1200
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1201
    .line 1202
    .line 1203
    goto :goto_12

    .line 1204
    :cond_2a
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1205
    .line 1206
    const/16 v2, 0x178

    .line 1207
    .line 1208
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1209
    .line 1210
    .line 1211
    goto :goto_12

    .line 1212
    :cond_2b
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1213
    .line 1214
    const/16 v2, 0x152

    .line 1215
    .line 1216
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1217
    .line 1218
    .line 1219
    goto :goto_12

    .line 1220
    :cond_2c
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1221
    .line 1222
    const/16 v2, 0x160

    .line 1223
    .line 1224
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1225
    .line 1226
    .line 1227
    goto :goto_12

    .line 1228
    :cond_2d
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1229
    .line 1230
    const/16 v2, 0x2026

    .line 1231
    .line 1232
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1233
    .line 1234
    .line 1235
    goto :goto_12

    .line 1236
    :cond_2e
    iget-object v2, v0, Lx4/b;->m:Lx4/b$b;

    .line 1237
    .line 1238
    invoke-virtual {v2, v1}, Lx4/b$b;->a(C)V

    .line 1239
    .line 1240
    .line 1241
    goto :goto_12

    .line 1242
    :cond_2f
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1243
    .line 1244
    const/16 v4, 0x20

    .line 1245
    .line 1246
    invoke-virtual {v1, v4}, Lx4/b$b;->a(C)V

    .line 1247
    .line 1248
    .line 1249
    :goto_12
    move v2, v9

    .line 1250
    :cond_30
    :goto_13
    const/4 v4, 0x2

    .line 1251
    goto/16 :goto_5

    .line 1252
    .line 1253
    :cond_31
    const/16 v4, 0x20

    .line 1254
    .line 1255
    if-gt v6, v12, :cond_34

    .line 1256
    .line 1257
    const/16 v1, 0x87

    .line 1258
    .line 1259
    if-gt v6, v1, :cond_32

    .line 1260
    .line 1261
    invoke-virtual {v5, v4}, LC3/I;->o(I)V

    .line 1262
    .line 1263
    .line 1264
    goto :goto_13

    .line 1265
    :cond_32
    const/16 v1, 0x8f

    .line 1266
    .line 1267
    if-gt v6, v1, :cond_33

    .line 1268
    .line 1269
    const/16 v1, 0x28

    .line 1270
    .line 1271
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    .line 1272
    .line 1273
    .line 1274
    goto :goto_13

    .line 1275
    :cond_33
    if-gt v6, v12, :cond_30

    .line 1276
    .line 1277
    const/4 v4, 0x2

    .line 1278
    invoke-virtual {v5, v4}, LC3/I;->o(I)V

    .line 1279
    .line 1280
    .line 1281
    const/4 v12, 0x6

    .line 1282
    invoke-virtual {v5, v12}, LC3/I;->g(I)I

    .line 1283
    .line 1284
    .line 1285
    move-result v1

    .line 1286
    mul-int/2addr v1, v7

    .line 1287
    invoke-virtual {v5, v1}, LC3/I;->o(I)V

    .line 1288
    .line 1289
    .line 1290
    goto :goto_15

    .line 1291
    :cond_34
    const/4 v4, 0x2

    .line 1292
    const/16 v7, 0xff

    .line 1293
    .line 1294
    const/4 v12, 0x6

    .line 1295
    if-gt v6, v7, :cond_36

    .line 1296
    .line 1297
    if-ne v6, v1, :cond_35

    .line 1298
    .line 1299
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1300
    .line 1301
    const/16 v2, 0x33c4

    .line 1302
    .line 1303
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1304
    .line 1305
    .line 1306
    goto :goto_14

    .line 1307
    :cond_35
    const-string v1, "Invalid G3 character: "

    .line 1308
    .line 1309
    invoke-static {v6, v1}, LA3/f;->f(ILjava/lang/String;)V

    .line 1310
    .line 1311
    .line 1312
    iget-object v1, v0, Lx4/b;->m:Lx4/b$b;

    .line 1313
    .line 1314
    const/16 v2, 0x5f

    .line 1315
    .line 1316
    invoke-virtual {v1, v2}, Lx4/b$b;->a(C)V

    .line 1317
    .line 1318
    .line 1319
    :goto_14
    move v2, v9

    .line 1320
    goto :goto_15

    .line 1321
    :cond_36
    const-string v1, "Invalid extended command: "

    .line 1322
    .line 1323
    invoke-static {v6, v1}, LA3/f;->f(ILjava/lang/String;)V

    .line 1324
    .line 1325
    .line 1326
    :goto_15
    move v6, v3

    .line 1327
    move v3, v4

    .line 1328
    move v4, v9

    .line 1329
    move v10, v11

    .line 1330
    move v9, v12

    .line 1331
    goto/16 :goto_1

    .line 1332
    .line 1333
    :cond_37
    move v9, v4

    .line 1334
    goto/16 :goto_0

    .line 1335
    .line 1336
    :cond_38
    :goto_16
    if-eqz v2, :cond_39

    .line 1337
    .line 1338
    invoke-virtual {v0}, Lx4/b;->h()Ljava/util/List;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v1

    .line 1342
    iput-object v1, v0, Lx4/b;->n:Ljava/util/List;

    .line 1343
    .line 1344
    :cond_39
    const/4 v1, 0x0

    .line 1345
    iput-object v1, v0, Lx4/b;->p:Lx4/b$c;

    .line 1346
    .line 1347
    return-void

    .line 1348
    nop

    .line 1349
    :pswitch_data_0
    .packed-switch 0xc
        :pswitch_1
        :pswitch_0
        :pswitch_2
    .end packed-switch

    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    :pswitch_data_1
    .packed-switch 0x80
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_4
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch

    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    :pswitch_data_2
    .packed-switch 0x30
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
    .end packed-switch

    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    :pswitch_data_3
    .packed-switch 0x76
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
    .end packed-switch
.end method

.method public final h()Ljava/util/List;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LB3/a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    const/16 v3, 0x8

    .line 9
    .line 10
    if-ge v2, v3, :cond_f

    .line 11
    .line 12
    move-object/from16 v3, p0

    .line 13
    .line 14
    iget-object v4, v3, Lx4/b;->l:[Lx4/b$b;

    .line 15
    .line 16
    aget-object v5, v4, v2

    .line 17
    .line 18
    iget-boolean v6, v5, Lx4/b$b;->c:Z

    .line 19
    .line 20
    if-eqz v6, :cond_e

    .line 21
    .line 22
    iget-object v6, v5, Lx4/b$b;->a:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    if-eqz v6, :cond_0

    .line 29
    .line 30
    iget-object v5, v5, Lx4/b$b;->b:Landroid/text/SpannableStringBuilder;

    .line 31
    .line 32
    invoke-virtual {v5}, Landroid/text/SpannableStringBuilder;->length()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-nez v5, :cond_0

    .line 37
    .line 38
    goto/16 :goto_b

    .line 39
    .line 40
    :cond_0
    aget-object v4, v4, v2

    .line 41
    .line 42
    iget-boolean v5, v4, Lx4/b$b;->d:Z

    .line 43
    .line 44
    if-eqz v5, :cond_e

    .line 45
    .line 46
    iget-boolean v5, v4, Lx4/b$b;->c:Z

    .line 47
    .line 48
    if-eqz v5, :cond_d

    .line 49
    .line 50
    iget-object v5, v4, Lx4/b$b;->a:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_1

    .line 57
    .line 58
    iget-object v6, v4, Lx4/b$b;->b:Landroid/text/SpannableStringBuilder;

    .line 59
    .line 60
    invoke-virtual {v6}, Landroid/text/SpannableStringBuilder;->length()I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-nez v6, :cond_1

    .line 65
    .line 66
    goto/16 :goto_9

    .line 67
    .line 68
    :cond_1
    new-instance v8, Landroid/text/SpannableStringBuilder;

    .line 69
    .line 70
    invoke-direct {v8}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    move v6, v1

    .line 74
    :goto_1
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-ge v6, v7, :cond_2

    .line 79
    .line 80
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    check-cast v7, Ljava/lang/CharSequence;

    .line 85
    .line 86
    invoke-virtual {v8, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 87
    .line 88
    .line 89
    const/16 v7, 0xa

    .line 90
    .line 91
    invoke-virtual {v8, v7}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 92
    .line 93
    .line 94
    add-int/lit8 v6, v6, 0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-virtual {v4}, Lx4/b$b;->b()Landroid/text/SpannableString;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v8, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 102
    .line 103
    .line 104
    iget v5, v4, Lx4/b$b;->k:I

    .line 105
    .line 106
    const/4 v6, 0x1

    .line 107
    const/4 v7, 0x2

    .line 108
    if-eqz v5, :cond_6

    .line 109
    .line 110
    if-eq v5, v6, :cond_5

    .line 111
    .line 112
    if-eq v5, v7, :cond_4

    .line 113
    .line 114
    const/4 v9, 0x3

    .line 115
    if-ne v5, v9, :cond_3

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 119
    .line 120
    new-instance v1, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    const-string v2, "Unexpected justification value: "

    .line 123
    .line 124
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget v2, v4, Lx4/b$b;->k:I

    .line 128
    .line 129
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw v0

    .line 140
    :cond_4
    sget-object v5, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 141
    .line 142
    :goto_2
    move-object v9, v5

    .line 143
    goto :goto_4

    .line 144
    :cond_5
    sget-object v5, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_6
    :goto_3
    sget-object v5, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :goto_4
    iget-boolean v5, v4, Lx4/b$b;->f:Z

    .line 151
    .line 152
    if-eqz v5, :cond_7

    .line 153
    .line 154
    iget v5, v4, Lx4/b$b;->h:I

    .line 155
    .line 156
    int-to-float v5, v5

    .line 157
    const/high16 v10, 0x42c60000    # 99.0f

    .line 158
    .line 159
    div-float/2addr v5, v10

    .line 160
    iget v11, v4, Lx4/b$b;->g:I

    .line 161
    .line 162
    int-to-float v11, v11

    .line 163
    div-float/2addr v11, v10

    .line 164
    goto :goto_5

    .line 165
    :cond_7
    iget v5, v4, Lx4/b$b;->h:I

    .line 166
    .line 167
    int-to-float v5, v5

    .line 168
    const/high16 v10, 0x43510000    # 209.0f

    .line 169
    .line 170
    div-float/2addr v5, v10

    .line 171
    iget v10, v4, Lx4/b$b;->g:I

    .line 172
    .line 173
    int-to-float v10, v10

    .line 174
    const/high16 v11, 0x42940000    # 74.0f

    .line 175
    .line 176
    div-float v11, v10, v11

    .line 177
    .line 178
    :goto_5
    const v10, 0x3f666666    # 0.9f

    .line 179
    .line 180
    .line 181
    mul-float/2addr v5, v10

    .line 182
    const v12, 0x3d4ccccd    # 0.05f

    .line 183
    .line 184
    .line 185
    add-float/2addr v5, v12

    .line 186
    mul-float/2addr v11, v10

    .line 187
    add-float v10, v11, v12

    .line 188
    .line 189
    iget v11, v4, Lx4/b$b;->i:I

    .line 190
    .line 191
    div-int/lit8 v12, v11, 0x3

    .line 192
    .line 193
    if-nez v12, :cond_8

    .line 194
    .line 195
    move v12, v11

    .line 196
    move v11, v1

    .line 197
    goto :goto_6

    .line 198
    :cond_8
    if-ne v12, v6, :cond_9

    .line 199
    .line 200
    move v12, v11

    .line 201
    move v11, v6

    .line 202
    goto :goto_6

    .line 203
    :cond_9
    move v12, v11

    .line 204
    move v11, v7

    .line 205
    :goto_6
    rem-int/lit8 v12, v12, 0x3

    .line 206
    .line 207
    if-nez v12, :cond_a

    .line 208
    .line 209
    move v13, v1

    .line 210
    goto :goto_7

    .line 211
    :cond_a
    if-ne v12, v6, :cond_b

    .line 212
    .line 213
    move v13, v6

    .line 214
    goto :goto_7

    .line 215
    :cond_b
    move v13, v7

    .line 216
    :goto_7
    iget v15, v4, Lx4/b$b;->n:I

    .line 217
    .line 218
    sget v7, Lx4/b$b;->w:I

    .line 219
    .line 220
    if-eq v15, v7, :cond_c

    .line 221
    .line 222
    move v14, v6

    .line 223
    goto :goto_8

    .line 224
    :cond_c
    move v14, v1

    .line 225
    :goto_8
    new-instance v7, Lx4/b$a;

    .line 226
    .line 227
    iget v4, v4, Lx4/b$b;->e:I

    .line 228
    .line 229
    move/from16 v16, v4

    .line 230
    .line 231
    move v12, v5

    .line 232
    invoke-direct/range {v7 .. v16}, Lx4/b$a;-><init>(Landroid/text/SpannableStringBuilder;Landroid/text/Layout$Alignment;FIFIZII)V

    .line 233
    .line 234
    .line 235
    goto :goto_a

    .line 236
    :cond_d
    :goto_9
    const/4 v7, 0x0

    .line 237
    :goto_a
    if-eqz v7, :cond_e

    .line 238
    .line 239
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    :cond_e
    :goto_b
    add-int/lit8 v2, v2, 0x1

    .line 243
    .line 244
    goto/16 :goto_0

    .line 245
    .line 246
    :cond_f
    sget-object v2, Lx4/b$a;->c:LU3/m;

    .line 247
    .line 248
    invoke-static {v0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 249
    .line 250
    .line 251
    new-instance v2, Ljava/util/ArrayList;

    .line 252
    .line 253
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 258
    .line 259
    .line 260
    :goto_c
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    if-ge v1, v3, :cond_10

    .line 265
    .line 266
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    check-cast v3, Lx4/b$a;

    .line 271
    .line 272
    iget-object v3, v3, Lx4/b$a;->a:LB3/a;

    .line 273
    .line 274
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    add-int/lit8 v1, v1, 0x1

    .line 278
    .line 279
    goto :goto_c

    .line 280
    :cond_10
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    return-object v0
.end method

.method public final i()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0x8

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lx4/b;->l:[Lx4/b$b;

    .line 7
    .line 8
    aget-object v1, v1, v0

    .line 9
    .line 10
    invoke-virtual {v1}, Lx4/b$b;->d()V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.class public Lqb/l;
.super Lpb/a;
.source "SourceFile"

# interfaces
.implements Llb/j;


# static fields
.field public static final bb:I = 0x1

.field public static final cb:I = 0x2

.field public static final db:I = 0x3


# instance fields
.field public R4:B

.field public R8:I

.field public Sa:I

.field public Ta:J

.field public Ua:J

.field public Va:J

.field public Wa:J

.field public Xa:J

.field public Ya:J

.field public Za:Z

.field public ab:Z

.field public ba:I

.field public h5:I

.field public h6:I


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lpb/a;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F0([BI)I
    .locals 2

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    aget-byte v1, p1, p2

    .line 4
    .line 5
    iput-byte v1, p0, Lqb/l;->R4:B

    .line 6
    .line 7
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lqb/l;->h5:I

    .line 12
    .line 13
    add-int/lit8 v0, p2, 0x3

    .line 14
    .line 15
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lqb/l;->h6:I

    .line 20
    .line 21
    add-int/lit8 v0, p2, 0x7

    .line 22
    .line 23
    invoke-static {p1, v0}, LFb/a;->d([BI)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    iput-wide v0, p0, Lqb/l;->Ta:J

    .line 28
    .line 29
    add-int/lit8 v0, p2, 0xf

    .line 30
    .line 31
    invoke-static {p1, v0}, LFb/a;->d([BI)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    iput-wide v0, p0, Lqb/l;->Ua:J

    .line 36
    .line 37
    add-int/lit8 v0, p2, 0x17

    .line 38
    .line 39
    invoke-static {p1, v0}, LFb/a;->d([BI)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    iput-wide v0, p0, Lqb/l;->Va:J

    .line 44
    .line 45
    add-int/lit8 v0, p2, 0x1f

    .line 46
    .line 47
    invoke-static {p1, v0}, LFb/a;->d([BI)J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    iput-wide v0, p0, Lqb/l;->Wa:J

    .line 52
    .line 53
    add-int/lit8 v0, p2, 0x27

    .line 54
    .line 55
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput v0, p0, Lqb/l;->R8:I

    .line 60
    .line 61
    add-int/lit8 v0, p2, 0x2b

    .line 62
    .line 63
    invoke-static {p1, v0}, LFb/a;->c([BI)J

    .line 64
    .line 65
    .line 66
    move-result-wide v0

    .line 67
    iput-wide v0, p0, Lqb/l;->Xa:J

    .line 68
    .line 69
    add-int/lit8 v0, p2, 0x33

    .line 70
    .line 71
    invoke-static {p1, v0}, LFb/a;->c([BI)J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    iput-wide v0, p0, Lqb/l;->Ya:J

    .line 76
    .line 77
    add-int/lit8 v0, p2, 0x3b

    .line 78
    .line 79
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput v0, p0, Lqb/l;->ba:I

    .line 84
    .line 85
    add-int/lit8 v0, p2, 0x3d

    .line 86
    .line 87
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    iput v0, p0, Lqb/l;->Sa:I

    .line 92
    .line 93
    add-int/lit8 v0, p2, 0x3f

    .line 94
    .line 95
    add-int/lit8 v1, p2, 0x40

    .line 96
    .line 97
    aget-byte p1, p1, v0

    .line 98
    .line 99
    and-int/lit16 p1, p1, 0xff

    .line 100
    .line 101
    if-lez p1, :cond_0

    .line 102
    .line 103
    const/4 p1, 0x1

    .line 104
    goto :goto_0

    .line 105
    :cond_0
    const/4 p1, 0x0

    .line 106
    :goto_0
    iput-boolean p1, p0, Lqb/l;->Za:Z

    .line 107
    .line 108
    sub-int/2addr v1, p2

    .line 109
    return v1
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

.method public final d1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lqb/l;->Xa:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/l;->h6:I

    .line 2
    .line 3
    return v0
.end method

.method public f()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lqb/l;->f1()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final f1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lqb/l;->Ta:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final g1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/l;->Sa:I

    .line 2
    .line 3
    return v0
.end method

.method public getAttributes()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lqb/l;->i1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getSize()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lqb/l;->h1()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final h1()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lqb/l;->Ya:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final i()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lqb/l;->Va:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final i1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/l;->R8:I

    .line 2
    .line 3
    return v0
.end method

.method public final j1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/l;->h5:I

    .line 2
    .line 3
    return v0
.end method

.method public final k1()I
    .locals 1

    .line 1
    iget v0, p0, Lqb/l;->ba:I

    .line 2
    .line 3
    return v0
.end method

.method public final l1()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lqb/l;->R4:B

    .line 2
    .line 3
    return v0
.end method

.method public final m1()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lqb/l;->ab:Z

    .line 2
    .line 3
    return v0
.end method

.method public final n1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lqb/l;->ab:Z

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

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
    const-string v2, "SmbComNTCreateAndXResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lpb/a;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",oplockLevel="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-byte v2, p0, Lqb/l;->R4:B

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",fid="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, Lqb/l;->h5:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",createAction=0x"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget v2, p0, Lqb/l;->h6:I

    .line 46
    .line 47
    const/4 v3, 0x4

    .line 48
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, ",creationTime="

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    new-instance v2, Ljava/util/Date;

    .line 61
    .line 62
    iget-wide v4, p0, Lqb/l;->Ta:J

    .line 63
    .line 64
    invoke-direct {v2, v4, v5}, Ljava/util/Date;-><init>(J)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, ",lastAccessTime="

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    new-instance v2, Ljava/util/Date;

    .line 76
    .line 77
    iget-wide v4, p0, Lqb/l;->Ua:J

    .line 78
    .line 79
    invoke-direct {v2, v4, v5}, Ljava/util/Date;-><init>(J)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v2, ",lastWriteTime="

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    new-instance v2, Ljava/util/Date;

    .line 91
    .line 92
    iget-wide v4, p0, Lqb/l;->Va:J

    .line 93
    .line 94
    invoke-direct {v2, v4, v5}, Ljava/util/Date;-><init>(J)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v2, ",changeTime="

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    new-instance v2, Ljava/util/Date;

    .line 106
    .line 107
    iget-wide v4, p0, Lqb/l;->Wa:J

    .line 108
    .line 109
    invoke-direct {v2, v4, v5}, Ljava/util/Date;-><init>(J)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v2, ",extFileAttributes=0x"

    .line 116
    .line 117
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget v2, p0, Lqb/l;->R8:I

    .line 121
    .line 122
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v2, ",allocationSize="

    .line 130
    .line 131
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    iget-wide v2, p0, Lqb/l;->Xa:J

    .line 135
    .line 136
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v2, ",endOfFile="

    .line 140
    .line 141
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    iget-wide v2, p0, Lqb/l;->Ya:J

    .line 145
    .line 146
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v2, ",fileType="

    .line 150
    .line 151
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    iget v2, p0, Lqb/l;->ba:I

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    const-string v2, ",deviceState="

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    iget v2, p0, Lqb/l;->Sa:I

    .line 165
    .line 166
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v2, ",directory="

    .line 170
    .line 171
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    iget-boolean v2, p0, Lqb/l;->Za:Z

    .line 175
    .line 176
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    const-string v2, "]"

    .line 180
    .line 181
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    return-object v0
.end method

.method public final v()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lqb/l;->Ua:J

    .line 2
    .line 3
    return-wide v0
.end method

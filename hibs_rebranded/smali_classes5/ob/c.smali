.class public Lob/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLb/k;
.implements Ldb/k;


# instance fields
.field public a:I

.field public b:I

.field public c:J

.field public d:J

.field public e:J

.field public f:J

.field public g:J

.field public h:J

.field public i:I

.field public j:I

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public final m:Ldb/i;

.field public final n:Z


# direct methods
.method public constructor <init>(Ldb/i;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lob/c;->m:Ldb/i;

    .line 5
    .line 6
    iput-boolean p2, p0, Lob/c;->n:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public d()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lob/c;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lob/c;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public g([BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->b([BI)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    iput p3, p0, Lob/c;->a:I

    .line 6
    .line 7
    add-int/lit8 p3, p2, 0x4

    .line 8
    .line 9
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    iput p3, p0, Lob/c;->b:I

    .line 14
    .line 15
    add-int/lit8 p3, p2, 0x8

    .line 16
    .line 17
    invoke-static {p1, p3}, LFb/a;->d([BI)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iput-wide v0, p0, Lob/c;->c:J

    .line 22
    .line 23
    add-int/lit8 p3, p2, 0x10

    .line 24
    .line 25
    invoke-static {p1, p3}, LFb/a;->d([BI)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    iput-wide v0, p0, Lob/c;->d:J

    .line 30
    .line 31
    add-int/lit8 p3, p2, 0x18

    .line 32
    .line 33
    invoke-static {p1, p3}, LFb/a;->d([BI)J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    iput-wide v0, p0, Lob/c;->e:J

    .line 38
    .line 39
    add-int/lit8 p3, p2, 0x20

    .line 40
    .line 41
    invoke-static {p1, p3}, LFb/a;->d([BI)J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    iput-wide v0, p0, Lob/c;->f:J

    .line 46
    .line 47
    add-int/lit8 p3, p2, 0x28

    .line 48
    .line 49
    invoke-static {p1, p3}, LFb/a;->c([BI)J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    iput-wide v0, p0, Lob/c;->g:J

    .line 54
    .line 55
    add-int/lit8 p3, p2, 0x30

    .line 56
    .line 57
    invoke-static {p1, p3}, LFb/a;->c([BI)J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    iput-wide v0, p0, Lob/c;->h:J

    .line 62
    .line 63
    add-int/lit8 p3, p2, 0x38

    .line 64
    .line 65
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 66
    .line 67
    .line 68
    move-result p3

    .line 69
    iput p3, p0, Lob/c;->i:I

    .line 70
    .line 71
    add-int/lit8 p3, p2, 0x3c

    .line 72
    .line 73
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 74
    .line 75
    .line 76
    move-result p3

    .line 77
    add-int/lit8 v0, p2, 0x40

    .line 78
    .line 79
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput v0, p0, Lob/c;->j:I

    .line 84
    .line 85
    add-int/lit8 v0, p2, 0x44

    .line 86
    .line 87
    aget-byte v0, p1, v0

    .line 88
    .line 89
    and-int/lit16 v0, v0, 0xff

    .line 90
    .line 91
    add-int/lit8 v1, p2, 0x46

    .line 92
    .line 93
    invoke-static {p1, v1, v0}, LNb/f;->d([BII)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iput-object v0, p0, Lob/c;->k:Ljava/lang/String;

    .line 98
    .line 99
    add-int/lit8 v0, p2, 0x5e

    .line 100
    .line 101
    iget-boolean v1, p0, Lob/c;->n:Z

    .line 102
    .line 103
    if-eqz v1, :cond_1

    .line 104
    .line 105
    if-lez p3, :cond_0

    .line 106
    .line 107
    add-int v1, v0, p3

    .line 108
    .line 109
    add-int/lit8 v2, v1, -0x1

    .line 110
    .line 111
    aget-byte v2, p1, v2

    .line 112
    .line 113
    if-nez v2, :cond_0

    .line 114
    .line 115
    add-int/lit8 v1, v1, -0x2

    .line 116
    .line 117
    aget-byte v1, p1, v1

    .line 118
    .line 119
    if-nez v1, :cond_0

    .line 120
    .line 121
    add-int/lit8 p3, p3, -0x2

    .line 122
    .line 123
    :cond_0
    invoke-static {p1, v0, p3}, LNb/f;->d([BII)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    goto :goto_0

    .line 128
    :cond_1
    if-lez p3, :cond_2

    .line 129
    .line 130
    add-int v1, v0, p3

    .line 131
    .line 132
    add-int/lit8 v1, v1, -0x1

    .line 133
    .line 134
    aget-byte v1, p1, v1

    .line 135
    .line 136
    if-nez v1, :cond_2

    .line 137
    .line 138
    add-int/lit8 p3, p3, -0x1

    .line 139
    .line 140
    :cond_2
    iget-object v1, p0, Lob/c;->m:Ldb/i;

    .line 141
    .line 142
    invoke-static {p1, v0, p3, v1}, LNb/f;->c([BIILdb/i;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    :goto_0
    iput-object p1, p0, Lob/c;->l:Ljava/lang/String;

    .line 147
    .line 148
    add-int/2addr v0, p3

    .line 149
    sub-int/2addr p2, v0

    .line 150
    return p2
.end method

.method public getAttributes()I
    .locals 1

    .line 1
    iget v0, p0, Lob/c;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lob/c;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lob/c;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public l()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lob/c;->e:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public length()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lob/c;->g:J

    .line 2
    .line 3
    return-wide v0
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
    const-string v2, "SmbFindFileBothDirectoryInfo[nextEntryOffset="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget v2, p0, Lob/c;->a:I

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, ",fileIndex="

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget v2, p0, Lob/c;->b:I

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, ",creationTime="

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    new-instance v2, Ljava/util/Date;

    .line 34
    .line 35
    iget-wide v3, p0, Lob/c;->c:J

    .line 36
    .line 37
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v2, ",lastAccessTime="

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    new-instance v2, Ljava/util/Date;

    .line 49
    .line 50
    iget-wide v3, p0, Lob/c;->d:J

    .line 51
    .line 52
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, ",lastWriteTime="

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    new-instance v2, Ljava/util/Date;

    .line 64
    .line 65
    iget-wide v3, p0, Lob/c;->e:J

    .line 66
    .line 67
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v2, ",changeTime="

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    new-instance v2, Ljava/util/Date;

    .line 79
    .line 80
    iget-wide v3, p0, Lob/c;->f:J

    .line 81
    .line 82
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v2, ",endOfFile="

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-wide v2, p0, Lob/c;->g:J

    .line 94
    .line 95
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v2, ",allocationSize="

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget-wide v2, p0, Lob/c;->h:J

    .line 104
    .line 105
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v2, ",extFileAttributes="

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget v2, p0, Lob/c;->i:I

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v2, ",eaSize="

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    iget v2, p0, Lob/c;->j:I

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v2, ",shortName="

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    iget-object v2, p0, Lob/c;->k:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v2, ",filename="

    .line 139
    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    iget-object v2, p0, Lob/c;->l:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v2, "]"

    .line 149
    .line 150
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    return-object v0
.end method

.method public w()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lob/c;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public x()I
    .locals 1

    .line 1
    iget v0, p0, Lob/c;->b:I

    .line 2
    .line 3
    return v0
.end method

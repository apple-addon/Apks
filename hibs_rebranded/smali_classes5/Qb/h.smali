.class public LQb/h;
.super LQb/f;
.source "SourceFile"


# instance fields
.field public p:LXb/o0;

.field public q:LXb/l0;

.field public r:LXb/m0;

.field public s:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LXb/v;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;,
            Ljava/net/MalformedURLException;,
            LQb/e;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LQb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LQb/h;->q:LXb/l0;

    .line 6
    .line 7
    iput-object v0, p0, LQb/h;->r:LXb/m0;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LQb/h;->s:Z

    .line 11
    .line 12
    invoke-static {p1}, LQb/f;->h(Ljava/lang/String;)LQb/b;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LQb/f;->j:LQb/b;

    .line 17
    .line 18
    new-instance p1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v1, "smb://"

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, LQb/f;->j:LQb/b;

    .line 29
    .line 30
    iget-object v1, v1, LQb/b;->b:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, "/IPC$/"

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, LQb/f;->j:LQb/b;

    .line 41
    .line 42
    iget-object v1, v1, LQb/b;->c:Ljava/lang/String;

    .line 43
    .line 44
    const/4 v2, 0x6

    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object v1, p0, LQb/f;->j:LQb/b;

    .line 57
    .line 58
    const-string v2, "server"

    .line 59
    .line 60
    invoke-virtual {v1, v2}, LQb/b;->b(Ljava/lang/String;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Ljava/lang/String;

    .line 65
    .line 66
    const-string v2, ""

    .line 67
    .line 68
    if-eqz v1, :cond_0

    .line 69
    .line 70
    new-instance v3, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v2, "&server="

    .line 79
    .line 80
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    :cond_0
    iget-object v3, p0, LQb/f;->j:LQb/b;

    .line 91
    .line 92
    const-string v4, "address"

    .line 93
    .line 94
    invoke-virtual {v3, v4}, LQb/b;->b(Ljava/lang/String;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    check-cast v3, Ljava/lang/String;

    .line 99
    .line 100
    if-eqz v1, :cond_1

    .line 101
    .line 102
    new-instance v1, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v2, "&address="

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-lez v1, :cond_2

    .line 127
    .line 128
    new-instance v1, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string p1, "?"

    .line 137
    .line 138
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    :cond_2
    new-instance v0, LXb/o0;

    .line 153
    .line 154
    const v1, 0x19f0603

    .line 155
    .line 156
    .line 157
    invoke-direct {v0, p1, v1, p2}, LXb/o0;-><init>(Ljava/lang/String;ILXb/v;)V

    .line 158
    .line 159
    .line 160
    iput-object v0, p0, LQb/h;->p:LXb/o0;

    .line 161
    .line 162
    return-void
.end method


# virtual methods
.method public b()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LQb/f;->m:I

    .line 3
    .line 4
    iget-object v0, p0, LQb/h;->r:LXb/m0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LXb/m0;->close()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public c([BZ)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    iget v1, p0, LQb/f;->l:I

    .line 3
    .line 4
    if-lt v0, v1, :cond_6

    .line 5
    .line 6
    iget-boolean v0, p0, LQb/h;->s:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget-object p2, p0, LQb/h;->q:LXb/l0;

    .line 14
    .line 15
    const/16 v0, 0x400

    .line 16
    .line 17
    invoke-virtual {p2, p1, v1, v0}, LXb/l0;->read([BII)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p2, p0, LQb/h;->q:LXb/l0;

    .line 23
    .line 24
    array-length v0, p1

    .line 25
    invoke-virtual {p2, p1, v1, v0}, LXb/l0;->c([BII)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    :goto_0
    aget-byte v0, p1, v1

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eq v0, v2, :cond_2

    .line 34
    .line 35
    aget-byte v0, p1, v3

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p1, Ljava/io/IOException;

    .line 41
    .line 42
    const-string p2, "Unexpected DCERPC PDU header"

    .line 43
    .line 44
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p1

    .line 48
    :cond_2
    :goto_1
    const/4 v0, 0x3

    .line 49
    aget-byte v0, p1, v0

    .line 50
    .line 51
    const/4 v2, 0x2

    .line 52
    and-int/2addr v0, v2

    .line 53
    if-ne v0, v2, :cond_3

    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    :cond_3
    iput-boolean v1, p0, LQb/h;->s:Z

    .line 57
    .line 58
    const/16 v0, 0x8

    .line 59
    .line 60
    invoke-static {p1, v0}, LYb/c;->h([BI)S

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iget v1, p0, LQb/f;->l:I

    .line 65
    .line 66
    if-gt v0, v1, :cond_5

    .line 67
    .line 68
    :goto_2
    if-ge p2, v0, :cond_4

    .line 69
    .line 70
    iget-object v1, p0, LQb/h;->q:LXb/l0;

    .line 71
    .line 72
    sub-int v2, v0, p2

    .line 73
    .line 74
    invoke-virtual {v1, p1, p2, v2}, LXb/l0;->c([BII)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    add-int/2addr p2, v1

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    return-void

    .line 81
    :cond_5
    new-instance p1, Ljava/io/IOException;

    .line 82
    .line 83
    new-instance p2, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v1, "Unexpected fragment length: "

    .line 89
    .line 90
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw p1

    .line 104
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 105
    .line 106
    const-string p2, "buffer too small"

    .line 107
    .line 108
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p1
.end method

.method public d([BIIZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LQb/h;->r:LXb/m0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, LXb/m0;->isOpen()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 13
    .line 14
    const-string p2, "DCERPC pipe is no longer open"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    iget-object v0, p0, LQb/h;->q:LXb/l0;

    .line 21
    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, LQb/h;->p:LXb/o0;

    .line 25
    .line 26
    invoke-virtual {v0}, LXb/o0;->A0()Ljava/io/InputStream;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, LXb/l0;

    .line 31
    .line 32
    iput-object v0, p0, LQb/h;->q:LXb/l0;

    .line 33
    .line 34
    :cond_2
    iget-object v0, p0, LQb/h;->r:LXb/m0;

    .line 35
    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    iget-object v0, p0, LQb/h;->p:LXb/o0;

    .line 39
    .line 40
    invoke-virtual {v0}, LXb/o0;->B0()Ljava/io/OutputStream;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, LXb/m0;

    .line 45
    .line 46
    iput-object v0, p0, LQb/h;->r:LXb/m0;

    .line 47
    .line 48
    :cond_3
    if-eqz p4, :cond_4

    .line 49
    .line 50
    iget-object p4, p0, LQb/h;->r:LXb/m0;

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    invoke-virtual {p4, p1, p2, p3, v0}, LXb/m0;->e([BIII)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_4
    iget-object p4, p0, LQb/h;->r:LXb/m0;

    .line 58
    .line 59
    invoke-virtual {p4, p1, p2, p3}, LXb/m0;->write([BII)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

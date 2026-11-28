.class public Lk9/f;
.super Ljava/io/InputStream;
.source "SourceFile"


# static fields
.field public static final k:I = 0x40


# instance fields
.field public a:Lk9/g;

.field public b:Ljava/lang/String;

.field public c:I

.field public d:I

.field public e:I

.field public f:[B

.field public g:I

.field public h:I

.field public i:Z

.field public j:Lj9/e;


# direct methods
.method public constructor <init>(Lk9/g;Ljava/lang/String;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk9/f;->a:Lk9/g;

    .line 5
    .line 6
    iput-object p2, p0, Lk9/f;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lk9/f;->e:I

    .line 9
    .line 10
    iput-boolean p4, p0, Lk9/f;->i:Z

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    iput p2, p0, Lk9/f;->c:I

    .line 14
    .line 15
    invoke-virtual {p1}, Lk9/g;->r()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput p1, p0, Lk9/f;->d:I

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public declared-synchronized available()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lk9/f;->g:I

    .line 3
    .line 4
    iget v1, p0, Lk9/f;->h:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    sub-int/2addr v0, v1

    .line 7
    monitor-exit p0

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lk9/f;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, Lk9/f;->a:Lk9/g;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljavax/mail/Message;->getFolder()Ljavax/mail/Folder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Ljavax/mail/Folder;->getMode()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lk9/f;->a:Lk9/g;

    .line 22
    .line 23
    sget-object v2, Ljavax/mail/Flags$Flag;->SEEN:Ljavax/mail/Flags$Flag;

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Lk9/g;->isSet(Ljavax/mail/Flags$Flag;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lk9/f;->a:Lk9/g;

    .line 32
    .line 33
    invoke-virtual {v0, v2, v1}, Ljavax/mail/Message;->setFlag(Ljavax/mail/Flags$Flag;Z)V
    :try_end_0
    .catch Ljavax/mail/MessagingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    :catch_0
    :cond_1
    return-void
.end method

.method public final e()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lk9/f;->e:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    iget v2, p0, Lk9/f;->c:I

    .line 7
    .line 8
    if-lt v2, v0, :cond_1

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lk9/f;->c()V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lk9/f;->j:Lj9/e;

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    iget-object v0, p0, Lk9/f;->j:Lj9/e;

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    new-instance v0, Lj9/e;

    .line 24
    .line 25
    iget v2, p0, Lk9/f;->d:I

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x40

    .line 28
    .line 29
    invoke-direct {v0, v2}, Lj9/e;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lk9/f;->j:Lj9/e;

    .line 33
    .line 34
    :cond_2
    iget-object v0, p0, Lk9/f;->a:Lk9/g;

    .line 35
    .line 36
    invoke-virtual {v0}, Lk9/g;->t()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    monitor-enter v0

    .line 41
    :try_start_0
    iget-object v2, p0, Lk9/f;->a:Lk9/g;

    .line 42
    .line 43
    invoke-virtual {v2}, Lk9/g;->v()Ll9/i;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    iget-object v2, p0, Lk9/f;->a:Lk9/g;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljavax/mail/Message;->isExpunged()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_7

    .line 54
    .line 55
    iget-object v2, p0, Lk9/f;->a:Lk9/g;

    .line 56
    .line 57
    invoke-virtual {v2}, Lk9/g;->w()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    iget v2, p0, Lk9/f;->d:I

    .line 62
    .line 63
    iget v5, p0, Lk9/f;->e:I

    .line 64
    .line 65
    if-eq v5, v1, :cond_3

    .line 66
    .line 67
    iget v1, p0, Lk9/f;->c:I

    .line 68
    .line 69
    add-int v6, v1, v2

    .line 70
    .line 71
    if-le v6, v5, :cond_3

    .line 72
    .line 73
    sub-int/2addr v5, v1

    .line 74
    move v7, v5

    .line 75
    goto :goto_0

    .line 76
    :catchall_0
    move-exception v1

    .line 77
    goto/16 :goto_4

    .line 78
    .line 79
    :catch_0
    move-exception v1

    .line 80
    goto :goto_2

    .line 81
    :catch_1
    move-exception v1

    .line 82
    goto :goto_3

    .line 83
    :cond_3
    move v7, v2

    .line 84
    :goto_0
    iget-boolean v1, p0, Lk9/f;->i:Z

    .line 85
    .line 86
    if-eqz v1, :cond_4

    .line 87
    .line 88
    iget-object v5, p0, Lk9/f;->b:Ljava/lang/String;

    .line 89
    .line 90
    iget v6, p0, Lk9/f;->c:I

    .line 91
    .line 92
    iget-object v8, p0, Lk9/f;->j:Lj9/e;

    .line 93
    .line 94
    invoke-virtual/range {v3 .. v8}, Ll9/i;->x0(ILjava/lang/String;IILj9/e;)Ll9/c;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    iget-object v5, p0, Lk9/f;->b:Ljava/lang/String;

    .line 100
    .line 101
    iget v6, p0, Lk9/f;->c:I

    .line 102
    .line 103
    iget-object v8, p0, Lk9/f;->j:Lj9/e;

    .line 104
    .line 105
    invoke-virtual/range {v3 .. v8}, Ll9/i;->P(ILjava/lang/String;IILj9/e;)Ll9/c;

    .line 106
    .line 107
    .line 108
    move-result-object v1
    :try_end_0
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljavax/mail/FolderClosedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 109
    :goto_1
    if-eqz v1, :cond_6

    .line 110
    .line 111
    :try_start_1
    invoke-virtual {v1}, Ll9/c;->a()Lj9/e;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-eqz v1, :cond_6

    .line 116
    .line 117
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 118
    iget v0, p0, Lk9/f;->c:I

    .line 119
    .line 120
    if-nez v0, :cond_5

    .line 121
    .line 122
    invoke-virtual {p0}, Lk9/f;->c()V

    .line 123
    .line 124
    .line 125
    :cond_5
    invoke-virtual {v1}, Lj9/e;->a()[B

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    iput-object v0, p0, Lk9/f;->f:[B

    .line 130
    .line 131
    invoke-virtual {v1}, Lj9/e;->d()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    iput v0, p0, Lk9/f;->h:I

    .line 136
    .line 137
    invoke-virtual {v1}, Lj9/e;->b()I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    iget v1, p0, Lk9/f;->h:I

    .line 142
    .line 143
    add-int/2addr v1, v0

    .line 144
    iput v1, p0, Lk9/f;->g:I

    .line 145
    .line 146
    iget v1, p0, Lk9/f;->c:I

    .line 147
    .line 148
    add-int/2addr v1, v0

    .line 149
    iput v1, p0, Lk9/f;->c:I

    .line 150
    .line 151
    return-void

    .line 152
    :cond_6
    :try_start_2
    invoke-virtual {p0}, Lk9/f;->f()V

    .line 153
    .line 154
    .line 155
    new-instance v1, Ljava/io/IOException;

    .line 156
    .line 157
    const-string v2, "No content"

    .line 158
    .line 159
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 163
    :cond_7
    :try_start_3
    new-instance v1, Lcom/sun/mail/util/MessageRemovedIOException;

    .line 164
    .line 165
    const-string v2, "No content for expunged message"

    .line 166
    .line 167
    invoke-direct {v1, v2}, Lcom/sun/mail/util/MessageRemovedIOException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw v1
    :try_end_3
    .catch Lj9/l; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljavax/mail/FolderClosedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 171
    :goto_2
    :try_start_4
    new-instance v2, Lcom/sun/mail/util/FolderClosedIOException;

    .line 172
    .line 173
    invoke-virtual {v1}, Ljavax/mail/FolderClosedException;->getFolder()Ljavax/mail/Folder;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-direct {v2, v3, v1}, Lcom/sun/mail/util/FolderClosedIOException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v2

    .line 185
    :goto_3
    invoke-virtual {p0}, Lk9/f;->f()V

    .line 186
    .line 187
    .line 188
    new-instance v2, Ljava/io/IOException;

    .line 189
    .line 190
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-direct {v2, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw v2

    .line 198
    :goto_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 199
    throw v1
.end method

.method public final f()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/mail/util/MessageRemovedIOException;,
            Lcom/sun/mail/util/FolderClosedIOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/f;->a:Lk9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk9/g;->t()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lk9/f;->a:Lk9/g;

    .line 9
    .line 10
    invoke-virtual {v1}, Lk9/g;->v()Ll9/i;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Ll9/i;->s0()V
    :try_end_0
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljavax/mail/FolderClosedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    goto :goto_3

    .line 20
    :catch_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :catch_1
    move-exception v1

    .line 23
    goto :goto_2

    .line 24
    :catch_2
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    iget-object v0, p0, Lk9/f;->a:Lk9/g;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljavax/mail/Message;->isExpunged()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    new-instance v0, Lcom/sun/mail/util/MessageRemovedIOException;

    .line 35
    .line 36
    invoke-direct {v0}, Lcom/sun/mail/util/MessageRemovedIOException;-><init>()V

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    :goto_1
    :try_start_2
    new-instance v2, Lcom/sun/mail/util/FolderClosedIOException;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljavax/mail/FolderClosedException;->getFolder()Ljavax/mail/Folder;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-direct {v2, v3, v1}, Lcom/sun/mail/util/FolderClosedIOException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v2

    .line 54
    :goto_2
    new-instance v2, Lcom/sun/mail/util/FolderClosedIOException;

    .line 55
    .line 56
    iget-object v3, p0, Lk9/f;->a:Lk9/g;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljavax/mail/Message;->getFolder()Ljavax/mail/Folder;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-direct {v2, v3, v1}, Lcom/sun/mail/util/FolderClosedIOException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v2

    .line 70
    :goto_3
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 71
    throw v1
.end method

.method public declared-synchronized read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lk9/f;->h:I

    iget v1, p0, Lk9/f;->g:I

    if-lt v0, v1, :cond_0

    .line 3
    invoke-virtual {p0}, Lk9/f;->e()V

    .line 4
    iget v0, p0, Lk9/f;->h:I

    iget v1, p0, Lk9/f;->g:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-lt v0, v1, :cond_0

    .line 5
    monitor-exit p0

    const/4 v0, -0x1

    return v0

    :catchall_0
    move-exception v0

    goto :goto_0

    .line 6
    :cond_0
    :try_start_1
    iget-object v0, p0, Lk9/f;->f:[B

    iget v1, p0, Lk9/f;->h:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lk9/f;->h:I

    aget-byte v0, v0, v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    and-int/lit16 v0, v0, 0xff

    monitor-exit p0

    return v0

    :goto_0
    monitor-exit p0

    throw v0
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 15
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lk9/f;->read([BII)I

    move-result p1

    return p1
.end method

.method public declared-synchronized read([BII)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget v0, p0, Lk9/f;->g:I

    iget v1, p0, Lk9/f;->h:I

    sub-int/2addr v0, v1

    if-gtz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Lk9/f;->e()V

    .line 10
    iget v0, p0, Lk9/f;->g:I

    iget v1, p0, Lk9/f;->h:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sub-int/2addr v0, v1

    if-gtz v0, :cond_0

    .line 11
    monitor-exit p0

    const/4 p1, -0x1

    return p1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    if-ge v0, p3, :cond_1

    move p3, v0

    .line 12
    :cond_1
    :try_start_1
    iget-object v0, p0, Lk9/f;->f:[B

    iget v1, p0, Lk9/f;->h:I

    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 13
    iget p1, p0, Lk9/f;->h:I

    add-int/2addr p1, p3

    iput p1, p0, Lk9/f;->h:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    monitor-exit p0

    return p3

    :goto_0
    monitor-exit p0

    throw p1
.end method

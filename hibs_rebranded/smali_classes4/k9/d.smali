.class public Lk9/d;
.super Ljavax/mail/internet/MimeBodyPart;
.source "SourceFile"


# instance fields
.field public a:Lk9/g;

.field public b:Ll9/d;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Z


# direct methods
.method public constructor <init>(Ll9/d;Ljava/lang/String;Lk9/g;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljavax/mail/internet/MimeBodyPart;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lk9/d;->f:Z

    .line 6
    .line 7
    iput-object p1, p0, Lk9/d;->b:Ll9/d;

    .line 8
    .line 9
    iput-object p2, p0, Lk9/d;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p3, p0, Lk9/d;->a:Lk9/g;

    .line 12
    .line 13
    new-instance p2, Ljavax/mail/internet/ContentType;

    .line 14
    .line 15
    iget-object p3, p1, Ll9/d;->b:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v0, p1, Ll9/d;->c:Ljava/lang/String;

    .line 18
    .line 19
    iget-object p1, p1, Ll9/d;->l:Ljavax/mail/internet/ParameterList;

    .line 20
    .line 21
    invoke-direct {p2, p3, v0, p1}, Ljavax/mail/internet/ContentType;-><init>(Ljava/lang/String;Ljava/lang/String;Ljavax/mail/internet/ParameterList;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2}, Ljavax/mail/internet/ContentType;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lk9/d;->d:Ljava/lang/String;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final declared-synchronized a()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/d;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    iget-object v0, p0, Ljavax/mail/internet/MimeBodyPart;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    new-instance v0, Ljavax/mail/internet/InternetHeaders;

    .line 13
    .line 14
    invoke-direct {v0}, Ljavax/mail/internet/InternetHeaders;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Ljavax/mail/internet/MimeBodyPart;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    goto/16 :goto_5

    .line 22
    .line 23
    :cond_1
    :goto_0
    iget-object v0, p0, Lk9/d;->a:Lk9/g;

    .line 24
    .line 25
    invoke-virtual {v0}, Lk9/g;->t()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    :try_start_2
    iget-object v1, p0, Lk9/d;->a:Lk9/g;

    .line 31
    .line 32
    invoke-virtual {v1}, Lk9/g;->v()Ll9/i;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v2, p0, Lk9/d;->a:Lk9/g;

    .line 37
    .line 38
    invoke-virtual {v2}, Lk9/g;->n()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ll9/i;->j0()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_4

    .line 46
    .line 47
    iget-object v2, p0, Lk9/d;->a:Lk9/g;

    .line 48
    .line 49
    invoke-virtual {v2}, Lk9/g;->w()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    new-instance v3, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    iget-object v4, p0, Lk9/d;->c:Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v4, ".MIME"

    .line 65
    .line 66
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v1, v2, v3}, Ll9/i;->v0(ILjava/lang/String;)Ll9/c;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    invoke-virtual {v1}, Ll9/c;->b()Ljava/io/ByteArrayInputStream;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    if-eqz v1, :cond_2

    .line 84
    .line 85
    iget-object v2, p0, Ljavax/mail/internet/MimeBodyPart;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 86
    .line 87
    invoke-virtual {v2, v1}, Ljavax/mail/internet/InternetHeaders;->load(Ljava/io/InputStream;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :catchall_1
    move-exception v1

    .line 92
    goto :goto_4

    .line 93
    :catch_0
    move-exception v1

    .line 94
    goto :goto_2

    .line 95
    :catch_1
    move-exception v1

    .line 96
    goto :goto_3

    .line 97
    :cond_2
    new-instance v1, Ljavax/mail/MessagingException;

    .line 98
    .line 99
    const-string v2, "Failed to fetch headers"

    .line 100
    .line 101
    invoke-direct {v1, v2}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw v1

    .line 105
    :cond_3
    new-instance v1, Ljavax/mail/MessagingException;

    .line 106
    .line 107
    const-string v2, "Failed to fetch headers"

    .line 108
    .line 109
    invoke-direct {v1, v2}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw v1

    .line 113
    :cond_4
    iget-object v1, p0, Ljavax/mail/internet/MimeBodyPart;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 114
    .line 115
    const-string v2, "Content-Type"

    .line 116
    .line 117
    iget-object v3, p0, Lk9/d;->d:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v1, v2, v3}, Ljavax/mail/internet/InternetHeaders;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget-object v1, p0, Ljavax/mail/internet/MimeBodyPart;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 123
    .line 124
    const-string v2, "Content-Transfer-Encoding"

    .line 125
    .line 126
    iget-object v3, p0, Lk9/d;->b:Ll9/d;

    .line 127
    .line 128
    iget-object v3, v3, Ll9/d;->d:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v1, v2, v3}, Ljavax/mail/internet/InternetHeaders;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget-object v1, p0, Lk9/d;->b:Ll9/d;

    .line 134
    .line 135
    iget-object v1, v1, Ll9/d;->i:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v1, :cond_5

    .line 138
    .line 139
    iget-object v2, p0, Ljavax/mail/internet/MimeBodyPart;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 140
    .line 141
    const-string v3, "Content-Description"

    .line 142
    .line 143
    invoke-virtual {v2, v3, v1}, Ljavax/mail/internet/InternetHeaders;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    :cond_5
    iget-object v1, p0, Lk9/d;->b:Ll9/d;

    .line 147
    .line 148
    iget-object v1, v1, Ll9/d;->h:Ljava/lang/String;

    .line 149
    .line 150
    if-eqz v1, :cond_6

    .line 151
    .line 152
    iget-object v2, p0, Ljavax/mail/internet/MimeBodyPart;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 153
    .line 154
    const-string v3, "Content-ID"

    .line 155
    .line 156
    invoke-virtual {v2, v3, v1}, Ljavax/mail/internet/InternetHeaders;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    :cond_6
    iget-object v1, p0, Lk9/d;->b:Ll9/d;

    .line 160
    .line 161
    iget-object v1, v1, Ll9/d;->j:Ljava/lang/String;

    .line 162
    .line 163
    if-eqz v1, :cond_7

    .line 164
    .line 165
    iget-object v2, p0, Ljavax/mail/internet/MimeBodyPart;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 166
    .line 167
    const-string v3, "Content-MD5"

    .line 168
    .line 169
    invoke-virtual {v2, v3, v1}, Ljavax/mail/internet/InternetHeaders;->addHeader(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 170
    .line 171
    .line 172
    :cond_7
    :goto_1
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 173
    const/4 v0, 0x1

    .line 174
    :try_start_4
    iput-boolean v0, p0, Lk9/d;->f:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 175
    .line 176
    monitor-exit p0

    .line 177
    return-void

    .line 178
    :goto_2
    :try_start_5
    new-instance v2, Ljavax/mail/MessagingException;

    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 185
    .line 186
    .line 187
    throw v2

    .line 188
    :goto_3
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 189
    .line 190
    iget-object v3, p0, Lk9/d;->a:Lk9/g;

    .line 191
    .line 192
    invoke-virtual {v3}, Ljavax/mail/Message;->getFolder()Ljavax/mail/Folder;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-direct {v2, v3, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v2

    .line 204
    :goto_4
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 205
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 206
    :goto_5
    monitor-exit p0

    .line 207
    throw v0
.end method

.method public addHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string p2, "IMAPBodyPart is read-only"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public addHeaderLine(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPBodyPart is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public getAllHeaderLines()Ljava/util/Enumeration;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/d;->a()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljavax/mail/internet/MimeBodyPart;->getAllHeaderLines()Ljava/util/Enumeration;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public getAllHeaders()Ljava/util/Enumeration;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/d;->a()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljavax/mail/internet/MimeBodyPart;->getAllHeaders()Ljava/util/Enumeration;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public getContentID()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 2
    .line 3
    iget-object v0, v0, Ll9/d;->h:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method

.method public getContentMD5()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 2
    .line 3
    iget-object v0, v0, Ll9/d;->j:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method

.method public getContentStream()Ljava/io/InputStream;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->a:Lk9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk9/g;->u()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lk9/d;->a:Lk9/g;

    .line 8
    .line 9
    invoke-virtual {v1}, Lk9/g;->t()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    monitor-enter v1

    .line 14
    :try_start_0
    iget-object v2, p0, Lk9/d;->a:Lk9/g;

    .line 15
    .line 16
    invoke-virtual {v2}, Lk9/g;->v()Ll9/i;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-object v3, p0, Lk9/d;->a:Lk9/g;

    .line 21
    .line 22
    invoke-virtual {v3}, Lk9/g;->n()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ll9/i;->j0()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    iget-object v3, p0, Lk9/d;->a:Lk9/g;

    .line 32
    .line 33
    invoke-virtual {v3}, Lk9/g;->r()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const/4 v4, -0x1

    .line 38
    if-eq v3, v4, :cond_0

    .line 39
    .line 40
    new-instance v2, Lk9/f;

    .line 41
    .line 42
    iget-object v3, p0, Lk9/d;->a:Lk9/g;

    .line 43
    .line 44
    iget-object v4, p0, Lk9/d;->c:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v5, p0, Lk9/d;->b:Ll9/d;

    .line 47
    .line 48
    iget v5, v5, Ll9/d;->f:I

    .line 49
    .line 50
    invoke-direct {v2, v3, v4, v5, v0}, Lk9/f;-><init>(Lk9/g;Ljava/lang/String;IZ)V
    :try_end_0
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    return-object v2

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    goto :goto_4

    .line 57
    :catch_0
    move-exception v0

    .line 58
    goto :goto_2

    .line 59
    :catch_1
    move-exception v0

    .line 60
    goto :goto_3

    .line 61
    :cond_0
    :try_start_2
    iget-object v3, p0, Lk9/d;->a:Lk9/g;

    .line 62
    .line 63
    invoke-virtual {v3}, Lk9/g;->w()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    iget-object v0, p0, Lk9/d;->c:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v2, v3, v0}, Ll9/i;->v0(ILjava/lang/String;)Ll9/c;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    iget-object v0, p0, Lk9/d;->c:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v2, v3, v0}, Ll9/i;->N(ILjava/lang/String;)Ll9/c;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    :goto_0
    if-eqz v0, :cond_2

    .line 83
    .line 84
    invoke-virtual {v0}, Ll9/c;->b()Ljava/io/ByteArrayInputStream;

    .line 85
    .line 86
    .line 87
    move-result-object v0
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    const/4 v0, 0x0

    .line 90
    :goto_1
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    return-object v0

    .line 94
    :cond_3
    new-instance v0, Ljavax/mail/MessagingException;

    .line 95
    .line 96
    const-string v1, "No content"

    .line 97
    .line 98
    invoke-direct {v0, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw v0

    .line 102
    :goto_2
    :try_start_4
    new-instance v2, Ljavax/mail/MessagingException;

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-direct {v2, v3, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 109
    .line 110
    .line 111
    throw v2

    .line 112
    :goto_3
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 113
    .line 114
    iget-object v3, p0, Lk9/d;->a:Lk9/g;

    .line 115
    .line 116
    invoke-virtual {v3}, Ljavax/mail/Message;->getFolder()Ljavax/mail/Folder;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-direct {v2, v3, v0}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw v2

    .line 128
    :goto_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 129
    throw v0
.end method

.method public getContentType()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public declared-synchronized getDataHandler()Ljavax/activation/DataHandler;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ljavax/mail/internet/MimeBodyPart;->dh:Ljavax/activation/DataHandler;

    .line 3
    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Ll9/d;->a()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Ljavax/activation/DataHandler;

    .line 15
    .line 16
    new-instance v1, Lk9/h;

    .line 17
    .line 18
    iget-object v2, p0, Lk9/d;->b:Ll9/d;

    .line 19
    .line 20
    iget-object v2, v2, Ll9/d;->o:[Ll9/d;

    .line 21
    .line 22
    iget-object v3, p0, Lk9/d;->c:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v4, p0, Lk9/d;->a:Lk9/g;

    .line 25
    .line 26
    invoke-direct {v1, p0, v2, v3, v4}, Lk9/h;-><init>(Ljavax/mail/internet/MimePart;[Ll9/d;Ljava/lang/String;Lk9/g;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljavax/activation/DataHandler;-><init>(Ljavax/activation/DataSource;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Ljavax/mail/internet/MimeBodyPart;->dh:Ljavax/activation/DataHandler;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 38
    .line 39
    invoke-virtual {v0}, Ll9/d;->b()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Lk9/d;->a:Lk9/g;

    .line 46
    .line 47
    invoke-virtual {v0}, Lk9/g;->A()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    new-instance v0, Ljavax/activation/DataHandler;

    .line 54
    .line 55
    new-instance v1, Lk9/i;

    .line 56
    .line 57
    iget-object v2, p0, Lk9/d;->a:Lk9/g;

    .line 58
    .line 59
    iget-object v3, p0, Lk9/d;->b:Ll9/d;

    .line 60
    .line 61
    iget-object v4, v3, Ll9/d;->o:[Ll9/d;

    .line 62
    .line 63
    const/4 v5, 0x0

    .line 64
    aget-object v4, v4, v5

    .line 65
    .line 66
    iget-object v3, v3, Ll9/d;->p:Ll9/e;

    .line 67
    .line 68
    iget-object v5, p0, Lk9/d;->c:Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct {v1, v2, v4, v3, v5}, Lk9/i;-><init>(Lk9/g;Ll9/d;Ll9/e;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object v2, p0, Lk9/d;->d:Ljava/lang/String;

    .line 74
    .line 75
    invoke-direct {v0, v1, v2}, Ljavax/activation/DataHandler;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, Ljavax/mail/internet/MimeBodyPart;->dh:Ljavax/activation/DataHandler;

    .line 79
    .line 80
    :cond_1
    :goto_0
    invoke-super {p0}, Ljavax/mail/internet/MimeBodyPart;->getDataHandler()Ljavax/activation/DataHandler;

    .line 81
    .line 82
    .line 83
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    monitor-exit p0

    .line 85
    return-object v0

    .line 86
    :goto_1
    monitor-exit p0

    .line 87
    throw v0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->e:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 7
    .line 8
    iget-object v0, v0, Ll9/d;->i:Ljava/lang/String;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    return-object v0

    .line 14
    :cond_1
    :try_start_0
    invoke-static {v0}, Ljavax/mail/internet/MimeUtility;->decodeText(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lk9/d;->e:Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 22
    .line 23
    iget-object v0, v0, Ll9/d;->i:Ljava/lang/String;

    .line 24
    .line 25
    iput-object v0, p0, Lk9/d;->e:Ljava/lang/String;

    .line 26
    .line 27
    :goto_0
    iget-object v0, p0, Lk9/d;->e:Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getDisposition()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 2
    .line 3
    iget-object v0, v0, Ll9/d;->g:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method

.method public getEncoding()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 2
    .line 3
    iget-object v0, v0, Ll9/d;->d:Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method

.method public getFileName()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 2
    .line 3
    iget-object v0, v0, Ll9/d;->m:Ljavax/mail/internet/ParameterList;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v1, "filename"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljavax/mail/internet/ParameterList;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lk9/d;->b:Ll9/d;

    .line 18
    .line 19
    iget-object v1, v1, Ll9/d;->l:Ljavax/mail/internet/ParameterList;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    const-string v0, "name"

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljavax/mail/internet/ParameterList;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :cond_1
    return-object v0
.end method

.method public getHeader(Ljava/lang/String;)[Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/d;->a()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeBodyPart;->getHeader(Ljava/lang/String;)[Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public getLineCount()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 2
    .line 3
    iget v0, v0, Ll9/d;->e:I

    .line 4
    .line 5
    return v0
.end method

.method public getMatchingHeaderLines([Ljava/lang/String;)Ljava/util/Enumeration;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/d;->a()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeBodyPart;->getMatchingHeaderLines([Ljava/lang/String;)Ljava/util/Enumeration;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public getMatchingHeaders([Ljava/lang/String;)Ljava/util/Enumeration;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/d;->a()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeBodyPart;->getMatchingHeaders([Ljava/lang/String;)Ljava/util/Enumeration;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public getNonMatchingHeaderLines([Ljava/lang/String;)Ljava/util/Enumeration;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/d;->a()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeBodyPart;->getNonMatchingHeaderLines([Ljava/lang/String;)Ljava/util/Enumeration;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public getNonMatchingHeaders([Ljava/lang/String;)Ljava/util/Enumeration;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/d;->a()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeBodyPart;->getNonMatchingHeaders([Ljava/lang/String;)Ljava/util/Enumeration;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public getSize()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/d;->b:Ll9/d;

    .line 2
    .line 3
    iget v0, v0, Ll9/d;->f:I

    .line 4
    .line 5
    return v0
.end method

.method public removeHeader(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPBodyPart is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setContent(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    const-string p2, "IMAPBodyPart is read-only"

    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setContent(Ljavax/mail/Multipart;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 2
    new-instance p1, Ljavax/mail/IllegalWriteException;

    const-string v0, "IMAPBodyPart is read-only"

    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setContentMD5(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPBodyPart is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setDataHandler(Ljavax/activation/DataHandler;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPBodyPart is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setDescription(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string p2, "IMAPBodyPart is read-only"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setDisposition(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPBodyPart is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setFileName(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPBodyPart is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string p2, "IMAPBodyPart is read-only"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public updateHeaders()V
    .locals 0

    .line 1
    return-void
.end method

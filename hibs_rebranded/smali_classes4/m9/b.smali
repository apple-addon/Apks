.class public Lm9/b;
.super Ljavax/mail/Folder;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Lm9/f;

.field public c:I

.field public d:I

.field public e:Z

.field public f:Z

.field public g:Ljava/util/Vector;

.field public h:Z


# direct methods
.method public constructor <init>(Lm9/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljavax/mail/Folder;-><init>(Ljavax/mail/Store;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lm9/b;->e:Z

    .line 6
    .line 7
    iput-boolean p1, p0, Lm9/b;->f:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lm9/b;->h:Z

    .line 10
    .line 11
    iput-object p2, p0, Lm9/b;->a:Ljava/lang/String;

    .line 12
    .line 13
    const-string p1, "INBOX"

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Lm9/b;->e:Z

    .line 23
    .line 24
    :cond_0
    return-void
.end method


# virtual methods
.method public appendMessages([Ljavax/mail/Message;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/MethodNotSupportedException;

    .line 2
    .line 3
    const-string v0, "Append not supported"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public b()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lm9/b;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "Folder is Open"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public c()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lm9/b;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "Folder is not Open"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public declared-synchronized close(Z)V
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
    invoke-virtual {p0}, Lm9/b;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_1
    iget-object v3, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 9
    .line 10
    check-cast v3, Lm9/e;

    .line 11
    .line 12
    iget-boolean v3, v3, Lm9/e;->j:Z

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    iget-object v3, p0, Lm9/b;->b:Lm9/f;

    .line 17
    .line 18
    invoke-virtual {v3}, Lm9/f;->j()Z

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_5

    .line 24
    :cond_0
    :goto_0
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget p1, p0, Ljavax/mail/Folder;->mode:I

    .line 27
    .line 28
    const/4 v3, 0x2

    .line 29
    if-ne p1, v3, :cond_3

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    :goto_1
    iget-object v3, p0, Lm9/b;->g:Ljava/util/Vector;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-lt p1, v3, :cond_1

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_1
    iget-object v3, p0, Lm9/b;->g:Ljava/util/Vector;

    .line 42
    .line 43
    invoke-virtual {v3, p1}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Lm9/c;

    .line 48
    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    sget-object v4, Ljavax/mail/Flags$Flag;->DELETED:Ljavax/mail/Flags$Flag;

    .line 52
    .line 53
    invoke-virtual {v3, v4}, Ljavax/mail/internet/MimeMessage;->isSet(Ljavax/mail/Flags$Flag;)Z

    .line 54
    .line 55
    .line 56
    move-result v3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    :try_start_2
    iget-object v3, p0, Lm9/b;->b:Lm9/f;

    .line 60
    .line 61
    add-int/lit8 v4, p1, 0x1

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Lm9/f;->a(I)Z
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :catch_0
    move-exception p1

    .line 68
    :try_start_3
    new-instance v3, Ljavax/mail/MessagingException;

    .line 69
    .line 70
    const-string v4, "Exception deleting messages during close"

    .line 71
    .line 72
    invoke-direct {v3, v4, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 73
    .line 74
    .line 75
    throw v3

    .line 76
    :cond_2
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_3
    :goto_3
    iget-object p1, p0, Lm9/b;->b:Lm9/f;

    .line 80
    .line 81
    invoke-virtual {p1}, Lm9/f;->h()Z
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 82
    .line 83
    .line 84
    :try_start_4
    iput-object v2, p0, Lm9/b;->b:Lm9/f;

    .line 85
    .line 86
    iget-object p1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 87
    .line 88
    check-cast p1, Lm9/e;

    .line 89
    .line 90
    invoke-virtual {p1, p0}, Lm9/e;->b(Lm9/b;)V

    .line 91
    .line 92
    .line 93
    iput-object v2, p0, Lm9/b;->g:Ljava/util/Vector;

    .line 94
    .line 95
    iput-boolean v1, p0, Lm9/b;->f:Z

    .line 96
    .line 97
    :goto_4
    invoke-virtual {p0, v0}, Ljavax/mail/Folder;->notifyConnectionListeners(I)V

    .line 98
    .line 99
    .line 100
    goto :goto_6

    .line 101
    :catchall_1
    move-exception p1

    .line 102
    goto :goto_7

    .line 103
    :goto_5
    iput-object v2, p0, Lm9/b;->b:Lm9/f;

    .line 104
    .line 105
    iget-object v3, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 106
    .line 107
    check-cast v3, Lm9/e;

    .line 108
    .line 109
    invoke-virtual {v3, p0}, Lm9/e;->b(Lm9/b;)V

    .line 110
    .line 111
    .line 112
    iput-object v2, p0, Lm9/b;->g:Ljava/util/Vector;

    .line 113
    .line 114
    iput-boolean v1, p0, Lm9/b;->f:Z

    .line 115
    .line 116
    invoke-virtual {p0, v0}, Ljavax/mail/Folder;->notifyConnectionListeners(I)V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    :catch_1
    iput-object v2, p0, Lm9/b;->b:Lm9/f;

    .line 121
    .line 122
    iget-object p1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 123
    .line 124
    check-cast p1, Lm9/e;

    .line 125
    .line 126
    invoke-virtual {p1, p0}, Lm9/e;->b(Lm9/b;)V

    .line 127
    .line 128
    .line 129
    iput-object v2, p0, Lm9/b;->g:Ljava/util/Vector;

    .line 130
    .line 131
    iput-boolean v1, p0, Lm9/b;->f:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :goto_6
    monitor-exit p0

    .line 135
    return-void

    .line 136
    :goto_7
    monitor-exit p0

    .line 137
    throw p1
.end method

.method public create(I)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public d()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lm9/b;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Ljavax/mail/Folder;->mode:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    :cond_0
    return-void

    .line 14
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v1, "Folder is not Readable"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public delete(Z)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/MethodNotSupportedException;

    .line 2
    .line 3
    const-string v0, "delete"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public e()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lm9/b;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Ljavax/mail/Folder;->mode:I

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string v1, "Folder is not Writable"

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw v0
.end method

.method public exists()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lm9/b;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public expunge()[Ljavax/mail/Message;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljavax/mail/MethodNotSupportedException;

    .line 2
    .line 3
    const-string v1, "Expunge not supported"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljavax/mail/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public f(Ljavax/mail/Folder;I)Lm9/c;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 2
    .line 3
    check-cast p1, Lm9/e;

    .line 4
    .line 5
    iget-object p1, p1, Lm9/e;->m:Ljava/lang/reflect/Constructor;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    :try_start_0
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    aput-object p0, v0, v1

    .line 14
    .line 15
    new-instance v1, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-direct {v1, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    aput-object v1, v0, v2

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lm9/c;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    :cond_0
    const/4 p1, 0x0

    .line 31
    :goto_0
    if-nez p1, :cond_1

    .line 32
    .line 33
    new-instance p1, Lm9/c;

    .line 34
    .line 35
    invoke-direct {p1, p0, p2}, Lm9/c;-><init>(Ljavax/mail/Folder;I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-object p1
.end method

.method public declared-synchronized fetch([Ljavax/mail/Message;Ljavax/mail/FetchProfile;)V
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
    invoke-virtual {p0}, Lm9/b;->d()V

    .line 3
    .line 4
    .line 5
    iget-boolean v0, p0, Lm9/b;->h:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_3

    .line 9
    .line 10
    sget-object v0, Ljavax/mail/UIDFolder$FetchProfileItem;->UID:Ljavax/mail/UIDFolder$FetchProfileItem;

    .line 11
    .line 12
    invoke-virtual {p2, v0}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lm9/b;->g:Ljava/util/Vector;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    new-array v2, v0, [Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    :try_start_1
    iget-object v3, p0, Lm9/b;->b:Lm9/f;

    .line 27
    .line 28
    invoke-virtual {v3, v2}, Lm9/f;->p([Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v3
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    if-nez v3, :cond_0

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :cond_0
    const/4 v3, 0x0

    .line 37
    :goto_0
    if-lt v3, v0, :cond_1

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    :try_start_2
    iput-boolean v0, p0, Lm9/b;->h:Z

    .line 41
    .line 42
    goto :goto_4

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_7

    .line 45
    :cond_1
    aget-object v4, v2, v3

    .line 46
    .line 47
    if-nez v4, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    add-int/lit8 v4, v3, 0x1

    .line 51
    .line 52
    invoke-virtual {p0, v4}, Lm9/b;->getMessage(I)Ljavax/mail/Message;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Lm9/c;

    .line 57
    .line 58
    aget-object v5, v2, v3

    .line 59
    .line 60
    iput-object v5, v4, Lm9/c;->d:Ljava/lang/String;

    .line 61
    .line 62
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catch_0
    move-exception p1

    .line 66
    goto :goto_2

    .line 67
    :catch_1
    move-exception p1

    .line 68
    goto :goto_3

    .line 69
    :goto_2
    new-instance p2, Ljavax/mail/MessagingException;

    .line 70
    .line 71
    const-string v0, "error getting UIDL"

    .line 72
    .line 73
    invoke-direct {p2, v0, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 74
    .line 75
    .line 76
    throw p2

    .line 77
    :goto_3
    invoke-virtual {p0, v1}, Lm9/b;->close(Z)V

    .line 78
    .line 79
    .line 80
    new-instance p2, Ljavax/mail/FolderClosedException;

    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-direct {p2, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p2

    .line 90
    :cond_3
    :goto_4
    sget-object v0, Ljavax/mail/FetchProfile$Item;->ENVELOPE:Ljavax/mail/FetchProfile$Item;

    .line 91
    .line 92
    invoke-virtual {p2, v0}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    if-eqz p2, :cond_5

    .line 97
    .line 98
    :goto_5
    array-length p2, p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 99
    if-lt v1, p2, :cond_4

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_4
    :try_start_3
    aget-object p2, p1, v1

    .line 103
    .line 104
    check-cast p2, Lm9/c;

    .line 105
    .line 106
    const-string v0, ""

    .line 107
    .line 108
    invoke-virtual {p2, v0}, Lm9/c;->getHeader(Ljava/lang/String;)[Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2}, Lm9/c;->getSize()I
    :try_end_3
    .catch Ljavax/mail/MessageRemovedException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 112
    .line 113
    .line 114
    :catch_2
    add-int/lit8 v1, v1, 0x1

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_5
    :goto_6
    monitor-exit p0

    .line 118
    return-void

    .line 119
    :goto_7
    monitor-exit p0

    .line 120
    throw p1
.end method

.method public finalize()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljavax/mail/Folder;->finalize()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lm9/b;->close(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g()Lm9/f;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lm9/b;->c()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lm9/b;->b:Lm9/f;

    .line 5
    .line 6
    return-object v0
.end method

.method public getFolder(Ljava/lang/String;)Ljavax/mail/Folder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/MessagingException;

    .line 2
    .line 3
    const-string v0, "not a directory"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public getFullName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lm9/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public declared-synchronized getMessage(I)Ljavax/mail/Message;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lm9/b;->c()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lm9/b;->g:Ljava/util/Vector;

    .line 6
    .line 7
    add-int/lit8 v1, p1, -0x1

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lm9/c;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p0, p1}, Lm9/b;->f(Ljavax/mail/Folder;I)Lm9/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object p1, p0, Lm9/b;->g:Ljava/util/Vector;

    .line 22
    .line 23
    invoke-virtual {p1, v0, v1}, Ljava/util/Vector;->setElementAt(Ljava/lang/Object;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    :goto_0
    monitor-exit p0

    .line 30
    return-object v0

    .line 31
    :goto_1
    monitor-exit p0

    .line 32
    throw p1
.end method

.method public declared-synchronized getMessageCount()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lm9/b;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lm9/b;->d()V

    .line 10
    .line 11
    .line 12
    iget v0, p0, Lm9/b;->c:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return v0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    monitor-exit p0

    .line 18
    throw v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lm9/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getParent()Ljavax/mail/Folder;
    .locals 2

    .line 1
    new-instance v0, Lm9/a;

    .line 2
    .line 3
    iget-object v1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 4
    .line 5
    check-cast v1, Lm9/e;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Lm9/a;-><init>(Lm9/e;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public getPermanentFlags()Ljavax/mail/Flags;
    .locals 1

    .line 1
    new-instance v0, Ljavax/mail/Flags;

    .line 2
    .line 3
    invoke-direct {v0}, Ljavax/mail/Flags;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getSeparator()C
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public getType()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public declared-synchronized h()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lm9/b;->c()V

    .line 3
    .line 4
    .line 5
    iget v0, p0, Lm9/b;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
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

.method public hasNewMessages()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public declared-synchronized i()[I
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
    invoke-virtual {p0}, Lm9/b;->c()V

    .line 3
    .line 4
    .line 5
    iget v0, p0, Lm9/b;->c:I

    .line 6
    .line 7
    new-array v0, v0, [I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :try_start_1
    iget-object v2, p0, Lm9/b;->b:Lm9/f;

    .line 11
    .line 12
    invoke-virtual {v2}, Lm9/f;->d()Ljava/io/InputStream;

    .line 13
    .line 14
    .line 15
    move-result-object v2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 16
    :try_start_2
    new-instance v3, Lcom/sun/mail/util/LineInputStream;

    .line 17
    .line 18
    invoke-direct {v3, v2}, Lcom/sun/mail/util/LineInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 19
    .line 20
    .line 21
    :catch_0
    :cond_0
    :goto_0
    :try_start_3
    invoke-virtual {v3}, Lcom/sun/mail/util/LineInputStream;->readLine()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    :try_start_4
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_8

    .line 33
    :catch_1
    nop

    .line 34
    :goto_1
    if-eqz v2, :cond_5

    .line 35
    .line 36
    :goto_2
    :try_start_5
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_8
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_7

    .line 40
    :cond_1
    :try_start_6
    new-instance v4, Ljava/util/StringTokenizer;

    .line 41
    .line 42
    invoke-direct {v4, v1}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {v4}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-lez v1, :cond_0

    .line 62
    .line 63
    iget v5, p0, Lm9/b;->c:I

    .line 64
    .line 65
    if-gt v1, v5, :cond_0

    .line 66
    .line 67
    add-int/lit8 v1, v1, -0x1

    .line 68
    .line 69
    aput v4, v0, v1
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catchall_1
    move-exception v0

    .line 73
    move-object v1, v3

    .line 74
    goto :goto_3

    .line 75
    :catch_2
    nop

    .line 76
    move-object v1, v3

    .line 77
    goto :goto_5

    .line 78
    :catchall_2
    move-exception v0

    .line 79
    goto :goto_3

    .line 80
    :catch_3
    nop

    .line 81
    goto :goto_5

    .line 82
    :catchall_3
    move-exception v0

    .line 83
    move-object v2, v1

    .line 84
    goto :goto_3

    .line 85
    :catch_4
    nop

    .line 86
    move-object v2, v1

    .line 87
    goto :goto_5

    .line 88
    :goto_3
    if-eqz v1, :cond_2

    .line 89
    .line 90
    :try_start_7
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_5
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :catch_5
    nop

    .line 95
    :cond_2
    :goto_4
    if-eqz v2, :cond_3

    .line 96
    .line 97
    :try_start_8
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 98
    .line 99
    .line 100
    :catch_6
    :cond_3
    :try_start_9
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 101
    :goto_5
    if-eqz v1, :cond_4

    .line 102
    .line 103
    :try_start_a
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_7
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 104
    .line 105
    .line 106
    goto :goto_6

    .line 107
    :catch_7
    nop

    .line 108
    :cond_4
    :goto_6
    if-eqz v2, :cond_5

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :catch_8
    :cond_5
    :goto_7
    monitor-exit p0

    .line 112
    return-object v0

    .line 113
    :goto_8
    monitor-exit p0

    .line 114
    throw v0
.end method

.method public isOpen()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lm9/b;->f:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljavax/mail/Service;->isConnected()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_1
    :try_start_0
    invoke-virtual {p0, v1}, Lm9/b;->close(Z)V
    :try_end_0
    .catch Ljavax/mail/MessagingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    :catch_0
    return v1
.end method

.method public declared-synchronized j(Ljavax/mail/Message;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lm9/b;->c()V

    .line 3
    .line 4
    .line 5
    check-cast p1, Lm9/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    :try_start_1
    iget-object v0, p1, Lm9/c;->d:Ljava/lang/String;

    .line 8
    .line 9
    const-string v1, "UNKNOWN"

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lm9/b;->b:Lm9/f;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljavax/mail/Message;->getMessageNumber()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0, v1}, Lm9/f;->o(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p1, Lm9/c;->d:Ljava/lang/String;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_3

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :catch_1
    move-exception p1

    .line 31
    goto :goto_2

    .line 32
    :cond_0
    :goto_0
    iget-object p1, p1, Lm9/c;->d:Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-object p1

    .line 36
    :goto_1
    :try_start_2
    new-instance v0, Ljavax/mail/MessagingException;

    .line 37
    .line 38
    const-string v1, "error getting UIDL"

    .line 39
    .line 40
    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 41
    .line 42
    .line 43
    throw v0

    .line 44
    :goto_2
    const/4 v0, 0x0

    .line 45
    invoke-virtual {p0, v0}, Lm9/b;->close(Z)V

    .line 46
    .line 47
    .line 48
    new-instance v0, Ljavax/mail/FolderClosedException;

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {v0, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 58
    :goto_3
    monitor-exit p0

    .line 59
    throw p1
.end method

.method public declared-synchronized k()Ljava/io/InputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lm9/b;->c()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lm9/b;->b:Lm9/f;

    .line 6
    .line 7
    invoke-virtual {v0}, Lm9/f;->d()Ljava/io/InputStream;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    monitor-exit p0

    .line 12
    return-object v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    monitor-exit p0

    .line 15
    throw v0
.end method

.method public list(Ljava/lang/String;)[Ljavax/mail/Folder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/MessagingException;

    .line 2
    .line 3
    const-string v0, "not a directory"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public notifyMessageChangedListeners(ILjavax/mail/Message;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Ljavax/mail/Folder;->notifyMessageChangedListeners(ILjavax/mail/Message;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public declared-synchronized open(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lm9/b;->b()V

    .line 3
    .line 4
    .line 5
    iget-boolean v0, p0, Lm9/b;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :try_start_1
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 10
    .line 11
    check-cast v0, Lm9/e;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lm9/e;->c(Lm9/b;)Lm9/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lm9/b;->b:Lm9/f;

    .line 18
    .line 19
    invoke-virtual {v0}, Lm9/f;->l()Lm9/i;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget v1, v0, Lm9/i;->a:I

    .line 24
    .line 25
    iput v1, p0, Lm9/b;->c:I

    .line 26
    .line 27
    iget v0, v0, Lm9/i;->b:I

    .line 28
    .line 29
    iput v0, p0, Lm9/b;->d:I

    .line 30
    .line 31
    iput p1, p0, Ljavax/mail/Folder;->mode:I

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    iput-boolean p1, p0, Lm9/b;->f:Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    :try_start_2
    new-instance v0, Ljava/util/Vector;

    .line 37
    .line 38
    iget v1, p0, Lm9/b;->c:I

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/util/Vector;-><init>(I)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lm9/b;->g:Ljava/util/Vector;

    .line 44
    .line 45
    iget v1, p0, Lm9/b;->c:I

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/util/Vector;->setSize(I)V

    .line 48
    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    iput-boolean v0, p0, Lm9/b;->h:Z

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Ljavax/mail/Folder;->notifyConnectionListeners(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 54
    .line 55
    .line 56
    monitor-exit p0

    .line 57
    return-void

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto :goto_4

    .line 60
    :catch_0
    move-exception p1

    .line 61
    const/4 v0, 0x0

    .line 62
    :try_start_3
    iget-object v1, p0, Lm9/b;->b:Lm9/f;

    .line 63
    .line 64
    if-eqz v1, :cond_0

    .line 65
    .line 66
    invoke-virtual {v1}, Lm9/f;->h()Z
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catchall_1
    move-exception p1

    .line 71
    goto :goto_2

    .line 72
    :cond_0
    :goto_0
    :try_start_4
    iput-object v0, p0, Lm9/b;->b:Lm9/f;

    .line 73
    .line 74
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 75
    .line 76
    check-cast v0, Lm9/e;

    .line 77
    .line 78
    :goto_1
    invoke-virtual {v0, p0}, Lm9/e;->b(Lm9/b;)V

    .line 79
    .line 80
    .line 81
    goto :goto_3

    .line 82
    :goto_2
    iput-object v0, p0, Lm9/b;->b:Lm9/f;

    .line 83
    .line 84
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 85
    .line 86
    check-cast v0, Lm9/e;

    .line 87
    .line 88
    invoke-virtual {v0, p0}, Lm9/e;->b(Lm9/b;)V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :catch_1
    iput-object v0, p0, Lm9/b;->b:Lm9/f;

    .line 93
    .line 94
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 95
    .line 96
    check-cast v0, Lm9/e;

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :goto_3
    new-instance v0, Ljavax/mail/MessagingException;

    .line 100
    .line 101
    const-string v1, "Open failed"

    .line 102
    .line 103
    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 104
    .line 105
    .line 106
    throw v0

    .line 107
    :cond_1
    new-instance p1, Ljavax/mail/FolderNotFoundException;

    .line 108
    .line 109
    const-string v0, "folder is not INBOX"

    .line 110
    .line 111
    invoke-direct {p1, p0, v0}, Ljavax/mail/FolderNotFoundException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 115
    :goto_4
    monitor-exit p0

    .line 116
    throw p1
.end method

.method public renameTo(Ljavax/mail/Folder;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/MethodNotSupportedException;

    .line 2
    .line 3
    const-string v0, "renameTo"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

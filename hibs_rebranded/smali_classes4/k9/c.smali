.class public Lk9/c;
.super Lk9/e;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lk9/k;)V
    .locals 2

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const v1, 0xffff

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0, v1, p1}, Lk9/e;-><init>(Ljava/lang/String;CLk9/k;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lk9/e;->g:Z

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    iput p1, p0, Lk9/e;->c:I

    .line 14
    .line 15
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
    const-string v0, "Cannot append to Default Folder"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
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
    const-string v0, "Cannot delete Default Folder"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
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
    const-string v1, "Cannot expunge Default Folder"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljavax/mail/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public getFolder(Ljava/lang/String;)Ljavax/mail/Folder;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/e;

    .line 2
    .line 3
    iget-object v1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 4
    .line 5
    check-cast v1, Lk9/k;

    .line 6
    .line 7
    const v2, 0xffff

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, p1, v2, v1}, Lk9/e;-><init>(Ljava/lang/String;CLk9/k;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getParent()Ljavax/mail/Folder;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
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

.method public list(Ljava/lang/String;)[Ljavax/mail/Folder;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lk9/c$a;-><init>(Lk9/c;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lk9/e;->p(Lk9/e$u;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, [Ll9/n;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    new-array p1, v0, [Ljavax/mail/Folder;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    array-length v1, p1

    .line 19
    new-array v2, v1, [Lk9/e;

    .line 20
    .line 21
    :goto_0
    if-lt v0, v1, :cond_1

    .line 22
    .line 23
    return-object v2

    .line 24
    :cond_1
    new-instance v3, Lk9/e;

    .line 25
    .line 26
    aget-object v4, p1, v0

    .line 27
    .line 28
    iget-object v5, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 29
    .line 30
    check-cast v5, Lk9/k;

    .line 31
    .line 32
    invoke-direct {v3, v4, v5}, Lk9/e;-><init>(Ll9/n;Lk9/k;)V

    .line 33
    .line 34
    .line 35
    aput-object v3, v2, v0

    .line 36
    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_0
.end method

.method public listSubscribed(Ljava/lang/String;)[Ljavax/mail/Folder;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/c$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lk9/c$b;-><init>(Lk9/c;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lk9/e;->p(Lk9/e$u;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, [Ll9/n;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    new-array p1, v0, [Ljavax/mail/Folder;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    array-length v1, p1

    .line 19
    new-array v2, v1, [Lk9/e;

    .line 20
    .line 21
    :goto_0
    if-lt v0, v1, :cond_1

    .line 22
    .line 23
    return-object v2

    .line 24
    :cond_1
    new-instance v3, Lk9/e;

    .line 25
    .line 26
    aget-object v4, p1, v0

    .line 27
    .line 28
    iget-object v5, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 29
    .line 30
    check-cast v5, Lk9/k;

    .line 31
    .line 32
    invoke-direct {v3, v4, v5}, Lk9/e;-><init>(Ll9/n;Lk9/k;)V

    .line 33
    .line 34
    .line 35
    aput-object v3, v2, v0

    .line 36
    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_0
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
    const-string v0, "Cannot rename Default Folder"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

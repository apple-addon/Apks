.class public Lk9/i;
.super Lk9/g;
.source "SourceFile"


# instance fields
.field public o:Lk9/g;


# direct methods
.method public constructor <init>(Lk9/g;Ll9/d;Ll9/e;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lk9/g;->d()Ljavax/mail/Session;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lk9/g;-><init>(Ljavax/mail/Session;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lk9/i;->o:Lk9/g;

    .line 9
    .line 10
    iput-object p2, p0, Lk9/g;->a:Ll9/d;

    .line 11
    .line 12
    iput-object p3, p0, Lk9/g;->b:Ll9/e;

    .line 13
    .line 14
    iput-object p4, p0, Lk9/g;->h:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public A()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/FolderClosedException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/i;->o:Lk9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk9/g;->A()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getSize()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 2
    .line 3
    iget v0, v0, Ll9/d;->f:I

    .line 4
    .line 5
    return v0
.end method

.method public isExpunged()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/i;->o:Lk9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljavax/mail/Message;->isExpunged()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public n()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessageRemovedException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/i;->o:Lk9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk9/g;->n()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public r()I
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/i;->o:Lk9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk9/g;->r()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public declared-synchronized setFlags(Ljavax/mail/Flags;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance p1, Ljavax/mail/MethodNotSupportedException;

    .line 3
    .line 4
    const-string p2, "Cannot set flags on this nested message"

    .line 5
    .line 6
    invoke-direct {p1, p2}, Ljavax/mail/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0

    .line 12
    throw p1
.end method

.method public t()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/i;->o:Lk9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk9/g;->t()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public v()Ll9/i;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;,
            Ljavax/mail/FolderClosedException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/i;->o:Lk9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk9/g;->v()Ll9/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public w()I
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/i;->o:Lk9/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lk9/g;->w()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

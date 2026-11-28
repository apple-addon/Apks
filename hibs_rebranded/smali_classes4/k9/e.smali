.class public Lk9/e;
.super Ljavax/mail/Folder;
.source "SourceFile"

# interfaces
.implements Ljavax/mail/UIDFolder;
.implements Lj9/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk9/e$t;,
        Lk9/e$u;
    }
.end annotation


# static fields
.field public static final C:C = '\uffff'

.field public static final D:I = 0x0

.field public static final E:I = 0x1

.field public static final F:I = 0x2

.field public static final synthetic G:Z


# instance fields
.field public A:Ljava/io/PrintStream;

.field public B:Z

.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:I

.field public d:C

.field public e:Ljavax/mail/Flags;

.field public f:Ljavax/mail/Flags;

.field public g:Z

.field public h:Z

.field public i:[Ljava/lang/String;

.field public j:Ll9/i;

.field public k:Ljava/util/Vector;

.field public l:Ljava/lang/Object;

.field public m:Ljava/util/Hashtable;

.field public n:Z

.field public o:Z

.field public p:I

.field public r:I

.field public s:I

.field public t:I

.field public u:J

.field public v:J

.field public w:Z

.field public x:Ll9/v;

.field public y:J

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;CLk9/k;)V
    .locals 4

    .line 1
    invoke-direct {p0, p3}, Ljavax/mail/Folder;-><init>(Ljavax/mail/Store;)V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lk9/e;->g:Z

    .line 3
    iput-boolean v0, p0, Lk9/e;->h:Z

    .line 4
    iput-boolean v0, p0, Lk9/e;->n:Z

    const/4 v1, 0x1

    .line 5
    iput-boolean v1, p0, Lk9/e;->o:Z

    .line 6
    iput v0, p0, Lk9/e;->p:I

    const/4 v2, -0x1

    .line 7
    iput v2, p0, Lk9/e;->r:I

    .line 8
    iput v2, p0, Lk9/e;->s:I

    .line 9
    iput v2, p0, Lk9/e;->t:I

    const-wide/16 v2, -0x1

    .line 10
    iput-wide v2, p0, Lk9/e;->u:J

    .line 11
    iput-wide v2, p0, Lk9/e;->v:J

    .line 12
    iput-boolean v1, p0, Lk9/e;->w:Z

    const/4 v2, 0x0

    .line 13
    iput-object v2, p0, Lk9/e;->x:Ll9/v;

    const-wide/16 v2, 0x0

    .line 14
    iput-wide v2, p0, Lk9/e;->y:J

    .line 15
    iput-boolean v0, p0, Lk9/e;->z:Z

    if-eqz p1, :cond_2

    .line 16
    iput-object p1, p0, Lk9/e;->a:Ljava/lang/String;

    .line 17
    iput-char p2, p0, Lk9/e;->d:C

    .line 18
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 19
    invoke-virtual {p3}, Lk9/k;->l()Ljavax/mail/Session;

    move-result-object p1

    invoke-virtual {p1}, Ljavax/mail/Session;->getDebug()Z

    move-result p1

    iput-boolean p1, p0, Lk9/e;->z:Z

    .line 20
    invoke-virtual {p3}, Lk9/k;->g()Z

    move-result p1

    iput-boolean p1, p0, Lk9/e;->B:Z

    .line 21
    invoke-virtual {p3}, Lk9/k;->l()Ljavax/mail/Session;

    move-result-object p1

    invoke-virtual {p1}, Ljavax/mail/Session;->getDebugOut()Ljava/io/PrintStream;

    move-result-object p1

    iput-object p1, p0, Lk9/e;->A:Ljava/io/PrintStream;

    if-nez p1, :cond_0

    .line 22
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    iput-object p1, p0, Lk9/e;->A:Ljava/io/PrintStream;

    .line 23
    :cond_0
    iput-boolean v0, p0, Lk9/e;->h:Z

    const p1, 0xffff

    if-eq p2, p1, :cond_1

    if-eqz p2, :cond_1

    .line 24
    iget-object p1, p0, Lk9/e;->a:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->indexOf(I)I

    move-result p1

    if-lez p1, :cond_1

    .line 25
    iget-object p2, p0, Lk9/e;->a:Ljava/lang/String;

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    sub-int/2addr p2, v1

    if-ne p1, p2, :cond_1

    .line 26
    iget-object p2, p0, Lk9/e;->a:Ljava/lang/String;

    invoke-virtual {p2, v0, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lk9/e;->a:Ljava/lang/String;

    .line 27
    iput-boolean v1, p0, Lk9/e;->h:Z

    :cond_1
    return-void

    .line 28
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Folder name is null"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;CLk9/k;Z)V
    .locals 0

    .line 29
    invoke-direct {p0, p1, p2, p3}, Lk9/e;-><init>(Ljava/lang/String;CLk9/k;)V

    .line 30
    iput-boolean p4, p0, Lk9/e;->h:Z

    return-void
.end method

.method public constructor <init>(Ll9/n;Lk9/k;)V
    .locals 2

    .line 31
    iget-object v0, p1, Ll9/n;->a:Ljava/lang/String;

    iget-char v1, p1, Ll9/n;->b:C

    invoke-direct {p0, v0, v1, p2}, Lk9/e;-><init>(Ljava/lang/String;CLk9/k;)V

    .line 32
    iget-boolean p2, p1, Ll9/n;->c:Z

    if-eqz p2, :cond_0

    .line 33
    iget p2, p0, Lk9/e;->c:I

    or-int/lit8 p2, p2, 0x2

    iput p2, p0, Lk9/e;->c:I

    .line 34
    :cond_0
    iget-boolean p2, p1, Ll9/n;->d:Z

    const/4 v0, 0x1

    if-eqz p2, :cond_1

    .line 35
    iget p2, p0, Lk9/e;->c:I

    or-int/2addr p2, v0

    iput p2, p0, Lk9/e;->c:I

    .line 36
    :cond_1
    iput-boolean v0, p0, Lk9/e;->g:Z

    .line 37
    iget-object p1, p1, Ll9/n;->f:[Ljava/lang/String;

    iput-object p1, p0, Lk9/e;->i:[Ljava/lang/String;

    return-void
.end method

.method public static synthetic b(Lk9/e;)Ll9/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/e;->C()Ll9/v;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lk9/e;)I
    .locals 0

    .line 1
    iget p0, p0, Lk9/e;->p:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Lk9/e;I)V
    .locals 0

    .line 1
    iput p1, p0, Lk9/e;->p:I

    .line 2
    .line 3
    return-void
.end method

.method private i()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lk9/e;->n:Z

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
    const-string v1, "This operation is not allowed on an open folder"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method


# virtual methods
.method public final A()Ll9/i;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/e;->S()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 5
    .line 6
    return-object v0
.end method

.method public B()[Ljavax/mail/Quota;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/e$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lk9/e$c;-><init>(Lk9/e;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "QUOTA not supported"

    .line 7
    .line 8
    invoke-virtual {p0, v1, v0}, Lk9/e;->s(Ljava/lang/String;Lk9/e$u;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, [Ljavax/mail/Quota;

    .line 13
    .line 14
    return-object v0
.end method

.method public final C()Ll9/v;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 2
    .line 3
    check-cast v0, Lk9/k;

    .line 4
    .line 5
    invoke-virtual {v0}, Lk9/k;->m()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lk9/e;->x:Ll9/v;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v1

    .line 19
    iget-wide v3, p0, Lk9/e;->y:J

    .line 20
    .line 21
    sub-long/2addr v1, v3

    .line 22
    int-to-long v3, v0

    .line 23
    cmp-long v5, v1, v3

    .line 24
    .line 25
    if-gez v5, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lk9/e;->x:Ll9/v;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->D()Ll9/i;

    .line 32
    .line 33
    .line 34
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 35
    :try_start_1
    iget-object v3, p0, Lk9/e;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v2, v3, v1}, Ll9/i;->L0(Ljava/lang/String;[Ljava/lang/String;)Ll9/v;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-lez v0, :cond_1

    .line 42
    .line 43
    iput-object v1, p0, Lk9/e;->x:Ll9/v;

    .line 44
    .line 45
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    iput-wide v3, p0, Lk9/e;->y:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    move-object v1, v2

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    :goto_0
    invoke-virtual {p0, v2}, Lk9/e;->M(Ll9/i;)V

    .line 56
    .line 57
    .line 58
    return-object v1

    .line 59
    :catchall_1
    move-exception v0

    .line 60
    :goto_1
    invoke-virtual {p0, v1}, Lk9/e;->M(Ll9/i;)V

    .line 61
    .line 62
    .line 63
    throw v0
.end method

.method public declared-synchronized D()Ll9/i;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/e;->B:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lk9/e;->A:Ljava/io/PrintStream;

    .line 7
    .line 8
    const-string v1, "DEBUG: getStoreProtocol() - borrowing a connection"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 17
    .line 18
    check-cast v0, Lk9/k;

    .line 19
    .line 20
    invoke-virtual {v0}, Lk9/k;->n()Ll9/i;

    .line 21
    .line 22
    .line 23
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    monitor-exit p0

    .line 25
    return-object v0

    .line 26
    :goto_1
    monitor-exit p0

    .line 27
    throw v0
.end method

.method public declared-synchronized E()J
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
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-wide v0, p0, Lk9/e;->v:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-wide v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    goto :goto_6

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :try_start_1
    invoke-virtual {p0}, Lk9/e;->D()Ll9/i;

    .line 14
    .line 15
    .line 16
    move-result-object v1
    :try_end_1
    .catch Lj9/d; {:try_start_1 .. :try_end_1} :catch_5
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_4
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 17
    const/4 v2, 0x1

    .line 18
    :try_start_2
    new-array v2, v2, [Ljava/lang/String;

    .line 19
    .line 20
    const-string v3, "UIDNEXT"

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    aput-object v3, v2, v4

    .line 24
    .line 25
    iget-object v3, p0, Lk9/e;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v3, v2}, Ll9/i;->L0(Ljava/lang/String;[Ljava/lang/String;)Ll9/v;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_2
    .catch Lj9/d; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 31
    :goto_0
    :try_start_3
    invoke-virtual {p0, v1}, Lk9/e;->M(Ll9/i;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_3

    .line 35
    :catchall_1
    move-exception v0

    .line 36
    goto :goto_5

    .line 37
    :catch_0
    move-exception v0

    .line 38
    goto :goto_1

    .line 39
    :catch_1
    move-exception v2

    .line 40
    goto :goto_2

    .line 41
    :catch_2
    move-exception v0

    .line 42
    goto :goto_4

    .line 43
    :catchall_2
    move-exception v1

    .line 44
    move-object v5, v1

    .line 45
    move-object v1, v0

    .line 46
    move-object v0, v5

    .line 47
    goto :goto_5

    .line 48
    :catch_3
    move-exception v1

    .line 49
    move-object v5, v1

    .line 50
    move-object v1, v0

    .line 51
    move-object v0, v5

    .line 52
    :goto_1
    :try_start_4
    new-instance v2, Ljavax/mail/MessagingException;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-direct {v2, v3, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 59
    .line 60
    .line 61
    throw v2

    .line 62
    :catch_4
    move-exception v2

    .line 63
    move-object v1, v0

    .line 64
    :goto_2
    invoke-virtual {p0, v2}, Lk9/e;->R(Lj9/g;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :goto_3
    :try_start_5
    iget-wide v0, v0, Ll9/v;->d:J
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 69
    .line 70
    monitor-exit p0

    .line 71
    return-wide v0

    .line 72
    :catch_5
    move-exception v1

    .line 73
    move-object v5, v1

    .line 74
    move-object v1, v0

    .line 75
    move-object v0, v5

    .line 76
    :goto_4
    :try_start_6
    new-instance v2, Ljavax/mail/MessagingException;

    .line 77
    .line 78
    const-string v3, "Cannot obtain UIDNext"

    .line 79
    .line 80
    invoke-direct {v2, v3, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 81
    .line 82
    .line 83
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 84
    :goto_5
    :try_start_7
    invoke-virtual {p0, v1}, Lk9/e;->M(Ll9/i;)V

    .line 85
    .line 86
    .line 87
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 88
    :goto_6
    monitor-exit p0

    .line 89
    throw v0
.end method

.method public F([Lj9/m;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-lt v0, v1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    aget-object v1, p1, v0

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lk9/e;->a(Lj9/m;)V

    .line 11
    .line 12
    .line 13
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    goto :goto_0
.end method

.method public G()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->l()V

    .line 3
    .line 4
    .line 5
    const-string v0, "IDLE not supported"

    .line 6
    .line 7
    new-instance v1, Lk9/e$j;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lk9/e$j;-><init>(Lk9/e;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0, v1}, Lk9/e;->s(Ljava/lang/String;Lk9/e$u;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_5

    .line 28
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    :goto_0
    iget-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 30
    .line 31
    invoke-virtual {v0}, Ll9/i;->A0()Lj9/m;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :try_start_1
    iget-object v1, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 36
    .line 37
    monitor-enter v1
    :try_end_1
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_1

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    :try_start_2
    iget-object v2, p0, Lk9/e;->j:Ll9/i;

    .line 41
    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-virtual {v2, v0}, Ll9/i;->y0(Lj9/m;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    monitor-exit v1

    .line 52
    goto :goto_0

    .line 53
    :catchall_1
    move-exception v0

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    :goto_1
    const/4 v0, 0x0

    .line 56
    iput v0, p0, Lk9/e;->p:I

    .line 57
    .line 58
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 61
    .line 62
    .line 63
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 65
    .line 66
    check-cast v0, Lk9/k;

    .line 67
    .line 68
    invoke-virtual {v0}, Lk9/k;->i()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-lez v0, :cond_3

    .line 73
    .line 74
    int-to-long v0, v0

    .line 75
    :try_start_3
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0

    .line 76
    .line 77
    .line 78
    :catch_0
    :cond_3
    return-void

    .line 79
    :goto_2
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 80
    :try_start_5
    throw v0
    :try_end_5
    .catch Lj9/g; {:try_start_5 .. :try_end_5} :catch_2
    .catch Lj9/l; {:try_start_5 .. :try_end_5} :catch_1

    .line 81
    :catch_1
    move-exception v0

    .line 82
    goto :goto_3

    .line 83
    :catch_2
    move-exception v0

    .line 84
    goto :goto_4

    .line 85
    :goto_3
    new-instance v1, Ljavax/mail/MessagingException;

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-direct {v1, v2, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 92
    .line 93
    .line 94
    throw v1

    .line 95
    :goto_4
    invoke-virtual {p0, v0}, Lk9/e;->R(Lj9/g;)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :goto_5
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 100
    throw v0
.end method

.method public final H()Z
    .locals 1

    .line 1
    iget v0, p0, Lk9/e;->c:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final I(Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lk9/e;->j:Ll9/i;

    .line 6
    .line 7
    invoke-virtual {v2}, Lj9/k;->g()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    sub-long/2addr v0, v2

    .line 12
    const-wide/16 v2, 0x3e8

    .line 13
    .line 14
    cmp-long v4, v0, v2

    .line 15
    .line 16
    if-lez v4, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lk9/e;->S()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 22
    .line 23
    invoke-virtual {v0}, Ll9/i;->s0()V

    .line 24
    .line 25
    .line 26
    :cond_0
    if-eqz p1, :cond_2

    .line 27
    .line 28
    iget-object p1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 29
    .line 30
    check-cast p1, Lk9/k;

    .line 31
    .line 32
    invoke-virtual {p1}, Lk9/k;->q()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    :try_start_0
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 40
    .line 41
    check-cast v0, Lk9/k;

    .line 42
    .line 43
    invoke-virtual {v0}, Lk9/k;->n()Ll9/i;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    invoke-virtual {p1}, Lj9/k;->g()J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    sub-long/2addr v0, v4

    .line 56
    cmp-long v4, v0, v2

    .line 57
    .line 58
    if-lez v4, :cond_1

    .line 59
    .line 60
    invoke-virtual {p1}, Ll9/i;->s0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    :goto_0
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 67
    .line 68
    check-cast v0, Lk9/k;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, Lk9/k;->w(Ll9/i;)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :goto_1
    iget-object v1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 75
    .line 76
    check-cast v1, Lk9/k;

    .line 77
    .line 78
    invoke-virtual {v1, p1}, Lk9/k;->w(Ll9/i;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_2
    :goto_2
    return-void
.end method

.method public J(Ljava/lang/String;)[Lk9/n;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/e$g;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lk9/e$g;-><init>(Lk9/e;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "ACL not supported"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lk9/e;->s(Ljava/lang/String;Lk9/e$u;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, [Lk9/n;

    .line 13
    .line 14
    return-object p1
.end method

.method public K()Lk9/n;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/e$h;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lk9/e$h;-><init>(Lk9/e;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "ACL not supported"

    .line 7
    .line 8
    invoke-virtual {p0, v1, v0}, Lk9/e;->s(Ljava/lang/String;Lk9/e$u;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lk9/n;

    .line 13
    .line 14
    return-object v0
.end method

.method public final L(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lj9/k;->m(Lj9/n;)V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 11
    .line 12
    check-cast p1, Lk9/k;

    .line 13
    .line 14
    iget-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 15
    .line 16
    invoke-virtual {p1, p0, v0}, Lk9/k;->v(Lk9/e;Ll9/i;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 21
    .line 22
    check-cast p1, Lk9/k;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, p0, v0}, Lk9/k;->v(Lk9/e;Ll9/i;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public declared-synchronized M(Ll9/i;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 7
    .line 8
    check-cast v0, Lk9/k;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lk9/k;->w(Ll9/i;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :goto_1
    monitor-exit p0

    .line 19
    throw p1
.end method

.method public N(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/e$f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lk9/e$f;-><init>(Lk9/e;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "ACL not supported"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lk9/e;->s(Ljava/lang/String;Lk9/e$u;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public O(Lk9/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x2d

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lk9/e;->P(Lk9/a;C)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final P(Lk9/a;C)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/e$i;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2, p1}, Lk9/e$i;-><init>(Lk9/e;CLk9/a;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "ACL not supported"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lk9/e;->s(Ljava/lang/String;Lk9/e$u;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public Q(Ljavax/mail/Quota;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/e$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lk9/e$d;-><init>(Lk9/e;Ljavax/mail/Quota;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "QUOTA not supported"

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Lk9/e;->s(Ljava/lang/String;Lk9/e$u;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final declared-synchronized R(Lj9/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/FolderClosedException;,
            Ljavax/mail/StoreClosedException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Lj9/g;->b()Lj9/k;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lk9/e;->j:Ll9/i;

    .line 11
    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    iget-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    iget-boolean v0, p0, Lk9/e;->o:Z

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    :cond_1
    new-instance v0, Ljavax/mail/FolderClosedException;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :cond_2
    new-instance v0, Ljavax/mail/StoreClosedException;

    .line 36
    .line 37
    iget-object v1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-direct {v0, v1, p1}, Ljavax/mail/StoreClosedException;-><init>(Ljavax/mail/Store;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    :goto_1
    monitor-exit p0

    .line 48
    throw p1
.end method

.method public S()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    :goto_0
    iget v0, p0, Lk9/e;->p:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 10
    .line 11
    invoke-virtual {v0}, Ll9/i;->g0()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    iput v0, p0, Lk9/e;->p:I

    .line 16
    .line 17
    :cond_1
    :try_start_0
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    nop

    .line 24
    goto :goto_0
.end method

.method public a(Lj9/m;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p1}, Lj9/m;->i()Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lj9/m;->h()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lj9/m;->e()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Lj9/m;->f()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    :cond_0
    iget-object v2, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 28
    .line 29
    check-cast v2, Lk9/k;

    .line 30
    .line 31
    invoke-virtual {v2, p1}, Lk9/k;->o(Lj9/m;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p1}, Lj9/m;->f()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    iget-boolean p1, p0, Lk9/e;->n:Z

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Lk9/e;->n(Z)V

    .line 45
    .line 46
    .line 47
    :cond_2
    return-void

    .line 48
    :cond_3
    invoke-virtual {p1}, Lj9/m;->i()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_4

    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    invoke-virtual {p1}, Lj9/m;->l()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_5

    .line 60
    .line 61
    return-void

    .line 62
    :cond_5
    instance-of v2, p1, Ll9/j;

    .line 63
    .line 64
    if-nez v2, :cond_6

    .line 65
    .line 66
    iget-object v0, p0, Lk9/e;->A:Ljava/io/PrintStream;

    .line 67
    .line 68
    new-instance v1, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    const-string v2, "UNEXPECTED RESPONSE : "

    .line 71
    .line 72
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Lj9/m;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lk9/e;->A:Ljava/io/PrintStream;

    .line 90
    .line 91
    const-string v0, "CONTACT javamail@sun.com"

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_6
    check-cast p1, Ll9/j;

    .line 98
    .line 99
    const-string v2, "EXISTS"

    .line 100
    .line 101
    invoke-virtual {p1, v2}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_9

    .line 106
    .line 107
    invoke-virtual {p1}, Ll9/j;->F()I

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    iget v2, p0, Lk9/e;->t:I

    .line 112
    .line 113
    if-gt p1, v2, :cond_7

    .line 114
    .line 115
    return-void

    .line 116
    :cond_7
    sub-int v2, p1, v2

    .line 117
    .line 118
    new-array v3, v2, [Ljavax/mail/Message;

    .line 119
    .line 120
    :goto_0
    if-lt v0, v2, :cond_8

    .line 121
    .line 122
    invoke-virtual {p0, v3}, Ljavax/mail/Folder;->notifyMessageAddedListeners([Ljavax/mail/Message;)V

    .line 123
    .line 124
    .line 125
    goto/16 :goto_3

    .line 126
    .line 127
    :cond_8
    new-instance p1, Lk9/g;

    .line 128
    .line 129
    iget v4, p0, Lk9/e;->r:I

    .line 130
    .line 131
    add-int/2addr v4, v1

    .line 132
    iput v4, p0, Lk9/e;->r:I

    .line 133
    .line 134
    iget v5, p0, Lk9/e;->t:I

    .line 135
    .line 136
    add-int/2addr v5, v1

    .line 137
    iput v5, p0, Lk9/e;->t:I

    .line 138
    .line 139
    invoke-direct {p1, p0, v4, v5}, Lk9/g;-><init>(Lk9/e;II)V

    .line 140
    .line 141
    .line 142
    aput-object p1, v3, v0

    .line 143
    .line 144
    iget-object v4, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 145
    .line 146
    invoke-virtual {v4, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    add-int/2addr v0, v1

    .line 150
    goto :goto_0

    .line 151
    :cond_9
    const-string v2, "EXPUNGE"

    .line 152
    .line 153
    invoke-virtual {p1, v2}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-eqz v2, :cond_c

    .line 158
    .line 159
    invoke-virtual {p1}, Ll9/j;->F()I

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    invoke-virtual {p0, p1}, Lk9/e;->z(I)Lk9/g;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v2, v1}, Lk9/g;->setExpunged(Z)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2}, Ljavax/mail/Message;->getMessageNumber()I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    :goto_1
    iget v3, p0, Lk9/e;->r:I

    .line 175
    .line 176
    if-lt p1, v3, :cond_a

    .line 177
    .line 178
    iget p1, p0, Lk9/e;->t:I

    .line 179
    .line 180
    sub-int/2addr p1, v1

    .line 181
    iput p1, p0, Lk9/e;->t:I

    .line 182
    .line 183
    iget-boolean p1, p0, Lk9/e;->w:Z

    .line 184
    .line 185
    if-eqz p1, :cond_e

    .line 186
    .line 187
    new-array p1, v1, [Ljavax/mail/Message;

    .line 188
    .line 189
    aput-object v2, p1, v0

    .line 190
    .line 191
    invoke-virtual {p0, v0, p1}, Ljavax/mail/Folder;->notifyMessageRemovedListeners(Z[Ljavax/mail/Message;)V

    .line 192
    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_a
    iget-object v3, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 196
    .line 197
    invoke-virtual {v3, p1}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    check-cast v3, Lk9/g;

    .line 202
    .line 203
    invoke-virtual {v3}, Ljavax/mail/Message;->isExpunged()Z

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    if-eqz v4, :cond_b

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_b
    invoke-virtual {v3}, Lk9/g;->w()I

    .line 211
    .line 212
    .line 213
    move-result v4

    .line 214
    sub-int/2addr v4, v1

    .line 215
    invoke-virtual {v3, v4}, Lk9/g;->I(I)V

    .line 216
    .line 217
    .line 218
    :goto_2
    add-int/2addr p1, v1

    .line 219
    goto :goto_1

    .line 220
    :cond_c
    const-string v0, "FETCH"

    .line 221
    .line 222
    invoke-virtual {p1, v0}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    if-eqz v0, :cond_d

    .line 227
    .line 228
    check-cast p1, Ll9/g;

    .line 229
    .line 230
    const-class v0, Ljavax/mail/Flags;

    .line 231
    .line 232
    invoke-virtual {p1, v0}, Ll9/g;->K(Ljava/lang/Class;)Ll9/m;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Ljavax/mail/Flags;

    .line 237
    .line 238
    if-eqz v0, :cond_e

    .line 239
    .line 240
    invoke-virtual {p1}, Ll9/j;->F()I

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    invoke-virtual {p0, p1}, Lk9/e;->z(I)Lk9/g;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    if-eqz p1, :cond_e

    .line 249
    .line 250
    invoke-virtual {p1, v0}, Lk9/g;->e(Ljavax/mail/Flags;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, v1, p1}, Ljavax/mail/Folder;->notifyMessageChangedListeners(ILjavax/mail/Message;)V

    .line 254
    .line 255
    .line 256
    goto :goto_3

    .line 257
    :cond_d
    const-string v0, "RECENT"

    .line 258
    .line 259
    invoke-virtual {p1, v0}, Ll9/j;->G(Ljava/lang/String;)Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-eqz v0, :cond_e

    .line 264
    .line 265
    invoke-virtual {p1}, Ll9/j;->F()I

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    iput p1, p0, Lk9/e;->s:I

    .line 270
    .line 271
    :cond_e
    :goto_3
    return-void
.end method

.method public declared-synchronized appendMessages([Ljavax/mail/Message;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->j()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 6
    .line 7
    check-cast v0, Lk9/k;

    .line 8
    .line 9
    invoke-virtual {v0}, Lk9/k;->f()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    array-length v3, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-lt v2, v3, :cond_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :cond_0
    :try_start_1
    aget-object v3, p1, v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    :try_start_2
    new-instance v4, Lk9/m;

    .line 23
    .line 24
    invoke-interface {v3}, Ljavax/mail/Part;->getSize()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-le v5, v0, :cond_1

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v5, v0

    .line 33
    :goto_1
    invoke-direct {v4, v3, v5}, Lk9/m;-><init>(Ljavax/mail/Message;I)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljavax/mail/MessageRemovedException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    .line 35
    .line 36
    :try_start_3
    invoke-virtual {v3}, Ljavax/mail/Message;->getReceivedDate()Ljava/util/Date;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    if-nez v5, :cond_2

    .line 41
    .line 42
    invoke-virtual {v3}, Ljavax/mail/Message;->getSentDate()Ljava/util/Date;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    goto :goto_2

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_5

    .line 49
    :cond_2
    :goto_2
    invoke-virtual {v3}, Ljavax/mail/Message;->getFlags()Ljavax/mail/Flags;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    new-instance v6, Lk9/e$a;

    .line 54
    .line 55
    invoke-direct {v6, p0, v3, v5, v4}, Lk9/e$a;-><init>(Lk9/e;Ljavax/mail/Flags;Ljava/util/Date;Lk9/m;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v6}, Lk9/e;->p(Lk9/e$u;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    goto :goto_3

    .line 62
    :catch_0
    move-exception p1

    .line 63
    goto :goto_4

    .line 64
    :catch_1
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :goto_4
    new-instance v0, Ljavax/mail/MessagingException;

    .line 68
    .line 69
    const-string v1, "IOException while appending messages"

    .line 70
    .line 71
    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 72
    .line 73
    .line 74
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 75
    :goto_5
    monitor-exit p0

    .line 76
    throw p1
.end method

.method public declared-synchronized close(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0, p1, v0}, Lk9/e;->o(ZZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    monitor-exit p0

    .line 10
    throw p1
.end method

.method public declared-synchronized copyMessages([Ljavax/mail/Message;Ljavax/mail/Folder;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->l()V

    .line 3
    .line 4
    .line 5
    array-length v0, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    invoke-virtual {p2}, Ljavax/mail/Folder;->getStore()Ljavax/mail/Store;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 15
    .line 16
    if-ne v0, v1, :cond_3

    .line 17
    .line 18
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 19
    .line 20
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 21
    :try_start_2
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-static {p1, v2}, Lk9/o;->a([Ljavax/mail/Message;Lk9/o$a;)[Ll9/p;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p2}, Ljavax/mail/Folder;->getFullName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, p1, v2}, Ll9/i;->B([Ll9/p;Ljava/lang/String;)V
    :try_end_2
    .catch Lj9/f; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    .line 38
    .line 39
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 40
    goto :goto_4

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_3

    .line 43
    :catch_0
    move-exception p1

    .line 44
    goto :goto_0

    .line 45
    :catch_1
    move-exception p1

    .line 46
    goto :goto_1

    .line 47
    :catch_2
    move-exception p1

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    :try_start_4
    new-instance p1, Ljavax/mail/MessageRemovedException;

    .line 50
    .line 51
    const-string v1, "Messages have been removed"

    .line 52
    .line 53
    invoke-direct {p1, v1}, Ljavax/mail/MessageRemovedException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
    :try_end_4
    .catch Lj9/f; {:try_start_4 .. :try_end_4} :catch_2
    .catch Lj9/g; {:try_start_4 .. :try_end_4} :catch_1
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 57
    :goto_0
    :try_start_5
    new-instance p2, Ljavax/mail/MessagingException;

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-direct {p2, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 64
    .line 65
    .line 66
    throw p2

    .line 67
    :goto_1
    new-instance p2, Ljavax/mail/FolderClosedException;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-direct {p2, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p2

    .line 77
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-string v2, "TRYCREATE"

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const/4 v2, -0x1

    .line 88
    if-eq v1, v2, :cond_2

    .line 89
    .line 90
    new-instance p1, Ljavax/mail/FolderNotFoundException;

    .line 91
    .line 92
    new-instance v1, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-virtual {p2}, Ljavax/mail/Folder;->getFullName()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const-string v2, " does not exist"

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-direct {p1, p2, v1}, Ljavax/mail/FolderNotFoundException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p1

    .line 118
    :cond_2
    new-instance p2, Ljavax/mail/MessagingException;

    .line 119
    .line 120
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-direct {p2, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 125
    .line 126
    .line 127
    throw p2

    .line 128
    :goto_3
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 129
    :try_start_6
    throw p1

    .line 130
    :catchall_1
    move-exception p1

    .line 131
    goto :goto_5

    .line 132
    :cond_3
    invoke-super {p0, p1, p2}, Ljavax/mail/Folder;->copyMessages([Ljavax/mail/Message;Ljavax/mail/Folder;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 133
    .line 134
    .line 135
    :goto_4
    monitor-exit p0

    .line 136
    return-void

    .line 137
    :goto_5
    monitor-exit p0

    .line 138
    throw p1
.end method

.method public declared-synchronized create(I)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    and-int/lit8 v0, p1, 0x1

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->getSeparator()C

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    new-instance v2, Lk9/e$p;

    .line 16
    .line 17
    invoke-direct {v2, p0, p1, v0}, Lk9/e$p;-><init>(Lk9/e;IC)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v2}, Lk9/e;->q(Lk9/e$u;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    monitor-exit p0

    .line 27
    return v1

    .line 28
    :cond_1
    :try_start_1
    invoke-virtual {p0}, Lk9/e;->exists()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    invoke-virtual {p0, v0}, Ljavax/mail/Folder;->notifyFolderListeners(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    .line 38
    :cond_2
    monitor-exit p0

    .line 39
    return p1

    .line 40
    :goto_1
    monitor-exit p0

    .line 41
    throw p1
.end method

.method public declared-synchronized delete(Z)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lk9/e;->i()V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Ljavax/mail/Folder;->list()[Ljavax/mail/Folder;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    array-length v3, v1

    .line 14
    if-lt v2, v3, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    aget-object v3, v1, v2

    .line 18
    .line 19
    invoke-virtual {v3, p1}, Ljavax/mail/Folder;->delete(Z)Z

    .line 20
    .line 21
    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    :goto_1
    new-instance p1, Lk9/e$r;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lk9/e$r;-><init>(Lk9/e;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lk9/e;->q(Lk9/e$u;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    monitor-exit p0

    .line 39
    return v0

    .line 40
    :cond_2
    :try_start_1
    iput-boolean v0, p0, Lk9/e;->g:Z

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    iput-object p1, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 44
    .line 45
    const/4 p1, 0x2

    .line 46
    invoke-virtual {p0, p1}, Ljavax/mail/Folder;->notifyFolderListeners(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    .line 48
    .line 49
    monitor-exit p0

    .line 50
    const/4 p1, 0x1

    .line 51
    return p1

    .line 52
    :goto_2
    monitor-exit p0

    .line 53
    throw p1
.end method

.method public e(Lk9/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lk9/e;->P(Lk9/a;C)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public declared-synchronized exists()Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/e;->h:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-char v0, p0, Lk9/e;->d:C

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    iget-object v1, p0, Lk9/e;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-char v1, p0, Lk9/e;->d:C

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    iget-object v0, p0, Lk9/e;->a:Ljava/lang/String;

    .line 34
    .line 35
    :goto_0
    new-instance v1, Lk9/e$k;

    .line 36
    .line 37
    invoke-direct {v1, p0, v0}, Lk9/e$k;-><init>(Lk9/e;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lk9/e;->p(Lk9/e$u;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, [Ll9/n;

    .line 45
    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    invoke-virtual {p0, v1, v0}, Lk9/e;->v([Ll9/n;Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    aget-object v2, v1, v0

    .line 53
    .line 54
    iget-object v3, v2, Ll9/n;->a:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v3, p0, Lk9/e;->a:Ljava/lang/String;

    .line 57
    .line 58
    iget-char v2, v2, Ll9/n;->b:C

    .line 59
    .line 60
    iput-char v2, p0, Lk9/e;->d:C

    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    iget-char v3, p0, Lk9/e;->d:C

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    const/4 v5, 0x1

    .line 70
    if-eqz v3, :cond_1

    .line 71
    .line 72
    if-lez v2, :cond_1

    .line 73
    .line 74
    iget-object v3, p0, Lk9/e;->a:Ljava/lang/String;

    .line 75
    .line 76
    sub-int/2addr v2, v5

    .line 77
    invoke-virtual {v3, v2}, Ljava/lang/String;->charAt(I)C

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    iget-char v6, p0, Lk9/e;->d:C

    .line 82
    .line 83
    if-ne v3, v6, :cond_1

    .line 84
    .line 85
    iget-object v3, p0, Lk9/e;->a:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    iput-object v2, p0, Lk9/e;->a:Ljava/lang/String;

    .line 92
    .line 93
    :cond_1
    iput v4, p0, Lk9/e;->c:I

    .line 94
    .line 95
    aget-object v0, v1, v0

    .line 96
    .line 97
    iget-boolean v1, v0, Ll9/n;->c:Z

    .line 98
    .line 99
    if-eqz v1, :cond_2

    .line 100
    .line 101
    const/4 v1, 0x2

    .line 102
    iput v1, p0, Lk9/e;->c:I

    .line 103
    .line 104
    :cond_2
    iget-boolean v1, v0, Ll9/n;->d:Z

    .line 105
    .line 106
    if-eqz v1, :cond_3

    .line 107
    .line 108
    iget v1, p0, Lk9/e;->c:I

    .line 109
    .line 110
    or-int/2addr v1, v5

    .line 111
    iput v1, p0, Lk9/e;->c:I

    .line 112
    .line 113
    :cond_3
    iput-boolean v5, p0, Lk9/e;->g:Z

    .line 114
    .line 115
    iget-object v0, v0, Ll9/n;->f:[Ljava/lang/String;

    .line 116
    .line 117
    iput-object v0, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_4
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 121
    .line 122
    iput-boolean v0, p0, Lk9/e;->g:Z

    .line 123
    .line 124
    const/4 v0, 0x0

    .line 125
    iput-object v0, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 126
    .line 127
    :goto_1
    iget-boolean v0, p0, Lk9/e;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 128
    .line 129
    monitor-exit p0

    .line 130
    return v0

    .line 131
    :goto_2
    monitor-exit p0

    .line 132
    throw v0
.end method

.method public declared-synchronized expunge()[Ljavax/mail/Message;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0, v0}, Lk9/e;->u([Ljavax/mail/Message;)[Ljavax/mail/Message;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    monitor-exit p0

    .line 8
    return-object v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public declared-synchronized f([Ljavax/mail/Message;)[Ljavax/mail/Message;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->l()V

    .line 3
    .line 4
    .line 5
    array-length v0, p1

    .line 6
    new-array v0, v0, [Ljavax/mail/internet/MimeMessage;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lk9/e;->h([Ljavax/mail/Message;)[Lk9/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    array-length v2, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-lt v1, v2, :cond_0

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-object v0

    .line 18
    :cond_0
    :try_start_1
    aget-object v2, p1, v1

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    iget-wide v3, v2, Lk9/b;->a:J

    .line 23
    .line 24
    iget-wide v5, p0, Lk9/e;->u:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    cmp-long v7, v3, v5

    .line 27
    .line 28
    if-nez v7, :cond_1

    .line 29
    .line 30
    :try_start_2
    iget-wide v2, v2, Lk9/b;->b:J

    .line 31
    .line 32
    invoke-virtual {p0, v2, v3}, Lk9/e;->getMessageByUID(J)Ljavax/mail/Message;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    aput-object v2, v0, v1
    :try_end_2
    .catch Ljavax/mail/MessagingException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_2

    .line 41
    :catch_0
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :goto_2
    monitor-exit p0

    .line 45
    throw p1
.end method

.method public declared-synchronized fetch([Ljavax/mail/Message;Ljavax/mail/FetchProfile;)V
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
    invoke-virtual {p0}, Lk9/e;->l()V

    .line 3
    .line 4
    .line 5
    invoke-static {p0, p1, p2}, Lk9/g;->p(Lk9/e;[Ljavax/mail/Message;Ljavax/mail/FetchProfile;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit p0

    .line 12
    throw p1
.end method

.method public g(Lk9/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x2b

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lk9/e;->P(Lk9/a;C)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public declared-synchronized getDeletedMessageCount()I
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
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lk9/e;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    monitor-exit p0

    .line 10
    const/4 v0, -0x1

    .line 11
    return v0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    goto :goto_2

    .line 14
    :cond_0
    :try_start_1
    new-instance v0, Ljavax/mail/Flags;

    .line 15
    .line 16
    invoke-direct {v0}, Ljavax/mail/Flags;-><init>()V

    .line 17
    .line 18
    .line 19
    sget-object v1, Ljavax/mail/Flags$Flag;->DELETED:Ljavax/mail/Flags$Flag;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljavax/mail/Flags;->add(Ljavax/mail/Flags$Flag;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    :try_start_2
    iget-object v1, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 25
    .line 26
    monitor-enter v1
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 27
    :try_start_3
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    new-instance v3, Ljavax/mail/search/FlagTerm;

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    invoke-direct {v3, v0, v4}, Ljavax/mail/search/FlagTerm;-><init>(Ljavax/mail/Flags;Z)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ll9/i;->E0(Ljavax/mail/search/SearchTerm;)[I

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    array-length v0, v0

    .line 42
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 43
    monitor-exit p0

    .line 44
    return v0

    .line 45
    :catchall_1
    move-exception v0

    .line 46
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 47
    :try_start_5
    throw v0
    :try_end_5
    .catch Lj9/g; {:try_start_5 .. :try_end_5} :catch_1
    .catch Lj9/l; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 48
    :catch_0
    move-exception v0

    .line 49
    goto :goto_0

    .line 50
    :catch_1
    move-exception v0

    .line 51
    goto :goto_1

    .line 52
    :goto_0
    :try_start_6
    new-instance v1, Ljavax/mail/MessagingException;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-direct {v1, v2, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 59
    .line 60
    .line 61
    throw v1

    .line 62
    :goto_1
    new-instance v1, Ljavax/mail/FolderClosedException;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-direct {v1, p0, v0}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 72
    :goto_2
    monitor-exit p0

    .line 73
    throw v0
.end method

.method public getFolder(Ljava/lang/String;)Ljavax/mail/Folder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lk9/e;->H()Z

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
    new-instance p1, Ljavax/mail/MessagingException;

    .line 13
    .line 14
    const-string v0, "Cannot contain subfolders"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lk9/e;->getSeparator()C

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    new-instance v1, Lk9/e;

    .line 25
    .line 26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    iget-object v3, p0, Lk9/e;->a:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object v2, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 48
    .line 49
    check-cast v2, Lk9/k;

    .line 50
    .line 51
    invoke-direct {v1, p1, v0, v2}, Lk9/e;-><init>(Ljava/lang/String;CLk9/k;)V

    .line 52
    .line 53
    .line 54
    return-object v1
.end method

.method public declared-synchronized getFullName()Ljava/lang/String;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk9/e;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public declared-synchronized getMessage(I)Ljavax/mail/Message;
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
    invoke-virtual {p0}, Lk9/e;->l()V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lk9/e;->m(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 9
    .line 10
    add-int/lit8 p1, p1, -0x1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljavax/mail/Message;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-object p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit p0

    .line 22
    throw p1
.end method

.method public declared-synchronized getMessageByUID(J)Ljavax/mail/Message;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->l()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    .line 4
    .line 5
    :try_start_1
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0
    :try_end_1
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 8
    :try_start_2
    new-instance v1, Ljava/lang/Long;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2}, Ljava/lang/Long;-><init>(J)V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Lk9/e;->m:Ljava/util/Hashtable;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lk9/g;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 26
    monitor-exit p0

    .line 27
    return-object v2

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    :try_start_3
    new-instance v2, Ljava/util/Hashtable;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/util/Hashtable;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v2, p0, Lk9/e;->m:Ljava/util/Hashtable;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    :cond_1
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3, p1, p2}, Ll9/i;->V(J)Ll9/w;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    iget p2, p1, Ll9/w;->a:I

    .line 49
    .line 50
    iget v3, p0, Lk9/e;->r:I

    .line 51
    .line 52
    if-gt p2, v3, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0, p2}, Lk9/e;->z(I)Lk9/g;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    iget-wide p1, p1, Ll9/w;->b:J

    .line 59
    .line 60
    invoke-virtual {v2, p1, p2}, Lk9/g;->J(J)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lk9/e;->m:Ljava/util/Hashtable;

    .line 64
    .line 65
    invoke-virtual {p1, v1, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    :cond_2
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 69
    monitor-exit p0

    .line 70
    return-object v2

    .line 71
    :goto_0
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 72
    :try_start_5
    throw p1
    :try_end_5
    .catch Lj9/g; {:try_start_5 .. :try_end_5} :catch_1
    .catch Lj9/l; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 73
    :catchall_1
    move-exception p1

    .line 74
    goto :goto_3

    .line 75
    :catch_0
    move-exception p1

    .line 76
    goto :goto_1

    .line 77
    :catch_1
    move-exception p1

    .line 78
    goto :goto_2

    .line 79
    :goto_1
    :try_start_6
    new-instance p2, Ljavax/mail/MessagingException;

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-direct {p2, v0, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 86
    .line 87
    .line 88
    throw p2

    .line 89
    :goto_2
    new-instance p2, Ljavax/mail/FolderClosedException;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-direct {p2, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 99
    :goto_3
    monitor-exit p0

    .line 100
    throw p1
.end method

.method public declared-synchronized getMessageCount()I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lk9/e;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    :try_start_1
    invoke-virtual {p0}, Lk9/e;->C()Ll9/v;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Ll9/v;->b:I
    :try_end_1
    .catch Lj9/d; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return v0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_6

    .line 19
    :catch_0
    move-exception v0

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :goto_0
    :try_start_2
    new-instance v1, Ljavax/mail/MessagingException;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-direct {v1, v2, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 30
    .line 31
    .line 32
    throw v1

    .line 33
    :goto_1
    new-instance v1, Ljavax/mail/StoreClosedException;

    .line 34
    .line 35
    iget-object v2, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {v1, v2, v0}, Ljavax/mail/StoreClosedException;-><init>(Ljavax/mail/Store;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    :catch_2
    const/4 v0, 0x0

    .line 46
    :try_start_3
    invoke-virtual {p0}, Lk9/e;->D()Ll9/i;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lk9/e;->a:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ll9/i;->H(Ljava/lang/String;)Ll9/o;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0}, Ll9/i;->y()V

    .line 57
    .line 58
    .line 59
    iget v1, v1, Ll9/o;->c:I
    :try_end_3
    .catch Lj9/l; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 60
    .line 61
    :try_start_4
    invoke-virtual {p0, v0}, Lk9/e;->M(Ll9/i;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 62
    .line 63
    .line 64
    monitor-exit p0

    .line 65
    return v1

    .line 66
    :catchall_1
    move-exception v1

    .line 67
    goto :goto_2

    .line 68
    :catch_3
    move-exception v1

    .line 69
    :try_start_5
    new-instance v2, Ljavax/mail/MessagingException;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 76
    .line 77
    .line 78
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 79
    :goto_2
    :try_start_6
    invoke-virtual {p0, v0}, Lk9/e;->M(Ll9/i;)V

    .line 80
    .line 81
    .line 82
    throw v1

    .line 83
    :cond_0
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 84
    .line 85
    monitor-enter v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 86
    const/4 v1, 0x1

    .line 87
    :try_start_7
    invoke-virtual {p0, v1}, Lk9/e;->I(Z)V

    .line 88
    .line 89
    .line 90
    iget v1, p0, Lk9/e;->r:I
    :try_end_7
    .catch Lj9/g; {:try_start_7 .. :try_end_7} :catch_5
    .catch Lj9/l; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 91
    .line 92
    :try_start_8
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 93
    monitor-exit p0

    .line 94
    return v1

    .line 95
    :catchall_2
    move-exception v1

    .line 96
    goto :goto_5

    .line 97
    :catch_4
    move-exception v1

    .line 98
    goto :goto_3

    .line 99
    :catch_5
    move-exception v1

    .line 100
    goto :goto_4

    .line 101
    :goto_3
    :try_start_9
    new-instance v2, Ljavax/mail/MessagingException;

    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 108
    .line 109
    .line 110
    throw v2

    .line 111
    :goto_4
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v2, p0, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v2

    .line 121
    :goto_5
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 122
    :try_start_a
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 123
    :goto_6
    monitor-exit p0

    .line 124
    throw v0
.end method

.method public declared-synchronized getMessagesByUID(JJ)[Ljavax/mail/Message;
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
    invoke-virtual {p0}, Lk9/e;->l()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    :try_start_1
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    monitor-enter v0
    :try_end_1
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 4
    :try_start_2
    iget-object v1, p0, Lk9/e;->m:Ljava/util/Hashtable;

    if-nez v1, :cond_0

    .line 5
    new-instance v1, Ljava/util/Hashtable;

    invoke-direct {v1}, Ljava/util/Hashtable;-><init>()V

    iput-object v1, p0, Lk9/e;->m:Ljava/util/Hashtable;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    move-result-object v1

    invoke-virtual {v1, p1, p2, p3, p4}, Ll9/i;->W(JJ)[Ll9/w;

    move-result-object p1

    .line 7
    array-length p2, p1

    new-array p2, p2, [Ljavax/mail/Message;

    const/4 p3, 0x0

    .line 8
    :goto_1
    array-length p4, p1

    if-lt p3, p4, :cond_1

    .line 9
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 10
    monitor-exit p0

    return-object p2

    .line 11
    :cond_1
    :try_start_3
    aget-object p4, p1, p3

    iget p4, p4, Ll9/w;->a:I

    invoke-virtual {p0, p4}, Lk9/e;->z(I)Lk9/g;

    move-result-object p4

    .line 12
    aget-object v1, p1, p3

    iget-wide v1, v1, Ll9/w;->b:J

    invoke-virtual {p4, v1, v2}, Lk9/g;->J(J)V

    .line 13
    aput-object p4, p2, p3

    .line 14
    iget-object v1, p0, Lk9/e;->m:Ljava/util/Hashtable;

    new-instance v2, Ljava/lang/Long;

    aget-object v3, p1, p3

    iget-wide v3, v3, Ll9/w;->b:J

    invoke-direct {v2, v3, v4}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {v1, v2, p4}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 p3, p3, 0x1

    goto :goto_1

    .line 15
    :goto_2
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p1
    :try_end_4
    .catch Lj9/g; {:try_start_4 .. :try_end_4} :catch_1
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p1

    goto :goto_5

    :catch_0
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_4

    .line 16
    :goto_3
    :try_start_5
    new-instance p2, Ljavax/mail/MessagingException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    throw p2

    .line 17
    :goto_4
    new-instance p2, Ljavax/mail/FolderClosedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    throw p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :goto_5
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized getMessagesByUID([J)[Ljavax/mail/Message;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 18
    monitor-enter p0

    .line 19
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->l()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    :try_start_1
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    monitor-enter v0
    :try_end_1
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 21
    :try_start_2
    iget-object v1, p0, Lk9/e;->m:Ljava/util/Hashtable;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    .line 22
    new-instance v1, Ljava/util/Vector;

    invoke-direct {v1}, Ljava/util/Vector;-><init>()V

    const/4 v3, 0x0

    .line 23
    :goto_0
    array-length v4, p1

    if-lt v3, v4, :cond_1

    .line 24
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    move-result v3

    .line 25
    new-array v4, v3, [J

    const/4 v5, 0x0

    :goto_1
    if-lt v5, v3, :cond_0

    goto :goto_2

    .line 26
    :cond_0
    invoke-virtual {v1, v5}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    aput-wide v6, v4, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_6

    .line 27
    :cond_1
    iget-object v4, p0, Lk9/e;->m:Ljava/util/Hashtable;

    new-instance v5, Ljava/lang/Long;

    aget-wide v6, p1, v3

    invoke-direct {v5, v6, v7}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {v4, v5}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    .line 28
    invoke-virtual {v1, v5}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 29
    :cond_3
    new-instance v1, Ljava/util/Hashtable;

    invoke-direct {v1}, Ljava/util/Hashtable;-><init>()V

    iput-object v1, p0, Lk9/e;->m:Ljava/util/Hashtable;

    move-object v4, p1

    .line 30
    :goto_2
    array-length v1, v4

    if-lez v1, :cond_5

    .line 31
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    move-result-object v1

    invoke-virtual {v1, v4}, Ll9/i;->X([J)[Ll9/w;

    move-result-object v1

    const/4 v3, 0x0

    .line 32
    :goto_3
    array-length v4, v1

    if-lt v3, v4, :cond_4

    goto :goto_4

    .line 33
    :cond_4
    aget-object v4, v1, v3

    iget v4, v4, Ll9/w;->a:I

    invoke-virtual {p0, v4}, Lk9/e;->z(I)Lk9/g;

    move-result-object v4

    .line 34
    aget-object v5, v1, v3

    iget-wide v5, v5, Ll9/w;->b:J

    invoke-virtual {v4, v5, v6}, Lk9/g;->J(J)V

    .line 35
    iget-object v5, p0, Lk9/e;->m:Ljava/util/Hashtable;

    new-instance v6, Ljava/lang/Long;

    aget-object v7, v1, v3

    iget-wide v7, v7, Ll9/w;->b:J

    invoke-direct {v6, v7, v8}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {v5, v6, v4}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    .line 36
    :cond_5
    :goto_4
    array-length v1, p1

    new-array v1, v1, [Ljavax/mail/Message;

    .line 37
    :goto_5
    array-length v3, p1

    if-lt v2, v3, :cond_6

    .line 38
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object v1

    .line 39
    :cond_6
    :try_start_3
    iget-object v3, p0, Lk9/e;->m:Ljava/util/Hashtable;

    new-instance v4, Ljava/lang/Long;

    aget-wide v5, p1, v2

    invoke-direct {v4, v5, v6}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {v3, v4}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljavax/mail/Message;

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    .line 40
    :goto_6
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p1
    :try_end_4
    .catch Lj9/g; {:try_start_4 .. :try_end_4} :catch_1
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p1

    goto :goto_9

    :catch_0
    move-exception p1

    goto :goto_7

    :catch_1
    move-exception p1

    goto :goto_8

    .line 41
    :goto_7
    :try_start_5
    new-instance v0, Ljavax/mail/MessagingException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    throw v0

    .line 42
    :goto_8
    new-instance v0, Ljavax/mail/FolderClosedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :goto_9
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized getName()Ljava/lang/String;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk9/e;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    :try_start_1
    iget-object v0, p0, Lk9/e;->a:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0}, Lk9/e;->getSeparator()C

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lk9/e;->b:Ljava/lang/String;
    :try_end_1
    .catch Ljavax/mail/MessagingException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    goto :goto_1

    .line 27
    :catch_0
    :cond_0
    :goto_0
    :try_start_2
    iget-object v0, p0, Lk9/e;->b:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return-object v0

    .line 31
    :goto_1
    monitor-exit p0

    .line 32
    throw v0
.end method

.method public declared-synchronized getNewMessageCount()I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lk9/e;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    :try_start_1
    invoke-virtual {p0}, Lk9/e;->C()Ll9/v;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Ll9/v;->c:I
    :try_end_1
    .catch Lj9/d; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return v0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_6

    .line 19
    :catch_0
    move-exception v0

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :goto_0
    :try_start_2
    new-instance v1, Ljavax/mail/MessagingException;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-direct {v1, v2, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 30
    .line 31
    .line 32
    throw v1

    .line 33
    :goto_1
    new-instance v1, Ljavax/mail/StoreClosedException;

    .line 34
    .line 35
    iget-object v2, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {v1, v2, v0}, Ljavax/mail/StoreClosedException;-><init>(Ljavax/mail/Store;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    :catch_2
    const/4 v0, 0x0

    .line 46
    :try_start_3
    invoke-virtual {p0}, Lk9/e;->D()Ll9/i;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lk9/e;->a:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ll9/i;->H(Ljava/lang/String;)Ll9/o;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0}, Ll9/i;->y()V

    .line 57
    .line 58
    .line 59
    iget v1, v1, Ll9/o;->d:I
    :try_end_3
    .catch Lj9/l; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 60
    .line 61
    :try_start_4
    invoke-virtual {p0, v0}, Lk9/e;->M(Ll9/i;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 62
    .line 63
    .line 64
    monitor-exit p0

    .line 65
    return v1

    .line 66
    :catchall_1
    move-exception v1

    .line 67
    goto :goto_2

    .line 68
    :catch_3
    move-exception v1

    .line 69
    :try_start_5
    new-instance v2, Ljavax/mail/MessagingException;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 76
    .line 77
    .line 78
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 79
    :goto_2
    :try_start_6
    invoke-virtual {p0, v0}, Lk9/e;->M(Ll9/i;)V

    .line 80
    .line 81
    .line 82
    throw v1

    .line 83
    :cond_0
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 84
    .line 85
    monitor-enter v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 86
    const/4 v1, 0x1

    .line 87
    :try_start_7
    invoke-virtual {p0, v1}, Lk9/e;->I(Z)V

    .line 88
    .line 89
    .line 90
    iget v1, p0, Lk9/e;->s:I
    :try_end_7
    .catch Lj9/g; {:try_start_7 .. :try_end_7} :catch_5
    .catch Lj9/l; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 91
    .line 92
    :try_start_8
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 93
    monitor-exit p0

    .line 94
    return v1

    .line 95
    :catchall_2
    move-exception v1

    .line 96
    goto :goto_5

    .line 97
    :catch_4
    move-exception v1

    .line 98
    goto :goto_3

    .line 99
    :catch_5
    move-exception v1

    .line 100
    goto :goto_4

    .line 101
    :goto_3
    :try_start_9
    new-instance v2, Ljavax/mail/MessagingException;

    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 108
    .line 109
    .line 110
    throw v2

    .line 111
    :goto_4
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v2, p0, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v2

    .line 121
    :goto_5
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 122
    :try_start_a
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 123
    :goto_6
    monitor-exit p0

    .line 124
    throw v0
.end method

.method public declared-synchronized getParent()Ljavax/mail/Folder;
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
    invoke-virtual {p0}, Lk9/e;->getSeparator()C

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Lk9/e;->a:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, -0x1

    .line 13
    if-eq v1, v2, :cond_0

    .line 14
    .line 15
    new-instance v2, Lk9/e;

    .line 16
    .line 17
    iget-object v3, p0, Lk9/e;->a:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-virtual {v3, v4, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v3, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 25
    .line 26
    check-cast v3, Lk9/k;

    .line 27
    .line 28
    invoke-direct {v2, v1, v0, v3}, Lk9/e;-><init>(Ljava/lang/String;CLk9/k;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return-object v2

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    :try_start_1
    new-instance v0, Lk9/c;

    .line 36
    .line 37
    iget-object v1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 38
    .line 39
    check-cast v1, Lk9/k;

    .line 40
    .line 41
    invoke-direct {v0, v1}, Lk9/c;-><init>(Lk9/k;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    .line 43
    .line 44
    monitor-exit p0

    .line 45
    return-object v0

    .line 46
    :goto_0
    monitor-exit p0

    .line 47
    throw v0
.end method

.method public declared-synchronized getPermanentFlags()Ljavax/mail/Flags;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk9/e;->f:Ljavax/mail/Flags;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljavax/mail/Flags;->clone()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Ljavax/mail/Flags;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-object v0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    monitor-exit p0

    .line 14
    throw v0
.end method

.method public declared-synchronized getSeparator()C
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
    iget-char v0, p0, Lk9/e;->d:C

    .line 3
    .line 4
    const v1, 0xffff

    .line 5
    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    new-instance v0, Lk9/e$m;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lk9/e$m;-><init>(Lk9/e;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lk9/e;->p(Lk9/e$u;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, [Ll9/n;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    aget-object v0, v0, v1

    .line 24
    .line 25
    iget-char v0, v0, Ll9/n;->b:C

    .line 26
    .line 27
    iput-char v0, p0, Lk9/e;->d:C

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const/16 v0, 0x2f

    .line 33
    .line 34
    iput-char v0, p0, Lk9/e;->d:C

    .line 35
    .line 36
    :cond_1
    :goto_0
    iget-char v0, p0, Lk9/e;->d:C
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    monitor-exit p0

    .line 39
    return v0

    .line 40
    :goto_1
    monitor-exit p0

    .line 41
    throw v0
.end method

.method public declared-synchronized getType()I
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
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lk9/e;->exists()Z

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p0}, Lk9/e;->j()V

    .line 17
    .line 18
    .line 19
    :cond_1
    :goto_0
    iget v0, p0, Lk9/e;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return v0

    .line 23
    :goto_1
    monitor-exit p0

    .line 24
    throw v0
.end method

.method public declared-synchronized getUID(Ljavax/mail/Message;)J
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
    invoke-virtual {p1}, Ljavax/mail/Message;->getFolder()Ljavax/mail/Folder;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    if-ne v0, p0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Lk9/e;->l()V

    .line 9
    .line 10
    .line 11
    check-cast p1, Lk9/g;

    .line 12
    .line 13
    invoke-virtual {p1}, Lk9/g;->x()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    const-wide/16 v2, -0x1

    .line 18
    .line 19
    cmp-long v4, v0, v2

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-wide v0

    .line 25
    :cond_0
    :try_start_1
    iget-object v2, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 26
    .line 27
    monitor-enter v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 28
    :try_start_2
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {p1}, Lk9/g;->n()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lk9/g;->w()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    invoke-virtual {v3, v4}, Ll9/i;->Y(I)Ll9/w;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    iget-wide v0, v3, Ll9/w;->b:J

    .line 46
    .line 47
    invoke-virtual {p1, v0, v1}, Lk9/g;->J(J)V

    .line 48
    .line 49
    .line 50
    iget-object v3, p0, Lk9/e;->m:Ljava/util/Hashtable;

    .line 51
    .line 52
    if-nez v3, :cond_1

    .line 53
    .line 54
    new-instance v3, Ljava/util/Hashtable;

    .line 55
    .line 56
    invoke-direct {v3}, Ljava/util/Hashtable;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v3, p0, Lk9/e;->m:Ljava/util/Hashtable;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    goto :goto_3

    .line 64
    :catch_0
    move-exception p1

    .line 65
    goto :goto_1

    .line 66
    :catch_1
    move-exception p1

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    :goto_0
    iget-object v3, p0, Lk9/e;->m:Ljava/util/Hashtable;

    .line 69
    .line 70
    new-instance v4, Ljava/lang/Long;

    .line 71
    .line 72
    invoke-direct {v4, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v4, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 76
    .line 77
    .line 78
    :cond_2
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 79
    monitor-exit p0

    .line 80
    return-wide v0

    .line 81
    :goto_1
    :try_start_4
    new-instance v0, Ljavax/mail/MessagingException;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 88
    .line 89
    .line 90
    throw v0

    .line 91
    :goto_2
    new-instance v0, Ljavax/mail/FolderClosedException;

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-direct {v0, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw v0

    .line 101
    :goto_3
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 102
    :try_start_5
    throw p1

    .line 103
    :catchall_1
    move-exception p1

    .line 104
    goto :goto_4

    .line 105
    :cond_3
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 106
    .line 107
    const-string v0, "Message does not belong to this folder"

    .line 108
    .line 109
    invoke-direct {p1, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 113
    :goto_4
    monitor-exit p0

    .line 114
    throw p1
.end method

.method public declared-synchronized getUIDValidity()J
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
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-wide v0, p0, Lk9/e;->u:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-wide v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    goto :goto_6

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :try_start_1
    invoke-virtual {p0}, Lk9/e;->D()Ll9/i;

    .line 14
    .line 15
    .line 16
    move-result-object v1
    :try_end_1
    .catch Lj9/d; {:try_start_1 .. :try_end_1} :catch_5
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_4
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 17
    const/4 v2, 0x1

    .line 18
    :try_start_2
    new-array v2, v2, [Ljava/lang/String;

    .line 19
    .line 20
    const-string v3, "UIDVALIDITY"

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    aput-object v3, v2, v4

    .line 24
    .line 25
    iget-object v3, p0, Lk9/e;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v3, v2}, Ll9/i;->L0(Ljava/lang/String;[Ljava/lang/String;)Ll9/v;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_2
    .catch Lj9/d; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 31
    :goto_0
    :try_start_3
    invoke-virtual {p0, v1}, Lk9/e;->M(Ll9/i;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_3

    .line 35
    :catchall_1
    move-exception v0

    .line 36
    goto :goto_5

    .line 37
    :catch_0
    move-exception v0

    .line 38
    goto :goto_1

    .line 39
    :catch_1
    move-exception v2

    .line 40
    goto :goto_2

    .line 41
    :catch_2
    move-exception v0

    .line 42
    goto :goto_4

    .line 43
    :catchall_2
    move-exception v1

    .line 44
    move-object v5, v1

    .line 45
    move-object v1, v0

    .line 46
    move-object v0, v5

    .line 47
    goto :goto_5

    .line 48
    :catch_3
    move-exception v1

    .line 49
    move-object v5, v1

    .line 50
    move-object v1, v0

    .line 51
    move-object v0, v5

    .line 52
    :goto_1
    :try_start_4
    new-instance v2, Ljavax/mail/MessagingException;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-direct {v2, v3, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 59
    .line 60
    .line 61
    throw v2

    .line 62
    :catch_4
    move-exception v2

    .line 63
    move-object v1, v0

    .line 64
    :goto_2
    invoke-virtual {p0, v2}, Lk9/e;->R(Lj9/g;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :goto_3
    :try_start_5
    iget-wide v0, v0, Ll9/v;->e:J
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 69
    .line 70
    monitor-exit p0

    .line 71
    return-wide v0

    .line 72
    :catch_5
    move-exception v1

    .line 73
    move-object v5, v1

    .line 74
    move-object v1, v0

    .line 75
    move-object v0, v5

    .line 76
    :goto_4
    :try_start_6
    new-instance v2, Ljavax/mail/MessagingException;

    .line 77
    .line 78
    const-string v3, "Cannot obtain UIDValidity"

    .line 79
    .line 80
    invoke-direct {v2, v3, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 81
    .line 82
    .line 83
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 84
    :goto_5
    :try_start_7
    invoke-virtual {p0, v1}, Lk9/e;->M(Ll9/i;)V

    .line 85
    .line 86
    .line 87
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 88
    :goto_6
    monitor-exit p0

    .line 89
    throw v0
.end method

.method public declared-synchronized getUnreadMessageCount()I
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
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lk9/e;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    :try_start_1
    invoke-virtual {p0}, Lk9/e;->C()Ll9/v;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Ll9/v;->f:I
    :try_end_1
    .catch Lj9/d; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return v0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_4

    .line 19
    :catch_0
    move-exception v0

    .line 20
    goto :goto_0

    .line 21
    :catch_1
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :goto_0
    :try_start_2
    new-instance v1, Ljavax/mail/MessagingException;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-direct {v1, v2, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 30
    .line 31
    .line 32
    throw v1

    .line 33
    :goto_1
    new-instance v1, Ljavax/mail/StoreClosedException;

    .line 34
    .line 35
    iget-object v2, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {v1, v2, v0}, Ljavax/mail/StoreClosedException;-><init>(Ljavax/mail/Store;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    :catch_2
    monitor-exit p0

    .line 46
    const/4 v0, -0x1

    .line 47
    return v0

    .line 48
    :cond_0
    :try_start_3
    new-instance v0, Ljavax/mail/Flags;

    .line 49
    .line 50
    invoke-direct {v0}, Ljavax/mail/Flags;-><init>()V

    .line 51
    .line 52
    .line 53
    sget-object v1, Ljavax/mail/Flags$Flag;->SEEN:Ljavax/mail/Flags$Flag;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljavax/mail/Flags;->add(Ljavax/mail/Flags$Flag;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 56
    .line 57
    .line 58
    :try_start_4
    iget-object v1, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 59
    .line 60
    monitor-enter v1
    :try_end_4
    .catch Lj9/g; {:try_start_4 .. :try_end_4} :catch_4
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 61
    :try_start_5
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    new-instance v3, Ljavax/mail/search/FlagTerm;

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    invoke-direct {v3, v0, v4}, Ljavax/mail/search/FlagTerm;-><init>(Ljavax/mail/Flags;Z)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v3}, Ll9/i;->E0(Ljavax/mail/search/SearchTerm;)[I

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    array-length v0, v0

    .line 76
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 77
    monitor-exit p0

    .line 78
    return v0

    .line 79
    :catchall_1
    move-exception v0

    .line 80
    :try_start_6
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 81
    :try_start_7
    throw v0
    :try_end_7
    .catch Lj9/g; {:try_start_7 .. :try_end_7} :catch_4
    .catch Lj9/l; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 82
    :catch_3
    move-exception v0

    .line 83
    goto :goto_2

    .line 84
    :catch_4
    move-exception v0

    .line 85
    goto :goto_3

    .line 86
    :goto_2
    :try_start_8
    new-instance v1, Ljavax/mail/MessagingException;

    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-direct {v1, v2, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 93
    .line 94
    .line 95
    throw v1

    .line 96
    :goto_3
    new-instance v1, Ljavax/mail/FolderClosedException;

    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-direct {v1, p0, v0}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 106
    :goto_4
    monitor-exit p0

    .line 107
    throw v0
.end method

.method public declared-synchronized h([Ljavax/mail/Message;)[Lk9/b;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->j()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 6
    .line 7
    check-cast v0, Lk9/k;

    .line 8
    .line 9
    invoke-virtual {v0}, Lk9/k;->f()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    array-length v1, p1

    .line 14
    new-array v1, v1, [Lk9/b;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    array-length v4, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    if-lt v3, v4, :cond_0

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-object v1

    .line 23
    :cond_0
    :try_start_1
    aget-object v4, p1, v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    :try_start_2
    new-instance v5, Lk9/m;

    .line 26
    .line 27
    invoke-interface {v4}, Ljavax/mail/Part;->getSize()I

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-le v6, v0, :cond_1

    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v6, v0

    .line 36
    :goto_1
    invoke-direct {v5, v4, v6}, Lk9/m;-><init>(Ljavax/mail/Message;I)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljavax/mail/MessageRemovedException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    .line 38
    .line 39
    :try_start_3
    invoke-virtual {v4}, Ljavax/mail/Message;->getReceivedDate()Ljava/util/Date;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    if-nez v6, :cond_2

    .line 44
    .line 45
    invoke-virtual {v4}, Ljavax/mail/Message;->getSentDate()Ljava/util/Date;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    goto :goto_2

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto :goto_5

    .line 52
    :cond_2
    :goto_2
    invoke-virtual {v4}, Ljavax/mail/Message;->getFlags()Ljavax/mail/Flags;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    new-instance v7, Lk9/e$b;

    .line 57
    .line 58
    invoke-direct {v7, p0, v4, v6, v5}, Lk9/e$b;-><init>(Lk9/e;Ljavax/mail/Flags;Ljava/util/Date;Lk9/m;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v7}, Lk9/e;->p(Lk9/e$u;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, Lk9/b;

    .line 66
    .line 67
    aput-object v4, v1, v3

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :catch_0
    move-exception p1

    .line 71
    goto :goto_4

    .line 72
    :catch_1
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :goto_4
    new-instance v0, Ljavax/mail/MessagingException;

    .line 76
    .line 77
    const-string v1, "IOException while appending messages"

    .line 78
    .line 79
    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 80
    .line 81
    .line 82
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 83
    :goto_5
    monitor-exit p0

    .line 84
    throw p1
.end method

.method public declared-synchronized hasNewMessages()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    const/4 v2, 0x1

    .line 11
    :try_start_1
    invoke-virtual {p0, v2}, Lk9/e;->I(Z)V
    :try_end_1
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    .line 13
    .line 14
    :try_start_2
    iget v3, p0, Lk9/e;->s:I

    .line 15
    .line 16
    if-lez v3, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    :cond_0
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 20
    monitor-exit p0

    .line 21
    return v1

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v1

    .line 25
    :try_start_3
    new-instance v2, Ljavax/mail/MessagingException;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 32
    .line 33
    .line 34
    throw v2

    .line 35
    :catch_1
    move-exception v1

    .line 36
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {v2, p0, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v2

    .line 46
    :goto_0
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 47
    :try_start_4
    throw v1

    .line 48
    :catchall_1
    move-exception v0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {p0}, Lk9/e;->j()V

    .line 51
    .line 52
    .line 53
    new-instance v0, Lk9/e$q;

    .line 54
    .line 55
    invoke-direct {v0, p0}, Lk9/e$q;-><init>(Lk9/e;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lk9/e;->q(Lk9/e$u;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/Boolean;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 63
    .line 64
    if-nez v0, :cond_2

    .line 65
    .line 66
    monitor-exit p0

    .line 67
    return v1

    .line 68
    :cond_2
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    .line 71
    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 72
    monitor-exit p0

    .line 73
    return v0

    .line 74
    :goto_1
    monitor-exit p0

    .line 75
    throw v0
.end method

.method public declared-synchronized isOpen()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 3
    .line 4
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    iget-boolean v1, p0, Lk9/e;->n:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :try_start_2
    invoke-virtual {p0, v1}, Lk9/e;->I(Z)V
    :try_end_2
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_1

    .line 16
    :catch_0
    :cond_0
    :goto_0
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 17
    :try_start_4
    iget-boolean v0, p0, Lk9/e;->n:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_1
    move-exception v0

    .line 22
    goto :goto_2

    .line 23
    :goto_1
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 24
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 25
    :goto_2
    monitor-exit p0

    .line 26
    throw v0
.end method

.method public declared-synchronized isSubscribed()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/e;->h:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-char v0, p0, Lk9/e;->d:C

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    iget-object v1, p0, Lk9/e;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-char v1, p0, Lk9/e;->d:C

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    iget-object v0, p0, Lk9/e;->a:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    :goto_0
    :try_start_1
    new-instance v1, Lk9/e$n;

    .line 36
    .line 37
    invoke-direct {v1, p0, v0}, Lk9/e$n;-><init>(Lk9/e;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lk9/e;->t(Lk9/e$u;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, [Ll9/n;
    :try_end_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :catch_0
    const/4 v1, 0x0

    .line 48
    :goto_1
    if-eqz v1, :cond_1

    .line 49
    .line 50
    :try_start_2
    invoke-virtual {p0, v1, v0}, Lk9/e;->v([Ll9/n;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    aget-object v0, v1, v0

    .line 55
    .line 56
    iget-boolean v0, v0, Ll9/n;->d:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 57
    .line 58
    monitor-exit p0

    .line 59
    return v0

    .line 60
    :cond_1
    monitor-exit p0

    .line 61
    const/4 v0, 0x0

    .line 62
    return v0

    .line 63
    :goto_2
    monitor-exit p0

    .line 64
    throw v0
.end method

.method public final j()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lk9/e;->g:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lk9/e;->exists()Z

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
    new-instance v0, Ljavax/mail/FolderNotFoundException;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    iget-object v2, p0, Lk9/e;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v2, " not found"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, p0, v1}, Ljavax/mail/FolderNotFoundException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public final k(Ljavax/mail/Flags;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget p1, p0, Ljavax/mail/Folder;->mode:I

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "Cannot change flags on READ_ONLY folder: "

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lk9/e;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public final l()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/FolderClosedException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lk9/e;->o:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string v1, "This operation is not allowed on a closed folder"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw v0

    .line 17
    :cond_0
    new-instance v0, Ljavax/mail/FolderClosedException;

    .line 18
    .line 19
    const-string v1, "Lost folder connection to server"

    .line 20
    .line 21
    invoke-direct {v0, p0, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v0

    .line 25
    :cond_1
    return-void
.end method

.method public list(Ljava/lang/String;)[Ljavax/mail/Folder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lk9/e;->r(Ljava/lang/String;Z)[Ljavax/mail/Folder;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public listSubscribed(Ljava/lang/String;)[Ljavax/mail/Folder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lk9/e;->r(Ljava/lang/String;Z)[Ljavax/mail/Folder;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final m(I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p1, v0, :cond_2

    .line 3
    .line 4
    iget v0, p0, Lk9/e;->r:I

    .line 5
    .line 6
    if-gt p1, v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 10
    .line 11
    monitor-enter v0

    .line 12
    const/4 v1, 0x0

    .line 13
    :try_start_0
    invoke-virtual {p0, v1}, Lk9/e;->I(Z)V
    :try_end_0
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    iget v0, p0, Lk9/e;->r:I

    .line 18
    .line 19
    if-gt p1, v0, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception p1

    .line 31
    :try_start_2
    new-instance v1, Ljavax/mail/MessagingException;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-direct {v1, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :catch_1
    move-exception p1

    .line 42
    new-instance v1, Ljavax/mail/FolderClosedException;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-direct {v1, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v1

    .line 52
    :goto_0
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    throw p1

    .line 54
    :cond_2
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 55
    .line 56
    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 57
    .line 58
    .line 59
    throw p1
.end method

.method public final n(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lk9/e;->L(Z)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lk9/e;->j:Ll9/i;

    .line 6
    .line 7
    iput-object p1, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 8
    .line 9
    iput-object p1, p0, Lk9/e;->m:Ljava/util/Hashtable;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lk9/e;->g:Z

    .line 13
    .line 14
    iput-object p1, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 15
    .line 16
    iput-boolean v0, p0, Lk9/e;->n:Z

    .line 17
    .line 18
    iput v0, p0, Lk9/e;->p:I

    .line 19
    .line 20
    const/4 p1, 0x3

    .line 21
    invoke-virtual {p0, p1}, Ljavax/mail/Folder;->notifyConnectionListeners(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final o(ZZ)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lk9/e;->n:Z

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    iget-boolean v2, p0, Lk9/e;->o:Z

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string p2, "This operation is not allowed on a closed folder"

    .line 16
    .line 17
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto/16 :goto_6

    .line 23
    .line 24
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 25
    iput-boolean v2, p0, Lk9/e;->o:Z

    .line 26
    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    return-void

    .line 31
    :cond_2
    :try_start_1
    invoke-virtual {p0}, Lk9/e;->S()V

    .line 32
    .line 33
    .line 34
    if-eqz p2, :cond_4

    .line 35
    .line 36
    iget-boolean p1, p0, Lk9/e;->z:Z

    .line 37
    .line 38
    if-eqz p1, :cond_3

    .line 39
    .line 40
    iget-object p1, p0, Lk9/e;->A:Ljava/io/PrintStream;

    .line 41
    .line 42
    new-instance p2, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    const-string v1, "DEBUG: forcing folder "

    .line 45
    .line 46
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Lk9/e;->a:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v1, " to close"

    .line 55
    .line 56
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :catchall_1
    move-exception p1

    .line 68
    goto :goto_5

    .line 69
    :catch_0
    move-exception p1

    .line 70
    goto :goto_4

    .line 71
    :cond_3
    :goto_1
    iget-object p1, p0, Lk9/e;->j:Ll9/i;

    .line 72
    .line 73
    if-eqz p1, :cond_9

    .line 74
    .line 75
    invoke-virtual {p1}, Ll9/i;->c()V

    .line 76
    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    iget-object p2, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 80
    .line 81
    check-cast p2, Lk9/k;

    .line 82
    .line 83
    invoke-virtual {p2}, Lk9/k;->s()Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-eqz p2, :cond_7

    .line 88
    .line 89
    iget-boolean p2, p0, Lk9/e;->z:Z

    .line 90
    .line 91
    if-eqz p2, :cond_5

    .line 92
    .line 93
    iget-object p2, p0, Lk9/e;->A:Ljava/io/PrintStream;

    .line 94
    .line 95
    const-string v1, "DEBUG: pool is full, not adding an Authenticated connection"

    .line 96
    .line 97
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_5
    if-eqz p1, :cond_6

    .line 101
    .line 102
    iget-object p1, p0, Lk9/e;->j:Ll9/i;

    .line 103
    .line 104
    invoke-virtual {p1}, Ll9/i;->y()V

    .line 105
    .line 106
    .line 107
    :cond_6
    iget-object p1, p0, Lk9/e;->j:Ll9/i;

    .line 108
    .line 109
    if-eqz p1, :cond_9

    .line 110
    .line 111
    invoke-virtual {p1}, Ll9/i;->o0()V

    .line 112
    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_7
    if-nez p1, :cond_8

    .line 116
    .line 117
    iget p1, p0, Ljavax/mail/Folder;->mode:I
    :try_end_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 118
    .line 119
    const/4 p2, 0x2

    .line 120
    if-ne p1, p2, :cond_8

    .line 121
    .line 122
    :try_start_2
    iget-object p1, p0, Lk9/e;->j:Ll9/i;

    .line 123
    .line 124
    iget-object p2, p0, Lk9/e;->a:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {p1, p2}, Ll9/i;->H(Ljava/lang/String;)Ll9/o;
    :try_end_2
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :catch_1
    :try_start_3
    iget-object p1, p0, Lk9/e;->j:Ll9/i;

    .line 131
    .line 132
    if-eqz p1, :cond_8

    .line 133
    .line 134
    invoke-virtual {p1}, Ll9/i;->c()V

    .line 135
    .line 136
    .line 137
    :cond_8
    :goto_2
    iget-object p1, p0, Lk9/e;->j:Ll9/i;

    .line 138
    .line 139
    if-eqz p1, :cond_9

    .line 140
    .line 141
    invoke-virtual {p1}, Ll9/i;->y()V
    :try_end_3
    .catch Lj9/l; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 142
    .line 143
    .line 144
    :cond_9
    :goto_3
    :try_start_4
    iget-boolean p1, p0, Lk9/e;->n:Z

    .line 145
    .line 146
    if-eqz p1, :cond_a

    .line 147
    .line 148
    invoke-virtual {p0, v2}, Lk9/e;->n(Z)V

    .line 149
    .line 150
    .line 151
    :cond_a
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 152
    return-void

    .line 153
    :goto_4
    :try_start_5
    new-instance p2, Ljavax/mail/MessagingException;

    .line 154
    .line 155
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-direct {p2, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 160
    .line 161
    .line 162
    throw p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 163
    :goto_5
    :try_start_6
    iget-boolean p2, p0, Lk9/e;->n:Z

    .line 164
    .line 165
    if-eqz p2, :cond_b

    .line 166
    .line 167
    invoke-virtual {p0, v2}, Lk9/e;->n(Z)V

    .line 168
    .line 169
    .line 170
    :cond_b
    throw p1

    .line 171
    :goto_6
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 172
    throw p1
.end method

.method public declared-synchronized open(I)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-direct {p0}, Lk9/e;->i()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 6
    .line 7
    check-cast v0, Lk9/k;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lk9/k;->k(Lk9/e;)Ll9/i;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lk9/e;->j:Ll9/i;

    .line 14
    .line 15
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 18
    :try_start_1
    iget-object v1, p0, Lk9/e;->j:Ll9/i;

    .line 19
    .line 20
    invoke-virtual {v1, p0}, Lj9/k;->a(Lj9/n;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x1

    .line 26
    if-ne p1, v3, :cond_0

    .line 27
    .line 28
    :try_start_2
    iget-object v4, p0, Lk9/e;->j:Ll9/i;

    .line 29
    .line 30
    iget-object v5, p0, Lk9/e;->a:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v4, v5}, Ll9/i;->H(Ljava/lang/String;)Ll9/o;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto/16 :goto_7

    .line 39
    .line 40
    :catch_0
    move-exception p1

    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :catch_1
    move-exception p1

    .line 44
    goto/16 :goto_5

    .line 45
    .line 46
    :cond_0
    iget-object v4, p0, Lk9/e;->j:Ll9/i;

    .line 47
    .line 48
    iget-object v5, p0, Lk9/e;->a:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v4, v5}, Ll9/i;->G0(Ljava/lang/String;)Ll9/o;

    .line 51
    .line 52
    .line 53
    move-result-object v4
    :try_end_2
    .catch Lj9/f; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 54
    :goto_0
    :try_start_3
    iget v5, v4, Ll9/o;->h:I

    .line 55
    .line 56
    if-eq v5, p1, :cond_2

    .line 57
    .line 58
    const/4 v6, 0x2

    .line 59
    if-ne p1, v6, :cond_1

    .line 60
    .line 61
    if-ne v5, v3, :cond_1

    .line 62
    .line 63
    iget-object p1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 64
    .line 65
    check-cast p1, Lk9/k;

    .line 66
    .line 67
    invoke-virtual {p1}, Lk9/k;->b()Z

    .line 68
    .line 69
    .line 70
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_1
    :try_start_4
    iget-object p1, p0, Lk9/e;->j:Ll9/i;

    .line 75
    .line 76
    invoke-virtual {p1}, Ll9/i;->y()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v3}, Lk9/e;->L(Z)V
    :try_end_4
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :catch_2
    :try_start_5
    iget-object p1, p0, Lk9/e;->j:Ll9/i;

    .line 84
    .line 85
    invoke-virtual {p1}, Ll9/i;->o0()V
    :try_end_5
    .catch Lj9/l; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 86
    .line 87
    .line 88
    :catch_3
    :try_start_6
    invoke-virtual {p0, v2}, Lk9/e;->L(Z)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :catchall_1
    move-exception p1

    .line 93
    invoke-virtual {p0, v2}, Lk9/e;->L(Z)V

    .line 94
    .line 95
    .line 96
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 97
    :catchall_2
    :goto_1
    :try_start_7
    iput-object v1, p0, Lk9/e;->j:Ll9/i;

    .line 98
    .line 99
    new-instance p1, Ljavax/mail/ReadOnlyFolderException;

    .line 100
    .line 101
    const-string v1, "Cannot open in desired mode"

    .line 102
    .line 103
    invoke-direct {p1, p0, v1}, Ljavax/mail/ReadOnlyFolderException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw p1

    .line 107
    :cond_2
    :goto_2
    iput-boolean v3, p0, Lk9/e;->n:Z

    .line 108
    .line 109
    iput-boolean v2, p0, Lk9/e;->o:Z

    .line 110
    .line 111
    iget p1, v4, Ll9/o;->h:I

    .line 112
    .line 113
    iput p1, p0, Ljavax/mail/Folder;->mode:I

    .line 114
    .line 115
    iget-object p1, v4, Ll9/o;->a:Ljavax/mail/Flags;

    .line 116
    .line 117
    iput-object p1, p0, Lk9/e;->e:Ljavax/mail/Flags;

    .line 118
    .line 119
    iget-object p1, v4, Ll9/o;->b:Ljavax/mail/Flags;

    .line 120
    .line 121
    iput-object p1, p0, Lk9/e;->f:Ljavax/mail/Flags;

    .line 122
    .line 123
    iget p1, v4, Ll9/o;->c:I

    .line 124
    .line 125
    iput p1, p0, Lk9/e;->t:I

    .line 126
    .line 127
    iput p1, p0, Lk9/e;->r:I

    .line 128
    .line 129
    iget p1, v4, Ll9/o;->d:I

    .line 130
    .line 131
    iput p1, p0, Lk9/e;->s:I

    .line 132
    .line 133
    iget-wide v5, v4, Ll9/o;->f:J

    .line 134
    .line 135
    iput-wide v5, p0, Lk9/e;->u:J

    .line 136
    .line 137
    iget-wide v4, v4, Ll9/o;->g:J

    .line 138
    .line 139
    iput-wide v4, p0, Lk9/e;->v:J

    .line 140
    .line 141
    new-instance p1, Ljava/util/Vector;

    .line 142
    .line 143
    iget v4, p0, Lk9/e;->r:I

    .line 144
    .line 145
    invoke-direct {p1, v4}, Ljava/util/Vector;-><init>(I)V

    .line 146
    .line 147
    .line 148
    iput-object p1, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 149
    .line 150
    :goto_3
    iget p1, p0, Lk9/e;->r:I

    .line 151
    .line 152
    if-lt v2, p1, :cond_3

    .line 153
    .line 154
    monitor-exit v0

    .line 155
    move-object p1, v1

    .line 156
    goto :goto_6

    .line 157
    :cond_3
    iget-object p1, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 158
    .line 159
    new-instance v4, Lk9/g;

    .line 160
    .line 161
    add-int/lit8 v2, v2, 0x1

    .line 162
    .line 163
    invoke-direct {v4, p0, v2, v2}, Lk9/g;-><init>(Lk9/e;II)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, v4}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 167
    .line 168
    .line 169
    goto :goto_3

    .line 170
    :goto_4
    :try_start_8
    iget-object v3, p0, Lk9/e;->j:Ll9/i;

    .line 171
    .line 172
    invoke-virtual {v3}, Ll9/i;->o0()V
    :try_end_8
    .catch Lj9/l; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 173
    .line 174
    .line 175
    :catch_4
    :catchall_3
    :try_start_9
    invoke-virtual {p0, v2}, Lk9/e;->L(Z)V

    .line 176
    .line 177
    .line 178
    iput-object v1, p0, Lk9/e;->j:Ll9/i;

    .line 179
    .line 180
    new-instance v1, Ljavax/mail/MessagingException;

    .line 181
    .line 182
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-direct {v1, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 187
    .line 188
    .line 189
    throw v1

    .line 190
    :goto_5
    invoke-virtual {p0, v3}, Lk9/e;->L(Z)V

    .line 191
    .line 192
    .line 193
    iput-object v1, p0, Lk9/e;->j:Ll9/i;

    .line 194
    .line 195
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 196
    :goto_6
    if-eqz p1, :cond_5

    .line 197
    .line 198
    :try_start_a
    invoke-virtual {p0}, Lk9/e;->j()V

    .line 199
    .line 200
    .line 201
    iget v0, p0, Lk9/e;->c:I

    .line 202
    .line 203
    and-int/2addr v0, v3

    .line 204
    if-nez v0, :cond_4

    .line 205
    .line 206
    new-instance p1, Ljavax/mail/MessagingException;

    .line 207
    .line 208
    const-string v0, "folder cannot contain messages"

    .line 209
    .line 210
    invoke-direct {p1, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw p1

    .line 214
    :catchall_4
    move-exception p1

    .line 215
    goto :goto_8

    .line 216
    :cond_4
    new-instance v0, Ljavax/mail/MessagingException;

    .line 217
    .line 218
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 223
    .line 224
    .line 225
    throw v0

    .line 226
    :cond_5
    iput-boolean v3, p0, Lk9/e;->g:Z

    .line 227
    .line 228
    iput-object v1, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 229
    .line 230
    iput v3, p0, Lk9/e;->c:I

    .line 231
    .line 232
    invoke-virtual {p0, v3}, Ljavax/mail/Folder;->notifyConnectionListeners(I)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 233
    .line 234
    .line 235
    monitor-exit p0

    .line 236
    return-void

    .line 237
    :goto_7
    :try_start_b
    monitor-exit v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 238
    :try_start_c
    throw p1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 239
    :goto_8
    monitor-exit p0

    .line 240
    throw p1
.end method

.method public p(Lk9/e$u;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lk9/e;->t(Lk9/e$u;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p1

    .line 6
    :catch_0
    move-exception p1

    .line 7
    new-instance v0, Ljavax/mail/MessagingException;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 14
    .line 15
    .line 16
    throw v0

    .line 17
    :catch_1
    move-exception p1

    .line 18
    invoke-virtual {p0, p1}, Lk9/e;->R(Lj9/g;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public q(Lk9/e$u;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0, p1}, Lk9/e;->t(Lk9/e$u;)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p1
    :try_end_0
    .catch Lj9/f; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-object p1

    .line 7
    :catch_0
    move-exception p1

    .line 8
    new-instance v0, Ljavax/mail/MessagingException;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :catch_1
    move-exception p1

    .line 19
    invoke-virtual {p0, p1}, Lk9/e;->R(Lj9/g;)V

    .line 20
    .line 21
    .line 22
    :catch_2
    return-object v0
.end method

.method public final declared-synchronized r(Ljava/lang/String;Z)[Ljavax/mail/Folder;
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
    invoke-virtual {p0}, Lk9/e;->j()V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lk9/e;->H()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-array p1, v1, [Ljavax/mail/Folder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-object p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lk9/e;->getSeparator()C

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    new-instance v2, Lk9/e$l;

    .line 23
    .line 24
    invoke-direct {v2, p0, p2, v0, p1}, Lk9/e$l;-><init>(Lk9/e;ZCLjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v2}, Lk9/e;->q(Lk9/e$u;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, [Ll9/n;

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    new-array p1, v1, [Ljavax/mail/Folder;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-object p1

    .line 39
    :cond_1
    :try_start_2
    array-length p2, p1

    .line 40
    if-lez p2, :cond_2

    .line 41
    .line 42
    aget-object p2, p1, v1

    .line 43
    .line 44
    iget-object p2, p2, Ll9/n;->a:Ljava/lang/String;

    .line 45
    .line 46
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    iget-object v3, p0, Lk9/e;->a:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    if-eqz p2, :cond_2

    .line 69
    .line 70
    const/4 v1, 0x1

    .line 71
    :cond_2
    array-length p2, p1

    .line 72
    sub-int/2addr p2, v1

    .line 73
    new-array p2, p2, [Lk9/e;

    .line 74
    .line 75
    move v0, v1

    .line 76
    :goto_0
    array-length v2, p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 77
    if-lt v0, v2, :cond_3

    .line 78
    .line 79
    monitor-exit p0

    .line 80
    return-object p2

    .line 81
    :cond_3
    sub-int v2, v0, v1

    .line 82
    .line 83
    :try_start_3
    new-instance v3, Lk9/e;

    .line 84
    .line 85
    aget-object v4, p1, v0

    .line 86
    .line 87
    iget-object v5, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 88
    .line 89
    check-cast v5, Lk9/k;

    .line 90
    .line 91
    invoke-direct {v3, v4, v5}, Lk9/e;-><init>(Ll9/n;Lk9/k;)V

    .line 92
    .line 93
    .line 94
    aput-object v3, p2, v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 95
    .line 96
    add-int/lit8 v0, v0, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :goto_1
    monitor-exit p0

    .line 100
    throw p1
.end method

.method public declared-synchronized renameTo(Ljavax/mail/Folder;)Z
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
    invoke-direct {p0}, Lk9/e;->i()V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lk9/e;->j()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljavax/mail/Folder;->getStore()Ljavax/mail/Store;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 13
    .line 14
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    new-instance v0, Lk9/e$s;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1}, Lk9/e$s;-><init>(Lk9/e;Ljavax/mail/Folder;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lk9/e;->q(Lk9/e$u;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    const/4 v1, 0x0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return v1

    .line 30
    :cond_0
    :try_start_1
    iput-boolean v1, p0, Lk9/e;->g:Z

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Ljavax/mail/Folder;->notifyFolderRenamedListeners(Ljavax/mail/Folder;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    .line 37
    .line 38
    monitor-exit p0

    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :try_start_2
    new-instance p1, Ljavax/mail/MessagingException;

    .line 44
    .line 45
    const-string v0, "Can\'t rename across Stores"

    .line 46
    .line 47
    invoke-direct {p1, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 51
    :goto_0
    monitor-exit p0

    .line 52
    throw p1
.end method

.method public s(Ljava/lang/String;Lk9/e$u;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p2}, Lk9/e;->t(Lk9/e$u;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Lj9/d; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p1

    .line 6
    :catch_0
    move-exception p1

    .line 7
    new-instance p2, Ljavax/mail/MessagingException;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p2, v0, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 14
    .line 15
    .line 16
    throw p2

    .line 17
    :catch_1
    move-exception p1

    .line 18
    invoke-virtual {p0, p1}, Lk9/e;->R(Lj9/g;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    return-object p1

    .line 23
    :catch_2
    move-exception p2

    .line 24
    new-instance v0, Ljavax/mail/MessagingException;

    .line 25
    .line 26
    invoke-direct {v0, p1, p2}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public declared-synchronized search(Ljavax/mail/search/SearchTerm;)[Ljavax/mail/Message;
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
    invoke-virtual {p0}, Lk9/e;->l()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    :try_start_1
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    monitor-enter v0
    :try_end_1
    .catch Lj9/f; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljavax/mail/search/SearchException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 4
    :try_start_2
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    move-result-object v1

    invoke-virtual {v1, p1}, Ll9/i;->E0(Ljavax/mail/search/SearchTerm;)[I

    move-result-object v1

    if-eqz v1, :cond_1

    .line 5
    array-length v2, v1

    new-array v2, v2, [Lk9/g;

    const/4 v3, 0x0

    .line 6
    :goto_0
    array-length v4, v1

    if-lt v3, v4, :cond_0

    goto :goto_1

    .line 7
    :cond_0
    aget v4, v1, v3

    invoke-virtual {p0, v4}, Lk9/e;->z(I)Lk9/g;

    move-result-object v4

    aput-object v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    :cond_1
    const/4 v2, 0x0

    .line 8
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 9
    monitor-exit p0

    return-object v2

    .line 10
    :goto_2
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw v1
    :try_end_4
    .catch Lj9/f; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljavax/mail/search/SearchException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Lj9/g; {:try_start_4 .. :try_end_4} :catch_1
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p1

    goto :goto_5

    :catch_0
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_4

    .line 11
    :goto_3
    :try_start_5
    new-instance v0, Ljavax/mail/MessagingException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    throw v0

    .line 12
    :goto_4
    new-instance v0, Ljavax/mail/FolderClosedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    throw v0

    .line 13
    :catch_2
    invoke-super {p0, p1}, Ljavax/mail/Folder;->search(Ljavax/mail/search/SearchTerm;)[Ljavax/mail/Message;

    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    monitor-exit p0

    return-object p1

    .line 14
    :catch_3
    :try_start_6
    invoke-super {p0, p1}, Ljavax/mail/Folder;->search(Ljavax/mail/search/SearchTerm;)[Ljavax/mail/Message;

    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    monitor-exit p0

    return-object p1

    :goto_5
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized search(Ljavax/mail/search/SearchTerm;[Ljavax/mail/Message;)[Ljavax/mail/Message;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 15
    monitor-enter p0

    .line 16
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->l()V

    .line 17
    array-length v0, p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v0, :cond_0

    .line 18
    monitor-exit p0

    return-object p2

    .line 19
    :cond_0
    :try_start_1
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    monitor-enter v0
    :try_end_1
    .catch Lj9/f; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljavax/mail/search/SearchException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 20
    :try_start_2
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    move-result-object v1

    const/4 v2, 0x0

    .line 21
    invoke-static {p2, v2}, Lk9/o;->a([Ljavax/mail/Message;Lk9/o$a;)[Ll9/p;

    move-result-object v3

    if-eqz v3, :cond_3

    .line 22
    invoke-virtual {v1, v3, p1}, Ll9/i;->F0([Ll9/p;Ljavax/mail/search/SearchTerm;)[I

    move-result-object v1

    if-eqz v1, :cond_2

    .line 23
    array-length v2, v1

    new-array v2, v2, [Lk9/g;

    const/4 v3, 0x0

    .line 24
    :goto_0
    array-length v4, v1

    if-lt v3, v4, :cond_1

    goto :goto_1

    .line 25
    :cond_1
    aget v4, v1, v3

    invoke-virtual {p0, v4}, Lk9/e;->z(I)Lk9/g;

    move-result-object v4

    aput-object v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    .line 26
    :cond_2
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 27
    monitor-exit p0

    return-object v2

    .line 28
    :cond_3
    :try_start_3
    new-instance v1, Ljavax/mail/MessageRemovedException;

    .line 29
    const-string v2, "Messages have been removed"

    .line 30
    invoke-direct {v1, v2}, Ljavax/mail/MessageRemovedException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 31
    :goto_2
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw v1
    :try_end_4
    .catch Lj9/f; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljavax/mail/search/SearchException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Lj9/g; {:try_start_4 .. :try_end_4} :catch_1
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p1

    goto :goto_5

    :catch_0
    move-exception p1

    goto :goto_3

    :catch_1
    move-exception p1

    goto :goto_4

    .line 32
    :goto_3
    :try_start_5
    new-instance p2, Ljavax/mail/MessagingException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    throw p2

    .line 33
    :goto_4
    new-instance p2, Ljavax/mail/FolderClosedException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    throw p2

    .line 34
    :catch_2
    invoke-super {p0, p1, p2}, Ljavax/mail/Folder;->search(Ljavax/mail/search/SearchTerm;[Ljavax/mail/Message;)[Ljavax/mail/Message;

    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    monitor-exit p0

    return-object p1

    .line 35
    :catch_3
    :try_start_6
    invoke-super {p0, p1, p2}, Ljavax/mail/Folder;->search(Ljavax/mail/search/SearchTerm;[Ljavax/mail/Message;)[Ljavax/mail/Message;

    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    monitor-exit p0

    return-object p1

    :goto_5
    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized setFlags([Ljavax/mail/Message;Ljavax/mail/Flags;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->l()V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lk9/e;->k(Ljavax/mail/Flags;)V

    .line 6
    .line 7
    .line 8
    array-length v0, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :cond_0
    :try_start_1
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 14
    .line 15
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 16
    :try_start_2
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {p1, v2}, Lk9/o;->a([Ljavax/mail/Message;Lk9/o$a;)[Ll9/p;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1, p1, p2, p3}, Ll9/i;->P0([Ll9/p;Ljavax/mail/Flags;Z)V
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 31
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    goto :goto_2

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :try_start_4
    new-instance p1, Ljavax/mail/MessageRemovedException;

    .line 40
    .line 41
    const-string p2, "Messages have been removed"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljavax/mail/MessageRemovedException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1
    :try_end_4
    .catch Lj9/g; {:try_start_4 .. :try_end_4} :catch_1
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 47
    :goto_0
    :try_start_5
    new-instance p2, Ljavax/mail/MessagingException;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-direct {p2, p3, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 54
    .line 55
    .line 56
    throw p2

    .line 57
    :goto_1
    new-instance p2, Ljavax/mail/FolderClosedException;

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p2, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p2

    .line 67
    :goto_2
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 68
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 69
    :catchall_1
    move-exception p1

    .line 70
    monitor-exit p0

    .line 71
    throw p1
.end method

.method public declared-synchronized setSubscribed(Z)V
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
    new-instance v0, Lk9/e$o;

    .line 3
    .line 4
    invoke-direct {v0, p0, p1}, Lk9/e$o;-><init>(Lk9/e;Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lk9/e;->q(Lk9/e$u;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit p0

    .line 14
    throw p1
.end method

.method public t(Lk9/e$u;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/e;->n:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Ljavax/mail/Folder;->store:Ljavax/mail/Store;

    .line 7
    .line 8
    check-cast v0, Lk9/k;

    .line 9
    .line 10
    invoke-virtual {v0}, Lk9/k;->q()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    :try_start_1
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {p1, v1}, Lk9/e$u;->a(Ll9/i;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 28
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    return-object p1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :catchall_1
    move-exception p1

    .line 33
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 34
    :try_start_4
    throw p1

    .line 35
    :cond_0
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 36
    :try_start_5
    invoke-virtual {p0}, Lk9/e;->D()Ll9/i;

    .line 37
    .line 38
    .line 39
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 40
    :try_start_6
    invoke-interface {p1, v0}, Lk9/e$u;->a(Ll9/i;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 44
    invoke-virtual {p0, v0}, Lk9/e;->M(Ll9/i;)V

    .line 45
    .line 46
    .line 47
    return-object p1

    .line 48
    :catchall_2
    move-exception p1

    .line 49
    goto :goto_0

    .line 50
    :catchall_3
    move-exception p1

    .line 51
    const/4 v0, 0x0

    .line 52
    :goto_0
    invoke-virtual {p0, v0}, Lk9/e;->M(Ll9/i;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :goto_1
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 57
    throw p1
.end method

.method public declared-synchronized u([Ljavax/mail/Message;)[Ljavax/mail/Message;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/e;->l()V

    .line 3
    .line 4
    .line 5
    new-instance v0, Ljava/util/Vector;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    new-instance v1, Ljavax/mail/FetchProfile;

    .line 13
    .line 14
    invoke-direct {v1}, Ljavax/mail/FetchProfile;-><init>()V

    .line 15
    .line 16
    .line 17
    sget-object v2, Ljavax/mail/UIDFolder$FetchProfileItem;->UID:Ljavax/mail/UIDFolder$FetchProfileItem;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljavax/mail/FetchProfile;->add(Ljavax/mail/FetchProfile$Item;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, v1}, Lk9/e;->fetch([Ljavax/mail/Message;Ljavax/mail/FetchProfile;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto/16 :goto_8

    .line 28
    .line 29
    :cond_0
    :goto_0
    iget-object v1, p0, Lk9/e;->l:Ljava/lang/Object;

    .line 30
    .line 31
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    const/4 v2, 0x0

    .line 33
    :try_start_1
    iput-boolean v2, p0, Lk9/e;->w:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    :try_start_2
    invoke-virtual {p0}, Lk9/e;->A()Ll9/i;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-static {p1}, Lk9/o;->b([Ljavax/mail/Message;)[Ll9/x;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v4, p1}, Ll9/i;->R0([Ll9/x;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catchall_1
    move-exception p1

    .line 51
    goto/16 :goto_6

    .line 52
    .line 53
    :catch_0
    move-exception p1

    .line 54
    goto :goto_3

    .line 55
    :catch_1
    move-exception p1

    .line 56
    goto :goto_4

    .line 57
    :catch_2
    move-exception p1

    .line 58
    goto/16 :goto_5

    .line 59
    .line 60
    :cond_1
    invoke-virtual {v4}, Ll9/i;->I()V
    :try_end_2
    .catch Lj9/f; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 61
    .line 62
    .line 63
    :goto_1
    :try_start_3
    iput-boolean v3, p0, Lk9/e;->w:Z

    .line 64
    .line 65
    :cond_2
    :goto_2
    iget-object p1, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/util/Vector;->size()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-lt v2, p1, :cond_4

    .line 72
    .line 73
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 74
    :try_start_4
    iget-object p1, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/util/Vector;->size()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    iput p1, p0, Lk9/e;->r:I

    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    new-array v1, p1, [Ljavax/mail/Message;

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    if-lez p1, :cond_3

    .line 92
    .line 93
    invoke-virtual {p0, v3, v1}, Ljavax/mail/Folder;->notifyMessageRemovedListeners(Z[Ljavax/mail/Message;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 94
    .line 95
    .line 96
    :cond_3
    monitor-exit p0

    .line 97
    return-object v1

    .line 98
    :catchall_2
    move-exception p1

    .line 99
    goto/16 :goto_7

    .line 100
    .line 101
    :cond_4
    :try_start_5
    iget-object p1, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 102
    .line 103
    invoke-virtual {p1, v2}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Lk9/g;

    .line 108
    .line 109
    invoke-virtual {p1}, Ljavax/mail/Message;->isExpunged()Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_5

    .line 114
    .line 115
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget-object v4, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 119
    .line 120
    invoke-virtual {v4, v2}, Ljava/util/Vector;->removeElementAt(I)V

    .line 121
    .line 122
    .line 123
    iget-object v4, p0, Lk9/e;->m:Ljava/util/Hashtable;

    .line 124
    .line 125
    if-eqz v4, :cond_2

    .line 126
    .line 127
    invoke-virtual {p1}, Lk9/g;->x()J

    .line 128
    .line 129
    .line 130
    move-result-wide v4

    .line 131
    const-wide/16 v6, -0x1

    .line 132
    .line 133
    cmp-long p1, v4, v6

    .line 134
    .line 135
    if-eqz p1, :cond_2

    .line 136
    .line 137
    iget-object p1, p0, Lk9/e;->m:Ljava/util/Hashtable;

    .line 138
    .line 139
    new-instance v6, Ljava/lang/Long;

    .line 140
    .line 141
    invoke-direct {v6, v4, v5}, Ljava/lang/Long;-><init>(J)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, v6}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_5
    invoke-virtual {p1}, Lk9/g;->w()I

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    invoke-virtual {p1, v4}, Lk9/g;->setMessageNumber(I)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 153
    .line 154
    .line 155
    add-int/lit8 v2, v2, 0x1

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :goto_3
    :try_start_6
    new-instance v0, Ljavax/mail/MessagingException;

    .line 159
    .line 160
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-direct {v0, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 165
    .line 166
    .line 167
    throw v0

    .line 168
    :goto_4
    new-instance v0, Ljavax/mail/FolderClosedException;

    .line 169
    .line 170
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-direct {v0, p0, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw v0

    .line 178
    :goto_5
    iget v0, p0, Ljavax/mail/Folder;->mode:I

    .line 179
    .line 180
    const/4 v2, 0x2

    .line 181
    if-eq v0, v2, :cond_6

    .line 182
    .line 183
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 184
    .line 185
    new-instance v0, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    const-string v2, "Cannot expunge READ_ONLY folder: "

    .line 188
    .line 189
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    iget-object v2, p0, Lk9/e;->a:Ljava/lang/String;

    .line 193
    .line 194
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p1

    .line 205
    :cond_6
    new-instance v0, Ljavax/mail/MessagingException;

    .line 206
    .line 207
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-direct {v0, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 212
    .line 213
    .line 214
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 215
    :goto_6
    :try_start_7
    iput-boolean v3, p0, Lk9/e;->w:Z

    .line 216
    .line 217
    throw p1

    .line 218
    :goto_7
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 219
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 220
    :goto_8
    monitor-exit p0

    .line 221
    throw p1
.end method

.method public final v([Ll9/n;Ljava/lang/String;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-lt v1, v2, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    aget-object v2, p1, v1

    .line 8
    .line 9
    iget-object v2, v2, Ll9/n;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    :goto_1
    array-length p1, p1

    .line 18
    if-lt v1, p1, :cond_1

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    move v0, v1

    .line 22
    :goto_2
    return v0

    .line 23
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0
.end method

.method public declared-synchronized w()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    const/4 v1, 0x1

    .line 4
    :try_start_0
    invoke-virtual {p0, v0, v1}, Lk9/e;->o(ZZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    monitor-exit p0

    .line 11
    throw v0
.end method

.method public x()[Lk9/a;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance v0, Lk9/e$e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lk9/e$e;-><init>(Lk9/e;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "ACL not supported"

    .line 7
    .line 8
    invoke-virtual {p0, v1, v0}, Lk9/e;->s(Ljava/lang/String;Lk9/e$u;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, [Lk9/a;

    .line 13
    .line 14
    return-object v0
.end method

.method public y()[Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lk9/e;->exists()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lk9/e;->i:[Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, [Ljava/lang/String;

    .line 15
    .line 16
    return-object v0
.end method

.method public z(I)Lk9/g;
    .locals 3

    .line 1
    add-int/lit8 v0, p1, -0x1

    .line 2
    .line 3
    :goto_0
    iget v1, p0, Lk9/e;->r:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object v1, p0, Lk9/e;->k:Ljava/util/Vector;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lk9/g;

    .line 16
    .line 17
    invoke-virtual {v1}, Lk9/g;->w()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-ne v2, p1, :cond_1

    .line 22
    .line 23
    return-object v1

    .line 24
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0
.end method

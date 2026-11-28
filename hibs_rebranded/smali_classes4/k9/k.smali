.class public Lk9/k;
.super Ljavax/mail/Store;
.source "SourceFile"

# interfaces
.implements Ljavax/mail/QuotaAwareStore;
.implements Lj9/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk9/k$a;
    }
.end annotation


# static fields
.field public static final A:I = 0x3e8

.field public static final synthetic B:Z


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:Z

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:Ll9/q;

.field public p:Z

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:[Ljava/lang/String;

.field public v:Z

.field public w:Z

.field public volatile x:Z

.field public y:Ljava/io/PrintStream;

.field public z:Lk9/k$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljavax/mail/Session;Ljavax/mail/URLName;)V
    .locals 6

    .line 1
    const/16 v4, 0x8f

    const/4 v5, 0x0

    .line 2
    const-string v3, "imap"

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lk9/k;-><init>(Ljavax/mail/Session;Ljavax/mail/URLName;Ljava/lang/String;IZ)V

    return-void
.end method

.method public constructor <init>(Ljavax/mail/Session;Ljavax/mail/URLName;Ljava/lang/String;IZ)V
    .locals 4

    .line 3
    invoke-direct {p0, p1, p2}, Ljavax/mail/Store;-><init>(Ljavax/mail/Session;Ljavax/mail/URLName;)V

    .line 4
    const-string v0, "imap"

    iput-object v0, p0, Lk9/k;->a:Ljava/lang/String;

    const/16 v0, 0x8f

    .line 5
    iput v0, p0, Lk9/k;->b:I

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lk9/k;->c:Z

    const/4 v1, -0x1

    .line 7
    iput v1, p0, Lk9/k;->d:I

    const/16 v2, 0x4000

    .line 8
    iput v2, p0, Lk9/k;->e:I

    const/16 v2, 0x3e8

    .line 9
    iput v2, p0, Lk9/k;->f:I

    .line 10
    iput v1, p0, Lk9/k;->g:I

    const/16 v2, 0xa

    .line 11
    iput v2, p0, Lk9/k;->h:I

    .line 12
    iput-boolean v0, p0, Lk9/k;->p:Z

    .line 13
    iput-boolean v0, p0, Lk9/k;->r:Z

    .line 14
    iput-boolean v0, p0, Lk9/k;->s:Z

    .line 15
    iput-boolean v0, p0, Lk9/k;->t:Z

    .line 16
    iput-boolean v0, p0, Lk9/k;->v:Z

    .line 17
    iput-boolean v0, p0, Lk9/k;->w:Z

    .line 18
    iput-boolean v0, p0, Lk9/k;->x:Z

    .line 19
    new-instance v0, Lk9/k$a;

    invoke-direct {v0}, Lk9/k$a;-><init>()V

    iput-object v0, p0, Lk9/k;->z:Lk9/k$a;

    if-eqz p2, :cond_0

    .line 20
    invoke-virtual {p2}, Ljavax/mail/URLName;->getProtocol()Ljava/lang/String;

    move-result-object p3

    .line 21
    :cond_0
    iput-object p3, p0, Lk9/k;->a:Ljava/lang/String;

    .line 22
    iput p4, p0, Lk9/k;->b:I

    .line 23
    iput-boolean p5, p0, Lk9/k;->c:Z

    .line 24
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p4

    invoke-static {p2, p4, p5}, Lk9/k$a;->a(Lk9/k$a;J)V

    .line 25
    invoke-virtual {p1}, Ljavax/mail/Session;->getDebug()Z

    move-result p2

    iput-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    .line 26
    invoke-virtual {p1}, Ljavax/mail/Session;->getDebugOut()Ljava/io/PrintStream;

    move-result-object p2

    iput-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    if-nez p2, :cond_1

    .line 27
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    iput-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 28
    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p4, "mail."

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, ".connectionpool.debug"

    invoke-virtual {p2, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 29
    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 p5, 0x1

    .line 30
    const-string v0, "true"

    if-eqz p2, :cond_2

    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_2

    .line 31
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {p2, p5}, Lk9/k$a;->b(Lk9/k$a;Z)V

    .line 32
    :cond_2
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".partialfetch"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_3

    .line 33
    const-string v2, "false"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 34
    iput v1, p0, Lk9/k;->e:I

    .line 35
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_5

    .line 36
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    const-string v1, "DEBUG: mail.imap.partialfetch: false"

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 37
    :cond_3
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".fetchsize"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_4

    .line 38
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lk9/k;->e:I

    .line 39
    :cond_4
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_5

    .line 40
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.fetchsize: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, Lk9/k;->e:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 41
    :cond_5
    :goto_0
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".statuscachetimeout"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_6

    .line 42
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lk9/k;->f:I

    .line 43
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_6

    .line 44
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.statuscachetimeout: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    iget v2, p0, Lk9/k;->f:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 46
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 47
    :cond_6
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".appendbuffersize"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_7

    .line 48
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lk9/k;->g:I

    .line 49
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_7

    .line 50
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.appendbuffersize: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    iget v2, p0, Lk9/k;->g:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 52
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 53
    :cond_7
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".minidletime"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_8

    .line 54
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lk9/k;->h:I

    .line 55
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_8

    .line 56
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.minidletime: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, Lk9/k;->h:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 57
    :cond_8
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".connectionpoolsize"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_a

    .line 58
    :try_start_0
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    if-lez p2, :cond_9

    .line 59
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {v1, p2}, Lk9/k$a;->m(Lk9/k$a;I)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    nop

    .line 60
    :cond_9
    :goto_1
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {p2}, Lk9/k$a;->p(Lk9/k$a;)Z

    move-result p2

    if-eqz p2, :cond_a

    .line 61
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.connectionpoolsize: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {v2}, Lk9/k$a;->q(Lk9/k$a;)I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 63
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 64
    :cond_a
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".connectionpooltimeout"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_c

    .line 65
    :try_start_1
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    if-lez p2, :cond_b

    .line 66
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    int-to-long v2, p2

    invoke-static {v1, v2, v3}, Lk9/k$a;->r(Lk9/k$a;J)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    nop

    .line 67
    :cond_b
    :goto_2
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {p2}, Lk9/k$a;->p(Lk9/k$a;)Z

    move-result p2

    if-eqz p2, :cond_c

    .line 68
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.connectionpooltimeout: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {v2}, Lk9/k$a;->s(Lk9/k$a;)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 70
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 71
    :cond_c
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".servertimeout"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_e

    .line 72
    :try_start_2
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    if-lez p2, :cond_d

    .line 73
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    int-to-long v2, p2

    invoke-static {v1, v2, v3}, Lk9/k$a;->t(Lk9/k$a;J)V
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_3

    :catch_2
    nop

    .line 74
    :cond_d
    :goto_3
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {p2}, Lk9/k$a;->p(Lk9/k$a;)Z

    move-result p2

    if-eqz p2, :cond_e

    .line 75
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.servertimeout: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 76
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {v2}, Lk9/k$a;->u(Lk9/k$a;)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 77
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 78
    :cond_e
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".separatestoreconnection"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_10

    .line 79
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_10

    .line 80
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {p2}, Lk9/k$a;->p(Lk9/k$a;)Z

    move-result p2

    if-eqz p2, :cond_f

    .line 81
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    const-string v1, "DEBUG: dedicate a store connection"

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 82
    :cond_f
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    invoke-static {p2, p5}, Lk9/k$a;->v(Lk9/k$a;Z)V

    .line 83
    :cond_10
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".proxyauth.user"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_11

    .line 84
    iput-object p2, p0, Lk9/k;->l:Ljava/lang/String;

    .line 85
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_11

    .line 86
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.proxyauth.user: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    iget-object v2, p0, Lk9/k;->l:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 88
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 89
    :cond_11
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".auth.login.disable"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_13

    .line 90
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_13

    .line 91
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_12

    .line 92
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    const-string v1, "DEBUG: disable AUTH=LOGIN"

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 93
    :cond_12
    iput-boolean p5, p0, Lk9/k;->p:Z

    .line 94
    :cond_13
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".auth.plain.disable"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_15

    .line 95
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_15

    .line 96
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_14

    .line 97
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    const-string v1, "DEBUG: disable AUTH=PLAIN"

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 98
    :cond_14
    iput-boolean p5, p0, Lk9/k;->r:Z

    .line 99
    :cond_15
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".starttls.enable"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_17

    .line 100
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_17

    .line 101
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_16

    .line 102
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    const-string v1, "DEBUG: enable STARTTLS"

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 103
    :cond_16
    iput-boolean p5, p0, Lk9/k;->s:Z

    .line 104
    :cond_17
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".sasl.enable"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_19

    .line 105
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_19

    .line 106
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_18

    .line 107
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    const-string v1, "DEBUG: enable SASL"

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 108
    :cond_18
    iput-boolean p5, p0, Lk9/k;->t:Z

    .line 109
    :cond_19
    iget-boolean p2, p0, Lk9/k;->t:Z

    if-eqz p2, :cond_1d

    .line 110
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".sasl.mechanisms"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_1d

    .line 111
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1d

    .line 112
    iget-boolean v1, p0, Ljavax/mail/Service;->debug:Z

    if-eqz v1, :cond_1a

    .line 113
    iget-object v1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "DEBUG: SASL mechanisms allowed: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 114
    :cond_1a
    new-instance v1, Ljava/util/Vector;

    const/4 v2, 0x5

    invoke-direct {v1, v2}, Ljava/util/Vector;-><init>(I)V

    .line 115
    new-instance v2, Ljava/util/StringTokenizer;

    const-string v3, " ,"

    invoke-direct {v2, p2, v3}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    :cond_1b
    :goto_4
    invoke-virtual {v2}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    move-result p2

    if-nez p2, :cond_1c

    .line 117
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    move-result p2

    new-array p2, p2, [Ljava/lang/String;

    iput-object p2, p0, Lk9/k;->u:[Ljava/lang/String;

    .line 118
    invoke-virtual {v1, p2}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    goto :goto_5

    .line 119
    :cond_1c
    invoke-virtual {v2}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    move-result-object p2

    .line 120
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_1b

    .line 121
    invoke-virtual {v1, p2}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    goto :goto_4

    .line 122
    :cond_1d
    :goto_5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".sasl.authorizationid"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_1e

    .line 123
    iput-object p2, p0, Lk9/k;->m:Ljava/lang/String;

    .line 124
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_1e

    .line 125
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.sasl.authorizationid: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    iget-object v2, p0, Lk9/k;->m:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 127
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 128
    :cond_1e
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".sasl.realm"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_1f

    .line 129
    iput-object p2, p0, Lk9/k;->n:Ljava/lang/String;

    .line 130
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_1f

    .line 131
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DEBUG: mail.imap.sasl.realm: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lk9/k;->n:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 132
    :cond_1f
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".forcepasswordrefresh"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_21

    .line 133
    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_21

    .line 134
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p2, :cond_20

    .line 135
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    const-string v1, "DEBUG: enable forcePasswordRefresh"

    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 136
    :cond_20
    iput-boolean p5, p0, Lk9/k;->v:Z

    .line 137
    :cond_21
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ".enableimapevents"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_23

    .line 138
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_23

    .line 139
    iget-boolean p1, p0, Ljavax/mail/Service;->debug:Z

    if-eqz p1, :cond_22

    .line 140
    iget-object p1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    const-string p2, "DEBUG: enable IMAP events"

    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 141
    :cond_22
    iput-boolean p5, p0, Lk9/k;->w:Z

    :cond_23
    return-void
.end method

.method private A()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 2
    .line 3
    invoke-static {v0}, Lk9/k$a;->l(Lk9/k$a;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 11
    .line 12
    invoke-static {v0}, Lk9/k$a;->l(Lk9/k$a;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 20
    .line 21
    invoke-static {v0}, Lk9/k$a;->o(Lk9/k$a;)Ll9/i;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ll9/i;->g0()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    invoke-static {v0, v1}, Lk9/k$a;->n(Lk9/k$a;I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    :try_start_0
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catch_0
    nop

    .line 41
    goto :goto_0
.end method

.method private checkConnected()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lk9/k;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-super {p0, v0}, Ljavax/mail/Service;->setConnected(Z)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v1, "Not connected"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method private d(Z)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Ljavax/mail/Service;->debug:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "DEBUG: IMAPStore cleanup, force "

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    move-object v1, v0

    .line 26
    :goto_0
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 27
    .line 28
    monitor-enter v2

    .line 29
    :try_start_0
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 30
    .line 31
    invoke-static {v3}, Lk9/k$a;->f(Lk9/k$a;)Ljava/util/Vector;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const/4 v4, 0x0

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 39
    .line 40
    invoke-static {v1}, Lk9/k$a;->f(Lk9/k$a;)Ljava/util/Vector;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 45
    .line 46
    invoke-static {v3, v0}, Lk9/k$a;->g(Lk9/k$a;Ljava/util/Vector;)V

    .line 47
    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    goto :goto_1

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_4

    .line 53
    :cond_1
    const/4 v3, 0x1

    .line 54
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    if-eqz v3, :cond_3

    .line 56
    .line 57
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 58
    .line 59
    monitor-enter v2

    .line 60
    :try_start_1
    invoke-virtual {p0, p1}, Lk9/k;->e(Z)V

    .line 61
    .line 62
    .line 63
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 64
    iput-boolean v4, p0, Lk9/k;->x:Z

    .line 65
    .line 66
    const/4 p1, 0x3

    .line 67
    invoke-virtual {p0, p1}, Ljavax/mail/Service;->notifyConnectionListeners(I)V

    .line 68
    .line 69
    .line 70
    iget-boolean p1, p0, Ljavax/mail/Service;->debug:Z

    .line 71
    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    iget-object p1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 75
    .line 76
    const-string v0, "DEBUG: IMAPStore cleanup done"

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    return-void

    .line 82
    :catchall_1
    move-exception p1

    .line 83
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 84
    throw p1

    .line 85
    :cond_3
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    const/4 v2, 0x0

    .line 90
    :goto_2
    if-lt v2, v3, :cond_4

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    invoke-virtual {v1, v2}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    check-cast v5, Lk9/e;

    .line 98
    .line 99
    if-eqz p1, :cond_6

    .line 100
    .line 101
    :try_start_3
    iget-boolean v6, p0, Ljavax/mail/Service;->debug:Z

    .line 102
    .line 103
    if-eqz v6, :cond_5

    .line 104
    .line 105
    iget-object v6, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 106
    .line 107
    const-string v7, "DEBUG: force folder to close"

    .line 108
    .line 109
    invoke-virtual {v6, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :cond_5
    invoke-virtual {v5}, Lk9/e;->w()V

    .line 113
    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_6
    iget-boolean v6, p0, Ljavax/mail/Service;->debug:Z

    .line 117
    .line 118
    if-eqz v6, :cond_7

    .line 119
    .line 120
    iget-object v6, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 121
    .line 122
    const-string v7, "DEBUG: close folder"

    .line 123
    .line 124
    invoke-virtual {v6, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_7
    invoke-virtual {v5, v4}, Lk9/e;->close(Z)V
    :try_end_3
    .catch Ljavax/mail/MessagingException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_0

    .line 128
    .line 129
    .line 130
    :catch_0
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :goto_4
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 134
    throw p1
.end method


# virtual methods
.method public a(Lj9/m;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lj9/m;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lj9/m;->h()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lj9/m;->e()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lj9/m;->f()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0, p1}, Lk9/k;->o(Lj9/m;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p1}, Lj9/m;->f()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    iget-boolean v0, p0, Ljavax/mail/Service;->debug:Z

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 39
    .line 40
    const-string v1, "DEBUG: IMAPStore connection dead"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    iget-boolean v0, p0, Lk9/k;->x:Z

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    invoke-virtual {p1}, Lj9/m;->j()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-direct {p0, p1}, Lk9/k;->d(Z)V

    .line 54
    .line 55
    .line 56
    :cond_3
    return-void
.end method

.method public b()Z
    .locals 3

    .line 1
    iget-object v0, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "mail."

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lk9/k;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, ".allowreadonlyselect"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const-string v1, "true"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    return v0

    .line 40
    :cond_0
    const/4 v0, 0x0

    .line 41
    return v0
.end method

.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lk9/k;->d(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public declared-synchronized close()V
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
    invoke-super {p0}, Ljavax/mail/Service;->isConnected()Z

    .line 3
    .line 4
    .line 5
    move-result v0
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
    const/4 v0, 0x0

    .line 11
    :try_start_1
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 12
    .line 13
    monitor-enter v1
    :try_end_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    :try_start_2
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 15
    .line 16
    invoke-static {v2}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Ljava/util/Vector;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    :try_start_3
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 28
    .line 29
    invoke-static {v1}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 36
    .line 37
    const-string v2, "DEBUG: close() - no connections "

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v1

    .line 44
    goto :goto_2

    .line 45
    :catch_0
    move-exception v1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lk9/k;->c()V
    :try_end_3
    .catch Lj9/l; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 48
    .line 49
    .line 50
    :try_start_4
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 51
    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return-void

    .line 55
    :catchall_1
    move-exception v0

    .line 56
    goto :goto_3

    .line 57
    :cond_2
    :try_start_5
    invoke-virtual {p0}, Lk9/k;->n()Ll9/i;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 62
    .line 63
    monitor-enter v1
    :try_end_5
    .catch Lj9/l; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 64
    :try_start_6
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 65
    .line 66
    invoke-static {v2}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v2, v0}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 74
    :try_start_7
    invoke-virtual {v0}, Ll9/i;->o0()V
    :try_end_7
    .catch Lj9/l; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 75
    .line 76
    .line 77
    :try_start_8
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 78
    .line 79
    .line 80
    monitor-exit p0

    .line 81
    return-void

    .line 82
    :catchall_2
    move-exception v2

    .line 83
    :try_start_9
    monitor-exit v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 84
    :try_start_a
    throw v2
    :try_end_a
    .catch Lj9/l; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 85
    :catchall_3
    move-exception v2

    .line 86
    :try_start_b
    monitor-exit v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 87
    :try_start_c
    throw v2
    :try_end_c
    .catch Lj9/l; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 88
    :goto_1
    :try_start_d
    invoke-virtual {p0}, Lk9/k;->c()V

    .line 89
    .line 90
    .line 91
    new-instance v2, Ljavax/mail/MessagingException;

    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 98
    .line 99
    .line 100
    throw v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 101
    :goto_2
    :try_start_e
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V

    .line 102
    .line 103
    .line 104
    throw v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 105
    :goto_3
    monitor-exit p0

    .line 106
    throw v0
.end method

.method public final e(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 5
    .line 6
    invoke-static {v1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 15
    .line 16
    :goto_0
    if-gez v1, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, Lk9/k;->z:Lk9/k$a;

    .line 19
    .line 20
    invoke-static {p1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Ljava/util/Vector;->removeAllElements()V

    .line 25
    .line 26
    .line 27
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    iget-object p1, p0, Lk9/k;->z:Lk9/k$a;

    .line 29
    .line 30
    invoke-static {p1}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    iget-object p1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 37
    .line 38
    const-string v0, "DEBUG: removed all authenticated connections"

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    :try_start_1
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 47
    .line 48
    invoke-static {v2}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2, v1}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Ll9/i;

    .line 57
    .line 58
    invoke-virtual {v2, p0}, Lj9/k;->m(Lj9/n;)V

    .line 59
    .line 60
    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    invoke-virtual {v2}, Ll9/i;->c()V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {v2}, Ll9/i;->o0()V
    :try_end_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    .line 70
    :catch_0
    :goto_1
    add-int/lit8 v1, v1, -0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    throw p1
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Lk9/k;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Ljavax/mail/Service;->finalize()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/k;->close()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public g()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 2
    .line 3
    invoke-static {v0}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public declared-synchronized getDefaultFolder()Ljavax/mail/Folder;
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
    invoke-direct {p0}, Lk9/k;->checkConnected()V

    .line 3
    .line 4
    .line 5
    new-instance v0, Lk9/c;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lk9/c;-><init>(Lk9/k;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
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

.method public declared-synchronized getFolder(Ljava/lang/String;)Ljavax/mail/Folder;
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
    invoke-direct {p0}, Lk9/k;->checkConnected()V

    .line 3
    new-instance v0, Lk9/e;

    const v1, 0xffff

    invoke-direct {v0, p1, v1, p0}, Lk9/e;-><init>(Ljava/lang/String;CLk9/k;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized getFolder(Ljavax/mail/URLName;)Ljavax/mail/Folder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    invoke-direct {p0}, Lk9/k;->checkConnected()V

    .line 6
    new-instance v0, Lk9/e;

    invoke-virtual {p1}, Ljavax/mail/URLName;->getFile()Ljava/lang/String;

    move-result-object p1

    const v1, 0xffff

    invoke-direct {v0, p1, v1, p0}, Lk9/e;-><init>(Ljava/lang/String;CLk9/k;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public getPersonalNamespaces()[Ljavax/mail/Folder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/k;->j()Ll9/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, Ll9/q;->a:[Ll9/q$a;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, v0, v1}, Lk9/k;->u([Ll9/q$a;Ljava/lang/String;)[Ljavax/mail/Folder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_1
    :goto_0
    invoke-super {p0}, Ljavax/mail/Store;->getPersonalNamespaces()[Ljavax/mail/Folder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public declared-synchronized getQuota(Ljava/lang/String;)[Ljavax/mail/Quota;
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
    invoke-direct {p0}, Lk9/k;->checkConnected()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_1
    invoke-virtual {p0}, Lk9/k;->n()Ll9/i;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Ll9/i;->e0(Ljava/lang/String;)[Ljavax/mail/Quota;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_1
    .catch Lj9/d; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 14
    :try_start_2
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 15
    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-object p1

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_4

    .line 21
    :catchall_1
    move-exception p1

    .line 22
    goto :goto_3

    .line 23
    :catch_0
    move-exception p1

    .line 24
    goto :goto_0

    .line 25
    :catch_1
    move-exception p1

    .line 26
    goto :goto_1

    .line 27
    :catch_2
    move-exception p1

    .line 28
    goto :goto_2

    .line 29
    :goto_0
    :try_start_3
    new-instance v1, Ljavax/mail/MessagingException;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-direct {v1, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 36
    .line 37
    .line 38
    throw v1

    .line 39
    :goto_1
    new-instance v1, Ljavax/mail/StoreClosedException;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {v1, p0, p1}, Ljavax/mail/StoreClosedException;-><init>(Ljavax/mail/Store;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw v1

    .line 49
    :goto_2
    new-instance v1, Ljavax/mail/MessagingException;

    .line 50
    .line 51
    const-string v2, "QUOTA not supported"

    .line 52
    .line 53
    invoke-direct {v1, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 54
    .line 55
    .line 56
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 57
    :goto_3
    :try_start_4
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V

    .line 58
    .line 59
    .line 60
    if-nez v0, :cond_0

    .line 61
    .line 62
    invoke-virtual {p0}, Lk9/k;->c()V

    .line 63
    .line 64
    .line 65
    :cond_0
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 66
    :goto_4
    monitor-exit p0

    .line 67
    throw p1
.end method

.method public getSharedNamespaces()[Ljavax/mail/Folder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/k;->j()Ll9/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, Ll9/q;->c:[Ll9/q$a;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, v0, v1}, Lk9/k;->u([Ll9/q$a;Ljava/lang/String;)[Ljavax/mail/Folder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_1
    :goto_0
    invoke-super {p0}, Ljavax/mail/Store;->getSharedNamespaces()[Ljavax/mail/Folder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public getUserNamespaces(Ljava/lang/String;)[Ljavax/mail/Folder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/k;->j()Ll9/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, Ll9/q;->b:[Ll9/q$a;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, v0, p1}, Lk9/k;->u([Ll9/q$a;Ljava/lang/String;)[Ljavax/mail/Folder;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Ljavax/mail/Store;->getUserNamespaces(Ljava/lang/String;)[Ljavax/mail/Folder;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lk9/k;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public i()I
    .locals 1

    .line 1
    iget v0, p0, Lk9/k;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public declared-synchronized isConnected()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/k;->x:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-super {p0, v0}, Ljavax/mail/Service;->setConnected(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return v0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    goto :goto_3

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :try_start_1
    invoke-virtual {p0}, Lk9/k;->n()Ll9/i;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ll9/i;->s0()V
    :try_end_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    :try_start_2
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :catchall_1
    move-exception v1

    .line 27
    goto :goto_1

    .line 28
    :catch_0
    nop

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    :try_start_3
    invoke-virtual {p0}, Lk9/k;->c()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    :try_start_4
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V

    .line 36
    .line 37
    .line 38
    throw v1

    .line 39
    :goto_2
    invoke-super {p0}, Ljavax/mail/Service;->isConnected()Z

    .line 40
    .line 41
    .line 42
    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 43
    monitor-exit p0

    .line 44
    return v0

    .line 45
    :goto_3
    monitor-exit p0

    .line 46
    throw v0
.end method

.method public final declared-synchronized j()Ll9/q;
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
    invoke-direct {p0}, Lk9/k;->checkConnected()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lk9/k;->o:Ll9/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :try_start_1
    invoke-virtual {p0}, Lk9/k;->n()Ll9/i;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ll9/i;->r0()Ll9/q;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Lk9/k;->o:Ll9/q;
    :try_end_1
    .catch Lj9/d; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    .line 20
    :try_start_2
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_3

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_4

    .line 26
    :catchall_1
    move-exception v1

    .line 27
    goto :goto_2

    .line 28
    :catch_0
    move-exception v1

    .line 29
    goto :goto_0

    .line 30
    :catch_1
    move-exception v1

    .line 31
    goto :goto_1

    .line 32
    :goto_0
    :try_start_3
    new-instance v2, Ljavax/mail/MessagingException;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 39
    .line 40
    .line 41
    throw v2

    .line 42
    :goto_1
    new-instance v2, Ljavax/mail/StoreClosedException;

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-direct {v2, p0, v1}, Ljavax/mail/StoreClosedException;-><init>(Ljavax/mail/Store;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 52
    :goto_2
    :try_start_4
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V

    .line 53
    .line 54
    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    invoke-virtual {p0}, Lk9/k;->c()V

    .line 58
    .line 59
    .line 60
    :cond_0
    throw v1

    .line 61
    :catch_2
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V

    .line 62
    .line 63
    .line 64
    if-nez v0, :cond_1

    .line 65
    .line 66
    invoke-virtual {p0}, Lk9/k;->c()V

    .line 67
    .line 68
    .line 69
    :cond_1
    :goto_3
    iget-object v0, p0, Lk9/k;->o:Ll9/q;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 70
    .line 71
    monitor-exit p0

    .line 72
    return-object v0

    .line 73
    :goto_4
    monitor-exit p0

    .line 74
    throw v0
.end method

.method public k(Lk9/e;)Ll9/i;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    move-object v1, v0

    .line 3
    :goto_1
    if-eqz v1, :cond_0

    .line 4
    .line 5
    return-object v1

    .line 6
    :cond_0
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 7
    .line 8
    monitor-enter v2

    .line 9
    :try_start_0
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 10
    .line 11
    invoke-static {v3}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Ljava/util/Vector;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_4

    .line 20
    .line 21
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 22
    .line 23
    invoke-static {v3}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const/4 v4, 0x1

    .line 32
    if-ne v3, v4, :cond_1

    .line 33
    .line 34
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 35
    .line 36
    invoke-static {v3}, Lk9/k$a;->d(Lk9/k$a;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_4

    .line 41
    .line 42
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 43
    .line 44
    invoke-static {v3}, Lk9/k$a;->e(Lk9/k$a;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_1

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto/16 :goto_9

    .line 53
    .line 54
    :cond_1
    iget-boolean v1, p0, Ljavax/mail/Service;->debug:Z

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    iget-object v1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 59
    .line 60
    new-instance v3, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    const-string v4, "DEBUG: connection available -- size: "

    .line 63
    .line 64
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iget-object v4, p0, Lk9/k;->z:Lk9/k$a;

    .line 68
    .line 69
    invoke-static {v4}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-virtual {v4}, Ljava/util/Vector;->size()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 88
    .line 89
    invoke-static {v1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v1}, Ljava/util/Vector;->lastElement()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Ll9/i;

    .line 98
    .line 99
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 100
    .line 101
    invoke-static {v3}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-virtual {v3, v1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 109
    .line 110
    .line 111
    move-result-wide v3

    .line 112
    invoke-virtual {v1}, Lj9/k;->g()J

    .line 113
    .line 114
    .line 115
    move-result-wide v5

    .line 116
    sub-long/2addr v3, v5

    .line 117
    iget-object v5, p0, Lk9/k;->z:Lk9/k$a;

    .line 118
    .line 119
    invoke-static {v5}, Lk9/k$a;->u(Lk9/k$a;)J

    .line 120
    .line 121
    .line 122
    move-result-wide v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    cmp-long v7, v3, v5

    .line 124
    .line 125
    if-lez v7, :cond_3

    .line 126
    .line 127
    :try_start_1
    invoke-virtual {v1}, Ll9/i;->s0()V
    :try_end_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :catch_0
    :try_start_2
    invoke-virtual {v1, p0}, Lj9/k;->m(Lj9/n;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1}, Ll9/i;->c()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 135
    .line 136
    .line 137
    :catchall_1
    :try_start_3
    monitor-exit v2

    .line 138
    goto/16 :goto_0

    .line 139
    .line 140
    :cond_3
    :goto_2
    invoke-virtual {v1, p0}, Lj9/k;->m(Lj9/n;)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_8

    .line 144
    .line 145
    :cond_4
    :goto_3
    iget-boolean v3, p0, Ljavax/mail/Service;->debug:Z

    .line 146
    .line 147
    if-eqz v3, :cond_5

    .line 148
    .line 149
    iget-object v3, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 150
    .line 151
    const-string v4, "DEBUG: no connections in the pool, creating a new one"

    .line 152
    .line 153
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 154
    .line 155
    .line 156
    :cond_5
    :try_start_4
    iget-boolean v3, p0, Lk9/k;->v:Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 157
    .line 158
    if-eqz v3, :cond_6

    .line 159
    .line 160
    :try_start_5
    iget-object v3, p0, Lk9/k;->i:Ljava/lang/String;

    .line 161
    .line 162
    invoke-static {v3}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 163
    .line 164
    .line 165
    move-result-object v3
    :try_end_5
    .catch Ljava/net/UnknownHostException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 166
    move-object v4, v3

    .line 167
    goto :goto_4

    .line 168
    :catch_1
    nop

    .line 169
    goto :goto_5

    .line 170
    :catch_2
    move-object v4, v0

    .line 171
    :goto_4
    :try_start_6
    iget-object v3, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 172
    .line 173
    iget v5, p0, Lk9/k;->d:I

    .line 174
    .line 175
    iget-object v6, p0, Lk9/k;->a:Ljava/lang/String;

    .line 176
    .line 177
    iget-object v8, p0, Lk9/k;->j:Ljava/lang/String;

    .line 178
    .line 179
    const/4 v7, 0x0

    .line 180
    invoke-virtual/range {v3 .. v8}, Ljavax/mail/Session;->requestPasswordAuthentication(Ljava/net/InetAddress;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljavax/mail/PasswordAuthentication;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    if-eqz v3, :cond_6

    .line 185
    .line 186
    invoke-virtual {v3}, Ljavax/mail/PasswordAuthentication;->getUserName()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    iput-object v4, p0, Lk9/k;->j:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v3}, Ljavax/mail/PasswordAuthentication;->getPassword()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    iput-object v3, p0, Lk9/k;->k:Ljava/lang/String;

    .line 197
    .line 198
    :cond_6
    new-instance v11, Ll9/i;

    .line 199
    .line 200
    iget-object v4, p0, Lk9/k;->a:Ljava/lang/String;

    .line 201
    .line 202
    iget-object v5, p0, Lk9/k;->i:Ljava/lang/String;

    .line 203
    .line 204
    iget v6, p0, Lk9/k;->d:I

    .line 205
    .line 206
    iget-object v3, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 207
    .line 208
    invoke-virtual {v3}, Ljavax/mail/Session;->getDebug()Z

    .line 209
    .line 210
    .line 211
    move-result v7

    .line 212
    iget-object v3, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 213
    .line 214
    invoke-virtual {v3}, Ljavax/mail/Session;->getDebugOut()Ljava/io/PrintStream;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    iget-object v3, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 219
    .line 220
    invoke-virtual {v3}, Ljavax/mail/Session;->getProperties()Ljava/util/Properties;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    iget-boolean v10, p0, Lk9/k;->c:Z

    .line 225
    .line 226
    move-object v3, v11

    .line 227
    invoke-direct/range {v3 .. v10}, Ll9/i;-><init>(Ljava/lang/String;Ljava/lang/String;IZLjava/io/PrintStream;Ljava/util/Properties;Z)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 228
    .line 229
    .line 230
    :try_start_7
    iget-object v1, p0, Lk9/k;->j:Ljava/lang/String;

    .line 231
    .line 232
    iget-object v3, p0, Lk9/k;->k:Ljava/lang/String;

    .line 233
    .line 234
    invoke-virtual {p0, v11, v1, v3}, Lk9/k;->t(Ll9/i;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 235
    .line 236
    .line 237
    goto :goto_7

    .line 238
    :catch_3
    nop

    .line 239
    move-object v1, v11

    .line 240
    :goto_5
    if-eqz v1, :cond_7

    .line 241
    .line 242
    :try_start_8
    invoke-virtual {v1}, Ll9/i;->c()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 243
    .line 244
    .line 245
    goto :goto_6

    .line 246
    :catch_4
    nop

    .line 247
    :cond_7
    :goto_6
    move-object v11, v0

    .line 248
    :goto_7
    if-eqz v11, :cond_a

    .line 249
    .line 250
    move-object v1, v11

    .line 251
    :goto_8
    :try_start_9
    invoke-virtual {p0}, Lk9/k;->z()V

    .line 252
    .line 253
    .line 254
    if-eqz p1, :cond_9

    .line 255
    .line 256
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 257
    .line 258
    invoke-static {v3}, Lk9/k$a;->f(Lk9/k$a;)Ljava/util/Vector;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    if-nez v3, :cond_8

    .line 263
    .line 264
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 265
    .line 266
    new-instance v4, Ljava/util/Vector;

    .line 267
    .line 268
    invoke-direct {v4}, Ljava/util/Vector;-><init>()V

    .line 269
    .line 270
    .line 271
    invoke-static {v3, v4}, Lk9/k$a;->g(Lk9/k$a;Ljava/util/Vector;)V

    .line 272
    .line 273
    .line 274
    :cond_8
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 275
    .line 276
    invoke-static {v3}, Lk9/k$a;->f(Lk9/k$a;)Ljava/util/Vector;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    invoke-virtual {v3, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    :cond_9
    monitor-exit v2

    .line 284
    goto/16 :goto_1

    .line 285
    .line 286
    :cond_a
    new-instance p1, Ljavax/mail/MessagingException;

    .line 287
    .line 288
    const-string v0, "connection failure"

    .line 289
    .line 290
    invoke-direct {p1, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw p1

    .line 294
    :goto_9
    monitor-exit v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 295
    throw p1
.end method

.method public l()Ljavax/mail/Session;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()I
    .locals 1

    .line 1
    iget v0, p0, Lk9/k;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public n()Ll9/i;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, v0

    .line 3
    :goto_0
    if-eqz v1, :cond_0

    .line 4
    .line 5
    return-object v1

    .line 6
    :cond_0
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 7
    .line 8
    monitor-enter v2

    .line 9
    :try_start_0
    invoke-direct {p0}, Lk9/k;->A()V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 13
    .line 14
    invoke-static {v3}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v3}, Ljava/util/Vector;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_4

    .line 23
    .line 24
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 25
    .line 26
    invoke-static {v3}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    iget-object v3, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 33
    .line 34
    const-string v4, "DEBUG: getStoreProtocol() - no connections in the pool, creating a new one"

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    goto/16 :goto_7

    .line 42
    .line 43
    :cond_1
    :goto_1
    :try_start_1
    new-instance v11, Ll9/i;

    .line 44
    .line 45
    iget-object v4, p0, Lk9/k;->a:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v5, p0, Lk9/k;->i:Ljava/lang/String;

    .line 48
    .line 49
    iget v6, p0, Lk9/k;->d:I

    .line 50
    .line 51
    iget-object v3, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 52
    .line 53
    invoke-virtual {v3}, Ljavax/mail/Session;->getDebug()Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    iget-object v3, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 58
    .line 59
    invoke-virtual {v3}, Ljavax/mail/Session;->getDebugOut()Ljava/io/PrintStream;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    iget-object v3, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 64
    .line 65
    invoke-virtual {v3}, Ljavax/mail/Session;->getProperties()Ljava/util/Properties;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    iget-boolean v10, p0, Lk9/k;->c:Z

    .line 70
    .line 71
    move-object v3, v11

    .line 72
    invoke-direct/range {v3 .. v10}, Ll9/i;-><init>(Ljava/lang/String;Ljava/lang/String;IZLjava/io/PrintStream;Ljava/util/Properties;Z)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    .line 74
    .line 75
    :try_start_2
    iget-object v1, p0, Lk9/k;->j:Ljava/lang/String;

    .line 76
    .line 77
    iget-object v3, p0, Lk9/k;->k:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p0, v11, v1, v3}, Lk9/k;->t(Ll9/i;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    .line 81
    .line 82
    goto :goto_4

    .line 83
    :catch_0
    nop

    .line 84
    move-object v1, v11

    .line 85
    goto :goto_2

    .line 86
    :catch_1
    nop

    .line 87
    :goto_2
    if-eqz v1, :cond_2

    .line 88
    .line 89
    :try_start_3
    invoke-virtual {v1}, Ll9/i;->o0()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 90
    .line 91
    .line 92
    goto :goto_3

    .line 93
    :catch_2
    nop

    .line 94
    :cond_2
    :goto_3
    move-object v11, v0

    .line 95
    :goto_4
    if-eqz v11, :cond_3

    .line 96
    .line 97
    :try_start_4
    invoke-virtual {v11, p0}, Lj9/k;->a(Lj9/n;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 101
    .line 102
    invoke-static {v1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1, v11}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_3
    new-instance v0, Lj9/g;

    .line 111
    .line 112
    const-string v1, "failed to create new store connection"

    .line 113
    .line 114
    invoke-direct {v0, v1}, Lj9/g;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v0

    .line 118
    :cond_4
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 119
    .line 120
    invoke-static {v1}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-eqz v1, :cond_5

    .line 125
    .line 126
    iget-object v1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 127
    .line 128
    new-instance v3, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    const-string v4, "DEBUG: getStoreProtocol() - connection available -- size: "

    .line 131
    .line 132
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    iget-object v4, p0, Lk9/k;->z:Lk9/k$a;

    .line 136
    .line 137
    invoke-static {v4}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-virtual {v4}, Ljava/util/Vector;->size()I

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :cond_5
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 156
    .line 157
    invoke-static {v1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v1}, Ljava/util/Vector;->firstElement()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    move-object v11, v1

    .line 166
    check-cast v11, Ll9/i;

    .line 167
    .line 168
    :goto_5
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 169
    .line 170
    invoke-static {v1}, Lk9/k$a;->e(Lk9/k$a;)Z

    .line 171
    .line 172
    .line 173
    move-result v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 174
    if-eqz v1, :cond_6

    .line 175
    .line 176
    :try_start_5
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 177
    .line 178
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 179
    .line 180
    .line 181
    :catch_3
    move-object v1, v0

    .line 182
    goto :goto_6

    .line 183
    :cond_6
    :try_start_6
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 184
    .line 185
    const/4 v3, 0x1

    .line 186
    invoke-static {v1, v3}, Lk9/k$a;->h(Lk9/k$a;Z)V

    .line 187
    .line 188
    .line 189
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 190
    .line 191
    invoke-static {v1}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-eqz v1, :cond_7

    .line 196
    .line 197
    iget-object v1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 198
    .line 199
    const-string v3, "DEBUG: getStoreProtocol() -- storeConnectionInUse"

    .line 200
    .line 201
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    :cond_7
    move-object v1, v11

    .line 205
    :goto_6
    invoke-virtual {p0}, Lk9/k;->z()V

    .line 206
    .line 207
    .line 208
    monitor-exit v2

    .line 209
    goto/16 :goto_0

    .line 210
    .line 211
    :goto_7
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 212
    throw v0
.end method

.method public o(Lj9/m;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lj9/m;->b()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "["

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    const/16 v1, 0x5d

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-lez v1, :cond_0

    .line 22
    .line 23
    add-int/lit8 v4, v1, 0x1

    .line 24
    .line 25
    invoke-virtual {v0, v3, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const-string v5, "[ALERT]"

    .line 30
    .line 31
    invoke-virtual {v4, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    :cond_0
    add-int/2addr v1, v2

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :cond_1
    if-eqz v3, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0, v2, v0}, Ljavax/mail/Store;->notifyStoreListeners(ILjava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {p1}, Lj9/m;->l()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-lez p1, :cond_3

    .line 64
    .line 65
    const/4 p1, 0x2

    .line 66
    invoke-virtual {p0, p1, v0}, Ljavax/mail/Store;->notifyStoreListeners(ILjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_0
    return-void
.end method

.method public declared-synchronized p(Ljava/lang/String;)Z
    .locals 3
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
    invoke-virtual {p0}, Lk9/k;->n()Ll9/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1
    :try_end_0
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    :try_start_1
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :catchall_1
    move-exception p1

    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception p1

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    :try_start_2
    invoke-virtual {p0}, Lk9/k;->c()V

    .line 24
    .line 25
    .line 26
    :cond_0
    new-instance v1, Ljavax/mail/MessagingException;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-direct {v1, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 33
    .line 34
    .line 35
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 36
    :goto_0
    :try_start_3
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V

    .line 37
    .line 38
    .line 39
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 40
    :goto_1
    monitor-exit p0

    .line 41
    throw p1
.end method

.method public declared-synchronized protocolConnect(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    if-eqz p1, :cond_7

    .line 3
    .line 4
    if-eqz p4, :cond_7

    .line 5
    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    goto/16 :goto_6

    .line 9
    .line 10
    :cond_0
    const/4 v0, -0x1

    .line 11
    if-eq p2, v0, :cond_1

    .line 12
    .line 13
    :try_start_0
    iput p2, p0, Lk9/k;->d:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto/16 :goto_8

    .line 18
    .line 19
    :cond_1
    iget-object p2, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v2, "mail."

    .line 24
    .line 25
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v2, p0, Lk9/k;->a:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, ".port"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p2, v1}, Ljavax/mail/Session;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    if-eqz p2, :cond_2

    .line 47
    .line 48
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    iput p2, p0, Lk9/k;->d:I

    .line 53
    .line 54
    :cond_2
    :goto_0
    iget p2, p0, Lk9/k;->d:I

    .line 55
    .line 56
    if-ne p2, v0, :cond_3

    .line 57
    .line 58
    iget p2, p0, Lk9/k;->b:I

    .line 59
    .line 60
    iput p2, p0, Lk9/k;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    :cond_3
    const/4 p2, 0x0

    .line 63
    :try_start_1
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 64
    .line 65
    monitor-enter v0
    :try_end_1
    .catch Lj9/f; {:try_start_1 .. :try_end_1} :catch_3
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    :try_start_2
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 67
    .line 68
    invoke-static {v1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Ljava/util/Vector;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 77
    if-eqz v1, :cond_5

    .line 78
    .line 79
    :try_start_3
    new-instance v0, Ll9/i;

    .line 80
    .line 81
    iget-object v3, p0, Lk9/k;->a:Ljava/lang/String;

    .line 82
    .line 83
    iget v5, p0, Lk9/k;->d:I

    .line 84
    .line 85
    iget-object v1, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 86
    .line 87
    invoke-virtual {v1}, Ljavax/mail/Session;->getDebug()Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    iget-object v1, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 92
    .line 93
    invoke-virtual {v1}, Ljavax/mail/Session;->getDebugOut()Ljava/io/PrintStream;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    iget-object v1, p0, Ljavax/mail/Service;->session:Ljavax/mail/Session;

    .line 98
    .line 99
    invoke-virtual {v1}, Ljavax/mail/Session;->getProperties()Ljava/util/Properties;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    iget-boolean v9, p0, Lk9/k;->c:Z

    .line 104
    .line 105
    move-object v2, v0

    .line 106
    move-object v4, p1

    .line 107
    invoke-direct/range {v2 .. v9}, Ll9/i;-><init>(Ljava/lang/String;Ljava/lang/String;IZLjava/io/PrintStream;Ljava/util/Properties;Z)V
    :try_end_3
    .catch Lj9/f; {:try_start_3 .. :try_end_3} :catch_3
    .catch Lj9/l; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 108
    .line 109
    .line 110
    :try_start_4
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    .line 111
    .line 112
    if-eqz p2, :cond_4

    .line 113
    .line 114
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 115
    .line 116
    new-instance v1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    const-string v2, "DEBUG: protocolConnect login, host="

    .line 119
    .line 120
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v2, ", user="

    .line 127
    .line 128
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v2, ", password=<non-null>"

    .line 135
    .line 136
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :catch_0
    move-exception p1

    .line 148
    goto :goto_3

    .line 149
    :catch_1
    move-exception p1

    .line 150
    goto :goto_4

    .line 151
    :catch_2
    move-exception p1

    .line 152
    move-object p2, v0

    .line 153
    goto :goto_5

    .line 154
    :cond_4
    :goto_1
    invoke-virtual {p0, v0, p3, p4}, Lk9/k;->t(Ll9/i;Ljava/lang/String;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, p0}, Lj9/k;->a(Lj9/n;)V

    .line 158
    .line 159
    .line 160
    iput-object p1, p0, Lk9/k;->i:Ljava/lang/String;

    .line 161
    .line 162
    iput-object p3, p0, Lk9/k;->j:Ljava/lang/String;

    .line 163
    .line 164
    iput-object p4, p0, Lk9/k;->k:Ljava/lang/String;

    .line 165
    .line 166
    iget-object p1, p0, Lk9/k;->z:Lk9/k$a;

    .line 167
    .line 168
    monitor-enter p1
    :try_end_4
    .catch Lj9/f; {:try_start_4 .. :try_end_4} :catch_2
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 169
    :try_start_5
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    .line 170
    .line 171
    invoke-static {p2}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    invoke-virtual {p2, v0}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    monitor-exit p1

    .line 179
    goto :goto_2

    .line 180
    :catchall_1
    move-exception p2

    .line 181
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 182
    :try_start_6
    throw p2
    :try_end_6
    .catch Lj9/f; {:try_start_6 .. :try_end_6} :catch_2
    .catch Lj9/l; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 183
    :catch_3
    move-exception p1

    .line 184
    goto :goto_5

    .line 185
    :cond_5
    :goto_2
    const/4 p1, 0x1

    .line 186
    :try_start_7
    iput-boolean p1, p0, Lk9/k;->x:Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 187
    .line 188
    monitor-exit p0

    .line 189
    return p1

    .line 190
    :catchall_2
    move-exception p1

    .line 191
    :try_start_8
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 192
    :try_start_9
    throw p1
    :try_end_9
    .catch Lj9/f; {:try_start_9 .. :try_end_9} :catch_3
    .catch Lj9/l; {:try_start_9 .. :try_end_9} :catch_1
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 193
    :goto_3
    :try_start_a
    new-instance p2, Ljavax/mail/MessagingException;

    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p3

    .line 199
    invoke-direct {p2, p3, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 200
    .line 201
    .line 202
    throw p2

    .line 203
    :goto_4
    new-instance p2, Ljavax/mail/MessagingException;

    .line 204
    .line 205
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p3

    .line 209
    invoke-direct {p2, p3, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 210
    .line 211
    .line 212
    throw p2

    .line 213
    :goto_5
    if-eqz p2, :cond_6

    .line 214
    .line 215
    invoke-virtual {p2}, Ll9/i;->c()V

    .line 216
    .line 217
    .line 218
    :cond_6
    new-instance p2, Ljavax/mail/AuthenticationFailedException;

    .line 219
    .line 220
    invoke-virtual {p1}, Lj9/l;->a()Lj9/m;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-virtual {p1}, Lj9/m;->b()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-direct {p2, p1}, Ljavax/mail/AuthenticationFailedException;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw p2

    .line 232
    :cond_7
    :goto_6
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    .line 233
    .line 234
    if-eqz p2, :cond_9

    .line 235
    .line 236
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 237
    .line 238
    new-instance v0, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    const-string v1, "DEBUG: protocolConnect returning false, host="

    .line 241
    .line 242
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string p1, ", user="

    .line 249
    .line 250
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    const-string p1, ", password="

    .line 257
    .line 258
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    if-eqz p4, :cond_8

    .line 262
    .line 263
    const-string p1, "<non-null>"

    .line 264
    .line 265
    goto :goto_7

    .line 266
    :cond_8
    const-string p1, "<null>"

    .line 267
    .line 268
    :goto_7
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 276
    .line 277
    .line 278
    :cond_9
    monitor-exit p0

    .line 279
    const/4 p1, 0x0

    .line 280
    return p1

    .line 281
    :goto_8
    monitor-exit p0

    .line 282
    throw p1
.end method

.method public q()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 2
    .line 3
    invoke-static {v0}, Lk9/k$a;->d(Lk9/k$a;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public r()V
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
    invoke-direct {p0}, Lk9/k;->checkConnected()V

    .line 3
    .line 4
    .line 5
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_8

    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_1
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 8
    .line 9
    monitor-enter v1
    :try_end_1
    .catch Lj9/d; {:try_start_1 .. :try_end_1} :catch_7
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_6
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 10
    :try_start_2
    invoke-virtual {p0}, Lk9/k;->n()Ll9/i;

    .line 11
    .line 12
    .line 13
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 14
    :try_start_3
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 15
    .line 16
    invoke-static {v3}, Lk9/k$a;->l(Lk9/k$a;)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_4

    .line 21
    .line 22
    invoke-virtual {v2}, Ll9/i;->h0()V

    .line 23
    .line 24
    .line 25
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    invoke-static {v3, v4}, Lk9/k$a;->n(Lk9/k$a;I)V

    .line 29
    .line 30
    .line 31
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 32
    .line 33
    invoke-static {v3, v2}, Lk9/k$a;->k(Lk9/k$a;Ll9/i;)V

    .line 34
    .line 35
    .line 36
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 37
    :cond_0
    :goto_0
    :try_start_4
    invoke-virtual {v2}, Ll9/i;->A0()Lj9/m;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 42
    .line 43
    monitor-enter v3
    :try_end_4
    .catch Lj9/d; {:try_start_4 .. :try_end_4} :catch_2
    .catch Lj9/g; {:try_start_4 .. :try_end_4} :catch_1
    .catch Lj9/l; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    :try_start_5
    invoke-virtual {v2, v1}, Ll9/i;->y0(Lj9/m;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 54
    :try_start_6
    iget-boolean v3, p0, Lk9/k;->w:Z

    .line 55
    .line 56
    if-eqz v3, :cond_0

    .line 57
    .line 58
    invoke-virtual {v1}, Lj9/m;->l()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_0

    .line 63
    .line 64
    invoke-virtual {v1}, Lj9/m;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const/16 v3, 0x3e8

    .line 69
    .line 70
    invoke-virtual {p0, v3, v1}, Ljavax/mail/Store;->notifyStoreListeners(ILjava/lang/String;)V
    :try_end_6
    .catch Lj9/d; {:try_start_6 .. :try_end_6} :catch_2
    .catch Lj9/g; {:try_start_6 .. :try_end_6} :catch_1
    .catch Lj9/l; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :catchall_0
    move-exception v1

    .line 75
    goto/16 :goto_7

    .line 76
    .line 77
    :catch_0
    move-exception v1

    .line 78
    goto :goto_4

    .line 79
    :catch_1
    move-exception v1

    .line 80
    goto/16 :goto_5

    .line 81
    .line 82
    :catch_2
    move-exception v1

    .line 83
    goto/16 :goto_6

    .line 84
    .line 85
    :catchall_1
    move-exception v1

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    :goto_1
    :try_start_7
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 88
    .line 89
    const/4 v4, 0x0

    .line 90
    invoke-static {v1, v4}, Lk9/k$a;->n(Lk9/k$a;I)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 96
    .line 97
    .line 98
    monitor-exit v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 99
    :try_start_8
    invoke-virtual {p0}, Lk9/k;->i()I

    .line 100
    .line 101
    .line 102
    move-result v1
    :try_end_8
    .catch Lj9/d; {:try_start_8 .. :try_end_8} :catch_2
    .catch Lj9/g; {:try_start_8 .. :try_end_8} :catch_1
    .catch Lj9/l; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 103
    if-lez v1, :cond_3

    .line 104
    .line 105
    int-to-long v3, v1

    .line 106
    :try_start_9
    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V
    :try_end_9
    .catch Ljava/lang/InterruptedException; {:try_start_9 .. :try_end_9} :catch_3
    .catch Lj9/d; {:try_start_9 .. :try_end_9} :catch_2
    .catch Lj9/g; {:try_start_9 .. :try_end_9} :catch_1
    .catch Lj9/l; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 107
    .line 108
    .line 109
    :catch_3
    :cond_3
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 110
    .line 111
    monitor-enter v1

    .line 112
    :try_start_a
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 113
    .line 114
    invoke-static {v3, v0}, Lk9/k$a;->k(Lk9/k$a;Ll9/i;)V

    .line 115
    .line 116
    .line 117
    monitor-exit v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 118
    invoke-virtual {p0, v2}, Lk9/k;->w(Ll9/i;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :catchall_2
    move-exception v0

    .line 123
    :try_start_b
    monitor-exit v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 124
    throw v0

    .line 125
    :goto_2
    :try_start_c
    monitor-exit v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 126
    :try_start_d
    throw v1
    :try_end_d
    .catch Lj9/d; {:try_start_d .. :try_end_d} :catch_2
    .catch Lj9/g; {:try_start_d .. :try_end_d} :catch_1
    .catch Lj9/l; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 127
    :catchall_3
    move-exception v3

    .line 128
    goto :goto_3

    .line 129
    :cond_4
    :try_start_e
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 130
    .line 131
    invoke-virtual {v3}, Ljava/lang/Object;->wait()V
    :try_end_e
    .catch Ljava/lang/InterruptedException; {:try_start_e .. :try_end_e} :catch_4
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    .line 132
    .line 133
    .line 134
    :catch_4
    :try_start_f
    monitor-exit v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 135
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 136
    .line 137
    monitor-enter v3

    .line 138
    :try_start_10
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 139
    .line 140
    invoke-static {v1, v0}, Lk9/k$a;->k(Lk9/k$a;Ll9/i;)V

    .line 141
    .line 142
    .line 143
    monitor-exit v3
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    .line 144
    invoke-virtual {p0, v2}, Lk9/k;->w(Ll9/i;)V

    .line 145
    .line 146
    .line 147
    if-nez v2, :cond_5

    .line 148
    .line 149
    invoke-virtual {p0}, Lk9/k;->c()V

    .line 150
    .line 151
    .line 152
    :cond_5
    return-void

    .line 153
    :catchall_4
    move-exception v0

    .line 154
    :try_start_11
    monitor-exit v3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 155
    throw v0

    .line 156
    :catchall_5
    move-exception v3

    .line 157
    move-object v2, v0

    .line 158
    :goto_3
    :try_start_12
    monitor-exit v1
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    .line 159
    :try_start_13
    throw v3
    :try_end_13
    .catch Lj9/d; {:try_start_13 .. :try_end_13} :catch_2
    .catch Lj9/g; {:try_start_13 .. :try_end_13} :catch_1
    .catch Lj9/l; {:try_start_13 .. :try_end_13} :catch_0
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    .line 160
    :catchall_6
    move-exception v1

    .line 161
    move-object v2, v0

    .line 162
    goto :goto_7

    .line 163
    :catch_5
    move-exception v1

    .line 164
    move-object v2, v0

    .line 165
    goto :goto_4

    .line 166
    :catch_6
    move-exception v1

    .line 167
    move-object v2, v0

    .line 168
    goto :goto_5

    .line 169
    :catch_7
    move-exception v1

    .line 170
    move-object v2, v0

    .line 171
    goto :goto_6

    .line 172
    :goto_4
    :try_start_14
    new-instance v3, Ljavax/mail/MessagingException;

    .line 173
    .line 174
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    invoke-direct {v3, v4, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 179
    .line 180
    .line 181
    throw v3

    .line 182
    :goto_5
    new-instance v3, Ljavax/mail/StoreClosedException;

    .line 183
    .line 184
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-direct {v3, p0, v1}, Ljavax/mail/StoreClosedException;-><init>(Ljavax/mail/Store;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw v3

    .line 192
    :goto_6
    new-instance v3, Ljavax/mail/MessagingException;

    .line 193
    .line 194
    const-string v4, "IDLE not supported"

    .line 195
    .line 196
    invoke-direct {v3, v4, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 197
    .line 198
    .line 199
    throw v3
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_0

    .line 200
    :goto_7
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 201
    .line 202
    monitor-enter v3

    .line 203
    :try_start_15
    iget-object v4, p0, Lk9/k;->z:Lk9/k$a;

    .line 204
    .line 205
    invoke-static {v4, v0}, Lk9/k$a;->k(Lk9/k$a;Ll9/i;)V

    .line 206
    .line 207
    .line 208
    monitor-exit v3
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_7

    .line 209
    invoke-virtual {p0, v2}, Lk9/k;->w(Ll9/i;)V

    .line 210
    .line 211
    .line 212
    if-nez v2, :cond_6

    .line 213
    .line 214
    invoke-virtual {p0}, Lk9/k;->c()V

    .line 215
    .line 216
    .line 217
    :cond_6
    throw v1

    .line 218
    :catchall_7
    move-exception v0

    .line 219
    :try_start_16
    monitor-exit v3
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_7

    .line 220
    throw v0

    .line 221
    :catchall_8
    move-exception v0

    .line 222
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_8

    .line 223
    throw v0
.end method

.method public s()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 5
    .line 6
    invoke-static {v1}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 13
    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v3, "DEBUG: current size: "

    .line 17
    .line 18
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 22
    .line 23
    invoke-static {v3}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v3, "   pool size: "

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 40
    .line 41
    invoke-static {v3}, Lk9/k$a;->q(Lk9/k$a;)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception v1

    .line 57
    goto :goto_2

    .line 58
    :cond_0
    :goto_0
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 59
    .line 60
    invoke-static {v1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 69
    .line 70
    invoke-static {v2}, Lk9/k$a;->q(Lk9/k$a;)I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-lt v1, v2, :cond_1

    .line 75
    .line 76
    const/4 v1, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    const/4 v1, 0x0

    .line 79
    :goto_1
    monitor-exit v0

    .line 80
    return v1

    .line 81
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    throw v1
.end method

.method public declared-synchronized setQuota(Ljavax/mail/Quota;)V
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
    invoke-direct {p0}, Lk9/k;->checkConnected()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_1
    invoke-virtual {p0}, Lk9/k;->n()Ll9/i;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Ll9/i;->J0(Ljavax/mail/Quota;)V
    :try_end_1
    .catch Lj9/d; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 11
    .line 12
    .line 13
    :try_start_2
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 14
    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_4

    .line 20
    :catchall_1
    move-exception p1

    .line 21
    goto :goto_3

    .line 22
    :catch_0
    move-exception p1

    .line 23
    goto :goto_0

    .line 24
    :catch_1
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :catch_2
    move-exception p1

    .line 27
    goto :goto_2

    .line 28
    :goto_0
    :try_start_3
    new-instance v1, Ljavax/mail/MessagingException;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-direct {v1, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    throw v1

    .line 38
    :goto_1
    new-instance v1, Ljavax/mail/StoreClosedException;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {v1, p0, p1}, Ljavax/mail/StoreClosedException;-><init>(Ljavax/mail/Store;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v1

    .line 48
    :goto_2
    new-instance v1, Ljavax/mail/MessagingException;

    .line 49
    .line 50
    const-string v2, "QUOTA not supported"

    .line 51
    .line 52
    invoke-direct {v1, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 53
    .line 54
    .line 55
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 56
    :goto_3
    :try_start_4
    invoke-virtual {p0, v0}, Lk9/k;->w(Ll9/i;)V

    .line 57
    .line 58
    .line 59
    if-nez v0, :cond_0

    .line 60
    .line 61
    invoke-virtual {p0}, Lk9/k;->c()V

    .line 62
    .line 63
    .line 64
    :cond_0
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 65
    :goto_4
    monitor-exit p0

    .line 66
    throw p1
.end method

.method public final t(Ll9/i;Ljava/lang/String;Ljava/lang/String;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lk9/k;->s:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "STARTTLS"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ll9/i;->K0()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ll9/i;->w()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p1}, Ll9/i;->i0()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-virtual {p1}, Ll9/i;->b0()Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, ""

    .line 31
    .line 32
    const-string v2, "__PRELOGIN__"

    .line 33
    .line 34
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lk9/k;->m:Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-object v0, p0, Lk9/k;->l:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    move-object v0, p2

    .line 48
    :goto_0
    iget-boolean v1, p0, Lk9/k;->t:Z

    .line 49
    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    iget-object v4, p0, Lk9/k;->u:[Ljava/lang/String;

    .line 53
    .line 54
    iget-object v5, p0, Lk9/k;->n:Ljava/lang/String;

    .line 55
    .line 56
    move-object v3, p1

    .line 57
    move-object v6, v0

    .line 58
    move-object v7, p2

    .line 59
    move-object v8, p3

    .line 60
    invoke-virtual/range {v3 .. v8}, Ll9/i;->C0([Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_4
    invoke-virtual {p1}, Ll9/i;->i0()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_5
    const-string v1, "AUTH=PLAIN"

    .line 71
    .line 72
    invoke-virtual {p1, v1}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_6

    .line 77
    .line 78
    iget-boolean v1, p0, Lk9/k;->r:Z

    .line 79
    .line 80
    if-nez v1, :cond_6

    .line 81
    .line 82
    invoke-virtual {p1, v0, p2, p3}, Ll9/i;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_6
    const-string v0, "AUTH-LOGIN"

    .line 87
    .line 88
    invoke-virtual {p1, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_7

    .line 93
    .line 94
    const-string v0, "AUTH=LOGIN"

    .line 95
    .line 96
    invoke-virtual {p1, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_8

    .line 101
    .line 102
    :cond_7
    iget-boolean v0, p0, Lk9/k;->p:Z

    .line 103
    .line 104
    if-nez v0, :cond_8

    .line 105
    .line 106
    invoke-virtual {p1, p2, p3}, Ll9/i;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_8
    const-string v0, "LOGINDISABLED"

    .line 111
    .line 112
    invoke-virtual {p1, v0}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-nez v0, :cond_b

    .line 117
    .line 118
    invoke-virtual {p1, p2, p3}, Ll9/i;->n0(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    :goto_1
    iget-object p2, p0, Lk9/k;->l:Ljava/lang/String;

    .line 122
    .line 123
    if-eqz p2, :cond_9

    .line 124
    .line 125
    invoke-virtual {p1, p2}, Ll9/i;->z0(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    :cond_9
    invoke-virtual {p1, v2}, Ll9/i;->f0(Ljava/lang/String;)Z

    .line 129
    .line 130
    .line 131
    move-result p2

    .line 132
    if-eqz p2, :cond_a

    .line 133
    .line 134
    :try_start_0
    invoke-virtual {p1}, Ll9/i;->w()V
    :try_end_0
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_1

    .line 135
    .line 136
    .line 137
    goto :goto_2

    .line 138
    :catch_0
    move-exception p1

    .line 139
    throw p1

    .line 140
    :catch_1
    :cond_a
    :goto_2
    return-void

    .line 141
    :cond_b
    new-instance p1, Lj9/l;

    .line 142
    .line 143
    const-string p2, "No login methods supported!"

    .line 144
    .line 145
    invoke-direct {p1, p2}, Lj9/l;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p1
.end method

.method public final u([Ll9/q$a;Ljava/lang/String;)[Ljavax/mail/Folder;
    .locals 8

    .line 1
    array-length v0, p1

    .line 2
    new-array v1, v0, [Ljavax/mail/Folder;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    if-lt v3, v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    aget-object v4, p1, v3

    .line 10
    .line 11
    iget-object v4, v4, Ll9/q$a;->a:Ljava/lang/String;

    .line 12
    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-lez v5, :cond_2

    .line 20
    .line 21
    add-int/lit8 v5, v5, -0x1

    .line 22
    .line 23
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    aget-object v7, p1, v3

    .line 28
    .line 29
    iget-char v7, v7, Ll9/q$a;->b:C

    .line 30
    .line 31
    if-ne v6, v7, :cond_2

    .line 32
    .line 33
    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    :cond_2
    :goto_1
    new-instance v5, Lk9/e;

    .line 55
    .line 56
    aget-object v6, p1, v3

    .line 57
    .line 58
    iget-char v6, v6, Ll9/q$a;->b:C

    .line 59
    .line 60
    if-nez p2, :cond_3

    .line 61
    .line 62
    const/4 v7, 0x1

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    const/4 v7, 0x0

    .line 65
    :goto_2
    invoke-direct {v5, v4, v6, p0, v7}, Lk9/e;-><init>(Ljava/lang/String;CLk9/k;Z)V

    .line 66
    .line 67
    .line 68
    aput-object v5, v1, v3

    .line 69
    .line 70
    add-int/lit8 v3, v3, 0x1

    .line 71
    .line 72
    goto :goto_0
.end method

.method public v(Lk9/e;Ll9/i;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    if-eqz p2, :cond_2

    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Lk9/k;->s()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2, p0}, Lj9/k;->a(Lj9/n;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 16
    .line 17
    invoke-static {v1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, p2}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    iget-boolean p2, p0, Ljavax/mail/Service;->debug:Z

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    iget-object p2, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 29
    .line 30
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v2, "DEBUG: added an Authenticated connection -- size: "

    .line 33
    .line 34
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 38
    .line 39
    invoke-static {v2}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2}, Ljava/util/Vector;->size()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    iget-boolean v1, p0, Ljavax/mail/Service;->debug:Z

    .line 61
    .line 62
    if-eqz v1, :cond_1

    .line 63
    .line 64
    iget-object v1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 65
    .line 66
    const-string v2, "DEBUG: pool is full, not adding an Authenticated connection"

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    .line 71
    :cond_1
    :try_start_1
    invoke-virtual {p2}, Ll9/i;->o0()V
    :try_end_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    .line 73
    .line 74
    :catch_0
    :cond_2
    :goto_0
    :try_start_2
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    .line 75
    .line 76
    invoke-static {p2}, Lk9/k$a;->f(Lk9/k$a;)Ljava/util/Vector;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    if-eqz p2, :cond_3

    .line 81
    .line 82
    iget-object p2, p0, Lk9/k;->z:Lk9/k$a;

    .line 83
    .line 84
    invoke-static {p2}, Lk9/k$a;->f(Lk9/k$a;)Ljava/util/Vector;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p2, p1}, Ljava/util/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    :cond_3
    invoke-virtual {p0}, Lk9/k;->z()V

    .line 92
    .line 93
    .line 94
    monitor-exit v0

    .line 95
    return-void

    .line 96
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 97
    throw p1
.end method

.method public w(Ll9/i;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lk9/k;->z:Lk9/k$a;

    .line 5
    .line 6
    monitor-enter p1

    .line 7
    :try_start_0
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, Lk9/k$a;->h(Lk9/k$a;Z)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 19
    .line 20
    invoke-static {v0}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 27
    .line 28
    const-string v1, "DEBUG: releaseStoreProtocol()"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lk9/k;->z()V

    .line 37
    .line 38
    .line 39
    monitor-exit p1

    .line 40
    return-void

    .line 41
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw v0
.end method

.method public declared-synchronized x(Ljava/lang/String;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lk9/k;->k:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0

    .line 8
    throw p1
.end method

.method public declared-synchronized y(Ljava/lang/String;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, Lk9/k;->j:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0

    .line 8
    throw p1
.end method

.method public final z()V
    .locals 9

    .line 1
    iget-object v0, p0, Lk9/k;->z:Lk9/k$a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 9
    .line 10
    invoke-static {v3}, Lk9/k$a;->i(Lk9/k$a;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v3

    .line 14
    sub-long/2addr v1, v3

    .line 15
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 16
    .line 17
    invoke-static {v3}, Lk9/k$a;->j(Lk9/k$a;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    cmp-long v5, v1, v3

    .line 22
    .line 23
    if-lez v5, :cond_5

    .line 24
    .line 25
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 26
    .line 27
    invoke-static {v1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    const/4 v2, 0x1

    .line 36
    if-le v1, v2, :cond_5

    .line 37
    .line 38
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 39
    .line 40
    invoke-static {v1}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    iget-object v1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 47
    .line 48
    new-instance v3, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    const-string v4, "DEBUG: checking for connections to prune: "

    .line 51
    .line 52
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 56
    .line 57
    .line 58
    move-result-wide v4

    .line 59
    iget-object v6, p0, Lk9/k;->z:Lk9/k$a;

    .line 60
    .line 61
    invoke-static {v6}, Lk9/k$a;->i(Lk9/k$a;)J

    .line 62
    .line 63
    .line 64
    move-result-wide v6

    .line 65
    sub-long/2addr v4, v6

    .line 66
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 77
    .line 78
    new-instance v3, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v4, "DEBUG: clientTimeoutInterval: "

    .line 81
    .line 82
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v4, p0, Lk9/k;->z:Lk9/k$a;

    .line 86
    .line 87
    invoke-static {v4}, Lk9/k$a;->s(Lk9/k$a;)J

    .line 88
    .line 89
    .line 90
    move-result-wide v4

    .line 91
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :catchall_0
    move-exception v1

    .line 103
    goto/16 :goto_3

    .line 104
    .line 105
    :cond_0
    :goto_0
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 106
    .line 107
    invoke-static {v1}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    sub-int/2addr v1, v2

    .line 116
    :goto_1
    if-gtz v1, :cond_1

    .line 117
    .line 118
    iget-object v1, p0, Lk9/k;->z:Lk9/k$a;

    .line 119
    .line 120
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 121
    .line 122
    .line 123
    move-result-wide v2

    .line 124
    invoke-static {v1, v2, v3}, Lk9/k$a;->a(Lk9/k$a;J)V

    .line 125
    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_1
    iget-object v2, p0, Lk9/k;->z:Lk9/k$a;

    .line 129
    .line 130
    invoke-static {v2}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v2, v1}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, Ll9/i;

    .line 139
    .line 140
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 141
    .line 142
    invoke-static {v3}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    if-eqz v3, :cond_2

    .line 147
    .line 148
    iget-object v3, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 149
    .line 150
    new-instance v4, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    const-string v5, "DEBUG: protocol last used: "

    .line 153
    .line 154
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 158
    .line 159
    .line 160
    move-result-wide v5

    .line 161
    invoke-virtual {v2}, Lj9/k;->g()J

    .line 162
    .line 163
    .line 164
    move-result-wide v7

    .line 165
    sub-long/2addr v5, v7

    .line 166
    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 177
    .line 178
    .line 179
    move-result-wide v3

    .line 180
    invoke-virtual {v2}, Lj9/k;->g()J

    .line 181
    .line 182
    .line 183
    move-result-wide v5

    .line 184
    sub-long/2addr v3, v5

    .line 185
    iget-object v5, p0, Lk9/k;->z:Lk9/k$a;

    .line 186
    .line 187
    invoke-static {v5}, Lk9/k$a;->s(Lk9/k$a;)J

    .line 188
    .line 189
    .line 190
    move-result-wide v5

    .line 191
    cmp-long v7, v3, v5

    .line 192
    .line 193
    if-lez v7, :cond_4

    .line 194
    .line 195
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 196
    .line 197
    invoke-static {v3}, Lk9/k$a;->p(Lk9/k$a;)Z

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    if-eqz v3, :cond_3

    .line 202
    .line 203
    iget-object v3, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 204
    .line 205
    const-string v4, "DEBUG: authenticated connection timed out"

    .line 206
    .line 207
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    iget-object v3, p0, Lk9/k;->y:Ljava/io/PrintStream;

    .line 211
    .line 212
    const-string v4, "DEBUG: logging out the connection"

    .line 213
    .line 214
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    :cond_3
    invoke-virtual {v2, p0}, Lj9/k;->m(Lj9/n;)V

    .line 218
    .line 219
    .line 220
    iget-object v3, p0, Lk9/k;->z:Lk9/k$a;

    .line 221
    .line 222
    invoke-static {v3}, Lk9/k$a;->c(Lk9/k$a;)Ljava/util/Vector;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    invoke-virtual {v3, v1}, Ljava/util/Vector;->removeElementAt(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 227
    .line 228
    .line 229
    :try_start_1
    invoke-virtual {v2}, Ll9/i;->o0()V
    :try_end_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 230
    .line 231
    .line 232
    :catch_0
    :cond_4
    add-int/lit8 v1, v1, -0x1

    .line 233
    .line 234
    goto :goto_1

    .line 235
    :cond_5
    :goto_2
    :try_start_2
    monitor-exit v0

    .line 236
    return-void

    .line 237
    :goto_3
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 238
    throw v1
.end method

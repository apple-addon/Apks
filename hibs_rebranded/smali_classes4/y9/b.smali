.class public Ly9/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lorg/apache/log4j/Level;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:J

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lorg/apache/log4j/Level;->DEBUG:Lorg/apache/log4j/Level;

    iput-object v0, p0, Ly9/b;->a:Lorg/apache/log4j/Level;

    .line 3
    const-string v0, "%d - [%p::%c::%C] - %m%n"

    iput-object v0, p0, Ly9/b;->b:Ljava/lang/String;

    .line 4
    const-string v0, "%m%n"

    iput-object v0, p0, Ly9/b;->c:Ljava/lang/String;

    .line 5
    const-string v0, "android-log4j.log"

    iput-object v0, p0, Ly9/b;->d:Ljava/lang/String;

    const/4 v0, 0x5

    .line 6
    iput v0, p0, Ly9/b;->e:I

    const-wide/32 v0, 0x80000

    .line 7
    iput-wide v0, p0, Ly9/b;->f:J

    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Ly9/b;->g:Z

    .line 9
    iput-boolean v0, p0, Ly9/b;->h:Z

    .line 10
    iput-boolean v0, p0, Ly9/b;->i:Z

    .line 11
    iput-boolean v0, p0, Ly9/b;->j:Z

    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Ly9/b;->k:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    sget-object v0, Lorg/apache/log4j/Level;->DEBUG:Lorg/apache/log4j/Level;

    iput-object v0, p0, Ly9/b;->a:Lorg/apache/log4j/Level;

    .line 15
    const-string v0, "%d - [%p::%c::%C] - %m%n"

    iput-object v0, p0, Ly9/b;->b:Ljava/lang/String;

    .line 16
    const-string v0, "%m%n"

    iput-object v0, p0, Ly9/b;->c:Ljava/lang/String;

    .line 17
    const-string v0, "android-log4j.log"

    iput-object v0, p0, Ly9/b;->d:Ljava/lang/String;

    const/4 v0, 0x5

    .line 18
    iput v0, p0, Ly9/b;->e:I

    const-wide/32 v0, 0x80000

    .line 19
    iput-wide v0, p0, Ly9/b;->f:J

    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Ly9/b;->g:Z

    .line 21
    iput-boolean v0, p0, Ly9/b;->h:Z

    .line 22
    iput-boolean v0, p0, Ly9/b;->i:Z

    .line 23
    iput-boolean v0, p0, Ly9/b;->j:Z

    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, Ly9/b;->k:Z

    .line 25
    invoke-virtual {p0, p1}, Ly9/b;->o(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IJLjava/lang/String;Lorg/apache/log4j/Level;)V
    .locals 0

    .line 31
    invoke-direct {p0, p1, p6, p5}, Ly9/b;-><init>(Ljava/lang/String;Lorg/apache/log4j/Level;Ljava/lang/String;)V

    .line 32
    invoke-virtual {p0, p2}, Ly9/b;->u(I)V

    .line 33
    invoke-virtual {p0, p3, p4}, Ly9/b;->v(J)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lorg/apache/log4j/Level;)V
    .locals 0

    .line 26
    invoke-direct {p0, p1}, Ly9/b;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {p0, p2}, Ly9/b;->x(Lorg/apache/log4j/Level;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lorg/apache/log4j/Level;Ljava/lang/String;)V
    .locals 0

    .line 28
    invoke-direct {p0, p1}, Ly9/b;-><init>(Ljava/lang/String;)V

    .line 29
    invoke-virtual {p0, p2}, Ly9/b;->x(Lorg/apache/log4j/Level;)V

    .line 30
    invoke-virtual {p0, p3}, Ly9/b;->p(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    invoke-static {}, Lorg/apache/log4j/Logger;->getRootLogger()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ly9/b;->l()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/apache/log4j/LogManager;->getLoggerRepository()Lorg/apache/log4j/spi/LoggerRepository;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Lorg/apache/log4j/spi/LoggerRepository;->resetConfiguration()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Ly9/b;->k()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-static {v1}, Lorg/apache/log4j/helpers/LogLog;->setInternalDebugging(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Ly9/b;->m()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Ly9/b;->b()V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p0}, Ly9/b;->n()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0}, Ly9/b;->c()V

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-virtual {p0}, Ly9/b;->i()Lorg/apache/log4j/Level;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->setLevel(Lorg/apache/log4j/Level;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final b()V
    .locals 5

    .line 1
    invoke-static {}, Lorg/apache/log4j/Logger;->getRootLogger()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lorg/apache/log4j/PatternLayout;

    .line 6
    .line 7
    invoke-virtual {p0}, Ly9/b;->e()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v1, v2}, Lorg/apache/log4j/PatternLayout;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    new-instance v2, Lorg/apache/log4j/RollingFileAppender;

    .line 15
    .line 16
    invoke-virtual {p0}, Ly9/b;->d()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-direct {v2, v1, v3}, Lorg/apache/log4j/RollingFileAppender;-><init>(Lorg/apache/log4j/Layout;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Ly9/b;->g()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {v2, v1}, Lorg/apache/log4j/RollingFileAppender;->setMaxBackupIndex(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Ly9/b;->h()J

    .line 31
    .line 32
    .line 33
    move-result-wide v3

    .line 34
    invoke-virtual {v2, v3, v4}, Lorg/apache/log4j/RollingFileAppender;->setMaximumFileSize(J)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Ly9/b;->j()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {v2, v1}, Lorg/apache/log4j/WriterAppender;->setImmediateFlush(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->addAppender(Lorg/apache/log4j/Appender;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catch_0
    move-exception v0

    .line 49
    new-instance v1, Ljava/lang/RuntimeException;

    .line 50
    .line 51
    const-string v2, "Exception configuring log system"

    .line 52
    .line 53
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    throw v1
.end method

.method public final c()V
    .locals 3

    .line 1
    invoke-static {}, Lorg/apache/log4j/Logger;->getRootLogger()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lorg/apache/log4j/PatternLayout;

    .line 6
    .line 7
    invoke-virtual {p0}, Ly9/b;->f()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v1, v2}, Lorg/apache/log4j/PatternLayout;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Ly9/a;

    .line 15
    .line 16
    invoke-direct {v2, v1}, Ly9/a;-><init>(Lorg/apache/log4j/Layout;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->addAppender(Lorg/apache/log4j/Appender;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly9/b;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly9/b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly9/b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()I
    .locals 1

    .line 1
    iget v0, p0, Ly9/b;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public h()J
    .locals 2

    .line 1
    iget-wide v0, p0, Ly9/b;->f:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public i()Lorg/apache/log4j/Level;
    .locals 1

    .line 1
    iget-object v0, p0, Ly9/b;->a:Lorg/apache/log4j/Level;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ly9/b;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ly9/b;->k:Z

    .line 2
    .line 3
    return v0
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ly9/b;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public m()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ly9/b;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public n()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ly9/b;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public o(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly9/b;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public p(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly9/b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public q(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ly9/b;->g:Z

    .line 2
    .line 3
    return-void
.end method

.method public r(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ly9/b;->k:Z

    .line 2
    .line 3
    return-void
.end method

.method public s(Ljava/lang/String;Lorg/apache/log4j/Level;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->setLevel(Lorg/apache/log4j/Level;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public t(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly9/b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public u(I)V
    .locals 0

    .line 1
    iput p1, p0, Ly9/b;->e:I

    .line 2
    .line 3
    return-void
.end method

.method public v(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Ly9/b;->f:J

    .line 2
    .line 3
    return-void
.end method

.method public w(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ly9/b;->j:Z

    .line 2
    .line 3
    return-void
.end method

.method public x(Lorg/apache/log4j/Level;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly9/b;->a:Lorg/apache/log4j/Level;

    .line 2
    .line 3
    return-void
.end method

.method public y(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ly9/b;->i:Z

    .line 2
    .line 3
    return-void
.end method

.method public z(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ly9/b;->h:Z

    .line 2
    .line 3
    return-void
.end method

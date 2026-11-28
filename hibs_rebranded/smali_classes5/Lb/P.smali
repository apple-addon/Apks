.class public LLb/P;
.super Ljava/net/URLConnection;
.source "SourceFile"

# interfaces
.implements Ldb/F;
.implements Ldb/A;


# static fields
.field public static final m:I = 0x7fff

.field public static final n:I = 0x30a7

.field public static final o:I = 0x1388

.field public static final p:I = 0x2e

.field public static final q:I = 0x5c0

.field public static r:Lorg/slf4j/Logger;


# instance fields
.field public a:J

.field public b:J

.field public c:J

.field public d:I

.field public e:J

.field public f:J

.field public g:J

.field public h:Z

.field public i:Ldb/d;

.field public j:LLb/k0;

.field public final k:LLb/d0;

.field public l:LLb/m0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/P;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/F;Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 19
    invoke-static {p1}, LLb/P;->P0(Ldb/F;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "smb://"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, LLb/P;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1}, Ldb/F;->getContext()Ldb/d;

    move-result-object v2

    invoke-interface {v2}, Ldb/d;->m()Ljava/net/URLStreamHandler;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/net/URL;

    .line 20
    invoke-interface {p1}, Ldb/F;->X1()Ldb/G;

    move-result-object v1

    invoke-interface {v1}, Ldb/G;->getURL()Ljava/net/URL;

    move-result-object v1

    invoke-static {p2}, LLb/P;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LLb/P;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1}, Ldb/F;->getContext()Ldb/d;

    move-result-object v3

    invoke-interface {v3}, Ldb/d;->m()Ljava/net/URLStreamHandler;

    move-result-object v3

    invoke-direct {v0, v1, v2, v3}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    .line 21
    :goto_0
    invoke-interface {p1}, Ldb/F;->getContext()Ldb/d;

    move-result-object v1

    .line 22
    invoke-direct {p0, v0, v1}, LLb/P;-><init>(Ljava/net/URL;Ldb/d;)V

    .line 23
    invoke-virtual {p0, p1, p2}, LLb/P;->z2(Ldb/F;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/F;Ljava/lang/String;ZIIJJJJ)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    move-object v0, p0

    move v1, p5

    .line 2
    invoke-static {p1}, LLb/P;->P0(Ldb/F;)Z

    move-result v2

    const-string v3, ""

    const-string v4, "/"

    if-eqz v2, :cond_0

    new-instance v2, Ljava/net/URL;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "smb://"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, LLb/P;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {p1}, Ldb/F;->getContext()Ldb/d;

    move-result-object v6

    invoke-interface {v6}, Ldb/d;->m()Ljava/net/URLStreamHandler;

    move-result-object v6

    const/4 v7, 0x0

    invoke-direct {v2, v7, v5, v6}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    goto :goto_1

    :cond_0
    new-instance v2, Ljava/net/URL;

    .line 3
    invoke-interface {p1}, Ldb/F;->X1()Ldb/G;

    move-result-object v5

    invoke-interface {v5}, Ldb/G;->getURL()Ljava/net/URL;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    invoke-static {p2}, LLb/P;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LLb/P;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    and-int/lit8 v7, v1, 0x10

    if-lez v7, :cond_1

    move-object v7, v4

    goto :goto_0

    :cond_1
    move-object v7, v3

    :goto_0
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v2, v5, v6}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;)V

    .line 5
    :goto_1
    invoke-interface {p1}, Ldb/F;->getContext()Ldb/d;

    move-result-object v5

    .line 6
    invoke-direct {p0, v2, v5}, LLb/P;-><init>(Ljava/net/URL;Ldb/d;)V

    .line 7
    invoke-static {p1}, LLb/P;->P0(Ldb/F;)Z

    move-result v2

    if-nez v2, :cond_3

    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    move-object v5, p2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    and-int/lit8 v5, v1, 0x10

    if-lez v5, :cond_2

    move-object v3, v4

    :cond_2
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    move-object v3, p1

    invoke-virtual {p0, p1, v2}, LLb/P;->z2(Ldb/F;Ljava/lang/String;)V

    .line 9
    :cond_3
    iget-object v2, v0, LLb/P;->k:LLb/d0;

    move v3, p4

    invoke-virtual {v2, p4}, LLb/d0;->x(I)V

    .line 10
    iput v1, v0, LLb/P;->d:I

    move-wide v1, p6

    .line 11
    iput-wide v1, v0, LLb/P;->a:J

    move-wide/from16 v1, p8

    .line 12
    iput-wide v1, v0, LLb/P;->b:J

    move-wide/from16 v1, p10

    .line 13
    iput-wide v1, v0, LLb/P;->c:J

    move-wide/from16 v1, p12

    .line 14
    iput-wide v1, v0, LLb/P;->f:J

    const/4 v1, 0x1

    .line 15
    iput-boolean v1, v0, LLb/P;->h:Z

    if-eqz p3, :cond_4

    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    move-result-object v3

    invoke-interface {v3}, Ldb/d;->b()Ldb/i;

    move-result-object v3

    invoke-interface {v3}, Ldb/i;->I()J

    move-result-wide v3

    add-long/2addr v1, v3

    iput-wide v1, v0, LLb/P;->g:J

    iput-wide v1, v0, LLb/P;->e:J

    :cond_4
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 17
    new-instance v0, Ljava/net/URL;

    invoke-static {}, Lfb/e;->p()Lfb/e;

    move-result-object v1

    invoke-virtual {v1}, Lfb/b;->m()Ljava/net/URLStreamHandler;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, p1, v1}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {p0, v0}, LLb/P;-><init>(Ljava/net/URL;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ldb/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 24
    new-instance v0, Ljava/net/URL;

    invoke-interface {p2}, Ldb/d;->m()Ljava/net/URLStreamHandler;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, p1, v1}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {p0, v0, p2}, LLb/P;-><init>(Ljava/net/URL;Ldb/d;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URL;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 18
    invoke-static {}, Lfb/e;->p()Lfb/e;

    move-result-object v0

    new-instance v1, LLb/y;

    invoke-static {}, Lfb/e;->p()Lfb/e;

    move-result-object v2

    invoke-virtual {p1}, Ljava/net/URL;->getUserInfo()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v2, v3}, LLb/y;-><init>(Ldb/d;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lfb/a;->d(Ldb/j;)Ldb/d;

    move-result-object v0

    invoke-direct {p0, p1, v0}, LLb/P;-><init>(Ljava/net/URL;Ldb/d;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URL;Ldb/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 25
    invoke-direct {p0, p1}, Ljava/net/URLConnection;-><init>(Ljava/net/URL;)V

    .line 26
    invoke-virtual {p1}, Ljava/net/URL;->getPath()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ljava/net/URL;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Ljava/net/URL;->getPath()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x2f

    if-ne v0, v1, :cond_0

    goto :goto_0

    .line 27
    :cond_0
    new-instance p2, Ljava/net/MalformedURLException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Invalid SMB URL: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/net/MalformedURLException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 28
    :cond_1
    :goto_0
    iput-object p2, p0, LLb/P;->i:Ldb/d;

    .line 29
    new-instance v0, LLb/d0;

    invoke-direct {v0, p2, p1}, LLb/d0;-><init>(Ldb/d;Ljava/net/URL;)V

    iput-object v0, p0, LLb/P;->k:LLb/d0;

    .line 30
    invoke-static {p2}, LLb/k0;->i(Ldb/d;)LLb/k0;

    move-result-object p1

    iput-object p1, p0, LLb/P;->j:LLb/k0;

    return-void
.end method

.method public static P0(Ldb/F;)Z
    .locals 2

    .line 1
    :try_start_0
    invoke-interface {p0}, Ldb/F;->X1()Ldb/G;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ldb/G;->d()Z

    .line 6
    .line 7
    .line 8
    move-result p0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return p0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 12
    .line 13
    const-string v1, "Failed to check for workgroup"

    .line 14
    .line 15
    invoke-interface {v0, v1, p0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public static c(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p0, Ljava/net/MalformedURLException;

    .line 11
    .line 12
    const-string v0, "Name must not be empty"

    .line 13
    .line 14
    invoke-direct {p0, v0}, Ljava/net/MalformedURLException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public static j(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    return-object p0
.end method


# virtual methods
.method public A1()LLb/T;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/T;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLb/T;-><init>(LLb/P;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public B()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 12
    .line 13
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 21
    .line 22
    invoke-virtual {v0}, LLb/d0;->b()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v3, "$"

    .line 27
    .line 28
    invoke-virtual {v0, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    return v2

    .line 35
    :cond_1
    return v1

    .line 36
    :cond_2
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 37
    .line 38
    .line 39
    iget v0, p0, LLb/P;->d:I

    .line 40
    .line 41
    const/4 v3, 0x2

    .line 42
    and-int/2addr v0, v3

    .line 43
    if-ne v0, v3, :cond_3

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    :cond_3
    return v1
.end method

.method public B0()Ldb/d;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public B1(Ljava/lang/String;)Ldb/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ldb/g<",
            "Ldb/F;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, p1, v0, v1, v1}, LLb/N;->b(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public C()LLb/C;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LLb/P;->D(Z)LLb/C;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public C1(J)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-wide/16 v5, 0x0

    .line 10
    .line 11
    const-wide/16 v7, 0x0

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-wide v3, p1

    .line 16
    :try_start_0
    invoke-virtual/range {v1 .. v8}, LLb/P;->H2(IJJJ)V
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception p1

    .line 21
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    throw p1

    .line 26
    :cond_0
    new-instance p1, LLb/O;

    .line 27
    .line 28
    const-string p2, "Invalid operation for workgroups, servers, or shares"

    .line 29
    .line 30
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1
.end method

.method public bridge synthetic C2()Ljava/io/OutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->I1()LLb/U;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public D(Z)LLb/C;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    :try_start_0
    invoke-virtual {p0, v0, v1}, LLb/P;->x2(LLb/m0;I)Lnb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lnb/b;->f()LLb/C;

    .line 11
    .line 12
    .line 13
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return-object p1

    .line 23
    :cond_1
    :try_start_1
    iget-object v2, p0, LLb/P;->k:LLb/d0;

    .line 24
    .line 25
    invoke-virtual {v2}, LLb/d0;->f()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    :try_start_2
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v1, v2, p1}, LLb/C;->H(Ljava/lang/String;Ldb/d;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :catch_0
    move-exception p1

    .line 42
    :try_start_3
    sget-object v2, LLb/P;->r:Lorg/slf4j/Logger;

    .line 43
    .line 44
    new-instance v3, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v4, "Failed to resolve SID "

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, LLb/C;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-interface {v2, v3, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {v1, v2, p1}, LLb/C;->u(Ljava/lang/String;Ldb/d;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    .line 75
    .line 76
    :goto_0
    if-eqz v0, :cond_3

    .line 77
    .line 78
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 79
    .line 80
    .line 81
    :cond_3
    return-object v1

    .line 82
    :goto_1
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 83
    :catchall_1
    move-exception v1

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    :try_start_5
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :catchall_2
    move-exception v0

    .line 91
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    :goto_2
    throw v1
.end method

.method public D1()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->getAttributes()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    or-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LLb/P;->u0(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic E0(Z)Ldb/y;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LLb/P;->J(Z)LLb/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public F2(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->j:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LLb/k0;->C(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public G1(I)LLb/T;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1, p1}, LLb/P;->H1(III)LLb/T;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public G2()Ldb/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ldb/g<",
            "Ldb/F;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "*"

    .line 5
    .line 6
    invoke-static {p0, v2, v0, v1, v1}, LLb/N;->b(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public H()LLb/C;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LLb/P;->J(Z)LLb/C;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public H1(III)LLb/T;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    new-instance v6, LLb/T;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v0, v6

    .line 5
    move-object v1, p0

    .line 6
    move v2, p1

    .line 7
    move v3, p2

    .line 8
    move v4, p3

    .line 9
    invoke-direct/range {v0 .. v5}, LLb/T;-><init>(LLb/P;IIIZ)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public H2(IJJJ)V
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, LLb/P;->k()LLb/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v8

    .line 7
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LLb/P;->exists()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    iget v0, v7, LLb/P;->d:I

    .line 14
    .line 15
    const/16 v1, 0x10

    .line 16
    .line 17
    and-int/2addr v0, v1

    .line 18
    invoke-virtual {v8}, LLb/m0;->o()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const-wide/16 v9, 0x0

    .line 23
    .line 24
    const/4 v11, 0x0

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    new-instance v1, Lxb/e;

    .line 28
    .line 29
    invoke-virtual {v8}, LLb/m0;->b()Ldb/i;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-direct {v1, v2}, Lxb/e;-><init>(Ldb/i;)V

    .line 34
    .line 35
    .line 36
    new-instance v2, Lob/b;

    .line 37
    .line 38
    const-wide/16 v19, 0x0

    .line 39
    .line 40
    or-int v21, p1, v0

    .line 41
    .line 42
    move-object v12, v2

    .line 43
    move-wide/from16 v13, p2

    .line 44
    .line 45
    move-wide/from16 v15, p6

    .line 46
    .line 47
    move-wide/from16 v17, p4

    .line 48
    .line 49
    invoke-direct/range {v12 .. v21}, Lob/b;-><init>(JJJJI)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Lxb/e;->h1(Lob/g;)V

    .line 53
    .line 54
    .line 55
    new-array v0, v11, [Lvb/c;

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    const/16 v3, 0x100

    .line 59
    .line 60
    const/4 v4, 0x3

    .line 61
    move-object/from16 p1, p0

    .line 62
    .line 63
    move-object/from16 p2, v8

    .line 64
    .line 65
    move/from16 p3, v2

    .line 66
    .line 67
    move/from16 p4, v3

    .line 68
    .line 69
    move/from16 p5, v4

    .line 70
    .line 71
    move-object/from16 p6, v1

    .line 72
    .line 73
    move-object/from16 p7, v0

    .line 74
    .line 75
    invoke-virtual/range {p1 .. p7}, LLb/P;->T2(LLb/m0;IIILvb/c;[Lvb/c;)Lvb/d;

    .line 76
    .line 77
    .line 78
    goto/16 :goto_2

    .line 79
    .line 80
    :catchall_0
    move-exception v0

    .line 81
    move-object v1, v0

    .line 82
    goto/16 :goto_3

    .line 83
    .line 84
    :cond_0
    invoke-virtual {v8, v1}, LLb/m0;->r(I)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    const/4 v12, 0x1

    .line 91
    if-eqz v0, :cond_1

    .line 92
    .line 93
    const/4 v6, 0x1

    .line 94
    goto :goto_0

    .line 95
    :cond_1
    const/16 v1, 0x40

    .line 96
    .line 97
    const/16 v6, 0x40

    .line 98
    .line 99
    :goto_0
    const/4 v2, 0x1

    .line 100
    const/16 v3, 0x100

    .line 101
    .line 102
    const/4 v4, 0x3

    .line 103
    move-object/from16 v1, p0

    .line 104
    .line 105
    move v5, v0

    .line 106
    invoke-virtual/range {v1 .. v6}, LLb/P;->j2(IIIII)LLb/S;

    .line 107
    .line 108
    .line 109
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    :try_start_1
    new-instance v2, Lub/j;

    .line 111
    .line 112
    invoke-virtual {v8}, LLb/m0;->b()Ldb/i;

    .line 113
    .line 114
    .line 115
    move-result-object v14

    .line 116
    invoke-virtual {v1}, LLb/S;->f()I

    .line 117
    .line 118
    .line 119
    move-result v15

    .line 120
    or-int v16, p1, v0

    .line 121
    .line 122
    move-object v13, v2

    .line 123
    move-wide/from16 v17, p2

    .line 124
    .line 125
    move-wide/from16 v19, p4

    .line 126
    .line 127
    move-wide/from16 v21, p6

    .line 128
    .line 129
    invoke-direct/range {v13 .. v22}, Lub/j;-><init>(Ldb/i;IIJJJ)V

    .line 130
    .line 131
    .line 132
    new-instance v0, Lub/k;

    .line 133
    .line 134
    invoke-virtual {v8}, LLb/m0;->b()Ldb/i;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-direct {v0, v3}, Lub/k;-><init>(Ldb/i;)V

    .line 139
    .line 140
    .line 141
    new-array v3, v12, [LLb/B;

    .line 142
    .line 143
    sget-object v4, LLb/B;->c:LLb/B;

    .line 144
    .line 145
    aput-object v4, v3, v11

    .line 146
    .line 147
    invoke-virtual {v8, v2, v0, v3}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 148
    .line 149
    .line 150
    :try_start_2
    invoke-virtual {v1}, LLb/S;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 151
    .line 152
    .line 153
    goto :goto_2

    .line 154
    :catchall_1
    move-exception v0

    .line 155
    move-object v2, v0

    .line 156
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 157
    :catchall_2
    move-exception v0

    .line 158
    move-object v3, v0

    .line 159
    if-eqz v1, :cond_2

    .line 160
    .line 161
    :try_start_4
    invoke-virtual {v1}, LLb/S;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :catchall_3
    move-exception v0

    .line 166
    move-object v1, v0

    .line 167
    :try_start_5
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 168
    .line 169
    .line 170
    :cond_2
    :goto_1
    throw v3

    .line 171
    :cond_3
    cmp-long v0, p2, v9

    .line 172
    .line 173
    if-nez v0, :cond_4

    .line 174
    .line 175
    cmp-long v0, p6, v9

    .line 176
    .line 177
    if-nez v0, :cond_4

    .line 178
    .line 179
    new-instance v0, Lqb/z;

    .line 180
    .line 181
    invoke-virtual {v8}, LLb/m0;->b()Ldb/i;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual/range {p0 .. p0}, LLb/P;->N0()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-virtual {v8}, LLb/m0;->a1()J

    .line 190
    .line 191
    .line 192
    move-result-wide v3

    .line 193
    sub-long v3, p4, v3

    .line 194
    .line 195
    move-object/from16 p2, v0

    .line 196
    .line 197
    move-object/from16 p3, v1

    .line 198
    .line 199
    move-object/from16 p4, v2

    .line 200
    .line 201
    move/from16 p5, p1

    .line 202
    .line 203
    move-wide/from16 p6, v3

    .line 204
    .line 205
    invoke-direct/range {p2 .. p7}, Lqb/z;-><init>(Ldb/i;Ljava/lang/String;IJ)V

    .line 206
    .line 207
    .line 208
    new-instance v1, Lqb/A;

    .line 209
    .line 210
    invoke-virtual {v8}, LLb/m0;->b()Ldb/i;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    invoke-direct {v1, v2}, Lqb/A;-><init>(Ldb/i;)V

    .line 215
    .line 216
    .line 217
    new-array v2, v11, [LLb/B;

    .line 218
    .line 219
    invoke-virtual {v8, v0, v1, v2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 220
    .line 221
    .line 222
    :goto_2
    iput-wide v9, v7, LLb/P;->e:J
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 223
    .line 224
    invoke-virtual {v8}, LLb/m0;->close()V

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :cond_4
    :try_start_6
    new-instance v0, LLb/q0;

    .line 229
    .line 230
    const-string v1, "Cannot set creation or access time without CAP_NT_SMBS"

    .line 231
    .line 232
    invoke-direct {v0, v1}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw v0

    .line 236
    :cond_5
    new-instance v0, LLb/O;

    .line 237
    .line 238
    const v1, -0x3fffffcc    # -2.0000124f

    .line 239
    .line 240
    .line 241
    const/4 v2, 0x0

    .line 242
    invoke-direct {v0, v1, v2}, LLb/O;-><init>(ILjava/lang/Throwable;)V

    .line 243
    .line 244
    .line 245
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 246
    :goto_3
    :try_start_7
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 247
    :catchall_4
    move-exception v0

    .line 248
    move-object v2, v0

    .line 249
    if-eqz v8, :cond_6

    .line 250
    .line 251
    :try_start_8
    invoke-virtual {v8}, LLb/m0;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 252
    .line 253
    .line 254
    goto :goto_4

    .line 255
    :catchall_5
    move-exception v0

    .line 256
    move-object v3, v0

    .line 257
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 258
    .line 259
    .line 260
    :cond_6
    :goto_4
    throw v2
.end method

.method public I0()Ldb/L;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public I1()LLb/U;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/U;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLb/U;-><init>(LLb/P;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public J(Z)LLb/C;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    :try_start_0
    invoke-virtual {p0, v0, v1}, LLb/P;->x2(LLb/m0;I)Lnb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lnb/b;->h()LLb/C;

    .line 11
    .line 12
    .line 13
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return-object p1

    .line 23
    :cond_1
    :try_start_1
    iget-object v2, p0, LLb/P;->k:LLb/d0;

    .line 24
    .line 25
    invoke-virtual {v2}, LLb/d0;->f()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    :try_start_2
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v1, v2, p1}, LLb/C;->H(Ljava/lang/String;Ldb/d;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :catch_0
    move-exception p1

    .line 42
    :try_start_3
    sget-object v2, LLb/P;->r:Lorg/slf4j/Logger;

    .line 43
    .line 44
    new-instance v3, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v4, "Failed to resolve SID "

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, LLb/C;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-interface {v2, v3, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {v1, v2, p1}, LLb/C;->u(Ljava/lang/String;Ldb/d;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    .line 75
    .line 76
    :goto_0
    if-eqz v0, :cond_3

    .line 77
    .line 78
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 79
    .line 80
    .line 81
    :cond_3
    return-object v1

    .line 82
    :goto_1
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 83
    :catchall_1
    move-exception v1

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    :try_start_5
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :catchall_2
    move-exception v0

    .line 91
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    :goto_2
    throw v1
.end method

.method public J1(Z)LLb/U;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, LLb/P;->P1(ZI)LLb/U;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public L0(Ldb/v;)Ldb/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/v;",
            ")",
            "Ldb/g<",
            "Ldb/F;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "*"

    .line 5
    .line 6
    invoke-static {p0, v2, v0, v1, p1}, LLb/N;->b(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public L2()Ljava/net/URL;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public M(Ldb/w;)Ldb/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/w;",
            ")",
            "Ldb/g<",
            "Ldb/F;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "*"

    .line 5
    .line 6
    invoke-static {p0, v2, v0, p1, v1}, LLb/N;->b(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public N0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->k()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic O(III)Ljava/io/InputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LLb/P;->H1(III)LLb/T;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public P1(ZI)LLb/U;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x16

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/16 v0, 0x52

    .line 7
    .line 8
    :goto_0
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, p1, v0, v1, p2}, LLb/P;->R1(ZIII)LLb/U;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public varargs P2(LLb/m0;IIIIILvb/c;[Lvb/c;)Lvb/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lvb/d;",
            ">(",
            "LLb/m0;",
            "IIIII",
            "Lvb/c<",
            "TT;>;[",
            "Lvb/c<",
            "*>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    new-instance v0, Lwb/e;

    .line 2
    .line 3
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, LLb/P;->N0()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, Lwb/e;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    :try_start_0
    invoke-virtual {v0, p2}, Lwb/e;->f1(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p3}, Lwb/e;->g1(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p4}, Lwb/e;->i1(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p5}, Lwb/e;->h1(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p6}, Lwb/e;->m1(I)V

    .line 29
    .line 30
    .line 31
    if-eqz p7, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0, p7}, Lvb/b;->p0(Lvb/b;)Z

    .line 34
    .line 35
    .line 36
    array-length p2, p8

    .line 37
    const/4 p3, 0x0

    .line 38
    :goto_0
    if-ge p3, p2, :cond_1

    .line 39
    .line 40
    aget-object p4, p8, p3

    .line 41
    .line 42
    invoke-virtual {p7, p4}, Lvb/b;->p0(Lvb/b;)Z

    .line 43
    .line 44
    .line 45
    add-int/lit8 p3, p3, 0x1

    .line 46
    .line 47
    move-object p7, p4

    .line 48
    goto :goto_0

    .line 49
    :catch_0
    move-exception p2

    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :catch_1
    move-exception p2

    .line 53
    goto :goto_2

    .line 54
    :cond_0
    move-object p7, v0

    .line 55
    :cond_1
    new-instance p2, Lwb/c;

    .line 56
    .line 57
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p0}, LLb/P;->N0()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p4

    .line 65
    invoke-direct {p2, p3, p4}, Lwb/c;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, v2}, Lwb/c;->f1(I)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p7, p2}, Lvb/b;->p0(Lvb/b;)Z

    .line 72
    .line 73
    .line 74
    new-array p3, v1, [LLb/B;

    .line 75
    .line 76
    invoke-virtual {p1, v0, p3}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    check-cast p3, Lwb/f;

    .line 81
    .line 82
    invoke-virtual {p2}, Lvb/c;->E0()Lvb/d;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Lwb/d;

    .line 87
    .line 88
    invoke-virtual {p2}, Lwb/d;->d1()I

    .line 89
    .line 90
    .line 91
    move-result p4

    .line 92
    and-int/2addr p4, v2

    .line 93
    if-eqz p4, :cond_2

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    move-object p2, p3

    .line 97
    :goto_1
    iput-boolean v2, p0, LLb/P;->h:Z

    .line 98
    .line 99
    invoke-interface {p2}, Llb/j;->f()J

    .line 100
    .line 101
    .line 102
    move-result-wide p4

    .line 103
    iput-wide p4, p0, LLb/P;->a:J

    .line 104
    .line 105
    invoke-interface {p2}, Llb/j;->i()J

    .line 106
    .line 107
    .line 108
    move-result-wide p4

    .line 109
    iput-wide p4, p0, LLb/P;->b:J

    .line 110
    .line 111
    invoke-interface {p2}, Llb/j;->v()J

    .line 112
    .line 113
    .line 114
    move-result-wide p4

    .line 115
    iput-wide p4, p0, LLb/P;->c:J

    .line 116
    .line 117
    invoke-interface {p2}, Llb/j;->getAttributes()I

    .line 118
    .line 119
    .line 120
    move-result p4

    .line 121
    and-int/lit16 p4, p4, 0x7fff

    .line 122
    .line 123
    iput p4, p0, LLb/P;->d:I

    .line 124
    .line 125
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 126
    .line 127
    .line 128
    move-result-wide p4

    .line 129
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 130
    .line 131
    .line 132
    move-result-object p6

    .line 133
    invoke-interface {p6}, Ldb/i;->I()J

    .line 134
    .line 135
    .line 136
    move-result-wide p6

    .line 137
    add-long/2addr p4, p6

    .line 138
    iput-wide p4, p0, LLb/P;->e:J

    .line 139
    .line 140
    invoke-interface {p2}, Llb/j;->getSize()J

    .line 141
    .line 142
    .line 143
    move-result-wide p4

    .line 144
    iput-wide p4, p0, LLb/P;->f:J

    .line 145
    .line 146
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 147
    .line 148
    .line 149
    move-result-wide p4

    .line 150
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-interface {p2}, Ldb/i;->I()J

    .line 155
    .line 156
    .line 157
    move-result-wide p6

    .line 158
    add-long/2addr p4, p6

    .line 159
    iput-wide p4, p0, LLb/P;->g:J

    .line 160
    .line 161
    invoke-virtual {p3}, Lvb/d;->e()Llb/d;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    check-cast p2, Lvb/d;
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 166
    .line 167
    return-object p2

    .line 168
    :goto_2
    :try_start_1
    invoke-virtual {v0}, Lvb/c;->E0()Lvb/d;

    .line 169
    .line 170
    .line 171
    move-result-object p3

    .line 172
    check-cast p3, Lwb/f;

    .line 173
    .line 174
    invoke-virtual {p3}, Lvb/d;->n0()Z

    .line 175
    .line 176
    .line 177
    move-result p4

    .line 178
    if-eqz p4, :cond_3

    .line 179
    .line 180
    invoke-virtual {p3}, Lvb/b;->G0()I

    .line 181
    .line 182
    .line 183
    move-result p4

    .line 184
    if-nez p4, :cond_3

    .line 185
    .line 186
    new-instance p4, Lwb/c;

    .line 187
    .line 188
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 189
    .line 190
    .line 191
    move-result-object p5

    .line 192
    invoke-virtual {p3}, Lwb/f;->j1()[B

    .line 193
    .line 194
    .line 195
    move-result-object p3

    .line 196
    invoke-direct {p4, p5, p3}, Lwb/c;-><init>(Ldb/i;[B)V

    .line 197
    .line 198
    .line 199
    new-array p3, v2, [LLb/B;

    .line 200
    .line 201
    sget-object p5, LLb/B;->c:LLb/B;

    .line 202
    .line 203
    aput-object p5, p3, v1

    .line 204
    .line 205
    invoke-virtual {p1, p4, p3}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 206
    .line 207
    .line 208
    goto :goto_3

    .line 209
    :catch_2
    move-exception p1

    .line 210
    sget-object p3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 211
    .line 212
    const-string p4, "Failed to close after failure"

    .line 213
    .line 214
    invoke-interface {p3, p4, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 218
    .line 219
    .line 220
    :cond_3
    :goto_3
    throw p2
.end method

.method public bridge synthetic R()Ldb/y;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->H()LLb/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public R0(Ldb/F;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LLb/P;->R2(Ldb/F;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public R1(ZIII)LLb/U;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    new-instance v6, LLb/U;

    .line 2
    .line 3
    move-object v0, v6

    .line 4
    move-object v1, p0

    .line 5
    move v2, p1

    .line 6
    move v3, p2

    .line 7
    move v4, p3

    .line 8
    move v5, p4

    .line 9
    invoke-direct/range {v0 .. v5}, LLb/U;-><init>(LLb/P;ZIII)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public R2(Ldb/F;Z)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LLb/P;

    .line 2
    .line 3
    if-eqz v0, :cond_a

    .line 4
    .line 5
    check-cast p1, LLb/P;

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 8
    .line 9
    .line 10
    move-result-object v7
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    :try_start_1
    invoke-virtual {p1}, LLb/P;->k()LLb/m0;

    .line 12
    .line 13
    .line 14
    move-result-object v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 15
    :try_start_2
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_7

    .line 20
    .line 21
    invoke-virtual {p1}, LLb/P;->exists()Z

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 25
    .line 26
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_6

    .line 31
    .line 32
    iget-object v0, p1, LLb/P;->k:LLb/d0;

    .line 33
    .line 34
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_6

    .line 39
    .line 40
    invoke-virtual {v7, v8}, LLb/m0;->a2(Ldb/L;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, LLb/P;->exists()Z

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, LLb/P;->p0()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p1}, LLb/P;->p0()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_0

    .line 65
    .line 66
    invoke-virtual {p0}, LLb/P;->t0()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1}, LLb/P;->t0()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_0

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception p1

    .line 82
    goto/16 :goto_3

    .line 83
    .line 84
    :cond_0
    new-instance p1, LLb/O;

    .line 85
    .line 86
    const-string p2, "Cannot rename between different trees"

    .line 87
    .line 88
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :cond_1
    :goto_0
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 93
    .line 94
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_2

    .line 99
    .line 100
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 101
    .line 102
    new-instance v1, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    const-string v2, "renameTo: "

    .line 108
    .line 109
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, LLb/P;->N0()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v2, " -> "

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, LLb/P;->N0()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    :cond_2
    const-wide/16 v9, 0x0

    .line 139
    .line 140
    iput-wide v9, p1, LLb/P;->g:J

    .line 141
    .line 142
    iput-wide v9, p1, LLb/P;->e:J

    .line 143
    .line 144
    invoke-virtual {v7}, LLb/m0;->o()Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    const/4 v1, 0x0

    .line 149
    if-eqz v0, :cond_3

    .line 150
    .line 151
    new-instance v5, Lxb/e;

    .line 152
    .line 153
    invoke-virtual {v7}, LLb/m0;->b()Ldb/i;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-direct {v5, v0}, Lxb/e;-><init>(Ldb/i;)V

    .line 158
    .line 159
    .line 160
    new-instance v0, Lob/i;

    .line 161
    .line 162
    invoke-virtual {p1}, LLb/P;->N0()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    const/4 v2, 0x1

    .line 167
    invoke-virtual {p1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-direct {v0, p1, p2}, Lob/i;-><init>(Ljava/lang/String;Z)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v5, v0}, Lxb/e;->h1(Lob/g;)V

    .line 175
    .line 176
    .line 177
    new-array v6, v1, [Lvb/c;

    .line 178
    .line 179
    const/4 v2, 0x1

    .line 180
    const v3, 0x10100

    .line 181
    .line 182
    .line 183
    const/4 v4, 0x3

    .line 184
    move-object v0, p0

    .line 185
    move-object v1, v7

    .line 186
    invoke-virtual/range {v0 .. v6}, LLb/P;->T2(LLb/m0;IIILvb/c;[Lvb/c;)Lvb/d;

    .line 187
    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_3
    if-nez p2, :cond_5

    .line 191
    .line 192
    new-instance p2, Lqb/u;

    .line 193
    .line 194
    invoke-virtual {v7}, LLb/m0;->b()Ldb/i;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {p0}, LLb/P;->N0()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-virtual {p1}, LLb/P;->N0()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    invoke-direct {p2, v0, v2, p1}, Lqb/u;-><init>(Ldb/i;Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    new-instance p1, Lqb/c;

    .line 210
    .line 211
    invoke-virtual {v7}, LLb/m0;->b()Ldb/i;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-direct {p1, v0}, Lqb/c;-><init>(Ldb/i;)V

    .line 216
    .line 217
    .line 218
    new-array v0, v1, [LLb/B;

    .line 219
    .line 220
    invoke-virtual {v7, p2, p1, v0}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 221
    .line 222
    .line 223
    :goto_1
    iput-wide v9, p0, LLb/P;->g:J

    .line 224
    .line 225
    iput-wide v9, p0, LLb/P;->e:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 226
    .line 227
    if-eqz v8, :cond_4

    .line 228
    .line 229
    :try_start_3
    invoke-virtual {v8}, LLb/m0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 230
    .line 231
    .line 232
    goto :goto_2

    .line 233
    :catchall_1
    move-exception p1

    .line 234
    goto :goto_5

    .line 235
    :cond_4
    :goto_2
    :try_start_4
    invoke-virtual {v7}, LLb/m0;->close()V
    :try_end_4
    .catch Ldb/e; {:try_start_4 .. :try_end_4} :catch_0

    .line 236
    .line 237
    .line 238
    return-void

    .line 239
    :catch_0
    move-exception p1

    .line 240
    goto :goto_7

    .line 241
    :cond_5
    :try_start_5
    new-instance p1, LLb/q0;

    .line 242
    .line 243
    const-string p2, "Replacing rename only supported with SMB2"

    .line 244
    .line 245
    invoke-direct {p1, p2}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    throw p1

    .line 249
    :cond_6
    new-instance p1, LLb/O;

    .line 250
    .line 251
    const-string p2, "Invalid operation for workgroups, servers, or shares"

    .line 252
    .line 253
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    throw p1

    .line 257
    :cond_7
    new-instance p1, LLb/O;

    .line 258
    .line 259
    const p2, -0x3fffffcc    # -2.0000124f

    .line 260
    .line 261
    .line 262
    const/4 v0, 0x0

    .line 263
    invoke-direct {p1, p2, v0}, LLb/O;-><init>(ILjava/lang/Throwable;)V

    .line 264
    .line 265
    .line 266
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 267
    :goto_3
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 268
    :catchall_2
    move-exception p2

    .line 269
    if-eqz v8, :cond_8

    .line 270
    .line 271
    :try_start_7
    invoke-virtual {v8}, LLb/m0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 272
    .line 273
    .line 274
    goto :goto_4

    .line 275
    :catchall_3
    move-exception v0

    .line 276
    :try_start_8
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 277
    .line 278
    .line 279
    :cond_8
    :goto_4
    throw p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 280
    :goto_5
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 281
    :catchall_4
    move-exception p2

    .line 282
    if-eqz v7, :cond_9

    .line 283
    .line 284
    :try_start_a
    invoke-virtual {v7}, LLb/m0;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 285
    .line 286
    .line 287
    goto :goto_6

    .line 288
    :catchall_5
    move-exception v0

    .line 289
    :try_start_b
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 290
    .line 291
    .line 292
    :cond_9
    :goto_6
    throw p2
    :try_end_b
    .catch Ldb/e; {:try_start_b .. :try_end_b} :catch_0

    .line 293
    :goto_7
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    throw p1

    .line 298
    :cond_a
    new-instance p1, LLb/O;

    .line 299
    .line 300
    const-string p2, "Invalid target resource"

    .line 301
    .line 302
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    throw p1
.end method

.method public S()J
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v7
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    :try_start_1
    invoke-virtual {v7}, LLb/m0;->o()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v5, Lxb/c;

    .line 12
    .line 13
    invoke-virtual {v7}, LLb/m0;->b()Ldb/i;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {v5, v0}, Lxb/c;-><init>(Ldb/i;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x6

    .line 21
    invoke-virtual {v5, v0}, Lxb/c;->g1(B)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    new-array v6, v0, [Lvb/c;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    const/16 v3, 0x80

    .line 29
    .line 30
    const/4 v4, 0x3

    .line 31
    move-object v0, p0

    .line 32
    move-object v1, v7

    .line 33
    invoke-virtual/range {v0 .. v6}, LLb/P;->T2(LLb/m0;IIILvb/c;[Lvb/c;)Lvb/d;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lxb/d;

    .line 38
    .line 39
    const-class v1, Lob/h;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lxb/d;->h1(Ljava/lang/Class;)Ldb/k;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Lob/h;

    .line 46
    .line 47
    invoke-virtual {v0}, Lob/h;->d()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    :try_start_2
    invoke-virtual {v7}, LLb/m0;->close()V

    .line 52
    .line 53
    .line 54
    return-wide v0

    .line 55
    :catch_0
    move-exception v0

    .line 56
    goto :goto_2

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {v7}, LLb/m0;->close()V
    :try_end_2
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_0

    .line 60
    .line 61
    .line 62
    const-wide/16 v0, 0x0

    .line 63
    .line 64
    return-wide v0

    .line 65
    :goto_0
    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 66
    :catchall_1
    move-exception v1

    .line 67
    if-eqz v7, :cond_1

    .line 68
    .line 69
    :try_start_4
    invoke-virtual {v7}, LLb/m0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :catchall_2
    move-exception v2

    .line 74
    :try_start_5
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    :goto_1
    throw v1
    :try_end_5
    .catch Ldb/e; {:try_start_5 .. :try_end_5} :catch_0

    .line 78
    :goto_2
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    throw v0
.end method

.method public S0()[Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "*"

    .line 5
    .line 6
    invoke-static {p0, v2, v0, v1, v1}, LLb/N;->g(LLb/P;Ljava/lang/String;ILLb/V;LLb/Q;)[Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public S1()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    :try_start_1
    invoke-virtual {v0}, LLb/m0;->o()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    new-array v7, v1, [Lvb/c;

    .line 21
    .line 22
    const/4 v3, 0x3

    .line 23
    const/4 v4, 0x3

    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v6, 0x0

    .line 26
    move-object v1, p0

    .line 27
    move-object v2, v0

    .line 28
    invoke-virtual/range {v1 .. v7}, LLb/P;->T2(LLb/m0;IIILvb/c;[Lvb/c;)Lvb/d;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_2

    .line 34
    :cond_0
    const/16 v6, 0x80

    .line 35
    .line 36
    const/4 v7, 0x0

    .line 37
    const/16 v3, 0x33

    .line 38
    .line 39
    const/4 v4, 0x3

    .line 40
    const/4 v5, 0x0

    .line 41
    move-object v2, p0

    .line 42
    invoke-virtual/range {v2 .. v7}, LLb/P;->j2(IIIII)LLb/S;

    .line 43
    .line 44
    .line 45
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    const-wide/16 v2, 0x0

    .line 47
    .line 48
    :try_start_2
    invoke-interface {v1, v2, v3}, Ldb/B;->O1(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 49
    .line 50
    .line 51
    :try_start_3
    invoke-interface {v1}, Ldb/B;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 52
    .line 53
    .line 54
    :goto_0
    :try_start_4
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_4
    .catch Ldb/e; {:try_start_4 .. :try_end_4} :catch_0

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catch_0
    move-exception v0

    .line 59
    goto :goto_4

    .line 60
    :catchall_1
    move-exception v2

    .line 61
    :try_start_5
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 62
    :catchall_2
    move-exception v3

    .line 63
    if-eqz v1, :cond_1

    .line 64
    .line 65
    :try_start_6
    invoke-interface {v1}, Ldb/B;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :catchall_3
    move-exception v1

    .line 70
    :try_start_7
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_1
    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 74
    :goto_2
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 75
    :catchall_4
    move-exception v2

    .line 76
    if-eqz v0, :cond_2

    .line 77
    .line 78
    :try_start_9
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 79
    .line 80
    .line 81
    goto :goto_3

    .line 82
    :catchall_5
    move-exception v0

    .line 83
    :try_start_a
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    :goto_3
    throw v2
    :try_end_a
    .catch Ldb/e; {:try_start_a .. :try_end_a} :catch_0

    .line 87
    :goto_4
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    throw v0

    .line 92
    :cond_3
    new-instance v0, LLb/O;

    .line 93
    .line 94
    const-string v1, "Invalid operation for workgroups, servers, or shares"

    .line 95
    .line 96
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw v0
.end method

.method public bridge synthetic T(ZIII)Ljava/io/OutputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LLb/P;->R1(ZIII)LLb/U;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public T0()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 12
    .line 13
    .line 14
    iget v0, p0, LLb/P;->d:I

    .line 15
    .line 16
    and-int/lit8 v0, v0, 0x10

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    :cond_1
    return v1
.end method

.method public bridge synthetic T1(I)Ljava/io/InputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LLb/P;->G1(I)LLb/T;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public varargs T2(LLb/m0;IIILvb/c;[Lvb/c;)Lvb/d;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lvb/d;",
            ">(",
            "LLb/m0;",
            "III",
            "Lvb/c<",
            "TT;>;[",
            "Lvb/c<",
            "*>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/4 v3, 0x0

    .line 2
    const/16 v4, 0x80

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move v2, p2

    .line 7
    move v5, p3

    .line 8
    move v6, p4

    .line 9
    move-object v7, p5

    .line 10
    move-object v8, p6

    .line 11
    invoke-virtual/range {v0 .. v8}, LLb/P;->P2(LLb/m0;IIIIILvb/c;[Lvb/c;)Lvb/d;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public bridge synthetic U1(Z)[Ldb/a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LLb/P;->y0(Z)[Lnb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public V1(Ljava/lang/String;)LLb/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/b0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LLb/b0;-><init>(LLb/P;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic W(Z)Ljava/io/OutputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LLb/P;->J1(Z)LLb/U;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public W1(Ljava/lang/String;I)LLb/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/b0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, LLb/b0;-><init>(LLb/P;Ljava/lang/String;IZ)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public X()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->getParent()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public X1()Ldb/G;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    return-object v0
.end method

.method public Y0(LLb/V;)[Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "*"

    .line 5
    .line 6
    invoke-static {p0, v2, v0, p1, v1}, LLb/N;->g(LLb/P;Ljava/lang/String;ILLb/V;LLb/Q;)[Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public a0()[Lnb/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LLb/P;->d0(Z)[Lnb/a;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public varargs a3(LLb/m0;Lvb/c;[Lvb/c;)Lvb/d;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lvb/d;",
            ">(",
            "LLb/m0;",
            "Lvb/c<",
            "TT;>;[",
            "Lvb/c<",
            "*>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const v3, 0x120089

    .line 2
    .line 3
    .line 4
    const/4 v4, 0x3

    .line 5
    const/4 v2, 0x1

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v5, p2

    .line 9
    move-object v6, p3

    .line 10
    invoke-virtual/range {v0 .. v6}, LLb/P;->T2(LLb/m0;IIILvb/c;[Lvb/c;)Lvb/d;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public c0()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->getAttributes()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v0, v0, -0x2

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LLb/P;->u0(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c1()[LLb/P;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "*"

    .line 5
    .line 6
    invoke-static {p0, v2, v0, v1, v1}, LLb/N;->h(LLb/P;Ljava/lang/String;ILLb/V;LLb/Q;)[LLb/P;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public c3(IZ)Ldb/M;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-virtual {p0}, LLb/P;->e0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :try_start_0
    invoke-virtual {v0}, LLb/m0;->o()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    const/16 v1, 0x10

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LLb/m0;->r(I)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, LLb/q0;

    .line 29
    .line 30
    const-string p2, "Not supported without CAP_NT_SMBS"

    .line 31
    .line 32
    invoke-direct {p1, p2}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    new-instance v1, LLb/r0;

    .line 39
    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v7, 0x1

    .line 42
    const/4 v3, 0x1

    .line 43
    const/high16 v4, -0x7ffe0000

    .line 44
    .line 45
    const/4 v5, 0x7

    .line 46
    move-object v2, p0

    .line 47
    invoke-virtual/range {v2 .. v7}, LLb/P;->j2(IIIII)LLb/S;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-direct {v1, v2, p1, p2}, LLb/r0;-><init>(LLb/S;IZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 55
    .line 56
    .line 57
    return-object v1

    .line 58
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 59
    :catchall_1
    move-exception p2

    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    :try_start_2
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :catchall_2
    move-exception v0

    .line 67
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    :cond_2
    :goto_2
    throw p2

    .line 71
    :cond_3
    new-instance p1, LLb/O;

    .line 72
    .line 73
    const-string p2, "Is not a directory"

    .line 74
    .line 75
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p1

    .line 79
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 80
    .line 81
    const-string p2, "filter must not be 0"

    .line 82
    .line 83
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p1
.end method

.method public declared-synchronized close()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/P;->l:LLb/m0;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, LLb/P;->l:LLb/m0;

    .line 8
    .line 9
    iget-object v1, p0, LLb/P;->i:Ldb/d;

    .line 10
    .line 11
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ldb/i;->A()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit p0

    .line 28
    return-void

    .line 29
    :goto_1
    monitor-exit p0

    .line 30
    throw v0
.end method

.method public connect()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Ldb/L;->close()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public d()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 10
    .line 11
    .line 12
    iget-wide v0, p0, LLb/P;->a:J

    .line 13
    .line 14
    return-wide v0

    .line 15
    :cond_0
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    return-wide v0
.end method

.method public d0(Z)[Lnb/a;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x4

    .line 6
    :try_start_0
    invoke-virtual {p0, v0, v1}, LLb/P;->x2(LLb/m0;I)Lnb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lnb/b;->d()[Lnb/a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v1, p1}, LLb/P;->s2([Lnb/a;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-object v1

    .line 28
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :catchall_1
    move-exception v1

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    :try_start_2
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :catchall_2
    move-exception v0

    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    :goto_2
    throw v1
.end method

.method public bridge synthetic d2(Ljava/lang/String;)Ldb/E;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LLb/P;->V1(Ljava/lang/String;)LLb/b0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public delete()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->k()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, LLb/P;->i(Ljava/lang/String;)V
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LLb/P;->close()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catch_0
    move-exception v0

    .line 15
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    throw v0
.end method

.method public e()V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, LLb/P;->e:J

    .line 4
    .line 5
    iput-wide v0, p0, LLb/P;->g:J

    .line 6
    .line 7
    return-void
.end method

.method public e0()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return v2

    .line 19
    :cond_1
    iget v0, p0, LLb/P;->d:I

    .line 20
    .line 21
    const/16 v3, 0x10

    .line 22
    .line 23
    and-int/2addr v0, v3

    .line 24
    if-ne v0, v3, :cond_2

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    const/4 v1, 0x0

    .line 28
    :goto_0
    return v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LLb/P;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Ldb/F;

    .line 6
    .line 7
    if-ne p0, p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 12
    .line 13
    invoke-interface {p1}, Ldb/F;->X1()Ldb/G;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, LLb/d0;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public exists()Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LLb/P;->e:J

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-lez v4, :cond_0

    .line 10
    .line 11
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 12
    .line 13
    const-string v1, "Using cached attributes"

    .line 14
    .line 15
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-boolean v0, p0, LLb/P;->h:Z

    .line 19
    .line 20
    return v0

    .line 21
    :cond_0
    const/16 v0, 0x11

    .line 22
    .line 23
    iput v0, p0, LLb/P;->d:I

    .line 24
    .line 25
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    iput-wide v0, p0, LLb/P;->a:J

    .line 28
    .line 29
    iput-wide v0, p0, LLb/P;->b:J

    .line 30
    .line 31
    iput-wide v0, p0, LLb/P;->c:J

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, LLb/P;->h:Z

    .line 35
    .line 36
    :try_start_0
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/4 v1, 0x1

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 51
    .line 52
    invoke-virtual {v0}, LLb/d0;->b()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-nez v0, :cond_3

    .line 57
    .line 58
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 59
    .line 60
    invoke-virtual {v0}, LLb/d0;->getType()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    const/4 v2, 0x2

    .line 65
    if-ne v0, v2, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0}, Ldb/d;->g()Ldb/r;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iget-object v2, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v0, v2, v1}, Ldb/r;->i(Ljava/lang/String;Z)Ldb/b;

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :catch_0
    move-exception v0

    .line 86
    goto :goto_4

    .line 87
    :catch_1
    move-exception v0

    .line 88
    goto :goto_5

    .line 89
    :catch_2
    move-exception v0

    .line 90
    goto :goto_6

    .line 91
    :cond_2
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-interface {v0}, Ldb/d;->g()Ldb/r;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-object v2, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 100
    .line 101
    invoke-virtual {v2}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-interface {v0, v2}, Ldb/r;->k(Ljava/lang/String;)Ldb/b;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-interface {v0}, Ldb/b;->f()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 114
    .line 115
    .line 116
    move-result-object v0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_2
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 117
    :try_start_1
    iget-object v2, p0, LLb/P;->k:LLb/d0;

    .line 118
    .line 119
    invoke-virtual {v2}, LLb/d0;->getType()I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    const/16 v3, 0x8

    .line 124
    .line 125
    if-ne v2, v3, :cond_4

    .line 126
    .line 127
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    if-eqz v2, :cond_5

    .line 132
    .line 133
    invoke-virtual {v2}, LLb/m0;->close()V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :catchall_0
    move-exception v1

    .line 138
    goto :goto_2

    .line 139
    :cond_4
    iget-object v2, p0, LLb/P;->k:LLb/d0;

    .line 140
    .line 141
    invoke-virtual {v2}, LLb/d0;->k()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    const/4 v3, 0x4

    .line 146
    invoke-virtual {p0, v0, v2, v3}, LLb/P;->v2(LLb/m0;Ljava/lang/String;I)Llb/j;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 147
    .line 148
    .line 149
    :cond_5
    :goto_0
    if-eqz v0, :cond_6

    .line 150
    .line 151
    :try_start_2
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 152
    .line 153
    .line 154
    :cond_6
    :goto_1
    iput-boolean v1, p0, LLb/P;->h:Z
    :try_end_2
    .catch Ljava/net/UnknownHostException; {:try_start_2 .. :try_end_2} :catch_2
    .catch LLb/O; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_0

    .line 155
    .line 156
    goto :goto_7

    .line 157
    :goto_2
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 158
    :catchall_1
    move-exception v2

    .line 159
    if-eqz v0, :cond_7

    .line 160
    .line 161
    :try_start_4
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 162
    .line 163
    .line 164
    goto :goto_3

    .line 165
    :catchall_2
    move-exception v0

    .line 166
    :try_start_5
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 167
    .line 168
    .line 169
    :cond_7
    :goto_3
    throw v2
    :try_end_5
    .catch Ljava/net/UnknownHostException; {:try_start_5 .. :try_end_5} :catch_2
    .catch LLb/O; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ldb/e; {:try_start_5 .. :try_end_5} :catch_0

    .line 170
    :goto_4
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    throw v0

    .line 175
    :goto_5
    sget-object v1, LLb/P;->r:Lorg/slf4j/Logger;

    .line 176
    .line 177
    const-string v2, "exists:"

    .line 178
    .line 179
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0}, LLb/O;->c()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    sparse-switch v1, :sswitch_data_0

    .line 187
    .line 188
    .line 189
    throw v0

    .line 190
    :goto_6
    sget-object v1, LLb/P;->r:Lorg/slf4j/Logger;

    .line 191
    .line 192
    const-string v2, "Unknown host"

    .line 193
    .line 194
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 195
    .line 196
    .line 197
    :goto_7
    :sswitch_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 198
    .line 199
    .line 200
    move-result-wide v0

    .line 201
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-interface {v2}, Ldb/i;->I()J

    .line 210
    .line 211
    .line 212
    move-result-wide v2

    .line 213
    add-long/2addr v0, v2

    .line 214
    iput-wide v0, p0, LLb/P;->e:J

    .line 215
    .line 216
    iget-boolean v0, p0, LLb/P;->h:Z

    .line 217
    .line 218
    return v0

    .line 219
    :sswitch_data_0
    .sparse-switch
        -0x3ffffff1 -> :sswitch_0
        -0x3fffffcd -> :sswitch_0
        -0x3fffffcc -> :sswitch_0
        -0x3fffffc6 -> :sswitch_0
    .end sparse-switch
.end method

.method public f(LLb/P;[[BILLb/v0;LLb/m0;LLb/m0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->e0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static/range {p0 .. p6}, LLb/L;->a(LLb/P;LLb/P;[[BILLb/v0;LLb/m0;LLb/m0;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static/range {p0 .. p6}, LLb/L;->b(LLb/P;LLb/P;[[BILLb/v0;LLb/m0;LLb/m0;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {p1}, LLb/P;->e()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public f1(J)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    const-wide/16 v7, 0x0

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-wide v5, p1

    .line 16
    :try_start_0
    invoke-virtual/range {v1 .. v8}, LLb/P;->H2(IJJJ)V
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception p1

    .line 21
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    throw p1

    .line 26
    :cond_0
    new-instance p1, LLb/O;

    .line 27
    .line 28
    const-string p2, "Invalid operation for workgroups, servers, or shares"

    .line 29
    .line 30
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1
.end method

.method public g(Lqb/k;Lqb/l;)V
    .locals 0

    .line 1
    return-void
.end method

.method public g0()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->getParent()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_2

    .line 11
    :try_start_1
    new-instance v2, LLb/P;

    .line 12
    .line 13
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-direct {v2, v0, v3}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 18
    .line 19
    .line 20
    :try_start_2
    invoke-virtual {v2}, LLb/P;->exists()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    sget-object v3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 27
    .line 28
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    sget-object v3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 35
    .line 36
    new-instance v4, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v5, "Parent does not exist "

    .line 42
    .line 43
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto :goto_4

    .line 59
    :catch_0
    move-exception v3

    .line 60
    goto :goto_3

    .line 61
    :cond_0
    :goto_0
    invoke-virtual {v2}, LLb/P;->g0()V
    :try_end_2
    .catch LLb/O; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 62
    .line 63
    .line 64
    :cond_1
    :try_start_3
    invoke-virtual {p0}, LLb/P;->u1()V
    :try_end_3
    .catch LLb/O; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catch_1
    move-exception v0

    .line 69
    :try_start_4
    sget-object v3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 70
    .line 71
    const-string v4, "mkdirs"

    .line 72
    .line 73
    invoke-interface {v3, v4, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, LLb/O;->c()I

    .line 77
    .line 78
    .line 79
    move-result v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 80
    const v4, -0x3fffffcb    # -2.0000126f

    .line 81
    .line 82
    .line 83
    if-ne v3, v4, :cond_3

    .line 84
    .line 85
    :goto_1
    :try_start_5
    invoke-virtual {v2}, LLb/P;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 86
    .line 87
    .line 88
    if-eqz v1, :cond_2

    .line 89
    .line 90
    :try_start_6
    invoke-interface {v1}, Ldb/L;->close()V
    :try_end_6
    .catch Ldb/e; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/net/MalformedURLException; {:try_start_6 .. :try_end_6} :catch_2

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :catch_2
    move-exception v0

    .line 95
    goto :goto_8

    .line 96
    :catch_3
    move-exception v0

    .line 97
    goto :goto_9

    .line 98
    :cond_2
    :goto_2
    return-void

    .line 99
    :catchall_1
    move-exception v0

    .line 100
    goto :goto_6

    .line 101
    :cond_3
    :try_start_7
    throw v0

    .line 102
    :goto_3
    sget-object v4, LLb/P;->r:Lorg/slf4j/Logger;

    .line 103
    .line 104
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-eqz v4, :cond_4

    .line 109
    .line 110
    sget-object v4, LLb/P;->r:Lorg/slf4j/Logger;

    .line 111
    .line 112
    new-instance v5, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v6, "Failed to ensure parent exists "

    .line 118
    .line 119
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-interface {v4, v0, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    :cond_4
    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 133
    :goto_4
    :try_start_8
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 134
    :catchall_2
    move-exception v3

    .line 135
    :try_start_9
    invoke-virtual {v2}, LLb/P;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 136
    .line 137
    .line 138
    goto :goto_5

    .line 139
    :catchall_3
    move-exception v2

    .line 140
    :try_start_a
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    :goto_5
    throw v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 144
    :goto_6
    :try_start_b
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 145
    :catchall_4
    move-exception v2

    .line 146
    if-eqz v1, :cond_5

    .line 147
    .line 148
    :try_start_c
    invoke-interface {v1}, Ldb/L;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 149
    .line 150
    .line 151
    goto :goto_7

    .line 152
    :catchall_5
    move-exception v1

    .line 153
    :try_start_d
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    :cond_5
    :goto_7
    throw v2
    :try_end_d
    .catch Ldb/e; {:try_start_d .. :try_end_d} :catch_3
    .catch Ljava/net/MalformedURLException; {:try_start_d .. :try_end_d} :catch_2

    .line 157
    :goto_8
    new-instance v1, LLb/O;

    .line 158
    .line 159
    const-string v2, "Invalid URL in mkdirs"

    .line 160
    .line 161
    invoke-direct {v1, v2, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 162
    .line 163
    .line 164
    throw v1

    .line 165
    :goto_9
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    throw v0
.end method

.method public getAttributes()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 12
    .line 13
    .line 14
    iget v0, p0, LLb/P;->d:I

    .line 15
    .line 16
    and-int/lit16 v0, v0, 0x7fff

    .line 17
    .line 18
    return v0
.end method

.method public getContentLength()I
    .locals 4
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0}, LLb/P;->length()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    const-wide v2, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    and-long/2addr v0, v2

    .line 11
    long-to-int v1, v0

    .line 12
    return v1

    .line 13
    :catch_0
    move-exception v0

    .line 14
    sget-object v1, LLb/P;->r:Lorg/slf4j/Logger;

    .line 15
    .line 16
    const-string v2, "getContentLength"

    .line 17
    .line 18
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public getContentLengthLong()J
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, LLb/P;->length()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-wide v0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    sget-object v1, LLb/P;->r:Lorg/slf4j/Logger;

    .line 8
    .line 9
    const-string v2, "getContentLength"

    .line 10
    .line 11
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    return-wide v0
.end method

.method public getContext()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->i:Ldb/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDate()J
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, LLb/P;->l()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-wide v0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    sget-object v1, LLb/P;->r:Lorg/slf4j/Logger;

    .line 8
    .line 9
    const-string v2, "getDate"

    .line 10
    .line 11
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    return-wide v0
.end method

.method public getInputStream()Ljava/io/InputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/T;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLb/T;-><init>(LLb/P;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getLastModified()J
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, LLb/P;->l()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-wide v0

    .line 6
    :catch_0
    move-exception v0

    .line 7
    sget-object v1, LLb/P;->r:Lorg/slf4j/Logger;

    .line 8
    .line 9
    const-string v2, "getLastModified"

    .line 10
    .line 11
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getOutputStream()Ljava/io/OutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LLb/U;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLb/U;-><init>(LLb/P;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->getPath()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getType()I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->getType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 12
    .line 13
    .line 14
    move-result-object v1
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    :try_start_1
    iget-object v2, p0, LLb/P;->k:LLb/d0;

    .line 16
    .line 17
    invoke-interface {v1}, Ldb/L;->V0()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v2, v3}, LLb/d0;->x(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    :try_start_2
    invoke-interface {v1}, Ldb/L;->close()V
    :try_end_2
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_0

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :catch_0
    move-exception v0

    .line 29
    goto :goto_2

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 32
    :catchall_1
    move-exception v2

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    :try_start_4
    invoke-interface {v1}, Ldb/L;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_2
    move-exception v1

    .line 40
    :try_start_5
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    :goto_0
    throw v2
    :try_end_5
    .catch Ldb/e; {:try_start_5 .. :try_end_5} :catch_0

    .line 44
    :cond_1
    :goto_1
    return v0

    .line 45
    :goto_2
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    throw v0
.end method

.method public bridge synthetic h2(Z)[Ldb/a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LLb/P;->d0(Z)[Lnb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i(Ljava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_c

    .line 8
    .line 9
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :try_start_0
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_a

    .line 19
    .line 20
    iget v1, p0, LLb/P;->d:I

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    and-int/2addr v1, v3

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, LLb/P;->c0()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto/16 :goto_9

    .line 32
    .line 33
    :cond_0
    :goto_0
    sget-object v1, LLb/P;->r:Lorg/slf4j/Logger;

    .line 34
    .line 35
    invoke-interface {v1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    sget-object v1, LLb/P;->r:Lorg/slf4j/Logger;

    .line 42
    .line 43
    new-instance v4, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v5, "delete: "

    .line 49
    .line 50
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-interface {v1, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget v1, p0, LLb/P;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    and-int/lit8 v1, v1, 0x10

    .line 66
    .line 67
    const/high16 v4, 0x10000

    .line 68
    .line 69
    const/4 v5, 0x0

    .line 70
    if-eqz v1, :cond_7

    .line 71
    .line 72
    :try_start_1
    const-string v1, "*"

    .line 73
    .line 74
    const/16 v6, 0x16

    .line 75
    .line 76
    invoke-static {p0, v1, v6, v2, v2}, LLb/N;->b(LLb/P;Ljava/lang/String;ILdb/w;Ldb/v;)Ldb/g;

    .line 77
    .line 78
    .line 79
    move-result-object v1
    :try_end_1
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    :goto_1
    :try_start_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_3

    .line 85
    .line 86
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Ldb/F;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 91
    .line 92
    :try_start_3
    invoke-interface {v2}, Ldb/F;->delete()V
    :try_end_3
    .catch Ldb/e; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 93
    .line 94
    .line 95
    :try_start_4
    invoke-interface {v2}, Ldb/F;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :catchall_1
    move-exception v2

    .line 100
    goto :goto_4

    .line 101
    :catchall_2
    move-exception v6

    .line 102
    goto :goto_2

    .line 103
    :catch_0
    move-exception v6

    .line 104
    :try_start_5
    invoke-static {v6}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    throw v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 109
    :goto_2
    :try_start_6
    throw v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 110
    :catchall_3
    move-exception v7

    .line 111
    if-eqz v2, :cond_2

    .line 112
    .line 113
    :try_start_7
    invoke-interface {v2}, Ldb/F;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 114
    .line 115
    .line 116
    goto :goto_3

    .line 117
    :catchall_4
    move-exception v2

    .line 118
    :try_start_8
    invoke-virtual {v6, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    :cond_2
    :goto_3
    throw v7
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 122
    :cond_3
    :try_start_9
    invoke-interface {v1}, Ldb/g;->close()V
    :try_end_9
    .catch LLb/O; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 123
    .line 124
    .line 125
    goto :goto_7

    .line 126
    :catch_1
    move-exception v1

    .line 127
    goto :goto_6

    .line 128
    :goto_4
    :try_start_a
    throw v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 129
    :catchall_5
    move-exception v6

    .line 130
    if-eqz v1, :cond_4

    .line 131
    .line 132
    :try_start_b
    invoke-interface {v1}, Ldb/g;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 133
    .line 134
    .line 135
    goto :goto_5

    .line 136
    :catchall_6
    move-exception v1

    .line 137
    :try_start_c
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    :cond_4
    :goto_5
    throw v6
    :try_end_c
    .catch LLb/O; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 141
    :goto_6
    :try_start_d
    sget-object v2, LLb/P;->r:Lorg/slf4j/Logger;

    .line 142
    .line 143
    const-string v6, "delete"

    .line 144
    .line 145
    invoke-interface {v2, v6, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1}, LLb/O;->c()I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    const v6, -0x3ffffff1    # -2.0000036f

    .line 153
    .line 154
    .line 155
    if-ne v2, v6, :cond_6

    .line 156
    .line 157
    :goto_7
    invoke-virtual {v0}, LLb/m0;->o()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_5

    .line 162
    .line 163
    new-instance v1, Lwb/e;

    .line 164
    .line 165
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-direct {v1, v2, p1}, Lwb/e;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1, v4}, Lwb/e;->h1(I)V

    .line 173
    .line 174
    .line 175
    const/16 v2, 0x1001

    .line 176
    .line 177
    invoke-virtual {v1, v2}, Lwb/e;->g1(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1, v3}, Lwb/e;->f1(I)V

    .line 181
    .line 182
    .line 183
    new-instance v2, Lwb/c;

    .line 184
    .line 185
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    invoke-direct {v2, v3, p1}, Lwb/c;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1, v2}, Lvb/b;->p0(Lvb/b;)Z

    .line 193
    .line 194
    .line 195
    new-array p1, v5, [LLb/B;

    .line 196
    .line 197
    invoke-virtual {v0, v1, p1}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 198
    .line 199
    .line 200
    goto :goto_8

    .line 201
    :cond_5
    new-instance v1, Lqb/g;

    .line 202
    .line 203
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-direct {v1, v2, p1}, Lqb/g;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    new-instance p1, Lqb/c;

    .line 211
    .line 212
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-direct {p1, v2}, Lqb/c;-><init>(Ldb/i;)V

    .line 217
    .line 218
    .line 219
    new-array v2, v5, [LLb/B;

    .line 220
    .line 221
    invoke-virtual {v0, v1, p1, v2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 222
    .line 223
    .line 224
    goto :goto_8

    .line 225
    :cond_6
    throw v1

    .line 226
    :cond_7
    invoke-virtual {v0}, LLb/m0;->o()Z

    .line 227
    .line 228
    .line 229
    move-result v1

    .line 230
    if-eqz v1, :cond_8

    .line 231
    .line 232
    new-instance v1, Lwb/e;

    .line 233
    .line 234
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    invoke-direct {v1, v2, v3}, Lwb/e;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1, v4}, Lwb/e;->h1(I)V

    .line 246
    .line 247
    .line 248
    const/16 v2, 0x1000

    .line 249
    .line 250
    invoke-virtual {v1, v2}, Lwb/e;->g1(I)V

    .line 251
    .line 252
    .line 253
    new-instance v2, Lwb/c;

    .line 254
    .line 255
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-direct {v2, v3, p1}, Lwb/c;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v1, v2}, Lvb/b;->p0(Lvb/b;)Z

    .line 263
    .line 264
    .line 265
    new-array p1, v5, [LLb/B;

    .line 266
    .line 267
    invoke-virtual {v0, v1, p1}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 268
    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_8
    new-instance v1, Lqb/f;

    .line 272
    .line 273
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-direct {v1, v2, p1}, Lqb/f;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    new-instance p1, Lqb/c;

    .line 281
    .line 282
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-direct {p1, v2}, Lqb/c;-><init>(Ldb/i;)V

    .line 287
    .line 288
    .line 289
    new-array v2, v5, [LLb/B;

    .line 290
    .line 291
    invoke-virtual {v0, v1, p1, v2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 292
    .line 293
    .line 294
    :goto_8
    const-wide/16 v1, 0x0

    .line 295
    .line 296
    iput-wide v1, p0, LLb/P;->g:J

    .line 297
    .line 298
    iput-wide v1, p0, LLb/P;->e:J
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 299
    .line 300
    if-eqz v0, :cond_9

    .line 301
    .line 302
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 303
    .line 304
    .line 305
    :cond_9
    return-void

    .line 306
    :cond_a
    :try_start_e
    new-instance p1, LLb/O;

    .line 307
    .line 308
    const v1, -0x3fffffcc    # -2.0000124f

    .line 309
    .line 310
    .line 311
    invoke-direct {p1, v1, v2}, LLb/O;-><init>(ILjava/lang/Throwable;)V

    .line 312
    .line 313
    .line 314
    throw p1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 315
    :goto_9
    :try_start_f
    throw p1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 316
    :catchall_7
    move-exception v1

    .line 317
    if-eqz v0, :cond_b

    .line 318
    .line 319
    :try_start_10
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 320
    .line 321
    .line 322
    goto :goto_a

    .line 323
    :catchall_8
    move-exception v0

    .line 324
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 325
    .line 326
    .line 327
    :cond_b
    :goto_a
    throw v1

    .line 328
    :cond_c
    new-instance p1, LLb/O;

    .line 329
    .line 330
    const-string v0, "Invalid operation for workgroups, servers, or shares"

    .line 331
    .line 332
    invoke-direct {p1, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    throw p1
.end method

.method public i0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->getServer()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic j1(Z)Ldb/y;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LLb/P;->D(Z)LLb/C;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j2(IIIII)LLb/S;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->N0()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    move-object v0, p0

    .line 6
    move v2, p1

    .line 7
    move v3, p2

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    invoke-virtual/range {v0 .. v6}, LLb/P;->k2(Ljava/lang/String;IIIII)LLb/S;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public declared-synchronized k()LLb/m0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/P;->l:LLb/m0;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {v0}, LLb/m0;->isConnected()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, LLb/P;->l:LLb/m0;

    .line 14
    .line 15
    invoke-virtual {v0}, LLb/m0;->c()LLb/m0;

    .line 16
    .line 17
    .line 18
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    monitor-exit p0

    .line 20
    return-object v0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    :try_start_1
    iget-object v0, p0, LLb/P;->l:LLb/m0;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    iget-object v0, p0, LLb/P;->i:Ldb/d;

    .line 28
    .line 29
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ldb/i;->A()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, LLb/P;->l:LLb/m0;

    .line 40
    .line 41
    invoke-virtual {v0}, LLb/m0;->release()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object v0, p0, LLb/P;->j:LLb/k0;

    .line 45
    .line 46
    iget-object v1, p0, LLb/P;->k:LLb/d0;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, LLb/k0;->g(LLb/d0;)LLb/m0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, LLb/P;->l:LLb/m0;

    .line 53
    .line 54
    invoke-virtual {v0}, LLb/m0;->O2()V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LLb/P;->i:Ldb/d;

    .line 58
    .line 59
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-interface {v0}, Ldb/i;->A()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    iget-object v0, p0, LLb/P;->l:LLb/m0;

    .line 70
    .line 71
    invoke-virtual {v0}, LLb/m0;->c()LLb/m0;

    .line 72
    .line 73
    .line 74
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    monitor-exit p0

    .line 76
    return-object v0

    .line 77
    :cond_3
    :try_start_2
    iget-object v0, p0, LLb/P;->l:LLb/m0;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    .line 79
    monitor-exit p0

    .line 80
    return-object v0

    .line 81
    :goto_1
    monitor-exit p0

    .line 82
    throw v0
.end method

.method public bridge synthetic k1()[Ldb/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->a0()[Lnb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k2(Ljava/lang/String;IIIII)LLb/S;
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v11, p1

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p0}, LLb/P;->k()LLb/m0;

    .line 6
    .line 7
    .line 8
    move-result-object v13

    .line 9
    :try_start_0
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 10
    .line 11
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x4

    .line 16
    const/4 v3, 0x3

    .line 17
    const/4 v4, 0x5

    .line 18
    const/4 v10, 0x2

    .line 19
    const/4 v14, 0x1

    .line 20
    const/4 v15, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 24
    .line 25
    const-string v5, "openUnshared: %s flags: %x access: %x attrs: %x options: %x"

    .line 26
    .line 27
    new-array v6, v4, [Ljava/lang/Object;

    .line 28
    .line 29
    aput-object v11, v6, v15

    .line 30
    .line 31
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    aput-object v7, v6, v14

    .line 36
    .line 37
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    aput-object v7, v6, v10

    .line 42
    .line 43
    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    aput-object v7, v6, v3

    .line 48
    .line 49
    invoke-static/range {p6 .. p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    aput-object v7, v6, v2

    .line 54
    .line 55
    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-interface {v0, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    move-object v2, v0

    .line 65
    goto/16 :goto_8

    .line 66
    .line 67
    :cond_0
    :goto_0
    invoke-virtual {v13}, LLb/m0;->b()Ldb/i;

    .line 68
    .line 69
    .line 70
    move-result-object v12

    .line 71
    invoke-virtual {v13}, LLb/m0;->o()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const/16 v5, 0x10

    .line 76
    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    new-instance v0, Lwb/e;

    .line 80
    .line 81
    invoke-direct {v0, v12, v11}, Lwb/e;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    move/from16 v9, p3

    .line 85
    .line 86
    invoke-virtual {v0, v9}, Lwb/e;->h1(I)V

    .line 87
    .line 88
    .line 89
    and-int/lit8 v6, p2, 0x40

    .line 90
    .line 91
    const/16 v7, 0x40

    .line 92
    .line 93
    if-ne v6, v7, :cond_1

    .line 94
    .line 95
    and-int/lit8 v8, p2, 0x10

    .line 96
    .line 97
    if-ne v8, v5, :cond_1

    .line 98
    .line 99
    invoke-virtual {v0, v4}, Lwb/e;->f1(I)V

    .line 100
    .line 101
    .line 102
    :goto_1
    move/from16 v7, p4

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_1
    if-ne v6, v7, :cond_2

    .line 106
    .line 107
    invoke-virtual {v0, v2}, Lwb/e;->f1(I)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    and-int/lit8 v2, p2, 0x20

    .line 112
    .line 113
    const/16 v4, 0x20

    .line 114
    .line 115
    if-ne v2, v4, :cond_3

    .line 116
    .line 117
    invoke-virtual {v0, v10}, Lwb/e;->f1(I)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    and-int/lit8 v2, p2, 0x10

    .line 122
    .line 123
    if-ne v2, v5, :cond_4

    .line 124
    .line 125
    invoke-virtual {v0, v3}, Lwb/e;->f1(I)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_4
    invoke-virtual {v0, v14}, Lwb/e;->f1(I)V

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :goto_2
    invoke-virtual {v0, v7}, Lwb/e;->m1(I)V

    .line 134
    .line 135
    .line 136
    move/from16 v8, p5

    .line 137
    .line 138
    invoke-virtual {v0, v8}, Lwb/e;->i1(I)V

    .line 139
    .line 140
    .line 141
    new-array v2, v15, [LLb/B;

    .line 142
    .line 143
    invoke-virtual {v13, v0, v2}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Lwb/f;

    .line 148
    .line 149
    invoke-virtual {v0}, Lwb/f;->h1()J

    .line 150
    .line 151
    .line 152
    move-result-wide v15

    .line 153
    new-instance v17, LLb/S;

    .line 154
    .line 155
    invoke-virtual {v0}, Lwb/f;->j1()[B

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-virtual {v0}, Lwb/f;->h1()J

    .line 160
    .line 161
    .line 162
    move-result-wide v18

    .line 163
    const/4 v10, 0x0

    .line 164
    const/16 v20, 0x0

    .line 165
    .line 166
    move-object/from16 v2, v17

    .line 167
    .line 168
    move-object v3, v12

    .line 169
    move-object v5, v13

    .line 170
    move-object/from16 v6, p1

    .line 171
    .line 172
    move/from16 v7, p2

    .line 173
    .line 174
    move/from16 v8, p3

    .line 175
    .line 176
    move v9, v10

    .line 177
    move/from16 v10, v20

    .line 178
    .line 179
    move-object v14, v12

    .line 180
    move-wide/from16 v11, v18

    .line 181
    .line 182
    invoke-direct/range {v2 .. v12}, LLb/S;-><init>(Ldb/i;[BLLb/m0;Ljava/lang/String;IIIIJ)V

    .line 183
    .line 184
    .line 185
    :goto_3
    move-wide v2, v15

    .line 186
    const/4 v8, 0x1

    .line 187
    const/4 v15, 0x1

    .line 188
    goto/16 :goto_7

    .line 189
    .line 190
    :cond_5
    move/from16 v9, p3

    .line 191
    .line 192
    move/from16 v7, p4

    .line 193
    .line 194
    move/from16 v8, p5

    .line 195
    .line 196
    move-object v14, v12

    .line 197
    invoke-virtual {v13, v5}, LLb/m0;->r(I)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_6

    .line 202
    .line 203
    new-instance v0, Lqb/l;

    .line 204
    .line 205
    invoke-direct {v0, v14}, Lqb/l;-><init>(Ldb/i;)V

    .line 206
    .line 207
    .line 208
    new-instance v12, Lqb/k;

    .line 209
    .line 210
    const/4 v10, 0x0

    .line 211
    move-object v2, v12

    .line 212
    move-object v3, v14

    .line 213
    move-object/from16 v4, p1

    .line 214
    .line 215
    move/from16 v5, p2

    .line 216
    .line 217
    move/from16 v6, p3

    .line 218
    .line 219
    move/from16 v7, p4

    .line 220
    .line 221
    move/from16 v8, p5

    .line 222
    .line 223
    move/from16 v9, p6

    .line 224
    .line 225
    invoke-direct/range {v2 .. v10}, Lqb/k;-><init>(Ldb/i;Ljava/lang/String;IIIIILpb/c;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1, v12, v0}, LLb/P;->g(Lqb/k;Lqb/l;)V

    .line 229
    .line 230
    .line 231
    new-array v2, v15, [LLb/B;

    .line 232
    .line 233
    invoke-virtual {v13, v12, v0, v2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Lqb/l;->h1()J

    .line 237
    .line 238
    .line 239
    move-result-wide v15

    .line 240
    iget-object v2, v1, LLb/P;->k:LLb/d0;

    .line 241
    .line 242
    invoke-virtual {v0}, Lqb/l;->k1()I

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    invoke-virtual {v2, v3}, LLb/d0;->x(I)V

    .line 247
    .line 248
    .line 249
    new-instance v17, LLb/S;

    .line 250
    .line 251
    invoke-virtual {v0}, Lqb/l;->j1()I

    .line 252
    .line 253
    .line 254
    move-result v4

    .line 255
    invoke-virtual {v0}, Lqb/l;->h1()J

    .line 256
    .line 257
    .line 258
    move-result-wide v18

    .line 259
    move-object/from16 v2, v17

    .line 260
    .line 261
    move-object v3, v14

    .line 262
    move-object v5, v13

    .line 263
    move-object/from16 v6, p1

    .line 264
    .line 265
    move/from16 v7, p2

    .line 266
    .line 267
    move/from16 v8, p3

    .line 268
    .line 269
    move/from16 v9, p5

    .line 270
    .line 271
    move/from16 v10, p6

    .line 272
    .line 273
    move-wide/from16 v11, v18

    .line 274
    .line 275
    invoke-direct/range {v2 .. v12}, LLb/S;-><init>(Ldb/i;ILLb/m0;Ljava/lang/String;IIIIJ)V

    .line 276
    .line 277
    .line 278
    goto :goto_3

    .line 279
    :cond_6
    new-instance v12, Lqb/p;

    .line 280
    .line 281
    invoke-direct {v12, v14}, Lqb/p;-><init>(Ldb/i;)V

    .line 282
    .line 283
    .line 284
    new-instance v0, Lqb/o;

    .line 285
    .line 286
    const/4 v9, 0x0

    .line 287
    move-object v2, v0

    .line 288
    move-object v3, v14

    .line 289
    move-object/from16 v4, p1

    .line 290
    .line 291
    move/from16 v5, p3

    .line 292
    .line 293
    move/from16 v6, p4

    .line 294
    .line 295
    move/from16 v7, p2

    .line 296
    .line 297
    move/from16 v8, p5

    .line 298
    .line 299
    invoke-direct/range {v2 .. v9}, Lqb/o;-><init>(Ldb/i;Ljava/lang/String;IIIILpb/c;)V

    .line 300
    .line 301
    .line 302
    new-array v2, v15, [LLb/B;

    .line 303
    .line 304
    invoke-virtual {v13, v0, v12, v2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 305
    .line 306
    .line 307
    iget-object v0, v1, LLb/P;->k:LLb/d0;

    .line 308
    .line 309
    invoke-virtual {v12}, Lqb/p;->i1()I

    .line 310
    .line 311
    .line 312
    move-result v2

    .line 313
    invoke-virtual {v0, v2}, LLb/d0;->x(I)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v12}, Lqb/p;->e1()I

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    int-to-long v2, v0

    .line 321
    new-instance v0, Lqb/v;

    .line 322
    .line 323
    invoke-direct {v0, v14, v15}, Lqb/v;-><init>(Ldb/i;I)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v0, v10}, Lqb/v;->Z0(I)V

    .line 327
    .line 328
    .line 329
    new-instance v4, Lqb/w;

    .line 330
    .line 331
    invoke-direct {v4, v14}, Lqb/w;-><init>(Ldb/i;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v12}, Lqb/p;->g1()I

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    invoke-virtual {v0, v5}, Lqb/v;->Y0(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 339
    .line 340
    .line 341
    :try_start_1
    new-array v5, v15, [LLb/B;

    .line 342
    .line 343
    invoke-virtual {v13, v0, v4, v5}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 344
    .line 345
    .line 346
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 347
    .line 348
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    if-eqz v0, :cond_7

    .line 353
    .line 354
    invoke-virtual {v4}, Lqb/w;->Y0()J

    .line 355
    .line 356
    .line 357
    move-result-wide v5

    .line 358
    cmp-long v0, v5, v2

    .line 359
    .line 360
    if-eqz v0, :cond_7

    .line 361
    .line 362
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 363
    .line 364
    const-string v5, "Open returned wrong size %d != %d"

    .line 365
    .line 366
    new-array v6, v10, [Ljava/lang/Object;

    .line 367
    .line 368
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 369
    .line 370
    .line 371
    move-result-object v7

    .line 372
    aput-object v7, v6, v15

    .line 373
    .line 374
    invoke-virtual {v4}, Lqb/w;->Y0()J

    .line 375
    .line 376
    .line 377
    move-result-wide v7

    .line 378
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 379
    .line 380
    .line 381
    move-result-object v7

    .line 382
    const/4 v8, 0x1

    .line 383
    aput-object v7, v6, v8

    .line 384
    .line 385
    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v5

    .line 389
    invoke-interface {v0, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    goto :goto_4

    .line 393
    :catch_0
    move-exception v0

    .line 394
    goto :goto_5

    .line 395
    :cond_7
    :goto_4
    invoke-virtual {v4}, Lqb/w;->Y0()J

    .line 396
    .line 397
    .line 398
    move-result-wide v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 399
    move-wide/from16 v16, v2

    .line 400
    .line 401
    const/4 v0, 0x1

    .line 402
    goto :goto_6

    .line 403
    :goto_5
    :try_start_2
    sget-object v4, LLb/P;->r:Lorg/slf4j/Logger;

    .line 404
    .line 405
    const-string v5, "Seek failed"

    .line 406
    .line 407
    invoke-interface {v4, v5, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 408
    .line 409
    .line 410
    move-wide/from16 v16, v2

    .line 411
    .line 412
    const/4 v0, 0x0

    .line 413
    :goto_6
    new-instance v18, LLb/S;

    .line 414
    .line 415
    invoke-virtual {v12}, Lqb/p;->g1()I

    .line 416
    .line 417
    .line 418
    move-result v4

    .line 419
    const/4 v9, 0x0

    .line 420
    const/4 v10, 0x0

    .line 421
    move-object/from16 v2, v18

    .line 422
    .line 423
    move-object v3, v14

    .line 424
    move-object v5, v13

    .line 425
    move-object/from16 v6, p1

    .line 426
    .line 427
    move/from16 v7, p2

    .line 428
    .line 429
    move/from16 v8, p3

    .line 430
    .line 431
    move-object/from16 v19, v12

    .line 432
    .line 433
    move-wide/from16 v11, v16

    .line 434
    .line 435
    invoke-direct/range {v2 .. v12}, LLb/S;-><init>(Ldb/i;ILLb/m0;Ljava/lang/String;IIIIJ)V

    .line 436
    .line 437
    .line 438
    move v8, v0

    .line 439
    move-wide/from16 v2, v16

    .line 440
    .line 441
    move-object/from16 v17, v18

    .line 442
    .line 443
    move-object/from16 v0, v19

    .line 444
    .line 445
    :goto_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 446
    .line 447
    .line 448
    move-result-wide v4

    .line 449
    invoke-interface {v14}, Ldb/i;->I()J

    .line 450
    .line 451
    .line 452
    move-result-wide v6

    .line 453
    add-long/2addr v4, v6

    .line 454
    if-eqz v8, :cond_8

    .line 455
    .line 456
    iput-wide v2, v1, LLb/P;->f:J

    .line 457
    .line 458
    iput-wide v4, v1, LLb/P;->g:J

    .line 459
    .line 460
    :cond_8
    if-eqz v15, :cond_9

    .line 461
    .line 462
    invoke-interface {v0}, Llb/j;->f()J

    .line 463
    .line 464
    .line 465
    move-result-wide v2

    .line 466
    iput-wide v2, v1, LLb/P;->a:J

    .line 467
    .line 468
    invoke-interface {v0}, Llb/j;->i()J

    .line 469
    .line 470
    .line 471
    move-result-wide v2

    .line 472
    iput-wide v2, v1, LLb/P;->b:J

    .line 473
    .line 474
    invoke-interface {v0}, Llb/j;->v()J

    .line 475
    .line 476
    .line 477
    move-result-wide v2

    .line 478
    iput-wide v2, v1, LLb/P;->c:J

    .line 479
    .line 480
    invoke-interface {v0}, Llb/j;->getAttributes()I

    .line 481
    .line 482
    .line 483
    move-result v0

    .line 484
    and-int/lit16 v0, v0, 0x7fff

    .line 485
    .line 486
    iput v0, v1, LLb/P;->d:I

    .line 487
    .line 488
    iput-wide v4, v1, LLb/P;->e:J

    .line 489
    .line 490
    :cond_9
    const/4 v2, 0x1

    .line 491
    iput-boolean v2, v1, LLb/P;->h:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 492
    .line 493
    invoke-virtual {v13}, LLb/m0;->close()V

    .line 494
    .line 495
    .line 496
    return-object v17

    .line 497
    :goto_8
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 498
    :catchall_1
    move-exception v0

    .line 499
    move-object v3, v0

    .line 500
    if-eqz v13, :cond_a

    .line 501
    .line 502
    :try_start_4
    invoke-virtual {v13}, LLb/m0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 503
    .line 504
    .line 505
    goto :goto_9

    .line 506
    :catchall_2
    move-exception v0

    .line 507
    move-object v4, v0

    .line 508
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 509
    .line 510
    .line 511
    :cond_a
    :goto_9
    throw v3
.end method

.method public l()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 10
    .line 11
    .line 12
    iget-wide v0, p0, LLb/P;->b:J

    .line 13
    .line 14
    return-wide v0

    .line 15
    :cond_0
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    return-wide v0
.end method

.method public bridge synthetic l0(ZI)Ljava/io/OutputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LLb/P;->P1(ZI)LLb/U;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l1(LLb/Q;)[LLb/P;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "*"

    .line 5
    .line 6
    invoke-static {p0, v2, v0, v1, p1}, LLb/N;->h(LLb/P;Ljava/lang/String;ILLb/V;LLb/Q;)[LLb/P;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public length()J
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LLb/P;->g:J

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-lez v4, :cond_0

    .line 10
    .line 11
    iget-wide v0, p0, LLb/P;->f:J

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    :try_start_0
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 15
    .line 16
    .line 17
    move-result-object v0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    :try_start_1
    invoke-virtual {p0}, LLb/P;->getType()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/16 v2, 0x8

    .line 23
    .line 24
    if-ne v1, v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LLb/P;->m(LLb/m0;)Llb/a;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1}, Llb/a;->b()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    iput-wide v1, p0, LLb/P;->f:J

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v1

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    iget-object v2, p0, LLb/P;->k:LLb/d0;

    .line 40
    .line 41
    invoke-virtual {v2}, LLb/d0;->isRoot()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    const/16 v2, 0x10

    .line 48
    .line 49
    if-eq v1, v2, :cond_2

    .line 50
    .line 51
    iget-object v1, p0, LLb/P;->k:LLb/d0;

    .line 52
    .line 53
    invoke-virtual {v1}, LLb/d0;->k()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const/4 v2, 0x5

    .line 58
    invoke-virtual {p0, v0, v1, v2}, LLb/P;->v2(LLb/m0;Ljava/lang/String;I)Llb/j;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const-wide/16 v1, 0x0

    .line 63
    .line 64
    iput-wide v1, p0, LLb/P;->f:J

    .line 65
    .line 66
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 67
    .line 68
    .line 69
    move-result-wide v1

    .line 70
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-interface {v3}, Ldb/d;->b()Ldb/i;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-interface {v3}, Ldb/i;->I()J

    .line 79
    .line 80
    .line 81
    move-result-wide v3

    .line 82
    add-long/2addr v1, v3

    .line 83
    iput-wide v1, p0, LLb/P;->g:J

    .line 84
    .line 85
    iget-wide v1, p0, LLb/P;->f:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    :try_start_2
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_2
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_0

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :catch_0
    move-exception v0

    .line 94
    goto :goto_4

    .line 95
    :cond_3
    :goto_1
    return-wide v1

    .line 96
    :goto_2
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 97
    :catchall_1
    move-exception v2

    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    :try_start_4
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :catchall_2
    move-exception v0

    .line 105
    :try_start_5
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    :cond_4
    :goto_3
    throw v2
    :try_end_5
    .catch Ldb/e; {:try_start_5 .. :try_end_5} :catch_0

    .line 109
    :goto_4
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    throw v0
.end method

.method public final m(LLb/m0;)Llb/a;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;,
            LLb/O;
        }
    .end annotation

    .line 1
    const-class v0, Llb/a;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    :try_start_0
    invoke-virtual {p0, p1, v0, v1}, LLb/P;->t2(LLb/m0;Ljava/lang/Class;B)Lob/k;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Llb/a;
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception v1

    .line 12
    sget-object v2, LLb/P;->r:Lorg/slf4j/Logger;

    .line 13
    .line 14
    const-string v3, "getDiskFreeSpace"

    .line 15
    .line 16
    invoke-interface {v2, v3, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, LLb/O;->c()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const v3, -0x3fffffff    # -2.0000002f

    .line 24
    .line 25
    .line 26
    if-eq v2, v3, :cond_0

    .line 27
    .line 28
    const v3, -0x3ffffffd    # -2.0000007f

    .line 29
    .line 30
    .line 31
    if-ne v2, v3, :cond_1

    .line 32
    .line 33
    :cond_0
    invoke-virtual {p1}, LLb/m0;->o()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    const/4 v1, -0x1

    .line 40
    invoke-virtual {p0, p1, v0, v1}, LLb/P;->t2(LLb/m0;Ljava/lang/Class;B)Lob/k;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    move-object v1, p1

    .line 45
    check-cast v1, Llb/a;

    .line 46
    .line 47
    :goto_0
    return-object v1

    .line 48
    :cond_1
    throw v1
.end method

.method public o1()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->getType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public bridge synthetic o2(Ljava/lang/String;I)Ldb/E;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LLb/P;->W1(Ljava/lang/String;I)LLb/b0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic openInputStream()Ljava/io/InputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->A1()LLb/T;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public p()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public p0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->f()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public q1(LLb/V;)[LLb/P;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "*"

    .line 5
    .line 6
    invoke-static {p0, v2, v0, p1, v1}, LLb/N;->h(LLb/P;Ljava/lang/String;ILLb/V;LLb/Q;)[LLb/P;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic q2()Ldb/y;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->C()LLb/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public r0(Ldb/F;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const-string v0, "Interrupted while joining copy thread"

    .line 2
    .line 3
    instance-of v1, p1, LLb/P;

    .line 4
    .line 5
    if-eqz v1, :cond_5

    .line 6
    .line 7
    move-object v3, p1

    .line 8
    check-cast v3, LLb/P;

    .line 9
    .line 10
    :try_start_0
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_1

    .line 14
    :try_start_1
    invoke-virtual {v3}, LLb/P;->k()LLb/m0;

    .line 15
    .line 16
    .line 17
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 18
    :try_start_2
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v9, 0x0

    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    iget-object v2, p0, LLb/P;->k:LLb/d0;

    .line 26
    .line 27
    invoke-virtual {v2}, LLb/d0;->b()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-virtual {v3}, LLb/P;->X1()Ldb/G;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2}, Ldb/G;->b()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    iget-object v2, p0, LLb/P;->k:LLb/d0;

    .line 44
    .line 45
    invoke-virtual {v3}, LLb/P;->X1()Ldb/G;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v2, v4}, LLb/d0;->i(Ldb/G;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_0

    .line 54
    .line 55
    new-instance v10, LLb/v0;

    .line 56
    .line 57
    invoke-direct {v10}, LLb/v0;-><init>()V

    .line 58
    .line 59
    .line 60
    const/4 v2, 0x1

    .line 61
    invoke-virtual {v10, v2}, Ljava/lang/Thread;->setDaemon(Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 62
    .line 63
    .line 64
    const/4 v11, -0x1

    .line 65
    :try_start_3
    invoke-virtual {v10}, Ljava/lang/Thread;->start()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, LLb/m0;->getReceiveBufferSize()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    add-int/lit8 v2, v2, -0x46

    .line 73
    .line 74
    invoke-virtual {v1}, LLb/m0;->getSendBufferSize()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    add-int/lit8 v4, v4, -0x46

    .line 79
    .line 80
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    const/4 v2, 0x2

    .line 85
    filled-new-array {v2, v5}, [I

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    sget-object v4, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    .line 90
    .line 91
    invoke-static {v4, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    move-object v4, v2

    .line 96
    check-cast v4, [[B

    .line 97
    .line 98
    move-object v2, p0

    .line 99
    move-object v6, v10

    .line 100
    move-object v7, p1

    .line 101
    move-object v8, v1

    .line 102
    invoke-virtual/range {v2 .. v8}, LLb/P;->f(LLb/P;[[BILLb/v0;LLb/m0;LLb/m0;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 103
    .line 104
    .line 105
    :try_start_4
    invoke-virtual {v10, v9, v11, v9}, LLb/v0;->c([BILLb/U;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v10}, Ljava/lang/Thread;->interrupt()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 109
    .line 110
    .line 111
    :try_start_5
    invoke-virtual {v10}, Ljava/lang/Thread;->join()V
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :catchall_0
    move-exception v0

    .line 116
    goto :goto_2

    .line 117
    :catch_0
    move-exception v2

    .line 118
    :try_start_6
    sget-object v3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 119
    .line 120
    invoke-interface {v3, v0, v2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 121
    .line 122
    .line 123
    :goto_0
    :try_start_7
    invoke-virtual {v1}, LLb/m0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 124
    .line 125
    .line 126
    :try_start_8
    invoke-virtual {p1}, LLb/m0;->close()V
    :try_end_8
    .catch Ldb/e; {:try_start_8 .. :try_end_8} :catch_1

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :catch_1
    move-exception p1

    .line 131
    goto :goto_6

    .line 132
    :catchall_1
    move-exception v0

    .line 133
    goto :goto_4

    .line 134
    :catchall_2
    move-exception v2

    .line 135
    :try_start_9
    invoke-virtual {v10, v9, v11, v9}, LLb/v0;->c([BILLb/U;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v10}, Ljava/lang/Thread;->interrupt()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 139
    .line 140
    .line 141
    :try_start_a
    invoke-virtual {v10}, Ljava/lang/Thread;->join()V
    :try_end_a
    .catch Ljava/lang/InterruptedException; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :catch_2
    move-exception v3

    .line 146
    :try_start_b
    sget-object v4, LLb/P;->r:Lorg/slf4j/Logger;

    .line 147
    .line 148
    invoke-interface {v4, v0, v3}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    :goto_1
    throw v2

    .line 152
    :cond_0
    new-instance v0, LLb/O;

    .line 153
    .line 154
    const-string v2, "Source and destination paths overlap."

    .line 155
    .line 156
    invoke-direct {v0, v2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw v0

    .line 160
    :cond_1
    new-instance v0, LLb/O;

    .line 161
    .line 162
    const-string v2, "Invalid operation for workgroups or servers"

    .line 163
    .line 164
    invoke-direct {v0, v2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw v0

    .line 168
    :cond_2
    new-instance v0, LLb/O;

    .line 169
    .line 170
    const v2, -0x3fffffcc    # -2.0000124f

    .line 171
    .line 172
    .line 173
    invoke-direct {v0, v2, v9}, LLb/O;-><init>(ILjava/lang/Throwable;)V

    .line 174
    .line 175
    .line 176
    throw v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 177
    :goto_2
    :try_start_c
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 178
    :catchall_3
    move-exception v2

    .line 179
    if-eqz v1, :cond_3

    .line 180
    .line 181
    :try_start_d
    invoke-virtual {v1}, LLb/m0;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 182
    .line 183
    .line 184
    goto :goto_3

    .line 185
    :catchall_4
    move-exception v1

    .line 186
    :try_start_e
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    :cond_3
    :goto_3
    throw v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 190
    :goto_4
    :try_start_f
    throw v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    .line 191
    :catchall_5
    move-exception v1

    .line 192
    if-eqz p1, :cond_4

    .line 193
    .line 194
    :try_start_10
    invoke-virtual {p1}, LLb/m0;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    .line 195
    .line 196
    .line 197
    goto :goto_5

    .line 198
    :catchall_6
    move-exception p1

    .line 199
    :try_start_11
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 200
    .line 201
    .line 202
    :cond_4
    :goto_5
    throw v1
    :try_end_11
    .catch Ldb/e; {:try_start_11 .. :try_end_11} :catch_1

    .line 203
    :goto_6
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    throw p1

    .line 208
    :cond_5
    new-instance p1, LLb/O;

    .line 209
    .line 210
    const-string v0, "Invalid target resource"

    .line 211
    .line 212
    invoke-direct {p1, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p1
.end method

.method public r2()J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    :try_start_1
    invoke-virtual {p0}, LLb/P;->getType()I

    .line 6
    .line 7
    .line 8
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    if-eq v1, v2, :cond_2

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    :try_start_2
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_2
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    goto :goto_3

    .line 25
    :cond_1
    :goto_0
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    return-wide v0

    .line 28
    :cond_2
    :goto_1
    :try_start_3
    invoke-virtual {p0, v0}, LLb/P;->m(LLb/m0;)Llb/a;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v1}, Llb/a;->b()J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    iput-wide v2, p0, LLb/P;->f:J

    .line 37
    .line 38
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-interface {v4}, Ldb/d;->b()Ldb/i;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-interface {v4}, Ldb/i;->I()J

    .line 51
    .line 52
    .line 53
    move-result-wide v4

    .line 54
    add-long/2addr v2, v4

    .line 55
    iput-wide v2, p0, LLb/P;->g:J

    .line 56
    .line 57
    invoke-interface {v1}, Llb/a;->a()J

    .line 58
    .line 59
    .line 60
    move-result-wide v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    :try_start_4
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_4
    .catch Ldb/e; {:try_start_4 .. :try_end_4} :catch_0

    .line 64
    .line 65
    .line 66
    :cond_3
    return-wide v1

    .line 67
    :catchall_0
    move-exception v1

    .line 68
    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 69
    :catchall_1
    move-exception v2

    .line 70
    if-eqz v0, :cond_4

    .line 71
    .line 72
    :try_start_6
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :catchall_2
    move-exception v0

    .line 77
    :try_start_7
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    :cond_4
    :goto_2
    throw v2
    :try_end_7
    .catch Ldb/e; {:try_start_7 .. :try_end_7} :catch_0

    .line 81
    :goto_3
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    throw v0
.end method

.method public resolve(Ljava/lang/String;)Ldb/F;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, LLb/P;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, LLb/P;-><init>(Ldb/F;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :catch_1
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p1, LLb/O;

    .line 20
    .line 21
    const-string v0, "Name must not be empty"

    .line 22
    .line 23
    invoke-direct {p1, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1
    :try_end_0
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    :goto_0
    new-instance v0, LLb/O;

    .line 28
    .line 29
    const-string v1, "Failed to resolve child element"

    .line 30
    .line 31
    invoke-direct {v0, v1, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final s2([Lnb/a;Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->f()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz p2, :cond_2

    .line 9
    .line 10
    array-length p2, p1

    .line 11
    new-array v7, p2, [LLb/C;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    array-length v3, p1

    .line 15
    if-ge v2, v3, :cond_0

    .line 16
    .line 17
    aget-object v3, p1, v2

    .line 18
    .line 19
    invoke-virtual {v3}, Lnb/a;->m()LLb/C;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    aput-object v3, v7, v2

    .line 24
    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    :goto_1
    if-ge p1, p2, :cond_3

    .line 30
    .line 31
    sub-int v1, p2, p1

    .line 32
    .line 33
    const/16 v2, 0x40

    .line 34
    .line 35
    if-le v1, v2, :cond_1

    .line 36
    .line 37
    const/16 v6, 0x40

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    move v6, v1

    .line 41
    :goto_2
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v1}, Ldb/d;->l()Ldb/z;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    move-object v3, v0

    .line 54
    move-object v4, v7

    .line 55
    move v5, p1

    .line 56
    invoke-interface/range {v1 .. v6}, Ldb/z;->a(Ldb/d;Ljava/lang/String;[Ldb/y;II)V

    .line 57
    .line 58
    .line 59
    add-int/lit8 p1, p1, 0x40

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    :goto_3
    array-length p2, p1

    .line 63
    if-ge v1, p2, :cond_3

    .line 64
    .line 65
    aget-object p2, p1, v1

    .line 66
    .line 67
    invoke-virtual {p2}, Lnb/a;->m()LLb/C;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {p2, v0, v2}, LLb/C;->u(Ljava/lang/String;Ldb/d;)V

    .line 76
    .line 77
    .line 78
    add-int/lit8 v1, v1, 0x1

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    return-void
.end method

.method public t0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final t2(LLb/m0;Ljava/lang/Class;B)Lob/k;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lob/k;",
            ">(",
            "LLb/m0;",
            "Ljava/lang/Class<",
            "TT;>;B)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/m0;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v7, Lxb/c;

    .line 9
    .line 10
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-direct {v7, v0}, Lxb/c;-><init>(Ldb/i;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v7, p3}, Lxb/c;->h1(B)V

    .line 18
    .line 19
    .line 20
    const/4 v6, 0x3

    .line 21
    new-array v8, v1, [Lvb/c;

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    const/16 v5, 0x80

    .line 25
    .line 26
    move-object v2, p0

    .line 27
    move-object v3, p1

    .line 28
    invoke-virtual/range {v2 .. v8}, LLb/P;->T2(LLb/m0;IIILvb/c;[Lvb/c;)Lvb/d;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lxb/d;

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Lxb/d;->h1(Ljava/lang/Class;)Ldb/k;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lob/k;

    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_0
    new-instance v0, Lub/g;

    .line 42
    .line 43
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-direct {v0, v2, p3}, Lub/g;-><init>(Ldb/i;I)V

    .line 48
    .line 49
    .line 50
    new-instance v2, Lub/f;

    .line 51
    .line 52
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-direct {v2, v3, p3}, Lub/f;-><init>(Ldb/i;I)V

    .line 57
    .line 58
    .line 59
    new-array p3, v1, [LLb/B;

    .line 60
    .line 61
    invoke-virtual {p1, v2, v0, p3}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p2}, Lub/g;->t1(Ljava/lang/Class;)Lob/k;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public u()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/P;->j:LLb/k0;

    .line 2
    .line 3
    iget-object v1, p0, LLb/P;->k:LLb/d0;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LLb/k0;->k(LLb/d0;)Ldb/G;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ldb/G;->l()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LLb/P;->e0()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const/16 v0, 0x2f

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :goto_0
    return-object v0

    .line 42
    :goto_1
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    throw v0
.end method

.method public u0(I)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    and-int/lit16 v2, p1, 0x30a7

    .line 10
    .line 11
    const-wide/16 v5, 0x0

    .line 12
    .line 13
    const-wide/16 v7, 0x0

    .line 14
    .line 15
    const-wide/16 v3, 0x0

    .line 16
    .line 17
    move-object v1, p0

    .line 18
    :try_start_0
    invoke-virtual/range {v1 .. v8}, LLb/P;->H2(IJJJ)V
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catch_0
    move-exception p1

    .line 23
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    throw p1

    .line 28
    :catch_1
    move-exception p1

    .line 29
    invoke-virtual {p1}, LLb/O;->c()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const v1, -0x3fffff45    # -2.0000446f

    .line 34
    .line 35
    .line 36
    if-eq v0, v1, :cond_0

    .line 37
    .line 38
    throw p1

    .line 39
    :cond_0
    new-instance p1, LLb/q0;

    .line 40
    .line 41
    const-string v0, "Attribute not supported by server"

    .line 42
    .line 43
    invoke-direct {p1, v0}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :cond_1
    new-instance p1, LLb/O;

    .line 48
    .line 49
    const-string v0, "Invalid operation for workgroups, servers, or shares"

    .line 50
    .line 51
    invoke-direct {p1, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public u1()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->k()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 15
    .line 16
    .line 17
    move-result-object v0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    :try_start_1
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, LLb/P;->k:LLb/d0;

    .line 22
    .line 23
    invoke-virtual {v2}, LLb/d0;->k()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    sget-object v3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 28
    .line 29
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    sget-object v3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 36
    .line 37
    new-instance v4, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v5, "mkdir: "

    .line 43
    .line 44
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception v1

    .line 59
    goto :goto_2

    .line 60
    :cond_0
    :goto_0
    invoke-virtual {v0}, LLb/m0;->o()Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    const/4 v4, 0x0

    .line 65
    if-eqz v3, :cond_1

    .line 66
    .line 67
    new-instance v3, Lwb/e;

    .line 68
    .line 69
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-direct {v3, v5, v2}, Lwb/e;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const/4 v5, 0x2

    .line 77
    invoke-virtual {v3, v5}, Lwb/e;->f1(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v1}, Lwb/e;->g1(I)V

    .line 81
    .line 82
    .line 83
    new-instance v1, Lwb/c;

    .line 84
    .line 85
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-direct {v1, v5, v2}, Lwb/c;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v1}, Lvb/b;->p0(Lvb/b;)Z

    .line 93
    .line 94
    .line 95
    new-array v1, v4, [LLb/B;

    .line 96
    .line 97
    invoke-virtual {v0, v3, v1}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    new-instance v1, Lqb/e;

    .line 102
    .line 103
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-direct {v1, v3, v2}, Lqb/e;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    new-instance v2, Lqb/c;

    .line 111
    .line 112
    invoke-virtual {v0}, LLb/m0;->b()Ldb/i;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-direct {v2, v3}, Lqb/c;-><init>(Ldb/i;)V

    .line 117
    .line 118
    .line 119
    new-array v3, v4, [LLb/B;

    .line 120
    .line 121
    invoke-virtual {v0, v1, v2, v3}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 122
    .line 123
    .line 124
    :goto_1
    const-wide/16 v1, 0x0

    .line 125
    .line 126
    iput-wide v1, p0, LLb/P;->g:J

    .line 127
    .line 128
    iput-wide v1, p0, LLb/P;->e:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 129
    .line 130
    :try_start_2
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_2
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_0

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :catch_0
    move-exception v0

    .line 135
    goto :goto_4

    .line 136
    :goto_2
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 137
    :catchall_1
    move-exception v2

    .line 138
    if-eqz v0, :cond_2

    .line 139
    .line 140
    :try_start_4
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 141
    .line 142
    .line 143
    goto :goto_3

    .line 144
    :catchall_2
    move-exception v0

    .line 145
    :try_start_5
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    :cond_2
    :goto_3
    throw v2
    :try_end_5
    .catch Ldb/e; {:try_start_5 .. :try_end_5} :catch_0

    .line 149
    :goto_4
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    throw v0

    .line 154
    :cond_3
    new-instance v0, LLb/O;

    .line 155
    .line 156
    const-string v1, "Invalid operation for workgroups, servers, or shares"

    .line 157
    .line 158
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    throw v0
.end method

.method public u2(JJJ)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    move-object v1, p0

    .line 11
    move-wide v3, p1

    .line 12
    move-wide v5, p3

    .line 13
    move-wide v7, p5

    .line 14
    :try_start_0
    invoke-virtual/range {v1 .. v8}, LLb/P;->H2(IJJJ)V
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception p1

    .line 19
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    throw p1

    .line 24
    :cond_0
    new-instance p1, LLb/O;

    .line 25
    .line 26
    const-string p2, "Invalid operation for workgroups, servers, or shares"

    .line 27
    .line 28
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1
.end method

.method public v1(J)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    const-wide/16 v5, 0x0

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-wide v7, p1

    .line 16
    :try_start_0
    invoke-virtual/range {v1 .. v8}, LLb/P;->H2(IJJJ)V
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception p1

    .line 21
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    throw p1

    .line 26
    :cond_0
    new-instance p1, LLb/O;

    .line 27
    .line 28
    const-string p2, "Invalid operation for workgroups, servers, or shares"

    .line 29
    .line 30
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1
.end method

.method public v2(LLb/m0;Ljava/lang/String;I)Llb/j;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LLb/P;->r:Lorg/slf4j/Logger;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "queryPath: "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p1}, LLb/m0;->o()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/4 v1, 0x0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    new-array v8, v1, [Lvb/c;

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    const/16 v5, 0x80

    .line 43
    .line 44
    const/4 v6, 0x3

    .line 45
    move-object v2, p0

    .line 46
    move-object v3, p1

    .line 47
    invoke-virtual/range {v2 .. v8}, LLb/P;->T2(LLb/m0;IIILvb/c;[Lvb/c;)Lvb/d;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Llb/j;

    .line 52
    .line 53
    return-object p1

    .line 54
    :cond_1
    const/16 v0, 0x10

    .line 55
    .line 56
    invoke-virtual {p1, v0}, LLb/m0;->r(I)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    const/4 v2, 0x1

    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    new-instance v0, Lub/i;

    .line 64
    .line 65
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-direct {v0, v3, p3}, Lub/i;-><init>(Ldb/i;I)V

    .line 70
    .line 71
    .line 72
    new-instance v3, Lub/h;

    .line 73
    .line 74
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-direct {v3, v4, p2, p3}, Lub/h;-><init>(Ldb/i;Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    new-array p2, v1, [LLb/B;

    .line 82
    .line 83
    invoke-virtual {p1, v3, v0, p2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    check-cast p2, Lub/i;

    .line 88
    .line 89
    sget-object p3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 90
    .line 91
    invoke-interface {p3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 92
    .line 93
    .line 94
    move-result p3

    .line 95
    if-eqz p3, :cond_2

    .line 96
    .line 97
    sget-object p3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 98
    .line 99
    new-instance v0, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    const-string v1, "Path information "

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-interface {p3, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    :cond_2
    const-class p3, Lob/a;

    .line 120
    .line 121
    invoke-virtual {p2, p3}, Lub/i;->t1(Ljava/lang/Class;)Lob/g;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    check-cast p2, Lob/a;

    .line 126
    .line 127
    iput-boolean v2, p0, LLb/P;->h:Z

    .line 128
    .line 129
    instance-of p3, p2, Lob/b;

    .line 130
    .line 131
    if-eqz p3, :cond_3

    .line 132
    .line 133
    invoke-interface {p2}, Llb/j;->getAttributes()I

    .line 134
    .line 135
    .line 136
    move-result p3

    .line 137
    and-int/lit16 p3, p3, 0x7fff

    .line 138
    .line 139
    iput p3, p0, LLb/P;->d:I

    .line 140
    .line 141
    invoke-interface {p2}, Llb/j;->f()J

    .line 142
    .line 143
    .line 144
    move-result-wide v0

    .line 145
    iput-wide v0, p0, LLb/P;->a:J

    .line 146
    .line 147
    invoke-interface {p2}, Llb/j;->i()J

    .line 148
    .line 149
    .line 150
    move-result-wide v0

    .line 151
    iput-wide v0, p0, LLb/P;->b:J

    .line 152
    .line 153
    invoke-interface {p2}, Llb/j;->v()J

    .line 154
    .line 155
    .line 156
    move-result-wide v0

    .line 157
    iput-wide v0, p0, LLb/P;->c:J

    .line 158
    .line 159
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 160
    .line 161
    .line 162
    move-result-wide v0

    .line 163
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-interface {p1}, Ldb/i;->I()J

    .line 168
    .line 169
    .line 170
    move-result-wide v2

    .line 171
    add-long/2addr v0, v2

    .line 172
    iput-wide v0, p0, LLb/P;->e:J

    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_3
    instance-of p3, p2, Lob/j;

    .line 176
    .line 177
    if-eqz p3, :cond_4

    .line 178
    .line 179
    invoke-interface {p2}, Llb/j;->getSize()J

    .line 180
    .line 181
    .line 182
    move-result-wide v0

    .line 183
    iput-wide v0, p0, LLb/P;->f:J

    .line 184
    .line 185
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 186
    .line 187
    .line 188
    move-result-wide v0

    .line 189
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-interface {p1}, Ldb/i;->I()J

    .line 194
    .line 195
    .line 196
    move-result-wide v2

    .line 197
    add-long/2addr v0, v2

    .line 198
    iput-wide v0, p0, LLb/P;->g:J

    .line 199
    .line 200
    :cond_4
    :goto_0
    return-object p2

    .line 201
    :cond_5
    new-instance p3, Lqb/r;

    .line 202
    .line 203
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {p1}, LLb/m0;->a1()J

    .line 208
    .line 209
    .line 210
    move-result-wide v3

    .line 211
    invoke-direct {p3, v0, v3, v4}, Lqb/r;-><init>(Ldb/i;J)V

    .line 212
    .line 213
    .line 214
    new-instance v0, Lqb/q;

    .line 215
    .line 216
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-direct {v0, v3, p2}, Lqb/q;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    new-array p2, v1, [LLb/B;

    .line 224
    .line 225
    invoke-virtual {p1, v0, p3, p2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    check-cast p2, Lqb/r;

    .line 230
    .line 231
    sget-object p3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 232
    .line 233
    invoke-interface {p3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 234
    .line 235
    .line 236
    move-result p3

    .line 237
    if-eqz p3, :cond_6

    .line 238
    .line 239
    sget-object p3, LLb/P;->r:Lorg/slf4j/Logger;

    .line 240
    .line 241
    new-instance v0, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 244
    .line 245
    .line 246
    const-string v1, "Legacy path information "

    .line 247
    .line 248
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-interface {p3, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    :cond_6
    iput-boolean v2, p0, LLb/P;->h:Z

    .line 262
    .line 263
    invoke-virtual {p2}, Lqb/r;->getAttributes()I

    .line 264
    .line 265
    .line 266
    move-result p3

    .line 267
    and-int/lit16 p3, p3, 0x7fff

    .line 268
    .line 269
    iput p3, p0, LLb/P;->d:I

    .line 270
    .line 271
    invoke-virtual {p2}, Lqb/r;->i()J

    .line 272
    .line 273
    .line 274
    move-result-wide v0

    .line 275
    iput-wide v0, p0, LLb/P;->b:J

    .line 276
    .line 277
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 278
    .line 279
    .line 280
    move-result-wide v0

    .line 281
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 282
    .line 283
    .line 284
    move-result-object p3

    .line 285
    invoke-interface {p3}, Ldb/i;->I()J

    .line 286
    .line 287
    .line 288
    move-result-wide v2

    .line 289
    add-long/2addr v0, v2

    .line 290
    iput-wide v0, p0, LLb/P;->e:J

    .line 291
    .line 292
    invoke-virtual {p2}, Lqb/r;->getSize()J

    .line 293
    .line 294
    .line 295
    move-result-wide v0

    .line 296
    iput-wide v0, p0, LLb/P;->f:J

    .line 297
    .line 298
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 299
    .line 300
    .line 301
    move-result-wide v0

    .line 302
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    invoke-interface {p1}, Ldb/i;->I()J

    .line 307
    .line 308
    .line 309
    move-result-wide v2

    .line 310
    add-long/2addr v0, v2

    .line 311
    iput-wide v0, p0, LLb/P;->g:J

    .line 312
    .line 313
    return-object p2
.end method

.method public w()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/d0;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 10
    .line 11
    .line 12
    iget-wide v0, p0, LLb/P;->c:J

    .line 13
    .line 14
    return-wide v0

    .line 15
    :cond_0
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    return-wide v0
.end method

.method public x2(LLb/m0;I)Lnb/b;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/m0;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance v7, Lxb/c;

    .line 9
    .line 10
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-direct {v7, v0}, Lxb/c;-><init>(Ldb/i;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    invoke-virtual {v7, v0}, Lxb/c;->i1(B)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v7, p2}, Lxb/c;->f1(I)V

    .line 22
    .line 23
    .line 24
    const/4 v6, 0x3

    .line 25
    new-array v8, v1, [Lvb/c;

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    const v5, 0x20080

    .line 29
    .line 30
    .line 31
    move-object v2, p0

    .line 32
    move-object v3, p1

    .line 33
    invoke-virtual/range {v2 .. v8}, LLb/P;->T2(LLb/m0;IIILvb/c;[Lvb/c;)Lvb/d;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lxb/d;

    .line 38
    .line 39
    const-class p2, Lnb/b;

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Lxb/d;->h1(Ljava/lang/Class;)Ldb/k;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lnb/b;

    .line 46
    .line 47
    return-object p1

    .line 48
    :cond_0
    const/16 v0, 0x10

    .line 49
    .line 50
    invoke-virtual {p1, v0}, LLb/m0;->r(I)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    new-instance v0, Ltb/e;

    .line 57
    .line 58
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-direct {v0, v2}, Ltb/e;-><init>(Ldb/i;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, LLb/P;->e0()Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    const/4 v4, 0x1

    .line 74
    const/high16 v5, 0x20000

    .line 75
    .line 76
    const/4 v6, 0x7

    .line 77
    const/4 v7, 0x0

    .line 78
    move-object v3, p0

    .line 79
    invoke-virtual/range {v3 .. v8}, LLb/P;->j2(IIIII)LLb/S;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    :try_start_0
    new-instance v3, Ltb/d;

    .line 84
    .line 85
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-interface {v4}, Ldb/d;->b()Ldb/i;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    invoke-virtual {v2}, LLb/S;->f()I

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    invoke-direct {v3, v4, v5, p2}, Ltb/d;-><init>(Ldb/i;II)V

    .line 98
    .line 99
    .line 100
    const/4 p2, 0x1

    .line 101
    new-array p2, p2, [LLb/B;

    .line 102
    .line 103
    sget-object v4, LLb/B;->c:LLb/B;

    .line 104
    .line 105
    aput-object v4, p2, v1

    .line 106
    .line 107
    invoke-virtual {p1, v3, v0, p2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Ltb/e;

    .line 112
    .line 113
    invoke-virtual {p1}, Ltb/e;->r1()Lnb/b;

    .line 114
    .line 115
    .line 116
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    invoke-virtual {v2}, LLb/S;->close()V

    .line 118
    .line 119
    .line 120
    return-object p1

    .line 121
    :catchall_0
    move-exception p1

    .line 122
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 123
    :catchall_1
    move-exception p2

    .line 124
    if-eqz v2, :cond_1

    .line 125
    .line 126
    :try_start_2
    invoke-virtual {v2}, LLb/S;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 127
    .line 128
    .line 129
    goto :goto_0

    .line 130
    :catchall_2
    move-exception v0

    .line 131
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    :cond_1
    :goto_0
    throw p2

    .line 135
    :cond_2
    new-instance p1, LLb/q0;

    .line 136
    .line 137
    const-string p2, "Not supported without CAP_NT_SMBS/SMB2"

    .line 138
    .line 139
    invoke-direct {p1, p2}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw p1
.end method

.method public y0(Z)[Lnb/a;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->k()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    iget-object v1, p0, LLb/P;->k:LLb/d0;

    .line 6
    .line 7
    invoke-virtual {v1}, LLb/d0;->f()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Lhb/p;

    .line 12
    .line 13
    invoke-interface {v0}, Ldb/L;->y2()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-direct {v2, v1, v3}, Lhb/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance v3, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v4, "ncacn_np:"

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, "[\\PIPE\\srvsvc]"

    .line 34
    .line 35
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p0}, LLb/P;->getContext()Ldb/d;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-static {v1, v3}, Lgb/f;->k(Ljava/lang/String;Ldb/d;)Lgb/f;

    .line 47
    .line 48
    .line 49
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 50
    :try_start_1
    invoke-virtual {v1, v2}, Lgb/f;->a0(Lgb/g;)V

    .line 51
    .line 52
    .line 53
    iget v3, v2, Lhb/w$e;->g:I

    .line 54
    .line 55
    if-nez v3, :cond_1

    .line 56
    .line 57
    invoke-virtual {v2}, Lhb/p;->d0()[Lnb/a;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    invoke-virtual {p0, v2, p1}, LLb/P;->s2([Lnb/a;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catchall_0
    move-exception p1

    .line 68
    goto :goto_1

    .line 69
    :cond_0
    :goto_0
    :try_start_2
    invoke-virtual {v1}, Lgb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 70
    .line 71
    .line 72
    invoke-interface {v0}, Ldb/L;->close()V

    .line 73
    .line 74
    .line 75
    return-object v2

    .line 76
    :catchall_1
    move-exception p1

    .line 77
    goto :goto_3

    .line 78
    :cond_1
    :try_start_3
    new-instance p1, LLb/O;

    .line 79
    .line 80
    iget v2, v2, Lhb/w$e;->g:I

    .line 81
    .line 82
    const/4 v3, 0x1

    .line 83
    invoke-direct {p1, v2, v3}, LLb/O;-><init>(IZ)V

    .line 84
    .line 85
    .line 86
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 87
    :goto_1
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 88
    :catchall_2
    move-exception v2

    .line 89
    if-eqz v1, :cond_2

    .line 90
    .line 91
    :try_start_5
    invoke-virtual {v1}, Lgb/f;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :catchall_3
    move-exception v1

    .line 96
    :try_start_6
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    :goto_2
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 100
    :goto_3
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 101
    :catchall_4
    move-exception v1

    .line 102
    if-eqz v0, :cond_3

    .line 103
    .line 104
    :try_start_8
    invoke-interface {v0}, Ldb/L;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 105
    .line 106
    .line 107
    goto :goto_4

    .line 108
    :catchall_5
    move-exception v0

    .line 109
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    :goto_4
    throw v1
.end method

.method public y1(Ljava/lang/String;)[LLb/P;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, p1, v0, v1, v1}, LLb/N;->h(LLb/P;Ljava/lang/String;ILLb/V;LLb/Q;)[LLb/P;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public z1()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/P;->getType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    invoke-virtual {p0}, LLb/P;->exists()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget v0, p0, LLb/P;->d:I

    .line 18
    .line 19
    and-int/2addr v0, v2

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v2, 0x0

    .line 24
    :goto_0
    return v2
.end method

.method public final z2(Ldb/F;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LLb/P;->k:LLb/d0;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/F;->X1()Ldb/G;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1, p2}, LLb/d0;->w(Ldb/G;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ldb/F;->X1()Ldb/G;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-interface {p2}, Ldb/G;->b()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    instance-of p2, p1, LLb/P;

    .line 21
    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    check-cast p1, LLb/P;

    .line 25
    .line 26
    iget-object p1, p1, LLb/P;->j:LLb/k0;

    .line 27
    .line 28
    invoke-static {p1}, LLb/k0;->h(LLb/k0;)LLb/k0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, LLb/P;->j:LLb/k0;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {p1}, Ldb/F;->getContext()Ldb/d;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, LLb/k0;->i(Ldb/d;)LLb/k0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, LLb/P;->j:LLb/k0;

    .line 44
    .line 45
    :goto_0
    return-void
.end method

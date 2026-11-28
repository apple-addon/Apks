.class public LXb/j0;
.super Ljava/net/URLConnection;
.source "SourceFile"

# interfaces
.implements LXb/h0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LXb/j0$a;
    }
.end annotation


# static fields
.field public static final C:I = 0x20

.field public static final C1:I = 0x1

.field public static final D:I = 0x40

.field public static final E:I = 0x0

.field public static final H:I = 0x1

.field public static final I:I = 0x2

.field public static final I1:I = 0x2

.field public static final K:I = 0x4

.field public static final L:I = 0x1

.field public static final M:I = 0x2

.field public static final O:I = 0x4

.field public static final Q:I = 0x8

.field public static final T:I = 0x10

.field public static final T1:I = 0x4

.field public static final V1:I = 0x8

.field public static final X:I = 0x20

.field public static final Y:I = 0x800

.field public static final Z:I = 0x80

.field public static final b1:I = 0x7fff

.field public static final b2:I = 0x10

.field public static final g1:I = 0x30a7

.field public static final g2:I = 0x20

.field public static final h1:I = 0x1388

.field public static final h2:I = 0x40

.field public static final k0:I = 0x100

.field public static final k1:I = 0x2e

.field public static final p1:I = 0x5c0

.field public static p2:LXb/e; = null

.field public static q1:LYb/f; = null

.field public static final v:I = 0x1

.field public static final w:I = 0x2

.field public static final x:I = 0x3

.field public static x1:J = 0x0L

.field public static final y:I = 0x4

.field public static y1:Z = false

.field public static final z:I = 0x10


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:J

.field public d:J

.field public e:I

.field public f:J

.field public g:J

.field public h:J

.field public i:Z

.field public j:I

.field public k:LXb/B;

.field public l:LXb/f;

.field public m:LXb/v;

.field public n:LXb/t0;

.field public o:Ljava/lang/String;

.field public p:I

.field public q:I

.field public r:Z

.field public s:I

.field public t:[LPb/b;

.field public u:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LXb/j0;->q1:LYb/f;

    .line 6
    .line 7
    :try_start_0
    const-string v0, "Pb.a"

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 15
    .line 16
    .line 17
    :goto_0
    const-string v0, "jcifs.smb.client.attrExpirationPeriod"

    .line 18
    .line 19
    const-wide/16 v1, 0x1388

    .line 20
    .line 21
    invoke-static {v0, v1, v2}, LPb/a;->h(Ljava/lang/String;J)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    sput-wide v0, LXb/j0;->x1:J

    .line 26
    .line 27
    const-string v0, "jcifs.smb.client.ignoreCopyToException"

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-static {v0, v1}, LPb/a;->b(Ljava/lang/String;Z)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    sput-boolean v0, LXb/j0;->y1:Z

    .line 35
    .line 36
    new-instance v0, LXb/e;

    .line 37
    .line 38
    invoke-direct {v0}, LXb/e;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, LXb/j0;->p2:LXb/e;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(LXb/j0;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, LXb/j0;->W()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "smb://"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    sget-object v1, LXb/j;->a:Ljava/net/URLStreamHandler;

    const/4 v2, 0x0

    invoke-direct {v0, v2, p2, v1}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/net/URL;

    iget-object v1, p1, Ljava/net/URLConnection;->url:Ljava/net/URL;

    sget-object v2, LXb/j;->a:Ljava/net/URLStreamHandler;

    invoke-direct {v0, v1, p2, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    :goto_0
    iget-object p1, p1, LXb/j0;->m:LXb/v;

    invoke-direct {p0, v0, p1}, LXb/j0;-><init>(Ljava/net/URL;LXb/v;)V

    return-void
.end method

.method public constructor <init>(LXb/j0;Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 12
    invoke-virtual {p1}, LXb/j0;->W()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "smb://"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    sget-object v1, LXb/j;->a:Ljava/net/URLStreamHandler;

    const/4 v2, 0x0

    invoke-direct {v0, v2, p2, v1}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/net/URL;

    iget-object v1, p1, Ljava/net/URLConnection;->url:Ljava/net/URL;

    sget-object v2, LXb/j;->a:Ljava/net/URLStreamHandler;

    invoke-direct {v0, v1, p2, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    :goto_0
    iget-object p1, p1, LXb/j0;->m:LXb/v;

    invoke-direct {p0, v0, p1}, LXb/j0;-><init>(Ljava/net/URL;LXb/v;)V

    and-int/lit8 p1, p3, -0x8

    if-nez p1, :cond_1

    .line 13
    iput p3, p0, LXb/j0;->j:I

    return-void

    .line 14
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Illegal shareAccess parameter"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(LXb/j0;Ljava/lang/String;IIJJJ)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 23
    invoke-virtual {p1}, LXb/j0;->W()Z

    move-result v0

    const-string v1, "/"

    if-eqz v0, :cond_0

    new-instance v0, Ljava/net/URL;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "smb://"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v2, LXb/j;->a:Ljava/net/URLStreamHandler;

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/net/URL;

    iget-object v2, p1, Ljava/net/URLConnection;->url:Ljava/net/URL;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    and-int/lit8 v4, p4, 0x10

    if-lez v4, :cond_1

    goto :goto_0

    :cond_1
    const-string v1, ""

    :goto_0
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v2, v1}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;)V

    :goto_1
    invoke-direct {p0, v0}, LXb/j0;-><init>(Ljava/net/URL;)V

    .line 24
    iget-object v0, p1, LXb/j0;->m:LXb/v;

    iput-object v0, p0, LXb/j0;->m:LXb/v;

    .line 25
    iget-object v0, p1, LXb/j0;->b:Ljava/lang/String;

    if-eqz v0, :cond_2

    .line 26
    iget-object v0, p1, LXb/j0;->n:LXb/t0;

    iput-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 27
    iget-object v0, p1, LXb/j0;->l:LXb/f;

    iput-object v0, p0, LXb/j0;->l:LXb/f;

    .line 28
    :cond_2
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x2f

    if-ne v2, v3, :cond_3

    const/4 v2, 0x0

    .line 30
    invoke-virtual {p2, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    .line 31
    :cond_3
    iget-object v0, p1, LXb/j0;->b:Ljava/lang/String;

    const-string v2, "\\"

    if-nez v0, :cond_4

    .line 32
    iput-object v2, p0, LXb/j0;->o:Ljava/lang/String;

    goto :goto_2

    .line 33
    :cond_4
    iget-object v0, p1, LXb/j0;->o:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/16 v2, 0x5c

    if-eqz v0, :cond_5

    .line 34
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LXb/j0;->o:Ljava/lang/String;

    goto :goto_2

    .line 35
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p1, p1, LXb/j0;->o:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LXb/j0;->o:Ljava/lang/String;

    .line 36
    :goto_2
    iput p3, p0, LXb/j0;->q:I

    .line 37
    iput p4, p0, LXb/j0;->e:I

    .line 38
    iput-wide p5, p0, LXb/j0;->c:J

    .line 39
    iput-wide p7, p0, LXb/j0;->d:J

    .line 40
    iput-wide p9, p0, LXb/j0;->g:J

    .line 41
    iput-boolean v1, p0, LXb/j0;->i:Z

    .line 42
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    sget-wide p3, LXb/j0;->x1:J

    add-long/2addr p1, p3

    iput-wide p1, p0, LXb/j0;->h:J

    iput-wide p1, p0, LXb/j0;->f:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/net/URL;

    const/4 v1, 0x0

    sget-object v2, LXb/j;->a:Ljava/net/URLStreamHandler;

    invoke-direct {v0, v1, p1, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {p0, v0}, LXb/j0;-><init>(Ljava/net/URL;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LXb/v;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 4
    new-instance v0, Ljava/net/URL;

    const/4 v1, 0x0

    sget-object v2, LXb/j;->a:Ljava/net/URLStreamHandler;

    invoke-direct {v0, v1, p1, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {p0, v0, p2}, LXb/j0;-><init>(Ljava/net/URL;LXb/v;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LXb/v;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 5
    new-instance v0, Ljava/net/URL;

    const/4 v1, 0x0

    sget-object v2, LXb/j;->a:Ljava/net/URLStreamHandler;

    invoke-direct {v0, v1, p1, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {p0, v0, p2}, LXb/j0;-><init>(Ljava/net/URL;LXb/v;)V

    and-int/lit8 p1, p3, -0x8

    if-nez p1, :cond_0

    .line 6
    iput p3, p0, LXb/j0;->j:I

    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Illegal shareAccess parameter"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 3
    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/net/URL;

    sget-object v2, LXb/j;->a:Ljava/net/URLStreamHandler;

    const/4 v3, 0x0

    invoke-direct {v1, v3, p1, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {v0, v1, p2, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {p0, v0}, LXb/j0;-><init>(Ljava/net/URL;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;LXb/v;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 8
    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/net/URL;

    sget-object v2, LXb/j;->a:Ljava/net/URLStreamHandler;

    const/4 v3, 0x0

    invoke-direct {v1, v3, p1, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {v0, v1, p2, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {p0, v0, p3}, LXb/j0;-><init>(Ljava/net/URL;LXb/v;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;LXb/v;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 9
    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/net/URL;

    sget-object v2, LXb/j;->a:Ljava/net/URLStreamHandler;

    const/4 v3, 0x0

    invoke-direct {v1, v3, p1, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {v0, v1, p2, v2}, Ljava/net/URL;-><init>(Ljava/net/URL;Ljava/lang/String;Ljava/net/URLStreamHandler;)V

    invoke-direct {p0, v0, p3}, LXb/j0;-><init>(Ljava/net/URL;LXb/v;)V

    and-int/lit8 p1, p4, -0x8

    if-nez p1, :cond_0

    .line 10
    iput p4, p0, LXb/j0;->j:I

    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Illegal shareAccess parameter"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/net/URL;)V
    .locals 2

    .line 15
    new-instance v0, LXb/v;

    invoke-virtual {p1}, Ljava/net/URL;->getUserInfo()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, LXb/v;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, LXb/j0;-><init>(Ljava/net/URL;LXb/v;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URL;LXb/v;)V
    .locals 1

    .line 16
    invoke-direct {p0, p1}, Ljava/net/URLConnection;-><init>(Ljava/net/URL;)V

    const/4 v0, 0x7

    .line 17
    iput v0, p0, LXb/j0;->j:I

    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, LXb/j0;->k:LXb/B;

    .line 19
    iput-object v0, p0, LXb/j0;->l:LXb/f;

    .line 20
    iput-object v0, p0, LXb/j0;->n:LXb/t0;

    if-nez p2, :cond_0

    .line 21
    new-instance p2, LXb/v;

    invoke-virtual {p1}, Ljava/net/URL;->getUserInfo()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, LXb/v;-><init>(Ljava/lang/String;)V

    :cond_0
    iput-object p2, p0, LXb/j0;->m:LXb/v;

    .line 22
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    return-void
.end method

.method public static o0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    array-length v3, p0

    .line 9
    if-ge v0, v3, :cond_3

    .line 10
    .line 11
    aget-char v3, p0, v0

    .line 12
    .line 13
    const/16 v4, 0x26

    .line 14
    .line 15
    if-ne v3, v4, :cond_1

    .line 16
    .line 17
    if-le v1, v2, :cond_0

    .line 18
    .line 19
    new-instance v3, Ljava/lang/String;

    .line 20
    .line 21
    sub-int v4, v1, v2

    .line 22
    .line 23
    invoke-direct {v3, p0, v2, v4}, Ljava/lang/String;-><init>([CII)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    new-instance p1, Ljava/lang/String;

    .line 35
    .line 36
    sub-int/2addr v0, v1

    .line 37
    invoke-direct {p1, p0, v1, v0}, Ljava/lang/String;-><init>([CII)V

    .line 38
    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_0
    add-int/lit8 v2, v0, 0x1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v4, 0x3d

    .line 45
    .line 46
    if-ne v3, v4, :cond_2

    .line 47
    .line 48
    move v1, v0

    .line 49
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    if-le v1, v2, :cond_4

    .line 53
    .line 54
    new-instance v0, Ljava/lang/String;

    .line 55
    .line 56
    sub-int v3, v1, v2

    .line 57
    .line 58
    invoke-direct {v0, p0, v2, v3}, Ljava/lang/String;-><init>([CII)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    new-instance p1, Ljava/lang/String;

    .line 70
    .line 71
    array-length v0, p0

    .line 72
    sub-int/2addr v0, v1

    .line 73
    invoke-direct {p1, p0, v1, v0}, Ljava/lang/String;-><init>([CII)V

    .line 74
    .line 75
    .line 76
    return-object p1

    .line 77
    :cond_4
    const/4 p0, 0x0

    .line 78
    return-object p0
.end method


# virtual methods
.method public A()J
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->N()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 9
    .line 10
    iget v0, p0, LXb/j0;->q:I

    .line 11
    .line 12
    if-ne v0, v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    return-wide v0

    .line 18
    :cond_1
    :goto_0
    const/16 v0, 0x3ef

    .line 19
    .line 20
    :try_start_0
    invoke-virtual {p0, v0}, LXb/j0;->n0(I)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    return-wide v0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    invoke-virtual {v0}, LXb/i0;->c()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const v3, -0x3fffffff    # -2.0000002f

    .line 31
    .line 32
    .line 33
    if-eq v1, v3, :cond_3

    .line 34
    .line 35
    const v3, -0x3ffffffd    # -2.0000007f

    .line 36
    .line 37
    .line 38
    if-ne v1, v3, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    throw v0

    .line 42
    :cond_3
    :goto_1
    invoke-virtual {p0, v2}, LXb/j0;->n0(I)J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    return-wide v0
.end method

.method public B()LPb/b;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LXb/j0;->u:I

    .line 3
    .line 4
    iget-object v1, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v2, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object v3, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/net/URL;->getQuery()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const/4 v4, 0x1

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    const-string v5, "server"

    .line 26
    .line 27
    invoke-static {v3, v5}, LXb/j0;->o0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-lez v6, :cond_0

    .line 38
    .line 39
    new-array v1, v4, [LPb/b;

    .line 40
    .line 41
    iput-object v1, p0, LXb/j0;->t:[LPb/b;

    .line 42
    .line 43
    invoke-static {v5}, LPb/b;->d(Ljava/lang/String;)LPb/b;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    aput-object v2, v1, v0

    .line 48
    .line 49
    invoke-virtual {p0}, LXb/j0;->D()LPb/b;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    return-object v0

    .line 54
    :cond_0
    const-string v5, "address"

    .line 55
    .line 56
    invoke-static {v3, v5}, LXb/j0;->o0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    if-eqz v3, :cond_1

    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-lez v5, :cond_1

    .line 67
    .line 68
    invoke-static {v3}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2}, Ljava/net/InetAddress;->getAddress()[B

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    new-array v3, v4, [LPb/b;

    .line 77
    .line 78
    iput-object v3, p0, LXb/j0;->t:[LPb/b;

    .line 79
    .line 80
    new-instance v4, LPb/b;

    .line 81
    .line 82
    invoke-static {v1, v2}, Ljava/net/InetAddress;->getByAddress(Ljava/lang/String;[B)Ljava/net/InetAddress;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-direct {v4, v1}, LPb/b;-><init>(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    aput-object v4, v3, v0

    .line 90
    .line 91
    invoke-virtual {p0}, LXb/j0;->D()LPb/b;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    return-object v0

    .line 96
    :cond_1
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-nez v3, :cond_3

    .line 101
    .line 102
    :try_start_0
    const-string v1, "\u0001\u0002__MSBROWSE__\u0002"

    .line 103
    .line 104
    const/4 v2, 0x0

    .line 105
    invoke-static {v1, v4, v2}, LVb/g;->o(Ljava/lang/String;ILjava/lang/String;)LVb/g;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    new-array v2, v4, [LPb/b;

    .line 110
    .line 111
    iput-object v2, p0, LXb/j0;->t:[LPb/b;

    .line 112
    .line 113
    invoke-virtual {v1}, LVb/g;->r()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-static {v1}, LPb/b;->d(Ljava/lang/String;)LPb/b;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    aput-object v1, v2, v0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :catch_0
    move-exception v0

    .line 125
    invoke-static {}, LXb/v;->q()V

    .line 126
    .line 127
    .line 128
    sget-object v1, LXb/v;->m:Ljava/lang/String;

    .line 129
    .line 130
    const-string v2, "?"

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_2

    .line 137
    .line 138
    sget-object v0, LXb/v;->m:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v0, v4}, LPb/b;->c(Ljava/lang/String;Z)[LPb/b;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    iput-object v0, p0, LXb/j0;->t:[LPb/b;

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_2
    throw v0

    .line 148
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    if-eqz v3, :cond_5

    .line 153
    .line 154
    const-string v3, "/"

    .line 155
    .line 156
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    if-eqz v2, :cond_4

    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_4
    invoke-static {v1, v0}, LPb/b;->c(Ljava/lang/String;Z)[LPb/b;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    iput-object v0, p0, LXb/j0;->t:[LPb/b;

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_5
    :goto_0
    invoke-static {v1, v4}, LPb/b;->c(Ljava/lang/String;Z)[LPb/b;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    iput-object v0, p0, LXb/j0;->t:[LPb/b;

    .line 175
    .line 176
    :goto_1
    invoke-virtual {p0}, LXb/j0;->D()LPb/b;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    return-object v0
.end method

.method public C()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LXb/j0;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/16 v1, 0x2f

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-le v0, v2, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, LXb/j0;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int/lit8 v0, v0, -0x2

    .line 22
    .line 23
    :goto_0
    iget-object v3, p0, LXb/j0;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v3, v0}, Ljava/lang/String;->charAt(I)C

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eq v3, v1, :cond_0

    .line 30
    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v1, p0, LXb/j0;->a:Ljava/lang/String;

    .line 35
    .line 36
    add-int/2addr v0, v2

    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0

    .line 42
    :cond_1
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    iget-object v2, p0, LXb/j0;->b:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    return-object v0

    .line 64
    :cond_2
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-lez v0, :cond_3

    .line 75
    .line 76
    new-instance v0, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    iget-object v2, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    return-object v0

    .line 98
    :cond_3
    const-string v0, "smb://"

    .line 99
    .line 100
    return-object v0
.end method

.method public D()LPb/b;
    .locals 3

    .line 1
    iget v0, p0, LXb/j0;->u:I

    .line 2
    .line 3
    iget-object v1, p0, LXb/j0;->t:[LPb/b;

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    if-ge v0, v2, :cond_0

    .line 7
    .line 8
    add-int/lit8 v2, v0, 0x1

    .line 9
    .line 10
    iput v2, p0, LXb/j0;->u:I

    .line 11
    .line 12
    aget-object v0, v1, v0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return-object v0
.end method

.method public E()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const-string v2, "smb://"

    .line 12
    .line 13
    if-lez v1, :cond_2

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuffer;

    .line 16
    .line 17
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LXb/j0;->a:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/16 v2, 0x2f

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-le v0, v3, :cond_0

    .line 36
    .line 37
    iget-object v0, p0, LXb/j0;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    :goto_0
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    add-int/lit8 v1, v1, -0x2

    .line 55
    .line 56
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eq v4, v2, :cond_1

    .line 61
    .line 62
    add-int/lit8 v1, v1, -0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    const/4 v2, 0x0

    .line 66
    add-int/2addr v1, v3

    .line 67
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    return-object v0

    .line 72
    :cond_2
    return-object v2
.end method

.method public F()Ljava/lang/String;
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

.method public G()Ljava/security/Principal;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/j0;->m:LXb/v;

    .line 2
    .line 3
    return-object v0
.end method

.method public H()[LXb/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LXb/j0;->I(Z)[LXb/a;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public I(Z)[LXb/a;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->S()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/high16 v2, 0x20000

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-virtual {p0, v1, v2, v3, v0}, LXb/j0;->k0(IIII)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    new-instance v1, LXb/q;

    .line 14
    .line 15
    const/4 v2, 0x4

    .line 16
    invoke-direct {v1, v0, v2}, LXb/q;-><init>(II)V

    .line 17
    .line 18
    .line 19
    new-instance v2, LXb/r;

    .line 20
    .line 21
    invoke-direct {v2}, LXb/r;-><init>()V

    .line 22
    .line 23
    .line 24
    const-wide/16 v3, 0x0

    .line 25
    .line 26
    :try_start_0
    invoke-virtual {p0, v1, v2}, LXb/j0;->s0(LXb/y;LXb/y;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, v3, v4}, LXb/j0;->e(IJ)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v2, LXb/r;->Va:LXb/x;

    .line 33
    .line 34
    iget-object v0, v0, LXb/x;->b:[LXb/a;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, LXb/j0;->m0([LXb/a;Z)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-object v0

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    invoke-virtual {p0, v0, v3, v4}, LXb/j0;->e(IJ)V

    .line 44
    .line 45
    .line 46
    throw p1
.end method

.method public J()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :cond_0
    return-object v0
.end method

.method public K()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/j0;->l:LXb/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, LXb/f;->e:Ljava/lang/String;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-virtual {p0}, LXb/j0;->J()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public L()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public M(Z)[LXb/a;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, LXb/j0;->r0(LXb/y;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LXb/j0;->K()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, LRb/n;

    .line 15
    .line 16
    iget-object v2, p0, LXb/j0;->n:LXb/t0;

    .line 17
    .line 18
    iget-object v2, v2, LXb/t0;->c:Ljava/lang/String;

    .line 19
    .line 20
    invoke-direct {v1, v0, v2}, LRb/n;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v3, "ncacn_np:"

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, "[\\PIPE\\srvsvc]"

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object v2, p0, LXb/j0;->m:LXb/v;

    .line 46
    .line 47
    invoke-static {v0, v2}, LQb/f;->e(Ljava/lang/String;LXb/v;)LQb/f;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v2, 0x1

    .line 52
    :try_start_0
    invoke-virtual {v0, v1}, LQb/f;->i(LQb/g;)V

    .line 53
    .line 54
    .line 55
    iget v3, v1, LRb/u$e;->p:I

    .line 56
    .line 57
    if-nez v3, :cond_2

    .line 58
    .line 59
    invoke-virtual {v1}, LRb/n;->l()[LXb/a;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_0

    .line 64
    .line 65
    invoke-virtual {p0, v1, p1}, LXb/j0;->m0([LXb/a;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catchall_0
    move-exception p1

    .line 70
    goto :goto_2

    .line 71
    :cond_0
    :goto_0
    :try_start_1
    invoke-virtual {v0}, LQb/f;->b()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catch_0
    move-exception p1

    .line 76
    sget v0, LYb/f;->b:I

    .line 77
    .line 78
    if-lt v0, v2, :cond_1

    .line 79
    .line 80
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 83
    .line 84
    .line 85
    :cond_1
    :goto_1
    return-object v1

    .line 86
    :cond_2
    :try_start_2
    new-instance p1, LXb/i0;

    .line 87
    .line 88
    iget v1, v1, LRb/u$e;->p:I

    .line 89
    .line 90
    invoke-direct {p1, v1, v2}, LXb/i0;-><init>(IZ)V

    .line 91
    .line 92
    .line 93
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 94
    :goto_2
    :try_start_3
    invoke-virtual {v0}, LQb/f;->b()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :catch_1
    move-exception v0

    .line 99
    sget v1, LYb/f;->b:I

    .line 100
    .line 101
    if-lt v1, v2, :cond_3

    .line 102
    .line 103
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 106
    .line 107
    .line 108
    :cond_3
    :goto_3
    throw p1
.end method

.method public N()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget v0, p0, LXb/j0;->q:I

    .line 2
    .line 3
    if-nez v0, :cond_9

    .line 4
    .line 5
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-le v0, v1, :cond_0

    .line 15
    .line 16
    iput v1, p0, LXb/j0;->q:I

    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v0, :cond_4

    .line 23
    .line 24
    invoke-virtual {p0}, LXb/j0;->g()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 28
    .line 29
    const-string v1, "IPC$"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    const/16 v0, 0x10

    .line 38
    .line 39
    iput v0, p0, LXb/j0;->q:I

    .line 40
    .line 41
    goto/16 :goto_1

    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 44
    .line 45
    iget-object v0, v0, LXb/t0;->d:Ljava/lang/String;

    .line 46
    .line 47
    const-string v1, "LPT1:"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    const/16 v0, 0x20

    .line 56
    .line 57
    iput v0, p0, LXb/j0;->q:I

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 61
    .line 62
    iget-object v0, v0, LXb/t0;->d:Ljava/lang/String;

    .line 63
    .line 64
    const-string v1, "COMM"

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    const/16 v0, 0x40

    .line 73
    .line 74
    iput v0, p0, LXb/j0;->q:I

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    const/16 v0, 0x8

    .line 78
    .line 79
    iput v0, p0, LXb/j0;->q:I

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const/4 v1, 0x2

    .line 89
    if-eqz v0, :cond_8

    .line 90
    .line 91
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-nez v0, :cond_5

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_5
    :try_start_0
    invoke-virtual {p0}, LXb/j0;->w()LPb/b;

    .line 105
    .line 106
    .line 107
    move-result-object v0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    invoke-virtual {v0}, LPb/b;->b()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    instance-of v2, v2, LVb/g;

    .line 113
    .line 114
    if-eqz v2, :cond_7

    .line 115
    .line 116
    invoke-virtual {v0}, LPb/b;->b()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, LVb/g;

    .line 121
    .line 122
    invoke-virtual {v0}, LVb/g;->x()I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    const/16 v2, 0x1d

    .line 127
    .line 128
    if-eq v0, v2, :cond_6

    .line 129
    .line 130
    const/16 v2, 0x1b

    .line 131
    .line 132
    if-ne v0, v2, :cond_7

    .line 133
    .line 134
    :cond_6
    iput v1, p0, LXb/j0;->q:I

    .line 135
    .line 136
    return v1

    .line 137
    :cond_7
    const/4 v0, 0x4

    .line 138
    iput v0, p0, LXb/j0;->q:I

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :catch_0
    move-exception v0

    .line 142
    new-instance v1, LXb/i0;

    .line 143
    .line 144
    iget-object v2, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 145
    .line 146
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-direct {v1, v2, v0}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    throw v1

    .line 154
    :cond_8
    :goto_0
    iput v1, p0, LXb/j0;->q:I

    .line 155
    .line 156
    :cond_9
    :goto_1
    iget v0, p0, LXb/j0;->q:I

    .line 157
    .line 158
    return v0
.end method

.method public O()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 5
    .line 6
    const-string v1, "\\\\"

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v1, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, LXb/j0;->a:Ljava/lang/String;

    .line 50
    .line 51
    const/16 v2, 0x2f

    .line 52
    .line 53
    const/16 v3, 0x5c

    .line 54
    .line 55
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    return-object v0
.end method

.method public P()Ljava/lang/String;
    .locals 14

    .line 1
    iget-object v0, p0, LXb/j0;->o:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_12

    .line 4
    .line 5
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    array-length v1, v0

    .line 16
    new-array v1, v1, [C

    .line 17
    .line 18
    array-length v2, v0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v6, 0x0

    .line 23
    :goto_0
    const/4 v7, 0x0

    .line 24
    const/16 v8, 0x2f

    .line 25
    .line 26
    const/4 v9, 0x1

    .line 27
    if-ge v4, v2, :cond_d

    .line 28
    .line 29
    if-eqz v6, :cond_b

    .line 30
    .line 31
    const/4 v7, 0x2

    .line 32
    if-eq v6, v9, :cond_0

    .line 33
    .line 34
    if-eq v6, v7, :cond_9

    .line 35
    .line 36
    goto :goto_4

    .line 37
    :cond_0
    aget-char v10, v0, v4

    .line 38
    .line 39
    if-ne v10, v8, :cond_1

    .line 40
    .line 41
    goto :goto_4

    .line 42
    :cond_1
    const/16 v11, 0x2e

    .line 43
    .line 44
    if-ne v10, v11, :cond_3

    .line 45
    .line 46
    add-int/lit8 v12, v4, 0x1

    .line 47
    .line 48
    if-ge v12, v2, :cond_2

    .line 49
    .line 50
    aget-char v13, v0, v12

    .line 51
    .line 52
    if-ne v13, v8, :cond_3

    .line 53
    .line 54
    :cond_2
    move v4, v12

    .line 55
    goto :goto_4

    .line 56
    :cond_3
    add-int/lit8 v12, v4, 0x1

    .line 57
    .line 58
    if-ge v12, v2, :cond_8

    .line 59
    .line 60
    if-ne v10, v11, :cond_8

    .line 61
    .line 62
    aget-char v10, v0, v12

    .line 63
    .line 64
    if-ne v10, v11, :cond_8

    .line 65
    .line 66
    add-int/lit8 v10, v4, 0x2

    .line 67
    .line 68
    if-ge v10, v2, :cond_4

    .line 69
    .line 70
    aget-char v11, v0, v10

    .line 71
    .line 72
    if-ne v11, v8, :cond_8

    .line 73
    .line 74
    :cond_4
    if-ne v5, v9, :cond_5

    .line 75
    .line 76
    :goto_1
    move v4, v10

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    :goto_2
    add-int/lit8 v4, v5, -0x1

    .line 79
    .line 80
    if-le v4, v9, :cond_7

    .line 81
    .line 82
    add-int/lit8 v5, v5, -0x2

    .line 83
    .line 84
    aget-char v5, v1, v5

    .line 85
    .line 86
    if-ne v5, v8, :cond_6

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    move v5, v4

    .line 90
    goto :goto_2

    .line 91
    :cond_7
    :goto_3
    move v5, v4

    .line 92
    goto :goto_1

    .line 93
    :cond_8
    const/4 v6, 0x2

    .line 94
    :cond_9
    aget-char v7, v0, v4

    .line 95
    .line 96
    if-ne v7, v8, :cond_a

    .line 97
    .line 98
    const/4 v6, 0x1

    .line 99
    :cond_a
    add-int/lit8 v8, v5, 0x1

    .line 100
    .line 101
    aput-char v7, v1, v5

    .line 102
    .line 103
    move v5, v8

    .line 104
    goto :goto_4

    .line 105
    :cond_b
    aget-char v6, v0, v4

    .line 106
    .line 107
    if-eq v6, v8, :cond_c

    .line 108
    .line 109
    return-object v7

    .line 110
    :cond_c
    add-int/lit8 v7, v5, 0x1

    .line 111
    .line 112
    aput-char v6, v1, v5

    .line 113
    .line 114
    move v5, v7

    .line 115
    const/4 v6, 0x1

    .line 116
    :goto_4
    add-int/2addr v4, v9

    .line 117
    goto :goto_0

    .line 118
    :cond_d
    new-instance v0, Ljava/lang/String;

    .line 119
    .line 120
    invoke-direct {v0, v1, v3, v5}, Ljava/lang/String;-><init>([CII)V

    .line 121
    .line 122
    .line 123
    iput-object v0, p0, LXb/j0;->a:Ljava/lang/String;

    .line 124
    .line 125
    const-string v2, "\\"

    .line 126
    .line 127
    if-le v5, v9, :cond_11

    .line 128
    .line 129
    add-int/lit8 v3, v5, -0x1

    .line 130
    .line 131
    invoke-virtual {v0, v8, v9}, Ljava/lang/String;->indexOf(II)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-gez v0, :cond_e

    .line 136
    .line 137
    iget-object v0, p0, LXb/j0;->a:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v0, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iput-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 144
    .line 145
    iput-object v2, p0, LXb/j0;->o:Ljava/lang/String;

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_e
    if-ne v0, v3, :cond_f

    .line 149
    .line 150
    iget-object v1, p0, LXb/j0;->a:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {v1, v9, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iput-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 157
    .line 158
    iput-object v2, p0, LXb/j0;->o:Ljava/lang/String;

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_f
    iget-object v2, p0, LXb/j0;->a:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v2, v9, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    iput-object v2, p0, LXb/j0;->b:Ljava/lang/String;

    .line 168
    .line 169
    iget-object v2, p0, LXb/j0;->a:Ljava/lang/String;

    .line 170
    .line 171
    aget-char v1, v1, v3

    .line 172
    .line 173
    if-ne v1, v8, :cond_10

    .line 174
    .line 175
    move v5, v3

    .line 176
    :cond_10
    invoke-virtual {v2, v0, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    iput-object v0, p0, LXb/j0;->o:Ljava/lang/String;

    .line 181
    .line 182
    const/16 v1, 0x5c

    .line 183
    .line 184
    invoke-virtual {v0, v8, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    iput-object v0, p0, LXb/j0;->o:Ljava/lang/String;

    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_11
    iput-object v7, p0, LXb/j0;->b:Ljava/lang/String;

    .line 192
    .line 193
    iput-object v2, p0, LXb/j0;->o:Ljava/lang/String;

    .line 194
    .line 195
    :cond_12
    :goto_5
    iget-object v0, p0, LXb/j0;->o:Ljava/lang/String;

    .line 196
    .line 197
    return-object v0
.end method

.method public Q()Z
    .locals 2

    .line 1
    iget v0, p0, LXb/j0;->u:I

    .line 2
    .line 3
    iget-object v1, p0, LXb/j0;->t:[LPb/b;

    .line 4
    .line 5
    array-length v1, v1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public R()Z
    .locals 2

    .line 1
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, LXb/t0;->a:I

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return v0
.end method

.method public S()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    return v2

    .line 21
    :cond_1
    iget v0, p0, LXb/j0;->e:I

    .line 22
    .line 23
    const/16 v3, 0x10

    .line 24
    .line 25
    and-int/2addr v0, v3

    .line 26
    if-ne v0, v3, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/4 v1, 0x0

    .line 30
    :goto_0
    return v1
.end method

.method public T()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 15
    .line 16
    .line 17
    iget v0, p0, LXb/j0;->e:I

    .line 18
    .line 19
    and-int/lit8 v0, v0, 0x10

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    :cond_1
    return v1
.end method

.method public U()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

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
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v0, v2, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 19
    .line 20
    const-string v3, "$"

    .line 21
    .line 22
    invoke-virtual {v0, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    return v2

    .line 29
    :cond_1
    return v1

    .line 30
    :cond_2
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 31
    .line 32
    .line 33
    iget v0, p0, LXb/j0;->e:I

    .line 34
    .line 35
    const/4 v3, 0x2

    .line 36
    and-int/2addr v0, v3

    .line 37
    if-ne v0, v3, :cond_3

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    :cond_3
    return v1
.end method

.method public V()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LXb/j0;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LXb/j0;->R()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget v0, p0, LXb/j0;->s:I

    .line 12
    .line 13
    iget-object v1, p0, LXb/j0;->n:LXb/t0;

    .line 14
    .line 15
    iget v1, v1, LXb/t0;->i:I

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return v0
.end method

.method public W()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    iget v0, p0, LXb/j0;->q:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    if-eq v0, v2, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p0}, LXb/j0;->w()LPb/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, LPb/b;->b()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    instance-of v3, v3, LVb/g;

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, LPb/b;->b()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, LVb/g;

    .line 44
    .line 45
    invoke-virtual {v0}, LVb/g;->x()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/16 v3, 0x1d

    .line 50
    .line 51
    if-eq v0, v3, :cond_1

    .line 52
    .line 53
    const/16 v3, 0x1b

    .line 54
    .line 55
    if-ne v0, v3, :cond_2

    .line 56
    .line 57
    :cond_1
    iput v2, p0, LXb/j0;->q:I

    .line 58
    .line 59
    return v1

    .line 60
    :cond_2
    const/4 v0, 0x4

    .line 61
    iput v0, p0, LXb/j0;->q:I

    .line 62
    .line 63
    :cond_3
    const/4 v0, 0x0

    .line 64
    return v0

    .line 65
    :cond_4
    :goto_0
    iput v2, p0, LXb/j0;->q:I

    .line 66
    .line 67
    return v1
.end method

.method public X()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 13
    .line 14
    .line 15
    iget-wide v0, p0, LXb/j0;->d:J

    .line 16
    .line 17
    return-wide v0

    .line 18
    :cond_0
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    return-wide v0
.end method

.method public Y()J
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LXb/j0;->h:J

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
    iget-wide v0, p0, LXb/j0;->g:J

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    invoke-virtual {p0}, LXb/j0;->N()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    new-instance v0, LXb/B0;

    .line 24
    .line 25
    invoke-direct {v0, v2}, LXb/B0;-><init>(I)V

    .line 26
    .line 27
    .line 28
    new-instance v1, LXb/A0;

    .line 29
    .line 30
    invoke-direct {v1, v2}, LXb/A0;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1, v0}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, v0, LXb/B0;->Wa:LXb/b;

    .line 37
    .line 38
    invoke-interface {v0}, LXb/b;->b()J

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    iput-wide v0, p0, LXb/j0;->g:J

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-le v0, v2, :cond_2

    .line 54
    .line 55
    iget v0, p0, LXb/j0;->q:I

    .line 56
    .line 57
    const/16 v1, 0x10

    .line 58
    .line 59
    if-eq v0, v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/16 v1, 0x102

    .line 66
    .line 67
    invoke-virtual {p0, v0, v1}, LXb/j0;->p0(Ljava/lang/String;I)LXb/k;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0}, LXb/k;->getSize()J

    .line 72
    .line 73
    .line 74
    move-result-wide v0

    .line 75
    iput-wide v0, p0, LXb/j0;->g:J

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    const-wide/16 v0, 0x0

    .line 79
    .line 80
    iput-wide v0, p0, LXb/j0;->g:J

    .line 81
    .line 82
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 83
    .line 84
    .line 85
    move-result-wide v0

    .line 86
    sget-wide v2, LXb/j0;->x1:J

    .line 87
    .line 88
    add-long/2addr v0, v2

    .line 89
    iput-wide v0, p0, LXb/j0;->h:J

    .line 90
    .line 91
    iget-wide v0, p0, LXb/j0;->g:J

    .line 92
    .line 93
    return-wide v0
.end method

.method public Z()[Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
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
    invoke-virtual {p0, v2, v0, v1, v1}, LXb/j0;->b0(Ljava/lang/String;ILXb/n0;LXb/k0;)[Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final a()LXb/B;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/j0;->k:LXb/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LXb/B;

    .line 6
    .line 7
    invoke-direct {v0}, LXb/B;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LXb/j0;->k:LXb/B;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LXb/j0;->k:LXb/B;

    .line 13
    .line 14
    return-object v0
.end method

.method public a0(LXb/n0;)[Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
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
    invoke-virtual {p0, v2, v0, p1, v1}, LXb/j0;->b0(Ljava/lang/String;ILXb/n0;LXb/k0;)[Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public b()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->N()I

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
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public b0(Ljava/lang/String;ILXb/n0;LXb/k0;)[Ljava/lang/String;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    new-instance v7, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, v7

    .line 9
    move-object v3, p1

    .line 10
    move v4, p2

    .line 11
    move-object v5, p3

    .line 12
    move-object v6, p4

    .line 13
    invoke-virtual/range {v0 .. v6}, LXb/j0;->p(Ljava/util/ArrayList;ZLjava/lang/String;ILXb/n0;LXb/k0;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    new-array p1, p1, [Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v7, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, [Ljava/lang/String;

    .line 27
    .line 28
    return-object p1
.end method

.method public c()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->N()I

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
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget v0, p0, LXb/j0;->e:I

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

.method public c0()[LXb/j0;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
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
    invoke-virtual {p0, v2, v0, v1, v1}, LXb/j0;->g0(Ljava/lang/String;ILXb/n0;LXb/k0;)[LXb/j0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public connect()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->R()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LXb/j0;->B()LPb/b;

    .line 12
    .line 13
    .line 14
    :cond_1
    :goto_0
    :try_start_0
    invoke-virtual {p0}, LXb/j0;->n()V
    :try_end_0
    .catch LXb/A; {:try_start_0 .. :try_end_0} :catch_1
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    move-exception v0

    .line 19
    invoke-virtual {p0}, LXb/j0;->D()LPb/b;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    sget v1, LYb/f;->b:I

    .line 26
    .line 27
    const/4 v2, 0x3

    .line 28
    if-lt v1, v2, :cond_1

    .line 29
    .line 30
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    throw v0

    .line 37
    :catch_1
    move-exception v0

    .line 38
    throw v0
.end method

.method public d()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, LXb/j0;->f(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d0(LXb/k0;)[LXb/j0;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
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
    invoke-virtual {p0, v2, v0, v1, p1}, LXb/j0;->g0(Ljava/lang/String;ILXb/n0;LXb/k0;)[LXb/j0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public e(IJ)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    sget v0, LYb/f;->b:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "close: "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    new-instance v0, LXb/C;

    .line 29
    .line 30
    invoke-direct {v0, p1, p2, p3}, LXb/C;-><init>(IJ)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, LXb/j0;->a()LXb/B;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, v0, p1}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public e0(LXb/n0;)[LXb/j0;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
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
    invoke-virtual {p0, v2, v0, p1, v1}, LXb/j0;->g0(Ljava/lang/String;ILXb/n0;LXb/k0;)[LXb/j0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, LXb/j0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, LXb/j0;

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
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p1, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p0, v0, v1}, LXb/j0;->l0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, LXb/j0;->P()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, LXb/j0;->a:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v1, p1, LXb/j0;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    :try_start_0
    invoke-virtual {p0}, LXb/j0;->w()LPb/b;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1}, LXb/j0;->w()LPb/b;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, LPb/b;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p1
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    goto :goto_0

    .line 58
    :catch_0
    invoke-virtual {p0}, LXb/j0;->J()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p1}, LXb/j0;->J()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    :goto_0
    return p1

    .line 71
    :cond_1
    const/4 p1, 0x0

    .line 72
    return p1
.end method

.method public f(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->V()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, LXb/j0;->p:I

    .line 9
    .line 10
    invoke-virtual {p0, v0, p1, p2}, LXb/j0;->e(IJ)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, LXb/j0;->r:Z

    .line 15
    .line 16
    return-void
.end method

.method public f0(Ljava/lang/String;)[LXb/j0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, v0, v1, v1}, LXb/j0;->g0(Ljava/lang/String;ILXb/n0;LXb/k0;)[LXb/j0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public g()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    const-string v0, "Failed to connect to server"

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, LXb/j0;->connect()V
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_2
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v1

    .line 8
    new-instance v2, LXb/i0;

    .line 9
    .line 10
    invoke-direct {v2, v0, v1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    throw v2

    .line 14
    :catch_1
    move-exception v0

    .line 15
    throw v0

    .line 16
    :catch_2
    move-exception v1

    .line 17
    new-instance v2, LXb/i0;

    .line 18
    .line 19
    invoke-direct {v2, v0, v1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    throw v2
.end method

.method public g0(Ljava/lang/String;ILXb/n0;LXb/k0;)[LXb/j0;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    new-instance v7, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, v7

    .line 9
    move-object v3, p1

    .line 10
    move v4, p2

    .line 11
    move-object v5, p3

    .line 12
    move-object v6, p4

    .line 13
    invoke-virtual/range {v0 .. v6}, LXb/j0;->p(Ljava/util/ArrayList;ZLjava/lang/String;ILXb/n0;LXb/k0;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    new-array p1, p1, [LXb/j0;

    .line 21
    .line 22
    invoke-virtual {v7, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, [LXb/j0;

    .line 27
    .line 28
    return-object p1
.end method

.method public getContentLength()I
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p0}, LXb/j0;->Y()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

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
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public getDate()J
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LXb/j0;->X()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-wide v0

    .line 6
    :catch_0
    const-wide/16 v0, 0x0

    .line 7
    .line 8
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
    new-instance v0, LXb/l0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LXb/l0;-><init>(LXb/j0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getLastModified()J
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LXb/j0;->X()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-wide v0

    .line 6
    :catch_0
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    return-wide v0
.end method

.method public getOutputStream()Ljava/io/OutputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LXb/m0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LXb/m0;-><init>(LXb/j0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public h(LXb/j0;)V
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p1, LXb/j0;->b:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    new-instance v6, LXb/T;

    .line 10
    .line 11
    invoke-direct {v6}, LXb/T;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v7, LXb/U;

    .line 15
    .line 16
    invoke-direct {v7}, LXb/U;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LXb/j0;->g()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, LXb/j0;->g()V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p0, v0}, LXb/j0;->r0(LXb/y;)V

    .line 27
    .line 28
    .line 29
    :try_start_0
    invoke-virtual {p0}, LXb/j0;->w()LPb/b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1}, LXb/j0;->w()LPb/b;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, LPb/b;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object v8, p0, LXb/j0;->a:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v11, p1, LXb/j0;->a:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iget-object v1, p1, LXb/j0;->a:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 58
    .line 59
    .line 60
    move-result v13

    .line 61
    const/4 v9, 0x1

    .line 62
    const/4 v10, 0x0

    .line 63
    const/4 v12, 0x0

    .line 64
    invoke-virtual/range {v8 .. v13}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_0

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    new-instance v0, LXb/i0;

    .line 72
    .line 73
    const-string v1, "Source and destination paths overlap."

    .line 74
    .line 75
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    :catch_0
    nop

    .line 80
    :cond_1
    :goto_0
    new-instance v8, LXb/j0$a;

    .line 81
    .line 82
    invoke-direct {v8, p0}, LXb/j0$a;-><init>(LXb/j0;)V

    .line 83
    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    invoke-virtual {v8, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v8}, Ljava/lang/Thread;->start()V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 93
    .line 94
    iget-object v0, v0, LXb/t0;->f:LXb/q0;

    .line 95
    .line 96
    iget-object v0, v0, LXb/q0;->h:LXb/s0;

    .line 97
    .line 98
    iget-object v1, p1, LXb/j0;->n:LXb/t0;

    .line 99
    .line 100
    iget-object v1, v1, LXb/t0;->f:LXb/q0;

    .line 101
    .line 102
    iget-object v1, v1, LXb/q0;->h:LXb/s0;

    .line 103
    .line 104
    iget v2, v0, LXb/s0;->y:I

    .line 105
    .line 106
    iget v3, v1, LXb/s0;->y:I

    .line 107
    .line 108
    if-ge v2, v3, :cond_2

    .line 109
    .line 110
    iput v2, v1, LXb/s0;->y:I

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_2
    iput v3, v0, LXb/s0;->y:I

    .line 114
    .line 115
    :goto_1
    iget v1, v0, LXb/s0;->z:I

    .line 116
    .line 117
    add-int/lit8 v1, v1, -0x46

    .line 118
    .line 119
    iget v0, v0, LXb/s0;->y:I

    .line 120
    .line 121
    add-int/lit8 v0, v0, -0x46

    .line 122
    .line 123
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    const/4 v0, 0x2

    .line 128
    filled-new-array {v0, v4}, [I

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    sget-object v1, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    .line 133
    .line 134
    invoke-static {v1, v0}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    move-object v3, v0

    .line 139
    check-cast v3, [[B

    .line 140
    .line 141
    move-object v1, p0

    .line 142
    move-object v2, p1

    .line 143
    move-object v5, v8

    .line 144
    :try_start_1
    invoke-virtual/range {v1 .. v7}, LXb/j0;->i(LXb/j0;[[BILXb/j0$a;LXb/T;LXb/U;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 145
    .line 146
    .line 147
    const/4 v11, 0x0

    .line 148
    const-wide/16 v12, 0x0

    .line 149
    .line 150
    const/4 v9, 0x0

    .line 151
    const/4 v10, -0x1

    .line 152
    invoke-virtual/range {v8 .. v13}, LXb/j0$a;->a([BILXb/j0;J)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :catchall_0
    move-exception p1

    .line 157
    const/4 v11, 0x0

    .line 158
    const-wide/16 v12, 0x0

    .line 159
    .line 160
    const/4 v9, 0x0

    .line 161
    const/4 v10, -0x1

    .line 162
    invoke-virtual/range {v8 .. v13}, LXb/j0$a;->a([BILXb/j0;J)V

    .line 163
    .line 164
    .line 165
    throw p1

    .line 166
    :cond_3
    new-instance p1, LXb/i0;

    .line 167
    .line 168
    const-string v0, "Invalid operation for workgroups or servers"

    .line 169
    .line 170
    invoke-direct {p1, v0}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p1
.end method

.method public h0()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq v1, v2, :cond_1

    .line 11
    .line 12
    sget v1, LYb/f;->b:I

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    if-lt v1, v2, :cond_0

    .line 16
    .line 17
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, "mkdir: "

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    new-instance v1, LXb/D;

    .line 40
    .line 41
    invoke-direct {v1, v0}, LXb/D;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, LXb/j0;->a()LXb/B;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0, v1, v0}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 49
    .line 50
    .line 51
    const-wide/16 v0, 0x0

    .line 52
    .line 53
    iput-wide v0, p0, LXb/j0;->h:J

    .line 54
    .line 55
    iput-wide v0, p0, LXb/j0;->f:J

    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    new-instance v0, LXb/i0;

    .line 59
    .line 60
    const-string v1, "Invalid operation for workgroups, servers, or shares"

    .line 61
    .line 62
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, LXb/j0;->w()LPb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LPb/b;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    goto :goto_0

    .line 10
    :catch_0
    invoke-virtual {p0}, LXb/j0;->J()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LXb/j0;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/2addr v0, v1

    .line 36
    return v0
.end method

.method public i(LXb/j0;[[BILXb/j0$a;LXb/T;LXb/U;)V
    .locals 26
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    move-object/from16 v14, p4

    .line 6
    .line 7
    move-object/from16 v15, p5

    .line 8
    .line 9
    move-object/from16 v11, p6

    .line 10
    .line 11
    iget-wide v2, v1, LXb/j0;->f:J

    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v4

    .line 17
    const-wide/16 v8, 0x0

    .line 18
    .line 19
    const/4 v10, 0x1

    .line 20
    const/4 v12, 0x0

    .line 21
    cmp-long v0, v2, v4

    .line 22
    .line 23
    if-gez v0, :cond_0

    .line 24
    .line 25
    const/16 v0, 0x11

    .line 26
    .line 27
    iput v0, v1, LXb/j0;->e:I

    .line 28
    .line 29
    iput-wide v8, v1, LXb/j0;->c:J

    .line 30
    .line 31
    iput-wide v8, v1, LXb/j0;->d:J

    .line 32
    .line 33
    iput-boolean v12, v1, LXb/j0;->i:Z

    .line 34
    .line 35
    invoke-virtual/range {p0 .. p0}, LXb/j0;->P()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/16 v2, 0x101

    .line 40
    .line 41
    invoke-virtual {v1, v0, v2}, LXb/j0;->p0(Ljava/lang/String;I)LXb/k;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, LXb/k;->getAttributes()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iput v2, v1, LXb/j0;->e:I

    .line 50
    .line 51
    invoke-interface {v0}, LXb/k;->f()J

    .line 52
    .line 53
    .line 54
    move-result-wide v2

    .line 55
    iput-wide v2, v1, LXb/j0;->c:J

    .line 56
    .line 57
    invoke-interface {v0}, LXb/k;->i()J

    .line 58
    .line 59
    .line 60
    move-result-wide v2

    .line 61
    iput-wide v2, v1, LXb/j0;->d:J

    .line 62
    .line 63
    iput-boolean v10, v1, LXb/j0;->i:Z

    .line 64
    .line 65
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 66
    .line 67
    .line 68
    move-result-wide v2

    .line 69
    sget-wide v4, LXb/j0;->x1:J

    .line 70
    .line 71
    add-long/2addr v2, v4

    .line 72
    iput-wide v2, v1, LXb/j0;->f:J

    .line 73
    .line 74
    :cond_0
    invoke-virtual/range {p0 .. p0}, LXb/j0;->S()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    invoke-virtual/range {p1 .. p1}, LXb/j0;->P()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-le v0, v10, :cond_2

    .line 89
    .line 90
    :try_start_0
    invoke-virtual/range {p1 .. p1}, LXb/j0;->h0()V

    .line 91
    .line 92
    .line 93
    iget v3, v1, LXb/j0;->e:I

    .line 94
    .line 95
    iget-wide v4, v1, LXb/j0;->c:J

    .line 96
    .line 97
    iget-wide v6, v1, LXb/j0;->d:J

    .line 98
    .line 99
    move-object/from16 v2, p1

    .line 100
    .line 101
    invoke-virtual/range {v2 .. v7}, LXb/j0;->w0(IJJ)V
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :catch_0
    move-exception v0

    .line 106
    invoke-virtual {v0}, LXb/i0;->c()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    const v3, -0x3fffffde    # -2.000008f

    .line 111
    .line 112
    .line 113
    if-eq v2, v3, :cond_2

    .line 114
    .line 115
    invoke-virtual {v0}, LXb/i0;->c()I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    const v3, -0x3fffffcb    # -2.0000126f

    .line 120
    .line 121
    .line 122
    if-ne v2, v3, :cond_1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_1
    throw v0

    .line 126
    :cond_2
    :goto_0
    const-string v0, "*"

    .line 127
    .line 128
    const/16 v2, 0x16

    .line 129
    .line 130
    const/4 v3, 0x0

    .line 131
    invoke-virtual {v1, v0, v2, v3, v3}, LXb/j0;->g0(Ljava/lang/String;ILXb/n0;LXb/k0;)[LXb/j0;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    :goto_1
    :try_start_1
    array-length v2, v0

    .line 136
    if-ge v12, v2, :cond_b

    .line 137
    .line 138
    new-instance v16, LXb/j0;

    .line 139
    .line 140
    aget-object v2, v0, v12

    .line 141
    .line 142
    invoke-virtual {v2}, LXb/j0;->C()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    aget-object v2, v0, v12

    .line 147
    .line 148
    iget v5, v2, LXb/j0;->q:I

    .line 149
    .line 150
    iget v6, v2, LXb/j0;->e:I

    .line 151
    .line 152
    iget-wide v7, v2, LXb/j0;->c:J

    .line 153
    .line 154
    iget-wide v9, v2, LXb/j0;->d:J

    .line 155
    .line 156
    iget-wide v2, v2, LXb/j0;->g:J

    .line 157
    .line 158
    move-wide/from16 v17, v2

    .line 159
    .line 160
    move-object/from16 v2, v16

    .line 161
    .line 162
    move-object/from16 v3, p1

    .line 163
    .line 164
    move/from16 v19, v12

    .line 165
    .line 166
    move-wide/from16 v11, v17

    .line 167
    .line 168
    invoke-direct/range {v2 .. v12}, LXb/j0;-><init>(LXb/j0;Ljava/lang/String;IIJJJ)V

    .line 169
    .line 170
    .line 171
    aget-object v2, v0, v19

    .line 172
    .line 173
    move-object/from16 v3, v16

    .line 174
    .line 175
    move-object/from16 v4, p2

    .line 176
    .line 177
    move/from16 v5, p3

    .line 178
    .line 179
    move-object/from16 v6, p4

    .line 180
    .line 181
    move-object/from16 v7, p5

    .line 182
    .line 183
    move-object/from16 v8, p6

    .line 184
    .line 185
    invoke-virtual/range {v2 .. v8}, LXb/j0;->i(LXb/j0;[[BILXb/j0$a;LXb/T;LXb/U;)V
    :try_end_1
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_1 .. :try_end_1} :catch_1

    .line 186
    .line 187
    .line 188
    add-int/lit8 v12, v19, 0x1

    .line 189
    .line 190
    move-object/from16 v11, p6

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :catch_1
    move-exception v0

    .line 194
    goto :goto_2

    .line 195
    :catch_2
    move-exception v0

    .line 196
    goto :goto_3

    .line 197
    :goto_2
    new-instance v2, LXb/i0;

    .line 198
    .line 199
    iget-object v3, v1, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 200
    .line 201
    invoke-virtual {v3}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-direct {v2, v3, v0}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 206
    .line 207
    .line 208
    throw v2

    .line 209
    :goto_3
    new-instance v2, LXb/i0;

    .line 210
    .line 211
    iget-object v3, v1, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 212
    .line 213
    invoke-virtual {v3}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-direct {v2, v3, v0}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 218
    .line 219
    .line 220
    throw v2

    .line 221
    :cond_3
    const/16 v0, 0x80

    .line 222
    .line 223
    :try_start_2
    invoke-virtual {v1, v10, v12, v0, v12}, LXb/j0;->j0(IIII)V
    :try_end_2
    .catch LXb/i0; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 224
    .line 225
    .line 226
    const/16 v11, 0x102

    .line 227
    .line 228
    const/16 v6, 0x52

    .line 229
    .line 230
    :try_start_3
    iget v0, v1, LXb/j0;->e:I

    .line 231
    .line 232
    invoke-virtual {v13, v6, v11, v0, v12}, LXb/j0;->j0(IIII)V
    :try_end_3
    .catch LXb/A; {:try_start_3 .. :try_end_3} :catch_4
    .catch LXb/i0; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 233
    .line 234
    .line 235
    goto :goto_4

    .line 236
    :catchall_0
    move-exception v0

    .line 237
    goto/16 :goto_c

    .line 238
    .line 239
    :catch_3
    move-exception v0

    .line 240
    goto/16 :goto_a

    .line 241
    .line 242
    :catch_4
    move-exception v0

    .line 243
    :try_start_4
    iget v2, v13, LXb/j0;->e:I

    .line 244
    .line 245
    and-int/lit8 v3, v2, 0x1

    .line 246
    .line 247
    if-eqz v3, :cond_a

    .line 248
    .line 249
    and-int/lit8 v3, v2, -0x2

    .line 250
    .line 251
    const-wide/16 v4, 0x0

    .line 252
    .line 253
    const-wide/16 v16, 0x0

    .line 254
    .line 255
    move-object/from16 v2, p1

    .line 256
    .line 257
    const/16 v10, 0x52

    .line 258
    .line 259
    move-wide/from16 v6, v16

    .line 260
    .line 261
    invoke-virtual/range {v2 .. v7}, LXb/j0;->w0(IJJ)V

    .line 262
    .line 263
    .line 264
    iget v0, v1, LXb/j0;->e:I

    .line 265
    .line 266
    invoke-virtual {v13, v10, v11, v0, v12}, LXb/j0;->j0(IIII)V

    .line 267
    .line 268
    .line 269
    :goto_4
    move-wide v10, v8

    .line 270
    const/4 v0, 0x0

    .line 271
    :goto_5
    iget v2, v1, LXb/j0;->p:I

    .line 272
    .line 273
    move/from16 v6, p3

    .line 274
    .line 275
    invoke-virtual {v15, v2, v10, v11, v6}, LXb/T;->G(IJI)V

    .line 276
    .line 277
    .line 278
    aget-object v2, p2, v0

    .line 279
    .line 280
    move-object/from16 v7, p6

    .line 281
    .line 282
    invoke-virtual {v7, v2, v12}, LXb/U;->G([BI)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v1, v15, v7}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 286
    .line 287
    .line 288
    monitor-enter p4
    :try_end_4
    .catch LXb/i0; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 289
    :try_start_5
    iget-object v2, v14, LXb/j0$a;->f:LXb/i0;

    .line 290
    .line 291
    if-nez v2, :cond_9

    .line 292
    .line 293
    :goto_6
    iget-boolean v2, v14, LXb/j0$a;->d:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 294
    .line 295
    if-nez v2, :cond_4

    .line 296
    .line 297
    :try_start_6
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Object;->wait()V
    :try_end_6
    .catch Ljava/lang/InterruptedException; {:try_start_6 .. :try_end_6} :catch_5
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 298
    .line 299
    .line 300
    goto :goto_6

    .line 301
    :catchall_1
    move-exception v0

    .line 302
    goto :goto_9

    .line 303
    :catch_5
    move-exception v0

    .line 304
    move-object v2, v0

    .line 305
    :try_start_7
    new-instance v0, LXb/i0;

    .line 306
    .line 307
    iget-object v3, v13, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 308
    .line 309
    invoke-virtual {v3}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    invoke-direct {v0, v3, v2}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 314
    .line 315
    .line 316
    throw v0

    .line 317
    :cond_4
    iget-object v2, v14, LXb/j0$a;->f:LXb/i0;

    .line 318
    .line 319
    if-nez v2, :cond_8

    .line 320
    .line 321
    iget v4, v7, LXb/U;->I2:I

    .line 322
    .line 323
    if-gtz v4, :cond_6

    .line 324
    .line 325
    monitor-exit p4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 326
    :try_start_8
    new-instance v0, LXb/E0;

    .line 327
    .line 328
    iget v2, v13, LXb/j0;->p:I

    .line 329
    .line 330
    iget v3, v1, LXb/j0;->e:I

    .line 331
    .line 332
    iget-wide v4, v1, LXb/j0;->c:J

    .line 333
    .line 334
    iget-wide v6, v1, LXb/j0;->d:J

    .line 335
    .line 336
    move-object/from16 v19, v0

    .line 337
    .line 338
    move/from16 v20, v2

    .line 339
    .line 340
    move/from16 v21, v3

    .line 341
    .line 342
    move-wide/from16 v22, v4

    .line 343
    .line 344
    move-wide/from16 v24, v6

    .line 345
    .line 346
    invoke-direct/range {v19 .. v25}, LXb/E0;-><init>(IIJJ)V

    .line 347
    .line 348
    .line 349
    new-instance v2, LXb/F0;

    .line 350
    .line 351
    invoke-direct {v2}, LXb/F0;-><init>()V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v13, v0, v2}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v13, v8, v9}, LXb/j0;->f(J)V
    :try_end_8
    .catch LXb/i0; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 358
    .line 359
    .line 360
    :cond_5
    :goto_7
    invoke-virtual/range {p0 .. p0}, LXb/j0;->d()V

    .line 361
    .line 362
    .line 363
    goto :goto_b

    .line 364
    :cond_6
    :try_start_9
    aget-object v3, p2, v0

    .line 365
    .line 366
    move-object/from16 v2, p4

    .line 367
    .line 368
    move-object/from16 v5, p1

    .line 369
    .line 370
    move-object v8, v7

    .line 371
    move-wide v6, v10

    .line 372
    invoke-virtual/range {v2 .. v7}, LXb/j0$a;->a([BILXb/j0;J)V

    .line 373
    .line 374
    .line 375
    monitor-exit p4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 376
    const/4 v2, 0x1

    .line 377
    if-ne v0, v2, :cond_7

    .line 378
    .line 379
    const/4 v0, 0x0

    .line 380
    goto :goto_8

    .line 381
    :cond_7
    const/4 v0, 0x1

    .line 382
    :goto_8
    :try_start_a
    iget v2, v8, LXb/U;->I2:I
    :try_end_a
    .catch LXb/i0; {:try_start_a .. :try_end_a} :catch_3
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 383
    .line 384
    int-to-long v2, v2

    .line 385
    add-long/2addr v10, v2

    .line 386
    const-wide/16 v8, 0x0

    .line 387
    .line 388
    goto :goto_5

    .line 389
    :cond_8
    :try_start_b
    throw v2

    .line 390
    :cond_9
    throw v2

    .line 391
    :goto_9
    monitor-exit p4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 392
    :try_start_c
    throw v0

    .line 393
    :cond_a
    throw v0
    :try_end_c
    .catch LXb/i0; {:try_start_c .. :try_end_c} :catch_3
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 394
    :goto_a
    :try_start_d
    sget-boolean v2, LXb/j0;->y1:Z

    .line 395
    .line 396
    if-eqz v2, :cond_c

    .line 397
    .line 398
    sget v2, LYb/f;->b:I

    .line 399
    .line 400
    const/4 v3, 0x1

    .line 401
    if-le v2, v3, :cond_5

    .line 402
    .line 403
    sget-object v2, LXb/j0;->q1:LYb/f;

    .line 404
    .line 405
    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 406
    .line 407
    .line 408
    goto :goto_7

    .line 409
    :cond_b
    :goto_b
    return-void

    .line 410
    :cond_c
    new-instance v2, LXb/i0;

    .line 411
    .line 412
    new-instance v3, Ljava/lang/StringBuilder;

    .line 413
    .line 414
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 415
    .line 416
    .line 417
    const-string v4, "Failed to copy file from ["

    .line 418
    .line 419
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 420
    .line 421
    .line 422
    invoke-virtual/range {p0 .. p0}, LXb/j0;->toString()Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v4

    .line 426
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    const-string v4, "] to ["

    .line 430
    .line 431
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual/range {p1 .. p1}, LXb/j0;->toString()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v4

    .line 438
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    const-string v4, "]"

    .line 442
    .line 443
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v3

    .line 450
    invoke-direct {v2, v3, v0}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 451
    .line 452
    .line 453
    throw v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 454
    :goto_c
    invoke-virtual/range {p0 .. p0}, LXb/j0;->d()V

    .line 455
    .line 456
    .line 457
    throw v0
.end method

.method public i0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, LXb/j0;

    .line 2
    .line 3
    invoke-virtual {p0}, LXb/j0;->E()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, LXb/j0;->m:LXb/v;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, LXb/j0;-><init>(Ljava/lang/String;LXb/v;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, LXb/j0;->v()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, LXb/j0;->i0()V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0}, LXb/j0;->h0()V

    .line 22
    .line 23
    .line 24
    :catch_0
    return-void
.end method

.method public j()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/16 v0, 0x33

    .line 13
    .line 14
    const/16 v1, 0x80

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p0, v0, v2, v1, v2}, LXb/j0;->k0(IIII)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const-wide/16 v1, 0x0

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1, v2}, LXb/j0;->e(IJ)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance v0, LXb/i0;

    .line 28
    .line 29
    const-string v1, "Invalid operation for workgroups, servers, or shares"

    .line 30
    .line 31
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public j0(IIII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->V()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, LXb/j0;->k0(IIII)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, LXb/j0;->p:I

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, LXb/j0;->r:Z

    .line 16
    .line 17
    iget-object p1, p0, LXb/j0;->n:LXb/t0;

    .line 18
    .line 19
    iget p1, p1, LXb/t0;->i:I

    .line 20
    .line 21
    iput p1, p0, LXb/j0;->s:I

    .line 22
    .line 23
    return-void
.end method

.method public k()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 13
    .line 14
    .line 15
    iget-wide v0, p0, LXb/j0;->c:J

    .line 16
    .line 17
    return-wide v0

    .line 18
    :cond_0
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    return-wide v0
.end method

.method public k0(IIII)I
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->g()V

    .line 2
    .line 3
    .line 4
    sget v0, LYb/f;->b:I

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "open0: "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, LXb/j0;->o:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 34
    .line 35
    iget-object v0, v0, LXb/t0;->f:LXb/q0;

    .line 36
    .line 37
    iget-object v0, v0, LXb/q0;->h:LXb/s0;

    .line 38
    .line 39
    const/16 v1, 0x10

    .line 40
    .line 41
    invoke-virtual {v0, v1}, LXb/s0;->w(I)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    new-instance v0, LXb/J;

    .line 48
    .line 49
    invoke-direct {v0}, LXb/J;-><init>()V

    .line 50
    .line 51
    .line 52
    new-instance v9, LXb/I;

    .line 53
    .line 54
    iget-object v2, p0, LXb/j0;->o:Ljava/lang/String;

    .line 55
    .line 56
    iget v5, p0, LXb/j0;->j:I

    .line 57
    .line 58
    const/4 v8, 0x0

    .line 59
    move-object v1, v9

    .line 60
    move v3, p1

    .line 61
    move v4, p2

    .line 62
    move v6, p3

    .line 63
    move v7, p4

    .line 64
    invoke-direct/range {v1 .. v8}, LXb/I;-><init>(Ljava/lang/String;IIIIILXb/y;)V

    .line 65
    .line 66
    .line 67
    instance-of p1, p0, LXb/o0;

    .line 68
    .line 69
    const/4 p2, 0x1

    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    iget p1, v9, LXb/I;->h4:I

    .line 73
    .line 74
    or-int/lit8 p1, p1, 0x16

    .line 75
    .line 76
    iput p1, v9, LXb/I;->h4:I

    .line 77
    .line 78
    iget p1, v9, LXb/I;->I4:I

    .line 79
    .line 80
    const/high16 p3, 0x20000

    .line 81
    .line 82
    or-int/2addr p1, p3

    .line 83
    iput p1, v9, LXb/I;->I4:I

    .line 84
    .line 85
    iput-boolean p2, v0, LXb/J;->h6:Z

    .line 86
    .line 87
    :cond_1
    invoke-virtual {p0, v9, v0}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 88
    .line 89
    .line 90
    iget p1, v0, LXb/J;->y2:I

    .line 91
    .line 92
    iget p3, v0, LXb/J;->I2:I

    .line 93
    .line 94
    and-int/lit16 p3, p3, 0x7fff

    .line 95
    .line 96
    iput p3, p0, LXb/j0;->e:I

    .line 97
    .line 98
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 99
    .line 100
    .line 101
    move-result-wide p3

    .line 102
    sget-wide v0, LXb/j0;->x1:J

    .line 103
    .line 104
    add-long/2addr p3, v0

    .line 105
    iput-wide p3, p0, LXb/j0;->f:J

    .line 106
    .line 107
    iput-boolean p2, p0, LXb/j0;->i:Z

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    new-instance p3, LXb/P;

    .line 111
    .line 112
    invoke-direct {p3}, LXb/P;-><init>()V

    .line 113
    .line 114
    .line 115
    new-instance p4, LXb/O;

    .line 116
    .line 117
    iget-object v0, p0, LXb/j0;->o:Ljava/lang/String;

    .line 118
    .line 119
    const/4 v1, 0x0

    .line 120
    invoke-direct {p4, v0, p2, p1, v1}, LXb/O;-><init>(Ljava/lang/String;IILXb/y;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, p4, p3}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 124
    .line 125
    .line 126
    iget p1, p3, LXb/P;->x2:I

    .line 127
    .line 128
    :goto_0
    return p1
.end method

.method public l()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LXb/j0;->o:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, LXb/j0;->m(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public l0(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 8

    .line 1
    const/16 v0, 0x2f

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v3

    .line 7
    invoke-virtual {p2, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 8
    .line 9
    .line 10
    move-result v5

    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sub-int v6, v0, v3

    .line 16
    .line 17
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    sub-int/2addr v0, v5

    .line 22
    const/16 v1, 0x2e

    .line 23
    .line 24
    const/4 v7, 0x1

    .line 25
    if-le v6, v7, :cond_0

    .line 26
    .line 27
    add-int/lit8 v2, v3, 0x1

    .line 28
    .line 29
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-ne v2, v1, :cond_0

    .line 34
    .line 35
    return v7

    .line 36
    :cond_0
    if-le v0, v7, :cond_1

    .line 37
    .line 38
    add-int/lit8 v2, v5, 0x1

    .line 39
    .line 40
    invoke-virtual {p2, v2}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-ne v2, v1, :cond_1

    .line 45
    .line 46
    return v7

    .line 47
    :cond_1
    if-ne v6, v0, :cond_2

    .line 48
    .line 49
    const/4 v2, 0x1

    .line 50
    move-object v1, p1

    .line 51
    move-object v4, p2

    .line 52
    invoke-virtual/range {v1 .. v6}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    const/4 v7, 0x0

    .line 60
    :goto_0
    return v7
.end method

.method public m(Ljava/lang/String;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_6

    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    iget-wide v4, p0, LXb/j0;->f:J

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    const-wide/16 v6, 0x0

    .line 20
    .line 21
    cmp-long v8, v2, v4

    .line 22
    .line 23
    if-lez v8, :cond_0

    .line 24
    .line 25
    const/16 v2, 0x11

    .line 26
    .line 27
    iput v2, p0, LXb/j0;->e:I

    .line 28
    .line 29
    iput-wide v6, p0, LXb/j0;->c:J

    .line 30
    .line 31
    iput-wide v6, p0, LXb/j0;->d:J

    .line 32
    .line 33
    iput-boolean v0, p0, LXb/j0;->i:Z

    .line 34
    .line 35
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const/16 v3, 0x101

    .line 40
    .line 41
    invoke-virtual {p0, v2, v3}, LXb/j0;->p0(Ljava/lang/String;I)LXb/k;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v2}, LXb/k;->getAttributes()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    iput v3, p0, LXb/j0;->e:I

    .line 50
    .line 51
    invoke-interface {v2}, LXb/k;->f()J

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    iput-wide v3, p0, LXb/j0;->c:J

    .line 56
    .line 57
    invoke-interface {v2}, LXb/k;->i()J

    .line 58
    .line 59
    .line 60
    move-result-wide v2

    .line 61
    iput-wide v2, p0, LXb/j0;->d:J

    .line 62
    .line 63
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 64
    .line 65
    .line 66
    move-result-wide v2

    .line 67
    sget-wide v4, LXb/j0;->x1:J

    .line 68
    .line 69
    add-long/2addr v2, v4

    .line 70
    iput-wide v2, p0, LXb/j0;->f:J

    .line 71
    .line 72
    iput-boolean v1, p0, LXb/j0;->i:Z

    .line 73
    .line 74
    :cond_0
    iget v2, p0, LXb/j0;->e:I

    .line 75
    .line 76
    and-int/2addr v1, v2

    .line 77
    if-eqz v1, :cond_1

    .line 78
    .line 79
    invoke-virtual {p0}, LXb/j0;->y0()V

    .line 80
    .line 81
    .line 82
    :cond_1
    sget v1, LYb/f;->b:I

    .line 83
    .line 84
    const/4 v2, 0x3

    .line 85
    if-lt v1, v2, :cond_2

    .line 86
    .line 87
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 88
    .line 89
    new-instance v2, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v3, "delete: "

    .line 95
    .line 96
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :cond_2
    iget v1, p0, LXb/j0;->e:I

    .line 110
    .line 111
    and-int/lit8 v1, v1, 0x10

    .line 112
    .line 113
    if-eqz v1, :cond_5

    .line 114
    .line 115
    :try_start_0
    const-string v1, "*"

    .line 116
    .line 117
    const/16 v2, 0x16

    .line 118
    .line 119
    const/4 v3, 0x0

    .line 120
    invoke-virtual {p0, v1, v2, v3, v3}, LXb/j0;->g0(Ljava/lang/String;ILXb/n0;LXb/k0;)[LXb/j0;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    :goto_0
    array-length v2, v1

    .line 125
    if-ge v0, v2, :cond_3

    .line 126
    .line 127
    aget-object v2, v1, v0

    .line 128
    .line 129
    invoke-virtual {v2}, LXb/j0;->l()V
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 130
    .line 131
    .line 132
    add-int/lit8 v0, v0, 0x1

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :catch_0
    move-exception v0

    .line 136
    invoke-virtual {v0}, LXb/i0;->c()I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    const v2, -0x3ffffff1    # -2.0000036f

    .line 141
    .line 142
    .line 143
    if-ne v1, v2, :cond_4

    .line 144
    .line 145
    :cond_3
    new-instance v0, LXb/F;

    .line 146
    .line 147
    invoke-direct {v0, p1}, LXb/F;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, LXb/j0;->a()LXb/B;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p0, v0, p1}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_4
    throw v0

    .line 159
    :cond_5
    new-instance v0, LXb/E;

    .line 160
    .line 161
    invoke-direct {v0, p1}, LXb/E;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, LXb/j0;->a()LXb/B;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p0, v0, p1}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 169
    .line 170
    .line 171
    :goto_1
    iput-wide v6, p0, LXb/j0;->h:J

    .line 172
    .line 173
    iput-wide v6, p0, LXb/j0;->f:J

    .line 174
    .line 175
    return-void

    .line 176
    :cond_6
    new-instance p1, LXb/i0;

    .line 177
    .line 178
    const-string v0, "Invalid operation for workgroups, servers, or shares"

    .line 179
    .line 180
    invoke-direct {p1, v0}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw p1
.end method

.method public final m0([LXb/a;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->K()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p2, :cond_2

    .line 7
    .line 8
    array-length p2, p1

    .line 9
    new-array v2, p2, [LXb/w;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    array-length v4, p1

    .line 13
    if-ge v3, v4, :cond_0

    .line 14
    .line 15
    aget-object v4, p1, v3

    .line 16
    .line 17
    iget-object v4, v4, LXb/a;->d:LXb/w;

    .line 18
    .line 19
    aput-object v4, v2, v3

    .line 20
    .line 21
    add-int/lit8 v3, v3, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    :goto_1
    if-ge v1, p2, :cond_3

    .line 25
    .line 26
    sub-int p1, p2, v1

    .line 27
    .line 28
    const/16 v3, 0x40

    .line 29
    .line 30
    if-le p1, v3, :cond_1

    .line 31
    .line 32
    const/16 p1, 0x40

    .line 33
    .line 34
    :cond_1
    iget-object v3, p0, LXb/j0;->m:LXb/v;

    .line 35
    .line 36
    invoke-static {v0, v3, v2, v1, p1}, LXb/w;->p(Ljava/lang/String;LXb/v;[LXb/w;II)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v1, v1, 0x40

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    :goto_2
    array-length p2, p1

    .line 43
    if-ge v1, p2, :cond_3

    .line 44
    .line 45
    aget-object p2, p1, v1

    .line 46
    .line 47
    iget-object p2, p2, LXb/a;->d:LXb/w;

    .line 48
    .line 49
    iput-object v0, p2, LXb/w;->q:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v2, p0, LXb/j0;->m:LXb/v;

    .line 52
    .line 53
    iput-object v2, p2, LXb/w;->r:LXb/v;

    .line 54
    .line 55
    add-int/lit8 v1, v1, 0x1

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    return-void
.end method

.method public n()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->w()LPb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LXb/j0;->n:LXb/t0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v1, v1, LXb/t0;->f:LXb/q0;

    .line 11
    .line 12
    iget-object v1, v1, LXb/q0;->h:LXb/s0;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/net/URL;->getPort()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {v0, v1}, LXb/s0;->u(LPb/b;I)LXb/s0;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v3, p0, LXb/j0;->m:LXb/v;

    .line 26
    .line 27
    invoke-virtual {v1, v3}, LXb/s0;->t(LXb/v;)LXb/q0;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iget-object v4, p0, LXb/j0;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v3, v4, v2}, LXb/q0;->d(Ljava/lang/String;Ljava/lang/String;)LXb/t0;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    iput-object v3, p0, LXb/j0;->n:LXb/t0;

    .line 38
    .line 39
    :goto_0
    invoke-virtual {p0}, LXb/j0;->K()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    iget-object v4, p0, LXb/j0;->n:LXb/t0;

    .line 44
    .line 45
    sget-object v5, LXb/j0;->p2:LXb/e;

    .line 46
    .line 47
    iget-object v6, v4, LXb/t0;->c:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v7, p0, LXb/j0;->m:LXb/v;

    .line 50
    .line 51
    invoke-virtual {v5, v3, v6, v2, v7}, LXb/e;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXb/v;)LXb/f;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v7, 0x1

    .line 57
    if-eqz v5, :cond_1

    .line 58
    .line 59
    const/4 v5, 0x1

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    const/4 v5, 0x0

    .line 62
    :goto_1
    iput-boolean v5, v4, LXb/t0;->h:Z

    .line 63
    .line 64
    iget-object v4, p0, LXb/j0;->n:LXb/t0;

    .line 65
    .line 66
    iget-boolean v5, v4, LXb/t0;->h:Z

    .line 67
    .line 68
    const/4 v8, 0x2

    .line 69
    if-eqz v5, :cond_2

    .line 70
    .line 71
    iput v8, v4, LXb/t0;->a:I

    .line 72
    .line 73
    :cond_2
    :try_start_0
    sget v4, LYb/f;->b:I

    .line 74
    .line 75
    const/4 v5, 0x3

    .line 76
    if-lt v4, v5, :cond_3

    .line 77
    .line 78
    sget-object v4, LXb/j0;->q1:LYb/f;

    .line 79
    .line 80
    new-instance v5, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v9, "doConnect: "

    .line 86
    .line 87
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v4, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :catch_0
    move-exception v0

    .line 102
    goto :goto_3

    .line 103
    :cond_3
    :goto_2
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 104
    .line 105
    invoke-virtual {v0, v2, v2}, LXb/t0;->c(LXb/y;LXb/y;)V
    :try_end_0
    .catch LXb/A; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :goto_3
    iget-object v4, p0, LXb/j0;->b:Ljava/lang/String;

    .line 110
    .line 111
    if-nez v4, :cond_4

    .line 112
    .line 113
    sget-object v0, LXb/v;->r:LXb/v;

    .line 114
    .line 115
    invoke-virtual {v1, v0}, LXb/s0;->t(LXb/v;)LXb/q0;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0, v2, v2}, LXb/q0;->d(Ljava/lang/String;Ljava/lang/String;)LXb/t0;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    iput-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 124
    .line 125
    invoke-virtual {v0, v2, v2}, LXb/t0;->c(LXb/y;LXb/y;)V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_4
    iget-object v4, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 130
    .line 131
    invoke-virtual {v4}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-static {v4, v0}, LXb/s;->d(Ljava/lang/String;LXb/A;)LXb/v;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    if-eqz v4, :cond_7

    .line 140
    .line 141
    iput-object v4, p0, LXb/j0;->m:LXb/v;

    .line 142
    .line 143
    invoke-virtual {v1, v4}, LXb/s0;->t(LXb/v;)LXb/q0;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    iget-object v1, p0, LXb/j0;->b:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v0, v1, v2}, LXb/q0;->d(Ljava/lang/String;Ljava/lang/String;)LXb/t0;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    iput-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 154
    .line 155
    sget-object v1, LXb/j0;->p2:LXb/e;

    .line 156
    .line 157
    iget-object v4, v0, LXb/t0;->c:Ljava/lang/String;

    .line 158
    .line 159
    iget-object v5, p0, LXb/j0;->m:LXb/v;

    .line 160
    .line 161
    invoke-virtual {v1, v3, v4, v2, v5}, LXb/e;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXb/v;)LXb/f;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    if-eqz v1, :cond_5

    .line 166
    .line 167
    const/4 v6, 0x1

    .line 168
    :cond_5
    iput-boolean v6, v0, LXb/t0;->h:Z

    .line 169
    .line 170
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 171
    .line 172
    iget-boolean v1, v0, LXb/t0;->h:Z

    .line 173
    .line 174
    if-eqz v1, :cond_6

    .line 175
    .line 176
    iput v8, v0, LXb/t0;->a:I

    .line 177
    .line 178
    :cond_6
    invoke-virtual {v0, v2, v2}, LXb/t0;->c(LXb/y;LXb/y;)V

    .line 179
    .line 180
    .line 181
    :goto_4
    return-void

    .line 182
    :cond_7
    sget v1, LYb/f;->b:I

    .line 183
    .line 184
    if-lt v1, v7, :cond_8

    .line 185
    .line 186
    invoke-virtual {p0}, LXb/j0;->Q()Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    if-eqz v1, :cond_8

    .line 191
    .line 192
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 193
    .line 194
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 195
    .line 196
    .line 197
    :cond_8
    throw v0
.end method

.method public final n0(I)J
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    new-instance v0, LXb/B0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LXb/B0;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LXb/A0;

    .line 7
    .line 8
    invoke-direct {v1, p1}, LXb/A0;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1, v0}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 12
    .line 13
    .line 14
    iget p1, p0, LXb/j0;->q:I

    .line 15
    .line 16
    const/16 v1, 0x8

    .line 17
    .line 18
    if-ne p1, v1, :cond_0

    .line 19
    .line 20
    iget-object p1, v0, LXb/B0;->Wa:LXb/b;

    .line 21
    .line 22
    invoke-interface {p1}, LXb/b;->b()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    iput-wide v1, p0, LXb/j0;->g:J

    .line 27
    .line 28
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    move-result-wide v1

    .line 32
    sget-wide v3, LXb/j0;->x1:J

    .line 33
    .line 34
    add-long/2addr v1, v3

    .line 35
    iput-wide v1, p0, LXb/j0;->h:J

    .line 36
    .line 37
    :cond_0
    iget-object p1, v0, LXb/B0;->Wa:LXb/b;

    .line 38
    .line 39
    invoke-interface {p1}, LXb/b;->a()J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    return-wide v0
.end method

.method public o()[LXb/i;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "ncacn_np:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LXb/j0;->w()LPb/b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, LPb/b;->f()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, "[\\PIPE\\netdfs]"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, LXb/j0;->m:LXb/v;

    .line 32
    .line 33
    invoke-static {v0, v1}, LQb/f;->e(Ljava/lang/String;LXb/v;)LQb/f;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v1, 0x4

    .line 38
    :try_start_0
    new-instance v2, LRb/c;

    .line 39
    .line 40
    invoke-virtual {p0}, LXb/j0;->J()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-direct {v2, v3}, LRb/c;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v2}, LQb/f;->i(LQb/g;)V

    .line 48
    .line 49
    .line 50
    iget v3, v2, LRb/s$k;->p:I

    .line 51
    .line 52
    if-nez v3, :cond_1

    .line 53
    .line 54
    invoke-virtual {v2}, LRb/c;->l()[LXb/i;

    .line 55
    .line 56
    .line 57
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    :try_start_1
    invoke-virtual {v0}, LQb/f;->b()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_0
    move-exception v0

    .line 63
    sget v3, LYb/f;->b:I

    .line 64
    .line 65
    if-lt v3, v1, :cond_0

    .line 66
    .line 67
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 70
    .line 71
    .line 72
    :cond_0
    :goto_0
    return-object v2

    .line 73
    :catchall_0
    move-exception v2

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    :try_start_2
    new-instance v3, LXb/i0;

    .line 76
    .line 77
    iget v2, v2, LRb/s$k;->p:I

    .line 78
    .line 79
    const/4 v4, 0x1

    .line 80
    invoke-direct {v3, v2, v4}, LXb/i0;-><init>(IZ)V

    .line 81
    .line 82
    .line 83
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 84
    :goto_1
    :try_start_3
    invoke-virtual {v0}, LQb/f;->b()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :catch_1
    move-exception v0

    .line 89
    sget v3, LYb/f;->b:I

    .line 90
    .line 91
    if-lt v3, v1, :cond_2

    .line 92
    .line 93
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 96
    .line 97
    .line 98
    :cond_2
    :goto_2
    throw v2
.end method

.method public p(Ljava/util/ArrayList;ZLjava/lang/String;ILXb/n0;LXb/k0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    if-eqz p6, :cond_1

    .line 2
    .line 3
    instance-of v0, p6, LXb/h;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    move-object p4, p6

    .line 8
    check-cast p4, LXb/h;

    .line 9
    .line 10
    iget-object v0, p4, LXb/h;->a:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    move-object p3, v0

    .line 15
    :cond_0
    iget p4, p4, LXb/h;->b:I

    .line 16
    .line 17
    :cond_1
    move-object v3, p3

    .line 18
    move v4, p4

    .line 19
    :try_start_0
    iget-object p3, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 20
    .line 21
    invoke-virtual {p3}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    if-eqz p3, :cond_4

    .line 30
    .line 31
    invoke-virtual {p0}, LXb/j0;->N()I

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    const/4 p4, 0x2

    .line 36
    if-ne p3, p4, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    iget-object p3, p0, LXb/j0;->b:Ljava/lang/String;

    .line 40
    .line 41
    if-nez p3, :cond_3

    .line 42
    .line 43
    move-object v0, p0

    .line 44
    move-object v1, p1

    .line 45
    move v2, p2

    .line 46
    move-object v5, p5

    .line 47
    move-object v6, p6

    .line 48
    invoke-virtual/range {v0 .. v6}, LXb/j0;->u(Ljava/util/ArrayList;ZLjava/lang/String;ILXb/n0;LXb/k0;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catch_0
    move-exception p1

    .line 53
    goto :goto_2

    .line 54
    :catch_1
    move-exception p1

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    move-object v0, p0

    .line 57
    move-object v1, p1

    .line 58
    move v2, p2

    .line 59
    move-object v5, p5

    .line 60
    move-object v6, p6

    .line 61
    invoke-virtual/range {v0 .. v6}, LXb/j0;->q(Ljava/util/ArrayList;ZLjava/lang/String;ILXb/n0;LXb/k0;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_4
    :goto_0
    move-object v0, p0

    .line 66
    move-object v1, p1

    .line 67
    move v2, p2

    .line 68
    move-object v5, p5

    .line 69
    move-object v6, p6

    .line 70
    invoke-virtual/range {v0 .. v6}, LXb/j0;->s(Ljava/util/ArrayList;ZLjava/lang/String;ILXb/n0;LXb/k0;)V
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    :goto_1
    return-void

    .line 74
    :goto_2
    new-instance p2, LXb/i0;

    .line 75
    .line 76
    iget-object p3, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 77
    .line 78
    invoke-virtual {p3}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    invoke-direct {p2, p3, p1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    throw p2

    .line 86
    :goto_3
    new-instance p2, LXb/i0;

    .line 87
    .line 88
    iget-object p3, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 89
    .line 90
    invoke-virtual {p3}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    invoke-direct {p2, p3, p1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    throw p2
.end method

.method public p0(Ljava/lang/String;I)LXb/k;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->g()V

    .line 2
    .line 3
    .line 4
    sget v0, LYb/f;->b:I

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    sget-object v0, LXb/j0;->q1:LYb/f;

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
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 32
    .line 33
    iget-object v0, v0, LXb/t0;->f:LXb/q0;

    .line 34
    .line 35
    iget-object v0, v0, LXb/q0;->h:LXb/s0;

    .line 36
    .line 37
    const/16 v1, 0x10

    .line 38
    .line 39
    invoke-virtual {v0, v1}, LXb/s0;->w(I)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    new-instance v0, LXb/D0;

    .line 46
    .line 47
    invoke-direct {v0, p2}, LXb/D0;-><init>(I)V

    .line 48
    .line 49
    .line 50
    new-instance v1, LXb/C0;

    .line 51
    .line 52
    invoke-direct {v1, p1, p2}, LXb/C0;-><init>(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v1, v0}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, v0, LXb/D0;->Wa:LXb/k;

    .line 59
    .line 60
    return-object p1

    .line 61
    :cond_1
    new-instance p2, LXb/S;

    .line 62
    .line 63
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 64
    .line 65
    iget-object v0, v0, LXb/t0;->f:LXb/q0;

    .line 66
    .line 67
    iget-object v0, v0, LXb/q0;->h:LXb/s0;

    .line 68
    .line 69
    iget-object v0, v0, LXb/s0;->v:LXb/s0$a;

    .line 70
    .line 71
    iget v0, v0, LXb/s0$a;->p:I

    .line 72
    .line 73
    mul-int/lit16 v0, v0, 0x3e8

    .line 74
    .line 75
    int-to-long v0, v0

    .line 76
    const-wide/16 v2, 0x3c

    .line 77
    .line 78
    mul-long v0, v0, v2

    .line 79
    .line 80
    invoke-direct {p2, v0, v1}, LXb/S;-><init>(J)V

    .line 81
    .line 82
    .line 83
    new-instance v0, LXb/Q;

    .line 84
    .line 85
    invoke-direct {v0, p1}, LXb/Q;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v0, p2}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 89
    .line 90
    .line 91
    return-object p2
.end method

.method public q(Ljava/util/ArrayList;ZLjava/lang/String;ILXb/n0;LXb/k0;)V
    .locals 25
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/UnknownHostException;,
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    move-object/from16 v12, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v13, p5

    .line 6
    .line 7
    move-object/from16 v14, p6

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p0}, LXb/j0;->P()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, v12, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/16 v3, 0x2f

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(I)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    add-int/lit8 v2, v2, -0x1

    .line 30
    .line 31
    if-ne v3, v2, :cond_b

    .line 32
    .line 33
    new-instance v2, LXb/v0;

    .line 34
    .line 35
    move-object/from16 v3, p3

    .line 36
    .line 37
    move/from16 v4, p4

    .line 38
    .line 39
    invoke-direct {v2, v1, v3, v4}, LXb/v0;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    new-instance v15, LXb/w0;

    .line 43
    .line 44
    invoke-direct {v15}, LXb/w0;-><init>()V

    .line 45
    .line 46
    .line 47
    sget v1, LYb/f;->b:I

    .line 48
    .line 49
    const/4 v10, 0x3

    .line 50
    if-lt v1, v10, :cond_0

    .line 51
    .line 52
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 53
    .line 54
    new-instance v3, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v4, "doFindFirstNext: "

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    iget-object v4, v2, LXb/y;->w:Ljava/lang/String;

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
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    invoke-virtual {v12, v2, v15}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 77
    .line 78
    .line 79
    iget v11, v15, LXb/w0;->Va:I

    .line 80
    .line 81
    new-instance v8, LXb/x0;

    .line 82
    .line 83
    iget v1, v15, LXb/w0;->bb:I

    .line 84
    .line 85
    iget-object v2, v15, LXb/w0;->ab:Ljava/lang/String;

    .line 86
    .line 87
    invoke-direct {v8, v11, v1, v2}, LXb/x0;-><init>(IILjava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const/4 v1, 0x2

    .line 91
    iput-byte v1, v15, LXb/Z;->h4:B

    .line 92
    .line 93
    :goto_0
    const/4 v1, 0x0

    .line 94
    const/4 v9, 0x0

    .line 95
    :goto_1
    iget v1, v15, LXb/Z;->R8:I

    .line 96
    .line 97
    if-ge v9, v1, :cond_7

    .line 98
    .line 99
    iget-object v1, v15, LXb/Z;->ba:[LXb/i;

    .line 100
    .line 101
    aget-object v1, v1, v9

    .line 102
    .line 103
    invoke-interface {v1}, LXb/i;->getName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-ge v2, v10, :cond_3

    .line 112
    .line 113
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    sget v3, LXb/j0;->k1:I

    .line 118
    .line 119
    if-eq v2, v3, :cond_1

    .line 120
    .line 121
    sget v3, LXb/j0;->p1:I

    .line 122
    .line 123
    if-ne v2, v3, :cond_3

    .line 124
    .line 125
    :cond_1
    const-string v2, "."

    .line 126
    .line 127
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-nez v2, :cond_2

    .line 132
    .line 133
    const-string v2, ".."

    .line 134
    .line 135
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eqz v2, :cond_3

    .line 140
    .line 141
    :cond_2
    :goto_2
    move-object/from16 v24, v8

    .line 142
    .line 143
    move/from16 v16, v9

    .line 144
    .line 145
    move v13, v11

    .line 146
    const/16 v17, 0x3

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_3
    if-eqz v13, :cond_4

    .line 150
    .line 151
    invoke-interface {v13, v12, v6}, LXb/n0;->a(LXb/j0;Ljava/lang/String;)Z

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    if-nez v2, :cond_4

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_4
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    if-lez v2, :cond_2

    .line 163
    .line 164
    new-instance v7, LXb/j0;

    .line 165
    .line 166
    invoke-interface {v1}, LXb/i;->getAttributes()I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    invoke-interface {v1}, LXb/i;->d()J

    .line 171
    .line 172
    .line 173
    move-result-wide v16

    .line 174
    invoke-interface {v1}, LXb/i;->l()J

    .line 175
    .line 176
    .line 177
    move-result-wide v18

    .line 178
    invoke-interface {v1}, LXb/i;->length()J

    .line 179
    .line 180
    .line 181
    move-result-wide v20

    .line 182
    const/4 v4, 0x1

    .line 183
    move-object v1, v7

    .line 184
    move-object/from16 v2, p0

    .line 185
    .line 186
    move-object v3, v6

    .line 187
    move-object/from16 v22, v6

    .line 188
    .line 189
    move-object/from16 v23, v7

    .line 190
    .line 191
    move-wide/from16 v6, v16

    .line 192
    .line 193
    move-object/from16 v24, v8

    .line 194
    .line 195
    move/from16 v16, v9

    .line 196
    .line 197
    move-wide/from16 v8, v18

    .line 198
    .line 199
    move v13, v11

    .line 200
    const/16 v17, 0x3

    .line 201
    .line 202
    move-wide/from16 v10, v20

    .line 203
    .line 204
    invoke-direct/range {v1 .. v11}, LXb/j0;-><init>(LXb/j0;Ljava/lang/String;IIJJJ)V

    .line 205
    .line 206
    .line 207
    move-object/from16 v1, v23

    .line 208
    .line 209
    if-eqz v14, :cond_5

    .line 210
    .line 211
    invoke-interface {v14, v1}, LXb/k0;->a(LXb/j0;)Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-nez v2, :cond_5

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_5
    if-eqz p2, :cond_6

    .line 219
    .line 220
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_6
    move-object/from16 v1, v22

    .line 225
    .line 226
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    :goto_3
    add-int/lit8 v9, v16, 0x1

    .line 230
    .line 231
    move v11, v13

    .line 232
    move-object/from16 v8, v24

    .line 233
    .line 234
    const/4 v10, 0x3

    .line 235
    move-object/from16 v13, p5

    .line 236
    .line 237
    goto/16 :goto_1

    .line 238
    .line 239
    :cond_7
    move-object/from16 v24, v8

    .line 240
    .line 241
    move v13, v11

    .line 242
    const/16 v17, 0x3

    .line 243
    .line 244
    iget-boolean v2, v15, LXb/w0;->Wa:Z

    .line 245
    .line 246
    if-nez v2, :cond_9

    .line 247
    .line 248
    if-nez v1, :cond_8

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_8
    iget v1, v15, LXb/w0;->bb:I

    .line 252
    .line 253
    iget-object v2, v15, LXb/w0;->ab:Ljava/lang/String;

    .line 254
    .line 255
    move-object/from16 v3, v24

    .line 256
    .line 257
    invoke-virtual {v3, v1, v2}, LXb/Y;->G(ILjava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v15}, LXb/Z;->r()V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v12, v3, v15}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 264
    .line 265
    .line 266
    move-object v8, v3

    .line 267
    move v11, v13

    .line 268
    const/4 v10, 0x3

    .line 269
    move-object/from16 v13, p5

    .line 270
    .line 271
    goto/16 :goto_0

    .line 272
    .line 273
    :cond_9
    :goto_4
    :try_start_0
    new-instance v0, LXb/G;

    .line 274
    .line 275
    invoke-direct {v0, v13}, LXb/G;-><init>(I)V

    .line 276
    .line 277
    .line 278
    invoke-virtual/range {p0 .. p0}, LXb/j0;->a()LXb/B;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-virtual {v12, v0, v1}, LXb/j0;->s0(LXb/y;LXb/y;)V
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 283
    .line 284
    .line 285
    goto :goto_5

    .line 286
    :catch_0
    move-exception v0

    .line 287
    sget v1, LYb/f;->b:I

    .line 288
    .line 289
    const/4 v2, 0x4

    .line 290
    if-lt v1, v2, :cond_a

    .line 291
    .line 292
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 293
    .line 294
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 295
    .line 296
    .line 297
    :cond_a
    :goto_5
    return-void

    .line 298
    :cond_b
    new-instance v0, LXb/i0;

    .line 299
    .line 300
    new-instance v1, Ljava/lang/StringBuilder;

    .line 301
    .line 302
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 303
    .line 304
    .line 305
    iget-object v2, v12, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 306
    .line 307
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    const-string v2, " directory must end with \'/\'"

    .line 315
    .line 316
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    throw v0
.end method

.method public q0(LXb/j0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "Invalid operation for workgroups, servers, or shares"

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq v0, v2, :cond_2

    .line 13
    .line 14
    invoke-virtual {p1}, LXb/j0;->P()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eq v0, v2, :cond_2

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p0, v0}, LXb/j0;->r0(LXb/y;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, LXb/j0;->r0(LXb/y;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 32
    .line 33
    iget-object v2, p1, LXb/j0;->n:LXb/t0;

    .line 34
    .line 35
    invoke-virtual {v0, v2}, LXb/t0;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    sget v0, LYb/f;->b:I

    .line 42
    .line 43
    const/4 v1, 0x3

    .line 44
    if-lt v0, v1, :cond_0

    .line 45
    .line 46
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 47
    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v2, "renameTo: "

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, LXb/j0;->o:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v2, " -> "

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v2, p1, LXb/j0;->o:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_0
    const-wide/16 v0, 0x0

    .line 81
    .line 82
    iput-wide v0, p0, LXb/j0;->h:J

    .line 83
    .line 84
    iput-wide v0, p0, LXb/j0;->f:J

    .line 85
    .line 86
    iput-wide v0, p1, LXb/j0;->f:J

    .line 87
    .line 88
    new-instance v0, LXb/V;

    .line 89
    .line 90
    iget-object v1, p0, LXb/j0;->o:Ljava/lang/String;

    .line 91
    .line 92
    iget-object p1, p1, LXb/j0;->o:Ljava/lang/String;

    .line 93
    .line 94
    invoke-direct {v0, v1, p1}, LXb/V;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, LXb/j0;->a()LXb/B;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-virtual {p0, v0, p1}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_1
    new-instance p1, LXb/i0;

    .line 106
    .line 107
    invoke-direct {p1, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p1

    .line 111
    :cond_2
    new-instance p1, LXb/i0;

    .line 112
    .line 113
    invoke-direct {p1, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1
.end method

.method public r()[LXb/i;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LRb/m;

    .line 2
    .line 3
    iget-object v1, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, LRb/m;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "ncacn_np:"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, LXb/j0;->w()LPb/b;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, LPb/b;->f()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, "[\\PIPE\\srvsvc]"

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
    iget-object v2, p0, LXb/j0;->m:LXb/v;

    .line 43
    .line 44
    invoke-static {v1, v2}, LQb/f;->e(Ljava/lang/String;LXb/v;)LQb/f;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const/4 v2, 0x4

    .line 49
    :try_start_0
    invoke-virtual {v1, v0}, LQb/f;->i(LQb/g;)V

    .line 50
    .line 51
    .line 52
    iget v3, v0, LRb/u$d;->p:I

    .line 53
    .line 54
    if-nez v3, :cond_1

    .line 55
    .line 56
    invoke-virtual {v0}, LRb/m;->l()[LXb/i;

    .line 57
    .line 58
    .line 59
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    :try_start_1
    invoke-virtual {v1}, LQb/f;->b()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catch_0
    move-exception v1

    .line 65
    sget v3, LYb/f;->b:I

    .line 66
    .line 67
    if-lt v3, v2, :cond_0

    .line 68
    .line 69
    sget-object v2, LXb/j0;->q1:LYb/f;

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 72
    .line 73
    .line 74
    :cond_0
    :goto_0
    return-object v0

    .line 75
    :catchall_0
    move-exception v0

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    :try_start_2
    new-instance v3, LXb/i0;

    .line 78
    .line 79
    iget v0, v0, LRb/u$d;->p:I

    .line 80
    .line 81
    const/4 v4, 0x1

    .line 82
    invoke-direct {v3, v0, v4}, LXb/i0;-><init>(IZ)V

    .line 83
    .line 84
    .line 85
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 86
    :goto_1
    :try_start_3
    invoke-virtual {v1}, LQb/f;->b()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :catch_1
    move-exception v1

    .line 91
    sget v3, LYb/f;->b:I

    .line 92
    .line 93
    if-lt v3, v2, :cond_2

    .line 94
    .line 95
    sget-object v2, LXb/j0;->q1:LYb/f;

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    :goto_2
    throw v0
.end method

.method public r0(LXb/y;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LXb/C;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, LXb/j0;->g()V

    .line 7
    .line 8
    .line 9
    sget-object v1, LXb/j0;->p2:LXb/e;

    .line 10
    .line 11
    iget-object v2, p0, LXb/j0;->n:LXb/t0;

    .line 12
    .line 13
    iget-object v3, v2, LXb/t0;->f:LXb/q0;

    .line 14
    .line 15
    iget-object v3, v3, LXb/q0;->h:LXb/s0;

    .line 16
    .line 17
    iget-object v3, v3, LXb/s0;->H:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v2, v2, LXb/t0;->c:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v4, p0, LXb/j0;->o:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v5, p0, LXb/j0;->m:LXb/v;

    .line 24
    .line 25
    invoke-virtual {v1, v3, v2, v4, v5}, LXb/e;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LXb/v;)LXb/f;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz v1, :cond_e

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    iget-byte v0, p1, LXb/y;->c:B

    .line 36
    .line 37
    const/16 v4, 0x25

    .line 38
    .line 39
    const-string v5, "A:"

    .line 40
    .line 41
    if-eq v0, v4, :cond_1

    .line 42
    .line 43
    const/16 v4, 0x32

    .line 44
    .line 45
    if-eq v0, v4, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move-object v0, p1

    .line 49
    check-cast v0, LXb/Y;

    .line 50
    .line 51
    iget-byte v0, v0, LXb/Y;->Ta:B

    .line 52
    .line 53
    and-int/lit16 v0, v0, 0xff

    .line 54
    .line 55
    const/16 v4, 0x10

    .line 56
    .line 57
    if-eq v0, v4, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move-object v5, v3

    .line 61
    :goto_0
    move-object v0, v1

    .line 62
    :cond_3
    :try_start_0
    sget v4, LYb/f;->b:I

    .line 63
    .line 64
    const/4 v6, 0x2

    .line 65
    if-lt v4, v6, :cond_4

    .line 66
    .line 67
    sget-object v4, LXb/j0;->q1:LYb/f;

    .line 68
    .line 69
    new-instance v6, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v7, "DFS redirect: "

    .line 75
    .line 76
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-virtual {v4, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :catch_0
    move-exception v4

    .line 91
    goto :goto_2

    .line 92
    :cond_4
    :goto_1
    iget-object v4, v0, LXb/f;->e:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v4}, LPb/b;->d(Ljava/lang/String;)LPb/b;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    iget-object v6, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 99
    .line 100
    invoke-virtual {v6}, Ljava/net/URL;->getPort()I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    invoke-static {v4, v6}, LXb/s0;->u(LPb/b;I)LXb/s0;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-virtual {v4}, LXb/s0;->o()V

    .line 109
    .line 110
    .line 111
    iget-object v6, p0, LXb/j0;->m:LXb/v;

    .line 112
    .line 113
    invoke-virtual {v4, v6}, LXb/s0;->t(LXb/v;)LXb/q0;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    iget-object v6, v0, LXb/f;->f:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v4, v6, v5}, LXb/q0;->d(Ljava/lang/String;Ljava/lang/String;)LXb/t0;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    iput-object v4, p0, LXb/j0;->n:LXb/t0;

    .line 124
    .line 125
    if-eq v0, v1, :cond_6

    .line 126
    .line 127
    iget-object v4, v0, LXb/f;->m:Ljava/lang/String;

    .line 128
    .line 129
    if-eqz v4, :cond_6

    .line 130
    .line 131
    iget-object v6, v0, LXb/f;->l:Ljava/util/Map;

    .line 132
    .line 133
    invoke-interface {v6, v4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 134
    .line 135
    .line 136
    goto :goto_4

    .line 137
    :goto_2
    instance-of v6, v4, LXb/i0;

    .line 138
    .line 139
    if-eqz v6, :cond_5

    .line 140
    .line 141
    check-cast v4, LXb/i0;

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_5
    new-instance v6, LXb/i0;

    .line 145
    .line 146
    iget-object v7, v0, LXb/f;->e:Ljava/lang/String;

    .line 147
    .line 148
    invoke-direct {v6, v7, v4}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    move-object v4, v6

    .line 152
    :goto_3
    iget-object v0, v0, LXb/f;->k:LXb/f;

    .line 153
    .line 154
    if-ne v0, v1, :cond_3

    .line 155
    .line 156
    move-object v3, v4

    .line 157
    :cond_6
    :goto_4
    if-nez v3, :cond_d

    .line 158
    .line 159
    sget v1, LYb/f;->b:I

    .line 160
    .line 161
    const/4 v3, 0x3

    .line 162
    if-lt v1, v3, :cond_7

    .line 163
    .line 164
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 165
    .line 166
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    :cond_7
    iput-object v0, p0, LXb/j0;->l:LXb/f;

    .line 170
    .line 171
    iget v1, v0, LXb/f;->c:I

    .line 172
    .line 173
    if-gez v1, :cond_8

    .line 174
    .line 175
    iput v2, v0, LXb/f;->c:I

    .line 176
    .line 177
    goto :goto_5

    .line 178
    :cond_8
    iget-object v2, p0, LXb/j0;->o:Ljava/lang/String;

    .line 179
    .line 180
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-le v1, v2, :cond_9

    .line 185
    .line 186
    iget-object v1, p0, LXb/j0;->o:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    iput v1, v0, LXb/f;->c:I

    .line 193
    .line 194
    :cond_9
    :goto_5
    iget-object v1, p0, LXb/j0;->o:Ljava/lang/String;

    .line 195
    .line 196
    iget v2, v0, LXb/f;->c:I

    .line 197
    .line 198
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    const-string v2, ""

    .line 203
    .line 204
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    const-string v4, "\\"

    .line 209
    .line 210
    if-eqz v3, :cond_a

    .line 211
    .line 212
    move-object v1, v4

    .line 213
    :cond_a
    iget-object v3, v0, LXb/f;->h:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    if-nez v2, :cond_b

    .line 220
    .line 221
    new-instance v2, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    iget-object v0, v0, LXb/f;->h:Ljava/lang/String;

    .line 230
    .line 231
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    :cond_b
    iput-object v1, p0, LXb/j0;->o:Ljava/lang/String;

    .line 242
    .line 243
    if-eqz p1, :cond_c

    .line 244
    .line 245
    iget-object v0, p1, LXb/y;->w:Ljava/lang/String;

    .line 246
    .line 247
    if-eqz v0, :cond_c

    .line 248
    .line 249
    invoke-virtual {v0, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_c

    .line 254
    .line 255
    invoke-virtual {v1, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-nez v0, :cond_c

    .line 260
    .line 261
    new-instance v0, Ljava/lang/StringBuilder;

    .line 262
    .line 263
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    :cond_c
    if-eqz p1, :cond_11

    .line 277
    .line 278
    iput-object v1, p1, LXb/y;->w:Ljava/lang/String;

    .line 279
    .line 280
    iget v0, p1, LXb/y;->i:I

    .line 281
    .line 282
    or-int/lit16 v0, v0, 0x1000

    .line 283
    .line 284
    iput v0, p1, LXb/y;->i:I

    .line 285
    .line 286
    goto :goto_7

    .line 287
    :cond_d
    throw v3

    .line 288
    :cond_e
    iget-object v1, p0, LXb/j0;->n:LXb/t0;

    .line 289
    .line 290
    iget-boolean v1, v1, LXb/t0;->h:Z

    .line 291
    .line 292
    if-eqz v1, :cond_10

    .line 293
    .line 294
    instance-of v1, p1, LXb/q;

    .line 295
    .line 296
    if-nez v1, :cond_10

    .line 297
    .line 298
    if-nez v0, :cond_10

    .line 299
    .line 300
    instance-of v0, p1, LXb/G;

    .line 301
    .line 302
    if-eqz v0, :cond_f

    .line 303
    .line 304
    goto :goto_6

    .line 305
    :cond_f
    new-instance p1, LXb/i0;

    .line 306
    .line 307
    const v0, -0x3ffffddb    # -2.000131f

    .line 308
    .line 309
    .line 310
    invoke-direct {p1, v0, v2}, LXb/i0;-><init>(IZ)V

    .line 311
    .line 312
    .line 313
    throw p1

    .line 314
    :cond_10
    :goto_6
    if-eqz p1, :cond_11

    .line 315
    .line 316
    iget v0, p1, LXb/y;->i:I

    .line 317
    .line 318
    and-int/lit16 v0, v0, -0x1001

    .line 319
    .line 320
    iput v0, p1, LXb/y;->i:I

    .line 321
    .line 322
    :cond_11
    :goto_7
    return-void
.end method

.method public s(Ljava/util/ArrayList;ZLjava/lang/String;ILXb/n0;LXb/k0;)V
    .locals 26
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/UnknownHostException;,
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    move-object/from16 v11, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    move-object/from16 v13, p5

    .line 6
    .line 7
    move-object/from16 v14, p6

    .line 8
    .line 9
    iget-object v0, v11, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual/range {p0 .. p0}, LXb/j0;->N()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    :goto_0
    const/4 v9, 0x2

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual/range {p0 .. p0}, LXb/j0;->g()V

    .line 31
    .line 32
    .line 33
    new-instance v0, LXb/l;

    .line 34
    .line 35
    iget-object v1, v11, LXb/j0;->n:LXb/t0;

    .line 36
    .line 37
    iget-object v1, v1, LXb/t0;->f:LXb/q0;

    .line 38
    .line 39
    iget-object v1, v1, LXb/q0;->h:LXb/s0;

    .line 40
    .line 41
    iget-object v1, v1, LXb/s0;->v:LXb/s0$a;

    .line 42
    .line 43
    iget-object v1, v1, LXb/s0$a;->g:Ljava/lang/String;

    .line 44
    .line 45
    const/high16 v2, -0x80000000

    .line 46
    .line 47
    invoke-direct {v0, v1, v2}, LXb/l;-><init>(Ljava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    new-instance v1, LXb/m;

    .line 51
    .line 52
    invoke-direct {v1}, LXb/m;-><init>()V

    .line 53
    .line 54
    .line 55
    :goto_1
    move-object v10, v0

    .line 56
    move-object v7, v1

    .line 57
    goto :goto_2

    .line 58
    :cond_1
    if-ne v0, v9, :cond_d

    .line 59
    .line 60
    new-instance v0, LXb/l;

    .line 61
    .line 62
    iget-object v1, v11, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const/4 v2, -0x1

    .line 69
    invoke-direct {v0, v1, v2}, LXb/l;-><init>(Ljava/lang/String;I)V

    .line 70
    .line 71
    .line 72
    new-instance v1, LXb/m;

    .line 73
    .line 74
    invoke-direct {v1}, LXb/m;-><init>()V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :goto_2
    invoke-virtual {v11, v10, v7}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 79
    .line 80
    .line 81
    iget v0, v7, LXb/Z;->h6:I

    .line 82
    .line 83
    const/16 v1, 0xea

    .line 84
    .line 85
    const/4 v2, 0x1

    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    if-ne v0, v1, :cond_2

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_2
    new-instance v0, LXb/i0;

    .line 92
    .line 93
    iget v1, v7, LXb/Z;->h6:I

    .line 94
    .line 95
    invoke-direct {v0, v1, v2}, LXb/i0;-><init>(IZ)V

    .line 96
    .line 97
    .line 98
    throw v0

    .line 99
    :cond_3
    :goto_3
    if-ne v0, v1, :cond_4

    .line 100
    .line 101
    const/16 v16, 0x1

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_4
    const/16 v16, 0x0

    .line 105
    .line 106
    :goto_4
    iget v0, v7, LXb/Z;->R8:I

    .line 107
    .line 108
    if-eqz v16, :cond_5

    .line 109
    .line 110
    sub-int/2addr v0, v2

    .line 111
    :cond_5
    move v8, v0

    .line 112
    const/4 v5, 0x0

    .line 113
    :goto_5
    if-ge v5, v8, :cond_a

    .line 114
    .line 115
    iget-object v0, v7, LXb/Z;->ba:[LXb/i;

    .line 116
    .line 117
    aget-object v0, v0, v5

    .line 118
    .line 119
    invoke-interface {v0}, LXb/i;->getName()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    if-eqz v13, :cond_7

    .line 124
    .line 125
    invoke-interface {v13, v11, v6}, LXb/n0;->a(LXb/j0;Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-nez v1, :cond_7

    .line 130
    .line 131
    :cond_6
    move/from16 v21, v5

    .line 132
    .line 133
    move-object/from16 v25, v7

    .line 134
    .line 135
    move/from16 v22, v8

    .line 136
    .line 137
    move-object v13, v10

    .line 138
    const/4 v11, 0x2

    .line 139
    goto :goto_6

    .line 140
    :cond_7
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-lez v1, :cond_6

    .line 145
    .line 146
    new-instance v4, LXb/j0;

    .line 147
    .line 148
    invoke-interface {v0}, LXb/i;->getType()I

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    const-wide/16 v17, 0x0

    .line 153
    .line 154
    const-wide/16 v19, 0x0

    .line 155
    .line 156
    const/16 v21, 0x11

    .line 157
    .line 158
    const-wide/16 v22, 0x0

    .line 159
    .line 160
    move-object v0, v4

    .line 161
    move-object/from16 v1, p0

    .line 162
    .line 163
    move-object v2, v6

    .line 164
    move-object v15, v4

    .line 165
    move/from16 v4, v21

    .line 166
    .line 167
    move/from16 v21, v5

    .line 168
    .line 169
    move-object/from16 v24, v6

    .line 170
    .line 171
    move-wide/from16 v5, v22

    .line 172
    .line 173
    move-object/from16 v25, v7

    .line 174
    .line 175
    move/from16 v22, v8

    .line 176
    .line 177
    move-wide/from16 v7, v17

    .line 178
    .line 179
    move-object v13, v10

    .line 180
    const/4 v11, 0x2

    .line 181
    move-wide/from16 v9, v19

    .line 182
    .line 183
    invoke-direct/range {v0 .. v10}, LXb/j0;-><init>(LXb/j0;Ljava/lang/String;IIJJJ)V

    .line 184
    .line 185
    .line 186
    if-eqz v14, :cond_8

    .line 187
    .line 188
    invoke-interface {v14, v15}, LXb/k0;->a(LXb/j0;)Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-nez v0, :cond_8

    .line 193
    .line 194
    goto :goto_6

    .line 195
    :cond_8
    if-eqz p2, :cond_9

    .line 196
    .line 197
    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_9
    move-object/from16 v0, v24

    .line 202
    .line 203
    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    :goto_6
    add-int/lit8 v5, v21, 0x1

    .line 207
    .line 208
    move-object/from16 v11, p0

    .line 209
    .line 210
    move-object v10, v13

    .line 211
    move/from16 v8, v22

    .line 212
    .line 213
    move-object/from16 v7, v25

    .line 214
    .line 215
    const/4 v9, 0x2

    .line 216
    move-object/from16 v13, p5

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_a
    move-object/from16 v25, v7

    .line 220
    .line 221
    move-object v13, v10

    .line 222
    const/4 v11, 0x2

    .line 223
    invoke-virtual/range {p0 .. p0}, LXb/j0;->N()I

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    if-eq v0, v11, :cond_b

    .line 228
    .line 229
    goto :goto_7

    .line 230
    :cond_b
    const/16 v0, -0x29

    .line 231
    .line 232
    iput-byte v0, v13, LXb/Y;->Ta:B

    .line 233
    .line 234
    move-object/from16 v1, v25

    .line 235
    .line 236
    iget-object v0, v1, LXb/m;->Xa:Ljava/lang/String;

    .line 237
    .line 238
    const/4 v2, 0x0

    .line 239
    invoke-virtual {v13, v2, v0}, LXb/Y;->G(ILjava/lang/String;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v1}, LXb/Z;->r()V

    .line 243
    .line 244
    .line 245
    if-nez v16, :cond_c

    .line 246
    .line 247
    :goto_7
    return-void

    .line 248
    :cond_c
    move-object/from16 v11, p0

    .line 249
    .line 250
    move-object v7, v1

    .line 251
    move-object v10, v13

    .line 252
    const/4 v9, 0x2

    .line 253
    move-object/from16 v13, p5

    .line 254
    .line 255
    goto/16 :goto_2

    .line 256
    .line 257
    :cond_d
    new-instance v0, LXb/i0;

    .line 258
    .line 259
    new-instance v1, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 262
    .line 263
    .line 264
    const-string v2, "The requested list operations is invalid: "

    .line 265
    .line 266
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    move-object/from16 v2, p0

    .line 270
    .line 271
    iget-object v3, v2, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 272
    .line 273
    invoke-virtual {v3}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    throw v0
.end method

.method public s0(LXb/y;LXb/y;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    :goto_0
    invoke-virtual {p0, p1}, LXb/j0;->r0(LXb/y;)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, LXb/j0;->n:LXb/t0;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2}, LXb/t0;->b(LXb/y;LXb/y;)V
    :try_end_0
    .catch LXb/f; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :catch_0
    move-exception v0

    .line 11
    iget-boolean v1, v0, LXb/f;->i:Z

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, LXb/y;->r()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    throw v0
.end method

.method public t()[LXb/i;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    new-instance v0, LXb/n;

    .line 2
    .line 3
    invoke-direct {v0}, LXb/n;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LXb/o;

    .line 7
    .line 8
    invoke-direct {v1}, LXb/o;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 12
    .line 13
    .line 14
    iget v0, v1, LXb/Z;->h6:I

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object v0, v1, LXb/Z;->ba:[LXb/i;

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    new-instance v0, LXb/i0;

    .line 22
    .line 23
    iget v1, v1, LXb/Z;->h6:I

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-direct {v0, v1, v2}, LXb/i0;-><init>(IZ)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public t0(I)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    and-int/lit16 v3, p1, 0x30a7

    .line 13
    .line 14
    const-wide/16 v4, 0x0

    .line 15
    .line 16
    const-wide/16 v6, 0x0

    .line 17
    .line 18
    move-object v2, p0

    .line 19
    invoke-virtual/range {v2 .. v7}, LXb/j0;->w0(IJJ)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance p1, LXb/i0;

    .line 24
    .line 25
    const-string v0, "Invalid operation for workgroups, servers, or shares"

    .line 26
    .line 27
    invoke-direct {p1, v0}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p1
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

.method public u(Ljava/util/ArrayList;ZLjava/lang/String;ILXb/n0;LXb/k0;)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/UnknownHostException;,
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    move-object/from16 v12, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    move-object/from16 v14, p5

    .line 6
    .line 7
    move-object/from16 v15, p6

    .line 8
    .line 9
    iget-object v0, v12, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/16 v1, 0x2f

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    add-int/lit8 v0, v0, -0x1

    .line 26
    .line 27
    if-ne v1, v0, :cond_e

    .line 28
    .line 29
    invoke-virtual/range {p0 .. p0}, LXb/j0;->N()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x4

    .line 34
    if-ne v0, v1, :cond_d

    .line 35
    .line 36
    new-instance v2, Ljava/util/HashMap;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 39
    .line 40
    .line 41
    sget-object v0, LXb/j0;->p2:LXb/e;

    .line 42
    .line 43
    invoke-virtual/range {p0 .. p0}, LXb/j0;->J()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    iget-object v4, v12, LXb/j0;->m:LXb/v;

    .line 48
    .line 49
    invoke-virtual {v0, v3, v4}, LXb/e;->e(Ljava/lang/String;LXb/v;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    const/4 v3, 0x0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LXb/j0;->o()[LXb/i;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const/4 v4, 0x0

    .line 61
    :goto_0
    array-length v5, v0

    .line 62
    if-ge v4, v5, :cond_1

    .line 63
    .line 64
    aget-object v5, v0, v4

    .line 65
    .line 66
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-nez v6, :cond_0

    .line 71
    .line 72
    invoke-virtual {v2, v5, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catch_0
    move-exception v0

    .line 77
    goto :goto_2

    .line 78
    :cond_0
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :goto_2
    sget v4, LYb/f;->b:I

    .line 82
    .line 83
    if-lt v4, v1, :cond_1

    .line 84
    .line 85
    sget-object v1, LXb/j0;->q1:LYb/f;

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    invoke-virtual/range {p0 .. p0}, LXb/j0;->B()LPb/b;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const/4 v1, 0x0

    .line 95
    :goto_3
    if-eqz v0, :cond_5

    .line 96
    .line 97
    const/4 v4, 0x3

    .line 98
    :try_start_1
    invoke-virtual/range {p0 .. p0}, LXb/j0;->n()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2

    .line 99
    .line 100
    .line 101
    :try_start_2
    invoke-virtual/range {p0 .. p0}, LXb/j0;->r()[LXb/i;

    .line 102
    .line 103
    .line 104
    move-result-object v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 105
    goto :goto_5

    .line 106
    :catch_1
    move-exception v0

    .line 107
    move-object v5, v0

    .line 108
    :try_start_3
    sget v0, LYb/f;->b:I

    .line 109
    .line 110
    if-lt v0, v4, :cond_2

    .line 111
    .line 112
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 113
    .line 114
    invoke-virtual {v5, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 115
    .line 116
    .line 117
    goto :goto_4

    .line 118
    :catch_2
    move-exception v0

    .line 119
    move-object v1, v0

    .line 120
    goto :goto_7

    .line 121
    :cond_2
    :goto_4
    invoke-virtual/range {p0 .. p0}, LXb/j0;->t()[LXb/i;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    :goto_5
    const/4 v5, 0x0

    .line 126
    :goto_6
    array-length v6, v0

    .line 127
    if-ge v5, v6, :cond_5

    .line 128
    .line 129
    aget-object v6, v0, v5

    .line 130
    .line 131
    invoke-virtual {v2, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    if-nez v7, :cond_3

    .line 136
    .line 137
    invoke-virtual {v2, v6, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 138
    .line 139
    .line 140
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 141
    .line 142
    goto :goto_6

    .line 143
    :goto_7
    sget v0, LYb/f;->b:I

    .line 144
    .line 145
    if-lt v0, v4, :cond_4

    .line 146
    .line 147
    sget-object v0, LXb/j0;->q1:LYb/f;

    .line 148
    .line 149
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 150
    .line 151
    .line 152
    :cond_4
    invoke-virtual/range {p0 .. p0}, LXb/j0;->D()LPb/b;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    goto :goto_3

    .line 157
    :cond_5
    if-eqz v1, :cond_7

    .line 158
    .line 159
    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_7

    .line 164
    .line 165
    instance-of v0, v1, LXb/i0;

    .line 166
    .line 167
    if-nez v0, :cond_6

    .line 168
    .line 169
    new-instance v0, LXb/i0;

    .line 170
    .line 171
    iget-object v2, v12, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 172
    .line 173
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-direct {v0, v2, v1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 178
    .line 179
    .line 180
    throw v0

    .line 181
    :cond_6
    check-cast v1, LXb/i0;

    .line 182
    .line 183
    throw v1

    .line 184
    :cond_7
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    if-eqz v1, :cond_c

    .line 197
    .line 198
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    check-cast v1, LXb/i;

    .line 203
    .line 204
    invoke-interface {v1}, LXb/i;->getName()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v10

    .line 208
    if-eqz v14, :cond_8

    .line 209
    .line 210
    invoke-interface {v14, v12, v10}, LXb/n0;->a(LXb/j0;Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    if-nez v2, :cond_8

    .line 215
    .line 216
    goto :goto_8

    .line 217
    :cond_8
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-lez v2, :cond_b

    .line 222
    .line 223
    new-instance v11, LXb/j0;

    .line 224
    .line 225
    invoke-interface {v1}, LXb/i;->getType()I

    .line 226
    .line 227
    .line 228
    move-result v4

    .line 229
    const-wide/16 v8, 0x0

    .line 230
    .line 231
    const-wide/16 v16, 0x0

    .line 232
    .line 233
    const/16 v5, 0x11

    .line 234
    .line 235
    const-wide/16 v6, 0x0

    .line 236
    .line 237
    move-object v1, v11

    .line 238
    move-object/from16 v2, p0

    .line 239
    .line 240
    move-object v3, v10

    .line 241
    move-object/from16 p3, v0

    .line 242
    .line 243
    move-object v0, v10

    .line 244
    move-object v14, v11

    .line 245
    move-wide/from16 v10, v16

    .line 246
    .line 247
    invoke-direct/range {v1 .. v11}, LXb/j0;-><init>(LXb/j0;Ljava/lang/String;IIJJJ)V

    .line 248
    .line 249
    .line 250
    if-eqz v15, :cond_9

    .line 251
    .line 252
    invoke-interface {v15, v14}, LXb/k0;->a(LXb/j0;)Z

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    if-nez v1, :cond_9

    .line 257
    .line 258
    :goto_9
    move-object/from16 v0, p3

    .line 259
    .line 260
    move-object/from16 v14, p5

    .line 261
    .line 262
    goto :goto_8

    .line 263
    :cond_9
    if-eqz p2, :cond_a

    .line 264
    .line 265
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    goto :goto_9

    .line 269
    :cond_a
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    goto :goto_9

    .line 273
    :cond_b
    move-object/from16 p3, v0

    .line 274
    .line 275
    goto :goto_9

    .line 276
    :cond_c
    return-void

    .line 277
    :cond_d
    new-instance v0, LXb/i0;

    .line 278
    .line 279
    new-instance v1, Ljava/lang/StringBuilder;

    .line 280
    .line 281
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 282
    .line 283
    .line 284
    const-string v2, "The requested list operations is invalid: "

    .line 285
    .line 286
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    iget-object v2, v12, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 290
    .line 291
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    throw v0

    .line 306
    :cond_e
    new-instance v0, LXb/i0;

    .line 307
    .line 308
    new-instance v1, Ljava/lang/StringBuilder;

    .line 309
    .line 310
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 311
    .line 312
    .line 313
    iget-object v2, v12, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 314
    .line 315
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    const-string v2, " directory must end with \'/\'"

    .line 323
    .line 324
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    throw v0
.end method

.method public u0(J)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const-wide/16 v6, 0x0

    .line 14
    .line 15
    move-object v2, p0

    .line 16
    move-wide v4, p1

    .line 17
    invoke-virtual/range {v2 .. v7}, LXb/j0;->w0(IJJ)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    new-instance p1, LXb/i0;

    .line 22
    .line 23
    const-string p2, "Invalid operation for workgroups, servers, or shares"

    .line 24
    .line 25
    invoke-direct {p1, p2}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public v()Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LXb/j0;->f:J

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
    iget-boolean v0, p0, LXb/j0;->i:Z

    .line 12
    .line 13
    return v0

    .line 14
    :cond_0
    const/16 v0, 0x11

    .line 15
    .line 16
    iput v0, p0, LXb/j0;->e:I

    .line 17
    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    iput-wide v0, p0, LXb/j0;->c:J

    .line 21
    .line 22
    iput-wide v0, p0, LXb/j0;->d:J

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, LXb/j0;->i:Z

    .line 26
    .line 27
    :try_start_0
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v1, 0x1

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 42
    .line 43
    if-nez v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0}, LXb/j0;->N()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/4 v2, 0x2

    .line 50
    if-ne v0, v2, :cond_2

    .line 51
    .line 52
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0, v1}, LPb/b;->e(Ljava/lang/String;Z)LPb/b;

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catch_0
    move-exception v0

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, LPb/b;->d(Ljava/lang/String;)LPb/b;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, LPb/b;->g()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eq v0, v1, :cond_5

    .line 87
    .line 88
    iget-object v0, p0, LXb/j0;->b:Ljava/lang/String;

    .line 89
    .line 90
    const-string v2, "IPC$"

    .line 91
    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_4

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const/16 v2, 0x101

    .line 104
    .line 105
    invoke-virtual {p0, v0, v2}, LXb/j0;->p0(Ljava/lang/String;I)LXb/k;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-interface {v0}, LXb/k;->getAttributes()I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    iput v2, p0, LXb/j0;->e:I

    .line 114
    .line 115
    invoke-interface {v0}, LXb/k;->f()J

    .line 116
    .line 117
    .line 118
    move-result-wide v2

    .line 119
    iput-wide v2, p0, LXb/j0;->c:J

    .line 120
    .line 121
    invoke-interface {v0}, LXb/k;->i()J

    .line 122
    .line 123
    .line 124
    move-result-wide v2

    .line 125
    iput-wide v2, p0, LXb/j0;->d:J

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_5
    :goto_0
    invoke-virtual {p0}, LXb/j0;->g()V

    .line 129
    .line 130
    .line 131
    :goto_1
    iput-boolean v1, p0, LXb/j0;->i:Z
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_1
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :goto_2
    invoke-virtual {v0}, LXb/i0;->c()I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    sparse-switch v1, :sswitch_data_0

    .line 139
    .line 140
    .line 141
    throw v0

    .line 142
    :catch_1
    :goto_3
    :sswitch_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 143
    .line 144
    .line 145
    move-result-wide v0

    .line 146
    sget-wide v2, LXb/j0;->x1:J

    .line 147
    .line 148
    add-long/2addr v0, v2

    .line 149
    iput-wide v0, p0, LXb/j0;->f:J

    .line 150
    .line 151
    iget-boolean v0, p0, LXb/j0;->i:Z

    .line 152
    .line 153
    return v0

    .line 154
    nop

    .line 155
    :sswitch_data_0
    .sparse-switch
        -0x3ffffff1 -> :sswitch_0
        -0x3fffffcd -> :sswitch_0
        -0x3fffffcc -> :sswitch_0
        -0x3fffffc6 -> :sswitch_0
    .end sparse-switch
.end method

.method public v0(J)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const-wide/16 v4, 0x0

    .line 14
    .line 15
    move-object v2, p0

    .line 16
    move-wide v6, p1

    .line 17
    invoke-virtual/range {v2 .. v7}, LXb/j0;->w0(IJJ)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    new-instance p1, LXb/i0;

    .line 22
    .line 23
    const-string p2, "Invalid operation for workgroups, servers, or shares"

    .line 24
    .line 25
    invoke-direct {p1, p2}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public w()LPb/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    iget v0, p0, LXb/j0;->u:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LXb/j0;->B()LPb/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v1, p0, LXb/j0;->t:[LPb/b;

    .line 11
    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    aget-object v0, v1, v0

    .line 15
    .line 16
    return-object v0
.end method

.method public w0(IJJ)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 3
    .line 4
    .line 5
    iget v1, v0, LXb/j0;->e:I

    .line 6
    .line 7
    and-int/lit8 v1, v1, 0x10

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/16 v3, 0x40

    .line 15
    .line 16
    :goto_0
    const/16 v4, 0x100

    .line 17
    .line 18
    invoke-virtual {p0, v2, v4, v1, v3}, LXb/j0;->k0(IIII)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    new-instance v3, LXb/E0;

    .line 23
    .line 24
    or-int v7, p1, v1

    .line 25
    .line 26
    move-object v5, v3

    .line 27
    move v6, v2

    .line 28
    move-wide v8, p2

    .line 29
    move-wide/from16 v10, p4

    .line 30
    .line 31
    invoke-direct/range {v5 .. v11}, LXb/E0;-><init>(IIJJ)V

    .line 32
    .line 33
    .line 34
    new-instance v1, LXb/F0;

    .line 35
    .line 36
    invoke-direct {v1}, LXb/F0;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v3, v1}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 40
    .line 41
    .line 42
    const-wide/16 v3, 0x0

    .line 43
    .line 44
    invoke-virtual {p0, v2, v3, v4}, LXb/j0;->e(IJ)V

    .line 45
    .line 46
    .line 47
    iput-wide v3, v0, LXb/j0;->f:J

    .line 48
    .line 49
    return-void
.end method

.method public x()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    return v0

    .line 14
    :cond_0
    invoke-virtual {p0}, LXb/j0;->v()Z

    .line 15
    .line 16
    .line 17
    iget v0, p0, LXb/j0;->e:I

    .line 18
    .line 19
    and-int/lit16 v0, v0, 0x7fff

    .line 20
    .line 21
    return v0
.end method

.method public x0()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->x()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    or-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LXb/j0;->t0(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public y()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, LXb/j0;->P()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const-string v1, "smb://"

    .line 15
    .line 16
    if-lez v0, :cond_0

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LXb/j0;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0

    .line 45
    :cond_0
    return-object v1
.end method

.method public y0()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/j0;->x()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v0, v0, -0x2

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LXb/j0;->t0(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LXb/j0;->r0(LXb/y;)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, LXb/j0;->l:LXb/f;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "smb:/"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LXb/j0;->l:LXb/f;

    .line 21
    .line 22
    iget-object v1, v1, LXb/f;->e:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, "/"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, LXb/j0;->l:LXb/f;

    .line 33
    .line 34
    iget-object v1, v1, LXb/f;->f:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, LXb/j0;->o:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const/16 v1, 0x5c

    .line 49
    .line 50
    const/16 v2, 0x2f

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p0}, LXb/j0;->S()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    new-instance v1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :cond_1
    return-object v0
.end method

.method public z0()Ljava/net/URL;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljava/net/URLConnection;->url:Ljava/net/URL;

    .line 2
    .line 3
    return-object v0
.end method

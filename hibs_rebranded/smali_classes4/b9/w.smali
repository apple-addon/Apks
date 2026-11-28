.class public Lb9/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field public static C:Ljavax/net/ssl/SSLSocketFactory;

.field public static final y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb9/x;",
            ">;"
        }
    .end annotation
.end field

.field public static final z:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb9/l;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lc9/i;

.field public b:Lb9/n;

.field public c:Ljava/net/Proxy;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb9/x;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb9/l;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb9/t;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb9/t;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/net/ProxySelector;

.field public i:Ljava/net/CookieHandler;

.field public j:Lc9/e;

.field public k:Lb9/c;

.field public l:Ljavax/net/SocketFactory;

.field public m:Ljavax/net/ssl/SSLSocketFactory;

.field public n:Ljavax/net/ssl/HostnameVerifier;

.field public o:Lb9/g;

.field public p:Lb9/b;

.field public q:Lb9/k;

.field public r:Lb9/o;

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:I

.field public w:I

.field public x:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v1, v0, [Lb9/x;

    .line 3
    .line 4
    sget-object v2, Lb9/x;->e:Lb9/x;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput-object v2, v1, v3

    .line 8
    .line 9
    sget-object v2, Lb9/x;->d:Lb9/x;

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    aput-object v2, v1, v4

    .line 13
    .line 14
    sget-object v2, Lb9/x;->c:Lb9/x;

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    aput-object v2, v1, v5

    .line 18
    .line 19
    invoke-static {v1}, Lc9/j;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sput-object v1, Lb9/w;->y:Ljava/util/List;

    .line 24
    .line 25
    new-array v0, v0, [Lb9/l;

    .line 26
    .line 27
    sget-object v1, Lb9/l;->f:Lb9/l;

    .line 28
    .line 29
    aput-object v1, v0, v3

    .line 30
    .line 31
    sget-object v1, Lb9/l;->g:Lb9/l;

    .line 32
    .line 33
    aput-object v1, v0, v4

    .line 34
    .line 35
    sget-object v1, Lb9/l;->h:Lb9/l;

    .line 36
    .line 37
    aput-object v1, v0, v5

    .line 38
    .line 39
    invoke-static {v0}, Lc9/j;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lb9/w;->z:Ljava/util/List;

    .line 44
    .line 45
    new-instance v0, Lb9/w$a;

    .line 46
    .line 47
    invoke-direct {v0}, Lb9/w$a;-><init>()V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lc9/d;->b:Lc9/d;

    .line 51
    .line 52
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lb9/w;->f:Ljava/util/List;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lb9/w;->g:Ljava/util/List;

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lb9/w;->s:Z

    .line 5
    iput-boolean v0, p0, Lb9/w;->t:Z

    .line 6
    iput-boolean v0, p0, Lb9/w;->u:Z

    const/16 v0, 0x2710

    .line 7
    iput v0, p0, Lb9/w;->v:I

    .line 8
    iput v0, p0, Lb9/w;->w:I

    .line 9
    iput v0, p0, Lb9/w;->x:I

    .line 10
    new-instance v0, Lc9/i;

    invoke-direct {v0}, Lc9/i;-><init>()V

    iput-object v0, p0, Lb9/w;->a:Lc9/i;

    .line 11
    new-instance v0, Lb9/n;

    invoke-direct {v0}, Lb9/n;-><init>()V

    iput-object v0, p0, Lb9/w;->b:Lb9/n;

    return-void
.end method

.method public constructor <init>(Lb9/w;)V
    .locals 3

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lb9/w;->f:Ljava/util/List;

    .line 14
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lb9/w;->g:Ljava/util/List;

    const/4 v2, 0x1

    .line 15
    iput-boolean v2, p0, Lb9/w;->s:Z

    .line 16
    iput-boolean v2, p0, Lb9/w;->t:Z

    .line 17
    iput-boolean v2, p0, Lb9/w;->u:Z

    const/16 v2, 0x2710

    .line 18
    iput v2, p0, Lb9/w;->v:I

    .line 19
    iput v2, p0, Lb9/w;->w:I

    .line 20
    iput v2, p0, Lb9/w;->x:I

    .line 21
    iget-object v2, p1, Lb9/w;->a:Lc9/i;

    iput-object v2, p0, Lb9/w;->a:Lc9/i;

    .line 22
    iget-object v2, p1, Lb9/w;->b:Lb9/n;

    iput-object v2, p0, Lb9/w;->b:Lb9/n;

    .line 23
    iget-object v2, p1, Lb9/w;->c:Ljava/net/Proxy;

    iput-object v2, p0, Lb9/w;->c:Ljava/net/Proxy;

    .line 24
    iget-object v2, p1, Lb9/w;->d:Ljava/util/List;

    iput-object v2, p0, Lb9/w;->d:Ljava/util/List;

    .line 25
    iget-object v2, p1, Lb9/w;->e:Ljava/util/List;

    iput-object v2, p0, Lb9/w;->e:Ljava/util/List;

    .line 26
    iget-object v2, p1, Lb9/w;->f:Ljava/util/List;

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 27
    iget-object v0, p1, Lb9/w;->g:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 28
    iget-object v0, p1, Lb9/w;->h:Ljava/net/ProxySelector;

    iput-object v0, p0, Lb9/w;->h:Ljava/net/ProxySelector;

    .line 29
    iget-object v0, p1, Lb9/w;->i:Ljava/net/CookieHandler;

    iput-object v0, p0, Lb9/w;->i:Ljava/net/CookieHandler;

    .line 30
    iget-object v0, p1, Lb9/w;->k:Lb9/c;

    iput-object v0, p0, Lb9/w;->k:Lb9/c;

    if-eqz v0, :cond_0

    .line 31
    iget-object v0, v0, Lb9/c;->a:Lc9/e;

    goto :goto_0

    :cond_0
    iget-object v0, p1, Lb9/w;->j:Lc9/e;

    :goto_0
    iput-object v0, p0, Lb9/w;->j:Lc9/e;

    .line 32
    iget-object v0, p1, Lb9/w;->l:Ljavax/net/SocketFactory;

    iput-object v0, p0, Lb9/w;->l:Ljavax/net/SocketFactory;

    .line 33
    iget-object v0, p1, Lb9/w;->m:Ljavax/net/ssl/SSLSocketFactory;

    iput-object v0, p0, Lb9/w;->m:Ljavax/net/ssl/SSLSocketFactory;

    .line 34
    iget-object v0, p1, Lb9/w;->n:Ljavax/net/ssl/HostnameVerifier;

    iput-object v0, p0, Lb9/w;->n:Ljavax/net/ssl/HostnameVerifier;

    .line 35
    iget-object v0, p1, Lb9/w;->o:Lb9/g;

    iput-object v0, p0, Lb9/w;->o:Lb9/g;

    .line 36
    iget-object v0, p1, Lb9/w;->p:Lb9/b;

    iput-object v0, p0, Lb9/w;->p:Lb9/b;

    .line 37
    iget-object v0, p1, Lb9/w;->q:Lb9/k;

    iput-object v0, p0, Lb9/w;->q:Lb9/k;

    .line 38
    iget-object v0, p1, Lb9/w;->r:Lb9/o;

    iput-object v0, p0, Lb9/w;->r:Lb9/o;

    .line 39
    iget-boolean v0, p1, Lb9/w;->s:Z

    iput-boolean v0, p0, Lb9/w;->s:Z

    .line 40
    iget-boolean v0, p1, Lb9/w;->t:Z

    iput-boolean v0, p0, Lb9/w;->t:Z

    .line 41
    iget-boolean v0, p1, Lb9/w;->u:Z

    iput-boolean v0, p0, Lb9/w;->u:Z

    .line 42
    iget v0, p1, Lb9/w;->v:I

    iput v0, p0, Lb9/w;->v:I

    .line 43
    iget v0, p1, Lb9/w;->w:I

    iput v0, p0, Lb9/w;->w:I

    .line 44
    iget p1, p1, Lb9/w;->x:I

    iput p1, p0, Lb9/w;->x:I

    return-void
.end method


# virtual methods
.method public A()Lc9/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->j:Lc9/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public B()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lb9/t;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/w;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public C(Lb9/y;)Lb9/e;
    .locals 1

    .line 1
    new-instance v0, Lb9/e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lb9/e;-><init>(Lb9/w;Lb9/y;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public E()Lc9/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->a:Lc9/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public F(Lb9/b;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->p:Lb9/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public G(Lb9/c;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->k:Lb9/c;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lb9/w;->j:Lc9/e;

    .line 5
    .line 6
    return-object p0
.end method

.method public H(Lb9/g;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->o:Lb9/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public I(JLjava/util/concurrent/TimeUnit;)V
    .locals 5

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_4

    .line 6
    .line 7
    if-eqz p3, :cond_3

    .line 8
    .line 9
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    const-wide/32 v3, 0x7fffffff

    .line 14
    .line 15
    .line 16
    cmp-long p3, p1, v3

    .line 17
    .line 18
    if-gtz p3, :cond_2

    .line 19
    .line 20
    cmp-long p3, p1, v0

    .line 21
    .line 22
    if-nez p3, :cond_1

    .line 23
    .line 24
    if-gtz v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string p2, "Timeout too small."

    .line 30
    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    :goto_0
    long-to-int p2, p1

    .line 36
    iput p2, p0, Lb9/w;->v:I

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    const-string p2, "Timeout too large."

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 48
    .line 49
    const-string p2, "unit == null"

    .line 50
    .line 51
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 56
    .line 57
    const-string p2, "timeout < 0"

    .line 58
    .line 59
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public J(Lb9/k;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->q:Lb9/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public K(Ljava/util/List;)Lb9/w;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lb9/l;",
            ">;)",
            "Lb9/w;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lc9/j;->k(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lb9/w;->e:Ljava/util/List;

    .line 6
    .line 7
    return-object p0
.end method

.method public L(Ljava/net/CookieHandler;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->i:Ljava/net/CookieHandler;

    .line 2
    .line 3
    return-object p0
.end method

.method public M(Lb9/n;)Lb9/w;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lb9/w;->b:Lb9/n;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "dispatcher == null"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method

.method public N(Lb9/o;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->r:Lb9/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public O(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lb9/w;->t:Z

    .line 2
    .line 3
    return-void
.end method

.method public P(Z)Lb9/w;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lb9/w;->s:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public Q(Ljavax/net/ssl/HostnameVerifier;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->n:Ljavax/net/ssl/HostnameVerifier;

    .line 2
    .line 3
    return-object p0
.end method

.method public R(Lc9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->j:Lc9/e;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lb9/w;->k:Lb9/c;

    .line 5
    .line 6
    return-void
.end method

.method public S(Ljava/util/List;)Lb9/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lb9/x;",
            ">;)",
            "Lb9/w;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lc9/j;->k(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lb9/x;->c:Lb9/x;

    .line 6
    .line 7
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    sget-object v0, Lb9/x;->b:Lb9/x;

    .line 14
    .line 15
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    invoke-static {p1}, Lc9/j;->k(Ljava/util/List;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lb9/w;->d:Ljava/util/List;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    const-string v0, "protocols must not contain null"

    .line 38
    .line 39
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1

    .line 43
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v2, "protocols must not contain http/1.0: "

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    new-instance v1, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v2, "protocols doesn\'t contain http/1.1: "

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v0
.end method

.method public T(Ljava/net/Proxy;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->c:Ljava/net/Proxy;

    .line 2
    .line 3
    return-object p0
.end method

.method public U(Ljava/net/ProxySelector;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->h:Ljava/net/ProxySelector;

    .line 2
    .line 3
    return-object p0
.end method

.method public V(JLjava/util/concurrent/TimeUnit;)V
    .locals 5

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_4

    .line 6
    .line 7
    if-eqz p3, :cond_3

    .line 8
    .line 9
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    const-wide/32 v3, 0x7fffffff

    .line 14
    .line 15
    .line 16
    cmp-long p3, p1, v3

    .line 17
    .line 18
    if-gtz p3, :cond_2

    .line 19
    .line 20
    cmp-long p3, p1, v0

    .line 21
    .line 22
    if-nez p3, :cond_1

    .line 23
    .line 24
    if-gtz v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string p2, "Timeout too small."

    .line 30
    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    :goto_0
    long-to-int p2, p1

    .line 36
    iput p2, p0, Lb9/w;->w:I

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    const-string p2, "Timeout too large."

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 48
    .line 49
    const-string p2, "unit == null"

    .line 50
    .line 51
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 56
    .line 57
    const-string p2, "timeout < 0"

    .line 58
    .line 59
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public W(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lb9/w;->u:Z

    .line 2
    .line 3
    return-void
.end method

.method public Y(Ljavax/net/SocketFactory;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->l:Ljavax/net/SocketFactory;

    .line 2
    .line 3
    return-object p0
.end method

.method public Z(Ljavax/net/ssl/SSLSocketFactory;)Lb9/w;
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/w;->m:Ljavax/net/ssl/SSLSocketFactory;

    .line 2
    .line 3
    return-object p0
.end method

.method public a(Ljava/lang/Object;)Lb9/w;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb9/w;->l()Lb9/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lb9/n;->a(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public a0(JLjava/util/concurrent/TimeUnit;)V
    .locals 5

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_4

    .line 6
    .line 7
    if-eqz p3, :cond_3

    .line 8
    .line 9
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    const-wide/32 v3, 0x7fffffff

    .line 14
    .line 15
    .line 16
    cmp-long p3, p1, v3

    .line 17
    .line 18
    if-gtz p3, :cond_2

    .line 19
    .line 20
    cmp-long p3, p1, v0

    .line 21
    .line 22
    if-nez p3, :cond_1

    .line 23
    .line 24
    if-gtz v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string p2, "Timeout too small."

    .line 30
    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    :goto_0
    long-to-int p2, p1

    .line 36
    iput p2, p0, Lb9/w;->x:I

    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    const-string p2, "Timeout too large."

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 48
    .line 49
    const-string p2, "unit == null"

    .line 50
    .line 51
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 56
    .line 57
    const-string p2, "timeout < 0"

    .line 58
    .line 59
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public b()Lb9/w;
    .locals 1

    .line 1
    new-instance v0, Lb9/w;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lb9/w;-><init>(Lb9/w;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public c()Lb9/w;
    .locals 2

    .line 1
    new-instance v0, Lb9/w;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lb9/w;-><init>(Lb9/w;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lb9/w;->h:Ljava/net/ProxySelector;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-static {}, Ljava/net/ProxySelector;->getDefault()Ljava/net/ProxySelector;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iput-object v1, v0, Lb9/w;->h:Ljava/net/ProxySelector;

    .line 15
    .line 16
    :cond_0
    iget-object v1, v0, Lb9/w;->i:Ljava/net/CookieHandler;

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-static {}, Ljava/net/CookieHandler;->getDefault()Ljava/net/CookieHandler;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, v0, Lb9/w;->i:Ljava/net/CookieHandler;

    .line 25
    .line 26
    :cond_1
    iget-object v1, v0, Lb9/w;->l:Ljavax/net/SocketFactory;

    .line 27
    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iput-object v1, v0, Lb9/w;->l:Ljavax/net/SocketFactory;

    .line 35
    .line 36
    :cond_2
    iget-object v1, v0, Lb9/w;->m:Ljavax/net/ssl/SSLSocketFactory;

    .line 37
    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0}, Lb9/w;->k()Ljavax/net/ssl/SSLSocketFactory;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, v0, Lb9/w;->m:Ljavax/net/ssl/SSLSocketFactory;

    .line 45
    .line 46
    :cond_3
    iget-object v1, v0, Lb9/w;->n:Ljavax/net/ssl/HostnameVerifier;

    .line 47
    .line 48
    if-nez v1, :cond_4

    .line 49
    .line 50
    sget-object v1, Lg9/d;->a:Lg9/d;

    .line 51
    .line 52
    iput-object v1, v0, Lb9/w;->n:Ljavax/net/ssl/HostnameVerifier;

    .line 53
    .line 54
    :cond_4
    iget-object v1, v0, Lb9/w;->o:Lb9/g;

    .line 55
    .line 56
    if-nez v1, :cond_5

    .line 57
    .line 58
    sget-object v1, Lb9/g;->b:Lb9/g;

    .line 59
    .line 60
    iput-object v1, v0, Lb9/w;->o:Lb9/g;

    .line 61
    .line 62
    :cond_5
    iget-object v1, v0, Lb9/w;->p:Lb9/b;

    .line 63
    .line 64
    if-nez v1, :cond_6

    .line 65
    .line 66
    sget-object v1, Le9/a;->a:Lb9/b;

    .line 67
    .line 68
    iput-object v1, v0, Lb9/w;->p:Lb9/b;

    .line 69
    .line 70
    :cond_6
    iget-object v1, v0, Lb9/w;->q:Lb9/k;

    .line 71
    .line 72
    if-nez v1, :cond_7

    .line 73
    .line 74
    invoke-static {}, Lb9/k;->f()Lb9/k;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iput-object v1, v0, Lb9/w;->q:Lb9/k;

    .line 79
    .line 80
    :cond_7
    iget-object v1, v0, Lb9/w;->d:Ljava/util/List;

    .line 81
    .line 82
    if-nez v1, :cond_8

    .line 83
    .line 84
    sget-object v1, Lb9/w;->y:Ljava/util/List;

    .line 85
    .line 86
    iput-object v1, v0, Lb9/w;->d:Ljava/util/List;

    .line 87
    .line 88
    :cond_8
    iget-object v1, v0, Lb9/w;->e:Ljava/util/List;

    .line 89
    .line 90
    if-nez v1, :cond_9

    .line 91
    .line 92
    sget-object v1, Lb9/w;->z:Ljava/util/List;

    .line 93
    .line 94
    iput-object v1, v0, Lb9/w;->e:Ljava/util/List;

    .line 95
    .line 96
    :cond_9
    iget-object v1, v0, Lb9/w;->r:Lb9/o;

    .line 97
    .line 98
    if-nez v1, :cond_a

    .line 99
    .line 100
    sget-object v1, Lb9/o;->a:Lb9/o;

    .line 101
    .line 102
    iput-object v1, v0, Lb9/w;->r:Lb9/o;

    .line 103
    .line 104
    :cond_a
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lb9/w;->b()Lb9/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Lb9/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->p:Lb9/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Lb9/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->k:Lb9/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Lb9/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->o:Lb9/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()I
    .locals 1

    .line 1
    iget v0, p0, Lb9/w;->v:I

    .line 2
    .line 3
    return v0
.end method

.method public h()Lb9/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->q:Lb9/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lb9/l;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/w;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Ljava/net/CookieHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->i:Ljava/net/CookieHandler;

    .line 2
    .line 3
    return-object v0
.end method

.method public final declared-synchronized k()Ljavax/net/ssl/SSLSocketFactory;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lb9/w;->C:Ljavax/net/ssl/SSLSocketFactory;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    :try_start_1
    const-string v0, "TLS"

    .line 7
    .line 8
    invoke-static {v0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1, v1, v1}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lb9/w;->C:Ljavax/net/ssl/SSLSocketFactory;
    :try_end_1
    .catch Ljava/security/GeneralSecurityException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :catch_0
    :try_start_2
    new-instance v0, Ljava/lang/AssertionError;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 28
    .line 29
    .line 30
    throw v0

    .line 31
    :cond_0
    :goto_0
    sget-object v0, Lb9/w;->C:Ljavax/net/ssl/SSLSocketFactory;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 32
    .line 33
    monitor-exit p0

    .line 34
    return-object v0

    .line 35
    :goto_1
    monitor-exit p0

    .line 36
    throw v0
.end method

.method public l()Lb9/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->b:Lb9/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Lb9/o;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->r:Lb9/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb9/w;->t:Z

    .line 2
    .line 3
    return v0
.end method

.method public o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb9/w;->s:Z

    .line 2
    .line 3
    return v0
.end method

.method public q()Ljavax/net/ssl/HostnameVerifier;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->n:Ljavax/net/ssl/HostnameVerifier;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lb9/x;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/w;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()Ljava/net/Proxy;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->c:Ljava/net/Proxy;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Ljava/net/ProxySelector;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->h:Ljava/net/ProxySelector;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()I
    .locals 1

    .line 1
    iget v0, p0, Lb9/w;->w:I

    .line 2
    .line 3
    return v0
.end method

.method public v()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb9/w;->u:Z

    .line 2
    .line 3
    return v0
.end method

.method public w()Ljavax/net/SocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->l:Ljavax/net/SocketFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Ljavax/net/ssl/SSLSocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/w;->m:Ljavax/net/ssl/SSLSocketFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public y()I
    .locals 1

    .line 1
    iget v0, p0, Lb9/w;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public z()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lb9/t;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/w;->f:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

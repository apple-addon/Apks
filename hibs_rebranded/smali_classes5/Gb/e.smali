.class public LGb/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements Ldb/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LGb/e$c;,
        LGb/e$d;,
        LGb/e$b;
    }
.end annotation


# static fields
.field public static final w:I = 0x89

.field public static final x:[B

.field public static final y:Lorg/slf4j/Logger;


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:I

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LGb/b;",
            "LGb/e$b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LGb/b;",
            ">;"
        }
    .end annotation
.end field

.field public e:I

.field public f:I

.field public g:[B

.field public h:[B

.field public i:Ljava/net/DatagramSocket;

.field public j:Ljava/net/DatagramPacket;

.field public k:Ljava/net/DatagramPacket;

.field public l:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LGb/f;",
            ">;"
        }
    .end annotation
.end field

.field public m:Ljava/lang/Thread;

.field public n:I

.field public o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ldb/u;",
            ">;"
        }
    .end annotation
.end field

.field public p:Ljava/net/InetAddress;

.field public q:Ljava/net/InetAddress;

.field public r:Ldb/d;

.field public s:LGb/g;

.field public t:LGb/a;

.field public u:LGb/b;

.field public v:LGb/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, LGb/e;->x:[B

    .line 8
    .line 9
    const-class v0, LGb/e;

    .line 10
    .line 11
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LGb/e;->y:Lorg/slf4j/Logger;

    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public constructor <init>(ILjava/net/InetAddress;Ldb/d;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LGb/e;->a:Ljava/lang/Object;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, LGb/e;->b:I

    .line 5
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, LGb/e;->c:Ljava/util/Map;

    .line 6
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, LGb/e;->d:Ljava/util/Set;

    .line 7
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, LGb/e;->l:Ljava/util/Map;

    .line 8
    iput v0, p0, LGb/e;->n:I

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LGb/e;->o:Ljava/util/List;

    .line 10
    new-instance v0, LGb/a;

    invoke-direct {v0}, LGb/a;-><init>()V

    iput-object v0, p0, LGb/e;->t:LGb/a;

    .line 11
    iput p1, p0, LGb/e;->e:I

    .line 12
    iput-object p2, p0, LGb/e;->p:Ljava/net/InetAddress;

    .line 13
    iput-object p3, p0, LGb/e;->r:Ldb/d;

    .line 14
    invoke-interface {p3}, Ldb/d;->b()Ldb/i;

    move-result-object p1

    invoke-interface {p1}, Ldb/i;->L()Ljava/net/InetAddress;

    move-result-object p1

    iput-object p1, p0, LGb/e;->q:Ljava/net/InetAddress;

    .line 15
    invoke-interface {p3}, Ldb/d;->b()Ldb/i;

    move-result-object p1

    invoke-interface {p1}, Ldb/i;->x0()I

    move-result p1

    new-array p1, p1, [B

    iput-object p1, p0, LGb/e;->g:[B

    .line 16
    invoke-interface {p3}, Ldb/d;->b()Ldb/i;

    move-result-object p1

    invoke-interface {p1}, Ldb/i;->Q()I

    move-result p1

    new-array p1, p1, [B

    iput-object p1, p0, LGb/e;->h:[B

    .line 17
    new-instance p1, Ljava/net/DatagramPacket;

    iget-object p2, p0, LGb/e;->g:[B

    invoke-interface {p3}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->x0()I

    move-result v0

    iget-object v1, p0, LGb/e;->q:Ljava/net/InetAddress;

    const/16 v2, 0x89

    invoke-direct {p1, p2, v0, v1, v2}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    iput-object p1, p0, LGb/e;->k:Ljava/net/DatagramPacket;

    .line 18
    new-instance p1, Ljava/net/DatagramPacket;

    iget-object p2, p0, LGb/e;->h:[B

    invoke-interface {p3}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->Q()I

    move-result v0

    invoke-direct {p1, p2, v0}, Ljava/net/DatagramPacket;-><init>([BI)V

    iput-object p1, p0, LGb/e;->j:Ljava/net/DatagramPacket;

    .line 19
    invoke-interface {p3}, Ldb/d;->b()Ldb/i;

    move-result-object p1

    invoke-interface {p1}, Ldb/i;->S()Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LGb/e;->o:Ljava/util/List;

    .line 20
    invoke-virtual {p0, p3}, LGb/e;->N(Ldb/d;)V

    return-void
.end method

.method public constructor <init>(Ldb/d;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->F()I

    move-result v0

    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v1

    invoke-interface {v1}, Ldb/i;->K()Ljava/net/InetAddress;

    move-result-object v1

    invoke-direct {p0, v0, v1, p1}, LGb/e;-><init>(ILjava/net/InetAddress;Ldb/d;)V

    return-void
.end method

.method public static O(LGb/e$c;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    move-exception p0

    .line 6
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 7
    .line 8
    .line 9
    :goto_0
    return-void
.end method

.method public static P(Ljava/lang/String;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Character;->isDigit(C)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p0, 0x1

    .line 24
    return p0
.end method

.method public static R(Ljava/lang/Thread;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Thread;->join()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    move-exception p0

    .line 6
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 7
    .line 8
    .line 9
    :goto_0
    return-void
.end method

.method public static X(LGb/e$c;LGb/e$c;)V
    .locals 0

    .line 1
    invoke-static {p0}, LGb/e;->O(LGb/e$c;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, LGb/e;->R(Ljava/lang/Thread;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, LGb/e;->O(LGb/e$c;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, LGb/e;->R(Ljava/lang/Thread;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static Y([Ljava/net/InetAddress;)[LGb/n;
    .locals 4

    .line 1
    array-length v0, p0

    .line 2
    new-array v0, v0, [LGb/n;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    array-length v2, p0

    .line 6
    if-ge v1, v2, :cond_0

    .line 7
    .line 8
    new-instance v2, LGb/n;

    .line 9
    .line 10
    aget-object v3, p0, v1

    .line 11
    .line 12
    invoke-direct {v2, v3}, LGb/n;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    aput-object v2, v0, v1

    .line 16
    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object v0
.end method

.method public static Z([Ldb/s;)[LGb/n;
    .locals 4

    .line 1
    array-length v0, p0

    .line 2
    new-array v0, v0, [LGb/n;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    array-length v2, p0

    .line 6
    if-ge v1, v2, :cond_0

    .line 7
    .line 8
    new-instance v2, LGb/n;

    .line 9
    .line 10
    aget-object v3, p0, v1

    .line 11
    .line 12
    invoke-direct {v2, v3}, LGb/n;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    aput-object v2, v0, v1

    .line 16
    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object v0
.end method


# virtual methods
.method public A()LGb/g;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/e;->s:LGb/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public B()LGb/b;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/e;->s:LGb/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, LGb/g;->a:LGb/b;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return-object v0
.end method

.method public C(Ldb/s;)[LGb/g;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LGb/e;->K(Ldb/s;)[LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, LGb/e;->p([LGb/g;)V
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :catch_0
    nop

    .line 10
    new-instance v0, Ljava/net/UnknownHostException;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "no name with type 0x"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-interface {p1}, Ldb/s;->b()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x2

    .line 27
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-interface {p1}, Ldb/s;->getName()Ldb/t;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v2}, Ldb/t;->getScope()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    invoke-interface {p1}, Ldb/s;->getName()Ldb/t;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v2}, Ldb/t;->getScope()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v3, " with scope "

    .line 65
    .line 66
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, Ldb/s;->getName()Ldb/t;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-interface {v3}, Ldb/t;->getScope()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    goto :goto_1

    .line 85
    :cond_1
    :goto_0
    const-string v2, " with no scope"

    .line 86
    .line 87
    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v2, " for host "

    .line 91
    .line 92
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-interface {p1}, Ldb/b;->e()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-direct {v0, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw v0
.end method

.method public D(Ljava/lang/String;)[LGb/g;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, LGb/e;->H(Ljava/lang/String;ILjava/lang/String;)LGb/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LGb/e;->C(Ldb/s;)[LGb/g;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public E(Ljava/lang/String;ILjava/lang/String;)[LGb/g;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LGb/e;->H(Ljava/lang/String;ILjava/lang/String;)LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LGb/e;->C(Ldb/s;)[LGb/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public F(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)[LGb/g;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    new-instance v0, LGb/b;

    .line 2
    .line 3
    iget-object v1, p0, LGb/e;->r:Ldb/d;

    .line 4
    .line 5
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1, p2, p3}, LGb/b;-><init>(Ldb/i;Ljava/lang/String;ILjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0, p4}, LGb/e;->t(LGb/b;Ljava/net/InetAddress;)[LGb/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public G(Ljava/lang/String;)LGb/g;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, LGb/e;->H(Ljava/lang/String;ILjava/lang/String;)LGb/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public H(Ljava/lang/String;ILjava/lang/String;)LGb/g;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, LGb/e;->I(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)LGb/g;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public I(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)LGb/g;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_c

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_6

    .line 10
    .line 11
    :cond_0
    new-instance v0, LGb/b;

    .line 12
    .line 13
    iget-object v1, p0, LGb/e;->r:Ldb/d;

    .line 14
    .line 15
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1, p1, p2, p3}, LGb/b;-><init>(Ldb/i;Ljava/lang/String;ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    invoke-static {p3}, Ljava/lang/Character;->isDigit(C)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    if-nez p3, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, v0, p4}, LGb/e;->r(LGb/b;Ljava/net/InetAddress;)LGb/g;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    const/4 v1, 0x0

    .line 43
    const/4 v2, 0x0

    .line 44
    const/4 v3, 0x0

    .line 45
    :goto_0
    array-length v4, p3

    .line 46
    if-ge v1, v4, :cond_9

    .line 47
    .line 48
    aget-char v4, p3, v1

    .line 49
    .line 50
    const/16 v5, 0x30

    .line 51
    .line 52
    if-lt v4, v5, :cond_8

    .line 53
    .line 54
    const/16 v6, 0x39

    .line 55
    .line 56
    if-le v4, v6, :cond_2

    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_2
    const/4 v7, 0x0

    .line 60
    :goto_1
    const/16 v8, 0x2e

    .line 61
    .line 62
    if-eq v4, v8, :cond_6

    .line 63
    .line 64
    if-lt v4, v5, :cond_5

    .line 65
    .line 66
    if-le v4, v6, :cond_3

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    mul-int/lit8 v7, v7, 0xa

    .line 70
    .line 71
    add-int/2addr v7, v4

    .line 72
    sub-int/2addr v7, v5

    .line 73
    add-int/lit8 v1, v1, 0x1

    .line 74
    .line 75
    array-length v4, p3

    .line 76
    if-lt v1, v4, :cond_4

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    aget-char v4, p3, v1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    :goto_2
    invoke-virtual {p0, v0, p4}, LGb/e;->r(LGb/b;Ljava/net/InetAddress;)LGb/g;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    return-object p1

    .line 87
    :cond_6
    :goto_3
    const/16 v4, 0xff

    .line 88
    .line 89
    if-le v7, v4, :cond_7

    .line 90
    .line 91
    invoke-virtual {p0, v0, p4}, LGb/e;->r(LGb/b;Ljava/net/InetAddress;)LGb/g;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    return-object p1

    .line 96
    :cond_7
    shl-int/lit8 v3, v3, 0x8

    .line 97
    .line 98
    add-int/2addr v3, v7

    .line 99
    add-int/lit8 v2, v2, 0x1

    .line 100
    .line 101
    add-int/lit8 v1, v1, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_8
    :goto_4
    invoke-virtual {p0, v0, p4}, LGb/e;->r(LGb/b;Ljava/net/InetAddress;)LGb/g;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    return-object p1

    .line 109
    :cond_9
    const/4 p3, 0x4

    .line 110
    if-ne v2, p3, :cond_b

    .line 111
    .line 112
    const-string p3, "."

    .line 113
    .line 114
    invoke-virtual {p1, p3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_a

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_a
    new-instance p1, LGb/g;

    .line 122
    .line 123
    invoke-virtual {p0}, LGb/e;->L()LGb/b;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    invoke-direct {p1, p3, v3, p2, p2}, LGb/g;-><init>(LGb/b;IZI)V

    .line 128
    .line 129
    .line 130
    return-object p1

    .line 131
    :cond_b
    :goto_5
    invoke-virtual {p0, v0, p4}, LGb/e;->r(LGb/b;Ljava/net/InetAddress;)LGb/g;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    return-object p1

    .line 136
    :cond_c
    :goto_6
    invoke-virtual {p0}, LGb/e;->A()LGb/g;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    return-object p1
.end method

.method public J()I
    .locals 3

    .line 1
    iget v0, p0, LGb/e;->n:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, LGb/e;->n:I

    .line 6
    .line 7
    const v2, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v2

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iput v1, p0, LGb/e;->n:I

    .line 14
    .line 15
    :cond_0
    iget v0, p0, LGb/e;->n:I

    .line 16
    .line 17
    return v0
.end method

.method public K(Ldb/s;)[LGb/g;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    new-instance v0, LGb/j;

    .line 2
    .line 3
    iget-object v1, p0, LGb/e;->r:Ldb/d;

    .line 4
    .line 5
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-class v2, LGb/g;

    .line 10
    .line 11
    invoke-interface {p1, v2}, Ldb/b;->a(Ljava/lang/Class;)Ldb/b;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, LGb/g;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, LGb/j;-><init>(Ldb/i;LGb/g;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, LGb/i;

    .line 21
    .line 22
    iget-object v2, p0, LGb/e;->r:Ldb/d;

    .line 23
    .line 24
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    new-instance v3, LGb/b;

    .line 29
    .line 30
    iget-object v4, p0, LGb/e;->r:Ldb/d;

    .line 31
    .line 32
    invoke-interface {v4}, Ldb/d;->b()Ldb/i;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    const/4 v5, 0x0

    .line 37
    const-string v6, "*\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000"

    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    invoke-direct {v3, v4, v6, v7, v5}, LGb/b;-><init>(Ldb/i;Ljava/lang/String;ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v1, v2, v3}, LGb/i;-><init>(Ldb/i;LGb/b;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1}, Ldb/b;->d()Ljava/net/InetAddress;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    iput-object v2, v1, LGb/f;->y:Ljava/net/InetAddress;

    .line 51
    .line 52
    iget-object v2, p0, LGb/e;->r:Ldb/d;

    .line 53
    .line 54
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v2}, Ldb/i;->A0()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    :goto_0
    add-int/lit8 v3, v2, -0x1

    .line 63
    .line 64
    if-lez v2, :cond_2

    .line 65
    .line 66
    :try_start_0
    iget-object v2, p0, LGb/e;->r:Ldb/d;

    .line 67
    .line 68
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v2}, Ldb/i;->b0()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    invoke-virtual {p0, v1, v0, v2}, LGb/e;->T(LGb/f;LGb/f;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    .line 78
    .line 79
    iget-boolean v2, v0, LGb/f;->j:Z

    .line 80
    .line 81
    if-eqz v2, :cond_1

    .line 82
    .line 83
    iget v2, v0, LGb/f;->e:I

    .line 84
    .line 85
    if-nez v2, :cond_1

    .line 86
    .line 87
    iget-object p1, v1, LGb/f;->y:Ljava/net/InetAddress;

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/net/InetAddress;->hashCode()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    :goto_1
    iget-object v1, v0, LGb/j;->a0:[LGb/g;

    .line 94
    .line 95
    array-length v2, v1

    .line 96
    if-ge v7, v2, :cond_0

    .line 97
    .line 98
    aget-object v1, v1, v7

    .line 99
    .line 100
    iget-object v1, v1, LGb/g;->a:LGb/b;

    .line 101
    .line 102
    iput p1, v1, LGb/b;->d:I

    .line 103
    .line 104
    add-int/lit8 v7, v7, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_0
    return-object v1

    .line 108
    :cond_1
    move v2, v3

    .line 109
    goto :goto_0

    .line 110
    :catch_0
    move-exception v0

    .line 111
    sget-object v1, LGb/e;->y:Lorg/slf4j/Logger;

    .line 112
    .line 113
    new-instance v2, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v3, "Failed to send node status request for "

    .line 119
    .line 120
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    new-instance v0, Ljava/net/UnknownHostException;

    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-direct {v0, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v0

    .line 143
    :cond_2
    new-instance v0, Ljava/net/UnknownHostException;

    .line 144
    .line 145
    invoke-interface {p1}, Ldb/b;->f()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-direct {v0, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw v0
.end method

.method public L()LGb/b;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/e;->u:LGb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public M()Ljava/net/InetAddress;
    .locals 2

    .line 1
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/i;->Y()[Ljava/net/InetAddress;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    array-length v0, v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 17
    .line 18
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ldb/i;->Y()[Ljava/net/InetAddress;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget v1, p0, LGb/e;->b:I

    .line 27
    .line 28
    aget-object v0, v0, v1

    .line 29
    .line 30
    :goto_0
    return-object v0
.end method

.method public final N(Ldb/d;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v0, LGb/b;

    .line 4
    .line 5
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x0

    .line 10
    const-string v4, "0.0.0.0"

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-direct {v0, v2, v4, v5, v3}, LGb/b;-><init>(Ldb/i;Ljava/lang/String;ILjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, v1, LGb/e;->u:LGb/b;

    .line 17
    .line 18
    new-instance v0, LGb/g;

    .line 19
    .line 20
    iget-object v2, v1, LGb/e;->u:LGb/b;

    .line 21
    .line 22
    invoke-direct {v0, v2, v5, v5, v5}, LGb/g;-><init>(LGb/b;IZI)V

    .line 23
    .line 24
    .line 25
    iput-object v0, v1, LGb/e;->v:LGb/g;

    .line 26
    .line 27
    iget-object v2, v1, LGb/e;->c:Ljava/util/Map;

    .line 28
    .line 29
    iget-object v3, v1, LGb/e;->u:LGb/b;

    .line 30
    .line 31
    new-instance v4, LGb/e$b;

    .line 32
    .line 33
    const-wide/16 v6, -0x1

    .line 34
    .line 35
    invoke-direct {v4, v3, v0, v6, v7}, LGb/e$b;-><init>(LGb/b;LGb/g;J)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, Ldb/i;->K()Ljava/net/InetAddress;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_0

    .line 50
    .line 51
    :try_start_0
    invoke-static {}, Ljava/net/InetAddress;->getLocalHost()Ljava/net/InetAddress;

    .line 52
    .line 53
    .line 54
    move-result-object v0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    goto :goto_0

    .line 56
    :catch_0
    :try_start_1
    const-string v0, "127.0.0.1"

    .line 57
    .line 58
    invoke-static {v0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 59
    .line 60
    .line 61
    move-result-object v0
    :try_end_1
    .catch Ljava/net/UnknownHostException; {:try_start_1 .. :try_end_1} :catch_1

    .line 62
    goto :goto_0

    .line 63
    :catch_1
    move-exception v0

    .line 64
    new-instance v2, Ldb/x;

    .line 65
    .line 66
    invoke-direct {v2, v0}, Ldb/x;-><init>(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw v2

    .line 70
    :cond_0
    :goto_0
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-interface {v2}, Ldb/i;->E()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    if-eqz v2, :cond_1

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-nez v3, :cond_2

    .line 85
    .line 86
    :cond_1
    invoke-virtual {v0}, Ljava/net/InetAddress;->getAddress()[B

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    new-instance v3, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    const-string v4, "JCIFS"

    .line 96
    .line 97
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const/4 v4, 0x2

    .line 101
    aget-byte v8, v2, v4

    .line 102
    .line 103
    and-int/lit16 v8, v8, 0xff

    .line 104
    .line 105
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v8, "_"

    .line 109
    .line 110
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const/4 v9, 0x3

    .line 114
    aget-byte v2, v2, v9

    .line 115
    .line 116
    and-int/lit16 v2, v2, 0xff

    .line 117
    .line 118
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 125
    .line 126
    .line 127
    move-result-wide v8

    .line 128
    const-wide v10, 0x406fe00000000000L    # 255.0

    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    mul-double v8, v8, v10

    .line 134
    .line 135
    double-to-int v2, v8

    .line 136
    invoke-static {v2, v4}, LNb/e;->c(II)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    :cond_2
    new-instance v3, LGb/b;

    .line 148
    .line 149
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    invoke-interface {v8}, Ldb/i;->N()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    invoke-direct {v3, v4, v2, v5, v8}, LGb/b;-><init>(Ldb/i;Ljava/lang/String;ILjava/lang/String;)V

    .line 162
    .line 163
    .line 164
    new-instance v2, LGb/g;

    .line 165
    .line 166
    invoke-virtual {v0}, Ljava/net/InetAddress;->hashCode()I

    .line 167
    .line 168
    .line 169
    move-result v10

    .line 170
    const/16 v16, 0x0

    .line 171
    .line 172
    sget-object v17, LGb/e;->x:[B

    .line 173
    .line 174
    const/4 v11, 0x0

    .line 175
    const/4 v12, 0x0

    .line 176
    const/4 v13, 0x0

    .line 177
    const/4 v14, 0x0

    .line 178
    const/4 v15, 0x1

    .line 179
    move-object v8, v2

    .line 180
    move-object v9, v3

    .line 181
    invoke-direct/range {v8 .. v17}, LGb/g;-><init>(LGb/b;IZIZZZZ[B)V

    .line 182
    .line 183
    .line 184
    iput-object v2, v1, LGb/e;->s:LGb/g;

    .line 185
    .line 186
    invoke-virtual {v1, v3, v2, v6, v7}, LGb/e;->o(LGb/b;LGb/g;J)V

    .line 187
    .line 188
    .line 189
    return-void
.end method

.method public Q(Ljava/net/InetAddress;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-object v2, p0, LGb/e;->r:Ldb/d;

    .line 6
    .line 7
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v2}, Ldb/i;->Y()[Ljava/net/InetAddress;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    array-length v2, v2

    .line 16
    if-ge v1, v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/net/InetAddress;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-object v3, p0, LGb/e;->r:Ldb/d;

    .line 23
    .line 24
    invoke-interface {v3}, Ldb/d;->b()Ldb/i;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-interface {v3}, Ldb/i;->Y()[Ljava/net/InetAddress;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    aget-object v3, v3, v1

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/net/InetAddress;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-ne v2, v3, :cond_0

    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return v0
.end method

.method public S(Ljava/lang/String;Ljava/net/InetAddress;)[Ldb/s;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    new-instance v7, LGb/e$d;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-direct {v7, v0}, LGb/e$d;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p2}, LGb/e;->Q(Ljava/net/InetAddress;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x1b

    .line 14
    .line 15
    const/16 v3, 0x1b

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 v0, 0x1d

    .line 19
    .line 20
    const/16 v3, 0x1d

    .line 21
    .line 22
    :goto_0
    new-instance v8, LGb/e$c;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    iget-object v6, p0, LGb/e;->r:Ldb/d;

    .line 26
    .line 27
    move-object v0, v8

    .line 28
    move-object v1, v7

    .line 29
    move-object v2, p1

    .line 30
    move-object v5, p2

    .line 31
    invoke-direct/range {v0 .. v6}, LGb/e$c;-><init>(LGb/e$d;Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;Ldb/d;)V

    .line 32
    .line 33
    .line 34
    new-instance v9, LGb/e$c;

    .line 35
    .line 36
    iget-object v6, p0, LGb/e;->r:Ldb/d;

    .line 37
    .line 38
    const/16 v3, 0x20

    .line 39
    .line 40
    move-object v0, v9

    .line 41
    invoke-direct/range {v0 .. v6}, LGb/e$c;-><init>(LGb/e$d;Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;Ldb/d;)V

    .line 42
    .line 43
    .line 44
    const/4 p2, 0x1

    .line 45
    invoke-virtual {v8, p2}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v9, p2}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 49
    .line 50
    .line 51
    :try_start_0
    monitor-enter v7
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    :try_start_1
    invoke-virtual {v8}, Ljava/lang/Thread;->start()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v9}, Ljava/lang/Thread;->start()V

    .line 56
    .line 57
    .line 58
    :goto_1
    iget p2, v7, LGb/e$d;->a:I

    .line 59
    .line 60
    if-lez p2, :cond_1

    .line 61
    .line 62
    invoke-virtual {v8}, LGb/e$c;->a()[Ldb/s;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    if-nez p2, :cond_1

    .line 67
    .line 68
    invoke-virtual {v9}, LGb/e$c;->a()[Ldb/s;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    if-nez p2, :cond_1

    .line 73
    .line 74
    invoke-virtual {v7}, Ljava/lang/Object;->wait()V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catchall_0
    move-exception p2

    .line 79
    goto :goto_2

    .line 80
    :cond_1
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    invoke-static {v8, v9}, LGb/e;->X(LGb/e$c;LGb/e$c;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v8}, LGb/e$c;->a()[Ldb/s;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_2

    .line 89
    .line 90
    invoke-virtual {v8}, LGb/e$c;->a()[Ldb/s;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1

    .line 95
    :cond_2
    invoke-virtual {v9}, LGb/e$c;->a()[Ldb/s;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-eqz p1, :cond_3

    .line 100
    .line 101
    invoke-virtual {v9}, LGb/e$c;->a()[Ldb/s;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    return-object p1

    .line 106
    :cond_3
    invoke-virtual {v8}, LGb/e$c;->b()Ljava/net/UnknownHostException;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    throw p1

    .line 111
    :goto_2
    :try_start_2
    monitor-exit v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 112
    :try_start_3
    throw p2
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0

    .line 113
    :catch_0
    new-instance p2, Ljava/net/UnknownHostException;

    .line 114
    .line 115
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p2
.end method

.method public T(LGb/f;LGb/f;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/i;->Y()[Ljava/net/InetAddress;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    array-length v0, v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    :cond_0
    monitor-enter p2

    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    add-int/lit8 v2, v0, -0x1

    .line 18
    .line 19
    if-lez v0, :cond_6

    .line 20
    .line 21
    :try_start_0
    iget-object v0, p0, LGb/e;->a:Ljava/lang/Object;

    .line 22
    .line 23
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 24
    :try_start_1
    invoke-virtual {p0}, LGb/e;->J()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    iput v3, p1, LGb/f;->c:I

    .line 29
    .line 30
    new-instance v4, Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 33
    .line 34
    .line 35
    :try_start_2
    iget-object v1, p0, LGb/e;->k:Ljava/net/DatagramPacket;

    .line 36
    .line 37
    iget-object v3, p1, LGb/f;->y:Ljava/net/InetAddress;

    .line 38
    .line 39
    invoke-virtual {v1, v3}, Ljava/net/DatagramPacket;->setAddress(Ljava/net/InetAddress;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, LGb/e;->k:Ljava/net/DatagramPacket;

    .line 43
    .line 44
    iget-object v3, p0, LGb/e;->g:[B

    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    invoke-virtual {p1, v3, v5}, LGb/f;->q([BI)I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-virtual {v1, v3}, Ljava/net/DatagramPacket;->setLength(I)V

    .line 52
    .line 53
    .line 54
    iput-boolean v5, p2, LGb/f;->j:Z

    .line 55
    .line 56
    iget-object v1, p0, LGb/e;->l:Ljava/util/Map;

    .line 57
    .line 58
    invoke-interface {v1, v4, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    add-int/lit16 v1, p3, 0x3e8

    .line 62
    .line 63
    invoke-virtual {p0, v1}, LGb/e;->s(I)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, LGb/e;->i:Ljava/net/DatagramSocket;

    .line 67
    .line 68
    iget-object v3, p0, LGb/e;->k:Ljava/net/DatagramPacket;

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V

    .line 71
    .line 72
    .line 73
    sget-object v1, LGb/e;->y:Lorg/slf4j/Logger;

    .line 74
    .line 75
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-eqz v3, :cond_1

    .line 80
    .line 81
    invoke-virtual {p1}, LGb/f;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-interface {v1, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-object v3, p0, LGb/e;->g:[B

    .line 89
    .line 90
    iget-object v6, p0, LGb/e;->k:Ljava/net/DatagramPacket;

    .line 91
    .line 92
    invoke-virtual {v6}, Ljava/net/DatagramPacket;->getLength()I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    invoke-static {v3, v5, v6}, LNb/e;->f([BII)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-interface {v1, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catchall_0
    move-exception p1

    .line 105
    move-object v1, v4

    .line 106
    goto :goto_4

    .line 107
    :cond_1
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 108
    :try_start_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 109
    .line 110
    .line 111
    move-result-wide v0

    .line 112
    :goto_2
    if-lez p3, :cond_3

    .line 113
    .line 114
    int-to-long v6, p3

    .line 115
    invoke-virtual {p2, v6, v7}, Ljava/lang/Object;->wait(J)V

    .line 116
    .line 117
    .line 118
    iget-boolean p3, p2, LGb/f;->j:Z

    .line 119
    .line 120
    if-eqz p3, :cond_2

    .line 121
    .line 122
    iget p3, p1, LGb/f;->s:I

    .line 123
    .line 124
    iget v3, p2, LGb/f;->u:I
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 125
    .line 126
    if-ne p3, v3, :cond_2

    .line 127
    .line 128
    :try_start_4
    iget-object p1, p0, LGb/e;->l:Ljava/util/Map;

    .line 129
    .line 130
    invoke-interface {p1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    monitor-exit p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 134
    return-void

    .line 135
    :catchall_1
    move-exception p1

    .line 136
    goto :goto_8

    .line 137
    :catchall_2
    move-exception p1

    .line 138
    move-object v1, v4

    .line 139
    goto :goto_6

    .line 140
    :catch_0
    move-object v1, v4

    .line 141
    goto :goto_5

    .line 142
    :cond_2
    :try_start_5
    iput-boolean v5, p2, LGb/f;->j:Z

    .line 143
    .line 144
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 145
    .line 146
    .line 147
    move-result-wide v8
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 148
    sub-long/2addr v8, v0

    .line 149
    sub-long/2addr v6, v8

    .line 150
    long-to-int p3, v6

    .line 151
    goto :goto_2

    .line 152
    :cond_3
    :try_start_6
    iget-object v0, p0, LGb/e;->l:Ljava/util/Map;

    .line 153
    .line 154
    invoke-interface {v0, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, LGb/e;->a:Ljava/lang/Object;

    .line 158
    .line 159
    monitor-enter v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 160
    :try_start_7
    iget-object v1, p1, LGb/f;->y:Ljava/net/InetAddress;

    .line 161
    .line 162
    invoke-virtual {p0, v1}, LGb/e;->Q(Ljava/net/InetAddress;)Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    if-nez v1, :cond_4

    .line 167
    .line 168
    monitor-exit v0

    .line 169
    goto :goto_7

    .line 170
    :catchall_3
    move-exception p1

    .line 171
    goto :goto_3

    .line 172
    :cond_4
    iget-object v1, p1, LGb/f;->y:Ljava/net/InetAddress;

    .line 173
    .line 174
    invoke-virtual {p0}, LGb/e;->M()Ljava/net/InetAddress;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    if-ne v1, v3, :cond_5

    .line 179
    .line 180
    invoke-virtual {p0}, LGb/e;->U()Ljava/net/InetAddress;

    .line 181
    .line 182
    .line 183
    :cond_5
    invoke-virtual {p0}, LGb/e;->M()Ljava/net/InetAddress;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    iput-object v1, p1, LGb/f;->y:Ljava/net/InetAddress;

    .line 188
    .line 189
    monitor-exit v0

    .line 190
    move v0, v2

    .line 191
    move-object v1, v4

    .line 192
    goto/16 :goto_0

    .line 193
    .line 194
    :goto_3
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 195
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 196
    :catchall_4
    move-exception p1

    .line 197
    :goto_4
    :try_start_9
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 198
    :try_start_a
    throw p1
    :try_end_a
    .catch Ljava/lang/InterruptedException; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 199
    :catchall_5
    move-exception p1

    .line 200
    goto :goto_6

    .line 201
    :catch_1
    :goto_5
    :try_start_b
    new-instance p1, Ljava/io/InterruptedIOException;

    .line 202
    .line 203
    invoke-direct {p1}, Ljava/io/InterruptedIOException;-><init>()V

    .line 204
    .line 205
    .line 206
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 207
    :goto_6
    :try_start_c
    iget-object p3, p0, LGb/e;->l:Ljava/util/Map;

    .line 208
    .line 209
    invoke-interface {p3, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    throw p1

    .line 213
    :cond_6
    :goto_7
    monitor-exit p2

    .line 214
    return-void

    .line 215
    :goto_8
    monitor-exit p2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 216
    throw p1
.end method

.method public U()Ljava/net/InetAddress;
    .locals 2

    .line 1
    iget v0, p0, LGb/e;->b:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget-object v1, p0, LGb/e;->r:Ldb/d;

    .line 6
    .line 7
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ldb/i;->Y()[Ljava/net/InetAddress;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    array-length v1, v1

    .line 16
    if-ge v0, v1, :cond_0

    .line 17
    .line 18
    iget v0, p0, LGb/e;->b:I

    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    iput v0, p0, LGb/e;->b:I

    .line 25
    .line 26
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 27
    .line 28
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, Ldb/i;->Y()[Ljava/net/InetAddress;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    array-length v0, v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 42
    .line 43
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0}, Ldb/i;->Y()[Ljava/net/InetAddress;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget v1, p0, LGb/e;->b:I

    .line 52
    .line 53
    aget-object v0, v0, v1

    .line 54
    .line 55
    :goto_1
    return-object v0
.end method

.method public V()V
    .locals 3

    .line 1
    iget-object v0, p0, LGb/e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LGb/e;->i:Ljava/net/DatagramSocket;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/net/DatagramSocket;->close()V

    .line 10
    .line 11
    .line 12
    iput-object v2, p0, LGb/e;->i:Ljava/net/DatagramSocket;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    iput-object v2, p0, LGb/e;->m:Ljava/lang/Thread;

    .line 18
    .line 19
    iget-object v1, p0, LGb/e;->l:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 22
    .line 23
    .line 24
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw v1
.end method

.method public final W(LGb/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LGb/e;->d:Ljava/util/Set;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LGb/e;->d:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {v1, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LGb/e;->d:Ljava/util/Set;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 12
    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw p1
.end method

.method public bridge synthetic a()Ldb/s;
    .locals 1

    .line 1
    invoke-virtual {p0}, LGb/e;->A()LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic b(Ljava/lang/String;ILjava/lang/String;)Ldb/s;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LGb/e;->H(Ljava/lang/String;ILjava/lang/String;)LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic c()Ldb/t;
    .locals 1

    .line 1
    invoke-virtual {p0}, LGb/e;->L()LGb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic d(Ldb/s;)[Ldb/s;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/e;->C(Ldb/s;)[LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)[Ldb/s;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LGb/e;->F(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)[LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic f(Ljava/lang/String;)[Ldb/s;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/e;->D(Ljava/lang/String;)[LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic g(Ljava/lang/String;ILjava/lang/String;)[Ldb/s;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LGb/e;->E(Ljava/lang/String;ILjava/lang/String;)[LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic getLocalName()Ldb/t;
    .locals 1

    .line 1
    invoke-virtual {p0}, LGb/e;->B()LGb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic h(Ljava/lang/String;Z)[Ldb/b;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LGb/e;->u(Ljava/lang/String;Z)[LGb/n;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic i(Ljava/lang/String;Z)Ldb/b;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LGb/e;->x(Ljava/lang/String;Z)LGb/n;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic j(Ljava/lang/String;)Ldb/s;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/e;->G(Ljava/lang/String;)LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic k(Ljava/lang/String;)Ldb/b;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/e;->w(Ljava/lang/String;)LGb/n;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)Ldb/s;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LGb/e;->I(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic m(Ldb/s;)[Ldb/s;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LGb/e;->K(Ldb/s;)[LGb/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public n(LGb/b;LGb/g;)V
    .locals 4

    .line 1
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/i;->W()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 15
    .line 16
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ldb/i;->W()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, -0x1

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    iget-object v2, p0, LGb/e;->r:Ldb/d;

    .line 32
    .line 33
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2}, Ldb/i;->W()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    mul-int/lit16 v2, v2, 0x3e8

    .line 42
    .line 43
    int-to-long v2, v2

    .line 44
    add-long/2addr v0, v2

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const-wide/16 v0, -0x1

    .line 47
    .line 48
    :goto_0
    invoke-virtual {p0, p1, p2, v0, v1}, LGb/e;->o(LGb/b;LGb/g;J)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public o(LGb/b;LGb/g;J)V
    .locals 2

    .line 1
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/i;->W()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LGb/e;->c:Ljava/util/Map;

    .line 15
    .line 16
    monitor-enter v0

    .line 17
    :try_start_0
    iget-object v1, p0, LGb/e;->c:Ljava/util/Map;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, LGb/e$b;

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    new-instance v1, LGb/e$b;

    .line 28
    .line 29
    invoke-direct {v1, p1, p2, p3, p4}, LGb/e$b;-><init>(LGb/b;LGb/g;J)V

    .line 30
    .line 31
    .line 32
    iget-object p2, p0, LGb/e;->c:Ljava/util/Map;

    .line 33
    .line 34
    invoke-interface {p2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    iput-object p2, v1, LGb/e$b;->b:LGb/g;

    .line 41
    .line 42
    iput-wide p3, v1, LGb/e$b;->c:J

    .line 43
    .line 44
    :goto_0
    monitor-exit v0

    .line 45
    return-void

    .line 46
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p1
.end method

.method public p([LGb/g;)V
    .locals 7

    .line 1
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/i;->W()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 15
    .line 16
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ldb/i;->W()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, -0x1

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    iget-object v2, p0, LGb/e;->r:Ldb/d;

    .line 32
    .line 33
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-interface {v2}, Ldb/i;->W()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    mul-int/lit16 v2, v2, 0x3e8

    .line 42
    .line 43
    int-to-long v2, v2

    .line 44
    add-long/2addr v0, v2

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const-wide/16 v0, -0x1

    .line 47
    .line 48
    :goto_0
    iget-object v2, p0, LGb/e;->c:Ljava/util/Map;

    .line 49
    .line 50
    monitor-enter v2

    .line 51
    const/4 v3, 0x0

    .line 52
    :goto_1
    :try_start_0
    array-length v4, p1

    .line 53
    if-ge v3, v4, :cond_3

    .line 54
    .line 55
    iget-object v4, p0, LGb/e;->c:Ljava/util/Map;

    .line 56
    .line 57
    aget-object v5, p1, v3

    .line 58
    .line 59
    iget-object v5, v5, LGb/g;->a:LGb/b;

    .line 60
    .line 61
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    check-cast v4, LGb/e$b;

    .line 66
    .line 67
    if-nez v4, :cond_2

    .line 68
    .line 69
    new-instance v4, LGb/e$b;

    .line 70
    .line 71
    aget-object v5, p1, v3

    .line 72
    .line 73
    iget-object v6, v5, LGb/g;->a:LGb/b;

    .line 74
    .line 75
    invoke-direct {v4, v6, v5, v0, v1}, LGb/e$b;-><init>(LGb/b;LGb/g;J)V

    .line 76
    .line 77
    .line 78
    iget-object v5, p0, LGb/e;->c:Ljava/util/Map;

    .line 79
    .line 80
    aget-object v6, p1, v3

    .line 81
    .line 82
    iget-object v6, v6, LGb/g;->a:LGb/b;

    .line 83
    .line 84
    invoke-interface {v5, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    goto :goto_3

    .line 90
    :cond_2
    aget-object v5, p1, v3

    .line 91
    .line 92
    iput-object v5, v4, LGb/e$b;->b:LGb/g;

    .line 93
    .line 94
    iput-wide v0, v4, LGb/e$b;->c:J

    .line 95
    .line 96
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    monitor-exit v2

    .line 100
    return-void

    .line 101
    :goto_3
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    throw p1
.end method

.method public final q(LGb/b;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LGb/e;->d:Ljava/util/Set;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LGb/e;->d:Ljava/util/Set;

    .line 5
    .line 6
    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, LGb/e;->d:Ljava/util/Set;

    .line 13
    .line 14
    invoke-interface {v1, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    monitor-exit v0

    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    :goto_0
    iget-object v1, p0, LGb/e;->d:Ljava/util/Set;

    .line 23
    .line 24
    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    :try_start_1
    iget-object v1, p0, LGb/e;->d:Ljava/util/Set;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception v1

    .line 37
    :try_start_2
    sget-object v2, LGb/e;->y:Lorg/slf4j/Logger;

    .line 38
    .line 39
    const-string v3, "Interrupted"

    .line 40
    .line 41
    invoke-interface {v2, v3, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 46
    invoke-virtual {p0, p1}, LGb/e;->y(LGb/b;)LGb/g;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    iget-object v1, p0, LGb/e;->d:Ljava/util/Set;

    .line 53
    .line 54
    monitor-enter v1

    .line 55
    :try_start_3
    iget-object v2, p0, LGb/e;->d:Ljava/util/Set;

    .line 56
    .line 57
    invoke-interface {v2, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    monitor-exit v1

    .line 61
    goto :goto_1

    .line 62
    :catchall_1
    move-exception p1

    .line 63
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 64
    throw p1

    .line 65
    :cond_2
    :goto_1
    return-object v0

    .line 66
    :goto_2
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 67
    throw p1
.end method

.method public r(LGb/b;Ljava/net/InetAddress;)LGb/g;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    iget v0, p1, LGb/b;->c:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, LGb/e;->q:Ljava/net/InetAddress;

    .line 10
    .line 11
    :cond_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/net/InetAddress;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    :goto_0
    iput v0, p1, LGb/b;->d:I

    .line 20
    .line 21
    invoke-virtual {p0, p1}, LGb/e;->y(LGb/b;)LGb/g;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0, p1}, LGb/e;->q(LGb/b;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, LGb/g;

    .line 32
    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    :try_start_0
    invoke-virtual {p0, p1, p2}, LGb/e;->v(LGb/b;Ljava/net/InetAddress;)LGb/g;

    .line 36
    .line 37
    .line 38
    move-result-object v0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    :goto_1
    invoke-virtual {p0, p1, v0}, LGb/e;->n(LGb/b;LGb/g;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1}, LGb/e;->W(LGb/b;)V

    .line 43
    .line 44
    .line 45
    goto :goto_3

    .line 46
    :catchall_0
    move-exception p2

    .line 47
    goto :goto_2

    .line 48
    :catch_0
    :try_start_1
    iget-object v0, p0, LGb/e;->v:LGb/g;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :goto_2
    invoke-virtual {p0, p1, v0}, LGb/e;->n(LGb/b;LGb/g;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p1}, LGb/e;->W(LGb/b;)V

    .line 55
    .line 56
    .line 57
    throw p2

    .line 58
    :cond_2
    :goto_3
    iget-object p2, p0, LGb/e;->v:LGb/g;

    .line 59
    .line 60
    if-eq v0, p2, :cond_3

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_3
    new-instance p2, Ljava/net/UnknownHostException;

    .line 64
    .line 65
    invoke-virtual {p1}, LGb/b;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p2
.end method

.method public run()V
    .locals 5

    .line 1
    :cond_0
    :goto_0
    :try_start_0
    iget-object v0, p0, LGb/e;->m:Ljava/lang/Thread;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-ne v0, v1, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, LGb/e;->j:Ljava/net/DatagramPacket;

    .line 10
    .line 11
    iget-object v1, p0, LGb/e;->r:Ldb/d;

    .line 12
    .line 13
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ldb/i;->Q()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/net/DatagramPacket;->setLength(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LGb/e;->i:Ljava/net/DatagramSocket;

    .line 25
    .line 26
    iget v1, p0, LGb/e;->f:I

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LGb/e;->i:Ljava/net/DatagramSocket;

    .line 32
    .line 33
    iget-object v1, p0, LGb/e;->j:Ljava/net/DatagramPacket;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    .line 36
    .line 37
    .line 38
    sget-object v0, LGb/e;->y:Lorg/slf4j/Logger;

    .line 39
    .line 40
    const-string v1, "NetBIOS: new data read from socket"

    .line 41
    .line 42
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, LGb/e;->h:[B

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-static {v1, v2}, LGb/f;->e([BI)I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    iget-object v3, p0, LGb/e;->l:Ljava/util/Map;

    .line 53
    .line 54
    new-instance v4, Ljava/lang/Integer;

    .line 55
    .line 56
    invoke-direct {v4, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, LGb/f;

    .line 64
    .line 65
    if-eqz v1, :cond_0

    .line 66
    .line 67
    iget-boolean v3, v1, LGb/f;->j:Z

    .line 68
    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    monitor-enter v1
    :try_end_0
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 73
    :try_start_1
    iget-object v3, p0, LGb/e;->h:[B

    .line 74
    .line 75
    invoke-virtual {v1, v3, v2}, LGb/f;->i([BI)I

    .line 76
    .line 77
    .line 78
    const/4 v3, 0x1

    .line 79
    iput-boolean v3, v1, LGb/f;->j:Z

    .line 80
    .line 81
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_2

    .line 86
    .line 87
    invoke-virtual {v1}, LGb/f;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-interface {v0, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v3, p0, LGb/e;->h:[B

    .line 95
    .line 96
    iget-object v4, p0, LGb/e;->j:Ljava/net/DatagramPacket;

    .line 97
    .line 98
    invoke-virtual {v4}, Ljava/net/DatagramPacket;->getLength()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-static {v3, v2, v4}, LNb/e;->f([BII)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :catchall_0
    move-exception v0

    .line 111
    goto :goto_2

    .line 112
    :cond_2
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Object;->notify()V

    .line 113
    .line 114
    .line 115
    monitor-exit v1

    .line 116
    goto :goto_0

    .line 117
    :goto_2
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 118
    :try_start_2
    throw v0
    :try_end_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 119
    :catchall_1
    move-exception v0

    .line 120
    goto :goto_7

    .line 121
    :catch_0
    move-exception v0

    .line 122
    goto :goto_4

    .line 123
    :catch_1
    move-exception v0

    .line 124
    goto :goto_5

    .line 125
    :cond_3
    :goto_3
    invoke-virtual {p0}, LGb/e;->V()V

    .line 126
    .line 127
    .line 128
    goto :goto_6

    .line 129
    :goto_4
    :try_start_3
    sget-object v1, LGb/e;->y:Lorg/slf4j/Logger;

    .line 130
    .line 131
    const-string v2, "Uncaught exception in NameServiceClient"

    .line 132
    .line 133
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    goto :goto_3

    .line 137
    :goto_5
    sget-object v1, LGb/e;->y:Lorg/slf4j/Logger;

    .line 138
    .line 139
    const-string v2, "Socket timeout"

    .line 140
    .line 141
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :goto_6
    return-void

    .line 146
    :goto_7
    invoke-virtual {p0}, LGb/e;->V()V

    .line 147
    .line 148
    .line 149
    throw v0
.end method

.method public s(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LGb/e;->f:I

    .line 3
    .line 4
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 5
    .line 6
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ldb/i;->Z()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 17
    .line 18
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ldb/i;->Z()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iput p1, p0, LGb/e;->f:I

    .line 31
    .line 32
    :cond_0
    iget-object p1, p0, LGb/e;->i:Ljava/net/DatagramSocket;

    .line 33
    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    new-instance p1, Ljava/net/DatagramSocket;

    .line 37
    .line 38
    iget v0, p0, LGb/e;->e:I

    .line 39
    .line 40
    iget-object v1, p0, LGb/e;->p:Ljava/net/InetAddress;

    .line 41
    .line 42
    invoke-direct {p1, v0, v1}, Ljava/net/DatagramSocket;-><init>(ILjava/net/InetAddress;)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LGb/e;->i:Ljava/net/DatagramSocket;

    .line 46
    .line 47
    new-instance p1, Ljava/lang/Thread;

    .line 48
    .line 49
    const-string v0, "JCIFS-NameServiceClient"

    .line 50
    .line 51
    invoke-direct {p1, p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, LGb/e;->m:Ljava/lang/Thread;

    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, LGb/e;->m:Ljava/lang/Thread;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

.method public t(LGb/b;Ljava/net/InetAddress;)[LGb/g;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const-string v0, "Failed to send nameservice request for "

    .line 2
    .line 3
    iget-object v1, p0, LGb/e;->r:Ldb/d;

    .line 4
    .line 5
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, LGb/c;

    .line 10
    .line 11
    invoke-direct {v2, v1, p1}, LGb/c;-><init>(Ldb/i;LGb/b;)V

    .line 12
    .line 13
    .line 14
    new-instance v3, LGb/d;

    .line 15
    .line 16
    invoke-direct {v3, v1}, LGb/d;-><init>(Ldb/i;)V

    .line 17
    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, LGb/e;->M()Ljava/net/InetAddress;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :goto_0
    iput-object p2, v2, LGb/f;->y:Ljava/net/InetAddress;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    const/4 v5, 0x1

    .line 30
    if-nez p2, :cond_1

    .line 31
    .line 32
    const/4 p2, 0x1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_1
    iput-boolean p2, v2, LGb/f;->p:Z

    .line 36
    .line 37
    if-eqz p2, :cond_2

    .line 38
    .line 39
    iget-object p2, p0, LGb/e;->q:Ljava/net/InetAddress;

    .line 40
    .line 41
    iput-object p2, v2, LGb/f;->y:Ljava/net/InetAddress;

    .line 42
    .line 43
    invoke-interface {v1}, Ldb/i;->A0()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    iput-boolean v4, v2, LGb/f;->p:Z

    .line 49
    .line 50
    :goto_2
    :try_start_0
    invoke-interface {v1}, Ldb/i;->b0()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    invoke-virtual {p0, v2, v3, p2}, LGb/e;->T(LGb/f;LGb/f;I)V
    :try_end_0
    .catch Ljava/io/InterruptedIOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    iget-boolean p2, v3, LGb/f;->j:Z

    .line 58
    .line 59
    if-eqz p2, :cond_3

    .line 60
    .line 61
    iget p2, v3, LGb/f;->e:I

    .line 62
    .line 63
    if-nez p2, :cond_3

    .line 64
    .line 65
    iget-object p1, v3, LGb/f;->b:[LGb/g;

    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_3
    add-int/lit8 v5, v5, -0x1

    .line 69
    .line 70
    if-lez v5, :cond_4

    .line 71
    .line 72
    iget-boolean p2, v2, LGb/f;->p:Z

    .line 73
    .line 74
    if-eqz p2, :cond_4

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_4
    new-instance p2, Ljava/net/UnknownHostException;

    .line 78
    .line 79
    iget-object p1, p1, LGb/b;->a:Ljava/lang/String;

    .line 80
    .line 81
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p2

    .line 85
    :catch_0
    move-exception p2

    .line 86
    goto :goto_3

    .line 87
    :catch_1
    move-exception p2

    .line 88
    goto :goto_4

    .line 89
    :goto_3
    sget-object v1, LGb/e;->y:Lorg/slf4j/Logger;

    .line 90
    .line 91
    new-instance v2, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    iget-object v0, p1, LGb/b;->a:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-interface {v1, v0, p2}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 109
    .line 110
    .line 111
    new-instance p2, Ljava/net/UnknownHostException;

    .line 112
    .line 113
    iget-object p1, p1, LGb/b;->a:Ljava/lang/String;

    .line 114
    .line 115
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p2

    .line 119
    :goto_4
    sget-object v1, LGb/e;->y:Lorg/slf4j/Logger;

    .line 120
    .line 121
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_5

    .line 126
    .line 127
    new-instance v2, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget-object v0, p1, LGb/b;->a:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-interface {v1, v0, p2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 145
    .line 146
    .line 147
    :cond_5
    new-instance p2, Ljava/net/UnknownHostException;

    .line 148
    .line 149
    iget-object p1, p1, LGb/b;->a:Ljava/lang/String;

    .line 150
    .line 151
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw p2
.end method

.method public u(Ljava/lang/String;Z)[LGb/n;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_10

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_10

    .line 10
    .line 11
    invoke-static {p1}, LGb/n;->p(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    new-instance p2, LGb/n;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, LGb/e;->G(Ljava/lang/String;)LGb/g;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p2, p1}, LGb/n;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-array p1, v1, [LGb/n;

    .line 27
    .line 28
    aput-object p2, p1, v0

    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_0
    sget-object v2, LGb/e;->y:Lorg/slf4j/Logger;

    .line 32
    .line 33
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    new-instance v3, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v4, "Resolver order is "

    .line 45
    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v4, p0, LGb/e;->r:Ldb/d;

    .line 50
    .line 51
    invoke-interface {v4}, Ldb/d;->b()Ldb/i;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v4}, Ldb/i;->S()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-object v2, p0, LGb/e;->r:Ldb/d;

    .line 70
    .line 71
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v2}, Ldb/i;->S()Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_f

    .line 88
    .line 89
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Ldb/u;

    .line 94
    .line 95
    :try_start_0
    sget-object v4, LGb/e$a;->a:[I

    .line 96
    .line 97
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    aget v4, v4, v5

    .line 102
    .line 103
    const/4 v5, 0x3

    .line 104
    const/4 v6, 0x2

    .line 105
    if-eq v4, v1, :cond_c

    .line 106
    .line 107
    const/4 v7, 0x0

    .line 108
    const/16 v8, 0x20

    .line 109
    .line 110
    const/16 v9, 0xf

    .line 111
    .line 112
    if-eq v4, v6, :cond_9

    .line 113
    .line 114
    if-eq v4, v5, :cond_6

    .line 115
    .line 116
    const/4 v5, 0x4

    .line 117
    if-ne v4, v5, :cond_5

    .line 118
    .line 119
    invoke-static {p1}, LGb/e;->P(Ljava/lang/String;)Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-nez v4, :cond_4

    .line 124
    .line 125
    invoke-static {p1}, Ljava/net/InetAddress;->getAllByName(Ljava/lang/String;)[Ljava/net/InetAddress;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-static {v4}, LGb/e;->Y([Ljava/net/InetAddress;)[LGb/n;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    sget-object v5, LGb/e;->y:Lorg/slf4j/Logger;

    .line 134
    .line 135
    invoke-interface {v5}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-eqz v6, :cond_3

    .line 140
    .line 141
    const-string v6, "Resolved \'{}\' to {} using DNS"

    .line 142
    .line 143
    invoke-static {v4}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-interface {v5, v6, p1, v7}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :catch_0
    move-exception v4

    .line 152
    goto/16 :goto_3

    .line 153
    .line 154
    :cond_3
    :goto_1
    return-object v4

    .line 155
    :cond_4
    new-instance v4, Ljava/net/UnknownHostException;

    .line 156
    .line 157
    invoke-direct {v4, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v4

    .line 161
    :cond_5
    new-instance v4, Ljava/net/UnknownHostException;

    .line 162
    .line 163
    invoke-direct {v4, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw v4

    .line 167
    :cond_6
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    if-le v4, v9, :cond_7

    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_7
    if-eqz p2, :cond_8

    .line 175
    .line 176
    iget-object v4, p0, LGb/e;->r:Ldb/d;

    .line 177
    .line 178
    invoke-interface {v4}, Ldb/d;->b()Ldb/i;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-interface {v4}, Ldb/i;->L()Ljava/net/InetAddress;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {p0, p1, v4}, LGb/e;->S(Ljava/lang/String;Ljava/net/InetAddress;)[Ldb/s;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    goto :goto_2

    .line 191
    :cond_8
    iget-object v4, p0, LGb/e;->r:Ldb/d;

    .line 192
    .line 193
    invoke-interface {v4}, Ldb/d;->b()Ldb/i;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    invoke-interface {v4}, Ldb/i;->L()Ljava/net/InetAddress;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    invoke-virtual {p0, p1, v8, v7, v4}, LGb/e;->F(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)[LGb/g;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    goto :goto_2

    .line 206
    :cond_9
    const-string v4, "\u0001\u0002__MSBROWSE__\u0002"

    .line 207
    .line 208
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    if-nez v4, :cond_2

    .line 213
    .line 214
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    if-le v4, v9, :cond_a

    .line 219
    .line 220
    goto/16 :goto_0

    .line 221
    .line 222
    :cond_a
    if-eqz p2, :cond_b

    .line 223
    .line 224
    invoke-virtual {p0}, LGb/e;->M()Ljava/net/InetAddress;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    invoke-virtual {p0, p1, v4}, LGb/e;->S(Ljava/lang/String;Ljava/net/InetAddress;)[Ldb/s;

    .line 229
    .line 230
    .line 231
    move-result-object v4

    .line 232
    goto :goto_2

    .line 233
    :cond_b
    invoke-virtual {p0}, LGb/e;->M()Ljava/net/InetAddress;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    invoke-virtual {p0, p1, v8, v7, v4}, LGb/e;->F(Ljava/lang/String;ILjava/lang/String;Ljava/net/InetAddress;)[LGb/g;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    goto :goto_2

    .line 242
    :cond_c
    invoke-virtual {p0}, LGb/e;->z()LGb/a;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    iget-object v7, p0, LGb/e;->r:Ldb/d;

    .line 247
    .line 248
    invoke-virtual {v4, p1, v7}, LGb/a;->b(Ljava/lang/String;Ldb/d;)LGb/g;

    .line 249
    .line 250
    .line 251
    move-result-object v4

    .line 252
    if-nez v4, :cond_d

    .line 253
    .line 254
    goto/16 :goto_0

    .line 255
    .line 256
    :cond_d
    new-array v7, v1, [Ldb/s;

    .line 257
    .line 258
    aput-object v4, v7, v0

    .line 259
    .line 260
    move-object v4, v7

    .line 261
    :goto_2
    if-eqz v4, :cond_2

    .line 262
    .line 263
    sget-object v7, LGb/e;->y:Lorg/slf4j/Logger;

    .line 264
    .line 265
    invoke-interface {v7}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 266
    .line 267
    .line 268
    move-result v8

    .line 269
    if-eqz v8, :cond_e

    .line 270
    .line 271
    const-string v8, "Resolved \'{}\' to addrs {} via {}"

    .line 272
    .line 273
    new-array v5, v5, [Ljava/lang/Object;

    .line 274
    .line 275
    aput-object p1, v5, v0

    .line 276
    .line 277
    invoke-static {v4}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v9

    .line 281
    aput-object v9, v5, v1

    .line 282
    .line 283
    aput-object v3, v5, v6

    .line 284
    .line 285
    invoke-interface {v7, v8, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    :cond_e
    invoke-static {v4}, LGb/e;->Z([Ldb/s;)[LGb/n;

    .line 289
    .line 290
    .line 291
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 292
    return-object p1

    .line 293
    :goto_3
    sget-object v5, LGb/e;->y:Lorg/slf4j/Logger;

    .line 294
    .line 295
    const-string v6, "Resolving {} via {} failed:"

    .line 296
    .line 297
    invoke-interface {v5, v6, p1, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    const-string v3, "Exception is"

    .line 301
    .line 302
    invoke-interface {v5, v3, v4}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 303
    .line 304
    .line 305
    goto/16 :goto_0

    .line 306
    .line 307
    :cond_f
    new-instance p2, Ljava/net/UnknownHostException;

    .line 308
    .line 309
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    throw p2

    .line 313
    :cond_10
    new-instance p1, Ljava/net/UnknownHostException;

    .line 314
    .line 315
    invoke-direct {p1}, Ljava/net/UnknownHostException;-><init>()V

    .line 316
    .line 317
    .line 318
    throw p1
.end method

.method public v(LGb/b;Ljava/net/InetAddress;)LGb/g;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    new-instance v0, LGb/c;

    .line 2
    .line 3
    iget-object v1, p0, LGb/e;->r:Ldb/d;

    .line 4
    .line 5
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1, p1}, LGb/c;-><init>(Ldb/i;LGb/b;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, LGb/d;

    .line 13
    .line 14
    iget-object v2, p0, LGb/e;->r:Ldb/d;

    .line 15
    .line 16
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-direct {v1, v2}, LGb/d;-><init>(Ldb/i;)V

    .line 21
    .line 22
    .line 23
    const-string v2, "Failed to send nameservice request for "

    .line 24
    .line 25
    const/4 v3, 0x3

    .line 26
    const/4 v4, 0x1

    .line 27
    const/4 v5, 0x0

    .line 28
    if-eqz p2, :cond_4

    .line 29
    .line 30
    iput-object p2, v0, LGb/f;->y:Ljava/net/InetAddress;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/net/InetAddress;->getAddress()[B

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    aget-byte v3, v6, v3

    .line 37
    .line 38
    const/4 v6, -0x1

    .line 39
    if-ne v3, v6, :cond_0

    .line 40
    .line 41
    const/4 v5, 0x1

    .line 42
    :cond_0
    iput-boolean v5, v0, LGb/f;->p:Z

    .line 43
    .line 44
    iget-object v3, p0, LGb/e;->r:Ldb/d;

    .line 45
    .line 46
    invoke-interface {v3}, Ldb/d;->b()Ldb/i;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-interface {v3}, Ldb/i;->A0()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    :goto_0
    :try_start_0
    iget-object v5, p0, LGb/e;->r:Ldb/d;

    .line 55
    .line 56
    invoke-interface {v5}, Ldb/d;->b()Ldb/i;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-interface {v5}, Ldb/i;->b0()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    invoke-virtual {p0, v0, v1, v5}, LGb/e;->T(LGb/f;LGb/f;I)V
    :try_end_0
    .catch Ljava/io/InterruptedIOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    .line 67
    iget-boolean v5, v1, LGb/f;->j:Z

    .line 68
    .line 69
    if-eqz v5, :cond_1

    .line 70
    .line 71
    iget v5, v1, LGb/f;->e:I

    .line 72
    .line 73
    if-nez v5, :cond_1

    .line 74
    .line 75
    iget-object p1, v1, LGb/f;->b:[LGb/g;

    .line 76
    .line 77
    array-length v0, p1

    .line 78
    sub-int/2addr v0, v4

    .line 79
    aget-object p1, p1, v0

    .line 80
    .line 81
    iget-object p1, p1, LGb/g;->a:LGb/b;

    .line 82
    .line 83
    invoke-virtual {p2}, Ljava/net/InetAddress;->hashCode()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    iput p2, p1, LGb/b;->d:I

    .line 88
    .line 89
    iget-object p1, v1, LGb/f;->b:[LGb/g;

    .line 90
    .line 91
    aget-object p1, p1, v0

    .line 92
    .line 93
    return-object p1

    .line 94
    :cond_1
    add-int/2addr v3, v6

    .line 95
    if-lez v3, :cond_2

    .line 96
    .line 97
    iget-boolean v5, v0, LGb/f;->p:Z

    .line 98
    .line 99
    if-eqz v5, :cond_2

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_2
    new-instance p2, Ljava/net/UnknownHostException;

    .line 103
    .line 104
    iget-object p1, p1, LGb/b;->a:Ljava/lang/String;

    .line 105
    .line 106
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p2

    .line 110
    :catch_0
    move-exception p2

    .line 111
    goto :goto_1

    .line 112
    :catch_1
    move-exception p2

    .line 113
    goto :goto_2

    .line 114
    :goto_1
    sget-object v0, LGb/e;->y:Lorg/slf4j/Logger;

    .line 115
    .line 116
    new-instance v1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    iget-object v2, p1, LGb/b;->a:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-interface {v0, v1, p2}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    new-instance p2, Ljava/net/UnknownHostException;

    .line 137
    .line 138
    iget-object p1, p1, LGb/b;->a:Ljava/lang/String;

    .line 139
    .line 140
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p2

    .line 144
    :goto_2
    sget-object v0, LGb/e;->y:Lorg/slf4j/Logger;

    .line 145
    .line 146
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_3

    .line 151
    .line 152
    new-instance v1, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    const-string v2, "Timeout waiting for response "

    .line 158
    .line 159
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    iget-object v2, p1, LGb/b;->a:Ljava/lang/String;

    .line 163
    .line 164
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v0, v1, p2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 172
    .line 173
    .line 174
    :cond_3
    new-instance p2, Ljava/net/UnknownHostException;

    .line 175
    .line 176
    iget-object p1, p1, LGb/b;->a:Ljava/lang/String;

    .line 177
    .line 178
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p2

    .line 182
    :cond_4
    iget-object p2, p0, LGb/e;->o:Ljava/util/List;

    .line 183
    .line 184
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    :cond_5
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-eqz v6, :cond_b

    .line 193
    .line 194
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    check-cast v6, Ldb/u;

    .line 199
    .line 200
    :try_start_1
    sget-object v7, LGb/e$a;->a:[I

    .line 201
    .line 202
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 203
    .line 204
    .line 205
    move-result v8

    .line 206
    aget v7, v7, v8

    .line 207
    .line 208
    if-eq v7, v4, :cond_a

    .line 209
    .line 210
    const/4 v8, 0x2

    .line 211
    if-eq v7, v8, :cond_6

    .line 212
    .line 213
    if-eq v7, v3, :cond_6

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_6
    sget-object v7, Ldb/u;->a:Ldb/u;

    .line 217
    .line 218
    if-ne v6, v7, :cond_7

    .line 219
    .line 220
    iget-object v7, p1, LGb/b;->a:Ljava/lang/String;

    .line 221
    .line 222
    const-string v8, "\u0001\u0002__MSBROWSE__\u0002"

    .line 223
    .line 224
    if-eq v7, v8, :cond_7

    .line 225
    .line 226
    iget v7, p1, LGb/b;->c:I

    .line 227
    .line 228
    const/16 v8, 0x1d

    .line 229
    .line 230
    if-eq v7, v8, :cond_7

    .line 231
    .line 232
    invoke-virtual {p0}, LGb/e;->M()Ljava/net/InetAddress;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    iput-object v7, v0, LGb/f;->y:Ljava/net/InetAddress;

    .line 237
    .line 238
    iput-boolean v5, v0, LGb/f;->p:Z

    .line 239
    .line 240
    goto :goto_4

    .line 241
    :catch_2
    move-exception v6

    .line 242
    goto :goto_6

    .line 243
    :cond_7
    iget-object v7, p0, LGb/e;->q:Ljava/net/InetAddress;

    .line 244
    .line 245
    iput-object v7, v0, LGb/f;->y:Ljava/net/InetAddress;

    .line 246
    .line 247
    iput-boolean v4, v0, LGb/f;->p:Z

    .line 248
    .line 249
    :goto_4
    iget-object v7, p0, LGb/e;->r:Ldb/d;

    .line 250
    .line 251
    invoke-interface {v7}, Ldb/d;->b()Ldb/i;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    invoke-interface {v7}, Ldb/i;->A0()I

    .line 256
    .line 257
    .line 258
    move-result v7
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2

    .line 259
    :goto_5
    add-int/lit8 v8, v7, -0x1

    .line 260
    .line 261
    if-lez v7, :cond_5

    .line 262
    .line 263
    :try_start_2
    iget-object v7, p0, LGb/e;->r:Ldb/d;

    .line 264
    .line 265
    invoke-interface {v7}, Ldb/d;->b()Ldb/i;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    invoke-interface {v7}, Ldb/i;->b0()I

    .line 270
    .line 271
    .line 272
    move-result v7

    .line 273
    invoke-virtual {p0, v0, v1, v7}, LGb/e;->T(LGb/f;LGb/f;I)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3

    .line 274
    .line 275
    .line 276
    :try_start_3
    iget-boolean v7, v1, LGb/f;->j:Z

    .line 277
    .line 278
    if-eqz v7, :cond_8

    .line 279
    .line 280
    iget v7, v1, LGb/f;->e:I

    .line 281
    .line 282
    if-nez v7, :cond_8

    .line 283
    .line 284
    iget-object v6, v1, LGb/f;->b:[LGb/g;

    .line 285
    .line 286
    aget-object v6, v6, v5

    .line 287
    .line 288
    iget-object v6, v6, LGb/g;->a:LGb/b;

    .line 289
    .line 290
    iget-object v7, v0, LGb/f;->y:Ljava/net/InetAddress;

    .line 291
    .line 292
    invoke-virtual {v7}, Ljava/net/InetAddress;->hashCode()I

    .line 293
    .line 294
    .line 295
    move-result v7

    .line 296
    iput v7, v6, LGb/b;->d:I

    .line 297
    .line 298
    iget-object v6, v1, LGb/f;->b:[LGb/g;

    .line 299
    .line 300
    aget-object p1, v6, v5

    .line 301
    .line 302
    return-object p1

    .line 303
    :cond_8
    sget-object v7, Ldb/u;->a:Ldb/u;

    .line 304
    .line 305
    if-ne v6, v7, :cond_9

    .line 306
    .line 307
    goto :goto_3

    .line 308
    :cond_9
    move v7, v8

    .line 309
    goto :goto_5

    .line 310
    :catch_3
    move-exception v6

    .line 311
    sget-object v7, LGb/e;->y:Lorg/slf4j/Logger;

    .line 312
    .line 313
    new-instance v8, Ljava/lang/StringBuilder;

    .line 314
    .line 315
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    iget-object v9, p1, LGb/b;->a:Ljava/lang/String;

    .line 322
    .line 323
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v8

    .line 330
    invoke-interface {v7, v8, v6}, Lorg/slf4j/Logger;->info(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 331
    .line 332
    .line 333
    new-instance v6, Ljava/net/UnknownHostException;

    .line 334
    .line 335
    iget-object v7, p1, LGb/b;->a:Ljava/lang/String;

    .line 336
    .line 337
    invoke-direct {v6, v7}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    throw v6

    .line 341
    :cond_a
    iget-object v6, p0, LGb/e;->t:LGb/a;

    .line 342
    .line 343
    iget-object v7, p0, LGb/e;->r:Ldb/d;

    .line 344
    .line 345
    invoke-virtual {v6, p1, v7}, LGb/a;->a(LGb/b;Ldb/d;)LGb/g;

    .line 346
    .line 347
    .line 348
    move-result-object v6

    .line 349
    if-eqz v6, :cond_5

    .line 350
    .line 351
    iget-object v7, v6, LGb/g;->a:LGb/b;

    .line 352
    .line 353
    iput v5, v7, LGb/b;->d:I
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 354
    .line 355
    return-object v6

    .line 356
    :goto_6
    sget-object v7, LGb/e;->y:Lorg/slf4j/Logger;

    .line 357
    .line 358
    const-string v8, "Failed to lookup name"

    .line 359
    .line 360
    invoke-interface {v7, v8, v6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 361
    .line 362
    .line 363
    goto/16 :goto_3

    .line 364
    .line 365
    :cond_b
    new-instance p2, Ljava/net/UnknownHostException;

    .line 366
    .line 367
    iget-object p1, p1, LGb/b;->a:Ljava/lang/String;

    .line 368
    .line 369
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    throw p2
.end method

.method public w(Ljava/lang/String;)LGb/n;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LGb/e;->x(Ljava/lang/String;Z)LGb/n;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public x(Ljava/lang/String;Z)LGb/n;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LGb/e;->u(Ljava/lang/String;Z)[LGb/n;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x0

    .line 6
    aget-object p1, p1, p2

    .line 7
    .line 8
    return-object p1
.end method

.method public y(LGb/b;)LGb/g;
    .locals 7

    .line 1
    iget-object v0, p0, LGb/e;->r:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/i;->W()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-object v1

    .line 15
    :cond_0
    iget-object v0, p0, LGb/e;->c:Ljava/util/Map;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_0
    iget-object v2, p0, LGb/e;->c:Ljava/util/Map;

    .line 19
    .line 20
    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, LGb/e$b;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget-wide v2, p1, LGb/e$b;->c:J

    .line 29
    .line 30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    cmp-long v6, v2, v4

    .line 35
    .line 36
    if-gez v6, :cond_1

    .line 37
    .line 38
    iget-wide v2, p1, LGb/e$b;->c:J

    .line 39
    .line 40
    const-wide/16 v4, 0x0

    .line 41
    .line 42
    cmp-long v6, v2, v4

    .line 43
    .line 44
    if-ltz v6, :cond_1

    .line 45
    .line 46
    move-object p1, v1

    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 51
    .line 52
    iget-object v1, p1, LGb/e$b;->b:LGb/g;

    .line 53
    .line 54
    :cond_2
    monitor-exit v0

    .line 55
    return-object v1

    .line 56
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    throw p1
.end method

.method public z()LGb/a;
    .locals 1

    .line 1
    iget-object v0, p0, LGb/e;->t:LGb/a;

    .line 2
    .line 3
    return-object v0
.end method

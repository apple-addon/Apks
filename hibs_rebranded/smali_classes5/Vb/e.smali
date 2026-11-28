.class public LVb/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final C:I

.field public static final D:I

.field public static final E:I

.field public static final H:Ljava/net/InetAddress;

.field public static final I:Ljava/lang/String;

.field public static K:LYb/f; = null

.field public static final o:I = 0x1388

.field public static final p:I = 0x240

.field public static final q:I = 0x240

.field public static final r:I = 0x89

.field public static final s:I = 0x2

.field public static final t:I = 0xbb8

.field public static final u:I = 0x1

.field public static final v:I = 0x2

.field public static final w:I = 0x3

.field public static final x:I

.field public static final y:I

.field public static final z:I


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:I

.field public c:I

.field public d:[B

.field public e:[B

.field public f:Ljava/net/DatagramSocket;

.field public g:Ljava/net/DatagramPacket;

.field public h:Ljava/net/DatagramPacket;

.field public i:Ljava/util/HashMap;

.field public j:Ljava/lang/Thread;

.field public k:I

.field public l:[I

.field public m:Ljava/net/InetAddress;

.field public n:Ljava/net/InetAddress;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "jcifs.netbios.snd_buf_size"

    .line 2
    .line 3
    const/16 v1, 0x240

    .line 4
    .line 5
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sput v0, LVb/e;->x:I

    .line 10
    .line 11
    const-string v0, "jcifs.netbios.rcv_buf_size"

    .line 12
    .line 13
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sput v0, LVb/e;->y:I

    .line 18
    .line 19
    const-string v0, "jcifs.netbios.soTimeout"

    .line 20
    .line 21
    const/16 v1, 0x1388

    .line 22
    .line 23
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    sput v0, LVb/e;->z:I

    .line 28
    .line 29
    const-string v0, "jcifs.netbios.retryCount"

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    sput v0, LVb/e;->C:I

    .line 37
    .line 38
    const-string v0, "jcifs.netbios.retryTimeout"

    .line 39
    .line 40
    const/16 v1, 0xbb8

    .line 41
    .line 42
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    sput v0, LVb/e;->D:I

    .line 47
    .line 48
    const-string v0, "jcifs.netbios.lport"

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    sput v0, LVb/e;->E:I

    .line 56
    .line 57
    const-string v0, "jcifs.netbios.laddr"

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-static {v0, v1}, LPb/a;->c(Ljava/lang/String;Ljava/net/InetAddress;)Ljava/net/InetAddress;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sput-object v0, LVb/e;->H:Ljava/net/InetAddress;

    .line 65
    .line 66
    const-string v0, "jcifs.resolveOrder"

    .line 67
    .line 68
    invoke-static {v0}, LPb/a;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sput-object v0, LVb/e;->I:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sput-object v0, LVb/e;->K:LYb/f;

    .line 79
    .line 80
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    sget v0, LVb/e;->E:I

    sget-object v1, LVb/e;->H:Ljava/net/InetAddress;

    invoke-direct {p0, v0, v1}, LVb/e;-><init>(ILjava/net/InetAddress;)V

    return-void
.end method

.method public constructor <init>(ILjava/net/InetAddress;)V
    .locals 9

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LVb/e;->a:Ljava/lang/Object;

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LVb/e;->i:Ljava/util/HashMap;

    const/4 v0, 0x0

    .line 5
    iput v0, p0, LVb/e;->k:I

    .line 6
    iput p1, p0, LVb/e;->b:I

    .line 7
    iput-object p2, p0, LVb/e;->m:Ljava/net/InetAddress;

    .line 8
    :try_start_0
    const-string p1, "jcifs.netbios.baddr"

    const-string p2, "255.255.255.255"

    .line 9
    invoke-static {p2}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object p2

    .line 10
    invoke-static {p1, p2}, LPb/a;->c(Ljava/lang/String;Ljava/net/InetAddress;)Ljava/net/InetAddress;

    move-result-object p1

    iput-object p1, p0, LVb/e;->n:Ljava/net/InetAddress;
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    nop

    .line 11
    :goto_0
    sget p1, LVb/e;->x:I

    new-array p2, p1, [B

    iput-object p2, p0, LVb/e;->d:[B

    .line 12
    sget p2, LVb/e;->y:I

    new-array v1, p2, [B

    iput-object v1, p0, LVb/e;->e:[B

    .line 13
    new-instance v1, Ljava/net/DatagramPacket;

    iget-object v2, p0, LVb/e;->d:[B

    iget-object v3, p0, LVb/e;->n:Ljava/net/InetAddress;

    const/16 v4, 0x89

    invoke-direct {v1, v2, p1, v3, v4}, Ljava/net/DatagramPacket;-><init>([BILjava/net/InetAddress;I)V

    iput-object v1, p0, LVb/e;->h:Ljava/net/DatagramPacket;

    .line 14
    new-instance p1, Ljava/net/DatagramPacket;

    iget-object v1, p0, LVb/e;->e:[B

    invoke-direct {p1, v1, p2}, Ljava/net/DatagramPacket;-><init>([BI)V

    iput-object p1, p0, LVb/e;->g:Ljava/net/DatagramPacket;

    .line 15
    sget-object p1, LVb/e;->I:Ljava/lang/String;

    const/4 p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz p1, :cond_8

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_0

    goto/16 :goto_3

    .line 16
    :cond_0
    new-array v3, p2, [I

    .line 17
    new-instance v4, Ljava/util/StringTokenizer;

    const-string v5, ","

    invoke-direct {v4, p1, v5}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 18
    :cond_1
    :goto_1
    invoke-virtual {v4}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    move-result v5

    if-eqz v5, :cond_7

    .line 19
    invoke-virtual {v4}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    .line 20
    const-string v6, "LMHOSTS"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_2

    add-int/lit8 v5, p1, 0x1

    .line 21
    aput v2, v3, p1

    :goto_2
    move p1, v5

    goto :goto_1

    .line 22
    :cond_2
    const-string v6, "WINS"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_4

    .line 23
    invoke-static {}, LVb/g;->z()Ljava/net/InetAddress;

    move-result-object v5

    if-nez v5, :cond_3

    .line 24
    sget v5, LYb/f;->b:I

    if-le v5, v2, :cond_1

    .line 25
    sget-object v5, LVb/e;->K:LYb/f;

    const-string v6, "NetBIOS resolveOrder specifies WINS however the jcifs.netbios.wins property has not been set"

    invoke-virtual {v5, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    add-int/lit8 v5, p1, 0x1

    .line 26
    aput p2, v3, p1

    goto :goto_2

    .line 27
    :cond_4
    const-string v6, "BCAST"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_5

    add-int/lit8 v5, p1, 0x1

    .line 28
    aput v1, v3, p1

    goto :goto_2

    .line 29
    :cond_5
    const-string v6, "DNS"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_6

    goto :goto_1

    .line 30
    :cond_6
    sget v6, LYb/f;->b:I

    if-le v6, v2, :cond_1

    .line 31
    sget-object v6, LVb/e;->K:LYb/f;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "unknown resolver method: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_1

    .line 32
    :cond_7
    new-array p2, p1, [I

    iput-object p2, p0, LVb/e;->l:[I

    .line 33
    invoke-static {v3, v0, p2, v0, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_4

    .line 34
    :cond_8
    :goto_3
    invoke-static {}, LVb/g;->z()Ljava/net/InetAddress;

    move-result-object p1

    if-nez p1, :cond_9

    .line 35
    new-array p1, v1, [I

    iput-object p1, p0, LVb/e;->l:[I

    .line 36
    aput v2, p1, v0

    .line 37
    aput v1, p1, v2

    goto :goto_4

    .line 38
    :cond_9
    new-array p1, p2, [I

    iput-object p1, p0, LVb/e;->l:[I

    .line 39
    aput v2, p1, v0

    .line 40
    aput p2, p1, v2

    .line 41
    aput v1, p1, v1

    :goto_4
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LVb/e;->c:I

    .line 3
    .line 4
    sget v0, LVb/e;->z:I

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, LVb/e;->c:I

    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, LVb/e;->f:Ljava/net/DatagramSocket;

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    new-instance p1, Ljava/net/DatagramSocket;

    .line 19
    .line 20
    iget v0, p0, LVb/e;->b:I

    .line 21
    .line 22
    iget-object v1, p0, LVb/e;->m:Ljava/net/InetAddress;

    .line 23
    .line 24
    invoke-direct {p1, v0, v1}, Ljava/net/DatagramSocket;-><init>(ILjava/net/InetAddress;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LVb/e;->f:Ljava/net/DatagramSocket;

    .line 28
    .line 29
    new-instance p1, Ljava/lang/Thread;

    .line 30
    .line 31
    const-string v0, "JCIFS-NameServiceClient"

    .line 32
    .line 33
    invoke-direct {p1, p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LVb/e;->j:Ljava/lang/Thread;

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, LVb/e;->j:Ljava/lang/Thread;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method

.method public b(LVb/b;Ljava/net/InetAddress;)[LVb/g;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    new-instance v0, LVb/c;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LVb/c;-><init>(LVb/b;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LVb/d;

    .line 7
    .line 8
    invoke-direct {v1}, LVb/d;-><init>()V

    .line 9
    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, LVb/g;->z()Ljava/net/InetAddress;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    :goto_0
    iput-object p2, v0, LVb/f;->y:Ljava/net/InetAddress;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x1

    .line 22
    if-nez p2, :cond_1

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 p2, 0x0

    .line 27
    :goto_1
    iput-boolean p2, v0, LVb/f;->p:Z

    .line 28
    .line 29
    if-eqz p2, :cond_2

    .line 30
    .line 31
    iget-object p2, p0, LVb/e;->n:Ljava/net/InetAddress;

    .line 32
    .line 33
    iput-object p2, v0, LVb/f;->y:Ljava/net/InetAddress;

    .line 34
    .line 35
    sget p2, LVb/e;->C:I

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    iput-boolean v2, v0, LVb/f;->p:Z

    .line 39
    .line 40
    const/4 p2, 0x1

    .line 41
    :goto_2
    :try_start_0
    sget v2, LVb/e;->D:I

    .line 42
    .line 43
    invoke-virtual {p0, v0, v1, v2}, LVb/e;->f(LVb/f;LVb/f;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    iget-boolean v2, v1, LVb/f;->j:Z

    .line 47
    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    iget v2, v1, LVb/f;->e:I

    .line 51
    .line 52
    if-nez v2, :cond_3

    .line 53
    .line 54
    iget-object p1, v1, LVb/f;->b:[LVb/g;

    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_3
    add-int/lit8 p2, p2, -0x1

    .line 58
    .line 59
    if-lez p2, :cond_4

    .line 60
    .line 61
    iget-boolean v2, v0, LVb/f;->p:Z

    .line 62
    .line 63
    if-eqz v2, :cond_4

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    new-instance p2, Ljava/net/UnknownHostException;

    .line 67
    .line 68
    iget-object p1, p1, LVb/b;->a:Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p2

    .line 74
    :catch_0
    move-exception p2

    .line 75
    sget v0, LYb/f;->b:I

    .line 76
    .line 77
    if-le v0, v3, :cond_5

    .line 78
    .line 79
    sget-object v0, LVb/e;->K:LYb/f;

    .line 80
    .line 81
    invoke-virtual {p2, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 82
    .line 83
    .line 84
    :cond_5
    new-instance p2, Ljava/net/UnknownHostException;

    .line 85
    .line 86
    iget-object p1, p1, LVb/b;->a:Ljava/lang/String;

    .line 87
    .line 88
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p2
.end method

.method public c(LVb/b;Ljava/net/InetAddress;)LVb/g;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    new-instance v0, LVb/c;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LVb/c;-><init>(LVb/b;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LVb/d;

    .line 7
    .line 8
    invoke-direct {v1}, LVb/d;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x1

    .line 14
    if-eqz p2, :cond_4

    .line 15
    .line 16
    iput-object p2, v0, LVb/f;->y:Ljava/net/InetAddress;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/net/InetAddress;->getAddress()[B

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    aget-byte v2, v5, v2

    .line 23
    .line 24
    const/4 v5, -0x1

    .line 25
    if-ne v2, v5, :cond_0

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    :cond_0
    iput-boolean v3, v0, LVb/f;->p:Z

    .line 29
    .line 30
    sget v2, LVb/e;->C:I

    .line 31
    .line 32
    :goto_0
    :try_start_0
    sget v3, LVb/e;->D:I

    .line 33
    .line 34
    invoke-virtual {p0, v0, v1, v3}, LVb/e;->f(LVb/f;LVb/f;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    iget-boolean v3, v1, LVb/f;->j:Z

    .line 38
    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    iget v3, v1, LVb/f;->e:I

    .line 42
    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    iget-object p1, v1, LVb/f;->b:[LVb/g;

    .line 46
    .line 47
    array-length v0, p1

    .line 48
    sub-int/2addr v0, v4

    .line 49
    aget-object p1, p1, v0

    .line 50
    .line 51
    iget-object p1, p1, LVb/g;->a:LVb/b;

    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/net/InetAddress;->hashCode()I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    iput p2, p1, LVb/b;->d:I

    .line 58
    .line 59
    iget-object p1, v1, LVb/f;->b:[LVb/g;

    .line 60
    .line 61
    aget-object p1, p1, v0

    .line 62
    .line 63
    return-object p1

    .line 64
    :cond_1
    add-int/2addr v2, v5

    .line 65
    if-lez v2, :cond_2

    .line 66
    .line 67
    iget-boolean v3, v0, LVb/f;->p:Z

    .line 68
    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    new-instance p2, Ljava/net/UnknownHostException;

    .line 73
    .line 74
    iget-object p1, p1, LVb/b;->a:Ljava/lang/String;

    .line 75
    .line 76
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p2

    .line 80
    :catch_0
    move-exception p2

    .line 81
    sget v0, LYb/f;->b:I

    .line 82
    .line 83
    if-le v0, v4, :cond_3

    .line 84
    .line 85
    sget-object v0, LVb/e;->K:LYb/f;

    .line 86
    .line 87
    invoke-virtual {p2, v0}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    new-instance p2, Ljava/net/UnknownHostException;

    .line 91
    .line 92
    iget-object p1, p1, LVb/b;->a:Ljava/lang/String;

    .line 93
    .line 94
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p2

    .line 98
    :cond_4
    const/4 p2, 0x0

    .line 99
    :goto_1
    iget-object v5, p0, LVb/e;->l:[I

    .line 100
    .line 101
    array-length v6, v5

    .line 102
    if-ge p2, v6, :cond_c

    .line 103
    .line 104
    :try_start_1
    aget v5, v5, p2

    .line 105
    .line 106
    if-eq v5, v4, :cond_a

    .line 107
    .line 108
    const/4 v6, 0x2

    .line 109
    if-eq v5, v6, :cond_5

    .line 110
    .line 111
    if-eq v5, v2, :cond_5

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_5
    if-ne v5, v2, :cond_6

    .line 115
    .line 116
    iget-object v5, p1, LVb/b;->a:Ljava/lang/String;

    .line 117
    .line 118
    const-string v6, "\u0001\u0002__MSBROWSE__\u0002"

    .line 119
    .line 120
    if-eq v5, v6, :cond_6

    .line 121
    .line 122
    iget v5, p1, LVb/b;->c:I

    .line 123
    .line 124
    const/16 v6, 0x1d

    .line 125
    .line 126
    if-eq v5, v6, :cond_6

    .line 127
    .line 128
    invoke-static {}, LVb/g;->z()Ljava/net/InetAddress;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    iput-object v5, v0, LVb/f;->y:Ljava/net/InetAddress;

    .line 133
    .line 134
    iput-boolean v3, v0, LVb/f;->p:Z

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_6
    iget-object v5, p0, LVb/e;->n:Ljava/net/InetAddress;

    .line 138
    .line 139
    iput-object v5, v0, LVb/f;->y:Ljava/net/InetAddress;

    .line 140
    .line 141
    iput-boolean v4, v0, LVb/f;->p:Z

    .line 142
    .line 143
    :goto_2
    sget v5, LVb/e;->C:I
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2

    .line 144
    .line 145
    :goto_3
    add-int/lit8 v6, v5, -0x1

    .line 146
    .line 147
    if-lez v5, :cond_b

    .line 148
    .line 149
    :try_start_2
    sget v5, LVb/e;->D:I

    .line 150
    .line 151
    invoke-virtual {p0, v0, v1, v5}, LVb/e;->f(LVb/f;LVb/f;I)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 152
    .line 153
    .line 154
    :try_start_3
    iget-boolean v5, v1, LVb/f;->j:Z

    .line 155
    .line 156
    if-eqz v5, :cond_7

    .line 157
    .line 158
    iget v5, v1, LVb/f;->e:I

    .line 159
    .line 160
    if-nez v5, :cond_7

    .line 161
    .line 162
    iget-object v5, v1, LVb/f;->b:[LVb/g;

    .line 163
    .line 164
    aget-object v5, v5, v3

    .line 165
    .line 166
    iget-object v5, v5, LVb/g;->a:LVb/b;

    .line 167
    .line 168
    iget-object v6, v0, LVb/f;->y:Ljava/net/InetAddress;

    .line 169
    .line 170
    invoke-virtual {v6}, Ljava/net/InetAddress;->hashCode()I

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    iput v6, v5, LVb/b;->d:I

    .line 175
    .line 176
    iget-object v5, v1, LVb/f;->b:[LVb/g;

    .line 177
    .line 178
    aget-object p1, v5, v3

    .line 179
    .line 180
    return-object p1

    .line 181
    :cond_7
    iget-object v5, p0, LVb/e;->l:[I

    .line 182
    .line 183
    aget v5, v5, p2

    .line 184
    .line 185
    if-ne v5, v2, :cond_8

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_8
    move v5, v6

    .line 189
    goto :goto_3

    .line 190
    :catch_1
    move-exception v5

    .line 191
    sget v6, LYb/f;->b:I

    .line 192
    .line 193
    if-le v6, v4, :cond_9

    .line 194
    .line 195
    sget-object v6, LVb/e;->K:LYb/f;

    .line 196
    .line 197
    invoke-virtual {v5, v6}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 198
    .line 199
    .line 200
    :cond_9
    new-instance v5, Ljava/net/UnknownHostException;

    .line 201
    .line 202
    iget-object v6, p1, LVb/b;->a:Ljava/lang/String;

    .line 203
    .line 204
    invoke-direct {v5, v6}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v5

    .line 208
    :cond_a
    invoke-static {p1}, LVb/a;->a(LVb/b;)LVb/g;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    if-eqz v5, :cond_b

    .line 213
    .line 214
    iget-object v6, v5, LVb/g;->a:LVb/b;

    .line 215
    .line 216
    iput v3, v6, LVb/b;->d:I
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 217
    .line 218
    return-object v5

    .line 219
    :catch_2
    :cond_b
    :goto_4
    add-int/lit8 p2, p2, 0x1

    .line 220
    .line 221
    goto :goto_1

    .line 222
    :cond_c
    new-instance p2, Ljava/net/UnknownHostException;

    .line 223
    .line 224
    iget-object p1, p1, LVb/b;->a:Ljava/lang/String;

    .line 225
    .line 226
    invoke-direct {p2, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p2
.end method

.method public d()I
    .locals 3

    .line 1
    iget v0, p0, LVb/e;->k:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, LVb/e;->k:I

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
    iput v1, p0, LVb/e;->k:I

    .line 14
    .line 15
    :cond_0
    iget v0, p0, LVb/e;->k:I

    .line 16
    .line 17
    return v0
.end method

.method public e(LVb/g;)[LVb/g;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    new-instance v0, LVb/k;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LVb/k;-><init>(LVb/g;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, LVb/j;

    .line 7
    .line 8
    new-instance v2, LVb/b;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const-string v4, "*\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000"

    .line 12
    .line 13
    const/4 v5, 0x0

    .line 14
    invoke-direct {v2, v4, v5, v3}, LVb/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {v1, v2}, LVb/j;-><init>(LVb/b;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LVb/g;->t()Ljava/net/InetAddress;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iput-object v2, v1, LVb/f;->y:Ljava/net/InetAddress;

    .line 25
    .line 26
    sget v2, LVb/e;->C:I

    .line 27
    .line 28
    :goto_0
    add-int/lit8 v3, v2, -0x1

    .line 29
    .line 30
    if-lez v2, :cond_3

    .line 31
    .line 32
    :try_start_0
    sget v2, LVb/e;->D:I

    .line 33
    .line 34
    invoke-virtual {p0, v1, v0, v2}, LVb/e;->f(LVb/f;LVb/f;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    iget-boolean v2, v0, LVb/f;->j:Z

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    iget v2, v0, LVb/f;->e:I

    .line 42
    .line 43
    if-nez v2, :cond_1

    .line 44
    .line 45
    iget-object p1, v1, LVb/f;->y:Ljava/net/InetAddress;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/net/InetAddress;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    :goto_1
    iget-object v1, v0, LVb/k;->Z:[LVb/g;

    .line 52
    .line 53
    array-length v2, v1

    .line 54
    if-ge v5, v2, :cond_0

    .line 55
    .line 56
    aget-object v1, v1, v5

    .line 57
    .line 58
    iget-object v1, v1, LVb/g;->a:LVb/b;

    .line 59
    .line 60
    iput p1, v1, LVb/b;->d:I

    .line 61
    .line 62
    add-int/lit8 v5, v5, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_0
    return-object v1

    .line 66
    :cond_1
    move v2, v3

    .line 67
    goto :goto_0

    .line 68
    :catch_0
    move-exception v0

    .line 69
    sget v1, LYb/f;->b:I

    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    if-le v1, v2, :cond_2

    .line 73
    .line 74
    sget-object v1, LVb/e;->K:LYb/f;

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    new-instance v0, Ljava/net/UnknownHostException;

    .line 80
    .line 81
    invoke-virtual {p1}, LVb/g;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-direct {v0, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v0

    .line 89
    :cond_3
    new-instance v0, Ljava/net/UnknownHostException;

    .line 90
    .line 91
    iget-object p1, p1, LVb/g;->a:LVb/b;

    .line 92
    .line 93
    iget-object p1, p1, LVb/b;->a:Ljava/lang/String;

    .line 94
    .line 95
    invoke-direct {v0, p1}, Ljava/net/UnknownHostException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw v0
.end method

.method public f(LVb/f;LVb/f;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LVb/g;->s:[Ljava/net/InetAddress;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    :cond_0
    monitor-enter p2

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    add-int/lit8 v2, v0, -0x1

    .line 10
    .line 11
    if-lez v0, :cond_6

    .line 12
    .line 13
    :try_start_0
    iget-object v0, p0, LVb/e;->a:Ljava/lang/Object;

    .line 14
    .line 15
    monitor-enter v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 16
    :try_start_1
    invoke-virtual {p0}, LVb/e;->d()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iput v3, p1, LVb/f;->c:I

    .line 21
    .line 22
    new-instance v4, Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 25
    .line 26
    .line 27
    :try_start_2
    iget-object v1, p0, LVb/e;->h:Ljava/net/DatagramPacket;

    .line 28
    .line 29
    iget-object v3, p1, LVb/f;->y:Ljava/net/InetAddress;

    .line 30
    .line 31
    invoke-virtual {v1, v3}, Ljava/net/DatagramPacket;->setAddress(Ljava/net/InetAddress;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, LVb/e;->h:Ljava/net/DatagramPacket;

    .line 35
    .line 36
    iget-object v3, p0, LVb/e;->d:[B

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    invoke-virtual {p1, v3, v5}, LVb/f;->q([BI)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-virtual {v1, v3}, Ljava/net/DatagramPacket;->setLength(I)V

    .line 44
    .line 45
    .line 46
    iput-boolean v5, p2, LVb/f;->j:Z

    .line 47
    .line 48
    iget-object v1, p0, LVb/e;->i:Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-virtual {v1, v4, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    add-int/lit16 v1, p3, 0x3e8

    .line 54
    .line 55
    invoke-virtual {p0, v1}, LVb/e;->a(I)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, LVb/e;->f:Ljava/net/DatagramSocket;

    .line 59
    .line 60
    iget-object v3, p0, LVb/e;->h:Ljava/net/DatagramPacket;

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Ljava/net/DatagramSocket;->send(Ljava/net/DatagramPacket;)V

    .line 63
    .line 64
    .line 65
    sget v1, LYb/f;->b:I

    .line 66
    .line 67
    const/4 v3, 0x3

    .line 68
    if-le v1, v3, :cond_1

    .line 69
    .line 70
    sget-object v1, LVb/e;->K:LYb/f;

    .line 71
    .line 72
    invoke-virtual {v1, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    sget-object v1, LVb/e;->K:LYb/f;

    .line 76
    .line 77
    iget-object v3, p0, LVb/e;->d:[B

    .line 78
    .line 79
    iget-object v6, p0, LVb/e;->h:Ljava/net/DatagramPacket;

    .line 80
    .line 81
    invoke-virtual {v6}, Ljava/net/DatagramPacket;->getLength()I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    invoke-static {v1, v3, v5, v6}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :catchall_0
    move-exception p1

    .line 90
    move-object v1, v4

    .line 91
    goto :goto_4

    .line 92
    :cond_1
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 93
    :try_start_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    :goto_2
    if-lez p3, :cond_3

    .line 98
    .line 99
    int-to-long v6, p3

    .line 100
    invoke-virtual {p2, v6, v7}, Ljava/lang/Object;->wait(J)V

    .line 101
    .line 102
    .line 103
    iget-boolean p3, p2, LVb/f;->j:Z

    .line 104
    .line 105
    if-eqz p3, :cond_2

    .line 106
    .line 107
    iget p3, p1, LVb/f;->s:I

    .line 108
    .line 109
    iget v3, p2, LVb/f;->u:I
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 110
    .line 111
    if-ne p3, v3, :cond_2

    .line 112
    .line 113
    :try_start_4
    iget-object p1, p0, LVb/e;->i:Ljava/util/HashMap;

    .line 114
    .line 115
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    monitor-exit p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 119
    return-void

    .line 120
    :catchall_1
    move-exception p1

    .line 121
    goto :goto_8

    .line 122
    :catchall_2
    move-exception p1

    .line 123
    move-object v1, v4

    .line 124
    goto :goto_6

    .line 125
    :catch_0
    move-exception p1

    .line 126
    move-object v1, v4

    .line 127
    goto :goto_5

    .line 128
    :cond_2
    :try_start_5
    iput-boolean v5, p2, LVb/f;->j:Z

    .line 129
    .line 130
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 131
    .line 132
    .line 133
    move-result-wide v8
    :try_end_5
    .catch Ljava/lang/InterruptedException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 134
    sub-long/2addr v8, v0

    .line 135
    sub-long/2addr v6, v8

    .line 136
    long-to-int p3, v6

    .line 137
    goto :goto_2

    .line 138
    :cond_3
    :try_start_6
    iget-object v0, p0, LVb/e;->i:Ljava/util/HashMap;

    .line 139
    .line 140
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, LVb/e;->a:Ljava/lang/Object;

    .line 144
    .line 145
    monitor-enter v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 146
    :try_start_7
    iget-object v1, p1, LVb/f;->y:Ljava/net/InetAddress;

    .line 147
    .line 148
    invoke-static {v1}, LVb/g;->F(Ljava/net/InetAddress;)Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-nez v1, :cond_4

    .line 153
    .line 154
    monitor-exit v0

    .line 155
    goto :goto_7

    .line 156
    :catchall_3
    move-exception p1

    .line 157
    goto :goto_3

    .line 158
    :cond_4
    iget-object v1, p1, LVb/f;->y:Ljava/net/InetAddress;

    .line 159
    .line 160
    invoke-static {}, LVb/g;->z()Ljava/net/InetAddress;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    if-ne v1, v3, :cond_5

    .line 165
    .line 166
    invoke-static {}, LVb/g;->H()Ljava/net/InetAddress;

    .line 167
    .line 168
    .line 169
    :cond_5
    invoke-static {}, LVb/g;->z()Ljava/net/InetAddress;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    iput-object v1, p1, LVb/f;->y:Ljava/net/InetAddress;

    .line 174
    .line 175
    monitor-exit v0

    .line 176
    move v0, v2

    .line 177
    move-object v1, v4

    .line 178
    goto/16 :goto_0

    .line 179
    .line 180
    :goto_3
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 181
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 182
    :catchall_4
    move-exception p1

    .line 183
    :goto_4
    :try_start_9
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 184
    :try_start_a
    throw p1
    :try_end_a
    .catch Ljava/lang/InterruptedException; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 185
    :catchall_5
    move-exception p1

    .line 186
    goto :goto_6

    .line 187
    :catch_1
    move-exception p1

    .line 188
    :goto_5
    :try_start_b
    new-instance p3, Ljava/io/IOException;

    .line 189
    .line 190
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-direct {p3, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw p3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 198
    :goto_6
    :try_start_c
    iget-object p3, p0, LVb/e;->i:Ljava/util/HashMap;

    .line 199
    .line 200
    invoke-virtual {p3, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    throw p1

    .line 204
    :cond_6
    :goto_7
    monitor-exit p2

    .line 205
    return-void

    .line 206
    :goto_8
    monitor-exit p2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 207
    throw p1
.end method

.method public g()V
    .locals 3

    .line 1
    iget-object v0, p0, LVb/e;->a:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LVb/e;->f:Ljava/net/DatagramSocket;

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
    iput-object v2, p0, LVb/e;->f:Ljava/net/DatagramSocket;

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
    iput-object v2, p0, LVb/e;->j:Ljava/lang/Thread;

    .line 18
    .line 19
    iget-object v1, p0, LVb/e;->i:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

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

.method public run()V
    .locals 5

    .line 1
    :cond_0
    :goto_0
    :try_start_0
    iget-object v0, p0, LVb/e;->j:Ljava/lang/Thread;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-ne v0, v1, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, LVb/e;->g:Ljava/net/DatagramPacket;

    .line 10
    .line 11
    sget v1, LVb/e;->y:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/net/DatagramPacket;->setLength(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LVb/e;->f:Ljava/net/DatagramSocket;

    .line 17
    .line 18
    iget v1, p0, LVb/e;->c:I

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->setSoTimeout(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LVb/e;->f:Ljava/net/DatagramSocket;

    .line 24
    .line 25
    iget-object v1, p0, LVb/e;->g:Ljava/net/DatagramPacket;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    .line 28
    .line 29
    .line 30
    sget v0, LYb/f;->b:I

    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    if-le v0, v1, :cond_1

    .line 34
    .line 35
    sget-object v0, LVb/e;->K:LYb/f;

    .line 36
    .line 37
    const-string v2, "NetBIOS: new data read from socket"

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    goto :goto_6

    .line 45
    :catch_0
    move-exception v0

    .line 46
    goto :goto_5

    .line 47
    :cond_1
    :goto_1
    iget-object v0, p0, LVb/e;->e:[B

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    invoke-static {v0, v2}, LVb/f;->e([BI)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iget-object v3, p0, LVb/e;->i:Ljava/util/HashMap;

    .line 55
    .line 56
    new-instance v4, Ljava/lang/Integer;

    .line 57
    .line 58
    invoke-direct {v4, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, LVb/f;

    .line 66
    .line 67
    if-eqz v0, :cond_0

    .line 68
    .line 69
    iget-boolean v3, v0, LVb/f;->j:Z

    .line 70
    .line 71
    if-eqz v3, :cond_2

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    monitor-enter v0
    :try_end_0
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    :try_start_1
    iget-object v3, p0, LVb/e;->e:[B

    .line 76
    .line 77
    invoke-virtual {v0, v3, v2}, LVb/f;->i([BI)I

    .line 78
    .line 79
    .line 80
    const/4 v3, 0x1

    .line 81
    iput-boolean v3, v0, LVb/f;->j:Z

    .line 82
    .line 83
    sget v3, LYb/f;->b:I

    .line 84
    .line 85
    if-le v3, v1, :cond_3

    .line 86
    .line 87
    sget-object v1, LVb/e;->K:LYb/f;

    .line 88
    .line 89
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    sget-object v1, LVb/e;->K:LYb/f;

    .line 93
    .line 94
    iget-object v3, p0, LVb/e;->e:[B

    .line 95
    .line 96
    iget-object v4, p0, LVb/e;->g:Ljava/net/DatagramPacket;

    .line 97
    .line 98
    invoke-virtual {v4}, Ljava/net/DatagramPacket;->getLength()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-static {v1, v3, v2, v4}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :catchall_1
    move-exception v1

    .line 107
    goto :goto_3

    .line 108
    :cond_3
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 109
    .line 110
    .line 111
    monitor-exit v0

    .line 112
    goto :goto_0

    .line 113
    :goto_3
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 114
    :try_start_2
    throw v1
    :try_end_2
    .catch Ljava/net/SocketTimeoutException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 115
    :catch_1
    :cond_4
    :goto_4
    invoke-virtual {p0}, LVb/e;->g()V

    .line 116
    .line 117
    .line 118
    goto :goto_7

    .line 119
    :goto_5
    :try_start_3
    sget v1, LYb/f;->b:I

    .line 120
    .line 121
    const/4 v2, 0x2

    .line 122
    if-le v1, v2, :cond_4

    .line 123
    .line 124
    sget-object v1, LVb/e;->K:LYb/f;

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 127
    .line 128
    .line 129
    goto :goto_4

    .line 130
    :goto_6
    invoke-virtual {p0}, LVb/e;->g()V

    .line 131
    .line 132
    .line 133
    throw v0

    .line 134
    :goto_7
    return-void
.end method

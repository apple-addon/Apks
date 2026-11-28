.class public LXb/w;
.super LQb/l$b;
.source "SourceFile"


# static fields
.field public static final A:I = 0x8

.field public static final B:[Ljava/lang/String;

.field public static final C:I = 0x1

.field public static D:LXb/w; = null

.field public static E:LXb/w; = null

.field public static F:LXb/w; = null

.field public static G:Ljava/util/Map; = null

.field public static final s:I = 0x0

.field public static final t:I = 0x1

.field public static final u:I = 0x2

.field public static final v:I = 0x3

.field public static final w:I = 0x4

.field public static final x:I = 0x5

.field public static final y:I = 0x6

.field public static final z:I = 0x7


# instance fields
.field public n:I

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/String;

.field public r:LXb/v;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const-string v7, "Invalid"

    .line 2
    .line 3
    const-string v8, "Unknown"

    .line 4
    .line 5
    const-string v0, "0"

    .line 6
    .line 7
    const-string v1, "User"

    .line 8
    .line 9
    const-string v2, "Domain group"

    .line 10
    .line 11
    const-string v3, "Domain"

    .line 12
    .line 13
    const-string v4, "Local group"

    .line 14
    .line 15
    const-string v5, "Builtin group"

    .line 16
    .line 17
    const-string v6, "Deleted"

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, LXb/w;->B:[Ljava/lang/String;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    sput-object v0, LXb/w;->D:LXb/w;

    .line 27
    .line 28
    sput-object v0, LXb/w;->E:LXb/w;

    .line 29
    .line 30
    sput-object v0, LXb/w;->F:LXb/w;

    .line 31
    .line 32
    :try_start_0
    new-instance v0, LXb/w;

    .line 33
    .line 34
    const-string v1, "S-1-1-0"

    .line 35
    .line 36
    invoke-direct {v0, v1}, LXb/w;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LXb/w;->D:LXb/w;

    .line 40
    .line 41
    new-instance v0, LXb/w;

    .line 42
    .line 43
    const-string v1, "S-1-3-0"

    .line 44
    .line 45
    invoke-direct {v0, v1}, LXb/w;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    sput-object v0, LXb/w;->E:LXb/w;

    .line 49
    .line 50
    new-instance v0, LXb/w;

    .line 51
    .line 52
    const-string v1, "S-1-5-18"

    .line 53
    .line 54
    invoke-direct {v0, v1}, LXb/w;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sput-object v0, LXb/w;->F:LXb/w;
    :try_end_0
    .catch LXb/i0; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    :catch_0
    new-instance v0, Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 62
    .line 63
    .line 64
    sput-object v0, LXb/w;->G:Ljava/util/Map;

    .line 65
    .line 66
    return-void
.end method

.method public constructor <init>(LQb/l$b;ILjava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 46
    invoke-direct {p0}, LQb/l$b;-><init>()V

    const/4 v0, 0x0

    .line 47
    iput-object v0, p0, LXb/w;->o:Ljava/lang/String;

    .line 48
    iput-object v0, p0, LXb/w;->p:Ljava/lang/String;

    .line 49
    iput-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 50
    iput-object v0, p0, LXb/w;->r:LXb/v;

    .line 51
    iget-byte v0, p1, LQb/l$b;->j:B

    iput-byte v0, p0, LQb/l$b;->j:B

    .line 52
    iget-byte v0, p1, LQb/l$b;->k:B

    iput-byte v0, p0, LQb/l$b;->k:B

    .line 53
    iget-object v1, p1, LQb/l$b;->l:[B

    iput-object v1, p0, LQb/l$b;->l:[B

    .line 54
    iget-object v1, p1, LQb/l$b;->m:[I

    iput-object v1, p0, LQb/l$b;->m:[I

    .line 55
    iput p2, p0, LXb/w;->n:I

    .line 56
    iput-object p3, p0, LXb/w;->o:Ljava/lang/String;

    .line 57
    iput-object p4, p0, LXb/w;->p:Ljava/lang/String;

    if-eqz p5, :cond_0

    add-int/lit8 v0, v0, -0x1

    int-to-byte p2, v0

    .line 58
    iput-byte p2, p0, LQb/l$b;->k:B

    .line 59
    new-array p2, p2, [I

    iput-object p2, p0, LQb/l$b;->m:[I

    const/4 p2, 0x0

    .line 60
    :goto_0
    iget-byte p3, p0, LQb/l$b;->k:B

    if-ge p2, p3, :cond_0

    .line 61
    iget-object p3, p0, LQb/l$b;->m:[I

    iget-object p4, p1, LQb/l$b;->m:[I

    aget p4, p4, p2

    aput p4, p3, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(LXb/w;I)V
    .locals 3

    .line 34
    invoke-direct {p0}, LQb/l$b;-><init>()V

    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, LXb/w;->o:Ljava/lang/String;

    .line 36
    iput-object v0, p0, LXb/w;->p:Ljava/lang/String;

    .line 37
    iput-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 38
    iput-object v0, p0, LXb/w;->r:LXb/v;

    .line 39
    iget-byte v0, p1, LQb/l$b;->j:B

    iput-byte v0, p0, LQb/l$b;->j:B

    .line 40
    iget-object v0, p1, LQb/l$b;->l:[B

    iput-object v0, p0, LQb/l$b;->l:[B

    .line 41
    iget-byte v0, p1, LQb/l$b;->k:B

    add-int/lit8 v0, v0, 0x1

    int-to-byte v0, v0

    iput-byte v0, p0, LQb/l$b;->k:B

    .line 42
    new-array v0, v0, [I

    iput-object v0, p0, LQb/l$b;->m:[I

    const/4 v0, 0x0

    .line 43
    :goto_0
    iget-byte v1, p1, LQb/l$b;->k:B

    if-ge v0, v1, :cond_0

    .line 44
    iget-object v1, p0, LQb/l$b;->m:[I

    iget-object v2, p1, LQb/l$b;->m:[I

    aget v2, v2, v0

    aput v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 45
    :cond_0
    iget-object p1, p0, LQb/l$b;->m:[I

    aput p2, p1, v0

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 15
    invoke-direct {p0}, LQb/l$b;-><init>()V

    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, LXb/w;->o:Ljava/lang/String;

    .line 17
    iput-object v0, p0, LXb/w;->p:Ljava/lang/String;

    .line 18
    iput-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 19
    iput-object v0, p0, LXb/w;->r:LXb/v;

    .line 20
    new-instance v0, Ljava/util/StringTokenizer;

    const-string v1, "-"

    invoke-direct {v0, p1, v1}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->countTokens()I

    move-result v1

    const/4 v2, 0x3

    if-lt v1, v2, :cond_3

    invoke-virtual {v0}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    move-result-object v1

    const-string v2, "S"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 22
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Byte;->parseByte(Ljava/lang/String;)B

    move-result p1

    iput-byte p1, p0, LQb/l$b;->j:B

    .line 23
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    move-result-object p1

    .line 24
    const-string v1, "0x"

    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x2

    .line 25
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    const/16 v1, 0x10

    invoke-static {p1, v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v1

    goto :goto_0

    .line 26
    :cond_0
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v1

    :goto_0
    const/4 p1, 0x6

    .line 27
    new-array p1, p1, [B

    iput-object p1, p0, LQb/l$b;->l:[B

    const/4 p1, 0x5

    :goto_1
    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-lez v5, :cond_1

    .line 28
    iget-object v3, p0, LQb/l$b;->l:[B

    const-wide/16 v4, 0x100

    rem-long v4, v1, v4

    long-to-int v5, v4

    int-to-byte v4, v5

    aput-byte v4, v3, p1

    const/16 v3, 0x8

    shr-long/2addr v1, v3

    add-int/lit8 p1, p1, -0x1

    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->countTokens()I

    move-result p1

    int-to-byte p1, p1

    iput-byte p1, p0, LQb/l$b;->k:B

    if-lez p1, :cond_2

    .line 30
    new-array p1, p1, [I

    iput-object p1, p0, LQb/l$b;->m:[I

    const/4 p1, 0x0

    .line 31
    :goto_2
    iget-byte v1, p0, LQb/l$b;->k:B

    if-ge p1, v1, :cond_2

    .line 32
    iget-object v1, p0, LQb/l$b;->m:[I

    invoke-virtual {v0}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v2

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    long-to-int v3, v2

    aput v3, v1, p1

    add-int/lit8 p1, p1, 0x1

    goto :goto_2

    :cond_2
    return-void

    .line 33
    :cond_3
    new-instance v0, LXb/i0;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Bad textual SID format: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, LXb/i0;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public constructor <init>([BI)V
    .locals 4

    .line 1
    invoke-direct {p0}, LQb/l$b;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LXb/w;->o:Ljava/lang/String;

    .line 3
    iput-object v0, p0, LXb/w;->p:Ljava/lang/String;

    .line 4
    iput-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 5
    iput-object v0, p0, LXb/w;->r:LXb/v;

    add-int/lit8 v0, p2, 0x1

    .line 6
    aget-byte v1, p1, p2

    iput-byte v1, p0, LQb/l$b;->j:B

    add-int/lit8 v1, p2, 0x2

    .line 7
    aget-byte v0, p1, v0

    iput-byte v0, p0, LQb/l$b;->k:B

    const/4 v0, 0x6

    .line 8
    new-array v2, v0, [B

    iput-object v2, p0, LQb/l$b;->l:[B

    const/4 v3, 0x0

    .line 9
    invoke-static {p1, v1, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/lit8 p2, p2, 0x8

    .line 10
    iget-byte v0, p0, LQb/l$b;->k:B

    const/16 v1, 0x64

    if-gt v0, v1, :cond_1

    .line 11
    new-array v0, v0, [I

    iput-object v0, p0, LQb/l$b;->m:[I

    .line 12
    :goto_0
    iget-byte v0, p0, LQb/l$b;->k:B

    if-ge v3, v0, :cond_0

    .line 13
    iget-object v0, p0, LQb/l$b;->m:[I

    invoke-static {p1, p2}, LXb/y;->h([BI)I

    move-result v1

    aput v1, v0, v3

    add-int/lit8 p2, p2, 0x4

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-void

    .line 14
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Invalid SID sub_authority_count"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static g(LQb/f;LRb/p;LXb/w;II)[LXb/w;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p2, LRb/r$k;

    .line 2
    .line 3
    invoke-direct {p2}, LRb/r$k;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    new-instance v1, LRb/o;

    .line 8
    .line 9
    const v2, 0x2000c

    .line 10
    .line 11
    .line 12
    invoke-direct {v1, p0, p1, v2, p3}, LRb/o;-><init>(LQb/f;LRb/p;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    .line 14
    .line 15
    :try_start_1
    new-instance p1, LRb/e;

    .line 16
    .line 17
    invoke-direct {p1, v1, p2}, LRb/e;-><init>(LRb/o;LRb/r$k;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, LQb/f;->i(LQb/g;)V

    .line 21
    .line 22
    .line 23
    iget p2, p1, LRb/t$e;->p:I

    .line 24
    .line 25
    const/4 p3, 0x0

    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    iget-object p2, p1, LRb/t$e;->r:LRb/r$k;

    .line 29
    .line 30
    iget p2, p2, LRb/r$k;->j:I

    .line 31
    .line 32
    new-array v0, p2, [LXb/w;

    .line 33
    .line 34
    invoke-virtual {p0}, LQb/f;->g()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p0}, LQb/f;->f()Ljava/security/Principal;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, LXb/v;

    .line 43
    .line 44
    :goto_0
    if-ge p3, p2, :cond_0

    .line 45
    .line 46
    new-instance v9, LXb/w;

    .line 47
    .line 48
    iget-object v3, p1, LRb/t$e;->r:LRb/r$k;

    .line 49
    .line 50
    iget-object v3, v3, LRb/r$k;->k:[LRb/r$l;

    .line 51
    .line 52
    aget-object v3, v3, p3

    .line 53
    .line 54
    iget-object v4, v3, LRb/r$l;->j:LQb/l$b;

    .line 55
    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v8, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x0

    .line 60
    move-object v3, v9

    .line 61
    invoke-direct/range {v3 .. v8}, LXb/w;-><init>(LQb/l$b;ILjava/lang/String;Ljava/lang/String;Z)V

    .line 62
    .line 63
    .line 64
    aput-object v9, v0, p3

    .line 65
    .line 66
    iput-object v2, v9, LXb/w;->q:Ljava/lang/String;

    .line 67
    .line 68
    iput-object p0, v9, LXb/w;->r:LXb/v;

    .line 69
    .line 70
    add-int/lit8 p3, p3, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception p0

    .line 74
    move-object v0, v1

    .line 75
    goto :goto_1

    .line 76
    :cond_0
    if-lez p2, :cond_1

    .line 77
    .line 78
    and-int/lit8 p1, p4, 0x1

    .line 79
    .line 80
    if-eqz p1, :cond_1

    .line 81
    .line 82
    invoke-static {v2, p0, v0}, LXb/w;->o(Ljava/lang/String;LXb/v;[LXb/w;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    .line 84
    .line 85
    :cond_1
    invoke-virtual {v1}, LRb/o;->c()V

    .line 86
    .line 87
    .line 88
    return-object v0

    .line 89
    :cond_2
    :try_start_2
    new-instance p0, LXb/i0;

    .line 90
    .line 91
    iget p1, p1, LRb/t$e;->p:I

    .line 92
    .line 93
    invoke-direct {p0, p1, p3}, LXb/i0;-><init>(IZ)V

    .line 94
    .line 95
    .line 96
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 97
    :catchall_1
    move-exception p0

    .line 98
    :goto_1
    if-eqz v0, :cond_3

    .line 99
    .line 100
    invoke-virtual {v0}, LRb/o;->c()V

    .line 101
    .line 102
    .line 103
    :cond_3
    throw p0
.end method

.method public static h(Ljava/lang/String;LXb/v;I)Ljava/util/Map;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, LXb/w;->j(Ljava/lang/String;LXb/v;)LXb/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LRb/t$j;

    .line 6
    .line 7
    invoke-direct {v1}, LRb/t$j;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, LXb/w;->G:Ljava/util/Map;

    .line 11
    .line 12
    monitor-enter v2

    .line 13
    const/4 v3, 0x0

    .line 14
    :try_start_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v5, "ncacn_np:"

    .line 20
    .line 21
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v5, "[\\PIPE\\samr]"

    .line 28
    .line 29
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-static {v4, p1}, LQb/f;->e(Ljava/lang/String;LXb/v;)LQb/f;

    .line 37
    .line 38
    .line 39
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 40
    :try_start_1
    new-instance v4, LRb/q;

    .line 41
    .line 42
    const/high16 v5, 0x2000000

    .line 43
    .line 44
    invoke-direct {v4, p1, p0, v5}, LRb/q;-><init>(LQb/f;Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 45
    .line 46
    .line 47
    :try_start_2
    new-instance p0, LRb/p;

    .line 48
    .line 49
    invoke-direct {p0, p1, v4, v5, v0}, LRb/p;-><init>(LQb/f;LRb/q;ILQb/l$b;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 50
    .line 51
    .line 52
    :try_start_3
    new-instance v3, LRb/d;

    .line 53
    .line 54
    const v5, 0xffff

    .line 55
    .line 56
    .line 57
    invoke-direct {v3, p0, v5, v1}, LRb/d;-><init>(LRb/p;ILRb/t$j;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v3}, LQb/f;->i(LQb/g;)V

    .line 61
    .line 62
    .line 63
    iget v1, v3, LRb/t$d;->p:I

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    if-nez v1, :cond_4

    .line 67
    .line 68
    new-instance v1, Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v6, 0x0

    .line 74
    :goto_0
    iget-object v7, v3, LRb/t$d;->t:LRb/t$j;

    .line 75
    .line 76
    iget v8, v7, LRb/t$j;->j:I

    .line 77
    .line 78
    if-ge v6, v8, :cond_3

    .line 79
    .line 80
    iget-object v7, v7, LRb/t$j;->k:[LRb/t$k;

    .line 81
    .line 82
    aget-object v7, v7, v6

    .line 83
    .line 84
    iget v8, v7, LRb/t$k;->j:I

    .line 85
    .line 86
    invoke-static {p1, p0, v0, v8, p2}, LXb/w;->g(LQb/f;LRb/p;LXb/w;II)[LXb/w;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    new-instance v9, LXb/w;

    .line 91
    .line 92
    iget v10, v7, LRb/t$k;->j:I

    .line 93
    .line 94
    invoke-direct {v9, v0, v10}, LXb/w;-><init>(LXb/w;I)V

    .line 95
    .line 96
    .line 97
    const/4 v10, 0x4

    .line 98
    iput v10, v9, LXb/w;->n:I

    .line 99
    .line 100
    invoke-virtual {v0}, LXb/w;->d()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    iput-object v10, v9, LXb/w;->o:Ljava/lang/String;

    .line 105
    .line 106
    new-instance v10, LQb/k;

    .line 107
    .line 108
    iget-object v7, v7, LRb/t$k;->k:LQb/l$c;

    .line 109
    .line 110
    invoke-direct {v10, v7, v5}, LQb/k;-><init>(LQb/l$c;Z)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v10}, LQb/k;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    iput-object v7, v9, LXb/w;->p:Ljava/lang/String;

    .line 118
    .line 119
    const/4 v7, 0x0

    .line 120
    :goto_1
    array-length v10, v8

    .line 121
    if-ge v7, v10, :cond_2

    .line 122
    .line 123
    aget-object v10, v8, v7

    .line 124
    .line 125
    invoke-interface {v1, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v10

    .line 129
    check-cast v10, Ljava/util/ArrayList;

    .line 130
    .line 131
    if-nez v10, :cond_0

    .line 132
    .line 133
    new-instance v10, Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 136
    .line 137
    .line 138
    aget-object v11, v8, v7

    .line 139
    .line 140
    invoke-interface {v1, v11, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    goto :goto_3

    .line 144
    :catchall_0
    move-exception p2

    .line 145
    :goto_2
    move-object v3, p1

    .line 146
    goto :goto_4

    .line 147
    :cond_0
    :goto_3
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v11

    .line 151
    if-nez v11, :cond_1

    .line 152
    .line 153
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 154
    .line 155
    .line 156
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_3
    :try_start_4
    invoke-virtual {p0}, LRb/p;->c()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v4}, LRb/q;->c()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1}, LQb/f;->b()V

    .line 169
    .line 170
    .line 171
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 172
    return-object v1

    .line 173
    :catchall_1
    move-exception p0

    .line 174
    goto :goto_5

    .line 175
    :cond_4
    :try_start_5
    new-instance p2, LXb/i0;

    .line 176
    .line 177
    iget v0, v3, LRb/t$d;->p:I

    .line 178
    .line 179
    invoke-direct {p2, v0, v5}, LXb/i0;-><init>(IZ)V

    .line 180
    .line 181
    .line 182
    throw p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 183
    :catchall_2
    move-exception p2

    .line 184
    move-object p0, v3

    .line 185
    goto :goto_2

    .line 186
    :catchall_3
    move-exception p2

    .line 187
    move-object p0, v3

    .line 188
    move-object v4, p0

    .line 189
    goto :goto_2

    .line 190
    :catchall_4
    move-exception p2

    .line 191
    move-object p0, v3

    .line 192
    move-object v4, p0

    .line 193
    :goto_4
    if-eqz v3, :cond_7

    .line 194
    .line 195
    if-eqz v4, :cond_6

    .line 196
    .line 197
    if-eqz p0, :cond_5

    .line 198
    .line 199
    :try_start_6
    invoke-virtual {p0}, LRb/p;->c()V

    .line 200
    .line 201
    .line 202
    :cond_5
    invoke-virtual {v4}, LRb/q;->c()V

    .line 203
    .line 204
    .line 205
    :cond_6
    invoke-virtual {v3}, LQb/f;->b()V

    .line 206
    .line 207
    .line 208
    :cond_7
    throw p2

    .line 209
    :goto_5
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 210
    throw p0
.end method

.method public static j(Ljava/lang/String;LXb/v;)LXb/w;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LRb/r$c;

    .line 2
    .line 3
    invoke-direct {v0}, LRb/r$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LXb/w;->G:Ljava/util/Map;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    const/4 v2, 0x0

    .line 10
    :try_start_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v4, "ncacn_np:"

    .line 16
    .line 17
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, "[\\PIPE\\lsarpc]"

    .line 24
    .line 25
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0, p1}, LQb/f;->e(Ljava/lang/String;LXb/v;)LQb/f;

    .line 33
    .line 34
    .line 35
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 36
    :try_start_1
    new-instance p1, LRb/a;

    .line 37
    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-direct {p1, p0, v2, v3}, LRb/a;-><init>(LQb/f;Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 40
    .line 41
    .line 42
    :try_start_2
    new-instance v2, LRb/h;

    .line 43
    .line 44
    const/4 v3, 0x5

    .line 45
    invoke-direct {v2, p1, v3, v0}, LRb/h;-><init>(LRb/a;SLSb/e;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v2}, LQb/f;->i(LQb/g;)V

    .line 49
    .line 50
    .line 51
    iget v3, v2, LRb/r$i;->p:I

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    if-nez v3, :cond_0

    .line 55
    .line 56
    new-instance v2, LXb/w;

    .line 57
    .line 58
    iget-object v6, v0, LRb/r$c;->k:LQb/l$b;

    .line 59
    .line 60
    new-instance v3, LQb/k;

    .line 61
    .line 62
    iget-object v0, v0, LRb/r$c;->j:LQb/l$c;

    .line 63
    .line 64
    invoke-direct {v3, v0, v4}, LQb/k;-><init>(LQb/l$c;Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3}, LQb/k;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    const/4 v9, 0x0

    .line 72
    const/4 v10, 0x0

    .line 73
    const/4 v7, 0x3

    .line 74
    move-object v5, v2

    .line 75
    invoke-direct/range {v5 .. v10}, LXb/w;-><init>(LQb/l$b;ILjava/lang/String;Ljava/lang/String;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 76
    .line 77
    .line 78
    :try_start_3
    invoke-virtual {p1}, LRb/a;->c()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, LQb/f;->b()V

    .line 82
    .line 83
    .line 84
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 85
    return-object v2

    .line 86
    :catchall_0
    move-exception p0

    .line 87
    goto :goto_2

    .line 88
    :catchall_1
    move-exception v0

    .line 89
    :goto_0
    move-object v2, p0

    .line 90
    goto :goto_1

    .line 91
    :cond_0
    :try_start_4
    new-instance v0, LXb/i0;

    .line 92
    .line 93
    iget v2, v2, LRb/r$i;->p:I

    .line 94
    .line 95
    invoke-direct {v0, v2, v4}, LXb/i0;-><init>(IZ)V

    .line 96
    .line 97
    .line 98
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 99
    :catchall_2
    move-exception v0

    .line 100
    move-object p1, v2

    .line 101
    goto :goto_0

    .line 102
    :catchall_3
    move-exception v0

    .line 103
    move-object p1, v2

    .line 104
    :goto_1
    if-eqz v2, :cond_2

    .line 105
    .line 106
    if-eqz p1, :cond_1

    .line 107
    .line 108
    :try_start_5
    invoke-virtual {p1}, LRb/a;->c()V

    .line 109
    .line 110
    .line 111
    :cond_1
    invoke-virtual {v2}, LQb/f;->b()V

    .line 112
    .line 113
    .line 114
    :cond_2
    throw v0

    .line 115
    :goto_2
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 116
    throw p0
.end method

.method public static n(LQb/f;LRb/a;[LXb/w;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, LRb/f;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LRb/f;-><init>(LRb/a;[LXb/w;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LQb/f;->i(LQb/g;)V

    .line 7
    .line 8
    .line 9
    iget p0, v0, LRb/r$d;->p:I

    .line 10
    .line 11
    const p1, -0x3fffff8d    # -2.0000274f

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eq p0, p1, :cond_1

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    const/16 p1, 0x107

    .line 20
    .line 21
    if-ne p0, p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p0, LXb/i0;

    .line 25
    .line 26
    iget p1, v0, LRb/r$d;->p:I

    .line 27
    .line 28
    invoke-direct {p0, p1, v1}, LXb/i0;-><init>(IZ)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 33
    :goto_1
    array-length p1, p2

    .line 34
    if-ge p0, p1, :cond_3

    .line 35
    .line 36
    aget-object p1, p2, p0

    .line 37
    .line 38
    iget-object v2, v0, LRb/r$d;->t:LRb/r$m;

    .line 39
    .line 40
    iget-object v2, v2, LRb/r$m;->k:[LRb/r$o;

    .line 41
    .line 42
    aget-object v2, v2, p0

    .line 43
    .line 44
    iget-short v3, v2, LRb/r$o;->j:S

    .line 45
    .line 46
    iput v3, p1, LXb/w;->n:I

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    iput-object v4, p1, LXb/w;->o:Ljava/lang/String;

    .line 50
    .line 51
    const/4 v5, 0x1

    .line 52
    if-eq v3, v5, :cond_2

    .line 53
    .line 54
    const/4 v5, 0x2

    .line 55
    if-eq v3, v5, :cond_2

    .line 56
    .line 57
    const/4 v5, 0x3

    .line 58
    if-eq v3, v5, :cond_2

    .line 59
    .line 60
    const/4 v5, 0x4

    .line 61
    if-eq v3, v5, :cond_2

    .line 62
    .line 63
    const/4 v5, 0x5

    .line 64
    if-eq v3, v5, :cond_2

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    iget v2, v2, LRb/r$o;->l:I

    .line 68
    .line 69
    iget-object v3, v0, LRb/r$d;->s:LRb/r$j;

    .line 70
    .line 71
    iget-object v3, v3, LRb/r$j;->k:[LRb/r$q;

    .line 72
    .line 73
    aget-object v2, v3, v2

    .line 74
    .line 75
    iget-object v2, v2, LRb/r$q;->j:LQb/l$c;

    .line 76
    .line 77
    new-instance v3, LQb/k;

    .line 78
    .line 79
    invoke-direct {v3, v2, v1}, LQb/k;-><init>(LQb/l$c;Z)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3}, LQb/k;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    iput-object v2, p1, LXb/w;->o:Ljava/lang/String;

    .line 87
    .line 88
    :goto_2
    aget-object p1, p2, p0

    .line 89
    .line 90
    new-instance v2, LQb/k;

    .line 91
    .line 92
    iget-object v3, v0, LRb/r$d;->t:LRb/r$m;

    .line 93
    .line 94
    iget-object v3, v3, LRb/r$m;->k:[LRb/r$o;

    .line 95
    .line 96
    aget-object v3, v3, p0

    .line 97
    .line 98
    iget-object v3, v3, LRb/r$o;->k:LQb/l$c;

    .line 99
    .line 100
    invoke-direct {v2, v3, v1}, LQb/k;-><init>(LQb/l$c;Z)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, LQb/k;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    iput-object v2, p1, LXb/w;->p:Ljava/lang/String;

    .line 108
    .line 109
    aget-object p1, p2, p0

    .line 110
    .line 111
    iput-object v4, p1, LXb/w;->q:Ljava/lang/String;

    .line 112
    .line 113
    iput-object v4, p1, LXb/w;->r:LXb/v;

    .line 114
    .line 115
    add-int/lit8 p0, p0, 0x1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    return-void
.end method

.method public static o(Ljava/lang/String;LXb/v;[LXb/w;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    array-length v1, p2

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, LXb/w;->G:Ljava/util/Map;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    :try_start_0
    array-length v4, p2

    .line 13
    if-ge v3, v4, :cond_1

    .line 14
    .line 15
    sget-object v4, LXb/w;->G:Ljava/util/Map;

    .line 16
    .line 17
    aget-object v5, p2, v3

    .line 18
    .line 19
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, LXb/w;

    .line 24
    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    aget-object v5, p2, v3

    .line 28
    .line 29
    iget v6, v4, LXb/w;->n:I

    .line 30
    .line 31
    iput v6, v5, LXb/w;->n:I

    .line 32
    .line 33
    iget-object v6, v4, LXb/w;->o:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v6, v5, LXb/w;->o:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v4, v4, LXb/w;->p:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v4, v5, LXb/w;->p:Ljava/lang/String;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    goto :goto_3

    .line 44
    :cond_0
    aget-object v4, p2, v3

    .line 45
    .line 46
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-lez p2, :cond_2

    .line 57
    .line 58
    new-array p2, v2, [LXb/w;

    .line 59
    .line 60
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, [LXb/w;

    .line 65
    .line 66
    invoke-static {p0, p1, p2}, LXb/w;->q(Ljava/lang/String;LXb/v;[LXb/w;)V

    .line 67
    .line 68
    .line 69
    :goto_2
    array-length p0, p2

    .line 70
    if-ge v2, p0, :cond_2

    .line 71
    .line 72
    sget-object p0, LXb/w;->G:Ljava/util/Map;

    .line 73
    .line 74
    aget-object p1, p2, v2

    .line 75
    .line 76
    invoke-interface {p0, p1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    add-int/lit8 v2, v2, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    monitor-exit v1

    .line 83
    return-void

    .line 84
    :goto_3
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    throw p0
.end method

.method public static p(Ljava/lang/String;LXb/v;[LXb/w;II)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    array-length v1, p2

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, LXb/w;->G:Ljava/util/Map;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, p4, :cond_1

    .line 13
    .line 14
    :try_start_0
    sget-object v4, LXb/w;->G:Ljava/util/Map;

    .line 15
    .line 16
    add-int v5, p3, v3

    .line 17
    .line 18
    aget-object v6, p2, v5

    .line 19
    .line 20
    invoke-interface {v4, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, LXb/w;

    .line 25
    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    aget-object v5, p2, v5

    .line 29
    .line 30
    iget v6, v4, LXb/w;->n:I

    .line 31
    .line 32
    iput v6, v5, LXb/w;->n:I

    .line 33
    .line 34
    iget-object v6, v4, LXb/w;->o:Ljava/lang/String;

    .line 35
    .line 36
    iput-object v6, v5, LXb/w;->o:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v4, v4, LXb/w;->p:Ljava/lang/String;

    .line 39
    .line 40
    iput-object v4, v5, LXb/w;->p:Ljava/lang/String;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto :goto_3

    .line 45
    :cond_0
    aget-object v4, p2, v5

    .line 46
    .line 47
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-lez p2, :cond_2

    .line 58
    .line 59
    new-array p2, v2, [LXb/w;

    .line 60
    .line 61
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, [LXb/w;

    .line 66
    .line 67
    invoke-static {p0, p1, p2}, LXb/w;->q(Ljava/lang/String;LXb/v;[LXb/w;)V

    .line 68
    .line 69
    .line 70
    :goto_2
    array-length p0, p2

    .line 71
    if-ge v2, p0, :cond_2

    .line 72
    .line 73
    sget-object p0, LXb/w;->G:Ljava/util/Map;

    .line 74
    .line 75
    aget-object p1, p2, v2

    .line 76
    .line 77
    invoke-interface {p0, p1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    add-int/lit8 v2, v2, 0x1

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    monitor-exit v1

    .line 84
    return-void

    .line 85
    :goto_3
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    throw p0
.end method

.method public static q(Ljava/lang/String;LXb/v;[LXb/w;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LXb/w;->G:Ljava/util/Map;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "ncacn_np:"

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v3, "[\\PIPE\\lsarpc]"

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2, p1}, LQb/f;->e(Ljava/lang/String;LXb/v;)LQb/f;

    .line 28
    .line 29
    .line 30
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 31
    const/16 v2, 0x2e

    .line 32
    .line 33
    :try_start_1
    invoke-virtual {p0, v2}, Ljava/lang/String;->indexOf(I)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-lez v2, :cond_0

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    invoke-static {v4}, Ljava/lang/Character;->isDigit(C)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-nez v4, :cond_0

    .line 49
    .line 50
    invoke-virtual {p0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    goto :goto_1

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    move-object v2, v1

    .line 57
    :goto_0
    move-object v1, p1

    .line 58
    goto :goto_3

    .line 59
    :cond_0
    :goto_1
    new-instance v2, LRb/a;

    .line 60
    .line 61
    new-instance v3, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v4, "\\\\"

    .line 67
    .line 68
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    const/16 v3, 0x800

    .line 79
    .line 80
    invoke-direct {v2, p1, p0, v3}, LRb/a;-><init>(LQb/f;Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    .line 82
    .line 83
    :try_start_2
    invoke-static {p1, v2, p2}, LXb/w;->n(LQb/f;LRb/a;[LXb/w;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 84
    .line 85
    .line 86
    if-eqz p1, :cond_1

    .line 87
    .line 88
    :try_start_3
    invoke-virtual {v2}, LRb/a;->c()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, LQb/f;->b()V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :catchall_1
    move-exception p0

    .line 96
    goto :goto_4

    .line 97
    :cond_1
    :goto_2
    monitor-exit v0

    .line 98
    return-void

    .line 99
    :catchall_2
    move-exception p0

    .line 100
    goto :goto_0

    .line 101
    :catchall_3
    move-exception p0

    .line 102
    move-object v2, v1

    .line 103
    :goto_3
    if-eqz v1, :cond_3

    .line 104
    .line 105
    if-eqz v2, :cond_2

    .line 106
    .line 107
    invoke-virtual {v2}, LRb/a;->c()V

    .line 108
    .line 109
    .line 110
    :cond_2
    invoke-virtual {v1}, LQb/f;->b()V

    .line 111
    .line 112
    .line 113
    :cond_3
    throw p0

    .line 114
    :goto_4
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 115
    throw p0
.end method

.method public static s(LQb/l$b;)[B
    .locals 6

    .line 1
    iget-byte v0, p0, LQb/l$b;->k:B

    .line 2
    .line 3
    mul-int/lit8 v1, v0, 0x4

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    add-int/2addr v1, v2

    .line 8
    new-array v1, v1, [B

    .line 9
    .line 10
    iget-byte v3, p0, LQb/l$b;->j:B

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    aput-byte v3, v1, v4

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    aput-byte v0, v1, v3

    .line 17
    .line 18
    iget-object v0, p0, LQb/l$b;->l:[B

    .line 19
    .line 20
    const/4 v3, 0x6

    .line 21
    const/4 v5, 0x2

    .line 22
    invoke-static {v0, v4, v1, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-byte v0, p0, LQb/l$b;->k:B

    .line 26
    .line 27
    if-ge v4, v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, LQb/l$b;->m:[I

    .line 30
    .line 31
    aget v0, v0, v4

    .line 32
    .line 33
    invoke-static {v0, v1, v2}, LYb/c;->v(I[BI)I

    .line 34
    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x4

    .line 37
    .line 38
    add-int/lit8 v4, v4, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-object v1
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LXb/w;->r()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, LXb/w;->n:I

    .line 9
    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    const-string v2, ""

    .line 13
    .line 14
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LQb/l$b;->m:[I

    .line 25
    .line 26
    iget-byte v2, p0, LQb/l$b;->k:B

    .line 27
    .line 28
    add-int/lit8 v2, v2, -0x1

    .line 29
    .line 30
    aget v1, v1, v2

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0

    .line 40
    :cond_1
    const/4 v1, 0x3

    .line 41
    if-ne v0, v1, :cond_2

    .line 42
    .line 43
    return-object v2

    .line 44
    :cond_2
    iget-object v0, p0, LXb/w;->p:Ljava/lang/String;

    .line 45
    .line 46
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LXb/w;->r()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, LXb/w;->n:I

    .line 9
    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, LXb/w;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0}, LXb/w;->c()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    sub-int/2addr v1, v2

    .line 31
    add-int/lit8 v1, v1, -0x1

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0

    .line 39
    :cond_1
    iget-object v0, p0, LXb/w;->o:Ljava/lang/String;

    .line 40
    .line 41
    return-object v0
.end method

.method public e()LXb/w;
    .locals 7

    .line 1
    new-instance v6, LXb/w;

    .line 2
    .line 3
    iget-object v3, p0, LXb/w;->o:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0}, LXb/w;->k()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    const/4 v5, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    :goto_0
    const/4 v2, 0x3

    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v0, v6

    .line 20
    move-object v1, p0

    .line 21
    invoke-direct/range {v0 .. v5}, LXb/w;-><init>(LQb/l$b;ILjava/lang/String;Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    return-object v6
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    instance-of v0, p1, LXb/w;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    check-cast p1, LXb/w;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    if-ne p1, p0, :cond_0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    iget-byte v2, p1, LQb/l$b;->k:B

    .line 13
    .line 14
    iget-byte v3, p0, LQb/l$b;->k:B

    .line 15
    .line 16
    if-ne v2, v3, :cond_5

    .line 17
    .line 18
    :goto_0
    add-int/lit8 v2, v3, -0x1

    .line 19
    .line 20
    if-lez v3, :cond_2

    .line 21
    .line 22
    iget-object v3, p1, LQb/l$b;->m:[I

    .line 23
    .line 24
    aget v3, v3, v2

    .line 25
    .line 26
    iget-object v4, p0, LQb/l$b;->m:[I

    .line 27
    .line 28
    aget v4, v4, v2

    .line 29
    .line 30
    if-eq v3, v4, :cond_1

    .line 31
    .line 32
    return v1

    .line 33
    :cond_1
    move v3, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 v2, 0x0

    .line 36
    :goto_1
    const/4 v3, 0x6

    .line 37
    if-ge v2, v3, :cond_4

    .line 38
    .line 39
    iget-object v3, p1, LQb/l$b;->l:[B

    .line 40
    .line 41
    aget-byte v3, v3, v2

    .line 42
    .line 43
    iget-object v4, p0, LQb/l$b;->l:[B

    .line 44
    .line 45
    aget-byte v4, v4, v2

    .line 46
    .line 47
    if-eq v3, v4, :cond_3

    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_4
    iget-byte p1, p1, LQb/l$b;->j:B

    .line 54
    .line 55
    iget-byte v2, p0, LQb/l$b;->j:B

    .line 56
    .line 57
    if-ne p1, v2, :cond_5

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    :cond_5
    return v1
.end method

.method public f(Ljava/lang/String;LXb/v;I)[LXb/w;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LXb/w;->n:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    new-array p1, p1, [LXb/w;

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-virtual {p0}, LXb/w;->e()LXb/w;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LXb/w;->G:Ljava/util/Map;

    .line 18
    .line 19
    monitor-enter v1

    .line 20
    const/4 v2, 0x0

    .line 21
    :try_start_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v4, "ncacn_np:"

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v4, "[\\PIPE\\samr]"

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {v3, p2}, LQb/f;->e(Ljava/lang/String;LXb/v;)LQb/f;

    .line 44
    .line 45
    .line 46
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 47
    :try_start_1
    new-instance v3, LRb/q;

    .line 48
    .line 49
    const/16 v4, 0x30

    .line 50
    .line 51
    invoke-direct {v3, p2, p1, v4}, LRb/q;-><init>(LQb/f;Ljava/lang/String;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 52
    .line 53
    .line 54
    :try_start_2
    new-instance p1, LRb/p;

    .line 55
    .line 56
    const/16 v4, 0x200

    .line 57
    .line 58
    invoke-direct {p1, p2, v3, v4, v0}, LRb/p;-><init>(LQb/f;LRb/q;ILQb/l$b;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 59
    .line 60
    .line 61
    :try_start_3
    invoke-virtual {p0}, LXb/w;->i()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-static {p2, p1, v0, v2, p3}, LXb/w;->g(LQb/f;LRb/p;LXb/w;II)[LXb/w;

    .line 66
    .line 67
    .line 68
    move-result-object p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 69
    if-eqz p2, :cond_1

    .line 70
    .line 71
    :try_start_4
    invoke-virtual {p1}, LRb/p;->c()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, LRb/q;->c()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, LQb/f;->b()V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception p1

    .line 82
    goto :goto_3

    .line 83
    :cond_1
    :goto_0
    monitor-exit v1

    .line 84
    return-object p3

    .line 85
    :catchall_1
    move-exception p3

    .line 86
    :goto_1
    move-object v2, p2

    .line 87
    goto :goto_2

    .line 88
    :catchall_2
    move-exception p3

    .line 89
    move-object p1, v2

    .line 90
    goto :goto_1

    .line 91
    :catchall_3
    move-exception p3

    .line 92
    move-object p1, v2

    .line 93
    move-object v3, p1

    .line 94
    goto :goto_1

    .line 95
    :catchall_4
    move-exception p3

    .line 96
    move-object p1, v2

    .line 97
    move-object v3, p1

    .line 98
    :goto_2
    if-eqz v2, :cond_4

    .line 99
    .line 100
    if-eqz v3, :cond_3

    .line 101
    .line 102
    if-eqz p1, :cond_2

    .line 103
    .line 104
    invoke-virtual {p1}, LRb/p;->c()V

    .line 105
    .line 106
    .line 107
    :cond_2
    invoke-virtual {v3}, LRb/q;->c()V

    .line 108
    .line 109
    .line 110
    :cond_3
    invoke-virtual {v2}, LQb/f;->b()V

    .line 111
    .line 112
    .line 113
    :cond_4
    throw p3

    .line 114
    :goto_3
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 115
    throw p1
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, LQb/l$b;->l:[B

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    aget-byte v0, v0, v1

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-byte v2, p0, LQb/l$b;->k:B

    .line 8
    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, LQb/l$b;->m:[I

    .line 12
    .line 13
    aget v2, v2, v1

    .line 14
    .line 15
    const v3, 0x1003f

    .line 16
    .line 17
    .line 18
    mul-int v2, v2, v3

    .line 19
    .line 20
    add-int/2addr v0, v2

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return v0
.end method

.method public i()I
    .locals 2

    .line 1
    invoke-virtual {p0}, LXb/w;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x3

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LQb/l$b;->m:[I

    .line 9
    .line 10
    iget-byte v1, p0, LQb/l$b;->k:B

    .line 11
    .line 12
    add-int/lit8 v1, v1, -0x1

    .line 13
    .line 14
    aget v0, v0, v1

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v1, "This SID is a domain sid"

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v0
.end method

.method public k()I
    .locals 1

    .line 1
    iget-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LXb/w;->r()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, LXb/w;->n:I

    .line 9
    .line 10
    return v0
.end method

.method public l()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LXb/w;->r()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, LXb/w;->B:[Ljava/lang/String;

    .line 9
    .line 10
    iget v1, p0, LXb/w;->n:I

    .line 11
    .line 12
    aget-object v0, v0, v1

    .line 13
    .line 14
    return-object v0
.end method

.method public m(Ljava/lang/String;LXb/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [LXb/w;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput-object p0, v0, v1

    .line 6
    .line 7
    invoke-static {p1, p2, v0}, LXb/w;->o(Ljava/lang/String;LXb/v;[LXb/w;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public r()V
    .locals 3

    .line 1
    iget-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    iget-object v2, p0, LXb/w;->r:LXb/v;

    .line 7
    .line 8
    invoke-virtual {p0, v0, v2}, LXb/w;->m(Ljava/lang/String;LXb/v;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    :catch_0
    iput-object v1, p0, LXb/w;->q:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v1, p0, LXb/w;->r:LXb/v;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    iput-object v1, p0, LXb/w;->q:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v1, p0, LXb/w;->r:LXb/v;

    .line 20
    .line 21
    throw v0

    .line 22
    :cond_0
    :goto_0
    return-void
.end method

.method public t()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LXb/w;->q:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LXb/w;->r()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LXb/w;->o:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_5

    .line 11
    .line 12
    iget v1, p0, LXb/w;->n:I

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    if-ne v1, v2, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 v2, 0x5

    .line 19
    if-eq v1, v2, :cond_3

    .line 20
    .line 21
    const-string v1, "BUILTIN"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LXb/w;->o:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, "\\"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, LXb/w;->p:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    :goto_0
    iget v0, p0, LXb/w;->n:I

    .line 56
    .line 57
    const/16 v1, 0x8

    .line 58
    .line 59
    if-ne v0, v1, :cond_4

    .line 60
    .line 61
    invoke-virtual {p0}, LXb/w;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    goto :goto_1

    .line 66
    :cond_4
    iget-object v0, p0, LXb/w;->p:Ljava/lang/String;

    .line 67
    .line 68
    :goto_1
    return-object v0

    .line 69
    :cond_5
    invoke-virtual {p0}, LXb/w;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 13

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "S-"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-byte v1, p0, LQb/l$b;->j:B

    .line 12
    .line 13
    and-int/lit16 v1, v1, 0xff

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, "-"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v2, p0, LQb/l$b;->l:[B

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    aget-byte v4, v2, v3

    .line 31
    .line 32
    if-nez v4, :cond_2

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    aget-byte v2, v2, v4

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const-wide/16 v5, 0x0

    .line 41
    .line 42
    const/4 v2, 0x5

    .line 43
    move-wide v7, v5

    .line 44
    :goto_0
    if-le v2, v4, :cond_1

    .line 45
    .line 46
    iget-object v9, p0, LQb/l$b;->l:[B

    .line 47
    .line 48
    aget-byte v9, v9, v2

    .line 49
    .line 50
    int-to-long v9, v9

    .line 51
    const-wide/16 v11, 0xff

    .line 52
    .line 53
    and-long/2addr v9, v11

    .line 54
    long-to-int v11, v7

    .line 55
    shl-long/2addr v9, v11

    .line 56
    add-long/2addr v5, v9

    .line 57
    const-wide/16 v9, 0x8

    .line 58
    .line 59
    add-long/2addr v7, v9

    .line 60
    add-int/lit8 v2, v2, -0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    :goto_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v0, "0x"

    .line 88
    .line 89
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v2, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget-object v0, p0, LQb/l$b;->l:[B

    .line 105
    .line 106
    const/4 v4, 0x6

    .line 107
    invoke-static {v0, v3, v4}, LYb/e;->f([BII)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    :goto_2
    iget-byte v2, p0, LQb/l$b;->k:B

    .line 119
    .line 120
    if-ge v3, v2, :cond_3

    .line 121
    .line 122
    new-instance v2, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, LQb/l$b;->m:[I

    .line 134
    .line 135
    aget v0, v0, v3

    .line 136
    .line 137
    int-to-long v4, v0

    .line 138
    const-wide v6, 0xffffffffL

    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    and-long/2addr v4, v6

    .line 144
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    add-int/lit8 v3, v3, 0x1

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_3
    return-object v0
.end method

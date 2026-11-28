.class public LLb/C;
.super Lgb/l$b;
.source "SourceFile"

# interfaces
.implements Ldb/y;


# static fields
.field public static final j:Lorg/slf4j/Logger;

.field public static final k:[Ljava/lang/String;

.field public static final l:I = 0x1

.field public static m:LLb/C;

.field public static n:LLb/C;

.field public static o:LLb/C;


# instance fields
.field public e:I

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Ldb/d;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const-class v0, LLb/C;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/C;->j:Lorg/slf4j/Logger;

    .line 8
    .line 9
    const-string v8, "Invalid"

    .line 10
    .line 11
    const-string v9, "Unknown"

    .line 12
    .line 13
    const-string v1, "0"

    .line 14
    .line 15
    const-string v2, "User"

    .line 16
    .line 17
    const-string v3, "Domain group"

    .line 18
    .line 19
    const-string v4, "Domain"

    .line 20
    .line 21
    const-string v5, "Local group"

    .line 22
    .line 23
    const-string v6, "Builtin group"

    .line 24
    .line 25
    const-string v7, "Deleted"

    .line 26
    .line 27
    filled-new-array/range {v1 .. v9}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LLb/C;->k:[Ljava/lang/String;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    sput-object v0, LLb/C;->m:LLb/C;

    .line 35
    .line 36
    sput-object v0, LLb/C;->n:LLb/C;

    .line 37
    .line 38
    sput-object v0, LLb/C;->o:LLb/C;

    .line 39
    .line 40
    :try_start_0
    new-instance v0, LLb/C;

    .line 41
    .line 42
    const-string v1, "S-1-1-0"

    .line 43
    .line 44
    invoke-direct {v0, v1}, LLb/C;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LLb/C;->m:LLb/C;

    .line 48
    .line 49
    new-instance v0, LLb/C;

    .line 50
    .line 51
    const-string v1, "S-1-3-0"

    .line 52
    .line 53
    invoke-direct {v0, v1}, LLb/C;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sput-object v0, LLb/C;->n:LLb/C;

    .line 57
    .line 58
    new-instance v0, LLb/C;

    .line 59
    .line 60
    const-string v1, "S-1-5-18"

    .line 61
    .line 62
    invoke-direct {v0, v1}, LLb/C;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sput-object v0, LLb/C;->o:LLb/C;
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :catch_0
    move-exception v0

    .line 69
    sget-object v1, LLb/C;->j:Lorg/slf4j/Logger;

    .line 70
    .line 71
    const-string v2, "Failed to create builtin SIDs"

    .line 72
    .line 73
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    :goto_0
    return-void
.end method

.method public constructor <init>(LLb/C;I)V
    .locals 3

    .line 34
    invoke-direct {p0}, Lgb/l$b;-><init>()V

    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, LLb/C;->f:Ljava/lang/String;

    .line 36
    iput-object v0, p0, LLb/C;->g:Ljava/lang/String;

    .line 37
    iput-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 38
    iput-object v0, p0, LLb/C;->i:Ldb/d;

    .line 39
    iget-byte v0, p1, Lgb/l$b;->a:B

    iput-byte v0, p0, Lgb/l$b;->a:B

    .line 40
    iget-object v0, p1, Lgb/l$b;->c:[B

    iput-object v0, p0, Lgb/l$b;->c:[B

    .line 41
    iget-byte v0, p1, Lgb/l$b;->b:B

    add-int/lit8 v0, v0, 0x1

    int-to-byte v0, v0

    iput-byte v0, p0, Lgb/l$b;->b:B

    .line 42
    new-array v0, v0, [I

    iput-object v0, p0, Lgb/l$b;->d:[I

    const/4 v0, 0x0

    .line 43
    :goto_0
    iget-byte v1, p1, Lgb/l$b;->b:B

    if-ge v0, v1, :cond_0

    .line 44
    iget-object v1, p0, Lgb/l$b;->d:[I

    iget-object v2, p1, Lgb/l$b;->d:[I

    aget v2, v2, v0

    aput v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 45
    :cond_0
    iget-object p1, p0, Lgb/l$b;->d:[I

    aput p2, p1, v0

    return-void
.end method

.method public constructor <init>(LLb/C;LLb/C;)V
    .locals 4

    .line 46
    invoke-direct {p0}, Lgb/l$b;-><init>()V

    const/4 v0, 0x0

    .line 47
    iput-object v0, p0, LLb/C;->f:Ljava/lang/String;

    .line 48
    iput-object v0, p0, LLb/C;->g:Ljava/lang/String;

    .line 49
    iput-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 50
    iput-object v0, p0, LLb/C;->i:Ldb/d;

    .line 51
    iget-byte v0, p1, Lgb/l$b;->a:B

    iput-byte v0, p0, Lgb/l$b;->a:B

    .line 52
    iget-object v0, p1, Lgb/l$b;->c:[B

    iput-object v0, p0, Lgb/l$b;->c:[B

    .line 53
    iget-byte v0, p1, Lgb/l$b;->b:B

    iget-byte v1, p2, Lgb/l$b;->b:B

    add-int/2addr v0, v1

    int-to-byte v0, v0

    iput-byte v0, p0, Lgb/l$b;->b:B

    .line 54
    new-array v0, v0, [I

    iput-object v0, p0, Lgb/l$b;->d:[I

    const/4 v0, 0x0

    .line 55
    :goto_0
    iget-byte v1, p1, Lgb/l$b;->b:B

    if-ge v0, v1, :cond_0

    .line 56
    iget-object v1, p0, Lgb/l$b;->d:[I

    iget-object v2, p1, Lgb/l$b;->d:[I

    aget v2, v2, v0

    aput v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 57
    :cond_0
    :goto_1
    iget-byte v0, p1, Lgb/l$b;->b:B

    iget-byte v2, p2, Lgb/l$b;->b:B

    add-int/2addr v2, v0

    if-ge v1, v2, :cond_1

    .line 58
    iget-object v2, p0, Lgb/l$b;->d:[I

    iget-object v3, p2, Lgb/l$b;->d:[I

    sub-int v0, v1, v0

    aget v0, v3, v0

    aput v0, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public constructor <init>(Lgb/l$b;ILjava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 59
    invoke-direct {p0}, Lgb/l$b;-><init>()V

    const/4 v0, 0x0

    .line 60
    iput-object v0, p0, LLb/C;->f:Ljava/lang/String;

    .line 61
    iput-object v0, p0, LLb/C;->g:Ljava/lang/String;

    .line 62
    iput-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 63
    iput-object v0, p0, LLb/C;->i:Ldb/d;

    .line 64
    iget-byte v0, p1, Lgb/l$b;->a:B

    iput-byte v0, p0, Lgb/l$b;->a:B

    .line 65
    iget-byte v0, p1, Lgb/l$b;->b:B

    iput-byte v0, p0, Lgb/l$b;->b:B

    .line 66
    iget-object v1, p1, Lgb/l$b;->c:[B

    iput-object v1, p0, Lgb/l$b;->c:[B

    .line 67
    iget-object v1, p1, Lgb/l$b;->d:[I

    iput-object v1, p0, Lgb/l$b;->d:[I

    .line 68
    iput p2, p0, LLb/C;->e:I

    .line 69
    iput-object p3, p0, LLb/C;->f:Ljava/lang/String;

    .line 70
    iput-object p4, p0, LLb/C;->g:Ljava/lang/String;

    if-eqz p5, :cond_0

    add-int/lit8 v0, v0, -0x1

    int-to-byte p2, v0

    .line 71
    iput-byte p2, p0, Lgb/l$b;->b:B

    .line 72
    new-array p2, p2, [I

    iput-object p2, p0, Lgb/l$b;->d:[I

    const/4 p2, 0x0

    .line 73
    :goto_0
    iget-byte p3, p0, Lgb/l$b;->b:B

    if-ge p2, p3, :cond_0

    .line 74
    iget-object p3, p0, Lgb/l$b;->d:[I

    iget-object p4, p1, Lgb/l$b;->d:[I

    aget p4, p4, p2

    aput p4, p3, p2

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 15
    invoke-direct {p0}, Lgb/l$b;-><init>()V

    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, LLb/C;->f:Ljava/lang/String;

    .line 17
    iput-object v0, p0, LLb/C;->g:Ljava/lang/String;

    .line 18
    iput-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 19
    iput-object v0, p0, LLb/C;->i:Ldb/d;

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

    iput-byte p1, p0, Lgb/l$b;->a:B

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

    iput-object p1, p0, Lgb/l$b;->c:[B

    const/4 p1, 0x5

    :goto_1
    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-lez v5, :cond_1

    .line 28
    iget-object v3, p0, Lgb/l$b;->c:[B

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

    iput-byte p1, p0, Lgb/l$b;->b:B

    if-lez p1, :cond_2

    .line 30
    new-array p1, p1, [I

    iput-object p1, p0, Lgb/l$b;->d:[I

    const/4 p1, 0x0

    .line 31
    :goto_2
    iget-byte v1, p0, Lgb/l$b;->b:B

    if-ge p1, v1, :cond_2

    .line 32
    iget-object v1, p0, Lgb/l$b;->d:[I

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
    new-instance v0, LLb/O;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Bad textual SID format: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, LLb/O;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public constructor <init>([BI)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lgb/l$b;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LLb/C;->f:Ljava/lang/String;

    .line 3
    iput-object v0, p0, LLb/C;->g:Ljava/lang/String;

    .line 4
    iput-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 5
    iput-object v0, p0, LLb/C;->i:Ldb/d;

    add-int/lit8 v0, p2, 0x1

    .line 6
    aget-byte v1, p1, p2

    iput-byte v1, p0, Lgb/l$b;->a:B

    add-int/lit8 v1, p2, 0x2

    .line 7
    aget-byte v0, p1, v0

    iput-byte v0, p0, Lgb/l$b;->b:B

    const/4 v0, 0x6

    .line 8
    new-array v2, v0, [B

    iput-object v2, p0, Lgb/l$b;->c:[B

    const/4 v3, 0x0

    .line 9
    invoke-static {p1, v1, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/lit8 p2, p2, 0x8

    .line 10
    iget-byte v0, p0, Lgb/l$b;->b:B

    const/16 v1, 0x64

    if-gt v0, v1, :cond_1

    .line 11
    new-array v0, v0, [I

    iput-object v0, p0, Lgb/l$b;->d:[I

    .line 12
    :goto_0
    iget-byte v0, p0, Lgb/l$b;->b:B

    if-ge v3, v0, :cond_0

    .line 13
    iget-object v0, p0, Lgb/l$b;->d:[I

    invoke-static {p1, p2}, LFb/a;->b([BI)I

    move-result v1

    aput v1, v0, v3

    add-int/lit8 p2, p2, 0x4

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-void

    .line 14
    :cond_1
    new-instance p1, Ldb/x;

    const-string p2, "Invalid SID sub_authority_count"

    invoke-direct {p1, p2}, Ldb/x;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static a0(Lgb/l$b;)[B
    .locals 6

    .line 1
    iget-byte v0, p0, Lgb/l$b;->b:B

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
    iget-byte v3, p0, Lgb/l$b;->a:B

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
    iget-object v0, p0, Lgb/l$b;->c:[B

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
    iget-byte v0, p0, Lgb/l$b;->b:B

    .line 26
    .line 27
    if-ge v4, v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lgb/l$b;->d:[I

    .line 30
    .line 31
    aget v0, v0, v4

    .line 32
    .line 33
    invoke-static {v0, v1, v2}, LNb/c;->v(I[BI)I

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
.method public C()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lgb/l$b;->d:[I

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x1

    .line 8
    :goto_0
    if-ge v4, v1, :cond_1

    .line 9
    .line 10
    aget v6, v0, v4

    .line 11
    .line 12
    if-eqz v5, :cond_0

    .line 13
    .line 14
    if-nez v6, :cond_0

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v5, 0x0

    .line 19
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return v5
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-byte v0, p0, Lgb/l$b;->b:B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public H(Ljava/lang/String;Ldb/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [LLb/C;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput-object p0, v0, v1

    .line 6
    .line 7
    invoke-interface {p2}, Ldb/d;->l()Ldb/z;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1, p2, p1, v0}, Ldb/z;->d(Ldb/d;Ljava/lang/String;[Ldb/y;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public J()V
    .locals 4

    .line 1
    iget-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    iget-object v2, p0, LLb/C;->i:Ldb/d;

    .line 7
    .line 8
    invoke-virtual {p0, v0, v2}, LLb/C;->H(Ljava/lang/String;Ldb/d;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    :goto_0
    iput-object v1, p0, LLb/C;->h:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v1, p0, LLb/C;->i:Ldb/d;

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :catch_0
    move-exception v0

    .line 19
    :try_start_1
    sget-object v2, LLb/C;->j:Lorg/slf4j/Logger;

    .line 20
    .line 21
    const-string v3, "Failed to resolve SID"

    .line 22
    .line 23
    invoke-interface {v2, v3, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iput-object v1, p0, LLb/C;->h:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v1, p0, LLb/C;->i:Ldb/d;

    .line 30
    .line 31
    throw v0

    .line 32
    :cond_0
    :goto_2
    return-void
.end method

.method public X()[B
    .locals 1

    .line 1
    invoke-static {p0}, LLb/C;->a0(Lgb/l$b;)[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public c()I
    .locals 2

    .line 1
    invoke-virtual {p0}, LLb/C;->getType()I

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
    iget-object v0, p0, Lgb/l$b;->d:[I

    .line 9
    .line 10
    iget-byte v1, p0, Lgb/l$b;->b:B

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

.method public e()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LLb/C;->J()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, LLb/C;->e:I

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
    iget-object v1, p0, Lgb/l$b;->d:[I

    .line 25
    .line 26
    iget-byte v2, p0, Lgb/l$b;->b:B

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
    iget-object v0, p0, LLb/C;->g:Ljava/lang/String;

    .line 45
    .line 46
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    instance-of v0, p1, LLb/C;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    check-cast p1, LLb/C;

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
    iget-byte v2, p1, Lgb/l$b;->b:B

    .line 13
    .line 14
    iget-byte v3, p0, Lgb/l$b;->b:B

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
    iget-object v3, p1, Lgb/l$b;->d:[I

    .line 23
    .line 24
    aget v3, v3, v2

    .line 25
    .line 26
    iget-object v4, p0, Lgb/l$b;->d:[I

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
    iget-object v3, p1, Lgb/l$b;->c:[B

    .line 40
    .line 41
    aget-byte v3, v3, v2

    .line 42
    .line 43
    iget-object v4, p0, Lgb/l$b;->c:[B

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
    iget-byte p1, p1, Lgb/l$b;->a:B

    .line 54
    .line 55
    iget-byte v2, p0, Lgb/l$b;->a:B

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

.method public f()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LLb/C;->J()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, LLb/C;->k:[Ljava/lang/String;

    .line 9
    .line 10
    iget v1, p0, LLb/C;->e:I

    .line 11
    .line 12
    aget-object v0, v0, v1

    .line 13
    .line 14
    return-object v0
.end method

.method public g()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LLb/C;->J()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LLb/C;->f:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_5

    .line 11
    .line 12
    iget v1, p0, LLb/C;->e:I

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
    iget-object v1, p0, LLb/C;->f:Ljava/lang/String;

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
    iget-object v1, p0, LLb/C;->g:Ljava/lang/String;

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
    iget v0, p0, LLb/C;->e:I

    .line 56
    .line 57
    const/16 v1, 0x8

    .line 58
    .line 59
    if-ne v0, v1, :cond_4

    .line 60
    .line 61
    invoke-virtual {p0}, LLb/C;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    goto :goto_1

    .line 66
    :cond_4
    iget-object v0, p0, LLb/C;->g:Ljava/lang/String;

    .line 67
    .line 68
    :goto_1
    return-object v0

    .line 69
    :cond_5
    invoke-virtual {p0}, LLb/C;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    return-object v0
.end method

.method public getType()I
    .locals 1

    .line 1
    iget-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LLb/C;->J()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, LLb/C;->e:I

    .line 9
    .line 10
    return v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lgb/l$b;->c:[B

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
    iget-byte v2, p0, Lgb/l$b;->b:B

    .line 8
    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, Lgb/l$b;->d:[I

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

.method public bridge synthetic i()Ldb/y;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/C;->p()LLb/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public j()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LLb/C;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LLb/C;->J()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, LLb/C;->e:I

    .line 9
    .line 10
    const/16 v1, 0x8

    .line 11
    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, LLb/C;->toString()Ljava/lang/String;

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
    invoke-virtual {p0}, LLb/C;->e()Ljava/lang/String;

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
    iget-object v0, p0, LLb/C;->f:Ljava/lang/String;

    .line 40
    .line 41
    return-object v0
.end method

.method public p()LLb/C;
    .locals 7

    .line 1
    new-instance v6, LLb/C;

    .line 2
    .line 3
    iget-object v3, p0, LLb/C;->f:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0}, LLb/C;->getType()I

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
    invoke-direct/range {v0 .. v5}, LLb/C;-><init>(Lgb/l$b;ILjava/lang/String;Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    return-object v6
.end method

.method public s(Ljava/lang/String;Ldb/d;I)[Ldb/y;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, LLb/C;->e:I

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
    new-array p1, p1, [LLb/C;

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-interface {p2}, Ldb/d;->l()Ldb/z;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0}, LLb/C;->p()LLb/C;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {p0}, LLb/C;->c()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    move-object v1, p2

    .line 26
    move-object v2, p1

    .line 27
    move v5, p3

    .line 28
    invoke-interface/range {v0 .. v5}, Ldb/z;->e(Ldb/d;Ljava/lang/String;Ldb/y;II)[Ldb/y;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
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
    iget-byte v1, p0, Lgb/l$b;->a:B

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
    iget-object v2, p0, Lgb/l$b;->c:[B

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
    iget-object v9, p0, Lgb/l$b;->c:[B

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
    iget-object v0, p0, Lgb/l$b;->c:[B

    .line 105
    .line 106
    const/4 v4, 0x6

    .line 107
    invoke-static {v0, v3, v4}, LNb/e;->f([BII)Ljava/lang/String;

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
    iget-byte v2, p0, Lgb/l$b;->b:B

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
    iget-object v0, p0, Lgb/l$b;->d:[I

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

.method public u(Ljava/lang/String;Ldb/d;)V
    .locals 0

    .line 1
    iput-object p2, p0, LLb/C;->i:Ldb/d;

    .line 2
    .line 3
    iput-object p1, p0, LLb/C;->h:Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

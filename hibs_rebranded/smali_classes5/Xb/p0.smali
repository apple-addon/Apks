.class public LXb/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/DataOutput;
.implements Ljava/io/DataInput;


# static fields
.field public static final k:I = 0x842


# instance fields
.field public a:LXb/j0;

.field public b:J

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:[B

.field public j:LXb/f0;


# direct methods
.method public constructor <init>(LXb/j0;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput v0, p0, LXb/p0;->d:I

    iput v0, p0, LXb/p0;->h:I

    const/16 v0, 0x8

    .line 4
    new-array v0, v0, [B

    iput-object v0, p0, LXb/p0;->i:[B

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LXb/p0;->j:LXb/f0;

    .line 6
    iput-object p1, p0, LXb/p0;->a:LXb/j0;

    .line 7
    const-string v0, "r"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 p2, 0x11

    .line 8
    iput p2, p0, LXb/p0;->c:I

    goto :goto_0

    .line 9
    :cond_0
    const-string v0, "rw"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    const/16 p2, 0x17

    .line 10
    iput p2, p0, LXb/p0;->c:I

    .line 11
    new-instance p2, LXb/f0;

    invoke-direct {p2}, LXb/f0;-><init>()V

    iput-object p2, p0, LXb/p0;->j:LXb/f0;

    const/16 p2, 0x842

    .line 12
    iput p2, p0, LXb/p0;->h:I

    const/4 p2, 0x3

    .line 13
    iput p2, p0, LXb/p0;->d:I

    .line 14
    :goto_0
    iget p2, p0, LXb/p0;->c:I

    iget v0, p0, LXb/p0;->d:I

    const/16 v1, 0x80

    iget v2, p0, LXb/p0;->h:I

    invoke-virtual {p1, p2, v0, v1, v2}, LXb/j0;->j0(IIII)V

    .line 15
    iget-object p1, p1, LXb/j0;->n:LXb/t0;

    iget-object p1, p1, LXb/t0;->f:LXb/q0;

    iget-object p1, p1, LXb/q0;->h:LXb/s0;

    iget p2, p1, LXb/s0;->z:I

    add-int/lit8 p2, p2, -0x46

    iput p2, p0, LXb/p0;->e:I

    .line 16
    iget p1, p1, LXb/s0;->y:I

    add-int/lit8 p1, p1, -0x46

    iput p1, p0, LXb/p0;->f:I

    const-wide/16 p1, 0x0

    .line 17
    iput-wide p1, p0, LXb/p0;->b:J

    return-void

    .line 18
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Invalid mode"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;,
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    new-instance v0, LXb/j0;

    const-string v1, ""

    const/4 v2, 0x0

    invoke-direct {v0, p1, v1, v2, p3}, LXb/j0;-><init>(Ljava/lang/String;Ljava/lang/String;LXb/v;I)V

    invoke-direct {p0, v0, p2}, LXb/p0;-><init>(LXb/j0;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->a:LXb/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/j0;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getFilePointer()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LXb/p0;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public length()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->a:LXb/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/j0;->Y()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 12
    iget-object v0, p0, LXb/p0;->i:[B

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    return v1

    .line 13
    :cond_0
    iget-object v0, p0, LXb/p0;->i:[B

    aget-byte v0, v0, v2

    and-int/lit16 v0, v0, 0xff

    return v0
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 14
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LXb/p0;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    if-gtz p3, :cond_0

    return v0

    .line 2
    :cond_0
    iget-wide v1, p0, LXb/p0;->b:J

    .line 3
    iget-object v3, p0, LXb/p0;->a:LXb/j0;

    invoke-virtual {v3}, LXb/j0;->V()Z

    move-result v3

    if-nez v3, :cond_1

    .line 4
    iget-object v3, p0, LXb/p0;->a:LXb/j0;

    iget v4, p0, LXb/p0;->c:I

    const/16 v5, 0x80

    iget v6, p0, LXb/p0;->h:I

    invoke-virtual {v3, v4, v0, v5, v6}, LXb/j0;->j0(IIII)V

    .line 5
    :cond_1
    new-instance v0, LXb/U;

    invoke-direct {v0, p1, p2}, LXb/U;-><init>([BI)V

    .line 6
    :cond_2
    iget p1, p0, LXb/p0;->e:I

    if-le p3, p1, :cond_3

    goto :goto_0

    :cond_3
    move p1, p3

    .line 7
    :goto_0
    iget-object p2, p0, LXb/p0;->a:LXb/j0;

    new-instance v9, LXb/T;

    iget-object v3, p0, LXb/p0;->a:LXb/j0;

    iget v4, v3, LXb/j0;->p:I

    iget-wide v5, p0, LXb/p0;->b:J

    const/4 v8, 0x0

    move-object v3, v9

    move v7, p1

    invoke-direct/range {v3 .. v8}, LXb/T;-><init>(IJILXb/y;)V

    invoke-virtual {p2, v9, v0}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 8
    iget p2, v0, LXb/U;->I2:I

    if-gtz p2, :cond_5

    .line 9
    iget-wide p1, p0, LXb/p0;->b:J

    sub-long v3, p1, v1

    const-wide/16 v5, 0x0

    cmp-long p3, v3, v5

    if-lez p3, :cond_4

    sub-long/2addr p1, v1

    goto :goto_1

    :cond_4
    const-wide/16 p1, -0x1

    :goto_1
    long-to-int p2, p1

    return p2

    .line 10
    :cond_5
    iget-wide v3, p0, LXb/p0;->b:J

    int-to-long v5, p2

    add-long/2addr v3, v5

    iput-wide v3, p0, LXb/p0;->b:J

    sub-int/2addr p3, p2

    .line 11
    iget v5, v0, LXb/U;->y2:I

    add-int/2addr v5, p2

    iput v5, v0, LXb/U;->y2:I

    if-lez p3, :cond_6

    if-eq p2, p1, :cond_2

    :cond_6
    sub-long/2addr v3, v1

    long-to-int p1, v3

    return p1
.end method

.method public final readBoolean()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {p0, v0, v1, v2}, LXb/p0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LXb/p0;->i:[B

    .line 12
    .line 13
    aget-byte v0, v0, v1

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    :cond_0
    return v1

    .line 19
    :cond_1
    new-instance v0, LXb/i0;

    .line 20
    .line 21
    const-string v1, "EOF"

    .line 22
    .line 23
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public final readByte()B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LXb/p0;->i:[B

    .line 12
    .line 13
    aget-byte v0, v0, v2

    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    new-instance v0, LXb/i0;

    .line 17
    .line 18
    const-string v1, "EOF"

    .line 19
    .line 20
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method public final readChar()C
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LXb/p0;->i:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LYb/c;->g([BI)S

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    int-to-char v0, v0

    .line 18
    return v0

    .line 19
    :cond_0
    new-instance v0, LXb/i0;

    .line 20
    .line 21
    const-string v1, "EOF"

    .line 22
    .line 23
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public final readDouble()D
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ltz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LXb/p0;->i:[B

    .line 13
    .line 14
    invoke-static {v0, v2}, LYb/c;->a([BI)D

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    return-wide v0

    .line 19
    :cond_0
    new-instance v0, LXb/i0;

    .line 20
    .line 21
    const-string v1, "EOF"

    .line 22
    .line 23
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public final readFloat()F
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LXb/p0;->i:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LYb/c;->c([BI)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, LXb/i0;

    .line 19
    .line 20
    const-string v1, "EOF"

    .line 21
    .line 22
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public final readFully([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 5
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LXb/p0;->readFully([BII)V

    return-void
.end method

.method public final readFully([BII)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    :cond_0
    add-int v1, p2, v0

    sub-int v2, p3, v0

    .line 2
    invoke-virtual {p0, p1, v1, v2}, LXb/p0;->read([BII)I

    move-result v1

    if-ltz v1, :cond_1

    add-int/2addr v0, v1

    .line 3
    iget-wide v2, p0, LXb/p0;->b:J

    int-to-long v4, v1

    add-long/2addr v2, v4

    iput-wide v2, p0, LXb/p0;->b:J

    if-lt v0, p3, :cond_0

    return-void

    .line 4
    :cond_1
    new-instance p1, LXb/i0;

    const-string p2, "EOF"

    invoke-direct {p1, p2}, LXb/i0;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final readInt()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LXb/p0;->i:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LYb/c;->i([BI)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, LXb/i0;

    .line 19
    .line 20
    const-string v1, "EOF"

    .line 21
    .line 22
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public final readLine()Ljava/lang/String;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, -0x1

    .line 9
    :goto_0
    if-nez v2, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, LXb/p0;->read()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x1

    .line 16
    if-eq v3, v1, :cond_1

    .line 17
    .line 18
    const/16 v5, 0xa

    .line 19
    .line 20
    if-eq v3, v5, :cond_1

    .line 21
    .line 22
    const/16 v6, 0xd

    .line 23
    .line 24
    if-eq v3, v6, :cond_0

    .line 25
    .line 26
    int-to-char v4, v3

    .line 27
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-wide v6, p0, LXb/p0;->b:J

    .line 32
    .line 33
    invoke-virtual {p0}, LXb/p0;->read()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eq v2, v5, :cond_1

    .line 38
    .line 39
    iput-wide v6, p0, LXb/p0;->b:J

    .line 40
    .line 41
    :cond_1
    const/4 v2, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    if-ne v3, v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->length()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_3

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    return-object v0

    .line 53
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    return-object v0
.end method

.method public final readLong()J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ltz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LXb/p0;->i:[B

    .line 13
    .line 14
    invoke-static {v0, v2}, LYb/c;->k([BI)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    return-wide v0

    .line 19
    :cond_0
    new-instance v0, LXb/i0;

    .line 20
    .line 21
    const-string v1, "EOF"

    .line 22
    .line 23
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw v0
.end method

.method public final readShort()S
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LXb/p0;->i:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LYb/c;->g([BI)S

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, LXb/i0;

    .line 19
    .line 20
    const-string v1, "EOF"

    .line 21
    .line 22
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public final readUTF()Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LXb/p0;->readUnsignedShort()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v1, v0, [B

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {p0, v1, v2, v0}, LXb/p0;->read([BII)I

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-static {v1, v2, v0}, LYb/c;->m([BII)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object v0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    new-instance v1, LXb/i0;

    .line 18
    .line 19
    const-string v2, ""

    .line 20
    .line 21
    invoke-direct {v1, v2, v0}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    throw v1
.end method

.method public final readUnsignedByte()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LXb/p0;->i:[B

    .line 12
    .line 13
    aget-byte v0, v0, v2

    .line 14
    .line 15
    and-int/lit16 v0, v0, 0xff

    .line 16
    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, LXb/i0;

    .line 19
    .line 20
    const-string v1, "EOF"

    .line 21
    .line 22
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public final readUnsignedShort()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LXb/p0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LXb/p0;->i:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LYb/c;->g([BI)S

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const v1, 0xffff

    .line 18
    .line 19
    .line 20
    and-int/2addr v0, v1

    .line 21
    return v0

    .line 22
    :cond_0
    new-instance v0, LXb/i0;

    .line 23
    .line 24
    const-string v1, "EOF"

    .line 25
    .line 26
    invoke-direct {v0, v1}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public seek(J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iput-wide p1, p0, LXb/p0;->b:J

    .line 2
    .line 3
    return-void
.end method

.method public setLength(J)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->a:LXb/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/j0;->V()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LXb/p0;->a:LXb/j0;

    .line 10
    .line 11
    iget v1, p0, LXb/p0;->c:I

    .line 12
    .line 13
    const/16 v2, 0x80

    .line 14
    .line 15
    iget v3, p0, LXb/p0;->h:I

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-virtual {v0, v1, v4, v2, v3}, LXb/j0;->j0(IIII)V

    .line 19
    .line 20
    .line 21
    :cond_0
    new-instance v0, LXb/g0;

    .line 22
    .line 23
    invoke-direct {v0}, LXb/g0;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, LXb/p0;->a:LXb/j0;

    .line 27
    .line 28
    new-instance v9, LXb/d0;

    .line 29
    .line 30
    iget-object v2, p0, LXb/p0;->a:LXb/j0;

    .line 31
    .line 32
    iget v3, v2, LXb/j0;->p:I

    .line 33
    .line 34
    const-wide v4, 0xffffffffL

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr p1, v4

    .line 40
    long-to-int v4, p1

    .line 41
    iget-object v6, p0, LXb/p0;->i:[B

    .line 42
    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    move-object v2, v9

    .line 47
    invoke-direct/range {v2 .. v8}, LXb/d0;-><init>(III[BII)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v9, v0}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public skipBytes(I)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    iget-wide v0, p0, LXb/p0;->b:J

    .line 4
    .line 5
    int-to-long v2, p1

    .line 6
    add-long/2addr v0, v2

    .line 7
    iput-wide v0, p0, LXb/p0;->b:J

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public write(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 7
    iget-object v0, p0, LXb/p0;->i:[B

    int-to-byte p1, p1

    const/4 v1, 0x0

    aput-byte p1, v0, v1

    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1, p1}, LXb/p0;->write([BII)V

    return-void
.end method

.method public write([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 9
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LXb/p0;->write([BII)V

    return-void
.end method

.method public write([BII)V
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    move-object v0, p0

    if-gtz p3, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v1, v0, LXb/p0;->a:LXb/j0;

    invoke-virtual {v1}, LXb/j0;->V()Z

    move-result v1

    if-nez v1, :cond_1

    .line 3
    iget-object v1, v0, LXb/p0;->a:LXb/j0;

    iget v2, v0, LXb/p0;->c:I

    const/16 v3, 0x80

    iget v4, v0, LXb/p0;->h:I

    const/4 v5, 0x0

    invoke-virtual {v1, v2, v5, v3, v4}, LXb/j0;->j0(IIII)V

    :cond_1
    move/from16 v1, p2

    move/from16 v2, p3

    .line 4
    :cond_2
    iget v3, v0, LXb/p0;->f:I

    if-le v2, v3, :cond_3

    move v13, v3

    goto :goto_0

    :cond_3
    move v13, v2

    .line 5
    :goto_0
    iget-object v3, v0, LXb/p0;->a:LXb/j0;

    new-instance v4, LXb/e0;

    iget-object v5, v0, LXb/p0;->a:LXb/j0;

    iget v7, v5, LXb/j0;->p:I

    iget-wide v8, v0, LXb/p0;->b:J

    sub-int v10, v2, v13

    const/4 v14, 0x0

    move-object v6, v4

    move-object/from16 v11, p1

    move v12, v1

    invoke-direct/range {v6 .. v14}, LXb/e0;-><init>(IJI[BIILXb/y;)V

    iget-object v5, v0, LXb/p0;->j:LXb/f0;

    invoke-virtual {v3, v4, v5}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 6
    iget-wide v3, v0, LXb/p0;->b:J

    iget-object v5, v0, LXb/p0;->j:LXb/f0;

    iget-wide v5, v5, LXb/f0;->x2:J

    add-long/2addr v3, v5

    iput-wide v3, v0, LXb/p0;->b:J

    int-to-long v2, v2

    sub-long/2addr v2, v5

    long-to-int v2, v2

    int-to-long v3, v1

    add-long/2addr v3, v5

    long-to-int v1, v3

    if-gtz v2, :cond_2

    return-void
.end method

.method public final writeBoolean(Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    int-to-byte p1, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    aput-byte p1, v0, v1

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1, p1}, LXb/p0;->write([BII)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final writeByte(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    int-to-byte p1, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    aput-byte p1, v0, v1

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1, p1}, LXb/p0;->write([BII)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final writeBytes(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p1

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, p1, v1, v0}, LXb/p0;->write([BII)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final writeChar(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    int-to-short p1, p1

    .line 2
    iget-object v0, p0, LXb/p0;->i:[B

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p1, v0, v1}, LYb/c;->s(S[BI)I

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LXb/p0;->i:[B

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-virtual {p0, p1, v1, v0}, LXb/p0;->write([BII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final writeChars(Ljava/lang/String;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v1, v0, 0x2

    .line 6
    .line 7
    new-array v2, v1, [B

    .line 8
    .line 9
    new-array v3, v0, [C

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-virtual {p1, v4, v0, v3, v4}, Ljava/lang/String;->getChars(II[CI)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    :goto_0
    if-ge p1, v0, :cond_0

    .line 18
    .line 19
    add-int/lit8 v6, v5, 0x1

    .line 20
    .line 21
    aget-char v7, v3, p1

    .line 22
    .line 23
    ushr-int/lit8 v8, v7, 0x8

    .line 24
    .line 25
    int-to-byte v8, v8

    .line 26
    aput-byte v8, v2, v5

    .line 27
    .line 28
    add-int/lit8 v5, v5, 0x2

    .line 29
    .line 30
    int-to-byte v7, v7

    .line 31
    aput-byte v7, v2, v6

    .line 32
    .line 33
    add-int/lit8 p1, p1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0, v2, v4, v1}, LXb/p0;->write([BII)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final writeDouble(D)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, p2, v0, v1}, LYb/c;->n(D[BI)I

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LXb/p0;->i:[B

    .line 8
    .line 9
    const/16 p2, 0x8

    .line 10
    .line 11
    invoke-virtual {p0, p1, v1, p2}, LXb/p0;->write([BII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final writeFloat(F)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, v0, v1}, LYb/c;->p(F[BI)I

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LXb/p0;->i:[B

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    invoke-virtual {p0, p1, v1, v0}, LXb/p0;->write([BII)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final writeInt(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, v0, v1}, LYb/c;->u(I[BI)I

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LXb/p0;->i:[B

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    invoke-virtual {p0, p1, v1, v0}, LXb/p0;->write([BII)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final writeLong(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/p0;->i:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, p2, v0, v1}, LYb/c;->w(J[BI)I

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LXb/p0;->i:[B

    .line 8
    .line 9
    const/16 p2, 0x8

    .line 10
    .line 11
    invoke-virtual {p0, p1, v1, p2}, LXb/p0;->write([BII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final writeShort(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    int-to-short p1, p1

    .line 2
    iget-object v0, p0, LXb/p0;->i:[B

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p1, v0, v1}, LYb/c;->s(S[BI)I

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LXb/p0;->i:[B

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-virtual {p0, p1, v1, v0}, LXb/p0;->write([BII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final writeUTF(Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    if-ge v2, v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/16 v5, 0x7f

    .line 15
    .line 16
    if-le v4, v5, :cond_1

    .line 17
    .line 18
    const/16 v5, 0x7ff

    .line 19
    .line 20
    if-le v4, v5, :cond_0

    .line 21
    .line 22
    const/4 v4, 0x3

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const/4 v4, 0x2

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 v4, 0x1

    .line 27
    :goto_1
    add-int/2addr v3, v4

    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    new-array v0, v3, [B

    .line 32
    .line 33
    invoke-virtual {p0, v3}, LXb/p0;->writeShort(I)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    invoke-static {p1, v0, v1, v3}, LYb/c;->y(Ljava/lang/String;[BII)I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0, v1, v3}, LXb/p0;->write([BII)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catch_0
    move-exception p1

    .line 44
    new-instance v0, LXb/i0;

    .line 45
    .line 46
    const-string v1, ""

    .line 47
    .line 48
    invoke-direct {v0, v1, p1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    throw v0
.end method

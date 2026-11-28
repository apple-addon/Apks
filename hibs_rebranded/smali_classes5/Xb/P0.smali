.class public LXb/P0;
.super LXb/m0;
.source "SourceFile"


# instance fields
.field public m:Ljava/lang/String;

.field public n:LXb/o0;

.field public o:[B

.field public p:Z


# direct methods
.method public constructor <init>(LXb/o0;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p1, LXb/o0;->y2:I

    .line 2
    .line 3
    const v1, -0xff01

    .line 4
    .line 5
    .line 6
    and-int/2addr v0, v1

    .line 7
    or-int/lit8 v0, v0, 0x20

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p0, p1, v1, v0}, LXb/m0;-><init>(LXb/j0;ZI)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    new-array v2, v0, [B

    .line 15
    .line 16
    iput-object v2, p0, LXb/P0;->o:[B

    .line 17
    .line 18
    iput-object p1, p0, LXb/P0;->n:LXb/o0;

    .line 19
    .line 20
    iget v2, p1, LXb/o0;->y2:I

    .line 21
    .line 22
    const/16 v3, 0x600

    .line 23
    .line 24
    and-int/2addr v2, v3

    .line 25
    if-ne v2, v3, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    :cond_0
    iput-boolean v1, p0, LXb/P0;->p:Z

    .line 29
    .line 30
    iget-object p1, p1, LXb/j0;->o:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p1, p0, LXb/P0;->m:Ljava/lang/String;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/P0;->n:LXb/o0;

    .line 2
    .line 3
    invoke-virtual {v0}, LXb/j0;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public write(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 10
    iget-object v0, p0, LXb/P0;->o:[B

    int-to-byte p1, p1

    const/4 v1, 0x0

    aput-byte p1, v0, v1

    const/4 p1, 0x1

    .line 11
    invoke-virtual {p0, v0, v1, p1}, LXb/P0;->write([BII)V

    return-void
.end method

.method public write([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 12
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LXb/P0;->write([BII)V

    return-void
.end method

.method public write([BII)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-gez p3, :cond_0

    const/4 p3, 0x0

    .line 2
    :cond_0
    iget-object v0, p0, LXb/P0;->n:LXb/o0;

    iget v1, v0, LXb/o0;->y2:I

    and-int/lit16 v2, v1, 0x100

    const/16 v3, 0x100

    if-ne v2, v3, :cond_1

    .line 3
    new-instance v1, LXb/M0;

    iget-object v2, p0, LXb/P0;->m:Ljava/lang/String;

    invoke-direct {v1, v2}, LXb/M0;-><init>(Ljava/lang/String;)V

    new-instance v2, LXb/N0;

    invoke-direct {v2}, LXb/N0;-><init>()V

    invoke-virtual {v0, v1, v2}, LXb/j0;->s0(LXb/y;LXb/y;)V

    .line 4
    iget-object v0, p0, LXb/P0;->n:LXb/o0;

    new-instance v1, LXb/G0;

    iget-object v2, p0, LXb/P0;->m:Ljava/lang/String;

    invoke-direct {v1, v2, p1, p2, p3}, LXb/G0;-><init>(Ljava/lang/String;[BII)V

    new-instance p1, LXb/H0;

    iget-object p2, p0, LXb/P0;->n:LXb/o0;

    invoke-direct {p1, p2}, LXb/H0;-><init>(LXb/o0;)V

    invoke-virtual {v0, v1, p1}, LXb/j0;->s0(LXb/y;LXb/y;)V

    goto :goto_0

    :cond_1
    const/16 v0, 0x200

    and-int/2addr v1, v0

    if-ne v1, v0, :cond_3

    .line 5
    invoke-virtual {p0}, LXb/m0;->c()V

    .line 6
    new-instance v0, LXb/K0;

    iget-object v1, p0, LXb/P0;->n:LXb/o0;

    iget v1, v1, LXb/j0;->p:I

    invoke-direct {v0, v1, p1, p2, p3}, LXb/K0;-><init>(I[BII)V

    .line 7
    iget-boolean p1, p0, LXb/P0;->p:Z

    if-eqz p1, :cond_2

    const/16 p1, 0x400

    .line 8
    iput p1, v0, LXb/Y;->h6:I

    .line 9
    :cond_2
    iget-object p1, p0, LXb/P0;->n:LXb/o0;

    new-instance p2, LXb/L0;

    iget-object p3, p0, LXb/P0;->n:LXb/o0;

    invoke-direct {p2, p3}, LXb/L0;-><init>(LXb/o0;)V

    invoke-virtual {p1, v0, p2}, LXb/j0;->s0(LXb/y;LXb/y;)V

    :cond_3
    :goto_0
    return-void
.end method

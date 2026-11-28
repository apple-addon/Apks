.class public LXb/o0;
.super LXb/j0;
.source "SourceFile"


# static fields
.field public static final C2:I = 0x1

.field public static final I2:I = 0x2

.field public static final V2:I = 0x3

.field public static final V3:I = 0x600

.field public static final h3:I = 0x100

.field public static final q3:I = 0x200


# instance fields
.field public q2:Ljava/io/InputStream;

.field public x2:Ljava/io/OutputStream;

.field public y2:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LXb/j0;-><init>(Ljava/lang/String;)V

    .line 2
    iput p2, p0, LXb/o0;->y2:I

    const/16 p1, 0x10

    .line 3
    iput p1, p0, LXb/j0;->q:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILXb/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1, p3}, LXb/j0;-><init>(Ljava/lang/String;LXb/v;)V

    .line 5
    iput p2, p0, LXb/o0;->y2:I

    const/16 p1, 0x10

    .line 6
    iput p1, p0, LXb/j0;->q:I

    return-void
.end method

.method public constructor <init>(Ljava/net/URL;ILXb/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;,
            Ljava/net/UnknownHostException;
        }
    .end annotation

    .line 7
    invoke-direct {p0, p1, p3}, LXb/j0;-><init>(Ljava/net/URL;LXb/v;)V

    .line 8
    iput p2, p0, LXb/o0;->y2:I

    const/16 p1, 0x10

    .line 9
    iput p1, p0, LXb/j0;->q:I

    return-void
.end method


# virtual methods
.method public A0()Ljava/io/InputStream;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/o0;->q2:Ljava/io/InputStream;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget v0, p0, LXb/o0;->y2:I

    .line 6
    .line 7
    and-int/lit16 v1, v0, 0x100

    .line 8
    .line 9
    const/16 v2, 0x100

    .line 10
    .line 11
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    const/16 v1, 0x200

    .line 14
    .line 15
    and-int/2addr v0, v1

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, LXb/l0;

    .line 20
    .line 21
    iget v1, p0, LXb/o0;->y2:I

    .line 22
    .line 23
    const v2, -0xff01

    .line 24
    .line 25
    .line 26
    and-int/2addr v1, v2

    .line 27
    or-int/lit8 v1, v1, 0x20

    .line 28
    .line 29
    invoke-direct {v0, p0, v1}, LXb/l0;-><init>(LXb/j0;I)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, LXb/o0;->q2:Ljava/io/InputStream;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    :goto_0
    new-instance v0, LXb/O0;

    .line 36
    .line 37
    invoke-direct {v0, p0}, LXb/O0;-><init>(LXb/o0;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, LXb/o0;->q2:Ljava/io/InputStream;

    .line 41
    .line 42
    :cond_2
    :goto_1
    iget-object v0, p0, LXb/o0;->q2:Ljava/io/InputStream;

    .line 43
    .line 44
    return-object v0
.end method

.method public B0()Ljava/io/OutputStream;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LXb/o0;->x2:Ljava/io/OutputStream;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget v0, p0, LXb/o0;->y2:I

    .line 6
    .line 7
    and-int/lit16 v1, v0, 0x100

    .line 8
    .line 9
    const/16 v2, 0x100

    .line 10
    .line 11
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    const/16 v1, 0x200

    .line 14
    .line 15
    and-int/2addr v0, v1

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, LXb/m0;

    .line 20
    .line 21
    iget v1, p0, LXb/o0;->y2:I

    .line 22
    .line 23
    const v2, -0xff01

    .line 24
    .line 25
    .line 26
    and-int/2addr v1, v2

    .line 27
    or-int/lit8 v1, v1, 0x20

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-direct {v0, p0, v2, v1}, LXb/m0;-><init>(LXb/j0;ZI)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, LXb/o0;->x2:Ljava/io/OutputStream;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    new-instance v0, LXb/P0;

    .line 37
    .line 38
    invoke-direct {v0, p0}, LXb/P0;-><init>(LXb/o0;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, LXb/o0;->x2:Ljava/io/OutputStream;

    .line 42
    .line 43
    :cond_2
    :goto_1
    iget-object v0, p0, LXb/o0;->x2:Ljava/io/OutputStream;

    .line 44
    .line 45
    return-object v0
.end method

.class public final LF3/l;
.super Ljava/io/InputStream;
.source "MusicApp"


# instance fields
.field public final a:LF3/f;

.field public final b:LF3/n;

.field public final c:[B

.field public d:Z

.field public e:Z


# direct methods
.method public constructor <init>(LF3/f;LF3/n;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LF3/l;->d:Z

    .line 6
    .line 7
    iput-boolean v0, p0, LF3/l;->e:Z

    .line 8
    .line 9
    iput-object p1, p0, LF3/l;->a:LF3/f;

    .line 10
    .line 11
    iput-object p2, p0, LF3/l;->b:LF3/n;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    new-array p1, p1, [B

    .line 15
    .line 16
    iput-object p1, p0, LF3/l;->c:[B

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LF3/l;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LF3/l;->a:LF3/f;

    .line 6
    .line 7
    iget-object v1, p0, LF3/l;->b:LF3/n;

    .line 8
    .line 9
    invoke-interface {v0, v1}, LF3/f;->b(LF3/n;)J

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, LF3/l;->d:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LF3/l;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LF3/l;->a:LF3/f;

    .line 6
    .line 7
    invoke-interface {v0}, LF3/f;->close()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, LF3/l;->e:Z

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF3/l;->c:[B

    array-length v1, v0

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v2, v1}, LF3/l;->read([BII)I

    move-result p0

    const/4 v1, -0x1

    if-ne p0, v1, :cond_0

    return v1

    .line 2
    :cond_0
    aget-byte p0, v0, v2

    and-int/lit16 p0, p0, 0xff

    return p0
.end method

.method public final read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LF3/l;->read([BII)I

    move-result p0

    return p0
.end method

.method public final read([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    iget-boolean v0, p0, LF3/l;->e:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, LF3/m;->y(Z)V

    .line 5
    invoke-virtual {p0}, LF3/l;->a()V

    .line 6
    iget-object p0, p0, LF3/l;->a:LF3/f;

    invoke-interface {p0, p1, p2, p3}, Lz3/m;->read([BII)I

    move-result p0

    const/4 p1, -0x1

    if-ne p0, p1, :cond_0

    return p1

    :cond_0
    return p0
.end method

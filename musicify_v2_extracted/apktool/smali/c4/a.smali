.class public final Lc4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:LC3/K;

.field public final b:LZ3/H;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, LC3/K;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lc4/a;->a:LC3/K;

    .line 11
    .line 12
    new-instance v0, LZ3/H;

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    const-string v2, "image/avif"

    .line 16
    .line 17
    invoke-direct {v0, v1, v1, v2}, LZ3/H;-><init>(IILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lc4/a;->b:LZ3/H;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lc4/a;->b:LZ3/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ3/H;->a(LZ3/p;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, LZ3/j;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p1, v0, v1}, LZ3/j;->c(IZ)Z

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lc4/a;->a:LC3/K;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, LC3/K;->K(I)V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, LC3/K;->a:[B

    .line 14
    .line 15
    invoke-virtual {p1, v2, v1, v0, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LC3/K;->C()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    const v4, 0x66747970

    .line 23
    .line 24
    .line 25
    int-to-long v4, v4

    .line 26
    cmp-long v2, v2, v4

    .line 27
    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, v0}, LC3/K;->K(I)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, LC3/K;->a:[B

    .line 34
    .line 35
    invoke-virtual {p1, v2, v1, v0, v1}, LZ3/j;->peekFully([BIIZ)Z

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, LC3/K;->C()J

    .line 39
    .line 40
    .line 41
    move-result-wide p0

    .line 42
    const v0, 0x61766966

    .line 43
    .line 44
    .line 45
    int-to-long v2, v0

    .line 46
    cmp-long p0, p0, v2

    .line 47
    .line 48
    if-nez p0, :cond_0

    .line 49
    .line 50
    const/4 p0, 0x1

    .line 51
    return p0

    .line 52
    :cond_0
    return v1
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lc4/a;->b:LZ3/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LZ3/H;->c(LZ3/o;LZ3/E;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lc4/a;->b:LZ3/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LZ3/H;->seek(JJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

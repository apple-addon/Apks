.class public final LR3/n$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Lz3/r;


# direct methods
.method public constructor <init>(Lz3/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/n$b;->a:Lz3/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x3

    .line 3
    invoke-interface {p1, v0, v1}, LZ3/p;->track(II)LZ3/M;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LZ3/F$b;

    .line 8
    .line 9
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    invoke-direct {v1, v2, v3}, LZ3/F$b;-><init>(J)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, v1}, LZ3/p;->b(LZ3/F;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, LZ3/p;->endTracks()V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, LR3/n$b;->a:Lz3/r;

    .line 24
    .line 25
    invoke-virtual {p0}, Lz3/r;->a()Lz3/r$a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v1, "text/x-unknown"

    .line 30
    .line 31
    invoke-static {v1}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iput-object v1, p1, Lz3/r$a;->n:Ljava/lang/String;

    .line 36
    .line 37
    iget-object p0, p0, Lz3/r;->o:Ljava/lang/String;

    .line 38
    .line 39
    iput-object p0, p1, Lz3/r$a;->j:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {p1, v0}, LJ3/w;->a(Lz3/r$a;LZ3/M;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const p0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    check-cast p1, LZ3/j;

    .line 5
    .line 6
    invoke-virtual {p1, p0}, LZ3/j;->g(I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 p1, -0x1

    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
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
    return-void
.end method

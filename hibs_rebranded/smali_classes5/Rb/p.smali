.class public LRb/p;
.super LQb/l$a;
.source "SourceFile"


# direct methods
.method public constructor <init>(LQb/f;LRb/q;ILQb/l$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LQb/l$a;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LRb/l;

    .line 5
    .line 6
    invoke-direct {v0, p2, p3, p4, p0}, LRb/l;-><init>(LRb/q;ILQb/l$b;LRb/p;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, LQb/f;->i(LQb/g;)V

    .line 10
    .line 11
    .line 12
    iget p1, v0, LRb/t$g;->p:I

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p1, LXb/i0;

    .line 18
    .line 19
    iget p2, v0, LRb/t$g;->p:I

    .line 20
    .line 21
    const/4 p3, 0x0

    .line 22
    invoke-direct {p1, p2, p3}, LXb/i0;-><init>(IZ)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method


# virtual methods
.method public c()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    return-void
.end method

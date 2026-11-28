.class public LRb/a;
.super LQb/l$a;
.source "SourceFile"


# direct methods
.method public constructor <init>(LQb/f;Ljava/lang/String;I)V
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
    if-nez p2, :cond_0

    .line 5
    .line 6
    const-string p2, "\\\\"

    .line 7
    .line 8
    :cond_0
    new-instance v0, LRb/g;

    .line 9
    .line 10
    invoke-direct {v0, p2, p3, p0}, LRb/g;-><init>(Ljava/lang/String;ILRb/a;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, LQb/f;->i(LQb/g;)V

    .line 14
    .line 15
    .line 16
    iget p1, v0, LRb/r$f;->p:I

    .line 17
    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    new-instance p1, LXb/i0;

    .line 22
    .line 23
    iget p2, v0, LRb/r$f;->p:I

    .line 24
    .line 25
    const/4 p3, 0x0

    .line 26
    invoke-direct {p1, p2, p3}, LXb/i0;-><init>(IZ)V

    .line 27
    .line 28
    .line 29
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

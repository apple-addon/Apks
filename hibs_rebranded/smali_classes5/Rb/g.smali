.class public LRb/g;
.super LRb/r$f;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/String;ILRb/a;)V
    .locals 1

    .line 1
    new-instance v0, LRb/r$e;

    .line 2
    .line 3
    invoke-direct {v0}, LRb/r$e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0, p2, p3}, LRb/r$f;-><init>(Ljava/lang/String;LRb/r$e;ILQb/l$a;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LRb/r$f;->r:LRb/r$e;

    .line 10
    .line 11
    const/16 p2, 0x18

    .line 12
    .line 13
    iput p2, p1, LRb/r$e;->j:I

    .line 14
    .line 15
    new-instance p1, LRb/r$g;

    .line 16
    .line 17
    invoke-direct {p1}, LRb/r$g;-><init>()V

    .line 18
    .line 19
    .line 20
    const/16 p2, 0xc

    .line 21
    .line 22
    iput p2, p1, LRb/r$g;->j:I

    .line 23
    .line 24
    const/4 p2, 0x2

    .line 25
    iput-short p2, p1, LRb/r$g;->k:S

    .line 26
    .line 27
    const/4 p2, 0x1

    .line 28
    iput-byte p2, p1, LRb/r$g;->l:B

    .line 29
    .line 30
    const/4 p2, 0x0

    .line 31
    iput-byte p2, p1, LRb/r$g;->m:B

    .line 32
    .line 33
    iget-object p3, p0, LRb/r$f;->r:LRb/r$e;

    .line 34
    .line 35
    iput-object p1, p3, LRb/r$e;->o:LRb/r$g;

    .line 36
    .line 37
    iput p2, p0, LQb/g;->j:I

    .line 38
    .line 39
    const/4 p1, 0x3

    .line 40
    iput p1, p0, LQb/g;->k:I

    .line 41
    .line 42
    return-void
.end method

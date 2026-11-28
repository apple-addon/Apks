.class public LRb/b;
.super LRb/r$k;
.source "SourceFile"


# direct methods
.method public constructor <init>([LXb/w;)V
    .locals 3

    .line 1
    invoke-direct {p0}, LRb/r$k;-><init>()V

    .line 2
    .line 3
    .line 4
    array-length v0, p1

    .line 5
    iput v0, p0, LRb/r$k;->j:I

    .line 6
    .line 7
    array-length v0, p1

    .line 8
    new-array v0, v0, [LRb/r$l;

    .line 9
    .line 10
    iput-object v0, p0, LRb/r$k;->k:[LRb/r$l;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    array-length v1, p1

    .line 14
    if-ge v0, v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, LRb/r$k;->k:[LRb/r$l;

    .line 17
    .line 18
    new-instance v2, LRb/r$l;

    .line 19
    .line 20
    invoke-direct {v2}, LRb/r$l;-><init>()V

    .line 21
    .line 22
    .line 23
    aput-object v2, v1, v0

    .line 24
    .line 25
    iget-object v1, p0, LRb/r$k;->k:[LRb/r$l;

    .line 26
    .line 27
    aget-object v1, v1, v0

    .line 28
    .line 29
    aget-object v2, p1, v0

    .line 30
    .line 31
    iput-object v2, v1, LRb/r$l;->j:LQb/l$b;

    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-void
.end method

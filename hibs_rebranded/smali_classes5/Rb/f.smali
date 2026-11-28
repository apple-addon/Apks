.class public LRb/f;
.super LRb/r$d;
.source "SourceFile"


# instance fields
.field public w:[LXb/w;


# direct methods
.method public constructor <init>(LRb/a;[LXb/w;)V
    .locals 7

    .line 1
    new-instance v2, LRb/b;

    .line 2
    .line 3
    invoke-direct {v2, p2}, LRb/b;-><init>([LXb/w;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, LRb/r$j;

    .line 7
    .line 8
    invoke-direct {v3}, LRb/r$j;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v4, LRb/r$m;

    .line 12
    .line 13
    invoke-direct {v4}, LRb/r$m;-><init>()V

    .line 14
    .line 15
    .line 16
    array-length v6, p2

    .line 17
    const/4 v5, 0x1

    .line 18
    move-object v0, p0

    .line 19
    move-object v1, p1

    .line 20
    invoke-direct/range {v0 .. v6}, LRb/r$d;-><init>(LQb/l$a;LRb/r$k;LRb/r$j;LRb/r$m;SI)V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, LRb/f;->w:[LXb/w;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput p1, p0, LQb/g;->j:I

    .line 27
    .line 28
    const/4 p1, 0x3

    .line 29
    iput p1, p0, LQb/g;->k:I

    .line 30
    .line 31
    return-void
.end method

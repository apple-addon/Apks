.class public LRb/d;
.super LRb/t$d;
.source "SourceFile"


# direct methods
.method public constructor <init>(LRb/p;ILRb/t$j;)V
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move v3, p2

    .line 7
    invoke-direct/range {v0 .. v5}, LRb/t$d;-><init>(LQb/l$a;IILRb/t$j;I)V

    .line 8
    .line 9
    .line 10
    iput-object p3, p0, LRb/t$d;->t:LRb/t$j;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput p1, p0, LQb/g;->j:I

    .line 14
    .line 15
    const/4 p1, 0x3

    .line 16
    iput p1, p0, LQb/g;->k:I

    .line 17
    .line 18
    return-void
.end method

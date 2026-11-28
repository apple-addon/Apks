.class public Lhb/f;
.super Lhb/t$d;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lhb/a;[Ldb/y;)V
    .locals 7

    .line 1
    new-instance v2, Lhb/b;

    .line 2
    .line 3
    invoke-direct {v2, p2}, Lhb/b;-><init>([Ldb/y;)V

    .line 4
    .line 5
    .line 6
    new-instance v3, Lhb/t$j;

    .line 7
    .line 8
    invoke-direct {v3}, Lhb/t$j;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v4, Lhb/t$m;

    .line 12
    .line 13
    invoke-direct {v4}, Lhb/t$m;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    array-length v6, p2

    .line 18
    move-object v0, p0

    .line 19
    move-object v1, p1

    .line 20
    invoke-direct/range {v0 .. v6}, Lhb/t$d;-><init>(Lgb/l$a;Lhb/t$k;Lhb/t$j;Lhb/t$m;SI)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    iput p1, p0, Lgb/g;->a:I

    .line 25
    .line 26
    const/4 p1, 0x3

    .line 27
    iput p1, p0, Lgb/g;->b:I

    .line 28
    .line 29
    return-void
.end method

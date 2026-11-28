.class public Lnd/c;
.super Lnd/b;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lnd/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lnd/b;-><init>(Lnd/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(Lhd/f;Ljava/lang/Object;Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lnd/b;->d()Lnd/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lqd/d;

    .line 6
    .line 7
    invoke-direct {v1, p2}, Lqd/d;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, p1, v1, p3}, Lnd/g;->b(Lhd/f;Ljava/lang/Object;Ljava/lang/Iterable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

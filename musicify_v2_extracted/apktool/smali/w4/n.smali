.class public interface abstract Lw4/n;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw4/n$b;,
        Lw4/n$a;
    }
.end annotation


# virtual methods
.method public a([BII)Lw4/h;
    .locals 6

    .line 1
    sget-object p2, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    new-instance p2, LUf/E$a;

    .line 4
    .line 5
    invoke-direct {p2}, LUf/E$a;-><init>()V

    .line 6
    .line 7
    .line 8
    sget-object v4, Lw4/n$b;->c:Lw4/n$b;

    .line 9
    .line 10
    new-instance v5, LI3/W;

    .line 11
    .line 12
    const/4 v0, 0x6

    .line 13
    invoke-direct {v5, p2, v0}, LI3/W;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    move-object v0, p0

    .line 18
    move-object v1, p1

    .line 19
    move v3, p3

    .line 20
    invoke-interface/range {v0 .. v5}, Lw4/n;->b([BIILw4/n$b;LC3/o;)V

    .line 21
    .line 22
    .line 23
    new-instance p0, Lw4/d;

    .line 24
    .line 25
    invoke-virtual {p2}, LUf/E$a;->g()LUf/l0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p0, p1}, Lw4/d;-><init>(LUf/l0;)V

    .line 30
    .line 31
    .line 32
    return-object p0
.end method

.method public abstract b([BIILw4/n$b;LC3/o;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lw4/n$b;",
            "LC3/o<",
            "Lw4/c;",
            ">;)V"
        }
    .end annotation
.end method

.method public reset()V
    .locals 0

    .line 1
    return-void
.end method

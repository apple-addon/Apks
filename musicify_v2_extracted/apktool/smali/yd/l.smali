.class public abstract Lyd/l;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lyd/l$c;,
        Lyd/l$a;,
        Lyd/l$e;,
        Lyd/l$b;,
        Lyd/l$f;,
        Lyd/l$d;
    }
.end annotation


# virtual methods
.method public final a(Lod/g;Lod/w;Lod/c;)Lyd/l$d;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p1, p3}, Lod/w;->n(Lod/g;Lod/c;)Lod/l;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p3, Lyd/l$d;

    .line 6
    .line 7
    iget-object p1, p1, Lod/g;->b:Ljava/lang/Class;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lyd/l;->b(Ljava/lang/Class;Lod/l;)Lyd/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {p3, p2, p0}, Lyd/l$d;-><init>(Lod/l;Lyd/l;)V

    .line 14
    .line 15
    .line 16
    return-object p3
.end method

.method public abstract b(Ljava/lang/Class;Lod/l;)Lyd/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)",
            "Lyd/l;"
        }
    .end annotation
.end method

.method public abstract c(Ljava/lang/Class;)Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end method

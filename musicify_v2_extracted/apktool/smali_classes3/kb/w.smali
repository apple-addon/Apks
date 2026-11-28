.class public final Lkb/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/p;"
    }
.end annotation


# virtual methods
.method public final subscribe(Lzh/n;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/n<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object p0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {p0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, Lkb/w$a;

    .line 10
    .line 11
    check-cast p1, LMh/a$a;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p1, v1}, Lkb/w$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x3

    .line 18
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance v0, Lkb/w$b;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lkb/w$b;-><init>(LNj/J0;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, LMh/a$a;->b(LDh/d;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

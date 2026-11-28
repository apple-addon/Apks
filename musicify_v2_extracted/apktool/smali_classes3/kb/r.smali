.class public final Lkb/r;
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
    new-instance v0, Lkb/r$a;

    .line 10
    .line 11
    sget-object v1, Lkb/t;->a:Lcom/google/gson/Gson;

    .line 12
    .line 13
    check-cast p1, LMh/a$a;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p1, v1}, Lkb/r$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    new-instance v0, Lkb/r$b;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lkb/r$b;-><init>(LNj/J0;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, LMh/a$a;->b(LDh/d;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

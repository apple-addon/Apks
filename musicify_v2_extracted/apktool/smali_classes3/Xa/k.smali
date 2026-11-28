.class public final LXa/k;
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


# instance fields
.field public final synthetic a:Lgi/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lgi/i;

    .line 5
    .line 6
    iput-object p1, p0, LXa/k;->a:Lgi/i;

    .line 7
    .line 8
    iput-object p2, p0, LXa/k;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p3, p0, LXa/k;->c:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribe(Lzh/n;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/n<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LXa/k$a;

    .line 10
    .line 11
    iget-object v5, p0, LXa/k;->b:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v4, p0, LXa/k;->a:Lgi/i;

    .line 14
    .line 15
    move-object v2, p1

    .line 16
    check-cast v2, LMh/a$a;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    iget-object v6, p0, LXa/k;->c:Ljava/lang/String;

    .line 20
    .line 21
    invoke-direct/range {v1 .. v6}, LXa/k$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;Loi/p;Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x3

    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance p1, LXa/k$b;

    .line 31
    .line 32
    invoke-direct {p1, p0}, LXa/k$b;-><init>(LNj/J0;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, p1}, LMh/a$a;->b(LDh/d;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

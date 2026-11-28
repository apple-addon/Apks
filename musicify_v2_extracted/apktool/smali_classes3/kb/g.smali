.class public final Lkb/g;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkb/g;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lkb/g;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribe(Lzh/n;)V
    .locals 4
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
    new-instance v1, Lkb/g$a;

    .line 10
    .line 11
    iget-object v2, p0, Lkb/g;->a:Ljava/lang/String;

    .line 12
    .line 13
    check-cast p1, LMh/a$a;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    iget-object p0, p0, Lkb/g;->b:Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {v1, p1, v3, v2, p0}, Lkb/g$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x3

    .line 22
    invoke-static {v0, v3, v3, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance v0, Lkb/g$b;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lkb/g$b;-><init>(LNj/J0;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, LMh/a$a;->b(LDh/d;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

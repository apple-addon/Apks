.class public final LH7/a;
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

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH7/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LH7/a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LH7/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LH7/a;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribe(Lzh/n;)V
    .locals 8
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
    new-instance v1, LH7/a$a;

    .line 10
    .line 11
    iget-object v6, p0, LH7/a;->c:Ljava/lang/String;

    .line 12
    .line 13
    move-object v2, p1

    .line 14
    check-cast v2, LMh/a$a;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    iget-object v4, p0, LH7/a;->a:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v5, p0, LH7/a;->b:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v7, p0, LH7/a;->d:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct/range {v1 .. v7}, LH7/a$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x3

    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    new-instance p1, LH7/a$b;

    .line 33
    .line 34
    invoke-direct {p1, p0}, LH7/a$b;-><init>(LNj/J0;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, p1}, LMh/a$a;->b(LDh/d;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

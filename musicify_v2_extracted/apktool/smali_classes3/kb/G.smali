.class public final synthetic Lkb/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/util/HashMap;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkb/G;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lkb/G;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lkb/G;->c:Ljava/util/HashMap;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribe(Lzh/n;)V
    .locals 7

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
    new-instance v1, Lkb/I;

    .line 10
    .line 11
    iget-object v2, p0, Lkb/G;->a:Ljava/lang/String;

    .line 12
    .line 13
    move-object v5, p1

    .line 14
    check-cast v5, LMh/a$a;

    .line 15
    .line 16
    iget-object v3, p0, Lkb/G;->b:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v4, p0, Lkb/G;->c:Ljava/util/HashMap;

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    invoke-direct/range {v1 .. v6}, Lkb/I;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;LMh/a$a;Lkotlin/coroutines/Continuation;)V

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
    new-instance p1, Lkb/H;

    .line 31
    .line 32
    invoke-direct {p1, p0}, Lkb/H;-><init>(LNj/J0;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v5, p1}, LMh/a$a;->b(LDh/d;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

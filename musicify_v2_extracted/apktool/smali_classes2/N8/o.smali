.class public final synthetic LN8/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/util/HashSet;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/HashSet;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN8/o;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LN8/o;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, LN8/o;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, LN8/o;->d:Ljava/util/HashSet;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribe(Lzh/n;)V
    .locals 8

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
    new-instance v1, LN8/p;

    .line 10
    .line 11
    iget-object v2, p0, LN8/o;->a:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v3, p0, LN8/o;->b:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v5, p0, LN8/o;->d:Ljava/util/HashSet;

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    check-cast v6, LMh/a$a;

    .line 19
    .line 20
    iget-boolean v4, p0, LN8/o;->c:Z

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    invoke-direct/range {v1 .. v7}, LN8/p;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/HashSet;LMh/a$a;Lkotlin/coroutines/Continuation;)V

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
    return-void
.end method

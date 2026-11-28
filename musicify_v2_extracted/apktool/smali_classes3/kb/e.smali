.class public final Lkb/e;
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

.field public final synthetic b:Ljava/util/Map;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    .locals 1

    .line 1
    sget-object v0, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lkb/e;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lkb/e;->b:Ljava/util/Map;

    .line 9
    .line 10
    iput-object p2, p0, Lkb/e;->c:Ljava/lang/String;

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
    new-instance v1, Lkb/e$a;

    .line 10
    .line 11
    sget-object v2, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 12
    .line 13
    iget-object v4, p0, Lkb/e;->a:Ljava/lang/String;

    .line 14
    .line 15
    move-object v2, p1

    .line 16
    check-cast v2, LMh/a$a;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    iget-object v5, p0, Lkb/e;->b:Ljava/util/Map;

    .line 20
    .line 21
    iget-object v6, p0, Lkb/e;->c:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct/range {v1 .. v6}, Lkb/e$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V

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
    new-instance p1, Lkb/e$b;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Lkb/e$b;-><init>(LNj/J0;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, p1}, LMh/a$a;->b(LDh/d;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

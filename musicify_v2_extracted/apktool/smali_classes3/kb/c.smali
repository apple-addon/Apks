.class public final Lkb/c;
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

.field public final synthetic b:Ljava/util/HashMap;

.field public final synthetic c:Ljava/util/Map;

.field public final synthetic d:Ljava/lang/Class;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)V
    .locals 1

    .line 1
    sget-object v0, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lkb/c;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lkb/c;->b:Ljava/util/HashMap;

    .line 9
    .line 10
    iput-object p3, p0, Lkb/c;->c:Ljava/util/Map;

    .line 11
    .line 12
    iput-object p4, p0, Lkb/c;->d:Ljava/lang/Class;

    .line 13
    .line 14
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
    new-instance v1, Lkb/c$a;

    .line 10
    .line 11
    sget-object v2, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 12
    .line 13
    iget-object v5, p0, Lkb/c;->b:Ljava/util/HashMap;

    .line 14
    .line 15
    move-object v2, p1

    .line 16
    check-cast v2, LMh/a$a;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    iget-object v4, p0, Lkb/c;->a:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v6, p0, Lkb/c;->c:Ljava/util/Map;

    .line 22
    .line 23
    iget-object v7, p0, Lkb/c;->d:Ljava/lang/Class;

    .line 24
    .line 25
    invoke-direct/range {v1 .. v7}, Lkb/c$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    const/4 p1, 0x0

    .line 30
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance p1, Lkb/c$b;

    .line 35
    .line 36
    invoke-direct {p1, p0}, Lkb/c$b;-><init>(LNj/J0;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, p1}, LMh/a$a;->b(LDh/d;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

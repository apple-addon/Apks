.class public final LT4/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LT4/p0;
.implements LNj/G;
.implements LPj/w;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LT4/p0<",
        "TT;>;",
        "LNj/G;",
        "LPj/w<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LPj/c;

.field public final synthetic b:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;LPj/c;)V
    .locals 1

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, LT4/q0;->a:LPj/c;

    .line 10
    .line 11
    iput-object p1, p0, LT4/q0;->b:LNj/G;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final H(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    iget-object p0, p0, LT4/q0;->a:LPj/c;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0, p1}, LPj/c;->h(Ljava/lang/Throwable;Z)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LT4/q0;->a:LPj/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LT4/q0;->a:LPj/c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getCoroutineContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, LT4/q0;->b:LNj/G;

    .line 2
    .line 3
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

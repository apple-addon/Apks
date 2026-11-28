.class public final LQj/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/n0;
.implements LQj/g;
.implements LRj/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/n0<",
        "TT;>;",
        "LQj/g;",
        "LRj/r<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/i0;


# direct methods
.method public constructor <init>(LQj/i0;LNj/J0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQj/k0;->a:LQj/i0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lei/e;ILPj/a;)LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e;",
            "I",
            "LPj/a;",
            ")",
            "LQj/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, LQj/q0;->d(LQj/n0;Lei/e;ILPj/a;)LQj/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/h<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LQj/k0;->a:LQj/i0;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final d()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LQj/k0;->a:LQj/i0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/n0;->d()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

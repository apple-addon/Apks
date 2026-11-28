.class public final Lai/c;
.super Lai/b;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lai/b<",
        "TT;TR;>;",
        "Lkotlin/coroutines/Continuation<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public a:Lhk/O;

.field public b:Lkotlin/Unit;

.field public c:Lkotlin/coroutines/Continuation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/Object;


# virtual methods
.method public final a(Lkotlin/Unit;Lhk/P;)Lfi/a;
    .locals 0

    .line 1
    iput-object p2, p0, Lai/c;->c:Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    iput-object p1, p0, Lai/c;->b:Lkotlin/Unit;

    .line 4
    .line 5
    sget-object p0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 6
    .line 7
    return-object p0
.end method

.method public final getContext()Lei/e;
    .locals 0

    .line 1
    sget-object p0, Lei/f;->a:Lei/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lai/c;->c:Lkotlin/coroutines/Continuation;

    .line 3
    .line 4
    iput-object p1, p0, Lai/c;->d:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

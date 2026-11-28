.class public final LRj/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;
.implements Lgi/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "TT;>;",
        "Lgi/d;"
    }
.end annotation


# instance fields
.field public final a:Lkotlin/coroutines/Continuation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/coroutines/Continuation<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lei/e;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;Lei/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;",
            "Lei/e;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRj/z;->a:Lkotlin/coroutines/Continuation;

    .line 5
    .line 6
    iput-object p2, p0, LRj/z;->b:Lei/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getCallerFrame()Lgi/d;
    .locals 1

    .line 1
    iget-object p0, p0, LRj/z;->a:Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    instance-of v0, p0, Lgi/d;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lgi/d;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, LRj/z;->b:Lei/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LRj/z;->a:Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

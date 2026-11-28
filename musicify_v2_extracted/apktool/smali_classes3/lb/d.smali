.class public final Llb/d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/storeapi/model/Bag;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.api.StoreApi$getBagNoThrow$2"
    f = "StoreApi.kt"
    l = {
        0x8f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Llb/b;

.field public final synthetic c:Llb/b$a;

.field public final synthetic d:Ljb/j$a;


# direct methods
.method public constructor <init>(Llb/b;Llb/b$a;Ljb/j$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llb/b;",
            "Llb/b$a;",
            "Ljb/j$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Llb/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Llb/d;->b:Llb/b;

    .line 2
    .line 3
    iput-object p2, p0, Llb/d;->c:Llb/b$a;

    .line 4
    .line 5
    iput-object p3, p0, Llb/d;->d:Ljb/j$a;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Llb/d;

    .line 2
    .line 3
    iget-object v1, p0, Llb/d;->c:Llb/b$a;

    .line 4
    .line 5
    iget-object v2, p0, Llb/d;->d:Ljb/j$a;

    .line 6
    .line 7
    iget-object p0, p0, Llb/d;->b:Llb/b;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, v2, p1}, Llb/d;-><init>(Llb/b;Llb/b$a;Ljb/j$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Llb/d;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llb/d;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Llb/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Llb/d;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput v2, p0, Llb/d;->a:I

    .line 26
    .line 27
    iget-object p1, p0, Llb/d;->b:Llb/b;

    .line 28
    .line 29
    iget-object p1, p1, Llb/b;->a:Ljb/j;

    .line 30
    .line 31
    iget-object v1, p0, Llb/d;->c:Llb/b$a;

    .line 32
    .line 33
    iget-object v2, p0, Llb/d;->d:Ljb/j$a;

    .line 34
    .line 35
    invoke-virtual {p1, v1, v2, p0}, Ljb/j;->a(Llb/b$a;Ljb/j$a;Lgi/c;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-ne p0, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    return-object p0
.end method

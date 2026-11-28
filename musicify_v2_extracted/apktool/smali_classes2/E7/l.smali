.class public final LE7/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRj/k;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LE7/l;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LE7/l;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Loi/q;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LE7/l;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    check-cast p1, Lgi/i;

    iput-object p1, p0, LE7/l;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LE7/l;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, LRj/q;

    .line 7
    .line 8
    iget-object p0, p0, LE7/l;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lgi/i;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, p1, v1}, LRj/q;-><init>(Loi/q;LQj/h;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, LRj/p;

    .line 17
    .line 18
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {p0, p2, p1}, LUj/u;-><init>(Lkotlin/coroutines/Continuation;Lei/e;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-static {p0, p1, p0, v0}, LH1/a;->l(LUj/u;ZLUj/u;Loi/p;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    if-ne p0, p1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    :goto_0
    return-object p0

    .line 38
    :pswitch_0
    new-instance v0, LE7/k;

    .line 39
    .line 40
    invoke-direct {v0, p1}, LE7/k;-><init>(LQj/h;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, LE7/l;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, LRj/k;

    .line 46
    .line 47
    invoke-virtual {p0, v0, p2}, LRj/i;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 52
    .line 53
    if-ne p0, p1, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    :goto_1
    return-object p0

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

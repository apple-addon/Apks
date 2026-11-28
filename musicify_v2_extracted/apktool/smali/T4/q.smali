.class public final LT4/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LQj/g;


# direct methods
.method public synthetic constructor <init>(LQj/g;I)V
    .locals 0

    .line 1
    iput p2, p0, LT4/q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LT4/q;->b:LQj/g;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LT4/q;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lja/l0;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lja/l0;-><init>(LQj/h;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LT4/q;->b:LQj/g;

    .line 12
    .line 13
    invoke-interface {p0, v0, p2}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 18
    .line 19
    if-ne p0, p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    :goto_0
    return-object p0

    .line 25
    :pswitch_0
    new-instance v0, LT4/p;

    .line 26
    .line 27
    invoke-direct {v0, p1}, LT4/p;-><init>(LQj/h;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LT4/q;->b:LQj/g;

    .line 31
    .line 32
    check-cast p0, LQj/y0;

    .line 33
    .line 34
    invoke-virtual {p0, v0, p2}, LQj/y0;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 39
    .line 40
    if-ne p0, p1, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    :goto_1
    return-object p0

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

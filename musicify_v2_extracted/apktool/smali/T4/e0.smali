.class public final LT4/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# instance fields
.field public final synthetic a:LQj/g;

.field public final synthetic b:LE7/n;


# direct methods
.method public constructor <init>(LQj/g;LE7/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT4/e0;->a:LQj/g;

    .line 5
    .line 6
    iput-object p2, p0, LT4/e0;->b:LE7/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LT4/e0$a;

    .line 2
    .line 3
    iget-object v1, p0, LT4/e0;->b:LE7/n;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LT4/e0$a;-><init>(LQj/h;LE7/n;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LT4/e0;->a:LQj/g;

    .line 9
    .line 10
    invoke-interface {p0, v0, p2}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 15
    .line 16
    if-ne p0, p1, :cond_0

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method

.class public final LT4/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "LT4/y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/D;

.field public final synthetic b:I


# direct methods
.method public constructor <init>(LQj/D;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT4/O;->a:LQj/D;

    .line 5
    .line 6
    iput p2, p0, LT4/O;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LT4/O$a;

    .line 2
    .line 3
    iget v1, p0, LT4/O;->b:I

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, LT4/O$a;-><init>(LQj/h;I)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LT4/O;->a:LQj/D;

    .line 9
    .line 10
    invoke-virtual {p0, v0, p2}, LQj/D;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

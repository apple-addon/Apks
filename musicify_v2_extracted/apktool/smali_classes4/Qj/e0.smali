.class public final LQj/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:[LQj/g;

.field public final synthetic b:Lgi/i;


# direct methods
.method public constructor <init>([LQj/g;Loi/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQj/e0;->a:[LQj/g;

    .line 5
    .line 6
    check-cast p2, Lgi/i;

    .line 7
    .line 8
    iput-object p2, p0, LQj/e0;->b:Lgi/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, LQj/h0;->a:LQj/h0;

    .line 2
    .line 3
    new-instance v1, LQj/e0$a;

    .line 4
    .line 5
    iget-object v2, p0, LQj/e0;->b:Lgi/i;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v1, v3, v2}, LQj/e0$a;-><init>(Lkotlin/coroutines/Continuation;Loi/s;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LQj/e0;->a:[LQj/g;

    .line 12
    .line 13
    invoke-static {p1, p2, v0, v1, p0}, LRj/n;->a(LQj/h;Lkotlin/coroutines/Continuation;Loi/a;Loi/q;[LQj/g;)Ljava/lang/Object;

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
    return-object p0

    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method

.class public final LQ5/i$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "LQ5/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:[LQj/g;


# direct methods
.method public constructor <init>([LQj/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ5/i$a;->a:[LQj/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, LQ5/i$a$a;

    .line 2
    .line 3
    iget-object p0, p0, LQ5/i$a;->a:[LQj/g;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LQ5/i$a$a;-><init>([LQj/g;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LQ5/i$a$b;

    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1, p2, v0, v1, p0}, LRj/n;->a(LQj/h;Lkotlin/coroutines/Continuation;Loi/a;Loi/q;[LQj/g;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 20
    .line 21
    if-ne p0, p1, :cond_0

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method

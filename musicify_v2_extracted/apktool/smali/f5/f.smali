.class public final Lf5/f;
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
.field public final synthetic a:LQj/g;

.field public final synthetic b:Landroidx/room/w;

.field public final synthetic c:LI/e1;


# direct methods
.method public constructor <init>(LQj/g;Landroidx/room/w;LI/e1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf5/f;->a:LQj/g;

    .line 5
    .line 6
    iput-object p2, p0, Lf5/f;->b:Landroidx/room/w;

    .line 7
    .line 8
    iput-object p3, p0, Lf5/f;->c:LI/e1;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lf5/f$a;

    .line 2
    .line 3
    iget-object v1, p0, Lf5/f;->c:LI/e1;

    .line 4
    .line 5
    iget-object v2, p0, Lf5/f;->b:Landroidx/room/w;

    .line 6
    .line 7
    invoke-direct {v0, p1, v2, v1}, Lf5/f$a;-><init>(LQj/h;Landroidx/room/w;LI/e1;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lf5/f;->a:LQj/g;

    .line 11
    .line 12
    invoke-interface {p0, v0, p2}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 17
    .line 18
    if-ne p0, p1, :cond_0

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method

.class public final LSb/A4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:LO/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO/p<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LNj/G;

.field public final synthetic c:LSb/n4;


# direct methods
.method public constructor <init>(LO/p;LNj/G;LSb/n4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO/p<",
            "Ljava/lang/Object;",
            ">;",
            "LNj/G;",
            "LSb/n4;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/A4;->a:LO/p;

    .line 5
    .line 6
    iput-object p2, p0, LSb/A4;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, LSb/A4;->c:LSb/n4;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/E;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LSb/A4$a;

    .line 2
    .line 3
    iget-object v1, p0, LSb/A4;->c:LSb/n4;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, LSb/A4;->a:LO/p;

    .line 7
    .line 8
    iget-object p0, p0, LSb/A4;->b:LNj/G;

    .line 9
    .line 10
    invoke-direct {v0, v3, p0, v1, v2}, LSb/A4$a;-><init>(LO/p;LNj/G;LSb/n4;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v0, p2}, LO/i0;->b(Li1/E;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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

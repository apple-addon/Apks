.class public final Lo0/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:Lo0/l;

.field public final synthetic b:Lo0/k;


# direct methods
.method public constructor <init>(Lo0/l;Lo0/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo0/j;->a:Lo0/l;

    .line 5
    .line 6
    iput-object p2, p0, Lo0/j;->b:Lo0/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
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
    iget-object v0, p0, Lo0/j;->a:Lo0/l;

    .line 2
    .line 3
    iget-object p0, p0, Lo0/j;->b:Lo0/k;

    .line 4
    .line 5
    invoke-static {p1, v0, p0, p2}, Lp0/J;->c(Li1/E;Lp0/q;Lb0/m1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 10
    .line 11
    if-ne p0, p1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

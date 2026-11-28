.class public final Lb0/E1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:LNj/G;

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LQ/m$b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LQ/k;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public constructor <init>(LNj/G;Lz0/t0;LQ/k;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/E1;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/E1;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/E1;->c:LQ/k;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/E1;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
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
    new-instance v0, Lb0/E1$a;

    .line 2
    .line 3
    iget-object v1, p0, Lb0/E1;->a:LNj/G;

    .line 4
    .line 5
    iget-object v2, p0, Lb0/E1;->b:Lz0/t0;

    .line 6
    .line 7
    iget-object v3, p0, Lb0/E1;->c:LQ/k;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lb0/E1$a;-><init>(LNj/G;Lz0/t0;LQ/k;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lb0/D1;

    .line 14
    .line 15
    iget-object p0, p0, Lb0/E1;->d:Lz0/t0;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p0, v2}, Lb0/D1;-><init>(Lz0/t0;I)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, v0, v1, p2}, LO/n1;->d(Li1/E;Loi/q;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 26
    .line 27
    if-ne p0, p1, :cond_0

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method

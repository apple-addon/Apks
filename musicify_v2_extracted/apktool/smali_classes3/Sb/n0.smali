.class public final LSb/n0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:LSb/S0;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(LSb/S0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/n0;->a:LSb/S0;

    .line 5
    .line 6
    iput-object p2, p0, LSb/n0;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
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
    new-instance v1, LAa/i;

    .line 2
    .line 3
    iget-object v0, p0, LSb/n0;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, LSb/n0;->a:LSb/S0;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v1, p0, v2, v0}, LAa/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, LG5/f;

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    invoke-direct {v2, p0, v0}, LG5/f;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    new-instance v3, LBa/J;

    .line 18
    .line 19
    invoke-direct {v3, p0, v0}, LBa/J;-><init>(Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    new-instance v4, LSb/m0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {v4, p0, v0}, LSb/m0;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    sget p0, LO/S;->a:F

    .line 29
    .line 30
    new-instance v0, LO/O;

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    invoke-direct/range {v0 .. v5}, LO/O;-><init>(Loi/l;Loi/a;Loi/a;Loi/p;Lkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1, v0, p2}, LO/i0;->b(Li1/E;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 41
    .line 42
    if-ne p0, p1, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    :goto_0
    if-ne p0, p1, :cond_1

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method

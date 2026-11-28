.class public final LWb/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:LWb/A;

.field public final synthetic b:LWb/s;

.field public final synthetic c:I

.field public final synthetic d:LNj/G;

.field public final synthetic e:LWb/b;


# direct methods
.method public constructor <init>(LWb/A;LWb/s;ILNj/G;LWb/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWb/u;->a:LWb/A;

    .line 5
    .line 6
    iput-object p2, p0, LWb/u;->b:LWb/s;

    .line 7
    .line 8
    iput p3, p0, LWb/u;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LWb/u;->d:LNj/G;

    .line 11
    .line 12
    iput-object p5, p0, LWb/u;->e:LWb/b;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Li1/E;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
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
    new-instance v4, LWi/v;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-direct {v4, v0}, LWi/v;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LWb/w;

    .line 8
    .line 9
    const/4 v7, 0x0

    .line 10
    iget-object v1, p0, LWb/u;->b:LWb/s;

    .line 11
    .line 12
    iget v2, p0, LWb/u;->c:I

    .line 13
    .line 14
    iget-object v3, p0, LWb/u;->a:LWb/A;

    .line 15
    .line 16
    iget-object v5, p0, LWb/u;->d:LNj/G;

    .line 17
    .line 18
    iget-object v6, p0, LWb/u;->e:LWb/b;

    .line 19
    .line 20
    invoke-direct/range {v0 .. v7}, LWb/w;-><init>(LWb/s;ILWb/A;LWi/v;LNj/G;LWb/b;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v0, p2}, LO/i0;->b(Li1/E;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    if-ne p0, p1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    :goto_0
    if-ne p0, p1, :cond_1

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method

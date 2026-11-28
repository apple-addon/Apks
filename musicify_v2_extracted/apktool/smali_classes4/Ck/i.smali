.class public final LCk/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LCk/c;

.field public final synthetic c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Li1/x;",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LNj/G;

.field public final synthetic g:LQ/k;

.field public final synthetic h:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LQ/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLCk/c;Loi/p;Loi/l;Lz0/t0;LNj/G;LQ/k;Lz0/t0;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LCk/c;",
            "Loi/p<",
            "-",
            "Li1/x;",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "LNj/G;",
            "LQ/k;",
            "Lz0/t0<",
            "LQ/b;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LCk/i;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, LCk/i;->b:LCk/c;

    .line 7
    .line 8
    iput-object p3, p0, LCk/i;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, LCk/i;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, LCk/i;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, LCk/i;->f:LNj/G;

    .line 15
    .line 16
    iput-object p7, p0, LCk/i;->g:LQ/k;

    .line 17
    .line 18
    iput-object p8, p0, LCk/i;->h:Lz0/t0;

    .line 19
    .line 20
    iput-object p9, p0, LCk/i;->i:Loi/a;

    .line 21
    .line 22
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
    iget-boolean v0, p0, LCk/i;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, LCk/f;

    .line 9
    .line 10
    iget-object v1, p0, LCk/i;->d:Loi/l;

    .line 11
    .line 12
    iget-object v7, p0, LCk/i;->e:Lz0/t0;

    .line 13
    .line 14
    iget-object v3, p0, LCk/i;->f:LNj/G;

    .line 15
    .line 16
    iget-object v4, p0, LCk/i;->g:LQ/k;

    .line 17
    .line 18
    iget-object v6, p0, LCk/i;->h:Lz0/t0;

    .line 19
    .line 20
    move-object v5, v6

    .line 21
    move-object v2, v7

    .line 22
    invoke-direct/range {v0 .. v5}, LCk/f;-><init>(Loi/l;Lz0/t0;LNj/G;LQ/k;Lz0/t0;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, LCk/g;

    .line 26
    .line 27
    iget-object v5, p0, LCk/i;->i:Loi/a;

    .line 28
    .line 29
    invoke-direct/range {v2 .. v7}, LCk/g;-><init>(LNj/G;LQ/k;Loi/a;Lz0/t0;Lz0/t0;)V

    .line 30
    .line 31
    .line 32
    move-object v1, v2

    .line 33
    new-instance v2, LCk/h;

    .line 34
    .line 35
    invoke-direct/range {v2 .. v7}, LCk/h;-><init>(LNj/G;LQ/k;Loi/a;Lz0/t0;Lz0/t0;)V

    .line 36
    .line 37
    .line 38
    move-object v3, v0

    .line 39
    iget-object v0, p0, LCk/i;->b:LCk/c;

    .line 40
    .line 41
    iget-object v5, p0, LCk/i;->c:Loi/p;

    .line 42
    .line 43
    move-object v6, p2

    .line 44
    move-object v4, v2

    .line 45
    move-object v2, v3

    .line 46
    move-object v3, v1

    .line 47
    move-object v1, p1

    .line 48
    invoke-interface/range {v0 .. v6}, LCk/c;->a(Li1/E;LCk/f;LCk/g;LCk/h;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 53
    .line 54
    if-ne p0, p1, :cond_1

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0
.end method

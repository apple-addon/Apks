.class public final LT4/M;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LT4/y;",
        "LT4/y;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "LT4/y;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3"
    f = "PageFetcherSnapshot.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:LT4/y;

.field public synthetic b:LT4/y;

.field public final synthetic c:LT4/D;


# direct methods
.method public constructor <init>(LT4/D;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/D;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LT4/M;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT4/M;->c:LT4/D;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LT4/y;

    .line 2
    .line 3
    check-cast p2, LT4/y;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance v0, LT4/M;

    .line 8
    .line 9
    iget-object p0, p0, LT4/M;->c:LT4/D;

    .line 10
    .line 11
    invoke-direct {v0, p0, p3}, LT4/M;-><init>(LT4/D;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, LT4/M;->a:LT4/y;

    .line 15
    .line 16
    iput-object p2, v0, LT4/M;->b:LT4/y;

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, LT4/M;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LT4/M;->a:LT4/y;

    .line 7
    .line 8
    iget-object v0, p0, LT4/M;->b:LT4/y;

    .line 9
    .line 10
    const-string v1, "<this>"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "previous"

    .line 16
    .line 17
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, LT4/M;->c:LT4/D;

    .line 21
    .line 22
    const-string v1, "loadType"

    .line 23
    .line 24
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget v1, v0, LT4/y;->a:I

    .line 28
    .line 29
    iget v2, p1, LT4/y;->a:I

    .line 30
    .line 31
    if-le v1, v2, :cond_0

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    if-ge v1, v2, :cond_1

    .line 36
    .line 37
    const/4 p0, 0x0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget-object v1, v0, LT4/y;->b:Landroidx/paging/o0;

    .line 40
    .line 41
    iget-object v2, p1, LT4/y;->b:Landroidx/paging/o0;

    .line 42
    .line 43
    invoke-static {v1, v2, p0}, Lcom/apple/android/music/library3/librarypin/p;->o(Landroidx/paging/o0;Landroidx/paging/o0;LT4/D;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    :goto_0
    if-eqz p0, :cond_2

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_2
    return-object p1
.end method
